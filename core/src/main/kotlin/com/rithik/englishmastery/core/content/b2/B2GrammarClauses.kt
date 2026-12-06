package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section F (syllabus 42–52): participle, relative, cleft, noun, concession and purpose clauses. */
internal object B2GrammarClauses {

    private val ingClauses = rule("b2-participle-clauses-ing", "Participle clauses with -ing", B2, CLAUSES,
        "An -ing clause can replace a full clause with a linker (when, because, and, so) to make writing shorter and more fluent.",
        """
        Time (= while / when): Walking home, I saw an accident. (= While I was walking home...)
        Reason (= because / as): Not knowing the way, we asked a policeman. (= Because we didn't know...)
        Result (= so / and so): The river burst its banks, flooding the whole village.
        After a conjunction: After finishing dinner, we went for a walk. / Before leaving, check the windows.
        The subject of the -ing clause must be the same as the main subject: NOT Walking home, the rain started.
        """,
        listOf("Feeling tired, she went to bed early.", "Not having a car, I take the bus to work.", "The storm hit the coast, destroying hundreds of homes.", "Before signing the contract, read it carefully."),
        listOf("Walking to school, the rain started." to "Same subject needed: Walking to school, I got caught in the rain.",
            "Didn't know the answer, I stayed quiet." to "Negative: Not knowing the answer, I stayed quiet.",
            "After to finish work, I went to the gym." to "After + -ing: After finishing work, I went to the gym."),
        "Stories, reports, essays and any writing where you want to sound fluent.",
        "-ing clause = when / because / so + the same subject. Negative: Not + -ing.")

    private val havingClauses = rule("b2-participle-clauses-having-past", "Participle clauses: having done and past participle clauses", B2, CLAUSES,
        "Having + past participle shows that one action finished before another. A past participle clause has a passive meaning.",
        """
        Having + past participle (first action finished): Having finished the report, she went home. (= After she had finished...)
        Negative: Not having seen the film, I couldn't comment.
        Past participle clause (passive meaning): Built in 1890, the bridge is still in use. (= It was built in 1890...)
        Shocked by the news, he sat down. (= He was shocked by the news...)
        Again, the subject must match the subject of the main clause.
        """,
        listOf("Having lived in Japan, he speaks Japanese well.", "Having been warned about the traffic, we left early.", "Written in simple English, the book is perfect for learners.", "Surrounded by mountains, the village is very peaceful."),
        listOf("Having finish the exam, she left." to "Past participle: Having finished the exam.",
            "Built in 1650, tourists love the fort." to "Same subject: Built in 1650, the fort is popular with tourists.",
            "Not having saw the email, I missed the meeting." to "Not having seen the email."),
        "Formal writing, biographies, descriptions of places, reports.",
        "Having done = after (first action) · Past participle clause = passive meaning.")

    private val reducedRelative = rule("b2-reduced-relative-clauses", "Reduced relative clauses", B2, CLAUSES,
        "We can shorten some relative clauses by leaving out who / which / that and the verb be.",
        """
        Active → -ing: The man who is standing by the door is my uncle. → The man standing by the door is my uncle.
        Passive → past participle: The car which was parked outside was stolen. → The car parked outside was stolen.
        After first, last, next, only, superlatives → to-infinitive: She was the first woman to climb Everest. (= who climbed)
        -ing can also replace a present simple: People living near the airport complain about the noise. (= who live)
        """,
        listOf("Students wishing to join the trip should sign up today.", "Most of the goods sold in this shop are made locally.", "He was the last person to leave the building.", "The woman sitting next to me was a famous writer."),
        listOf("The man stood by the door is my uncle." to "Active meaning → -ing: The man standing by the door.",
            "The cars making in this factory are exported." to "Passive meaning → past participle: The cars made in this factory.",
            "She was the first person who reached the summit." to "Also possible (shorter): the first person to reach the summit."),
        "Formal writing, descriptions, news, instructions and notices.",
        "who is doing → doing · which was done → done · the first who did → the first to do.")

    private val prepRelative = rule("b2-relative-prepositions", "Relative clauses with prepositions", B2, CLAUSES,
        "When a relative clause needs a preposition, it can go at the end (informal) or before which / whom (formal).",
        """
        Informal: This is the house (that) I grew up in. / The person I spoke to was very helpful.
        Formal: This is the house in which I grew up. / The person to whom I spoke was very helpful.
        After a preposition, use whom (people) and which (things) — never who or that.
        Common: the reason for which, the extent to which, the way in which, the people with whom.
        """,
        listOf("The company for which she works is based in Chennai.", "The colleague with whom I share an office is very quiet.", "That's the topic I wanted to talk about.", "The hotel at which we stayed was excellent."),
        listOf("The man to who I spoke was rude." to "After a preposition → whom: The man to whom I spoke.",
            "The city in that I was born is very old." to "After a preposition → which: The city in which I was born.",
            "This is the flat in which I live in." to "Use the preposition only once: the flat in which I live / the flat I live in."),
        "Formal letters, reports, academic writing; the informal version in speech.",
        "Formal: preposition + whom / which · Informal: preposition at the end.")

    private val sentenceRelative = rule("b2-relative-which-quantifiers", "which for whole sentences and all of whom / some of which", B2, CLAUSES,
        "which can refer to a whole idea, not just a noun. After quantifiers, use of whom (people) or of which (things).",
        """
        Sentence relative: He passed all his exams, which surprised everyone. (which = the fact that he passed)
        Always use a comma, and always which (not that or what).
        Quantifier + of whom / of which: I have two brothers, both of whom live abroad. / She has many books, most of which are in Hindi.
        Common: all of, both of, some of, many of, most of, none of, neither of, one of, a few of, half of.
        whose for things in formal writing: a company whose profits have doubled.
        """,
        listOf("The train was cancelled, which meant we had to take a taxi.", "I met fifty students, many of whom spoke three languages.", "He bought three phones, none of which worked properly.", "She didn't call me, which was a bit strange."),
        listOf("He forgot my birthday, what made me sad." to "Sentence relative → which: which made me sad.",
            "I have two sisters, both of them are doctors." to "One sentence: two sisters, both of whom are doctors.",
            "She has many friends, most of who live nearby." to "After a quantifier → whom: most of whom."),
        "Adding comments to stories, formal writing, describing groups of people or things.",
        ", which... = comment on the whole idea · all of whom / some of which = part of a group.")

    private val whatever = rule("b2-whatever-whoever-however", "whatever, whoever, wherever, whenever, however, no matter", B2, CLAUSES,
        "These words mean 'it doesn't matter what / who / where / when / how'.",
        """
        whatever / whoever / wherever / whenever / whichever: You can eat whatever you like. / Whoever wins, we'll celebrate.
        however + adjective / adverb: However hard I try, I can't sleep. (= it doesn't matter how hard)
        no matter + what / who / where / how: No matter what happens, I'll support you.
        Use the present for future meaning: Whatever you decide, call me. (NOT will decide)
        """,
        listOf("Sit wherever you want.", "However tired you are, you should finish the work.", "No matter how much I eat, I'm always hungry.", "Whenever I visit Kerala, I eat appam."),
        listOf("Whatever will happen, don't panic." to "Present for future: Whatever happens, don't panic.",
            "However I try hard, I can't understand it." to "however + adjective / adverb: However hard I try.",
            "No matter what you say it, I won't change my mind." to "No matter what you say, I won't change my mind."),
        "Reassuring people, giving freedom of choice, expressing determination.",
        "whatever / whoever / wherever... = any · however + adjective = no matter how · no matter + wh-word.")

    private val cleftIt = rule("b2-cleft-it", "Cleft sentences with It", B2, SENTENCE_STRUCTURE,
        "Use It is / It was ... that / who ... to emphasise one part of a sentence.",
        """
        Normal: Priya broke the window. Cleft: It was Priya who broke the window. (not someone else)
        It was the window that Priya broke. (not the door) / It was yesterday that she broke it. (not today)
        Use who or that for people, that for things, times and places.
        It's not... that... for correcting: It's not the money that worries me — it's the time.
        """,
        listOf("It was my grandmother who taught me to cook.", "It's the noise that I can't stand.", "It was in Goa that they first met.", "It wasn't until midnight that we got home."),
        listOf("It was Ravi which called you." to "People → who / that: It was Ravi who called you.",
            "It was in 2010 when I moved here." to "Use that: It was in 2010 that I moved here.",
            "Was it the price what you didn't like?" to "Use that: Was it the price that you didn't like?"),
        "Correcting misunderstandings, emphasising in speeches and essays, telling stories.",
        "It is / was + focus + who / that + the rest of the sentence.")

