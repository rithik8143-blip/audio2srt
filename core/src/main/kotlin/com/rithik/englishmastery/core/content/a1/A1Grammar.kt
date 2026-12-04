package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.content.anyOf
import com.rithik.englishmastery.core.content.grammarLesson
import com.rithik.englishmastery.core.content.minW
import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.content.sentences
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A1 grammar: 12 more topics (25 in total at A1) and extra practice for the original A1 lessons. */
internal object A1Grammar {

    // ------------------------------------------------------------------ new rules

    val demonstratives = rule("demonstratives", "This, that, these, those", A1, WORD_CHOICE,
        "Use this/these for things near you and that/those for things further away.",
        "this + singular (this book), these + plural (these books) — near. that + singular (that car), those + plural (those cars) — far. They can also stand alone: This is my brother.",
        listOf("This is my phone.", "These shoes are new.", "Look at that house!", "Those people are my neighbours."),
        listOf("This shoes are new." to "'Shoes' is plural: these shoes.", "Those car is red." to "'Car' is singular: that car."),
        "Pointing at things in shops, introducing people, talking about photos.",
        "This/these = here. That/those = there. The -s words go with -s nouns.")

    val possessiveS = rule("possessive-s", "Possessive 's", A1, PRONOUNS,
        "Add 's to a person to show that something belongs to them.",
        "Person + 's + thing: Anita's bag, my brother's car. Plural nouns ending in -s add only an apostrophe: my parents' house. Irregular plurals add 's: the children's room.",
        listOf("This is Ravi's book.", "My sister's name is Meera.", "My parents' house is near the sea.", "The children's toys are on the floor."),
        listOf("The car of my father is old." to "More natural: My father's car is old.", "This is Anita book." to "Add 's: Anita's book."),
        "Talking about family, belongings and whose things are whose.",
        "Owner first, then 's, then the thing.")

    val haveGot = rule("have-got", "Have / has got", A1, SUBJECT_VERB_AGREEMENT,
        "'Have got' means 'have' for possession, family and illnesses. It is very common in British English.",
        "I/you/we/they have got (I've got). He/she/it has got (she's got). Negative: haven't got / hasn't got. Question: Have you got...? Has she got...?",
        listOf("I've got two sisters.", "She has got a new bike.", "Have you got a pen?", "He hasn't got a car."),
        listOf("She have got a dog." to "With she: has got.", "Do you have got a pen?" to "Use 'Have you got...?' or 'Do you have...?', not both."),
        "Talking about family, things you own, and how you feel (I've got a headache).",
        "He/she/it → has got. Everyone else → have got.")

    val canAbility = rule("can-ability", "Can and can't for ability", A1, MODALS,
        "Use 'can' to say you are able to do something and 'can't' to say you are not.",
        "Subject + can/can't + base verb. The same form for everyone: I can, she can. Question: Can you swim? Short answers: Yes, I can. / No, I can't.",
        listOf("I can swim.", "She can speak three languages.", "My brother can't drive.", "Can you cook?"),
        listOf("She cans play the guitar." to "'Can' never takes -s.", "I can to swim." to "No 'to' after can.", "He can speaks English." to "Base verb after can: he can speak."),
        "Talking about skills at interviews, asking for help, describing what people are able to do.",
        "Can + base verb. Nothing changes for he, she or it.")

    val imperatives = rule("imperatives", "Imperatives: giving instructions", A1, SENTENCE_STRUCTURE,
        "Use the base verb, with no subject, to tell someone what to do.",
        "Base verb + rest: Open the window. Negative: Don't + base verb: Don't run. Add 'please' to be polite.",
        listOf("Sit down, please.", "Turn left at the bank.", "Don't touch that!", "Please close the door."),
        listOf("You open the window please." to "Instructions usually have no subject: Open the window, please.", "Not run!" to "Negative instructions use don't: Don't run!"),
        "Directions, recipes, instructions at work, signs and warnings.",
        "Start with the verb. To stop someone, start with Don't.")

    val frequency = rule("adverbs-frequency", "Adverbs of frequency", A1, WORD_ORDER,
        "Words like always, usually, often, sometimes and never say how often something happens.",
        "Put them before the main verb (I always walk), but after the verb 'be' (She is always late). 'Sometimes' can also go at the start. Order: always > usually > often > sometimes > rarely > never.",
        listOf("I always drink tea in the morning.", "She is never late.", "We often eat out on Fridays.", "Sometimes I take the bus."),
        listOf("I drink always tea." to "Frequency adverb before the main verb: I always drink tea.", "She never is late." to "After 'be': She is never late.", "I don't never eat meat." to "'Never' is already negative: I never eat meat."),
        "Describing routines and habits.",
        "Before the action verb, after am/is/are.")

