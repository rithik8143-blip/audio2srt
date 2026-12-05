package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 grammar, phase 2a: present perfect basics, comparing things, adverbs of manner. */
internal object A2GrammarPerfectCompare {

    private val ppForm = rule("pp-form", "Present perfect: form and past participles", A2, TENSES,
        "The present perfect connects the past with now: I have finished (so now it's done).",
        "have/has + past participle: I have worked, she has gone. Regular participles = -ed (worked, lived). Irregular ones must be learned: be → been, go → gone, see → seen, do → done, eat → eaten, write → written, take → taken, buy → bought, make → made, have → had. Short forms: I've, she's, they've.",
        listOf("I have finished my work.", "She has lost her keys.", "We've seen this film.", "They've bought a new car."),
        listOf("She have finished." to "She → has finished.", "I have saw it." to "Use the participle: I have seen it.", "He has went home." to "go → gone: He has gone home."),
        "Talking about results you can see now and news: 'I've lost my phone!'",
        "have/has + 3rd form (seen, done, gone, eaten).")

    private val ppExperience = rule("pp-experience", "Present perfect: ever and never (experiences)", A2, TENSES,
        "Use the present perfect to talk about experiences in your life, without saying when.",
        "Have you ever been to Goa? I've never eaten sushi. She has visited Delhi three times. 'Ever' is used in questions; 'never' means 'not at any time'. If you say WHEN, use the past simple: I went there last year.",
        listOf("Have you ever been to Mumbai?", "I've never flown in a plane.", "She has met the Prime Minister.", "We have visited Ooty twice."),
        listOf("Did you ever go to Goa?" to "Life experience → Have you ever been to Goa?", "I have never went there." to "never + participle: I have never been there.", "I have been to Delhi last year." to "With 'last year' → I went to Delhi last year."),
        "Getting to know people: 'Have you ever...?' and talking about your life.",
        "Experience, no time → present perfect. Exact time → past simple.")

    private val ppJustYet = rule("pp-just-yet", "Present perfect: just, already, yet", A2, TENSES,
        "just = a very short time ago. already = sooner than expected. yet = until now (in questions and negatives).",
        "I've just eaten. She has already left. Have you finished yet? I haven't done it yet. 'Just' and 'already' go between have and the participle; 'yet' goes at the end.",
        listOf("I've just called him.", "The film has already started.", "Have you had lunch yet?", "I haven't replied yet."),
        listOf("I have finished yet." to "Positive → already: I have already finished.", "Have you yet finished?" to "yet at the end: Have you finished yet?", "I just have eaten." to "between have and participle: I have just eaten."),
        "Checking progress on tasks at work and at home.",
        "just/already in the middle; yet at the end.")

    private val ppVsPast = rule("pp-vs-past", "Present perfect or past simple?", A2, TENSES,
        "Past simple = a finished time (yesterday, in 2020). Present perfect = no time, or a time that isn't finished (today, this week, ever).",
        "I've seen that film (no time). I saw it last week (finished time). Have you ever been to Kerala? — Yes, I went there in 2019. Questions with 'When' always use the past simple: When did you arrive?",
        listOf("I've lost my phone. I lost it on the bus yesterday.", "She has visited Jaipur. She went there in March.", "When did you start this job?", "Have you eaten today?"),
        listOf("I have seen him yesterday." to "Finished time → I saw him yesterday.", "When have you arrived?" to "When → When did you arrive?", "I lived here since 2020." to "Since → I have lived here since 2020."),
        "Starting a story with the present perfect, then giving details in the past simple.",
        "A time word like yesterday or last year → past simple.")

    private val beenGone = rule("been-gone", "been or gone?", A2, TENSES,
        "'Gone' means someone went and is still there. 'Been' means someone went and came back.",
        "Ravi has gone to Delhi (he is in Delhi now). Ravi has been to Delhi (he went and came back). For experiences use been: Have you ever been to Kerala?",
        listOf("My father has gone to the market. He'll be back soon.", "I've been to Goa three times.", "Where have you been? I was worried!", "She's gone home."),
        listOf("Have you ever gone to London?" to "Experience → Have you ever been to London?", "He has been to the office. He's there now." to "Still there → He has gone to the office."),
        "Explaining where people are, and talking about places you have visited.",
        "Been = went and came back. Gone = still there.")

