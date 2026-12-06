package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section C (syllabus 20–28): modals (beyond the B1 modal topics). */
internal object B2GrammarModals {

    private val mustHave = rule("b2-must-cant-have", "must have and can't have (past deduction)", B2, MODALS,
        "Use must have / can't have + past participle to make logical guesses about the past.",
        """
        must have + past participle: almost sure it happened. The ground is wet. It must have rained.
        can't have / couldn't have + past participle: almost sure it didn't happen. She can't have seen us — she didn't wave.
        The opposite of must have is can't have — NOT mustn't have.
        Continuous form: He must have been sleeping when you called.
        Spoken: must've /ˈmʌstəv/. Write 'must have', never 'must of'.
        """,
        listOf("You must have been really tired after the trip.", "He can't have finished already — he only started an hour ago.", "Someone must have taken my umbrella.", "They couldn't have known about the surprise."),
        listOf("She mustn't have heard me." to "Sure it didn't happen → She can't have heard me.",
            "He must have forget his keys." to "Past participle: He must have forgotten his keys.",
            "They must of left early." to "Write 'have': They must have left early."),
        "Solving everyday mysteries, reacting to news, explaining what probably happened.",
        "Sure it happened → must have done · Sure it didn't happen → can't / couldn't have done.")

    private val mightHave = rule("b2-might-could-have", "might, may and could have (past possibility)", B2, MODALS,
        "Use might / may / could have + past participle when you think something possibly happened, but you're not sure.",
        """
        might have / may have / could have + past participle: possibly happened. He might have missed the bus.
        might not have / may not have: possibly didn't happen. She may not have received my email.
        Do NOT use 'couldn't have' for 'possibly not' — couldn't have means 'impossible'.
        could have also means 'it was possible, but it didn't happen': You could have been killed!
        """,
        listOf("I'm not sure where Arjun is. He might have gone home.", "The letter may have got lost in the post.", "She could have left her bag in the taxi.", "They might not have heard the news yet."),
        listOf("He might has gone to the gym." to "might have + past participle: He might have gone.",
            "She couldn't have got my message; I'm not sure." to "Not sure → She might not have got my message.",
            "Maybe he may have forgotten." to "Use one: He may have forgotten / Maybe he forgot."),
        "Guessing what happened when you are not sure: lost items, late friends, missing messages.",
        "Not sure it happened → might / may / could have done · Not sure it didn't → might / may not have done.")

    private val neednt = rule("b2-neednt-have-didnt-need", "needn't have vs didn't need to", B2, MODALS,
        "needn't have done = you did it, but it wasn't necessary. didn't need to do = it wasn't necessary (and usually you didn't do it).",
        """
        needn't have + past participle: I needn't have cooked so much food — only three people came. (I cooked; it was unnecessary.)
        didn't need to + verb: I didn't need to cook — we ate out. (No need, so I didn't cook.)
        didn't need to can also be used when you did it, if the context shows this: I didn't need to take a taxi, but I did.
        didn't have to works like didn't need to.
        """,
        listOf("You needn't have brought a present — but thank you!", "We didn't need to book; the restaurant was empty.", "I needn't have worried. The exam was easy.", "She didn't have to wait long for the bus."),
        listOf("I needn't to have bought milk." to "needn't have + past participle: I needn't have bought milk.",
            "We didn't need to hurry, so we hurried a lot." to "If you hurried, use: We needn't have hurried.",
            "You needn't have came early." to "Past participle: You needn't have come early."),
        "Thanking people for gifts, talking about wasted effort, saying something was unnecessary.",
        "needn't have done = did it, unnecessary · didn't need to do = not necessary (usually not done).")

    private val mightAsWell = rule("b2-might-as-well-could-do-with", "might as well, may as well, could do with", B2, MODALS,
        "might as well / may as well suggest doing something because there is no better option. could do with means 'need' or 'would like'.",
        """
        might / may as well + base verb: There's nothing on TV. We might as well go to bed. (= there's no reason not to)
        It often sounds a little unenthusiastic: The bus has gone. We may as well walk.
        might as well have + past participle (the result was the same): The talk was so boring I might as well have stayed at home.
        could do with + noun / -ing: I could do with a cup of tea. (= I'd really like one) This room could do with painting. (= it needs it)
        """,
        listOf("The shop's closed. We might as well go home.", "It's only two stops — we may as well walk.", "I could do with a holiday.", "Your car could do with a wash."),
        listOf("We might as well to leave now." to "might as well + base verb: We might as well leave now.",
            "I could do with to sleep." to "could do with + noun / -ing: I could do with some sleep.",
            "We may as good walk home." to "may as WELL: We may as well walk home."),
        "Making the best of a situation, giving casual suggestions, saying what you or something needs.",
        "might / may as well + verb = no better option · could do with = need / would like.")

    private val modalContinuous = rule("b2-modal-continuous-perfect", "Modals with continuous and perfect continuous forms", B2, MODALS,
        "Modals can combine with continuous forms to guess about actions in progress, now or in the past.",
        """
        modal + be + -ing (now): She isn't answering. She must be driving. / They might be having lunch.
        modal + have been + -ing (in progress in the past): He looked tired. He must have been working all night.
        You should be revising instead of watching TV. (criticism of what someone is doing now)
        You shouldn't have been using your phone while driving. (criticism of a past activity)
        """,
        listOf("Don't call now — he might be sleeping.", "Your eyes are red. You must have been crying.", "They can't be studying — I can hear music.", "She should have been paying attention."),
        listOf("He must be work at the moment." to "be + -ing: He must be working.",
            "She might have been wait for us." to "have been + -ing: She might have been waiting.",
            "You should studying now." to "should be + -ing: You should be studying."),
        "Guessing what people are doing or were doing, criticising activities.",
        "modal + be + -ing (now) · modal + have been + -ing (past activity).")

    private val boundTo = rule("b2-bound-likely-certain", "be bound to, be likely to, be sure to, be certain to", B2, MODALS,
        "These expressions show how probable something is in the future.",
        """
        be bound to / be sure to / be certain to + verb: almost certain. It's bound to rain — it always does on holidays.
        be likely to + verb: probable. Prices are likely to rise. (unlikely to = probably not)
        It is likely that... / There is likely to be...: There are likely to be delays.
        Negative certainty: He's certain not to come. / He's unlikely to come.
        Note: 'be sure to' can also mean 'don't forget': Be sure to lock the door.
        """,
        listOf("You're bound to pass — you've worked so hard.", "The new phone is likely to sell well.", "There's sure to be traffic at this time.", "She's unlikely to change her mind."),
        listOf("He's bound pass the test." to "bound TO + verb: He's bound to pass.",
            "It's likely raining tomorrow." to "be likely to + verb: It's likely to rain tomorrow.",
            "They are certain winning." to "be certain to + verb: They are certain to win."),
        "Predictions, encouragement, forecasts, business reports.",
        "bound / sure / certain to = almost certain · likely to = probable · unlikely to = probably not.")

