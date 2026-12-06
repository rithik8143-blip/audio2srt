package com.rithik.englishmastery.core.content.b2

/** B2 examination bank: sentence construction, organizing thoughts, vocabulary and listening (never used in lessons). */
internal object B2ExamSkills {
    const val SENTENCE = """
        C|The festival was cancelled. The organisers had sold thousands of tickets.|The festival was cancelled even though the organisers had sold thousands of tickets.;Although the organisers had sold thousands of tickets, the festival was cancelled.;Despite having sold thousands of tickets, the organisers cancelled the festival.|Concession.
        C|She completed her training. She was offered a permanent contract.|Having completed her training, she was offered a permanent contract.;After completing her training, she was offered a permanent contract.|Earlier action → having + pp.
        C|The bridge was designed by a young engineer. It has won several awards.|Designed by a young engineer, the bridge has won several awards.;The bridge, which was designed by a young engineer, has won several awards.|Participle or relative clause.
        C|I applied for eight jobs. Two of them invited me for an interview.|I applied for eight jobs, two of which invited me for an interview.|Quantifier + of which.
        C|We interviewed forty farmers. Most of them had never used a smartphone.|We interviewed forty farmers, most of whom had never used a smartphone.|Quantifier + of whom.
        C|He didn't know anyone in the city. He felt lonely at first.|Not knowing anyone in the city, he felt lonely at first.;Because he didn't know anyone in the city, he felt lonely at first.|Negative participle for a reason.
        C|The museum attracts thousands of visitors. It is located in an old palace.|Located in an old palace, the museum attracts thousands of visitors.;The museum, which is located in an old palace, attracts thousands of visitors.|Participle or relative clause.
        C|We had just started eating. Then the power went off. (No sooner)|No sooner had we started eating than the power went off.|No sooner had… than…
        C|She is an excellent singer. She also writes her own songs. (Not only)|Not only is she an excellent singer, but she also writes her own songs.|Not only + inversion.
        C|I didn't realise the danger until I saw the news. (Only when)|Only when I saw the news did I realise the danger.|Only when + inversion.
        C|I respect his experience. I can't agree with his plan. (Much as)|Much as I respect his experience, I can't agree with his plan.|Much as = although.
        C|The rent is high. The location is perfect. (Although)|Although the rent is high, the location is perfect.;The location is perfect, although the rent is high.|Concession.
        C|Prices rose. This was because demand increased. (result from)|The rise in prices resulted from an increase in demand.;Rising prices resulted from increased demand.|result from = be caused by.
        C|The factory closed. Hundreds of people lost their jobs. (lead to)|The closure of the factory led to the loss of hundreds of jobs.;The factory's closure led to hundreds of job losses.|lead to + noun.
        C|You might need more information. Please contact us. (Should)|Should you need more information, please contact us.|Inverted conditional.
        C|I didn't know it was your birthday. I didn't buy a present. (Had)|Had I known it was your birthday, I would have bought a present.|Inverted third conditional.
        C|She didn't take the job in Delhi. She isn't living there now.|If she had taken the job in Delhi, she would be living there now.|Mixed conditional.
        C|I regret not learning to swim. (I wish)|I wish I had learnt to swim.;I wish I had learned to swim.|wish + past perfect.
        C|People say that the temple is over a thousand years old. (The temple)|The temple is said to be over a thousand years old.|Subject + passive + to-infinitive.
        C|Someone is repairing our roof this week. (Our roof)|Our roof is being repaired this week.|Present continuous passive.
        C|My friend fixed my laptop for me. (I had)|I had my laptop fixed by my friend.;I had my friend fix my laptop.|Causative have.
        C|'I didn't break the vase,' the boy said. (deny)|The boy denied breaking the vase.;The boy denied having broken the vase.|deny + -ing.
        C|'You really must try the fish curry,' she told us. (urge)|She urged us to try the fish curry.|urge + object + to.
        C|The more people use cars, the worse the air becomes. Write it with 'The more…, the…'. (Use 'drive'.)|The more people drive, the worse the air becomes.;The more people drive, the more polluted the air becomes.|Parallel comparatives.
        C|The new laptop is fast. The old one was much slower. (nowhere near as)|The old laptop was nowhere near as fast as the new one.|nowhere near as … as.
        T|Rewrite with a cleft sentence to emphasise 'the price'.|The price shocked me.|What shocked me was the price.;It was the price that shocked me.|Cleft for focus.
        T|Rewrite with an it-cleft to correct the information: 'Did Raj book the hotel?' (No, Sara did.)|Sara booked the hotel.|It was Sara who booked the hotel.;It was Sara that booked the hotel.|It-cleft.
        T|Begin with 'Rarely'.|We rarely get such good weather in April.|Rarely do we get such good weather in April.|Inversion after rarely.
        T|Begin with 'Little'.|He didn't realise how important the meeting was.|Little did he realise how important the meeting was.|Little + did + subject.
        T|Shorten the relative clause.|Passengers who are travelling to Goa should go to platform 4.|Passengers travelling to Goa should go to platform 4.|Reduced relative (active).
        T|Shorten the relative clause.|The goods that were damaged in transit will be replaced.|The goods damaged in transit will be replaced.|Reduced relative (passive).
        T|Make the sentence formal with a preposition before 'which'.|That's the company I work for.|That's the company for which I work.|Preposition + which.
        T|Nominalise to make it formal.|Because the roads were icy, the race was postponed.|The race was postponed because of the icy conditions on the roads.;Due to icy road conditions, the race was postponed.|Formal noun phrase.
        T|Hedge the claim.|Social media makes teenagers depressed.|Social media may contribute to depression in some teenagers.;There may be a link between social media use and depression in teenagers.|Hedged claim.
        T|Rewrite with 'It is believed that'.|People believe that the painting was stolen in 1980.|It is believed that the painting was stolen in 1980.|Impersonal passive.
        T|Rewrite starting with 'The painting'.|People believe that the painting was stolen in 1980.|The painting is believed to have been stolen in 1980.|Past passive infinitive.
        T|Rewrite with 'unless'.|If we don't leave now, we'll miss the train.|Unless we leave now, we'll miss the train.;Unless we leave now, we will miss the train.|unless = if not.
        T|Rewrite with 'provided that'.|You can borrow my notes, but only if you return them tomorrow.|You can borrow my notes provided that you return them tomorrow.|provided that = only if.
        T|Rewrite with 'so as not to'.|We whispered because we didn't want to wake the children.|We whispered so as not to wake the children.|Negative purpose.
        T|Rewrite with 'By the time'.|We reached the stadium. The match had already finished.|By the time we reached the stadium, the match had already finished.|Past perfect with by the time.
        T|Avoid the repetition.|I wanted to go to the party, but I wasn't able to go to the party.|I wanted to go to the party, but I wasn't able to.|Ellipsis after to.
        T|Rewrite with 'There's no point in'.|It's useless to call him; he never answers.|There's no point in calling him; he never answers.|There's no point in + -ing.
        T|Rewrite with 'It's worth'.|You should see the sunset from the hill; it's beautiful.|It's worth seeing the sunset from the hill.;It's worth watching the sunset from the hill.|It's worth + -ing.
        T|Rewrite with a modal of deduction.|I'm sure he forgot about the meeting.|He must have forgotten about the meeting.|must have + pp.
        T|Rewrite with a modal of deduction.|It's impossible that she wrote this; she doesn't speak Spanish.|She can't have written this; she doesn't speak Spanish.;She couldn't have written this; she doesn't speak Spanish.|can't have + pp.
        T|Report with 'apologise'.|'I'm sorry I forgot your birthday,' he said to me.|He apologised for forgetting my birthday.;He apologised to me for forgetting my birthday.|apologise for + -ing.
        T|Report with 'remind'.|'Don't forget to bring your passport,' she told me.|She reminded me to bring my passport.|remind + object + to.
        T|Rewrite with 'I'd rather'.|Please don't park in front of my gate.|I'd rather you didn't park in front of my gate.|would rather + past simple.
        T|Combine into one clear sentence around one main clause.|The library was founded in 1902. It holds rare manuscripts. It is open to the public. It is in the old town.|Founded in 1902, the library in the old town, which holds rare manuscripts, is open to the public.;The library in the old town, founded in 1902, holds rare manuscripts and is open to the public.|One main clause with attached details.
        X|Having finished the exam, the teacher collected our papers.|Having finished the exam, we handed our papers to the teacher.;When we had finished the exam, the teacher collected our papers.|The participle's subject must match.
        X|The proposal which we discussed it yesterday was approved.|The proposal which we discussed yesterday was approved.|No extra object pronoun.
        X|She has three cousins, all of them live abroad.|She has three cousins, all of whom live abroad.|Use of whom to join.
        X|I don't know where does she work.|I don't know where she works.|Statement order in noun clauses.
        X|What do we need is more volunteers.|What we need is more volunteers.|Statement order in what-clauses.
        X|Rarely we see such dedication.|Rarely do we see such dedication.|Inversion after rarely.
        X|No sooner I had arrived than the meeting started.|No sooner had I arrived than the meeting started.|Inversion after no sooner.
        X|Although she was ill, but she came to work.|Although she was ill, she came to work.;She was ill, but she came to work.|Don't combine although and but.
        X|Despite to have a map, we got lost.|Despite having a map, we got lost.|Despite + -ing.
        X|The increase of crime worries residents.|The increase in crime worries residents.|an increase in.
        X|This research proves that everyone loves chocolate.|This research suggests that many people enjoy chocolate.;This research indicates that most people enjoy chocolate.|Avoid overclaiming.
        X|He is thought to escape last night.|He is thought to have escaped last night.|to have + pp for the past.
        X|Unless the weather doesn't improve, we'll cancel the picnic.|Unless the weather improves, we'll cancel the picnic.;If the weather doesn't improve, we'll cancel the picnic.;Unless the weather improves, we will cancel the picnic.|unless = if not.
        X|If I had listened to you, I wouldn't be in trouble yesterday.|If I had listened to you, I wouldn't have been in trouble yesterday.;If I had listened to you, I wouldn't be in trouble now.|Match the time reference.
        X|We left early in order to not miss the bus.|We left early in order not to miss the bus.;We left early so as not to miss the bus.|in order not to.
        X|By the time we will arrive, the shop will be closed.|By the time we arrive, the shop will be closed.;By the time we arrive, the shop will have closed.|Present after by the time for the future.
        X|I asked him to help me, and he did it so.|I asked him to help me, and he did so.;I asked him to help me, and he did.|do so / ellipsis.
        X|Is important to book in advance.|It is important to book in advance.;It's important to book in advance.|Preparatory it.
        X|The new phone is more faster than the old one.|The new phone is faster than the old one.;The new phone is much faster than the old one.|No more with -er.
        X|She suggested to go to the beach.|She suggested going to the beach.;She suggested that we go to the beach.|suggest + -ing or that.
        X|He should have been tell about the change.|He should have been told about the change.|Passive: been + past participle.
        X|It must be rained last night; the ground is wet.|It must have rained last night; the ground is wet.|must have + pp for the past.
        A|Having lived abroad for years, she found it hard to settle back home.
        A|Not only did the plan fail, but it also cost the company millions.
        A|What worries me most is the lack of affordable housing.
        A|The documents attached to this email should be read before the meeting.
        A|Had we known about the strike, we would have changed our plans.
        A|It is widely believed that the economy will recover next year.
        A|The more carefully you plan, the fewer problems you will face.
        A|She has four sisters, none of whom live in the same city.
        A|Under no circumstances should passengers leave their bags unattended.
        A|Despite having very little money, they managed to travel widely.
        A|The house needs repainting before we can sell it.
        A|I'd rather you didn't mention this to anyone at work.
        A|By the time the rescue team arrived, the storm had passed.
        A|There is no point in worrying about things you cannot change.
        M|Which sentence is the most formal?|The committee has decided to postpone the event due to unforeseen circumstances.|We've had to put the event off because something came up.|The event's off, sorry!|Formal register.
        M|Which sentence best avoids repetition?|I hoped she would come, and she did.|I hoped she would come, and she did come to the party she was invited to.|I hoped she would come, and she came she did.|Ellipsis.
        M|Which sentence is the clearest?|Built in 1850 and restored in 2010, the station is one of the oldest in the country.|The station built in 1850 and it was restored in 2010 and it is one of the oldest.|Built in 1850, restored in 2010, oldest in the country, the station.|One main clause.
        M|Which sentence is appropriately hedged?|The results suggest that the new method may improve learning.|The results prove that the new method always improves learning.|The new method is the best method ever.|Cautious academic claim.
        M|Which sentence uses a participle clause correctly?|Feeling unwell, she left the meeting early.|Feeling unwell, the meeting was left early.|Felt unwell, she left the meeting early.|Correct subject and form.
        M|Which sentence uses inversion correctly?|Only later did we discover the truth.|Only later we did discover the truth.|Only later discovered we the truth.|Only + did + subject.
        M|Which sentence uses a cleft correctly?|It was the noise that kept me awake.|It was the noise kept me awake that.|What kept me awake it was the noise.|It + be + focus + that.
        M|Which sentence uses nominalisation?|The introduction of the new policy caused confusion.|They introduced the new policy and people got confused.|People got confused when they introduced it.|Noun phrase as subject.
        M|Which sentence is correct?|The man whose wallet I found gave me a reward.|The man who's wallet I found gave me a reward.|The man which wallet I found gave me a reward.|whose = possession.
        M|Which sentence varies rhythm most effectively?|For months we planned every detail, booked every ticket and checked every forecast. Then it snowed.|We planned. We booked. We checked. It snowed.|We planned every detail and booked every ticket and checked every forecast and then it snowed.|Long build-up, short ending.
        W|Write two sentences about a change in your town, using a participle clause and a reduced relative clause.|Having been closed for years, the old cinema has finally reopened. People living nearby are delighted to have somewhere to go in the evenings.|16
        W|Write two sentences describing a difficult decision, using 'Much as' and 'Despite'.|Much as I love my hometown, I have decided to move to Bengaluru for work. Despite feeling nervous, I am excited about the new opportunity.|16
        W|Write two formal sentences for a letter, using an inverted conditional (Should… or Had…).|Should you require any further information, please do not hesitate to contact me. Had I received your email earlier, I would have replied immediately.|16
        W|Write two sentences about a past mistake, using a mixed conditional and 'I wish'.|If I had saved money when I was younger, I would own a house now. I wish I had listened to my parents' advice.|16
        W|Write two sentences emphasising information with cleft sentences.|What I enjoy most about my job is the variety. It was my first manager who encouraged me to apply for it.|14
        W|Write two dramatic sentences about an experience, using inversion.|Never have I been so frightened as during that storm. Hardly had we reached the shelter when the roof of the house collapsed.|16
        W|Write two sentences reporting what people said, using different reporting verbs.|My doctor advised me to take more exercise. My friend suggested joining a yoga class with her.|12
        W|Write two hedged sentences about the effects of online shopping.|Online shopping may have contributed to the closure of some local shops. Young people tend to buy more online than older generations.|16
        W|Write two sentences speculating about why a colleague hasn't arrived, using modals of deduction.|She might have missed her train because of the strike. She can't have forgotten the meeting, as we discussed it yesterday.|16
        W|Write one long, clear sentence describing a famous building, combining at least four pieces of information.|Built in the seventeenth century and visited by millions every year, the Taj Mahal, which was commissioned by an emperor in memory of his wife, is one of the most famous buildings in the world.|25
        W|Write two sentences about a trend, using two different cause-effect verbs.|The growth of online learning has led to a decline in some traditional evening classes. This change has resulted from busier lifestyles and cheaper internet access.|18
        W|Write two sentences giving advice, using 'It's worth…' and 'There's no point in…'.|It's worth arriving early at the museum to avoid the queues. There's no point in taking a car, because parking is very difficult.|16
        W|Write two sentences comparing your life now with five years ago, using a modifier and 'the more…, the…'.|I'm considerably busier now than I was five years ago. The more responsibility I have, the less free time I seem to get.|16
        W|Write two sentences about a building or project using advanced passive forms.|A new hospital is being built near the station. It is expected to be completed by the end of next year.|14
        W|Write two sentences using purpose structures ('so as to', 'so that').|I left home early so as to avoid the traffic. I also took my laptop so that I could work on the train.|16
    """

