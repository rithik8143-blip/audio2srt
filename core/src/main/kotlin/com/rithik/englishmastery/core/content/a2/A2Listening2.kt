package com.rithik.englishmastery.core.content.a2

/** A2 listening lessons 11–20: health, messages, plans and work. */
internal object A2Listening2 {
    val all = listOf(
        A2Listen("pharmacy", "At the pharmacy", "Asking for medicine and understanding instructions",
            "Pharmacists explain how much, how often and what to avoid. Listen for numbers, 'before' or 'after' meals and warnings.",
            listOf("Take two spoons of this syrup every six hours.", "Don't drive after taking these tablets."), """
            D|Do you have something for a headache?
            D|Do I need a prescription for this?
            D|Take it with a glass of water.
            D|These tablets might make you sleepy.
            D|Keep it in the fridge after you open it.
            L|Take two tablets every six hours.|Take two tablets every ___ hours.|six;6|Listen for how often.
            L|Don't give this medicine to children under twelve.|Don't give it to children under ___.|twelve;12|Listen for the age.
            L|Put the cream on twice a day.|Put the cream on ___ a day.|twice|Listen for how often.
            L|That's one hundred and eighty rupees, please.|That's ___ rupees.|180;one hundred and eighty|Listen for the price.
            Q|I've got a bad cold. Can you give me something? — Try these. Take one in the morning and one in the evening, after food.|When should the customer take the tablets?|Morning and evening, after food|Only at night|Before every meal|'one in the morning and one in the evening, after food'.
            Q|I'm sorry, I can't sell you these antibiotics without a doctor's prescription.|Why can't the customer buy the antibiotics?|He doesn't have a prescription.|They are sold out.|They are too expensive.|'without a doctor's prescription'.
            Q|These tablets can make you feel sleepy, so don't drive or use machines after you take them.|What is the warning?|Don't drive after taking them.|Don't eat after taking them.|Don't take them at night.|'don't drive or use machines'.
            Q|Is this syrup OK for my daughter? She's four. — Yes, but give her only half a spoon, three times a day.|How much should the daughter take each time?|Half a spoon|One spoon|Two spoons|'give her only half a spoon'.
            Q|We don't have that brand right now, but this one is exactly the same medicine, and it's a little cheaper.|What does the pharmacist offer?|A cheaper brand of the same medicine|A different medicine|To order it for tomorrow|'this one is exactly the same medicine, and it's a little cheaper'.
            Q|Keep this eye drop bottle in the fridge, and throw it away four weeks after you open it.|When should you throw the bottle away?|Four weeks after opening it|After one use|When it's empty|'four weeks after you open it'.
            """),
        A2Listen("voicemail", "Phone messages", "Understanding voicemails and taking notes",
            "Voicemails give: who is calling, why, and what you should do. Write down names, numbers and times as you listen.",
            listOf("Hi, it's Anil. Can you call me back before six?", "My number is nine eight four nine..."), """
            D|Sorry I missed your call.
            D|Please call me back when you get this message.
            D|I'm calling about the meeting tomorrow.
            D|Can you send me the address by text?
            D|I'll try again later.
            L|Hi, this is Deepa from the dentist's. Your appointment has moved to Thursday.|Your appointment has moved to ___.|Thursday|Listen for the new day.
            L|Please call me back on nine eight four nine, two two three, one zero five.|The number ends in ___.|105;one zero five|Listen for the last digits.
            L|The parcel will arrive between two and four this afternoon.|The parcel will arrive between two and ___.|four;4|Listen for the time.
            L|I'll be about twenty minutes late, sorry.|I'll be about ___ minutes late.|twenty;20|Listen for the number.
            Q|Hi Raj, it's Meena. The dinner on Saturday is now at Lakshmi's house, not at the restaurant. Same time, eight o'clock. See you there!|What has changed?|The place|The time|The day|'now at Lakshmi's house, not at the restaurant'.
            Q|Hello, this is the City Library. The book you reserved is now ready. You can collect it until next Friday.|Why did the library call?|A reserved book is ready.|A book is late.|The library is closing.|'The book you reserved is now ready.'
            Q|Hi, it's Sunil from Quick Repairs. We've fixed your washing machine. We can bring it tomorrow morning, or you can collect it from the shop today.|What are the two options?|Delivery tomorrow or collection today|Delivery today or collection tomorrow|Repair tomorrow or a refund|'bring it tomorrow morning, or you can collect it... today'.
            Q|Hello Mrs Nair, this is Ravi's school. Ravi isn't feeling well, and he has a fever. Could you come and pick him up?|Why is the school calling?|Ravi is ill.|Ravi is late.|Ravi has won a prize.|'Ravi isn't feeling well, and he has a fever.'
            Q|Hi, it's me. I'm stuck in traffic on the highway. Could you start the meeting without me? I'll join as soon as I can.|What does the caller want?|To start the meeting without him|To cancel the meeting|To move the meeting to tomorrow|'Could you start the meeting without me?'
            Q|This is a message for Ms Joshi from Star Bank. Your new card is ready. Please bring your ID to the branch to collect it.|What should Ms Joshi bring?|Her ID|Her old card|Some money|'Please bring your ID to the branch.'
            """),
        A2Listen("making-plans", "Making plans with friends", "Suggestions, agreeing and choosing times",
            "When friends make plans, listen for suggestions (Shall we...? How about...?), the final decision and the meeting time and place.",
            listOf("How about going to the cinema on Friday?", "Let's meet outside the mall at seven."), """
            D|Are you free on Saturday evening?
            D|How about going for a walk by the lake?
            D|Let's meet at the bus stop at six.
            D|I'm sorry, I can't come on Friday.
            D|What time shall we meet?
            L|Shall we have lunch at the new café?|Shall we have lunch at the new ___?|café;cafe|Listen for the place.
            L|Let's meet outside the cinema at half past seven.|Let's meet outside the ___.|cinema|Listen for the meeting place.
            L|I can't come on Sunday because I'm working.|I can't come on Sunday because I'm ___.|working|Listen for the reason.
            L|Why don't we invite Ravi and Sita too?|Why don't we invite Ravi and ___ too?|Sita|Listen for the name.
            Q|Do you want to see a film tonight? — I'd love to, but I've got an exam tomorrow. How about Saturday? — OK, Saturday it is.|When will they see the film?|Saturday|Tonight|Tomorrow|'OK, Saturday it is.'
            Q|Let's go to the beach on Sunday. — Hmm, it's going to rain. Why don't we go to the museum instead? — Good idea.|Where will they go?|The museum|The beach|The cinema|'Why don't we go to the museum instead? — Good idea.'
            Q|Shall we meet at six? — That's a bit early for me. I finish work at six. Can we make it seven? — Sure.|What time will they meet?|Seven|Six|Half past six|'Can we make it seven? — Sure.'
            Q|I'll book the tickets online, and you can bring the snacks. — Deal. I'll get some popcorn and drinks.|What will the second speaker do?|Bring snacks|Book the tickets|Drive|'I'll get some popcorn and drinks.'
            Q|We're going to have a picnic in the park on Saturday. Do you want to come? — Yes, please! What should I bring? — Just some fruit.|What should the friend bring?|Some fruit|Sandwiches|Drinks|'Just some fruit.'
            Q|Sorry, I can't come to the party. My parents are visiting this weekend. — No problem. Maybe next time!|Why can't the friend come?|Her parents are visiting.|She is ill.|She has to work.|'My parents are visiting this weekend.'
            """),
        A2Listen("invitations", "Invitations", "Inviting, accepting and saying no politely",
            "Listen for the event, the date, the place and whether the person says yes or no. A polite 'no' often starts with 'I'd love to, but...'",
            listOf("Would you like to come to my birthday party?", "I'd love to, but I'm busy that day."), """
            D|Would you like to come to dinner on Friday?
            D|Thanks for inviting me.
            D|I'd love to come.
            D|I'm afraid I can't make it.
            D|What should I bring?
            L|We're having a party on the fifteenth.|We're having a party on the ___.|fifteenth;15th|Listen for the date.
            L|The wedding reception starts at seven thirty.|The reception starts at seven ___.|thirty;30|Listen for the time.
            L|It's at my house, so you don't need to dress up.|It's at my ___.|house|Listen for the place.
            L|Please tell me by Wednesday if you can come.|Please tell me by ___.|Wednesday|Listen for the day.
            Q|I'm having a small housewarming party next Sunday. Would you like to come? — Of course! What time? — Around four in the afternoon.|What is the event?|A housewarming party|A wedding|A birthday party|'a small housewarming party'.
            Q|Would you like to join us for dinner tonight? — That's very kind, but I've already eaten. Maybe another time?|Why does the man say no?|He has already eaten.|He is busy.|He doesn't like the food.|'I've already eaten.'
            Q|My sister's getting married in December, and we'd like you to come. It's in Vizag. — I'd love to! I've never been to Vizag.|Where is the wedding?|In Vizag|In December|In Hyderabad|'It's in Vizag.'
            Q|Can you come to the office party on Friday? — I'm not sure. My son has a school concert that evening. I'll tell you tomorrow.|Why isn't she sure?|Her son has a school concert.|She is ill.|She is going away.|'My son has a school concert that evening.'
            Q|Don't bring a present. Just bring yourselves! There will be lots of food.|What does the speaker say about presents?|Don't bring one.|Bring something small.|Bring food.|'Don't bring a present.'
            Q|Thanks for the invitation. I'd love to come, but could I bring my cousin? She's staying with us this week.|What does the speaker ask?|If she can bring her cousin|What time it starts|Where it is|'could I bring my cousin?'
            """),
        A2Listen("directions-city", "Finding your way in a city", "Longer directions with landmarks",
            "Longer directions have several steps. Listen for the order (first, then, after that), landmarks (the temple, the bank) and words like 'opposite' and 'until'.",
            listOf("Go straight on until you reach the traffic lights.", "It's opposite the post office."), """
            D|Excuse me, how do I get to the station?
            D|Go straight on and turn left at the bank.
            D|It's on your right, opposite the park.
            D|It's about ten minutes on foot.
            D|Take the second turning on the left.
            L|Turn right at the traffic lights.|Turn right at the traffic ___.|lights|Listen for the landmark.
            L|The pharmacy is between the bank and the bakery.|The pharmacy is between the bank and the ___.|bakery|Listen for the second place.
            L|Walk along this road until you see a big temple.|Walk along this road until you see a big ___.|temple|Listen for the landmark.
            L|The hospital is about two kilometres from here.|The hospital is about ___ kilometres from here.|two;2|Listen for the distance.
            Q|Excuse me, where's the nearest ATM? — Go to the end of this street and turn left. There's one next to the supermarket.|Where is the ATM?|Next to the supermarket|At the end of the street|Opposite the supermarket|'There's one next to the supermarket.'
            Q|To get to the museum, take the number twelve bus and get off at the third stop. The museum is just across the road.|Where should you get off the bus?|At the third stop|At the twelfth stop|At the last stop|'get off at the third stop'.
            Q|Is the post office far? — Not really. Walk past the school, cross the bridge, and it's the white building on your left.|What colour is the post office?|White|Red|Yellow|'it's the white building on your left'.
            Q|The restaurant is on the fourth floor of the City Centre Mall. Take the lift, and when you come out, it's on your right.|Which floor is the restaurant on?|The fourth floor|The ground floor|The first floor|'on the fourth floor'.
            Q|Sorry, I'm not from here. But there's a map on the wall near the bus stop.|How does the person help?|She tells him about a map.|She gives clear directions.|She walks with him.|'there's a map on the wall near the bus stop'.
            Q|Go straight for about two hundred metres. At the roundabout, take the second exit. The college is at the end of that road.|What should you do at the roundabout?|Take the second exit|Take the first exit|Turn back|'take the second exit'.
            """),
        A2Listen("public-transport", "Buses, metro and autos", "Fares, routes, stops and changes",
            "On public transport, listen for route numbers, stop names, how much it costs and where to change.",
            listOf("Does this bus go to the airport?", "Change to the blue line at Ameerpet."), """
            D|Does this bus go to the city centre?
            D|How much is a ticket to the airport?
            D|Where should I get off?
            D|The next stop is Central Station.
            D|Please keep your bags off the seats.
            L|Change to the blue line at Ameerpet.|Change to the ___ line at Ameerpet.|blue|Listen for the colour.
            L|The next metro will arrive in four minutes.|The next metro will arrive in ___ minutes.|four;4|Listen for the time.
            L|Bus number two hundred and eighteen goes to the airport.|Bus number ___ goes to the airport.|218;two hundred and eighteen|Listen for the number.
            L|A day pass costs one hundred and fifty rupees.|A day pass costs ___ rupees.|150;one hundred and fifty|Listen for the price.
            Q|The next station is Miyapur. This is the last stop. All passengers, please leave the train.|What does the announcement say?|It's the last stop.|The train is late.|Change trains here.|'This is the last stop.'
            Q|How much to the railway station? — By meter, around one hundred and twenty. — Can you go by meter, please? — OK.|How will they pay for the auto?|By meter|A fixed price of two hundred|The driver didn't say|'Can you go by meter, please? — OK.'
            Q|Does this bus stop at the zoo? — No, you need the number forty-seven. It leaves from the other side of the road.|Which bus goes to the zoo?|Number forty-seven|This bus|Number fourteen|'you need the number forty-seven'.
            Q|Doors are closing. Please stand clear of the doors. The next station is Paradise. Doors will open on the left.|Which side will the doors open?|On the left|On the right|Both sides|'Doors will open on the left.'
            Q|Women and senior citizens can use the reserved seats at the front of the bus.|Where are the reserved seats?|At the front|At the back|Upstairs|'the reserved seats at the front of the bus'.
            Q|Buy a metro card and you'll get ten per cent off every journey. You can top it up at any station.|What is the advantage of a metro card?|Ten per cent off every journey|Free journeys at weekends|It never needs topping up|'you'll get ten per cent off every journey'.
            """),
        A2Listen("interview", "A job interview", "Questions about experience, skills and plans",
            "In interviews, listen for experience (I've worked...), skills (I'm good at...), reasons (because...) and plans (I'd like to...).",
            listOf("Tell me about your experience.", "I've worked as a receptionist for three years."), """
            D|Can you tell me a little about yourself?
            D|Why do you want to work for our company?
            D|I've worked in customer service for two years.
            D|I'm good at working in a team.
            D|When can you start?
            L|I studied business at Osmania University.|I studied ___ at Osmania University.|business|Listen for the subject.
            L|I can speak English, Hindi and Telugu.|I can speak English, Hindi and ___.|Telugu|Listen for the third language.
            L|My biggest strength is that I'm very organised.|My biggest strength is that I'm very ___.|organised;organized|Listen for the adjective.
            L|I can start in two weeks.|I can start in ___ weeks.|two;2|Listen for the time.
            Q|Why are you leaving your current job? — I've learned a lot there, but I'd like more responsibility and the chance to manage a team.|Why is the candidate leaving?|He wants more responsibility.|He doesn't like his boss.|The salary is too low.|'I'd like more responsibility'.
            Q|Do you have any experience with computers? — Yes, I use Excel every day, and last year I did a course in accounting software.|What did the candidate do last year?|An accounting software course|An Excel exam|A job in a bank|'last year I did a course in accounting software'.
            Q|The job is from nine to six, Monday to Friday, and one Saturday a month. Is that OK for you? — Yes, that's fine.|How many Saturdays a month is the job?|One|None|Every Saturday|'and one Saturday a month'.
            Q|Where do you see yourself in five years? — I hope to be a team leader, and I'd also like to complete a master's degree.|What does the candidate hope to be?|A team leader|A manager of the company|A teacher|'I hope to be a team leader'.
            Q|Thank you for coming. We'll let you know our decision by the end of next week.|When will the candidate hear the decision?|By the end of next week|Tomorrow|Today|'by the end of next week'.
            Q|What's your biggest weakness? — Sometimes I spend too much time on small details. I'm learning to manage my time better.|What is the candidate's weakness?|Spending too much time on details|Being late|Not working in a team|'I spend too much time on small details.'
            """),
        A2Listen("work-instructions", "Instructions at work", "Understanding tasks, deadlines and steps",
            "Managers give instructions in steps. Listen for the task, the deadline and anything you must or mustn't do.",
            listOf("Please send the report by Friday.", "Don't forget to save a copy."), """
            D|Could you finish this report by Thursday?
            D|Please check your email before the meeting.
            D|Don't forget to lock the door when you leave.
            D|Save all the files in the shared folder.
            D|Let me know if you have any questions.
            L|Please send me the sales figures by twelve o'clock.|Please send me the sales ___.|figures|Listen for what to send.
            L|The meeting has moved to room three oh four.|The meeting has moved to room ___.|304;three oh four;three zero four|Listen for the room.
            L|Make ten copies of this document.|Make ___ copies of this document.|ten;10|Listen for the number.
            L|You must wear your ID card at all times.|You must wear your ___ at all times.|ID card|Listen for what you must wear.
            Q|First, check the customer's details. Then enter the order in the system. Finally, send them a confirmation email.|What is the last step?|Send a confirmation email|Check the customer's details|Enter the order|'Finally, send them a confirmation email.'
            Q|I need this presentation for the client meeting tomorrow morning, so please finish it today.|When must the presentation be finished?|Today|Tomorrow morning|Next week|'please finish it today'.
            Q|When you answer the phone, always say the company name first, then your own name.|What should you say first on the phone?|The company name|Your own name|Good morning|'always say the company name first'.
            Q|You don't need to print the report. Just email it to everyone in the team.|What should the person do with the report?|Email it to the team|Print it|Give it to the manager|'Just email it to everyone in the team.'
            Q|The printer on this floor isn't working. Please use the one on the second floor until it's fixed.|Which printer should people use?|The one on the second floor|The one on this floor|A printer at home|'use the one on the second floor'.
            Q|Before you leave tonight, turn off your computer and the lights. The cleaners come at seven.|What should people do before leaving?|Turn off their computer and the lights|Clean their desks|Wait for the cleaners|'turn off your computer and the lights'.
            """),
        A2Listen("meetings", "Short work meetings", "Updates, decisions and next steps",
            "In meetings, listen for who will do what and by when. Phrases like 'I'll...', 'Can you...?' and 'by next week' are important.",
            listOf("Sneha will call the client on Monday.", "Let's meet again next Thursday."), """
            D|Let's start the meeting.
            D|Can everyone see the screen?
            D|We need to finish the project by the end of the month.
            D|I'll send everyone the notes after the meeting.
            D|Let's meet again next week.
            L|Sales went up by twelve per cent last month.|Sales went up by ___ per cent.|twelve;12|Listen for the number.
            L|Anil will call the client on Tuesday.|Anil will call the client on ___.|Tuesday|Listen for the day.
            L|The new website will be ready in March.|The new website will be ready in ___.|March|Listen for the month.
            L|We need two more people for the project.|We need ___ more people.|two;2|Listen for the number.
            Q|Good news: the client liked our design. Bad news: they want it one week earlier, so the new deadline is the fifth of June.|What is the bad news?|The client wants it earlier.|The client didn't like the design.|The project is cancelled.|'they want it one week earlier'.
            Q|Priya, can you prepare the budget? And Rahul, can you book a hotel for the conference? — Sure.|What will Rahul do?|Book a hotel|Prepare the budget|Call the client|'Rahul, can you book a hotel for the conference?'
            Q|We've decided to hire two new designers instead of one, because there's so much work this year.|Why will they hire two designers?|There's so much work.|One designer is leaving.|The budget is bigger.|'because there's so much work this year'.
            Q|I'm sorry, I haven't finished the report yet. I'll send it to you by tomorrow afternoon.|When will the report be ready?|Tomorrow afternoon|Today|Next week|'I'll send it to you by tomorrow afternoon.'
            Q|Any other questions? No? Then let's finish here. Thanks, everyone.|What happens next?|The meeting ends.|They discuss another topic.|They have a break.|'let's finish here'.
            Q|Our customers say that our app is too slow. That's the most important problem to fix this month.|What is the most important problem?|The app is too slow.|The app is too expensive.|There are too few customers.|'our app is too slow'.
            """),
        A2Listen("describing-people", "Describing people", "Appearance, personality and clothes",
            "Descriptions mix appearance (tall, curly hair), clothes (wearing a blue shirt) and personality (friendly, shy). Listen for the details that identify the person.",
            listOf("She's tall with long black hair.", "He's wearing a grey jacket and glasses."), """
            D|He's quite tall and has short dark hair.
            D|She's wearing a red saree.
            D|My brother is very funny and friendly.
            D|She looks like her mother.
            D|He's the man with glasses next to the window.
            L|My sister has long curly hair.|My sister has long ___ hair.|curly|Listen for the hair type.
            L|He's the one in the green T-shirt.|He's the one in the ___ T-shirt.|green|Listen for the colour.
            L|My best friend is quite shy, but very kind.|My best friend is quite ___.|shy|Listen for the personality word.
            L|Our new teacher is about forty years old.|Our new teacher is about ___ years old.|forty;40|Listen for the age.
            Q|Which one is your cousin? — She's the girl with short hair, sitting next to the woman in the yellow saree.|What does the cousin look like?|She has short hair.|She is wearing a yellow saree.|She has long hair.|'the girl with short hair'.
            Q|My grandfather is eighty, but he's very active. He walks five kilometres every morning and loves telling jokes.|What is the grandfather like?|Active and funny|Tired and quiet|Strict and serious|'he's very active... loves telling jokes'.
            Q|The police are looking for a man about thirty years old, medium height, with a beard. He was wearing a black jacket and jeans.|What was the man wearing?|A black jacket and jeans|A white shirt|A blue jacket|'He was wearing a black jacket and jeans.'
            Q|I don't look like my brother at all. He's tall and thin, and I'm short with curly hair. But we both have our father's eyes.|What do the brothers have in common?|Their father's eyes|Curly hair|Their height|'we both have our father's eyes'.
            Q|Our manager seems strict, but actually she's very helpful. She always has time to answer our questions.|What is the manager really like?|Helpful|Strict|Lazy|'actually she's very helpful'.
            Q|You'll recognise me at the station. I'll be wearing a white cap and carrying a big blue bag.|What will the speaker carry?|A big blue bag|A white bag|A suitcase|'carrying a big blue bag'.
            """),
    )
}
