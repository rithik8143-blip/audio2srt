package com.rithik.englishmastery.data

import android.content.Context
import androidx.room.withTransaction
import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.content.CurriculumData
import com.rithik.englishmastery.core.engine.AssessmentBuilder
import com.rithik.englishmastery.core.engine.AssessmentType
import com.rithik.englishmastery.core.engine.Correction
import com.rithik.englishmastery.core.engine.DailyPlan
import com.rithik.englishmastery.core.engine.DailyPlanner
import com.rithik.englishmastery.core.engine.Evidence
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.MasteryEngine
import com.rithik.englishmastery.core.engine.MasteryPolicy
import com.rithik.englishmastery.core.engine.PlacementProfile
import com.rithik.englishmastery.core.engine.PlannerInput
import com.rithik.englishmastery.core.engine.RevisionExercises
import com.rithik.englishmastery.core.engine.RevisionScheduler
import com.rithik.englishmastery.core.engine.LessonSets
import com.rithik.englishmastery.core.engine.RevisionState
import com.rithik.englishmastery.core.engine.RevisionType
import com.rithik.englishmastery.core.engine.Verdict
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Severity
import com.rithik.englishmastery.core.model.Skill
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.time.LocalDate

@Serializable
data class StoredStep(val level: String, val months: Int, val focus: List<String>)

@Serializable
data class MistakeCount(val category: String, val count: Int)

/** The placement profile as stored on the device. */
@Serializable
data class StoredProfile(
    val skillLevels: Map<String, String>,
    val writingLevel: String,
    val overall: String,
    val sectionScores: Map<String, Double>,
    val strongest: List<String>,
    val weakest: List<String>,
    val recurringMistakes: List<MistakeCount>,
    val recommendedLessonIds: List<String>,
    val roadmap: List<StoredStep>,
    val notes: List<String>,
    val createdAt: Long,
)

data class AssessmentOutcome(
    val id: Long,
    val type: AssessmentType,
    val level: CefrLevel,
    val sections: Map<Skill, Double>,
    val overall: Double,
    val passed: Boolean?,
    val weaknesses: List<Skill>,
    val promotedTo: CefrLevel?,
)

/** A queued revision exercise together with the revision item it reviews. */
data class RevisionTask(val exercise: Exercise, val key: String?)

class LearningRepository(private val context: Context, val db: AppDatabase, val settings: SettingsStore) {
    val dao = db.dao()
    val data: CurriculumData get() = Curriculum.data
    val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    fun now() = System.currentTimeMillis()
    fun today(): Long = LocalDate.now().toEpochDay()

    // ------------------------------------------------------------------ skill levels

    private fun toLevels(list: List<SkillLevelEntity>): Map<Skill, CefrLevel> =
        Skill.entries.associateWith { s -> list.firstOrNull { it.skill == s.name }?.let { CefrLevel.parse(it.level) } ?: CefrLevel.A1 }

    val skillLevels: Flow<Map<Skill, CefrLevel>> = dao.skillLevels().map(::toLevels)
    suspend fun skillLevelsNow(): Map<Skill, CefrLevel> = toLevels(dao.skillLevelsNow())

    fun overall(levels: Map<Skill, CefrLevel>): CefrLevel =
        Skill.primarySkills.map { levels[it] ?: CefrLevel.A1 }.minBy { it.ordinal }

    private suspend fun setLevels(levels: Map<Skill, CefrLevel>) {
        val t = now()
        levels.forEach { (s, l) -> dao.upsertSkillLevel(SkillLevelEntity(s.name, l.name, t)) }
    }

    // ------------------------------------------------------------------ evidence & mastery

    fun toEvidence(list: List<EvidenceEntity>): List<Evidence> = list.mapNotNull { e ->
        val skill = runCatching { Skill.valueOf(e.skill) }.getOrNull() ?: return@mapNotNull null
        val level = CefrLevel.parse(e.level) ?: return@mapNotNull null
        val source = runCatching { EvidenceSource.valueOf(e.source) }.getOrNull() ?: EvidenceSource.EXERCISE
        Evidence(skill, level, e.score, source, e.createdAt)
    }