    const val ORGANIZING = """
        O|Put the argumentative paragraph in order.|Cities should invest more in public libraries.;Libraries provide free access to books, internet and quiet study space.;For many students from small homes, this is the only place they can study properly.;Some argue that libraries are outdated in the digital age.;However, their role as community learning centres is more important than ever.|Claim, explanation, evidence, counter-argument, rebuttal.
        O|Put the report in order.|This report evaluates the new flexible working policy.;It is based on a survey of 300 employees.;Most staff said their productivity had improved.;However, some managers found it harder to arrange meetings.;It is recommended that the policy be continued, with two fixed team days per week.|Aim, method, finding, problem, recommendation.
        O|Put the proposal in order.|Many students struggle to find quiet places to study on campus.;We propose converting the unused basement into a silent study room.;The room would be open from 7 a.m. to 11 p.m.;The cost would be covered by the student union budget.;We request approval to begin work next term.|Problem, solution, details, cost, request.
        O|Put the discursive essay in order.|Social media has transformed how young people communicate.;Supporters argue that it helps them stay connected and express themselves.;Critics, however, link it to anxiety and poor sleep.;Research suggests the effect depends on how it is used.;On balance, education about healthy use matters more than bans.|Topic, for, against, nuance, conclusion.
        O|Put the formal complaint in order.|I am writing to complain about the delayed delivery of my order.;The order was placed on 2 May and was due on 5 May.;Despite three calls, it has still not arrived.;As a result, I have had to buy the item elsewhere.;I would therefore like a full refund within seven days.|Purpose, facts, history, consequence, request.
        O|Put the story in order.|The train was already moving when Arjun jumped on.;He found a seat next to an elderly woman reading a newspaper.;When she lowered the paper, he froze.;It was his primary school teacher, whom he hadn't seen for twenty years.;They talked all the way to Mumbai.|Setting, action, tension, revelation, resolution.
        O|Put the problem-solution text in order.|Many small shops in our town have closed in recent years.;The main cause is competition from online retailers.;High rents in the town centre have also played a part.;One solution would be lower rents for independent shops.;The council could also organise regular local markets.|Problem, main cause, contributing cause, solution 1, solution 2.
        O|Put the review in order.|The new café on Lake Road has been open for a month.;Its main attraction is a menu of regional breakfasts.;The dosas are excellent, and the coffee is strong.;However, service can be slow at weekends.;Overall, it's well worth a visit on a weekday morning.|Introduction, focus, strengths, weakness, verdict.
        O|Put the summary in order.|The article argues that cities need more trees.;It explains that trees lower temperatures and improve air quality.;It also notes that they benefit mental health.;However, the author admits that planting is expensive.;She concludes that the long-term benefits justify the cost.|Main argument, support, support, concession, conclusion.
        O|Put the presentation in order.|Did you know that half of all food produced is wasted?;Today I'll talk about the causes, the effects and some solutions.;First, let's look at where the waste happens.;Then I'll explain how it affects the environment.;Finally, I'll suggest three simple changes we can all make.|Hook, overview, point 1, point 2, point 3.
        O|Put the decision paragraph in order.|We need to choose a venue for the conference.;Our main criteria are location, capacity and cost.;Hotel A is central but expensive.;Hotel B is slightly further away but cheaper and larger.;Since capacity is our priority, Hotel B is recommended.|Need, criteria, option A, option B, recommendation.
        O|Put the cause-and-effect paragraph in order.|More and more people are working from home.;As a result, demand for office space has fallen.;This has led to empty office buildings in city centres.;Some cities are now converting these into flats.;This could help reduce the housing shortage.|Trend, effect, further effect, response, benefit.
        O|Put the email in 'bottom line up front' order.|Could we move Friday's client meeting to Monday?;The client's flight has been cancelled.;They have confirmed they are free on Monday at ten.;Please let me know by Thursday if this works for you.|Request, reason, details, action.
        O|Put the counter-argument paragraph in order.|Opponents argue that a four-day week would reduce productivity.;It is true that some tasks require daily attention.;However, trials have shown that output often stays the same or increases.;Therefore, the concern seems largely unfounded.|Opposing view, concession, rebuttal, conclusion.
        O|Put the paragraph with good information flow in order.|Last year, our town opened a recycling centre.;The centre accepts plastics, glass and electronics.;These materials were previously sent to landfill.;The landfill site is now expected to last ten years longer.|Each sentence builds on the previous one.
        O|Put the biography paragraph in order.|Born in a small village in 1940, she was the first girl in her family to attend school.;She went on to study medicine in Chennai.;After qualifying, she returned to her village to open a clinic.;Over forty years, she treated thousands of patients.;She is now remembered as a pioneer of rural healthcare.|Chronological life story.
        O|Put the evaluation in order.|The charity concert raised over five lakh rupees.;The performers and volunteers were widely praised.;However, many people complained about the long queues for food.;Next year, more food stalls should be provided.;Overall, the event was a great success.|Outcome, strength, weakness, recommendation, verdict.
        O|Put the opinion column in order.|I think it's time we stopped judging schools by exam results alone.;Results tell us little about creativity, kindness or teamwork.;A school that helps a struggling student pass is achieving more than one that only teaches the brightest.;Rather than league tables, we need a broader way of measuring success.;Our children deserve more than a single number.|Opinion, reason, example, alternative, punchline.
        O|Put the planning steps in order.|Identify your reader and purpose.;Brainstorm ideas.;Choose the strongest points and order them.;Write the first draft.;Revise and edit.|Writing process.
        O|Put the case study analysis in order.|The app lost half its users within a year.;Users complained about frequent crashes.;The company had launched before testing was complete.;Better testing and faster responses to reviews might have prevented this.;The case shows that quality matters more than speed.|Situation, symptom, root cause, solution, lesson.
        O|Put the travel feature in order.|As the boat rounds the headland, the village appears, its houses painted in bright blues and pinks.;Once a busy fishing port, it is now a quiet retreat.;Spend the morning exploring the market and the old church.;In the afternoon, take a boat to the hidden beach nearby.;Come for the colours, but stay for the calm.|Scene, background, morning, afternoon, closing line.
        O|Put the abstract in order.|This study investigated whether music improves concentration.;Fifty students completed tasks with and without background music.;Scores were 10% higher in silence.;These findings suggest that music may distract learners.;Further research with larger groups is recommended.|Purpose, method, result, conclusion, recommendation.
        O|Put the apology email in order.|I'm writing to apologise for missing your presentation yesterday.;I had a family emergency and had to leave suddenly.;I should have let you know, and I'm sorry I didn't.;Could you send me the slides?;I'd love to hear how it went.|Apology, reason, responsibility, request, warm close.
        O|Put the paragraph in PEEL order.|Learning to cook is an essential life skill.;It allows people to eat healthily and save money.;A survey found that students who cooked spent 40% less on food.;Schools should therefore include cooking in the curriculum.|Point, explanation, evidence, link.
        O|Put the meeting minutes item in order.|Item 2: Staff parking.;R. Nair reported that the car park is often full by nine.;Several options were discussed, including car-sharing.;It was agreed to introduce a car-sharing scheme from June.;Action: R. Nair to circulate a sign-up form by 20 May.|Item, report, discussion, decision, action.
        M|What makes a thesis statement strong?|It is specific and arguable.|It states a well-known fact.|It asks a question.|Strong thesis.
        M|What is the main purpose of a topic sentence?|To introduce the main idea of the paragraph|To give a statistic|To end the essay|Topic sentence role.
        M|Which is a ROOT cause rather than a symptom of a team missing deadlines?|There is no system for prioritising tasks.|Reports arrive late.|The manager is annoyed.|Root cause explains why.
        M|What is synthesis?|Combining information from several sources around one point|Summarising one source|Copying quotations|Synthesis connects.
        M|In a report, how should findings be organised?|By topic, under clear headings|In the order they were discovered|Randomly|Group by topic.
        M|Which sentence signals a change of topic?|Turning now to the question of funding, …|For example, …|In other words, …|Topic change signpost.
        M|What should a summary NOT contain?|The writer's minor examples and your opinion|The main argument|The writer's conclusion|Summaries are concise and neutral.
        M|What does 'the latter' refer to in 'We could fly or take the train; the latter is cheaper'?|the train|flying|both|the latter = the second.
        M|Which argument confuses correlation with causation?|Ice cream sales and drownings rise together, so ice cream causes drowning.|Smoking increases the risk of cancer, according to many studies.|Exercise can improve mood.|Correlation ≠ causation.
        M|Which argument presents a false choice?|Either we build the new road or the town will die.|We could build the road or improve public transport.|The road may help some businesses.|Only two extreme options.
        M|Which opening best grabs attention in a presentation?|Every minute, a truckload of plastic enters the ocean.|Hello, my presentation is about plastic.|I'm going to talk for ten minutes.|Striking fact.
        M|What is the best way to end a formal proposal?|With a clear request, such as approval for a trial|With a joke|With a new problem|Clear request.
        M|Which sentence suits a formal report?|It is recommended that additional staff be employed at weekends.|I really think we should get more people at weekends.|Get more staff, guys!|Impersonal recommendation.
        M|What is the purpose of a rebuttal?|To show why an opposing view is weaker|To agree with the opposition|To introduce your thesis|Rebuttal.
        M|In a narrative, how can a writer slow down a key moment?|With short sentences and sensory detail|By summarising several weeks|By skipping to the ending|Pacing.
        M|What does 'bottom line up front' mean in an email?|State your main point or request first.|Put your name at the bottom.|Write the conclusion last.|BLUF.
        M|Which is the best evidence for 'Cycling lanes improve safety'?|After lanes were built, cycling accidents fell by 30% in the city.|Many people like cycling.|Cycling is a good hobby.|Specific evidence.
        M|Which activity belongs to EDITING rather than revising?|Correcting spelling and verb tenses|Reorganising the paragraphs|Adding a missing argument|Editing = language accuracy.
        M|Which conclusion weighs the arguments rather than repeating them?|Although online classes are less social, their flexibility makes them the better choice for working adults.|There are good and bad points about online classes.|Online classes have advantages and disadvantages.|Weighing arguments.
        M|What is a point-by-point structure?|Each paragraph covers one aspect, discussing both sides.|All arguments for, then all against.|One long paragraph.|Point-by-point.
        M|Which summary noun best refers back to 'raising taxes on sugar, banning junk-food adverts and funding sports clubs'?|These measures|This thing|It|Summary noun.
        M|Why should a writer consider their audience before writing?|It determines the register, content and structure.|It makes the text longer.|It isn't important.|Audience shapes writing.
        M|Which sentence gives the best-justified recommendation?|Although Option B is more expensive, it is recommended because it best meets our main priority: speed.|Option B is recommended because I prefer it.|Both options are fine.|Linked to criteria.
        M|Which is the clearest way to introduce evidence?|According to a 2023 national survey, 65% of teachers…|Some people say a lot of teachers…|Teachers, 65%, survey.|Source + figure.
        M|Why do spoken presentations need more signposting than essays?|Listeners cannot re-read what they missed.|Presentations are always longer.|Signposts are only used in speech.|Help the listener.
        M|Which sentence in a paragraph about the benefits of trees in cities is irrelevant?|My uncle has a large mango orchard in Ratnagiri.|Trees provide shade and reduce temperatures.|They also absorb pollution from traffic.|Off-topic.
        M|What makes a character sketch vivid?|Revealing personality through actions and anecdotes|Listing many adjectives|Describing only clothes|Show, don't tell.
        M|What is the function of a conclusion's final sentence?|To leave a memorable final thought|To introduce a new argument|To list sources|Strong ending.
        M|Which is the best order for an incident report?|Details, description, action taken, causes, recommendations|Recommendations, causes, details|Causes, details, description|Incident report structure.
        M|Which transition shows the writer is moving to the opposing side?|On the other hand, …|Furthermore, …|For instance, …|Contrast transition.
        M|What is the main feature of an inverted-pyramid news report?|The most important information comes first.|The story is told chronologically.|The ending contains the key fact.|Most important first.
        M|Which question is a REVISION (not editing) question?|Does every paragraph support my thesis?|Is this word spelt correctly?|Have I used the right tense?|Revision = content.
        M|What does a good learning journal action plan include?|Specific, measurable steps|A promise to try harder|Only positive comments|Specific actions.
        M|When comparing two writers' views, what should you analyse?|Their focus, arguments, evidence and tone|Only their names|Only their conclusions|Full comparison.
        P|Write a strong thesis statement for an essay on 'Should plastic bags be banned?' with your position and two reasons.|Plastic bags should be banned because they pollute rivers and oceans for centuries and affordable reusable alternatives are already widely available.|18
        P|Write a PEEL paragraph supporting the point 'Public libraries are still important.'|Public libraries remain essential community spaces. They offer free access to books, computers and quiet study areas for people who cannot afford them at home. For example, our city library is used by over two thousand students every week during exam season. Closing libraries would therefore widen the gap between rich and poor students.|45
        P|Write a counter-argument paragraph for the thesis 'Children should learn to code at primary school.'|Critics argue that primary school children should focus on reading and maths rather than coding. It is true that basic literacy and numeracy must come first. However, coding can actually support these skills by teaching logical thinking and problem-solving through engaging activities. When introduced through games, it does not have to take time away from other subjects.|45
        P|Write the introduction to a report on improving the staff canteen, stating the aim and the method.|The aim of this report is to identify why fewer staff are using the canteen and to recommend improvements. It is based on an online survey completed by 150 employees and an interview with the canteen manager.|30
        P|Write a short proposal (problem, solution, request) for a weekly language exchange at your college.|Many international students find it difficult to make local friends and practise English. We propose a weekly language exchange evening in the student common room, where local and international students meet in pairs. We request a small budget for refreshments and permission to use the room every Thursday.|40
        P|Summarise this in about 30 words: 'The article argues that sleep is as important as diet and exercise. It explains that poor sleep harms memory and immunity, and recommends that schools start later so teenagers can rest.'|The article argues that sleep is as vital as diet and exercise, since lack of it damages memory and immunity, and recommends later school start times for teenagers.|22
        P|Write a short synthesis of these two points: tourism has created 3,000 jobs; local rents have doubled.|Tourism has had a mixed impact on the town. While it has created around three thousand jobs, it has also caused local rents to double, making housing unaffordable for many residents.|25
        P|Write the opening and overview of a short presentation on 'The benefits of walking to work'.|What if one simple change could improve your health, save money and reduce pollution? Today, I'll talk about three benefits of walking to work: better fitness, lower costs and a cleaner environment.|25
        P|Write a balanced conclusion for an essay on 'Should tourists pay a special tax?'|In conclusion, although a tourist tax may discourage some visitors, it seems a fair way to fund the conservation of the places tourists enjoy. The key is to keep the tax small and to show visitors clearly how the money is spent.|35
        P|Write a short news paragraph using the inverted pyramid about a new metro line opening.|The city's first metro line opened to the public this morning, connecting the airport with the city centre in just twenty minutes. Over fifty thousand passengers are expected to use it daily. The line took six years to build and cost an estimated 12,000 crore rupees.|35
        P|Write a short paragraph analysing a problem (symptom, root cause, solution): 'Customers often abandon their online shopping baskets.'|Many customers add items to their basket but leave without paying. Surveys suggest that the main reason is unexpected delivery charges shown only at the final step. The root cause, therefore, is a lack of transparency about costs. Showing delivery charges clearly on each product page would likely solve the problem.|40
        P|Write a short paragraph comparing two options and recommending one: studying at home or in a library.|My main criteria are concentration and convenience. Studying at home is more convenient, but I am easily distracted by my phone and family. The library is twenty minutes away, but it is quiet and helps me focus. Since concentration matters most to me, I would choose the library.|40
        P|Rewrite this informal message in a professional style: 'Hey, the report's gonna be late, sorry, loads going on.'|I'm sorry, but the report will be slightly delayed due to a heavy workload this week. I expect to send it to you by Thursday.|20
        P|Write three revision questions you would ask about an argumentative essay before submitting it.|Is my thesis clear and arguable? Does each paragraph support it with relevant evidence? Have I addressed at least one counter-argument effectively?|18
        P|Write a short paragraph slowing down a tense moment in a story, such as opening an important email.|The email sat unopened at the top of her inbox. Subject: Application result. She reached for the mouse, then stopped. Her heart was pounding. Outside, a car horn sounded. She took a deep breath and clicked.|30
    """

