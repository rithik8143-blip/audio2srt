package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** Every grammar, construction and organization rule the app teaches or links mistakes to. */
internal object Rules {

    // ---------------------------------------------------------------- A1
    val presentBe = rule("present-simple-be", "Be: am, is, are", A1, SUBJECT_VERB_AGREEMENT,
        "Use 'be' to say who or what something is, and to describe it: names, jobs, feelings, places, ages.",
        "I am · you/we/they are · he/she/it is. Negative: add 'not' (is not / isn't). Question: put the verb first (Are you ready?).",
        listOf("I am a nurse.", "They are at home.", "Is she your sister?", "It isn't cold today."),
        listOf("She are my friend." to "'She' takes 'is'.", "I have 30 years." to "Age uses 'be': I am 30 years old.", "You is late." to "'You' always takes 'are'."),
        "Introducing yourself, describing people and places, saying how you feel.",
        "Match the partner: I–am, he/she/it–is, everyone else–are.")

    val presentSimple = rule("present-simple", "Present simple", A1, TENSES,
        "Use the present simple for habits, routines, facts and things that are generally true.",
        "Subject + base verb. With he/she/it add -s or -es (works, goes, watches). Negative: don't/doesn't + base verb. Question: Do/Does + subject + base verb?",
        listOf("I work from home on Fridays.", "Water boils at 100 °C.", "She doesn't eat meat.", "Do you live near here?"),
        listOf("He work in a bank." to "He/she/it needs -s: He works.", "She don't like coffee." to "Use 'doesn't' with she.", "Does he lives here?" to "After 'does', use the base verb: Does he live here?"),
        "Describing your routine, your job, your interests and general facts.",
        "'Does' and '-s' never appear together: either 'he works' or 'does he work'.")

    val sva = rule("sva", "Subject-verb agreement", A1, SUBJECT_VERB_AGREEMENT,
        "The verb must match its subject: a singular subject takes a singular verb, a plural subject takes a plural verb.",
        "Find the real subject (not the nearest noun). Singular: he/she/it, everyone, each, a person → is/has/does/-s. Plural: they, people, children, two things → are/have/do.",
        listOf("My brother lives in Pune.", "Everyone is welcome.", "The list of names is on the desk.", "People are friendly here."),
        listOf("People is friendly." to "'People' is plural: People are.", "The list of names are long." to "The subject is 'the list', which is singular.", "Everyone have a ticket." to "'Everyone' is singular: Everyone has."),
        "Every sentence you write or say — agreement mistakes are among the most noticeable.",
        "Ask 'Who or what is doing it?' and match the verb to that word only.")

    val articles = rule("articles", "Articles: a, an, the", A1, ARTICLES,
        "'A/an' introduces one thing the listener doesn't know yet. 'The' points to a specific thing both of you know. No article for general plural or uncountable ideas.",
        "a/an + singular countable noun (first mention, any one). the + a specific noun (already mentioned, unique, or clear from context). No article: general plurals (Dogs are loyal), most uncountable nouns in general (Life is short), meals, sports, most cities and countries.",
        listOf("I saw a dog. The dog was hungry.", "Can you close the door?", "I go to the gym every day.", "Cats sleep a lot."),
        listOf("I go to gym." to "A specific place you use regularly takes 'the': the gym.", "She is teacher." to "Jobs need 'a/an': She is a teacher.", "The life is beautiful." to "Life in general takes no article."),
        "Almost every English sentence with a noun. Articles show whether something is new or shared knowledge.",
        "New to the listener → a/an. Already shared → the. Talking about all of them in general → no article.")

    val anVsA = rule("an-vs-a", "A or an?", A1, ARTICLES,
        "Choose 'a' or 'an' by the first sound of the next word, not the first letter.",
        "a + consonant sound (a book, a university, a one-day trip). an + vowel sound (an apple, an hour, an MBA).",
        listOf("an hour", "a university", "an honest answer", "a European city"),
        listOf("a apple" to "'Apple' starts with a vowel sound: an apple.", "an university" to "'University' starts with a 'yoo' sound: a university."),
        "Any time you introduce something new.",
        "Say it aloud: if your mouth opens on a vowel sound, use 'an'.")

    val plural = rule("plural-nouns", "Singular and plural nouns", A1, SINGULAR_PLURAL,
        "Use the plural form when there is more than one. Some plurals are irregular.",
        "Most nouns add -s (books); -s, -sh, -ch, -x add -es (boxes); consonant + y → -ies (cities). Irregular: man→men, child→children, person→people. After 'one of the', 'many', 'two', use the plural.",
        listOf("I have two brothers.", "One of my friends is a doctor.", "Children need sleep.", "There are three cities on the list."),
        listOf("I have two brother." to "After 'two', use the plural: brothers.", "One of my friend lives here." to "'One of my' + plural: one of my friends.", "Every days I walk." to "'Every' takes a singular noun: every day."),
        "Talking about family, numbers, quantities and groups.",
        "Numbers above one and 'one of' both need a plural noun.")

    val pronouns = rule("pronouns", "Pronouns and possessives", A1, PRONOUNS,
        "Pronouns replace nouns so you don't repeat them. Use subject pronouns before the verb and object pronouns after it.",
        "Subject: I, you, he, she, it, we, they. Object: me, you, him, her, it, us, them. Possessive adjective: my, your, his, her, its, our, their. 'It's' = it is; 'its' = belonging to it.",
        listOf("She called me yesterday.", "This is their house.", "The company changed its logo.", "My friend and I went to the cinema."),
        listOf("Me and him went out." to "Subjects need subject pronouns: He and I went out.", "She gave it to I." to "After a verb or preposition use 'me'.", "The dog wagged it's tail." to "'Its' (no apostrophe) shows possession."),
        "Every conversation — pronouns keep speech short and natural.",
        "Before the verb: I/he/she/we/they. After the verb: me/him/her/us/them.")

    val prepPlace = rule("prep-place", "Prepositions of place and movement", A1, PREPOSITIONS,
        "Prepositions show where something is or where it goes.",
        "in = inside an area (in the room, in Delhi). on = on a surface or line (on the table, on the road). at = a point or place for an activity (at the station, at work). Movement: go/come TO a place (go to the gym). No 'to' before home: go home.",
        listOf("I go to the gym five days a week.", "She is at work.", "The keys are on the table.", "We live in Hyderabad."),
        listOf("I go gym." to "Movement needs 'to' (and here 'the'): I go to the gym.", "He went to home." to "'Home' takes no preposition after go: He went home.", "She is in the bus stop." to "A point: at the bus stop."),
        "Directions, plans, describing where you are or where you are going.",
        "go TO a place, be AT a point, be IN an area, be ON a surface.")

