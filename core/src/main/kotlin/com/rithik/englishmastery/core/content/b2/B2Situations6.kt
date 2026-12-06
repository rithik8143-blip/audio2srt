package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 51–60: speaking in public and in the media. */
internal object B2Situations6 {
    val all = listOf(
        A2Situation("radio-guest", "Being a guest on local radio", "Explain your project clearly to listeners",
            listOf("Thanks for having me. | Opening", "In a nutshell, what we do is… | Summarising simply", "What really motivated us was… | Explaining motivation",
                "To give you a concrete example, … | Illustrating", "That's a great question. | Buying time", "If listeners want to get involved, they can… | Call to action"),
            """
                Host: Today I'm joined by Meena, who runs a community kitchen. Welcome!
                Meena: Thanks for having me.
                Host: So what exactly do you do?
                Meena: In a nutshell, what we do is collect surplus food from restaurants and cook meals for people who need them.
                Host: How did it start?
                Meena: What really motivated us was seeing how much food was thrown away every night. To give you a concrete example, one hotel was throwing away fifty kilos of rice a day.
                Host: Wow. How can people help?
                Meena: If listeners want to get involved, they can volunteer on weekends or donate through our website.
            """,
            "On radio, listeners can't see you, so speak simply, give one clear message, use concrete examples and numbers, and end with what listeners can do. Avoid jargon and long sentences.", """
            M|How should you explain your work on radio?|Simply, with one clear message and a concrete example|With lots of technical terms|With a long history from the beginning|Listeners need clarity.
            M|Why use concrete examples and numbers?|They make abstract ideas easy to picture and remember.|They make the interview longer.|They impress the host.|Concrete details stick.
            M|How should you end the interview?|Tell listeners how they can get involved.|Just stop talking.|Repeat everything.|A call to action.
            F|In a ___, what we do is teach coding to girls.|nutshell|'In a nutshell' = in summary.
            F|What really ___ us was the lack of local services.|motivated;inspired|Explaining motivation.
            F|To give you a ___ example, last year we helped three hundred families.|concrete;specific;real|Illustrating.
            X|Thanks for invite me on the show.|Thanks for inviting me on the show.;Thanks for having me on the show.|'for' + -ing.
            A|If listeners want to help, they can visit our website.
            T|Make the explanation simpler for radio listeners.|We facilitate cross-sector stakeholder engagement to optimise surplus food redistribution.|We collect leftover food from restaurants and give it to people who need it.;We take extra food from restaurants and cook meals for people in need.|Plain language works on radio.
            O|Put the interview answers in order.|Thank the host.;Explain what you do in one sentence.;Give a concrete example.;Tell listeners how to get involved.|Thank, summarise, illustrate, act.
            Q|Critics say projects like yours just help the restaurants avoid paying for waste disposal. What would you say to that?|What is the host doing?|Presenting a criticism for the guest to answer|Praising the guest|Ending the interview|'Critics say…'
            Q|That's a fair point, and some restaurants do benefit. But I'd rather the food fed people than ended up in a landfill. Everyone wins.|How does the guest respond to criticism?|Accepts part of it but argues the outcome is positive|Gets angry|Avoids the question|'That's a fair point… But…'
            D|In a nutshell, what we do is help people find work.
            W|You've been invited onto local radio to talk about a project you care about. Write your answer to 'So, what exactly do you do?' in simple, clear language with an example.|In a nutshell, we teach older people how to use smartphones safely. Many of them feel left out because everything is online now, from banking to doctor's appointments. To give you a concrete example, last month we helped a seventy-eight-year-old man video-call his grandchildren in Canada for the first time.|40
            """),
        A2Situation("panel-speaker", "Speaking on a panel", "Share your view and respond to other panellists",
            listOf("Building on what Dr Rao said, … | Connecting to others", "I'd take a slightly different view. | Disagreeing politely", "From my experience in…, … | Drawing on experience",
                "I think we need to distinguish between… and… | Clarifying", "To come back to the question, … | Staying on topic", "In short, my view is… | Concluding"),
            """
                Moderator: Will remote work be the norm in ten years?
                Dr Rao: I think most office jobs will be fully remote.
                Sunil: I'd take a slightly different view. From my experience in manufacturing, most of our workforce can't work remotely at all.
                Dr Rao: That's true.
                Sunil: I think we need to distinguish between office roles and hands-on roles. Building on what Dr Rao said, office work will probably be mostly hybrid. To come back to the question, in short, my view is that remote work will grow, but it won't be the norm for everyone.
            """,
            "On a panel, keep your points short, connect them to what others have said, disagree respectfully, draw on your own expertise and always come back to the moderator's question.", """
            M|You disagree with another panellist. What do you say?|I'd take a slightly different view, based on my experience in retail.|That's completely wrong.|I won't comment on that.|Respectful disagreement.
            M|How can you link your point to someone else's?|Building on what Ms Khan said, …|Ignoring what was said before|Repeating it word for word|Connect ideas.
            M|What should you do if the discussion drifts?|To come back to the question, …|Change the topic again.|Stop talking.|Return to the question.
            F|Building ___ what she said, I'd add one point.|on|'build on' = develop.
            F|I'd ___ a slightly different view.|take|'take a different view'.
            F|We need to ___ between short-term and long-term effects.|distinguish|'distinguish between'.
            X|According to my opinion, remote work is better.|In my opinion, remote work is better.|'In my opinion' (not 'according to my opinion').
            A|From my experience in education, students need more practice.
            T|Make the disagreement more diplomatic.|No, that's not true at all.|I see it a little differently, based on what I've seen in schools.;I'd take a slightly different view on that.|Soften disagreement.
            O|Put a panel answer in order.|Acknowledge the previous speaker.;State your view.;Support it with your experience.;Summarise your position.|Link, view, support, conclude.
            Q|I'm going to stop you there, because we only have five minutes left, and I want to hear from the audience.|What is the moderator doing?|Managing time to allow audience questions|Criticising the speaker|Ending the event|'I want to hear from the audience.'
            Q|I agree with nearly everything Sunil said, but I'd add that remote work has opened jobs to people with disabilities who couldn't commute before.|What point does the speaker add?|Remote work has created opportunities for people with disabilities.|Remote work is always bad.|Commuting is healthy.|'opened jobs to people with disabilities'.
            D|I think we need to distinguish between these two groups.
            W|You're on a panel about whether schools should ban homework. Write a short answer (4–5 sentences) that connects to another speaker and gives your view.|Building on what Ms Sharma said about stress, I'd take a slightly different view. From my experience as a teacher, short homework tasks help students practise what they've learned. I think we need to distinguish between long, repetitive homework and short, meaningful practice. In short, my view is that we should reduce homework, not ban it.|45
            """),
        A2Situation("podcast-guest", "Being interviewed on a podcast", "Tell your story in a relaxed, engaging way",
            listOf("It's funny you should ask that. | Opening an anecdote", "Looking back, I'd say… | Reflecting", "The turning point was when… | Highlighting key moments",
                "I'll be honest with you, … | Being candid", "What I've learned is that… | Sharing lessons", "My advice to anyone in that position would be… | Giving advice"),
            """
                Host: How did you get into photography?
                Kabir: It's funny you should ask that. I was actually studying accounting and hated it.
                Host: Really?
                Kabir: Yes. The turning point was when my grandfather gave me his old camera. I started taking pictures of street food stalls.
                Host: And now you've published a book!
                Kabir: I'll be honest with you, there were three years when I earned almost nothing. Looking back, I'd say they were the most important years.
                Host: Why?
                Kabir: What I've learned is that the hard years teach you what you really want. My advice to anyone in that position would be: keep a small income, but don't give up.
            """,
            "Podcasts are conversational, so you can tell stories, reflect and be honest about difficulties. Structure your story around key moments and lessons, and speak as if to a friend.", """
            M|What makes a podcast answer engaging?|A short story with a turning point and a lesson|A list of facts and dates|A one-word answer|Stories engage listeners.
            M|Which phrase introduces honesty about difficulties?|I'll be honest with you, it was a really hard time.|Everything was perfect.|I don't want to talk about it.|Candour builds connection.
            M|How can you share what you learned?|What I've learned is that patience matters more than talent.|I learned stuff.|Nothing really.|Clear lessons.
            F|The ___ point was when I lost my job.|turning|'turning point' = moment of change.
            F|___ back, I'd say it was the best decision.|Looking|Reflecting.
            F|My ___ to anyone starting out would be to find a mentor.|advice|Giving advice.
            X|It was the most difficult time in my all life.|It was the most difficult time of my whole life.;It was the most difficult time in my entire life.|'my whole life' / 'my entire life'.
            A|Looking back, I'd say failure taught me the most.
            T|Make the answer more engaging by adding a turning point.|I became a chef.|I was working in a bank until a friend asked me to cook for her wedding, and that changed everything.;The turning point was when I cooked for a friend's wedding and realised I wanted to be a chef.|Stories need a moment of change.
            O|Put the story in order.|Describe where you started.;Describe the turning point.;Talk about the difficulties.;Share what you learned.|Beginning, change, struggle, lesson.
            Q|People always see the success, but they don't see the three hundred rejection emails I got before my first book deal.|What point is the guest making?|Success often hides many failures.|He got lucky quickly.|Publishers are rude.|'they don't see the three hundred rejection emails'.
            Q|Would I do it differently? Maybe I'd have asked for help sooner. I thought I had to do everything alone, and that was a mistake.|What would the guest do differently?|Ask for help sooner|Study accounting|Never write a book|'I'd have asked for help sooner.'
            D|The turning point was when I decided to leave my job.
            W|A podcast host asks, 'What's the biggest lesson you've learned in your career or studies?' Write a short, conversational answer with a brief story.|It's funny you should ask that. When I started my first job, I was terrified of making mistakes, so I never asked questions. The turning point was when I spent a whole week on a task that my manager could have explained in five minutes. What I've learned is that asking for help isn't a weakness; it saves everyone time.|45
            """),
        A2Situation("community-speech", "Speaking at a community event", "Give a short, inspiring speech to local people",
            listOf("It's wonderful to see so many of you here. | Opening", "When we started this project, … | Telling the story", "None of this would have been possible without… | Thanking",
                "Together, we've managed to… | Celebrating achievement", "But there's still more to do. | Looking ahead", "I hope you'll join us. | Closing call"),
            """
                Speaker: Good evening, everyone. It's wonderful to see so many of you here. When we started this project two years ago, this park was full of rubbish, and children had nowhere safe to play.
                Speaker: Together, we've managed to plant three hundred trees, build a playground and clean the lake.
                Speaker: None of this would have been possible without the volunteers who gave up their weekends, and the shopkeepers who donated materials.
                Speaker: But there's still more to do. We want to add lighting so the park is safe in the evening.
                Speaker: I hope you'll join us. Thank you.
            """,
            "Community speeches should be short, warm and specific. Tell a brief story of before and after, thank people by name or group, celebrate what's been achieved and invite people to the next step.", """
            M|How should a community speech begin?|By welcoming people warmly|With statistics about the budget|With a complaint|Warm openings connect.
            M|Why thank specific groups?|It makes people feel recognised and valued.|It fills time.|It's required by law.|Recognition motivates.
            M|How can you end the speech effectively?|With an invitation to join the next step|By listing every problem|By saying 'That's all'|Inspire action.
            F|It's ___ to see so many of you here.|wonderful;lovely;great|Opening.
            F|None of this would have been possible ___ our volunteers.|without|Thanking.
            F|Together, we've ___ to raise two lakh rupees.|managed|'manage to' = succeed in.
            X|Thanks to everybody who have helped.|Thanks to everybody who has helped.|'Everybody' takes a singular verb.
            A|None of this would have been possible without your support.
            T|Make the achievement more vivid.|We did some work in the park.|Two years ago, this park was full of rubbish; today, it has three hundred new trees and a playground.;We've turned an empty, dirty park into a place where children play every day.|Before-and-after makes achievement vivid.
            O|Put the speech in order.|Welcome the audience.;Describe how things were at the start.;Celebrate achievements and thank people.;Explain the next step and invite people to join.|Welcome, past, present, future.
            Q|I'll be brief, because I know the food is waiting. But I couldn't let this evening pass without thanking one person in particular: Mrs Das, who's been here every Sunday morning for two years.|Why does the speaker mention Mrs Das?|To thank her for her commitment|Because she is the mayor|Because she cooked the food|'who's been here every Sunday morning for two years.'
            Q|If each of you brought just one friend to our next clean-up day, we'd double our team overnight.|What is the speaker asking people to do?|Bring a friend to the next clean-up day|Donate money|Leave the area|'If each of you brought just one friend…'
            D|Together, we've managed to achieve something remarkable.
            W|Write a short speech (about 70 words) for the opening of a new community library that volunteers built. Welcome people, thank volunteers, celebrate and look ahead.|Good morning, everyone. It's wonderful to see so many of you here. A year ago, this room was an empty storeroom. Today, thanks to forty volunteers and hundreds of donated books, it's our community library. None of this would have been possible without you. But there's still more to do: we'd like to start reading classes for children. I hope you'll join us. Thank you.|55
            """),
        A2Situation("press-statement", "Making a statement to the press", "Respond to a problem publicly and responsibly",
            listOf("We are aware of… | Acknowledging", "We sincerely apologise to everyone affected. | Apologising", "Our immediate priority is… | Showing action",
                "We are working closely with… | Showing cooperation", "We will provide a further update by… | Committing to communicate", "I'm not able to comment on that at this stage. | Declining to speculate"),
            """
                Spokesperson: Good afternoon. We are aware that customers were unable to access their accounts for six hours yesterday. We sincerely apologise to everyone affected.
                Spokesperson: Our immediate priority is making sure all accounts are secure and that any missed payments are corrected without charge.
                Spokesperson: We are working closely with our technology partners to understand what went wrong.
                Journalist: Was this a cyber-attack?
                Spokesperson: I'm not able to comment on that at this stage, while the investigation continues. We will provide a further update by six p.m. tomorrow.
            """,
            "A responsible public statement acknowledges the problem, apologises sincerely, explains what's being done, avoids speculation and promises further updates at a specific time.", """
            M|What should a public statement do first?|Acknowledge the problem clearly.|Blame a partner company.|Talk about the company's history.|Acknowledge first.
            M|A journalist asks about something not yet confirmed. What should you say?|I'm not able to comment on that at this stage.|Yes, probably.|No comment, go away.|Avoid speculation politely.
            M|Why promise an update at a specific time?|It shows transparency and reduces rumours.|It sounds official.|It isn't necessary.|Specific commitments build trust.
            F|We are ___ of reports that some customers were overcharged.|aware|Acknowledging.
            F|Our immediate ___ is the safety of our passengers.|priority|Showing action.
            F|We will provide a further ___ tomorrow morning.|update|Committing to communicate.
            X|We apologise for all the inconvenience caused you.|We apologise for any inconvenience caused to you.;We apologise for all the inconvenience caused.|'caused to someone'.
            A|We are working closely with the authorities to understand what happened.
            T|Make the statement more responsible and less defensive.|It wasn't really our fault; the supplier made a mistake.|We take full responsibility for the problem, and we are working with our supplier to fix it.;We apologise for the problem and are working closely with our supplier to prevent it happening again.|Take responsibility publicly.
            O|Put the statement in order.|Acknowledge what happened.;Apologise to those affected.;Explain what you're doing about it.;Commit to a further update.|Acknowledge, apologise, act, update.
            Q|Customers who were charged twice will be refunded automatically within three working days. They don't need to contact us.|What will happen to customers who were charged twice?|They will be refunded automatically.|They must call the company.|They will receive a gift.|'refunded automatically within three working days.'
            Q|— Will anyone lose their job over this? — Our focus right now is on our customers. Any internal review will come later.|How does the spokesperson handle the question?|Redirects to the current priority|Names the person responsible|Says nobody will be fired|'Our focus right now is on our customers.'
            D|We sincerely apologise to everyone who has been affected.
            W|A restaurant chain has had a food safety problem. Write a short press statement (about 60 words) acknowledging it, apologising and explaining actions.|We are aware that several customers became ill after eating at our Park Street restaurant on Saturday. We sincerely apologise to everyone affected. Our immediate priority is their wellbeing, and we have closed the restaurant while we work closely with food safety inspectors. We will provide a further update by Wednesday.|43
            """),
        A2Situation("debate-rebuttal", "Rebutting in a debate", "Respond directly to an opponent's argument",
            listOf("My opponent claims that… | Summarising the other side", "However, this overlooks… | Identifying a weakness", "The evidence actually shows… | Countering with evidence",
                "Even if we accept that…, it doesn't follow that… | Challenging logic", "Let me turn this around. | Reframing", "So the real question is… | Refocusing"),
            """
                Speaker: My opponent claims that banning cars from the city centre will hurt local businesses. However, this overlooks what has happened in other cities.
                Speaker: The evidence actually shows that, in many pedestrian areas, shop sales have increased because people spend more time there.
                Speaker: Even if we accept that some businesses might lose customers at first, it doesn't follow that the whole economy will suffer.
                Speaker: Let me turn this around. What is the cost of doing nothing? Pollution, traffic and accidents.
                Speaker: So the real question is not whether change is difficult, but whether we can afford not to change.
            """,
            "A strong rebuttal first summarises the opponent's argument fairly, then identifies a weakness — missing evidence, faulty logic or ignored consequences — and finally redirects to your main point.", """
            M|How should you begin a rebuttal?|By fairly summarising your opponent's argument|By insulting your opponent|By ignoring what they said|Summarise first.
            M|Which phrase challenges faulty logic?|Even if that's true, it doesn't follow that…|You're wrong.|That's a stupid idea.|Challenge the reasoning.
            M|What makes a rebuttal most convincing?|Evidence that contradicts the claim|Speaking louder|Repeating your first speech|Evidence counts.
            F|My opponent ___ that taxes will rise.|claims;argues|Summarising.
            F|However, this ___ the long-term benefits.|overlooks;ignores|Identifying a weakness.
            F|It doesn't ___ that prices will increase.|follow|'it doesn't follow' = it's not a logical conclusion.
            X|My opponent says that the plan will fail but he don't give evidence.|My opponent says that the plan will fail, but he doesn't give any evidence.|Third person: doesn't.
            A|The evidence actually shows the opposite.
            T|Make the rebuttal stronger by adding evidence.|That's not true.|That's not what the evidence shows: a 2023 study found sales rose by twelve per cent.;Actually, research from three cities shows that sales increased.|Evidence makes rebuttals effective.
            O|Put the rebuttal in order.|Summarise the opponent's claim.;Identify the weakness.;Present counter-evidence.;Refocus on your main argument.|Summarise, weaken, counter, refocus.
            Q|My opponent says young people today are lazy. But this generation volunteers more than any before, according to national surveys. Perhaps we're measuring effort in the wrong way.|How does the speaker counter the claim?|With survey evidence about volunteering|By agreeing with it|By changing the topic|'according to national surveys'.
            Q|Even if social media causes some harm, it doesn't follow that we should ban it. We don't ban cars because of accidents; we make them safer.|What kind of argument is the speaker using?|An analogy to challenge the conclusion|A personal attack|A statistic|Comparison with cars.
            D|Even if we accept that, it doesn't follow that we should ban it.
            W|Your opponent argues that 'online learning will replace universities'. Write a rebuttal of about 60 words.|My opponent claims that online learning will replace universities. However, this overlooks what universities offer beyond lectures: laboratories, discussion and friendships. The evidence actually shows that completion rates for online courses are often below fifteen per cent. Even if online learning grows, it doesn't follow that universities will disappear. The real question is how the two can work together.|50
            """),
        A2Situation("farewell-speech", "Giving a farewell speech", "Say goodbye to colleagues warmly and with humour",
            listOf("I'm not very good at speeches, so bear with me. | Opening", "When I first walked in here… | Remembering", "I'll never forget the time… | Telling an anecdote",
                "I've learned so much from all of you. | Gratitude", "I'm going to miss… | Expressing emotion", "Please do keep in touch. | Closing"),
            """
                Anita: I'm not very good at speeches, so bear with me. When I first walked in here eight years ago, I didn't know how to use the coffee machine, let alone the accounts system.
                Anita: I'll never forget the time we worked all night before the audit and Rahul ordered twenty pizzas by mistake.
                Anita: But seriously, I've learned so much from all of you — not just about work, but about kindness and patience.
                Anita: I'm going to miss our Friday lunches and even our Monday meetings. Well, maybe not the Monday meetings.
                Anita: Thank you for everything. Please do keep in touch.
            """,
            "A farewell speech should be short, personal and warm. Share a memory, add a light touch of humour, thank people sincerely and end positively. Avoid complaining or making in-jokes that exclude people.", """
            M|What makes a farewell speech memorable?|A short personal story and sincere thanks|A list of every project you worked on|Complaints about the company|Personal and warm.
            M|Which joke is most suitable?|A light, friendly memory everyone shares|A joke that embarrasses someone|A complaint about the boss|Inclusive humour.
            M|How should you end a farewell speech?|With thanks and an invitation to keep in touch|With a long list of advice|Abruptly|End warmly.
            F|I'm not very good at speeches, so ___ with me.|bear|'bear with me' = be patient.
            F|I'll never ___ the time we got lost on the team trip.|forget|Introducing an anecdote.
            F|Please do keep in ___.|touch|'keep in touch'.
            X|I learned so many things from you all of you.|I've learned so much from all of you.|Remove the repetition; 'learn so much'.
            A|I've learned so much from every one of you.
            T|Make the thanks more specific.|Thanks for everything.|Thank you for your patience when I was new and for all the laughter since.;Thank you for teaching me so much and making every Monday bearable.|Specific thanks feel sincere.
            O|Put the speech in order.|Open modestly.;Share a memory.;Thank colleagues.;Say what you'll miss and say goodbye.|Open, remember, thank, close.
            Q|I won't say goodbye, because I'm only moving two floors up, and I'll be back for the samosas every Friday.|What tone does the speaker use?|Light and humorous|Sad and serious|Angry|A joke about not really leaving.
            Q|Above all, I want to thank Mr Pillai, who took a chance on me when I had no experience. I hope I've repaid that trust.|Why does the speaker thank Mr Pillai?|He hired her when she had no experience.|He is retiring too.|He organised the party.|'took a chance on me when I had no experience.'
            D|I'm going to miss our Friday lunches more than I can say.
            W|Write a short farewell speech (about 70 words) for your last day at a job or school. Include a memory, thanks and a warm ending.|I'm not very good at speeches, so bear with me. When I first arrived, I got lost three times on my first day. I'll never forget how Mrs Rao walked me to every classroom. I've learned so much from all of you, and I'm going to miss our lunchtime conversations most of all. Thank you for making this place feel like home. Please do keep in touch.|55
            """),
        A2Situation("school-career-talk", "Talking to students about your career", "Inspire students with honest advice",
            listOf("When I was sitting where you are now, … | Connecting with the audience", "I didn't have a clear plan. | Being honest", "What helped me most was… | Sharing what worked",
                "Don't be afraid to… | Encouraging", "One mistake I made was… | Sharing failures", "Feel free to ask me anything. | Inviting questions"),
            """
                Speaker: When I was sitting where you are now, I had no idea what I wanted to do. I didn't have a clear plan, and that's okay.
                Speaker: Today I'm an engineer designing solar panels. But I started out studying chemistry.
                Speaker: What helped me most was doing internships. They showed me what I liked and, just as importantly, what I didn't.
                Speaker: One mistake I made was choosing subjects because my friends chose them. Don't be afraid to follow your own interests.
                Speaker: Feel free to ask me anything.
            """,
            "When speaking to young people, be honest, including about mistakes and uncertainty. Short stories and practical advice are more useful than describing a perfect career path.", """
            M|How can you connect with students at the start?|When I was your age, I had no idea what I wanted to do either.|I've always been very successful.|Listen carefully, because this is important.|Shared experience connects.
            M|Why share mistakes with students?|It shows that failure is normal and part of learning.|It makes you look bad.|Students don't care.|Honesty builds trust.
            M|Which advice is most practical?|Try short internships to discover what you enjoy.|Just follow your dreams.|Do whatever pays most.|Practical and specific.
            F|When I was sitting ___ you are now, I felt confused.|where|Connecting.
            F|What ___ me most was talking to people in different jobs.|helped|Sharing what worked.
            F|Don't be ___ to change direction.|afraid|Encouraging.
            X|When I was in your age, I wanted to be a pilot.|When I was your age, I wanted to be a pilot.|'at your age' or 'when I was your age'.
            A|One mistake I made was not asking for advice.
            T|Make the advice more specific.|Work hard and you'll succeed.|Find one person who does a job you're curious about and ask them for ten minutes of their time.;Try one short internship or volunteer job before you choose your degree.|Actionable advice.
            O|Put the talk in order.|Connect with the students' situation.;Tell your career story briefly.;Share what helped and what you got wrong.;Invite questions.|Connect, story, lessons, questions.
            Q|— Did you ever think about giving up? — Many times. In my second year, I failed two exams. My professor told me failing an exam doesn't mean you're failing at life. I've never forgotten that.|What did the professor tell the speaker?|Failing an exam isn't failing at life.|She should change subjects.|She should leave university.|'failing an exam doesn't mean you're failing at life.'
            Q|The jobs you'll do probably don't exist yet. So rather than choosing a job, focus on skills: communication, problem-solving and learning quickly.|Why does the speaker recommend focusing on skills?|Future jobs may not exist yet.|Skills are easier than jobs.|Jobs are boring.|'The jobs you'll do probably don't exist yet.'
            D|Don't be afraid to follow your own interests.
            W|You've been asked to give students one piece of career advice. Write a short paragraph with a personal example.|When I was sitting where you are now, I chose economics because my friends did. One mistake I made was not trying other subjects first. What helped me most later was volunteering at a hospital, where I discovered I loved working with people. So don't be afraid to try different things before you decide.|45
            """),
        A2Situation("leading-workshop", "Running a workshop", "Guide a group activity and keep everyone involved",
            listOf("Let's get started with a quick warm-up. | Opening", "I'd like you to work in groups of four. | Organising", "You've got ten minutes for this. | Setting time",
                "Could each group share one key idea? | Gathering feedback", "That's an interesting point — could you say more? | Probing", "Let's pull this together. | Summarising"),
            """
                Trainer: Good morning, everyone. Let's get started with a quick warm-up: tell the person next to you one thing you'd like to learn today.
                Trainer: Great. Now, I'd like you to work in groups of four. Your task is to list the biggest challenges in your team's communication. You've got ten minutes for this.
                Trainer: Okay, time's up. Could each group share one key idea?
                Participant: We think too many messages are sent by email when a quick call would be faster.
                Trainer: That's an interesting point — could you say more?
                Participant: People write long emails, and nobody reads them properly.
                Trainer: Let's pull this together. Most groups mentioned too many channels and unclear messages.
            """,
            "Workshop facilitators give clear instructions, set time limits, get everyone participating, ask follow-up questions and summarise key points. Your role is to guide, not to lecture.", """
            M|How should you give instructions for a group task?|Clearly, with the group size, task and time limit|Vaguely, so people can be creative|Only in writing|Clarity saves time.
            M|A participant makes an interesting comment. What should you say?|That's interesting — could you say more?|Okay, next.|That's wrong.|Probe for depth.
            M|What's the facilitator's main role?|To guide discussion and help people learn from each other|To lecture for the whole session|To judge participants|Facilitate, don't lecture.
            F|Let's get ___ with a quick introduction.|started|Opening.
            F|You've ___ fifteen minutes for this activity.|got|Setting time.
            F|Let's ___ this together before the break.|pull;bring|Summarising.
            X|Please make groups from four people.|Please make groups of four people.;Please work in groups of four.|'groups of four'.
            A|Could each group share one key idea with everyone?
            T|Make the instruction clearer.|Do something about the problems in groups.|In groups of three, list your three biggest problems. You have ten minutes.;Please work in threes and write down three problems in ten minutes.|Who, what, how long.
            O|Put the workshop activity in order.|Start with a short warm-up.;Give clear instructions and a time limit.;Ask groups to share ideas.;Summarise the main points.|Warm up, instruct, share, summarise.
            Q|I notice the people at the back table haven't said much. Let's hear from you next — what came up in your group?|What is the facilitator doing?|Including quieter participants|Criticising them|Ending the activity|'Let's hear from you next'.
            Q|Before we finish, write one thing you'll do differently next week on a sticky note. Put it on the wall as you leave.|Why does the facilitator ask for sticky notes?|To turn learning into a specific action|To test people's memory|To decorate the room|'one thing you'll do differently next week'.
            D|You've got ten minutes to discuss this in your groups.
            W|Write the instructions you would give for a workshop activity on time management. Include the group size, the task and the time limit.|Let's get started. I'd like you to work in groups of three. Each person should describe one task that regularly takes longer than expected. Then, as a group, choose one of those tasks and suggest two ways to make it faster. You've got fifteen minutes. After that, each group will share its best idea.|45
            """),
        A2Situation("tough-questions", "Handling difficult questions from an audience", "Stay calm when someone challenges you publicly",
            listOf("Thank you for raising that. | Acknowledging", "If I understand you correctly, you're asking… | Clarifying", "That's a fair challenge. | Accepting validity",
                "I don't have that figure with me, but… | Admitting gaps", "Let me answer the first part, and then… | Structuring", "I'd be happy to discuss that further afterwards. | Deferring"),
            """
                Audience member: You say the new bus routes are better, but my journey to work now takes forty minutes longer!
                Speaker: Thank you for raising that. If I understand you correctly, you're saying your route has become much slower?
                Audience member: Exactly.
                Speaker: That's a fair challenge. Overall journey times have improved, but some routes, especially from the eastern suburbs, have got worse. We're reviewing those now.
                Audience member: How many people are affected?
                Speaker: I don't have that figure with me, but I'll publish it on our website this week. I'd be happy to discuss your route further afterwards.
            """,
            "When challenged, stay calm, thank the person, restate the question to check understanding, admit what is valid, answer what you can and promise to follow up on what you can't.", """
            M|An audience member challenges you angrily. What should you do first?|Thank them and restate their question calmly.|Argue back immediately.|Ignore them.|Calm acknowledgement.
            M|Someone's question includes a valid point. What's the best approach?|Admit the valid part and explain what you're doing about it.|Deny everything.|Change the subject.|Honesty builds credibility.
            M|You don't know an answer. What should you say?|I don't have that figure, but I'll publish it this week.|I'm sure it's fine.|Next question.|Admit and follow up.
            F|Thank you for ___ that.|raising|Acknowledging.
            F|If I understand you ___, you're asking about costs.|correctly|Clarifying.
            F|I'd be happy to discuss that ___ afterwards.|further|Deferring.
            X|It's a good question that you asked it.|That's a good question.;It's a good question.|Remove the repeated object.
            A|That's a fair challenge, and we're looking into it.
            T|Make the answer calmer and more professional.|Well, that's just not true, and you clearly haven't read the report.|I understand your concern; the report shows a slightly different picture, which I'm happy to go through with you.;Thank you for raising that; the data suggests otherwise, but let me explain.|Stay calm and respectful.
            O|Put the response in order.|Thank the person for the question.;Restate it to check understanding.;Acknowledge what is valid and answer.;Offer to follow up.|Thank, check, answer, follow up.
            Q|That's actually three questions, so let me answer the first two now, and we can talk about the third one after the session, as it's more technical.|How does the speaker handle the long question?|Answers part now and defers the technical part|Refuses to answer|Answers all three at length|'let me answer the first two now'.
            Q|I won't pretend we got everything right. We didn't consult enough people at the start, and that's a lesson we've learned.|What does the speaker admit?|They didn't consult enough people.|The project was a total failure.|They will cancel the project.|'We didn't consult enough people at the start'.
            D|That's a fair challenge, and I'm glad you raised it.
            W|After your presentation, someone says your plan is far too expensive. Write a calm, professional response.|Thank you for raising that; cost is a very fair concern. If I understand you correctly, you're worried that the budget is too high for the benefits. The initial cost is significant, but our estimates show it would pay for itself within three years. I'd be happy to share the detailed figures with you after the session.|45
            """),
    )
}
