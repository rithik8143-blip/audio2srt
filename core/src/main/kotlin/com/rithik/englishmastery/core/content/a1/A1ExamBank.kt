package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.content.anyOf
import com.rithik.englishmastery.core.content.minW
import com.rithik.englishmastery.core.content.sentences
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.MistakeCategory.*
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory

/**
 * A1 examination bank. These items never appear in lessons, so the A1 stage examination
 * measures whether the learner can apply A1 English to new sentences, not whether they remember answers.
 */
internal object A1ExamBank {

    private fun bank(prefix: String, skill: Skill, cat: MistakeCategory, rules: List<String>, block: Ex.() -> Unit): List<Exercise> {
        val ex = Ex("exam-a1-$prefix", skill, A1, cat, rules)
        ex.block()
        return ex.list
    }

    private val grammar = bank("gr", Skill.GRAMMAR, TENSES, listOf("present-simple")) {
        fill("My uncle ___ (own) a small shop.", "owns", why = "He + -s.", rules = listOf("sva"), cat = SUBJECT_VERB_AGREEMENT)
        fill("The twins ___ eight years old.", "are", why = "Plural → are.", rules = listOf("present-simple-be"))
        fill("I ___ not very hungry.", "am", why = "I + am.", rules = listOf("present-simple-be"))
        fill("___ your parents live in the city?", "Do", why = "Plural subject → Do.", rules = listOf("questions-do"), cat = QUESTIONS_NEGATIVES)
        fill("My grandmother ___ (not / use) a mobile phone.", "doesn't use", "does not use", why = "She → doesn't + base verb.", rules = listOf("negatives"), cat = QUESTIONS_NEGATIVES)
        fill("She waited for ___ hour at the station.", "an", why = "'Hour' starts with a vowel sound.", rules = listOf("an-vs-a"), cat = ARTICLES)
        fill("Can you close ___ door, please?", "the", why = "We both know which door → the.", rules = listOf("articles"), cat = ARTICLES)
        fill("We need three ___ (knife).", "knives", why = "knife → knives.", rules = listOf("plural-nouns"), cat = SINGULAR_PLURAL)
        fill("Five ___ (person) were in the lift.", "people", why = "person → people.", rules = listOf("plural-nouns"), cat = SINGULAR_PLURAL)
        fill("Please give ___ the keys. (I)", "me", why = "After a verb → me.", rules = listOf("object-pronouns"), cat = PRONOUNS)
        fill("Anita and ___ husband live in Delhi.", "her", why = "Belonging to Anita → her.", rules = listOf("pronouns"), cat = PRONOUNS)
        fill("The museum opens ___ ten o'clock.", "at", why = "Clock time → at.", rules = listOf("telling-time"), cat = PREPOSITIONS)
        fill("Our exam is ___ Thursday.", "on", why = "Days → on.", rules = listOf("telling-time"), cat = PREPOSITIONS)
        fill("I was born ___ 1998.", "in", why = "Years → in.", rules = listOf("prep-time"), cat = PREPOSITIONS)
        fill("The cat is sleeping ___ the sofa.", "on", why = "On a surface → on.", rules = listOf("prep-place"), cat = PREPOSITIONS)
        fill("There ___ a lot of people at the market today.", "are", why = "'People' is plural → are.", rules = listOf("there-is-are"), cat = SUBJECT_VERB_AGREEMENT)
        fill("There ___ a problem with my computer.", "is", why = "Singular → is.", rules = listOf("there-is-are"), cat = SUBJECT_VERB_AGREEMENT)
        fill("___ shoes in the window are very nice. (far)", "Those", why = "Plural and far → those.", rules = listOf("demonstratives"), cat = WORD_CHOICE)
        fill("This is my ___ (cousin) wedding photo.", "cousin's", why = "Owner + 's.", rules = listOf("possessive-s"), cat = PRONOUNS)
        fill("My neighbours ___ got a new car.", "have", why = "Plural → have got.", rules = listOf("have-got"), cat = SUBJECT_VERB_AGREEMENT)
        fill("My son can ___ (ride) a bike now.", "ride", why = "can + base verb.", rules = listOf("can-ability"), cat = MODALS)
        fill("I don't have ___ cash. Can I pay by card?", "any", why = "Negative → any.", rules = listOf("some-any"), cat = WORD_CHOICE)
        fill("We were very tired, but the children ___ full of energy.", "were", why = "Plural → were.", rules = listOf("was-were"))
        fill("___ the weather nice in Goa last week?", "Was", why = "The weather = it → Was.", rules = listOf("was-were"))
        fill("My brother hates ___ (get) up early.", "getting", why = "hate + -ing.", rules = listOf("like-ing"), cat = CLAUSES)
        fill("___ do you usually have lunch? — At one o'clock.", "When", "What time", why = "Time → When / What time.", rules = listOf("wh-questions"), cat = QUESTIONS_NEGATIVES)
        fill("___ is your favourite actor? — Mohanlal.", "Who", why = "Person → who.", rules = listOf("wh-questions"), cat = QUESTIONS_NEGATIVES)
        fix("My father drive a taxi.", "My father drives a taxi.", why = "He + -s.", rules = listOf("sva"), cat = SUBJECT_VERB_AGREEMENT)
        fix("They doesn't like spicy food.", "They don't like spicy food.", "They do not like spicy food.", why = "They → don't.", rules = listOf("negatives"), cat = QUESTIONS_NEGATIVES)
        fix("Does he works here?", "Does he work here?", why = "After does → base verb.", rules = listOf("questions-do"), cat = QUESTIONS_NEGATIVES)
        fix("She is teacher.", "She is a teacher.", why = "Jobs need a/an.", rules = listOf("articles"), cat = ARTICLES)
        fix("I have three childs.", "I have three children.", why = "child → children.", rules = listOf("plural-nouns"), cat = SINGULAR_PLURAL)
        fix("Him is my best friend.", "He is my best friend.", "He's my best friend.", why = "Subject pronoun → he.", rules = listOf("pronouns"), cat = PRONOUNS)
        fix("This bags are heavy.", "These bags are heavy.", why = "Plural → these.", rules = listOf("demonstratives"), cat = WORD_CHOICE)
        fix("He have got a cold.", "He has got a cold.", "He's got a cold.", why = "He → has got.", rules = listOf("have-got"), cat = SUBJECT_VERB_AGREEMENT)
        fix("I can to speak Tamil.", "I can speak Tamil.", why = "No 'to' after can.", rules = listOf("can-ability"), cat = MODALS)
        fix("We was at the beach yesterday.", "We were at the beach yesterday.", why = "We → were.", rules = listOf("was-were"))
        fix("I like play chess.", "I like playing chess.", "I like to play chess.", why = "like + -ing.", rules = listOf("like-ing"), cat = CLAUSES)
        fix("Where your sister works?", "Where does your sister work?", why = "Where + does + subject + base verb.", rules = listOf("wh-questions"), cat = QUESTIONS_NEGATIVES)
        fix("I go always to bed late.", "I always go to bed late.", why = "Frequency adverb before the main verb.", rules = listOf("adverbs-frequency"), cat = WORD_ORDER)
        fix("She has a car blue.", "She has a blue car.", why = "Adjective before the noun.", rules = listOf("adjectives"), cat = WORD_ORDER)
        mcq("Choose the correct sentence.", listOf("There aren't any chairs in the room.", "There isn't any chairs in the room.", "There aren't some chairs in the room."), 0, "Plural negative → there aren't any.", rules = listOf("there-is-are", "some-any"))
        mcq("Choose the correct sentence.", listOf("My mother is never late.", "My mother never is late.", "Never my mother is late."), 0, "After 'be' → is never.", rules = listOf("adverbs-frequency"), cat = WORD_ORDER)
        mcq("Choose the correct instruction.", listOf("Don't open the window.", "Not open the window.", "No open the window."), 0, "Negative instruction → Don't.", rules = listOf("imperatives"), cat = SENTENCE_STRUCTURE)
        mcq("It's 7:30. You say:", listOf("It's half past seven.", "It's half seven past.", "It's seven and half."), 0, "half past + hour.", rules = listOf("telling-time"), cat = PREPOSITIONS)
        mcq("Choose the correct question.", listOf("Can your brother swim?", "Does your brother can swim?", "Can your brother swims?"), 0, "Can + subject + base verb.", rules = listOf("can-ability"), cat = MODALS)
        mcq("Choose the correct sentence.", listOf("The children's books are upstairs.", "The childrens' books are upstairs.", "The children books are upstairs."), 0, "Irregular plural + 's.", rules = listOf("possessive-s"), cat = PRONOUNS)
        arrange("Were you at home last night?", rules = listOf("was-were"))
        arrange("She usually walks to work.", rules = listOf("adverbs-frequency"))
        arrange("How many brothers have you got?", rules = listOf("have-got"))
    }

