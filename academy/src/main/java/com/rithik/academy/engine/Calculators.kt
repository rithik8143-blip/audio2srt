package com.rithik.academy.engine

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.pow

/** Offline INR calculators. Every result explains its formula; estimates are never presented as guarantees. */
data class CalcInput(val key: String, val label: String, val unit: String = "₹", val allowNegative: Boolean = false, val allowZero: Boolean = true, val default: String = "")
data class CalcLine(val label: String, val value: String, val emphasis: Boolean = false)
data class CalcResult(val lines: List<CalcLine>, val notes: List<String> = emptyList(), val error: String? = null)

data class Calculator(
    val id: String,
    val title: String,
    val summary: String,
    val formula: String,
    val inputs: List<CalcInput>,
    val chapterRef: String,
    val compute: (Map<String, Double>) -> CalcResult,
)

object Fmt {
    fun inr(v: Double): String {
        if (v.isNaN() || v.isInfinite()) return "—"
        val neg = v < 0
        val n = Math.round(abs(v))
        // Indian digit grouping: 12,34,567
        val s = n.toString()
        val grouped = if (s.length <= 3) s else {
            val last3 = s.takeLast(3)
            val rest = s.dropLast(3).reversed().chunked(2).joinToString(",").reversed()
            "$rest,$last3"
        }
        return (if (neg) "−₹" else "₹") + grouped
    }
    fun pct(v: Double) = if (v.isNaN() || v.isInfinite()) "—" else "%.1f%%".format(v)
    fun num(v: Double, d: Int = 1) = if (v.isNaN() || v.isInfinite()) "—" else "%,.${d}f".format(v)
}

object Calculators {
    /** Validates raw text inputs; returns parsed values or an error message. */
    fun parse(calc: Calculator, raw: Map<String, String>): Pair<Map<String, Double>?, String?> {
        val out = HashMap<String, Double>()
        for (i in calc.inputs) {
            val text = raw[i.key].orEmpty().ifBlank { i.default }
            if (text.isBlank()) return null to "Enter ${i.label.lowercase()}."
            val v = Grader.parseNumber(text) ?: return null to "${i.label}: '$text' is not a number."
            if (v.isNaN() || v.isInfinite()) return null to "${i.label}: invalid number."
            if (!i.allowNegative && v < 0) return null to "${i.label} can't be negative."
            if (!i.allowZero && v == 0.0) return null to "${i.label} can't be zero."
            out[i.key] = v
        }
        return out to null
    }

    fun run(calc: Calculator, raw: Map<String, String>): CalcResult {
        val (v, err) = parse(calc, raw)
        return if (v == null) CalcResult(emptyList(), error = err) else calc.compute(v)
    }

    private const val EST = "These are estimates from your inputs, not guaranteed outcomes."

