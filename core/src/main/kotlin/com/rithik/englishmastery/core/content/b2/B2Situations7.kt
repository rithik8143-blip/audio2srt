package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 61–70: health decisions, family responsibilities and life admin. */
internal object B2Situations7 {
    val all = listOf(
        A2Situation("second-opinion", "Asking for a second opinion", "Discuss a diagnosis with another doctor",
            listOf("I've been advised to…, but I wanted a second opinion. | Explaining", "Could you explain the reasoning behind…? | Asking for reasons",
                "Are there any alternatives to…? | Exploring options", "What would you recommend in my situation? | Asking for advice", "What are the risks of waiting? | Asking about risks",
                "I'd like to take some time to consider this. | Taking time"),
            """
                Patient: I've been advised to have knee surgery, but I wanted a second opinion before deciding.
                Doctor: That's very sensible. Let me look at your scan.
                Patient: Could you explain the reasoning behind surgery? The pain is only bad when I climb stairs.
                Doctor: The cartilage is damaged, but not severely. Are you active?
                Patient: I walk every day. Are there any alternatives to surgery?
                Doctor: Physiotherapy and weight training often work well in cases like yours.
                Patient: What are the risks of waiting?
                Doctor: Very low. If physio doesn't help in three months, surgery is still an option.
                Patient: Thank you. I'd like to take some time to consider this.
            """,
            "Seeking a second opinion is normal and sensible for major decisions. Explain what you've been told, ask about the reasoning, alternatives and risks of waiting, and don't feel pressured to decide immediately.", """
            M|How can you explain why you're seeking a second opinion?|I've been advised to have surgery, but I'd like another view before deciding.|I don't trust the other doctor.|The first doctor was useless.|Neutral and respectful.
            M|Which question explores other options?|Are there any alternatives to surgery?|Can you do it today?|Is surgery always bad?|Ask about alternatives.
            M|Why ask about the risks of waiting?|To understand whether you can safely take time to decide|To delay forever|To annoy the doctor|Know the cost of waiting.
            F|I wanted a second ___ before deciding.|opinion|'a second opinion'.
            F|Could you explain the ___ behind this treatment?|reasoning|Asking for reasons.
            F|What would you ___ in my situation?|recommend;suggest;advise|Asking for advice.
            X|The doctor advised me having surgery.|The doctor advised me to have surgery.|'advise someone to do something'.
            A|What are the risks of waiting a few months?
            T|Make the question more precise.|Is it bad?|How serious is the damage, and what happens if it isn't treated?;How serious is it, and is it likely to get worse?|Precise questions help.
            O|Put the consultation in order.|Explain what you were advised.;Ask about the reasoning.;Ask about alternatives and risks.;Take time to decide.|Context, reasons, options, decision.
            Q|Both opinions are reasonable. The first doctor took a more cautious approach. In my experience, patients your age often avoid surgery with the right exercise programme.|How does the second doctor view the first opinion?|As reasonable but more cautious|As completely wrong|As dangerous|'Both opinions are reasonable.'
            Q|Whatever you decide, I'd suggest sharing this report with your first doctor. They know your history best.|What does the doctor suggest?|Sharing the report with the first doctor|Never going back to the first doctor|Having surgery immediately|'sharing this report with your first doctor'.
            D|I'd like to take some time to consider my options.
            W|Write a message to a doctor's clinic requesting a second-opinion appointment. Explain briefly what you were advised and what you want to discuss.|Hello, I'd like to book an appointment for a second opinion. Last month, I was advised to have surgery for a back problem. Before deciding, I'd like to understand whether there are alternatives such as physiotherapy, and what the risks of waiting might be. I can bring my scan results and the first doctor's report.|45
            """),
        A2Situation("treatment-options", "Discussing treatment options", "Compare options with a doctor and make an informed decision",
            listOf("What are the pros and cons of each option? | Comparing", "How effective is it, in your experience? | Asking about results", "How would it affect my daily life? | Asking about impact",
                "What are the most common side effects? | Asking about side effects", "If you were in my position, what would you do? | Asking for a personal view", "Could I have that information in writing? | Requesting details"),
            """
                Doctor: For your migraines, we have two options: daily tablets or an injection once a month.
                Sunita: What are the pros and cons of each option?
                Doctor: Tablets are cheaper, but you have to remember them every day. The injection is more expensive but more convenient.
                Sunita: How effective are they, in your experience?
                Doctor: Both reduce migraines by about half for most patients.
                Sunita: What are the most common side effects?
                Doctor: Tablets can cause tiredness; the injection can cause soreness where it's given.
                Sunita: If you were in my position, what would you do?
                Doctor: With your busy schedule, I'd probably try the injection.
            """,
            "When choosing a treatment, compare effectiveness, side effects, cost and the effect on your daily life. Asking 'What would you do?' can reveal the doctor's practical view.", """
            M|Which question compares the options?|What are the pros and cons of each treatment?|Which is best?|Just choose one for me.|Pros and cons.
            M|Why ask how a treatment would affect your daily life?|Because practical impact affects whether you can follow it|It's not important|To make conversation|Daily impact matters.
            M|Which question asks for the doctor's personal view?|If you were in my position, what would you do?|What do most people do?|Is this your job?|Hypothetical personal view.
            F|What are the ___ and cons of this treatment?|pros|'pros and cons'.
            F|What are the most common side ___?|effects|'side effects'.
            F|If you ___ in my position, what would you choose?|were|Second conditional.
            X|Which treatment is more effective in your experiences?|Which treatment is more effective, in your experience?|'in your experience' (uncountable).
            A|How would this treatment affect my daily routine?
            T|Make the question more specific.|Is it good?|How much would it reduce the number of migraines?;How effective is it for patients like me?|Specific questions.
            O|Put the conversation in order.|Hear the available options.;Compare pros and cons.;Ask about side effects and daily impact.;Ask what the doctor would do.|Options, compare, details, view.
            Q|It's your decision, and there's no wrong answer. Many patients start with tablets and switch if they're not working. Nothing is permanent.|What reassurance does the doctor give?|The decision can be changed later.|Tablets are always better.|She must decide today.|'Nothing is permanent.'
            Q|I think I'll try the tablets first, because of the cost. If they make me too tired, can I switch?|Why does the patient choose tablets?|Because of the cost|Because they work better|Because the doctor insists|'because of the cost.'
            D|What are the pros and cons of each option?
            W|Write a short message to a family member explaining two treatment options a doctor has offered and asking for their opinion.|Hi Amma, the doctor gave me two options for my back pain. The first is physiotherapy twice a week for two months, which is cheaper but takes time. The second is an injection, which works faster but can have side effects. I'm leaning towards physiotherapy. What do you think?|40
            """),
        A2Situation("sibling-care-plan", "Planning care for a parent with siblings", "Share responsibilities fairly in a family",
            listOf("We need to talk about how we're going to manage… | Opening", "It isn't fair if one person does everything. | Raising fairness",
                "What can each of us realistically offer? | Asking for contributions", "I can take care of…, if someone else can… | Offering and asking",
                "Let's keep a shared calendar. | Suggesting a system", "Let's review this in a month. | Planning a review"),
            """
                Priya: We need to talk about how we're going to manage Dad's care now that he can't drive.
                Ravi: I visit every weekend already.
                Priya: I know, and I'm grateful. But I live nearest, so I'm doing all the hospital appointments, and it isn't fair if one person does everything.
                Anjali: What can each of us realistically offer?
                Ravi: I can take care of his bills and paperwork online, if someone else can do the shopping.
                Anjali: I'll order his groceries every week. And I'll pay for a driver for appointments.
                Priya: That would help so much. Let's keep a shared calendar and review this in a month.
            """,
            "Family responsibilities are easier to share when you discuss them openly, focus on what each person can realistically offer, use a simple system and agree to review the arrangement.", """
            M|How can you raise the issue of fairness without blaming?|I'm finding it hard to manage everything alone. Can we share it differently?|You never help!|You're all selfish.|Describe your situation.
            M|Which question invites each person to contribute?|What can each of us realistically offer?|Who's going to do it?|Why don't you do more?|Open and fair.
            M|Why agree to review the plan?|Situations change, and the plan may need adjusting.|To have more meetings.|It isn't necessary.|Plans need reviewing.
            F|We need to talk about how we're going to ___ Mum's care.|manage|Opening.
            F|What can each of us ___ offer?|realistically|Being practical.
            F|I can take care of the bills, ___ someone else can do the shopping.|if|Conditional offer.
            X|It's not fair that I have to do all.|It's not fair that I have to do everything.|'do everything' (not 'do all').
            A|Let's keep a shared calendar for all the appointments.
            T|Make the complaint more constructive.|I'm doing everything and you do nothing.|I've been managing most of the appointments, and I'd really appreciate some help.;I'm struggling to do all the appointments alone; could we share them?|Constructive language.
            O|Put the family discussion in order.|Raise the topic.;Explain the current situation.;Ask what each person can offer.;Agree a system and review date.|Raise, explain, share, organise.
            Q|I live five hundred kilometres away, so I can't visit often. But I can contribute more money, and I'll call him every evening.|What can the sibling who lives far away offer?|Money and daily phone calls|Weekly visits|Nothing|'contribute more money… call him every evening.'
            Q|Has anyone actually asked Dad what he wants? He might prefer a carer to coming to live with one of us.|What important point is raised?|Their father should be asked about his preferences.|Their father should move abroad.|A carer is too expensive.|'Has anyone actually asked Dad what he wants?'
            D|It isn't fair if one person does everything.
            W|Write a message to your siblings suggesting how to share the care of a grandparent. Include what you can do and what you'd like others to do.|Hi both, I think we need to talk about how we're going to manage Nani's care. I can visit her on Tuesdays and Saturdays and take her to the doctor. Could one of you manage her medicines each week, and the other help with shopping? Let's keep a shared calendar and review it at the end of the month.|45
            """),
        A2Situation("workplace-adjustment", "Requesting a workplace adjustment", "Ask your employer for support with a health need",
            listOf("I'd like to discuss some support I need at work. | Opening", "I've been diagnosed with…, which means… | Explaining briefly", "What would really help is… | Making a specific request",
                "I'm confident this would help me… | Showing benefit", "I'd prefer to keep the details private. | Setting privacy limits", "Could we try it and review it in…? | Proposing a trial"),
            """
                Employee: I'd like to discuss some support I need at work. I've been diagnosed with a back condition, which means sitting for long periods is painful.
                Manager: I'm sorry to hear that. What would help?
                Employee: What would really help is a desk that can be raised, so I can stand for part of the day, and short breaks every hour.
                Manager: I think that's possible. Do you want me to tell the team?
                Employee: I'd prefer to keep the details private. I'm happy for them to know I need a standing desk.
                Manager: Of course.
                Employee: I'm confident this would help me stay productive. Could we try it and review it in two months?
            """,
            "When requesting support for a health need, you only need to share what's relevant. Make a specific, practical request, explain how it helps you work well and suggest a trial period.", """
            M|How much should you explain about your health?|Only what's relevant to the support you need|Every medical detail|Nothing at all|Share what's relevant.
            M|Which request is most effective?|A desk I can raise would let me stand for part of the day.|I need some help, I suppose.|Make my job easier.|Specific requests.
            M|Why suggest a trial period?|It reduces risk and makes agreement easier.|It delays the decision.|It's a legal requirement.|Trials are low-risk.
            F|I'd like to discuss some ___ I need at work.|support|Opening.
            F|What would really ___ is flexible start times.|help|Specific request.
            F|I'd ___ to keep the details private.|prefer|Setting limits.
            X|I need that you give me more breaks.|I need more breaks.;I'd like you to give me more breaks.|Avoid 'need that you'.
            A|Could we try it and review it in two months?
            T|Make the request clearer and more positive.|I can't do my job properly because of my health.|With a few small changes, like regular breaks, I could manage my workload comfortably.;A standing desk and short breaks would help me work at my best.|Focus on solutions.
            O|Put the conversation in order.|Explain you need support.;Briefly describe the relevant health need.;Make a specific request.;Suggest a trial and review.|Open, explain, request, trial.
            Q|Thank you for telling me. I'll speak to facilities about the desk this week. In the meantime, please take breaks whenever you need them — you don't need to ask.|What does the manager offer immediately?|Freedom to take breaks without asking|A different job|Extra holiday|'please take breaks whenever you need them'.
            Q|I'd also mention that you're entitled to support under company policy. HR can give you more information confidentially.|What additional information does the manager give?|Support is available through company policy and HR.|The employee must see a company doctor.|The request will be shared with everyone.|'HR can give you more information confidentially.'
            D|What would really help is being able to start an hour later.
            W|Write an email to your manager asking for a workplace adjustment because of a health need. Be brief about the condition and specific about the request.|Dear Ms Gupta, I'd like to discuss some support I need at work. I've been diagnosed with a condition that makes long periods of screen work tiring for my eyes. What would really help is a larger monitor and a ten-minute break every two hours. I'm confident this would help me stay productive. Could we try it for a month and review it?|45
            """),
        A2Situation("parents-retirement", "Talking to parents about retirement plans", "Discuss a sensitive financial topic respectfully",
            listOf("I hope you don't mind me asking, but… | Opening sensitively", "I just want to make sure you're comfortable. | Explaining motives",
                "Have you thought about…? | Raising an issue", "It might be worth speaking to… | Suggesting expert help", "It's entirely your decision, of course. | Respecting autonomy",
                "How can I help? | Offering support"),
            """
                Karthik: Appa, I hope you don't mind me asking, but have you thought about what you'll do when you retire next year?
                Father: Why do you ask? Are you worried?
                Karthik: I just want to make sure you and Amma are comfortable. Have you thought about how long your savings will last?
                Father: Not really. I thought the pension would be enough.
                Karthik: It might be worth speaking to a financial adviser, just to check. It's entirely your decision, of course.
                Father: Maybe you're right. I don't really understand these things.
                Karthik: How can I help? I could come with you to the appointment.
            """,
            "Talking to parents about money requires respect. Explain your caring motive, ask questions rather than giving orders, suggest expert help and emphasise that the decision is theirs.", """
            M|How can you raise the topic of money with parents?|I hope you don't mind me asking, but have you planned for retirement?|You need to sort out your money.|You're going to run out of money.|Gentle and respectful.
            M|Why say 'It's entirely your decision'?|To respect their independence|To avoid responsibility|To end the conversation|Respect autonomy.
            M|What's a helpful practical offer?|I could come with you to see an adviser.|You should go alone.|I'll manage all your money.|Supportive offer.
            F|I hope you don't ___ me asking.|mind|Sensitive opening.
            F|It might be ___ speaking to an expert.|worth|'It might be worth + -ing'.
            F|It's ___ your decision, of course.|entirely;completely|Respecting autonomy.
            X|You must to think about your pension.|Have you thought about your pension?;You should think about your pension.|'must' without 'to'; better as a question.
            A|I just want to make sure you're comfortable in the future.
            T|Make the suggestion more respectful.|You need to see a financial adviser.|It might be worth talking to a financial adviser, just to be sure.;Would you consider speaking to an adviser?|Suggest, don't order.
            O|Put the conversation in order.|Ask permission to raise the topic.;Explain that you care.;Ask questions about their plans.;Suggest help and offer support.|Permission, care, questions, help.
            Q|We don't want to be a burden on you children. That's why we never talk about money.|Why don't the parents talk about money?|They don't want to be a burden.|They have no money.|They don't trust their children.|'We don't want to be a burden'.
            Q|You'd never be a burden. Talking about it now means we can avoid problems later — that's all I want.|How does the son respond?|Reassures them and explains his reason|Agrees they are a burden|Changes the subject|'You'd never be a burden.'
            D|It might be worth speaking to a financial adviser.
            W|Write what you would say to an older relative to suggest they make a plan for their future finances, showing care and respect.|I hope you don't mind me asking, but have you thought about how you'll manage after you stop working? I just want to make sure you're comfortable. It might be worth speaking to a financial adviser, just to check your savings. It's entirely your decision, of course, but I'd be happy to come with you.|40
            """),
        A2Situation("vet-decision", "Making a difficult decision with a vet", "Discuss a pet's serious illness and options",
            listOf("Could you be completely honest with me? | Asking for honesty", "What would his quality of life be like? | Asking about wellbeing", "How much time are we talking about? | Asking about time",
                "Is he in pain? | Asking about suffering", "I need some time to talk to my family. | Taking time", "Thank you for being so kind. | Thanking"),
            """
                Vet: I'm afraid the tests show that Bruno's kidneys are failing.
                Meera: Could you be completely honest with me? Can it be treated?
                Vet: We can slow it down with a special diet and medication, but we can't cure it.
                Meera: How much time are we talking about?
                Vet: Possibly several months, perhaps a year.
                Meera: What would his quality of life be like? Is he in pain?
                Vet: Right now, he's comfortable. As it progresses, he'll become weaker. We'll keep checking.
                Meera: I need some time to talk to my family. Thank you for being so kind.
            """,
            "In difficult conversations about a pet's health, ask for honesty, focus on quality of life and pain, understand the time frame and take time to decide with your family.", """
            M|Which question focuses on the animal's wellbeing?|What would his quality of life be like?|How much does it cost?|Why did this happen?|Quality of life.
            M|How can you ask a vet for honesty?|Could you be completely honest with me?|Don't tell me anything bad.|Is it really that bad?|Direct request for honesty.
            M|What's a reasonable response to serious news?|I need some time to talk to my family.|Decide for me now.|Leave the room silently.|Take time.
            F|Could you be ___ honest with me?|completely;totally|Asking for honesty.
            F|How much ___ are we talking about?|time|Asking about time.
            F|Thank you for ___ so kind.|being|'Thank you for' + -ing.
            X|He has pain since two days.|He has been in pain for two days.|'in pain' + present perfect + for.
            A|What would his quality of life be like with treatment?
            T|Make the question more sensitive and precise.|Will he die?|How long do you think he has, and will he suffer?;What's the likely outlook, and how can we keep him comfortable?|Sensitive but direct.
            O|Put the conversation in order.|Hear the diagnosis.;Ask about treatment options.;Ask about time and quality of life.;Take time to decide with family.|Diagnosis, options, outlook, decision.
            Q|When the time comes, you'll notice he stops enjoying the things he loves — his walks, his food. That's often how owners know.|How will the owner know when the time has come?|He will stop enjoying the things he loves.|The vet will call.|He will stop sleeping.|'he stops enjoying the things he loves'.
            Q|Whatever you decide, there's no wrong choice if it's made with love. You know him better than anyone.|What reassurance does the vet give?|Any loving decision is the right one.|She must choose treatment.|She should get another dog.|'there's no wrong choice if it's made with love.'
            D|What would his quality of life be like with treatment?
            W|Write a message to a family member explaining that your pet is seriously ill and asking to talk about what to do.|Hi Arun, I've just come back from the vet with Bruno. I'm afraid his kidneys are failing. The vet said a special diet and medicine could give him several more months, and he's not in pain at the moment. I'd like us to decide together what's best for him. Could we talk this evening?|40
            """),
        A2Situation("learning-support", "Discussing a child's learning needs", "Work with a school to support a child",
            listOf("We've noticed that… at home as well. | Sharing observations", "Could the school assess whether…? | Requesting assessment", "What support is available? | Asking about help",
                "How can we support this at home? | Offering cooperation", "Could we have regular updates? | Asking for communication", "We want what's best for her. | Shared goal"),
            """
                Teacher: Riya is very bright in discussions, but she's struggling with reading and spelling compared with others.
                Mother: We've noticed that at home as well. She avoids reading and gets very frustrated. Could the school assess whether she has dyslexia?
                Teacher: Yes, we can arrange an assessment with our specialist.
                Mother: What support is available if she does?
                Teacher: Extra reading sessions, extra time in exams and audiobooks.
                Mother: How can we support this at home?
                Teacher: Reading together for ten minutes a day, without pressure, makes a big difference.
                Mother: Could we have regular updates? We want what's best for her.
            """,
            "When discussing a child's learning needs, share what you observe at home, ask about assessment and support, offer to help at home and agree how you'll stay in contact.", """
            M|How can you request an assessment politely?|Could the school assess whether she might have dyslexia?|Test her now.|Something's wrong with her.|Polite request.
            M|Which question shows cooperation?|How can we support her learning at home?|What are you going to do?|Why haven't you fixed this?|Partnership.
            M|Why share observations from home?|They help the school get a full picture.|They waste time.|Teachers don't care.|Full picture.
            F|We've ___ that at home as well.|noticed;seen|Sharing observations.
            F|What support is ___?|available|Asking about help.
            F|Could we have regular ___?|updates|Communication.
            X|She is struggling with read and spell.|She is struggling with reading and spelling.|'struggle with' + -ing/noun.
            A|How can we support her reading at home?
            T|Make the comment more constructive.|The teachers aren't helping her enough.|Could we discuss what extra support might help her?;We'd like to work with you to find the right support for her.|Cooperation, not blame.
            O|Put the meeting in order.|Hear the teacher's observations.;Share what you see at home.;Ask about assessment and support.;Agree how to stay in contact.|Listen, share, ask, agree.
            Q|It's important to know that dyslexia has nothing to do with intelligence. Many very successful people have it. With the right support, she can do very well.|What does the teacher say about dyslexia?|It isn't related to intelligence.|It means a child can't succeed.|It always disappears with age.|'dyslexia has nothing to do with intelligence.'
            Q|Please praise her effort, not just her results. Children who struggle often feel they're not clever, and that can affect their confidence more than the reading itself.|What does the teacher advise?|Praising effort to protect confidence|Giving her more tests|Comparing her with classmates|'praise her effort, not just her results.'
            D|We want to work together to find the right support for her.
            W|Write an email to a teacher expressing concern about your child's difficulties with maths and asking how you can work together.|Dear Mr Kumar, I'd like to discuss Aryan's progress in maths. We've noticed at home that he gets very anxious about homework and often avoids it. Could we meet to talk about what you've noticed in class and what support might be available? We'd also like to know how we can help at home. Thank you.|45
            """),
        A2Situation("interviewing-tenant", "Interviewing a potential tenant", "Ask appropriate questions and explain conditions",
            listOf("Could you tell me a little about yourself? | Opening", "How long are you planning to stay? | Asking about duration", "Do you have references from a previous landlord? | Checking references",
                "The rent includes… but not… | Explaining terms", "There are a few house rules I should mention. | Setting expectations", "I'll let you know by… | Next step"),
            """
                Landlord: Thanks for coming. Could you tell me a little about yourself?
                Rohit: I'm a software developer, and I've just moved to Pune for a new job.
                Landlord: How long are you planning to stay?
                Rohit: At least two years.
                Landlord: Do you have references from a previous landlord?
                Rohit: Yes, here's a letter from my last landlord in Indore.
                Landlord: Thank you. The rent includes water and maintenance, but not electricity. There are a few house rules I should mention: no smoking indoors, and quiet after eleven.
                Rohit: That's fine with me.
                Landlord: I'll let you know by Friday.
            """,
            "When choosing a tenant, ask relevant, respectful questions about work, plans and references, explain the terms and rules clearly, and avoid questions about personal matters such as religion or family plans.", """
            M|Which question is appropriate to ask a tenant?|Do you have references from a previous landlord?|What's your religion?|Are you planning to have children?|Ask relevant questions only.
            M|Why explain what the rent includes?|To avoid misunderstandings about extra costs|To impress the tenant|It isn't necessary|Clarity prevents disputes.
            M|How should you mention house rules?|There are a few house rules I should mention, such as no smoking indoors.|You'd better not smoke!|Rules are rules.|Clear and polite.
            F|How long are you ___ to stay?|planning;intending|Asking about duration.
            F|The rent ___ water but not electricity.|includes|Explaining terms.
            F|I'll let you ___ by Friday.|know|Next step.
            X|The rent is not including the electricity.|The rent doesn't include electricity.|'include' is a stative verb here.
            A|There are a few house rules I should mention.
            T|Make the question more appropriate.|Why are you single?|Could you tell me a little about your work and how long you plan to stay?;What brings you to the city?|Keep questions relevant.
            O|Put the interview in order.|Ask about the person and their plans.;Check references.;Explain the rent and rules.;Say when you'll decide.|Ask, check, explain, decide.
            Q|I should mention that I have a small cat. She's very quiet and has never caused any damage. Would that be a problem?|What does the applicant ask?|Whether a cat is allowed|Whether the rent can be lowered|Whether parking is available|'I have a small cat… Would that be a problem?'
            Q|I'm happy with a cat, but I'd need an extra deposit of one month's rent, refundable if there's no damage.|What condition does the landlord set?|An extra refundable deposit|A higher monthly rent|No visitors|'an extra deposit of one month's rent, refundable'.
            D|Do you have any references from a previous landlord?
            W|Write a short message to someone interested in renting your flat. Explain the rent, what it includes and two house rules, and suggest a time to meet.|Hello Ms Fernandes, thank you for your interest in the flat. The rent is 18,000 rupees a month, which includes water and maintenance but not electricity. There are a couple of house rules: no smoking indoors and no loud music after ten p.m. Would you be free to visit on Saturday at eleven?|45
            """),
        A2Situation("neighbourhood-safety", "A neighbourhood safety meeting", "Discuss local concerns and agree actions",
            listOf("There's been growing concern about… | Raising the issue", "I've personally noticed… | Sharing experience", "One option would be to… | Suggesting",
                "I'm not sure that would work because… | Questioning", "Shall we put it to a vote? | Deciding", "Who's willing to volunteer for…? | Assigning roles"),
            """
                Chair: Thanks for coming. There's been growing concern about the street lights on our road.
                Mrs Shah: I've personally noticed that half of them don't work, and two bikes were stolen last month.
                Mr Ali: One option would be to collect money and install our own lights.
                Mrs Shah: I'm not sure that would work because the council should pay for it.
                Chair: Both points are valid. We could write to the council first and, if nothing happens in a month, install lights ourselves. Shall we put it to a vote?
                Residents: Agreed.
                Chair: Who's willing to volunteer to write the letter?
                Mr Ali: I'll do it.
            """,
            "Community meetings work best when people share specific observations, propose practical options, question ideas politely and leave with clear actions and volunteers.", """
            M|How can you strengthen a concern?|With a specific example: two bikes were stolen last month.|Everyone knows it's unsafe.|It's terrible here.|Specific evidence.
            M|How can you question an idea politely?|I'm not sure that would work, because the council should pay.|That's a stupid idea.|No.|Polite doubt with a reason.
            M|How should the meeting end?|With agreed actions and volunteers|With everyone complaining|Without any decision|Actions and owners.
            F|There's been ___ concern about safety.|growing;increasing|Raising the issue.
            F|One ___ would be to start a neighbourhood watch.|option|Suggesting.
            F|Who's ___ to volunteer?|willing|Assigning roles.
            X|Somebody stole two bikes in the last month.|Two bikes were stolen last month.;Somebody stole two bikes last month.|'last month' without 'in the'.
            A|Shall we put it to a vote now?
            T|Make the complaint more useful.|The area is dangerous.|Half the street lights don't work, and there have been two thefts this month.;Several lights are broken, and residents feel unsafe walking home at night.|Specific facts.
            O|Put the meeting in order.|Raise the concern.;Share experiences.;Discuss options.;Vote and assign volunteers.|Raise, share, discuss, decide.
            Q|Before we spend money, let's find out exactly where the problems are. Could everyone mark the broken lights on this map before they leave?|What does the speaker suggest first?|Mapping the broken lights|Buying new lights immediately|Calling the police|'mark the broken lights on this map'.
            Q|I'd also suggest a group chat for the street, so we can warn each other if anything happens.|What extra idea is suggested?|A group chat for residents|Hiring a guard|Closing the road|'a group chat for the street'.
            D|I've personally noticed that several street lights are broken.
            W|Write a short message to your neighbours inviting them to a meeting about a local problem. Describe the problem and suggest a time.|Dear neighbours, there's been growing concern about speeding cars on our road, especially near the school. Last week, a child was nearly hit. I'd like to invite you to a short meeting on Sunday at six in the community hall to discuss what we can do, such as asking the council for speed bumps. I hope to see you there.|45
            """),
        A2Situation("insurance-renewal", "Renewing car insurance", "Compare quotes and negotiate a better price",
            listOf("My renewal quote has gone up by… | Raising the issue", "I haven't made any claims this year. | Giving a reason",
                "I've had a cheaper quote from… | Using competition", "Could you match that? | Negotiating", "What does the policy cover exactly? | Checking cover", "I'd like to go ahead with that. | Agreeing"),
            """
                Customer: Hello, my renewal quote has gone up by thirty per cent, and I haven't made any claims this year.
                Agent: Prices have risen across the market, I'm afraid.
                Customer: I understand, but I've had a cheaper quote from another company for the same cover. Could you match that?
                Agent: Let me see. As you've been with us for five years, I can reduce it by fifteen per cent.
                Customer: That's still more than the other quote. What does the policy cover exactly? Does it include roadside assistance?
                Agent: Yes, and a replacement car if yours is being repaired.
                Customer: The other quote doesn't include those. In that case, I'd like to go ahead with yours.
            """,
            "Renewal quotes often increase automatically. Compare quotes, point out your loyalty and claim history, and check what each policy actually covers — the cheapest isn't always the best value.", """
            M|Your renewal price has risen. What should you do first?|Compare quotes from other companies.|Pay immediately.|Cancel your insurance.|Compare first.
            M|Which reason supports a lower price?|I haven't made a claim in five years.|I don't like paying.|My friend pays less.|A good record matters.
            M|Why check what the policy covers?|Cheaper policies may include less.|It's not important.|To make the call longer.|Value, not just price.
            F|My renewal quote has gone ___ by twenty per cent.|up|'go up' = increase.
            F|Could you ___ that price?|match|Negotiating.
            F|I'd like to go ___ with the renewal.|ahead|'go ahead' = proceed.
            X|I didn't make any claim since five years.|I haven't made any claims for five years.|Present perfect with 'for'.
            A|What does the policy cover exactly?
            T|Make the request more persuasive.|Make it cheaper.|I've been a loyal customer for five years with no claims; could you offer a better price?;Another company has quoted less for the same cover; could you match it?|Give reasons.
            O|Put the call in order.|Explain the price increase.;Mention your record and other quotes.;Ask what the policy includes.;Decide whether to renew.|Issue, reasons, check, decide.
            Q|If you pay the whole year now rather than monthly, it's another five per cent cheaper, because there's no interest charge.|How can the customer save more?|By paying for the whole year at once|By adding another driver|By choosing less cover|'If you pay the whole year now… another five per cent cheaper'.
            Q|Just a reminder: if you don't renew, your cover ends at midnight on the thirtieth. You can't drive without insurance.|What does the agent remind the customer?|The cover ends at midnight on the thirtieth.|The price will rise tomorrow.|The car must be inspected.|'your cover ends at midnight on the thirtieth.'
            D|I've had a cheaper quote from another company.
            W|Write an email to your insurer asking them to review your renewal price. Mention your record, a competing quote and your question about cover.|Dear Sir or Madam, I've received my renewal quote, which has increased by 25 per cent. I've been a customer for four years and haven't made any claims. I've received a quote from another company that is 4,000 rupees cheaper for similar cover. Could you review your price? Please also confirm whether roadside assistance is included.|45
            """),
    )
}
