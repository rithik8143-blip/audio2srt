// AC IR code-database generator.
// Drives IRremoteESP8266's IRac::sendAc() (compiled with -DUNIT_TEST) for every
// state the app can request, captures the exact mark/space timings, and writes
// a compact, lossless code pack per protocol/model.
//
// Output per codeset <id>:
//   packs/<id>.acir   (gzip'd later)  -- lossless pack consumed by the app
//   verify/<id>.fnv   -- 64-bit FNV-1a hash of the raw timing list for EVERY
//                        (state, change-mask) key, used by the Kotlin verifier.
//   report line on stdout: id, unique signals, relevant change bits,
//                          library round-trip decode results.
#include <cstdio>
#include <cstring>
#include <map>
#include <string>
#include <vector>
#include <algorithm>
#include "IRac.h"
#include "IRrecv.h"
#include "IRsend_test.h"
#include "IRutils.h"

std::vector<uint32_t> g_cap;
uint32_t g_cap_freq = 0;
bool g_cap_on = false;

struct Case { const char* id; decode_type_t proto; int16_t model; };

static const Case kCases[] = {
  {"samsung_ac", SAMSUNG_AC, -1},
  {"lg_akb75215403", LG2, 2}, {"lg_akb74955603", LG2, 3},
  {"lg_akb73757604", LG2, 4}, {"lg_6711a20083v", LG, 5},
  {"daikin", DAIKIN, -1}, {"daikin2", DAIKIN2, -1},
  {"daikin152", DAIKIN152, -1}, {"daikin160", DAIKIN160, -1},
  {"daikin176", DAIKIN176, -1}, {"daikin216", DAIKIN216, -1},
  {"daikin128", DAIKIN128, -1}, {"daikin64", DAIKIN64, -1},
  {"daikin312", DAIKIN312, -1},
  {"voltas_122lzf", VOLTAS, 1},
  {"hitachi_ac", HITACHI_AC, -1}, {"hitachi_ac1_a", HITACHI_AC1, 1},
  {"hitachi_ac1_b", HITACHI_AC1, 2}, {"hitachi_ac264", HITACHI_AC264, -1},
  {"hitachi_ac296", HITACHI_AC296, -1}, {"hitachi_ac344", HITACHI_AC344, -1},
  {"hitachi_ac424", HITACHI_AC424, -1},
  {"panasonic_lke", PANASONIC_AC, 1}, {"panasonic_nke", PANASONIC_AC, 2},
  {"panasonic_dke", PANASONIC_AC, 3}, {"panasonic_jke", PANASONIC_AC, 4},
  {"panasonic_ckp", PANASONIC_AC, 5}, {"panasonic_rkr", PANASONIC_AC, 6},
  {"panasonic_ac32", PANASONIC_AC32, -1},
  {"whirlpool_dg11j13a", WHIRLPOOL_AC, 1},
  {"whirlpool_dg11j191", WHIRLPOOL_AC, 2},
  {"carrier_ac64", CARRIER_AC64, -1},
  {"toshiba_ac", TOSHIBA_AC, -1},
  {"haier_ac", HAIER_AC, -1}, {"haier_yrw02", HAIER_AC_YRW02, -1},
  {"haier_ac160", HAIER_AC160, -1}, {"haier_ac176_a", HAIER_AC176, 1},
  {"haier_ac176_b", HAIER_AC176, 2},
  {"mitsubishi_ac", MITSUBISHI_AC, -1}, {"mitsubishi112", MITSUBISHI112, -1},
  {"mitsubishi136", MITSUBISHI136, -1},
  {"gree_yaw1f", GREE, 1}, {"gree_ybofb", GREE, 2}, {"gree_yx1fsf", GREE, 3},
  {"coolix", COOLIX, -1}, {"midea", MIDEA, -1},
  {"tcl112_tac09chsd", TCL112AC, 1}, {"tcl112_gz055be1", TCL112AC, 2},
  {"kelon", KELON, -1}, {"kelvinator", KELVINATOR, -1},
};

// App state space (must match AcState.kt / CodePack.kt).
static const stdAc::opmode_t kModes[5] = {
  stdAc::opmode_t::kAuto, stdAc::opmode_t::kCool, stdAc::opmode_t::kHeat,
  stdAc::opmode_t::kDry, stdAc::opmode_t::kFan};
static const stdAc::fanspeed_t kFans[4] = {
  stdAc::fanspeed_t::kAuto, stdAc::fanspeed_t::kLow,
  stdAc::fanspeed_t::kMedium, stdAc::fanspeed_t::kHigh};
static const int kTemps = 15;       // 16..30 C
static const int kSleepOnMins = 480;
// "Swing off" position. kOff normally; kMiddle (fixed vane) for protocols
// where IRac maps kOff to auto (so swing would otherwise be uncontrollable).
static stdAc::swingv_t g_swingOff = stdAc::swingv_t::kOff;
static const int kStates = 2 * 5 * kTemps * 4 * 2 * 2 * 2;  // 4800

