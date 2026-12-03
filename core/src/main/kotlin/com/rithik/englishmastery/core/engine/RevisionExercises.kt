package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.content.CurriculumData
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.VocabWord

/** Builds revision exercises from the learner's own data: their mistakes, words and weak rules. */
object RevisionExercises {

    /** Turn a stored mistake into a "correct your own sentence" exercise. */
    fun forMistake(
        mistakeId: Long, original: String, corrected: String, wrongPart: String, rightPart: String,
        category: MistakeCategory, ruleId: String?, why: String, skill: Skill, level: CefrLevel,
    ): Exercise {
        val useSentence = TextTools.wordCount(original) in 2..35 && corrected.isNotBlank() &&
            TextTools.normalize(original) != TextTools.normalize(corrected)
        return if (useSentence) {
            Exercise("mistake-$mistakeId", ExerciseType.CORRECT_SENTENCE, skill, level,
                "You wrote this earlier. Correct it.", original, answers = listOf(corrected),
                category = category, ruleIds = listOfNotNull(ruleId), explanation = why, reference = corrected)
        } else {
            Exercise("mistake-$mistakeId", ExerciseType.CORRECT_SENTENCE, skill, level,
                "Fix this part of an earlier answer.", wrongPart, answers = listOf(rightPart),
                category = category, ruleIds = listOfNotNull(ruleId), explanation = why, reference = rightPart)
        }
    }

    /** A context gap-fill for a vocabulary word (falls back to meaning recall). */
    fun forVocab(w: VocabWord, seed: Int): Exercise {
        val m = Regex("\\b(" + Regex.escape(w.word) + "\\w*)\\b", RegexOption.IGNORE_CASE).find(w.example)
        return if (m != null && seed % 2 == 0) {
            Exercise("vocab-${w.word}", ExerciseType.FILL_BLANK, Skill.VOCABULARY, w.level, "Complete the sentence with the right word.",
                w.example.replaceRange(m.range, CorrectionEngine.BLANK), answers = listOf(m.value),
                category = MistakeCategory.VOCABULARY, hint = "Meaning: ${w.meaning}", explanation = w.example, strict = true)
        } else {
            Exercise("vocab-${w.word}", ExerciseType.FREE_SENTENCE, Skill.VOCABULARY, w.level, "Use the word in a sentence.",
                "Write a sentence using '${w.word}' (${w.meaning}).", reference = w.example,
                requirements = listOf(com.rithik.englishmastery.core.model.Requirement.ContainsAny(
                    listOf(w.word.lowercase(), w.word.lowercase() + "s", w.word.lowercase() + "ed", w.word.lowercase() + "d", w.word.lowercase() + "ing"),
                    "Uses '${w.word}'"), com.rithik.englishmastery.core.model.Requirement.MinWords(6)),
                category = MistakeCategory.VOCABULARY)
        }
    }

    /** A closed exercise that practises a rule, avoiding [avoidId] when possible. */
    fun forRule(data: CurriculumData, ruleId: String, maxLevel: CefrLevel, seed: Int, avoidId: String? = null): Exercise? {
        val pool = data.exercisesForRule(ruleId).filter { !it.openEnded && it.level.ordinal <= maxLevel.ordinal }
            .ifEmpty { data.exercisesForRule(ruleId).filter { !it.openEnded } }
        if (pool.isEmpty()) return null
        val candidates = pool.filter { it.id != avoidId }.ifEmpty { pool }
        return candidates[Math.floorMod(seed, candidates.size)]
    }
}
