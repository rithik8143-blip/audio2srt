package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.engine.TextTools
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.LessonSection
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.VocabDomain
import com.rithik.englishmastery.core.model.VocabWord

/**
 * Module E — Vocabulary. Each entry:
 * word | part of speech | level | domain | meaning | example | usage | synonyms | antonyms | collocations (;) | related | application
 */
internal object VocabularyContent {

    private val raw = listOf(
        // ---------------- A1 everyday
        "busy|adjective|A1|EVERYDAY|having a lot to do|I am very busy at work this week.|Use for people, days and places with lots of activity.|occupied, hectic|free, idle|a busy day; a busy street; busy with work|business, busily|Describe your schedule: 'Monday is my busiest day.'",
        "early|adjective/adverb|A1|EVERYDAY|before the usual or expected time|I wake up early on weekdays.|Opposite of late; also 'early morning'.|soon, ahead of time|late|early morning; wake up early; an early start|earlier, earliest|Talk about routines and appointments.",
        "cheap|adjective|A1|EVERYDAY|costing little money|The vegetables at this market are cheap.|Can sound negative (low quality); 'inexpensive' is more neutral.|inexpensive, affordable|expensive|cheap food; cheap tickets; really cheap|cheaply, cheaper|Compare prices when shopping.",
        "tired|adjective|A1|EVERYDAY|needing rest or sleep|I feel tired after a long day.|'Tired of' = bored with something.|exhausted, sleepy|energetic, rested|feel tired; very tired; tired of waiting|tiredness, tiring|Explain how you feel and why.",
        "favourite|adjective|A1|EVERYDAY|liked more than all the others|Biryani is my favourite food.|US spelling: favorite.|preferred, best-loved|least favourite|my favourite food; favourite song; all-time favourite|favour, favourable|Talk about preferences.",
        "neighbour|noun|A1|SOCIAL_PROXY|a person who lives near you|My neighbour helps me carry my shopping.|US spelling: neighbor.|resident next door|stranger|next-door neighbour; friendly neighbour; neighbour's house|neighbourhood, neighbouring|Describe the people around you.",
        "weather|noun|A1|EVERYDAY|the state of the air outside: hot, cold, rain, sun|The weather is hot and sunny today.|Uncountable: no 'a' (not 'a good weather').|climate (long-term)|—|good weather; bad weather; weather forecast|weather report|Small talk with anyone.",
        "kitchen|noun|A1|EVERYDAY|the room where you cook|We eat breakfast in the kitchen.|—|cooking area|—|kitchen table; in the kitchen; kitchen sink|cook, cooker|Describe your home.",
        "invite|verb|A1|EVERYDAY|to ask someone to come to an event|I want to invite my friends to dinner.|invite someone to something.|ask|exclude|invite someone to a party; invite friends over|invitation, invited|Make plans with people.",
        "quiet|adjective|A1|EVERYDAY|making little or no noise|The library is very quiet.|Don't confuse with 'quite' (= fairly).|silent, peaceful|noisy, loud|a quiet place; keep quiet; quiet street|quietly, quietness|Describe places.",
        "simple|adjective|A1|EVERYDAY|easy to understand or do|The instructions are simple.|—|easy, clear|complicated, difficult|a simple question; simple life; keep it simple|simply, simplify|Explain things clearly.",
        "different|adjective|A1|EVERYDAY|not the same|My brother and I have different hobbies.|different from (UK also 'to').|unlike, distinct|same, similar|very different; different from; a different way|difference, differ|Compare people and things.",
        // ---------------- A2 everyday/professional
        "improve|verb|A2|EVERYDAY|to make or become better|I want to improve my English.|improve + object, or improve on something.|get better, develop|worsen|improve skills; improve quickly; greatly improve|improvement, improved|Talk about goals.",
        "decide|verb|A2|EVERYDAY|to choose after thinking|We decided to stay at home.|decide + to + verb; decide on something.|choose, determine|hesitate|decide to go; finally decide; decide on a plan|decision, decisive|Explain choices.",
        "habit|noun|A2|EVERYDAY|something you do regularly, often without thinking|Reading before bed is a good habit.|form a habit / break a habit.|routine, practice|—|good habit; bad habit; break a habit; form a habit|habitual|Describe routines and changes.",
        "deadline|noun|A2|PROFESSIONAL|the time by which something must be finished|The deadline for the report is Friday.|meet a deadline / miss a deadline.|due date, time limit|—|meet a deadline; miss a deadline; tight deadline|—|Workplace planning.",
        "colleague|noun|A2|PROFESSIONAL|a person you work with|My colleague helped me with the presentation.|More formal than 'co-worker'.|co-worker, teammate|—|a close colleague; former colleague; work colleagues|—|Talk about your workplace.",
        "experience|noun|A2|PROFESSIONAL|knowledge from doing something; an event that affects you|She has five years of experience in sales.|Uncountable = skill (experience in); countable = event (an amazing experience).|practice, expertise|inexperience|work experience; gain experience; a great experience|experienced, experience (verb)|Interviews and stories.",
        "explain|verb|A2|EVERYDAY|to make something clear|Can you explain the problem to me?|explain something to someone (not 'explain me').|clarify, describe|confuse|explain clearly; explain why; explain to someone|explanation|Teaching and helping.",
        "suggest|verb|A2|PROFESSIONAL|to give an idea for someone to consider|I suggest that we meet on Monday.|suggest + -ing, or suggest that + clause.|propose, recommend|—|suggest an idea; strongly suggest; suggest that|suggestion|Meetings and planning.",
        "patient|adjective|A2|SOCIAL_PROXY|able to wait calmly|Teachers need to be patient.|Noun 'patient' = person receiving medical care.|calm, tolerant|impatient|be patient with someone; very patient|patience, patiently|Describe personality.",
        "solution|noun|A2|PROFESSIONAL|a way to solve a problem|We found a simple solution.|solution to a problem.|answer, fix|problem|find a solution; a simple solution; solution to|solve|Problem solving.",
        "advantage|noun|A2|EVERYDAY|something that helps you or makes something better|One advantage of the city is public transport.|advantage of something; take advantage of.|benefit, plus|disadvantage|a big advantage; take advantage of; the main advantage|advantageous|Compare options.",
        "reliable|adjective|A2|PROFESSIONAL|can be trusted to work well or behave well|My old car is still very reliable.|For people, machines and information.|dependable, trustworthy|unreliable|reliable source; reliable friend; highly reliable|reliability, rely|Describe people and sources.",
        // ---------------- B1
        "consequence|noun|B1|ANALYTICAL|a result of an action, often a bad one|Missing the deadline had serious consequences.|as a consequence = as a result.|result, effect|cause|serious consequences; face the consequences; as a consequence|consequently|Cause-and-effect explanations.",
        "evidence|noun|B1|ACADEMIC|facts that show something is true|There is no evidence that the story is true.|Uncountable: some evidence, a piece of evidence.|proof, data|—|strong evidence; evidence suggests; provide evidence|evident, evidently|Arguments and critical thinking.",
        "opinion|noun|B1|EVERYDAY|what you think about something|In my opinion, the film was too long.|in my opinion (not 'according to me').|view, belief|fact|in my opinion; express an opinion; public opinion|opinionated|Discussions and debates.",
        "efficient|adjective|B1|PROFESSIONAL|working well without wasting time or energy|The new system is more efficient.|Efficient = no waste; effective = gets results.|productive, economical|inefficient, wasteful|efficient way; energy-efficient; highly efficient|efficiency, efficiently|Workplace improvements.",
        "achieve|verb|B1|PROFESSIONAL|to succeed in doing something after effort|She achieved her goal of running a marathon.|achieve a goal / success.|accomplish, reach|fail|achieve a goal; achieve success; achieve results|achievement|Talk about success.",
        "challenge|noun|B1|PROFESSIONAL|something difficult that tests your ability|Learning a new language is a challenge.|face a challenge; also a verb (challenge an idea).|difficulty, test|—|face a challenge; a big challenge; rise to the challenge|challenging|Interviews and stories.",
        "influence|noun/verb|B1|ANALYTICAL|the power to affect people or things|Parents have a strong influence on their children.|influence on someone; influence (verb) without 'on'.|effect, impact|—|strong influence; have an influence on; influence a decision|influential|Explaining causes.",
        "compare|verb|B1|ACADEMIC|to look at how things are similar or different|Let's compare the two offers.|compare A with/to B.|contrast, weigh|—|compare prices; compared with; compare and contrast|comparison, comparative|Comparisons.",
        "reduce|verb|B1|PROFESSIONAL|to make smaller in size or amount|We need to reduce costs.|reduce + object (reduce waste).|decrease, cut|increase|reduce costs; reduce stress; significantly reduce|reduction|Problem-solution writing.",
        "responsible|adjective|B1|PROFESSIONAL|having the job or duty of dealing with something|Who is responsible for this project?|responsible for something.|accountable, in charge|irresponsible|responsible for; feel responsible; socially responsible|responsibility|Workplace roles.",
        "benefit|noun/verb|B1|EVERYDAY|an advantage or good effect|Regular exercise has many benefits.|benefit from something.|advantage, gain|drawback|health benefits; benefit from; the main benefit|beneficial|Explanations and arguments.",
        "attitude|noun|B1|SOCIAL_PROXY|the way you think and feel about something|She has a positive attitude to work.|attitude to/towards something.|outlook, mindset|—|positive attitude; change your attitude; attitude towards|—|Describe people.",
        // ---------------- B2
        "assume|verb|B2|ANALYTICAL|to believe something is true without proof|I assumed the meeting was cancelled.|assume that...|presume, suppose|verify|wrongly assume; assume responsibility; it is assumed that|assumption|Critical thinking.",
        "significant|adjective|B2|ACADEMIC|large or important enough to be noticed|There has been a significant increase in sales.|significantly = to a large degree.|considerable, important|minor, insignificant|significant increase; statistically significant; significant role|significance, significantly|Reports and data.",
        "approach|noun/verb|B2|PROFESSIONAL|a way of dealing with something|We need a different approach to this problem.|approach to something.|method, strategy|—|a new approach; take an approach; approach to|approachable|Problem solving.",
        "debate|noun/verb|B2|DEBATE_PROXY|a discussion with different opinions|There is a lot of debate about remote work.|debate something (no 'about' as a verb, though 'debate about' is common as a noun).|discussion, argument|agreement|heated debate; public debate; open to debate|debatable|Discussions.",
        "perspective|noun|B2|ANALYTICAL|a particular way of thinking about something|From a business perspective, the plan makes sense.|from a ... perspective.|viewpoint, point of view|—|from my perspective; put into perspective; a fresh perspective|—|Comparing viewpoints.",
        "justify|verb|B2|ANALYTICAL|to give a good reason for something|Can you justify the extra cost?|justify + noun / -ing.|defend, explain|—|justify a decision; hard to justify; justify the cost|justification, justifiable|Arguments.",
        "maintain|verb|B2|PROFESSIONAL|to keep something in good condition or at the same level|It is difficult to maintain focus for hours.|Also = to keep claiming (He maintains he is innocent).|keep, preserve|neglect|maintain quality; maintain a balance; maintain focus|maintenance|Discussing habits and systems.",
        "inevitable|adjective|B2|ANALYTICAL|certain to happen and impossible to avoid|Some mistakes are inevitable when you learn.|—|unavoidable, certain|avoidable|almost inevitable; the inevitable result; seem inevitable|inevitably|Predictions and arguments.",
        "acknowledge|verb|B2|PROFESSIONAL|to accept or admit that something is true|She acknowledged that the plan had problems.|acknowledge + that / + noun.|admit, recognise|deny|acknowledge a mistake; acknowledge receipt; widely acknowledged|acknowledgement|Balanced arguments.",
        "trend|noun|B2|ACADEMIC|a general direction of change|There is a growing trend towards online shopping.|a trend towards / in.|tendency, pattern|—|growing trend; current trends; a trend towards|trendy|Data and reports.",
        "priority|noun|B2|PROFESSIONAL|something more important than other things|Customer safety is our top priority.|top priority; set priorities.|focus, first concern|—|top priority; set priorities; a high priority|prioritise|Planning and decisions.",
        "concise|adjective|B2|PROFESSIONAL|giving information clearly in few words|Keep your email concise.|—|brief, succinct|wordy, verbose|concise summary; clear and concise|concisely|Writing well.",
        // ---------------- C1
        "nuance|noun|C1|ADVANCED|a very small difference in meaning or feeling|Translations often lose the nuance of the original.|nuanced = showing subtle differences.|subtlety, shade|—|subtle nuance; capture the nuance; nuanced view|nuanced|Express subtle distinctions.",
        "ambiguous|adjective|C1|ANALYTICAL|having more than one possible meaning|The instructions were ambiguous.|—|unclear, vague|clear, explicit|ambiguous statement; deliberately ambiguous; morally ambiguous|ambiguity|Analysing texts and arguments.",
        "underlying|adjective|C1|ANALYTICAL|real but not immediately obvious|We need to address the underlying cause.|—|fundamental, root|surface|underlying cause; underlying assumption; underlying problem|underlie|Deep explanations.",
        "plausible|adjective|C1|ANALYTICAL|seeming reasonable or likely to be true|Her explanation sounds plausible.|plausible ≠ proven.|believable, credible|implausible|plausible explanation; highly plausible; seem plausible|plausibility|Evaluating claims.",
        "undermine|verb|C1|ANALYTICAL|to gradually weaken something|Constant criticism can undermine confidence.|—|weaken, erode|strengthen, support|undermine trust; undermine confidence; seriously undermine|—|Arguments and analysis.",
        "coherent|adjective|C1|ACADEMIC|logical and well organized|She presented a coherent argument.|—|logical, consistent|incoherent, muddled|coherent argument; coherent strategy; coherent whole|coherence|Evaluate organization.",
        "implication|noun|C1|ANALYTICAL|a possible effect or a suggested meaning|The study has important implications for schools.|implications for something.|consequence, significance|—|important implications; the implication is; implications for|imply|Conclusions.",
        "advocate|verb/noun|C1|DEBATE_PROXY|to publicly support an idea|Many doctors advocate a plant-based diet.|advocate + noun (no 'for' as a verb in UK).|support, champion|oppose|strongly advocate; advocate change; a leading advocate|advocacy|Debate.",
        "compelling|adjective|C1|ANALYTICAL|so strong or interesting that you must accept or notice it|She made a compelling case for change.|—|convincing, persuasive|weak, unconvincing|compelling evidence; compelling argument; compelling story|compel|Persuasion.",
        "scrutiny|noun|C1|ACADEMIC|careful and detailed examination|The policy came under close scrutiny.|come under scrutiny.|examination, inspection|—|close scrutiny; public scrutiny; under scrutiny|scrutinise|Analysis and politics.",
        "articulate|adjective/verb|C1|ADVANCED|able to express ideas clearly|He is an articulate speaker.|articulate (verb) = express clearly.|eloquent, clear|inarticulate|articulate speaker; articulate a vision; clearly articulate|articulation|Speaking about communication.",
        "mitigate|verb|C1|PROFESSIONAL|to make something less harmful or serious|The new rules aim to mitigate the risks.|mitigate risk / impact.|reduce, ease|worsen, aggravate|mitigate risk; mitigate the impact; mitigating factor|mitigation|Proposals and risk.",
        // ---------------- C2
        "tenuous|adjective|C2|ADVANCED|very weak or slight|The link between the two events is tenuous.|—|weak, flimsy|strong, solid|tenuous link; tenuous connection; tenuous grasp|tenuously|Critiquing arguments.",
        "ubiquitous|adjective|C2|ADVANCED|found everywhere|Smartphones have become ubiquitous.|—|omnipresent, everywhere|rare|ubiquitous technology; become ubiquitous|ubiquity|Discuss technology and trends.",
        "paradox|noun|C2|ANALYTICAL|a situation or statement that seems impossible because it contains two opposite facts|It's a paradox that more choice can make us less happy.|—|contradiction, puzzle|—|apparent paradox; the paradox of choice; it is a paradox that|paradoxical, paradoxically|Philosophy and analysis.",
        "pragmatic|adjective|C2|PROFESSIONAL|dealing with problems in a practical way|We need a pragmatic solution, not a perfect one.|—|practical, realistic|idealistic|pragmatic approach; pragmatic solution; deeply pragmatic|pragmatism|Decisions and negotiation.",
        "contentious|adjective|C2|DEBATE_PROXY|likely to cause disagreement|Immigration remains a contentious issue.|—|controversial, disputed|uncontroversial|contentious issue; highly contentious; contentious debate|contention|Debates.",
        "corroborate|verb|C2|ACADEMIC|to provide evidence that supports a claim|Two independent studies corroborate the findings.|—|confirm, support|contradict|corroborate a claim; corroborating evidence|corroboration|Evaluate evidence.",
        "conjecture|noun|C2|ACADEMIC|an opinion formed without complete information|Much of the report is pure conjecture.|—|speculation, guess|fact, certainty|pure conjecture; mere conjecture; open to conjecture|conjectural|Discuss uncertainty.",
        "nuanced|adjective|C2|ADVANCED|showing subtle differences|She gave a nuanced answer to a difficult question.|—|subtle, sophisticated|simplistic|nuanced view; nuanced understanding; nuanced argument|nuance|Express subtle distinctions.",
        "salient|adjective|C2|ACADEMIC|most noticeable or important|Let me summarise the salient points.|—|key, main, prominent|minor|salient points; salient features|salience|Summaries and presentations.",
        "equivocal|adjective|C2|ANALYTICAL|deliberately unclear or open to more than one interpretation|The results were equivocal.|unequivocal = completely clear.|ambiguous, inconclusive|unequivocal, clear|equivocal answer; equivocal evidence|equivocate|Discuss uncertainty precisely.",
    )

