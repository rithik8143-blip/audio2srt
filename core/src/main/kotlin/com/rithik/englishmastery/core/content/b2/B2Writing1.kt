package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Write

/** B2 writing 1–10: professional correspondence. */
internal object B2Writing1 {
    val all = listOf(
        A2Write("motivation-letter", "A motivation letter for a master's programme", "Explain your motivation, experience and goals persuasively", """
            Dear Admissions Committee,
            I am writing to apply for the MSc in Public Health at your university, a programme I have followed closely since attending a lecture by Professor Mehta in 2023.
            My interest in public health grew from practical experience. After completing my degree in biology, I spent two years working with a non-governmental organisation in rural Odisha, where I helped design a campaign to reduce waterborne diseases. Seeing how simple measures, such as clean storage containers, cut illness rates by almost a third convinced me that prevention is often more powerful than treatment.
            However, I also became aware of the limits of my knowledge. I lacked the statistical skills to evaluate our results rigorously, and I want to develop them. Your programme's emphasis on epidemiology and fieldwork makes it ideally suited to my goals.
            In the long term, I intend to return to India to work on community health programmes, ideally in partnership with local governments.
            Thank you for considering my application. I would welcome the opportunity to discuss it further.
            Yours faithfully,
            Ananya Das
        """, listOf("1. Opening: the programme and how you know about it", "2. The experience that sparked your interest, with a concrete result", "3. What you still need to learn, and why this programme fits",
            "4. Your long-term goal", "5. Polite, confident closing"),
            listOf("A programme I have followed closely since…", "My interest in … grew from…", "This convinced me that…", "I became aware of the limits of my…", "… makes it ideally suited to my goals.", "In the long term, I intend to…"), """
            M|Which sentence best shows genuine motivation?|Working on a sanitation campaign showed me how much prevention can achieve.|I have always loved helping people.|Your university is very famous.|Specific experience is convincing.
            M|Why mention what you still need to learn?|It shows self-awareness and explains why you need the programme.|It shows weakness, so you should avoid it.|It makes the letter longer.|Gaps justify the application.
            F|Your programme's emphasis on fieldwork makes it ideally ___ to my goals.|suited|'suited to' = appropriate for.
            F|My interest in economics ___ from my work in a microfinance bank.|grew;developed;came|Explaining the origin of interest.
            X|I am applying to this programme because is very good.|I am applying to this programme because it is excellent.;I am applying to this programme because it has an excellent reputation.|A clause needs a subject.
            O|Put the letter in order.|State which programme you are applying for.;Describe the experience that motivated you.;Explain what you need to learn and why this programme fits.;Describe your long-term goal.;Thank the committee and close.|Purpose, motivation, fit, goal, close.
            P|Write the paragraph of a motivation letter that explains how a specific experience sparked your interest in your chosen field.|My interest in environmental engineering grew from a summer internship with my city's water department. I was asked to survey households about water shortages, and I was shocked to find that some families spent three hours a day collecting water. This experience convinced me that engineering solutions must start from people's real needs, and it made me determined to specialise in water management.|50
            P|Write the final paragraph of a motivation letter describing your long-term goals and closing politely.|In the long term, I intend to work for an international development agency, designing affordable housing for growing cities in South Asia. Your programme would give me both the technical skills and the professional network to achieve this. Thank you for considering my application; I would welcome the opportunity to discuss it further.|40
            """),
        A2Write("escalation-letter", "Escalating a complaint to senior management", "Write firmly to a company director after an unresolved complaint", """
            Dear Mr Kapoor,
            I am writing to you as Head of Customer Services because my complaint about an incorrect insurance payout has not been resolved after nine weeks, despite repeated contact with your team.
            On 3 April, my car was damaged in a flood, and I submitted a claim the following day with all the required documents. On 14 May, I received a payment of 18,000 rupees, whereas the repair garage's invoice, which your own assessor approved, was for 46,000 rupees.
            Since then, I have called your helpline six times and sent four emails (reference CL-29481). On each occasion, I was assured that the matter would be reviewed within five working days. No review has taken place, and I have received no explanation for the difference.
            I would therefore ask you to arrange payment of the remaining 28,000 rupees within fourteen days and to provide a written explanation of the delay.
            Should this not be possible, I will refer the matter to the Insurance Ombudsman. I would much prefer, however, to resolve it directly with you.
            Yours sincerely,
            Farhan Qureshi
        """, listOf("1. Why you are writing to this person and how long the problem has lasted", "2. The facts: dates, amounts, references", "3. What you have already done and the company's failures",
            "4. Your specific request and deadline", "5. Next step if unresolved, stated calmly"),
            listOf("I am writing to you as… because…", "despite repeated contact with…", "On each occasion, I was assured that…", "I would therefore ask you to…", "Should this not be possible, I will…", "I would much prefer, however, to…"), """
            M|Why mention exact dates, amounts and references?|They make the complaint precise and hard to ignore.|They make the letter look longer.|Senior managers like numbers.|Precision gives authority.
            M|Which sentence states the next step firmly but politely?|Should this not be resolved, I will refer the matter to the Ombudsman.|If you don't pay, you'll be sorry.|I'll tell everyone online how bad you are.|Firm, measured language.
            F|I was ___ that the matter would be reviewed within five days.|assured;told;promised|Reporting past promises.
            F|___ this not be possible, I will contact the regulator.|Should|Inverted conditional: 'Should this not be…' = If this is not…
            X|Despite of my calls, nobody has replied.|Despite my calls, nobody has replied.;In spite of my calls, nobody has replied.|'despite' has no 'of'.
            O|Put the escalation letter in order.|Explain why you are writing to this person.;Give the facts of the original problem.;Describe what you have already tried.;State your request and deadline.;Explain the next step if it is not resolved.|Who, what, history, request, consequence.
            P|Write the paragraph of an escalation letter that describes what you have already done to resolve the problem and how the company failed to respond.|Since then, I have contacted your customer service team on five separate occasions, by phone and by email (reference 77341). Each time, I was promised a call back within forty-eight hours, but no one has contacted me. I have also visited your branch in person, where I was told that the matter was being handled centrally.|45
            P|Write the closing paragraph of an escalation letter with a clear request, a deadline and a calm statement of what you will do if it is not met.|I would therefore ask you to refund the full amount of 12,500 rupees within ten working days. Should this not be possible, I will take the matter to the consumer court. I would much prefer, however, to resolve it directly with you, and I look forward to your reply.|40
            """),
        A2Write("supplier-enquiry", "A detailed business enquiry", "Request information from a supplier with precise questions", """
            Dear Ms Wong,
            I am the purchasing manager at GreenLeaf Cafés, a chain of eleven cafés in western India. We are looking for a new supplier of compostable cups, and your company was recommended to us by Bluebird Bakeries.
            I would be grateful if you could provide information on the following points:
            First, could you confirm whether your cups are certified as home-compostable, and if so, by which organisation? Several of our customers have asked about this.
            Secondly, we would require approximately 40,000 cups per month. Could you send us your prices for this quantity, and let us know whether discounts are available for annual contracts?
            Thirdly, what are your usual delivery times to Mumbai and Pune, and is there a minimum order?
            Finally, we would like to test the product before committing. Would it be possible to send us a sample of each size?
            We hope to choose a supplier by the end of next month, so I would appreciate a reply by 15 August.
            Yours sincerely,
            Rohan Mehta
        """, listOf("1. Who you are and why you are writing", "2. How you heard about them (if relevant)", "3. Your questions, organised clearly (first, secondly, finally)",
            "4. Your timescale and a reply deadline", "5. Formal closing"),
            listOf("I am … at …, a …", "… was recommended to us by…", "I would be grateful if you could provide information on…", "Could you confirm whether…?", "Would it be possible to…?", "I would appreciate a reply by…"), """
            M|How should you organise several questions in an enquiry?|In separate, clearly signposted points|In one long paragraph|By repeating 'tell me' each time|Clear organisation helps the reader answer.
            M|Why explain who you are and your company's size?|It helps the supplier give relevant prices and information.|It is just polite tradition.|It isn't necessary.|Context gets better answers.
            F|I would be grateful ___ you could send us a price list.|if|'I would be grateful if…'.
            F|Could you ___ whether delivery is included?|confirm|Formal request for certainty.
            X|Could you tell me what is the minimum order?|Could you tell me what the minimum order is?|Indirect questions use statement word order.
            O|Put the enquiry in order.|Introduce yourself and your company.;Explain what you are looking for.;Ask your questions one by one.;Give your timescale and a reply deadline.;Close formally.|Context, need, questions, timing, close.
            P|Write the opening paragraph of a business enquiry introducing yourself, your organisation and the purpose of your email.|I am the events coordinator at Sunrise Language School, which has around six hundred students in Bengaluru. We are planning our annual conference in November and are looking for a venue for about two hundred people. Your hotel was recommended to us by a colleague at another school.|40
            P|Write three clear questions you would ask a supplier of office furniture, using formal indirect question forms.|First, could you confirm whether your desks can be adjusted for standing? Secondly, I would be grateful if you could let me know your price for fifty desks, including delivery. Finally, would it be possible to visit your showroom before we place an order?|35
            """),
        A2Write("reference-letter", "Writing a reference for a colleague", "Recommend someone with specific, credible evidence", """
            To whom it may concern,
            I am pleased to recommend Ms Kavita Rao, who worked under my supervision as a project coordinator at Horizon Engineering from March 2021 to June 2024.
            Kavita was responsible for coordinating schedules between our design team and four external contractors on a large hospital project. This was a demanding role, requiring both organisational skill and diplomacy. She introduced a shared weekly planning system that reduced delays by approximately twenty per cent, and contractors regularly commented on her clarity and reliability.
            What distinguishes Kavita, in my view, is her calmness under pressure. When a key supplier went bankrupt three weeks before a deadline, she identified an alternative within two days and kept the project on schedule.
            If I were to mention an area for development, it would be that she sometimes takes on too much herself rather than delegating; however, she has been actively working on this.
            I have no hesitation in recommending her for a senior coordination role. Please feel free to contact me if you require any further information.
            Yours faithfully,
            Suresh Nair, Project Director
        """, listOf("1. Who you are recommending, your relationship and the dates", "2. Their main responsibilities", "3. Specific achievements with evidence",
            "4. What makes them stand out", "5. (Optional) A balanced note on development", "6. A clear final recommendation"),
            listOf("I am pleased to recommend…", "… worked under my supervision as…", "… was responsible for…", "What distinguishes … is…", "I have no hesitation in recommending…", "Please feel free to contact me if…"), """
            M|What makes a reference letter credible?|Specific examples and measurable achievements|General praise like 'she is amazing'|A very short letter|Evidence is credible.
            M|Why might a writer include a small area for development?|It makes the reference sound balanced and honest.|It's required by law.|To stop the person getting the job.|Balance increases trust.
            F|I have no ___ in recommending him for this position.|hesitation|'no hesitation in recommending'.
            F|She worked under my ___ for three years.|supervision|Describing the relationship.
            X|He is responsible of managing a team of ten.|He is responsible for managing a team of ten.|'responsible for'.
            O|Put the reference in order.|State who you are recommending and your relationship.;Describe their responsibilities.;Give specific achievements.;Explain what makes them stand out.;Give a clear recommendation.|Relationship, role, evidence, distinction, recommendation.
            P|Write a paragraph of a reference letter describing a specific achievement of someone you have worked or studied with.|During his final year, Rahul led a team of five students in designing a low-cost water filter for a local village. He organised the research, managed the budget and presented the results to the district council, which later funded a pilot in thirty homes. His leadership and persistence were outstanding throughout.|43
            P|Write the closing paragraph of a reference letter, including a clear recommendation and an offer to provide more information.|I have no hesitation in recommending Ms Iyer for a teaching position at your school. She would be an asset to any team. Please feel free to contact me at the email address above if you require any further information.|30
            """),
        A2Write("meeting-follow-up", "A follow-up email after a meeting", "Summarise decisions and confirm actions clearly", """
            Subject: Summary and next steps – Website redesign meeting, 12 March
            Dear all,
            Thank you for your contributions at yesterday's meeting. I'm writing to summarise what we agreed, so that we all have the same record.
            Decisions
            We agreed to postpone the launch from April to the end of May, to allow more time for user testing. We also decided to keep the current colour scheme, although the logo will be updated.
            Actions
            Priya will contact the design agency to confirm the revised timeline by Friday.
            Arjun will organise two user-testing sessions with existing customers before 5 April.
            I will update the budget and circulate it by Wednesday.
            Open questions
            We still need to decide whether to include an online booking feature. I suggest we discuss this at our next meeting on 26 March, once Arjun has the testing results.
            If I have misunderstood or left out anything, please let me know by the end of the week.
            Best regards,
            Meera
        """, listOf("1. Subject line with topic and date", "2. Thanks and purpose of the email", "3. Decisions made", "4. Actions: who, what, by when",
            "5. Open questions and next meeting", "6. Invitation to correct anything"),
            listOf("I'm writing to summarise what we agreed.", "We agreed to…, to allow…", "… will … by…", "We still need to decide whether…", "I suggest we discuss this at…", "If I have misunderstood or left out anything, please let me know."), """
            M|Why should each action include a name and a deadline?|So everyone knows who is responsible and when it's due.|To make the email longer.|Because managers like names.|Clarity prevents tasks being forgotten.
            M|Why invite people to correct the summary?|It ensures everyone agrees with the record.|It shows you're unsure.|It's just polite.|Shared understanding.
            F|We agreed to postpone the launch, to allow more ___ for testing.|time|Giving the reason.
            F|Arjun will send the report ___ Friday.|by|'by' = no later than.
            X|We have decided in the meeting to delay the launch.|We decided at the meeting to delay the launch.|Past simple with a finished event; 'at the meeting'.
            O|Put the follow-up email in order.|Thank people and state the purpose.;List the decisions.;List actions with names and deadlines.;Mention open questions and the next meeting.;Invite corrections.|Purpose, decisions, actions, open points, check.
            P|Write the 'Actions' section of a follow-up email after a meeting about organising a staff training day. Include at least three actions with names and deadlines.|Ravi will book the conference room for 18 June by Monday. Sunita will contact two external trainers and send their proposals to the team by 30 May. I will prepare a short survey to find out which topics staff want to cover, and circulate it by Friday.|39
            P|Write the opening and closing of a follow-up email after a client meeting, thanking them and inviting corrections.|Dear Ms Rao, thank you for meeting us yesterday; it was very helpful to hear your priorities for the new system. I'm writing to summarise what we agreed so that we have a shared record. If I have misunderstood or left out anything, please let me know by Friday, and I will update the plan accordingly.|45
            """),
        A2Write("business-proposal-email", "Proposing an idea to your manager", "Make a short, persuasive case for change", """
            Subject: Proposal – Monthly "open office hours" for customers
            Hi Rakesh,
            I'd like to propose a small change that I think could improve customer satisfaction significantly.
            At the moment, customers who have questions about our software can only contact us by email, and our average response time is two days. In the last survey, 38% of customers said slow answers were their biggest frustration.
            I suggest we hold a one-hour online "open office hours" session on the first Tuesday of every month, where any customer can join and ask questions live. Two members of the support team would host it.
            The benefits would be threefold. Customers would get immediate answers, we would see common problems more quickly, and fewer repeated emails would reduce pressure on the team.
            The cost would be minimal: two people's time for one hour a month, using the video software we already pay for.
            Could we try this for three months and then review the results? I'd be happy to organise the first session.
            Best,
            Lata
        """, listOf("1. Subject line naming the proposal", "2. One-sentence summary of what you propose", "3. The problem, with evidence", "4. Your solution, described specifically",
            "5. The benefits and the cost", "6. A low-risk next step (trial)"),
            listOf("I'd like to propose…", "At the moment, …", "I suggest we…", "The benefits would be threefold.", "The cost would be minimal: …", "Could we try this for … and then review…?"), """
            M|What should come first in a proposal email?|A brief summary of what you're proposing|A long description of the company's history|A complaint about the current system|Lead with the idea.
            M|Why include evidence of the problem?|It shows the proposal solves a real, measurable issue.|It fills space.|Managers don't read it anyway.|Evidence persuades.
            F|The benefits would be ___: lower costs, faster service and happier staff.|threefold|'threefold' = in three ways.
            F|I'd like to ___ a small change to our process.|propose;suggest|Introducing a proposal.
            X|I suggest that we should to hold a monthly session.|I suggest that we hold a monthly session.;I suggest holding a monthly session.|'suggest that we + base form' or 'suggest + -ing'.
            O|Put the proposal email in order.|Summarise what you propose.;Describe the current problem with evidence.;Explain your solution.;Describe benefits and cost.;Suggest a trial.|Idea, problem, solution, value, action.
            P|Write a short proposal paragraph suggesting one change at your workplace, school or community. Explain the problem and your solution.|At the moment, our team spends around three hours a week searching for files in different folders. I suggest we create one shared folder with a clear naming system and spend one afternoon moving existing files into it. This would save time and reduce the risk of using outdated documents.|40
            P|Write a paragraph describing the benefits and cost of a proposal, ending with a suggestion to trial it.|The benefits would be clear: staff would spend less time travelling, and we would reduce our carbon footprint. The cost would be minimal, as we already have video-conferencing software. Could we try holding all internal meetings online for one month and then review the results?|38
            """),
        A2Write("resignation-letter", "A professional resignation letter", "Resign politely, clearly and constructively", """
            Dear Ms Iyer,
            Please accept this letter as formal notice of my resignation from my position as Marketing Executive. In line with my contract, my last working day will be 31 July, one month from today.
            I have accepted a role that will allow me to specialise in digital strategy, an area I have been keen to develop for some time. This was not an easy decision, as I have greatly enjoyed my four years here.
            I am particularly grateful for the opportunities you have given me, especially the chance to lead the festival campaign last year, which taught me a great deal about managing a team and a budget.
            Over the coming month, I will do everything I can to ensure a smooth handover. I will prepare detailed notes on my current projects, and I would be happy to help train my replacement.
            Thank you once again for your support and guidance. I hope we will stay in touch.
            Yours sincerely,
            Nikhil Shah
        """, listOf("1. Formal statement of resignation and last working day", "2. Brief, positive reason (optional)", "3. Gratitude, with a specific example",
            "4. Commitment to a smooth handover", "5. Warm, professional closing"),
            listOf("Please accept this letter as formal notice of my resignation from…", "In line with my contract, my last working day will be…", "This was not an easy decision, as…",
                "I am particularly grateful for…", "I will do everything I can to ensure a smooth handover.", "I hope we will stay in touch."), """
            M|What must a resignation letter state clearly?|That you are resigning and your last working day|All your complaints about the company|Your new salary|Clarity is essential.
            M|Why offer to help with the handover?|It leaves a positive impression and protects your reputation.|It's legally required.|To get a higher salary.|Professionalism matters.
            F|Please ___ this letter as formal notice of my resignation.|accept|Standard opening.
            F|In ___ with my contract, I am giving one month's notice.|line|'in line with' = according to.
            X|My last working day will be in 31 July.|My last working day will be 31 July.;My last working day will be on 31 July.|No 'in' before a date.
            O|Put the resignation letter in order.|State that you are resigning and give your last day.;Give a brief, positive reason.;Express specific gratitude.;Offer to help with the handover.;Close warmly.|Notice, reason, thanks, handover, close.
            P|Write the paragraph of a resignation letter expressing gratitude, with one specific example of something you learned.|I am very grateful for everything I have learned during my three years at Sunrise Hotels. In particular, the opportunity to manage the front desk during the busy festival season gave me confidence in leading a team and handling difficult situations calmly. I will always value the support I received from you and my colleagues.|45
            P|Write the paragraph of a resignation letter describing how you will help with the handover.|Over the next four weeks, I will make sure that all my current projects are up to date and fully documented. I will prepare a handover file for each client and would be happy to spend time training my replacement, so that the transition is as smooth as possible.|40
            """),
        A2Write("declining-offer", "Declining a job offer graciously", "Say no while keeping the door open", """
            Dear Mr Banerjee,
            Thank you very much for offering me the position of Senior Analyst at Delta Consulting, and for the time you and your team spent with me during the interview process.
            After careful consideration, I have decided to decline the offer. This was a difficult decision, as I was impressed by the team and the projects you described. However, I have accepted another position that is closer to my family, which is particularly important to me at the moment.
            I very much enjoyed our conversations, especially the discussion about your work with renewable energy companies, and I hope our paths will cross again in the future.
            Thank you once again for your generous offer and for your understanding. I wish you and your team every success.
            Yours sincerely,
            Riya Menon
        """, listOf("1. Thank them for the offer and their time", "2. State clearly that you are declining", "3. A brief, honest reason (optional)",
            "4. Something positive about the company or process", "5. Leave the door open and close warmly"),
            listOf("Thank you very much for offering me…", "After careful consideration, I have decided to decline…", "This was a difficult decision, as…", "I very much enjoyed…",
                "I hope our paths will cross again.", "I wish you and your team every success."), """
            M|What should a letter declining an offer always do?|Thank them and state the decision clearly|Explain in detail why their offer was worse|Apologise many times|Grateful and clear.
            M|Why say 'I hope our paths will cross again'?|It keeps a positive professional relationship for the future.|It means you may accept later.|It's a formal requirement.|Keep doors open.
            F|After careful ___, I have decided to decline the offer.|consideration|Formal phrase.
            F|I hope our ___ will cross again.|paths|'paths cross' = meet again.
            X|I have decided to not accept your offer.|I have decided not to accept your offer.|'decide not to do' – 'not' before 'to'.
            O|Put the letter in order.|Thank them for the offer.;State that you are declining.;Give a brief reason.;Say something positive about them.;Leave the door open and close.|Thanks, decision, reason, positive, future.
            P|Write a short email declining a job offer. Thank the employer, give a brief reason and keep the relationship positive.|Dear Ms Shah, thank you very much for offering me the role of Content Editor. After careful consideration, I have decided to decline, as I have accepted a position that allows me to work closer to home. I really enjoyed meeting your team and learning about your magazine's plans. I hope our paths will cross again, and I wish you every success.|50
            P|Write the paragraph that states the decision and gives a reason when declining an invitation to join a project.|After careful consideration, I have decided not to join the project at this stage. My current workload means I would not be able to give it the attention it deserves, and I would not want to let the team down.|34
            """),
        A2Write("funding-request", "Requesting funding", "Persuade an organisation to support a project", """
            Dear Members of the Community Grants Committee,
            I am writing on behalf of the Lakeview Residents' Association to request a grant of 2,50,000 rupees to create a reading room and homework club for children in our neighbourhood.
            Over 300 children live within a kilometre of the lake, and most attend government schools where libraries are small or closed. A survey we carried out in January found that 70% of families do not have a quiet space at home for children to study.
            We have secured a free room in the community hall and fourteen trained volunteers who are willing to supervise sessions four evenings a week. The grant would cover books, furniture, two laptops and a part-time coordinator for the first year.
            We will measure success by attendance, by reading assessments carried out in partnership with the local school and by feedback from parents. We will report to the Committee every six months.
            We believe this project will make a lasting difference to children's opportunities, and we would be glad to provide any further information or to welcome you to visit the room.
            Yours faithfully,
            Shalini Rao, Secretary
        """, listOf("1. Who you represent and the amount requested", "2. The need, with evidence", "3. What you already have and what the money will pay for",
            "4. How you will measure and report success", "5. A confident closing and offer of more information"),
            listOf("I am writing on behalf of … to request…", "A survey we carried out found that…", "We have secured…", "The grant would cover…", "We will measure success by…", "We believe this project will make a lasting difference to…"), """
            M|What makes a funding request persuasive?|Evidence of need, a clear budget and a plan to measure success|Emotional language only|A very large amount|Funders want impact and accountability.
            M|Why mention resources you already have?|It shows commitment and that the money will go further.|It shows you don't need money.|It's not relevant.|Existing resources reassure funders.
            F|I am writing on ___ of the Parents' Association.|behalf|'on behalf of'.
            F|The grant would ___ the cost of books and furniture.|cover|'cover the cost of'.
            X|We will measure the success with the attendance.|We will measure success by attendance.;We will measure success through attendance.|'measure success by/through'; no articles here.
            O|Put the funding request in order.|State who you are and what you are requesting.;Explain the need with evidence.;Describe what you have and what the grant will fund.;Explain how you will measure success.;Close confidently.|Request, need, plan, evaluation, close.
            P|Write a paragraph explaining the need for a project you would like funded, using at least one piece of evidence.|Many elderly residents in our area live alone and rarely leave their homes. In a survey of sixty households last month, half said they had not spoken to anyone outside their family for over a week. A weekly lunch club would give them a reason to go out, meet others and receive a healthy meal.|45
            P|Write a paragraph explaining how you would measure the success of a funded project and report on it.|We will measure success in three ways: by recording weekly attendance, by asking participants to complete a short wellbeing questionnaire at the start and after six months, and by collecting feedback from volunteers. We will send a written report to the foundation every six months.|38
            """),
        A2Write("customer-response", "Responding to a customer complaint", "Apologise, explain and offer a fair solution in writing", """
            Dear Mr Thomas,
            Thank you for your email of 8 June regarding your recent stay at our hotel. I was very sorry to read about your experience, and I apologise sincerely for the inconvenience you were caused.
            I have looked into the matter with our front office and maintenance teams. You are right that the air conditioning in your room was not repaired despite your three requests. This was caused by a breakdown in communication between our night and day shifts, and it should not have happened.
            We have since introduced a new system so that every maintenance request is recorded centrally and followed up within two hours.
            As a gesture of goodwill, I would like to refund the cost of two of your four nights, and I would also be delighted to offer you a complimentary stay at any of our hotels within the next year.
            Thank you for taking the time to share your feedback, which has helped us improve our service. I hope we will have the opportunity to welcome you again.
            Yours sincerely,
            Aarti Menon, General Manager
        """, listOf("1. Thank the customer and apologise", "2. Show you have investigated; accept what was wrong", "3. Explain the cause briefly (without excuses)",
            "4. Describe what you have changed", "5. Offer a solution or compensation", "6. Close positively"),
            listOf("Thank you for your email regarding…", "I apologise sincerely for…", "I have looked into the matter with…", "You are right that…", "We have since introduced…", "As a gesture of goodwill, …"), """
            M|Why should a reply to a complaint explain what has changed?|It reassures the customer that the problem won't happen again.|It makes the company look busy.|It isn't necessary.|Show improvement.
            M|Which sentence accepts responsibility?|You are right that the room was not cleaned properly, and this should not have happened.|We are very busy, so mistakes happen.|Other guests didn't complain.|Accept, don't excuse.
            F|As a ___ of goodwill, we would like to offer you a refund.|gesture|'gesture of goodwill'.
            F|I have ___ into the matter with our team.|looked|'look into' = investigate.
            X|We apologise for the inconvenient.|We apologise for the inconvenience.|'inconvenience' is the noun.
            O|Put the reply in order.|Thank the customer and apologise.;Show you have investigated.;Explain the cause.;Describe improvements.;Offer compensation and close positively.|Apologise, investigate, explain, improve, compensate.
            P|Write a paragraph replying to a customer whose online order arrived two weeks late. Accept responsibility and explain briefly what went wrong.|I have looked into your order with our warehouse team, and you are right that it was dispatched twelve days later than promised. This was due to an error in our stock system, which showed the item as available when it was not. We should have informed you immediately, and I apologise for not doing so.|45
            P|Write the paragraph of a reply to a complaint offering compensation and closing positively.|As a gesture of goodwill, we have refunded the delivery charge and added a voucher for 500 rupees to your account. Thank you for taking the time to share your feedback, which has helped us improve our process. I hope you will give us the opportunity to serve you again.|40
            """),
    )
}
