package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.anyOf
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.content.minW
import com.rithik.englishmastery.core.content.sentences
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/** Extra A1 steps for Sentence Construction (Module A) and Thought Organization (Module B). */
internal object A1Lessons {
    private val S = Module.SENTENCE_CONSTRUCTION
    private val O = Module.ORGANIZING_THOUGHTS

    val sentence: List<Lesson> = listOf(
        lesson("sc-a1-questions", S, A1, 4, "Making questions", "Yes/no questions and wh- questions, step by step",
            listOf("questions-do", "wh-questions")) {
            section("Two kinds of questions", """
                Yes/no questions start with a helping verb: Are you...? Do you...? Can you...?
                Information questions start with a question word: Where do you...? What is...?
            """, "Are you a student?", "Do you like tea?", "Where do you work?", "✗ You like tea? | In writing, add 'do': Do you like tea?")
            section("The question pattern", "Question word + helping verb + subject + main verb. With 'be', move the verb before the subject.",
                "What does your sister do?", "Where is the bus stop?", "✗ Where the bus stop is? | Be comes before the subject.")
            exercises(MistakeCategory.QUESTIONS_NEGATIVES, listOf("questions-do", "wh-questions")) {
                transform("Make a yes/no question.", "You live near here.", "Do you live near here?", why = "Do + you + base verb?")
                transform("Make a yes/no question.", "She is your teacher.", "Is she your teacher?", why = "Be first: Is she...?")
                transform("Make a yes/no question.", "They can swim.", "Can they swim?", why = "Can first: Can they...?")
                transform("Make a yes/no question.", "Your brother works at night.", "Does your brother work at night?", why = "Does + subject + base verb.")
                arrange("What time do you get up?")
                arrange("Where does your mother work?")
                arrange("Is the shop open today?")
                fix("Where you are from?", "Where are you from?", why = "Be comes before the subject.")
                fix("What your name is?", "What is your name?", "What's your name?", why = "What + is + subject?")
                fix("Do she like music?", "Does she like music?", why = "She → does.")
                mcq("Choose the correct question.", listOf("How many sisters do you have?", "How many sisters you have?", "How many sisters have you do?"), 0, "How many + noun + do + you + have?")
                free("Write two questions you would ask a new colleague.", "Where do you live? How long have you worked here?", sentences(2), minW(6))
            }
        },
        lesson("sc-a1-negatives", S, A1, 5, "Negative sentences", "Saying no: not, don't, doesn't, can't", listOf("negatives")) {
            section("Three ways to say no", """
                With be: add not (I am not tired / She isn't here).
                With other verbs: add don't or doesn't before the base verb (I don't eat meat / He doesn't drive).
                With can: can't (We can't come).
            """, "I'm not hungry.", "She doesn't work on Sundays.", "We can't find the key.", "✗ He not like coffee. | Add 'doesn't': He doesn't like coffee.")
            section("One negative is enough", "English normally uses only one negative word in a clause.",
                "I don't have any money.", "✗ I don't have no money. | Two negatives: use 'any'.")
            exercises(MistakeCategory.QUESTIONS_NEGATIVES, listOf("negatives")) {
                transform("Make it negative.", "I am hungry.", "I am not hungry.", "I'm not hungry.", why = "am → am not.")
                transform("Make it negative.", "He likes football.", "He doesn't like football.", "He does not like football.", why = "doesn't + base verb.")
                transform("Make it negative.", "They live in Pune.", "They don't live in Pune.", "They do not live in Pune.", why = "don't + base verb.")
                transform("Make it negative.", "We can come tomorrow.", "We can't come tomorrow.", "We cannot come tomorrow.", why = "can → can't.")
                transform("Make it negative.", "The shop is open.", "The shop isn't open.", "The shop is not open.", why = "is → isn't.")
                fix("She not work here.", "She doesn't work here.", "She does not work here.", why = "Add doesn't.")
                fix("I don't have no time.", "I don't have any time.", "I have no time.", why = "Only one negative.")
                fix("He don't eat fish.", "He doesn't eat fish.", "He does not eat fish.", why = "He → doesn't.")
                arrange("My father doesn't drink coffee.")
                arrange("We aren't ready yet.")
                free("Write two things you don't do at the weekend.", "I don't work at the weekend. I don't get up early.",
                    anyOf("Uses a negative", "don't", "do not", "not", "never", "can't"), sentences(2))
            }
        },
        lesson("sc-a1-and-but", S, A1, 6, "Joining with and, but, or", "Two short sentences become one better sentence", listOf("conjunctions")) {
            section("Three joining words", """
                and adds a similar idea. but shows a contrast. or gives a choice.
                Put a comma before 'but' when both parts are full sentences.
            """, "I like tea and coffee.", "The flat is small, but it is cheap.", "Do you want rice or chapati?")
            section("Don't repeat what you don't need", "When the subject is the same, you can drop it after 'and' or 'but'.",
                "She cooks and cleans.", "He is tired but happy.")
            exercises(MistakeCategory.CLAUSES, listOf("conjunctions")) {
                combine("I have a brother. I have a sister.", "I have a brother and a sister.", "I have a brother and I have a sister.", why = "Similar ideas → and.")
                combine("The car is old. It is reliable.", "The car is old, but it is reliable.", "The car is old but reliable.", "The car is old but it is reliable.", why = "Contrast → but.")
                combine("We can take the bus. We can walk.", "We can take the bus or walk.", "We can take the bus or we can walk.", why = "Choice → or.")
                combine("She sings. She plays the guitar.", "She sings and plays the guitar.", "She sings and she plays the guitar.", why = "Same subject → and.")
                combine("I like the job. The pay is low.", "I like the job, but the pay is low.", "I like the job but the pay is low.", why = "Contrast → but.")
                fill("Would you like tea ___ coffee?", "or", why = "A choice → or.")
                fill("The hotel was cheap ___ clean.", "and", why = "Two positive ideas → and.")
                fill("The test was hard, ___ I passed.", "but", why = "Contrast → but.")
                mcq("Choose the best word: 'He's rich, ___ he isn't happy.'", listOf("but", "and", "or"), 0, "Contrast → but.")
                free("Write one sentence about your town with 'but'.", "My town is small, but it has a beautiful lake.", anyOf("Uses but", "but"), minW(6))
            }
        },
        lesson("sc-a1-because-so", S, A1, 7, "because and so", "Give a reason, show a result", listOf("conjunctions")) {
            section("Reason and result", """
                because + reason: I stayed at home because I was ill.
                so + result: I was ill, so I stayed at home.
                The same two facts, joined in two different ways.
            """, "I'm hungry because I didn't eat lunch.", "I didn't eat lunch, so I'm hungry.", "✗ I was ill, because I stayed at home. | The reason is 'I was ill'.")
            exercises(MistakeCategory.CLAUSES, listOf("conjunctions")) {
                combine("I was tired. I went to bed early.", "I was tired, so I went to bed early.", "I went to bed early because I was tired.", "I was tired so I went to bed early.", why = "Result → so; reason → because.")
                combine("It was raining. We stayed inside.", "It was raining, so we stayed inside.", "We stayed inside because it was raining.", "It was raining so we stayed inside.", why = "Result → so; reason → because.")
                combine("She studies hard. She wants a good job.", "She studies hard because she wants a good job.", why = "Reason → because.")
                combine("The shop was closed. I went home.", "The shop was closed, so I went home.", "I went home because the shop was closed.", "The shop was closed so I went home.", why = "Result → so.")
                fill("I'm learning English ___ I want to travel.", "because", why = "Reason → because.")
                fill("The bus was late, ___ I took a taxi.", "so", why = "Result → so.")
                fill("He is happy ___ he passed the exam.", "because", why = "Reason → because.")
                mcq("Which sentence is logical?", listOf("I was thirsty, so I drank some water.", "I drank some water, so I was thirsty.", "I was thirsty because I drank some water."), 0, "Thirst is the reason; drinking is the result.")
                free("Why are you learning English? Write one sentence with 'because'.", "I am learning English because I want a better job.", anyOf("Uses because", "because"), minW(7))
                free("Write one sentence about yesterday with 'so'.", "I was very busy yesterday, so I didn't call my friend.", anyOf("Uses so", "so"), minW(7))
            }
        },
        lesson("sc-a1-describe", S, A1, 8, "Describing things", "Adjectives, very, and the right word order", listOf("adjectives", "word-order")) {
            section("Where adjectives go", "An adjective goes before a noun (a quiet street) or after be (The street is quiet). Very and really go before the adjective.",
                "We live on a quiet street.", "The food is really good.", "✗ a street quiet | Adjective first.")
            section("Make your sentences richer", "Add one adjective to make a simple sentence clearer.",
                "I have a car. → I have a small red car.", "She lives in a house. → She lives in an old house.")
            exercises(MistakeCategory.WORD_ORDER, listOf("adjectives", "word-order")) {
                arrange("He has a very old bike.")
                arrange("They live in a big white house.")
                arrange("The weather is really nice today.")
                fix("I bought a dress new.", "I bought a new dress.", why = "Adjective before the noun.")
                fix("These are expensives shoes.", "These are expensive shoes.", why = "Adjectives never take -s.")
                transform("Add the adjective 'friendly'.", "My neighbours are people.", "My neighbours are friendly people.", why = "Adjective before the noun.")
                transform("Join the sentences.", "I have a bag. It is black.", "I have a black bag.", why = "Adjective before the noun.")
                expand("I have a phone.", "I have a new black phone with a big screen.", minW(7))
                describe("Describe your favourite food in one or two sentences.", "My favourite food is biryani. It is hot and spicy, and it smells wonderful.", minW(8))
            }
        },
        lesson("sc-a1-place-time", S, A1, 9, "Adding place and time", "Who + does what + where + when", listOf("word-order", "prep-place", "prep-time")) {
            section("The usual order", "Subject → verb → object → place → time. Place usually comes before time.",
                "I meet my friends at the café on Fridays.", "She works in a hospital at night.", "✗ I meet on Fridays my friends. | Object before time.")
            section("Time at the start", "You can also put the time at the start for emphasis.",
                "On Fridays, I meet my friends at the café.", "Every morning, he walks to work.")
            exercises(MistakeCategory.WORD_ORDER, listOf("word-order", "prep-place", "prep-time")) {
                arrange("We play cricket in the park on Sundays.")
                arrange("I have lunch at my desk every day.")
                arrange("She goes to the gym after work.")
                fix("I watch every evening TV.", "I watch TV every evening.", "Every evening, I watch TV.", why = "Object, then time.")
                fix("We go on Saturday to the market.", "We go to the market on Saturday.", "On Saturday, we go to the market.", why = "Place before time.")
                expand("I read.", "I read in bed every night.", minW(5))
                expand("She works.", "She works in a bank in the city centre.", minW(6))
                free("Write a sentence: what you do, where, and when.", "I study English at home every evening.", minW(6))
            }
        },
        lesson("sc-a1-punctuation", S, A1, 10, "Capitals and punctuation", "Start right, end right", listOf("capitalization", "end-punctuation")) {
            section("Capital letters", "Use a capital letter for the first word of a sentence, for I, and for names of people, places, days, months and languages.",
                "On Monday, I start my new job in Delhi.", "My friend Ali speaks Hindi and English.", "✗ i live in mumbai. | I and Mumbai need capitals.")
            section("End punctuation", "A statement ends with a full stop. A question ends with a question mark. Strong feelings can end with an exclamation mark.",
                "I'm from Kerala.", "Where are you from?", "What a beautiful day!")
            exercises(MistakeCategory.PUNCTUATION, listOf("capitalization", "end-punctuation")) {
                fix("my birthday is in april.", "My birthday is in April.", why = "First word and months need capitals.")
                fix("we visited goa on sunday.", "We visited Goa on Sunday.", why = "First word, places and days need capitals.")
                fix("my brother and i speak telugu.", "My brother and I speak Telugu.", why = "I and languages need capitals.")
                mcq("Which sentence is correct?", listOf("Where do you live?", "where do you live?", "Where do you live."), 0, "Capital at the start, question mark at the end.")
                mcq("Which sentence is correct?", listOf("I met Anil in London in June.", "I met anil in London in june.", "i met Anil in london in June."), 0, "Names, places and months need capitals.")
                free("Write a sentence with a person's name, a city and a day.", "On Tuesday, Ravi is flying to Kolkata.", minW(5))
            }
        },
        lesson("sc-a1-past", S, A1, 11, "Simple sentences about the past", "was, were and a few common past verbs", listOf("was-were")) {
            section("Was and were", "I/he/she/it was. You/we/they were.",
                "I was at home last night.", "They were very kind.", "✗ We was late. | We were late.")
            section("Common past verbs", "Many everyday verbs add -ed (walked, played, watched). Some are irregular: go → went, eat → ate, see → saw, have → had.",
                "Yesterday I went to the market.", "We had dinner at eight.", "She watched a film last night.")
            exercises(MistakeCategory.TENSES, listOf("was-were")) {
                fill("We ___ at the cinema last night.", "were", why = "We → were.")
                fill("Yesterday I ___ (go) to the bank.", "went", why = "go → went.")
                fill("She ___ (watch) TV after dinner.", "watched", why = "Regular verb + -ed.")
                fill("We ___ (have) pizza for lunch.", "had", why = "have → had.")
                fix("They was very happy.", "They were very happy.", why = "They → were.")
                fix("Yesterday I go to work by bus.", "Yesterday I went to work by bus.", why = "Past time → past verb: went.")
                transform("Change to the past.", "I eat breakfast at seven.", "I ate breakfast at seven.", why = "eat → ate.")
                transform("Change to the past.", "We play cricket.", "We played cricket.", why = "Regular verb + -ed.")
                arrange("Where were you last Sunday?")
                free("Write two sentences about what you did yesterday.", "Yesterday I worked until six. Then I cooked dinner with my sister.", sentences(2), minW(8))
            }
        },
    )

