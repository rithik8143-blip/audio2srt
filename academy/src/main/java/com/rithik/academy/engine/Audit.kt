package com.rithik.academy.engine

import com.rithik.academy.content.AuditQuestion
import com.rithik.academy.content.AuditScript

data class AuditAnswer(val value: String, val followUp: String? = null)

/** Scripted interview: one question at a time, with follow-ups when an answer is short or unclear. */
object AuditEngine {
    sealed class Step {
        data class Ask(val q: AuditQuestion, val isFollowUp: Boolean, val index: Int, val total: Int) : Step()
        object Done : Step()
    }

    fun words(s: String) = s.trim().split(Regex("\\s+")).count { it.isNotBlank() }

    fun needsFollowUp(q: AuditQuestion, a: AuditAnswer): Boolean =
        q.type == "text" && q.followUp != null && a.followUp == null && words(a.value) < q.minWords

    fun next(script: AuditScript, answers: Map<String, AuditAnswer>): Step {
        script.questions.forEachIndexed { i, q ->
            val a = answers[q.id] ?: return Step.Ask(q, false, i, script.questions.size)
            if (needsFollowUp(q, a)) return Step.Ask(q, true, i, script.questions.size)
        }
        return Step.Done
    }

    /** Returns an error message, or null if the answer is acceptable. */
    fun validate(q: AuditQuestion, value: String): String? = when (q.type) {
        "number", "scale" -> {
            val v = Grader.parseNumber(value)
            when {
                v == null -> "Please enter a number."
                q.min != null && v < q.min -> "Please enter at least ${q.min.toInt()}."
                q.max != null && v > q.max -> "Please enter at most ${q.max.toInt()}."
                else -> null
            }
        }
        "choice" -> if (value !in q.options) "Choose one option." else null
        "multi" -> if (value.isBlank()) "Choose at least one option." else null
        else -> if (value.isBlank()) "Please write an answer (even a short one)." else null
    }

    // ------------------------------------------------------------------ report

    private fun num(a: Map<String, AuditAnswer>, id: String) = a[id]?.value?.let { Grader.parseNumber(it) } ?: 0.0
    private fun text(a: Map<String, AuditAnswer>, id: String) = listOfNotNull(a[id]?.value, a[id]?.followUp).joinToString(" — ").ifBlank { "Not covered in audit" }
    private fun multi(a: Map<String, AuditAnswer>, id: String) = a[id]?.value?.split("|")?.filter { it.isNotBlank() } ?: emptyList()

