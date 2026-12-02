// Verifies every code pack decodes to EXACTLY the timings produced by the
// IRremoteESP8266 reference implementation, for every (state, change-mask) key.
// Usage: kotlin VerifyPacksKt <assets/codes dir> <codegen verify dir> [golden-out-file]
import com.universalac.remote.core.AcState
import com.universalac.remote.core.CodePack
import java.io.File
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

fun fnv(t: IntArray): Long {
    var h = 1469598103934665603L // same seed as gen.cpp
    for (x in t) for (b in 0 until 4) {
        h = h xor ((x ushr (8 * b)) and 0xFF).toLong()
        h *= 1099511628211L
    }
    return h
}

fun main(args: Array<String>) {
    val packDir = File(args[0]); val verDir = File(args[1])
    val golden = if (args.size > 2) File(args[2]).printWriter() else null
    var totalKeys = 0L; var failures = 0
    val rnd = java.util.Random(42)
    for (f in packDir.listFiles()!!.filter { it.name.endsWith(".acir.gz") }.sortedBy { it.name }) {
        val id = f.name.removeSuffix(".acir.gz")
        val pack = CodePack.parse(id, FileInputStream(f))
        val hashes = ByteBuffer.wrap(File(verDir, "$id.fnv").readBytes()).order(ByteOrder.LITTLE_ENDIAN)
        var bad = 0
        val cache = HashMap<Int, Long>()
        for (s in 0 until AcState.STATE_COUNT) for (m in 0 until 16) {
            val expected = hashes.getLong((s * 16 + m) * 8)
            val sid = pack.signalId(s, m)
            val got = cache.getOrPut(sid) { fnv(pack.timings(sid)) }
            if (got != expected) bad++
            totalKeys++
            if (golden != null && rnd.nextInt(800) == 0) golden.println("$id $s $m $expected")
        }
        failures += bad
        println(String.format("%-20s keys=%d mismatches=%d freq=%d temps=%s swing=%b turbo=%b sleep=%b",
            id, AcState.STATE_COUNT * 16, bad, pack.frequency, pack.tempRange, pack.supportsSwing, pack.supportsTurbo, pack.supportsSleep))
    }
    golden?.close()
    println("TOTAL keys checked=$totalKeys failures=$failures")
    if (failures != 0) System.exit(1)
}