    val prepTime = rule("prep-time", "Prepositions of time: in, on, at", A1, PREPOSITIONS,
        "Use different prepositions for different sizes of time.",
        "at + clock times and points (at 6 pm, at night, at the weekend – UK). on + days and dates (on Monday, on 5 May). in + months, years, seasons, parts of the day (in June, in 2024, in the morning).",
        listOf("The meeting is at 10 o'clock.", "I was born in 1998.", "We meet on Fridays.", "I study in the evening."),
        listOf("I'll see you in Monday." to "Days take 'on'.", "She works on the night." to "We say 'at night'.", "It happened on 2020." to "Years take 'in'."),
        "Arranging meetings, telling stories, talking about schedules.",
        "Big to small: IN (years, months) → ON (days) → AT (times).")

    val questionsDo = rule("questions-do", "Questions with do, does and did", A1, QUESTIONS_NEGATIVES,
        "Most English questions need a helping verb before the subject.",
        "(Question word) + do/does/did + subject + base verb? With 'be' and modals, just swap: Is she...? Can you...? The helping verb carries the tense and the -s, so the main verb stays in the base form.",
        listOf("Where do you work?", "Does she speak French?", "What did you eat yesterday?", "Are they coming?"),
        listOf("Where you work?" to "A helping verb is missing: Where do you work?", "Did you went home?" to "'Did' already shows the past: Did you go home?", "Does he likes tea?" to "After 'does', use the base verb: Does he like tea?"),
        "Conversations, interviews, customer service, asking for help.",
        "QASI: Question word – Auxiliary – Subject – Infinitive.")

    val negatives = rule("negatives", "Negative sentences", A1, QUESTIONS_NEGATIVES,
        "To make a sentence negative, add 'not' after the helping verb. If there is no helping verb, add do/does/did.",
        "be: is not / isn't. Other verbs: don't/doesn't/didn't + base verb. Use only one negative word in a clause: I don't know anything (not 'nothing').",
        listOf("I don't eat meat.", "She isn't at home.", "They didn't call me.", "I don't need anything."),
        listOf("I not like it." to "Add 'do': I don't like it.", "He didn't came." to "After didn't use the base form: He didn't come.", "I don't know nothing." to "One negative only: I don't know anything."),
        "Disagreeing, refusing politely, describing what didn't happen.",
        "One negative is enough. 'Don't' + 'nothing' cancels out.")

    val thereIs = rule("there-is-are", "There is / there are", A1, SUBJECT_VERB_AGREEMENT,
        "Use 'there is/are' to say that something exists or is in a place.",
        "There is + singular or uncountable noun. There are + plural noun. Past: there was / there were. Don't confuse with 'their' (belonging to them).",
        listOf("There is a café near my office.", "There are two problems.", "There was a lot of traffic.", "Are there any questions?"),
        listOf("There is many people." to "Plural noun: There are many people.", "Their is a problem." to "'Their' means 'belonging to them'; use 'There is'.", "It has a park near my house." to "To say something exists, use: There is a park near my house."),
        "Describing places, rooms, cities and situations.",
        "Look at the noun after it: one → is, many → are.")

    val conjunctions = rule("conjunctions", "Joining words: and, but, or, so, because", A1, CLAUSES,
        "Joining words connect ideas so you can say more than one thing in a sentence.",
        "and = add, but = contrast, or = choice, so = result, because = reason. Put a comma before 'but' and 'so' when they join two full sentences.",
        listOf("I like tea, but my sister prefers coffee.", "It was late, so we took a taxi.", "I stayed home because I was ill.", "Do you want rice or bread?"),
        listOf("I was tired so I go to bed." to "Keep the tense consistent: I was tired, so I went to bed.", "Because I was ill." to "'Because' starts a reason; it needs a main clause: I stayed home because I was ill."),
        "Explaining choices, giving reasons, connecting ideas in speech.",
        "Reason → because. Result → so. Opposite → but.")

    // ---------------------------------------------------------------- A2
    val pastSimple = rule("past-simple", "Past simple", A2, TENSES,
        "Use the past simple for finished actions at a specific time in the past.",
        "Regular verbs add -ed (worked, studied). Irregular verbs have their own forms (go→went, see→saw, buy→bought). Negative and questions use did + base verb.",
        listOf("I visited my parents last weekend.", "She bought a new laptop.", "Did you see the match?", "We didn't go out yesterday."),
        listOf("Yesterday I go to the market." to "Finished past time: I went.", "I am went there." to "Don't add am/is: I went there.", "She didn't bought it." to "After didn't use the base form: She didn't buy it."),
        "Telling stories, describing your weekend, explaining what happened.",
        "Time words like yesterday, last week and ago are signals for the past simple.")

    val presentContinuous = rule("present-continuous", "Present continuous", A2, TENSES,
        "Use the present continuous for actions happening now, temporary situations and fixed future plans.",
        "am/is/are + verb-ing. Spelling: make → making, run → running, lie → lying.",
        listOf("I am writing an email right now.", "She's staying with friends this week.", "We're meeting the client on Monday.", "What are you doing?"),
        listOf("I am go to work." to "Use -ing: I am going.", "She working now." to "'Be' is missing: She is working now.", "I am knowing the answer." to "'Know' is a state verb: I know the answer."),
        "Describing what's happening, talking about current projects and arranged plans.",
        "Now or around now → be + -ing. Always true → present simple.")

    val stative = rule("stative-verbs", "State verbs", A2, TENSES,
        "Some verbs describe states (knowing, wanting, owning, liking) rather than actions. They are usually not used in -ing forms.",
        "Common state verbs: know, believe, want, need, like, love, hate, prefer, own, belong, understand, seem, mean. Use the simple form: I know, she wants.",
        listOf("I understand the problem.", "This book belongs to me.", "She has two cars.", "We need more time."),
        listOf("I am wanting a coffee." to "State verb: I want a coffee.", "He is having a car." to "Possession is a state: He has a car."),
        "Expressing opinions, needs and possession.",
        "If you can't 'do' it for a few minutes and then stop, it's probably a state.")

