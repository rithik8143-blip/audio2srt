package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 grammar, phase 1a: the past simple in depth, used to, and the past continuous. */
internal object A2GrammarPast {

    private val regular = rule("past-regular", "Past simple: regular verbs", A2, TENSES,
        "For finished actions in the past, most verbs add -ed.",
        "verb + -ed: work → worked. Spelling: verbs ending in e add -d (live → lived). Consonant + y → -ied (study → studied). One vowel + one consonant, stressed → double the consonant (stop → stopped, plan → planned). The form is the same for every person.",
        listOf("I worked late yesterday.", "She studied in Pune.", "We stopped at a café.", "They lived in Dubai for two years."),
        listOf("I workd late." to "Spelling: worked.", "She studyed English." to "Consonant + y → studied.", "He stoped the car." to "Double the p: stopped."),
        "Telling what happened yesterday, last week, on holiday or at work.",
        "Same form for I, you, he, she, we and they: worked.")

    private val irregular1 = rule("past-irregular-1", "Irregular verbs 1: the most common", A2, TENSES,
        "Many very common verbs don't add -ed. You need to learn their past forms.",
        "be → was/were, go → went, have → had, do → did, make → made, get → got, see → saw, come → came, take → took, give → gave, say → said, eat → ate, drink → drank, buy → bought, find → found.",
        listOf("We went to the beach.", "I had dinner at nine.", "She made a cake.", "They came home late."),
        listOf("We goed to the beach." to "go → went.", "I buyed a shirt." to "buy → bought.", "He taked a photo." to "take → took."),
        "Every story about the past uses these verbs.",
        "Learn them in small groups and say them in sentences: go–went, see–saw, buy–bought.")

    private val irregular2 = rule("past-irregular-2", "Irregular verbs 2: more everyday verbs", A2, TENSES,
        "More irregular past forms you will need every day.",
        "know → knew, think → thought, tell → told, leave → left, meet → met, pay → paid, send → sent, sleep → slept, speak → spoke, write → wrote, read → read (said 'red'), break → broke, lose → lost, sit → sat, stand → stood, run → ran, win → won, forget → forgot, begin → began, bring → brought.",
        listOf("I met her at the station.", "He paid for the tickets.", "We slept for ten hours.", "She wrote a long email."),
        listOf("I thinked about it." to "think → thought.", "She bringed food." to "bring → brought.", "We leaved early." to "leave → left."),
        "Talking about meetings, travel, messages and everyday events.",
        "Group them by sound: think–thought, bring–brought, buy–bought.")

    private val negative = rule("past-negative", "Past simple negatives", A2, QUESTIONS_NEGATIVES,
        "To say something did not happen, use didn't + the base verb.",
        "Subject + didn't (did not) + base verb: I didn't go. She didn't call. The main verb goes back to its base form — never 'didn't went'. For be: wasn't / weren't.",
        listOf("I didn't sleep well.", "She didn't come to work.", "We didn't have time.", "They weren't at home."),
        listOf("I didn't went." to "After didn't → base verb: didn't go.", "She not called me." to "Add didn't: She didn't call me.", "He didn't was there." to "With be: He wasn't there."),
        "Explaining what didn't happen: missed buses, forgotten tasks, cancelled plans.",
        "didn't + BASE verb. The past is already in 'did'.")

    private val questions = rule("past-questions", "Past simple questions", A2, QUESTIONS_NEGATIVES,
        "To ask about the past, use Did + subject + base verb.",
        "Did + subject + base verb: Did you see it? Short answers: Yes, I did. / No, I didn't. For be: Was she...? Were you...?",
        listOf("Did you finish your work?", "Did she call you?", "Were you at the party?", "Yes, I did."),
        listOf("Did you saw it?" to "After did → base verb: Did you see it?", "You went there?" to "In writing, use Did: Did you go there?", "Did she was late?" to "With be: Was she late?"),
        "Asking friends about their weekend, checking work at the office.",
        "Did + subject + BASE verb, then the question mark.")

    private val wh = rule("past-wh", "Wh- questions in the past", A2, QUESTIONS_NEGATIVES,
        "Question words work with did in the past: Where did you go? What did you eat?",
        "Question word + did + subject + base verb: Where did you go? When did it start? With be: Where were you? Why was he late? 'Who' as the subject: Who called? (no did).",
        listOf("Where did you go on holiday?", "What did you buy?", "Why were you late?", "Who told you?"),
        listOf("Where you went?" to "Add did: Where did you go?", "What did she bought?" to "After did → base verb: What did she buy?", "Who did call you?" to "Who as subject: Who called you?"),
        "Asking for details about events: where, when, who, why, how.",
        "Wh- word + did + subject + base verb.")

