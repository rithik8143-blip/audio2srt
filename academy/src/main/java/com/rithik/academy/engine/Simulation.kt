package com.rithik.academy.engine

import com.rithik.academy.content.SimChoice
import com.rithik.academy.content.Simulation

/** Deterministic simulation state machine: same choices → same results. All figures are fictional. */
data class SimStep(val nodeId: String, val choiceIndex: Int, val choice: SimChoice)

data class SimState(
    val nodeId: String,
    val metrics: Map<String, Int>,
    val steps: List<SimStep> = emptyList(),
) {
    fun ended(sim: Simulation) = sim.nodes[nodeId]?.end == true
    val decisionQuality: Int get() = steps.sumOf { it.choice.quality }
    val maxQuality: Int get() = steps.size * 2
}

object SimulationEngine {
    val bounded = mapOf("trust" to (0 to 100), "energy" to (0 to 100))
    val labels = mapOf("cash" to "Cash (₹, fictional)", "audience" to "Audience", "trust" to "Audience trust", "energy" to "Your energy")

    fun start(sim: Simulation) = SimState(sim.start, sim.metrics)

    fun choose(sim: Simulation, state: SimState, index: Int): SimState {
        val node = sim.nodes.getValue(state.nodeId)
        require(!node.end) { "Simulation already ended" }
        val c = node.choices[index]
        val m = state.metrics.toMutableMap()
        c.effects.forEach { (k, d) ->
            val v = (m[k] ?: 0) + d
            m[k] = bounded[k]?.let { (lo, hi) -> v.coerceIn(lo, hi) } ?: maxOf(v, if (k == "audience") 0 else Int.MIN_VALUE)
        }
        return SimState(c.to, m, state.steps + SimStep(state.nodeId, index, c))
    }

    /** Replays a saved path ("0,2,1") to rebuild the state. */
    fun replay(sim: Simulation, path: String): SimState =
        path.split(',').mapNotNull { it.trim().toIntOrNull() }.fold(start(sim)) { s, i ->
            if (s.ended(sim)) s else choose(sim, s, i)
        }

    fun path(state: SimState) = state.steps.joinToString(",") { it.choiceIndex.toString() }

    fun summary(sim: Simulation, state: SimState): List<String> = sim.metrics.keys.map { k ->
        val a = sim.metrics.getValue(k)
        val b = state.metrics[k] ?: a
        val d = b - a
        "${labels[k] ?: k}: $a → $b (${if (d >= 0) "+" else ""}$d)"
    }

    fun verdict(state: SimState): String {
        if (state.maxQuality == 0) return "No decisions yet."
        val pct = state.decisionQuality * 100 / state.maxQuality
        return when {
            pct >= 85 -> "Strong reasoning: you consistently weighed revenue against trust, ethics and long-term effects."
            pct >= 60 -> "Mixed: some decisions favoured short-term gains or skipped evidence. Review the feedback for each step."
            else -> "Several decisions traded long-term trust or energy for short-term results. Replay and compare the alternatives."
        }
    }
}
