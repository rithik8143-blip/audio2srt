"""Adds a global capture hook to IRremoteESP8266's test/IRsend_test.h so that
every mark()/space() emitted by any AC class is recorded by gen.cpp."""
import sys
src = open(sys.argv[1]).read()
src = src.replace('#define OUTPUT_BUF 10000U', '''
#include <vector>
extern std::vector<uint32_t> g_cap;
extern uint32_t g_cap_freq;
extern bool g_cap_on;
#define OUTPUT_BUF 10000U''', 1)
src = src.replace('''  uint16_t mark(uint16_t usec) {
    IRtimer::add(usec);''', '''  uint16_t mark(uint16_t usec) {
    if (g_cap_on && usec) {
      if (g_cap.empty()) g_cap_freq = _freq_unittest;
      if (g_cap.size() % 2 == 0) g_cap.push_back(usec); else g_cap.back() += usec;
    }
    IRtimer::add(usec);''', 1)
src = src.replace('''  void space(uint32_t time) {
    IRtimer::add(time);''', '''  void space(uint32_t time) {
    if (g_cap_on && time && !g_cap.empty()) {
      if (g_cap.size() % 2 == 1) g_cap.push_back(time); else g_cap.back() += time;
    }
    IRtimer::add(time);''', 1)
assert src.count('g_cap_on') >= 3, "IRsend_test.h layout changed - update patch_hook.py"
open(sys.argv[2], 'w').write(src)
