package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section E part 2 (syllabus 36–41): polite requests, present deduction, possibility, should have and could have. */
internal object B1GrammarModals2 {

    private val doYouMind = rule("b1-would-you-mind", "Would you mind...? Do you mind if...?", B1, QUESTIONS_NEGATIVES,
        "These are very polite ways to ask someone to do something, or to ask for permission.",
        """
        Asking someone to do something: Would you mind + -ing? Would you mind closing the window?
        Asking for permission: Do you mind if I + present? Do you mind if I open the window? / Would you mind if I opened the window? (more polite)
        Careful with the answers: 'mind' means 'object to'. So 'No, not at all' / 'No, go ahead' = Yes, you can / Yes, I'll do it.
        Refusing politely: 'Actually, I'd rather you didn't.' / 'Sorry, I'm a bit busy right now.'
        """,
        listOf("Would you mind waiting a moment?", "Do you mind if I sit here?", "Would you mind turning the music down?", "No, not at all. Go ahead."),
        listOf("Would you mind to close the door?" to "mind + -ing: Would you mind closing the door?",
            "Do you mind if I will use your phone?" to "if + present: Do you mind if I use your phone?",
            "A: Do you mind if I sit here? B: Yes, sit down." to "'Yes' means 'I object'. Say: No, not at all / No, go ahead."),
        "Offices, trains, restaurants, neighbours — anywhere you want to be polite.",
        "Would you mind + -ing? (you do it). Do you mind if I + present? (I do it). Answer 'No' to say OK.")

    private val mustDeduction = rule("b1-must-deduction", "must for deduction (present)", B1, MODALS,
        "Use must + verb when you are almost sure that something is true, because of the evidence.",
        """
        You've been travelling all day. You must be tired. (I'm sure you are.)
        The lights are on. They must be at home.
        She must have a lot of money — look at her car! (have = own)
        must be + -ing for actions now: He isn't answering. He must be driving.
        This 'must' is not about rules. It shows that you are making a logical guess.
        """,
        listOf("You must be hungry after that long walk.", "That must be the postman at the door.", "They must live near here — they walk to work.", "She must be working late again."),
        listOf("You must to be tired." to "must + base verb: You must be tired.",
            "He must is very rich." to "must + base verb: He must be very rich.",
            "She must sleeping — her light is off." to "must be + -ing: She must be sleeping."),
        "Guessing from what you see or hear: people's feelings, where people are, what is happening.",
        "Almost sure it's true → must + verb.")

    private val cantDeduction = rule("b1-cant-deduction", "can't for deduction (present)", B1, MODALS,
        "Use can't + verb when you are almost sure that something is NOT true.",
        """
        That can't be Rahul — he's in Dubai this week. (I'm sure it isn't him.)
        You can't be hungry. You've just eaten a huge lunch.
        It can't be very expensive — it's in the sale.
        The opposite of must (sure it's true) is can't (sure it isn't true) — not 'mustn't'.
        couldn't is also possible: It couldn't be him.
        """,
        listOf("That can't be the right address.", "She can't be at work — it's Sunday.", "You can't be serious!", "He can't know about it. Nobody told him."),
        listOf("He mustn't be at home; his car isn't here." to "Sure it isn't true → He can't be at home.",
            "That can't to be true." to "can't + base verb: That can't be true.",
            "She can't is your sister — she looks so different!" to "can't + base verb: She can't be your sister."),
        "Reacting to surprising news, checking information, solving small mysteries.",
        "Sure it's true → must. Sure it's not true → can't.")

    private val possibility = rule("b1-might-may-could-present", "might, may, could: present possibility", B1, MODALS,
        "Use might, may or could + verb when you think something is possibly true now, but you're not sure.",
        """
        Where's Anita? — She might be in the canteen. / She may be in a meeting. / She could be at lunch.
        might / may / could be + -ing: He might be sleeping.
        Negative: She might not know. / She may not be at home. (NOT 'could not' for possibility — couldn't means 'it's impossible'.)
        Compare the strength: must (almost sure yes) → might / may / could (maybe) → can't (almost sure no).
        """,
        listOf("He might be stuck in traffic.", "The keys may be in your other bag.", "That could be the answer.", "She might not be at home."),
        listOf("He mights be at the gym." to "No -s: He might be.",
            "Maybe he might be late." to "Don't use both: He might be late / Maybe he'll be late.",
            "She could not be at home; I'm not sure." to "Not sure → She might not be at home (couldn't = impossible)."),
        "Guessing when you're not sure: where people are, why something happened, what something is.",
        "Not sure → might / may / could + verb. Not sure (negative) → might not / may not.")