    const val VOCABULARY = """
        M|'The new policy has had a significant ___ on small businesses.'|impact|effect on to|affection|have an impact on.
        M|'We need to ___ the root cause of the problem.'|address|attend|direct|address a problem = deal with it.
        M|'The company has ___ a new strategy to attract younger customers.'|adopted|adapted|adjusted to|adopt a strategy.
        M|'The figures ___ a steady decline in sales.'|indicate|indite|indicative|indicate = show.
        M|'There is a growing ___ that the climate is changing faster than expected.'|consensus|census|consent|consensus = general agreement.
        M|'Her argument was ___; I couldn't find any weaknesses in it.'|compelling|compulsive|competing|compelling = very convincing.
        M|'The report ___ several important issues.'|raises|rises|arises|raise an issue.
        M|'The decision was ___ by the high cost of materials.'|prompted|promoted|promised|prompt = cause.
        M|'The project is ___ on the availability of funding.'|dependent|depending|independent|dependent on.
        M|'We must ___ the risks before making a decision.'|weigh up|weigh down|weight up|weigh up = consider carefully.
        M|'The two studies ___ different conclusions.'|reached|arrived|achieved to|reach a conclusion.
        M|'She ___ a lot of criticism for her decision.'|came in for|came up with|came across|come in for = receive (criticism).
        M|'The wedding has been ___ until the spring.'|put off|put out|put up|put off = postpone.
        M|'We need to ___ a balance between work and family.'|strike|hit|beat|strike a balance.
        M|'The government has pledged to ___ poverty.'|tackle|tickle|tackled with|tackle a problem.
        M|'He ___ the opportunity to study abroad.'|seized|caught on|seated|seize an opportunity.
        M|'The museum is well ___ a visit.'|worth|worthy|valued|well worth.
        M|'Her performance ___ all our expectations.'|exceeded|exceeded to|excessed|exceed expectations.
        M|'They reached a ___ after hours of negotiation.'|compromise|comprise|compromiser|reach a compromise.
        M|'I'm afraid I can't ___ to buy a new car this year.'|afford|offer|effort|afford.
        M|'The scheme has been a ___ success.'|resounding|resonating|resounded|a resounding success.
        M|'The two companies ___ forces to develop the product.'|joined|linked|joint|join forces.
        M|'We should take ___ of this rare opportunity.'|advantage|benefit|profit of|take advantage of.
        M|'The noise from the building site is driving me ___.'|mad|angry|insane to|drive someone mad.
        M|'She has a ___ for languages; she speaks five fluently.'|flair|flare|flavour|a flair for.
        M|'The results were ___ with our earlier findings.'|consistent|constant|consisting|consistent with.
        M|'The building is ___ to collapse if it isn't repaired.'|liable|likely of|lightly|liable to = likely to (negative).
        M|'He was ___ for the accident because he was speeding.'|to blame|to guilty|blamed of|be to blame.
        M|'They've ___ a lot of progress since the start of the year.'|made|done|got|make progress.
        M|'We need to ___ the deadline; there's too much work.'|extend|expand|extent|extend a deadline.
        M|'The ___ of the matter is that we don't have enough money.'|fact|true|reality of|the fact of the matter.
        M|'His behaviour is completely ___; I've never seen him act like that.'|out of character|out of order to|in character|out of character = unusual for him.
        M|'The plan seems good on ___, but will it work in practice?'|paper|page|document|on paper = in theory.
        M|'She's ___ the weather today, so she's staying at home.'|under|below|beneath|under the weather = slightly ill.
        M|'The new manager quickly ___ the trust of her team.'|earned|won to|gained of|earn someone's trust.
        M|'We need to ___ the gap between rich and poor.'|narrow|thin|close up to|narrow the gap.
        M|'It's a ___ issue; people have very strong opinions about it.'|controversial|contradictory|controlled|controversial.
        M|'The factory was ___ down because of safety problems.'|shut|shot|shoot|shut down = close.
        M|'They ___ the plan because it was too expensive.'|abandoned|abounded|absented|abandon a plan.
        M|'The research ___ light on how memory works.'|sheds|shades|shadows|shed light on.
        M|'The two cities are very different in ___ of culture.'|terms|terminal|term to|in terms of.
        M|'The opening of the factory gave a ___ to the local economy.'|boost|boast|bust|a boost to.
        M|'She ___ her mind about studying law.'|changed|turned|made up to|change your mind.
        M|'I'll ___ it to you to decide.'|leave|let|allow|leave it to someone.
        M|'We are ___ to reducing our carbon emissions by half.'|committed|commented|committing|be committed to.
        M|'The cost of living has ___ dramatically.'|soared|sored|soured|soar = rise very quickly.
        M|'His explanation didn't ___ sense to me.'|make|do|have|make sense.
        M|'There has been a ___ increase in online fraud.'|sharp|keen|steep up|a sharp increase.
        M|'This approach has several ___ over the old system.'|advantages|benefits for|profits|advantages over.
        M|'The town is ___ for its handmade carpets.'|renowned|renamed|renounced|renowned for.
        M|'The talks broke ___ after the two sides failed to agree.'|down|up|off|break down = fail.
        M|'The scheme is aimed ___ helping young entrepreneurs.'|at|to|for|aimed at.
        M|'We must ___ action before it is too late.'|take|make|do|take action.
        M|'Fewer people are ___ to vote in local elections.'|bothering|caring of|minding|bother to do.
        M|'Her research has made a major ___ to the field.'|contribution|distribution|attribution|make a contribution to.
        M|'Recent events have ___ doubt on the government's plans.'|cast|thrown|put on|cast doubt on.
        M|'The two reports are ___ different; they don't agree on anything.'|radically|radiantly|rationally|radically different.
        M|'It's ___ that we act now.'|essential|essence|essentially|It's essential that.
        M|'I can't ___ his rudeness any longer.'|tolerate|tolerant|tolerance|tolerate = put up with.
        M|'There's a strong ___ between poverty and poor health.'|correlation|corporation|collocation|correlation between.
        M|'The museum ___ thousands of visitors every year.'|attracts|attends|attaches|attract visitors.
        M|'We should ___ advantage of the good weather.'|take|make|get|take advantage.
        M|'She plays a key ___ in the organisation.'|role|roll|rule|play a key role.
        M|'The proposal was met with widespread ___.'|criticism|critic|criticise|widespread criticism.
        M|'The new law came into ___ last month.'|force|power|action|come into force.
        M|'He ___ the job offer because the salary was too low.'|turned down|turned up|turned over|turn down = refuse.
        M|'The workshop gave us a ___ insight into the industry.'|valuable|valued|valueless|a valuable insight.
        M|'We can't ___ out the possibility of further delays.'|rule|reign|row|rule out = exclude.
        M|'The scandal has ___ the company's reputation.'|damaged|harmed to|hurt at|damage a reputation.
        M|'They ___ an agreement after long negotiations.'|reached|got to with|arrived|reach an agreement.
        F|The new road will ___ congestion in the town centre. (make less)|reduce;ease;relieve;alleviate|Verb meaning 'make less'.
        F|We need to ___ the problem before it gets worse. (deal with)|tackle;address;solve|Formal verb.
        F|The decision ___ a lot of controversy. (caused)|sparked;caused;provoked;triggered|cause something suddenly.
        F|There's no ___ evidence that the treatment works. (strong, clear)|conclusive;clear;convincing;solid|Strong evidence.
        F|Unemployment has ___ steadily over the last five years. (gone down)|fallen;declined;decreased;dropped|Formal verb for decrease.
        F|The company ___ 500 people. (has as staff)|employs|employ = have as workers.
        F|She ___ her exams with excellent grades. (did very well in)|passed|pass an exam.
        F|They had to ___ the concert because of the storm. (cancel)|call off;cancel|call off = cancel.
        F|We've ___ out of printer paper again. (have none left)|run|run out of.
        F|He's been ___ for a promotion. (suggested as a candidate)|recommended;considered;nominated|be recommended for.
        F|The results were very ___; they changed my opinion completely. (surprising)|unexpected;surprising;striking|Adjective for surprise.
        F|The plan has both advantages and ___.|disadvantages;drawbacks|Opposite of advantages.
        F|Housing is becoming less ___ for young families. (possible to pay for)|affordable|affordable = not too expensive.
        F|The government plans to ___ new laws on plastic waste. (bring in)|introduce|introduce = bring in.
        F|The two sides failed to reach an ___.|agreement|reach an agreement.
        F|Prices are expected to ___ further next year. (go up)|rise;increase|go up = rise.
        F|The report highlights the ___ for urgent action.|need|the need for.
        F|She has a lot of ___ in managing large teams.|experience|experience in.
        F|The film received ___ reviews from critics. (very positive)|excellent;glowing;rave;positive|Strong positive adjective.
        F|We need to take ___ of the risks involved.|account|take account of.
        F|The sudden rain ___ the outdoor ceremony. (spoiled)|ruined;spoiled;spoilt|Negative effect.
        F|The museum is ___ closed for renovation. (at the moment)|currently;temporarily|Adverb for now.
        F|This issue is beyond my ___; please ask the manager.|control;responsibility;authority|beyond my control.
        F|The town's population has ___ in the last decade. (become twice as big)|doubled|double = become twice as big.
        F|Please ___ the form and return it by Friday. (complete)|fill in;fill out;complete|Phrasal verb for completing a form.
        F|The new evidence ___ doubt on his story.|casts;cast;throws|cast doubt on.
        F|He made a ___ effort to improve his English. (determined, intentional)|conscious;determined;deliberate;real|A conscious effort.
        F|The decision is final and cannot be ___. (changed back)|reversed|reverse a decision.
        F|We should make the ___ of the good weather while it lasts.|most|make the most of.
        F|The scheme has been ___ successful; we plan to expand it. (very)|highly;extremely;hugely|highly successful.
        F|The country is ___ heavily on tourism. (depending)|relying;dependent;reliant|rely on / be reliant on.
        F|His comments were taken out of ___.|context|out of context.
        F|I'm afraid the item you ordered is out of ___.|stock|out of stock.
        F|The report was ___ by a team of independent experts. (written)|written;produced;compiled;prepared|Formal verb.
        F|Rising sea levels ___ a serious threat to coastal cities.|pose;present|pose a threat.
        F|She ___ the job because she wanted to travel. (left voluntarily)|quit;resigned from;left|Leave a job.
        F|There has been a ___ shift in public opinion. (large, important)|significant;major;dramatic;marked|A significant shift.
        F|The opposite of 'temporary' is ___.|permanent|Antonym.
        F|The opposite of 'increase' is ___.|decrease;reduction;decline|Antonym.
        F|The opposite of 'optimistic' is ___.|pessimistic|Antonym.
        F|The noun form of 'analyse' is ___.|analysis|Word formation.
        F|The noun form of 'reliable' is ___.|reliability|Word formation.
        F|The adjective form of 'controversy' is ___.|controversial|Word formation.
        F|The noun form of 'decide' is ___.|decision|Word formation.
        F|The adjective form of 'economy' meaning 'saving money' is ___.|economical|economic (of the economy) vs economical (saving money).
        F|The negative form of 'responsible' is ___.|irresponsible|Prefix ir-.
        F|The negative form of 'legal' is ___.|illegal|Prefix il-.
        F|The negative form of 'patient' is ___.|impatient|Prefix im-.
        F|The verb form of 'wide' is ___.|widen|Suffix -en.
        F|The verb form of 'strength' is ___.|strengthen|Suffix -en.
        F|The noun form of 'curious' is ___.|curiosity|Word formation.
        F|The adjective form of 'reason' meaning 'fair and sensible' is ___.|reasonable|Word formation.
        F|The noun form of 'apply' (a request for a job) is ___.|application|Word formation.
    """

