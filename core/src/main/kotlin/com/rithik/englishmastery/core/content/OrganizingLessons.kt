package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Framework
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.TopicCategory.*

/** Module B — Organizing Thoughts. */
internal object OrganizingLessons {
    private val M = Module.ORGANIZING_THOUGHTS
    private val T = MistakeCategory.THOUGHT_ORGANIZATION

    val frameworks = listOf(
        Framework("peec", "Point → Explanation → Example → Conclusion", listOf("Point", "Explanation", "Example", "Conclusion"),
            "Explaining an idea or an opinion in one paragraph or a 1–2 minute answer.",
            mapOf("Explanation" to listOf("because", "this means", "the reason"), "Example" to listOf("for example", "for instance", "such as"), "Conclusion" to listOf("so", "therefore", "that is why", "overall"))),
        Framework("investigation", "Question → Investigation → Evidence → Analysis → Discovery → Conclusion",
            listOf("Question", "Investigation", "Evidence", "Analysis", "Discovery", "Conclusion"),
            "Explaining how you reached an understanding: research, analysis, complex topics.",
            mapOf("Evidence" to listOf("data", "studies", "we found", "research"), "Analysis" to listOf("this suggests", "this means", "this shows"), "Discovery" to listOf("surprisingly", "what we found", "interestingly"))),
        Framework("problem-solution", "Problem → Cause → Solution → Result", listOf("Problem", "Cause", "Solution", "Result"),
            "Proposals, complaints, workplace improvements, essays about social issues.",
            mapOf("Cause" to listOf("because", "due to", "caused by"), "Solution" to listOf("should", "could", "one solution"), "Result" to listOf("as a result", "this would", "which means"))),
        Framework("argument", "Claim → Reasons → Evidence → Counter-argument → Response → Conclusion",
            listOf("Claim", "Reasons", "Evidence", "Counter-argument", "Response", "Conclusion"),
            "Debates, persuasive essays and presentations.",
            mapOf("Counter-argument" to listOf("some people argue", "critics", "on the other hand"), "Response" to listOf("however", "but", "nevertheless"))),
        Framework("sequence", "First → Then → After that → Finally", listOf("First", "Then", "After that", "Finally"),
            "Stories, instructions and processes.", mapOf("Sequence" to listOf("first", "then", "after that", "finally"))),
        Framework("compare", "Criteria → Side A → Side B → Verdict", listOf("Criteria", "Side A", "Side B", "Verdict"),
            "Comparing options, products, places or viewpoints.", mapOf("Contrast" to listOf("whereas", "while", "in contrast", "on the other hand"))),
    )

