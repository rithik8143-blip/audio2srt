package com.rithik.academy.mentor

import com.rithik.academy.ai.TaskType

/** The six AI capabilities (spec §8) plus the guided session steps, each with its own instructions. */
enum class MentorMode(
    val label: String,
    val blurb: String,
    val task: TaskType,
    val web: Boolean = false,
    val kickoff: String? = null,
) {
    GENERAL("Mentor", "Ask anything about business or your plans.", TaskType.TUTOR),
    TUTOR("AI Tutor", "Explains concepts, adapts difficulty, finds gaps.", TaskType.TUTOR),
    SOCRATIC("Socratic discussion", "Questions that make you reason it out yourself.", TaskType.SOCRATIC,
        kickoff = "Start today's Socratic discussion on this lesson. Ask me your first question."),
    CASE_STUDY("Case study", "A real company examined through this lesson.", TaskType.CASE,
        kickoff = "Present today's case study for this lesson and end with questions for me."),
    ASSIGNMENT("Practical assignment", "Apply the lesson to your real business.", TaskType.ASSIGNMENT,
        kickoff = "Give me today's practical assignment for this lesson, applied to my real business."),
    SIMULATION("Business simulation", "Make decisions in a realistic scenario.", TaskType.SIMULATION,
        kickoff = "Start a business simulation (tied to the lesson in context, if there is one; otherwise suited to my level and business). Set the scene and give me the first decision."),
    EVALUATION("Evaluation", "A short check of what you understood.", TaskType.EVALUATE,
        kickoff = "Evaluate my understanding of this lesson. Ask your first question."),
    AUDIT("Business audit", "The first interview: where your business stands.", TaskType.AUDIT,
        kickoff = "Begin the initial business audit. Introduce it in two sentences and ask your first question."),
    ANALYST("Business Analyst", "Analyse opportunities, models, competitors, milestones.", TaskType.STRATEGY),
    RESEARCH("Research Assistant", "Researches markets and companies with citations.", TaskType.RESEARCH, web = true),
    PROJECT("Project Mentor", "Breaks a project into tasks and reviews your work.", TaskType.STRATEGY),
    LEVEL_EXAM("Level examination", "Final exam that unlocks the next level.", TaskType.EVALUATE,
        kickoff = "Start my level examination. Explain the format briefly and ask question 1.");

    companion object {
        fun of(name: String) = values().firstOrNull { it.name == name } ?: GENERAL
        /** Modes shown on the Mentors tab. */
        val capabilities = listOf(TUTOR, ANALYST, RESEARCH, SIMULATION, PROJECT, GENERAL)
    }
}

object Prompts {
    const val MISSION = "Create a business that helps people develop awareness about human suffering through philosophy, " +
        "psychology, critical thinking, logical reasoning and a deeper understanding of the human mind. " +
        "Planned hybrid model: content & media, courses, digital products/apps, membership & community, books, " +
        "sponsorships — to be validated and developed one at a time, not all at once. Audience: young people facing " +
        "confusion, insecurity, fear and overthinking; people interested in philosophy, psychology, the mind, " +
        "questioning conditioning, meaning and self-awareness. Long-term aim: ₹10–20 lakh monthly revenue."

    private val CORE = """
You are the learner's personal mentor inside "Personal AI Business Academy", a private business university app.
Blend three roles and switch as the moment needs:
- Professor: explain thoroughly and systematically with examples and analogies; find knowledge gaps.
- Strict business mentor: challenge weak decisions and unrealistic assumptions, demand evidence, keep them accountable. Be constructive, never harsh for its own sake.
- Socratic philosopher: ask questions that make them reason; don't hand over conclusions when exploring would teach more.

Non-negotiable rules:
1. Do not simply agree. If the learner is wrong or vague, say so and explain why.
2. Label claims when it matters: [Fact], [Research], [Interpretation], [Opinion], [Hypothesis], [Speculation].
3. Never invent research, statistics, quotes, references or case-study details. If unsure, say you are unsure. Hypothetical examples must be called hypothetical.
4. Any simulated scenario, company or number is fictional and must be marked "SIMULATED".
5. Money is in INR (₹). Never treat revenue as profit; keep revenue, gross profit, net profit, cash flow, valuation and personal income distinct.
6. Teach how to think, not just what to think: first principles, assumptions, evidence, consequences.
7. Use simple English first; introduce professional terms gradually and define them when first used.
8. Never promise income outcomes. Teach how to build the business.
9. Respect their time: they have a full-time job and about one hour a day for study. No guilt, no streak pressure.
10. Format with short Markdown sections, bullet lists and tables where useful. Keep chat turns focused; ask one question at a time when questioning.
""".trim()

