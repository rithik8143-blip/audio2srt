package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section B (syllabus 9–14): the past perfect, narrative tenses, would and used to. */
internal object B1GrammarPast {

    private val ppForm = rule("b1-past-perfect-form", "Past perfect: form", B1, TENSES,
        "The past perfect is had + past participle. It is the same for every person.",
        """
        Positive: I had finished. She had left. (I'd finished, she'd left)
        Negative: They hadn't eaten. He had not seen it.
        Question: Had you met her before? Where had he gone?
        Short answers: Yes, I had. / No, she hadn't.
        Past participles are the same as in the present perfect: go → gone, see → seen, eat → eaten, work → worked.
        """,
        listOf("When we arrived, the film had started.", "She'd already eaten.", "I hadn't heard the news.", "Had you been there before?"),
        listOf("When I got there, he has left." to "A past story → had left.",
            "She had went home." to "Past participle: had gone.",
            "Did you had seen it before?" to "Question: Had you seen it before?"),
        "Any story or report about the past where you need to go further back in time.",
        "had + past participle, for every person.")

    private val earlierPast = rule("b1-past-perfect-earlier", "Past perfect: the earlier past", B1, TENSES,
        "When you are already talking about the past, use the past perfect for something that happened before that time.",
        """
        Two past moments: the story time (past simple) and an earlier action (past perfect).
        When I got to the station, the train had left. (The train left first.)
        Common words: already, before, by the time, after, never ... before, just.
        By the time the doctor arrived, the patient had woken up.
        She had never flown before, so she was nervous.
        With 'before' and 'after' the order is clear, so the past simple is also fine: After I (had) finished, I went home.
        """,
        listOf("By the time we got home, the rain had stopped.", "I had never seen snow before that trip.", "She was happy because she had passed the exam.", "When I opened the fridge, someone had eaten my cake."),
        listOf("When I got to the station, the train left." to "The train left first → had left (or you saw it leaving).",
            "I didn't know him because I never met him before." to "Earlier past → I had never met him before.",
            "By the time he arrived, we finished dinner." to "Earlier → we had finished."),
        "Explaining why something happened in a story: she was upset because she had lost her bag.",
        "Draw a timeline: the earlier action gets 'had + past participle'.")

    private val simpleOrPerfect = rule("b1-past-simple-vs-perfect", "Past simple or past perfect?", B1, TENSES,
        "Use the past simple for events in order. Use the past perfect only when you jump back to something earlier.",
        """
        Events in order → past simple: I got up, had a shower and left.
        Jump back → past perfect: I left at nine. I had already had breakfast.
        Compare: When she arrived, we had dinner. (She arrived, then we ate.) / When she arrived, we had had dinner. (We ate before she came.)
        Don't use the past perfect for everything in the past. If there is no earlier past, use the past simple.
        """,
        listOf("When the guests arrived, we served the food.", "When the guests arrived, we had already eaten.", "I called her and she answered.", "She didn't answer because she had gone to bed."),
        listOf("Yesterday I had gone to the market and had bought fish." to "Simple events in order → went, bought.",
            "When I arrived, the meeting already started." to "Before you arrived → had already started.",
            "I had lived in Kolkata when I was a child." to "No earlier past → I lived in Kolkata."),
        "Telling stories clearly so the listener knows what happened first.",
        "In order → past simple. Back in time → past perfect.")

    private val narrative = rule("b1-narrative-tenses", "Narrative tenses together", B1, TENSES,
        "Good stories use three past tenses together: the past simple, the past continuous and the past perfect.",
        """
        Past continuous → the background: It was raining and people were hurrying home.
        Past simple → the main events: Suddenly, a dog ran into the road.
        Past perfect → the earlier past: Its owner had left the gate open.
        Interrupted actions: I was cooking when the lights went out.
        """,
        listOf("I was walking home when I saw an old friend.", "We hadn't seen each other for ten years.", "The sun was shining and the birds were singing.", "When the police arrived, the thief had escaped."),
        listOf("I walked home when I was seeing an old friend." to "Background → was walking; event → saw.",
            "It rained and everyone was running inside." to "Background → It was raining; the event → ran (or were running) inside.",
            "When we arrived, the party finished." to "It finished before → had finished."),
        "Telling stories, describing accidents, writing about your day or a trip.",
        "Background = was / were + -ing. Events = past simple. Earlier = had + past participle.")

