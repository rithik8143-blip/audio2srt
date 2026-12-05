package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 grammar, phase 3: verb patterns, pronouns, questions, prepositions, clauses and articles. */
internal object A2GrammarPatterns {

    private val verbTo = rule("verb-to-infinitive", "Verb + to + verb: want to, decide to", A2, CLAUSES,
        "After some verbs, the next verb takes 'to'.",
        "want, need, decide, hope, plan, try, learn, agree, forget, promise, would like + to + base verb: I want to leave. She decided to stay. We hope to see you. Negative: I decided not to go.",
        listOf("I want to learn French.", "She decided to stay at home.", "We hope to visit you soon.", "He forgot to call me."),
        listOf("I want learn English." to "want + to: want to learn.", "She decided staying." to "decide + to: decided to stay.", "I need going now." to "need + to: need to go."),
        "Talking about wishes, plans and decisions.",
        "want / need / decide / hope / plan / try + TO + verb.")

    private val verbIng = rule("verb-ing", "Verb + -ing: enjoy doing, finish doing", A2, CLAUSES,
        "After some verbs, the next verb takes -ing.",
        "enjoy, finish, mind, stop, keep, practise, imagine, avoid + verb-ing: I enjoy cooking. She finished working at six. Do you mind waiting? Like, love and hate can take -ing too: I love reading.",
        listOf("I enjoy swimming.", "Have you finished eating?", "Do you mind closing the window?", "He stopped smoking last year."),
        listOf("I enjoy to swim." to "enjoy + -ing: enjoy swimming.", "She finished to work." to "finish + -ing: finished working.", "Do you mind to wait?" to "mind + -ing: mind waiting."),
        "Talking about hobbies, habits and polite requests (Do you mind...?).",
        "enjoy / finish / mind / stop / keep + -ING.")

    private val purpose = rule("purpose-to", "to + verb for purpose: I went out to buy milk", A2, CLAUSES,
        "Use to + base verb to say why you do something.",
        "I went to the shop to buy bread. She's saving money to buy a bike. Not 'for buy' and not 'for to buy'. Question: Why did you go? — To meet a friend.",
        listOf("I went to the bank to get some money.", "She called to say thank you.", "We're learning English to get better jobs.", "He came here to work."),
        listOf("I went to the shop for buy milk." to "Purpose → to buy.", "She studies for to pass the exam." to "Purpose → to pass.", "I came here for work hard." to "Purpose → to work hard."),
        "Explaining reasons for actions.",
        "Why? → to + base verb.")

    private val edIng = rule("adjectives-ed-ing", "-ed and -ing adjectives: bored or boring?", A2, WORD_CHOICE,
        "-ed adjectives describe how a person feels. -ing adjectives describe the thing that causes the feeling.",
        "The film was boring, so I was bored. The news is surprising — I'm surprised. interested/interesting, tired/tiring, excited/exciting, worried/worrying, confused/confusing.",
        listOf("The film was boring.", "I was bored.", "This book is very interesting.", "I'm interested in history."),
        listOf("I'm boring in class." to "Your feeling → I'm bored.", "The trip was very tired." to "The thing → The trip was very tiring.", "I'm very interesting in music." to "Your feeling → interested in."),
        "Describing feelings and experiences correctly.",
        "-ed = how I feel. -ing = what makes me feel it.")

    private val possessivePron = rule("possessive-pronouns", "mine, yours, his, hers, ours, theirs", A2, PRONOUNS,
        "Possessive pronouns replace 'my + noun', 'your + noun' and so on.",
        "my → mine, your → yours, his → his, her → hers, our → ours, their → theirs. This bag is mine (= my bag). Is this pen yours? No apostrophe: yours, hers, ours, theirs. Question: Whose is this? — It's mine.",
        listOf("This phone is mine.", "Is this bag yours?", "That car is theirs.", "Whose is this coat? — It's hers."),
        listOf("This book is my." to "Alone → mine.", "Is this your's?" to "No apostrophe: yours.", "The house is their." to "Alone → theirs."),
        "Talking about who things belong to.",
        "Before a noun: my, your. Alone: mine, yours.")

    private val reflexive = rule("reflexive-pronouns", "myself, yourself, themselves", A2, PRONOUNS,
        "Use reflexive pronouns when the subject and the object are the same person.",
        "myself, yourself, himself, herself, itself, ourselves, yourselves, themselves. I cut myself. She taught herself to cook. 'By myself' = alone: I live by myself. Enjoy yourself!",
        listOf("I hurt myself.", "She made the dress herself.", "Help yourselves to food!", "He lives by himself."),
        listOf("I cut me." to "Same person → I cut myself.", "They enjoyed theirselves." to "themselves.", "He did it hisself." to "himself."),
        "Accidents, doing things alone, and being polite to guests.",
        "Subject and object are the same → -self / -selves.")

