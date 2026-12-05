package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Skill

/** More A1 examination-only items, grouped by rule (format: see A1Bank). */
internal object A1ExamBank2 {

    private fun section(prefix: String, skill: Skill, cat: MistakeCategory, rules: List<String>, text: String): List<Exercise> {
        val ex = Ex("exam-a1-$prefix", skill, A1, cat, rules)
        A1Bank.parse(ex, text, prefix)
        return ex.list
    }

    private val grammar = listOf(
        Triple("present-simple-be", MistakeCategory.TENSES, """
            F|The keys ___ in my pocket.|are|Plural → are.
            X|My office are on the second floor.|My office is on the second floor.|One office → is.
            M|'Are they brothers?' — 'Yes, they ___.'|are|is|do|Short answer: Yes, they are.
            T|Make a question.|The museum is open today.|Is the museum open today?|Be first.
        """),
        Triple("sva", MistakeCategory.SUBJECT_VERB_AGREEMENT, """
            F|My cousin ___ (drive) a lorry.|drives|He + -s.
            F|The children ___ (go) to bed at nine.|go|Plural → no -s.
            X|She finish work at five.|She finishes work at five.|-sh → -es.
            X|My parents loves gardening.|My parents love gardening.|Plural → no -s.
        """),
        Triple("negatives", MistakeCategory.QUESTIONS_NEGATIVES, """
            F|We ___ (not / watch) TV in the morning.|don't watch;do not watch|We → don't + base verb.
            X|My sister not like onions.|My sister doesn't like onions.;My sister does not like onions.|She → doesn't.
            T|Make it negative.|The baby sleeps well.|The baby doesn't sleep well.;The baby does not sleep well.|doesn't + base verb.
        """),
        Triple("questions-do", MistakeCategory.QUESTIONS_NEGATIVES, """
            F|___ your children go to school by bus?|Do|Plural → Do.
            X|Does your friends play cricket?|Do your friends play cricket?|Plural → do.
            T|Make a question.|Your mother speaks Urdu.|Does your mother speak Urdu?|Does + subject + base verb.
        """),
        Triple("an-vs-a", MistakeCategory.ARTICLES, """
            F|He is ___ electrician.|an|Vowel sound → an.
            F|I bought ___ umbrella yesterday.|an|Vowel sound → an.
            X|She has a interesting job.|She has an interesting job.|Vowel sound → an.
        """),
        Triple("articles", MistakeCategory.ARTICLES, """
            F|Please turn off ___ TV.|the|The TV we both know.
            X|My uncle is farmer.|My uncle is a farmer.|Jobs need a/an.
            M|Choose the correct sentence.|We go to the cinema on Fridays.|We go to cinema on Fridays.|We go to a cinemas on Fridays.|go to the cinema.
        """),
        Triple("plural-nouns", MistakeCategory.SINGULAR_PLURAL, """
            F|The farmer has twenty ___ (sheep).|sheep|sheep → sheep.
            F|I need two ___ (pencil).|pencils|Add -s.
            X|There are four wifes in the story.|There are four wives in the story.|wife → wives.
            M|Choose the correct plural.|cities|citys|cityes|y → ies.
        """),
        Triple("pronouns", MistakeCategory.PRONOUNS, """
            F|My parents sold ___ car last year.|their|Belonging to them → their.
            X|Me and my wife live in Pune.|My wife and I live in Pune.|Subject → I.
            M|Choose the correct sentence.|Is this pen yours or mine?|Is this pen your or my?|Is this pen yours or my?|Alone → yours, mine.
        """),
        Triple("prep-place", MistakeCategory.PREPOSITIONS, """
            F|There's a picture ___ the wall.|on|Surface → on.
            F|My flat is ___ the third floor.|on|Floors → on.
            X|We stayed in home all day.|We stayed at home all day.|at home.
        """),
        Triple("prep-time", MistakeCategory.PREPOSITIONS, """
            F|I always feel sleepy ___ the afternoon.|in|Parts of the day → in.
            X|My course starts in Monday.|My course starts on Monday.|Days → on.
        """),
        Triple("there-is-are", MistakeCategory.SUBJECT_VERB_AGREEMENT, """
            F|There ___ a lot of traffic today.|is|'Traffic' is uncountable → is.
            X|There is many good shops here.|There are many good shops here.|Plural → are.
        """),
        Triple("demonstratives", MistakeCategory.WORD_CHOICE, """
            F|___ are my new glasses. (I'm holding them.)|These|Plural, near → these.
            X|Who is those woman?|Who is that woman?|Singular → that.
        """),
        Triple("possessive-s", MistakeCategory.PRONOUNS, """
            F|That's my ___ (neighbour) dog.|neighbour's|Owner + 's.
            X|Where is the doctor room?|Where is the doctor's room?|Owner + 's.
        """),
        Triple("have-got", MistakeCategory.SUBJECT_VERB_AGREEMENT, """
            F|My flat ___ got a balcony.|has|It → has got.
            X|Has you got any brothers?|Have you got any brothers?|You → have.
        """),
        Triple("can-ability", MistakeCategory.MODALS, """
            F|My grandmother can't ___ (hear) very well.|hear|can't + base verb.
            X|Can he speaks Tamil?|Can he speak Tamil?|can + base verb.
        """),
        Triple("imperatives", MistakeCategory.SENTENCE_STRUCTURE, """
            F|___ your seat belt, please.|Fasten;Wear|Instruction → base verb.
            X|Not forget your passport!|Don't forget your passport!;Do not forget your passport!|Negative → don't.
        """),
        Triple("adverbs-frequency", MistakeCategory.WORD_ORDER, """
            X|They come never on time.|They never come on time.|Before the main verb.
            A|My boss is always in a hurry.
        """),
        Triple("like-ing", MistakeCategory.CLAUSES, """
            F|Do you enjoy ___ (cook)?|cooking|enjoy + -ing.
            X|She would like learn French.|She would like to learn French.;She'd like to learn French.|would like + to.
        """),
        Triple("wh-questions", MistakeCategory.QUESTIONS_NEGATIVES, """
            F|___ is the post office? — On Main Road.|Where|Place → where.
            X|What time you get up?|What time do you get up?|Add do.
            T|Ask about the reason.|She is crying because she is tired.|Why is she crying?|Reason → why.
        """),
        Triple("some-any", MistakeCategory.WORD_CHOICE, """
            F|There isn't ___ juice left.|any|Negative → any.
            F|I'd like ___ information, please.|some|Requests → some.
            X|Have you got some money? (question)|Have you got any money?|Question → any.
        """),
        Triple("adjectives", MistakeCategory.WORD_ORDER, """
            X|They have a house new.|They have a new house.|Adjective before the noun.
            A|It was a really hot day.
        """),
        Triple("was-were", MistakeCategory.TENSES, """
            F|Where ___ you on Sunday?|were|You → were.
            X|The doctors was very helpful.|The doctors were very helpful.|Plural → were.
            T|Change to the past.|My father is a pilot.|My father was a pilot.|is → was.
        """),
        Triple("telling-time", MistakeCategory.PREPOSITIONS, """
            F|We have a test ___ Friday morning.|on|Day + part of day → on.
            M|It's 1:45. You say:|It's quarter to two.|It's quarter past one.|It's two to quarter.|15 minutes before two.
        """),
        Triple("object-pronouns", MistakeCategory.PRONOUNS, """
            F|My son is ill. I'm taking ___ to the doctor.|him|After a verb → him.
            X|Could you show I the way?|Could you show me the way?|After a verb → me.
        """),
    )

