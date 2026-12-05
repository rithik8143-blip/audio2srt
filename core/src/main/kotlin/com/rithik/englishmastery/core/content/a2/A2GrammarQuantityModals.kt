package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 grammar, phase 2b: quantities and modal verbs. */
internal object A2GrammarQuantityModals {

    private val muchMany = rule("much-many", "much, many, a lot of", A2, SINGULAR_PLURAL,
        "Use many with plural nouns, much with uncountable nouns, and a lot of with both.",
        "many + plural: many books, many people. much + uncountable: much time, much money (mostly in questions and negatives). a lot of / lots of + both: a lot of friends, a lot of water. In positive sentences, 'a lot of' sounds more natural than 'much'.",
        listOf("How many brothers do you have?", "I don't have much time.", "There are a lot of people here.", "We drank a lot of water."),
        listOf("How much people came?" to "People is plural → how many.", "There are much cars." to "Plural → many / a lot of.", "I have much friends." to "Positive → a lot of friends."),
        "Shopping, cooking, talking about time and money.",
        "Count it? many. Can't count it? much. Not sure? a lot of.")

    private val fewLittle = rule("few-little", "a few and a little", A2, SINGULAR_PLURAL,
        "'A few' and 'a little' both mean 'a small amount, but some'.",
        "a few + plural countable: a few days, a few friends. a little + uncountable: a little milk, a little time. Without 'a' (few, little) the meaning is negative: almost none.",
        listOf("I have a few questions.", "Can I have a little sugar?", "We stayed for a few days.", "She speaks a little English."),
        listOf("I need a little eggs." to "Eggs are countable → a few eggs.", "Add a few salt." to "Salt is uncountable → a little salt.", "I have a few money." to "Money → a little money."),
        "Cooking, asking for small amounts, talking about time.",
        "a few + plural. a little + uncountable.")

    private val howMuchMany = rule("how-much-many", "How much? How many?", A2, QUESTIONS_NEGATIVES,
        "Use How many to ask about a number of things and How much to ask about an amount or a price.",
        "How many + plural noun: How many people? How many days? How much + uncountable noun: How much water? How much time? Price: How much is this? How much are these shoes?",
        listOf("How many children do you have?", "How much milk do we need?", "How much is this shirt?", "How many times have you been there?"),
        listOf("How much people work here?" to "People → how many.", "How many money do you have?" to "Money → how much.", "How much cost this?" to "How much does this cost? / How much is this?"),
        "Shopping, cooking, travel and everyday questions.",
        "Number → how many. Amount or price → how much.")

    private val compounds = rule("some-any-compounds", "something, anyone, nobody, everywhere", A2, WORD_CHOICE,
        "some-, any-, no- and every- join with -thing, -one/-body and -where.",
        "Positive: something, someone, somewhere. Questions and negatives: anything, anyone, anywhere. Negative meaning with a positive verb: nothing, no one/nobody, nowhere. All: everything, everyone, everywhere. These take a singular verb: Everyone is here.",
        listOf("Someone is at the door.", "Is there anything to eat?", "I didn't see anyone.", "Everyone likes her."),
        listOf("I didn't see nobody." to "One negative: I didn't see anybody / I saw nobody.", "Everyone are happy." to "Everyone → is.", "I want to go anywhere nice." to "Positive → somewhere nice."),
        "Everyday questions, offers and descriptions.",
        "some- positive, any- questions/negatives, no- = none, every- = all (singular verb).")

    private val must = rule("must-mustnt", "must and mustn't", A2, MODALS,
        "'Must' = it is necessary (a strong rule or your own strong feeling). 'Mustn't' = it is not allowed.",
        "must + base verb: You must wear a seat belt. mustn't + base verb: You mustn't smoke here. No -s, no 'to': She must go (not 'musts', not 'must to go').",
        listOf("You must show your ticket.", "I must call my mother today.", "You mustn't park here.", "Students mustn't use phones in the exam."),
        listOf("You must to wear a helmet." to "No 'to' after must.", "She musts finish today." to "must never takes -s.", "You mustn't to smoke." to "mustn't + base verb."),
        "Rules at work, school, on signs and in instructions.",
        "must = necessary. mustn't = not allowed.")