static stdAc::state_t makeState(const Case& c, int idx) {
  // idx = ((((((power*5+mode)*15+t)*4+fan)*2+swing)*2+turbo)*2+sleep)
  int sleep = idx % 2; idx /= 2;
  int turbo = idx % 2; idx /= 2;
  int swing = idx % 2; idx /= 2;
  int fan = idx % 4; idx /= 4;
  int t = idx % kTemps; idx /= kTemps;
  int mode = idx % 5; idx /= 5;
  int power = idx;
  stdAc::state_t s;
  IRac::initState(&s, c.proto, c.model, power, kModes[mode], 16 + t,
                  true, kFans[fan],
                  swing ? stdAc::swingv_t::kAuto : g_swingOff,
                  stdAc::swingh_t::kOff,
                  false /*quiet*/, turbo, false /*econo*/, true /*light*/,
                  false /*filter*/, false /*clean*/, false /*beep*/,
                  sleep ? kSleepOnMins : -1, -1 /*clock*/);
  return s;
}

// Change-mask bits: 1=power changed, 2=swing changed, 4=turbo changed,
// 8=sleep changed (relative to the previously sent state).
static stdAc::state_t makePrev(const stdAc::state_t& d, int mask) {
  stdAc::state_t p = d;
  if (mask & 1) p.power = !d.power;
  if (mask & 2) p.swingv = (d.swingv == g_swingOff)
      ? stdAc::swingv_t::kAuto : g_swingOff;
  if (mask & 4) p.turbo = !d.turbo;
  if (mask & 8) p.sleep = (d.sleep >= 0) ? -1 : kSleepOnMins;
  return p;
}

static uint64_t fnv(const std::vector<uint32_t>& v) {
  uint64_t h = 1469598103934665603ULL;
  for (uint32_t x : v) {
    for (int b = 0; b < 4; b++) {
      h ^= (x >> (8 * b)) & 0xFF;
      h *= 1099511628211ULL;
    }
  }
  return h;
}

static void put8(std::vector<uint8_t>& o, uint32_t v) { o.push_back(v & 0xFF); }
static void put16(std::vector<uint8_t>& o, uint32_t v) { put8(o, v); put8(o, v >> 8); }
static void put32(std::vector<uint8_t>& o, uint32_t v) { put16(o, v); put16(o, v >> 16); }

