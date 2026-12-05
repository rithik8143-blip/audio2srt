package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** A2 examination reading passages (never used in lessons): one per mock exam. */
internal object A2ExamReadings {
    val all = listOf(
        A1Text("night-market", "The Night Market", "Article", EVERYDAY, """
            Every Friday evening, the car park behind the bus station becomes a night market. From six until midnight, more than a hundred stalls sell food, clothes, toys and handmade jewellery.
            The market started three years ago with only twenty sellers. It became popular because it's cooler in the evening and families can shop after work.
            The food stalls are the busiest. You can try dishes from all over India, and most cost less than eighty rupees.
            However, some people living nearby are unhappy. They say the music is too loud and there isn't enough parking. The town council is now planning to move the market to the sports ground next year.
        """, """
            When is the night market?|Every Friday evening|Every day|Every Sunday morning|'Every Friday evening...'
            How many sellers were there at the start?|Twenty|A hundred|Eighty|'with only twenty sellers'.
            Why did the market become popular?|It's cooler and families can shop after work.|Everything is free.|It's near the beach.|Two reasons are given.
            What do some neighbours complain about?|Loud music and parking|Expensive food|Dirty streets|'the music is too loud and there isn't enough parking'.
            What is the council planning?|To move the market|To close the market|To make it bigger in the same place|'move the market to the sports ground'.
        """),
        A1Text("new-colleague", "Email to a New Colleague", "Email", PROFESSIONAL, """
            Hi Sameer,
            Welcome to the team! I'm Priya, and I'll be your mentor for your first month.
            On Monday, please come to reception at nine thirty, not nine, because the manager has a meeting first. I'll meet you there and show you your desk.
            In the morning you'll have IT training, so you can set up your email and laptop. After lunch, we'll have a short team meeting where you can introduce yourself.
            Please bring a photo for your ID card. The canteen is on the ground floor, and lunch costs about sixty rupees.
            If you have any questions before Monday, just call me.
            See you soon,
            Priya
        """, """
            What is Priya's role?|Sameer's mentor|Sameer's manager|The receptionist|'I'll be your mentor'.
            What time should Sameer arrive?|9:30|9:00|10:00|'come to reception at nine thirty'.
            Why should he come later than nine?|The manager has a meeting first.|The office opens late.|Priya is busy.|'because the manager has a meeting first'.
            What will happen after lunch?|A team meeting|IT training|An ID photo|'After lunch, we'll have a short team meeting'.
            What should Sameer bring?|A photo|His laptop|Lunch|'Please bring a photo for your ID card.'
        """),
        A1Text("lost-phone", "The Lost Phone", "Short story", STORYTELLING, """
            Arjun was on the metro, reading a book, when he noticed a phone on the seat next to him. The woman who had been sitting there had just got off.
            He jumped up, but the doors closed before he could reach them. At the next station, he went to the information desk and explained what had happened.
            While he was talking to the officer, the phone rang. It was the owner, calling from her friend's phone. She was very worried because her train ticket and photos were on it.
            They agreed to meet at the station where she had got off. Twenty minutes later, Arjun gave her the phone. She was so grateful that she bought him a coffee and a cake.
        """, """
            Where did Arjun find the phone?|On a metro seat|In a café|At the station|'he noticed a phone on the seat next to him'.
            Why couldn't he return it immediately?|The doors closed.|The woman ran away.|He was reading.|'the doors closed before he could reach them'.
            Who called the phone?|The owner|The officer|Arjun's friend|'It was the owner'.
            Why was the owner worried?|Her ticket and photos were on it.|It was very expensive.|It was a gift.|'her train ticket and photos were on it'.
            How did the woman thank Arjun?|She bought him a coffee and a cake.|She gave him money.|She sent him a gift.|'she bought him a coffee and a cake'.
        """),
        A1Text("pool-rules", "Swimming Pool Rules", "Notice", EVERYDAY, """
            GREEN PARK SWIMMING POOL — RULES
            Opening hours: 6 am to 9 pm, Tuesday to Sunday. The pool is closed on Mondays for cleaning.
            Everyone must take a shower before entering the pool. Swimming caps are compulsory and can be bought at reception for fifty rupees.
            Children under ten must be with an adult in the water. Children under five are not allowed in the main pool but can use the small pool.
            No food or glass bottles are allowed near the pool. Please do not run, as the floor is wet.
            Lessons for beginners take place on Saturday and Sunday mornings. Book at reception.
        """, """
            When is the pool closed?|On Mondays|On Sundays|Every evening|'The pool is closed on Mondays'.
            What must everyone do before swimming?|Take a shower|Pay fifty rupees|Book a lesson|'Everyone must take a shower'.
            Where can children under five swim?|In the small pool|In the main pool with an adult|Nowhere|'can use the small pool'.
            Why shouldn't people run?|The floor is wet.|It's noisy.|Children are swimming.|'as the floor is wet'.
            When are beginners' lessons?|Weekend mornings|Every evening|Monday mornings|'on Saturday and Sunday mornings'.
        """),
        A1Text("solar-village", "A Village with Solar Power", "Article", SCIENCE, """
            In 2014, the village of Dharnai in Bihar had electricity for only a few hours a day. Students studied by the light of kerosene lamps, and shops closed when it got dark.
            That year, an environmental group helped the village build a small solar power plant. Solar panels provided electricity to homes, schools and shops day and night.
            The changes were big. Children could study in the evenings, and women felt safer because the streets had lights. Some families started small businesses, like tailoring and mobile phone repairs.
            However, the villagers had to learn how to look after the panels and not use too many machines at once. A few years later, the village was connected to the main electricity grid, and many families stopped using the solar plant because grid electricity was cheaper. Today experts use Dharnai's story to show that local projects need a long-term plan.
        """, """
            What was the problem in 2014?|There was electricity for only a few hours a day.|There was no school.|The village had no shops.|'had electricity for only a few hours a day'.
            Who helped build the solar plant?|An environmental group|The students|A big company|'an environmental group helped'.
            Why did women feel safer?|The streets had lights.|There were more police.|They worked at home.|'because the streets had lights'.
            What did villagers have to learn?|How to look after the panels|How to build roads|How to repair phones|'how to look after the panels'.
            What happened after the village was connected to the main grid?|Many families stopped using the solar plant.|The solar plant became bigger.|The village lost electricity.|'many families stopped using the solar plant because grid electricity was cheaper'.
        """),
        A1Text("cooking-class-ad", "Weekend Cooking Classes", "Advert", EVERYDAY, """
            LEARN TO COOK WITH CHEF MEERA!
            Do you want to make delicious meals at home? Join our weekend cooking classes for beginners.
            Each class is three hours long and is held on Saturday or Sunday, from ten to one. You'll cook three dishes and eat them for lunch!
            Month 1: South Indian breakfasts. Month 2: North Indian curries. Month 3: Healthy salads and soups.
            Price: 1,200 rupees per class, or 4,000 rupees for four classes. All ingredients are included. Please bring an apron.
            Classes are small, with a maximum of eight people, so book early. Call 98480 77788 or visit our website.
        """, """
            Who are the classes for?|Beginners|Professional chefs|Children only|'for beginners'.
            How long is each class?|Three hours|One hour|All day|'Each class is three hours long'.
            What do students do at the end of the class?|Eat what they cooked|Take an exam|Clean the kitchen|'eat them for lunch'.
            How much do four classes cost?|4,000 rupees|1,200 rupees|4,800 rupees|'4,000 rupees for four classes'.
            Why should people book early?|The classes are small.|The price will go up.|The chef is leaving.|'maximum of eight people, so book early'.
        """),
        A1Text("first-marathon", "My First Marathon", "Personal story", SOCIAL, """
            A year ago, I couldn't run for more than five minutes. Last Sunday, I finished my first half marathon: twenty-one kilometres.
            It started when my doctor said my blood pressure was too high. I decided to start walking every morning. After two months, I began running a little, then a little more.
            I joined a running group in the park. The other runners were very encouraging, and we trained together three times a week.
            On the day of the race, I was very nervous. The last five kilometres were extremely hard, and I almost stopped. But my friends from the group were cheering at the side of the road.
            I finished in two hours and twenty minutes. I wasn't fast, but I was the happiest person there.
        """, """
            Why did the writer start exercising?|Their blood pressure was too high.|A friend asked them.|They wanted to win a race.|'my doctor said my blood pressure was too high'.
            What did the writer do first?|Walked every morning|Ran five kilometres|Joined a gym|'I decided to start walking every morning.'
            How often did the group train?|Three times a week|Every day|Once a week|'three times a week'.
            What helped in the last five kilometres?|Friends cheering|Music|Drinking water|'my friends from the group were cheering'.
            How did the writer feel at the end?|Very happy|Disappointed|Angry|'the happiest person there'.
        """),
        A1Text("library-change", "Changes at the Library", "Notice", EVERYDAY, """
            CITY LIBRARY — IMPORTANT CHANGES FROM 1 APRIL
            We are happy to announce that the library will be open on Sundays from 10 am to 2 pm. On weekdays, we will close at 8 pm instead of 7 pm.
            Members can now borrow up to six books at a time (before: four). The loan period will stay three weeks.
            A new study room with twenty desks and free Wi-Fi will open on the first floor. Please book a desk online. Each booking is for a maximum of three hours.
            The children's corner will be closed during April for painting.
            Thank you for your patience.
        """, """
            What is new on Sundays?|The library will be open.|The library will close early.|Books are free.|'will be open on Sundays'.
            What time will the library close on weekdays?|8 pm|7 pm|2 pm|'we will close at 8 pm instead of 7 pm'.
            How many books can members borrow now?|Six|Four|Three|'up to six books at a time'.
            How long can you book a desk for?|Up to three hours|All day|Three weeks|'a maximum of three hours'.
            What will happen to the children's corner?|It will be closed in April.|It will move upstairs.|It will be bigger.|'closed during April for painting'.
        """),
        A1Text("market-farmer", "From Farm to Phone", "Article", PROFESSIONAL, """
            Lakshmi Devi grows vegetables on a small farm near Warangal. For years, she sold everything to a trader who came to the village. He paid her very little, and she had no choice.
            Two years ago, her son set up a group on a messaging app for families in the nearby town. Every evening, Lakshmi sends photos of her fresh vegetables and their prices. Customers order, and her son delivers the next morning on his motorbike.
            Now she earns almost twice as much as before. Customers are happy too, because the vegetables are fresher and cheaper than in the shops.
            Lakshmi says the hardest part was learning to use a smartphone. "My grandchildren taught me," she laughs.
        """, """
            Who did Lakshmi sell to before?|A trader who came to the village|Supermarkets|Restaurants|'she sold everything to a trader'.
            How do customers order now?|Through a messaging app group|At a shop|By letter|'a group on a messaging app'.
            Who delivers the vegetables?|Her son|A delivery company|Lakshmi herself|'her son delivers... on his motorbike'.
            How much does she earn now?|Almost twice as much as before|The same as before|Less than before|'almost twice as much'.
            What was hardest for Lakshmi?|Learning to use a smartphone|Growing vegetables|Finding customers|'the hardest part was learning to use a smartphone'.
        """),
        A1Text("holiday-email", "A Holiday Email", "Email", SOCIAL, """
            Hi Ananya,
            Greetings from Darjeeling! We arrived on Tuesday after a long but beautiful train journey up the mountains.
            Our hotel is small and old, but it has an amazing view of the Kanchenjunga mountain. Yesterday we got up at four to watch the sunrise from Tiger Hill. It was freezing, but the view was worth it.
            Today we visited a tea garden and learned how tea is picked and dried. I bought some for you!
            The only problem is the weather: it's been foggy every afternoon, so we haven't seen much of the town.
            We're coming home on Saturday. I'll show you the photos.
            Love,
            Riya
        """, """
            How did Riya travel to Darjeeling?|By train|By plane|By car|'after a long but beautiful train journey'.
            What is special about the hotel?|Its view of the mountain|It's very new|It's very big|'an amazing view of the Kanchenjunga mountain'.
            Why did they get up at four?|To watch the sunrise|To catch a train|To visit a tea garden|'to watch the sunrise from Tiger Hill'.
            What has Riya bought for Ananya?|Tea|A photo|A jacket|'I bought some for you!' (tea).
            What is the problem with the weather?|It's foggy every afternoon.|It's very hot.|It rains every morning.|'it's been foggy every afternoon'.
        """),
        // Passages after the first 10 are used only by the stage examination (never by mock exams).
        A1Text("repair-cafe", "The Repair Café", "Article", SOCIAL, """
            Once a month, a community hall in Pune turns into a 'repair café'. People bring broken things from home, and volunteers try to fix them for free.
            On a typical Saturday, you can see a retired engineer repairing a fan, a college student fixing a laptop and a tailor sewing torn school bags. Visitors wait with a cup of tea and often learn how to do the repair themselves.
            The idea started in the Netherlands, and there are now repair cafés in many countries. The organisers in Pune say they want to reduce waste. "Many things go into the rubbish because one small part is broken," says one volunteer. "Usually it takes ten minutes to fix them."
            Last year the café repaired more than two thousand items. Not everything can be saved, but even then, the volunteers explain what went wrong, so people can choose a better product next time.
        """, """
            How often does the repair café open?|Once a month|Every Saturday|Every day|'Once a month...'
            How much do people pay for repairs?|Nothing|A small fee|The cost of the parts|'volunteers try to fix them for free'.
            What do visitors often do while they wait?|Learn how to do the repair|Buy new things|Go home|'often learn how to do the repair themselves'.
            Why did the organisers start the café?|To reduce waste|To make money|To sell tea|'they want to reduce waste'.
            What happens if something can't be repaired?|The volunteers explain what went wrong.|They give a new one.|They keep it.|'the volunteers explain what went wrong'.
        """),
        A1Text("night-shift", "Working Nights", "Personal story", PROFESSIONAL, """
            For the last two years, I've worked night shifts as a nurse in a big hospital in Hyderabad. My shift starts at eight in the evening and finishes at eight in the morning.
            At first it was very difficult. I couldn't sleep during the day because of the noise from the street, and I felt tired all the time. I also missed family dinners and my friends' weekend plans.
            Slowly, I found ways to manage. I bought thick curtains and earplugs, and I always sleep at the same time, from ten until five. I eat a proper meal before work instead of snacks during the night.
            There are good things too. The hospital is calmer at night, and I have more time to talk to patients. Next year, I'm going to move to day shifts, but I'll miss the quiet hours.
        """, """
            How long has the writer worked night shifts?|Two years|Two months|Eight years|'For the last two years...'
            Why couldn't the writer sleep at first?|Noise from the street|Too much work|Hot weather|'because of the noise from the street'.
            What did the writer buy?|Thick curtains and earplugs|A new bed|Sleeping tablets|'I bought thick curtains and earplugs'.
            What is good about night shifts, according to the writer?|More time to talk to patients|Higher pay|Fewer patients|'I have more time to talk to patients'.
            What is the writer going to do next year?|Move to day shifts|Leave the hospital|Become a doctor|'I'm going to move to day shifts'.
        """),
        A1Text("bus-notice", "Changes to Bus Route 42", "Notice", EVERYDAY, """
            CITY TRANSPORT — CHANGES TO ROUTE 42 FROM 1 MARCH
            Because of road repairs on Station Road, Route 42 buses will not stop at the Railway Station or the Old Market for about three months.
            Instead, buses will go along Lake Road. There will be two new stops: Lake Road Park and the Public Library. Passengers for the railway station should get off at the Public Library and walk for about five minutes.
            Buses will run every fifteen minutes from 6 am to 10 pm, not every ten minutes as before. The first bus on Sundays will leave at 7 am.
            Fares will not change. Monthly passes can still be used on all city routes.
            We are sorry for any problems this may cause. For more information, call 1800 42 4242 or ask at any bus station.
        """, """
            Why is Route 42 changing?|Road repairs on Station Road|A new bus station|Fewer passengers|'Because of road repairs on Station Road'.
            Where should railway passengers get off now?|At the Public Library|At Lake Road Park|At the Old Market|'should get off at the Public Library'.
            How often will the buses run?|Every fifteen minutes|Every ten minutes|Every hour|'every fifteen minutes... not every ten minutes as before'.
            What will happen to fares?|They will stay the same.|They will go up.|They will go down.|'Fares will not change.'
            How long will the changes probably last?|About three months|Three weeks|One year|'for about three months'.
        """),
        A1Text("cousin-message", "A Message from a Cousin", "Email", SOCIAL, """
            Hi Rahul,
            How are you? I've got some exciting news. I've passed my driving test! I failed the first time last month because I was too nervous, but this time I felt much calmer.
            My dad says I can use his car at weekends if I'm careful and pay for the petrol. So I'm planning a trip to the beach with some friends next Sunday. It's only an hour from here.
            Would you like to come? We're going to leave at seven to avoid the heat and come back before dark. Bring your swimming things and some snacks. My mum is making sandwiches for everyone!
            Let me know by Thursday, because I need to know how many people are coming.
            See you soon,
            Priya
        """, """
            What is Priya's news?|She has passed her driving test.|She has bought a car.|She has a new job.|'I've passed my driving test!'
            Why did she fail the first time?|She was too nervous.|She drove too fast.|She was late.|'because I was too nervous'.
            What must Priya do to use her dad's car?|Be careful and pay for the petrol|Wash the car|Drive only at night|'if I'm careful and pay for the petrol'.
            Why are they leaving at seven?|To avoid the heat|To see the sunrise|Because of traffic|'to avoid the heat'.
            Why does Priya need an answer by Thursday?|She needs to know how many people are coming.|Her dad needs the car.|The beach closes.|'I need to know how many people are coming'.
        """),
    )
}