    val evidence: Flow<List<Evidence>> = dao.evidenceFlow().map(::toEvidence)

    private suspend fun addEvidence(skill: Skill, level: CefrLevel, score: Double, source: EvidenceSource) {
        dao.insertEvidence(EvidenceEntity(skill = skill.name, level = level.name, score = score.coerceIn(0.0, 1.0), source = source.name, createdAt = now()))
    }

    // ------------------------------------------------------------------ results

    /**
     * Store the outcome of one answered exercise: the attempt, evidence for mastery, every individual
     * mistake (in the Mistake Library) and the revision schedule.
     */
    suspend fun recordResult(
        ex: Exercise, answer: String, correction: Correction, finalScore: Double, source: EvidenceSource,
        lessonId: String?, revisionKey: String?,
    ) = db.withTransaction {
        val t = now()
        dao.insertAttempt(AttemptEntity(exerciseId = ex.id, lessonId = lessonId, skill = ex.skill.name, level = ex.level.name,
            source = source.name, verdict = correction.verdict.name, score = finalScore, answer = answer, createdAt = t))
        val evidenceSource = if (ex.openEnded && source == EvidenceSource.EXERCISE) EvidenceSource.SELF_RATED else source
        addEvidence(ex.skill, ex.level, finalScore, evidenceSource)

        val generated = ex.id.startsWith("mistake-") || ex.id.startsWith("vocab-") || ex.id.startsWith("drill-")
        val errors = correction.findings.filter { it.severity == Severity.ERROR }
        for (f in errors) {
            val existing = dao.mistakeBySignature(f.signature)
            val rule = data.rule(f.ruleId)
            val m = MistakeEntity(
                id = existing?.id ?: 0, signature = f.signature, exerciseId = ex.id, category = f.category.name, ruleId = f.ruleId,
                original = correction.original.ifBlank { answer }, corrected = correction.corrected ?: f.right,
                wrongPart = f.wrong, rightPart = f.right, explanation = f.why, ruleText = rule?.rule,
                exerciseCategory = ex.type.title, skill = ex.skill.name, level = ex.level.name,
                firstSeen = existing?.firstSeen ?: t, lastSeen = t, count = (existing?.count ?: 0) + 1,
                status = if (existing == null) "NEW" else "REVISING",
            )
            val id = if (existing == null) dao.upsertMistake(m) else { dao.upsertMistake(m); existing.id }
            val mistakeId = if (existing == null && id > 0) id else existing?.id ?: dao.mistakeBySignature(f.signature)?.id ?: continue
            // Choice and ordering tasks are revised by asking the original question again (the "ex:" item below);
            // written answers are revised as "correct your own sentence".
            val rewritable = ex.type != ExerciseType.MULTIPLE_CHOICE && ex.type != ExerciseType.ORDER_IDEAS
            if (!ex.id.startsWith("mistake-") && rewritable) bumpMistake("mistake:$mistakeId", RevisionType.MISTAKE, mistakeId.toString(), ex.skill, ex.difficulty, t)
            f.ruleId?.let { bumpMistake("rule:$it", RevisionType.RULE, it, ex.skill, ex.difficulty, t) }
        }
        if (!correction.verdict.countsAsCorrect && !generated && correction.verdict != Verdict.CANNOT_ASSESS) {
            bumpMistake("ex:${ex.id}", RevisionType.EXERCISE, ex.id, ex.skill, ex.difficulty, t)
        }

        // Review the item this exercise was revising.
        val q = RevisionScheduler.qualityFor(correction.verdict, finalScore)
        val keys = listOfNotNull(revisionKey, "ex:${ex.id}".takeIf { correction.verdict.countsAsCorrect })
        for (key in keys.distinct()) {
            val r = dao.revision(key) ?: continue
            if (key == "ex:${ex.id}" && key != revisionKey && r.dueAt > t) continue
            val reviewed = RevisionScheduler.review(r.toState(), q, t)
            dao.upsertRevision(reviewed.toEntity())
            if (key.startsWith("mistake:") && q >= 4 && reviewed.repetitions >= 2) {
                key.removePrefix("mistake:").toLongOrNull()?.let { id ->
                    dao.mistake(id)?.let { dao.upsertMistake(it.copy(status = "RESOLVED")) }
                }
            }
        }
    }

