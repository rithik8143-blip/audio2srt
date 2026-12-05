package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Write

/** B1 writing 1–10: formal emails and letters. */
internal object B1Writing1 {
    val all = listOf(
        A2Write("job-application", "A job application email", "Apply for a job and show why you are suitable", """
            Dear Ms Fernandes,
            I am writing to apply for the position of customer service assistant, which I saw advertised on your website.
            I have two years of experience working in a busy electronics shop, where I helped customers choose products and dealt with complaints. I am patient, organised and good at solving problems. I also speak English, Hindi and Marathi.
            I am particularly interested in your company because of your excellent reputation for customer care, and I would like to develop my skills in a larger team.
            I have attached my CV. I am available for an interview at any time next week.
            I look forward to hearing from you.
            Yours sincerely,
            Rahul Patil
        """, listOf("1. Greeting: Dear + name (or Dear Sir or Madam)", "2. Why you are writing and where you saw the job", "3. Your experience and skills, with an example", "4. Why you want to work for this company", "5. Practical details: CV, availability", "6. Formal ending"),
            listOf("I am writing to apply for…", "I have … years of experience in…", "I am particularly interested in…", "I have attached my CV.", "I look forward to hearing from you."), """
            M|Which is the best first sentence for a job application?|I am writing to apply for the position of sales assistant advertised on your website.|Hi, I want your job.|I need money, so I am writing.|Say why you're writing and which job.
            M|Which sentence shows your skills best?|I dealt with customer complaints every day, so I know how to stay calm.|I am the best.|I can do everything.|Support your skills with experience.
            F|I am writing to apply ___ the position of receptionist.|for|'apply for a job'.
            F|We look forward to ___ from you very soon.|hearing|'look forward to + -ing'.
            X|I am interesting in this position.|I am interested in this position.|'interested' = how you feel.
            O|Put the email in order.|Dear Mr Venkatesh,;I am writing to apply for the post of junior accountant.;I have a degree in commerce and one year of experience.;I have attached my CV and look forward to hearing from you.;Yours sincerely, Priya Shah|Greeting, purpose, experience, closing, ending.
            P|Write a short job application email (5–6 sentences) for a job as a summer camp assistant. Mention your experience with children and why you want the job.|Dear Sir or Madam, I am writing to apply for the position of summer camp assistant. I have experience with children, as I have taught swimming to young kids for two summers. I am patient, energetic and good at organising games. I would love to help children enjoy the outdoors. I have attached my CV. Yours faithfully, Neha Joshi|50
            P|Write the paragraph of a job application that explains why you want to work for this company.|I am particularly interested in your company because of your reputation for training young staff. I would like to develop my skills in a team where I can learn from experienced people, and I believe I could contribute my energy and my language skills.|35
            """),
        A2Write("complaint-letter", "A letter of complaint", "Complain clearly and politely and ask for action", """
            Dear Sir or Madam,
            I am writing to complain about the washing machine I bought from your shop on 4 March (receipt number 2297).
            After only two weeks, the machine began to make a loud noise and stopped in the middle of every wash. I called your service centre on 20 March, and a technician promised to visit within three days. However, nobody came, and I have called four more times without any result.
            As a result, my family has had to use a laundry service for a month, which has cost us over 2,000 rupees.
            I would therefore like you to replace the machine or give me a full refund. I would also expect you to pay the laundry costs.
            I look forward to your reply within seven days.
            Yours faithfully,
            Anita Desai
        """, listOf("1. Greeting: Dear Sir or Madam", "2. Reason for writing: what you bought and when", "3. What went wrong (facts, dates)", "4. What you have done and the effect on you", "5. What you want them to do", "6. Request for a reply and formal ending"),
            listOf("I am writing to complain about…", "However, …", "As a result, …", "I would therefore like you to…", "I look forward to your reply."), """
            M|Which opening is most appropriate for a complaint letter?|I am writing to complain about the service I received on 4 March.|Your shop is terrible!|Hello, how are you?|Be direct and polite.
            M|Which sentence says what you want?|I would therefore like you to replace the machine or give me a refund.|Do something about it.|I'm very angry.|Ask for specific action.
            F|I am writing to complain ___ the delivery service.|about|'complain about'.
            F|___ a result, I had to take a day off work.|As|'As a result' = because of this.
            X|I am writing for complain about my order.|I am writing to complain about my order.|'writing to + verb' for purpose.
            O|Put the complaint letter in order.|To the Customer Services Manager,;I am writing to complain about a jacket I bought last week.;When I first wore it, the zip broke.;I would like a full refund.;Yours faithfully, Ravi Das|Greeting, purpose, problem, request, ending.
            P|Write a complaint letter (6–8 sentences) about a hotel stay where the room was dirty and the air conditioning didn't work. Say what you want.|Dear Sir or Madam, I am writing to complain about my stay at your hotel from 2 to 4 May. When we arrived, the room was dirty, and the bathroom had not been cleaned. In addition, the air conditioning did not work, so we could not sleep. We reported both problems, but nothing was done. As a result, our holiday was spoiled. I would therefore like a partial refund. I look forward to your reply. Yours faithfully, Kiran Rao|67
            P|Write the paragraph of a complaint that explains the effect of the problem on you.|As a result of the late delivery, I had nothing to wear for my sister's wedding, and I had to buy another dress at a much higher price. This caused me a great deal of stress and extra cost.|33
            """),
        A2Write("enquiry-email", "A formal enquiry", "Ask for detailed information politely", """
            Dear Sir or Madam,
            I am writing to enquire about the evening photography course advertised in this month's community newsletter.
            I am a beginner, but I have been taking photos with my phone for several years, and I would like to learn to use a proper camera. I would be grateful if you could answer a few questions.
            Firstly, could you tell me whether students need to bring their own cameras? Secondly, I would like to know how many students there are in each class. Finally, is it possible to pay the fee in two parts?
            Thank you in advance for your help. I look forward to hearing from you.
            Yours faithfully,
            Sameer Khan
        """, listOf("1. Greeting", "2. Why you are writing and where you saw the information", "3. A little about you (if useful)", "4. Your questions, organised with Firstly / Secondly / Finally", "5. Thanks and formal ending"),
            listOf("I am writing to enquire about…", "I would be grateful if you could…", "Could you tell me whether…?", "I would like to know…", "Thank you in advance for your help."), """
            M|Which is the most formal way to ask a question in an email?|I would be grateful if you could tell me the course fees.|Tell me the fees.|What's the price?|Use polite, indirect phrases.
            M|Which phrase helps organise several questions?|Firstly, … Secondly, … Finally, …|And, and, and…|Question one, question two…|Sequence words make questions clear.
            F|I am writing to ___ about your courses.|enquire;inquire;ask|'enquire' = ask formally.
            F|Could you tell me ___ students need to bring their own cameras?|whether;if|Indirect yes/no question.
            X|Could you tell me how much does the course cost?|Could you tell me how much the course costs?|Indirect question word order.
            O|Put the enquiry in order.|Dear Course Director,;I am writing to enquire about your yoga classes.;Could you tell me what time the classes start?;Thank you in advance for your help.;Yours faithfully, Meera Pillai|Greeting, purpose, question, thanks, ending.
            P|Write an enquiry email (5–7 sentences) to a language school asking about a course. Ask three questions using Firstly, Secondly and Finally.|Dear Sir or Madam, I am writing to enquire about your evening French course. Firstly, could you tell me when the next course starts? Secondly, I would like to know how much it costs. Finally, is there a test before the course? Thank you in advance for your help. Yours faithfully, Arjun Mehta|45
            P|Turn these direct questions into polite indirect questions in one short paragraph: When does it start? How much is it? Are books included?|I would be grateful if you could tell me when the course starts and how much it costs. I would also like to know whether books are included in the price.|26
            """),
        A2Write("reference-request", "Asking for a reference", "Ask a former teacher or manager for a reference", """
            Dear Dr Iyer,
            I hope you are well. I was a student in your economics class from 2021 to 2023, and I really enjoyed your lectures on development.
            I am writing to ask if you would be willing to write a reference for me. I am applying for a master's programme in public policy at the University of Delhi, and they require a reference from a former teacher.
            The deadline for references is 15 April. I have attached my CV and a copy of my statement of purpose, which might be helpful. I would also be happy to meet you if you would like to discuss my application.
            Thank you very much for considering my request. I completely understand if you are too busy.
            With best wishes,
            Pooja Nair
        """, listOf("1. Greeting and reminder of who you are", "2. Your request and what it is for", "3. Practical details: deadline, attachments", "4. Thanks, and make it easy to say no", "5. Polite ending"),
            listOf("I was a student in your … class from … to …", "I am writing to ask if you would be willing to…", "The deadline is…", "I have attached…", "I completely understand if…"), """
            M|Why should you remind the person who you are?|They may have taught or managed many people.|To show off.|It isn't necessary.|Help them remember you.
            M|Which request is the most polite?|I am writing to ask if you would be willing to write a reference for me.|Write me a reference.|You must write a reference.|'Would you be willing to…?' is polite.
            F|Would you be ___ to write a reference for me?|willing|'willing to' = happy to.
            F|The ___ for references is 15 April.|deadline|Last date.
            X|I would be very grateful if you will write a reference.|I would be very grateful if you would write a reference.|'would' after 'I would be grateful if you'.
            O|Put the email in order.|Dear Mr Abraham,;I worked in your team from 2020 to 2022.;I am writing to ask if you could write a reference for a new job.;The deadline is next Friday.;Thank you very much for considering my request.|Greeting, reminder, request, detail, thanks.
            P|Write an email (5–7 sentences) to a former manager asking for a reference for a new job. Remind them who you are and give the deadline.|Dear Mr Thomas, I hope you are well. I worked in your sales team from 2020 to 2022. I am writing to ask if you would be willing to write a reference for me, as I am applying for a sales manager position. The deadline is 30 May. Thank you very much for considering my request. Best wishes, Ravi Kumar|51
            P|Write a sentence that makes it easy for the person to say no politely.|I completely understand if you are too busy at the moment, and thank you for considering it.|12
            """),
        A2Write("apology-formal", "A formal apology email", "Apologise for a mistake and explain how you will fix it", """
            Dear Mr Sharma,
            I am writing to apologise for the mistake in the invoice we sent you on 10 June. Instead of charging you for 200 units, we charged you for 2,000.
            This was caused by an error in our new billing system, and I understand that it was very worrying to receive such a large invoice. I can assure you that we have now corrected the problem.
            I have attached a new invoice with the correct amount. In addition, we would like to offer you a 10% discount on your next order to apologise for the inconvenience.
            Once again, please accept our sincere apologies. Please do not hesitate to contact me if you have any questions.
            Yours sincerely,
            Kavita Menon
            Accounts Manager
        """, listOf("1. Greeting", "2. Apologise and say what went wrong", "3. Explain the cause briefly and show you understand the effect", "4. Say how you have fixed it and offer something extra if suitable", "5. Apologise again and offer further help"),
            listOf("I am writing to apologise for…", "This was caused by…", "I understand how…", "I can assure you that…", "Please accept our sincere apologies."), """
            M|Which is the best way to start a formal apology?|I am writing to apologise for the error in your invoice.|Sorry about the thing.|It wasn't really our fault, but…|Apologise clearly at the start.
            M|Which sentence shows that the problem has been solved?|I can assure you that we have corrected the problem.|We hope it won't happen again, maybe.|Problems happen.|Reassure the reader.
            F|I am writing to ___ for the delay.|apologise;apologize|'apologise for'.
            F|Please ___ our sincere apologies.|accept|'accept our apologies'.
            X|We apologise for the delay what happened.|We apologise for the delay that happened.|Use 'that', not 'what', after a noun.
            O|Put the apology in order.|Dear Ms Chatterjee,;I am writing to apologise for the late delivery of your order.;This was caused by a problem with our supplier.;We have sent your order by express delivery today.;Please accept our sincere apologies.|Greeting, apology, cause, solution, closing.
            P|Write a formal apology email (5–7 sentences) from a restaurant to a customer who received the wrong food at a party. Explain and offer something.|Dear Mrs Gupta, I am writing to apologise for the mistakes with the food at your party on Saturday. Several of the dishes were not the ones you ordered. This was caused by a mix-up in our kitchen. I understand that this was very disappointing. We would like to refund 30% of the bill. Please accept our sincere apologies. Yours sincerely, Raj Malhotra|53
            P|Write two sentences explaining what went wrong and how it has been fixed.|The delay was caused by a problem with our computer system. I can assure you that the problem has now been fixed and your order will arrive tomorrow.|23
            """),
        A2Write("cover-letter", "A cover letter for an internship", "Explain your motivation and skills for an internship", """
            Dear Hiring Manager,
            I am a second-year engineering student at Pune University, and I am writing to apply for the summer internship in your renewable energy team.
            During my studies, I have completed projects on solar panels and energy efficiency. Last semester, my team designed a solar-powered water pump for a village near Pune, which reduced the farmers' electricity costs by half. This project taught me how engineering can solve real problems.
            I am particularly attracted to your company because of your work in rural electrification. I am a quick learner, I work well in teams, and I am not afraid of hard work.
            I would welcome the opportunity to discuss my application with you. Thank you for your time and consideration.
            Yours sincerely,
            Aditya Kulkarni
        """, listOf("1. Who you are and what you are applying for", "2. Relevant experience, with one strong example and its result", "3. Why this company", "4. Your personal qualities", "5. Polite closing"),
            listOf("I am writing to apply for…", "During my studies, I have…", "This project taught me…", "I am particularly attracted to…", "I would welcome the opportunity to…"), """
            M|What makes a cover letter strong?|A specific example with a result|A list of hobbies|Long sentences with difficult words|Specific examples convince employers.
            M|Which sentence explains why you chose this company?|I am particularly attracted to your company because of your work in rural areas.|I chose you randomly.|Any company is fine.|Show you know about them.
            F|This project ___ me how to work in a team.|taught|'teach' → taught.
            F|I would ___ the opportunity to discuss my application.|welcome;appreciate|'welcome the opportunity'.
            X|During my studies I have completed a project in last year.|During my studies, I completed a project last year.|Use past simple with 'last year'.
            O|Put the cover letter in order.|Dear Hiring Manager,;I am writing to apply for the marketing internship.;Last year I ran social media for a local charity.;I am attracted to your company because of its creative campaigns.;Thank you for your time and consideration.|Greeting, purpose, example, motivation, closing.
            P|Write a short cover letter paragraph (4–5 sentences) describing one project or experience and what you learned from it.|Last year, I organised a book collection for a village school with three friends. We collected over five hundred books in one month and set up a small library. This experience taught me how to plan, communicate with people and solve problems quickly.|36
            P|Write one or two sentences explaining why you want to work for a company you admire.|I am particularly attracted to your company because of your commitment to sustainable products. I would love to be part of a team that is trying to protect the environment.|25
            """),
        A2Write("formal-request", "A formal request to an organisation", "Ask for permission or a service formally", """
            Dear Principal,
            I am writing on behalf of the Class 12 students to request permission to organise a charity book sale in the school hall on Saturday 18 November.
            The aim of the sale is to raise money for the children's ward at the city hospital. We plan to collect second-hand books from students and families and sell them at low prices. All the money will go directly to the hospital.
            We would need the hall from 9 a.m. to 2 p.m., and we will make sure that it is cleaned afterwards. Mrs Rao, our class teacher, has kindly agreed to supervise the event.
            We would be very grateful if you could consider our request. Please let us know if you need any further information.
            Yours faithfully,
            Ananya Sharma
            Class Representative
        """, listOf("1. Who you are and what you are requesting", "2. The purpose of the request", "3. Practical details: dates, times, responsibilities", "4. Reassurance (safety, cleaning, supervision)", "5. Polite closing"),
            listOf("I am writing on behalf of…", "to request permission to…", "The aim of… is to…", "We will make sure that…", "We would be very grateful if you could consider our request."), """
            M|Which sentence explains the purpose of a request?|The aim of the sale is to raise money for the hospital.|We want to do it.|It will be fun.|Explain why.
            M|Why should you mention supervision and cleaning?|To reassure the reader that the event will be safe and responsible|To make the letter longer|It isn't necessary.|Reassurance helps the request.
            F|I am writing on ___ of the students' council.|behalf|'on behalf of' = representing.
            F|We would be very grateful if you could ___ our request.|consider|'consider a request'.
            X|We would like to request for permission to use the hall.|We would like to request permission to use the hall.|'request permission' (no 'for').
            O|Put the request in order.|Dear Park Manager,;I am writing to request permission to film in the park.;The film is a student project about nature.;We will need two hours on Sunday morning.;We would be very grateful if you could consider our request.|Greeting, request, purpose, details, closing.
            P|Write a formal request (5–7 sentences) to your college asking to use a classroom for a weekly study group. Include the purpose, the time and a reassurance.|Dear Sir or Madam, I am writing on behalf of a group of second-year students to request permission to use Room 12 for a weekly study group. The aim is to help each other prepare for our exams. We would need the room on Wednesdays from 4 to 6 p.m. We will make sure that the room is left clean and tidy. We would be very grateful if you could consider our request. Yours faithfully, Rohan Iyer|60
            P|Write one or two sentences reassuring the reader that you will be responsible.|We will make sure that the hall is cleaned after the event, and a teacher will be present at all times.|17
            """),
        A2Write("thank-you-formal", "A formal thank-you letter", "Thank a person or organisation for their help", """
            Dear Mr Bhatia,
            On behalf of everyone at Sunrise School, I would like to thank you for your generous donation of twenty computers last month.
            The computers have already made a real difference. Our new computer lab is now open every afternoon, and more than 300 students have used it to learn basic programming and to do research for their projects. Several older students have also started a weekly class to teach their grandparents how to use email.
            Your kindness has given our students opportunities that many of them did not have before. We would be delighted if you could visit the school to see the lab in action.
            With our sincere thanks,
            Mrs S. Krishnan
            Principal
        """, listOf("1. Say thank you and for what", "2. Explain the effect of their help, with details", "3. Say why it matters", "4. Invitation or future contact", "5. Formal ending"),
            listOf("On behalf of…, I would like to thank you for…", "… has already made a real difference.", "Thanks to your…", "We would be delighted if…", "With our sincere thanks,"), """
            M|What makes a thank-you letter more meaningful?|Explaining the effect of the help with specific details|Saying 'thank you' many times|Writing as much as possible about yourself|Show how the help made a difference.
            M|Which sentence describes an effect?|More than 300 students have already used the new lab.|Thank you very much.|You are very kind.|Give concrete results.
            F|On ___ of all the staff, I would like to thank you.|behalf|'on behalf of'.
            F|Your donation has already made a real ___.|difference|'make a difference'.
            X|We are very thankful for your donation which helped us very much.|We are very grateful for your donation, which has helped us very much.|'grateful for'; present perfect for recent results.
            O|Put the letter in order.|Dear Dr Rao,;I would like to thank you for speaking at our careers day.;Many students told me your talk was the best part of the day.;We hope you will visit us again next year.;With sincere thanks, Anil Joshi|Greeting, thanks, effect, future, ending.
            P|Write a formal thank-you letter (5–7 sentences) to a company that sponsored a sports event. Describe the effect of their help.|Dear Ms Kapoor, on behalf of the Green Valley Sports Club, I would like to thank your company for sponsoring our football tournament. Thanks to your support, we were able to buy new equipment and invite twelve teams. More than 200 children took part, and many of them played in a real tournament for the first time. We would be delighted if you could attend the prize-giving next month. With sincere thanks, Arun Mehta|60
            P|Write two sentences describing how someone's help made a difference.|Thanks to your donation, our library now has more than a thousand new books. Children are reading more than ever, and many now borrow a book every week.|23
            """),
        A2Write("information-email", "Giving information to a group", "Write clear, organised information for many readers", """
            Subject: Staff training day — Friday 12 April
            Dear all,
            I am writing to give you some information about next Friday's staff training day.
            The day will take place in the conference room on the third floor and will start at 9:30 a.m. Please arrive by 9:15 so that we can start on time. The morning session will focus on customer service, and the afternoon session will introduce the new booking system.
            Lunch will be provided, so you do not need to bring food. If you have any dietary requirements, please let Sunita in HR know by Tuesday.
            Please note that the office will be closed to customers on that day, and all calls will go to voicemail.
            If you have any questions, do not hesitate to contact me.
            Best regards,
            Vikram
            Operations Manager
        """, listOf("1. Clear subject line", "2. Purpose of the email", "3. When and where", "4. What will happen", "5. Practical information and anything readers must do", "6. Contact for questions"),
            listOf("I am writing to give you some information about…", "The day will take place in…", "Please note that…", "If you have any…, please let … know by…", "Do not hesitate to contact me."), """
            M|What is the purpose of a clear subject line?|It tells readers what the email is about before they open it.|It makes the email look longer.|It isn't important.|Busy readers decide from the subject.
            M|Which sentence tells readers what they must do?|If you have any dietary requirements, please tell Sunita by Tuesday.|Food will be nice.|We like lunch.|Give clear actions and deadlines.
            F|The meeting will take ___ in Room 4.|place|'take place' = happen.
            F|Please ___ that the office will be closed.|note|'Please note that…'
            X|Lunch will be provide, so don't bring food.|Lunch will be provided, so don't bring food.|Passive: will be provided.
            O|Put the email in order.|Dear all,;I am writing to give you information about the office move.;The move will take place on Saturday 20 May.;Please pack your desk by Friday afternoon.;If you have any questions, contact me.|Greeting, purpose, when, action, contact.
            P|Write an email (6–8 sentences) to members of a club about a trip: date, meeting place and time, what to bring and how to pay.|Dear members, I am writing to give you information about our trip to Lonavala on Sunday 15 June. We will meet at the main gate of the college at 6:30 a.m., and the bus will leave at 7. Please bring comfortable shoes, a raincoat and a water bottle. Lunch will be provided. The cost is 600 rupees per person, which should be paid to Ravi by Thursday. If you have any questions, do not hesitate to contact me. Best regards, Meena|68
            P|Write two sentences telling readers what they need to do and by when.|Please send your answers to the survey by Friday 5 May. If you cannot attend the meeting, let Priya know by Wednesday.|18
            """),
        A2Write("formal-invitation", "A formal invitation", "Invite people to an official event", """
            Dear Dr Rao,
            We would be delighted if you could join us for the opening of our new community library on Saturday 2 March at 11 a.m.
            The library, at 14 Gandhi Road, has been created by local volunteers over the past year. It contains more than 3,000 books in four languages, a children's reading corner and a small computer room for students.
            The opening ceremony will include a short talk by the founder, a reading by local schoolchildren and light refreshments.
            As a respected educator in our community, your presence would mean a great deal to all of us.
            We would be grateful if you could let us know by 20 February whether you will be able to attend.
            Yours sincerely,
            Lakshmi Prasad
            Library Committee
        """, listOf("1. The invitation: what, when and where", "2. Background information about the event", "3. What will happen on the day", "4. Why you are inviting this person", "5. Ask for a reply by a date"),
            listOf("We would be delighted if you could join us for…", "The event will include…", "Your presence would mean a great deal…", "We would be grateful if you could let us know by…"), """
            M|Which opening is suitable for a formal invitation?|We would be delighted if you could join us for the opening of our library.|Come to our party!|You must attend.|Formal invitations are polite and indirect.
            M|Why should you ask for a reply by a certain date?|So you can plan numbers and arrangements|To make the guest feel pressured|It isn't necessary.|Organisers need to know who is coming.
            F|We would be ___ if you could join us.|delighted;honoured;pleased|A formal way to say 'very happy'.
            F|Your presence would ___ a great deal to us.|mean|'mean a great deal'.
            X|We would be delighted if you can join us.|We would be delighted if you could join us.|Use 'could' after 'would be delighted if'.
            O|Put the invitation in order.|Dear Mrs Joshi,;We would be delighted if you could attend our school's annual day on 10 December.;The programme will include dances, a play and a prize-giving.;We would be grateful if you could reply by 1 December.;Yours sincerely, The Principal|Greeting, invitation, details, reply request, ending.
            P|Write a formal invitation (5–7 sentences) to a local business owner to speak at your college careers day.|Dear Mr Shah, we would be delighted if you could speak at our college careers day on Friday 15 March at 2 p.m. The event will help final-year students learn about different careers. As a successful businessman who started from a small shop, your story would inspire our students. The talk would last about thirty minutes. We would be grateful if you could let us know by 1 March. Yours sincerely, Kavya Nair|60
            P|Write two sentences describing what will happen at an event.|The evening will begin with a short welcome speech, followed by a dinner. There will also be live music and a prize-giving at the end.|21
            """),
    )
}