    private val cleftWhat = rule("b2-cleft-what-all", "Cleft sentences with What, All and The thing", B2, SENTENCE_STRUCTURE,
        "Start with What / All / The thing (that) to focus attention on the most important information at the end.",
        """
        What + clause + is / was + focus: What I need is a long holiday. / What surprised me was her reaction.
        What + subject + do / did + is / was + (to) + verb: What I did was (to) call the police.
        All (= the only thing): All I want is some peace and quiet.
        The thing / The reason / The place / The person: The thing (that) I love about Mumbai is the energy. / The reason (why) I left was the salary.
        """,
        listOf("What I really want is to travel the world.", "What annoys me is people being late.", "All you have to do is press this button.", "The reason I called is to invite you to dinner."),
        listOf("What I need it is more time." to "Don't repeat the subject: What I need is more time.",
            "The thing what I like is the food." to "The thing (that) I like is the food.",
            "All I want are a quiet weekend." to "All I want is + singular / noun phrase."),
        "Presentations, emphasising your main point, explaining reasons and feelings.",
        "What... is / was... · All... is... · The thing (that)... is...")

    private val nounClauses = rule("b2-noun-clauses", "Noun clauses: the fact that, whether, what, how", B2, CLAUSES,
        "A whole clause can act like a noun: as the subject, the object or after a preposition.",
        """
        As subject: What she said surprised everyone. / Whether we go or not depends on the weather. / How he got the job is a mystery.
        the fact that (after prepositions or as subject): Despite the fact that it was raining, we went out. / The fact that he lied upsets me.
        After prepositions use whether, not if: It depends on whether the shop is open.
        Word order in noun clauses is statement order: I don't understand why he left. (NOT why did he leave)
        """,
        listOf("What you need is a good night's sleep.", "Whether he comes or not doesn't matter.", "The fact that she apologised made me feel better.", "I'm worried about how much it will cost."),
        listOf("It depends on if it rains." to "After a preposition → whether: depends on whether it rains.",
            "I don't know why did she leave." to "Statement order: why she left.",
            "That he was late it annoyed me." to "Don't repeat the subject: The fact that he was late annoyed me."),
        "Essays, formal writing, explaining opinions and uncertainty.",
        "what / whether / how + statement order · the fact that · whether (not if) after prepositions.")

    private val concession = rule("b2-concession-advanced", "Concession: despite the fact that, however + adjective, much as, adjective + as / though", B2, CLAUSES,
        "B2 learners can show contrast in more varied and formal ways.",
        """
        despite / in spite of the fact that + clause: Despite the fact that he was ill, he went to work.
        however + adjective / adverb + subject + verb: However difficult it is, we must try.
        much as + clause (= although I really...): Much as I like him, I can't lend him money.
        adjective + as / though + subject + be (formal): Tired as she was, she kept walking. (= Although she was tired)
        though at the end of a sentence (informal): The film was long. I enjoyed it, though.
        """,
        listOf("Despite the fact that the hotel was expensive, we stayed there.", "Much as I love my job, I need a break.", "Strange as it may seem, I've never been to Delhi.", "It was raining. We had a great time, though."),
        listOf("Despite he was tired, he finished the race." to "despite + noun / -ing / the fact that: Despite the fact that he was tired.",
            "Much as I like him, but I can't help him." to "Don't add but: Much as I like him, I can't help him.",
            "Tired as was she, she kept going." to "Word order: Tired as she was."),
        "Essays, formal writing and speaking, balanced arguments.",
        "despite the fact that + clause · however + adjective · much as · adjective + as / though + subject + verb.")

    private val purposeAdv = rule("b2-purpose-advanced", "Purpose: so as (not) to, in order that, for fear of, in case of", B2, CLAUSES,
        "B2 adds more formal and more precise ways to express purpose.",
        """
        so as to / so as not to + verb: We left early so as not to miss the train. (more natural than 'to not miss')
        in order not to + verb: He spoke quietly in order not to wake the baby.
        in order that + subject + can / could / would / might (formal): We sent the documents early in order that they could be checked.
        for fear of + -ing / noun, for fear that: She didn't speak for fear of making a mistake.
        in case of + noun (notices): In case of fire, use the stairs.
        """,
        listOf("I wrote it down so as not to forget.", "They whispered so as not to disturb anyone.", "He didn't complain for fear of losing his job.", "In case of emergency, call 112."),
        listOf("I left early for not to miss the bus." to "so as not to / in order not to: so as not to miss the bus.",
            "She studied hard so as to not fail." to "Natural order: so as not to fail.",
            "He didn't call for fear to wake her." to "for fear of + -ing: for fear of waking her."),
        "Formal writing, instructions, notices, explaining careful behaviour.",
        "so as (not) to · in order (not) to · in order that + modal · for fear of + -ing · in case of + noun.")

    val rules = listOf(ingClauses, havingClauses, reducedRelative, prepRelative, sentenceRelative, whatever, cleftIt, cleftWhat, nounClauses, concession, purposeAdv)