    private val sentence = """
        A|My father works in a factory near the river.
        A|We usually have dinner at eight.
        A|Is there a chemist near here?
        A|The shop was closed, so we went home.
        X|Every day she cooks at home dinner.|She cooks dinner at home every day.;Every day, she cooks dinner at home.|Object → place → time.
        X|My brother he is a pilot.|My brother is a pilot.|One subject.
        X|Is very noisy here.|It is very noisy here.;It's very noisy here.|Add 'it'.
        X|i live in kakinada.|I live in Kakinada.|Capitals: I and place names.
        C|The hotel was clean. The hotel was cheap.|The hotel was clean and cheap.;The hotel was clean and it was cheap.|Similar ideas → and.
        C|I wanted to call you. I didn't have your number.|I wanted to call you, but I didn't have your number.;I wanted to call you but I didn't have your number.|Contrast → but.
        C|He was hungry. He ate two plates of rice.|He was hungry, so he ate two plates of rice.;He ate two plates of rice because he was hungry.;He was hungry so he ate two plates of rice.|Result → so.
        T|Make a question.|They are on holiday.|Are they on holiday?|Be first.
        T|Make it negative.|She likes her job.|She doesn't like her job.;She does not like her job.|doesn't + base verb.
        M|Which sentence is correct?|We met our friends at the park on Sunday.|We met at the park on Sunday our friends.|Our friends we met on Sunday at the park.|Object → place → time.
        M|Which sentence is correct?|Why are you late?|Why you are late?|Why late are you?|Be before the subject.
    """