    private suspend fun bumpMistake(key: String, type: RevisionType, refId: String, skill: Skill, difficulty: Int, t: Long) {
        val existing = dao.revision(key)?.toState() ?: RevisionScheduler.newItem(key, type, refId, skill, difficulty, t)
        dao.upsertRevision(RevisionScheduler.recordMistake(existing, t).toEntity())
    }

    /** A lesson's exercises are finished. Completion is recorded, but promotion still depends on mastery. */
    suspend fun completeLesson(lesson: Lesson, score: Double) {
        val t = now()
        val p = dao.lessonProgress(lesson.id)
        dao.upsertLessonProgress(LessonProgressEntity(lesson.id, p?.startedAt ?: t, t, maxOf(p?.bestScore ?: 0.0, score), score, (p?.attempts ?: 0) + 1))
        addEvidence(lesson.skill, lesson.level, score, EvidenceSource.LESSON_ASSESSMENT)
        // Delayed revision: lesson content returns later.
        if (lesson.module == Module.VOCABULARY) {
            val taught = lesson.sections.map { it.heading.substringBefore(" (") }.toSet()
            for (w in data.vocabulary.filter { v -> v.word in taught && v.level == lesson.level }) {
                val key = "vocab:${w.word}"
                if (dao.revision(key) == null) dao.upsertRevision(RevisionScheduler.newItem(key, RevisionType.VOCAB, w.word, Skill.VOCABULARY, 2, t, 1.0).toEntity())
            }
        }
        for (r in lesson.ruleIds) {
            val key = "rule:$r"
            if (dao.revision(key) == null) dao.upsertRevision(RevisionScheduler.newItem(key, RevisionType.RULE, r, lesson.skill, 2, t, 2.0).toEntity())
        }
    }

    /** Exercise ids of a lesson that have been answered at least once (used for lesson sets). */
    suspend fun answeredInLesson(lessonId: String): Set<String> = dao.lessonAttempts(lessonId).map { it.exerciseId }.toSet()

    /**
     * One set of a long lesson is finished. The lesson is completed only when every exercise in it has been
     * answered; the score is the average of the latest answer to each exercise. Returns true if the lesson is now complete.
     */
    suspend fun finishLessonSet(lesson: Lesson, justAnswered: Set<String>): Boolean {
        val attempts = dao.lessonAttempts(lesson.id)
        val answered = attempts.map { it.exerciseId }.toSet() + justAnswered
        if (!lesson.exercises.all { it.id in answered }) return false
        val latest = attempts.groupBy { it.exerciseId }.mapValues { (_, v) -> v.maxByOrNull { it.createdAt }?.score ?: 0.0 }
        val scores = lesson.exercises.mapNotNull { latest[it.id] }
        completeLesson(lesson, if (scores.isEmpty()) 0.0 else scores.average())
        return true
    }

    suspend fun startLesson(lessonId: String) {
        if (dao.lessonProgress(lessonId) == null) dao.upsertLessonProgress(LessonProgressEntity(lessonId, now(), null, 0.0, 0.0, 0))
    }

    val lessonProgress: Flow<Map<String, LessonProgressEntity>> = dao.lessonProgress().map { l -> l.associateBy { it.lessonId } }

    // ------------------------------------------------------------------ revision

    val revisionStates: Flow<List<RevisionState>> = dao.revisionsFlow().map { l -> l.map { it.toState() } }

