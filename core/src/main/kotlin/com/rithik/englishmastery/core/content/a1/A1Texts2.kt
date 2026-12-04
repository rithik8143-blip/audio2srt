package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.model.TopicCategory.*

internal object A1Texts2 {
    val all = listOf(
        A1Text("recipe-tea", "How to Make Masala Tea", "Recipe", EVERYDAY, """
            You need: one cup of water, one cup of milk, two teaspoons of tea, two teaspoons of sugar, a small piece of ginger and two cardamom pods.
            First, boil the water in a pan. Then add the ginger and the cardamom. Wait two minutes.
            Next, add the tea and the sugar. After one minute, add the milk.
            Let the tea boil again, then turn off the heat. Pour the tea into cups through a strainer. Serve it hot with biscuits.
        """, """
            What do you do first?|Boil the water.|Add the milk.|Add the tea and sugar.|'First, boil the water in a pan.'
            When do you add the milk?|After the tea and sugar|At the start|At the end, in the cup|'Next, add the tea and the sugar. After one minute, add the milk.'
            How much sugar do you need?|Two teaspoons|One cup|Two cups|'two teaspoons of sugar'
            How should you serve the tea?|Hot, with biscuits|Cold, with ice|With bread|'Serve it hot with biscuits.'
        """),
        A1Text("library", "Rules of the Town Library", "Notice", EVERYDAY, """
            WELCOME TO THE TOWN LIBRARY
            Opening hours: Monday to Saturday, 9 am to 7 pm. Sunday: closed.
            You can borrow four books for two weeks. Bring your library card every time.
            Please be quiet in the reading room. Turn off the sound on your phone.
            Food is not allowed, but you can drink water.
            Children's books are on the ground floor. Computers are on the first floor, and you can use them for one hour a day.
        """, """
            How many books can you borrow?|Four|Two|Ten|'You can borrow four books for two weeks.'
            What must you bring every time?|Your library card|A pen|Your phone|'Bring your library card every time.'
            Which of these is allowed?|Drinking water|Eating food|Talking loudly in the reading room|'Food is not allowed, but you can drink water.'
            Where are the computers?|On the first floor|On the ground floor|In the reading room|'Computers are on the first floor.'
        """),
        A1Text("postcard", "A Postcard from Goa", "Postcard", SOCIAL, """
            Dear Amma and Appa,
            Greetings from Goa! The weather is hot and sunny. Our hotel is small but very clean, and it is only five minutes from the beach.
            Every morning, we swim in the sea. Yesterday, we visited an old church and a spice farm. The food is great — I eat fish every day!
            We come home on Friday. The train arrives at six in the evening.
            Love,
            Lakshmi
        """, """
            Where is Lakshmi?|In Goa|At home|In a spice shop|'Greetings from Goa!'
            What is the hotel like?|Small but very clean|Big and old|Far from the beach|'Our hotel is small but very clean.'
            What did they do yesterday?|Visited a church and a spice farm|Swam all day|Went shopping|'Yesterday, we visited an old church and a spice farm.'
            When does Lakshmi come home?|On Friday|Tomorrow|On Sunday|'We come home on Friday.'
        """),
        A1Text("diary", "Neha's Diary", "Diary", STORYTELLING, """
            Monday, 3 March
            Today was my first day at my new job! I was very nervous this morning. I didn't eat breakfast.
            My new office is big and modern. My manager, Mrs Shah, showed me my desk and introduced me to the team. Everyone was kind.
            At lunch, I ate with two colleagues, Vikram and Pooja. Pooja lives near my house, so we can go to work together.
            I'm tired now, but I'm happy. I think I will like this job.
        """, """
            Why was Neha nervous?|It was her first day at a new job.|She was late.|She lost her bag.|'Today was my first day at my new job! I was very nervous.'
            Who is Mrs Shah?|Neha's manager|Neha's neighbour|A colleague from lunch|'My manager, Mrs Shah...'
            Why can Neha and Pooja go to work together?|Pooja lives near Neha's house.|They have the same car.|Pooja is her sister.|'Pooja lives near my house, so we can go to work together.'
            How does Neha feel at the end of the day?|Tired but happy|Sad|Angry|'I'm tired now, but I'm happy.'
        """),
        A1Text("sports-club", "Join Our Cricket Club!", "Advert", SOCIAL, """
            JOIN THE SUNDAY CRICKET CLUB!
            Do you like cricket? Do you want to make new friends? Come and play with us!
            We play every Sunday morning from 7 am to 10 am at Gandhi Park.
            Everyone is welcome — men and women, beginners and good players. You don't need your own bat. We have bats and balls.
            It costs 200 rupees a month.
            For more information, send a message to Imran on 99887 76655.
        """, """
            When does the club play?|Every Sunday morning|Every evening|On Saturdays|'every Sunday morning from 7 am to 10 am'
            Who can join?|Everyone, including beginners|Only good players|Only men|'Everyone is welcome — men and women, beginners and good players.'
            Do you need your own bat?|No, the club has bats.|Yes, always.|Only for matches.|'You don't need your own bat. We have bats and balls.'
            How much does it cost?|200 rupees a month|200 rupees a week|It is free.|'It costs 200 rupees a month.'
        """),
        A1Text("neighbour", "My Neighbour, Mrs Rao", "Description", SOCIAL, """
            Mrs Rao lives in the flat next to mine. She is seventy-two years old, but she is very active.
            Every morning at six, she walks in the park for one hour. Then she reads the newspaper on her balcony.
            She has two sons. They live in America, so she is often alone. But she has many friends in the building.
            On Sundays, she cooks sweets and gives them to the children. All the children love her.
        """, """
            How old is Mrs Rao?|Seventy-two|Sixty|Forty-two|'She is seventy-two years old.'
            What does she do every morning?|Walks in the park|Cooks sweets|Goes to work|'Every morning at six, she walks in the park.'
            Where do her sons live?|In America|In the same building|Next door|'They live in America.'
            Why do the children love her?|She gives them sweets.|She teaches them.|She plays cricket with them.|'she cooks sweets and gives them to the children'
        """),
        A1Text("directions", "How to Get to My House", "Message", EVERYDAY, """
            Hi Sam! Here are the directions to my house.
            Get off the bus at the stop called City Hospital. Cross the road and walk straight ahead for two minutes.
            Turn left at the bank. Walk past a school and a small park. My building is on the right, opposite a pharmacy.
            It's a white building with a blue gate. I live on the second floor, flat 204.
            Call me if you get lost!
        """, """
            Where should Sam get off the bus?|At City Hospital|At the bank|At the school|'Get off the bus at the stop called City Hospital.'
            Where should Sam turn left?|At the bank|At the park|At the pharmacy|'Turn left at the bank.'
            What is opposite the building?|A pharmacy|A school|A bank|'opposite a pharmacy'
            What colour is the gate?|Blue|White|Green|'a white building with a blue gate'
        """),
        A1Text("supermarket-ad", "Weekend Sale", "Advert", EVERYDAY, """
            FRESH MART — BIG WEEKEND SALE!
            Saturday and Sunday only.
            All fruit: 20% cheaper.
            Rice, 5 kg bags: buy one, get one free.
            Children's clothes: half price.
            Open 8 am to 10 pm. Free parking for customers.
            Spend more than 2,000 rupees and get a free shopping bag!
        """, """
            When is the sale?|Saturday and Sunday|All week|Only on Monday|'Saturday and Sunday only.'
            What is half price?|Children's clothes|Fruit|Rice|'Children's clothes: half price.'
            What do you get if you buy one bag of rice?|Another bag free|A free shopping bag|20% off fruit|'buy one, get one free'
            How can you get a free shopping bag?|Spend more than 2,000 rupees|Come before 8 am|Buy fruit|'Spend more than 2,000 rupees and get a free shopping bag!'
        """),
        A1Text("interview", "Meet a Firefighter", "Interview", PROFESSIONAL, """
            Q: What's your name and what do you do?
            A: My name is Joseph, and I'm a firefighter.
            Q: What time do you start work?
            A: It changes. Sometimes I work in the day, and sometimes I work at night. I work for twenty-four hours and then I have two days off.
            Q: Do you like your job?
            A: Yes, I love it. I help people, and every day is different. But it can be dangerous.
            Q: What do you do on your days off?
            A: I sleep a lot! And I play with my children.
        """, """
            What is Joseph's job?|Firefighter|Doctor|Police officer|'I'm a firefighter.'
            How long does he work at one time?|Twenty-four hours|Eight hours|Two days|'I work for twenty-four hours.'
            Why does he love his job?|He helps people and every day is different.|It is easy.|He works only in the day.|'I help people, and every day is different.'
            What does he do on his days off?|Sleeps and plays with his children|Works at another job|Goes to the gym|'I sleep a lot! And I play with my children.'
        """),
        A1Text("bike", "Riding to Work", "Opinion", DEBATE, """
            I ride my bicycle to work every day. It takes twenty-five minutes.
            I like riding a bike for three reasons. First, it is cheap. I don't buy petrol, and I don't pay for parking. Second, it is good exercise, so I don't need to go to the gym. Third, I don't sit in traffic jams.
            There is one problem: the rain. When it rains, I take the bus.
            I think more people in my city should ride bikes. The air will be cleaner and the roads will be quieter.
        """, """
            How long does the ride take?|Twenty-five minutes|Fifteen minutes|One hour|'It takes twenty-five minutes.'
            How many reasons does the writer give?|Three|Two|Five|'I like riding a bike for three reasons.'
            What does the writer do when it rains?|Takes the bus|Stays at home|Drives a car|'When it rains, I take the bus.'
            What is the writer's opinion?|More people should ride bikes.|Bikes are dangerous.|Buses are better than bikes.|'I think more people in my city should ride bikes.'
        """),
        A1Text("birthday", "A Surprise for Dad", "Short story", STORYTELLING, """
            It was Dad's fiftieth birthday on Friday. Mum, my sister and I planned a surprise.
            On Friday morning, Dad went to work as usual. We cleaned the house and put balloons in the living room. My sister made a big chocolate cake.
            We invited Dad's friends and our cousins. They arrived at seven and hid in the kitchen.
            At half past seven, Dad opened the door. Everyone shouted "Surprise!" Dad was so happy that he couldn't speak.
        """, """
            How old was Dad?|Fifty|Forty|Sixty|'It was Dad's fiftieth birthday.'
            Who made the cake?|The writer's sister|Mum|Dad's friends|'My sister made a big chocolate cake.'
            Where did the guests hide?|In the kitchen|In the garden|In the bedroom|'They arrived at seven and hid in the kitchen.'
            How did Dad feel?|Very happy|Angry|Tired|'Dad was so happy that he couldn't speak.'
        """),
        A1Text("course", "English Classes for Adults", "Advert", PROFESSIONAL, """
            LEARN ENGLISH — EVENING CLASSES FOR ADULTS
            Beginner classes: Monday and Wednesday, 6:30 pm to 8 pm.
            Elementary classes: Tuesday and Thursday, 6:30 pm to 8 pm.
            Small groups — only ten students in each class.
            The course is twelve weeks long and costs 4,500 rupees. Books are included.
            Not sure about your level? Come for a free test on Saturday morning.
            Classes start on 2 July.
        """, """
            When are the beginner classes?|Monday and Wednesday|Tuesday and Thursday|Saturday morning|'Beginner classes: Monday and Wednesday.'
            How many students are in each class?|Ten|Twelve|Twenty|'only ten students in each class'
            What is included in the price?|Books|Dinner|A free laptop|'Books are included.'
            What can you do on Saturday morning?|Take a free level test|Have your first class|Buy the books|'Come for a free test on Saturday morning.'
        """),
        A1Text("rainy-day", "A Rainy Day", "Short story", EVERYDAY, """
            It was raining all day on Sunday, so Asif and his little brother couldn't go outside.
            First, they played a board game. Asif won three times, and his brother was a little sad.
            Then they made paper boats. When the rain stopped for a few minutes, they put the boats in the water outside the house. The boats sailed down the street!
            In the evening, their mother made hot pakoras. They ate them by the window and watched the rain.
        """, """
            Why couldn't the boys go outside?|It was raining.|They were ill.|It was too late.|'It was raining all day on Sunday.'
            Why was the little brother sad?|Asif won the game three times.|His boat broke.|He didn't get any pakoras.|'Asif won three times, and his brother was a little sad.'
            What did they make?|Paper boats|A cake|A kite|'Then they made paper boats.'
            What did they eat in the evening?|Hot pakoras|Ice cream|Sandwiches|'their mother made hot pakoras'
        """),
        A1Text("phone-message", "A Message for Mr Verma", "Message", PROFESSIONAL, """
            Phone message
            For: Mr Verma
            From: Ms Pillai, ABC Computers
            Time: 11:20 am, Tuesday
            Message: Your new laptop is ready. You can collect it from the shop on Wednesday or Thursday between 10 am and 6 pm. Please bring your receipt. The shop is closed on Friday.
            Taken by: Geeta
        """, """
            Who is the message for?|Mr Verma|Ms Pillai|Geeta|'For: Mr Verma'
            What is ready?|A laptop|A phone|A printer|'Your new laptop is ready.'
            What must Mr Verma bring?|His receipt|Some money|His old laptop|'Please bring your receipt.'
            When is the shop closed?|On Friday|On Wednesday|On Tuesday|'The shop is closed on Friday.'
        """),
        A1Text("seasons", "Seasons in My Country", "Informational text", SCIENCE, """
            In my part of India, there are three main seasons.
            Summer is from March to June. It is very hot, often more than 40 degrees. People stay inside in the afternoon and drink a lot of water.
            The rainy season, or monsoon, is from June to September. It rains almost every day, and the fields become green.
            Winter is from November to February. It is cool and pleasant. This is the best time for visitors.
        """, """
            How many main seasons are there?|Three|Four|Two|'there are three main seasons'
            When is it very hot?|From March to June|From June to September|From November to February|'Summer is from March to June.'
            What happens in the monsoon?|It rains almost every day.|It snows.|It is very dry.|'It rains almost every day.'
            When is the best time for visitors?|Winter|Summer|The monsoon|'This is the best time for visitors.'
        """),
        A1Text("hotel-email", "Booking a Hotel Room", "Email", PROFESSIONAL, """
            Subject: Room booking
            Dear Sir or Madam,
            I would like to book a double room for two nights, from 18 to 20 October. We will arrive in the evening, at about eight o'clock.
            Does the room have air conditioning? And is breakfast included in the price?
            Also, is there a car park at the hotel?
            Thank you. I look forward to your reply.
            Yours faithfully,
            Manoj Reddy
        """, """
            How many nights does Manoj want?|Two|Three|One|'a double room for two nights'
            When will he arrive?|In the evening|In the morning|At lunchtime|'We will arrive in the evening, at about eight o'clock.'
            Which question does he NOT ask?|Is there a swimming pool?|Is breakfast included?|Is there a car park?|He asks about air conditioning, breakfast and a car park.
            Why is he writing?|To book a room|To complain about a room|To ask for a job|'I would like to book a double room.'
        """),
        A1Text("cooking", "Learning to Cook", "Blog post", EVERYDAY, """
            Last year I moved to a new city for work. I couldn't cook, so I ate in restaurants every day. It was expensive and not very healthy.
            Then my mother sent me a simple recipe book. I started with easy food: rice, dal and eggs. My first dal was terrible! But I didn't stop.
            Now I can cook ten different dishes. I cook dinner every evening and take lunch to work.
            I save a lot of money, and I feel healthier.
        """, """
            Why did the writer eat in restaurants?|He couldn't cook.|He loved restaurant food.|His kitchen was broken.|'I couldn't cook, so I ate in restaurants every day.'
            Who sent the recipe book?|His mother|A friend|His boss|'my mother sent me a simple recipe book'
            How was his first dal?|Terrible|Perfect|Too sweet|'My first dal was terrible!'
            What is better now?|He saves money and feels healthier.|He works in a restaurant.|He eats out more.|'I save a lot of money, and I feel healthier.'
        """),
        A1Text("zoo", "A Visit to the Zoo", "Short story", STORYTELLING, """
            Last Saturday, our class went to the zoo. We travelled there by school bus.
            First, we saw the elephants. They were very big, and one elephant sprayed water on our teacher! Everyone laughed.
            Then we saw the monkeys. They jumped from tree to tree and made a lot of noise.
            My favourite animal was the tiger. It was sleeping under a tree. It was beautiful but a little scary.
            We had lunch in the zoo garden and came back to school at three o'clock.
        """, """
            How did the class travel to the zoo?|By school bus|By train|On foot|'We travelled there by school bus.'
            Why did everyone laugh?|An elephant sprayed water on the teacher.|A monkey took a hat.|The tiger was sleeping.|'one elephant sprayed water on our teacher! Everyone laughed.'
            What was the tiger doing?|Sleeping under a tree|Eating|Swimming|'It was sleeping under a tree.'
            When did they come back to school?|At three o'clock|At one o'clock|In the evening|'came back to school at three o'clock'
        """),
        A1Text("clothes", "Shopping for a Jacket", "Dialogue", EVERYDAY, """
            Assistant: Hello. Can I help you?
            Ali: Yes, please. I'm looking for a warm jacket. I'm going to Shimla next week.
            Assistant: What size are you?
            Ali: Medium, I think.
            Assistant: This black jacket is very warm. It's 2,500 rupees.
            Ali: Hmm, that's a little expensive. Have you got anything cheaper?
            Assistant: Yes, this grey one is 1,800 rupees. Would you like to try it on?
            Ali: Yes, please. ... It's perfect. I'll take it.
        """, """
            Why does Ali need a warm jacket?|He is going to Shimla.|His old jacket is broken.|It is a present.|'I'm going to Shimla next week.'
            What size is Ali?|Medium|Small|Large|'Medium, I think.'
            Why doesn't Ali buy the black jacket?|It is expensive.|It is too small.|He doesn't like black.|'that's a little expensive'
            Which jacket does Ali buy?|The grey one|The black one|He doesn't buy one.|'this grey one is 1,800 rupees... I'll take it.'
        """),
        A1Text("festival", "Diwali at Our House", "Description", SOCIAL, """
            Diwali is my favourite festival. Before Diwali, we clean the whole house and buy new clothes.
            On the day, we decorate the house with small oil lamps and colourful rangoli at the door.
            In the evening, our relatives visit us. We give each other sweets and presents. The children light sparklers in the street.
            We eat a big dinner together. The house is full of light, food and laughter.
        """, """
            What does the family do before Diwali?|Clean the house and buy new clothes|Visit relatives in another city|Paint the house|'we clean the whole house and buy new clothes'
            What do they put at the door?|Colourful rangoli|Flowers|Balloons|'colourful rangoli at the door'
            Who visits in the evening?|Their relatives|Their teachers|Tourists|'In the evening, our relatives visit us.'
            How does the writer describe the house on Diwali?|Full of light, food and laughter|Quiet and dark|Cold and empty|'The house is full of light, food and laughter.'
        """),
        A1Text("first-job-tips", "Tips for Your First Job", "Advice", PROFESSIONAL, """
            Starting your first job? Here are five simple tips.
            1. Arrive on time, or a little early.
            2. Learn your colleagues' names. Write them in a notebook if necessary.
            3. Ask questions. Nobody knows everything on the first day.
            4. Don't use your phone in meetings.
            5. Say thank you when people help you.
            Remember, everyone was new once. Be friendly, work hard and you will do well.
        """, """
            Who is this text for?|People starting their first job|Managers|Students at school|'Starting your first job?'
            How many tips are there?|Five|Three|Ten|'Here are five simple tips.'
            What does the text say about questions?|Ask them; nobody knows everything on the first day.|Don't ask questions.|Only ask your manager.|'Ask questions. Nobody knows everything on the first day.'
            What should you not do in meetings?|Use your phone|Take notes|Say thank you|'Don't use your phone in meetings.'
        """),
        A1Text("moving-city", "A New City", "Personal story", STORYTELLING, """
            Six months ago, I moved from a small town to Mumbai. At first, I didn't like it. The city was very big and noisy, and the trains were always crowded. I didn't know anyone.
            Then I joined a dance class near my office. I met many people there, and now I have three good friends.
            On weekends, we explore the city together. We visit markets, museums and the sea.
            Now I really like Mumbai. It is still noisy, but it feels like home.
        """, """
            Where did the writer move from?|A small town|Another big city|A village by the sea|'I moved from a small town to Mumbai.'
            How did the writer feel at first?|Unhappy|Excited|Relaxed|'At first, I didn't like it.'
            Where did the writer meet new friends?|At a dance class|At the office|On the train|'I joined a dance class... I met many people there.'
            How does the writer feel about Mumbai now?|It feels like home.|It is too noisy to live in.|They want to leave.|'Now I really like Mumbai... it feels like home.'
        """),
    )
}
