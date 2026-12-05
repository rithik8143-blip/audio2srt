package com.rithik.englishmastery.core.content.a2

/** A2 listening lessons 1–10: people, the past and travel. */
internal object A2Listening1 {
    val all = listOf(
        A2Listen("work-intro", "Meeting new colleagues", "Introductions, jobs and experience at work",
            "When people introduce themselves at work, listen for: name, job or department, how long they have worked there and where they worked before.",
            listOf("I've been in the marketing team for two years.", "Before that, I worked in a bank."), """
            D|I've worked here for about three years.
            D|Before that, I was a teacher in Pune.
            D|Let me introduce you to the rest of the team.
            D|She's in charge of the sales department.
            D|Please let me know if you need any help.
            L|Hi, I'm Neha. I work in the finance department.|I work in the ___ department.|finance|Listen for the department.
            L|I've been with the company since twenty nineteen.|I've been with the company since ___.|2019;twenty nineteen|'since twenty nineteen'.
            L|This is Mr Khan. He's our new project manager.|He's our new project ___.|manager|'project manager'.
            L|I usually work from home on Fridays.|I usually work from home on ___.|Fridays|Listen for the day.
            Q|Hello, I'm Arjun. I joined the IT team last month. Before that I worked for a start-up in Bengaluru for four years.|How long did Arjun work at the start-up?|Four years|One month|Two years|'for four years'.
            Q|This is Kavya. She's our designer. She's only been here for two weeks, so please help her if she has questions.|Why should people help Kavya?|She is new.|She is the manager.|She is leaving.|'She's only been here for two weeks.'
            Q|I'm Ramesh, the office manager. If you have any problems with your computer or your desk, come and see me. My office is on the second floor, next to the kitchen.|Where is Ramesh's office?|On the second floor, next to the kitchen|On the first floor|Next to the meeting room|'on the second floor, next to the kitchen'.
            Q|Nice to meet you. I'm Sofia, from the London office. I'm here for a week to work on the new website with your team.|Why is Sofia visiting?|To work on the new website|To start a new job|To have a holiday|'to work on the new website with your team'.
            Q|Welcome to the team, Priya! Your first day will be mainly training. Tomorrow you'll meet our clients, and on Wednesday you can start on your own projects.|What will Priya do tomorrow?|Meet the clients|Start her own projects|Have training|'Tomorrow you'll meet our clients.'
            Q|I've worked as a nurse for ten years, but this is my first job in a private hospital. Before, I always worked in government hospitals.|What is new for the speaker?|Working in a private hospital|Working as a nurse|Working in a hospital|'this is my first job in a private hospital'.
            """),
        A2Listen("weekend", "What did you do at the weekend?", "Past simple stories in everyday conversation",
            "Listen for past forms (went, saw, didn't go) and time words like 'on Saturday', 'in the evening' and 'after that'.",
            listOf("On Saturday I went to my cousin's wedding.", "We didn't do much on Sunday."), """
            D|I stayed at home and watched a film.
            D|We went to the beach on Sunday morning.
            D|It rained all day, so we didn't go out.
            D|I visited my grandparents in the village.
            D|After lunch we played cricket in the park.
            L|On Saturday I went shopping with my sister.|On Saturday I went shopping with my ___.|sister|Listen for the person.
            L|We had dinner at a new Chinese restaurant.|We had dinner at a new ___ restaurant.|Chinese|Listen for the type of food.
            L|I was really tired, so I slept until eleven.|I slept until ___.|eleven;11|'until eleven'.
            L|The film was boring, so we left early.|The film was ___, so we left early.|boring|Listen for the adjective.
            Q|How was your weekend? — Busy! I painted my bedroom on Saturday, and on Sunday I helped my parents in the garden.|What did the speaker do on Sunday?|Helped his parents in the garden|Painted the bedroom|Went to the cinema|'on Sunday I helped my parents in the garden'.
            Q|Did you go to the match? — No, I wanted to, but the tickets were sold out, so I watched it on TV with my brother.|Why didn't the speaker go to the match?|There were no tickets left.|He was ill.|It was too expensive.|'the tickets were sold out'.
            Q|We drove to Mysore on Saturday. We visited the palace in the afternoon, and in the evening we saw it lit up with thousands of lights. It was amazing!|When did they see the palace with lights?|In the evening|In the morning|On Sunday|'in the evening we saw it lit up'.
            Q|My weekend was terrible. My phone broke on Friday night, and I spent all of Saturday at the repair shop.|What happened on Friday night?|The phone broke.|The shop closed.|She lost her phone.|'My phone broke on Friday night.'
            Q|What did you do on Sunday? — Nothing much. I read a book, cooked lunch and called my friend in Dubai. It was nice and relaxing.|How did the speaker feel about Sunday?|It was relaxing.|It was boring.|It was stressful.|'It was nice and relaxing.'
            Q|I didn't go out at all this weekend. I had an exam on Monday, so I studied the whole time.|Why did the speaker stay in?|To study for an exam|Because it was raining|Because he was ill|'I had an exam on Monday, so I studied.'
            """),
        A2Listen("holiday", "Holiday stories", "Where people went, how they travelled and what happened",
            "Holiday stories are full of details. Listen for places, transport, how long they stayed, the weather and what went well or badly.",
            listOf("We spent five days in Goa.", "The hotel was lovely, but the food was too expensive."), """
            D|We stayed in a small hotel near the beach.
            D|The weather was hot and sunny every day.
            D|We took the overnight train to Jaipur.
            D|It was the best holiday I've ever had.
            D|Unfortunately, it rained on the last day.
            L|We spent a week in Kerala.|We spent a ___ in Kerala.|week|Listen for how long.
            L|We flew to Delhi and then took a bus to Agra.|We took a ___ to Agra.|bus|Listen for the transport.
            L|The hotel was clean, but the room was very small.|The room was very ___.|small|Listen for the problem.
            L|We went on a boat trip on the backwaters.|We went on a ___ trip.|boat|Listen for the activity.
            Q|Last summer we went to Shimla for ten days. It was cool and green, but on the third day my son got a fever, so we stayed in the hotel for two days.|What went wrong on the holiday?|The son got a fever.|The hotel was full.|It was too hot.|'my son got a fever'.
            Q|We wanted to go to Ladakh, but the flights were too expensive, so we went to Rishikesh instead. We did river rafting and yoga.|Why didn't they go to Ladakh?|The flights were too expensive.|The weather was bad.|The roads were closed.|'the flights were too expensive'.
            Q|My favourite part of the trip was the desert camp in Jaisalmer. We rode camels at sunset and slept under the stars.|What was the speaker's favourite part?|The desert camp|The hotel in the city|The train journey|'My favourite part of the trip was the desert camp.'
            Q|How was Singapore? — Great, but very expensive. A coffee cost about four hundred rupees! We mostly ate at food courts, which were cheaper.|Where did they eat most of the time?|At food courts|In expensive restaurants|In the hotel|'We mostly ate at food courts.'
            Q|We went to Ooty by car. It took nine hours because of the traffic, but the views on the mountain roads were beautiful.|Why did the journey take nine hours?|Because of the traffic|Because they got lost|Because the car broke down|'It took nine hours because of the traffic.'
            Q|I've never been abroad, but next year I'm going to visit my brother in Canada. I'm a bit nervous about the long flight.|Why is the speaker nervous?|Because of the long flight|Because he doesn't like his brother|Because it is cold|'I'm a bit nervous about the long flight.'
            """),
        A2Listen("hotel", "Booking a hotel room", "Dates, rooms, prices and what's included",
            "On the phone, hotel staff ask: which dates, how many people, what kind of room. Listen carefully for numbers, prices and 'breakfast included'.",
            listOf("I'd like to book a double room for two nights.", "Is breakfast included?"), """
            D|I'd like to book a room for three nights.
            D|Do you have any rooms available this weekend?
            D|Is breakfast included in the price?
            D|What time is check-out?
            D|Could I have a room with a sea view?
            L|A double room is three thousand five hundred rupees a night.|A double room is ___ rupees a night.|3500;3,500;three thousand five hundred|Listen for the price.
            L|Check-in is from two o'clock in the afternoon.|Check-in is from ___ o'clock.|two;2|'from two o'clock'.
            L|Breakfast is served from seven to ten in the restaurant.|Breakfast is served in the ___.|restaurant|Listen for the place.
            L|Your room number is four one two, on the fourth floor.|Your room is on the ___ floor.|fourth;4th|'on the fourth floor'.
            Q|Good morning, Hotel Sagar. — Hello, I'd like to book a single room from the tenth to the twelfth of May. — Let me check... Yes, we have one available.|How many nights does the caller want?|Two|Ten|Twelve|From the 10th to the 12th = two nights.
            Q|The price is two thousand eight hundred rupees, including breakfast and free Wi-Fi. Parking is an extra two hundred rupees a day.|What costs extra?|Parking|Breakfast|Wi-Fi|'Parking is an extra two hundred rupees a day.'
            Q|I'm sorry, we're fully booked on Saturday. But we have a room on Sunday and Monday, if that's possible.|When is the hotel fully booked?|On Saturday|On Sunday|On Monday|'we're fully booked on Saturday'.
            Q|Check-out is at eleven. If you need to stay later, you can leave your bags at reception, or pay half the price to keep the room until six.|What can guests do if they need to stay later?|Leave their bags at reception|Stay until six for free|Check out at two|'you can leave your bags at reception'.
            Q|Could I have a quiet room, please? — Of course. I'll give you a room at the back of the hotel, away from the main road.|Why will the guest get a room at the back?|It's quieter.|It's bigger.|It's cheaper.|'away from the main road'.
            Q|We need a room for two adults and one child. — Our family rooms have one double bed and one single bed. They cost four thousand two hundred a night.|What is in a family room?|One double bed and one single bed|Two double beds|Three single beds|'one double bed and one single bed'.
            """),
        A2Listen("station", "At the railway station", "Tickets, platforms, delays and changes",
            "Station announcements give: train number or name, destination, platform, time and any delay. Listen for 'delayed', 'cancelled' and 'change at'.",
            listOf("The train to Chennai will leave from platform six.", "The train is delayed by forty minutes."), """
            D|Which platform does the train to Mumbai leave from?
            D|I'd like a return ticket to Vijayawada, please.
            D|Is this seat free?
            D|The train is running thirty minutes late.
            D|Do I need to change trains?
            L|The train to Bengaluru will leave from platform seven.|The train will leave from platform ___.|seven;7|Listen for the platform.
            L|The eight fifteen train to Pune is delayed by twenty minutes.|The train is delayed by ___ minutes.|twenty;20|Listen for the delay.
            L|A single ticket to Guntur is one hundred and forty rupees.|A single ticket is ___ rupees.|140;one hundred and forty|Listen for the price.
            L|Please change at Kazipet for trains to Warangal.|Please change at ___.|Kazipet|Listen for the station name.
            Q|Attention please. The Shatabdi Express to Chennai, which was due to leave at six thirty, will now leave at seven fifteen from platform two.|What time will the train leave now?|7:15|6:30|7:30|'will now leave at seven fifteen'.
            Q|We are sorry to announce that the eleven o'clock train to Tirupati has been cancelled because of a technical problem. Passengers can take the twelve thirty train.|Why was the train cancelled?|A technical problem|Bad weather|Not enough passengers|'because of a technical problem'.
            Q|A return ticket to Mysore, please. — Coming back today? — No, on Sunday. — That's three hundred and twenty rupees.|When is the passenger coming back?|On Sunday|Today|Tomorrow|'No, on Sunday.'
            Q|Excuse me, does this train stop at Nellore? — No, it's an express. You need the slow train on platform four.|What should the passenger do?|Take the slow train on platform four|Stay on this train|Take a bus|'You need the slow train on platform four.'
            Q|The train from Delhi arriving on platform one is twenty-five minutes late. We apologise for the delay.|Which train is late?|The train from Delhi|The train to Delhi|The train on platform two|'The train from Delhi arriving on platform one'.
            Q|The ladies' coach is at the front of the train, and the general coaches are at the back.|Where are the general coaches?|At the back|At the front|In the middle|'the general coaches are at the back'.
            """),
        A2Listen("airport", "At the airport", "Check-in, security, gates and boarding",
            "Airport announcements are fast. Listen for flight numbers, gate numbers, boarding times and the words 'final call'.",
            listOf("Flight AI 542 to Delhi is now boarding at gate twelve.", "This is the final call for passengers to Kolkata."), """
            D|Can I see your passport and ticket, please?
            D|How many bags are you checking in?
            D|Would you like a window seat or an aisle seat?
            D|Your flight is boarding at gate nine.
            D|Please take your laptop out of your bag.
            L|Flight six E two four one to Hyderabad is now boarding at gate fifteen.|Boarding is at gate ___.|fifteen;15|Listen for the gate.
            L|Boarding will start at ten forty.|Boarding will start at ten ___.|forty;40|'ten forty'.
            L|Your bag is two kilos over the limit.|Your bag is ___ kilos over the limit.|two;2|Listen for the number.
            L|Please put all liquids in a clear plastic bag.|Please put all liquids in a clear ___ bag.|plastic|Listen for the material.
            Q|This is the final call for passenger Rahul Sharma, travelling to Mumbai. Please go to gate twenty-two immediately.|What should Rahul Sharma do?|Go to gate twenty-two immediately|Go to the check-in desk|Wait for another announcement|'Please go to gate twenty-two immediately.'
            Q|Ladies and gentlemen, flight AI three zero five to Dubai is delayed because of bad weather. The new departure time is fourteen thirty.|Why is the flight delayed?|Bad weather|A technical problem|A late crew|'because of bad weather'.
            Q|Window or aisle? — Aisle, please. I like to walk around on long flights. — OK, seat twenty-four C.|Why does the passenger want an aisle seat?|To walk around|To see the view|To sleep|'I like to walk around on long flights.'
            Q|Your hand luggage can't be more than seven kilos. This one is nine, so you'll need to check it in or take some things out.|How heavy is the hand luggage?|Nine kilos|Seven kilos|Two kilos|'This one is nine.'
            Q|Passengers with small children and anyone who needs help may board first. All other passengers, please wait until your row number is called.|Who can board first?|Passengers with small children|Business people|Passengers in the back rows|'Passengers with small children... may board first.'
            Q|Welcome to Chennai. The local time is six forty-five in the evening, and the temperature is thirty-one degrees. Your bags will arrive at belt number three.|Where will the bags arrive?|Belt number three|Belt number six|Gate thirty-one|'Your bags will arrive at belt number three.'
            """),
        A2Listen("weather", "Weather forecasts", "Temperatures, rain, wind and days of the week",
            "Forecasts move day by day. Listen for each day, the temperature and words like 'heavy', 'light', 'sunny', 'cloudy' and 'storm'.",
            listOf("Tomorrow will be cloudy with light rain.", "Temperatures will reach thirty-eight degrees."), """
            D|It's going to be very hot tomorrow.
            D|Take an umbrella because it might rain.
            D|The rain will stop in the afternoon.
            D|There will be strong winds near the coast.
            D|It was much colder yesterday.
            L|Tomorrow the temperature will reach thirty-nine degrees.|The temperature will reach ___ degrees.|thirty-nine;39|Listen for the number.
            L|There will be heavy rain on Wednesday.|There will be heavy rain on ___.|Wednesday|Listen for the day.
            L|The morning will be foggy, so drive carefully.|The morning will be ___.|foggy|Listen for the weather word.
            L|At the weekend it will be sunny and dry.|At the weekend it will be sunny and ___.|dry|Listen for the second adjective.
            Q|Here's the weather for Hyderabad. Today will be hot and sunny, with a high of thirty-eight. Tomorrow, clouds will come in, and there may be a thunderstorm in the evening.|What may happen tomorrow evening?|A thunderstorm|Snow|Fog|'there may be a thunderstorm in the evening'.
            Q|In Delhi, the cold weather continues. The temperature will fall to five degrees tonight, and there will be thick fog in the morning. Some flights may be delayed.|Why may flights be delayed?|Because of thick fog|Because of rain|Because of strong wind|'there will be thick fog in the morning. Some flights may be delayed.'
            Q|The monsoon will reach Kerala on Thursday, about three days earlier than usual.|When will the monsoon reach Kerala?|On Thursday|On Sunday|Next week|'The monsoon will reach Kerala on Thursday.'
            Q|Is it going to rain today? — The forecast says only in the morning. The afternoon should be clear.|When will it rain?|In the morning|In the afternoon|All day|'only in the morning'.
            Q|Fishermen are advised not to go to sea for the next two days because of strong winds and high waves.|Why shouldn't fishermen go to sea?|Strong winds and high waves|Heavy fog|Very hot weather|'because of strong winds and high waves'.
            Q|It's been really hot this week, but the weekend will be a bit cooler, around thirty-two, with some clouds.|What will the weekend be like?|A bit cooler with some clouds|Hotter than this week|Rainy and cold|'the weekend will be a bit cooler... with some clouds'.
            """),
        A2Listen("restaurant", "Ordering at a restaurant", "Booking a table, ordering, problems and paying",
            "Listen for what each person orders, any special requests (no onions, less spicy) and problems with the food or bill.",
            listOf("Could we have a table for four, please?", "Could I have the chicken curry, but not too spicy?"), """
            D|Could we have a table for two, please?
            D|Are you ready to order?
            D|I'll have the vegetable biryani, please.
            D|Could we have the bill, please?
            D|Excuse me, this isn't what I ordered.
            L|I'd like a mango lassi without sugar.|I'd like a mango lassi without ___.|sugar|Listen for the special request.
            L|The fish is not available today.|The ___ is not available today.|fish|Listen for the dish.
            L|We'll share a large pizza and two salads.|We'll share a large ___.|pizza|Listen for the main dish.
            L|The total is one thousand two hundred rupees.|The total is ___ rupees.|1200;1,200;one thousand two hundred|Listen for the total.
            Q|Good evening. Do you have a reservation? — Yes, for four people at eight o'clock. The name is Reddy. — Ah yes, follow me please.|How many people is the reservation for?|Four|Eight|Two|'for four people at eight o'clock'.
            Q|I'll have the paneer tikka, please. And could you make it less spicy? My son doesn't like spicy food.|Why does the woman want it less spicy?|Her son doesn't like spicy food.|She doesn't like spicy food.|She is ill.|'My son doesn't like spicy food.'
            Q|Excuse me, we ordered forty minutes ago, and our food still hasn't come. — I'm very sorry, the kitchen is very busy tonight. It will be five more minutes.|What is the problem?|The food is late.|The food is cold.|The bill is wrong.|'our food still hasn't come'.
            Q|I think there's a mistake in the bill. We had two coffees, not three.|What is wrong with the bill?|It has one coffee too many.|It's missing a dessert.|The total is too low.|'We had two coffees, not three.'
            Q|Would you like dessert? — No thanks, we're full. Just two cups of tea, please.|What do they order at the end?|Two cups of tea|Dessert|Nothing|'Just two cups of tea, please.'
            Q|Can we pay by card? — I'm sorry, our card machine isn't working today. You can pay by UPI or in cash.|Why can't they pay by card?|The card machine isn't working.|The restaurant only takes cash.|Their card is old.|'our card machine isn't working today'.
            """),
        A2Listen("shopping-returns", "Shopping and returning things", "Sizes, colours, prices and refunds",
            "In shops, listen for size, colour, price, discounts and the reason a customer wants to return something.",
            listOf("Have you got this in a medium?", "I'd like to return this shirt. It's too small."), """
            D|Have you got this in a larger size?
            D|Can I try it on, please?
            D|I'd like to return these shoes.
            D|Do you have the receipt?
            D|Is there a discount on this jacket?
            L|These jeans are twenty per cent off this week.|These jeans are ___ per cent off.|twenty;20|Listen for the discount.
            L|The changing rooms are next to the stairs.|The changing rooms are next to the ___.|stairs|Listen for the place.
            L|I'm sorry, we only have it in black.|We only have it in ___.|black|Listen for the colour.
            L|You can exchange it within fourteen days.|You can exchange it within ___ days.|fourteen;14|Listen for the number.
            Q|I bought this kurta yesterday, but it's too short. Can I change it for a longer one? — Of course. Do you have the receipt?|Why does the customer want to change the kurta?|It's too short.|It's the wrong colour.|It's damaged.|'it's too short'.
            Q|This phone case was six hundred rupees, but today it's only four hundred and fifty.|How much is the phone case today?|450 rupees|600 rupees|150 rupees|'today it's only four hundred and fifty'.
            Q|I'm sorry, we can't give you a refund because you've used the headphones. But we can repair them for free.|What can the shop do?|Repair the headphones for free|Give a refund|Give new headphones|'we can repair them for free'.
            Q|Do you have these trainers in size nine? — Let me check... No, sorry. We have eight or ten.|Which size does the customer want?|Nine|Eight|Ten|'size nine'.
            Q|Buy two shirts and get the third one free. This offer ends on Sunday.|What is the offer?|Buy two shirts, get one free|Half price on all shirts|Free shirts on Sunday|'Buy two shirts and get the third one free.'
            Q|Can I pay for this with my card? — Yes, but the machine is at the other counter, near the door.|Where is the card machine?|At the other counter near the door|At this counter|Upstairs|'at the other counter, near the door'.
            """),
        A2Listen("doctor", "At the doctor's", "Symptoms, advice and instructions",
            "Doctors ask how long you've had a problem and give instructions. Listen for symptoms, 'since' or 'for', and how often to take medicine.",
            listOf("I've had a headache for three days.", "Take one tablet twice a day after meals."), """
            D|I've had a sore throat since Monday.
            D|Do you have a temperature?
            D|Take this medicine three times a day.
            D|You should drink a lot of water.
            D|Come back if you don't feel better in a week.
            L|I've had a cough for about two weeks.|I've had a ___ for about two weeks.|cough|Listen for the symptom.
            L|Take one tablet in the morning and one at night.|Take one tablet in the morning and one at ___.|night|Listen for the time.
            L|Don't eat anything spicy for a few days.|Don't eat anything ___ for a few days.|spicy|Listen for the advice.
            L|You need to rest for at least three days.|You need to rest for at least ___ days.|three;3|Listen for the number.
            Q|What seems to be the problem? — My back hurts. I carried some heavy boxes when I moved house last week.|Why does the man's back hurt?|He carried heavy boxes.|He fell down.|He played cricket.|'I carried some heavy boxes'.
            Q|It's not serious. It's just a cold. Rest, drink warm water and take this syrup before bed. You'll feel better in a few days.|When should the patient take the syrup?|Before bed|After breakfast|Every hour|'take this syrup before bed'.
            Q|I've given you some antibiotics. Take them for seven days, even if you feel better after three. It's very important to finish them.|How long should the patient take the antibiotics?|Seven days|Three days|Until they feel better|'Take them for seven days'.
            Q|Your blood pressure is a little high. Try to eat less salt, walk for thirty minutes a day and come back in a month.|What should the patient eat less of?|Salt|Sugar|Rice|'Try to eat less salt.'
            Q|I'd like to make an appointment with Dr Mehta. — She's free on Thursday at four or Friday at eleven. — Friday, please.|When is the appointment?|Friday at eleven|Thursday at four|Friday at four|'Friday, please.'
            Q|You've hurt your ankle, but it isn't broken. Put ice on it, keep your foot up and don't play football for two weeks.|What is the good news?|The ankle isn't broken.|He can play football tomorrow.|He doesn't need to rest.|'it isn't broken'.
            """),
    )
}
