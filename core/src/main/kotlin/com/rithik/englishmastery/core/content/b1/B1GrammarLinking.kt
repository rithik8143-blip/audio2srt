package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section J (syllabus 67–75): linking words, quantifiers, comparison and extreme adjectives. */
internal object B1GrammarLinking {

    private val although = rule("b1-although", "although and even though", B1, CLAUSES,
        "although and even though join two ideas that contrast. even though is stronger.",
        """
        although + subject + verb: Although it was raining, we went for a walk. We went for a walk although it was raining.
        even though = although, but more surprising: Even though he's a millionaire, he lives in a small flat.
        Don't use 'but' as well: Although it was late, (but) we continued. ✗
        Comma: when although comes first, put a comma after that part.
        """,
        listOf("Although I was tired, I finished the report.", "She came to work even though she was ill.", "Although the hotel was cheap, it was very clean.", "Even though we left early, we missed the train."),
        listOf("Although it was raining, but we played." to "Don't use both: Although it was raining, we played.",
            "Although the traffic, we arrived on time." to "although + subject + verb: Although the traffic was bad...",
            "Even I was tired, I couldn't sleep." to "even THOUGH: Even though I was tired..."),
        "Telling stories with surprises, giving balanced opinions, writing essays.",
        "although / even though + subject + verb. No 'but' in the same sentence.")

    private val despite = rule("b1-despite", "despite and in spite of", B1, CLAUSES,
        "despite and in spite of mean the same as although, but they are followed by a noun or -ing, not a clause.",
        """
        despite / in spite of + noun: Despite the rain, we went out. In spite of the traffic, we arrived on time.
        despite / in spite of + -ing: Despite feeling tired, she went to the gym.
        Not: despite of ✗. Not: in spite the rain ✗.
        To use a clause, say: despite the fact that... or use although.
        """,
        listOf("Despite the heat, the match continued.", "In spite of the cost, we bought the tickets.", "She passed despite missing many classes.", "Despite being nervous, he gave a great speech."),
        listOf("Despite of the rain, we went out." to "No 'of' after despite: Despite the rain...",
            "In spite the noise, I slept well." to "in spite OF: In spite of the noise...",
            "Despite it was cold, we swam." to "despite + noun / -ing: Despite the cold / Although it was cold..."),
        "Formal writing, news, stories about overcoming problems.",
        "despite / in spite of + noun or -ing. although + clause.")

    private val however = rule("b1-however-on-other-hand", "however and on the other hand", B1, CLAUSES,
        "however and on the other hand connect two sentences that contrast. They usually start the second sentence.",
        """
        however = but (more formal, between sentences): The hotel was expensive. However, the service was excellent.
        It can also go in the middle: The flat is small. It is, however, very central.
        on the other hand: compares two sides of a choice: City life is exciting. On the other hand, it's very noisy.
        Use a full stop (or semicolon) before however, and a comma after it: ... . However, ...
        Don't join two sentences with just a comma + however.
        """,
        listOf("The film was long. However, it was never boring.", "Living alone is fun. On the other hand, it can be lonely.", "The job pays well. However, the hours are long.", "Trains are slow. On the other hand, they're comfortable."),
        listOf("The phone is cheap, however it's slow." to "New sentence: The phone is cheap. However, it's slow.",
            "However the hotel was expensive, we stayed there." to "This needs although: Although the hotel was expensive...",
            "In the other hand, cars are faster." to "ON the other hand."),
        "Essays, reviews, comparing options, formal emails.",
        "Sentence. However, sentence. One side. On the other hand, the other side.")

    private val reasons = rule("b1-reason-linkers", "Reason: because of, due to, as, since", B1, CLAUSES,
        "There are several ways to give a reason. Some take a clause, some take a noun.",
        """
        because / as / since + clause: As it was late, we took a taxi. Since you're here, can you help me?
        because of / due to + noun: The match was cancelled because of the rain. The delay was due to bad weather.
        as and since often come at the start of the sentence, for a reason the listener already knows.
        due to is more formal and is common after be: The delay is due to fog.
        """,
        listOf("We stayed in because of the storm.", "As it was my birthday, my boss let me leave early.", "Since you're free, let's have lunch.", "The flight was delayed due to fog."),
        listOf("We stayed in because the storm." to "Noun → because of the storm.",
            "The match was cancelled because of it rained." to "Clause → because it rained.",
            "Due to it was late, we left." to "Clause → As it was late / Because it was late..."),
        "Explaining decisions, delays, problems and changes.",
        "because / as / since + clause. because of / due to + noun.")

    private val result = rule("b1-so-such-that", "Result: so ... that, such ... that", B1, CLAUSES,
        "Use so / such ... that to show that something was so strong that it caused a result.",
        """
        so + adjective / adverb + that: The film was so boring that I fell asleep. He spoke so fast that nobody understood.
        such + (a / an) + adjective + noun + that: It was such a boring film that I fell asleep. They are such nice people that everyone likes them.
        so much / so many + noun: There were so many people that we couldn't get in.
        'that' is often left out in speaking: I was so tired I went straight to bed.
        """,
        listOf("The tea was so hot that I couldn't drink it.", "It was such a beautiful day that we went to the beach.", "There was so much traffic that we were late.", "She's such a good teacher that all her students pass."),
        listOf("It was so beautiful day that we went out." to "Adjective + noun → such a beautiful day.",
            "The test was such difficult that I failed." to "Adjective alone → so difficult.",
            "There were such many people that we left." to "many + noun → so many people."),
        "Telling stories, describing experiences and extreme situations.",
        "so + adjective. such (a) + adjective + noun. so much / so many + noun.")

    private val pairs = rule("b1-both-either-neither", "both ... and, either ... or, neither ... nor", B1, CLAUSES,
        "These paired words join two things: both = the two; either = one or the other; neither = not one and not the other.",
        """
        both ... and: Both my brother and my sister are doctors. (plural verb)
        either ... or: You can either call me or send a message. We can go either today or tomorrow.
        neither ... nor: Neither Ravi nor Anil came. (= Ravi didn't come and Anil didn't come). Use a positive verb: Neither of them came (not: didn't come).
        Put the pairs before the same kind of word: either by bus or by train (not: either by bus or train taking).
        """,
        listOf("Both Kavya and her husband work from home.", "You can either stay here or come with us.", "Neither the bus nor the train was on time.", "She speaks both Hindi and Bengali."),
        listOf("Both my parents and my sister is doctors." to "both ... and → plural: are doctors.",
            "Neither Ravi nor Anil didn't come." to "neither already = not: Neither Ravi nor Anil came.",
            "You can either pay by cash or card." to "Same kind of words: either by cash or by card / either cash or card."),
        "Describing choices, families and comparisons.",
        "both ... and (two, plural). either ... or (one of two). neither ... nor (none of two, positive verb).")