    val future = rule("future-forms", "Talking about the future", A2, TENSES,
        "English uses different forms for different kinds of future.",
        "will + base verb: decisions made now, predictions, promises. be going to + base verb: plans and intentions, predictions based on evidence. Present continuous: arrangements with a time and place.",
        listOf("I'll help you with that.", "We're going to move house next year.", "Look at those clouds — it's going to rain.", "I'm seeing the dentist at 4."),
        listOf("I will to call you." to "No 'to' after will: I will call you.", "If it will rain, we stay home." to "After 'if', use the present: If it rains, we'll stay home."),
        "Making plans, promises, predictions and offers.",
        "Decided now → will. Already planned → going to. Booked in the diary → present continuous.")

    val comparatives = rule("comparatives", "Comparatives and superlatives", A2, WORD_CHOICE,
        "Use comparatives to compare two things and superlatives to say something is the most in a group.",
        "Short adjectives: -er / the -est (cheaper, the cheapest). Long adjectives: more / the most (more expensive). Irregular: good–better–best, bad–worse–worst, far–further–furthest. Never combine 'more' with -er.",
        listOf("This phone is cheaper than that one.", "It's the most interesting book I've read.", "Her English is better than mine.", "Today is hotter than yesterday."),
        listOf("This is more better." to "'Better' is already comparative.", "He is taller then me." to "Use 'than' for comparisons.", "She is the most smartest." to "Use one form: the smartest."),
        "Comparing products, options, places and ideas.",
        "Short word → -er. Long word → more. Never both.")

    val uncountable = rule("uncountable", "Countable and uncountable nouns", A2, SINGULAR_PLURAL,
        "Some nouns can't be counted directly (information, advice, money, water). They have no plural and take no 'a/an'.",
        "Uncountable: information, advice, news, furniture, equipment, homework, research, feedback, money, time, work. Use much / a little / some / a piece of. Countable plurals use many / a few.",
        listOf("Can you give me some advice?", "We don't have much time.", "How many people came?", "That's a useful piece of information."),
        listOf("I need some informations." to "'Information' has no plural.", "She gave me an advice." to "Say 'some advice' or 'a piece of advice'.", "There were much people." to "'People' is countable: many people."),
        "Workplace communication, giving feedback, discussing research and news.",
        "If you can't put a number before it (one information?), it's uncountable.")

    val modals = rule("modals", "Modal verbs: can, must, should, might", A2, MODALS,
        "Modal verbs add meaning to the main verb: ability, permission, advice, obligation, possibility.",
        "Modal + base verb (no 'to', no -s): can swim, should rest, must leave, might rain. Questions: Can you...? Negative: can't, shouldn't, mustn't. 'Could have', not 'could of'.",
        listOf("You should see a doctor.", "She can speak three languages.", "We must finish this today.", "It might be true."),
        listOf("I can to swim." to "No 'to' after modals.", "He cans drive." to "Modals never take -s.", "You should of told me." to "The form is 'should have'."),
        "Giving advice, making requests, talking about rules and possibilities.",
        "Modal + bare verb. Nothing else changes.")

    // ---------------------------------------------------------------- B1
    val presentPerfect = rule("present-perfect", "Present perfect", B1, TENSES,
        "Use the present perfect to connect the past with now: experiences, changes, and situations that started in the past and continue.",
        "have/has + past participle (worked, been, seen). Use it with ever, never, already, yet, just, for, since. Don't use it with a finished time (yesterday, in 2019) — use the past simple instead.",
        listOf("I have lived here for five years.", "Have you ever been to Japan?", "She has just finished the report.", "We haven't decided yet."),
        listOf("I have seen him yesterday." to "Finished time → past simple: I saw him yesterday.", "I live here since 2020." to "Use the present perfect: I have lived here since 2020.", "Did you ever try sushi?" to "Life experience: Have you ever tried sushi?"),
        "CVs and interviews (experience), updates at work (I've sent the file), describing changes.",
        "Finished time word → past simple. No time or 'until now' → present perfect.")

    val sinceFor = rule("since-for", "Since and for", B1, PREPOSITIONS,
        "Both describe how long something has continued, but they answer different questions.",
        "for + a period (for three years, for a week). since + a starting point (since 2020, since Monday, since I was a child). Both usually go with the present perfect.",
        listOf("I've worked here for two years.", "She has been ill since Friday.", "We've known each other since school."),
        listOf("I have lived here since five years." to "A period takes 'for': for five years.", "I'm waiting for 9 o'clock." to "To mean a starting point: I've been waiting since 9 o'clock."),
        "Talking about experience, relationships and duration.",
        "FOR = how long. SINCE = from when.")

    val pastContinuous = rule("past-continuous", "Past continuous", B1, TENSES,
        "Use the past continuous for an action in progress in the past, often interrupted by a shorter action.",
        "was/were + verb-ing. Often with 'when' (short action) and 'while' (long action).",
        listOf("I was cooking when the phone rang.", "While we were walking, it started to rain.", "At 8 pm she was working."),
        listOf("I cooked when the phone was ringing." to "The long action is continuous, the short one is simple.", "They was playing." to "'They' takes 'were'."),
        "Storytelling: setting the scene and describing interruptions.",
        "Background → was/were -ing. Event that interrupts → past simple.")

    val firstConditional = rule("first-conditional", "First and second conditionals", B1, CONDITIONALS,
        "Conditionals describe what happens if something else happens. The first conditional is for real future possibilities; the second is for imaginary or unlikely situations.",
        "First: If + present simple, will + base verb (If it rains, I'll stay home). Second: If + past simple, would + base verb (If I had more time, I would travel). Never put 'will' or 'would' in the if-clause.",
        listOf("If you study every day, you will improve quickly.", "If I were you, I would apply.", "We'll miss the train if we don't leave now.", "What would you do if you won?"),
        listOf("If it will rain, we will stay home." to "No 'will' after if: If it rains.", "If I would have money, I would buy it." to "Second conditional: If I had money...", "If I am rich, I would travel." to "Imaginary situation: If I were rich."),
        "Making plans, negotiating, giving advice and imagining alternatives.",
        "The if-clause is one step 'back' in time: present for future, past for imaginary present.")

    val passive = rule("passive-voice", "Active and passive voice", B1, PASSIVE_VOICE,
        "Use the passive when the action or the receiver matters more than the person who did it, or when the doer is unknown.",
        "be + past participle. Tense is shown by 'be': is made, was built, has been sent, will be finished. Add 'by + agent' only if it's useful.",
        listOf("The bridge was built in 1932.", "English is spoken in many countries.", "Your order has been shipped.", "The results will be announced tomorrow."),
        listOf("The letter was wrote yesterday." to "Use the past participle: was written.", "The house built in 1990." to "'Be' is missing: was built.", "The report has been send." to "Past participle: has been sent."),
        "Reports, processes, news, scientific and professional writing.",
        "Ask: is the doer important? If not, the passive keeps the focus on the result.")

