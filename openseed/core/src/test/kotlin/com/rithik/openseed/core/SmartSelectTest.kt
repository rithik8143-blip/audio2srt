package com.rithik.openseed.core

import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentFile
import com.rithik.openseed.core.torrent.SmartSelect
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SmartSelectTest {
    private fun f(vararg p: String) = p.map { TorrentFile("item/$it", 1000) }

    @Test fun librivoxPicksFullQualityMp3() {
        val files = f("a_01.mp3", "a_01_64kb.mp3", "a_01.ogg", "a_02.mp3", "a_02_64kb.mp3", "a_meta.xml", "a_files.xml", "__ia_thumb.jpg", "a.m4b").toMutableList()
        files.removeAt(8) // no m4b -> mp3
        val sel = SmartSelect.defaultSelection(files, Category.AUDIOBOOKS)!!
        assertEquals(setOf("item/a_01.mp3", "item/a_02.mp3"), sel.map { files[it].path }.toSet())
    }

    @Test fun prefersM4bWhenPresent() {
        val files = f("a_01.mp3", "a_02.mp3", "a.m4b", "a_meta.xml")
        assertEquals(setOf("item/a.m4b"), SmartSelect.defaultSelection(files, Category.AUDIOBOOKS)!!.map { files[it].path }.toSet())
    }

    @Test fun bookPrefersEpubAndDropsOcrJunk() {
        val files = f("b.pdf", "b.epub", "b_djvu.txt", "b_abbyy.gz", "b_jp2.zip")
        assertEquals(setOf("item/b.epub"), SmartSelect.defaultSelection(files, Category.BOOKS)!!.map { files[it].path }.toSet())
    }

    @Test fun softwareKeepsEverythingButHousekeeping() {
        assertNull(SmartSelect.defaultSelection(f("x.iso", "x.sha256"), Category.SOFTWARE))
        val files = f("x.iso", "x_meta.xml")
        assertEquals(setOf(0), SmartSelect.defaultSelection(files, Category.SOFTWARE))
    }
}
