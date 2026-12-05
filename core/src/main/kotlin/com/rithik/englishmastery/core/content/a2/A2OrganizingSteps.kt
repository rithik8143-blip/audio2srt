package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 Organizing Thoughts steps 3–14. */
internal object A2OrganizingSteps {
    val all = listOf(
        A2Step("topic-sentence", "Topic sentences", "Start a paragraph with the main idea", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("One paragraph, one idea", "A good paragraph starts with a topic sentence: one sentence that tells the reader the main idea. The other sentences support it.",
                "Topic: My city has excellent street food.", "Support: You can find dosas, chaat and biryani on almost every street.", "Support: Most dishes cost less than a hundred rupees."),
                Sec("Not too wide, not too narrow", "A topic sentence is general, but not too general.", "✗ Food is good. | Too general.", "✗ I ate a samosa at 4 pm. | Too specific: that's a detail.")), """
            M|Which is the best topic sentence for a paragraph about exercise?|Regular exercise has many health benefits.|I went to the gym on Monday.|Exercise.|A topic sentence states the main idea.
            M|Which sentence is a supporting detail, not a topic sentence?|For example, walking helps your heart.|Walking is the best exercise for busy people.|There are many ways to stay healthy.|'For example' introduces support.
            M|Which topic sentence is too general?|Life is interesting.|Living in a hostel teaches you independence.|Mumbai's local trains are crowded but useful.|Too general to guide a paragraph.
            M|Which sentence does NOT belong in a paragraph about saving money?|My favourite colour is blue.|Cook at home instead of ordering food.|Write down everything you spend.|It's off-topic.
            O|Put the paragraph in order, topic sentence first.|Our school library is a great place to study.;It's quiet, and there are big tables.;There are thousands of books and free Wi-Fi.;It's open until eight in the evening.|Topic sentence, then support.
            O|Put the paragraph in order, topic sentence first.|My grandmother is the most patient person I know.;She taught me to cook without ever getting angry.;She listens to everyone's problems.;She never complains, even when she's ill.|Main idea first.
            W|Write a topic sentence for a paragraph about your favourite place.|The lake near my house is my favourite place to relax.|8
            W|Write a topic sentence for a paragraph about learning English.|Learning English has opened many doors in my career.|8
            P|Write a paragraph about your favourite season. Start with a clear topic sentence and add three supporting sentences.|Winter is my favourite season in Hyderabad. The mornings are cool and fresh, so I enjoy walking. There are many festivals, like Sankranti. Also, I can wear my favourite jackets.|30
            """),
        A2Step("supporting", "Supporting with reasons and examples", "Because, for example, such as", listOf("main-idea", "logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Point, reason, example", "After your main point, give a reason (because...) and an example (for example, ...). This makes your idea clear and believable.",
                "Point: Public transport is useful.", "Reason: It's cheaper than driving.", "Example: For example, a metro ticket costs thirty rupees, but parking costs a hundred."),
                Sec("such as", "Use such as to give examples inside a sentence.", "I like outdoor sports, such as cricket and football.")), """
            F|Cycling is good for you ___ it makes your legs strong.|because;as;since|because + reason.
            F|There are many things to do in Goa. ___ example, you can visit old churches.|For|For example.
            F|I enjoy spicy food, ___ as biryani and chaat.|such|such as + examples.
            M|Which sentence gives an example?|For example, my sister learned to swim in two weeks.|Swimming is useful.|I think everyone should swim.|For example + specific case.
            M|Which sentence gives a reason?|Online classes are convenient because you can study at home.|Online classes are popular.|For example, I take a yoga class online.|because = reason.
            O|Put the ideas in order: point, reason, example.|Breakfast is the most important meal.;It gives you energy for the morning.;For example, students who eat breakfast concentrate better in class.|Point, reason, example.
            O|Put the ideas in order: point, reason, example.|Reading is a great hobby.;It helps you learn new words.;For example, I learned many English words from detective stories.|Point, reason, example.
            C|I love my job. The people are friendly.|I love my job because the people are friendly.|because joins the reason.
            X|There are many fruits, such like mangoes and bananas.|There are many fruits, such as mangoes and bananas.|such as.
            W|Give a reason and an example for this point: 'Mobile phones are useful.'|They help us stay in touch. For example, I video call my parents every evening.|14
            P|Write a short paragraph: 'My city is a good place to live.' Give two reasons and an example.|My city is a good place to live. Firstly, it is safe and clean. Secondly, there are many jobs. For example, my brother found work in a month after he moved here.|30|example:for example,such as
            """),
        A2Step("paragraph-structure", "Beginning, middle and end", "Introduction, body and conclusion in a short text", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Three parts", "Short texts have three parts: an introduction (what it's about), a body (details, reasons, examples) and a conclusion (a final thought).",
                "Introduction: Last year I started learning to swim.", "Body: At first I was scared, but my coach was patient. After two months, I could swim twenty metres.", "Conclusion: Now swimming is my favourite exercise."),
                Sec("Conclusion phrases", "In the end,... / Overall,... / In conclusion,... / That's why...", "Overall, it was a great experience.")), """
            M|What does an introduction do?|Tells the reader what the text is about|Gives the final opinion|Lists every detail|The introduction presents the topic.
            M|Which sentence is the best conclusion?|Overall, moving to Pune was the right decision.|I moved to Pune in 2022.|My flat has two bedrooms.|Overall + final thought.
            M|Which phrase starts a conclusion?|In the end,|For example,|First,|In the end = conclusion.
            O|Put the text in order: introduction, body, conclusion.|Last month, I organised my first office party.;I booked a restaurant and planned some games.;Everyone enjoyed the food, and we laughed a lot.;In the end, it was a great success.|Intro, body, body, conclusion.
            O|Put the text in order: introduction, body, conclusion.|I want to tell you about my favourite teacher.;Mrs Rao taught me English in Class 8.;She made every lesson fun with games and stories.;That's why I still love English today.|Intro, body, body, conclusion.
            F|___, it was the best holiday of my life.|Overall;In the end|Conclusion phrase.
            F|In ___, I think everyone should learn first aid.|conclusion|In conclusion.
            W|Write an introduction sentence for a text about your first job.|My first job was as a waiter in a small café when I was eighteen.|10
            W|Write a conclusion sentence for a text about a difficult trip.|In the end, even though the trip was difficult, I'm glad we went.|10
            P|Write a short text (introduction, body, conclusion) about a new skill you learned.|Last year, I learned to cook. At first, I burned everything, but my mother helped me every weekend. Slowly, I learned to make dal, rice and curries. In the end, cooking became one of my favourite hobbies.|35|conclusion:in the end,overall,in conclusion,that's why,now
            """),
        A2Step("linkers", "Linking words for ideas", "also, however, for example, so, because, then", listOf("conjunctions", "logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("What linkers do", "Linkers show how ideas connect: adding (also, and, in addition), contrast (but, however), result (so), reason (because), example (for example), time (then, after that).",
                "The hotel was cheap. Also, it was near the beach.", "The hotel was cheap. However, the rooms were small."),
                Sec("However", "However usually starts a new sentence and has a comma after it.", "I wanted to go. However, I was too tired.", "✗ I wanted to go however I was tired. | Use a full stop and a comma: ... go. However, I...")), """
            F|The flat is big. ___, it's very expensive.|However|Contrast.
            F|The food was delicious. ___, the service was fast.|Also;In addition|Adding.
            F|It started to rain, ___ we went inside.|so|Result.
            F|I like sports. ___ example, I play cricket every Sunday.|For|Example.
            M|Which linker shows contrast?|However|Also|So|However = contrast.
            M|Which sentence is punctuated correctly?|The test was hard. However, I passed.|The test was hard however I passed.|The test was hard, however I passed.|Full stop + However + comma.
            M|Choose the linker: 'I was ill, ___ I stayed at home.'|so|but|for example|Result: so.
            X|I like Mumbai. Also it is very crowded.|I like Mumbai. However, it is very crowded.;I like Mumbai, but it is very crowded.|Contrast needs however/but.
            X|The shop was closed however we went to another one.|The shop was closed. However, we went to another one.;The shop was closed, so we went to another one.|However: new sentence + comma.
            O|Put the paragraph in order.|Working from home has many advantages.;For example, you don't waste time travelling.;Also, you can wear comfortable clothes.;However, some people feel lonely.|Main idea, example, addition, contrast.
            P|Write a short paragraph about your neighbourhood using at least three linkers (also, however, for example, so).|My neighbourhood is quiet and green. For example, there are two parks near my house. Also, the shops are close. However, the buses are not very frequent, so I usually walk or take an auto.|30|linkers:however,also,for example,so
            """),
        A2Step("comparing-options", "Comparing two options", "Organise a comparison and make a choice", listOf("comparatives"), THOUGHT_ORGANIZATION,
            listOf(Sec("Two ways to organise", "Option by option: all about A, then all about B. Point by point: price (A and B), then location (A and B). Then make your choice.",
                "The bus is cheaper, but the train is faster.", "Both are comfortable.", "I'll take the train because time is more important to me."),
                Sec("Useful language", "Both..., while..., whereas..., on the other hand, I'd choose... because...", "The flat in the city is small, while the flat in the suburbs is bigger.")), """
            F|___ hotels are close to the beach.|Both|Both = the two.
            F|The bus is cheaper, ___ the train is more comfortable.|while;but;whereas|while/but = contrast.
            F|I'd ___ the second flat because it's quieter.|choose;take|I'd choose.
            M|Which sentence makes a choice with a reason?|I'd choose the bike because it's cheaper to run.|The bike is red.|Both are good.|Choice + because.
            M|Which sentence compares two things in one sentence?|The laptop is lighter, while the tablet is cheaper.|I like laptops.|The tablet is new.|while compares.
            O|Put the comparison in order.|I'm choosing between two jobs.;Job A pays more, but it's far from home.;Job B pays less, but it's close to my house.;Both companies are friendly.;I'll choose Job B because I want more time with my family.|Topic, A, B, common, choice.
            O|Put the comparison in order.|Should I study in Hyderabad or Bengaluru?;Hyderabad is closer to my family.;Bengaluru has more IT companies.;I'll choose Bengaluru because of the job opportunities.|Question, A, B, choice.
            X|Both of hotel are good.|Both hotels are good.;Both of the hotels are good.|Both + plural noun / Both of the + plural.
            W|Compare two ways to travel to work in one sentence using 'while'.|The bus is cheap, while an auto is faster.|8
            P|Compare two places you could go for a weekend trip and choose one with a reason.|I'm choosing between Ooty and Pondicherry. Ooty is cooler and has beautiful hills, but it's far away. Pondicherry is closer and has beaches. Both have good food. I'll choose Pondicherry because the journey is shorter.|35|choice:choose,I'll,I would,because
            """),
        A2Step("should-advice", "Problem and solution", "Describe a problem, its effects and solutions", listOf("should-advice"), THOUGHT_ORGANIZATION,
            listOf(Sec("The pattern", "1. The problem. 2. Why it matters (effects). 3. One or two solutions. 4. A final thought.",
                "Problem: Many students sleep too little.", "Effect: They can't concentrate in class.", "Solution: They should stop using phones an hour before bed."),
                Sec("Solution language", "One solution is to... / ...should... / If..., ... will... / Another idea is to...", "One solution is to build more cycle lanes.")), """
            F|One ___ is to plant more trees.|solution;idea|One solution is to...
            F|People ___ use public transport more.|should;must|should = advice.
            F|If we save water, there ___ be enough for everyone.|will;may;might|If + present, will.
            M|Which sentence describes an effect?|As a result, many people are late for work.|Traffic is a big problem.|The city should build a metro.|As a result = effect.
            M|Which sentence offers a solution?|The government should build more cycle lanes.|Traffic is terrible.|Many people drive.|should + action.
            O|Put the paragraph in order.|Plastic waste is a big problem in our town.;It blocks drains and causes floods.;One solution is to use cloth bags.;Shops should also stop giving plastic bags.;If everyone helps, our town will be cleaner.|Problem, effect, solution, solution, final thought.
            O|Put the paragraph in order.|Many office workers don't exercise.;As a result, they often have back pain.;Companies should give short breaks every hour.;Workers can also walk at lunchtime.|Problem, effect, solution, solution.
            X|One solution is plant more trees.|One solution is to plant more trees.|is to + verb.
            W|Write one problem in your area and one solution.|The roads near my house are full of potholes. The city should repair them before the monsoon.|14
            P|Write a short problem-solution paragraph about noise in your neighbourhood or another local problem.|Noise is a big problem in my area. Many people play loud music late at night. As a result, children and old people can't sleep. One solution is to have quiet hours after ten. Neighbours should also talk politely to each other.|35|solution:solution,should,idea
            """),
        A2Step("conjunctions", "Cause and effect", "because, so, as a result, that's why", listOf("conjunctions"), THOUGHT_ORGANIZATION,
            listOf(Sec("Cause → effect", "A cause makes something happen; an effect is the result. Use because (cause) and so / as a result / that's why (effect).",
                "It rained heavily, so the roads flooded.", "The roads flooded because it rained heavily.", "It rained heavily. As a result, schools closed."),
                Sec("Chains", "One effect can cause another.", "I missed the bus, so I was late. Because I was late, I missed the meeting.")), """
            F|I didn't study, ___ I failed the test.|so|so = effect.
            F|The match was cancelled ___ of the rain.|because|because of + noun.
            F|The prices went up. As a ___, people bought less.|result|As a result.
            F|My phone died. That's ___ I didn't call you.|why|That's why.
            M|Which part is the cause? 'The flight was delayed because of fog.'|fog|the flight|delayed|because of + cause.
            M|Which sentence shows an effect?|As a result, many trees fell.|There was a big storm.|Storms happen in summer.|As a result = effect.
            C|There was a lot of traffic. I was late.|There was a lot of traffic, so I was late.;I was late because there was a lot of traffic.|so/because.
            C|She worked very hard. She got a promotion.|She worked very hard, so she got a promotion.;She got a promotion because she worked very hard.|cause and effect.
            X|Because of it was hot, we stayed inside.|Because it was hot, we stayed inside.;Because of the heat, we stayed inside.|because + clause; because of + noun.
            O|Put the chain in order.|I forgot to charge my phone.;My alarm didn't ring.;I woke up late.;As a result, I missed my exam.|Cause → effect → effect → final effect.
            P|Write about something that happened to you and its effects. Use because, so and as a result.|Last week, I forgot my umbrella, so I got wet on the way to work. Because my clothes were wet, I felt cold all day. As a result, I caught a cold and stayed at home for two days.|35|cause:because,so,as a result
            """),
        A2Step("story-structure", "Organising a story", "Setting, problem, events and ending", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Story parts", "1. Setting: when, where, who. 2. A problem or event. 3. What happened (in order). 4. The ending and feelings.",
                "Setting: Last summer, I was travelling to Chennai by train.", "Problem: Suddenly, I realised my bag was missing.", "Ending: A kind passenger had found it. I was so relieved."),
                Sec("Story linkers", "One day, Suddenly, Then, After that, Luckily, Unfortunately, In the end", "Unfortunately, the shop was closed.", "Luckily, a neighbour helped us.")), """
            F|___ day, I found a wallet in the street.|One|One day starts a story.
            F|___, the lights went out.|Suddenly|Suddenly = unexpected.
            F|___, a police officer helped us.|Luckily;Fortunately|Luckily = good news.
            F|In the ___, everyone was safe.|end|In the end.
            M|What should the first part of a story tell?|When, where and who|The ending|Your opinion|The setting comes first.
            M|Which word introduces bad news in a story?|Unfortunately|Luckily|In the end|Unfortunately = bad news.
            O|Put the story in order.|Last Diwali, we were at my uncle's house.;Suddenly, a firework landed on the roof.;Everyone ran outside, and my uncle called for help.;Luckily, the neighbours put out the fire quickly.;In the end, nobody was hurt.|Setting, problem, events, solution, ending.
            O|Put the story in order.|One evening, Kiran was walking home from college.;He heard a kitten crying under a car.;He gently pulled it out.;He took it home and gave it some milk.;Now the kitten is his best friend.|Setting, event, action, action, ending.
            X|Suddenly, a dog was running towards me.|Suddenly, a dog ran towards me.|Past simple for sudden events.
            P|Write a short story (5 sentences) about a surprise. Include setting, event, what happened and the ending.|Last year, on my birthday, I came home from work feeling sad. Nobody had called me all day. When I opened the door, the lights suddenly came on. All my friends and family shouted, 'Surprise!' In the end, it was the best birthday ever.|40|story:suddenly,then,in the end,one day,when
            """),
        A2Step("opinion-balance", "Giving opinions with balance", "I think..., but some people say...", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Your opinion + the other side", "A balanced answer gives your opinion, a reason, the other side, and your final view. It sounds fair and thoughtful.",
                "I think homework is useful because it helps students practise.", "Some people say it's stressful.", "However, I believe a small amount every day is helpful."),
                Sec("Opinion phrases", "I think..., In my opinion..., I believe..., Some people say/think..., On the other hand..., I agree / I don't agree", "In my opinion, cities need more parks.")), """
            F|In my ___, children should learn to cook.|opinion|In my opinion.
            F|Some people ___ that video games are bad for children.|think;say;believe|Some people think...
            F|On the other ___, they can help children learn.|hand|On the other hand.
            M|Which sentence shows the other side?|Some people say it is too expensive.|I think it's great.|I love it.|Some people say... = other view.
            M|Which phrase gives your final view?|However, I believe...|For example,...|Firstly,...|However, I believe = your conclusion.
            O|Put the balanced opinion in order.|I think school uniforms are a good idea.;They make all students look equal.;Some people say uniforms stop students showing their personality.;However, I believe the advantages are more important.|Opinion, reason, other side, final view.
            O|Put the balanced opinion in order.|In my opinion, people should cycle more.;It's healthy and cheap.;On the other hand, it's dangerous on busy roads.;So cities need safe cycle lanes.|Opinion, reason, other side, conclusion.
            X|According to me, exams are useful.|In my opinion, exams are useful.;I think exams are useful.|Use In my opinion / I think.
            W|Give your opinion and one reason: 'Should shops close on Sundays?'|I don't think shops should close on Sundays because many people can only shop at weekends.|14
            P|Write a balanced paragraph: 'Should children have pocket money?' Give your opinion, a reason, the other side and your final view.|I think children should get some pocket money. It teaches them how to manage money. Some people say they will waste it on sweets. However, I believe they learn from their mistakes, so a small amount is a good idea.|40|balance:some people,on the other hand,however
            """),
        A2Step("summarising", "Summarising a short text", "Find the main idea and say it in fewer words", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("How to summarise", "1. Read and find the main idea. 2. Find two or three key details. 3. Write it in your own words, much shorter. Don't add your opinion.",
                "Text: Ravi wanted to buy a car, so he saved money for three years. He didn't eat out and he sold his old bike. Last month, he finally bought a small car.",
                "Summary: Ravi saved for three years and finally bought a car."),
                Sec("What to leave out", "Leave out examples, small details and repetition.", "✗ Ravi didn't eat out and sold his bike... | Too much detail for a summary.")), """
            M|What is the main idea? 'Meena loves gardening. She grows tomatoes, chillies and flowers on her balcony. Every morning she waters them before work.'|Meena enjoys growing plants on her balcony.|Meena works every morning.|Meena eats tomatoes.|The main idea covers the whole text.
            M|Which is the best summary? 'The museum is closed on Mondays. On other days, it opens at ten and closes at five. Entry is free on Sundays.'|The museum is open Tuesday to Sunday, 10 to 5, and free on Sundays.|The museum opens at ten.|I like museums.|A summary includes the key facts.
            M|What should NOT be in a summary?|Your own opinion|The main idea|Key facts|Summaries report, not comment.
            M|Which is the best summary? 'Arjun missed his bus because his alarm didn't ring. He took an auto, but there was traffic. He arrived at work an hour late.'|Arjun was an hour late for work because his alarm didn't ring.|Arjun took an auto.|Traffic is bad in the city.|Main event + reason.
            O|Put the summary steps in order.|Read the whole text.;Find the main idea.;Choose two or three key details.;Write it in your own words.|The summarising process.
            W|Summarise in one sentence: 'Kavya joined a gym in January. She went three times a week and changed her diet. By June, she had lost eight kilos and felt much healthier.'|Kavya lost eight kilos in six months by going to the gym and eating better.|10
            W|Summarise in one sentence: 'The new metro line opened last week. It connects the airport to the city centre. The journey takes thirty minutes and costs sixty rupees.'|A new metro line now connects the airport and city centre in thirty minutes.|10
            P|Summarise this in two or three sentences: 'Last Saturday, our school had its annual sports day. More than five hundred students took part in races, jumps and team games. The Blue House won the most medals. Parents watched and cheered, and the day ended with a prize ceremony.'|Our school held its sports day last Saturday, and over five hundred students took part. The Blue House won the most medals, and the day ended with prizes.|20
            """),
        A2Step("process", "Describing a process", "Explain steps in order with sequence words", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Steps in order", "Use First, Next, Then, After that, Finally. Each step is one action. Use the imperative for instructions (Add the rice) or the present simple for describing (The farmer plants the rice).",
                "First, the farmers plant the rice.", "Then, they water the fields.", "Finally, they harvest the rice."),
                Sec("Clear and complete", "Don't skip steps, and keep the order logical.", "✗ Finally, add the water. First, boil it. | Wrong order.")), """
            F|___, open the app.|First|First = step one.
            F|___ that, enter your password.|After|After that.
            F|___, press 'Send'.|Finally|Finally = last step.
            M|Which word shows the last step?|Finally|First|Next|Finally.
            M|Which sentence describes a process in the present simple?|The machine washes the bottles, and then it fills them.|Wash the bottles.|Washed the bottles.|Present simple describes how something happens.
            O|Put the process in order.|First, the cows are milked.;Then, the milk is heated to kill bacteria.;After that, it is put into bottles.;Finally, the bottles go to the shops.|Milk production.
            O|Put the process in order.|First, fill the bucket with water.;Next, add some washing powder.;Then, soak the clothes for an hour.;After that, scrub and rinse them.;Finally, hang them in the sun.|Washing clothes by hand.
            X|First, you will must take a ticket.|First, take a ticket.;First, you must take a ticket.|Imperative or must + verb.
            W|Write the first two steps of making tea.|First, boil some water. Then, add tea leaves and sugar.|8
            P|Describe how to do something you know well (pay a bill online, make rice, plant a tree) in five steps.|First, wash one cup of rice two times. Next, put it in a pot with two cups of water. Then, add a little salt. After that, cook it on a low flame for fifteen minutes. Finally, leave it for five minutes before you serve it.|35|steps:first,next,then,finally
            """),
        A2Step("answer-plan", "Planning a spoken answer", "Answer questions in three parts: answer, reason, example", listOf("main-idea", "logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("The three-part answer", "When someone asks you a question (in an interview, exam or conversation), answer in three parts: 1. A direct answer. 2. A reason. 3. An example or detail.",
                "Q: Do you like your city?", "A: Yes, I really do. It's very friendly. For example, my neighbours always help me when I'm busy."),
                Sec("Avoid one-word answers", "One-word answers stop the conversation. Two or three sentences show your English and your ideas.", "✗ Q: Do you like cooking? A: Yes. | Add a reason and example.")), """
            M|Which is the best answer to 'Do you like your job?'|Yes, I do. I like helping customers, and my team is friendly.|Yes.|Job is job.|Answer + reason + detail.
            M|What comes after a direct answer?|A reason|A new question|Silence|Give a reason next.
            O|Put the answer in order.|Yes, I love travelling.;It helps me learn about new cultures.;For example, last year I learned to cook Thai food in Bangkok.|Answer, reason, example.
            O|Put the answer in order.|No, I don't really like big cities.;They're too crowded and noisy.;For example, in Mumbai it took me two hours to travel ten kilometres.|Answer, reason, example.
            O|Put the answer in order.|My favourite festival is Pongal.;It brings the whole family together.;Every year, we cook sweet pongal in a clay pot at my grandmother's house.|Answer, reason, detail.
            W|Answer in three parts: 'What do you do at weekends?'|I usually relax at home at weekends. I'm tired after the week. For example, on Saturdays I read and watch films.|18
            W|Answer in three parts: 'Do you prefer tea or coffee?'|I prefer tea. It's lighter and I drink it with my family. Every morning we have masala chai together.|16
            P|Answer this interview question in three or four sentences: 'Why do you want to learn English?'|I want to learn English for my career. Many companies need people who can speak English with clients. For example, my cousin got a better job after he improved his English. I'd like to do the same.|30|reason:because,for example,so
            """),
    )
}