    val relative = rule("relative-clauses", "Relative clauses: who, which, that, where", B1, CLAUSES,
        "Relative clauses add information about a noun without starting a new sentence.",
        "who = people, which = things, that = people or things (in defining clauses), where = places, whose = possession. Don't repeat the pronoun: the man who lives here (not 'who he lives').",
        listOf("The woman who called you is my manager.", "This is the app that I told you about.", "That's the café where we met.", "I have a friend whose father is a pilot."),
        listOf("The man which lives next door is a doctor." to "People take 'who'.", "The book that I read it was great." to "Don't repeat the object: The book that I read was great."),
        "Describing people, products and places precisely; combining short sentences.",
        "Who for people, which for things — 'that' can do both in defining clauses.")

    val reported = rule("reported-speech", "Reported speech", B1, REPORTED_SPEECH,
        "Use reported speech to tell someone what another person said, without quoting the exact words.",
        "Usually move tenses one step back after a past reporting verb: am → was, will → would, can → could, present simple → past simple. Change pronouns and time words (tomorrow → the next day). 'Say something', 'tell someone something'.",
        listOf("She said (that) she was tired.", "He told me he would call later.", "They said the meeting had been cancelled.", "She told us she could help."),
        listOf("He said me that he was busy." to "'Say' takes no person: He told me / He said that...", "She said she will come." to "Shift back: She said she would come."),
        "Summarising meetings, passing on messages, retelling conversations.",
        "Say WHAT, tell WHO: She told me; she said that.")

    val gerundInfinitive = rule("gerund-infinitive", "Verb + -ing or to + verb", B1, CLAUSES,
        "After some verbs we use the -ing form, after others 'to' + verb.",
        "+ -ing: enjoy, avoid, finish, mind, suggest, consider, keep, look forward to. + to: want, need, decide, hope, plan, agree, would like, promise. Both (similar meaning): like, love, start, begin.",
        listOf("I enjoy cooking.", "She decided to leave early.", "I'm looking forward to meeting you.", "We need to talk."),
        listOf("I enjoy to cook." to "'Enjoy' + -ing: I enjoy cooking.", "I want go home." to "'Want' + to: I want to go home.", "I look forward to hear from you." to "'To' is a preposition here: to hearing."),
        "Talking about preferences, plans and decisions; formal emails.",
        "Future-looking verbs (want, plan, hope) like 'to'. Experience verbs (enjoy, avoid, finish) like '-ing'.")

    // ---------------------------------------------------------------- B2
    val conditionals23 = rule("conditionals-advanced", "Third and mixed conditionals", B2, CONDITIONALS,
        "The third conditional imagines a different past. Mixed conditionals connect an imagined past with the present (or the reverse).",
        "Third: If + had + past participle, would have + past participle. Mixed (past → present): If + had + past participle, would + base verb. Mixed (present → past): If + past simple, would have + past participle.",
        listOf("If I had left earlier, I would have caught the train.", "If she hadn't helped me, I wouldn't be here now.", "If I were more organised, I would have finished on time."),
        listOf("If I would have known, I would have come." to "No 'would' in the if-clause: If I had known.", "If I had studied, I would pass." to "Past result: I would have passed."),
        "Reflecting on decisions, explaining regrets, analysing what went wrong in a project.",
        "Past condition → had + participle. Past result → would have + participle.")

    val passiveAdv = rule("passive-advanced", "Advanced passive forms", B2, PASSIVE_VOICE,
        "The passive also works with modals, perfect forms and reporting verbs.",
        "Modal passive: should be done, can be improved. Perfect: has been / had been / will have been + participle. Reporting: It is said that... / He is believed to be... ; 'get' passive in informal speech (got promoted).",
        listOf("The issue should be fixed by Friday.", "It is widely believed that exercise improves mood.", "The data had been deleted before we noticed.", "She is thought to be the best candidate."),
        listOf("It must be finish today." to "Modal passive: must be finished.", "He is said to been rich." to "Use 'to be' or 'to have been'."),
        "Formal reports, academic writing, news and processes.",
        "Every passive = a form of 'be' + past participle. Change 'be', keep the participle.")

    val reportedQ = rule("reported-questions", "Reported questions and commands", B2, REPORTED_SPEECH,
        "When you report a question, it becomes a statement: no question word order and no question mark.",
        "Yes/no questions: asked if/whether + subject + verb. Wh- questions: asked where/what + subject + verb. Commands: told/asked someone (not) to + verb.",
        listOf("She asked me where I lived.", "He asked if I was coming.", "The manager told us to finish the report.", "They asked us not to park there."),
        listOf("She asked me where do I live." to "Statement order: where I lived.", "He asked me that if I was ready." to "No 'that' before if: He asked me if I was ready.", "She told me don't worry." to "Command: She told me not to worry."),
        "Reporting meetings, interviews and customer requests.",
        "Reported questions are statements: subject before verb, full stop at the end.")

    val deduction = rule("modals-deduction", "Modals of deduction and speculation", B2, MODALS,
        "Use modals to show how sure you are about a conclusion.",
        "Present: must (almost sure it's true), might/may/could (possible), can't (almost sure it's false) + base verb. Past: must have / might have / can't have + past participle.",
        listOf("She must be tired after the flight.", "He might have missed the bus.", "That can't be right — the numbers don't add up.", "They could be stuck in traffic."),
        listOf("He must to be at home." to "No 'to' after must.", "She can't have went home." to "Past participle: can't have gone.", "It mustn't be true." to "For a negative conclusion use 'can't be'."),
        "Problem solving, analysing evidence, discussing possibilities.",
        "must = 95 % yes, might = 50 %, can't = 95 % no.")

    val contrast = rule("linking-contrast", "Linking contrast: although, despite, whereas", B2, CLAUSES,
        "Contrast linkers show that two ideas are surprising together or different from each other.",
        "although/even though + clause (subject + verb). despite/in spite of + noun or -ing. whereas/while compare two facts. however starts a new sentence (followed by a comma).",
        listOf("Although it was raining, we went out.", "Despite the rain, we went out.", "Despite feeling tired, she finished the report.", "Some prefer cities, whereas others prefer villages."),
        listOf("Despite it was raining, we went out." to "Despite + noun/-ing: Despite the rain.", "Although the rain, we went out." to "Although + clause: Although it was raining.", "Although it was late, but we stayed." to "Use only one linker: although OR but."),
        "Balanced arguments, reports, comparisons and persuasive writing.",
        "Although + sentence. Despite + thing.")

