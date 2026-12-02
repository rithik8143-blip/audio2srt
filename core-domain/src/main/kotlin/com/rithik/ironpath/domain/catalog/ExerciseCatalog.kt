package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.Exercise

/**
 * The built-in, curated exercise library. Content version is bumped whenever exercise text changes
 * so the app can re-seed its Room tables.
 */
object ExerciseCatalog {
    const val CONTENT_VERSION = 2

    val all: List<Exercise> by lazy { lowerBodyExercises + pushExercises + pullExercises + coreExercises + additionalExercises }

    private val byId: Map<String, Exercise> by lazy { all.associateBy { it.id } }

    operator fun get(id: String): Exercise = byId[id] ?: error("Unknown exercise id: $id")
    fun find(id: String): Exercise? = byId[id]
}
