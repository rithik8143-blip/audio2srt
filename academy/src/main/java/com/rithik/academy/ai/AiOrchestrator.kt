package com.rithik.academy.ai

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.rithik.academy.data.AiUsage
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.SecretStore
import com.rithik.academy.data.UsageDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.util.Calendar

/** The single entry point for every AI call: routing → budget check → provider → usage ledger. */
class AiOrchestrator(
    private val context: Context,
    private val prefs: Prefs,
    private val secrets: SecretStore,
    private val usage: UsageDao,
) {
    val providers: Map<ProviderId, AiProvider> = listOf(GeminiProvider(), AnthropicProvider(), OpenAiProvider()).associateBy { it.id }

    fun configured(): Set<ProviderId> = ProviderId.values().filter { secrets.has(it) }.toSet()

    fun isOnline(): Boolean {
        val cm = context.getSystemService(ConnectivityManager::class.java) ?: return false
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    suspend fun spentThisMonth(): Double = usage.spentSince(monthStart())

    suspend fun run(
        task: TaskType,
        system: String,
        messages: List<AiMessage>,
        wantWeb: Boolean = false,
        approvedOverBudget: Boolean = false,
    ): AiResult = withContext(Dispatchers.IO) {
        val s = prefs.current
        val available = configured()
        if (available.isEmpty()) throw AiException("No AI provider set up yet. Add an API key in Settings → AI providers.")
        if (!isOnline()) throw AiException("You're offline. Saved lessons, notes and projects still work; AI needs internet.")

        val routes = ModelRouter.routes(task, wantWeb, available, s.preferredProvider,
            providers.values.filter { it.supportsWebSearch }.map { it.id }.toSet()) { p, t -> s.modelFor(p, t) }

        val promptChars = system.length + messages.sumOf { it.text.length }
        val first = routes.first()
        val estimate = Pricing.estimateInr(first.model, promptChars, task.maxOutput, first.webSearch, s.inrPerUsd)
        BudgetGuard.check(spentThisMonth(), estimate, s.monthlyBudgetInr, approvedOverBudget)

        var lastError: AiException? = null
        for (route in routes) {
            val key = secrets.get(route.provider) ?: continue
            val req = AiRequest(system, messages, task.maxOutput, route.webSearch)
            for (attempt in 0..1) {
                try {
                    val r = providers.getValue(route.provider).complete(route.model, req, key)
                    usage.add(AiUsage(
                        provider = r.provider.name, model = r.model, taskType = task.name,
                        inputTokens = r.inputTokens, outputTokens = r.outputTokens,
                        costInr = Pricing.costInr(r.model, r.inputTokens, r.outputTokens, r.searched, s.inrPerUsd),
                    ))
                    return@withContext r
                } catch (e: AiException) {
                    lastError = e
                    if (!e.retryable) break
                    if (attempt == 0) delay(2500)
                } catch (e: org.json.JSONException) {
                    lastError = AiException("Unexpected answer format from ${route.provider.label}.")
                    break
                } catch (e: java.io.IOException) {
                    lastError = AiException("Network error: ${e.message ?: e.javaClass.simpleName}", retryable = true)
                    if (attempt == 0) delay(2500)
                }
            }
            // Only fall back to another provider for availability problems, not for bad keys or models.
            if (lastError?.retryable != true) break
        }
        throw lastError ?: AiException("No AI provider could answer.")
    }

    companion object {
        fun monthStart(now: Long = System.currentTimeMillis()): Long = Calendar.getInstance().apply {
            timeInMillis = now
            set(Calendar.DAY_OF_MONTH, 1); set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
}