    private val shouldHave = rule("b1-should-have", "should have and shouldn't have", B1, MODALS,
        "Use should have + past participle to talk about a mistake in the past: it was a good idea, but you didn't do it.",
        """
        should have + past participle: I should have left earlier. (I didn't leave early. That was a mistake.)
        shouldn't have + past participle: You shouldn't have shouted at him. (You shouted. That was wrong.)
        Spoken form: should've /ˈʃʊdəv/. Write 'should have', not 'should of'.
        It's used for regrets (about you) and criticism (about others).
        """,
        listOf("I should have studied harder.", "You shouldn't have spent all your money.", "We should have booked a table.", "He should have told us the truth."),
        listOf("I should of called you." to "Write 'should have': I should have called you.",
            "You should have came earlier." to "should have + past participle: come.",
            "I should had listened to my mother." to "should HAVE + past participle."),
        "Talking about regrets and mistakes, apologising, giving feedback.",
        "should have / shouldn't have + past participle = a past mistake.")

    private val couldHave = rule("b1-could-have", "could have (missed chances)", B1, MODALS,
        "Use could have + past participle for something that was possible in the past but didn't happen.",
        """
        Missed chance: I could have gone to university, but I started working. (It was possible; I didn't.)
        A danger that didn't happen: Be careful! You could have hurt yourself.
        A suggestion about the past: You could have asked me for help! (= why didn't you?)
        Negative: I couldn't have done it without you. (= it was impossible without your help.)
        """,
        listOf("We could have taken the train, but we drove.", "You could have told me you were coming!", "That was dangerous — you could have fallen.", "I couldn't have finished without your help."),
        listOf("I could went to the party, but I was tired." to "could have + past participle: I could have gone.",
            "You could have call me." to "Past participle: You could have called me.",
            "She could of won the race." to "Write 'could have': She could have won."),
        "Talking about choices, missed chances, lucky escapes and things people could have done.",
        "could have + past participle = it was possible, but it didn't happen.")

    val rules = listOf(doYouMind, mustDeduction, cantDeduction, possibility, shouldHave, couldHave)

