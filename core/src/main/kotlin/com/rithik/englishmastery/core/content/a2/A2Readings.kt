package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ReadingPassage

/** A2 reading texts (longer stories, emails, notices, articles and opinions) with five questions each. */
internal object A2Readings {
    val texts = A2Texts1.all + A2Texts2.all + A2Texts3.all + A2Texts4.all + A2Texts5.all +
        A2Texts6.all + A2Texts7.all + A2Texts8.all + A2Texts9.all + A2Texts10.all

    val passages: List<ReadingPassage> = A1Readings.build(texts, CefrLevel.A2, "rd-a2-")
}
