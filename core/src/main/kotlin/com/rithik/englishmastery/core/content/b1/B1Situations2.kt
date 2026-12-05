package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 11–20: study and education. */
internal object B1Situations2 {
    val all = listOf(
        A2Situation("admission-enquiry", "Asking about a university course", "Ask about requirements, fees and deadlines",
            listOf("I'm interested in your master's programme in… | Saying what you want", "Could you tell me what the entry requirements are? | Asking about requirements",
                "Is there any financial support for students? | Asking about money", "When is the deadline for applications? | Asking about dates",
                "Would it be possible to visit the campus? | Asking to visit", "That's very helpful. I'll send my application soon. | Ending the call"),
            """
                Rina: Good morning. I'm interested in your master's programme in data science.
                Officer: Certainly. How can I help?
                Rina: Could you tell me what the entry requirements are?
                Officer: You need a bachelor's degree with at least sixty per cent, and you'll have to pass our entrance test.
                Rina: Is there any financial support for students?
                Officer: Yes, we offer scholarships to the top ten per cent of applicants.
                Rina: And when is the deadline for applications?
                Officer: The thirtieth of April.
                Rina: That's very helpful. Thank you.
            """,
            "When you ask for information by phone or email, prepare your questions before you start. Use indirect questions ('Could you tell me what… are?') to sound polite.", """
            M|Which is the most polite question?|Could you tell me what the course fees are?|What are the fees? Tell me.|Fees?|Indirect questions are more polite.
            M|You want to know about money for students. You ask:|Is there any financial support for students?|Do you give free money?|Why is it so expensive?|'financial support' is the usual phrase.
            M|You want to see the university before applying. You ask:|Would it be possible to visit the campus?|Can I come whenever I want?|Show me your university.|'Would it be possible to…?' is polite.
            F|Could you tell me what the entry requirements ___?|are|Indirect question: what the requirements are.
            F|When is the ___ for applications?|deadline|'deadline' = the last day.
            F|You'll have to ___ an entrance test.|pass;take|'pass a test' = succeed in it.
            X|Do you know how much does the course cost?|Do you know how much the course costs?|Indirect questions use normal word order.
            A|I'm interested in your master's programme in data science.
            T|Make this an indirect, polite question.|How long is the course?|Could you tell me how long the course is?;Could you tell me how long the course lasts?|Could you tell me + question word + subject + verb.
            O|Put the enquiry in order.|Good morning. I'm interested in your MBA programme.;Certainly. What would you like to know?;Could you tell me when the next course starts?;It starts in September.|Introduction, response, question, answer.
            Q|The course is two years full-time, or three years if you study part-time in the evenings. Part-time students usually keep their jobs.|How long is the part-time course?|Three years|Two years|One year|'three years if you study part-time'.
            Q|International students need to show an English test score of at least six point five. If your previous degree was taught in English, we may accept that instead.|What may be accepted instead of a test score?|A degree taught in English|A letter from a friend|A higher fee|'If your previous degree was taught in English, we may accept that instead.'
            D|Could you tell me what the entry requirements are?
            W|Write a short email to a college asking about a course. Ask two questions politely.|Dear Sir or Madam, I am interested in your diploma in graphic design. Could you tell me when the next course starts and how much the fees are? I would also like to know if there are evening classes. Thank you, Rina Shah|35
            """),
        A2Situation("deadline-extension", "Asking for more time", "Explain your situation and ask for an extension",
            listOf("I'm writing to ask if I could have a short extension. | Making the request", "Unfortunately, I've been ill this week. | Giving the reason",
                "I've attached a note from my doctor. | Giving evidence", "Would it be possible to submit it on Monday instead? | Suggesting a date",
                "I've already finished most of the work. | Showing effort", "I understand if this isn't possible. | Being respectful"),
            """
                Arjun: Excuse me, Dr Iyer. Do you have a moment?
                Dr Iyer: Yes, of course.
                Arjun: I'm writing my essay, but unfortunately I've been ill with a fever this week. I was wondering if I could have a short extension.
                Dr Iyer: I see. How much have you done?
                Arjun: I've finished most of it. I just need to write the conclusion and check it. Would it be possible to submit it on Monday instead of Friday?
                Dr Iyer: Do you have a doctor's note?
                Arjun: Yes, I can send it to you today.
                Dr Iyer: Then Monday is fine. Please send the note by email.
            """,
            "When you ask for an extension, ask early, give an honest reason, show what you've already done and suggest a specific new date.", """
            M|Which request is the most polite?|I was wondering if I could have a short extension.|Give me more time.|I need until Monday, OK?|'I was wondering if…' is polite.
            M|Which sentence shows you've worked hard?|I've already finished most of the essay.|I haven't started yet.|It's very difficult.|Show the teacher your progress.
            M|The teacher says no. What do you say?|I understand. I'll do my best to finish it by Friday.|That's unfair!|Then I won't do it.|Accept the decision respectfully.
            F|I was wondering ___ I could have more time.|if;whether|'I was wondering if…'
            F|I've ___ a note from my doctor.|attached|'attach' a file to an email.
            F|Would it be possible to ___ it on Monday?|submit;send;hand in|'submit' = give your work officially.
            X|Can I have more time because I was ill.|Could I have more time? I've been ill.|Make it a clear question, then give the reason.
            A|Unfortunately, I've been ill this week, so I haven't been able to finish.
            T|Make this request more polite.|I want an extension.|I was wondering if I could have an extension.;Would it be possible to have an extension?|Use 'I was wondering if…' or 'Would it be possible…?'.
            O|Put the email in order.|Dear Dr Iyer,;I'm writing to ask if I could have a short extension for my essay.;I've been ill this week, and I've attached a doctor's note.;Would it be possible to submit it on Monday?|Greeting, request, reason, new date.
            Q|I can give you until Wednesday, but not longer, because I need to give the marks to the department on Thursday.|Why can't the extension be longer?|Marks are due on Thursday.|The teacher is going away.|Other students would complain.|'I need to give the marks to the department on Thursday'.
            Q|Next time, please ask me before the deadline, not after it. I'll accept it this time, but there'll be a small penalty of five marks.|What penalty will the student get?|Five marks|No penalty|Ten marks|'a small penalty of five marks'.
            D|Would it be possible to submit the essay on Monday instead?
            W|Write a short email to your teacher asking for an extension. Give a reason and suggest a new date.|Dear Mrs Rao, I'm writing to ask if I could have a short extension for my project. Unfortunately, my grandmother was in hospital last week, and I had to help my family. Would it be possible to submit it next Tuesday? Thank you for understanding. Kavya|40
            """),
        A2Situation("discussing-grade", "Discussing a mark with a teacher", "Ask about your result and how to improve",
            listOf("Could I ask you about my mark for the essay? | Starting politely", "I was a bit surprised by the result. | Explaining your feeling",
                "Could you explain where I lost marks? | Asking for details", "What could I do to improve? | Asking for advice",
                "That makes sense. Thank you. | Accepting the explanation", "Would you mind looking at my plan for the next one? | Asking for help"),
            """
                Meera: Excuse me, sir. Could I ask you about my mark for the history essay?
                Teacher: Of course. You got fifty-eight, didn't you?
                Meera: Yes. I was a bit surprised, because I spent a lot of time on it. Could you explain where I lost marks?
                Teacher: Your research was good, but you didn't really answer the question. You described what happened but didn't explain why.
                Meera: I see. What could I do to improve?
                Teacher: Before you write, underline the key words in the question. And for each paragraph, ask yourself: does this answer the question?
                Meera: That makes sense. Thank you.
            """,
            "If you're unhappy with a mark, stay calm and curious. Ask what you can learn, not 'Why did you give me this mark?'. Teachers respond well to students who want to improve.", """
            M|Which is the best way to start?|Could I ask you about my mark for the essay?|Why did you give me such a bad mark?|My mark is wrong.|Start politely and neutrally.
            M|Which question helps you most in the future?|What could I do to improve?|Can you change my mark?|Did other students get more?|Focus on improvement.
            M|The teacher explains clearly. You answer:|That makes sense. Thank you for explaining.|OK, whatever.|I still think you're wrong.|Show you accept the explanation.
            F|Could you explain ___ I lost marks?|where;why;how|'where I lost marks' = which parts were weak.
            F|I was a bit ___ by the result.|surprised;disappointed|Express your feeling politely.
            F|Would you ___ looking at my plan?|mind|'Would you mind + -ing'.
            X|Can you explain me why I lost marks?|Can you explain to me why I lost marks?|explain + to + person.
            A|I spent a lot of time on it, so I'd like to understand what went wrong.
            T|Make this question polite and focused on improvement.|Why is my mark so low?|Could you explain how I could improve my mark?;Could you tell me where I lost marks?|Ask about improvement, not blame.
            O|Put the conversation in order.|Could I ask about my essay mark?;Of course. What would you like to know?;Could you explain where I lost marks?;You didn't give enough examples.|Request, response, question, answer.
            Q|Your ideas were excellent, but your essay was eight hundred words too long. When you go over the word limit, you lose marks for organisation.|Why did the student lose marks?|The essay was too long.|The ideas were weak.|The essay was late.|'your essay was eight hundred words too long'.
            Q|Next time, try writing your conclusion first. Then you'll know exactly where your essay is going, and every paragraph will lead to it.|What does the teacher suggest?|Writing the conclusion first|Writing a longer introduction|Using more quotations|'try writing your conclusion first'.
            D|Could you explain where I lost marks in this essay?
            W|Write a short message to your teacher asking for a meeting to discuss your mark and how to improve.|Dear Mr Thomas, could I meet you this week to discuss my mark for the science report? I'd like to understand where I lost marks and what I can do to improve next time. Thank you, Meera|35
            """),
        A2Situation("roommate-conflict", "Solving a problem with a flatmate", "Talk about a problem honestly and agree on a solution",
            listOf("Have you got a minute? There's something I'd like to talk about. | Starting the conversation", "I've noticed that… | Describing the problem without blame",
                "It's a bit difficult for me because… | Explaining how it affects you", "How would you feel about…? | Suggesting a solution",
                "Does that sound fair? | Checking agreement", "Thanks for being so understanding. | Ending positively"),
            """
                Kavya: Have you got a minute? There's something I'd like to talk about.
                Divya: Sure, what's up?
                Kavya: I've noticed that the kitchen is often messy in the mornings. It's a bit difficult for me because I have to cook breakfast before my early classes.
                Divya: Oh, sorry. I usually cook late at night and I'm too tired to clean.
                Kavya: I understand. How would you feel about washing up in the morning, before I get up? Or we could make a cleaning timetable.
                Divya: A timetable sounds good. We can take turns.
                Kavya: Great. Does that sound fair?
                Divya: Definitely. Thanks for saying something.
            """,
            "Talk about the situation ('I've noticed that…') and how it affects you ('It's difficult for me because…'), not about the person ('You're so messy'). Then suggest a solution together.", """
            M|Which is the best way to start a difficult conversation?|Have you got a minute? There's something I'd like to talk about.|We need to talk about your problem.|You're always so messy!|Start gently.
            M|Which sentence describes the problem without blame?|I've noticed that the music is quite loud at night.|You're so selfish.|You never think about others.|Describe the situation, not the person.
            M|Which sentence suggests a solution?|How would you feel about turning the music down after eleven?|Stop it now.|I'm moving out.|'How would you feel about…?' invites agreement.
            F|I've ___ that the bathroom is often wet.|noticed|'I've noticed that…'
            F|How would you feel ___ making a cleaning timetable?|about|'How would you feel about + -ing?'
            F|Does that ___ fair?|sound;seem|'Does that sound fair?'
            X|It's difficult for me because I must to wake up early.|It's difficult for me because I have to wake up early.|No 'to' after 'must'; 'have to' is more natural here.
            A|It's a bit difficult for me because I have to get up very early.
            T|Make this complaint softer and more helpful.|You never clean the kitchen!|I've noticed the kitchen is often messy. Could we make a cleaning timetable?;I've noticed that the kitchen isn't always clean. How would you feel about taking turns?|Describe the situation and suggest a solution.
            O|Put the conversation in order.|Have you got a minute?;Sure, what's up?;I've noticed that the lights are often left on.;Oh, sorry. I'll try to remember to turn them off.|Request, response, problem, reply.
            Q|I've noticed that your friends often stay over during the week. I don't mind at weekends, but I have exams now and I need quiet. — Oh, I didn't realise. I'll ask them to come only on Saturdays.|What will the flatmate do?|Ask friends to come only on Saturdays|Stop seeing friends|Move out|'I'll ask them to come only on Saturdays.'
            Q|Could we split the bills differently? You use the air conditioner much more than I do. — That's fair. How about I pay sixty per cent of the electricity?|What does the flatmate offer?|To pay sixty per cent of the electricity|To stop using the air conditioner|To pay all the bills|'How about I pay sixty per cent of the electricity?'
            D|There's something I'd like to talk to you about.
            W|Write a polite message to a flatmate about a problem (noise, cleaning or bills). Describe the problem and suggest a solution.|Hi Divya, I've noticed that the kitchen is often messy in the mornings, and it's difficult for me because I cook early. How would you feel about making a cleaning timetable so we can take turns? Thanks, Kavya|35
            """),
        A2Situation("academic-advisor", "Talking to an academic adviser", "Discuss your study choices and plans",
            listOf("I'm not sure which subjects to choose next year. | Explaining your problem", "I'm really interested in… but I'm worried about… | Explaining interests and worries",
                "What would you recommend? | Asking for advice", "Would it affect my chances of getting into…? | Asking about consequences",
                "Is it possible to change later if I don't like it? | Asking about flexibility", "That helps a lot. I'll think about it. | Ending the meeting"),
            """
                Rohan: I'm not sure which subjects to choose for next year.
                Adviser: What are you interested in?
                Rohan: I'm really interested in psychology, but I'm worried that it won't lead to a good job.
                Adviser: Psychology can lead to many careers: education, human resources, research, marketing. What else do you enjoy?
                Rohan: Maths, I suppose. Would taking psychology affect my chances of getting into a business course later?
                Adviser: Not at all. Many business schools like students with a psychology background. You could also take statistics as your second subject.
                Rohan: Is it possible to change later if I don't like it?
                Adviser: Yes, you can change in the first month. Think about it and come back next week.
            """,
            "Before meeting an adviser, think about what you enjoy, what you're good at and what worries you. The adviser can help you best if you're honest about all three.", """
            M|You don't know what to study. How do you start?|I'm not sure which subjects to choose next year.|You decide for me.|I don't care.|Explain your situation.
            M|Which question asks about consequences?|Would it affect my chances of getting into medicine?|Is it easy?|Do you like it?|'Would it affect…?' asks about results.
            M|The adviser gives useful information. You say:|That helps a lot. I'll think about it.|That's boring.|I already knew that.|Show appreciation.
            F|I'm really interested ___ psychology.|in|'interested in'.
            F|I'm ___ that it won't lead to a good job.|worried;afraid|'worried that…'
            F|What would you ___?|recommend;suggest|'What would you recommend?'
            X|I'm interesting in psychology.|I'm interested in psychology.|'interested' describes how you feel.
            A|I'm really interested in psychology, but I'm worried about finding a job.
            T|Turn this into a polite question to an adviser.|Tell me what to study.|What would you recommend I study?;Could you give me some advice about what to study?|Ask for advice instead of giving an order.
            O|Put the conversation in order.|I can't decide between biology and chemistry.;Which one do you enjoy more?;Biology, but chemistry has better job options.;Actually, both can lead to good careers.|Problem, question, answer, advice.
            Q|If you're thinking of medicine, you must take biology and chemistry. Physics is useful but not required.|Which subject is NOT required for medicine?|Physics|Biology|Chemistry|'Physics is useful but not required.'
            Q|Don't choose a subject only because your friends are taking it. Choose what you enjoy, because you'll study it every day for three years.|What advice does the adviser give?|Choose subjects you enjoy.|Choose the same subjects as your friends.|Choose the easiest subjects.|'Choose what you enjoy'.
            D|I'm really interested in psychology, but I'm worried about jobs.
            W|Write a short message to an adviser asking for a meeting. Explain what you need help with.|Dear Ms Pillai, I'd like to book a meeting with you next week. I'm not sure which subjects to choose for next year. I'm interested in economics, but I'm worried about the maths. Would Tuesday afternoon be possible? Thank you, Rohan|35
            """),
        A2Situation("joining-club", "Joining a club or society", "Ask about activities, commitment and costs",
            listOf("I saw your poster and I'm interested in joining. | Starting the conversation", "What kind of activities do you do? | Asking about activities",
                "How much time would I need to commit? | Asking about time", "Do I need any experience? | Asking about requirements",
                "Is there a membership fee? | Asking about cost", "Count me in! When's the next meeting? | Joining"),
            """
                Anil: Hi, I saw your poster about the photography club. I'm interested in joining.
                Member: Great! We'd love to have you.
                Anil: What kind of activities do you do?
                Member: We meet every Thursday for workshops, and once a month we go on a photo walk around the city. At the end of the year, we have an exhibition.
                Anil: Do I need any experience? I only use my phone.
                Member: Not at all. Many members use phones. You just need to be keen to learn.
                Anil: Is there a membership fee?
                Member: Three hundred rupees a year, to pay for the exhibition.
                Anil: Count me in! When's the next meeting?
            """,
            "Before joining a group, ask what it does, how often it meets, what it costs and whether beginners are welcome. These questions show you're serious.", """
            M|You want to join a club. You say:|I saw your poster and I'm interested in joining.|Give me a form.|Is this the club?|Show interest and explain how you heard about it.
            M|You're worried you're not good enough. You ask:|Do I need any experience?|Are you all experts?|Is it difficult for stupid people?|Ask about requirements.
            M|You decide to join. You say:|Count me in! When's the next meeting?|Maybe.|I'll think about it forever.|'Count me in' = include me.
            F|I'm interested ___ joining the drama club.|in|interested in + -ing.
            F|How much time would I need to ___?|commit;give;spend|'commit time' = promise to give time.
            F|Is there a membership ___?|fee|'fee' = money you pay.
            X|I am interesting to join your club.|I am interested in joining your club.|interested in + -ing.
            A|How much time would I need to commit each week?
            T|Make this into a polite question.|Tell me when you meet.|Could you tell me when you meet?;Could you tell me when the meetings are?|Use 'Could you tell me…?'.
            O|Put the conversation in order.|Hi, I'm interested in joining the debate club.;Great! Have you done any debating before?;No, but I'd like to learn.;No problem. We have a training session for beginners.|Interest, question, answer, information.
            Q|We train three evenings a week, and there's a match every Sunday. It's quite a big commitment, so you need to be sure you have time.|How often does the team train?|Three evenings a week|Every day|Only on Sundays|'We train three evenings a week'.
            Q|Membership is free for students, but you'll need to buy your own running shoes. We meet at the park gate at six every morning.|What do members need to buy?|Running shoes|A membership card|A uniform|'you'll need to buy your own running shoes'.
            D|I saw your poster, and I'm interested in joining the club.
            W|Write a short message to a club asking to join. Say why you're interested and ask one question.|Hi, I saw your poster about the hiking club and I'm interested in joining. I love walking in the mountains, but I've never done a long trek. Do you have any trips for beginners? Thanks, Anil|30
            """),
        A2Situation("library-research", "Getting help from a librarian", "Ask for help finding sources for a project",
            listOf("I'm doing a project on… and I need some sources. | Explaining your task", "Where would be the best place to start? | Asking for direction",
                "Do you have anything more recent? | Asking for newer information", "Can I access these online from home? | Asking about access",
                "How many books can I borrow at once? | Asking about rules", "Thanks, you've been really helpful. | Thanking"),
            """
                Student: Excuse me. I'm doing a project on water pollution in Indian cities, and I need some sources.
                Librarian: Of course. Have you searched our online catalogue?
                Student: Yes, but I only found some old books. Do you have anything more recent?
                Librarian: Try our journal database. It has articles from the last few years. I'll show you how to search it.
                Student: Can I access it online from home?
                Librarian: Yes, just log in with your student number.
                Student: Great. And how many books can I borrow at once?
                Librarian: Up to six, for three weeks.
                Student: Thanks, you've been really helpful.
            """,
            "Librarians are experts in finding information. Tell them exactly what your project is about and what you've already tried — they can save you hours.", """
            M|How should you start asking for help?|I'm doing a project on water pollution, and I need some sources.|Give me books.|Where are the books?|Explain your project first.
            M|The books are too old. You ask:|Do you have anything more recent?|These books are rubbish.|Why are they so old?|Ask politely for newer sources.
            M|You want to work from home. You ask:|Can I access the database online from home?|Can I take the library home?|Is the library open at home?|Ask about online access.
            F|I'm doing a project ___ climate change.|on;about|'a project on/about…'
            F|Where would be the best place to ___?|start;begin|'the best place to start'.
            F|You can log ___ with your student number.|in|'log in' = enter a system.
            X|I need some informations for my project.|I need some information for my project.|'Information' is uncountable.
            A|Do you have any articles that are more recent than these?
            T|Make this request clearer and more polite.|Books about history.|I'm looking for some books about Indian history. Could you help me?;Could you help me find some books about history?|Use a full sentence and 'Could you…?'.
            O|Put the conversation in order.|Excuse me, I'm looking for books about climate change.;Have you checked the online catalogue?;Yes, but I couldn't find any recent ones.;Let me show you the journal database.|Request, question, answer, help.
            Q|Reference books, like encyclopaedias and dictionaries, can't be taken out of the library, but you can photocopy up to ten pages.|What can students do with reference books?|Photocopy up to ten pages|Borrow them for a week|Take them home overnight|'you can photocopy up to ten pages'.
            Q|If the book you need is in another university library, we can order it for you. It usually takes about five working days to arrive.|How long does it take to get a book from another library?|About five working days|One day|A month|'It usually takes about five working days'.
            D|I'm doing a project on water pollution, and I need some sources.
            W|Write a short message to your college library asking for help with a project. Explain the topic and what you need.|Dear Librarian, I'm doing a project on renewable energy in India for my economics course. I need some recent articles and statistics. Could you recommend where to start, and can I access the databases from home? Thank you, Priya|35
            """),
        A2Situation("visa-interview", "A student visa interview", "Answer questions clearly about your study plans",
            listOf("I've been accepted onto a master's course at… | Explaining your plan", "I chose this university because… | Giving reasons",
                "My parents are going to pay for my studies. | Explaining finances", "After graduating, I plan to return to India. | Talking about future plans",
                "Here is my letter of acceptance. | Showing documents", "Could you repeat the question, please? | Asking for repetition"),
            """
                Officer: Why do you want to study in Canada?
                Asha: I've been accepted onto a master's course in environmental engineering at the University of Toronto. I chose it because it's one of the best in the world for water research.
                Officer: How will you pay for your studies?
                Asha: My parents are going to pay my fees, and I also have a scholarship that covers half of my accommodation. Here are the bank documents.
                Officer: What will you do after your course?
                Asha: I plan to return to India and work on water projects for my state government.
                Officer: Thank you. Your visa will be processed within two weeks.
            """,
            "In official interviews, give short, clear, honest answers. Prepare your documents in order, and if you don't understand a question, ask the officer to repeat it.", """
            M|The officer asks a question you didn't understand. You say:|Sorry, could you repeat the question, please?|What?|I don't know.|Ask politely for repetition.
            M|Which is the best answer to 'Why this university?'|It's one of the best universities for water research, which is my field.|Because it's in a nice country.|My friend goes there.|Give a reason related to your studies.
            M|Which answer about money is the clearest?|My parents will pay my fees, and I have a scholarship for accommodation.|I'll find money somehow.|It's not a problem.|Explain clearly and show documents.
            F|I've been ___ onto a master's course.|accepted|'be accepted onto a course'.
            F|I chose this university ___ it's famous for research.|because;as|Give a reason.
            F|After ___, I plan to return to India.|graduating|after + -ing.
            X|I am planning come back to India after my studies.|I am planning to come back to India after my studies.|plan + to + base verb.
            A|After graduating, I plan to return to India and work for the state government.
            T|Make this answer more complete.|To study.|I'm going to Canada to study for a master's degree in engineering.;I want to study for a master's degree in environmental engineering.|Give details in a full sentence.
            O|Put the interview in order.|Why do you want to study abroad?;I've been accepted onto a course in data science.;Who will pay for your studies?;My parents, and I have a partial scholarship.|Question, answer, question, answer.
            Q|You'll need to bring your passport, two photos, your letter of acceptance and proof that you can pay for your first year.|Which document is NOT mentioned?|A driving licence|A passport|A letter of acceptance|The list doesn't include a driving licence.
            Q|Your documents are fine, but your bank statement is from last year. Please bring a statement from the last three months.|What is the problem?|The bank statement is too old.|The photos are the wrong size.|The passport has expired.|'your bank statement is from last year'.
            D|I've been accepted onto a master's course in engineering.
            W|Write three or four sentences answering the question 'Why do you want to study abroad?'|I want to study abroad because the university I've chosen is one of the best in the world for computer science. I'll learn from excellent teachers and meet students from many countries. After my course, I plan to return to India and start my own company.|35
            """),
        A2Situation("group-conflict", "When a group member doesn't help", "Raise a problem in a group project fairly",
            listOf("I think we need to talk about how we're sharing the work. | Starting the discussion", "We haven't heard from you this week. Is everything OK? | Checking on someone",
                "We're worried we won't finish on time. | Explaining the concern", "Could you take care of… by Thursday? | Giving a clear task",
                "If there's a problem, just let us know. | Being supportive", "Should we talk to the teacher? | Considering the next step"),
            """
                Sara: Hi Vikram. We haven't heard from you this week. Is everything OK?
                Vikram: Sorry, I've been really busy with my part-time job.
                Sara: I understand. But we're worried we won't finish the project on time. The presentation is on Monday.
                Vikram: I know. What do you need me to do?
                Sara: Could you take care of the slides about the survey results by Thursday? Anil will send you the data today.
                Vikram: OK, I can do that.
                Sara: Thanks. If there's a problem, just let us know early, so we can help.
            """,
            "When someone in a group isn't helping, talk to them first before going to the teacher. Ask if they're OK, explain the problem and give them a clear, specific task.", """
            M|A group member hasn't done any work. What should you say first?|We haven't heard from you this week. Is everything OK?|You're lazy and useless.|We're telling the teacher.|Start with concern, not blame.
            M|Which sentence gives a clear task?|Could you finish the slides about the results by Thursday?|Do something, please.|Help us more.|Clear tasks have what and when.
            M|The problem continues. What is a fair next step?|Should we talk to the teacher together?|Let's do his part and say nothing.|Let's remove his name.|Involve the teacher fairly.
            F|We're worried we won't finish ___ time.|on|'on time' = not late.
            F|Could you take ___ of the introduction?|care|'take care of' = be responsible for.
            F|If there's a problem, just ___ us know.|let|'let someone know'.
            X|We are worry about the deadline.|We are worried about the deadline.|'worried' is the adjective.
            A|We're a bit worried that we won't finish the project on time.
            T|Make this message less angry and more useful.|You never do anything!|We haven't heard from you this week. Could you do the research part by Friday?;We need your help. Could you finish your part by Friday?|Describe the situation and give a clear task.
            O|Put the conversation in order.|Hi Rahul, is everything OK? We haven't heard from you.;Sorry, I've been ill.;Oh, I hope you're better. Could you do the conclusion by Friday?;Sure, I can do that.|Concern, explanation, task, agreement.
            Q|I'm sorry, I've had family problems this month. — We didn't know. Don't worry, we'll share your part, and you can do the final checking when you're ready.|What will the group do?|Share his part and let him do the checking|Tell the teacher|Remove him from the group|'we'll share your part, and you can do the final checking'.
            Q|We've tried talking to him twice, and he still hasn't sent anything. I think we should explain the situation to the teacher, but let's tell him first.|What do they decide?|To tell him, then talk to the teacher|To do nothing|To give him another month|'we should explain the situation to the teacher, but let's tell him first'.
            D|We're worried that we won't finish the project on time.
            W|Write a polite message to a group member who hasn't done their part. Ask if they're OK and give a clear task.|Hi Vikram, we haven't heard from you this week. Is everything OK? We're worried about the deadline on Monday. Could you finish the slides about the survey by Thursday? Let us know if you need help. Thanks, Sara|35
            """),
        A2Situation("parent-teacher", "A parent-teacher meeting", "Discuss a child's progress and agree how to help",
            listOf("How is Aarav getting on in class? | Asking about progress", "He seems to find maths difficult. | Raising a concern",
                "Is there anything we can do at home to help? | Offering support", "He's been a bit quiet at home recently. | Sharing information",
                "Could we meet again in a month? | Planning a follow-up", "Thank you for everything you're doing. | Thanking the teacher"),
            """
                Parent: Good evening. How is Aarav getting on in class?
                Teacher: He's a lovely boy, very polite and creative. His English writing is excellent.
                Parent: That's good to hear. We're a bit worried about maths. He seems to find it difficult.
                Teacher: Yes, he struggles with fractions. He also gets nervous during tests.
                Parent: Is there anything we can do at home to help?
                Teacher: Practise for ten minutes every day, using real examples, like sharing food or money. And try to keep it fun.
                Parent: We'll do that. Could we meet again in a month to see how he's doing?
                Teacher: Of course.
            """,
            "In meetings about children, start with positives, share your concerns calmly and agree on specific actions for both home and school.", """
            M|How should a parent begin the meeting?|How is my son getting on in class?|Why are his marks so bad?|What's wrong with your teaching?|Begin with an open, polite question.
            M|Which sentence offers help?|Is there anything we can do at home to help?|That's the school's job.|We're too busy.|Show you want to work together.
            M|Which sentence plans a follow-up?|Could we meet again in a month to see how she's doing?|Bye.|We won't come again.|Agree to check progress later.
            F|How is she getting ___ at school?|on|'get on' = make progress.
            F|He seems to find maths ___.|difficult;hard|'find something difficult'.
            F|Is there anything we can do at ___ to help?|home|'at home'.
            X|He is struggling with to understand fractions.|He is struggling to understand fractions.|struggle to + verb or struggle with + noun.
            A|Is there anything we can do at home to help him with reading?
            T|Make this concern more polite.|My daughter is bored in your class.|My daughter has told us that she sometimes finds the lessons too easy.;We've noticed that our daughter isn't very interested in class. Is there anything we can do?|Share the concern calmly, without blame.
            O|Put the conversation in order.|How is Diya getting on?;She's doing well, but she's very quiet in class.;She's shy at first. Is there anything we can do?;You could encourage her to join the drama club.|Question, answer, request, advice.
            Q|Riya is doing very well in all subjects. My only concern is that she often forgets her homework. Perhaps you could check her bag every evening.|What does the teacher suggest?|Checking her bag every evening|Giving her more homework|Getting a tutor|'Perhaps you could check her bag every evening.'
            Q|He's been much happier since he joined the football team. His concentration in class has also improved.|What has improved since he joined the team?|His concentration|His handwriting|His maths marks|'His concentration in class has also improved.'
            D|Is there anything we can do at home to help?
            W|Write a short message to your child's teacher asking for a meeting. Explain your concern briefly.|Dear Mrs Nair, we would like to meet you to discuss Aarav's progress in maths. He seems to find fractions difficult, and he gets nervous before tests. Would next Wednesday after school be possible? Thank you, Mr and Mrs Shah|35
            """),
    )
}
