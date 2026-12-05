package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** A2 reading texts, part 3. */
internal object A2Texts3 {
    val all = listOf(
        A1Text("doctor-visit", "A Visit to the Doctor", "Personal story", EVERYDAY, """
            Last week I woke up with a terrible headache and a sore throat. I also felt very hot, so I took my temperature. It was 39 degrees.
            I called the clinic near my house and asked for an appointment. The receptionist said that the doctor could see me at four o'clock.
            Dr Fernandes was very kind. She looked at my throat, listened to my chest and asked me some questions. "How long have you felt like this?" she asked. "Since this morning," I answered.
            She said that I had a throat infection and gave me a prescription for some medicine. "Take one tablet three times a day after meals, and drink a lot of water," she said. "You should stay at home and rest for three days."
            I bought the medicine at the pharmacy next to the clinic. After two days I felt much better, and by the weekend I was back at work.
        """, """
            What was the writer's temperature?|39 degrees|37 degrees|40 degrees|'It was 39 degrees.'
            When could the doctor see the writer?|At four o'clock|The next morning|Immediately|'the doctor could see me at four o'clock.'
            What was the problem?|A throat infection|A broken arm|A stomach problem|'I had a throat infection.'
            How often should the writer take the tablets?|Three times a day after meals|Once a day before breakfast|Every hour|'one tablet three times a day after meals.'
            When did the writer go back to work?|By the weekend|The next day|After two weeks|'by the weekend I was back at work.'
        """),
        A1Text("cooking-class", "Learning to Cook", "Personal story", EVERYDAY, """
            When I moved to Bengaluru for university, I couldn't cook at all. For the first month I ate instant noodles and ordered food online almost every day. I spent too much money, and I didn't feel healthy.
            Then my roommate, Farhan, offered to teach me. He had learned from his mother and was a fantastic cook.
            We started with simple things: rice, dal and an omelette. My first dal was too salty, and I burned the rice twice. Farhan just laughed and said, "Everyone burns the rice at first."
            Slowly I got better. After three months I could make chapatis, vegetable curry and even biryani. I started cooking for friends at the weekend.
            Now I cook five days a week. I save about 3,000 rupees a month, and I feel much healthier. My mother couldn't believe it when I cooked dinner for the family last Diwali.
        """, """
            What did the writer eat in the first month?|Instant noodles and food ordered online|Food from the university canteen|Home-cooked meals|'I ate instant noodles and ordered food online.'
            Who taught the writer to cook?|The roommate|The writer's mother|A cooking teacher|'my roommate, Farhan, offered to teach me.'
            What went wrong at first?|The dal was too salty and the rice burned.|The writer cut a finger.|Farhan got angry.|'My first dal was too salty, and I burned the rice twice.'
            How much money does the writer save now?|About 3,000 rupees a month|About 300 rupees a month|About 30,000 rupees a month|'I save about 3,000 rupees a month.'
            How did the writer's mother react?|She couldn't believe it.|She was angry.|She wasn't surprised.|'My mother couldn't believe it.'
        """),
        A1Text("smart-city", "Life in a Smart City", "Article", SCIENCE, """
            A 'smart city' uses technology to make life easier and safer for the people who live there. Many countries, including India, are now building smart cities.
            In a smart city, traffic lights can change automatically when there are a lot of cars, so traffic moves more quickly. Bus stops have electronic screens that show exactly when the next bus will arrive.
            Street lights turn on only when people are walking nearby, which saves electricity. Rubbish bins send a message when they are full, so the workers only empty the bins that need it.
            Many services are online, too. People can pay their water bills, report a broken road or book a doctor's appointment on their phones.
            However, not everyone likes the idea. Some people worry about cameras watching them all the time. Others say that the money should be spent on basic things first, like clean water and good schools.
        """, """
            What is a smart city?|A city that uses technology to make life easier and safer|A city with lots of universities|A city without cars|'uses technology to make life easier and safer.'
            What do the electronic screens at bus stops show?|When the next bus will arrive|The weather|Adverts|'show exactly when the next bus will arrive.'
            How do street lights save electricity?|They turn on only when people are nearby.|They are always off.|They use solar power.|'turn on only when people are walking nearby.'
            What do rubbish bins do?|Send a message when they are full|Clean themselves|Sort the rubbish|'Rubbish bins send a message when they are full.'
            What worry do some people have?|Cameras watching them all the time|Too many trees|Slow internet|'Some people worry about cameras watching them all the time.'
        """),
        A1Text("birthday-surprise", "The Surprise Party", "Short story", STORYTELLING, """
            It was Anjali's thirtieth birthday, but she thought that everyone had forgotten. Her husband, Dev, left for work early without saying anything, and her phone was quiet all morning.
            In the afternoon Dev called. "Can you meet me at the Italian restaurant at eight?" he asked. "I want to talk to you about something." Anjali was a little worried. What did he want to talk about?
            She arrived at the restaurant at eight o'clock exactly. It was very dark inside. "Hello?" she said. Suddenly the lights came on and thirty people shouted, "Surprise!"
            All her friends and family were there, even her best friend from school, who now lived in Singapore. Dev had planned everything for two months.
            Anjali was so happy that she started to cry. "I thought you had all forgotten!" she said. Dev laughed. "That was the plan," he said.
        """, """
            Why did Anjali think everyone had forgotten?|Nobody said anything and her phone was quiet.|Dev told her he was busy.|Her friends were all away.|Dev left without saying anything and her phone was quiet.
            How did Anjali feel when Dev called?|A little worried|Very angry|Bored|'Anjali was a little worried.'
            What happened when the lights came on?|Thirty people shouted 'Surprise!'|Dev gave her a present.|The waiter brought a cake.|'thirty people shouted, Surprise!'
            Who came from Singapore?|Her best friend from school|Her brother|Dev's parents|'her best friend from school, who now lived in Singapore.'
            How long did Dev plan the party?|Two months|Two weeks|One day|'Dev had planned everything for two months.'
        """),
        A1Text("hotel-review", "A Hotel Review", "Online review", EVERYDAY, """
            Sea View Hotel, Goa — ★★★☆☆
            We stayed here for four nights in October. The location is excellent: the beach is only two minutes away on foot, and there are lots of restaurants nearby.
            Our room was large and clean, and the bed was very comfortable. However, the 'sea view' was disappointing. We could only see a small piece of the sea between two buildings.
            The staff were friendly and helpful, especially Joseph at reception, who gave us great tips about places to visit.
            Breakfast was the weakest part. There wasn't much choice, and the coffee was cold on two mornings. Also, the Wi-Fi only worked in the lobby, not in the rooms.
            Overall, this hotel is good value for money if you want to spend most of your time on the beach. Don't expect luxury, and don't pay extra for a sea view room!
        """, """
            What is the best thing about the hotel's location?|It's very close to the beach.|It's next to the airport.|It's in a quiet village.|'the beach is only two minutes away on foot.'
            Why was the 'sea view' disappointing?|They could only see a small piece of the sea.|The sea was dirty.|The window was broken.|'We could only see a small piece of the sea between two buildings.'
            What did Joseph do?|Gave them tips about places to visit|Cooked breakfast|Carried their bags|'gave us great tips about places to visit.'
            What was the problem with the Wi-Fi?|It only worked in the lobby.|It was too expensive.|There was no Wi-Fi at all.|'the Wi-Fi only worked in the lobby, not in the rooms.'
            Who would the writer recommend the hotel to?|People who want to spend most of their time on the beach|People who want luxury|Business travellers|'good value for money if you want to spend most of your time on the beach.'
        """),
        A1Text("first-salary", "What I Did with My First Salary", "Personal story", SOCIAL, """
            I'll never forget the day I got my first salary. I had worked as a junior accountant for one month, and on the last day of the month my phone showed the message: 'Salary credited: 22,000 rupees.'
            I had made lots of plans. I wanted to buy new headphones, take my friends out for dinner and buy a new pair of shoes.
            But on the way home I thought about my parents. For twenty-two years they had paid for everything: my school, my college, my clothes and my food. They never complained.
            So I changed my plan. I bought a saree for my mother and a watch for my father. I gave the rest of the money to my mother to help with the household bills.
            My mother cried, and my father, who rarely shows his feelings, hugged me. The headphones could wait until the next month.
        """, """
            What was the writer's first job?|Junior accountant|Teacher|Shop assistant|'I had worked as a junior accountant for one month.'
            What did the writer originally plan to buy?|Headphones and shoes|A car|A new phone|'buy new headphones... and buy a new pair of shoes.'
            Why did the writer change the plan?|They thought about everything their parents had done.|The salary was smaller than expected.|Friends were busy.|'I thought about my parents...'
            What did the writer buy for their father?|A watch|A shirt|Headphones|'a watch for my father.'
            How did the father react?|He hugged the writer.|He said nothing.|He gave the money back.|'my father, who rarely shows his feelings, hugged me.'
        """),
        A1Text("recycling", "Recycling: A Simple Guide", "Informational leaflet", SCIENCE, """
            Our city produces more than 5,000 tonnes of rubbish every day. Much of it could be recycled. Here's how you can help.
            Separate your rubbish into three bins: green for wet waste, blue for dry waste and red for dangerous waste.
            Wet waste: food, fruit and vegetable peels, tea leaves and garden waste. This can become compost for plants.
            Dry waste: paper, cardboard, plastic bottles, glass and metal cans. Please wash bottles and cans before you put them in the bin.
            Dangerous waste: batteries, old medicines, broken bulbs and paint. Never put these in the other bins, because they can harm people and animals.
            Rubbish collection: Wet waste is collected every day. Dry waste is collected on Wednesdays and Saturdays. For dangerous waste, take it to the collection centre on Park Road on the first Sunday of every month.
        """, """
            How much rubbish does the city produce every day?|More than 5,000 tonnes|500 tonnes|50,000 tonnes|'more than 5,000 tonnes of rubbish every day.'
            Which bin should you use for tea leaves?|Green|Blue|Red|Tea leaves are wet waste, which goes in the green bin.
            What should you do before putting bottles in the bin?|Wash them|Break them|Remove the labels|'Please wash bottles and cans...'
            Why shouldn't you put batteries in the other bins?|They can harm people and animals.|They are too heavy.|They can be sold.|'they can harm people and animals.'
            When is dry waste collected?|On Wednesdays and Saturdays|Every day|On the first Sunday of the month|'Dry waste is collected on Wednesdays and Saturdays.'
        """),
        A1Text("exam-stress", "How to Deal with Exam Stress", "Advice article", SCIENCE, """
            Do you feel nervous before exams? You're not alone. Most students feel some stress, and a little stress can actually help you concentrate. But too much stress makes it hard to study and sleep.
            Start early. Make a study timetable a few weeks before the exams, and divide your subjects into small parts. Studying for one hour every day is better than studying all night before the exam.
            Take breaks. After every 45 minutes of study, stop for ten minutes. Walk around, drink some water or stretch.
            Sleep well. Your brain needs sleep to remember what you have learned. Try to sleep for seven to eight hours.
            Eat healthy food and avoid too much coffee or energy drinks. They may keep you awake, but they can also make you feel more anxious.
            Finally, talk to someone. If you feel very worried, speak to a friend, a parent or a teacher. Sharing your feelings really helps.
        """, """
            What does the writer say about a little stress?|It can help you concentrate.|It is always bad.|It makes you sleep better.|'a little stress can actually help you concentrate.'
            What is better than studying all night before the exam?|Studying for one hour every day|Not studying at all|Studying with music|'Studying for one hour every day is better...'
            How often should you take a break?|After every 45 minutes|After every three hours|Once a day|'After every 45 minutes of study, stop for ten minutes.'
            Why is sleep important?|Your brain needs it to remember what you've learned.|It makes you taller.|It helps you eat less.|'Your brain needs sleep to remember what you have learned.'
            What can energy drinks do?|Make you feel more anxious|Help you remember more|Help you sleep|'they can also make you feel more anxious.'
        """),
        A1Text("neighbour", "My Noisy Neighbour", "Personal story", SOCIAL, """
            When I moved into my new flat, everything seemed perfect. It was bright, quiet and close to my office. Then, after a week, the music started.
            Every night, from about ten o'clock until one in the morning, loud music came from the flat above mine. I couldn't sleep, and I was tired at work.
            At first I didn't want to cause trouble. I put cotton in my ears, but it didn't help. After two weeks, I decided to speak to my neighbour.
            I knocked on his door, feeling nervous. A young man opened it. I explained the problem politely. To my surprise, he was very embarrassed. "I'm so sorry," he said. "I work night shifts, so I didn't realise it was a problem. I'll use headphones from now on."
            He kept his promise. Now we're friends, and sometimes we cook dinner together on Sundays.
        """, """
            What was perfect about the flat at first?|It was bright, quiet and close to the office.|It was cheap and big.|It had a garden.|'It was bright, quiet and close to my office.'
            What time did the music usually stop?|Around one in the morning|At ten o'clock|At midnight|'from about ten o'clock until one in the morning.'
            What did the writer try first?|Putting cotton in their ears|Calling the police|Moving to another room|'I put cotton in my ears.'
            Why didn't the neighbour realise it was a problem?|He works night shifts.|He is deaf.|He was never at home.|'I work night shifts, so I didn't realise...'
            What is the relationship between them now?|They are friends.|They don't speak.|They are still angry.|'Now we're friends.'
        """),
        A1Text("cricket-match", "A Day at the Cricket", "Personal story", SOCIAL, """
            Last Sunday my uncle took me to see India play Australia at the stadium in Hyderabad. It was the first time I had watched a match live.
            We left home at nine in the morning because the match started at one-thirty and the traffic near the stadium is always terrible. Even so, we only just arrived in time.
            The atmosphere was amazing. Fifty thousand people were singing, shouting and waving flags. Every time an Indian player hit a six, the whole stadium jumped up.
            Australia batted first and scored 290 runs. During the break we bought some cold drinks and snacks, which were very expensive.
            India needed 291 runs to win. It was very close at the end, but India won with only three balls left. My voice was gone from all the shouting, but I didn't care. It was one of the best days of my life.
        """, """
            Who took the writer to the match?|An uncle|A friend|A father|'my uncle took me to see India play Australia.'
            Why did they leave home so early?|Because of the traffic|To buy tickets|To meet the players|'the traffic near the stadium is always terrible.'
            How many people were in the stadium?|Fifty thousand|Five thousand|Five hundred thousand|'Fifty thousand people were singing...'
            How many runs did India need to win?|291|290|300|'India needed 291 runs to win.'
            Why did the writer lose their voice?|From all the shouting|Because of a cold|From singing at home|'My voice was gone from all the shouting.'
        """),
    )
}
