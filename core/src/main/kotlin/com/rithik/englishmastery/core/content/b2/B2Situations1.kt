package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 1–10: leading and managing at work. */
internal object B2Situations1 {
    val all = listOf(
        A2Situation("chairing-meeting", "Chairing a meeting", "Keep a meeting focused, include everyone and reach decisions",
            listOf("Let's make a start, shall we? | Opening the meeting", "I'd like to hear from those who haven't spoken yet. | Including quieter people",
                "I'm conscious of the time, so let's move on. | Keeping to time", "Can we park that and come back to it at the end? | Postponing a side issue",
                "So, if I've understood correctly, we're agreed that… | Summarising a decision", "Who's going to take ownership of that? | Assigning actions"),
            """
                Kavya: Right, let's make a start, shall we? We've got three items and forty minutes.
                Rohit: Before we begin, can I raise something about the office move?
                Kavya: That's important, but it isn't on today's agenda. Can we park it and come back to it at the end if there's time?
                Rohit: Sure.
                Kavya: First item: the training budget. Meera, you haven't said much yet. What's your view?
                Meera: I think we should spend more on online courses; they're cheaper and more flexible.
                Kavya: Thanks. So, if I've understood correctly, we're agreed on moving half the budget to online courses. Who's going to take ownership of that?
                Rohit: I'll draft a proposal by Friday.
            """,
            "A good chair is neutral, keeps to the agenda and makes sure every decision has an owner and a deadline. Summarise often: it prevents misunderstandings and stops the discussion going round in circles.", """
            M|Two people keep arguing about a detail. What should the chair say?|This is clearly important. Could you two discuss it after the meeting and report back?|Stop arguing, both of you.|Let's just vote now without discussing it.|Redirect the detail to a smaller group without dismissing it.
            M|Someone raises an issue that isn't on the agenda. What's the best response?|Can we park that and come back to it at the end?|That's not relevant.|Let's discuss it now instead.|'Park' it politely to protect the agenda.
            M|The meeting is running late. Which phrase keeps it on track?|I'm conscious of the time, so let's move on to the last item.|We're going to be here all night.|Hurry up, everyone.|Mention time neutrally and move on.
            F|I'd like to ___ from those who haven't spoken yet.|hear|'hear from' someone = listen to their view.
            F|Who's going to take ___ of that action?|ownership|'take ownership of' = be responsible for.
            F|So, if I've ___ correctly, we're agreed on the new schedule.|understood|A summarising phrase.
            X|Let's discuss about the budget first.|Let's discuss the budget first.|'Discuss' takes a direct object, without 'about'.
            A|Before we close, let's recap the actions and the deadlines.
            T|Make the instruction more diplomatic.|Be quiet, Amit. Let Sara talk.|Amit, could we just let Sara finish her point?;Amit, could we let Sara finish first?|A chair redirects people politely.
            O|Put the meeting stages in order.|Welcome everyone and state the purpose.;Go through the agenda items one by one.;Summarise decisions and agree actions.;Confirm the date of the next meeting.|Open, discuss, decide, close.
            Q|Okay, thanks, everyone. To recap: Priya will contact the suppliers, Arun will update the budget, and we'll review progress on the fifteenth. Have I missed anything?|What is the chair doing?|Summarising actions and checking nothing is missing|Opening the meeting|Asking for new ideas|'To recap… Have I missed anything?'
            Q|I can see we're not going to agree on this today. Let's each gather some data and revisit it next week, rather than make a rushed decision.|How does the chair handle the disagreement?|Postpones the decision until more data is available|Forces a vote immediately|Ignores the disagreement|'gather some data and revisit it next week'.
            D|I'm conscious of the time, so let's move on to the next item.
            W|You are chairing a meeting where one colleague dominates and another says nothing. Write what you would say to manage the situation politely.|Thanks, Raj, those are really useful points. I'd like to make sure we hear from everyone, though. Anita, you've worked closely with the clients on this. What's your view? Raj, let's come back to your second point once Anita has had a chance to speak.|38
            """),
        A2Situation("delegating-tasks", "Delegating tasks", "Hand over work clearly and check understanding",
            listOf("I'd like you to take the lead on this. | Delegating responsibility", "The key thing to bear in mind is… | Highlighting priorities",
                "How does that fit in with your current workload? | Checking capacity", "Let me know if you hit any obstacles. | Offering support",
                "Just to make sure we're on the same page, could you tell me how you'll approach it? | Checking understanding", "I trust your judgement on the details. | Giving autonomy"),
            """
                Manager: Siddharth, I'd like you to take the lead on the client survey this month.
                Siddharth: Sure. What exactly do you need?
                Manager: The key thing to bear in mind is that the results must be ready for the board meeting on the twentieth. How does that fit in with your current workload?
                Siddharth: It's tight, but if Neha can handle the weekly reports, I can manage.
                Manager: Good idea. I'll speak to her. Just to make sure we're on the same page, could you tell me how you'll approach it?
                Siddharth: I'll design the questions this week, send the survey on Monday and analyse the results the following week.
                Manager: Perfect. I trust your judgement on the details. Let me know if you hit any obstacles.
            """,
            "Effective delegation means explaining the goal and the deadline, checking the person has time, giving them freedom over how to do it and making it easy for them to ask for help. Asking them to explain their plan back is more reliable than asking 'Is that clear?'", """
            M|Which is the best way to check that someone has understood a task?|Could you walk me through how you'll approach it?|Is that clear?|You understand, right?|An explanation back shows real understanding.
            M|Your colleague already has a heavy workload. What should you ask?|How does this fit in with what you're already doing?|Can you just work harder?|Why are you always so busy?|Check capacity before adding work.
            M|Which phrase gives someone freedom to decide how to do the work?|I trust your judgement on the details.|Do exactly what I tell you.|Check every step with me first.|Trust encourages ownership.
            F|I'd like you to take the ___ on the new project.|lead|'take the lead' = be in charge.
            F|Let me know if you ___ any obstacles.|hit;face;encounter|'hit an obstacle' = meet a problem.
            F|Just to make sure we're on the same ___, let's review the plan.|page|'on the same page' = in agreement.
            X|I want that you finish it by Friday.|I'd like you to finish it by Friday.;I want you to finish it by Friday.|'want/would like' + object + to-infinitive.
            A|The main priority is accuracy rather than speed.
            T|Make the instruction clearer by adding a deadline and a reason.|Can you do the report?|Could you prepare the sales report by Thursday? The director needs it for Friday's meeting.;Could you finish the report by Thursday, please? The director needs it for her meeting on Friday.|Give what, when and why.
            O|Put the steps of delegating in order.|Explain the goal and why it matters.;Agree the deadline and check workload.;Let the person explain their plan.;Arrange how you'll keep in touch.|Goal, timing, understanding, follow-up.
            Q|I'll be honest, I've got the audit and two client visits this month. If I take on the survey as well, something's going to slip.|What is the employee saying?|He doesn't have enough capacity for the new task.|He refuses to do any work.|He wants a promotion.|'something's going to slip'.
            Q|Fair enough. Let's move the client visits to Arjun, then. Would that free you up enough to lead the survey?|How does the manager respond?|Reassigns some work to free up time|Insists he does everything|Cancels the survey|'move the client visits to Arjun'.
            D|Just to make sure we're on the same page, could you summarise the plan?
            W|Write a short message delegating a task to a colleague. Include the goal, the deadline, why it matters and an offer of support.|Hi Leela, I'd like you to take the lead on organising the client workshop on the twelfth. It's important because it's our chance to show them the new service. Could you book the venue and send invitations by Friday? I trust your judgement on the details, but let me know if you hit any obstacles.|46
            """),
        A2Situation("bad-news-team", "Delivering bad news to a team", "Announce a difficult decision honestly and with empathy",
            listOf("I'm afraid I have some difficult news to share. | Preparing people", "I want to be as transparent as I can. | Committing to honesty",
                "I know this will come as a disappointment. | Acknowledging feelings", "What I can tell you is… | Giving what information you can",
                "I don't have all the answers yet, but… | Admitting uncertainty", "My door is always open if you want to talk. | Offering support"),
            """
                Manager: Thank you all for coming. I'm afraid I have some difficult news to share. The company has decided not to go ahead with the Pune office.
                Rina: Does that mean our jobs are at risk?
                Manager: I want to be as transparent as I can. Nobody in this team will lose their job. What I can tell you is that the project you've been working on will be paused.
                Arun: After eight months of work? That's really frustrating.
                Manager: I know this will come as a disappointment, and you have every right to feel that way. Your work wasn't wasted; much of it will be used in the new plan.
                Rina: When will we know what we're doing next?
                Manager: I don't have all the answers yet, but I'll update you by Friday. My door is always open if you want to talk.
            """,
            "When delivering bad news, say it clearly near the start, don't hide behind vague language, acknowledge people's feelings and tell them what will happen next. Never promise what you can't guarantee.", """
            M|What is the best way to start delivering bad news?|I'm afraid I have some difficult news to share.|Great news, everyone! Well, sort of.|You've probably already heard the rumours.|Prepare people honestly from the start.
            M|An employee asks something you don't know yet. What should you say?|I don't have the answer yet, but I'll find out and update you by Friday.|Don't worry about that.|Everything will be fine, I promise.|Admit uncertainty and commit to a follow-up.
            M|An employee says, 'This is so unfair!' Which response shows empathy?|I understand why you feel that way. It's a disappointing decision.|It's not my fault.|Calm down, it's only a project.|Acknowledge the feeling first.
            F|I want to be as ___ as I can about what happened.|transparent;open;honest|'Transparent' = open and honest.
            F|I know this will come as a ___ to many of you.|disappointment;shock|'come as a disappointment'.
            F|My door is always ___ if you want to talk.|open|An offer to listen.
            X|I'm afraid that the project has been cancel.|I'm afraid that the project has been cancelled.|Passive: has been + past participle.
            A|You have every right to feel frustrated about this decision.
            T|Make the announcement clearer and less vague.|Due to various factors, certain adjustments to the project timeline may be necessary going forward.|The project will be delayed by three months because our main supplier has gone out of business.;Because our main supplier has closed, the project will be delayed by three months.|Bad news should be clear and specific.
            O|Put the parts of the announcement in order.|Prepare the team that the news is difficult.;State the decision clearly.;Explain the reasons.;Say what happens next and offer support.|Signal, decision, reasons, next steps.
            Q|I won't pretend this is anything other than bad news. The bonuses this year will be much smaller than last year. The reason is simple: our biggest client cut its budget by half.|Why will the bonuses be smaller?|The biggest client cut its budget.|The team performed badly.|The manager decided to keep the money.|'our biggest client cut its budget by half.'
            Q|I know some of you had plans for that money. If anyone is facing real financial difficulty because of this, please come and speak to me privately. We may be able to help.|What does the manager offer?|Private help for anyone in real difficulty|Bigger bonuses next month|A day off|'come and speak to me privately. We may be able to help.'
            D|I don't have all the answers yet, but I'll update you as soon as I can.
            W|You must tell your team that the end-of-year trip has been cancelled because of budget cuts. Write what you would say, being honest and showing empathy.|I'm afraid I have some disappointing news. Because of budget cuts this quarter, the end-of-year team trip has been cancelled. I know many of you were looking forward to it, and I'm sorry. Instead, I'm planning a team dinner in January, and I'd welcome your ideas. If you'd like to talk about it, my door is always open.|49
            """),
        A2Situation("client-pitch", "Pitching to a client", "Present a proposal persuasively and handle objections",
            listOf("What we're proposing is… | Introducing the offer", "The real benefit for you is… | Focusing on the client", "Let me give you an example. | Providing evidence",
                "That's a fair concern. | Acknowledging an objection", "What if we were to…? | Suggesting a solution", "What would you need to see to move forward? | Closing"),
            """
                Riya: Thanks for your time. What we're proposing is a new booking app for your clinics.
                Client: We already have a booking system.
                Riya: That's true. But your patients told us it's hard to use on a phone. The real benefit for you is fewer missed appointments. Let me give you an example: a clinic in Hyderabad reduced no-shows by thirty per cent with our reminders.
                Client: It sounds expensive.
                Riya: That's a fair concern. What if we were to start with a three-month pilot in one clinic? You'd only pay if you saw results.
                Client: That's interesting.
                Riya: What would you need to see to move forward?
                Client: Clear numbers after three months.
            """,
            "A persuasive pitch focuses on the client's problem, not your product. Support claims with examples, treat objections as reasonable and reduce the client's risk. End by agreeing a next step.", """
            M|The client says, 'It's too expensive.' Which response is most effective?|That's a fair concern. What if we started with a smaller pilot?|No, it isn't.|Everything good is expensive.|Acknowledge, then reduce the risk.
            M|Which sentence focuses on the client rather than the product?|You'll save around ten hours of staff time every week.|Our software uses the latest technology.|We're the biggest company in our sector.|Talk about benefits for the client.
            M|How should you close the pitch?|What would you need to see to move forward?|So, will you sign now?|Thanks, bye.|Ask for a clear next step.
            F|What we're ___ is a six-month trial.|proposing;suggesting;offering|Introduce your proposal.
            F|The real ___ for you is lower costs.|benefit;advantage|Focus on what the client gains.
            F|What if we ___ to reduce the price for the first year?|were|'What if we were to…' = a tentative suggestion.
            X|Our product can help you to save the money.|Our product can help you (to) save money.|'Money' here is general, so no article.
            A|Let me give you an example from a similar company.
            T|Change the feature into a benefit for the client.|Our app sends automatic reminders.|Our app sends automatic reminders, so you'll have fewer missed appointments.;Because our app sends automatic reminders, you'll lose fewer appointments.|Connect the feature to a result.
            O|Put the pitch in order.|Describe the client's problem.;Present your solution.;Give evidence it works.;Agree a next step.|Problem, solution, proof, action.
            Q|Honestly, we tried something similar two years ago and it was a disaster. Staff hated it.|What is the client's objection?|A previous similar system failed.|The price is too high.|They have no time.|'we tried something similar… and it was a disaster.'
            Q|I can understand that. Can I ask what went wrong? Often the problem is training, not the system. That's why we include two full days of staff training at no extra cost.|How does the presenter respond?|Asks about the problem and offers free training|Argues that the client is wrong|Ends the meeting|She asks what went wrong and offers training.
            D|That's a fair concern, and I'm glad you raised it.
            W|Write a short pitch (4–5 sentences) for a service of your choice. Describe the client's problem, your solution, one piece of evidence and a next step.|Many small shops lose customers because they don't have a website. We build simple, affordable websites in two weeks. Last year, a bakery we worked with doubled its online orders in three months. We'd be happy to build a free sample page for you. Would next Tuesday suit you for a short demo?|45
            """),
        A2Situation("contract-negotiation", "Negotiating a contract", "Bargain on price and terms while keeping the relationship",
            listOf("We'd be prepared to…, provided that… | Making a conditional offer", "That's not quite what we had in mind. | Rejecting politely",
                "Is there any flexibility on…? | Probing", "If you could…, we could… | Trading concessions", "Let's see if we can find some middle ground. | Seeking compromise",
                "I'll need to run that past my director. | Delaying a decision"),
            """
                Supplier: Our price for five thousand units is eight hundred rupees each.
                Buyer: That's not quite what we had in mind. Is there any flexibility on price?
                Supplier: We could go down to seven fifty, provided that you pay within thirty days.
                Buyer: Thirty days is difficult for us; we usually pay in sixty. If you could keep seven fifty with sixty-day payment, we could commit to a two-year contract.
                Supplier: A two-year contract is attractive. Let's see if we can find some middle ground. Seven fifty, forty-five days, two years?
                Buyer: That sounds reasonable. I'll need to run it past my director, but I think we have a deal.
            """,
            "Good negotiators never give something without getting something back. Use conditional language (if you…, we…; provided that…) to trade concessions, and keep a friendly tone even when you disagree.", """
            M|The supplier offers a price that's too high. What's the best first response?|That's a bit higher than we expected. Is there any flexibility?|That's ridiculous.|Fine, we'll accept it.|Signal disagreement politely and probe.
            M|Which sentence trades a concession?|If you can deliver by March, we can increase the order.|We want a lower price.|Please deliver by March.|Offer something in return.
            M|You need time before agreeing. What can you say?|I'll need to run that past my director before I confirm.|I don't want to decide.|Maybe, maybe not.|Delay politely with a reason.
            F|We'd be prepared to lower the price, ___ that you order at least a thousand units.|provided;providing|'provided that' = only if.
            F|Let's see if we can find some middle ___.|ground|'middle ground' = a compromise.
            F|That's not quite what we had in ___.|mind|A polite rejection.
            X|If you will pay earlier, we will give a discount.|If you pay earlier, we'll give a discount.;If you pay earlier, we will give a discount.|First conditional: present simple after 'if'.
            A|We could agree to that on condition that delivery is free.
            T|Make the rejection more diplomatic.|No. Your price is too high.|I'm afraid that's a little higher than our budget allows.;That's not quite what we had in mind on price, I'm afraid.|Soften with 'I'm afraid' and indirect phrasing.
            O|Put the negotiation in order.|The supplier states a price.;The buyer asks for flexibility.;Both sides trade concessions.;They agree the terms and confirm in writing.|Offer, probe, trade, agree.
            Q|We can't move on the price, I'm afraid; our costs have risen. But we could include free installation and an extra year's warranty.|What does the supplier offer instead of a lower price?|Free installation and a longer warranty|A faster delivery|A bigger discount next year|'we could include free installation and an extra year's warranty.'
            Q|That's helpful. Free installation saves us quite a lot. If you put that in writing, I'm happy to recommend the deal.|How does the buyer respond?|Accepts the alternative if it's confirmed in writing|Rejects it completely|Asks for a lower price again|'If you put that in writing, I'm happy to recommend the deal.'
            D|We'd be prepared to accept that, provided that delivery is included.
            W|You are negotiating with a client who wants a twenty per cent discount. You can offer ten per cent only if they sign a longer contract. Write what you would say.|I understand that budget is important for you. Twenty per cent is more than we can offer, I'm afraid. However, if you were able to commit to a two-year contract, we could offer a ten per cent discount. That would give you a significant saving and give us the security to plan ahead.|45
            """),
        A2Situation("performance-feedback", "Giving performance feedback", "Discuss a problem with an employee constructively",
            listOf("I'd like to talk about how things have been going. | Opening the conversation", "I've noticed that… | Describing behaviour, not personality",
                "The impact of this is… | Explaining the effect", "How do you see it? | Inviting their view", "What support would help you? | Offering help",
                "Let's agree what success looks like. | Setting clear goals"),
            """
                Manager: Thanks for coming in, Varun. I'd like to talk about how things have been going.
                Varun: Is something wrong?
                Manager: Overall, your work is good. But I've noticed that three reports this month arrived after the deadline. The impact of this is that the finance team can't close the accounts on time. How do you see it?
                Varun: Honestly, I've been struggling since we got the new software. I don't really know how to use it.
                Manager: Thanks for telling me. What support would help you?
                Varun: Maybe some training.
                Manager: I'll arrange it this week. Let's agree what success looks like: all reports on time next month. Shall we check in after two weeks?
            """,
            "Effective feedback describes specific behaviour ('three reports were late'), not personality ('you're lazy'). Explain the impact, listen to the other person's view and agree a clear goal and support.", """
            M|Which feedback describes behaviour rather than personality?|You've missed the last three deadlines.|You're very disorganised.|You're lazy.|Describe what happened, not what someone is.
            M|What should you do after describing the problem?|Ask how the person sees it.|Tell them they'll be fired.|Move on to the next topic.|Listen to their perspective.
            M|Which sentence explains the impact?|Because the reports are late, the finance team can't close the accounts.|You must try harder.|Everyone else is on time.|Connect behaviour to its effect.
            F|I've ___ that you've been arriving late recently.|noticed|Describe what you observed.
            F|What ___ would help you meet the deadlines?|support;help|Offer help.
            F|Let's agree what success looks ___.|like|'what success looks like' = a clear goal.
            X|You are always making mistakes in your reports.|There have been several mistakes in your recent reports.;I've noticed some mistakes in your recent reports.|Avoid 'always'; be specific and neutral.
            A|How do you feel the project has gone so far?
            T|Make the feedback specific and constructive.|Your presentations are bad.|Your last presentation had a lot of text on the slides, which made it hard to follow. Could we work on making them more visual?;In your last presentation, the slides had too much text. Let's work on making them simpler.|Be specific and suggest a way forward.
            O|Put the feedback conversation in order.|Open positively and explain the purpose.;Describe the specific behaviour and its impact.;Listen to the employee's view.;Agree goals and support.|Open, describe, listen, agree.
            Q|You're clearly very talented, and the clients love you. But in team meetings, you sometimes interrupt colleagues before they've finished. A couple of people have mentioned they feel their ideas aren't heard.|What is the problem the manager raises?|Interrupting colleagues in meetings|Being late for meetings|Poor relationships with clients|'you sometimes interrupt colleagues'.
            Q|I had no idea. I think I just get excited about ideas. I'll definitely try to be more aware of it. Could you let me know if you notice it again?|How does the employee react?|Accepts the feedback and asks for help noticing it|Denies it angrily|Blames colleagues|'Could you let me know if you notice it again?'
            D|I'd like to talk about how the last few weeks have been going.
            W|Write what you would say to a colleague whose emails to clients have contained several errors. Be specific, explain the impact and offer support.|I wanted to mention something about the client emails. In the last two weeks, a few have had errors in prices and dates. One client was charged the wrong amount, which caused some confusion. I know you've been very busy. Would it help if we created a checklist to use before sending? Let's review how it's going next Friday.|50
            """),
        A2Situation("team-conflict", "Resolving a team conflict", "Mediate between two colleagues who disagree",
            listOf("I'd like to hear both sides. | Showing neutrality", "Let's focus on the problem, not the person. | Redirecting", "What I'm hearing is… | Reflecting",
                "What would a good outcome look like for you? | Exploring interests", "Is there anything you can both agree on? | Finding common ground",
                "So the plan going forward is… | Agreeing next steps"),
            """
                Manager: Thanks for meeting with me. I'd like to hear both sides. Pooja, would you start?
                Pooja: Karan keeps changing the design after I've finished my part, so I have to redo everything.
                Karan: That's because the client keeps changing their mind. It's not personal.
                Manager: Let's focus on the problem, not the person. What I'm hearing is that late client changes are causing extra work. Is that fair?
                Pooja: Yes, that's exactly it.
                Manager: What would a good outcome look like for each of you?
                Karan: A clear deadline for client changes.
                Pooja: And being told about changes immediately.
                Manager: So the plan going forward is a fixed deadline for changes and a shared update every morning.
            """,
            "When mediating, stay neutral, let each person speak without interruption, restate the problem in neutral words and move the conversation from blame towards a shared solution.", """
            M|Two colleagues are blaming each other. What should you say?|Let's focus on the problem, not on who's at fault.|You're both wrong.|I don't have time for this.|Move from blame to the problem.
            M|Which phrase checks you've understood someone correctly?|What I'm hearing is that you feel left out of decisions. Is that right?|You're being too sensitive.|I know exactly how you feel.|Reflect and check.
            M|How should the mediator start?|Explain the purpose and ask each person to share their view.|Decide who is right immediately.|Tell them to shake hands.|Neutral opening.
            F|I'd like to hear ___ sides before we decide anything.|both|Show neutrality.
            F|Is there anything you can both agree ___?|on|'agree on' something.
            F|So the plan going ___ is a weekly meeting.|forward|'going forward' = from now on.
            X|We need to find who is guilty for this problem.|We need to find out what caused this problem.;We need to understand what caused this problem.|Focus on causes, not guilt.
            A|What would a good outcome look like for both of you?
            T|Rewrite the accusation as a neutral description.|You never tell me anything!|I sometimes find out about changes too late to adjust my work.;I'd like to be informed about changes earlier.|Use 'I' statements and specifics.
            O|Put the mediation steps in order.|Each person explains their view.;The mediator restates the problem neutrally.;Both identify what they need.;They agree a practical solution.|Listen, reframe, explore, agree.
            Q|I don't think Amit is trying to undermine me. I think he just doesn't realise that when he answers my clients directly, they stop trusting me.|What is the speaker's concern?|Clients lose trust in her when Amit answers them directly.|Amit is trying to hurt her on purpose.|Amit is lazy.|'when he answers my clients directly, they stop trusting me.'
            Q|I honestly didn't see it like that. I was trying to help because you were busy. In future, I'll copy you in and let you reply.|What does Amit agree to do?|Copy her in and let her reply|Stop working with clients|Change teams|'I'll copy you in and let you reply.'
            D|Let's try to focus on the problem rather than the person.
            W|Two team members disagree about who should present a project. Write what you would say to help them reach an agreement.|I can see you both care about this project, which is great. Rather than deciding who presents, let's look at what the client needs. Neha knows the data best, and Vikram has the strongest relationship with the client. Could you present it together, with Neha covering the results and Vikram opening and closing?|45
            """),
        A2Situation("presenting-results", "Presenting results to senior managers", "Report clearly, highlight key points and answer tough questions",
            listOf("I'll keep this brief and focus on three key points. | Setting expectations", "The headline figure is… | Highlighting the main result",
                "This is largely due to… | Explaining causes", "On the downside, … | Mentioning problems", "That's a very good question. I'll come back to you with the exact figures. | Handling a question you can't answer",
                "My recommendation would be… | Making a recommendation"),
            """
                Anil: Good morning. I'll keep this brief and focus on three key points. First, the headline figure: sales rose by twelve per cent this quarter.
                Director: What drove that?
                Anil: This is largely due to the new online channel, which now accounts for a quarter of sales. On the downside, costs also rose because of delivery charges.
                Director: By how much?
                Anil: That's a very good question. I don't have the exact figure here, but I'll send it to you this afternoon.
                Director: And what do you suggest?
                Anil: My recommendation would be to renegotiate our delivery contract before we expand further.
            """,
            "Senior managers want the main message first. Start with the conclusion, support it with two or three key facts, be honest about problems and end with a clear recommendation. If you don't know an answer, say so and promise to follow up.", """
            M|How should you begin a presentation to busy directors?|With the main result and what you recommend|With the full history of the project|With a long list of data|Senior audiences want the headline first.
            M|A director asks something you don't know. What should you say?|Good question. I'll check the exact figure and send it to you today.|I think it's about fifty per cent.|That's not my department.|Don't guess; promise to follow up.
            M|Which sentence introduces a problem honestly?|On the downside, costs rose by eight per cent.|Everything went perfectly.|Let's not talk about costs.|Be transparent about weaknesses.
            F|I'll keep this ___ and focus on three key points.|brief;short|Respect the audience's time.
            F|The increase is largely ___ to the new marketing campaign.|due|'due to' = because of.
            F|My ___ would be to delay the launch until June.|recommendation;suggestion|End with a recommendation.
            X|The sales have raised by ten per cent.|Sales have risen by ten per cent.;Sales have gone up by ten per cent.|'Rise' (no object) – risen; 'raise' needs an object.
            A|The headline figure is a fifteen per cent increase in profit.
            T|Make the opening more direct.|So, I'm going to talk about lots of different things today, and maybe at the end we'll get to the results.|Our main result is that profits rose by fifteen per cent, and I'd recommend expanding into two new cities.;In short, profits rose by fifteen per cent, and my recommendation is to expand.|State the result first.
            O|Put the presentation in order.|State the main result.;Explain what caused it.;Mention risks or problems.;Give a recommendation.|Result, cause, risk, recommendation.
            Q|Customer satisfaction is up, which is great. But I'd be cautious about reading too much into it: the survey only had two hundred responses, mostly from our most loyal customers.|Why is the presenter cautious about the satisfaction results?|The survey sample was small and not representative.|Satisfaction actually fell.|The survey was too expensive.|'only had two hundred responses, mostly from our most loyal customers.'
            Q|So, in summary: growth is strong, costs need attention, and I'd recommend we review the delivery contract before the next quarter.|What does the presenter recommend?|Reviewing the delivery contract|Stopping online sales|Hiring more staff|'I'd recommend we review the delivery contract'.
            D|My recommendation would be to delay the launch until we have more data.
            W|Write the opening of a short presentation to directors. State the main result, one reason and one recommendation.|Good morning. I'll keep this brief. Our main result this quarter is a twelve per cent increase in online sales. This is largely due to our new mobile app, which now brings in a third of all orders. My recommendation would be to invest further in the app before the festival season.|44
            """),
        A2Situation("mentoring-junior", "Mentoring a junior colleague", "Guide someone with questions rather than instructions",
            listOf("What do you think the options are? | Encouraging thinking", "What's worked for you in the past? | Drawing on experience",
                "If I were in your position, I might… | Offering a suggestion gently", "It's completely normal to feel that way. | Reassuring",
                "What's one small step you could take this week? | Moving to action", "Let's catch up again in a fortnight. | Arranging follow-up"),
            """
                Divya: I'm struggling with the client. She sends me emails late at night and expects replies immediately.
                Mentor: That sounds stressful. What do you think the options are?
                Divya: I could reply straight away, which is exhausting, or ignore her, which seems rude.
                Mentor: Is there a middle way?
                Divya: Maybe I could tell her my working hours and promise to reply by ten the next morning?
                Mentor: That sounds sensible. If I were in your position, I might also mention it to her manager informally. What's one small step you could take this week?
                Divya: I'll send her a friendly message about response times.
                Mentor: Great. Let's catch up again in a fortnight.
            """,
            "Good mentors ask more than they tell. Questions help the other person find their own solution, which builds confidence. Offer suggestions gently, and finish with a concrete next step.", """
            M|A junior colleague asks you what to do. Which response encourages them to think?|What options have you considered so far?|Just do what I did.|That's easy; send an email.|Ask questions before giving answers.
            M|How can you offer advice without sounding like an order?|If I were in your position, I might talk to the manager first.|You must talk to the manager.|Talk to the manager, obviously.|Use a hypothetical suggestion.
            M|Your mentee says they feel like a failure. What is a supportive response?|It's completely normal to feel that way in a new role. What's been hardest?|Don't be silly.|Everyone else seems fine.|Reassure, then explore.
            F|If I ___ in your position, I'd ask for more training.|were|Second conditional: 'If I were…'.
            F|What's one small ___ you could take this week?|step|Move towards action.
            F|Let's catch ___ again in two weeks.|up|'catch up' = meet and talk.
            X|What would you do if you will be in my place?|What would you do if you were in my place?|Second conditional: if + past simple.
            A|What has worked for you in similar situations before?
            T|Turn the instruction into a question that encourages thinking.|You should plan your week on Monday mornings.|Have you thought about planning your week on Monday mornings?;How might planning your week on Monday help?|Questions build independence.
            O|Put the mentoring conversation in order.|Listen to the problem.;Ask about possible options.;Offer a gentle suggestion.;Agree one concrete next step.|Listen, explore, suggest, act.
            Q|I'm worried I'm not good enough. Everyone else in the team seems so confident.|How does the mentee feel?|Insecure compared with colleagues|Bored with the work|Angry with the team|'I'm worried I'm not good enough.'
            Q|I felt exactly the same in my first year. Confidence comes from experience, not the other way round. You're doing better than you think.|What does the mentor say about confidence?|It comes from experience.|Some people are born with it.|It's not important.|'Confidence comes from experience'.
            D|If I were in your position, I'd probably ask for some feedback.
            W|A new colleague tells you they feel overwhelmed by their workload. Write how you would respond as a mentor, using at least two questions and one gentle suggestion.|It's completely normal to feel overwhelmed at the start. Which tasks are taking up most of your time? And which ones are really urgent? If I were in your position, I might list everything and discuss the priorities with your manager. What's one thing you could take off your list this week?|44
            """),
        A2Situation("leading-change", "Introducing a change at work", "Explain a new system and handle resistance",
            listOf("I'd like to explain why we're making this change. | Giving the reason", "I appreciate that change can be unsettling. | Acknowledging concerns",
                "In the short term, … but in the long run, … | Comparing timeframes", "We'll be piloting it with one team first. | Reducing risk",
                "Your feedback will shape how we roll it out. | Involving people", "Let's review it together in three months. | Committing to review"),
            """
                Manager: I'd like to explain why we're moving to the new project software. At the moment, information is spread across emails and spreadsheets, and things get lost.
                Suresh: But the old system works. Why change it?
                Manager: I appreciate that change can be unsettling. In the short term, it'll take some time to learn. But in the long run, it'll save each of us several hours a week.
                Lakshmi: What if it doesn't work for our team?
                Manager: That's exactly why we'll be piloting it with one team first, and your feedback will shape how we roll it out.
                Suresh: Okay, I'm willing to give it a try.
                Manager: Thank you. Let's review it together in three months.
            """,
            "People resist change when they don't understand why it's happening or feel it's being forced on them. Explain the reason, acknowledge the difficulty, involve people and promise a review.", """
            M|An employee says, 'Why change something that works?' What's the best response?|I understand. Let me explain the problems the current system is causing.|Because I said so.|Everyone else likes the change.|Explain the reason.
            M|Which phrase reduces people's fear of a change?|We'll pilot it with one team and adjust based on feedback.|It's happening on Monday, whether you like it or not.|Don't worry about it.|A pilot reduces risk.
            M|How can you involve people in a change?|Ask for their feedback and use it.|Tell them it's final.|Don't tell them until it starts.|Involvement builds support.
            F|I ___ that change can be unsettling for everyone.|appreciate;understand|Acknowledge concerns.
            F|In the short ___, it will take some time to learn.|term|'In the short term'.
            F|Your feedback will ___ how we roll it out.|shape;influence|Show feedback matters.
            X|The new system will be introduced since next month.|The new system will be introduced from next month.;The new system will be introduced next month.|Use 'from' for a starting point in the future.
            A|We'll review the new process together after three months.
            T|Make the announcement more persuasive by adding a reason and a benefit.|We're changing to a new email system.|We're changing to a new email system because the old one keeps crashing, and the new one will let you work from your phone.;Because the current system often crashes, we're moving to a new one that also works on phones.|Reasons and benefits reduce resistance.
            O|Put the stages of introducing a change in order.|Explain why the change is needed.;Acknowledge concerns.;Describe how it will be introduced.;Agree how and when it will be reviewed.|Why, empathy, how, review.
            Q|I'm not against the change. I'm just worried that nobody asked us. We're the ones who'll be using it every day.|What is the employee's real concern?|Staff weren't consulted.|The software is too expensive.|The change is happening too slowly.|'nobody asked us'.
            Q|That's fair, and I should have involved you earlier. I'd like you to be part of the pilot group so your experience shapes the final version.|How does the manager respond?|Admits the mistake and invites the employee into the pilot|Ignores the concern|Cancels the change|'I'd like you to be part of the pilot group'.
            D|In the short term it will be harder, but in the long run it will save time.
            W|You are introducing a new rule: all meetings must end after forty-five minutes. Write what you would say to your team to explain it and address concerns.|From next week, we're trying a new rule: all meetings will finish after forty-five minutes. The reason is that long meetings are taking time away from real work. I appreciate this might feel rushed at first. We'll try it for two months, and your feedback will help us decide whether to keep it.|45
            """),
    )
}