    val likeIng = rule("like-ing", "Like, love, hate + -ing", A1, CLAUSES,
        "After like, love, enjoy and hate, use the -ing form of a verb to talk about activities.",
        "like/love/hate/enjoy + verb-ing: I like swimming. She loves cooking. 'Would like' is different: it is followed by 'to': I would like to go.",
        listOf("I like reading.", "She loves dancing.", "They hate waiting.", "I'd like to go home."),
        listOf("I like swim." to "Use -ing: I like swimming.", "I would like going." to "'Would like' + to: I would like to go."),
        "Talking about hobbies and preferences.",
        "Like/love/hate + -ing. Would like + to.")

    val whQuestions = rule("wh-questions", "Wh- questions", A1, QUESTIONS_NEGATIVES,
        "Question words ask for information: what, where, when, who, why, how, which.",
        "Question word + do/does/did + subject + base verb? (Where do you live?) With be: question word + be + subject? (Where is the station?). 'Who' as the subject needs no do: Who lives here?",
        listOf("Where do you work?", "What time is it?", "Why are you sad?", "How do you spell your name?"),
        listOf("Where you live?" to "Add the helping verb: Where do you live?", "What she wants?" to "Use does: What does she want?"),
        "Asking for directions, prices, times and personal information.",
        "Question word, helping verb, subject, verb.")

    val someAny = rule("some-any", "Some and any", A1, WORD_CHOICE,
        "Use 'some' and 'any' for an amount that is not exact.",
        "some: in positive sentences and offers (I have some money. Would you like some tea?). any: in negatives and most questions (I don't have any money. Have you got any brothers?). Both go with plural and uncountable nouns.",
        listOf("There are some apples on the table.", "We don't have any milk.", "Do you have any questions?", "Would you like some coffee?"),
        listOf("I don't have some money." to "Negative → any: I don't have any money.", "There are any eggs in the fridge." to "Positive → some: There are some eggs."),
        "Shopping, cooking, asking what someone has.",
        "Some = yes. Any = no and questions (except offers).")

    val adjectives = rule("adjectives", "Adjectives: position and form", A1, WORD_ORDER,
        "Adjectives describe nouns. In English they come before the noun or after the verb 'be', and never change their form.",
        "Adjective + noun: a big house, red cars (no -s on the adjective). Or be + adjective: The house is big. Use 'very' or 'really' before an adjective to make it stronger.",
        listOf("She has a red car.", "These apples are sweet.", "It's a very old building.", "My brother is tall."),
        listOf("a car red" to "Adjective before the noun: a red car.", "two bigs houses" to "Adjectives have no plural: two big houses.", "She is a girl very clever." to "a very clever girl."),
        "Describing people, places, food and things you want to buy.",
        "Adjective first, noun second. Adjectives never take -s.")

    val wasWere = rule("was-were", "Was and were (past of be)", A1, TENSES,
        "Use was and were to talk about the past of 'be'.",
        "I/he/she/it was. You/we/they were. Negative: wasn't, weren't. Question: Was she...? Were you...? Use them with past time words: yesterday, last week, in 2020.",
        listOf("I was at home yesterday.", "They were very tired.", "Was the film good?", "We weren't late."),
        listOf("They was at the party." to "With they: were.", "I were tired." to "With I: was."),
        "Talking about where you were, how something was, and telling simple stories.",
        "I/he/she/it → was. You/we/they → were.")

    val time = rule("telling-time", "Telling the time and dates", A1, PREPOSITIONS,
        "Use simple patterns to say times, days and dates.",
        "It's + time: It's seven o'clock. It's half past six. It's quarter to nine. at + time (at 7 pm), on + day/date (on Monday, on 5 June), in + month/year (in June, in 2024). What time is it? What's the date today?",
        listOf("It's half past four.", "The class starts at nine o'clock.", "My birthday is on the tenth of May.", "We met in 2019."),
        listOf("It's seven hours." to "Use o'clock: It's seven o'clock.", "The meeting is in Monday." to "Days take 'on'."),
        "Making appointments, catching buses and trains, planning your day.",
        "AT a time, ON a day, IN a month or year.")

    val objectPronouns = rule("object-pronouns", "Object pronouns: me, him, her, us, them", A1, PRONOUNS,
        "After a verb or a preposition, use object pronouns.",
        "I → me, you → you, he → him, she → her, it → it, we → us, they → them. Call me. Give it to her. Come with us.",
        listOf("Can you help me?", "I see them every day.", "This present is for him.", "Please call us later."),
        listOf("Can you help I?" to "After a verb: help me.", "This is for she." to "After a preposition: for her."),
        "Every conversation: asking for help, giving things, talking about people.",
        "Before the verb: I, he, she, we, they. After the verb: me, him, her, us, them.")