    /**
     * Rule-based Business Assessment Report. Each recommendation states the rule that produced it,
     * so the reasoning is transparent and can be challenged.
     */
    fun report(a: Map<String, AuditAnswer>, date: String): String {
        val audience = num(a, "audience_size")
        val revenue = num(a, "revenue")
        val hours = num(a, "hours")
        val budget = num(a, "budget")
        val knowledge = num(a, "knowledge").toInt()
        val engagement = a["engagement"]?.value.orEmpty()
        val skills = multi(a, "skills")
        val platforms = multi(a, "platforms").filter { it != "Nowhere yet" }
        val streams = multi(a, "revenue_sources").filter { it != "None yet" }
        val askedForMore = engagement.startsWith("People ask")
        val engaged = askedForMore || engagement.startsWith("Regular")
        val hasEmail = "Email newsletter" in platforms

        val stage = when {
            audience < 500 && revenue == 0.0 -> "Starting out — building the first audience and finding your voice."
            revenue == 0.0 -> "Audience without a revenue loop yet — value creation exists, sales and finance are missing."
            revenue < 25000 -> "Early revenue — the exchange loop works at small scale."
            else -> "Established early business — focus shifts to margins, systems and the next revenue stream."
        }

        val strengths = buildList {
            if (skills.isNotEmpty()) add("Skills you rate as good: ${skills.joinToString(", ")}.")
            if (engaged) add("An engaged audience (${engagement.lowercase()}).")
            if (audience >= 1000) add("An existing audience of about ${audience.toInt()} people.")
            if (hours >= 10) add("A meaningful weekly time commitment (${hours.toInt()} h).")
            add("Your own words: ${text(a, "strengths")}")
        }

        val gaps = buildList {
            if (knowledge <= 2) add("Business fundamentals (self-rated $knowledge/5) — Level 1 and Level 10 are priorities.")
            if ("Selling" !in skills) add("Selling and offer design (not in your listed skills) — Levels 6 and 8.")
            if ("Finance/numbers" !in skills) add("Financial literacy — revenue vs profit vs cash (Level 1 Ch 8, Level 10).")
            if (!hasEmail) add("No owned audience channel (email) — platform dependence (Level 7).")
            if ("Research" !in skills) add("Customer research — interviews and demand validation (Level 3).")
        }

        val opportunities = buildList {
            if (askedForMore) add("People already ask for more — strong signal for a first paid offer.")
            if (audience >= 1000 && revenue == 0.0) add("An audience with no offer: even a small product can test willingness to pay.")
            if ("Building apps/tech" in skills) add("Your technical skills could later support a digital product or app — after demand is validated.")
            if ("Teaching/explaining" in skills) add("Teaching skill maps directly onto courses and cohorts.")
            if (isEmpty()) add("Build an audience around one specific problem before monetising.")
        }

        val weaknesses = buildList {
            add("Your own words: ${text(a, "weaknesses")}")
            if (hours < 6) add("Very limited weekly hours (${hours.toInt()} h) — scope must stay small.")
            if (platforms.size >= 4) add("Spread across ${platforms.size} platforms — risk of doing all of them thinly.")
        }

        val risks = buildList {
            if (!hasEmail) add("Platform risk: an algorithm change could cut reach and income at once.")
            if (streams == listOf("Sponsorships")) add("Single-stream dependence on sponsors — trust and income risk.")
            if (hours >= 25) add("Burnout risk: ${hours.toInt()} h/week on top of a full-time job.")
            add("Audience vulnerability: content about suffering requires care with claims and sponsorships.")
            add("Limitation you named: ${text(a, "limitations")}")
        }

        // First revenue stream rule (transparent).
        val (model, modelRule) = when {
            audience < 500 -> "Focus on content and an email list first; no paid offer yet. Run one tiny pre-sale test once you have ~300 engaged followers." to
                "Rule: audience under 500 → build audience and an owned channel before monetising."
            askedForMore || engaged -> "Launch a low-priced digital product (₹199–₹499) as a minimum viable offer, pre-sold to your most engaged followers. Then a small cohort course." to
                "Rule: engaged audience asking for help → small product first, then deeper offer."
            else -> "Grow engagement with a free email challenge (e.g. 7-day reflection prompts), then pre-sell a small product to completers." to
                "Rule: audience exists but engagement is low → build engagement before selling."
        }
        val preferred = a["first_stream"]?.value
        val prefNote = if (preferred != null && preferred != "Not sure") "\n\nYou said **$preferred** excites you most. " +
            (if (preferred.startsWith("Content")) "Sponsorships usually need more reach; keep it as a later stream." else
                if (preferred.startsWith("Books")) "Books build credibility but are slow; consider them after a product proves demand." else
                "That fits if the 60-day test below succeeds.") else ""

        val milestones = buildList {
            if (!hasEmail) add("Start an email list with a free lead magnet (30 days).")
            add("Run one demand test with a success threshold set in advance (Experiment card) (45 days).")
            add("Publish on a consistent weekly rhythm that fits ${hours.toInt()} h/week (ongoing).")
            add("Complete Level 1 and pass its exam (about 60–90 days at 1 h/day).")
            if (revenue > 0) add("Build a simple monthly P&L and cash forecast (14 days).")
        }

        val skillsToImprove = listOf("Writing/scripting", "Selling", "Research", "Finance/numbers", "Speaking on camera").filter { it !in skills }.ifEmpty { listOf("Deepen your strongest skill into a recognisable method") }

        fun list(xs: List<String>) = xs.joinToString("\n") { "- $it" }
        return """
# Business Assessment Report
_$date · generated on this phone from your audit answers by transparent rules (no AI). Edit freely._

## 1. Current business position
- Stage: $stage
- Activities: ${text(a, "activities")}
- Content experience: ${a["content_exp"]?.value ?: "Not covered in audit"}
- Platforms: ${platforms.ifEmpty { listOf("none yet") }.joinToString(", ")}
- Audience: about ${audience.toInt()} · Engagement: ${engagement.ifBlank { "Not covered" }}
- Products: ${text(a, "products")}
- Revenue: ${Fmt.inr(revenue)}/month (${streams.ifEmpty { listOf("no streams yet") }.joinToString(", ")})
- Time: ${hours.toInt()} h/week · Budget for 3 months: ${Fmt.inr(budget)}
- Tools and help: ${text(a, "tools")}

## 2. Existing strengths
${list(strengths)}

## 3. Knowledge gaps
${list(gaps.ifEmpty { listOf("No major gaps self-reported — the level exams will check.") })}

## 4. Available opportunities
${list(opportunities)}

## 5. Major weaknesses
${list(weaknesses)}

## 6. Potential risks
${list(risks)}

## 7. Initial business model recommendation
$model$prefNote

_${modelRule}_

## 8. Recommended first milestones
${list(milestones)}

## 9. Skills requiring improvement
${list(skillsToImprove)}

## 10. Recommended learning priorities
- Level 1 (now): business fundamentals, revenue vs profit, first-principles testing.
${if (knowledge <= 2) "- Level 10 early chapters alongside Level 1 chapter 8 (money basics).\n" else ""}- Level 3: customer research before building bigger offers.
- Level 5–6: content strategy and communication for your platforms.

## Your 12-month goal (in your words)
${text(a, "goal_12m")}
""".trim()
    }
}
