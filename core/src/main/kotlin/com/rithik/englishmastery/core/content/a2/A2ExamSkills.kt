package com.rithik.englishmastery.core.content.a2

/** A2 examination bank: sentence construction, organizing thoughts, vocabulary and listening. */
internal object A2ExamSkills {
    const val SENTENCE = """
        C|The shop was closed. We went to the supermarket.|The shop was closed, so we went to the supermarket.;The shop was closed so we went to the supermarket.|so = result.
        C|I was tired. I finished the report.|I was tired, but I finished the report.;I was tired but I finished the report.|but = contrast.
        C|I was cooking. My friend called.|While I was cooking, my friend called.;My friend called while I was cooking.;I was cooking when my friend called.|while + background.
        C|I have a cousin. He works in Singapore.|I have a cousin who works in Singapore.;I have a cousin that works in Singapore.|who replaces 'he'.
        C|This is the phone. I bought it last week.|This is the phone which I bought last week.;This is the phone that I bought last week.;This is the phone I bought last week.|which/that replaces 'it'.
        C|He went to the pharmacy. He wanted to buy some medicine.|He went to the pharmacy to buy some medicine.|to + verb = purpose.
        C|It might rain. We'll stay at home.|If it rains, we'll stay at home.;If it rains, we will stay at home.;We'll stay at home if it rains.|First conditional.
        C|We had dinner. Then we went for a walk.|After we had dinner, we went for a walk.;We went for a walk after we had dinner.;We had dinner before we went for a walk.|after/before.
        C|The hotel was cheap. It was very clean.|The hotel was cheap, and it was very clean.;The hotel was cheap and very clean.;The hotel was cheap and it was very clean.|and adds.
        C|We can take a taxi. We can walk.|We can take a taxi, or we can walk.;We can take a taxi or walk.;We can take a taxi or we can walk.|or = choice.
        C|I want a room. It should have a balcony.|I want a room with a balcony.|with + feature.
        C|She studied hard. She passed the exam.|She studied hard, so she passed the exam.;She passed the exam because she studied hard.|cause and result.
        X|Because I missed the bus.|I was late because I missed the bus.;I took a taxi because I missed the bus.|A because-clause needs a main clause.
        X|My sister lives in Pune she is a nurse.|My sister lives in Pune. She is a nurse.;My sister lives in Pune, and she is a nurse.;My sister lives in Pune, where she is a nurse.|Separate or join the two sentences.
        X|It was cold, we stayed inside.|It was cold, so we stayed inside.;It was cold. We stayed inside.|Use so or a full stop.
        X|Could you tell me what time does the bank open?|Could you tell me what time the bank opens?|Indirect question: no 'does'.
        X|The man who he sold me the car was very friendly.|The man who sold me the car was very friendly.|No extra pronoun.
        X|I visit often my grandparents.|I often visit my grandparents.|Adverb before the main verb.
        X|I don't like horror films too.|I don't like horror films either.|either for negatives.
        X|She bought a leather black new bag.|She bought a new black leather bag.|Age → colour → material.
        X|I'll text you when I will arrive.|I'll text you when I arrive.;I will text you when I arrive.|Present simple after when.
        X|Went to the cinema with my friends.|I went to the cinema with my friends.;We went to the cinema with my friends.|Add a subject.
        X|Would you mind to wait here?|Would you mind waiting here?|mind + -ing.
        X|I bought a bag. The bag is very useful.|I bought a bag. It's very useful.;I bought a bag. It is very useful.|Use a pronoun.
        A|I usually have breakfast at seven thirty.
        A|Do you know what time the bank closes?
        A|While I was waiting for the bus, it started to rain.
        A|The doctor who treated my mother was very kind.
        A|She saved money every month to buy a scooter.
        A|If you need any help, please call me.
        A|I've already finished the report.
        A|She was too tired to go out last night.
        T|Make it polite with 'Could you'.|Close the gate.|Could you close the gate, please?;Could you close the gate?|Could you + verb?
        T|Make it indirect with 'Do you know'.|Where does she live?|Do you know where she lives?|No 'does' in indirect questions.
        T|Join with 'who'.|That's the boy. He won the race.|That's the boy who won the race.;That's the boy that won the race.|who replaces he.
        T|Add 'already' in the correct place.|They have left for the airport.|They have already left for the airport.;They've already left for the airport.|already after have.
        T|Use 'not as... as'.|My phone is older than yours.|My phone isn't as new as yours.;My phone is not as new as yours.|not as + adjective + as.
        T|Start with 'Before'.|Turn off the lights before you leave.|Before you leave, turn off the lights.|Comma after the time clause.
        M|Which sentence is complete and correct?|We stayed at home because it was raining.|Because it was raining.|Stayed at home because raining.|It has a main clause.
        M|Which sentence is correct?|I like cricket, and my brother likes it too.|I like cricket, my brother likes it too.|I like cricket and, my brother likes too.|Join with and.
        M|Which sentence is the most polite?|Would you mind closing the door?|Close the door.|You close the door now.|Would you mind + -ing.
        M|Which sentence is correct?|He's the man with the grey beard.|He's the man with grey beard he.|He's the grey beard with man.|noun + with + feature.
        M|Which sentence is correct?|I was surprised by the news.|I was surprising by the news.|The news was surprised.|-ed for feelings.
        C|I was hungry. I had a big lunch.|I was hungry, so I had a big lunch.;I had a big lunch because I was hungry.|so/because.
        C|The film was long. It was very good.|The film was long, but it was very good.;The film was long but very good.|but = contrast.
        C|I saw a man. He was selling flowers.|I saw a man who was selling flowers.;I saw a man selling flowers.|who replaces he.
        C|We stayed at a hotel. It had a pool.|We stayed at a hotel which had a pool.;We stayed at a hotel that had a pool.;We stayed at a hotel with a pool.|which/that/with.
        C|I'll finish this. Then I'll call you.|I'll call you when I finish this.;When I finish this, I'll call you.;After I finish this, I'll call you.;I'll call you after I finish this.|Time clause + present.
        C|She saved money. She wanted to buy a laptop.|She saved money to buy a laptop.|to + verb = purpose.
        C|You might need help. Call me.|If you need help, call me.;Call me if you need help.|if + condition.
        C|I was walking home. It started to rain.|While I was walking home, it started to rain.;I was walking home when it started to rain.;It started to rain while I was walking home.|while/when.
        X|I have been to Delhi last year.|I went to Delhi last year.|Past time → past simple.
        X|The water isn't enough warm for swimming.|The water isn't warm enough for swimming.|adjective + enough.
        X|Do you know where is the post office?|Do you know where the post office is?|Indirect question order.
        X|The hotel was very comfortable but, it was expensive.|The hotel was very comfortable, but it was expensive.|Comma before but.
        X|I didn't went to work yesterday.|I didn't go to work yesterday.;I did not go to work yesterday.|didn't + base verb.
        X|My father and me cooked dinner.|My father and I cooked dinner.|Subject pronoun: I.
        X|It was the most hottest day of the year.|It was the hottest day of the year.|No most with -est.
        X|She speaks very good Hindi and English very good.|She speaks Hindi and English very well.;She speaks very good Hindi and English.|Adverb well after the verb.
        X|I'm looking forward to meet you.|I'm looking forward to meeting you.;I am looking forward to meeting you.|look forward to + -ing.
        X|We arrived to Chennai at night.|We arrived in Chennai at night.|arrive in + city.
        A|I have lived in this city for ten years.
        A|Would you like me to carry your bag?
        A|She didn't come because she was ill.
        A|The museum that we visited was very old.
        A|We're going to visit Jaipur next month.
        A|It takes forty minutes to get to work.
        T|Make it negative.|She has finished her homework.|She hasn't finished her homework.;She has not finished her homework.|has + not.
        T|Make a question.|The children were sleeping at ten.|Were the children sleeping at ten?|Were + subject + -ing.
        T|Rewrite with 'used to'.|When I was young, I played cricket every day.|When I was young, I used to play cricket every day.|used to + verb.
        T|Change to the past simple.|I buy fruit at the market.|I bought fruit at the market.|buy → bought.
        T|Rewrite with 'too'.|The bag isn't light enough for me to carry.|The bag is too heavy for me to carry.|too + opposite adjective.
        T|Rewrite with 'the most'.|No room in the house is more comfortable than this one.|This is the most comfortable room in the house.|superlative.
        M|Which sentence is correct?|I've just finished my lunch.|I've finished just my lunch.|I just have finished my lunch.|just before the participle.
        M|Which sentence is correct?|If I see her, I'll give her the book.|If I will see her, I give her the book.|If I see her, I gave her the book.|First conditional.
        M|Which sentence is correct?|The man who works here is my uncle.|The man which works here is my uncle.|The man who he works here is my uncle.|who; no extra pronoun.
        M|Which sentence is correct?|I'm interested in history.|I'm interesting in history.|I'm interested on history.|interested in.
        M|Which sentence is correct?|She doesn't like coffee, and I don't either.|She doesn't like coffee, and I don't too.|She doesn't like coffee, and either I don't.|either in negatives.
        W|Write one sentence about your plans for tomorrow with 'if'.|If I finish work early tomorrow, I'll go to the gym.|8
        W|Write one sentence about a person you know with 'who'.|My aunt is a woman who always helps other people.|8
        W|Write one sentence about yesterday with 'while'.|While I was walking to work, I met an old friend.|8
        W|Write one sentence with 'so that'.|I wrote a list so that I wouldn't forget anything.|8
        W|Write two sentences: one with 'but' and one with 'so'.|I wanted to go out, but it was raining. I was tired, so I went to bed early.|12
        W|Write a polite request you could make to a hotel receptionist.|Could you tell me what time breakfast is served, please?|8
        W|Write a sentence comparing two places you know.|Mumbai is busier than Pune, but Pune is more relaxed.|8
        W|Write a sentence about something you've never done.|I've never travelled by plane, but I'd like to.|7
        W|Write a sentence with 'because' about why you are learning English.|I'm learning English because I want a better job.|8
        W|Write a sentence about your morning routine with 'after'.|After I have breakfast, I take the bus to work.|8
    """

