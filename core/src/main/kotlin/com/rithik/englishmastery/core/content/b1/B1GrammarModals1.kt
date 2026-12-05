package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section E part 1 (syllabus 29–35): obligation, ability, necessity and permission. */
internal object B1GrammarModals1 {

    private val hadTo = rule("b1-had-to-will-have-to", "had to and will have to", B1, MODALS,
        "'must' has no past or future form. Use had to for the past and will have to for the future.",
        """
        Past: I had to work late yesterday. Did you have to wait long? We didn't have to pay.
        Future: You'll have to show your ticket. Will we have to change trains? You won't have to bring anything.
        Present perfect: I've had to cancel the trip.
        Don't say 'I musted' or 'I will must'.
        """,
        listOf("I had to take the stairs because the lift was broken.", "We'll have to leave early tomorrow.", "Did you have to wear a uniform at school?", "You won't have to wait — I've booked a table."),
        listOf("Yesterday I must work late." to "Past → I had to work late.",
            "Next year you will must pay more tax." to "Future → you will have to pay.",
            "Did you had to wait long?" to "Question: Did you have to wait?"),
        "Talking about duties, rules and problems in the past and the future.",
        "Past → had to. Future → will have to. Never 'musted' or 'will must'.")

    private val beAbleTo = rule("b1-be-able-to", "be able to", B1, MODALS,
        "'can' has no infinitive or future form. Use be able to where can is not possible.",
        """
        Future: I'll be able to help you tomorrow. (not: I will can)
        Present perfect: I haven't been able to sleep well this week.
        After other verbs: I'd like to be able to speak French. I hope to be able to come.
        After modals: You might be able to get a ticket at the door. You should be able to finish by five.
        Present: 'I can swim' is more common than 'I am able to swim', but both are correct.
        """,
        listOf("Will you be able to come on Sunday?", "I haven't been able to call her yet.", "I'd love to be able to play the tabla.", "You might be able to get a discount."),
        listOf("I will can meet you tomorrow." to "Future → I will be able to meet you.",
            "I haven't could finish the book." to "Present perfect → I haven't been able to finish.",
            "I want to can speak Japanese." to "After want to → be able to speak."),
        "Plans, hopes, possibilities and abilities in different tenses.",
        "Where 'can' doesn't fit (will, have, to, might...), use be able to.")

    private val managed = rule("b1-could-managed", "could, was able to, managed to", B1, MODALS,
        "For general ability in the past use could. For success in one particular situation use was able to or managed to.",
        """
        General ability: She could read when she was four. I could run fast when I was young.
        One situation, with success: The fire was big, but everyone was able to / managed to escape. (Not: could escape.)
        managed to = it was difficult, but I did it: I managed to find a parking space at last.
        Negative: couldn't is fine for both: I couldn't find my keys. We couldn't open the door.
        """,
        listOf("My grandmother could speak four languages.", "The exam was hard, but I managed to finish it.", "We were able to get the last two tickets.", "I couldn't sleep because of the noise."),
        listOf("The road was blocked, but we could get home in the end." to "Success in one situation → we managed to / were able to get home.",
            "I managed to swim when I was five." to "General past ability → I could swim when I was five.",
            "She managed finish the race." to "managed + to: She managed to finish."),
        "Telling stories about problems you solved, childhood abilities, travel difficulties.",
        "General ability → could. One success → managed to / was able to. Negative → couldn't.")

    private val needTo = rule("b1-need-neednt", "need to, don't need to, needn't", B1, MODALS,
        "need to = it is necessary. don't need to / needn't = it isn't necessary (you can, but you don't have to).",
        """
        need to + verb: I need to buy some milk. Does she need to bring her passport?
        Not necessary: You don't need to come early. / You needn't come early. (needn't + base verb, no to)
        Past: I didn't need to go to the office, so I worked from home.
        Compare: You mustn't park here (it's not allowed) ≠ You don't need to park here (it's not necessary).
        """,
        listOf("I need to charge my phone.", "You don't need to bring anything.", "You needn't worry. Everything is ready.", "Did you need to show your ID?"),
        listOf("You needn't to bring food." to "needn't + base verb: You needn't bring food.",
            "She doesn't need bring her laptop." to "don't need TO: She doesn't need to bring it.",
            "You mustn't come to the meeting; it's optional." to "Not necessary → You don't need to come."),
        "Instructions, invitations, saying what is and isn't necessary.",
        "Necessary → need to. Not necessary → don't need to / needn't. Not allowed → mustn't.")

    private val oughtTo = rule("b1-ought-to", "ought to", B1, MODALS,
        "'ought to' means the same as should: it's the right thing to do, or it's probably true.",
        """
        Advice: You ought to see a doctor. We ought to leave now.
        Probability: The bus ought to be here soon. (= should be)
        Negative: You ought not to / oughtn't to drive so fast. (More common: You shouldn't.)
        'ought' is always followed by 'to': ought to go (not: ought go).
        It is a little more formal than should and is used less in questions.
        """,
        listOf("You ought to call your parents more often.", "We ought to book the hotel soon.", "The parcel ought to arrive tomorrow.", "You ought not to leave your bag there."),
        listOf("You ought go to bed early." to "ought + to: You ought to go.",
            "He oughts to apologise." to "No -s: He ought to apologise.",
            "You don't ought to do that." to "Negative: You ought not to do that / You shouldn't do that."),
        "Giving advice, talking about what is right, saying what is probably true.",
        "ought to = should. Always 'ought TO' + base verb.")

