package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.Framework
import com.rithik.englishmastery.core.model.GrammarRule
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.SpeakingPrompt
import com.rithik.englishmastery.core.model.TopicTriple
import com.rithik.englishmastery.core.model.VocabWord

/** Placement test sections. */
enum class PlacementSection(val title: String, val skill: Skill?) {
    GRAMMAR("Grammar application", Skill.GRAMMAR),
    VOCABULARY("Vocabulary", Skill.VOCABULARY),
    SENTENCE("Sentence construction", Skill.SENTENCE),
    ORGANIZING("Thought organization", Skill.ORGANIZING),
    READING("Reading comprehension", Skill.READING),
    WRITING("Writing", null),
    SPEAKING("Speaking (optional)", Skill.SPEAKING),
}

data class PlacementItem(val section: PlacementSection, val exercise: Exercise, val passageId: String? = null)

/** All built-in learning content, plus lookups. */
class CurriculumData(
    val lessons: List<Lesson>,
    val rules: List<GrammarRule>,
    val vocabulary: List<VocabWord>,
    val readings: List<ReadingPassage>,
    val speaking: List<SpeakingPrompt>,
    val topics: List<TopicTriple>,
    val frameworks: List<Framework>,
    val placement: List<PlacementItem>,
    val placementPassages: List<ReadingPassage>,
    /** Prompts used outside the speaking library (e.g. the placement speaking task). */
    val extraPrompts: List<SpeakingPrompt> = emptyList(),
) {
    private val lessonById = lessons.associateBy { it.id }
    private val ruleById = rules.associateBy { it.id }
    private val exerciseIndex: Map<String, Exercise> by lazy {
        buildMap {
            lessons.forEach { l -> l.exercises.forEach { put(it.id, it) } }
            readings.forEach { r -> r.questions.forEach { put(it.id, it) } }
            placementPassages.forEach { r -> r.questions.forEach { put(it.id, it) } }
            placement.forEach { put(it.exercise.id, it.exercise) }
        }
    }
    private val passageByQuestion: Map<String, ReadingPassage> by lazy {
        buildMap {
            (readings + placementPassages).forEach { p -> p.questions.forEach { put(it.id, p) } }
        }
    }
    private val lessonByExercise: Map<String, Lesson> by lazy {
        buildMap { lessons.forEach { l -> l.exercises.forEach { put(it.id, l) } } }
    }

    fun lesson(id: String): Lesson? = lessonById[id]
    fun rule(id: String?): GrammarRule? = id?.let { ruleById[it] }
    fun exercise(id: String): Exercise? = exerciseIndex[id]
    fun passageFor(exerciseId: String): ReadingPassage? = passageByQuestion[exerciseId]
    fun lessonFor(exerciseId: String): Lesson? = lessonByExercise[exerciseId]
    fun reading(id: String): ReadingPassage? = readings.firstOrNull { it.id == id } ?: placementPassages.firstOrNull { it.id == id }
    fun speakingPrompt(id: String): SpeakingPrompt? = speaking.firstOrNull { it.id == id } ?: extraPrompts.firstOrNull { it.id == id }
    fun word(w: String): VocabWord? = vocabulary.firstOrNull { it.word.equals(w, ignoreCase = true) }

    fun lessons(module: Module): List<Lesson> = lessons.filter { it.module == module }.sortedWith(compareBy({ it.level }, { it.order }))
    fun lessons(module: Module, level: CefrLevel): List<Lesson> = lessons(module).filter { it.level == level }

    /** Every exercise (from any lesson) that practises a rule. Used for "additional practice". */
    fun exercisesForRule(ruleId: String): List<Exercise> =
        lessons.flatMap { it.exercises }.filter { ruleId in it.ruleIds }

    /** Lesson that teaches a rule, if any. */
    fun lessonForRule(ruleId: String): Lesson? = lessons.firstOrNull { ruleId in it.ruleIds }

    val allExercises: List<Exercise> get() = exerciseIndex.values.toList()
}
