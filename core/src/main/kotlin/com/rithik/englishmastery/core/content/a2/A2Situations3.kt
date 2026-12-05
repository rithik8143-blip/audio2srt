package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 21–30: travel. */
internal object A2Situations3 {
    val all = listOf(
        A2Situation("train-counter", "Buying a train ticket at the counter", "Ask about trains, classes and seats",
            listOf("I'd like a ticket to Chennai for tomorrow. | Saying what you want", "Which trains are there in the morning? | Asking about times",
                "Is there anything in AC three-tier? | Asking about class", "Are there any seats left? | Checking availability",
                "Could I have a lower berth? | Asking for a seat", "What time does it arrive? | Asking about arrival"),
            """
                Passenger: Good morning. I'd like a ticket to Chennai for tomorrow.
                Clerk: Morning or evening?
                Passenger: Morning, please. Which trains are there?
                Clerk: There's one at six forty and one at nine fifteen.
                Passenger: Are there any seats left on the nine fifteen in AC three-tier?
                Clerk: Yes, a few. That's eight hundred and sixty rupees.
                Passenger: Could I have a lower berth? And what time does it arrive?
                Clerk: I'll try. It arrives at four in the afternoon.
            """,
            "Give the important information in one sentence: where, when and which class. Then ask about details like seats and arrival time.", """
            M|You start at the counter. You say:|I'd like a ticket to Pune for Friday, please.|Pune ticket.|Give ticket Friday.|Say where and when in one sentence.
            M|You want to know if there are places. You ask:|Are there any seats left?|Seats is there?|You have seat?|Are there any...left?
            M|You want to know when the train gets there. You ask:|What time does it arrive?|Arrive what time it?|When reaching?|What time does it arrive?
            F|I'd like a return ticket ___ Mysore.|to|a ticket to a place.
            F|Are there ___ seats left?|any|any in questions.
            F|Could I ___ a lower berth?|have;get|Could I have...?
            X|What time the train leaves?|What time does the train leave?|Use 'does' in present simple questions.
            A|What time does the train arrive in Chennai?
            T|Make it a polite request with 'I'd like'.|Give me two tickets to Vizag.|I'd like two tickets to Vizag.;I'd like two tickets to Vizag, please.|I'd like... is polite.
            O|Put the conversation in order.|I'd like a ticket to Delhi for Monday.;Which class?;Sleeper, please.;That's six hundred rupees.|Request, question, answer, price.
            Q|The six forty train is full, but there are seats on the nine fifteen. It's a bit slower: it arrives at five.|When does the nine fifteen arrive?|Five|Four|Six forty|'it arrives at five'.
            Q|Sorry, there are no lower berths left. I can give you a middle berth or a side upper berth.|What can't the clerk give?|A lower berth|A middle berth|A side upper berth|'there are no lower berths left'.
            D|Are there any seats left in AC three-tier?
            W|Write what you'd say at a train counter to buy a ticket. Include the place, day and class.|Good morning. I'd like a ticket to Hyderabad for Saturday morning, in sleeper class, please.|15
            """),
        A2Situation("missed-train", "Missing a train or bus", "Explain what happened and ask about the next option",
            listOf("I've just missed my train. | Explaining", "When's the next train to Pune? | Asking about the next one", "Can I use the same ticket? | Asking about your ticket",
                "Do I need to pay again? | Asking about cost", "Is there a bus instead? | Asking about alternatives", "How long is the wait? | Asking about time"),
            """
                Passenger: Excuse me. I've just missed the train to Pune. The traffic was terrible.
                Officer: I'm sorry. The next one is at eleven thirty.
                Passenger: Can I use the same ticket?
                Officer: No, I'm afraid you'll need a new ticket. But you can get part of the money back for this one.
                Passenger: OK. Is there a bus instead? It might be faster.
                Officer: Yes, buses leave every hour from outside the station.
            """,
            "Stay calm and ask three things: when the next one is, if your ticket is still valid and if there's another way to travel.", """
            M|You missed your train. You say:|Excuse me, I've just missed my train to Pune. When's the next one?|Train gone!|Where's train?|Explain and ask about the next one.
            M|You want to know about your ticket. You ask:|Can I use the same ticket?|Ticket OK?|Old ticket good?|Ask clearly about the ticket.
            M|You want another way to travel. You ask:|Is there a bus instead?|Bus go?|Other, other?|'instead' = as another choice.
            F|I've ___ missed my train.|just|have just + past participle = very recently.
            F|When's the ___ train to Nagpur?|next|the next train.
            F|Is there a bus ___?|instead|instead = in place of the train.
            X|I missed the train because traffic was too much.|I missed the train because the traffic was terrible.;I missed the train because there was too much traffic.;I missed the train because the traffic was very heavy.|'too much traffic' or 'the traffic was terrible'.
            A|When is the next train to Pune?
            T|Change to the present perfect with 'just'.|I missed the bus a moment ago.|I've just missed the bus.;I have just missed the bus.|have just + past participle.
            O|Put the conversation in order.|I've just missed the bus to Mysore.;The next one is in forty minutes.;Can I use the same ticket?;Yes, it's valid all day.|Problem, information, question, answer.
            Q|You can't use this ticket on the next train, but you can cancel it online and get sixty per cent of the money back.|How much money can the passenger get back?|Sixty per cent|All of it|Nothing|'get sixty per cent of the money back'.
            Q|The last bus to the airport left ten minutes ago. You'll need to take a taxi. There's a taxi stand on the left.|What should the passenger do?|Take a taxi|Wait for the next bus|Walk|'You'll need to take a taxi.'
            D|I've just missed my train. When's the next one?
            W|Write a message to a friend: you missed your train, say why and when you'll arrive now.|Hi, I've just missed my train because of the traffic. I'll take the next one at 11.30, so I'll arrive at about 3 pm. Sorry!|20
            """),
        A2Situation("hotel-problem", "A problem at the hotel", "Complain politely about your room and ask for a solution",
            listOf("I'm in room 305, and the air conditioner isn't working. | Explaining the problem", "There's no hot water in the bathroom. | Another problem",
                "Could you send someone to look at it? | Asking for help", "Could I change rooms, please? | Asking for another room",
                "The room is very noisy. | Complaining about noise", "Thank you for sorting it out. | Thanking"),
            """
                Guest: Hello, I'm in room 305. I'm afraid the air conditioner isn't working.
                Receptionist: I'm very sorry. I'll send someone to look at it right away.
                Guest: Thank you. Also, the room is quite noisy. It's next to the lift.
                Receptionist: I understand. Would you like to change rooms? We have a quieter room on the sixth floor.
                Guest: Yes, please. That would be great.
                Receptionist: I'll prepare it now. Thank you for your patience.
            """,
            "Start with your room number and 'I'm afraid...'. Describe the problem and say what you'd like: someone to fix it, or a different room.", """
            M|You start your complaint. You say:|Hello, I'm in room 412. I'm afraid the shower isn't working.|Shower broken! Bad hotel!|412, water.|Room number + I'm afraid + problem.
            M|You want a different room. You ask:|Could I change rooms, please?|Room change me.|I go other room now.|Ask politely.
            M|The problem has been fixed. You say:|Thank you for sorting it out.|Finally.|OK.|'sort out' = solve.
            F|I'm ___ the TV isn't working.|afraid|I'm afraid = I'm sorry to say.
            F|Could you send someone to ___ at it?|look|look at = check.
            F|There's ___ hot water in the bathroom.|no|There's no + noun.
            X|The air conditioner is not work.|The air conditioner isn't working.;The air conditioner is not working.;The air conditioner doesn't work.|Use 'isn't working' or 'doesn't work'.
            A|Could you send someone to look at it?
            T|Make the complaint softer with 'I'm afraid'.|The room is dirty.|I'm afraid the room is dirty.;I'm afraid the room isn't very clean.|I'm afraid... softens a complaint.
            O|Put the conversation in order.|Hello, I'm in room 210. The TV isn't working.;I'm sorry. I'll send someone now.;Thank you. Also, there are no towels.;I'll bring some right away.|Problem, solution, second problem, solution.
            Q|We're very sorry about the noise. As an apology, breakfast tomorrow is free for you.|What does the hotel offer?|Free breakfast|A free night|A discount|'breakfast tomorrow is free for you'.
            Q|The repair man can't come until tomorrow morning. Would you like to move to room 518 tonight?|What does the receptionist suggest?|Moving to room 518|Waiting until tomorrow|Going to another hotel|'Would you like to move to room 518 tonight?'
            D|I'm afraid the air conditioner isn't working.
            W|Write what you'd say to reception about two problems in your hotel room and ask for a solution.|Hello, I'm in room 305. I'm afraid the air conditioner isn't working, and there's no hot water. Could you send someone to look at it, please?|22
            """),
        A2Situation("local-tips", "Asking locals for recommendations", "Get tips about food, places and getting around",
            listOf("Can you recommend a good place to eat? | Asking for a restaurant", "What's worth seeing around here? | Asking about sights",
                "Is it within walking distance? | Asking about distance", "What's the best way to get there? | Asking about transport",
                "Is it expensive? | Asking about price", "Thanks for the tip! | Thanking"),
            """
                Tourist: Excuse me. Can you recommend a good place to eat around here?
                Local: Sure. Try Madras Café, two streets away. Their dosas are famous.
                Tourist: Is it within walking distance?
                Local: Yes, about five minutes. Go straight and turn left at the temple.
                Tourist: And what's worth seeing in the city?
                Local: Definitely the palace. Go in the evening when it's lit up.
                Tourist: Thanks for the tip!
            """,
            "Local people know the best places. Ask open questions like 'What's worth seeing?' and follow up with practical questions: how far, how much, how to get there.", """
            M|You want a restaurant suggestion. You ask:|Can you recommend a good place to eat?|Where food?|Restaurant tell.|Can you recommend...?
            M|You want to know if you can walk. You ask:|Is it within walking distance?|Walking is possible far?|Feet go?|within walking distance = near enough to walk.
            M|Someone gives you useful advice. You say:|Thanks for the tip!|OK, bye.|I know.|tip = useful advice.
            F|What's ___ seeing around here?|worth|worth + -ing = good enough to do.
            F|What's the best ___ to get there?|way|the best way to...
            F|Can you ___ a good café?|recommend|recommend = suggest something good.
            X|Can you suggest me a good hotel?|Can you suggest a good hotel?;Can you recommend a good hotel?;Can you suggest a good hotel to me?|suggest something (to someone), not 'suggest me'.
            A|What's the best way to get to the beach?
            T|Ask for a recommendation.|I want a good restaurant.|Can you recommend a good restaurant?;Could you recommend a good restaurant?|Can/Could you recommend...?
            O|Put the conversation in order.|Excuse me, what's worth seeing here?;The old fort is beautiful.;Is it far?;No, it's about ten minutes by auto.|Question, recommendation, follow-up, answer.
            Q|If you like seafood, go to the beach shacks in the evening. They're much cheaper than the hotels, and the fish is fresher.|Why does the local recommend the beach shacks?|They're cheaper and the fish is fresher.|They're quieter.|They're open all night.|'much cheaper than the hotels, and the fish is fresher'.
            Q|Don't take a taxi to the old city. The streets are narrow and the traffic is terrible. Take an auto or walk.|Why shouldn't the tourist take a taxi?|The streets are narrow and traffic is bad.|Taxis are expensive.|There are no taxis.|'The streets are narrow and the traffic is terrible.'
            D|Can you recommend a good place to eat?
            W|Write three questions you'd ask a local person when you visit a new town.|Can you recommend a good place to eat? What's worth seeing around here? What's the best way to get there?|14
            """),
        A2Situation("taxi-negotiation", "Taking a taxi or auto", "Agree a price, give directions and pay",
            listOf("How much to the railway station? | Asking the price", "Can you go by meter? | Asking for the meter", "Please take the main road. | Giving directions",
                "Can you stop here, please? | Stopping", "Keep the change. | Paying", "Could you wait five minutes? | Asking the driver to wait"),
            """
                Passenger: Hello. How much to the railway station?
                Driver: Two hundred.
                Passenger: Can you go by meter?
                Driver: Meter's not working. One eighty.
                Passenger: OK, one fifty?
                Driver: One sixty, final.
                Passenger: Fine. Please take the main road; the side road is always blocked.
                ...
                Passenger: You can stop here, please. Here's two hundred. Keep the change.
            """,
            "Agree the price before you start, or ask for the meter. Use short, clear directions: 'Straight on', 'Turn left here', 'Stop here, please.'", """
            M|You want to know the price first. You ask:|How much to the bus station?|Bus station money?|You take me, how?|How much to + place?
            M|You want to stop. You say:|Can you stop here, please?|Stop!|Here, here stop now.|Polite and clear.
            M|You want the driver to use the meter. You ask:|Can you go by meter?|Meter on now!|Meter you have?|go by meter = pay what the meter shows.
            F|Can you ___ five minutes, please?|wait|wait + time.
            F|Turn ___ at the next signal.|left;right|Turn left/right.
            F|Keep the ___.|change|change = extra money back.
            X|How much for go to the airport?|How much to the airport?;How much is it to the airport?|Use 'How much to + place?'
            A|Could you wait here for five minutes?
            T|Make it polite.|Stop here.|Could you stop here, please?;Can you stop here, please?|Can/Could you... please?
            O|Put the conversation in order.|How much to the airport?;Six hundred.;Can you go by meter?;OK, meter.|Question, price, request, agreement.
            Q|Night charges are fifty per cent extra after eleven. So it'll be three hundred, not two hundred.|Why is the fare higher?|Night charges after eleven|Heavy traffic|More passengers|'Night charges are fifty per cent extra after eleven.'
            Q|I can't go into the old city. The road is closed. I'll drop you at the gate, and you can walk two minutes.|Where will the driver stop?|At the gate|Inside the old city|At the station|'I'll drop you at the gate'.
            D|Can you go by meter, please?
            W|Write a short conversation (3–4 lines) with an auto driver: ask the price and agree.|How much to MG Road? — One hundred and fifty. — Can you do it for a hundred and twenty? — OK, let's go.|16
            """),
        A2Situation("immigration", "At immigration", "Answer questions about your trip",
            listOf("I'm here on holiday. | Purpose of the visit", "I'm staying for ten days. | Length of stay", "I'm staying at the Green Park Hotel. | Where you are staying",
                "I'm visiting my brother. | Visiting family", "Here's my return ticket. | Showing documents", "This is my first visit. | Talking about visits"),
            """
                Officer: Good afternoon. Passport, please. What's the purpose of your visit?
                Traveller: I'm here on holiday.
                Officer: How long are you staying?
                Traveller: Two weeks. I'm flying back on the twentieth.
                Officer: Where are you staying?
                Traveller: At the Green Park Hotel in the city centre. Here's the booking.
                Officer: Is this your first visit?
                Traveller: Yes, it is.
                Officer: Enjoy your stay.
            """,
            "Immigration questions are short, so give short, clear answers. Have your passport, booking and return ticket ready to show.", """
            M|The officer asks 'What's the purpose of your visit?' You answer:|I'm here on holiday.|My purpose is visiting purpose.|Yes.|Give the reason simply.
            M|The officer asks 'How long are you staying?' You answer:|For ten days.|Since ten days.|Ten days ago.|'For + period' for duration.
            M|The officer asks 'Where are you staying?' You answer:|At the Sunshine Hotel, near the airport.|I am staying.|In my bag.|Give the hotel or address.
            F|I'm here ___ business.|on|on business / on holiday.
            F|I'm staying ___ two weeks.|for|for + period.
            F|I'm flying ___ on the twentieth.|back;home|fly back = return.
            X|I am here for holiday.|I'm here on holiday.;I am here on holiday.|on holiday / on business.
            A|I'm staying with my sister in Toronto.
            T|Answer with a full sentence using 'I'm staying'.|Ten days.|I'm staying for ten days.;I am staying for ten days.|I'm staying for + period.
            O|Put the conversation in order.|What's the purpose of your visit?;I'm visiting my daughter.;How long will you stay?;For one month.|Question, answer, question, answer.
            Q|Purpose of visit? — Business. I'm attending a conference. — How long? — Five days. — OK, welcome.|Why is the traveller visiting?|For a conference|For a holiday|To visit family|'I'm attending a conference.'
            Q|Do you have a return ticket? — Yes, here it is. I'm flying back on the second of May.|When is the traveller flying back?|2nd May|20th May|2nd March|'I'm flying back on the second of May.'
            D|I'm here on holiday for two weeks.
            W|Write your answers to three immigration questions: purpose, length of stay, where you're staying.|I'm here on holiday. I'm staying for ten days. I'm staying at the Lake View Hotel.|14
            """),
        A2Situation("lost-luggage", "Lost luggage", "Report a missing bag and describe it",
            listOf("My suitcase didn't arrive. | Reporting the problem", "It's a large black suitcase with a red ribbon. | Describing it",
                "My name and phone number are on the tag. | Giving details", "Here's my baggage receipt. | Showing proof",
                "When will I get it back? | Asking about time", "Could you deliver it to my hotel? | Asking for delivery"),
            """
                Passenger: Excuse me. My suitcase didn't arrive on the flight from Delhi.
                Officer: I'm sorry. Do you have your baggage receipt?
                Passenger: Yes, here it is.
                Officer: What does the suitcase look like?
                Passenger: It's a large black suitcase with a red ribbon on the handle.
                Officer: It's probably on the next flight. We'll deliver it to your hotel tonight.
                Passenger: Thank you. Here's the hotel address.
            """,
            "Describe your bag clearly: size, colour, material and anything special (a ribbon, a sticker). Keep the baggage receipt from check-in.", """
            M|You report the problem. You say:|Excuse me, my suitcase didn't arrive on the flight from Mumbai.|Bag no.|Where is it, my bag?|Explain clearly with the flight.
            M|The officer asks 'What does it look like?' You answer:|It's a medium blue suitcase with wheels.|It looks like a bag.|It's mine.|Describe size, colour and details.
            M|You want them to bring the bag to you. You ask:|Could you deliver it to my hotel?|Bring hotel.|Come my hotel with it.|Could you deliver it to...?
            F|My suitcase didn't ___.|arrive|didn't + base verb.
            F|It's a large black suitcase ___ a red ribbon.|with|with = having.
            F|Here's my baggage ___.|receipt;tag|baggage receipt.
            X|My bag is not came.|My bag didn't come.;My bag didn't arrive.;My bag hasn't arrived.|didn't + base verb, or hasn't + past participle.
            A|Could you deliver it to my hotel?
            T|Add a description with 'with'.|It's a small brown bag. It has a yellow sticker.|It's a small brown bag with a yellow sticker.|with + noun adds a detail.
            O|Put the conversation in order.|My bag didn't arrive.;Do you have the baggage receipt?;Yes, here it is.;Thank you. Please describe the bag.|Problem, question, receipt, request.
            Q|Your bag went to Kolkata by mistake. It will arrive on tomorrow's first flight, and we'll bring it to your address by noon.|When will the bag be delivered?|By noon tomorrow|Tonight|In a week|'we'll bring it to your address by noon'.
            Q|Please fill in this form. If your bag doesn't arrive in three days, you can claim money to buy clothes and essentials.|What can the passenger do after three days?|Claim money|Take another flight|Go to the police|'you can claim money'.
            D|My suitcase didn't arrive on this flight.
            W|Write a description of your lost bag for the airport form (2 sentences).|It's a large grey suitcase with four wheels and a green ribbon on the handle. My name and phone number are on the tag.|20
            """),
        A2Situation("tourist-office", "At the tourist information office", "Ask for maps, opening times and tours",
            listOf("Could I have a map of the city, please? | Asking for a map", "What time does the museum open? | Asking about opening times",
                "Are there any tours in English? | Asking about tours", "How much does it cost? | Asking about price",
                "Do I need to book in advance? | Asking about booking", "What can we do with children? | Asking for family ideas"),
            """
                Tourist: Hello. Could I have a map of the city, please?
                Assistant: Of course. Here you are.
                Tourist: Thanks. What time does the palace open?
                Assistant: From nine to five, every day except Monday.
                Tourist: Are there any guided tours in English?
                Assistant: Yes, at ten and two. They cost two hundred rupees.
                Tourist: Do I need to book in advance?
                Assistant: It's a good idea at weekends.
            """,
            "Tourist offices are full of useful free information. Ask about times, prices and booking, and ask for a map with places marked.", """
            M|You want a map. You say:|Could I have a map of the city, please?|Map.|I want city.|Could I have...?
            M|You want to know if you need to book. You ask:|Do I need to book in advance?|Book before?|Booking is?|in advance = before.
            M|You're travelling with kids. You ask:|What can we do with children here?|Children place?|Small people what?|Ask for family activities.
            F|What time ___ the museum open?|does|What time does...?
            F|Are there any tours ___ English?|in|in + language.
            F|It's open every day ___ Monday.|except|except = not including.
            X|What time opens the palace?|What time does the palace open?|Use 'does' + subject + base verb.
            A|Are there any guided tours in English?
            T|Ask about the closing time.|I want to know when the zoo closes.|What time does the zoo close?|What time does + subject + verb?
            O|Put the conversation in order.|Hello. Could I have a map?;Here you are.;Thanks. What time does the fort close?;At six.|Request, giving, question, answer.
            Q|The boat trip leaves every hour from ten to four. It takes forty-five minutes and costs one fifty.|How long does the boat trip take?|Forty-five minutes|One hour|Four hours|'It takes forty-five minutes'.
            Q|The museum is free on Sundays, but it's very crowded. I'd recommend going on a weekday morning.|When does the assistant recommend visiting?|On a weekday morning|On Sunday|In the evening|'I'd recommend going on a weekday morning.'
            D|Do I need to book in advance?
            W|Write three questions you'd ask at a tourist information office.|Could I have a map, please? What time does the palace open? Are there any tours in English?|14
            """),
        A2Situation("booking-tour", "Booking a day trip", "Ask what's included, times and meeting points",
            listOf("I'd like to book the trip to the waterfalls. | Booking", "What's included in the price? | Asking what you get",
                "What time does it leave? | Asking about time", "Where do we meet? | Asking about the meeting point",
                "Is lunch included? | Asking about food", "What should I bring? | Asking for advice"),
            """
                Tourist: Hi. I'd like to book the day trip to the waterfalls for Saturday.
                Agent: Sure. For how many people?
                Tourist: Two adults. What's included in the price?
                Agent: Transport, an English-speaking guide and lunch.
                Tourist: What time does it leave, and where do we meet?
                Agent: Seven a.m., outside this office. You'll be back at about six.
                Tourist: What should we bring?
                Agent: Comfortable shoes, water and a towel if you want to swim.
            """,
            "Before you pay, check four things: what's included, the start time, the meeting point and what to bring.", """
            M|You want to know what you get for the price. You ask:|What's included in the price?|Price what?|Inside money?|What's included...?
            M|You want to know where to go in the morning. You ask:|Where do we meet?|Meeting is?|Where we go first us?|Ask about the meeting point.
            M|You want advice on things to take. You ask:|What should I bring?|What bring me?|Things?|What should I bring?
            F|I'd like to ___ the trip to the caves.|book|book a trip.
            F|Is lunch ___?|included|included = part of the price.
            F|We'll be ___ at about six.|back|be back = return.
            X|What time it leaves?|What time does it leave?|Use 'does' in the question.
            A|What's included in the price?
            T|Ask if breakfast is part of the price.|Breakfast?|Is breakfast included?|Is + noun + included?
            O|Put the conversation in order.|I'd like to book the city tour.;For how many people?;Three, please.;OK. It starts at nine.|Request, question, answer, information.
            Q|The trip includes the bus and the guide, but entrance tickets to the temples are extra: about a hundred rupees each.|What is NOT included?|Entrance tickets|The bus|The guide|'entrance tickets to the temples are extra'.
            Q|If it rains heavily, we'll cancel the trip and give you a full refund.|What happens if it rains heavily?|The trip is cancelled and money is returned.|The trip goes ahead.|The trip moves to Sunday.|'we'll cancel the trip and give you a full refund'.
            D|What time does it leave, and where do we meet?
            W|Write four questions to ask before booking a day trip.|What's included in the price? What time does it leave? Where do we meet? What should I bring?|16
            """),
        A2Situation("flight-delay", "A delayed or cancelled flight", "Ask about new times, rebooking and help",
            listOf("My flight has been cancelled. What can I do? | Explaining", "Can you put me on the next flight? | Asking to rebook",
                "Will I get a meal voucher? | Asking for help", "I have a connecting flight in Dubai. | Explaining a connection",
                "Is there a hotel for tonight? | Asking about a hotel", "Could you write that down, please? | Checking information"),
            """
                Passenger: Excuse me, my flight to Mumbai has been cancelled. What can I do?
                Agent: I'm very sorry. I can put you on the next flight at nine tonight.
                Passenger: I have a connecting flight in Mumbai at ten. I'll miss it.
                Agent: Let me check... I can book you on the morning connection instead, and we'll give you a hotel for tonight.
                Passenger: OK, thank you. Will I get a meal voucher?
                Agent: Yes, here you are. Could you wait ten minutes for the new boarding pass?
            """,
            "Stay polite: the agent wants to help. Explain your full plan (connections, meetings) and ask clearly for what you need: a new flight, a hotel, food.", """
            M|Your flight is cancelled. You ask:|My flight has been cancelled. What can I do?|Flight cancel, why?|You cancel, you pay!|Explain and ask for options.
            M|You want to travel as soon as possible. You ask:|Can you put me on the next flight?|Next flight me.|Plane next, give.|put someone on a flight = book them.
            M|You need to explain your connection. You say:|I have a connecting flight in Doha at midnight.|I go Doha too.|Another plane is.|connecting flight = your next flight.
            F|My flight ___ been delayed.|has|has been + past participle.
            F|Can you put me ___ the next flight?|on|on a flight.
            F|Will I get a meal ___?|voucher|voucher = a paper you use instead of money.
            X|My flight is delay for three hours.|My flight is delayed by three hours.;My flight has been delayed by three hours.;My flight is three hours late.|is delayed (passive) + by + time.
            A|Can you put me on the next flight?
            T|Change to the passive with 'has been'.|They cancelled my flight.|My flight has been cancelled.|has been + past participle.
            O|Put the conversation in order.|My flight has been cancelled.;I'm sorry. I can rebook you on the eight o'clock flight.;Will I get a meal voucher?;Yes, here you are.|Problem, solution, question, answer.
            Q|Flight two one six to Bengaluru is delayed by three hours because of a technical problem. Passengers can collect a meal voucher at gate five.|Where can passengers get a meal voucher?|Gate five|Gate two|The check-in desk|'collect a meal voucher at gate five'.
            Q|I'm sorry, all flights today are full. The earliest I can offer is tomorrow at six a.m., and we'll pay for your hotel.|When is the earliest flight?|Tomorrow at six a.m.|Tonight|Tomorrow afternoon|'tomorrow at six a.m.'
            D|My flight has been cancelled. What can I do?
            W|Write a message to your family: your flight is delayed, say why and the new time.|Hi Mum, my flight has been delayed by three hours because of bad weather. I'll land at about 11 pm now. Don't wait up!|20
            """),
    )
}
