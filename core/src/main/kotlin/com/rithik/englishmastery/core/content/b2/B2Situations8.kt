package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 71–80: business relationships and negotiation. */
internal object B2Situations8 {
    val all = listOf(
        A2Situation("supplier-price-rise", "Responding to a supplier's price rise", "Push back on an increase while keeping a good relationship",
            listOf("We've received your notice of a price increase. | Opening", "Frankly, that's more than we were expecting. | Expressing concern",
                "Could you help us understand what's behind it? | Asking for reasons", "Given the length of our relationship, … | Using history",
                "Would you consider phasing it in? | Proposing an alternative", "We'll need to look at other options if… | Signalling alternatives"),
            """
                Buyer: We've received your notice of a twelve per cent price increase. Frankly, that's more than we were expecting.
                Supplier: I understand. Our raw material costs have gone up sharply.
                Buyer: Could you help us understand what's behind the full twelve per cent? Our other suppliers have raised prices by around five.
                Supplier: Transport costs have also increased.
                Buyer: Given the length of our relationship — almost ten years — would you consider phasing it in? Say six per cent now and six in January?
                Supplier: I'd need to check, but that might be possible.
                Buyer: We'd really prefer to continue working with you, but we'll need to look at other options if the full increase applies immediately.
            """,
            "When a supplier raises prices, ask for the reasons, compare with the market, use your history together and propose alternatives such as phasing the increase. Mention other options calmly, not as a threat.", """
            M|How can you challenge a price rise politely?|Could you help us understand what's behind the increase?|That's outrageous.|We refuse to pay.|Ask for reasons.
            M|Which proposal offers a compromise?|Would you consider phasing it in over six months?|Just cancel the increase.|Fine, we'll pay.|Phasing is a compromise.
            M|How can you mention alternatives without threatening?|We'd prefer to stay with you, but we may need to explore other options.|We'll go to your competitor tomorrow!|You'll regret this.|Calm and honest.
            F|Frankly, that's more than we were ___.|expecting|Expressing concern.
            F|Would you consider ___ it in over two stages?|phasing|'phase in' = introduce gradually.
            F|Given the ___ of our relationship, we hoped for better terms.|length|Using history.
            X|The prices have increased with twelve per cent.|Prices have increased by twelve per cent.|'increase by' + amount.
            A|Could you help us understand what's behind the increase?
            T|Make the response more diplomatic.|Your prices are ridiculous now.|The new prices are significantly higher than we'd budgeted for.;I'm afraid the increase is much more than we can absorb.|Diplomatic language.
            O|Put the conversation in order.|Acknowledge the notice.;Express concern and ask for reasons.;Propose an alternative.;Mention other options if needed.|Acknowledge, question, propose, signal.
            Q|We can't remove the increase, but if you commit to a two-year contract, we could hold prices at the new level until the end of next year.|What does the supplier offer?|To fix prices for longer in exchange for a two-year contract|To cancel the increase|A one-time discount|'if you commit to a two-year contract'.
            Q|Price stability would be valuable to us. Let me take that back to my team, and I'll come back to you by Thursday.|How does the buyer respond?|Shows interest and promises an answer by Thursday|Accepts immediately|Rejects the offer|'I'll come back to you by Thursday.'
            D|Would you consider phasing the increase in over six months?
            W|Write an email to a supplier responding to a fifteen per cent price increase. Ask for the reasons and propose an alternative.|Dear Mr Singh, thank you for your notice about the new prices. Frankly, a fifteen per cent increase is more than we were expecting, especially as other suppliers have raised prices by around six per cent. Could you help us understand what's behind it? Given our eight-year relationship, would you consider phasing it in over two quarters?|45
            """),
        A2Situation("retaining-customer", "Persuading a customer to stay", "Respond to a customer who wants to cancel",
            listOf("I'm sorry to hear you're thinking of leaving. | Opening", "Could I ask what's prompted this? | Finding the reason", "I completely understand. | Empathising",
                "What if we were able to…? | Offering a solution", "Would that make a difference? | Checking", "Whatever you decide, I'll make sure… | Respecting the choice"),
            """
                Agent: I'm sorry to hear you're thinking of leaving. Could I ask what's prompted this?
                Customer: Your internet has been really slow in the evenings, and another company is cheaper.
                Agent: I completely understand. Slow internet is frustrating, especially when you're paying for it. What if we were able to upgrade you to a faster plan at your current price for six months?
                Customer: Would it actually be faster in the evenings?
                Agent: Yes, the faster plan uses a different network. Would that make a difference?
                Customer: It might. Let's try it.
                Agent: Great. And whatever you decide later, I'll make sure the process is easy.
            """,
            "When a customer wants to leave, find the real reason, acknowledge it, offer a solution that addresses that specific reason and respect their final decision. Pressure usually backfires.", """
            M|What should you do first when a customer wants to cancel?|Ask what has prompted the decision.|Offer a discount immediately.|Tell them they can't cancel.|Find the reason.
            M|Why address the specific reason?|A generic offer won't solve the real problem.|It's quicker.|Customers like long calls.|Targeted solutions work.
            M|The customer still wants to leave. What should you do?|Respect the decision and make it easy.|Keep pressuring them.|Hang up.|Respect builds reputation.
            F|Could I ask what's ___ this decision?|prompted;caused|Finding the reason.
            F|What if we were ___ to offer a faster plan?|able|Offering a solution.
            F|Would that make a ___?|difference|Checking.
            X|Why you want to cancel?|Why do you want to cancel?|Question form needs 'do'.
            A|Whatever you decide, I'll make the process easy for you.
            T|Make the offer more targeted.|We can give you a discount.|Since speed is the issue, we could upgrade you to our fastest plan at no extra cost.;As the evening speed is the problem, what if we upgraded your plan for free?|Address the stated problem.
            O|Put the call in order.|Acknowledge they want to leave.;Ask for the reason.;Offer a targeted solution.;Respect their final decision.|Acknowledge, ask, offer, respect.
            Q|Honestly, it's not the price. I've called three times about the same problem, and nobody has fixed it. I just don't trust you anymore.|What is the customer's real reason?|Lack of trust after repeated unsolved problems|The price|Moving house|'I just don't trust you anymore.'
            Q|That's completely fair, and I'm sorry we let you down. I'll book a senior engineer myself and call you personally after the visit.|How does the agent try to rebuild trust?|Taking personal responsibility for the fix|Offering a cheaper price|Transferring the call|'I'll book a senior engineer myself and call you personally'.
            D|Could I ask what has prompted your decision to leave?
            W|A customer emails to cancel their gym membership because the gym is too crowded in the evenings. Write a reply that addresses their reason and offers a solution.|Dear Mr Rao, I'm sorry to hear you're thinking of leaving. I completely understand that a crowded gym is frustrating after a long day. What if we were able to give you access to our new branch on Hill Road, which is much quieter in the evenings, at no extra cost? Would that make a difference? Whatever you decide, I'll make sure the process is easy.|50
            """),
        A2Situation("hybrid-work-request", "Requesting hybrid working", "Make a business case for working from home part of the week",
            listOf("I'd like to propose a change to my working pattern. | Opening", "I've thought about how it would work in practice. | Showing planning",
                "The benefit for the team would be… | Focusing on the business", "I'd make sure I'm available… | Addressing concerns", "Could we trial it for…? | Proposing a trial",
                "I'm open to adjusting it if… | Showing flexibility"),
            """
                Employee: I'd like to propose a change to my working pattern: working from home on Tuesdays and Thursdays.
                Manager: What's the reason?
                Employee: My commute is three hours a day. I've thought about how it would work in practice. I'd keep all client meetings on office days.
                Manager: I'm worried about the team missing you.
                Employee: I'd make sure I'm available on video and chat throughout the day. And the benefit for the team would be that I'd use the commuting time to finish reports earlier.
                Manager: Hmm.
                Employee: Could we trial it for two months? I'm open to adjusting it if it isn't working.
                Manager: All right, let's try it.
            """,
            "Present a flexible working request as a business proposal: explain how it would work, focus on the benefits to the team, address your manager's likely concerns and suggest a trial.", """
            M|How should you frame a request to work from home?|As a plan that benefits the team, with a trial period|As a personal right you demand|As a complaint about the office|Business case.
            M|Your manager is worried about communication. What should you say?|I'll be available on video and chat throughout the day.|That's not my problem.|Nobody talks to me anyway.|Address concerns.
            M|Why suggest a trial?|It makes it easier for the manager to say yes.|It delays the decision.|It's a legal requirement.|Low-risk start.
            F|I'd like to ___ a change to my working pattern.|propose;suggest|Opening.
            F|I've thought about how it would work in ___.|practice|'in practice'.
            F|I'm ___ to adjusting it if necessary.|open|Showing flexibility.
            X|I want work from home two days.|I'd like to work from home two days a week.|'want/would like to' + verb.
            A|Could we trial it for two months and then review it?
            T|Make the request more persuasive.|I want to work from home because I'm tired of travelling.|I'd like to work from home twice a week, which would give me three extra hours to focus on reports.;Working from home twice a week would save three hours of commuting that I could use for work.|Focus on benefits.
            O|Put the request in order.|State the change you'd like.;Explain how it would work.;Address possible concerns.;Suggest a trial.|Request, plan, concerns, trial.
            Q|I'm happy to try it, but I'd ask one thing: if a client needs an urgent meeting on one of your home days, you'd come in.|What condition does the manager set?|Coming in for urgent client meetings|Working longer hours|Working at weekends|'you'd come in.'
            Q|That's absolutely fine. I'd always prioritise clients. Thank you for being open to it.|How does the employee respond?|Agrees to the condition|Refuses|Asks for more home days|'That's absolutely fine.'
            D|I'd like to propose a change to my working pattern.
            W|Write an email to your manager requesting to work from home one day a week. Explain how it would work, the benefits and suggest a trial.|Dear Anand, I'd like to propose working from home on Fridays. I've thought about how it would work in practice: I'd keep all meetings on other days and be available on chat throughout Friday. The benefit for the team would be that I could focus on the weekly reports without interruptions. Could we trial it for six weeks?|45
            """),
        A2Situation("investor-meeting", "Meeting a potential investor", "Answer probing questions about your business",
            listOf("Our traction so far has been… | Showing progress", "We're raising… to… | Explaining the request", "Our biggest risk is…, and we're addressing it by… | Discussing risks",
                "What sets us apart is… | Differentiating", "That's something we're still working out. | Admitting unknowns", "What would you need to see from us? | Closing"),
            """
                Investor: Tell me about your traction.
                Founder: Our traction so far has been strong: four thousand paying users in nine months, growing fifteen per cent a month.
                Investor: What are you raising, and why?
                Founder: We're raising one crore to hire two engineers and expand to Hyderabad.
                Investor: What's your biggest risk?
                Founder: Our biggest risk is customer retention, and we're addressing it by adding features users have asked for.
                Investor: How will you compete with bigger firms?
                Founder: What sets us apart is that we focus only on small clinics, which large firms ignore.
                Investor: What's your profit margin?
                Founder: That's something we're still working out, but here's our current estimate.
            """,
            "Investors want evidence of progress, a clear plan for their money, honesty about risks and a clear difference from competitors. Admitting what you don't yet know builds credibility.", """
            M|What impresses investors most?|Clear evidence of growth and a specific plan for their money|A long description of your dreams|A promise of guaranteed profit|Evidence and plans.
            M|An investor asks about risks. What should you do?|Name the main risk and explain how you're addressing it.|Say there are no risks.|Change the subject.|Honesty about risk.
            M|You don't know an answer yet. What's best?|That's something we're still working out; here's our current thinking.|Make up a number.|Refuse to answer.|Credibility matters.
            F|Our ___ so far has been very strong.|traction;progress;growth|Showing progress.
            F|What ___ us apart is our focus on small towns.|sets|'set apart' = make different.
            F|We're ___ fifty lakh to expand our team.|raising|Raising investment.
            X|We have growing fifteen per cent each month.|We have grown fifteen per cent each month.;We are growing fifteen per cent each month.|Correct verb form.
            A|What would you need to see from us to invest?
            T|Make the claim more convincing.|Lots of people like our app.|Four thousand people pay for our app, and seventy per cent renew each month.;We have four thousand paying users and a seventy per cent renewal rate.|Numbers persuade.
            O|Put the pitch answers in order.|Show your traction.;Explain the investment request.;Discuss risks honestly.;Explain what makes you different.|Progress, request, risk, difference.
            Q|Your growth is impressive, but your costs are growing faster than your revenue. How long can you continue before you run out of money?|What concerns the investor?|Costs rising faster than revenue|Too few users|The founder's age|'your costs are growing faster than your revenue.'
            Q|About eight months at our current rate. That's exactly why we're raising now — the new engineers will automate tasks that currently cost us the most.|How does the founder respond?|Gives the figure and explains how the investment reduces costs|Avoids the question|Says costs don't matter|'the new engineers will automate tasks'.
            D|What sets us apart is our focus on small businesses.
            W|Write a short answer to an investor who asks, 'Why should I invest in you rather than your competitors?' Include evidence and what sets you apart.|What sets us apart is our focus on small, family-run shops, which large competitors ignore. We understand their needs because our team grew up in these businesses. Our traction proves it: three thousand shops have joined in a year, and ninety per cent still use the app after six months.|40
            """),
        A2Situation("partnership-proposal", "Proposing a business partnership", "Suggest working with another company for mutual benefit",
            listOf("We've been admiring what you've done with… | Opening", "We think there's a natural fit between… | Proposing", "It would be a win-win because… | Showing mutual benefit",
                "What we'd bring to the table is… | Offering value", "How would you feel about starting small? | Lowering risk", "Shall we set up a follow-up meeting? | Next step"),
            """
                Arjun: Thanks for meeting us. We've been admiring what you've done with your cycling tours.
                Lisa: Thank you.
                Arjun: We think there's a natural fit between your tours and our guesthouses in the hills. It would be a win-win because your customers need places to stay, and our guests often ask about tours.
                Lisa: Interesting. What exactly would you bring to the table?
                Arjun: A discount for your groups, and we'd promote your tours to our three thousand guests a year.
                Lisa: That sounds promising.
                Arjun: How would you feel about starting small, with one route this summer? Shall we set up a follow-up meeting?
            """,
            "A partnership proposal should show genuine knowledge of the other business, explain the benefit for both sides, specify what you'll contribute and suggest a small, low-risk start.", """
            M|What makes a partnership proposal attractive?|Clear benefits for both companies|Benefits only for you|A long contract immediately|Mutual benefit.
            M|How can you reduce the other company's risk?|Suggest starting with a small pilot.|Ask for a five-year contract.|Ask for payment upfront.|Small start.
            M|Which phrase describes what you contribute?|What we'd bring to the table is access to our customers.|You'll get a lot from us.|We're great.|Specific value.
            F|There's a natural ___ between our businesses.|fit|'a natural fit'.
            F|It would be a win-___ for both of us.|win|'win-win'.
            F|What we'd bring to the ___ is our customer base.|table|'bring to the table'.
            X|We are admiring your company since a long time.|We have admired your company for a long time.;We've been admiring your company for a long time.|Present perfect + for.
            A|How would you feel about starting with a small pilot?
            T|Make the proposal show mutual benefit.|We want you to promote our product.|If you promote our product to your customers, we'll offer them a discount and promote your services to ours.;We'd like to promote each other's products, which would bring new customers to both of us.|Mutual benefit.
            O|Put the proposal in order.|Show interest in their business.;Explain the fit between you.;Describe what each side gains.;Suggest a small start and a next step.|Interest, fit, value, action.
            Q|I like the idea, but we've had a bad experience with a partner who didn't deliver. How do we know you will?|What is the other company's concern?|Reliability, after a bad past experience|Price|Location|'a partner who didn't deliver.'
            Q|Fair question. That's why I'd suggest a written agreement with clear targets, and either side can leave after three months if it isn't working.|How does the speaker address the concern?|A written agreement with targets and an exit option|A promise of trust|A large payment|'clear targets… either side can leave after three months'.
            D|We think there's a natural fit between our two businesses.
            W|Write a short email to a company proposing a partnership. Explain the fit, the mutual benefit and suggest a small start.|Dear Ms Kapoor, we've been admiring your organic food stores in Pune. We think there's a natural fit with our farm, which grows seasonal vegetables. It would be a win-win: you'd have a reliable local supplier, and we'd reach more customers. How would you feel about starting with one store for three months? Shall we arrange a call next week?|45
            """),
        A2Situation("crisis-call", "Handling an urgent problem with a client", "Calm an upset client and agree immediate actions",
            listOf("I'm calling because there's been a problem with… | Taking the initiative", "I want to be upfront with you. | Being honest", "Here's what we're doing right now. | Showing action",
                "I'll personally make sure that… | Taking ownership", "I'll update you every… | Committing to communication", "I understand how serious this is for you. | Empathising"),
            """
                Manager: Hello, Mr Iyer. I'm calling because there's been a problem with your shipment. I want to be upfront with you: the container was delayed at the port, and it won't arrive tomorrow.
                Client: This is a disaster! We have a launch event on Friday!
                Manager: I understand how serious this is for you. Here's what we're doing right now: we're sending fifty boxes by air so you'll have enough for the launch.
                Client: Will they arrive in time?
                Manager: They'll arrive on Thursday morning. I'll personally make sure they're delivered to your venue, and I'll update you every four hours.
            """,
            "In a crisis, contact the client before they find out, be honest about the problem, focus on immediate actions, take personal ownership and commit to regular updates.", """
            M|When should you tell a client about a serious problem?|As soon as you know, before they discover it|After you've fixed it|Only if they ask|Proactive honesty.
            M|The client is angry. What should you say first?|I understand how serious this is for you.|Calm down, it's not that bad.|It's not our fault.|Empathy first.
            M|What reassures a client most in a crisis?|A clear action plan and regular updates|A long explanation of the cause|A promise that it'll be fine|Action and updates.
            F|I want to be ___ with you about what happened.|upfront;honest;open|Being honest.
            F|Here's what we're doing right ___.|now|Showing action.
            F|I'll ___ make sure it's delivered on time.|personally|Taking ownership.
            X|We will inform you about every progress.|We will update you on all progress.;We'll keep you informed of our progress.|'progress' is uncountable.
            A|I'll update you every four hours until it's resolved.
            T|Make the message more responsible.|There's a problem but it's the port's fault, not ours.|There's been a delay at the port, and we're taking immediate steps to get your goods to you.;Your shipment has been delayed, and here's what we're doing to fix it.|Focus on action, not blame.
            O|Put the call in order.|Explain the problem honestly.;Acknowledge the impact.;Describe immediate actions.;Commit to regular updates.|Problem, empathy, action, updates.
            Q|We'll also cover the cost of the air freight, of course. You won't be charged anything extra for this.|What else does the manager offer?|To pay for the air freight|A discount next year|A free product|'We'll also cover the cost of the air freight'.
            Q|Once this is resolved, I'd like to meet and review what went wrong, so it doesn't happen again.|What will happen after the crisis?|A review meeting to prevent future problems|The contract will end|A celebration|'review what went wrong'.
            D|I want to be upfront with you about what has happened.
            W|Your company's software has stopped working for a client on an important day. Write a short message to the client explaining the problem and the actions you're taking.|Dear Ms Rao, I want to be upfront with you: our booking system stopped working at nine this morning because of a server failure. I understand how serious this is for your clinic. Our engineers are working on it now, and we expect it to be fixed within two hours. In the meantime, we've set up a phone line for your patients. I'll update you every hour.|50
            """),
        A2Situation("explaining-price-increase", "Explaining a price increase to customers", "Communicate an unpopular change honestly",
            listOf("We wanted to let you know in advance that… | Giving notice", "This is the first increase in… | Providing context", "The reason is… | Explaining",
                "We've worked hard to keep the increase as small as possible. | Showing effort", "As a thank you for your loyalty, … | Offering something", "If you have any questions, … | Inviting contact"),
            """
                Owner: Good morning, Mrs Pillai. We wanted to let you know in advance that our prices will increase by eight per cent from next month.
                Customer: Oh, that's a shame.
                Owner: I understand. This is the first increase in three years. The reason is that our flour and electricity costs have risen by over thirty per cent.
                Customer: I see.
                Owner: We've worked hard to keep the increase as small as possible. And as a thank you for your loyalty, regular customers will receive a free loaf every tenth visit.
                Customer: That's very kind. Thank you for telling me.
            """,
            "Customers accept price increases better when they're told in advance, given an honest reason and context, and shown that the business has tried to limit the increase. A small gesture of thanks helps.", """
            M|How can you make a price increase more acceptable?|Give advance notice, explain the reason and show you've limited it.|Increase prices without telling anyone.|Blame the customers.|Transparency.
            M|Why mention that it's the first increase in years?|It shows the increase isn't frequent or unreasonable.|To sound old-fashioned.|It isn't important.|Context matters.
            M|Which gesture shows appreciation?|Offering loyal customers a small reward|Charging them more|Ignoring them|Thank loyal customers.
            F|We wanted to let you know in ___ that prices will rise.|advance|'in advance'.
            F|This is the first increase ___ three years.|in|'the first… in + period'.
            F|As a thank you for your ___, we're offering a discount.|loyalty|Offering something.
            X|The prices will raise from next month.|Prices will rise from next month.;Prices will go up from next month.|'rise' (intransitive), not 'raise'.
            A|We've worked hard to keep the increase as small as possible.
            T|Make the announcement more transparent.|Prices are changing.|From 1 March, our prices will increase by eight per cent because our costs have risen sharply.;Our prices will rise by eight per cent next month due to higher ingredient costs.|Be specific.
            O|Put the announcement in order.|Give advance notice of the increase.;Provide context.;Explain the reason.;Offer something to loyal customers.|Notice, context, reason, gesture.
            Q|I understand costs go up, but eight per cent is quite a lot for pensioners like me.|What is the customer's concern?|The increase is hard for pensioners.|The quality has fallen.|The shop is closing.|'quite a lot for pensioners like me.'
            Q|That's a fair point. We're introducing a smaller loaf at the old price, so there's still an affordable option.|How does the owner respond?|Introduces a cheaper option|Refuses to discuss it|Cancels the increase|'a smaller loaf at the old price'.
            D|We wanted to let you know in advance about our new prices.
            W|Write a short notice to customers announcing a price increase at your business. Explain the reason and offer something to loyal customers.|Dear customers, we wanted to let you know in advance that our prices will increase by six per cent from 1 April. This is our first increase in four years, and it's due to higher rent and ingredient costs. We've worked hard to keep it as small as possible. As a thank you for your loyalty, members will receive a free coffee every fifth visit.|45
            """),
        A2Situation("deadline-renegotiation", "Asking a client for more time", "Request a deadline extension professionally",
            listOf("I wanted to speak to you before the deadline about… | Raising early", "We've run into an unexpected issue with… | Explaining", "Rather than rush it, … | Justifying",
                "Would it be possible to extend the deadline to…? | Requesting", "In the meantime, we can deliver… | Offering partial delivery", "I appreciate your flexibility. | Thanking"),
            """
                Project manager: Hi Sanjay, I wanted to speak to you before the deadline about the website project. We've run into an unexpected issue with the payment system.
                Client: Is it serious?
                Project manager: It's fixable, but it needs proper testing. Rather than rush it and risk problems with your customers' payments, would it be possible to extend the deadline to the twentieth?
                Client: That's a week later. We had a marketing campaign planned.
                Project manager: In the meantime, we can deliver the rest of the site on the original date, so you can start the campaign. Only online payments would follow on the twentieth.
                Client: That works. Thanks for telling me early.
                Project manager: I appreciate your flexibility.
            """,
            "Ask for extensions early, explain the reason honestly, show that the delay protects quality, suggest a specific new date and offer partial delivery to reduce the impact.", """
            M|When should you ask for a deadline extension?|As early as possible, before the deadline|On the deadline day|After you've missed it|Early warning.
            M|How can you justify the delay?|Explain that rushing would risk quality problems for the client.|Say you were busy.|Say nothing.|Focus on the client's interest.
            M|What can reduce the impact of the delay?|Delivering part of the work on time|Asking for more money|Promising nothing|Partial delivery.
            F|We've run ___ an unexpected issue.|into|'run into' = encounter.
            F|Rather ___ rush it, we'd like to test it properly.|than|'rather than'.
            F|Would it be possible to ___ the deadline?|extend|Requesting.
            X|Can we postpone the deadline to one week?|Can we postpone the deadline by one week?;Can we extend the deadline by a week?|'by' + amount of time.
            A|In the meantime, we can deliver the first part of the project.
            T|Make the request more professional.|We need more time. Sorry.|We've run into a technical issue, so would it be possible to extend the deadline to 20 May?;Due to an unexpected problem, could we move the deadline to the 20th?|Reason plus a specific date.
            O|Put the request in order.|Raise the issue early.;Explain what happened.;Request a specific new date.;Offer partial delivery.|Early, explain, request, reduce impact.
            Q|I'd rather have it a week late and working properly than on time and full of problems.|What is the client's attitude?|Prefers quality to speed|Angry about the delay|Wants to cancel|'a week late and working properly'.
            Q|But please make sure this is the only extension. If it happens again, I'll need to escalate it.|What does the client warn?|A second delay would be escalated.|The contract is cancelled.|The price will be reduced.|'If it happens again, I'll need to escalate it.'
            D|Would it be possible to extend the deadline to the twentieth?
            W|Write an email to a client asking for a one-week extension. Explain the reason, propose a date and offer something in the meantime.|Dear Ms Thomas, I wanted to contact you before Friday's deadline. We've run into an unexpected issue with the data from your old system, which needs careful checking. Rather than rush it, would it be possible to extend the deadline to 14 June? In the meantime, we can deliver the reports for March and April on Friday as planned. I appreciate your flexibility.|50
            """),
        A2Situation("recruiting-call", "Calling a candidate about a job", "Approach a potential employee and sell the role",
            listOf("Is now a good time to talk? | Checking", "I came across your profile and was impressed by… | Showing interest", "We're looking for someone to… | Describing the role",
                "What would make a move attractive for you? | Exploring motivation", "There's no pressure at all. | Reducing pressure", "Could I send you the full details? | Next step"),
            """
                Recruiter: Hi, is this Neha? My name's Karan, from Bright Health. Is now a good time to talk?
                Neha: I've got five minutes.
                Recruiter: Perfect. I came across your profile and was impressed by your work on the vaccination app. We're looking for someone to lead our mobile team.
                Neha: I'm quite happy where I am, to be honest.
                Recruiter: That's completely understandable. What would make a move attractive for you, if anything?
                Neha: More leadership responsibility, and the chance to work on something meaningful.
                Recruiter: That's exactly what this role offers. There's no pressure at all. Could I send you the full details?
                Neha: Sure, send them over.
            """,
            "When approaching a candidate, check it's a good time, show you know their work, describe the role briefly, find out what they value and respect their decision. A soft approach works better than pressure.", """
            M|How should you start a recruitment call?|Check if it's a good time to talk.|Start describing the job immediately.|Ask about their salary first.|Respect their time.
            M|The candidate says they're happy in their job. What should you ask?|What would make a move attractive for you, if anything?|Why are you so happy?|You're wrong; this is better.|Explore motivation.
            M|Why say 'There's no pressure at all'?|It makes the candidate more comfortable.|It sounds unprofessional.|It ends the call.|Reduce pressure.
            F|I came ___ your profile online.|across|'come across' = find by chance.
            F|We're looking for someone to ___ our design team.|lead;manage;head|Describing the role.
            F|There's no ___ at all.|pressure|Reducing pressure.
            X|Is now a good time for talking?|Is now a good time to talk?|'a good time to do something'.
            A|Could I send you the full details of the role?
            T|Make the approach more personal.|We have a job. Are you interested?|I was really impressed by your work on the travel app, and we have a role that might interest you.;Your project on the vaccination app caught my attention, and I think you'd be great for a role we have.|Show you know their work.
            O|Put the call in order.|Check if it's a good time.;Explain why you're calling them.;Describe the role briefly.;Ask about their interest and suggest a next step.|Check, personalise, describe, follow up.
            Q|The salary range is between twenty-eight and thirty-two lakh, plus shares. But honestly, the people who join us usually care most about the impact of the work.|What does the recruiter suggest motivates their employees?|The impact of the work|The salary|The office location|'care most about the impact of the work.'
            Q|I appreciate the call, but I've only been in my current job for six months. It wouldn't feel right to leave so soon.|Why might the candidate not move?|She has only been in her job for six months.|The salary is too low.|She dislikes the company.|'only been in my current job for six months.'
            D|I came across your profile and was impressed by your work.
            W|Write a short message to a potential candidate inviting them to discuss a job. Mention why you chose them and suggest a next step without pressure.|Hi Arjun, I came across your profile and was really impressed by your work on the school learning app. We're looking for a senior developer to lead our education projects, and I think you'd be a great fit. There's no pressure at all, but would you be open to a short call next week to hear more?|40
            """),
        A2Situation("cross-team-request", "Asking another department for help", "Request resources from a team that doesn't report to you",
            listOf("I know your team is stretched, so I'll be brief. | Showing awareness", "We're working on… and we need… | Explaining the need", "It would make a real difference to… | Showing impact",
                "Is there anything we could do in return? | Offering reciprocity", "Would a smaller commitment work, such as…? | Reducing the request", "I really appreciate you considering it. | Thanking"),
            """
                Ishaan: Hi Leela. I know your team is stretched, so I'll be brief. We're working on the new customer survey, and we need help from one of your data analysts for about two weeks.
                Leela: Two weeks is a lot right now.
                Ishaan: I understand. It would make a real difference to the quality of the results, which your team will also use.
                Leela: That's true, but we've got the annual report due.
                Ishaan: Would a smaller commitment work, such as two days a week? And is there anything we could do in return? We could help with your report's charts.
                Leela: That could work. Let me check with Arun.
                Ishaan: I really appreciate you considering it.
            """,
            "When you need help from a team you don't manage, show awareness of their workload, explain why it matters to them too, offer something in return and be ready to reduce your request.", """
            M|How can you show awareness of the other team's situation?|I know your team is stretched, so I'll be brief.|You must help us.|My project is more important.|Show awareness.
            M|Why explain how the work benefits them?|People are more willing to help if they gain something.|To impress them.|It doesn't matter.|Shared benefit.
            M|They say the request is too big. What can you do?|Suggest a smaller commitment.|Insist on the full request.|Go to the CEO.|Reduce the ask.
            F|I know your team is ___ at the moment.|stretched;busy|'stretched' = very busy.
            F|It would make a real ___ to the project.|difference|Showing impact.
            F|Is there anything we could do in ___?|return|Offering reciprocity.
            X|Can one of your team to help us?|Can one of your team help us?|No 'to' after modal 'can'.
            A|Would a smaller commitment work for your team?
            T|Make the request more persuasive.|We need your analyst.|Could we borrow one of your analysts for two days a week? The results would also help your annual report.;If one analyst could help us two days a week, your team would benefit from the data too.|Shared benefit.
            O|Put the request in order.|Acknowledge their workload.;Explain what you need and why.;Show the benefit to them.;Offer something in return or reduce the request.|Acknowledge, explain, benefit, flex.
            Q|I'd love to help, but I can't decide this alone. Could you send me a short email with the details, and I'll raise it at our team meeting on Monday?|What does Leela ask for?|A short email with details|A meeting with the director|More money|'Could you send me a short email with the details'.
            Q|Of course. I'll keep it to five lines and include the exact dates. Thanks again.|How does Ishaan respond?|Agrees to send a short, specific email|Complains about the delay|Cancels the request|'I'll keep it to five lines'.
            D|I know your team is stretched, so I'll keep this brief.
            W|Write a short email to another department asking for help with a project. Show awareness of their workload, explain the benefit and offer something in return.|Hi Meena, I know your team is very busy this month, so I'll be brief. We're preparing the new staff handbook and would love two hours of your HR team's time to check the policies section. It would make a real difference to accuracy, and it would reduce the questions your team receives later. In return, we'd be happy to design your training slides.|50
            """),
    )
}
