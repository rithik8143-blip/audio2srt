package com.rithik.englishmastery.core.content.a2

/** A2 writing 41–50: reviews, opinions, comparisons, instructions and notices. */
internal object A2Writing5 {
    val all = listOf(
        A2Write("restaurant-review", "A restaurant review", "Food, service, price and a recommendation", """
            Green Leaf Café, Jubilee Hills ★★★★☆
            I went to Green Leaf Café with my sister last Sunday for lunch. It's a small, quiet place with lots of plants.
            The food was excellent. I had a vegetable sandwich and a mango smoothie, and both were fresh and tasty.
            The service was friendly, but a bit slow because there was only one waiter.
            The prices are reasonable: we paid six hundred rupees for two. I'd recommend it for a relaxed lunch.
        """, listOf("1. Name, place and star rating", "2. When and who with", "3. The food", "4. The service and atmosphere", "5. Price and recommendation"),
            listOf("I went to... last...", "The food was...", "The service was..., but...", "The prices are...", "I'd recommend it for..."), """
            M|Which sentence gives a recommendation?|I'd recommend it for a relaxed lunch.|The food was excellent.|I went last Sunday.|I'd recommend it for...
            M|Which sentence gives a balanced opinion?|The service was friendly, but a bit slow.|The service was terrible.|We paid six hundred.|but balances good and bad.
            F|The food was fresh and ___.|tasty;delicious|Adjectives for food.
            F|I'd ___ it for families.|recommend|recommend + it + for.
            X|The food was very much delicious.|The food was delicious.;The food was really delicious.|delicious is already strong: no 'very much'.
            O|Put the review in order.|Spice Hut ★★★☆☆;I went there for dinner with friends on Friday.;The biryani was tasty, but too oily.;The staff were very helpful.;It's a good place for big groups.|Name, visit, food, service, recommendation.
            P|Write a review of a restaurant or café you have been to. Include the food, service, price and your recommendation.|Paradise Biryani, Secunderabad. I went there with my family last Saturday. The chicken biryani was delicious and the portions were big. The service was quick, but the restaurant was very noisy. It costs about four hundred rupees per person. I'd recommend it for a family dinner.|35|recommend:recommend
            P|Write two sentences about a café: one good point and one bad point.|The coffee is excellent and not too expensive. However, there aren't enough seats at the weekend.|15|contrast:however,but
            """),
        A2Write("film-review", "A film or book review", "Story, characters and your opinion without spoilers", """
            I recently watched the Telugu film "Lucky Star". It's a comedy about a young man who wins a lottery but loses the ticket.
            The story is funny and fast, and the main actor is brilliant. The songs are catchy too.
            However, the second half is a bit too long, and the ending is easy to guess.
            Overall, it's a fun film for the whole family. I'd give it four stars out of five.
        """, listOf("1. Name and type", "2. What it's about (without the ending)", "3. What you liked", "4. What you didn't like", "5. Overall opinion and stars"),
            listOf("It's a comedy/thriller/drama about...", "The story is...", "However,...", "Overall,...", "I'd give it... stars."), """
            M|Which sentence says what the film is about?|It's a comedy about a young man who loses a lottery ticket.|I'd give it four stars.|The songs are catchy.|It's a... about...
            M|Which word introduces a final opinion?|Overall|However|Because|Overall = in general.
            F|It's a thriller ___ a missing child.|about|about + topic.
            F|___, the ending is easy to guess.|However|However introduces a negative point.
            X|The film was very interested.|The film was very interesting.|interesting = describes the film; interested = how you feel.
            O|Put the review in order.|Last week, I read 'The Guide' by R.K. Narayan.;It's about a tour guide who becomes a holy man.;The characters are very real.;However, the middle part is slow.;Overall, I'd recommend it.|Name, about, positive, negative, overall.
            P|Write a review of a film or book you liked. Say what it's about, what you liked, one weakness and your overall opinion.|I recently watched '3 Idiots'. It's a comedy-drama about three engineering students. The story is funny, but it also has an important message about education. The actors are excellent. However, it's quite long. Overall, it's one of my favourite films. I'd give it five stars.|35|opinion:overall,recommend,I think
            P|Write two sentences recommending a TV series to a friend.|You should watch this series. It's exciting, and every episode ends with a surprise.|12
            """),
        A2Write("opinion-paragraph", "An opinion paragraph", "Give your opinion with two reasons and an example", """
            Should students wear school uniforms? In my opinion, yes, they should.
            Firstly, uniforms make all students equal. Rich and poor children look the same, so nobody feels bad about their clothes.
            Secondly, uniforms save time and money. Parents don't need to buy lots of different clothes, and children don't spend time choosing what to wear.
            For these reasons, I think uniforms are a good idea.
        """, listOf("1. The question and your opinion", "2. First reason (Firstly,...)", "3. An example or detail", "4. Second reason (Secondly,...)", "5. Conclusion"),
            listOf("In my opinion,...", "Firstly,...", "Secondly,...", "For example,...", "For these reasons, I think..."), """
            M|Which phrase introduces your opinion?|In my opinion,|For example,|Secondly,|In my opinion = what I think.
            M|Which phrase introduces a conclusion?|For these reasons,|Firstly,|For example,|A conclusion sums up.
            F|___, uniforms make all students equal.|Firstly;First|Firstly = the first reason.
            F|___ example, they save money.|For|For example.
            X|According to me, homework is useful.|In my opinion, homework is useful.;I think homework is useful.|Use 'In my opinion' or 'I think'.
            O|Put the paragraph in order.|Is it better to live in a city? I think it is.;Firstly, there are more jobs.;For example, my cousin found a job in Hyderabad in a month.;Secondly, there are better hospitals.;For these reasons, I prefer city life.|Opinion, reason, example, reason, conclusion.
            P|Write an opinion paragraph: "Is it good for children to have mobile phones?" Give your opinion and two reasons.|In my opinion, children under twelve shouldn't have mobile phones. Firstly, they spend too much time on games and not enough time playing outside. Secondly, they can see things online that aren't suitable for them. For these reasons, I think parents should wait until their children are older.|40|linkers:firstly,secondly,first,second
            P|Write two sentences giving your opinion about working from home, with one reason.|I think working from home is a good idea. People save time because they don't have to travel.|15|opinion:I think,in my opinion
            """),
        A2Write("advantages", "Advantages and disadvantages", "Write a balanced paragraph about two sides", """
            Online shopping has both advantages and disadvantages.
            One advantage is that it's very convenient. You can buy things at any time, and they come to your door. Another advantage is that you can compare prices easily.
            On the other hand, there are some disadvantages. You can't touch or try things before you buy them. Also, delivery boxes create a lot of rubbish.
            In conclusion, online shopping is useful, but we should still use local shops sometimes.
        """, listOf("1. Introduce the topic", "2. Advantages (two)", "3. On the other hand: disadvantages (two)", "4. Your conclusion"),
            listOf("One advantage is that...", "Another advantage is...", "On the other hand,...", "One disadvantage is...", "In conclusion,..."), """
            M|Which phrase introduces the other side?|On the other hand,|For example,|Firstly,|On the other hand = contrast.
            M|Which phrase starts a conclusion?|In conclusion,|Another advantage is|Also,|In conclusion = to finish.
            F|One ___ is that it's cheap.|advantage|advantage = good point.
            F|___ the other hand, it can be lonely.|On|On the other hand.
            X|The advantage of city is more jobs.|One advantage of the city is that there are more jobs.;One advantage of living in a city is that there are more jobs.|One advantage of + noun + is that + clause.
            O|Put the paragraph in order.|Living in a hostel has good and bad points.;One advantage is that you make new friends.;Another is that you learn to be independent.;On the other hand, the food is often bad.;In conclusion, it's a good experience for students.|Topic, advantage, advantage, disadvantage, conclusion.
            P|Write a balanced paragraph about the advantages and disadvantages of having a car in a big city.|Having a car in a big city has advantages and disadvantages. One advantage is that you can travel whenever you want. Another advantage is that it's comfortable in bad weather. On the other hand, parking is difficult and petrol is expensive. In conclusion, a car is useful, but public transport is often easier.|45|contrast:on the other hand,however,but
            P|Write one advantage and one disadvantage of social media.|One advantage is that we can stay in touch with friends. However, it can waste a lot of time.|15|contrast:however,on the other hand,but
            """),
        A2Write("compare-two", "Comparing two things", "Compare two places, products or options and choose", """
            I'm deciding between two phones: the Star X and the Nova 5.
            The Star X is cheaper than the Nova 5, and its battery lasts longer. However, the Nova 5 has a better camera and a bigger screen.
            Both phones are light and look good, and both have a two-year guarantee.
            I take a lot of photos, so I'm going to buy the Nova 5, even though it's more expensive.
        """, listOf("1. What you're comparing", "2. Advantages of the first", "3. Advantages of the second", "4. What they have in common", "5. Your choice and reason"),
            listOf("... is cheaper than...", "... has a better... and a bigger...", "Both... have...", "... so I'm going to...", "even though..."), """
            M|Which sentence shows something they have in common?|Both phones have a two-year guarantee.|The Star X is cheaper.|I take photos.|Both = the two of them.
            M|Which sentence gives a choice with a reason?|I take a lot of photos, so I'm going to buy the Nova 5.|The Nova 5 is expensive.|Both are light.|so + result.
            F|The train is ___ than the bus.|faster;slower;cheaper|comparative + than.
            F|___ hotels have a pool.|Both|Both + plural noun.
            X|This phone is more better than that one.|This phone is better than that one.|better is already comparative.
            O|Put the comparison in order.|I'm choosing between two colleges.;College A is closer to my home.;College B has better teachers.;Both offer good sports facilities.;I'll choose College B because teaching is most important to me.|Topic, first, second, both, choice.
            P|Compare two places to go on holiday (or two jobs). Say what's better about each, what they have in common and which you choose.|I'm choosing between Goa and Kerala for my holiday. Goa is closer and cheaper, and it has more nightlife. Kerala is greener and quieter, and the food is better. Both have beautiful beaches. I want to relax, so I'm going to choose Kerala.|35|compare:than,both,more,better
            P|Write two sentences comparing tea and coffee.|Tea is lighter than coffee. Coffee is stronger, so I drink it when I'm tired.|12|compare:than
            """),
        A2Write("instructions", "Writing instructions", "Explain how to do something in clear steps", """
            How to make masala chai (for two cups)
            First, put one cup of water in a pan and add a small piece of crushed ginger and two cardamom pods.
            Next, bring the water to the boil and add two teaspoons of tea leaves. Let it boil for two minutes.
            Then, add one cup of milk and sugar to taste. Boil it again.
            Finally, strain the tea into cups and serve it hot. Be careful: the pan will be very hot!
        """, listOf("1. Title: How to...", "2. What you need (optional)", "3. Steps with First, Next, Then", "4. Final step", "5. A warning or tip"),
            listOf("First,...", "Next,...", "Then,...", "Finally,...", "Be careful:..."), """
            M|Which verb form do we use for instructions?|The imperative: Add the milk.|Past simple: Added the milk.|Present continuous: Adding the milk.|Instructions use the base verb.
            M|Which word introduces the last step?|Finally|First|Next|Finally = the last step.
            F|___, boil the water.|First|First = the first step.
            F|Be ___: the pan is hot.|careful|Be careful = warning.
            X|First you will adding the rice.|First, add the rice.|Use the imperative.
            O|Put the instructions in order.|How to send money on an app;First, open the app and log in.;Next, choose 'Send money'.;Then, enter the phone number and amount.;Finally, enter your PIN and press 'Pay'.|Title, first, next, then, finally.
            P|Write instructions for making something simple (an omelette, tea, a sandwich). Use First, Next, Then and Finally.|How to make an omelette. First, break two eggs into a bowl and add salt and pepper. Next, mix them well with a fork. Then, heat some oil in a pan and pour in the eggs. Finally, cook for two minutes, fold it and serve it hot.|35|steps:first,next,then,finally
            P|Write three steps explaining how to reach your house from the main road.|First, turn left at the petrol pump. Then, walk past the school. Finally, my house is the third one on the right.|20|steps:first,then,finally
            """),
        A2Write("notice", "Writing a notice or announcement", "Give clear information for a group of people", """
            NOTICE TO ALL RESIDENTS
            The water supply will be stopped on Saturday, 18 May, from 10 am to 4 pm because the water tank is being cleaned.
            Please store enough water for the day on Friday evening.
            The lift will also not work during this time.
            We are sorry for any inconvenience. For questions, please contact the office in Block A.
            Building Committee
        """, listOf("1. A clear title", "2. What, when and why", "3. What people should do", "4. Other information", "5. Apology/contact and who it's from"),
            listOf("NOTICE TO ALL...", "... will be... on... from... to...", "Please...", "We are sorry for any inconvenience.", "For questions, please contact..."), """
            M|Which is the most important information in a notice?|What, when and what people should do|A long story|Your personal feelings|Notices are short and clear.
            M|Which sentence tells people what to do?|Please store enough water on Friday evening.|The tank is being cleaned.|Building Committee.|Please + verb.
            F|The water supply ___ be stopped on Saturday.|will|will be + past participle.
            F|We are sorry for any ___.|inconvenience|standard phrase.
            X|All residents are requested to don't park here.|All residents are requested not to park here.;Please don't park here.|requested not to + verb.
            O|Put the notice in order.|NOTICE: OFFICE CLOSED;The office will be closed on Monday, 2 October, for Gandhi Jayanti.;It will open again on Tuesday at 9 am.;For urgent problems, please call 98480 12345.;Management|Title, what/when, more info, contact, from.
            P|Write a notice for your building or office about an event (a meeting, a cleaning day or a party). Include what, when, where and what people should do.|NOTICE TO ALL RESIDENTS. There will be a residents' meeting on Sunday, 12 June, at 6 pm in the community hall. We will discuss parking and security. Please come on time. Tea and snacks will be served. Building Committee|30|when:on,at,from
            P|Write a short notice saying the gym will be closed for repairs.|NOTICE: The gym will be closed from 5 to 7 August for repairs. Sorry for any inconvenience.|15
            """),
        A2Write("advert", "Writing an advert", "Sell or rent something with clear details", """
            FOR SALE: BICYCLE
            I'm selling my blue mountain bike because I'm moving abroad. It's two years old and in very good condition.
            It has 21 gears, new tyres and a comfortable seat. It's perfect for students or anyone who wants to stay fit.
            Price: 6,000 rupees (new price 11,000).
            Call or message Arjun on 98490 22233 after 6 pm. You can come and try it at the weekend.
        """, listOf("1. Title: FOR SALE / FOR RENT / WANTED", "2. What it is and why you're selling", "3. Condition and features", "4. Price", "5. Contact details and when"),
            listOf("FOR SALE:...", "It's... years old and in very good condition.", "It's perfect for...", "Price:...", "Call or message... after..."), """
            M|Which sentence describes the condition?|It's two years old and in very good condition.|Call Arjun.|Price: 6,000 rupees.|condition = how good it is now.
            M|Which information must an advert include?|How to contact you|Your life story|Your favourite colour|People need to contact you.
            F|It's in very good ___.|condition|in good condition.
            F|It's perfect ___ students.|for|perfect for + person.
            X|I am selling my sofa because I am shifting to Pune.|I am selling my sofa because I am moving to Pune.|move to a city.
            O|Put the advert in order.|FOR RENT: ROOM;A large room in a two-bedroom flat near the metro.;It has a bed, a wardrobe and a fan.;Rent: 7,000 rupees a month, including water.;Call Neha on 99887 66554.|Title, what, features, price, contact.
            P|Write an advert to sell something you don't need (a phone, furniture, books). Include condition, features, price and contact.|FOR SALE: STUDY TABLE. I'm selling my wooden study table because I'm moving house. It's three years old and in good condition. It has two drawers and a shelf. Price: 2,500 rupees. Call Priya on 98765 43210 after 5 pm.|30|price:price,rupees
            P|Write a short advert looking for a flatmate.|WANTED: FLATMATE. Female flatmate wanted for a two-bedroom flat in Kondapur. Rent: 9,000 rupees. Call Kavya on 99000 11122.|15
            """),
        A2Write("form-profile", "Filling in a profile", "Write about yourself for a form, website or class", """
            About me
            My name is Rohan Varma, and I'm twenty-six. I'm from Kakinada, but I live in Hyderabad now.
            I work as a software tester at a company in Hi-Tech City. I've been there for two years.
            In my free time, I like playing badminton, cooking and watching cricket.
            I joined this English course because I want to speak more confidently in meetings. My goal is to get a job abroad one day.
        """, listOf("1. Name, age, where you're from", "2. Where you live now", "3. Job or studies", "4. Free time", "5. Reasons and goals"),
            listOf("My name is..., and I'm...", "I'm from..., but I live in... now.", "I work as...", "In my free time, I like...", "My goal is to..."), """
            M|Which sentence gives a goal?|My goal is to get a job abroad one day.|I'm twenty-six.|I like cooking.|goal = something you want to achieve.
            M|Which sentence contrasts past and present place?|I'm from Kakinada, but I live in Hyderabad now.|I work in Hi-Tech City.|I like badminton.|but shows contrast.
            F|I'm ___ Kakinada.|from|from + place of origin.
            F|In my free time, I like ___ badminton.|playing|like + -ing.
            X|I am 26 years.|I am 26.;I'm twenty-six.;I am 26 years old.|years old, or just the number.
            O|Put the profile in order.|My name is Sana, and I'm thirty.;I'm from Bhopal.;I'm a nurse at a children's hospital.;I love reading and painting.;I want to improve my English for my work.|Name/age, origin, job, hobbies, goal.
            P|Write a short profile about yourself for a new class or website: name, place, job or studies, hobbies and goals.|My name is Anjali, and I'm twenty-two. I'm from Nellore, but I study in Chennai now. I'm in the last year of a nursing degree. In my free time, I like singing and watching films. My goal is to work in a big hospital.|35|goal:goal,want,would like,hope
            P|Write two sentences about why you are learning English.|I'm learning English because I need it for my job. I also want to travel and talk to people from other countries.|15|reason:because
            """),
        A2Write("future-plans-essay", "My plans for the future", "Use going to, will, would like and hope", """
            In the next five years, I hope to achieve three things.
            First, I'm going to finish my degree in accounting next year. After that, I'd like to work for a big company in Bengaluru.
            Second, I want to save money to buy a small flat for my parents. They have worked hard all their lives.
            Finally, I'd love to travel to Europe. I think I'll go to Switzerland first because I've seen it in so many films!
            I know it won't be easy, but I'll work hard.
        """, listOf("1. Introduce your plans", "2. First plan (going to)", "3. Second plan (want / would like)", "4. Third plan (hope / would love)", "5. A positive ending"),
            listOf("In the next five years, I hope to...", "I'm going to...", "I'd like to...", "I think I'll...", "I know it won't be easy, but..."), """
            M|Which sentence shows a fixed plan?|I'm going to finish my degree next year.|I'd love to travel.|I think I'll go.|going to = a plan you've decided.
            M|Which sentence is a hope or dream?|I'd love to travel to Europe.|I'm going to finish my degree.|I've seen it in films.|would love to = a wish.
            F|I ___ to buy a flat for my parents.|want;hope|want/hope + to + verb.
            F|I know it won't be easy, ___ I'll work hard.|but|but = contrast.
            X|In future I will to open a shop.|In the future, I will open a shop.;In the future, I'm going to open a shop.|will + base verb; in the future.
            O|Put the paragraph in order.|I have big plans for the future.;First, I'm going to learn to drive.;Then, I'd like to start my own small business.;One day, I hope to employ ten people.;It will be hard, but I believe I can do it.|Intro, plan, wish, hope, ending.
            P|Write about your plans for the next five years. Use going to, would like and hope.|In the next five years, I want to change my life. First, I'm going to complete a computer course. After that, I'd like to get a job in an IT company. I also hope to get married and buy a car. I know it will be difficult, but I'm ready to work hard.|45|future:going to,would like,I'd like,hope,will
            P|Write two sentences about something you're going to do next month.|Next month, I'm going to visit my cousin in Pune. We're going to go trekking in the hills.|15|future:going to
            """),
    )
}