    private val haveTo = rule("have-to", "have to and don't have to", A2, MODALS,
        "'Have to' = it's necessary (often because of a rule). 'Don't have to' = it's not necessary, you can choose.",
        "I have to work on Saturday. She has to wear a uniform. Past: had to. Questions: Do you have to...? Don't have to ≠ mustn't: You don't have to come (it's your choice). You mustn't come (it's not allowed).",
        listOf("I have to get up at six for work.", "She has to take medicine every day.", "We don't have to pay; it's free.", "Did you have to wait long?"),
        listOf("She have to work late." to "She → has to.", "You don't have to smoke here." to "Not allowed → mustn't smoke.", "I must to go yesterday." to "Past → had to go."),
        "Talking about duties at work, rules and choices.",
        "have to = necessary. don't have to = not necessary (but OK).")

    private val should = rule("should-advice", "should and shouldn't for advice", A2, MODALS,
        "Use should to give advice or say what is a good idea.",
        "should + base verb: You should see a doctor. shouldn't: You shouldn't eat so much sugar. Questions: Should I call him? What should I do? I think you should... / I don't think you should...",
        listOf("You should drink more water.", "You shouldn't work so late.", "What should I wear?", "I think you should apologise."),
        listOf("You should to rest." to "No 'to' after should.", "She shoulds study." to "should never takes -s.", "I think you shouldn't to go." to "shouldn't + base verb."),
        "Giving advice to friends and family; asking for advice.",
        "should + base verb = good idea.")

    private val canCould = rule("can-could-requests", "can, could, may: requests and permission", A2, MODALS,
        "Use Can/Could you...? to ask someone to do something and Can/Could/May I...? to ask for permission.",
        "Requests: Can you help me? Could you open the window, please? (more polite). Permission: Can I sit here? Could I borrow your pen? May I come in? (formal). Answers: Sure. / Of course. / Sorry, ...",
        listOf("Could you help me with this bag?", "Can I use your phone?", "May I come in?", "Could you speak more slowly, please?"),
        listOf("Could you to help me?" to "No 'to': Could you help me?", "Can I to sit here?" to "Can I sit here?", "May you help me?" to "Requests → Can/Could you...?"),
        "Polite requests at work, in shops, on the phone.",
        "Could = more polite. May I = formal permission.")

    private val couldPast = rule("could-past", "could and couldn't for past ability", A2, MODALS,
        "'Could' is the past of 'can' for ability.",
        "I could swim when I was five. She couldn't come yesterday. Questions: Could you read when you were four? For one specific success, use 'was able to' or the past simple: I passed the test.",
        listOf("I could ride a bike when I was six.", "She couldn't sleep last night.", "We couldn't find the hotel.", "Could you speak English as a child?"),
        listOf("I can swim when I was a child." to "Past → could swim.", "She couldn't came." to "couldn't + base verb: come.", "I could to read at four." to "No 'to' after could."),
        "Talking about childhood and problems in the past.",
        "can → could for the past.")

    private val might = rule("might-may", "might and may: possibility", A2, MODALS,
        "Use might or may to say something is possible, but not sure.",
        "might/may + base verb: It might rain later. I may be late. Negative: might not / may not. Compare: It will rain (sure) — it might rain (maybe).",
        listOf("I might go to the party.", "It may rain this afternoon.", "She might not come.", "Take an umbrella; it might rain."),
        listOf("It might rains." to "might + base verb: rain.", "I might to come." to "No 'to' after might.", "Maybe it might rain." to "Use maybe OR might, not both."),
        "Plans you are not sure about, weather, guesses.",
        "might = maybe (about 50%).")