    const val LISTENING = """
        Q|Good evening. Due to a signal failure near Dadar, all westbound trains are running up to forty minutes late. Passengers travelling to Andheri may wish to use the metro, where tickets will be accepted at no extra cost.|What are passengers to Andheri advised to do?|Use the metro with their train tickets|Wait for the next train|Take a taxi|'tickets will be accepted at no extra cost'.
        Q|— So, are you coming to the conference? — I'd love to, but the registration fee has gone up to fifteen thousand, and my company won't pay. I might just watch the online sessions instead.|What will the speaker probably do?|Watch the conference online|Attend the conference in person|Ask her company again|'I might just watch the online sessions instead.'
        Q|Our survey found that while most customers were happy with the product, almost half said the instructions were confusing. So, rather than redesigning the product, we're rewriting the manual.|What is the company going to change?|The instructions|The product design|The price|'we're rewriting the manual.'
        Q|I wouldn't say the film was bad, exactly. The acting was fine. But I'd seen everything coming from the first ten minutes, so I was bored for most of it.|What was the speaker's main criticism?|The story was predictable.|The acting was poor.|It was too short.|'I'd seen everything coming'.
        Q|— Did you hear that the café on the corner is closing? — Really? I thought it was doing well. — It was, but the landlord's doubled the rent, and they just can't make it work.|Why is the café closing?|The rent has become too high.|It wasn't popular.|The owner is retiring.|'the landlord's doubled the rent'.
        Q|Before we start, a quick reminder: please don't record today's session. Some of the information is confidential. The slides will be emailed to you afterwards.|Why can't participants record the session?|The information is confidential.|The slides are not ready.|The recording equipment is broken.|'Some of the information is confidential.'
        Q|I used to think working from home would be perfect. And in many ways it is — no commute, more time with my kids. But I hadn't expected to feel so cut off. I miss chatting to colleagues.|What has the speaker found difficult?|Feeling isolated|Spending time with her children|The long commute|'I hadn't expected to feel so cut off.'
        Q|The council has decided to postpone the new parking charges until after the festival season, following complaints from shop owners that they would lose customers during their busiest weeks.|Why have the parking charges been postponed?|Shop owners feared losing customers.|The council ran out of money.|Drivers protested in the streets.|'following complaints from shop owners'.
        Q|— How was the job interview? — Honestly? I think it went well, but they asked a lot about managing budgets, which I haven't done much of. I'm not getting my hopes up.|How does the speaker feel about the interview result?|Uncertain|Very confident|Certain she failed|'I'm not getting my hopes up.'
        Q|Researchers found that people who spent two hours a week in nature reported better health and wellbeing. Interestingly, it didn't matter whether the time was taken in one visit or spread across several.|What did the researchers find interesting?|How the two hours were divided didn't matter.|Only long visits helped.|Nature had no effect on health.|'it didn't matter whether the time was taken in one visit or spread across several.'
        Q|I'd recommend the smaller model. It's not as powerful, but you said you mainly need it for emails and documents, and it's half the weight, which matters if you're carrying it every day.|Why does the speaker recommend the smaller model?|It's lighter and powerful enough for the user's needs.|It's more powerful.|It's the most expensive.|'half the weight… you mainly need it for emails'.
        Q|— Shall we book the hotel now? — Let's wait. Prices usually drop about two weeks before. — Hmm, but it's festival time. I'd rather pay a bit more than risk not finding anywhere.|What does the second speaker want to do?|Book now to avoid risk|Wait for lower prices|Stay with friends|'I'd rather pay a bit more than risk not finding anywhere.'
        Q|We've had a lot of feedback about the new menu. People love the variety, but quite a few have said the portions are smaller than before. We're going to look into that.|What have customers complained about?|Smaller portions|Less variety|Higher prices|'the portions are smaller than before'.
        Q|To be fair to the government, unemployment has fallen. But many of the new jobs are temporary and low-paid, so the picture isn't as positive as the headline figures suggest.|What is the speaker's view?|The improvement is less positive than it seems.|The government has failed completely.|Unemployment has risen.|'the picture isn't as positive as the headline figures suggest.'
        Q|Thank you for calling. If you're calling about a delivery, press one. To make a payment, press two. For all other enquiries, please stay on the line, and an adviser will be with you shortly.|What should a caller do to make a payment?|Press two|Press one|Stay on the line|'To make a payment, press two.'
        Q|I was sceptical when my doctor suggested meditation. But after six weeks of ten minutes a day, I'm sleeping much better, and I'm less irritable. I'm a convert.|How has the speaker's opinion changed?|From doubtful to enthusiastic|From enthusiastic to doubtful|It hasn't changed|'I was sceptical… I'm a convert.'
        Q|The exhibition was supposed to open on Monday, but some of the paintings were delayed at customs. We now expect to open on Thursday, and all tickets for Monday to Wednesday will be refunded automatically.|What will happen to tickets for Monday?|They will be refunded automatically.|They can be used on Thursday.|They are no longer valid with no refund.|'refunded automatically'.
        Q|— Could you send me the report by Friday? — I can send you a draft by Friday, but the final version will need another week, because we're still waiting for the sales figures.|Why can't the final report be ready by Friday?|The sales figures are not available yet.|The speaker is going on holiday.|The draft has been lost.|'we're still waiting for the sales figures.'
        Q|Most people think the biggest waste of water at home is showering. Actually, in many homes, it's leaking toilets, which can waste hundreds of litres a day without anyone noticing.|What is surprising, according to the speaker?|Leaking toilets can waste more water than showers.|Showers use no water.|Nobody wastes water at home.|'Actually, in many homes, it's leaking toilets'.
        Q|I'm not saying we shouldn't expand. I'm saying we shouldn't expand this year, when our costs are so high. Let's wait until we've paid off the loan.|What is the speaker's position on expansion?|Expand later, not now|Never expand|Expand immediately|'we shouldn't expand this year… Let's wait'.
        Q|— I thought the presentation was excellent. — The content was, but did you notice how often he looked at his notes? He hardly made eye contact with the audience.|What does the second speaker criticise?|The presenter's lack of eye contact|The content of the presentation|The length of the presentation|'He hardly made eye contact'.
        Q|The scholarship covers tuition fees and accommodation, but not travel or living costs. Students should budget around eight thousand rupees a month for food and transport.|What does the scholarship NOT cover?|Travel and living costs|Tuition fees|Accommodation|'but not travel or living costs'.
        Q|We trialled the four-day week in our design team. Output stayed the same, and sick days fell. The only problem was that clients sometimes couldn't reach us on Fridays, so we now rotate the day off.|How did the company solve the Friday problem?|By rotating the day off|By ending the trial|By hiring more staff|'we now rotate the day off.'
        Q|The fire started in the kitchen at around two a.m. Thanks to the smoke alarms, all twelve residents were able to leave the building safely. Investigators believe an electrical fault was to blame.|Why were the residents safe?|Smoke alarms warned them.|The fire started during the day.|Firefighters were already there.|'Thanks to the smoke alarms'.
        Q|If you're planning to visit in May, be prepared: temperatures regularly reach forty-five degrees. Most visitors prefer November to February, when the days are warm and the nights are cool.|When do most visitors prefer to go?|November to February|May|July to September|'Most visitors prefer November to February'.
        Q|— Are you still learning Spanish? — On and off. I was doing an hour every day, but since I started my new job, it's more like an hour a week. I really need to get back into it.|How has the speaker's studying changed?|She studies much less now.|She studies more now.|She has stopped completely.|'more like an hour a week'.
        Q|The report shows that teenagers who read for pleasure do better in all subjects, not just English. But the authors are careful to point out that this doesn't prove reading causes the improvement.|What do the authors warn about?|The link doesn't prove reading causes better results.|Reading harms other subjects.|Teenagers don't read at all.|'this doesn't prove reading causes the improvement.'
        Q|Thank you all for coming. I know many of you are worried about the restructuring. Let me be clear: no one in this office will lose their job, but some roles will change, and we'll discuss those individually next week.|What does the manager promise?|Nobody will lose their job.|Everyone will get a promotion.|Roles will stay exactly the same.|'no one in this office will lose their job'.
        Q|I'd always assumed the best way to learn vocabulary was to write lists. But when I started reading books I actually enjoyed, new words seemed to stick without any effort.|What does the speaker say about learning vocabulary?|Reading enjoyable books worked better than lists.|Writing lists is the only method.|She has stopped learning words.|'new words seemed to stick without any effort.'
        Q|The minister was asked three times whether the project would be finished on time, and three times she avoided giving a direct answer. That tells you something.|What does the speaker imply?|The project probably won't be finished on time.|The minister gave a clear answer.|The project is ahead of schedule.|Avoiding the question suggests a problem.
        Q|— Did you enjoy the trip? — The scenery was breathtaking. The hotel, on the other hand… let's just say I wouldn't go back.|What did the speaker think of the hotel?|It was disappointing.|It was excellent.|He didn't stay in a hotel.|'I wouldn't go back.'
        Q|We're asking all residents to reduce water use by twenty per cent this summer. That means shorter showers, fixing leaks and not washing cars with hoses. Fines will apply for watering gardens during the day.|What will residents be fined for?|Watering gardens during the day|Taking short showers|Fixing leaks|'Fines will apply for watering gardens during the day.'
        Q|Our app grew quickly at first, mostly through word of mouth. But growth has slowed, and we think it's because we've reached most of the people who'd naturally find it. Now we need proper marketing.|Why does the speaker think growth has slowed?|They've reached most people who would find it naturally.|The app has stopped working.|Competitors are cheaper.|'we've reached most of the people who'd naturally find it.'
        Q|I know it sounds strange, but losing my job was the best thing that happened to me. It forced me to think about what I really wanted, and now I run my own bakery.|How does the speaker see losing her job now?|As a positive turning point|As a complete disaster|As something she still regrets|'the best thing that happened to me.'
        Q|— Can I park here? — Only for twenty minutes, and only if you're loading or unloading. Otherwise, there's a car park behind the bank, but it's quite expensive.|Who can park in this place?|People loading or unloading, for twenty minutes|Anyone, all day|Only bank customers|'Only for twenty minutes, and only if you're loading or unloading.'
        Q|The study followed two thousand people for ten years. Those who had strong friendships were not only happier but also lived longer, even when factors like income and smoking were taken into account.|What did the study find?|Strong friendships were linked to longer lives.|Income was the only factor.|Smoking had no effect.|'lived longer'.
        Q|It's the third time this month the lift has broken down. I've written to the management company twice and heard nothing. If it isn't fixed by Friday, I'm contacting the housing authority.|What will the speaker do if the lift isn't fixed by Friday?|Contact the housing authority|Move out|Fix it himself|'I'm contacting the housing authority.'
        Q|— What did you think of the new manager? — She's very organised and clearly knows what she's doing. Whether she'll be good with people, though, remains to be seen.|What is the speaker unsure about?|The manager's people skills|The manager's organisation|The manager's experience|'Whether she'll be good with people… remains to be seen.'
        Q|We tried banning phones completely, but students just hid them. What's worked better is having a phone box at the front of each classroom. Phones go in at the start and come out at the end.|What has worked better than a complete ban?|Collecting phones in a box during lessons|Allowing phones at all times|Confiscating phones for a week|'having a phone box at the front of each classroom.'
        Q|Tickets for the final are now sold out. Fans without tickets can watch the match on a giant screen in the city park, where entry is free. Gates open two hours before kick-off.|How can fans without tickets watch the match?|On a big screen in the park for free|In the stadium car park|They cannot watch it|'watch the match on a giant screen in the city park'.
        Q|In theory, the new system should save time. In practice, staff are spending hours entering the same information twice, because the old and new systems don't talk to each other.|What is the problem with the new system?|It doesn't connect with the old system.|It's too expensive.|Staff refuse to use it.|'the old and new systems don't talk to each other.'
        Q|Volunteers are needed for the beach clean-up on Sunday from seven till ten. Gloves and bags will be provided. Please wear comfortable shoes and bring water; it gets hot quickly.|What should volunteers bring?|Water|Gloves|Bags|'bring water'.
        Q|— Are you going to take the job in Pune? — I'm leaning towards it. The salary's better, and the work sounds interesting. The only thing holding me back is that my parents are getting older, and I'd be further away.|What is the speaker's main concern about the job?|Being further from her parents|The salary|The type of work|'my parents are getting older, and I'd be further away.'
        Q|A word of warning: the trail is clearly marked for the first five kilometres, but after the waterfall, the signs disappear. Don't continue without a guide or a GPS device.|What does the speaker warn about?|There are no signs after the waterfall.|The trail is closed.|The waterfall is dangerous to swim in.|'after the waterfall, the signs disappear.'
        L|The hearing has been adjourned until the fourteenth of next month.|The hearing has been ___ until the fourteenth of next month.|adjourned|Listen for the formal verb.
        L|Participants were randomly allocated to one of three groups.|Participants were randomly ___ to one of three groups.|allocated|Listen for the research verb.
        L|The company reported a twelve per cent drop in profits.|The company reported a twelve per cent ___ in profits.|drop|Listen for the noun.
        L|Applicants must have at least three years' relevant experience.|Applicants must have at least three years' ___ experience.|relevant|Listen for the adjective.
        L|The scheme has been extended for another eighteen months.|The scheme has been extended for another ___ months.|eighteen;18|Listen for the number.
        L|Delegates are asked to register at the main reception on arrival.|Delegates are asked to ___ at the main reception on arrival.|register|Listen for the verb.
        L|The findings are broadly consistent with previous research.|The findings are broadly ___ with previous research.|consistent|Listen for the adjective.
        L|Several residents expressed concern about the increase in traffic.|Several residents expressed ___ about the increase in traffic.|concern|Listen for the noun.
        L|The new regulations will come into force in January.|The new regulations will come into ___ in January.|force|Listen for the expression.
        L|We've had to put the launch back by a fortnight.|We've had to put the launch back by a ___.|fortnight|Listen for the time period.
        L|The museum receives funding from both public and private sources.|The museum receives ___ from both public and private sources.|funding|Listen for the noun.
        L|There's been a marked improvement in customer satisfaction.|There's been a ___ improvement in customer satisfaction.|marked|Listen for the adjective.
        L|The volunteers distributed food to over three hundred families.|The volunteers ___ food to over three hundred families.|distributed|Listen for the verb.
        L|The bridge was closed as a precautionary measure.|The bridge was closed as a ___ measure.|precautionary|Listen for the adjective.
        L|The council is consulting residents before reaching a decision.|The council is ___ residents before reaching a decision.|consulting|Listen for the verb.
        L|Our main competitor has just cut its prices by a third.|Our main ___ has just cut its prices by a third.|competitor|Listen for the noun.
        L|The flight was diverted to Hyderabad because of fog.|The flight was ___ to Hyderabad because of fog.|diverted|Listen for the verb.
        L|Admission is free for children under the age of twelve.|___ is free for children under the age of twelve.|Admission|Listen for the noun.
        L|The patient made a full recovery within six weeks.|The patient made a full ___ within six weeks.|recovery|Listen for the noun.
        L|The proposal received unanimous support from the board.|The proposal received ___ support from the board.|unanimous|Listen for the adjective.
        L|Refunds will be processed within ten working days.|Refunds will be ___ within ten working days.|processed|Listen for the verb.
        L|The town relies heavily on income from tourism.|The town relies heavily on ___ from tourism.|income|Listen for the noun.
        D|The meeting has been rescheduled for Thursday afternoon.
        D|Applications must be submitted before the end of the month.
        D|The results suggest that further research is needed.
        D|Despite the heavy rain, the festival went ahead as planned.
        D|Passengers are reminded not to leave luggage unattended.
        D|The company has announced plans to open three new branches.
        D|Having considered all the options, we decided to stay.
        D|It is widely believed that prices will continue to rise.
        D|The museum will be closed for renovation until further notice.
        D|What surprised me most was how friendly everyone was.
        D|Had we known about the delay, we would have taken the train.
        D|The new policy has been criticised by several experts.
        D|Not only did she win the race, but she also broke the record.
        D|The figures indicate a steady decline in unemployment.
        D|I would be grateful if you could confirm the booking.
        D|The bridge is expected to reopen early next year.
        D|Residents have expressed concern about the new development.
        D|The more you practise, the more confident you become.
    """
}
