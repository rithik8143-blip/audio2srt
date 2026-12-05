package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening lessons 11–20: travel and transport. */
internal object B1Listening2 {
    val all = listOf(
        A2Listen("airport-announcements", "Airport announcements", "Gate changes, delays and boarding calls",
            "Announcements give key information quickly: flight number, destination, gate, time and what passengers should do. Listen for numbers and changes.",
            listOf("Flight AI 504 to Kolkata is now boarding at gate 12.", "We apologise for the delay."), """
            D|This is the final call for passengers to Mumbai.
            D|Please have your boarding pass and passport ready.
            D|We apologise for any inconvenience this may cause.
            D|Passengers are reminded not to leave bags unattended.
            D|The flight has been delayed because of bad weather.
            L|Flight six E two three four to Chennai will now leave from gate eighteen.|It will now leave from gate ___.|eighteen;18|Listen for the new gate.
            L|The flight to Goa is delayed by approximately forty minutes.|The flight is delayed by about ___ minutes.|forty;40|Listen for how long.
            L|Passengers with small children may board first.|Passengers with small ___ may board first.|children|Listen for who boards first.
            L|The baggage from flight two one five will arrive on belt number four.|The baggage will arrive on belt number ___.|four;4|Listen for the belt.
            Q|Attention please. Flight AI five zero four to Kolkata, scheduled to depart at fourteen twenty, has been delayed due to a technical problem. The new departure time is sixteen hundred. Passengers can collect a meal voucher from the airline desk.|What can passengers collect from the airline desk?|A meal voucher|A new ticket|Their luggage|'Passengers can collect a meal voucher from the airline desk.'
            Q|This is the final boarding call for passenger Rohan Mehta, travelling to Dubai. Please go immediately to gate twenty-one, where the flight is closing. Thank you.|Why is Rohan Mehta's name announced?|His flight is closing and he hasn't boarded.|He has lost his bag.|His flight is cancelled.|'Please go immediately to gate twenty-one, where the flight is closing.'
            Q|Ladies and gentlemen, we regret to announce that flight nine W three one two to Jaipur has been cancelled due to fog. Passengers should go to the transfer desk, where staff will help you book another flight or arrange a hotel.|Why was the flight cancelled?|Because of fog|Because of a strike|Because of a technical problem|'has been cancelled due to fog'.
            Q|Passengers are reminded that power banks must be carried in hand luggage and cannot be placed in checked bags. Liquids over one hundred millilitres are not allowed through security.|Where must power banks be carried?|In hand luggage|In checked bags|They are not allowed.|'power banks must be carried in hand luggage'.
            Q|Good afternoon. Boarding for flight UK eight one nine to Bengaluru will begin in ten minutes. We'll invite passengers needing assistance and families with young children to board first, followed by passengers in rows twenty to thirty-five.|Who will board after families?|Passengers in rows twenty to thirty-five|Business class passengers|Passengers in rows one to nineteen|'followed by passengers in rows twenty to thirty-five'.
            Q|Would the owner of a black suitcase left near the coffee shop in the departure area please return to it immediately. Unattended bags will be removed by security.|What will happen to unattended bags?|Security will remove them.|They will be sent to the coffee shop.|They will be put on the plane.|'Unattended bags will be removed by security.'
            """),
        A2Listen("train-travel", "At the railway station", "Train announcements and buying tickets",
            "At stations, listen for platform numbers, departure times, delays and changes. When buying tickets, listen for class, price and return or single.",
            listOf("The train to Mysore will depart from platform three.", "A return ticket in second class, please."), """
            D|The train to Mysore will depart from platform three.
            D|I'd like a return ticket to Chennai, please.
            D|Is this seat taken, or can I sit here?
            D|The train is running about twenty minutes late.
            D|Please mind the gap between the train and the platform.
            L|The Shatabdi Express will arrive on platform five.|It will arrive on platform ___.|five;5|Listen for the platform.
            L|A second-class sleeper ticket costs six hundred and fifty rupees.|It costs six hundred and ___ rupees.|fifty;50|Listen for the price.
            L|The next train to Pune leaves at ten past seven.|It leaves at ten past ___.|seven;7|Listen for the time.
            L|Coach B four is near the front of the train.|Coach B4 is near the ___ of the train.|front|Listen for where.
            Q|Your attention please. The twelve fifteen train to Hyderabad is running approximately thirty-five minutes late due to signal problems. We are sorry for the delay.|Why is the train late?|Because of signal problems|Because of heavy rain|Because of an accident|'due to signal problems'.
            Q|One ticket to Coimbatore, please. — Single or return? — Single. — First class or second? — Second, please. That's four hundred and twenty rupees. The train leaves from platform two in fifteen minutes.|How much is the ticket?|Four hundred and twenty rupees|Two hundred and forty rupees|Four hundred and fifty rupees|'That's four hundred and twenty rupees.'
            Q|Excuse me, does this train stop at Lonavala? — No, this is the express. It goes straight to Pune. You need the local train, which leaves from platform six at eleven.|Why can't the passenger take this train?|It doesn't stop at Lonavala.|It is full.|It has been cancelled.|'No, this is the express. It goes straight to Pune.'
            Q|Passengers travelling to Varanasi, please note that today the train will depart from platform nine, not platform seven as shown on your ticket.|What has changed?|The platform|The departure time|The destination|'will depart from platform nine, not platform seven'.
            Q|Excuse me, I think you're in my seat. My ticket says coach S two, seat forty-four. — Oh, sorry! I'm in coach S three. I got on the wrong coach by mistake.|What was the problem?|The man was in the wrong coach.|Two people had the same ticket.|The seat was broken.|'I'm in coach S three. I got on the wrong coach by mistake.'
            Q|The train was really comfortable, and the food was better than I expected. The only problem was that the air conditioning was too cold, so I had to wear my jacket all night.|What was the only problem?|The air conditioning was too cold.|The food was bad.|The seat was uncomfortable.|'the air conditioning was too cold'.
            """),
        A2Listen("hotel-checkin", "Checking in at a hotel", "Reservations, room problems and hotel services",
            "At a hotel, listen for the booking name, number of nights, room type, breakfast times, Wi-Fi password and check-out time. Problems are often introduced with 'I'm afraid…'.",
            listOf("I have a reservation for two nights under the name Iyer.", "Breakfast is served from seven to ten."), """
            D|I have a reservation under the name of Sharma.
            D|Could I see your passport or ID, please?
            D|Breakfast is served on the ground floor from seven till ten.
            D|Check-out is at twelve o'clock on the day you leave.
            D|Could I have a wake-up call at six tomorrow?
            L|Your room is on the fourth floor, room four one six.|Your room is room four one ___.|six;6|Listen for the room number.
            L|The Wi-Fi password is on the card inside your key holder.|The Wi-Fi password is on the ___ inside your key holder.|card|Listen for where.
            L|The swimming pool is open until nine in the evening.|The pool is open until ___ in the evening.|nine;9|Listen for the time.
            L|We can store your luggage after check-out.|We can store your ___ after check-out.|luggage|Listen for what they can store.
            Q|Good evening. I have a booking for a double room for three nights. — Let me check… I'm afraid we've had a problem with the air conditioning in that room. We've moved you to a larger room with a sea view at no extra cost.|What has the hotel done?|Moved the guest to a better room for free|Cancelled the booking|Charged the guest more|'We've moved you to a larger room with a sea view at no extra cost.'
            Q|Excuse me, the shower in my room isn't working properly. There's no hot water. — I'm so sorry. I'll send someone from maintenance right away. If it can't be fixed in thirty minutes, we'll change your room.|What will happen if the shower isn't fixed quickly?|The guest will get a different room.|The guest will get a refund.|The guest will have to wait until morning.|'we'll change your room'.
            Q|Is breakfast included in the price? — Yes, it is. It's a buffet in the restaurant from seven to half past ten. On Sundays, we also serve a special brunch until twelve.|What is special about Sundays?|There is a brunch until twelve.|Breakfast is free.|Breakfast starts at nine.|'On Sundays, we also serve a special brunch until twelve.'
            Q|Could I check out a bit later tomorrow? My flight isn't until six in the evening. — Normally check-out is at eleven, but we can let you stay until two for a small charge of one thousand rupees.|How late can the guest stay?|Until two|Until six|Until eleven|'we can let you stay until two for a small charge'.
            Q|Can you recommend somewhere to eat nearby? — There's a very good seafood restaurant about five minutes' walk from here, on the beach road. It gets busy, so I'd suggest booking. I can call them for you if you like.|What does the receptionist offer to do?|Call the restaurant to book|Give a discount|Bring food to the room|'I can call them for you if you like.'
            Q|I'd like to complain about the noise. There was a party in the room next to mine until two in the morning. — I'm very sorry. I'll speak to the guests, and we'll give you a free breakfast tomorrow to apologise.|What will the hotel give the guest?|A free breakfast|A free night|A discount on the room|'we'll give you a free breakfast tomorrow'.
            """),
        A2Listen("tour-guide", "A guided tour", "A guide describing places, history and plans for the day",
            "Guides mix facts (dates, names, numbers) with practical information (where to meet, how long you have). Listen especially for meeting times and places.",
            listOf("The fort was built in the sixteenth century.", "Please meet back here at half past two."), """
            D|Welcome to the old city. My name is Ramesh, and I'll be your guide.
            D|The palace was built more than four hundred years ago.
            D|Please stay together and follow the yellow flag.
            D|You have forty-five minutes to explore on your own.
            D|Photography is not allowed inside the temple.
            L|The fort was built in fifteen sixty-eight.|The fort was built in fifteen sixty-___.|eight;8|Listen for the year.
            L|The walls are more than twenty metres high.|The walls are more than ___ metres high.|twenty;20|Listen for the height.
            L|We'll have lunch at a traditional restaurant near the lake.|We'll have lunch near the ___.|lake|Listen for where.
            L|Please be back at the bus by four fifteen.|Please be back at the bus by four ___.|fifteen;15|Listen for the time.
            Q|This palace was built by the king for his wife, who loved music. That's why there are so many small rooms for musicians around the main hall. Sadly, she died before it was finished.|Why are there many small rooms around the hall?|They were for musicians.|They were for servants.|They were for guests.|'there are so many small rooms for musicians around the main hall'.
            Q|Now you have free time until one o'clock. You can visit the museum or go shopping in the market. But please be careful: the market is very crowded, so keep your bags close to you.|What warning does the guide give?|Keep your bags close in the crowded market.|Don't buy anything in the market.|The museum closes early.|'keep your bags close to you'.
            Q|The temple is still used for prayers today, so please take off your shoes before you go in and cover your shoulders. Scarves are available at the entrance if you need one.|What can visitors get at the entrance?|Scarves|Shoes|Tickets|'Scarves are available at the entrance if you need one.'
            Q|This tower was used to watch for enemies. From the top, soldiers could see for about thirty kilometres. It's two hundred steps to the top, so if you have knee problems, you might prefer to wait here.|Why might some people prefer to wait?|There are many steps to climb.|The tower is closed.|It is very hot at the top.|'It's two hundred steps to the top'.
            Q|Our plan for today: first we'll visit the fort, then we'll have lunch at about one. In the afternoon, we'll take a boat trip on the lake, and we'll be back at the hotel by six.|What will they do in the afternoon?|Take a boat trip|Visit the fort|Go shopping|'In the afternoon, we'll take a boat trip on the lake.'
            Q|I'm afraid there's a change to our plan. The museum is closed today for repairs, so instead we'll visit the old spice market, which many visitors say is the highlight of the city.|Why has the plan changed?|The museum is closed for repairs.|It is raining.|The bus has broken down.|'The museum is closed today for repairs.'
            """),
        A2Listen("directions", "Asking for directions", "Following directions in a city",
            "Directions use phrases like 'go straight on', 'take the second left', 'opposite', 'next to' and 'at the end of'. Try to picture the route as you listen.",
            listOf("Go straight on until you reach the traffic lights.", "It's opposite the post office."), """
            D|Excuse me, could you tell me the way to the station?
            D|Go straight on and take the second road on the left.
            D|It's on the right, opposite the bank.
            D|You can't miss it. It's a big white building.
            D|It's about a ten-minute walk from here.
            L|At the second set of traffic lights, turn right.|At the second set of traffic lights, turn ___.|right|Listen for the direction.
            L|The museum is next to the police station.|The museum is next to the ___ station.|police|Listen for the building.
            L|Walk past the park and cross the bridge.|Walk past the park and cross the ___.|bridge|Listen for what to cross.
            L|The pharmacy is at the end of this street.|The pharmacy is at the ___ of this street.|end|Listen for where.
            Q|Excuse me, where's the nearest ATM? — There's one inside the shopping centre. Go down this road, turn left at the roundabout, and the shopping centre is on your right.|Where is the ATM?|Inside the shopping centre|At the roundabout|Next to the bank|'There's one inside the shopping centre.'
            Q|How do I get to the City Hospital? — It's quite far to walk. Take the number forty-two bus from the stop over there. Get off after five stops. The hospital is right in front of the bus stop.|How many stops should the person travel?|Five|Four|Forty-two|'Get off after five stops.'
            Q|Is the art gallery near here? — Yes. Go straight on for about two hundred metres, then turn left into Park Street. The gallery is on the corner, opposite a big hotel.|What is opposite the gallery?|A big hotel|A park|A bus stop|'opposite a big hotel'.
            Q|I'm looking for Gandhi Road. — Ah, you've come too far. Go back to the traffic lights and turn right. Gandhi Road is the first street on your left.|What has the person done?|Gone too far|Taken the wrong bus|Turned left too early|'you've come too far'.
            Q|Can you tell me how to get to the beach? — Sure. Follow this road until you see a temple. Turn left just after the temple and walk down the hill. You'll see the beach in about five minutes.|What should the person look for?|A temple|A hospital|A bridge|'Follow this road until you see a temple.'
            Q|Excuse me, is there a post office near here? — There used to be one on this street, but it closed last year. The nearest one now is in the market, about fifteen minutes away. You could take an auto.|What happened to the post office on this street?|It closed last year.|It moved to the station.|It is closed today only.|'it closed last year'.
            """),
        A2Listen("travel-problems", "When travel goes wrong", "Lost luggage, missed connections and other problems",
            "People describing travel problems use the past simple and past continuous: 'While I was waiting…, my bag disappeared.' Listen for the problem, the cause and what happened next.",
            listOf("While I was waiting for my bag, I realised it wasn't there.", "The airline gave us a hotel for the night."), """
            D|My suitcase didn't arrive at the airport.
            D|We missed our connecting flight because the first one was late.
            D|I left my passport in the taxi.
            D|The airline put us in a hotel for the night.
            D|Luckily, someone found my wallet and returned it.
            L|My bag was sent to Singapore by mistake.|My bag was sent to ___ by mistake.|Singapore|Listen for the place.
            L|We waited at the airport for nine hours.|We waited for ___ hours.|nine;9|Listen for how long.
            L|The taxi driver brought my phone back to the hotel.|The taxi driver brought my ___ back.|phone|Listen for the object.
            L|I had to buy new clothes because my suitcase was lost.|I had to buy new ___.|clothes|Listen for what she bought.
            Q|When we landed in Delhi, my suitcase wasn't on the belt. I filled in a form at the lost luggage desk, and they found it two days later. It had been sent to Kolkata!|Where had the suitcase been sent?|Kolkata|Delhi|Mumbai|'It had been sent to Kolkata!'
            Q|Our train was cancelled because of the floods, and there were no buses. In the end, we shared a taxi with another family, which was expensive but actually quite fun.|How did they finally travel?|They shared a taxi with another family.|They took a bus.|They waited for the next train.|'we shared a taxi with another family'.
            Q|I was taking a photo of the sunset when a monkey grabbed my sunglasses from my bag and ran up a tree. A local boy threw it a banana, and it dropped the glasses!|How did the speaker get the sunglasses back?|A boy gave the monkey a banana.|She climbed the tree.|The monkey gave them back on its own.|'A local boy threw it a banana, and it dropped the glasses!'
            Q|I booked a hotel online, but when I arrived, they had no record of my booking. They were full, so they called another hotel nearby, which was even nicer, and they paid for my taxi.|What did the first hotel do?|Found another hotel and paid for the taxi|Gave a full refund|Asked the guest to wait|'they called another hotel nearby… and they paid for my taxi'.
            Q|I left my passport in the back of a taxi. I didn't notice until I got to the airport. Fortunately, I had the driver's number on the app, and he came back with it in twenty minutes.|How did the speaker contact the driver?|Through the app|Through the police|Through the hotel|'I had the driver's number on the app'.
            Q|We were driving in the mountains when the car broke down. There was no phone signal, so we walked to the nearest village. A mechanic there fixed it in an hour and refused to take more than two hundred rupees.|Why did they walk to the village?|There was no phone signal.|They wanted to see the village.|The road was closed.|'There was no phone signal, so we walked to the nearest village.'
            """),
        A2Listen("car-hire", "Renting a car or scooter", "Prices, rules and conditions",
            "When renting, listen for the price per day, what is included (insurance, fuel, helmets), the deposit and the rules about returning the vehicle.",
            listOf("It's eight hundred rupees a day, including a helmet.", "Please return it with a full tank."), """
            D|I'd like to rent a scooter for three days.
            D|You'll need to show your driving licence.
            D|The price includes insurance and two helmets.
            D|Please return the car with a full tank of petrol.
            D|There's a deposit of five thousand rupees.
            L|A small car costs two thousand five hundred rupees a day.|A small car costs two thousand ___ hundred rupees a day.|five;5|Listen for the price.
            L|You must return the scooter by six p.m.|You must return the scooter by ___ p.m.|six;6|Listen for the time.
            L|The deposit will be returned when you bring the car back.|The ___ will be returned.|deposit|Listen for what is returned.
            L|There's an extra charge if you drive more than two hundred kilometres a day.|There's an extra charge after two hundred ___ a day.|kilometres;kilometers|Listen for the unit.
            Q|How much is it to rent a scooter? — Six hundred a day, or three thousand five hundred for a week. Helmets are included, but petrol isn't.|What is NOT included in the price?|Petrol|Helmets|Nothing|'Helmets are included, but petrol isn't.'
            Q|If you have an accident, call this number immediately. Don't try to repair the car yourself. And remember, the insurance doesn't cover damage if the driver has been drinking alcohol.|When does the insurance NOT cover damage?|If the driver has been drinking alcohol|If it rains|If the car is old|'the insurance doesn't cover damage if the driver has been drinking alcohol'.
            Q|Can I return the car to the airport instead of here? — Yes, but there's an extra fee of one thousand five hundred rupees. You'd need to tell us at least one day before.|What must the customer do to return the car at the airport?|Pay an extra fee and tell them a day before|Return it with an empty tank|Pay a bigger deposit|'there's an extra fee… You'd need to tell us at least one day before.'
            Q|Before you leave, let's check the car together. There's a small scratch on the back door — I'll mark it on this form, so you won't be charged for it later.|Why does the assistant mark the scratch on the form?|So the customer won't be charged for it|So it can be repaired|So the customer pays for it|'so you won't be charged for it later'.
            Q|I'd like a car with automatic gears, please. — I'm sorry, all our automatic cars are booked this weekend. We have a manual car available, or you could wait until Monday.|What is the problem?|No automatic cars are available.|The customer has no licence.|All cars are too expensive.|'all our automatic cars are booked this weekend'.
            Q|Can my friend drive the car too? — Yes, but he needs to come to the office with his driving licence so we can add him as a second driver. There's no extra cost.|What does the friend need to do?|Come to the office with his licence|Pay an extra fee|Take a driving test|'he needs to come to the office with his driving licence'.
            """),
        A2Listen("weather-forecast", "Weather forecasts", "Predictions, warnings and advice",
            "Forecasts use 'will', 'is going to', 'may' and 'could' for predictions. Listen for the area, the time of day, temperatures and any warnings.",
            listOf("Heavy rain is expected in coastal areas tonight.", "Temperatures could reach forty-two degrees."), """
            D|Heavy rain is expected in coastal areas tonight.
            D|Temperatures will rise to around thirty-eight degrees.
            D|There may be some thunderstorms in the afternoon.
            D|Fishermen are advised not to go out to sea.
            D|The weekend will be dry and sunny.
            L|Temperatures in Delhi could reach forty-four degrees tomorrow.|Temperatures could reach ___ degrees.|forty-four;44|Listen for the temperature.
            L|Strong winds are expected along the eastern coast.|Strong winds are expected along the ___ coast.|eastern|Listen for which coast.
            L|The fog should clear by about ten in the morning.|The fog should clear by about ___ in the morning.|ten;10|Listen for the time.
            L|The monsoon is expected to reach Kerala in early June.|The monsoon will reach Kerala in early ___.|June|Listen for the month.
            Q|Good morning. It's going to be another hot day in the north, with temperatures above forty in most cities. People are advised to stay indoors between twelve and four and to drink plenty of water.|What advice is given?|Stay indoors in the afternoon and drink water|Go to the beach|Wear warm clothes|'stay indoors between twelve and four and to drink plenty of water'.
            Q|A cyclone is moving towards the coast of Odisha and is expected to reach land on Thursday night. Schools in coastal districts will be closed on Friday, and people living near the sea are being moved to safe shelters.|When is the cyclone expected to reach land?|On Thursday night|On Friday morning|Tonight|'expected to reach land on Thursday night'.
            Q|In Bengaluru, it will be cloudy in the morning, with light rain in the afternoon. Tomorrow will be brighter, with sunny spells and a top temperature of twenty-eight degrees.|What will the weather be like tomorrow?|Brighter with sunny spells|Rainy all day|Very hot and dry|'Tomorrow will be brighter, with sunny spells'.
            Q|Dense fog is expected across Punjab and Haryana tonight. Visibility may fall below fifty metres, so drivers should slow down and use their fog lights. Several morning flights may also be delayed.|What should drivers do?|Slow down and use fog lights|Stay at home|Drive only during the day|'drivers should slow down and use their fog lights'.
            Q|The heavy rain in Mumbai should continue until Wednesday. Some low-lying areas may flood, so please avoid unnecessary travel and check train services before you leave home.|Why should people check train services?|Because of possible flooding|Because of a strike|Because of fog|'Some low-lying areas may flood… check train services before you leave home.'
            Q|And finally, good news for the weekend. The rain will stop by Friday evening, and Saturday and Sunday will be dry and pleasant, perfect for outdoor activities.|What will the weekend be like?|Dry and pleasant|Rainy|Very hot|'Saturday and Sunday will be dry and pleasant'.
            """),
        A2Listen("holiday-plans", "Planning a trip together", "Friends comparing options and deciding",
            "When people plan together, they compare (cheaper, more relaxing, further), suggest and reject ideas, and finally agree. Listen for the reasons for each choice.",
            listOf("Goa is cheaper, but Kerala is more relaxing.", "OK, let's go for Kerala, then."), """
            D|Where shall we go for the long weekend?
            D|Goa is cheaper, but it's very crowded at this time of year.
            D|I'd rather go somewhere quiet in the mountains.
            D|If we book now, we'll get a better price.
            D|OK, let's go for Coorg, then.
            L|The bus takes eight hours, but the flight is only one.|The flight is only ___ hour.|one;1|Listen for how long.
            L|The homestay costs three thousand rupees a night, including meals.|It costs three thousand rupees a night, including ___.|meals|Listen for what is included.
            L|We could visit the waterfalls on the second day.|We could visit the ___ on the second day.|waterfalls|Listen for the place.
            L|I can't go before the twelfth because of my exams.|I can't go before the ___.|twelfth;12th|Listen for the date.
            Q|What about Ooty? — It's beautiful, but we went there last year. Let's try somewhere new. How about Munnar? — Good idea. I've heard the tea gardens are amazing.|Why doesn't the second speaker want to go to Ooty?|They went there last year.|It is too expensive.|It is too far.|'we went there last year'.
            Q|Should we fly or take the train? — The train is cheaper, and we can sleep on the night train, so we won't lose a day. — Good point. And it's more fun!|Why do they choose the train?|It is cheaper and they won't lose a day.|It is faster.|There are no flights.|'The train is cheaper… so we won't lose a day.'
            Q|I found a hotel by the beach, but it's quite expensive. — Let's look at homestays. They're usually cheaper, and you get home-cooked food. — True, and we can learn more about local life.|What advantages of homestays are mentioned?|Cheaper, home-cooked food and local life|Swimming pools and gyms|Near the airport|'cheaper… home-cooked food… learn more about local life'.
            Q|How many days can you take off? — Only four. My boss won't give me more this month. — Then let's not go too far. Somewhere within six hours by road would be best.|Why do they decide not to go too far?|One person only has four days off.|They don't have a car.|They don't like long journeys.|'Only four… Then let's not go too far.'
            Q|Is it a good idea to go in July? — Not really. It's the monsoon, so the roads can be dangerous, and it rains almost every day. October would be much better.|Why is July not a good time?|It is the monsoon season.|It is too hot.|It is too crowded.|'It's the monsoon, so the roads can be dangerous'.
            Q|So, final plan: we'll leave on Friday night by bus, stay three nights in Hampi, rent bicycles to see the temples and come back on Tuesday morning. — Perfect. I'll book the bus tonight.|How will they see the temples?|By bicycle|By bus|On foot|'rent bicycles to see the temples'.
            """),
        A2Listen("travel-story-radio", "A traveller's story on the radio", "A longer personal account of a journey",
            "In longer stories, listen first for the general situation, then for the order of events. Words like 'at first', 'then', 'suddenly' and 'in the end' help you follow the story.",
            listOf("At first, everything went well.", "In the end, it was the best day of the trip."), """
            D|At first, everything went according to plan.
            D|Suddenly, the weather changed and it started to snow.
            D|We had no choice but to stay in the village.
            D|The local family treated us like their own children.
            D|In the end, it was the best part of the whole trip.
            L|We were cycling from Manali to Leh, a journey of almost five hundred kilometres.|A journey of almost five ___ kilometres.|hundred|Listen for the distance.
            L|On the third day, we reached a pass over five thousand metres high.|On the ___ day, we reached a pass.|third|Listen for which day.
            L|We stayed with a shepherd and his family for two nights.|We stayed with a ___ and his family.|shepherd|Listen for who.
            L|They gave us butter tea and hot bread every morning.|They gave us butter ___ and hot bread.|tea|Listen for the drink.
            Q|Two years ago, my friend and I decided to cycle across the Himalayas. We trained for six months, but nothing prepared us for the altitude. On the first day, I felt dizzy and had a terrible headache.|What problem did the speaker have on the first day?|Dizziness and a headache from the altitude|A broken bicycle|An injured leg|'nothing prepared us for the altitude… I felt dizzy and had a terrible headache'.
            Q|On the fourth day, the weather changed suddenly. The sky went dark, and it started snowing heavily. We couldn't see the road, so we pushed our bikes to a small group of houses we'd passed an hour earlier.|Why did they stop cycling?|They couldn't see the road in the snow.|Their bikes broke.|They were too tired.|'We couldn't see the road'.
            Q|A shepherd's family invited us in. We didn't speak their language, and they didn't speak ours, but they gave us dry clothes, hot food and blankets. We slept next to the fire with their goats in the next room.|How did they communicate with the family?|They didn't share a language but managed without it.|In English|In Hindi|'We didn't speak their language… but they gave us dry clothes'.
            Q|The snow continued for two days. During that time, the children taught us a card game, and the grandmother showed us how to make bread. When we left, they refused to take any money.|What did the grandmother teach them?|How to make bread|A card game|How to look after goats|'the grandmother showed us how to make bread'.
            Q|We never finished the cycle route. The road was closed for a week after the snow, so we had to go back. My friend was disappointed, but for me, those two days in the village were worth more than reaching Leh.|Why didn't they finish the route?|The road was closed after the snow.|They ran out of money.|One of them was ill.|'The road was closed for a week after the snow'.
            Q|We still send photos to the family every year, and last summer they visited us in Delhi for the first time. The grandmother said the city was too noisy, but she loved the ice cream.|What did the grandmother think of Delhi?|It was too noisy, but she loved the ice cream.|It was beautiful and quiet.|It was too cold.|'she said the city was too noisy, but she loved the ice cream'.
            """),
    )
}
