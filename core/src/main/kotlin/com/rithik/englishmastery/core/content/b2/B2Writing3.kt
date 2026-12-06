package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Write

/** B2 writing 21–30: reports, proposals and workplace documents. */
internal object B2Writing3 {
    val all = listOf(
        A2Write("formal-report", "A formal report with recommendations", "Report findings clearly under headings and make recommendations", """
            Report on staff use of the company canteen
            Introduction
            The aim of this report is to examine why the number of staff using the canteen has fallen and to recommend improvements. It is based on a questionnaire completed by 120 employees and interviews with the canteen manager.
            Current situation
            Daily use has fallen from around 300 meals in 2022 to fewer than 180 this year. Most respondents (64%) said they now bring food from home or order deliveries.
            Main findings
            Price: Over half of respondents felt that meals were expensive compared with nearby cafés.
            Choice: Many staff, particularly vegetarians, complained that the menu rarely changes.
            Time: Queues at 1 p.m. often exceed fifteen minutes, which is a significant proportion of a forty-five-minute break.
            Recommendations
            It is recommended that the canteen introduces a weekly rotating menu with at least three vegetarian options daily. In addition, offering a lower-priced "meal of the day" could attract cost-conscious staff. Finally, staggering lunch breaks between 12.30 and 2 p.m. would reduce queues considerably.
            Conclusion
            If these measures are implemented, canteen use is likely to recover, benefiting both staff wellbeing and the canteen's finances.
        """, listOf("1. Title and Introduction: aim and sources of information", "2. Current situation (with figures)", "3. Main findings under sub-headings",
            "4. Recommendations, using impersonal language", "5. Brief conclusion"),
            listOf("The aim of this report is to…", "It is based on…", "Over half of respondents felt that…", "It is recommended that…", "In addition, …", "If these measures are implemented, …"), """
            M|Which style is most appropriate for a formal report?|Impersonal and objective: 'It is recommended that…'|Personal and emotional: 'I really feel that…'|Chatty: 'So, basically…'|Reports are impersonal.
            M|Why use headings in a report?|They help readers find information quickly.|They make it look longer.|They replace paragraphs.|Headings aid navigation.
            F|The ___ of this report is to evaluate the new training programme.|aim;purpose|Stating the aim.
            F|It is recommended that the company ___ a new menu.|introduce;introduces|'It is recommended that' + (should) base form or present.
            X|Most of respondents said the prices are high.|Most respondents said the prices were high.;Most of the respondents said the prices were high.|'most respondents' or 'most of the respondents'.
            O|Put the report sections in order.|Introduction.;Current situation.;Main findings.;Recommendations.;Conclusion.|Standard report structure.
            P|Write the introduction to a report on why fewer students are using the college library. State the aim and your sources.|The aim of this report is to examine why the number of students using the college library has fallen over the past two years and to suggest ways of reversing this trend. It is based on an online survey of 200 students and an interview with the head librarian.|40
            P|Write the 'Recommendations' section of a report on improving a local park. Use impersonal language.|It is recommended that additional lighting be installed along the main paths to improve safety in the evenings. In addition, providing more benches and shaded areas would encourage older residents to use the park. Finally, introducing regular litter collection at weekends would keep the park clean during its busiest periods.|40
            """),
        A2Write("survey-report", "Reporting survey results", "Present data accurately and draw conclusions", """
            Results of the student wellbeing survey
            In March, 350 students across all years completed an anonymous survey about their wellbeing.
            Sleep
            The majority of students (58%) reported sleeping fewer than seven hours on school nights. This proportion rose to 71% among final-year students, suggesting that exam pressure has a significant impact.
            Stress
            Around two thirds of respondents described themselves as "often" or "very often" stressed. The main sources of stress identified were exams (cited by 82%), the future (54%) and social media (31%).
            Support
            Only a quarter of students said they would speak to a teacher if they were struggling. Most would talk to friends (68%) or family (49%).
            Conclusions
            The results indicate that a large proportion of students are under considerable pressure and are not getting enough sleep. The low number willing to approach staff suggests that the school's support services may be either unknown or not trusted. Further research, such as focus groups, would help to clarify the reasons.
        """, listOf("1. Introduce the survey: who, when, how many", "2. Present results by theme, with figures", "3. Interpret key figures carefully ('suggesting that…')",
            "4. Conclusions and suggestions for further action"),
            listOf("The majority of students (…%) reported…", "This proportion rose to…", "Around two thirds of respondents…", "The main … identified were…", "Only a quarter of…", "The results indicate that…"), """
            M|Which phrase describes 51–60% accurately?|just over half|the vast majority|almost everyone|Use precise approximations.
            M|Why use 'suggests' rather than 'proves' when interpreting data?|Surveys show patterns, not certain causes.|'Proves' is too informal.|They mean the same.|Careful interpretation.
            F|Around two ___ of respondents said they felt stressed.|thirds|Fractions: two thirds.
            F|The results ___ that many students lack sleep.|indicate;suggest;show|Interpreting.
            X|The 60% of students said they sleep badly.|Sixty per cent of students said they slept badly.;60% of students said they slept badly.|No article before a percentage used this way.
            O|Put the survey report in order.|Describe the survey.;Present results on the first theme.;Present results on the second theme.;Draw conclusions and suggest further action.|Context, results, conclusions.
            P|Write a paragraph reporting survey results about how employees travel to work. Use at least three figures and one interpretation.|Just over half of employees (52%) travel to work by car, while 27% use public transport and only 9% cycle or walk. Among those who live within five kilometres of the office, however, the proportion of car users is still 40%, suggesting that many short journeys could be made by bicycle if safe parking were provided.|45
            P|Write the conclusions of a survey report on customer satisfaction at a restaurant.|The results indicate that customers are generally satisfied with the quality of the food, which received the highest ratings. However, the long waiting times mentioned by almost half of respondents suggest that staffing levels at weekends may be insufficient. It would be useful to monitor waiting times over the next month to confirm this.|40
            """),
        A2Write("project-proposal", "A project proposal", "Propose a project with aims, plan, budget and benefits", """
            Proposal: A peer mentoring scheme for first-year students
            Background
            Each year, around 15% of first-year students leave the college before completing their course. Exit interviews show that many felt isolated and unsure where to find help.
            Aims
            The proposed scheme aims to help new students settle in, improve retention and develop leadership skills among older students.
            How it would work
            Volunteer second- and third-year students would each be matched with three or four first-years from the same department. Mentors would receive a half-day training session and meet their mentees every fortnight during the first term.
            Resources and budget
            The main costs would be training materials and refreshments for meetings, estimated at 40,000 rupees for the year. A member of staff would coordinate the scheme for approximately two hours a week.
            Expected benefits
            We expect the scheme to reduce early drop-out rates, improve students' wellbeing and give mentors valuable experience for their CVs.
            Evaluation
            Success would be measured through retention figures and short surveys at the end of each term.
            I would welcome the opportunity to discuss this proposal further.
        """, listOf("1. Background: the problem and evidence", "2. Aims", "3. How it would work", "4. Resources and budget", "5. Expected benefits", "6. Evaluation"),
            listOf("The proposed scheme aims to…", "… would be matched with…", "The main costs would be…, estimated at…", "We expect the scheme to…", "Success would be measured through…", "I would welcome the opportunity to discuss this proposal further."), """
            M|What is the difference between a report and a proposal?|A report describes a situation; a proposal suggests a plan for the future.|They are exactly the same.|A proposal never has headings.|Proposals look forward.
            M|Why include an evaluation section?|It shows how you'll know whether the project has worked.|It's a required decoration.|It replaces the budget.|Accountability.
            F|The proposed scheme ___ to reduce drop-out rates.|aims|Stating aims.
            F|The total cost is ___ at fifty thousand rupees.|estimated|'estimated at'.
            X|Mentors would meet with their mentees in every two weeks.|Mentors would meet their mentees every two weeks.;Mentors would meet with their mentees every two weeks.|'every two weeks' – no 'in'.
            O|Put the proposal sections in order.|Background.;Aims.;How it would work.;Budget.;Expected benefits and evaluation.|Proposal structure.
            P|Write the 'How it would work' section of a proposal for a weekly language exchange club at your workplace or college.|Participants would sign up online and be paired with a partner who speaks a different language. Pairs would meet every Thursday for one hour in the common room, spending thirty minutes speaking each language. A volunteer coordinator would organise the pairs and send a short discussion topic each week.|40
            P|Write the 'Expected benefits' and 'Evaluation' sections of a proposal for a community vegetable garden.|We expect the garden to provide fresh vegetables for local families, encourage neighbours to meet and teach children about growing food. Success would be measured by the number of regular volunteers, the amount of produce harvested and a short survey of residents after six months.|38
            """),
        A2Write("incident-report", "An incident report", "Record what happened factually and objectively", """
            Incident report
            Date and time: 14 October, approximately 3.45 p.m.
            Location: Warehouse B, loading area
            Reported by: Sanjay Kumar, Shift Supervisor
            Description of incident
            While a delivery lorry was being unloaded, a pallet of boxes fell from the forklift as it was turning. One employee, Ravi Patel, was standing nearby and was struck on the left shoulder. He was able to walk and was taken to the first-aid room, where the first-aider applied ice and advised him to visit a doctor.
            Immediate action taken
            The area was cleared and the forklift was taken out of use until it could be inspected. Ravi Patel was driven to the local clinic, where an X-ray showed no fracture. He has been given three days' rest.
            Possible causes
            Initial observations suggest that the pallet was not secured properly, and that the forklift was turning at speed. The floor in that area was also wet following rain.
            Recommendations
            It is recommended that all forklift drivers receive refresher training on load security, that a speed limit be marked in the loading area and that drainage near the entrance be improved.
        """, listOf("1. Basic details: date, time, location, reporter", "2. Factual description of what happened", "3. Immediate action taken",
            "4. Possible causes (cautious language)", "5. Recommendations to prevent repetition"),
            listOf("While …, …", "… was taken to…", "The area was cleared and…", "Initial observations suggest that…", "It is recommended that…", "… be marked / be improved"), """
            M|What is the most important quality of an incident report?|It is factual and objective.|It is entertaining.|It blames someone clearly.|Facts, not opinions.
            M|Which sentence is appropriately cautious about causes?|Initial observations suggest that the floor was wet.|It was definitely Ravi's fault.|Everyone knows the driver was careless.|Avoid premature blame.
            F|The forklift was ___ out of use until it was inspected.|taken|'take out of use'.
            F|Initial observations ___ that the load was not secured.|suggest;indicate|Cautious language.
            X|The employee was hitted by a falling box.|The employee was hit by a falling box.|'hit' is irregular: hit–hit–hit.
            O|Put the incident report in order.|Date, time and location.;Description of the incident.;Immediate action taken.;Possible causes.;Recommendations.|Incident report structure.
            P|Write the 'Description of incident' section for an incident in which a customer slipped on a wet floor in a shop.|At approximately 11 a.m., a customer slipped on a wet patch near the entrance while entering the shop. The floor had been cleaned ten minutes earlier, but no warning sign had been placed. The customer fell onto her right side and complained of pain in her wrist. A member of staff helped her to a chair.|45
            P|Write the 'Possible causes' and 'Recommendations' sections for the same incident.|Initial observations suggest that the warning sign was not used because it had been left in the storeroom. The entrance mat was also missing. It is recommended that warning signs be kept next to cleaning equipment at all times and that a non-slip mat be placed at the entrance during wet weather.|40
            """),
        A2Write("progress-report", "A progress report", "Update stakeholders on what has been done, problems and next steps", """
            Progress report: New booking system, Month 2
            Summary
            The project is broadly on track, although testing has been delayed by one week. We still expect to launch on 1 June as planned.
            Completed this month
            The design of all customer-facing screens has been approved. The payment system has been integrated and tested successfully with three banks. Staff training materials have been drafted.
            Issues and risks
            Integration with the old customer database has proved more complex than expected, which has delayed testing. To manage this, we have assigned an additional developer for two weeks. There is a moderate risk that this could affect the launch date if further problems arise.
            Next steps
            Complete database integration by 10 May.
            Carry out full testing with twenty staff members from 13 to 24 May.
            Deliver staff training in the last week of May.
            Budget
            Spending to date is 1.2 lakh rupees below forecast, partly offsetting the cost of the additional developer.
            Decision required
            Approval is needed by 5 May to extend the developer's contract if necessary.
        """, listOf("1. Summary: overall status in one or two sentences", "2. Completed work", "3. Issues, risks and how they're being managed",
            "4. Next steps with dates", "5. Budget status", "6. Any decisions needed from the reader"),
            listOf("The project is broadly on track, although…", "… has proved more complex than expected.", "To manage this, we have…", "There is a moderate risk that…", "Spending to date is … below forecast.", "Approval is needed by…"), """
            M|What should come first in a progress report?|A short summary of overall status|A detailed technical description|The budget table|Busy readers need the summary.
            M|Why describe how a risk is being managed?|It reassures readers that problems are under control.|It hides the problem.|It's not needed.|Show control.
            F|The project is broadly on ___, although testing is delayed.|track|'on track' = progressing as planned.
            F|Integration has ___ more complex than expected.|proved;proven|'prove' = turn out to be.
            X|The project is in schedule.|The project is on schedule.|'on schedule'.
            O|Put the progress report in order.|Overall summary.;Completed work.;Issues and risks.;Next steps.;Decisions required.|Status, done, problems, plans, decisions.
            P|Write the 'Summary' and 'Issues and risks' sections of a progress report for organising a company conference.|Summary: Preparations are broadly on track, and the venue, catering and speakers have been confirmed. Issues and risks: Registrations are currently 30% lower than expected. To manage this, we have extended the early-bird discount and asked department heads to encourage their teams to attend.|37
            P|Write the 'Next steps' section of a progress report, with at least three actions and dates.|Next steps: Send final invitations to all regional offices by 2 September. Confirm the audio-visual equipment with the venue by 6 September. Print name badges and programmes by 15 September. Hold a final planning meeting with all speakers on 18 September.|34
            """),
        A2Write("recommendation-report", "Comparing options and recommending one", "Evaluate alternatives and justify a choice", """
            Report: Choosing a venue for the annual staff retreat
            Purpose
            This report compares three possible venues for the two-day staff retreat in November and recommends the most suitable.
            Option A: Hill View Resort
            Hill View offers excellent conference facilities and outdoor activities. However, it is three hours from the office, and at 6,500 rupees per person per night, it is the most expensive option.
            Option B: Lakeside Hotel
            Lakeside is only forty minutes away and costs 4,200 rupees per person. Its meeting rooms are modern, but there is little outdoor space, which would limit team-building activities.
            Option C: Green Farm Retreat
            Green Farm is ninety minutes away and costs 3,800 rupees. It has large gardens and simple but comfortable rooms. Its main disadvantage is that internet access is unreliable.
            Recommendation
            On balance, Green Farm Retreat is recommended. It offers the best value for money and plenty of space for team-building, which is the main aim of the retreat. The limited internet could even be an advantage, encouraging staff to focus on each other rather than on work emails. A portable internet device could be hired for presentations.
        """, listOf("1. Purpose: what you are comparing and why", "2. Option A: advantages and disadvantages", "3. Option B: advantages and disadvantages",
            "4. Option C: advantages and disadvantages", "5. Recommendation with justification linked to the aim"),
            listOf("This report compares … and recommends…", "… offers excellent…; however, …", "Its main disadvantage is that…", "On balance, … is recommended.", "It offers the best value for money…", "… could even be an advantage."), """
            M|What should the recommendation be based on?|The main aims and criteria for the decision|Personal preference only|The first option listed|Link choice to criteria.
            M|Which phrase introduces a final judgement after weighing options?|On balance, …|Firstly, …|For example, …|'On balance' = after considering everything.
            F|___ balance, Option B is the most suitable.|On|'On balance'.
            F|It offers the best value ___ money.|for|'value for money'.
            X|The option C is the cheaper of the three.|Option C is the cheapest of the three.|No article before 'Option C'; superlative for three.
            O|Put the recommendation report in order.|State the purpose.;Evaluate the first option.;Evaluate the second option.;Evaluate the third option.;Make and justify a recommendation.|Compare, then recommend.
            P|Write a paragraph evaluating one option (advantages and one disadvantage) for a new office location.|The city-centre office would be easy for most staff to reach by metro, and it is close to several of our main clients. It also has modern meeting rooms and a canteen. Its main disadvantage, however, is the rent, which is almost 40% higher than our current office.|40
            P|Write a recommendation paragraph choosing between two software tools for a small team, linked to the team's needs.|On balance, TaskFlow is recommended. Although it has fewer features than PlanPro, it is much easier to learn, which matters for a small team without technical support. It also costs half as much, and its mobile app would allow staff working on site to update tasks in real time.|40
            """),
        A2Write("meeting-minutes", "Writing meeting minutes", "Record discussion, decisions and actions concisely", """
            Minutes: Residents' Association Committee Meeting
            Date: 9 November, 7 p.m. Venue: Community Hall
            Present: S. Rao (Chair), A. Khan, P. Menon, L. D'Souza, R. Gupta
            Apologies: M. Iyer
            1. Minutes of the last meeting
            The minutes of the meeting on 12 October were approved without changes.
            2. Parking problems on Lake Road
            A. Khan reported that residents continue to complain about cars blocking driveways. It was agreed that the committee would write to the traffic police requesting more frequent patrols. Action: A. Khan to draft the letter by 16 November.
            3. Diwali celebration
            P. Menon presented the plans and budget (35,000 rupees). Members discussed whether to include fireworks. It was decided not to include fireworks because of air quality concerns; a lantern display will be held instead. Action: P. Menon to confirm the caterers by 20 November.
            4. Any other business
            L. D'Souza raised the issue of broken lights in the playground. Action: R. Gupta to contact the municipal office.
            Next meeting: 14 December, 7 p.m.
        """, listOf("1. Heading: meeting, date, venue, attendance, apologies", "2. Each agenda item numbered", "3. Brief summary of discussion",
            "4. Decisions ('It was agreed / decided that…')", "5. Actions: who, what, by when", "6. Date of next meeting"),
            listOf("The minutes of the last meeting were approved…", "… reported that…", "It was agreed that…", "It was decided not to … because…", "Action: … to … by…", "… raised the issue of…"), """
            M|What should minutes record?|Key points, decisions and actions — not every word said|A full transcript of the meeting|Only the chair's opinions|Concise records.
            M|Which phrase records a decision impersonally?|It was agreed that a letter would be sent.|We all said okay to send a letter.|I decided to send a letter.|Impersonal passive.
            F|It was ___ that the event would be held on Saturday.|agreed;decided|Recording decisions.
            F|L. D'Souza ___ the issue of broken lights.|raised|'raise an issue'.
            X|It was decided to not include fireworks.|It was decided not to include fireworks.|'not to' (not 'to not') in formal writing.
            O|Put the minutes in order.|Heading and attendance.;Approval of previous minutes.;Discussion of each agenda item with decisions and actions.;Any other business.;Date of next meeting.|Minutes structure.
            P|Write one agenda item from the minutes of a team meeting about choosing a date for a team outing. Include discussion, a decision and an action.|2. Team outing: The team discussed possible dates in December. Several members preferred a weekday to avoid weekend commitments. It was agreed that the outing would take place on Friday 13 December. Action: R. Shah to book the venue and send a calendar invitation by 25 November.|39
            P|Write the 'Any other business' item and the next meeting details for the minutes of a school parents' committee.|4. Any other business: K. Nair raised concerns about traffic outside the school gate at pick-up time. It was agreed that the committee would discuss this with the principal. Action: K. Nair to request a meeting by 5 March. Next meeting: 2 April, 6.30 p.m., school library.|39
            """),
        A2Write("executive-summary", "An executive summary", "Summarise a long document for busy decision-makers", """
            Executive summary
            This report evaluates the six-month trial of a four-day working week in the customer support department, involving 42 employees, and recommends whether it should be extended.
            During the trial, employees worked four nine-hour days instead of five eight-hour days. Customer satisfaction scores remained stable at 4.3 out of 5, while average response times improved slightly, from 2.1 to 1.8 hours. Staff absence fell by 35%, and 88% of participants reported improved wellbeing.
            Two challenges emerged. Coverage on Fridays was initially difficult, which was resolved by rotating days off. Some employees also found the longer days tiring, particularly those with caring responsibilities.
            The trial suggests that a compressed working week can maintain service quality while significantly improving staff wellbeing and reducing absence. It is therefore recommended that the scheme be extended to the department permanently, with an option for employees to choose between four- and five-day patterns, and that a similar trial be carried out in the sales department.
        """, listOf("1. Purpose and scope in one sentence", "2. Key method or context", "3. Main findings (with the most important figures)",
            "4. Main problems or limitations", "5. Conclusion and recommendations"),
            listOf("This report evaluates… and recommends…", "During the trial, …", "… remained stable at…", "Two challenges emerged.", "The trial suggests that…", "It is therefore recommended that…"), """
            M|Who is an executive summary mainly written for?|Busy decision-makers who may not read the full report|Children|The author only|Decision-makers.
            M|What should an executive summary include?|The purpose, key findings and recommendations|Every detail of the method|Personal opinions about colleagues|Essentials only.
            F|Customer satisfaction ___ stable at 4.3.|remained;stayed|Describing stability.
            F|It is therefore recommended that the scheme ___ extended.|be|Subjunctive after 'recommended that'.
            X|The staff absence fell of 35%.|Staff absence fell by 35%.|'fall by' + amount; no article with 'staff absence'.
            O|Put the executive summary in order.|Purpose and scope.;Context or method.;Key findings.;Challenges.;Conclusion and recommendations.|Summary structure.
            P|Write an executive summary (about 70 words) for a report on introducing recycling bins in an office building.|This report evaluates a three-month trial of recycling bins on two floors of our office building. During the trial, the amount of general waste fell by 40%, and staff surveys showed strong support. The main problem was incorrect sorting at first, which improved after clearer labels were added. It is recommended that recycling bins be introduced on all floors.|50
            P|Write the 'findings' part of an executive summary for a survey about customers' use of a mobile banking app.|The survey of 1,500 customers found that 72% now use the app at least once a week, mainly to check balances and transfer money. Satisfaction was high for speed and security, but nearly a third of users over sixty said they found the menus confusing.|35
            """),
        A2Write("event-evaluation", "Evaluating an event", "Report on what went well and what could be improved", """
            Evaluation of the Science Open Day, 22 February
            Overview
            The Science Open Day attracted around 650 visitors, exceeding our target of 500. This evaluation is based on 210 feedback forms, comments from volunteers and our own observations.
            What went well
            The hands-on experiments were the highlight, with 85% of visitors rating them "excellent". The robotics demonstration was particularly popular with families. Volunteers were praised for being friendly and knowledgeable.
            Areas for improvement
            Signage was a common complaint: many visitors struggled to find the chemistry labs on the second floor. The café ran out of food by 1 p.m., and queues for the planetarium shows were up to forty minutes long, causing some frustration.
            Recommendations for next year
            Clear, colourful signs and a printed map should be provided at the entrance. Catering should be increased by at least 50%. Introducing timed tickets for the planetarium would reduce queues and allow visitors to plan their day.
            Conclusion
            Overall, the event was a great success and achieved its aim of making science accessible. With these improvements, next year's open day could be even more popular.
        """, listOf("1. Overview: attendance and sources of evaluation", "2. What went well (with evidence)", "3. Areas for improvement (with evidence)",
            "4. Recommendations for next time", "5. Overall conclusion"),
            listOf("… attracted around…, exceeding our target of…", "This evaluation is based on…", "… was the highlight, with …% of visitors…", "… was a common complaint.", "… should be provided / increased.", "Overall, the event was…"), """
            M|What makes an event evaluation useful?|Balanced evidence of strengths, weaknesses and specific recommendations|Only praise|Only complaints|Balanced and actionable.
            M|Which sentence gives evidence for a strength?|85% of visitors rated the experiments 'excellent'.|The experiments were good, I think.|Everyone loved everything.|Evidence supports claims.
            F|The event attracted 650 visitors, ___ our target of 500.|exceeding;beating|'exceed a target'.
            F|Signage was a common ___ among visitors.|complaint|Identifying problems.
            X|The visitors complained about that the signs were unclear.|Visitors complained that the signs were unclear.;The visitors complained about the unclear signs.|'complain that' or 'complain about + noun'.
            O|Put the evaluation in order.|Overview and sources.;What went well.;Areas for improvement.;Recommendations.;Conclusion.|Evaluation structure.
            P|Write the 'What went well' section of an evaluation of a charity fun run.|The fun run raised over 3 lakh rupees, almost double last year's total. The route through the park was praised by most participants, and 90% said they would take part again. The volunteers at the water stations were described as cheerful and well organised.|37
            P|Write the 'Areas for improvement' and 'Recommendations' sections for the same event.|Areas for improvement: The registration desk was understaffed, and some runners waited thirty minutes to collect their numbers. There were also too few toilets near the finish. Recommendations: Online registration with numbers posted in advance should be introduced, and the number of portable toilets should be doubled.|39
            """),
        A2Write("policy-document", "Writing a workplace policy", "Explain rules clearly, with reasons and procedures", """
            Remote working policy
            Purpose
            This policy sets out how employees may work remotely, in order to support flexibility while maintaining productivity, communication and data security.
            Eligibility
            Employees who have completed their probation period may request to work remotely for up to two days per week, subject to their manager's approval.
            Expectations
            Employees working remotely must be available on the company's messaging platform during core hours (10 a.m. to 4 p.m.) and attend scheduled meetings by video. They are expected to maintain the same standards of work as in the office.
            Data security
            Company devices must be used for all work. Confidential documents must not be printed at home, and public Wi-Fi should be avoided unless a VPN is used.
            Procedure
            Requests should be submitted to the employee's line manager using the online form. Managers will respond within ten working days. Arrangements will be reviewed every six months.
            Review
            This policy will be reviewed annually by the HR department.
        """, listOf("1. Purpose of the policy", "2. Who it applies to (eligibility)", "3. Expectations and rules", "4. Specific requirements (e.g. security)",
            "5. Procedure for applying", "6. Review arrangements"),
            listOf("This policy sets out…", "… may…, subject to…", "Employees … must…", "… are expected to…", "Requests should be submitted to…", "This policy will be reviewed annually by…"), """
            M|Which verb expresses a strict rule in a policy?|must|might|could|'Must' = obligation.
            M|Why explain the purpose of a policy?|It helps people understand and accept the rules.|It's a formality with no use.|To make it longer.|Reasons support compliance.
            F|Employees may work remotely, ___ to their manager's approval.|subject|'subject to' = depending on.
            F|This policy ___ out the rules for using company vehicles.|sets|'set out' = explain clearly.
            X|Employees must to inform their manager in advance.|Employees must inform their manager in advance.|No 'to' after 'must'.
            O|Put the policy sections in order.|Purpose.;Eligibility.;Expectations.;Procedure.;Review.|Policy structure.
            P|Write the 'Purpose' and 'Eligibility' sections of a policy on employees using their own laptops for work.|Purpose: This policy sets out the conditions under which employees may use their personal laptops for work, in order to provide flexibility while protecting company data. Eligibility: All permanent employees may use personal devices, subject to approval from the IT department and the installation of the required security software.|40
            P|Write the 'Expectations' section of a policy on mobile phone use in a hospital ward for staff.|Staff must keep personal phones on silent while on the ward and should not use them in patient areas except in emergencies. Personal calls and messages should be made during breaks in the staff room. Photographs must never be taken in clinical areas.|35
            """),
    )
}