    private fun domain(s: String) = when (s) {
        "EVERYDAY", "SOCIAL_PROXY" -> VocabDomain.EVERYDAY
        "PROFESSIONAL" -> VocabDomain.PROFESSIONAL
        "ACADEMIC" -> VocabDomain.ACADEMIC
        "ANALYTICAL", "DEBATE_PROXY" -> VocabDomain.ANALYTICAL
        else -> VocabDomain.ADVANCED
    }

    private fun list(s: String): List<String> = if (s.isBlank() || s == "—") emptyList() else s.split(",").map { it.trim() }.filter { it.isNotEmpty() && it != "—" }

    private val baseWords: List<VocabWord> = raw.map { line ->
        val f = line.split("|")
        require(f.size == 12) { "Vocabulary entry has ${f.size} fields: ${f[0]}" }
        VocabWord(
            word = f[0], partOfSpeech = f[1], level = CefrLevel.valueOf(f[2]), meaning = f[4], example = f[5],
            usage = f[6], synonyms = list(f[7]), antonyms = list(f[8]),
            collocations = f[9].split(";").map { it.trim() }.filter { it.isNotEmpty() },
            related = list(f[10]), application = f[11], domain = domain(f[3]),
        )
    }

    /** Every word: the original mixed sets plus the A1 topic sets. */
    val words: List<VocabWord> = baseWords + com.rithik.englishmastery.core.content.a1.A1Vocabulary.words + com.rithik.englishmastery.core.content.a2.A2Vocabulary.words + com.rithik.englishmastery.core.content.b1.B1Vocabulary.words + com.rithik.englishmastery.core.content.b2.B2Vocabulary.words

