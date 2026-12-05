package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 1–10: work. */
internal object B1Situations1 {
    val all = listOf(
        A2Situation("job-interview", "A job interview", "Answer common questions with examples and ask good questions",
            listOf("I've been working in customer service for three years. | Talking about experience", "One of my strengths is that I stay calm under pressure. | Describing a strength",
                "For example, last year I… | Giving an example", "I'm looking for a role where I can take on more responsibility. | Explaining why you want the job",
                "Could you tell me more about the training you offer? | Asking a good question", "When can I expect to hear from you? | Asking about the next step"),
            """
                Interviewer: So, tell me a little about yourself.
                Neha: I've been working as a sales assistant for three years, and I've just finished a diploma in marketing.
                Interviewer: Why do you want this job?
                Neha: I'm looking for a role where I can use my marketing skills and take on more responsibility.
                Interviewer: What would you say is your biggest strength?
                Neha: I stay calm under pressure. For example, during the festival season last year, I managed the shop on my own for a week.
                Interviewer: Do you have any questions for us?
                Neha: Yes. Could you tell me more about the training you offer new staff?
            """,
            "Good interview answers follow a simple pattern: give the point, then a short real example, then the result. Avoid one-word answers and avoid talking for too long.", """
            M|The interviewer asks, 'Why do you want to leave your current job?' Which answer is best?|I've learned a lot, but I'm looking for new challenges and more responsibility.|My boss is terrible and I hate it.|I don't know, really.|Stay positive and talk about the future, not complaints.
            M|Which is the best way to answer 'What is your biggest weakness?'|I sometimes take on too much, so I'm learning to plan my time better.|I don't have any weaknesses.|I'm always late.|Mention a real weakness and what you are doing to improve it.
            M|At the end of the interview, which question shows real interest?|What opportunities are there for training and development?|How many holidays do I get?|Can I go now?|Questions about learning and the team show motivation.
            F|I've been ___ as a receptionist since 2021.|working|Present perfect continuous: I've been working.
            F|One of my strengths ___ that I'm very organised.|is|'One of my strengths is…'
            F|I'm looking for a role ___ I can use my language skills.|where;in which|'a role where…'
            X|I am working here since three years.|I have been working here for three years.|Use present perfect continuous with 'for' + a period of time.
            A|Could you tell me more about the team I would be working with?
            T|Make the answer stronger by adding an example.|I'm good at solving problems.|I'm good at solving problems. For example, I once fixed a delivery problem that saved our biggest client.;I'm good at solving problems. For example, last month I found a way to reduce customer complaints.|Give a point, then an example.
            O|Put the answer in a good order.|I'm very reliable.;For example, last year our manager was ill for a month.;I took over his daily tasks without missing any deadlines.;My manager thanked me in front of the whole team.|Point, situation, action, result.
            Q|Tell me about a time you made a mistake. — Once, I sent a client the wrong price list. As soon as I noticed, I called him, apologised and sent the correct one. Since then, I always check documents twice.|What did the candidate learn?|To check documents twice|To avoid clients|To work faster|'Since then, I always check documents twice.'
            Q|Where do you see yourself in five years? — I'd like to be leading a small team, and I'm planning to do a course in project management next year.|What is the candidate planning?|A course in project management|Moving abroad|Starting a business|'I'm planning to do a course in project management.'
            D|One of my strengths is that I stay calm under pressure.
            W|Write an answer to the interview question 'Why should we hire you?' Give two reasons and one example.|I have three years of experience in customer service, and I'm very good at solving problems. For example, last year I handled all the complaints in our shop and reduced them by half. I'm also eager to learn new skills.|30
            """),
        A2Situation("asking-raise", "Asking for a pay rise", "Explain your contribution and negotiate politely",
            listOf("I was wondering if we could talk about my salary. | Starting the conversation", "Over the past year, I've taken on a lot of new responsibilities. | Showing your value",
                "I've also trained three new members of staff. | Giving evidence", "I believe a salary of… would reflect my role. | Making a request",
                "Would it be possible to review it again in six months? | Suggesting a compromise", "I understand. Thank you for considering it. | Ending politely"),
            """
                Arjun: Thank you for meeting me. I was wondering if we could talk about my salary.
                Manager: Of course. What did you want to discuss?
                Arjun: Over the past year, I've taken on a lot of new responsibilities. I now manage the online orders, and I've trained three new staff members.
                Manager: That's true. You've done very well.
                Arjun: Thank you. I believe a ten per cent increase would reflect my new role.
                Manager: I'm afraid the budget is tight this year. I could offer five per cent now.
                Arjun: I understand. Would it be possible to review it again in six months?
                Manager: Yes, that sounds fair.
            """,
            "When you ask for more money, focus on facts: what you have done and how it helped the company. Stay calm and polite, and be ready to accept a compromise.", """
            M|Which is the best way to start the conversation?|I was wondering if we could talk about my salary.|I want more money now.|Why don't you pay me more?|'I was wondering if…' is polite and indirect.
            M|Which reason is the most convincing?|I've taken on new responsibilities and increased our online sales.|My friend earns more than me.|I need a new car.|Give work-related reasons with evidence.
            M|The manager offers less than you asked for. What is a good reply?|I understand. Could we review it again in six months?|Then I'll leave tomorrow.|That's not fair at all.|Suggest a compromise instead of refusing.
            F|Over the past year, I've ___ on a lot of new responsibilities.|taken|'take on responsibilities' = accept more work.
            F|I believe a salary increase would ___ my new role.|reflect|'reflect' = show fairly.
            F|Would it be ___ to review my salary in six months?|possible|'Would it be possible to…?' is a polite request.
            X|I am wondering if we can to talk about my salary.|I was wondering if we could talk about my salary.|Use past forms to sound polite, and no 'to' after 'could'.
            A|I believe my results this year show that I'm ready for more responsibility.
            T|Make this request more polite.|Give me a pay rise.|I was wondering if you could consider a pay rise.;Would it be possible to discuss a pay rise?|Use 'I was wondering if…' or 'Would it be possible…?'.
            O|Put the conversation in order.|I was wondering if we could talk about my salary.;Of course. What would you like to discuss?;I've taken on many new tasks this year, so I'd like to ask for a raise.;I'm afraid the budget is tight, but let me see what I can do.|Request, response, reasons, reply.
            Q|I can't give you a raise this month, but I can give you two extra days of holiday a year and pay for the training course you wanted.|What does the manager offer instead of a raise?|Extra holiday and a training course|A promotion|A company car|'two extra days of holiday a year and pay for the training course'.
            Q|Your work has been excellent. From next month, your salary will increase by eight per cent, and you'll also become the team leader for the Pune office.|What else will change for the employee?|She will become team leader for the Pune office.|She will move to Pune.|She will work fewer hours.|'you'll also become the team leader for the Pune office'.
            D|Over the past year, I've taken on several new responsibilities.
            W|Write a short email to your manager asking for a meeting to discuss your salary. Give one reason.|Dear Mr Rao, I was wondering if we could meet next week to discuss my salary. Over the past year, I've taken on the management of our online orders, and I would like to talk about how my role has changed. Best regards, Arjun|35
            """),
        A2Situation("meeting-disagree", "Disagreeing in a meeting", "Give a different opinion politely and suggest alternatives",
            listOf("I see your point, but I'm not sure it will work. | Disagreeing politely", "Can I just add something here? | Asking to speak",
                "Have we thought about the cost? | Raising a concern", "What if we tried a smaller version first? | Suggesting an alternative",
                "That's a fair point. | Accepting someone's idea", "So, can we agree on…? | Moving towards a decision"),
            """
                Ravi: I think we should launch the new app in all cities next month.
                Sara: Can I just add something here? I see your point, but I'm not sure we're ready.
                Ravi: Why not?
                Sara: Well, we've only tested it with fifty users. Have we thought about what happens if there are problems?
                Ravi: That's a fair point.
                Sara: What if we tried it in two cities first? Then we could fix any problems before the full launch.
                Ravi: OK. So, can we agree on Pune and Chennai for the first month?
                Sara: Sounds good.
            """,
            "In meetings, avoid saying 'You're wrong' or 'No'. Show that you have listened ('I see your point'), explain your concern and offer an alternative.", """
            M|Which is the most polite way to disagree?|I see your point, but I'm not sure that will work.|That's a stupid idea.|No. You're wrong.|Show you listened before disagreeing.
            M|You want to speak while someone is talking. You say:|Sorry to interrupt, but can I just add something?|Stop talking, please.|Listen to me now.|Apologise and ask to add something.
            M|Which sentence suggests an alternative?|What if we tried a smaller version first?|We can't do that.|I don't like it.|'What if we…?' introduces another idea.
            F|I see your ___, but I have some concerns.|point|'I see your point' shows you understand.
            F|Have we thought ___ the cost?|about|'think about something'.
            F|What if we ___ it in two cities first?|tried;test;tested;try|'What if we + past simple' is a common suggestion.
            X|I am not agree with this idea.|I don't agree with this idea.|'Agree' is a verb: I don't agree.
            A|That's a fair point, but have we considered the risks?
            T|Make this disagreement softer.|Your plan won't work.|I'm not sure your plan will work.;I'm afraid I don't think the plan will work.|Use 'I'm not sure…' or 'I'm afraid…'.
            O|Put the discussion in order.|I think we should open on Sundays.;I see your point, but have we thought about staff costs?;That's true. What do you suggest?;What if we opened only on the first Sunday of each month?|Proposal, concern, question, alternative.
            Q|I understand why you want to change suppliers, but our current supplier has never let us down in ten years. Before we decide, could we ask them for a better price?|What does the speaker suggest?|Asking the current supplier for a better price|Changing suppliers immediately|Stopping all orders|'could we ask them for a better price?'
            Q|I agree with most of what you've said. My only concern is the timeline. Two weeks isn't enough to train everyone.|What is the speaker's only concern?|The timeline is too short.|The cost is too high.|The plan is bad.|'My only concern is the timeline.'
            D|I see your point, but I'm not sure it will work.
            W|Write what you would say in a meeting to disagree politely with the idea 'We should stop all training to save money.' Give a reason and an alternative.|I see why we need to save money, but I'm not sure stopping all training is a good idea. New staff need training to do their jobs well. What if we used online courses instead? They're much cheaper.|30
            """),
        A2Situation("presenting-idea", "Presenting an idea to your team", "Explain a proposal clearly and answer questions",
            listOf("I'd like to share an idea with you. | Introducing your idea", "At the moment, we have a problem with… | Describing the problem",
                "My suggestion is to… | Giving your proposal", "This would help us to… | Explaining the benefit",
                "It would cost about… | Mentioning cost", "Are there any questions? | Inviting questions"),
            """
                Meena: I'd like to share an idea with you. At the moment, customers wait too long on the phone. Last month, the average wait was eight minutes.
                Meena: My suggestion is to add a live chat on our website. This would help us answer simple questions quickly, so the phone lines are free for complicated problems.
                Meena: It would cost about twenty thousand rupees to set up, and we could start in two weeks.
                Anil: Who would answer the chat?
                Meena: Two people from the phone team could share it. We wouldn't need new staff.
                Meena: Are there any other questions?
            """,
            "A clear proposal has four parts: the problem, your idea, the benefit and the cost. Use numbers when you can — they make your idea more convincing.", """
            M|Which is the best way to introduce a proposal?|I'd like to share an idea that could save us time.|Listen, I have something.|This is my idea, OK?|Introduce the idea and its benefit.
            M|Which sentence explains the benefit?|This would help us reply to customers much faster.|It costs twenty thousand rupees.|I thought of it yesterday.|'This would help us…' explains why it's useful.
            M|Someone asks a question you can't answer. You say:|That's a good question. Let me check and get back to you.|I don't know. Next question.|Why are you asking that?|Promise to find out.
            F|My suggestion ___ to add a live chat to the website.|is|'My suggestion is to…'
            F|This would help us ___ customers faster.|serve;help;answer|help + object + base verb.
            F|It would cost ___ twenty thousand rupees.|about;around|'about' = approximately.
            X|My suggestion is that we adding a chat service.|My suggestion is that we add a chat service.|After 'suggestion is that we', use the base verb.
            A|At the moment, customers wait an average of eight minutes on the phone.
            T|Rewrite as a proposal using 'My suggestion is to…'.|We should start a newsletter.|My suggestion is to start a newsletter.|'My suggestion is to + base verb.'
            O|Put the proposal in a logical order.|At the moment, our office uses a lot of paper.;My suggestion is to send all reports by email.;This would save money and help the environment.;Are there any questions?|Problem, suggestion, benefit, questions.
            Q|At the moment, our delivery vans often return half empty. I suggest we plan routes with a free mapping tool. This would save about fifteen per cent on fuel.|What benefit does the speaker mention?|Saving about fifteen per cent on fuel|Hiring more drivers|Faster vans|'This would save about fifteen per cent on fuel.'
            Q|What if the new system doesn't work? — That's a fair question. We'll test it for one month with one team before we use it everywhere.|How will they reduce the risk?|By testing it with one team for a month|By hiring experts|By not using it|'We'll test it for one month with one team'.
            D|My suggestion is to add a live chat to our website.
            W|Write a short proposal (3–4 sentences) to your manager: problem, idea, benefit.|At the moment, many staff arrive late because of traffic. My suggestion is to let people start work between eight and ten. This would reduce stress and help everyone work better. We could try it for one month.|30
            """),
        A2Situation("giving-feedback", "Giving feedback to a colleague", "Praise good work and suggest improvements kindly",
            listOf("You've done a great job on… | Starting with something positive", "One thing you could improve is… | Suggesting an improvement",
                "Have you thought about…? | Making a gentle suggestion", "It might be clearer if… | Giving specific advice",
                "Overall, it's really good work. | Ending positively", "Let me know if you'd like any help. | Offering support"),
            """
                Priya: Have you got a minute? I've read your report.
                Kiran: Sure. What did you think?
                Priya: You've done a great job on the research. The data is really useful.
                Priya: One thing you could improve is the summary. It's quite long. It might be clearer if you used bullet points.
                Kiran: That's a good idea. Anything else?
                Priya: Have you thought about adding a chart for the sales figures? Overall, it's really good work.
                Kiran: Thanks, that's helpful.
            """,
            "Good feedback is specific and balanced. Start with something positive, give one or two clear suggestions and end in an encouraging way.", """
            M|Which is the best way to start giving feedback?|You've done a great job on the research.|Your report has many problems.|I didn't like it.|Start with something positive and specific.
            M|Which suggestion is the most helpful?|It might be clearer if you added a chart for the numbers.|It's not very good.|Make it better.|Specific suggestions are more useful.
            M|Your colleague looks upset after your feedback. You say:|Overall it's really good work. Let me know if you'd like help.|Well, you asked for my opinion.|Don't be so sensitive.|Be supportive and encouraging.
            F|One thing you ___ improve is the introduction.|could;might|'could improve' is a soft suggestion.
            F|It might be clearer ___ you used shorter sentences.|if|'It might be clearer if…'
            F|Have you thought about ___ some examples?|adding;including|'think about + -ing'.
            X|You should to make the summary shorter.|You should make the summary shorter.|No 'to' after 'should'.
            A|Overall, it's really good work, and I'm sure the client will like it.
            T|Make this feedback softer and more helpful.|Your slides are boring.|Your slides might be more interesting with some pictures.;It might help to add some pictures to your slides.|Use 'might' and give a specific idea.
            O|Put the feedback in a good order.|You've done a great job on the design.;One thing you could improve is the font size.;It might be easier to read if it was bigger.;Overall, it's really impressive work.|Positive, area to improve, suggestion, positive ending.
            Q|Your presentation was clear and well organised. My only suggestion is to look at the audience more and at your notes less.|What does the speaker suggest?|Looking at the audience more|Making more slides|Speaking more quickly|'look at the audience more and at your notes less'.
            Q|The design is lovely, but the website is slow on phones. Have you thought about using smaller images?|What problem does the speaker mention?|The website is slow on phones.|The design is ugly.|The images are too small.|'the website is slow on phones'.
            D|One thing you could improve is the summary at the start.
            W|Write two or three sentences of feedback for a classmate's presentation: one positive point and one suggestion.|You explained the topic very clearly, and your examples were interesting. One thing you could improve is your speed. It might be easier to follow if you spoke a little more slowly.|25
            """),
        A2Situation("receiving-criticism", "Responding to criticism", "Listen, accept fair points and explain calmly",
            listOf("Thank you for telling me. | Showing you are listening", "You're right, I should have checked it. | Accepting a mistake",
                "Could you give me an example? | Asking for details", "I can see why it looked that way, but… | Explaining calmly",
                "Next time, I'll make sure that… | Promising improvement", "Is there anything else I should work on? | Asking for more feedback"),
            """
                Manager: Rohan, I need to talk to you about the client report. It had several mistakes in the numbers.
                Rohan: Thank you for telling me. Could you show me which numbers were wrong?
                Manager: Here, and here. The client noticed them.
                Rohan: You're right, I should have checked them more carefully. I was rushing to meet the deadline.
                Manager: I understand, but accuracy is very important.
                Rohan: Of course. Next time, I'll ask a colleague to check the figures before I send anything.
                Manager: Good. Thanks for taking it seriously.
            """,
            "When someone criticises your work, don't argue immediately. Listen, ask for details, accept what is fair and say what you will do differently.", """
            M|Your manager criticises your work. What is the best first response?|Thank you for telling me. Could you give me an example?|That's not my fault.|Everyone makes mistakes.|Listen and ask for details.
            M|You made a mistake. Which response is best?|You're right. I should have checked it. I'll be more careful.|It doesn't matter.|The system is bad.|Accept the mistake and promise to improve.
            M|The criticism is not completely fair. What can you say?|I can see why it looked that way, but the delay was caused by the supplier.|You don't understand anything.|Whatever you say.|Explain calmly with facts.
            F|You're right. I should ___ checked it again.|have|should have + past participle.
            F|Next time, I'll make ___ that the numbers are correct.|sure|'make sure that…'
            F|Could you give me an ___?|example|Asking for a specific example.
            X|I should checked the report.|I should have checked the report.|should have + past participle for past mistakes.
            A|Thank you for the feedback. I'll make sure it doesn't happen again.
            T|Make this response calmer and more professional.|That's not true! I always work hard.|I understand your concern, but I do try to work hard. Could you give me an example?;I can see why you think that, but could you give me an example?|Stay calm and ask for details.
            O|Put the response in a good order.|Thank you for telling me.;You're right, I forgot to send the email.;I'm sorry about that.;From now on, I'll set a reminder on my phone.|Thank, accept, apologise, improve.
            Q|Your presentation was too long, and some slides had too much text. — Thank you. I agree the slides were busy. Would you mind looking at my next presentation before the meeting?|What does the speaker ask?|For the manager to check the next presentation|For more time|For a different topic|'Would you mind looking at my next presentation'.
            Q|Customers say you're sometimes impatient on the phone. — I'm sorry to hear that. I didn't realise. I'll try to slow down and listen more, even when we're busy.|How does the speaker respond?|He accepts it and promises to listen more.|He says the customers are wrong.|He wants a new job.|'I'll try to slow down and listen more'.
            D|You're right, I should have checked the figures more carefully.
            W|Your teacher says your essay was not well organised. Write a calm reply: thank her, accept the point and say what you will do next time.|Thank you for the feedback. I agree that my ideas were not in a clear order. Next time, I'll make a plan before I start writing, and I'll use one paragraph for each main idea.|30
            """),
        A2Situation("angry-customer", "Dealing with an angry customer", "Stay calm, apologise and solve the problem",
            listOf("I'm very sorry to hear that. | Showing sympathy", "I completely understand why you're upset. | Accepting their feelings",
                "Let me see what I can do. | Taking action", "What I can do is… | Offering a solution",
                "Would that be acceptable? | Checking they agree", "Thank you for your patience. | Ending politely"),
            """
                Customer: This is the third time I've called! My internet still isn't working!
                Agent: I'm very sorry to hear that. I completely understand why you're upset.
                Customer: I work from home. I've lost two days of work!
                Agent: Let me look at your account… I can see the technician didn't visit as promised. I apologise for that.
                Agent: What I can do is send a senior technician tomorrow morning, and I'll give you one month free.
                Customer: Tomorrow morning? Are you sure?
                Agent: Yes, I've booked it for nine o'clock. Would that be acceptable?
                Customer: OK. Thank you.
            """,
            "Angry customers want to be heard first. Don't interrupt or argue. Show sympathy, explain what you will do and give a clear time.", """
            M|A customer shouts about a late delivery. What should you say first?|I'm very sorry. I understand why you're upset.|Please calm down.|It's not my fault.|Show sympathy first.
            M|Which response offers a solution?|What I can do is send a replacement today with free delivery.|There's nothing I can do.|Call another department.|Offer a specific action.
            M|What is the best way to end the call?|Thank you for your patience. Is there anything else I can help with?|Bye.|Don't call again.|End politely and check if they need more help.
            F|I completely understand ___ you're upset.|why|'understand why + clause'.
            F|Let me see ___ I can do.|what|'what I can do'.
            F|Would that be ___?|acceptable;OK;okay|Check that the solution is acceptable.
            X|I am understand your problem.|I understand your problem.|'Understand' is not used with 'am' here.
            A|I apologise for the inconvenience, and I'll make sure this is fixed today.
            T|Make this reply more professional.|That's not our problem.|I'm sorry, but this is handled by another company. Let me give you their number.;I'm afraid we can't fix that here, but I can tell you who can help.|Be polite and helpful, even when you can't solve it.
            O|Put the conversation in order.|My order arrived broken!;I'm so sorry to hear that.;Could you send me a photo of the damage?;Thank you. I'll send a replacement today.|Complaint, sympathy, request, solution.
            Q|I'm sorry the food was cold. I'll ask the chef to prepare a fresh dish for you right away, and of course there will be no charge for it.|What will the customer pay for the new dish?|Nothing|Half price|Full price|'there will be no charge for it'.
            Q|I understand you've waited a long time. Unfortunately, the manager isn't here today, but I can take your details and ask her to call you before twelve tomorrow.|When will the manager call?|Before twelve tomorrow|Today|Next week|'ask her to call you before twelve tomorrow'.
            D|I completely understand why you're upset.
            W|A customer writes: 'My parcel is two weeks late!' Write a short, polite reply with an apology and a solution.|Dear Mr Khan, I'm very sorry that your parcel is late. I've checked, and it was sent to the wrong address. I've sent a new one today by express delivery, and you will receive it tomorrow. Thank you for your patience.|35
            """),
        A2Situation("resigning", "Telling your manager you're leaving", "Resign politely and plan the handover",
            listOf("I'd like to let you know that I've decided to leave. | Starting the conversation", "I've been offered a position at another company. | Giving the reason",
                "I've really enjoyed working here. | Being positive", "My last day will be… | Giving the date",
                "I'm happy to help train my replacement. | Offering help", "I'll make sure everything is ready before I go. | Planning the handover"),
            """
                Sana: Do you have a few minutes? I'd like to let you know that I've decided to leave the company.
                Manager: Oh, I'm sorry to hear that. Can I ask why?
                Sana: I've been offered a position in Bengaluru, closer to my family. It wasn't an easy decision. I've really enjoyed working here.
                Manager: We'll miss you. When would your last day be?
                Sana: According to my contract, I need to give one month's notice, so my last day will be the thirtieth of June.
                Sana: I'm happy to help train my replacement and make sure everything is ready before I go.
                Manager: Thank you, that's very helpful.
            """,
            "When you resign, tell your manager in person before telling colleagues. Be positive, give a clear date and offer to help with the handover.", """
            M|How should you start the conversation?|I'd like to let you know that I've decided to leave the company.|I quit.|I don't want to work here any more.|Be clear but polite.
            M|Your manager asks why you're leaving. What is a good answer?|I've been offered a role that's closer to my family.|Because this job is boring.|I don't want to say.|Give a positive or neutral reason.
            M|Which sentence offers help with the handover?|I'm happy to train my replacement before I go.|That's not my problem.|Good luck finding someone.|Offer to help the team.
            F|I've ___ offered a position at another company.|been|Passive present perfect: I've been offered.
            F|I need to give one month's ___.|notice|'give notice' = tell your employer you're leaving.
            F|I'll make ___ everything is ready before I leave.|sure|'make sure (that)…'
            X|I have decided leaving the company.|I have decided to leave the company.|decide + to + base verb.
            A|I've really enjoyed working here, and I've learned a lot from the team.
            T|Make this more polite and professional.|I'm leaving next week.|I'd like to let you know that I'm leaving. My last day will be next Friday.;I'm afraid I've decided to leave. My last day will be next Friday.|Give the news politely and a clear date.
            O|Put the resignation conversation in order.|I'd like to let you know that I'm leaving.;I'm sorry to hear that. Can I ask why?;I've been offered a job closer to home.;I'll help train my replacement before I go.|News, reaction, reason, offer.
            Q|We'd really like you to stay. If we offered you a higher salary, would you change your mind? — Thank you, that's kind, but it's not about money. I want to live closer to my parents.|Why won't the employee stay?|She wants to live closer to her parents.|The salary is too low.|She doesn't like her manager.|'it's not about money. I want to live closer to my parents.'
            Q|Before you leave, could you write a list of your daily tasks and the contacts you use? That will help the new person a lot.|What does the manager ask for?|A list of tasks and contacts|A goodbye party|A reference letter|'could you write a list of your daily tasks and the contacts you use?'
            D|I've decided to leave, and my last day will be the end of June.
            W|Write a short resignation email to your manager. Include the reason, your last day and an offer to help.|Dear Ms Sharma, I'd like to let you know that I've decided to leave the company, as I've been offered a position closer to my family. My last day will be 30 June. I'm happy to help train my replacement. Thank you for everything. Best regards, Sana|40
            """),
        A2Situation("networking", "Networking at an event", "Start conversations, talk about work and exchange contacts",
            listOf("Hi, I don't think we've met. I'm… | Introducing yourself", "What brings you to the conference? | Starting a conversation",
                "That sounds really interesting. How did you get into that? | Showing interest", "I work in… We specialise in… | Describing your work",
                "Would you mind if I connected with you online? | Asking to stay in touch", "It was great talking to you. | Ending the conversation"),
            """
                Asha: Hi, I don't think we've met. I'm Asha, from GreenTech.
                Vikram: Nice to meet you, Asha. I'm Vikram. I work for a solar energy start-up.
                Asha: That sounds really interesting. How did you get into that?
                Vikram: I studied engineering and wanted to do something for the environment. What about you?
                Asha: We specialise in water-saving systems for farms. What brings you to the conference?
                Vikram: I'm looking for partners in rural areas. Maybe we could work together.
                Asha: I'd like that. Would you mind if I connected with you online?
                Vikram: Not at all. Here's my card. It was great talking to you.
            """,
            "Networking is about curiosity. Ask open questions ('How did you get into…?', 'What brings you here?') and listen. Before you leave, agree on a way to stay in touch.", """
            M|Which is a good way to start a conversation with a stranger at a conference?|Hi, I don't think we've met. I'm Asha.|Who are you?|What's your salary?|Introduce yourself in a friendly way.
            M|Which question keeps the conversation going?|How did you get into that kind of work?|Do you like your job? Yes or no?|Is that all?|Open questions get longer answers.
            M|You want to leave the conversation politely. You say:|It was great talking to you. Let's stay in touch.|I'm bored now.|Bye.|End warmly and suggest staying in touch.
            F|What ___ you to the conference?|brings;brought|'What brings you here?' = Why are you here?
            F|We ___ in water-saving systems.|specialise;specialize|'specialise in' = focus on.
            F|Would you mind ___ I connected with you online?|if|'Would you mind if I + past'.
            X|Nice to meet you. What do you do your job?|Nice to meet you. What do you do?|'What do you do?' asks about someone's job.
            A|That sounds fascinating. How long have you been working in that field?
            T|Turn this into an open question.|Do you like your job?|What do you enjoy most about your job?;What's the best part of your job?|Open questions start with what, how or why.
            O|Put the conversation in order.|Hi, I don't think we've met. I'm Ravi.;Nice to meet you. I'm Sara.;What brings you to the event?;I'm looking for new clients in the south.|Introduction, reply, question, answer.
            Q|I've just started my own design studio. We help small businesses with logos and websites. — Oh, my cousin runs a bakery and needs a new website. Could I give her your card?|What does the second speaker offer?|To give the card to her cousin|To buy a logo|To work for the studio|'Could I give her your card?'
            Q|It was lovely meeting you. I'll send you an email next week about the project. — Great, I look forward to it.|What will happen next week?|One will email the other about a project.|They'll meet for lunch.|They'll attend another conference.|'I'll send you an email next week about the project.'
            D|What brings you to the conference this year?
            W|Write a short follow-up message to someone you met at an event. Remind them who you are and suggest a next step.|Hi Vikram, it was great to meet you at the energy conference on Friday. I really enjoyed our conversation about solar power for farms. Would you be free for a call next week to talk about working together? Best wishes, Asha|35
            """),
        A2Situation("client-call", "A call with a client", "Confirm details, deal with changes and summarise",
            listOf("I'm calling to confirm the details of… | Starting the call", "Just to make sure I understand, you'd like… | Checking understanding",
                "I'm afraid that won't be possible, but we could… | Refusing and offering an option", "Let me check with my team and get back to you. | Not deciding immediately",
                "So, to sum up… | Summarising", "I'll send you an email with everything we've agreed. | Confirming in writing"),
            """
                Rahul: Good morning, Ms Das. I'm calling to confirm the details of your order.
                Client: Good morning. Actually, we'd like to change it. We need five hundred units instead of three hundred.
                Rahul: Just to make sure I understand, you'd like five hundred units by the same date?
                Client: Yes, by the fifteenth.
                Rahul: I'm afraid that won't be possible for all of them, but we could deliver three hundred on the fifteenth and the rest a week later.
                Client: That should be fine.
                Rahul: So, to sum up: three hundred units on the fifteenth and two hundred on the twenty-second. I'll send you an email with everything we've agreed.
            """,
            "In client calls, check your understanding by repeating the key details. At the end, summarise and confirm in writing to avoid misunderstandings.", """
            M|Which sentence checks your understanding?|Just to make sure I understand, you need it by Friday?|OK, whatever.|Repeat everything, please.|Repeat the key details as a question.
            M|The client asks for something you can't do. You say:|I'm afraid that won't be possible, but we could offer…|No, impossible.|That's your problem.|Refuse politely and offer an alternative.
            M|You're not sure if you can agree. You say:|Let me check with my team and get back to you this afternoon.|Yes, sure, no problem.|I don't know.|Don't promise what you can't do; say when you'll reply.
            F|I'm calling to ___ the details of your order.|confirm;check|'confirm' = make sure something is correct.
            F|Let me check with my team and get ___ to you.|back|'get back to someone' = reply later.
            F|So, to ___ up, we'll deliver on Monday.|sum|'to sum up' = to summarise.
            X|I will send you an email with everything we agreed it.|I will send you an email with everything we agreed.|Don't repeat the object with 'it' in a relative clause.
            A|I'll send you an email this afternoon to confirm everything we've agreed.
            T|Make this refusal more polite and helpful.|We can't deliver on Saturday.|I'm afraid we can't deliver on Saturday, but we could deliver on Monday morning.;Unfortunately, Saturday won't be possible, but Monday would be fine.|Use 'I'm afraid' and offer an alternative.
            O|Put the call in a logical order.|I'm calling to confirm your order for Friday.;Actually, could we change it to Thursday?;Let me check… Yes, Thursday is possible.;Great. I'll send you an email to confirm.|Purpose, change, check, confirmation.
            Q|We'd like the brochures in blue instead of green. Is it too late? — No, we haven't started printing yet. I'll change it today, but the delivery will be one day later.|What will happen because of the change?|Delivery will be one day later.|The price will double.|The order will be cancelled.|'the delivery will be one day later'.
            Q|So, to sum up: you'll send us the logo by Wednesday, and we'll send the first designs by Friday.|When will the designs be sent?|By Friday|By Wednesday|Today|'we'll send the first designs by Friday'.
            D|Just to make sure I understand, you need it by the fifteenth.
            W|Write a short email to a client confirming what you agreed on the phone: the change, the new date and the price.|Dear Ms Das, thank you for your call this morning. As agreed, we will deliver 300 units on 15 March and the remaining 200 on 22 March. The total price stays the same. Please let me know if anything is incorrect. Best regards, Rahul|35
            """),
    )
}
