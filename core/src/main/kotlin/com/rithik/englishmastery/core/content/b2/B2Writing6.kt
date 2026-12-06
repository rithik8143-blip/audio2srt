package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Write

/** B2 writing 51–60: summaries and academic writing. */
internal object B2Writing6 {
    val all = listOf(
        A2Write("argument-summary", "Summarising an argument", "Summarise someone else's argument accurately and neutrally", """
            Original text (extract, 230 words): An article argues that cities should replace lawns in public parks with wild meadows. The author claims that mown grass supports very little wildlife, requires regular watering and mowing, and produces emissions from machinery. Meadows of native flowers, by contrast, support bees, butterflies and birds, need almost no maintenance once established and are more resilient in droughts. The author acknowledges that some residents may see meadows as untidy, and that lawns are still needed for sport and picnics. She therefore recommends converting only part of each park, using clear signs to explain the purpose, and points to a pilot scheme in Bengaluru where complaints fell sharply once residents understood the benefits.
            Summary (75 words):
            In her article, the author argues that cities should convert part of their park lawns into wild meadows. She contends that lawns offer little to wildlife and are costly to maintain, whereas native meadows support insects and birds, need minimal care and cope better with drought. While acknowledging that some people consider meadows untidy and that lawns remain useful for recreation, she proposes partial conversion with explanatory signs, citing a successful pilot in Bengaluru.
        """, listOf("1. Name the source and state the main argument", "2. Key supporting points, in your own words", "3. Any concession or counter-point the author makes",
            "4. The author's conclusion or recommendation", "5. Keep it neutral: no personal opinion"),
            listOf("In her article, the author argues that…", "She contends that…", "… whereas…", "While acknowledging that…, she…", "She proposes…, citing…", "The author concludes that…"), """
            M|What should a summary NOT include?|Your own opinion about the topic|The author's main argument|Key supporting points|Summaries are neutral.
            M|Which verb accurately reports an author's argument?|contends|shouts|believes strongly that I|Reporting verbs.
            F|While ___ that meadows can look untidy, she recommends them.|acknowledging;admitting;accepting|Reporting a concession.
            F|She ___ a successful pilot scheme as evidence.|cites|'cite' = mention as evidence.
            X|The author argue that cities should change their parks.|The author argues that cities should change their parks.|Third person singular.
            O|Put the summary in order.|Name the source and main argument.;Give the key supporting points.;Mention any concession.;State the recommendation.|Summary structure.
            P|Summarise this argument in about 50 words: 'The writer believes that schools should teach cooking. She says many young people cannot prepare basic meals, which leads to poor diets and wasted money. She admits that timetables are full, but suggests replacing one hour of physical education a fortnight, arguing that healthy eating is also part of physical health.'|The writer argues that cooking should be part of the school curriculum, since many young people lack basic cooking skills, which harms their diet and finances. While acknowledging that timetables are crowded, she proposes replacing one fortnightly hour of physical education, contending that nutrition is an essential aspect of physical health.|40
            P|Summarise in about 40 words: 'The report claims that four-day weeks improve productivity. In trials, output stayed the same while sick days fell by a third. However, it warns that the model may not suit hospitals or shops, which need staff every day.'|The report argues that a four-day week can maintain productivity, citing trials in which output remained stable and sick leave fell by a third. It notes, however, that the model may be unsuitable for services requiring daily staffing, such as hospitals and shops.|35
            """),
        A2Write("abstract", "Writing an abstract", "Summarise a study's purpose, method, results and conclusion", """
            Abstract
            This study investigated whether short mindfulness exercises before lectures improve university students' concentration. Previous research has focused largely on longer programmes, and little is known about the effect of brief daily practice.
            Ninety first-year students were randomly assigned to two groups. For six weeks, the intervention group completed a five-minute guided breathing exercise at the start of each morning lecture, while the control group began lectures as normal. Concentration was measured using a standard attention test at the start and end of the study, and students completed a short questionnaire about their stress levels.
            The intervention group showed a significant improvement in attention scores (an average increase of 14%), compared with 3% in the control group. They also reported lower stress levels.
            These findings suggest that even brief mindfulness practice may benefit students' concentration. However, the study was limited to one university and a short period. Further research with larger and more diverse samples is recommended.
        """, listOf("1. Purpose of the study and gap in research", "2. Method: participants, design, measurement", "3. Main results with key figures",
            "4. Conclusion and limitations", "5. Recommendation for further research"),
            listOf("This study investigated whether…", "Little is known about…", "… were randomly assigned to…", "… showed a significant improvement in…", "These findings suggest that…", "Further research … is recommended."), """
            M|What does an abstract contain?|A brief summary of purpose, method, results and conclusion|The full data tables|Only the introduction|A complete overview in miniature.
            M|Which tense is usually used to describe what a study did?|The past simple: 'This study investigated…'|The future: 'This study will investigate…'|The present continuous|Past for completed research.
            F|Participants were randomly ___ to two groups.|assigned;allocated;divided|Research method language.
            F|These findings ___ that brief practice may be beneficial.|suggest;indicate|Cautious conclusion.
            X|The results was significant.|The results were significant.|Plural subject: were.
            O|Put the abstract in order.|Purpose and research gap.;Method.;Results.;Conclusion and limitations.;Recommendation for further research.|Abstract structure.
            P|Write an abstract (about 70 words) for a small study on whether listening to music while studying affects test scores.|This study investigated whether listening to music while studying affects students' test performance. Sixty secondary-school students studied a text for twenty minutes, either in silence or with instrumental music, and then completed a comprehension test. Students who studied in silence scored on average 8% higher. These findings suggest that music may reduce concentration, although the study was small and further research is needed.|53
            P|Write the 'results and conclusion' part of an abstract for a study on a new reading programme.|Children in the programme improved their reading scores by an average of 18%, compared with 6% in the comparison group. Teachers also reported greater enthusiasm for reading. These findings suggest that the programme may be effective, although a longer study is recommended to confirm whether the gains last.|40
            """),
        A2Write("describing-graph", "Describing a graph", "Report trends and comparisons from data accurately", """
            The line graph shows the percentage of households in a city using three types of cooking fuel between 2000 and 2020.
            Overall, the use of LPG gas increased dramatically, while the use of wood and kerosene declined, with LPG becoming the dominant fuel by the end of the period.
            In 2000, wood was the most common fuel, used by around 45% of households, followed by kerosene at 35%. LPG was used by only 20%.
            Over the next two decades, LPG use rose steadily, overtaking kerosene in 2006 and wood in 2010. By 2020, it had reached 85%.
            In contrast, the proportion of households using wood fell sharply, dropping to just 10% by 2020. Kerosene use declined even more rapidly after 2010 and had almost disappeared, at only 5%, by the end of the period.
            These trends suggest a major shift towards cleaner and more convenient cooking fuels over the twenty years.
        """, listOf("1. Introduce what the graph shows (paraphrase the title)", "2. Overview of the main trends", "3. Details of the starting point",
            "4. Main changes with figures and comparisons", "5. (Optional) A brief, careful interpretation"),
            listOf("The line graph shows…", "Overall, … increased dramatically, while…", "… was the most common…, followed by…", "… rose steadily, overtaking…", "In contrast, … fell sharply…", "By 2020, it had reached…"), """
            M|What should the overview of a graph description include?|The most important general trends|Every single figure|Your personal opinion of the data|Big picture first.
            M|Which phrase describes a gradual increase?|rose steadily|dropped sharply|remained stable|Describing change.
            F|LPG use rose steadily, ___ kerosene in 2006.|overtaking;passing|'overtake' = become higher than.
            F|By 2020, the figure had ___ 85%.|reached;risen to|Past perfect with 'by'.
            X|The use of wood was decreased sharply.|The use of wood decreased sharply.|'decrease' here is intransitive; no passive.
            O|Put the graph description in order.|Introduce the graph.;Give an overview of main trends.;Describe the starting point.;Describe key changes with figures.;Offer a brief interpretation.|Data description structure.
            P|Describe this data in about 60 words: Bicycle trips in a city: 2015 – 10,000 per day; 2018 – 15,000; 2021 – 32,000; 2024 – 30,000.|The data shows the number of daily bicycle trips in a city between 2015 and 2024. Overall, cycling became much more popular. Trips increased gradually from 10,000 in 2015 to 15,000 in 2018, before more than doubling to 32,000 in 2021. Since then, the figure has remained fairly stable, falling only slightly to 30,000 in 2024.|45
            P|Write an overview sentence and one comparison sentence for a chart showing that 60% of young people get news from social media, compared with 15% of people over sixty.|Overall, social media is a far more important news source for young people than for older people. While 60% of young people rely on it for news, the figure for those over sixty is only 15%, four times lower.|30
            """),
        A2Write("process-description", "Describing a process", "Explain the stages of a process clearly and objectively", """
            How recycled paper is made
            The process of recycling paper involves several stages, from collection to the production of new paper products.
            First, used paper is collected from homes, offices and recycling centres and transported to a sorting facility. There, it is separated into different types, such as newspapers, cardboard and office paper, because each type is recycled differently.
            Next, the sorted paper is mixed with water and chemicals in a large machine called a pulper, which breaks it down into fibres. This mixture, known as pulp, is then cleaned to remove materials such as plastic, glue and staples.
            After that, the pulp is de-inked: air bubbles are passed through it, and the ink particles stick to the bubbles and are removed from the surface. In some cases, the pulp is also bleached to make it whiter.
            Finally, the clean pulp is spread onto a moving mesh screen, where water drains away. The fibres bond together to form a thin sheet, which is pressed, dried by heated rollers and wound into large rolls, ready to be made into new products.
        """, listOf("1. Introduce the process", "2. Stage 1 with explanation", "3. Stage 2 with explanation", "4. Stage 3 with explanation", "5. Final stage and result"),
            listOf("The process of … involves several stages.", "First, … is collected…", "Next, …", "This mixture, known as…, is then…", "After that, …", "Finally, …, ready to be…"), """
            M|Which grammar is most common in process descriptions?|The passive: 'The paper is collected…'|The future continuous|Imperatives only|Passive focuses on the process.
            M|Why use sequencing words like 'next' and 'after that'?|They help the reader follow the order of stages.|They make the text longer.|They are only for stories.|Clear sequence.
            F|The mixture, ___ as pulp, is then cleaned.|known|'known as' = called.
            F|The sorted paper is ___ down into fibres.|broken|Passive: be broken down.
            X|After that, the pulp is clean to remove plastic.|After that, the pulp is cleaned to remove plastic.|Passive: is + past participle.
            O|Put the stages of making tea in order.|The tea leaves are picked by hand.;They are withered to reduce moisture.;The leaves are rolled and left to oxidise.;They are dried and sorted by size.;The tea is packed and shipped.|Process sequence.
            P|Describe the process of making bread in about 70 words, using the passive and sequencing words.|First, flour, water, yeast and salt are mixed together to form a dough. Next, the dough is kneaded for about ten minutes and left in a warm place to rise. After that, it is shaped into a loaf and left to rise again. Finally, the loaf is baked in a hot oven for around thirty minutes until it is golden brown.|50
            P|Describe the first two stages of a process you know well, using the passive.|First, the cotton is harvested and transported to a factory, where the seeds are removed. Next, the fibres are cleaned, combed and spun into long threads, which are then wound onto large spools ready for weaving.|30
            """),
        A2Write("extended-definition", "Writing an extended definition", "Define a complex concept with explanation and examples", """
            What is "resilience"?
            In psychology, resilience refers to a person's ability to adapt successfully to difficulty, such as illness, loss or major stress. It does not mean that resilient people avoid pain or never feel upset; rather, it describes their capacity to recover and continue functioning.
            The term originally comes from physics, where it describes a material's ability to return to its original shape after being bent or stretched. This comparison is useful: just as a resilient material bends without breaking, a resilient person may be deeply affected by a crisis without being permanently damaged.
            Research suggests that resilience is not a fixed personality trait but something that can be developed. Factors that support it include strong relationships, the ability to manage emotions and a sense of purpose. For example, studies of children who grew up in very difficult circumstances found that having just one supportive adult greatly increased their chances of doing well later in life.
            Resilience, then, is best understood not as toughness but as flexibility: the ability to bend, adapt and grow in the face of adversity.
        """, listOf("1. Formal definition (term + category + key features)", "2. What it is NOT (to avoid misunderstanding)", "3. Origin or comparison",
            "4. Research, factors or examples", "5. A concluding restatement"),
            listOf("In …, … refers to…", "It does not mean that…; rather, it describes…", "The term originally comes from…", "This comparison is useful: just as…, …", "Research suggests that… is not … but…", "…, then, is best understood not as… but as…"), """
            M|Why explain what a concept is NOT?|To prevent common misunderstandings|To make the text longer|Because definitions are always negative|Clarify boundaries.
            M|Which sentence gives a formal definition?|Resilience refers to a person's ability to adapt to difficulty.|Resilience is good.|Everyone needs resilience.|Term + meaning.
            F|In psychology, resilience ___ to the ability to recover from difficulty.|refers|'refer to'.
            F|It is best understood not as toughness, ___ as flexibility.|but|'not as X but as Y'.
            X|The term is coming originally from physics.|The term originally comes from physics.|Present simple for facts.
            O|Put the extended definition in order.|Give a formal definition.;Explain what it does not mean.;Explain its origin or a comparison.;Give research or examples.;Restate the definition.|Definition structure.
            P|Write a formal definition (with what it is and is not) of 'procrastination'.|Procrastination refers to the habit of delaying tasks that need to be done, often by doing less important or more enjoyable activities instead. It does not simply mean laziness; rather, research suggests it is often a way of avoiding uncomfortable feelings such as anxiety or fear of failure.|40
            P|Write a paragraph explaining a concept (e.g. 'opportunity cost', 'empathy') with an example.|Empathy is the ability to understand and share another person's feelings. For example, when a friend fails an exam, an empathetic person does not simply tell them to try harder; they imagine how disappointed and worried their friend must feel, and respond in a way that shows they understand.|40
            """),
        A2Write("critical-response", "A critical response to an article", "Summarise a text briefly, then evaluate its argument", """
            Response to "Homework is a waste of time"
            In this article, the author argues that homework should be abolished for all school students, claiming that it causes stress, reduces family time and has little effect on learning.
            The article makes some valid points. It is true that excessive homework can harm wellbeing, and the author cites research showing weak links between homework and achievement for young children.
            However, the argument has several weaknesses. Firstly, the author generalises from studies of primary school children to all ages, even though research suggests homework is considerably more beneficial for older students. Secondly, the article relies heavily on interviews with three unhappy parents, which is hardly representative. Finally, it does not consider the quality of homework: a short, well-designed reading task is very different from hours of repetitive exercises.
            In my view, the author is right to question the amount of homework, but wrong to reject it altogether. A more convincing conclusion would be that homework should be limited, purposeful and appropriate to students' ages.
        """, listOf("1. Brief summary of the article's main argument", "2. Acknowledge strengths", "3. Analyse weaknesses (evidence, logic, missing points)",
            "4. Your overall evaluation and a more convincing position"),
            listOf("In this article, the author argues that…", "The article makes some valid points.", "However, the argument has several weaknesses.", "… generalises from… to…",
                "… relies heavily on…, which is hardly representative.", "A more convincing conclusion would be that…"), """
            M|What is the difference between a summary and a critical response?|A critical response evaluates the argument's strengths and weaknesses.|A critical response just repeats the summary.|A summary always disagrees.|Evaluation is the key.
            M|Which is a valid criticism of evidence?|The author relies on three interviews, which isn't representative.|I don't like the author.|The article is too short.|Evaluate evidence, not the person.
            F|The author ___ from studies of young children to all students.|generalises;generalizes|Identifying a logical flaw.
            F|The article ___ heavily on personal stories.|relies|'rely on'.
            X|The author doesn't considers the quality of homework.|The author doesn't consider the quality of homework.|Base form after 'doesn't'.
            O|Put the critical response in order.|Summarise the argument.;Acknowledge strengths.;Analyse weaknesses.;Give your overall evaluation.|Critical response structure.
            P|Write a paragraph identifying two weaknesses in an article that claims 'Video games make children violent', based on one small study.|However, the argument has two serious weaknesses. Firstly, it relies on a single study of only forty children, which is too small to support such a broad claim. Secondly, it confuses correlation with causation: children who are already aggressive may simply choose violent games, rather than the games causing the aggression.|43
            P|Write a concluding evaluation for a critical response to an article arguing that all cars should be banned from cities.|In my view, the author is right to highlight the health and environmental costs of city traffic, but wrong to propose a complete ban. Such a policy ignores the needs of disabled people, emergency services and deliveries. A more convincing conclusion would be to restrict private cars in city centres while improving public transport.|45
            """),
        A2Write("source-synthesis", "Combining information from two sources", "Synthesise two texts into one coherent paragraph", """
            Source A (a health report): Regular physical activity reduces the risk of heart disease by up to 35% and improves mental health. Adults should do at least 150 minutes of moderate exercise a week.
            Source B (a survey): Only 34% of adults in the country meet the recommended exercise levels. The most common reasons given are lack of time (58%) and lack of safe places to exercise (27%).
            Synthesis:
            Although regular exercise brings significant health benefits, most adults are not doing enough. According to a recent health report, at least 150 minutes of moderate activity a week can reduce the risk of heart disease by up to 35% and improve mental health. However, a national survey found that only around a third of adults meet this target, with the majority citing lack of time and over a quarter mentioning a lack of safe spaces. Taken together, these sources suggest that encouraging people to exercise is not only a matter of awareness, but also of creating opportunities and safe environments for activity.
        """, listOf("1. A topic sentence that connects both sources", "2. Key information from Source A, with attribution", "3. Key information from Source B, linked with a contrast or addition",
            "4. A conclusion showing what the sources reveal together"),
            listOf("Although…, …", "According to…, …", "However, … found that…", "with the majority citing…", "Taken together, these sources suggest that…", "… is not only a matter of…, but also of…"), """
            M|What is synthesis?|Combining information from different sources into one connected argument|Summarising each source separately|Copying both sources|Synthesis connects ideas.
            M|Which phrase shows what the sources reveal together?|Taken together, these sources suggest that…|Source A says this. Source B says that.|I think both are good.|Drawing a combined conclusion.
            F|___ to a recent survey, most adults don't exercise enough.|According|Attributing information.
            F|Taken ___, these findings suggest a clear need for action.|together|'Taken together'.
            X|According to the survey, it says that most people are busy.|According to the survey, most people are busy.;The survey says that most people are busy.|Don't combine 'according to' with 'it says'.
            O|Put the synthesis in order.|A topic sentence linking both sources.;Information from the first source.;Information from the second source.;A combined conclusion.|Synthesis structure.
            P|Synthesise these two sources in about 60 words. Source A: Reading for pleasure improves vocabulary and empathy. Source B: Teenagers now spend an average of eight minutes a day reading for pleasure, compared with over two hours on social media.|Although reading for pleasure offers important benefits, teenagers do very little of it. Research shows that it improves both vocabulary and empathy. However, a recent study found that teenagers spend only eight minutes a day reading for enjoyment, compared with over two hours on social media. Taken together, these findings suggest that schools and parents need to make reading more appealing.|50
            P|Write a topic sentence and a combined conclusion for a synthesis of a source about the benefits of trees in cities and a source about cities cutting down trees for new roads.|Although trees provide cities with cleaner air, shade and lower temperatures, many are being removed to make space for roads. Taken together, these sources suggest that urban planners must treat trees as essential infrastructure rather than as obstacles to development.|34
            """),
        A2Write("research-proposal", "A short research proposal", "Propose a small study with a question, method and justification", """
            Research proposal: Do students learn vocabulary better from flashcards or from reading?
            Background
            Learners of English are often advised either to study vocabulary lists with flashcards or to learn words naturally through extensive reading. However, few studies have compared the two methods directly with learners at the same level.
            Research question
            Which method leads to better long-term retention of new vocabulary among B1-level adult learners: flashcard study or extensive reading?
            Method
            Forty learners will be divided randomly into two groups. Over four weeks, both groups will be exposed to the same sixty target words. Group A will study them using digital flashcards for twenty minutes a day; Group B will read graded texts containing the words for the same amount of time. Vocabulary knowledge will be tested before the study, immediately after and again one month later.
            Expected outcome and significance
            It is expected that flashcards will produce better short-term results, while reading may lead to better long-term retention. The findings could help teachers and learners make more informed choices about how to spend limited study time.
            Limitations
            The sample is small, and the study covers only one level and a short period.
        """, listOf("1. Title as a question", "2. Background: why the question matters and the gap", "3. Precise research question", "4. Method: participants, procedure, measurement",
            "5. Expected outcome and significance", "6. Limitations"),
            listOf("However, few studies have…", "Which … leads to better…?", "… will be divided randomly into…", "… will be tested before…, immediately after and…", "It is expected that…", "The findings could help…"), """
            M|What makes a research question good?|It is precise and can be answered with the planned method.|It is very broad and general.|It contains several unrelated questions.|Precision is key.
            M|Which tense is mainly used to describe the method in a proposal?|The future: 'Forty learners will be divided…'|The past simple|The present perfect|Proposals describe future work.
            F|However, few studies have ___ the two methods directly.|compared|Identifying a research gap.
            F|It is ___ that the first group will perform better.|expected;predicted;anticipated|Expected outcome.
            X|Participants will divided in two groups.|Participants will be divided into two groups.|Future passive: will be + past participle; 'into'.
            O|Put the research proposal in order.|Background and research gap.;Research question.;Method.;Expected outcome and significance.;Limitations.|Proposal structure.
            P|Write a research question and a method paragraph for a small study on whether students concentrate better in the morning or afternoon.|Research question: Do university students perform better on attention tasks in the morning or in the afternoon? Method: Thirty students will complete the same type of attention test twice, once at nine in the morning and once at three in the afternoon, on different days. The order will be randomised, and results will be compared using average scores.|40
            P|Write the 'Background' paragraph for a proposal to study whether walking meetings improve creativity at work.|Many companies are encouraging employees to hold meetings while walking, claiming it improves energy and creativity. Some laboratory studies suggest that walking can increase creative thinking. However, few studies have tested whether walking meetings produce better ideas in real workplaces, which this study aims to investigate.|39
            """),
        A2Write("comparing-sources", "Comparing two viewpoints", "Compare how two writers approach the same issue", """
            Two views on working from home
            Writers Anand Rao and Sophie Martin both discuss the rise of working from home, but they reach very different conclusions.
            Rao, writing in a business magazine, focuses mainly on productivity. He argues that remote workers are more efficient because they avoid commuting and office distractions, supporting his view with data from a large technology company. His tone is enthusiastic, and he presents remote work as the future of most office jobs.
            Martin, by contrast, writes from a social perspective. While she accepts that remote work offers flexibility, she is concerned about its effect on young employees, who, she claims, miss out on informal learning and mentoring. Her evidence comes mainly from interviews with graduates, and her tone is more cautious.
            The two writers therefore differ not only in their conclusions but also in their priorities: Rao is primarily concerned with output, Martin with people's development. Both make reasonable points, and a balanced view might combine their insights by supporting flexible work while creating structured opportunities for younger staff to learn in person.
        """, listOf("1. Introduce both writers and the shared topic", "2. Writer A: focus, argument, evidence, tone", "3. Writer B: focus, argument, evidence, tone (with contrast)",
            "4. Compare their differences and evaluate"),
            listOf("… both discuss…, but they reach very different conclusions.", "… focuses mainly on…", "His tone is…", "…, by contrast, writes from a … perspective.", "While she accepts that…, she is concerned about…", "The two writers therefore differ not only in… but also in…"), """
            M|What should you compare when analysing two writers?|Their focus, arguments, evidence and tone|Only their names|Only their conclusions|A complete comparison.
            M|Which linker introduces a contrast between the two writers?|By contrast|Furthermore|For example|Contrast.
            F|Martin, ___ contrast, writes from a social perspective.|by|'by contrast'.
            F|They differ not only in their conclusions ___ also in their priorities.|but|'not only… but also…'.
            X|Both writers discusses the same topic.|Both writers discuss the same topic.|Plural subject: discuss.
            O|Put the comparison in order.|Introduce both writers and the topic.;Analyse the first writer.;Analyse the second writer.;Compare and evaluate.|Comparative analysis structure.
            P|Write a paragraph comparing two people's views on whether children should have smartphones, focusing on their priorities.|The two parents differ mainly in their priorities. Mr Shah is chiefly concerned with safety, arguing that a phone allows him to contact his daughter at any time. Mrs Kumar, by contrast, focuses on her son's development, worrying that constant access to games and social media will affect his sleep and concentration.|40
            P|Write a concluding paragraph evaluating two different views on tourism in a small town.|The two writers therefore differ not only in their conclusions but also in their perspectives: one sees tourism as an economic opportunity, the other as a threat to local culture. Both make valid points, and a balanced approach might welcome visitors while limiting numbers in the most sensitive areas.|40
            """),
        A2Write("case-study", "Analysing a case study", "Identify problems, causes and solutions in a real situation", """
            Case study: The failure of a neighbourhood café
            Summary of the case
            "Bean There", a small café, opened in a residential area in 2022 and closed eighteen months later, despite positive reviews of its coffee and food.
            Key problems
            The case suggests three main problems. First, the location was poorly chosen: the café was on a quiet street with little passing trade, and most local residents commuted to offices during the day. Second, opening hours (10 a.m. to 6 p.m.) did not match customers' routines; it was closed during the busy early-morning and evening periods. Third, the owners spent heavily on interior design but almost nothing on marketing.
            Analysis
            These problems were connected. Because few people passed the café and no marketing was done, awareness remained low. The owners' assumption that "good coffee will sell itself" proved mistaken.
            Recommendations
            Had the owners researched local habits, they might have opened from 7 to 10 a.m. and 5 to 9 p.m., offered takeaway breakfasts for commuters and used social media and partnerships with nearby offices to attract customers.
            Lessons
            The case illustrates that product quality alone is rarely enough; understanding customers and making them aware of the business are equally important.
        """, listOf("1. Summarise the case briefly", "2. Identify the key problems", "3. Analyse causes and connections", "4. Recommend what could have been done", "5. General lessons"),
            listOf("The case suggests three main problems.", "… did not match customers' routines.", "These problems were connected.", "The owners' assumption that… proved mistaken.", "Had the owners…, they might have…", "The case illustrates that…"), """
            M|What does case study analysis require beyond description?|Explaining causes and recommending solutions|Repeating the facts|Giving only an opinion|Analysis and recommendations.
            M|What does 'Had the owners researched…' mean?|If the owners had researched…|The owners had researched…|Did the owners research?|Inverted third conditional.
            F|___ the company listened to its staff, it might have avoided the strike.|Had|Inverted third conditional.
            F|The assumption that quality sells itself ___ mistaken.|proved|'prove' = turn out to be.
            X|If they would have researched the market, they would succeed.|If they had researched the market, they would have succeeded.|Third conditional: had + pp, would have + pp.
            O|Put the case study analysis in order.|Summarise the case.;Identify key problems.;Analyse causes.;Make recommendations.;Draw general lessons.|Case analysis structure.
            P|Write the 'Key problems' paragraph for a case study about a mobile app that lost most of its users within a year.|The case suggests three main problems. First, the app was launched before it had been properly tested, and many early users experienced crashes. Second, the company ignored negative reviews instead of responding to them. Third, a competitor launched a similar free app, while this one charged a monthly fee.|41
            P|Write a 'Recommendations' paragraph using 'Had…' for the same case study.|Had the company tested the app more thoroughly before launch, it might have avoided the crashes that drove early users away. It could also have responded publicly to reviews, showing that it was listening, and offered a free basic version to compete with its rival.|35
            """),
    )
}
