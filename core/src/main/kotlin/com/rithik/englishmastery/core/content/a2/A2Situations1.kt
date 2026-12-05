package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 1–10: work and study. */
internal object A2Situations1 {
    val all = listOf(
        A2Situation("first-day", "Your first day at work", "Introduce yourself, ask where things are and what to do",
            listOf("Hi, I'm Kiran. I've just joined the sales team. | Introducing yourself at work", "Could you show me where the printer is? | Asking for help politely",
                "Who should I ask about my login details? | Finding the right person", "What time do people usually have lunch? | Learning the routine",
                "Sorry, could you say your name again? | When you forget a name", "Thanks, that's really helpful. | Thanking a colleague"),
            """
                Kiran: Hi, I'm Kiran. I've just joined the sales team.
                Meena: Welcome, Kiran! I'm Meena, from accounts. How's your first day going?
                Kiran: Good, thanks, but there's a lot to learn. Could you tell me where the printer is?
                Meena: Sure. It's next to the kitchen, on the left.
                Kiran: Thanks. And who should I ask about my email password?
                Meena: Talk to Ravi in IT. He sits by the window.
                Kiran: Great. Thanks, that's really helpful.
            """,
            "On your first day, nobody expects you to know everything. Asking questions politely ('Could you...?', 'Who should I ask about...?') makes a good impression.", """
            M|You want to know where the printer is. You say:|Could you tell me where the printer is?|Where is printer, tell me.|You know printer where?|'Could you tell me where... is?' is polite. Note the word order: where the printer is.
            M|A colleague says 'Welcome to the team!' You answer:|Thanks! I'm happy to be here.|Yes, welcome.|OK, no problem.|Thank them and say something positive.
            M|You forgot a colleague's name. You say:|Sorry, could you tell me your name again?|What is your name, again you tell?|I don't know you.|Apologise and ask politely.
            F|I've just ___ the marketing team.|joined|'join a team' = become part of it.
            F|Who should I ask ___ my login details?|about|ask about something.
            F|Could you show me ___ the meeting room is?|where|Could you show me where...?
            X|Could you tell me where is the kitchen?|Could you tell me where the kitchen is?|In indirect questions, the verb comes after the subject.
            A|What time do people usually have lunch?
            T|Make it more polite with 'Could you'.|Show me the printer.|Could you show me the printer?;Could you show me the printer, please?|'Could you...?' makes a request polite.
            O|Put the conversation in order.|Hi, I'm Kiran. I've just joined the team.;Welcome! I'm Meena. How's your first day?;Good, thanks. Could you tell me where the printer is?;Sure, it's next to the kitchen.|Greeting, reply, question, answer.
            Q|Hi, I'm Anil. I've just started in the design team. — Oh, welcome! I'm Sara. I work in HR, on the second floor.|Where does Sara work?|In HR, on the second floor|In the design team|In IT|'I work in HR, on the second floor.'
            Q|Lunch is usually from one to two, but you can go earlier if you're busy in the afternoon.|When is lunch usually?|From one to two|From twelve to one|Any time|'Lunch is usually from one to two.'
            D|Could you tell me where the meeting room is?
            W|Write two sentences to introduce yourself to your new team: your name, your role and one thing you're happy about.|Hi everyone, I'm Priya and I've just joined as an accountant. I'm really happy to be part of this team.|15
            """),
        A2Situation("calling-sick", "Calling in sick", "Tell your manager you're ill and arrange your work",
            listOf("I'm sorry, but I can't come in today. | Starting the call", "I've got a high fever. | Giving the reason",
                "I'll check my emails if I can. | Offering to help", "Could Ravi take my meeting at eleven? | Arranging cover",
                "I'll let you know about tomorrow. | Talking about the next day", "Get well soon. | What the manager may say"),
            """
                Asha: Good morning, Mr Rao. I'm sorry, but I can't come in today. I've got a high fever.
                Mr Rao: Oh no. I'm sorry to hear that. Have you seen a doctor?
                Asha: Yes, I'm going this morning. I had a meeting with a client at eleven. Could Ravi take it?
                Mr Rao: Don't worry, I'll ask him. Just rest.
                Asha: Thank you. I'll let you know about tomorrow.
                Mr Rao: Get well soon.
            """,
            "Call or message early, give a short reason (you don't need all the details) and say what will happen to your work. This shows you are responsible.", """
            M|You're ill and can't go to work. You start:|I'm sorry, but I can't come in today.|I am not coming. Bye.|Today no work for me.|Apologise and explain clearly.
            M|Your manager says 'I hope you feel better soon.' You answer:|Thank you. I'll let you know about tomorrow.|Yes, I hope.|No problem.|Thank them and say what happens next.
            M|Which reason is the most suitable to give your manager?|I've got a bad stomach ache.|I don't want to work.|I watched a film until late.|Give a short, honest health reason.
            F|I've ___ a high fever since last night.|had|have had + since.
            F|I'm sorry, but I can't come ___ today.|in|come in = come to work.
            F|Could Ravi ___ my meeting at eleven?|take|take a meeting = lead it instead of you.
            X|I am sick since yesterday.|I have been sick since yesterday.;I've been sick since yesterday.|Use the present perfect with 'since'.
            A|I'll check my emails if I feel better.
            T|Make it softer: start with 'I'm sorry, but'.|I can't come to work today.|I'm sorry, but I can't come to work today.|'I'm sorry, but...' softens bad news.
            O|Put the phone call in order.|Good morning. I'm sorry, but I can't come in today.;Oh no. What's wrong?;I've got a bad cold and a fever.;Don't worry. Just rest and get well soon.|Bad news, question, reason, reply.
            Q|Hi, it's Vikram. I've hurt my back, and the doctor says I need to rest for two days. I'll be back on Thursday.|When will Vikram be back?|On Thursday|Tomorrow|In two weeks|'I'll be back on Thursday.'
            Q|I'm sorry to hear that. Don't worry about the report. Send it when you're back.|What does the manager say about the report?|Send it later.|Send it today.|Someone else will write it.|'Send it when you're back.'
            D|I'm sorry, but I can't come in today.
            W|Write a short message to your manager: say you are ill, give the reason and say what will happen to one task.|Hello Mr Rao, I'm sorry, but I can't come in today because I have a fever. Ravi can take my eleven o'clock meeting. I'll let you know about tomorrow.|20
            """),
        A2Situation("asking-leave", "Asking for time off", "Request leave politely and give dates and reasons",
            listOf("Could I take a few days off next month? | Asking for leave", "My cousin is getting married on the 14th. | Giving a reason",
                "I'd like to take leave from the 12th to the 16th. | Giving dates", "I'll finish the report before I go. | Showing responsibility",
                "Is that OK with you? | Checking", "Would it be possible to leave early on Friday? | Asking for a shorter day"),
            """
                Ravi: Excuse me, Ms Shah. Do you have a minute?
                Ms Shah: Of course. What is it?
                Ravi: Could I take a few days off next month? My sister is getting married.
                Ms Shah: Congratulations! Which dates?
                Ravi: From the 12th to the 16th. I'll finish the sales report before I go.
                Ms Shah: That should be fine. Please send me an email with the dates.
                Ravi: Thank you very much.
            """,
            "Ask early, give clear dates and show that your work is planned. 'Would it be possible...?' is a very polite way to ask.", """
            M|You want to ask for leave politely. You say:|Would it be possible to take Friday off?|I want Friday holiday.|Give me Friday off.|'Would it be possible to...?' is very polite.
            M|Before asking, you check if your manager has time. You say:|Do you have a minute?|Are you free person?|Listen to me now.|'Do you have a minute?' is a polite opener.
            M|Your manager agrees. You say:|Thank you very much. I'll send you an email with the dates.|OK, I knew it.|Fine.|Thank them and confirm the next step.
            F|Could I take a few days ___ next month?|off|take days off = not work.
            F|I'd like to take leave ___ the 12th to the 16th.|from|from... to...
            F|I'll finish the report ___ I go.|before|before + action.
            X|Can I take off two days the next week?|Can I take two days off next week?;Could I take two days off next week?|take + time + off; no 'the' before 'next week'.
            A|Would it be possible to leave early on Friday?
            T|Make it polite with 'Would it be possible'.|I want to leave at four today.|Would it be possible to leave at four today?|Would it be possible + to + verb?
            O|Put the request in order.|Excuse me, do you have a minute?;Of course. What is it?;Could I take next Friday off? I have a family wedding.;That's fine. Please email me the date.|Opener, reply, request with reason, answer.
            Q|Could I leave early tomorrow? My son has a school concert at five. — Yes, that's fine, but please finish the presentation first.|Why does the speaker want to leave early?|Her son has a school concert.|She is ill.|She has a doctor's appointment.|'My son has a school concert at five.'
            Q|I'm sorry, but next week is very busy because of the audit. Could you take your leave the week after?|What does the manager suggest?|Taking leave the week after|Not taking leave at all|Taking leave next week|'Could you take your leave the week after?'
            D|Could I take a few days off next month?
            W|Write an email asking for two days off. Give the dates, the reason and say what you'll do about your work.|Dear Ms Shah, Could I take the 12th and 13th of May off? My cousin is getting married. I'll finish the monthly report before I go. Thank you.|25
            """),
        A2Situation("scheduling", "Arranging a meeting", "Suggest times, check availability and confirm",
            listOf("Are you free on Tuesday afternoon? | Checking availability", "How about Wednesday at ten? | Suggesting a time",
                "Sorry, I've got another meeting then. | Saying no to a time", "Does three o'clock work for you? | Checking a time",
                "Let's say Thursday at two, then. | Confirming", "I'll send you a calendar invitation. | Next step"),
            """
                Anil: Hi Sara, we need to talk about the new project. Are you free on Tuesday afternoon?
                Sara: Sorry, I've got a training session all afternoon. How about Wednesday morning?
                Anil: Wednesday morning is difficult for me. Does Wednesday at three work for you?
                Sara: Yes, three is fine.
                Anil: Great. Let's say Wednesday at three, then. I'll send you an invitation.
            """,
            "When you can't do a time, always suggest another one. This keeps the conversation moving: 'Sorry, I can't do Tuesday. How about Wednesday?'", """
            M|You want to suggest a time. You say:|How about Thursday at eleven?|Thursday eleven you come.|You are coming Thursday?|'How about + time?' suggests a time.
            M|You can't meet at the time suggested. You say:|Sorry, I've got another meeting then. Could we do four?|No.|That time is bad, sorry, bye.|Say no politely and suggest another time.
            M|You want to confirm the final time. You say:|Let's say Friday at ten, then.|Friday ten OK finish.|Maybe Friday.|'Let's say... then' confirms.
            F|Are you ___ on Monday morning?|free|free = available.
            F|Does two o'clock ___ for you?|work|Does it work for you? = Is it OK?
            F|I'll ___ you a calendar invitation.|send|send an invitation.
            X|Are you free in Monday?|Are you free on Monday?|Use 'on' with days.
            A|Does three o'clock work for you?
            T|Change to a suggestion with 'How about'.|Let's meet on Friday.|How about meeting on Friday?;How about Friday?|How about + -ing or a time.
            O|Put the conversation in order.|Are you free on Tuesday?;Sorry, I'm busy on Tuesday. How about Wednesday?;Wednesday is fine. Does ten work for you?;Yes, ten is perfect.|Question, refusal with suggestion, check time, confirm.
            Q|Can we meet tomorrow? — I'm out of the office tomorrow. What about Friday morning? — Friday's fine. Nine thirty? — Perfect.|When will they meet?|Friday at nine thirty|Tomorrow|Friday afternoon|'Friday's fine. Nine thirty? — Perfect.'
            Q|I'm sorry, I need to move our meeting. Something urgent has come up. Could we do Monday instead?|Why does the speaker want to move the meeting?|Something urgent has come up.|He is ill.|He is on holiday.|'Something urgent has come up.'
            D|Sorry, I've got another meeting then.
            W|Write a message to a colleague: suggest two possible times for a meeting and ask which is better.|Hi Ravi, can we meet about the budget this week? I'm free on Tuesday at eleven or Thursday at three. Which is better for you?|20
            """),
        A2Situation("office-small-talk", "Small talk at work", "Chat with colleagues about the weekend, weather and news",
            listOf("How was your weekend? | Monday morning", "Did you do anything nice? | Showing interest", "It's really hot today, isn't it? | Talking about the weather",
                "Any plans for the holidays? | Asking about plans", "That sounds great! | Reacting", "Anyway, I'd better get back to work. | Ending the chat"),
            """
                Neha: Morning, Arjun! How was your weekend?
                Arjun: Really nice, thanks. We went to my uncle's farm. What about you?
                Neha: Quiet. I just stayed at home and watched a series.
                Arjun: Sounds relaxing. Which series?
                Neha: A Korean drama. It's really good.
                Arjun: I'll try it. Anyway, I'd better get back to work. See you at lunch!
            """,
            "Small talk is short and friendly. Ask a question, react ('That sounds great!'), and ask a follow-up question. To finish, say 'Anyway, I'd better get back to work.'", """
            M|Your colleague says 'We went to Goa at the weekend.' You react:|That sounds great! Was it busy?|Goa is a state.|Why?|React and ask a follow-up question.
            M|You want to end the chat politely. You say:|Anyway, I'd better get back to work.|Stop talking now.|I am going. Finish.|'Anyway, I'd better...' ends a chat politely.
            M|It's Monday morning. A natural question is:|How was your weekend?|How is your work today morning?|What do you want?|Ask about the weekend on Monday.
            F|How ___ your weekend?|was|How was...? for the past.
            F|It's really hot today, ___ it?|isn't|Question tag: It's... isn't it?
            F|Did you do anything ___?|nice|Did you do anything nice?
            X|How was your weekend? — It was very relax.|It was very relaxing.|Use 'relaxing' for something that makes you relax.
            A|Did you do anything nice at the weekend?
            T|Add a follow-up question.|That sounds nice.|That sounds nice. Where did you go?;That sounds nice. Who did you go with?;That sounds nice. What did you do?|A follow-up question keeps the chat going.
            O|Put the small talk in order.|Hi! How was your weekend?;Great, thanks. We went to the beach.;That sounds lovely. Was it crowded?;A bit, but we had fun.|Question, answer, reaction plus question, answer.
            Q|Any plans for the long weekend? — Yes, we're driving to Coorg. My wife has always wanted to see the coffee plantations.|Where are they going?|Coorg|Goa|Ooty|'we're driving to Coorg'.
            Q|Did you see the match last night? — No, I fell asleep! Who won? — India, by four wickets.|Why didn't he see the match?|He fell asleep.|He was working.|He didn't have a TV.|'No, I fell asleep!'
            D|Anyway, I'd better get back to work.
            W|Write a short reply to 'How was your weekend?' Say what you did and ask a question back.|It was great, thanks. I visited my grandparents and we cooked a big lunch together. How about you?|15
            """),
        A2Situation("colleague-help", "Asking a colleague for help", "Ask for help, explain the problem and thank someone",
            listOf("Sorry to bother you, but could you help me with something? | Interrupting politely", "I'm having trouble with this spreadsheet. | Explaining the problem",
                "Could you show me how to do it? | Asking to learn", "Have you got five minutes later? | When someone is busy",
                "I really appreciate it. | Thanking", "Let me know if I can help you with anything. | Offering help back"),
            """
                Rahul: Sorry to bother you, Divya, but could you help me with something?
                Divya: Sure. What's the problem?
                Rahul: I'm having trouble with this spreadsheet. The totals aren't working.
                Divya: Let me see... Ah, you need to change this formula. I'll show you.
                Rahul: Thanks so much. I really appreciate it.
                Divya: No problem. Let me know if it happens again.
            """,
            "'Sorry to bother you, but...' is a polite way to interrupt someone who is working. If they're busy, ask: 'Have you got five minutes later?'", """
            M|Your colleague is busy and you need help. You say:|Sorry to bother you, but could you help me with something?|Help me now.|You are free? Help.|Apologise for interrupting, then ask.
            M|Someone helped you a lot. You say:|Thanks so much. I really appreciate it.|OK.|You helped, yes.|'I really appreciate it' is warm and polite.
            M|Your colleague is busy now. You ask:|Have you got five minutes later?|Why are you busy?|I wait here.|Suggest a later time.
            F|I'm having ___ with the printer.|trouble;problems|have trouble with something.
            F|Could you show me how ___ do it?|to|how to + verb.
            F|Sorry to ___ you, but could you help me?|bother;disturb|Sorry to bother you...
            X|Can you explain me this formula?|Can you explain this formula to me?;Could you explain this formula to me?|explain something to someone.
            A|Could you show me how to do it?
            T|Make it polite.|Help me with this email.|Could you help me with this email?;Could you help me with this email, please?|Use 'Could you...?' for requests.
            O|Put the conversation in order.|Sorry to bother you, but could you help me?;Sure. What's the problem?;I can't open this file.;Let me have a look.|Polite request, offer, problem, action.
            Q|Could you check my email before I send it to the client? — Of course. Just send it to me, and I'll look at it after lunch.|When will the colleague check the email?|After lunch|Now|Tomorrow|'I'll look at it after lunch.'
            Q|I'm sorry, I'm really busy until four. Can I help you after that?|When is the colleague free?|After four|Now|Before lunch|'I'm really busy until four.'
            D|Sorry to bother you, but could you help me?
            W|Write a message asking a colleague for help: say what the problem is and when you need help.|Hi Divya, sorry to bother you, but could you help me with the sales spreadsheet? The totals aren't working. Are you free this afternoon?|20
            """),
        A2Situation("class-intro", "Introducing yourself in a class", "Talk about yourself, your reasons for studying and your goals",
            listOf("I'm Farhan, and I'm from Lucknow. | Name and place", "I work as a nurse at a private hospital. | Your job",
                "I'm taking this course because... | Your reason", "I'd like to improve my speaking. | Your goal",
                "In my free time, I enjoy... | Something personal", "I'm a bit nervous, but excited. | Your feelings"),
            """
                Teacher: Let's start by introducing ourselves. Who wants to go first?
                Farhan: I'll go. Hi, everyone. I'm Farhan, and I'm from Lucknow.
                Farhan: I work as a nurse at a private hospital. I'm taking this course because I'd like to work abroad one day, so I need to improve my English, especially my speaking.
                Farhan: In my free time, I enjoy cooking and playing badminton. I'm a bit nervous, but I'm excited to learn with you all.
                Teacher: Thank you, Farhan. Welcome!
            """,
            "A good introduction has four parts: who you are, what you do, why you're here and something personal. Keep each part to one or two sentences.", """
            M|Which sentence gives a reason for taking the course?|I'm taking this course because I want to work abroad.|I'm from Lucknow.|I enjoy cooking.|'because' gives a reason.
            M|Which sentence talks about a goal?|I'd like to improve my speaking.|I live in Delhi.|I'm thirty years old.|'I'd like to...' talks about what you want.
            M|The teacher asks 'Who wants to go first?' You say:|I'll go.|I go now first.|Me first going.|'I'll go' = I'll do it now.
            F|I work ___ a nurse at a hospital.|as|work as + job.
            F|I'm taking this course ___ I need English for my job.|because;as;since|because + reason.
            F|In my free time, I enjoy ___ badminton.|playing|enjoy + -ing.
            X|I am working as teacher since five years.|I have worked as a teacher for five years.;I've worked as a teacher for five years.;I have been working as a teacher for five years.|Present perfect with 'for'; 'a teacher'.
            A|I'd like to improve my speaking and writing.
            T|Join the sentences with 'because'.|I'm taking this course. I want a better job.|I'm taking this course because I want a better job.|because joins a result and a reason.
            O|Put the introduction in order.|Hi, I'm Neha, and I'm from Pune.;I work as a receptionist at a hotel.;I'm here because I want to speak more confidently with guests.;In my free time, I love reading.|Name, job, reason, personal.
            Q|Hi, I'm Lakshmi. I'm a housewife, and I have two children. I'm learning English because I want to help them with their homework.|Why is Lakshmi learning English?|To help her children with homework|To get a job|To travel|'because I want to help them with their homework'.
            Q|My name's Dev. I'm an engineering student. My dream is to do a master's degree in Germany, so I need to pass an English exam next year.|What is Dev's dream?|A master's degree in Germany|A job in India|To be a teacher|'My dream is to do a master's degree in Germany'.
            D|I'm taking this course because I'd like to improve my speaking.
            W|Write your own introduction for a new class: who you are, what you do, why you're studying and one hobby.|Hi, I'm Arjun, and I'm from Warangal. I work in a bank. I'm taking this course because I want to speak English confidently at work. In my free time, I play cricket.|30
            """),
        A2Situation("teacher-talk", "Talking to a teacher", "Ask about marks, homework and extra help",
            listOf("Could I talk to you for a minute after class? | Asking for time", "I don't understand why I lost marks here. | Asking about marks",
                "What can I do to improve? | Asking for advice", "Could I hand in my homework tomorrow? | Asking for more time",
                "I was absent last week. What did I miss? | Catching up", "Thank you for explaining. | Thanking"),
            """
                Student: Excuse me, ma'am. Could I talk to you for a minute after class?
                Teacher: Of course, Ravi. What is it?
                Student: I don't understand why I lost marks in question three.
                Teacher: Your answer was correct, but you didn't explain your reason. You need to write 'because...'.
                Student: I see. What can I do to improve?
                Teacher: Practise writing one reason for every answer. You're doing well.
                Student: Thank you for explaining.
            """,
            "Teachers like questions that show you want to learn. Instead of 'Why did you give me low marks?', ask 'What can I do to improve?'", """
            M|You want to understand your marks politely. You say:|I don't understand why I lost marks here. Could you explain?|Why you give me low marks?|My marks are wrong.|Ask to understand, not to argue.
            M|You need more time for homework. You say:|Could I hand in my homework tomorrow? I was ill yesterday.|Homework tomorrow, OK?|I didn't do it.|Ask politely and give a reason.
            M|You missed a class. You ask:|I was absent last week. What did I miss?|Last week what?|Tell me everything.|Explain and ask what you missed.
            F|Could I talk to you ___ a minute?|for|for a minute.
            F|What can I do to ___?|improve|improve = get better.
            F|Could I hand ___ my homework on Monday?|in|hand in = give to the teacher.
            X|Can you explain me the answer?|Can you explain the answer to me?;Could you explain the answer to me?|explain something to someone.
            A|What can I do to improve my writing?
            T|Change to a polite request.|Give me more time.|Could I have more time?;Could you give me more time?;Could I have more time, please?|Use Could I/you...?
            O|Put the conversation in order.|Excuse me, sir. Could I ask you something?;Of course. What is it?;I was absent on Monday. What did I miss?;We did chapter five. Here are the notes.|Opener, reply, question, answer.
            Q|You did well in the reading section, but your writing needs more work. Try to write a short paragraph every day.|What does the teacher advise?|Write a short paragraph every day.|Read more books.|Do more grammar exercises.|'Try to write a short paragraph every day.'
            Q|Can I hand in my project on Monday instead of Friday? — Yes, but not later than Monday, OK?|When is the new deadline?|Monday|Friday|Next week|'not later than Monday'.
            D|Could I talk to you for a minute after class?
            W|Write a short email to your teacher: you were absent, give the reason and ask what you missed.|Dear Mrs Iyer, I was absent on Tuesday because I had a fever. Could you tell me what I missed and if there is any homework? Thank you.|20
            """),
        A2Situation("group-project", "Working on a group project", "Share tasks, make suggestions and agree deadlines",
            listOf("Shall we divide the work? | Starting", "I can do the research. | Offering to do a task", "Why don't you make the slides? | Suggesting a task",
                "When should we finish it? | Agreeing a deadline", "Let's meet again on Friday to check. | Planning the next meeting", "I'm not sure that's a good idea. | Disagreeing politely"),
            """
                Anu: OK, shall we divide the work?
                Karthik: Good idea. I can do the research about the topic.
                Anu: Great. Why don't you make the slides, Zara? You're good at design.
                Zara: Sure. But I'll need the research by Wednesday.
                Karthik: No problem. I'll send it on Tuesday night.
                Anu: And I'll write the report. Let's meet again on Friday to check everything.
            """,
            "In group work, offer to do something ('I can...'), suggest ('Why don't you...?') and always agree a date ('by Wednesday').", """
            M|You want to offer to do a task. You say:|I can make the slides.|You make the slides.|Slides are making.|'I can...' offers to do something.
            M|You disagree politely. You say:|I'm not sure that's a good idea. What about...?|No, that's stupid.|You are wrong.|Disagree softly and suggest something else.
            M|You want to agree on a date. You ask:|When should we finish it?|Finish when?|We finish?|Ask clearly about the deadline.
            F|Shall we ___ the work?|divide;share|divide/share the work.
            F|Why ___ you make the slides?|don't|Why don't you...? = suggestion.
            F|I'll send it ___ Tuesday night.|by;on|by = not later than; on + day.
            X|Let's to meet on Friday.|Let's meet on Friday.|Let's + base verb (no 'to').
            A|Let's meet again on Friday to check everything.
            T|Make it a suggestion with 'Why don't you'.|You should do the research.|Why don't you do the research?|Why don't you + verb?
            O|Put the discussion in order.|Shall we divide the work?;Yes. I can do the research.;OK. Then I'll write the report.;Great. Let's finish by Friday.|Suggestion, offer, second offer, deadline.
            Q|I'll interview the shop owners, and Sameer can take the photos. We'll put everything together on Sunday.|What will Sameer do?|Take the photos|Interview the shop owners|Write the report|'Sameer can take the photos'.
            Q|I'm sorry, I can't do my part this week. My grandmother is in hospital. Can someone help?|Why can't she do her part?|Her grandmother is in hospital.|She is on holiday.|She is ill.|'My grandmother is in hospital.'
            D|Why don't you make the slides?
            W|Write a message to your project group: suggest who does each task and give a deadline.|Hi everyone, shall we divide the work? I can do the research, Ravi can make the slides and Zara can write the report. Let's finish everything by Friday.|25
            """),
        A2Situation("job-agency", "Calling about a job advert", "Ask about a job, the hours, pay and how to apply",
            listOf("I'm calling about the job advert in the newspaper. | Starting the call", "Is the position still available? | Checking",
                "What are the working hours? | Asking about hours", "Do I need any experience? | Asking about requirements",
                "How do I apply? | Asking about applying", "Could you spell the email address, please? | Checking details"),
            """
                Receptionist: Good morning, Star Hotel.
                Kavya: Good morning. I'm calling about the receptionist job on your website. Is it still available?
                Receptionist: Yes, it is.
                Kavya: Great. Could you tell me the working hours?
                Receptionist: It's eight hours a day, in shifts. Some nights and weekends.
                Kavya: And do I need any experience?
                Receptionist: One year is preferred, but we give training. Please email your CV to jobs@starhotel.in.
                Kavya: Could you spell that, please?
            """,
            "Prepare your questions before you call. Have a pen ready for names, email addresses and dates. It's fine to ask 'Could you spell that, please?'", """
            M|You start the call. You say:|Good morning. I'm calling about the job advert on your website.|Hello, job?|I want job. Give me.|Say why you are calling.
            M|You didn't catch the email address. You say:|Sorry, could you spell that, please?|What? Again.|I don't know.|Ask politely to spell it.
            M|Which question asks about requirements?|Do I need any experience?|What time do you close?|Where is the hotel?|Requirements = what you need for the job.
            F|Is the position ___ available?|still|still = continuing until now.
            F|Could you tell me the working ___?|hours|working hours = when you work.
            F|Please email your CV ___ jobs@starhotel.in.|to|email something to someone.
            X|I am calling for ask about the job.|I am calling to ask about the job.;I'm calling to ask about the job.;I am calling about the job.|Use 'to' + verb for purpose.
            A|Do I need any experience for this job?
            T|Change to an indirect question starting 'Could you tell me'.|What is the salary?|Could you tell me what the salary is?|In indirect questions, the verb comes after the subject.
            O|Put the call in order.|Good morning. I'm calling about the driver job.;Yes, it's still available.;What are the working hours?;Nine to six, Monday to Saturday.|Reason, reply, question, answer.
            Q|The job is part-time, twenty hours a week, mostly evenings. The pay is twelve thousand a month.|How many hours a week is the job?|Twenty|Twelve|Forty|'twenty hours a week'.
            Q|To apply, fill in the form on our website and attach a photo. The last date is the thirtieth of June.|What is the last date to apply?|30th June|13th June|30th July|'The last date is the thirtieth of June.'
            D|Is the position still available?
            W|Write three questions you would ask when calling about a job advert.|Is the job still available? What are the working hours? Do I need any experience?|12
            """),
    )
}
