package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 11–20: study, research and professional development. */
internal object B2Situations2 {
    val all = listOf(
        A2Situation("conference-question", "Asking a question at a conference", "Ask a clear, polite and relevant question after a talk",
            listOf("Thank you for a fascinating talk. | Opening politely", "I was particularly interested in what you said about… | Linking to the talk",
                "I wonder whether you could expand on… | Asking for more detail", "How would that apply in a context like…? | Asking about application",
                "Could I just follow up on that? | Asking a follow-up", "That's very helpful, thank you. | Closing"),
            """
                Chair: We have time for one or two questions. Yes, at the back.
                Aditi: Thank you for a fascinating talk. I was particularly interested in what you said about mobile learning in rural schools. I wonder whether you could expand on how teachers were trained?
                Speaker: Of course. Teachers had a two-day workshop and then weekly support by phone.
                Aditi: Could I just follow up on that? How would that apply in a context like ours, where many teachers don't have smartphones?
                Speaker: That's a great point. In some villages, we used shared devices kept at the school.
                Aditi: That's very helpful, thank you.
            """,
            "A good conference question is short, connected to the talk and genuinely curious. Thank the speaker, refer to a specific point and ask one clear question. Avoid giving a long speech of your own.", """
            M|Which is the best way to start a question after a talk?|Thank you for a really interesting presentation.|I disagree with everything you said.|So, my question is long, so bear with me.|A brief, polite thank-you.
            M|What makes a conference question effective?|It's short and refers to a specific point in the talk.|It's long and describes your own research.|It changes the topic completely.|Keep it focused and relevant.
            M|You want more detail about one part. What do you say?|I wonder whether you could expand on the methods you used?|Explain everything again.|I didn't understand any of it.|'Expand on' asks for more detail.
            F|I was particularly ___ in what you said about funding.|interested|'interested in'.
            F|I wonder ___ you could say more about the results.|whether;if|Indirect question.
            F|Could I just follow ___ on that?|up|'follow up on' = ask more about.
            X|Can you explain me how you collected the data?|Can you explain to me how you collected the data?;Can you explain how you collected the data?|'Explain' something to someone.
            A|How would your findings apply to larger cities?
            T|Make the question more polite and indirect.|Why did you only study one school?|I was wondering why you decided to focus on one school.;Could you explain why you chose to study only one school?|Indirect questions sound more polite.
            O|Put the parts of a good question in order.|Thank the speaker.;Refer to a specific point.;Ask one clear question.;Thank them for the answer.|Polite, specific, focused.
            Q|Thank you. It's a great question, and honestly, I don't know. We didn't measure long-term effects. That would be an excellent area for further research.|How does the speaker answer?|She admits she doesn't know and suggests further research.|She avoids the question.|She gives detailed long-term results.|'honestly, I don't know… excellent area for further research.'
            Q|Before I ask my question, let me tell you about my own research, which started in 2015 and covers four countries…|What is the problem with this question?|The person is talking about themselves instead of asking.|It's too short.|It's too polite.|A question shouldn't become a speech.
            D|I wonder whether you could expand on how the data was collected.
            W|You have just heard a talk about online learning. Write a polite question you could ask the speaker, referring to something specific.|Thank you for a really interesting talk. I was particularly interested in your point about students losing motivation online. I wonder whether you found any differences between younger and older students, and if so, what might explain them?|32
            """),
        A2Situation("academic-presentation", "Giving an academic presentation", "Present research clearly to classmates and examiners",
            listOf("The aim of this study was to… | Stating the aim", "To investigate this, we… | Describing the method", "As you can see from this chart, … | Referring to visuals",
                "This suggests that… | Interpreting results", "One limitation of the study is… | Acknowledging weaknesses", "Further research could… | Suggesting future work"),
            """
                Nisha: Good afternoon. The aim of this study was to find out whether students sleep less during exam periods.
                Nisha: To investigate this, we asked sixty students to keep a sleep diary for four weeks.
                Nisha: As you can see from this chart, average sleep fell from seven hours to just under five during exams.
                Nisha: This suggests that exam stress has a significant effect on sleep.
                Nisha: One limitation of the study is that all participants came from one college.
                Nisha: Further research could compare students from different subjects and countries. Thank you. I'm happy to take any questions.
            """,
            "Academic presentations follow a clear structure: aim, method, results, interpretation, limitations, future research. Use cautious language ('suggests', 'appears to') rather than overclaiming ('proves').", """
            M|Which phrase is most appropriate for interpreting results?|These results suggest that stress affects sleep.|These results prove that stress always destroys sleep.|I think maybe stress is bad.|Academic language is cautious.
            M|Why should you mention limitations?|It shows you understand the weaknesses of your study.|It makes the audience lose interest.|Because examiners like long presentations.|Honesty about limitations builds credibility.
            M|How should you refer to a chart?|As you can see from this chart, sales doubled.|Look at the chart and work it out.|This chart is a chart.|Guide the audience's attention.
            F|The ___ of this study was to measure stress levels.|aim;purpose;goal|State the aim.
            F|One ___ of the study is the small sample size.|limitation;weakness|Acknowledge weaknesses.
            F|___ research could look at older students.|Further;Future|Suggest future work.
            X|The results are proving that students sleep less.|The results suggest that students sleep less.;The results show that students sleep less.|Avoid overclaiming; 'prove' is rarely used in the continuous.
            A|To investigate this, we interviewed forty teachers.
            T|Make the claim more cautious.|This shows that social media causes anxiety.|This suggests that social media may contribute to anxiety.;This indicates a possible link between social media and anxiety.|Use hedging in academic claims.
            O|Put the sections in order.|State the aim.;Describe the method.;Present and interpret results.;Mention limitations and future research.|Standard research structure.
            Q|Our sample was fairly small — only thirty people — so I'd be careful about generalising. But the pattern was consistent across all age groups.|Why is the presenter careful about generalising?|The sample was small.|The results were inconsistent.|The method was wrong.|'Our sample was fairly small'.
            Q|— Did you consider other factors, like caffeine? — That's a good point. We didn't control for caffeine, which is definitely a limitation.|How does the presenter respond to the question?|Accepts it as a limitation|Rejects the question|Says caffeine is irrelevant|'which is definitely a limitation.'
            D|These findings suggest that further research is needed.
            W|Write a short summary of a study you have done or imagined: aim, method, main result and one limitation.|The aim of our study was to see whether music helps students concentrate. We asked forty students to complete a test, half with music and half in silence. Students who studied in silence scored slightly higher. However, one limitation is that we only tested one type of music.|40
            """),
        A2Situation("professor-meeting", "Meeting a professor about research", "Discuss your project and ask for guidance",
            listOf("Thank you for making time to see me. | Opening", "I've been thinking about narrowing my focus to… | Discussing your plan",
                "I'm not sure whether… or… | Asking for advice", "Would you recommend any key texts on…? | Asking for sources",
                "That's given me a lot to think about. | Responding to feedback", "Would it be all right if I sent you a draft? | Asking for further help"),
            """
                Sanjay: Thank you for making time to see me, Professor.
                Professor: Not at all. How's the project going?
                Sanjay: I've been thinking about narrowing my focus to water management in small towns. I'm not sure whether to use interviews or surveys.
                Professor: What do you most want to understand — how many people feel something, or why they feel it?
                Sanjay: Why, I think.
                Professor: Then interviews would probably suit you better.
                Sanjay: That makes sense. Would you recommend any key texts on qualitative research?
                Professor: I'll email you two. Send me an outline in a fortnight.
                Sanjay: That's given me a lot to think about. Would it be all right if I sent you a draft chapter later?
            """,
            "Come to meetings with a specific question, not just 'What should I do?'. Show that you've thought about the options, listen carefully to the answer and agree what you'll do next.", """
            M|How should you start a meeting with a busy professor?|Thank you for making time to see me.|I have lots of problems.|Hi, what's up?|Polite and appreciative.
            M|Which question shows you've prepared?|I'm deciding between interviews and surveys. Which would suit my question better?|What should I research?|Can you tell me what to do?|Specific questions show preparation.
            M|The professor gives difficult feedback. What's a good response?|That's very helpful. I'll rethink that section.|You're wrong.|I spent ages on that.|Accept feedback constructively.
            F|I've been thinking about ___ my focus to rural areas.|narrowing|'narrow your focus'.
            F|Would you ___ any key texts on this topic?|recommend;suggest|Ask for sources.
            F|Would it be all right ___ I sent you a draft?|if|Polite request.
            X|Could you recommend me some books?|Could you recommend some books?;Could you recommend some books to me?|'Recommend something (to someone)'.
            A|I'm not sure whether my research question is too broad.
            T|Make the request more polite and formal.|Read my chapter.|Would it be possible for you to read my chapter?;Would you mind reading my chapter when you have time?|Formal, indirect requests.
            O|Put the meeting in a sensible order.|Thank the professor and explain your progress.;Ask your specific question.;Ask for sources or further advice.;Agree the next step.|Prepare, ask, follow up.
            Q|Your research question is too broad. 'Education in India' could be ten PhDs. What specific group or problem interests you most?|What does the professor think about the research question?|It's too broad.|It's too narrow.|It's perfect.|'Your research question is too broad.'
            Q|Don't worry about getting it perfect the first time. Everyone's first draft is messy. The important thing is to get your ideas down.|What advice does the professor give about drafts?|Don't aim for perfection in a first draft.|Never show a first draft.|Write very slowly.|'Everyone's first draft is messy.'
            D|Would it be all right if I sent you a draft next week?
            W|Write an email to a professor asking for a meeting to discuss your research topic. Explain briefly what you want to discuss.|Dear Professor Rao, I hope you are well. I'm a second-year student in your department, and I'm planning my final project on urban water management. I'm not sure whether my topic is too broad, and I would really value your advice. Would you have twenty minutes next week? Thank you for your time.|45
            """),
        A2Situation("peer-feedback", "Giving feedback on a classmate's work", "Comment constructively on someone else's draft",
            listOf("What really works well is… | Starting with strengths", "I found myself wondering about… | Raising a question", "It might be even stronger if… | Suggesting improvement",
                "I wasn't completely clear on… | Pointing out confusion", "Have you thought about…? | Offering an idea", "Overall, it's a really solid piece. | Closing positively"),
            """
                Rahul: Thanks for reading my essay. Be honest.
                Asha: What really works well is your introduction. It hooks the reader immediately.
                Rahul: Thanks!
                Asha: I wasn't completely clear on your second argument, though. You say technology helps learning, but your example is about entertainment.
                Rahul: Hmm, good point.
                Asha: It might be even stronger if you used a study about online courses. Have you thought about adding one?
                Rahul: I hadn't, but that's a great idea.
                Asha: Overall, it's a really solid piece.
            """,
            "Good peer feedback is specific and balanced. Start with what works, describe where you were confused as a reader, suggest improvements as possibilities and focus on the most important points.", """
            M|Which comment is the most useful?|Your second paragraph needs an example to support the claim.|It's good.|I don't like it.|Specific comments are actionable.
            M|How can you suggest an improvement politely?|It might be even stronger if you added a conclusion.|You forgot the conclusion. Obviously.|Bad ending.|'It might be even stronger if…'.
            M|What should you focus on in feedback?|The most important two or three points|Every single comma|Only spelling|Prioritise.
            F|What really ___ well is your use of examples.|works|Start with strengths.
            F|I wasn't completely ___ on what you meant here.|clear|Point out confusion.
            F|Have you ___ about adding a chart?|thought|Suggest an idea.
            X|Your essay is very interesting but it has much mistakes.|Your essay is very interesting, but it has quite a few mistakes.;Your essay is very interesting, but it has a lot of mistakes.|'Mistakes' is countable: many / a lot of.
            A|It might be clearer if you divided this paragraph into two.
            T|Make the criticism more constructive.|Your conclusion is boring.|Your conclusion could be more memorable if you returned to the question from your introduction.;The conclusion might be stronger if it linked back to your opening.|Give a reason and a suggestion.
            O|Put the feedback in a helpful order.|Mention something that works well.;Point out the main area of confusion.;Suggest a possible improvement.;End with an overall positive comment.|Balanced feedback.
            Q|Honestly, the argument is strong, but it's buried under too much background. The reader has to wait until page three to find out what you think.|What is the main problem?|The argument comes too late.|The argument is weak.|There's no background.|'it's buried under too much background.'
            Q|I really appreciate that. I always worry about not explaining enough, so I over-explain. I'll cut the background down to one paragraph.|How does the writer respond?|Accepts the feedback and plans to cut the background|Argues against it|Ignores it|'I'll cut the background down to one paragraph.'
            D|What really works well is the way you link the paragraphs.
            W|Write feedback for a classmate's presentation. Mention one strength, one area to improve and one suggestion.|What really worked well was your opening story; it got everyone's attention. I wasn't completely clear on the second graph, though, because the labels were very small. It might be even stronger if you made the labels larger and explained the main trend before showing the numbers.|39
            """),
        A2Situation("scholarship-interview", "A scholarship interview", "Explain your goals and show why you deserve support",
            listOf("What drew me to this field was… | Explaining motivation", "One experience that shaped me was… | Telling a relevant story",
                "In the long term, I hope to… | Describing goals", "This scholarship would enable me to… | Linking to the opportunity",
                "I'd bring… to the programme. | Describing your contribution", "Could I ask what you look for in successful candidates? | Asking a thoughtful question"),
            """
                Panel member: Why do you want to study public health?
                Farah: What drew me to this field was my experience during the floods in my town. One experience that shaped me was volunteering at a clinic where we had no clean water for a week.
                Panel member: What do you hope to do after the degree?
                Farah: In the long term, I hope to design water and sanitation programmes for small towns. This scholarship would enable me to study at a level I couldn't otherwise afford.
                Panel member: What would you bring to the programme?
                Farah: I'd bring practical experience of community work and a real understanding of the challenges in rural areas.
            """,
            "Scholarship panels want to understand your motivation, see evidence of commitment and know how the funding will make a difference. Use a short personal story, connect it to clear goals and be specific.", """
            M|Which answer about motivation is strongest?|Volunteering during the floods showed me how much clean water matters to health.|I just like science.|My parents told me to apply.|A specific experience shows real motivation.
            M|How should you describe your goals?|Clearly and specifically, connected to your field|Vaguely, so you don't commit|By saying you'll be rich|Specific goals are convincing.
            M|What's a good question to ask the panel?|What qualities do your most successful scholars share?|How much money will I get?|Is the interview nearly over?|Ask about the programme or success.
            F|What ___ me to this field was a summer internship.|drew;attracted|'What drew me to…'.
            F|This scholarship would ___ me to focus on my studies full-time.|enable;allow|'enable someone to do something'.
            F|One experience that ___ me was working in a rural clinic.|shaped;influenced|'shaped me' = influenced who I am.
            X|I am interesting in public health since many years.|I have been interested in public health for many years.|'Interested' (feeling) + present perfect + for.
            A|In the long term, I hope to work for an international organisation.
            T|Make the answer more specific and persuasive.|I want to help people.|I want to design clean water programmes that reduce disease in small towns.;I'd like to help rural communities by improving access to clean water.|Specific aims are more convincing.
            O|Put the answer about motivation in order.|Describe the experience that inspired you.;Explain what you learned from it.;Connect it to your chosen course.;Describe your long-term goal.|Story, lesson, link, goal.
            Q|— What would you do if you didn't get the scholarship? — I'd still pursue the degree, but I'd need to work part-time, which would make it much harder to take part in field research.|What would happen without the scholarship?|She would study but have less time for field research.|She would give up studying.|She would change subjects.|'I'd need to work part-time, which would make it much harder'.
            Q|We're looking for people who won't just benefit from the programme, but who'll give something back to their communities afterwards.|What is the panel looking for?|People who will contribute to their communities later|People with the highest grades only|People who want to live abroad|'who'll give something back to their communities'.
            D|This scholarship would enable me to study without financial worries.
            W|Write an answer to the question 'Why should we give you this scholarship?' Mention your motivation, your goals and how the scholarship would help.|I have wanted to study engineering since I helped my uncle repair water pumps in our village. My goal is to design low-cost irrigation systems for small farmers. This scholarship would enable me to study full-time instead of working evenings, and I would use what I learn to help farming communities like mine.|45
            """),
        A2Situation("internship-terms", "Negotiating an internship", "Discuss responsibilities, hours and payment",
            listOf("I'm very keen on the role, but I'd like to clarify a few points. | Opening the discussion", "Could you tell me what a typical week would involve? | Asking about duties",
                "Would there be any flexibility on the hours? | Negotiating time", "Is the internship paid, or is there a stipend? | Asking about money",
                "Would there be an opportunity to…? | Asking about learning", "That works for me. | Agreeing"),
            """
                Manager: So, we'd like to offer you the internship.
                Tanvi: Thank you! I'm very keen on the role, but I'd like to clarify a few points. Could you tell me what a typical week would involve?
                Manager: Mostly research and helping with client reports.
                Tanvi: That sounds great. Would there be any flexibility on the hours? I have two classes on Wednesday mornings.
                Manager: We could start you at one on Wednesdays.
                Tanvi: Thank you. And is the internship paid?
                Manager: There's a monthly stipend of ten thousand rupees.
                Tanvi: That works for me. Would there be an opportunity to attend client meetings?
                Manager: Yes, after the first month.
            """,
            "Even for an internship, it's reasonable to clarify duties, hours and pay. Show enthusiasm first, then ask specific questions politely. Asking about learning opportunities shows motivation.", """
            M|How should you begin discussing the terms?|I'm very keen on the role; could I clarify a few details?|What's the pay?|I'll only accept if you pay more.|Show enthusiasm first.
            M|How can you ask about money politely?|Is the internship paid, or is there a stipend?|How much money do I get?|I won't work for free.|Neutral, direct and polite.
            M|Which question shows motivation to learn?|Would there be an opportunity to shadow senior staff?|Can I leave early on Fridays?|Do I have to do much work?|Ask about learning.
            F|Could you tell me what a typical week would ___?|involve|'involve' = include.
            F|Would there be any ___ on the hours?|flexibility|Negotiating time.
            F|That ___ for me.|works|Agreeing informally.
            X|I would like to know how many will you pay me.|I'd like to know how much you'll pay me.;I would like to know how much the stipend is.|Indirect question: subject before verb; 'how much' for money.
            A|Would there be an opportunity to work on real projects?
            T|Turn the demand into a polite question.|I need to finish at four every day.|Would it be possible to finish at four on weekdays?;Would there be any flexibility to finish at four each day?|Requests are better than demands.
            O|Put the conversation in order.|Thank the manager for the offer.;Ask about daily duties.;Ask about hours and pay.;Confirm and agree.|Thank, clarify, negotiate, agree.
            Q|We don't usually pay interns, but we do cover travel and lunch, and most of our interns are offered full-time jobs at the end.|What does the company offer instead of pay?|Travel, lunch and a good chance of a job|A large bonus|Free accommodation|'we do cover travel and lunch'.
            Q|That's helpful to know. I'd be happy to accept, as long as I can attend my exams in May.|What condition does the candidate give?|Time off for her exams in May|Higher pay|A different manager|'as long as I can attend my exams in May'.
            D|I'm very keen on the role, but I'd like to clarify a few points.
            W|Write a polite email accepting an internship offer and asking two questions about hours and responsibilities.|Dear Ms Iyer, Thank you very much for offering me the summer internship. I'm delighted to accept. Before I start, could I clarify two points? First, what time would I be expected to start each day? Second, would I be working on one project or several? I look forward to joining the team.|45
            """),
        A2Situation("plagiarism-concern", "Discussing a plagiarism concern", "Explain a mistake honestly and agree what to do",
            listOf("Thank you for letting me explain. | Opening", "I genuinely didn't realise that… | Explaining honestly", "I take full responsibility for… | Accepting responsibility",
                "It won't happen again, because… | Showing you've learned", "Would it be possible to resubmit? | Asking for a solution", "Could you point me to the referencing guidelines? | Asking for help"),
            """
                Lecturer: Several paragraphs in your essay are almost identical to an online article, without a reference.
                Ravi: Thank you for letting me explain. I genuinely didn't realise that changing a few words wasn't enough. I thought paraphrasing meant changing some vocabulary.
                Lecturer: Paraphrasing means expressing the idea in your own words and structure, and you still need to cite the source.
                Ravi: I understand now, and I take full responsibility. Would it be possible to resubmit the essay?
                Lecturer: Because this is your first year, you can resubmit, but the mark will be capped.
                Ravi: That's fair. Could you point me to the referencing guidelines so it won't happen again?
            """,
            "If you've made a mistake, explain honestly without making excuses, accept responsibility, show what you've learned and ask what you can do to put it right.", """
            M|Your lecturer says you've plagiarised. What is the best first response?|Thank you for letting me explain. I didn't realise I'd done it wrong.|Everyone does it.|That's impossible.|Stay calm and honest.
            M|Which sentence accepts responsibility?|I take full responsibility for not referencing properly.|The website should have warned me.|It's not really my fault.|Own the mistake.
            M|What does paraphrasing require?|Your own words and structure, plus a reference to the source|Changing a few words|No reference at all|Paraphrase and still cite.
            F|I genuinely didn't ___ that I needed to cite it.|realise;realize|'realise' = understand.
            F|I take full ___ for the mistake.|responsibility|Accept responsibility.
            F|Would it be ___ to resubmit the essay?|possible|Ask for a solution.
            X|I didn't knew that it was wrong.|I didn't know that it was wrong.|After 'didn't', use the base form.
            A|Could you point me to the university's referencing guidelines?
            T|Make the response more responsible and less defensive.|It's not my fault; nobody explained the rules.|I should have checked the rules, and I take responsibility for that.;I didn't check the referencing rules carefully enough, and I'm sorry.|Don't blame others.
            O|Put the conversation in order.|Listen to the concern.;Explain honestly what happened.;Accept responsibility.;Ask how to put it right.|Listen, explain, accept, fix.
            Q|I appreciate your honesty. Many students become defensive. Because you've been open about it, I'm happy to treat this as a learning issue rather than misconduct.|Why does the lecturer treat it as a learning issue?|The student was honest and open.|The essay was excellent.|It was the last day of term.|'Because you've been open about it'.
            Q|My advice: as you read, write notes in your own words and always record where each idea came from. Then you'll never mix up your ideas with someone else's.|What does the lecturer advise?|Taking notes in your own words with sources recorded|Copying full paragraphs to save time|Not reading sources|'write notes in your own words and always record where each idea came from.'
            D|I genuinely didn't realise that I needed to reference it.
            W|Write an email to a lecturer apologising for a referencing mistake in your assignment and asking how you can correct it.|Dear Dr Menon, Thank you for your feedback on my assignment. I'm sorry that I didn't reference two sources correctly. I genuinely misunderstood how to paraphrase, and I take full responsibility. Would it be possible to correct the references and resubmit? I would also be grateful for any guidance on referencing. Kind regards, Priya|45
            """),
        A2Situation("research-collaboration", "Proposing a research collaboration", "Suggest working together and agree roles",
            listOf("I've been following your work on… | Opening with interest", "I think there could be real synergy between our projects. | Proposing collaboration",
                "My background is in…, so I could contribute… | Offering expertise", "How would you feel about…? | Making a suggestion",
                "We'd need to agree on authorship early on. | Raising practical issues", "Shall we set up a call to discuss it further? | Next step"),
            """
                Dr Sen: I've been following your work on air pollution in schools. I think there could be real synergy between our projects.
                Dr Khan: That's kind of you. What did you have in mind?
                Dr Sen: My background is in children's health, so I could contribute medical data, and you have the pollution measurements. How would you feel about a joint study?
                Dr Khan: It sounds promising. We'd need to agree on authorship and data sharing early on, though.
                Dr Sen: Absolutely. Shall we set up a call next week to discuss it further?
                Dr Khan: Let's do that.
            """,
            "When proposing collaboration, show genuine knowledge of the other person's work, explain clearly what each side would contribute and raise practical issues (time, credit, data) early to avoid problems later.", """
            M|How should you open a collaboration proposal?|By showing you know and value their work|By describing only your own success|By asking for money|Show genuine interest.
            M|Why raise authorship early?|To avoid disagreements later|Because it's rude not to|It's not necessary|Practical issues cause conflict if left late.
            M|Which phrase suggests an idea tentatively?|How would you feel about a joint study?|We will do a joint study.|You must join my project.|Tentative suggestion.
            F|I've been ___ your work on climate data.|following|'follow someone's work'.
            F|There could be real ___ between our projects.|synergy|'synergy' = combined benefit.
            F|My background is ___ economics.|in|'a background in'.
            X|We should discuss about the data sharing.|We should discuss data sharing.;We should discuss the data sharing.|'Discuss' without 'about'.
            A|Shall we set up a call to discuss it further?
            T|Make the proposal more tentative and polite.|Let's write a paper together.|Would you be interested in writing a paper together?;How would you feel about co-authoring a paper?|Tentative proposals respect the other person.
            O|Put the proposal in order.|Show interest in their work.;Suggest a link between your projects.;Explain what each side contributes.;Propose a next step.|Interest, link, roles, action.
            Q|I'm interested, but I should be honest: I'm very busy until March. Could we plan for the project to start in April?|What does Dr Khan suggest?|Starting the project in April|Starting immediately|Not collaborating at all|'Could we plan for the project to start in April?'
            Q|That's absolutely fine. In the meantime, I could prepare the ethics application, so we're ready to start.|What will Dr Sen do in the meantime?|Prepare the ethics application|Start collecting data alone|Look for another partner|'I could prepare the ethics application'.
            D|We'd need to agree on how the data will be shared.
            W|Write a short email to a researcher proposing that you work together. Mention their work, your expertise and a next step.|Dear Dr Pillai, I've been following your research on urban heat with great interest. My own work focuses on public health in cities, and I think there could be real synergy between our projects. I could contribute hospital admissions data to complement your temperature measurements. Would you be open to a short call next week to discuss this?|45
            """),
        A2Situation("lecture-clarification", "Asking for clarification after a lecture", "Check something you didn't understand",
            listOf("Sorry to bother you, but could I ask about something from today's lecture? | Approaching the lecturer", "I'm not sure I followed the part about… | Identifying the problem",
                "Do you mean that…? | Checking understanding", "So, in other words, … | Paraphrasing", "Could you give me an example? | Asking for an example",
                "That makes much more sense now. | Confirming understanding"),
            """
                Arjun: Sorry to bother you, but could I ask about something from today's lecture?
                Lecturer: Of course.
                Arjun: I'm not sure I followed the part about opportunity cost. Do you mean the money you spend on something?
                Lecturer: Not exactly. It's what you give up when you choose one option over another.
                Arjun: Could you give me an example?
                Lecturer: If you spend Saturday studying, the opportunity cost might be the money you could have earned working.
                Arjun: So, in other words, it's the value of the next best alternative?
                Lecturer: Exactly.
                Arjun: That makes much more sense now. Thank you.
            """,
            "When asking for clarification, say exactly which part confused you, check your understanding by paraphrasing ('So, in other words…') and ask for an example. This shows you are actively thinking.", """
            M|How should you begin?|Sorry to bother you, but could I ask about today's lecture?|I didn't understand anything.|Your lecture was confusing.|Polite and specific.
            M|Which question checks your understanding best?|So, in other words, it's what you give up?|Is that right?|What?|Paraphrasing tests real understanding.
            M|Why ask for an example?|It makes abstract ideas concrete.|It makes the lecturer repeat everything.|It's polite but useless.|Examples clarify.
            F|I'm not sure I ___ the part about inflation.|followed;understood|'follow' = understand.
            F|So, in other ___, the price rises because demand is high?|words|'in other words' = to paraphrase.
            F|That makes much more ___ now.|sense|'make sense'.
            X|Can you explain again the second point?|Can you explain the second point again?|'Again' usually goes at the end.
            A|Could you give me an example of how that works?
            T|Make the question more specific.|I don't understand the lecture.|I'm not sure I understood the difference between weather and climate.;Could you explain the difference between weather and climate again?|Specific questions get useful answers.
            O|Put the clarification in order.|Politely ask for a moment of the lecturer's time.;Say which part was unclear.;Paraphrase your understanding.;Ask for an example and confirm.|Approach, identify, check, confirm.
            Q|Good question. Lots of students mix these up. Correlation means two things move together. Causation means one actually causes the other.|What is the difference, according to the lecturer?|Causation means one thing causes another; correlation means they move together.|They mean the same thing.|Correlation is always stronger.|She defines both terms.
            Q|If you're still unsure, the second chapter of the textbook has some very clear diagrams. And my office hours are on Thursdays.|What does the lecturer suggest?|Reading chapter two and coming to office hours|Watching a video|Asking other students only|'the second chapter… my office hours are on Thursdays.'
            D|I'm not sure I followed the part about supply and demand.
            W|Write what you would say to a lecturer to ask about a concept you didn't understand. Name the concept, explain your confusion and ask for an example.|Sorry to bother you, but could I ask about something from today's lecture? I'm not sure I followed the part about compound interest. Is it the interest you pay on the original amount only, or on the interest as well? Could you give me a simple example?|39
            """),
        A2Situation("career-change-advice", "Asking for career advice", "Discuss a career change with someone experienced",
            listOf("I'd really value your perspective on… | Opening", "I'm considering a move into… | Explaining the plan", "What do you wish you'd known before…? | Asking from experience",
                "How transferable are my skills? | Asking about skills", "What would you say are the main risks? | Asking about risks", "Would you be willing to introduce me to…? | Asking for contacts"),
            """
                Pooja: Thank you for meeting me. I'd really value your perspective. I'm considering a move from teaching into instructional design.
                Mr Bose: That's a common and very sensible move. What's attracting you?
                Pooja: I love creating materials, but I'm exhausted by the classroom. How transferable are my skills?
                Mr Bose: Very. You understand how people learn, which is exactly what we need. You'd need to learn some software, though.
                Pooja: What do you wish you'd known before you switched?
                Mr Bose: That the first year pays less. Save some money first.
                Pooja: That's really useful. Would you be willing to introduce me to anyone in your company?
                Mr Bose: Send me your CV and I'll pass it on.
            """,
            "When asking for advice, be clear about your situation, ask questions that draw on the person's experience, listen to warnings as well as encouragement and, if appropriate, ask for a specific form of help.", """
            M|How can you ask someone to share their experience?|What do you wish you'd known before changing careers?|Was it easy?|Tell me everything.|Questions about hindsight get useful answers.
            M|Which question helps you assess risk?|What would you say are the biggest challenges in the first year?|Will I be rich?|Is everything good?|Ask about risks directly.
            M|How should you ask for an introduction?|Would you be willing to introduce me to your manager?|Get me a job.|Give me your manager's number.|Polite, specific request.
            F|I'd really ___ your perspective on this.|value;appreciate|Show respect for their view.
            F|I'm ___ a move into marketing.|considering|'consider' + noun/-ing.
            F|How ___ are my skills to this industry?|transferable|'transferable skills' = usable in other jobs.
            X|I'm thinking to change my career.|I'm thinking of changing my career.;I'm thinking about changing my career.|'think of/about' + -ing.
            A|What would you say are the main risks of switching careers?
            T|Make the request more polite.|Introduce me to your boss.|Would you be willing to introduce me to your manager?;Would you mind introducing me to your manager?|Indirect requests are politer.
            O|Put the conversation in order.|Thank them and explain your situation.;Ask about skills and challenges.;Ask what they'd do differently.;Ask for a specific form of help.|Context, questions, hindsight, request.
            Q|Honestly, don't quit your job until you've done a short course and built a small portfolio. Employers want to see what you can do, not just hear about it.|What does the adviser recommend?|Building a portfolio before quitting|Quitting immediately|Never changing careers|'don't quit your job until you've done a short course and built a small portfolio.'
            Q|The best decision I ever made was talking to ten people in the industry before I switched. Each one told me something different, and together it gave me a realistic picture.|Why was talking to ten people helpful?|It gave him a realistic picture of the industry.|They all offered him jobs.|They told him the same thing.|'together it gave me a realistic picture.'
            D|What do you wish you'd known before you changed careers?
            W|Write a message to someone in a field you want to enter, asking for a short conversation about their experience. Explain your situation and what you'd like to ask.|Hi Meera, I hope you don't mind me getting in touch. I'm currently working in accounting, but I'm considering a move into data analysis. I'd really value your perspective as someone who has made a similar change. Would you have fifteen minutes for a call? I'd love to hear what skills were most useful and what you wish you'd known before switching.|50
            """),
    )
}
