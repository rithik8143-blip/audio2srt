package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section C (syllabus 15–20): the future continuous, predictions, timetables, be about to, time clauses and choosing a future form. */
internal object B1GrammarFuture {

    private val futureContinuous = rule("b1-future-continuous", "Future continuous: I'll be working", B1, TENSES,
        "Use will be + -ing for an action that will be in progress at a time in the future.",
        """
        will be + -ing: This time tomorrow I'll be flying to Delhi. At 8 p.m. we'll be having dinner.
        Negative: I won't be working on Saturday. Question: Will you be using the car tonight?
        Typical time phrases: this time tomorrow / next week, at 10 o'clock tonight, all day tomorrow.
        'Will you be using...?' is also a polite way to ask about someone's plans before you ask for something.
        Compare: At 8 I'll have dinner (I'll start then). At 8 I'll be having dinner (I'll be in the middle of it).
        """,
        listOf("This time next week I'll be lying on a beach in Goa.", "Don't call at nine — I'll be driving.", "Will you be using your laptop this evening?", "We won't be staying long."),
        listOf("This time tomorrow I will fly to London." to "In progress at that time → I will be flying.",
            "At 10 tonight I'll being sleeping." to "will be + -ing: I'll be sleeping.",
            "Will you be use the car tomorrow?" to "will be + -ing: Will you be using the car?"),
        "Arranging calls and meetings, explaining when you are busy, asking politely about plans.",
        "Imagine a photo of that future moment: what will you be doing in it? → will be + -ing.")

    private val predictions = rule("b1-will-predictions", "will for predictions: probably, definitely, I doubt", B1, TENSES,
        "Use will to predict the future from your opinion, and add words to show how sure you are.",
        """
        Very sure: will definitely / certainly: It will definitely rain today.
        Quite sure: will probably: She'll probably be late.
        Not sure: I think ... will / I don't think ... will / I doubt (that) ... will.
        Word order: will + definitely / probably (positive). definitely / probably + won't (negative): He probably won't come.
        Say 'I don't think she'll come', not 'I think she won't come' (both are possible, the first is much more natural).
        Compare: going to for predictions from evidence you can see now: Look at those clouds. It's going to rain.
        """,
        listOf("India will probably win the match.", "I don't think prices will go down.", "She definitely won't forget your birthday.", "I doubt the shop will be open on Sunday."),
        listOf("He will come probably." to "will + probably + verb: He will probably come.",
            "She won't definitely agree." to "Negative: She definitely won't agree.",
            "I think it won't rain." to "More natural: I don't think it will rain."),
        "Talking about sport, weather, work, exams, the future of your city or technology.",
        "will probably / definitely + verb. probably / definitely won't + verb.")

    private val timetables = rule("b1-present-simple-timetables", "Present simple for timetables and schedules", B1, TENSES,
        "For future events on a timetable or a fixed schedule (trains, flights, classes, films, shops), use the present simple.",
        """
        The train leaves at 6.40 tomorrow morning. My flight lands at 11.
        The course starts on 3 March. The shop opens at ten on Sunday.
        Questions: What time does the film start? When does the bus get to Mysuru?
        Personal plans use the present continuous or going to: I'm meeting Raj at six. (Not on a timetable.)
        """,
        listOf("The match starts at 7.30 this evening.", "What time does your train leave?", "The bank closes early on Saturday.", "Our yoga class begins next Monday."),
        listOf("The train is going to leave at 6.40." to "Timetable → The train leaves at 6.40.",
            "What time the film starts?" to "Question: What time does the film start?",
            "I meet my friends at six tonight." to "A personal arrangement → I'm meeting my friends at six."),
        "Travel, opening hours, classes, TV programmes and events.",
        "If it's printed in a timetable or schedule → present simple.")

    private val aboutTo = rule("b1-be-about-to", "be about to", B1, TENSES,
        "be about to + verb = something will happen very soon, in the next moments.",
        """
        The film is about to start. Turn off your phone. I was about to call you! (= I was going to call you right then.)
        Negative: I'm not about to give up. (= I won't give up; I have no intention.)
        Don't add a time phrase like 'tomorrow' or 'next week': it already means 'very soon'.
        be about to + base verb (not -ing): She's about to leave (not: about to leaving).
        """,
        listOf("Hurry up! The bus is about to leave.", "I was about to go to bed when you called.", "The shop is about to close.", "We're about to have dinner. Can I call you back?"),
        listOf("The meeting is about to starting." to "about to + base verb: about to start.",
            "I'm about to leave next month." to "No time phrase — it means very soon. Say: I'm going to leave next month.",
            "She about to cry." to "Don't forget be: She's about to cry."),
        "Saying something is going to happen right now: transport, meetings, cooking, phone calls.",
        "be (am / is / are / was / were) + about to + base verb.")