    private val supposedTo = rule("b1-supposed-to", "be supposed to", B1, MODALS,
        "be supposed to = it is expected, it is the rule, or it was the plan (but often it doesn't happen).",
        """
        Rules / expectations: You're supposed to wear a helmet. We're not supposed to use our phones in class.
        Plans that didn't happen: The train was supposed to arrive at 6, but it was late.
        What people say: This restaurant is supposed to be very good. (= people say it is)
        Form: am / is / are / was / were + supposed to + base verb.
        """,
        listOf("You're supposed to take your shoes off here.", "We were supposed to meet at five, but he forgot.", "This film is supposed to be really funny.", "You aren't supposed to park here."),
        listOf("You suppose to wear a seat belt." to "Don't forget be and -ed: You're supposed to wear...",
            "The meeting was supposed to starting at ten." to "supposed to + base verb: to start.",
            "I'm supposed study tonight." to "supposed TO study."),
        "Rules at work and school, plans that went wrong, what people say about places.",
        "be + supposed to + base verb.")

    private val allowed = rule("b1-allowed-let-make", "be allowed to, let and make", B1, MODALS,
        "Use be allowed to for permission, let for giving permission, and make for forcing someone.",
        """
        be allowed to: Are we allowed to take photos? Students aren't allowed to use phones. We were allowed to leave early.
        let + person + base verb (permission): My parents let me stay out late. (not: let me to stay)
        make + person + base verb (force): My teacher made us rewrite the essay. (not: made us to rewrite)
        let and make don't have a passive with the same pattern at this level: use be allowed to instead of 'be let'.
        """,
        listOf("We aren't allowed to eat in the library.", "My boss let me leave early.", "The coach made us run ten laps.", "Were you allowed to bring your phone?"),
        listOf("My father let me to drive his car." to "let + person + base verb: let me drive.",
            "She made me to clean my room." to "make + person + base verb: made me clean.",
            "We are not allow to smoke here." to "be allowed to: We are not allowed to smoke."),
        "Rules at home, school and work; talking about strict or kind parents and bosses.",
        "allowed TO + verb. let / make + person + verb (no to).")

    val rules = listOf(hadTo, beAbleTo, managed, needTo, oughtTo, supposedTo, allowed)

