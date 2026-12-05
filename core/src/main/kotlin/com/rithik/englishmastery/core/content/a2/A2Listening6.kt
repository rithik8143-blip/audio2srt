package com.rithik.englishmastery.core.content.a2

/** A2 listening lessons 51–60: instructions, complaints, services, memories and opinions. */
internal object A2Listening6 {
    val all = listOf(
        A2Listen("how-to", "Following instructions", "Step-by-step instructions for everyday tasks",
            "Instructions come in order: first, next, then, finally. Listen for each step and for warnings like 'make sure' and 'don't'.",
            listOf("First, plug in the machine.", "Make sure the lid is closed before you start."), """
            D|First, open the app and log in.
            D|Then press the green button.
            D|Make sure the lid is closed.
            D|Wait until the light turns green.
            D|Finally, save your work.
            L|Fill the tank with clean water.|Fill the tank with clean ___.|water|Listen for what to use.
            L|Press and hold the button for five seconds.|Press and hold the button for ___ seconds.|five;5|Listen for the time.
            L|Don't open the door while the machine is running.|Don't open the ___ while the machine is running.|door|Listen for the warning.
            L|Charge the battery fully before you use it.|Charge the ___ fully before you use it.|battery|Listen for the object.
            Q|To pay your electricity bill online, first enter your customer number. Then check the amount, and finally choose how you want to pay.|What is the first step?|Enter your customer number|Check the amount|Choose how to pay|'first enter your customer number'.
            Q|Put the clothes in the machine, add one spoon of powder, close the door and press start. Don't put in more than six kilos.|What is the maximum amount of clothes?|Six kilos|One kilo|Sixteen kilos|'Don't put in more than six kilos.'
            Q|To make the tea, boil the water first. Then add the tea leaves and wait for three minutes before you add the milk.|When should you add the milk?|After three minutes|Immediately|Before the tea leaves|'wait for three minutes before you add the milk'.
            Q|If the light is red, the battery is low. When it turns green, it's fully charged.|What does a green light mean?|The battery is fully charged.|The battery is low.|The machine is broken.|'When it turns green, it's fully charged.'
            Q|To reset your password, click on 'Forgot password'. We'll send a code to your phone. Enter the code and choose a new password.|Where will the code be sent?|To your phone|To your email|To your address|'We'll send a code to your phone.'
            Q|Before you plant the seeds, put them in water overnight. This helps them grow faster.|Why should you put the seeds in water?|It helps them grow faster.|It cleans them.|It makes them bigger.|'This helps them grow faster.'
            """),
        A2Listen("complaints", "Apologies and complaints", "Making a complaint and responding politely",
            "Listen for the problem, how the speaker feels and what solution is offered. Polite complaints often start with 'I'm afraid...' or 'I'm sorry, but...'",
            listOf("I'm afraid there's a problem with my room.", "I'm so sorry. We'll fix it straight away."), """
            D|I'm sorry, but there's a problem with my order.
            D|I'm afraid the air conditioner isn't working.
            D|I'm really sorry about that.
            D|It won't happen again.
            D|Could I speak to the manager, please?
            L|I'm sorry I'm late. The traffic was terrible.|The ___ was terrible.|traffic|Listen for the reason.
            L|The shower in my room has no hot water.|The shower has no hot ___.|water|Listen for the problem.
            L|We waited for more than an hour.|We waited for more than an ___.|hour|Listen for the time.
            L|I'll give you a ten per cent discount.|I'll give you a ___ per cent discount.|ten;10|Listen for the number.
            Q|Excuse me, I asked for a quiet room, but my room is next to the lift and it's very noisy. — I'm sorry. Let me move you to the top floor.|What will the receptionist do?|Move the guest to the top floor|Fix the lift|Give a refund|'Let me move you to the top floor.'
            Q|I'm really sorry I forgot your birthday. I've been so busy with work. Can I take you out for dinner this weekend?|Why did the speaker forget?|He's been busy with work.|He was travelling.|He was ill.|'I've been so busy with work.'
            Q|This is the third time my internet has stopped this month. I'm not happy. — I understand. We'll send an engineer today, and you won't pay for this month.|What will the customer not have to do?|Pay for this month|Call again|Buy a new router|'you won't pay for this month'.
            Q|I'm sorry, but I think you've given me the wrong change. I gave you five hundred, not two hundred.|What is the problem?|Wrong change|The wrong food|A broken item|'you've given me the wrong change'.
            Q|Sorry to bother you, but could you turn the music down a little? My baby is trying to sleep.|Why does the speaker ask?|Her baby is trying to sleep.|She is working.|She has a headache.|'My baby is trying to sleep.'
            Q|I'm very sorry for the delay. Your food will be ready in five minutes, and the drinks are free.|What does the restaurant offer?|Free drinks|A free meal|A discount next time|'the drinks are free'.
            """),
        A2Listen("appointments", "Booking appointments", "Haircuts, dentists and services by phone",
            "When booking, listen for available days and times, what the customer chooses, and anything they need to bring or do.",
            listOf("Is Thursday at three OK for you?", "Please arrive ten minutes early."), """
            D|I'd like to make an appointment, please.
            D|Do you have anything on Friday afternoon?
            D|Can I change my appointment to next week?
            D|Please arrive ten minutes early.
            D|I need to cancel my appointment tomorrow.
            L|The dentist is free on Tuesday at eleven.|The dentist is free on Tuesday at ___.|eleven;11|Listen for the time.
            L|A haircut costs three hundred and fifty rupees.|A haircut costs ___ rupees.|350;three hundred and fifty|Listen for the price.
            L|Please bring your old reports with you.|Please bring your old ___ with you.|reports|Listen for what to bring.
            L|Your appointment is with Doctor Rao.|Your appointment is with Doctor ___.|Rao|Listen for the name.
            Q|I'd like to book a haircut for Saturday. — Sorry, Saturday is full. We have Sunday at ten or Monday at five. — Sunday at ten, please.|When is the appointment?|Sunday at ten|Saturday|Monday at five|'Sunday at ten, please.'
            Q|I need to cancel my appointment tomorrow. My son is ill. — No problem. Would you like a new appointment? — Yes, next Wednesday if possible.|Why is the caller cancelling?|Her son is ill.|She is busy.|She is travelling.|'My son is ill.'
            Q|Before your blood test, please don't eat anything for twelve hours. You can drink water.|What can the patient have before the test?|Water|Breakfast|Tea with sugar|'You can drink water.'
            Q|The car service takes about four hours. You can wait in our lounge, or we can drop you home.|What are the options while waiting?|Wait in the lounge or be dropped home|Use a free car|Come back tomorrow|'You can wait in our lounge, or we can drop you home.'
            Q|Your appointment is confirmed for Friday, the ninth, at two fifteen. We'll send you a reminder the day before.|When will they send a reminder?|The day before|On Friday morning|A week before|'We'll send you a reminder the day before.'
            Q|If you're more than fifteen minutes late, we may need to give your appointment to someone else.|What might happen if you're very late?|You may lose your appointment.|You'll pay extra.|Nothing|'we may need to give your appointment to someone else'.
            """),
        A2Listen("neighbours", "Neighbours", "Chatting, favours and small problems",
            "Conversations with neighbours are friendly but often ask for favours or mention small problems. Listen for the request and the answer.",
            listOf("Could you water my plants while I'm away?", "Sorry about the noise last night."), """
            D|Could you look after my keys for a few days?
            D|We're going away for the weekend.
            D|Sorry about the noise last night.
            D|Let me know if you need anything.
            D|Our new neighbours seem very friendly.
            L|We'll be away for ten days.|We'll be away for ___ days.|ten;10|Listen for how long.
            L|Could you feed our cat while we're away?|Could you feed our ___ while we're away?|cat|Listen for the favour.
            L|The water will be off from ten to two tomorrow.|The water will be off from ten to ___.|two;2|Listen for the time.
            L|The meeting for all residents is on Sunday evening.|The meeting is on Sunday ___.|evening|Listen for the time.
            Q|Hi, we're going to my sister's wedding for a week. Could you collect our newspapers? — Of course. Have a lovely time!|What is the favour?|Collecting newspapers|Feeding a pet|Watering plants|'Could you collect our newspapers?'
            Q|Sorry to bother you, but your car is blocking my gate. I need to go to work. — Oh, I'm so sorry! I'll move it now.|What is the problem?|The car is blocking a gate.|The music is too loud.|The dog is barking.|'your car is blocking my gate'.
            Q|We've just moved in upstairs. We're having a small party on Saturday to meet everyone. Please come!|Why are they having a party?|To meet the neighbours|For a birthday|For a wedding|'to meet everyone'.
            Q|The lift isn't working again. The repair man is coming this afternoon.|When is the repair man coming?|This afternoon|Tomorrow|Next week|'The repair man is coming this afternoon.'
            Q|Your parcel came while you were out, so I took it for you. — Thank you so much!|What did the neighbour do?|Took a parcel for them|Sent a parcel|Opened the parcel|'I took it for you'.
            Q|I'm sorry about the drilling this morning. We're putting up some shelves. It should be finished by lunchtime.|When will the noise stop?|By lunchtime|Tonight|Tomorrow|'It should be finished by lunchtime.'
            """),
        A2Listen("deliveries", "Online orders and deliveries", "Tracking, delays, returns and payment",
            "Delivery messages tell you when your order will arrive, if there's a delay and what to do if you're not at home.",
            listOf("Your order will arrive tomorrow between ten and two.", "You can return it within seven days."), """
            D|Your order has been shipped.
            D|It should arrive in three to five days.
            D|You can track your order on the app.
            D|I'd like to return this item.
            D|Can I pay cash on delivery?
            L|Your order will arrive on Thursday.|Your order will arrive on ___.|Thursday|Listen for the day.
            L|You can return clothes within ten days.|You can return clothes within ___ days.|ten;10|Listen for the number.
            L|The delivery person will call before arriving.|The delivery person will ___ before arriving.|call|Listen for the action.
            L|There's a delivery charge of forty rupees.|There's a delivery charge of ___ rupees.|forty;40|Listen for the price.
            Q|Your order is delayed because of heavy rain. We'll deliver it on Monday instead of Saturday.|When will the order arrive now?|Monday|Saturday|Sunday|'We'll deliver it on Monday instead of Saturday.'
            Q|Hi, I'm outside your building with your parcel, but nobody's answering. — Sorry! Can you leave it with the security guard?|Where will the parcel be left?|With the security guard|At the door|At the post office|'Can you leave it with the security guard?'
            Q|Orders over five hundred rupees get free delivery. Your order is four hundred and fifty, so you'll pay a delivery charge.|Why will the customer pay a delivery charge?|The order is under five hundred rupees.|It's a weekend.|It's an express delivery.|'Your order is four hundred and fifty'.
            Q|To return an item, go to 'My orders', choose the item and press 'Return'. We'll collect it from your home.|How will the item be returned?|They'll collect it from home.|You post it.|You take it to a shop.|'We'll collect it from your home.'
            Q|I ordered a phone cover, but I got a phone charger instead.|What was the problem?|The wrong item arrived.|The item was broken.|It arrived late.|'I got a phone charger instead'.
            Q|Your refund will go back to your bank account in five to seven working days.|Where will the refund go?|To the bank account|To a gift card|In cash|'Your refund will go back to your bank account'.
            """),
        A2Listen("taxi", "Taxis and cars", "Booking rides, directions and car problems",
            "In taxis, listen for the destination, the price, the route and any problems. With car problems, listen for what's wrong and when it'll be fixed.",
            listOf("Can you take me to the airport?", "The car needs a new battery."), """
            D|Could you take me to the railway station, please?
            D|How long will the journey take?
            D|Please stop here, on the left.
            D|Can you wait for five minutes?
            D|My car won't start this morning.
            L|The fare will be about four hundred rupees.|The fare will be about ___ rupees.|400;four hundred|Listen for the price.
            L|Your driver will arrive in six minutes.|Your driver will arrive in ___ minutes.|six;6|Listen for the time.
            L|Your car needs new tyres.|Your car needs new ___.|tyres;tires|Listen for what's needed.
            L|The repair will be ready on Friday.|The repair will be ready on ___.|Friday|Listen for the day.
            Q|Where to, madam? — The City Hospital, please. And can you go quickly? My mother is there. — Of course.|Why does the passenger want to go quickly?|Her mother is at the hospital.|She has a flight.|She is late for work.|'My mother is there.'
            Q|There's a lot of traffic on the main road. Shall I take the ring road? It's longer, but faster.|Why does the driver suggest the ring road?|It's faster.|It's shorter.|It's cheaper.|'It's longer, but faster.'
            Q|Your driver, Ramesh, is arriving in a white car. The number is TS zero nine, four five six seven.|What colour is the car?|White|Black|Silver|'arriving in a white car'.
            Q|Your car's battery is old. That's why it didn't start. We can change it in thirty minutes.|Why didn't the car start?|The battery is old.|It had no petrol.|A tyre was flat.|'Your car's battery is old.'
            Q|Can you stop at an ATM on the way? I need to get some cash to pay you.|Why does the passenger need an ATM?|To get cash to pay|To check his balance|To get a ticket|'I need to get some cash to pay you.'
            Q|I'm sorry, I can't go to the old city at this time. The roads are closed because of the festival.|Why can't the driver go to the old city?|The roads are closed for the festival.|It's too far.|His shift is over.|'The roads are closed because of the festival.'
            """),
        A2Listen("gym", "At the sports centre", "Memberships, classes and facilities",
            "Listen for prices, opening times, class days and what's included in the membership.",
            listOf("Monthly membership is two thousand rupees.", "The yoga class is on Monday and Thursday mornings."), """
            D|How much is a monthly membership?
            D|Is there a swimming pool?
            D|What time do you open in the morning?
            D|Do I need to book the classes?
            D|The changing rooms are downstairs.
            L|Monthly membership is two thousand five hundred rupees.|Monthly membership is ___ rupees.|2500;2,500;two thousand five hundred|Listen for the price.
            L|We're open from five thirty in the morning.|We're open from five ___ in the morning.|thirty;30|Listen for the time.
            L|The yoga class is on Tuesday and Friday.|The yoga class is on Tuesday and ___.|Friday|Listen for the second day.
            L|You get one free session with a personal trainer.|You get one free session with a personal ___.|trainer|Listen for who.
            Q|Membership includes the gym and the pool, but the classes cost extra.|What costs extra?|The classes|The pool|The gym|'the classes cost extra'.
            Q|If you pay for a whole year, you get two months free.|What do you get if you pay for a year?|Two months free|A free T-shirt|Ten per cent off|'you get two months free'.
            Q|The pool is closed on Mondays for cleaning, and ladies-only swimming is on Wednesday afternoons.|When is the pool closed?|On Mondays|On Wednesdays|On Sundays|'The pool is closed on Mondays for cleaning'.
            Q|The Zumba class is very popular, so please book online at least one day before.|Why should people book early?|The class is very popular.|It's expensive.|There's only one class a month.|'The Zumba class is very popular'.
            Q|Please bring a towel and wipe the machines after you use them.|What should members do after using a machine?|Wipe it|Turn it off|Write their name|'wipe the machines after you use them'.
            Q|Students with a college ID get twenty per cent off.|Who gets a discount?|Students with a college ID|Families|People over sixty|'Students with a college ID get twenty per cent off.'
            """),
        A2Listen("childhood", "Childhood memories", "used to, past simple and memories",
            "Memories often use 'used to' (repeated past habits) and the past simple (single events). Listen for what was different then.",
            listOf("I used to walk three kilometres to school.", "We didn't have a TV until I was ten."), """
            D|I used to walk to school with my brother.
            D|We didn't have a TV when I was young.
            D|My grandmother used to tell us stories.
            D|We played outside until it got dark.
            D|I was very shy as a child.
            L|We used to live in a small village near Nellore.|We used to live in a small ___.|village|Listen for the place.
            L|I used to be afraid of dogs.|I used to be afraid of ___.|dogs|Listen for the fear.
            L|My first teacher's name was Mrs Joseph.|My first teacher's name was Mrs ___.|Joseph|Listen for the name.
            L|We got our first phone when I was twelve.|We got our first phone when I was ___.|twelve;12|Listen for the age.
            Q|When I was a child, we didn't have a fridge. My mother went to the market every morning to buy fresh vegetables.|Why did the mother go to the market every morning?|They didn't have a fridge.|She worked there.|It was close to school.|'we didn't have a fridge'.
            Q|I used to hate vegetables, but now I love them, especially okra.|How has the speaker changed?|He now likes vegetables.|He now hates vegetables.|He doesn't eat okra any more.|'I used to hate vegetables, but now I love them'.
            Q|Every summer holiday, we went to my grandparents' farm. We swam in the river and climbed mango trees.|Where did they go every summer?|To the grandparents' farm|To the beach|To the mountains|'we went to my grandparents' farm'.
            Q|My father used to take me to the cinema on Sunday mornings. Tickets were only five rupees then!|How much were cinema tickets?|Five rupees|Fifty rupees|Five hundred rupees|'Tickets were only five rupees then!'
            Q|I didn't use to like school, but in Class 8 I had a wonderful teacher who changed everything.|What changed the speaker's feelings about school?|A wonderful teacher|A new school|New friends|'I had a wonderful teacher who changed everything'.
            Q|As kids, we didn't have many toys. We made our own games with stones, sticks and old tyres.|What did they make games with?|Stones, sticks and old tyres|Expensive toys|Video games|'We made our own games with stones, sticks and old tyres.'
            """),
        A2Listen("opinions", "Opinions in conversation", "Agreeing, disagreeing and giving reasons",
            "Listen for opinion phrases (I think, in my opinion), agreement (I agree, exactly) and disagreement (I'm not sure, I don't think so), and the reasons people give.",
            listOf("I think online classes are useful because you can study at home.", "I'm not sure. I prefer real classrooms."), """
            D|In my opinion, the film was too long.
            D|I agree with you completely.
            D|I'm not sure about that.
            D|I don't think it's a good idea.
            D|What do you think about it?
            L|I think the new park is great for children.|I think the new park is great for ___.|children|Listen for who.
            L|I don't agree, because it's too expensive.|I don't agree, because it's too ___.|expensive|Listen for the reason.
            L|In my opinion, people should use public transport more.|People should use public ___ more.|transport|Listen for the opinion.
            L|You're right. It's much safer now.|It's much ___ now.|safer|Listen for the adjective.
            Q|I think homework is important. — I'm not sure. Children are already tired after school. They need time to play.|What does the second speaker think?|Children need time to play.|Homework is very important.|School should be longer.|'They need time to play.'
            Q|Is it better to live in a city or a village? — For me, a village. The air is cleaner and life is less stressful.|Why does the speaker prefer a village?|Cleaner air and less stress|More jobs|Better shops|'The air is cleaner and life is less stressful.'
            Q|The new shopping mall is great! — Maybe, but it's causing a lot of traffic in our area.|What problem does the second speaker mention?|More traffic|Higher prices|Too much noise|'it's causing a lot of traffic in our area'.
            Q|Should children have mobile phones? — I think they should, but only for calling their parents, not for games.|What does the speaker think?|Children should have phones only for calling parents.|Children shouldn't have phones.|Children should play games on phones.|'only for calling their parents, not for games'.
            Q|Cricket is the best sport in the world. — I agree! There's nothing more exciting than the last over of a close match.|Does the second speaker agree?|Yes|No|He isn't sure|'I agree!'
            Q|I think working from home is better. — I partly agree. It saves time, but I miss talking to my colleagues.|What does the second speaker miss?|Talking to colleagues|The office food|Travelling to work|'I miss talking to my colleagues'.
            """),
        A2Listen("review", "Review: a day in the city", "Mixed everyday listening from morning to night",
            "This review mixes everything: announcements, conversations, messages and instructions. Use all your skills: general idea first, then details.",
            listOf("The next train is delayed by ten minutes.", "Could I have a coffee to take away?"), """
            D|I'll meet you at the café near the station.
            D|The shop is closed for lunch until two.
            D|Could you tell me where the nearest pharmacy is?
            D|I've been waiting here for twenty minutes.
            D|Let's get a taxi because it's raining.
            L|A large coffee to take away, please.|A large coffee to take ___, please.|away|Listen for the phrase.
            L|The ten fifteen train will leave from platform three.|The train will leave from platform ___.|three;3|Listen for the platform.
            L|I'm sorry, we've sold out of samosas.|We've sold out of ___.|samosas|Listen for the food.
            L|The museum closes at five thirty today.|The museum closes at five ___ today.|thirty;30|Listen for the time.
            Q|Good morning, passengers. Due to repair work, trains will not stop at Begumpet today. Please get off at Ameerpet and take the bus.|Where won't the trains stop today?|Begumpet|Ameerpet|The bus station|'trains will not stop at Begumpet today'.
            Q|Hi, it's Kavya. I'm running late. Can you order for me? I'll have a dosa and a filter coffee.|What does Kavya want to eat?|A dosa|A samosa|An idli|'I'll have a dosa and a filter coffee.'
            Q|Excuse me, is this the right bus for Charminar? — No, you need the sixty-five. This one goes to the airport.|Where does this bus go?|The airport|Charminar|The railway station|'This one goes to the airport.'
            Q|That's six hundred and forty rupees. — Can I pay by UPI? — Of course. Scan the code on the counter.|How will the customer pay?|By UPI|In cash|By card|'Can I pay by UPI? — Of course.'
            Q|We're closing in fifteen minutes. Please bring your items to the checkout.|What should customers do?|Bring their items to the checkout|Leave immediately|Come back tomorrow|'Please bring your items to the checkout.'
            Q|What a day! The meeting went well, but I lost my umbrella and got completely wet on the way home.|What went well?|The meeting|The journey home|The weather|'The meeting went well'.
            """),
    )
}