    suspend fun weakSkills(levels: Map<Skill, CefrLevel>, policy: MasteryPolicy): Set<Skill> {
        val ev = toEvidence(dao.allEvidence()); val t = now()
        return Skill.assessedSkills.filter { s ->
            val m = MasteryEngine.mastery(ev, s, levels[s] ?: CefrLevel.A1, t, policy)
            m.items > 0 && m.mastery < policy.thresholdFor(s)
        }.toSet()
    }

    suspend fun revisionTasks(limit: Int = 12, onlyKeys: List<String>? = null): List<RevisionTask> {
        val t = now()
        val levels = skillLevelsNow()
        val policy = settings.current().policy
        val states = dao.revisions().map { it.toState() }
        val queue = if (onlyKeys != null) states.filter { it.key in onlyKeys }
        else RevisionScheduler.queue(states, t, weakSkills(levels, policy), limit)
        return queue.mapIndexedNotNull { i, s -> taskFor(s, levels, i) }
    }

    private suspend fun taskFor(s: RevisionState, levels: Map<Skill, CefrLevel>, seed: Int): RevisionTask? = when (s.type) {
        RevisionType.EXERCISE -> data.exercise(s.refId)?.let { RevisionTask(it, s.key) }
        RevisionType.RULE -> RevisionExercises.forRule(data, s.refId, levels[Skill.GRAMMAR] ?: CefrLevel.A1, (s.createdAt + seed + s.lapses).toInt())?.let { RevisionTask(it, s.key) }
        RevisionType.VOCAB -> data.word(s.refId)?.let { RevisionTask(RevisionExercises.forVocab(it, s.repetitions + seed), s.key) }
        RevisionType.MISTAKE -> s.refId.toLongOrNull()?.let { dao.mistake(it) }?.let { RevisionTask(mistakeExercise(it), s.key) }
    }

    fun mistakeExercise(m: MistakeEntity): Exercise {
        val source = m.exerciseId?.let { data.exercise(it) }
        if (source != null && (source.type == ExerciseType.MULTIPLE_CHOICE || source.type == ExerciseType.ORDER_IDEAS)) return source
        return mistakeAsSentence(m)
    }

    private fun mistakeAsSentence(m: MistakeEntity): Exercise = RevisionExercises.forMistake(
        m.id, m.original, m.corrected, m.wrongPart, m.rightPart,
        runCatching { MistakeCategory.valueOf(m.category) }.getOrDefault(MistakeCategory.STYLE), m.ruleId, m.explanation,
        runCatching { Skill.valueOf(m.skill) }.getOrDefault(Skill.SENTENCE), CefrLevel.parse(m.level) ?: CefrLevel.A1,
    )

    // ------------------------------------------------------------------ mistakes

    val mistakes: Flow<List<MistakeEntity>> = dao.mistakes()
    fun mistake(id: Long) = dao.mistakeFlow(id)

    suspend fun deleteMistake(id: Long) {
        dao.deleteMistake(id); dao.deleteRevision("mistake:$id")
    }

    suspend fun deleteAllMistakes() {
        dao.mistakes().first().forEach { dao.deleteRevision("mistake:${it.id}") }
        dao.deleteAllMistakes()
    }

    suspend fun mistakeTasks(category: MistakeCategory?): List<RevisionTask> {
        val list = if (category == null) dao.mistakes().first() else dao.mistakesIn(category.name)
        return list.filter { it.status != "RESOLVED" }.ifEmpty { list }.take(12).map { RevisionTask(mistakeExercise(it), "mistake:${it.id}") }
    }

    // ------------------------------------------------------------------ daily plan