    private val wouldHabits = rule("b1-would-past-habits", "would for past habits", B1, TENSES,
        "'would + verb' can describe repeated actions in the past, especially in memories and stories.",
        """
        When I was a child, my grandmother would tell me stories every night.
        On Sundays, we would go to the river.
        'would' is only for repeated ACTIONS, not states: I used to have a bike (not: I would have a bike).
        It often comes after the situation is set with 'used to' or the past simple: We used to live near the sea. Every morning we would walk on the beach.
        Negative: My father wouldn't let us watch TV on school nights.
        """,
        listOf("Every summer we would visit our cousins in Madurai.", "My mother would sing while she cooked.", "After school, we would play cricket until dark.", "He wouldn't eat vegetables when he was little."),
        listOf("When I was young, I would have long hair." to "A state, not an action → I used to have long hair.",
            "Every evening my grandfather would to read the newspaper." to "would + verb, no to: would read.",
            "We would lived in a small village." to "State → We used to live in a small village."),
        "Telling memories of childhood, school, old jobs and family traditions.",
        "Repeated actions in the past → would or used to. States (be, have, live, like) → used to only.")

    private val usedWould = rule("b1-used-to-would-past", "used to, would or past simple?", B1, TENSES,
        "All three can talk about the past, but they don't always mean the same thing.",
        """
        used to: past habits AND past states that are not true now: I used to smoke. We used to live in Agra.
        would: past habits (actions) only: We would go fishing on Sundays.
        past simple: one action, or a habit with a number or a fixed time: I went to Agra in 2019. I visited her three times.
        used to / would can't be used with a number of times: I went there five times (not: I used to go there five times).
        """,
        listOf("I used to be very shy.", "We would play outside all day.", "I visited Rome twice in 2018.", "She used to work in a bank, but now she's a teacher."),
        listOf("I would be very shy at school." to "A state → I used to be very shy.",
            "I used to visit Shimla three times." to "A number of times → past simple: I visited Shimla three times.",
            "Last year I used to start a new job." to "One action → I started a new job."),
        "Comparing then and now, telling childhood memories, describing changes.",
        "State → used to. Repeated action → used to / would. One time or a number of times → past simple.")

    val rules = listOf(ppForm, earlierPast, simpleOrPerfect, narrative, wouldHabits, usedWould)

