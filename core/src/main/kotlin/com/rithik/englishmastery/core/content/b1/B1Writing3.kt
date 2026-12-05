package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Write

/** B1 writing 22–31: reviews, reports and articles. */
internal object B1Writing3 {
    val all = listOf(
        A2Write("film-review", "A film review", "Describe a film and give a balanced opinion", """
            The Last Train Home
            If you're looking for a film that will make you laugh and cry, The Last Train Home is the perfect choice.
            The film tells the story of two elderly brothers who haven't spoken for twenty years. When their sister dies, they are forced to travel together by train across India to her funeral. On the journey, they slowly discover why they stopped talking and learn to forgive each other.
            The acting is excellent, especially Naseer Ali as the stubborn older brother. The photography is beautiful too, with stunning views of deserts, mountains and villages from the train window.
            However, the film is too long. The middle section, with several scenes at different stations, is slow, and I almost lost interest.
            Overall, it's a moving and funny film about family and forgiveness. I'd recommend it to anyone who enjoys character-driven stories, but not to people looking for action.
        """, listOf("1. Title and an opening sentence to catch the reader's attention", "2. What the film is about (without the ending)", "3. What was good: acting, photography, music", "4. What was not so good", "5. Overall opinion and who you'd recommend it to"),
            listOf("If you're looking for…, …", "The film tells the story of…", "The acting is excellent, especially…", "However, …", "Overall, …", "I'd recommend it to anyone who…"), """
            M|What should you NOT include in a film review?|The ending of the story|The main characters|Your opinion|Don't spoil the ending.
            M|Which sentence gives a balanced opinion?|The acting is excellent, but the film is too long.|It's the best film ever made.|It's terrible.|Mention positives and negatives.
            F|The film tells the ___ of two brothers.|story|'tell the story of'.
            F|I'd recommend it to anyone ___ enjoys comedies.|who|Relative pronoun for people.
            X|The film is about a family which live in Mumbai.|The film is about a family who live in Mumbai.|Use 'who' for people.
            O|Put the review in order.|If you love music, you'll love Rhythm.;It tells the story of a young drummer from a village.;The songs are fantastic.;However, the ending is predictable.;Overall, it's a feel-good film for the whole family.|Hook, story, positive, negative, recommendation.
            P|Write a review (8–10 sentences) of a film or series you have seen. Include the story, good points, one weakness and a recommendation.|If you enjoy mysteries, you should watch Silent Lake. The series tells the story of a young police officer who returns to her village to solve a crime. The acting is excellent, especially the main actress, and the music creates a lot of tension. Each episode ends with a surprise, so it's hard to stop watching. However, some of the characters are not very realistic. Overall, it's an exciting series. I'd recommend it to anyone who likes crime stories.|67
            P|Write two sentences: one good point and one weakness of a film, using 'However'.|The photography is stunning, and the music is beautiful. However, the story is quite slow in the middle.|15
            """),
        A2Write("restaurant-review", "A restaurant review", "Review food, service, atmosphere and value", """
            Spice Route, Indiranagar — 4/5
            I went to Spice Route last Saturday with three friends to celebrate a birthday, and we had a great evening.
            The restaurant specialises in food from Kerala, and the menu is full of dishes you rarely find in Bengaluru. We shared a delicious prawn curry, appam and a spicy chicken fry. The portions were generous, and everything tasted fresh.
            The atmosphere is relaxed, with soft lighting and traditional music. The staff were friendly and gave us good advice about what to order, although our food took almost forty minutes to arrive.
            Prices are a little higher than average — about 900 rupees per person — but I think it's worth it for the quality.
            Overall, I'd definitely go back, but I'd book a table in advance, as it gets very busy at weekends.
        """, listOf("1. Name, location and rating", "2. When and why you went", "3. The food: what you ate and what it was like", "4. Atmosphere and service", "5. Price and value", "6. Overall opinion and advice"),
            listOf("The restaurant specialises in…", "The portions were…", "The atmosphere is…", "The staff were…, although…", "It's worth it for…", "I'd definitely go back."), """
            M|Which sentence describes the atmosphere?|The atmosphere is relaxed, with soft lighting and traditional music.|The food was hot.|It costs 900 rupees.|Atmosphere = how the place feels.
            M|Which sentence talks about value?|It's a little expensive, but it's worth it for the quality.|The chef is young.|We went on Saturday.|Value = quality compared with price.
            F|The restaurant ___ in food from Kerala.|specialises;specializes|'specialise in'.
            F|The staff were friendly, ___ the food was slow.|although;but|Contrast.
            X|The food was very delicious and the service was very slowly.|The food was delicious, and the service was very slow.|'delicious' doesn't need 'very'; 'service was slow' (adjective).
            O|Put the review in order.|Green Leaf Café — 3/5;I had lunch there on Monday with a colleague.;The salads were fresh but quite small.;The service was quick and friendly.;Overall, it's fine for a quick lunch, but not cheap.|Name, visit, food, service, overall.
            P|Write a review (7–9 sentences) of a café or restaurant you know. Include food, atmosphere, service, price and your overall opinion.|Mama's Kitchen, Pune — 4/5. I had dinner at Mama's Kitchen last week with my family. It specialises in home-style Maharashtrian food. We ordered puran poli and a vegetable curry, which were both delicious. The atmosphere is simple but warm, and the owner chatted with us. The service was a bit slow because it was busy. Prices are very reasonable. Overall, I'd definitely go back.|55
            P|Write two sentences about the service and the price of a restaurant.|The staff were friendly and helpful, although the food took a long time to arrive. Prices are reasonable for the quality.|17
            """),
        A2Write("product-review", "An online product review", "Review something you bought and help other buyers", """
            Wireless earbuds — 3 stars
            I bought these earbuds a month ago, mainly for listening to podcasts on my way to work.
            The good: the sound quality is surprisingly good for the price, and they're very light and comfortable, even after a couple of hours. The case is small enough to fit in my pocket, and pairing with my phone took less than a minute.
            The not so good: the battery life is shorter than advertised. The box says six hours, but I usually get about four. The microphone is also quite weak, so people often can't hear me clearly on calls.
            Would I recommend them? If you mainly want to listen to music or podcasts and don't want to spend much, yes. But if you make a lot of calls, I'd look for a better model.
        """, listOf("1. Product name and rating", "2. When you bought it and what for", "3. Positive points", "4. Negative points (compare with what was advertised)", "5. Who you'd recommend it to"),
            listOf("I bought … mainly for…", "The good: …", "The not so good: …", "… is shorter/better than advertised.", "If you…, yes. But if you…, I'd…"), """
            M|What is the most useful information in a product review?|How it performs compared with what was promised|The colour of the box|Where you live|Compare reality with the advertisement.
            M|Which sentence helps a specific type of buyer?|If you make a lot of calls, I'd look for a better model.|Don't buy it.|Buy it now.|Say who it suits.
            F|The battery life is shorter ___ advertised.|than|Comparative + than.
            F|I bought them mainly ___ listening to podcasts.|for|'for + -ing' = purpose.
            X|The battery lasts less long than they say.|The battery doesn't last as long as they say.|Use 'not as long as' for comparison.
            O|Put the review in order.|Electric kettle — 4 stars;I bought it two months ago for my office.;It boils water very quickly and is easy to clean.;However, it's quite noisy.;I'd recommend it if you don't mind a little noise.|Product, use, positives, negative, recommendation.
            P|Write a review (6–8 sentences) of something you bought recently. Include good and bad points and who you'd recommend it to.|Backpack — 4 stars. I bought this backpack three months ago for college. It's very strong, and it has lots of pockets, including one for my laptop. It's also waterproof, which is great in the monsoon. However, the straps are quite thin, so it hurts my shoulders when it's heavy. I'd recommend it to students who don't carry too many books.|51
            P|Write two sentences comparing a product with what was advertised.|The advert says the battery lasts ten hours, but I only get about seven. However, the camera is even better than I expected.|19
            """),
        A2Write("short-report", "A short report", "Present findings and make recommendations", """
            Report on the college canteen survey
            Introduction
            The aim of this report is to present the results of a survey about the college canteen and to make recommendations for improvement. 120 students completed the survey in March.
            Findings
            Most students (70%) said that the food is good value. However, more than half complained about the long queues at lunchtime, and many said they often have to wait twenty minutes. Several students also mentioned that there are not enough healthy options, such as salads and fruit.
            Recommendations
            I would recommend opening a second counter between 12:30 and 1:30 to reduce queues. In addition, the canteen should offer at least two healthy meals every day.
            Conclusion
            Overall, students are happy with the canteen, but these changes would make it even better.
        """, listOf("1. Title", "2. Introduction: the aim and how you collected information", "3. Findings: the main results (use numbers)", "4. Recommendations: what should be done", "5. Short conclusion"),
            listOf("The aim of this report is to…", "Most students (…%) said that…", "However, more than half…", "I would recommend…", "In addition, … should…", "Overall, …"), """
            M|What is special about the layout of a report?|It uses headings like Introduction, Findings and Recommendations.|It starts with 'Dear friend'.|It is written as a poem.|Headings organise reports.
            M|Which sentence is a recommendation?|I would recommend opening a second counter at lunchtime.|70% of students liked the food.|The survey was in March.|Recommendations say what should be done.
            F|The ___ of this report is to present the survey results.|aim;purpose|'The aim of this report is to…'
            F|I would ___ offering more healthy meals.|recommend;suggest|'recommend + -ing'.
            X|Most of students said the food is good.|Most students said the food is good.|'most students' or 'most of the students'.
            O|Put the report in order.|Report on library use;The aim of this report is to look at how students use the library.;Most students use it mainly for studying, not borrowing books.;I would recommend adding more study tables.;Overall, the library is popular but needs more space.|Title, aim, findings, recommendation, conclusion.
            P|Write a short report (8–10 sentences) about a survey on how students in your class travel to college. Include an aim, findings with numbers, a recommendation and a conclusion.|Report on travel to college. The aim of this report is to present the results of a survey about how students travel to college. Thirty students answered the survey. Most students (60%) come by bus, and 25% come by motorbike. However, many bus users said that buses are crowded and often late. Only a few students walk or cycle. I would recommend asking the college to arrange a special bus in the morning. In addition, a safe place for bicycles would encourage more cycling. Overall, travel is a problem for many students.|78
            P|Write two findings from a survey using percentages, with 'However'.|Most employees (65%) said they enjoy working from home. However, almost half said they feel lonely sometimes.|14
            """),
        A2Write("article-hobby", "A magazine article about a hobby", "Write an engaging article that interests readers", """
            Why I Fell in Love with Gardening
            Have you ever eaten a tomato that you grew yourself? If not, you're missing one of life's simple pleasures!
            I started gardening two years ago, during a difficult time at work. A friend gave me a few chilli plants for my balcony, and I was surprised how much I looked forward to watering them every morning. Soon, my small balcony was full of pots: tomatoes, mint, spinach and even a small lemon tree.
            Gardening has taught me patience. You can't hurry a plant! It has also helped me relax. When I'm digging in the soil, I forget about my emails and deadlines.
            The best thing is that anyone can start. You don't need a big garden — a sunny window and a few pots are enough. Start with something easy, like herbs, and ask an experienced gardener for advice.
            So why not give it a try? You might discover a new passion, and you'll certainly enjoy your own fresh vegetables!
        """, listOf("1. An interesting title", "2. Opening: a question or surprising fact to catch attention", "3. How you started", "4. What the hobby gives you", "5. Advice for beginners", "6. Ending that speaks directly to the reader"),
            listOf("Have you ever…?", "I started … when…", "… has taught me…", "The best thing is that…", "Why not give it a try?"), """
            M|Which is the best opening for a magazine article?|Have you ever eaten a tomato you grew yourself?|This article is about gardening.|I am going to write about my hobby.|Catch the reader's interest with a question.
            M|How should a magazine article end?|With a sentence that speaks directly to the reader|With 'Yours faithfully'|With a list of statistics|Involve the reader.
            F|Gardening has ___ me patience.|taught|'teach' → taught.
            F|Why not give it a ___?|try;go|'give it a try'.
            X|I am gardening since two years.|I have been gardening for two years.|Present perfect continuous + 'for'.
            O|Put the article in order.|Running Changed My Life;Can running really make you happier?;I started running last year to lose weight.;Now it's the best part of my day.;Why not put on your trainers and try it?|Title, question, start, benefit, invitation.
            P|Write a magazine article (8–10 sentences) about a hobby you enjoy. Start with a question, describe how you started and what it gives you, and end by speaking to the reader.|Why Board Games Are Better Than Screens. When did you last spend an evening laughing with friends without a phone? I started playing board games last year, when a friend brought one to my birthday party. Now we meet every Friday to play. Board games have taught me to think strategically and to lose without getting angry! They also bring people together. The best thing is that you don't need to be an expert. Why not invite some friends and give it a try?|70
            P|Write an opening sentence for a magazine article that asks the reader a question.|Have you ever wondered why some people seem to have so much more energy than others?|13
            """),
        A2Write("article-place", "An article about a place", "Describe a place and why people should visit", """
            Hampi: A City of Stones and Stories
            Imagine a landscape covered in giant orange rocks, with ancient temples hidden between them and a green river running through the middle. This is Hampi, in Karnataka, and it's like nowhere else on earth.
            Five hundred years ago, Hampi was the capital of a powerful empire and one of the richest cities in the world. Today, its ruins are a UNESCO World Heritage Site. The most famous building is the Vittala Temple, with its stone chariot and musical pillars that make sounds when you tap them.
            The best way to explore is by bicycle, as the site is huge. Try to watch the sunset from Hemakuta Hill — the view of the temples glowing in the evening light is unforgettable.
            Visit between October and February, when the weather is cooler. And bring comfortable shoes: you'll be climbing a lot of rocks!
            Hampi is not just a place to see. It's a place to feel the history around you.
        """, listOf("1. Title", "2. Opening that helps the reader imagine the place", "3. Some background or history", "4. What to see and do", "5. Practical advice: when to go, what to bring", "6. A memorable final sentence"),
            listOf("Imagine…", "It's like nowhere else on earth.", "The most famous… is…", "The best way to explore is…", "Visit between…", "Don't forget to…"), """
            M|Which opening helps the reader imagine the place?|Imagine a landscape covered in giant orange rocks and ancient temples.|Hampi is in Karnataka.|I visited Hampi.|Use descriptive language.
            M|Which sentence gives practical advice?|Visit between October and February, when the weather is cooler.|It's very old.|The temples are beautiful.|Practical advice helps visitors plan.
            F|The best ___ to explore is by bicycle.|way|'the best way to…'
            F|It's like nowhere ___ on earth.|else|'nowhere else' = no other place.
            X|The temple was build five hundred years ago.|The temple was built five hundred years ago.|Passive: was built.
            O|Put the article in order.|Munnar: Green Hills and Cool Air;Imagine endless hills covered in tea gardens.;The town grew because of the British tea plantations.;Visit the tea museum and walk to the waterfalls.;Go between September and March for the best weather.|Title, imagine, history, things to do, advice.
            P|Write an article (8–10 sentences) about a place you love. Help the reader imagine it, give a little background, say what to do and give practical advice.|Kodaikanal: The Princess of Hill Stations. Imagine a quiet lake surrounded by misty hills and tall pine trees. Kodaikanal, in Tamil Nadu, was built as a summer town for British officials over a hundred years ago. Today, people come for the cool air and peaceful walks. You can hire a boat on the lake or walk to Pillar Rocks for amazing views. The best time to visit is between April and June. Don't forget to bring a warm jacket, as the evenings are cold!|70
            P|Write two sentences giving practical advice to visitors.|The best time to visit is between November and February, when it's cool and dry. Don't forget to bring comfortable shoes, because you'll walk a lot.|22
            """),
        A2Write("news-report", "A short news report", "Report an event clearly: who, what, where, when and why", """
            Students Plant 2,000 Trees Along Highway
            More than 300 students from five colleges in Nashik planted 2,000 trees along the Mumbai–Agra highway on Sunday.
            The event was organised by a local environmental group, Green Nashik, which aims to reduce pollution and provide shade for people who walk along the road. The students worked from 7 a.m. until noon, planting neem, mango and banyan trees.
            "We wanted to do something practical for our city," said Anjali Deshmukh, a 20-year-old engineering student. "In ten years, this road will look completely different."
            The trees will be watered by volunteers twice a week during the dry season. The group plans to plant another 3,000 trees before the monsoon.
        """, listOf("1. Headline", "2. First sentence: the main facts (who, what, where, when)", "3. Background and reasons", "4. A quote from someone involved", "5. What will happen next"),
            listOf("More than … took part in…", "The event was organised by…, which aims to…", "\"…,\" said…", "The group plans to…", "will be…"), """
            M|What should the first sentence of a news report include?|The main facts: who, what, where and when|A joke|The writer's opinion|News reports start with key facts.
            M|Why do news reports often include quotes?|To show the views of people involved|To make the report longer|To add the writer's opinion|Quotes add real voices.
            F|The event was ___ by a local environmental group.|organised;organized|Passive: was organised.
            F|The group ___ to plant another 3,000 trees.|plans;hopes|'plan to + verb'.
            X|More than 300 students were planting 2,000 trees on Sunday.|More than 300 students planted 2,000 trees on Sunday.|Past simple for a completed event.
            O|Put the news report in order.|Village School Opens New Library;A new library opened at Kalpur school on Monday.;It was built with money raised by parents.;"The children love it," said the head teacher.;The school plans to add computers next year.|Headline, main facts, background, quote, future.
            P|Write a short news report (6–8 sentences) about a local event (a festival, a clean-up, a sports day). Include a headline, the main facts, a quote and what will happen next.|Local Runners Raise Money for Hospital. More than 500 people took part in a charity run in Mysore on Sunday morning. The five-kilometre race was organised by the City Running Club to raise money for the children's hospital. Participants raised over two lakh rupees. "I'm so proud of our city," said organiser Ramesh Gowda. The club plans to make the run a yearly event.|54
            P|Write a headline and a first sentence for a news report about a new park opening in your town.|New Park Opens in City Centre. A new public park with a lake and a playground opened in the centre of Warangal on Saturday morning.|20
            """),
        A2Write("blog-post", "A blog post giving tips", "Share practical tips in a friendly, organised way", """
            5 Ways to Save Money as a Student
            Being a student is fun, but it can also be expensive! After two years of running out of money every month, I've finally learned how to manage my budget. Here are my top tips.
            1. Track everything. For one month, write down everything you spend. I was shocked to discover I was spending 1,500 rupees a month on snacks!
            2. Cook with friends. Taking turns to cook for a group is cheaper than eating out, and much more fun.
            3. Use student discounts. Many cinemas, bookshops and travel apps offer discounts — but you have to ask.
            4. Buy second-hand. Textbooks, bicycles and furniture are often half the price second-hand.
            5. Wait before you buy. If you want something that isn't essential, wait a week. Often, you'll realise you don't need it.
            What are your best money-saving tips? Share them in the comments!
        """, listOf("1. Catchy title", "2. Friendly introduction: why you're writing", "3. Tips in a numbered list, each with a short explanation or example", "4. An ending that invites readers to respond"),
            listOf("Here are my top tips.", "I was shocked to discover…", "… is cheaper than…", "If you…, …", "Share them in the comments!"), """
            M|Why is a numbered list useful in a blog post?|It makes tips easy to read and remember.|It makes the post look formal.|Blogs must use numbers.|Lists help readers scan quickly.
            M|Which sentence makes a tip more convincing?|I was shocked to discover I was spending 1,500 rupees a month on snacks!|Save money.|Money is important.|Personal examples convince readers.
            F|Cooking with friends is cheaper ___ eating out.|than|Comparative + than.
            F|Share your tips in the ___!|comments|Readers' replies on a blog.
            X|If you will wait a week, you will realise you don't need it.|If you wait a week, you'll realise you don't need it.|First conditional: if + present.
            O|Put the blog post in order.|4 Tips for Better Sleep;Do you often wake up tired? Here's what helped me.;1. Go to bed at the same time every night.;2. Put your phone in another room.;What helps you sleep? Tell me in the comments!|Title, introduction, tip, tip, invitation.
            P|Write a blog post (8–10 sentences) with four tips about something you know well (studying, cooking, travelling cheaply, staying healthy). Give an example for at least one tip.|4 Tips for Travelling on a Small Budget. I love travelling, but I don't have much money, so I've learned a few tricks. 1. Travel by night train to save the cost of a hotel. 2. Stay in hostels or homestays, which are cheaper and friendlier. 3. Eat where local people eat. Last year in Kolkata, I had amazing food for just 80 rupees. 4. Walk as much as you can. What are your best tips? Share them in the comments!|65
            P|Write one tip with a short explanation or example.|Buy second-hand textbooks. Last year, I saved over two thousand rupees by buying books from older students.|14
            """),
        A2Write("description-person", "Describing a person you admire", "Describe someone's character with examples", """
            The Most Generous Person I Know
            The person I admire most is my grandmother, Kamala. She is eighty-two, small and grey-haired, with the brightest smile you've ever seen.
            What I admire most about her is her generosity. Although she never had much money, she always shared whatever she had. When I was a child, she used to cook extra food every day for a neighbour who lived alone. She still does it today.
            She is also incredibly patient. She taught me to read when I was struggling at school, sitting with me for an hour every evening without ever getting annoyed.
            Finally, she has a great sense of humour. Even when she was in hospital last year, she made the nurses laugh with her stories.
            She has taught me that kindness doesn't depend on how much you have. I hope I can be like her one day.
        """, listOf("1. Who the person is and a short physical description", "2. First quality with an example", "3. Second quality with an example", "4. Third quality with an example", "5. What they have taught you"),
            listOf("The person I admire most is…", "What I admire most about him/her is…", "Although…, …", "For example, …", "He/She has taught me that…"), """
            M|What makes a description of a person interesting?|Examples that show their qualities|A list of adjectives only|Their exact height and weight|Show, don't just tell.
            M|Which sentence shows a quality with an example?|She is patient — she taught me to read every evening for a year.|She is nice.|She is patient and kind and good.|Support qualities with examples.
            F|What I admire most ___ her is her generosity.|about|'admire about someone'.
            F|___ she never had much money, she always shared.|Although|Contrast.
            X|She has a great humour.|She has a great sense of humour.|'a sense of humour'.
            O|Put the description in order.|The person I admire most is my teacher, Mr Joseph.;He is tall, with grey hair and glasses.;What I admire most is his patience.;For example, he explains things again and again until we understand.;He has taught me never to give up.|Introduction, appearance, quality, example, lesson.
            P|Write a description (8–10 sentences) of a person you admire. Describe them briefly and give two qualities, each with an example. Say what they have taught you.|The person I admire most is my uncle, Ravi. He is a tall, quiet man who works as a doctor in a small town. What I admire most about him is his dedication. He often works late into the night, and he never refuses to see a patient. He is also very humble. Although he is respected by everyone, he never talks about himself. He has taught me that helping others is more important than money.|64
            P|Write two sentences describing one quality of a person with an example.|My best friend is very loyal. When I was ill for a month, she visited me every day and brought me notes from class.|20
            """),
        A2Write("description-event", "Describing a festival or celebration", "Describe an event so the reader can imagine it", """
            Onam in My Village
            Onam is the biggest festival in Kerala, and in my village it's the most exciting time of the year.
            Preparations start ten days before. Every morning, children and women make a pookalam, a beautiful circle of flower petals, in front of each house. Each day the design gets bigger and more colourful.
            On the main day, the whole family wears new clothes and gathers for the Onam sadya, a huge meal served on banana leaves. There can be more than twenty dishes, from crispy banana chips to sweet payasam, and we always eat with our hands.
            In the afternoon, there are games and competitions, and everyone goes to the river to watch the snake-boat race. The sound of drums and the shouts of the rowers are unforgettable.
            For me, Onam is not only about food and fun. It's the one time of the year when my whole family is together.
        """, listOf("1. Name the event and say why it's special", "2. Preparations", "3. The main day: what people wear, eat and do (use sense words)", "4. Another activity or tradition", "5. What it means to you"),
            listOf("… is the biggest… in…", "Preparations start…", "On the main day, …", "The sound/smell of… is unforgettable.", "For me, … is not only about…"), """
            M|Which sentence uses the senses to describe the event?|The sound of drums and the shouts of the rowers are unforgettable.|The festival is in August.|It's a festival.|Sense words help the reader imagine.
            M|How should you end a description of a festival?|By saying what it means to you|With a list of dates|With an apology|A personal ending is memorable.
            F|Preparations ___ ten days before the festival.|start;begin|Present simple for traditions.
            F|The whole family gathers ___ a huge meal.|for|'gather for'.
            X|On the main day, everyone are wearing new clothes.|On the main day, everyone wears new clothes.|'everyone' takes a singular verb; present simple for traditions.
            O|Put the description in order.|Diwali is my favourite festival.;Weeks before, we clean and decorate the house.;On the evening of Diwali, we light hundreds of lamps.;Then we share sweets with our neighbours.;For me, it's a time of light and togetherness.|Introduction, preparation, main event, tradition, meaning.
            P|Write a description (8–10 sentences) of a festival or celebration in your area. Describe the preparations, the main day and what it means to you.|Pongal is the most important festival in my village in Tamil Nadu. Preparations start a week before, when we clean and paint our houses. On the main day, we cook sweet pongal in a new clay pot outside the house. When the rice boils over, everyone shouts 'Pongalo Pongal!' We also decorate the cows with flowers and bells. In the evening, the whole village watches traditional games. For me, Pongal is a time to thank nature and to be with my family.|69
            P|Write two sentences describing a festival using sense words (sounds, smells, colours).|The streets are full of the smell of sweets and the sound of drums. Houses are decorated with bright orange and yellow flowers.|19
            """),
    )
}
