package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening lessons 1–10: work. */
internal object B1Listening1 {
    val all = listOf(
        A2Listen("team-meeting", "A team meeting", "Updates, problems and decisions in a short meeting",
            "In meetings, listen for who is speaking, what has already happened (present perfect), what the problem is and what the team decides to do next.",
            listOf("We've finished the first part of the project.", "Let's move the deadline to Friday."), """
            D|We've already finished the first stage of the project.
            D|The client has asked for a few more changes.
            D|Let's move the deadline to the end of next week.
            D|Could you send everyone a summary after the meeting?
            D|I'm afraid we're a little behind schedule.
            L|The new website will go live on the fifteenth of March.|The new website will go live on the ___ of March.|fifteenth;15th|Listen for the date.
            L|We've spent about seventy per cent of the budget so far.|We've spent about ___ per cent of the budget.|seventy;70|Listen for the number.
            L|Priya is going to contact the designers this afternoon.|Priya is going to contact the ___ this afternoon.|designers|Listen for who she will contact.
            L|The main problem is that the testing is taking longer than expected.|The testing is taking ___ than expected.|longer|Listen for the comparison.
            Q|Right, let's start. The good news is that the app is almost finished. The bad news is that we've found some problems with payments, so we can't launch it next Monday as planned. I suggest we delay it by two weeks.|Why can't the app launch next Monday?|There are problems with payments.|The designers are on holiday.|The client cancelled the project.|'we've found some problems with payments'.
            Q|I've looked at the numbers, and we're spending too much on printing. Most of our customers read our reports online anyway, so I think we should stop printing them and send PDFs instead.|What does the speaker suggest?|Sending reports as PDFs instead of printing them|Printing more reports|Hiring a new printer company|'we should stop printing them and send PDFs instead'.
            Q|Before we finish, does anyone have anything else? — Yes, just one thing. The office will be closed on Friday because of the electricity repairs, so please work from home that day.|Why will the office be closed on Friday?|Because of electricity repairs|Because of a holiday|Because of a team trip|'because of the electricity repairs'.
            Q|I spoke to the client yesterday. She's happy with the designs, but she wants the logo to be bigger and the colours to be brighter. She'd like to see the new version by Thursday.|What does the client want?|A bigger logo and brighter colours|A completely new design|A lower price|'she wants the logo to be bigger and the colours to be brighter'.
            Q|So, to sum up: Ravi will update the budget, Meena will call the suppliers, and I'll prepare the presentation for the directors. We'll meet again on Monday at ten to check our progress.|Who will call the suppliers?|Meena|Ravi|The speaker|'Meena will call the suppliers'.
            Q|I'm a bit worried about the timeline. We've lost two people from the team this month, and the new staff won't start until April. I don't think we can finish everything by March without extra help.|Why is the speaker worried?|The team is smaller and may not finish on time.|The client is unhappy.|The budget has been cut.|'We've lost two people… I don't think we can finish everything by March.'
            """),
        A2Listen("phone-message", "Leaving a phone message", "Voicemail messages with names, numbers and requests",
            "Voicemail messages usually include: who is calling, why, what they want you to do and how to contact them. Write down numbers and names while you listen.",
            listOf("This is Anil from Sharma Electronics.", "Could you call me back on 98450 22781?"), """
            D|Hello, this is a message for Mrs Kapoor.
            D|I'm calling about the invoice you sent last week.
            D|Could you call me back as soon as possible?
            D|You can reach me on my mobile until six o'clock.
            D|Sorry to leave such a long message.
            L|Hi, it's Deepak from the travel agency. Your tickets are ready.|Your ___ are ready.|tickets|Listen for what is ready.
            L|Please call me back on nine eight four five zero, two two seven eight one.|Call back on 98450 2278___.|1;one|Listen for the last number.
            L|The meeting has been moved from Tuesday to Wednesday.|The meeting has been moved to ___.|Wednesday|Listen for the new day.
            L|I'll be in the office until half past five.|I'll be in the office until half past ___.|five;5|Listen for the time.
            Q|Hello, this is Dr Mehta's clinic calling for Mr Joseph. Your blood test results are ready. There's nothing to worry about, but the doctor would like to see you next week to discuss them. Please call us to book an appointment.|Why is the clinic calling?|The test results are ready and the doctor wants to see him.|His appointment is cancelled.|He needs another blood test today.|'Your blood test results are ready… the doctor would like to see you next week'.
            Q|Hi Sara, it's Kiran. I'm really sorry, but I can't make it to dinner tonight. My manager has asked me to finish a report by tomorrow morning. Can we meet on Saturday instead? Let me know.|Why can't Kiran come to dinner?|She has to finish a report.|She is ill.|She is travelling.|'My manager has asked me to finish a report'.
            Q|Good morning, this is Raj from Speedy Couriers. We tried to deliver a parcel to your home today, but nobody was there. We'll try again tomorrow between ten and two. If that's not convenient, please call us to choose another time.|When will they try to deliver again?|Tomorrow between ten and two|Today at two|Next week|'We'll try again tomorrow between ten and two.'
            Q|Hello, Mr Das. This is Anita from the bank. We've noticed some unusual activity on your credit card. For your safety, we've blocked the card. Please call us on the number on the back of your card. Don't share your PIN with anyone.|What has the bank done?|Blocked his card|Sent him a new PIN|Increased his credit limit|'we've blocked the card'.
            Q|Hi, it's Mum. Just to remind you that Grandma's birthday is on Sunday. We're having lunch at our house at one. Could you bring the cake from the bakery near your office? I've already ordered and paid for it.|What does Mum want the listener to do?|Collect the cake from the bakery|Pay for the cake|Cook lunch|'Could you bring the cake from the bakery near your office?'
            Q|This is a message for Priya Nair. It's Mr Kumar from Green Homes. The flat you looked at is still available, but another family is also interested. If you'd like to rent it, please let me know by Friday, and bring a deposit of two months' rent.|Why should Priya decide by Friday?|Another family is interested in the flat.|The price will go up.|The flat will be repainted.|'another family is also interested… let me know by Friday'.
            """),
        A2Listen("job-interview", "A job interview", "Questions and answers about experience and skills",
            "In interviews, listen for the question type: experience (Have you ever…?), skills, strengths and weaknesses, and future plans. Notice how candidates give examples.",
            listOf("I've worked in customer service for three years.", "One of my strengths is that I stay calm under pressure."), """
            D|Could you tell us a little about yourself?
            D|What attracted you to this position in particular?
            D|I've been working as a sales assistant for two years.
            D|I enjoy solving problems together with other people.
            D|Do you have any questions for us?
            L|I graduated in computer science in twenty twenty-one.|I graduated in computer science in ___.|2021;twenty twenty-one|Listen for the year.
            L|In my last job, I was responsible for training new staff.|I was responsible for training new ___.|staff|Listen for the responsibility.
            L|My biggest weakness is that I sometimes take on too much work.|I sometimes take on too much ___.|work|Listen for the weakness.
            L|I'm available to start at the beginning of next month.|I'm available to start at the beginning of next ___.|month|Listen for when.
            Q|Can you tell me about a difficult situation at work? — Yes. Once, a customer was very angry because his order was late. I listened carefully, apologised and offered him free delivery on his next order. In the end, he thanked me and became a regular customer.|How did the candidate solve the problem?|She listened, apologised and offered free delivery.|She asked her manager to help.|She gave the customer a full refund.|'I listened carefully, apologised and offered him free delivery'.
            Q|Why are you leaving your current job? — I've learned a lot there, but the company is quite small, and there aren't many chances for promotion. I'm looking for a role where I can take on more responsibility.|Why does the candidate want to leave?|There are few chances for promotion.|She doesn't like her manager.|The salary is too low.|'there aren't many chances for promotion'.
            Q|Where do you see yourself in five years? — I'd like to be leading a small team. I'm also planning to do a part-time course in project management, so I hope I'll have that qualification by then.|What is the candidate planning to study?|Project management|Marketing|Computer science|'a part-time course in project management'.
            Q|What would your colleagues say about you? — I think they'd say I'm reliable. If I promise to do something, I do it. They'd probably also say that I talk too much at lunch!|What would colleagues say is a good quality of the candidate?|He is reliable.|He is very quiet.|He is the fastest worker.|'they'd say I'm reliable'.
            Q|Do you have any questions for us? — Yes. Could you tell me what training you offer new employees? And how soon will I hear about your decision? — We offer a two-week training programme, and we'll contact all candidates by Friday.|When will the company contact candidates?|By Friday|In two weeks|Tomorrow|'we'll contact all candidates by Friday'.
            Q|I see from your CV that you haven't worked for the past year. Can you explain why? — Of course. My father was ill, so I stayed at home to look after him. He's much better now, and I'm ready to return to work.|Why didn't the candidate work last year?|She was looking after her ill father.|She was travelling.|She was studying abroad.|'My father was ill, so I stayed at home to look after him.'
            """),
        A2Listen("presentation", "Listening to a short presentation", "How speakers organise information",
            "Presenters use signposts to organise their talk: 'First of all…', 'Moving on to…', 'The main reason is…', 'To sum up…'. They tell you what is coming next.",
            listOf("Today I'm going to talk about our sales results.", "Moving on to my second point…"), """
            D|Today I'm going to talk about our results for this year.
            D|First of all, let's look at the sales figures.
            D|Moving on to my second point, our costs have increased.
            D|As you can see from this chart, online sales have doubled.
            D|To sum up, it has been a challenging but successful year.
            L|Our sales increased by twelve per cent this year.|Our sales increased by ___ per cent.|twelve;12|Listen for the percentage.
            L|We opened three new shops in the south of the country.|We opened ___ new shops.|three;3|Listen for the number.
            L|The biggest challenge was the rising cost of transport.|The biggest challenge was the rising cost of ___.|transport|Listen for the challenge.
            L|Next year, we plan to focus on customers under thirty.|We plan to focus on customers under ___.|thirty;30|Listen for the age.
            Q|Good morning, everyone. My presentation is divided into three parts. First, I'll talk about the results of our customer survey. Then I'll look at the main complaints. Finally, I'll suggest some solutions.|What will the speaker talk about first?|The results of a customer survey|The main complaints|Some solutions|'First, I'll talk about the results of our customer survey.'
            Q|The survey showed that most customers are happy with our products. However, almost forty per cent said that our delivery is too slow. That's our biggest problem.|What is the company's biggest problem?|Slow delivery|Poor products|High prices|'almost forty per cent said that our delivery is too slow'.
            Q|So what can we do? My first suggestion is to open a second warehouse in the north. This would reduce delivery times there from five days to two.|What is the first suggestion?|Opening a second warehouse|Hiring more drivers|Raising prices|'My first suggestion is to open a second warehouse in the north.'
            Q|Some of you may be worried about the cost. A new warehouse is expensive, of course. But we're losing customers every month because of slow delivery, and that is costing us even more.|What is the speaker's argument about cost?|Losing customers costs more than the warehouse.|The warehouse is cheap.|Customers will pay for it.|'we're losing customers… and that is costing us even more'.
            Q|To sum up, our products are popular, but our delivery isn't good enough. If we invest in a new warehouse now, I'm confident we'll see more loyal customers next year. Thank you. I'm happy to answer any questions.|How does the speaker feel about the future?|Confident|Worried|Uncertain|'I'm confident we'll see more loyal customers next year.'
            Q|That's a good question. The new warehouse would take about eight months to build, so we couldn't use it before next autumn. Until then, we could work with a local delivery company.|What could they do until the warehouse is ready?|Work with a local delivery company|Close some shops|Stop selling online|'Until then, we could work with a local delivery company.'
            """),
        A2Listen("workplace-problem", "Solving a problem at work", "Colleagues discussing a problem and possible solutions",
            "When people solve problems, listen for: what went wrong, suggestions ('What if we…?', 'Why don't we…?'), reactions ('That's a good idea', 'I'm not sure') and the final decision.",
            listOf("The printer has broken down again.", "Why don't we ask IT to look at it?"), """
            D|The system has been down since nine o'clock this morning.
            D|Why don't we call the IT department?
            D|That might work, but it will take too long.
            D|What if we ask the customers to call back later?
            D|OK, let's try that and see what happens.
            L|The delivery hasn't arrived, and we need the materials by Thursday.|We need the materials by ___.|Thursday|Listen for the day.
            L|We could borrow some chairs from the training room.|We could borrow some chairs from the ___ room.|training|Listen for the room.
            L|Sanjay has called in sick, so we're one person short today.|Sanjay has called in ___.|sick|Listen for why he is absent.
            L|Let's ask the manager if we can work late on Friday.|Let's ask if we can work late on ___.|Friday|Listen for the day.
            Q|We have a problem. The hotel for the conference has double-booked our room. They only have a smaller room available for fifty people, but we've invited eighty. — Could we split the group into two sessions?|What is the problem?|The hotel room is too small for the group.|The hotel has closed.|The conference is cancelled.|'They only have a smaller room… but we've invited eighty.'
            Q|Our website crashed again last night, and we lost about three hours of orders. — This is the third time this month. I think we need to move to a better hosting company, even if it costs more.|What does the second speaker suggest?|Moving to a better hosting company|Closing the website|Taking orders by phone|'we need to move to a better hosting company'.
            Q|Two people in the team aren't speaking to each other after an argument, and it's affecting everyone's work. — Maybe you should talk to them separately first, and then bring them together for a meeting.|What advice does the second speaker give?|Talk to them separately, then together|Move one of them to another team|Ignore the problem|'talk to them separately first, and then bring them together'.
            Q|The printer has run out of ink, and we need to print the contracts for the meeting at two. — There's a print shop across the road. I'll take the files there now on a USB stick.|How will they solve the problem?|Use the print shop across the road|Buy a new printer|Send the contracts by email|'There's a print shop across the road.'
            Q|Customers are complaining that they wait too long on the phone. — What if we add a call-back service? Customers could leave their number, and we'd call them when someone is free. — That's a great idea. Let's try it for a month.|What do they decide to do?|Try a call-back service for a month|Hire more staff|Close the phone line|'Let's try it for a month.'
            Q|The new software is too complicated, and most staff don't know how to use it. — I agree. I think we should organise a training session. Half a day would probably be enough. — Good idea, but let's do it on Saturday so that we don't stop work.|Why do they want to hold the training on Saturday?|So that work doesn't stop|Because it is cheaper|Because the trainer is free then|'so that we don't stop work'.
            """),
        A2Listen("customer-service", "Customer service calls", "Complaints, requests and polite replies",
            "Customer service staff use polite phrases: 'I'm sorry to hear that', 'Let me check', 'I'll look into it'. Listen for the customer's problem and the solution offered.",
            listOf("I'm sorry to hear that. Let me check your order.", "We'll send a replacement today."), """
            D|Thank you for calling. How can I help you today?
            D|I'm sorry to hear that. Can I have your order number?
            D|Let me check that for you. Please hold for a moment.
            D|We'll send you a replacement free of charge.
            D|Is there anything else I can help you with?
            L|My order number is seven four three nine two.|My order number is 7439___.|2;two|Listen for the last number.
            L|The washing machine stopped working after only two weeks.|It stopped working after only two ___.|weeks|Listen for how long.
            L|A technician will visit you on Thursday morning.|A technician will visit on ___ morning.|Thursday|Listen for the day.
            L|You'll receive a refund within five to seven working days.|You'll receive a refund within five to ___ working days.|seven;7|Listen for the number of days.
            Q|Hello, I bought a phone from your website last week, but the screen is cracked. — I'm very sorry. Did it arrive like that? — Yes, I noticed it when I opened the box. — Don't worry. We'll collect it and send you a new one.|What will the company do?|Collect the phone and send a new one|Repair the screen|Give a discount|'We'll collect it and send you a new one.'
            Q|I was charged twice for the same order. — Let me check… Yes, you're right, there's a double payment. I'm sorry about that. I've cancelled the second payment, and the money will be back in your account in three days.|What was the customer's problem?|She was charged twice.|Her order didn't arrive.|She ordered the wrong size.|'I was charged twice for the same order.'
            Q|My internet has been very slow for three days. — I'm sorry about that. There's some work happening on the cables in your area. It should be finished by tomorrow evening. If it isn't, please call us again.|Why is the internet slow?|There is work on the cables in the area.|The customer hasn't paid.|The router is broken.|'There's some work happening on the cables in your area.'
            Q|I'd like to change my flight from the tenth to the twelfth. — Certainly. There's a seat available on the twelfth, but there's a change fee of two thousand rupees. Would you like to go ahead?|What does the customer have to pay?|A change fee|A cancellation fee|Nothing|'there's a change fee of two thousand rupees'.
            Q|I ordered a blue shirt, but you sent a green one. — I apologise. Please send the green shirt back using the free return label in the parcel, and we'll send the blue one as soon as we receive it.|What should the customer do?|Send the green shirt back with the free label|Keep the green shirt|Order again|'send the green shirt back using the free return label'.
            Q|I've been waiting for forty minutes to speak to someone! — I'm really sorry for the wait. We're extremely busy today because of the storm. How can I help? — My electricity has been off since this morning.|Why was the wait so long?|They are very busy because of the storm.|The staff are on strike.|The phone system was broken.|'We're extremely busy today because of the storm.'
            """),
        A2Listen("training-instructions", "Instructions at work", "Step-by-step instructions and safety rules",
            "Instructions often use the imperative (Press…, Check…, Don't…) and sequence words (first, after that, once, finally). Listen for warnings: 'Make sure…', 'Never…'.",
            listOf("First, switch on the machine and wait for the green light.", "Never open the cover while it's running."), """
            D|First, make sure the machine is switched off.
            D|After that, put the paper in the top tray.
            D|Never leave the machine running without supervision.
            D|Once the light turns green, press the start button.
            D|If anything goes wrong, call the supervisor immediately.
            L|Wear your safety glasses at all times in this area.|Wear your safety ___ at all times.|glasses|Listen for what to wear.
            L|The fire exit is at the end of the corridor, on the left.|The fire exit is on the ___.|left|Listen for the direction.
            L|Save your work every ten minutes.|Save your work every ___ minutes.|ten;10|Listen for how often.
            L|Lunch breaks are from one to one forty-five.|Lunch breaks are from one to one ___.|forty-five;45|Listen for the time.
            Q|To log in for the first time, use your employee number as your username. Your temporary password has been sent to your email. You'll be asked to change it immediately, and the new password must have at least eight characters.|What should you use as your username?|Your employee number|Your email address|Your name|'use your employee number as your username'.
            Q|If you hear the fire alarm, stop work immediately. Don't use the lift. Leave by the nearest stairs and meet in the car park opposite the main gate. Don't go back inside until a fire officer tells you it's safe.|Where should staff meet after leaving the building?|In the car park opposite the main gate|At the main reception|Next to the lift|'meet in the car park opposite the main gate'.
            Q|When you finish your shift, clean your work area and put all the tools back in the box. Then sign the sheet by the door, so we know who has left the building.|Why should staff sign the sheet?|So the company knows who has left|To get paid|To order new tools|'so we know who has left the building'.
            Q|Before you lift a heavy box, bend your knees and keep your back straight. If a box is more than twenty kilos, don't lift it alone — ask a colleague to help or use the trolley.|What should you do with a box over twenty kilos?|Get help or use the trolley|Lift it quickly|Leave it on the floor|'ask a colleague to help or use the trolley'.
            Q|To book a meeting room, open the calendar on the intranet and choose a free time. You can book up to two weeks in advance. Please cancel your booking if you no longer need the room.|How far in advance can rooms be booked?|Up to two weeks|Up to one month|Only on the same day|'You can book up to two weeks in advance.'
            Q|Visitors must sign in at reception and wear a visitor badge at all times. They can't go into the production area without a member of staff. At the end of the visit, please return the badge to reception.|What must visitors do at the end of their visit?|Return the badge to reception|Sign a safety form|Meet the manager|'please return the badge to reception'.
            """),
        A2Listen("work-news", "News from the office", "Colleagues sharing news and reacting",
            "When people share news, listen for what happened and how others react: surprised (Really?), pleased (That's great!), sympathetic (Oh no, I'm sorry).",
            listOf("Have you heard? Meera's been promoted.", "Really? That's fantastic news!"), """
            D|Have you heard the news about the new manager?
            D|She's been promoted to head of marketing.
            D|Really? That's fantastic news!
            D|I heard that the company is opening an office in Dubai.
            D|I'm sorry to hear that you're leaving.
            L|Rahul is leaving the company at the end of the month.|Rahul is leaving at the end of the ___.|month|Listen for when.
            L|The office is moving to a new building in June.|The office is moving in ___.|June|Listen for the month.
            L|Everyone will get a bonus because of the good results.|Everyone will get a ___.|bonus|Listen for what everyone will get.
            L|Our team won the award for best customer service.|Our team won the award for best customer ___.|service|Listen for the award.
            Q|Did you hear that Anita is going to have a baby? She's taking six months off from September. — That's wonderful! Who's going to do her job? — They're looking for someone to cover for her.|How long will Anita be away?|Six months|Three months|One year|'She's taking six months off from September.'
            Q|Guess what? The company has decided to let everyone work from home two days a week. — Really? That's great. I'll save so much time on my commute.|Why is the second speaker pleased?|She will save time travelling.|She will earn more money.|She will have a new office.|'I'll save so much time on my commute.'
            Q|I've just heard that the Pune office is closing. About thirty people might lose their jobs. — Oh no, that's terrible. Will they be offered jobs here? — Some of them, I think, but not all.|What will happen to some Pune staff?|They may be offered jobs in this office.|They will all get promotions.|They will move to Dubai.|'Will they be offered jobs here? — Some of them, I think.'
            Q|Have you met the new IT manager yet? — Yes, this morning. He seems really nice, and he's already fixed the printer problem we've had for weeks! — Well, that's a good start.|Why does the second speaker like the new IT manager?|He fixed a long-standing printer problem.|He gave her a new computer.|He is her old friend.|'he's already fixed the printer problem we've had for weeks'.
            Q|The annual party is next Friday, but it's not at the hotel this year. They're having it on a boat on the river! — That sounds fun, but I get seasick! I'll take some tablets.|What is the second speaker worried about?|Getting seasick|The cost of the party|Not being invited|'I get seasick!'
            Q|I've got some bad news. Our biggest client has decided to use another company from next year. — Oh dear. Why? — They found a cheaper supplier. The manager wants to discuss it at tomorrow's meeting.|Why did the client leave?|They found a cheaper supplier.|They were unhappy with the quality.|They closed their business.|'They found a cheaper supplier.'
            """),
        A2Listen("negotiating", "Making arrangements and agreeing", "Arranging times, prices and conditions",
            "When people make arrangements, they suggest, refuse politely and reach agreement. Listen for: 'How about…?', 'I'm afraid that's difficult', 'That works for me'.",
            listOf("How about Thursday afternoon?", "I'm afraid I'm busy then. Could we make it Friday?"), """
            D|How about meeting on Thursday afternoon instead?
            D|I'm afraid I'm busy then. Could we make it Friday?
            D|That works for me. Shall we say three o'clock?
            D|Could you give us a small discount if we order more?
            D|I'll have to check with my manager first.
            L|We can deliver the furniture on the twenty-third.|We can deliver on the ___.|twenty-third;23rd|Listen for the date.
            L|If you pay in advance, we'll give you a five per cent discount.|We'll give you a ___ per cent discount.|five;5|Listen for the discount.
            L|Let's meet in the café on the ground floor.|Let's meet in the café on the ___ floor.|ground|Listen for the place.
            L|The price includes installation and one year of service.|The price includes installation and one year of ___.|service|Listen for what is included.
            Q|Can we meet on Monday to discuss the contract? — Monday's difficult, I'm travelling. How about Tuesday morning? — I have a meeting until eleven, but I'm free after that. — Great, let's say half past eleven.|When will they meet?|Tuesday at half past eleven|Monday morning|Tuesday at eleven|'let's say half past eleven'.
            Q|The price is forty thousand rupees for the whole project. — That's a bit more than we expected. Could you do it for thirty-five? — I could do thirty-eight if you pay half in advance. — All right, it's a deal.|What price do they agree on?|Thirty-eight thousand rupees|Forty thousand rupees|Thirty-five thousand rupees|'I could do thirty-eight… All right, it's a deal.'
            Q|We'd like the printing finished by Friday. — That's very short notice. Normally we need a week. But if you can send the files today, we'll try our best.|What condition does the printer give?|The files must be sent today.|They must pay extra.|They must collect the printing.|'if you can send the files today, we'll try our best'.
            Q|Would it be possible to work from home on Fridays? — I'm not sure. Let me think about it. What if you work from home every other Friday, and we see how it goes for a month? — That sounds fair.|What do they agree?|Working from home every other Friday for a trial month|Working from home every Friday|Not working on Fridays|'every other Friday, and we see how it goes for a month'.
            Q|We need twenty laptops for the training. Can you deliver them by next Monday? — We only have twelve in stock right now. We could deliver those on Monday and the other eight on Wednesday.|How many laptops can be delivered on Monday?|Twelve|Twenty|Eight|'We only have twelve in stock… deliver those on Monday'.
            Q|I'm happy to give the talk at your conference, but I can't stay for the whole day. — No problem. We could put you in the first session, at nine. Then you can leave by eleven. — Perfect.|Why will the speaker talk in the first session?|So she can leave early|Because she is the most famous|Because the room is free then|'Then you can leave by eleven.'
            """),
        A2Listen("career-advice", "Career advice", "A careers adviser talking to a student",
            "Advice is often given with 'You should…', 'It might be a good idea to…', 'Have you thought about…?' and 'If I were you, I'd…'. Listen for the reasons behind each piece of advice.",
            listOf("Have you thought about doing an internship?", "If I were you, I'd improve your English first."), """
            D|Have you thought about what kind of job you'd like?
            D|It might be a good idea to do an internship first.
            D|If I were you, I'd take a course in public speaking.
            D|You should update your CV before you apply.
            D|Employers are looking for people with good communication skills.
            L|Many companies offer summer internships for students.|Many companies offer ___ internships.|summer|Listen for the season.
            L|You can find job fairs listed on the university website.|You can find job ___ listed on the website.|fairs|Listen for what is listed.
            L|Your CV should be no longer than two pages.|Your CV should be no longer than ___ pages.|two;2|Listen for the length.
            L|Networking is just as important as qualifications.|Networking is just as important as ___.|qualifications|Listen for the comparison.
            Q|I'm studying engineering, but I'm not sure I want to be an engineer. — That's quite common. Have you thought about jobs that use your engineering skills in other ways, like project management or technical sales?|What does the adviser suggest?|Jobs that use engineering skills in other ways|Changing to a different university|Stopping studying|'jobs that use your engineering skills in other ways'.
            Q|I've applied for twenty jobs and haven't had a single interview. — Let me see your CV… I think the problem is that it's too general. You should change it for each job, so it shows the skills that particular employer wants.|What is the problem with the student's CV?|It is too general.|It is too short.|It has spelling mistakes.|'I think the problem is that it's too general.'
            Q|What do employers look for most? — Of course, they want good marks. But in our surveys, they say the most important things are communication, teamwork and the ability to solve problems.|According to surveys, what do employers value most?|Communication, teamwork and problem-solving|Good marks only|Experience abroad|'the most important things are communication, teamwork and the ability to solve problems'.
            Q|I'm nervous about interviews. I always forget what I want to say. — That's normal. If I were you, I'd practise with a friend. Ask them to play the interviewer and give you feedback. The more you practise, the more confident you'll feel.|What advice does the adviser give?|Practise interviews with a friend|Read more books about interviews|Avoid interviews for now|'If I were you, I'd practise with a friend.'
            Q|Should I do a master's degree or start working? — It depends on your field. In some areas, like research, a master's is almost essential. In others, like marketing, two years of work experience might be more valuable.|What does the adviser say about a master's degree?|It depends on the field.|It is always necessary.|It is never useful.|'It depends on your field.'
            Q|How can I find out more about a company before an interview? — Read their website and recent news, of course. But it's also a good idea to look at their social media and, if possible, talk to someone who works there.|Which suggestion is NOT made?|Calling the company's manager|Reading their website|Looking at their social media|The adviser suggests the website, news, social media and talking to an employee.
            """),
    )
}
