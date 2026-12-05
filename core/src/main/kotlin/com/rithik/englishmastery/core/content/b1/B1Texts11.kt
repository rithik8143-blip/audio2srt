package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** B1 reading texts, part 11: practical texts — emails, notices, adverts, rules and reviews (question lines: question|correct|wrong|wrong|why). */
internal object B1Texts11 {
    val all = listOf(
        A1Text("complaint-email", "A Complaint About a Delivery", "Formal email", PROFESSIONAL, """
            Subject: Order 48213 — damaged item and late delivery
            Dear Customer Service Team,
            I am writing to complain about my recent order from your online store (order number 48213).
            On 3 March, I ordered a glass dining table, which your website promised would be delivered within five working days. However, it did not arrive until 17 March, nearly two weeks late. During this time, I contacted your helpline three times and was told each time that the table was "on its way". Nobody was able to give me a delivery date.
            When the table finally arrived, the delivery workers left it at the entrance to my building and refused to carry it upstairs, although the website clearly states that delivery includes "placing items in the room of your choice". When I opened the box, I discovered that the glass top had a long crack across one corner.
            I have attached photos of the damage and a copy of my receipt. As you can understand, I am very disappointed with both the product and the service.
            I would like you to collect the damaged table and either replace it with an undamaged one or give me a full refund of 18,500 rupees. I would also appreciate some compensation for the delay and the inconvenience.
            I look forward to your reply within seven days. If I do not hear from you by then, I will take the matter further.
            Yours faithfully,
            Ramesh Gupta
        """, """
            What did Ramesh order?|A glass dining table|A set of chairs|A glass cupboard|'I ordered a glass dining table.'
            How late was the delivery?|Nearly two weeks late|Five days late|One day late|'it did not arrive until 17 March, nearly two weeks late.'
            What happened when Ramesh called the helpline?|He was told the table was on its way, but got no date.|He was given a full refund.|Nobody answered.|'was told each time that the table was "on its way".'
            Why was he unhappy with the delivery workers?|They refused to carry the table upstairs.|They arrived at night.|They were rude to his family.|'refused to carry it upstairs.'
            What does Ramesh want the company to do?|Replace the table or give a full refund|Send him a different product|Pay for a new door|'either replace it with an undamaged one or give me a full refund.'
            What does 'take the matter further' suggest?|He will take stronger action if he gets no reply.|He will forget about the problem.|He will order another table.|He says this will happen if he does not hear back within seven days.
        """),
        A1Text("gym-rules", "Fitness Centre: Members' Rules", "Rules", EVERYDAY, """
            Welcome to Green Park Fitness Centre. To keep our gym safe, clean and pleasant for everyone, all members must follow these rules.
            Entry: Show your membership card at reception every time you visit. Cards cannot be shared. Guests may visit with a member up to twice a month for a fee of 200 rupees per visit.
            Clothing: Wear suitable sports clothes and clean indoor shoes at all times. Outdoor shoes are not allowed on the gym floor. Please bring a small towel to place on equipment.
            Equipment: Wipe down machines after use with the spray provided. Return weights to the racks when you have finished. At busy times (6–9 a.m. and 6–9 p.m.), you may use cardio machines such as treadmills for a maximum of 30 minutes.
            Safety: If you are new to the gym or unsure how to use a machine, ask a trainer for help. Free introduction sessions are available on Mondays and Thursdays and must be booked in advance. Do not lift heavy weights without someone to help you.
            Lockers: Lockers are for use only during your visit. Items left overnight will be removed. The centre is not responsible for valuables, so please don't bring expensive items.
            Phones: Phone calls are not permitted on the gym floor. Please use headphones if you listen to music.
            Classes: Yoga, Zumba and spinning classes are free for members, but places are limited. Book through our app up to 48 hours before the class. If you can't attend, cancel at least two hours before, so that someone else can take your place.
            Thank you for helping us keep Green Park a great place to train!
        """, """
            How often can a member bring a guest?|Up to twice a month|Once a week|Every day|'Guests may visit with a member up to twice a month.'
            What should members do after using a machine?|Wipe it down with the spray provided|Leave it for the staff to clean|Switch it off at the wall|'Wipe down machines after use with the spray provided.'
            What is the rule for treadmills at busy times?|A maximum of 30 minutes|A maximum of one hour|They cannot be used.|'you may use cardio machines… for a maximum of 30 minutes.'
            When are free introduction sessions available?|On Mondays and Thursdays|Every day|At weekends|'Free introduction sessions are available on Mondays and Thursdays.'
            What happens to items left in lockers overnight?|They will be removed.|They will be kept safe.|They will be thrown away immediately.|'Items left overnight will be removed.'
            Why should members cancel a class at least two hours before?|So someone else can take their place|To get their money back|Because the trainer needs to know|'so that someone else can take your place.'
        """),
        A1Text("job-advert", "Job Advertisement: Café Supervisor", "Advertisement", PROFESSIONAL, """
            BEANS & BOOKS CAFÉ, Koramangala, Bengaluru
            We are looking for a friendly and organised Café Supervisor to join our growing team.
            Beans & Books is a busy café and bookshop popular with students, writers and young professionals. We serve specialty coffee, fresh snacks and light meals, and we hold book readings and music evenings every weekend.
            About the job:
            You will be responsible for the daily running of the café, including opening and closing, managing a team of five staff, preparing weekly work schedules and ordering supplies. You will also serve customers during busy periods and help organise our weekend events.
            We are looking for someone who:
            • has at least two years' experience in a café, restaurant or hotel, including some experience of leading a team
            • can communicate confidently in English and Kannada (Hindi is an advantage)
            • stays calm under pressure and enjoys solving problems
            • is available to work weekends and some evenings
            Barista training is not essential — we will train the right person.
            What we offer:
            A salary of 28,000–32,000 rupees per month depending on experience, free meals during shifts, a 30 per cent discount on books, and opportunities for promotion as we open new branches next year.
            How to apply:
            Send your CV and a short cover letter explaining why you would like to work with us to jobs@beansandbooks.in by 15 June. Shortlisted candidates will be invited for an interview and a short practical task in the café.
        """, """
            What kind of place is Beans & Books?|A café and bookshop|A library|A hotel|'a busy café and bookshop.'
            Which is one of the supervisor's responsibilities?|Preparing weekly work schedules|Writing books|Teaching music|'preparing weekly work schedules and ordering supplies.'
            How much experience is required?|At least two years|At least five years|No experience|'has at least two years' experience.'
            Which language is an advantage but not required?|Hindi|English|Kannada|'(Hindi is an advantage).'
            What does the café say about barista training?|It is not essential because they will provide it.|Candidates must have a certificate.|It costs extra.|'Barista training is not essential — we will train the right person.'
            What will shortlisted candidates have to do?|Have an interview and do a practical task|Pay a fee|Work one week without pay|'invited for an interview and a short practical task in the café.'
        """),
        A1Text("flat-rental-email", "Looking for a Flatmate", "Informal email", EVERYDAY, """
            Hi Sanjay,
            Thanks for replying to my advert about the spare room in my flat! I'm happy to tell you more about it before you come to see it on Saturday.
            The flat is on the third floor of a building in Andheri East, about a ten-minute walk from the metro station. There's a lift, although it doesn't always work, so be ready for some stairs! There are two bedrooms, a living room, a small kitchen and one bathroom, which we would share.
            Your room would be the smaller one, but it gets lots of morning sunlight and has a built-in wardrobe, a bed and a desk. The rent is 14,000 rupees a month, plus your half of the electricity, internet and gas bills, which usually come to about 2,500 rupees each. I'd also need one month's rent as a deposit.
            A bit about me: I'm 27 and work as a graphic designer, mostly from home on Mondays and Fridays. I'm quiet and tidy, and I don't smoke. I like cooking, so you'll often find me in the kitchen in the evenings — I'm always happy to share! I'd prefer a flatmate who is also tidy and who doesn't have loud parties, but friends visiting is absolutely fine.
            One important thing: the building doesn't allow pets, so unfortunately I can't accept anyone with a cat or dog.
            Saturday at 11 works well for me. Send me a message when you're near the metro and I'll come and meet you.
            See you then,
            Kiran
        """, """
            Why is Kiran writing to Sanjay?|To give more information before he sees the room|To ask Sanjay for money|To cancel the meeting|'I'm happy to tell you more about it before you come to see it on Saturday.'
            What problem does Kiran mention about the building?|The lift doesn't always work.|The building is very old.|It is far from the metro.|'There's a lift, although it doesn't always work.'
            What is good about the smaller room?|It gets lots of morning sunlight.|It has its own bathroom.|It is very large.|'it gets lots of morning sunlight.'
            How much does Sanjay need to pay as a deposit?|One month's rent|2,500 rupees|Nothing|'I'd also need one month's rent as a deposit.'
            What kind of flatmate does Kiran prefer?|Someone tidy who doesn't have loud parties|Someone who works from home|Someone who likes pets|'I'd prefer a flatmate who is also tidy and who doesn't have loud parties.'
            Why can't Kiran accept a flatmate with a pet?|The building doesn't allow pets.|Kiran is allergic to animals.|The room is too small.|'the building doesn't allow pets.'
        """),
        A1Text("course-brochure", "Evening Courses at City Community College", "Brochure", EVERYDAY, """
            Learn something new this autumn! City Community College offers a wide range of evening courses for adults. Classes are small, teachers are experienced and no previous qualifications are needed unless stated.
            Spoken English for Work (Level: intermediate)
            Improve your confidence in meetings, phone calls and presentations. Includes role plays and feedback on pronunciation. Tuesdays and Thursdays, 7–8:30 p.m. 12 weeks. Fee: 6,000 rupees. A short speaking test before the course will check your level.
            Basic Computer Skills (Level: beginner)
            Learn to use email, create documents and spreadsheets and stay safe online. Perfect for people returning to work or older learners. Mondays, 6–8 p.m. 10 weeks. Fee: 4,500 rupees. Laptops are provided.
            Photography with Your Phone (Level: all)
            Take better photos without expensive equipment. Learn about light, composition and simple editing. Includes two weekend photo walks around the old city. Wednesdays, 7–9 p.m. 6 weeks. Fee: 3,500 rupees.
            Healthy Indian Cooking (Level: all)
            Cook tasty, low-oil versions of popular dishes. All ingredients are included in the fee. Saturdays, 10 a.m.–1 p.m. 8 weeks. Fee: 7,000 rupees. Please tell us about any food allergies when you register.
            How to register: Visit the college office (Monday–Saturday, 10 a.m.–6 p.m.) or register online. Students and people over 60 receive a 20 per cent discount. Courses will only run if at least eight people register, so book early!
        """, """
            What is required before the Spoken English course?|A short speaking test|A university degree|A computer|'A short speaking test before the course will check your level.'
            Who is the Basic Computer Skills course perfect for?|People returning to work or older learners|Professional programmers|Children|'Perfect for people returning to work or older learners.'
            What extra activity is included in the photography course?|Two weekend photo walks|A trip abroad|A new camera|'Includes two weekend photo walks around the old city.'
            What is included in the cooking course fee?|All ingredients|Cooking equipment to take home|A recipe book|'All ingredients are included in the fee.'
            Who gets a 20 per cent discount?|Students and people over 60|Everyone who registers online|People who take two courses|'Students and people over 60 receive a 20 per cent discount.'
            Why should people book early?|Courses only run if at least eight people register.|Prices will increase.|The college is closing.|'Courses will only run if at least eight people register.'
        """),
        A1Text("product-instructions", "Your New Air Purifier: Quick Start Guide", "Instructions", EVERYDAY, """
            Thank you for choosing the ClearAir 300. Please read this guide carefully before using your air purifier for the first time, and keep it for future reference.
            Setting up
            1. Remove all packaging, including the plastic bag around the filter inside the machine. The purifier will not work properly if the bag is not removed.
            2. Place the purifier on a flat, stable surface at least 30 cm away from walls and furniture, so that air can flow freely.
            3. Plug in the machine and press the power button. The light ring will show the air quality: blue means good, yellow means moderate and red means poor.
            Choosing a mode
            Auto mode adjusts the fan speed automatically according to the air quality. This is the recommended setting for everyday use. Sleep mode reduces noise and turns off the lights. Turbo mode cleans the air in a room quickly but is louder and uses more electricity.
            Looking after your purifier
            Clean the outside with a dry cloth. Never use water or cleaning sprays. The pre-filter should be vacuumed every two weeks. The main filter should be replaced every six to eight months, or sooner if you live in an area with heavy pollution. A red filter light will tell you when it needs changing.
            Safety
            Do not use the purifier in bathrooms or other wet areas. Keep it away from heaters and direct sunlight. Do not cover the air outlet. Children should not play with the machine.
            If you have any problems, visit our website or call our free helpline. Your purifier has a two-year guarantee from the date of purchase.
        """, """
            What must be removed before using the purifier?|The plastic bag around the filter|The power cable|The light ring|'including the plastic bag around the filter.'
            Why should the purifier be placed away from walls?|So that air can flow freely|To reduce noise|To protect the walls|'so that air can flow freely.'
            What does a red light ring mean?|The air quality is poor.|The filter is new.|The machine is off.|'red means poor.'
            Which mode is recommended for everyday use?|Auto mode|Turbo mode|Sleep mode|'This is the recommended setting for everyday use.'
            How often should the main filter be replaced?|Every six to eight months|Every two weeks|Every two years|'replaced every six to eight months.'
            Where should the purifier NOT be used?|In bathrooms or wet areas|In bedrooms|In offices|'Do not use the purifier in bathrooms or other wet areas.'
        """),
        A1Text("restaurant-review", "Review: Grandma's Kitchen, Lucknow", "Online review", EVERYDAY, """
            Rating: 3 out of 5 — "Great food, slow service"
            My family and I visited Grandma's Kitchen last Sunday for lunch after reading many excellent reviews online. The restaurant is famous for traditional Awadhi dishes, especially its biryani and kebabs, and it was very busy when we arrived at one o'clock. We had booked a table, but we still had to wait twenty minutes.
            First, the good news: the food was outstanding. The galouti kebabs were so soft that they melted in the mouth, and the mutton biryani was fragrant, perfectly cooked and not too oily. My children loved the kulfi, which is made in the restaurant every morning. Portions were generous, and prices were reasonable for the quality — about 900 rupees per person.
            Unfortunately, the service did not match the food. After we sat down, nobody came to take our order for fifteen minutes. One of our dishes arrived forty minutes after the others, and when we asked about it, the waiter seemed annoyed rather than apologetic. We also had to ask three times for water.
            To be fair, the restaurant was clearly short of staff that day, and the manager apologised when we paid and offered us a free dessert, which was a kind gesture.
            Would I go back? Yes, but probably on a weekday, when it is less crowded. If the restaurant can improve its service, it will easily deserve five stars. For now, go for the food — but be patient.
        """, """
            Why did the family choose this restaurant?|They had read many excellent online reviews.|A friend recommended it.|It was the only open restaurant.|'after reading many excellent reviews online.'
            What did the reviewer think of the food?|It was outstanding.|It was too oily.|It was average.|'the food was outstanding.'
            How much did the meal cost per person?|About 900 rupees|About 90 rupees|About 9,000 rupees|'about 900 rupees per person.'
            Which problem with the service is mentioned?|One dish arrived forty minutes after the others.|The waiter dropped a plate.|The bill was wrong.|'One of our dishes arrived forty minutes after the others.'
            What did the manager do?|Apologised and offered a free dessert|Gave a full refund|Asked them to leave|'the manager apologised… and offered us a free dessert.'
            What is the reviewer's advice?|Go for the food, but visit on a weekday and be patient.|Avoid this restaurant completely.|Order only dessert.|'go for the food — but be patient.'
        """),
        A1Text("society-notice", "Notice to All Residents: Water Tank Cleaning", "Notice", EVERYDAY, """
            Sunrise Apartments Residents' Welfare Association
            Dear Residents,
            Please note that the overhead water tanks of all three blocks (A, B and C) will be cleaned and disinfected next week, as part of the yearly maintenance programme.
            Schedule:
            Block A — Tuesday 12 November, 9 a.m. to 5 p.m.
            Block B — Wednesday 13 November, 9 a.m. to 5 p.m.
            Block C — Thursday 14 November, 9 a.m. to 5 p.m.
            During these hours, there will be NO water supply in the block being cleaned. Residents are requested to store enough water for drinking, cooking and toilet use the night before.
            After the cleaning, water may appear slightly cloudy for a few hours. This is normal and is caused by the cleaning chemicals settling. Please run your taps for two to three minutes before using the water for drinking. If the water still looks cloudy after 24 hours, please inform the office.
            Residents who are elderly, unwell or have small babies and need help storing water can contact the security desk. Our staff will be happy to help carry water containers.
            The association apologises for any inconvenience. Regular tank cleaning is essential to keep our water safe and prevent illnesses.
            For any questions, contact Mr Prakash (Secretary) at the association office, open daily from 10 a.m. to 1 p.m.
            Thank you for your cooperation.
            Sunrise Apartments RWA
        """, """
            What is the purpose of the notice?|To inform residents about water tank cleaning|To announce a water price increase|To ask residents to save water every day|'the overhead water tanks… will be cleaned and disinfected next week.'
            When will Block B's tank be cleaned?|Wednesday 13 November|Tuesday 12 November|Thursday 14 November|The schedule lists Block B on Wednesday 13 November.
            What should residents do the night before?|Store enough water|Turn off their electricity|Leave their taps open|'Residents are requested to store enough water… the night before.'
            Why might water look cloudy after cleaning?|Because the cleaning chemicals are settling|Because the pipes are broken|Because of heavy rain|'caused by the cleaning chemicals settling.'
            Who can get help carrying water?|Elderly or unwell residents and those with small babies|All residents of Block C|Only the secretary|'Residents who are elderly, unwell or have small babies… can contact the security desk.'
            When is the association office open?|Daily from 10 a.m. to 1 p.m.|Only on weekdays|24 hours a day|'open daily from 10 a.m. to 1 p.m.'
        """),
        A1Text("event-invitation", "Invitation: Community Clean-Up Day", "Invitation", SOCIAL, """
            JOIN US FOR THE GREAT LAKE CLEAN-UP!
            Sunday 8 December, 7 a.m. to 11 a.m.
            Meeting point: Main gate, Ulsoor Lake
            Our beautiful lake is in trouble. Every week, plastic bottles, bags and food packaging are thrown into the water and along the paths, harming fish and birds and spoiling the area for everyone. Last year, 150 volunteers collected more than two tonnes of rubbish in just one morning. This year, we want to do even more — and we need your help!
            What will happen?
            Volunteers will work in small teams, each with a team leader. Some teams will collect rubbish along the paths, while others will work from boats on the water (only for adults who can swim). All waste will be sorted for recycling.
            What should you bring?
            Comfortable clothes and closed shoes, a hat, sunscreen and a reusable water bottle. Gloves, bags and tools will be provided. Please don't bring single-use plastic bottles!
            Who can join?
            Everyone is welcome! Children under 14 must come with an adult. Schools, colleges and companies are encouraged to bring groups — please register in advance so we can prepare enough equipment.
            After the clean-up, there will be a free breakfast for all volunteers, kindly provided by local restaurants, and certificates for students.
            Register on our website or call 98450 12345. Together, we can give our lake a fresh start!
        """, """
            What is the purpose of the event?|To clean rubbish from the lake and its paths|To go fishing|To race boats|'Our beautiful lake is in trouble… we need your help!'
            How much rubbish did volunteers collect last year?|More than two tonnes|About 150 kilograms|Two bags|'collected more than two tonnes of rubbish.'
            Who can work from the boats?|Only adults who can swim|All children|Team leaders only|'(only for adults who can swim).'
            Which item should volunteers NOT bring?|Single-use plastic bottles|A hat|Sunscreen|'Please don't bring single-use plastic bottles!'
            Why should groups register in advance?|So the organisers can prepare enough equipment|To get a discount|To choose their team leader|'please register in advance so we can prepare enough equipment.'
            What will volunteers receive after the clean-up?|A free breakfast, and students get certificates|Money|A free boat trip|'a free breakfast for all volunteers… and certificates for students.'
        """),
        A1Text("bank-letter", "A Letter from Your Bank", "Formal letter", PROFESSIONAL, """
            National Savings Bank, MG Road Branch
            Dear Ms Iyer,
            Important changes to your savings account
            We are writing to inform you about some changes to the terms of your savings account, which will take effect from 1 April.
            Minimum balance: The minimum average monthly balance for your account type will increase from 5,000 rupees to 10,000 rupees. If your average balance falls below this amount, a charge of 300 rupees per month will apply. Customers aged 60 and above and students with a valid ID card will not be affected by this change.
            Interest rate: The interest rate on balances above 1 lakh rupees will increase from 3 per cent to 3.5 per cent per year. The rate for smaller balances will stay the same.
            Debit card: Your current debit card will be replaced with a new contactless card, which will be sent to your registered address in the next two months. Your old card will continue to work until the new one is activated. Please do not share your PIN with anyone, including bank staff.
            Branch hours: From 1 April, the branch will be open on Saturdays from 10 a.m. to 2 p.m., in addition to the normal weekday hours.
            If you do not agree with these changes, you may close your account without any charge before 31 March. If you have any questions, please contact your branch or call our customer service number on the back of your card.
            We value your relationship with us and thank you for banking with National Savings Bank.
            Yours sincerely,
            Branch Manager
        """, """
            Why has the bank written to Ms Iyer?|To inform her about changes to her account|To offer her a loan|To ask her to visit the branch|'to inform you about some changes to the terms of your savings account.'
            What is the new minimum average monthly balance?|10,000 rupees|5,000 rupees|300 rupees|'will increase from 5,000 rupees to 10,000 rupees.'
            Who will NOT be affected by the minimum balance change?|Customers aged 60 and above and students|All customers|Customers with debit cards|'Customers aged 60 and above and students with a valid ID card will not be affected.'
            Which balances will get a higher interest rate?|Balances above 1 lakh rupees|All balances|Balances below 5,000 rupees|'The interest rate on balances above 1 lakh rupees will increase.'
            What should Ms Iyer never share with anyone?|Her PIN|Her address|Her account statement|'Please do not share your PIN with anyone, including bank staff.'
            What can she do if she doesn't agree with the changes?|Close her account without charge before 31 March|Ask for a higher interest rate|Refuse the new card|'you may close your account without any charge before 31 March.'
        """),
    )
}