    val rules = listOf(demonstratives, possessiveS, haveGot, canAbility, imperatives, frequency, likeIng, whQuestions, someAny, adjectives, wasWere, time, objectPronouns)

    // ------------------------------------------------------------------ new lessons

    val lessons: List<Lesson> = listOf(
        grammarLesson("gr-a1-this", A1, 9, demonstratives, summary = "Pointing at things near and far") {
            fill("___ book here is mine.", "This", why = "Singular and near → this.")
            fill("Look at ___ birds in the sky!", "those", why = "Plural and far → those.")
            fill("___ shoes are too small for me.", "These", why = "Plural and near → these.", known = listOf("This" to "'Shoes' is plural, so use 'these'."))
            fill("Who is ___ man over there?", "that", why = "Singular and far → that.")
            fill("Are ___ your keys on my desk?", "these", "those", why = "Plural → these (near) or those (far).")
            fix("This shoes are new.", "These shoes are new.", why = "Plural noun → these.")
            fix("Those car is my uncle's.", "That car is my uncle's.", why = "Singular noun → that.")
            fix("These is my brother.", "This is my brother.", why = "One person → this is.")
            mcq("You are holding a photo. You say:", listOf("This is my family.", "That are my family.", "These is my family."), 0, "Near and one photo → this is.")
            mcq("Choose the correct sentence.", listOf("Those houses are very old.", "That houses are very old.", "Those house are very old."), 0, "Plural → those + plural noun.")
            arrange("Is this your bag?")
            arrange("These flowers are for you.")
            transform("Make it plural.", "This apple is sweet.", "These apples are sweet.", why = "this → these, apple → apples, is → are.")
            transform("Make it plural.", "That bird is beautiful.", "Those birds are beautiful.", why = "that → those, bird → birds, is → are.")
            free("Point at two things near you and describe them with 'this' and 'these'.", "This chair is comfortable, and these books are mine.",
                anyOf("Uses this or these", "this", "these"), minW(5))
        },
        grammarLesson("gr-a1-possessive", A1, 10, possessiveS, summary = "Anita's bag, my brother's car") {
            fill("This is ___ (Ravi) phone.", "Ravi's", why = "Owner + 's.")
            fill("My ___ (sister) name is Priya.", "sister's", why = "One sister + 's.")
            fill("The ___ (children) room is upstairs.", "children's", why = "Irregular plural + 's.")
            fill("My ___ (parents) car is blue.", "parents'", "parents", why = "Plural ending in -s → apostrophe after the s: parents'.")
            fix("This is Anita bag.", "This is Anita's bag.", why = "Add 's to the owner.")
            fix("The car of my father is old.", "My father's car is old.", why = "For people, use 's.")
            fix("My brothers name is Arjun.", "My brother's name is Arjun.", why = "Possession needs an apostrophe: brother's.")
            mcq("Choose the correct sentence.", listOf("Is this your friend's phone?", "Is this your friend phone?", "Is this your friends phone?"), 0, "Owner + 's.")
            mcq("Your two sisters share one room. It is:", listOf("my sisters' room", "my sister's room", "my sisters room"), 0, "Plural owner ending in -s → s'.")
            arrange("This is my mother's kitchen.")
            arrange("Where is your brother's school?")
            transform("Rewrite with 's.", "The bike of Ravi is new.", "Ravi's bike is new.", why = "Owner + 's + thing.")
            transform("Rewrite with 's.", "The name of my teacher is Mrs Rao.", "My teacher's name is Mrs Rao.", why = "Owner + 's + thing.")
            free("Write about two things that belong to people in your family.", "My father's car is grey, and my sister's room is always tidy.",
                anyOf("Uses possessive 's", "'s"), minW(6))
        },
        grammarLesson("gr-a1-havegot", A1, 11, haveGot, summary = "I've got, she's got — family and possessions") {
            fill("I ___ got two brothers.", "have", why = "I + have got.")
            fill("She ___ got a new phone.", "has", why = "She + has got.", known = listOf("have" to "With she: has got."))
            fill("___ you got a pen?", "Have", why = "Question: Have you got...?")
            fill("He ___ got a car. He walks everywhere.", "hasn't", "has not", why = "Negative with he: hasn't got.")
            fill("We ___ got any milk. Can you buy some?", "haven't", "have not", why = "Negative with we: haven't got.")
            fix("She have got a cat.", "She has got a cat.", "She's got a cat.", why = "With she: has got.")
            fix("Do you have got a car?", "Have you got a car?", "Do you have a car?", why = "Use one form: 'Have you got' or 'Do you have'.")
            fix("They has got a big house.", "They have got a big house.", "They've got a big house.", why = "With they: have got.")
            mcq("Choose the correct question.", listOf("Has your sister got a job?", "Have your sister got a job?", "Does your sister got a job?"), 0, "Your sister = she → Has... got?")
            mcq("Short answer: 'Have you got a bike?' — 'Yes, I ___.'", listOf("have", "got", "has"), 0, "Short answers use have/has without got.")
            arrange("I have got a headache.")
            arrange("Has she got any children?")
            transform("Make it negative.", "I have got a car.", "I haven't got a car.", "I have not got a car.", why = "have → haven't.")
            transform("Make a question.", "He has got a dog.", "Has he got a dog?", why = "Has + he + got...?")
            free("Write two sentences about your family with 'have got' or 'has got'.", "I've got one sister. She has got two children.",
                anyOf("Uses have/has got", "got"), sentences(2))
        },
        grammarLesson("gr-a1-can", A1, 12, canAbility, summary = "Talking about what you can and can't do") {
            fill("I ___ swim, but I can't dive.", "can", why = "Ability → can.")
            fill("My grandmother ___ read without her glasses. (negative)", "can't", "cannot", "can not", why = "Negative ability → can't.")
            fill("___ you speak Tamil?", "Can", why = "Question: Can + subject + verb?")
            fill("She can ___ (play) the piano.", "play", why = "After can, use the base verb.", known = listOf("plays" to "After 'can', the verb has no -s: play."))
            fix("He cans drive a bus.", "He can drive a bus.", why = "'Can' never takes -s.")
            fix("I can to cook rice.", "I can cook rice.", why = "No 'to' after can.")
            fix("She can speaks French.", "She can speak French.", why = "Base verb after can.")
            fix("Do you can swim?", "Can you swim?", why = "Questions with can don't use do.")
            mcq("'Can you ride a bike?' — 'No, I ___.'", listOf("can't", "don't", "not can"), 0, "Short answer: No, I can't.")
            mcq("Choose the correct sentence.", listOf("My son can count to a hundred.", "My son can counts to a hundred.", "My son cans count to a hundred."), 0, "Can + base verb.")
            arrange("Can you help me, please?")
            arrange("My father can't cook.")
            transform("Make it negative.", "She can drive.", "She can't drive.", "She cannot drive.", why = "can → can't.")
            transform("Make a question.", "They can come tomorrow.", "Can they come tomorrow?", why = "Can + they + come...?")
            free("Write two things you can do and one thing you can't do.", "I can cook and I can swim, but I can't drive.",
                anyOf("Uses can", "can"), anyOf("Uses can't or cannot", "can't", "cannot"), minW(8))
        },
        grammarLesson("gr-a1-imperatives", A1, 13, imperatives, summary = "Instructions, directions and warnings") {
            fill("___ the door, please. It's cold.", "Close", "Shut", why = "Instruction: base verb first.")
            fill("___ touch the oven. It's hot!", "Don't", "Do not", why = "Negative instruction → Don't.")
            fill("___ left at the traffic lights.", "Turn", why = "Directions use the base verb.")
            fix("You sit down, please.", "Sit down, please.", "Please sit down.", why = "Instructions usually have no subject.")
            fix("Not run in the corridor!", "Don't run in the corridor!", "Do not run in the corridor!", why = "Negative instructions use don't.")
            fix("Please to wait here.", "Please wait here.", why = "No 'to' in instructions.")
            mcq("Choose the polite instruction.", listOf("Please open your books.", "You must open books.", "Opening your books."), 0, "Base verb + please.")
            mcq("A sign at a swimming pool says:", listOf("Don't run.", "No running you.", "Not run."), 0, "Don't + base verb.")
            arrange("Please sit next to me.")
            arrange("Don't forget your umbrella.")
            order("Put the instructions for making tea in order.", listOf("Boil the water.", "Put the tea in a cup.", "Pour the hot water into the cup.", "Wait three minutes.", "Add milk and sugar."),
                "Follow the order of the actions.")
            transform("Make it negative.", "Open the window.", "Don't open the window.", "Do not open the window.", why = "Don't + base verb.")
            free("Write three instructions for a new student in your class.", "Arrive at nine. Bring a notebook. Don't use your phone in class.",
                sentences(3), minW(8))
        },
        grammarLesson("gr-a1-frequency", A1, 14, frequency, summary = "always, usually, often, sometimes, never — and where they go") {
            arrange("I always drink tea in the morning.")
            arrange("She is never late for work.")
            arrange("We usually go to the market on Sundays.")
            arrange("They often play cricket after school.")
            fix("I drink always coffee.", "I always drink coffee.", why = "Before the main verb.")
            fix("He never is tired.", "He is never tired.", why = "After 'be'.")
            fix("I don't never eat meat.", "I never eat meat.", "I don't ever eat meat.", why = "'Never' is already negative.")
            fill("I ___ brush my teeth before bed. (every night)", "always", why = "Every time → always.")
            fill("I ___ eat meat. I'm vegetarian. (0%)", "never", why = "Not at any time → never.")
            mcq("Which is correct?", listOf("My brother is often busy.", "My brother often is busy.", "Often my brother busy."), 0, "Adverb after 'be'.")
            mcq("Which word means 'most of the time'?", listOf("usually", "never", "rarely"), 0, "usually = most of the time.")
            transform("Add 'sometimes' in the right place.", "I walk to work.", "I sometimes walk to work.", "Sometimes I walk to work.", why = "Before the main verb, or at the start.")
            free("Write three sentences about your routine with always, usually and never.", "I always get up at six. I usually have tea for breakfast. I never go to bed late.",
                anyOf("Uses always", "always"), anyOf("Uses never", "never"), sentences(3))
        },
        grammarLesson("gr-a1-likeing", A1, 15, likeIng, summary = "I like swimming; I'd like to go") {
            fill("I like ___ (read) before bed.", "reading", why = "like + -ing.", known = listOf("read" to "After 'like', use -ing: reading."))
            fill("She loves ___ (dance).", "dancing", why = "love + -ing; drop the final e.")
            fill("They hate ___ (wait) for the bus.", "waiting", why = "hate + -ing.")
            fill("I would like ___ (go) to Goa.", "to go", why = "would like + to.", known = listOf("going" to "'Would like' is followed by 'to': to go."))
            fill("Do you enjoy ___ (swim)?", "swimming", why = "enjoy + -ing; double the m.")
            fix("I like cook.", "I like cooking.", "I like to cook.", why = "like + -ing (or to + verb).")
            fix("She enjoys to sing.", "She enjoys singing.", why = "enjoy + -ing.")
            fix("I would like going home.", "I would like to go home.", "I'd like to go home.", why = "would like + to.")
            mcq("Choose the correct sentence.", listOf("My father loves gardening.", "My father loves garden.", "My father love gardening."), 0, "He loves + -ing.")
            arrange("Do you like playing football?")
            arrange("I don't like getting up early.")
            free("Write about two activities you like and one you hate.", "I like cooking and I love reading, but I hate cleaning.",
                anyOf("Uses like, love or hate", "like", "love", "hate"), minW(8))
        },
        grammarLesson("gr-a1-wh", A1, 16, whQuestions, summary = "What, where, when, who, why, how — asking for information") {
            fill("___ do you live? — In Hyderabad.", "Where", why = "Place → where.")
            fill("___ is your birthday? — In June.", "When", why = "Time → when.")
            fill("___ is that woman? — My aunt.", "Who", why = "Person → who.")
            fill("___ are you late? — Because the bus didn't come.", "Why", why = "Reason → why.")
            fill("___ do you get to work? — By train.", "How", why = "Way → how.")
            fill("___ time does the film start?", "What", why = "What time...?")
            fix("Where you work?", "Where do you work?", why = "Add the helping verb do.")
            fix("What she likes?", "What does she like?", why = "What + does + she + base verb.")
            fix("When the shop opens?", "When does the shop open?", why = "When + does + subject + base verb.")
            mcq("Choose the correct question.", listOf("How old is your brother?", "How old your brother is?", "How your brother old is?"), 0, "How old + be + subject?")
            transform("Ask about the underlined part: 'She lives in CHENNAI.'", "She lives in Chennai.", "Where does she live?", why = "Place → Where does she live?")
            transform("Ask about the underlined part: 'The class starts at NINE.'", "The class starts at nine.", "When does the class start?", "What time does the class start?", why = "Time → When/What time does...?")
            transform("Ask about the underlined part: 'They go to school BY BUS.'", "They go to school by bus.", "How do they go to school?", why = "Way → How do they...?")
            arrange("What do you do at the weekend?")
            free("Write three questions you could ask a new friend.", "Where do you live? What do you do? How many brothers and sisters have you got?",
                anyOf("Uses a question word", "where", "what", "when", "who", "why", "how"), minW(8))
        },
        grammarLesson("gr-a1-someany", A1, 17, someAny, summary = "some for yes, any for no and questions") {
            fill("There are ___ eggs in the fridge.", "some", why = "Positive → some.")
            fill("We don't have ___ bread.", "any", why = "Negative → any.", known = listOf("some" to "Negative sentences use 'any'."))
            fill("Have you got ___ brothers or sisters?", "any", why = "Question → any.")
            fill("Would you like ___ tea?", "some", why = "Offers use some.")
            fill("I need ___ help with my homework.", "some", why = "Positive → some.")
            fix("I don't have some money.", "I don't have any money.", why = "Negative → any.")
            fix("There are any apples on the table.", "There are some apples on the table.", why = "Positive → some.")
            mcq("Choose the correct sentence.", listOf("Are there any shops near here?", "Are there some shops near here?", "Is there any shops near here?"), 0, "Question → any; plural → are.")
            mcq("Your friend is visiting. You offer:", listOf("Would you like some juice?", "Would you like any juice?", "Would you like a juice any?"), 0, "Offers use some.")
            arrange("There isn't any milk left.")
            arrange("I bought some vegetables at the market.")
            transform("Make it negative.", "There is some water in the bottle.", "There isn't any water in the bottle.", "There is not any water in the bottle.", why = "some → any in negatives.")
            free("Write what you have and don't have in your kitchen today. Use some and any.", "We have some rice and some eggs, but we don't have any milk.",
                anyOf("Uses some", "some"), anyOf("Uses any", "any"), minW(8))
        },
        grammarLesson("gr-a1-adjectives", A1, 18, adjectives, summary = "a big house, the house is big — adjectives never change") {
            arrange("She has a beautiful red dress.")
            arrange("My grandparents live in a small village.")
            arrange("This is a very interesting book.")
            fix("I have a car red.", "I have a red car.", why = "Adjective before the noun.")
            fix("They are bigs houses.", "They are big houses.", why = "Adjectives have no plural.")
            fix("She is a girl very clever.", "She is a very clever girl.", why = "very + adjective + noun.")
            fill("Be careful! The soup is very ___. (hot)", "hot", why = "be + very + adjective.")
            mcq("Choose the correct sentence.", listOf("We stayed in a cheap hotel.", "We stayed in a hotel cheap.", "We stayed in a cheaps hotel."), 0, "Adjective before the noun, no -s.")
            mcq("Choose the correct sentence.", listOf("The streets are very busy.", "The streets are very busys.", "The streets very busy are."), 0, "be + very + adjective.")
            transform("Join into one sentence: 'I have a phone. It is new.'", "I have a phone. It is new.", "I have a new phone.", why = "Put the adjective before the noun.")
            transform("Join into one sentence: 'She has a cat. It is black.'", "She has a cat. It is black.", "She has a black cat.", why = "Put the adjective before the noun.")
            describe("Describe your room in two sentences. Use at least three adjectives.", "My room is small but bright. I have a big bed and a comfortable old chair.",
                sentences(2), minW(12))
        },
        grammarLesson("gr-a1-waswere", A1, 19, wasWere, summary = "The past of be: I was, they were") {
            fill("I ___ at home yesterday.", "was", why = "I → was.")
            fill("They ___ very tired after the trip.", "were", why = "They → were.", known = listOf("was" to "With they: were."))
            fill("___ the film good?", "Was", why = "The film = it → was.")
            fill("We ___ late. We were early! (negative)", "weren't", "were not", why = "We → weren't.")
            fill("My grandfather ___ a teacher.", "was", why = "He → was.")
            fix("They was at the party.", "They were at the party.", why = "They → were.")
            fix("I were sick last week.", "I was sick last week.", why = "I → was.")
            fix("Where you were yesterday?", "Where were you yesterday?", why = "Question: Where + were + you?")
            mcq("Choose the correct question.", listOf("Were your parents at home?", "Was your parents at home?", "Your parents were at home?"), 0, "Plural subject → were.")
            mcq("'Was it cold?' — 'Yes, it ___.'", listOf("was", "were", "is"), 0, "Short answer: Yes, it was.")
            transform("Change to the past.", "I am at work.", "I was at work.", why = "am → was.")
            transform("Change to the past.", "They are happy.", "They were happy.", why = "are → were.")
            arrange("Where were you last night?")
            free("Write two sentences about where you were and how you felt yesterday.", "Yesterday I was at the office all day. In the evening I was very tired.",
                anyOf("Uses was or were", "was", "were"), sentences(2))
        },
        grammarLesson("gr-a1-time", A1, 20, time, summary = "Times, days and dates with at, on and in") {
            fill("The bus leaves ___ six o'clock.", "at", why = "Clock time → at.")
            fill("I have English class ___ Tuesdays.", "on", why = "Days → on.")
            fill("My birthday is ___ March.", "in", why = "Months → in.")
            fill("We moved here ___ 2021.", "in", why = "Years → in.")
            fill("The shop closes ___ midnight.", "at", why = "A point in time → at.")
            fix("It's seven hours.", "It's seven o'clock.", "It is seven o'clock.", why = "Full hours use o'clock.")
            fix("See you in Friday.", "See you on Friday.", why = "Days → on.")
            mcq("It's 4:30. You say:", listOf("It's half past four.", "It's half four past.", "It's four and half."), 0, "half past + hour.")
            mcq("It's 8:45. You say:", listOf("It's quarter to nine.", "It's quarter past nine.", "It's nine to quarter."), 0, "15 minutes before 9 → quarter to nine.")
            mcq("Choose the correct question.", listOf("What time is it?", "What time it is?", "How time is it?"), 0, "What time is it?")
            arrange("The meeting is on Monday at ten.")
            free("Write your daily timetable: three activities with their times.", "I get up at six. I start work at nine. I have dinner at eight.",
                anyOf("Uses 'at' with times", "at"), sentences(3))
        },
        grammarLesson("gr-a1-objectpronouns", A1, 21, objectPronouns, summary = "Help me, call her, come with us") {
            fill("Can you help ___? (I)", "me", why = "After a verb → me.")
            fill("I like Ravi. I see ___ every day. (he)", "him", why = "After a verb → him.")
            fill("This present is for ___. (she)", "her", why = "After a preposition → her.")
            fill("My friends are coming. I'm waiting for ___. (they)", "them", why = "After 'for' → them.")
            fill("Please call ___ when you arrive. (we)", "us", why = "After a verb → us.")
            fix("Can you give the book to I?", "Can you give the book to me?", "Can you give me the book?", why = "After 'to' → me.")
            fix("I know she very well.", "I know her very well.", why = "After a verb → her.")
            fix("Come with we!", "Come with us!", why = "After 'with' → us.")
            mcq("Choose the correct sentence.", listOf("My parents love me.", "My parents love I.", "My parents loves me."), 0, "Object pronoun after the verb; parents → love.")
            arrange("Can you send me the photos?")
            free("Write about two people you know. Use 'him', 'her' or 'them'.", "My cousins live in Delhi. I visit them every summer.",
                anyOf("Uses an object pronoun", "me", "him", "her", "us", "them"), minW(6))
        },
    )

