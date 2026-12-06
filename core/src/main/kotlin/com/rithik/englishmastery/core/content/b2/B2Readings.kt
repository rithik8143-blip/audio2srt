package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ReadingPassage

/** B2 reading texts (articles, analyses, essays, interviews, reports and stories) with six questions each. */
internal object B2Readings {
    val texts = B2Texts1.all + B2Texts2.all + B2Texts3.all + B2Texts4.all + B2Texts5.all + B2Texts6.all + B2Texts7.all + B2Texts8.all + B2Texts9.all + B2Texts10.all + B2Texts11.all + B2Texts12.all

    val passages: List<ReadingPassage> = A1Readings.build(texts, CefrLevel.B2, "rd-b2-")
}