    const val ORGANIZING = """
        O|Put the email in order.|Hi Neha,;Thank you for the lovely birthday present.;I'm wearing the scarf right now!;Let's meet for coffee soon.;Love, Asha|Greeting, thanks, detail, suggestion, ending.
        O|Put the story in order.|Last Sunday, we went to the beach.;Suddenly, it started to rain heavily.;We ran to a small café.;We drank hot tea until the rain stopped.;In the end, it was a fun day.|Setting, problem, action, action, ending.
        O|Put the instructions in order.|First, wash the rice.;Next, put it in a pot with water.;Then, cook it for fifteen minutes.;Finally, serve it hot.|First, next, then, finally.
        O|Put the paragraph in order.|Cycling is a great way to travel.;It's cheap because you don't need petrol.;It's also healthy.;For example, my uncle lost five kilos in two months.|Topic, reason, reason, example.
        O|Put the complaint in order.|Dear Sir or Madam,;I am writing about my order number 4512.;The shoes I received are the wrong size.;I would like to exchange them.;Yours faithfully, Ravi Kumar|Greeting, topic, problem, request, ending.
        O|Put the opinion in order.|I think students should learn to cook.;It helps them live independently.;Some people say there isn't enough time.;However, a short weekly class is enough.|Opinion, reason, other side, final view.
        O|Put the problem-solution text in order.|Traffic is a big problem in our city.;As a result, people are late for work.;One solution is to build more metro lines.;Companies could also let people work from home.|Problem, effect, solution, solution.
        O|Put the comparison in order.|I'm choosing between two phones.;Phone A is cheaper.;Phone B has a better camera.;Both have good batteries.;I'll choose Phone B because I love taking photos.|Topic, A, B, common, choice.
        O|Put the invitation in order.|Hi Ravi,;We're having a small party on Saturday.;It starts at seven at my flat.;Please bring some snacks if you can.;Let me know by Thursday!|Greeting, event, details, request, reply.
        O|Put the description in order.|My best friend is called Meena.;She's tall with long curly hair.;She's funny and very kind.;She always helps me when I have problems.|Who, appearance, personality, example.
        O|Put the biography in order.|My grandfather was born in 1950.;He left school at fourteen to work on a farm.;In 1975, he opened a small shop.;Later, the shop became very successful.;He retired last year.|Time order.
        O|Put the apology in order.|Hi Sita,;I'm really sorry I missed your party.;My train was delayed for three hours.;Can I take you out for dinner to say sorry?;Love, Kiran|Greeting, apology, reason, offer, ending.
        O|Put the routine in order.|I get up at six.;After that, I go for a walk.;Then I have breakfast with my family.;I leave for work at eight thirty.|Morning order.
        O|Put the review in order.|Spice Garden is a small restaurant near the station.;The food is delicious and fresh.;However, the service is slow.;Overall, I'd recommend it for a quiet dinner.|Introduction, positive, negative, overall.
        O|Put the summary steps in order.|Read the whole text.;Find the main idea.;Choose the key details.;Write it in your own words.|Summary process.
        M|Which is the best topic sentence for a paragraph about your town?|My town is small, but it has everything I need.|There is a bank on Main Road.|I bought bread yesterday.|A topic sentence gives the main idea.
        M|Which sentence does NOT belong in a paragraph about healthy habits?|My cousin lives in Canada.|I walk for thirty minutes every day.|I drink a lot of water.|It's off-topic.
        M|Which linker shows contrast?|However|For example|Also|However = contrast.
        M|Which linker introduces an example?|For example|However|In conclusion|For example.
        M|Which linker shows a result?|As a result|Although|Such as|As a result = effect.
        M|Which is the best ending for an informal email?|See you soon, Ravi|Yours faithfully, Ravi|Dear Ravi|Informal ending.
        M|Which is the best opening for a formal email when you don't know the name?|Dear Sir or Madam,|Hi friend,|Hey there,|Formal opening.
        M|Which sentence is a good conclusion?|In the end, it was the best trip of my life.|First, we packed our bags.|We left at six.|A conclusion gives a final thought.
        M|Which sentence gives a reason?|I prefer trains because I can sleep.|I prefer trains.|For example, the Rajdhani.|because = reason.
        M|What should a summary NOT include?|Your own opinion|The main idea|The key facts|Summaries report facts.
        M|Which is the best answer to 'Do you like your job?'|Yes, I do. My colleagues are friendly, and I learn a lot.|Yes.|Job good.|Answer + reason + detail.
        M|In a story, what usually comes first?|The setting: when, where and who|The ending|The lesson|Setting first.
        M|Which phrase introduces the other side of an argument?|On the other hand,|For example,|Firstly,|On the other hand.
        M|Which is the best first step when you write a short email?|Decide why you are writing.|Choose a long word.|Write the ending first.|Purpose first.
        M|Which sentence offers a solution?|The council should repair the roads.|The roads are bad.|Many cars use this road.|should + action.
        M|Which order is best for a paragraph?|Main idea → reasons → example → conclusion|Example → conclusion → main idea|Conclusion → example → reasons|Logical order.
        M|Which sentence asks for a reply in an invitation?|Please let me know by Friday if you can come.|The party is at seven.|There will be music.|let me know.
        M|Which is the clearest instruction?|First, press the green button.|The button is green and you might press.|Green button.|Imperative + sequence word.
        M|Which sentence describes a feeling in a story?|I was so nervous that my hands were shaking.|The room was big.|It was Tuesday.|Feelings make stories vivid.
        O|Put the email in order.|Dear Mr Rao,;I would like to book a room for two nights.;We will arrive on Friday evening.;Could you tell me if breakfast is included?;Yours sincerely, Anil Kumar|Greeting, request, detail, question, ending.
        O|Put the story in order.|Last year, I went to Delhi for an interview.;On the way, my train was very late.;I was worried that I would miss the interview.;Luckily, the company let me start an hour later.;In the end, I got the job!|Setting, problem, feeling, solution, ending.
        O|Put the instructions in order.|First, turn off the power.;Next, open the back of the machine.;Then, change the battery.;Finally, close it and turn the power on.|Sequence.
        O|Put the paragraph in order.|Living near the sea has many advantages.;The air is fresh and clean.;You can go swimming every day.;For example, my cousin in Vizag swims every morning.|Topic, reason, reason, example.
        O|Put the message in order.|Hi Ravi,;I'm sorry, but I can't come to the meeting tomorrow.;My son is ill and I need to take him to the doctor.;Could we meet on Thursday instead?;Thanks, Kiran|Greeting, problem, reason, suggestion, ending.
        O|Put the opinion in order.|In my opinion, children should play sports.;Sport keeps them healthy.;It also teaches them teamwork.;Some people say it takes time from studying.;However, I think it helps them study better.|Opinion, reasons, other side, final view.
        O|Put the description in order.|My hometown is a small town in Andhra Pradesh.;It's famous for its mangoes.;The people are very friendly.;The only problem is that there are few jobs.|Where, famous for, people, problem.
        O|Put the review in order.|Last week I watched a new Tamil film.;It's a thriller about a missing girl.;The story is exciting and the music is good.;However, the ending is a bit confusing.;Overall, I'd give it four stars.|Intro, about, positive, negative, overall.
        O|Put the routine in order.|I wake up at six thirty.;First, I drink a glass of water.;Then I go for a short walk.;After breakfast, I take the metro to work.|Morning order.
        O|Put the problem-solution text in order.|Many people in our building waste water.;As a result, the tank is often empty.;One solution is to fix the leaking taps.;We could also put up signs about saving water.|Problem, effect, solutions.
        O|Put the invitation reply in order.|Hi Meena,;Thanks so much for inviting me to your party.;I'd love to come.;Can I bring anything?;See you on Saturday, Asha|Greeting, thanks, acceptance, offer, ending.
        O|Put the biography in order.|Sunita Williams was born in 1965 in the USA.;Her father was from Gujarat.;She became an astronaut in 1998.;Later, she spent many months on the International Space Station.|Time order.
        O|Put the comparison in order.|I'm choosing between two flats.;The first one is bigger.;The second one is closer to my office.;Both have a balcony.;I'll choose the second one because I hate long journeys.|Topic, A, B, both, choice.
        O|Put the cause-effect chain in order.|I didn't charge my phone.;The battery died in the afternoon.;I couldn't call a taxi.;As a result, I walked home in the rain.|Cause → effects.
        O|Put the complaint reply in order.|Dear Ms Das,;Thank you for your email.;I am very sorry that your order arrived late.;We have refunded the delivery charge.;Kind regards, Customer Service|Greeting, thanks, apology, solution, ending.
        O|Put the summary steps in order.|Read the text carefully.;Underline the main idea.;Note two or three key facts.;Write a short summary in your own words.|Summary process.
        O|Put the three-part answer in order.|Yes, I really like my city.;It's green and peaceful.;For example, there's a beautiful lake near my house.|Answer, reason, example.
        O|Put the notice in order.|NOTICE: LIFT NOT WORKING;The lift in Block B will not work on Monday.;Engineers will repair it from 9 am to 5 pm.;Please use the stairs.;We are sorry for any inconvenience.|Title, what, when, action, apology.
        M|Which is the best topic sentence for a paragraph about online learning?|Online learning has many advantages for busy people.|I watched a video yesterday.|My laptop is new.|Main idea.
        M|Which sentence gives an example?|For example, I learned to cook from online videos.|Online learning is useful.|In conclusion, it's good.|For example.
        M|Which linker adds a similar idea?|Also|However|So|Also = addition.
        M|Which is the best way to end a complaint email?|I look forward to hearing from you.|See you soon!|Lots of love.|Formal ending.
        M|Which sentence states a problem?|There aren't enough buses in the evening.|The council should add more buses.|If there are more buses, people will be happy.|A problem describes what's wrong.
        M|Which phrase introduces a final opinion?|Overall,|For example,|First,|Overall = in general.
        M|What comes first in a biography?|When and where the person was born|What they achieved last year|Your opinion|Time order.
        M|Which sentence is a good opening for a story?|One rainy evening, I was walking home from work.|In the end, I was happy.|That's why I love rain.|Setting first.
        M|Which sentence asks for a reply politely?|Please let me know if this date is OK.|Reply now.|You must answer.|let me know.
        M|Which is the best order for instructions?|First, next, then, finally|Finally, first, then, next|Then, finally, first, next|Sequence words.
        M|Which sentence shows a result?|It was raining, so we stayed inside.|It was raining.|Because it was raining.|so = result.
        M|Which sentence shows the other side of an argument?|Some people say exams are stressful.|I think exams are useful.|Exams are in March.|Some people say...
        M|Which detail does NOT support 'My grandmother is very generous'?|She has grey hair.|She gives food to her neighbours.|She helps poor students with their fees.|Appearance doesn't show generosity.
        M|In an informal email, which opening is best?|Hi Sita,|Dear Sir or Madam,|To whom it may concern,|Informal opening.
        M|Which sentence offers help in a message?|Let me know if I can help.|I'm busy.|Goodbye.|Offering help.
        M|Which sentence is the best conclusion for a text about a trip?|It was a trip I'll never forget.|We left at six.|The hotel had a pool.|Final thought.
        M|Which sentence makes a choice with a reason?|I'll take the train because it's more comfortable.|The train is fast.|Both are good.|Choice + because.
        P|Write an email to a friend inviting them to a weekend trip. Include where, when and what to bring.|Hi Ravi, we're going to Ananthagiri Hills on Saturday. We'll leave at six in the morning by car. Please bring comfortable shoes, water and a jacket. Let me know by Thursday if you can come!|30|when:saturday,sunday,morning,at
        P|Write a short story about a day when something went wrong. Use first, then and in the end.|Last Monday was terrible. First, I woke up late. Then I missed the bus and had to walk. When I arrived, the meeting had started. In the end, my manager laughed and said it was OK.|30|order:first,then,in the end
        P|Write a paragraph describing your favourite place in your town. Start with a topic sentence.|The lake near my house is my favourite place. It's quiet and green, and there are lots of birds. In the evenings, I walk around it with my family. It helps me relax after a busy day.|30
        P|Write your opinion: 'Is it better to live in a city or a village?' Give two reasons.|In my opinion, it's better to live in a city. Firstly, there are more jobs. Secondly, there are better hospitals and schools. However, cities are noisy, so I sometimes visit my village.|30|opinion:in my opinion,I think,I believe
        P|Write a formal email to a hotel complaining that your room was dirty. Say what you want.|Dear Sir or Madam, I stayed in room 204 at your hotel last weekend. Unfortunately, the room was dirty, and the bathroom had no towels. I would like a partial refund. Yours faithfully, Anita Rao|30|request:would like,please
        P|Write instructions for something you know how to do, in four steps.|First, open the app and log in. Next, choose 'Pay bills'. Then, enter your customer number. Finally, check the amount and press 'Pay'.|20|steps:first,next,then,finally
        P|Write a thank-you message to a teacher or colleague who helped you. Say how they helped.|Dear Mrs Iyer, thank you so much for helping me prepare for my interview. Your advice about answering questions really helped, and I got the job! I'm very grateful. Best wishes, Priya|25|thanks:thank
        P|Compare two ways to spend a weekend and say which you prefer.|I can spend the weekend at home or go out with friends. Staying at home is relaxing and cheap. Going out is more fun, but it's expensive. I prefer staying at home because I'm tired after the week.|30|compare:than,but,prefer,both
        P|Write about a problem in your area and one or two solutions.|There isn't enough parking near the market. As a result, cars block the road. One solution is to build a car park. The town could also start a bus service to the market.|25|solution:solution,should,could
        P|Write a short review of a film, book or restaurant. Give one good point and one bad point.|I watched 'Lucky Star' last week. It's a comedy about a young man who loses a lottery ticket. The actors are brilliant. However, the second half is too long. Overall, it's a fun film.|30|contrast:however,but
    """