    val prepCollocations = rule("prep-collocations", "Dependent prepositions", B2, PREPOSITIONS,
        "Many verbs, adjectives and nouns are always followed by a particular preposition. These must be learned as chunks.",
        "depend on, interested in, good at, afraid of, married to, listen to, wait for, responsible for, focus on, result in. Some verbs take no preposition: discuss something, enter a room, reach a place, explain something to someone.",
        listOf("It depends on the weather.", "She's interested in psychology.", "We discussed the budget.", "Please wait for me."),
        listOf("We discussed about the plan." to "'Discuss' takes a direct object.", "It depends of you." to "The chunk is 'depend on'.", "Explain me the problem." to "Explain the problem to me."),
        "Professional emails, discussions and presentations — these chunks make English sound natural.",
        "Learn the word with its preposition, as one unit: 'interested-in', 'depend-on'.")

    // ---------------------------------------------------------------- C1
    val inversion = rule("inversion", "Inversion for emphasis", C1, WORD_ORDER,
        "In formal English, a negative or limiting adverb at the start of a sentence is followed by question word order. It adds emphasis.",
        "Never/Rarely/Seldom/Not only/Under no circumstances/Only then + auxiliary + subject + verb. Conditionals without 'if': Had I known..., Should you need..., Were it not for...",
        listOf("Never have I seen such a clear explanation.", "Not only did she finish early, but she also helped others.", "Had we known, we would have acted sooner.", "Should you need anything, please call."),
        listOf("Never I have seen this." to "After 'Never' at the start, invert: Never have I seen this.", "Not only she finished early..." to "Invert: Not only did she finish early..."),
        "Speeches, formal writing and persuasive presentations.",
        "Negative word first → word order flips like a question.")

    val cleft = rule("cleft-sentences", "Cleft sentences", C1, SENTENCE_STRUCTURE,
        "Cleft sentences split one idea into two parts to put the focus on the most important information.",
        "It + be + focus + that/who... (It was Maria who solved it). What + clause + be + focus (What I need is more time). The thing/reason/place + clause + be...",
        listOf("It was the price that surprised me.", "What matters most is consistency.", "The reason I left was the commute.", "All I want is a clear answer."),
        listOf("What I need it is time." to "Don't repeat the subject: What I need is time.", "It was Maria which solved it." to "For people use 'who' or 'that'."),
        "Correcting misunderstandings, presentations and emphasising key points.",
        "Use a cleft when you want the listener to notice one thing.")

    val participle = rule("participle-clauses", "Participle clauses", C1, CLAUSES,
        "Participle clauses make writing more concise by replacing a full clause with an -ing or -ed form.",
        "-ing for active/simultaneous actions (Walking home, I met Sam). Having + past participle for an earlier action (Having finished, she left). -ed for passive meaning (Built in 1900, the hall is still used). The subject of both clauses must be the same.",
        listOf("Having reviewed the data, we revised our plan.", "Located near the station, the hotel is very convenient.", "Feeling unwell, she went home early."),
        listOf("Walking to work, the rain started." to "Dangling participle: the rain wasn't walking. Walking to work, I got caught in the rain.", "Finished the report, he left." to "Use 'Having finished...'"),
        "Academic and professional writing, reports and narratives.",
        "Check: who is doing the -ing? It must be the subject of the main clause.")

    val hedging = rule("hedging", "Hedging and degrees of certainty", C1, STYLE,
        "Hedging means showing exactly how certain you are. It makes arguments more accurate and harder to attack.",
        "Modal verbs (may, might, could), adverbs (possibly, arguably, largely), verbs (seem, appear, suggest, tend to), phrases (to some extent, it could be argued that, the evidence suggests). Don't hedge everything — commit where the evidence is strong.",
        listOf("The results suggest that sleep affects memory.", "This may partly explain the decline.", "It could be argued that the policy went too far.", "Remote work tends to increase flexibility."),
        listOf("This proves that everyone hates change." to "Overclaim: This suggests that many people resist change.", "Maybe it might possibly be true." to "Over-hedged: It might be true."),
        "Academic writing, analysis, debates and expressing uncertainty honestly.",
        "Match your language to your evidence: strong evidence → strong verbs, weak evidence → hedges.")

    val nominal = rule("nominalization", "Nominalization", C1, STYLE,
        "Turning verbs or adjectives into nouns lets you pack ideas into fewer words — common in formal and academic English.",
        "decide → decision, analyse → analysis, fail → failure, important → importance. Use it to make an idea the subject: 'The reduction in costs led to...' Avoid stacking too many nouns.",
        listOf("The introduction of the new policy caused confusion.", "Their failure to respond was surprising.", "The analysis of the data took two weeks."),
        listOf("The implementation of the evaluation of the process..." to "Too many nouns stacked — split it or use a verb."),
        "Reports, academic essays and professional summaries.",
        "Use nouns to name a process once; use verbs when you need to show who did what.")

    // ---------------------------------------------------------------- C2
    val subjunctive = rule("formal-subjunctive", "Formal subjunctive and 'were'", C2, CONDITIONALS,
        "Formal English uses the base form after verbs of demanding and suggesting, and 'were' for unreal situations.",
        "suggest/recommend/insist/demand/it is essential that + subject + base verb (that he be informed, that she attend). Unreal: if I were, as if it were, I wish it were.",
        listOf("The committee recommended that the plan be revised.", "It is essential that every member attend.", "She acts as if she were in charge."),
        listOf("They insisted that he pays." to "Formal subjunctive: that he pay.", "I wish I was taller." to "Formal: I wish I were taller (was is informal)."),
        "Formal reports, legal and official writing, refined speech.",
        "After 'demand-type' verbs, drop the -s: that she attend.")

    val ellipsis = rule("ellipsis-substitution", "Ellipsis and substitution", C2, STYLE,
        "Skilled writers avoid repetition by leaving out words (ellipsis) or replacing them (substitution).",
        "Substitution: one/ones, do so, so/not (I think so, I hope not). Ellipsis: leave out repeated words when the meaning is clear (She can speak French, and he can too).",
        listOf("I'd like a coffee — a large one.", "He promised to call, and he did so.", "Will it rain? I hope not.", "Some agreed; others didn't."),
        listOf("I think yes." to "Use 'I think so'.", "She can swim and he can swim too." to "Natural: She can swim and so can he."),
        "Fluent conversation, concise writing and avoiding robotic repetition.",
        "If the listener already knows it, you don't need to say it again.")

