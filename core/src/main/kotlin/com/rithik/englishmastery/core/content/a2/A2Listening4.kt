package com.rithik.englishmastery.core.content.a2

/** A2 listening lessons 31–40: study, technology, news and life events. */
internal object A2Listening4 {
    val all = listOf(
        A2Listen("courses", "Classes and courses", "Course times, fees and requirements",
            "When people ask about a course, listen for the start date, how long it lasts, the fee and what you need to join.",
            listOf("The course starts on the fifth of July.", "Classes are on Mondays and Wednesdays."), """
            D|When does the next course start?
            D|How much does the course cost?
            D|Classes are twice a week in the evening.
            D|Do I need any experience?
            D|You'll get a certificate at the end.
            L|The course lasts for twelve weeks.|The course lasts for ___ weeks.|twelve;12|Listen for the length.
            L|Classes are on Tuesdays and Thursdays.|Classes are on Tuesdays and ___.|Thursdays|Listen for the second day.
            L|The fee is four thousand rupees.|The fee is ___ thousand rupees.|four;4|Listen for the fee.
            L|There are only fifteen students in each class.|There are only ___ students in each class.|fifteen;15|Listen for the number.
            Q|Our spoken English course is for beginners. You don't need any experience, but you must be over sixteen.|Who can join the course?|Beginners over sixteen|Only experienced students|Children under sixteen|'for beginners... you must be over sixteen'.
            Q|The computer course starts next Monday. Classes are from six to eight in the evening, so it's good for people who work during the day.|Why is the course good for working people?|Classes are in the evening.|It's free.|It's online.|'Classes are from six to eight in the evening'.
            Q|If you pay for the full course before the first of June, you get a fifteen per cent discount.|How can you get a discount?|Pay before the first of June|Bring a friend|Come to every class|'If you pay... before the first of June'.
            Q|I'm sorry, the Saturday class is full. But there are still places in the Sunday class.|Which class has places?|The Sunday class|The Saturday class|Neither|'there are still places in the Sunday class'.
            Q|You'll need to bring your own laptop to the class. We'll give you all the books.|What must students bring?|Their own laptop|Books|Nothing|'You'll need to bring your own laptop.'
            Q|At the end of the course, there's a short test. If you pass, you'll get a certificate.|What do you get if you pass the test?|A certificate|A job|A discount|'If you pass, you'll get a certificate.'
            """),
        A2Listen("tech-problems", "Technology problems", "Describing problems with phones, laptops and the internet",
            "When people describe tech problems, listen for the device, what's wrong and what they've already tried.",
            listOf("My laptop keeps turning off.", "I've already tried restarting it."), """
            D|My phone isn't charging properly.
            D|The internet has been very slow today.
            D|Have you tried turning it off and on again?
            D|I forgot my password.
            D|The screen keeps freezing.
            L|My laptop battery only lasts for one hour.|My laptop battery only lasts for one ___.|hour|Listen for the time.
            L|I can't connect to the Wi-Fi.|I can't connect to the ___.|Wi-Fi;wifi|Listen for what doesn't work.
            L|The app closes every time I open it.|The ___ closes every time I open it.|app|Listen for the problem.
            L|I dropped my phone, and now the screen is cracked.|Now the screen is ___.|cracked|Listen for the damage.
            Q|My computer is really slow. — Have you restarted it? — Yes, twice. — Then you might need to delete some old files.|What does the second speaker suggest?|Deleting some old files|Buying a new computer|Restarting it again|'you might need to delete some old files'.
            Q|I can't print anything. The printer says it has no paper, but it's full!|What is the problem?|The printer says there's no paper, but there is.|The printer has no ink.|The printer is broken.|'it says it has no paper, but it's full'.
            Q|I've got a new phone, but I don't know how to move my photos from the old one.|What does the speaker need help with?|Moving photos to the new phone|Buying a phone|Taking photos|'I don't know how to move my photos'.
            Q|My headphones only work on one side. I think the cable is damaged.|What does the speaker think the problem is?|The cable is damaged.|The phone is broken.|The battery is low.|'I think the cable is damaged.'
            Q|Don't click on that link! It might be a scam. The bank never asks for your password by message.|Why shouldn't the person click the link?|It might be a scam.|It's too slow.|It's broken.|'It might be a scam.'
            Q|The video call keeps stopping. Can you turn off your camera? The sound might be better.|What does the speaker ask?|To turn off the camera|To call again later|To speak louder|'Can you turn off your camera?'
            """),
        A2Listen("customer-service", "Customer service calls", "Automated menus, complaints and solutions",
            "Phone menus ask you to press numbers. Then an agent asks for details. Listen for the options, the problem and the solution offered.",
            listOf("Press one for new orders, or two for complaints.", "We'll send a replacement tomorrow."), """
            D|I'd like to make a complaint.
            D|I'm calling about my order.
            D|Could you give me your order number?
            D|I'm sorry for the trouble.
            D|We'll send you a replacement.
            L|Press two to speak to an agent.|Press ___ to speak to an agent.|two;2|Listen for the number.
            L|Your order number is five six eight two.|Your order number is ___.|5682;five six eight two|Listen for the number.
            L|We will refund the money in five working days.|We will refund the money in ___ working days.|five;5|Listen for the time.
            L|Your call is important to us. Please hold.|Please ___.|hold|Listen for the instruction.
            Q|Welcome to City Gas. For new connections, press one. To report a gas leak, press two. For billing questions, press three.|What should you press to report a gas leak?|Two|One|Three|'To report a gas leak, press two.'
            Q|I ordered a blue kettle, but you sent a red one. — I'm very sorry. We'll collect the red one and send a blue one tomorrow.|What will the company do?|Collect the red kettle and send a blue one|Give a refund|Send a discount code|'We'll collect the red one and send a blue one tomorrow.'
            Q|Your waiting time is approximately fifteen minutes. You can also chat with us on our website.|How long is the waiting time?|About fifteen minutes|About fifty minutes|Five minutes|'approximately fifteen minutes'.
            Q|I've been charged twice for the same order. — Let me check... Yes, you're right. We'll return the extra money to your account.|What was the problem?|The customer was charged twice.|The order didn't arrive.|The product was broken.|'I've been charged twice for the same order.'
            Q|For security, can you tell me your date of birth and the last four digits of your phone number?|Why does the agent need this information?|For security|To send a gift|To change the order|'For security'.
            Q|Is there anything else I can help you with today? — No, that's all, thanks. — Thank you for calling. Have a nice day.|How does the call end?|The customer needs nothing else.|The customer complains again.|The agent transfers the call.|'No, that's all, thanks.'
            """),
        A2Listen("news", "Short news reports", "Who, what, where and when in simple news",
            "News reports answer: what happened, where, when and to whom. Listen for numbers, places and results.",
            listOf("A new bridge opened in the city yesterday.", "Nobody was hurt in the fire."), """
            D|A new metro line opened yesterday.
            D|Nobody was hurt in the accident.
            D|Prices of vegetables have gone up this week.
            D|The government announced a new plan today.
            D|Schools will be closed tomorrow because of heavy rain.
            L|The new hospital has three hundred beds.|The new hospital has ___ beds.|300;three hundred|Listen for the number.
            L|The fire started at about two in the morning.|The fire started at about ___ in the morning.|two;2|Listen for the time.
            L|Tomato prices have doubled in one month.|Tomato prices have ___ in one month.|doubled|Listen for the change.
            L|The festival will continue until Sunday.|The festival will continue until ___.|Sunday|Listen for the day.
            Q|A fire broke out in a shopping centre in Chennai last night. Firefighters arrived quickly, and all two hundred people inside got out safely.|What happened to the people inside?|They all got out safely.|Some were hurt.|They stayed inside.|'all two hundred people inside got out safely'.
            Q|A ten-year-old girl from Kerala has won the national spelling competition. She correctly spelled forty words in the final.|How many words did she spell in the final?|Forty|Ten|Fourteen|'She correctly spelled forty words in the final.'
            Q|Because of heavy rain, schools and colleges in the city will stay closed on Thursday and Friday.|For how many days will schools be closed?|Two|One|Three|'on Thursday and Friday'.
            Q|The price of petrol will go down by two rupees per litre from tomorrow.|What will happen tomorrow?|Petrol will be cheaper.|Petrol will be more expensive.|Petrol stations will close.|'will go down by two rupees per litre'.
            Q|A new direct flight from Hyderabad to Tokyo will start in October. It will fly three times a week.|How often will the flight operate?|Three times a week|Every day|Once a week|'It will fly three times a week.'
            Q|Police have found a lost elephant calf near a village in Odisha and returned it to its herd.|What did the police do?|Returned the calf to its herd|Took the calf to a zoo|Sold the calf|'returned it to its herd'.
            """),
        A2Listen("festivals", "Festivals and celebrations", "How people celebrate and what they do",
            "When people describe festivals, listen for when it happens, what people do, wear and eat, and how long it lasts.",
            listOf("During Pongal we cook rice with milk and jaggery.", "The festival lasts for nine nights."), """
            D|Diwali is my favourite festival.
            D|We light lamps all around the house.
            D|My grandmother makes sweets for everyone.
            D|We wear new clothes on the first day.
            D|The whole family gets together.
            L|Navratri lasts for nine nights.|Navratri lasts for ___ nights.|nine;9|Listen for the number.
            L|During Holi, people throw coloured powder at each other.|People throw coloured ___ at each other.|powder|Listen for what people throw.
            L|Christmas is on the twenty-fifth of December.|Christmas is on the ___ of December.|twenty-fifth;25th|Listen for the date.
            L|We visit our relatives during Eid.|We visit our ___ during Eid.|relatives|Listen for who.
            Q|For Sankranti, we fly kites from morning till evening. The sky is full of colours!|What do they do during Sankranti?|Fly kites|Light fireworks|Throw colours|'we fly kites from morning till evening'.
            Q|During Onam, families make a big flower carpet in front of the house called a pookalam.|What is a pookalam?|A flower carpet|A sweet|A dance|'a big flower carpet... called a pookalam'.
            Q|We don't buy many fireworks any more because of the pollution. Instead, we light more lamps.|Why don't they buy many fireworks now?|Because of pollution|They are too expensive|The children don't like them|'because of the pollution'.
            Q|Every year during Durga Puja, I go back to Kolkata. The city is beautiful, with lights and decorations everywhere.|Where does the speaker go during Durga Puja?|Kolkata|Delhi|Mumbai|'I go back to Kolkata'.
            Q|On Eid, we wake up early, go to the mosque and then eat a big breakfast together. The children get money from the adults.|What do the children get?|Money|New clothes|Toys|'The children get money from the adults.'
            Q|Our office celebrates every festival. Last week, for Christmas, we had a small party and exchanged gifts.|What did the office do for Christmas?|Had a party and exchanged gifts|Closed for a week|Went on a trip|'we had a small party and exchanged gifts'.
            """),
        A2Listen("family-events", "Family news", "Weddings, babies, moves and other family news",
            "Family news often uses the present perfect (has just had a baby) and future plans (is going to move). Listen for who, what and when.",
            listOf("My sister has just had a baby girl.", "My parents are going to move to Hyderabad."), """
            D|My cousin got engaged last week.
            D|My sister has just had a baby boy.
            D|My parents are celebrating their thirtieth anniversary.
            D|My brother is moving to Canada next month.
            D|We're all going to my grandmother's birthday.
            L|My uncle has just retired after thirty-five years.|My uncle has just ___.|retired|Listen for the news.
            L|The baby was born on Tuesday night.|The baby was born on ___ night.|Tuesday|Listen for the day.
            L|The wedding will be in February.|The wedding will be in ___.|February|Listen for the month.
            L|My grandparents have been married for fifty years.|My grandparents have been married for ___ years.|fifty;50|Listen for the number.
            Q|Guess what? My sister's getting married! — Congratulations! When? — In December, in Goa.|Where is the wedding?|In Goa|In December|In Hyderabad|'In December, in Goa.'
            Q|My brother has got a job in Germany, so he's moving there in August. My mother is very sad, but proud.|How does the mother feel?|Sad but proud|Angry|Only happy|'My mother is very sad, but proud.'
            Q|We've just had a baby girl. We've called her Anaya. She was three kilos when she was born.|What is the baby's name?|Anaya|Ananya|Asha|'We've called her Anaya.'
            Q|My grandfather turned ninety last week. We had a big party, and over a hundred people came.|How old is the grandfather?|Ninety|Nineteen|A hundred|'My grandfather turned ninety last week.'
            Q|My parents have sold our old house in the village. They're going to live with us in the city.|What are the parents going to do?|Live with the speaker in the city|Buy a new house in the village|Travel abroad|'They're going to live with us in the city.'
            Q|My cousin and her husband have decided to open their own restaurant. They've both been chefs for ten years.|What have they decided to do?|Open a restaurant|Become chefs|Move abroad|'have decided to open their own restaurant'.
            """),
        A2Listen("life-stories", "Life stories", "Biographies: born, studied, worked, moved",
            "Life stories go in time order. Listen for years, ages and words like 'when', 'after' and 'later'.",
            listOf("She was born in Madurai in 1975.", "After university, he worked as an engineer."), """
            D|She was born in a small village in Bihar.
            D|He left school when he was sixteen.
            D|After university, she moved to Mumbai.
            D|He started his own business in his thirties.
            D|She has written four books.
            L|He was born in nineteen sixty-five.|He was born in ___.|1965;nineteen sixty-five|Listen for the year.
            L|She studied medicine in Delhi.|She studied ___ in Delhi.|medicine|Listen for the subject.
            L|He worked as a taxi driver for ten years.|He worked as a taxi ___.|driver|Listen for the job.
            L|She became famous when she was twenty-two.|She became famous when she was ___.|twenty-two;22|Listen for the age.
            Q|My grandmother was born in Burma. Her family came to India when she was six, and she grew up in Chennai.|How old was she when the family came to India?|Six|Sixteen|Twenty|'when she was six'.
            Q|He failed his exams twice, but he never gave up. On his third try he passed, and later he became a successful lawyer.|What happened on his third try?|He passed.|He failed again.|He gave up.|'On his third try he passed'.
            Q|She started selling pickles from her kitchen in two thousand ten. Today her company has over fifty workers.|How many workers does the company have today?|Over fifty|Ten|Two thousand|'Today her company has over fifty workers.'
            Q|After working in a bank for twenty years, my father decided to follow his dream and became a teacher.|What did the father do after the bank?|Became a teacher|Opened a shop|Retired|'became a teacher'.
            Q|The singer grew up in a poor family. She learned to sing from her mother, who sang at temple festivals.|Who taught her to sing?|Her mother|A teacher|Her father|'She learned to sing from her mother'.
            Q|He moved to the US to study, but he came back to India after five years to start a school in his village.|Why did he come back to India?|To start a school|To get married|To work in a bank|'to start a school in his village'.
            """),
        A2Listen("future-plans", "Plans and intentions", "going to, will and the present continuous for plans",
            "Listen for future forms: 'I'm going to...', 'I'm meeting...', 'I'll...' and time words like 'next year', 'soon' and 'in two weeks'.",
            listOf("I'm going to study abroad next year.", "We're moving house in two weeks."), """
            D|I'm going to look for a new job.
            D|We're meeting our friends on Saturday.
            D|I think I'll stay at home tonight.
            D|She's going to start university in August.
            D|What are you doing this weekend?
            L|I'm going to learn to drive this summer.|I'm going to learn to ___ this summer.|drive|Listen for the plan.
            L|We're flying to Delhi on Friday.|We're flying to ___ on Friday.|Delhi|Listen for the place.
            L|He's going to save money for a new bike.|He's going to save money for a new ___.|bike|Listen for the goal.
            L|They're getting married next spring.|They're getting married next ___.|spring|Listen for the time.
            Q|What are your plans after the exams? — I'm going to work in my uncle's shop for two months, and then I'll start college.|What will the speaker do first?|Work in his uncle's shop|Start college|Go on holiday|'I'm going to work in my uncle's shop for two months, and then...'
            Q|I'm not going to buy a car this year. I'm going to wait until I have more savings.|Why isn't the speaker buying a car?|She wants more savings first.|She doesn't need one.|Cars are too dangerous.|'I'm going to wait until I have more savings.'
            Q|We're having a family dinner on Sunday, so I can't come to the match.|Why can't the speaker go to the match?|He has a family dinner.|He's working.|He's ill.|'We're having a family dinner on Sunday'.
            Q|The phone's ringing. — Don't worry, I'll answer it.|What does the second speaker decide?|To answer the phone|To ignore the phone|To call back later|'I'll answer it.'
            Q|Next year I'm going to take my parents to Varanasi. They've always wanted to go.|Who will the speaker take to Varanasi?|Her parents|Her friends|Her children|'I'm going to take my parents to Varanasi.'
            Q|I've decided I'm going to stop eating junk food. I'm starting tomorrow!|When will the speaker start?|Tomorrow|Today|Next week|'I'm starting tomorrow!'
            """),
        A2Listen("comparing", "Comparing things", "Bigger, cheaper, the best: making choices",
            "When people compare, listen for comparatives (cheaper, more comfortable), superlatives (the best) and the final choice.",
            listOf("This one is cheaper, but that one is better quality.", "It's the most comfortable sofa in the shop."), """
            D|This phone is cheaper than that one.
            D|The train is slower but more comfortable.
            D|This is the best restaurant in town.
            D|My new flat is bigger than my old one.
            D|It isn't as expensive as I thought.
            L|The blue bag is lighter than the black one.|The blue bag is ___ than the black one.|lighter|Listen for the comparative.
            L|This is the most popular dish on the menu.|This is the most ___ dish on the menu.|popular|Listen for the adjective.
            L|Flying is faster, but the bus is much cheaper.|The bus is much ___.|cheaper|Listen for the comparative.
            L|It's the tallest building in the city.|It's the ___ building in the city.|tallest|Listen for the superlative.
            Q|Which laptop should I buy? — The silver one is more expensive, but it's lighter and the battery lasts longer.|What is better about the silver laptop?|It's lighter with a longer battery.|It's cheaper.|It has a bigger screen.|'it's lighter and the battery lasts longer'.
            Q|I prefer the train to the bus. It takes longer, but I can sleep.|Why does the speaker prefer the train?|She can sleep.|It's faster.|It's cheaper.|'It takes longer, but I can sleep.'
            Q|This hotel is cheaper, but it's twenty minutes from the beach. The other one is on the beach, but it's double the price.|What is the disadvantage of the cheaper hotel?|It's far from the beach.|It's dirty.|It has no restaurant.|'it's twenty minutes from the beach'.
            Q|My new job is better paid than my old one, but I have to work on Saturdays.|What is worse about the new job?|Working on Saturdays|Lower pay|A longer journey|'but I have to work on Saturdays'.
            Q|Which is the best way to get to the airport? — The metro. It's not the cheapest, but it's the fastest, because there's no traffic.|Why is the metro the best way?|It's the fastest.|It's the cheapest.|It's the most comfortable.|'it's the fastest, because there's no traffic'.
            Q|I tried both shirts. The white one is nicer, but the blue one fits better, so I'll take the blue one.|Which shirt does the speaker choose?|The blue one|The white one|Both|'so I'll take the blue one'.
            """),
        A2Listen("advice", "Asking for and giving advice", "should, why don't you and if I were you",
            "Listen for the problem and the advice. Advice often starts with 'You should...', 'Why don't you...?' or 'If I were you, I'd...'",
            listOf("You should talk to your manager.", "Why don't you take a short break?"), """
            D|What should I do?
            D|You should talk to your teacher about it.
            D|Why don't you take a day off?
            D|If I were you, I'd buy the cheaper one.
            D|You shouldn't drink coffee so late.
            L|You should go to bed earlier.|You should go to bed ___.|earlier|Listen for the advice.
            L|Why don't you ask your brother for help?|Why don't you ask your ___ for help?|brother|Listen for the person.
            L|You shouldn't spend so much money on clothes.|You shouldn't spend so much money on ___.|clothes|Listen for the thing.
            L|If I were you, I'd see a doctor.|If I were you, I'd see a ___.|doctor|Listen for the advice.
            Q|I can't sleep at night. — You should stop using your phone in bed. The light keeps your brain awake.|What advice does the friend give?|Stop using the phone in bed|Drink coffee|Go to bed later|'You should stop using your phone in bed.'
            Q|My English isn't improving. — Why don't you watch English films with subtitles? It really helped me.|What does the friend suggest?|Watching English films with subtitles|Taking an expensive course|Reading a grammar book|'Why don't you watch English films with subtitles?'
            Q|I've got an interview tomorrow and I'm really nervous. — Prepare some answers tonight, and get a good night's sleep.|What is the problem?|She's nervous about an interview.|She can't find a job.|She overslept.|'I've got an interview tomorrow and I'm really nervous.'
            Q|If I were you, I wouldn't lend him money again. He never paid you back last time.|Why shouldn't the person lend money?|He didn't pay it back last time.|He doesn't need it.|It's too much money.|'He never paid you back last time.'
            Q|My back hurts after sitting all day. — You should get up and walk around every hour.|How often should the person walk around?|Every hour|Every day|Twice a day|'walk around every hour'.
            Q|I want to save money, but I always spend it. — Try putting some money in a savings account as soon as you get paid.|When should the person save money?|As soon as they get paid|At the end of the month|Never|'as soon as you get paid'.
            """),
    )
}