    private val time = rule("past-time", "Past time expressions", A2, PREPOSITIONS,
        "Words like yesterday, last week and ago show that an action is finished.",
        "yesterday, yesterday morning, last night, last week, last year (no 'the'), two days ago, a month ago, in 2015, in May, on Monday. 'Ago' goes after the time: three years ago.",
        listOf("I saw him last week.", "We moved here two years ago.", "She called yesterday evening.", "They got married in 2018."),
        listOf("I saw him the last week." to "No 'the': last week.", "We moved before two years." to "Use ago: two years ago.", "She called at yesterday." to "No preposition: yesterday."),
        "Saying exactly when something happened.",
        "Number + time + ago: three days ago.")

    private val wasDid = rule("was-or-did", "was/were or did?", A2, TENSES,
        "Use was/were with adjectives, places and nouns. Use did with other verbs.",
        "be: I was tired. Were you at home? It wasn't easy. Other verbs: I didn't sleep. Did you go? Don't mix them: not 'I was go' or 'Did you tired?'.",
        listOf("I was tired, so I didn't go out.", "Were you at work yesterday?", "Did you like the film?", "It wasn't expensive."),
        listOf("I was go to the market." to "Action verb → I went.", "Did you tired?" to "Adjective → Were you tired?", "I didn't happy." to "Adjective → I wasn't happy."),
        "Every conversation about yesterday mixes the two.",
        "Adjective or place → was/were. Action → did.")

    private val usedTo = rule("used-to", "used to", A2, TENSES,
        "'Used to' talks about past habits or situations that are not true now.",
        "used to + base verb: I used to live in Delhi (but I don't now). Negative: didn't use to. Question: Did you use to...? Only for the past — for now, use the present simple: I usually get up at six.",
        listOf("I used to play cricket every day.", "She used to live in a village.", "We didn't use to have a car.", "Did you use to walk to school?"),
        listOf("I use to play cricket." to "Past habit: used to.", "I used to playing cricket." to "used to + base verb: play.", "I am used to get up early now." to "For present habits: I usually get up early."),
        "Comparing your life now and in the past: school days, old homes, old habits.",
        "used to + base verb = 'before, but not now'.")

    private val pastContinuous = rule("past-continuous-a2", "Past continuous", A2, TENSES,
        "The past continuous describes an action in progress at a moment in the past.",
        "was/were + verb-ing: At eight o'clock I was having dinner. They were watching TV. Negative: wasn't/weren't + -ing. Question: Were you sleeping? What were you doing?",
        listOf("At nine I was driving to work.", "They were playing cricket.", "What were you doing at midnight?", "She wasn't listening."),
        listOf("At nine I was drive to work." to "was + -ing: was driving.", "They was playing." to "They → were playing.", "What did you doing?" to "What were you doing?"),
        "Setting the scene in a story: what was happening when something happened.",
        "was/were + -ing = the background action.")

    private val whenWhile = rule("when-while", "Past simple and past continuous: when and while", A2, TENSES,
        "Use the past continuous for a longer background action and the past simple for a short action that interrupts it.",
        "I was cooking (long) when the phone rang (short). While I was walking home, it started to rain. 'While' usually goes with the continuous part; 'when' usually goes with the short action.",
        listOf("I was having a shower when the lights went out.", "While we were eating, my uncle arrived.", "She was sleeping when I called.", "When I saw him, he was waiting for a bus."),
        listOf("I cooked when the phone was ringing." to "Long action → was cooking; short → rang.", "While I walked home, it was starting to rain." to "While I was walking home, it started to rain."),
        "Telling stories and describing accidents, surprises and interruptions.",
        "Long action = was/were + -ing. Short interruption = past simple.")

    val rules = listOf(regular, irregular1, irregular2, negative, questions, wh, time, wasDid, usedTo, pastContinuous, whenWhile)

