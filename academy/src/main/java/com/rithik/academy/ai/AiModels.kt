package com.rithik.academy.ai

enum class ProviderId(val label: String, val keyUrl: String) {
    GEMINI("Google Gemini", "https://aistudio.google.com/apikey"),
    ANTHROPIC("Anthropic Claude", "https://console.anthropic.com/settings/keys"),
    OPENAI("OpenAI", "https://platform.openai.com/api-keys"),
}

/** Capability tiers the router chooses between (spec §22). */
enum class Tier(val label: String) {
    FAST("Fast / cheap"),
    STANDARD("Standard teaching"),
    REASONING("Deep reasoning"),
    RESEARCH("Research (web)"),
}

enum class TaskType(val tier: Tier, val maxOutput: Int, val label: String) {
    QUICK(Tier.FAST, 1200, "Quick answer"),
    MEMORY_EXTRACT(Tier.FAST, 1500, "Memory extraction"),
    TUTOR(Tier.STANDARD, 2500, "Tutor"),
    SOCRATIC(Tier.STANDARD, 1500, "Socratic discussion"),
    CASE(Tier.STANDARD, 3000, "Case study"),
    ASSIGNMENT(Tier.STANDARD, 2500, "Assignment"),
    EVALUATE(Tier.STANDARD, 2500, "Evaluation"),
    AUDIT(Tier.STANDARD, 1200, "Business audit"),
    OUTLINE(Tier.STANDARD, 2500, "Chapter outline"),
    // Lessons are long; the standard tier keeps 400+ lessons affordable. Switchable via model overrides.
    LESSON(Tier.STANDARD, 12000, "Lesson writing"),
    REPORT(Tier.REASONING, 6000, "Report"),
    STRATEGY(Tier.REASONING, 3500, "Business analysis"),
    SIMULATION(Tier.REASONING, 3000, "Simulation"),
    RESEARCH(Tier.RESEARCH, 4000, "Research"),
}

data class AiMessage(val role: String, val text: String) // role: "user" | "assistant"

data class AiRequest(
    val system: String,
    val messages: List<AiMessage>,
    val maxOutputTokens: Int,
    val webSearch: Boolean = false,
    val temperature: Double = 0.7,
)

data class Citation(val title: String, val url: String)

data class AiResult(
    val text: String,
    val provider: ProviderId,
    val model: String,
    val inputTokens: Int,
    val outputTokens: Int,
    val citations: List<Citation> = emptyList(),
    /** True when the provider actually ran a web search for this answer. */
    val searched: Boolean = false,
)

class AiException(message: String, val retryable: Boolean = false) : Exception(message)

/** Thrown before any network call when the request would push spending past the monthly budget. */
class BudgetExceededException(
    val estimateInr: Double,
    val spentInr: Double,
    val budgetInr: Int,
) : Exception("Monthly AI budget reached")

object Messages {
    /**
     * Providers want the conversation to start with a user turn and alternate roles.
     * Merge consecutive same-role turns and add a neutral opener when the assistant spoke first.
     */
    fun normalize(msgs: List<AiMessage>): List<AiMessage> {
        val out = ArrayList<AiMessage>()
        for (m in msgs.filter { it.text.isNotBlank() }) {
            val last = out.lastOrNull()
            if (last != null && last.role == m.role) out[out.size - 1] = AiMessage(m.role, last.text + "\n\n" + m.text)
            else out += m
        }
        if (out.isEmpty() || out.first().role != "user") out.add(0, AiMessage("user", "Let's begin."))
        return out
    }
}
