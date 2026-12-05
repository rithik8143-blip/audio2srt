package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ReadingPassage

/** B1 reading texts (articles, stories, emails, interviews, notices and opinions) with six questions each. */
internal object B1Readings {
    val texts = B1Texts1.all + B1Texts2.all + B1Texts3.all + B1Texts4.all + B1Texts5.all + B1Texts6.all + B1Texts7.all + B1Texts8.all + B1Texts9.all + B1Texts10.all + B1Texts11.all + B1Texts12.all

    val passages: List<ReadingPassage> = A1Readings.build(texts, CefrLevel.B1, "rd-b1-")
}