    private val sentence = bank("sc", Skill.SENTENCE, SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order")) {
        arrange("My sister works in a big hospital.")
        arrange("We eat dinner at eight o'clock.")
        arrange("Do you want tea or coffee?", rules = listOf("conjunctions"))
        arrange("I stayed at home because I was ill.", rules = listOf("conjunctions"))
        arrange("They play football in the park on Saturdays.")
        fix("Like I very much this city.", "I like this city very much.", why = "Subject first; 'very much' at the end.", cat = WORD_ORDER, rules = listOf("word-order"))
        fix("My mother she is a doctor.", "My mother is a doctor.", why = "Don't repeat the subject.", rules = listOf("subject-predicate"))
        fix("He speak English very well.", "He speaks English very well.", why = "He + -s.", cat = SUBJECT_VERB_AGREEMENT, rules = listOf("sva"))
        fix("we live in chennai.", "We live in Chennai.", why = "Capitals: first word and place names.", cat = PUNCTUATION, rules = listOf("capitalization"))
        fix("I watch on Sundays films.", "I watch films on Sundays.", "On Sundays, I watch films.", why = "Object, then time.", cat = WORD_ORDER, rules = listOf("word-order"))
        fix("Is cold today the weather.", "The weather is cold today.", why = "Subject first: The weather is...", cat = WORD_ORDER, rules = listOf("word-order"))
        combine("I like my job. It is very tiring.", "I like my job, but it is very tiring.", "I like my job but it is very tiring.", why = "Contrast → but.", rules = listOf("conjunctions"))
        combine("The bus didn't come. I walked to school.", "The bus didn't come, so I walked to school.", "I walked to school because the bus didn't come.", "The bus didn't come so I walked to school.", why = "Result → so; reason → because.", rules = listOf("conjunctions"))
        combine("She can sing. She can dance.", "She can sing and dance.", "She can sing and she can dance.", why = "Similar ideas → and.", rules = listOf("conjunctions"))
        combine("We can go today. We can go tomorrow.", "We can go today or tomorrow.", "We can go today or we can go tomorrow.", why = "Choice → or.", rules = listOf("conjunctions"))
        transform("Make a question.", "Your friends are at the café.", "Are your friends at the café?", why = "Be first.", cat = QUESTIONS_NEGATIVES, rules = listOf("questions-do"))
        transform("Make it negative.", "I understand the question.", "I don't understand the question.", "I do not understand the question.", why = "don't + base verb.", cat = QUESTIONS_NEGATIVES, rules = listOf("negatives"))
        transform("Change to the past.", "The shops are closed.", "The shops were closed.", why = "are → were.", cat = TENSES, rules = listOf("was-were"))
        mcq("Which sentence is correct?", listOf("My friend Ali lives in Dubai.", "My friend Ali live in Dubai.", "Lives my friend Ali in Dubai."), 0, "Subject + verb with -s.", rules = listOf("sva"))
        mcq("Which sentence is correct?", listOf("What time does the train leave?", "What time the train leaves?", "What time does the train leaves?"), 0, "What time + does + subject + base verb.", rules = listOf("questions-do"))
        free("Write a sentence about your job or your studies: what, where and when.", "I study engineering at a college in Guntur from Monday to Friday.", minW(7))
        free("Write one sentence with 'because' about something you like.", "I like the rainy season because the weather is cool.", anyOf("Uses because", "because"), minW(7))
        free("Write two sentences about your best friend.", "My best friend is Raju. He is funny and he works in a bank.", sentences(2), minW(9))
    }