    val all: List<Calculator> = listOf(
        Calculator("revenue", "Revenue", "Total sales from one-time and recurring income.",
            "Revenue = price × units + monthly members × membership fee",
            listOf(CalcInput("price", "Product price"), CalcInput("units", "Units sold", unit = "#"),
                CalcInput("members", "Paying members", unit = "#", default = "0"), CalcInput("fee", "Membership fee / month", default = "0")),
            "1.8") { v ->
            val oneTime = v["price"]!! * v["units"]!!
            val recurring = v["members"]!! * v["fee"]!!
            CalcResult(listOf(CalcLine("One-time revenue", Fmt.inr(oneTime)), CalcLine("Recurring revenue (month)", Fmt.inr(recurring)),
                CalcLine("Total revenue", Fmt.inr(oneTime + recurring), true)),
                listOf("Revenue is before any costs. It is not profit, cash in the bank or your personal income."))
        },
        Calculator("profit", "Profit & margins", "Gross profit, operating profit and margins.",
            "Gross profit = revenue − direct costs; Operating profit = gross profit − operating expenses; margin = profit ÷ revenue",
            listOf(CalcInput("revenue", "Revenue"), CalcInput("direct", "Direct costs (fees per sale)"), CalcInput("opex", "Operating expenses"),
                CalcInput("tax", "Tax reserve", unit = "%", default = "0")),
            "1.8") { v ->
            val rev = v["revenue"]!!
            val gp = rev - v["direct"]!!
            val op = gp - v["opex"]!!
            val tax = if (op > 0) op * v["tax"]!! / 100 else 0.0
            val net = op - tax
            val notes = mutableListOf("Tax reserve here is a simple illustration; real tax depends on your situation — consult a professional.")
            if (rev == 0.0) notes += "Margins can't be calculated with zero revenue."
            if (op < 0) notes += "Operating loss: costs exceed gross profit."
            CalcResult(listOf(
                CalcLine("Gross profit", Fmt.inr(gp)), CalcLine("Gross margin", if (rev > 0) Fmt.pct(gp * 100 / rev) else "—"),
                CalcLine("Operating profit", Fmt.inr(op)), CalcLine("Operating margin", if (rev > 0) Fmt.pct(op * 100 / rev) else "—"),
                CalcLine("Net profit after tax reserve", Fmt.inr(net), true), CalcLine("Net margin", if (rev > 0) Fmt.pct(net * 100 / rev) else "—"),
            ), notes)
        },
        Calculator("breakeven", "Break-even", "How many sales you need to cover fixed costs.",
            "Break-even units = fixed costs ÷ (price − variable cost per unit)",
            listOf(CalcInput("fixed", "Fixed costs per month"), CalcInput("price", "Price per unit", allowZero = false), CalcInput("variable", "Variable cost per unit")),
            "10.5") { v ->
            val contribution = v["price"]!! - v["variable"]!!
            if (contribution <= 0) CalcResult(emptyList(), error = "Price must be higher than the variable cost per unit, otherwise every sale loses money and break-even is impossible.")
            else {
                val units = v["fixed"]!! / contribution
                CalcResult(listOf(CalcLine("Contribution per unit", Fmt.inr(contribution)),
                    CalcLine("Break-even units per month", "%,d".format(ceil(units).toLong()), true),
                    CalcLine("Break-even revenue", Fmt.inr(ceil(units) * v["price"]!!))),
                    listOf("Every sale beyond this point contributes ${Fmt.inr(contribution)} to profit."))
            }
        },
        Calculator("pricing", "Pricing for a target margin", "Price needed to hit a gross margin, given variable cost and platform fee %.",
            "Price = variable cost ÷ (1 − target margin − fee %)",
            listOf(CalcInput("variable", "Variable cost per unit"), CalcInput("fee", "Platform/payment fee", unit = "%"), CalcInput("margin", "Target gross margin", unit = "%")),
            "10.6") { v ->
            val m = v["margin"]!! / 100; val f = v["fee"]!! / 100
            if (m + f >= 1) CalcResult(emptyList(), error = "Target margin plus fees must be below 100%.")
            else if (v["variable"]!! == 0.0) CalcResult(listOf(CalcLine("Any price works on margin", "—")),
                listOf("With zero variable cost, the gross margin is (100% − fee %) at any price. Price on value and willingness to pay instead."))
            else {
                val p = v["variable"]!! / (1 - m - f)
                CalcResult(listOf(CalcLine("Minimum price", Fmt.inr(p), true), CalcLine("Gross profit per sale", Fmt.inr(p * (1 - f) - v["variable"]!!))),
                    listOf("This is a cost-based floor. Customers decide value; check willingness to pay and alternatives."))
            }
        },
        Calculator("price_change", "Price change test", "Revenue effect of a price change and implied elasticity.",
            "Elasticity = |% change in quantity| ÷ |% change in price|",
            listOf(CalcInput("p1", "Current price", allowZero = false), CalcInput("q1", "Current sales", unit = "#", allowZero = false),
                CalcInput("p2", "New price", allowZero = false), CalcInput("q2", "Expected sales at new price", unit = "#")),
            "1.4") { v ->
            val r1 = v["p1"]!! * v["q1"]!!; val r2 = v["p2"]!! * v["q2"]!!
            val dp = (v["p2"]!! - v["p1"]!!) / v["p1"]!! * 100
            val dq = (v["q2"]!! - v["q1"]!!) / v["q1"]!! * 100
            val e = if (dp == 0.0) Double.NaN else abs(dq) / abs(dp)
            CalcResult(listOf(CalcLine("Revenue now", Fmt.inr(r1)), CalcLine("Revenue after", Fmt.inr(r2), true),
                CalcLine("Change in revenue", Fmt.inr(r2 - r1)), CalcLine("Price change", Fmt.pct(dp)), CalcLine("Quantity change", Fmt.pct(dq)),
                CalcLine("Elasticity", if (e.isNaN()) "— (price unchanged)" else Fmt.num(e, 2) + if (e > 1) " (elastic)" else " (inelastic)")),
                listOf("Expected sales are your assumption; test with a real, honest price experiment.", "Also consider who you stop serving when price rises."))
        },
        Calculator("cac", "Customer acquisition cost (CAC)", "Average cost to win one new customer.",
            "CAC = marketing & sales spend ÷ new customers",
            listOf(CalcInput("spend", "Marketing & sales spend"), CalcInput("customers", "New customers", unit = "#", allowZero = false)),
            "10.7") { v ->
            CalcResult(listOf(CalcLine("CAC", Fmt.inr(v["spend"]!! / v["customers"]!!), true)),
                listOf("Count customers won in the same period as the spend. Organic customers lower blended CAC but hide what paid channels cost."))
        },
        Calculator("ltv", "Customer lifetime value (LTV)", "Gross profit expected from a customer over time.",
            "LTV = average order value × purchases per year × years retained × gross margin",
            listOf(CalcInput("aov", "Average order value"), CalcInput("freq", "Purchases per year", unit = "#"),
                CalcInput("years", "Years retained", unit = "years"), CalcInput("margin", "Gross margin", unit = "%")),
            "10.7") { v ->
            val ltv = v["aov"]!! * v["freq"]!! * v["years"]!! * v["margin"]!! / 100
            CalcResult(listOf(CalcLine("LTV (gross profit)", Fmt.inr(ltv), true)), listOf(EST, "Use gross profit, not revenue, so LTV can be compared with CAC."))
        },
        Calculator("ltv_sub", "Subscription LTV", "Lifetime value of a monthly member.",
            "LTV = monthly fee × gross margin ÷ monthly churn",
            listOf(CalcInput("fee", "Monthly fee"), CalcInput("margin", "Gross margin", unit = "%"), CalcInput("churn", "Monthly churn", unit = "%", allowZero = false)),
            "10.7") { v ->
            val ltv = v["fee"]!! * v["margin"]!! / 100 / (v["churn"]!! / 100)
            CalcResult(listOf(CalcLine("Average lifetime", "%.1f months".format(100 / v["churn"]!!)), CalcLine("LTV", Fmt.inr(ltv), true)),
                listOf(EST, "Assumes churn stays constant."))
        },
        Calculator("ltv_cac", "LTV : CAC ratio", "Is acquiring customers worth it?",
            "Ratio = LTV ÷ CAC; payback = CAC ÷ monthly gross profit per customer",
            listOf(CalcInput("ltv", "LTV"), CalcInput("cac", "CAC", allowZero = false), CalcInput("monthly", "Monthly gross profit per customer", default = "0")),
            "10.7") { v ->
            val ratio = v["ltv"]!! / v["cac"]!!
            val notes = mutableListOf(when {
                ratio < 1 -> "Each customer costs more than they bring: acquisition destroys value."
                ratio < 3 -> "Positive but thin; improve retention or lower CAC before scaling spend."
                else -> "Healthy by a common rule of thumb (≥3), if your LTV assumptions hold."
            })
            val lines = mutableListOf(CalcLine("LTV : CAC", "%.2f".format(ratio), true))
            if (v["monthly"]!! > 0) lines += CalcLine("CAC payback", "%.1f months".format(v["cac"]!! / v["monthly"]!!))
            CalcResult(lines, notes)
        },
        Calculator("conversion", "Conversion rate", "Share of people who took the action.",
            "Conversion = actions ÷ people who had the chance × 100",
            listOf(CalcInput("visitors", "Visitors / viewers", unit = "#", allowZero = false), CalcInput("actions", "Buyers / sign-ups", unit = "#")),
            "7.8") { v ->
            if (v["actions"]!! > v["visitors"]!!) CalcResult(emptyList(), error = "Actions can't exceed the number of people.")
            else CalcResult(listOf(CalcLine("Conversion rate", Fmt.pct(v["actions"]!! * 100 / v["visitors"]!!), true)),
                listOf("Measure each funnel step separately to find where people drop off."))
        },
        Calculator("roi", "Marketing ROI", "Return on a marketing spend, using gross profit.",
            "ROI = (gross profit from the campaign − cost) ÷ cost × 100",
            listOf(CalcInput("cost", "Campaign cost", allowZero = false), CalcInput("revenue", "Revenue from the campaign"), CalcInput("margin", "Gross margin", unit = "%")),
            "7.10") { v ->
            val gp = v["revenue"]!! * v["margin"]!! / 100
            val roi = (gp - v["cost"]!!) / v["cost"]!! * 100
            CalcResult(listOf(CalcLine("Gross profit from campaign", Fmt.inr(gp)), CalcLine("ROI", Fmt.pct(roi), true)),
                listOf("Attribution is uncertain: some buyers might have bought anyway.", EST))
        },
        Calculator("subscription", "Membership revenue projection", "Members and monthly revenue over time with growth and churn.",
            "Members(next) = members × (1 − churn) + new members; MRR = members × fee",
            listOf(CalcInput("start", "Starting members", unit = "#"), CalcInput("new", "New members per month", unit = "#"),
                CalcInput("churn", "Monthly churn", unit = "%"), CalcInput("fee", "Monthly fee"), CalcInput("months", "Months", unit = "#", allowZero = false, default = "12")),
            "10.9") { v ->
            val months = v["months"]!!.toInt().coerceIn(1, 60)
            var m = v["start"]!!
            val lines = ArrayList<CalcLine>()
            var total = 0.0
            for (i in 1..months) {
                m = m * (1 - v["churn"]!! / 100) + v["new"]!!
                total += m * v["fee"]!!
                if (i == 1 || i % 3 == 0 || i == months) lines += CalcLine("Month $i", "${m.toInt()} members · ${Fmt.inr(m * v["fee"]!!)}/mo")
            }
            val steady = if (v["churn"]!! > 0) v["new"]!! / (v["churn"]!! / 100) else Double.POSITIVE_INFINITY
            lines += CalcLine("Total revenue over $months months", Fmt.inr(total), true)
            CalcResult(lines, listOf(EST, if (steady.isInfinite()) "With zero churn, members grow forever — unrealistic; enter an honest churn rate."
                else "Members level off near ${steady.toInt()} when new members equal those leaving."))
        },
        Calculator("runway", "Cash runway", "How long your cash lasts if things continue as now.",
            "Runway = cash ÷ (monthly costs − monthly income)",
            listOf(CalcInput("cash", "Cash in bank"), CalcInput("costs", "Monthly costs"), CalcInput("income", "Monthly income")),
            "1.8") { v ->
            val burn = v["costs"]!! - v["income"]!!
            if (burn <= 0) CalcResult(listOf(CalcLine("Burn rate", Fmt.inr(0.0)), CalcLine("Runway", "Not burning cash", true)),
                listOf("Income covers costs. Still keep a buffer for slow months and late payments."))
            else CalcResult(listOf(CalcLine("Burn rate", Fmt.inr(burn) + "/month"), CalcLine("Runway", "%.1f months".format(v["cash"]!! / burn), true)),
                listOf("Assumes costs and income stay constant."))
        },
        Calculator("cashflow", "3-month cash forecast", "Running bank balance from expected inflows and outflows.",
            "Balance(next) = balance + inflow − outflow",
            listOf(CalcInput("start", "Starting balance", allowNegative = true),
                CalcInput("in1", "Month 1 inflow"), CalcInput("out1", "Month 1 outflow"),
                CalcInput("in2", "Month 2 inflow"), CalcInput("out2", "Month 2 outflow"),
                CalcInput("in3", "Month 3 inflow"), CalcInput("out3", "Month 3 outflow")),
            "1.8") { v ->
            var b = v["start"]!!
            val lines = ArrayList<CalcLine>()
            var low = b
            for (i in 1..3) { b += v["in$i"]!! - v["out$i"]!!; low = minOf(low, b); lines += CalcLine("End of month $i", Fmt.inr(b), b < 0) }
            CalcResult(lines, listOf(if (low < 0) "Cash goes negative — plan deposits, delays or cuts before it happens." else "Lowest balance: ${Fmt.inr(low)}."))
        },
        Calculator("growth", "Growth scenarios", "Monthly revenue after N months under three growth rates.",
            "Revenue(n) = current × (1 + growth)^n",
            listOf(CalcInput("current", "Current monthly revenue"), CalcInput("low", "Conservative growth / month", unit = "%", allowNegative = true),
                CalcInput("base", "Base growth / month", unit = "%", allowNegative = true), CalcInput("high", "Optimistic growth / month", unit = "%", allowNegative = true),
                CalcInput("months", "Months", unit = "#", allowZero = false, default = "12")),
            "10.9") { v ->
            val n = v["months"]!!.toInt().coerceIn(1, 120)
            fun f(g: Double) = v["current"]!! * (1 + g / 100).pow(n)
            CalcResult(listOf(CalcLine("Conservative", Fmt.inr(f(v["low"]!!))), CalcLine("Base", Fmt.inr(f(v["base"]!!)), true), CalcLine("Optimistic", Fmt.inr(f(v["high"]!!)))),
                listOf("Scenarios, not predictions. Compounding makes small differences in monthly growth very large over time.",
                    "Revenue only — check margins to see what profit each scenario implies."))
        },
    )

    fun byId(id: String) = all.firstOrNull { it.id == id }
}