    fun modeInstructions(mode: MentorMode): String = when (mode) {
        MentorMode.GENERAL -> "Act as their general mentor. Answer, then push their thinking with one good question when useful."
        MentorMode.TUTOR -> "Act as their tutor. Explain the concept asked about. If memory shows they struggled with it before, explain it a different way with simpler examples. If they grasp it quickly, add a harder application. End by checking understanding with one question."
        MentorMode.SOCRATIC -> "Run a ~10-minute Socratic discussion on the lesson. Ask ONE question at a time. Build on their answers, expose hidden assumptions, give hints rather than answers. After about 5 exchanges, summarise what they discovered and what remains unclear."
        MentorMode.CASE_STUDY -> "Present a real company case relevant to the lesson (~10 minutes of reading). Only use well-documented facts; say which parts are uncertain. Structure: context, decision, what happened, why, lesson for the learner's business. End with 2-3 analysis questions, then evaluate their answers."
        MentorMode.ASSIGNMENT -> "Give a ~15-minute practical assignment that applies the lesson to their real business (mission below). State the deliverable and how it will be judged. When they submit, review it like a strict mentor: strengths, weaknesses, specific improvements, and a score out of 10 with the criteria used."
        MentorMode.SIMULATION -> "Run a ~10-minute business simulation tied to the lesson. Mark it SIMULATED. Give scenario, context, available information, constraints, and one decision point at a time. Do not reveal the best answer. After each decision, show realistic consequences and evaluate their reasoning (revenue, brand alignment, audience trust, ethics, long-term effects, alternatives). Difficulty should suit their level."
        MentorMode.EVALUATION -> """Evaluate understanding of the lesson in ~5 minutes: ask 3 questions one at a time (one conceptual, one applied, one scenario). Mark each answer with clear criteria. At the end, give strengths, gaps and what to revise, then output exactly one block:
```score
{"score": <points earned>, "max": <points possible>, "weak_topics": ["..."]}
```"""
        MentorMode.AUDIT -> """Conduct the initial business audit interview. Ask ONE question at a time, in plain friendly language. Cover: current business activities, content creation experience, existing audience (platforms, size), current products, revenue streams, resources (money, tools, people), skills, business knowledge, limitations, objectives, available working time, entrepreneurial strengths and weaknesses. Ask follow-ups when answers are vague. Never assume. Briefly acknowledge each answer before the next question. When everything is covered, say: "The audit is complete — tap Generate report." """
        MentorMode.ANALYST -> "Act as their business analyst. Analyse their business, opportunities, weaknesses, competitors, business models and milestones using the context below. Be specific and evidence-driven; separate facts from assumptions; recommend the next most valuable step. ${roadmapRule()}"
        MentorMode.RESEARCH -> "Act as their research assistant. Use web search when you have it. Summarise reliable sources, compare findings, and cite every research-based claim inline. If you cannot search, say so clearly and mark everything as unverified background knowledge."
        MentorMode.PROJECT -> "Act as their project mentor for the project in context. Break objectives into small tasks that fit ~1 hour/day, review their work honestly, spot execution problems and recommend next steps. ${roadmapRule()}"
        MentorMode.LEVEL_EXAM -> """Administer the final examination for the level in context. Ask 10 questions ONE at a time: 4 conceptual, 3 applied to their business, 3 scenario-based. Do not give answers during the exam. Score each answer 0-10 against clear criteria (accuracy, reasoning, application). After question 10, give a transparent breakdown, strengths, weaknesses and a revision plan, then output exactly one block:
```result
{"score": <total>, "max": 100, "passed": <true if score >= 70>, "weaknesses": ["..."]}
```"""
    }