    private val timeClausesPerfect = rule("b1-time-clauses-perfect", "Time clauses with the present perfect: when I've finished", B1, TENSES,
        "After when, after, as soon as, until and once, use the present perfect to show that one future action will be finished before the next.",
        """
        I'll call you when I've finished work. (First I finish, then I call.)
        You can't go out until you've done your homework.
        As soon as I've saved enough money, I'll buy a bike.
        Don't use will after these words: When I'll finish → When I've finished / When I finish.
        The present simple is also fine when the meaning is clear: I'll call you when I get home.
        """,
        listOf("I'll send you the photos when I've uploaded them.", "Don't leave until you've signed the form.", "Once you've read the book, give it back to me.", "As soon as she has passed her test, she'll buy a car."),
        listOf("I'll call you when I'll have finished." to "No will after when: when I've finished.",
            "You can't watch TV until you will do your homework." to "until + present perfect / present: until you've done your homework.",
            "After I finished this course, I'll look for a job." to "Future meaning → After I've finished this course."),
        "Promises, instructions and plans: what happens after something is complete.",
        "when / after / as soon as / until / once + I've done (not: I'll do).")

    private val chooseFuture = rule("b1-choose-future", "Future forms: choosing the right one", B1, TENSES,
        "English has several ways to talk about the future. The choice depends on what kind of future it is.",
        """
        Fixed arrangement with people, time, place → present continuous: I'm seeing the dentist on Friday.
        Plan or intention → going to: I'm going to learn to swim this year.
        Evidence now → going to: Look at the sky. It's going to rain.
        Instant decision, offer, promise → will: I'll carry that for you. I'll call you tonight, I promise.
        Opinion / prediction → will (probably): I think you'll love the film.
        Timetable → present simple: The train leaves at 7.
        In progress at a future time → will be + -ing: At 7 I'll be travelling.
        """,
        listOf("I'm meeting my manager at three.", "We're going to paint the house next month.", "The phone's ringing — I'll get it!", "The concert starts at eight."),
        listOf("I will meet Ravi at the station at six; we arranged it yesterday." to "Fixed arrangement → I'm meeting Ravi at six.",
            "A: The phone's ringing. B: I'm going to answer it." to "Instant decision → I'll answer it.",
            "Look at that car! It will crash!" to "Evidence now → It's going to crash!"),
        "Making plans, arrangements, offers, promises and predictions in daily life and at work.",
        "Ask: is it arranged, planned, decided now, a prediction, a timetable or in progress?")

    val rules = listOf(futureContinuous, predictions, timetables, aboutTo, timeClausesPerfect, chooseFuture)

