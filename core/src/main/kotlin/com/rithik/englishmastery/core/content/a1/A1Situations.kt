package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Real-life English at A1: ready-to-use phrases for everyday situations, a model dialogue,
 * listening (phone voice), choosing the right phrase, and short writing. Format: see A1Bank.
 */
internal object A1Situations {

    private fun situation(
        id: String, order: Int, title: String, summary: String,
        phrases: List<String>, dialogue: String, tip: String, lines: () -> String,
    ): Lesson = lesson(id, Module.REAL_LIFE, A1, order, title, summary, listOf("sentence-basics"), minutes = 15) {
        section("Key phrases", "Learn these as complete chunks. You don't need to build them word by word.", *phrases.toTypedArray())
        section("Model dialogue", dialogue)
        section("Sound polite", tip)
        exercises(MistakeCategory.STYLE, listOf("sentence-basics")) { A1Bank.parse(this, lines(), id) }
    }

    val lessons: List<Lesson> = listOf(
        situation("rl-a1-meeting", 1, "Meeting new people", "Say hello, introduce yourself, ask simple questions",
            listOf("Hi, I'm Kiran. | Introducing yourself", "Nice to meet you. | When you meet someone new", "Where are you from? | Asking about someone",
                "What do you do? | Asking about someone's job", "This is my friend, Sara. | Introducing someone else", "See you later! | Leaving"),
            """
                Ravi: Hi, I'm Ravi.
                Anna: Hello, Ravi. I'm Anna. Nice to meet you.
                Ravi: Nice to meet you too. Where are you from?
                Anna: I'm from Kochi. And you?
                Ravi: I'm from Guntur. What do you do?
                Anna: I'm a nurse. What about you?
                Ravi: I work in a bank.
            """,
            "Answer a question and then ask it back: 'I'm from Kochi. And you?' It keeps the conversation going and sounds friendly.") {
            """
            M|Someone says 'Nice to meet you.' You answer:|Nice to meet you too.|Yes, I meet you.|Thank you, goodbye.|Repeat it back with 'too'.
            M|You want to know someone's job. You ask:|What do you do?|What are you doing job?|Who is your job?|'What do you do?' asks about someone's job.
            M|You introduce your friend Sara. You say:|This is my friend, Sara.|He is Sara my friend.|Sara is this friend.|This is + name.
            M|Someone asks 'How are you?' The best answer is:|Fine, thanks. And you?|I am 25.|I'm from Delhi.|Answer, then ask back.
            F|Hi, ___ Meena. What's your name?|I'm;I am|Introduce yourself with I'm.
            F|Where are you ___? — I'm from Pune.|from|Where are you from?
            F|I'm from Goa. ___ you?|And;What about|Ask the question back.
            A|Where do you live?
            A|What do you do?
            X|What is you name?|What is your name?;What's your name?|your = belonging to you.
            X|I from Kerala.|I'm from Kerala.;I am from Kerala.|Add am.
            O|Put the conversation in order.|Hi, I'm Raj.;Hello, Raj. I'm Mira. Nice to meet you.;Nice to meet you too. Where are you from?;I'm from Mysore.|Greeting, name, question, answer.
            Q|Hi, I'm Tom. I'm from London. — Hello, Tom. I'm Leela. I'm from Chennai.|Where is Leela from?|Chennai|London|Mumbai|'I'm from Chennai.'
            Q|What do you do, Sunil? — I'm an engineer. I work for a car company.|What is Sunil's job?|Engineer|Driver|Teacher|'I'm an engineer.'
            D|Nice to meet you too.
            D|Where are you from?
            W|Write how you introduce yourself to a new neighbour: name, where you are from and what you do.|Hi, I'm Arjun. I'm from Nellore, and I work as an accountant. Nice to meet you.|12
            """
        },
        situation("rl-a1-cafe", 2, "At a café or restaurant", "Order food and drinks, ask for the bill",
            listOf("Can I have a coffee, please? | Ordering", "I'd like the vegetable biryani. | Ordering (polite)", "Could we see the menu, please? | Asking for the menu",
                "Is it spicy? | Asking about food", "Can I have the bill, please? | Paying", "A table for two, please. | Arriving"),
            """
                Waiter: Good evening. A table for two?
                Customer: Yes, please.
                Waiter: Here's the menu. What would you like?
                Customer: I'd like the paneer curry and two chapatis, please.
                Waiter: Anything to drink?
                Customer: A mango lassi, please.
                ...
                Customer: Excuse me, can I have the bill, please?
            """,
            "'I'd like...' and 'Can I have..., please?' are polite. 'Give me...' sounds rude in English, even if it is normal in your language.") {
            """
            M|You want to order politely. You say:|I'd like a masala dosa, please.|Give me masala dosa.|I want dosa now.|I'd like... please = polite.
            M|You want to pay. You say:|Can I have the bill, please?|Give the money paper.|Where is my payment?|Ask for the bill.
            M|The waiter asks 'Anything to drink?' You answer:|Just water, please.|Yes, I drink.|No, I eat.|Name the drink.
            M|You arrive with three friends. You say:|A table for four, please.|We are table four.|Four people sit.|A table for + number.
            F|___ I have a cup of tea, please?|Can;Could|Can I have...?
            F|I'd ___ the chicken soup, please.|like|I'd like...
            F|Could we see the ___, please?|menu|The list of food.
            F|Is it ___? I don't like hot food.|spicy|spicy = hot food.
            A|Can I have some water, please?
            A|We'd like a table for two.
            X|I would like a coffee, please give.|I would like a coffee, please.;I'd like a coffee, please.|Please goes at the end.
            X|Can I have bill please?|Can I have the bill, please?|the bill.
            O|Put the conversation in order.|Good afternoon. What would you like?;A cheese sandwich, please.;Anything to drink?;A cold coffee, please.|Waiter asks, customer orders, waiter asks, customer answers.
            Q|What would you like? — Two idlis and a coffee, please. — Anything else? — No, thank you.|What does the customer order?|Two idlis and a coffee|Two coffees|One idli and tea|'Two idlis and a coffee.'
            Q|Excuse me, can I have the bill? — Of course. That's four hundred and fifty rupees.|How much is the bill?|450 rupees|415 rupees|540 rupees|'four hundred and fifty'.
            D|Can I have the bill, please?
            D|I'd like a cup of tea.;I would like a cup of tea.
            W|Write what you say to order your favourite meal and a drink.|I'd like a vegetable biryani and a sweet lassi, please.|8
            """
        },
        situation("rl-a1-shop", 3, "Shopping for things", "Ask for things, prices, sizes and colours",
            listOf("How much is this? | Asking the price", "How much are these? | Plural things", "Have you got this in a smaller size? | Size",
                "Have you got it in black? | Colour", "Can I try it on? | Clothes", "I'll take it. | Deciding to buy", "I'm just looking, thanks. | Not ready to buy"),
            """
                Assistant: Can I help you?
                Customer: Yes, how much is this shirt?
                Assistant: It's 799 rupees.
                Customer: Have you got it in a large?
                Assistant: Yes, here you are.
                Customer: Can I try it on?
                Assistant: Sure. The changing room is over there.
                Customer: It's perfect. I'll take it.
            """,
            "Use 'this/that' for one thing and 'these/those' for more: 'How much are these shoes?'") {
            """
            M|An assistant asks 'Can I help you?' but you only want to look. You say:|I'm just looking, thanks.|No, go away.|I don't need you.|Polite: I'm just looking.
            M|You want to buy the jeans. You say:|I'll take them.|I take it jeans.|I am buy.|I'll take it/them.
            M|You ask about two T-shirts. You say:|How much are these T-shirts?|How much is these T-shirts?|How many are these T-shirts?|Plural → are; price → how much.
            M|The shirt is too small. You ask:|Have you got a bigger size?|Is there more big size?|Give me big.|Have you got...?
            F|How much ___ this bag?|is|One thing → is.
            F|Can I ___ it on?|try|try on clothes.
            F|Have you got this in ___? I don't like red.|blue;black;white;green|Name another colour.
            F|Do you take ___? — Yes, Visa and Mastercard.|cards|Pay by card.
            A|Can I pay by card?
            A|Have you got these shoes in size nine?
            X|How much cost this?|How much does this cost?;How much is this?|How much + is/does...cost.
            X|I am just look.|I'm just looking.;I am just looking.|just looking.
            O|Put the conversation in order.|Can I help you?;Yes, how much is this watch?;It's two thousand rupees.;OK, I'll take it.|Offer, question, price, decision.
            Q|How much are the bananas? — Forty rupees for a dozen.|How much is a dozen bananas?|40 rupees|14 rupees|4 rupees|'Forty rupees for a dozen.'
            Q|Have you got this dress in green? — Sorry, only in red and yellow.|Which colours are there?|Red and yellow|Green and red|Only green|'only in red and yellow'.
            D|How much is this?
            D|I'm just looking, thanks.;I am just looking, thanks.
            W|Write what you say in a shoe shop: you want black shoes in size eight.|Hello. Have you got these shoes in black, in size eight, please?|8
            """
        },
        situation("rl-a1-way", 4, "Asking the way", "Ask for places and understand simple directions",
            listOf("Excuse me, where is the station? | Asking", "Is there a bank near here? | Asking", "Go straight on. | Direction",
                "Turn left / right at the traffic lights. | Direction", "It's on your left. | Position", "Is it far? | Distance", "Thank you for your help. | Ending"),
            """
                Tourist: Excuse me, is there a pharmacy near here?
                Woman: Yes. Go straight on and turn right at the bank.
                Tourist: Turn right at the bank?
                Woman: That's right. The pharmacy is on your left, next to a café.
                Tourist: Is it far?
                Woman: No, about five minutes.
                Tourist: Thank you very much.
            """,
            "Repeat the important part to check: 'Turn right at the bank?' It's natural and helps you remember.") {
            """
            M|You want to ask a stranger the way. You start with:|Excuse me, ...|Hey you, ...|Listen, ...|Excuse me = polite start.
            M|Someone says 'It's opposite the school.' The place is:|on the other side of the road from the school|inside the school|behind the school|opposite = facing.
            M|You want to know the distance. You ask:|Is it far?|Is it long?|How much is it?|Is it far? = distance.
            F|Excuse me, ___ is the bus station?|where|Asking for a place → where.
            F|Is ___ an ATM near here?|there|Is there...?
            F|Go straight ___ and turn left.|on|go straight on.
            F|Turn right at the traffic ___.|lights|traffic lights.
            A|Is there a bank near here?
            A|The hotel is on your right.
            X|Where is station?|Where is the station?|the station.
            X|Excuse me, where the hospital is?|Excuse me, where is the hospital?|Where + is + place.
            O|Put the conversation in order.|Excuse me, where is the post office?;Go straight on and take the first left.;The first left?;Yes, it's next to the bank.|Question, directions, check, confirmation.
            Q|Excuse me, where's the museum? — Go straight on, then turn left at the temple. It's on your right.|Where do you turn left?|At the temple|At the museum|At the bank|'turn left at the temple'.
            Q|Is the station far? — Yes, it's about three kilometres. Take a bus.|How should the person go?|By bus|On foot|By train|'Take a bus.'
            D|Excuse me, where is the station?
            D|Turn left at the traffic lights.
            W|Write directions from your house to the nearest shop (2–3 sentences).|Go out of the gate and turn left. Walk straight on for two minutes. The shop is on your right, next to the temple.|12
            """
        },
        situation("rl-a1-transport", 5, "Tickets and transport", "Buy tickets, ask about times and platforms",
            listOf("A ticket to Chennai, please. | Buying", "A return ticket, please. | There and back", "What time is the next bus? | Times",
                "Which platform does it leave from? | Platform", "Does this bus go to the airport? | Checking", "How long does it take? | Journey time"),
            """
                Passenger: A return ticket to Vijayawada, please.
                Clerk: That's 340 rupees.
                Passenger: What time is the next train?
                Clerk: At 10:15, from platform three.
                Passenger: How long does it take?
                Clerk: About two hours.
            """,
            "A 'single' (or one-way) ticket is for one journey. A 'return' ticket is to go and come back.") {
            """
            M|You want to go and come back. You ask for:|a return ticket|a single ticket|a back ticket|return = there and back.
            M|You are not sure the bus goes to the market. You ask:|Does this bus go to the market?|This bus market?|Is bus going market there?|Does this bus go to...?
            M|You want the journey time. You ask:|How long does it take?|How far time?|What long is it?|How long does it take?
            F|What time is the ___ train to Delhi?|next|the next train.
            F|Which ___ does the train leave from? — Platform six.|platform|platform = where trains stop.
            F|A ___ ticket to Mumbai, please. I'm not coming back.|single;one-way|One journey → single.
            F|How ___ is a ticket to Tirupati? — 250 rupees.|much|Price → how much.
            A|What time does the bus leave?
            A|How long does the journey take?
            X|What time leaves the next bus?|What time does the next bus leave?|What time + does + subject + leave.
            X|A ticket at Goa, please.|A ticket to Goa, please.|ticket to a place.
            O|Put the conversation in order.|Two tickets to Ooty, please.;Single or return?;Return, please.;That's six hundred rupees.|Request, question, answer, price.
            Q|The next bus to the airport leaves at quarter past four from stop B.|When does the bus leave?|4:15|4:45|5:15|'quarter past four'.
            Q|Does this train stop at Ongole? — No, it doesn't. Take the next one at eleven.|What should the passenger do?|Take the eleven o'clock train|Get on this train|Take a bus|'Take the next one at eleven.'
            D|A return ticket, please.
            D|Which platform does it leave from?
            W|Write what you say at the ticket counter: you want two return tickets to Hyderabad for tomorrow morning.|Two return tickets to Hyderabad for tomorrow morning, please. What time is the first train?|10
            """
        },
        situation("rl-a1-hotel", 6, "At a hotel", "Check in, ask about the room and services",
            listOf("I have a reservation. | Checking in", "My name is ... | Giving your name", "What time is breakfast? | Asking",
                "Is there wifi in the room? | Asking", "The air conditioner doesn't work. | A problem", "What time is check-out? | Leaving"),
            """
                Receptionist: Good evening. Can I help you?
                Guest: Hello. I have a reservation. My name is Suresh Kumar.
                Receptionist: Yes, a double room for two nights. Here's your key. Room 305.
                Guest: Thank you. What time is breakfast?
                Receptionist: From seven to ten, in the restaurant.
                Guest: And what time is check-out?
                Receptionist: Twelve o'clock.
            """,
            "To report a problem politely, start with 'Excuse me' or 'Sorry, but...': 'Sorry, but the shower doesn't work.'") {
            """
            M|You arrive at a hotel you booked. You say:|I have a reservation.|I have a room yesterday.|Give me my booking.|I have a reservation.
            M|The light in your room is broken. You say:|Excuse me, the light in my room doesn't work.|Your light is bad.|Light no.|Explain the problem politely.
            M|You want to know when you must leave. You ask:|What time is check-out?|When I go out?|What time is exit?|check-out time.
            F|What time ___ breakfast?|is|What time is...?
            F|Is ___ wifi in the room?|there|Is there...?
            F|The shower ___ work.|doesn't;does not|It → doesn't.
            F|Could I have an extra ___, please? I'm cold at night.|blanket|You sleep under a blanket.
            A|What time is check-out?
            A|Can I have another towel, please?
            X|The TV not working.|The TV isn't working.;The TV doesn't work.;The TV is not working.|Add isn't / doesn't.
            X|I have reservation.|I have a reservation.|a reservation.
            O|Put the conversation in order.|Good evening. How can I help you?;I have a reservation for tonight.;What's your name, please?;Priya Reddy.|Greeting, reservation, question, answer.
            Q|Your room is on the fourth floor. The lift is on your left. Breakfast is from half past six.|Where is the room?|On the fourth floor|On the fourteenth floor|On the first floor|'on the fourth floor'.
            Q|Excuse me, is there a car park? — Yes, behind the hotel. It's free for guests.|How much is the car park for guests?|It's free.|100 rupees a day|It's not for guests.|'It's free for guests.'
            D|I have a reservation.
            D|What time is breakfast?
            W|Write a message to the hotel: the air conditioner in room 210 is not working.|Hello, I'm in room 210. The air conditioner is not working. Can someone help, please?|12
            """
        },
        situation("rl-a1-doctor", 7, "At the doctor's and the pharmacy", "Say what is wrong and understand simple instructions",
            listOf("I don't feel well. | General", "I've got a headache / a cough / a fever. | Symptoms", "My stomach hurts. | Pain",
                "Since yesterday. | How long", "How often do I take it? | Medicine", "Do I need a prescription? | Pharmacy"),
            """
                Doctor: Hello. What's the problem?
                Patient: I've got a sore throat and a cough.
                Doctor: How long have you had it?
                Patient: Since Monday.
                Doctor: OK. Take this syrup twice a day, after food. Drink warm water and rest.
                Patient: Thank you, doctor.
            """,
            "Use 'I've got' + illness: I've got a cold. Use 'My ... hurts' for pain: My back hurts.") {
            """
            M|Your head hurts. You say:|I've got a headache.|I have head pain doing.|My head is a headache.|I've got a headache.
            M|The doctor asks 'How long have you had it?' You answer:|Since Tuesday.|At Tuesday.|Tuesday is it.|Since + day.
            M|At the pharmacy, you want to know the dose. You ask:|How often do I take it?|How many I eat?|When medicine?|How often...?
            F|I've ___ a cold.|got|I've got...
            F|My stomach ___.|hurts|My ... hurts.
            F|Take one tablet three times a ___.|day|times a day.
            F|I don't feel ___. I think I have a fever.|well;good|feel well.
            A|I've got a bad cough.
            A|My back hurts a lot.
            X|I have got fever.|I have got a fever.;I've got a fever.|a fever.
            X|My head is hurt.|My head hurts.|Use the verb: my head hurts.
            O|Put the conversation in order.|What's the problem?;I've got a headache and a fever.;Since when?;Since last night.|Question, symptoms, question, answer.
            Q|Take these tablets twice a day, in the morning and at night, for five days.|How long should the patient take the tablets?|Five days|Two days|Ten days|'for five days'.
            Q|You need to rest. Don't go to work tomorrow, and drink a lot of water.|What does the doctor say about tomorrow?|Don't go to work.|Go to work in the afternoon.|Come back tomorrow.|'Don't go to work tomorrow.'
            D|I don't feel well.;I do not feel well.
            D|How often do I take it?
            W|Write what you tell the doctor: what is wrong and since when.|I've got a sore throat and a fever. It started on Sunday.|9
            """
        },
        situation("rl-a1-phone", 8, "On the phone", "Start a call, ask for someone, leave a message",
            listOf("Hello, this is Ravi. | Saying who you are", "Can I speak to Mr Shah, please? | Asking for someone", "Just a moment, please. | Waiting",
                "Can I leave a message? | When someone isn't there", "Can you call me back? | Asking", "Sorry, can you say that again? | Not hearing well"),
            """
                Receptionist: Good morning, Star Computers.
                Caller: Hello, this is Anil Varma. Can I speak to Ms Rao, please?
                Receptionist: I'm sorry, she's in a meeting. Can I take a message?
                Caller: Yes, please. Can she call me back? My number is 98480 12345.
                Receptionist: OK, I'll tell her.
            """,
            "On the phone, say 'This is...' not 'I am...': 'Hello, this is Priya.' Spell difficult names: 'Varma, V-A-R-M-A.'") {
            """
            M|You start a phone call. You say:|Hello, this is Meena.|Hello, I am the Meena.|Hello, here Meena is.|On the phone: This is...
            M|The person you want isn't there. You ask:|Can I leave a message?|Can I go message?|I message you leave?|Can I leave a message?
            M|You didn't hear the number. You say:|Sorry, can you say that again?|What? Again!|Repeat.|Polite request.
            F|Can I ___ to Mr Khan, please?|speak;talk|speak to someone.
            F|Can you call me ___ later?|back|call back.
            F|Just a ___, please. I'll get her.|moment;minute|Wait a moment.
            F|Sorry, she's in a ___. Can I take a message?|meeting|She's busy at work.
            A|Can I speak to the manager, please?
            A|Please call me back after five.
            X|Hello, I am Ravi speaking here.|Hello, this is Ravi.;Hello, this is Ravi speaking.|On the phone: This is...
            X|Can I speak Mrs Das, please?|Can I speak to Mrs Das, please?|speak to + person.
            O|Put the phone call in order.|Hello, Sunrise Hotel.;Hello, this is Kavya. Can I speak to the manager?;Sorry, he's not here. Can I take a message?;Yes, please ask him to call me.|Answer, caller, problem, message.
            Q|Hi, this is Deepak from the bank. Please call me back on 040 2345 6789.|Why is Deepak calling?|He wants a call back.|He wants to visit.|He wants money.|'Please call me back.'
            Q|Hello? Sorry, the line is very bad. I'll call you again in five minutes.|What will the caller do?|Call again in five minutes|Send a message|Come in five minutes|'I'll call you again in five minutes.'
            D|Can I leave a message?
            D|Sorry, can you say that again?
            W|Write a phone message for your friend: you will be late and will arrive at eight.|Hi Ramesh, this is Kiran. Sorry, I'm going to be late. I'll arrive at eight.|12
            """
        },
        situation("rl-a1-help", 9, "When you don't understand", "Ask people to repeat, slow down, spell and explain",
            listOf("Sorry, I don't understand. | Not understanding", "Can you speak more slowly, please? | Too fast", "Can you repeat that, please? | Again",
                "How do you spell that? | Spelling", "What does 'receipt' mean? | Meaning", "How do you say 'pani' in English? | Translation"),
            """
                Teacher: Please complete the form and sign it at the bottom.
                Student: Sorry, I don't understand. What does 'sign' mean?
                Teacher: Write your name like this — your signature.
                Student: Oh, I see. Can you speak more slowly, please?
                Teacher: Of course.
            """,
            "Asking is a strength, not a weakness. Every English speaker says 'Sorry, can you repeat that?' many times a day.") {
            """
            M|Someone speaks very fast. You say:|Can you speak more slowly, please?|You speak slow!|Stop talking fast.|Polite request.
            M|You want the meaning of 'cheap'. You ask:|What does 'cheap' mean?|What is mean cheap?|Cheap is meaning what?|What does X mean?
            M|You don't know the English word for 'kitaab'. You ask:|How do you say 'kitaab' in English?|What English 'kitaab'?|English of 'kitaab' say?|How do you say ... in English?
            M|You understand now. You say:|Oh, I see. Thank you.|I'm understanding now.|Yes, understand.|I see = I understand.
            F|Sorry, I don't ___.|understand|I don't understand.
            F|How do you ___ your name? — R-A-J-U.|spell|spell = say the letters.
            F|Can you ___ that, please?|repeat|Say it again → repeat.
            F|What ___ 'urgent' mean?|does|What does X mean?
            A|Can you speak more slowly, please?
            A|How do you spell your surname?
            X|What means 'urgent'?|What does 'urgent' mean?|What does + word + mean.
            X|Sorry, I not understand.|Sorry, I don't understand.;Sorry, I do not understand.|Add don't.
            Q|Can you spell your name, please? — Yes. It's S-U-N-I-L.|What is the name?|Sunil|Sushil|Sunita|S-U-N-I-L.
            Q|Sorry, what does 'delayed' mean? — It means late. The train is late.|What does 'delayed' mean?|Late|Cancelled|Early|'It means late.'
            D|Sorry, I don't understand.;Sorry, I do not understand.
            D|Can you speak more slowly, please?
            W|Write two questions you can use when you don't understand someone.|Can you repeat that, please? What does that word mean?|8
            """
        },
        situation("rl-a1-work", 10, "First day at work", "Introduce yourself to colleagues and ask simple work questions",
            listOf("Hi, I'm the new accountant. | Introducing yourself", "Where is the meeting room? | Asking", "What time is lunch? | Asking",
                "Who do I ask about...? | Getting help", "Could you show me how to use this? | Asking for help", "See you tomorrow. | Leaving"),
            """
                Sana: Hi, I'm Sana. I'm the new designer.
                Mohan: Welcome, Sana! I'm Mohan. I work in sales.
                Sana: Nice to meet you. Where is the meeting room?
                Mohan: It's on the second floor, next to the kitchen.
                Sana: Thanks. And what time is lunch?
                Mohan: Usually at one. You can come with us!
            """,
            "Use 'Could you...?' for requests at work. It's more polite than 'Can you...?': 'Could you show me the printer?'") {
            """
            M|You meet a colleague on your first day. You say:|Hi, I'm Ravi. I'm the new driver.|I am new. Who are you?|Hello, give me work.|Name + role.
            M|You need help with the printer. You say:|Could you show me how to use the printer?|Printer, how?|You do printer.|Could you show me...?
            M|Which request is the most polite?|Could you help me, please?|Help me.|You help.|Could you... please?
            F|Where ___ the toilets?|are|Plural → are.
            F|What time ___ lunch?|is|What time is...?
            F|___ you show me the office, please?|Could;Can|Polite request.
            F|I'm the ___ receptionist. Today is my first day.|new|First day → new.
            A|Could you help me with this?
            A|Where is the meeting room?
            X|I am new joined.|I'm new here.;I am new here.;I joined today.|Keep it simple: I'm new here.
            X|Could you showing me the canteen?|Could you show me the canteen?|could + base verb.
            O|Put the conversation in order.|Hi, I'm Asha. I'm new here.;Welcome! I'm Vikram.;Nice to meet you. Where do I sit?;Your desk is next to mine.|Introduction, welcome, question, answer.
            Q|Welcome to the team! Your desk is by the window, and the meeting is at eleven in room two.|Where is the new person's desk?|By the window|In room two|Next to the door|'Your desk is by the window.'
            Q|Lunch is at half past one. The canteen is on the ground floor.|Where is the canteen?|On the ground floor|On the first floor|In room one|'on the ground floor'.
            D|Could you help me, please?
            D|Where is the meeting room?
            W|Write how you introduce yourself on your first day at a new job: name, job and one question.|Hi, I'm Lakshmi. I'm the new nurse. What time does my shift start?|12
            """
        },
        situation("rl-a1-plans", 11, "Making plans and invitations", "Invite, accept, say no politely, agree a time",
            listOf("Would you like to come to my party? | Inviting", "Do you want to watch a film on Saturday? | Inviting (friends)", "Yes, I'd love to. | Accepting",
                "Sorry, I can't. I'm busy. | Saying no", "What time? | Agreeing a time", "Let's meet at the café at six. | Arranging"),
            """
                Divya: Would you like to come to my birthday party on Saturday?
                Ali: Yes, I'd love to! What time?
                Divya: At seven, at my house.
                Ali: Great. Can I bring anything?
                Divya: No, just come!
            """,
            "To say no politely, say sorry + a reason + a new idea: 'Sorry, I can't on Friday. I'm working. What about Sunday?'") {
            """
            M|A friend invites you and you want to go. You say:|Yes, I'd love to!|Yes, I love.|OK, I go.|Yes, I'd love to.
            M|You can't go. The politest answer is:|Sorry, I can't. I'm working. What about Sunday?|No.|I don't want.|Sorry + reason + new idea.
            M|You want to invite a colleague politely. You say:|Would you like to have lunch with us?|You come lunch.|Want lunch?|Would you like to...?
            F|Would you like ___ come to dinner?|to|would like + to.
            F|Let's ___ at the station at five.|meet|Let's + base verb.
            F|Sorry, I ___ come. I'm busy.|can't;cannot|I can't.
            F|What ___ Sunday? Are you free?|about|What about...?
            A|Would you like to come with us?
            A|Let's meet in front of the cinema.
            X|Would you like come to my house?|Would you like to come to my house?|would like + to.
            X|Let's to go to the beach.|Let's go to the beach.|Let's + base verb.
            O|Put the conversation in order.|Do you want to play cricket on Sunday?;Sorry, I can't. I'm visiting my aunt.;What about Saturday?;Yes, Saturday is fine.|Invite, refuse, new day, accept.
            Q|Do you want to see a film tonight? — Sorry, I can't. I have an exam tomorrow. — OK, what about Friday? — Friday's great.|When will they see the film?|On Friday|Tonight|Tomorrow|'Friday's great.'
            Q|Let's meet at the coffee shop next to the bank at half past five.|Where will they meet?|At the coffee shop next to the bank|At the bank|At the station|'at the coffee shop next to the bank'.
            D|Yes, I'd love to.;Yes, I would love to.
            D|Let's meet at six.;Let's meet at 6.
            W|Write a message inviting a friend to dinner at your house on Sunday.|Hi Meena, would you like to come to dinner at my house on Sunday at eight?|10
            """
        },
        situation("rl-a1-forms", 12, "Bank, post office and forms", "Give personal details and fill in simple forms",
            listOf("What's your full name? | Form question", "What's your address? | Form question", "What's your date of birth? | Form question",
                "I'd like to open an account. | At the bank", "I'd like to send this parcel to Delhi. | At the post office", "Where do I sign? | Signing"),
            """
                Clerk: Good morning. How can I help you?
                Customer: I'd like to open a savings account.
                Clerk: Please fill in this form. Write your full name, address and date of birth.
                Customer: Where do I sign?
                Clerk: Here, at the bottom.
            """,
            "On forms, 'surname' (or 'last name') is your family name and 'first name' is your own name. Dates in India and the UK are written day/month/year: 05/12/1998.") {
            """
            M|A form asks for your 'surname'. You write:|your family name|your city|your age|surname = family name.
            M|A form asks for your 'date of birth'. You write:|the day you were born|today's date|your age|date of birth = birthday with the year.
            M|At the post office, you say:|I'd like to send this letter to Chennai.|I want post Chennai.|Letter Chennai give.|I'd like to send... to...
            F|I'd like to ___ an account.|open|open an account.
            F|What's your ___? — 12 Park Road, Guntur.|address|Where you live → address.
            F|Please ___ the form at the bottom.|sign|Write your signature → sign.
            F|What's your phone ___?|number|phone number.
            A|What is your date of birth?
            A|I'd like to send this parcel to Mumbai.
            X|My birth date is 1995 March 4.|My date of birth is 4 March 1995.|Day, month, year.
            X|I want open account.|I'd like to open an account.;I want to open an account.|want/would like + to.
            O|Put the conversation in order.|Next, please.;I'd like to send this parcel to Pune.;Put it on the scale, please.;That's ninety rupees.|Call, request, instruction, price.
            Q|Please write your name in capital letters, and your phone number here.|How should you write your name?|In capital letters|In small letters|In red ink|'in capital letters'.
            Q|Your card will arrive by post in seven days.|When will the card arrive?|In seven days|Tomorrow|In seventeen days|'in seven days'.
            D|What's your date of birth?;What is your date of birth?
            D|I'd like to open an account.;I would like to open an account.
            W|Write these details as you would on a form: your full name, your city and your date of birth.|Full name: Ravi Kumar. City: Guntur. Date of birth: 14 August 1999.|8
            """
        },
    )
}
