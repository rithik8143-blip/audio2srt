package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 31–40: health, safety and emergencies. */
internal object A2Situations4 {
    val all = listOf(
        A2Situation("doctor-appointment", "Making a doctor's appointment", "Book, change or cancel an appointment by phone",
            listOf("I'd like to make an appointment with Dr Rao. | Booking", "Is there anything earlier? | Asking for an earlier time",
                "It's quite urgent. | Explaining urgency", "I need to change my appointment. | Changing", "I'm afraid I have to cancel. | Cancelling",
                "Should I bring anything? | Asking what to bring"),
            """
                Receptionist: Good morning, City Clinic.
                Patient: Good morning. I'd like to make an appointment with Dr Rao, please.
                Receptionist: The first available time is Thursday at four.
                Patient: Is there anything earlier? It's quite urgent. I've had a high fever for three days.
                Receptionist: Let me see... I can fit you in today at twelve thirty.
                Patient: That's perfect. Should I bring anything?
                Receptionist: Just your old prescriptions, if you have any.
            """,
            "If it's urgent, say so and give the reason. 'Is there anything earlier?' is a natural way to ask for a sooner time.", """
            M|You need to see the doctor soon. You say:|It's quite urgent. Is there anything earlier?|Fast, fast doctor.|Today, now.|Explain and ask for an earlier time.
            M|You can't come to your appointment. You say:|I'm afraid I have to cancel my appointment on Friday.|Friday no.|I don't come.|I'm afraid I have to cancel...
            M|You want to know what to take. You ask:|Should I bring anything?|Bring what?|Anything you want?|Should I bring...?
            F|I'd like to ___ an appointment with Dr Shah.|make;book|make/book an appointment.
            F|I've ___ a cough for a week.|had|have had for + period.
            F|Can you ___ me in today?|fit|fit someone in = find time for them.
            X|I want to take appointment for doctor.|I'd like to make an appointment with the doctor.;I want to make an appointment with the doctor.;I'd like to book an appointment with the doctor.|make/book an appointment with someone.
            A|Is there anything earlier this week?
            T|Change to a polite request with 'I'd like to'.|I want to change my appointment.|I'd like to change my appointment.|I'd like to... is polite.
            O|Put the call in order.|Good morning, Green Clinic.;Hello. I'd like an appointment with Dr Mehta.;She's free tomorrow at ten.;Ten is fine, thank you.|Greeting, request, offer, accept.
            Q|Dr Kumar is on holiday this week. Dr Patel can see you on Wednesday at eleven, or you can wait until Monday for Dr Kumar.|Why can't the patient see Dr Kumar this week?|He is on holiday.|He is ill.|He is too busy.|'Dr Kumar is on holiday this week.'
            Q|Please arrive fifteen minutes early to fill in a form. It's your first visit, right?|Why should the patient arrive early?|To fill in a form|To see the nurse|To pay|'to fill in a form'.
            D|I'd like to make an appointment with Dr Rao.
            W|Write a message to a clinic to change your appointment. Give the old time and ask for a new one.|Hello, I have an appointment with Dr Rao on Tuesday at 10 am, but I need to change it. Is there anything on Wednesday or Thursday? Thank you.|22
            """),
        A2Situation("symptoms", "Describing symptoms", "Explain how you feel, since when and what makes it worse",
            listOf("I've had a headache since yesterday. | Saying how long", "My throat hurts when I swallow. | Saying when it hurts",
                "I feel dizzy and tired. | General feelings", "I've been coughing a lot at night. | Repeated symptoms",
                "It gets worse in the evening. | What makes it worse", "I'm allergic to penicillin. | Allergies"),
            """
                Doctor: What seems to be the problem?
                Patient: I've had a sore throat since Monday, and it hurts when I swallow.
                Doctor: Any fever?
                Patient: Yes, a little, especially in the evening. And I've been coughing a lot at night.
                Doctor: Are you allergic to any medicine?
                Patient: Yes, I'm allergic to penicillin.
                Doctor: OK, thank you. Let me look at your throat.
            """,
            "Doctors need three things: what hurts, since when, and what makes it better or worse. Use 'since' with a point in time and 'for' with a period.", """
            M|You explain how long you've been ill. You say:|I've had a fever for two days.|I have fever since two days.|Two days fever I am.|have had + for + period.
            M|The doctor asks about allergies. You say:|I'm allergic to penicillin.|Penicillin is my allergy medicine.|I like penicillin.|allergic to + thing.
            M|Your back hurts when you sit. You say:|My back hurts when I sit for a long time.|Back is sitting pain.|I sit, back.|hurts when + action.
            F|I've had a headache ___ yesterday morning.|since|since + point in time.
            F|My stomach ___ when I eat.|hurts|hurts = is painful.
            F|It gets ___ at night.|worse|gets worse = becomes more serious.
            X|I am having fever from Monday.|I've had a fever since Monday.;I have had a fever since Monday.|have had + since.
            A|My throat hurts when I swallow.
            T|Join with 'when'.|My knee hurts. I walk up the stairs.|My knee hurts when I walk up the stairs.|when joins the pain and the action.
            O|Put the conversation in order.|What's the problem?;I've had a bad cough for a week.;Do you have a fever?;No, but I feel very tired.|Question, symptom, question, answer.
            Q|I feel dizzy when I stand up quickly, and I've been very tired for about two weeks.|How long has the patient been tired?|About two weeks|Two days|Since yesterday|'for about two weeks'.
            Q|The pain started after I lifted a heavy box. It's worse in the morning and better after a hot shower.|When is the pain better?|After a hot shower|In the morning|After lifting boxes|'better after a hot shower'.
            D|I've had a bad cough since the weekend.
            W|Write three sentences to describe your symptoms to a doctor: what hurts, since when and when it's worse.|I've had a headache for three days. It's worse in the evening. I also feel tired and a bit dizzy.|18
            """),
        A2Situation("pharmacy", "At the pharmacy", "Ask for medicine, check doses and side effects",
            listOf("Do you have something for a cough? | Asking for medicine", "How often should I take it? | Asking about the dose",
                "Should I take it before or after food? | Asking about meals", "Is it OK for children? | Checking who can take it",
                "Are there any side effects? | Asking about side effects", "Can I get this without a prescription? | Asking about prescriptions"),
            """
                Customer: Hi. Do you have something for a dry cough?
                Pharmacist: Yes, this syrup is good. Take two spoons three times a day.
                Customer: Should I take it before or after food?
                Pharmacist: After food. It might make you a little sleepy, so don't drive.
                Customer: Is it OK for children? My son has a cough too.
                Pharmacist: Not this one. For children under twelve, use this other syrup.
            """,
            "Always check: how much, how often, before or after food, and any side effects. Repeat the instructions to be sure: 'So, two spoons, three times a day?'", """
            M|You want medicine for a cold. You ask:|Do you have something for a cold?|Cold medicine give.|I am cold.|Do you have something for...?
            M|You want to know how often to take it. You ask:|How often should I take it?|When it?|How many it?|How often = how many times.
            M|You want to check if it makes you sleepy. You ask:|Are there any side effects?|It is bad?|Sleep?|side effects = other effects of medicine.
            F|Take one tablet twice a day ___ food.|after;with;before|before/after/with food.
            F|Can I get this ___ a prescription?|without|without = not having.
            F|Is it OK ___ children?|for|OK for someone.
            X|How many times I should take it?|How many times should I take it?;How often should I take it?|Question order: should + I + verb.
            A|Should I take it before or after food?
            T|Check the instructions by repeating them.|Take two tablets every six hours.|So, two tablets every six hours?|Repeat to check: 'So...?'
            O|Put the conversation in order.|Do you have something for a headache?;Try these tablets.;How many should I take?;One every six hours.|Request, suggestion, question, answer.
            Q|You need a prescription for these antibiotics. But I can give you something for the pain until you see a doctor.|What can the pharmacist give without a prescription?|Something for the pain|Antibiotics|Nothing|'I can give you something for the pain'.
            Q|Take this cream twice a day for one week. If the rash doesn't go away, see a doctor.|What should the customer do if the rash stays?|See a doctor|Use more cream|Buy a new cream|'If the rash doesn't go away, see a doctor.'
            D|How often should I take it?
            W|Write three questions you'd ask a pharmacist about a new medicine.|How often should I take it? Should I take it before or after food? Are there any side effects?|14
            """),
        A2Situation("dentist", "At the dentist's", "Explain tooth problems and understand advice",
            listOf("One of my teeth hurts. | The problem", "It's this one at the back. | Showing where", "It's very sensitive to cold drinks. | Describing the pain",
                "Will it hurt? | Asking about pain", "Do I need to come back? | Asking about another visit", "How much will the treatment cost? | Asking the price"),
            """
                Dentist: What's the problem?
                Patient: One of my teeth hurts. It's this one at the back, on the left.
                Dentist: When does it hurt?
                Patient: When I drink something cold or eat sweets.
                Dentist: I see. You have a small hole. I'll need to fill it.
                Patient: Will it hurt?
                Dentist: Don't worry, I'll give you an injection first. You won't feel anything.
                Patient: Do I need to come back?
                Dentist: Yes, in six months for a check-up.
            """,
            "Show where the pain is and say when it hurts. If you're nervous, it's fine to ask 'Will it hurt?'", """
            M|You explain where the pain is. You say:|It's this one at the back, on the right.|Tooth there.|Pain mouth.|Show and describe the place.
            M|You're nervous about the treatment. You ask:|Will it hurt?|Pain is coming?|You hurt me?|Will it hurt? is natural.
            M|You want to know about the next visit. You ask:|Do I need to come back?|Again come?|Finish?|come back = return.
            F|My tooth is very ___ to cold water.|sensitive|sensitive = reacts strongly.
            F|It hurts ___ I eat sweets.|when;if;whenever|when + action.
            F|You need to come back ___ six months.|in|in + time = after that time.
            X|My tooth is paining.|My tooth hurts.;My tooth is hurting.;I have toothache.|Use 'hurt' or 'have toothache'.
            A|How much will the treatment cost?
            T|Change into a question about the price.|I want to know the cost of the treatment.|How much will the treatment cost?;How much does the treatment cost?|How much will/does...cost?
            O|Put the conversation in order.|What's the problem?;My tooth hurts when I drink cold water.;Let me have a look.;You need a small filling.|Question, problem, check, result.
            Q|Brush your teeth twice a day for two minutes, and don't eat sweets before bed.|How long should you brush your teeth?|Two minutes|Twice a day|Ten minutes|'for two minutes'.
            Q|The filling costs eight hundred rupees. If you need a crown later, that will be about five thousand.|How much is the filling?|800 rupees|5,000 rupees|500 rupees|'The filling costs eight hundred rupees.'
            D|One of my teeth hurts when I drink cold water.
            W|Write what you'd tell a dentist about your tooth: where it is, when it hurts and since when.|One of my teeth at the back on the left hurts. It hurts when I drink cold water. It started last week.|18
            """),
        A2Situation("hospital-visit", "Visiting someone in hospital", "Ask for directions, visiting rules and how someone is",
            listOf("I'm here to visit Mr Kumar. | Saying who you're visiting", "Which ward is he in? | Asking where", "What are the visiting hours? | Asking about rules",
                "How are you feeling today? | Talking to the patient", "Is there anything I can bring you? | Offering help", "Get well soon! | Leaving"),
            """
                Visitor: Hello, I'm here to visit Mrs Lakshmi Rao. She came in yesterday.
                Receptionist: She's in Ward 4, bed 12, on the second floor.
                Visitor: What are the visiting hours?
                Receptionist: Four to seven in the evening. Only two visitors at a time, please.
                ...
                Visitor: Hello, Aunty! How are you feeling today?
                Mrs Rao: Much better, thank you. The doctors are very good.
                Visitor: Is there anything I can bring you tomorrow?
                Mrs Rao: Maybe a book to read.
            """,
            "In a hospital, speak quietly and follow the visiting rules. With the patient, ask how they feel and offer practical help.", """
            M|You arrive at hospital reception. You say:|Hello, I'm here to visit Mr Kumar. Which ward is he in?|Kumar where?|I want Kumar.|Say who and ask where.
            M|You greet the patient. You ask:|How are you feeling today?|You are sick?|Why hospital?|Ask kindly how they feel.
            M|You want to help. You ask:|Is there anything I can bring you?|What you want, I bring?|You need?|Offer help politely.
            F|What are the visiting ___?|hours|visiting hours = when visitors can come.
            F|She's ___ Ward 4, on the second floor.|in|in a ward.
            F|Only two visitors ___ a time, please.|at|at a time.
            X|How you are feeling today?|How are you feeling today?|Question order: are + you.
            A|Is there anything I can bring you?
            T|Make it a polite offer with 'Can I'.|I'll get you some water.|Can I get you some water?|Can I...? offers help.
            O|Put the conversation in order.|Hi! How are you feeling?;Much better, thanks.;That's great. Can I get you anything?;Some fruit would be nice.|Greeting question, answer, offer, request.
            Q|Visiting hours are from eleven to one and five to eight. Children under ten can't visit the ICU.|Who can't visit the ICU?|Children under ten|Adults|Family members|'Children under ten can't visit the ICU.'
            Q|The doctor says I can go home on Friday if my tests are normal.|When might the patient go home?|On Friday|Tomorrow|Next month|'I can go home on Friday if my tests are normal.'
            D|What are the visiting hours?
            W|Write a short message to a friend in hospital: ask how they are and offer to bring something.|Hi Ravi, I'm sorry to hear you're in hospital. How are you feeling? Can I bring you anything tomorrow? Get well soon!|18
            """),
        A2Situation("ambulance", "Calling for help", "Give clear information in an emergency",
            listOf("I need an ambulance, please. | Asking for help", "There's been an accident. | Saying what happened", "A man has fallen and he can't get up. | Describing the problem",
                "We're outside the City Mall on Park Road. | Giving the location", "He's breathing, but he isn't speaking. | Describing the person",
                "Please hurry. | Asking them to be fast"),
            """
                Operator: Emergency services. What's the emergency?
                Caller: I need an ambulance, please. An old man has fallen and he can't get up.
                Operator: Where are you?
                Caller: Outside the City Mall on Park Road, next to the bus stop.
                Operator: Is he breathing?
                Caller: Yes, but his leg is bleeding and he's in a lot of pain.
                Operator: An ambulance is on its way. Don't move him. Press a clean cloth on the cut.
            """,
            "In an emergency: say what happened, where you are (with a landmark), and how the person is. Then follow the operator's instructions.", """
            M|You call emergency services. You start:|I need an ambulance. There's been an accident.|Hello, how are you?|Accident, bye.|Say what you need and what happened.
            M|The operator asks 'Where are you?' You answer:|We're outside the bus station on MG Road.|Here.|In the city.|Give the exact place with a landmark.
            M|The operator asks 'Is he breathing?' You answer:|Yes, but he isn't speaking.|Maybe he's fine.|I don't know English.|Answer clearly.
            F|There's ___ an accident on the highway.|been|There's been = there has been.
            F|He's fallen and he can't get ___.|up|get up = stand up.
            F|An ambulance is ___ its way.|on|on its way = coming.
            X|One accident is happened here.|There's been an accident here.;An accident has happened here.;There has been an accident here.|Use 'there has been' or 'has happened'.
            A|Please send an ambulance quickly.
            T|Change to 'There's been...'.|An accident happened.|There's been an accident.;There has been an accident.|There's been + noun = it has just happened.
            O|Put the emergency call in order.|Emergency services. What's the emergency?;There's a fire in my building.;What's the address?;Flat 12, Rose Apartments, Station Road.|Question, problem, question, address.
            Q|Is anyone hurt? — Yes, the driver of the car. His arm is bleeding. — OK. Police and an ambulance are coming.|Who is hurt?|The driver of the car|The caller|A child|'the driver of the car. His arm is bleeding.'
            Q|Don't give her any water. Keep her warm and stay with her until the ambulance arrives.|What should the caller not do?|Give her water|Keep her warm|Stay with her|'Don't give her any water.'
            D|We're outside the City Mall on Park Road.
            W|Write what you'd say when calling an ambulance: what happened, where and how the person is.|I need an ambulance, please. A woman has fallen on the stairs at Green Park Metro Station. She's awake, but she can't move her leg.|22
            """),
        A2Situation("police-report", "Reporting a theft", "Explain what was stolen, where and when",
            listOf("I'd like to report a theft. | Starting", "Someone stole my phone on the bus. | Saying what happened", "It happened at about six o'clock. | Saying when",
                "It's a black Samsung in a blue case. | Describing the item", "I didn't see who did it. | Saying what you saw", "Could I have a copy of the report? | Asking for a copy"),
            """
                Officer: How can I help you?
                Woman: I'd like to report a theft. Someone stole my bag at the market.
                Officer: When did it happen?
                Woman: About an hour ago, at around five o'clock.
                Officer: What was in the bag?
                Woman: My wallet, my phone and my house keys.
                Officer: Did you see the person?
                Woman: Not really. It was very crowded. I just felt someone push me.
                Officer: OK. Please fill in this form. You'll get a copy of the report for your bank.
            """,
            "Give facts in order: what, where, when, and a description. Ask for a copy of the report: you may need it for the bank or insurance.", """
            M|You go to the police station. You say:|I'd like to report a theft.|Thief!|I lost.|I'd like to report...
            M|The officer asks 'When did it happen?' You answer:|At about six o'clock this evening.|It is happened six.|Yes, it did.|Give the time.
            M|You need proof for your bank. You ask:|Could I have a copy of the report?|Paper give.|Report copy me.|Ask politely for a copy.
            F|Someone ___ my phone on the bus.|stole|steal → stole (past).
            F|It happened ___ about five o'clock.|at|at + time.
            F|I didn't ___ who did it.|see|didn't + base verb.
            X|My phone was stole yesterday.|My phone was stolen yesterday.|Passive: was + past participle (stolen).
            A|Someone stole my bag at the market.
            T|Change to the passive.|Someone stole my bike.|My bike was stolen.|was + past participle.
            O|Put the report in order.|I'd like to report a theft.;What was stolen?;My laptop bag.;Where did it happen?|Request, question, answer, next question.
            Q|My bike was stolen from outside the library between two and four. It's a red mountain bike with a black seat.|What colour is the bike?|Red|Black|Blue|'It's a red mountain bike'.
            Q|Please call your bank now and block your cards. We'll contact you if we find anything.|What should the person do now?|Call the bank and block the cards|Go home and wait|Come back tomorrow|'call your bank now and block your cards'.
            D|I'd like to report a theft.
            W|Write a short report: what was stolen, where, when and a description.|My wallet was stolen on the number 10 bus at about 6 pm yesterday. It's a small brown leather wallet with my ID card and 2,000 rupees inside.|25
            """),
        A2Situation("car-breakdown", "A car or bike breakdown", "Explain the problem and ask for help",
            listOf("My car has broken down. | Explaining", "It won't start. | Describing the problem", "I've got a flat tyre. | A tyre problem",
                "I'm on the highway, near the toll gate. | Giving the location", "How long will it take you to get here? | Asking about time",
                "Can you tow it to a garage? | Asking for towing"),
            """
                Mechanic: Hello, Quick Car Help.
                Driver: Hi. My car has broken down on the highway. It just stopped, and now it won't start.
                Mechanic: Where are you exactly?
                Driver: About two kilometres after the toll gate, going towards Vijayawada.
                Mechanic: OK. Is the engine making any noise?
                Driver: No, nothing. The lights work, but the engine doesn't.
                Mechanic: It might be the battery. Someone will be there in forty minutes.
            """,
            "Explain what happened, where you are (use landmarks like toll gates, kilometre stones or petrol pumps) and what you can see or hear.", """
            M|Your car stopped working. You say:|My car has broken down. It won't start.|Car die.|Car is not.|break down = stop working.
            M|You want to know when help will arrive. You ask:|How long will it take you to get here?|When you come?|Fast come?|How long will it take...?
            M|Your car can't move. You ask:|Can you tow it to a garage?|Pull car.|Take car you.|tow = pull a vehicle.
            F|My car has broken ___.|down|break down.
            F|It ___ start.|won't|won't = will not (it refuses).
            F|I've got a ___ tyre.|flat|flat tyre = no air.
            X|My bike is broken down near the station.|My bike has broken down near the station.;My bike broke down near the station.|has broken down / broke down.
            A|How long will it take you to get here?
            T|Change to the present perfect.|My car broke down.|My car has broken down.|has + past participle.
            O|Put the call in order.|My car has broken down.;Where are you?;Near the petrol pump on Ring Road.;OK. We'll be there in thirty minutes.|Problem, question, location, time.
            Q|It's not the battery. It's the fuel pump. We'll need to take the car to the garage, and it will be ready tomorrow afternoon.|When will the car be ready?|Tomorrow afternoon|Today|Next week|'it will be ready tomorrow afternoon'.
            Q|Please turn on your hazard lights and stand away from the road while you wait.|What should the driver do while waiting?|Turn on hazard lights and stand away from the road|Try to fix it|Sit in the car|'turn on your hazard lights and stand away from the road'.
            D|My car has broken down and it won't start.
            W|Write a message to your boss: your car broke down, say where and when you'll arrive.|Hello sir, my car has broken down on the highway near the toll gate. The mechanic is coming, so I'll be about an hour late. Sorry.|20
            """),
        A2Situation("helping-someone", "Helping someone who feels ill", "Check if someone is OK and offer help",
            listOf("Are you OK? | Checking", "You don't look very well. | Noticing", "Do you want to sit down? | Offering a seat",
                "Shall I get you some water? | Offering help", "Do you want me to call someone? | Offering to call", "Take your time. | Being calm and kind"),
            """
                Arjun: Excuse me, are you OK? You don't look very well.
                Woman: I feel a bit dizzy. It's very hot today.
                Arjun: Do you want to sit down? There's a bench here.
                Woman: Yes, thank you.
                Arjun: Shall I get you some water?
                Woman: That would be kind. Thank you.
                Arjun: Do you want me to call someone?
                Woman: No, I'll be fine in a minute. Thank you so much.
            """,
            "Use 'Shall I...?' and 'Do you want me to...?' to offer help. Speak calmly and let the person decide.", """
            M|Someone looks ill. You ask:|Are you OK? Do you want to sit down?|What is wrong with you?|Go to hospital.|Check kindly and offer help.
            M|You offer to bring water. You say:|Shall I get you some water?|Water is drinking?|You water.|Shall I...? offers help.
            M|You offer to phone someone. You ask:|Do you want me to call someone?|Call who?|Phone give.|Do you want me to + verb?
            F|You don't ___ very well.|look|look + adjective/adverb = seem.
            F|___ I get you some water?|Shall|Shall I...? = offer.
            F|Do you want me ___ call a doctor?|to|want someone to + verb.
            X|Do you want that I call a doctor?|Do you want me to call a doctor?|want + person + to + verb.
            A|Do you want me to call someone?
            T|Make it an offer with 'Shall I'.|I'll open the window.|Shall I open the window?|Shall I + verb?
            O|Put the conversation in order.|Are you OK?;I feel a bit sick.;Do you want to sit down?;Yes, please.|Check, problem, offer, accept.
            Q|I'm fine, thanks. I just didn't eat breakfast. I'll get something to eat.|Why does the person feel ill?|She didn't eat breakfast.|It's very hot.|She is tired.|'I just didn't eat breakfast.'
            Q|I think he's fainted. Can someone call an ambulance? I'll stay with him.|What will the speaker do?|Stay with him|Call an ambulance|Go home|'I'll stay with him.'
            D|Shall I get you some water?
            W|Write three things you could say to help someone who feels dizzy in the street.|Are you OK? Do you want to sit down? Shall I get you some water?|12
            """),
        A2Situation("gym-membership", "Joining a gym", "Ask about memberships, classes and rules",
            listOf("I'm interested in joining the gym. | Starting", "How much is the monthly membership? | Asking the price", "What classes do you have? | Asking about classes",
                "Do you have a trainer who can help beginners? | Asking for help", "Can I try it before I join? | Asking for a trial",
                "What are the opening hours? | Asking about times"),
            """
                Customer: Hi. I'm interested in joining the gym. How much is the monthly membership?
                Staff: It's two thousand rupees a month, or eighteen thousand for a year.
                Customer: What classes do you have?
                Staff: Yoga, Zumba and spinning. Classes are included in the membership.
                Customer: I'm a beginner. Is there a trainer who can help me?
                Staff: Yes, your first two sessions with a trainer are free.
                Customer: Can I try it before I join?
                Staff: Sure, you can have a free day pass.
            """,
            "Tell them your level ('I'm a beginner') and ask what's included. Many gyms offer a free trial: ask 'Can I try it before I join?'", """
            M|You're new to exercise. You say:|I'm a beginner. Is there a trainer who can help me?|I know nothing gym.|Teach me everything.|Explain your level and ask.
            M|You want to test the gym first. You ask:|Can I try it before I join?|Free?|Before money, try?|try = test.
            M|You want to know when it's open. You ask:|What are the opening hours?|When open close?|Open is?|opening hours.
            F|I'm interested ___ joining the gym.|in|interested in + -ing.
            F|Are classes ___ in the membership?|included|included = part of the price.
            F|Can I try it ___ I join?|before|before + clause.
            X|I am interesting in yoga classes.|I'm interested in yoga classes.;I am interested in yoga classes.|interested = how you feel.
            A|Are the classes included in the membership?
            T|Change to 'I'm interested in + -ing'.|I want to join the yoga class.|I'm interested in joining the yoga class.;I am interested in joining the yoga class.|interested in + -ing.
            O|Put the conversation in order.|I'm interested in joining.;Great. Monthly or yearly?;How much is monthly?;Two thousand.|Interest, question, question, answer.
            Q|The gym is open from five in the morning to eleven at night, but the pool closes at eight.|When does the pool close?|At eight|At eleven|At five|'the pool closes at eight'.
            Q|If you join this week, you'll get a free gym bag and one month free with a yearly membership.|What do you get with a yearly membership this week?|One month free|Two months free|A free trainer|'one month free with a yearly membership'.
            D|Can I try it before I join?
            W|Write three questions you'd ask before joining a gym.|How much is the monthly membership? What classes do you have? Can I try it before I join?|14
            """),
    )
}
