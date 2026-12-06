package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section H (syllabus 58–66): nouns, articles, determiners and modifiers. */
internal object B2GrammarNouns {

    private val articles = rule("b2-articles-advanced", "Articles: generic meaning, institutions and special cases", B2, ARTICLES,
        "B2 article choices depend on whether we mean things in general, a specific example, or an institution's purpose.",
        """
        General plural / uncountable → no article: Dogs are loyal. / Money doesn't bring happiness.
        the + singular for a whole type (formal): The tiger is an endangered animal. / The smartphone changed our lives.
        Institutions used for their main purpose → no article: go to school / hospital / prison / university / church; be in bed / court.
        The building or a visit for another purpose → the: My mother went to the school to meet the teacher.
        Unique things and some places: the sun, the internet, the Himalayas, the Ganga, the UK; but India, Mount Everest, Lake Victoria.
        """,
        listOf("Elephants have excellent memories.", "The bicycle is the most efficient form of transport.", "My uncle is in hospital after an accident.", "I went to the hospital to visit him."),
        listOf("The money can't buy happiness." to "Money in general → no article: Money can't buy happiness.",
            "My father is in the hospital as a patient. (British English)" to "In British English: My father is in hospital.",
            "We climbed the Mount Everest." to "No article with Mount + name: We climbed Mount Everest."),
        "Essays, general statements, talking about hospitals, schools and travel.",
        "General → no article · whole type → the + singular · institution's purpose → no article · building → the.")

    private val collective = rule("b2-collective-nouns-agreement", "Collective nouns and agreement", B2, SUBJECT_VERB_AGREEMENT,
        "Some nouns describe groups or look plural but are singular. Verb agreement with them needs care.",
        """
        Group nouns (team, family, government, staff, company): singular or plural verb in British English. The team is / are playing well.
        Always plural: police, people, cattle, the staff (when meaning individuals). The police are investigating.
        Look plural but singular: news, maths, physics, athletics. The news is good.
        a number of + plural verb (= many): A number of students were absent.
        the number of + singular verb: The number of students has increased.
        Amounts as one unit → singular: Ten thousand rupees is a lot of money. / Two hours is enough.
        """,
        listOf("The police have arrested two men.", "The news was a shock to everyone.", "A number of complaints have been received.", "Five kilometres is a long way to walk."),
        listOf("The police is looking for the thief." to "police is plural: The police are looking.",
            "The news are very bad." to "news is singular: The news is very bad.",
            "The number of tourists have doubled." to "the number of + singular: The number of tourists has doubled."),
        "News reports, describing groups, statistics and amounts.",
        "police / people → plural · news / maths → singular · a number of → plural · the number of → singular.")

    private val quantifiersAdv = rule("b2-quantifiers-advanced", "Quantifiers: each, every, whole, a great deal of, the majority of", B2, ARTICLES,
        "B2 quantifiers are more precise and more formal.",
        """
        each (individually, two or more) vs every (all together, three or more): Each student received a certificate. / Every room has a view.
        each of + plural noun + singular verb: Each of the rooms has a balcony.
        all vs whole: all the day / the whole day (whole + singular countable): I spent the whole morning cleaning.
        a great deal of / a large amount of + uncountable: a great deal of money / time.
        a large number of + plural: a large number of people.
        the majority of / most of + plural noun → plural verb: The majority of people agree.
        """,
        listOf("Each of the children was given a present.", "We spent the whole weekend at the beach.", "The project took a great deal of time.", "The majority of voters support the plan."),
        listOf("Each of the students have a laptop." to "each of + singular verb: Each of the students has a laptop.",
            "A great deal of people came." to "Countable → a large number of people.",
            "I read all the book." to "Singular countable → the whole book."),
        "Reports, essays, formal speaking, describing statistics.",
        "each of + singular verb · the whole + singular · a great deal of + uncountable · a large number of + plural.")

    private val compoundNouns = rule("b2-compound-nouns-possessives", "Compound nouns, possessives and measurement phrases", B2, WORD_CHOICE,
        "English often uses noun + noun or possessive forms instead of 'of' phrases.",
        """
        Noun + noun (the first noun is like an adjective, singular): a bus stop, a shoe shop, a ten-minute walk, a five-star hotel.
        Number + noun as an adjective → singular, often hyphenated: a two-hour meeting (NOT two-hours), a three-year-old girl.
        Time possessives: a week's holiday, two weeks' notice, today's news, in a month's time.
        's for people and animals; of for things: my sister's car / the end of the film / the roof of the house.
        Double possessive: a friend of mine, a cousin of Ravi's.
        """,
        listOf("It's a twenty-minute drive to the airport.", "She gave two weeks' notice.", "He's a friend of my brother's.", "The legs of the table are broken."),
        listOf("It's a two-hours flight." to "Compound adjective → singular: a two-hour flight.",
            "She's a friend of me." to "Double possessive: a friend of mine.",
            "The film's end was sad." to "Things → of: The end of the film was sad."),
        "Describing distances and times, travel, work, everyday descriptions.",
        "a ten-minute walk · a week's holiday · a friend of mine · the end of the film.")

    private val comparisonAdv = rule("b2-comparison-advanced", "Comparison: by far, nowhere near, twice as ... as, the ... the ...", B2, WORD_CHOICE,
        "B2 comparisons show exactly how big the difference is.",
        """
        Big difference: far / considerably / significantly / a great deal + comparative: far cheaper, considerably bigger.
        Superlative emphasis: by far the + superlative: She's by far the best player.
        Not at all similar: nowhere near as / not nearly as + adjective + as: The sequel is nowhere near as good as the original.
        Equal: every bit as / just as: The new phone is every bit as fast.
        Multiples: twice / three times as + adjective + as: Our flat is twice as big as theirs.
        Parallel change: The + comparative, the + comparative: The longer you wait, the harder it gets.
        """,
        listOf("This route is considerably shorter.", "Goa is by far the most popular beach destination.", "The test was nowhere near as hard as I expected.", "The more you read, the better your vocabulary becomes."),
        listOf("This is the by far best restaurant." to "Word order: by far the best restaurant.",
            "Petrol is twice expensive as last year." to "twice as + adjective + as: twice as expensive as.",
            "The more I study, the more I learn better." to "The more I study, the better I learn."),
        "Comparing products, places, statistics and experiences.",
        "far / considerably + comparative · by far the + superlative · nowhere near as · twice as ... as · the ...er, the ...er.")

