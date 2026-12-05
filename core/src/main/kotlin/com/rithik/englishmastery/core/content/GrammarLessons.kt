package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory

/** Module C — Grammar in Practice. Each lesson: explanation, rule, examples, mistakes, application, exercises. */
internal object GrammarLessons {
    private val R = Rules

    val all: List<Lesson> = listOf(
        // ============================== A1
        grammarLesson("gr-a1-be", A1, 1, R.presentBe, summary = "am, is, are for identity, description and feelings") {
            fill("My parents ___ teachers.", "are", why = "'My parents' = they → are.", known = listOf("is" to "'Parents' is plural, so use 'are'."))
            fill("___ you tired?", "Are", why = "Questions with 'be': put the verb first. 'You' takes 'are'.")
            mcq("Which sentence is correct?", listOf("I am 28 years old.", "I have 28 years.", "I am 28 years."), 0,
                "English uses 'be' for age: I am 28 years old (or: I'm 28).")
            fix("She are my best friend.", "She is my best friend.", "She's my best friend.", why = "'She' takes 'is'.")
            transform("Make it negative.", "It is cold today.", "It is not cold today.", "It isn't cold today.", "It's not cold today.",
                why = "Add 'not' after 'is'.")
            free("Describe yourself in one sentence using 'am'.", "I am a software engineer from Kochi.",
                anyOf("Uses 'I am' / 'I'm'", "i am", "i'm"), minW(4))
        },
        grammarLesson("gr-a1-present", A1, 2, R.presentSimple, listOf(R.sva), summary = "Habits, routines and facts — with the -s for he/she/it") {
            fill("My brother ___ (work) in a hospital.", "works", why = "He/she/it + verb-s: works.", known = listOf("work" to "With 'my brother' (he), add -s: works."))
            fill("She ___ (watch) the news every evening.", "watches", why = "Verbs ending in -ch add -es.", known = listOf("watchs" to "After -ch add -es: watches."))
            fill("___ your sister live in Mumbai?", "Does", why = "Question with he/she: Does + subject + base verb.", known = listOf("Do" to "'Your sister' = she → Does."))
            fix("He don't like spicy food.", "He doesn't like spicy food.", "He does not like spicy food.", why = "He/she/it take 'doesn't'.")
            fix("Does she speaks English?", "Does she speak English?", why = "After 'does', the verb goes back to the base form.")
            free("Write one sentence about a friend's daily routine.", "My friend Arjun starts work at eight and finishes at five.",
                minW(6), hint = "Remember the -s: he starts, she goes.")
        },
        grammarLesson("gr-a1-articles", A1, 3, R.articles, listOf(R.anVsA), summary = "a, an, the — and when to use no article") {
            fill("I go to ___ gym five days a week.", "the", why = "A regular, specific place: the gym.", known = listOf("a" to "You mean your usual gym, a specific place: the gym."))
            fill("She is ___ engineer.", "an", why = "Jobs take a/an; 'engineer' starts with a vowel sound → an.", known = listOf("a" to "'Engineer' starts with a vowel sound: an engineer."))
            fill("I waited for ___ hour.", "an", why = "The 'h' in 'hour' is silent, so it starts with a vowel sound: an hour.")
            mcq("Which is correct?", listOf("Life is short.", "The life is short.", "A life is short."), 0,
                "Talking about life in general: no article.")
            fix("I saw a cat in the garden. A cat was black.", "I saw a cat in the garden. The cat was black.",
                why = "Second mention of a specific cat: the cat.")
            fix("He is doctor.", "He is a doctor.", "He's a doctor.", why = "Jobs need 'a/an'.")
        },
        grammarLesson("gr-a1-plural", A1, 4, R.plural, summary = "Regular and irregular plurals; one of + plural") {
            fill("I have three ___ (child).", "children", why = "Irregular plural: child → children.", known = listOf("childs" to "'Child' has an irregular plural: children."))
            fill("There are two ___ (city) on the list.", "cities", why = "Consonant + y → -ies.")
            fix("One of my friend is a pilot.", "One of my friends is a pilot.", why = "One of + plural noun; the verb agrees with 'one' (is).")
            fix("I walk every days.", "I walk every day.", why = "'Every' takes a singular noun.")
            mcq("Choose the correct sentence.", listOf("Many people come here.", "Many peoples comes here.", "Many person come here."), 0,
                "'People' is already plural.")
        },
        grammarLesson("gr-a1-pronouns", A1, 5, R.pronouns, summary = "I/me, he/him, my/mine — and its vs it's") {
            fill("Can you help ___? (I)", "me", why = "After a verb, use the object pronoun 'me'.")
            fill("This is Sara and that is ___ car.", "her", why = "Possessive adjective for 'Sara': her.")
            fix("Me and my sister went shopping.", "My sister and I went shopping.", why = "As a subject, use 'I', and mention the other person first.")
            fix("The company changed it's name.", "The company changed its name.", why = "'Its' (no apostrophe) = belonging to it.")
            mcq("Choose the correct sentence.", listOf("They invited us to their party.", "They invited we to their party.", "Them invited us to there party."), 0,
                "Subject 'they', object 'us', possessive 'their'.")
        },
        grammarLesson("gr-a1-prepositions", A1, 6, R.prepPlace, listOf(R.prepTime), summary = "in/on/at for place and time; go to a place", cat = MistakeCategory.PREPOSITIONS) {
            fill("The meeting is ___ Monday.", "on", why = "Days take 'on'.")
            fill("I was born ___ 1999.", "in", why = "Years take 'in'.")
            fill("Let's meet ___ the station.", "at", why = "A meeting point takes 'at'.", known = listOf("in" to "'In' is for inside an area. A meeting point takes 'at'."))
            fill("The film starts ___ 7 pm.", "at", why = "Clock times take 'at'.")
            fix("I go gym every morning.", "I go to the gym every morning.", why = "go TO a place; the gym.")
            fix("She went to home early.", "She went home early.", why = "'Home' takes no preposition after go.")
            mcq("Which is correct?", listOf("I study at night.", "I study in night.", "I study on the night."), 0, "We say 'at night'.")
        },
        grammarLesson("gr-a1-questions", A1, 7, R.questionsDo, listOf(R.negatives), summary = "Forming questions and negatives with do/does/did", cat = MistakeCategory.QUESTIONS_NEGATIVES) {
            transform("Make a question.", "You live near here.", "Do you live near here?", why = "Do + subject + base verb?")
            transform("Make a question with 'Where'.", "She works in a bank.", "Where does she work?", why = "Where + does + she + base verb?",
                known = listOf("Where she works?" to "A helping verb is needed: Where does she work?"))
            transform("Make it negative.", "I like horror films.", "I don't like horror films.", "I do not like horror films.", why = "don't + base verb.")
            fix("Where you are going?", "Where are you going?", why = "Put the helping verb before the subject.")
            fix("I don't know nothing about it.", "I don't know anything about it.", "I know nothing about it.", why = "Use only one negative.")
        },
        grammarLesson("gr-a1-there", A1, 8, R.thereIs, listOf(R.conjunctions), summary = "there is/are, and joining ideas with and, but, so, because") {
            fill("There ___ two banks on my street.", "are", why = "Plural noun → there are.")
            fill("There ___ a lot of traffic this morning.", "is", "was", why = "'Traffic' is uncountable → there is/was.")
            fix("Their is a problem with my phone.", "There is a problem with my phone.", "There's a problem with my phone.", why = "'There is' says something exists.")
            combine("I was hungry. I made a sandwich.", "I was hungry, so I made a sandwich.", "I made a sandwich because I was hungry.", "Because I was hungry, I made a sandwich.",
                why = "Use 'so' for the result or 'because' for the reason.")
            combine("I like coffee. My sister prefers tea.", "I like coffee, but my sister prefers tea.", "I like coffee but my sister prefers tea.", "I like coffee, while my sister prefers tea.", "I like coffee, whereas my sister prefers tea.",
                why = "'But' shows contrast.")
        },

        // ============================== A2
        grammarLesson("gr-a2-past", A2, 10, R.pastSimple, summary = "Finished actions: regular and irregular verbs") {
            fill("Yesterday I ___ (go) to the market.", "went", why = "Irregular past: go → went.", known = listOf("go" to "'Yesterday' is finished time: went.", "goed" to "'Go' is irregular: went."))
            fill("She ___ (buy) a new phone last week.", "bought", why = "Irregular: buy → bought.")
            fill("We ___ (study) for three hours.", "studied", why = "Consonant + y → -ied.")
            fix("Did you saw the match?", "Did you see the match?", why = "After 'did', use the base form.")
            fix("I am went to the office yesterday.", "I went to the office yesterday.", why = "Don't use 'am' with the past simple.")
            free("Write two sentences about what you did last weekend.", "Last weekend I visited my grandparents. We cooked lunch together and talked for hours.",
                sentences(2), minW(10))
        },
        grammarLesson("gr-a2-continuous", A2, 30, R.presentContinuous, listOf(R.stative), summary = "Actions in progress — and verbs that don't take -ing", cat = MistakeCategory.TENSES) {
            fill("Please be quiet — the baby ___ (sleep).", "is sleeping", why = "Happening now → is + -ing.", known = listOf("sleeps" to "It's happening right now: is sleeping."))
            fill("I ___ (not / work) this week; I'm on holiday.", "am not working", "'m not working", "m not working", why = "Temporary situation → am not working.")
            mcq("Which is correct?", listOf("I know the answer.", "I am knowing the answer.", "I knowing the answer."), 0,
                "'Know' is a state verb, so it stays simple.")
            fix("She is have lunch now.", "She is having lunch now.", "She's having lunch now.", why = "be + -ing form.")
            fix("He is having a new car.", "He has a new car.", "He's got a new car.", why = "Possession is a state.")
        },
        grammarLesson("gr-a2-future", A2, 40, R.future, summary = "will, going to and present continuous for future") {
            mcq("The phone is ringing. — '___ get it!'", listOf("I'll", "I'm going to", "I get"), 0, "A decision made at the moment of speaking → will.")
            mcq("'Why are you buying paint?' — 'I ___ paint my room.'", listOf("'m going to", "will", "paint"), 0, "A plan made before → going to.")
            fill("If it ___ (rain), we will stay at home.", "rains", why = "After 'if', use the present simple, not 'will'.", known = listOf("will rain" to "No 'will' in the if-clause."))
            fix("I will to call you tomorrow.", "I will call you tomorrow.", "I'll call you tomorrow.", why = "No 'to' after will.")
            free("Write one sentence about a plan you have for next month.", "I'm going to start a cooking class next month.",
                anyOf("Uses a future form", "going to", "will", "'ll", "i'm", "we're", "planning"), minW(6))
        },
        grammarLesson("gr-a2-compare", A2, 60, R.comparatives, summary = "Comparing two things and the most in a group") {
            fill("This laptop is ___ (cheap) than that one.", "cheaper", why = "Short adjective → -er.")
            fill("It's the ___ (interesting) book I've read.", "most interesting", why = "Long adjective → the most.")
            fill("My English is ___ (good) now than last year.", "better", why = "Irregular: good → better.", known = listOf("gooder" to "'Good' is irregular: better.", "more good" to "'Good' is irregular: better."))
            fix("Trains are more faster than buses.", "Trains are faster than buses.", why = "'Faster' is already comparative.")
            free("Compare two cities, phones or foods in one sentence.", "Chennai is hotter than Bengaluru, but it is closer to the sea.",
                anyOf("Uses a comparative", "than", "more", "less", "er than", "the most"), minW(7))
        },
        grammarLesson("gr-a2-countable", A2, 70, R.uncountable, summary = "information, advice, much and many") {
            fill("How ___ people came to the meeting?", "many", why = "'People' is countable plural → many.")
            fill("We don't have ___ time.", "much", why = "'Time' (as a quantity) is uncountable → much.")
            fix("Can you give me some informations?", "Can you give me some information?", why = "'Information' has no plural.")
            fix("She gave me a good advice.", "She gave me some good advice.", "She gave me good advice.", "She gave me a good piece of advice.", why = "'Advice' is uncountable.")
            mcq("Which is correct?", listOf("We need more equipment.", "We need more equipments.", "We need an equipment."), 0, "'Equipment' is uncountable.")
        },
        grammarLesson("gr-a2-modals", A2, 80, R.modals, listOf(R.wordChoice), summary = "can, must, should, might — plus common word-choice traps") {
            fill("You look tired. You ___ go to bed early.", "should", why = "Advice → should.")
            fix("I can to speak three languages.", "I can speak three languages.", why = "No 'to' after modals.")
            fix("She cans drive.", "She can drive.", why = "Modals never take -s.")
            fix("I did a big mistake.", "I made a big mistake.", why = "We 'make' a mistake.")
            fix("Can you say me your name?", "Can you tell me your name?", why = "tell + person.")
            free("Give a friend one piece of advice using 'should'.", "You should sleep for at least seven hours before the exam.",
                anyOf("Uses 'should'", "should"), minW(6))
        },

        // ============================== B1
        grammarLesson("gr-b1-perfect", B1, 1, R.presentPerfect, listOf(R.sinceFor), summary = "Experience, change and unfinished time; since vs for") {
            fill("I ___ (live) here for five years.", "have lived", "'ve lived", "have been living", why = "Started in the past, still true → present perfect.", known = listOf("live" to "Still true now and started in the past: have lived.", "lived" to "If you still live here, use 'have lived'."))
            fill("Have you ever ___ (be) to Japan?", "been", why = "Past participle of 'be' is 'been'.")
            fill("She has worked here ___ 2019.", "since", why = "A starting point → since.")
            fix("I have seen him yesterday.", "I saw him yesterday.", why = "'Yesterday' is finished time → past simple.")
            fix("I am working here since five years.", "I have been working here for five years.", "I have worked here for five years.", "I've worked here for five years.", "I've been working here for five years.",
                why = "Present perfect + 'for' a period.")
            free("Write about something you have never done but would like to.", "I have never seen snow, but I would love to visit Kashmir in winter.",
                anyOf("Uses the present perfect", "have never", "has never", "never been", "haven't", "have not", "ve never"), minW(7))
        },
        grammarLesson("gr-b1-pastcont", B1, 2, R.pastContinuous, summary = "Background actions and interruptions in stories") {
            fill("I ___ (cook) when the lights went out.", "was cooking", why = "Long background action → was + -ing.")
            fill("While they were walking, it ___ (start) to rain.", "started", why = "The short interrupting action → past simple.")
            fix("They was watching TV when I arrived.", "They were watching TV when I arrived.", why = "'They' takes 'were'.")
            combine("I was driving home. I saw an accident.", "I was driving home when I saw an accident.", "While I was driving home, I saw an accident.", "I saw an accident while I was driving home.",
                why = "Use 'when' for the short action or 'while' for the long one.", cat = MistakeCategory.TENSES)
            free("Begin a story: describe what was happening when something surprising occurred.", "It was late and everyone was sleeping when someone knocked on the door.",
                anyOf("Uses was/were + -ing", "was", "were"), anyOf("Uses when or while", "when", "while"), minW(10))
        },
        grammarLesson("gr-b1-conditionals", B1, 3, R.firstConditional, summary = "Real and imaginary conditions") {
            fill("If you ___ (study) every day, you will improve.", "study", why = "If + present simple for a real future condition.", known = listOf("will study" to "No 'will' in the if-clause."))
            fill("If I ___ (have) more time, I would learn the piano.", "had", why = "Imaginary present → if + past simple.")
            fill("If I were you, I ___ (accept) the offer.", "would accept", "'d accept", why = "Second conditional result: would + base verb.")
            fix("If it will rain tomorrow, we will cancel the trip.", "If it rains tomorrow, we will cancel the trip.", "If it rains tomorrow, we'll cancel the trip.", why = "Present simple after 'if'.")
            fix("If I would be rich, I would travel the world.", "If I were rich, I would travel the world.", "If I was rich, I would travel the world.", why = "No 'would' in the if-clause.")
            free("What would you change about your city if you could? Use the second conditional.", "If I could change one thing, I would build more parks so that children had safe places to play.",
                anyOf("Uses 'would'", "would", "'d"), anyOf("Uses 'if'", "if"), minW(10))
        },
        grammarLesson("gr-b1-passive", B1, 4, R.passive, summary = "When the action matters more than the doer") {
            transform("Rewrite in the passive.", "Someone stole my bike.", "My bike was stolen.", "My bike has been stolen.", why = "was + past participle; the doer is unknown, so leave it out.")
            transform("Rewrite in the passive.", "They speak English in many countries.", "English is spoken in many countries.", why = "is + past participle.")
            fill("The report ___ (send) to the client yesterday.", "was sent", why = "Past passive: was + sent.", known = listOf("was send" to "Use the past participle: sent."))
            fix("The house built in 1990.", "The house was built in 1990.", why = "The passive needs 'be'.")
            fix("The letter was wrote by my manager.", "The letter was written by my manager.", why = "Past participle: written.")
            free("Describe one step of a process in the passive (e.g. how tea or a product is made).", "First, the tea leaves are picked by hand and dried in the sun.",
                anyOf("Uses a passive", "is", "are", "was", "were", "been"), minW(8))
        },
        grammarLesson("gr-b1-relative", B1, 5, R.relative, summary = "who, which, that, where, whose") {
            fill("The woman ___ called you is my manager.", "who", "that", why = "People → who (or that).")
            fill("That's the restaurant ___ we had our first date.", "where", why = "Place → where.")
            combine("I have a friend. Her father is a pilot.", "I have a friend whose father is a pilot.", why = "Possession → whose.", cat = MistakeCategory.CLAUSES)
            fix("The man which lives next door is a doctor.", "The man who lives next door is a doctor.", "The man that lives next door is a doctor.", why = "People take who/that.")
            fix("The book that I read it was excellent.", "The book that I read was excellent.", "The book I read was excellent.", why = "Don't repeat the object pronoun.")
        },
        grammarLesson("gr-b1-reported", B1, 6, R.reported, summary = "Reporting what people said") {
            transform("Report it: She said, 'I am tired.'", "I am tired.", "She said she was tired.", "She said that she was tired.", why = "am → was.")
            transform("Report it: He said, 'I will call you later.'", "I will call you later.", "He said he would call me later.", "He said that he would call me later.", why = "will → would; you → me.")
            fix("He said me that he was busy.", "He told me that he was busy.", "He told me he was busy.", "He said that he was busy.", why = "tell + person; say + that.")
            mcq("Which is correct?", listOf("She told us she could help.", "She said us she could help.", "She told she can help."), 0, "tell + person; can → could.")
        },
        grammarLesson("gr-b1-verbpatterns", B1, 7, R.gerundInfinitive, summary = "enjoy doing, decide to do, look forward to doing") {
            fill("I enjoy ___ (cook) for my family.", "cooking", why = "enjoy + -ing.", known = listOf("to cook" to "'Enjoy' is followed by -ing."))
            fill("We decided ___ (leave) early.", "to leave", why = "decide + to.")
            fill("I'm looking forward to ___ (meet) you.", "meeting", why = "'To' is a preposition here → -ing.")
            fix("I want go home.", "I want to go home.", why = "want + to.")
            fix("She suggested to take a taxi.", "She suggested taking a taxi.", "She suggested that we take a taxi.", "She suggested that we should take a taxi.", why = "suggest + -ing (or suggest that...).")
        },

        // ============================== B2
        grammarLesson("gr-b2-conditionals", B2, 1, R.conditionals23, summary = "Imagining different pasts and their results") {
            fill("If I had left earlier, I ___ (catch) the train.", "would have caught", "'d have caught", why = "Third conditional result: would have + participle.")
            fill("If she ___ (not / help) me, I wouldn't be here now.", "hadn't helped", "had not helped", why = "Past condition → had + participle (mixed conditional).")
            fix("If I would have known, I would have come.", "If I had known, I would have come.", "If I'd known, I would have come.", why = "No 'would' in the if-clause.")
            fix("If we had planned better, we would finish on time.", "If we had planned better, we would have finished on time.", why = "Past result → would have finished.")
            free("Reflect on a past decision: what would have happened if you had chosen differently?", "If I had studied medicine, I would have spent years in training, but I probably wouldn't have discovered how much I enjoy design.",
                anyOf("Uses 'had' + participle", "had", "'d"), anyOf("Uses 'would have'", "would have", "wouldn't have", "would not have"), minW(14))
        },
        grammarLesson("gr-b2-passive", B2, 2, R.passiveAdv, summary = "Modal, perfect and reporting passives") {
            fill("The issue should ___ (fix) by Friday.", "be fixed", why = "Modal passive: should be + participle.")
            fill("It is widely ___ (believe) that exercise improves mood.", "believed", why = "Reporting passive: It is believed that...")
            transform("Rewrite in the passive.", "They have cancelled the meeting.", "The meeting has been cancelled.", why = "has been + participle.")
            fix("The work must be finish today.", "The work must be finished today.", why = "Modal passive uses the past participle.")
            free("Report a common belief using 'It is said/believed/thought that...'.", "It is often said that the first impression is the most important one.",
                anyOf("Uses a reporting passive", "it is said", "it is believed", "it is thought", "it is widely", "is said to", "is believed to", "is thought to"), minW(9))
        },
        grammarLesson("gr-b2-reportedq", B2, 3, R.reportedQ, summary = "Reporting questions, requests and commands") {
            transform("Report the question: 'Where do you live?'", "Where do you live?", "She asked me where I lived.", "She asked where I lived.", "He asked me where I lived.", "He asked where I lived.",
                why = "Statement word order: where I lived.", known = listOf("She asked me where did I live." to "No 'did' — statement order: where I lived."))
            transform("Report the question: 'Are you coming?'", "Are you coming?", "He asked if I was coming.", "He asked me if I was coming.", "He asked whether I was coming.", "He asked me whether I was coming.", "She asked if I was coming.", "She asked me if I was coming.",
                why = "Yes/no question → if/whether + statement order.")
            transform("Report the command: 'Don't park here.'", "Don't park here.", "They told us not to park there.", "They told us not to park here.", "He told me not to park there.", "She told me not to park there.",
                why = "Command → told someone not to + verb.")
            fix("She asked me what is my name.", "She asked me what my name was.", "She asked what my name was.", why = "Statement order, tense shifted.")
        },
        grammarLesson("gr-b2-deduction", B2, 4, R.deduction, summary = "must, might, can't — present and past") {
            mcq("The lights are off and nobody answers. They ___ be out.", listOf("must", "can't", "should"), 0, "Strong logical conclusion → must.")
            mcq("He looks completely relaxed. He ___ be the one who caused the crash.", listOf("can't", "must", "has to"), 0, "Almost sure it's false → can't.")
            fill("She's late. She might ___ (miss) the bus.", "have missed", why = "Past speculation → might have + participle.")
            fix("He must to be at home.", "He must be at home.", why = "No 'to' after must.")
            fix("She can't have went home already.", "She can't have gone home already.", why = "Past participle: gone.")
        },
        grammarLesson("gr-b2-contrast", B2, 5, R.contrast, summary = "although, despite, whereas, however") {
            combine("It was raining. We went for a walk.", "Although it was raining, we went for a walk.", "Even though it was raining, we went for a walk.", "We went for a walk although it was raining.", "Despite the rain, we went for a walk.", "We went for a walk despite the rain.",
                why = "although + clause, or despite + noun.")
            fill("___ feeling tired, she finished the report.", "Despite", "In spite of", why = "Despite + -ing.", known = listOf("Although" to "'Although' needs a full clause (although she felt tired). Before '-ing', use 'despite'."))
            fix("Despite it was expensive, we bought it.", "Although it was expensive, we bought it.", "Despite the price, we bought it.", "Despite it being expensive, we bought it.", why = "Despite + noun/-ing; although + clause.")
            fix("Although I was tired, but I kept working.", "Although I was tired, I kept working.", "I was tired, but I kept working.", why = "Use one linker only.")
            free("Contrast two groups of people using 'whereas' or 'while'.", "Some people recharge by socialising, whereas others need time alone.",
                anyOf("Uses whereas/while", "whereas", "while"), minW(9))
        },
        grammarLesson("gr-b2-prepcoll", B2, 6, R.prepCollocations, summary = "depend on, interested in, discuss (no preposition)") {
            fill("It depends ___ the weather.", "on", why = "depend on.")
            fill("She is very interested ___ psychology.", "in", why = "interested in.")
            fill("Who is responsible ___ this project?", "for", why = "responsible for.")
            fix("We discussed about the budget.", "We discussed the budget.", why = "'Discuss' takes a direct object.")
            fix("Can you explain me the problem?", "Can you explain the problem to me?", why = "explain something to someone.")
            fix("I'm waiting you outside.", "I'm waiting for you outside.", "I am waiting for you outside.", why = "wait for someone.")
        },

        // ============================== C1
        grammarLesson("gr-c1-inversion", C1, 1, R.inversion, summary = "Emphatic and conditional inversion") {
            transform("Start with 'Never'.", "I have never seen such a clear explanation.", "Never have I seen such a clear explanation.", why = "Never + have + I + seen.")
            transform("Start with 'Not only'.", "She finished early and she also helped others.", "Not only did she finish early, but she also helped others.", "Not only did she finish early, she also helped others.",
                why = "Not only + did + subject + verb.")
            transform("Rewrite without 'if'.", "If I had known, I would have called.", "Had I known, I would have called.", why = "Conditional inversion: Had + subject + participle.")
            fix("Rarely I have felt so welcome.", "Rarely have I felt so welcome.", why = "Invert after a negative adverb at the start.")
            free("Write a formal sentence beginning with 'Under no circumstances' or 'Only then'.", "Under no circumstances should passwords be shared by email.",
                anyOf("Starts with an inversion trigger", "under no circumstances", "only then", "only when", "never", "rarely", "seldom", "not only"), minW(7))
        },
        grammarLesson("gr-c1-cleft", C1, 2, R.cleft, summary = "It was... that / What I need is...") {
            transform("Emphasise 'the price' with It was... that.", "The price surprised me.", "It was the price that surprised me.", why = "It + was + focus + that.")
            transform("Emphasise 'more time' with What...", "I need more time.", "What I need is more time.", why = "What + clause + is + focus.")
            fix("What I need it is a break.", "What I need is a break.", why = "Don't repeat the subject.")
            fix("It was Maria which found the error.", "It was Maria who found the error.", "It was Maria that found the error.", why = "People → who/that.")
            free("Correct a misunderstanding using a cleft sentence (It wasn't X that..., it was Y).", "It wasn't the design that failed; it was the testing.",
                anyOf("Uses a cleft structure", "it was", "it wasn't", "it is", "it isn't", "what i", "what we", "the reason"), minW(8))
        },
        grammarLesson("gr-c1-participle", C1, 3, R.participle, summary = "Concise clauses with -ing, -ed and having done") {
            combine("She finished the report. Then she left.", "Having finished the report, she left.", "After finishing the report, she left.", why = "Earlier action → Having + participle.")
            combine("The hotel is located near the station. It is very convenient.", "Located near the station, the hotel is very convenient.", why = "Passive meaning → -ed participle.")
            fix("Walking to work, the rain started.", "Walking to work, I got caught in the rain.", "While I was walking to work, the rain started.", "As I was walking to work, the rain started.",
                why = "Dangling participle: the rain was not walking.")
            mcq("Which sentence is correct?", listOf("Feeling unwell, she went home early.", "Feeling unwell, the meeting was cancelled.", "Felt unwell, she went home."), 0,
                "The subject (she) is the one feeling unwell.")
        },
        grammarLesson("gr-c1-hedging", C1, 4, R.hedging, summary = "Saying exactly how sure you are", cat = MistakeCategory.STYLE) {
            rewrite("Hedge this overclaim to fit limited evidence.", "This study proves that coffee causes better memory.",
                "This study suggests that coffee may be linked to better memory.", anyOf("Uses hedging language", "suggest", "may", "might", "could", "linked", "associated", "appears", "seems"))
            rewrite("Hedge this generalisation.", "Teenagers hate reading.", "Many teenagers seem to read less for pleasure than previous generations did.",
                anyOf("Qualifies the claim", "many", "some", "seem", "tend", "often", "may", "less"))
            mcq("Which is best for a cautious academic claim?", listOf("The data suggests a possible link.", "The data proves everything.", "Maybe it might possibly be linked."), 0,
                "Hedge once and precisely; don't overclaim or over-hedge.")
            free("Write a sentence about a debated topic that shows appropriate uncertainty.", "It could be argued that social media has made public debate faster but not necessarily better informed.",
                Signals.hedge, minW(10))
        },
        grammarLesson("gr-c1-nominal", C1, 5, R.nominal, summary = "Turning actions into nouns for formal writing", cat = MistakeCategory.STYLE) {
            rewrite("Rewrite formally using a noun instead of the verb 'decided'.", "The company decided to close the office, and this surprised staff.",
                "The company's decision to close the office surprised staff.", anyOf("Uses the noun 'decision'", "decision"))
            rewrite("Rewrite formally using 'the introduction of'.", "When they introduced the new policy, people were confused.",
                "The introduction of the new policy caused confusion.", anyOf("Uses 'introduction'", "introduction"))
            mcq("Which sentence is clearest?", listOf("The team analysed the data and found two errors.", "The analysis of the examination of the data resulted in the identification of two errors.", "Data analysis examination identification errors two."), 0,
                "Nominalization helps, but too many stacked nouns hurts clarity.")
        },

        // ============================== C2
        grammarLesson("gr-c2-subjunctive", C2, 1, R.subjunctive, summary = "that he be informed; if I were; as if it were") {
            fill("The committee recommended that the plan ___ (be) revised.", "be", why = "Formal subjunctive: base form 'be'.")
            fill("It is essential that every member ___ (attend).", "attend", why = "Subjunctive: no -s.", known = listOf("attends" to "After 'it is essential that', use the base form: attend."))
            fix("They insisted that he pays immediately.", "They insisted that he pay immediately.", "They insisted that he should pay immediately.", why = "Subjunctive after 'insist that'.")
            mcq("Which is the most formal?", listOf("If I were in your position, I would reconsider.", "If I was you, I'd think again.", "If I am you, I reconsider."), 0, "'Were' for all persons in formal unreal conditions.")
        },
        grammarLesson("gr-c2-ellipsis", C2, 2, R.ellipsis, summary = "Avoiding repetition naturally", cat = MistakeCategory.STYLE) {
            fix("Will it rain tomorrow? I think yes.", "Will it rain tomorrow? I think so.", why = "Substitution: I think so / I hope not.")
            rewrite("Remove the repetition.", "She can speak French and he can speak French too.", "She can speak French, and so can he.",
                anyOf("Uses ellipsis or substitution", "so can he", "and he can too", "he can too", "as can he"))
            rewrite("Use 'one' or 'ones' to avoid repeating the noun.", "I don't want the red shoes; I want the black shoes.", "I don't want the red shoes; I want the black ones.",
                anyOf("Uses one/ones", "ones", "one"))
            mcq("Choose the natural reply: 'Did you finish the report?'", listOf("I did, yes.", "Yes, I finished the report.", "Yes, I did finish finished."), 0, "Ellipsis: 'I did' stands for 'I finished it'.")
        },
        grammarLesson("gr-c2-punctuation", C2, 3, R.punctuation, summary = "Semicolons, colons, dashes and non-defining commas", cat = MistakeCategory.PUNCTUATION) {
            fix("It was late, we decided to leave.", "It was late; we decided to leave.", "It was late, so we decided to leave.", "It was late. We decided to leave.", why = "Comma splice: use a semicolon, a conjunction or a full stop.")
            mcq("Which uses a colon correctly?", listOf("The result was clear: the policy had failed.", "The result was: clear the policy had failed.", "I need: bread and milk."), 0,
                "A colon follows a complete sentence and introduces an explanation.")
            fix("My manager who rarely praises anyone called it excellent.", "My manager, who rarely praises anyone, called it excellent.", why = "Non-defining clause → commas.")
            free("Write a sentence using a semicolon to connect two related ideas.", "Some people work best in the morning; others do their best thinking at night.",
                anyOf("Uses a semicolon", ";"), minW(10))
        },
        grammarLesson("gr-c2-register", C2, 4, R.register, listOf(R.natural), summary = "Choosing formal, neutral or informal language", cat = MistakeCategory.STYLE) {
            rewrite("Rewrite formally for an email to a client.", "Hey, we can't do the meeting tomorrow, sorry. Can we do Friday?",
                "Unfortunately, we are unable to attend tomorrow's meeting. Would Friday be convenient for you?",
                anyOf("Uses formal vocabulary", "unfortunately", "unable", "would", "convenient", "apologise", "regret"), minW(12))
            rewrite("Make this concise and natural.", "We made a decision to make a reduction in the costs.", "We decided to reduce costs.", maxW(10))
            mcq("Which is appropriate for a job interview?", listOf("I'd welcome the opportunity to contribute to your team.", "I really wanna work here, it's cool.", "Give me the job."), 0,
                "Neutral-to-formal, polite and specific.")
        },
    )
}