int main() {
  IRac irac(0);
  IRrecv irrecv(1);
  system("mkdir -p packs verify");
  for (const Case& c : kCases) {
    // Pick the swing-off representation.
    g_swingOff = stdAc::swingv_t::kOff;
    {
      bool differs = false;
      for (int i = kStates / 2; i < kStates && !differs; i += 2 * 2 * 2) {
        stdAc::state_t a = makeState(c, i), b = makeState(c, i + 4);  // swing bit
        g_cap.clear(); g_cap_on = true; irac.sendAc(a, &a);
        std::vector<uint32_t> sa = g_cap; g_cap.clear(); irac.sendAc(b, &b);
        std::vector<uint32_t> sb = g_cap; g_cap.clear(); irac.sendAc(a, &b);
        g_cap_on = false;  // steady-state difference OR a swing toggle message
        differs = (sa != sb) || (sa != g_cap);
      }
      if (!differs) g_swingOff = stdAc::swingv_t::kMiddle;
    }
    std::vector<std::vector<uint32_t>> sig(kStates * 16);
    uint32_t freq = 0;
    for (int i = 0; i < kStates; i++) {
      stdAc::state_t d = makeState(c, i);
      for (int m = 0; m < 16; m++) {
        stdAc::state_t p = makePrev(d, m);
        g_cap.clear(); g_cap_on = true;
        irac.sendAc(d, &p);
        g_cap_on = false;
        if (!freq) freq = g_cap_freq;
        sig[i * 16 + m] = g_cap;
      }
    }
    // Which change bits ever matter?
    int relevant = 0;
    for (int b = 0; b < 4; b++)
      for (int k = 0; k < kStates * 16 && !(relevant & (1 << b)); k++)
        if (sig[k] != sig[(k / 16) * 16 + ((k % 16) ^ (1 << b))])
          relevant |= 1 << b;
    std::vector<int> bits;
    for (int b = 0; b < 4; b++) if (relevant & (1 << b)) bits.push_back(b);
    int maskCount = 1 << bits.size();

    // Unique signals + key table.
    std::map<std::vector<uint32_t>, uint32_t> ids;
    std::vector<const std::vector<uint32_t>*> uniq;
    std::vector<uint32_t> table;
    for (int i = 0; i < kStates; i++)
      for (int cm = 0; cm < maskCount; cm++) {
        int m = 0;
        for (size_t j = 0; j < bits.size(); j++)
          if (cm & (1 << j)) m |= 1 << bits[j];
        const std::vector<uint32_t>& s = sig[i * 16 + m];
        auto it = ids.find(s);
        uint32_t id;
        if (it == ids.end()) {
          id = uniq.size(); ids[s] = id;
          uniq.push_back(&ids.find(s)->first);
        } else {
          id = it->second;
        }
        table.push_back(id);
      }
    // Pair alphabet.
    std::map<std::pair<uint32_t, uint32_t>, uint32_t> pairCount;
    auto pairAt = [](const std::vector<uint32_t>& s, size_t i) {
      return std::make_pair(s[i], i + 1 < s.size() ? s[i + 1] : 0u);
    };
    for (auto* s : uniq)
      for (size_t i = 0; i < s->size(); i += 2) pairCount[pairAt(*s, i)]++;
    std::vector<std::pair<uint32_t, std::pair<uint32_t, uint32_t>>> byFreq;
    for (auto& kv : pairCount) byFreq.push_back({kv.second, kv.first});
    std::sort(byFreq.begin(), byFreq.end(), [](auto& a, auto& b) {
      return a.first != b.first ? a.first > b.first : a.second < b.second; });
    if (byFreq.size() > 0xF0) { fprintf(stderr, "%s: too many pairs\n", c.id); return 1; }
    std::map<std::pair<uint32_t, uint32_t>, uint8_t> pairId;
    for (size_t i = 0; i < byFreq.size(); i++) pairId[byFreq[i].second] = i;
    const uint8_t B0 = 0, B1 = byFreq.size() > 1 ? 1 : 0;

    std::vector<uint8_t> out;
    out.insert(out.end(), {'A', 'C', 'I', 'R'});
    put8(out, 1);                 // version
    put32(out, freq);
    put8(out, relevant);
    put16(out, byFreq.size());
    for (auto& p : byFreq) { put32(out, p.second.first); put32(out, p.second.second); }
    put32(out, uniq.size());
    for (auto* s : uniq) {
      std::vector<uint8_t> enc;
      std::vector<uint8_t> ps;
      for (size_t i = 0; i < s->size(); i += 2) ps.push_back(pairId[pairAt(*s, i)]);
      size_t i = 0;
      while (i < ps.size()) {
        size_t j = i;
        while (j < ps.size() && (ps[j] == B0 || ps[j] == B1) && j - i < 0xFFFF) j++;
        if (j - i >= 8) {     // bit run token
          size_t n = j - i;
          enc.push_back(0xFF); enc.push_back(n & 0xFF); enc.push_back(n >> 8);
          for (size_t k = 0; k < n; k += 8) {
            uint8_t byte = 0;
            for (size_t q = 0; q < 8 && k + q < n; q++)
              if (ps[i + k + q] == B1) byte |= 1 << q;
            enc.push_back(byte);
          }
          i = j;
        } else {
          enc.push_back(ps[i]); i++;
        }
      }
      put16(out, enc.size());
      out.insert(out.end(), enc.begin(), enc.end());
    }
    put32(out, table.size());
    for (uint32_t id : table) put16(out, id);

    std::string path = std::string("packs/") + c.id + ".acir";
    FILE* f = fopen(path.c_str(), "wb");
    fwrite(out.data(), 1, out.size(), f); fclose(f);

    // Full verification hashes over all 16 masks.
    path = std::string("verify/") + c.id + ".fnv";
    f = fopen(path.c_str(), "wb");
    for (int k = 0; k < kStates * 16; k++) {
      uint64_t h = fnv(sig[k]);
      fwrite(&h, 8, 1, f);
    }
    fclose(f);

    // Round-trip: does the library's own decoder recognise each unique signal
    // (first message) as the intended protocol?
    int ok = 0, empty = 0;
    for (auto* s : uniq) {
      if (s->empty()) { empty++; continue; }
      IRsendTest t(0);
      t.enableIROut(38);
      for (size_t i = 0; i < s->size(); i++)
        if (i % 2 == 0) t.mark((*s)[i]); else t.space((*s)[i]);
      t.makeDecodeResult();
      if (irrecv.decode(&t.capture) && t.capture.decode_type == c.proto) ok++;
    }
    printf("%s%-20s proto=%-15s freq=%u uniq=%zu bits=%x pairs=%zu pack=%zuB decodeOK=%d/%zu empty=%d\n",
           g_swingOff == stdAc::swingv_t::kMiddle ? "[swingOff=middle] " : "", c.id, typeToString(c.proto).c_str(), freq, uniq.size(), relevant,
           byFreq.size(), out.size(), ok, uniq.size() - empty, empty);
    fflush(stdout);
  }
  return 0;
}
