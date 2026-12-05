package com.rithik.englishmastery.core.content.a2

/** A2 writing 21–30: descriptions of people, places, things and routines. */
internal object A2Writing3 {
    val all = listOf(
        A2Write("describe-person", "Describing a person you admire", "Appearance, personality and why you admire them", """
            The person I admire most is my grandmother, Lakshmi. She's seventy-five, but she's still very active. She's small, with short grey hair and kind brown eyes.
            She's patient, funny and very hard-working. When my grandfather died, she raised four children alone and ran a small shop.
            I admire her because she never complains. She always helps other people, even when she has problems herself.
        """, listOf("1. Who the person is", "2. What they look like", "3. Their personality (two or three adjectives)", "4. An example of what they did", "5. Why you admire them"),
            listOf("The person I admire most is...", "She's... with... hair.", "He's patient and hard-working.", "I admire him/her because..."), """
            M|Which sentence describes personality?|She's patient, funny and very hard-working.|She has short grey hair.|She's seventy-five.|Personality = what someone is like inside.
            M|Which sentence gives a reason for admiring someone?|I admire her because she never complains.|She's small.|My grandmother is Lakshmi.|because + reason.
            F|She's tall ___ long black hair.|with|with + hair/eyes.
            F|I admire him ___ he always helps people.|because;as;since|because + reason.
            X|She is having long hair and brown eyes.|She has long hair and brown eyes.|have (possession) is not used in the continuous.
            O|Put the description in order.|The person I admire is my teacher, Mr Das.;He's tall and wears glasses.;He's kind and very patient.;He helped me pass my exams when I was struggling.;I admire him because he believes in his students.|Who, appearance, personality, example, reason.
            P|Write a paragraph about a person you admire. Describe their appearance and personality and say why you admire them.|The person I admire most is my older sister, Meena. She's tall, with long curly hair and a big smile. She's clever and very generous. She works as a nurse and often works at night. I admire her because she always helps people who are sick.|35|reason:because
            P|Describe your best friend in three or four sentences.|My best friend is Ravi. He's short and has curly hair. He's very funny and loyal. We've been friends since we were six.|15
            """),
        A2Write("describe-home", "Describing your home", "Rooms, what you like and what you would change", """
            I live in a two-bedroom flat on the third floor of a building in Vijayawada. It isn't very big, but it's bright and comfortable.
            My favourite room is the living room because it has a big window and a small balcony with plants. In the evenings, I sit there and read.
            The kitchen is quite small, and there isn't much space to cook. If I could change one thing, I'd make the kitchen bigger.
        """, listOf("1. Type of home and where", "2. General description", "3. Your favourite room and why", "4. Something you don't like", "5. What you would change"),
            listOf("I live in a... on the... floor.", "It isn't very big, but...", "My favourite room is... because...", "If I could change one thing, I'd..."), """
            M|Which sentence talks about something you'd change?|If I could change one thing, I'd make the kitchen bigger.|I live on the third floor.|It's bright.|If I could..., I'd...
            M|Which linker shows contrast?|but|because|and|but = contrast.
            F|I live ___ the third floor.|on|on + floor.
            F|There ___ much space in the kitchen.|isn't|There isn't much + uncountable noun.
            X|My flat has two bedroom and one kitchen.|My flat has two bedrooms and one kitchen.;My flat has two bedrooms and a kitchen.|two bedrooms (plural).
            O|Put the description in order.|I live in a small house in a village near Guntur.;It has three rooms and a big garden.;My favourite place is the garden because we grow vegetables.;The roof leaks in the rainy season.;I'd like to repair the roof.|Where, rooms, favourite, problem, change.
            P|Describe your home: where it is, the rooms, your favourite place and one thing you would change.|I live in a three-bedroom house in Warangal with my family. It's quite old, but it's cool in summer. My favourite room is my bedroom because it's quiet and I can study there. The bathroom is very small. If I could change one thing, I'd build a bigger bathroom.|40|favourite:favourite,favorite
            P|Write three sentences describing your favourite room.|My favourite room is the kitchen. It's warm and smells of my mother's cooking. We all sit there and talk in the evenings.|20
            """),
        A2Write("describe-town", "Describing your town or city", "What it's like, what to see and what's good or bad", """
            I come from Mysore, a city in the south of Karnataka. It's famous for its beautiful palace, its silk and its sandalwood.
            The city is clean and green, with lots of parks and wide roads. It's quieter than Bengaluru, so life is more relaxed.
            Visitors should see the palace at night, when it's lit up with thousands of lights. The Dasara festival in October is also amazing.
            The only problem is that there aren't many big companies, so many young people leave to find jobs.
        """, listOf("1. Where it is", "2. What it's famous for", "3. What it's like (comparisons)", "4. What visitors should see", "5. A disadvantage"),
            listOf("It's famous for...", "It's quieter than...", "Visitors should...", "The only problem is that..."), """
            M|Which sentence uses a comparative?|It's quieter than Bengaluru.|It's famous for its palace.|Visitors should see the palace.|comparative + than.
            M|Which sentence gives advice to visitors?|Visitors should see the palace at night.|Mysore is in Karnataka.|There aren't many companies.|should = advice.
            F|The city is famous ___ its temples.|for|famous for.
            F|It's ___ than Delhi, so the air is cleaner.|smaller;quieter|comparative adjective.
            X|My city is more big than my village.|My city is bigger than my village.|big → bigger.
            O|Put the description in order.|I live in Vizag, on the east coast.;It's famous for its beaches.;It's cleaner than many other big cities.;Visitors should go to Kailasagiri hill.;The only problem is the heat in summer.|Where, famous, comparison, advice, problem.
            P|Describe your town or city: where it is, what it's famous for, what visitors should see and one problem.|I come from Warangal in Telangana. It's famous for its old fort and the Thousand Pillar Temple. It's smaller and quieter than Hyderabad. Visitors should see the fort in the evening. The only problem is that the public transport isn't very good.|35|famous:famous
            P|Write two sentences comparing your town with a big city.|My town is much quieter than Hyderabad. The air is cleaner, but there are fewer jobs.|10|compare:than
            """),
        A2Write("daily-routine", "Describing your daily routine", "Your day in order, with times and frequency", """
            On weekdays, I get up at six and go for a short walk. After that, I have a shower and eat breakfast with my family.
            I leave home at eight fifteen and take the metro to work. I usually start work at nine and finish at six.
            In the evening, I cook dinner with my wife, and then we watch the news. I sometimes read before I go to sleep at about eleven.
            At weekends my routine is different: I sleep late and visit my parents.
        """, listOf("1. Morning", "2. Getting to work or college", "3. The working day", "4. The evening", "5. How weekends are different"),
            listOf("I usually...", "After that,...", "I leave home at...", "In the evening,...", "At weekends,..."), """
            M|Which word shows order in time?|After that|Because|But|After that = next.
            M|Which sentence shows how often?|I sometimes read before I go to sleep.|I live in Hyderabad.|My wife cooks.|sometimes = frequency.
            F|I ___ up at six every day.|get|get up = leave bed.
            F|I usually start work ___ nine.|at|at + time.
            X|I am going to office at nine every day.|I go to the office at nine every day.;I go to work at nine every day.|Present simple for routines; 'the office'.
            O|Put the routine in order.|I wake up at six thirty.;I have breakfast and get ready.;I take the bus to college at eight.;Classes finish at three.;In the evening, I do my homework.|Morning, getting ready, travel, day, evening.
            P|Describe your typical weekday from morning to night. Use times and words like usually, after that, then.|I usually wake up at seven. After that, I have tea and get ready. I leave home at eight thirty and go to work by bus. I work from nine to five. In the evening, I go for a walk and then cook dinner. I go to bed at about eleven.|40|order:after that,then,first,later
            P|Write three sentences about how your weekend is different from your weekdays.|At weekends, I get up late. I don't go to work, so I spend time with my family. On Sunday evenings, we often eat out.|20
            """),
        A2Write("describe-object", "Describing an important object", "What it is, what it looks like and why it matters", """
            The most important thing I own is an old watch. It belonged to my grandfather, and he gave it to me before he died.
            It's small and round, with a gold face and a brown leather strap. It's more than fifty years old, but it still works perfectly.
            I don't wear it every day because I'm afraid of losing it. I only wear it on special days, like weddings and festivals.
            It's important to me because it reminds me of my grandfather.
        """, listOf("1. What the object is", "2. Where it came from", "3. What it looks like", "4. When you use it", "5. Why it's important"),
            listOf("The most important thing I own is...", "It belonged to...", "It's made of...", "It reminds me of..."), """
            M|Which sentence describes appearance?|It's small and round, with a gold face.|It belonged to my grandfather.|I wear it on special days.|Appearance = what it looks like.
            M|Which sentence explains why it's important?|It reminds me of my grandfather.|It still works.|It's fifty years old.|reminds me of = makes me remember.
            F|It ___ to my grandmother.|belonged|belong to = be owned by.
            F|It's made ___ wood.|of|made of + material.
            X|It is very important for me because it remember me my father.|It is very important to me because it reminds me of my father.|remind someone of something.
            O|Put the description in order.|My favourite thing is my old bicycle.;My father bought it for me when I was twelve.;It's red and a bit rusty now.;I still ride it to the market every week.;It reminds me of my childhood.|What, origin, appearance, use, importance.
            P|Describe an object that is important to you: what it is, where it came from, what it looks like and why it's important.|The most important thing I own is a small silver necklace. My mother gave it to me when I finished college. It's thin, with a tiny heart in the middle. I wear it every day. It's important to me because it reminds me of my mother's love.|35|reason:because,reminds
            P|Describe your phone or bag in three sentences.|My bag is a black backpack. It's made of strong material and has three pockets. I carry it to work every day.|20
            """),
        A2Write("describe-photo", "Describing a photo", "Say who, where, what is happening and how people feel", """
            This photo was taken at my cousin's wedding last December. In the middle, you can see the bride and groom. They're wearing traditional clothes and smiling.
            On the left, my grandparents are sitting on chairs. On the right, my brother is dancing with some children.
            In the background, there are colourful lights and flowers. Everyone looks very happy. It was a wonderful day.
        """, listOf("1. When and where the photo was taken", "2. What's in the middle", "3. Left and right", "4. The background", "5. Feelings"),
            listOf("This photo was taken at/in...", "In the middle, you can see...", "On the left/right,...", "In the background,...", "Everyone looks..."), """
            M|Which tense describes what people are doing in a photo?|Present continuous: They're smiling.|Past perfect: They had smiled.|Future: They will smile.|Use the present continuous for actions in a photo.
            M|Which phrase describes the back of the photo?|In the background|In the middle|On the left|background = behind.
            F|This photo was ___ at the beach.|taken|was taken (passive).
            F|On the ___, you can see my father.|left;right|On the left/right.
            X|In the photo, my sister wear a red saree.|In the photo, my sister is wearing a red saree.|Present continuous for what is happening.
            O|Put the description in order.|This photo was taken in Goa last year.;In the middle, my friends are playing volleyball.;On the right, I'm sitting under an umbrella.;In the background, you can see the sea.;We all look relaxed and happy.|When/where, middle, right, background, feeling.
            P|Describe a photo from a family event or trip: where, who, what people are doing and how they feel.|This photo was taken at my grandfather's eightieth birthday. In the middle, he's cutting a big cake. On the left, my mother is holding a camera. On the right, my cousins are laughing. In the background, there are balloons. Everyone looks happy.|35|place:in the middle,on the left,on the right,in the background
            P|Write three sentences about what people are doing in a busy market photo.|A woman is buying vegetables. A man is selling fruit from a cart. Some children are eating ice cream.|18
            """),
        A2Write("describe-job", "Describing your job or studies", "What you do, what you like and what's difficult", """
            I work as a pharmacist in a hospital in Kochi. I've worked there for four years.
            Every day, I check doctors' prescriptions, prepare medicines and explain to patients how to take them.
            I like my job because I help people, and I'm always learning something new. My colleagues are friendly, too.
            The difficult part is the night shifts. Once a week I work from ten at night to eight in the morning, and I feel very tired the next day.
        """, listOf("1. Your job or course and where", "2. How long", "3. What you do every day", "4. What you like", "5. What's difficult"),
            listOf("I work as a... in...", "I've worked there for...", "Every day, I...", "I like my job because...", "The difficult part is..."), """
            M|Which sentence says how long?|I've worked there for four years.|I work as a pharmacist.|I like my job.|have worked + for.
            M|Which sentence describes daily tasks?|Every day, I check prescriptions and prepare medicines.|I like helping people.|The night shifts are hard.|Daily tasks use the present simple.
            F|I work ___ an accountant.|as|work as + job.
            F|I've studied here ___ two years.|for|for + period.
            X|I am working in this company since 2020.|I have worked in this company since 2020.;I've worked for this company since 2020.;I have been working at this company since 2020.|Present perfect with since.
            O|Put the description in order.|I'm a student at Andhra University.;I'm studying computer science.;I've been here for two years.;I enjoy programming.;The hardest part is maths.|Where, what, how long, like, difficult.
            P|Describe your job or studies: what, where, how long, daily tasks, what you like and what's difficult.|I'm a primary school teacher in a small town near Nellore. I've taught there for six years. Every day I teach maths and English to children aged eight. I love my job because the children are curious and funny. The difficult part is that the classes are very big.|40|time:for,since
            P|Write two sentences about what you like and don't like about your job or school.|I like my job because my colleagues are helpful. However, I don't like the long journey to the office.|18|reason:because
            """),
        A2Write("describe-festival", "Describing a festival", "When it is, what people do, eat and wear", """
            My favourite festival is Sankranti. It's in January, and it's a harvest festival.
            Before the festival, we clean the house and make colourful patterns called muggulu in front of the door. On the day, we wear new clothes and visit relatives.
            We eat special food, like pongal and ariselu, a sweet made of rice and jaggery. In the afternoon, children fly kites everywhere.
            I love Sankranti because the whole family comes together.
        """, listOf("1. Name and when", "2. What it celebrates", "3. Preparations", "4. What people do, eat and wear", "5. Why you like it"),
            listOf("My favourite festival is...", "It's in... and it celebrates...", "Before the festival, we...", "On the day, we...", "I love it because..."), """
            M|Which sentence describes preparations?|Before the festival, we clean the house.|It's in January.|I love it.|Preparations happen before.
            M|Which tense is used for things that happen every year?|Present simple|Past simple|Present continuous|Present simple for repeated events.
            F|It ___ the harvest.|celebrates|celebrate = mark a special occasion.
            F|We ___ new clothes on the first day.|wear|wear clothes.
            X|In Diwali, we are lighting lamps every year.|At Diwali, we light lamps every year.;During Diwali, we light lamps every year.|Present simple for yearly habits; at/during + festival.
            O|Put the description in order.|My favourite festival is Eid.;It comes at the end of Ramadan.;In the morning, we go to the mosque.;Then we eat biryani and sheer khurma with family.;I love it because everyone is generous.|Name, when, morning, food, reason.
            P|Describe your favourite festival: when it is, what people do, eat and wear, and why you like it.|My favourite festival is Diwali. It's in October or November. Before Diwali, we clean and decorate the house. On the day, we wear new clothes, light lamps and eat sweets like laddoos. In the evening, we watch fireworks. I love it because the whole street shines.|35|reason:because
            P|Write three sentences about a special food you eat at a festival.|At Pongal, we make sweet pongal with rice, milk and jaggery. My grandmother cooks it in a clay pot. It tastes delicious.|20
            """),
        A2Write("describe-hobby", "Describing a hobby", "What, when, how long and why you enjoy it", """
            My hobby is photography. I started three years ago when my uncle gave me his old camera.
            I usually go out on Sunday mornings and take photos of birds near the lake. I've also learned to edit photos on my laptop.
            I enjoy it because it makes me notice small, beautiful things that I didn't see before. It's also very relaxing.
            One day, I'd like to have my own exhibition.
        """, listOf("1. Your hobby", "2. How and when you started", "3. How often and where you do it", "4. Why you enjoy it", "5. A future goal"),
            listOf("My hobby is...", "I started... ago when...", "I usually... on...", "I enjoy it because...", "One day, I'd like to..."), """
            M|Which sentence talks about the future?|One day, I'd like to have my own exhibition.|I started three years ago.|I usually go on Sundays.|I'd like to = I want to (future wish).
            M|Which sentence explains when the hobby started?|I started three years ago when my uncle gave me a camera.|It's relaxing.|I take photos of birds.|ago + past simple.
            F|I started playing chess five years ___.|ago|time + ago.
            F|I enjoy it ___ it helps me relax.|because;as;since|because + reason.
            X|I am liking painting very much.|I like painting very much.;I really like painting.|'like' isn't usually continuous.
            O|Put the paragraph in order.|My hobby is gardening.;I started last year during the lockdown.;I water my plants every morning.;It makes me feel calm.;Next year, I'd like to grow vegetables.|Hobby, start, routine, reason, future.
            P|Describe your hobby: how you started, how often you do it, why you enjoy it and a future goal.|My hobby is playing the guitar. I started two years ago when I watched some videos online. I practise for thirty minutes every evening. I enjoy it because music helps me forget my stress. One day, I'd like to play in a band.|35|reason:because
            P|Write three sentences about a hobby you'd like to start and why.|I'd like to start swimming. It's good exercise, and it's fun in summer. There's a pool near my house.|18
            """),
        A2Write("describe-weather", "Describing the weather and seasons", "Seasons where you live and your favourite one", """
            In my city, Chennai, there are really only three seasons: hot, hotter and rainy!
            From March to June, it's very hot and humid, often over forty degrees. People stay inside in the afternoon.
            The monsoon brings heavy rain from October to December. Sometimes the streets flood.
            My favourite time is January and February, when it's warm but not too hot, and the evenings are pleasant. It's perfect for going to the beach.
        """, listOf("1. Where you live", "2. The seasons and months", "3. What the weather is like in each", "4. How people live with it", "5. Your favourite time and why"),
            listOf("From... to..., it's...", "It's very hot and humid.", "The monsoon brings...", "My favourite time is... because..."), """
            M|Which sentence gives months?|From March to June, it's very hot.|It's perfect for the beach.|Sometimes the streets flood.|From... to... + months.
            M|Which is a reason for a favourite season?|It's warm but not too hot.|It's in January.|I live in Chennai.|A reason explains why.
            F|The monsoon ___ heavy rain.|brings|bring rain.
            F|It's very hot ___ May.|in|in + month.
            X|In summer is very hot in my city.|In summer, it is very hot in my city.;It is very hot in my city in summer.|Weather sentences need 'it'.
            O|Put the description in order.|I live in Shimla, in the mountains.;Winters are very cold, and it sometimes snows.;Summers are cool and pleasant.;Many tourists come in summer.;My favourite season is spring because of the flowers.|Where, winter, summer, people, favourite.
            P|Describe the seasons where you live and say which one you like best and why.|I live in Hyderabad. From March to May, it's very hot and dry. The rainy season is from June to September, and it's cooler. Winter is from November to January, and the mornings are cold. My favourite season is winter because I can go for long walks.|35|reason:because
            P|Write two sentences describing today's weather.|It's cloudy and a bit windy today. It might rain in the evening.|12
            """),
    )
}