    val punctuation = rule("advanced-punctuation", "Advanced punctuation: semicolon, colon, dash", C2, PUNCTUATION,
        "Punctuation controls rhythm and logic in complex writing.",
        "Semicolon: joins two closely related full sentences (It was late; we left). Colon: introduces an explanation, list or example after a complete sentence. Dash: adds an aside or a dramatic pause — use sparingly. Commas around non-defining clauses.",
        listOf("The result was clear: the policy had failed.", "Some people work best in the morning; others peak at night.", "My manager, who rarely praises anyone, called it excellent.", "The answer — surprisingly — was no."),
        listOf("I need: milk, eggs and bread." to "A colon must follow a complete sentence: I need three things: milk, eggs and bread.", "It was late, we left." to "Comma splice: use a semicolon or a full stop."),
        "Analytical writing, reports, essays and presentations on screen.",
        "Semicolon = a soft full stop. Colon = 'here it comes'.")

    val register = rule("register", "Register: formal and informal English", C2, STYLE,
        "Register is how formal your language is. Choosing the right register shows control and respect for your audience.",
        "Formal: full forms, precise verbs (obtain, require, assist), impersonal structures, no slang. Informal: contractions, phrasal verbs (get, need, help out), direct address. Neutral is safest when unsure.",
        listOf("Formal: We regret to inform you that the position has been filled.", "Neutral: Unfortunately, the job has been filled.", "Informal: Sorry, they've already given the job to someone."),
        listOf("Hey boss, gimme the report asap." to "Too informal for a manager: Could you send me the report as soon as possible?", "I would be most grateful if you could pass the salt." to "Too formal for dinner with friends."),
        "Emails, presentations, interviews and social situations.",
        "Picture your listener: the more distance or stakes, the more formal.")

    // ---------------------------------------------------------------- construction & organization rules
    val wordOrder = rule("word-order", "Basic word order", A1, WORD_ORDER,
        "English sentences follow a fixed order. Changing it can change the meaning or make it unclear.",
        "Subject → Verb → Object → Place → Time (I met Sara at the station yesterday). Adverbs of frequency go before the main verb but after 'be' (I always walk; she is always late). Adjectives go before nouns (a red car).",
        listOf("I play football in the park on Sundays.", "She usually drinks tea.", "He is never late."),
        listOf("I every day go to work." to "Time goes at the end: I go to work every day.", "Always I am tired." to "Frequency adverb after 'be': I am always tired."),
        "Every sentence. A correct order makes you instantly understandable.",
        "S-V-O-P-T: Somebody Visits Our Place Today.")

    val sentenceBasics = rule("sentence-basics", "A complete sentence", A1, SENTENCE_STRUCTURE,
        "A complete sentence has a subject (who/what) and a verb (what happens), and expresses a complete thought.",
        "Subject + verb (+ object/complement). Start with a capital letter, end with . ! or ?. A phrase like 'Because I was tired.' is not a complete sentence on its own.",
        listOf("I go to the gym.", "She is a doctor.", "The train arrived late."),
        listOf("Going to the gym." to "No subject: I am going to the gym.", "My brother very tall." to "No verb: My brother is very tall."),
        "All writing and careful speaking.",
        "Ask: Who? Does what? If either is missing, the sentence is incomplete.")

    val subjectPredicate = rule("subject-predicate", "Subject and predicate", A1, SENTENCE_STRUCTURE,
        "Every sentence has two parts: the subject (what the sentence is about) and the predicate (what we say about it).",
        "The subject is a noun or pronoun group (My older sister / The new manager). The predicate starts with the verb and includes everything after it (works in a hospital).",
        listOf("[My older sister] [works in a hospital].", "[The meeting] [starts at nine].", "[Learning English] [takes time]."),
        listOf("Is very important the meeting." to "Put the subject first: The meeting is very important.", "My friend he lives in Goa." to "Don't repeat the subject with a pronoun: My friend lives in Goa."),
        "Building longer sentences without losing control of them.",
        "One subject, one predicate — then you can expand either side.")

    val objectComplement = rule("object-complement", "Objects and complements", A2, SENTENCE_STRUCTURE,
        "An object receives the action (She read the report). A complement describes the subject or object (She is a lawyer; They made him captain).",
        "Transitive verbs need an object (enjoy it, buy something). Linking verbs (be, seem, become, look, feel) take a complement: adjective or noun. Indirect object: give someone something / give something to someone.",
        listOf("She sent me an email.", "The film seemed boring.", "They elected her president.", "I really enjoyed it."),
        listOf("I enjoyed." to "'Enjoy' needs an object: I enjoyed it.", "She looks happily." to "After linking verbs use an adjective: She looks happy."),
        "Describing people and things, reporting actions accurately.",
        "Does the verb need 'something' after it? Then give it an object.")

    val expansion = rule("sentence-expansion", "Expanding sentences", A2, SENTENCE_STRUCTURE,
        "Make a basic sentence richer by adding who, where, when, how, how often and why.",
        "Add details in the natural order: Subject + verb + object + manner + place + frequency/time + purpose/reason. Use 'to + verb' for purpose and 'because' for reason.",
        listOf("I go to the gym.", "I go to the gym five days a week.", "I go to the gym five days a week to improve my strength."),
        listOf("I to improve my strength go to the gym." to "Purpose goes at the end: I go to the gym to improve my strength."),
        "Giving complete answers in interviews and conversations instead of one-word replies.",
        "After a basic sentence, ask yourself: when? where? why? — and add one.")

    val compound = rule("compound-sentences", "Compound sentences", B1, CLAUSES,
        "A compound sentence joins two complete sentences of equal importance.",
        "Join with a comma + and/but/or/so/yet, or with a semicolon. Don't join two sentences with only a comma (a 'comma splice'). Very long chains of 'and' are hard to follow.",
        listOf("I wanted to go out, but it was raining.", "She studied hard, so she passed.", "The data was clear; the decision was not."),
        listOf("It was late, I went home." to "Comma splice: It was late, so I went home.", "I woke up and I had breakfast and I went to work and I..." to "Too many 'and's: split it or use sequence words."),
        "Narratives, explanations and balanced descriptions.",
        "Two full sentences need more than a comma between them.")

    val complex = rule("complex-sentences", "Complex sentences", B2, CLAUSES,
        "A complex sentence has a main clause and a dependent clause that adds reason, time, condition or contrast.",
        "Subordinators: because, since, although, when, while, if, unless, after, before, so that. If the dependent clause comes first, put a comma after it. A dependent clause cannot stand alone.",
        listOf("Although my schedule is demanding, I make time to exercise.", "I'll call you when I arrive.", "She took notes so that she wouldn't forget."),
        listOf("Although it was expensive. We bought it." to "Fragment: join them: Although it was expensive, we bought it.", "Because I was tired so I slept." to "Use one connector: Because I was tired, I slept."),
        "Explanations, arguments and professional writing.",
        "A clause starting with although/because/when needs a partner clause.")