    private val oneOnes = rule("one-ones", "one and ones", A2, PRONOUNS,
        "Use one (singular) and ones (plural) so you don't repeat a noun.",
        "I don't like this shirt. I prefer the blue one. These shoes are too small. Have you got bigger ones? Which one? The red one. With adjectives: a new one, the old ones.",
        listOf("I'll take the blue one.", "These apples are better than the ones from the market.", "Which one do you want?", "My phone is old. I need a new one."),
        listOf("I like the red." to "Add one: the red one.", "These shoes are nicer than the other one." to "Plural → the other ones."),
        "Shopping and choosing between things.",
        "one = one thing. ones = more than one.")

    private val subjObjQ = rule("subject-object-questions", "Who called? / Who did you call?", A2, QUESTIONS_NEGATIVES,
        "When who or what is the subject, don't use do/does/did.",
        "Subject question: Who called you? (someone called) — What happened? Object question: Who did you call? (you called someone) — What did you buy? Subject questions use the normal verb form: Who lives here? Who wants tea?",
        listOf("Who broke the window?", "Who did you meet?", "What happened at the meeting?", "What did she say?"),
        listOf("Who did call you?" to "Who is the subject: Who called you?", "What did happen?" to "What happened?", "Who you saw?" to "Who did you see?"),
        "Finding out who did what.",
        "Who/What + verb (subject). Who/What + did + you + verb (object).")

    private val soNeither = rule("so-neither", "So do I. Neither do I.", A2, QUESTIONS_NEGATIVES,
        "Use So... I and Neither... I to agree with someone.",
        "Positive: 'I like tea.' — 'So do I.' 'I'm tired.' — 'So am I.' 'I can swim.' — 'So can I.' Negative: 'I don't like coffee.' — 'Neither do I.' 'I can't drive.' — 'Neither can I.' Use the same helping verb.",
        listOf("'I'm hungry.' — 'So am I.'", "'I love cricket.' — 'So do I.'", "'I didn't sleep well.' — 'Neither did I.'", "'I can't swim.' — 'Neither can I.'"),
        listOf("'I like tea.' — 'So I do.'" to "Order: So do I.", "'I'm tired.' — 'So do I.'" to "Same helping verb: So am I.", "'I don't like it.' — 'So don't I.'" to "Negative → Neither do I."),
        "Agreeing in conversation and finding things in common.",
        "So/Neither + helping verb + I.")

    private val movement = rule("prepositions-movement", "Prepositions of movement: into, across, through", A2, PREPOSITIONS,
        "These prepositions show the direction of movement.",
        "into (enter), out of (leave), up, down, across (to the other side), along (following a line), through (in one side, out the other), past (go by), over, under, towards, around.",
        listOf("She walked into the room.", "We ran across the road.", "The train went through the tunnel.", "Walk along the river and turn left."),
        listOf("He got out the car." to "out OF the car.", "She went in the shop and bought milk." to "Movement → into the shop.", "We walked trough the park." to "Spelling: through."),
        "Giving directions and telling stories.",
        "Movement words answer 'Which way?'.")

    private val timePrep = rule("prepositions-time-a2", "for, since, until, during, from ... to", A2, PREPOSITIONS,
        "More time prepositions for how long and up to when.",
        "for + period: for two hours, for a week. since + starting point: since 2019, since Monday (with the present perfect). until = up to a time: Wait until six. during + event: during the film. from ... to/until: from nine to five.",
        listOf("I've lived here for five years.", "She has worked here since 2020.", "The shop is open until ten.", "Please don't talk during the film."),
        listOf("I've lived here since five years." to "Period → for five years.", "I've known him for 2015." to "Starting point → since 2015.", "I slept while the film." to "during + noun: during the film."),
        "Talking about how long, opening hours and schedules.",
        "for + how long. since + when it started.")

    private val adjPrep = rule("adjective-prepositions", "Adjective + preposition: good at, afraid of", A2, PREPOSITIONS,
        "Many adjectives are followed by a fixed preposition.",
        "good at, bad at, interested in, afraid of, scared of, proud of, tired of, fond of, angry with (a person), angry about (a thing), worried about, excited about, different from, famous for, married to, ready for.",
        listOf("She's good at maths.", "I'm interested in photography.", "He's afraid of dogs.", "We're excited about the trip."),
        listOf("She's good in maths." to "good AT.", "I'm interested about music." to "interested IN.", "He's afraid from snakes." to "afraid OF."),
        "Talking about skills, interests and feelings.",
        "Learn them as pairs: good at, interested in, afraid of.")

    private val relative = rule("relative-clauses-a2", "who, which, that: saying which person or thing", A2, CLAUSES,
        "Use who, which or that to add information that tells us which person or thing.",
        "who for people: The man who lives next door is a doctor. which for things: The bus which goes to the airport leaves at six. that for people or things: The phone that I bought is great. Don't repeat the subject: not 'The man who he lives...'.",
        listOf("I have a friend who lives in Dubai.", "This is the bus which goes to the station.", "The film that we watched was funny.", "The woman who called you is my aunt."),
        listOf("The man which lives here is kind." to "People → who.", "The book who I read was good." to "Things → which/that.", "The girl who she sings is my sister." to "Don't repeat the subject: The girl who sings..."),
        "Describing people and things clearly.",
        "who = people. which = things. that = both.")