    val topics = listOf(
        B2Topic("gr-b2-participle-clauses-ing", 42, ingClauses, "Feeling tired, she went to bed early.", """
            F|___ (feel) tired, she went to bed early.|Feeling|-ing clause = because she felt.
            F|___ knowing the way, we asked a policeman.|Not|Negative: Not + -ing.
            F|The storm hit the coast, ___ (destroy) hundreds of homes.|destroying|Result clause.
            F|Before ___ (sign) the contract, read it carefully.|signing|Before + -ing.
            F|___ (walk) through the market, I met an old friend.|Walking|Time: while I was walking.
            F|After ___ (finish) dinner, we watched a film.|finishing|After + -ing.
            F|___ (be) the eldest child, I had to look after my sisters.|Being|Reason: because I was.
            F|The river flooded, ___ (force) people to leave their homes.|forcing|Result.
            F|___ (not / want) to be late, he took a taxi.|Not wanting|Negative reason.
            F|While ___ (wait) for the bus, I read the newspaper.|waiting|While + -ing.
            F|___ (hear) a strange noise, she called the police.|Hearing|Reason / time.
            F|He left the room without ___ (say) goodbye.|saying|without + -ing.
            X|Walking to school, the rain started.|Walking to school, I got caught in the rain.;While I was walking to school, the rain started.|Same subject needed.
            X|Didn't know the answer, I stayed quiet.|Not knowing the answer, I stayed quiet.|Not + -ing.
            X|After to finish work, I went to the gym.|After finishing work, I went to the gym.|After + -ing.
            X|Being very hungry, so I ate two plates of rice.|Being very hungry, I ate two plates of rice.|No 'so'.
            X|Not wanted to wake the baby, she whispered.|Not wanting to wake the baby, she whispered.|wanting.
            X|Before leave, switch off the lights.|Before leaving, switch off the lights.|Before + -ing.
            X|The prices rose, made life difficult for everyone.|The prices rose, making life difficult for everyone.|Result → -ing.
            X|Opening the door, the cat ran out.|When I opened the door, the cat ran out.;Opening the door, I saw the cat run out.|Same subject needed.
            M|Choose the correct sentence.|Feeling ill, Arjun stayed at home.|Feeling ill, the day was spent at home.|Felt ill, Arjun stayed at home.|Same subject.
            M|'Not having any money, he couldn't buy a ticket.' What does the -ing clause mean?|Because he didn't have any money|Although he had money|After he spent his money|Reason.
            M|Choose the correct sentence.|The earthquake shook the city, damaging many buildings.|The earthquake shook the city, damaged many buildings.|The earthquake shook the city, to damage many buildings.|Result → -ing.
            M|Which sentence is NOT correct?|Driving to work, my phone rang.|Driving to work, I heard my phone ring.|While I was driving to work, my phone rang.|Dangling participle.
            M|Choose the correct sentence.|After graduating, she moved to Bengaluru.|After graduate, she moved to Bengaluru.|After graduated, she moved to Bengaluru.|After + -ing.
            M|'Knowing his temper, I didn't argue.' This means:|Because I knew his temper, I didn't argue.|Although I knew his temper, I argued.|I didn't know his temper.|Reason.
            A|Feeling nervous, she walked onto the stage.
            A|Not knowing what to do, I called my father.
            A|The fire spread quickly, destroying the whole building.
            A|After leaving school, he joined the army.
            A|Looking out of the window, I saw a rainbow.
            T|Rewrite with an -ing clause.|Because I didn't have an umbrella, I got wet.|Not having an umbrella, I got wet.|Not + -ing.
            T|Rewrite with an -ing clause.|While I was cleaning my room, I found an old photo.|Cleaning my room, I found an old photo.;While cleaning my room, I found an old photo.|-ing for time.
            T|Rewrite with an -ing clause.|The bus broke down, and so it blocked the road for hours.|The bus broke down, blocking the road for hours.|Result.
            T|Rewrite with 'Before + -ing'.|Before you leave, lock all the doors.|Before leaving, lock all the doors.|Before + -ing.
            T|Rewrite with an -ing clause.|Because she was a doctor, she knew what to do.|Being a doctor, she knew what to do.|Being = because she was.
            T|Rewrite with 'After + -ing'.|After he had finished his exams, he went on holiday.|After finishing his exams, he went on holiday.|After + -ing.
            C|You heard the news. Then you called your sister. Combine with an -ing clause.|Hearing the news, I called my sister.;After hearing the news, I called my sister.|-ing clause.
            C|You didn't want to disturb anyone, so you left quietly.|Not wanting to disturb anyone, I left quietly.|Not + -ing.
            C|Heavy rain fell all night. As a result, the roads were flooded.|Heavy rain fell all night, flooding the roads.|Result clause.
            O|Put the story in order.|Arriving at the station, I realised I had forgotten my ticket.;Not having time to go home, I bought a new one.;Running to the platform, I jumped onto the train.;Sitting down, I found my old ticket in my pocket!|Arrival, decision, action, twist.
            W|Write two sentences with -ing clauses: one for time and one for reason.|Walking home from work, I saw a beautiful sunset. Not feeling well, I went to bed early.|14
            W|Write a sentence with a result clause (…, -ing).|The heavy rain continued for days, causing floods in many villages.|9
            W|Write an instruction using 'Before + -ing'.|Before submitting your form, check all your details carefully.|7
            """),
        B2Topic("gr-b2-participle-clauses-having-past", 43, havingClauses, "Having finished the report, she went home. Built in 1890, the bridge is still used.", """
            F|___ finished the report, she went home.|Having|Having + past participle.
            F|Having ___ (live) in Japan, he speaks Japanese well.|lived|Past participle.
            F|___ in 1890, the bridge is still in use. (build)|Built|Past participle clause = passive.
            F|Not having ___ (see) the film, I couldn't comment.|seen|Not having + past participle.
            F|___ by the news, he sat down. (shock)|Shocked|Passive meaning.
            F|Having ___ (be) warned about the traffic, we left early.|been|Having been + past participle.
            F|___ in simple English, the book is perfect for learners. (write)|Written|Passive meaning.
            F|Having ___ (lose) his keys, he had to break a window.|lost|lose → lost.
            F|___ by mountains, the village is very peaceful. (surround)|Surrounded|Passive meaning.
            F|Having ___ (spend) all her money, she had to walk home.|spent|spend → spent.
            F|___ correctly, this medicine is very safe. (use)|Used|If it is used correctly.
            F|Having ___ (finish) university, she started her own company.|finished|Having + past participle.
            X|Having finish the exam, she left.|Having finished the exam, she left.|Past participle.
            X|Built in 1650, tourists love the fort.|Built in 1650, the fort is popular with tourists.|Same subject.
            X|Not having saw the email, I missed the meeting.|Not having seen the email, I missed the meeting.|seen.
            X|Having been ate dinner, we went out.|Having eaten dinner, we went out.|Having + past participle (active).
            X|Writing in 1920, the novel is still popular.|Written in 1920, the novel is still popular.|Passive meaning → past participle.
            X|Having lost my job, so I moved back home.|Having lost my job, I moved back home.|No 'so'.
            X|Shocking by the price, we left the shop.|Shocked by the price, we left the shop.|Passive meaning → -ed.
            X|Having being told the truth, she cried.|Having been told the truth, she cried.|been.
            M|'Having paid the bill, we left.' What happened first?|We paid the bill.|We left.|Both at the same time.|Having = first action.
            M|Choose the correct sentence.|Painted in bright colours, the house looks lovely.|Painting in bright colours, the house looks lovely.|Painted in bright colours, I love the house.|Passive meaning, same subject.
            M|Choose the correct sentence.|Having been injured, he couldn't play.|Having injured, he couldn't play by someone.|Having been injure, he couldn't play.|Having been + past participle.
            M|'Made in Italy, these shoes are expensive.' This means:|These shoes, which are made in Italy, are expensive.|These shoes make Italy expensive.|Italy made the shoes expensive.|Passive meaning.
            M|Choose the correct sentence.|Not having studied, she failed the test.|Not studied, she failed the test having.|Having not studying, she failed the test.|Not having + past participle.
            M|Which sentence is NOT correct?|Having arrived late, the film had already started.|Having arrived late, we missed the start of the film.|Arriving late, we missed the start.|Same subject needed.
            A|Having finished my homework, I went out to play.
            A|Built in the 16th century, the temple attracts many visitors.
            A|Not having eaten all day, he was very hungry.
            A|Exhausted by the journey, they went straight to bed.
            A|Having been told about the problem, the manager acted quickly.
            T|Rewrite with 'Having'.|After she had locked the door, she went to bed.|Having locked the door, she went to bed.|Having + past participle.
            T|Rewrite with a past participle clause.|The palace was built in 1700, and it is now a museum.|Built in 1700, the palace is now a museum.|Passive meaning.
            T|Rewrite with 'Not having'.|Because I hadn't read the instructions, I made a mistake.|Not having read the instructions, I made a mistake.|Not having.
            T|Rewrite with 'Having been'.|After he had been promoted, he moved to Delhi.|Having been promoted, he moved to Delhi.|Having been.
            T|Rewrite with a past participle clause.|The book was translated into twenty languages, and it became a bestseller.|Translated into twenty languages, the book became a bestseller.|Passive meaning.
            T|Rewrite with 'Having'.|Because they had missed the last bus, they took a taxi.|Having missed the last bus, they took a taxi.|Having + past participle.
            C|You saved enough money. Then you bought a scooter. Combine with 'Having'.|Having saved enough money, I bought a scooter.|Having + past participle.
            C|The museum was opened in 1950. It has over a million objects. Combine.|Opened in 1950, the museum has over a million objects.|Past participle clause.
            C|She was disappointed by the result. She asked for a recount. Combine.|Disappointed by the result, she asked for a recount.|Passive meaning.
            O|Put the biography in order.|Born in a small village in 1950, Rao was the son of a farmer.;Having finished school, he moved to Chennai to study.;Inspired by his teachers, he became a scientist.;Having won many awards, he retired in 2015.|Birth, education, inspiration, later life.
            W|Write two sentences: one with 'Having + past participle' and one with a past participle clause.|Having finished my degree, I started working in a bank. Built in 1920, our school is the oldest in the town.|17
            W|Write a sentence describing a place with a past participle clause.|Surrounded by tea gardens, Munnar is one of the most beautiful places in Kerala.|11
            W|Write a sentence with 'Not having + past participle'.|Not having slept the night before, I found it hard to concentrate.|10
            """),
        B2Topic("gr-b2-reduced-relative-clauses", 44, reducedRelative, "The man standing by the door. The car parked outside. The first to leave.", """
            F|The man ___ (stand) by the door is my uncle.|standing|who is standing → standing.
            F|The car ___ (park) outside was stolen.|parked|which was parked → parked.
            F|She was the first woman ___ climb Everest from our state.|to|first + to-infinitive.
            F|People ___ (live) near the airport complain about the noise.|living|who live → living.
            F|Most of the goods ___ (sell) in this shop are made locally.|sold|which are sold → sold.
            F|He was the last person ___ (leave) the building.|to leave|last + to-infinitive.
            F|Students ___ (wish) to join the trip should sign up today.|wishing|who wish → wishing.
            F|The woman ___ (sit) next to me was a famous writer.|sitting|who was sitting → sitting.
            F|The houses ___ (damage) in the flood are being repaired.|damaged|which were damaged → damaged.
            F|He's the only player ___ (score) in every match.|to score;to have scored|only + to-infinitive.
            F|The letter ___ (write) by my grandfather is in the museum.|written|which was written → written.
            F|Anyone ___ (want) a ticket should call this number.|wanting|who wants → wanting.
            X|The man stood by the door is my uncle.|The man standing by the door is my uncle.|Active → -ing.
            X|The cars making in this factory are exported.|The cars made in this factory are exported.|Passive → past participle.
            X|She was the first person reached the summit.|She was the first person to reach the summit.|first + to-infinitive.
            X|The people waited for the bus were cold.|The people waiting for the bus were cold.|Active → -ing.
            X|The report writing by the committee was long.|The report written by the committee was long.|Passive → past participle.
            X|He was the only one who to pass the test.|He was the only one to pass the test.;He was the only one who passed the test.|to-infinitive or full clause.
            X|Anyone wanted to leave early should tell me.|Anyone wanting to leave early should tell me.|Active → -ing.
            X|The bridge build in 1850 is still safe.|The bridge built in 1850 is still safe.|built.
            M|Choose the correct sentence.|The boy playing the guitar is my brother.|The boy played the guitar is my brother.|The boy plays the guitar is my brother.|Active → -ing.
            M|Choose the correct sentence.|The money stolen from the bank was never found.|The money stealing from the bank was never found.|The money stole from the bank was never found.|Passive → past participle.
            M|Choose the correct sentence.|He was the first to arrive.|He was the first arriving.|He was the first arrived.|first + to-infinitive.
            M|'Passengers travelling to Delhi should go to gate 5.' This means:|Passengers who are travelling to Delhi|Passengers who travelled to Delhi|Delhi's passengers travel|Reduced relative.
            M|Choose the correct sentence.|Products made in India are sold worldwide.|Products making in India are sold worldwide.|Products are made in India sold worldwide.|Passive → past participle.
            M|Choose the correct sentence.|She was the youngest person to win the award.|She was the youngest person winning the award ever.|She was the youngest person won the award.|superlative + to-infinitive.
            A|The woman talking to the manager is my aunt.
            A|Most of the vegetables sold here are organic.
            A|He was the first person to call me on my birthday.
            A|Children living in cities often have less space to play.
            A|The photos taken at the wedding are beautiful.
            T|Shorten the relative clause.|The girl who is wearing the red dress is my cousin.|The girl wearing the red dress is my cousin.|who is wearing → wearing.
            T|Shorten the relative clause.|The cars which were damaged in the accident were towed away.|The cars damaged in the accident were towed away.|which were damaged → damaged.
            T|Shorten the relative clause.|She was the first person who finished the test.|She was the first person to finish the test.|first + to-infinitive.
            T|Shorten the relative clause.|Anyone who needs help should ask at the desk.|Anyone needing help should ask at the desk.|who needs → needing.
            T|Shorten the relative clause.|The paintings which were stolen last year have been found.|The paintings stolen last year have been found.|which were stolen → stolen.
            T|Shorten the relative clause.|He was the last man who left the ship.|He was the last man to leave the ship.|last + to-infinitive.
            C|Point out your father: he's the man who is reading the newspaper.|My father is the man reading the newspaper.;That's my father reading the newspaper.|Reduced relative.
            C|Write a notice: visitors who arrive after six must use the side entrance.|Visitors arriving after six must use the side entrance.|Reduced relative.
            C|Kalpana Chawla was the first Indian-born woman who went to space.|Kalpana Chawla was the first Indian-born woman to go to space.|first + to-infinitive.
            O|Put the notice in order.|Attention all students.;Students wishing to join the cricket team should come to the ground at four.;Anyone not able to attend should email the coach.;Forms collected after Friday will not be accepted.|Opening, -ing reduced clause, condition, past participle clause.
            W|Write two sentences with reduced relative clauses: one with -ing and one with a past participle.|The man selling vegetables outside my house is very friendly. Most of the clothes made in this factory are exported.|17
            W|Write a sentence with 'the first / the last / the only + to-infinitive'.|My grandmother was the first woman in our village to go to university.|11
            W|Write a notice sentence using a reduced relative clause.|Passengers travelling with small children may board first.|6
            """),
        B2Topic("gr-b2-relative-prepositions", 45, prepRelative, "The company for which she works. The person I spoke to.", """
            F|The company for ___ she works is based in Chennai.|which|preposition + which.
            F|The colleague with ___ I share an office is very quiet.|whom|preposition + whom.
            F|That's the topic I wanted to talk ___.|about|Informal: preposition at the end.
            F|The hotel at ___ we stayed was excellent.|which|at which.
            F|The person to whom I ___ (speak) was very helpful.|spoke|Formal relative clause.
            F|This is the house in ___ I grew up.|which|in which.
            F|The man ___ whom she is engaged is a doctor.|to|engaged to whom.
            F|The reason for ___ I am writing is to complain.|which|reason for which.
            F|The friend I was waiting ___ never arrived.|for|wait for (preposition at the end).
            F|The extent to ___ the climate is changing is alarming.|which|the extent to which.
            F|The people ___ whom I work are very friendly.|with|work with.
            F|That's the box ___ which I keep my old letters.|in|in which.
            X|The man to who I spoke was rude.|The man to whom I spoke was rude.;The man I spoke to was rude.|whom after a preposition.
            X|The city in that I was born is very old.|The city in which I was born is very old.;The city that I was born in is very old.|which after a preposition.
            X|This is the flat in which I live in.|This is the flat in which I live.;This is the flat I live in.|Preposition only once.
            X|The friend with who I travelled is Japanese.|The friend with whom I travelled is Japanese.;The friend I travelled with is Japanese.|whom.
            X|The music which I listen is very relaxing.|The music which I listen to is very relaxing.;The music I listen to is very relaxing.|listen TO.
            X|The way in that he spoke was strange.|The way in which he spoke was strange.;The way he spoke was strange.|in which.
            X|The candidate for whom we voted for lost.|The candidate for whom we voted lost.;The candidate we voted for lost.|Preposition once.
            X|The office at which I work at is in the centre.|The office at which I work is in the centre.;The office I work at is in the centre.|Preposition once.
            M|Choose the formal sentence.|The person to whom I sent the email has not replied.|The person who I sent the email to hasn't replied.|The person I sent it to hasn't replied.|preposition + whom = formal.
            M|Choose the correct sentence.|The chair on which he was sitting broke.|The chair on that he was sitting broke.|The chair on who he was sitting broke.|on which.
            M|Choose the correct sentence.|The people I live with are students.|The people I live with them are students.|The people with I live are students.|Preposition at the end.
            M|Which sentence is NOT correct?|The man with who she works is kind.|The man with whom she works is kind.|The man she works with is kind.|After a preposition → whom.
            M|Choose the correct sentence.|The hospital in which I was born has closed.|The hospital in where I was born has closed.|The hospital which I was born has closed.|in which.
            M|Choose the correct sentence.|That's the problem I was worried about.|That's the problem about I was worried.|That's the problem I was worried about it.|Preposition at the end.
            A|The company for which I work is expanding.
            A|The friend I was talking to lives in London.
            A|The people with whom we travelled were very kind.
            A|The town in which she grew up is near the coast.
            A|That's the song I was telling you about.
            T|Rewrite formally with a preposition + which / whom.|The man I gave the money to has disappeared.|The man to whom I gave the money has disappeared.|preposition + whom.
            T|Rewrite formally.|The house we lived in was very old.|The house in which we lived was very old.|in which.
            T|Rewrite informally (preposition at the end).|The colleague with whom I share a desk is from Kerala.|The colleague I share a desk with is from Kerala.;The colleague who I share a desk with is from Kerala.|Informal.
            T|Join with a preposition + which.|This is the drawer. I keep my passport in it.|This is the drawer in which I keep my passport.|in which.
            T|Join with a preposition + whom.|That's the professor. I wrote my thesis with her.|That's the professor with whom I wrote my thesis.|with whom.
            T|Join informally.|That's the film. I was telling you about it.|That's the film I was telling you about.|Preposition at the end.
            C|Write a formal sentence: you are writing to complain — this is the reason.|The reason for which I am writing is to complain.;The reason I am writing is to make a complaint.|reason for which.
            C|Point to the woman you work with (informal).|That's the woman I work with.|Preposition at the end.
            C|Write a formal sentence about the school you studied at.|The school at which I studied was founded in 1920.;The school in which I studied was founded in 1920.|at / in which.
            O|Put the formal letter in order.|Dear Sir or Madam, I am writing regarding the course in which I enrolled last month.;The teacher with whom I was placed has left.;The class to which I have been moved is too advanced for me.;I would be grateful if you could find me a more suitable group.|Purpose, problem, problem, request.
            W|Write two sentences, one formal (preposition + which / whom) and one informal (preposition at the end).|The company for which my father works makes solar panels. The flat I live in is very small.|15
            W|Write a formal sentence about a person using 'with whom'.|The manager with whom I worked last year has moved to Singapore.|10
            W|Write an informal sentence ending with a preposition.|This is the café we always go to after college.|8
            """),
        B2Topic("gr-b2-relative-which-quantifiers", 46, sentenceRelative, "He passed, which surprised everyone. Two brothers, both of whom live abroad.", """
            F|He passed all his exams, ___ surprised everyone.|which|Sentence relative = which.
            F|I have two brothers, both of ___ live abroad.|whom|Quantifier + of whom (people).
            F|She has many books, most of ___ are in Hindi.|which|Quantifier + of which (things).
            F|The train was cancelled, which ___ we had to take a taxi.|meant|which meant = so.
            F|I met fifty students, many of ___ spoke three languages.|whom|many of whom.
            F|He bought three phones, none of ___ worked properly.|which|none of which.
            F|She didn't call me, ___ was a bit strange.|which|Comment on the whole idea.
            F|The company employs 500 people, half of ___ are women.|whom|half of whom.
            F|We visited several temples, the oldest of ___ was built in 900 AD.|which|the oldest of which.
            F|It rained all day, ___ spoiled our picnic.|which|Sentence relative.
            F|I have two cousins, neither of ___ can drive.|whom|neither of whom.
            F|They offered me two jobs, ___ of which I accepted.|neither;one;both|Quantifier + of which.
            X|He forgot my birthday, what made me sad.|He forgot my birthday, which made me sad.|which, not what.
            X|I have two sisters, both of them are doctors.|I have two sisters, both of whom are doctors.;I have two sisters. Both of them are doctors.|One sentence → of whom.
            X|She has many friends, most of who live nearby.|She has many friends, most of whom live nearby.|whom.
            X|He arrived late that annoyed the teacher.|He arrived late, which annoyed the teacher.|Comma + which.
            X|I bought ten mangoes, some of them were rotten.|I bought ten mangoes, some of which were rotten.;I bought ten mangoes. Some of them were rotten.|some of which.
            X|The team won the cup, it made the fans very happy.|The team won the cup, which made the fans very happy.|which.
            X|We interviewed six candidates, none of who was suitable.|We interviewed six candidates, none of whom was suitable.;We interviewed six candidates, none of whom were suitable.|whom.
            X|She lost her keys, which it meant she couldn't get in.|She lost her keys, which meant she couldn't get in.|Don't repeat 'it'.
            M|In 'He won the lottery, which changed his life', what does 'which' refer to?|the fact that he won the lottery|the lottery ticket|his life|Sentence relative.
            M|Choose the correct sentence.|I have three sons, all of whom are engineers.|I have three sons, all of who are engineers.|I have three sons, all of them are engineers.|all of whom.
            M|Choose the correct sentence.|The shop sells old coins, some of which are very rare.|The shop sells old coins, some of them which are very rare.|The shop sells old coins, some of that are very rare.|some of which.
            M|Choose the correct sentence.|She smiled at me, which made me nervous.|She smiled at me, that made me nervous.|She smiled at me, what made me nervous.|which.
            M|Choose the correct sentence.|We tried four restaurants, none of which were open.|We tried four restaurants, none of whom were open.|We tried four restaurants, none of them which were open.|Things → which.
            M|Which sentence is NOT correct?|I met two Germans, neither of who spoke English.|I met two Germans, neither of whom spoke English.|I met two Germans. Neither of them spoke English.|whom.
            A|The bus was late, which meant I missed my interview.
            A|I've read his novels, most of which are about village life.
            A|She has three daughters, all of whom are doctors.
            A|He apologised, which was a pleasant surprise.
            A|We saw many animals, some of which were very rare.
            T|Join with 'which'.|The lift was broken. This meant we had to use the stairs.|The lift was broken, which meant we had to use the stairs.|Sentence relative.
            T|Join with 'of whom'.|I have four close friends. All of them live in Pune.|I have four close friends, all of whom live in Pune.|all of whom.
            T|Join with 'of which'.|He has written ten books. Three of them are bestsellers.|He has written ten books, three of which are bestsellers.|three of which.
            T|Join with 'which'.|She got the job. This made her parents very proud.|She got the job, which made her parents very proud.|Sentence relative.
            T|Join with 'of whom'.|We interviewed twenty people. Most of them were unhappy with the service.|We interviewed twenty people, most of whom were unhappy with the service.|most of whom.
            T|Join with 'of which'.|They visited five cities. The most beautiful of them was Udaipur.|They visited five cities, the most beautiful of which was Udaipur.|the most beautiful of which.
            C|You got a pay rise. You're very happy about it. Combine with 'which'.|I got a pay rise, which made me very happy.;I got a pay rise, which I'm very happy about.|Sentence relative.
            C|You have two uncles. Neither of them is married. Combine.|I have two uncles, neither of whom is married.;I have two uncles, neither of whom are married.|neither of whom.
            C|The library has thousands of books. Many of them are very old. Combine.|The library has thousands of books, many of which are very old.|many of which.
            O|Put the paragraph in order.|Our school has 1,200 students, most of whom come from nearby villages.;It has three libraries, the largest of which was built last year.;Last month it won a national award, which made everyone proud.;The headmaster thanked the teachers, all of whom had worked very hard.|Facts, facilities, event, thanks.
            W|Write two sentences: one with a sentence relative (which) and one with 'of whom' or 'of which'.|My flight was delayed, which meant I missed my connection. I have three cousins, all of whom live in Canada.|17
            W|Write a sentence about a group of people using 'most of whom'.|There were two hundred people at the wedding, most of whom I had never met.|12
            W|Write a sentence commenting on an event with ', which'.|The concert started two hours late, which made the audience angry.|9
            """),
        B2Topic("gr-b2-whatever-whoever-however", 47, whatever, "Sit wherever you want. However hard I try, I can't sleep.", """
            F|You can eat ___ you like. There's plenty.|whatever|whatever = anything.
            F|___ wins the match, we'll celebrate.|Whoever|Whoever = any person who.
            F|Sit ___ you want. All the seats are free.|wherever|wherever = any place.
            F|___ hard I try, I can't remember her name.|However|however + adjective/adverb.
            F|No matter ___ happens, I'll support you.|what|no matter what.
            F|___ I visit Kerala, I eat appam.|Whenever|whenever = every time.
            F|Take ___ seat you prefer.|whichever|whichever = any one (from a set).
            F|No matter ___ much it costs, I'm going to buy it.|how|no matter how.
            F|___ you decide, call me first.|Whatever|Whatever + present for future.
            F|However ___ (tired) you are, you should finish the work.|tired|however + adjective.
            F|No matter ___ you go, you'll find good food in India.|where|no matter where.
            F|___ told you that was lying.|Whoever|Whoever = the person who.
            X|Whatever will happen, don't panic.|Whatever happens, don't panic.|Present for future.
            X|However I try hard, I can't understand it.|However hard I try, I can't understand it.|however + adverb.
            X|No matter what you say it, I won't change my mind.|No matter what you say, I won't change my mind.|No 'it'.
            X|Who ever comes first gets a prize.|Whoever comes first gets a prize.|whoever (one word).
            X|You can go wherever do you want.|You can go wherever you want.|Statement order.
            X|No matter how much you will pay, it's not worth it.|No matter how much you pay, it's not worth it.|Present.
            X|However the weather is bad, we'll go.|However bad the weather is, we'll go.;No matter how bad the weather is, we'll go.|however + adjective.
            X|Whenever I will see him, I smile.|Whenever I see him, I smile.|Present.
            M|'However much I eat, I never put on weight.' This means:|It doesn't matter how much I eat.|I eat a lot because I want to.|I never eat much.|however much = no matter how much.
            M|Choose the correct sentence.|Whatever you do, don't tell Mum.|Whatever you will do, don't tell Mum.|What ever do you, don't tell Mum.|Whatever + present.
            M|Choose the correct sentence.|Call me whenever you need help.|Call me whenever you will need help.|Call me when ever do you need help.|whenever + present.
            M|Which word fits? '___ of the two routes you take, it will take an hour.'|Whichever|Whoever|However|whichever = either one.
            M|Choose the correct sentence.|No matter how hard it is, I'll finish.|No matter it is hard, I'll finish.|No matter how it is hard, I'll finish.|no matter how + adjective.
            M|'Whoever left the door open, please close it!' This means:|the person who left it open, whoever they are|everyone|nobody|whoever = any person who.
            A|You can sit wherever you like.
            A|However hard it is, don't give up.
            A|No matter what people say, follow your dreams.
            A|Whoever finishes first can go home early.
            A|Whenever I hear this song, I think of my school days.
            T|Rewrite with 'whatever'.|It doesn't matter what you decide; I'll support you.|Whatever you decide, I'll support you.|whatever.
            T|Rewrite with 'However'.|It doesn't matter how fast he runs; he can't catch the bus.|However fast he runs, he can't catch the bus.|however + adverb.
            T|Rewrite with 'No matter'.|It doesn't matter where you live; you need a good job.|No matter where you live, you need a good job.|no matter where.
            T|Rewrite with 'Whoever'.|The person who broke the window must pay for it.|Whoever broke the window must pay for it.|whoever.
            T|Rewrite with 'whenever'.|Every time I visit my grandmother, she cooks for me.|Whenever I visit my grandmother, she cooks for me.|whenever.
            T|Rewrite with 'wherever'.|It doesn't matter where you go; I'll follow you.|Wherever you go, I'll follow you.|wherever.
            C|Tell your guest they can choose any room they like.|You can have whichever room you like.;You can choose whichever room you like.;Take whichever room you want.|whichever.
            C|Reassure your friend: you'll support her decision, whatever it is.|Whatever you decide, I'll support you.;No matter what you decide, I'll support you.|whatever / no matter what.
            C|Say you can never finish this book, even when you try very hard.|However hard I try, I can't finish this book.;No matter how hard I try, I can't finish this book.|however / no matter how.
            O|Put the speech in order.|Graduates, wherever life takes you, remember this school.;Whatever job you do, do it with honesty.;However difficult things get, never stop learning.;And whenever you need help, our doors are open.|Opening, advice, advice, offer.
            W|Write two sentences using 'whatever' and 'however + adjective'.|Whatever happens tomorrow, I'll be proud of you. However busy I am, I always call my parents on Sundays.|16
            W|Write a sentence with 'No matter what / how / where'.|No matter where I travel, I always miss my mother's cooking.|9
            W|Write a sentence with 'whenever' about a habit.|Whenever it rains, I make a cup of masala chai.|8
            """),
        B2Topic("gr-b2-cleft-it", 48, cleftIt, "It was my grandmother who taught me to cook.", """
            F|It was my grandmother ___ taught me to cook.|who;that|It was + person + who/that.
            F|It's the noise ___ I can't stand.|that;which|It's + thing + that.
            F|It was in Goa ___ they first met.|that|It was + place + that.
            F|It wasn't until midnight ___ we got home.|that|It wasn't until... that.
            F|___ was Ravi who called, not Rahul.|It|Cleft with It.
            F|It's not the money that worries me — ___ the time.|it's;it is|Correction.
            F|It was in 2015 ___ I moved to Bengaluru.|that|time + that.
            F|Was it you ___ left the lights on?|who;that|Question cleft.
            F|It ___ my brother who broke the TV, not me!|was|Past cleft.
            F|It's his attitude ___ annoys me, not his work.|that;which|thing + that.
            F|It was only when I got home ___ I realised my phone was missing.|that|It was only when... that.
            F|It is the teachers ___ deserve the credit.|who;that|People + who/that.
            X|It was Ravi which called you.|It was Ravi who called you.;It was Ravi that called you.|People → who/that.
            X|It was in 2010 when I moved here.|It was in 2010 that I moved here.|Use that.
            X|Was it the price what you didn't like?|Was it the price that you didn't like?|that.
            X|It was my sister that she told me.|It was my sister that told me.;It was my sister who told me.|Don't repeat the subject.
            X|It is the students who is responsible.|It is the students who are responsible.|students → are.
            X|It was not until 10 p.m. when the meeting ended.|It was not until 10 p.m. that the meeting ended.|not until... that.
            X|It's the food who I miss most.|It's the food that I miss most.;It's the food which I miss most.|Things → that.
            X|It were the children who made the mess.|It was the children who made the mess.|It was (always singular).
            M|'It was Anu who won the prize.' What is emphasised?|Anu (not someone else)|the prize|the time|Cleft focus.
            M|Choose the correct sentence.|It was at the airport that I lost my bag.|It was at the airport where I lost my bag that.|It was at the airport which I lost my bag.|place + that.
            M|Choose the correct sentence.|It's the traffic that makes me late.|It's the traffic who makes me late.|It's the traffic what makes me late.|that.
            M|Choose the correct sentence.|It wasn't until I was thirty that I learned to drive.|It wasn't until I was thirty when I learned to drive.|It wasn't until I was thirty, I learned to drive.|not until... that.
            M|Which sentence corrects a misunderstanding?|It wasn't Priya who called — it was her sister.|Priya called yesterday.|Did Priya call?|Cleft for correction.
            M|Choose the correct question.|Was it you who sent me flowers?|Was it you what sent me flowers?|Were it you who sent me flowers?|Was it... who.
            A|It was my father who taught me to swim.
            A|It's the weather that I miss most about home.
            A|It was in Mumbai that I saw the sea for the first time.
            A|It wasn't until the next day that we heard the news.
            A|Was it you who called me last night?
            T|Emphasise 'my mother' with It.|My mother made this cake.|It was my mother who made this cake.;It was my mother that made this cake.|Cleft.
            T|Emphasise 'in Jaipur' with It.|I bought this carpet in Jaipur.|It was in Jaipur that I bought this carpet.|place + that.
            T|Emphasise 'the cost' with It.|The cost worries me, not the distance.|It's the cost that worries me, not the distance.;It is the cost that worries me, not the distance.|thing + that.
            T|Rewrite with 'It wasn't until'.|We only realised the mistake the next morning.|It wasn't until the next morning that we realised the mistake.|not until... that.
            T|Emphasise 'last Friday' with It.|They announced the results last Friday.|It was last Friday that they announced the results.|time + that.
            T|Make a cleft question.|Did you break the window?|Was it you who broke the window?;Was it you that broke the window?|Question cleft.
            C|Someone thinks your brother crashed the car, but it was your cousin. Correct them.|It wasn't my brother who crashed the car — it was my cousin.;It was my cousin who crashed the car, not my brother.|Cleft for correction.
            C|Emphasise that it's the people you love most about your job.|It's the people that I love most about my job.;It's the people I love most about my job.|Cleft.
            C|You only understood the problem when the teacher explained it again.|It was only when the teacher explained it again that I understood the problem.;It wasn't until the teacher explained it again that I understood the problem.|It was only when... that.
            O|Put the speech in order.|Many people helped me win this award.;But it was my coach who believed in me from the start.;It was she who pushed me when I wanted to give up.;So it's to her that I dedicate this medal.|Context, focus, detail, dedication.
            W|Write two cleft sentences with It about people who influenced you.|It was my grandfather who taught me to love books. It was my teacher who encouraged me to study science.|17
            W|Write a sentence correcting a misunderstanding with 'It wasn't ... it was ...'.|It wasn't the food that made me ill; it was the water.|10
            W|Write a sentence with 'It wasn't until ... that ...'.|It wasn't until I moved abroad that I appreciated my mother's cooking.|10
            """),
        B2Topic("gr-b2-cleft-what-all", 49, cleftWhat, "What I need is a long holiday. All you have to do is press this button.", """
            F|What I need ___ a long holiday.|is|What + clause + is.
            F|___ surprised me was her reaction.|What|What-cleft.
            F|All I want ___ some peace and quiet.|is|All = the only thing.
            F|What I did was ___ call the police.|to|What I did was (to) + verb.
            F|The thing ___ I love about Mumbai is the energy.|that;which|The thing (that).
            F|The reason ___ I left was the salary.|why;that|The reason (why).
            F|___ you have to do is fill in this form.|All;What|All / What you have to do is.
            F|What annoys me ___ people talking in the cinema.|is|What... is.
            F|What happened ___ that the bus broke down.|was|What happened was that...
            F|The person ___ helped me most was my aunt.|who;that|The person who.
            F|What we need to do ___ save more money.|is|What we need to do is.
            F|The place ___ I feel most relaxed is the beach.|where;that|The place where.
            X|What I need it is more time.|What I need is more time.|Don't repeat 'it'.
            X|The thing what I like is the food.|The thing that I like is the food.;The thing I like is the food.|The thing (that).
            X|All I want are a quiet weekend.|All I want is a quiet weekend.|is + singular.
            X|What I did it was to apologise.|What I did was to apologise.;What I did was apologise.;What I did was to apologize.|No 'it'.
            X|The reason because I'm late is the traffic.|The reason I'm late is the traffic.;The reason why I'm late is the traffic.|The reason (why).
            X|What she said me was shocking.|What she told me was shocking.;What she said to me was shocking.|tell me / say to me.
            X|What makes me happy are my children.|What makes me happy is my children.;My children are what make me happy.|What... is (normally singular).
            X|The place which I grew up is very small.|The place where I grew up is very small.;The place I grew up in is very small.|The place where.
            M|'What I really want is a new job.' What is emphasised?|a new job|I|really|Focus at the end.
            M|Choose the correct sentence.|All you need is a passport.|All you need are a passport.|All what you need is a passport.|All you need is.
            M|Choose the correct sentence.|What I did was call my sister.|What I did it was call my sister.|What did I was call my sister.|What I did was + verb.
            M|Choose the correct sentence.|The thing that worries me is the cost.|The thing what worries me is the cost.|The thing worries me is the cost.|The thing that.
            M|Choose the correct sentence.|What happened was that I lost my wallet.|What happened was I lost my wallet that.|That happened was what I lost my wallet.|What happened was that.
            M|Which sentence emphasises 'the people'?|What I love about my town is the people.|I love the people in my town.|My town has people.|What-cleft.
            A|What I need right now is a cup of tea.
            A|All you have to do is press the green button.
            A|The thing I miss most is my mother's cooking.
            A|What surprised me was how friendly everyone was.
            A|The reason I'm calling is to ask for your help.
            T|Rewrite with 'What'.|I need some advice.|What I need is some advice.|What-cleft.
            T|Rewrite with 'All'.|I only want to sleep.|All I want is to sleep.;All I want to do is sleep.|All = the only thing.
            T|Rewrite with 'What ... did was'.|She called a taxi.|What she did was call a taxi.;What she did was to call a taxi.|What + did + was.
            T|Rewrite with 'The thing'.|I love the beaches in Goa.|The thing I love about Goa is the beaches.;The thing I love in Goa is the beaches.;The thing that I love about Goa is the beaches.|The thing (that).
            T|Rewrite with 'The reason'.|I moved to Pune because of the job.|The reason I moved to Pune was the job.;The reason why I moved to Pune was the job.|The reason.
            T|Rewrite with 'What'.|His rudeness annoyed me.|What annoyed me was his rudeness.|What-cleft.
            C|In a presentation, emphasise that the company needs new ideas.|What we need is new ideas.;What this company needs is new ideas.;What we need are new ideas.|What-cleft.
            C|Tell a friend you only want a quiet birthday.|All I want is a quiet birthday.;All I want for my birthday is some peace and quiet.|All.
            C|Explain what you did when you lost your passport: you went to the embassy.|What I did was go to the embassy.;What I did was to go to the embassy.|What I did was.
            O|Put the presentation in order.|Thank you all for coming.;What I want to talk about today is customer service.;What our customers want is a quick reply.;All we have to do is answer every email within a day.|Opening, topic, need, solution.
            W|Write two sentences with 'What' and 'All' about your needs or wishes.|What I need most is more sleep. All I want this weekend is to stay at home.|14
            W|Write a sentence beginning 'The thing I love about ... is ...'.|The thing I love about Kolkata is the street food.|8
            W|Write a sentence beginning 'What surprised me was ...'.|What surprised me was how quickly she learned Hindi.|7
            """),
        B2Topic("gr-b2-noun-clauses", 50, nounClauses, "What she said surprised everyone. It depends on whether the shop is open.", """
            F|___ she said surprised everyone.|What|What-clause as subject.
            F|___ we go or not depends on the weather.|Whether|Whether... or not as subject.
            F|The fact ___ she apologised made me feel better.|that|the fact that.
            F|It depends on ___ the shop is open.|whether|After a preposition → whether.
            F|I don't understand why he ___ (leave).|left|Statement order.
            F|___ he got the job is a mystery to me.|How|How-clause as subject.
            F|I'm worried about how much it ___ (cost).|will cost;costs|Statement order.
            F|Despite the fact ___ it was raining, we went out.|that|the fact that.
            F|Nobody knows ___ the money went.|where|Noun clause as object.
            F|___ you need is a good night's sleep.|What|What-clause.
            F|I'm not sure ___ to accept the offer or not.|whether|whether + to-infinitive.
            F|The question is ___ we can afford it.|whether;if|The question is whether.
            X|It depends on if it rains.|It depends on whether it rains.|whether after prepositions.
            X|I don't know why did she leave.|I don't know why she left.|Statement order.
            X|That he was late it annoyed me.|The fact that he was late annoyed me.;That he was late annoyed me.|Don't repeat 'it'.
            X|What did she say it was rude.|What she said was rude.|Statement order.
            X|I can't remember where did I park.|I can't remember where I parked.|Statement order.
            X|The fact he lied that shocked us.|The fact that he lied shocked us.|Word order.
            X|Whether will he come is not clear.|Whether he will come is not clear.|Statement order.
            X|I'm interested in if they offer discounts.|I'm interested in whether they offer discounts.|whether after a preposition.
            M|Choose the correct sentence.|Whether he agrees doesn't matter.|If he agrees doesn't matter.|Whether does he agree doesn't matter.|Whether as subject.
            M|Choose the correct sentence.|I don't know what time the film starts.|I don't know what time does the film start.|I don't know what time starts the film.|Statement order.
            M|Choose the correct sentence.|The fact that she's late again is annoying.|The fact she's late again it is annoying.|That fact that she's late again annoying.|the fact that.
            M|Choose the correct sentence.|We talked about whether we should move.|We talked about if we should move.|We talked about should we move.|whether after a preposition.
            M|Choose the correct sentence.|What he told me isn't true.|What did he tell me isn't true.|What he told me it isn't true.|What-clause.
            M|Which sentence is correct?|How she did it remains a secret.|How did she do it remains a secret.|How she did it, it remains a secret.|Statement order.
            A|What she told me was very surprising.
            A|Whether we win or lose doesn't matter.
            A|The fact that he helped us was very kind.
            A|I'm not sure how the machine works.
            A|It depends on whether we get the money.
            T|Rewrite with 'What'.|The thing she said upset me.|What she said upset me.|What-clause.
            T|Rewrite with 'Whether'.|Will he come? It isn't important.|Whether he comes or not isn't important.;Whether he comes isn't important.;Whether he will come isn't important.|Whether-clause.
            T|Rewrite with 'The fact that'.|He didn't apologise. This made me angry.|The fact that he didn't apologise made me angry.|the fact that.
            T|Rewrite with 'depends on whether'.|We'll go to the beach if it's sunny. If not, we won't.|It depends on whether it's sunny.;Going to the beach depends on whether it's sunny.|depends on whether.
            T|Make an indirect question.|Where did they go?|I don't know where they went.;Do you know where they went?|Statement order.
            T|Rewrite with 'Despite the fact that'.|Although he's rich, he lives simply.|Despite the fact that he's rich, he lives simply.;Despite the fact that he is rich, he lives simply.|despite the fact that.
            C|You don't know if you will accept the job. Say you're not sure.|I'm not sure whether to accept the job.;I'm not sure whether I will accept the job.;I'm not sure whether I should accept the job.|whether.
            C|Everyone was surprised by the way he spoke to the manager.|How he spoke to the manager surprised everyone.;The way he spoke to the manager surprised everyone.|Noun clause as subject.
            C|Your plans for Saturday depend on the weather. Say this.|It depends on whether it rains.;Our plans depend on whether the weather is good.;It depends on what the weather is like.|depends on whether.
            O|Put the paragraph in order.|Whether we should allow phones in schools is a difficult question.;What many teachers say is that phones are distracting.;However, the fact that phones can help with research is important.;What schools need is a clear policy.|Topic, view, contrast, conclusion.
            W|Write two sentences with noun clauses: one starting with 'What' and one with 'Whether'.|What I enjoyed most was the music. Whether we can afford the trip depends on our bonus.|14
            W|Write a sentence with 'The fact that'.|The fact that she remembered my birthday made me very happy.|9
            W|Write a sentence with 'It depends on whether'.|It depends on whether my boss gives me the day off.|9
            """),
        B2Topic("gr-b2-concession-advanced", 51, concession, "Much as I love my job, I need a break. Tired as she was, she kept walking.", """
            F|Despite the fact ___ the hotel was expensive, we stayed there.|that|despite the fact that.
            F|___ as I love my job, I need a break.|Much|Much as = although I really.
            F|However ___ (difficult) it is, we must try.|difficult|however + adjective.
            F|Tired ___ she was, she kept walking.|as;though|adjective + as / though.
            F|It was raining. We had a great time, ___.|though|though at the end.
            F|In spite ___ the fact that he was ill, he went to work.|of|in spite of the fact that.
            F|Strange as it may ___, I've never been to Delhi.|seem;sound|Strange as it may seem.
            F|However ___ I explain it, she doesn't understand.|many times;often;carefully|however + adverb phrase.
            F|___ though she was nervous, she gave a great speech.|Even|Even though.
            F|Hard ___ I tried, I couldn't open the jar.|as;though|adjective/adverb + as.
            F|Much as I'd like to help, I ___ (not / have) time.|don't have;do not have;haven't got|Much as + clause.
            F|___ the fact that it was late, the shops were still open.|Despite;In spite of|despite the fact that.
            X|Despite he was tired, he finished the race.|Despite the fact that he was tired, he finished the race.;Despite being tired, he finished the race.|despite + the fact that / -ing.
            X|Much as I like him, but I can't help him.|Much as I like him, I can't help him.|No 'but'.
            X|Tired as was she, she kept going.|Tired as she was, she kept going.|Word order.
            X|However it is difficult, we must try.|However difficult it is, we must try.|however + adjective.
            X|In spite the fact that it rained, we played.|In spite of the fact that it rained, we played.|in spite OF.
            X|Even though she was tired, but she worked late.|Even though she was tired, she worked late.|No 'but'.
            X|Although the fact that he was rich, he wasn't happy.|Despite the fact that he was rich, he wasn't happy.;Although he was rich, he wasn't happy.|although + clause / despite the fact that.
            X|However hard did I study, I failed.|However hard I studied, I failed.|Statement order.
            M|Choose the correct sentence.|Much as I enjoy parties, I need to rest tonight.|Much as I enjoy parties, but I need to rest tonight.|Much I enjoy parties, I need to rest tonight.|Much as.
            M|'Cold as it was, we went swimming.' This means:|Although it was cold, we went swimming.|Because it was cold, we went swimming.|It was as cold as swimming.|adjective + as = although.
            M|Choose the correct sentence.|Despite the fact that she had a cold, she sang beautifully.|Despite she had a cold, she sang beautifully.|Despite of she had a cold, she sang beautifully.|despite the fact that.
            M|Choose the correct sentence.|However expensive it is, I want it.|However it is expensive, I want it.|How expensive however it is, I want it.|however + adjective.
            M|Which sentence is informal?|The food was cold. It was tasty, though.|Despite the fact that the food was cold, it was tasty.|Cold as the food was, it was tasty.|though at the end = informal.
            M|Choose the correct sentence.|Strange as it sounds, I don't like chocolate.|Strange as it sounds, but I don't like chocolate.|As strange it sounds, I don't like chocolate.|Strange as it sounds.
            A|Much as I love Mumbai, I couldn't live there.
            A|Despite the fact that it was late, she called me.
            A|However tired you are, brush your teeth.
            A|Brave as he was, he was afraid of the dark.
            A|The film was long. I enjoyed it, though.
            T|Rewrite with 'Despite the fact that'.|Although it was very cold, the children played outside.|Despite the fact that it was very cold, the children played outside.|despite the fact that.
            T|Rewrite with 'Much as'.|Although I really like your idea, I don't think it will work.|Much as I like your idea, I don't think it will work.|Much as.
            T|Rewrite with 'adjective + as'.|Although she was exhausted, she finished the marathon.|Exhausted as she was, she finished the marathon.|adjective + as.
            T|Rewrite with 'However'.|It doesn't matter how difficult the exam is; I'll pass.|However difficult the exam is, I'll pass.|however + adjective.
            T|Rewrite with 'though' at the end.|Although the hotel was old, it was comfortable.|The hotel was old. It was comfortable, though.;The hotel was old; it was comfortable, though.|though (informal).
            T|Rewrite with 'In spite of the fact that'.|Although the team played well, they lost.|In spite of the fact that the team played well, they lost.|in spite of the fact that.
            C|You love your city, but you want to move abroad. Use 'Much as'.|Much as I love my city, I want to move abroad.|Much as.
            C|It sounds strange, but you've never seen snow. Use 'Strange as it may seem'.|Strange as it may seem, I've never seen snow.;Strange as it sounds, I've never seen snow.|adjective + as.
            C|The shop was busy, but the service was quick. Use 'Despite the fact that'.|Despite the fact that the shop was busy, the service was quick.|despite the fact that.
            O|Put the essay paragraph in order.|Social media has clear advantages.;Much as I enjoy it, however, I think it has serious risks.;Despite the fact that it connects people, it can also make them feel lonely.;However useful it is, we should limit our time online.|Point, concession, contrast, conclusion.
            W|Write two sentences with 'Much as' and 'Despite the fact that'.|Much as I love sweets, I'm trying to eat less sugar. Despite the fact that it was raining, the festival was full.|18
            W|Write a sentence with 'adjective + as + subject + verb'.|Small as it is, our flat is very comfortable.|7
            W|Write a sentence beginning 'However + adjective'.|However busy you are, you should make time for your family.|9
            """),
        B2Topic("gr-b2-purpose-advanced", 52, purposeAdv, "I wrote it down so as not to forget. In case of fire, use the stairs.", """
            F|We left early so ___ not to miss the train.|as|so as not to.
            F|He spoke quietly in order ___ to wake the baby.|not|in order not to.
            F|She didn't speak for fear ___ making a mistake.|of|for fear of + -ing.
            F|In case ___ emergency, call 112.|of|in case of + noun.
            F|We sent the documents early in order ___ they could be checked.|that|in order that + modal.
            F|I wrote the date down so as not ___ forget it.|to|so as not to.
            F|They whispered so as not to ___ (disturb) anyone.|disturb|base verb.
            F|He didn't complain for fear of ___ (lose) his job.|losing|for fear of + -ing.
            F|She arrived early so ___ to get a good seat.|as|so as to.
            F|We moved closer to the city in order that the children ___ go to a better school.|could;would;might;can|in order that + modal.
            F|___ case of fire, do not use the lift.|In|In case of.
            F|I'm leaving now so as ___ get stuck in traffic.|not to|so as not to.
            X|I left early for not to miss the bus.|I left early so as not to miss the bus.;I left early in order not to miss the bus.;I left early so that I wouldn't miss the bus.|so as not to.
            X|She studied hard so as to not fail.|She studied hard so as not to fail.|so as not to.
            X|He didn't call for fear to wake her.|He didn't call for fear of waking her.|for fear of + -ing.
            X|In case of you need help, call me.|In case you need help, call me.;If you need help, call me.|in case + clause; in case of + noun.
            X|We spoke quietly in order to not wake him.|We spoke quietly in order not to wake him.|in order not to.
            X|They saved money in order that buy a house.|They saved money in order to buy a house.;They saved money in order that they could buy a house.|in order to / in order that + clause.
            X|She took notes so as remember.|She took notes so as to remember.|so as to.
            X|He hid the money for fear that someone steal it.|He hid the money for fear that someone would steal it.;He hid the money for fear that someone might steal it.;He hid the money for fear of someone stealing it.|for fear that + would / might.
            M|Choose the correct sentence.|I set two alarms so as not to oversleep.|I set two alarms so as to not oversleep.|I set two alarms for not oversleep.|so as not to.
            M|Which phrase is typical on a safety notice?|In case of fire|For fear of fire|So as not fire|In case of + noun.
            M|Choose the correct sentence.|She didn't tell anyone for fear of being laughed at.|She didn't tell anyone for fear to be laughed at.|She didn't tell anyone for fear she laughed at.|for fear of + -ing.
            M|Choose the formal sentence.|We have extended the deadline in order that everyone can take part.|We gave more time so everyone can do it, yeah.|More time for everyone!|in order that.
            M|Choose the correct sentence.|He drove slowly in order not to scare the animals.|He drove slowly in order to not scaring the animals.|He drove slowly for not to scare the animals.|in order not to.
            M|'She kept quiet for fear of upsetting him.' Why did she keep quiet?|She didn't want to upset him.|She wanted to upset him.|She was afraid of him.|for fear of = to avoid.
            A|I wrote her number down so as not to forget it.
            A|In case of emergency, break the glass.
            A|He said nothing for fear of making things worse.
            A|We left at dawn so as to avoid the heat.
            A|The rules were changed in order that more people could apply.
            T|Rewrite with 'so as not to'.|I took a taxi because I didn't want to be late.|I took a taxi so as not to be late.|so as not to.
            T|Rewrite with 'in order not to'.|She walked quietly because she didn't want to wake her parents.|She walked quietly in order not to wake her parents.|in order not to.
            T|Rewrite with 'for fear of'.|He didn't ask questions because he was afraid of looking stupid.|He didn't ask questions for fear of looking stupid.|for fear of + -ing.
            T|Rewrite with 'In case of'.|If there is a fire, leave by the nearest exit.|In case of fire, leave by the nearest exit.|In case of + noun.
            T|Rewrite with 'in order that'.|We spoke slowly so that the visitors could understand.|We spoke slowly in order that the visitors could understand.|in order that.
            T|Rewrite with 'so as to'.|They arrived early because they wanted to get good seats.|They arrived early so as to get good seats.|so as to.
            C|You set an alarm because you didn't want to miss your flight.|I set an alarm so as not to miss my flight.;I set an alarm in order not to miss my flight.|so as not to.
            C|Write a sign for a lift: if there is a fire, don't use it.|In case of fire, do not use the lift.;In case of fire, do not use this lift.|In case of.
            C|You didn't tell your boss about your mistake because you were afraid of losing your job.|I didn't tell my boss for fear of losing my job.|for fear of.
            O|Put the instructions in order.|In case of fire, stay calm.;Close all doors behind you so as to slow the spread of the fire.;Do not stop to collect your belongings in order not to waste time.;Meet in the car park so that we can check everyone is safe.|Opening, action, action, meeting point.
            W|Write two sentences using 'so as not to' and 'for fear of'.|I always check the stove twice so as not to leave the gas on. She never speaks in meetings for fear of saying something wrong.|20
            W|Write a safety notice using 'In case of'.|In case of an earthquake, take cover under a strong table.|9
            W|Write a formal sentence using 'in order that'.|The office will open early in order that staff can avoid the traffic.|11
            """),
    )
}