    private val wouldLike = rule("would-like-offers", "would like and Would you like...?", A2, MODALS,
        "Use would like to ask for things politely and Would you like...? to make offers and invitations.",
        "I'd like + noun: I'd like a coffee. I'd like + to + verb: I'd like to book a table. Offers: Would you like some tea? Invitations: Would you like to come to dinner? Answers: Yes, please. / No, thank you. / I'd love to.",
        listOf("I'd like a glass of water, please.", "Would you like some cake?", "Would you like to join us?", "We'd like to see the manager."),
        listOf("I would like go home." to "would like + to: I'd like to go.", "Do you like a cup of tea? (offer)" to "Offer → Would you like a cup of tea?", "I like a coffee, please." to "Polite order → I'd like a coffee."),
        "Ordering, offering and inviting politely.",
        "I'd like = polite I want. Would you like...? = offer.")

    private val letsSuggest = rule("suggestions", "Suggestions: Let's, Why don't we, How about", A2, MODALS,
        "Use these phrases to suggest doing something together.",
        "Let's + base verb: Let's go. Why don't we + base verb: Why don't we eat out? How about + -ing or noun: How about watching a film? How about Sunday? Shall we + base verb: Shall we start?",
        listOf("Let's take a taxi.", "Why don't we meet at six?", "How about going to the beach?", "Shall we order now?"),
        listOf("Let's to go." to "Let's + base verb: Let's go.", "How about go to the cinema?" to "How about + -ing: going.", "Why don't we going out?" to "Why don't we + base verb: go out."),
        "Making plans with friends, family and colleagues.",
        "Let's / Why don't we / Shall we + verb. How about + -ing.")

    val rules = listOf(muchMany, fewLittle, howMuchMany, compounds, must, haveTo, should, canCould, couldPast, might, wouldLike, letsSuggest)

