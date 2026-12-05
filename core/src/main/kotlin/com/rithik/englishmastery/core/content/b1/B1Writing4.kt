package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Write

/** B1 writing 32–41: opinion and discussion essays. */
internal object B1Writing4 {
    val all = listOf(
        A2Write("opinion-essay", "An opinion essay", "Give your opinion with clear reasons and examples", """
            Should all young people learn to cook?
            Nowadays, many young people rely on ready meals, restaurants and food delivery apps. In my opinion, every young person should learn to cook basic meals, for several reasons.
            Firstly, cooking is healthier. When you cook at home, you know exactly what goes into your food, so you can use less oil, salt and sugar. Food from restaurants and delivery apps is often much less healthy.
            Secondly, it saves money. A simple home-cooked meal of rice, dal and vegetables costs much less than a takeaway. For students and young workers with small incomes, this makes a big difference.
            Finally, cooking is a life skill that gives you independence. Sooner or later, most young people leave home, and those who can cook find it much easier to look after themselves.
            Some people argue that they don't have time to cook. However, many healthy dishes take less than twenty minutes.
            In conclusion, I strongly believe that cooking should be taught to all young people, at home or at school.
        """, listOf("1. Introduction: the topic and your opinion", "2. First reason with an example", "3. Second reason with an example", "4. Third reason (optional)", "5. An opposite view and your answer to it", "6. Conclusion: repeat your opinion in different words"),
            listOf("In my opinion, …", "Firstly, … Secondly, … Finally, …", "For example, …", "Some people argue that… However, …", "In conclusion, I strongly believe that…"), """
            M|Where should you give your opinion in an opinion essay?|In the introduction and again in the conclusion|Only in the middle|Nowhere|State it clearly at the start and the end.
            M|Why mention an opposite view?|To show you've considered it and to answer it|To change your opinion|To make the essay longer|Answering the other side makes your argument stronger.
            F|___, cooking saves money.|Secondly;Firstly;Also|Sequencing your reasons.
            F|Some people ___ that they don't have time.|argue;say;think|Introducing an opposite view.
            X|In my opinion I think that cooking is important.|In my opinion, cooking is important.|Don't use 'In my opinion' and 'I think' together.
            O|Put the essay plan in order.|Introduction: I believe homework should be limited.;Reason 1: students need time to rest.;Reason 2: too much homework causes stress.;Opposite view: some say homework improves results, but quality matters more.;Conclusion: homework should be limited to one hour a day.|Introduction, reasons, opposite view, conclusion.
            P|Write an opinion essay (120–150 words) on the question: 'Should students wear school uniforms?' Give two reasons, mention an opposite view and write a conclusion.|In my opinion, students should wear school uniforms, for two main reasons. Firstly, uniforms make everyone equal. When students wear the same clothes, nobody feels embarrassed because they can't afford expensive brands. Secondly, uniforms save time and money. Parents don't need to buy many different clothes, and students don't waste time every morning deciding what to wear. Some people argue that uniforms stop young people from expressing their personality. However, students can still show their personality through their ideas, hobbies and friendships. In conclusion, I strongly believe that uniforms help create a fair and focused school environment.|82
            P|Write one paragraph (3–4 sentences) giving one reason for your opinion, with an example.|Firstly, learning a second language helps your career. For example, many companies in India need staff who can speak both English and Hindi. People with language skills often find better jobs.|26
            """),
        A2Write("for-against-essay", "A for-and-against essay", "Present both sides of an issue fairly before giving your view", """
            Living in a big city: advantages and disadvantages
            Every year, millions of people move to big cities in search of better opportunities. However, city life has both advantages and disadvantages.
            On the one hand, cities offer more jobs and higher salaries. They also have better hospitals, universities and public transport. In addition, there is always something to do, from concerts to sports events.
            On the other hand, life in a big city can be stressful. Housing is expensive, so many people live in small flats far from their work and spend hours in traffic. Furthermore, air pollution and noise can affect people's health. Some people also feel lonely, even though they are surrounded by others.
            In conclusion, big cities offer many opportunities, but they also bring problems. In my view, city life suits young people who want to build a career, while families may prefer smaller towns with a slower pace of life.
        """, listOf("1. Introduction: present the topic neutrally", "2. Advantages (one paragraph)", "3. Disadvantages (one paragraph)", "4. Conclusion: summarise and give a balanced opinion"),
            listOf("On the one hand, …", "On the other hand, …", "In addition, … / Furthermore, …", "However, …", "In conclusion, …", "In my view, …"), """
            M|How is a for-and-against essay different from an opinion essay?|It presents both sides fairly before giving a view.|It only gives your opinion.|It has no conclusion.|Balance is the key.
            M|Which linker introduces the opposite side?|On the other hand|In addition|For example|'On the other hand' introduces contrast.
            F|On the ___ hand, cities offer more jobs.|one|'On the one hand'.
            F|___, pollution can affect people's health.|Furthermore;Moreover;In addition|Adding a point.
            X|In the other hand, life is stressful.|On the other hand, life is stressful.|'On the other hand'.
            O|Put the essay plan in order.|Introduction: many students take a gap year.;Advantages: experience, maturity, clearer goals.;Disadvantages: cost, losing study habits.;Conclusion: it can be useful if it's well planned.|Introduction, for, against, conclusion.
            P|Write a for-and-against essay (120–150 words) on 'Working from home'. Include advantages, disadvantages and a balanced conclusion.|More and more people now work from home. This has both advantages and disadvantages. On the one hand, working from home saves time and money, because people don't need to travel. It also gives workers more flexibility, so they can spend more time with their families. On the other hand, some people feel lonely and miss their colleagues. Furthermore, it can be difficult to separate work from home life, so people sometimes work too many hours. In conclusion, working from home has clear benefits, but it doesn't suit everyone. In my view, a mix of office and home working is the best solution.|87
            P|Write one paragraph (3–4 sentences) giving the disadvantages of social media, using 'On the other hand' and 'Furthermore'.|On the other hand, social media can be harmful. Many young people compare their lives with others and feel unhappy. Furthermore, it can be addictive, so people spend hours scrolling instead of sleeping.|28
            """),
        A2Write("problem-solution", "A problem and solution essay", "Explain a problem and suggest practical solutions", """
            How can we reduce plastic waste in our cities?
            Plastic waste has become one of the biggest environmental problems in Indian cities. Bags, bottles and packaging block drains, cause flooding and harm animals. Fortunately, there are several practical solutions.
            The first solution is for governments to ban single-use plastics such as thin bags and straws. Several states have already done this, and the amount of plastic in the streets has fallen.
            Secondly, shops and restaurants could encourage customers to bring their own bags and containers, for example by offering a small discount.
            Finally, individuals can make a difference. If people carry cloth bags and reusable water bottles, and separate their waste at home, much less plastic will end up in landfills.
            In conclusion, plastic waste is a serious problem, but it can be reduced if governments, businesses and individuals all play their part.
        """, listOf("1. Introduction: describe the problem and why it matters", "2. First solution and its result", "3. Second solution", "4. Third solution (what individuals can do)", "5. Conclusion"),
            listOf("… has become one of the biggest problems…", "The first solution is to…", "… could encourage… by…", "If people…, …", "… can be reduced if…"), """
            M|What should the introduction of a problem-solution essay do?|Describe the problem and explain why it matters|Give all the solutions|Tell a joke|Start with the problem.
            M|Which sentence presents a solution with a result?|If people carry cloth bags, much less plastic will be thrown away.|Plastic is bad.|We must think about it.|Show what the solution would achieve.
            F|The first solution ___ to ban single-use plastics.|is|'The first solution is to…'
            F|It can be reduced if everyone ___ their part.|plays;does|'play your part'.
            X|If people will separate their waste, there will be less plastic.|If people separate their waste, there will be less plastic.|First conditional: if + present.
            O|Put the essay plan in order.|Problem: traffic jams in our city are getting worse.;Solution 1: improve buses and the metro.;Solution 2: encourage companies to allow flexible hours.;Solution 3: build safe cycle lanes.;Conclusion: several changes together can make a difference.|Problem, solutions, conclusion.
            P|Write a problem-solution essay (120–150 words) about one of these problems: traffic, noise, too much screen time or food waste.|Food waste is a serious problem in many homes and restaurants. Every day, large amounts of good food are thrown away while many people go hungry. Fortunately, there are some simple solutions. The first solution is for families to plan their meals and buy only what they need. Secondly, restaurants could give unsold food to charities at the end of the day. Some cities already have apps that connect restaurants with food banks. Finally, individuals can use leftovers to make new meals. In conclusion, food waste can be greatly reduced if everyone plays their part.|80
            P|Write two sentences describing a problem and why it matters.|Noise pollution has become a serious problem in our city. It makes it difficult for people to sleep and can cause stress and health problems.|21
            """),
        A2Write("advantages-technology", "An essay about technology", "Discuss the effects of technology with examples", """
            Has technology made our lives better?
            Technology has changed almost every part of our daily lives, from the way we work to the way we talk to our families. But has it made our lives better?
            In many ways, it clearly has. Smartphones allow us to stay in touch with people all over the world, and video calls have made distance much less painful. Online banking and shopping save time, and doctors can now use technology to find illnesses earlier.
            However, technology also has a darker side. Many people, especially young people, spend hours on their phones and find it hard to concentrate. Online fraud is increasing, and some jobs are disappearing because machines can do them more cheaply.
            In my view, technology itself is neither good nor bad. It depends on how we use it. If we use it wisely and set limits, it can improve our lives enormously.
        """, listOf("1. Introduction: the question", "2. Positive effects with examples", "3. Negative effects with examples", "4. Your conclusion"),
            listOf("Technology has changed…", "In many ways, …", "… allow us to…", "However, … also has a darker side.", "It depends on how we…"), """
            M|Which sentence gives a specific example of a positive effect?|Video calls have made it easier to stay close to family abroad.|Technology is good.|Phones exist.|Use specific examples.
            M|Which conclusion is balanced?|Technology is neither good nor bad; it depends on how we use it.|Technology is terrible.|Technology is perfect.|Balanced conclusions consider both sides.
            F|Smartphones allow us ___ stay in touch.|to|'allow someone to do something'.
            F|It depends ___ how we use it.|on|'depend on'.
            X|Technology allows us staying in touch with friends.|Technology allows us to stay in touch with friends.|'allow + object + to + verb'.
            O|Put the essay in order.|Has the internet changed education?;Students can now take courses from top universities online.;However, not everyone has a good internet connection.;In my view, online learning is useful, but it can't replace teachers.|Question, positive, negative, conclusion.
            P|Write an essay (120–150 words): 'Have mobile phones made our lives better?' Give positive and negative effects and your conclusion.|Mobile phones have changed the way we live. In many ways, they have made life easier. We can contact people instantly, pay bills, find directions and learn new skills online. In emergencies, a phone can save lives. However, phones also cause problems. Many people check their phones hundreds of times a day and find it hard to concentrate. Families sometimes sit together but look at their screens instead of talking. In addition, online scams are becoming more common. In my view, mobile phones have improved our lives, but only if we use them wisely and know when to put them down.|85
            P|Write two sentences about a negative effect of technology, with an example.|Technology can make people less active. For example, many children now play games on tablets instead of playing outside.|16
            """),
        A2Write("discussion-education", "An essay about education", "Discuss an education issue and give a clear view", """
            Are exams the best way to test students?
            In most schools, students' abilities are measured mainly through written exams. However, many people now question whether this is the best way to assess young people.
            Supporters of exams argue that they are fair, because all students answer the same questions in the same conditions. Exams also encourage students to study and remember important information.
            On the other hand, exams only test what a student can do on one particular day. A student who is ill or very nervous may do badly, even if they understand the subject well. Exams also tend to reward memorising facts rather than creativity, teamwork or practical skills.
            In my opinion, exams should not be the only way to assess students. A mixture of exams, projects and class work would give a much fairer picture of what students can really do.
        """, listOf("1. Introduction: the issue", "2. Arguments in favour", "3. Arguments against", "4. Your opinion and a suggestion"),
            listOf("… are measured mainly through…", "Supporters of … argue that…", "On the other hand, …", "… tend to reward…", "A mixture of… would…"), """
            M|Which phrase introduces arguments from one side?|Supporters of exams argue that…|I hate exams because…|Everyone agrees that…|Present others' arguments fairly.
            M|Which sentence makes a practical suggestion?|A mixture of exams and projects would give a fairer picture.|Exams are bad.|I don't know.|Suggest a solution.
            F|Supporters of exams ___ that they are fair.|argue;believe;say|Reporting an argument.
            F|Exams tend to ___ memorising rather than creativity.|reward|'reward' = give advantage to.
            X|Exams are not the only way for test students.|Exams are not the only way to test students.|'the way to + verb'.
            O|Put the essay plan in order.|Introduction: Should homework be banned?;For: students need time to rest and play.;Against: homework helps students practise.;My view: homework is useful, but it should be short.|Introduction, for, against, view.
            P|Write an essay (120–150 words): 'Should students learn practical skills like cooking and money management at school?' Discuss both sides and give your opinion.|Many people believe that schools should teach practical skills such as cooking, first aid and managing money. Supporters argue that these skills are essential for adult life, and many young people never learn them at home. Learning to manage money, for example, could help them avoid debt in the future. On the other hand, some people say that schools already have too many subjects, and practical skills should be taught by parents. In my opinion, schools should include some practical lessons, perhaps one hour a week. This would prepare students for real life without reducing important academic subjects.|83
            P|Write one paragraph (3–4 sentences) giving arguments in favour of online learning.|Supporters of online learning argue that it is flexible, because students can study at any time and from anywhere. It is also cheaper than many traditional courses. In addition, students can watch lessons again if they don't understand something.|33
            """),
        A2Write("environment-opinion", "An opinion essay about the environment", "Argue for a position with strong reasons", """
            Should cities ban cars from their centres?
            Traffic in city centres has become a serious problem, causing pollution, noise and accidents. Some cities around the world have decided to close their centres to cars, and I believe Indian cities should do the same.
            The main reason is health. Car exhaust is one of the biggest causes of air pollution, which leads to breathing problems, especially among children and older people. Without cars, the air would be much cleaner.
            Another reason is safety. Every year, many pedestrians and cyclists are injured in city traffic. Car-free streets would allow people to walk and cycle without fear.
            Some people worry that shops would lose customers. However, experience from cities like Copenhagen shows the opposite: when streets become pleasant to walk in, more people visit shops and cafés.
            In conclusion, banning cars from city centres would make our cities healthier, safer and more enjoyable for everyone, as long as good public transport is available.
        """, listOf("1. Introduction: the issue and your view", "2. Main reason with explanation", "3. Second reason with an example", "4. Opposite view and your reply (with evidence if possible)", "5. Conclusion with a condition"),
            listOf("I believe … should…", "The main reason is…", "Another reason is…", "Some people worry that… However, …", "… as long as…"), """
            M|Which sentence uses evidence to answer an opposite view?|Experience from Copenhagen shows that more people visit shops in car-free streets.|Shops are not important.|I don't care about shops.|Use evidence to respond.
            M|What does 'as long as' add to a conclusion?|A condition|A new topic|An example|'as long as' = only if.
            F|The ___ reason is health.|main|'The main reason is…'
            F|It would be a good idea, as ___ as there is good public transport.|long|'as long as' = on condition that.
            X|Without cars, the air will be much more clean.|Without cars, the air would be much cleaner.|Use 'cleaner'; 'would' for an imagined situation.
            O|Put the essay in order.|I believe plastic bags should be banned.;The main reason is that they pollute rivers and harm animals.;Another reason is that cloth bags are easy to use.;Some say it's inconvenient, but people quickly get used to it.;In conclusion, a ban would protect our environment.|View, reason 1, reason 2, opposite view, conclusion.
            P|Write an opinion essay (120–150 words): 'Should companies pay more tax if they pollute the environment?' Give two reasons, an opposite view and a conclusion.|I believe that companies which pollute the environment should pay more tax. The main reason is fairness. If a factory pollutes a river, everyone suffers, so the company should pay for the damage. Another reason is that higher taxes would encourage companies to use cleaner methods. For example, some countries have reduced pollution by taxing carbon emissions. Some people worry that companies would raise their prices. However, in the long run, cleaner technology often becomes cheaper. In conclusion, taxing pollution is a fair and effective way to protect the environment, as long as the money is used for environmental projects.|85
            P|Write one paragraph (3–4 sentences) answering an opposite view with 'Some people worry that… However, …'.|Some people worry that banning plastic bags will be inconvenient for shoppers. However, cloth bags are cheap and easy to carry. In many cities, people have quickly got used to bringing their own bags.|28
            """),
        A2Write("compare-contrast", "A compare and contrast essay", "Compare two things and explain which you prefer", """
            Studying online or in a classroom?
            More and more students today can choose between studying online and studying in a traditional classroom. Both have their strengths and weaknesses.
            Online courses are flexible. Students can study at any time and from anywhere, which is ideal for people who work or live far from a college. They are also usually cheaper. However, it can be difficult to stay motivated without a teacher and classmates around you.
            Classroom learning, in contrast, offers more personal contact. Students can ask questions immediately, discuss ideas with others and build friendships. On the other hand, they must travel to classes and follow a fixed timetable.
            Personally, I prefer learning in a classroom, because I learn best when I can discuss ideas face to face. However, for busy adults, online courses are an excellent option.
        """, listOf("1. Introduction: the two things you are comparing", "2. The first option: strengths and weaknesses", "3. The second option: strengths and weaknesses", "4. Your preference and who each option suits"),
            listOf("Both have their strengths and weaknesses.", "… are flexible / cheaper…", "In contrast, …", "Whereas…, …", "Personally, I prefer…, because…"), """
            M|Which linker shows a difference between two things?|In contrast|For example|In addition|'In contrast' highlights difference.
            M|Which conclusion is the most thoughtful?|I prefer classrooms, but online courses are great for busy adults.|Online is bad.|Classrooms are the only option.|Recognise who each option suits.
            F|Online courses are cheaper, ___ classroom courses offer more contact.|whereas;while;but|Contrast within a sentence.
            F|___, I prefer learning face to face.|Personally|Giving your own view.
            X|Online courses are more cheap than classroom courses.|Online courses are cheaper than classroom courses.|'cheaper' (one-syllable adjective).
            O|Put the essay in order.|Train or plane: which is better for long journeys?;Planes are much faster, but they are more expensive.;Trains are cheaper, and you can see the countryside.;Personally, I prefer the train when I'm not in a hurry.|Introduction, option 1, option 2, preference.
            P|Write a compare and contrast essay (120–150 words) about two options: living alone or with family, or e-books and paper books. Give your preference.|Many young people have to choose between living alone and living with their family. Both options have advantages. Living with family is cheaper, and there is always someone to talk to and help you. However, you have less privacy and independence. Living alone, in contrast, gives you complete freedom to organise your life. You learn to cook, manage money and solve problems by yourself. On the other hand, it can be expensive and sometimes lonely. Personally, I prefer living with my family at the moment, because I'm saving money. However, I think living alone for a while is an important experience.|85
            P|Write two sentences comparing two things using 'whereas'.|E-books are light and easy to carry, whereas paper books can be heavy. However, many people prefer the feel of a real book.|19
            """),
        A2Write("cause-effect", "A cause and effect essay", "Explain why something happens and what results from it", """
            Why are so many young people stressed?
            Studies show that stress among young people is increasing. There are several reasons for this, and the effects can be serious.
            One of the main causes is pressure to succeed. Many students feel that their whole future depends on exam results, and they compare themselves constantly with others. Social media makes this worse, because people usually share only their successes.
            Another cause is lack of sleep. Many teenagers stay up late on their phones and then have to wake up early for school or college.
            As a result, many young people suffer from anxiety, headaches and difficulty concentrating. In some cases, stress also leads to health problems and poor relationships with family.
            To reduce stress, young people need enough sleep, time for hobbies and someone to talk to. Parents and schools can also help by focusing on effort and wellbeing, not only on marks.
        """, listOf("1. Introduction: the situation", "2. First cause with explanation", "3. Second cause", "4. Effects", "5. Possible solutions or conclusion"),
            listOf("One of the main causes is…", "Another cause is…", "… makes this worse, because…", "As a result, …", "… leads to…", "To reduce…, …"), """
            M|Which linker introduces the effect of something in an essay?|As a result|For example|However|'As a result' shows consequence.
            M|Which sentence explains a cause?|One of the main causes is pressure to succeed in exams.|Students are stressed.|Stress is bad.|Causes explain why.
            F|One of the main ___ is lack of sleep.|causes;reasons|'one of the main causes'.
            F|Stress can ___ to health problems.|lead|'lead to' = cause.
            X|Stress leads to have headaches.|Stress leads to headaches.|'lead to + noun'.
            O|Put the essay in order.|Why do so many people move to cities?;One cause is the lack of jobs in villages.;Another cause is better education in cities.;As a result, cities are becoming very crowded.;Governments should create more jobs in rural areas.|Question, cause 1, cause 2, effect, solution.
            P|Write a cause and effect essay (120–150 words) on one topic: why people are less active today, or why traffic is getting worse.|Many people today are much less active than in the past. One of the main causes is technology. People spend hours sitting in front of computers at work and watching screens at home. Another cause is transport. Many people drive or take buses even for short distances instead of walking or cycling. Busy lifestyles also mean that people feel they don't have time for exercise. As a result, health problems such as obesity, back pain and heart disease are increasing. To change this, people could walk more, take the stairs and do short exercises at home.|81
            P|Write two sentences: one cause and one effect, using 'As a result'.|Many young people stay up late on their phones. As a result, they feel tired and find it hard to concentrate at school.|18
            """),
        A2Write("letter-editor", "A letter to a newspaper", "Give your opinion on a local issue formally", """
            Dear Editor,
            I am writing in response to your article about the plan to build a shopping mall on the site of Gandhi Park.
            While I understand that the city needs more jobs, I strongly disagree with this plan. Gandhi Park is the only large green space in the old city. Every morning, hundreds of people walk, jog and do yoga there, and in the evenings it is full of families and children.
            Furthermore, the park's old trees help to keep the area cool and reduce pollution. If they are cut down, the neighbourhood will become even hotter and more polluted.
            There are several empty buildings near the station that could be used for a mall instead.
            I hope the council will listen to residents and protect the park for future generations.
            Yours faithfully,
            R. Srinivasan
            Lake Road
        """, listOf("1. Reason for writing: refer to the article or issue", "2. Your opinion (show you understand the other side)", "3. Your main argument with details", "4. A further argument", "5. An alternative suggestion", "6. What you hope will happen"),
            listOf("I am writing in response to…", "While I understand that…, I strongly disagree…", "Furthermore, …", "If…, …will…", "…could be used… instead.", "I hope the council will…"), """
            M|How should you start a letter to a newspaper?|I am writing in response to your article about…|Hi, editor!|I read your newspaper.|Refer to the article immediately.
            M|Which sentence shows you understand the other side?|While I understand that the city needs jobs, I disagree with this plan.|The plan is stupid.|Nobody wants it.|Acknowledge the other view.
            F|I am writing in ___ to your article.|response;reply|'in response to'.
            F|___ I understand the need for jobs, I disagree.|While;Although|Contrast.
            X|I am writing for respond to your article.|I am writing to respond to your article.|'writing to + verb'.
            O|Put the letter in order.|Dear Editor,;I am writing about the new parking charges in the market.;While I understand the need for money, the charges are too high.;Many small shops are losing customers.;I hope the council will reduce the charges.|Greeting, purpose, opinion, argument, hope.
            P|Write a letter to a newspaper (120–150 words) giving your opinion on a local issue (closing a library, a new road, cutting trees).|Dear Editor, I am writing in response to your article about the plan to close the public library on MG Road. While I understand that the council needs to save money, I strongly disagree with this decision. The library is used every day by students who have no quiet place to study at home. It also offers free computer classes for older people. Furthermore, many children borrow books there that their families cannot afford to buy. Instead of closing it, the council could ask local businesses to sponsor it. I hope the council will reconsider. Yours faithfully, Meera Nair|84
            P|Write two sentences that show you understand the other side but disagree.|While I understand that the city needs more parking, I strongly disagree with cutting down the trees. They are essential for keeping the area cool.|21
            """),
        A2Write("speech-text", "A short speech for a school event", "Write a speech that persuades and connects with an audience", """
            Good morning, teachers and friends.
            Today I'd like to talk about something that affects all of us: the amount of rubbish in our school.
            Every day after lunch, the playground is covered in plastic wrappers, bottles and food. Our cleaners spend hours picking it up, and some of it ends up in the river behind the school.
            But I believe we can change this. Imagine a school where every classroom has separate bins for plastic, paper and food waste. Imagine a garden where our food waste becomes compost for vegetables. Other schools have done it — why not us?
            I'm asking every class to choose two "green monitors" who will help remind everyone to use the right bins. If we all make a small effort, our school can become cleaner and greener within a month.
            Thank you for listening. Let's make a start today!
        """, listOf("1. Greet the audience", "2. Introduce the topic and why it matters", "3. Describe the problem with details", "4. Share a vision of a better situation", "5. Make a clear request", "6. Strong ending"),
            listOf("Today I'd like to talk about…", "something that affects all of us", "But I believe we can…", "Imagine…", "I'm asking everyone to…", "Let's…!"), """
            M|Why do speakers often use 'Imagine…'?|To help the audience picture a better situation|To tell a fairy tale|To ask a question|It creates a vision.
            M|What should a persuasive speech end with?|A clear request or call to action|A list of statistics|An apology|Tell people what to do.
            F|Today I'd like to talk ___ something important.|about|'talk about'.
            F|If we all make a small ___, our school can change.|effort|'make an effort'.
            X|I'm asking every students to help.|I'm asking every student to help.|'every' + singular noun.
            O|Put the speech in order.|Good morning, teachers and fellow students.;Today I want to talk about reading.;Most of us read less than ten minutes a day.;Imagine if our school had a reading hour every Friday.;Let's start this week!|Greeting, topic, problem, vision, call to action.
            P|Write a short speech (120–150 words) for your class persuading students to take part in a charity event, a sports day or a clean-up.|Good morning, everyone. Today I'd like to talk about our school's charity run next month. Many children in our city's hospital need new books and toys, and this run is our chance to help. You don't need to be a fast runner. You can walk, jog or even help at the water stations. Imagine how happy those children will be when they receive the gifts we buy with the money we raise. Last year, we raised fifty thousand rupees. This year, let's raise even more! I'm asking every student to sign up by Friday. Thank you for listening!|83
            P|Write two sentences that help the audience imagine a better future.|Imagine a school where every classroom has plants and clean air. Imagine students walking to school safely on green, quiet streets.|17
            """),
    )
}