    val topics = listOf(
        B1Topic("gr-b1-had-to-will-have-to", 29, hadTo, "I had to work late. You'll have to show your ticket.", """
            F|The lift was broken, so we ___ (have to) use the stairs.|had to|Past → had to.
            F|You ___ (have to) show your passport at the airport tomorrow.|will have to;'ll have to|Future → will have to.
            F|___ you have to wear a uniform at your old school?|Did|Past question: Did you have to...?
            F|We ___ (not / have to) pay for the drinks. They were free.|didn't have to;did not have to|Past negative.
            F|If you miss the last bus, you ___ (have to) take a taxi.|will have to;'ll have to|Future → will have to.
            F|I ___ (have to) cancel my trip because I was ill.|had to|Past → had to.
            F|Don't worry, you ___ (not / have to) cook tonight. I'll do it.|won't have to;will not have to|Future negative.
            F|She has ___ (have to) work every weekend this month.|had to|Present perfect → has had to.
            F|How long did you ___ (have to) wait for the doctor?|have to|did + have to.
            F|Will we ___ (have to) change trains in Vijayawada?|have to|will + have to.
            X|Yesterday I must work late.|Yesterday I had to work late.|Past → had to.
            X|Next year you will must pay more.|Next year you will have to pay more.;Next year you'll have to pay more.|Future → will have to.
            X|Did you had to wait long?|Did you have to wait long?|did + have to.
            X|We didn't had to bring anything.|We didn't have to bring anything.;We did not have to bring anything.|didn't + have to.
            X|I musted leave early.|I had to leave early.|No 'musted' → had to.
            X|You will have to paying in cash.|You will have to pay in cash.;You'll have to pay in cash.|have to + base verb.
            M|Choose the correct sentence.|I had to walk home because my bike was broken.|I must walk home yesterday because my bike was broken.|I have to walked home because my bike was broken.|Past → had to.
            M|Choose the correct sentence.|You'll have to wait a few minutes.|You'll must wait a few minutes.|You will to have wait a few minutes.|Future → will have to.
            M|Choose the correct question.|Did she have to work on Sunday?|Did she had to work on Sunday?|Had she to work on Sunday?|Did + have to.
            M|'We didn't have to pay.' This means:|Paying wasn't necessary.|Paying was not allowed.|We forgot to pay.|didn't have to = not necessary.
            M|Choose the correct sentence.|I've had to change my plans.|I've must change my plans.|I've have to change my plans.|Present perfect → have had to.
            A|We had to wait two hours for the train.
            A|You'll have to book in advance.
            A|Did you have to pay for parking?
            A|I didn't have to go to work today.
            T|Change to the past.|I have to call my bank.|I had to call my bank.|have to → had to.
            T|Change to the future.|We have to leave at six.|We will have to leave at six.;We'll have to leave at six.|will have to.
            T|Make a past question.|You had to wait.|Did you have to wait?|Did + you + have to?
            T|Make it negative (past).|They had to work on Saturday.|They didn't have to work on Saturday.;They did not have to work on Saturday.|didn't have to.
            T|Change 'must' to the past.|You must sign the form.|You had to sign the form.|must → had to (past).
            C|The shop was closed. We went to another one.|The shop was closed, so we had to go to another one.;We had to go to another one because the shop was closed.|had to.
            C|The flight is full. You'll take the next one.|The flight is full, so you'll have to take the next one.;You'll have to take the next one because the flight is full.|will have to.
            C|It wasn't necessary to bring food. There was a lot.|We didn't have to bring food because there was a lot.;We didn't have to bring food. There was a lot.|didn't have to.
            O|Put the story in order.|Our car broke down on the highway.;We had to call a mechanic.;He said we would have to wait for a spare part.;In the end, we had to stay in a small hotel.|Problem, past duty, future duty (reported), result.
            W|Write about a difficult day. Say three things you had to do.|Last Monday was hard. I had to get up at five, I had to finish a report, and I had to take my mother to the hospital.|18
            W|Write two things you will have to do next month and one thing you won't have to do.|Next month I'll have to renew my passport and I'll have to pay my fees. I won't have to work on Saturdays.|16
            F|Sorry I'm late. I ___ (have to) take my son to school.|had to|Past → had to.
            X|When I was a student, I have to share a room.|When I was a student, I had to share a room.|Past → had to.
            M|Choose the correct sentence.|You won't have to do any homework this weekend.|You won't must do any homework this weekend.|You don't will have to do any homework this weekend.|won't have to.
            A|Will I have to fill in another form?
            """),
        B1Topic("gr-b1-be-able-to", 30, beAbleTo, "I'll be able to help. I haven't been able to sleep.", """
            F|I ___ (be able to) help you tomorrow. I'm free all day.|will be able to;'ll be able to|Future → will be able to.
            F|I haven't ___ (be able to) call her yet.|been able to|Present perfect → been able to.
            F|I'd love to ___ (be able to) play the guitar.|be able to|After to → be able to.
            F|You might ___ (be able to) get a ticket at the door.|be able to|After might → be able to.
            F|___ you be able to come to my birthday party?|Will|Will you be able to...?
            F|We won't ___ (be able to) finish this today.|be able to|won't + be able to.
            F|She hasn't ___ (be able to) find a job since she moved.|been able to|has(n't) + been able to.
            F|If you practise, you'll ___ (be able to) swim by summer.|be able to|will + be able to.
            F|I hope ___ (be able to) visit you next year.|to be able to|hope + to be able to.
            F|He should ___ (be able to) fix your laptop.|be able to|should + be able to.
            X|I will can meet you tomorrow.|I will be able to meet you tomorrow.;I'll be able to meet you tomorrow.|Future → will be able to.
            X|I haven't could finish the book.|I haven't been able to finish the book.;I have not been able to finish the book.|Present perfect → been able to.
            X|I want to can speak Japanese.|I want to be able to speak Japanese.|want to + be able to.
            X|You might can get a cheaper flight.|You might be able to get a cheaper flight.|might + be able to.
            X|She will be able to driving next month.|She will be able to drive next month.;She'll be able to drive next month.|be able to + base verb.
            X|I'd like to be able speak Tamil.|I'd like to be able to speak Tamil.;I would like to be able to speak Tamil.|be able TO.
            M|Choose the correct sentence.|I'll be able to come after six.|I'll can come after six.|I'll able to come after six.|will be able to.
            M|Choose the correct sentence.|We haven't been able to contact him.|We haven't can contact him.|We haven't be able to contact him.|have(n't) been able to.
            M|Choose the correct sentence.|It's nice to be able to relax.|It's nice to can relax.|It's nice can relax.|to be able to.
            M|Choose the correct question.|Will you be able to pick me up?|Will you can pick me up?|Do you will be able to pick me up?|Will + you + be able to?
            M|Which sentence is correct?|You may be able to change the date.|You may can change the date.|You may able to change the date.|may + be able to.
            A|Will you be able to join us?
            A|I haven't been able to relax this week.
            A|I'd like to be able to cook better.
            A|You should be able to see the sea from here.
            T|Change to the future.|I can help you.|I will be able to help you.;I'll be able to help you.|will be able to.
            T|Change to the present perfect (negative).|I can't sleep well.|I haven't been able to sleep well.;I have not been able to sleep well.|haven't been able to.
            T|Use 'might be able to'.|Perhaps you can get a refund.|You might be able to get a refund.|might be able to.
            T|Use 'would like to be able to'.|I want to speak French one day.|I would like to be able to speak French one day.;I'd like to be able to speak French one day.|would like to be able to.
            T|Make a question.|You will be able to finish by Friday.|Will you be able to finish by Friday?|Will + you + be able to?
            C|I'm working late tonight. I can't come to dinner.|I'm working late tonight, so I won't be able to come to dinner.;I won't be able to come to dinner because I'm working late tonight.|won't be able to.
            C|The internet has been down all day. I can't send emails.|I haven't been able to send emails because the internet has been down all day.;The internet has been down all day, so I haven't been able to send emails.|haven't been able to.
            C|Learn to drive. Then you can travel more easily.|If you learn to drive, you'll be able to travel more easily.;Once you learn to drive, you'll be able to travel more easily.|will be able to.
            O|Put the message in order.|Hi Ravi, sorry for the late reply.;I haven't been able to check my phone all day.;I won't be able to come tonight.;Will you be able to meet on Saturday instead?|Greeting, reason, future problem, new plan.
            W|Write three sentences: something you'll be able to do soon, something you haven't been able to do recently, and something you'd like to be able to do.|I'll be able to drive next month. I haven't been able to go to the gym this week. I'd love to be able to speak Japanese.|20
            W|Write a message telling a friend you won't be able to meet and suggesting another time.|Sorry, I won't be able to meet you tomorrow. Will you be able to meet on Sunday?|12
            F|After the operation, she ___ (be able to) walk again.|was able to;will be able to|be able to.
            X|They hope to can visit India next year.|They hope to be able to visit India next year.|hope to be able to.
            M|Choose the correct sentence.|I used to be able to run five kilometres.|I used to can run five kilometres.|I used to able to run five kilometres.|used to be able to.
            A|We won't be able to get there by nine.
            """),
        B1Topic("gr-b1-could-managed", 31, managed, "She could read at four. I managed to find a seat.", """
            F|My grandfather ___ speak four languages.|could|General past ability → could.
            F|The exam was very hard, but I ___ (manage) to finish it.|managed|managed to = succeeded.
            F|The fire spread quickly, but everyone was ___ to escape.|able|was / were able to = succeeded.
            F|I ___ (not / find) my keys anywhere.|couldn't find;could not find|Negative → couldn't.
            F|After two hours, we finally managed ___ (find) a parking space.|to find|managed + to.
            F|When I was young, I ___ run very fast.|could|General ability.
            F|The shop was busy, but we were able ___ get the last two tickets.|to|were able to.
            F|She ___ (manage) to pass her driving test on the third try.|managed|One success.
            F|We ___ (not / open) the door. It was locked.|couldn't open;could not open|Negative → couldn't.
            F|The traffic was terrible, but I ___ to arrive on time.|managed;was able|One difficult success.
            X|The road was blocked, but we could get home in the end.|The road was blocked, but we managed to get home in the end.;The road was blocked, but we were able to get home in the end.|One success → managed to / were able to.
            X|I managed to swim when I was five.|I could swim when I was five.|General ability → could.
            X|She managed finish the race.|She managed to finish the race.|managed TO.
            X|We could to see the mountains from our hotel.|We could see the mountains from our hotel.|could + base verb.
            X|He was able win the match.|He was able to win the match.|able TO.
            X|I didn't could sleep last night.|I couldn't sleep last night.;I could not sleep last night.|Negative → couldn't.
            M|Choose the best sentence.|It was difficult, but I managed to fix the tap.|It was difficult, but I could fixed the tap.|It was difficult, but I managed fix the tap.|One success → managed to.
            M|Choose the best sentence.|As a child, she could play the violin.|As a child, she managed to play the violin always.|As a child, she could to play the violin.|General ability → could.
            M|Choose the correct sentence.|I couldn't hear the teacher because of the noise.|I didn't could hear the teacher.|I not could hear the teacher.|couldn't + verb.
            M|'We managed to catch the train.' This means:|It was difficult, but we caught it.|We missed it.|We didn't try.|managed = succeeded with difficulty.
            M|Choose the correct sentence.|The climbers were able to reach the top.|The climbers could to reach the top.|The climbers were able reach the top.|were able to + verb.
            A|I managed to finish the report on time.
            A|She could read when she was four.
            A|We were able to see the whole city from the top.
            A|I couldn't remember his name.
            T|Use 'managed to'.|It was hard, but in the end I found the address.|It was hard, but in the end I managed to find the address.;It was hard, but I managed to find the address in the end.|managed to.
            T|Use 'could' for general ability.|When I was ten, I was good at chess. I played well.|When I was ten, I could play chess well.|could.
            T|Use 'was able to'.|After a long search, she found her ring.|After a long search, she was able to find her ring.|was able to.
            T|Make it negative.|I could understand the film.|I couldn't understand the film.;I could not understand the film.|couldn't.
            T|Correct the mistake.|The flight was late, but we could catch our connection.|The flight was late, but we managed to catch our connection.;The flight was late, but we were able to catch our connection.|One success → managed to.
            C|The box was heavy. We carried it up the stairs.|The box was heavy, but we managed to carry it up the stairs.;The box was heavy, but we were able to carry it up the stairs.|managed / were able to.
            C|I tried to call her many times. She didn't answer.|I couldn't reach her.;I tried to call her many times, but I couldn't reach her.;I tried to call her many times, but I couldn't get through.|couldn't.
            C|My little brother was three. He knew the alphabet.|When my little brother was three, he could say the alphabet.;My little brother could say the alphabet when he was three.|General ability → could.
            O|Put the story in order.|Our car got stuck in the mud.;We couldn't push it out.;A farmer came with his tractor.;Finally, we managed to get the car out.|Problem, failure, help, success.
            W|Write about a problem you solved. Use couldn't and managed to.|Last week I lost my wallet. I couldn't find it at home, but I managed to find it in the office.|14
            W|Write two sentences about what you could do as a child.|When I was a child, I could climb trees easily. I could also swim in the river.|12
            F|In the end, the firefighters ___ able to save the building.|were|were able to.
            X|Despite the rain, we could finish the match.|Despite the rain, we managed to finish the match.;Despite the rain, we were able to finish the match.|One success → managed to / were able to.
            M|Choose the correct sentence.|I could ride a bike when I was six.|I managed ride a bike when I was six.|I was able ride a bike when I was six.|could + verb.
            A|Did you manage to get tickets?
            """),
        B1Topic("gr-b1-need-neednt", 32, needTo, "I need to go. You don't need to come. You needn't worry.", """
            F|I ___ to buy some medicine. My head hurts.|need|need to = necessary.
            F|You don't ___ to bring anything. We have everything.|need|don't need to = not necessary.
            F|You ___ worry. I'll be fine.|needn't;need not|needn't + base verb.
            F|___ she need to bring her passport?|Does|Question: Does she need to...?
            F|We ___ (not / need) to go to the office yesterday, so we worked from home.|didn't need;did not need|Past → didn't need to.
            F|Do I ___ to book a table?|need|Do I need to...?
            F|You ___ smoke here. It's not allowed.|mustn't;must not|mustn't = not allowed.
            F|He ___ (need) to finish his project by Friday.|needs|he → needs.
            F|You needn't ___ (come) early. The meeting starts at ten.|come|needn't + base verb.
            F|Did you ___ to show your ID at the bank?|need|Did + need to.
            X|You needn't to bring food.|You needn't bring food.;You need not bring food.;You don't need to bring food.|needn't + base verb.
            X|She doesn't need bring her laptop.|She doesn't need to bring her laptop.;She does not need to bring her laptop.|don't need TO.
            X|You mustn't come to the meeting. It's optional.|You don't need to come to the meeting. It's optional.;You needn't come to the meeting. It's optional.|Not necessary → don't need to.
            X|He need to see a doctor.|He needs to see a doctor.|he → needs.
            X|Do I need bring a pen?|Do I need to bring a pen?|need TO.
            X|We don't need wait for him.|We don't need to wait for him.;We do not need to wait for him.;We needn't wait for him.|need TO.
            M|'You don't need to come.' This means:|You can come, but it isn't necessary.|You are not allowed to come.|You must come.|don't need to = not necessary.
            M|'You mustn't come.' This means:|You are not allowed to come.|It isn't necessary, but you can.|Please come.|mustn't = not allowed.
            M|Choose the correct sentence.|You needn't take a taxi. I'll drive you.|You needn't to take a taxi. I'll drive you.|You don't need take a taxi. I'll drive you.|needn't + base verb.
            M|Choose the correct question.|Do we need to bring our own lunch?|Need we to bring our own lunch?|Do we need bring our own lunch?|Do + need + to.
            M|Choose the correct sentence.|I didn't need to buy a ticket. It was free.|I needn't to buy a ticket yesterday.|I didn't needed to buy a ticket.|Past → didn't need to.
            A|You don't need to pay for this.
            A|I need to call my mother today.
            A|You needn't worry about the money.
            A|Do I need to sign anything?
            T|Use 'don't need to'.|It isn't necessary to wear a tie.|You don't need to wear a tie.;You do not need to wear a tie.|not necessary → don't need to.
            T|Use 'needn't'.|You don't need to hurry.|You needn't hurry.;You need not hurry.|needn't + base verb.
            T|Make a question.|She needs to renew her licence.|Does she need to renew her licence?|Does + she + need to?
            T|Change to the past.|We don't need to take a taxi.|We didn't need to take a taxi.;We did not need to take a taxi.|didn't need to.
            T|It's NOT allowed. Use 'mustn't'.|You don't need to use your phone in the exam.|You mustn't use your phone in the exam.;You must not use your phone in the exam.|Not allowed → mustn't.
            C|The meeting is optional. You can stay at your desk.|The meeting is optional, so you don't need to come.;You don't need to come to the meeting because it's optional.;You needn't come to the meeting.|not necessary.
            C|My car has a flat tyre. I must fix it today.|I need to fix my car's flat tyre today.;My car has a flat tyre, so I need to fix it today.|need to.
            C|I already had cash. It wasn't necessary to go to the ATM.|I didn't need to go to the ATM because I already had cash.;I already had cash, so I didn't need to go to the ATM.|didn't need to.
            O|Put the instructions in order.|Welcome to the course!;You don't need to buy any books.;You need to bring a notebook and a pen.;And you mustn't be late — the doors close at nine.|Welcome, not necessary, necessary, not allowed.
            W|Write three sentences about a new job: what you need to do, what you don't need to do, and what you mustn't do.|I need to arrive at nine. I don't need to wear a suit. I mustn't use my phone during meetings.|18
            W|A guest is coming to your house. Tell them two things they needn't bring and one thing they need to bring.|You needn't bring food and you needn't bring towels. You need to bring warm clothes.|14
            F|I'm not sure if I ___ to apply online or in person.|need|need to.
            X|You needn't paying now. You can pay later.|You needn't pay now. You can pay later.;You don't need to pay now. You can pay later.|needn't + base verb.
            M|Choose the correct sentence.|Children under five don't need to pay.|Children under five needn't to pay.|Children under five don't needs to pay.|don't need to.
            A|We didn't need to wait very long.
            """),
        B1Topic("gr-b1-ought-to", 33, oughtTo, "You ought to see a doctor. The bus ought to be here soon.", """
            F|You ___ to call your grandmother. She misses you.|ought|ought to = should.
            F|We ought ___ leave now, or we'll be late.|to|ought TO.
            F|The parcel ought to ___ (arrive) tomorrow.|arrive|ought to + base verb.
            F|You ought ___ to drive so fast. It's dangerous.|not|ought not to.
            F|He ___ to apologise to his sister.|ought|ought to (no -s).
            F|They ought to ___ (spend) less time on their phones.|spend|ought to + base verb.
            F|The film starts at 7, so it ought to ___ (finish) by 9.30.|finish;end|Probability → ought to.
            F|Students ought ___ read the instructions carefully.|to|ought to.
            F|You ___ to try the biryani here. It's famous.|ought|Recommendation.
            F|We really ought to ___ (save) more money.|save|ought to + base verb.
            X|You ought go to bed early.|You ought to go to bed early.|ought TO.
            X|He oughts to apologise.|He ought to apologise.;He ought to apologize.|No -s.
            X|You don't ought to do that.|You ought not to do that.;You shouldn't do that.;You should not do that.|ought not to.
            X|We ought to leaving now.|We ought to leave now.|ought to + base verb.
            X|She ought to visited the doctor.|She ought to visit the doctor.;She ought to see the doctor.|ought to + base verb.
            X|You ought to not eat so much sugar.|You ought not to eat so much sugar.;You shouldn't eat so much sugar.|ought NOT to.
            M|Choose the sentence with the same meaning: 'You should rest.'|You ought to rest.|You ought rest.|You must not rest.|ought to = should.
            M|Choose the correct sentence.|We ought to book the tickets soon.|We ought book the tickets soon.|We oughts to book the tickets soon.|ought to + verb.
            M|Choose the correct negative.|You ought not to waste food.|You don't ought to waste food.|You ought to don't waste food.|ought not to.
            M|'The train ought to be here soon.' This means:|It will probably be here soon.|It must come or there's a problem with the law.|It came a long time ago.|ought to = probably.
            M|Choose the correct sentence.|I think you ought to tell her the truth.|I think you ought telling her the truth.|I think you ought to told her the truth.|ought to + base verb.
            A|You ought to drink more water.
            A|We ought to leave before it gets dark.
            A|She ought to be home by now.
            A|You ought not to shout at him.
            T|Use 'ought to'.|You should take a break.|You ought to take a break.|should → ought to.
            T|Use 'ought not to'.|You shouldn't worry so much.|You ought not to worry so much.|shouldn't → ought not to.
            T|Use 'ought to' for probability.|The shop will probably be open now.|The shop ought to be open now.|probably → ought to.
            T|Give advice with 'ought to'.|My tooth hurts a lot.|You ought to see a dentist.;You ought to go to the dentist.|ought to + verb.
            T|Change 'ought to' to 'should'.|We ought to recycle more.|We should recycle more.|ought to = should.
            C|It's raining. Take an umbrella.|It's raining, so you ought to take an umbrella.;You ought to take an umbrella because it's raining.|ought to.
            C|The food is cold. They should heat it.|The food is cold, so they ought to heat it.;They ought to heat the food because it's cold.|ought to.
            C|I left at five. I will probably arrive at seven.|I left at five, so I ought to arrive at seven.;I left at five, so I ought to be there at seven.|probability → ought to.
            O|Put the advice in order.|You've been working too hard lately.;You ought to take a few days off.;You ought not to check work emails at night.;And you really ought to get more sleep.|Problem, then three pieces of advice.
            W|A friend wants to get fit. Give three pieces of advice with ought to and ought not to.|You ought to walk every morning. You ought to eat more vegetables. You ought not to drink so many fizzy drinks.|18
            W|Write two sentences about things people in your city ought to do.|People ought to use public transport more. They ought not to throw rubbish in the river.|14
            F|Everyone ___ to learn basic first aid.|ought|ought to.
            X|She ought to not to be late.|She ought not to be late.;She shouldn't be late.;She should not be late.|ought not to.
            M|Choose the correct sentence.|The weather ought to improve by the weekend.|The weather ought improve by the weekend.|The weather ought to improves by the weekend.|ought to + base verb.
            A|You ought to read this book.
            """),
        B1Topic("gr-b1-supposed-to", 34, supposedTo, "You're supposed to wear a helmet. It was supposed to arrive at six.", """
            F|You're ___ to wear a helmet on a bike.|supposed;required|be supposed to = it's the rule.
            F|The train was supposed ___ arrive at 6, but it was late.|to|supposed TO.
            F|We ___ supposed to use our phones in class, but everyone does.|aren't;are not;'re not|Negative rule.
            F|This restaurant ___ supposed to be the best in town.|is;'s|People say it is.
            F|I ___ supposed to call my mother last night, but I forgot.|was|Past plan → was supposed to.
            F|You're supposed to ___ (take) your shoes off in the temple.|take|supposed to + base verb.
            F|What time ___ we supposed to be there?|are|Question: are we supposed to...?
            F|He was supposed to ___ (bring) the cake. Where is it?|bring|supposed to + base verb.
            F|The new phone ___ supposed to have a great camera.|is;'s|People say.
            F|The meeting ___ supposed to start at ten, but the manager was late.|was|Past plan.
            X|You suppose to wear a seat belt.|You're supposed to wear a seat belt.;You are supposed to wear a seat belt.|be + supposed.
            X|The meeting was supposed to starting at ten.|The meeting was supposed to start at ten.|supposed to + base verb.
            X|I'm supposed study tonight.|I'm supposed to study tonight.;I am supposed to study tonight.|supposed TO.
            X|We supposed to meet at five, but he forgot.|We were supposed to meet at five, but he forgot.|Past → were supposed to.
            X|You are not suppose to park here.|You are not supposed to park here.;You aren't supposed to park here.;You're not supposed to park here.|supposed (with -d).
            X|This film is supposed being funny.|This film is supposed to be funny.|supposed to be.
            M|'You're supposed to arrive at 9.' This means:|That's the rule or what people expect.|You arrived at 9 yesterday.|You can arrive any time.|supposed to = expected.
            M|'The bus was supposed to come at 8.' What probably happened?|It didn't come at 8.|It came exactly at 8.|There is no bus.|was supposed to = the plan didn't happen.
            M|Choose the correct sentence.|We're not supposed to eat in the lab.|We're not suppose to eat in the lab.|We not supposed to eat in the lab.|be + not + supposed to.
            M|Choose the correct question.|Are we supposed to bring anything?|Do we supposed to bring anything?|Are we suppose bring anything?|Are + we + supposed to?
            M|'This beach is supposed to be beautiful.' This means:|People say it's beautiful.|The beach must be beautiful by law.|I went there yesterday.|supposed to = people say.
            A|You're supposed to switch off your phone.
            A|We were supposed to leave at six.
            A|This hotel is supposed to be very good.
            A|What are we supposed to do now?
            T|Use 'be supposed to'.|The rule is: wear your ID card at work.|You're supposed to wear your ID card at work.;You are supposed to wear your ID card at work.;We're supposed to wear our ID card at work.|be supposed to.
            T|Use 'was supposed to'.|The plan was to finish yesterday. We didn't.|We were supposed to finish yesterday.|was / were supposed to.
            T|Use 'is supposed to'.|People say this phone is very fast.|This phone is supposed to be very fast.|is supposed to be.
            T|Make it negative.|You're supposed to talk in the library.|You aren't supposed to talk in the library.;You're not supposed to talk in the library.;You are not supposed to talk in the library.|not supposed to.
            T|Make a question.|We are supposed to pay at the counter.|Are we supposed to pay at the counter?|Are + we + supposed to?
            C|The plan was for Arun to call me. He didn't.|Arun was supposed to call me, but he didn't.|was supposed to.
            C|There's a rule. Visitors sign in at reception.|Visitors are supposed to sign in at reception.|are supposed to.
            C|Everyone says the new mall is huge.|The new mall is supposed to be huge.|is supposed to be.
            O|Put the conversation in order.|Where's Kiran? He was supposed to be here at four.;Maybe he forgot.;He's supposed to bring the projector!;Let's call him.|Problem, guess, why it matters, action.
            W|Write three rules at your workplace or school with 'be supposed to'.|We're supposed to arrive by nine. We're not supposed to eat at our desks. We're supposed to wear an ID card.|16
            W|Write about a plan that didn't happen. Use 'was / were supposed to'.|We were supposed to go to Ooty last weekend, but my father got sick.|12
            F|We ___ supposed to submit the form online, not on paper.|are;'re|Present rule.
            X|He is supposed to came at nine.|He is supposed to come at nine.;He's supposed to come at nine.|supposed to + base verb.
            M|Choose the correct sentence.|You weren't supposed to tell anyone!|You didn't suppose to tell anyone!|You weren't suppose tell anyone!|weren't supposed to.
            A|Isn't the bus supposed to stop here?
            """),
        B1Topic("gr-b1-allowed-let-make", 35, allowed, "We aren't allowed to... My parents let me... The coach made us...", """
            F|We aren't ___ to eat in the library.|allowed|be allowed to.
            F|My boss let me ___ (leave) early on Friday.|leave|let + person + base verb.
            F|The coach made us ___ (run) ten laps.|run|make + person + base verb.
            F|___ we allowed to take photos in the museum?|Are|Are we allowed to...?
            F|My parents didn't let me ___ (go) to the late show.|go|let + base verb.
            F|When I was young, I ___ allowed to watch TV on school nights.|wasn't;was not|Past → wasn't allowed to.
            F|The teacher made me ___ (rewrite) my essay.|rewrite|make + base verb.
            F|Visitors are not allowed ___ feed the animals.|to|allowed TO.
            F|Will you ___ me borrow your bike?|let|let + person + verb.
            F|The film was so sad it made everyone ___ (cry).|cry|make + base verb.
            X|My father let me to drive his car.|My father let me drive his car.|let + person + base verb.
            X|She made me to clean my room.|She made me clean my room.|make + person + base verb.
            X|We are not allow to smoke here.|We are not allowed to smoke here.;We aren't allowed to smoke here.;We're not allowed to smoke here.|allowed (with -ed).
            X|Are we allowed take pictures?|Are we allowed to take pictures?|allowed TO.
            X|My boss doesn't let us to work from home.|My boss doesn't let us work from home.;My boss does not let us work from home.|let + base verb.
            X|I was let to stay up late.|I was allowed to stay up late.|Passive → was allowed to.
            M|Choose the correct sentence.|My parents let me choose my own course.|My parents let me to choose my own course.|My parents let me choosing my own course.|let + base verb.
            M|Choose the correct sentence.|The manager made us work on Sunday.|The manager made us to work on Sunday.|The manager made us working on Sunday.|make + base verb.
            M|Choose the correct sentence.|Students are allowed to use calculators.|Students are allowed use calculators.|Students are allow to use calculators.|allowed to + verb.
            M|'My mother made me eat my vegetables.' This means:|I had to eat them.|She let me choose.|She ate them.|make = force.
            M|'My mother let me eat ice cream.' This means:|She gave me permission.|She forced me to eat it.|She didn't allow it.|let = permission.
            A|We weren't allowed to talk during the exam.
            A|My uncle let me drive his jeep.
            A|The teacher made us stay after class.
            A|Are dogs allowed in this park?
            T|Use 'let'.|My parents allowed me to go on the school trip.|My parents let me go on the school trip.|let + base verb.
            T|Use 'make'.|The guard forced us to open our bags.|The guard made us open our bags.|make + base verb.
            T|Use 'be allowed to'.|You can't park here.|You aren't allowed to park here.;You are not allowed to park here.;You're not allowed to park here.|be allowed to.
            T|Make a question with 'allowed'.|Can we bring food into the cinema?|Are we allowed to bring food into the cinema?|Are + we + allowed to?
            T|Change to the past.|We aren't allowed to use phones at work.|We weren't allowed to use phones at work.;We were not allowed to use phones at work.|weren't allowed to.
            C|My boss said I could take Friday off. I was happy.|My boss let me take Friday off, and I was happy.;I was happy because my boss let me take Friday off.|let.
            C|The school had a rule. We couldn't wear jewellery.|We weren't allowed to wear jewellery at school.;At school we weren't allowed to wear jewellery.|weren't allowed to.
            C|The joke was funny. Everyone laughed.|The joke made everyone laugh.|make + base verb.
            O|Put the paragraph in order.|My first boss was very strict.;He made us arrive at 8.30 every day.;We weren't allowed to leave before six.;But he sometimes let us go early on Fridays.|Topic, force, rule, permission.
            W|Write about rules in your home when you were a child, with let, make and allowed to.|My parents let me play outside after school. They made me do my homework first. I wasn't allowed to watch TV after nine.|18
            W|Write two rules at a hospital or a temple with 'not allowed to'.|You aren't allowed to wear shoes inside the temple. Visitors aren't allowed to take photos.|12
            F|Sad music always makes me ___ (feel) calm.|feel|make + base verb.
            X|They didn't allowed us to enter.|They didn't allow us to enter.;They did not allow us to enter.;We weren't allowed to enter.|didn't + allow.
            M|Choose the correct sentence.|Will they let us sit in the front row?|Will they let us to sit in the front row?|Will they allowed us to sit in the front row?|let + base verb.
            A|Nobody is allowed to enter without a pass.
            """),
    )
}