    val topics = listOf(
        A2Topic("gr-a2-much-many", 71, muchMany, "many books, much time, a lot of people", """
            F|How ___ brothers do you have?|many|Plural → many.
            F|I don't have ___ time today.|much;enough;any;a lot of|Uncountable, negative → much.
            F|There are ___ of people at the station.|a lot|a lot of + noun.
            F|How ___ money do you need?|much|Uncountable → much.
            F|There weren't ___ cars on the road.|many;any|Plural → many.
            F|Did you drink ___ water?|much;any;enough|Uncountable question → much.
            F|She has ___ of friends in Delhi.|lots;a lot|lots of / a lot of.
            F|We didn't buy ___ vegetables.|many;any|Plural → many.
            X|How much people live in your house?|How many people live in your house?|People → many.
            X|There are much shops in this street.|There are many shops in this street.;There are a lot of shops in this street.|Plural → many.
            X|I have much work today.|I have a lot of work today.|Positive → a lot of.
            X|I don't have many money.|I don't have much money.;I do not have much money.|Money → much.
            X|We saw a lot people.|We saw a lot of people.|a lot OF.
            M|Choose the correct sentence.|How many eggs do we need?|How much eggs do we need?|How many egg do we need?|Plural → many.
            M|Choose the correct sentence.|There isn't much milk.|There isn't many milk.|There aren't much milk.|Uncountable → isn't much.
            M|Choose the most natural sentence.|I have a lot of homework.|I have much homework.|I have many homework.|Positive → a lot of.
            A|How many people came to the party?
            A|We don't have much time.
            A|There are a lot of trees in the park.
            T|Make a question with 'How many'.|She has three cousins.|How many cousins does she have?;How many cousins has she got?|How many + plural.
            T|Make it negative with 'much'.|We have a lot of bread.|We don't have much bread.;We do not have much bread.|Negative → much.
            W|Write three sentences about your kitchen today with many, much and a lot of.|We have a lot of rice. We don't have much milk. There aren't many vegetables in the fridge.|14
        """),
        A2Topic("gr-a2-few-little", 72, fewLittle, "a few days, a little sugar", """
            F|Can I ask you ___ few questions?|a|a few + plural.
            F|I need a ___ more time.|little|Uncountable → a little.
            F|We stayed in Goa for a ___ days.|few|Plural → a few.
            F|Add a ___ salt to the soup.|little|Uncountable → a little.
            F|There are a ___ apples in the bowl.|few|Plural → a few.
            F|She speaks a ___ French.|little|Uncountable → a little.
            F|I have a ___ friends in Mumbai.|few|Plural → a few.
            F|Can I have a ___ milk in my tea?|little|Uncountable → a little.
            X|I bought a little eggs.|I bought a few eggs.|Countable → a few.
            X|Can you give me a few water?|Can you give me a little water?|Uncountable → a little.
            X|We waited for a little minutes.|We waited for a few minutes.|Countable → a few.
            X|I have a few money left.|I have a little money left.|Money → a little.
            M|Choose the correct sentence.|I have a few ideas.|I have a little ideas.|I have a few idea.|Plural → a few.
            M|Choose the correct sentence.|There's a little rice left.|There's a few rice left.|There are a little rice left.|Uncountable → a little.
            M|'Few people came' means:|Almost nobody came.|Many people came.|Some people came; it was fine.|few (no 'a') = almost none.
            A|I have a few questions for you.
            A|Please add a little sugar.
            T|Rewrite with 'a few' or 'a little'.|I have some coins (not many).|I have a few coins.|Countable → a few.
            T|Rewrite with 'a few' or 'a little'.|There is some time (not much).|There is a little time.|Uncountable → a little.
            W|Write a short recipe instruction using 'a few' and 'a little'.|Add a little oil to the pan. Then add a few onions and a little salt.|12
        """),
        A2Topic("gr-a2-how-much-many", 73, howMuchMany, "How many people? How much water? How much is it?", """
            F|How ___ people work in your office?|many|Plural → how many.
            F|How ___ is this shirt?|much|Price → how much.
            F|How ___ water do you drink a day?|much|Uncountable → how much.
            F|How ___ times have you been to Delhi?|many|Plural → how many.
            F|How ___ are these mangoes?|much|Price → how much.
            F|How ___ sugar do you want?|much|Uncountable → how much.
            F|How ___ languages do you speak?|many|Plural → how many.
            X|How much people came?|How many people came?|People → how many.
            X|How many money do you earn?|How much money do you earn?|Money → how much.
            X|How much cost these shoes?|How much do these shoes cost?;How much are these shoes?|How much + do/are.
            X|How many time do we have?|How much time do we have?|Time (amount) → how much.
            M|Choose the correct question.|How many rooms are there?|How much rooms are there?|How many rooms there are?|Plural → how many.
            M|Choose the correct question.|How much is the ticket?|How many is the ticket?|How much the ticket is?|Price → how much.
            M|Choose the correct question.|How much luggage do you have?|How many luggages do you have?|How many luggage do you have?|Luggage is uncountable.
            A|How many students are in your class?
            A|How much does this phone cost?
            T|Ask the question.|I have two brothers.|How many brothers do you have?;How many brothers have you got?|Number → how many.
            T|Ask the question.|The bag is 700 rupees.|How much is the bag?;How much does the bag cost?|Price → how much.
            T|Ask the question.|We need two litres of milk.|How much milk do we need?|Amount → how much.
            W|Write three questions you might ask in a shop or market.|How much are these tomatoes? How many kilos do you want? How much is the delivery?|10
        """),
        A2Topic("gr-a2-compounds", 74, compounds, "something, anyone, nobody, everywhere", """
            F|There's ___ at the door. Can you open it?|someone;somebody|Positive → someone.
            F|Is there ___ to eat? I'm hungry.|anything|Question → anything.
            F|I didn't see ___ in the office.|anyone;anybody|Negative → anyone.
            F|___ likes her. She's very kind.|Everyone;Everybody|All people → everyone.
            F|I've looked ___ for my keys!|everywhere|All places → everywhere.
            F|There's ___ in the fridge. It's empty.|nothing|Empty → nothing.
            F|Let's go ___ quiet for dinner.|somewhere|Positive → somewhere.
            F|___ knows the answer. It's too difficult.|Nobody;No one|Negative meaning → nobody.
            X|I didn't see nobody.|I didn't see anybody.;I didn't see anyone.;I saw nobody.|One negative.
            X|Everyone are here.|Everyone is here.|Everyone → is.
            X|I don't have nothing to do.|I don't have anything to do.;I have nothing to do.|One negative.
            X|Somebody have taken my pen.|Somebody has taken my pen.|Somebody → has.
            M|Choose the correct sentence.|I want to tell you something.|I want to tell you anything.|I want to tell you nothing something.|Positive → something.
            M|Choose the correct sentence.|Nobody called me today.|Nobody didn't call me today.|Anybody called me today.|nobody + positive verb.
            M|Choose the correct question.|Do you know anyone in Pune?|Do you know someone anyone in Pune?|Do you know nobody in Pune?|Question → anyone.
            A|Everyone in my family likes cricket.
            A|Is there anything I can do?
            T|Make it negative.|I bought something.|I didn't buy anything.;I did not buy anything.|something → anything.
            T|Rewrite with 'nobody'.|There isn't anyone here.|There is nobody here.;Nobody is here.|nobody + positive verb.
            W|Write three sentences with something, anyone and everywhere.|I want to buy something for my mother. Did anyone call me? I have looked everywhere for my phone.|14
        """),
        A2Topic("gr-a2-must", 81, must, "You must wear a helmet. You mustn't smoke.", """
            F|You ___ wear a seat belt in the car. It's the law.|must;have to|Necessary → must.
            F|You ___ smoke in the hospital. (not allowed)|mustn't;must not|Not allowed → mustn't.
            F|I ___ remember to call my mother.|must;have to;should|Strong personal feeling → must.
            F|Passengers ___ talk to the driver. (not allowed)|mustn't;must not|Not allowed → mustn't.
            F|You must ___ (show) your ticket.|show|must + base verb.
            F|Students ___ use phones during the exam. (not allowed)|mustn't;must not|Not allowed → mustn't.
            F|She must ___ (finish) the report today.|finish|must + base verb.
            X|You must to wear a helmet.|You must wear a helmet.|No 'to' after must.
            X|She musts be home by ten.|She must be home by ten.|must never takes -s.
            X|You mustn't to park here.|You mustn't park here.;You must not park here.|mustn't + base verb.
            X|You must showing your ID.|You must show your ID.|must + base verb.
            X|Children must not to swim alone.|Children must not swim alone.;Children mustn't swim alone.|No 'to'.
            M|A sign says 'No photos'. It means:|You mustn't take photos.|You must take photos.|You don't must take photos.|Not allowed → mustn't.
            M|Choose the correct sentence.|Drivers must stop at red lights.|Drivers must to stop at red lights.|Drivers musts stop at red lights.|must + base verb.
            M|Choose the correct sentence.|You mustn't touch the wires.|You don't must touch the wires.|You mustn't touching the wires.|mustn't + base verb.
            A|You must arrive before nine.
            A|We mustn't forget her birthday.
            T|Write a rule with 'mustn't'.|No eating in the library.|You mustn't eat in the library.;You must not eat in the library.|Not allowed → mustn't.
            T|Write a rule with 'must'.|Show your ID at the gate.|You must show your ID at the gate.|Necessary → must.
            W|Write three rules for a library or an office, with must and mustn't.|You must be quiet. You mustn't use your phone. You must return books in two weeks.|12
        """),
        A2Topic("gr-a2-have-to", 82, haveTo, "I have to work. You don't have to come.", """
            F|I ___ to get up at six for work.|have|I → have to.
            F|She ___ to wear a uniform at school.|has|She → has to.
            F|You ___ have to pay. It's free.|don't;do not|Not necessary → don't have to.
            F|Yesterday I ___ to work until nine.|had|Past → had to.
            F|___ you have to work on Saturdays?|Do|Question → Do you have to...?
            F|He ___ have to cook. His wife cooks. (not necessary)|doesn't;does not|He → doesn't have to.
            F|Did you ___ to wait long at the bank?|have|Did + have to.
            F|We ___ to leave now or we'll miss the bus.|have|We → have to.
            X|She have to take the bus.|She has to take the bus.|She → has to.
            X|I must to go to work yesterday.|I had to go to work yesterday.|Past → had to.
            X|You don't have to smoke here. It's a hospital.|You mustn't smoke here. It's a hospital.;You must not smoke here. It's a hospital.|Not allowed → mustn't.
            X|Do she have to work today?|Does she have to work today?|She → does.
            X|He doesn't has to come.|He doesn't have to come.;He does not have to come.|After doesn't → have.
            M|'You don't have to bring food' means:|You can bring food, but it's not necessary.|You are not allowed to bring food.|You must bring food.|don't have to = not necessary.
            M|Choose the correct sentence.|We had to wait for an hour.|We must waited for an hour.|We have to waited for an hour.|Past → had to.
            M|Choose the correct question.|Does your brother have to wear a tie?|Has your brother to wear a tie?|Does your brother has to wear a tie?|Does + subject + have to.
            A|I have to finish this report today.
            A|You don't have to come if you're busy.
            T|Change to the past.|I have to call the bank.|I had to call the bank.|have to → had to.
            T|Make it negative (not necessary).|We have to buy tickets.|We don't have to buy tickets.;We do not have to buy tickets.|don't have to.
            T|Make a question.|She has to work late.|Does she have to work late?|Does + she + have to.
            W|Write two things you have to do every week and one thing you don't have to do.|I have to go to the office five days a week. I have to cook on Sundays. I don't have to work at weekends.|15
        """),
        A2Topic("gr-a2-should", 83, should, "You should see a doctor. You shouldn't work so late.", """
            F|You look ill. You ___ see a doctor.|should;must|Advice → should.
            F|You ___ eat so much sugar. It's bad for you.|shouldn't;should not|Negative advice → shouldn't.
            F|What ___ I wear to the interview?|should|Asking for advice → should.
            F|I think you ___ apologise to her.|should|Advice → should.
            F|You should ___ (drink) more water.|drink|should + base verb.
            F|He ___ drive so fast. It's dangerous.|shouldn't;should not|Negative advice → shouldn't.
            F|___ I call him or send a message?|Should|Asking for advice.
            F|You shouldn't ___ (stay) up so late.|stay|shouldn't + base verb.
            X|You should to rest.|You should rest.|No 'to' after should.
            X|She shoulds study more.|She should study more.|should never takes -s.
            X|You shouldn't to worry.|You shouldn't worry.;You should not worry.|shouldn't + base verb.
            X|Do I should call her?|Should I call her?|Question → Should I...?
            X|You should going to bed early.|You should go to bed early.|should + base verb.
            M|Your friend has a headache. You say:|You should take a rest.|You should to take a rest.|You must taking a rest.|should + base verb.
            M|Choose the correct question.|What should I do?|What I should do?|What should I to do?|What + should + I + verb.
            M|Choose the best advice for someone who is always tired.|You should sleep more.|You shouldn't sleep.|You should sleeping more.|should + base verb.
            A|You should save some money every month.
            A|What should we buy for her birthday?
            T|Give advice with 'should'.|My English is weak. (practise every day)|You should practise every day.;You should practice every day.|should + base verb.
            T|Give advice with 'shouldn't'.|I eat a lot of junk food.|You shouldn't eat a lot of junk food.;You should not eat a lot of junk food.;You shouldn't eat so much junk food.|shouldn't + base verb.
            W|A friend wants to learn English fast. Give three pieces of advice with should/shouldn't.|You should read English news every day. You should talk to people in English. You shouldn't be afraid of mistakes.|15
        """),
        A2Topic("gr-a2-can-could-requests", 84, canCould, "Could you help me? Can I sit here? May I come in?", """
            F|___ you open the window, please?|Could;Can|Request → Could/Can you.
            F|___ I borrow your pen?|Can;Could;May|Permission → Can/Could/May I.
            F|Could you ___ (speak) more slowly, please?|speak|could + base verb.
            F|___ I come in, sir?|May;Can;Could|Formal permission → May I.
            F|Can I ___ (use) your phone?|use|can + base verb.
            F|'Could you help me?' — '___ course.'|Of|Of course.
            X|Could you to help me?|Could you help me?|No 'to'.
            X|Can I to sit here?|Can I sit here?|No 'to'.
            X|May you open the door?|Could you open the door?;Can you open the door?|Requests → Can/Could you.
            X|Could you passing the salt?|Could you pass the salt?|could + base verb.
            M|Which request is the most polite?|Could you help me, please?|Help me.|You help me?|Could you... please = polite.
            M|You want to leave the meeting early. You ask your boss:|Could I leave a little early today?|I leave early.|Can you leave early?|Permission → Could I...?
            M|A good answer to 'Can I sit here?' is:|Sure, go ahead.|Yes, you sit.|No, you don't can.|Sure = yes.
            A|Could you call me back later?
            A|Can I pay by card?
            T|Make it polite with 'Could you'.|Close the door.|Could you close the door, please?;Could you close the door?|Could you + verb.
            T|Ask for permission with 'Can I'.|You want to use the bathroom.|Can I use the bathroom?;Can I use the bathroom, please?|Can I + verb.
            W|Write two polite requests and one request for permission you might use at work.|Could you send me the file, please? Could you check this email? Can I leave at four today?|12
        """),
        A2Topic("gr-a2-could-past", 85, couldPast, "I could swim when I was five", """
            F|I ___ ride a bike when I was six.|could;couldn't;could not|Past ability → could.
            F|She ___ sleep last night because of the noise.|couldn't;could not|Not able, past → couldn't.
            F|We ___ find the hotel. We were lost.|couldn't;could not|Not able, past → couldn't.
            F|___ you read when you were four?|Could|Question → Could you...?
            F|My grandfather could ___ (speak) four languages.|speak|could + base verb.
            F|I couldn't ___ (hear) you. Can you repeat?|hear|couldn't + base verb.
            X|I can swim when I was a child.|I could swim when I was a child.|Past → could.
            X|She couldn't came to the party.|She couldn't come to the party.;She could not come to the party.|couldn't + base verb.
            X|We could to see the sea.|We could see the sea.|No 'to'.
            X|He didn't could find his keys.|He couldn't find his keys.;He could not find his keys.|Negative → couldn't.
            M|Choose the correct sentence.|When I was young, I could run fast.|When I was young, I can run fast.|When I was young, I could ran fast.|Past → could + base verb.
            M|Choose the correct question.|Could you swim at age ten?|Did you could swim at age ten?|Could you swam at age ten?|Could + you + base verb.
            A|I couldn't sleep last night.
            A|My sister could read at the age of four.
            T|Change to the past.|I can't find my phone.|I couldn't find my phone.;I could not find my phone.|can't → couldn't.
            T|Change to the past.|She can speak Hindi.|She could speak Hindi.|can → could.
            W|Write three sentences about what you could and couldn't do as a child.|When I was a child, I could climb trees. I couldn't swim. I could draw very well.|14
        """),
        A2Topic("gr-a2-might", 86, might, "It might rain. I may be late.", """
            F|Take an umbrella. It ___ rain later.|might;may|Possible → might/may.
            F|I'm not sure. I ___ go to the party.|might;may|Not sure → might.
            F|She ___ not come. She's very busy.|might;may|Possible negative → might not.
            F|It might ___ (be) cold tonight.|be|might + base verb.
            F|We may ___ (move) to Pune next year.|move|may + base verb.
            F|He ___ be at home. I'm not sure.|might;may|Possible → might.
            X|It might rains tomorrow.|It might rain tomorrow.|might + base verb.
            X|I might to come later.|I might come later.|No 'to'.
            X|Maybe she might call.|She might call.;Maybe she will call.|Use maybe OR might.
            X|He mights be right.|He might be right.|might never takes -s.
            M|'I might go to Goa.' This means:|Maybe I will go.|I will definitely go.|I went to Goa.|might = maybe.
            M|Choose the correct sentence.|The shop may be closed now.|The shop may is closed now.|The shop may to be closed now.|may + base verb.
            M|Which is most certain?|It will rain.|It might rain.|It may rain.|will = sure.
            A|I might be late tomorrow.
            A|It may snow in the mountains.
            T|Rewrite with 'might'.|Maybe I will buy a car.|I might buy a car.|maybe will → might.
            T|Rewrite with 'might not'.|Maybe she won't come.|She might not come.|maybe won't → might not.
            W|Write three things you might do next weekend.|I might go to the cinema. I might visit my cousins. If it rains, I might stay at home.|12
        """),
        A2Topic("gr-a2-would-like", 87, wouldLike, "I'd like a coffee. Would you like some tea?", """
            F|I'd ___ a glass of water, please.|like|I'd like + noun.
            F|Would you like ___ (come) to dinner?|to come|would like + to.
            F|___ you like some cake?|Would|Offer → Would you like.
            F|We'd like ___ (book) a table for four.|to book|would like + to.
            F|'Would you like tea?' — 'Yes, ___.'|please|Yes, please.
            F|I ___ like to speak to the manager.|would;'d|Polite → would like.
            X|I would like go home.|I would like to go home.;I'd like to go home.|would like + to.
            X|Do you like a cup of coffee? (offer)|Would you like a cup of coffee?|Offer → Would you like.
            X|I like a sandwich, please. (ordering)|I'd like a sandwich, please.;I would like a sandwich, please.|Ordering → I'd like.
            X|Would you like coming with us?|Would you like to come with us?|would like + to.
            M|A waiter asks what you want. You say:|I'd like the fish, please.|I like the fish.|I want fish now.|Polite → I'd like.
            M|You offer a guest a drink. You say:|Would you like something to drink?|Do you like something to drink?|You want drink?|Offer → Would you like.
            M|'Would you like to join us?' The best answer is:|I'd love to, thanks!|Yes, I like.|Yes, I would like join.|I'd love to.
            A|Would you like to see the menu?
            A|I'd like to open a bank account.
            T|Make it polite.|I want a coffee.|I'd like a coffee.;I would like a coffee.;I'd like a coffee, please.|want → would like.
            T|Make an invitation with 'Would you like'.|Come to my party.|Would you like to come to my party?|Would you like + to.
            W|Write a short conversation (3 lines) where you offer a guest something to eat and drink.|Would you like some tea? Yes, please. Would you like some biscuits too?|10
        """),
        A2Topic("gr-a2-suggestions", 88, letsSuggest, "Let's go. Why don't we...? How about...?", """
            F|___ go to the beach on Sunday.|Let's|Let's + base verb.
            F|Why don't we ___ (eat) out tonight?|eat|Why don't we + base verb.
            F|How about ___ (watch) a film?|watching|How about + -ing.
            F|___ we start the meeting?|Shall|Shall we + verb.
            F|Let's ___ (take) a taxi. It's late.|take|Let's + base verb.
            X|Let's to go to the park.|Let's go to the park.|Let's + base verb.
            X|How about go to the cinema?|How about going to the cinema?|How about + -ing.
            X|Why don't we going out?|Why don't we go out?|Why don't we + base verb.
            X|Let's we eat now.|Let's eat now.|Let's already includes 'us'.
            M|Choose the correct suggestion.|How about ordering pizza?|How about order pizza?|How about to order pizza?|How about + -ing.
            M|Choose the correct suggestion.|Shall we meet at six?|Shall we meeting at six?|Shall we to meet at six?|Shall we + base verb.
            M|Your friend suggests a film. You agree:|Good idea! Let's go.|Let's going.|Yes, we go let's.|Let's + base verb.
            A|Why don't we have lunch together?
            A|How about meeting at the station?
            T|Rewrite with 'Let's'.|We should go home now.|Let's go home now.|Let's + base verb.
            T|Rewrite with 'How about'.|Let's play cricket.|How about playing cricket?|How about + -ing.
            W|Write three suggestions for a weekend with friends (Let's, Why don't we, How about).|Let's go to the lake on Saturday. Why don't we have a picnic? How about inviting Ravi too?|14
        """),
    )
}
