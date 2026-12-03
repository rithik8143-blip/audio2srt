package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.TopicCategory

/** Module A — Sentence Construction: ten progression steps from basic sentences to natural expression. */
internal object SentenceLessons {
    private val M = Module.SENTENCE_CONSTRUCTION

    val all: List<Lesson> = listOf(
        // 1. Basic sentence construction
        lesson("sc-a1-basic", M, A1, 1, "Basic sentence construction", "Subject + verb + object, in the right order",
            listOf("sentence-basics", "word-order")) {
            section("What makes a sentence", """
                A sentence needs two things: someone or something (the subject) and an action or state (the verb).
                Most English sentences then add an object or a place: Subject → Verb → Object → Place → Time.
            """, "I go to the gym.", "She drinks coffee in the morning.", "✗ I go gym. | The place needs 'to' and 'the'.", "✗ Coffee she drinks. | The subject comes first.")
            section("The progression you will learn", """
                In this module you will move from a correct basic sentence to a rich, natural one. Look at how one idea grows:
            """, "✗ I go gym. | Incorrect: missing 'to the'.", "I go to the gym. | Correct.",
                "I go to the gym five days a week to improve my strength. | Expanded.",
                "Although my schedule is demanding, I make time to visit the gym five days a week because maintaining my physical fitness is important to me. | Advanced.")
            section("Capital letters and full stops", "Start every sentence with a capital letter and end it with a full stop, question mark or exclamation mark.",
                "My name is Ravi.", "Where do you live?")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order")) {
                arrange("I go to the gym.")
                arrange("She drinks tea every morning.")
                arrange("My brother works in a bank.")
                fix("I go gym.", "I go to the gym.", why = "go TO a place; use 'the' with gym.",
                    known = listOf("I go to gym." to "A specific, regular place takes 'the': the gym."), cat = MistakeCategory.PREPOSITIONS, rules = listOf("prep-place"))
                fix("Very tired I am.", "I am very tired.", "I'm very tired.", why = "Subject first, then the verb.", cat = MistakeCategory.WORD_ORDER, rules = listOf("word-order"))
                fix("my sister lives in delhi.", "My sister lives in Delhi.", why = "Capital letters: the first word and names of places.", cat = MistakeCategory.PUNCTUATION, rules = listOf("capitalization"))
                free("Write a sentence about where you live.", "I live in a small flat near the city centre.", minW(5))
                free("Write a sentence about something you eat or drink every day.", "I eat rice and vegetables for lunch every day.", minW(5))
            }
        },
        // 2. Subject and predicate
        lesson("sc-a1-subject", M, A1, 2, "Subject and predicate", "Find the two halves of every sentence", listOf("subject-predicate")) {
            section("Two parts", """
                Subject: who or what the sentence is about. Predicate: the verb and everything after it.
                The subject can be one word (She) or a group of words (My older sister).
            """, "[My older sister] [works in a hospital].", "[The meeting] [starts at nine].", "[Learning English] [takes time].")
            section("Don't repeat the subject", "Once you have a subject, don't add a pronoun for the same thing.",
                "✗ My friend he lives in Goa. | Two subjects for one person.", "My friend lives in Goa.")
            section("Subjects come first", "In statements, the subject comes before the verb.",
                "✗ Is very important the meeting. | Subject after the verb.", "The meeting is very important.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("subject-predicate")) {
                mcq("What is the subject? 'The new manager speaks four languages.'", listOf("The new manager", "speaks", "four languages"), 0,
                    "The subject is the whole noun group before the verb.")
                mcq("What is the predicate? 'My neighbours have a big dog.'", listOf("have a big dog", "My neighbours", "a big dog"), 0,
                    "The predicate starts with the verb.")
                fix("My teacher she is very kind.", "My teacher is very kind.", why = "Don't repeat the subject with 'she'.")
                fix("Is expensive this phone.", "This phone is expensive.", why = "Subject first: This phone is...")
                arrange("Learning a language takes time.")
                free("Write a sentence whose subject is at least three words long (e.g. 'My best friend...').", "My best friend from school now lives in Canada.", minW(6))
            }
        },
        // 3. Subject-verb agreement
        lesson("sc-a1-agreement", M, A1, 3, "Subject-verb agreement", "Match the verb to the subject", listOf("sva")) {
            section("Singular and plural verbs", "He/she/it and singular nouns take -s in the present simple, and is/has/does. Plural subjects take no -s, and are/have/do.",
                "My father works on Saturdays.", "My parents work on Saturdays.", "✗ He go to college. | He goes.", "✗ People is friendly. | People are.")
            section("Find the real subject", "The verb agrees with the main noun, not the nearest one.",
                "The box of books is heavy. | The subject is 'the box'.", "Everyone is here. | 'Everyone' is singular.")
            exercises(MistakeCategory.SUBJECT_VERB_AGREEMENT, listOf("sva")) {
                fill("She ___ (go) to college by bus.", "goes", why = "She + goes.", known = listOf("go" to "With 'she', add -es: goes."))
                fill("My parents ___ (live) in Nagpur.", "live", why = "Plural subject → no -s.", known = listOf("lives" to "'My parents' is plural: live."))
                fill("Everyone ___ (be) welcome.", "is", why = "'Everyone' is singular.")
                fix("He have two sisters.", "He has two sisters.", why = "He + has.")
                fix("The list of names are on the desk.", "The list of names is on the desk.", why = "The subject is 'the list' (singular).")
                fix("People is very friendly here.", "People are very friendly here.", why = "'People' is plural.")
                free("Write a sentence about what a family member does every week.", "My mother visits the temple every Friday.", minW(6))
            }
        },
        // 4. Object and complement
        lesson("sc-a2-object", M, A2, 1, "Objects and complements", "What receives the action, and what describes it", listOf("object-complement")) {
            section("Objects", "Many verbs need an object: the thing or person that receives the action.",
                "She read the report.", "I enjoyed the film.", "✗ I enjoyed. | 'Enjoy' needs an object: I enjoyed it.")
            section("Two objects", "Give, send, show, tell, buy can take two objects: a person and a thing.",
                "She sent me an email.", "She sent an email to me.")
            section("Complements", "After linking verbs (be, seem, look, feel, become), use an adjective or noun that describes the subject.",
                "The film seemed boring.", "She became a lawyer.", "✗ She looks happily. | After 'look', use an adjective: happy.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("object-complement")) {
                fix("I really liked.", "I really liked it.", why = "'Like' needs an object.")
                fix("You look beautifully today.", "You look beautiful today.", why = "After 'look', use an adjective.")
                transform("Rewrite with two objects (person first).", "He gave the keys to me.", "He gave me the keys.", why = "give + person + thing.")
                arrange("She showed us her new flat.")
                mcq("Which is correct?", listOf("The soup tastes good.", "The soup tastes well.", "The soup tastes goodly."), 0, "Linking verb 'taste' + adjective.")
                free("Write a sentence with 'send', 'give' or 'show' and two objects.", "My colleague showed me the new design yesterday.", minW(6),
                    anyOf("Uses give/send/show/tell/buy", "gave", "give", "sent", "send", "showed", "show", "told", "tell", "bought", "buy"))
            }
        },
        // 5. Sentence expansion
        lesson("sc-a2-expansion", M, A2, 2, "Sentence expansion", "Add when, where, how often and why", listOf("sentence-expansion")) {
            section("Grow a sentence", "Start with a correct basic sentence, then add one detail at a time: place, time, frequency, purpose, reason.",
                "I read.", "I read books.", "I read history books on the train.", "I read history books on the train every morning to relax before work.")
            section("Purpose and reason", "Use 'to + verb' for purpose and 'because' for reason.",
                "I go to the gym to improve my strength.", "I go to the gym because I want to feel stronger.")
            section("Natural order", "Details usually come in this order: object → manner → place → time → purpose.",
                "She speaks English fluently at work every day to help customers.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-expansion")) {
                expand("I go to the gym.", "I go to the gym five days a week to improve my strength.", minW(9),
                    anyOf("Adds frequency or time", "every", "days a week", "morning", "evening", "often", "usually", "times"),
                    anyOf("Adds a purpose or reason", "to", "because", "so that"))
                expand("She cooks.", "She cooks dinner for her family every evening because she enjoys it.", minW(8),
                    anyOf("Adds what or for whom", "dinner", "lunch", "breakfast", "for", "food"))
                expand("We met.", "We met at a coffee shop near the office last Friday to discuss the project.", minW(9),
                    anyOf("Adds a place", "at", "in", "near"), anyOf("Adds a time", "yesterday", "last", "on", "ago", "morning", "evening"))
                arrange("I study English every evening to improve my career.")
                fix("I to improve my health walk every day.", "I walk every day to improve my health.", why = "Purpose goes at the end.", cat = MistakeCategory.WORD_ORDER, rules = listOf("word-order"))
                describe("You are at a busy railway station in the morning. Describe what you see in two sentences.",
                    "The station is crowded with office workers rushing to catch their trains. A man is selling hot tea near the entrance while announcements echo overhead.",
                    sentences(2), minW(15))
            }
        },
        // 6. Sentence transformation
        lesson("sc-b1-transform", M, B1, 1, "Sentence transformation", "Statements, questions, negatives, passive — same idea, new form",
            listOf("questions-do", "passive-voice", "reported-speech")) {
            section("Why transform", "Transforming a sentence shows you control its structure. The meaning stays; the focus or function changes.",
                "Statement: She finished the report.", "Question: Did she finish the report?", "Negative: She didn't finish the report.", "Passive: The report was finished.")
            section("Keep the tense", "When you transform, keep the time the same unless you are told to change it.",
                "✗ He went → Does he go? | The tense changed.", "He went → Did he go?")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("questions-do")) {
                transform("Make a question.", "She finished the report yesterday.", "Did she finish the report yesterday?", why = "Past → Did + subject + base verb.",
                    known = listOf("Did she finished the report yesterday?" to "After 'did', use the base form: finish."))
                transform("Make it negative.", "They have arrived.", "They haven't arrived.", "They have not arrived.", why = "Put 'not' after 'have'.")
                transform("Make it passive.", "The chef prepares the food fresh every day.", "The food is prepared fresh every day.", "The food is prepared fresh every day by the chef.", why = "is + past participle.", rules = listOf("passive-voice"), cat = MistakeCategory.PASSIVE_VOICE)
                transform("Ask about the underlined part: 'She lives in PUNE.'", "She lives in Pune.", "Where does she live?", why = "Where + does + she + live?")
                transform("Change to the past.", "I am busy and I can't talk.", "I was busy and I couldn't talk.", "I was busy and couldn't talk.", why = "am → was, can't → couldn't.", cat = MistakeCategory.TENSES)
                rewrite("Express the same idea starting with 'It is...'.", "Learning a language takes patience.", "It takes patience to learn a language.",
                    anyOf("Starts with 'It'", "it takes", "it is", "it requires"))
            }
        },
        // 7. Compound sentences
        lesson("sc-b1-compound", M, B1, 2, "Compound sentences", "Joining equal ideas with and, but, so, or, yet", listOf("compound-sentences", "conjunctions")) {
            section("Two equal ideas", "A compound sentence joins two complete sentences with a comma + and/but/or/so/yet.",
                "I wanted to go out, but it was raining.", "She studied hard, so she passed.")
            section("Avoid comma splices", "Two full sentences cannot be joined by a comma alone.",
                "✗ It was late, I went home. | Comma splice.", "It was late, so I went home.", "It was late; I went home.")
            section("Avoid 'and' chains", "Long chains of 'and' are hard to follow. Use sequence words or split the sentence.",
                "✗ I woke up and I ate and I left and I took the bus. | Too many 'and's.", "I woke up, had breakfast and took the bus to work.")
            exercises(MistakeCategory.CLAUSES, listOf("compound-sentences")) {
                combine("The test was difficult. I passed it.", "The test was difficult, but I passed it.", "The test was difficult, yet I passed it.", "Although the test was difficult, I passed it.",
                    why = "Contrast → but / yet.")
                combine("I missed the bus. I was late for work.", "I missed the bus, so I was late for work.", "I was late for work because I missed the bus.", "Because I missed the bus, I was late for work.",
                    why = "Result → so.")
                combine("You can call me. You can send an email.", "You can call me or send an email.", "You can call me, or you can send an email.", "You can call me or you can send an email.",
                    why = "Choice → or.")
                fix("It was raining, we stayed inside.", "It was raining, so we stayed inside.", "It was raining; we stayed inside.", "Because it was raining, we stayed inside.", "We stayed inside because it was raining.",
                    why = "Comma splice: add 'so' or use a semicolon.")
                rewrite("Rewrite this 'and' chain as one clear sentence.", "I got up and I had a shower and I made breakfast and I went to work.",
                    "I got up, had a shower and made breakfast before going to work.", maxW(18))
                free("Write a compound sentence about your weekend using 'but' or 'so'.", "I planned to go hiking on Saturday, but it rained all day, so I stayed home and read.",
                    anyOf("Uses but/so/yet", "but", "so", "yet"), minW(10))
            }
        },
        // 8. Complex sentences
        lesson("sc-b2-complex", M, B2, 1, "Complex sentences", "Main clause + dependent clause: because, although, when, if", listOf("complex-sentences")) {
            section("Main and dependent clauses", "A dependent clause (because..., although..., when...) adds reason, contrast, time or condition. It cannot stand alone.",
                "Although my schedule is demanding, I make time to exercise.", "✗ Although it was expensive. | A fragment — it needs a main clause.")
            section("Commas", "If the dependent clause comes first, put a comma after it. If it comes second, usually no comma.",
                "When I arrive, I'll call you.", "I'll call you when I arrive.")
            section("One connector per link", "Don't combine 'although' with 'but', or 'because' with 'so'.",
                "✗ Because I was tired, so I slept. | Use one.", "Because I was tired, I slept.")
            exercises(MistakeCategory.CLAUSES, listOf("complex-sentences")) {
                combine("It was expensive. We bought it.", "Although it was expensive, we bought it.", "We bought it although it was expensive.", "Even though it was expensive, we bought it.",
                    why = "Contrast with although.")
                combine("I'll call you. I arrive.", "I'll call you when I arrive.", "When I arrive, I'll call you.", "I will call you when I arrive.", why = "Time clause with 'when'.")
                combine("She took notes. She didn't want to forget anything.", "She took notes so that she wouldn't forget anything.", "She took notes because she didn't want to forget anything.", "She took notes so she wouldn't forget anything.",
                    why = "Purpose → so that; reason → because.")
                fix("Because I was tired so I went to bed.", "Because I was tired, I went to bed.", "I was tired, so I went to bed.", "I went to bed because I was tired.", why = "Use one connector.")
                fix("Although the plan was good. It failed.", "Although the plan was good, it failed.", "The plan was good, but it failed.", why = "Join the fragment to its main clause.")
                expand("I make time to exercise.", "Although my schedule is demanding, I make time to exercise because staying healthy helps me focus at work.",
                    anyOf("Adds a contrast clause", "although", "even though", "though", "despite", "while"), anyOf("Adds a reason", "because", "since", "as"), minW(15),
                    instruction = "Expand into a complex sentence with a contrast and a reason.")
            }
        },
        lesson("sc-b2-precision", M, B2, 2, "Combining ideas precisely", "Relative clauses and reduced clauses for richer sentences", listOf("relative-clauses", "complex-sentences")) {
            section("Add information without a new sentence", "Relative clauses (who, which, where, whose) let you describe a noun inside one sentence.",
                "My colleague, who has lived in Japan, helped me plan the trip.", "The app that I use for notes syncs offline.")
            section("Reduce when possible", "When the relative clause has 'be', you can often drop 'who is/which was'.",
                "The man who is sitting by the window → The man sitting by the window", "A house that was built in 1920 → A house built in 1920")
            exercises(MistakeCategory.CLAUSES, listOf("relative-clauses")) {
                combine("My colleague has lived in Japan. She helped me plan the trip.", "My colleague, who has lived in Japan, helped me plan the trip.", "My colleague who has lived in Japan helped me plan the trip.",
                    why = "Non-defining relative clause with commas.")
                combine("This is the café. We first met there.", "This is the café where we first met.", "This is the café that we first met in.", "This is the café in which we first met.", why = "Place → where.")
                transform("Reduce the relative clause.", "The man who is sitting by the window is my uncle.", "The man sitting by the window is my uncle.", why = "Drop 'who is'.")
                transform("Reduce the relative clause.", "The house, which was built in 1920, is now a museum.", "The house, built in 1920, is now a museum.", "Built in 1920, the house is now a museum.", why = "Drop 'which was'.")
                free("Describe a person you admire in one sentence with a relative clause.", "My grandmother, who started her own business at fifty, taught me that it's never too late to begin.",
                    anyOf("Uses who/which/whose/where", "who", "which", "whose", "where", "that"), minW(12))
            }
        },
        // 9. Advanced sentence construction
        lesson("sc-c1-advanced", M, C1, 1, "Advanced sentence construction", "Participle clauses, inversion and nominal style", listOf("participle-clauses", "inversion", "nominalization")) {
            section("Concise clauses", "Participle clauses compress information: Having finished the analysis, the team presented its findings.",
                "Having reviewed the evidence, we changed our recommendation.", "Faced with rising costs, the company cut its marketing budget.")
            section("Emphasis", "Fronting and inversion put weight on an idea: Only after the audit did we see the scale of the problem.",
                "Only after the audit did we understand the problem.", "Rarely does a single decision change a company so completely.")
            section("Information flow", "Start sentences with known information and end with new, important information.",
                "We tested three designs. The third design, which cost less, performed best.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("participle-clauses", "inversion")) {
                combine("The team analysed the data. Then it presented its findings.", "Having analysed the data, the team presented its findings.", "After analysing the data, the team presented its findings.",
                    why = "Earlier action → Having + participle.")
                transform("Begin with 'Only after'.", "We understood the problem only after the audit.", "Only after the audit did we understand the problem.", why = "Only after + time + did + subject + verb.")
                fix("Having finished the meeting, the coffee was served.", "Having finished the meeting, we served the coffee.", "After the meeting had finished, the coffee was served.", "Once the meeting had finished, coffee was served.",
                    why = "Dangling participle: the coffee did not finish the meeting.")
                rewrite("Rewrite as one sophisticated sentence.", "Costs were rising. The company had to act. It cut its marketing budget.",
                    "Faced with rising costs, the company cut its marketing budget.", maxW(16), minW(8))
                expand("Technology changes how we work.", "Having transformed communication, technology is now reshaping not only where we work but also how we measure productivity.",
                    minW(16), anyOf("Uses an advanced structure", "having", "not only", "only", "rarely", "which", "whereby", "faced with"),
                    instruction = "Expand into an advanced sentence.")
            }
        },
        lesson("sc-c1-emphasis", M, C1, 2, "Emphasis and focus", "Cleft sentences and fronting to guide attention", listOf("cleft-sentences")) {
            section("Choose your focus", "The end of a sentence carries the most weight. Cleft sentences move the key idea into that focus position.",
                "What surprised me was the speed of the change.", "It was the second experiment that changed our minds.")
            section("Correcting with emphasis", "Use 'It wasn't X that..., it was Y' to correct a misunderstanding politely and clearly.",
                "It wasn't the price that worried customers; it was the delivery time.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("cleft-sentences")) {
                transform("Emphasise 'the speed of the change'.", "The speed of the change surprised me.", "What surprised me was the speed of the change.", "It was the speed of the change that surprised me.",
                    why = "What-cleft or It-cleft.")
                transform("Emphasise 'consistency'.", "Consistency matters most.", "What matters most is consistency.", "It is consistency that matters most.", why = "What + clause + is + focus.")
                rewrite("Correct the misunderstanding with a cleft.", "Customers didn't worry about the price. They worried about delivery time.",
                    "It wasn't the price that worried customers; it was the delivery time.", anyOf("Uses a cleft", "it wasn't", "it was not", "what worried", "it was"))
                free("Write a sentence that emphasises the main reason you are learning English.", "What motivates me most is the chance to present my research to international audiences.",
                    anyOf("Uses a focusing structure", "what", "it is", "it's", "the reason", "the thing"), minW(10))
            }
        },
        // 10. Natural expression
        lesson("sc-c2-natural", M, C2, 1, "Natural expression", "Concise, precise and rhythmic sentences", listOf("natural-expression", "style-concise")) {
            section("Cut what adds nothing", "Remove redundancy and weak verb + noun combinations.",
                "✗ We made a decision to make a reduction in costs. | Wordy.", "We decided to reduce costs.", "✗ In my personal opinion, I think that... | Redundant.", "I think...")
            section("Vary the rhythm", "A short sentence after a long one creates emphasis.",
                "The team spent six months building a product nobody had asked for. It failed.")
            section("Don't force complexity", "Advanced English is not the longest sentence. It is the clearest sentence for the idea. Never write an unnatural sentence just to show a structure.",
                "The plan worked because we tested it early.")
            exercises(MistakeCategory.STYLE, listOf("natural-expression")) {
                rewrite("Make it concise.", "At this point in time, we are currently in the process of reviewing the applications.", "We are reviewing the applications.", maxW(8))
                rewrite("Replace the weak verb + noun.", "The manager gave approval to the proposal after she conducted an examination of it.", "The manager approved the proposal after examining it.", maxW(11))
                rewrite("Remove the redundancy.", "The final outcome was a complete success, and we returned back to the office.", "The result was a success, and we returned to the office.", maxW(13))
                paraphrase("It is of the utmost importance that we ensure our customers are satisfied.", "Satisfying our customers matters most.", "customer", "satisf")
                rewrite("Rewrite naturally for a presentation slide headline.", "There has been an increase in the number of users who are using the app on mobile devices.", "Mobile use of the app is rising.", maxW(9))
            }
        },
        lesson("sc-c2-register", M, C2, 2, "Register and tone in sentences", "The same idea, expressed for different audiences", listOf("register")) {
            section("One idea, three registers", "Advanced speakers adjust formality without losing clarity.",
                "Formal: The deadline cannot be extended.", "Neutral: We can't extend the deadline.", "Informal: Sorry, the deadline's fixed.")
            section("Subtle distinctions", "Precise words carry subtle meanings: reluctant vs unwilling, claim vs state, suggest vs imply.",
                "She was reluctant to agree. | She agreed, but without enthusiasm.", "She was unwilling to agree. | She refused.")
            exercises(MistakeCategory.STYLE, listOf("register"), topic = TopicCategory.PROFESSIONAL) {
                rewrite("Rewrite formally for a written complaint.", "Your app keeps crashing and it's really annoying.", "Your application crashes repeatedly, which is causing considerable inconvenience.",
                    anyOf("Uses formal vocabulary", "application", "repeatedly", "inconvenience", "frequently", "unfortunately", "consistently"))
                rewrite("Rewrite informally for a friend.", "I regret to inform you that I will be unable to attend.", "Sorry, I can't make it.", maxW(10))
                mcq("Which word suggests the speaker doubts the statement?", listOf("She claimed the data was accurate.", "She stated the data was accurate.", "She confirmed the data was accurate."), 0,
                    "'Claim' signals that the speaker isn't sure it's true.")
                mcq("Which sentence expresses uncertainty most precisely?", listOf("The new policy is likely to reduce costs, at least in the short term.", "The new policy will definitely reduce costs forever.", "Maybe the policy might perhaps reduce costs possibly."), 0,
                    "Precise hedging: 'likely' + a scope limit.")
                paraphrase("The proposal has many advantages, but its cost may be difficult to justify.", "Despite its clear benefits, the proposal may be too expensive to defend.", "cost", "proposal")
            }
        },
    )
}
