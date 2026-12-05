package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section D (syllabus 21–28): conditions and imagined situations. */
internal object B1GrammarConditionals {

    private val unlessAsLong = rule("b1-unless-as-long-as", "First conditional with unless and as long as", B1, CONDITIONALS,
        "'unless' means 'if ... not'. 'as long as' / 'provided that' mean 'only if'.",
        """
        unless = if ... not: You'll miss the bus unless you hurry. (= if you don't hurry)
        After unless, use a positive verb: unless you hurry (not: unless you don't hurry).
        as long as / provided (that) = only if: You can borrow my bike as long as you bring it back by six.
        Like 'if', these words take the present simple for the future: unless it rains, as long as you're careful (not: unless it will rain).
        """,
        listOf("I won't go unless you come with me.", "You can stay out late as long as you call us.", "Unless we leave now, we'll be late.", "The plants will be fine provided that you water them."),
        listOf("I'll be late unless I don't catch the bus." to "unless already means 'if not': I'll be late unless I catch the bus.",
            "You can use my laptop as long as you will be careful." to "No will after as long as: as long as you are careful.",
            "Unless you study, you will pass." to "unless = if not: If you don't study, you won't pass / Unless you study, you won't pass."),
        "Warnings, conditions, rules at home and at work, deals with friends.",
        "unless = if not (positive verb after it). as long as = only if. Present simple after both.")

    private val condModals = rule("b1-conditional-modals", "First conditional with modals and imperatives", B1, CONDITIONALS,
        "In the result part of a real condition you can use may, might, can, should, must or an imperative instead of will.",
        """
        if + present, might / may: If it rains, we might stay at home. (not sure)
        if + present, can: If you finish early, you can go home. (permission / ability)
        if + present, should / must: If you feel ill, you should see a doctor.
        if + present, imperative: If you see Ravi, tell him to call me. If you're cold, close the window.
        The if-part still uses the present simple.
        """,
        listOf("If you're tired, take a break.", "If the traffic is bad, we might be late.", "If you need help, you can call me any time.", "If you get a fever, you should stay at home."),
        listOf("If you will see her, tell her I said hello." to "if + present: If you see her, tell her...",
            "If you are hungry, you can to eat now." to "can + base verb: you can eat.",
            "If it rains, we might staying at home." to "might + base verb: we might stay."),
        "Advice, instructions, permission and possible results.",
        "if + present → will / might / can / should / imperative.")

    private val inCase = rule("b1-in-case", "in case", B1, CLAUSES,
        "'in case' means 'because something might happen'. You do something now to be ready.",
        """
        Take an umbrella in case it rains. (It might rain, so take one now.)
        I'll write down your number in case I forget it.
        in case + present simple for the future (not will): in case it rains.
        Compare: if = only when it happens. Take an umbrella if it rains = take it only when it's already raining.
        in case of + noun (formal signs): In case of fire, use the stairs.
        """,
        listOf("Take some snacks in case you get hungry.", "I always carry a charger in case my phone dies.", "Let's book a table in case the restaurant is busy.", "In case of emergency, call 112."),
        listOf("Take a jacket in case it will be cold." to "No will after in case: in case it is cold / gets cold.",
            "I'll take my phone if I get lost." to "To be ready because it might happen → in case I get lost.",
            "Bring some money in case of you need a taxi." to "in case + clause: in case you need a taxi (in case of + noun)."),
        "Travel, planning, safety, packing a bag, work preparation.",
        "Do it NOW because it MIGHT happen → in case. Only if it happens → if.")

    private val secondForm = rule("b1-second-conditional-form", "Second conditional: form", B1, CONDITIONALS,
        "The second conditional talks about imaginary or unlikely situations in the present or future.",
        """
        If + past simple, would + base verb: If I had more money, I would buy a flat. (But I don't have more money.)
        The past simple here does NOT mean past time. It means 'not real'.
        If I won the lottery, I'd travel the world. If she lived nearer, we'd see her more often.
        You can use could / might instead of would: If I had a car, I could drive you.
        Don't use would in the if-part: If I would have time... ✗ → If I had time...
        """,
        listOf("If I had a car, I would drive to work.", "If we lived in Goa, we'd go to the beach every day.", "What would you do if you lost your job?", "If he spoke English better, he could get a better job."),
        listOf("If I would have more time, I would learn the guitar." to "No would in the if-part: If I had more time...",
            "If I win the lottery, I would buy a house." to "Imaginary → past simple: If I won...",
            "If she knew the answer, she will tell us." to "Imaginary → would: she would tell us."),
        "Dreams, imagination, unreal situations, 'What would you do if...?' conversations.",
        "If + past simple, would + verb — for things that are not real now.")

    private val ifIWereYou = rule("b1-if-i-were-you", "Second conditional for advice: If I were you", B1, CONDITIONALS,
        "'If I were you, I'd ...' is a common, friendly way to give advice.",
        """
        If I were you, I'd talk to your manager. If I were you, I wouldn't lend him money.
        After 'If I / he / she / it' you can use 'were' in the second conditional (more correct in writing): If he were taller, he'd play basketball.
        'was' is also common in speaking: If I was rich...
        Other advice phrases: You should..., Why don't you...?, I'd ... (= If I were you, I'd ...).
        """,
        listOf("If I were you, I'd apply for that job.", "If I were you, I wouldn't eat that.", "I'd take the train if I were you.", "If she were here, she'd know what to do."),
        listOf("If I am you, I will call her." to "Imaginary → If I were you, I'd call her.",
            "If I were you, I would to wait." to "would + base verb: I would wait.",
            "If I would be you, I'd go." to "No would in the if-part: If I were you..."),
        "Giving advice to friends and colleagues politely.",
        "If I were you, I'd / I wouldn't + base verb.")