    private val quantifiers = rule("b1-quantifiers", "Quantifiers: most of, none of, several, plenty of", B1, SINGULAR_PLURAL,
        "Quantifiers tell you how much or how many.",
        """
        most + noun (in general): Most people like music. / most of + the / my / these + noun: Most of my friends live nearby.
        none of + plural / uncountable: None of the students was / were late. None of the water was clean.
        several + plural (more than two, not many): I've seen that film several times.
        plenty of + plural / uncountable (more than enough): Don't hurry — we have plenty of time.
        a lot of / lots of, hardly any (almost none): There's hardly any milk left.
        """,
        listOf("Most of my colleagues take the metro.", "None of us knew the answer.", "I've called her several times.", "There's plenty of food for everyone."),
        listOf("Most of people like holidays." to "General → Most people like holidays (no 'of').",
            "None of the students didn't pass." to "none is already negative: None of the students passed.",
            "We have plenty time." to "plenty OF time."),
        "Talking about groups, results, surveys and amounts.",
        "most + noun / most of the + noun. none of = not one. plenty of = more than enough.")

    private val comparing = rule("b1-comparing-modifiers", "Comparing: much / far / a bit + comparative; the same as, similar to, different from", B1, WORD_CHOICE,
        "Make comparisons more exact with words that show a big or small difference, and with phrases for same and different.",
        """
        Big difference: much / far / a lot + comparative: Delhi is much bigger than Shimla. This phone is far better.
        Small difference: a bit / a little / slightly + comparative: My flat is a bit smaller than yours.
        Not 'very' + comparative: very bigger ✗ → much bigger ✓.
        the same as: My phone is the same as yours. similar to: Your idea is similar to mine. different from: Life here is different from life in my village.
        """,
        listOf("The train is much faster than the bus.", "Today is a bit warmer than yesterday.", "Your bag is the same as mine.", "Bengaluru is very different from Chennai."),
        listOf("My new job is very better than my old one." to "Not very + comparative: much better.",
            "Your shoes are same like mine." to "the same as: Your shoes are the same as mine.",
            "This city is different than my hometown." to "different from (in British English)."),
        "Comparing places, products, jobs and people.",
        "much / far / a bit + comparative. the same as, similar to, different from.")

    private val extreme = rule("b1-extreme-adjectives", "Extreme adjectives: very good / absolutely amazing", B1, WORD_CHOICE,
        "Extreme adjectives already mean 'very ...'. Use absolutely or really with them, not very.",
        """
        normal → extreme: good → amazing / brilliant; bad → terrible / awful; big → huge; small → tiny; tired → exhausted; hungry → starving; cold → freezing; hot → boiling; angry → furious; dirty → filthy; interesting → fascinating; surprised → amazed.
        very + normal: very good, very cold. absolutely + extreme: absolutely amazing, absolutely freezing.
        really works with both: really cold, really freezing.
        Not: very amazing ✗, absolutely good ✗.
        """,
        listOf("The view was absolutely amazing.", "I'm absolutely exhausted.", "It's really freezing today.", "The food was very good."),
        listOf("The film was very fantastic." to "Extreme adjective → absolutely fantastic.",
            "I'm absolutely hungry." to "Normal adjective → very hungry, or absolutely starving.",
            "Their house is absolutely big." to "big → very big, or absolutely huge."),
        "Describing experiences, food, places and feelings with energy.",
        "very + normal adjective. absolutely + extreme adjective. really + both.")

    val rules = listOf(although, despite, however, reasons, result, pairs, quantifiers, comparing, extreme)