    private val vocabulary = """
        F|I'm cold. Can you close the ___?|window;door|Keep the cold out.
        F|My brother's daughter is my ___.|niece|Your sibling's daughter → niece.
        F|We wait for the train on the ___.|platform|Where trains stop.
        F|The opposite of 'heavy' is ___.|light|heavy ↔ light.
        F|You cut paper with ___.|scissors|Scissors cut paper.
        F|I can't find my ___. I need to pay for the bus.|wallet;purse|You keep money in a wallet.
        F|Doctors work in a hospital, and teachers work in a ___.|school|Teachers → school.
        F|I brush my teeth with a ___.|toothbrush|Brush for teeth.
        M|Which word is a vegetable?|onion|mango|bread|An onion is a vegetable.
        M|Which word means 'very good'?|excellent|terrible|boring|excellent = very good.
        M|Which is a part of the body?|knee|knife|key|The knee is part of the leg.
        M|What do you use to call someone?|a phone|a towel|a fridge|phone → call.
        M|What is the opposite of 'buy'?|sell|pay|spend|buy ↔ sell.
        M|What is the opposite of 'always'?|never|often|usually|always ↔ never.
        M|Where do you sleep?|in the bedroom|in the garage|in the kitchen sink|bedroom → sleep.
        F|I'm going to the ___ to buy some medicine.|pharmacy;chemist|Medicine → pharmacy.
        F|My sister's husband is my brother-in-___.|law|brother-in-law.
        F|You need a ___ to open this door.|key|A key opens a lock.
        F|We dry our hands with a ___.|towel|You dry with a towel.
        F|It's dark. Please turn on the ___.|light;lamp|Light helps you see.
        M|Which word is a colour?|purple|pencil|pillow|Purple is a colour.
        M|What is the opposite of 'remember'?|forget|know|think|remember ↔ forget.
        M|Which one is a place to swim?|a swimming pool|a library|a post office|swim → pool.
        M|'I'm exhausted' means:|I'm very tired.|I'm very hungry.|I'm very happy.|exhausted = very tired.
        M|Which one do you use to tell the time?|a watch|a wallet|a window|watch → time.
    """

    private val listening = """
        D|My brother works in a hotel.
        D|The bus stop is opposite the bank.
        D|Can I have the bill, please?
        D|We don't have any milk.;We do not have any milk.
        L|The concert starts at half past eight.|The concert starts at half past ___.|eight;8|Listen for the time.
        L|My aunt lives in Kolkata with her two daughters.|My aunt lives in ___.|Kolkata|Listen for the city.
        L|These shoes are one thousand five hundred rupees.|The shoes are ___ rupees.|1500;1,500;one thousand five hundred|Listen for the price.
        L|I'm sorry, Doctor Reddy isn't here on Wednesdays.|Doctor Reddy isn't here on ___.|Wednesdays;Wednesday|Listen for the day.
        Q|Hi, it's Neha. I'm at the cinema, but the film is sold out. Let's go to a restaurant instead.|What is the problem?|There are no tickets for the film.|Neha is late.|The restaurant is closed.|'the film is sold out'.
        Q|Excuse me, where's the library? — Take the second street on the right. It's next to the post office.|Where is the library?|Next to the post office|Opposite the post office|On the first street|'next to the post office'.
        Q|The train to Hyderabad is now leaving from platform seven, not platform two.|Which platform does the train leave from?|7|2|11|'platform seven, not platform two'.
        Q|I usually get up at six, but on Sundays I sleep until nine.|When does the speaker get up on Sundays?|At nine|At six|At seven|'on Sundays I sleep until nine'.
        Q|Would you like tea or coffee? — Coffee, please, with milk but no sugar.|How does the person want the coffee?|With milk, no sugar|With sugar, no milk|Black|'with milk but no sugar'.
        Q|My sister is a doctor. She works at night, so she sleeps in the day.|When does the sister sleep?|In the day|At night|In the evening only|'she sleeps in the day'.
        Q|The museum is open every day except Monday, from ten to five.|When is the museum closed?|On Mondays|On Sundays|Every evening after three|'every day except Monday'.
        Q|For your appointment, please bring your ID card and arrive ten minutes early.|What should you bring?|An ID card|A photo|Some money|'please bring your ID card'.
    """

    val items: List<Exercise> =
        grammar.flatMap { (rule, cat, text) -> section("gr2-$rule", Skill.GRAMMAR, cat, listOf(rule), text) } +
            section("sc2", Skill.SENTENCE, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order"), sentence) +
            section("vo2", Skill.VOCABULARY, MistakeCategory.VOCABULARY, emptyList(), vocabulary) +
            section("li", Skill.LISTENING, MistakeCategory.VOCABULARY, emptyList(), listening)
}