    private val firstOrSecond = rule("b1-first-or-second", "First or second conditional?", B1, CONDITIONALS,
        "Choose the conditional by asking: is this situation real and possible, or imaginary and unlikely?",
        """
        First (real, possible): If I get the job, I'll move to Pune. (I have an interview. It's possible.)
        Second (imaginary, unlikely): If I got the job, I'd move to Pune. (I don't think I'll get it.)
        First: If it rains tomorrow, we'll cancel. (Rain is possible.)
        Second: If I were a bird, I'd fly to Ladakh. (Impossible.)
        The speaker's view decides: the same situation can be first or second, depending on how likely the speaker thinks it is.
        """,
        listOf("If I see Ravi today, I'll give him your message.", "If I saw a ghost, I'd scream.", "If you study hard, you'll pass.", "If I had wings, I'd fly to school."),
        listOf("If I will have time tomorrow, I'll help you." to "Real → If I have time tomorrow...",
            "If I was a cat, I will sleep all day." to "Impossible → I would sleep all day.",
            "If you heat water to 100 degrees, it would boil." to "A fact → zero conditional: it boils."),
        "Plans, possibilities, dreams and imaginary questions.",
        "Possible → if + present, will. Imaginary → if + past, would.")

    private val wishPast = rule("b1-wish-past", "wish + past simple", B1, CONDITIONALS,
        "Use 'wish + past simple' to say you want a present situation to be different.",
        """
        I wish I had a car. (I don't have a car.) I wish I lived near the sea. (I don't.)
        She wishes she spoke French. I wish it wasn't / weren't so hot.
        wish + could: I wish I could swim. (I can't.)
        The past simple here means 'not real now', like the second conditional.
        For things that are possible in the future, use hope: I hope you get the job (not: I wish you got the job).
        """,
        listOf("I wish I had more free time.", "I wish I could sing.", "He wishes he lived closer to his office.", "I wish it wasn't Monday."),
        listOf("I wish I have a bigger house." to "Not real now → past simple: I wish I had...",
            "I wish I can drive." to "can → could: I wish I could drive.",
            "I wish you pass your exam." to "Possible future → I hope you pass your exam."),
        "Talking about regrets in the present, dreams and complaints.",
        "wish + past simple / could = the present is not how I want it.")

    private val wouldRather = rule("b1-would-rather-prefer", "would rather and would prefer", B1, WORD_CHOICE,
        "Use would rather and would prefer to say what you want more, now or on a particular occasion.",
        """
        would rather + base verb (+ than + base verb): I'd rather stay at home tonight. I'd rather walk than take the bus.
        would prefer + to + verb (+ rather than + verb): I'd prefer to stay at home. I'd prefer to walk rather than take the bus.
        would prefer + noun (+ to + noun): I'd prefer tea to coffee.
        Negative: I'd rather not go. I'd prefer not to go.
        Questions: Would you rather sit inside or outside? Would you prefer tea or coffee?
        General preference (always): I prefer tea to coffee (without would).
        """,
        listOf("I'd rather take the train.", "Would you prefer to eat now or later?", "I'd rather not talk about it.", "She'd prefer a window seat."),
        listOf("I'd rather to stay here." to "would rather + base verb: I'd rather stay here.",
            "I'd prefer stay at home." to "would prefer + to + verb: I'd prefer to stay at home.",
            "I'd rather walk that drive." to "would rather ... than: I'd rather walk than drive."),
        "Making choices at restaurants, planning weekends, polite answers to offers.",
        "would rather + verb. would prefer + to + verb / + noun.")

    val rules = listOf(unlessAsLong, condModals, inCase, secondForm, ifIWereYou, firstOrSecond, wishPast, wouldRather)