    suspend fun dailyPlan(): DailyPlan {
        val t = now()
        val levels = skillLevelsNow()
        val progress = dao.lessonProgressNow()
        val revisions = dao.revisions().map { it.toState() }
        val policy = settings.current().policy
        val due = RevisionScheduler.queue(revisions, t, weakSkills(levels, policy), 20).map { it.key }
        val recentMistakes = dao.mistakes().first().filter { t - it.lastSeen < 14 * RevisionScheduler.DAY_MS }.mapNotNull { it.ruleId }.distinct()
        val knownVocab = revisions.filter { it.type == RevisionType.VOCAB }.map { it.refId }.toSet()
        val readingsDone = progress.filter { it.completedAt != null && it.lessonId.startsWith("lesson-rd-") }.map { it.lessonId.removePrefix("lesson-") }.toSet()
        val answered = dao.answeredPairs().groupBy({ it.lessonId }, { it.exerciseId }).mapValues { it.value.toSet() }
        val completed = progress.filter { it.completedAt != null }.map { it.lessonId }.filter { id ->
            val l = data.lesson(id) ?: return@filter true
            // Long lessons (several sets): completed only when every exercise has been answered.
            LessonSets.ranges(l.exercises.size).size <= 1 || l.exercises.all { it.id in (answered[id] ?: emptySet()) }
        }.toSet()
        return DailyPlanner.plan(PlannerInput(today(), levels, completed,
            progress.associate { it.lessonId to it.bestScore }, due, recentMistakes, knownVocab, readingsDone), data)
    }

    // ------------------------------------------------------------------ sessions & consistency

    suspend fun logSession(block: String, refId: String?, startedAt: Long, completed: Boolean) {
        val end = now()
        val minutes = ((end - startedAt) / 60000.0).coerceIn(0.0, 120.0)
        if (minutes < 0.1 && !completed) return
        dao.insertSession(StudySessionEntity(epochDay = today(), block = block, refId = refId, minutes = minutes, startedAt = startedAt, endedAt = end, completed = completed))
    }

    fun sessionsSince(day: Long) = dao.sessionsSince(day)
    val totalMinutes: Flow<Double> = dao.totalMinutes()
    val attemptCount: Flow<Int> = dao.attemptCount()

    // ------------------------------------------------------------------ placement

    suspend fun applyPlacement(profile: PlacementProfile) {
        setLevels(profile.skillLevels)
        val stored = StoredProfile(
            profile.skillLevels.mapKeys { it.key.name }.mapValues { it.value.name }, profile.writingLevel.name, profile.overall.name,
            profile.sectionScores.mapKeys { it.key.name }, profile.strongest.map { it.name }, profile.weakest.map { it.name },
            profile.recurringMistakes.map { MistakeCount(it.first.name, it.second) }, profile.recommendedLessonIds,
            profile.roadmap.map { StoredStep(it.level.name, it.months, it.focus) }, profile.notes, profile.createdAt,
        )
        dao.insertPlacement(PlacementEntity(json = json.encodeToString(stored), createdAt = now()))
        for ((s, l) in profile.skillLevels) if (s != Skill.LISTENING) addEvidence(s, l, 0.7, EvidenceSource.PLACEMENT)
        settings.update { it.copy(placementDone = true, onboardingDone = true, firstUseDay = if (it.firstUseDay == 0L) today() else it.firstUseDay) }
    }

    suspend fun startAsBeginner() {
        if (dao.skillLevelsNow().isEmpty()) setLevels(Skill.entries.associateWith { CefrLevel.A1 })
        settings.update { it.copy(onboardingDone = true, firstUseDay = if (it.firstUseDay == 0L) today() else it.firstUseDay) }
    }

    val latestProfile: Flow<StoredProfile?> = dao.latestPlacement().map { p ->
        p?.let { runCatching { json.decodeFromString<StoredProfile>(it.json) }.getOrNull() }
    }

    // ------------------------------------------------------------------ assessments

    val assessments = dao.assessments()

    suspend fun lastSeenMap(): Map<String, Long> = dao.lastSeen().associate { it.exerciseId to it.createdAt }