    val natural = rule("natural-expression", "Natural, concise expression", C2, STYLE,
        "Natural English is clear and economical. Remove empty words, choose precise verbs and vary sentence length.",
        "Prefer strong verbs to verb + noun (decide, not make a decision about). Cut redundancy (return back, final outcome). Mix short and long sentences. Put old information first and new information last.",
        listOf("We decided to postpone the launch.", "The plan failed. Nobody had tested it.", "Costs rose sharply, so we cut the budget."),
        listOf("In my personal opinion, I think that..." to "Redundant: I think...", "We made a decision to make a reduction in costs." to "Concise: We decided to reduce costs."),
        "Every kind of writing and speaking at an advanced level.",
        "If a word adds no meaning, delete it.")

    val styleConcise = rule("style-concise", "Avoiding redundancy", B1, STYLE,
        "Some phrases repeat the same idea twice. Removing the repetition makes you sound more confident.",
        "Avoid: return back, repeat again, very unique, in my opinion I think, according to me. Use one clear expression.",
        listOf("I returned home late.", "In my opinion, the plan is risky.", "The design is unique."),
        listOf("I returned back home." to "'Return' already means 'go back'.", "According to me, it's good." to "For your own view: In my opinion..."),
        "Speaking and writing confidently.",
        "Say it once, clearly.")

    val wordChoice = rule("word-choice", "Common word-choice errors", A2, WORD_CHOICE,
        "Some words are often confused by learners because of translation. These pairs need special attention.",
        "make a mistake / do homework; take a photo; say something / tell someone; lend (give) / borrow (take); I am 25 years old; I agree (not 'I am agree'); a lot (two words); every day (adverb) vs everyday (adjective).",
        listOf("I made a mistake.", "Can you tell me the time?", "Could you lend me a pen?", "I agree with you."),
        listOf("I did a mistake." to "make a mistake", "Can you say me the time?" to "tell me", "I am agree." to "I agree."),
        "Everyday conversation and writing.",
        "Learn these as fixed pairs.")

    val capitalization = rule("capitalization", "Capital letters", A1, PUNCTUATION,
        "Capital letters mark the start of sentences and names.",
        "Capitalise: the first word of a sentence, the pronoun I, names of people and places, days, months, languages and nationalities.",
        listOf("I live in Chennai.", "We speak English and Tamil.", "My birthday is in March."),
        listOf("i live in chennai." to "Capital I and capital C.", "We meet on monday." to "Days are capitalised: Monday."),
        "All writing, especially emails and forms.",
        "Sentence start, I, names, days, months, languages.")

    val endPunctuation = rule("end-punctuation", "End punctuation", A1, PUNCTUATION,
        "Every sentence ends with a full stop, question mark or exclamation mark.",
        "Statements end with a full stop. Direct questions end with a question mark. Reported questions end with a full stop.",
        listOf("I'm ready.", "Are you ready?", "She asked if I was ready."),
        listOf("Where do you live." to "A direct question needs '?'."),
        "All writing.",
        "Question word order → question mark.")

    // ---- organization rules
    val mainIdea = rule("main-idea", "One clear main idea", A1, THOUGHT_ORGANIZATION,
        "Before you speak or write, decide the one thing you want the listener to remember.",
        "State the main idea early, in one sentence. Every other sentence should support it with a reason, detail or example. Leave out ideas that don't support it.",
        listOf("Main idea: Walking is the best exercise for me. Support: it's free, it's easy, and I can do it every day."),
        listOf("Starting with small details and never stating the point." to "The listener doesn't know what the details are for."),
        "Answering questions, emails, presentations and interviews.",
        "If you can't say your point in one sentence, you aren't ready to explain it.")

    val logicalOrder = rule("logical-order", "Logical order", A2, THOUGHT_ORGANIZATION,
        "Ideas are easier to follow when they come in a logical order: time order, cause before effect, general before specific, problem before solution.",
        "Use sequence words (first, then, after that, finally) for time; 'because/so' for cause and effect; topic sentence first, details after, conclusion last.",
        listOf("First, I wake up at six. Then I go for a run. After that, I have breakfast."),
        listOf("The conclusion before the evidence, and the examples before the point." to "The listener has to reorganise the ideas themselves."),
        "Stories, instructions, explanations and reports.",
        "Ask: what does the listener need to know first?")

    val peec = rule("peec", "Point → Explanation → Example → Conclusion", B1, THOUGHT_ORGANIZATION,
        "A reliable structure for explaining any idea in a paragraph or a spoken answer.",
        "Point: state your idea. Explanation: why or how it is true. Example: a specific case that shows it. Conclusion: return to the point and say why it matters.",
        listOf("Point: Exercise improves mood. Explanation: it releases chemicals that reduce stress. Example: after a 20-minute walk, most people report feeling calmer. Conclusion: so even short exercise is worth it."),
        listOf("Only giving the point and an example, with no explanation." to "The listener sees what but not why."),
        "Interviews, opinion questions, exams, presentations.",
        "P-E-E-C: say it, explain it, show it, close it.")

    val causeEffect = rule("cause-effect", "Cause and effect", B1, THOUGHT_ORGANIZATION,
        "Show clearly which event causes another.",
        "Cause → effect: so, therefore, as a result, this leads to, consequently. Effect ← cause: because, since, due to, as a result of. Avoid claiming causes you can't support.",
        listOf("Prices rose sharply. As a result, sales fell.", "Sales fell because prices rose sharply."),
        listOf("Sales fell, because of this prices rose." to "The cause and the effect are reversed."),
        "Explaining problems, news, science and decisions.",
        "Draw the arrow first (A → B), then choose the connector.")

    val comparison = rule("comparison", "Comparing ideas", B1, THOUGHT_ORGANIZATION,
        "A good comparison uses the same criteria for both things.",
        "Pick 2–3 criteria (cost, time, quality). Compare point by point: 'In terms of cost, A is cheaper, whereas B...'. Use similarly, likewise, in contrast, whereas, while, on the other hand. End with a judgement.",
        listOf("In terms of cost, trains are cheaper than planes. In terms of time, however, planes are much faster."),
        listOf("Describing A completely, then B completely, with no link between them." to "The reader has to do the comparison themselves."),
        "Choosing options, product reviews, reports and debates.",
        "Same criteria, both sides, then a verdict.")

