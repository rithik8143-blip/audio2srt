package com.rithik.ironpath.domain.progression

enum class PrType(val label: String) {
    HEAVIEST_WEIGHT("Heaviest weight"),
    BEST_E1RM("Best estimated 1RM"),
    MOST_REPS("Most reps in a set"),
    BEST_SET_VOLUME("Best set volume (kg × reps)")
}

data class PrHit(val type: PrType, val value: Double, val weightKg: Double, val reps: Int)

object PersonalRecords {
    /**
     * Compares the session's completed working sets against previous bests and returns new records.
     * Weightless exercises only track [PrType.MOST_REPS].
     */
    fun detect(sets: List<LoggedSet>, previousBest: Map<PrType, Double>): List<PrHit> {
        val working = sets.filter { it.completed && !it.isWarmup && it.reps > 0 }
        if (working.isEmpty()) return emptyList()
        val hits = mutableListOf<PrHit>()
        val loaded = working.any { it.weightKg > 0 }
        if (loaded) {
            val heaviest = working.maxWith(compareBy<LoggedSet> { it.weightKg }.thenBy { it.reps })
            if (heaviest.weightKg > (previousBest[PrType.HEAVIEST_WEIGHT] ?: 0.0)) {
                hits += PrHit(PrType.HEAVIEST_WEIGHT, heaviest.weightKg, heaviest.weightKg, heaviest.reps)
            }
            val bestE = working.mapNotNull { s -> OneRepMax.epley(s.weightKg, s.reps)?.let { s to it } }.maxByOrNull { it.second }
            if (bestE != null && bestE.second > (previousBest[PrType.BEST_E1RM] ?: 0.0) + 1e-6) {
                hits += PrHit(PrType.BEST_E1RM, bestE.second, bestE.first.weightKg, bestE.first.reps)
            }
            val bestVol = working.maxBy { it.weightKg * it.reps }
            if (bestVol.weightKg * bestVol.reps > (previousBest[PrType.BEST_SET_VOLUME] ?: 0.0) + 1e-6) {
                hits += PrHit(PrType.BEST_SET_VOLUME, bestVol.weightKg * bestVol.reps, bestVol.weightKg, bestVol.reps)
            }
        } else {
            val most = working.maxBy { it.reps }
            if (most.reps > (previousBest[PrType.MOST_REPS] ?: 0.0)) hits += PrHit(PrType.MOST_REPS, most.reps.toDouble(), 0.0, most.reps)
        }
        return hits
    }
}
