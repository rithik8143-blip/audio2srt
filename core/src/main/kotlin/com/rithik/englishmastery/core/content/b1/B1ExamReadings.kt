package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** B1 examination reading passages (never used in lessons): the first 12 are used by the mocks, the rest only by the stage exam. */
internal object B1ExamReadings {
    val all = listOf(
        A1Text("repair-cafe", "The Repair Café", "Article", EVERYDAY, """
            On the first Saturday of every month, a community hall in Jayanagar turns into a "repair café". People bring broken things — lamps, radios, bags, even old bicycles — and volunteers try to fix them for free while the owners drink tea and watch.
            The idea started in the Netherlands in 2009 and has spread to more than thirty countries. In Bengaluru, it was started two years ago by Shalini Rao, a retired engineer. "I was tired of seeing people throw away things that only needed a small repair," she explains.
            The volunteers include electricians, tailors and a few college students who want to learn practical skills. They manage to repair about seventy per cent of the items they receive.
            The café has another purpose too. Visitors are encouraged to watch and help, so they can learn to fix things themselves next time. "We don't just repair objects," says Shalini. "We're trying to change the way people think about waste."
            The only thing they can't accept is large electrical items such as fridges, because there isn't enough space in the hall.
        """, """
            How often does the repair café take place?|Once a month|Every Saturday|Twice a year|'On the first Saturday of every month'.
            Where did the idea of repair cafés begin?|In the Netherlands|In Bengaluru|In thirty countries at once|'started in the Netherlands in 2009'.
            Why did Shalini start the café?|She didn't like people throwing away things that were easy to repair.|She wanted to sell second-hand goods.|She needed a job after retiring.|'tired of seeing people throw away things…'
            What percentage of items do they repair?|About seventy per cent|All of them|Less than half|'about seventy per cent'.
            What is the café's second purpose?|To teach people to repair things themselves|To make money for the hall|To train professional engineers|'so they can learn to fix things themselves'.
            Why don't they accept fridges?|There isn't enough space.|They are too dangerous.|Nobody knows how to fix them.|'because there isn't enough space in the hall'.
        """),
        A1Text("internship-email", "Your Internship Starts Soon", "Email", PROFESSIONAL, """
            Dear Farhan,
            We are delighted that you will be joining GreenPath Solutions as a marketing intern from 3 July. I am writing to give you some information before your first day.
            Please arrive at our Andheri office at 9:30 a.m. and ask for me at reception. Your first week will mainly be training: you will learn how to use our design software and our customer database. From the second week, you will join the social media team and help to plan our autumn campaign.
            Your working hours are 9:30 to 5:30, Monday to Friday, with one hour for lunch. As we mentioned at your interview, the internship lasts three months and is paid. You will receive your monthly payment on the last working day of each month.
            Please bring your bank details and a copy of your college ID on your first day, so that we can complete the paperwork.
            There is no formal dress code, but we ask interns to dress smartly when they meet clients.
            If you have any questions, please contact me by email or call me on 98190 44523.
            Best wishes,
            Nandini Pillai
            HR Manager
        """, """
            What is the main purpose of the email?|To give Farhan information before he starts|To offer Farhan a job|To invite Farhan to an interview|'to give you some information before your first day'.
            What will Farhan mostly do in his first week?|Training|Plan a campaign|Meet clients|'Your first week will mainly be training'.
            How long is the internship?|Three months|One week|Six months|'the internship lasts three months'.
            When will Farhan be paid?|On the last working day of each month|Every Friday|At the end of the internship|'on the last working day of each month'.
            Why should he bring his bank details?|To complete the paperwork|To pay for training|To open a new account|'so that we can complete the paperwork'.
            What does the email say about clothes?|Interns should dress smartly when meeting clients.|Interns must wear a uniform.|There are no rules at all about clothes.|'dress smartly when they meet clients'.
        """),
        A1Text("first-solo-trip", "My First Solo Trip", "Blog post", EVERYDAY, """
            Last October, I did something I had never done before: I travelled alone. I'm twenty-six, and I had always gone on holiday with my family or friends. But when my best friend cancelled our trip to Rishikesh at the last minute, I decided to go anyway.
            The first evening was difficult. I sat alone in a restaurant and felt everyone was looking at me. I almost booked a train home. But the next morning, I joined a group rafting trip, and everything changed. I met two students from Chennai and a teacher from Germany, and we spent the next three days exploring together.
            Travelling alone taught me a lot. I had to make every decision myself, from where to eat to how to get to the station, and I discovered that I'm more confident than I thought. I also talked to many more people than I usually do when I travel with friends.
            Of course, there were some disadvantages. Hotel rooms are more expensive when you can't share, and there's nobody to look after your bag when you go to the bathroom!
            Would I do it again? Definitely. In fact, I'm already planning a trip to Meghalaya in March.
        """, """
            Why did the writer travel alone?|Her friend cancelled the trip.|She wanted to save money.|Her family was busy.|'my best friend cancelled our trip…'
            How did she feel on the first evening?|Uncomfortable and lonely|Excited and relaxed|Angry with her friend|'felt everyone was looking at me'.
            What changed her experience?|Joining a rafting trip|Moving to a cheaper hotel|Calling her family|'I joined a group rafting trip, and everything changed'.
            What did she learn about herself?|She is more confident than she thought.|She doesn't like meeting people.|She prefers travelling with family.|'I'm more confident than I thought'.
            What is one disadvantage she mentions?|Rooms cost more when you travel alone.|Trains are often late.|The food is bad.|'more expensive when you can't share'.
            What is she planning now?|Another solo trip|A holiday with her family|To move to Germany|'planning a trip to Meghalaya in March'.
        """),
        A1Text("phones-in-schools", "Should Schools Ban Phones?", "Opinion article", DEBATE, """
            Several schools in our state have recently banned mobile phones during the school day. Students must hand in their phones at the gate and collect them when they leave. The decision has divided parents, teachers and students.
            Supporters of the ban say that phones are a huge distraction. Teachers complain that students check messages during lessons and spend break times looking at screens instead of talking or playing. Since the ban started, one principal in Nagpur says that students are more focused in class and that there has been less online bullying.
            However, many parents are unhappy. They want to be able to contact their children in an emergency, especially if their children travel to school alone. Some teachers also point out that phones can be useful learning tools, for example, for research or language apps.
            In my opinion, a total ban goes too far. Schools should teach students how to use phones responsibly rather than simply taking them away. A better solution might be to allow phones only at certain times, or only for specific classroom activities. After all, students will need these skills when they leave school and enter the workplace.
        """, """
            What happens to students' phones under the new rule?|They hand them in at the gate.|They keep them in their bags but switched off.|They leave them at home.|'Students must hand in their phones at the gate'.
            According to the principal in Nagpur, what has improved?|Students' concentration|Exam results|School attendance|'students are more focused in class'.
            Why are many parents against the ban?|They want to contact their children in an emergency.|They think phones are cheap.|They don't trust teachers.|'to be able to contact their children in an emergency'.
            How can phones be useful according to some teachers?|For research and language apps|For playing games at break|For calling parents during lessons|'for research or language apps'.
            What is the writer's opinion?|A total ban is too extreme.|Phones should be banned completely.|Phones should be allowed at all times.|'a total ban goes too far'.
            What solution does the writer suggest?|Allowing phones only at certain times or for certain activities|Banning phones only for younger students|Giving every student a new phone|'allow phones only at certain times…'
        """),
        A1Text("new-gym-review", "FitZone Gym — A Review", "Review", EVERYDAY, """
            I joined FitZone, the new gym on MG Road, two months ago, and I thought I'd share my experience for anyone thinking of signing up.
            First, the good points. The equipment is modern and there's plenty of it, so you rarely have to wait. The changing rooms are clean, and there are free lockers. I've also been impressed by the trainers, who are friendly and happy to give advice without trying to sell you expensive personal sessions.
            The group classes are another highlight. I've tried yoga, Zumba and a high-energy circuit class, and they were all well organised. However, the popular evening classes fill up quickly, so you need to book through the app at least a day in advance.
            On the negative side, the gym gets extremely crowded between six and eight in the evening, which is exactly when most people finish work. The air conditioning also struggles on hot days. And at 2,500 rupees a month, it's not the cheapest gym in the area.
            Overall, I'd recommend FitZone, especially if you can go in the morning or at weekends when it's quieter. If you can only go in the evening, you might find it frustrating.
        """, """
            How long has the writer been a member?|Two months|Two years|Two weeks|'two months ago'.
            What does the writer say about the trainers?|They are helpful and don't push expensive sessions.|They are hard to find.|They are very strict.|'friendly and happy to give advice without trying to sell…'
            What must you do for popular evening classes?|Book through the app a day in advance|Pay extra|Arrive an hour early|'book through the app at least a day in advance'.
            When is the gym most crowded?|Between six and eight in the evening|Early in the morning|At weekends|'between six and eight in the evening'.
            Which is NOT mentioned as a problem?|Dirty changing rooms|Crowds in the evening|Weak air conditioning|The changing rooms are clean.
            Who would the writer recommend the gym to most?|People who can go in the morning or at weekends|People who can only go in the evening|People who want the cheapest gym|'especially if you can go in the morning or at weekends'.
        """),
        A1Text("water-saving-notice", "Water-Saving Measures", "Notice", SCIENCE, """
            NOTICE TO ALL RESIDENTS OF SUNRISE APARTMENTS
            Because of the low rainfall this year, the water level in our underground tank has fallen to its lowest point in five years. The city corporation has also reduced the water supply to our area to four hours a day. From 1 April, the following measures will apply until further notice.
            1. Water will be available in the flats only between 6 and 9 a.m. and between 6 and 9 p.m.
            2. Washing cars with a hose is not permitted. Residents may clean their cars with a bucket on Sundays only.
            3. The swimming pool will be closed.
            4. Garden plants will be watered every second day using recycled water.
            We also ask residents to repair any leaking taps or toilets as soon as possible. Our plumber, Mr Dinesh, will check leaks free of charge on Wednesday and Saturday mornings — please book a time with the security office.
            We understand that these rules may cause some difficulty, and we thank you for your cooperation. If the situation improves after the monsoon, the committee will review the measures in July.
            The Residents' Committee
        """, """
            Why have the new rules been introduced?|There is not enough water.|The water is dirty.|The tank is being repaired.|'Because of the low rainfall…'
            When will water be available in the flats?|Six hours a day, morning and evening|All day|Only at night|'between 6 and 9 a.m. and between 6 and 9 p.m.'
            What are residents allowed to do on Sundays?|Wash their cars with a bucket|Use the swimming pool|Wash their cars with a hose|'with a bucket on Sundays only'.
            How will the garden be watered?|With recycled water every second day|Every day with tap water|It won't be watered at all|'every second day using recycled water'.
            How can residents get a leak checked?|Book a time with the security office|Call the city corporation|Pay Mr Dinesh directly|'please book a time with the security office'.
            When might the rules change?|After the monsoon, in July|Next week|Never|'the committee will review the measures in July'.
        """),
        A1Text("night-shift", "Life on the Night Shift", "Interview", PROFESSIONAL, """
            Kiran Malhotra has worked as a nurse in the emergency department of a large Delhi hospital for eight years. For the last three, she has worked mainly at night. We asked her about her job.
            What's a typical night like?
            "There's no such thing as a typical night! Some nights are quiet, and I can catch up on paperwork. Other nights, we have road accidents, heart attacks and sick children arriving at the same time. You have to stay calm and decide very quickly who needs help first."
            Why did you choose night shifts?
            "Partly for the extra money — night shifts are paid twenty per cent more. But I also prefer the atmosphere. There are fewer managers around, and the team becomes very close."
            What's the hardest part?
            "Sleeping during the day. My flat is on a busy road, so I sleep with earplugs and heavy curtains. I also miss family events, like birthdays and weddings, which is hard."
            What advice would you give to young nurses?
            "Look after yourself. Eat properly, even at three in the morning, and talk to your colleagues when something upsets you. You can't care for others if you don't care for yourself."
        """, """
            How long has Kiran mostly worked nights?|Three years|Eight years|Twenty years|'For the last three, she has worked mainly at night'.
            What does Kiran say about a 'typical night'?|Every night is different.|Nights are always quiet.|Nights are always busy.|'There's no such thing as a typical night!'
            What is one reason she chose night shifts?|Better pay|Shorter hours|More managers to help|'night shifts are paid twenty per cent more'.
            Why is sleeping during the day difficult for her?|Her flat is on a busy road.|She drinks too much coffee.|Her children wake her up.|'My flat is on a busy road'.
            What does she miss because of her job?|Family events|Holidays abroad|Her old hospital|'I also miss family events'.
            What is her main advice to young nurses?|Take care of yourself.|Work as many nights as possible.|Avoid talking about problems.|'Look after yourself'.
        """),
        A1Text("street-library", "The Smallest Library in Town", "Short story", STORYTELLING, """
            When Mr Fernandes retired from his job as a postman, his wife gave him a strange present: an old wooden cupboard with a glass door. "Do something useful with it," she said.
            For weeks, the cupboard stood empty in the garage. Then one morning, Mr Fernandes had an idea. He painted it bright blue, filled it with books he had already read and fixed it to the wall outside his gate. On the door, he wrote: "Take a book. Leave a book."
            At first, nothing happened. People walked past without stopping. But after a few days, a schoolgirl took a book of fairy tales and left a maths textbook in its place. Then a security guard took a detective story and brought back two novels.
            Soon, the little library was always busy. Neighbours who had never spoken started talking about the books they had read. Children came after school to sit on the wall and read. Someone even added a small bench.
            A year later, the local newspaper wrote an article about it, and three other streets built their own libraries.
            Mr Fernandes still checks the cupboard every morning, just as he used to check the post. "I'm still delivering stories," he says, "only now they don't need stamps."
        """, """
            What did Mr Fernandes do before he retired?|He was a postman.|He was a teacher.|He worked in a library.|'retired from his job as a postman'.
            What did he do with the cupboard?|Turned it into a small public library|Sold it|Used it to store tools|'filled it with books… fixed it to the wall'.
            How did people react at first?|They ignored it.|They took all the books.|They complained about it.|'People walked past without stopping'.
            What was one effect of the library on the street?|Neighbours started talking to each other.|The street became noisier.|People stopped buying books.|'Neighbours who had never spoken started talking'.
            What happened after the newspaper article?|Other streets built their own libraries.|The library was closed.|Mr Fernandes became famous on TV.|'three other streets built their own libraries'.
            What does Mr Fernandes mean by 'I'm still delivering stories'?|He feels his new hobby is like his old job.|He still works for the post office.|He writes stories for the newspaper.|He compares the library to delivering post.
        """),
        A1Text("online-shopping-survey", "How We Shop Now", "Report", SOCIAL, """
            Introduction
            This report presents the results of a survey on shopping habits carried out among 500 adults in Pune in January.
            Findings
            The survey found that 68% of people now buy clothes online at least once a month, compared with 40% three years ago. Electronics and books are also mostly bought online. However, most people still prefer to buy fresh food in local markets or shops, mainly because they want to see and touch it before buying.
            The main reasons given for shopping online were convenience (54%) and lower prices (31%). Younger people were more likely to shop online than people over fifty, although the difference has become smaller since 2020.
            The biggest problems mentioned were difficulty returning items (45%) and receiving products that looked different from the photos (38%). A small number of people (9%) said they had been victims of online fraud.
            Conclusion and recommendations
            Online shopping is clearly growing, but local shops still have an important role, especially for food. It is recommended that local shops offer home delivery and online ordering, while online companies should make their return process simpler.
        """, """
            How many people took part in the survey?|500|68|40|'a survey… among 500 adults'.
            What percentage buy clothes online at least once a month now?|68%|40%|54%|'68% of people now buy clothes online…'
            Why do most people still buy fresh food in shops?|They want to see and touch it first.|It is cheaper online.|Online shops don't sell food.|'they want to see and touch it before buying'.
            What was the main reason for shopping online?|Convenience|Lower prices|Better quality|'convenience (54%)'.
            What was the most common problem with online shopping?|Difficulty returning items|Fraud|Slow delivery|'difficulty returning items (45%)'.
            What does the report recommend for local shops?|Offering home delivery and online ordering|Closing early|Selling only fresh food|'It is recommended that local shops offer home delivery…'
        """),
        A1Text("festival-volunteers", "Volunteers Needed for the Kite Festival", "Advertisement", SOCIAL, """
            AHMEDABAD INTERNATIONAL KITE FESTIVAL — VOLUNTEERS WANTED
            Are you friendly, energetic and good at working in a team? Would you like to be part of one of India's most colourful events? We are looking for 150 volunteers to help during the festival from 10 to 14 January.
            Volunteers will help in different areas: welcoming visitors at the information desks, guiding international kite-flyers, helping in the first-aid tents and keeping the riverside clean. You don't need any experience, as full training will be given on 7 and 8 January. Training is compulsory.
            To apply, you must be at least eighteen years old and available for a minimum of three days during the festival. Speaking a foreign language is an advantage but not essential.
            What we offer: free meals on the days you work, an official festival T-shirt and cap, a certificate of participation, and free entry to the closing night concert.
            Unfortunately, we cannot pay for travel or accommodation, so the opportunity is most suitable for people who live in or near Ahmedabad.
            Apply online at the festival website by 20 December. Successful applicants will receive an email by 28 December.
        """, """
            How many volunteers does the festival need?|150|14|18|'We are looking for 150 volunteers'.
            What is true about the training?|Everyone must attend it.|It is optional.|It happens during the festival.|'Training is compulsory'.
            What is the minimum number of days volunteers must work?|Three|Five|One|'a minimum of three days'.
            What is said about speaking a foreign language?|It helps, but it isn't necessary.|It is essential.|It is not useful.|'an advantage but not essential'.
            What will volunteers NOT receive?|Money for travel|Free meals|A certificate|'we cannot pay for travel or accommodation'.
            When will successful applicants hear?|By 28 December|By 20 December|On 7 January|'will receive an email by 28 December'.
        """),
        A1Text("learning-language-late", "It's Never Too Late", "Magazine article", DEBATE, """
            When Sudha Krishnan retired at sixty-two, she decided to do something she had always dreamed of: learn French. "My children laughed at first," she says. "They thought I was too old to learn a new language. Three years later, I can have a conversation with my French neighbours and read simple novels."
            Many people believe that adults can't learn languages as well as children. Scientists agree that young children are better at copying accents. However, research also shows that adults have some important advantages. They usually have better study habits, a larger vocabulary in their own language and a clearer idea of why they want to learn.
            Sudha's method was simple. She studied for thirty minutes every morning with an app, attended a weekly class at the local cultural centre and watched French films with subtitles. "The most important thing is to practise a little every day," she says. "One hour a week isn't enough."
            She also believes that making mistakes is part of the process. "When I was young, I was afraid of looking silly. Now I don't care. I just speak!"
            Experts say that learning a language in later life also has health benefits. It keeps the brain active and may help to protect memory as we get older.
        """, """
            Why did Sudha's children laugh at first?|They thought she was too old to learn.|Her French accent was funny.|She chose a difficult book.|'They thought I was too old…'
            What can Sudha do now?|Have conversations and read simple novels in French|Teach French at a school|Speak French perfectly|'I can have a conversation… read simple novels'.
            What are young children better at, according to scientists?|Copying accents|Learning grammar|Studying regularly|'better at copying accents'.
            Which is an advantage that adults have?|Better study habits|Better hearing|More free time|'They usually have better study habits'.
            What does Sudha say is most important?|Practising a little every day|Studying for many hours once a week|Living in France|'practise a little every day'.
            What health benefit is mentioned?|It keeps the brain active.|It helps you sleep.|It improves your eyesight.|'It keeps the brain active'.
        """),
        A1Text("bus-route-change", "Changes to Bus Routes", "Announcement", EVERYDAY, """
            CITY TRANSPORT CORPORATION — IMPORTANT CHANGES TO BUS ROUTES 45 AND 47
            Because of construction work on the new flyover at Lakdi Bridge, the following changes will come into effect from Monday, 5 February, for approximately six months.
            Route 45 (Station to University) will no longer stop at Lakdi Bridge or Deccan Corner. Instead, buses will go along Karve Road, with a new temporary stop outside the City Hospital. Journey times may increase by up to fifteen minutes during rush hours.
            Route 47 (Airport to Market Yard) will run every twenty minutes instead of every ten minutes on weekdays. To help passengers, an extra service, Route 47A, will run between the Airport and the city centre only, from 7 a.m. to 10 p.m.
            Monthly passes will be accepted on all routes, including 47A, at no extra cost.
            Passengers with disabilities who need help should call our helpline on 1800 233 4455 at least two hours before their journey.
            We apologise for the inconvenience and thank you for your patience while we improve the city's roads.
        """, """
            Why are the bus routes changing?|Because of work on a new flyover|Because of a strike|Because of new buses|'Because of construction work on the new flyover'.
            How long will the changes last?|About six months|Two weeks|For ever|'for approximately six months'.
            Where is the new temporary stop on Route 45?|Outside the City Hospital|At Deccan Corner|At Lakdi Bridge|'a new temporary stop outside the City Hospital'.
            What will happen to Route 47 on weekdays?|Buses will come less often.|Buses will come more often.|It will stop running.|'every twenty minutes instead of every ten minutes'.
            What is true about monthly passes?|They can be used on Route 47A at no extra cost.|They are no longer accepted.|They cost more now.|'accepted on all routes… at no extra cost'.
            What should passengers with disabilities do?|Call the helpline two hours before travelling|Use only Route 47A|Buy a special ticket|'call our helpline… at least two hours before'.
        """),
        A1Text("urban-gardens", "Gardens in the Sky", "Article", SCIENCE, """
            Look up at the rooftops of Chennai, and you may be surprised to see vegetables growing. Over the past five years, rooftop gardening has become increasingly popular in Indian cities, where space is limited and fresh, chemical-free food is expensive.
            Priya and Ganesh Natarajan started their terrace garden during the pandemic. "We had time at home, and we wanted to know where our food came from," explains Priya. Today, they grow tomatoes, spinach, chillies and even bananas on a terrace of just forty square metres. In summer, they rarely need to buy vegetables.
            Rooftop gardens have benefits beyond food. Plants help to keep buildings cooler, which can reduce electricity bills for air conditioning. They also provide homes for birds and butterflies, and many gardeners say that working with plants reduces stress.
            However, there are some challenges. Not every roof can support the weight of soil and water, so experts advise checking with an engineer first. Watering is also a problem in the hot months, and some gardeners have had difficulties with monkeys and pigeons eating their crops.
            The city corporation now offers free workshops on terrace gardening, and some housing societies have started shared gardens where neighbours grow food together.
        """, """
            Why has rooftop gardening become popular in Indian cities?|There is little space and fresh food is expensive.|The government pays people to do it.|It is required by law.|'where space is limited and fresh, chemical-free food is expensive'.
            When did the Natarajans start their garden?|During the pandemic|Five years before the pandemic|Last month|'started their terrace garden during the pandemic'.
            How do plants help reduce electricity bills?|They keep buildings cooler.|They produce electricity.|They block the sun from windows.|'Plants help to keep buildings cooler'.
            Why should people check with an engineer?|Not every roof can support the weight.|Engineers sell seeds.|It is needed to get water.|'Not every roof can support the weight'.
            What problem with animals is mentioned?|Monkeys and pigeons eat the crops.|Snakes hide in the soil.|Dogs dig up the plants.|'monkeys and pigeons eating their crops'.
            What does the city corporation offer?|Free workshops|Free soil and seeds|Money for new roofs|'free workshops on terrace gardening'.
        """),
        A1Text("lost-and-found-dog", "A Long Way Home", "News story", STORYTELLING, """
            A dog that went missing during a family holiday has found its way home after travelling nearly sixty kilometres on its own.
            Moti, a four-year-old brown and white dog, disappeared in March when the Sharma family stopped at a roadside restaurant on the way back from a wedding in Mathura. "He jumped out of the car while we were having tea," said Rekha Sharma. "We searched for hours, put up posters and called the police, but nobody had seen him."
            The family returned home to Agra without him. For the next five weeks, they continued to share his photo online, but they had almost given up hope.
            Then, last Thursday morning, Rekha opened the front door to find a very thin, very dirty dog asleep on the step. "At first, I didn't recognise him," she said. "Then he wagged his tail, and I started crying."
            A vet who examined Moti said that, apart from being hungry and tired, he was in good health. Experts believe dogs can use smell and memory of familiar places to find their way over long distances, although it is still not fully understood how.
            The family say Moti will not be going on any more long car journeys.
        """, """
            Where did Moti go missing?|At a roadside restaurant|At a wedding|At the family's home|'when the Sharma family stopped at a roadside restaurant'.
            What did the family do after he disappeared?|Searched, put up posters and called the police|Bought a new dog|Stayed in Mathura for a month|'We searched for hours, put up posters and called the police'.
            How long was Moti missing?|About five weeks|Two days|Six months|'For the next five weeks'.
            Why didn't Rekha recognise Moti at first?|He was very thin and dirty.|It was dark.|He had a new collar.|'a very thin, very dirty dog'.
            What did the vet say?|Moti was healthy apart from being hungry and tired.|Moti needed an operation.|Moti was very ill.|'apart from being hungry and tired, he was in good health'.
            What do experts believe about how dogs find their way?|They use smell and memory of familiar places.|They follow cars.|They are guided by other dogs.|'use smell and memory of familiar places'.
        """),
    )
}
