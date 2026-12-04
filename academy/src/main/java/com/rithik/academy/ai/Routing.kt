package com.rithik.academy.ai

/** Built-in model choices per provider and tier. All of them can be changed in Settings. */
object DefaultModels {
    private val table = mapOf(
        ProviderId.GEMINI to mapOf(
            Tier.FAST to "gemini-flash-lite-latest",
            Tier.STANDARD to "gemini-flash-latest",
            Tier.REASONING to "gemini-flash-latest",
            Tier.RESEARCH to "gemini-flash-latest",
        ),
        ProviderId.ANTHROPIC to mapOf(
            Tier.FAST to "claude-haiku-5-5",
            Tier.STANDARD to "claude-sonnet-5-5",
            Tier.REASONING to "claude-opus-5-5",
            Tier.RESEARCH to "claude-sonnet-5-5",
        ),
        ProviderId.OPENAI to mapOf(
            Tier.FAST to "gpt-5-mini",
            Tier.STANDARD to "gpt-5",
            Tier.REASONING to "gpt-5",
            Tier.RESEARCH to "gpt-5",
        ),
    )

    fun of(p: ProviderId, t: Tier): String = table.getValue(p).getValue(t)
}

data class Route(val provider: ProviderId, val model: String, val webSearch: Boolean)

/**
 * Chooses provider + model for a task (spec §22): tier from task complexity, preferred provider first,
 * web-capable provider for research, only providers that have a key.
 */
object ModelRouter {
    fun routes(
        task: TaskType,
        wantWeb: Boolean,
        available: Set<ProviderId>,
        preferred: ProviderId,
        webCapable: Set<ProviderId>,
        override: (ProviderId, Tier) -> String?,
    ): List<Route> {
        val order = (listOf(preferred) + ProviderId.values().filter { it != preferred }).filter { it in available }
        val sorted = if (wantWeb) order.sortedBy { if (it in webCapable) 0 else 1 } else order
        return sorted.map { p ->
            Route(p, override(p, task.tier) ?: DefaultModels.of(p, task.tier), wantWeb && p in webCapable)
        }
    }
}

/** Rough public list prices (USD per million tokens). Shown everywhere as estimates, never as billing. */
object Pricing {
    data class Price(val inUsd: Double, val outUsd: Double)

    fun of(model: String): Price {
        val m = model.lowercase()
        return when {
            "flash-lite" in m || "flash_lite" in m -> Price(0.10, 0.40)
            m.startsWith("gemini") && "flash" in m -> Price(0.30, 2.50)
            m.startsWith("gemini") && "pro" in m -> Price(1.25, 10.0)
            "haiku" in m -> Price(1.0, 5.0)
            "sonnet" in m -> Price(3.0, 15.0)
            "opus" in m -> Price(5.0, 25.0)
            "nano" in m -> Price(0.05, 0.40)
            "mini" in m -> Price(0.25, 2.0)
            m.startsWith("gpt") || m.startsWith("o") -> Price(1.25, 10.0)
            else -> Price(3.0, 15.0) // unknown model: assume a mid-high price so the budget stays safe
        }
    }

    const val WEB_SEARCH_USD = 0.035

    fun costInr(model: String, inputTokens: Int, outputTokens: Int, searched: Boolean, inrPerUsd: Double): Double {
        val p = of(model)
        val usd = inputTokens / 1e6 * p.inUsd + outputTokens / 1e6 * p.outUsd + if (searched) WEB_SEARCH_USD else 0.0
        return usd * inrPerUsd
    }

    /** Tokens ≈ characters / 4 for English. Output assumed at 75 % of the cap so the estimate leans high. */
    fun estimateInr(model: String, promptChars: Int, maxOutput: Int, web: Boolean, inrPerUsd: Double): Double =
        costInr(model, promptChars / 4 + 50, (maxOutput * 0.75).toInt(), web, inrPerUsd)
}

object BudgetGuard {
    /**
     * Throws when the request would take spending past the monthly budget. The budget itself is never
     * raised automatically; the user can only approve this single request.
     */
    fun check(spentInr: Double, estimateInr: Double, budgetInr: Int, approvedOnce: Boolean) {
        if (approvedOnce) return
        if (spentInr + estimateInr > budgetInr) throw BudgetExceededException(estimateInr, spentInr, budgetInr)
    }

    fun warningLevel(spentInr: Double, budgetInr: Int): Int = when {
        budgetInr <= 0 -> 2
        spentInr >= budgetInr -> 2
        spentInr >= budgetInr * 0.8 -> 1
        else -> 0
    }
}