    private val compShort = rule("comp-short", "Comparatives: -er and than", A2, WORD_CHOICE,
        "Use the comparative + than to compare two things.",
        "Short adjectives add -er: tall → taller, cheap → cheaper. Spelling: big → bigger, hot → hotter (double), nice → nicer (add -r), easy → easier (y → i). Use 'than' before the second thing: Ravi is taller than me.",
        listOf("My brother is taller than me.", "This bag is cheaper than that one.", "Today is hotter than yesterday.", "The test was easier than I thought."),
        listOf("She is more tall than me." to "Short adjective → taller.", "This is bigger that one." to "Use than: bigger than.", "It's more hot today." to "hot → hotter."),
        "Shopping, comparing places, people and prices.",
        "Short adjective + -er + than.")

    private val compLong = rule("comp-long", "Comparatives: more, better, worse", A2, WORD_CHOICE,
        "Longer adjectives use 'more' + adjective. Some adjectives are irregular.",
        "Adjectives with two or more syllables (not ending in -y): more expensive, more beautiful, more comfortable. Irregular: good → better, bad → worse, far → further/farther. Opposite: less expensive.",
        listOf("This phone is more expensive than mine.", "My new job is better than my old one.", "The traffic is worse today.", "Trains are more comfortable than buses."),
        listOf("This hotel is expensiver." to "Long adjective → more expensive.", "Her English is more good now." to "good → better.", "This film is more better." to "Don't use more with better."),
        "Giving opinions and making choices: which is better, which is more useful.",
        "Long → more + adjective. good → better, bad → worse.")

    private val superl = rule("superlatives-a2", "Superlatives: the -est, the most", A2, WORD_CHOICE,
        "Use superlatives to say a thing is number one in a group.",
        "the + -est for short adjectives: the tallest, the biggest, the easiest. the most + long adjectives: the most expensive. Irregular: the best, the worst. Often with 'in' or 'of': the tallest in the class, the best of all.",
        listOf("Mount Everest is the highest mountain in the world.", "She is the best student in our class.", "This is the most beautiful beach in Goa.", "That was the worst day of my life."),
        listOf("He is the most tall boy." to "Short → the tallest.", "It's the goodest restaurant." to "good → the best.", "She is best teacher." to "Add the: the best teacher."),
        "Talking about favourites, records and the most important things.",
        "the + -est / the most + adjective.")

    private val asAs = rule("as-as", "as ... as, not as ... as", A2, WORD_CHOICE,
        "Use as + adjective + as to say two things are the same. Use not as ... as to say one is less.",
        "Ravi is as tall as his father (same height). This phone isn't as expensive as that one (cheaper). The adjective stays in its normal form: as good as, not as better as.",
        listOf("My sister is as tall as me.", "The train isn't as fast as the plane.", "This exam was as easy as the last one.", "Delhi isn't as hot as Chennai in December."),
        listOf("She is as taller as me." to "Normal adjective: as tall as.", "It's not so good like the old one." to "not as good as.", "He is as tall than me." to "as ... as, not as ... than."),
        "Comparing things that are equal or almost equal.",
        "as + normal adjective + as.")

    private val tooEnough = rule("too-enough", "too and enough", A2, WORD_CHOICE,
        "'Too' means more than you want or need. 'Enough' means as much as you need.",
        "too + adjective: This tea is too hot (I can't drink it). adjective + enough: He isn't old enough to drive. enough + noun: We don't have enough chairs. Note: 'enough' goes AFTER adjectives but BEFORE nouns.",
        listOf("This bag is too heavy for me.", "The room isn't big enough.", "We have enough time.", "It's too late to call him."),
        listOf("He is enough old to drive." to "Adjective first: old enough.", "We have time enough." to "enough before a noun: enough time.", "This coffee is very hot to drink." to "Problem → too hot to drink."),
        "Explaining problems: prices, sizes, time, money.",
        "too + adjective. Adjective + enough. Enough + noun.")