    val problemSolution = rule("problem-solution", "Problem → Cause → Solution → Result", B2, THOUGHT_ORGANIZATION,
        "A structure for proposing changes at work, in essays or in discussions.",
        "Problem: describe it with evidence. Cause: explain why it happens. Solution: propose a specific action. Result: describe the expected benefit, and any risk.",
        listOf("Problem: customers wait too long. Cause: one person handles all calls. Solution: add a callback system. Result: waiting time should halve."),
        listOf("Jumping straight to a solution without showing the cause." to "The solution may not fix the real problem."),
        "Workplace proposals, complaints, essays and meetings.",
        "Diagnose before you prescribe.")

    val argument = rule("argument-structure", "Building an argument", B2, THOUGHT_ORGANIZATION,
        "An argument is a claim supported by reasons and evidence, which also considers the other side.",
        "Claim → Reasons → Evidence → Counter-argument → Response → Conclusion. Use signals: firstly, moreover, evidence suggests, some argue that, however, on balance.",
        listOf("Claim: cities should invest in cycling. Reason: it reduces congestion. Evidence: in Copenhagen, ... Counter: some say the weather makes it impractical. Response: ... Conclusion: on balance, ..."),
        listOf("Ignoring the strongest objection." to "Your argument looks weaker, not stronger."),
        "Debates, essays, persuasive presentations, negotiations.",
        "Steel-man the other side, then answer it.")

    val summarizing = rule("summarizing", "Summarizing", B2, THOUGHT_ORGANIZATION,
        "A summary gives the main idea and key points in your own words, much shorter than the original.",
        "Identify the main idea and 2–3 key supporting points. Leave out examples and details. Use your own words. Stay neutral — no new opinions. One summary sentence often starts: 'The text argues that...'.",
        listOf("The article argues that sleep is essential for memory, citing two studies and recommending a fixed bedtime."),
        listOf("Copying sentences from the text." to "That's quoting, not summarising.", "Adding your own opinion." to "A summary reports the author's view only."),
        "Meetings, reports, emails, reading comprehension.",
        "Main idea + key points − examples = summary.")

    val investigation = rule("investigation", "Question → Investigation → Evidence → Analysis → Discovery → Conclusion", C1, THOUGHT_ORGANIZATION,
        "A structure for explaining how you reached an understanding — useful for research, analysis and complex explanations.",
        "Question: what are we trying to understand? Investigation: how did we look into it? Evidence: what did we find? Analysis: what does it mean? Discovery: what is new or surprising? Conclusion: what follows, and how sure are we?",
        listOf("Why do people share misinformation? We looked at studies of social media… They show… This suggests… Surprisingly… So the most effective response is…"),
        listOf("Presenting the conclusion as obvious without the evidence." to "The listener cannot judge how reliable it is."),
        "Presentations, research summaries, investigative explanations.",
        "Take the listener on the same journey you took.")

    val abstractExplain = rule("abstract-explanation", "Explaining abstract ideas", C1, THOUGHT_ORGANIZATION,
        "Abstract ideas (freedom, fairness, identity) need to be defined, anchored with examples and contrasted with what they are not.",
        "Define the idea in simple terms → give a concrete example → contrast with a related idea → explain why it matters or where it becomes difficult.",
        listOf("Fairness isn't treating everyone identically; it's giving everyone what they need to have the same chance. For example..."),
        listOf("Using the abstract word repeatedly without defining it." to "The listener may have a different meaning in mind."),
        "Philosophy discussions, interviews, essays and teaching.",
        "Abstract → concrete → contrast → significance.")

    val introConclusion = rule("intro-conclusion", "Introductions and conclusions", C1, THOUGHT_ORGANIZATION,
        "The introduction tells the listener what to expect; the conclusion tells them what to remember.",
        "Introduction: context + main claim + brief roadmap. Conclusion: restate the claim in new words, summarise the key reasons, and end with an implication, recommendation or question. Don't add new evidence in the conclusion.",
        listOf("Intro: Remote work is now normal for millions. I'll argue it benefits productivity, but only with clear boundaries — first..., then..."),
        listOf("Ending with 'That's all.'" to "End with the idea you want the listener to keep."),
        "Presentations, essays, reports and long explanations.",
        "Tell them what you'll say, say it, tell them what you said.")

    val qualification = rule("qualification", "Qualifying claims and handling uncertainty", C2, THOUGHT_ORGANIZATION,
        "Strong thinkers state the limits of their claims: when, where and how far something is true.",
        "Qualify scope (in most cases, for younger users), conditions (provided that, unless), certainty (likely, arguably) and concessions (admittedly, granted). Distinguish what is known from what is assumed.",
        listOf("Admittedly, the data covers only one country; nevertheless, the pattern is consistent with earlier studies."),
        listOf("Making an absolute claim from one example." to "One case can illustrate, not prove."),
        "Academic discussions, negotiations, debates, analysis.",
        "Ask: Is this always true? For whom? How do I know?")

    val synthesis = rule("synthesis", "Synthesizing viewpoints", C2, THOUGHT_ORGANIZATION,
        "Synthesis means combining several views into a new, more complete understanding — not just listing them.",
        "Identify common ground, explain the real point of disagreement, show what each view gets right, then propose a position that accounts for the evidence on both sides.",
        listOf("Both economists agree on the cause; they differ on timing. If both are partly right, the policy should be gradual rather than immediate."),
        listOf("Listing three opinions one after another with no link." to "That is a summary of positions, not a synthesis."),
        "Literature reviews, strategic decisions, advanced debates.",
        "Find where they agree, why they disagree, and what both miss.")

    val all = listOf(
        presentBe, presentSimple, sva, articles, anVsA, plural, pronouns, prepPlace, prepTime, questionsDo, negatives, thereIs, conjunctions,
        pastSimple, presentContinuous, stative, future, comparatives, uncountable, modals,
        presentPerfect, sinceFor, pastContinuous, firstConditional, passive, relative, reported, gerundInfinitive,
        conditionals23, passiveAdv, reportedQ, deduction, contrast, prepCollocations,
        inversion, cleft, participle, hedging, nominal,
        subjunctive, ellipsis, punctuation, register,
        wordOrder, sentenceBasics, subjectPredicate, objectComplement, expansion, compound, complex, natural, styleConcise, wordChoice,
        capitalization, endPunctuation,
        mainIdea, logicalOrder, peec, causeEffect, comparison, problemSolution, argument, summarizing, investigation, abstractExplain,
        introConclusion, qualification, synthesis,
    )
}