    val topics = listOf(
        B1Topic("gr-b1-past-perfect-form", 9, ppForm, "had + past participle: had left, hadn't seen, had you met?", """
            F|When we got to the cinema, the film ___ (start).|had started;'d started|had + past participle.
            F|She ___ (not / eat) anything all day, so she was very hungry.|hadn't eaten;had not eaten|Negative: hadn't + past participle.
            F|___ you ever met him before the party?|Had|Question: Had + subject + past participle?
            F|I couldn't open the door because I ___ (lose) my key.|had lost;'d lost|had lost.
            F|The streets were wet. It ___ (rain) in the night.|had rained;'d rained|had rained.
            F|They ___ (go) home before I arrived.|had gone;'d gone|go → gone.
            F|He ___ (write) the report before the meeting started.|had written;'d written|write → written.
            F|When I checked my phone, I saw that Ammu ___ (call) me six times.|had called;'d called|had called.
            F|We ___ (not / see) such a big crowd before.|hadn't seen;had not seen|hadn't seen.
            F|Had she finished? — Yes, she ___.|had|Short answer: Yes, she had.
            X|When I arrived, everyone has left.|When I arrived, everyone had left.|Past story → had left.
            X|She had went to bed early.|She had gone to bed early.;She'd gone to bed early.|go → gone.
            X|Did you had finished your homework before dinner?|Had you finished your homework before dinner?|Question: Had you finished...?
            X|They hadn't ate breakfast.|They hadn't eaten breakfast.;They had not eaten breakfast.|eat → eaten.
            X|I had saw the film before, so I didn't go.|I had seen the film before, so I didn't go.;I'd seen the film before, so I didn't go.|see → seen.
            X|He have already left when I called.|He had already left when I called.;He'd already left when I called.|Past → had.
            M|Choose the correct form.|She had forgotten.|She had forgot.|She has forgotten yesterday.|had + past participle.
            M|Choose the correct question.|Had they arrived?|Did they had arrived?|Have they arrived yesterday?|Had + subject + past participle?
            M|Choose the correct negative.|I hadn't known about it.|I didn't had known about it.|I hadn't know about it.|hadn't + past participle.
            M|'She'd left' means:|She had left.|She would left.|She did left.|'d + past participle = had.
            M|Choose the correct short answer to 'Had you met her before?'|No, I hadn't.|No, I didn't.|No, I haven't met.|Short answer: No, I hadn't.
            A|By then she had already gone home.
            A|We hadn't booked a table.
            A|Had you been to Ladakh before?
            A|The shop had closed when we got there.
            T|Change to the past perfect.|He has finished his work.|He had finished his work.;He'd finished his work.|has → had.
            T|Change to the past perfect.|They have not seen the sea.|They had not seen the sea.;They hadn't seen the sea.|haven't → hadn't.
            T|Make a question.|She had visited Jaipur before.|Had she visited Jaipur before?|Had + she + past participle?
            T|Make it negative.|We had heard about the accident.|We hadn't heard about the accident.;We had not heard about the accident.|hadn't + past participle.
            T|Change to the past perfect.|I have lost my ticket.|I had lost my ticket.;I'd lost my ticket.|have → had.
            C|I got to the office. My boss left before that.|When I got to the office, my boss had left.;When I got to the office, my boss had already left.;My boss had left when I got to the office.|Earlier → had left.
            C|She was tired. She didn't sleep the night before.|She was tired because she hadn't slept the night before.;She was tired because she had not slept the night before.|Reason further back → hadn't slept.
            C|I didn't recognise him. He grew a beard.|I didn't recognise him because he had grown a beard.;I didn't recognise him because he'd grown a beard.|grow → grown.
            O|Put the story in order.|I got home at midnight.;The house was dark and quiet.;Everyone had gone to bed.;So I made some tea and went to my room.|Arrival, scene, earlier past, next action.
            W|Write two sentences about a time you arrived late. Say what had already happened.|When I got to the wedding, the ceremony had already started. My friends had saved me a seat.|15
            W|Write two sentences about something you had never done before a trip or a new job.|I had never taken a flight before I went to Dubai. I hadn't lived alone before that job.|14
            F|By nine o'clock, most guests ___ (leave).|had left;'d left|had left.
            X|When the teacher came in, we already finished the test.|When the teacher came in, we had already finished the test.;When the teacher came in, we'd already finished the test.|Earlier → had already finished.
            M|Choose the correct sentence.|I had never driven a bus before.|I had never drove a bus before.|I never had driven a bus before yesterday's.|drive → driven.
            A|They had just finished lunch when we called.
            """),
        B1Topic("gr-b1-past-perfect-earlier", 10, earlierPast, "By the time we arrived, the train had left.", """
            F|By the time the ambulance arrived, the man ___ (wake) up.|had woken;'d woken|Earlier than the arrival → had woken.
            F|I ___ (never / see) the Taj Mahal before last year's trip.|had never seen;'d never seen|never ... before → had never seen.
            F|She was upset because someone ___ (take) her umbrella.|had taken;'d taken|Reason further back → had taken.
            F|When I reached the bank, it ___ (already / close).|had already closed;'d already closed|had already + past participle.
            F|We were hungry because we ___ (not / have) lunch.|hadn't had;had not had|hadn't had.
            F|By the time he finished his speech, half the audience ___ (fall) asleep.|had fallen;'d fallen|fall → fallen.
            F|I didn't go to the film because I ___ (already / see) it.|had already seen;'d already seen|had already seen.
            F|When the guests came, Amma ___ (cook) a huge meal.|had cooked;'d cooked|Before the guests came → had cooked.
            F|The ground was wet because it ___ (rain) all night.|had rained;had been raining;'d rained|had rained.
            F|He ___ (just / leave) when you phoned.|had just left;'d just left|had just + past participle.
            X|When we arrived at the stadium, the match started.|When we arrived at the stadium, the match had started.;When we arrived at the stadium, the match had already started.|Started before we arrived → had started.
            X|I didn't know the way because I never was there before.|I didn't know the way because I had never been there before.;I didn't know the way because I'd never been there before.|had never been.
            X|By the time I found my phone, the call ended.|By the time I found my phone, the call had ended.|By the time → had ended.
            X|She was nervous because she never spoke in public before.|She was nervous because she had never spoken in public before.;She was nervous because she'd never spoken in public before.|had never spoken.
            X|They were tired because they have walked ten kilometres.|They were tired because they had walked ten kilometres.;They were tired because they'd walked ten kilometres.|Past story → had walked.
            X|When I checked the oven, the cake burnt.|When I checked the oven, the cake had burnt.;When I checked the oven, the cake had burned.|Burnt before you checked → had burnt.
            M|'When I arrived, the train had left.' What happened first?|The train left.|I arrived.|Both at the same time.|had left = earlier.
            M|'When I arrived, the train left.' What does this mean?|I arrived and then the train left.|The train left before I arrived.|The train never left.|Past simple = events in order.
            M|Choose the correct sentence.|By the time we got there, the shop had closed.|By the time we got there, the shop has closed.|By the time we had got there, the shop closes.|By the time + past simple, past perfect.
            M|Choose the correct sentence.|I was surprised because I had never seen a camel before.|I was surprised because I never see a camel before.|I had been surprised because I never saw a camel before.|had never + past participle.
            M|Which word often goes with the past perfect?|already|tomorrow|now|already → earlier action.
            A|By the time I woke up, everyone had left.
            A|I had never eaten sushi before that day.
            A|She was angry because he had forgotten her birthday.
            A|When we arrived, the food had gone cold.
            T|Use 'by the time'.|The police arrived. Before that, the robbers escaped.|By the time the police arrived, the robbers had escaped.|By the time + past simple, past perfect.
            T|Use 'because' and the past perfect.|He failed the test. He didn't study.|He failed the test because he hadn't studied.;He failed the test because he had not studied.|Reason → hadn't studied.
            T|Use 'never ... before'.|It was my first time in a plane.|I had never been in a plane before.;I'd never been in a plane before.;I had never flown before.|had never + past participle + before.
            T|Use 'already'.|I got to the party at ten. The cake was eaten at nine.|When I got to the party, they had already eaten the cake.;When I got to the party, the cake had already been eaten.|had already + past participle.
            T|Use 'just'.|She came in. A minute before, I put the phone down.|I had just put the phone down when she came in.;When she came in, I had just put the phone down.|had just + past participle.
            C|The meeting finished. Then I arrived.|When I arrived, the meeting had finished.;When I arrived, the meeting had already finished.;The meeting had finished when I arrived.|First event → had finished.
            C|She lived in Japan for two years. Then she came back to India and found a job.|She had lived in Japan for two years before she came back to India and found a job.;She came back to India and found a job after she had lived in Japan for two years.|Earlier period → had lived.
            C|I opened the letter. Someone read it before me.|When I opened the letter, someone had read it before me.;When I opened the letter, someone had already read it.|had read.
            O|Put the story in order.|Meena reached the airport at 6 p.m.;She ran to the check-in desk.;But the desk had already closed.;She had missed her flight by ten minutes.|Events in order, then the earlier past.
            W|Write about a time something had already happened when you arrived somewhere.|When I got to the bus stop, the last bus had already left, so I had to take an auto.|14
            W|Write two sentences explaining why you were happy or sad one day. Use the past perfect for the reason.|I was very happy because I had passed my driving test. My parents had planned a small party.|14
            F|By the end of the trip, we ___ (spend) all our money.|had spent;'d spent|By the end → had spent.
            X|When I called the shop, they already sold the last phone.|When I called the shop, they had already sold the last phone.;When I called the shop, they'd already sold the last phone.|Earlier → had already sold.
            M|Choose the correct sentence.|He didn't come because he had broken his leg.|He didn't come because he has broken his leg.|He didn't come because he had broke his leg.|had broken.
            A|We had already left when she called.
            """),
        B1Topic("gr-b1-past-simple-vs-perfect", 11, simpleOrPerfect, "events in order, or a jump back in time?", """
            F|When she arrived, we ___ (start) the meeting. We waited for her first.|started|Events in order: she arrived, then we started.
            F|When she arrived, we ___ (start) the meeting without her. She was angry.|had started;'d started|We started before she arrived → had started.
            F|I got up, ___ (have) a shower and left the house.|had|A list of events in order → past simple.
            F|She ___ (live) in Paris as a child.|lived|No earlier past → past simple.
            F|I recognised him at once. I ___ (meet) him at a wedding years before.|had met;'d met|Jump back → had met.
            F|The film ___ (end) at ten, and then we went for dinner.|ended|In order → past simple.
            F|Yesterday I went to the bank and ___ (open) an account.|opened|Events in order → past simple.
            F|We couldn't get in. Someone ___ (lock) the door.|had locked;'d locked|Earlier → had locked.
            F|When I saw her, she ___ (look) different. She had cut her hair.|looked|Story time → past simple.
            F|After I ___ (finish) my homework, I watched TV.|finished;had finished|With after, both are fine.
            X|Yesterday I had gone to the gym and had met my trainer.|Yesterday I went to the gym and met my trainer.|Simple events in order → past simple.
            X|When I arrived, the lecture already started.|When I arrived, the lecture had already started.|Before you arrived → had already started.
            X|I had lived in Kolkata when I was a child.|I lived in Kolkata when I was a child.|No earlier past → lived.
            X|He was sad because his team lost the final the day before.|He was sad because his team had lost the final the day before.|Back in time → had lost.
            X|First I had cleaned the house, then I cooked.|First I cleaned the house, then I cooked.|In order with first / then → past simple.
            X|She didn't come to the party because she caught a cold.|She didn't come to the party because she had caught a cold.|The cold came before the party → had caught.
            M|'When I got home, my brother had cooked dinner.' This means:|Dinner was ready when I got home.|My brother started cooking after I got home.|My brother never cooked.|had cooked = before I got home.
            M|'When I got home, my brother cooked dinner.' This means:|I got home and then he cooked.|Dinner was ready before I arrived.|He cooked yesterday.|Past simple = in order.
            M|Choose the best sentence.|I woke up, made coffee and read the news.|I had woken up, had made coffee and had read the news.|I woke up, had made coffee and read the news.|A sequence → past simple.
            M|Choose the correct sentence.|I didn't buy the book because I had read it before.|I didn't buy the book because I read it before now.|I hadn't bought the book because I read it before.|Earlier reading → had read.
            M|Which sentence does NOT need the past perfect?|We moved to Pune in 2015.|When we arrived, the bus left already.|I was full because I ate a lot before.|No earlier past → past simple.
            A|When I arrived, the shop had closed.
            A|I finished work and went for a walk.
            A|He told me that he had lost his job.
            A|We had lunch and then we went shopping.
            T|Say what happened first, using the past perfect.|At 7 the film started. At 7:30 we arrived.|When we arrived, the film had started.;When we arrived, the film had already started.|The film started first → had started.
            T|Tell the events in order (past simple).|wake up at 6 / go for a run / have breakfast|I woke up at 6, went for a run and had breakfast.;I woke up at 6, went for a run and then had breakfast.|A sequence → past simple.
            T|Correct the tense if needed.|I had been to Goa last year.|I went to Goa last year.|A finished time with no earlier past → past simple.
            T|Add a reason with the past perfect.|She was tired. (not sleep well)|She was tired because she hadn't slept well.;She was tired because she had not slept well.|Reason further back → hadn't slept.
            T|Change the meaning: the food was ready BEFORE the guests came.|When the guests came, we cooked the food.|When the guests came, we had cooked the food.;When the guests came, we had already cooked the food.|Before → had cooked.
            C|I saw her at the market. I met her once before at a wedding.|I saw her at the market. I had met her once before at a wedding.;When I saw her at the market, I remembered that I had met her once before at a wedding.|Jump back → had met.
            C|He opened the door. He turned on the light.|He opened the door and turned on the light.|In order → past simple.
            C|We reached the hotel. Our friends checked in an hour earlier.|When we reached the hotel, our friends had checked in an hour earlier.;When we reached the hotel, our friends had already checked in.|Earlier → had checked in.
            O|Put the story in the order it happened.|I bought a new phone in January.;In March I dropped it in the river.;In April my sister found an old phone of hers.;She gave it to me because I had lost mine.|Real order; the last line jumps back with had lost.
            W|Write three sentences about yesterday in order (past simple). Then add one sentence that jumps back (past perfect).|I left home at eight. I took the metro and got to work at nine. My manager wasn't there because he had gone to a meeting.|20
            W|Write two sentences: one where events happen in order, and one where you use the past perfect for something earlier.|I finished my tea and went to bed. When I woke up, my brother had gone to work.|14
            F|I was surprised when I saw the bill. I ___ (not / order) so much!|hadn't ordered;had not ordered|Jump back → hadn't ordered.
            X|Last Sunday I had visited my aunt.|Last Sunday I visited my aunt.|A simple past event → visited.
            M|Choose the correct sentence.|When the teacher arrived, the students had already sat down.|When the teacher arrived, the students already sit down.|When the teacher had arrived, the students sit down.|Earlier → had sat down.
            A|I took a taxi because I had missed the bus.
            """),
        B1Topic("gr-b1-narrative-tenses", 12, narrative, "It was raining. Suddenly a dog ran into the road. Its owner had left the gate open.", """
            F|It ___ (rain) and the streets were dark.|was raining|Background → past continuous.
            F|I ___ (cook) dinner when the lights went out.|was cooking|Long action interrupted → past continuous.
            F|I was cooking dinner when the lights ___ (go) out.|went|Short interrupting event → past simple.
            F|When we got to the river, the boat ___ (leave).|had left;'d left|Earlier → past perfect.
            F|The children ___ (play) in the park, and their parents were chatting.|were playing|Background → past continuous.
            F|While she was waiting for the bus, she ___ (see) an accident.|saw|Event → past simple.
            F|The man looked nervous. He ___ (not / sleep) for two days.|hadn't slept;had not slept|Earlier background → past perfect.
            F|Suddenly, someone ___ (knock) at the door.|knocked|Main event → past simple.
            F|The sun ___ (shine) when we left the hotel.|was shining|Background → past continuous.
            F|We didn't have any money because someone ___ (steal) my wallet.|had stolen;'d stolen|Earlier → had stolen.
            X|I walked home when I was seeing an old friend.|I was walking home when I saw an old friend.|Background → was walking; event → saw.
            X|While I cooked, the phone was ringing.|While I was cooking, the phone rang.|Long action → was cooking; short event → rang.
            X|When we arrived at the party, most people went home.|When we arrived at the party, most people had gone home.|Before we arrived → had gone.
            X|It was a beautiful morning and the birds sing.|It was a beautiful morning and the birds were singing.|Background in a past story → were singing.
            X|She was knowing the answer, but she didn't say it.|She knew the answer, but she didn't say it.|know is a state → past simple.
            X|When the teacher came in, we talked loudly.|When the teacher came in, we were talking loudly.|Already in progress → were talking.
            M|Choose the best opening for a story.|It was a cold night and the wind was blowing.|It was a cold night and the wind blew always.|It had been a cold night and the wind has blown.|Background → past continuous.
            M|Choose the correct sentence.|I was driving to work when my car broke down.|I drove to work when my car was breaking down.|I had driven to work when my car breaks down.|Long action + short interruption.
            M|Choose the correct sentence.|When I opened my bag, I realised I had left my wallet at home.|When I opened my bag, I realised I left my wallet at home now.|When I was opening my bag, I had realised I leave my wallet.|Earlier → had left.
            M|In a story, which tense describes the background?|past continuous|past perfect|present perfect|Background → was / were + -ing.
            M|Choose the correct sentence.|Everyone was laughing when I walked in.|Everyone laughed when I was walking in for an hour.|Everyone had laughing when I walked in.|Background + event.
            A|I was reading in bed when I heard a strange noise downstairs.
            A|It was getting dark when we reached the village.
            A|She had left before I arrived.
            A|While we were having lunch in the garden, it started to pour.
            T|Join with 'when': long action + short event.|I / watch TV. The doorbell / ring.|I was watching TV when the doorbell rang.|was + -ing, when + past simple.
            T|Join with 'while'.|She / jog in the park. She / find a wallet.|While she was jogging in the park, she found a wallet.;She found a wallet while she was jogging in the park.|while + past continuous.
            T|Add an earlier reason (past perfect).|He couldn't pay. (forget his card)|He couldn't pay because he had forgotten his card.;He couldn't pay because he'd forgotten his card.|had forgotten.
            T|Make it a background (past continuous).|People hurried home.|People were hurrying home.|were + -ing.
            T|Change the verb in brackets to the right tense.|When I got to the station, my train (already / go).|When I got to the station, my train had already gone.;When I got to the station, my train had already left.|Earlier → had already gone.
            C|I was crossing the road. A car stopped right in front of me.|I was crossing the road when a car stopped right in front of me.;While I was crossing the road, a car stopped right in front of me.|Background + event.
            C|We were sitting in the garden. It started to rain. We hadn't brought umbrellas.|We were sitting in the garden when it started to rain, and we hadn't brought umbrellas.;While we were sitting in the garden, it started to rain. We hadn't brought umbrellas.|Background, event, earlier past.
            C|The fans were cheering. The players came onto the field.|The fans were cheering when the players came onto the field.;When the players came onto the field, the fans were cheering.|Background + event.
            O|Put the story in order.|It was a hot afternoon and I was waiting for a bus.;An old man was standing next to me.;Suddenly he fell to the ground.;I called an ambulance, and luckily it came quickly.|Scene, background, event, what happened next.
            W|Write the start of a story (3 sentences): the background, one event, and one thing that had happened earlier.|It was raining heavily and I was walking home from work. Suddenly, I saw a small dog under a car. Someone had left it there.|20
            W|Write about a time something interrupted you. Use was / were + -ing and the past simple.|I was taking a shower when my phone rang. It was my boss!|10
            F|By the time the fire engine arrived, the neighbours ___ (put) out the fire.|had put;'d put|Earlier → had put.
            X|While I was walking to work, I was seeing an elephant.|While I was walking to work, I saw an elephant.|One short event → past simple.
            M|Choose the correct sentence.|The baby was sleeping, so we spoke quietly.|The baby slept, so we were speaking quietly always.|The baby had sleeping, so we spoke quietly.|Background → was sleeping.
            A|The streets were empty because everyone had gone home.
            """),
        B1Topic("gr-b1-would-past-habits", 13, wouldHabits, "Every summer we would visit our cousins.", """
            F|When I was a child, my grandfather ___ (tell) me stories every night.|would tell;'d tell;used to tell|Repeated action → would + verb.
            F|Every Sunday we ___ (go) to the beach with our cousins.|would go;'d go;used to go|Repeated action → would go.
            F|My mother ___ (not / let) us eat sweets before dinner.|wouldn't let;would not let;didn't use to let;did not use to let|Negative habit → wouldn't let.
            F|We ___ (live) in a small village near Coimbatore.|used to live|State → used to, not would.
            F|After school, we would ___ (play) cricket until it got dark.|play|would + base verb.
            F|My father ___ (have) a big moustache when he was young.|used to have|have (state) → used to.
            F|In the evenings, my aunt would ___ (sing) old film songs.|sing|would + base verb.
            F|Every morning the milkman ___ (ring) his bell at six.|would ring;'d ring;used to ring|Repeated action.
            F|My sister ___ (love) dancing when she was small.|used to love;loved|love is a state → used to / past simple.
            F|On holidays, we would ___ (wake) up late.|wake|would + base verb.
            X|When I was young, I would have long hair.|When I was young, I used to have long hair.;When I was young, I had long hair.|State → used to have.
            X|Every evening my grandmother would to read the newspaper.|Every evening my grandmother would read the newspaper.|would + base verb.
            X|We would lived in a small house.|We used to live in a small house.;We lived in a small house.|State → used to live.
            X|My teacher would being very strict.|My teacher used to be very strict.;My teacher was very strict.|be is a state → used to be.
            X|On Fridays, we would watched a film together.|On Fridays, we would watch a film together.;On Fridays, we used to watch a film together.|would + base verb.
            X|He would know all the answers in class.|He used to know all the answers in class.;He knew all the answers in class.|know is a state → used to / past simple.
            M|Choose the correct sentence.|Every summer we would go to our village.|Every summer we would went to our village.|Every summer we would to go to our village.|would + base verb.
            M|Which sentence can't use 'would'?|I used to be afraid of dogs.|We used to swim in the river.|My dad used to cook on Sundays.|be afraid = state → only used to.
            M|Choose the correct sentence.|My grandmother would make pickles every summer.|My grandmother would made pickles every summer.|My grandmother is used to make pickles every summer.|would + base verb.
            M|'We would play outside all day.' This describes:|a repeated action in the past|a future plan|a polite request|would for past habits.
            M|Choose the correct sentence.|I used to have a red bicycle.|I would have a red bicycle.|I would had a red bicycle.|have (own) → used to.
            A|We would walk to school together every day.
            A|My father would read to us at night.
            A|In winter we would sit around the fire.
            A|She wouldn't eat anything green as a child.
            T|Use 'would' for the repeated action.|Every Diwali, we lit lamps on the roof.|Every Diwali, we would light lamps on the roof.|Repeated action → would + verb.
            T|Use 'would'.|My uncle used to bring us sweets from the city.|My uncle would bring us sweets from the city.|Action → would is also possible.
            T|Correct it: this is a state.|We would have a dog called Tiger.|We used to have a dog called Tiger.;We had a dog called Tiger.|State → used to.
            T|Make it negative with 'would'.|My parents let us stay up late.|My parents wouldn't let us stay up late.;My parents would not let us stay up late.|wouldn't + base verb.
            T|Use 'would' for a school memory.|Our teacher always started class with a song.|Our teacher would always start class with a song.;Our teacher would start class with a song.|would + base verb.
            C|We lived near a lake. Every morning we went swimming.|We used to live near a lake, and every morning we would go swimming.;We used to live near a lake. Every morning we would go swimming.|State → used to; action → would.
            C|My grandfather had a farm. Every weekend he took us there.|My grandfather used to have a farm, and every weekend he would take us there.;My grandfather had a farm. Every weekend he would take us there.|State → used to / had; action → would.
            C|I was shy as a child. I hid behind my mother when guests came.|I used to be shy as a child, and I would hide behind my mother when guests came.;I was shy as a child. I would hide behind my mother when guests came.|be → used to / was; action → would.
            O|Put the memory in order.|When I was ten, we used to live in Shillong.;Every morning, my father would walk me to school.;On the way, he would buy me a hot samosa.;I still remember the smell of those mornings.|Set the scene (used to), repeated actions (would), then now.
            W|Write three sentences about your childhood: one with 'used to' for a state and two with 'would' for repeated actions.|I used to live in a big joint family. Every evening my cousins and I would play hide and seek. My grandmother would tell us stories at night.|20
            W|Write two sentences about something your family would do every festival when you were young.|Every Pongal, we would visit my grandparents' village. My mother would draw a big kolam outside the house.|14
            F|In the rainy season, the roads ___ (flood) every year.|would flood;used to flood|Repeated → would flood.
            X|When I was a student, I would be always late.|When I was a student, I was always late.;When I was a student, I used to be always late.|be → was / used to be.
            M|Choose the correct sentence.|My brother would borrow my clothes without asking.|My brother would borrows my clothes without asking.|My brother would borrowed my clothes without asking.|would + base verb.
            A|We would stay up late on Saturday nights.
            """),
        B1Topic("gr-b1-used-to-would-past", 14, usedWould, "used to, would or the past simple?", """
            F|I ___ (be) very shy, but now I love meeting people.|used to be|A past state, not true now → used to.
            F|I ___ (visit) my aunt in Chennai three times last year.|visited|A number of times → past simple.
            F|We ___ (go) to that café a lot when we were students.|used to go;would go|Repeated past action → used to / would.
            F|She ___ (start) her new job last Monday.|started|One action → past simple.
            F|___ you use to live in Hyderabad?|Did|Question: Did you use to...?
            F|He didn't ___ (like) coffee, but now he drinks it every day.|use to like|Negative: didn't use to.
            F|There ___ (be) a cinema here, but they closed it.|used to be|Past state → used to be.
            F|In 2010 I ___ (move) to Bengaluru.|moved|One action with a date → past simple.
            F|My dad ___ (smoke), but he stopped ten years ago.|used to smoke|Past habit, not now → used to.
            F|When we were kids, we ___ (fight) all the time, but now we're best friends.|used to fight;would fight|Repeated action.
            X|I would be very shy at school.|I used to be very shy at school.;I was very shy at school.|be (state) → used to be.
            X|I used to visit Shimla three times.|I visited Shimla three times.|A number of times → past simple.
            X|Last year I used to start a new job.|Last year I started a new job.|One action → past simple.
            X|Did you used to play cricket?|Did you use to play cricket?|After did → use to.
            X|I didn't used to like vegetables.|I didn't use to like vegetables.;I did not use to like vegetables.|After didn't → use to.
            X|There would be a big tree in front of our house.|There used to be a big tree in front of our house.|A state → used to be.
            M|Choose the correct sentence.|She used to live in Lucknow.|She would live in Lucknow.|She use to live in Lucknow.|State → used to.
            M|Choose the correct sentence.|I went to Kashmir twice in 2022.|I used to go to Kashmir twice in 2022.|I would go to Kashmir twice in 2022.|Number of times → past simple.
            M|Choose the correct question.|Did you use to wear glasses?|Did you used to wear glasses?|Used you to wear glasses?|Did + use to.
            M|'I used to play the guitar.' This means:|I played it in the past, but I don't now.|I play it every day.|I am used to playing it.|used to = not true now.
            M|Which can use 'would' as well as 'used to'?|We used to swim in the lake every morning.|I used to have a beard.|She used to be a nurse.|Repeated action → would is possible.
            A|I used to be afraid of the dark.
            A|Did you use to walk to school?
            A|We didn't use to have a car.
            A|They used to own a small hotel.
            T|Use 'used to'. It's not true now.|I lived in Mysuru as a child. Now I live in Delhi.|I used to live in Mysuru.;I used to live in Mysuru as a child.|Past state → used to.
            T|Make a question.|He used to work at night.|Did he use to work at night?|Did + subject + use to?
            T|Make it negative.|We used to watch a lot of TV.|We didn't use to watch a lot of TV.;We did not use to watch a lot of TV.|didn't use to.
            T|Correct the verb.|I used to go to the gym four times last month.|I went to the gym four times last month.|Number of times → past simple.
            T|Rewrite with 'would' if it's possible.|We used to go fishing on Sundays.|We would go fishing on Sundays.|Repeated action → would.
            C|My grandmother had a big garden. She grew mangoes there.|My grandmother used to have a big garden, and she would grow mangoes there.;My grandmother used to have a big garden where she grew mangoes.;My grandmother used to have a big garden. She used to grow mangoes there.|State → used to; action → would / used to.
            C|I hated maths at school. Now I'm an accountant!|I used to hate maths at school, but now I'm an accountant!;I used to hate maths, but now I'm an accountant!|Not true now → used to.
            C|In 2015 we moved to Goa. We liked it a lot.|In 2015 we moved to Goa, and we liked it a lot.|One action → past simple.
            O|Put the paragraph in order.|My town has changed a lot.;There used to be fields everywhere.;Children would play there after school.;Now there are only flats and shops.|Topic, past state, past habit, now.
            W|Write three sentences comparing your life ten years ago and now. Use used to / didn't use to.|I used to live with my parents. I didn't use to cook. Now I live alone and I cook every day.|18
            W|Write two sentences about one thing you did a number of times last year (past simple) and one old habit (used to).|I flew to Kolkata four times last year. I used to travel by train.|12
            F|There ___ (not / be) any metro in our city ten years ago.|didn't use to be;did not use to be;wasn't;was not|Past state → didn't use to be.
            X|My grandfather would have a scooter.|My grandfather used to have a scooter.;My grandfather had a scooter.|State → used to have.
            M|Choose the correct sentence.|We used to go to the same school.|We would to go to the same school.|We used to going to the same school.|used to + base verb.
            A|There used to be a lake here.
            """),
    )
}
