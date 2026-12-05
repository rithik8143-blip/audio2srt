package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** A2 reading texts, part 1 (question lines: question|correct|wrong|wrong|why). */
internal object A2Texts1 {
    val all = listOf(
        A1Text("new-job", "My First Week at a New Job", "Personal story", PROFESSIONAL, """
            Last Monday I started a new job at a software company in Hyderabad. I was very nervous on the first day because I didn't know anyone.
            My manager, Mr Iyer, showed me around the office and introduced me to the team. Everyone was friendly, and a colleague called Sneha helped me set up my computer.
            On Tuesday and Wednesday I had training sessions. They were long, but I learned a lot about the company's products.
            On Thursday I made my first mistake: I sent an email to the wrong client. I was embarrassed, but Mr Iyer said that everyone makes mistakes in their first week.
            By Friday I felt much more relaxed. I have already made two new friends, and we had lunch together in the canteen. I think I'm going to enjoy this job.
        """, """
            How did the writer feel on the first day?|Nervous|Relaxed|Angry|'I was very nervous on the first day.'
            Who helped the writer set up the computer?|Sneha|Mr Iyer|A client|'a colleague called Sneha helped me set up my computer.'
            What happened on Thursday?|The writer sent an email to the wrong client.|The writer missed a meeting.|The writer was late.|'I sent an email to the wrong client.'
            How did the manager react to the mistake?|He was understanding.|He was very angry.|He didn't notice.|He said everyone makes mistakes in their first week.
            What is the main idea of the text?|The first week was difficult at first but got better.|The new job is terrible.|The writer wants to leave the company.|Nervous at first, relaxed and positive by Friday.
        """),
        A1Text("market-change", "The Old Market", "Article", SOCIAL, """
            For more than a hundred years, the old market in the centre of our town was the place where everyone bought fruit, vegetables and spices. It was noisy and crowded, but people loved it.
            Five years ago, a big supermarket opened on the main road. It has air conditioning, free parking and fixed prices. Many families, especially young ones, started shopping there instead.
            Now the old market is quieter. Some sellers have closed their stalls because they don't earn enough money. However, others say that their regular customers still come because the vegetables are fresher and cheaper.
            Last month the town council decided to repair the market roof and add a small car park. They hope that more people will return. "The market is part of our history," said one council member. "We don't want to lose it."
        """, """
            How long has the old market been in the town?|More than a hundred years|Five years|Ten years|'For more than a hundred years...'
            Why did many families start shopping at the supermarket?|It has air conditioning, parking and fixed prices.|It is cheaper than the market.|The market closed.|These three reasons are given.
            Why have some sellers closed their stalls?|They don't earn enough money.|They are too old.|The council told them to.|'because they don't earn enough money.'
            According to some sellers, why do customers still come?|The vegetables are fresher and cheaper.|The market has air conditioning.|There is free parking.|'the vegetables are fresher and cheaper.'
            What has the council decided to do?|Repair the roof and add a car park|Close the market|Build a new supermarket|'repair the market roof and add a small car park.'
        """),
        A1Text("email-friend", "An Email from Abroad", "Email", SOCIAL, """
            Hi Kiran,
            Sorry I haven't written for so long! I've been really busy since I arrived in Dubai three months ago.
            My new job at the hotel is going well. I work at the reception desk, so I speak English all day. At first it was difficult to understand some guests because they come from so many countries, but now I'm getting used to the different accents.
            I share a flat with two other Indians who work at the same hotel. The flat is small, but it's only ten minutes from work. It's very hot here in summer, often more than 45 degrees, so we stay inside in the afternoons.
            I miss home food the most! There are Indian restaurants here, but nothing is as good as my mother's cooking.
            How are things with you? Did you get the job at the bank? Write soon and tell me everything.
            Best wishes,
            Asha
        """, """
            How long has Asha been in Dubai?|Three months|Three years|Three weeks|'since I arrived in Dubai three months ago.'
            Why does Asha speak English all day?|She works at the reception desk of a hotel.|She is studying English.|Her flatmates don't speak Hindi.|'I work at the reception desk, so I speak English all day.'
            What was difficult at first?|Understanding guests' different accents|Finding a flat|The hot weather|'it was difficult to understand some guests...'
            What does Asha miss most?|Home food|Her friends|The weather in India|'I miss home food the most!'
            What does Asha want to know?|If Kiran got the job at the bank|When Kiran will visit|Kiran's new address|'Did you get the job at the bank?'
        """),
        A1Text("bicycle-city", "A City for Bicycles", "Article", SCIENCE, """
            In many cities in the Netherlands, there are more bicycles than people. Almost everyone, from children to grandparents, rides a bike to school, to work or to the shops.
            Why is cycling so popular there? First, the country is very flat, so riding is easy. Second, the cities have thousands of kilometres of safe cycle lanes that are separate from the cars. Third, it's cheap: you don't need petrol or parking.
            Cycling is also good for people's health and for the environment. Doctors say that people who cycle every day are fitter and live longer. Fewer cars also means cleaner air.
            Some Indian cities are now trying to copy this idea. Pune and Bengaluru have started building cycle lanes. However, hot weather and heavy traffic still make many people afraid to cycle. Experts say that safe lanes are the most important first step.
        """, """
            What is special about many Dutch cities?|There are more bicycles than people.|There are no cars.|Only children ride bikes.|'there are more bicycles than people.'
            Which is NOT a reason given for cycling's popularity?|The weather is always warm.|The country is flat.|It's cheap.|The text mentions flat land, safe lanes and low cost.
            What do doctors say about people who cycle every day?|They are fitter and live longer.|They get tired more easily.|They have more accidents.|'people who cycle every day are fitter and live longer.'
            What problems stop many people cycling in Indian cities?|Hot weather and heavy traffic|No bicycles in the shops|Expensive cycle lanes|'hot weather and heavy traffic still make many people afraid to cycle.'
            According to experts, what is the most important first step?|Safe cycle lanes|Cheaper bicycles|More parking|'safe lanes are the most important first step.'
        """),
        A1Text("lost-dog", "The Lost Dog", "Short story", STORYTELLING, """
            When Meera came home from school on Friday, the garden gate was open and her dog, Coco, was gone. She looked everywhere: under the beds, behind the house and in the street. Coco wasn't there.
            Meera's father helped her make posters with a photo of Coco and their phone number. They put them on trees and in shop windows. That evening, Meera couldn't eat dinner. She was too worried.
            On Saturday morning, nobody called. Meera and her brother walked around the neighbourhood, calling Coco's name. Still nothing.
            Then, on Sunday afternoon, the phone rang. It was an old man who lived three streets away. "I think your dog is in my garden," he said. "She's eating my vegetables!"
            Meera ran all the way there. Coco was sitting among the tomatoes, very happy and very dirty. Meera hugged her and laughed. From then on, the family always checked that the gate was closed.
        """, """
            How did Coco probably get out?|The garden gate was open.|Someone stole her.|She jumped over the wall.|'the garden gate was open and her dog... was gone.'
            What did Meera and her father put on the posters?|A photo and their phone number|Their address and a reward|A drawing of Coco|'posters with a photo of Coco and their phone number.'
            Why couldn't Meera eat dinner?|She was too worried.|She wasn't hungry after school.|The food was cold.|'She was too worried.'
            Where was Coco?|In an old man's garden|At the school|In a shop|'I think your dog is in my garden.'
            What did the family learn?|To always check the gate is closed|To keep Coco inside|To give Coco more food|'the family always checked that the gate was closed.'
        """),
        A1Text("notice-gym", "New Rules at the Sports Centre", "Notice", EVERYDAY, """
            CITY SPORTS CENTRE — IMPORTANT CHANGES FROM 1 JULY
            Opening hours: We will now open at 5:30 am (not 6:00 am) from Monday to Saturday. On Sundays we will open at 7:00 am and close at 2:00 pm.
            Membership: Monthly membership will cost 1,200 rupees (now 1,000 rupees). Students with a valid ID card will still pay 800 rupees.
            Swimming pool: The pool will be closed every Tuesday for cleaning. Children under 12 must have an adult with them at all times.
            Gym: Please book your session online. Each session is one hour long. Bring a towel and use it on the machines.
            Lockers: Lockers are free, but you must bring your own lock.
            If you have any questions, please speak to our staff at reception.
        """, """
            What time will the centre open on weekdays from 1 July?|5:30 am|6:00 am|7:00 am|'We will now open at 5:30 am (not 6:00 am).'
            How much will monthly membership cost for students?|800 rupees|1,000 rupees|1,200 rupees|'Students with a valid ID card will still pay 800 rupees.'
            When is the pool closed?|Every Tuesday|Every Sunday|Every day after 2 pm|'The pool will be closed every Tuesday for cleaning.'
            What must you bring for the gym?|A towel|A lock|A student card|'Bring a towel and use it on the machines.'
            What does the notice say about lockers?|They are free, but you need your own lock.|They cost 100 rupees a month.|Only students can use them.|'Lockers are free, but you must bring your own lock.'
        """),
        A1Text("grandmother-recipe", "My Grandmother's Secret", "Personal story", STORYTELLING, """
            Every summer when I was a child, my family visited my grandmother in her village. The best part of the visit was her mango pickle. Everyone in the village said it was the best they had ever tasted.
            For years I asked her for the recipe, but she always smiled and said, "When you are older." Last year, when I was twenty-five, she finally invited me into her kitchen.
            We spent a whole day together. She showed me how to cut the green mangoes into small pieces and mix them with salt, chilli powder and mustard seeds. Then she put everything in a big glass jar and left it in the sun for a week.
            "But what is the secret?" I asked. She laughed. "There is no secret ingredient," she said. "The secret is patience. Most people can't wait."
            This summer I made my first jar of pickle. It wasn't as good as hers, but my family said it was a good start.
        """, """
            When did the writer visit the grandmother?|Every summer as a child|Every winter|Only once|'Every summer when I was a child...'
            Why did the grandmother not give the recipe for years?|She wanted the writer to be older first.|She forgot it.|She didn't like the writer.|'When you are older.'
            What do you put the jar in after mixing?|The sun|The fridge|A dark cupboard|'left it in the sun for a week.'
            What was the 'secret', according to the grandmother?|Patience|A special spice|Very sweet mangoes|'The secret is patience.'
            How was the writer's first pickle?|Not as good as the grandmother's, but a good start|Better than the grandmother's|Terrible; nobody ate it|'It wasn't as good as hers... a good start.'
        """),
        A1Text("weekend-plans", "Plans for the Long Weekend", "Message thread", SOCIAL, """
            Ravi: Hi everyone! Monday is a holiday, so we have a long weekend. Shall we go somewhere?
            Priya: Great idea! What about Ooty? It's cool there, and the views are beautiful.
            Arjun: Ooty is nice, but it's a nine-hour drive. We'll spend two days in the car. How about Pondicherry? It's only four hours away.
            Priya: True. And I've never been to Pondicherry. Is it expensive?
            Ravi: Not really. My cousin stayed in a guest house there last month. It was 1,500 rupees a night for a room for three people, with breakfast.
            Arjun: Perfect. Let's leave early on Saturday, at 6 am, to avoid the traffic.
            Priya: 6 am?! OK, OK. But I'm not driving. I'll bring the snacks!
            Ravi: Deal. I'll drive and Arjun can use the map. I'll call the guest house today.
        """, """
            Why do they have a long weekend?|Monday is a holiday.|They took days off work.|Friday is a holiday.|'Monday is a holiday.'
            Why doesn't Arjun want to go to Ooty?|It's too far to drive.|It's too expensive.|It's too cold.|'it's a nine-hour drive.'
            How did Ravi know about the guest house?|His cousin stayed there.|He found it online.|Priya told him.|'My cousin stayed in a guest house there last month.'
            Why do they want to leave at 6 am?|To avoid the traffic|To see the sunrise|Because the guest house opens early|'Let's leave early... to avoid the traffic.'
            What will Priya do?|Bring the snacks|Drive|Call the guest house|'I'm not driving. I'll bring the snacks!'
        """),
        A1Text("water-saving", "How to Save Water at Home", "Advice article", SCIENCE, """
            Water is precious, and many Indian cities face water shortages every summer. Here are some simple ways your family can save water at home.
            Turn off the tap while you brush your teeth. This alone can save up to six litres of water every time.
            Take shorter showers. A five-minute shower uses much less water than a bath. If you use a bucket, try to use only one.
            Fix dripping taps quickly. One dripping tap can waste more than 30 litres a day.
            Use the water from washing vegetables to water your plants. Plants don't mind a little dirt!
            Run the washing machine only when it is full, and choose the 'eco' setting if it has one.
            Finally, teach children why water is important. If they understand the problem, they will help without being told.
        """, """
            Why is saving water important in Indian cities?|Many face water shortages every summer.|Water is very expensive.|There are too many people in houses.|'many Indian cities face water shortages every summer.'
            How much water can you save by turning off the tap while brushing?|Up to six litres each time|30 litres a day|One bucket|'This alone can save up to six litres...'
            What can you do with water from washing vegetables?|Water your plants|Wash the car|Use it for cooking|'Use the water from washing vegetables to water your plants.'
            When should you run the washing machine?|Only when it's full|Every morning|Only on Sundays|'Run the washing machine only when it is full.'
            What is the writer's last piece of advice?|Teach children why water is important.|Buy a new washing machine.|Stop taking showers.|'teach children why water is important.'
        """),
        A1Text("job-advert", "Job Advert: Café Assistant", "Advert", PROFESSIONAL, """
            SUNRISE CAFÉ IS HIRING!
            We are looking for a friendly and hard-working café assistant to join our team in Banjara Hills.
            Duties: serving customers, making tea and coffee, cleaning tables and helping in the kitchen.
            Hours: part-time, 25 hours a week, including some evenings and weekends.
            Pay: 15,000 rupees a month, plus tips. Free lunch on every working day.
            You must: be 18 or older, speak basic English and Telugu, and be able to work on your feet for long periods.
            Experience is useful but not necessary. We will give full training.
            To apply, send a short message about yourself and a photo to our email, or come to the café between 3 pm and 5 pm on any weekday.
        """, """
            Where is the café?|Banjara Hills|Jubilee Hills|The text doesn't say.|'to join our team in Banjara Hills.'
            How many hours a week is the job?|25|15|40|'part-time, 25 hours a week.'
            What do workers get every working day?|Free lunch|Free transport|Free coffee to take home|'Free lunch on every working day.'
            Do you need experience?|No, training will be given.|Yes, at least one year.|Yes, in a hotel.|'Experience is useful but not necessary.'
            When can you visit the café to apply?|Between 3 pm and 5 pm on weekdays|Any time at the weekend|Only in the morning|'come to the café between 3 pm and 5 pm on any weekday.'
        """),
    )
}
