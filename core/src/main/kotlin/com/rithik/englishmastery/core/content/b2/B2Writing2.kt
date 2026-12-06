package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Write

/** B2 writing 11–20: discursive and argumentative essays. */
internal object B2Writing2 {
    val all = listOf(
        A2Write("discursive-essay", "A discursive essay", "Discuss both sides of an issue before reaching a conclusion", """
            Should cities ban private cars from their centres?
            In many cities, traffic congestion and air pollution have become serious problems, and some governments have responded by banning private cars from central areas. While this policy has clear benefits, it also raises important concerns.
            On the one hand, car-free centres can dramatically improve quality of life. Air becomes cleaner, streets become safer for pedestrians and cyclists, and public spaces can be used for markets, cafés and parks. Cities such as Oslo have reported fewer accidents and, contrary to expectations, increased spending in central shops.
            On the other hand, such bans can disadvantage certain groups. Elderly and disabled people may find it harder to reach city centres, especially if public transport is unreliable. Furthermore, businesses that depend on deliveries may face higher costs.
            In my view, a car-free centre can be highly beneficial, but only if it is introduced gradually and accompanied by investment in accessible public transport and exemptions for those who genuinely need cars. Without these measures, the policy risks excluding the very people it is meant to help.
        """, listOf("1. Introduction: context and the question, without your opinion yet", "2. Arguments on one side, with examples", "3. Arguments on the other side, with examples",
            "4. Conclusion: your balanced view, with conditions"),
            listOf("While this policy has clear benefits, it also raises…", "On the one hand, …", "Contrary to expectations, …", "On the other hand, …", "Furthermore, …", "In my view, … but only if…"), """
            M|What should the introduction of a discursive essay do?|Present the issue and show there are different views|Give your final opinion immediately|List all the arguments|Introduce the debate.
            M|What makes a conclusion balanced?|It gives a view that takes both sides into account.|It repeats the first paragraph.|It introduces new arguments.|A nuanced view.
            F|___ expectations, sales in the area increased.|Contrary to|'contrary to expectations' = opposite to what was expected.
            F|The policy can be beneficial, but ___ if it is introduced gradually.|only|'only if' = on condition that.
            X|In the other hand, cars are convenient.|On the other hand, cars are convenient.|'On the other hand'.
            O|Put the essay in order.|Introduce the issue.;Present arguments in favour.;Present arguments against.;Give a balanced conclusion.|Standard discursive structure.
            P|Write an introduction for a discursive essay on 'Should university education be free?'|In many countries, the cost of university has risen sharply, leaving students with large debts. As a result, some people argue that higher education should be free for everyone. While this idea has strong supporters, it also raises questions about fairness and funding.|35
            P|Write a balanced conclusion for an essay on 'Should homework be banned in primary schools?'|In my view, homework should not be banned completely, as short tasks can help children develop good study habits. However, primary school homework should be limited in time and focused on reading and practice rather than new material. In this way, children can benefit without losing time for play and rest.|43
            """),
        A2Write("extent-essay", "A 'To what extent…?' essay", "Evaluate how far you agree with a statement", """
            To what extent is technology making us less sociable?
            It is often claimed that smartphones and social media are isolating us from one another. Although there is some truth in this, I believe the picture is considerably more complex.
            There is evidence that technology can reduce face-to-face interaction. Families frequently sit together while each person looks at a different screen, and some studies suggest that heavy social media use is linked to feelings of loneliness, particularly among teenagers.
            However, technology also enables new forms of social connection. Migrant workers can see their children every evening on video calls, and people with rare illnesses or unusual interests can find supportive communities online that would be impossible to form locally.
            Moreover, the effect appears to depend largely on how technology is used. Passive scrolling may leave people feeling isolated, whereas active communication — messaging friends, organising meetings — tends to strengthen relationships.
            In conclusion, I agree only to a limited extent. Technology does not, in itself, make us less sociable; rather, it amplifies existing habits, which means the responsibility lies largely with how we choose to use it.
        """, listOf("1. Introduction: the claim and your position on how far you agree", "2. Evidence supporting the statement", "3. Evidence against it",
            "4. A further point that refines the argument (e.g. 'it depends on…')", "5. Conclusion: state clearly the extent of your agreement"),
            listOf("It is often claimed that…", "Although there is some truth in this, …", "There is evidence that…", "Moreover, the effect appears to depend largely on…", "I agree only to a limited extent.", "Rather, …"), """
            M|What must a 'To what extent' essay make clear?|How far you agree, not just whether you agree|Only arguments for the statement|Only your personal feelings|Degree of agreement is key.
            M|Which conclusion shows degree?|I agree only to a limited extent, because…|Yes, I totally agree.|It's a difficult question.|Express the extent.
            F|I agree with this view only to a limited ___.|extent|'to a limited extent'.
            F|The effect appears to ___ largely on how it is used.|depend|'depend on'.
            X|It is often claimed that technology make us lonely.|It is often claimed that technology makes us lonely.|Singular subject: makes.
            O|Put the essay in order.|State the claim and your position.;Give evidence for the statement.;Give evidence against it.;Add a refining point.;Conclude with the extent of your agreement.|Position, for, against, nuance, extent.
            P|Write an introduction to the essay 'To what extent should parents control their teenagers' use of the internet?', stating your position.|It is often argued that parents should strictly control how teenagers use the internet in order to protect them. Although some supervision is clearly necessary, I believe that excessive control can prevent young people from developing the judgment they will need as adults.|35
            P|Write a paragraph that refines an argument using 'it depends on', for the essay 'To what extent is working from home good for employees?'|Moreover, the benefits of working from home appear to depend largely on an employee's circumstances. For someone with a long commute and a quiet home, it can improve both productivity and wellbeing. For a young employee sharing a small flat, however, it may lead to isolation and fewer opportunities to learn from colleagues.|45
            """),
        A2Write("argumentative-essay", "An argumentative essay", "Argue one position persuasively and answer objections", """
            Every school should teach financial literacy.
            Most young people leave school able to solve quadratic equations but unable to understand a loan agreement. I believe every school should make financial literacy a compulsory subject.
            The first reason is that financial decisions shape people's lives. Choices about saving, borrowing and insurance affect everything from housing to health. Yet surveys consistently show that many adults do not understand basic concepts such as interest or inflation, which leaves them vulnerable to expensive debt and fraud.
            Secondly, financial education reduces inequality. Children from wealthier families often learn about money at home, while others do not. Teaching it in school ensures that every student, regardless of background, starts adult life with the same essential knowledge.
            Some argue that the curriculum is already overcrowded. However, financial literacy need not replace other subjects; it can be integrated into mathematics lessons, using real examples such as calculating the true cost of a phone bought on credit.
            In short, financial literacy is not a luxury but a basic life skill. Schools that ignore it are failing to prepare students for one of the most important challenges they will face.
        """, listOf("1. Introduction: a hook and a clear thesis", "2. Main argument 1 with support", "3. Main argument 2 with support",
            "4. An opposing view and your rebuttal", "5. Strong conclusion that restates the thesis"),
            listOf("I believe … should…", "The first reason is that…", "Yet surveys consistently show that…", "Secondly, …", "Some argue that… However, …", "In short, … is not a luxury but…"), """
            M|Why include an opposing view in an argumentative essay?|Answering it makes your own argument stronger.|To confuse the reader.|Because you are unsure.|Rebuttal strengthens persuasion.
            M|Which is the clearest thesis statement?|I believe every school should make financial literacy compulsory.|Money is important for many people in many ways.|Some people think about money.|A clear position.
            F|Financial literacy is not a luxury ___ a basic life skill.|but|'not X but Y'.
            F|Some argue that the curriculum is overcrowded. ___, it can be integrated into maths.|However|Introducing a rebuttal.
            X|Teaching it ensures that every students start with the same knowledge.|Teaching it ensures that every student starts with the same knowledge.|'every' + singular noun + singular verb.
            O|Put the essay in order.|Hook and thesis.;First argument with evidence.;Second argument with evidence.;Opposing view and rebuttal.;Conclusion restating the thesis.|Persuasive structure.
            P|Write the paragraph of an argumentative essay that presents an opposing view and rebuts it. Topic: 'Public transport should be free.'|Some argue that free public transport would be too expensive for governments. However, the cost must be compared with the savings it would bring: less traffic, fewer road repairs and lower healthcare spending caused by air pollution. Several cities that have tried free buses have found that the benefits outweigh the lost ticket income.|45
            P|Write a strong conclusion for an argumentative essay arguing that companies should offer a four-day working week.|In short, a four-day week is not a reward for laziness but a smarter way of working. The evidence from companies that have tried it shows happier employees, lower staff turnover and no loss of productivity. Businesses that refuse even to test the idea may soon find themselves losing their best people.|44
            """),
        A2Write("essay-introductions", "Writing effective essay introductions", "Hook the reader, give context and state your thesis", """
            Introduction A (weak):
            Nowadays technology is very important. There are many advantages and disadvantages of technology. In this essay I will talk about them.
            Introduction B (strong):
            In 2010, few people imagined that a phone could replace a bank, a map and a library. Today, more than half the world's population carries such a device. This rapid change has transformed how we work, learn and communicate, but it has also created new problems, from online addiction to the spread of false information. This essay argues that, while technology has brought enormous benefits, societies need to do more to protect people from its harms.
            Why B works:
            It opens with a hook — a surprising contrast between past and present. It then gives context, showing why the topic matters now. Finally, it ends with a clear thesis statement that tells the reader exactly what the essay will argue. Introduction A, by contrast, is vague, repeats the question and gives no direction.
        """, listOf("1. A hook: a striking fact, question, contrast or short example", "2. Context: why the topic matters now", "3. A narrowing sentence that leads to your focus",
            "4. A clear thesis statement: what the essay will argue"),
            listOf("Few people imagined that…", "Today, …", "This … has transformed…, but it has also…", "This essay argues that…", "While …, …", "One of the most pressing questions today is…"), """
            M|Which is the best hook for an essay about plastic waste?|Every minute, a truckload of plastic enters the ocean.|Plastic is a thing that many people use.|In this essay, I will write about plastic.|A striking fact grabs attention.
            M|What should the final sentence of an introduction usually do?|State the thesis clearly|Give a joke|Ask the reader to stop reading|Thesis at the end.
            F|This essay ___ that stricter laws are needed.|argues|Stating a thesis.
            F|Few people ___ that the internet would change shopping so quickly.|imagined;expected;predicted|A contrast hook.
            X|In this essay I will talk about the advantages and the disadvantages and I will say my opinion.|This essay will examine the advantages and disadvantages before arguing that…;This essay argues that the advantages outweigh the disadvantages.|Avoid vague announcements; state a thesis.
            O|Put the introduction in order.|A surprising fact as a hook.;Context explaining why the topic matters.;A sentence narrowing to the focus.;A clear thesis statement.|Hook, context, focus, thesis.
            P|Write a strong introduction for an essay on 'Is tourism good for developing countries?' Include a hook and a thesis.|In some small island nations, tourism provides more than a third of all jobs. For millions of people, visitors mean income, investment and opportunity. Yet tourism can also damage the environment and push up prices for local residents. This essay argues that tourism benefits developing countries only when local communities share in its profits and help control its growth.|50
            P|Rewrite this weak introduction to make it strong: 'Social media is popular. It has good and bad points. I will discuss them.'|More than four billion people now use social media, many of them for several hours a day. These platforms have made it easier than ever to share ideas and stay in touch, but they have also been linked to anxiety, misinformation and polarisation. This essay argues that social media companies must take greater responsibility for the harm their platforms can cause.|50
            """),
        A2Write("essay-conclusions", "Writing effective essay conclusions", "Summarise, evaluate and leave a lasting impression", """
            Conclusion A (weak):
            In conclusion, there are advantages and disadvantages. Some people think it is good and some people think it is bad. It is a difficult question.
            Conclusion B (strong):
            In conclusion, although working from home can isolate employees and blur the line between work and personal life, the evidence suggests that its benefits — greater flexibility, no commuting and often higher productivity — outweigh these drawbacks for most office workers. The challenge for employers is therefore not whether to allow remote work, but how to design it so that people stay connected and protected from overwork. As technology continues to change the way we live, the companies that get this balance right are likely to attract the most talented staff.
            Why B works:
            It summarises the key points without repeating them word for word, gives a clear final judgment, and ends with a broader implication that looks to the future. Conclusion A, by contrast, avoids taking a position and adds nothing new.
        """, listOf("1. Signal the conclusion and briefly summarise the main points", "2. Give your final judgment clearly", "3. Show the wider significance or a recommendation",
            "4. End with a memorable final sentence (future, warning or question)"),
            listOf("In conclusion, although…, the evidence suggests that…", "… outweigh these drawbacks…", "The challenge is therefore not whether…, but how…", "As … continues to…, …", "Ultimately, …", "Unless …, …"), """
            M|What should a strong conclusion avoid?|Introducing completely new arguments|Summarising the main points|Giving a final judgment|No new arguments.
            M|Which final sentence is most effective?|Unless we act now, the next generation will pay the price.|That is all I have to say.|So that's my essay.|Memorable and meaningful.
            F|The benefits clearly ___ the drawbacks.|outweigh|'outweigh' = be more important than.
            F|The question is therefore not ___ to act, but how.|whether|'not whether… but how'.
            X|In conclusion, I think that is a difficult question and everyone has own opinion.|In conclusion, although the question is complex, the evidence suggests that…;In conclusion, despite the difficulties, I believe that…|Give a judgment, not a vague statement.
            O|Put the conclusion in order.|Signal and summarise.;State your final judgment.;Show the wider significance.;End with a memorable sentence.|Summary, judgment, significance, final line.
            P|Write a strong conclusion for an essay on 'Should zoos exist?'|In conclusion, although zoos cannot fully replace animals' natural habitats, the best of them play a vital role in protecting endangered species and educating the public. The real question, therefore, is not whether zoos should exist, but how strictly they should be regulated. Ultimately, a good zoo should be judged not by how many visitors it attracts, but by how many species it helps to save.|50
            P|Rewrite this weak conclusion to make it strong: 'In conclusion, online learning has good and bad sides. It depends on the person.'|In conclusion, online learning offers flexibility and access that traditional classrooms cannot match, but it demands a level of self-discipline that many students lack. Its success therefore depends less on the technology than on the support learners receive. If schools combine online courses with regular personal contact, they could offer the best of both worlds.|45
            """),
        A2Write("counterargument-paragraph", "Writing a counter-argument paragraph", "Acknowledge the other side fairly, then respond", """
            Topic: Should the voting age be lowered to sixteen?
            Thesis: The voting age should be lowered to sixteen.
            Counter-argument paragraph:
            Opponents of this change argue that sixteen-year-olds lack the maturity and life experience to make informed political decisions. It is true that many teenagers have limited knowledge of tax systems or international relations. However, the same could be said of a large number of adult voters, and we do not test adults' knowledge before allowing them to vote. Furthermore, sixteen-year-olds can already work, pay taxes and, in some countries, join the armed forces; it seems inconsistent to give them these responsibilities while denying them a say in the decisions that affect them. Research from countries such as Austria, which lowered the voting age in 2007, suggests that young voters engage just as seriously as older ones and are more likely to continue voting throughout their lives.
        """, listOf("1. State the opposing view fairly", "2. Concede what is true in it", "3. Respond: show why it is weaker than it seems",
            "4. Add evidence or an example", "5. (Optional) Link back to your thesis"),
            listOf("Opponents of this change argue that…", "It is true that…", "However, the same could be said of…", "Furthermore, …", "It seems inconsistent to…", "Research from … suggests that…"), """
            M|What does 'concede' mean in a counter-argument?|Admit that part of the opposing view is true|Completely reject the other view|Ignore the other view|Concession shows fairness.
            M|Why present the opposing view fairly?|It makes your response more convincing to the reader.|It shows you agree with it.|It makes the essay shorter.|Fairness builds credibility.
            F|___ of this policy argue that it is too expensive.|Opponents;Critics|Introducing the other side.
            F|It is ___ that some teenagers lack experience. However, …|true|Concession.
            X|Some people argue that it is bad idea.|Some people argue that it is a bad idea.|Article before a singular countable noun.
            O|Put the counter-argument paragraph in order.|State the opposing view.;Concede what is true in it.;Respond with your counter-point.;Support your response with evidence.|View, concession, response, evidence.
            P|Write a counter-argument paragraph for the thesis 'Schools should start later in the morning.'|Critics argue that starting school later would cause problems for working parents, who need to drop their children off early. It is true that some families would need to change their routines. However, many schools could offer supervised breakfast clubs, and research shows that teenagers who start later sleep more, concentrate better and achieve higher results. The benefits for students' health and learning therefore outweigh the practical difficulties.|55
            P|Write a counter-argument paragraph for the thesis 'Fast-food advertising aimed at children should be banned.'|Opponents argue that parents, not governments, should decide what their children eat. It is true that parents have the main responsibility. However, advertising is specifically designed to influence children, who cannot easily recognise persuasion, and it makes parents' job harder. Several countries that have restricted such adverts have seen a drop in children's consumption of sugary food.|45
            """),
        A2Write("solution-evaluation", "Evaluating solutions to a problem", "Compare possible solutions and recommend the best", """
            How can cities reduce traffic congestion?
            Traffic congestion costs cities billions in lost time and causes serious pollution. Several solutions have been proposed, but they differ greatly in their effectiveness.
            Building more roads is often the first response. However, research consistently shows that new roads tend to attract more traffic, a phenomenon known as induced demand. Within a few years, congestion usually returns to previous levels.
            Congestion charging, in which drivers pay to enter busy areas at peak times, has proved more effective. London's scheme reduced traffic in the central zone by around 15% in its first years. Its main drawback is that it can be unfair to lower-income drivers unless the money raised is used to improve public transport.
            Investment in public transport and cycling infrastructure addresses the root of the problem by giving people real alternatives to driving. Although it requires significant upfront investment and takes time, it produces lasting results.
            Overall, the most effective approach would combine congestion charging with investment in public transport, using the income from the first to fund the second. This would both discourage unnecessary car journeys and make the alternatives attractive.
        """, listOf("1. Introduce the problem and why it matters", "2. Solution 1: how it works and how effective it is", "3. Solution 2: effectiveness and drawbacks",
            "4. Solution 3: effectiveness and drawbacks", "5. Conclusion: recommend the best solution or combination"),
            listOf("Several solutions have been proposed, but they differ greatly in…", "Research consistently shows that…", "… has proved more effective.", "Its main drawback is that…", "… addresses the root of the problem by…", "Overall, the most effective approach would…"), """
            M|What does 'addresses the root of the problem' mean?|Deals with the underlying cause|Gives a quick, temporary fix|Ignores the problem|Root = cause.
            M|What should the conclusion of a solution-evaluation essay do?|Recommend the most effective solution with reasons|List the solutions again|Say all solutions are equally good|Make a recommendation.
            F|Congestion charging has ___ more effective than building roads.|proved;proven|'prove (to be) effective'.
            F|Its main ___ is that it may be unfair to poorer drivers.|drawback;disadvantage|Weakness.
            X|The best solution would be combine both approaches.|The best solution would be to combine both approaches.;The best solution would be combining both approaches.|'would be to + verb'.
            O|Put the essay in order.|Introduce the problem.;Evaluate the first solution.;Evaluate the second solution.;Evaluate the third solution.;Recommend the best approach.|Problem, solutions, recommendation.
            P|Write a paragraph evaluating one solution to food waste in restaurants, including its effectiveness and a drawback.|One solution is to donate unsold food to charities at the end of each day. This has proved effective in many cities, feeding thousands of people and reducing waste significantly. Its main drawback, however, is that it requires careful organisation and refrigerated transport, which smaller restaurants may not be able to afford.|44
            P|Write a conclusion recommending the best combination of solutions to reduce plastic use in your city.|Overall, the most effective approach would combine a small charge on plastic bags with free refill stations for water bottles in public places. The charge would discourage unnecessary use, while the refill stations would make the alternative convenient. Together, these measures would change habits without placing a heavy burden on residents.|40
            """),
        A2Write("ethics-essay", "An essay on an ethical question", "Explore a moral dilemma with reasoned arguments", """
            Is it ever right to break the law?
            Most of us accept that laws are necessary for a fair and safe society. Nevertheless, history suggests that breaking the law can sometimes be morally justified.
            The case for obeying the law is strong. In a democracy, laws are made through agreed processes, and if individuals ignored any law they disliked, the result would be chaos. Moreover, people's personal sense of right and wrong can be mistaken or self-serving.
            However, laws are written by humans and can be unjust. In the past, many countries had laws that denied women the vote or allowed racial segregation. Those who broke these laws peacefully — through boycotts, marches and refusing to obey — helped to change them, and are now widely admired.
            The key distinction, it seems to me, lies in how and why the law is broken. Breaking a law openly, non-violently and for the sake of justice, while accepting the consequences, is very different from breaking it for personal gain.
            In conclusion, while respect for the law should be our starting point, there are rare situations in which conscience must come first, provided that the action is peaceful, public and aimed at a genuine injustice.
        """, listOf("1. Introduction: the general principle and the question", "2. The case for the principle", "3. The case for exceptions, with historical examples",
            "4. A key distinction that refines your answer", "5. Conclusion: your reasoned position with conditions"),
            listOf("Most of us accept that… Nevertheless, …", "The case for … is strong.", "However, laws are written by humans and can be…", "The key distinction, it seems to me, lies in…", "… is very different from…", "provided that…"), """
            M|What makes an ethics essay persuasive?|Reasoned arguments, examples and careful distinctions|Strong emotional language only|Quoting your parents|Reasoning matters.
            M|Why introduce a 'key distinction'?|It shows a more precise and thoughtful answer than 'yes' or 'no'.|It confuses the reader.|It avoids answering.|Nuance shows depth.
            F|The key distinction, it seems to me, ___ in how the law is broken.|lies|'lie in' = be found in.
            F|There are rare cases where conscience must come first, ___ that the action is peaceful.|provided;providing|Condition.
            X|Some people breaks the law for their own benefit.|Some people break the law for their own benefit.|Plural subject: break.
            O|Put the essay in order.|Introduce the general principle and question.;Argue for the principle.;Argue for exceptions with examples.;Introduce a key distinction.;Conclude with a conditional position.|Principle, case, exceptions, distinction, conclusion.
            P|Write a paragraph for an essay on 'Is it acceptable to lie to protect someone's feelings?' presenting one side with an example.|There are situations in which a small lie seems not only acceptable but kind. If a friend who has just cooked a meal for hours asks whether you enjoyed it, telling them it was slightly too salty may achieve nothing except hurting them. In such cases, the lie protects a relationship without causing any real harm.|45
            P|Write a conclusion for an essay on 'Should we always tell the truth?' that gives a nuanced position.|In conclusion, honesty should be our general rule, because trust depends on it. However, there are rare situations, such as protecting someone from unnecessary hurt or danger, in which a small untruth may be the more ethical choice. The key test is whether the lie serves the other person's interests or merely our own convenience.|45
            """),
        A2Write("trend-essay", "An essay on causes and consequences of a trend", "Explain why something is happening and what it may lead to", """
            The rise of solo living
            In many countries, the number of people living alone has increased dramatically over the past few decades. In some European cities, single-person households now make up almost half of all homes. This essay examines the main causes of this trend and its likely consequences.
            Several factors explain the rise. Firstly, people are marrying later or not at all, and divorce rates have increased. Secondly, rising incomes, particularly among women, have made independent living financially possible. Thirdly, populations are ageing, and many elderly people live alone after losing a partner.
            The consequences are mixed. On the positive side, living alone gives people freedom and privacy, and many report high levels of satisfaction. On the negative side, it can increase loneliness, especially among older people, and it raises demand for small homes, pushing up housing prices.
            In the future, governments and city planners may need to respond by designing housing that combines private space with shared facilities, such as communal kitchens and gardens, so that people can enjoy independence without becoming isolated.
        """, listOf("1. Introduction: describe the trend with data", "2. Causes (two or three, with explanation)", "3. Consequences, positive and negative",
            "4. Conclusion: future implications or recommendations"),
            listOf("… has increased dramatically over the past few decades.", "This essay examines the main causes of… and its likely consequences.", "Several factors explain…", "The consequences are mixed.", "On the positive side, … On the negative side, …", "In the future, … may need to…"), """
            M|What should the introduction of a trend essay include?|A description of the trend, ideally with data|Your opinion only|The conclusion|Describe the trend first.
            M|Which linker introduces a second cause?|Secondly|However|In conclusion|Sequencing causes.
            F|The number of electric cars has increased ___ in recent years.|dramatically;sharply;significantly|Describing change.
            F|This essay ___ the main causes of the trend.|examines;explores;considers|Stating purpose.
            X|The number of people who lives alone is increasing.|The number of people who live alone is increasing.|'people' is plural: live.
            O|Put the essay in order.|Describe the trend.;Explain its causes.;Discuss its consequences.;Suggest future implications.|Trend, causes, effects, future.
            P|Write a paragraph explaining two or three causes of the trend of young people moving to big cities.|Several factors explain this trend. Firstly, most well-paid jobs, especially in technology and finance, are concentrated in large cities. Secondly, universities and training opportunities are often located there. Thirdly, many young people are attracted by the independence and cultural life that cities offer, which smaller towns cannot match.|40
            P|Write a paragraph describing positive and negative consequences of the growing popularity of online shopping.|The consequences are mixed. On the positive side, online shopping saves time and gives customers access to a far wider range of products and prices. On the negative side, it has contributed to the closure of many local shops, increased packaging waste and created more delivery traffic in residential areas.|40
            """),
        A2Write("quotation-essay", "Responding to a quotation", "Interpret a famous idea and evaluate it", """
            "The only constant in life is change." (attributed to Heraclitus)
            This idea, attributed to the Greek philosopher Heraclitus, suggests that nothing in life remains the same, and that change is the one thing we can rely on. In my view, it contains a deep truth, although it can be interpreted in more than one way.
            On a personal level, the statement seems undeniable. Our bodies, relationships and opinions are constantly developing. Someone who expects their career or friendships to stay exactly the same is likely to be disappointed. Accepting change can therefore help us cope with loss and uncertainty.
            At the level of society, the pace of change has accelerated dramatically. Technologies that were unimaginable a generation ago now shape daily life, and skills learned at school may become outdated within a few years.
            However, it would be misleading to suggest that nothing lasts. Certain human needs — for love, security and meaning — seem remarkably stable across centuries. Perhaps the wiser interpretation is that while circumstances constantly change, our deepest values can give us stability within that change.
            Ultimately, the quotation reminds us not to fear change, but to meet it with flexibility and a clear sense of what matters most.
        """, listOf("1. Introduce and explain the quotation in your own words", "2. Apply it to one area (e.g. personal life)", "3. Apply it to another area (e.g. society)",
            "4. Question or limit it", "5. Conclusion: your interpretation and why it matters"),
            listOf("This idea suggests that…", "In my view, it contains a deep truth, although…", "On a personal level, …", "At the level of society, …", "However, it would be misleading to suggest that…", "Perhaps the wiser interpretation is that…"), """
            M|What should you do first when responding to a quotation?|Explain what it means in your own words.|Copy it several times.|Disagree with it immediately.|Interpret before evaluating.
            M|Why question or limit the quotation?|It shows critical thinking rather than simple agreement.|It shows you don't understand it.|Teachers dislike agreement.|Critical engagement.
            F|The quotation ___ that nothing stays the same.|suggests;implies|Interpreting.
            F|It would be ___ to suggest that nothing lasts.|misleading|Limiting the claim.
            X|This quote means that the life is always changing.|This quotation means that life is always changing.|No article with 'life' in a general sense.
            O|Put the essay in order.|Explain the quotation.;Apply it to personal life.;Apply it to society.;Question its limits.;Give your final interpretation.|Explain, apply, apply, limit, conclude.
            P|Write an introduction to an essay responding to the quotation 'Education is not the filling of a pail, but the lighting of a fire.'|This quotation suggests that the true purpose of education is not to fill students' minds with facts, but to inspire curiosity and a desire to keep learning. In my view, it expresses an important truth about good teaching, although knowledge itself remains an essential foundation for that inspiration.|40
            P|Write a paragraph questioning the limits of the idea 'Money can't buy happiness.'|However, it would be misleading to suggest that money has no effect on happiness. For people who cannot afford food, housing or healthcare, more money can dramatically improve their wellbeing. Research suggests that the effect becomes much weaker once basic needs are met, so perhaps the wiser interpretation is that money cannot buy happiness beyond a certain point.|45
            """),
    )
}