    private val vocabulary = bank("vo", Skill.VOCABULARY, VOCABULARY, emptyList()) {
        fill("I'm thirsty. Can I have a glass of ___?", "water", why = "You drink water when you are thirsty.")
        fill("It's very cold. Put on your ___.", "jacket", "coat", "sweater", why = "Warm clothes for cold weather.")
        fill("My mother's brother is my ___.", "uncle", why = "Your parent's brother → uncle.")
        fill("I can't see the board. I need my ___.", "glasses", why = "Glasses help you see.")
        fill("The opposite of 'cheap' is ___.", "expensive", why = "cheap ↔ expensive.")
        fill("The opposite of 'early' is ___.", "late", why = "early ↔ late.")
        fill("We buy medicine at a ___.", "pharmacy", "chemist", why = "A shop that sells medicine.")
        fill("Sunday comes after ___.", "Saturday", why = "Days of the week.")
        fill("I wash my hair with ___.", "shampoo", why = "Shampoo is for hair.")
        fill("A ___ works in a hospital and helps doctors.", "nurse", why = "A nurse cares for patients.")
        fill("You can borrow books from a ___.", "library", why = "A library lends books.")
        fill("Turn ___ the light, please. It's dark.", "on", why = "turn on = start a light or machine.")
        mcq("What does 'tired' mean?", listOf("needing rest or sleep", "very happy", "very hungry"), 0, "tired = needing rest.")
        mcq("Which word is a fruit?", listOf("mango", "carrot", "onion"), 0, "A mango is a fruit.")
        mcq("Which word is a room in a house?", listOf("kitchen", "garden", "street"), 0, "A kitchen is a room.")
        mcq("Which one do you use to cut bread?", listOf("a knife", "a spoon", "a cup"), 0, "You cut with a knife.")
        mcq("Your 'boss' is:", listOf("the person you work for", "your neighbour", "a customer"), 0, "Boss = manager at work.")
        mcq("Which word means the same as 'big'?", listOf("large", "short", "quiet"), 0, "big = large.")
        mcq("What is the opposite of 'open'?", listOf("closed", "empty", "full"), 0, "open ↔ closed.")
        mcq("'I'm hungry' means:", listOf("I want to eat.", "I want to sleep.", "I want to drink."), 0, "hungry = wanting food.")
        mcq("Which is the correct collocation?", listOf("take a photo", "make a photo", "do a photo"), 0, "We say 'take a photo'.")
        mcq("Which is the correct collocation?", listOf("do homework", "make homework", "take homework"), 0, "We say 'do homework'.")
        mcq("Which word is a job?", listOf("plumber", "pillow", "pocket"), 0, "A plumber fixes pipes.")
        mcq("What do you wear on your feet?", listOf("shoes", "gloves", "a hat"), 0, "Shoes go on your feet.")
        mcq("Which word describes the weather?", listOf("cloudy", "hungry", "angry"), 0, "Cloudy describes the sky.")
        mcq("Where do you catch a train?", listOf("at the station", "at the pharmacy", "at the bakery"), 0, "Trains stop at stations.")
    }