    const val VOCABULARY = """
        M|'I need to ___ an appointment with the doctor.'|make|do|take|make an appointment.
        M|'Could you ___ me a favour?'|do|make|give|do someone a favour.
        M|'We ___ a great time at the wedding.'|had|made|did|have a good time.
        M|What does 'reasonable' mean in 'The prices are reasonable'?|not too expensive|very high|unfair|reasonable = fair, not too high.
        M|What does 'cancel' mean?|decide that a planned event will not happen|start something early|arrive late|cancel = stop a plan.
        M|Which word means 'to give something to someone for a short time'?|lend|borrow|steal|lend = give temporarily.
        M|Which word means 'the money you get back when you return something'?|refund|receipt|discount|refund.
        M|'I'm looking ___ my keys. Have you seen them?'|for|after|at|look for = try to find.
        M|'Can you look ___ my cat while I'm away?'|after|for|up|look after = take care of.
        M|'Please ___ in this form.'|fill|full|feel|fill in a form.
        M|'The plane ___ off at six.'|took|got|went|take off = leave the ground.
        M|'I ___ up at six every day.'|get|go|take|get up.
        M|'Turn ___ the TV, please. I'm trying to sleep.'|off|on|up|turn off.
        M|What's the opposite of 'crowded'?|empty|busy|full|crowded ↔ empty.
        M|What's the opposite of 'cheap'?|expensive|poor|free|cheap ↔ expensive.
        M|What's the opposite of 'arrive'?|leave|reach|come|arrive ↔ leave.
        M|Which word means the same as 'start'?|begin|finish|stop|start = begin.
        M|Which word means the same as 'big'?|large|tiny|narrow|big = large.
        M|Where do you go to get medicine?|a pharmacy|a bakery|a stationery shop|pharmacy = chemist.
        M|Who repairs water pipes?|a plumber|an electrician|a tailor|plumber.
        M|Who makes and repairs clothes?|a tailor|a mechanic|a carpenter|tailor.
        M|What do you call the paper you get after you pay?|a receipt|a ticket|a recipe|receipt.
        M|'My flight was ___ because of fog.'|delayed|cancelled for|late on|delayed = later than planned.
        M|'I'm very ___ about my exam tomorrow.'|nervous|nervously|nerve|adjective after be.
        M|'She's ___ in history.'|interested|interesting|interest|interested in.
        M|'It's a ___ film. You should see it.'|wonderful|wonderfully|wonder|adjective before noun.
        M|Which word goes with 'homework'?|do|make|take|do homework.
        M|Which word goes with 'a mistake'?|make|do|have|make a mistake.
        M|Which word goes with 'a photo'?|take|make|do|take a photo.
        M|Which word goes with 'a shower'?|have|make|do|have a shower.
        M|What does 'on time' mean?|at the correct time|late|very early|on time = punctual.
        M|What does 'in advance' mean?|before|after|during|in advance = beforehand.
        M|What is a 'deadline'?|the last time to finish something|a type of line|a long meeting|deadline.
        M|What does 'fragile' mean?|easily broken|very heavy|very cheap|fragile.
        M|'The ___ is the person who rents a flat from the owner.'|tenant|landlord|neighbour|tenant.
        M|'Can I pay by ___?'|card|cart|credit|pay by card.
        M|'I'd like a ___ ticket. I'm coming back on Sunday.'|return|single|one|return = there and back.
        M|'There's a ___ on my shirt. Can you clean it?'|stain|stamp|stair|stain = dirty mark.
        M|Which word describes a person who is always on time?|punctual|lazy|rude|punctual.
        M|Which word describes someone who gives a lot?|generous|selfish|mean|generous.
        F|I'm sorry, the tickets are ___ out.|sold|sold out = none left.
        F|Can I ___ your pen for a minute?|borrow|borrow = take for a short time.
        F|Don't forget to ___ the receipt. You might need it.|keep|keep = not throw away.
        F|We need to ___ a decision today.|make|make a decision.
        F|She ___ her driving test on the first try.|passed|pass a test.
        F|He ___ his job last month and now he's looking for a new one.|lost;left;quit|lose a job.
        F|I've ___ weight since I started running.|lost|lose weight.
        F|Please ___ quiet in the library.|be;keep|be quiet.
        F|I'm going to ___ a taxi to the airport.|take;get|take a taxi.
        F|Could you turn the music ___? It's too loud.|down|turn down = make quieter.
        F|We ran ___ of milk, so I went to the shop.|out|run out of = have none left.
        F|My grandmother ___ me stories when I was a child.|told|tell a story.
        F|I'm ___ forward to seeing you.|looking|look forward to.
        F|The meeting has been ___ until next week.|postponed;moved|postpone = move later.
        F|It's very ___ outside. Take a jacket.|cold;windy|weather adjective.
        F|I usually ___ the bus to work.|take;catch|take/catch a bus.
        F|Could you ___ me the way to the station?|tell;show|tell someone the way.
        F|She ___ a lot of money on clothes.|spends|spend money on.
        F|I ___ my keys at home, so I couldn't open the door.|left|leave → left.
        F|He was ___ in Chennai in 1990.|born|was born.
        F|Can you ___ me up at the station at six?|pick|pick up = collect.
        F|The film was so ___ that I laughed all the time.|funny|funny = makes you laugh.
        F|My phone ___ is low. I need to charge it.|battery|phone battery.
        F|The shop gives a ten per cent ___ to students.|discount|discount = lower price.
        F|I need to ___ some money from the ATM.|take out;withdraw;get|take out money.
        F|Excuse me, is this seat ___?|free;taken|Is this seat free?
        F|We ___ a lot of photos on holiday.|took|take photos.
        F|Can I try this shirt ___?|on|try on clothes.
        F|My sister and I ___ on very well.|get|get on = have a good relationship.
        F|I'll ___ you back in ten minutes.|call;ring|call back.
    """