    private val articlesA2 = rule("articles-a2", "Articles in depth: the, a, or nothing?", A2, ARTICLES,
        "Some common phrases have no article, and some always have 'the'.",
        "No article: go to school/work/bed, at home, by bus/car/train, have breakfast/lunch/dinner, on Monday, in 2020, most countries and cities (India, Delhi), languages and subjects (English, maths). The: the sea, the sun, the internet, the cinema, the station, the USA, the UK, play the guitar, in the morning.",
        listOf("I go to work by bus.", "We had dinner at home.", "She plays the piano.", "They live in India, near the sea."),
        listOf("I go to the work by the bus." to "No article: go to work by bus.", "She lives in the India." to "Most countries: no article.", "I had a breakfast at eight." to "No article with meals: had breakfast."),
        "Every sentence about routines, places and travel.",
        "Learn phrases as chunks: by bus, at home, go to bed, the sea.")

    private val itSubject = rule("it-subject", "it for weather, time, distance and 'It takes...'", A2, SENTENCE_STRUCTURE,
        "English needs a subject, so we use 'it' for weather, time, distance and how long something takes.",
        "It's raining. It's cold today. It's five o'clock. It's two kilometres to the station. It takes 20 minutes to walk there. It's nice to meet you. It's important to sleep well.",
        listOf("It's very hot today.", "It takes an hour to get to work.", "It's ten kilometres from here.", "It's easy to make tea."),
        listOf("Is raining." to "Add it: It's raining.", "Takes one hour to Pune." to "It takes one hour to get to Pune.", "Is important to study." to "It's important to study."),
        "Talking about weather, travel time and opinions.",
        "No real subject? Use it.")

    val rules = listOf(verbTo, verbIng, purpose, edIng, possessivePron, reflexive, oneOnes, subjObjQ, soNeither, movement, timePrep, adjPrep, relative, articlesA2, itSubject)