    // ------------------------------------------------------------------ extra practice for the original A1 lessons

    private fun Ex.extra(id: String): Boolean {
        when (id) {
        "gr-a1-be" -> {
            fill("I ___ from Kerala.", "am", "'m", why = "I + am.")
            fill("My sister ___ a nurse.", "is", why = "My sister = she → is.")
            fill("We ___ ready.", "are", why = "We + are.")
            fill("The shops ___ open on Sunday.", "are", why = "Plural → are.")
            fix("You is my best friend.", "You are my best friend.", "You're my best friend.", why = "You → are.")
            fix("They is at the station.", "They are at the station.", "They're at the station.", why = "They → are.")
            transform("Make a question.", "Your brother is a doctor.", "Is your brother a doctor?", why = "Be first: Is your brother...?")
            arrange("Are you hungry?")
        }
        "gr-a1-present" -> {
            fill("He ___ (study) at night.", "studies", why = "Consonant + y → -ies.")
            fill("My parents ___ (get) up early.", "get", why = "Plural subject → no -s.")
            fill("The shop ___ (open) at nine.", "opens", why = "It + -s.")
            fill("She ___ (not / like) cold weather.", "doesn't like", "does not like", why = "Negative with she → doesn't + base verb.")
            fix("My father work in Dubai.", "My father works in Dubai.", why = "He + -s.")
            fix("She go to the gym every day.", "She goes to the gym every day.", why = "go → goes.")
            fix("They doesn't eat meat.", "They don't eat meat.", "They do not eat meat.", why = "They → don't.")
            arrange("My brother plays cricket on Sundays.")
        }
        "gr-a1-articles" -> {
            fill("I ate ___ orange for breakfast.", "an", why = "Orange starts with a vowel sound → an.")
            fill("___ sun is very hot today.", "The", why = "Only one sun → the.")
            fill("She plays ___ guitar.", "the", why = "Musical instruments take 'the'.")
            fill("I'd like ___ cup of tea, please.", "a", why = "One cup, first mention → a.")
            fix("My father is engineer.", "My father is an engineer.", why = "Jobs need a/an; engineer starts with a vowel sound.")
            fix("I have a umbrella.", "I have an umbrella.", why = "Umbrella starts with a vowel sound → an.")
            mcq("Choose the correct sentence.", listOf("I go to the gym on Mondays.", "I go to gym on Mondays.", "I go to a gym on Mondays."), 0, "Your regular gym → the gym.")
            mcq("Choose the correct sentence.", listOf("I like music.", "I like the music.", "I like a music."), 0, "Music in general → no article.")
        }
        "gr-a1-plural" -> {
            fill("I bought three ___ (box).", "boxes", why = "-x → -es.")
            fill("There are two ___ (woman) in the room.", "women", why = "Irregular plural.")
            fill("My ___ (foot) hurt after the walk.", "feet", why = "Irregular plural.")
            fill("We have five ___ (class) today.", "classes", why = "-ss → -es.")
            fix("I have two sister.", "I have two sisters.", why = "Two + plural.")
            fix("There are many childs in the park.", "There are many children in the park.", why = "child → children.")
            mcq("Choose the correct plural.", listOf("babies", "babys", "babyes"), 0, "Consonant + y → -ies.")
            arrange("The children are playing in the park.")
        }
        "gr-a1-pronouns" -> {
            fill("___ name is Kiran. (he)", "His", why = "Possessive adjective for he → his.")
            fill("We love ___ new flat. (we)", "our", why = "Possessive adjective for we → our.")
            fill("Is this ___ bag? (you)", "your", why = "Possessive adjective for you → your.")
            fix("Her is my sister.", "She is my sister.", "She's my sister.", why = "Subject pronoun → she.")
            fix("Him works in a hospital.", "He works in a hospital.", why = "Subject pronoun → he.")
            fix("This is they house.", "This is their house.", why = "Possessive → their.")
            mcq("Choose the correct sentence.", listOf("The dog is eating its food.", "The dog is eating it's food.", "The dog is eating it food."), 0, "its = belonging to it.")
            arrange("Their children go to my school.")
        }
        "gr-a1-prepositions" -> {
            fill("The keys are ___ the table.", "on", why = "On a surface → on.")
            fill("My sister lives ___ Bangalore.", "in", why = "City → in.")
            fill("I'm ___ work. I'll call you later.", "at", why = "At work.")
            fill("The cat is sleeping ___ the box.", "in", why = "Inside → in.")
            fill("We have lunch ___ one o'clock.", "at", why = "Clock time → at.")
            fix("I go to work in Monday.", "I go to work on Monday.", "I go to work on Mondays.", why = "Days → on.")
            fix("She is in the bus stop.", "She is at the bus stop.", why = "A point → at.")
            mcq("Choose the correct sentence.", listOf("I was born in July.", "I was born on July.", "I was born at July."), 0, "Months → in.")
        }
        "gr-a1-questions" -> {
            transform("Make a question.", "They play tennis.", "Do they play tennis?", why = "Do + they + base verb?")
            transform("Make a question.", "He likes rice.", "Does he like rice?", why = "Does + he + base verb.")
            transform("Make it negative.", "She eats meat.", "She doesn't eat meat.", "She does not eat meat.", why = "doesn't + base verb.")
            transform("Make it negative.", "We live here.", "We don't live here.", "We do not live here.", why = "don't + base verb.")
            fix("Does she lives here?", "Does she live here?", why = "After does → base verb.")
            fix("I not speak French.", "I don't speak French.", "I do not speak French.", why = "Add don't.")
            mcq("'Do you like coffee?' — 'No, I ___.'", listOf("don't", "doesn't", "not"), 0, "Short answer: No, I don't.")
            arrange("Does your father work in a bank?")
        }
        "gr-a1-there" -> {
            fill("There ___ a bank near my house.", "is", why = "Singular → there is.")
            fill("There ___ three bedrooms in our flat.", "are", why = "Plural → there are.")
            fill("___ there a café here?", "Is", why = "Question: Is there...?")
            fill("There ___ any milk in the fridge. (negative)", "isn't", "is not", why = "Uncountable, negative → there isn't.")
            fix("There is two people at the door.", "There are two people at the door.", why = "Plural → there are.")
            fix("It has a park near my house.", "There is a park near my house.", "There's a park near my house.", why = "To say something exists → there is.")
            combine("The film was long. It was interesting.", "The film was long, but it was interesting.", "The film was long but interesting.", "The film was long but it was interesting.",
                why = "Contrast → but.")
            combine("I was tired. I went to bed early.", "I was tired, so I went to bed early.", "I went to bed early because I was tired.", "Because I was tired, I went to bed early.",
                why = "Result → so; reason → because.")
        }
        else -> return false
        }
        return true
    }

    fun extend(lesson: Lesson): Lesson {
        val ex = Ex(lesson.id, lesson.skill, lesson.level, lesson.exercises.firstOrNull()?.category ?: MistakeCategory.STYLE,
            lesson.ruleIds, start = lesson.exercises.size)
        if (!ex.extra(lesson.id)) return lesson
        return lesson.copy(exercises = lesson.exercises + ex.list)
    }
}