    /**
     * Lessons with context-based exercises generated from the entries. Mixed sets keep their original
     * ids (vo-a1-1 …) so saved progress stays valid; topic sets get ids like vo-a1-family-1.
     */
    val lessons: List<Lesson> = CefrLevel.entries.flatMap { level ->
        val levelWords = words.filter { it.level == level }
        val mixed = baseWords.filter { it.level == level }
        val mixedLessons = mixed.chunked(6).mapIndexed { i, chunk ->
            buildLesson("vo-${level.name.lowercase()}-${i + 1}", "${level.code} words ${i + 1}: " + chunk.joinToString(", ") { it.word },
                level, i + 1, chunk, mixed, mixed)
        }
        var order = mixedLessons.size
        val topicLessons = levelWords.filter { it.topic.isNotEmpty() }.groupBy { it.topic }.flatMap { (topic, list) ->
            val slug = topic.lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-')
            val parts = list.chunked(10)
            parts.mapIndexed { i, chunk ->
                order++
                val title = "${level.code} · $topic" + if (parts.size > 1) " (${i + 1})" else ""
                buildLesson("vo-${level.name.lowercase()}-$slug-${i + 1}", title, level, order, chunk, list, levelWords)
            }
        }
        mixedLessons + topicLessons
    }

    private fun buildLesson(
        id: String, title: String, level: CefrLevel, order: Int, chunk: List<VocabWord>,
        meaningPool: List<VocabWord>, levelWords: List<VocabWord>,
    ): Lesson {
        val sections = chunk.map { w ->
            LessonSection(
                "${w.word} (${w.partOfSpeech})",
                buildString {
                    appendLine("Meaning: ${w.meaning}")
                    appendLine("Usage: ${w.usage}")
                    if (w.synonyms.isNotEmpty()) appendLine("Synonyms: ${w.synonyms.joinToString(", ")}")
                    if (w.antonyms.isNotEmpty()) appendLine("Opposites: ${w.antonyms.joinToString(", ")}")
                    appendLine("Collocations: ${w.collocations.joinToString(" · ")}")
                    if (w.related.isNotEmpty()) appendLine("Related words: ${w.related.joinToString(", ")}")
                    append("Use it: ${w.application}")
                },
                listOf(com.rithik.englishmastery.core.model.Example(w.example)),
            )
        }
        val exercises = ArrayList<Exercise>()
        var n = 0
        fun nextId() = "$id-${++n}"
        for ((k, w) in chunk.withIndex()) {
            // 1) Match the meaning
            val pool = if (meaningPool.size >= 3) meaningPool else levelWords
            val distractors = pool.filter { it.word != w.word && it.meaning != w.meaning }.distinctBy { it.meaning }.let { TextTools.stableShuffle(it, w.word) }.take(2).map { it.meaning }
            val options = TextTools.stableShuffle(listOf(w.meaning) + distractors, w.word + "m")
            exercises += Exercise(nextId(), ExerciseType.MULTIPLE_CHOICE, Skill.VOCABULARY, level, "Match the word with its meaning.",
                "'${w.word}' means...", options = options, answers = listOf(w.meaning), category = MistakeCategory.VOCABULARY,
                explanation = "'${w.word}': ${w.meaning}. Example: ${w.example}", strict = true)
            // 2) Fill the blank in context
            val blanked = blankWord(w.example, w.word)
            if (blanked != null) {
                exercises += Exercise(nextId(), ExerciseType.FILL_BLANK, Skill.VOCABULARY, level, "Complete the sentence with the right word.",
                    blanked.first, answers = listOf(blanked.second), category = MistakeCategory.VOCABULARY,
                    hint = "Meaning: ${w.meaning}", explanation = "Full sentence: ${w.example}", strict = true)
            }
            // 3) Identify appropriate usage: the word placed in other sentences where its part of speech cannot fit
            // (Skipped for the large A1 topic sets: many everyday words are both nouns and verbs, so a swapped
            // word can accidentally make a correct sentence. Those words get meaning, gap-fill and writing practice.)
            if (k % 2 == 0 && w.topic.isEmpty()) {
                val myPos = posSet(w.partOfSpeech)
                val wrongs = levelWords.filter { o -> o.word != w.word && posSet(o.partOfSpeech).none { it in myPos } }
                    .let { TextTools.stableShuffle(it, w.word + "u") }
                    .mapNotNull { o -> blankWord(o.example, o.word)?.first?.replace("___", w.word) }
                    .take(2)
                if (wrongs.size == 2) {
                    val opts = TextTools.stableShuffle(listOf(w.example) + wrongs, w.word + "o")
                    exercises += Exercise(nextId(), ExerciseType.MULTIPLE_CHOICE, Skill.VOCABULARY, level, "Identify the appropriate usage.",
                        "In which sentence is '${w.word}' used correctly?", options = opts, answers = listOf(w.example),
                        category = MistakeCategory.VOCABULARY,
                        explanation = "'${w.word}' is a ${w.partOfSpeech}. Common collocations: ${w.collocations.joinToString(", ")}.", strict = true)
                }
            }
            // 4) Construct an original sentence
            exercises += Exercise(nextId(), ExerciseType.FREE_SENTENCE, Skill.VOCABULARY, level, "Construct an original sentence.",
                "Write your own sentence using '${w.word}'.", reference = w.example,
                requirements = listOf(Requirement.ContainsAny(forms(w.word), "Uses '${w.word}' (any form)"), Requirement.MinWords(6),
                    Requirement.DiffersFrom(w.example)),
                category = MistakeCategory.VOCABULARY, hint = "Try a collocation: ${w.collocations.take(2).joinToString(" / ")}")
        }
        // 5) Rewrite using new vocabulary (one per lesson)
        chunk.firstOrNull { it.synonyms.isNotEmpty() }?.let { w ->
            val plain = w.example
            exercises += Exercise(nextId(), ExerciseType.REWRITE, Skill.VOCABULARY, level, "Rewrite the sentence using new vocabulary.",
                "Rewrite with a synonym of '${w.word}' (${w.synonyms.joinToString(", ")}): $plain", reference = synonymSentence(plain, w),
                requirements = listOf(Requirement.ContainsAny(w.synonyms.flatMap { forms(it) }, "Uses a synonym")),
                category = MistakeCategory.VOCABULARY)
        }
        return Lesson(id, Module.VOCABULARY, level, order, title, "Words in context: meaning, usage, collocations and your own sentences.",
            sections, exercises, emptyList(), 10)
    }

