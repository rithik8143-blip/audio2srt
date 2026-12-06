package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B2 listening lessons 1–10: work and careers. */
internal object B2Listening1 {
    val all = listOf(
        A2Listen("strategy-meeting", "A strategy meeting", "Priorities, trade-offs and decisions about the year ahead",
            "In strategy discussions, speakers rarely say 'no' directly. Listen for signals of doubt (I'm not entirely convinced, that may be ambitious), for trade-offs (if we do X, we can't do Y) and for the final decision, which often comes after 'so, where does that leave us?'.",
            listOf("I'm not entirely convinced that's realistic.", "If we expand into Chennai, we'll have to delay the new app."), """
            D|I'm not entirely convinced that the timeline is realistic.
            D|If we focus on new markets, we'll have to cut back elsewhere.
            D|Our main priority for next year should be keeping existing customers.
            D|Where does that leave us in terms of the budget?
            D|Let's revisit this once we have more reliable figures.
            L|Customer complaints have fallen by almost a third since we changed suppliers.|Customer complaints have fallen by almost a ___ since we changed suppliers.|third|Listen for the fraction.
            L|We simply can't afford to open two new branches in the same year.|We simply can't ___ to open two new branches.|afford|Listen for the verb about money.
            L|The board is expecting a detailed proposal by the end of the quarter.|The board is expecting a detailed proposal by the end of the ___.|quarter|Listen for the time period.
            L|I'd rather we grew slowly than took on too much debt.|I'd rather we grew slowly than took on too much ___.|debt|Listen for the financial risk.
            Q|Expanding into the south is exciting, and I can see why people like it. But we've had two difficult years. Our priority should be getting the existing branches profitable first. If we stretch ourselves now, we risk losing what we've built.|What is the speaker's attitude to expanding into the south?|Cautious: she thinks it should wait|Enthusiastic: she wants to start immediately|Completely opposed to growth forever|She says the priority is making existing branches profitable first.
            Q|The online shop brings in fifteen per cent of revenue, but it costs us almost nothing to run. The shops bring in the rest, but rent keeps rising. I'm not saying we should close shops, but we should definitely be investing more in online sales.|What does the speaker recommend?|Investing more in online sales|Closing all the shops|Raising prices in the shops|'we should definitely be investing more in online sales'.
            Q|So, where does that leave us? I think we agree on hiring two more engineers. The marketing campaign, though, we'll postpone until we see the first-quarter results. Does that sound fair to everyone?|What has the group decided about the marketing campaign?|To postpone it until after the first-quarter results|To cancel it completely|To start it immediately|'we'll postpone until we see the first-quarter results'.
            Q|I take your point about costs, Anil, but if we keep using the old software, we'll lose more in wasted time than we'd ever save. It's a false economy.|What does 'a false economy' mean here?|Saving money now will cost more later.|The company's finances are dishonest.|The economy is getting worse.|He argues the old software wastes more than it saves.
            Q|Honestly, the figures look impressive, but they're based on our best month ever. If we plan the whole year around that, we're going to be disappointed. I'd prefer a more conservative estimate.|Why does the speaker question the figures?|They are based on an unusually good month.|They were calculated incorrectly.|They are too old to be useful.|'they're based on our best month ever'.
            Q|Before we vote, I'd just like to remind everyone that whatever we decide affects forty families who depend on that factory. I'm not against change, but we owe it to them to consider every alternative first.|What is the speaker's main purpose?|To ask colleagues to consider the impact on workers before deciding|To persuade them to close the factory|To announce that the factory has been sold|She reminds them of the families and asks them to consider alternatives.
            """),
        A2Listen("performance-review", "A performance review", "Feedback, achievements and goals in a one-to-one meeting",
            "Managers often soften criticism. 'One area you might want to look at' or 'it would be great to see more…' usually introduce a real problem. Listen for what has gone well, what needs to improve and what is agreed for the future.",
            listOf("One area you might want to look at is time management.", "You've really exceeded expectations this year."), """
            D|You've really exceeded expectations this year.
            D|One area you might want to work on is delegating tasks.
            D|I'd like to see you take on more responsibility next quarter.
            D|Is there any support you feel you need from me?
            D|Let's set three clear goals for the next six months.
            L|Your sales figures were the highest in the whole region.|Your sales figures were the highest in the whole ___.|region|Listen for the area.
            L|Clients have specifically mentioned how responsive you are.|Clients have specifically mentioned how ___ you are.|responsive|Listen for the positive adjective.
            L|Sometimes reports reach me a day or two after the deadline.|Sometimes reports reach me a day or two after the ___.|deadline|Listen for the problem.
            L|We could look at funding a leadership course for you.|We could look at funding a ___ course for you.|leadership|Listen for the type of course.
            Q|Overall, it's been a strong year. The client presentation in June was excellent. If I'm honest, though, it would be great to see you speaking up more in team meetings. You clearly have good ideas, but we don't always hear them.|What does the manager want the employee to do more?|Share ideas in team meetings|Give more client presentations|Work longer hours|'it would be great to see you speaking up more in team meetings'.
            Q|I appreciate the feedback, but I'd like to explain the late reports. Since Meera left, I've been doing two people's jobs. I'm happy to improve, but I think we also need to talk about workload.|How does the employee respond to criticism?|She explains the reason and raises the issue of workload.|She refuses to accept any criticism.|She promises to work at weekends.|She explains she has been doing two people's jobs.
            Q|You've been here three years now, and you've grown a lot. I think you're ready to lead a small team. It won't be easy at first, but I'll support you. How would you feel about that?|What is the manager offering?|The chance to lead a small team|A higher salary immediately|A move to another office|'I think you're ready to lead a small team.'
            Q|Your technical work is excellent; nobody questions that. Where I'd like to see growth is in how you communicate with other departments. A few people have found your emails rather abrupt.|What problem does the manager raise?|Some colleagues find the employee's emails too direct.|The employee's technical work is weak.|The employee is often absent.|'A few people have found your emails rather abrupt.'
            Q|So, just to summarise: you'll finish the certification by March, start mentoring one new joiner, and we'll meet monthly instead of every quarter. Is there anything you'd like to add?|How often will they meet in future?|Monthly|Every quarter|Weekly|'we'll meet monthly instead of every quarter'.
            Q|I won't pretend the year has been easy. The project you led didn't go to plan. But what impressed me was how you handled it — you told us early, you took responsibility and you learned from it. That matters more to me than one result.|What impressed the manager most?|How the employee dealt with a failed project|The project's success|The employee's sales figures|'what impressed me was how you handled it'.
            """),
        A2Listen("salary-negotiation", "Negotiating a salary", "Offers, counter-offers and benefits",
            "In negotiations, listen for the first offer, the counter-offer and any conditions (provided that, as long as, on condition that). People often negotiate other benefits when the salary can't change.",
            listOf("We could stretch to twelve lakh, provided you start next month.", "Is there any flexibility on that figure?"), """
            D|Is there any flexibility on the salary you mentioned?
            D|We could stretch to that figure, provided you start next month.
            D|I was hoping for something closer to my current package.
            D|Would you consider an extra week of annual leave instead?
            D|I'd like some time to think it over before I decide.
            L|The starting salary for this role is eleven lakh a year.|The starting salary for this role is ___ lakh a year.|eleven;11|Listen for the number.
            L|We'd review your salary again after six months.|We'd review your salary again after ___ months.|six;6|Listen for when the review happens.
            L|The company also offers private health insurance for your family.|The company also offers private health ___ for your family.|insurance|Listen for the benefit.
            L|I'd be willing to accept that, as long as I can work from home twice a week.|I'd be willing to accept that, as long as I can work from home ___ a week.|twice|Listen for the condition.
            Q|Thank you for the offer; I'm genuinely excited about the role. However, based on my experience and what similar positions pay in Bengaluru, I was expecting something nearer fourteen lakh. Is there any room to move on that?|What is the candidate doing?|Politely asking for a higher salary|Rejecting the job completely|Accepting the first offer|She thanks them but says she expected nearer fourteen lakh.
            Q|I understand. Unfortunately, the salary band for this level is fixed, so I can't go above twelve. What I can do is offer a joining bonus and guarantee a review after six months.|Why can't the employer offer more salary?|The salary band for the level is fixed.|The company is losing money.|The candidate lacks experience.|'the salary band for this level is fixed'.
            Q|Twelve is a little below what I hoped for, but the review after six months makes a difference. If you could put that in writing, together with the flexible hours we discussed, I think we have a deal.|What does the candidate want before agreeing?|The review and flexible hours confirmed in writing|A salary of fifteen lakh|A different job title|'If you could put that in writing… I think we have a deal.'
            Q|I always tell people: never accept the first number immediately, even if it's good. Thank them, ask for a day to think, and come back with a reasoned request. Employers expect it, and you rarely lose an offer by negotiating politely.|What is the speaker's advice?|Don't accept the first offer immediately; negotiate politely.|Always demand the highest possible salary.|Never negotiate because you may lose the offer.|She says to thank them, ask for time and come back with a reasoned request.
            Q|We're a small start-up, so we can't match what the big companies pay. What we can offer is shares in the company, real responsibility from day one and the chance to build something from the beginning.|How does the employer try to compensate for a lower salary?|By offering shares, responsibility and the experience of building something|By offering a company car|By promising a large bonus next year|'shares in the company, real responsibility… the chance to build something'.
            Q|I'll be honest — I have another offer that pays more. But I'd prefer to work here because of the projects. If you could get a little closer to their figure, I'd be happy to accept today.|Why does the candidate mention another offer?|To encourage the employer to improve its offer|To reject this job|To complain about the other company|She says she'd accept today if they got closer to the other figure.
            """),
        A2Listen("conference-call", "A difficult conference call", "Technical problems, interruptions and clarifying",
            "Online calls are full of interruptions and repairs: 'Sorry, you cut out there', 'Could you say that again?', 'Go ahead — no, after you'. Listen past these to find the actual information being shared.",
            listOf("Sorry, you cut out for a second there.", "Can everyone see my screen now?"), """
            D|Sorry, you cut out for a second there.
            D|Could you repeat the last thing you said?
            D|Can everyone see my screen now?
            D|I think you're on mute, Rahul.
            D|Let's take that offline and discuss it after the call.
            L|The connection's terrible, so I'm going to turn my camera off.|The connection's terrible, so I'm going to turn my ___ off.|camera|Listen for what he will switch off.
            L|I'll share the slides in the chat so everyone has a copy.|I'll share the slides in the ___ so everyone has a copy.|chat|Listen for where she will share them.
            L|Our colleagues in Singapore will be joining us in about ten minutes.|Our colleagues in ___ will be joining us in about ten minutes.|Singapore|Listen for the city.
            L|Let's keep this short because some people have another meeting at four.|Some people have another meeting at ___.|four;4|Listen for the time.
            Q|— So the delivery will be on… — Sorry, Priya, you broke up there. Was that the twelfth? — No, the twentieth. Two-zero. — Ah, the twentieth. Got it, thanks.|When is the delivery?|On the twentieth|On the twelfth|On the second|She corrects him: 'the twentieth. Two-zero.'
            Q|I think there's an echo. Whoever isn't speaking, could you mute your microphones, please? … That's much better. Right, where were we? The budget.|Why does the speaker ask people to mute?|There is an echo on the call.|The meeting is finished.|Someone is being rude.|'I think there's an echo.'
            Q|— I'd like to add something — sorry, go ahead. — No, please, after you. — Okay, thanks. I just wanted to say that the client has approved the design, so we can start building next week.|What news does the speaker share?|The client has approved the design.|The client has rejected the design.|The project has been cancelled.|'the client has approved the design'.
            Q|This is quite a detailed point, and I don't want to keep everyone. Sanjay, could we take it offline? I'll call you straight after this meeting.|What does the speaker suggest?|Discussing the point privately after the meeting|Ending the meeting immediately|Asking everyone for their opinion|'could we take it offline? I'll call you straight after this meeting.'
            Q|Before we close, can I just check that everyone's clear on the actions? Asha's updating the contract, Tom's speaking to legal, and I'm sending the minutes by tomorrow morning. If I've missed anything, put it in the chat.|Who is speaking to the legal team?|Tom|Asha|The speaker|'Tom's speaking to legal'.
            Q|I'm sorry, everyone, but my internet keeps dropping, and I'm worried I'll miss the important part. I'll call in on my phone instead. Please carry on without me for a minute.|What will the speaker do?|Join the call again using her phone|Leave the meeting for the day|Cancel the meeting|'I'll call in on my phone instead.'
            """),
        A2Listen("startup-pitch", "A start-up pitch", "A founder presenting an idea to investors",
            "Pitches follow a pattern: the problem, the solution, the market, the evidence and the request ('we're looking for…'). Listen for figures that prove the idea works and for how investors challenge them.",
            listOf("We're looking for an investment of two crore.", "What makes you different from your competitors?"), """
            D|Millions of small farmers can't get fair prices for their crops.
            D|Our app connects them directly with buyers in the city.
            D|We're looking for an investment of two crore for ten per cent of the company.
            D|What makes you different from your competitors?
            D|How do you plan to make money in the long term?
            L|We launched eight months ago and already have twelve thousand users.|We launched eight months ago and already have ___ thousand users.|twelve;12|Listen for the number of users.
            L|We charge buyers a small fee on every transaction.|We charge buyers a small ___ on every transaction.|fee|Listen for how they make money.
            L|Our biggest challenge is persuading farmers to trust a new technology.|Our biggest challenge is persuading farmers to ___ a new technology.|trust|Listen for the challenge.
            L|Most of the investment would go into expanding to three new states.|Most of the investment would go into expanding to ___ new states.|three;3|Listen for the plan.
            Q|Today, a tomato farmer might get five rupees a kilo, while the customer in the city pays forty. Most of that difference goes to people in the middle. We think farmers deserve a bigger share.|What problem is the founder describing?|Farmers receive only a small part of the final price.|Customers can't find tomatoes in the city.|Farmers are producing too many tomatoes.|She compares five rupees to forty and says farmers deserve more.
            Q|Your user numbers are impressive, but most of them came during a free trial. How many people are actually paying you?|Why is the investor doubtful?|Most users joined during a free trial, so they may not pay.|The numbers are too small.|The founder has no experience.|'most of them came during a free trial'.
            Q|That's a fair question. About thirty per cent of trial users have converted to paid accounts, which is well above the industry average. And they're spending more each month.|How does the founder answer the investor's concern?|She gives evidence that many users are paying and spending more.|She admits nobody is paying.|She changes the subject.|'thirty per cent… converted to paid accounts'.
            Q|I like the idea, and I like you. My worry is that a big company could copy this in six months with ten times your budget. What stops them?|What is the investor worried about?|A larger company could copy the idea.|The founder will leave the company.|The app is too expensive.|'a big company could copy this in six months'.
            Q|What stops them is relationships. We've spent two years in villages, building trust farmer by farmer. A big company can copy our app, but it can't copy that.|What does the founder claim as her advantage?|The trust she has built with farmers|A much larger budget|A secret technology|'it can't copy that' — the relationships and trust.
            Q|I'm not ready to invest two crore today, but I'd like to follow your progress. Send me your figures in three months, and if the growth continues, let's talk again.|What is the investor's decision?|Not now, but he may invest later if growth continues|He will invest immediately|He will never invest|'I'm not ready to invest… let's talk again.'
            """),
        A2Listen("workplace-disagreement", "Handling a disagreement at work", "Two colleagues resolving a conflict",
            "In conflicts, listen for how people express feelings without blaming (I felt…, from my point of view…), how they acknowledge the other side (I can see why…) and how they reach a compromise.",
            listOf("From my point of view, I wasn't given enough time.", "I can see why you were frustrated."), """
            D|I can see why you were frustrated about the delay.
            D|From my point of view, I wasn't given enough information.
            D|I didn't mean it to come across that way.
            D|How can we make sure this doesn't happen again?
            D|Perhaps we could meet halfway on this.
            L|I felt embarrassed when the problem was mentioned in front of the client.|I felt ___ when the problem was mentioned in front of the client.|embarrassed|Listen for the feeling.
            L|I should have checked with you before changing the schedule.|I should have ___ with you before changing the schedule.|checked|Listen for what she should have done.
            L|Let's agree to update each other every Monday morning.|Let's agree to update each other every ___ morning.|Monday|Listen for the day.
            L|There's clearly been a misunderstanding about who was responsible.|There's clearly been a ___ about who was responsible.|misunderstanding|Listen for the noun.
            Q|Can I be honest with you? When you told the client the delay was my fault, I felt really let down. I know I made mistakes, but the delay wasn't only because of me.|Why is the speaker upset?|Her colleague blamed her in front of the client.|She wasn't invited to the meeting.|She has been given too much work.|'When you told the client the delay was my fault, I felt really let down.'
            Q|You're right, and I'm sorry. I was under a lot of pressure and I said it without thinking. It wasn't fair. I'll speak to the client and correct it.|How does the colleague respond?|He apologises and offers to correct what he said.|He denies saying it.|He blames the client.|'I'm sorry… I'll speak to the client and correct it.'
            Q|I see your point, but I don't think working late every night is the answer. Maybe we could ask the manager for another person on the project, or move the deadline by a week.|What does the speaker propose instead of working late?|Getting extra help or moving the deadline|Working at weekends|Leaving the project|'ask the manager for another person… or move the deadline by a week'.
            Q|Look, we're never going to agree on the design itself. But we both want the client to be happy. So why don't we show them both versions and let them choose?|How do they solve the disagreement?|By letting the client choose between both designs|By asking the manager to decide|By using neither design|'show them both versions and let them choose'.
            Q|I've noticed you've been really quiet in meetings since our argument last week. I just wanted to say I value your opinions, and I hope that didn't put you off sharing them.|Why does the speaker start this conversation?|To repair the relationship and encourage her colleague to speak up|To complain about her colleague's work|To announce she is leaving|'I value your opinions, and I hope that didn't put you off sharing them.'
            Q|Mediation isn't about deciding who's right. It's about helping people understand each other's needs. Most workplace conflicts aren't really about the task; they're about people feeling ignored or disrespected.|According to the speaker, what are most workplace conflicts really about?|People feeling ignored or disrespected|Disagreements about the task|Money and salaries|'they're about people feeling ignored or disrespected.'
            """),
        A2Listen("panel-interview", "A panel interview", "Competency questions and detailed answers",
            "Many interviews use competency questions: 'Tell us about a time when…'. Good answers describe the situation, the task, the action and the result. Listen for each part and for follow-up questions that test the candidate.",
            listOf("Tell us about a time when you had to manage a difficult client.", "What was the outcome?"), """
            D|Tell us about a time when you had to meet a tight deadline.
            D|What would you do differently if you faced that situation again?
            D|How do you usually prioritise when everything seems urgent?
            D|Why are you interested in leaving your current role?
            D|Do you have any questions for the panel?
            L|I was responsible for coordinating a team of nine people.|I was responsible for coordinating a team of ___ people.|nine;9|Listen for the number.
            L|In the end, we delivered the project two days ahead of schedule.|We delivered the project two days ___ of schedule.|ahead|Listen for early or late.
            L|My biggest weakness used to be that I found it hard to say no.|My biggest ___ used to be that I found it hard to say no.|weakness|Listen for the noun.
            L|I'm looking for a role with more opportunities to grow.|I'm looking for a role with more ___ to grow.|opportunities|Listen for what she wants.
            Q|In my last job, a major client threatened to leave after a delivery went wrong. I visited them personally, listened to their concerns, and put together a recovery plan. Six months later, they actually increased their order.|What was the result of the candidate's action?|The client increased its order.|The client left the company.|The candidate lost her job.|'they actually increased their order'.
            Q|That's a good example. But what would you have done if the client had refused to meet you?|What is the interviewer doing?|Testing the candidate with a hypothetical follow-up|Criticising the candidate's example|Ending the interview|She asks what would have happened if the client had refused.
            Q|I'd probably have written to them, taking responsibility clearly, and asked my manager to call their director. Sometimes a client needs to feel the problem is being taken seriously at a senior level.|What does the candidate believe clients sometimes need?|To feel senior people are taking the problem seriously|A large discount|To speak to the delivery driver|'a client needs to feel the problem is being taken seriously at a senior level'.
            Q|I'll be honest: I've enjoyed my current job, and I'm not unhappy. But I've been there five years, and I feel I've learned what I can. Your company is doing exactly the kind of work I want to develop in.|Why does the candidate want to change jobs?|To keep learning and develop in a new area|Because she is unhappy with her manager|Because of a low salary|'I feel I've learned what I can.'
            Q|I'd say I'm a calm person under pressure, but I've had to learn to ask for help earlier. I used to try to fix everything myself, which wasn't always the best thing for the team.|What has the candidate learned to do?|Ask for help earlier|Work faster|Avoid pressure completely|'I've had to learn to ask for help earlier.'
            Q|Yes, I do have a question. You mentioned the team is growing quickly. How do you make sure new people feel supported in their first few months?|What does the candidate's question show?|She cares about how new staff are supported.|She is worried about the salary.|She wants to work alone.|She asks how new people are supported.
            """),
        A2Listen("remote-team", "Managing a remote team", "A manager talks about leading people she rarely meets",
            "When people describe their experience, they often contrast past expectations with reality (I assumed…, but actually…). Listen for these contrasts and for the practical advice they give.",
            listOf("I assumed productivity would drop, but actually it went up.", "Trust is the foundation of remote work."), """
            D|I assumed productivity would drop, but actually it improved.
            D|The hardest part is noticing when someone is struggling.
            D|We have a short video call every morning to check in.
            D|Trust is the foundation of any remote team.
            D|We meet in person once a quarter to build relationships.
            L|My team is spread across four different time zones.|My team is spread across four different time ___.|zones|Listen for the compound noun.
            L|I judge people by what they deliver, not by how many hours they're online.|I judge people by what they ___, not by how many hours they're online.|deliver|Listen for the verb.
            L|Loneliness is a real issue that managers often overlook.|___ is a real issue that managers often overlook.|Loneliness|Listen for the problem.
            L|We set aside time on Friday afternoons just for casual conversation.|We set aside time on Friday ___ just for casual conversation.|afternoons|Listen for the time.
            Q|When we went remote, I was terrified. I thought people would stop working without someone watching. In reality, most of them worked harder. The problem was the opposite — they didn't know when to stop.|What surprised the manager about remote work?|People worked too much rather than too little.|People stopped working.|Productivity fell sharply.|'The problem was the opposite — they didn't know when to stop.'
            Q|In an office, you can see when someone looks stressed. Online, people can hide it. So I've learned to ask directly, and to listen carefully when someone says 'I'm fine' a bit too quickly.|Why does the manager ask directly about wellbeing?|Remote workers can hide stress more easily.|She doesn't trust her team.|She has too much free time.|'Online, people can hide it.'
            Q|We have a rule: no meetings on Wednesdays. It gives everyone one full day to focus on deep work without interruptions. It was unpopular at first, but now nobody wants to go back.|What is the purpose of the 'no meetings' rule?|To give people time to focus without interruptions|To reduce costs|To punish people who are late|'one full day to focus on deep work'.
            Q|Newer employees find remote work hardest. Experienced people already know how things work, but juniors miss learning by watching others. So we pair every new person with a mentor for their first six months.|How does the company help new employees?|Each one gets a mentor for six months.|They must work in the office.|They have no meetings.|'we pair every new person with a mentor'.
            Q|People ask whether I miss the office. Sometimes, yes. I miss the conversations by the coffee machine. But I don't miss two hours of traffic every day, and neither does anyone on my team.|What is the manager's overall view?|She misses some things but prefers remote work overall.|She wants to return to the office full-time.|She dislikes working with her team.|She misses chats but not the commute.
            Q|My advice to new remote managers? Over-communicate. Write things down, explain your reasons and repeat important messages. What feels like too much to you is probably just enough for your team.|What is her main advice?|Communicate more than you think is necessary.|Hold more meetings.|Check employees' screens.|'Over-communicate… What feels like too much… is probably just enough.'
            """),
        A2Listen("handing-in-notice", "Handing in your notice", "Leaving a job professionally",
            "Resignation conversations are polite and careful. Listen for the reason given, the notice period, any counter-offer and how both sides keep the relationship positive.",
            listOf("I've decided to accept a position elsewhere.", "My notice period is one month."), """
            D|I wanted to tell you in person that I've decided to resign.
            D|I've accepted a position with another company.
            D|My notice period is one month, so my last day will be the thirtieth.
            D|I'm happy to help train whoever replaces me.
            D|I've really valued everything I've learned here.
            L|It wasn't an easy decision, and it has nothing to do with the team.|It wasn't an easy ___, and it has nothing to do with the team.|decision|Listen for the noun.
            L|Is there anything we could offer that would change your mind?|Is there anything we could offer that would change your ___?|mind|Listen for the expression.
            L|I'll write a detailed handover document before I leave.|I'll write a detailed ___ document before I leave.|handover|Listen for the type of document.
            L|We'd be happy to give you a reference whenever you need one.|We'd be happy to give you a ___ whenever you need one.|reference|Listen for what the manager offers.
            Q|I'll be honest with you: this isn't about money. The new role is in a field I've wanted to work in since university, and an opportunity like this doesn't come up often.|Why is the employee leaving?|To work in a field she has always wanted to|For a much higher salary|Because she dislikes her manager|'a field I've wanted to work in since university'.
            Q|I'm sorry to hear that, but I understand. You've done great work here. If things don't work out, the door's always open.|What does the manager mean by 'the door's always open'?|The employee would be welcome to come back.|The office will stay open late.|The employee can leave immediately.|He means she could return in the future.
            Q|We'd really like to keep you. If we could match their salary and give you the team leader role, would you consider staying?|What is the manager doing?|Making a counter-offer|Accepting the resignation without comment|Asking her to leave early|He offers to match the salary and give a promotion.
            Q|That's very generous, and I'm flattered. But I've already signed the contract, and I wouldn't feel right going back on my word.|Why does the employee refuse the counter-offer?|She has already committed to the new company.|The offer is too low.|She wants to stop working.|'I wouldn't feel right going back on my word.'
            Q|One piece of advice: never tell colleagues you're leaving before you tell your manager. Your manager should always hear it from you first, face to face if possible.|What is the speaker's advice?|Tell your manager first, ideally in person.|Send an email to everyone at once.|Tell your colleagues before your manager.|'Your manager should always hear it from you first.'
            Q|In my exit interview, I mentioned that several people felt promotions weren't fair. I wasn't trying to cause trouble — I just thought it might help the people who are staying.|Why did the speaker mention promotions in the exit interview?|To help colleagues who are staying|To get revenge on the company|To ask for a promotion|'I just thought it might help the people who are staying.'
            """),
        A2Listen("business-podcast", "A business podcast", "Hosts discuss why some small businesses survive",
            "Podcasts are conversational: hosts agree, interrupt, joke and build on each other's points. Listen for the main argument, the examples used to support it and any point where the hosts disagree.",
            listOf("The numbers are pretty sobering.", "I'd push back on that a little."), """
            D|The numbers are pretty sobering for new businesses.
            D|I'd push back on that a little, actually.
            D|Cash flow is what kills most small companies.
            D|The owners who survive are usually the ones who listen to customers.
            D|That's a really interesting way of looking at it.
            L|Around a fifth of new businesses close within their first year.|Around a ___ of new businesses close within their first year.|fifth|Listen for the fraction.
            L|You can be profitable on paper and still run out of cash.|You can be ___ on paper and still run out of cash.|profitable|Listen for the adjective.
            L|She started the bakery with savings and a loan from her uncle.|She started the bakery with savings and a ___ from her uncle.|loan|Listen for the source of money.
            L|Being flexible matters more than having a perfect plan.|Being ___ matters more than having a perfect plan.|flexible|Listen for the quality.
            Q|People think businesses fail because the idea is bad. Usually, the idea's fine. They fail because customers pay late, bills arrive on time and suddenly there's no money for salaries.|According to the host, why do many businesses fail?|Cash-flow problems, not bad ideas|The idea is usually bad|The owners are lazy|She says the idea is usually fine; the problem is money arriving late.
            Q|— So passion is the key, right? — I'd push back on that a little. Passion gets you started, but I've seen passionate people run businesses into the ground. You also need to be brutally honest about your numbers.|What does the second host think about passion?|It's helpful but not enough on its own.|It's the only thing that matters.|It's harmful to business.|'Passion gets you started… You also need to be brutally honest about your numbers.'
            Q|My favourite example is a tailor in Jaipur who nearly closed during the pandemic. Instead, she started making masks, then school uniforms, and now she employs twenty people.|What does the example illustrate?|Adapting to circumstances can help a business survive.|Tailoring is a bad business.|Businesses should never change.|She changed products and grew.
            Q|And honestly, I think we romanticise failure too much in start-up culture. For someone who has borrowed from their family, failing isn't a 'learning experience'; it's a disaster.|What is the host criticising?|The idea that failure is always a positive experience|People who start businesses|Families who lend money|She says failure can be a disaster, not just a learning experience.
            Q|So if you're thinking of starting something, our advice is: start small, keep your costs low, talk to real customers before spending money and have six months of savings to fall back on.|Which piece of advice do the hosts give?|Talk to customers before spending money.|Borrow as much as possible.|Hire many staff from the start.|'talk to real customers before spending money'.
            Q|Next week, we're speaking to someone who closed three businesses before her fourth became a success. Make sure you subscribe so you don't miss it.|What will next week's episode be about?|A person whose fourth business succeeded after three failures|How to close a business|A famous billionaire|'closed three businesses before her fourth became a success'.
            """),
    )
}
