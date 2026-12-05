package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 41–50: health and care. */
internal object B1Situations5 {
    val all = listOf(
        A2Situation("long-term-problem", "Explaining a long-term health problem", "Describe how a problem has developed over time",
            listOf("I've been having trouble sleeping for about three months. | Describing duration", "It started after… | Explaining the beginning",
                "It's been getting worse recently. | Describing change", "It's affecting my work. | Explaining the effect",
                "I've tried… but it didn't help. | Saying what you've tried", "What do you think could be causing it? | Asking about the cause"),
            """
                Patient: I've been having back pain for about three months.
                Doctor: When did it start?
                Patient: It started after I began working from home. I sit at the kitchen table all day.
                Doctor: Has it changed?
                Patient: It's been getting worse recently. Now it hurts when I wake up too. It's affecting my work.
                Doctor: Have you tried anything for it?
                Patient: I've tried painkillers, but they only help for a few hours. What do you think could be causing it?
                Doctor: Probably your posture. I'll refer you to a physiotherapist.
            """,
            "Doctors need to know how long you've had a problem, how it started, whether it's changing and what you've already tried. The present perfect continuous is very useful here.", """
            M|Which sentence gives the duration clearly?|I've been having headaches for about three months.|I have headaches.|Headaches are bad.|Say how long.
            M|Which sentence describes a change?|It's been getting worse recently.|It's a problem.|It hurts.|'getting worse' shows change.
            M|Which question asks about the cause?|What do you think could be causing it?|Will I die?|Is it serious? Tell me now.|Ask politely about the cause.
            F|I've been ___ trouble sleeping for months.|having|Present perfect continuous.
            F|It's been getting ___ recently.|worse|Comparative of bad.
            F|I've tried painkillers, but they didn't ___.|help;work|Say what didn't work.
            X|I have back pain since three months.|I have had back pain for three months.|Present perfect + 'for' + period.
            A|It started after I began working from home, and it's been getting worse.
            T|Give the doctor more useful information.|My knee hurts.|My knee has been hurting for two weeks, especially when I climb stairs.;I've had pain in my knee since I started running, and it's getting worse.|Add when, how long and what makes it worse.
            O|Put the description in order.|I've had trouble sleeping for two months.;It started when I changed jobs.;Now I wake up at three every night.;I've tried herbal tea, but it hasn't helped.|Duration, start, current situation, what you've tried.
            Q|Your tests are normal, which is good news. I think the headaches are caused by stress and too much screen time. Try taking a break every hour, and come back in a month if nothing changes.|What does the doctor think is causing the headaches?|Stress and too much screen time|A serious illness|Bad food|'caused by stress and too much screen time'.
            Q|I'd like you to keep a diary for two weeks. Write down when the pain starts, how long it lasts and what you were doing.|What does the doctor ask the patient to do?|Keep a diary about the pain|Stop working|Take more medicine|'I'd like you to keep a diary for two weeks.'
            D|I've been having back pain for about three months.
            W|Write what you would say to a doctor about a problem you've had for a while: how long, how it started, how it's changed and what you've tried.|I've been having headaches for about two months. They started when I got a new job with long hours at the computer. Recently they've been getting worse. I've tried painkillers, but they only help for a short time.|32
            """),
        A2Situation("side-effects", "Asking about medicine and side effects", "Understand how to take medicine safely",
            listOf("How often should I take it? | Asking about dosage", "Should I take it before or after meals? | Asking about timing",
                "Are there any side effects? | Asking about risks", "Can I take it with my other medicine? | Checking interactions",
                "What should I do if I forget a dose? | Asking about mistakes", "Is it safe to drive while I'm taking it? | Asking about daily life"),
            """
                Patient: How often should I take these tablets?
                Pharmacist: One tablet twice a day, in the morning and evening.
                Patient: Should I take them before or after meals?
                Pharmacist: After meals, otherwise they might upset your stomach.
                Patient: Are there any side effects?
                Pharmacist: Some people feel sleepy, so be careful about driving for the first few days.
                Patient: What should I do if I forget a dose?
                Pharmacist: Take it when you remember, but never take two tablets at once.
            """,
            "Before taking new medicine, ask how much, how often, when, what side effects there might be and whether it's safe with your other medicines.", """
            M|Which question asks about risks?|Are there any side effects?|Is it expensive?|What colour is it?|Side effects are unwanted effects.
            M|You already take blood pressure tablets. You ask:|Can I take it with my blood pressure medicine?|Is it strong?|Do I need it?|Check if medicines can be mixed.
            M|You might forget a tablet. You ask:|What should I do if I forget a dose?|Will I die?|Can I stop?|Ask what to do in that case.
            F|Should I take it before ___ after meals?|or|A choice question.
            F|Some people feel sleepy, so be careful ___ driving.|about;when|'careful about + -ing'.
            F|Never take two tablets at ___.|once|'at once' = at the same time.
            X|How many often should I take it?|How often should I take it?|'How often' asks about frequency.
            A|Is it safe to drive while I'm taking this medicine?
            T|Make this question clearer.|Food?|Should I take the medicine with food or on an empty stomach?;Do I need to eat before I take it?|Ask a full question.
            O|Put the conversation in order.|How should I take these?;One tablet three times a day.;Before or after food?;After food, with a glass of water.|Question, answer, question, answer.
            Q|This cream may make your skin a little red at first. That's normal. But if you get a rash or swelling, stop using it and see a doctor.|When should the patient stop using the cream?|If there is a rash or swelling|If the skin is a little red|After one day|'if you get a rash or swelling, stop using it'.
            Q|Don't stop taking the antibiotics when you feel better. Finish all of them, otherwise the infection could come back.|Why must the patient finish all the antibiotics?|Otherwise the infection could come back.|They are expensive.|The doctor will check.|'otherwise the infection could come back'.
            D|Should I take these tablets before or after meals?
            W|Write four questions you would ask a pharmacist about new medicine.|How often should I take it? Should I take it before or after meals? Are there any side effects? Can I take it with my other medicine?|20
            """),
        A2Situation("test-results", "Getting test results", "Understand results and next steps",
            listOf("I'm calling about my blood test results. | Starting the call", "Is everything normal? | Asking about the results",
                "What does that mean exactly? | Asking for an explanation", "Is it anything serious? | Asking about risk",
                "Do I need any more tests? | Asking about next steps", "Should I change anything in my diet? | Asking for advice"),
            """
                Patient: Hello, I'm calling about my blood test results.
                Doctor: Yes, they've just come back. Most things are normal, but your vitamin D level is quite low.
                Patient: What does that mean exactly?
                Doctor: It's very common, especially for people who work indoors. It can make you feel tired.
                Patient: Is it anything serious?
                Doctor: No, it's easy to treat. I'll prescribe vitamin D tablets for three months.
                Patient: Should I change anything in my lifestyle?
                Doctor: Try to spend twenty minutes outside in the sun every day. We'll test you again in three months.
            """,
            "If you don't understand medical words, it's fine to ask 'What does that mean exactly?'. Ask whether more tests are needed and what you can do yourself.", """
            M|The doctor uses a word you don't understand. You say:|What does that mean exactly?|OK, fine.|I'm not interested.|Ask for an explanation.
            M|Which question asks about next steps?|Do I need any more tests?|Why me?|Was it expensive?|Ask what happens next.
            M|Which question asks for advice?|Should I change anything in my diet?|Can I eat everything?|Is food bad?|Ask what you can do yourself.
            F|I'm calling ___ my test results.|about|'calling about…'
            F|Is it anything ___?|serious|'anything serious'.
            F|Your vitamin D level is quite ___.|low|Opposite of high.
            X|Do I need to do any more test?|Do I need to do any more tests?|'any more' + plural noun.
            A|Is it anything serious, or is it easy to treat?
            T|Make this question more polite.|Tell me my results.|Could you tell me my test results, please?;I'm calling to ask about my test results.|Use 'Could you…?' or say why you're calling.
            O|Put the call in order.|I'm calling about my test results.;They're mostly normal.;Mostly? Is there a problem?;Your cholesterol is a little high.|Purpose, result, question, detail.
            Q|Your results are all normal. There's no need for another appointment unless you start feeling unwell again.|When does the patient need another appointment?|Only if he feels unwell again|Next week|In a month|'unless you start feeling unwell again'.
            Q|Your sugar level is slightly high, but it's not diabetes. If you exercise regularly and eat less sugar, it should come down. We'll test it again in six months.|What does the doctor recommend?|More exercise and less sugar|Medicine immediately|A special operation|'If you exercise regularly and eat less sugar, it should come down.'
            D|Is it anything serious, or is it easy to treat?
            W|Write a short message to a family member explaining your test results and what the doctor told you to do.|Hi Mum, I got my test results today. Everything is normal except my vitamin D, which is a bit low. The doctor says it's not serious. I have to take tablets for three months and spend more time in the sun.|34
            """),
        A2Situation("physiotherapy", "At a physiotherapy session", "Follow exercise instructions and describe pain",
            listOf("It hurts when I lift my arm above my head. | Describing pain", "On a scale of one to ten, it's about a six. | Rating pain",
                "Should I feel any pain during the exercises? | Asking about normal feelings", "How many times should I do this? | Asking about repetitions",
                "Is it OK to keep going to the gym? | Asking about activities", "When will I start to feel better? | Asking about recovery"),
            """
                Physio: Can you show me where it hurts?
                Patient: Here, in my shoulder. It hurts when I lift my arm above my head.
                Physio: On a scale of one to ten, how bad is the pain?
                Patient: About a six, and it's worse in the morning.
                Physio: OK. I'll show you three exercises. Do each one ten times, twice a day.
                Patient: Should I feel any pain during the exercises?
                Physio: A little discomfort is normal, but if it's sharp pain, stop.
                Patient: When will I start to feel better?
                Physio: Most people notice a difference in two or three weeks if they do the exercises regularly.
            """,
            "Physiotherapists ask you to rate pain on a scale. Be honest, describe when it hurts and ask how often to do each exercise. Doing exercises regularly at home makes the biggest difference.", """
            M|Which sentence describes pain clearly?|It hurts when I bend my knee.|It's bad.|Pain, pain.|Say when it hurts.
            M|The physio asks how bad the pain is. You answer:|On a scale of one to ten, it's about a five.|Very, very bad.|I don't know.|Use the scale.
            M|Which question asks about repetitions?|How many times should I do this exercise?|Is it easy?|Can I stop?|Ask how many times.
            F|It hurts ___ I lift my arm.|when|'hurts when…'
            F|On a ___ of one to ten, it's about a six.|scale|'on a scale of…'
            F|A little ___ is normal.|discomfort|'discomfort' = mild pain.
            X|It is hurting me when I am lifting my arm.|It hurts when I lift my arm.|Use present simple for repeated situations.
            A|On a scale of one to ten, the pain is about a six.
            T|Describe the pain more precisely.|My back is bad.|My lower back hurts when I sit for a long time.;I get a sharp pain in my back when I bend down.|Say where and when it hurts.
            O|Put the conversation in order.|Where does it hurt?;Here, in my knee.;When does it hurt most?;When I walk down stairs.|Question, answer, question, answer.
            Q|Before each exercise, warm up for five minutes. Then hold each stretch for thirty seconds, and don't bounce.|How long should each stretch be held?|Thirty seconds|Five minutes|Ten seconds|'hold each stretch for thirty seconds'.
            Q|You can swim, but avoid tennis and cricket for at least a month, because they put a lot of pressure on your shoulder.|Which sport is allowed?|Swimming|Tennis|Cricket|'You can swim, but avoid tennis and cricket'.
            D|It hurts when I lift my arm above my head.
            W|Write a short note about your exercise plan from the physiotherapist: what to do, how often and what to avoid.|I need to do three shoulder exercises twice a day, ten times each. A little discomfort is normal, but I must stop if I feel sharp pain. I shouldn't play tennis for a month.|28
            """),
        A2Situation("counsellor", "Talking to a counsellor", "Talk about stress and find ways to cope",
            listOf("I've been feeling really stressed lately. | Starting the conversation", "I find it hard to switch off after work. | Describing a difficulty",
                "It's affecting my sleep and my relationships. | Explaining the effect", "I'm not sure where to start. | Showing uncertainty",
                "That's a helpful way to look at it. | Responding to advice", "Could we talk about this again next week? | Planning to continue"),
            """
                Counsellor: What would you like to talk about today?
                Client: I've been feeling really stressed lately. I find it hard to switch off after work.
                Counsellor: How is it affecting you?
                Client: I'm sleeping badly, and I get angry with my family about small things.
                Counsellor: That sounds difficult. What helps you relax, even a little?
                Client: Walking, I suppose. But I never have time.
                Counsellor: Could you try a ten-minute walk after work, before you go home? It can help you separate work from home.
                Client: That's a helpful way to look at it. I'll try.
            """,
            "In counselling, there are no wrong answers. Describe how you feel and how it affects your life. It's fine to say 'I'm not sure'.", """
            M|How could you start talking about stress?|I've been feeling really stressed lately.|Everything is terrible.|Nothing.|Describe your feelings simply.
            M|Which sentence explains an effect?|It's affecting my sleep and my relationships.|I'm stressed.|Work is work.|Say how it affects your life.
            M|The counsellor makes a useful suggestion. You say:|That's a helpful way to look at it.|That won't work.|Whatever.|Show you're open to ideas.
            F|I find it hard to switch ___ after work.|off|'switch off' = stop thinking about work.
            F|It's ___ my sleep.|affecting|'affect' = have an effect on.
            F|I'm not sure ___ to start.|where|'where to start'.
            X|I am feeling stressed since many months.|I have been feeling stressed for many months.|Present perfect continuous + 'for'.
            A|I find it hard to switch off after work, and it's affecting my sleep.
            T|Describe the feeling more clearly.|I'm not OK.|I've been feeling anxious and tired for the past few weeks.;I've been worried about work, and I can't sleep well.|Say how you feel and for how long.
            O|Put the conversation in order.|What's been happening?;I've been very stressed about exams.;How is it affecting you?;I can't concentrate or sleep.|Question, answer, question, answer.
            Q|It sounds like you're trying to do everything perfectly. What would happen if you did some things just well enough?|What does the counsellor suggest?|Not trying to be perfect in everything|Working harder|Changing jobs|'What would happen if you did some things just well enough?'
            Q|Writing down three good things that happened each day can help you notice the positive parts of your life. Try it for two weeks.|What does the counsellor suggest writing?|Three good things each day|A list of problems|A letter to the boss|'Writing down three good things that happened each day'.
            D|I've been feeling really stressed lately.
            W|Write a few sentences you could say to a counsellor about a problem: how you feel, how long and how it affects you.|I've been feeling very stressed since I started my new job three months ago. I find it hard to switch off in the evenings, and I'm sleeping badly. It's also making me impatient with my family.|30
            """),
        A2Situation("specialist-referral", "Being referred to a specialist", "Understand referrals and insurance",
            listOf("Do I need a referral to see a specialist? | Asking about the process", "How long is the waiting list? | Asking about time",
                "Will my insurance cover the appointment? | Asking about payment", "Is there a doctor who speaks Tamil? | Asking for language help",
                "What should I bring to the appointment? | Asking about preparation", "Can I choose the hospital? | Asking about choice"),
            """
                Patient: Do I need a referral to see a skin specialist?
                Receptionist: Yes, your doctor needs to send us a letter first.
                Patient: She sent it last week. How long is the waiting list?
                Receptionist: About three weeks. I can offer you the twelfth at ten.
                Patient: Will my insurance cover the appointment?
                Receptionist: Most insurance plans do. Please bring your insurance card, your doctor's letter and a list of any medicines you take.
                Patient: Thank you. The twelfth is fine.
            """,
            "When you're sent to a specialist, ask about waiting times, what your insurance covers and what to bring. Write the date, time and place down immediately.", """
            M|Which question asks about the process?|Do I need a referral to see a specialist?|Is the specialist nice?|Why is it so far?|A referral is a letter from your doctor.
            M|Which question asks about money?|Will my insurance cover the appointment?|Do you like money?|Can I have it free?|Ask about insurance.
            M|Which question helps you prepare?|What should I bring to the appointment?|What time do you close?|Where's the café?|Ask what to bring.
            F|Do I need a ___ to see a specialist?|referral|A letter from your doctor.
            F|How long is the waiting ___?|list|'waiting list'.
            F|Will my insurance ___ the appointment?|cover;pay for|'cover' = pay for.
            X|Can I to choose the hospital?|Can I choose the hospital?|No 'to' after 'can'.
            A|Will my insurance cover the cost of the appointment?
            T|Make this question polite and complete.|When appointment?|When is the earliest appointment available?;Could you tell me when the next appointment is?|Use a full question.
            O|Put the conversation in order.|I've been referred to a heart specialist.;Do you have your doctor's letter?;Yes, here it is.;Thank you. The earliest appointment is next Monday.|Situation, question, answer, appointment.
            Q|If you can't come, please cancel at least forty-eight hours before. Otherwise, you may be charged for the appointment.|When must patients cancel to avoid a charge?|At least forty-eight hours before|The same day|One week before|'please cancel at least forty-eight hours before'.
            Q|The specialist would like you not to eat anything for eight hours before the appointment, because she wants to do a blood test.|Why shouldn't the patient eat before the appointment?|There will be a blood test.|The appointment is long.|The hospital has no café.|'because she wants to do a blood test'.
            D|How long is the waiting list for a specialist?
            W|Write a short email to a hospital asking for an appointment with a specialist. Mention your referral and ask two questions.|Dear Sir or Madam, my doctor has referred me to a skin specialist, and she sent the letter last week. Could you tell me when the next appointment is available? Will my insurance cover the cost? Thank you, Ravi Kumar|34
            """),
        A2Situation("elderly-parent", "Helping an elderly parent at the hospital", "Ask questions for someone else and understand care instructions",
            listOf("I'm her son. Could you explain what's happening? | Introducing yourself", "My mother finds it hard to hear, so could you speak slowly? | Asking for help",
                "What does she need to do after she goes home? | Asking about care", "How often should she take her medicine? | Checking instructions",
                "Who should we call if she gets worse? | Asking about emergencies", "Could you write it all down for us? | Asking for written instructions"),
            """
                Son: Excuse me, I'm Mrs Pillai's son. Could you explain what's happening?
                Nurse: Of course. Your mother had a small fall and hurt her hip, but nothing is broken.
                Son: That's a relief. My mother finds it hard to hear, so could you speak slowly when you talk to her?
                Nurse: Certainly.
                Son: What does she need to do after she goes home?
                Nurse: Rest for a week and use a walking stick. Someone should stay with her for the first few days.
                Son: Who should we call if she gets worse?
                Nurse: Call this number, or come straight back to the emergency department.
                Son: Could you write it all down for us, please?
            """,
            "When you help a family member, introduce yourself, ask clear questions and repeat the instructions back to check you've understood. Ask for everything in writing.", """
            M|How should you introduce yourself to the nurse?|I'm Mrs Pillai's son. Could you explain what's happening?|Who are you?|Tell me everything.|Say who you are and what you need.
            M|Your father can't hear well. You ask:|My father finds it hard to hear, so could you speak slowly?|Shout, please.|He's deaf, so don't talk to him.|Explain and ask politely.
            M|Which question is about emergencies?|Who should we call if she gets worse?|When can we go?|Where's the car park?|Ask what to do if there's a problem.
            F|My mother finds it hard ___ hear.|to|'find it hard to + verb'.
            F|Someone should ___ with her for the first few days.|stay|'stay with someone'.
            F|Could you write it all ___ for us?|down|'write down'.
            X|What she needs to do after she goes home?|What does she need to do after she goes home?|Question: What does she need…?
            A|Who should we call if my mother's condition gets worse?
            T|Make this request more polite.|Explain.|Could you explain what's happening, please?;Would you mind explaining what's happening?|Use 'Could you…?' or 'Would you mind…?'.
            O|Put the conversation in order.|I'm Mr Das's daughter.;Hello. Your father is resting now.;What happened exactly?;He felt dizzy and fell, but he's OK.|Introduction, response, question, answer.
            Q|She can go home tomorrow, but she shouldn't climb stairs for two weeks. Can she sleep on the ground floor?|What should the patient avoid?|Climbing stairs|Eating sugar|Watching TV|'she shouldn't climb stairs for two weeks'.
            Q|A nurse will visit your home every Monday and Thursday to check her blood pressure and change the bandage.|How often will the nurse visit?|Twice a week|Every day|Once a month|'every Monday and Thursday'.
            D|Could you write the instructions down for us, please?
            W|Write a short message to your brother explaining what the nurse said about your mother's care at home.|Hi Arjun, Mum is OK. She hurt her hip, but nothing is broken. She can come home tomorrow. She needs to rest for a week and use a walking stick, and someone should stay with her for a few days. Can you come on Saturday?|38
            """),
        A2Situation("nutritionist", "Seeing a nutritionist", "Talk about eating habits and agree on realistic changes",
            listOf("I'd like to eat more healthily, but I don't know where to start. | Explaining your goal", "I usually skip breakfast because I'm in a hurry. | Describing habits",
                "I eat a lot of snacks in the evening. | Being honest", "Is it OK to have sweets sometimes? | Asking about limits",
                "That sounds realistic. | Agreeing to a plan", "Could you suggest some quick healthy breakfasts? | Asking for ideas"),
            """
                Nutritionist: What would you like to achieve?
                Client: I'd like to eat more healthily and have more energy, but I don't know where to start.
                Nutritionist: Tell me about a normal day.
                Client: I usually skip breakfast because I'm in a hurry. At lunch I eat at my desk, and in the evening I eat a lot of snacks in front of the TV.
                Nutritionist: Let's start with breakfast. If you eat something in the morning, you'll be less hungry in the evening.
                Client: Could you suggest some quick healthy breakfasts?
                Nutritionist: Poha, fruit with yoghurt or an egg sandwich — all take less than ten minutes.
                Client: That sounds realistic.
            """,
            "Lasting changes are small and realistic. Be honest about your habits, ask for practical ideas and agree on one or two changes at a time.", """
            M|Which sentence explains your goal?|I'd like to eat more healthily and have more energy.|Food is bad.|I want to be perfect.|State a clear goal.
            M|Which sentence honestly describes a habit?|I usually skip breakfast because I'm in a hurry.|I eat perfectly.|Food, sometimes.|Be honest so you get useful advice.
            M|The plan sounds possible for you. You say:|That sounds realistic. I'll try it.|That's impossible.|Whatever.|'realistic' = possible to do.
            F|I usually ___ breakfast because I'm in a hurry.|skip;miss|'skip' = not do.
            F|Could you ___ some quick healthy breakfasts?|suggest;recommend|Ask for ideas.
            F|Is it OK to have sweets ___?|sometimes;occasionally|Asking about limits.
            X|I am eating a lot of snacks every evening.|I eat a lot of snacks every evening.|Use present simple for habits.
            A|I'd like to eat more healthily, but I don't know where to start.
            T|Describe your habit more honestly and clearly.|I eat OK.|I eat a lot of fried food and very few vegetables.;I often eat fast food for lunch because I'm busy.|Describe what you really eat.
            O|Put the conversation in order.|What do you usually eat for lunch?;Usually fast food from the canteen.;Could you bring food from home sometimes?;Yes, I could try that twice a week.|Question, answer, suggestion, agreement.
            Q|Don't try to change everything at once. This week, just add one portion of vegetables to your lunch. Next week, we'll look at snacks.|What should the client change this week?|Add one portion of vegetables to lunch|Stop eating snacks|Eat only fruit|'This week, just add one portion of vegetables to your lunch.'
            Q|Instead of crisps in the evening, try roasted chana or a handful of nuts. They'll keep you full for longer.|What does the nutritionist suggest instead of crisps?|Roasted chana or nuts|Biscuits|Nothing|'try roasted chana or a handful of nuts'.
            D|I usually skip breakfast because I'm in a hurry.
            W|Write a short plan with two realistic changes to your eating habits and why.|First, I'm going to eat breakfast every day, because I get too hungry in the evening. Second, I'll bring lunch from home three times a week, so I eat more vegetables and less fried food.|29
            """),
        A2Situation("optician", "At the optician's", "Describe eyesight problems and choose glasses",
            listOf("I've been having trouble reading small print. | Describing the problem", "My eyes get tired when I use the computer. | Explaining symptoms",
                "Do I need glasses for distance or for reading? | Asking about the result", "What's the difference between these lenses? | Comparing options",
                "How long will it take to get my glasses? | Asking about time", "Do you have anything a bit cheaper? | Asking about price"),
            """
                Customer: I've been having trouble reading small print, and my eyes get tired when I use the computer.
                Optician: Let's do a test… Your distance vision is fine, but you need glasses for reading and computer work.
                Customer: What's the difference between these two lenses?
                Optician: This one has a blue-light filter, which can reduce eye strain from screens. It costs a bit more.
                Customer: Do you have anything a bit cheaper?
                Optician: These frames are on offer this week.
                Customer: How long will it take to get my glasses?
                Optician: About five days.
            """,
            "When you buy glasses, describe exactly when you have problems: reading, driving, using a computer. Ask the optician to explain different lenses and prices before you decide.", """
            M|Which sentence describes the problem clearly?|I've been having trouble reading small print.|My eyes are bad.|I can't see.|Say what is difficult.
            M|Which question compares options?|What's the difference between these lenses?|Which is the best?|Is it nice?|Ask about differences.
            M|The price is too high. You ask:|Do you have anything a bit cheaper?|Why is it so expensive?|I won't pay that.|Ask politely for cheaper options.
            F|My eyes get ___ when I use the computer.|tired|'get tired'.
            F|Do I need glasses for distance or for ___?|reading|Two types of glasses.
            F|This lens can reduce eye ___ from screens.|strain|'eye strain' = tired eyes.
            X|I have trouble to read small print.|I have trouble reading small print.|'have trouble + -ing'.
            A|My eyes get tired when I use the computer for a long time.
            T|Give more information about the problem.|I can't see well.|I can't read road signs clearly when I'm driving at night.;I find it hard to read small print on my phone.|Say when and what you can't see.
            O|Put the conversation in order.|I'd like an eye test, please.;Have you had problems with your eyes?;Yes, I get headaches when I read.;Let's check your eyes now.|Request, question, problem, action.
            Q|Your eyes are healthy, but your prescription has changed a little since your last test. I recommend new lenses, but you can keep your frames.|What does the optician recommend?|New lenses in the same frames|New frames and lenses|No change|'I recommend new lenses, but you can keep your frames.'
            Q|For computer work, try the twenty-twenty-twenty rule: every twenty minutes, look at something twenty feet away for twenty seconds.|What is the rule for?|Reducing eye strain from computer work|Choosing glasses|Reading faster|'For computer work, try the twenty-twenty-twenty rule'.
            D|I've been having trouble reading small print recently.
            W|Write what you would say to an optician about your eye problems: what is difficult, when and what you need.|I've been having trouble reading small print on my phone, and my eyes get tired after an hour at the computer. I think I might need glasses for reading and computer work.|27
            """),
        A2Situation("emergency-room", "At the emergency department", "Give quick, clear information in an emergency",
            listOf("My friend has hurt her head. | Explaining the emergency", "She fell off her bike about half an hour ago. | Saying what happened",
                "She's awake, but she seems confused. | Describing her condition", "She's diabetic. | Giving important medical information",
                "How long will we have to wait? | Asking about waiting", "Can I stay with her? | Asking to stay"),
            """
                Visitor: Excuse me, my friend has hurt her head. She fell off her bike about half an hour ago.
                Nurse: Is she awake?
                Visitor: Yes, but she seems confused, and she's been sick once.
                Nurse: Does she have any medical conditions?
                Visitor: Yes, she's diabetic.
                Nurse: Thank you. That's important. We'll see her as soon as possible. Please fill in this form.
                Visitor: How long will we have to wait?
                Nurse: Head injuries are a priority, so not long. You can stay with her.
            """,
            "In an emergency, give the most important facts first: what happened, when, how the person is now and any medical conditions or allergies. Short, clear sentences are best.", """
            M|What should you say first?|My friend has hurt her head. She fell off her bike.|Hello, how are you today?|I'm very worried.|Give the key facts immediately.
            M|Which information is most important for the nurse?|She's diabetic and she's been sick once.|She likes cycling.|She's my best friend.|Medical facts help the nurse.
            M|You want to stay with your friend. You ask:|Can I stay with her?|Where can I sleep?|Is there a café?|Ask permission.
            F|She fell ___ her bike about half an hour ago.|off|'fall off a bike'.
            F|She's awake, but she ___ confused.|seems;looks;is|'seem' = appear.
            F|How long will we have to ___?|wait|Asking about waiting time.
            X|She was falling off her bike half hour ago.|She fell off her bike half an hour ago.|Past simple for a completed action; 'half an hour'.
            A|She fell off her bike about half an hour ago, and she seems confused.
            T|Give the information more clearly.|Friend, bike, head, help!|My friend fell off her bike and hit her head. Please help.;My friend has a head injury after a bike accident.|Use a short, clear sentence.
            O|Put the conversation in order.|My father has chest pain.;When did it start?;About twenty minutes ago.;We'll see him immediately.|Problem, question, answer, action.
            Q|Patients are seen in order of how serious their condition is, not in order of arrival. Someone who arrived after you may be seen first.|How are patients seen?|In order of how serious their condition is|In order of arrival|By age|'in order of how serious their condition is'.
            Q|Please don't give him anything to eat or drink until the doctor has seen him, in case he needs an operation.|Why shouldn't the patient eat or drink?|He might need an operation.|The food is bad.|It's against the rules.|'in case he needs an operation'.
            D|She fell off her bike about half an hour ago.
            W|Write three short sentences you would say at an emergency department about someone who is hurt.|My brother cut his hand badly with a knife ten minutes ago. It's still bleeding a lot. He's allergic to penicillin.|17
            """),
    )
}
