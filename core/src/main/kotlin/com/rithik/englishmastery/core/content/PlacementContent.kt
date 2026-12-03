package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory

/** The placement assessment: items spread from A1 to C2 in every section. */
internal object PlacementContent {

    private val items = ArrayList<PlacementItem>()

    private fun section(section: PlacementSection, skill: Skill, level: CefrLevel, cat: MistakeCategory, rules: List<String> = emptyList(), block: Ex.() -> Unit) {
        val ex = Ex("pl-${section.name.lowercase()}-${level.name.lowercase()}", skill, level, cat, rules)
        ex.block()
        items += ex.list.map { PlacementItem(section, it) }
    }

    val passages: List<ReadingPassage>

    init {
        // ---------------- Grammar (2 per level)
        val G = PlacementSection.GRAMMAR
        section(G, Skill.GRAMMAR, A1, MistakeCategory.SUBJECT_VERB_AGREEMENT, listOf("present-simple")) {
            mcq("She ___ in a hospital.", listOf("works", "work", "working"), 0, "He/she/it + verb-s.")
            mcq("___ you like coffee?", listOf("Do", "Does", "Are"), 0, "Do + you + base verb.", cat = MistakeCategory.QUESTIONS_NEGATIVES)
        }
        section(G, Skill.GRAMMAR, A2, MistakeCategory.TENSES, listOf("past-simple")) {
            mcq("Yesterday we ___ to the beach.", listOf("went", "go", "have gone"), 0, "Finished past time → past simple.")
            mcq("This phone is ___ than my old one.", listOf("better", "more better", "best"), 0, "Irregular comparative.", cat = MistakeCategory.WORD_CHOICE, rules = listOf("comparatives"))
        }
        section(G, Skill.GRAMMAR, B1, MistakeCategory.TENSES, listOf("present-perfect")) {
            mcq("I ___ here since 2019.", listOf("have lived", "live", "am living"), 0, "Since + starting point → present perfect.")
            mcq("If it ___ tomorrow, we'll cancel the picnic.", listOf("rains", "will rain", "would rain"), 0, "First conditional: if + present.", cat = MistakeCategory.CONDITIONALS, rules = listOf("first-conditional"))
        }
        section(G, Skill.GRAMMAR, B2, MistakeCategory.CONDITIONALS, listOf("conditionals-advanced")) {
            mcq("If I ___ the email, I would have replied.", listOf("had seen", "saw", "would see"), 0, "Third conditional: had + participle.")
            mcq("She asked me where ___.", listOf("I lived", "did I live", "do I live"), 0, "Reported question: statement order.", cat = MistakeCategory.REPORTED_SPEECH, rules = listOf("reported-questions"))
        }
        section(G, Skill.GRAMMAR, C1, MistakeCategory.WORD_ORDER, listOf("inversion")) {
            mcq("Not only ___ late, but he also forgot the documents.", listOf("did he arrive", "he arrived", "arrived he"), 0, "Inversion after 'Not only'.")
            mcq("___ the report, she sent it to the client.", listOf("Having checked", "Checked", "Having check"), 0, "Perfect participle clause.", cat = MistakeCategory.CLAUSES, rules = listOf("participle-clauses"))
        }
        section(G, Skill.GRAMMAR, C2, MistakeCategory.CONDITIONALS, listOf("formal-subjunctive")) {
            mcq("The board insisted that the CEO ___ immediately.", listOf("resign", "resigns", "resigned"), 0, "Formal subjunctive: base form.")
            mcq("___ it not for her intervention, the deal would have collapsed.", listOf("Were", "Was", "If"), 0, "Inverted conditional: Were it not for...", cat = MistakeCategory.WORD_ORDER, rules = listOf("inversion"))
        }

        // ---------------- Vocabulary (2 per level)
        val V = PlacementSection.VOCABULARY
        section(V, Skill.VOCABULARY, A1, MistakeCategory.VOCABULARY) {
            mcq("The opposite of 'cheap' is:", listOf("expensive", "small", "fast"), 0, "cheap ↔ expensive")
            mcq("I'm ___. I need to sleep.", listOf("tired", "hungry", "busy"), 0, "Needing sleep = tired.")
        }
        section(V, Skill.VOCABULARY, A2, MistakeCategory.VOCABULARY) {
            mcq("We must finish the report before the ___ on Friday.", listOf("deadline", "colleague", "habit"), 0, "The time by which work must be finished.")
            mcq("Choose the natural phrase:", listOf("make a mistake", "do a mistake", "take a mistake"), 0, "Collocation: make a mistake.", cat = MistakeCategory.WORD_CHOICE)
        }
        section(V, Skill.VOCABULARY, B1, MistakeCategory.VOCABULARY) {
            mcq("There is no ___ that the story is true.", listOf("evidence", "opinion", "attitude"), 0, "Facts that show something is true = evidence.")
            mcq("The new system is more ___: it saves time and energy.", listOf("efficient", "responsible", "patient"), 0, "Efficient = no waste.")
        }
        section(V, Skill.VOCABULARY, B2, MistakeCategory.VOCABULARY) {
            mcq("I ___ the meeting was cancelled, but nobody had told me.", listOf("assumed", "justified", "maintained"), 0, "Believed without proof = assumed.")
            mcq("There has been a ___ increase in sales — almost 40%.", listOf("significant", "concise", "inevitable"), 0, "Large and important = significant.")
        }
        section(V, Skill.VOCABULARY, C1, MistakeCategory.VOCABULARY) {
            mcq("Her explanation sounds ___, but we need evidence before we accept it.", listOf("plausible", "ubiquitous", "articulate"), 0, "Seems reasonable = plausible.")
            mcq("The new measures aim to ___ the risks, not eliminate them.", listOf("mitigate", "undermine", "advocate"), 0, "Make less serious = mitigate.")
        }
        section(V, Skill.VOCABULARY, C2, MistakeCategory.VOCABULARY) {
            mcq("The link between the two events is ___ at best.", listOf("tenuous", "salient", "pragmatic"), 0, "Very weak = tenuous.")
            mcq("Two independent studies ___ the original findings.", listOf("corroborate", "equivocate", "conjecture"), 0, "Support with evidence = corroborate.")
        }

        // ---------------- Sentence construction
        val S = PlacementSection.SENTENCE
        section(S, Skill.SENTENCE, A1, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics")) {
            arrange("I go to the gym every day.")
            fix("He go to school by bus.", "He goes to school by bus.", why = "He + goes.", cat = MistakeCategory.SUBJECT_VERB_AGREEMENT, rules = listOf("sva"))
        }
        section(S, Skill.SENTENCE, A2, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-expansion")) {
            fix("I to improve my English read books.", "I read books to improve my English.", why = "Purpose at the end.", cat = MistakeCategory.WORD_ORDER, rules = listOf("word-order"))
        }
        section(S, Skill.SENTENCE, B1, MistakeCategory.CLAUSES, listOf("compound-sentences")) {
            combine("It was raining. We stayed at home.", "It was raining, so we stayed at home.", "We stayed at home because it was raining.", "Because it was raining, we stayed at home.", "It was raining, so we stayed home.", "We stayed home because it was raining.",
                why = "Use so/because.")
            fix("It was late, I went home.", "It was late, so I went home.", "It was late; I went home.", "It was late. I went home.", "I went home because it was late.", why = "Comma splice.")
        }
        section(S, Skill.SENTENCE, B2, MistakeCategory.CLAUSES, listOf("complex-sentences")) {
            fix("Although it was expensive, but we bought it.", "Although it was expensive, we bought it.", "It was expensive, but we bought it.", why = "One connector only.")
            mcq("Which is a complete, correct sentence?", listOf("Because the train was late, I missed the meeting.", "Because the train was late.", "The train was late, I missed the meeting."), 0, "A dependent clause needs a main clause; no comma splice.")
        }
        section(S, Skill.SENTENCE, C1, MistakeCategory.SENTENCE_STRUCTURE, listOf("participle-clauses")) {
            mcq("Which sentence is correct?", listOf("Having reviewed the data, we revised the plan.", "Having reviewed the data, the plan was revised.", "Reviewed the data, we revised the plan."), 0, "The participle's subject must match the main clause.")
        }
        section(S, Skill.SENTENCE, C2, MistakeCategory.STYLE, listOf("natural-expression")) {
            mcq("Which is the most concise and natural?", listOf("We decided to reduce costs.", "We made a decision to make a reduction in costs.", "A decision was made by us to reduce the costs of things."), 0, "Strong verbs, no redundancy.")
        }

        // ---------------- Thought organization
        val O = PlacementSection.ORGANIZING
        section(O, Skill.ORGANIZING, A1, MistakeCategory.THOUGHT_ORGANIZATION, listOf("main-idea")) {
            mcq("Which sentence is the main idea? 'I love Sundays. I sleep late. I see my family. I don't work.'", listOf("I love Sundays.", "I sleep late.", "I don't work."), 0, "The others support it.")
        }
        section(O, Skill.ORGANIZING, A2, MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order")) {
            order("Put the instructions in order.", listOf("First, open the app.", "Then choose a lesson.", "After that, do the exercises.", "Finally, check your mistakes."), "Time order.")
        }
        section(O, Skill.ORGANIZING, B1, MistakeCategory.THOUGHT_ORGANIZATION, listOf("peec")) {
            order("Put the paragraph in order.", listOf("Reading every day improves your vocabulary.", "This is because you see words used in real contexts.", "For example, you might learn 'reluctant' from a news story.", "So even ten minutes of reading a day helps."), "Point → Explanation → Example → Conclusion.")
        }
        section(O, Skill.ORGANIZING, B2, MistakeCategory.THOUGHT_ORGANIZATION, listOf("argument-structure")) {
            mcq("In an argument, what should come after presenting a counter-argument?", listOf("A response to it", "A new unrelated topic", "Nothing — end the text"), 0, "Claim → reasons → evidence → counter → response → conclusion.")
        }
        section(O, Skill.ORGANIZING, C1, MistakeCategory.THOUGHT_ORGANIZATION, listOf("investigation")) {
            order("Put the explanation in order.", listOf("Why do some teams make better decisions?", "Researchers studied twenty teams for a year.", "Teams that discussed disagreements made fewer mistakes.", "This suggests that open debate tests assumptions.", "So leaders should invite dissent before deciding."),
                "Question → Investigation → Evidence → Analysis → Conclusion.")
        }
        section(O, Skill.ORGANIZING, C2, MistakeCategory.THOUGHT_ORGANIZATION, listOf("synthesis")) {
            mcq("Which sentence synthesises two views rather than listing them?", listOf("Although the two studies disagree on the cause, both suggest that early intervention is what matters most.", "Study A says X. Study B says Y.", "There are many different opinions on this topic."), 0, "Synthesis connects the views into a new conclusion.")
        }

        // ---------------- Writing (open)
        val W = PlacementSection.WRITING
        section(W, Skill.SENTENCE, A2, MistakeCategory.SENTENCE_STRUCTURE) {
            paragraph("Describe your typical day in 3–5 sentences.", "I usually wake up at six and go for a walk. Then I have breakfast and take the bus to work. I work in an office until five. In the evening, I cook dinner and call my parents.",
                sentences(3), minW(25), cat = MistakeCategory.SENTENCE_STRUCTURE)
        }
        section(W, Skill.ORGANIZING, B2, MistakeCategory.THOUGHT_ORGANIZATION) {
            paragraph("Why do people sometimes believe false information? Explain in 4–6 sentences.", "People often believe false information because it confirms what they already think. Surprising or emotional stories also spread faster than calm, accurate ones. In addition, when we see a claim many times, it starts to feel true. As a result, checking sources and slowing down before sharing are important habits.",
                sentences(4), minW(50), Signals.reason, topic = TopicCategory.CRITICAL_THINKING)
        }

        // ---------------- Reading passages
        val pa = ReadingPassage("pl-read-a2", A2, "The New Café", "Short text", TopicCategory.EVERYDAY, """
            A new café opened on our street last month. It is small, but it is always busy. The owner, Priya, bakes all the bread herself early every morning.
            At first, some neighbours were unhappy because the café plays music in the evening. Priya listened to them and now she turns the music off at nine o'clock. Now everyone is happy.
        """.trimIndent(), Ex("pl-read-a2", Skill.READING, A2, MistakeCategory.READING, emptyList()).apply {
            mcq("Why were some neighbours unhappy?", listOf("Because of the evening music", "Because the bread was expensive", "Because the café is small"), 0, "'...because the café plays music in the evening.'")
            mcq("What does the story show about Priya?", listOf("She listens to her neighbours.", "She doesn't like music.", "She is new to baking."), 0, "She changed the music time after listening.")
        }.list)
        val pb = ReadingPassage("pl-read-b2", B2, "Four-Day Weeks", "Article", TopicCategory.PROFESSIONAL, """
            Trials of a four-day working week, with no loss of pay, have reported encouraging results: lower stress, fewer sick days and, in many companies, no fall in productivity. Supporters argue that shorter weeks force teams to cut unnecessary meetings and focus on what matters.
            Sceptics are less convinced. They note that the companies taking part chose to join, so they may have been unusually well suited to the change. Results from hospitals or factories, where work cannot simply be compressed, could look very different.
        """.trimIndent(), Ex("pl-read-b2", Skill.READING, B2, MistakeCategory.READING, emptyList()).apply {
            mcq("What is the sceptics' main concern?", listOf("The companies in the trials may not represent all workplaces.", "Workers will be paid less.", "Stress will increase."), 0, "Self-selection: they 'chose to join'.")
            mcq("What do supporters say shorter weeks force teams to do?", listOf("Cut unnecessary meetings", "Work longer days", "Hire more staff"), 0, "'force teams to cut unnecessary meetings'.")
            mcq("Which statement best evaluates the evidence?", listOf("It is promising but may not apply to every type of job.", "It proves four-day weeks work everywhere.", "It proves four-day weeks never work."), 0, "Balanced evaluation.")
        }.list)
        val pc = ReadingPassage("pl-read-c1", C1, "The Expert Problem", "Essay extract", TopicCategory.CRITICAL_THINKING, """
            We depend on experts for almost everything we believe about medicine, climate or economics, yet few of us can evaluate their reasoning directly. Trust is therefore unavoidable; the question is how to allocate it. A useful heuristic is to prefer claims that are open to correction: fields in which errors are routinely exposed and retracted deserve more confidence than those in which they are quietly ignored. Paradoxically, then, a discipline that frequently admits mistakes may be more reliable than one that never seems to make any.
        """.trimIndent(), Ex("pl-read-c1", Skill.READING, C1, MistakeCategory.READING, emptyList()).apply {
            mcq("According to the author, which fields deserve more trust?", listOf("Those that openly expose and correct errors", "Those that never make mistakes", "Those with the most experts"), 0, "'fields in which errors are routinely exposed and retracted deserve more confidence'.")
            mcq("Why does the author call the final point a paradox?", listOf("Admitting mistakes seems like weakness but signals reliability.", "Experts are always wrong.", "Trust is impossible."), 0, "It contradicts the intuitive view.")
            mcq("What assumption underlies the heuristic?", listOf("Correction processes tend to improve accuracy over time.", "All experts are honest.", "Ordinary people can check every claim."), 0, "The heuristic only works if correction leads to better knowledge.")
        }.list)
        passages = listOf(pa, pb, pc)
        for (p in passages) items += p.questions.map { PlacementItem(PlacementSection.READING, it, p.id) }
    }

    val all: List<PlacementItem> = items.toList()

    val speakingPrompt = "Introduce yourself and describe one goal you have for the next year. Explain why it matters to you and how you plan to achieve it. (About 1 minute.)"
    val speakingModel = "Hi, I'm Rahul. I work as a data analyst in Hyderabad. One goal I have for next year is to give a presentation at an international conference. It matters to me because I want to share my team's work and build my confidence. To achieve it, I'm practising speaking every day and I've asked my manager for feedback on my slides."

    fun objectiveCount() = all.count { it.exercise.type != ExerciseType.PARAGRAPH }
    fun exercises(): List<Exercise> = all.map { it.exercise }
}