    private val organizing = bank("ot", Skill.ORGANIZING, THOUGHT_ORGANIZATION, listOf("main-idea", "logical-order")) {
        order("Put the story in order.", listOf("Last Sunday, I went to the market.", "First, I bought some vegetables.", "Then I met an old friend.", "Finally, we had tea together."), "Time order: first, then, finally.")
        order("Put the introduction in order.", listOf("Hi, my name is Sunil.", "I'm from Nellore.", "I work as an electrician.", "In my free time, I play volleyball."), "Name, place, job, interest.")
        order("Put the message in order.", listOf("Hi Rekha, I can't come to class tomorrow.", "I have a family function in Tirupati.", "Can you share the notes with me?", "Thanks!"), "Reason, detail, request, ending.")
        order("Put the instructions in order.", listOf("First, switch on the computer.", "Then type your password.", "After that, open the email app.", "Finally, click 'Send'."), "Follow the order of the actions.")
        mcq("Which sentence does NOT belong in a text about your morning routine?", listOf("My cousin lives in Canada.", "I get up at six.", "I have breakfast at seven."), 0, "Stay on one main idea.", rules = listOf("main-idea"))
        mcq("What is the main idea? 'I love my town. It is quiet and green. The people are friendly. There is a beautiful lake.'", listOf("The writer loves their town.", "The lake is beautiful.", "The people are friendly."), 0, "The first sentence gives the main idea; the rest are details.", rules = listOf("main-idea"))
        mcq("Which word shows the last step?", listOf("Finally", "First", "Then"), 0, "Finally = the last step.", rules = listOf("logical-order"))
        mcq("Which sentence gives a reason?", listOf("I'm learning English because I want to study abroad.", "I'm learning English.", "English is a language."), 0, "because + reason.", rules = listOf("main-idea", "conjunctions"))
        paragraph("Describe your weekend in four sentences. Use first, then and finally.", "First, I clean my room on Saturday morning. Then I visit my grandparents. In the evening, I watch a film. Finally, on Sunday, I rest and read.",
            anyOf("Uses first", "first"), anyOf("Uses finally", "finally"), sentences(4))
        paragraph("Write a short message to your teacher: you are ill and can't come today.", "Dear Mrs Rao, I'm sorry, but I can't come to class today. I have a fever. I will do the homework at home.",
            sentences(3), minW(15))
    }

    val items: List<Exercise> = grammar + sentence + vocabulary + organizing + A1ExamBank2.items