    val organizing: List<Lesson> = listOf(
        lesson("ot-a1-introduce", O, A1, 3, "Introducing yourself", "Name → where from → what you do → one interest", listOf("main-idea", "logical-order")) {
            section("A simple plan", """
                A good self-introduction has a clear order:
                1. Your name. 2. Where you are from or where you live. 3. What you do. 4. Something you like.
            """, "Hello, my name is Kiran. | Name", "I'm from Warangal, but I live in Hyderabad now. | Place",
                "I work as a nurse. | Job", "In my free time, I like cooking. | Interest")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("main-idea", "logical-order")) {
                order("Put the introduction in a logical order.", listOf("Hi, I'm Meera.", "I'm from Chennai.", "I'm a software engineer.", "In my free time, I love reading."),
                    "Name, place, job, interest.")
                order("Put the introduction in a logical order.", listOf("Good morning, everyone. My name is Arif.", "I joined the sales team last week.", "Before this, I worked in a bank for three years.", "I'm happy to be here, and I look forward to working with you."),
                    "Greeting and name, new role, background, friendly ending.")
                mcq("Which sentence is the best first sentence?", listOf("Hello, my name is Sana.", "I like music.", "And I work in a shop."), 0, "Start with your name.")
                paragraph("Write a short introduction of yourself (4 sentences).", "Hello, my name is Ravi. I'm from Guntur, but I live in Vijayawada now. I work in a bank. In my free time, I like playing cricket.",
                    sentences(4), minW(20))
            }
        },
        lesson("ot-a1-sequence", O, A1, 4, "First, then, finally", "Tell simple steps and events in order", listOf("logical-order")) {
            section("Order words", "Use first, then, after that and finally to show the order of actions.",
                "First, I wash my face.", "Then I have breakfast.", "After that, I take the bus.", "Finally, I arrive at work.")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order")) {
                order("Put the morning routine in order.", listOf("First, I get up at six.", "Then I have a shower.", "After that, I eat breakfast.", "Finally, I leave for work."),
                    "Follow the order words: first, then, after that, finally.")
                order("Put the steps for making a sandwich in order.", listOf("First, take two slices of bread.", "Then put butter on the bread.", "After that, add cheese and tomato.", "Finally, put the slices together."),
                    "Follow the order of the actions.")
                fill("___, boil the water. Then add the rice.", "First", why = "The first step → First.")
                fill("First, I cooked dinner. ___ I washed the dishes.", "Then", "After that", why = "The next step → Then / After that.")
                paragraph("Describe your evening routine in four steps. Use first, then, after that and finally.", "First, I come home at six. Then I have tea. After that, I help my son with his homework. Finally, I watch the news.",
                    anyOf("Uses first", "first"), anyOf("Uses finally", "finally"), sentences(4))
            }
        },
        lesson("ot-a1-describe", O, A1, 5, "Describing a person or a place", "Start general, then give three details", listOf("main-idea")) {
            section("General → details", """
                Begin with one sentence that says who or what it is. Then add details: what it looks like, what it does or has, and how you feel about it.
            """, "My grandmother is a wonderful person. | General", "She is small, with long grey hair. | Looks", "She tells funny stories. | Does", "I love visiting her. | Feeling")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("main-idea")) {
                order("Put the description in a logical order.", listOf("My favourite place is the beach near my town.", "The sand is white and the water is clear.", "There are small cafés and boats.", "I go there when I want to relax."),
                    "General sentence, looks, what is there, feeling.")
                mcq("Which sentence does NOT belong in a description of a park?", listOf("My cousin bought a new phone.", "There are tall trees and a small lake.", "Children play there every evening."), 0, "Stay on one main idea: the park.")
                paragraph("Describe a friend in four sentences: who, looks, personality, why you like them.", "My best friend is Sita. She is tall and has short hair. She is funny and very kind. I like her because she always helps me.",
                    sentences(4), minW(20))
                paragraph("Describe your home in four sentences.", "I live in a small flat in Guntur. It has two bedrooms and a balcony. The kitchen is bright and modern. I like my home because it is quiet.",
                    sentences(4), minW(20))
            }
        },
        lesson("ot-a1-message", O, A1, 6, "Writing a short message", "Why you are writing → details → what you need", listOf("main-idea")) {
            section("Three parts of a good message", """
                1. Say why you are writing. 2. Give the important details (when, where, what). 3. Say what you need, or end politely.
            """, "Hi Raj, I can't come to the meeting today. | Reason", "I have a doctor's appointment at three. | Detail", "Can you send me the notes, please? Thanks! | Request")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("main-idea")) {
                order("Put the message in a logical order.", listOf("Hi Anu, I'm going to be late tonight.", "My train is twenty minutes late.", "Please start dinner without me.", "See you soon!"),
                    "Reason, detail, request, ending.")
                order("Put the message in a logical order.", listOf("Dear Mrs Joshi, I'd like to book an appointment.", "I'm free on Tuesday or Wednesday afternoon.", "Please let me know a good time.", "Thank you, Priya"),
                    "Purpose, details, request, polite ending.")
                mcq("Which is the best first sentence for a message to a colleague?", listOf("Hi Sam, I need some help with the report.", "The report is long.", "Thanks a lot!"), 0, "Say why you are writing first.")
                paragraph("Write a message to a friend: you can't meet on Saturday. Give a reason and suggest another day.", "Hi Tara, I'm sorry, but I can't meet on Saturday. My cousin is visiting. Are you free on Sunday afternoon?",
                    anyOf("Suggests another day", "sunday", "monday", "tuesday", "wednesday", "thursday", "friday", "next week", "tomorrow"), sentences(3))
            }
        },
    )
}