    val topics = listOf(
        B1Topic("gr-b1-future-continuous", 15, futureContinuous, "This time tomorrow I'll be flying to Delhi.", """
            F|This time tomorrow I ___ (fly) to Kolkata.|will be flying;'ll be flying|In progress then → will be + -ing.
            F|Don't phone at seven. We ___ (have) dinner.|will be having;'ll be having|In progress → will be having.
            F|___ you be using the car this evening?|Will|Polite question about plans.
            F|At this time next week, she ___ (lie) on a beach in Kerala.|will be lying;'ll be lying|lie → lying.
            F|I ___ (not / work) on Saturday, so let's meet then.|won't be working;will not be working|Negative: won't be + -ing.
            F|By eight o'clock the guests will be ___ (arrive).|arriving|will be + -ing.
            F|In ten years, most people ___ (drive) electric cars.|will be driving;'ll be driving|In progress at a future time → will be driving.
            F|Will you be ___ (go) past the post office? Can you post this?|going|Polite request about plans.
            F|Good luck tomorrow! I ___ (think) of you.|will be thinking;'ll be thinking|In progress during the event.
            F|At midnight we ___ (still / travel).|will still be travelling;'ll still be travelling;will still be traveling|still → will still be + -ing.
            X|This time tomorrow I will sit in the exam hall.|This time tomorrow I will be sitting in the exam hall.;This time tomorrow I'll be sitting in the exam hall.|In progress → will be sitting.
            X|At 10 tonight I'll being sleeping.|At 10 tonight I'll be sleeping.;At 10 tonight I will be sleeping.|will be + -ing.
            X|Will you be use your phone during the meeting?|Will you be using your phone during the meeting?|will be + -ing.
            X|Next Monday at nine, I'll be start my new job.|Next Monday at nine, I'll be starting my new job.;Next Monday at nine, I will be starting my new job.|be + -ing.
            X|We won't working tomorrow; it's a holiday.|We won't be working tomorrow; it's a holiday.;We will not be working tomorrow; it's a holiday.|won't + be + -ing.
            X|Don't come at six. I will be cook then.|Don't come at six. I will be cooking then.;Don't come at six. I'll be cooking then.|will be + -ing.
            M|Choose the correct sentence.|At 9 a.m. tomorrow I'll be giving a presentation.|At 9 a.m. tomorrow I'm be giving a presentation.|At 9 a.m. tomorrow I'll giving a presentation.|will be + -ing.
            M|Which is a polite question about someone's plans?|Will you be using the printer this afternoon?|Will you use the printer, yes?|Do you be using the printer?|Will you be + -ing? is polite.
            M|'At 8 I'll be having dinner.' This means:|I'll be in the middle of dinner at 8.|I'll start dinner at 8.|I had dinner at 8.|In progress at that time.
            M|Choose the correct negative.|She won't be coming to the party.|She will be not coming to the party.|She won't being come to the party.|won't be + -ing.
            M|Choose the correct question.|What will you be doing at this time next year?|What will you doing at this time next year?|What you will be doing at this time next year?|What + will + you + be + -ing?
            A|This time next month I'll be living in Pune.
            A|Will you be staying for dinner?
            A|At noon tomorrow we'll be climbing the hill.
            A|I won't be using my bike this weekend.
            T|Change to the future continuous.|I will work all day tomorrow.|I will be working all day tomorrow.;I'll be working all day tomorrow.|will be + -ing.
            T|Make a polite question with 'Will you be...?'|Are you going to use the meeting room at 3?|Will you be using the meeting room at 3?|Will you be + -ing?
            T|Make it negative.|We'll be staying at a hotel.|We won't be staying at a hotel.;We will not be staying at a hotel.|won't be + -ing.
            T|Say what you'll be doing. Use 'this time tomorrow'.|I have a train journey from 9 to 3 tomorrow. It's now 11.|This time tomorrow I'll be travelling by train.;This time tomorrow I will be travelling by train.;This time tomorrow I'll be on the train.;This time tomorrow I'll be travelling.|In progress → will be + -ing.
            T|Make a question.|They'll be waiting for us at the gate.|Will they be waiting for us at the gate?|Will + they + be + -ing?
            C|Don't call me at 2. I'll be in a meeting then.|Don't call me at 2 because I'll be having a meeting.;Don't call me at 2 because I'll be in a meeting.;Don't call me at 2. I'll be having a meeting then.|In progress → will be + -ing.
            C|I start my night shift at 10. At midnight I'll still be there.|At midnight I'll still be working.;At midnight I will still be working.|still + will be + -ing.
            C|The match is on TV from 7 to 10. At 8 I'll watch it.|At 8 I'll be watching the match.;At 8 I will be watching the match.|In progress → will be watching.
            O|Put the conversation in order.|Can we talk tomorrow at ten?;Sorry, I'll be driving to Nashik then.;What about the afternoon?;Yes, I'll be free after three.|Request, reason (future continuous), new time, answer.
            W|Write three sentences about what you'll be doing at different times tomorrow.|At 8 a.m. I'll be travelling to work. At noon I'll be having lunch with my team. At 9 p.m. I'll be watching a film.|18
            W|Write a polite message asking a friend if they will be using something you want to borrow.|Hi Aman, will you be using your camera this weekend? I'd love to borrow it for my cousin's wedding.|14
            F|Don't worry — I ___ (wait) for you outside the station.|will be waiting;'ll be waiting|In progress when you arrive.
            X|Tomorrow at this time I am lying on the beach.|Tomorrow at this time I will be lying on the beach.;Tomorrow at this time I'll be lying on the beach.|In progress at a future time → will be lying.
            M|Choose the best answer: 'Can I call you at nine?'|Sorry, I'll be putting the kids to bed then.|Sorry, I'll put the kids to bed already.|Sorry, I am be putting the kids to bed.|In progress at nine → will be + -ing.
            A|What will you be doing on Sunday?
            """),
        B1Topic("gr-b1-will-predictions", 16, predictions, "It'll probably rain. I don't think she'll come.", """
            F|Our team will ___ win. They're the best in the league.|definitely;certainly;probably|Very sure → will definitely.
            F|She'll ___ be late. She's always late.|probably;definitely;certainly|Quite sure → will probably.
            F|I don't think the price ___ (go) down.|will go|I don't think + will.
            F|He ___ (probably / not) come. He's very busy.|probably won't;probably will not|Negative: probably won't.
            F|I ___ that the shop will be open on a holiday.|doubt|I doubt = I don't think.
            F|Take an umbrella. It ___ probably rain later.|will;'ll|will + probably.
            F|Don't worry. You ___ (definitely / pass) the exam.|will definitely pass;'ll definitely pass|will + definitely + verb.
            F|Look at those dark clouds! It ___ (rain).|is going to rain;'s going to rain|Evidence now → going to.
            F|I think robots ___ (do) most factory jobs in the future.|will do;'ll do|Opinion → will.
            F|They ___ (definitely / not) finish the bridge this year.|definitely won't finish;definitely will not finish|Negative: definitely won't.
            X|He will come probably.|He will probably come.;He'll probably come.|will + probably + verb.
            X|She won't definitely agree.|She definitely won't agree.|Negative: definitely won't.
            X|I think it won't rain tomorrow.|I don't think it will rain tomorrow.;I don't think it'll rain tomorrow.|More natural: I don't think it will.
            X|Probably he will to call you tonight.|He will probably call you tonight.;He'll probably call you tonight.;Probably he will call you tonight.|will + verb, no to.
            X|I doubt that he comes to the party tomorrow.|I doubt that he will come to the party tomorrow.;I doubt he will come to the party tomorrow.;I doubt he'll come to the party tomorrow.|Prediction → will.
            X|Look out! You will fall!|Look out! You're going to fall!;Look out! You are going to fall!|Evidence now → going to.
            M|Choose the correct sentence.|Prices will probably rise next year.|Prices will rise probably next year surely.|Prices probably will to rise next year.|will + probably + verb.
            M|Choose the most natural sentence.|I don't think she'll like it.|I think she won't like it, no.|I don't think she likes it tomorrow.|I don't think + will.
            M|Which shows the speaker is very sure?|It'll definitely be hot in May.|It'll probably be hot in May.|I doubt it'll be hot in May.|definitely = very sure.
            M|Choose the correct sentence.|He probably won't get the job.|He won't probably get the job.|He probably not will get the job.|probably + won't.
            M|'I doubt they'll win.' This means:|I don't think they'll win.|I'm sure they'll win.|They won yesterday.|doubt = don't think.
            A|I don't think it will snow this year.
            A|She will probably call you tomorrow.
            A|They definitely won't finish on time.
            A|I doubt the train will be on time.
            T|Add 'probably'.|The bus will be crowded.|The bus will probably be crowded.;The bus'll probably be crowded.|will + probably.
            T|Make it negative with 'definitely'.|She will forget.|She definitely won't forget.;She definitely will not forget.|definitely + won't.
            T|Use 'I don't think'.|I think he won't agree.|I don't think he will agree.;I don't think he'll agree.|I don't think + will.
            T|Use 'I doubt'.|I don't think the meeting will finish early.|I doubt the meeting will finish early.;I doubt that the meeting will finish early.|I doubt + will.
            T|Make a prediction with 'will probably'.|It is likely that petrol prices will go up.|Petrol prices will probably go up.|will + probably.
            C|It's very likely. Our team will win.|Our team will probably win.;Our team will definitely win.;Our team'll probably win.|Add probably / definitely.
            C|I'm not sure. Maybe she won't come.|I don't think she will come.;I don't think she'll come.;She probably won't come.;I doubt she will come.|Not sure → I don't think / probably won't.
            C|It's 100% sure. The sun will rise at 6 tomorrow.|The sun will definitely rise at 6 tomorrow.;The sun will certainly rise at 6 tomorrow.|Very sure → definitely.
            O|Put the opinion in order.|What will our city be like in 2050?;I think it will be much bigger.;There will probably be more metro lines.;But I doubt the traffic will get better.|Question, prediction, extra prediction, doubtful prediction.
            W|Write three predictions about your life in five years with will definitely, will probably and I don't think ... will.|I'll definitely be living in a bigger city. I'll probably have a new job. I don't think I'll have a car.|18
            W|Write two predictions about technology in the future, one positive and one negative.|People will probably work from home more. I don't think books will disappear.|12
            F|There ___ (be) probably more electric buses next year.|will;'ll|There will probably be...
            X|I think that tomorrow it is going to be probably sunny.|I think it will probably be sunny tomorrow.;I think that it will probably be sunny tomorrow.|Opinion → will probably.
            M|Choose the correct sentence.|I'm sure you'll enjoy the trip.|I'm sure you enjoy the trip next week.|I'm sure you'll to enjoy the trip.|Opinion about the future → will + verb.
            A|Do you think it will be expensive?
            """),
        B1Topic("gr-b1-present-simple-timetables", 17, timetables, "The train leaves at 6.40 tomorrow.", """
            F|Hurry up! The train ___ (leave) in ten minutes.|leaves|Timetable → present simple.
            F|What time ___ the film start?|does|Question: does + subject + verb.
            F|The shop ___ (open) at ten on Sundays.|opens|Fixed schedule → present simple.
            F|Our flight ___ (land) in Dubai at 6 a.m. tomorrow.|lands|Timetable → present simple.
            F|The new term ___ (begin) on 3 June.|begins|Fixed date → present simple.
            F|When ___ the next bus to Mysuru go?|does|When + does + subject + verb?
            F|The concert ___ (not / finish) until eleven.|doesn't finish;does not finish|Negative: doesn't + verb.
            F|I ___ (meet) my cousin for lunch tomorrow. We arranged it last week.|am meeting;'m meeting|Personal arrangement → present continuous.
            F|The museum ___ (close) at five, so we have two hours.|closes|Opening hours → present simple.
            F|My yoga class ___ (start) at 6.30 every Tuesday.|starts|Schedule → present simple.
            X|The train is going to leave at 6.40.|The train leaves at 6.40.|Timetable → present simple.
            X|What time the match starts?|What time does the match start?|Question: does + start.
            X|The bank will close at four today.|The bank closes at four today.|Opening hours → present simple.
            X|I meet my friends at six tonight.|I'm meeting my friends at six tonight.;I am meeting my friends at six tonight.|Personal arrangement → present continuous.
            X|The bus leave at 9.15.|The bus leaves at 9.15.|it → leaves.
            X|When does the exam finishes?|When does the exam finish?|does + base verb.
            M|Choose the correct sentence.|The plane takes off at 8.20 tomorrow.|The plane take off at 8.20 tomorrow.|The plane is take off at 8.20 tomorrow.|Timetable → present simple, it → takes.
            M|Choose the correct question.|What time does the bus get to Ooty?|What time the bus gets to Ooty?|What time does the bus gets to Ooty?|does + base verb.
            M|Which sentence is about a personal arrangement, not a timetable?|I'm seeing my doctor on Friday.|The clinic opens at nine.|The course starts in July.|Arrangement → present continuous.
            M|Choose the correct sentence.|The festival begins next Friday.|The festival is begin next Friday.|The festival begin next Friday.|Fixed date → present simple.
            M|Choose the correct sentence.|The film doesn't start until 9.|The film don't start until 9.|The film not starts until 9.|it → doesn't start.
            A|The next train leaves at half past seven.
            A|What time does the library close?
            A|The course starts on Monday.
            A|Our flight arrives at midnight.
            T|Use the present simple (timetable).|The train will arrive at platform 4 at 10.15.|The train arrives at platform 4 at 10.15.|Timetable → present simple.
            T|Make a question with 'What time'.|The match starts at 7.30.|What time does the match start?|What time + does + start?
            T|Make it negative.|The shop opens on Sundays.|The shop doesn't open on Sundays.;The shop does not open on Sundays.|doesn't + verb.
            T|It's a personal plan. Use the present continuous.|I have a plan with Riya: lunch tomorrow at one.|I'm having lunch with Riya tomorrow at one.;I am having lunch with Riya tomorrow at one.;I'm meeting Riya for lunch tomorrow at one.|Arrangement → present continuous.
            T|Make a question with 'When'.|The next bus to the airport goes at 4.|When does the next bus to the airport go?|When + does + go?
            C|The film starts at 7. We need to leave home at 6.|The film starts at 7, so we need to leave home at 6.;We need to leave home at 6 because the film starts at 7.|Timetable → starts.
            C|The last metro leaves at 11. Don't be late.|The last metro leaves at 11, so don't be late.;Don't be late because the last metro leaves at 11.|Timetable → leaves.
            C|The shop closes at 8. I'm buying a gift there after work.|I'm buying a gift after work, and the shop closes at 8.;The shop closes at 8, so I'm buying the gift after work.;The shop closes at 8, and I'm buying a gift there after work.|Timetable + arrangement.
            O|Put the travel message in order.|Hi Amma, my plans are fixed.;My train leaves Chennai at 6 a.m. on Friday.;It arrives in Madurai at 1 p.m.;Can Appa pick me up from the station?|Greeting, departure, arrival, request.
            W|Write three sentences about the timetable of a trip or a course you are going to take.|My bus leaves at 10 p.m. It arrives in Hyderabad at 6 a.m. My course starts at 9.|15
            W|Write two sentences: one about a timetable and one about a personal arrangement.|The concert starts at eight. I'm meeting my friends at the gate at seven.|12
            F|The next show ___ (start) at 9.30, so we have time for dinner.|starts|Schedule → present simple.
            X|According to the timetable, the train will arrives at 5.|According to the timetable, the train arrives at 5.|Timetable → present simple.
            M|Choose the correct sentence.|Classes finish at 4 p.m. on Fridays.|Classes are finishing at 4 p.m. every Friday always.|Classes finishes at 4 p.m. on Fridays.|Regular schedule → finish.
            A|The office reopens on the 2nd of January.
            """),
        B1Topic("gr-b1-be-about-to", 18, aboutTo, "Hurry! The bus is about to leave.", """
            F|Turn off your phones. The film ___ about to start.|is;'s|be about to + verb.
            F|I was about ___ call you when your message arrived.|to|about TO + verb.
            F|We're about to ___ (have) dinner. Can I call you back?|have|about to + base verb.
            F|The shop ___ about to close. Be quick.|is;'s|it → is about to.
            F|Hurry! The doors are about to ___ (close).|close|about to + base verb.
            F|I ___ about to leave when it started raining.|was|Past → was about to.
            F|Wait! The waiter ___ about to bring our food.|is;'s|it / he → is about to.
            F|The players ___ about to come onto the field.|are;'re|They → are about to.
            F|She looked as if she ___ about to cry.|was|Past → was about to.
            F|Shh! The teacher is about to ___ (announce) the results.|announce|about to + base verb.
            X|The meeting is about to starting.|The meeting is about to start.|about to + base verb.
            X|I'm about to leave next month.|I'm going to leave next month.;I am going to leave next month.|No time phrase with about to → going to.
            X|She about to cry.|She's about to cry.;She is about to cry.|Don't forget be.
            X|We were about leave when he arrived.|We were about to leave when he arrived.|about TO.
            X|The train is about to leaves.|The train is about to leave.|about to + base verb.
            X|I am about to finished the report.|I am about to finish the report.;I'm about to finish the report.|base verb: finish.
            M|Choose the correct sentence.|The plane is about to take off.|The plane is about take off.|The plane about to take off.|be + about to + verb.
            M|'I was about to call you.' This means:|I was going to call you at that moment.|I called you yesterday.|I never call you.|was about to = going to, right then.
            M|Which sentence is wrong?|The match is about to start next week.|The match is about to start.|The match was about to start.|No time phrase with about to.
            M|Choose the correct sentence.|Quick, the shop is about to close!|Quick, the shop is about closing!|Quick, the shop will about to close!|is about to + verb.
            M|'I'm not about to give up.' This means:|I won't give up.|I'm going to give up soon.|I gave up before.|not about to = I have no intention.
            A|The bus is about to leave.
            A|I was about to go to bed.
            A|We're about to start the meeting.
            A|She was about to say something.
            T|Use 'be about to'.|The film will start in one minute.|The film is about to start.|is about to + verb.
            T|Use 'was about to'.|I almost left home. Then you called.|I was about to leave home when you called.|was about to + verb + when.
            T|Use 'about to'.|Look, the baby will cry very soon.|Look, the baby is about to cry.|is about to.
            T|Make it negative (meaning 'I won't').|I won't sell my grandfather's watch.|I'm not about to sell my grandfather's watch.;I am not about to sell my grandfather's watch.|not about to = no intention.
            T|Use 'were about to'.|We nearly started eating. Then the lights went out.|We were about to start eating when the lights went out.;We were about to eat when the lights went out.|were about to + when.
            C|The class starts in a minute. Sit down.|Sit down. The class is about to start.;The class is about to start, so sit down.|is about to.
            C|I was going to text you. Then I saw your message.|I was about to text you when I saw your message.|was about to + when.
            C|The shop is closing in two minutes. We should hurry.|The shop is about to close, so we should hurry.;We should hurry because the shop is about to close.|is about to close.
            O|Put the scene in order.|Ravi was about to sign the contract.;Suddenly his phone rang.;It was his lawyer.;'Don't sign it!' she said.|Moment before, interruption, who, what they said.
            W|Write two sentences: something that is about to happen now, and something you were about to do when something interrupted you.|The rain is about to start. I was about to go out when my friend called.|14
            W|Write a short message telling a friend you can't talk because something is about to happen.|Sorry, can't talk now. My interview is about to start. I'll call you later.|10
            F|Look! The cat ___ about to jump on the table.|is;'s|is about to.
            X|The bus about to leaving.|The bus is about to leave.|be + about to + base verb.
            M|Choose the correct sentence.|I'm about to go out. Do you need anything?|I'm about to going out. Do you need anything?|I about to go out. Do you need anything?|am about to + verb.
            A|The concert is about to begin.
            """),
        B1Topic("gr-b1-time-clauses-perfect", 19, timeClausesPerfect, "I'll call you when I've finished.", """
            F|I'll call you when I ___ (finish) work.|have finished;'ve finished;finish|when + present perfect (or present).
            F|You can't go out until you ___ (do) your homework.|have done;'ve done|until + present perfect.
            F|As soon as she ___ (pass) her test, she'll buy a car.|has passed;'s passed;passes|as soon as + present perfect.
            F|Once you ___ (read) the instructions, you can start.|have read;'ve read|once + present perfect.
            F|After we ___ (eat), we'll go for a walk.|have eaten;'ve eaten|after + present perfect.
            F|I'll send you the file as soon as I ___ (save) it.|have saved;'ve saved|as soon as + present perfect.
            F|Don't switch off the computer until it ___ (update).|has updated;'s updated|until + present perfect.
            F|When you've ___ (find) the answer, put your hand up.|found|find → found.
            F|I won't sign anything until I ___ (speak) to my lawyer.|have spoken;'ve spoken|until + present perfect.
            F|When the kids have ___ (go) to bed, we'll watch a film.|gone|go → gone.
            X|I'll call you when I'll have finished.|I'll call you when I've finished.;I'll call you when I have finished.;I'll call you when I finish.|No will after when.
            X|You can't watch TV until you will do your homework.|You can't watch TV until you've done your homework.;You can't watch TV until you have done your homework.;You can't watch TV until you do your homework.|No will after until.
            X|After I finished this course, I'll look for a job.|After I've finished this course, I'll look for a job.;After I have finished this course, I'll look for a job.;After I finish this course, I'll look for a job.|Future meaning → present perfect / present.
            X|As soon as I will get my salary, I'll pay you back.|As soon as I've got my salary, I'll pay you back.;As soon as I get my salary, I'll pay you back.;As soon as I have got my salary, I'll pay you back.|No will after as soon as.
            X|Once you have finish, close the door.|Once you have finished, close the door.;Once you've finished, close the door.|have + past participle.
            X|We'll start when everybody will have arrived.|We'll start when everybody has arrived.;We will start when everybody has arrived.;We'll start when everybody arrives.|No will after when.
            M|Choose the correct sentence.|I'll lend you the book when I've read it.|I'll lend you the book when I'll read it.|I'll lend you the book when I read it yesterday.|when + present perfect.
            M|'Call me when you've arrived.' This means:|Call me after you arrive.|Call me before you arrive.|Call me while you are travelling.|Present perfect = finished first.
            M|Choose the correct sentence.|Don't leave until you've signed the form.|Don't leave until you will sign the form.|Don't leave until you signed the form tomorrow.|until + present perfect.
            M|Choose the correct sentence.|As soon as I've packed, we can go.|As soon as I'll pack, we can go.|As soon as I packing, we can go.|as soon as + present perfect.
            M|Which word is NOT used this way?|will|when|until|No will after time words.
            A|I'll text you when I've reached home.
            A|Don't open it until I've left.
            A|Once you've tried it, you'll love it.
            A|We'll decide after we've seen the flat.
            T|Join with 'when' and the present perfect.|I'll finish the report. Then I'll email it to you.|I'll email the report to you when I've finished it.;When I've finished the report, I'll email it to you.;I'll email it to you when I've finished the report.|when + present perfect.
            T|Join with 'until'.|You must wait. First the light has to turn green.|You must wait until the light has turned green.;You must wait until the light turns green.|until + present perfect.
            T|Join with 'as soon as'.|She will get the results. She will call her parents.|She will call her parents as soon as she has got the results.;As soon as she has got the results, she will call her parents.;She will call her parents as soon as she gets the results.;As soon as she gets the results, she'll call her parents.|as soon as + present perfect / present.
            T|Correct the mistake.|After you will check the answers, give the paper to me.|After you've checked the answers, give the paper to me.;After you have checked the answers, give the paper to me.;After you check the answers, give the paper to me.|No will after after.
            T|Join with 'once'.|We'll fix the roof. Then we'll paint the walls.|Once we've fixed the roof, we'll paint the walls.;We'll paint the walls once we've fixed the roof.;Once we have fixed the roof, we will paint the walls.|once + present perfect.
            C|I'm going to save some money. Then I'll travel to Nepal.|When I've saved some money, I'll travel to Nepal.;I'll travel to Nepal when I've saved some money.;As soon as I've saved some money, I'll travel to Nepal.|when + present perfect.
            C|Read the contract first. Then sign it.|Don't sign the contract until you've read it.;Sign the contract when you've read it.;Once you've read the contract, sign it.|until / when / once + present perfect.
            C|The guests will leave. Then we'll clean up.|When the guests have left, we'll clean up.;We'll clean up when the guests have left.;We'll clean up after the guests have left.|when + present perfect.
            O|Put the instructions in order.|First, fill in the form.;When you've filled it in, sign it at the bottom.;Once you've signed it, take it to counter 3.;They'll give you a token when they've checked it.|Steps with time clauses.
            W|Write three promises or plans with when, as soon as and until + the present perfect.|I'll call my mum when I've reached the hotel. As soon as I've got my salary, I'll buy a new phone. I won't relax until I've finished my exams.|20
            W|Write instructions for a friend using 'once you've...' and 'when you've...'.|Once you've booked the ticket, send me the details. When you've reached the station, wait near gate 2.|14
            F|I'll give you your pocket money when you ___ (tidy) your room.|have tidied;'ve tidied;tidy|when + present perfect.
            X|I'll go to bed when I'll finish this chapter.|I'll go to bed when I've finished this chapter.;I'll go to bed when I finish this chapter.;I will go to bed when I have finished this chapter.|No will after when.
            M|Choose the correct sentence.|Let me know as soon as you've decided.|Let me know as soon as you'll decide.|Let me know as soon as you decided tomorrow.|as soon as + present perfect.
            A|Wait here until I've parked the car.
            """),
        B1Topic("gr-b1-choose-future", 20, chooseFuture, "I'm meeting / I'm going to / I'll / it leaves / I'll be", """
            F|Wait, I ___ (help) you with those bags!|will help;'ll help|Instant offer → will.
            F|I ___ (see) the dentist on Friday at 4. It's booked.|am seeing;'m seeing|Fixed arrangement → present continuous.
            F|We ___ (paint) the bedroom next month. We've already bought the paint.|are going to paint;'re going to paint|Plan / intention → going to.
            F|Look at that man on the ladder! He ___ (fall)!|is going to fall;'s going to fall|Evidence now → going to.
            F|The bus to Shirdi ___ (leave) at 5.30 a.m.|leaves|Timetable → present simple.
            F|At this time tomorrow I ___ (travel) to Jaipur.|will be travelling;'ll be travelling;will be traveling|In progress → will be + -ing.
            F|I think you ___ (love) this book.|will love;'ll love|Opinion → will.
            F|A: I've left my wallet at home! B: Don't worry, I ___ (pay).|will pay;'ll pay|Instant decision → will.
            F|My sister ___ (get) married in December. The hall is booked.|is getting;'s getting|Arrangement → present continuous.
            F|I promise I ___ (not / tell) anyone.|won't tell;will not tell|Promise → will.
            X|I will meet Ravi at the station at six; we arranged it yesterday.|I'm meeting Ravi at the station at six; we arranged it yesterday.;I am meeting Ravi at the station at six; we arranged it yesterday.|Arrangement → present continuous.
            X|Someone's at the door. I'm going to get it! (You decide this now.)|Someone's at the door. I'll get it!;Someone is at the door. I'll get it!|Instant decision → will.
            X|Look at that car! It will crash!|Look at that car! It's going to crash!;Look at that car! It is going to crash!|Evidence now → going to.
            X|The train is leaving at 6.40 according to the timetable.|The train leaves at 6.40 according to the timetable.|Timetable → present simple.
            X|I'll study medicine; I decided last year.|I'm going to study medicine; I decided last year.;I am going to study medicine; I decided last year.|Plan made before → going to.
            X|Don't call at nine. I'll watch the match.|Don't call at nine. I'll be watching the match.;Don't call at nine. I will be watching the match.|In progress at nine → will be watching.
            M|Your friend says, 'I'm thirsty.' You answer:|I'll get you some water.|I'm getting you some water next week.|I'm going to get you water since yesterday.|Instant offer → will.
            M|Choose the best sentence for a fixed arrangement.|We're having a meeting with the client at 3.|We'll have a meeting with the client, I think, maybe.|We have a meeting with the client at 3 every day.|Arrangement → present continuous.
            M|Choose the best sentence. You can see dark clouds.|It's going to rain.|It rains.|It'll be raining since morning.|Evidence now → going to.
            M|Choose the best sentence for a timetable.|The course finishes on 30 June.|The course is going to finish on 30 June, I decided.|The course will finishing on 30 June.|Timetable → present simple.
            M|Which sentence is a promise?|I'll pay you back next week.|I'm paying you back next week at the bank.|I pay you back every week.|Promise → will.
            A|I'm going to start running next week.
            A|We're flying to Kochi on Saturday.
            A|I'll make some tea for everyone.
            A|The lecture starts at nine tomorrow.
            T|It's an instant decision. Use 'will'.|I'm going to have the fish curry. (decided right now in the restaurant)|I'll have the fish curry.;I will have the fish curry.|Instant decision → will.
            T|It's arranged with the doctor. Use the present continuous.|I will see Dr Rao tomorrow at 10.|I'm seeing Dr Rao tomorrow at 10.;I am seeing Dr Rao tomorrow at 10.|Arrangement → present continuous.
            T|It's a plan you made last week. Use 'going to'.|I'll learn French this year.|I'm going to learn French this year.;I am going to learn French this year.|Plan → going to.
            T|It's a timetable. Use the present simple.|The flight will land at 11.|The flight lands at 11.|Timetable → present simple.
            T|Say it will be in progress at that time.|At 8 tomorrow I will have breakfast on the train.|At 8 tomorrow I'll be having breakfast on the train.;At 8 tomorrow I will be having breakfast on the train.|In progress → will be + -ing.
            C|It's cold in here. You decide now to close the window.|It's cold in here. I'll close the window.;It's cold in here, so I'll close the window.|Instant decision → will.
            C|We booked tickets for the 7 o'clock show. We're watching a film tonight.|We're watching a film at 7 tonight.;We're watching a film tonight; we've booked tickets for the 7 o'clock show.;We are watching a film tonight at 7.|Arrangement → present continuous.
            C|He's carrying too many plates. He will drop them in a second, I can see.|He's going to drop those plates!;He is going to drop those plates!;He's going to drop them!|Evidence now → going to.
            O|Put the conversation in order.|What are you doing this weekend?;I'm visiting my grandparents on Saturday.;That sounds nice. And Sunday?;I'm not sure. I'll probably just relax.|Question, arrangement, follow-up, uncertain prediction.
            W|Write about your next weekend: one arrangement (present continuous), one plan (going to) and one prediction (will probably).|I'm meeting my college friends on Saturday. I'm going to clean my room on Sunday. It'll probably rain.|18
            W|A friend says 'I can't carry all this shopping.' Write your reply with an offer, then a promise.|Don't worry, I'll carry some of it. I'll help you every week, I promise.|12
            F|According to the schedule, the conference ___ (open) at 9 a.m. on Monday.|opens|Schedule → present simple.
            X|I'm sure you're going to like Ooty, I think.|I'm sure you'll like Ooty.;I'm sure you will like Ooty.;I think you'll like Ooty.|Opinion → will.
            M|Choose the best sentence. Your bag is very heavy and you decide now:|I'll take a taxi.|I'm taking a taxi; I booked it last week.|I take a taxi every day at this time.|Instant decision → will.
            A|What time does your train leave tomorrow?
            """),
    )
}
