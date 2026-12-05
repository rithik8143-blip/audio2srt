package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 Organizing Thoughts steps 1–10 (lesson ids ot-b1-*). */
internal object B1OrganizingSteps1 {
    val all = listOf(
        A2Step("paragraph-unity", "One paragraph, one main idea", "Keep every sentence on topic", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Unity", "A good paragraph talks about ONE main idea. Every sentence must support that idea. A sentence about something else — even if it's true — breaks the paragraph.",
                "Main idea: Cycling is good for your health.", "✓ It strengthens your heart.", "✗ My cousin bought a red bicycle last year. | A true fact, but it doesn't support the main idea."),
                Sec("Check your paragraph", "Read each sentence and ask: does this help explain the main idea? If not, delete it or move it to another paragraph.",
                    "Main idea: Our office canteen needs improvement.", "Support: The food is often cold. The queues are long. There aren't enough tables.")), """
            M|Main idea: 'Mumbai is an expensive city.' Which sentence does NOT belong?|Mumbai has a famous film industry.|Rents are very high, even for small flats.|Eating out costs much more than in small towns.|Off-topic: films, not cost.
            M|Main idea: 'Regular exercise improves your mood.' Which sentence does NOT belong?|Gyms are often busy in January.|Exercise releases chemicals that make us feel happy.|A short walk can reduce stress.|Off-topic.
            M|Main idea: 'Our new neighbours are very friendly.' Which sentence does NOT belong?|Our building was built in 1995.|They invited us for dinner in their first week.|They always say hello in the lift.|Off-topic.
            M|What is a paragraph with 'unity'?|Every sentence supports one main idea.|Every sentence is short.|It has many different ideas.|Unity = one idea.
            O|Put the paragraph in order.|Working from home has several advantages.;Firstly, you save time because you don't travel.;Secondly, you can work in a quiet place.;Finally, you can spend more time with your family.|Main idea, then supports.
            O|Put the paragraph in order.|My grandfather is the calmest person in our family.;He never shouts, even when we break things.;He listens to everyone's problems for hours.;He taught me that patience solves most problems.|Main idea, supports, conclusion.
            O|Put the paragraph in order.|Street food in Kolkata is amazing.;You can find kathi rolls on almost every corner.;The puchkas are spicy and very cheap.;No visit to the city is complete without trying them.|Main idea, examples, conclusion.
            F|The ___ idea of a paragraph is what the whole paragraph is about.|main|main idea.
            F|A sentence that does not support the main idea is ___-topic.|off|off-topic.
            F|Each paragraph should have ___ main idea.|one|One main idea.
            F|If a sentence is off-topic, you should ___ it or move it.|delete;remove|Remove off-topic sentences.
            W|Write the main idea in one sentence. Trains are cheap. You can sleep on them. You see beautiful views. They are safer than roads.|Trains are a great way to travel.|4
            W|Write the main idea in one sentence. The bus is always late. It is very crowded. The tickets are expensive. The seats are dirty.|The local bus service is poor.|3
            W|Write a sentence that supports this main idea. Learning to cook is useful.|You can save money by eating at home.|4
            W|Write it in one or two sentences — Main idea: Dogs are good pets. Support: They are loyal. They protect the house.|Dogs are good pets because they are loyal and they protect the house.|7
            W|Write it in one or two sentences — Main idea: My job is stressful. Support: long hours, difficult clients.|My job is stressful because of the long hours and difficult clients.|7
            M|Main idea: 'Exercise is good for you.' Which sentence supports it best?|It makes your heart stronger.|My brother is an engineer.|Gyms are expensive in Delhi.|A support must explain the main idea.
            W|Write a main idea about your city and two sentences that support it.|My city is a great place for families. There are many parks and safe playgrounds. The schools are also very good.|20
            W|Write a main idea about your job or studies and two supporting sentences.|My course is very practical. We do a project every month. We also visit real companies.|16
            P|Write a paragraph (5 sentences) about why people should read more. Keep every sentence on topic.|People should read more books. Reading improves our vocabulary and our writing. It also helps us relax after a busy day. Books teach us about other cultures and ideas. For these reasons, everyone should read for at least twenty minutes a day.|40|Topic words: read, reading, books
            P|Write a paragraph (5 sentences) about the advantages of living in a village. Don't include off-topic sentences.|Living in a village has many advantages. The air is clean and the streets are quiet. Food is fresh because it comes from local farms. People know each other and help their neighbours. That's why many people dream of living in a village.|40|Topic words: village, villages
            """),
        A2Step("topic-sentence-b1", "Strong topic sentences", "Topic + what you will say about it", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Topic + controlling idea", "A strong topic sentence has two parts: the TOPIC and what you will say about it (the controlling idea). It tells the reader what to expect.",
                "Weak: This paragraph is about my town.", "Strong: My town is a peaceful place to raise children.", "Strong: Online classes have three big disadvantages."),
                Sec("Not too general, not too narrow", "Too general: India is big. Too narrow (a detail): My bus leaves at 7.15. Just right: Public transport in my city needs improvement.",
                    "✗ I will talk about food. | Say what about food: Indian street food is cheap, tasty and varied.")), """
            M|Which is the strongest topic sentence?|Learning a second language opens many doors.|This paragraph is about languages.|I will write about languages now.|Topic + controlling idea.
            M|Which topic sentence is too narrow?|My bus leaves at 7.15 every morning.|Public transport in my city needs improvement.|Buses are the most popular transport in my town.|A detail, not a main idea.
            M|Which topic sentence is too general?|People are different.|Living abroad teaches you independence.|Moving to a new city can be lonely at first.|Too general.
            M|Which sentence best introduces a paragraph about problems with social media?|Social media can harm young people in several ways.|Many people use Instagram.|I joined Facebook in 2012.|Topic + controlling idea.
            F|A strong topic sentence has a topic and a ___ idea.|controlling|controlling idea.
            F|The topic sentence is usually the ___ sentence in a paragraph.|first|First sentence.
            F|'Online shopping saves time and money.' The topic is online ___.|shopping|Topic.
            F|'Online shopping saves time and money.' The controlling idea is that it saves time and ___.|money|Controlling idea.
            O|Put the paragraph in order.|Cooking at home has many benefits.;It is much cheaper than eating out.;You also know exactly what goes into your food.;In addition, cooking together brings families closer.|Topic sentence first.
            O|Put the paragraph in order.|My first job taught me three important lessons.;First, I learnt to be on time.;Second, I learnt to ask for help.;Most importantly, I learnt to take responsibility.|Topic sentence first.
            W|Make this topic sentence stronger. This paragraph is about my school.|My school had excellent teachers.|3
            W|Make this topic sentence stronger. I'm going to write about smartphones.|Smartphones have changed the way we communicate.|4
            W|Write a topic sentence for these supports. ...the beaches are clean; ...the seafood is delicious; ...the people are friendly.|Goa is a wonderful place for a holiday.|4
            W|Write a topic sentence for these supports. ...you save money; ...you get exercise; ...you help the environment.|Cycling to work has many benefits.|3
            W|Write it in one or two sentences — Topic: festivals. Controlling idea: they bring families together.|Festivals bring families together.|3
            W|Write it in one or two sentences — Topic: my grandfather. Controlling idea: he is the hardest-working person I know.|My grandfather is the hardest-working person I know.|5
            X|I will now write about the problems of traffic.|Traffic causes several serious problems in our city.;Traffic in our city causes many problems.|Don't announce; state the idea.
            W|Write two strong topic sentences: one about your favourite season and one about technology.|Winter is my favourite season because of the festivals. Technology has made learning easier for students.|16
            W|Write a topic sentence for a paragraph about why you like your job (or studies).|I enjoy my job because I learn something new every day.|10
            P|Write a paragraph (5 sentences) that starts with a strong topic sentence about the benefits of walking.|Walking every day has many benefits. It keeps your heart healthy and helps you control your weight. It is also free and you can do it anywhere. Many people find that walking reduces stress. For these reasons, walking is one of the best habits you can have.|45|Topic words: walk, walking
            P|Write a paragraph (5 sentences) that starts with a strong topic sentence about a person you admire.|My mother is the strongest person I know. She raised three children while working full-time. She never complained, even when life was hard. She always found time to help our neighbours. I hope I can be as strong as her one day.|40|Topic words: she, her, mother, father, he
            """),
        A2Step("supporting-layers", "Supporting ideas: reason, explanation, example", "Develop each point fully", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("Three layers", "A strong support has layers: a REASON (why), an EXPLANATION (how / what it means), and an EXAMPLE (a real case).",
                "Reason: Public transport reduces pollution.", "Explanation: When people take the metro, there are fewer cars on the road.", "Example: Delhi's metro removes thousands of cars every day."),
                Sec("Signal words", "Reason: because, the main reason is. Explanation: this means that, in other words. Example: for example, for instance, such as.",
                    "This means that families have more time together.", "For instance, my neighbour saves two hours a day.")), """
            M|Which sentence is an EXAMPLE?|For example, my cousin learnt coding online in six months.|Online courses are useful.|This means that anyone can study at home.|For example = example.
            M|Which sentence is an EXPLANATION?|This means that students can study at their own speed.|Online courses are popular.|For instance, Coursera has thousands of courses.|This means = explanation.
            M|What is the best order for a support?|Reason → explanation → example|Example → reason → explanation|Explanation → example → reason|Reason first.
            M|Which signal word introduces an example?|for instance|this means that|because|for instance = example.
            O|Put the support in order.|Reading improves your vocabulary.;When you read, you meet new words in context.;This means you remember them more easily.;For example, I learnt the word 'stubborn' from a novel.|Reason, explanation, explanation, example.
            O|Put the support in order.|Team sports teach cooperation.;Players must work together to win.;In other words, you learn that the team is more important than you.;For instance, a cricket captain must think about every player.|Reason, explanation, restating, example.
            O|Put the support in order.|Saving money early is a smart idea.;Small amounts grow over many years.;This means you can retire comfortably.;For example, saving 1,000 rupees a month from age 25 can grow into lakhs.|Reason, explanation, result, example.
            F|___ means that people can work from anywhere.|This|This means that = explanation.
            F|For ___, my sister works from home three days a week.|example;instance|example.
            F|The main ___ is that it saves time.|reason|The main reason.
            F|In other ___, the city is too crowded.|words|In other words = explanation.
            W|Add an explanation with 'This means that'. Smartphones have maps.|This means that we rarely get lost.|4
            W|Add an example with 'For example'. Many Indian dishes are vegetarian.|For example, dal, paneer and dosa are all vegetarian.|5
            W|Add a reason with 'because'. I prefer living in a small town.|I prefer living in a small town because life is calmer.|6
            W|Write it in one or two sentences — Reason: Exercise improves sleep. Example: I sleep better after yoga.|Exercise improves sleep. For example, I sleep much better after yoga.|6
            W|Write it in one or two sentences — Reason: Pets are good for children. Explanation: they teach responsibility.|Pets are good for children because they teach responsibility.|5
            X|For example, reading is good. Reading improves your vocabulary.|Reading is good because it improves your vocabulary. For example, I learnt many new words from novels.|Reason first, then example.
            W|Write a reason, an explanation and an example for: 'Learning English helps your career.'|Learning English helps your career. Many companies need staff who can talk to international clients. For example, my friend got a promotion after improving her English.|25
            W|Write a reason and an example for: 'Public transport is better than driving.'|Public transport is better than driving because it reduces pollution. For example, one bus can replace forty cars.|18
            P|Write a paragraph (5–6 sentences) about one benefit of learning to cook. Include a reason, an explanation and an example.|Learning to cook is a valuable skill. The main reason is that it helps you eat healthily. When you cook, you control how much oil, salt and sugar you use. This means you can avoid many health problems. For example, my father started cooking last year and lost eight kilos. Everyone should learn at least a few simple dishes.|50|Topic words: cook, cooking
            P|Write a paragraph (5–6 sentences) about one disadvantage of social media. Include a reason, an explanation and an example.|Social media can damage our concentration. The main reason is that apps are designed to keep us scrolling. This means we check our phones every few minutes. As a result, it becomes difficult to focus on work or study. For example, I once spent three hours on videos when I should have been studying. We need to control our screen time.|50|Topic words: social, phone, phones, apps
            """),
        A2Step("for-against", "For and against", "Present both sides of an issue fairly", listOf("comparison"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. Introduction: the question. 2. Arguments FOR (with reasons). 3. Arguments AGAINST. 4. Conclusion: a balanced view or your opinion.",
                "Should students wear school uniforms?", "On the one hand, uniforms make everyone equal.", "On the other hand, they limit students' self-expression.", "Overall, I believe the advantages are greater."),
                Sec("Linkers", "For: One advantage is..., Another benefit is..., Moreover... Against: However..., On the other hand..., One disadvantage is... Conclusion: Overall..., To sum up..., All things considered...",
                    "One advantage of living alone is freedom.", "However, it can be expensive.")), """
            M|What comes first in a for-and-against text?|An introduction to the question|The conclusion|Only arguments against|Introduction first.
            M|In a for-and-against text, which linker introduces the opposite view?|On the other hand|Moreover|For example|Contrast linker.
            M|In a for-and-against text, which linker best starts the conclusion?|Overall|Firstly|Another advantage|Conclusion linker.
            M|What does a balanced text do?|It shows both advantages and disadvantages.|It shows only advantages.|It tells a story.|Balance = both sides.
            O|Put the text in order.|Should children have smartphones?;On the one hand, phones help children stay in touch with their parents.;On the other hand, they can be addictive and distract from homework.;Overall, I think children should have phones, but with clear rules.|Question, for, against, conclusion.
            O|Put the text in order.|Many people now work from home.;One advantage is that they save time and money on travel.;However, some people feel lonely without colleagues.;To sum up, working from home suits some people but not everyone.|Intro, advantage, disadvantage, conclusion.
            O|Put the text in order.|Is it better to rent or to buy a home?;Buying is a good long-term investment.;However, it requires a lot of money at the start.;All things considered, renting is wiser for young people.|Question, for, against, conclusion.
            F|One ___ of city life is that there are more jobs.|advantage;benefit|Advantage.
            F|On the ___ hand, cities are noisy and polluted.|other|On the other hand.
            F|___ advantage is the wide choice of entertainment.|Another|Another advantage.
            F|To ___ up, there are good and bad points.|sum|To sum up.
            W|Write an argument AGAINST. Topic: Homework for young children. FOR: It helps them practise.|However, too much homework leaves no time for play.|5
            W|Write an argument FOR. Topic: Learning a musical instrument. AGAINST: It takes a lot of time.|One advantage is that it improves concentration.|4
            W|Write a balanced conclusion. Topic: Online shopping. FOR: convenient. AGAINST: you can't touch the products.|Overall, online shopping is convenient, but it is better to buy some things in shops.|9
            W|Write it in one or two sentences — Advantage: Cars are fast. Disadvantage: Cars pollute the air.|One advantage of cars is that they are fast. On the other hand, they pollute the air.|10
            W|Write it in one or two sentences — For: Uniforms are cheap. Against: Uniforms are boring.|On the one hand, uniforms are cheap. On the other hand, they are boring.|8
            X|Overall, in conclusion, to sum up, I think both sides are good.|Overall, I think both sides have good points.;To sum up, both sides have good points.|Use one conclusion linker.
            W|Write one advantage and one disadvantage of living with your parents as an adult.|One advantage is that you save money on rent. On the other hand, you have less privacy.|16
            W|Write a balanced conclusion for 'Should people work four days a week?'|Overall, a four-day week could make people happier, but it may not work for every business.|14
            P|Write a for-and-against paragraph (6 sentences): 'Is it a good idea to have a part-time job while studying?'|Many students want a part-time job while they study. On the one hand, a job gives them money and useful experience. It also teaches them to manage their time. On the other hand, working can leave less time for studying and rest. Some students' marks fall as a result. Overall, a part-time job is a good idea if the hours are limited.|55|Linkers: on the one hand, on the other hand, however, overall, to sum up
            P|Write a for-and-against paragraph (6 sentences): 'Should mobile phones be allowed in schools?'|Some people think mobile phones should be allowed in schools. One advantage is that students can contact their parents in an emergency. Phones can also be useful for research in class. However, they can distract students from lessons. Some students may also use them to cheat in tests. To sum up, phones should be allowed but kept switched off during lessons.|55|Linkers: however, on the other hand, to sum up, overall
            """),
        A2Step("opinion-text", "Opinion paragraphs and short essays", "Clear opinion, reasons, examples, conclusion", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. State your opinion clearly (In my opinion..., I strongly believe...). 2. Reason 1 + example. 3. Reason 2 + example. 4. Conclusion: repeat your opinion in new words.",
                "In my opinion, every child should learn to swim.", "Firstly, swimming can save lives.", "Secondly, it is excellent exercise.", "For these reasons, I believe swimming lessons should be compulsory."),
                Sec("Opinion language", "I think / believe / feel that..., In my view..., Personally, I..., I'm convinced that... For a strong view: I strongly believe..., There's no doubt that...",
                    "Personally, I prefer living in a small town.", "✗ In my opinion, I think that... | Use one opinion phrase.")), """
            M|What should the first sentence of an opinion paragraph do?|State your opinion clearly.|Give a long example.|Ask many questions.|Opinion first.
            M|Which is the best conclusion?|For these reasons, I believe every town needs a public library.|Libraries have books.|My cousin visited a library once.|Repeat the opinion.
            M|Which phrase shows a strong opinion?|I strongly believe that...|I'm not sure, but maybe...|Some people say...|Strong opinion.
            M|Which sentence is correct?|In my opinion, the film was too long.|In my opinion, I think the film was too long.|In my opinion I think that, the film was too long.|One opinion phrase.
            O|Put the paragraph in order.|In my opinion, every school should have a garden.;Firstly, children learn where food comes from.;Secondly, gardening teaches patience and teamwork.;For these reasons, I believe school gardens are a great idea.|Opinion, reason 1, reason 2, conclusion.
            O|Put the paragraph in order.|I strongly believe that public transport should be free.;This would reduce traffic and pollution.;It would also help poor families save money.;Therefore, free public transport would benefit everyone.|Opinion, reasons, conclusion.
            O|Put the paragraph in order.|Personally, I think reading is better than watching TV.;Reading improves your imagination.;For example, you create the characters in your head.;That's why I always choose a book over a screen.|Opinion, reason, example, conclusion.
            F|In my ___, smoking should be banned in all public places.|opinion;view|In my opinion.
            F|___, I prefer working in the morning.|Personally|Personally = my opinion.
            F|For these ___, I believe we need more parks.|reasons|For these reasons.
            F|There's no ___ that exercise is good for you.|doubt|There's no doubt that.
            W|Write an opinion sentence. Topic: Should people eat less meat?|In my opinion, people should eat less meat.|4
            W|Add a reason with 'Firstly'. In my opinion, teenagers should do household chores.|Firstly, chores teach them responsibility.|3
            W|Write a conclusion that repeats this opinion in new words. I think everyone should learn first aid.|For these reasons, I believe first aid should be taught to everyone.|7
            W|Write it in one or two sentences — Opinion: Holidays are important. Reason: People need rest.|In my opinion, holidays are important because people need rest.|6
            W|Write it in one or two sentences — Opinion: Plastic bags should be banned. Reason: They harm animals.|I think plastic bags should be banned because they harm animals.|6
            X|In my opinion, I personally think that exams are useful.|In my opinion, exams are useful.;Personally, I think exams are useful.|One opinion phrase.
            W|Write your opinion on 'Should children learn a second language at school?' with one reason.|In my opinion, every child should learn a second language because it helps them understand other cultures.|16
            W|Write a conclusion for an opinion paragraph about why cities need more trees.|For these reasons, I strongly believe our cities need many more trees.|10
            P|Write an opinion paragraph (6 sentences): 'Is it better to live in a city or in the countryside?'|Personally, I think it is better to live in the countryside. Firstly, the air is cleaner and life is healthier. For example, my uncle's cough disappeared after he moved to a village. Secondly, life is calmer and less stressful. People have more time for family and friends. For these reasons, I would choose the countryside over the city.|55|Opinion: believe, opinion, think, personally
            P|Write an opinion paragraph (6 sentences): 'Should people be allowed to use mobile phones while driving?'|I strongly believe that people should never use mobile phones while driving. Firstly, it is very dangerous. Drivers who look at their phones cannot see the road. Secondly, it puts other people's lives at risk too. For example, many accidents happen because drivers are texting. Therefore, using a phone while driving should be strictly banned.|55|Opinion: believe, opinion, think, personally
            """),
        A2Step("problem-solution-b1", "Problem, causes and solutions", "Analyse a problem and recommend action", listOf("cause-effect"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. Describe the problem. 2. Explain the causes. 3. Suggest solutions. 4. Recommend the best one and say why.",
                "Problem: Many young people feel stressed.", "Causes: exam pressure, social media, little sleep.", "Solutions: shorter screen time, sport, talking to someone.", "Recommendation: Schools should offer counselling."),
                Sec("Useful language", "The main cause is..., This is caused by..., One solution would be to..., Another option is..., The best solution is... because...",
                    "One solution would be to plant more trees.", "The best solution is to improve public transport because it helps everyone.")), """
            M|What comes after describing the problem?|Its causes|The conclusion|A joke|Causes come next.
            M|Which phrase introduces a solution?|One solution would be to...|The main cause is...|This is caused by...|Solution language.
            M|Which phrase introduces a cause?|This is caused by...|One option is...|I recommend...|Cause language.
            M|What should a recommendation include?|The best solution and why|Only the problem|A list of causes|Recommendation + reason.
            O|Put the text in order.|Traffic jams are a big problem in our city.;The main cause is that too many people drive alone.;One solution would be to improve the bus service.;The best solution is car-sharing because it costs nothing.|Problem, cause, solution, recommendation.
            O|Put the text in order.|Many students fall asleep in class.;This is caused by late nights on their phones.;Schools could start a little later.;However, the best solution is to keep phones out of bedrooms.|Problem, cause, solution, best solution.
            O|Put the text in order.|Our office kitchen is always dirty.;People leave cups and plates in the sink.;One option is to hire a cleaner.;A cheaper solution would be a cleaning rota for the team.|Problem, cause, option, better option.
            F|The main ___ of the problem is poor planning.|cause;reason|main cause.
            F|One ___ would be to plant more trees.|solution;option|solution.
            F|The flooding is ___ by blocked drains.|caused|caused by.
            F|The ___ solution is to recycle more, because it is cheap and easy.|best|best solution.
            W|Write a cause. Problem: The river in our town is very dirty.|The main cause is that factories put waste into it.|6
            W|Write a solution. Problem: Many people in our area are unfit.|One solution would be to open a free outdoor gym.|6
            W|Write a recommendation with a reason. Solutions for noisy neighbours: talk to them, call the police, move house.|The best solution is to talk to them first because it is friendly and free.|9
            W|Write it in one or two sentences — Problem: Too much plastic. Solution: Use cloth bags.|There is too much plastic in our town. One solution would be to use cloth bags.|9
            W|Write it in one or two sentences — Problem: Long queues at the hospital. Cause: Too few doctors.|There are long queues at the hospital because there are too few doctors.|7
            X|One solution would be build more schools.|One solution would be to build more schools.|would be TO + verb.
            W|Describe a problem in your area and its main cause in two sentences.|Our street floods every monsoon. The main cause is that the drains are always blocked with plastic.|16
            W|Suggest two solutions to stress at work and recommend one.|One solution would be shorter working hours. Another option is regular breaks. The best solution is regular breaks because they are easy to start.|20
            P|Write a problem-solution paragraph (6 sentences) about too much screen time among children.|Many children spend too much time on screens. This is caused by games and videos that are designed to be addictive. As a result, children sleep less and play outside less. One solution would be to set daily time limits. Another option is to offer more sports and hobbies. The best solution is for parents to set a good example by using their own phones less.|55|Language: cause, caused, solution, option, best
            P|Write a problem-solution paragraph (6 sentences) about rubbish on the streets of a city.|Rubbish on the streets is a serious problem in many cities. The main cause is that there are not enough bins. Some people also do not care about keeping the city clean. One solution would be to put more bins in busy areas. Another option is to fine people who throw rubbish. The best solution is to do both, because people need bins and rules.|55|Language: cause, caused, solution, option, best
            """),
        A2Step("narrative-b1", "Telling a story well", "Setting, problem, climax, resolution, feelings", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Story arc", "1. Setting (when, where, who). 2. Problem (something goes wrong). 3. Climax (the most exciting moment). 4. Resolution (how it ends). 5. Feelings or a lesson.",
                "Setting: Last December, my family drove to Manali.", "Problem: Halfway up the mountain, it started snowing heavily.", "Climax: Our car slid towards the edge of the road.", "Resolution: A truck driver helped us pull it back.", "Feeling: We were shaken but grateful."),
                Sec("Make it come alive", "Use narrative tenses (past continuous for background, past perfect for earlier events), time linkers (suddenly, at that moment, eventually) and feelings.",
                    "At that moment, I realised I had left my passport at home.", "Eventually, we reached the hotel, exhausted but happy.")), """
            M|What is the 'climax' of a story?|The most exciting or important moment|The first sentence|The list of characters|Climax = high point.
            M|What does the setting tell the reader?|When, where and who|How it ends|The lesson|Setting.
            M|Which linker shows the end of a long process?|Eventually|Suddenly|Meanwhile|Eventually = in the end, after a long time.
            M|Which sentence is best for the background?|The rain was falling and people were hurrying home.|Suddenly, a car crashed.|In the end, everyone was safe.|Background → past continuous.
            O|Put the story in order.|Last summer, I was travelling alone in Kerala.;One evening, I missed the last boat back to my hotel.;As it got dark, I started to panic.;Then a fisherman offered to take me across in his small boat.;I'll never forget his kindness.|Setting, problem, tension, resolution, feeling.
            O|Put the story in order.|It was my first day at a new job.;I had prepared everything the night before.;But on the way, my bus broke down.;I ran the last two kilometres and arrived just in time.;My boss laughed and said I had passed the first test!|Setting, background, problem, climax, ending.
            O|Put the story in order.|When I was ten, we lived near a forest.;One day, my little brother didn't come home.;The whole village searched for him until midnight.;Eventually, we found him asleep under a tree.;Since then, he has never gone into the forest alone.|Setting, problem, action, resolution, lesson.
            F|___ that moment, the lights went out.|At|At that moment.
            F|___, after three hours, we reached the top.|Eventually;Finally|Eventually.
            F|I was walking home ___ I heard a strange noise.|when|Background + when + event.
            F|I was nervous because I ___ never spoken in public before.|had|Past perfect for earlier.
            W|Write a setting sentence (when, where, who). A story about a lost dog.|One rainy evening in Pune, my sister found a small dog outside our building.|8
            W|Write a problem sentence. Setting: We were on a train to Varanasi.|Suddenly, I realised my bag had been stolen.|4
            W|Write an ending with a feeling. Problem: We were lost in the forest. Resolution: A guide found us.|We were exhausted but very relieved to be safe.|5
            W|Write it in one or two sentences — I was cooking. The fire alarm went off.|I was cooking when the fire alarm went off.|5
            W|Write it in one or two sentences — We reached the station. The train left before that.|When we reached the station, the train had already left.|6
            X|Suddenly, a monkey was taking my sandwich.|Suddenly, a monkey took my sandwich.|Sudden event → past simple.
            W|Write the first two sentences of a story: the setting and the problem.|Last Diwali, my family was at my grandmother's house in Jaipur. Suddenly, all the lights in the street went out.|18
            W|Write the last two sentences of a story: the resolution and how you felt.|In the end, a stranger helped us change the tyre. We were so thankful that we invited him for dinner.|16
            P|Write a short story (7 sentences) about an unexpected problem on a journey. Include setting, problem, climax, resolution and feelings.|Last year, I was travelling by bus from Hyderabad to Bengaluru. It was late at night and most passengers were sleeping. Suddenly, the bus stopped in the middle of the highway. The driver said the engine had broken down. We waited for three hours in the cold and dark. Eventually, another bus arrived and took us to the city. I was exhausted, but I learnt to always carry warm clothes.|65|Linkers: suddenly, eventually, finally, at that moment, in the end
            P|Write a short story (7 sentences) about a time you helped someone or someone helped you.|One evening last month, I was walking home from work. It was raining heavily and the streets were empty. Suddenly, I saw an old man who had fallen near the bus stop. He had hurt his leg and couldn't stand up. I called an ambulance and waited with him until it arrived. Later, his daughter called to thank me. That day, I realised how important small acts of kindness are.|65|Linkers: suddenly, later, eventually, at that moment, in the end
            """),
        A2Step("describing", "Describing a place or a person", "General first, then details; organise by area or quality", listOf("main-idea", "logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("General to specific", "Start with a general impression (topic sentence), then give details in a logical order, then finish with your feeling.",
                "My village is a quiet, green place in the hills of Uttarakhand.", "At its centre there is an old temple...", "I always feel calm when I go back there."),
                Sec("Order the details", "Place: by area (in the centre, on the left, around it, in the distance) or by the senses (see, hear, smell). Person: appearance → personality → what they do → why they matter.",
                    "In the centre of the town is a market. Around it, there are small cafés.", "My grandfather is tall and thin. He's very patient. He spends his mornings in the garden.")), """
            M|What should a description start with?|A general impression|A tiny detail|The ending|General first.
            M|Which is a good order for describing a person?|Appearance → personality → actions → why they matter|Actions → appearance → why → personality|Random order|Logical order.
            M|Which phrase helps describe a place by area?|In the centre|For example|In my opinion|Place linker.
            M|Which sentence is a good final sentence?|I always feel at home when I'm there.|It has a shop.|The road is grey.|Ending with a feeling.
            O|Put the description in order.|My favourite place is the old market in my town.;In the centre, there is a big fountain.;Around it, people sell fruit, flowers and spices.;The smell of fresh jasmine is everywhere.;I love going there on Sunday mornings.|General, centre, around, senses, feeling.
            O|Put the description in order.|My best friend, Neha, is one of the kindest people I know.;She is small, with long curly hair and bright eyes.;She is always calm, even in difficult situations.;She volunteers at an animal shelter every weekend.;I'm lucky to have a friend like her.|General, appearance, personality, actions, feeling.
            O|Put the description in order.|Our flat is small but very comfortable.;When you walk in, there is a bright living room.;On the left, there's a tiny kitchen.;At the back, there are two bedrooms with big windows.;It's the perfect home for our family.|General, entrance, left, back, feeling.
            F|In the ___ of the village, there is a big banyan tree.|centre;middle;center|In the centre.
            F|___ the temple, there are many small shops.|Around;Near;Opposite|Around = on all sides.
            F|In the ___, you can see the mountains.|distance|In the distance.
            F|He's tall and thin, with short grey ___.|hair|Appearance.
            W|Write a general first sentence. Description of your street.|My street is a busy, noisy place full of shops.|6
            W|Add a sentence about personality. My uncle is short and has a big moustache.|He is very funny and always tells jokes.|4
            W|Add a sentence using the senses. The beach is long and empty in the morning.|You can hear the waves and smell the salty air.|6
            W|Write it in one or two sentences — The park is big. It has a lake in the middle.|The park is big, with a lake in the middle.|6
            W|Write it in one or two sentences — My teacher was strict. She was also very fair.|My teacher was strict but very fair.|4
            X|My grandmother she is very kind and she is old and she has white hair.|My grandmother is old and has white hair. She is very kind.;My grandmother has white hair and is very kind.|Organise appearance, then personality.
            W|Describe a room in your home in three sentences, from general to specific.|My bedroom is small but cosy. Next to the window, there's a desk where I study. On the wall, there are photos of my family.|20
            W|Describe a person you know in three sentences: appearance, personality, what they do.|My neighbour Mr Das is tall with grey hair. He is quiet but very helpful. Every morning, he waters the plants in our building.|20
            P|Describe your favourite place (6 sentences): general impression, details in a logical order and your feeling.|My favourite place is the lake near my grandparents' village. It is surrounded by tall trees and green hills. In the morning, the water is very still and clear. On one side, there is a small temple with a bell. You can hear birds and smell the wet grass. Whenever I'm there, I feel completely relaxed.|55|Place words: in the centre, around, on one side, in the distance, near, next to
            P|Describe a person who is important to you (6 sentences): appearance, personality, actions and why they matter.|My elder brother Arun is very important to me. He is tall and strong, with a big smile. He is patient, honest and always ready to help. When I was at school, he helped me with maths every evening. Now he calls me every week from Dubai. I hope I can be as kind as he is.|55|Person words: he, she, his, her
            """),
        A2Step("chronological-report", "Reporting events in order", "first, then, after that, later, eventually, finally", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Sequence linkers", "Start: First / To begin with / At first. Middle: Then / After that / Next / Later / Meanwhile. End: Eventually / Finally / In the end.",
                "First, we checked in at the hotel.", "After that, we visited the fort.", "Meanwhile, my parents went shopping.", "Finally, we had dinner by the lake."),
                Sec("at first vs first; in the end vs at the end", "At first = in the beginning (often things changed later). First = the first step. In the end = finally, after problems. At the end (of) = at the last part of something.",
                    "At first, I didn't like the city, but now I love it.", "At the end of the film, everyone cried.")), """
            M|Which linker shows two things happening at the same time?|Meanwhile|Finally|First|Meanwhile = at the same time.
            M|Which sentence is correct?|At first, I hated my job, but now I love it.|First, I hated my job, but now I love it after.|In first, I hated my job.|At first = in the beginning.
            M|Which sentence is correct?|At the end of the meeting, we had tea.|In the end of the meeting, we had tea.|Finally of the meeting, we had tea.|at the end of + noun.
            M|Which linker is best for the last step of a report?|Finally|Then|Next|Finally ends a sequence.
            O|Put the report in order.|First, we met at the station at seven.;Then we took the train to Lonavala.;After that, we walked up to the fort.;Finally, we had lunch at a small dhaba.|First, then, after that, finally.
            O|Put the report in order.|At first, the meeting went well.;Then the manager announced some bad news.;Meanwhile, the projector stopped working.;In the end, we decided to meet again next week.|At first, then, meanwhile, in the end.
            O|Put the report in order.|To begin with, the students cleaned the beach.;Next, they sorted the rubbish into plastic and glass.;Later, a truck collected everything.;Eventually, the beach looked clean again.|To begin with, next, later, eventually.
            F|___, we packed our bags. Then we called a taxi.|First;First of all;To begin with|First.
            F|We waited for an hour. ___, the bus arrived.|Eventually;Finally|Eventually.
            F|I was cooking. ___, my husband was cleaning the house.|Meanwhile|Meanwhile.
            F|___ the end of the day, everyone was tired.|At|At the end of.
            W|Add a linker that shows the next step. We bought the tickets. We went into the cinema.|We bought the tickets. Then we went into the cinema.|6
            T|Use 'At first'.|I didn't understand the rules, but now I do.|At first, I didn't understand the rules, but now I do.|At first.
            T|Use 'In the end'.|We argued for hours. Finally we agreed.|We argued for hours. In the end, we agreed.|In the end.
            W|Write it in one or two sentences — Ravi set up the chairs. At the same time, Priya prepared the snacks.|Ravi set up the chairs. Meanwhile, Priya prepared the snacks.|6
            W|Write it in one or two sentences — We tried three shops. Finally, we found the right shoes.|We tried three shops, and eventually we found the right shoes.|6
            X|In the end of the trip, we were very tired.|At the end of the trip, we were very tired.|at the end of + noun.
            W|Write a short report (4 sentences) of your morning using First, Then, After that and Finally.|First, I woke up at six. Then I went for a walk. After that, I had breakfast with my family. Finally, I took the bus to work.|20
            W|Write about something that changed, using At first and In the end.|At first, I was scared of driving. In the end, I passed my test on the first try.|14
            P|Write a report (6 sentences) of a school or office event, using sequence linkers.|Last Friday, our office organised a cleanliness drive. First, we met at the main gate at eight. Then we divided into four teams. After that, each team cleaned a different street. Meanwhile, some volunteers served water and snacks. Finally, the manager thanked everyone and gave prizes to the best team.|45|Linkers: first, then, after that, meanwhile, finally, eventually
            P|Write a report (6 sentences) of a day trip, using sequence linkers.|Last Sunday, my friends and I went to Mahabalipuram. First, we left Chennai at seven in the morning. After that, we visited the Shore Temple. Then we had a seafood lunch near the beach. Later, we watched stone carvers at work. Finally, we drove back home, tired but happy.|45|Linkers: first, then, after that, later, finally, eventually
            """),
        A2Step("formal-email", "Formal emails", "Purpose, details, request, polite closing", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. Greeting: Dear Mr / Ms + surname, or Dear Sir or Madam. 2. Purpose: I am writing to... 3. Details (one paragraph per topic). 4. Request / action: Could you please...? I would be grateful if... 5. Closing: I look forward to hearing from you. Yours sincerely (name known) / Yours faithfully (name unknown).",
                "Dear Ms Sharma,", "I am writing to enquire about your weekend photography course.", "I look forward to hearing from you.", "Yours sincerely, Ravi Kumar"),
                Sec("Formal style", "Full forms (I am, not I'm), polite phrases, no slang or emojis, clear paragraphs.",
                    "✗ Hey! Pls send info asap. | Dear Sir or Madam, Could you please send me more information?")), """
            M|How should you begin a formal email to someone whose name you don't know?|Dear Sir or Madam,|Hi friend,|Hey there!|Formal greeting.
            M|Which sentence states the purpose?|I am writing to apply for the post of receptionist.|I look forward to hearing from you.|Yours faithfully.|Purpose sentence.
            M|Which closing goes with 'Dear Mr Patel'?|Yours sincerely|Yours faithfully|Love|Name known → sincerely.
            M|Which sentence is too informal for a formal email?|Pls send me the info asap!|Could you please send me the information?|I would be grateful for your help.|No abbreviations.
            O|Put the email in order.|Dear Customer Service Team,;I am writing to complain about a laptop I bought from your website.;The screen stopped working after two days.;I would be grateful if you could replace it or give me a refund.;Yours faithfully, Meena Iyer|Greeting, purpose, details, request, closing.
            O|Put the email in order.|Dear Mr Thomas,;I am writing to ask about the apartment you advertised.;Could you please tell me if it is still available?;I would also like to know whether pets are allowed.;I look forward to hearing from you.|Greeting, purpose, question, question, closing.
            O|Put the email in order.|Dear Mrs Kulkarni,;Thank you for your email of 3 March.;I am pleased to confirm my place on the course.;Please find the payment receipt attached.;Yours sincerely, Arjun Nair|Greeting, reference, confirmation, attachment, closing.
            F|I am ___ to enquire about your evening classes.|writing|I am writing to...
            F|I would be ___ if you could send me a timetable.|grateful|I would be grateful if...
            F|We look forward to ___ you at the event.|seeing;meeting;welcoming|look forward to + -ing.
            F|Please ___ attached my CV.|find|Please find attached.
            W|Make it formal. Hi! I want info about your gym.|Dear Sir or Madam, I am writing to ask for information about your gym.|8
            W|Make it formal. Send me the price list, OK?|Could you please send me the price list?|4
            W|Make it formal. Bye! Talk soon!|I look forward to hearing from you.|4
            W|Write it in one or two sentences — Purpose: apply for a job. Job: sales assistant.|I am writing to apply for the position of sales assistant.|6
            W|Write it in one or two sentences — Request: a refund. Make it polite.|I would be grateful if you could give me a refund.|6
            X|Dear Mr Kapoor, Yours faithfully, Ravi|Dear Mr Kapoor, Yours sincerely, Ravi|Name known → sincerely.
            W|Write the opening (greeting + purpose sentence) of a formal email to a hotel to book a room.|Dear Sir or Madam, I am writing to book a double room for two nights from 12 to 14 May.|18
            W|Write the closing (request + final sentence + sign-off) of a formal email asking for information.|Could you please send me the details by Friday? I look forward to hearing from you. Yours faithfully, Priya Menon|16
            P|Write a formal email (6–7 sentences) to a language school asking about their courses: level, timings and fees.|Dear Sir or Madam, I am writing to ask about your English courses for adults. I have an intermediate level and would like to improve my speaking. Could you please tell me which course would be suitable for me? I would also like to know the timings of the evening classes. In addition, could you send me information about the fees? I look forward to hearing from you. Yours faithfully, Anil Kumar|60|Formal: Dear, I am writing, could you please, I would, I look forward, Yours
            P|Write a formal email (6–7 sentences) to a shop to complain about a late delivery.|Dear Sir or Madam, I am writing to complain about the late delivery of my order. I ordered a washing machine on 2 June and was told it would arrive within three days. However, it has still not been delivered after two weeks. I have called your customer service three times, but nobody has helped me. I would be grateful if you could deliver it this week or give me a full refund. I look forward to hearing from you. Yours faithfully, Sunita Joshi|60|Formal: Dear, I am writing, I would be grateful, I look forward, Yours
            """),
    )
}