    val topics = listOf(
        B1Topic("gr-b1-although", 67, although, "Although it was raining, we went out.", """
            F|___ it was raining, we went for a walk.|Although;Even though|although + clause.
            F|She came to work even ___ she was ill.|though|even though.
            F|Although the hotel was cheap, it ___ (be) very clean.|was|Main clause.
            F|We went out ___ it was very cold.|although;even though|Contrast.
            F|___ though he's very rich, he lives in a small flat.|Even|Even though.
            F|Although I studied hard, I ___ (not / pass) the exam.|didn't pass;did not pass|Contrast.
            F|He finished the race ___ he had hurt his leg.|although;even though|Contrast.
            F|Although the food was spicy, the children ___ (love) it.|loved|Main clause.
            F|Even though we left early, we ___ (miss) the train.|missed|Main clause.
            F|I enjoyed the film ___ it was very long.|although;even though|Contrast.
            X|Although it was raining, but we played cricket.|Although it was raining, we played cricket.;It was raining, but we played cricket.|Don't use although and but together.
            X|Although the traffic, we arrived on time.|Although the traffic was bad, we arrived on time.;Although there was a lot of traffic, we arrived on time.|although + clause.
            X|Even I was tired, I couldn't sleep.|Even though I was tired, I couldn't sleep.|even THOUGH.
            X|Although she is rich but she is unhappy.|Although she is rich, she is unhappy.;She is rich, but she is unhappy.|No but.
            X|He went to work although of his cold.|He went to work although he had a cold.;He went to work despite his cold.|although + clause.
            X|Though it was late we didn't go home.|Though it was late, we didn't go home.;Although it was late, we didn't go home.|Comma after the first part.
            M|Choose the correct sentence.|Although it was expensive, we bought it.|Although it was expensive, but we bought it.|Although expensive it was, we bought it.|although + clause, main clause.
            M|Choose the correct sentence.|We had fun even though it rained.|We had fun even it rained.|We had fun even though of the rain.|even though + clause.
            M|Which sentence shows a contrast?|Although he was hungry, he didn't eat.|Because he was hungry, he ate.|He was hungry, so he ate.|although = contrast.
            M|Choose the correct sentence.|Even though she's only ten, she plays the piano brilliantly.|Even though only ten, she plays the piano brilliantly she.|Although she's only ten, but she plays the piano brilliantly.|even though + clause.
            M|Choose the correct sentence.|I couldn't sleep although I was very tired.|I couldn't sleep although very tiredness.|I couldn't sleep, although but I was very tired.|although + clause.
            A|Although it was late, the shops were still open.
            A|He kept working even though he was tired.
            A|Although I don't like coffee, I drink it at work.
            A|We enjoyed the trip even though it rained every day.
            T|Join with 'although'.|It was raining. We played football.|Although it was raining, we played football.;We played football although it was raining.|although + clause.
            T|Join with 'even though'.|He has lots of money. He never buys new clothes.|Even though he has lots of money, he never buys new clothes.;He never buys new clothes even though he has lots of money.|even though.
            T|Change 'but' to 'although'.|The flat is small, but it's very comfortable.|Although the flat is small, it's very comfortable.;The flat is very comfortable although it's small.|although.
            T|Join with 'although'.|She studied a lot. She failed the test.|Although she studied a lot, she failed the test.;She failed the test although she studied a lot.|although.
            T|Correct the sentence.|Although the bus was late, but I got to work on time.|Although the bus was late, I got to work on time.|No but.
            C|The restaurant was busy. We got a table quickly.|Although the restaurant was busy, we got a table quickly.;We got a table quickly although the restaurant was busy.;Even though the restaurant was busy, we got a table quickly.|although.
            C|I've lived here for five years. I don't know my neighbours.|Although I've lived here for five years, I don't know my neighbours.;Even though I've lived here for five years, I don't know my neighbours.|although / even though.
            C|The test was easy. Many students failed.|Although the test was easy, many students failed.;Even though the test was easy, many students failed.|although.
            O|Put the story in order.|Our trip to Munnar was wonderful.;Although it rained a lot, we went walking every day.;Even though the hotel was old, the staff were very kind.;We'd love to go back, although next time we'll take umbrellas!|Topic, contrast, contrast, ending.
            W|Write three sentences about a difficult day that ended well, using although and even though.|Although I woke up late, I got to work on time. Even though my boss was angry, she liked my report. Although I was tired, I went to the gym.|20
            W|Write two sentences with 'although' about your city: one good point and one bad point together.|Although Mumbai is crowded, it is full of energy. Although the rent is high, the food is cheap.|14
            F|___ the shop was closed, the owner opened the door for us.|Although;Even though|Contrast.
            X|Even though of the cold, he wore shorts.|Even though it was cold, he wore shorts.;Despite the cold, he wore shorts.|even though + clause.
            M|Choose the correct sentence.|She smiled although she was sad.|She smiled although sad she was but.|She smiled although of being sad.|although + clause.
            A|Although she's young, she's very wise.
            """),
        B1Topic("gr-b1-despite", 68, despite, "Despite the rain, we went out.", """
            F|___ the rain, we went out.|Despite;In spite of|despite + noun.
            F|In spite ___ the traffic, we arrived on time.|of|in spite OF.
            F|She passed despite ___ (miss) many classes.|missing|despite + -ing.
            F|Despite ___ (be) nervous, he gave a great speech.|being|despite + -ing.
            F|In spite of the cost, we ___ (buy) the tickets.|bought|Main clause.
            F|Despite ___ heat, the match continued.|the|despite + the + noun.
            F|We enjoyed the holiday ___ the bad weather.|despite;in spite of|despite + noun.
            F|Despite ___ (work) hard, he didn't get a raise.|working|despite + -ing.
            F|___ spite of her illness, she came to the wedding.|In|In spite of.
            F|The plane landed safely ___ the strong winds.|despite;in spite of|despite + noun.
            X|Despite of the rain, we went out.|Despite the rain, we went out.;In spite of the rain, we went out.|No of after despite.
            X|In spite the noise, I slept well.|In spite of the noise, I slept well.;Despite the noise, I slept well.|in spite OF.
            X|Despite it was cold, we swam.|Despite the cold, we swam.;Although it was cold, we swam.|despite + noun / although + clause.
            X|Despite to be tired, she finished the race.|Despite being tired, she finished the race.|despite + -ing.
            X|In spite of he was ill, he went to work.|In spite of being ill, he went to work.;Although he was ill, he went to work.|in spite of + -ing.
            X|Despite the rain but we played.|Despite the rain, we played.|No but.
            M|Choose the correct sentence.|Despite the traffic, we were on time.|Despite of the traffic, we were on time.|Despite the traffic was heavy, we were on time.|despite + noun.
            M|Choose the correct sentence.|In spite of feeling ill, she went to work.|In spite of she felt ill, she went to work.|In spite feeling ill, she went to work.|in spite of + -ing.
            M|Which word can complete: '___ it was late, we stayed.'?|Although|Despite|In spite of|Clause → although.
            M|Which word can complete: '___ the late hour, we stayed.'?|Despite|Although|Even though|Noun → despite.
            M|Choose the correct sentence.|He got the job despite having no experience.|He got the job despite he had no experience.|He got the job despite of no experience.|despite + -ing.
            A|Despite the rain, the concert went ahead.
            A|In spite of the price, the shop was full.
            A|She won the race despite falling once.
            A|Despite being tired, he helped us.
            T|Use 'despite'.|Although it was raining, we played.|Despite the rain, we played.;We played despite the rain.|despite + noun.
            T|Use 'in spite of + -ing'.|Although she was ill, she went to school.|In spite of being ill, she went to school.;She went to school in spite of being ill.|in spite of + -ing.
            T|Use 'despite + -ing'.|Although he studied hard, he failed.|Despite studying hard, he failed.;He failed despite studying hard.|despite + -ing.
            T|Use 'although'.|Despite the noise, the baby slept.|Although it was noisy, the baby slept.;Although there was a lot of noise, the baby slept.;The baby slept although it was noisy.|although + clause.
            T|Use 'in spite of'.|Although the weather was bad, the match continued.|In spite of the bad weather, the match continued.;The match continued in spite of the bad weather.|in spite of + noun.
            C|The tickets were expensive. We went to the concert.|Despite the expensive tickets, we went to the concert.;In spite of the expensive tickets, we went to the concert.;Although the tickets were expensive, we went to the concert.|despite / although.
            C|He was very tired. He drove all night.|Despite being very tired, he drove all night.;In spite of being very tired, he drove all night.;Although he was very tired, he drove all night.|despite + -ing.
            C|There was a lot of snow. The bus came on time.|Despite the snow, the bus came on time.;In spite of the snow, the bus came on time.|despite + noun.
            O|Put the news report in order.|The marathon took place on Sunday.;Despite the heat, 5,000 people took part.;In spite of a knee injury, last year's winner finished second.;The organisers were very pleased despite a few problems.|Event, despite, in spite of, ending.
            W|Write three sentences about people who succeeded despite problems.|Despite being poor, my grandfather built a business. In spite of her injury, she finished the race. Despite the rain, the farmers saved their crops.|18
            W|Write one sentence with 'although' and one with 'despite' about the same situation.|Although it was very hot, we went to the market. Despite the heat, we went to the market.|14
            F|Despite ___ (leave) early, we arrived late.|leaving|despite + -ing.
            X|In spite of the fact he was late, nobody minded.|In spite of the fact that he was late, nobody minded.;Although he was late, nobody minded.|in spite of the fact THAT.
            M|Choose the correct sentence.|Despite her fear, she jumped into the water.|Despite of her fear, she jumped into the water.|Despite she was afraid, she jumped into the water.|despite + noun.
            A|Despite the delay, everyone was happy.
            """),
        B1Topic("gr-b1-however-on-other-hand", 69, however, "The hotel was expensive. However, the service was excellent.", """
            F|The film was long. ___, it was never boring.|However|However + comma.
            F|Living alone is fun. On the other ___, it can be lonely.|hand|On the other hand.
            F|The job pays well. ___, the hours are long.|However|Contrast between sentences.
            F|Trains are slow. On the ___ hand, they're comfortable.|other|On the other hand.
            F|The flat is small. It is, ___, very central.|however|however in the middle, with commas.
            F|I'd like to help. ___, I'm very busy this week.|However|Contrast.
            F|Online shopping is easy. On the other hand, you ___ (can't / touch) the products.|can't touch;cannot touch|Other side.
            F|The exam was difficult. ___, most students passed.|However|Contrast.
            F|Cities have more jobs. On the ___ hand, villages are more peaceful.|other|On the other hand.
            F|The phone is cheap. ___, the camera is not very good.|However|Contrast.
            X|The phone is cheap, however it's slow.|The phone is cheap. However, it's slow.;The phone is cheap; however, it's slow.|Full stop / semicolon before however.
            X|However the hotel was expensive, we stayed there.|Although the hotel was expensive, we stayed there.;The hotel was expensive. However, we stayed there.|However can't join like although.
            X|In the other hand, cars are faster.|On the other hand, cars are faster.|ON the other hand.
            X|The food was good. However the service was slow.|The food was good. However, the service was slow.|Comma after However.
            X|On other hand, it's expensive.|On the other hand, it's expensive.|on THE other hand.
            X|It was raining. But however, we went out.|It was raining. However, we went out.;It was raining, but we went out.|Don't use but and however together.
            M|Choose the correct sentence.|The car is old. However, it runs well.|The car is old, however it runs well.|The car is old however, it runs well.|Sentence. However, sentence.
            M|Choose the correct sentence.|Working from home saves time. On the other hand, it can feel lonely.|Working from home saves time. In the other hand, it can feel lonely.|Working from home saves time, on other hand it can feel lonely.|On the other hand.
            M|Which linker compares two sides of a choice?|on the other hand|because|so|Two sides → on the other hand.
            M|Choose the correct sentence.|I wanted to go. However, I was too tired.|I wanted to go. However I was too tired, but.|I wanted to go, however, I was too tired.|Full stop before However.
            M|Choose the correct sentence.|The town is quiet. It is, however, a bit boring.|The town is quiet. It is however a bit boring however.|The town is quiet, it is, however a bit boring.|however in the middle with commas.
            A|The course is expensive. However, it is very useful.
            A|On the other hand, the food was delicious.
            A|The team played well. However, they lost.
            A|Buses are cheap. On the other hand, they are slow.
            T|Use 'However'.|The restaurant was busy, but the food came quickly.|The restaurant was busy. However, the food came quickly.|Sentence. However, ...
            T|Use 'On the other hand'.|A big city has many jobs, but it is very expensive.|A big city has many jobs. On the other hand, it is very expensive.|Two sides → On the other hand.
            T|Use 'However'.|I like my job, but I'd like a higher salary.|I like my job. However, I'd like a higher salary.|However.
            T|Put 'however' in the middle of the second sentence.|The hotel was old. However, it was very clean.|The hotel was old. It was, however, very clean.|It was, however, ...
            T|Use 'although' instead of 'However'.|The test was hard. However, I passed.|Although the test was hard, I passed.;I passed although the test was hard.|although + clause.
            C|Cars are fast. They cause pollution.|Cars are fast. However, they cause pollution.;Cars are fast. On the other hand, they cause pollution.|Contrast linker.
            C|Studying abroad is exciting. It is very expensive.|Studying abroad is exciting. However, it is very expensive.;Studying abroad is exciting. On the other hand, it is very expensive.|Contrast linker.
            C|The tickets sold out fast. More tickets will be available next week.|The tickets sold out fast. However, more tickets will be available next week.|However.
            O|Put the paragraph in order.|Should students have part-time jobs?;A job can teach responsibility and give students money.;On the other hand, it can take time away from studying.;However, a few hours a week is usually fine.|Question, one side, other side, conclusion.
            W|Write about the advantages and disadvantages of social media in three sentences, using However or On the other hand.|Social media helps us stay in touch. On the other hand, it wastes a lot of time. However, it can be useful if we use it carefully.|20
            W|Write a short review of a restaurant with one good point, then However, then one bad point.|The biryani was delicious. However, the service was very slow.|10
            F|We wanted to buy the house. ___, the bank didn't give us a loan.|However|Contrast.
            X|The weather was bad, however, we enjoyed the trip.|The weather was bad. However, we enjoyed the trip.;The weather was bad; however, we enjoyed the trip.|Full stop / semicolon before however.
            M|Choose the correct sentence.|Electric cars are clean. However, they are expensive.|Electric cars are clean, however they are expensive.|Electric cars are clean. However they are expensive however.|Sentence. However, ...
            A|However, there is one small problem.
            """),
        B1Topic("gr-b1-reason-linkers", 70, reasons, "because of the rain; as it was late; due to fog", """
            F|We stayed in because ___ the storm.|of|because of + noun.
            F|___ it was my birthday, my boss let me leave early.|As;Since;Because|as / since + clause.
            F|The flight was delayed ___ to fog.|due|due to + noun.
            F|___ you're free, let's have lunch.|Since;As|since / as + clause.
            F|The match was cancelled because it ___ (rain).|rained;was raining|because + clause.
            F|The road was closed because ___ an accident.|of|because of + noun.
            F|The delay ___ due to a technical problem.|was;is|be + due to.
            F|As we ___ (have) no milk, we drank black tea.|had|as + clause.
            F|He couldn't come ___ of his exams.|because|because of + noun.
            F|Since it's a holiday, the banks ___ (be) closed.|are|since + clause.
            X|We stayed in because the storm.|We stayed in because of the storm.|Noun → because of.
            X|The match was cancelled because of it rained.|The match was cancelled because it rained.;The match was cancelled because of the rain.|Clause → because.
            X|Due to it was late, we left.|As it was late, we left.;Because it was late, we left.;Due to the late hour, we left.|due to + noun.
            X|The shop is closed because of the owner is ill.|The shop is closed because the owner is ill.;The shop is closed because of the owner's illness.|Clause → because.
            X|Since of the heat, we stayed inside.|Because of the heat, we stayed inside.;Due to the heat, we stayed inside.|Noun → because of / due to.
            X|The train was late due the snow.|The train was late due to the snow.;The train was late because of the snow.|due TO.
            M|Choose the correct sentence.|We were late because of the traffic.|We were late because the traffic.|We were late because of the traffic was bad.|because of + noun.
            M|Choose the correct sentence.|As it was raining, we took a taxi.|As of the rain, we took a taxi.|As raining, we took a taxi.|as + clause.
            M|Which can complete: 'The game was stopped ___ bad light.'?|due to|because|as|Noun → due to.
            M|Which can complete: 'I didn't call ___ my phone was dead.'?|because|because of|due to|Clause → because.
            M|Choose the correct sentence.|Since you're here, can you help me move this?|Since of you're here, can you help me?|Since you here, can you help me?|since + clause.
            A|We cancelled the trip because of the floods.
            A|As it was late, we went home.
            A|The delay was due to heavy rain.
            A|Since you're busy, I'll call later.
            T|Use 'because of'.|We were late because the traffic was bad.|We were late because of the bad traffic.;We were late because of the traffic.|because of + noun.
            T|Use 'as' at the start.|We went to bed early because we were tired.|As we were tired, we went to bed early.|As + clause.
            T|Use 'due to'.|The flight was cancelled because of a storm.|The flight was cancelled due to a storm.|due to + noun.
            T|Use 'because'.|The office closed early because of the strike.|The office closed early because there was a strike.;The office closed early because the workers were on strike.|because + clause.
            T|Use 'since' at the start.|You know the area, so you can drive.|Since you know the area, you can drive.|Since + clause.
            C|It was a holiday. The streets were empty.|As it was a holiday, the streets were empty.;Since it was a holiday, the streets were empty.;The streets were empty because it was a holiday.|Reason.
            C|There was a power cut. We couldn't work.|We couldn't work because of the power cut.;We couldn't work because there was a power cut.;We couldn't work due to the power cut.|Reason.
            C|He's ill. He won't come to the meeting.|As he's ill, he won't come to the meeting.;He won't come to the meeting because he's ill.;Since he's ill, he won't come to the meeting.|Reason.
            O|Put the email in order.|Dear Mr Kumar,;I'm afraid the delivery will be late due to a problem at our warehouse.;As we are short of staff, we need two more days.;We apologise for any problems this causes.|Greeting, reason (noun), reason (clause), apology.
            W|Write three sentences explaining why something was cancelled or delayed, using because of, due to and as.|The match was cancelled because of the rain. Our train was late due to fog. As the teacher was ill, the class was cancelled.|18
            W|Write two reasons for a decision you made recently.|I took the metro because of the traffic. Since it was cheaper, I booked an early flight.|14
            F|The museum is closed ___ to repairs.|due|due to.
            X|I'm tired because of I worked late.|I'm tired because I worked late.;I'm tired because of working late.|Clause → because.
            M|Choose the correct sentence.|The school closed due to the heavy snow.|The school closed due the heavy snow.|The school closed due to it snowed.|due to + noun.
            A|Because of the noise, I couldn't sleep.
            """),
        B1Topic("gr-b1-so-such-that", 71, result, "so hot that... / such a beautiful day that...", """
            F|The tea was ___ hot that I couldn't drink it.|so|so + adjective.
            F|It was ___ a beautiful day that we went to the beach.|such|such a + adjective + noun.
            F|There was so ___ traffic that we were late.|much|so much + uncountable.
            F|There were so ___ people that we couldn't get in.|many|so many + plural.
            F|She's such a good teacher ___ all her students pass.|that|such ... that.
            F|He spoke ___ fast that nobody understood him.|so|so + adverb.
            F|They are ___ nice people that everyone likes them.|such|such + adjective + plural noun.
            F|I was so tired ___ I fell asleep on the bus.|that|so ... that.
            F|It was such ___ long film that I fell asleep.|a|such a + adjective + noun.
            F|The exam was so ___ (difficult) that many students failed.|difficult|so + adjective.
            X|It was so beautiful day that we went out.|It was such a beautiful day that we went out.;The day was so beautiful that we went out.|Adjective + noun → such a.
            X|The test was such difficult that I failed.|The test was so difficult that I failed.|Adjective alone → so.
            X|There were such many people that we left.|There were so many people that we left.|so many + noun.
            X|It was a so good film that I watched it twice.|It was such a good film that I watched it twice.;The film was so good that I watched it twice.|such a + adjective + noun.
            X|She was such tired that she went to bed.|She was so tired that she went to bed.|Adjective alone → so.
            X|We had so much fun that we didn't want leave.|We had so much fun that we didn't want to leave.|want TO leave.
            M|Choose the correct sentence.|The room was so small that we couldn't move.|The room was such small that we couldn't move.|The room was so small than we couldn't move.|so + adjective + that.
            M|Choose the correct sentence.|It was such a hot day that we stayed inside.|It was so hot day that we stayed inside.|It was such hot a day that we stayed inside.|such a + adjective + noun.
            M|Choose the correct sentence.|I had so much work that I missed lunch.|I had so many work that I missed lunch.|I had such much work that I missed lunch.|so much + uncountable.
            M|Choose the correct sentence.|They're such good friends that they talk every day.|They're so good friends that they talk every day.|They're such a good friends that they talk every day.|such + adjective + plural noun.
            M|Choose the correct sentence.|The music was so loud that I couldn't think.|The music was such loud that I couldn't think.|The music was so loud as I couldn't think.|so ... that.
            A|The coffee was so strong that I couldn't sleep.
            A|It was such a funny story that we all laughed.
            A|There was so much rain that the roads flooded.
            A|She has such a kind heart that everyone loves her.
            T|Use 'so ... that'.|The bag was very heavy. I couldn't lift it.|The bag was so heavy that I couldn't lift it.;The bag was so heavy I couldn't lift it.|so + adjective + that.
            T|Use 'such ... that'.|It was a very boring lecture. I fell asleep.|It was such a boring lecture that I fell asleep.;It was such a boring lecture I fell asleep.|such a + adjective + noun.
            T|Use 'so many ... that'.|There were a lot of cars. We couldn't park.|There were so many cars that we couldn't park.|so many + plural.
            T|Change 'so' to 'such'.|The film was so good that I saw it twice.|It was such a good film that I saw it twice.|such a + adjective + noun.
            T|Change 'such' to 'so'.|It was such a cold night that the water froze.|The night was so cold that the water froze.|so + adjective.
            C|The mangoes were very sweet. I ate five.|The mangoes were so sweet that I ate five.;The mangoes were so sweet I ate five.|so ... that.
            C|He is a very good singer. He won the competition easily.|He is such a good singer that he won the competition easily.;He's such a good singer that he won the competition easily.|such a ... that.
            C|There was a lot of noise. I couldn't hear the phone.|There was so much noise that I couldn't hear the phone.|so much ... that.
            O|Put the story in order.|Last summer we went to Rajasthan.;It was so hot that we only went out in the evenings.;But the forts were such amazing places that we didn't mind.;We took so many photos that my phone was full!|Context, so, such, so many.
            W|Write three sentences about an exciting or difficult experience, using so ... that, such ... that and so many / so much.|The concert was so loud that my ears hurt. It was such an amazing night that I'll never forget it. There were so many people that we couldn't move.|20
            W|Write two sentences describing your favourite food with so and such.|My mother's biryani is so tasty that I always eat too much. It's such a special dish that we only make it on festivals.|16
            F|I was ___ hungry that I ate two plates of rice.|so|so + adjective.
            X|It was such an easy test so everyone passed.|It was such an easy test that everyone passed.|such ... THAT.
            M|Choose the correct sentence.|We were so late that we missed the start.|We were such late that we missed the start.|We were so late than we missed the start.|so ... that.
            A|He was so nervous that his hands were shaking.
            """),
        B1Topic("gr-b1-both-either-neither", 72, pairs, "both ... and, either ... or, neither ... nor", """
            F|___ my brother and my sister are doctors.|Both|both ... and.
            F|You can either call me ___ send a message.|or|either ... or.
            F|Neither the bus ___ the train was on time.|nor|neither ... nor.
            F|She speaks both Hindi ___ Bengali.|and|both ... and.
            F|We can go ___ today or tomorrow.|either|either ... or.
            F|___ Ravi nor Anil came to the party.|Neither|Neither ... nor.
            F|Both Kavya and her husband ___ (work) from home.|work|both ... and → plural verb.
            F|You can pay either by cash ___ by card.|or|either ... or.
            F|Neither my mother ___ my father speaks English.|nor|neither ... nor.
            F|The hotel was ___ cheap and clean.|both|both ... and.
            X|Both my parents and my sister is doctors.|Both my parents and my sister are doctors.|both ... and → plural verb.
            X|Neither Ravi nor Anil didn't come.|Neither Ravi nor Anil came.|neither = not; positive verb.
            X|You can pay either by cash or card by.|You can pay either by cash or by card.;You can pay either in cash or by card.|Same structure after either and or.
            X|Both of my friend live in Pune.|Both of my friends live in Pune.|both of + plural.
            X|Neither the food or the service was good.|Neither the food nor the service was good.|neither ... NOR.
            X|Either you come with us nor you stay here.|Either you come with us or you stay here.|either ... OR.
            M|Choose the correct sentence.|Both Arun and Divya passed the exam.|Both Arun or Divya passed the exam.|Both Arun and Divya passes the exam.|both ... and + plural.
            M|Choose the correct sentence.|Neither my phone nor my laptop works.|Neither my phone nor my laptop doesn't work.|Neither my phone or my laptop works.|neither ... nor + positive verb.
            M|Choose the correct sentence.|You can either wait here or come back later.|You can either wait here nor come back later.|You can both wait here or come back later.|either ... or.
            M|'Neither Sita nor Gita likes coffee.' This means:|Sita doesn't like coffee and Gita doesn't like coffee.|Both like coffee.|Only Gita likes coffee.|neither ... nor = not A and not B.
            M|'You can have either tea or coffee.' This means:|You can have one of them.|You must have both.|You can't have any.|either ... or = one of two.
            A|Both my sisters live in Bengaluru.
            A|We can either eat out or cook at home.
            A|Neither the doctor nor the nurse was there.
            A|She is both clever and kind.
            T|Use 'both ... and'.|Ravi plays cricket. His brother plays cricket too.|Both Ravi and his brother play cricket.|both ... and + plural.
            T|Use 'neither ... nor'.|The fridge doesn't work. The fan doesn't work either.|Neither the fridge nor the fan works.;Neither the fridge nor the fan work.|neither ... nor.
            T|Use 'either ... or'.|Maybe we'll go to Goa. Maybe we'll go to Kerala.|We'll go either to Goa or to Kerala.;We'll go to either Goa or Kerala.;We'll either go to Goa or Kerala.|either ... or.
            T|Use 'both ... and'.|The room was clean. It was also comfortable.|The room was both clean and comfortable.|both ... and.
            T|Use 'neither ... nor'.|I don't eat meat. I don't eat fish.|I eat neither meat nor fish.|neither ... nor.
            C|My mother can't drive. My father can't drive.|Neither my mother nor my father can drive.|neither ... nor.
            C|You can take the morning train. Or you can take the evening train.|You can take either the morning train or the evening train.;You can either take the morning train or the evening train.|either ... or.
            C|Maths is important. Science is important.|Both maths and science are important.|both ... and.
            O|Put the conversation in order.|What shall we do on Sunday?;We can either go to the lake or visit your aunt.;Neither sounds exciting!;OK, then let's do both a film and a dinner out.|Question, either / or, neither, both.
            W|Write three sentences about your family with both ... and, either ... or and neither ... nor.|Both my parents are teachers. Neither my brother nor I like maths. On Sundays we either visit our grandparents or go to the temple.|20
            W|Write two sentences describing a choice you have to make.|I can either study engineering or study medicine. Both options are interesting.|12
            F|___ of us knew the answer, so we asked the teacher.|Neither|Neither of us.
            X|Both the shirt and the trousers is too small.|Both the shirt and the trousers are too small.|both ... and → are.
            M|Choose the correct sentence.|I like both tea and coffee.|I like both tea or coffee.|I like either tea and coffee.|both ... and.
            A|Either Ravi or Sunita will call you.
            """),
        B1Topic("gr-b1-quantifiers", 73, quantifiers, "most of my friends, none of us, several times, plenty of time", """
            F|___ people like music.|Most|Most + noun (in general).
            F|Most ___ my colleagues take the metro.|of|most of + my + noun.
            F|___ of us knew the answer.|None|None of = not one.
            F|I've called her ___ times, but she doesn't answer.|several|several + plural.
            F|Don't hurry. We have plenty ___ time.|of|plenty of.
            F|There's hardly ___ milk left. Can you buy some?|any|hardly any = almost none.
            F|None of the students ___ (pass) the test. It was too hard.|passed|none + positive verb.
            F|Most of the food ___ (be) delicious.|was|Uncountable → was.
            F|I've been to Jaipur ___ times. I love it.|several;many|several + plural.
            F|There are plenty of ___ (chair) for everyone.|chairs|plenty of + plural.
            X|Most of people like holidays.|Most people like holidays.|In general → no 'of'.
            X|None of the students didn't pass.|None of the students passed.|none is already negative.
            X|We have plenty time.|We have plenty of time.|plenty OF.
            X|I've read that book several time.|I've read that book several times.;I have read that book several times.|several + plural.
            X|Most the shops close at nine.|Most of the shops close at nine.;Most shops close at nine.|most of the + noun.
            X|There's hardly no water in the tank.|There's hardly any water in the tank.;There is hardly any water in the tank.|hardly any.
            M|Choose the correct sentence.|Most of my friends live nearby.|Most my friends live nearby.|Most of friends live nearby.|most of + my + noun.
            M|Choose the correct sentence.|None of the shops was open.|None of the shops wasn't open.|None the shops was open.|none of + positive verb.
            M|Choose the correct sentence.|There's plenty of space in the car.|There's plenty space in the car.|There's plenty of spaces in the car is.|plenty of + noun.
            M|'We've got hardly any time.' This means:|We have almost no time.|We have a lot of time.|We have exactly enough time.|hardly any = almost none.
            M|Choose the correct sentence.|Several people complained about the noise.|Several person complained about the noise.|Several of people complained about the noise.|several + plural.
            A|Most of the guests arrived late.
            A|None of my friends were at home.
            A|We have plenty of food for everyone.
            A|I've seen that film several times.
            T|Use 'none of'.|No student in the class was late.|None of the students were late.;None of the students was late.|none of + the + plural.
            T|Use 'most'.|Almost all children like ice cream.|Most children like ice cream.|most + noun.
            T|Use 'plenty of'.|We have more than enough water.|We have plenty of water.|plenty of.
            T|Use 'hardly any'.|There is almost no sugar left.|There's hardly any sugar left.;There is hardly any sugar left.|hardly any.
            T|Use 'several'.|I've been to Mumbai four or five times.|I've been to Mumbai several times.;I have been to Mumbai several times.|several + plural.
            C|We have 30 minutes. We only need 10.|We have plenty of time.|plenty of.
            C|I asked ten people. Not one of them knew the way.|None of them knew the way.;None of the people knew the way.|none of.
            C|Eight of my ten cousins live in Chennai.|Most of my cousins live in Chennai.|most of.
            O|Put the survey results in order.|We asked 100 students about their phones.;Most of them use their phones for more than four hours a day.;Several students said they use them in class.;None of them wanted to give up their phone!|Context, most, several, none.
            W|Write three sentences about your class, office or family with most of, none of and several.|Most of my colleagues are young. None of us smoke. Several people cycle to work.|12
            W|Write two sentences about your kitchen with plenty of and hardly any.|We have plenty of rice. There's hardly any oil left.|10
            F|___ of the questions were easy, but a few were hard.|Most|Most of.
            X|None of us don't like spicy food.|None of us like spicy food.;None of us likes spicy food.|none + positive verb.
            M|Choose the correct sentence.|Most young people use social media.|Most of young people use social media.|Most the young people use social media.|In general → most + noun.
            A|Hardly anyone came to the meeting.
            """),
        B1Topic("gr-b1-comparing-modifiers", 74, comparing, "much bigger, a bit cheaper; the same as, similar to, different from", """
            F|Delhi is ___ bigger than Shimla.|much;far;a lot|Big difference → much / far.
            F|My flat is a ___ smaller than yours.|bit;little|Small difference → a bit.
            F|Your bag is the same ___ mine.|as|the same as.
            F|Your idea is similar ___ mine.|to|similar to.
            F|Life in the city is very different ___ life in a village.|from|different from.
            F|The train is ___ faster than the bus.|much;far;a lot|Big difference.
            F|Today is ___ warmer than yesterday. (just a little)|slightly;a bit;a little|Small difference.
            F|This phone is far ___ (good) than my old one.|better|good → better.
            F|My new job is much ___ (interesting) than my old one.|more interesting|long adjective → more.
            F|Her dress is ___ same colour as mine.|the|the same + noun + as.
            X|My new job is very better than my old one.|My new job is much better than my old one.;My new job is far better than my old one.|Not very + comparative.
            X|Your shoes are same like mine.|Your shoes are the same as mine.|the same as.
            X|This city is different to than my hometown.|This city is different from my hometown.|different from.
            X|My bike is similar with yours.|My bike is similar to yours.|similar to.
            X|The new road is a bit more wider.|The new road is a bit wider.|Not more + -er.
            X|Chennai is much more hot than Bengaluru.|Chennai is much hotter than Bengaluru.|Short adjective → hotter.
            M|Choose the correct sentence.|Kerala is much greener than Rajasthan.|Kerala is very greener than Rajasthan.|Kerala is much more green than Rajasthan is very.|much + comparative.
            M|Choose the correct sentence.|My phone is the same as yours.|My phone is the same like yours.|My phone is same as yours.|the same as.
            M|Choose the correct sentence.|This flat is slightly cheaper than the other one.|This flat is slightly more cheap than the other one.|This flat is slightly cheapest than the other one.|slightly + comparative.
            M|Choose the correct sentence.|Her accent is very different from mine.|Her accent is very different of mine.|Her accent is very different than to mine.|different from.
            M|Choose the correct sentence.|The second test was far easier.|The second test was very easier.|The second test was far more easy than.|far + comparative.
            A|The metro is much quicker than the bus.
            A|My sister's car is the same as mine.
            A|This exam was a bit easier than the last one.
            A|Village life is very different from city life.
            T|Show a big difference with 'much'.|A car is faster than a bicycle.|A car is much faster than a bicycle.|much + comparative.
            T|Show a small difference with 'a bit'.|My brother is taller than me. (only 2 cm)|My brother is a bit taller than me.;My brother is a little taller than me.;My brother is slightly taller than me.|a bit + comparative.
            T|Use 'the same as'.|My bag and your bag are identical.|My bag is the same as yours.;My bag is the same as your bag.|the same as.
            T|Use 'similar to'.|Your house and my house look almost the same.|Your house is similar to mine.;Your house is similar to my house.|similar to.
            T|Use 'different from'.|Tamil and Telugu are not the same.|Tamil is different from Telugu.|different from.
            C|My old phone was slow. My new phone is very, very fast.|My new phone is much faster than my old one.;My new phone is far faster than my old phone.|much / far + comparative.
            C|This shirt costs 500. That shirt costs 520.|This shirt is slightly cheaper than that one.;This shirt is a bit cheaper than that one.;This shirt is a little cheaper than that one.|small difference.
            C|My answer was 42. Ravi's answer was 42.|My answer was the same as Ravi's.;My answer was the same as Ravi's answer.|the same as.
            O|Put the comparison in order.|I've lived in both Pune and Mumbai.;Mumbai is much bigger and busier.;Pune is slightly cooler and a bit cheaper.;But the people in both cities are similar — friendly and helpful.|Context, big difference, small difference, similarity.
            W|Compare two places you know with much, a bit and different from.|Hyderabad is much bigger than my hometown. It's a bit hotter in summer. The food is very different from what I grew up with.|18
            W|Compare your life now with five years ago in two sentences.|My life is much busier now. My job is very different from my first job.|12
            F|The weather here is quite similar ___ the weather in Goa.|to|similar to.
            X|The bus is a lot more cheap than a taxi.|The bus is a lot cheaper than a taxi.;The bus is much cheaper than a taxi.|Short adjective → cheaper.
            M|Choose the correct sentence.|Your answer is the same as mine.|Your answer is the same to mine.|Your answer is same as mine.|the same as.
            A|Online classes are far more flexible.
            """),
        B1Topic("gr-b1-extreme-adjectives", 75, extreme, "very good → absolutely amazing", """
            F|The view from the top was absolutely ___ (very good).|amazing;fantastic;brilliant;wonderful|absolutely + extreme adjective.
            F|I'm absolutely ___ (very tired).|exhausted|tired → exhausted.
            F|It's ___ freezing today. Wear a jacket.|absolutely;really|absolutely / really + extreme.
            F|The food was ___ good.|very;really|very + normal adjective.
            F|Their new house is absolutely ___ (very big).|huge;enormous|big → huge.
            F|The film was absolutely ___ (very bad).|terrible;awful|bad → terrible.
            F|I'm ___ hungry. Let's eat.|very;really|very + normal adjective.
            F|After the long walk, I was absolutely ___ (very hungry).|starving|hungry → starving.
            F|Turn on the AC — it's absolutely ___ in here. (very hot)|boiling|hot → boiling.
            F|My boss was absolutely ___ (very angry).|furious|angry → furious.
            X|The film was very fantastic.|The film was absolutely fantastic.;The film was really fantastic.|Extreme → absolutely.
            X|I'm absolutely hungry.|I'm very hungry.;I'm absolutely starving.;I am very hungry.|Normal adjective → very.
            X|Their house is absolutely big.|Their house is very big.;Their house is absolutely huge.|big → very big / absolutely huge.
            X|The room was very tiny.|The room was absolutely tiny.;The room was really tiny.|Extreme → absolutely.
            X|It was absolutely cold last night.|It was very cold last night.;It was absolutely freezing last night.|Normal → very.
            X|The kitchen was very filthy.|The kitchen was absolutely filthy.;The kitchen was really filthy.|Extreme → absolutely.
            M|Choose the correct sentence.|The concert was absolutely brilliant.|The concert was very brilliant.|The concert was absolutely good.|absolutely + extreme.
            M|Choose the correct sentence.|I'm very tired.|I'm absolutely tired.|I'm very exhausted.|very + normal.
            M|Which adjective is extreme?|fascinating|interesting|good|interesting → fascinating.
            M|Choose the correct sentence.|It's really boiling in here.|It's very boiling in here.|It's absolutely hot in here.|really + extreme.
            M|Choose the correct sentence.|The museum was absolutely fascinating.|The museum was very fascinating.|The museum was absolutely interesting.|absolutely + extreme.
            A|The food was absolutely delicious.
            A|I'm absolutely exhausted after the trip.
            A|It's really freezing this morning.
            A|The hotel room was very small.
            T|Use an extreme adjective with 'absolutely'.|The weather was very cold.|The weather was absolutely freezing.|cold → freezing.
            T|Use an extreme adjective with 'absolutely'.|I was very surprised.|I was absolutely amazed.;I was absolutely astonished.|surprised → amazed.
            T|Use an extreme adjective with 'absolutely'.|Their garden is very big.|Their garden is absolutely huge.;Their garden is absolutely enormous.|big → huge.
            T|Use a normal adjective with 'very'.|The exam was absolutely terrible.|The exam was very bad.|terrible → very bad.
            T|Use an extreme adjective with 'absolutely'.|The documentary was very interesting.|The documentary was absolutely fascinating.|interesting → fascinating.
            C|I didn't eat all day. I'm very, very hungry.|I'm absolutely starving.;I'm starving.;I am absolutely starving.|hungry → starving.
            C|The puppy is very, very small.|The puppy is absolutely tiny.;The puppy is tiny.|small → tiny.
            C|The show was very, very good.|The show was absolutely amazing.;The show was absolutely brilliant.;The show was absolutely fantastic.|good → amazing.
            O|Put the review in order.|We had dinner at Spice Garden last night.;The food was absolutely delicious.;The staff were very friendly.;But the prices were absolutely ridiculous!|Context, extreme, normal, extreme.
            W|Describe a holiday or a day out with two extreme adjectives (with absolutely) and one normal adjective (with very).|The beach was absolutely beautiful. The water was very warm. By the evening we were absolutely exhausted.|16
            W|Write two sentences about the weather this week using extreme adjectives.|On Monday it was absolutely boiling. Last night it was absolutely freezing.|10
            F|Her singing was absolutely ___ (very good).|amazing;brilliant;fantastic;wonderful;incredible|absolutely + extreme.
            X|The traffic today was absolutely bad.|The traffic today was very bad.;The traffic today was absolutely terrible.;The traffic today was absolutely awful.|bad → very bad / absolutely terrible.
            M|Choose the correct sentence.|I was absolutely furious with him.|I was very furious with him.|I was absolutely angry with him.|absolutely + extreme.
            A|The view was absolutely breathtaking.
            """),
    )
}