    private val adjOrder = rule("b2-adjective-order-compound", "Adjective order and compound adjectives", B2, WORD_ORDER,
        "When we use several adjectives, they follow a natural order. Compound adjectives join words with a hyphen.",
        """
        Order: opinion → size → age → shape → colour → origin → material → purpose + noun.
        a lovely big old wooden house / a small round Japanese tea cup.
        Compound adjectives: well-known, hard-working, good-looking, open-minded, time-consuming, last-minute, English-speaking.
        Before the noun they usually have a hyphen: a well-paid job / a part-time job. After be often without: The job is well paid.
        """,
        listOf("She bought a beautiful long red silk sari.", "He's a kind-hearted, hard-working man.", "We stayed in a charming little old hotel.", "It was a last-minute decision."),
        listOf("a wooden old big table" to "Order: a big old wooden table.",
            "a red Italian beautiful car" to "Order: a beautiful red Italian car.",
            "a well paid job" to "Hyphen before the noun: a well-paid job."),
        "Describing people, products and places in detail, writing reviews and stories.",
        "Opinion, size, age, shape, colour, origin, material, purpose · hyphenate compound adjectives before nouns.")

    private val degree = rule("b2-adverbs-of-degree", "Adverbs of degree: quite, rather, fairly, pretty", B2, WORD_CHOICE,
        "These adverbs make adjectives weaker or stronger, and they carry different attitudes.",
        """
        fairly = moderately (often neutral or slightly negative): The film was fairly good.
        quite + normal adjective = fairly: It's quite cold today. / quite + extreme adjective = completely: You're quite right. / It's quite impossible.
        rather = more than expected, often negative: The test was rather difficult. (positive surprise also possible: rather good)
        pretty (informal) = quite / very: The food was pretty good.
        Word order: quite a + adjective + noun (quite a long time); a fairly / rather / pretty + adjective + noun (a fairly long time).
        """,
        listOf("The hotel was fairly comfortable.", "I'm quite sure I locked the door.", "The meeting was rather long.", "That's quite a good idea."),
        listOf("It was a quite good film." to "Word order: quite a good film.",
            "I'm fairly exhausted." to "Extreme adjective → quite / absolutely exhausted.",
            "The exam was rather easy, so I'm happy!" to "Normally 'rather' is negative: The exam was quite / fairly easy."),
        "Giving balanced opinions, reviews, polite criticism.",
        "fairly < quite < rather / pretty · quite + extreme adjective = completely · quite a + adjective + noun.")

    private val prepIt = rule("b2-preparatory-it-there", "Preparatory it and there: It's no use, There's no point, It's worth", B2, SENTENCE_STRUCTURE,
        "Many fixed expressions start with it or there and continue with -ing or to + verb.",
        """
        It's no use / no good + -ing: It's no use complaining.
        There's no point (in) + -ing: There's no point waiting — the shop is closed.
        It's (not) worth + -ing: The museum is worth visiting. / It's not worth repairing.
        There's no need to + verb: There's no need to shout.
        It takes (someone) + time + to + verb: It took me three hours to get there.
        It's time / It's a shame / It's a pity + that-clause or to + verb: It's a shame you can't come.
        """,
        listOf("It's no use crying about it now.", "There's no point in buying a new car.", "This book is well worth reading.", "It takes about an hour to get to the airport."),
        listOf("It's no use to complain." to "It's no use + -ing: It's no use complaining.",
            "There's no point to wait." to "There's no point (in) + -ing: There's no point waiting.",
            "This film is worth to see." to "worth + -ing: This film is worth seeing."),
        "Giving advice, expressing frustration, recommending, talking about time.",
        "It's no use + -ing · There's no point (in) + -ing · worth + -ing · no need to · It takes + time + to.")

    private val theAdjective = rule("b2-the-adjective-nationality", "the + adjective and nationality words", B2, ARTICLES,
        "We use the + adjective to talk about groups of people. Nationality words have special forms.",
        """
        the + adjective = a group of people (plural verb): the rich, the poor, the elderly, the young, the unemployed, the homeless, the disabled.
        The elderly need more support. (NOT the elderlies)
        For one person, use a noun: an elderly man / a homeless person.
        Nationalities ending in -sh, -ch, -ese, -ss: the British, the French, the Japanese, the Swiss (plural verb).
        Other nationalities use a plural noun: the Indians, the Americans, the Germans.
        """,
        listOf("The government should help the unemployed.", "The young often have very different ideas.", "The Japanese are famous for their politeness.", "Indians love cricket."),
        listOf("The rich is getting richer." to "the + adjective → plural verb: The rich are getting richer.",
            "The poors need help." to "No -s: the poor.",
            "A homeless was sleeping outside." to "One person → a homeless man / a homeless person."),
        "Essays about society, discussions of politics and culture.",
        "the + adjective = group (plural, no -s) · the French / the Japanese · the Indians / the Germans.")

    val rules = listOf(articles, collective, quantifiersAdv, compoundNouns, comparisonAdv, adjOrder, degree, prepIt, theAdjective)