    private fun exam(id: String, title: String, kind: String, topic: TopicCategory, text: String, questions: String): ReadingPassage {
        val pid = "exam-a1-rd-$id"
        val ex = Ex(pid, Skill.READING, A1, READING, emptyList(), topic)
        questions.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() }.forEach { line ->
            val p = line.split("|").map { it.trim() }
            require(p.size == 5) { "$pid: bad question line: $line" }
            ex.mcq(p[0], listOf(p[1], p[2], p[3]), 0, p[4])
        }
        return ReadingPassage(pid, A1, title, kind, topic, text.trimIndent().trim(), ex.list)
    }

    val readings: List<ReadingPassage> = listOf(
        exam("cafe", "The New Café", "Short story", TopicCategory.EVERYDAY, """
            There is a new café on my street. It opened two weeks ago. The owner is a young woman called Nisha.
            The café is small, with only six tables, but it is always busy. Nisha makes very good coffee and fresh cakes.
            I go there every morning before work. I usually have a coffee and a piece of banana cake.
            On Fridays, there is live music in the evening. Last Friday, my friends and I listened to a guitar player. It was a lovely evening.
        """, """
            When did the café open?|Two weeks ago|Two months ago|Last Friday|'It opened two weeks ago.'
            How many tables are there?|Six|Two|Ten|'with only six tables'
            What does the writer usually eat there?|Banana cake|A sandwich|Chocolate cake|'a piece of banana cake'
            What happens on Fridays?|There is live music.|The café is closed.|Cakes are free.|'On Fridays, there is live music in the evening.'
            How did the writer feel about last Friday?|They enjoyed it.|They were bored.|They were angry.|'It was a lovely evening.'
        """),
        exam("notice", "Office Notice", "Notice", TopicCategory.PROFESSIONAL, """
            NOTICE TO ALL STAFF
            The lift will not work on Monday and Tuesday next week. Engineers are going to repair it.
            Please use the stairs on these days. If you have a problem with stairs, please tell Ramesh at the front desk, and you can work from the ground-floor meeting room.
            The canteen on the fourth floor will be open as usual.
            Thank you for your patience.
        """, """
            Why will the lift not work?|Engineers are going to repair it.|There is no electricity.|The office is closed.|'Engineers are going to repair it.'
            When will the lift not work?|Monday and Tuesday|All next week|Only on Monday|'on Monday and Tuesday next week'
            What should people use?|The stairs|The canteen|The front desk|'Please use the stairs on these days.'
            Who should you tell if you can't use stairs?|Ramesh|The engineers|The canteen staff|'please tell Ramesh at the front desk'
            Is the canteen open?|Yes, as usual.|No, it is closed.|Only on Tuesday.|'The canteen... will be open as usual.'
        """),
        exam("sister", "My Sister's Job", "Description", TopicCategory.SOCIAL, """
            My sister Revathi is a vet. She looks after sick animals. She works in a big animal hospital in Hyderabad.
            She starts work at eight and finishes at five, but sometimes she works at night when there is an emergency.
            Most of her patients are dogs and cats, but last month a farmer brought a cow to the hospital!
            Revathi loves animals. At home, she has two dogs and a parrot. The parrot can say her name.
        """, """
            What is Revathi's job?|She is a vet.|She is a farmer.|She is a nurse.|'My sister Revathi is a vet.'
            When does she work at night?|When there is an emergency|Every Friday|Never|'sometimes she works at night when there is an emergency'
            What was unusual last month?|A farmer brought a cow.|A dog bit her.|She was ill.|'last month a farmer brought a cow to the hospital'
            What pets does Revathi have?|Two dogs and a parrot|Two cats|A cow and a dog|'she has two dogs and a parrot'
            What can the parrot do?|Say her name|Sing songs|Open doors|'The parrot can say her name.'
        """),
        exam("trip", "A Weekend Trip", "Email", TopicCategory.SOCIAL, """
            Hi Deepa,
            Thank you for inviting me to Ooty! I'd love to come.
            I can take the bus on Friday evening. It arrives at seven on Saturday morning. Can you meet me at the bus station?
            I don't have a warm jacket. Is it very cold in Ooty now? Maybe I can borrow one from you.
            I'll bring some sweets from my mother's kitchen. See you soon!
            Love,
            Kavitha
        """, """
            Why is Kavitha writing?|To accept an invitation to Ooty|To invite Deepa to her house|To say she can't come|'Thank you for inviting me to Ooty! I'd love to come.'
            How will Kavitha travel?|By bus|By train|By car|'I can take the bus on Friday evening.'
            What does she ask Deepa to do?|Meet her at the bus station|Buy her a ticket|Cook dinner|'Can you meet me at the bus station?'
            What doesn't Kavitha have?|A warm jacket|A bag|Any money|'I don't have a warm jacket.'
            What will Kavitha bring?|Sweets from her mother's kitchen|A jacket|Flowers|'I'll bring some sweets from my mother's kitchen.'
        """),
    )
}