    private val willWould = rule("b2-will-would-assumption-refusal", "will for assumptions, would/wouldn't for willingness and refusal", B2, MODALS,
        "will and would have special uses: confident assumptions about the present, and willingness or refusal (also for objects).",
        """
        will / won't for assumptions now: The doorbell! That'll be the delivery man. / Don't call her now; she'll be asleep.
        will have for assumptions about the past: They'll have arrived by now.
        won't for refusal now: The car won't start. / My son won't eat vegetables.
        wouldn't for refusal in the past: The door wouldn't open. / She wouldn't tell me her secret.
        would for past willingness (repeated): My grandfather would always help anyone who asked.
        """,
        listOf("That'll be my sister — she said she'd come at six.", "The printer won't work again!", "He wouldn't listen to my advice.", "You'll be hungry after your journey."),
        listOf("The car doesn't want to start." to "Machines refusing → The car won't start.",
            "She didn't want to tell me, she wouldn't to tell me." to "wouldn't + base verb: She wouldn't tell me.",
            "That will is the postman." to "will + base verb: That will be the postman."),
        "Answering the door or phone, complaining about machines, describing stubborn people.",
        "That'll be... = confident guess · won't / wouldn't = refuses / refused.")

    private val wouldLikeToHave = rule("b2-would-like-to-have-done", "would like to have done, would have liked to", B2, MODALS,
        "Use these forms to talk about past wishes and preferences that did not come true.",
        """
        would like to have + past participle: I would like to have met your grandfather. (but I didn't)
        would have liked to + base verb (same meaning): I would have liked to meet your grandfather.
        Also with love, hate, prefer: I'd love to have seen your face! / I'd hate to have been in that accident. / I'd have preferred to stay at home.
        Negative: I wouldn't like to have been there.
        Use these to express polite regret or disappointment.
        """,
        listOf("I'd like to have stayed longer, but I had to work.", "She would have liked to study abroad.", "I'd love to have been at the final!", "I would have preferred to travel by train."),
        listOf("I would like to had met him." to "would like to have + past participle: I would like to have met him.",
            "I would have liked to went to the concert." to "would have liked to + base verb: to go.",
            "I'd love to have see it." to "Past participle: I'd love to have seen it."),
        "Polite regrets, thank-you messages, telling people what you missed.",
        "would like to have done = would have liked to do = a past wish that didn't come true.")

    private val mayWell = rule("b2-may-well-could-well", "may well, might well, could well, can't possibly", B2, MODALS,
        "Add 'well' to may, might or could to say that something is quite likely. Use can't / couldn't possibly to say something is impossible.",
        """
        may well / might well / could well + verb: quite likely. Take a coat — it may well get cold later.
        Past: He might well have forgotten. (= it's quite likely he forgot)
        might easily / could easily: There could easily be a delay.
        can't possibly / couldn't possibly: strong impossibility or a polite refusal. You can't possibly carry all that! / I couldn't possibly accept this gift.
        Compare: It might rain (possible) / It may well rain (quite likely).
        """,
        listOf("Prices may well go up again next year.", "You could well be right.", "She might well have missed the email.", "I couldn't possibly eat another bite."),
        listOf("It may good rain later." to "may WELL: It may well rain later.",
            "He might well forgotten." to "Past: He might well have forgotten.",
            "You can't possible finish it today." to "can't possiblY: You can't possibly finish it today."),
        "Predictions, discussing probabilities at work, polite refusals.",
        "may / might / could well = quite likely · can't possibly = impossible / polite refusal.")

    val rules = listOf(mustHave, mightHave, neednt, mightAsWell, modalContinuous, boundTo, willWould, wouldLikeToHave, mayWell)

