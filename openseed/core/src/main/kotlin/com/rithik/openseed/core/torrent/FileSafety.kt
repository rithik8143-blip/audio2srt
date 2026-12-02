package com.rithik.openseed.core.torrent

import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentFile

data class SafetyIssue(val level: Level, val message: String, val path: String? = null) {
    enum class Level { INFO, WARNING, DANGER }
}

data class SafetyReport(val issues: List<SafetyIssue>) {
    val worst: SafetyIssue.Level? get() = issues.maxOfOrNull { it.level }
    val isDangerous: Boolean get() = worst == SafetyIssue.Level.DANGER
}

/** Heuristics that flag executables and common malware tricks inside torrents. */
object FileSafety {
    val executableExt = setOf(
        "exe", "msi", "bat", "cmd", "com", "scr", "pif", "vbs", "vbe", "js", "jse", "wsf", "wsh", "ps1", "psm1",
        "hta", "cpl", "jar", "apk", "xapk", "apks", "dll", "lnk", "reg", "sh", "run", "app", "dmg", "pkg", "deb",
        "rpm", "appimage", "msix", "appx", "iso", "img",
    )
    private val windowsOnlyDangerous = setOf("scr", "pif", "vbs", "vbe", "js", "jse", "wsf", "wsh", "hta", "cpl", "lnk", "reg", "com", "bat", "cmd", "ps1", "psm1")
    private val mediaExt = setOf(
        "mp4", "mkv", "avi", "mov", "wmv", "webm", "ogv", "mpg", "mpeg", "m4v", "mp3", "m4a", "m4b", "ogg", "opus", "flac",
        "wav", "aac", "pdf", "epub", "mobi", "azw3", "txt", "djvu", "cbz", "cbr", "jpg", "jpeg", "png", "srt", "doc", "docx",
    )
    private val disguisedRe = Regex("\\.(${mediaExt.joinToString("|")})\\s*\\.(exe|scr|pif|com|bat|cmd|vbs|js|lnk|hta|jar|apk|msi)$", RegexOption.IGNORE_CASE)
    private val rtlo = '‮'

    fun ext(path: String): String = path.substringAfterLast('/').substringAfterLast('.', "").lowercase()

    fun check(files: List<TorrentFile>, category: Category?): SafetyReport {
        val issues = mutableListOf<SafetyIssue>()
        val softwareExpected = category == Category.SOFTWARE || category == Category.EDUCATION || category == null
        for (f in files) {
            val name = f.path.substringAfterLast('/')
            when {
                name.contains(rtlo) ->
                    issues += SafetyIssue(SafetyIssue.Level.DANGER, "File name uses a hidden right-to-left character to fake its extension", f.path)
                disguisedRe.containsMatchIn(name) ->
                    issues += SafetyIssue(SafetyIssue.Level.DANGER, "Executable disguised as a media/document file", f.path)
                ext(name) in executableExt -> {
                    val e = ext(name)
                    val level = when {
                        !softwareExpected && e in setOf("iso", "img", "dmg", "deb", "rpm") -> SafetyIssue.Level.WARNING
                        !softwareExpected -> SafetyIssue.Level.DANGER
                        e in windowsOnlyDangerous -> SafetyIssue.Level.WARNING
                        else -> SafetyIssue.Level.INFO
                    }
                    val msg = if (softwareExpected) "Program/installer (.$e) – only run it if you trust the publisher and the checksum matches"
                    else "Unexpected program (.$e) inside ${category?.label?.lowercase() ?: "content"} – media should never need to be executed"
                    issues += SafetyIssue(level, msg, f.path)
                }
                name.equals("password.txt", true) || name.contains("password", true) && ext(name) == "txt" ->
                    issues += SafetyIssue(SafetyIssue.Level.WARNING, "Contains a password note – a common sign of malware archives", f.path)
            }
        }
        val archives = files.count { ext(it.path) in setOf("zip", "rar", "7z") }
        if (category in setOf(Category.MOVIES, Category.TV) && archives > 0 && files.none { ext(it.path) in mediaExt }) {
            issues += SafetyIssue(SafetyIssue.Level.WARNING, "Video content packed only inside archives – check contents before opening")
        }
        if (category in setOf(Category.MOVIES, Category.TV, Category.DOCUMENTARIES)) {
            val video = files.filter { ext(it.path) in setOf("mp4", "mkv", "avi", "mov", "webm", "ogv", "mpg", "mpeg", "m4v") }
            if (video.isNotEmpty() && video.sumOf { it.size } in 1 until 5L * 1024 * 1024) {
                issues += SafetyIssue(SafetyIssue.Level.WARNING, "Video files are suspiciously small (under 5 MB)")
            }
        }
        return SafetyReport(issues.sortedByDescending { it.level })
    }

    fun isExecutable(path: String): Boolean = ext(path) in executableExt || disguisedRe.containsMatchIn(path.substringAfterLast('/'))
}
