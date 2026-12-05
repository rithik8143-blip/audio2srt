package com.rithik.englishmastery.core.content.a2

/** A2 writing 11–20: semi-formal and formal emails. */
internal object A2Writing2 {
    val all = listOf(
        A2Write("leave-request", "Asking your manager for leave", "A short, polite work email with dates and a plan", """
            Dear Ms Shah,
            I would like to request leave from 12 to 16 May. My brother is getting married in Lucknow, and I need to travel with my family.
            Before I go, I will finish the monthly sales report. Ravi has agreed to answer my client emails while I am away.
            Please let me know if these dates are OK.
            Thank you,
            Anil Kumar
        """, listOf("1. Dear + name", "2. Request with dates", "3. Short reason", "4. Your plan for your work", "5. Ask for confirmation and close"),
            listOf("I would like to request leave from... to...", "Before I go, I will...", "...has agreed to...", "Please let me know if..."), """
            M|Which opening is best for a work email to your manager?|Dear Ms Shah,|Hey Shah!|Hi dear,|Use Dear + title + surname at work.
            M|Which sentence shows you've planned your work?|Ravi has agreed to answer my emails while I am away.|I need a holiday.|Thank you.|Show your work is covered.
            F|I would like to ___ leave from 12 to 16 May.|request;take|request leave.
            F|Please let me know ___ these dates are OK.|if|let me know if...
            X|I want leave for three days next week.|I would like to request three days' leave next week.;I'd like to take three days off next week.;I would like to take three days off next week.|More polite: I would like to...
            O|Put the email in order.|Dear Mr Rao,;I would like to request leave on Friday, 9 June.;I have a family function in Guntur.;I will finish the report by Thursday.;Thank you, Priya|Greeting, request, reason, plan, ending.
            P|Write an email to your manager asking for two days' leave. Give dates, a reason and your plan for your work.|Dear Mr Rao, I would like to request leave on 3 and 4 July. I need to take my mother to a hospital appointment in Chennai. I will finish the presentation before I go, and Sneha will answer my calls. Please let me know if this is OK. Thank you, Priya|45|polite:would,could,please
            P|Write a short email asking your manager if you can leave early on Friday.|Dear Ms Shah, would it be possible to leave at three on Friday? My son has a school concert. I will finish my work before I leave. Thank you, Anil|25|polite:would,could,please
            """),
        A2Write("complaint-email", "A complaint email", "Explain a problem politely and say what you want", """
            Dear Sir or Madam,
            I am writing about my order (number 52817), which arrived yesterday.
            I ordered a black office chair, but you sent a brown one. Also, one of the wheels is broken.
            I would like you to collect this chair and send the correct one as soon as possible. I have attached two photos.
            I look forward to hearing from you.
            Yours faithfully,
            Ramesh Iyer
        """, listOf("1. Dear Sir or Madam (if you don't know the name)", "2. Say what you're writing about", "3. Explain the problems (facts)", "4. Say what you want", "5. Formal ending"),
            listOf("I am writing about...", "However,...", "I would like you to...", "I look forward to hearing from you.", "Yours faithfully,"), """
            M|You don't know the person's name. How do you start?|Dear Sir or Madam,|Hi friend,|Dear Customer Service Man,|Dear Sir or Madam is standard.
            M|Which sentence says what you want?|I would like you to send the correct chair.|The chair is brown.|I ordered a chair.|I would like you to + verb.
            F|I am writing ___ my order.|about|write about something.
            F|I look forward to ___ from you.|hearing|look forward to + -ing.
            X|I am writing for complain about the hotel.|I am writing to complain about the hotel.|to + verb for purpose.
            O|Put the complaint in order.|Dear Sir or Madam,;I am writing about my stay at your hotel last week.;The room was dirty, and the air conditioner did not work.;I would like a partial refund.;Yours faithfully, Anita Rao|Greeting, topic, problems, request, ending.
            P|Write a complaint email about a phone you bought online that stopped working after one week. Say what you want.|Dear Sir or Madam, I am writing about the phone I bought on your website on 2 March. It stopped working after one week. The screen turns black and it does not charge. I would like a new phone or a full refund. I look forward to hearing from you. Yours faithfully, Ravi Kumar|45|request:would like,please
            P|Write a short complaint to a restaurant about a late food delivery.|Dear Manager, I ordered food from your restaurant last night at eight. It arrived at ten, and it was cold. I would like a refund for this order. Yours faithfully, Meena Das|30|request:would like,please
            """),
        A2Write("enquiry-email", "Asking for information", "A formal email with clear questions", """
            Dear Sir or Madam,
            I saw your advertisement for the evening computer course, and I would like some more information.
            Could you tell me when the next course starts and how long it lasts? I would also like to know the price and whether I need my own laptop.
            I work until six, so I can only attend classes after seven.
            Thank you for your help.
            Yours faithfully,
            Farhan Ali
        """, listOf("1. Formal greeting", "2. Why you're writing", "3. Your questions (polite, indirect)", "4. Important information about you", "5. Thanks and formal ending"),
            listOf("I would like some more information about...", "Could you tell me...?", "I would also like to know...", "Thank you for your help."), """
            M|Which is a polite indirect question?|Could you tell me when the course starts?|When the course starts?|Tell me when starts.|Could you tell me + question word + subject + verb.
            M|Which sentence gives useful information about you?|I work until six, so I can only attend after seven.|I like computers.|Thank you.|Give details that matter.
            F|I would like some more ___ about the course.|information|information (uncountable).
            F|I would also like to know ___ I need my own laptop.|whether;if|whether/if for yes/no questions.
            X|Could you tell me when does the course start?|Could you tell me when the course starts?|Indirect question: no 'does'.
            O|Put the email in order.|Dear Sir or Madam,;I am interested in your yoga classes.;Could you tell me the class times?;I would also like to know the price.;Yours faithfully, Neha|Greeting, interest, question, question, ending.
            P|Write an email to a language school asking about an English course: start date, times, price.|Dear Sir or Madam, I am interested in your spoken English course. Could you tell me when the next course starts? I would also like to know the class times and the price. I work during the day, so I need evening classes. Yours faithfully, Lakshmi Rao|40|question:could you tell me,would like to know
            P|Write a short email to a hotel asking if they have a room for two nights and if breakfast is included.|Dear Sir or Madam, could you tell me if you have a double room for 10 and 11 March? I would also like to know if breakfast is included. Yours faithfully, Anil Sharma|30|question:could you tell me,would like to know
            """),
        A2Write("job-application", "A short job application email", "Introduce yourself and say why you're a good candidate", """
            Dear Mr Reddy,
            I am writing to apply for the position of receptionist, which I saw on your website.
            I have two years of experience at a hotel reception desk, where I answered phones, welcomed guests and managed bookings. I speak English, Hindi and Telugu.
            I am friendly, organised and good at solving problems. I have attached my CV.
            I would be happy to come for an interview at any time.
            Yours sincerely,
            Kavya Menon
        """, listOf("1. Which job and where you saw it", "2. Your experience", "3. Your skills and qualities", "4. Mention your CV", "5. Interview + Yours sincerely"),
            listOf("I am writing to apply for the position of...", "I have... years of experience...", "I am good at...", "I have attached my CV.", "Yours sincerely,"), """
            M|Which sentence states your experience?|I have two years of experience in customer service.|I want this job very much.|Please give me the job.|Give facts about experience.
            M|You know the person's name. How do you end?|Yours sincerely,|Yours faithfully,|Love,|Yours sincerely when you know the name.
            F|I am writing to ___ for the position of driver.|apply|apply for a job.
            F|I have ___ my CV.|attached|attach a file.
            X|I have experience of two years in sales.|I have two years of experience in sales.;I have two years' experience in sales.|number + years of experience.
            O|Put the application in order.|Dear Ms Iyer,;I am writing to apply for the teaching assistant job.;I have worked with children for three years.;I am patient and creative.;Yours sincerely, Ravi|Greeting, job, experience, qualities, ending.
            P|Write a short email applying for a part-time job at a café. Mention experience, skills and your availability.|Dear Sir, I am writing to apply for the café assistant job. I worked in a bakery for one year, so I have experience with customers. I am friendly and hard-working. I can work evenings and weekends. I have attached my CV. Yours sincerely, Arjun Rao|45|experience:experience,worked
            P|Write two sentences describing your skills for a job application.|I am organised and good at working in a team. I can use Excel and speak three languages.|15
            """),
        A2Write("reply-customer", "Replying to a customer", "Apologise, explain and offer a solution", """
            Dear Mr Iyer,
            Thank you for your email, and I am very sorry that you received the wrong chair.
            This was our mistake. Our driver will collect the brown chair tomorrow between 10 am and 1 pm, and we will deliver the black chair on the same day.
            As an apology, we have added a 10% discount to your next order.
            Kind regards,
            Sunita Rao, Customer Service
        """, listOf("1. Thank them for writing", "2. Apologise", "3. Explain what you will do and when", "4. Offer something extra", "5. Kind regards + name and role"),
            listOf("Thank you for your email.", "I am very sorry that...", "We will... tomorrow.", "As an apology, we...", "Kind regards,"), """
            M|Which sentence offers a solution?|We will deliver the correct chair tomorrow.|We are a big company.|Thank you for your email.|A solution says what you will do.
            M|Which sentence offers something extra?|As an apology, we have added a 10% discount.|This was our mistake.|Kind regards.|Something extra shows you care.
            F|Thank you ___ your email.|for|thank you for + noun.
            F|I am very sorry ___ you received the wrong item.|that|sorry that + clause.
            X|We are sorry for the inconvenient.|We are sorry for the inconvenience.|inconvenience = noun.
            O|Put the reply in order.|Dear Ms Das,;Thank you for your email.;I am sorry your food arrived late and cold.;We have refunded the full amount.;Kind regards, Anil|Greeting, thanks, apology, solution, ending.
            P|You work at a hotel. Reply to a guest who complained that their room was noisy. Apologise and offer a solution.|Dear Mrs Rao, thank you for your email. I am very sorry that your room was noisy. On your next visit, we will give you a quiet room on the top floor, and breakfast will be free. Kind regards, Ravi Kumar, Front Office|40|apology:sorry,apologise
            P|Write a short reply to a customer whose order is late. Say when it will arrive.|Dear Mr Shah, I am sorry that your order is late. It will arrive tomorrow before 6 pm. Kind regards, Neha|20|apology:sorry,apologise
            """),
        A2Write("booking-email", "Booking by email", "Book a room or table with all the details", """
            Dear Sir or Madam,
            I would like to book a double room for two nights, from 15 to 17 October.
            We will arrive at about 8 pm on the 15th. Could you tell me if breakfast is included? We would also like a room with a view of the lake, if possible.
            Please confirm the booking and the total price.
            Yours faithfully,
            Arjun Mehta
        """, listOf("1. What you want to book", "2. Dates and number of people", "3. Arrival time", "4. Special requests or questions", "5. Ask for confirmation"),
            listOf("I would like to book...", "from... to...", "We will arrive at about...", "if possible", "Please confirm..."), """
            M|Which sentence makes a special request?|We would like a room with a lake view, if possible.|We are two people.|Yours faithfully.|'if possible' makes a request softer.
            M|Which sentence asks for confirmation?|Please confirm the booking and the total price.|I would like a room.|We will arrive at eight.|Confirm = say it's definite.
            F|I would like to ___ a table for six.|book;reserve|book a table.
            F|We will arrive ___ about 8 pm.|at|at about + time.
            X|I want to book a room for two night.|I would like to book a room for two nights.;I want to book a room for two nights.|two nights (plural).
            O|Put the email in order.|Dear Sir or Madam,;I would like to book a table for four.;It is for Saturday at 8 pm.;Could we have a table by the window?;Yours faithfully, Meena|Greeting, booking, time, request, ending.
            P|Write an email booking a hotel room. Include the dates, number of people, arrival time and one question.|Dear Sir or Madam, I would like to book a family room for three nights, from 2 to 5 May, for two adults and one child. We will arrive at about 4 pm. Could you tell me if there is parking? Please confirm the price. Yours faithfully, Kiran Rao|40|dates:from,to,May,June,night
            P|Write a short email booking a table at a restaurant for a family dinner.|Dear Sir or Madam, I would like to book a table for eight people on Sunday at 7.30 pm. It is my father's birthday. Please confirm. Thank you, Asha|25
            """),
        A2Write("school-email", "An email to a school or college", "Ask about something or explain a situation formally", """
            Dear Mrs Pillai,
            I am Rohan's mother. Rohan is in Class 7B.
            I am writing to tell you that Rohan will be absent from 3 to 5 March. We have to travel to Kerala because his grandfather is very ill.
            Could you please let me know what homework he will miss? He will catch up as soon as he returns.
            Thank you for your understanding.
            Yours sincerely,
            Anjali Menon
        """, listOf("1. Who you are", "2. Why you're writing", "3. Details (dates, reason)", "4. A polite request", "5. Thanks and ending"),
            listOf("I am...'s mother/father.", "I am writing to tell you that...", "Could you please let me know...?", "Thank you for your understanding."), """
            M|Which sentence says why you're writing?|I am writing to tell you that Rohan will be absent.|Rohan is in Class 7B.|Thank you.|I am writing to + purpose.
            M|Which sentence is a polite request?|Could you please let me know what homework he will miss?|Send homework.|What homework?|Could you please...?
            F|Rohan will be ___ from 3 to 5 March.|absent|absent = not at school.
            F|He will catch ___ as soon as he returns.|up|catch up = do missed work.
            X|My son will not come to school since Monday to Wednesday.|My son will not come to school from Monday to Wednesday.;My son will be absent from Monday to Wednesday.|from... to...
            O|Put the email in order.|Dear Mr Rao,;I am Priya's father.;Priya was absent yesterday because she had a fever.;Could you tell me if there was any homework?;Yours sincerely, Suresh|Greeting, who, reason, request, ending.
            P|Write an email to a college office asking for a copy of your marks certificate. Explain why you need it.|Dear Sir, I am a final-year student in the commerce department. I need a copy of my marks certificate for a job application. Could you please tell me how I can get it? Thank you. Yours sincerely, Anil Kumar|30|polite:could,please,would
            P|Write a short email to a teacher explaining that your child will be late tomorrow.|Dear Mrs Iyer, my son Ravi will be late tomorrow because he has a dentist appointment at nine. He will come to school at about eleven. Thank you, Lakshmi Rao|25
            """),
        A2Write("cancel-change", "Cancelling or changing an arrangement", "Explain the change politely and suggest another option", """
            Dear Dr Mehta,
            I have an appointment with you on Thursday, 14 June, at 11 am. Unfortunately, I need to cancel it because I have to travel for work.
            Would it be possible to change it to next week? I am free on Tuesday or Wednesday afternoon.
            I am sorry for any inconvenience.
            Yours sincerely,
            Ravi Sharma
        """, listOf("1. The original arrangement", "2. The change and the reason", "3. Suggest a new time", "4. Apologise", "5. Ending"),
            listOf("I have an appointment on...", "Unfortunately, I need to cancel it because...", "Would it be possible to...?", "I am sorry for any inconvenience."), """
            M|Which word introduces bad news politely?|Unfortunately|Happily|Finally|Unfortunately = sadly.
            M|Which sentence suggests a new time?|I am free on Tuesday or Wednesday afternoon.|I have to travel.|I have an appointment.|Offer a new option.
            F|___, I need to cancel the meeting.|Unfortunately|Unfortunately + bad news.
            F|I am sorry for any ___.|inconvenience|inconvenience = trouble.
            X|I want to cancel my booking because of I am ill.|I want to cancel my booking because I am ill.;I need to cancel my booking because I am ill.|because + clause (no 'of').
            O|Put the email in order.|Dear Ms Rao,;We have a meeting on Monday at 10 am.;Unfortunately, I am ill and cannot come.;Could we meet on Thursday instead?;Best regards, Anil|Greeting, arrangement, problem, suggestion, ending.
            P|Write an email cancelling a hotel booking. Give the reason and ask about a refund.|Dear Sir or Madam, I have a booking at your hotel from 3 to 5 August under the name Kiran Rao. Unfortunately, I need to cancel it because my flight has been cancelled. Could you tell me if I can get a refund? Yours faithfully, Kiran Rao|40|unfortunately:unfortunately,sorry
            P|Write a message changing the time of a meeting with a colleague.|Hi Sneha, I'm sorry, but I can't meet at 2 pm today. Something urgent has come up. Could we meet at 4 pm instead? Thanks, Arjun|25
            """),
        A2Write("recommendation-email", "Recommending something by email", "Recommend a place or service with reasons", """
            Hi Neha,
            You asked about a good dentist. I really recommend Dr Sharma at Smile Clinic on MG Road.
            She's very gentle and explains everything clearly. The clinic is clean and modern, and the prices are reasonable. I always get an appointment within a few days.
            Here's her number: 98480 55566. Tell her I sent you!
            Best,
            Divya
        """, listOf("1. What they asked about", "2. Your recommendation", "3. Reasons (two or three)", "4. Practical information", "5. Ending"),
            listOf("I really recommend...", "She's very... and...", "The prices are reasonable.", "Here's the number:"), """
            M|Which sentence gives a reason?|She's very gentle and explains everything clearly.|I recommend Dr Sharma.|Best, Divya.|Reasons support a recommendation.
            M|Which phrase introduces a recommendation?|I really recommend...|I am Divya.|You asked...|recommend = say something is good.
            F|I really ___ the Italian restaurant near the station.|recommend|recommend + noun.
            F|The prices are ___.|reasonable|reasonable = not too expensive.
            X|I recommend you to go there.|I recommend going there.;I recommend that you go there.;I really recommend it.|recommend + -ing / that you...
            O|Put the email in order.|Hi Ravi,;You asked about a good gym.;I recommend FitLife near the park.;It's cheap, clean and has great trainers.;Cheers, Arjun|Greeting, question, recommendation, reasons, ending.
            P|Write an email recommending a restaurant to a friend. Give three reasons and practical information.|Hi Meena, you asked about a good place for your parents' anniversary. I really recommend Spice Garden on Road 12. The food is delicious, the staff are friendly and it's quiet, so you can talk. Book a table in advance at the weekend. Best, Divya|45|reason:because,and,so
            P|Write a short message recommending a film to a friend and say why.|You should watch the new Telugu film. The story is exciting, and the music is fantastic. I really recommend it!|20
            """),
        A2Write("feedback-email", "Giving feedback", "Say what was good and what could be better", """
            Dear Mr Kapoor,
            Thank you for the two-day training course last week. I found it very useful.
            The best part was the practical exercises with real customer emails. I learned a lot from them. The trainer was also very clear and friendly.
            However, I think the course was a little too long on the first day. It would be better to have more breaks.
            Thank you again.
            Best regards,
            Pooja Nair
        """, listOf("1. Thank them", "2. What was good (with an example)", "3. What could be better (However, ...)", "4. A suggestion", "5. Ending"),
            listOf("I found it very useful.", "The best part was...", "However, I think...", "It would be better to..."), """
            M|Which word introduces a criticism after praise?|However|Because|Also|However shows contrast.
            M|Which sentence is a polite suggestion?|It would be better to have more breaks.|Breaks are bad.|You were wrong.|It would be better to... is polite.
            F|I found the course very ___.|useful;helpful|find + noun + adjective.
            F|The best ___ was the practical exercises.|part|the best part.
            X|The course was too much long.|The course was too long.;The course was a little too long.|too + adjective.
            O|Put the feedback in order.|Dear Mrs Rao,;Thank you for the workshop.;The best part was the group activities.;However, the room was too hot.;Best regards, Ravi|Greeting, thanks, positive, negative, ending.
            P|Write feedback about a class or course you attended. Say what was good, what could be better and give a suggestion.|Dear Ms Iyer, thank you for the cooking class on Saturday. I really enjoyed it. The best part was making dosas ourselves. However, the group was too big, and it was difficult to see. It would be better to have smaller groups. Best regards, Arjun|45|contrast:however,but
            P|Write two sentences of feedback for a hotel: one good point and one problem.|The staff were very friendly and helpful. However, the Wi-Fi didn't work in our room.|15|contrast:however,but
            """),
    )
}
