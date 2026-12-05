package com.rithik.englishmastery.core.content.a2

/** A2 writing 31–40: stories and past experiences. */
internal object A2Writing4 {
    val all = listOf(
        A2Write("memorable-day", "A memorable day", "Tell a story in order with feelings", """
            The best day of my life was the day I graduated from college.
            In the morning, my whole family came to the ceremony, even my grandmother, who travelled six hours by bus.
            When the principal called my name, I walked onto the stage, and I could hear my family cheering. I felt so proud.
            After the ceremony, we went to a restaurant and had a big lunch together. My father, who rarely shows emotion, hugged me and said, "Well done."
            I'll never forget that day.
        """, listOf("1. Introduce the day", "2. Beginning (In the morning...)", "3. The main event", "4. What happened after", "5. Your feelings / ending"),
            listOf("The best day of my life was...", "In the morning,...", "When..., I...", "After that,...", "I'll never forget..."), """
            M|Which sentence is a good first line for a story?|The best day of my life was the day I graduated.|I felt proud.|We had lunch.|Introduce the topic first.
            M|Which phrase is a good ending?|I'll never forget that day.|In the morning,...|When the principal called my name,...|A memorable ending.
            F|___ the principal called my name, I walked onto the stage.|When;As|When + past simple.
            F|___ the ceremony, we went to a restaurant.|After|After + noun.
            X|When I was reaching the stage, everyone clapped.|When I reached the stage, everyone clapped.|Past simple for completed actions.
            O|Put the story in order.|Last year I ran my first marathon.;I got up at four and drank a lot of water.;The race started at six, and it was very hard.;After four hours, I finally finished.;I was tired but very proud.|Intro, start, event, end, feeling.
            P|Write about a memorable day in your life. Tell what happened in order and how you felt.|The most memorable day of my life was my sister's wedding. In the morning, we decorated the house with flowers. The ceremony started at ten, and everyone was dancing and singing. After lunch, my sister left with her husband, and we all cried. I'll never forget that day.|40|order:in the morning,after,then,when
            P|Write three sentences about a happy moment from your childhood.|When I was eight, my father bought me a bicycle. I rode it all day in our street. I was so happy that I didn't want to go inside.|25|past:was,bought,rode,went,got
            """),
        A2Write("bad-day-story", "A day when everything went wrong", "Use past simple and past continuous to tell a story", """
            Last Monday was a terrible day. First, I overslept because my alarm didn't ring.
            While I was running to the bus stop, it started to rain heavily. I didn't have an umbrella, so I got completely wet.
            When I arrived at the office, I realised I had left my laptop at home. I had to borrow a colleague's computer all day.
            In the evening, I finally got home and found that the electricity was off. I just went to bed early and hoped Tuesday would be better.
        """, listOf("1. Introduce the bad day", "2. First problem", "3. Second problem (while...)", "4. Third problem", "5. How it ended"),
            listOf("First,...", "While I was..., ...", "When I arrived,...", "In the end,..."), """
            M|Which sentence uses past continuous for background?|While I was running to the bus stop, it started to rain.|I overslept.|I went to bed.|was + -ing for an action in progress.
            M|Which word starts the first event?|First|While|Finally|First introduces the first event.
            F|While I ___ cooking, the lights went out.|was|was + -ing.
            F|I ___ my keys at home.|left;forgot|leave → left.
            X|While I walked home, I was seeing an accident.|While I was walking home, I saw an accident.|Background = past continuous; event = past simple.
            O|Put the story in order.|Yesterday was a bad day.;First, I missed the bus.;Then I lost my wallet in the market.;While I was looking for it, it started to rain.;In the end, a shopkeeper found my wallet.|Intro, first, then, while, end.
            P|Write a story about a day when everything went wrong. Use first, then, while and in the end.|Last Friday was a disaster. First, I burned my breakfast. Then, while I was driving to work, my car broke down. I had to wait an hour for the mechanic. When I finally arrived, the meeting had finished. In the end, I laughed about it with my colleagues.|40|order:first,then,while,in the end
            P|Write two sentences using 'while' about something that happened to you.|While I was walking to college, I met an old friend. While we were talking, my bus left without me.|18|while:while
            """),
        A2Write("first-time", "The first time I...", "Describe a first experience and how you felt", """
            The first time I flew on a plane was when I was twenty-two. I was going to Delhi for a job interview.
            I was very nervous at the airport because I didn't know what to do. A kind woman helped me find the check-in desk.
            When the plane took off, I held the armrest tightly. But after ten minutes I looked out of the window and saw the clouds below us. It was beautiful.
            Now I fly often, but I still remember that first flight.
        """, listOf("1. What and when", "2. Why it happened", "3. Your feelings at first", "4. What happened", "5. How you feel about it now"),
            listOf("The first time I... was when I was...", "I was very nervous because...", "When..., I...", "Now I..., but I still remember..."), """
            M|Which sentence describes feelings?|I was very nervous at the airport.|I was going to Delhi.|I fly often now.|nervous = a feeling.
            M|Which sentence links the past and now?|Now I fly often, but I still remember that first flight.|The plane took off.|A woman helped me.|Now + present simple.
            F|The first time I ___ a train was when I was six.|took;rode|Past simple for a past experience.
            F|I was nervous ___ I didn't know anyone.|because;as;since|because + reason.
            X|The first time I have visited Goa was in 2018.|The first time I visited Goa was in 2018.|Past simple with a past time.
            O|Put the story in order.|The first time I cooked for my family was last Diwali.;I wanted to surprise my mother.;I was worried that the food would be bad.;In the end, everyone loved my biryani.;Now I cook every Sunday.|What, why, feeling, result, now.
            P|Write about the first time you did something (cooked, travelled alone, gave a speech). Describe your feelings then and now.|The first time I gave a speech was in Class 9. I had to speak about the environment in front of the whole school. My legs were shaking and my voice was quiet. But when people clapped, I felt proud. Now I enjoy speaking in public.|35|feeling:nervous,proud,happy,scared,excited,worried
            P|Write three sentences about your first day at a new school or job.|On my first day at college, I didn't know anyone. I sat alone in the canteen. Then a girl asked if she could sit with me, and we became best friends.|25
            """),
        A2Write("short-story-ending", "Finishing a story", "Continue a story beginning with a clear ending", """
            Beginning: When Ravi opened his front door, he found a small box on the step. There was no name on it.
            Ending: He picked it up carefully and shook it. Something moved inside! Slowly, he opened the lid. Inside was a tiny kitten with a note: "Please look after me."
            Ravi smiled. He had always wanted a pet. He called the kitten Lucky, and from that day, they were best friends.
        """, listOf("1. Read the beginning carefully", "2. Decide what happens next", "3. Build a little suspense", "4. Show how the character feels", "5. A clear ending"),
            listOf("Slowly,...", "Suddenly,...", "To his surprise,...", "From that day,..."), """
            M|Which word builds suspense?|Suddenly|Because|Also|Suddenly = something happens quickly and unexpectedly.
            M|Which sentence is a clear ending?|From that day, they were best friends.|He picked it up.|There was no name.|A clear ending finishes the story.
            F|___, he heard a noise behind the door.|Suddenly|Suddenly introduces surprise.
            F|To ___ surprise, the box was empty.|her;his;my|To my/his/her surprise.
            X|Suddenly the phone was ringing.|Suddenly the phone rang.|Past simple for sudden events.
            O|Put the story in order.|Meena found a wallet on the bus.;Inside, there was a lot of money and an ID card.;She called the number on the card.;The owner was very grateful.;He gave her a big box of sweets.|Find, details, action, reaction, ending.
            P|Continue the story: "It was midnight when Priya heard someone knocking at the door." Write an ending.|She was scared, so she looked through the window. Suddenly, she saw her brother standing outside, wet from the rain. He had lost his keys. Priya laughed and let him in. Then she made him a cup of hot tea.|30|story:suddenly,then,when,finally
            P|Continue the story: "The bus stopped in the middle of the forest, and the driver got out." Write three or four sentences.|The passengers waited nervously. After ten minutes, the driver came back with a bucket of water. The engine was too hot. He poured the water on it, and soon we continued our journey.|25
            """),
        A2Write("travel-story", "A travel experience", "Describe a trip with places, problems and highlights", """
            Last summer, my friends and I went on a road trip to Coorg. We left Bengaluru early on Saturday morning.
            On the way, our car got a flat tyre in the middle of nowhere. Luckily, a farmer helped us change it.
            We stayed in a small homestay surrounded by coffee plants. The owner cooked delicious food, and we went trekking to a waterfall.
            The best part was sitting on the balcony at night, listening to the rain. It was a perfect trip.
        """, listOf("1. Where, when and who", "2. The journey", "3. A problem", "4. What you did there", "5. The best part"),
            listOf("Last summer, we went to...", "On the way,...", "Luckily,...", "We stayed in...", "The best part was..."), """
            M|Which word shows something good happened after a problem?|Luckily|Unfortunately|Suddenly|Luckily = fortunately.
            M|Which sentence describes the highlight?|The best part was sitting on the balcony at night.|We left on Saturday.|Our car got a flat tyre.|The best part was...
            F|___ the way, we stopped for tea.|On|on the way.
            F|___, a farmer helped us.|Luckily;Fortunately|Luckily + good news.
            X|We have gone to Ooty last year.|We went to Ooty last year.|Past simple with 'last year'.
            O|Put the story in order.|Last month, we visited Hampi.;We took an overnight bus from Hyderabad.;Unfortunately, it was very hot.;We cycled around the old temples.;The best part was the sunset from the hill.|Where, journey, problem, activity, highlight.
            P|Write about a trip you took: where, how you travelled, a problem, what you did and the best part.|Last year, I went to Goa with my cousins. We took a train from Hyderabad. Unfortunately, the train was five hours late. In Goa, we swam, ate seafood and visited old churches. The best part was watching the sunset on Palolem beach.|35|past:went,took,visited,swam,ate,stayed
            P|Write two sentences about a problem you had on a trip and how you solved it.|On a trip to Delhi, I lost my phone at the station. Luckily, a police officer found it and called my friend.|20
            """),
        A2Write("biography", "A short biography", "Describe someone's life in time order", """
            Mary Kom was born in 1982 in a small village in Manipur. Her parents were poor farmers.
            As a child, she was good at athletics, but in 2000 she decided to try boxing. At first, she didn't tell her parents because she was afraid they wouldn't agree.
            She won her first world championship in 2002. Later, she won five more world titles and an Olympic bronze medal in 2012.
            She is a symbol of hard work and courage for millions of Indian women.
        """, listOf("1. Birth: when and where", "2. Childhood and family", "3. Important decisions", "4. Achievements (dates)", "5. Why the person is important"),
            listOf("... was born in... in...", "As a child,...", "In 2000, she decided to...", "Later,...", "She is a symbol of..."), """
            M|Which sentence gives birth information?|Mary Kom was born in 1982 in Manipur.|She won a medal.|She is a symbol of courage.|was born in + year/place.
            M|Which tense do we usually use in biographies?|Past simple|Present continuous|Future|Biographies describe finished past events.
            F|She was ___ in 1982.|born|was born.
            F|___, she won an Olympic medal.|Later|Later = after that time.
            X|He is born in Chennai in 1990.|He was born in Chennai in 1990.|was born (past).
            O|Put the biography in order.|Sachin Tendulkar was born in Mumbai in 1973.;He started playing cricket at the age of eleven.;He played his first international match at sixteen.;He scored a hundred international centuries.;He is one of the greatest cricketers ever.|Birth, childhood, start, achievement, importance.
            P|Write a short biography of a famous person you admire, or someone in your family. Use time order.|My grandfather was born in 1945 in a village near Guntur. He left school at fourteen to help on the farm. In 1970, he moved to Hyderabad and opened a small shop. Later, he bought a bigger shop and sent all his children to college. He is my hero.|40|time:in,later,when,after
            P|Write three sentences about the life of someone in your family.|My mother was born in Nellore. She became a teacher when she was twenty-three. She has taught for over thirty years.|20
            """),
        A2Write("childhood-memory", "A childhood memory", "Describe your past using used to", """
            When I was a child, I used to spend every summer holiday at my grandparents' house in a village.
            We didn't have a TV there, so we used to play outside all day. My cousins and I used to climb mango trees and swim in the river.
            In the evenings, my grandmother used to tell us stories about kings and ghosts.
            Those summers were simple, but I think they were the happiest days of my life.
        """, listOf("1. When and where", "2. What you used to do", "3. People in the memory", "4. A special detail", "5. How you feel about it now"),
            listOf("When I was a child, I used to...", "We didn't have...", "...used to tell us stories.", "I think they were..."), """
            M|Which sentence describes a past habit?|We used to play outside all day.|We play outside now.|We will play outside.|used to = a past habit that has stopped.
            M|What does 'used to' show?|Something that happened often in the past but not now|Something happening now|A future plan|used to + base verb.
            F|I used ___ walk to school.|to|used to + verb.
            F|We ___ have a TV when I was young.|didn't|didn't have.
            X|When I was child, I use to play cricket.|When I was a child, I used to play cricket.|a child; used to (past).
            O|Put the memory in order.|When I was young, we lived near the sea.;Every evening, my father used to take me to the beach.;We used to buy peanuts from an old man.;Then we watched the boats come back.;I still love the smell of the sea.|When/where, habit, detail, detail, now.
            P|Write about a childhood memory using 'used to' at least twice.|When I was a child, I used to live in a small town near Vizag. Every Sunday, my father used to take us to the market. We used to buy samosas and watch the street magicians. I really miss those Sundays.|30|used:used to
            P|Write two sentences about something you used to do but don't do now.|I used to play cricket every evening. Now I'm too busy with work.|12|used:used to
            """),
        A2Write("achievement", "Something I'm proud of", "Describe an achievement with the present perfect and past simple", """
            I'm very proud that I've learned to drive. For years, I was too scared to try.
            Last year, I finally joined a driving school. The first lessons were terrible: I stopped the car in the middle of the road three times!
            But I practised every morning for three months, and in March I passed my test on my first try.
            Now I drive my parents to the temple every week. It has given me so much freedom.
        """, listOf("1. What you've achieved (present perfect)", "2. Why it was difficult", "3. What you did (past simple)", "4. The result", "5. How it changed your life"),
            listOf("I'm very proud that I've...", "For years, I...", "I practised every...", "Now I...", "It has given me..."), """
            M|Which sentence states an achievement?|I've learned to drive.|The first lessons were terrible.|I joined a driving school.|Present perfect for a result now.
            M|Which sentence gives a specific past time?|In March I passed my test.|I've learned to drive.|It has given me freedom.|Past simple with a time.
            F|I'm proud that I've ___ my exams.|passed|have + past participle.
            F|I ___ every morning for three months.|practised;practiced|Past simple.
            X|I have passed my test in March.|I passed my test in March.|Past simple with a finished time.
            O|Put the paragraph in order.|I'm proud that I've run a half marathon.;Two years ago, I couldn't run for five minutes.;I started running three times a week.;Last December, I finished in two and a half hours.;Now I feel healthier than ever.|Achievement, before, action, result, now.
            P|Write about something you're proud of. Say what you've achieved, how you did it and how it changed you.|I'm proud that I've saved enough money to buy a laptop. Last year, I started putting aside two thousand rupees every month. It wasn't easy because I love eating out. In January, I finally bought the laptop. Now I can take online courses.|35|achieve:I've,I have,proud
            P|Write two sentences about something you've learned recently.|I've learned to make chapatis. My mother taught me last month.|10
            """),
        A2Write("diary-entry", "A diary entry", "Write about your day with feelings", """
            Thursday, 12 October
            Today was a really good day! In the morning, I had my presentation at work, and it went very well. My manager said it was the best one this month.
            At lunch, my colleagues took me out to celebrate. We went to a new Chinese restaurant.
            In the evening, I called my parents and told them the news. They were so happy.
            I feel tired now, but very proud. Tomorrow I'll start the next project.
        """, listOf("1. The date", "2. A general feeling about the day", "3. What happened (morning, afternoon, evening)", "4. How you feel now", "5. Plans for tomorrow"),
            listOf("Today was a... day!", "In the morning,...", "In the evening,...", "I feel... now.", "Tomorrow I'll..."), """
            M|What is the first thing in a diary entry?|The date|The ending|Your address|A diary entry starts with the date.
            M|Which sentence talks about tomorrow?|Tomorrow I'll start the next project.|Today was a good day.|I called my parents.|will for future decisions.
            F|Today ___ a really good day!|was|Past simple of be.
            F|I feel tired now, ___ very proud.|but;yet|but = contrast.
            X|Today I go to the market and buy vegetables.|Today I went to the market and bought vegetables.|Past simple for things already done today.
            O|Put the diary entry in order.|Monday, 3 April;Today was very stressful.;In the morning, my laptop stopped working.;In the evening, a friend helped me fix it.;Tomorrow I'll buy a backup drive.|Date, feeling, morning, evening, tomorrow.
            P|Write a diary entry about yesterday: what happened and how you felt.|Sunday, 5 May. Yesterday was a lovely day. In the morning, I went to the beach with my friends. We played volleyball and ate ice cream. In the evening, I watched a film at home. I felt relaxed and happy. Today I need to clean my room.|35|feeling:happy,tired,relaxed,sad,excited,proud,stressed
            P|Write three sentences for a diary about a difficult day.|Today was difficult. I had two exams and a lot of homework. I feel tired, but I'm glad it's over.|18
            """),
        A2Write("lesson-learned", "A lesson I learned", "Tell a story that taught you something", """
            When I was in college, I lent my friend five thousand rupees without thinking. He promised to pay me back in a month.
            Months passed, and he never mentioned it. When I asked, he got angry and stopped talking to me. I lost the money and the friendship.
            From this experience, I learned an important lesson: only lend money you can afford to lose, and talk about it clearly at the start.
            Now I'm much more careful.
        """, listOf("1. The situation", "2. What happened", "3. The result", "4. The lesson", "5. What you do differently now"),
            listOf("When I was...,", "From this experience, I learned...", "Now I'm much more...", "I'll never... again."), """
            M|Which sentence states the lesson?|I learned that I should only lend money I can afford to lose.|He promised to pay.|Months passed.|The lesson is what you learned.
            M|Which sentence shows a change in behaviour?|Now I'm much more careful.|I was in college.|He got angry.|Now + present simple shows change.
            F|From this experience, I ___ an important lesson.|learned;learnt|learn a lesson.
            F|He promised to pay me ___.|back|pay back = return money.
            X|I learned that never trust strangers.|I learned never to trust strangers.;I learned that I should never trust strangers.|learn + to + verb or learn that + clause.
            O|Put the story in order.|Last year, I didn't study for my exam.;I thought it would be easy.;I failed and had to take it again.;I learned that preparation is important.;Now I always start studying early.|Situation, thought, result, lesson, change.
            P|Write about a mistake you made and the lesson you learned from it.|Last year, I bought a cheap phone online without reading the reviews. It stopped working after two weeks, and I couldn't get a refund. I learned that cheap isn't always good value. Now I always read reviews before I buy anything.|30|lesson:learned,learnt,lesson
            P|Write two sentences about advice you would give from your experience.|Always save some money every month. I learned this when I lost my job and had nothing.|15
            """),
    )
}