    val topics = listOf(
        B1Topic("gr-b1-would-you-mind", 36, doYouMind, "Would you mind waiting? Do you mind if I sit here?", """
            F|Would you mind ___ (close) the window? It's cold.|closing|Would you mind + -ing.
            F|Do you mind if I ___ (open) the door?|open|Do you mind if I + present.
            F|Would you mind ___ (turn) the music down a little?|turning|mind + -ing.
            F|A: Do you mind if I sit here? B: No, ___ at all.|not|No, not at all = it's fine.
            F|Would you mind ___ (wait) outside for a minute?|waiting|mind + -ing.
            F|Do you mind ___ I use your charger?|if|Do you mind if I...?
            F|Would you mind ___ (not / smoke) here?|not smoking|mind + not + -ing.
            F|Would you mind if I ___ (leave) a bit early today?|left|Would you mind if I + past (more polite).
            F|Would you mind ___ (help) me with this box?|helping|mind + -ing.
            F|Do you mind if we ___ (start) the meeting now?|start|if + present.
            X|Would you mind to switch off the light?|Would you mind switching off the light?|mind + -ing.
            X|Do you mind if I will use your phone?|Do you mind if I use your phone?|if + present.
            X|Would you mind open the window?|Would you mind opening the window?|mind + -ing.
            X|Do you mind if I borrowing your pen?|Do you mind if I borrow your pen?|if I + present.
            X|Would you mind to not talk so loudly?|Would you mind not talking so loudly?|mind + not + -ing.
            X|Do you mind I sit here?|Do you mind if I sit here?|Do you mind IF...
            M|Your colleague asks, 'Do you mind if I open the window?' You agree. You say:|No, not at all.|Yes, I mind.|Yes, please don't.|'No' = it's fine.
            M|Choose the correct request.|Would you mind speaking more slowly?|Would you mind to speak more slowly?|Would you mind speak more slowly?|mind + -ing.
            M|Choose the correct question.|Do you mind if I take a photo?|Do you mind if I took a photo yesterday?|Do you mind I take a photo?|Do you mind if I + present.
            M|'Would you mind moving your bag?' The speaker wants:|you to move your bag|to move your own bag|to know if you like bags|Would you mind + -ing = please do it.
            M|Choose the polite refusal.|Actually, I'd rather you didn't.|No, not at all.|No, go ahead.|Refusing politely.
            A|Would you mind waiting here for a moment?
            A|Do you mind if I join you?
            A|Would you mind turning off the fan?
            A|No, not at all. Go ahead.
            T|Make it more polite with 'Would you mind'.|Close the door.|Would you mind closing the door?|Would you mind + -ing?
            T|Ask for permission with 'Do you mind if I'.|Can I use your laptop?|Do you mind if I use your laptop?|Do you mind if I + present?
            T|Make it more polite with 'Would you mind'.|Please move your car.|Would you mind moving your car?|mind + -ing.
            T|Ask for permission with 'Would you mind if I'.|Can I bring a friend?|Would you mind if I brought a friend?|Would you mind if I + past?
            T|Make it more polite.|Don't play music after ten.|Would you mind not playing music after ten?|mind + not + -ing.
            C|I want to sit next to you. I ask politely.|Do you mind if I sit next to you?;Would you mind if I sat next to you?|Do you mind if I...?
            C|Your neighbour's dog is barking. You want them to bring it inside.|Would you mind bringing your dog inside?|Would you mind + -ing?
            C|You want a stranger to take a photo of your family.|Would you mind taking a photo of us?;Would you mind taking a photo of my family?|Would you mind + -ing?
            O|Put the conversation in order.|Excuse me, would you mind moving your bag?;Oh, sorry! Is this seat free?;Yes, do you mind if I sit here?;No, not at all. Go ahead.|Request, apology, permission, answer.
            W|Write two polite requests you could make on a long train journey: one with 'Would you mind' and one with 'Do you mind if I'.|Would you mind keeping an eye on my bag? Do you mind if I open the window a little?|14
            W|Write a polite request to a colleague and a polite way to say no to a request.|Would you mind checking my report before lunch? Sorry, I'm a bit busy right now.|12
            F|Would you mind ___ (repeat) the question, please?|repeating|mind + -ing.
            X|Would you mind if I will leave early?|Would you mind if I left early?;Do you mind if I leave early?|Would you mind if I + past.
            M|Choose the correct sentence.|Would you mind not standing in the doorway?|Would you mind don't stand in the doorway?|Would you mind to not stand in the doorway?|mind + not + -ing.
            A|Do you mind if I make a phone call?
            """),
        B1Topic("gr-b1-must-deduction", 37, mustDeduction, "You must be tired. That must be the postman.", """
            F|You've been travelling all day. You ___ be exhausted.|must|Almost sure → must.
            F|The lights are on. They must ___ (be) at home.|be|must + base verb.
            F|He isn't answering his phone. He must ___ (drive).|be driving|must be + -ing.
            F|Look at her car! She ___ have a lot of money.|must|Evidence → must.
            F|There's someone at the door. It must ___ (be) the delivery man.|be|must + be.
            F|You must ___ (feel) proud of your daughter.|feel;be feeling|must + verb.
            F|Listen to that noise on the roof. It must ___ (rain).|be raining|must be + -ing.
            F|They speak perfect Malayalam. They must ___ (come) from Kerala.|come|must + base verb.
            F|You got the job? You must be ___ (delight)!|delighted|must be + adjective.
            F|Everyone is laughing. The film must ___ (be) funny.|be|must + be.
            X|You must to be tired.|You must be tired.|must + base verb.
            X|He must is very rich.|He must be very rich.|must + base verb.
            X|She must sleeping — her light is off.|She must be sleeping — her light is off.;She must be asleep — her light is off.|must be + -ing.
            X|They must lives nearby.|They must live nearby.|must + base verb.
            X|You must be knowing my brother.|You must know my brother.|know is a state → must know.
            X|It musts be the wrong number.|It must be the wrong number.|No -s on must.
            M|'He's been working for twelve hours. He must be tired.' This means:|I'm almost sure he's tired.|He has to be tired; it's a rule.|He was tired yesterday.|must = logical guess.
            M|Choose the correct sentence.|That must be your brother. He looks just like you.|That must is your brother.|That must being your brother.|must + be.
            M|Choose the correct sentence.|She must be studying. Her door is closed.|She must studying. Her door is closed.|She must to study. Her door is closed.|must be + -ing.
            M|Your friend is shivering. You say:|You must be cold.|You must to be cold.|You must being cold.|must + be.
            M|Which 'must' is a guess, not a rule?|It must be nearly midnight.|You must wear a seat belt.|Students must arrive by nine.|Guess about time.
            A|You must be very happy.
            A|That must be the right house.
            A|He must be working from home today.
            A|They must have a big family.
            T|Make a deduction with 'must'.|I'm sure she is at the gym. Her bag isn't here.|She must be at the gym.|must + be.
            T|Make a deduction with 'must'.|I'm sure you know Arjun. Everyone knows him.|You must know Arjun.|must + verb.
            T|Make a deduction with 'must be + -ing'.|I'm sure they are having a party. Listen to the music!|They must be having a party.|must be + -ing.
            T|React with 'must'.|My friend: 'I've just run a marathon.'|You must be exhausted!;You must be tired!;You must be very tired!|must + be + adjective.
            T|React with 'must'.|My colleague: 'I haven't eaten all day.'|You must be hungry!;You must be starving!;You must be very hungry!|must be + adjective.
            C|The restaurant is always full. The food is very good, I'm sure.|The food must be very good because the restaurant is always full.;The restaurant is always full, so the food must be very good.|must.
            C|Her eyes are red. She's crying, I'm sure.|She must be crying because her eyes are red.;Her eyes are red, so she must be crying.;Her eyes are red. She must be crying.|must be + -ing.
            C|He's been to 40 countries. He loves travelling, I'm sure.|He must love travelling because he's been to 40 countries.;He's been to 40 countries, so he must love travelling.|must + verb.
            O|Put the conversation in order.|Is that Neha's phone ringing?;It must be. It's her ringtone.;She must be in the meeting room.;I'll take it to her.|Question, guess, second guess, action.
            W|Look at a busy café at 9 a.m. Write three deductions with 'must'.|The coffee must be good here. Most people must be office workers. They must be in a hurry.|16
            W|Your friend says, 'I've just won a cooking competition!' Write two reactions with 'must'.|You must be so proud! You must be a great cook!|10
            F|Our neighbours aren't here. They must ___ (be) on holiday.|be|must + be.
            X|You must are joking!|You must be joking!|must + be.
            M|Choose the correct sentence.|This bag must belong to the teacher.|This bag must belongs to the teacher.|This bag must to belong to the teacher.|must + base verb.
            A|You must be Ravi's sister.
            """),
        B1Topic("gr-b1-cant-deduction", 38, cantDeduction, "That can't be Rahul — he's in Dubai.", """
            F|That ___ be Rahul. He's in Dubai this week.|can't;cannot;couldn't|Sure it's not true → can't.
            F|You can't ___ (be) hungry. You've just eaten.|be|can't + base verb.
            F|It can't ___ (be) very expensive. It's in the sale.|be|can't + be.
            F|She ___ be at work. It's Sunday.|can't;cannot|Sure not → can't.
            F|He can't ___ (know) about the party. Nobody told him.|know|can't + base verb.
            F|That ___ be the right answer. It doesn't make sense.|can't;cannot|Sure not → can't.
            F|You ___ be serious! A holiday in Antarctica?|can't;cannot|Surprise → can't.
            F|They can't ___ (live) here. The house is empty.|live|can't + base verb.
            F|This can't ___ (be) my bag. Mine is blue.|be|can't + be.
            F|It's only 7 o'clock. The shop ___ be closed yet.|can't;cannot|Sure not → can't.
            X|He mustn't be at home; his car isn't here.|He can't be at home; his car isn't here.;He cannot be at home; his car isn't here.|Sure not → can't (not mustn't).
            X|That can't to be true.|That can't be true.;That cannot be true.|can't + base verb.
            X|She can't is your sister.|She can't be your sister.;She cannot be your sister.|can't + base verb.
            X|You can't being tired already.|You can't be tired already.;You cannot be tired already.|can't + be.
            X|It doesn't can be him.|It can't be him.;It cannot be him.;It couldn't be him.|can't + be.
            X|They mustn't be married. They've only just met.|They can't be married. They've only just met.;They cannot be married. They've only just met.|Sure not → can't.
            M|What is the opposite of 'He must be at home'?|He can't be at home.|He mustn't be at home.|He doesn't must be at home.|must ↔ can't.
            M|Choose the correct sentence.|That can't be right.|That can't is right.|That mustn't be right.|can't + be.
            M|'She can't be 40.' This means:|I'm sure she isn't 40.|She is not allowed to be 40.|She isn't able to be 40.|can't = sure it's not true.
            M|Choose the correct reaction to 'I've finished all the work.'|You can't be finished already!|You mustn't be finished already!|You don't can be finished already!|can't be = surprise / disbelief.
            M|Choose the correct sentence.|He can't be the manager. He's too young.|He mustn't be the manager. He's too young.|He can't being the manager. He's too young.|can't + be.
            A|That can't be the right bus.
            A|You can't be serious.
            A|She can't be at home now.
            A|It can't be true.
            T|Make a deduction with 'can't'.|I'm sure it isn't his car. He doesn't have a car.|It can't be his car.;It cannot be his car.|can't + be.
            T|Make a deduction with 'can't'.|I'm sure you aren't cold. It's 35 degrees!|You can't be cold.;You cannot be cold.|can't + be.
            T|Change to the opposite.|She must be at the office.|She can't be at the office.;She cannot be at the office.|must ↔ can't.
            T|Change to the opposite.|That can't be your phone.|That must be your phone.|can't ↔ must.
            T|React with 'can't'.|Your friend: 'This old bike costs 50,000 rupees.'|It can't cost that much!;It can't be that expensive!;That can't be right!|can't + verb.
            C|The restaurant is empty. I'm sure the food isn't good.|The food can't be very good because the restaurant is empty.;The restaurant is empty, so the food can't be very good.|can't.
            C|He's only 12. I'm sure he isn't the driver.|He can't be the driver because he's only 12.;He's only 12, so he can't be the driver.|can't.
            C|You've lived here for ten years. I'm sure you aren't lost.|You can't be lost because you've lived here for ten years.;You've lived here for ten years, so you can't be lost.|can't.
            O|Put the conversation in order.|Is that Priya over there?;It can't be. She's in Mumbai.;But it looks just like her.;It must be her sister, then.|Question, can't, doubt, must.
            W|Write three deductions about a person you see in a photo with must and can't.|He must be a doctor — he's wearing a white coat. He can't be very old. He must be busy.|16
            W|Your friend says the cinema ticket costs 2,000 rupees. Write two reactions with 'can't'.|That can't be right! It can't cost that much.|8
            F|You ___ be tired. You slept for ten hours!|can't;cannot|Sure not → can't.
            X|This mustn't be the right road. It isn't on the map.|This can't be the right road. It isn't on the map.;This cannot be the right road. It isn't on the map.|Sure not → can't.
            M|Choose the correct sentence.|It can't be lunchtime already!|It can't is lunchtime already!|It mustn't be lunchtime already!|can't + be.
            A|They can't be brothers.
            """),
        B1Topic("gr-b1-might-may-could-present", 39, possibility, "He might be stuck in traffic. It could be the answer.", """
            F|Where's Anita? — She ___ be in the canteen. I'm not sure.|might;may;could|Not sure → might / may / could.
            F|He might ___ (be) stuck in traffic.|be|might + base verb.
            F|Don't call now. She might ___ (sleep).|be sleeping|might be + -ing.
            F|The keys ___ be in your other bag. Have a look.|might;may;could|Possibility.
            F|I'm not sure, but this ___ be the answer.|might;may;could|Possibility.
            F|He ___ not know about the meeting. Tell him.|might;may|might not / may not.
            F|Bring a jacket. It ___ get cold tonight.|might;may;could|Possibility.
            F|She may ___ (be) at home now, or she may still be at work.|be|may + be.
            F|That noise ___ be the neighbours' TV.|might;may;could|Possibility.
            F|They ___ not be at home. The house looks dark.|might;may|might not / may not.
            X|He mights be at the gym.|He might be at the gym.|No -s on might.
            X|Maybe he might be late.|He might be late.;Maybe he'll be late.;Maybe he will be late.|Don't use both maybe and might.
            X|She could not be at home; I'm not sure.|She might not be at home; I'm not sure.;She may not be at home; I'm not sure.|Not sure → might not.
            X|It might to rain this afternoon.|It might rain this afternoon.|might + base verb.
            X|They may are on holiday.|They may be on holiday.|may + base verb.
            X|He might working late.|He might be working late.|might be + -ing.
            M|Choose the correct sentence.|She might be in a meeting.|She might is in a meeting.|She mights be in a meeting.|might + be.
            M|Which is the most sure?|He must be at home.|He might be at home.|He could be at home.|must > might / could.
            M|Choose the correct negative.|He may not know the answer.|He may doesn't know the answer.|He couldn't know, maybe.|may not + verb.
            M|Choose the correct sentence.|It could be a mistake.|It could is a mistake.|It could to be a mistake.|could + be.
            M|'She might be ill.' This means:|Perhaps she is ill.|She is definitely ill.|She was ill last week.|might = perhaps.
            A|He might be on the train.
            A|It may be closed today.
            A|That could be our taxi.
            A|She might not be awake yet.
            T|Use 'might'.|Perhaps he is at the bank.|He might be at the bank.|might + be.
            T|Use 'may not'.|Perhaps they don't know the way.|They may not know the way.|may not + verb.
            T|Use 'could'.|Perhaps it's the battery.|It could be the battery.|could + be.
            T|Use 'might be + -ing'.|Perhaps she is having lunch.|She might be having lunch.|might be + -ing.
            T|Make it less sure.|He must be at work.|He might be at work.;He may be at work.;He could be at work.|must → might / may / could.
            C|I don't know where Ravi is. Perhaps he's in the garden.|Ravi might be in the garden.;Ravi may be in the garden.;Ravi could be in the garden.|might.
            C|The phone is ringing. Perhaps it's my boss.|It might be my boss.;It may be my boss.;It could be my boss.|might / may / could.
            C|I'm not sure. Perhaps the shop isn't open on Mondays.|The shop might not be open on Mondays.;The shop may not be open on Mondays.|might not / may not.
            O|Put the conversation in order.|Why isn't Sameer here?;He might be stuck in traffic.;Or he may not know about the meeting.;Let's call him.|Question, guess, another guess, action.
            W|Your friend is not answering her phone. Write three possible reasons with might, may and could.|She might be driving. She may be in a meeting. Her phone could be on silent.|14
            W|Write two sentences about what the weather might do this week.|It might rain on Tuesday. It may be cooler at the weekend.|10
            F|You ___ be right. I'm not sure.|might;may;could|Possibility.
            X|He could not be ill; maybe he's just tired.|He might not be ill; maybe he's just tired.;He may not be ill; maybe he's just tired.|Not sure → might not.
            M|Choose the correct sentence.|That might be the answer.|That might is the answer.|That might being the answer.|might + be.
            A|We might be a little late.
            """),
        B1Topic("gr-b1-should-have", 40, shouldHave, "I should have left earlier. You shouldn't have shouted.", """
            F|I missed the bus. I should ___ left earlier.|have|should HAVE + past participle.
            F|You shouldn't have ___ (spend) all your money.|spent|spend → spent.
            F|We should have ___ (book) a table. The restaurant is full.|booked|should have + past participle.
            F|He ___ have told us the truth.|should|should have = it was the right thing.
            F|I failed the test. I ___ have studied harder.|should|should have.
            F|You shouldn't have ___ (eat) so much. Now you feel sick.|eaten|eat → eaten.
            F|They should have ___ (call) the police.|called|should have + past participle.
            F|I ___ (not / say) that. I'm sorry.|shouldn't have said;should not have said|shouldn't have + past participle.
            F|We should have ___ (take) the train. The traffic is terrible.|taken|take → taken.
            F|She should have ___ (wear) a jacket. She's freezing.|worn|wear → worn.
            X|I should of called you.|I should have called you.;I should've called you.|Write should have.
            X|You should have came earlier.|You should have come earlier.;You should've come earlier.|come (past participle).
            X|I should had listened to my mother.|I should have listened to my mother.;I should've listened to my mother.|should HAVE.
            X|You shouldn't have tell him.|You shouldn't have told him.;You should not have told him.|tell → told.
            X|We should have go to the doctor.|We should have gone to the doctor.;We should've gone to the doctor.|go → gone.
            X|He should have not driven so fast.|He shouldn't have driven so fast.;He should not have driven so fast.|shouldn't have.
            M|'I should have saved more money.' This means:|I didn't save enough, and that was a mistake.|I saved a lot of money.|I'm going to save money.|should have = past mistake.
            M|Choose the correct sentence.|You should have asked me first.|You should have ask me first.|You should of asked me first.|should have + past participle.
            M|Choose the correct sentence.|We shouldn't have left the door open.|We shouldn't had left the door open.|We should have not leave the door open.|shouldn't have + past participle.
            M|Choose the best sentence. You forgot your friend's birthday.|I should have remembered your birthday.|I should remember your birthday yesterday.|I must have remembered your birthday.|Regret → should have.
            M|Choose the correct sentence.|They should have checked the address.|They should have check the address.|They should checked the address.|should have + checked.
            A|I should have brought an umbrella.
            A|You shouldn't have said that.
            A|We should have left earlier.
            A|He should have asked for help.
            T|Use 'should have'.|I didn't wear sunscreen. Now I'm burnt.|I should have worn sunscreen.;I should've worn sunscreen.|should have + past participle.
            T|Use 'shouldn't have'.|I drank too much coffee. Now I can't sleep.|I shouldn't have drunk so much coffee.;I should not have drunk so much coffee.;I shouldn't have drunk too much coffee.|shouldn't have + past participle.
            T|Use 'should have'.|You didn't tell me. That was wrong.|You should have told me.;You should've told me.|should have + told.
            T|Use 'shouldn't have'.|He lent his car to a stranger. That was a bad idea.|He shouldn't have lent his car to a stranger.;He should not have lent his car to a stranger.|shouldn't have + lent.
            T|Use 'should have'.|We didn't check the weather before the trek.|We should have checked the weather before the trek.;We should've checked the weather before the trek.|should have + checked.
            C|I didn't charge my phone. Now it's dead.|I should have charged my phone.;I should've charged my phone.|Regret → should have.
            C|She shouted at her assistant. It wasn't fair.|She shouldn't have shouted at her assistant.;She should not have shouted at her assistant.|Criticism → shouldn't have.
            C|We didn't buy tickets online. Now the queue is huge.|We should have bought tickets online.;We should've bought tickets online.|should have + bought.
            O|Put the apology in order.|I'm really sorry about yesterday.;I shouldn't have said those things.;I should have listened to you.;Can we talk tonight?|Apology, regret 1, regret 2, suggestion.
            W|Write about a mistake you made recently. Use should have and shouldn't have.|Last week I missed an important call. I shouldn't have left my phone on silent. I should have checked it after lunch.|16
            W|A friend left their bag in a taxi. Write two sentences of friendly criticism.|You should have checked the seat before you got out. You shouldn't have put it on the floor.|14
            F|You ___ have waited for me. I was only five minutes late!|should|Criticism → should have.
            X|I should have tooken a photo.|I should have taken a photo.;I should've taken a photo.|take → taken.
            M|Choose the correct sentence.|You shouldn't have paid so much.|You shouldn't have pay so much.|You shouldn't paid so much.|shouldn't have + paid.
            A|They should have told us earlier.
            """),
        B1Topic("gr-b1-could-have", 41, couldHave, "We could have taken the train. You could have hurt yourself!", """
            F|We ___ have taken the train, but we decided to drive.|could|could have = it was possible.
            F|You could have ___ (tell) me you were coming!|told|tell → told.
            F|That was dangerous — you could have ___ (fall).|fallen|fall → fallen.
            F|I couldn't have ___ (finish) without your help.|finished|couldn't have = impossible.
            F|She could have ___ (become) a doctor, but she chose music.|become|become → become.
            F|Why did you walk? You could have ___ (take) an auto.|taken|take → taken.
            F|We played badly. We could have ___ (win) the match.|won|win → won.
            F|You could have ___ (ask) me for help.|asked|could have + past participle.
            F|Be careful! You ___ have hit that cyclist.|could|A danger that didn't happen.
            F|I could have ___ (buy) it cheaper online.|bought|buy → bought.
            X|I could went to the party, but I was tired.|I could have gone to the party, but I was tired.;I could've gone to the party, but I was tired.|could have + past participle.
            X|You could have call me.|You could have called me.;You could've called me.|called.
            X|She could of won the race.|She could have won the race.;She could've won the race.|Write could have.
            X|We could had stayed longer.|We could have stayed longer.;We could've stayed longer.|could HAVE.
            X|You could have broke your leg!|You could have broken your leg!;You could've broken your leg!|break → broken.
            X|I couldn't have do it without you.|I couldn't have done it without you.;I could not have done it without you.|do → done.
            M|'I could have studied medicine.' This means:|It was possible, but I didn't.|I studied medicine.|I will study medicine.|could have = missed chance.
            M|Choose the correct sentence.|You could have hurt yourself!|You could hurt yourself yesterday!|You could have hurted yourself!|could have + hurt.
            M|Choose the correct sentence.|We could have gone to Goa instead.|We could have went to Goa instead.|We could go to Goa instead last year.|could have + gone.
            M|Your friend carried a heavy box alone. You say:|You could have asked me to help!|You could ask me to help yesterday!|You must have asked me to help!|could have = why didn't you?
            M|'I couldn't have done it without you.' This means:|Your help was necessary.|I didn't need your help.|I did it alone.|couldn't have = impossible.
            A|We could have stayed at home.
            A|You could have told me earlier.
            A|He could have been a great cricketer.
            A|I couldn't have managed without you.
            T|Use 'could have'.|It was possible to take a taxi, but we walked.|We could have taken a taxi.;We could've taken a taxi.|could have + past participle.
            T|Use 'could have' (criticism).|Why didn't you call me?|You could have called me.;You could've called me.|could have = why didn't you?
            T|Use 'could have' (danger).|You almost had an accident!|You could have had an accident!;You could've had an accident!|could have + had.
            T|Use 'couldn't have'.|Your help was necessary for me to pass.|I couldn't have passed without your help.;I could not have passed without your help.|couldn't have.
            T|Use 'could have'.|It was possible for her to go to university abroad. She stayed in India.|She could have gone to university abroad.;She could've gone to university abroad.|could have + gone.
            C|I didn't apply for the job. I had a good chance.|I could have got the job.;I could have applied for the job.|Missed chance.
            C|He drove too fast. He was lucky — no accident.|He could have had an accident.;He could have crashed.|Danger that didn't happen.
            C|You came by bus. My car was free.|You could have used my car.;You could have borrowed my car.;You could have taken my car.|Option you didn't use.
            O|Put the conversation in order.|I walked all the way home last night.;Why? You could have called me.;My phone was dead.;You could have borrowed someone's phone!|Event, criticism, reason, another option.
            W|Write about a missed chance in your life with 'could have'.|I could have learnt the piano as a child, but I preferred cricket.|10
            W|Your friend tried to fix the electricity alone. Write two sentences with 'could have'.|You could have hurt yourself! You could have called an electrician.|10
            F|They left late. They ___ have arrived much earlier.|could|could have = it was possible.
            X|You could have saw the sunrise from the roof.|You could have seen the sunrise from the roof.;You could've seen the sunrise from the roof.|see → seen.
            M|Choose the correct sentence.|I could have done better in the exam.|I could have did better in the exam.|I could done better in the exam.|could have + done.
            A|Things could have been much worse.
            """),
    )
}