    private val adverbs = rule("adverbs-manner", "Adverbs of manner: quickly, well", A2, WORD_CHOICE,
        "Adverbs describe how you do something. Adjectives describe things and people.",
        "adjective + -ly: slow → slowly, careful → carefully, easy → easily. Irregular: good → well, fast → fast, hard → hard, late → late. Adverb usually after the verb or object: She speaks English well.",
        listOf("Please drive carefully.", "She speaks English very well.", "He works hard.", "The children played quietly."),
        listOf("She sings beautiful." to "How she sings → beautifully.", "He speaks English very good." to "good → well.", "Drive careful!" to "carefully."),
        "Describing how people work, talk, drive and play.",
        "HOW? → adverb (-ly). good → well.")

    val rules = listOf(ppForm, ppExperience, ppJustYet, ppVsPast, beenGone, compShort, compLong, superl, asAs, tooEnough, adverbs)

    val topics = listOf(
        A2Topic("gr-a2-pp-form", 50, ppForm, "have/has + past participle: done, seen, gone", """
            F|I have ___ (finish) my homework.|finished|Regular participle → -ed.
            F|She ___ lost her phone.|has|She → has.
            F|We have ___ (see) that film.|seen|see → seen.
            F|He has ___ (go) to work.|gone|go → gone.
            F|They have ___ (buy) a new house.|bought|buy → bought.
            F|I've ___ (eat) too much.|eaten|eat → eaten.
            F|She has ___ (write) three books.|written|write → written.
            F|We've ___ (be) very busy this week.|been|be → been.
            F|Have you ___ (do) your homework?|done|do → done.
            F|My parents ___ arrived.|have|Plural → have.
            F|He has ___ (take) my umbrella!|taken|take → taken.
            F|I have ___ (make) a cake.|made|make → made.
            X|She have finished her work.|She has finished her work.;She's finished her work.|She → has.
            X|I have saw that film.|I have seen that film.;I've seen that film.|Participle: seen.
            X|He has went home.|He has gone home.;He's gone home.|Participle: gone.
            X|We have ate lunch.|We have eaten lunch.;We've eaten lunch.|Participle: eaten.
            X|They has bought a car.|They have bought a car.;They've bought a car.|They → have.
            X|I have wrote the email.|I have written the email.;I've written the email.|Participle: written.
            M|What is the participle of 'speak'?|spoken|spoke|speaked|speak → spoke → spoken.
            M|What is the participle of 'break'?|broken|broke|breaked|break → broke → broken.
            M|What is the participle of 'give'?|given|gave|gived|give → gave → given.
            M|Choose the correct sentence.|Someone has taken my pen.|Someone has took my pen.|Someone have taken my pen.|has + taken.
            A|I have lost my keys again.
            A|She has already left the office.
            A|We have bought the tickets.
            T|Change to the present perfect.|I finish the report.|I have finished the report.;I've finished the report.|have + participle.
            T|Change to the present perfect.|She breaks her phone.|She has broken her phone.;She's broken her phone.|has + broken.
            T|Make a question.|They have arrived.|Have they arrived?|Have first.
            T|Make it negative.|He has called me.|He hasn't called me.;He has not called me.|hasn't + participle.
            W|Write three things you have done this week (use the present perfect).|This week I have cleaned my room. I have finished a long report. I have called my grandmother twice.|15
        """),
        A2Topic("gr-a2-pp-experience", 51, ppExperience, "Have you ever...? I've never...", """
            F|Have you ___ been to Goa?|ever|Question about experience → ever.
            F|I have ___ eaten sushi. I'd like to try it.|never|Not at any time → never.
            F|She ___ visited Delhi three times.|has|She → has.
            F|Have you ever ___ (ride) a horse?|ridden|ride → ridden.
            F|I've never ___ (fly) in a plane.|flown|fly → flown.
            F|We have ___ (meet) the singer!|met|meet → met.
            F|Has he ever ___ (drive) a truck?|driven|drive → driven.
            F|I've ___ (be) to Kerala twice.|been|be → been.
            X|Did you ever go to Mumbai?|Have you ever been to Mumbai?|Life experience → present perfect.
            X|I have never went abroad.|I have never been abroad.;I've never been abroad.|never + participle.
            X|I have been to Chennai last year.|I went to Chennai last year.|Finished time → past simple.
            X|She has ever won a prize.|She has won a prize.|'ever' is for questions.
            X|Have you ever saw a tiger?|Have you ever seen a tiger?|ever + participle: seen.
            M|Choose the correct question.|Have you ever eaten Thai food?|Did you ever eaten Thai food?|Have you ever ate Thai food?|Have + ever + participle.
            M|'Have you ever been to Ooty?' — 'Yes, I ___.'|have|did|went|Short answer: Yes, I have.
            M|'Have you ever met a famous person?' — 'No, ___.'|never|ever|I didn't ever|No, never.
            A|Have you ever been to the Himalayas?
            A|I have never seen snow.
            A|My father has visited Japan twice.
            T|Make a question with 'ever'.|You have tried paragliding.|Have you ever tried paragliding?|Have + you + ever.
            T|Make it negative with 'never'.|I have played golf.|I have never played golf.;I've never played golf.|never between have and the participle.
            W|Write three sentences about your experiences: two things you have done and one thing you have never done.|I have been to Hyderabad many times. I have met a famous cricketer. I have never travelled by plane.|15
        """),
        A2Topic("gr-a2-pp-just-yet", 52, ppJustYet, "I've just eaten. Have you finished yet?", """
            F|I've ___ eaten, so I'm not hungry. (a moment ago)|just|A very short time ago → just.
            F|Have you finished your homework ___?|yet|Question → yet at the end.
            F|I haven't replied to his email ___.|yet|Negative → yet at the end.
            F|Hurry! The train has ___ left. (sooner than expected)|already|Sooner than expected → already.
            F|She has ___ called. She's on her way. (a minute ago)|just|A minute ago → just.
            F|We've ___ seen this film. Let's watch something else.|already;just|already = before now.
            F|Has the bus come ___?|yet|Question → yet.
            F|I've ___ finished. Can we go now? (a second ago)|just|A second ago → just.
            X|I have finished yet.|I have already finished.;I've already finished.;I have just finished.|Positive → already/just.
            X|Have you yet eaten?|Have you eaten yet?|yet at the end.
            X|I just have arrived.|I have just arrived.;I've just arrived.|just between have and participle.
            X|She hasn't already called.|She hasn't called yet.;She has not called yet.|Negative → yet.
            X|They have arrived just.|They have just arrived.;They've just arrived.|just in the middle.
            M|Choose the correct sentence.|I haven't packed my bag yet.|I haven't yet packed my bag yet.|I haven't packed my bag already.|Negative + yet.
            M|Choose the correct sentence.|He has already paid.|He has paid already yet.|He already has paid yet.|already in the middle.
            M|Choose the correct question.|Have you called the doctor yet?|Have you called yet the doctor?|Did you called the doctor yet?|yet at the end.
            A|I have just finished my lunch.
            A|Have you read the message yet?
            A|She has already gone home.
            T|Add 'just'.|I have woken up.|I have just woken up.;I've just woken up.|between have and participle.
            T|Add 'yet'.|Have they arrived?|Have they arrived yet?|yet at the end.
            T|Add 'already'.|We have eaten.|We have already eaten.;We've already eaten.|between have and participle.
            W|You're moving house tomorrow. Write three sentences about what you have already done and what you haven't done yet.|I have already packed my clothes. I have just booked a van. I haven't cleaned the kitchen yet.|15
        """),
        A2Topic("gr-a2-pp-vs-past", 53, ppVsPast, "I've seen it / I saw it last week", """
            F|I ___ (see) that film last week.|saw|Finished time → past simple.
            F|I ___ (see) that film. It's great.|have seen;'ve seen|No time → present perfect.
            F|When ___ you arrive?|did|When → past simple.
            F|She ___ (live) here since 2019.|has lived;'s lived|since → present perfect.
            F|We ___ (go) to Goa in 2022.|went|in 2022 → past simple.
            F|Have you eaten today? — Yes, I ___ (have) lunch at one.|had|At one → past simple.
            F|I ___ (lose) my wallet! I can't find it.|have lost;'ve lost|Result now → present perfect.
            F|My father ___ (work) in Dubai from 2010 to 2015.|worked|Finished period → past simple.
            X|I have seen him yesterday.|I saw him yesterday.|yesterday → past simple.
            X|When have you started this job?|When did you start this job?|When → past simple.
            X|She lived here since 2018.|She has lived here since 2018.;She's lived here since 2018.|since → present perfect.
            X|We have visited Agra last year.|We visited Agra last year.|last year → past simple.
            X|Did you ever eat dosa?|Have you ever eaten dosa?|Experience → present perfect.
            M|Choose the correct sentence.|I have been to Jaipur. I went there in 2021.|I went to Jaipur. I have been there in 2021.|I have went to Jaipur in 2021.|No time → present perfect; with a year → past simple.
            M|Choose the correct question.|What time did you get up?|What time have you got up?|What time you got up?|What time → past simple.
            M|Which time word goes with the present perfect?|this week|yesterday|in 2015|An unfinished time → present perfect.
            A|I have met her but I don't remember when.
            A|We moved to this city two years ago.
            T|Add 'last Sunday' and change the verb.|I have visited my aunt.|I visited my aunt last Sunday.;Last Sunday I visited my aunt.|Finished time → past simple.
            T|Add 'since January' and change the verb.|I work here.|I have worked here since January.;I've worked here since January.|since → present perfect.
            W|Write about one place you have been to (present perfect), then say when you went and what you did (past simple).|I have been to Mysore. I went there in 2023 with my family. We visited the palace and ate a lot of sweets.|18
        """),
        A2Topic("gr-a2-been-gone", 54, beenGone, "He's gone to Delhi (still there) / He's been to Delhi (came back)", """
            F|Ravi isn't here. He has ___ to the bank.|gone|Still there → gone.
            F|I have ___ to Goa three times.|been|Went and came back → been.
            F|Where have you ___? I was looking for you!|been|You are back → been.
            F|My parents have ___ to Tirupati. They'll be back on Sunday.|gone|Still there → gone.
            F|Have you ever ___ to a cricket match?|been|Experience → been.
            F|She's ___ home. She left ten minutes ago.|gone|Still there → gone.
            X|Have you ever gone to London?|Have you ever been to London?|Experience → been.
            X|My brother isn't here. He's been to work.|My brother isn't here. He's gone to work.;My brother isn't here. He has gone to work.|Still there → gone.
            X|I have gone to Ooty twice.|I have been to Ooty twice.;I've been to Ooty twice.|Came back → been.
            M|'Where's Meena?' — 'She's ___ to the shop.'|gone|been|go|Still there → gone.
            M|'Is this your first time in Delhi?' — 'No, I've ___ here before.'|been|gone|went|Came before and left → been.
            M|'Tom has gone to Paris.' Where is Tom now?|In Paris|At home|We don't know|gone = still there.
            A|Have you ever been to Mumbai?
            A|My sister has gone to the market.
            T|Use 'been' or 'gone'.|Raju went to Delhi and is still there.|Raju has gone to Delhi.;Raju's gone to Delhi.|Still there → gone.
            T|Use 'been' or 'gone'.|I went to Chennai and came back.|I have been to Chennai.;I've been to Chennai.|Came back → been.
            W|Write two sentences: where someone in your family has gone today, and a place you have been to.|My father has gone to the office. I have been to Bangalore twice.|10
        """),
        A2Topic("gr-a2-comp-short", 61, compShort, "taller than, bigger than, easier than", """
            F|My brother is ___ (tall) than me.|taller|Short → -er.
            F|This bag is ___ (cheap) than that one.|cheaper|Short → -er.
            F|Today is ___ (hot) than yesterday.|hotter|Double the t.
            F|The second test was ___ (easy) than the first.|easier|y → ier.
            F|Your room is ___ (big) than mine.|bigger|Double the g.
            F|She is ___ (young) than her husband.|younger|Short → -er.
            F|This road is ___ (busy) than our street.|busier|y → ier.
            F|Mumbai is ___ (large) than Pune.|larger|Ends in e → add -r.
            F|The weather is ___ (warm) today.|warmer|Short → -er.
            F|My new phone is ___ (fast) than my old one.|faster|Short → -er.
            X|She is more tall than her sister.|She is taller than her sister.|Short → taller.
            X|This is bigger that one.|This is bigger than that one.|Use than.
            X|It's more hot today.|It's hotter today.;It is hotter today.|hot → hotter.
            X|My bag is heavyer than yours.|My bag is heavier than yours.|y → ier.
            X|He is more old than me.|He is older than me.|Short → older.
            X|The river is wider then the road.|The river is wider than the road.|than, not then.
            M|Choose the correct comparative of 'thin'.|thinner|thiner|more thin|Double the n.
            M|Choose the correct comparative of 'happy'.|happier|happyer|more happy|y → ier.
            M|Choose the correct sentence.|A car is faster than a bike.|A car is more fast than a bike.|A car is faster that a bike.|faster than.
            A|My sister is younger than me.
            A|This shirt is cheaper than that one.
            A|Chennai is hotter than Ooty.
            T|Compare the two.|Ravi: 170 cm. Arun: 180 cm. (tall)|Arun is taller than Ravi.|Short → taller than.
            T|Compare the two.|Bag A: 500 rupees. Bag B: 800 rupees. (cheap)|Bag A is cheaper than Bag B.|cheaper than.
            W|Compare two people in your family (age, height or something else) in two sentences.|My father is older than my mother. My brother is taller than me.|10
        """),
        A2Topic("gr-a2-comp-long", 62, compLong, "more expensive, better, worse", """
            F|This phone is ___ (expensive) than mine.|more expensive|Long → more.
            F|My English is ___ (good) now than last year.|better|good → better.
            F|The traffic is ___ (bad) today than yesterday.|worse|bad → worse.
            F|Trains are ___ (comfortable) than buses.|more comfortable|Long → more.
            F|This book is ___ (interesting) than the film.|more interesting|Long → more.
            F|The city is ___ (dangerous) at night.|more dangerous|Long → more.
            F|Her cooking is ___ (good) than mine.|better|good → better.
            F|The station is ___ (far) than I thought.|further;farther|far → further/farther.
            X|This hotel is expensiver.|This hotel is more expensive.|Long → more expensive.
            X|My job is more good than before.|My job is better than before.|good → better.
            X|This film is more better.|This film is better.|Don't use more with better.
            X|The weather is badder today.|The weather is worse today.|bad → worse.
            X|Maths is more difficult that English.|Maths is more difficult than English.|Use than.
            M|Choose the correct sentence.|Gold is more expensive than silver.|Gold is expensiver than silver.|Gold is more expensiver than silver.|Long → more.
            M|Choose the correct sentence.|I feel better today.|I feel more good today.|I feel gooder today.|good → better.
            M|Choose the correct sentence.|This chair is less comfortable than that one.|This chair is less comfortabler than that one.|This chair is less more comfortable.|less + adjective.
            A|This exam was more difficult than the last one.
            A|My new office is better than my old one.
            T|Compare the two.|Hotel A: 2,000 rupees. Hotel B: 5,000 rupees. (expensive)|Hotel B is more expensive than Hotel A.|more expensive than.
            T|Compare the two.|Film A: 3 stars. Film B: 5 stars. (good)|Film B is better than Film A.|good → better.
            W|Compare your town with a big city in two or three sentences (more, better, worse).|Hyderabad is more crowded than my town. The food is better in my town, but the hospitals are better in Hyderabad.|14
        """),
        A2Topic("gr-a2-superlatives", 63, superl, "the tallest, the most expensive, the best", """
            F|Everest is the ___ (high) mountain in the world.|highest|the + -est.
            F|She is the ___ (good) student in the class.|best|good → the best.
            F|This is the ___ (expensive) hotel in the city.|most expensive|Long → the most.
            F|That was the ___ (bad) film I've ever seen.|worst|bad → the worst.
            F|August is the ___ (wet) month here.|wettest|Double the t.
            F|He is the ___ (funny) person I know.|funniest|y → iest.
            F|Who is the ___ (old) person in your family?|oldest|the + -est.
            F|This is the ___ (beautiful) beach in Goa.|most beautiful|Long → the most.
            X|He is the most tall boy in school.|He is the tallest boy in school.|Short → the tallest.
            X|It's the goodest restaurant in town.|It's the best restaurant in town.;It is the best restaurant in town.|good → the best.
            X|She is best teacher in the school.|She is the best teacher in the school.|Add the.
            X|This is the most cheapest shop.|This is the cheapest shop.|Don't use most with -est.
            X|Delhi is the bigger city in India.|Delhi is the biggest city in India.|Superlative → biggest.
            M|Choose the correct sentence.|Today is the hottest day of the year.|Today is the most hot day of the year.|Today is the hotest day of the year.|Double the t.
            M|Choose the correct sentence.|It's the most important meeting this week.|It's the importantest meeting this week.|It's most important meeting this week.|the most + long adjective.
            M|Choose the correct preposition: 'the tallest building ___ the city'|in|of|than|the ... in + place.
            A|This is the best day of my life.
            A|Who is the tallest person in your family?
            T|Write a superlative sentence.|Three bags: 300, 500 and 900 rupees. (cheap)|The 300-rupee bag is the cheapest.|the cheapest.
            T|Write a superlative sentence.|Three students: Asha 90%, Ravi 70%, Mira 80%. (good)|Asha is the best student.;Asha is the best.|good → the best.
            W|Write three sentences about the best, the worst and the most interesting things in your town.|The best restaurant in my town is Sri Sai. The worst road is near the station. The most interesting place is the old temple.|16
        """),
        A2Topic("gr-a2-as-as", 64, asAs, "as tall as, not as expensive as", """
            F|My sister is as tall ___ me.|as|as ... as.
            F|This phone isn't as expensive ___ that one.|as|not as ... as.
            F|The train isn't as ___ (fast) as the plane.|fast|Normal adjective.
            F|Today is as hot ___ yesterday.|as|as ... as.
            F|My Hindi isn't as ___ (good) as my English.|good|Normal adjective.
            F|Is the new office as big ___ the old one?|as|as ... as.
            X|She is as taller as me.|She is as tall as me.|Normal adjective.
            X|The bus isn't so fast like the train.|The bus isn't as fast as the train.;The bus is not as fast as the train.|not as ... as.
            X|He is as old than me.|He is as old as me.|as ... as.
            X|This is not as better as the old one.|This is not as good as the old one.;This isn't as good as the old one.|Normal adjective: good.
            M|'Ravi: 175 cm. Arun: 175 cm.' Choose:|Ravi is as tall as Arun.|Ravi is taller as Arun.|Ravi is as tall than Arun.|Same → as ... as.
            M|'A car: 5 lakh. A bike: 1 lakh.' Choose:|A bike isn't as expensive as a car.|A bike is as expensive as a car.|A bike isn't as expensiver as a car.|Less → not as ... as.
            M|'This film isn't as good as the book.' Which is better?|The book|The film|They are the same.|not as good as → the book is better.
            A|My phone isn't as new as yours.
            A|The test was as easy as the last one.
            T|Rewrite with 'not as ... as'.|The bus is slower than the train.|The bus isn't as fast as the train.;The bus is not as fast as the train.|slower → not as fast as.
            T|Rewrite with 'not as ... as'.|My flat is smaller than yours.|My flat isn't as big as yours.;My flat is not as big as yours.|smaller → not as big as.
            W|Compare two of your friends using 'as ... as' and 'not as ... as'.|Kiran is as funny as Ravi, but he isn't as hard-working as Ravi.|10
        """),
        A2Topic("gr-a2-too-enough", 65, tooEnough, "too hot, old enough, enough time", """
            F|This tea is ___ hot. I can't drink it.|too;very;so;really|More than OK → too.
            F|He isn't old ___ to drive.|enough|Adjective + enough.
            F|We don't have ___ chairs for everyone.|enough|enough + noun.
            F|It's ___ late to call him now.|too|More than OK → too.
            F|Is the room big ___ for five people?|enough|Adjective + enough.
            F|These shoes are ___ small for me.|too;very|More than OK → too.
            F|I don't have ___ money for a taxi.|enough;any|enough + noun.
            F|The box is ___ heavy to lift.|too|too + adjective.
            X|He is enough old to vote.|He is old enough to vote.|Adjective + enough.
            X|We have time enough.|We have enough time.|enough + noun.
            X|The coffee is very hot to drink.|The coffee is too hot to drink.|Problem → too.
            X|This bag is too much expensive.|This bag is too expensive.|too + adjective.
            X|I didn't have enough of money.|I didn't have enough money.;I did not have enough money.|enough + noun.
            M|Choose the correct sentence.|The water isn't warm enough to swim.|The water isn't enough warm to swim.|The water isn't too warm enough.|Adjective + enough.
            M|Choose the correct sentence.|There's too much traffic.|There's too many traffic.|There's enough much traffic.|Uncountable → too much.
            M|Choose the correct sentence.|There are too many people here.|There are too much people here.|There are many too people here.|Countable → too many.
            A|This jacket is too big for me.
            A|Do we have enough milk for tea?
            T|Rewrite with 'too'.|The tea is very hot. I can't drink it.|The tea is too hot to drink.;The tea is too hot.|too + adjective.
            T|Rewrite with 'enough'.|He is too young to drive.|He isn't old enough to drive.;He is not old enough to drive.|not old enough.
            W|Write two sentences about problems in your town using 'too' and 'enough'.|There is too much traffic in the morning. There aren't enough parks for children.|12
        """),
        A2Topic("gr-a2-adverbs-manner", 66, adverbs, "quickly, carefully, well, hard", """
            F|Please drive ___ (careful).|carefully|careful → carefully.
            F|She speaks English very ___ (good).|well|good → well.
            F|He walked ___ (slow) to the door.|slowly|slow → slowly.
            F|The children played ___ (quiet).|quietly|quiet → quietly.
            F|I passed the test ___ (easy).|easily|y → ily.
            F|He works very ___ (hard).|hard|hard → hard.
            F|She sings ___ (beautiful).|beautifully|beautiful → beautifully.
            F|Don't eat so ___ (fast)!|fast|fast → fast.
            F|Please listen ___ (careful).|carefully|careful → carefully.
            X|She sings beautiful.|She sings beautifully.|How she sings → adverb.
            X|He speaks English very good.|He speaks English very well.|good → well.
            X|Drive careful!|Drive carefully!|careful → carefully.
            X|He works hardly.|He works hard.|hard → hard (hardly means almost not).
            X|She quickly is learning.|She is learning quickly.|Adverb after the verb.
            X|They speak very loud.|They speak very loudly.|How → loudly.
            M|Choose the correct sentence.|He answered the question correctly.|He answered the question correct.|He correctly answered correct.|How he answered → correctly.
            M|Choose the correct sentence.|You did very well!|You did very good!|You did very goodly!|good → well.
            M|Which word is an adverb?|happily|happy|happiness|-ly → adverb.
            A|She speaks Hindi very well.
            A|Please close the door quietly.
            T|Rewrite with an adverb.|He is a careful driver.|He drives carefully.|careful driver → drives carefully.
            T|Rewrite with an adverb.|She is a good singer.|She sings well.|good singer → sings well.
            T|Rewrite with an adverb.|They are fast runners.|They run fast.|fast → fast.
            W|Write three sentences about how people in your family do things (well, slowly, carefully...).|My mother cooks very well. My father drives slowly. My brother speaks English fluently.|12
        """),
    )
}