    val all: List<Lesson> = listOf(
        lesson("ot-a1-mainidea", M, A1, 1, "One main idea", "Decide your point before you speak", listOf("main-idea")) {
            section("Know your point", "Before you answer, decide the ONE thing you want to say. Say it first, in one simple sentence. Then add support.",
                "Question: Do you like your city?", "Main idea: Yes, I like my city because it is friendly.", "✗ Well, there is a market, and the weather, and my school is... | No main idea.")
            section("Support", "After the main idea, add one or two supporting details: a reason, a fact or an example.",
                "I like my city. The people are friendly and the food is cheap.")
            exercises(T, listOf("main-idea"), EVERYDAY) {
                mcq("Which sentence is the main idea? 'Mornings are my favourite time. The streets are quiet. I can think clearly. I drink tea on my balcony.'",
                    listOf("Mornings are my favourite time.", "The streets are quiet.", "I drink tea on my balcony."), 0,
                    "The first sentence states the point; the others support it.", cat = MistakeCategory.READING)
                mcq("Which detail does NOT support this main idea: 'My job is stressful.'?", listOf("I like the colour of my office.", "I work long hours.", "My deadlines are very short."), 0,
                    "The colour of the office has nothing to do with stress.")
                mcq("Choose the best first sentence for an answer to: 'How can you make a good decision?'",
                    listOf("You can make a good decision by thinking about the results first.", "Yesterday I ate pizza.", "Decisions are words."), 0,
                    "It answers the question directly in one sentence.")
                paragraph("Answer in 2–3 sentences: Do you like your city? Start with your main idea.", "Yes, I like my city. The people are friendly, and there are many parks where I can walk.",
                    sentences(2), Signals.reason, minW(15))
                paragraph("Answer in 2–3 sentences: How can you make a good decision?", "A good decision starts with clear information. First, I think about the results of each choice. Then I choose the one with the fewest problems.",
                    sentences(2), minW(15), topic = CRITICAL_THINKING)
            }
        },
        lesson("ot-a1-because", M, A1, 2, "Giving a reason", "Point + because + reason", listOf("main-idea", "conjunctions")) {
            section("Point and reason", "A simple explanation has two parts: what you think, and why. Join them with 'because'.",
                "I like working early because the office is quiet.", "Exercise is important because it keeps your body strong.")
            section("So", "'So' gives the result: The office is quiet, so I work early.",
                "It was raining, so I took an umbrella.")
            exercises(T, listOf("conjunctions"), EVERYDAY) {
                combine("Exercise is important. It keeps your body strong.", "Exercise is important because it keeps your body strong.", "Exercise is important, because it keeps your body strong.",
                    why = "Point + because + reason.", cat = T)
                combine("The shop was closed. I went home.", "The shop was closed, so I went home.", "I went home because the shop was closed.", "Because the shop was closed, I went home.",
                    why = "Cause → so → result.", cat = T)
                mcq("Choose the correct joining word: 'I was hungry, ___ I made a sandwich.'", listOf("so", "because", "but"), 0, "Result → so.")
                paragraph("Explain why exercise is important. Use 'because' at least once.", "Exercise is important because it keeps our bodies strong. It also helps us sleep better, so we feel more energetic.",
                    Signals.reason, minW(12), sentences(2), topic = SCIENCE)
                paragraph("Why do people make friends? Give one reason and one example.", "People make friends because they want to share their lives. For example, a friend can help you when you have a problem.",
                    Signals.reason, Signals.example, minW(15), topic = SOCIAL)
            }
        },
        lesson("ot-a2-sequence", M, A2, 1, "Putting events in order", "First, then, after that, finally", listOf("logical-order")) {
            section("Time order", "For stories, routines and instructions, follow the order things happen. Sequence words guide the listener.",
                "First, I boil the water. Then I add the tea leaves. After that, I add milk. Finally, I add sugar.")
            section("Don't jump around", "If you go back in time, say so clearly: 'Before that, ...'.",
                "✗ I went to bed. I had dinner. I came home. | The listener has to reorder the events.")
            exercises(T, listOf("logical-order"), EVERYDAY) {
                order("Put the steps of making tea in order.", listOf("First, boil some water.", "Then put a tea bag in a cup.", "After that, pour the hot water into the cup.", "Finally, add milk if you like."),
                    "Instructions follow the order in which you do things.")
                order("Put the story in order.", listOf("Last Sunday, I went to the market.", "I bought vegetables and some fruit.", "On the way home, it started to rain.", "I got home completely wet, but I laughed about it."),
                    "Stories start with the setting, then events in time order, then the ending.")
                paragraph("Describe your morning routine in 4 sentences using sequence words.", "First, I wake up at six and drink water. Then I go for a short walk. After that, I have breakfast with my family. Finally, I leave for work at eight.",
                    Signals.sequence, sentences(4), minW(25))
                paragraph("Give instructions: how do you get from your home to the nearest shop?", "First, leave the building and turn left. Then walk straight for two minutes. After that, cross the road at the traffic lights. Finally, the shop is on your right.",
                    Signals.sequence, sentences(3), minW(20))
            }
        },
        lesson("ot-a2-details", M, A2, 2, "Adding details and examples", "Make your point clear with specifics", listOf("main-idea")) {
            section("General → specific", "Start general, then become specific. Specific details make your point believable.",
                "My neighbourhood is noisy. | General.", "Every night, motorbikes race down the main road until 1 a.m. | Specific.")
            section("Example signals", "Use 'for example', 'for instance' or 'such as' to introduce an example.",
                "I enjoy outdoor activities, such as hiking and cycling.")
            exercises(T, listOf("main-idea"), EVERYDAY) {
                mcq("Which sentence is the most specific support for 'My grandmother is very active'?", listOf("She walks five kilometres every morning, even at 78.", "She is a nice person.", "Old people are interesting."), 0,
                    "Specific details (numbers, actions) are the strongest support.")
                mcq("Which phrase introduces an example?", listOf("for instance", "however", "in conclusion"), 0, "'For instance' = for example.")
                paragraph("Describe a person you know well. Give a main idea and two specific details.", "My cousin Meera is very generous. Last month she gave her bike to a student who couldn't afford one. She also cooks for her elderly neighbour every weekend.",
                    sentences(3), minW(25), Signals.example.copy(label = "Gives specific details or an example"), topic = SOCIAL)
                paragraph("Describe a place you love. Use 'for example' or 'such as'.", "I love the beach near my town. There are many things to do, such as swimming, playing volleyball and watching the sunset.",
                    Signals.example, minW(18))
            }
        },
        lesson("ot-b1-peec", M, B1, 1, "Point → Explanation → Example → Conclusion", "A reliable structure for any explanation", listOf("peec")) {
            section("The four steps", """
                Point: state your idea in one sentence.
                Explanation: say why or how it is true.
                Example: give a specific case.
                Conclusion: return to your point and say why it matters.
            """, "Point: Reading every day improves your English.", "Explanation: It shows you how real sentences are built.",
                "Example: After three months of reading news articles, I started using 'however' and 'as a result' naturally.", "Conclusion: So even 15 minutes of reading a day is worth it.")
            section("Signal each step", "Explanation: because / this is because / this means. Example: for example / for instance. Conclusion: so / therefore / that's why.")
            exercises(T, listOf("peec"), CRITICAL_THINKING) {
                order("Put this PEEC paragraph in order.", listOf("Exercise improves mood.", "This is because physical activity releases chemicals that reduce stress.", "For example, many people feel calmer after a twenty-minute walk.", "Therefore, even short daily exercise is worth the effort."),
                    "Point → Explanation → Example → Conclusion.")
                mcq("Which sentence is an EXPLANATION, not an example?", listOf("This is because cities offer more jobs.", "For example, my uncle moved to Mumbai.", "Overall, cities attract young people."), 0,
                    "An explanation says why; an example shows a specific case.")
                paragraph("Explain why exercise is important using Point → Explanation → Example → Conclusion.", "Exercise is essential for a healthy life. This is because it strengthens the heart and reduces stress. For example, people who walk for thirty minutes a day have a lower risk of heart disease. Therefore, everyone should find a form of exercise they enjoy.",
                    sentences(4), Signals.reason, Signals.example, Signals.conclusion, minW(40), topic = SCIENCE)
                paragraph("Is it better to work from home or from an office? Answer with PEEC.", "I think working from an office is better for new employees. This is because they learn faster by watching experienced colleagues. For instance, in my first job I learned how to handle clients just by listening to my manager's calls. That is why I recommend at least some office time in the first year.",
                    sentences(4), Signals.reason, Signals.example, Signals.conclusion, minW(45), topic = PROFESSIONAL)
            }
        },
        lesson("ot-b1-cause", M, B1, 2, "Cause and effect", "Explain why things happen and what follows", listOf("cause-effect")) {
            section("Draw the arrow", "Decide which event causes which: A → B. Then choose a connector.",
                "Prices rose sharply. As a result, sales fell.", "Sales fell because prices rose sharply.", "Due to the rise in prices, sales fell.")
            section("Chains", "Many explanations are chains: A leads to B, which leads to C.",
                "Less sleep leads to poor concentration, which in turn causes more mistakes at work.")
            section("Careful claims", "Two things happening together doesn't prove one caused the other. Say 'is linked to' when you are not sure.")
            exercises(T, listOf("cause-effect"), SCIENCE) {
                mcq("Which sentence shows the cause correctly?", listOf("The roads were icy, so there were many accidents.", "There were many accidents, so the roads were icy.", "The roads were icy because there were many accidents."), 0,
                    "Ice causes accidents, not the other way round.")
                mcq("Choose the connector: 'He didn't prepare for the interview. ___, he didn't get the job.'", listOf("As a result", "However", "For example"), 0, "Result → as a result.")
                order("Put the cause-and-effect chain in order.", listOf("People spend more time on their phones before bed.", "The blue light delays the release of sleep hormones.", "As a result, they fall asleep later.", "This leads to tiredness and poor concentration the next day."),
                    "Each step causes the next.")
                paragraph("Explain why misinformation spreads quickly online. Show at least two causes and one effect.", "Misinformation spreads quickly because shocking stories attract more attention than careful ones. In addition, people often share posts without checking the source. As a result, false claims can reach millions of people before anyone corrects them.",
                    Signals.reason, Signals.effect, minW(40), sentences(3), topic = CRITICAL_THINKING)
            }
        },
        lesson("ot-b1-compare", M, B1, 3, "Comparing two things", "Same criteria, both sides, then a verdict", listOf("comparison")) {
            section("Choose criteria", "Decide what you are comparing: cost, time, quality, convenience, effect on health...",
                "In terms of cost, trains are cheaper than planes. In terms of time, however, planes are much faster.")
            section("Point by point", "Compare both things on each criterion, then give a verdict.",
                "Overall, for journeys under 500 km, the train is the better choice.")
            exercises(T, listOf("comparison"), DEBATE) {
                mcq("Which sentence compares on the same criterion?", listOf("Buses are cheaper than taxis, but taxis are faster.", "Buses are red, and taxis are fast.", "Buses exist."), 0,
                    "It compares both on cost and on speed.")
                mcq("Which word shows contrast between two sides?", listOf("whereas", "because", "first"), 0, "'Whereas' contrasts two facts.")
                paragraph("Compare living in a city with living in a village. Use at least two criteria and give a verdict.", "In terms of opportunities, cities offer far more jobs and education than villages. However, villages are usually quieter and less polluted. Living costs are also lower in villages, whereas city rents can be very high. Overall, a city is better for building a career, but a village is better for a calm family life.",
                    Signals.contrast, Signals.conclusion, sentences(4), minW(45), topic = EVERYDAY)
                paragraph("Compare two different viewpoints on whether students should wear uniforms.", "Supporters of uniforms argue that they reduce competition over clothes and create a sense of belonging. Opponents, on the other hand, believe uniforms limit self-expression. While both views have merit, I think uniforms are useful in younger grades but less necessary for older students.",
                    Signals.contrast, Signals.counter, minW(40), sentences(3), topic = DEBATE)
            }
        },
        lesson("ot-b2-problem", M, B2, 1, "Problem → Cause → Solution → Result", "Structure proposals and analyses", listOf("problem-solution")) {
            section("Diagnose, then prescribe", """
                Problem: what is wrong, with evidence.
                Cause: why it happens.
                Solution: a specific action.
                Result: the expected benefit (and any risk).
            """, "Problem: Customers wait 20 minutes on the phone.", "Cause: One person handles every call.", "Solution: Add an automatic call-back option.", "Result: Waiting time should fall by half.")
            exercises(T, listOf("problem-solution"), PROFESSIONAL) {
                order("Put the proposal in order.", listOf("Many employees arrive late on Mondays.", "This is mainly because the Monday morning bus service is reduced.", "We could move the weekly meeting from 9:00 to 10:00.", "As a result, everyone could attend without stress, and the meeting would start on time."),
                    "Problem → Cause → Solution → Result.")
                mcq("Which is a SOLUTION, not a cause?", listOf("We could introduce flexible start times.", "Traffic is heavy in the morning.", "Many staff live far away."), 0, "A solution proposes an action.")
                paragraph("A local park is full of litter. Write a short proposal using Problem → Cause → Solution → Result.", "The park near the market is covered in litter every weekend. This happens because there are only two bins for hundreds of visitors. The council should install more bins and empty them on Sunday evenings. As a result, the park would stay clean and more families would use it.",
                    Signals.reason, Signals.solution, Signals.effect, sentences(4), minW(50), topic = SOCIAL)
                paragraph("Describe a problem at work or college and propose a solution.", "In our team, important decisions are often lost in long email threads. The cause is that we have no shared place to record decisions. One solution is a simple decision log that everyone can see. This would save time and prevent repeated discussions.",
                    Signals.reason, Signals.solution, sentences(4), minW(45), topic = PROFESSIONAL)
            }
        },
        lesson("ot-b2-argument", M, B2, 2, "Building an argument", "Claim, reasons, evidence, counter-argument, response", listOf("argument-structure")) {
            section("The structure", "Claim → Reasons → Evidence → Counter-argument → Response → Conclusion. Answering the strongest objection makes your argument more convincing, not less.",
                "Claim: Cities should invest in cycling lanes.", "Reason: They reduce traffic and pollution.", "Evidence: Cities that built protected lanes saw more people cycling to work.",
                "Counter-argument: Some say the climate is too hot for cycling.", "Response: However, shaded routes and e-bikes reduce that problem.", "Conclusion: On balance, cycling lanes are a smart investment.")
            exercises(T, listOf("argument-structure"), DEBATE) {
                mcq("Which sentence is a counter-argument?", listOf("Some people argue that the cost is too high.", "Cycling is healthy.", "In conclusion, we should act."), 0, "It presents the other side.")
                mcq("Which response to a counter-argument is strongest?", listOf("However, the long-term savings in healthcare outweigh the initial cost.", "That is wrong.", "I don't care about the cost."), 0,
                    "It answers the objection with a reason.")
                paragraph("Present an argument supported by evidence: Should schools teach financial skills?", "Schools should teach basic financial skills. Many young adults leave school without knowing how to budget or avoid debt. Surveys show that people who learn about money early save more later in life. Some argue that families should teach this, but not every family has the knowledge. Therefore, schools are the fairest place to teach it.",
                    Signals.reason, Signals.evidence, Signals.counter, Signals.conclusion, minW(60), sentences(5), topic = DEBATE)
            }
        },
        lesson("ot-b2-summary", M, B2, 3, "Summarizing", "Main idea and key points, in your own words", listOf("summarizing")) {
            section("What to keep", "Keep the main idea and 2–3 key points. Remove examples, numbers and repetition. Use your own words and stay neutral.",
                "The article argues that... It points out that... It concludes that...")
            exercises(T, listOf("summarizing"), SCIENCE) {
                mcq("Which is the best one-sentence summary? 'Many people believe multitasking makes them productive. However, research shows that switching between tasks costs time and increases errors. Focusing on one task at a time is usually faster overall.'",
                    listOf("Although multitasking feels productive, research suggests that focusing on one task is usually faster and more accurate.", "Many people believe things.", "Research shows that switching between tasks costs time and increases errors, and many people believe multitasking makes them productive."), 0,
                    "It keeps the main idea and the key evidence in new words.", cat = MistakeCategory.READING)
                paragraph("Summarise in 2 sentences: 'Cities around the world are planting more trees. Trees cool streets during heatwaves, reduce air pollution and improve mental health. Planting is cheap compared to other cooling methods, but trees need years of care before they help.'",
                    "Cities are planting trees because they cool streets, clean the air and support mental health. Although trees are a cheap solution, they only help after years of care.",
                    sentences(2), maxW(50), keeps("Keeps the key ideas", "tree", "cool", "care"), topic = SCIENCE)
            }
        },
        lesson("ot-c1-investigation", M, C1, 1, "Investigating a question", "Question → Investigation → Evidence → Analysis → Discovery → Conclusion", listOf("investigation")) {
            section("Take the listener on the journey", "When a topic is complex, explain how understanding was reached, not just the conclusion. This builds trust and makes the conclusion easier to accept.",
                "Question: Why do people believe misinformation?", "Investigation: Researchers compared how people judge true and false headlines.",
                "Evidence: People rated familiar headlines as more accurate, even false ones.", "Analysis: Repetition creates a feeling of truth.",
                "Discovery: Simply repeating a correction can strengthen the myth.", "Conclusion: Effective corrections should state the truth first, then explain the myth briefly.")
            exercises(T, listOf("investigation"), CRITICAL_THINKING) {
                order("Put the investigation in order.", listOf("Why do some teams make better decisions than others?", "We compared twenty project teams over a year.", "Teams that recorded disagreements made fewer costly mistakes.", "This suggests that open disagreement helps teams test their assumptions.", "Surprisingly, the most harmonious teams performed worst.", "So leaders should actively invite dissent before decisions."),
                    "Question → Investigation → Evidence → Analysis → Discovery → Conclusion.")
                paragraph("Explain how people develop beliefs, using the investigation structure (you may imagine plausible evidence and say so).", "How do people form their beliefs? If we look at how children learn, we see that they first adopt the views of people they trust. Studies of adults show the same pattern: we judge information partly by who says it. This suggests that beliefs are social as much as logical. The surprising implication is that facts alone rarely change minds. Therefore, changing a belief often requires building trust first.",
                    Signals.evidence, anyOf("Analyses the evidence (this suggests, this shows, this means)", "this suggests", "this shows", "this means", "which suggests", "indicates"), Signals.conclusion, minW(70), sentences(5), topic = PHILOSOPHY)
            }
        },
        lesson("ot-c1-abstract", M, C1, 2, "Explaining abstract ideas", "Define → concrete example → contrast → significance", listOf("abstract-explanation")) {
            section("Make the abstract concrete", "Abstract words mean different things to different people. Define your term, anchor it with an example, contrast it with something it is not, then say why it matters.",
                "Define: Freedom is the ability to act on your own choices.", "Example: Choosing your career instead of having it chosen for you.",
                "Contrast: It isn't the absence of all rules; traffic laws make travel safer for everyone.", "Significance: The real question is which limits increase our choices.")
            exercises(T, listOf("abstract-explanation"), PHILOSOPHY) {
                mcq("Which sentence best defines 'responsibility' for an explanation?", listOf("Responsibility means accepting that your choices have consequences you must answer for.", "Responsibility is very important.", "Responsibility is responsibility."), 0,
                    "A useful definition explains the idea in other words.")
                paragraph("Explain an abstract idea (e.g. fairness, success, freedom or identity) using define → example → contrast → significance.", "Fairness does not mean treating everyone in exactly the same way; it means giving each person what they need to have an equal chance. For example, a student who cannot see the board needs a seat at the front. Treating that student identically to others would actually be unfair. This matters because many debates about fairness are really debates about which kind of equality we value.",
                    Signals.example, Signals.contrast, minW(60), sentences(4), topic = PHILOSOPHY)
            }
        },
        lesson("ot-c1-introconcl", M, C1, 3, "Introductions and conclusions", "Frame your message so it is remembered", listOf("intro-conclusion")) {
            section("Introduction", "Context → main claim → roadmap. In one or two sentences the listener knows what you think and how you will show it.",
                "Remote work is now normal for millions. I'll argue that it improves productivity, but only with clear boundaries — first by looking at focus time, then at communication.")
            section("Conclusion", "Restate the claim in new words, summarise the reasons, end with an implication or recommendation. No new evidence.",
                "In short, remote work succeeds when teams protect focus time and communicate deliberately. Without these, its benefits disappear.")
            exercises(T, listOf("intro-conclusion"), PROFESSIONAL) {
                mcq("Which is the strongest conclusion?", listOf("Ultimately, the evidence shows that small daily habits matter more than occasional big efforts, so start with ten minutes today.", "That's all I have to say.", "There is also another study I forgot to mention."), 0,
                    "It restates the claim and ends with a recommendation.")
                paragraph("Write an introduction (2–3 sentences) for a talk on 'Should artificial intelligence be used in schools?'", "Artificial intelligence is already in many students' pockets. I will argue that schools should use it, but as a tutor rather than a replacement for thinking — first by looking at personalised practice, and then at the risks of over-reliance.",
                    anyOf("States a position", "i will argue", "i'll argue", "i believe", "should", "my view"), anyOf("Gives a roadmap", "first", "then", "finally", "i will look", "i'll look", "we will"), minW(30), topic = SCIENCE)
            }
        },
        lesson("ot-c2-qualify", M, C2, 1, "Qualifying claims and uncertainty", "Precise limits make arguments stronger", listOf("qualification", "hedging")) {
            section("Scope, conditions, certainty", "Say for whom, under what conditions and how confidently a claim holds. Distinguish what is known from what is assumed.",
                "Admittedly, the study covers only one country; nevertheless, the pattern matches earlier research.", "Remote work tends to raise productivity, provided that teams have clear goals.")
            exercises(T, listOf("qualification"), PHILOSOPHY) {
                rewrite("Qualify this absolute claim so it matches limited evidence.", "Technology makes people lonely.",
                    "Heavy use of some social technologies may contribute to loneliness, particularly when it replaces face-to-face contact.",
                    Signals.hedge, anyOf("Limits the scope", "some", "heavy", "particularly", "when", "for", "certain", "many"))
                paragraph("Explain how assumptions influence human reasoning and decision-making. Show what is known, what is assumed and how certain you are.", "Assumptions act as invisible starting points for reasoning. We know from decision research that people interpret new information in ways that fit what they already believe. What is less clear is how much of this is unavoidable; it seems likely that some assumptions are necessary shortcuts. Arguably, the goal is not to eliminate assumptions but to notice them, especially when decisions are costly or irreversible.",
                    Signals.hedge, anyOf("Distinguishes known from assumed", "we know", "it is known", "evidence", "research", "what is less clear", "assume", "assumption"), minW(70), sentences(4), topic = CRITICAL_THINKING)
            }
        },
        lesson("ot-c2-synthesis", M, C2, 2, "Synthesizing viewpoints", "From listing opinions to building understanding", listOf("synthesis")) {
            section("Beyond listing", "Find what the views agree on, where they really disagree, what each gets right — then propose a position that accounts for both.",
                "Both economists agree on the cause; they differ on timing. If both are partly right, the policy should be gradual rather than immediate.")
            exercises(T, listOf("synthesis"), DEBATE) {
                mcq("Which sentence SYNTHESISES rather than lists?", listOf("Although the two researchers disagree about causes, both findings suggest that early intervention matters most.", "Researcher A says one thing. Researcher B says another.", "There are many opinions."), 0,
                    "It connects both views into a new conclusion.")
                paragraph("Some say social media strengthens democracy; others say it weakens it. Write a synthesis.", "Both sides agree that social media has changed who can speak in public debate. Supporters focus on access: more voices can be heard than ever before. Critics focus on quality: those voices are often amplified by outrage rather than accuracy. Taken together, the evidence suggests that social media strengthens participation but weakens deliberation, so the real challenge is designing platforms that reward careful argument.",
                    Signals.contrast, anyOf("Connects the views", "both", "taken together", "agree", "common ground", "each"), Signals.conclusion, minW(70), sentences(4), topic = DEBATE)
            }
        },
    )
}