    suspend fun saveAssessment(type: AssessmentType, level: CefrLevel, results: List<Pair<Exercise, Double>>): AssessmentOutcome {
        val policy = settings.current().policy
        val sections = AssessmentBuilder.sectionScores(results).toMutableMap()
        val overall = if (sections.isEmpty()) 0.0 else sections.values.average()
        var passed: Boolean? = null
        var promoted: CefrLevel? = null
        for ((s, v) in sections) addEvidence(s, if (type == AssessmentType.STAGE || type == AssessmentType.MOCK) level else (skillLevelsNow()[s] ?: level), v, type.source)
        if (type == AssessmentType.MOCK) passed = MasteryEngine.stageExamResult(sections, policy).first
        if (type == AssessmentType.STAGE) {
            val (ok, _) = MasteryEngine.stageExamResult(sections, policy)
            passed = ok
            val next = level.next()
            if (ok && next != null) {
                val levels = skillLevelsNow().toMutableMap()
                for (s in Skill.entries) if ((levels[s] ?: CefrLevel.A1).ordinal <= level.ordinal) levels[s] = next
                setLevels(levels)
                promoted = next
            }
        }
        val weaknesses = AssessmentBuilder.weaknesses(sections, policy)
        val id = dao.insertAssessment(AssessmentEntity(type = type.name, level = level.name, overall = overall,
            sections = sections.entries.joinToString(";") { "${it.key.name}=${"%.3f".format(java.util.Locale.US, it.value)}" },
            passed = passed, notes = weaknesses.joinToString(",") { it.name }, createdAt = now()))
        return AssessmentOutcome(id, type, level, sections, overall, passed, weaknesses, promoted)
    }

    fun parseSections(s: String): Map<Skill, Double> = s.split(";").filter { it.contains("=") }.mapNotNull { part ->
        val (k, v) = part.split("=", limit = 2)
        runCatching { Skill.valueOf(k) to v.toDouble() }.getOrNull()
    }.toMap()

    // ------------------------------------------------------------------ legacy files

    /** Audio from the removed recording feature, if any is left from an older version. Deleted once. */
    fun deleteLegacyRecordings() {
        // May also run from app start-up at the same moment, so a folder that vanishes mid-walk is fine.
        runCatching { File(context.filesDir, "recordings").takeIf { it.isDirectory }?.deleteRecursively() }
    }


    // ------------------------------------------------------------------ listening

    val audios = dao.audios()
    fun audio(id: Long) = dao.audio(id)
    fun questions(audioId: Long) = dao.questions(audioId)
    suspend fun addAudio(a: AudioImportEntity) = dao.insertAudio(a)
    suspend fun updateAudio(a: AudioImportEntity) = dao.upsertAudio(a)
    suspend fun deleteAudio(id: Long) { dao.deleteQuestionsFor(id); dao.deleteAudio(id) }
    suspend fun addQuestion(q: ListeningQuestionEntity) = dao.insertQuestion(q)
    suspend fun updateQuestion(q: ListeningQuestionEntity) {
        dao.upsertQuestion(q)
        if (q.correct != null) {
            val level = skillLevelsNow()[Skill.LISTENING] ?: CefrLevel.A1
            addEvidence(Skill.LISTENING, level, if (q.correct) 1.0 else 0.0, EvidenceSource.SELF_RATED)
        }
    }
    suspend fun deleteQuestion(id: Long) = dao.deleteQuestion(id)

    // ------------------------------------------------------------------ reset

    suspend fun resetAll() {
        db.withTransaction {
            dao.clearAttempts(); dao.clearEvidence(); dao.deleteAllMistakes(); dao.clearRevisions(); dao.clearLessonProgress()
            dao.clearAssessments(); dao.clearSkillLevels(); dao.clearPlacements(); dao.clearSessions()
            dao.clearAudios(); dao.clearQuestions()
        }
        settings.clear()
    }
}

fun RevisionEntity.toState() = RevisionState(
    key, runCatching { RevisionType.valueOf(type) }.getOrDefault(RevisionType.EXERCISE), refId,
    runCatching { Skill.valueOf(skill) }.getOrDefault(Skill.GRAMMAR), ease, intervalDays, repetitions, lapses, mistakeCount,
    difficulty, lastReviewedAt, dueAt, createdAt,
)

fun RevisionState.toEntity() = RevisionEntity(
    key, type.name, refId, skill.name, ease, intervalDays, repetitions, lapses, mistakeCount, difficulty, lastReviewedAt, dueAt, createdAt,
)
