package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 Organizing Thoughts steps 1–10 (lesson ids ot-b2-*). */
internal object B2OrganizingSteps1 {
    val all = listOf(
        A2Step("thesis-statements", "Writing a strong thesis statement", "One clear, arguable, specific sentence", listOf("main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("What a thesis does", "A thesis statement tells the reader exactly what your text will argue. A strong thesis is arguable (someone could disagree), specific (not vague) and focused (it can be supported in the space you have).",
                "✗ Technology has advantages and disadvantages. | Vague: says nothing.", "✓ Although technology has made communication faster, it has reduced the quality of face-to-face relationships among teenagers."),
                Sec("Adding a roadmap", "At B2, a thesis can also preview your main reasons, so the reader knows the structure of your argument.",
                    "Cities should invest in cycling infrastructure because it reduces congestion, improves public health and lowers pollution.")), """
            M|Which is the strongest thesis statement?|Schools should start at ten a.m. because teenagers learn better when they are well rested.|School is an important part of life.|There are many opinions about school times.|Arguable, specific and focused.
            M|Why is 'Pollution is bad' a weak thesis?|Almost nobody would disagree, so there's nothing to argue.|It's too long.|It uses difficult words.|A thesis must be arguable.
            M|Which thesis includes a roadmap of reasons?|Remote work benefits companies because it cuts costs, widens the talent pool and improves retention.|Remote work is becoming more popular.|I will write about remote work.|It previews three reasons.
            M|Which thesis is too broad for a 300-word essay?|The history of education around the world explains all modern problems.|Smartphones should be banned in primary classrooms.|Free school meals improve attendance in rural areas.|Too broad to support.
            F|Although tourism brings income, it ___ local culture unless it is carefully managed.|threatens;damages;harms|A thesis with a clear position.
            X|In this essay I will talk about some things about social media.|Social media companies should be legally responsible for removing false information quickly.;Social media has done more harm than good to teenagers' mental health.|Replace a vague announcement with a clear position.
            T|Make the thesis more specific and arguable.|Exercise is good.|Thirty minutes of daily exercise should be part of every school timetable because it improves concentration and mood.;Companies should give employees paid time to exercise because it reduces sick days.|Specific and arguable.
            T|Add a roadmap of three reasons.|Public transport should be free.|Public transport should be free because it would reduce traffic, cut pollution and help low-income families.|Preview your reasons.
            O|Put the introduction in order, ending with the thesis.|Every year, millions of tonnes of food are wasted.;Much of this waste happens in homes and restaurants.;Some countries have already introduced laws to reduce it.;Governments should require supermarkets to donate unsold food to charities.|Context leading to the thesis.
            P|Write a thesis statement (one sentence) for an essay on 'Should university be free?' that includes your position and two reasons.|University education should be free because it gives talented students from poor families equal opportunities and benefits the whole economy.|15
            P|Write a strong thesis statement with a roadmap for an essay on the effects of working from home.|Working from home improves employees' wellbeing and productivity, but companies must address the risks of isolation and longer working hours.|15
            """),
        A2Step("paragraph-development", "Developing a body paragraph", "Point, explanation, evidence, link", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("The PEEL pattern", "A strong body paragraph has a Point (topic sentence), an Explanation (why it's true), Evidence (an example, statistic or expert view) and a Link (back to your thesis or to the next paragraph).",
                "Point: Cycling lanes make cities safer.", "Explanation: Separating cyclists from cars reduces collisions.", "Evidence: After Paris built new lanes, cycling accidents fell by 30%.", "Link: Safety, then, is a strong reason to invest in cycling."),
                Sec("Common weaknesses", "B2 learners often write a point and then jump to the next idea without explaining or proving it. Each point needs development.",
                    "✗ Exercise is good. Also, it's fun. Also, it's cheap. | Three undeveloped points.", "✓ One point, fully developed.")), """
            M|Which sentence is the best EVIDENCE for 'Reading improves vocabulary'?|A study found that children who read daily learned 50% more new words a year.|Reading is a popular hobby.|Many people enjoy novels.|Specific evidence.
            M|What is the purpose of the LINK sentence?|To connect the paragraph back to the thesis or forward to the next point|To introduce a completely new topic|To repeat the evidence|Links create flow.
            M|What is wrong with: 'Online learning is flexible. It's also cheap. Teachers like it too.'?|The points are listed but not developed.|It's too long.|It has no topic.|Develop each point.
            M|Which is the best EXPLANATION for 'Uniforms reduce bullying'?|When everyone dresses the same, differences in wealth are less visible, so there is less to tease others about.|Uniforms are blue.|Some schools have uniforms.|Explains why.
            F|Point, Explanation, ___, Link.|Evidence;Example|PEEL structure.
            O|Put the paragraph in PEEL order.|Working from home can increase productivity.;Without commuting and office interruptions, employees have more time to concentrate.;A Stanford study found that remote workers completed 13% more tasks.;This suggests that companies should consider flexible arrangements.|Point, explanation, evidence, link.
            O|Put the paragraph in PEEL order.|Tourism can harm local communities.;When too many visitors arrive, prices rise and residents are pushed out.;In Goa, some villages have seen rents triple in a decade.;Therefore, tourism must be managed with residents' needs in mind.|Point, explanation, evidence, link.
            T|Add an explanation and evidence.|Planting trees in cities is beneficial.|Planting trees in cities is beneficial because trees provide shade and lower temperatures. Studies show that streets with trees can be up to five degrees cooler in summer.|Explanation + evidence.
            P|Write a PEEL paragraph supporting the point 'Learning a second language has career benefits.'|Learning a second language has clear career benefits. Employers increasingly work with international clients and value staff who can communicate with them directly. For example, a survey of Indian companies found that bilingual employees earned on average 15% more. Therefore, language learning is an investment in your future, not just a hobby.|44
            P|Write a PEEL paragraph for the point 'Social media can harm teenagers' sleep.'|Social media can seriously harm teenagers' sleep. Notifications and endless scrolling keep young people awake long after they intend to stop. Research has found that teenagers who use their phones in bed sleep about an hour less than those who don't. For this reason, families should consider keeping phones out of bedrooms at night.|45
            """),
        A2Step("evidence-types", "Choosing and using evidence", "Statistics, examples, expert opinion, personal experience", listOf("peec"), THOUGHT_ORGANIZATION,
            listOf(Sec("Types of evidence", "Different evidence persuades in different ways: statistics show scale, specific examples make ideas concrete, expert opinions add authority and personal experience adds a human touch (but is weaker on its own).",
                "Statistic: Over 70% of graduates in the survey found jobs within six months.", "Example: When Kerala introduced the scheme, school attendance rose.", "Expert: According to the WHO, …"),
                Sec("Introducing evidence", "Introduce evidence clearly and explain what it shows. Don't just drop a number into a paragraph.",
                    "According to a 2023 survey, …", "This figure suggests that…", "A clear example of this is…")), """
            M|Which evidence is generally the WEAKEST on its own in an academic essay?|My cousin says it works.|A national survey of 10,000 people|A study published by a university|Personal anecdote is weak alone.
            M|Which type of evidence best shows the SCALE of a problem?|A statistic|A personal story|A quotation from a poem|Statistics show scale.
            M|What should you do after presenting a statistic?|Explain what it shows and how it supports your point.|Move straight to the next topic.|Present another statistic without comment.|Interpret evidence.
            M|Which sentence introduces evidence most effectively?|According to a 2022 government report, air pollution causes over a million deaths a year in India.|Pollution is very bad, a million.|Some people say lots of deaths.|Source + specific figure.
            F|According ___ a recent study, most teenagers sleep less than eight hours.|to|According to + source.
            F|This ___ suggests that the policy has been effective.|figure;statistic;evidence|Interpreting evidence.
            F|A clear ___ of this is the success of the metro in Delhi.|example|Introducing an example.
            X|According a survey, 60% of people agree.|According to a survey, 60% of people agree.|According to.
            T|Improve the use of evidence by adding an introduction and an interpretation.|80% of students use their phones in class.|According to a survey at our school, 80% of students use their phones in class, which suggests that a clearer phone policy is needed.|Introduce + interpret.
            P|Write a short paragraph making the point 'Cycling to work improves health' and support it with two different types of evidence.|Cycling to work can significantly improve health. According to a large British study, people who cycled to work had a 45% lower risk of developing cancer. A clear example is my colleague, who lost eight kilos in a year after leaving his car at home. Such evidence suggests that employers should encourage cycling.|45
            P|Write a sentence introducing an expert opinion and a sentence explaining what it shows, on the topic of screen time.|According to the World Health Organization, children under two should not spend any time in front of screens. This recommendation suggests that early childhood is a particularly important period for real-world interaction.|25
            """),
        A2Step("counterargument-structure", "Structuring counter-arguments", "Opponents argue… / It is true that… / However…", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Why include the other side?", "Acknowledging the opposing view shows that you've considered the issue fully and makes your argument more convincing. You then explain why your position is still stronger.",
                "Opponents argue that… → It is true that… → However, … → Therefore…"),
                Sec("Where to put it", "The counter-argument usually comes after your main arguments, as a separate paragraph before the conclusion. It can also appear briefly inside a paragraph.",
                    "Para 1: introduction + thesis", "Paras 2–3: your arguments", "Para 4: counter-argument + rebuttal", "Para 5: conclusion")), """
            M|What is the purpose of a rebuttal?|To show why the opposing view is weaker than your own|To agree completely with the other side|To change your thesis|Rebuttal answers the objection.
            M|Where is the counter-argument paragraph usually placed?|After your main arguments, before the conclusion|In the first sentence|After the conclusion|Standard essay position.
            M|Which phrase introduces a concession?|It is true that…|In conclusion, …|For instance, …|Concession = admitting part of the other view.
            M|Which rebuttal is strongest?|However, this ignores the evidence that sales actually increased in cities with similar schemes.|However, they are wrong.|But I don't agree.|Evidence-based rebuttal.
            F|___ argue that the scheme is too expensive.|Critics;Opponents|Introducing the other side.
            F|It is ___ that the scheme is expensive. However, …|true|Concession.
            O|Put the counter-argument paragraph in order.|Critics argue that banning cars will hurt local shops.;It is true that some shops may lose customers at first.;However, studies show that pedestrian streets usually attract more shoppers.;Therefore, a car-free centre is likely to benefit businesses in the long run.|Claim, concession, rebuttal, conclusion.
            O|Put the essay plan in order.|Introduction and thesis.;First argument with evidence.;Second argument with evidence.;Counter-argument and rebuttal.;Conclusion.|Argumentative structure.
            X|Some people think it is bad idea but they are wrong.|Some people think it is a bad idea. However, this view ignores…;Opponents argue that it is a bad idea. However, …|Develop the rebuttal; add 'a'.
            P|Write a counter-argument paragraph for the thesis 'Students should be allowed to use phones in class.'|Opponents argue that phones distract students from learning. It is true that some students may use them for games or social media. However, phones can also be powerful learning tools, giving instant access to dictionaries and research. With clear rules, teachers can make sure they are used productively.|40
            P|Write a counter-argument paragraph for the thesis 'Cities should have more parks instead of car parks.'|Critics argue that reducing car parks will make it harder for people to reach shops and offices. It is true that some drivers may be inconvenienced at first. However, cities that have replaced car parks with green spaces have found that people adapt by using public transport, and the parks bring health and environmental benefits for everyone.|45
            """),
        A2Step("signposting", "Signposting longer texts", "First, …; Turning to…; A further point is…; In summary, …", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("What signposts do", "Signposts tell the reader where they are in your text: what's coming, when you change topic and when you're summarising. They are essential in long essays, reports and presentations.",
                "This essay will first examine…, before considering…", "Turning now to the question of cost, …", "Having discussed the advantages, I will now consider…", "In summary, …"),
                Sec("Avoid overuse", "Use signposts at the start of paragraphs and at key transitions — not in every sentence. Too many make writing mechanical.",
                    "✗ Firstly, … Secondly, … Thirdly, … Fourthly, … Fifthly, … | Mechanical.", "✓ A further point… / A related issue… / Finally, …")), """
            M|Which signpost shows a change of topic?|Turning now to the question of cost, …|For example, …|In other words, …|Changing topic.
            M|Which sentence previews the structure of an essay?|This essay will first examine the causes, before considering possible solutions.|There are many causes.|I like this topic.|Preview signpost.
            M|Which phrase introduces a summary?|In summary, …|Furthermore, …|For instance, …|Summarising.
            M|What is the problem with starting every sentence with a signpost?|The writing becomes mechanical and repetitive.|It is grammatically wrong.|It makes the text too short.|Use them at key points only.
            F|___ discussed the benefits, I will now consider the risks.|Having|Having + past participle as a transition.
            F|A ___ point is that the scheme is cheap to run.|further;second;related|Adding a point.
            F|Turning ___ to the environmental impact, …|now|Changing topic.
            O|Put the signposts in a logical order for an essay.|This essay will examine both sides of the debate.;To begin with, the advantages are considerable.;Turning to the disadvantages, …;In summary, …|Preview, first section, transition, summary.
            T|Add a signpost to show a change of topic.|The economic benefits are clear. The social effects are more complicated.|The economic benefits are clear. Turning now to the social effects, the picture is more complicated.;The economic benefits are clear. As for the social effects, they are more complicated.|Transition signpost.
            P|Write an introduction to an essay on 'The effects of tourism' that ends with a sentence previewing the structure.|Tourism is one of the fastest-growing industries in the world, bringing both opportunities and challenges to popular destinations. This essay will first examine the economic benefits of tourism, before considering its effects on the environment and local communities.|32
            P|Write two transition sentences that could start the second and third body paragraphs of an essay about online shopping.|Turning now to the effect on local businesses, the picture is less positive. Having considered the impact on shops, it is also important to examine the environmental cost of deliveries.|25
            """),
        A2Step("cohesion-advanced", "Advanced cohesion: reference and substitution", "this approach, such measures, the former, the latter", listOf("logical-order", "pronouns"), THOUGHT_ORGANIZATION,
            listOf(Sec("Summary nouns", "Refer back to a whole idea with this/these/such + a summarising noun: this approach, these changes, such measures, this trend, this problem.",
                "Many companies now allow staff to work from home. This approach has reduced office costs.", "Prices, rents and taxes have all risen. These increases have hit young families hardest."),
                Sec("Former, latter and other reference", "The former (the first of two) and the latter (the second) avoid repetition. Avoid unclear pronouns: if 'it' could refer to two things, use a noun.",
                    "Students can choose French or German; the latter is more popular.", "✗ The manager spoke to the client and he was angry. | Who was angry?")), """
            M|Which phrase best refers back to 'banning plastic bags, taxing bottles and funding recycling'?|Such measures|This thing|It|A summary noun phrase.
            M|In 'We considered Kochi and Jaipur, but chose the latter', which city did they choose?|Jaipur|Kochi|Both|the latter = the second.
            M|Which sentence has an unclear pronoun?|Ravi told Arun that he had won the prize.|Ravi told Arun that Arun had won the prize.|Ravi told Arun about his own prize.|'he' could be Ravi or Arun.
            M|Which phrase best refers to 'More and more people are moving to cities'?|This trend|These people|That city|A summary noun.
            F|Several cities have introduced congestion charges. ___ measures have reduced traffic by up to 20%.|Such;These|Summary reference.
            F|Coffee and tea are both popular, but the ___ contains less caffeine.|latter|the latter = tea.
            F|Many schools now teach coding. This ___ prepares students for the job market.|approach;change;development|Summary noun.
            X|The teacher spoke to the student and she was upset.|The teacher spoke to the student, who was upset.;The teacher spoke to the student, and the student was upset.|Make the reference clear.
            T|Replace the repetition with a summary noun.|Many people now shop online. People shopping online has caused problems for local shops.|Many people now shop online. This trend has caused problems for local shops.;Many people now shop online. This shift has caused problems for local shops.|Summary noun.
            O|Put the sentences in a cohesive order.|Many farmers in the region have switched to drip irrigation.;This method delivers water directly to the roots of plants.;As a result, it uses up to 60% less water.;Such savings are vital in an area facing drought.|Each sentence refers back to the previous one.
            P|Write three sentences about a change in your city, using a summary noun ('This change…', 'Such…') to connect them.|Last year, the city introduced electric buses on all major routes. This change has noticeably reduced noise and air pollution in the centre. Such improvements have encouraged more people to leave their cars at home.|29
            P|Write two sentences comparing two options using 'the former' and 'the latter'.|Students can choose between an online course and a classroom course. The former is cheaper and more flexible, while the latter offers more interaction with teachers.|20
            """),
        A2Step("information-flow", "Information flow: from known to new", "Start sentences with familiar information", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Given before new", "Readers follow a text more easily when each sentence starts with information they already know (given) and ends with new information. The new information of one sentence often becomes the given information of the next.",
                "The city built a new metro line. The metro line now carries 300,000 passengers a day. These passengers…"),
                Sec("Using the passive and fronting", "Sometimes you need the passive or a different sentence order to keep the familiar information first.",
                    "Scientists discovered a new species of frog. The frog was found in the Western Ghats. (passive keeps 'the frog' first)", "✗ Scientists discovered a new frog. Researchers from Kerala found it in the Western Ghats. | Starts with new information.")), """
            M|Which second sentence flows best after 'The council has approved a new park.'?|The park will be built on the site of the old factory.|Builders from Pune will build it on the old factory site.|An old factory site is where it will be built.|Start with the known 'park'.
            M|Which second sentence flows best after 'Researchers tested a new vaccine.'?|The vaccine was given to 2,000 volunteers.|2,000 volunteers received it.|Volunteers, 2,000 of them, received the vaccine.|Keep the vaccine as the topic.
            M|Why might a writer use the passive for flow?|To keep familiar information at the start of the sentence|To make the text longer|Because the active is always wrong|Passive helps flow.
            M|Which pair of sentences flows best?|Many cities face water shortages. These shortages are often caused by poor planning.|Many cities face water shortages. Poor planning often causes shortages of water.|Water shortages, many cities face. Poor planning causes these.|New → given.
            F|Our company launched a new app last year. The ___ has now been downloaded over a million times.|app|Repeat the known topic.
            O|Put the sentences in an order with good information flow.|In 2010, a young engineer started a small solar company.;The company installed panels on village schools.;These schools were then able to run computers.;The computers gave thousands of children access to online lessons.|Each sentence starts with the previous new information.
            O|Put the sentences in an order with good information flow.|Kerala is famous for its backwaters.;These backwaters are a network of lakes and canals.;The canals were once the main transport routes.;Today, they are used mainly by tourist houseboats.|Given → new chain.
            T|Rewrite the second sentence so it starts with the known information.|A famous architect designed the new library. Over 5,000 people visit it every day.|A famous architect designed the new library. It is visited by over 5,000 people every day.;A famous architect designed the new library. The library now attracts over 5,000 visitors a day.|Start with 'the library'.
            T|Rewrite the second sentence so it starts with the known information.|The company introduced a four-day week. Staff absence fell by 30% after this.|The company introduced a four-day week. This change reduced staff absence by 30%.;The company introduced a four-day week. Following this change, staff absence fell by 30%.|Start with the known idea.
            P|Write four sentences about a local festival, making sure each sentence begins with information from the previous one.|Every January, our town holds a kite festival. The festival attracts thousands of visitors from across the state. These visitors fill the local hotels and restaurants. The extra business is vital for many small family shops.|30
            P|Rewrite this paragraph to improve the flow: 'A new hospital opened last month. Doctors from all over India work at it. Patients from rural areas can now get specialist treatment from these doctors.'|A new hospital opened last month. The hospital employs doctors from all over India. These doctors now provide specialist treatment for patients from rural areas.|21
            """),
        A2Step("discursive-structure", "Organising a discursive text", "Block structure or point-by-point?", listOf("logical-order", "main-idea"), THOUGHT_ORGANIZATION,
            listOf(Sec("Two ways to organise", "Block structure: all the arguments for, then all the arguments against, then your conclusion. Point-by-point: each paragraph covers one aspect, with both sides discussed within it.",
                "Block: Intro → For (1, 2) → Against (1, 2) → Conclusion", "Point-by-point: Intro → Cost (for and against) → Health (for and against) → Conclusion"),
                Sec("Choosing", "Block structure is simpler and suits shorter essays. Point-by-point creates closer comparison and suits longer, more complex topics. Either way, your conclusion should weigh the arguments, not just repeat them.",
                    "Short exam essay → block", "Longer report comparing two policies → point-by-point")), """
            M|What is block structure?|All arguments for, then all against, then a conclusion|Each paragraph discusses one aspect from both sides|No paragraphs at all|Block = grouped by side.
            M|When is point-by-point structure especially useful?|When comparing two options in detail across several aspects|In a very short text|When there is only one argument|Closer comparison.
            M|What should a discursive conclusion do?|Weigh the arguments and give a reasoned view|Introduce new arguments|Copy the introduction|Weigh, don't repeat.
            M|In a point-by-point essay on school uniforms, what might one paragraph cover?|Cost: whether uniforms save or cost families money|All the advantages of uniforms|All the disadvantages of uniforms|One aspect, both sides.
            F|In a ___ structure, all the arguments for are grouped together.|block|Block structure.
            O|Put the block-structure essay in order.|Introduction presenting the issue.;First argument in favour.;Second argument in favour.;Arguments against.;Conclusion weighing both sides.|Block structure.
            O|Put the point-by-point essay on 'City life vs village life' in order.|Introduce the comparison.;Cost of living in each.;Opportunities in each.;Quality of life in each.;Conclusion.|Point-by-point by aspect.
            T|Turn this repetitive conclusion into one that weighs the arguments.|In conclusion, there are advantages and disadvantages of online learning.|In conclusion, although online learning lacks face-to-face contact, its flexibility makes it the better option for working adults.;In conclusion, while online learning can feel isolating, its flexibility and low cost outweigh this disadvantage for most adults.|Weigh the arguments.
            P|Write a plan (in note form or sentences) for a point-by-point essay on 'Should students study abroad?', with three aspects.|Introduction: more students are studying abroad. Paragraph 1 – Education: better facilities abroad, but high-quality courses also exist at home. Paragraph 2 – Cost: expensive fees and living costs, but scholarships are available. Paragraph 3 – Personal growth: independence and new cultures, but loneliness. Conclusion: worthwhile if funding is available.|42
            P|Write a conclusion for a discursive essay on 'Should zoos be closed?' that weighs both sides.|In conclusion, although keeping animals in captivity raises serious ethical concerns, well-managed zoos play an important role in protecting endangered species. Rather than closing all zoos, governments should enforce strict standards and close only those that fail to meet them.|34
            """),
        A2Step("report-structure", "Organising a report", "Headings, findings and recommendations", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("Report sections", "Reports are organised for quick reading: a title, an introduction stating the aim and method, sections with clear headings, and recommendations. Information is grouped by topic, not by the order in which you discovered it.",
                "Introduction → Findings (under headings) → Conclusion → Recommendations"),
                Sec("Grouping findings", "Before writing, sort your notes into categories that become headings. Each section should contain related findings only.",
                    "Notes: queues long, food cold, staff friendly, prices high, menu limited, clean tables", "Headings: Service (queues, staff), Food (temperature, menu), Value (prices), Environment (cleanliness)")), """
            M|What should the introduction of a report include?|The aim of the report and how the information was collected|A detailed list of recommendations|Personal stories|Aim and method.
            M|How should findings be organised?|Grouped by topic under clear headings|In the order you discovered them|Randomly|Group by topic.
            M|Which heading would best group 'long queues, slow service, friendly staff'?|Service|Food|Location|Related findings.
            M|What makes a recommendation effective?|It is specific and linked to a finding.|It is vague, like 'improve things'.|It repeats the introduction.|Specific and linked.
            F|The ___ of this report is to evaluate the new canteen.|aim;purpose|Introduction.
            O|Put the report sections in order.|Introduction stating the aim.;Findings.;Conclusion.;Recommendations.|Report order.
            O|Sort these notes into a logical report order.|Aim: assess the library's opening hours.;Method: survey of 150 students.;Finding: 70% want weekend opening.;Recommendation: open on Saturdays from 10 to 4.|Aim, method, finding, recommendation.
            T|Make this recommendation more specific.|The college should improve the sports facilities.|The college should replace the damaged basketball court and extend the gym's opening hours until 9 p.m.;The college should repair the football pitch and buy new equipment for the gym.|Specific recommendation.
            P|Group these findings under two or three headings and write them as short report sections: 'rooms too hot; Wi-Fi slow; staff helpful; breakfast limited; reception quick'.|Facilities: Several guests found the rooms too hot, and the Wi-Fi was frequently slow. Service: Staff were described as helpful, and check-in at reception was quick. Food: The breakfast menu was considered limited.|28
            P|Write a short introduction for a report on why students are late for morning classes.|The aim of this report is to identify the main reasons why students arrive late for morning classes and to suggest ways of reducing lateness. The information is based on a questionnaire completed by 120 students and interviews with five teachers.|34
            """),
        A2Step("proposal-structure", "Organising a proposal", "Problem, solution, plan, benefits, next steps", listOf("logical-order"), THOUGHT_ORGANIZATION,
            listOf(Sec("The logic of a proposal", "A proposal persuades a decision-maker to act. It moves from a problem (with evidence) to a solution, explains how it would work, shows the costs and benefits, and ends with a clear request.",
                "Problem → Proposed solution → How it would work → Costs and benefits → Request / next steps"),
                Sec("Anticipating questions", "A strong proposal answers the reader's likely questions before they ask: How much? How long? Who will do it? How will we know it worked?",
                    "Include budget, timeline, responsibilities and evaluation.")), """
            M|What should a proposal begin with?|The problem it will solve, with evidence|The budget|The final recommendation only|Problem first.
            M|Why include an evaluation plan?|It shows how you will measure success.|It makes the proposal longer.|It replaces the budget.|Accountability.
            M|Which question should a good proposal answer?|How much will it cost?|What is your favourite colour?|Who wrote the last proposal?|Anticipate practical questions.
            M|What is the best ending for a proposal?|A clear request, such as approval for a three-month trial|A summary of the problem only|A new idea|Clear request.
            F|We ___ that the college introduces a peer-mentoring scheme.|propose;recommend;suggest|Proposing.
            O|Put the proposal sections in order.|The problem and evidence.;The proposed solution.;How it would work.;Costs and benefits.;Request for approval.|Proposal logic.
            O|Put the proposal for a community garden in order.|Many residents have no access to green space.;We propose turning the empty plot behind the school into a community garden.;Volunteers would manage the garden, with tools funded by a small grant.;The garden would provide fresh vegetables and a meeting place.;We ask the council to approve a one-year trial.|Problem → request.
            T|Turn this vague proposal into a specific one.|We should do something about litter in the park.|We propose installing ten new bins and organising a monthly volunteer clean-up in the park.;We propose placing recycling bins at each entrance and holding a monthly clean-up day.|Specific solution.
            P|Write the 'problem' and 'proposed solution' sections of a proposal to reduce paper use in your office or school.|Problem: Our office prints around 5,000 pages a week, most of which are thrown away within days. Proposed solution: We propose moving all internal reports and meeting documents to a shared online system and setting printers to double-sided printing by default.|34
            P|Write the 'costs and benefits' and 'request' sections of a proposal for a weekly yoga class for staff.|Costs and benefits: An instructor would cost 2,000 rupees per session, and the meeting room is free at lunchtime. Regular yoga could reduce stress and sick days. Request: We ask management to fund a three-month trial, after which we will survey staff on its impact.|35
            """),
    )
}
