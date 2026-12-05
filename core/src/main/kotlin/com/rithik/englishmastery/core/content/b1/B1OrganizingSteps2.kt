package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 Organizing Thoughts steps 11–20 (lesson ids ot-b1-*). */
internal object B1OrganizingSteps2 {
    val all = listOf(
        A2Step("informal-email", "Informal emails and messages", "Friendly opening, news, reason for writing, friendly ending", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. Greeting: Hi / Dear + first name. 2. Friendly opening: How are you? Thanks for your message. 3. Main news or reason for writing. 4. Questions or plans. 5. Ending: Write soon / See you soon / Take care / Love.",
                "Hi Kavya,", "Thanks for your message! It was great to hear from you.", "Guess what? I've got a new job!", "Let me know when you're free. Take care, Neha"),
                Sec("Informal style", "Contractions (I'm, it's), phrasal verbs (catch up, come over), exclamation marks, and friendly questions. Still use full sentences and correct grammar.",
                    "Can't wait to see you!", "Why don't you come over on Saturday?")), """
            M|Which is the best opening for an email to a close friend?|Hi Rahul, how are you?|Dear Sir or Madam,|To whom it may concern,|Informal greeting.
            M|Which is a friendly ending?|Take care, Sunita|Yours faithfully, Sunita|I await your response.|Informal ending.
            M|Which sentence is informal?|Can't wait to see you!|I look forward to meeting you.|Please find attached the document.|Contractions, exclamation.
            M|What usually comes right after the greeting in an informal email?|A friendly opening, like 'Thanks for your message.'|The closing|Your address|Friendly opening.
            O|Put the email in order.|Hi Meera,;Thanks for your message — it was lovely to hear from you!;I've got some big news: I'm moving to Bengaluru next month!;Shall we meet before I leave?;Take care, Divya|Greeting, opening, news, plan, ending.
            O|Put the email in order.|Hey Arjun,;How are things? Sorry I didn't reply sooner — work has been crazy.;Are you free this weekend? We're having a small party.;Let me know if you can come!;See you, Vikram|Greeting, opening + apology, invitation, request, ending.
            O|Put the email in order.|Dear Grandma,;I hope you're feeling better.;I passed all my exams, so I'm very happy!;I'll come and visit you in the holidays.;Lots of love, Anu|Greeting, wishes, news, plan, ending.
            F|Thanks ___ your message!|for|Thanks for.
            F|Sorry I didn't ___ sooner.|reply;write;answer|Apology for a late reply.
            F|Let me ___ if you can come.|know|Let me know.
            F|Can't ___ to see you!|wait|Can't wait.
            W|Make it informal. Dear Mr Rao, I am writing to inform you that I have moved house.|Hi Ravi, just wanted to let you know I've moved house!|6
            W|Make it informal. I look forward to hearing from you.|Write soon!|2
            W|You're inviting a friend to dinner on Saturday. Ask if they're free.|Are you free on Saturday? Come over for dinner!|5
            W|Apologise to a friend for not calling on their birthday.|Sorry I didn't call on your birthday!|4
            X|Hi Anu, Yours faithfully, Ravi|Hi Anu, Take care, Ravi;Hi Anu, Love, Ravi;Hi Anu, See you soon, Ravi|Informal ending.
            X|Hi bro I am fine what about you we go to movie sunday ok|Hi! I'm fine, thanks. How about you? Shall we go to a movie on Sunday?;Hi! I'm fine. What about you? Shall we see a movie on Sunday?|Informal, but with full sentences and punctuation.
            W|Write the first two lines of an email to a friend you haven't spoken to for a long time.|Hi Sameer, it's been ages! How are you and your family?|10
            W|Write the last two lines of an email inviting a friend to visit you.|Let me know which weekend works for you. Can't wait to see you!|12
            P|Write an informal email (6–7 sentences) to a friend telling them about your new job or course and inviting them to visit.|Hi Pooja, how are you? Thanks for your last message. I've got some exciting news: I've started a new job at a design company! The office is in a lovely old building and my colleagues are really friendly. I'm learning so much every day. Why don't you come and visit me next month? Let me know! Love, Anjali|55|Informal: hi, thanks, love, see you, take care, let me know
            P|Write an informal email (6–7 sentences) to a friend apologising for missing their party and suggesting another meeting.|Hey Karan, I'm really sorry I missed your party on Saturday. My mother wasn't well, so I had to stay at home with her. She's much better now, don't worry. I hope you had a great time! Shall we meet for lunch next week instead? My treat! Take care, Rohan|50|Informal: hey, hi, sorry, take care, see you, let me know
            """),
        A2Step("summarising-b1", "Summarising", "Main idea and key points, in your own words", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("What to keep", "A summary keeps the MAIN IDEA and the KEY POINTS. It leaves out examples, details, repetition and your own opinion. It is much shorter than the original — often a quarter of the length.",
                "Original: long article about the benefits of walking, with statistics and stories.", "Summary: Walking every day improves heart health, mood and sleep, and it is free and easy for most people."),
                Sec("Use your own words", "Change the words and sentence structure. Start with the main idea. Use linkers to join key points: and, also, however, as a result.",
                    "The article explains that...", "According to the writer, ...", "✗ Copying whole sentences from the text. | Paraphrase.")), """
            M|What should a summary include?|The main idea and key points|Every example and number|Your opinion|Main idea + key points.
            M|What should a summary leave out?|Examples and small details|The main idea|The key points|Leave out details.
            M|How long is a summary usually?|Much shorter than the original|Longer than the original|The same length|Shorter.
            M|Which is the best way to start a summary?|The article explains that...|I think this article is boring.|Once upon a time...|Report the main idea.
            O|Put the summary in order.|The article is about the benefits of learning a second language.;It explains that bilingual people often find it easier to concentrate.;It also says that a second language can help your career.;However, the writer admits that learning takes time and effort.|Main idea, key point, key point, contrast.
            O|Put the summary in order.|The report describes the problem of plastic waste in Indian cities.;Most plastic is used only once and then thrown away.;As a result, drains get blocked and streets flood.;The report suggests banning single-use plastic.|Main idea, fact, result, solution.
            O|Put the summary in order.|The story is about a boy who finds a lost dog.;He looks after the dog for a week.;Eventually, he finds the owner, an old woman.;She is so grateful that she lets him visit the dog every weekend.|Main idea, events, ending.
            F|___ to the writer, cities need more green spaces.|According|According to.
            F|The article ___ that sleep is important for memory.|explains;says;shows|Reporting verb.
            F|A summary should be written in your ___ words.|own|In your own words.
            F|In ___, the text says that exercise improves health.|short;summary|In short / In summary.
            W|Summarise in one sentence. Ravi woke up late. He missed the bus. He ran to the station. He missed the train too. He arrived at work two hours late.|Ravi woke up late and missed both the bus and the train, so he was two hours late for work.|12
            W|Summarise in one sentence. Cycling is cheap. It keeps you fit. It doesn't pollute the air. It's often faster than driving in traffic.|Cycling is a cheap, healthy, clean and often fast way to travel.|7
            W|Write the main idea of this text in one sentence. Many young people now work from cafés. They use free Wi-Fi. Some cafés have started charging for long stays. Others have made special work areas.|Cafés are changing because many young people now work there.|6
            W|Write it in one or two sentences — The film is about a family. They move from a village to Mumbai. They face many problems but stay together.|The film is about a village family who move to Mumbai and stay together despite many problems.|10
            W|Write it in one or two sentences — The study found that people who sleep less than six hours eat more sugar. They also feel more stressed.|The study found that people who sleep less than six hours eat more sugar and feel more stressed.|10
            X|The article says that, in my opinion, the new road is a good idea.|The article says that the new road is a good idea.|No personal opinion in a summary.
            W|Summarise a film or book you know in two sentences (main idea + ending).|The film is about a young cricketer from a small town who dreams of playing for India. After many failures, he is finally selected for the national team.|25
            W|Summarise your last week in two sentences (main events only).|This week I finished a big project at work and visited my grandparents on Sunday. It was busy but happy.|20
            P|Read: 'Libraries are changing. Many now offer free Wi-Fi, computer classes and quiet study rooms. Some lend tools, musical instruments and even seeds for gardens. Children's sections organise storytelling and art workshops every weekend. As a result, more people visit libraries today than ten years ago, even though fewer people borrow printed books.' Write a summary (3 sentences).|The text explains that libraries are changing and offering many new services. Besides books, they now provide internet, classes, study spaces and even tools and seeds. As a result, more people visit libraries now, although fewer borrow printed books.|35|Summary words: library, libraries
            P|Read: 'Ramesh opened a small tea stall near a bus stop in 2015. At first, he had very few customers. He started adding ginger and cardamom to his tea and playing old songs on a radio. People began to stop and chat. Today he has three stalls and employs six people, and his tea is famous across the town.' Write a summary (2–3 sentences).|The text is about Ramesh, who opened a tea stall in 2015 with very few customers. By making special tea and creating a friendly atmosphere, he became successful. Now he owns three stalls and employs six people.|30|Summary words: Ramesh, tea, stall, stalls
            """),
        A2Step("compare-structures", "Organising a comparison", "Point-by-point or block structure", listOf("comparison"), THOUGHT_ORGANIZATION,
            listOf(Sec("Two ways to organise", "Block: everything about A, then everything about B, then a conclusion. Point-by-point: compare A and B on point 1, then point 2, then point 3. Point-by-point is usually clearer for longer comparisons.",
                "Block: Trains are cheap and relaxing... Planes, however, are fast but expensive...", "Point-by-point: In terms of cost, trains are cheaper. In terms of speed, planes are much faster."),
                Sec("Comparison language", "Similarities: both, also, similarly, like. Differences: whereas, while, however, unlike, in contrast. Criteria: In terms of..., When it comes to...",
                    "Unlike Mumbai, Pune has a cooler climate.", "When it comes to price, the bus is the best option.")), """
            M|In a point-by-point comparison, how is the text organised?|By criteria: cost, speed, comfort...|All about A, then all about B|In time order|Point-by-point = criteria.
            M|Which phrase introduces a criterion?|In terms of cost,...|Once upon a time,...|In my childhood,...|Criterion phrase.
            M|Which word shows a similarity?|Similarly|Whereas|Unlike|Similarity.
            M|Which sentence shows a difference?|Unlike my brother, I love spicy food.|Like my brother, I love spicy food.|Both of us love spicy food.|Unlike = difference.
            O|Put the comparison in order (point-by-point).|Trains and buses are both popular for long journeys.;In terms of cost, buses are usually cheaper.;When it comes to comfort, however, trains are much better.;Overall, I prefer trains for long trips.|Intro, point 1, point 2, conclusion.
            O|Put the comparison in order (block).|My old job was close to home and very relaxed.;However, the salary was low and there was no chance of promotion.;My new job, in contrast, is far away and stressful.;But it pays well and I'm learning a lot.|A (good, bad), then B (bad, good).
            O|Put the comparison in order.|Living in a hostel and living with family are very different.;In a hostel, you are more independent.;At home, on the other hand, meals and laundry are done for you.;Both options have advantages, depending on what you need.|Intro, A, B, conclusion.
            F|___ terms of price, the second phone is better.|In|In terms of.
            F|___ my sister, I'm not good at maths.|Unlike|Unlike = difference.
            F|My father likes tea, ___ my mother prefers coffee.|whereas;while|Contrast.
            F|___ it comes to food, Hyderabad is the best city.|When|When it comes to.
            T|Use 'whereas'.|Delhi has hot summers. Shimla has cool summers.|Delhi has hot summers, whereas Shimla has cool summers.;Shimla has cool summers, whereas Delhi has hot summers.|whereas.
            T|Use 'Unlike'.|My brother is tall. I am short.|Unlike my brother, I am short.|Unlike + noun.
            T|Use 'In terms of'.|The blue car is safer.|In terms of safety, the blue car is better.|In terms of + noun.
            W|Write it in one or two sentences — Both cities are crowded. Mumbai is more expensive.|Both cities are crowded, but Mumbai is more expensive.|5
            W|Write it in one or two sentences — Plan A is cheap. Plan B is fast. I prefer speed.|Plan A is cheap, whereas Plan B is fast, and I prefer Plan B because speed matters more to me.|12
            X|Unlike to my sister, I hate shopping.|Unlike my sister, I hate shopping.|Unlike + noun (no to).
            W|Compare two places you have lived (or visited) in two sentences using whereas and In terms of.|My village is quiet and green, whereas Chennai is busy and noisy. In terms of jobs, however, Chennai offers far more opportunities.|20
            W|Write a conclusion that chooses between two options and gives a reason.|Overall, I would choose the train because it is more comfortable and better for the environment.|14
            P|Write a point-by-point comparison (6 sentences) of studying online and studying in a classroom.|Online and classroom courses both help people learn, but they are very different. In terms of cost, online courses are usually cheaper. When it comes to flexibility, online learning is also better because you can study at any time. However, classroom courses offer more contact with teachers and classmates. Many students find it easier to stay motivated in a real class. Overall, the best choice depends on your time and your learning style.|60|Comparison: in terms of, when it comes to, whereas, however, unlike, both
            P|Write a comparison (6 sentences) of two phones, two jobs or two cities, using point-by-point structure.|Jaipur and Udaipur are both beautiful cities in Rajasthan. In terms of size, Jaipur is much bigger and busier. When it comes to scenery, Udaipur is more peaceful, with its lakes and hills. Jaipur, however, has more shopping and better transport. Both cities have amazing palaces and delicious food. Overall, I prefer Udaipur for a relaxing holiday.|55|Comparison: in terms of, when it comes to, whereas, however, unlike, both
            """),
        A2Step("cause-chains", "Chains of causes and effects", "One thing leads to another", listOf("cause-effect"), THOUGHT_ORGANIZATION,
            listOf(Sec("A chain", "Often one cause leads to an effect, which then causes another effect. Show each link clearly so the reader can follow.",
                "People cut down forests. → There are fewer trees. → The soil washes away in the rain. → Rivers become muddy and floods get worse."),
                Sec("Linkers for chains", "As a result, ..., This leads to..., This means that..., Consequently, ..., which causes..., so...",
                    "Fewer trees means more soil erosion, which causes floods.", "Prices went up. As a result, people bought less. This led to job losses.")), """
            M|In a chain of causes, which linker introduces the next result?|As a result|Although|For example|Result linker.
            M|Which sentence shows a chain?|Heavy rain blocked the roads, which caused long delays.|Heavy rain is common in July.|I like rain.|which causes = chain.
            M|What is the next link? 'I didn't sleep well. → I was tired at work. → ...'|I made mistakes in my report.|I bought a new bed last year.|The weather was nice.|Logical next effect.
            M|Which word means 'as a result' (formal)?|Consequently|However|Meanwhile|Consequently = as a result.
            O|Put the chain in order.|The factory closed last year.;Hundreds of workers lost their jobs.;As a result, many families had less money to spend.;This led to several local shops closing too.|Cause → effect → effect → effect.
            O|Put the chain in order.|Students spend more time on phones.;They sleep less at night.;Consequently, they find it hard to concentrate in class.;Their marks begin to fall.|Cause → effect → effect → effect.
            O|Put the chain in order.|The monsoon arrived late this year.;Farmers couldn't plant their rice on time.;This means that the harvest will be smaller.;As a result, rice prices are likely to rise.|Cause → effect → effect → effect.
            F|The road was blocked. ___ a result, we were late.|As|As a result.
            F|Less exercise ___ to health problems.|leads|leads to.
            F|It rained all night, ___ caused flooding in the city.|which|which causes = chain.
            F|The company lost money. ___, it cut many jobs.|Consequently;Therefore|Consequently.
            W|Add the next link with 'As a result'. The bus fare doubled.|As a result, many people started cycling.|4
            W|Add the next link with 'This leads to'. People throw plastic in the drains.|This leads to flooding when it rains.|4
            T|Join with 'which'.|The internet stopped working. This caused problems for online classes.|The internet stopped working, which caused problems for online classes.|which = chain.
            W|Write it in one or two sentences — I missed breakfast. I felt weak. I couldn't concentrate.|I missed breakfast, so I felt weak and couldn't concentrate.|6
            W|Write it in one or two sentences — More people moved to the city. Housing became expensive.|More people moved to the city. As a result, housing became expensive.|7
            X|The price of petrol rose, as a result many people take the bus.|The price of petrol rose. As a result, many people took the bus.;The price of petrol rose, so many people took the bus.|Full stop + As a result, and past tense.
            W|Write a chain of three links about what happens when you don't sleep enough.|When I don't sleep enough, I feel tired the next day. As a result, I can't focus at work. This leads to mistakes and stress.|20
            W|Write a chain of three links about what happens when a city builds a new metro line.|A new metro line means fewer people drive cars. As a result, traffic and pollution fall. This makes the city healthier.|18
            P|Write a paragraph (6 sentences) explaining a chain of causes and effects for traffic jams in a big city.|Traffic jams in big cities have a chain of causes and effects. First, more and more people buy cars. As a result, the roads become crowded, especially in the morning and evening. This leads to long delays and wasted time. Consequently, people feel stressed and arrive late for work. The polluted air also causes health problems for everyone in the city.|55|Chain: as a result, this leads to, consequently, which, so, causes
            P|Write a paragraph (6 sentences) explaining the chain of effects when someone starts exercising regularly.|When someone starts exercising regularly, many good changes follow. First, their body becomes stronger and fitter. As a result, they have more energy during the day. This leads to better concentration at work or school. They also sleep better at night, which improves their mood. Consequently, regular exercise can make a person healthier and happier.|55|Chain: as a result, this leads to, consequently, which, so, causes
            """),
        A2Step("instructions-b1", "Clear instructions and advice", "Steps, warnings and tips in a logical order", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Order and clarity", "Give steps in time order with First, Next, Then, After that, Finally. Use the imperative (Press, Add, Wait). One action per step.",
                "First, switch off the power.", "Next, remove the old bulb.", "Then put in the new one."),
                Sec("Warnings and tips", "Make important warnings stand out: Make sure (that)..., Be careful not to..., Don't forget to..., Never... Tips: It's a good idea to..., Try to...",
                    "Be careful not to touch the hot pan.", "Make sure the lid is closed before you start.", "It's a good idea to save your work every ten minutes.")), """
            M|Which is a warning?|Be careful not to cut yourself.|Next, add the rice.|Enjoy your meal!|Warning phrase.
            M|Which is a tip?|It's a good idea to soak the rice first.|Never touch the wire.|First, open the box.|Tip phrase.
            M|What form do instructions usually use?|The imperative: Press, Add, Wait|The past simple|Questions|Imperative.
            M|Which sentence is clearest?|First, switch off the machine.|The machine, it should first maybe be switched off by you.|Switching off machine first.|One clear action.
            O|Put the instructions in order.|First, fill the kettle with water.;Then switch it on and wait for it to boil.;Next, put a tea bag in a cup and pour in the hot water.;Finally, add milk and sugar if you like.|Time order.
            O|Put the instructions in order.|Before you start, make sure your phone is charged.;Open the app and tap 'Sign up'.;Enter your phone number and wait for the code.;Type in the code, and your account is ready!|Preparation, steps, final result.
            O|Put the instructions in order.|To make lemon rice, first cook the rice and let it cool.;Then heat oil and add mustard seeds and curry leaves.;Next, add turmeric, peanuts and the rice.;Finally, squeeze in lemon juice and mix well.|Recipe order.
            F|Make ___ the door is locked before you leave.|sure|Make sure.
            F|Be careful ___ to spill the hot oil.|not|Be careful not to.
            F|Don't ___ to switch off the gas.|forget|Don't forget to.
            F|It's a good ___ to keep a copy of your documents.|idea|It's a good idea to.
            T|Turn it into an instruction.|You should press the green button.|Press the green button.|Imperative.
            T|Turn it into a warning with 'Be careful not to'.|Don't drop the glass.|Be careful not to drop the glass.|Warning.
            T|Turn it into a tip with 'It's a good idea to'.|You should check the weather before a trek.|It's a good idea to check the weather before a trek.|Tip.
            W|Write it in one or two sentences — Open the box. Then take out the cables.|First, open the box. Then take out the cables.|5
            W|Write it in one or two sentences — Wash your hands. Do this before you cook.|Wash your hands before you cook.|3
            X|Firstly you must to open the lid.|First, open the lid.;Firstly, open the lid.|Imperative, no must to.
            W|Write three steps for making tea or coffee, with First, Then, Finally.|First, boil some water. Then add the tea and milk. Finally, pour it into a cup and add sugar.|18
            W|Write two safety warnings for using a kitchen knife.|Be careful not to cut your fingers. Never leave a sharp knife in the sink.|12
            P|Write instructions (6 sentences) for someone using an ATM for the first time, including one warning and one tip.|First, put your card into the machine. Then enter your PIN number. Make sure nobody is watching you. Next, choose 'Withdraw cash' and type the amount. Finally, take your card and your money. It's a good idea to keep the receipt until you check your balance.|40|Instructions: first, then, next, finally, make sure, be careful
            P|Write advice (6 sentences) for a friend travelling by overnight train for the first time.|First, book your ticket early to get a lower berth. Pack a small bag with water, snacks and a torch. Make sure you keep your phone and wallet in a safe place. Be careful not to leave your bag alone at stations. It's a good idea to carry a light blanket because the AC can be cold. Finally, set an alarm so you don't miss your stop.|60|Instructions: first, make sure, be careful, it's a good idea, finally, don't forget
            """),
        A2Step("intro-conclusion", "Introductions and conclusions", "Hook the reader; finish strongly", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("Introductions", "A good introduction: 1. a hook (a question, a surprising fact, a short story), 2. the topic, 3. what you will say (your opinion or plan).",
                "Have you ever wondered why we feel tired after using our phones? (hook)", "Screen time has become a big part of daily life. (topic)", "In this essay, I will explain its effects on sleep and concentration. (plan)"),
                Sec("Conclusions", "A good conclusion: 1. sums up the main points, 2. repeats your opinion in new words, 3. ends with a final thought, a recommendation or a question. Don't add a brand-new argument.",
                    "To sum up, ...", "In conclusion, ...", "If we all make small changes, our cities can become cleaner.")), """
            M|Which is a good hook?|Did you know that the average person checks their phone 90 times a day?|This essay is about phones.|Phones exist.|A surprising fact.
            M|What should a conclusion NOT do?|Introduce a completely new argument|Sum up the main points|Repeat your opinion in new words|No new arguments.
            M|Which is a good final sentence?|If we all make small changes, our planet will thank us.|Also, another new point is that trees are green.|The end.|Final thought.
            M|Which sentence states the plan of an essay?|In this essay, I will look at the advantages and disadvantages of online learning.|Learning is good.|Last year I learnt to swim.|Plan sentence.
            O|Put the introduction in order.|Have you ever tried to live without your phone for a day?;Smartphones have become part of almost everything we do.;However, many people worry that we depend on them too much.;In this essay, I will discuss both sides of this question.|Hook, topic, issue, plan.
            O|Put the conclusion in order.|To sum up, public transport has many advantages.;It is cheaper, cleaner and often faster than driving.;For these reasons, I believe cities should invest more in buses and trains.;After all, a city that moves well is a city that works well.|Sum up, main points, opinion, final thought.
            O|Put the introduction in order.|Every year, millions of tonnes of food are thrown away.;At the same time, many people go hungry.;Food waste is one of the biggest problems of our time.;This essay will look at its causes and some possible solutions.|Hook (fact), contrast, topic, plan.
            F|In ___, there are both benefits and risks.|conclusion;summary|In conclusion.
            F|To ___ up, cycling is good for us and for the city.|sum|To sum up.
            F|In this essay, I ___ discuss the causes of stress.|will|Plan with will.
            F|Have you ever ___ why the sky is blue?|wondered|Question hook.
            W|Write a question hook for an essay about fast food. Topic: fast food and health.|How often do you eat fast food?|4
            W|Write a plan sentence. Topic: the advantages and disadvantages of working from home.|In this essay, I will discuss the advantages and disadvantages of working from home.|8
            W|Write a final thought. Conclusion about protecting forests.|If we protect our forests today, our children will have a better tomorrow.|7
            W|Write it in one or two sentences — Sum up: learning languages helps your brain and your career.|To sum up, learning languages is good for both your brain and your career.|8
            W|Write it in one or two sentences — Hook + topic: 40% of food in India is wasted. Food waste.|Did you know that almost 40% of food in India is wasted? Food waste is a serious problem.|10
            X|In conclusion, another reason is that trees give us shade.|In conclusion, trees give us many benefits, such as clean air and shade.;To sum up, trees are essential for our cities.|No new reason in the conclusion.
            W|Write an introduction (2 sentences: hook + topic) for an essay about the importance of sleep.|Did you know that most adults don't get enough sleep? Sleep is essential for our health, mood and memory.|16
            W|Write a conclusion (2 sentences) for an essay about why cities need more parks.|To sum up, parks make cities healthier and happier places to live. Every new park is an investment in our future.|18
            P|Write an introduction (4 sentences) for an essay: 'Should junk food be banned in schools?' Include a hook, the topic, the issue and a plan.|Have you ever looked at what children buy in their school canteen? Junk food like chips and soft drinks is popular with students. However, many doctors say it is causing serious health problems. In this essay, I will discuss whether junk food should be banned in schools.|40|Introduction: have you ever, did you know, in this essay, will
            P|Write a conclusion (4 sentences) for an essay about the benefits of reading.|To sum up, reading has many benefits for people of all ages. It improves our vocabulary, our imagination and our concentration. For these reasons, I believe everyone should read every day. After all, a book can take us anywhere in the world.|40|Conclusion: to sum up, in conclusion, overall, for these reasons
            """),
        A2Step("coherence", "Coherence: reference words and repetition", "this, that, these, it, they, such — connect sentences", listOf("logical-order", "pronouns"), THOUGHT_ORGANIZATION,
            listOf(Sec("Refer back", "Use pronouns and reference words to connect sentences instead of repeating the same noun: it, they, this, these, that, such + noun, the former / the latter.",
                "Many people now work from home. This has changed the way cities look.", "I bought a new laptop. It is very fast.", "Some students cheat in exams. Such behaviour is unfair."),
                Sec("Clear reference", "Make sure the reader knows what 'it' or 'this' refers to. If it isn't clear, repeat the noun or use 'this + noun': This problem, This change, These ideas.",
                    "✗ The teacher spoke to the student, and she was angry. | Who was angry? → The teacher was angry and spoke to the student.")), """
            M|In 'Prices rose by 20%. This surprised everyone.', what does 'This' refer to?|The rise in prices|Everyone|20%|This = the previous idea.
            M|Which sentence avoids repetition best?|I met Ravi and his wife. They were very friendly.|I met Ravi and his wife. Ravi and his wife were very friendly.|I met Ravi and his wife. He were very friendly.|They = Ravi and his wife.
            M|Which phrase refers to a type of thing mentioned before?|Such behaviour|The former|For example|such + noun.
            M|Which sentence is NOT clear?|Arun told Vikram that he had won.|Arun told Vikram that Vikram had won.|Arun told Vikram, 'You've won!'|Who won? 'he' is unclear.
            O|Put the paragraph in order.|Our town recently opened a new library.;It has thousands of books and fifty computers.;This has made it very popular with students.;Many of them now study there every evening.|it, This, them connect the sentences.
            O|Put the paragraph in order.|Some people leave their engines running while they wait.;This wastes fuel and pollutes the air.;Such habits are easy to change.;Simply switching off the engine makes a big difference.|This, Such habits connect the sentences.
            O|Put the paragraph in order.|My grandparents grew up in a small village in Bihar.;They had no electricity until 1985.;This meant that they studied by lamplight.;These experiences taught them to value education.|They, This, These connect the sentences.
            F|Many students use their phones in class. ___ is a big problem for teachers.|This|This = the previous idea.
            F|I bought two shirts. ___ are both blue.|They|They = the shirts.
            F|Some drivers use their phones while driving. ___ behaviour is very dangerous.|Such|Such + noun.
            F|We visited Agra and Jaipur. The ___ is famous for the Taj Mahal.|former|the former = the first one.
            T|Replace the repeated noun with a pronoun.|The museum opened in 1990. The museum has a famous collection of coins.|The museum opened in 1990. It has a famous collection of coins.|it.
            T|Use 'This' to connect.|The company moved to Pune. The move created 200 new jobs.|The company moved to Pune. This created 200 new jobs.|This.
            T|Use 'These' to connect.|Doctors gave three pieces of advice. The three pieces of advice were simple.|Doctors gave three pieces of advice. These were simple.;Doctors gave three pieces of advice. These pieces of advice were simple.|These.
            W|Write it in one or two sentences — My brother has two dogs. My brother's dogs are very noisy.|My brother has two dogs. They are very noisy.|5
            W|Write it in one or two sentences — The government banned plastic bags. The ban has reduced waste.|The government banned plastic bags. This has reduced waste.|5
            X|I met Sita and Gita, and she was very kind.|I met Sita and Gita, and they were very kind.;I met Sita and Gita. Sita was very kind.|Unclear reference.
            W|Write two sentences about a change in your town, connected with 'This'.|A new flyover was built near my house. This has reduced traffic a lot.|12
            W|Write three sentences about a problem, using 'it', 'this' and 'such'.|Many people throw rubbish in the river. It makes the water dirty. This is dangerous, and such habits must stop.|16
            P|Write a paragraph (5 sentences) about a habit you want to change. Connect the sentences with it, this, these or such.|I spend too much time on my phone at night. It keeps me awake until very late. This makes me tired the next morning. These late nights also affect my mood at work. Such a habit is hard to break, but I'm going to try.|45|Reference: it, this, these, such, they
            P|Write a paragraph (5 sentences) about a festival in your region. Use reference words instead of repeating nouns.|Onam is the biggest festival in Kerala. It is celebrated in August or September. During this time, families make beautiful flower carpets called pookalam. They also prepare a huge feast with more than twenty dishes. These traditions bring everyone together.|35|Reference: it, this, these, they, such
            """),
        A2Step("planning", "Planning before you write", "Brainstorm, choose, order, outline", listOf("logical-order", "main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Four steps", "1. Brainstorm: write down every idea quickly. 2. Choose: keep the 2–3 strongest ideas. 3. Order: decide the best order (most important first or last). 4. Outline: one line per paragraph.",
                "Topic: Why I love my city.", "Brainstorm: food, people, weather, history, traffic, beaches, jobs.", "Choose: food, people, beaches. Order: people → food → beaches."),
                Sec("An outline", "Introduction (topic + opinion) → Paragraph 1 (idea + example) → Paragraph 2 (idea + example) → Conclusion. A 5-minute plan saves time and makes your writing clearer.",
                    "Intro: Chennai is a wonderful city.", "P1: friendly people — neighbours helped in the floods.", "P2: food — idlis, filter coffee.", "Conclusion: I'd never live anywhere else.")), """
            M|What is the first step in planning?|Brainstorm ideas|Write the conclusion|Check spelling|Brainstorm first.
            M|After brainstorming, what should you do?|Choose the strongest ideas|Use every idea|Start writing immediately|Choose.
            M|Topic: 'The benefits of exercise.' Which idea does NOT belong?|The history of the Olympic Games|Better sleep|More energy|Off-topic.
            M|What does an outline contain?|One line for each paragraph|Every sentence of the text|Only the title|Outline.
            O|Put the planning steps in order.|Brainstorm all your ideas.;Choose the two or three best ideas.;Decide the order of the ideas.;Write a short outline, then start writing.|Brainstorm, choose, order, outline.
            O|Put the outline in order.|Introduction: Online shopping is popular, but it has problems.;Paragraph 1: You can't touch or try the products.;Paragraph 2: Returns can be slow and difficult.;Conclusion: Shop online for simple items only.|Intro, P1, P2, conclusion.
            O|Put the outline in order.|Introduction: My first job taught me a lot.;Paragraph 1: Being on time — the day I was late.;Paragraph 2: Teamwork — the big project.;Conclusion: These lessons still help me today.|Intro, P1, P2, conclusion.
            F|The first step is to ___ ideas.|brainstorm|brainstorm.
            F|An ___ is a short plan with one line for each paragraph.|outline|outline.
            F|Choose the two or three ___ ideas.|strongest;best|Choose the best.
            F|A five-minute plan can ___ you time.|save|save time.
            W|Choose the two strongest ideas for: 'Why people should learn to swim.' Ideas: it's fun / it can save your life / swimming pools are blue / it's good exercise / my cousin is a swimmer|It can save your life and it's good exercise.|5
            W|Write a one-line plan for paragraph 1. Topic: The advantages of public transport. Idea: cheaper than a car.|Paragraph 1: Public transport is cheaper than owning a car — no fuel or parking costs.|9
            W|Write the introduction line of an outline. Topic: Should students wear uniforms? Your opinion: yes.|Introduction: I believe students should wear uniforms.|4
            W|Write it in one or two sentences — Ideas: clean air, quiet, few jobs, friendly people. Topic: life in a village. Choose and order the good points.|Life in a village is good because of the clean air, the quiet and the friendly people.|10
            W|Write it in one or two sentences — Ideas: cheap, healthy, fun, my bike is red. Topic: why I cycle to work.|I cycle to work because it is cheap, healthy and fun.|6
            X|Brainstorm: I will write the conclusion first and then think of ideas.|First I will brainstorm ideas, and then I will write the outline.;First, brainstorm ideas. Then choose, order and outline them.|Brainstorm first.
            W|Brainstorm five ideas for the topic 'How to stay healthy'.|Exercise every day, eat vegetables, sleep eight hours, drink water and reduce stress.|10
            W|Write a 4-line outline for an essay: 'The best holiday I've ever had'.|Introduction: My trip to Kerala was my best holiday. P1: the houseboat on the backwaters. P2: the food and the people. Conclusion: I want to go back one day.|25
            P|Write a short outline (4 lines) and then the introduction (2–3 sentences) for the essay 'Why everyone should learn to cook'.|Outline: Intro — cooking is a life skill. P1 — saves money. P2 — healthier food. Conclusion — start with simple dishes. Introduction: Many young people today never learn to cook. However, cooking is one of the most useful skills you can have. In this essay, I will explain why everyone should learn it.|45|Planning: outline, intro, introduction, P1, conclusion
            P|Write a 4-line outline for the essay 'The advantages and disadvantages of living in a big city'.|Introduction: More people are moving to big cities. Paragraph 1: Advantages — jobs, hospitals, entertainment. Paragraph 2: Disadvantages — traffic, pollution, high rents. Conclusion: Cities suit young people, but they need to become greener.|30|Planning: introduction, paragraph, conclusion
            """),
        A2Step("spoken-answer-b1", "Organising a spoken answer", "Answer, reason, example, extra — in about one minute", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("The 4-part answer", "When someone asks your opinion or experience: 1. ANSWER directly. 2. Give a REASON. 3. Add an EXAMPLE or a personal story. 4. Add something EXTRA (another point, a contrast or a final comment).",
                "Q: Do you prefer the city or the countryside?", "A: I prefer the city. The main reason is that there are more opportunities. For example, I found my job within a month of moving here. Having said that, I do miss the fresh air sometimes."),
                Sec("Buying time and linking", "Phrases to think: That's an interesting question. Let me think... Well, ... Linkers: The main reason is..., For example..., Also..., Having said that..., So overall...",
                    "That's a difficult question, but I'd say...", "So overall, I'm happy with my choice.")), """
            M|What should the first part of a spoken answer be?|A direct answer to the question|A long story|A question back|Answer first.
            M|Which phrase helps you think before answering?|That's an interesting question. Let me think...|In conclusion, yes.|Firstly, the end.|Thinking phrase.
            M|Which phrase adds a contrast at the end?|Having said that,...|For example,...|The main reason is...|Contrast.
            M|What is the best order?|Answer → reason → example → extra|Example → answer → extra → reason|Extra → reason → answer|4-part answer.
            O|Put the spoken answer in order.|Q: What's your favourite season?;I love the monsoon.;The main reason is that everything turns green and fresh.;For example, I love watching the rain from my balcony with a cup of tea.;Having said that, the traffic during the rains can be terrible!|Question, answer, reason, example, extra.
            O|Put the spoken answer in order.|Q: Would you like to live abroad?;Well, that's a difficult question.;I think I'd like to, at least for a few years.;The main reason is that I'd like to experience a different culture.;So overall, yes, but I'd come back home eventually.|Question, thinking, answer, reason, conclusion.
            O|Put the spoken answer in order.|Q: How do you usually relax?;I usually relax by cooking.;It helps me forget about work.;For instance, last Sunday I made biryani for the whole family.;Also, I sometimes go for a long walk in the evening.|Question, answer, reason, example, extra.
            F|The main ___ is that it's cheaper.|reason|The main reason.
            F|Having ___ that, I sometimes miss my old school.|said|Having said that.
            F|So ___, I'm very happy with my decision.|overall|So overall.
            F|That's an interesting ___. Let me think.|question|Thinking phrase.
            W|Give a direct answer. Q: Do you like cooking?|Yes, I really enjoy cooking.|3
            W|Add a reason with 'The main reason is'. I prefer trains to buses.|The main reason is that trains are more comfortable.|5
            W|Add something extra with 'Having said that'. I love living in Mumbai because there's so much to do.|Having said that, it's very crowded.|3
            W|Write it in one or two sentences — Q: Do you like your job? Answer: yes. Reason: I learn a lot.|Yes, I really like my job. The main reason is that I learn a lot every day.|10
            W|Write it in one or two sentences — Q: What did you do last weekend? Answer: visited my aunt. Example: we cooked together.|I visited my aunt last weekend. For example, we cooked a big lunch together.|8
            X|Q: Do you like sports? A: Football, cricket, I played, yes, because.|Yes, I love sports. The main reason is that they keep me fit. For example, I play cricket every Sunday.|Answer → reason → example.
            W|Answer this question in four parts (answer, reason, example, extra): 'What's the best way to learn English?'|I think the best way is to practise speaking every day. The main reason is that speaking builds confidence. For example, I talk to my colleagues in English at lunch. Having said that, reading is also very important.|35
            W|Answer this question in four parts: 'Do you prefer mornings or evenings?'|I prefer mornings. The main reason is that I have more energy. For example, I go for a run at six every day. Having said that, I enjoy relaxing evenings with my family too.|30
            P|Write a one-minute spoken answer (6 sentences) to: 'Tell me about a place you would like to visit.'|That's an interesting question. I would really like to visit Ladakh. The main reason is that I love mountains and I've never seen a desert in the snow. For example, I've watched many videos of Pangong Lake, and it looks magical. I'd also like to try the local food and stay in a homestay. Having said that, I need to save some money first!|60|Spoken: the main reason, for example, having said that, I would, I'd
            P|Write a one-minute spoken answer (6 sentences) to: 'What do you think about working from home?'|Well, I think working from home has advantages and disadvantages. Personally, I like it. The main reason is that I save two hours of travel every day. For example, I now have time to exercise in the morning. Having said that, I sometimes feel lonely without my colleagues. So overall, a mix of home and office would be perfect for me.|60|Spoken: the main reason, for example, having said that, overall, personally
            """),
        A2Step("reviews", "Writing a review", "Introduce, describe, evaluate, recommend", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("Structure", "1. Introduce: what, where, when (The film..., I stayed at...). 2. Describe: the main facts (story, food, service) — no spoilers. 3. Evaluate: good points and bad points with reasons. 4. Recommend: who would enjoy it, and your rating.",
                "Last weekend I watched the new film 'The Long Road'.", "It tells the story of two brothers who...", "The acting was excellent, but the film was too long.", "I'd recommend it to anyone who enjoys family dramas. 4/5."),
                Sec("Review language", "Positive: outstanding, well-made, worth a visit, highly recommended. Negative: disappointing, overpriced, slow, not worth it. Balance: The ... was great, although...; The only problem was...",
                    "The only problem was the noise from the street.", "It's definitely worth a visit.")), """
            M|What should the first part of a review do?|Introduce what you are reviewing|Give the ending of the story|Recommend it|Introduce first.
            M|Which sentence is a recommendation?|I'd recommend it to anyone who loves adventure.|The film is two hours long.|It was made in 2024.|Recommendation.
            M|Which sentence evaluates?|The acting was excellent, although the story was predictable.|The film is about a family.|I saw it on Saturday.|Evaluation = opinion with reasons.
            M|What should a film review NOT include?|The ending (spoilers)|The type of film|Your opinion|No spoilers.
            O|Put the review in order.|Last Saturday, I had dinner at Coastal Kitchen in Kochi.;The restaurant serves seafood dishes from Kerala.;The fish curry was outstanding, although the service was a little slow.;I'd highly recommend it to seafood lovers. 4/5.|Introduce, describe, evaluate, recommend.
            O|Put the review in order.|I recently read 'The White Tiger' by Aravind Adiga.;It tells the story of a poor village boy who becomes a driver in Delhi.;The writing is clever and funny, but some parts are quite dark.;It's definitely worth reading if you like stories about real life.|Introduce, describe, evaluate, recommend.
            O|Put the review in order.|Last month, we stayed at Green Valley Resort near Ooty.;The resort has small cottages, a pool and a garden.;The views were amazing; the only problem was the slow Wi-Fi.;I'd recommend it to families who want a peaceful break.|Introduce, describe, evaluate, recommend.
            F|The only ___ was the long queue at the entrance.|problem|The only problem was.
            F|It's definitely ___ a visit.|worth|worth a visit.
            F|I'd ___ this film to anyone who likes comedies.|recommend|recommend.
            F|The food was delicious, ___ the prices were high.|although;but|Balance.
            W|Write an introduction sentence for a review. A café called Brew House in Pune, visited last Sunday.|Last Sunday, I visited Brew House, a café in Pune.|6
            W|Write a balanced evaluation. Hotel: great location, small rooms.|The location was perfect, although the rooms were quite small.|6
            W|Write a recommendation. Film: exciting action, very loud, good for teenagers.|I'd recommend it to teenagers who love action films.|5
            W|Write it in one or two sentences — The museum was interesting. The café inside was expensive.|The museum was interesting, although the café inside was expensive.|6
            W|Write it in one or two sentences — The phone has a great camera. Its battery doesn't last long.|The phone has a great camera, but its battery doesn't last long.|7
            X|The film was good, in the end the hero dies and his wife cries.|The film was good, with excellent acting and a moving story.;The film was good, although the ending was sad.|No spoilers in a review.
            W|Write a two-sentence review of a restaurant or café you know (evaluation + recommendation).|The masala dosa at Udupi Café is crispy and delicious, although the place gets very crowded. I'd recommend going early on a weekday.|20
            W|Write a two-sentence review of a film, book or series you know without giving away the ending.|'Panchayat' is a funny and warm series about a young man working in a village office. I'd recommend it to anyone who enjoys gentle comedy.|20
            P|Write a review (6 sentences) of a place you have visited: introduce, describe, evaluate (good and bad) and recommend.|Last December, I visited the Victoria Memorial in Kolkata. It is a huge white marble building with a museum and beautiful gardens. The museum has interesting paintings and objects from Indian history. The gardens are perfect for a relaxing walk, although they get very crowded on Sundays. The only problem was the long queue for tickets. I'd definitely recommend it to anyone interested in history.|55|Review: recommend, worth, although, the only problem, but
            P|Write a review (6 sentences) of a film, book or app: introduce, describe, evaluate and recommend.|Last week I watched the film '3 Idiots' again. It tells the story of three engineering students and their friendship. The film is funny but also has an important message about education. The acting is excellent, especially by the three main actors. The only problem is that it is quite long. I'd recommend it to every student and parent.|55|Review: recommend, worth, although, the only problem, but
            """),
    )
}