    val topics = listOf(
        A2Topic("gr-a2-verb-to", 90, verbTo, "want to, need to, decide to, hope to", """
            F|I want ___ (learn) to drive.|to learn|want + to.
            F|She decided ___ (stay) at home.|to stay|decide + to.
            F|We hope ___ (see) you soon.|to see|hope + to.
            F|He forgot ___ (lock) the door.|to lock|forget + to.
            F|I need ___ (buy) some medicine.|to buy|need + to.
            F|They're planning ___ (move) to Pune.|to move|plan + to.
            F|She promised ___ (call) me.|to call|promise + to.
            F|I'm trying ___ (save) money.|to save|try + to.
            X|I want learn English.|I want to learn English.|want + to.
            X|She decided staying here.|She decided to stay here.|decide + to.
            X|We need going now.|We need to go now.|need + to.
            X|He hopes to visiting us.|He hopes to visit us.|to + base verb.
            X|I forgot to called her.|I forgot to call her.|to + base verb.
            X|They agreed help us.|They agreed to help us.|agree + to.
            M|Choose the correct sentence.|I'd like to book a room.|I'd like booking a room.|I'd like book a room.|would like + to.
            M|Choose the correct sentence.|She learned to swim at five.|She learned swim at five.|She learned swimming at five age.|learn + to.
            M|Choose the correct sentence.|We decided not to go.|We decided to not going.|We didn't decided to go.|decide not to + verb.
            A|I want to visit my grandparents.
            A|She forgot to bring her umbrella.
            T|Complete with 'decided to'.|I will study medicine. (I decided)|I decided to study medicine.|decide + to.
            T|Complete with 'want to'.|I wish I could travel to Japan.|I want to travel to Japan.|want + to.
            W|Write three sentences about your plans with want to, hope to and need to.|I want to get a better job. I hope to buy a bike next year. I need to improve my English first.|15
        """),
        A2Topic("gr-a2-verb-ing", 91, verbIng, "enjoy cooking, finish working, mind waiting", """
            F|I enjoy ___ (cook) for my family.|cooking|enjoy + -ing.
            F|Have you finished ___ (eat)?|eating|finish + -ing.
            F|Do you mind ___ (close) the window?|closing|mind + -ing.
            F|He stopped ___ (smoke) last year.|smoking|stop + -ing.
            F|She keeps ___ (call) me at night.|calling|keep + -ing.
            F|I practise ___ (speak) English every day.|speaking|practise + -ing.
            F|We love ___ (travel).|travelling;traveling|love + -ing.
            F|Avoid ___ (eat) late at night.|eating|avoid + -ing.
            X|I enjoy to swim.|I enjoy swimming.|enjoy + -ing.
            X|She finished to work at six.|She finished working at six.|finish + -ing.
            X|Do you mind to wait?|Do you mind waiting?|mind + -ing.
            X|He stopped to smoke for his health.|He stopped smoking for his health.|Quit a habit → stop + -ing.
            X|I keep to forget my password.|I keep forgetting my password.|keep + -ing.
            M|Choose the correct sentence.|I don't mind working late.|I don't mind to work late.|I don't mind work late.|mind + -ing.
            M|Choose the correct sentence.|Have you finished writing the report?|Have you finished to write the report?|Have you finished write the report?|finish + -ing.
            M|Which verb is followed by -ing?|enjoy|want|decide|enjoy + -ing.
            A|I enjoy reading in the evening.
            A|Would you mind opening the door?
            T|Rewrite with 'enjoy'.|I like playing chess very much.|I enjoy playing chess.|enjoy + -ing.
            T|Rewrite with 'stopped'.|I don't eat sugar now. I ate it before.|I stopped eating sugar.|stop + -ing.
            W|Write three sentences about things you enjoy doing and one thing you have stopped doing.|I enjoy cooking and I love watching cricket. I also enjoy walking in the morning. I stopped drinking cold drinks last year.|16
        """),
        A2Topic("gr-a2-purpose", 92, purpose, "I went to the shop to buy bread", """
            F|I went to the bank ___ get some money.|to|Purpose → to.
            F|She called ___ say thank you.|to|Purpose → to.
            F|We're saving money ___ buy a car.|to|Purpose → to.
            F|He went to Delhi ___ (find) a job.|to find|Purpose → to + verb.
            F|I use my phone ___ (read) the news.|to read|Purpose → to + verb.
            F|They came here ___ (study) English.|to study|Purpose → to + verb.
            X|I went to the market for buy vegetables.|I went to the market to buy vegetables.|Purpose → to + verb.
            X|She studies hard for to pass the exam.|She studies hard to pass the exam.|Purpose → to.
            X|I came here for work.|I came here to work.|Purpose with a verb → to work.
            X|He's learning English for get a job.|He's learning English to get a job.;He is learning English to get a job.|Purpose → to + verb.
            M|'Why did you go to the station?' — '___ meet my uncle.'|To|For|For to|Purpose → To + verb.
            M|Choose the correct sentence.|I bought flowers to give to my mother.|I bought flowers for give to my mother.|I bought flowers for to give my mother.|Purpose → to.
            A|She went to the post office to send a parcel.
            A|I'm learning English to travel abroad.
            C|I went to the pharmacy. I wanted to buy medicine.|I went to the pharmacy to buy medicine.|Purpose → to + verb.
            C|She turned on the TV. She wanted to watch the news.|She turned on the TV to watch the news.|Purpose → to + verb.
            C|We got up early. We wanted to catch the train.|We got up early to catch the train.|Purpose → to + verb.
            W|Write three sentences about why you do things (use 'to').|I go to the gym to stay healthy. I use my phone to learn English. I save money to visit my family.|15
        """),
        A2Topic("gr-a2-ed-ing", 93, edIng, "bored or boring? interested or interesting?", """
            F|The film was very ___. I fell asleep. (bore)|boring|The thing → -ing.
            F|I was ___ during the long meeting. (bore)|bored|The feeling → -ed.
            F|I'm ___ in history. (interest)|interested|The feeling → -ed.
            F|This book is really ___. (interest)|interesting|The thing → -ing.
            F|The trip was very ___. We walked all day. (tire)|tiring|The thing → -ing.
            F|We were ___ after the trip. (tire)|tired|The feeling → -ed.
            F|The news was ___. Nobody expected it. (surprise)|surprising|The thing → -ing.
            F|She was ___ about her exam results. (worry)|worried|The feeling → -ed.
            X|I'm boring. Let's go out.|I'm bored. Let's go out.|My feeling → bored.
            X|The match was very excited.|The match was very exciting.|The thing → exciting.
            X|I'm very interesting in cricket.|I'm very interested in cricket.;I am very interested in cricket.|My feeling → interested.
            X|This exercise is confused.|This exercise is confusing.|The thing → confusing.
            X|We were very exciting about the holiday.|We were very excited about the holiday.|Our feeling → excited.
            M|Choose the correct sentence.|The lesson was interesting.|The lesson was interested.|I was interesting in the lesson.|The thing → -ing.
            M|Choose the correct sentence.|I'm tired after work.|I'm tiring after work.|I'm tire after work.|My feeling → -ed.
            M|Choose the correct sentence.|Her story was amazing.|Her story was amazed.|I was amazing by her story.|The thing → -ing.
            A|The film was really boring.
            A|I'm very excited about the weekend.
            T|Rewrite about your feeling.|The book was interesting. (I)|I was interested in the book.|Feeling → -ed.
            T|Rewrite about the thing.|I was bored by the game. (The game)|The game was boring.|Thing → -ing.
            W|Write two sentences about a film or trip: one with an -ing adjective and one with an -ed adjective.|The trip to Ooty was amazing. We were tired but very happy at the end.|10
        """),
        A2Topic("gr-a2-possessive-pronouns", 100, possessivePron, "mine, yours, his, hers, ours, theirs", """
            F|This bag isn't ___. My bag is black. (I)|mine|Alone → mine.
            F|Is this pen ___? (you)|yours|Alone → yours.
            F|That car is ___. They bought it last week.|theirs|Alone → theirs.
            F|The red umbrella is ___. (she)|hers|Alone → hers.
            F|Our house is small, but ___ is big. (they)|theirs|Alone → theirs.
            F|This seat is ___. We booked it. (we)|ours|Alone → ours.
            F|'Whose phone is this?' — 'It's ___.' (he)|his|Alone → his.
            X|This book is my.|This book is mine.|Alone → mine.
            X|Is this your's?|Is this yours?|No apostrophe.
            X|The house is their.|The house is theirs.|Alone → theirs.
            X|That coat is her's.|That coat is hers.|No apostrophe.
            X|Mine car is old.|My car is old.|Before a noun → my.
            M|Choose the correct sentence.|Whose glasses are these? Are they yours?|Whose glasses are these? Are they your?|Who's glasses are these? Are they yours?|Whose + alone → yours.
            M|Choose the correct sentence.|Their flat is bigger than ours.|Their flat is bigger than our.|Theirs flat is bigger than ours.|Alone → ours.
            M|Choose the correct question.|Whose is this bike?|Who is this bike?|Who's is this bike?|Whose = belonging to who.
            A|Is this phone yours or mine?
            A|That house is theirs.
            T|Rewrite with a possessive pronoun.|This is my book.|This book is mine.|my book → mine.
            T|Rewrite with a possessive pronoun.|These are her shoes.|These shoes are hers.|her shoes → hers.
            T|Rewrite with a possessive pronoun.|That is our car.|That car is ours.|our car → ours.
            W|Write two sentences comparing your things with someone else's using mine, yours, his or hers.|My phone is new, but his is old. My bag is black and hers is red.|12
        """),
        A2Topic("gr-a2-reflexive", 101, reflexive, "myself, yourself, themselves, by myself", """
            F|I cut ___ while I was cooking.|myself|I → myself.
            F|She taught ___ to play the guitar.|herself|She → herself.
            F|Be careful! Don't hurt ___. (you, one person)|yourself|You (one) → yourself.
            F|We enjoyed ___ at the party.|ourselves|We → ourselves.
            F|The children made the cake ___.|themselves|They → themselves.
            F|He lives by ___.|himself|He → himself.
            F|Please help ___ to food, everyone!|yourselves|You (many) → yourselves.
            X|I hurt me playing football.|I hurt myself playing football.|Same person → myself.
            X|They enjoyed theirselves.|They enjoyed themselves.|themselves.
            X|He made it hisself.|He made it himself.|himself.
            X|She looked at her in the mirror.|She looked at herself in the mirror.|Same person → herself.
            X|We did it ourself.|We did it ourselves.|We → ourselves.
            M|Choose the correct sentence.|I live by myself.|I live by me.|I live by mine.|by myself = alone.
            M|Choose the correct sentence.|Did you enjoy yourself?|Did you enjoy you?|Did you enjoy yourselfs?|you (one) → yourself.
            M|Choose the correct sentence.|The cat washed itself.|The cat washed it's self.|The cat washed itselves.|it → itself.
            A|She bought herself a new dress.
            A|Did you enjoy yourselves at the wedding?
            T|Rewrite with a reflexive pronoun.|Nobody helped me. I did it alone.|I did it myself.;I did it by myself.|myself.
            T|Rewrite with a reflexive pronoun.|They cooked dinner without help.|They cooked dinner themselves.;They cooked dinner by themselves.|themselves.
            W|Write two sentences about something you taught yourself or did by yourself.|I taught myself to cook last year. Now I make dinner by myself every night.|10
        """),
        A2Topic("gr-a2-one-ones", 102, oneOnes, "the blue one, the old ones", """
            F|I don't like this shirt. I prefer the blue ___.|one|Singular → one.
            F|These shoes are too small. Have you got bigger ___?|ones|Plural → ones.
            F|Which ___ do you want, the red or the green?|one|Singular → one.
            F|My phone is very old. I need a new ___.|one|Singular → one.
            F|I like the cakes, especially the chocolate ___.|ones|Plural → ones.
            F|These apples are better than the ___ from the market.|ones|Plural → ones.
            X|I like the red.|I like the red one.|Add one.
            X|These houses are older than the new one.|These houses are older than the new ones.|Plural → ones.
            X|Which do you want one?|Which one do you want?|Which one...?
            X|I lost my umbrella. I need to buy new.|I lost my umbrella. I need to buy a new one.|a new one.
            M|'Which bag is yours?' — 'The ___ by the door.'|one|ones|it|Singular → one.
            M|Choose the correct sentence.|I'll take the cheaper ones.|I'll take the cheaper one shoes.|I'll take the cheaper.|Plural → ones.
            A|I'll have the small one, please.
            A|Which ones are your children?
            T|Rewrite without repeating the noun.|I don't want this cup. Give me that cup.|I don't want this cup. Give me that one.|cup → one.
            T|Rewrite without repeating the noun.|My shoes are old. I want new shoes.|My shoes are old. I want new ones.|shoes → ones.
            W|Write a short dialogue in a shop where you choose between two things using one/ones.|Do you like this bag? Not really. I prefer the brown one. How much are the small ones?|12
        """),
        A2Topic("gr-a2-subject-object-q", 110, subjObjQ, "Who called you? / Who did you call?", """
            F|Who ___ (break) the window? — The children.|broke|Subject question → no did.
            F|Who ___ you meet at the party?|did|Object question → did.
            F|What ___ (happen) yesterday?|happened|Subject question → no did.
            F|What did she ___ (say)?|say|Object question → did + base verb.
            F|Who ___ (live) in that house?|lives|Subject question → verb with -s.
            F|Who ___ you call last night?|did|Object question → did.
            F|Which team ___ (win) the match?|won|Subject question → no did.
            F|What did you ___ (buy)?|buy|Object question → did + base verb.
            X|Who did call you?|Who called you?|Who = subject.
            X|What did happen?|What happened?|What = subject.
            X|Who you saw at the station?|Who did you see at the station?|Object → did.
            X|Who did win the game?|Who won the game?|Who = subject.
            X|What you want for dinner?|What do you want for dinner?|Object → do.
            M|'Somebody called you.' Ask about the person:|Who called you?|Who did call you?|Who did you call?|The caller = subject.
            M|'You called somebody.' Ask about the person:|Who did you call?|Who called you?|Who you called?|The person called = object.
            M|Choose the correct question.|Who wants tea?|Who does want tea?|Who do want tea?|Subject question.
            A|Who told you the news?
            A|What did the teacher say?
            T|Ask about the subject.|Anita made the cake.|Who made the cake?|Subject → no did.
            T|Ask about the object.|Anita made a cake.|What did Anita make?|Object → did.
            T|Ask about the subject.|Something broke.|What broke?|Subject → no did.
            W|Write two questions about yesterday: one subject question and one object question.|Who called you yesterday? What did you eat for dinner?|8
        """),
        A2Topic("gr-a2-so-neither", 111, soNeither, "So do I. Neither can I.", """
            F|'I like coffee.' — 'So ___ I.'|do|Present simple → do.
            F|'I'm tired.' — 'So ___ I.'|am|be → am.
            F|'I can swim.' — 'So ___ I.'|can|can → can.
            F|'I don't eat meat.' — '___ do I.'|Neither|Negative → Neither.
            F|'I didn't sleep well.' — 'Neither ___ I.'|did|Past → did.
            F|'I was late.' — 'So ___ I.'|was|be past → was.
            F|'I can't drive.' — 'Neither ___ I.'|can|can't → can.
            F|'I've been to Goa.' — 'So ___ I.'|have|have → have.
            X|'I love music.' — 'So I do.'|'I love music.' — 'So do I.'|Order: So do I.
            X|'I'm hungry.' — 'So do I.'|'I'm hungry.' — 'So am I.'|Same verb: am.
            X|'I don't like it.' — 'So don't I.'|'I don't like it.' — 'Neither do I.'|Negative → Neither do I.
            X|'I went to the party.' — 'So do I.'|'I went to the party.' — 'So did I.'|Past → did.
            M|'I can't cook.' — '___'|Neither can I.|So can I.|Neither can't I.|Negative → Neither can I.
            M|'She works in a bank.' — '___ my brother.'|So does|So do|So is|She works → So does.
            M|'I'm not ready.' — '___'|Neither am I.|Neither do I.|So am I not.|be negative → Neither am I.
            A|So do I.
            A|Neither did my brother.
            T|Agree with 'So'.|I like cricket.|So do I.|Present simple → So do I.
            T|Agree with 'Neither'.|I didn't see the film.|Neither did I.|Past negative → Neither did I.
            W|Write three short dialogues where you agree with So/Neither.|I'm hungry. So am I. I don't like rain. Neither do I. I can speak Telugu. So can I.|12
        """),
        A2Topic("gr-a2-movement", 120, movement, "into, out of, across, along, through, past", """
            F|She walked ___ the room and sat down.|into|Enter → into.
            F|He got ___ of the car.|out|Leave → out of.
            F|We ran ___ the road to catch the bus.|across|To the other side → across.
            F|The train went ___ a long tunnel.|through|In one side, out the other → through.
            F|Walk ___ the river for ten minutes.|along|Following a line → along.
            F|Go ___ the bank and turn left.|past|Go by → past.
            F|The cat climbed ___ the tree.|up|Higher → up.
            F|The children ran ___ the hill.|down|Lower → down.
            X|He got out the taxi.|He got out of the taxi.|out OF.
            X|She went in the shop and bought milk.|She went into the shop and bought milk.|Movement → into.
            X|We walked trough the forest.|We walked through the forest.|Spelling: through.
            X|The plane flew above of the clouds.|The plane flew above the clouds.;The plane flew over the clouds.|No 'of'.
            M|You go from one side of the street to the other. You walk:|across the street|along the street|into the street|across = to the other side.
            M|You enter the building. You walk:|into the building|out of the building|past the building|into = enter.
            M|Choose the correct direction.|Go along this road and take the second left.|Go along of this road.|Go through this road past.|along = following.
            A|The dog jumped into the water.
            A|We drove through the city centre.
            T|Use 'out of'.|She left the room quickly.|She went out of the room quickly.;She walked out of the room quickly.;She ran out of the room quickly.|leave → out of.
            T|Use 'across'.|They swam to the other side of the river.|They swam across the river.|across.
            W|Write directions from a bus stop to your house using three movement words.|Get off the bus and walk along the main road. Go past the temple and across the bridge. My house is the first one on the left.|15
        """),
        A2Topic("gr-a2-time-prep", 121, timePrep, "for two hours, since 2019, until six, during the film", """
            F|I've lived here ___ five years.|for|Period → for.
            F|She has worked here ___ 2020.|since|Starting point → since.
            F|The shop is open ___ ten o'clock.|until;till|Up to a time → until.
            F|Please don't talk ___ the film.|during|during + event.
            F|We work ___ nine to five.|from|from ... to.
            F|I waited ___ an hour.|for;about;over|Period → for.
            F|I haven't seen him ___ Monday.|since|Starting point → since.
            F|It rained ___ the night.|during;in;all;through|during + time/event.
            X|I've known her since ten years.|I've known her for ten years.;I have known her for ten years.|Period → for.
            X|He has lived here for 2018.|He has lived here since 2018.;He's lived here since 2018.|Starting point → since.
            X|I slept while the film.|I slept during the film.|during + noun.
            X|Wait here since I come back.|Wait here until I come back.|Up to a time → until.
            X|The bank is open from nine until to four.|The bank is open from nine to four.;The bank is open from nine until four.|from ... to/until.
            M|Choose the correct sentence.|We've been friends since school.|We've been friends for school.|We've been friends during school since.|since + starting point.
            M|Choose the correct sentence.|I studied for three hours.|I studied since three hours.|I studied during three hours.|Period → for.
            M|Choose the correct sentence.|I fell asleep during the lecture.|I fell asleep while the lecture.|I fell asleep for the lecture.|during + noun.
            A|I've worked here for two years.
            A|The museum is closed until Monday.
            T|Rewrite with 'since'.|I started living here in 2021.|I have lived here since 2021.;I've lived here since 2021.|since + start.
            T|Rewrite with 'for'.|I started this job two years ago and I still work here.|I have worked here for two years.;I've worked here for two years.;I have had this job for two years.|for + period.
            W|Write three sentences about your life with for, since and until.|I have lived in Guntur since 2015. I have studied English for six months. I usually work until six.|15
        """),
        A2Topic("gr-a2-adjective-prep", 122, adjPrep, "good at, interested in, afraid of, proud of", """
            F|She's very good ___ maths.|at|good at.
            F|I'm interested ___ photography.|in|interested in.
            F|My son is afraid ___ the dark.|of|afraid of.
            F|We're excited ___ the trip.|about|excited about.
            F|My parents are proud ___ me.|of|proud of.
            F|I'm worried ___ my exam.|about|worried about.
            F|Kerala is famous ___ its backwaters.|for|famous for.
            F|She's married ___ a doctor.|to|married to.
            F|Are you ready ___ the test?|for|ready for.
            F|I'm tired ___ waiting.|of|tired of.
            X|She's good in cooking.|She's good at cooking.;She is good at cooking.|good AT.
            X|I'm interested about history.|I'm interested in history.;I am interested in history.|interested IN.
            X|He's afraid from dogs.|He's afraid of dogs.;He is afraid of dogs.|afraid OF.
            X|She is married with an engineer.|She is married to an engineer.;She's married to an engineer.|married TO.
            X|This city is famous of its food.|This city is famous for its food.|famous FOR.
            M|Choose the correct sentence.|He's bad at spelling.|He's bad in spelling.|He's bad on spelling.|bad AT.
            M|Choose the correct sentence.|I'm angry with my brother.|I'm angry on my brother.|I'm angry at about my brother.|angry with + person.
            M|Choose the correct sentence.|This phone is different from mine.|This phone is different of mine.|This phone is different at mine.|different FROM.
            A|My sister is very good at drawing.
            A|Are you interested in cricket?
            T|Rewrite with 'good at'.|She plays chess very well.|She's good at chess.;She is good at chess.;She's good at playing chess.;She is good at playing chess.|good at + noun/-ing.
            T|Rewrite with 'afraid of'.|Snakes scare me.|I'm afraid of snakes.;I am afraid of snakes.|afraid of.
            W|Write three sentences about yourself with good at, interested in and afraid of.|I'm good at cooking. I'm interested in old films. I'm afraid of heights.|12
        """),
        A2Topic("gr-a2-relative", 130, relative, "the man who..., the bus which..., the film that...", """
            F|I have a friend ___ lives in Dubai.|who;that|People → who.
            F|This is the bus ___ goes to the airport.|which;that|Things → which.
            F|The film ___ we watched was very funny.|that;which|Things → that/which.
            F|The woman ___ called you is my aunt.|who;that|People → who.
            F|I lost the phone ___ my father gave me.|that;which|Things → that/which.
            F|Do you know the man ___ owns this shop?|who;that|People → who.
            F|The shop ___ sells the best sweets is near the station.|which;that|Things → which/that.
            X|The man which lives next door is a doctor.|The man who lives next door is a doctor.;The man that lives next door is a doctor.|People → who.
            X|The book who I read was boring.|The book which I read was boring.;The book that I read was boring.|Things → which/that.
            X|The girl who she sings is my sister.|The girl who sings is my sister.|Don't repeat the subject.
            X|I have a cousin who he works in a bank.|I have a cousin who works in a bank.|Don't repeat the subject.
            X|This is the hotel who we stayed at.|This is the hotel which we stayed at.;This is the hotel that we stayed at.|Things → which/that.
            M|Choose the correct sentence.|The teacher who taught me English was kind.|The teacher which taught me English was kind.|The teacher who she taught me English was kind.|People → who.
            M|Choose the correct sentence.|I bought a bag that was very cheap.|I bought a bag who was very cheap.|I bought a bag that it was very cheap.|Things → that.
            A|I know a girl who speaks five languages.
            A|This is the shop which sells fresh fish.
            C|I have a friend. He works in a hospital.|I have a friend who works in a hospital.;I have a friend that works in a hospital.|who for people.
            C|This is the train. It goes to Chennai.|This is the train which goes to Chennai.;This is the train that goes to Chennai.|which/that for things.
            C|The man is my uncle. He is wearing a hat.|The man who is wearing a hat is my uncle.;The man that is wearing a hat is my uncle.|who for people.
            W|Write three sentences describing people or things with who, which or that.|My sister is the person who helps me most. Biryani is the food which I love most. The phone that I use is three years old.|15
        """),
        A2Topic("gr-a2-articles", 131, articlesA2, "by bus, at home, the sea, play the guitar", """
            F|I go to work ___ bus.|by|by + transport, no article.
            M|Choose the correct sentence.|We had dinner at nine.|We had the dinner at nine.|We had a dinner at nine.|Meals → no article.
            F|She lives near ___ sea.|the|the sea.
            F|My brother plays ___ guitar.|the|Instruments → the.
            F|He is ___ home today.|at|at home (no article).
            F|They went to ___ cinema on Sunday.|the|the cinema.
            M|Choose the correct sentence.|I usually go to bed at eleven.|I usually go to the bed at eleven.|I usually go to a bed at eleven.|go to bed (no article).
            F|My uncle lives in ___ USA.|the|the USA.
            X|I go to the work by the car.|I go to work by car.|No article: go to work, by car.
            X|She lives in the India.|She lives in India.|Most countries → no article.
            X|We had a lunch at one.|We had lunch at one.|Meals → no article.
            X|He is at the home.|He is at home.;He's at home.|at home.
            X|I study the English at college.|I study English at college.|Subjects → no article.
            X|We swam in sea.|We swam in the sea.|the sea.
            M|Choose the correct sentence.|I go to school by bus.|I go to the school by the bus.|I go to school by a bus.|No article.
            M|Choose the correct sentence.|She plays the violin.|She plays violin the.|She plays a violin always.|Instruments → the.
            M|Choose the correct sentence.|I read it on the internet.|I read it on internet.|I read it on an internet.|the internet.
            A|We usually have breakfast at home.
            A|They travelled to the UK by plane.
            T|Correct the articles.|I go to the bed at the eleven.|I go to bed at eleven.|No article.
            W|Write three sentences about your daily routine with phrases like by bus, at home, go to work.|I go to work by bus. I have lunch at my desk. In the evening I stay at home and watch TV.|15
        """),
        A2Topic("gr-a2-it-subject", 132, itSubject, "It's raining. It takes an hour. It's nice to meet you.", """
            F|___ raining. Take an umbrella.|It's;It is|Weather → It's.
            F|___ takes 20 minutes to walk to the station.|It|How long → It takes.
            F|___ ten o'clock.|It's;It is|Time → It's.
            F|It's five kilometres ___ here to the beach.|from|from ... to.
            F|___ important to drink water.|It's;It is|It's + adjective + to.
            F|How long does ___ take to get to Pune?|it|How long does it take...?
            F|___ very cold in Shimla in winter.|It's;It is|Weather → It's.
            F|It ___ an hour by bus.|takes|It takes + time.
            X|Is raining today.|It is raining today.;It's raining today.|Add it.
            X|Is very hot in Chennai.|It is very hot in Chennai.;It's very hot in Chennai.|Add it.
            X|Takes two hours to get there.|It takes two hours to get there.|Add it.
            X|Is nice to meet you.|It is nice to meet you.;It's nice to meet you.|Add it.
            X|How long it takes to cook rice?|How long does it take to cook rice?|How long does it take...?
            M|Choose the correct sentence.|It's difficult to learn a new language.|Is difficult to learn a new language.|Difficult is to learn a new language.|It's + adjective + to.
            M|Choose the correct question.|How far is it to the airport?|How far it is to the airport?|How far is to the airport?|How far is it...?
            M|Choose the correct sentence.|It takes me an hour to get to work.|It takes me an hour for get to work.|Takes me an hour to get to work.|It takes + person + time + to.
            A|It takes ten minutes to get there.
            A|It is easy to make tea.
            T|Rewrite with 'It takes'.|I need 30 minutes to cook dinner.|It takes me 30 minutes to cook dinner.;It takes 30 minutes to cook dinner.|It takes + time.
            T|Rewrite with 'It's'.|To learn English is useful.|It's useful to learn English.;It is useful to learn English.|It's + adjective + to.
            W|Write three sentences about your journey to work or college with 'It's' and 'It takes'.|It's about eight kilometres from my house to the office. It takes forty minutes by bus. It's very crowded in the morning.|15
        """),
    )
}
