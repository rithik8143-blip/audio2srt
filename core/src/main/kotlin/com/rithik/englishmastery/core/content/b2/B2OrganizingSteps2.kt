package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 Organizing Thoughts steps 11–20 (lesson ids ot-b2-*). */
internal object B2OrganizingSteps2 {
    val all = listOf(
        A2Step("narrative-pacing", "Pacing a narrative", "Speed up, slow down and build tension", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Fast and slow", "Good storytellers control time. They summarise unimportant periods quickly ('Three weeks passed.') and slow down at key moments with detail, dialogue and short sentences.",
                "Fast: The next few days passed in a blur of meetings.", "Slow: She opened the envelope. Her hands were shaking. One line. 'We regret to inform you…'"),
                Sec("Building tension", "Delay the key information, use sensory details and short sentences, and end paragraphs with a question in the reader's mind.",
                    "There was a knock at the door. Nobody was expected.", "Then she heard it. Footsteps. On the stairs.")), """
            M|Which sentence summarises time quickly?|The following month passed without any news.|The clock ticked slowly as she waited, second by second.|She looked at the door, then at the window.|Summary moves the story on.
            M|Which technique slows down a key moment?|Short sentences and sensory detail|Skipping to the next day|A long summary of several years|Slow down at the climax.
            M|What is an effective way to end a paragraph in a suspenseful story?|With a detail that raises a question|With a complete explanation of everything|With the weather forecast|Keep readers wanting more.
            M|Which opening creates the most tension?|The phone rang at 3 a.m. Nobody ever called at 3 a.m.|I woke up and had breakfast as usual.|It was a normal day in a normal town.|Something unusual.
            F|Three weeks ___ before we heard from him again.|passed;went by|Summarising time.
            O|Put the story moments in order, from setup to climax.|We arrived at the old house after dark.;The front door was unlocked.;Inside, a candle was burning on the table.;Then we heard someone breathing behind the door.|Build to the climax.
            O|Put the paragraph in a suspenseful order.|She reached the top of the stairs.;The door at the end of the corridor was half open.;A light was flickering inside.;She took a breath and pushed it.|Delay, detail, action.
            T|Slow down this key moment with detail and short sentences.|He opened the exam results and saw that he had passed.|He opened the envelope slowly. His heart was racing. He unfolded the paper. Passed. He had passed.;His hands shook as he opened the envelope. One word stood out. Passed.|Slow the climax.
            T|Summarise this slow section in one sentence.|On Monday he worked. On Tuesday he worked. On Wednesday he worked late. On Thursday and Friday he worked too.|He worked late every day that week.;He spent the whole week working late.|Summarise unimportant time.
            P|Write a short paragraph (4–6 sentences) slowing down a tense moment, such as waiting for an important phone call.|The phone sat on the table between us. Nobody spoke. Outside, a dog barked and then fell silent. At exactly nine o'clock, the screen lit up. My mother looked at me. I picked it up.|29
            P|Write two sentences that move a story quickly through several months, followed by one sentence that slows down at an important moment.|The rest of the winter passed quietly. Spring came, and with it, the first tourists. Then, one morning in April, a letter arrived with a stamp I didn't recognise.|24
            """),
        A2Step("argument-evaluation", "Evaluating arguments", "Spotting weak reasoning", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Common weaknesses", "Strong thinkers check arguments for weaknesses: generalising from one example, confusing correlation with causation, attacking the person instead of the argument, presenting only two options when there are more, and appealing to popularity.",
                "My uncle smoked and lived to 90, so smoking isn't harmful. | One example.", "Ice cream sales and drownings rise together, so ice cream causes drowning. | Correlation.", "You can't trust his plan; he failed his exams. | Attacking the person."),
                Sec("Responding politely", "In discussions and essays, point out weaknesses respectfully and explain why the reasoning doesn't hold.",
                    "That's one example, but it may not be typical.", "These two things may be linked, but that doesn't prove one causes the other.")), """
            M|'Everyone is buying this phone, so it must be the best.' What is the weakness?|It assumes popularity proves quality.|It uses a statistic.|It attacks a person.|Appeal to popularity.
            M|'My grandmother never exercised and lived to 95, so exercise is unnecessary.' What is the weakness?|It generalises from one example.|It uses expert evidence.|It considers both sides.|Generalisation.
            M|'Either we ban all cars or the city will be destroyed by pollution.' What is the weakness?|It presents only two options when there are others.|It uses too many statistics.|It's too cautious.|False choice.
            M|'Don't listen to her ideas about the budget; she's only been here a year.' What is the weakness?|It attacks the person instead of the argument.|It gives too much evidence.|It's a fair point.|Attacking the person.
            F|These two things may be ___, but that doesn't prove one causes the other.|linked;connected;related|Correlation vs causation.
            F|That's one example, but it may not be ___.|typical;representative|Questioning generalisation.
            O|Put a polite response to a weak argument in order.|I can see why you think that.;However, your example is just one case.;Research with thousands of people shows a different pattern.;So I don't think we can draw that conclusion.|Acknowledge, identify, counter, conclude.
            X|Students who eat breakfast get better grades, so breakfast makes you clever.|Students who eat breakfast tend to get better grades, but other factors may explain this.;There is a link between breakfast and grades, but it doesn't prove that breakfast causes better grades.|Correct the causal claim.
            T|Rewrite this argument to make it more reasonable.|All teenagers are addicted to their phones.|Many teenagers spend a lot of time on their phones, and some show signs of dependence.;A significant number of teenagers use their phones excessively.|Avoid overgeneralising.
            P|Explain in 2–3 sentences what is wrong with this argument: 'Crime rose after the new mayor was elected, so the mayor caused the increase in crime.'|This argument confuses timing with cause. Crime may have risen for many other reasons, such as unemployment or national trends. To prove the mayor was responsible, we would need evidence that his specific policies led to the increase.|30
            P|Explain in 2–3 sentences what is wrong with this argument: 'Either you support the new road or you don't care about the town's economy.'|This argument presents a false choice. It is possible to care about the economy while opposing the road, for example by preferring better public transport. There are more than two positions on this issue.|28
            """),
        A2Step("summarising-b2", "Summarising complex texts", "Identify the argument, condense and paraphrase", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Steps to a good summary", "1. Read and identify the writer's main argument. 2. Find the key supporting points. 3. Ignore examples, repetitions and minor details. 4. Rewrite in your own words, using reporting verbs. 5. Check that you haven't added your own opinion.",
                "The writer argues that… / She claims… / He concludes that…"),
                Sec("Condensing", "Replace lists with general terms and long explanations with short noun phrases.",
                    "apples, bananas, oranges and mangoes → fruit", "the fact that more and more people are moving to cities → urbanisation", "people who are over sixty-five → older people")), """
            M|What should a summary leave out?|Specific examples and minor details|The main argument|The writer's conclusion|Keep the essentials.
            M|Which is the best condensed version of 'cars, buses, lorries and motorbikes'?|vehicles|transport things|cars and others|General term.
            M|Which reporting verb best introduces a writer's main argument?|argues|shouts|feels like|Neutral reporting verb.
            M|What must a summary NOT include?|Your own opinion|The main points|Reporting verbs|Summaries are neutral.
            F|The writer ___ that cities should invest more in cycling.|argues;claims;contends|Reporting the argument.
            F|'People moving from villages to cities' can be condensed to '___'.|urbanisation;urbanization;migration to cities|Condensing.
            O|Put the summarising steps in order.|Identify the main argument.;Find the key supporting points.;Remove examples and repetition.;Rewrite in your own words.;Check you haven't added your opinion.|Summary process.
            T|Condense this sentence.|Doctors, nurses, pharmacists and paramedics all reported feeling exhausted after the pandemic.|Healthcare workers reported feeling exhausted after the pandemic.;Health workers reported exhaustion after the pandemic.|General term.
            P|Summarise in about 40 words: 'The article claims that four-day working weeks benefit both workers and employers. In trials across several countries, productivity stayed the same or improved, while sick days and staff turnover fell. However, the writer notes that the model may not suit every industry, particularly healthcare and retail.'|The article argues that a four-day week benefits employers and employees, as trials showed stable or higher productivity and less absence and turnover. However, the writer acknowledges that it may be unsuitable for sectors such as healthcare and retail.|30
            P|Summarise in about 30 words: 'Many experts now believe that children learn better through play. When children build, explore and pretend, they develop problem-solving skills, creativity and social abilities that formal lessons cannot easily teach.'|Experts increasingly believe that play helps children learn, developing problem-solving, creativity and social skills that are difficult to teach through formal lessons.|18
            """),
        A2Step("synthesising", "Synthesising several sources", "Connect ideas from different texts into one argument", listOf("logical-order", "main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Synthesis, not a list", "Synthesis means combining information from different sources around your own point, not summarising each source one by one. Group sources by idea, and show where they agree or disagree.",
                "✗ Source A says… Source B says… Source C says… | A list.", "✓ Several studies agree that…, although one survey suggests… | Organised by idea."),
                Sec("Synthesis language", "Use phrases that connect sources: Both… and… suggest…; This is supported by…; In contrast, …; Taken together, …",
                    "Both the WHO and national surveys suggest that…", "This finding is supported by…", "Taken together, these sources indicate that…")), """
            M|What is the main difference between summarising and synthesising?|Synthesis connects several sources around one point.|Synthesis copies each source.|Summarising uses more sources.|Connect, don't list.
            M|Which phrase shows two sources agree?|This finding is supported by…|In contrast, …|However, one study…|Agreement.
            M|How should a synthesis paragraph be organised?|Around ideas, with sources supporting each idea|One source per paragraph, in any order|Alphabetically by author|Idea-led.
            M|Which sentence is an example of synthesis?|Both government data and independent surveys show that cycling has increased since 2020.|The government data says cycling increased.|An independent survey exists.|Combines sources.
            F|Taken ___, these studies suggest that sleep affects memory.|together|Combined conclusion.
            F|This conclusion is ___ by a 2023 survey of teachers.|supported;confirmed;backed up|Agreement.
            O|Put the synthesis paragraph in order.|Air pollution is a major health risk in Indian cities.;Both the WHO and the Health Ministry link it to heart and lung disease.;A recent study in Delhi found hospital visits rose on high-pollution days.;Taken together, these sources show the urgent need for action.|Point, agreeing sources, extra evidence, combined conclusion.
            T|Rewrite this list of sources as a synthesis.|Source A says homework improves results for teenagers. Source B says homework has little effect for young children.|Research suggests that the effect of homework depends on age: while it appears to improve results for teenagers, it has little effect on young children.;The effect of homework seems to vary by age, helping teenagers but having little impact on young children.|Connect the sources.
            P|Synthesise these two sources in 2–3 sentences. Source A: Remote workers report higher job satisfaction. Source B: Remote workers are more likely to feel lonely.|Remote work appears to have mixed effects on wellbeing. While remote workers generally report higher job satisfaction, they are also more likely to feel lonely. Taken together, these findings suggest that companies should combine flexibility with opportunities for social contact.|30
            P|Write a topic sentence that synthesises these findings: tourism created 5,000 jobs; rents doubled in the old town; local festivals now attract international visitors.|Tourism has brought significant economic and cultural benefits to the town, but these have come at a cost for local residents.|15
            """),
        A2Step("presentation-structure", "Structuring a spoken presentation", "Tell them what you'll say, say it, summarise it", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("A clear spoken structure", "Listeners can't re-read, so spoken presentations need very clear structure: an opening that grabs attention, an overview of the main points, signposted sections and a summary with a clear final message.",
                "Opening: a question, story or surprising fact", "Overview: 'I'll cover three areas: …'", "Signposts: 'Moving on to…', 'My second point is…'", "Close: 'To sum up…' + call to action"),
                Sec("The rule of three", "Audiences remember three points far better than seven. Choose your three strongest ideas and support each with one example.",
                    "Three reasons, three examples, one clear message.")), """
            M|Why do presentations need more signposting than written texts?|Listeners can't go back and re-read.|Presentations are always longer.|Signposts are only for spoken English.|Help the listener follow.
            M|What is a good way to open a presentation?|With a surprising fact or a short story|With 'Um, so, I'm going to talk now'|With an apology for being nervous|Grab attention.
            M|Why limit a presentation to about three main points?|Audiences remember fewer points more easily.|Three is a lucky number.|Longer presentations are banned.|The rule of three.
            M|What should the final part of a presentation include?|A summary and a clear final message or call to action|A completely new topic|Detailed statistics not mentioned before|Clear ending.
            F|I'll ___ three main areas today: cost, safety and the environment.|cover;discuss;focus on|Overview.
            F|Moving ___ to my second point, …|on|Signposting.
            O|Put the presentation in order.|Open with a surprising fact.;Give an overview of the three points.;Present each point with an example.;Summarise and give a final message.|Spoken structure.
            T|Rewrite this weak opening to make it engaging.|Hello. Today I will talk about water.|Did you know that Chennai almost ran out of water in 2019? Today, I'll explain why it happened and how we can prevent it.;Imagine turning on your tap and finding nothing. For millions of people, that's reality. Today, I'll talk about the water crisis.|Engaging opening.
            P|Write the opening and overview of a short presentation on 'Why everyone should learn first aid'.|Imagine someone collapses in front of you. Would you know what to do? Most people wouldn't. Today, I'll cover three things: why first aid matters, how easy it is to learn and where you can take a course.|30
            P|Write the conclusion of a presentation on reducing plastic waste, with a summary and a call to action.|To sum up, plastic waste is harming our oceans, our health and our wildlife, but simple changes can make a real difference. So here's my challenge: for one week, refuse every single-use plastic bag. Small steps, taken together, can change everything.|30
            """),
        A2Step("register-audience", "Adapting to your audience and purpose", "Formal, neutral or informal?", listOf("logical-order"), STYLE,
            listOf(Sec("Who, why, where", "Before writing, ask: Who will read this? What do I want them to do or feel? Where will it appear? The answers decide your register, length and structure.",
                "Email to a manager: neutral–formal, clear purpose first", "Message to a friend: informal, personal", "Report for a committee: formal, impersonal, headings"),
                Sec("Features of register", "Formal: full forms, passive, nominalisation, no slang. Informal: contractions, phrasal verbs, direct questions, exclamations. Neutral: clear and polite, suitable for most work emails.",
                    "Formal: We regret to inform you that the event has been postponed.", "Informal: Bad news – the party's off!", "Neutral: Unfortunately, the event has been postponed.")), """
            M|Which sentence suits a formal letter to a company?|I would be grateful if you could send me further information.|Send me more info, thanks!|Can you give me some stuff about it?|Formal request.
            M|Which sentence suits a message to a close friend?|Fancy grabbing a coffee later?|I would like to invite you to consume a beverage.|Please confirm your attendance at the coffee meeting.|Informal.
            M|What is the first thing to consider before writing?|Who will read it and why|How many difficult words you know|How long it can be|Audience and purpose.
            M|Which feature is typical of formal writing?|Passive structures and nominalisation|Exclamation marks and slang|Contractions and emojis|Formal features.
            F|We ___ to inform you that your application was unsuccessful.|regret|Formal phrase.
            F|The party's been ___ off because of the rain. (informal)|called|'call off' = cancel (informal).
            X|Dear Sir, Hey, I want a refund ASAP!|Dear Sir or Madam, I would like to request a refund as soon as possible.;Dear Sir or Madam, I am writing to request a refund as soon as possible.|Match register to a formal letter.
            O|Put the planning questions in a logical order.|Who is my reader?;What is my purpose?;What register is appropriate?;How should I structure the text?|Plan before writing.
            T|Rewrite this informal message in a neutral, professional style.|Hey, can't make the meeting tomorrow, something's come up. Sorry!|I'm sorry, but I won't be able to attend tomorrow's meeting because something urgent has come up.;Unfortunately, I won't be able to attend tomorrow's meeting due to an urgent matter. Apologies for the inconvenience.|Neutral register.
            T|Rewrite this formal sentence in an informal style for a friend.|We regret to inform you that the excursion has been cancelled due to adverse weather conditions.|Bad news – the trip's been cancelled because of the weather!;Sorry, the trip's off because of the bad weather.|Informal register.
            P|Write the same news (your team won a regional award) in two versions: one formal sentence for a company announcement and one informal message to a friend.|Formal: We are delighted to announce that our customer service team has won the Regional Excellence Award. Informal: Guess what? Our team won the regional award last night – I can't believe it!|28
            """),
        A2Step("prioritising-information", "Prioritising information", "Most important first: the inverted pyramid", listOf("main-idea", "logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("The inverted pyramid", "News reports, emails and summaries for busy readers put the most important information first, then supporting details, then background. If the reader stops early, they still get the key message.",
                "Top: What happened / what you need (the essentials)", "Middle: Important details", "Bottom: Background and less important information"),
                Sec("BLUF: bottom line up front", "In workplace emails, state your conclusion or request in the first sentence or two. Explain afterwards.",
                    "✗ I've been thinking about the schedule, and there are several factors… (request in paragraph 3)", "✓ Could we move the launch to 15 May? Here's why: …")), """
            M|In the inverted pyramid, what comes first?|The most important information|Background history|Minor details|Most important first.
            M|Which email opening follows 'bottom line up front'?|Could you approve an extra 50,000 rupees for the project? The details are below.|I've been thinking about the project budget for a while now.|As you know, budgets are often complicated.|Request first.
            M|Why do news reports put key facts in the first paragraph?|Many readers only read the beginning.|It's a legal requirement.|Background is always boring.|Readers skim.
            M|Which information belongs at the bottom of a news report about a bridge closure?|The history of the bridge since 1950|When and why the bridge is closed|Alternative routes for drivers|Background last.
            F|Bottom ___ up front: state your main point first.|line|BLUF.
            O|Put the news report information in inverted-pyramid order.|The main bridge into the city will close for repairs from Monday.;Engineers found cracks during a routine inspection.;Drivers are advised to use the ring road.;The bridge was built in 1965 and last repaired in 2001.|Most important → background.
            O|Put the email in BLUF order.|Could we postpone Friday's workshop to next Tuesday?;The trainer is ill and can't travel this week.;She has confirmed she is available on Tuesday.;Let me know if this works for your team.|Request, reason, details, close.
            T|Rewrite the email opening so the request comes first.|I hope you're well. As you know, the team has been very busy, and several people have been working late. I was wondering if we could hire a temporary assistant.|Could we hire a temporary assistant for the next two months? The team has been very busy, and several people have been working late.;I'd like to request a temporary assistant for the team. Several people have been working late to keep up.|Request first.
            P|Write the first two sentences of a news report about a local school winning a national science competition. Put the most important information first.|Students from Green Valley School in Pune have won the National Young Scientists Competition with a low-cost water filter. The team of four sixteen-year-olds beat over 200 schools from across the country.|25
            P|Write a short work email (3–4 sentences) using 'bottom line up front' to ask your manager for a day off next Friday.|Could I take next Friday off as annual leave? My sister is getting married that weekend, and I need to travel on Friday morning. I'll make sure my reports are finished by Thursday, and Neha has agreed to cover any urgent calls.|30
            """),
        A2Step("problem-analysis", "Analysing a problem in depth", "Symptoms, root causes and solutions", listOf("cause-effect"), THOUGHT_ORGANIZATION,
            listOf(Sec("Symptoms vs root causes", "A symptom is what you can see; a root cause is why it happens. Solutions that only treat symptoms rarely last. Ask 'Why?' several times to reach the root cause.",
                "Symptom: Staff are always late.", "Why? Buses are unreliable. Why? There's only one route. Root cause: poor transport links.", "Solution: a company shuttle bus, not stricter rules."),
                Sec("Organising an analysis", "Describe the problem and its effects, identify causes (distinguishing main and contributing causes), propose solutions linked to each cause and evaluate them.",
                    "Problem → Effects → Causes → Solutions → Evaluation")), """
            M|What is a root cause?|The underlying reason a problem happens|The most visible sign of a problem|The cheapest solution|Underlying reason.
            M|Students are failing a course. Which is most likely a ROOT cause rather than a symptom?|The course materials are too advanced for the level.|Students get low marks.|Students look unhappy in class.|Root cause explains why.
            M|Why do solutions that treat only symptoms often fail?|The underlying cause remains, so the problem returns.|They are too expensive.|They are always illegal.|Treat the cause.
            M|What technique helps find the root cause?|Asking 'Why?' several times|Ignoring the problem|Choosing the first solution you think of|The five whys.
            F|A ___ is what you can see; a root cause is why it happens.|symptom|Symptom vs cause.
            F|Poor lighting is a ___ factor, but the main cause is speeding.|contributing|Main vs contributing causes.
            O|Put the 'why' chain in order, from symptom to root cause.|The shop is losing customers.;Customers wait too long at the checkout.;There are only two staff on weekends.;The weekend staff budget was cut last year.|Symptom → root cause.
            O|Put the problem analysis in order.|Describe the problem and its effects.;Identify the main and contributing causes.;Propose solutions linked to the causes.;Evaluate the solutions.|Analysis structure.
            T|Rewrite this solution so that it addresses the root cause.|Problem: Students are late because the first bus arrives at 9.05. Solution: Punish late students.|Problem: Students are late because the first bus arrives at 9.05. Solution: Ask the bus company to run an earlier service, or start lessons at 9.15.;Solution: Arrange an earlier bus or move the start of lessons to 9.15.|Address the cause.
            P|Analyse this problem in 3–4 sentences: 'Many customers leave our website without buying anything.' Give a possible root cause and a matching solution.|Many customers leave the website at the payment stage. When asked why, several said the checkout requires them to create an account. The root cause, therefore, is a complicated payment process rather than a lack of interest. Offering a guest checkout would likely solve the problem.|35
            P|Use 'Why?' three times to find a root cause for this problem: 'Our team keeps missing deadlines.'|Why do we miss deadlines? Because tasks are finished late. Why are they finished late? Because people are working on too many projects at once. Why? Because there is no system for prioritising work, so the root cause is poor planning.|30
            """),
        A2Step("decision-structure", "Structuring a decision", "Criteria, options, comparison, recommendation", listOf("comparison"), THOUGHT_ORGANIZATION,
            listOf(Sec("A clear decision process", "When you have to recommend a choice, first state the criteria (what matters most), then present the options, compare them against the criteria and finally recommend one, explaining why.",
                "Criteria: cost, location, size", "Options: Office A, Office B, Office C", "Comparison: table or paragraphs", "Recommendation: Office B, because it best meets our top priority (location)."),
                Sec("Weighting criteria", "Not all criteria are equally important. Say which matters most, so your recommendation is clearly justified even if the chosen option isn't best in every way.",
                    "Although Office C is cheaper, location is our main priority, so Office B is recommended.")), """
            M|What should come first when structuring a decision?|The criteria you will use to judge the options|The final recommendation|A list of personal preferences|Criteria first.
            M|Why should you say which criterion matters most?|It justifies choosing an option that isn't best in every way.|It makes the text longer.|It isn't necessary.|Weighted criteria.
            M|Which sentence gives a well-justified recommendation?|Although B costs more, it is recommended because it best meets our main priority: safety.|B is recommended because I like it.|All options are fine.|Linked to criteria.
            M|Which is a criterion rather than an option?|Distance from the station|The hotel on MG Road|Option A|Criteria are standards.
            F|Our main ___ is cost, followed by location.|priority;criterion|Weighting criteria.
            F|___ Option A is cheaper, Option B offers better value.|Although;While;Whereas|Concession in a recommendation.
            O|Put the decision process in order.|State the criteria and their importance.;Describe the options.;Compare the options against the criteria.;Recommend one option and justify it.|Decision structure.
            O|Put the paragraph in order.|We need a new laptop for the design team.;Our key criteria are screen quality, speed and price.;Model X has the best screen but is the most expensive.;Model Y is slightly slower but much cheaper.;Since screen quality is our top priority, Model X is recommended.|Need, criteria, options, recommendation.
            T|Rewrite this recommendation so it is justified by criteria.|We should choose the second venue.|We should choose the second venue because it is the closest to the station, which is our main priority, and it fits within our budget.;The second venue is recommended because it best meets our two key criteria: location and price.|Link to criteria.
            P|You must choose between two courses (an evening course and an online course). Write a short paragraph stating your criteria, comparing the options and recommending one.|My main criteria are flexibility and the chance to practise speaking. The evening course offers regular speaking practice with a teacher, but the fixed times clash with my work. The online course is completely flexible, but it has little speaking practice. Since flexibility is my top priority, I would choose the online course and join a conversation club.|45
            P|Write a recommendation sentence for choosing a team leader, linked to the most important criterion.|Although Rahul has more experience, Meena is recommended for the role because communication is our most important criterion, and she has consistently shown the strongest skills in this area.|20
            """),
        A2Step("editing-revising", "Editing and revising your writing", "From first draft to final version", listOf("logical-order", "main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Revise, then edit", "Revising means improving the content and structure: Is the argument clear? Is anything missing or irrelevant? Is the order logical? Editing means correcting language: grammar, vocabulary, punctuation and spelling. Do revision first.",
                "Revise: move, add, delete paragraphs", "Edit: fix tenses, articles, word choice"),
                Sec("A checklist", "Read your text aloud or after a break. Check one thing at a time: thesis → paragraphs → links → sentences → accuracy.",
                    "Does every paragraph support my thesis?", "Have I used a variety of linkers?", "Have I checked my usual mistakes (articles, prepositions, tenses)?")), """
            M|What is the difference between revising and editing?|Revising improves content and structure; editing corrects language.|They are exactly the same.|Editing happens before writing.|Two stages.
            M|What should you do first after finishing a draft?|Check whether the overall argument and structure work.|Check every comma.|Count the words.|Revise before editing.
            M|Which question is a revision question?|Does this paragraph support my thesis?|Is this verb in the right tense?|Is 'recieve' spelt correctly?|Content and structure.
            M|Why is it useful to take a break before revising?|You see your writing more objectively.|It makes the text shorter.|It's a rule in exams.|Fresh eyes.
            F|Before editing grammar, ___ the structure of your argument.|revise;check;review|Revise first.
            X|I recieved you're email yesterday and I will reply it soon.|I received your email yesterday and will reply to it soon.;I received your email yesterday, and I will reply to it soon.|Spelling, your/you're, 'reply to'.
            X|The informations in the report are very usefull.|The information in the report is very useful.|Uncountable 'information'; spelling.
            O|Put the editing process in order.|Check that the thesis is clear.;Check each paragraph supports it.;Check the links between paragraphs.;Check grammar, vocabulary and spelling.|From big to small.
            T|Revise this paragraph by removing the irrelevant sentence.|Cycling to work saves money. You don't pay for fuel or parking. My bicycle is red. It also keeps you fit.|Cycling to work saves money, as you don't pay for fuel or parking. It also keeps you fit.;Cycling to work saves money because you don't pay for fuel or parking, and it also keeps you fit.|Remove irrelevant information.
            P|Edit this text, correcting all the errors: 'Last year I have visited Jaipur with my freinds. We was very impress by the forts and we buyed many souvenir.'|Last year I visited Jaipur with my friends. We were very impressed by the forts, and we bought many souvenirs.|15
            P|Write three questions you would use to revise (not edit) an essay before submitting it.|Does my introduction contain a clear thesis? Does every paragraph support that thesis with evidence? Does my conclusion answer the essay question rather than simply repeating the introduction?|23
            """),
    )
}