    private fun posSet(pos: String): Set<String> = pos.split("/").map { it.trim().lowercase() }.toSet()

    /** Common inflected forms, so 'decided' counts as using 'decide'. */
    fun forms(word: String): List<String> {
        val w = word.lowercase()
        // Phrases ("look for", "make a mistake"): inflect the first word and keep the rest.
        if (w.contains(' ')) {
            val first = w.substringBefore(' '); val rest = w.substringAfter(' ')
            return (forms(first).map { "$it $rest" } + w).distinct()
        }
        val out = mutableSetOf(w, w + "s", w + "es", w + "ed", w + "d", w + "ing", w + "ly")
        if (w.endsWith("e")) { out += w.dropLast(1) + "ing"; out += w.dropLast(1) + "ion" }
        if (w.endsWith("y")) { out += w.dropLast(1) + "ies"; out += w.dropLast(1) + "ied"; out += w.dropLast(1) + "ily" }
        if (w.endsWith("le")) out += w.dropLast(1) + "y"
        return out.toList()
    }

    private fun blankWord(example: String, word: String): Pair<String, String>? {
        val m = Regex("\\b(" + Regex.escape(word) + "\\w*)\\b", RegexOption.IGNORE_CASE).find(example) ?: return null
        return example.replaceRange(m.range, "___") to m.value
    }