    val topics = listOf(
        B2Topic("gr-b2-articles-advanced", 58, articles, "Elephants have excellent memories. My uncle is in hospital.", """
            F|___ Nile is the longest river in Africa.|The|the + rivers.
            F|___ tiger is an endangered animal. (the whole type)|The|the + singular for a type.
            F|My uncle is in ___ after a car accident. (as a patient, British)|hospital|Institution → no article.
            F|My mother went to ___ school to meet my teacher.|the|The building for another purpose.
            F|She plays ___ violin in the city orchestra.|the|the + musical instruments.
            F|The Ganga flows into ___ Bay of Bengal.|the|the with seas and bays.
            F|We spent a week in ___ Netherlands last spring.|the|the + plural country names.
            F|___ smartphone has changed the way we live. (the invention)|The|the + singular for an invention.
            F|The lawyer went to ___ prison to meet her client.|the|The building for another purpose.
            F|We travelled across ___ Himalayas by bus.|the|the with mountain ranges.
            F|It was ___ honour to meet the President.|an|an + vowel sound (silent h).
            F|___ music at the wedding was too loud. (specific)|The|Specific → the.
            X|The money can't buy happiness.|Money can't buy happiness.|General → no article.
            X|We climbed the Mount Everest.|We climbed Mount Everest.|No article.
            X|My sister goes to the university in Delhi as a student.|My sister goes to university in Delhi.;My sister is at university in Delhi.|Institution → no article.
            X|The dogs are loyal animals. (in general)|Dogs are loyal animals.|General plural → no article.
            X|I'm going to the bed now.|I'm going to bed now.|Fixed phrase.
            X|Life of a soldier is hard.|The life of a soldier is hard.|Specific with of → the.
            X|We visited the India last year.|We visited India last year.|Most countries → no article.
            X|Internet has changed everything.|The internet has changed everything.|the internet.
            M|Which sentence talks about cats in general?|Cats are independent animals.|The cats are independent animals.|A cats are independent animals.|General plural → no article.
            M|Choose the correct sentence.|My grandfather is in hospital.|My grandfather is in a hospital bed the.|My grandfather is in the hospital bed in.|Institution.
            M|Choose the correct sentence.|The computer has changed modern life.|Computer has changed modern life.|A computer have changed modern life.|the + singular for a type.
            M|Choose the correct sentence.|They live near the Arabian Sea.|They live near Arabian Sea.|They live near an Arabian Sea.|the + sea.
            M|'My brother went to the church to fix the roof.' Why 'the'?|He went to the building, not for a service.|He went to pray.|Every church is the same.|Building → the.
            M|Choose the correct sentence.|Children need love and attention.|The children need the love and attention in general.|A children need love and attention.|General.
            A|Elephants never forget.
            A|My cousin is studying at university.
            A|The bicycle is a cheap and healthy way to travel.
            A|We sailed across the Indian Ocean.
            A|I'll be in bed by ten tonight.
            T|Correct the articles.|The life is short, so enjoy it.|Life is short, so enjoy it.|General → no article.
            T|Correct the articles.|She is in the prison for stealing. (as a prisoner)|She is in prison for stealing.|Institution.
            T|Correct the articles.|We visited Taj Mahal and Red Fort.|We visited the Taj Mahal and the Red Fort.|the + famous buildings.
            T|Rewrite to talk about the whole type with 'the'.|Mobile phones have changed communication.|The mobile phone has changed communication.|the + singular.
            T|Correct the articles.|He goes to the church every Sunday to pray.|He goes to church every Sunday to pray.|Institution's purpose.
            T|Correct the articles.|The education is very important.|Education is very important.|General uncountable.
            C|Your friend is a patient at a hospital (British English). Say this.|My friend is in hospital.|Institution.
            C|Make a general statement about honesty being important.|Honesty is very important.;Honesty is important.|General uncountable.
            C|Say that the whale is the largest animal on Earth (the whole type).|The whale is the largest animal on Earth.;The blue whale is the largest animal on Earth.|the + singular.
            O|Put the paragraph in order.|The bicycle is one of the greatest inventions in history.;People use bicycles to go to school and work.;Cycling is good for health.;And bicycles don't pollute the environment.|Topic (type), use, health, environment.
            W|Write two general statements about animals or things, without 'the'.|Dogs are very loyal. Coffee helps people stay awake.|7
            W|Write a sentence about an institution used for its purpose (school, hospital, prison, university).|My younger brother starts school next June.|5
            W|Write a sentence about a famous place that needs 'the'.|We took a boat trip on the Ganga in Varanasi.|8
            """),
        B2Topic("gr-b2-collective-nouns-agreement", 59, collective, "The police have arrested two men. The news was a shock.", """
            F|The police ___ (be) looking for the driver.|are|police → plural.
            F|The news ___ (be) very encouraging.|is;was|news → singular.
            F|A number of students ___ (be) absent today.|are;were|a number of → plural.
            F|The number of tourists ___ (have) doubled since 2015.|has|the number of → singular.
            F|Maths ___ (be) my favourite subject.|is;was|maths → singular.
            F|Ten thousand rupees ___ (be) too much for a phone like that.|is|Amount as one unit.
            F|People ___ (be) always complaining about the weather.|are|people → plural.
            F|Physics ___ (be) a difficult subject.|is|physics → singular.
            F|Two hours ___ (be) enough time to finish the test.|is|Time as one unit.
            F|The cattle ___ (be) grazing in the field.|are;were|cattle → plural.
            F|Athletics ___ (be) very popular in Kenya.|is|athletics → singular.
            F|The staff ___ (be) very helpful during our stay.|were;was;are;is|staff → plural or singular.
            X|The police is looking for the thief.|The police are looking for the thief.|police → plural.
            X|The news are very bad.|The news is very bad.|news → singular.
            X|The number of tourists have doubled.|The number of tourists has doubled.|the number of → singular.
            X|A number of people was injured.|A number of people were injured.|a number of → plural.
            X|Economics are a popular subject.|Economics is a popular subject.|economics → singular.
            X|Five kilometres are a long way to walk.|Five kilometres is a long way to walk.|Distance as one unit.
            X|The people is very friendly here.|The people are very friendly here.|people → plural.
            X|Fifty rupees are not much money.|Fifty rupees is not much money.|Amount → singular.
            M|Choose the correct sentence.|The police have closed the road.|The police has closed the road.|The polices have closed the road.|police → plural.
            M|Choose the correct sentence.|The news was announced at noon.|The news were announced at noon.|The newses was announced at noon.|news → singular.
            M|Choose the correct sentence.|A number of complaints have been received.|A number of complaints has been received.|The number of complaints have been received.|a number of → plural.
            M|Choose the correct sentence.|The number of cars on the road is increasing.|The number of cars on the road are increasing.|A number of cars on the road is increasing.|the number of → singular.
            M|Choose the correct sentence.|Three years is a long time to wait.|Three years are a long time to wait.|Three year is a long time to wait.|Time as one unit.
            M|Which noun takes a singular verb?|mathematics|police|people|Subjects ending in -ics → singular.
            A|The police are investigating the robbery.
            A|The news is on at nine o'clock.
            A|A number of employees have resigned.
            A|The number of students has fallen this year.
            A|Twenty minutes is plenty of time.
            T|Correct the verb.|The police wants to speak to you.|The police want to speak to you.|police → plural.
            T|Correct the verb.|The news about the economy are worrying.|The news about the economy is worrying.|news → singular.
            T|Rewrite with 'A number of'.|Many people have complained about the noise.|A number of people have complained about the noise.|a number of → plural.
            T|Rewrite with 'The number of'.|There are more cyclists than before.|The number of cyclists has increased.|the number of → singular.
            T|Correct the verb.|Two hundred rupees are too expensive for a coffee.|Two hundred rupees is too expensive for a coffee.;Two hundred rupees is too much for a coffee.|Amount → singular.
            T|Correct the verb.|Statistics are my most difficult subject.|Statistics is my most difficult subject.|Subject → singular.
            C|Report that the police caught the thief.|The police have caught the thief.;The police caught the thief.|police → plural.
            C|Say that ten kilometres is too far for you to walk.|Ten kilometres is too far for me to walk.|Distance → singular.
            C|Report that the number of road accidents has gone down.|The number of road accidents has gone down.;The number of road accidents has fallen.|the number of → singular.
            O|Put the news report in order.|The police are searching for a missing teenager.;A number of volunteers have joined the search.;The news has shocked the small town.;The number of people helping is growing every hour.|Event, volunteers, reaction, update.
            W|Write two sentences using 'the police' and 'the news'.|The police are checking every car at the border. The news was on every channel.|12
            W|Write a sentence with 'the number of' about a change.|The number of people working from home has increased.|7
            W|Write a sentence about an amount of money or time as one unit.|Five hundred rupees is a fair price for this book.|8
            """),
        B2Topic("gr-b2-quantifiers-advanced", 60, quantifiersAdv, "Each of the rooms has a balcony. The whole weekend. A great deal of time.", """
            F|Each of the rooms ___ (have) a sea view.|has|each of + singular verb.
            F|We spent the ___ weekend at the beach.|whole|the whole + singular.
            F|The project took a great ___ of time.|deal|a great deal of + uncountable.
            F|The ___ of voters support the plan.|majority|the majority of + plural verb.
            F|A large ___ of people attended the concert.|number|a large number of + plural.
            F|___ student received a certificate. (individually)|Each;Every|each / every + singular.
            F|___ room in the hotel has air conditioning.|Every;Each|every + singular.
            F|She ate the ___ pizza by herself!|whole|the whole + singular countable.
            F|I've spent a great deal ___ money on this car.|of|a great deal of.
            F|___ of the two candidates was given ten minutes.|Each|each (two or more).
            F|A large ___ of water is wasted every day.|amount|a large amount of + uncountable.
            F|The majority of the staff ___ (be) happy with the new system.|are;were|majority of + plural.
            X|Each of the students have a laptop.|Each of the students has a laptop.|each of + singular verb.
            X|A great deal of people came.|A large number of people came.;A great many people came.|Countable → a large number of.
            X|I read all the book in one day.|I read the whole book in one day.|Singular countable → the whole.
            X|Every students must sign the form.|Every student must sign the form.|every + singular.
            X|The majority of people thinks it's a good idea.|The majority of people think it's a good idea.|plural verb.
            X|A large number of money was stolen.|A large amount of money was stolen.;A great deal of money was stolen.|Uncountable → amount / deal.
            X|We spent whole day shopping.|We spent the whole day shopping.|the whole.
            X|Each of them were given a prize.|Each of them was given a prize.|each of + singular.
            M|Choose the correct sentence.|Each of the players has a number.|Each of the players have a number.|Each the players has a number.|each of + singular.
            M|Choose the correct sentence.|It took a great deal of effort.|It took a great deal of efforts.|It took a great number of effort.|uncountable.
            M|Choose the correct sentence.|I spent the whole morning in the garden.|I spent all morning the whole garden.|I spent whole the morning in the garden.|the whole + noun.
            M|Choose the correct sentence.|A large number of birds visit the lake.|A large amount of birds visit the lake.|A great deal of birds visit the lake.|Countable → number.
            M|Choose the correct sentence.|The majority of students live on campus.|The majority of students lives on campus.|Majority of the students lives on campus.|plural verb.
            M|Which sentence uses 'each' correctly for two people?|Each of my parents has a car.|Every of my parents has a car.|Each of my parents have cars every.|each for two.
            A|Each of the children was given an apple.
            A|We spent the whole evening talking.
            A|The new hospital cost a great deal of money.
            A|A large number of tourists visit Jaipur every year.
            A|The majority of people prefer online shopping.
            T|Rewrite with 'Each of'.|All the rooms have a fridge (individually).|Each of the rooms has a fridge.|each of + singular.
            T|Rewrite with 'the whole'.|I cleaned all of the house.|I cleaned the whole house.|the whole.
            T|Rewrite with 'a great deal of'.|The project needed a lot of time.|The project needed a great deal of time.|a great deal of.
            T|Rewrite with 'a large number of'.|Lots of people signed the petition.|A large number of people signed the petition.|a large number of.
            T|Rewrite with 'The majority of'.|Most employees work from home on Fridays.|The majority of employees work from home on Fridays.|the majority of.
            T|Rewrite with 'Every'.|All the seats were taken.|Every seat was taken.|every + singular.
            C|Say that most people in your town voted for the new park, using 'the majority of'.|The majority of people in my town voted for the new park.|the majority of.
            C|Say that you read all of the novel in one night, using 'whole'.|I read the whole novel in one night.|the whole.
            C|Say that each guest received a gift, using 'Each of'.|Each of the guests received a gift.|each of.
            O|Put the report in order.|We surveyed 500 employees last month.;The majority of them said they were happy.;However, a large number complained about the canteen.;Each of the departments will now discuss the results.|Method, finding, problem, action.
            W|Write two sentences using 'each of' and 'the majority of'.|Each of my friends has a different hobby. The majority of my classmates want to study abroad.|14
            W|Write a sentence using 'a great deal of'.|Learning a language takes a great deal of patience.|7
            W|Write a sentence using 'the whole'.|We spent the whole afternoon watching old family videos.|7
            """),
        B2Topic("gr-b2-compound-nouns-possessives", 61, compoundNouns, "A twenty-minute drive. Two weeks' notice. A friend of mine.", """
            F|It's a twenty-___ drive to the airport.|minute|Compound adjective → singular.
            F|She gave two weeks' ___ before leaving her job.|notice|Time possessive.
            F|He's a friend of ___.|mine|Double possessive.
            F|The legs ___ the table are broken.|of|Things → of.
            F|We stayed in a five-___ hotel.|star|Compound adjective.
            F|I'll see you in a ___ time. (one week)|week's|Time possessive.
            F|She has a three-year-___ daughter.|old|Compound adjective.
            F|___ news was shocking. (today)|Today's|Time possessive.
            F|He's a cousin of ___. (Ravi)|Ravi's|Double possessive.
            F|We need a ten-___ break.|minute|Singular in compounds.
            F|The end ___ the film was very sad.|of|Things → of.
            F|I'm going on a two-___ holiday to Goa.|week|Compound adjective.
            X|It's a two-hours flight.|It's a two-hour flight.|Compound → singular.
            X|She's a friend of me.|She's a friend of mine.|Double possessive.
            X|The film's end was sad.|The end of the film was sad.|Things → of.
            X|He has a five-years-old son.|He has a five-year-old son.|Singular in compounds.
            X|I'll be back in two week time.|I'll be back in two weeks' time.|Plural possessive: weeks'.
            X|We booked a shoes shop appointment.|We booked an appointment at a shoe shop.|Noun + noun → singular first noun.
            X|The house's roof is leaking.|The roof of the house is leaking.|Things → of.
            X|This is a ten-kilometres walk.|This is a ten-kilometre walk.|Singular.
            M|Choose the correct phrase.|a three-hour meeting|a three-hours meeting|a three hours' meeting long|Compound adjective → singular.
            M|Choose the correct sentence.|He's an old friend of my father's.|He's an old friend of my father.|He's an old my father's friend of.|Double possessive.
            M|Choose the correct phrase.|in a month's time|in a month time|in a months' time|Time possessive.
            M|Choose the correct phrase.|the top of the mountain|the mountain's top of|the top's mountain|Things → of.
            M|Choose the correct sentence.|She works in a car factory.|She works in a cars factory.|She works in a factory of cars car.|Noun + noun.
            M|Choose the correct phrase.|two weeks' holiday|two week's holiday|two weeks holiday's|Plural possessive.
            A|It's only a ten-minute walk from here.
            A|She's a colleague of mine from Pune.
            A|I need a week's rest.
            A|The cover of this book is beautiful.
            A|They bought a three-bedroom flat.
            T|Rewrite with a compound adjective.|The flight lasts two hours.|It's a two-hour flight.|Compound adjective.
            T|Rewrite with a time possessive.|I'll finish in one month.|I'll finish in a month's time.|Time possessive.
            T|Rewrite with a double possessive.|He is one of my friends.|He is a friend of mine.|Double possessive.
            T|Rewrite with 'of'.|The building's door was locked.|The door of the building was locked.|Things → of.
            T|Rewrite with a compound adjective.|Their son is six years old.|They have a six-year-old son.|Compound adjective.
            T|Rewrite with a time possessive.|The newspaper from yesterday is on the table.|Yesterday's newspaper is on the table.|Time possessive.
            C|Describe the walk to the station: it takes fifteen minutes.|It's a fifteen-minute walk to the station.|Compound adjective.
            C|You have to tell your boss one month before leaving. Use 'notice'.|I have to give a month's notice.;I need to give one month's notice.|Time possessive.
            C|Introduce someone who is one of your sister's friends.|This is a friend of my sister's.;She's a friend of my sister's.|Double possessive.
            O|Put the description in order.|We stayed in a three-star hotel near the beach.;It was a five-minute walk to the sea.;The owner was a friend of my uncle's.;We're going back for a two-week holiday next year.|Hotel, distance, connection, plan.
            W|Write two sentences with compound adjectives (a ten-minute walk, a two-day trip...).|We went on a three-day trip to Ooty. It's a twenty-minute bus ride to my office.|13
            W|Write a sentence with a time possessive (a week's, two months'...).|I've saved two months' salary for my trip.|6
            W|Write a sentence using a double possessive.|A colleague of mine is getting married next month.|7
            """),
        B2Topic("gr-b2-comparison-advanced", 62, comparisonAdv, "By far the best. Nowhere near as good. Twice as big. The more, the better.", """
            F|She's ___ far the best player in the team.|by|by far the + superlative.
            F|The sequel is nowhere ___ as good as the original.|near|nowhere near as ... as.
            F|Our new flat is twice as ___ as the old one. (big)|big|twice as + adjective + as.
            F|The ___ you practise, the better you get.|more|the + comparative, the + comparative.
            F|This route is considerably ___ than the highway. (short)|shorter|considerably + comparative.
            F|The new phone is every ___ as fast as the old one.|bit|every bit as.
            F|The test was not ___ as hard as I expected.|nearly;so;as|not nearly as.
            F|Petrol is three ___ as expensive as it was in 2000.|times|three times as ... as.
            F|The longer you wait, the ___ it gets. (hard)|harder|the ...er, the ...er.
            F|Delhi is significantly ___ in summer than Bengaluru. (hot)|hotter|significantly + comparative.
            F|This is by far the ___ film I've seen this year. (good)|best|by far the best.
            F|The sooner we leave, the ___. (good)|better|The sooner, the better.
            X|This is the by far best restaurant.|This is by far the best restaurant.|by far the + superlative.
            X|Petrol is twice expensive as last year.|Petrol is twice as expensive as last year.|twice as + adjective + as.
            X|The more I study, the more I learn better.|The more I study, the better I learn.;The more I study, the more I learn.|the + comparative, the + comparative.
            X|The film was nowhere near good as the book.|The film was nowhere near as good as the book.|nowhere near AS.
            X|This bag is considerably more heavier.|This bag is considerably heavier.|No double comparative.
            X|The more fast you drive, the more dangerous it is.|The faster you drive, the more dangerous it is.|faster.
            X|Our house is three times bigger as theirs.|Our house is three times as big as theirs.;Our house is three times bigger than theirs.|as ... as / -er than.
            X|She is far the most talented singer.|She is by far the most talented singer.|by far.
            M|Choose the correct sentence.|Mumbai is by far the biggest city in Maharashtra.|Mumbai is the by far biggest city in Maharashtra.|Mumbai is by far bigger city in Maharashtra.|by far the + superlative.
            M|'The hotel was nowhere near as nice as the photos.' This means:|It was much worse than the photos.|It was as nice as the photos.|It was nicer than the photos.|nowhere near = not at all.
            M|Choose the correct sentence.|The earlier you book, the cheaper the tickets are.|Earlier you book, cheaper the tickets are.|The earlier you book, the tickets are cheaper the.|the + comparative.
            M|Choose the correct sentence.|This phone is twice as expensive as that one.|This phone is twice expensive than that one.|This phone is two times expensive as that one.|twice as ... as.
            M|Which sentence shows a big difference?|The new road is considerably faster.|The new road is a bit faster.|The new road is slightly faster.|considerably = much.
            M|Choose the correct sentence.|The second exam was every bit as difficult as the first.|The second exam was every as difficult bit as the first.|The second exam was every bit difficult as the first.|every bit as.
            A|This is by far the most beautiful beach in Goa.
            A|The new film is nowhere near as exciting as the first one.
            A|Our new car is twice as big as the old one.
            A|The more you smile, the happier you feel.
            A|The train is considerably cheaper than flying.
            T|Rewrite with 'by far'.|No other restaurant in town is as good as this one.|This is by far the best restaurant in town.|by far the + superlative.
            T|Rewrite with 'nowhere near as'.|The second book was much worse than the first.|The second book was nowhere near as good as the first.|nowhere near as.
            T|Rewrite with 'twice as'.|My brother's salary is double mine.|My brother earns twice as much as I do.;My brother's salary is twice as big as mine.;My brother earns twice as much as me.|twice as ... as.
            T|Rewrite with 'The ... the ...'.|If you exercise more, you'll feel healthier.|The more you exercise, the healthier you'll feel.|the + comparative.
            T|Rewrite with 'considerably'.|The new office is much bigger than the old one.|The new office is considerably bigger than the old one.|considerably.
            T|Rewrite with 'every bit as'.|The copy is just as good as the original.|The copy is every bit as good as the original.|every bit as.
            C|Compare two cities: Chennai is much hotter than Ooty. Use 'considerably'.|Chennai is considerably hotter than Ooty.|considerably.
            C|Your brother's room is three times the size of yours.|My brother's room is three times as big as mine.;My brother's room is three times bigger than mine.|times as ... as.
            C|Say that if you leave earlier, you'll arrive earlier, using 'The ... the ...'.|The earlier we leave, the earlier we'll arrive.;The earlier you leave, the earlier you'll arrive.|the + comparative.
            O|Put the review in order.|I've tried many phones this year.;The X10 is by far the best.;Its camera is considerably better than its competitors'.;However, it's nowhere near as cheap as I'd like.|Context, verdict, detail, drawback.
            W|Write two comparison sentences with 'by far' and 'nowhere near as'.|Mangoes are by far my favourite fruit. The new café is nowhere near as cosy as the old one.|16
            W|Write a sentence with 'The ... the ...'.|The longer I live in Pune, the more I love it.|9
            W|Write a sentence with 'twice / three times as ... as'.|Rent in Mumbai is twice as expensive as in Pune.|8
            """),
        B2Topic("gr-b2-adjective-order-compound", 63, adjOrder, "A lovely big old wooden house. A well-paid job.", """
            F|She bought a beautiful long red ___ sari. (silk / material)|silk|Material comes near the noun.
            F|He's a kind-hearted, hard-___ man.|working|Compound adjective.
            F|We stayed in a charming little ___ hotel. (old)|old|Opinion, size, age.
            F|It was a last-___ decision.|minute|Compound adjective.
            F|They live in a big old ___ house. (white)|white|Size, age, colour.
            F|She's a well-___ author. (famous)|known|well-known.
            F|I found a lovely small ___ table. (round)|round|Opinion, size, shape.
            F|It's a time-___ process. (takes a lot of time)|consuming|time-consuming.
            F|He bought an expensive Italian ___ jacket. (leather)|leather|Origin, material.
            F|We need someone open-___ and flexible.|minded|open-minded.
            F|She has long ___ hair. (black / straight)|straight black|Shape before colour.
            F|It's a part-___ job, only twenty hours a week.|time|part-time.
            X|They live in a wooden old big house.|They live in a big old wooden house.|Size, age, material.
            X|She drives a red Italian beautiful car.|She drives a beautiful red Italian car.|Opinion first.
            X|He has a well paid job.|He has a well-paid job.|Hyphen before the noun.
            X|We bought a plastic new green chair.|We bought a new green plastic chair.|Age, colour, material.
            X|She's very hard working.|She's very hard-working.;She's very hardworking.|Compound adjective.
            X|I met a Japanese young friendly woman.|I met a friendly young Japanese woman.|Opinion, age, origin.
            X|It was a time consuming job.|It was a time-consuming job.|Hyphen.
            X|He bought a cotton blue nice shirt.|He bought a nice blue cotton shirt.|Opinion, colour, material.
            M|Choose the correct order.|a lovely old stone bridge|a stone old lovely bridge|an old lovely stone bridge|Opinion, age, material.
            M|Choose the correct order.|a big round wooden table|a wooden round big table|a round big wooden table|Size, shape, material.
            M|Choose the correct phrase.|a good-looking young man|a young good-looking man young|a good looking young man|Hyphen + order.
            M|Choose the correct order.|a small black leather bag|a leather black small bag|a black small leather bag|Size, colour, material.
            M|Choose the correct phrase.|an English-speaking guide|an English speaking guide|a speaking-English guide|Compound adjective.
            M|Choose the correct order.|a famous old Indian temple|an Indian old famous temple|an old famous Indian temple|Opinion, age, origin.
            A|She wore a beautiful long blue silk dress.
            A|He's a hard-working, open-minded manager.
            A|We stayed in a lovely little old cottage.
            A|It was a well-planned trip.
            A|I bought a small round wooden box.
            T|Put the adjectives in the correct order.|a (wooden / old / beautiful) chair|a beautiful old wooden chair|Opinion, age, material.
            T|Put the adjectives in the correct order.|a (cotton / white / big) shirt|a big white cotton shirt|Size, colour, material.
            T|Rewrite with a compound adjective.|She is a manager who works very hard.|She is a hard-working manager.;She is a very hard-working manager.|Compound adjective.
            T|Rewrite with a compound adjective.|It's a job that pays well.|It's a well-paid job.|well-paid.
            T|Put the adjectives in the correct order.|a (Chinese / ancient / fascinating) vase|a fascinating ancient Chinese vase|Opinion, age, origin.
            T|Rewrite with a compound adjective.|He's a man who is known all over the world.|He's a world-famous man.;He's a world-renowned man.;He's a well-known man.|Compound adjective.
            C|Describe your grandmother's house: big, old, made of stone.|My grandmother has a big old stone house.;My grandmother's house is a big old stone house.|Size, age, material.
            C|Describe a colleague who is friendly and has an open mind.|She's a friendly, open-minded colleague.;He's a friendly, open-minded colleague.|Compound adjective.
            C|Describe a bag: small, red, leather, from Italy.|It's a small red Italian leather bag.|Size, colour, origin, material.
            O|Put the description in order.|My favourite place is a small old wooden cottage in the hills.;It has a lovely green garden.;The owner is a kind, well-educated woman.;She serves delicious home-made biscuits.|Place, garden, person, food.
            W|Write two sentences describing objects with three adjectives in the correct order.|I bought a beautiful long red cotton kurta. My uncle has a big old black car.|13
            W|Write a sentence describing a person with two compound adjectives.|My manager is a hard-working, open-minded woman.|5
            W|Write a sentence describing a place with adjectives in the correct order.|We stayed in a charming little old guest house near the lake.|10
            """),
        B2Topic("gr-b2-adverbs-of-degree", 64, degree, "The film was fairly good. I'm quite sure. The meeting was rather long.", """
            F|The hotel was ___ comfortable — nothing special, but OK.|fairly;quite|fairly = moderately.
            F|I'm ___ sure I locked the door. (completely)|quite;absolutely|quite + strong adjective = completely.
            F|The meeting was ___ long. I nearly fell asleep.|rather;quite;pretty|rather = more than expected.
            F|That's quite ___ good idea.|a|quite a + adjective + noun.
            F|The food was ___ good, actually. (informal)|pretty;quite;really|pretty = quite (informal).
            F|You're quite ___. I agree completely.|right|quite right = completely right.
            F|It was a ___ difficult exam. (more than I expected)|rather;fairly|a rather + adjective + noun.
            F|It's quite ___ to finish this in one day. (not possible at all)|impossible|quite + extreme adjective.
            F|She speaks English ___ well, but she makes some mistakes.|fairly;quite|fairly well.
            F|It was ___ a surprise to see him there.|quite|quite a + noun.
            F|I'm ___ tired. I'll go to bed early.|rather;quite;pretty;fairly|Degree adverb.
            F|The film was ___ amazing. (completely)|absolutely;quite|Extreme adjective.
            X|It was a quite good film.|It was quite a good film.;It was a fairly good film.|quite a + adjective + noun.
            X|I'm fairly exhausted.|I'm absolutely exhausted.;I'm quite exhausted.;I'm fairly tired.|Extreme adjective → absolutely / quite.
            X|The view was very amazing.|The view was absolutely amazing.;The view was quite amazing.|Extreme adjective.
            X|She's a pretty girl clever.|She's a pretty clever girl.|pretty + adjective + noun.
            X|It's a rather difficult exam question very.|It's a rather difficult exam question.|One degree adverb.
            X|You're fairly right. (completely)|You're quite right.;You're absolutely right.|quite right.
            X|It was quite an boring evening.|It was quite a boring evening.|a before a consonant sound.
            X|The test was very impossible.|The test was quite impossible.;The test was absolutely impossible.|Extreme adjective.
            M|'The food was fairly good.' How good was it?|OK, but not excellent|excellent|terrible|fairly = moderately.
            M|'You're quite right.' This means:|You're completely right.|You're partly right.|You're wrong.|quite + extreme = completely.
            M|Choose the correct word order.|quite a long journey|a quite long journey|quite long a journey|quite a + adjective + noun.
            M|Which word is the most informal?|pretty|fairly|rather|pretty = informal.
            M|'The exam was rather difficult.' The speaker:|found it more difficult than expected|found it easy|didn't take it|rather = more than expected.
            M|Choose the correct sentence.|It's absolutely freezing today.|It's very freezing today.|It's fairly freezing today.|Extreme adjective → absolutely.
            A|The film was quite good, but not brilliant.
            A|You're absolutely right about that.
            A|It was rather a long meeting.
            A|She's a pretty good cook.
            A|It was quite a surprise.
            T|Make it moderately positive with 'fairly'.|The hotel was good.|The hotel was fairly good.|fairly.
            T|Make it slightly negative with 'rather'.|The lecture was long.|The lecture was rather long.|rather.
            T|Rewrite with 'quite a'.|It was a very long journey. (quite)|It was quite a long journey.|quite a + adjective + noun.
            T|Rewrite with an extreme adjective and 'absolutely'.|I'm very tired.|I'm absolutely exhausted.|absolutely + extreme.
            T|Rewrite informally with 'pretty'.|The concert was quite good.|The concert was pretty good.|pretty (informal).
            T|Rewrite with 'quite' + extreme adjective.|It is completely impossible to get tickets.|It's quite impossible to get tickets.;It is quite impossible to get tickets.|quite + extreme.
            C|Give a balanced opinion: the restaurant was good, but not excellent.|The restaurant was fairly good.;The restaurant was quite good.|fairly / quite.
            C|Agree completely with your colleague.|You're absolutely right.;You're quite right.|Strong agreement.
            C|Say the test was more difficult than you expected.|The test was rather difficult.;The test was rather hard.|rather.
            O|Put the review in order.|The hotel was fairly cheap.;The rooms were quite clean.;However, the walls were rather thin.;Overall, it was a pretty good place to stay.|Price, rooms, problem, overall.
            W|Write two sentences giving balanced opinions with 'fairly', 'quite' or 'rather'.|The film was fairly interesting, but rather long. The food was quite good.|11
            W|Write a sentence with 'quite a + adjective + noun'.|It was quite a long journey from Delhi to Leh.|8
            W|Write a sentence with 'absolutely' and an extreme adjective.|The view from the top of the hill was absolutely stunning.|9
            """),
        B2Topic("gr-b2-preparatory-it-there", 65, prepIt, "It's no use crying. There's no point waiting. This book is worth reading.", """
            F|It's no use ___ (cry) about it now.|crying|It's no use + -ing.
            F|There's no point ___ waiting — the shop is closed.|in|There's no point (in) + -ing.
            F|This book is well worth ___ (read).|reading|worth + -ing.
            F|It ___ about an hour to get to the airport.|takes|It takes + time + to.
            F|There's no need ___ shout. I can hear you.|to|no need to + verb.
            F|It's not worth ___ (repair) that old TV.|repairing|not worth + -ing.
            F|It's a shame ___ you can't come to the party.|that|It's a shame + that.
            F|It's no good ___ (argue) with him.|arguing|It's no good + -ing.
            F|It took me three weeks ___ (finish) the project.|to finish|It took me + time + to.
            F|Is it worth ___ (visit) the museum?|visiting|worth + -ing.
            F|There's no point ___ (complain) to the manager.|complaining;in complaining|no point + -ing.
            F|It's a pity ___ waste all this food.|to|It's a pity + to-infinitive.
            X|It's no use to complain.|It's no use complaining.|It's no use + -ing.
            X|There's no point to wait.|There's no point waiting.;There's no point in waiting.|no point + -ing.
            X|This film is worth to see.|This film is worth seeing.|worth + -ing.
            X|It takes two hours for getting there.|It takes two hours to get there.|takes + time + to.
            X|There's no need of shouting.|There's no need to shout.|no need to + verb.
            X|It's not worth to buy a new one.|It's not worth buying a new one.|worth + -ing.
            X|It's no good to worry.|It's no good worrying.|no good + -ing.
            X|It took me hours finding a parking space.|It took me hours to find a parking space.|took me + time + to.
            M|Choose the correct sentence.|It's no use asking him for help.|It's no use to ask him for help.|It's no use ask him for help.|It's no use + -ing.
            M|Choose the correct sentence.|The fort is worth visiting.|The fort is worth to visit.|The fort is worth visit.|worth + -ing.
            M|Choose the correct sentence.|There's no point in arguing.|There's no point to argue.|There's no point argue.|no point (in) + -ing.
            M|Choose the correct sentence.|It took us an hour to find the hotel.|It took us an hour finding the hotel.|It took us an hour for find the hotel.|took + time + to.
            M|Choose the correct sentence.|There's no need to bring food.|There's no need bringing food.|There's no need for bring food.|no need to.
            M|'It's not worth fixing.' What does the speaker think?|Fixing it would be a waste.|It must be fixed now.|It's already fixed.|not worth = waste of effort.
            A|It's no use worrying about the past.
            A|There's no point in waiting any longer.
            A|This museum is definitely worth visiting.
            A|It takes about twenty minutes to walk to the station.
            A|There's no need to apologise.
            T|Rewrite with 'It's no use'.|Complaining is useless.|It's no use complaining.|It's no use + -ing.
            T|Rewrite with 'There's no point'.|Waiting is pointless; the bus has gone.|There's no point waiting; the bus has gone.;There's no point in waiting; the bus has gone.|no point.
            T|Rewrite with 'worth'.|You should see this film. It's very good.|This film is worth seeing.;This film is well worth seeing.|worth + -ing.
            T|Rewrite with 'It takes'.|I need forty minutes to get to work.|It takes me forty minutes to get to work.|It takes + time + to.
            T|Rewrite with 'There's no need'.|You don't have to pay now.|There's no need to pay now.|no need to.
            T|Rewrite with 'not worth'.|Repairing the phone would be a waste of money.|It's not worth repairing the phone.;The phone isn't worth repairing.|not worth + -ing.
            C|Your friend keeps calling a shop that is closed. Tell her it's useless.|It's no use calling them — they're closed.;There's no point calling them.;It's no use calling; the shop is closed.|It's no use / no point.
            C|Recommend the old city of Hyderabad to a tourist.|The old city is worth visiting.;The old city of Hyderabad is well worth visiting.|worth + -ing.
            C|Say how long it takes you to cook biryani: two hours.|It takes me two hours to cook biryani.|It takes + time + to.
            O|Put the advice in order.|I know you're upset about the exam.;But it's no use worrying about it now.;There's no point in thinking about the mistakes all night.;It's worth focusing on the next exam instead.|Empathy, advice, advice, positive suggestion.
            W|Write two sentences giving advice with 'It's no use' and 'There's no point'.|It's no use crying over spilt milk. There's no point in buying a car if you never drive.|15
            W|Write a sentence recommending a place with 'worth + -ing'.|Hampi is definitely worth visiting if you love history.|7
            W|Write a sentence with 'It takes me ... to ...'.|It takes me about an hour to get ready in the morning.|10
            """),
        B2Topic("gr-b2-the-adjective-nationality", 66, theAdjective, "The government should help the unemployed. The Japanese are famous for their politeness.", """
            F|The government should do more to help the ___. (people without jobs)|unemployed|the + adjective = group.
            F|The rich ___ (be) getting richer.|are|the + adjective → plural verb.
            F|The ___ are famous for their politeness. (Japan)|Japanese|the Japanese.
            F|The ___ need more support from their families. (old people)|elderly|the elderly.
            F|The ___ love cheese and wine. (France)|French|the French.
            F|An ___ man was helped across the road. (one old person)|elderly|For one person, use a noun phrase.
            F|The ___ often have very different ideas from their parents. (young people)|young|the young.
            F|The ___ are known for their chocolate and watches. (Switzerland)|Swiss|the Swiss.
            F|Many charities help the ___. (people with no home)|homeless|the homeless.
            F|___ love cricket. (people from India)|Indians;The Indians|Indians (plural noun).
            F|The new building is accessible to the ___. (people with disabilities)|disabled|the disabled.
            F|The ___ drink a lot of tea. (Britain)|British|the British.
            X|The rich is getting richer.|The rich are getting richer.|Plural verb.
            X|The poors need help.|The poor need help.|No -s.
            X|A homeless was sleeping outside the station.|A homeless person was sleeping outside the station.;A homeless man was sleeping outside the station.|One person → noun.
            X|The Japaneses are very polite.|The Japanese are very polite.|No -s.
            X|The elderlies should be respected.|The elderly should be respected.|No -s.
            X|The unemployed is growing in number.|The unemployed are growing in number.|Plural verb.
            X|The French is famous for its food.|The French are famous for their food.|Plural.
            X|The German is very punctual. (people in general)|The Germans are very punctual.;Germans are very punctual.|Plural noun.
            M|Choose the correct sentence.|The poor are often ignored.|The poors are often ignored.|The poor is often ignored.|the + adjective → plural.
            M|Choose the correct sentence.|The Chinese invented paper.|The Chineses invented paper.|The Chinese invented papers by.|the Chinese.
            M|Choose the correct phrase for ONE person.|a blind man|a blind|the blind one people|Noun needed.
            M|Choose the correct sentence.|The Americans celebrate Thanksgiving in November.|The American celebrate Thanksgiving in November.|The Americanes celebrate Thanksgiving.|Plural noun.
            M|Choose the correct sentence.|The young are often more open to change.|The youngs are often more open to change.|Young is often more open to change.|the young.
            M|Which group word is correct?|the Dutch|the Dutches|the Dutchs|-ch → no -s.
            A|The government must protect the poor.
            A|The elderly often feel lonely.
            A|The Japanese eat a lot of fish.
            A|The homeless need food and shelter.
            A|The French are proud of their language.
            T|Rewrite with 'the + adjective'.|People who are rich should pay more tax.|The rich should pay more tax.|the + adjective.
            T|Rewrite with 'the + adjective'.|We should take care of old people.|We should take care of the elderly.|the elderly.
            T|Rewrite with a nationality word.|People from Switzerland are known for their chocolate.|The Swiss are known for their chocolate.|the Swiss.
            T|Rewrite with a nationality word.|People from Brazil love football.|Brazilians love football.;The Brazilians love football.|Plural noun.
            T|Rewrite for one person.|The blind are helped by guide dogs. (one person)|A blind person is helped by a guide dog.|One person → noun.
            T|Rewrite with 'the + adjective'.|People who have no job find it hard to pay rent.|The unemployed find it hard to pay rent.|the unemployed.
            C|Write an essay sentence: the government should build houses for people without homes.|The government should build houses for the homeless.|the homeless.
            C|Say that people from China invented gunpowder.|The Chinese invented gunpowder.|the Chinese.
            C|Say that young people use social media a lot.|The young use social media a lot.;Young people use social media a lot.|the young.
            O|Put the essay paragraph in order.|Every society must care for its weakest members.;The elderly need medical care and company.;The unemployed need training and support.;Only then can the poor hope for a better future.|Topic, group, group, conclusion.
            W|Write two sentences about groups in society using 'the + adjective'.|The elderly deserve free healthcare. The rich should help the poor.|9
            W|Write a sentence about a nationality using 'the + -ese / -ch / -sh'.|The Japanese are famous for their trains.|5
            W|Write a sentence about one person from a group (a homeless man, an elderly woman...).|An elderly woman asked me for directions to the hospital.|8
            """),
    )
}