    val topics = listOf(
        B1Topic("gr-b1-unless-as-long-as", 21, unlessAsLong, "unless = if not; as long as = only if", """
            F|You'll miss the train ___ you leave now.|unless|unless = if ... not.
            F|You can borrow my car ___ long as you drive carefully.|as|as long as = only if.
            F|I won't go to the wedding unless you ___ (come) with me.|come|Present simple after unless.
            F|We'll have the picnic as long as it ___ (not / rain).|doesn't rain;does not rain|Present simple after as long as.
            F|___ you hurry, we won't get a seat.|Unless|Unless = if not.
            F|The dog won't bite ___ you pull its tail.|unless|unless = if not.
            F|You can watch TV as long as you ___ (finish) your homework first.|finish|Present simple.
            F|I'll lend you the money provided ___ you pay me back next week.|that|provided that = only if.
            F|Unless the price ___ (come) down, I won't buy it.|comes|Present simple after unless.
            F|Don't call me ___ it's really important.|unless|unless = except if.
            X|You'll fail unless you don't study.|You'll fail unless you study.;You will fail unless you study.|unless already means 'if not'.
            X|You can use my laptop as long as you will be careful.|You can use my laptop as long as you are careful.;You can use my laptop as long as you're careful.|No will after as long as.
            X|Unless it will rain, we'll go to the beach.|Unless it rains, we'll go to the beach.;Unless it rains, we will go to the beach.|Present simple after unless.
            X|I won't help you as long as you say sorry.|I won't help you unless you say sorry.;I will not help you unless you say sorry.|Meaning 'if not' → unless.
            X|You can come provided you bringing some food.|You can come provided you bring some food.;You can come provided that you bring some food.|provided + present simple.
            X|Unless you study, you will pass.|Unless you study, you won't pass.;Unless you study, you will not pass.;If you don't study, you won't pass.|unless = if not → you won't pass.
            M|'I'll come unless I'm busy.' This means:|I'll come if I'm not busy.|I'll come only if I'm busy.|I'll never come.|unless = if not.
            M|Choose the correct sentence.|You can go out as long as you're back by ten.|You can go out as long as you'll be back by ten.|You can go out as long you're back by ten.|as long as + present.
            M|Choose the correct sentence.|Unless you book now, there won't be any tickets.|Unless you don't book now, there won't be any tickets.|Unless you will book now, there won't be any tickets.|Positive verb after unless.
            M|'You can drive my car as long as you're careful.' This means:|Only if you're careful.|Even if you're not careful.|Never.|as long as = only if.
            M|Which word means 'only if'?|provided|unless|although|provided (that) = only if.
            A|I won't tell anyone unless you want me to.
            A|You can keep it as long as you need.
            A|We'll be late unless the traffic is light.
            A|You can join us provided you pay for your ticket.
            T|Use 'unless'.|If you don't water the plants, they'll die.|Unless you water the plants, they'll die.;Unless you water the plants, they will die.;The plants will die unless you water them.|unless = if not.
            T|Use 'as long as'.|You can borrow it, but only if you return it tomorrow.|You can borrow it as long as you return it tomorrow.|as long as = only if.
            T|Use 'unless'.|If she doesn't apologise, I won't speak to her.|Unless she apologises, I won't speak to her.;I won't speak to her unless she apologises.;Unless she apologizes, I won't speak to her.|unless + positive verb.
            T|Use 'if ... not'.|Unless we leave now, we'll miss the start.|If we don't leave now, we'll miss the start.;If we do not leave now, we will miss the start.|unless → if ... not.
            T|Use 'provided that'.|The trip will go ahead only if the weather is good.|The trip will go ahead provided that the weather is good.;Provided that the weather is good, the trip will go ahead.|provided that = only if.
            C|You'll get wet. You don't take an umbrella.|You'll get wet unless you take an umbrella.;Unless you take an umbrella, you'll get wet.|unless + positive verb.
            C|You can play outside. You must stay in the garden.|You can play outside as long as you stay in the garden.|as long as = only if.
            C|He won't sign the contract. They don't lower the price.|He won't sign the contract unless they lower the price.;Unless they lower the price, he won't sign the contract.|unless.
            O|Put the conversation in order.|Can I borrow your scooter tomorrow?;Yes, as long as you fill it with petrol.;Of course. I'll bring it back by six.;OK, but don't be late unless there's a problem.|Request, condition, promise, extra condition.
            W|Write two rules for a younger brother or sister using 'as long as' and 'unless'.|You can use my phone as long as you don't open my messages. You can't go out unless you tell Amma.|16
            W|Write a warning to a friend with 'unless' and a condition with 'provided that'.|You'll miss the flight unless you leave now. You can stay with me provided that you help with the cooking.|16
            F|They'll cancel the match ___ the rain stops soon.|unless|unless = if ... not.
            X|I'll be there at eight as long as the bus will be on time.|I'll be there at eight as long as the bus is on time.;I will be there at eight as long as the bus is on time.|Present simple after as long as.
            M|Choose the correct sentence.|Don't open the door unless you know who it is.|Don't open the door unless you don't know who it is.|Don't open the door unless you will know who it is.|unless + positive present.
            A|Unless you ask, you'll never know.
            """),
        B1Topic("gr-b1-conditional-modals", 22, condModals, "If it rains, we might stay home. If you see him, tell him.", """
            F|If you see Priya, ___ her to call me.|tell;ask|Imperative in the result.
            F|If it rains this afternoon, we ___ stay at home. We're not sure.|might;may|Not sure → might / may.
            F|If you finish early, you ___ go home.|can;may|Permission → can.
            F|If you feel dizzy, you ___ sit down.|should;must|Advice → should.
            F|If you're cold, ___ (close) the window.|close|Imperative.
            F|If the shop is closed, we ___ try the one near the station.|can;could|Option → can / could.
            F|If you ___ (need) anything, just ask.|need|if + present.
            F|If you have a temperature, you ___ stay in bed.|should;must|Advice / strong advice.
            F|If the traffic is bad, we ___ be late.|might;may|Possible result → might.
            F|If you go to Jaipur, you ___ visit the Amber Fort. It's amazing.|should;must|Recommendation → should / must.
            X|If you will see her, tell her I said hello.|If you see her, tell her I said hello.|if + present.
            X|If you are hungry, you can to eat now.|If you are hungry, you can eat now.;If you're hungry, you can eat now.|can + base verb.
            X|If it rains, we might staying at home.|If it rains, we might stay at home.|might + base verb.
            X|If you feel tired, you should to rest.|If you feel tired, you should rest.|should + base verb.
            X|If you'll get lost, call me.|If you get lost, call me.|if + present.
            X|If he comes, he may brings his sister.|If he comes, he may bring his sister.|may + base verb.
            M|Choose the correct sentence.|If you see a snake, don't touch it.|If you will see a snake, don't touch it.|If you see a snake, not touch it.|Negative imperative: don't + verb.
            M|Choose the sentence that shows the speaker is not sure.|If we leave late, we might miss the bus.|If we leave late, we will miss the bus.|If we leave late, we must miss the bus.|might = not sure.
            M|Choose the correct sentence.|If you have any questions, you can email me.|If you have any questions, you can emailing me.|If you will have any questions, you can email me.|if + present, can + verb.
            M|Choose the correct advice.|If your tooth hurts, you should see a dentist.|If your tooth hurts, you should seeing a dentist.|If your tooth will hurt, you see a dentist.|should + base verb.
            M|Choose the correct sentence.|If the baby wakes up, give her some milk.|If the baby will wake up, give her some milk.|If the baby wakes up, you giving her some milk.|Imperative result.
            A|If you need help, just call me.
            A|If it's sunny, we might go to the beach.
            A|If you're late, you can't come in.
            A|If you feel sick, you should go home.
            T|Make it less sure. Use 'might'.|If we take the bus, we'll be late.|If we take the bus, we might be late.|might = not sure.
            T|Change to an instruction (imperative).|If you see Ali, you will tell him the news.|If you see Ali, tell him the news.|Imperative result.
            T|Change to advice with 'should'.|If you have a headache, take a rest.|If you have a headache, you should take a rest.;If you have a headache, you should rest.|should + verb.
            T|Give permission with 'can'.|You finish the test. Then you go home.|If you finish the test, you can go home.;You can go home if you finish the test.|can = permission.
            T|Make the imperative negative.|If the light is red, cross the road.|If the light is red, don't cross the road.;If the light is red, do not cross the road.|don't + verb.
            C|You might be late. Send me a message.|If you're late, send me a message.;If you are late, send me a message.;Send me a message if you're late.|if + present, imperative.
            C|The weather might be good. We might have a barbecue.|If the weather is good, we might have a barbecue.;We might have a barbecue if the weather is good.|if + present, might.
            C|You might feel stressed. Talk to someone.|If you feel stressed, talk to someone.;Talk to someone if you feel stressed.|if + present, imperative.
            O|Put the office instructions in order.|If you arrive before nine, sign in at reception.;If you need a laptop, ask the IT desk.;If you can't find the meeting room, call me.;If you're hungry, you can use the canteen.|Arrival, equipment, finding the room, food.
            W|Write three pieces of advice for a new student with if + should, if + can and if + an imperative.|If you feel lost, ask a senior. If you finish early, you can use the library. If you need anything, message me.|18
            W|Write two sentences about possible plans for the weekend with 'might'.|If it's sunny, we might go to the lake. If my cousin comes, we might watch a film.|14
            F|If you ___ (want), you can stay for dinner.|want|if + present.
            X|If you will need more time, ask the teacher.|If you need more time, ask the teacher.|if + present.
            M|Choose the correct sentence.|If anyone calls, say I'm in a meeting.|If anyone will call, say I'm in a meeting.|If anyone calls, saying I'm in a meeting.|if + present, imperative.
            A|If you have time, you could visit the museum.
            """),
        B1Topic("gr-b1-in-case", 23, inCase, "Take an umbrella in case it rains.", """
            F|Take an umbrella ___ case it rains.|in|in case.
            F|I always carry some cash in case the card machine ___ (not / work).|doesn't work;does not work|Present simple after in case.
            F|Write down my number in case you ___ (forget) it.|forget|Present simple after in case.
            F|Let's leave early in case there ___ (be) traffic.|is|Present simple.
            F|I'll take a jacket in ___ it gets cold.|case|in case.
            F|In case ___ fire, do not use the lift.|of|in case of + noun.
            F|I'm saving some money in case I ___ (lose) my job.|lose|Present simple.
            F|Keep the receipt in case you ___ (want) to return it.|want;need|Present simple.
            F|Charge your phone in case we ___ (get) lost.|get|Present simple.
            F|Buy an extra packet of milk in case guests ___ (come).|come|Present simple.
            X|Take a jacket in case it will be cold.|Take a jacket in case it is cold.;Take a jacket in case it's cold.;Take a jacket in case it gets cold.|No will after in case.
            X|Bring some money in case of you need a taxi.|Bring some money in case you need a taxi.|in case + clause; in case of + noun.
            X|I'll take my phone if I get lost.|I'll take my phone in case I get lost.;I will take my phone in case I get lost.|Be ready because it might happen → in case.
            X|In case of you see Neha, give her this.|If you see Neha, give her this.;In case you see Neha, give her this.|in case of + noun only.
            X|Let's buy more food in case more people will come.|Let's buy more food in case more people come.|Present simple after in case.
            X|In case emergency, press the red button.|In case of emergency, press the red button.|in case of + noun.
            M|'Take some food in case you get hungry.' This means:|Take it now because you might get hungry.|Take it only when you're hungry.|Don't take any food.|in case = to be ready.
            M|Choose the correct sentence.|I'll write it down in case I forget.|I'll write it down in case I will forget.|I'll write it down in case of I forget.|in case + present.
            M|Choose the correct sign.|In case of fire, break the glass.|In case fire, break the glass.|In case of a fire breaks, break the glass.|in case of + noun.
            M|Which sentence means 'only when it happens'?|Call me if you need help.|Call me in case you need help.|Call me in case of you need help.|if = only when.
            M|Choose the correct sentence.|Pack a first-aid kit in case someone gets hurt.|Pack a first-aid kit in case someone will get hurt.|Pack a first-aid kit in case of someone gets hurt.|in case + present.
            A|Take some water in case you get thirsty.
            A|I always keep a spare key in case I lose mine.
            A|Let's book early in case the hotel is full.
            A|In case of emergency, call this number.
            T|Use 'in case'.|It might rain. Take a raincoat.|Take a raincoat in case it rains.|in case + present.
            T|Use 'in case'.|You might need to call me. Here's my number.|Here's my number in case you need to call me.|in case + present.
            T|Use 'in case of'.|If there is an emergency, use the stairs.|In case of an emergency, use the stairs.;In case of emergency, use the stairs.|in case of + noun.
            T|Use 'in case'.|The bus might be late. I'll leave early.|I'll leave early in case the bus is late.;I will leave early in case the bus is late.|in case + present.
            T|Correct the mistake.|Bring a torch in case the lights will go out.|Bring a torch in case the lights go out.|No will after in case.
            C|The shops might close early. Let's go now.|Let's go now in case the shops close early.|in case.
            C|The flight might be cancelled. I bought travel insurance.|I bought travel insurance in case the flight was cancelled.;I bought travel insurance in case the flight is cancelled.|in case.
            C|My phone might die. I carry a power bank.|I carry a power bank in case my phone dies.|in case + present.
            O|Put the packing list in order.|I'm packing for the trek.;I'll take a raincoat in case it rains.;I'm bringing extra socks in case my feet get wet.;And some chocolate in case we get hungry!|Situation, then three reasons with in case.
            W|Write three things you take when you travel and say why, using 'in case'.|I take a charger in case my phone dies. I carry some snacks in case I get hungry. I keep a copy of my ID in case I lose it.|20
            W|Write one sentence with 'if' and one with 'in case' to show the difference.|I'll call you if I'm late. I'll take my laptop in case I have to work.|12
            F|We should buy extra batteries in case there ___ (be) a power cut.|is|Present simple.
            X|I'm taking a book in case I will be bored on the train.|I'm taking a book in case I get bored on the train.;I'm taking a book in case I am bored on the train.;I'm taking a book in case I'm bored on the train.|No will after in case.
            M|Choose the correct sentence.|Save your work often in case the computer crashes.|Save your work often in case of the computer crashes.|Save your work often in case the computer will crash.|in case + present.
            A|I left a note in case you came home early.
            """),
        B1Topic("gr-b1-second-conditional-form", 24, secondForm, "If I had more money, I would buy a flat.", """
            F|If I ___ (have) more time, I would learn the guitar.|had|Imaginary → past simple.
            F|If we lived in Goa, we ___ (go) to the beach every day.|would go;'d go|would + base verb.
            F|What ___ you do if you lost your job?|would|What would you do if...?
            F|If she ___ (know) his number, she would call him.|knew|know → knew.
            F|I would buy that house if it ___ (not / be) so expensive.|wasn't;weren't;was not;were not|Past simple negative.
            F|If I had a car, I ___ drive you to the airport.|could;would|could = would be able to.
            F|If he ___ (speak) Japanese, he could work in Tokyo.|spoke|speak → spoke.
            F|If they ___ (win) the lottery, they'd travel the world.|won|win → won.
            F|We'd see you more often if you ___ (live) nearer.|lived|Past simple.
            F|If I ___ (not / have) to work tomorrow, I'd come to the party.|didn't have;did not have|didn't + base verb.
            X|If I would have more time, I would learn to dance.|If I had more time, I would learn to dance.;If I had more time, I'd learn to dance.|No would in the if-part.
            X|If I win the lottery, I would buy a house.|If I won the lottery, I would buy a house.;If I won the lottery, I'd buy a house.|Imaginary → past simple.
            X|If she knew the answer, she will tell us.|If she knew the answer, she would tell us.;If she knew the answer, she'd tell us.|would + verb.
            X|If I had wings, I would flew.|If I had wings, I would fly.;If I had wings, I'd fly.|would + base verb.
            X|What you would do if you saw a tiger?|What would you do if you saw a tiger?|Question order: What would you do...?
            X|If he has a bike, he would cycle to work.|If he had a bike, he would cycle to work.;If he had a bike, he'd cycle to work.|Imaginary → had.
            M|Choose the correct sentence.|If I had a garden, I'd grow vegetables.|If I have a garden, I'd grow vegetables.|If I would have a garden, I'd grow vegetables.|If + past, would.
            M|'If I had more money, I'd buy a flat.' Do I have enough money?|No|Yes|Yes, more than enough|Second conditional = not real.
            M|Choose the correct question.|Where would you live if you could live anywhere?|Where you would live if you could live anywhere?|Where will you live if you could live anywhere?|would + subject + verb.
            M|Choose the correct sentence.|If she wasn't so busy, she would help us.|If she isn't so busy, she would help us.|If she wasn't so busy, she will help us.|past + would.
            M|Choose the correct sentence.|If I knew how to swim, I could join you.|If I know how to swim, I could join you.|If I knew how to swim, I can join you.|knew + could.
            A|If I had a dog, I would walk it every day.
            A|What would you do if you won a million rupees?
            A|If we had more space, we'd invite everyone.
            A|She would be happier if she changed jobs.
            T|Make it imaginary (second conditional).|If I have time, I'll help you.|If I had time, I would help you.;If I had time, I'd help you.|past + would.
            T|Make a second conditional.|I don't have a car, so I can't drive to work.|If I had a car, I could drive to work.;If I had a car, I would drive to work.|Opposite of the real situation.
            T|Make a second conditional.|He doesn't study, so he doesn't pass.|If he studied, he would pass.;If he studied, he'd pass.|Opposite of reality.
            T|Make a question.|you / do / if / you / see / a ghost?|What would you do if you saw a ghost?|What would you do if + past?
            T|Make a second conditional.|We live in a small flat, so we can't have a party.|If we didn't live in a small flat, we could have a party.;If we lived in a big flat, we could have a party.;If we had a bigger flat, we could have a party.|Opposite of reality.
            C|I'm not rich. I can't travel round the world.|If I were rich, I would travel round the world.;If I was rich, I would travel round the world.;If I were rich, I'd travel round the world.;If I was rich, I could travel round the world.|Imaginary → past + would.
            C|She doesn't have a phone. I can't call her.|If she had a phone, I could call her.;If she had a phone, I would call her.;I could call her if she had a phone.|past + could / would.
            C|It isn't summer. We can't go swimming.|If it was summer, we could go swimming.;If it were summer, we could go swimming.;If it was summer, we would go swimming.|was / were + could.
            O|Put the conversation in order.|What would you do if you had a year off?;I'd travel around India.;Where would you go first?;I'd go to Ladakh, and then to the Northeast.|Question, answer, follow-up, answer.
            W|Write three sentences about what you would do if you had more money, more time and more space.|If I had more money, I'd help my parents. If I had more time, I'd learn to paint. If I had more space, I'd get a dog.|20
            W|Answer: What would you change about your town if you were the mayor?|If I were the mayor, I'd build more parks and I'd make the buses free for students.|14
            F|If you ___ (can) live anywhere, where would you live?|could|can → could.
            X|If I am taller, I would play basketball.|If I were taller, I would play basketball.;If I was taller, I would play basketball.;If I were taller, I'd play basketball.|Imaginary → were / was.
            M|Choose the correct sentence.|If people recycled more, there would be less rubbish.|If people would recycle more, there is less rubbish.|If people recycle more, there would be less rubbish.|past + would.
            A|If I spoke Italian, I would work in Rome.
            """),
        B1Topic("gr-b1-if-i-were-you", 25, ifIWereYou, "If I were you, I'd talk to your manager.", """
            F|If I ___ you, I'd take the job.|were;was|If I were you...
            F|If I were you, I ___ (not / lend) him any more money.|wouldn't lend;would not lend|wouldn't + base verb.
            F|If I were you, I'd ___ (see) a doctor about that cough.|see|would + base verb.
            F|I'd book the tickets now if I ___ you. They sell out fast.|were;was|if I were you at the end.
            F|If I were you, I ___ (apologise) to her.|would apologise;'d apologise;would apologize;'d apologize|would + base verb.
            F|If he ___ more careful, he wouldn't make so many mistakes.|were;was|Imaginary → were / was.
            F|If I were you, I wouldn't ___ (worry) about it.|worry|wouldn't + base verb.
            F|If I were in your position, I ___ (talk) to the landlord.|would talk;'d talk|would + base verb.
            F|If it ___ (be) my decision, I'd say yes.|were;was|Imaginary → were / was.
            F|I ___ (not / buy) that phone if I were you. It's too expensive.|wouldn't buy;would not buy|wouldn't + verb.
            X|If I am you, I will call her.|If I were you, I'd call her.;If I were you, I would call her.;If I was you, I'd call her.|Imaginary → If I were you, I'd...
            X|If I were you, I would to wait.|If I were you, I would wait.;If I were you, I'd wait.|would + base verb.
            X|If I would be you, I'd go.|If I were you, I'd go.;If I were you, I would go.|No would in the if-part.
            X|If I were you, I won't sign it.|If I were you, I wouldn't sign it.;If I were you, I would not sign it.|won't → wouldn't.
            X|If I were you, I'd going to the doctor.|If I were you, I'd go to the doctor.;If I were you, I would go to the doctor.|would + base verb.
            X|I'd ask for help if I am you.|I'd ask for help if I were you.;I'd ask for help if I was you.;I would ask for help if I were you.|if I were you.
            M|Choose the correct advice.|If I were you, I'd study every day.|If I am you, I'll study every day.|If I were you, I'd studying every day.|If I were you, I'd + verb.
            M|Choose the correct sentence.|If I were you, I wouldn't drive in this rain.|If I were you, I don't drive in this rain.|If I were you, I wouldn't driving in this rain.|wouldn't + verb.
            M|'If I were you, I'd say sorry.' The speaker is:|giving advice|talking about the past|making a promise|advice.
            M|Which is the most formal / correct in writing?|If I were you, I'd accept the offer.|If I was you, I'd accept the offer.|If I am you, I'll accept the offer.|were is more formal.
            M|Choose the correct sentence.|I'd take a taxi if I were you.|I'd take a taxi if I would be you.|I take a taxi if I were you.|I'd + verb + if I were you.
            A|If I were you, I'd tell the truth.
            A|I wouldn't worry if I were you.
            A|If I were you, I'd save some money.
            A|If I were her, I'd change schools.
            T|Give the same advice with 'If I were you'.|You should talk to your teacher.|If I were you, I'd talk to your teacher.;If I were you, I would talk to your teacher.;If I were you, I'd talk to the teacher.|If I were you, I'd + verb.
            T|Give the same advice with 'If I were you'.|You shouldn't eat so much sugar.|If I were you, I wouldn't eat so much sugar.;If I were you, I would not eat so much sugar.|wouldn't + verb.
            T|Give the same advice with 'If I were you'.|Why don't you take a break?|If I were you, I'd take a break.;If I were you, I would take a break.|I'd + verb.
            T|Put 'if I were you' at the end.|If I were you, I'd buy the blue one.|I'd buy the blue one if I were you.;I would buy the blue one if I were you.|Result first, no comma.
            T|Make it negative.|If I were you, I'd tell him.|If I were you, I wouldn't tell him.;If I were you, I would not tell him.|wouldn't.
            C|Your friend wants to quit her job today. You think she should wait.|If I were you, I'd wait.;If I were you, I would wait.;If I were you, I wouldn't quit today.;If I were you, I'd wait before quitting.|If I were you, I'd...
            C|Your brother wants to buy an old car. You think it's a bad idea.|If I were you, I wouldn't buy an old car.;If I were you, I wouldn't buy it.;I wouldn't buy an old car if I were you.|If I were you, I wouldn't...
            C|Your colleague has a bad headache. You think she should go home.|If I were you, I'd go home.;If I were you, I would go home.|If I were you, I'd...
            O|Put the conversation in order.|I can't decide which course to take.;What are the choices?;Business or design.;If I were you, I'd choose design. You love drawing.|Problem, question, choices, advice.
            W|A friend can't sleep before exams. Give three pieces of advice with 'If I were you'.|If I were you, I'd stop drinking coffee after lunch. I'd turn off my phone at ten. If I were you, I wouldn't study in bed.|18
            W|A colleague is nervous about asking for a pay rise. Give advice with 'If I were you' and 'I wouldn't'.|If I were you, I'd prepare a list of your achievements. I wouldn't ask on a busy day.|14
            F|If I were you, I'd ___ (start) looking for a new flat now.|start|would + base verb.
            X|If I were you, I'll take the earlier train.|If I were you, I'd take the earlier train.;If I were you, I would take the earlier train.|'ll → 'd.
            M|Choose the correct sentence.|If I were in your shoes, I'd say yes.|If I am in your shoes, I'd say yes.|If I were in your shoes, I say yes.|If I were..., I'd...
            A|If I were you, I wouldn't trust him.
            """),
        B1Topic("gr-b1-first-or-second", 26, firstOrSecond, "If I get the job (possible) / If I got the job (unlikely)", """
            F|If it ___ (rain) tomorrow, we'll cancel the trip. The forecast says it might.|rains|Possible → if + present.
            F|If I ___ (be) a bird, I'd fly over the mountains.|were;was|Impossible → if + past.
            F|If you practise every evening, you ___ (improve) quickly.|will improve;'ll improve|Possible → will.
            F|If I had a million dollars, I ___ (buy) an island.|would buy;'d buy|Imaginary → would.
            F|If I ___ (see) Ravi today, I'll give him your message.|see|Possible today → present.
            F|If I ___ (meet) the prime minister, I'd ask her about schools.|met|Unlikely → past.
            F|If the bus is late, I ___ (take) an auto.|will take;'ll take|Possible → will.
            F|If dogs ___ (can) talk, what would they say?|could|Impossible → could.
            F|If you heat ice, it ___ (melt).|melts|A fact → zero conditional.
            F|If I lived in Canada, I ___ (need) warmer clothes.|would need;'d need|Imaginary → would.
            X|If I will have time tomorrow, I'll help you.|If I have time tomorrow, I'll help you.;If I have time tomorrow, I will help you.|Possible → if + present.
            X|If I was a cat, I will sleep all day.|If I was a cat, I would sleep all day.;If I were a cat, I would sleep all day.;If I were a cat, I'd sleep all day.|Impossible → would.
            X|If you heat water to 100 degrees, it would boil.|If you heat water to 100 degrees, it boils.|A fact → present.
            X|If I find your keys, I would call you.|If I find your keys, I'll call you.;If I find your keys, I will call you.|Possible → will.
            X|If I knew her address, I will send her a card.|If I knew her address, I would send her a card.;If I knew her address, I'd send her a card.|Imaginary → would.
            X|If he will come early, we'll start early.|If he comes early, we'll start early.;If he comes early, we will start early.|if + present.
            M|You have an interview tomorrow. You think you have a good chance.|If I get the job, I'll move to Pune.|If I got the job, I'd move to Pune.|If I would get the job, I'll move.|Possible → first conditional.
            M|You applied, but you're sure you won't get it.|If I got the job, I'd move to Pune.|If I get the job, I'll move to Pune for sure.|If I will get the job, I'd move to Pune.|Unlikely → second conditional.
            M|Which situation is impossible?|If I were ten metres tall, I'd see over the buildings.|If I'm free tonight, I'll call you.|If it rains, we'll stay home.|Impossible → second conditional.
            M|Choose the correct sentence.|If you press this button, the machine starts.|If you press this button, the machine would start.|If you pressed this button, the machine starts.|How a machine works → zero conditional.
            M|Choose the correct sentence.|If I had more time, I'd read more.|If I have more time, I'd read more.|If I had more time, I'll read more.|past + would.
            A|If it's sunny tomorrow, we'll go to the beach.
            A|If I were rich, I'd buy my parents a house.
            A|If you need me, I'll be in the office.
            A|If I could fly, I'd go to Spain for lunch.
            T|Change to the second conditional (the speaker thinks it's unlikely).|If I win the match, I'll buy everyone dinner.|If I won the match, I would buy everyone dinner.;If I won the match, I'd buy everyone dinner.|Unlikely → past + would.
            T|Change to the first conditional (now it's possible).|If my brother came, he would help.|If my brother comes, he will help.;If my brother comes, he'll help.|Possible → present + will.
            T|Make a first conditional.|Maybe it will be sunny. Then we'll have a picnic.|If it's sunny, we'll have a picnic.;If it is sunny, we will have a picnic.|if + present, will.
            T|Make a second conditional.|I can't speak Chinese, so I can't work in Beijing.|If I could speak Chinese, I could work in Beijing.;If I spoke Chinese, I could work in Beijing.;If I spoke Chinese, I would work in Beijing.|Unreal → past.
            T|Make a zero conditional (always true).|If you mix blue and yellow, you will get green.|If you mix blue and yellow, you get green.|Fact → present.
            C|Maybe I'll finish early. I'll call you.|If I finish early, I'll call you.;If I finish early, I will call you.;I'll call you if I finish early.|Possible → first.
            C|I'm not a doctor. I can't help those people.|If I were a doctor, I could help those people.;If I was a doctor, I could help those people.;If I were a doctor, I would help those people.|Unreal → second.
            C|There might be a taxi. We'll take it.|If there's a taxi, we'll take it.;If there is a taxi, we will take it.|Possible → first.
            O|Put the conversation in order.|What will you do if you pass your exams?;I'll go to college in Delhi.;And what would you do if you won the lottery?;I'd buy a big house by the sea!|Real question, answer, imaginary question, answer.
            W|Write one real possibility for next weekend (first conditional) and one dream (second conditional).|If it doesn't rain on Saturday, I'll play football. If I had a boat, I'd sail to the Andamans.|16
            W|Write two sentences about the same situation, once as likely and once as unlikely.|If I get a bonus, I'll buy a new phone. If I got a big bonus, I'd buy a car.|14
            F|If you don't hurry, you ___ (miss) the bus.|will miss;'ll miss|Possible → will.
            X|If I would be the boss, I would give everyone Friday off.|If I were the boss, I would give everyone Friday off.;If I was the boss, I would give everyone Friday off.;If I were the boss, I'd give everyone Friday off.|No would in the if-part.
            M|Choose the correct sentence.|If you see Anu, tell her I'm sorry.|If you saw Anu, tell her I'm sorry.|If you will see Anu, tell her I'm sorry.|Possible → if + present, imperative.
            A|What would you do if you were invisible?
            """),
        B1Topic("gr-b1-wish-past", 27, wishPast, "I wish I had a car. I wish I could swim.", """
            F|I wish I ___ (have) more free time.|had|wish + past simple.
            F|I wish I ___ (can) speak Spanish.|could|can → could.
            F|She wishes she ___ (live) nearer the sea.|lived|wish + past simple.
            F|I wish it ___ (not / be) so hot today.|wasn't;weren't;was not;were not|wish + past negative.
            F|He wishes he ___ (know) the answer.|knew|know → knew.
            F|I wish my brother ___ (not / play) loud music at night.|didn't play;did not play|wish + didn't.
            F|I ___ you get the job! Good luck!|hope|Possible future → hope.
            F|We wish we ___ (have) a bigger kitchen.|had|wish + past.
            F|I wish I ___ (be) taller.|were;was|wish + were / was.
            F|Do you ever wish you ___ (can) fly?|could|wish + could.
            X|I wish I have a bigger house.|I wish I had a bigger house.|wish + past simple.
            X|I wish I can drive.|I wish I could drive.|can → could.
            X|I wish you pass your exam tomorrow.|I hope you pass your exam tomorrow.|Possible future → hope.
            X|She wish she had a sister.|She wishes she had a sister.|she → wishes.
            X|I wish I don't have to work today.|I wish I didn't have to work today.;I wish I did not have to work today.|wish + didn't.
            X|I wish I would know how to cook.|I wish I knew how to cook.|wish + past simple.
            M|Choose the correct sentence.|I wish I lived in Shimla.|I wish I live in Shimla.|I wish I will live in Shimla.|wish + past.
            M|'I wish I had a car.' This means:|I don't have a car.|I have a car.|I had a car before.|wish = not real now.
            M|Choose the correct sentence.|I wish I could play the piano.|I wish I can play the piano.|I wish I could playing the piano.|wish + could + verb.
            M|Your friend has an exam tomorrow. You say:|I hope it goes well!|I wish it went well!|I wish it goes well!|Possible future → hope.
            M|Choose the correct sentence.|He wishes he didn't have to work on Sundays.|He wishes he doesn't have to work on Sundays.|He wish he didn't have to work on Sundays.|wishes + past.
            A|I wish I knew more people here.
            A|She wishes she could sing.
            A|I wish it wasn't raining.
            A|We wish we had more time.
            T|Use 'I wish'.|I don't have a bike.|I wish I had a bike.|Opposite of reality.
            T|Use 'I wish'.|I can't swim.|I wish I could swim.|can't → could.
            T|Use 'I wish'.|My flat is very small.|I wish my flat wasn't so small.;I wish my flat weren't so small.;I wish my flat was bigger.;I wish my flat were bigger.|Opposite of reality.
            T|Use 'She wishes'.|She doesn't speak English well.|She wishes she spoke English well.;She wishes she spoke English better.|she → wishes + past.
            T|Use 'I wish'.|I have to wake up at five every day.|I wish I didn't have to wake up at five every day.|wish + didn't.
            C|I live far from my office. I'm unhappy about it.|I wish I didn't live far from my office.;I wish I lived near my office.;I wish I lived closer to my office.|wish + past.
            C|My parents don't understand me. I want them to.|I wish my parents understood me.|wish + past.
            C|I can't take a holiday this year. I'm sad.|I wish I could take a holiday this year.|wish + could.
            O|Put the message in order.|I'm so tired of this rain!;I wish it wasn't so grey and wet.;I wish I was on a beach somewhere sunny.;But I hope the weekend is better.|Complaint, wish, dream, hope.
            W|Write three sentences with 'I wish' about things in your life you would like to be different.|I wish I had more time for hobbies. I wish I could cook like my mother. I wish my office was closer.|18
            W|Write one wish about the present and one hope about the future.|I wish I spoke Tamil. I hope I visit Chennai next year.|10
            F|I wish you ___ (not / smoke). It's bad for you.|didn't smoke;did not smoke|wish + didn't.
            X|I wish I was knowing the answer.|I wish I knew the answer.|know → knew (state).
            M|Choose the correct sentence.|I wish there were more parks in my city.|I wish there are more parks in my city.|I wish there will be more parks in my city.|wish + past.
            A|I wish I could stay longer.
            """),
        B1Topic("gr-b1-would-rather-prefer", 28, wouldRather, "I'd rather stay in. I'd prefer to walk.", """
            F|I'd rather ___ (stay) at home tonight.|stay|would rather + base verb.
            F|I'd prefer ___ (walk). It's a nice day.|to walk|would prefer + to + verb.
            F|Would you ___ sit inside or outside?|rather|Would you rather...?
            F|I'd rather walk ___ take the bus.|than|would rather ... than.
            F|I'd prefer tea ___ coffee, please.|to|prefer + noun + to + noun.
            F|I'd rather ___ talk about it.|not|would rather not + verb.
            F|She'd prefer ___ to go out tonight.|not|would prefer not to.
            F|Would you prefer ___ eat now or later?|to|would prefer + to.
            F|I ___ (prefer) tea to coffee in general.|prefer|General preference → prefer (no would).
            F|We'd rather ___ (watch) a comedy than a horror film.|watch|would rather + base verb.
            X|I'd rather to stay here.|I'd rather stay here.;I would rather stay here.|would rather + base verb.
            X|I'd prefer stay at home.|I'd prefer to stay at home.;I would prefer to stay at home.|would prefer + to.
            X|I'd rather walk that drive.|I'd rather walk than drive.;I would rather walk than drive.|rather ... than.
            X|I'd rather not to go.|I'd rather not go.;I would rather not go.|would rather not + base verb.
            X|I'd prefer not go.|I'd prefer not to go.;I would prefer not to go.|prefer not TO.
            X|Would you rather to have pizza or pasta?|Would you rather have pizza or pasta?|Would you rather + base verb?
            M|Choose the correct sentence.|I'd rather take the train.|I'd rather to take the train.|I'd rather taking the train.|would rather + base verb.
            M|Choose the correct sentence.|I'd prefer to sit by the window.|I'd prefer sit by the window.|I'd prefer sitting by the window, rather.|would prefer + to.
            M|Choose the correct question.|Would you prefer tea or coffee?|Would you prefer to tea or coffee?|Do you would prefer tea or coffee?|prefer + noun.
            M|Choose the correct sentence.|I'd rather not discuss it now.|I'd rather don't discuss it now.|I'd rather not to discuss it now.|rather not + base verb.
            M|Choose the correct sentence.|She'd rather read than watch TV.|She'd rather read that watch TV.|She'd rather to read than watch TV.|rather + verb + than + verb.
            A|I'd rather eat at home tonight.
            A|Would you prefer to meet on Monday?
            A|I'd prefer not to say.
            A|They'd rather go by car than by train.
            T|Use 'would rather'.|I want to stay in tonight more than go out.|I'd rather stay in tonight than go out.;I would rather stay in tonight than go out.;I'd rather stay in tonight.|would rather ... than.
            T|Use 'would prefer'.|I'd rather sit in the front.|I'd prefer to sit in the front.;I would prefer to sit in the front.|would prefer + to.
            T|Make it negative with 'would rather'.|I don't want to answer that question.|I'd rather not answer that question.;I would rather not answer that question.|rather not + verb.
            T|Make it negative with 'would prefer'.|I don't want to drive at night.|I'd prefer not to drive at night.;I would prefer not to drive at night.|prefer not to + verb.
            T|Make a question with 'Would you rather'.|Do you want to go to the cinema or the beach?|Would you rather go to the cinema or the beach?|Would you rather + verb?
            C|I don't want to cook tonight. I want to order food.|I'd rather order food than cook tonight.;I'd rather order food tonight than cook.;I would rather order food than cook tonight.|rather ... than.
            C|I like trains more than buses for this trip.|I'd prefer to take the train rather than the bus.;I'd rather take the train than the bus.;I'd prefer the train to the bus.|would rather / prefer.
            C|You offer me juice or water. I want water.|I'd prefer water, please.;I'd rather have water, please.;I'd prefer water.|would prefer + noun.
            O|Put the conversation in order.|Shall we eat out tonight?;I'd rather stay in, to be honest.;OK. Would you prefer to cook or order?;Let's order. I'd rather not wash dishes tonight!|Suggestion, preference, choice, reason.
            W|Write three sentences about your preferences for the weekend with would rather and would prefer.|I'd rather sleep late than get up early. I'd prefer to meet my friends at home. I'd rather not go shopping.|18
            W|Write a 'Would you rather...?' question and your answer.|Would you rather live in the mountains or by the sea? I'd rather live by the sea.|14
            F|I'd rather ___ (have) the vegetable curry, please.|have|would rather + base verb.
            X|I'd prefer to walking.|I'd prefer to walk.;I would prefer to walk.|prefer + to + base verb.
            M|Choose the correct sentence.|I'd prefer a quiet table, please.|I'd prefer to a quiet table, please.|I'd rather a quiet table to have.|would prefer + noun.
            A|I'd rather walk than wait for the bus.
            """),
    )
}