    const val LISTENING = """
        L|The train to Mysore will now leave from platform nine.|The train will leave from platform ___.|nine;9|Listen for the platform.
        L|Your appointment is on Thursday at a quarter past three.|Your appointment is on ___.|Thursday|Listen for the day.
        L|The concert has been moved to the City Hall because of the rain.|The concert has been moved to the City ___.|Hall|Listen for the new place.
        L|A large coffee and a cheese sandwich, please.|A large coffee and a cheese ___, please.|sandwich|Listen for the food.
        L|I've lived in this city for twelve years.|I've lived in this city for ___ years.|twelve;12|Listen for the number.
        L|The museum is closed on Mondays for cleaning.|The museum is closed on ___.|Mondays|Listen for the day.
        L|Please bring your passport and two photos.|Please bring your passport and two ___.|photos|Listen for what to bring.
        L|The total comes to eight hundred and fifty rupees.|The total comes to ___ rupees.|850;eight hundred and fifty|Listen for the price.
        L|We're flying to Kolkata on the nineteenth.|We're flying to Kolkata on the ___.|nineteenth;19th|Listen for the date.
        L|Turn left at the hospital, and it's on your right.|Turn left at the ___.|hospital|Listen for the landmark.
        L|The doctor told me to rest for a week.|The doctor told me to rest for a ___.|week|Listen for the time.
        L|There's a twenty per cent discount on all shoes this weekend.|There's a ___ per cent discount.|twenty;20|Listen for the number.
        Q|Hi, it's Kavya. I'm stuck in traffic, so I'll be about twenty minutes late. Please start without me.|What does Kavya want?|The others to start without her|To cancel the meeting|Someone to pick her up|'Please start without me.'
        Q|The Chennai Express will leave at seven forty instead of six thirty because of a technical problem.|Why is the train late?|A technical problem|Bad weather|A late crew|'because of a technical problem'.
        Q|I'd like to return this jacket. It's too small. — Do you have the receipt? — Yes, here. — OK, would you like a bigger size or a refund? — A bigger size, please.|What will the customer get?|A bigger size|A refund|A different colour|'A bigger size, please.'
        Q|Take one tablet twice a day after meals, and don't drink coffee while you're taking them.|What should the patient avoid?|Coffee|Meals|Water|'don't drink coffee'.
        Q|Are you free on Saturday? — Sorry, I'm going to my cousin's wedding. How about Sunday? — Sunday's perfect.|When will they meet?|Sunday|Saturday|Next week|'Sunday's perfect.'
        Q|The hotel room was lovely, and the staff were friendly, but the breakfast was disappointing.|What was the problem?|The breakfast|The room|The staff|'the breakfast was disappointing'.
        Q|I've worked here for three years. Before that, I was a teacher in a village school.|What was the speaker's job before?|Teacher|Nurse|Driver|'I was a teacher'.
        Q|Excuse me, does this bus go to the airport? — No, you need the number two-sixteen. It stops across the road.|Where does the airport bus stop?|Across the road|Here|At the station|'It stops across the road.'
        Q|Tomorrow will be cloudy in the morning, with heavy rain in the afternoon. The weekend will be sunny.|When will it rain heavily?|Tomorrow afternoon|Tomorrow morning|At the weekend|'heavy rain in the afternoon'.
        Q|Membership is fifteen hundred a month, but students pay a thousand with an ID card.|How much do students pay?|1,000 rupees|1,500 rupees|500 rupees|'students pay a thousand'.
        Q|I'm sorry, the manager isn't here. She'll be back after lunch, at about two.|When will the manager be back?|At about two|Tomorrow|In ten minutes|'at about two'.
        Q|We used to live in a small flat, but last year we moved to a house with a garden.|What do they have now?|A house with a garden|A small flat|A big flat|'we moved to a house with a garden'.
        Q|Attention, shoppers. The store will close in fifteen minutes. Please take your items to the checkout.|What should shoppers do?|Go to the checkout|Leave immediately|Come back tomorrow|'take your items to the checkout'.
        Q|My grandfather is eighty, but he still walks five kilometres every morning.|What does the grandfather do every morning?|Walks five kilometres|Reads the newspaper|Goes swimming|'he still walks five kilometres every morning'.
        Q|Could I change my appointment from Monday to Wednesday? — Wednesday at eleven is free. — Perfect.|When is the new appointment?|Wednesday at eleven|Monday at eleven|Wednesday at seven|'Wednesday at eleven is free. — Perfect.'
        Q|The parcel couldn't be delivered because nobody was at home. You can collect it from the post office.|Why wasn't the parcel delivered?|Nobody was at home.|The address was wrong.|It was too big.|'because nobody was at home'.
        Q|I've never been abroad, but next summer I'm going to visit my sister in Australia.|What is the speaker going to do?|Visit his sister in Australia|Move abroad|Study in Australia|'I'm going to visit my sister in Australia.'
        Q|If you buy two shirts, you get the third one free.|What is the offer?|Buy two shirts, get one free|Half price on all shirts|A free bag|'you get the third one free'.
        Q|The library is open from nine to eight on weekdays and from ten to four on Saturdays.|When does the library close on Saturdays?|At four|At eight|At ten|'from ten to four on Saturdays'.
        Q|Sorry I'm late. My car wouldn't start, so I came by auto.|How did the speaker travel?|By auto|By car|By bus|'so I came by auto'.
        Q|Before the interview, find out about the company and prepare some questions to ask.|What advice is given?|Prepare questions to ask|Arrive late|Talk about salary first|'prepare some questions to ask'.
        Q|We need to finish the report by Thursday, because the client meeting is on Friday morning.|When is the client meeting?|Friday morning|Thursday|Next week|'the client meeting is on Friday morning'.
        Q|You mustn't use your phone during the exam, but you can use a calculator.|What can students use?|A calculator|A phone|A dictionary|'you can use a calculator'.
        Q|I'm going to cook tonight. Can you buy some tomatoes and onions on your way home?|What should the person buy?|Tomatoes and onions|Rice and dal|Bread and milk|'buy some tomatoes and onions'.
        Q|The rent is twelve thousand a month, and the deposit is two months' rent.|How much is the deposit?|24,000 rupees|12,000 rupees|2,000 rupees|Two months at twelve thousand.
        Q|While I was walking home, I saw an accident. Luckily, nobody was badly hurt.|What did the speaker see?|An accident|A fire|A friend|'I saw an accident'.
        Q|The tour starts at nine. Please be at the main gate ten minutes early.|What time should people be at the gate?|8:50|9:00|9:10|Ten minutes before nine.
        Q|This laptop is lighter, but that one has a bigger screen and a longer battery life.|What is better about 'that one'?|Bigger screen and longer battery|It's lighter|It's cheaper|'a bigger screen and a longer battery life'.
        Q|We're out of sugar. — I'll get some. I'm going to the shop anyway.|What will the second speaker do?|Buy sugar|Make tea|Stay at home|'I'll get some.'
        L|The restaurant opens at half past six in the evening.|The restaurant opens at half past ___.|six;6|Listen for the time.
        L|My brother is studying engineering in Bengaluru.|My brother is studying ___ in Bengaluru.|engineering|Listen for the subject.
        Q|Could you bring the bill, please? — Of course. Cash or card? — Card, please.|How will the customer pay?|By card|In cash|By UPI|'Card, please.'
        Q|The sale ends on Sunday, so hurry! Everything is half price.|When does the sale end?|On Sunday|On Saturday|Next week|'The sale ends on Sunday'.
        D|I'm afraid the lift in our building isn't working.
        D|Have you ever been to Kerala?
        D|We've lived in this flat since last summer.
        D|Could you tell me how to get to the museum?
        D|If it rains tomorrow, we'll stay at home.
        D|She has lived in Chennai since she was a child.
        D|While I was cooking, the phone rang.
        D|The train was cancelled because of the storm.
        D|I'd like to book a table for four people.
        D|We're going to visit our grandparents next weekend.
        D|You mustn't park in front of the gate.
        D|This is the most beautiful beach I've ever seen.
        D|He was too tired to finish his homework.
        D|I usually take the metro to work.
        D|Please call me when you reach the station.
        D|The woman who lives next door is a doctor.
        D|I'm looking forward to the holidays.
        D|We left early so that we could find parking.
    """
}
