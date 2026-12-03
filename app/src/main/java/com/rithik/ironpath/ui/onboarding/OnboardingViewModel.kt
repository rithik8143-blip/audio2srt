package com.rithik.ironpath.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.domain.assessment.LevelAssessment
import com.rithik.ironpath.domain.assessment.LevelRecommendation
import com.rithik.ironpath.domain.assessment.OnboardingAnswers
import com.rithik.ironpath.domain.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.DayOfWeek

data class OnboardingState(
    val step: Int = 0,
    val name: String = "",
    val age: String = "",
    val sex: Sex? = null,
    val heightCm: String = "",
    val weightKg: String = "",
    val objective: Objective = Objective.HYPERTROPHY,
    val weightGoal: WeightGoal = WeightGoal.LEAN_GAIN,
    val activity: ActivityLevel = ActivityLevel.MODERATE,
    val experienceMonths: Int = 0,
    val consistency: Int = 3,
    val technique: Int = 3,
    val history: String = "",
    val baseline: Map<BaselineLift, Pair<String, String>> = emptyMap(),
    val days: Set<DayOfWeek> = UserProfile.DEFAULT_DAYS.toSet(),
    val sessionMinutes: Int = 60,
    val equipment: Set<Equipment> = Equipment.FULL_GYM,
    val limitations: Set<Joint> = emptySet(),
    val limitationNotes: String = "",
    val medical: Boolean = false,
    val diet: DietPreference = DietPreference.VEGETARIAN,
    val avoid: Set<String> = emptySet(),
    val recommendation: LevelRecommendation? = null,
    val chosenLevel: TrainingLevel? = null,
    val saving: Boolean = false,
    val error: String? = null
) {
    val ageInt get() = age.toIntOrNull()
    val heightD get() = heightCm.toDoubleOrNull()
    val weightD get() = weightKg.toDoubleOrNull()

    fun stepError(): String? = when (step) {
        0 -> when {
            ageInt == null || ageInt!! !in 13..100 -> "Enter your age (13–100)."
            sex == null -> "Select your sex – it is used for energy and starting-weight estimates."
            heightD == null || heightD!! !in 120.0..230.0 -> "Enter your height in cm (120–230)."
            weightD == null || weightD!! !in 30.0..250.0 -> "Enter your weight in kg (30–250)."
            else -> null
        }
        3 -> when {
            days.size != 5 -> "Choose exactly 5 training days (you picked ${days.size})."
            equipment.none { it != Equipment.BODYWEIGHT } -> null
            else -> null
        }
        else -> null
    }

    fun baselineSets(): Map<BaselineLift, BaselineSet> = baseline.mapNotNull { (k, v) ->
        val w = v.first.toDoubleOrNull(); val r = v.second.toIntOrNull()
        if (w != null && r != null && w > 0 && r in 1..20) k to BaselineSet(w, r) else null
    }.toMap()

    companion object { const val LAST_STEP = 5 }
}

class OnboardingViewModel(private val c: AppContainer) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingState())
    val state: StateFlow<OnboardingState> = _state

    fun edit(f: OnboardingState.() -> OnboardingState) = _state.update { it.f().copy(error = null) }

    fun next() {
        val s = _state.value
        s.stepError()?.let { e -> _state.update { it.copy(error = e) }; return }
        val nextStep = (s.step + 1).coerceAtMost(OnboardingState.LAST_STEP)
        if (nextStep == OnboardingState.LAST_STEP) {
            val rec = LevelAssessment.recommendInitial(
                OnboardingAnswers(s.experienceMonths, s.consistency, s.technique, s.sex!!, s.weightD!!, s.baselineSets())
            )
            _state.update { it.copy(step = nextStep, recommendation = rec, chosenLevel = it.chosenLevel ?: rec.level) }
        } else _state.update { it.copy(step = nextStep) }
    }

    fun back() = _state.update { it.copy(step = (it.step - 1).coerceAtLeast(0), error = null) }

    fun finish(onDone: () -> Unit) {
        val s = _state.value
        val level = s.chosenLevel ?: return
        _state.update { it.copy(saving = true) }
        viewModelScope.launch {
            try {
                val order = DayOfWeek.entries.filter { it in s.days }
                val profile = UserProfile(
                    name = s.name.trim(), age = s.ageInt!!, sex = s.sex!!, heightCm = s.heightD!!, weightKg = s.weightD!!,
                    objective = s.objective, level = level, experienceMonths = s.experienceMonths, trainingHistory = s.history.trim(),
                    techniqueConfidence = s.technique, equipment = s.equipment + Equipment.BODYWEIGHT, trainingDays = order,
                    sessionMinutes = s.sessionMinutes, diet = s.diet, activity = s.activity, weightGoal = s.weightGoal,
                    excludedExerciseIds = s.avoid, limitations = s.limitations, limitationNotes = s.limitationNotes.trim(),
                    hasMedicalConditions = s.medical, baseline = s.baselineSets()
                )
                val reason = if (level == s.recommendation?.level) "Recommended at onboarding" else "Chosen by user at onboarding (recommended: ${s.recommendation?.level?.label})"
                c.seed()
                c.profiles.completeOnboarding(profile, s.consistency, reason)
                onDone()
            } catch (e: Exception) {
                _state.update { it.copy(saving = false, error = "Could not create your program: ${e.message}") }
            }
        }
    }
}