    val topics = listOf(
        B2Topic("gr-b2-must-cant-have", 20, mustHave, "It must have rained. She can't have seen us.", """
            F|The streets are wet. It ___ have rained in the night.|must|must have = almost sure it happened.
            F|She ___ have seen us — she walked straight past.|can't;couldn't;cannot|can't have = sure it didn't happen.
            F|You must have ___ (be) exhausted after the marathon.|been|must have + past participle.
            F|He can't have ___ (finish) the book already. It's 600 pages!|finished|can't have + past participle.
            F|Someone must have ___ (take) my umbrella by mistake.|taken|take → taken.
            F|They ___ have left — their car is still outside.|can't;couldn't;cannot|Evidence against.
            F|The window is broken. Somebody must have ___ (throw) a stone.|thrown|throw → thrown.
            F|You can't have ___ (lose) your phone again!|lost|lose → lost.
            F|She must have ___ (forget) about the meeting.|forgotten|forget → forgotten.
            F|He looked very tired. He must have ___ (work) all night.|been working|must have been + -ing.
            F|They couldn't have ___ (know) about the surprise party.|known|know → known.
            F|I can't find my keys. I must have ___ (leave) them at the office.|left|leave → left.
            X|She mustn't have heard me.|She can't have heard me.;She couldn't have heard me.|Sure it didn't happen → can't have.
            X|He must have forget his keys.|He must have forgotten his keys.|Past participle.
            X|They must of left early.|They must have left early.|Write 'have'.
            X|You can't have saw him; he's in Delhi.|You can't have seen him; he's in Delhi.;You can't have seen him. He's in Delhi.|see → seen.
            X|It must has been very difficult.|It must have been very difficult.|must HAVE.
            X|She must had been really happy.|She must have been really happy.|must have been.
            X|He couldn't has known the answer.|He couldn't have known the answer.|couldn't have.
            X|They must have been wait for hours.|They must have been waiting for hours.|been + -ing.
            M|The lights are off and nobody answers the door. Which is the best guess?|They must have gone out.|They can't have gone out.|They mustn't have gone out.|must have = sure.
            M|'He can't have stolen the money.' This means:|I'm sure he didn't steal it.|He wasn't allowed to steal it.|Maybe he stole it.|can't have = impossible.
            M|Choose the correct sentence.|She must have been very proud.|She must been very proud.|She must have be very proud.|must have been.
            M|Which is the opposite of 'must have done'?|can't have done|mustn't have done|must not do|can't have.
            M|Choose the correct sentence.|You must have been joking!|You must have joke!|You must been joking!|must have been + -ing.
            M|'There's no cake left. The children must have eaten it.' How sure is the speaker?|almost certain|not sure at all|certain it didn't happen|must have = strong deduction.
            A|You must have been very worried.
            A|She can't have meant what she said.
            A|Someone must have left the gate open.
            A|He couldn't have done it alone.
            A|They must have been travelling all night.
            T|Rewrite with 'must have'.|I'm sure he forgot our appointment.|He must have forgotten our appointment.|Sure → must have.
            T|Rewrite with 'can't have'.|I'm sure she didn't say that.|She can't have said that.;She couldn't have said that.|Sure it didn't happen.
            T|Rewrite with 'must have been'.|I'm sure you were very nervous before the interview.|You must have been very nervous before the interview.|must have been.
            T|Rewrite with 'couldn't have'.|It's impossible that they saw us in the dark.|They couldn't have seen us in the dark.;They can't have seen us in the dark.|Impossible.
            T|Rewrite with 'must have been + -ing'.|I'm sure he was sleeping when you called.|He must have been sleeping when you called.|Past activity.
            T|Rewrite with 'can't have'.|I'm sure the train didn't leave yet; it's only 8:50 and it leaves at 9.|The train can't have left yet.|can't have.
            C|Your friend's flat is very clean. You know she was expecting guests. Guess.|She must have cleaned it for her guests.;She must have cleaned the flat.|must have.
            C|Your colleague says he saw you at the mall yesterday, but you were at home all day.|You can't have seen me at the mall.;You couldn't have seen me; I was at home all day.;You can't have seen me — I was at home.|can't have.
            C|Your brother's clothes are covered in mud. Guess what he was doing.|He must have been playing football.;He must have been playing in the mud.;He must have been working in the garden.|must have been + -ing.
            O|Put the conversation in order.|Where's my laptop? I left it on the table.;Ravi must have taken it to his room.;He can't have — he's been at college all day.;Then you must have put it somewhere else.|Problem, guess, rejection, new guess.
            W|Write two sentences guessing about the past, one with 'must have' and one with 'can't have'.|The house is very quiet; the children must have gone to bed. She can't have finished her homework so quickly.|17
            W|Write a sentence reacting to a friend's exciting news with 'must have been'.|You must have been so excited when they called you!|8
            W|Write a sentence explaining an evidence-based guess about a past event.|The road is full of branches, so there must have been a storm last night.|12
            """),
        B2Topic("gr-b2-might-could-have", 21, mightHave, "He might have missed the bus. She may not have got my email.", """
            F|I'm not sure where Neha is. She ___ have gone home early.|might;may;could|might have = possibly happened.
            F|The parcel ___ have got lost in the post.|may;might;could|Possibility.
            F|He might not ___ (hear) the news yet.|have heard|might not have + past participle.
            F|They could have ___ (take) a wrong turn.|taken|take → taken.
            F|She may not have ___ (receive) my message.|received|may not have.
            F|I ___ have left my wallet in the taxi. I'm not sure.|might;may;could|Possibility.
            F|Be careful! You could have ___ (fall)!|fallen|could have = danger that didn't happen.
            F|He might have ___ (be) stuck in traffic.|been|be → been.
            F|The shop might have ___ (close) already.|closed|Possibility.
            F|We could have ___ (go) by train, but we flew.|gone|Possible but didn't happen.
            F|She ___ not have understood the question.|may;might|might/may not have.
            F|They might have ___ (wait) for us at the other entrance.|been waiting|might have been + -ing.
            X|He might has gone to the gym.|He might have gone to the gym.|might HAVE.
            X|She couldn't have got my message; I'm not sure.|She might not have got my message; I'm not sure.;She may not have got my message; I'm not sure.|Not sure → might not have.
            X|Maybe he may have forgotten.|He may have forgotten.;Maybe he forgot.|Don't use maybe + may.
            X|They might have went home.|They might have gone home.|go → gone.
            X|I may have leave my bag at the restaurant.|I may have left my bag at the restaurant.|Past participle.
            X|You could have be killed!|You could have been killed!|been.
            X|She might not have hear the doorbell.|She might not have heard the doorbell.|heard.
            X|He may have been sleep when you called.|He may have been sleeping when you called.|been + -ing.
            M|'She might have missed the train.' How sure is the speaker?|not sure|completely sure|sure it didn't happen|might have = possibility.
            M|Which sentence means 'possibly didn't happen'?|He might not have seen the sign.|He couldn't have seen the sign.|He must have seen the sign.|might not have.
            M|Choose the correct sentence.|They may have forgotten the address.|They may have forget the address.|They may forgotten the address.|may have + past participle.
            M|'You could have told me!' The speaker is:|annoyed that you didn't tell them|sure you told them|asking you to tell them later|could have = criticism.
            M|Choose the correct sentence.|I might have been dreaming.|I might been dreaming.|I might have dreaming.|might have been + -ing.
            M|Which sentence shows a danger that didn't happen?|You could have broken your neck!|You must have broken your neck!|You broke your neck!|could have.
            A|He might have missed the last bus.
            A|The email may have gone to your spam folder.
            A|She could have taken the wrong road.
            A|They might not have heard the alarm.
            A|You could have hurt yourself!
            T|Rewrite with 'might have'.|Perhaps he forgot about the meeting.|He might have forgotten about the meeting.|might have.
            T|Rewrite with 'may not have'.|Perhaps she didn't see your message.|She may not have seen your message.|may not have.
            T|Rewrite with 'could have'.|It's possible that the keys fell out of your pocket.|The keys could have fallen out of your pocket.|could have.
            T|Rewrite with 'could have' (criticism).|Why didn't you ask me for help?|You could have asked me for help.|could have = criticism.
            T|Rewrite with 'might have been + -ing'.|Perhaps they were having dinner when we called.|They might have been having dinner when we called.|might have been + -ing.
            T|Rewrite with 'might not have'.|It's possible that he didn't understand the instructions.|He might not have understood the instructions.|might not have.
            C|Your friend is late. Give two possible reasons with 'might have' and 'may have'.|She might have missed the bus, or she may have forgotten.;She might have overslept, or she may have got lost.|might / may have.
            C|A child ran across the road without looking. Warn him.|You could have been hit by a car!;You could have been killed!;You could have had an accident!|could have = danger.
            C|You can't find your sunglasses. Guess where they are.|I might have left them in the car.;I may have left them at the café.;I could have left them at the beach.|might have.
            O|Put the conversation in order.|Arun hasn't replied to my message.;He might not have seen it yet.;Or his phone could have died.;Let's wait another hour.|Problem, guess, guess, plan.
            W|Write two possible explanations for why a friend didn't come to your party.|She might have been too tired after work. She may have forgotten the date.|11
            W|Write a sentence criticising someone with 'could have'.|You could have told me you were going to be late.|9
            W|Write a sentence about a lucky escape using 'could have'.|The tree fell right next to our car; we could have been killed.|11
            """),
        B2Topic("gr-b2-neednt-have-didnt-need", 22, neednt, "I needn't have cooked so much. We didn't need to book.", """
            F|You ___ have brought a gift, but thank you so much!|needn't;need not|needn't have = you did, but it wasn't necessary.
            F|We ___ need to book a table — the restaurant was empty.|didn't;did not|didn't need to = not necessary.
            F|I needn't have ___ (worry). The interview was easy.|worried|needn't have + past participle.
            F|She didn't need to ___ (take) a taxi; her friend gave her a lift.|take|didn't need to + base verb.
            F|You needn't have ___ (come) so early. The shop opens at ten.|come|come → come.
            F|They didn't ___ to wait long for the doctor.|need;have|didn't need/have to.
            F|I needn't have ___ (buy) so much food. Half of it is still in the fridge.|bought|buy → bought.
            F|He ___ have hurried. The train was delayed.|needn't;need not|Did it but unnecessary.
            F|We didn't need to ___ (pay) for the tickets; they were free.|pay|No obligation.
            F|You needn't have ___ (wash) the dishes. I would have done it.|washed|Past participle.
            F|I didn't ___ to study much because I already knew the topic.|need;have|didn't need to.
            F|She needn't have ___ (spend) so much on the dress.|spent|spend → spent.
            X|I needn't to have bought milk.|I needn't have bought milk.|needn't have + past participle.
            X|You needn't have came early.|You needn't have come early.|come.
            X|We didn't needed to hurry.|We didn't need to hurry.|didn't + need.
            X|She needn't have cook dinner.|She needn't have cooked dinner.|Past participle.
            X|He didn't need wait for us.|He didn't need to wait for us.|need TO.
            X|You need not to have phoned.|You need not have phoned.;You needn't have phoned.|need not have.
            X|I needn't have went to the bank.|I needn't have gone to the bank.|go → gone.
            X|We didn't had to queue.|We didn't have to queue.|didn't + have.
            M|'I needn't have taken my umbrella.' What happened?|I took it, but it didn't rain.|I didn't take it.|I had to take it.|needn't have = did, unnecessarily.
            M|'I didn't need to take my umbrella.' What is most likely?|It wasn't necessary, and I probably didn't take it.|I took it and needed it.|I lost my umbrella.|didn't need to.
            M|Choose the correct sentence.|You needn't have waited for me.|You needn't waited for me.|You needn't have wait for me.|needn't have + past participle.
            M|A friend brings you flowers. What do you say?|Oh, you needn't have! They're beautiful.|You didn't need flowers!|You mustn't have brought flowers.|Polite thanks.
            M|Choose the correct sentence.|We didn't need to change trains.|We needn't to change trains.|We didn't needed to change trains.|didn't need to + verb.
            M|Which sentence means the action happened but was unnecessary?|She needn't have apologised.|She didn't need to apologise.|She mustn't apologise.|needn't have.
            A|You needn't have bought me a present.
            A|We didn't need to take the bus.
            A|I needn't have worried about the exam.
            A|They didn't have to wait very long.
            A|She needn't have cooked so much food.
            T|Rewrite with 'needn't have'.|I booked a room, but it wasn't necessary because the hotel was empty.|I needn't have booked a room.;I needn't have booked a room because the hotel was empty.|needn't have.
            T|Rewrite with 'didn't need to'.|It wasn't necessary for us to change money because they accepted cards.|We didn't need to change money because they accepted cards.;We didn't need to change money.|didn't need to.
            T|Rewrite with 'needn't have'.|You cleaned the house, but it wasn't necessary.|You needn't have cleaned the house.|needn't have.
            T|Rewrite with 'didn't have to'.|There was no need for her to work on Saturday.|She didn't have to work on Saturday.|didn't have to.
            T|Rewrite with 'needn't have'.|He took a taxi, but the station was only five minutes away.|He needn't have taken a taxi.;He needn't have taken a taxi because the station was only five minutes away.|needn't have.
            T|Rewrite with 'didn't need to'.|We didn't buy a map because we had GPS.|We didn't need to buy a map because we had GPS.;We didn't need to buy a map.|didn't need to.
            C|You studied all night for a test, but the test was cancelled.|I needn't have studied all night.;I needn't have studied so hard.|needn't have.
            C|Your friend apologises a lot for a small mistake. Reassure her about it later.|You needn't have apologised.;You needn't have apologized.;You needn't have said sorry.|needn't have.
            C|You planned to take a jacket, but the weather was warm, so you didn't take one.|I didn't need to take a jacket.;I didn't need a jacket.|didn't need to.
            O|Put the story in order.|I was very nervous about my driving test.;I practised every day for a month.;In the end, the test was really easy.;I needn't have worried so much.|Feeling, action, result, reflection.
            W|Write two sentences: one with 'needn't have' and one with 'didn't need to'.|I needn't have bought a new dress; nobody dressed up. We didn't need to cook because my aunt brought food.|17
            W|Write a polite thank-you for a gift using 'You needn't have'.|You needn't have brought anything, but these sweets are lovely.|8
            W|Write a sentence about wasted effort with 'needn't have'.|I needn't have printed all those documents; the meeting was cancelled.|9
            """),
        B2Topic("gr-b2-might-as-well-could-do-with", 23, mightAsWell, "We might as well walk. I could do with a holiday.", """
            F|The last bus has gone. We ___ as well walk.|might;may|might / may as well = no better option.
            F|There's nothing to do here. We might as ___ go home.|well|might as WELL.
            F|I'm exhausted. I could ___ with a long sleep.|do|could do with = need.
            F|This room could do with ___ (paint).|painting|could do with + -ing.
            F|The film was so bad that we might as well have ___ (stay) at home.|stayed|might as well have + past participle.
            F|You may as well ___ (keep) the book. I've finished with it.|keep|may as well + base verb.
            F|Your bike could do with some ___ in the tyres.|air|could do with + noun.
            F|If you're going to the shop anyway, you might as well ___ (buy) some bread.|buy|might as well + verb.
            F|I could do with ___ help with these bags.|some|could do with + noun phrase.
            F|The meeting was useless. I might as well ___ (not / go).|not have gone|might as well not have gone.
            F|We have an hour before the train. We might as well ___ (get) something to eat.|get|might as well.
            F|The garden could do with ___ (tidy) up.|tidying|could do with + -ing.
            X|We might as well to leave now.|We might as well leave now.|might as well + base verb.
            X|I could do with to sleep.|I could do with some sleep.;I could do with sleeping.|could do with + noun / -ing.
            X|We may as good walk home.|We may as well walk home.|may as WELL.
            X|This kitchen could do with clean.|This kitchen could do with cleaning.;This kitchen could do with a clean.|could do with + -ing.
            X|The lecture was boring; I might as well stayed in bed.|The lecture was boring; I might as well have stayed in bed.|might as well have + past participle.
            X|I could to do with a coffee.|I could do with a coffee.|could do with.
            X|We might as well went to the beach.|We might as well go to the beach.;We might as well have gone to the beach.|base verb / have + past participle.
            X|You may as well taking an umbrella.|You may as well take an umbrella.|base verb.
            M|'The café is closed. We might as well go home.' What does the speaker mean?|There's no better option than going home.|We must go home.|Going home is exciting.|might as well = no better option.
            M|'I could do with a holiday.' This means:|I really need a holiday.|I had a holiday.|I can't take a holiday.|could do with = need / want.
            M|Choose the correct sentence.|The car could do with a service.|The car could do with to service.|The car could do service.|could do with + noun.
            M|Choose the correct sentence.|We may as well start without him.|We may as well to start without him.|We may as well started without him.|may as well + base verb.
            M|'The party was so dull I might as well have stayed at home.' Did the speaker stay at home?|No, but it would have been no worse.|Yes, he stayed at home.|He will stay at home.|might as well have = same result.
            M|Which sentence says something needs improving?|These curtains could do with washing.|These curtains might as well wash.|These curtains could wash with.|could do with + -ing.
            A|We might as well go home now.
            A|I could do with a cup of strong coffee.
            A|You may as well take the rest of the cake.
            A|The house could do with a coat of paint.
            A|We might as well have taken a taxi.
            T|Rewrite with 'might as well'.|There's no reason not to walk; the bus will take ages.|We might as well walk.;We might as well walk; the bus will take ages.|might as well.
            T|Rewrite with 'could do with'.|I really need a shower.|I could do with a shower.|could do with.
            T|Rewrite with 'could do with + -ing'.|The windows need cleaning.|The windows could do with cleaning.|could do with + -ing.
            T|Rewrite with 'might as well have'.|The trip was a waste of time. Staying at home would have been the same.|We might as well have stayed at home.;I might as well have stayed at home.|might as well have.
            T|Rewrite with 'may as well'.|We've missed the start of the film, so there's no point hurrying.|We may as well take our time.;We may as well not hurry.|may as well.
            T|Rewrite with 'could do with'.|I'd really like some help with this report.|I could do with some help with this report.|could do with.
            C|It's raining and your outdoor plans are ruined. Suggest watching a film.|We might as well watch a film.;We may as well watch a film at home.|might / may as well.
            C|You've worked twelve hours. Say you need a break.|I could do with a break.;I could really do with a break.|could do with.
            C|Your friend's old phone is very slow. Say it needs replacing.|Your phone could do with replacing.;Your phone could do with an upgrade.|could do with.
            O|Put the conversation in order.|The concert's been cancelled.;Oh no! What shall we do now?;We might as well go for dinner instead.;Good idea. I could do with something to eat.|News, question, suggestion, agreement.
            W|Write two sentences using 'might as well' and 'could do with'.|We've missed the train, so we might as well have breakfast here. I could do with a hot coffee.|16
            W|Write a sentence about something in your home that could do with improving.|Our bathroom could do with new tiles.|5
            W|Write a sentence using 'might as well have' about a wasted effort.|The shop was closed, so I might as well have stayed at home.|10
            """),
        B2Topic("gr-b2-modal-continuous-perfect", 24, modalContinuous, "She must be driving. He must have been working all night.", """
            F|She isn't answering her phone. She ___ be driving.|must;might;may;could|modal + be + -ing for now.
            F|Your eyes are red. You must have ___ (cry).|been crying|must have been + -ing.
            F|Don't call now — they might be ___ (have) dinner.|having|might be + -ing.
            F|He can't be ___ (sleep). I can hear him on the phone.|sleeping|can't be + -ing.
            F|You should be ___ (revise) for your exam, not watching TV!|revising|should be + -ing = criticism.
            F|They must have ___ (wait) for ages. The bus was an hour late.|been waiting|must have been + -ing.
            F|She might have ___ (joke). I'm not sure.|been joking|might have been + -ing.
            F|You shouldn't have ___ (text) while you were driving.|been texting|shouldn't have been + -ing.
            F|The children are very quiet. They ___ be watching cartoons.|must;might;may;could|Guess about now.
            F|He could be ___ (work) late tonight.|working|could be + -ing.
            F|I wasn't listening. I must have ___ (daydream).|been daydreaming|Past activity.
            F|They can't have ___ (play) outside — it was raining all day.|been playing|can't have been + -ing.
            X|He must be work at the moment.|He must be working at the moment.|be + -ing.
            X|She might have been wait for us.|She might have been waiting for us.|been + -ing.
            X|You should studying now.|You should be studying now.|should be + -ing.
            X|They must been travelling all night.|They must have been travelling all night.;They must have been traveling all night.|must have been.
            X|He can't be knowing the answer.|He can't know the answer.|know = state verb.
            X|You shouldn't have be shouting.|You shouldn't have been shouting.|have been.
            X|She could be work from home today.|She could be working from home today.|be + -ing.
            X|They might be having been dinner.|They might be having dinner.;They might have been having dinner.|Clear continuous form.
            M|Your friend's light is on at 2 a.m. Which is the best guess?|He must be studying.|He must study.|He must have studied yesterday.|must be + -ing = now.
            M|Choose the correct sentence.|She must have been running — she's out of breath.|She must be run — she's out of breath.|She must have run being.|must have been + -ing.
            M|'You should be working!' The speaker thinks:|You aren't working, and you should be.|You are working well.|You worked yesterday.|should be + -ing = criticism.
            M|Choose the correct sentence.|They can't be playing tennis in this rain.|They can't playing tennis in this rain.|They can't be play tennis in this rain.|can't be + -ing.
            M|Which sentence is about a past activity?|He might have been sleeping when you called.|He might be sleeping now.|He might sleep later.|might have been + -ing.
            M|Choose the correct sentence.|You shouldn't have been talking during the exam.|You shouldn't been talking during the exam.|You shouldn't have talking during the exam.|shouldn't have been + -ing.
            A|She must be working late again.
            A|He might have been sleeping when you called.
            A|You should be doing your homework.
            A|They can't be serious about moving to Antarctica.
            A|You must have been waiting for hours.
            T|Rewrite with 'must be + -ing'.|I'm sure she's having a shower — I can hear the water.|She must be having a shower.|must be + -ing.
            T|Rewrite with 'must have been + -ing'.|I'm sure he was running; he was sweating.|He must have been running.|must have been + -ing.
            T|Rewrite with 'might be + -ing'.|Perhaps they're watching the match.|They might be watching the match.|might be + -ing.
            T|Rewrite with 'should be + -ing'.|You're playing games, but you need to study.|You should be studying.;You should be studying instead of playing games.|Criticism.
            T|Rewrite with 'can't be + -ing'.|I'm sure he isn't telling the truth.|He can't be telling the truth.|can't be + -ing.
            T|Rewrite with 'shouldn't have been + -ing'.|He was using his phone in class. That was wrong.|He shouldn't have been using his phone in class.|Past criticism.
            C|Your neighbour's car is gone and the house is dark. Guess what they are doing now.|They must be visiting someone.;They might be on holiday.;They must be away.|modal + be.
            C|Your friend didn't hear you call her name. Explain what she was probably doing.|She must have been listening to music.;She might have been wearing headphones.;She must have been thinking about something else.|modal + have been + -ing.
            C|Your brother is on his phone during dinner. Criticise him.|You shouldn't be using your phone at dinner.;You should be eating, not using your phone.|should(n't) be + -ing.
            O|Put the conversation in order.|Why isn't Priya answering her phone?;She might be driving home.;Or she could be in a meeting.;Let's try again in ten minutes.|Question, guess, guess, plan.
            W|Write two guesses: one about what someone is doing now and one about what they were doing earlier.|My sister must be sleeping now. She must have been working all night.|11
            W|Write a sentence criticising someone with 'should be + -ing'.|You should be getting ready instead of watching TV.|7
            W|Write a sentence explaining why someone looks tired, with 'must have been + -ing'.|Rahul looks exhausted; he must have been studying all night.|8
            """),
        B2Topic("gr-b2-bound-likely-certain", 25, boundTo, "You're bound to pass. Prices are likely to rise.", """
            F|You've worked so hard. You're ___ to pass.|bound;sure;certain;likely|bound to = almost certain.
            F|Prices are ___ to rise next year.|likely;set;expected|likely to = probable.
            F|There's sure to ___ (be) traffic at this time.|be|sure to + base verb.
            F|She's ___ to change her mind. She never does.|unlikely|unlikely to = probably not.
            F|It's bound ___ rain — it always rains when we plan a picnic.|to|bound to + verb.
            F|There ___ likely to be delays because of the strike.|are|There are likely to be.
            F|The new phone is certain ___ sell well.|to|certain to.
            F|It is likely ___ the meeting will be cancelled.|that|It is likely that...
            F|Be ___ to lock the door when you leave. (= don't forget)|sure|Be sure to = remember.
            F|He's bound to ___ (find) out sooner or later.|find|bound to + base verb.
            F|The government is unlikely ___ lower taxes this year.|to|unlikely to.
            F|You're ___ to love this film. It's your kind of story.|sure;bound;certain|Almost certain.
            X|He's bound pass the test.|He's bound to pass the test.|bound TO.
            X|It's likely raining tomorrow.|It's likely to rain tomorrow.|likely to + verb.
            X|They are certain winning.|They are certain to win.|certain to + verb.
            X|There is likely to be many people.|There are likely to be many people.|There are + plural.
            X|She's not likely change jobs.|She's not likely to change jobs.;She's unlikely to change jobs.|likely TO.
            X|It's sure that he comes late.|He's sure to come late.;He's bound to come late.|be sure to + verb.
            X|You're bound to liking it.|You're bound to like it.|to + base verb.
            X|It is likely he will to win.|It is likely that he will win.;He is likely to win.|will + base verb.
            M|'It's bound to rain.' How sure is the speaker?|almost certain|not sure|sure it won't|bound to = very sure.
            M|Which sentence means 'probably not'?|He's unlikely to come.|He's bound to come.|He's sure to come.|unlikely to.
            M|Choose the correct sentence.|There are likely to be long queues.|There is likely to be long queues.|There are likely be long queues.|There are likely to be.
            M|'Be sure to call me when you arrive.' This means:|Don't forget to call me.|I'm sure you will call.|Maybe call me.|Be sure to = remember.
            M|Choose the correct sentence.|The team is certain to win the league.|The team is certain winning the league.|The team certain to win the league.|be certain to.
            M|Which sentence is the LEAST certain?|It's likely to be sunny.|It's bound to be sunny.|It's certain to be sunny.|likely < bound/certain.
            A|You're bound to make some mistakes at first.
            A|The match is likely to be cancelled.
            A|There's sure to be a solution.
            A|She's unlikely to accept the offer.
            A|Be sure to take your passport.
            T|Rewrite with 'bound to'.|I'm sure she'll be late. She's always late.|She's bound to be late.|bound to.
            T|Rewrite with 'likely to'.|Unemployment will probably rise this year.|Unemployment is likely to rise this year.|likely to.
            T|Rewrite with 'unlikely to'.|They probably won't finish the bridge on time.|They're unlikely to finish the bridge on time.;They are unlikely to finish the bridge on time.|unlikely to.
            T|Rewrite with 'There are likely to be'.|There will probably be lots of people at the festival.|There are likely to be lots of people at the festival.|There are likely to be.
            T|Rewrite with 'It is likely that'.|The company is likely to close the factory.|It is likely that the company will close the factory.|It is likely that.
            T|Rewrite with 'Be sure to'.|Don't forget to bring your ID card.|Be sure to bring your ID card.|Be sure to.
            C|Encourage your nervous friend before her driving test.|You're bound to pass!;Don't worry, you're sure to pass.;You're certain to pass.|bound / sure to.
            C|Write a weather forecast sentence: rain is probable tomorrow.|It's likely to rain tomorrow.;Rain is likely tomorrow.;It is likely to rain tomorrow.|likely to.
            C|Remind a colleague not to forget the meeting at three.|Be sure to come to the meeting at three.;Be sure to remember the meeting at three.|Be sure to.
            O|Put the forecast in order.|The coming week is likely to be hot and dry.;Temperatures are certain to reach forty degrees.;However, there's likely to be some rain on Friday.;Be sure to drink plenty of water.|General, detail, contrast, advice.
            W|Write two predictions about your city next year using 'bound to' and 'likely to'.|Rents are bound to go up again. The new metro line is likely to reduce traffic.|13
            W|Write a sentence encouraging someone using 'You're sure to'.|You're sure to get the job because you have the perfect experience.|10
            W|Write a sentence about something that is unlikely to happen.|The government is unlikely to build a new airport before 2030.|9
            """),
        B2Topic("gr-b2-will-would-assumption-refusal", 26, willWould, "That'll be the postman. The car won't start.", """
            F|The doorbell! That ___ be the pizza.|'ll;will|will for confident assumptions now.
            F|The car ___ start. I think the battery is dead.|won't;will not|won't = refuses.
            F|My son ___ eat vegetables. It's a daily battle.|won't;will not|Refusal (present).
            F|The door ___ open, so we had to call a locksmith.|wouldn't;would not|wouldn't = refused (past).
            F|Don't phone her now; she'll ___ asleep.|be|Assumption.
            F|They'll ___ (arrive) by now. Their flight landed at six.|have arrived|will have = assumption about the past.
            F|She ___ tell me what was wrong. She just cried.|wouldn't;would not|Past refusal.
            F|You'll ___ hungry after your long journey.|be|Assumption.
            F|My grandfather ___ always help anyone who asked him.|would|Past willingness.
            F|This window ___ close properly. Can you fix it?|won't;will not|Objects refusing.
            F|That'll ___ Ravi on the phone. He always calls at eight.|be|Assumption.
            F|He ___ listen to my advice, so he lost all his money.|wouldn't;would not|Past refusal.
            X|The car doesn't want to start.|The car won't start.|Machines: won't.
            X|She wouldn't to tell me her secret.|She wouldn't tell me her secret.|wouldn't + base verb.
            X|That will is the postman.|That will be the postman.;That'll be the postman.|will + base verb.
            X|The printer won't to work.|The printer won't work.|won't + base verb.
            X|They'll arrived by now.|They'll have arrived by now.;They will have arrived by now.|will have + past participle.
            X|My daughter don't want to go to bed and she won't.|My daughter won't go to bed.|won't = refuses.
            X|The lid wouldn't came off.|The lid wouldn't come off.|wouldn't + base verb.
            X|You'll being tired after the trip.|You'll be tired after the trip.|will + be.
            M|The phone rings at 7 p.m. Your mother always calls then. You say:|That'll be Mum.|That would be Mum yesterday.|That is being Mum.|will = assumption.
            M|'The computer won't turn on.' This means:|It doesn't work even when you try.|It will turn on later.|You shouldn't turn it on.|won't = refuses.
            M|Choose the correct sentence.|He wouldn't answer my questions.|He wouldn't answered my questions.|He won't answered my questions.|wouldn't + base verb.
            M|Which sentence is an assumption about the past?|They'll have finished dinner by now.|They'll finish dinner soon.|They finish dinner now.|will have + past participle.
            M|Choose the correct sentence.|The key wouldn't turn in the lock.|The key didn't want turn in the lock.|The key won't turned in the lock.|wouldn't = refused.
            M|'My grandmother would sing to us every night.' What does 'would' express?|a repeated past habit|a refusal|a future plan|would = past habit.
            A|That'll be the delivery driver.
            A|The car won't start again.
            A|He wouldn't tell anyone where he was going.
            A|They'll have landed by now.
            A|My little brother won't share his toys.
            T|Rewrite with 'won't'.|The washing machine refuses to work.|The washing machine won't work.|won't = refuses.
            T|Rewrite with 'wouldn't'.|She refused to speak to me.|She wouldn't speak to me.|wouldn't = refused.
            T|Rewrite with 'That'll be'.|I'm sure that's my brother at the door.|That'll be my brother.;That'll be my brother at the door.|Assumption.
            T|Rewrite with 'will have'.|I'm sure they've finished the meeting by now.|They'll have finished the meeting by now.;They will have finished the meeting by now.|Assumption about the past.
            T|Rewrite with 'won't'.|The baby refuses to eat anything.|The baby won't eat anything.|Refusal.
            T|Rewrite with 'wouldn't'.|The jar didn't open even though I tried hard.|The jar wouldn't open.|Objects refusing.
            C|Your laptop is not switching on before an important meeting. Complain.|My laptop won't switch on!;My laptop won't turn on!;This laptop won't start!|won't.
            C|Someone knocks. You ordered food 30 minutes ago. Tell your flatmate.|That'll be our food.;That'll be the food delivery.;That'll be the delivery.|That'll be.
            C|Yesterday your friend refused to come to the cinema. Tell another friend.|She wouldn't come to the cinema.;She wouldn't come with us.|wouldn't.
            O|Put the conversation in order.|There's someone at the door.;That'll be the plumber.;He's early. I thought he'd come at three.;Good — the tap still won't stop dripping.|Event, assumption, comment, problem.
            W|Write two sentences about machines or objects that won't / wouldn't work.|My old scooter won't start in the mornings. Yesterday the front door wouldn't lock.|11
            W|Write a sentence making an assumption with 'That'll be'.|That'll be my cousin; she said she'd call after lunch.|8
            W|Write a sentence about someone who refused to do something, using 'wouldn't'.|My grandfather wouldn't go to the doctor, even when he was ill.|10
            """),
        B2Topic("gr-b2-would-like-to-have-done", 27, wouldLikeToHave, "I'd like to have met him. She would have liked to study abroad.", """
            F|I would like to have ___ (meet) your grandfather.|met|would like to have + past participle.
            F|She would have liked ___ (study) medicine, but her family couldn't afford it.|to study|would have liked + to + verb.
            F|I'd love to have ___ (see) your face when you heard the news!|seen|love to have + past participle.
            F|We would have ___ to stay longer, but we had to catch our flight.|liked;loved|would have liked to.
            F|I'd hate to have ___ (be) in that traffic jam.|been|hate to have been.
            F|He would have preferred ___ (travel) by train.|to travel|would have preferred + to.
            F|I'd like to have ___ (say) goodbye to everyone.|said|Past participle.
            F|They would have liked to ___ (come) to the wedding.|come|to + base verb.
            F|I wouldn't like to have ___ (live) in the 18th century.|lived|Negative past wish.
            F|She'd love to have ___ (learn) the piano as a child.|learnt;learned|Past participle.
            F|I would have ___ to see the final, but I was working.|liked;loved|would have liked to.
            F|Would you like to have ___ (be) a famous singer?|been|Question.
            X|I would like to had met him.|I would like to have met him.;I'd like to have met him.|to have + past participle.
            X|I would have liked to went to the concert.|I would have liked to go to the concert.;I would like to have gone to the concert.|base verb after to.
            X|I'd love to have see it.|I'd love to have seen it.|Past participle.
            X|She would have liked studying abroad.|She would have liked to study abroad.|would have liked to.
            X|I would liked to have stayed.|I would like to have stayed.;I would have liked to stay.|would like.
            X|We'd have preferred staying at home.|We'd have preferred to stay at home.|preferred to.
            X|I'd hate to have being there.|I'd hate to have been there.|been.
            X|He would like to have came with us.|He would like to have come with us.|come.
            M|'I would like to have visited Kerala.' Did the speaker visit Kerala?|No|Yes|He is visiting now|Past wish not fulfilled.
            M|Choose the correct sentence.|I would have liked to meet her.|I would have liked meeting her yesterday to.|I would liked to meet her.|would have liked to + verb.
            M|Which sentence has the same meaning as 'I'd like to have stayed longer'?|I would have liked to stay longer.|I like staying longer.|I'm going to stay longer.|Same meaning.
            M|Choose the correct sentence.|I'd love to have been there.|I'd love to have be there.|I'd love have been there.|love to have been.
            M|'I'd hate to have been in his position.' The speaker:|is glad they weren't in his position|was in his position|wants to be in his position|hate to have = glad it didn't happen.
            M|Choose the correct sentence.|We would have preferred to eat outside.|We would have preferred eat outside.|We would preferred to eat outside.|preferred to.
            A|I would like to have seen the sunset.
            A|She would have liked to become a dancer.
            A|I'd love to have been at your graduation.
            A|We would have preferred to leave earlier.
            A|I wouldn't like to have been in that accident.
            T|Rewrite with 'would like to have'.|I wanted to meet the author, but I didn't.|I would like to have met the author.;I'd like to have met the author.|would like to have.
            T|Rewrite with 'would have liked to'.|She wanted to go to university, but she didn't.|She would have liked to go to university.|would have liked to.
            T|Rewrite with 'I'd love to have'.|I missed the match. That's a pity!|I'd love to have seen the match.;I'd love to have been at the match.|love to have.
            T|Rewrite with 'would have preferred to'.|We drove, but I wanted to take the train.|I would have preferred to take the train.|preferred to.
            T|Rewrite with 'I'd hate to have'.|I'm glad I wasn't on that delayed flight.|I'd hate to have been on that delayed flight.|hate to have been.
            T|Rewrite with the other form.|I would have liked to see the museum.|I would like to have seen the museum.|Same meaning.
            C|You couldn't go to your friend's birthday party. Write a message.|I would like to have been at your party.;I'd love to have come to your party.;I would have liked to come to your party.|Past wish.
            C|Your parents wanted to travel more when they were young, but couldn't.|They would have liked to travel more.;They would like to have travelled more.|would have liked.
            C|A friend describes a terrible storm on a ferry. Say you're glad you weren't there.|I'd hate to have been on that ferry.;I wouldn't like to have been there.|hate to have been.
            O|Put the message in order.|Hi Meena, congratulations on your wedding!;I would have loved to be there.;Unfortunately, I was stuck at a conference in Delhi.;I hope we can celebrate together soon.|Congratulations, wish, reason, future.
            W|Write two sentences about things you would have liked to do in the past.|I would have liked to learn Japanese at school. I'd love to have travelled more before I started work.|16
            W|Write a sentence apologising for missing an event, using 'would like to have'.|I would like to have been at your concert, but I was ill.|10
            W|Write a sentence using 'I'd hate to have'.|I'd hate to have been in that queue for six hours.|9
            """),
        B2Topic("gr-b2-may-well-could-well", 28, mayWell, "Prices may well go up. You could well be right.", """
            F|Take a jacket. It ___ well get cold later.|may;might;could|may well = quite likely.
            F|You could ___ be right about that.|well|could well.
            F|She might well ___ (miss) the email. She gets hundreds a day.|have missed|might well have + past participle.
            F|I couldn't ___ accept such an expensive gift.|possibly|couldn't possibly = polite refusal.
            F|You can't possibly ___ (finish) all that work today.|finish|can't possibly + base verb.
            F|There could ___ be a delay because of the fog.|easily;well|could easily.
            F|The new phone may well ___ (be) the best on the market.|be|may well + base verb.
            F|He ___ well have forgotten — he's very busy.|may;might;could|Past likelihood.
            F|It might ___ rain this afternoon, so let's go now.|well|might well.
            F|I can't ___ eat all this food!|possibly|can't possibly.
            F|The match could well ___ (go) to extra time.|go|could well + verb.
            F|They might easily ___ (get) lost without a map.|get|might easily.
            X|It may good rain later.|It may well rain later.|may WELL.
            X|He might well forgotten.|He might well have forgotten.|might well have + past participle.
            X|You can't possible finish it today.|You can't possibly finish it today.|possiblY.
            X|She could well being right.|She could well be right.|base verb.
            X|I couldn't possibly to accept this.|I couldn't possibly accept this.|base verb.
            X|They may well have went home.|They may well have gone home.|gone.
            X|Prices may well to rise.|Prices may well rise.|base verb.
            X|It might easily happened to anyone.|It might easily happen to anyone.;It might easily have happened to anyone.|happen / have happened.
            M|'It may well rain.' How likely is rain?|quite likely|impossible|certain|may well = quite likely.
            M|Which is more likely: 'It might rain' or 'It might well rain'?|It might well rain.|It might rain.|They are exactly the same.|well = more likely.
            M|Choose the correct sentence.|You could well be right.|You could well are right.|You well could be right.|could well + base verb.
            M|Which is a polite refusal?|I couldn't possibly accept your money.|I couldn't accept your money possibly yesterday.|I possibly couldn't to accept.|couldn't possibly.
            M|Choose the correct sentence.|He may well have left already.|He may well has left already.|He may well left already.|may well have + past participle.
            M|'You can't possibly walk home in this rain!' The speaker thinks:|it's impossible or a bad idea|it's a great idea|it might happen|can't possibly.
            A|The train may well be late today.
            A|You could well be right about the date.
            A|She might well have forgotten our meeting.
            A|I couldn't possibly eat another bite.
            A|There could easily be a problem with the booking.
            T|Rewrite with 'may well'.|It's quite likely that the price will go up.|The price may well go up.|may well.
            T|Rewrite with 'might well have'.|It's quite likely that he didn't see your message.|He might well not have seen your message.;He might well have missed your message.|might well have.
            T|Rewrite with 'could well'.|I think it's quite possible that you're right.|You could well be right.|could well.
            T|Rewrite with 'couldn't possibly'.|Thank you, but I really can't accept this.|I couldn't possibly accept this.|Polite refusal.
            T|Rewrite with 'can't possibly'.|It's impossible for you to carry all those bags.|You can't possibly carry all those bags.|can't possibly.
            T|Rewrite with 'could easily'.|It's very possible that there will be a long queue.|There could easily be a long queue.|could easily.
            C|Your colleague thinks the meeting might move to Friday. You think it's quite likely.|It may well move to Friday.;It could well be moved to Friday.;You could well be right.|may / could well.
            C|Your neighbour offers you a very expensive watch as a thank-you. Refuse politely.|I couldn't possibly accept it.;Thank you, but I couldn't possibly accept this.|couldn't possibly.
            C|Your friend hasn't replied. Say it's quite likely she's busy.|She may well be busy.;She might well be busy.;She could well be busy.|may / might well.
            O|Put the forecast in order.|The weekend may well be warm and sunny.;However, there could easily be storms on Sunday evening.;Temperatures might well reach thirty-five degrees.;You can't possibly go hiking without plenty of water.|Prediction, contrast, detail, advice.
            W|Write two predictions using 'may well' and 'could easily'.|Our team may well win the league this year. There could easily be traffic on the highway tonight.|15
            W|Write a polite refusal using 'couldn't possibly'.|Thank you, but I couldn't possibly take your car for a whole week.|11
            W|Write a sentence about a past event using 'might well have'.|The parcel might well have been delivered to the wrong flat.|9
            """),
    )
}