    val topics = listOf(
        A2Topic("gr-a2-past-regular", 11, regular, "work → worked, study → studied, stop → stopped", """
            F|We ___ (watch) a film last night.|watched|Regular verb + -ed.
            F|She ___ (live) in Mumbai for five years.|lived|Ends in e → add -d.
            F|I ___ (study) until midnight.|studied|Consonant + y → -ied.
            F|The bus ___ (stop) suddenly.|stopped|One vowel + one consonant → double it.
            F|They ___ (plan) the trip together.|planned|Double the n.
            F|He ___ (play) football after school.|played|Vowel + y → just add -ed.
            F|My mother ___ (cook) biryani on Sunday.|cooked|Regular verb + -ed.
            F|We ___ (arrive) at ten o'clock.|arrived|Ends in e → add -d.
            F|I ___ (try) to call you.|tried|Consonant + y → -ied.
            F|The baby ___ (cry) all night.|cried|Consonant + y → -ied.
            F|She ___ (open) the window.|opened|Unstressed last syllable → don't double: opened.
            F|The film ___ (start) at seven.|started|Regular verb + -ed.
            X|I workd at a bank last year.|I worked at a bank last year.|Spelling: worked.
            X|She studyed medicine.|She studied medicine.|Consonant + y → studied.
            X|We stoped at the station.|We stopped at the station.|Double the p.
            X|He play cricket yesterday.|He played cricket yesterday.|Past time → played.
            X|They planed a party.|They planned a party.|Double the n.
            X|I enjoied the trip.|I enjoyed the trip.|Vowel + y → enjoyed.
            X|Yesterday she visit her aunt.|Yesterday she visited her aunt.|Past time → visited.
            M|Choose the correct past form of 'carry'.|carried|carryed|carred|Consonant + y → -ied.
            M|Choose the correct past form of 'drop'.|dropped|droped|dropt|Double the p.
            M|Choose the correct past form of 'stay'.|stayed|staid|stayied|Vowel + y → -ed.
            M|Choose the correct sentence.|We walked to the temple.|We walk to the temple yesterday.|We walking to the temple yesterday.|Past → walked.
            M|Choose the correct sentence.|I liked the food.|I likeed the food.|I liket the food.|Ends in e → add -d.
            A|We visited our grandparents last Sunday.
            A|She finished her homework at nine.
            A|The children played in the garden.
            A|I called my brother yesterday.
            T|Change to the past.|I work in an office.|I worked in an office.|Regular verb + -ed.
            T|Change to the past.|She dances very well.|She danced very well.|Ends in e → add -d.
            T|Change to the past.|They carry heavy bags.|They carried heavy bags.|y → ied.
            T|Change to the past.|We wait for the bus.|We waited for the bus.|Regular verb + -ed.
            T|Change to the past.|He stops at the shop.|He stopped at the shop.|Double the p.
            W|Write three sentences about what you did yesterday. Use regular verbs (worked, watched, cooked...).|Yesterday I worked until five. In the evening I cooked dinner. Then I watched a film with my sister.|15
        """),
        A2Topic("gr-a2-past-irregular1", 12, irregular1, "go–went, have–had, see–saw, buy–bought", """
            F|We ___ (go) to Ooty last summer.|went|go → went.
            F|I ___ (have) a headache yesterday.|had|have → had.
            F|She ___ (make) tea for everyone.|made|make → made.
            F|They ___ (see) an elephant in the forest.|saw|see → saw.
            F|He ___ (come) home very late.|came|come → came.
            F|I ___ (buy) a new phone last week.|bought|buy → bought.
            F|We ___ (eat) dosa for breakfast.|ate|eat → ate.
            F|My father ___ (give) me some money.|gave|give → gave.
            F|She ___ (take) a lot of photos.|took|take → took.
            F|I ___ (get) up at six this morning.|got|get → got.
            F|He ___ (say) 'thank you' and left.|said|say → said.
            F|We ___ (find) a nice restaurant.|found|find → found.
            F|They ___ (drink) coconut water on the beach.|drank|drink → drank.
            F|I ___ (do) my homework after dinner.|did|do → did.
            X|We goed to the cinema.|We went to the cinema.|go → went.
            X|She buyed a dress.|She bought a dress.|buy → bought.
            X|I seed him at the market.|I saw him at the market.|see → saw.
            X|He taked my pen.|He took my pen.|take → took.
            X|They eated all the sweets.|They ate all the sweets.|eat → ate.
            X|My mother maked lunch.|My mother made lunch.|make → made.
            X|I finded my keys.|I found my keys.|find → found.
            X|She comed late.|She came late.|come → came.
            M|What is the past of 'give'?|gave|gived|given|give → gave.
            M|What is the past of 'get'?|got|getted|gat|get → got.
            M|What is the past of 'say'?|said|sayed|sayd|say → said.
            M|Choose the correct sentence.|We had a great time.|We haved a great time.|We has a great time.|have → had.
            A|We went to the beach last weekend.
            A|My uncle gave me a watch.
            A|I bought some fruit at the market.
            T|Change to the past.|I go to the gym.|I went to the gym.|go → went.
            T|Change to the past.|She has breakfast at eight.|She had breakfast at eight.|have → had.
            T|Change to the past.|We see our friends on Sunday.|We saw our friends on Sunday.|see → saw.
            T|Change to the past.|They take the train.|They took the train.|take → took.
            W|Write three sentences about your last holiday or trip. Use went, saw, ate, bought or had.|Last year we went to Kerala. We saw the backwaters and ate a lot of fish. I bought some spices for my mother.|15
        """),
        A2Topic("gr-a2-past-irregular2", 13, irregular2, "think–thought, meet–met, pay–paid, write–wrote", """
            F|I ___ (meet) my old teacher yesterday.|met|meet → met.
            F|She ___ (pay) for dinner.|paid|pay → paid.
            F|We ___ (leave) home at seven.|left|leave → left.
            F|He ___ (send) me a message.|sent|send → sent.
            F|I ___ (sleep) badly last night.|slept|sleep → slept.
            F|She ___ (write) a letter to her grandmother.|wrote|write → wrote.
            F|They ___ (speak) to the manager.|spoke|speak → spoke.
            F|I ___ (think) it was a good idea.|thought|think → thought.
            F|He ___ (tell) me a funny story.|told|tell → told.
            F|Our team ___ (win) the match!|won|win → won.
            F|I ___ (lose) my wallet on the bus.|lost|lose → lost.
            F|The film ___ (begin) at six.|began|begin → began.
            F|She ___ (bring) sweets for everyone.|brought|bring → brought.
            F|I ___ (forget) my umbrella.|forgot|forget → forgot.
            X|I thinked about you.|I thought about you.|think → thought.
            X|We leaved early.|We left early.|leave → left.
            X|She bringed her sister.|She brought her sister.|bring → brought.
            X|He payed the bill.|He paid the bill.|pay → paid.
            X|I sended the email.|I sent the email.|send → sent.
            X|They winned the game.|They won the game.|win → won.
            X|She speaked very slowly.|She spoke very slowly.|speak → spoke.
            X|I knowed the answer.|I knew the answer.|know → knew.
            M|What is the past of 'sit'?|sat|sitted|seat|sit → sat.
            M|What is the past of 'stand'?|stood|standed|stand|stand → stood.
            M|What is the past of 'run'?|ran|runned|run|run → ran.
            M|What is the past of 'read'?|read|readed|red|The spelling stays 'read' (said 'red').
            M|Choose the correct sentence.|He broke his arm.|He breaked his arm.|He broken his arm.|break → broke.
            A|I met my friends at the cafe.
            A|She told me the news.
            A|We left the party at midnight.
            T|Change to the past.|I sleep for eight hours.|I slept for eight hours.|sleep → slept.
            T|Change to the past.|He writes stories.|He wrote stories.|write → wrote.
            T|Change to the past.|We pay by card.|We paid by card.|pay → paid.
            W|Write three sentences about a busy day at work or college. Use met, sent, thought, left or told.|Last Monday I met a new client. I sent him a long email after the meeting. I left the office at eight.|15
        """),
        A2Topic("gr-a2-past-negative", 14, negative, "I didn't go, she didn't call, we weren't there", """
            F|I ___ (not / go) to work yesterday.|didn't go;did not go|didn't + base verb.
            F|She ___ (not / call) me last night.|didn't call;did not call|didn't + base verb.
            F|We ___ (not / have) breakfast.|didn't have;did not have|didn't + base verb.
            F|They ___ (not / see) the sign.|didn't see;did not see|didn't + base verb.
            F|He ___ (not / like) the food.|didn't like;did not like|didn't + base verb.
            F|I ___ (not / understand) the question.|didn't understand;did not understand|didn't + base verb.
            F|The shop ___ open on Sunday.|wasn't;was not|be → wasn't.
            F|My friends ___ at the party.|weren't;were not|Plural be → weren't.
            F|I ___ (not / sleep) well.|didn't sleep;did not sleep|didn't + base verb.
            F|It ___ (not / rain) yesterday.|didn't rain;did not rain|didn't + base verb.
            X|I didn't went to school.|I didn't go to school.;I did not go to school.|After didn't → base verb.
            X|She didn't called me.|She didn't call me.;She did not call me.|After didn't → base verb.
            X|We not saw the film.|We didn't see the film.;We did not see the film.|Add didn't + base verb.
            X|He didn't was at home.|He wasn't at home.;He was not at home.|With be → wasn't.
            X|They didn't bought anything.|They didn't buy anything.;They did not buy anything.|After didn't → base verb.
            X|I don't go to work yesterday.|I didn't go to work yesterday.;I did not go to work yesterday.|Past → didn't.
            X|It wasn't rain last night.|It didn't rain last night.;It did not rain last night.|Action verb → didn't.
            M|Choose the correct sentence.|I didn't eat lunch.|I didn't ate lunch.|I not ate lunch.|didn't + base verb.
            M|Choose the correct sentence.|The hotel wasn't clean.|The hotel didn't clean.|The hotel didn't was clean.|Adjective → wasn't.
            M|Choose the correct sentence.|We didn't know the way.|We didn't knew the way.|We don't knew the way.|didn't + base verb.
            A|I didn't hear the alarm.
            A|She didn't come to the meeting.
            A|We weren't ready on time.
            T|Make it negative.|I finished the report.|I didn't finish the report.;I did not finish the report.|didn't + base verb.
            T|Make it negative.|She went to the market.|She didn't go to the market.;She did not go to the market.|went → didn't go.
            T|Make it negative.|They bought a car.|They didn't buy a car.;They did not buy a car.|bought → didn't buy.
            T|Make it negative.|He was angry.|He wasn't angry.;He was not angry.|was → wasn't.
            T|Make it negative.|We had time.|We didn't have time.;We did not have time.|had → didn't have.
            T|Make it negative.|The children were tired.|The children weren't tired.;The children were not tired.|were → weren't.
            W|Write three things you didn't do last weekend.|Last weekend I didn't go to work. I didn't cook. I didn't check my emails.|12
        """),
        A2Topic("gr-a2-past-questions", 15, questions, "Did you...? Yes, I did. No, I didn't.", """
            F|___ you see the match last night?|Did|Past question → Did.
            F|Did she ___ (call) you?|call|After did → base verb.
            F|___ you at home yesterday?|Were|be with you → Were.
            F|___ the film good?|Was|be with it → Was.
            F|'Did you like it?' — 'Yes, I ___.'|did|Short answer: Yes, I did.
            F|'Did they come?' — 'No, they ___.'|didn't|Short answer: No, they didn't.
            F|Did your brother ___ (pass) the exam?|pass|After did → base verb.
            F|'Was it expensive?' — 'No, it ___.'|wasn't|Short answer with be.
            X|Did you saw my keys?|Did you see my keys?|After did → base verb.
            X|Did she was at work?|Was she at work?|With be → Was she...?
            X|Did they went to Goa?|Did they go to Goa?|After did → base verb.
            X|You finished the work?|Did you finish the work?|Add Did.
            X|Was you tired?|Were you tired?|You → were.
            X|Did he liked the gift?|Did he like the gift?|After did → base verb.
            M|'Did you have a good time?' — 'Yes, ___.'|I did|I had|I do|Short answer: Yes, I did.
            M|Choose the correct question.|Did your parents enjoy the trip?|Did your parents enjoyed the trip?|Your parents did enjoy the trip?|Did + subject + base verb.
            M|Choose the correct question.|Were the shops open?|Did the shops open were?|Was the shops open?|Plural be → Were.
            M|'Were you late?' — 'No, I ___.'|wasn't|didn't|weren't|I → wasn't.
            A|Did you sleep well last night?
            A|Was the train on time?
            A|Did your sister call you?
            T|Make a question.|You met Ravi.|Did you meet Ravi?|Did + you + base verb.
            T|Make a question.|She bought a new bag.|Did she buy a new bag?|bought → Did she buy.
            T|Make a question.|They were at the beach.|Were they at the beach?|Be first.
            T|Make a question.|He took the bus.|Did he take the bus?|took → Did he take.
            T|Make a question.|The meeting was long.|Was the meeting long?|Be first.
            T|Make a question.|Your friends came to the party.|Did your friends come to the party?|came → Did...come.
            W|Write three questions to ask a friend about their weekend.|Did you go out on Saturday? Was the weather nice? Did you see any films?|12
        """),
        A2Topic("gr-a2-past-wh", 16, wh, "Where did you go? What did you eat? Who called?", """
            F|Where ___ you go on holiday?|did|Wh- + did + subject + base verb.
            F|What did you ___ (buy) at the market?|buy|After did → base verb.
            F|When did the film ___ (start)?|start|After did → base verb.
            F|Why ___ you late this morning?|were|be → were.
            F|Who ___ (tell) you about the party?|told|Who as subject → past form, no did.
            F|How did you ___ (get) home?|get|After did → base verb.
            F|What time ___ you wake up?|did|What time + did.
            F|Where ___ your keys? I couldn't find them.|were|Plural be → were.
            X|Where you went yesterday?|Where did you go yesterday?|Add did; base verb.
            X|What did she said?|What did she say?|After did → base verb.
            X|Why you were angry?|Why were you angry?|Be before the subject.
            X|Who did break the window?|Who broke the window?|Who as subject → no did.
            X|How much did it costed?|How much did it cost?|After did → base verb.
            X|When you arrived?|When did you arrive?|Add did.
            M|Choose the correct question.|What did you have for dinner?|What you had for dinner?|What did you had for dinner?|What + did + subject + base verb.
            M|Choose the correct question.|Who called you?|Who did called you?|Who did you called?|Who as subject.
            M|Choose the correct question.|How was your trip?|How did your trip?|How your trip was?|be → How was...?
            A|Where did you buy that shirt?
            A|What did the doctor say?
            A|Why did you leave early?
            T|Ask about the place.|She studied in Delhi.|Where did she study?|Place → where.
            T|Ask about the time.|The train arrived at nine.|When did the train arrive?;What time did the train arrive?|Time → when.
            T|Ask about the thing.|They ate pizza.|What did they eat?|Thing → what.
            T|Ask about the reason.|He was sad because he lost his job.|Why was he sad?|Reason → why.
            T|Ask about the person (subject).|Anita won the prize.|Who won the prize?|Subject → who, no did.
            W|Write three wh- questions to ask a friend who just came back from a trip.|Where did you go? What did you see? How did you travel?|10
        """),
        A2Topic("gr-a2-past-time", 17, time, "yesterday, last week, two days ago, in 2019", """
            F|I saw her two days ___.|ago|Time + ago.
            F|We went to Goa ___ year.|last|last year (no 'the').
            F|She called me ___ morning.|yesterday|yesterday morning.
            F|They got married ___ 2015.|in|Years → in.
            F|I started this job three months ___.|ago|Time + ago.
            F|We met ___ Monday.|on|Days → on.
            F|He moved to Pune ___ week.|last|last week.
            F|I visited my aunt ___ May.|in|Months → in.
            X|I met him before two days.|I met him two days ago.|Use ago.
            X|We went there the last week.|We went there last week.|No 'the'.
            X|She called at yesterday.|She called yesterday.|No preposition with yesterday.
            X|They arrived ago one hour.|They arrived one hour ago.|ago comes after the time.
            X|I bought it on last month.|I bought it last month.|No preposition with last.
            X|He left in Tuesday.|He left on Tuesday.|Days → on.
            M|Choose the correct sentence.|I finished school five years ago.|I finished school before five years.|I finished school ago five years.|Time + ago.
            M|Choose the correct sentence.|We saw the film last night.|We saw the film at last night.|We saw the film in last night.|No preposition.
            M|Which word shows a finished time?|yesterday|tomorrow|now|yesterday = past.
            A|My grandfather died ten years ago.
            A|We moved to this flat last year.
            A|I saw her on Friday evening.
            T|Rewrite with 'ago'.|I met him in 2023. It's 2026 now.|I met him three years ago.|Number + years + ago.
            T|Rewrite with 'last'.|I saw her the week before this week.|I saw her last week.|last week.
            W|Write three sentences about your life with ago, last and in.|I finished college four years ago. Last year I started a new job. I moved to Hyderabad in 2024.|15
        """),
        A2Topic("gr-a2-was-did", 18, wasDid, "I was tired / I didn't go — don't mix them", """
            F|I ___ very tired yesterday.|was|Adjective → was.
            F|We ___ go out because it was raining.|didn't;did not|Action verb → didn't.
            F|___ you at the office on Monday?|Were|Place → Were you...?
            F|___ you enjoy the party?|Did|Action verb → Did.
            F|The food ___ very good.|was|Adjective → was.
            F|She ___ like the hotel.|didn't;did not|Action verb → didn't.
            F|___ the shops closed?|Were|Adjective, plural → Were.
            F|I ___ hungry, so I didn't eat.|wasn't;was not|Adjective → wasn't.
            X|I was go to the bank.|I went to the bank.|Action → went.
            X|Did you tired?|Were you tired?|Adjective → were.
            X|She didn't happy with the result.|She wasn't happy with the result.;She was not happy with the result.|Adjective → wasn't.
            X|Were you see the news?|Did you see the news?|Action → did.
            X|We weren't go to work.|We didn't go to work.;We did not go to work.|Action → didn't.
            X|Was he call you?|Did he call you?|Action → did.
            M|Choose the correct sentence.|Were you nervous?|Did you nervous?|Was you nervous?|Adjective → were.
            M|Choose the correct sentence.|I didn't understand.|I wasn't understand.|I didn't understood.|Action → didn't + base verb.
            M|Choose the correct sentence.|The test wasn't difficult.|The test didn't difficult.|The test didn't was difficult.|Adjective → wasn't.
            A|Were you at home last night?
            A|I was busy, so I didn't call.
            T|Make a question.|You were sick.|Were you sick?|Be first.
            T|Make a question.|You saw the accident.|Did you see the accident?|Did + base verb.
            T|Make it negative.|The room was clean.|The room wasn't clean.;The room was not clean.|was → wasn't.
            T|Make it negative.|She enjoyed the film.|She didn't enjoy the film.;She did not enjoy the film.|didn't + base verb.
            W|Write two sentences about yesterday: one with was/were and one with didn't.|I was very busy yesterday. I didn't have time for lunch.|10
        """),
        A2Topic("gr-a2-used-to", 19, usedTo, "I used to live in a village (but now I don't)", """
            F|I ___ live in a village, but now I live in Hyderabad.|used to|Past situation → used to.
            F|She used to ___ (play) the violin.|play|used to + base verb.
            F|We ___ (not / have) a TV when I was a child.|didn't use to have;did not use to have|Negative → didn't use to.
            F|Did you ___ walk to school?|use to|Question → Did you use to...?
            F|My father used to ___ (smoke), but he stopped.|smoke|used to + base verb.
            F|There ___ be a cinema here. Now it's a mall.|used to|Past situation → used to.
            F|I ___ like vegetables, but now I love them. (negative)|didn't use to;did not use to|Negative → didn't use to.
            X|I use to play cricket every day as a boy.|I used to play cricket every day as a boy.|Past → used to.
            X|She used to living in Mumbai.|She used to live in Mumbai.|used to + base verb.
            X|Did you used to have long hair?|Did you use to have long hair?|After did → use to.
            X|I didn't used to like tea.|I didn't use to like tea.;I did not use to like tea.|After didn't → use to.
            X|We used to went to the beach.|We used to go to the beach.|used to + base verb.
            M|Which sentence is about a past habit?|I used to walk to school.|I walk to school.|I am walking to school.|used to = past habit.
            M|Choose the correct question.|Did you use to have a bike?|Did you used to have a bike?|Used you to have a bike?|Did + use to.
            M|'I used to work at a bank.' This means:|I worked at a bank before, but not now.|I work at a bank now.|I will work at a bank.|used to = not now.
            A|We used to visit our grandparents every summer.
            A|I didn't use to drink coffee.
            A|Did you use to play outside?
            T|Rewrite with 'used to'.|I played football every day as a child. I don't now.|I used to play football every day as a child.|Past habit → used to.
            T|Rewrite with 'used to'.|She lived in Delhi before. Now she lives in Pune.|She used to live in Delhi.|Past situation → used to.
            T|Make it negative.|I used to eat meat.|I didn't use to eat meat.;I did not use to eat meat.|didn't use to.
            W|Write three sentences about how your life was when you were a child. Use used to.|When I was a child, I used to live in a small village. I used to play outside every evening. I didn't use to watch much TV.|15
        """),
        A2Topic("gr-a2-past-continuous", 20, pastContinuous, "At eight I was having dinner", """
            F|At nine o'clock I ___ (watch) TV.|was watching|I → was + -ing.
            F|They ___ (play) cricket when it started to rain.|were playing|They → were + -ing.
            F|What ___ you doing at midnight?|were|What were you doing?
            F|She ___ (not / listen) to the teacher.|wasn't listening;was not listening|Negative → wasn't + -ing.
            F|We ___ (wait) for the bus at seven.|were waiting|We → were + -ing.
            F|The baby ___ (sleep) when I got home.|was sleeping|It → was + -ing.
            F|___ it raining when you left?|Was|It → Was it...?
            F|My parents ___ (have) dinner at eight.|were having|Plural → were + -ing.
            X|At ten I was drive to work.|At ten I was driving to work.|was + -ing.
            X|They was talking loudly.|They were talking loudly.|They → were.
            X|What did you doing at eight?|What were you doing at eight?|Past continuous question: were you doing.
            X|She were reading a book.|She was reading a book.|She → was.
            X|I was sit in the garden.|I was sitting in the garden.|was + -ing; double the t.
            X|We wasn't working yesterday afternoon.|We weren't working yesterday afternoon.;We were not working yesterday afternoon.|We → weren't.
            M|Choose the correct sentence.|At six we were having tea.|At six we had tea having.|At six we was having tea.|We → were + -ing.
            M|Choose the correct question.|Were you sleeping when I called?|Did you sleeping when I called?|Was you sleeping when I called?|Were + you + -ing.
            M|Choose the correct sentence.|The sun was shining.|The sun was shine.|The sun were shining.|It → was + -ing.
            A|What were you doing at eight o'clock?
            A|I was cooking dinner at seven.
            A|The children were playing in the park.
            T|Change to the past continuous.|I am reading a book.|I was reading a book.|am → was.
            T|Change to the past continuous.|They are working.|They were working.|are → were.
            T|Make a question.|She was studying.|Was she studying?|Be first.
            W|What were you doing at these times yesterday: 8 am, 1 pm and 9 pm? Write three sentences.|At 8 am I was having breakfast. At 1 pm I was working at my desk. At 9 pm I was watching a film.|15
        """),
        A2Topic("gr-a2-when-while", 21, whenWhile, "I was cooking when the phone rang", """
            F|I was cooking when the phone ___ (ring).|rang|Short interruption → past simple.
            F|While we ___ (walk) home, it started to rain.|were walking|Long background → past continuous.
            F|She ___ (sleep) when the earthquake happened.|was sleeping|Long background → was + -ing.
            F|When I arrived, they ___ (have) lunch.|were having|Background → were + -ing.
            F|He fell while he ___ (run) for the bus.|was running|Background → was + -ing.
            F|I ___ (see) an accident while I was driving to work.|saw|Short event → past simple.
            F|The lights went out while I ___ (study).|was studying|Background → was + -ing.
            F|We were watching TV when someone ___ (knock) on the door.|knocked|Short interruption → past simple.
            X|I cooked when the phone was ringing.|I was cooking when the phone rang.|Long → was cooking; short → rang.
            X|While I walked home, I was seeing a snake.|While I was walking home, I saw a snake.|Long → was walking; short → saw.
            X|She was having a shower when the doorbell was ringing.|She was having a shower when the doorbell rang.|Short interruption → rang.
            X|When he was arriving, we were eating.|When he arrived, we were eating.|Short → arrived.
            M|Choose the correct sentence.|I was reading when the lights went out.|I read when the lights were going out.|I was read when the lights went out.|Long → was reading; short → went out.
            M|Choose the correct sentence.|While we were sleeping, a cat came in.|While we slept, a cat was coming in.|While we were sleep, a cat came in.|While + was/were + -ing.
            M|In 'I was driving when I saw the deer', which action is longer?|driving|seeing the deer|Both are the same.|was + -ing = the longer action.
            A|I was having breakfast when you called.
            A|While she was shopping, she met an old friend.
            C|I was walking in the park. I found a wallet.|I was walking in the park when I found a wallet.;While I was walking in the park, I found a wallet.;I found a wallet while I was walking in the park.|Long action + when + short action.
            C|We were watching a film. The power went off.|We were watching a film when the power went off.;While we were watching a film, the power went off.;The power went off while we were watching a film.|Long action + when + short action.
            C|She was cooking. She burned her hand.|She was cooking when she burned her hand.;She burned her hand while she was cooking.;While she was cooking, she burned her hand.|Long action + when + short action.
            T|Join with 'while'.|I was waiting for the bus. It started to rain.|While I was waiting for the bus, it started to rain.;It started to rain while I was waiting for the bus.|While + long action.
            W|Write a short story (3 sentences) about a surprise. Use when or while.|Last night I was watching TV with my family. While we were watching a film, someone knocked on the door. It was my cousin from Dubai!|20
        """),
    )
}