    private fun synonymSentence(sentence: String, w: VocabWord): String {
        val syn = w.synonyms.first()
        val hit = Regex("\\b" + Regex.escape(w.word) + "\\b", RegexOption.IGNORE_CASE).find(sentence) ?: return sentence
        // Keep a capital letter when the word started the sentence (or a quoted reply).
        val before = sentence.substring(0, hit.range.first).trimEnd()
        val starts = before.isEmpty() || before.last() in ".!?'\"" || before.endsWith("—")
        val sub = if (starts && hit.value.first().isUpperCase()) syn.replaceFirstChar { it.uppercase() } else syn
        val replaced = sentence.replaceRange(hit.range, sub)
        // Fix the article in front of the new word: "an essay" -> "a composition".
        val low = syn.lowercase()
        val vowelSound = (low.first() in "aeiou" && listOf("uni", "use", "usu", "eu", "one", "once").none { low.startsWith(it) }) ||
            listOf("hour", "honest", "honour", "heir").any { low.startsWith(it) }
        val article = if (vowelSound) "an" else "a"
        val m = Regex("\\b([Aa]n?) (" + Regex.escape(syn) + ")\\b").find(replaced) ?: return replaced
        val a = if (m.groupValues[1].first().isUpperCase()) article.replaceFirstChar { it.uppercase() } else article
        return replaced.replaceRange(m.range, "$a ${m.groupValues[2]}")
    }
}