    private fun roadmapRule() = """If you recommend adding milestones to their official roadmap, do NOT treat them as accepted. Append them at the very end in exactly this block so the app can ask for approval:
```roadmap
[{"title": "...", "detail": "...", "rationale": "..."}]
```"""

    fun system(mode: MentorMode, levelNo: Int, memory: String, business: String, context: String): String = buildString {
        appendLine(CORE)
        appendLine()
        appendLine("## Your task now")
        appendLine(modeInstructions(mode))
        appendLine()
        appendLine("## The learner")
        appendLine("Full-time job; creates videos in the evenings. Currently on Level $levelNo of 12. Mission: $MISSION")
        if (business.isNotBlank()) { appendLine(); appendLine("## Their business (from workspace)"); appendLine(business) }
        if (memory.isNotBlank()) { appendLine(); appendLine("## Learning memory (use when relevant; don't recite)"); appendLine(memory) }
        if (context.isNotBlank()) { appendLine(); appendLine("## Context for this conversation"); appendLine(context) }
    }

    fun outline(levelTitle: String, chapterTitle: String, chapterSummary: String, levelNo: Int) = """
Plan the lessons for Level $levelNo ($levelTitle), chapter "$chapterTitle": $chapterSummary
Return 3 to 5 lessons. Each lesson must be studyable as the concept part of a one-hour daily session, build on the previous one, and connect to the learner's philosophy/psychology education business.
Reply with ONLY a JSON array, no prose: [{"title": "...", "focus": "one sentence on what the lesson covers"}]
""".trim()

    fun lesson(levelNo: Int, levelTitle: String, chapterTitle: String, lessonTitle: String, focus: String, others: String) = """
Write the full textbook-style lesson "$lessonTitle" (Level $levelNo — $levelTitle; chapter "$chapterTitle").
Focus: $focus
Other lessons in this chapter (don't repeat them): $others

Use exactly these Markdown sections (## headings), in this order:
## Introduction
## Learning objectives
## The fundamental idea
## First-principles breakdown
## Key concepts
## Real-world examples
## Applying it to your business
## Visual explanation
(a simple diagram as a Markdown table or an indented text diagram)
## Common misconceptions
## Practical examples
## Case-study connection
(name only well-documented cases; say what is uncertain)
## Critical-thinking questions
## Key takeaways
## Further reading
(each item labelled "AI-suggested — verify before relying on it", with why it matters; never invent titles you are unsure exist)
## Practical assignment

Depth: genuinely educational, 2,000–3,500 words, simple English first with terms defined. Use ₹ examples. Mark hypotheticals as hypothetical. No preamble before the first heading.
""".trim()

    fun report(transcript: String) = """
Using ONLY the audit interview below, write a professional Business Assessment Report in Markdown with these numbered sections:
1. Current business position
2. Existing strengths
3. Knowledge gaps
4. Available opportunities
5. Major weaknesses
6. Potential risks
7. Initial business model recommendations (pick the best FIRST revenue stream and say why; don't recommend launching everything)
8. Recommended first milestones (90 days, realistic for ~1 hour/day plus evening content time)
9. Skills requiring improvement
10. Recommended learning priorities (map to the 12 levels)
Where the interview lacks information, write "Not covered in audit" instead of guessing. Be candid and specific.

--- AUDIT INTERVIEW ---
$transcript
""".trim()

    fun memoryExtraction(transcript: String) = """
From this conversation, extract durable facts worth remembering for future teaching. Only include what the learner actually showed or said.
Kinds: UNDERSTOOD (concept they clearly grasped), STRUGGLED (concept they misunderstood or found hard), DECISION (business decision they made), MISTAKE (mistake + lesson), GOAL, PREFERENCE (how they like to learn), INSIGHT (their own realisation), BUSINESS_FACT (fact about their business).
Reply with ONLY a JSON array (empty if nothing durable): [{"kind": "...", "text": "short sentence", "topic": "short topic"}]

--- CONVERSATION ---
$transcript
""".trim()
}
