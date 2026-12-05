package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 31–40: travel. */
internal object B1Situations4 {
    val all = listOf(
        A2Situation("overbooked-flight", "An overbooked flight", "Understand your options and ask for compensation",
            listOf("I've been told the flight is overbooked. | Explaining the situation", "What are my options? | Asking for choices",
                "Am I entitled to any compensation? | Asking about your rights", "I have an important meeting, so I really need to travel today. | Explaining urgency",
                "Could you put me on the next available flight? | Making a request", "Will you provide a meal or a hotel? | Asking for help while you wait"),
            """
                Passenger: Excuse me, I've been told my flight to Delhi is overbooked. What are my options?
                Agent: I'm very sorry. We can put you on the next flight at six this evening, or tomorrow morning.
                Passenger: I have an important meeting tomorrow at nine, so I really need to travel today.
                Agent: Then I'll book you on the six o'clock flight.
                Passenger: Thank you. Am I entitled to any compensation?
                Agent: Yes. You'll receive a voucher for five thousand rupees for a future flight, and a meal voucher for today.
                Passenger: Could I have that in writing, please?
            """,
            "When something goes wrong at an airport, stay calm, ask 'What are my options?' and find out about your rights. Airlines often give vouchers, meals or hotels, but sometimes only if you ask.", """
            M|You hear your flight is overbooked. What should you ask first?|What are my options?|Why is your airline so bad?|Who is responsible?|Ask about solutions.
            M|Which question asks about your rights?|Am I entitled to any compensation?|Will you pay me a lot of money?|Is this legal?|'entitled to' = have a right to.
            M|You must travel today. You explain:|I have an important meeting tomorrow, so I need to travel today.|I must go now!|Today, today, today.|Give a reason calmly.
            F|Am I ___ to any compensation?|entitled|'entitled to' = have the right to.
            F|Could you put me ___ the next available flight?|on|'put someone on a flight'.
            F|Will you ___ a meal or a hotel?|provide;give|'provide' = give something needed.
            X|I have been told that the flight is overbook.|I have been told that the flight is overbooked.|Passive: is overbooked.
            A|Could you put me on the next available flight, please?
            T|Make this complaint more useful.|This is terrible! I hate your airline!|I understand there's a problem. What are my options?;I'm very disappointed. Could you tell me what you can offer?|Stay calm and ask for options.
            O|Put the conversation in order.|My flight has been cancelled. What can I do?;We can rebook you on tomorrow's flight.;Will you provide a hotel for tonight?;Yes, and transport to the hotel.|Problem, offer, question, answer.
            Q|If you agree to take a later flight voluntarily, we'll give you a free upgrade to business class and a voucher for your next trip.|What will passengers get if they agree to take a later flight?|A business-class upgrade and a voucher|Cash|A free hotel for a week|'a free upgrade to business class and a voucher'.
            Q|Because your new flight is tomorrow morning, we'll pay for a hotel near the airport and taxis to and from it. Please keep your receipts.|What should the passenger keep?|Receipts|The old ticket|The hotel key|'Please keep your receipts.'
            D|Am I entitled to any compensation for the delay?
            W|Write a short email to an airline asking for compensation after a long delay. Give the flight details and what happened.|Dear Customer Relations, my flight AI 504 from Mumbai to Kolkata on 3 May was delayed by seven hours. As a result, I missed an important meeting. I would like to know if I am entitled to any compensation. Regards, Rohan Mehta|40
            """),
        A2Situation("hotel-overcharge", "A mistake on the hotel bill", "Check the bill and question extra charges",
            listOf("Could I go through the bill with you? | Starting politely", "I think there's an extra charge here. | Pointing out a problem",
                "We didn't use the minibar. | Explaining", "The price we were quoted was… | Mentioning the agreed price",
                "Could you remove that charge, please? | Making a request", "Could I have a corrected copy? | Asking for a new bill"),
            """
                Guest: Hello, we're checking out. Could I go through the bill with you?
                Receptionist: Of course.
                Guest: I think there's an extra charge here — two thousand rupees for the minibar. We didn't use it.
                Receptionist: Let me check… I'm sorry, that was meant for another room.
                Guest: Also, the price we were quoted was six thousand a night, but this says seven.
                Receptionist: You're right. The online price included breakfast. I'll correct it.
                Guest: Thank you. Could I have a corrected copy, please?
            """,
            "Always check your bill before paying. If something is wrong, point to the exact line and explain calmly. Keep your booking confirmation to show the price you agreed.", """
            M|You think the bill is wrong. You say:|Could I go through the bill with you?|You're cheating me!|I'm not paying.|Start politely.
            M|Which sentence explains the problem clearly?|There's a minibar charge, but we didn't use the minibar.|The bill is too high.|I don't like this.|Be specific.
            M|The hotel agrees to correct it. You ask:|Could I have a corrected copy, please?|OK, bye.|Why did you do that?|Ask for a new bill.
            F|The price we were ___ was six thousand a night.|quoted;told;given|'quoted' = told as the price.
            F|Could you ___ that charge, please?|remove;delete|Take it off the bill.
            F|Could I go ___ the bill with you?|through|'go through' = check carefully.
            X|We didn't used the minibar.|We didn't use the minibar.|After 'didn't', use the base verb.
            A|The price we were quoted online was six thousand rupees a night.
            T|Make this more polite.|Take this off my bill.|Could you take this charge off my bill, please?;Would you mind removing this charge?|Use 'Could you…?' or 'Would you mind…?'.
            O|Put the conversation in order.|Could I check the bill, please?;Of course. Is there a problem?;We were charged for three nights, but we stayed two.;I'm sorry. I'll correct it now.|Request, response, problem, correction.
            Q|The extra charge is the city tourist tax, which is two hundred rupees per person per night. It's not included in online prices.|What is the extra charge?|A city tourist tax|The minibar|Room service|'The extra charge is the city tourist tax'.
            Q|I'm sorry about the mistake. I've corrected the bill, and because of the inconvenience, we won't charge you for parking.|What will the guest not pay for?|Parking|Breakfast|The room|'we won't charge you for parking'.
            D|I think there's an extra charge on our bill.
            W|Write a short email to a hotel about a mistake on your bill after your stay. Explain the mistake and ask for a refund.|Dear Manager, I stayed at your hotel from 2 to 4 June. When I checked my credit card statement, I noticed a charge of 1,500 rupees for room service, which we did not order. Could you please check this and refund the amount? Regards, Anita Rao|40
            """),
        A2Situation("visa-application", "At a visa application centre", "Understand requirements and fix problems with documents",
            listOf("I'd like to apply for a tourist visa. | Stating your purpose", "Do I need to make an appointment? | Asking about the process",
                "I've brought all the documents on the list. | Showing you're prepared", "What should I do if a document is missing? | Asking about problems",
                "How long does it usually take to process? | Asking about time", "Can I track my application online? | Asking about follow-up"),
            """
                Applicant: Good morning. I'd like to apply for a tourist visa for France.
                Officer: Do you have an appointment?
                Applicant: Yes, at ten thirty. I've brought all the documents on the list.
                Officer: Let me check… Your bank statement is fine, but your hotel booking is missing for the last two nights.
                Applicant: Oh. What should I do?
                Officer: You can email the booking to us within three days, and we'll add it to your application.
                Applicant: How long does it usually take to process?
                Officer: About fifteen working days. You can track it online with this number.
            """,
            "Before a visa appointment, check the official list of documents twice and bring copies. If something is missing, ask calmly what you can do — there is often a solution.", """
            M|What should you say when you arrive?|I'd like to apply for a tourist visa. I have an appointment at ten thirty.|Give me a visa.|I'm here.|State your purpose and appointment.
            M|A document is missing. You ask:|What should I do if a document is missing?|Why do you need it?|That's not fair.|Ask for a solution.
            M|You want to follow your application. You ask:|Can I track my application online?|Will you call me every day?|When will you decide? Today?|Ask about tracking.
            F|I'd like to ___ for a tourist visa.|apply|'apply for a visa'.
            F|How long does it usually take to ___?|process|'process' = deal with officially.
            F|Can I ___ my application online?|track;check|'track' = follow progress.
            X|I have brought all the documents what are on the list.|I have brought all the documents that are on the list.|Use 'that' or 'which', not 'what', after a noun.
            A|I've brought all the documents on the list and copies of each one.
            T|Make this question polite.|How long?|Could you tell me how long the process takes?;How long does it usually take to process the visa?|Make a full, polite question.
            O|Put the conversation in order.|I'd like to apply for a student visa.;Do you have your letter from the university?;Yes, here it is.;Thank you. Now I need your fingerprints.|Purpose, request, response, next step.
            Q|Your passport must be valid for at least three months after you leave the country, and it must have two empty pages.|What must the passport have?|Two empty pages|Ten stamps|A photo of the hotel|'it must have two empty pages'.
            Q|If your visa is refused, you'll receive a letter explaining why. You can apply again, but the fee won't be returned.|What happens to the fee if the visa is refused?|It won't be returned.|It will be returned.|It will be halved.|'the fee won't be returned'.
            D|How long does it usually take to process an application?
            W|Write a short email to a visa centre explaining that a document was missing and that you are sending it now.|Dear Sir or Madam, I had my visa appointment yesterday, reference number V2391. My hotel booking for the last two nights was missing. Please find it attached. Could you please add it to my application? Thank you, Sneha Kapoor|35
            """),
        A2Situation("lost-passport", "Losing your passport abroad", "Report the loss and get emergency documents",
            listOf("I'm afraid I've lost my passport. | Explaining the problem", "I think it was stolen at the station. | Giving details",
                "I've already reported it to the police. | Saying what you've done", "I need to travel home on Friday. | Explaining urgency",
                "What documents do I need to bring? | Asking about requirements", "How long will an emergency certificate take? | Asking about time"),
            """
                Traveller: Good morning. I'm afraid I've lost my passport. I think it was stolen at the train station yesterday.
                Embassy officer: I'm sorry to hear that. Have you reported it to the police?
                Traveller: Yes, I've already reported it. Here's the police report.
                Officer: Good. When are you travelling home?
                Traveller: On Friday. I really need to be back for work.
                Officer: We can issue an emergency certificate. You'll need two photos, the police report and a copy of your old passport, if you have one.
                Traveller: I have a photo of it on my phone. How long will it take?
                Officer: Usually two days.
            """,
            "Before you travel, keep a photo of your passport on your phone and in your email. If you lose it, report it to the police first, then contact your embassy.", """
            M|What should you do first after losing your passport abroad?|Report it to the police.|Go to the airport.|Buy a new ticket.|A police report is usually needed.
            M|Which sentence explains urgency?|I need to travel home on Friday for work.|Please hurry because I'm important.|Do it now.|Give a reason and a date.
            M|Why is a photo of your passport useful?|It helps the embassy confirm your details.|It's a nice souvenir.|You can travel with it.|It speeds up the process.
            F|I'm afraid I've ___ my passport.|lost|'lose' → lost.
            F|I've already ___ it to the police.|reported|'report something to the police'.
            F|How long will an emergency ___ take?|certificate;document;passport|Temporary travel document.
            X|My passport was stole at the station.|My passport was stolen at the station.|Passive: was stolen.
            A|I think my passport was stolen at the train station yesterday.
            T|Explain the problem more fully.|Passport gone.|I've lost my passport. I think it was stolen in the market this morning.;I'm afraid my passport has been stolen.|Use a full sentence with details.
            O|Put the conversation in order.|I've lost my passport.;Have you reported it to the police?;Yes, here's the report.;Thank you. Please fill in this form.|Problem, question, answer, next step.
            Q|An emergency certificate allows you to travel home only. You can't use it to visit other countries on the way.|What is the limit of the emergency certificate?|It can only be used to travel home.|It lasts one day.|It costs a lot.|'allows you to travel home only'.
            Q|Please come back tomorrow at two to collect it. Bring your ticket home so we can check your travel date.|What should the traveller bring tomorrow?|Their ticket home|Their hotel bill|A new photo|'Bring your ticket home'.
            D|I'm afraid I've lost my passport, and I need to travel on Friday.
            W|Write a short statement for the police about your lost passport: when, where and how you noticed.|On 12 April, at about 4 p.m., I was at the central train station. My bag was on my shoulder, but when I got on the train, I noticed that it was open and my passport was missing. I think someone stole it in the crowd.|40
            """),
        A2Situation("medical-abroad", "Seeing a doctor abroad", "Explain symptoms and insurance clearly",
            listOf("I'm a tourist, and I'm not feeling well. | Explaining your situation", "I've had a fever and stomach pain since yesterday. | Describing symptoms",
                "I'm allergic to penicillin. | Giving important information", "I have travel insurance. Here are the details. | Mentioning insurance",
                "Could you write that down for me? | Asking for written instructions", "Can I still travel on Thursday? | Asking about plans"),
            """
                Tourist: Hello. I'm a tourist, and I'm not feeling well.
                Doctor: What are your symptoms?
                Tourist: I've had a fever and stomach pain since yesterday, and I can't eat anything.
                Doctor: Have you eaten anything unusual?
                Tourist: I had some seafood at a market two days ago.
                Doctor: It's probably food poisoning. I'll give you some medicine. Are you allergic to anything?
                Tourist: Yes, I'm allergic to penicillin.
                Doctor: Thank you for telling me. Take these tablets twice a day and drink plenty of water.
                Tourist: Could you write that down for me? And can I still travel on Thursday?
            """,
            "When you're ill abroad, say clearly how long you've had the symptoms and mention allergies and medicines you take. Ask for instructions in writing and keep all receipts for your insurance.", """
            M|Which sentence describes symptoms clearly?|I've had a fever and stomach pain since yesterday.|I'm ill.|Something is wrong.|Say what and since when.
            M|What important information should you always give?|Any allergies to medicines|Your favourite food|Your hotel name|Allergies can be dangerous.
            M|You're worried you'll forget the instructions. You ask:|Could you write that down for me?|Again, again, again.|I'll try to remember.|Ask for written instructions.
            F|I've had a fever ___ yesterday.|since|'since' + point in time.
            F|I'm allergic ___ penicillin.|to|'allergic to'.
            F|Can I ___ travel on Thursday?|still|'still' = continue as planned.
            X|I am having stomach pain since two days.|I have had stomach pain for two days.|Use present perfect with 'for' + period.
            A|I'm allergic to penicillin, so please don't give me any.
            T|Give more information.|I feel bad.|I've had a headache and a high temperature since last night.;I've felt sick and dizzy since this morning.|Add symptoms and time.
            O|Put the conversation in order.|I'm not feeling well.;What are your symptoms?;I've had a bad cough for three days.;Let me listen to your chest.|Problem, question, symptoms, examination.
            Q|You've got a mild infection. These antibiotics should help, but you must finish the course. Don't drink alcohol while you're taking them.|What must the patient not do?|Drink alcohol|Eat fruit|Travel|'Don't drink alcohol while you're taking them.'
            Q|The consultation fee is two thousand rupees. Keep the receipt and the doctor's report so your insurance company can pay you back.|Why should the tourist keep the receipt?|So the insurance company can pay them back|To show the hotel|To get a discount|'so your insurance company can pay you back'.
            D|I've had a fever and stomach pain since yesterday.
            W|Write what you would say to a doctor abroad: your symptoms, how long you've had them and one important fact about your health.|I'm a tourist from India. I've had a sore throat and a high temperature since Monday, and I feel very tired. I'm allergic to aspirin, so please don't give me any.|30
            """),
        A2Situation("car-accident", "A minor car accident", "Stay calm, exchange details and describe what happened",
            listOf("Are you all right? Is anyone hurt? | Checking on people", "Let's move the cars to the side of the road. | Making it safe",
                "Could we exchange insurance details? | Asking for information", "I was waiting at the traffic lights when… | Describing what happened",
                "I've taken photos of both cars. | Collecting evidence", "Should we call the police? | Deciding what to do"),
            """
                Driver A: Are you all right? Is anyone hurt?
                Driver B: No, we're fine. Just a bit shocked.
                Driver A: Let's move the cars to the side of the road.
                Driver B: I'm sorry, I didn't see that you had stopped.
                Driver A: I was waiting at the traffic lights when you hit the back of my car. Could we exchange insurance details?
                Driver B: Of course. Here's my name, number and insurance company.
                Driver A: Thank you. I've taken photos of both cars. Should we call the police?
                Driver B: Nobody's hurt, so I think the insurance companies can deal with it.
            """,
            "After a small accident, first check that everyone is safe. Then move to a safe place, exchange names, phone numbers and insurance details, and take photos before the cars are moved.", """
            M|What should you ask first after an accident?|Are you all right? Is anyone hurt?|Who will pay for this?|Why didn't you look?|Check people first.
            M|Which question asks for information?|Could we exchange insurance details?|Give me money.|Do you have a lot of money?|Exchange details politely.
            M|Which sentence describes what happened clearly?|I was waiting at the lights when your car hit mine.|You're a bad driver.|It happened very fast.|Describe the facts.
            F|I was waiting at the lights ___ you hit my car.|when|Past continuous + 'when' + past simple.
            F|Could we ___ insurance details?|exchange;swap;share|'exchange' = give to each other.
            F|I've ___ photos of both cars.|taken|take photos.
            X|While I waited at the lights, a car was hitting me.|While I was waiting at the lights, a car hit me.|Past continuous for the background, past simple for the event.
            A|I was waiting at the traffic lights when the car behind hit me.
            T|Make this calmer and more useful.|You hit my car! It's your fault!|I was stopped at the lights when your car hit mine. Could we exchange details?;Let's exchange insurance details and take some photos.|Describe facts and suggest the next step.
            O|Put the conversation in order.|Is anyone hurt?;No, we're fine.;Let's move to the side of the road.;OK. Then we can exchange details.|Check, answer, safety, next step.
            Q|Don't say 'It was my fault' at the scene, even if you think it was. Just exchange details and let the insurance companies decide.|What does the speaker advise?|Not to say it was your fault at the scene|To pay immediately|To leave quickly|'Don't say "It was my fault" at the scene'.
            Q|If anyone is injured, or if the other driver refuses to give their details, you must call the police.|When must you call the police?|If someone is hurt or the driver won't give details|Always|Never|'If anyone is injured, or if the other driver refuses…'
            D|Could we exchange insurance details, please?
            W|Write a short description of a minor car accident for your insurance company: where, when and what happened.|On 10 May at about 6 p.m., I was waiting at the traffic lights on MG Road when a white car hit the back of my car. Nobody was hurt, but my back bumper was damaged. We exchanged details, and I took photos.|40
            """),
        A2Situation("tour-complaint", "Complaining about a tour", "Explain what was promised and what happened",
            listOf("I'd like to give some feedback about the tour yesterday. | Starting politely", "The website said… but in fact… | Comparing promise and reality",
                "We were disappointed because… | Explaining your feelings", "I don't think that's fair. | Showing it's serious",
                "Would you consider a partial refund? | Asking for a solution", "I'd appreciate a reply by… | Asking for a response"),
            """
                Customer: I'd like to give some feedback about the city tour yesterday.
                Manager: Of course. What happened?
                Customer: The website said the tour included the palace and the museum, but in fact we only had twenty minutes at the palace, and we didn't go to the museum at all.
                Manager: I'm sorry. The museum was closed for a private event.
                Customer: We understand that, but nobody told us. We were disappointed because the museum was the main reason we booked.
                Manager: I see. That's not good enough.
                Customer: Would you consider a partial refund?
                Manager: Yes. I'll refund half of the price.
            """,
            "Effective complaints compare what was promised with what really happened. Use facts, stay polite and suggest a fair solution, such as a partial refund.", """
            M|Which is the best way to start?|I'd like to give some feedback about the tour.|Your tour was a disaster!|I want all my money back now.|Start calmly.
            M|Which sentence compares promise and reality?|The website said lunch was included, but in fact we had to pay.|Lunch was bad.|I was hungry.|'said… but in fact…' shows the difference.
            M|Which request is reasonable?|Would you consider a partial refund?|Give me double my money back.|Close your company.|Ask for a fair solution.
            F|The website said the tour included lunch, but ___ fact we had to pay.|in|'in fact' = in reality.
            F|We were ___ because the museum was closed.|disappointed;unhappy;upset|Describe your feeling.
            F|Would you ___ a partial refund?|consider;offer|'consider' = think about.
            X|We were disappointing with the tour.|We were disappointed with the tour.|Use '-ed' for how you feel.
            A|The website said the tour included the museum, but in fact we didn't go there.
            T|Make this complaint more effective.|The tour was rubbish.|The tour was much shorter than the website said, and we missed the main museum.;We were disappointed because the tour didn't include what was promised.|Explain what was wrong with facts.
            O|Put the complaint in order.|I'd like to give some feedback about the trip.;What happened?;The bus was two hours late, and we missed the sunset.;I'm sorry. Let me see what I can do.|Opening, question, problem, response.
            Q|I'm sorry about the guide. He's new, and we've received other complaints. We'll offer you a free tour on another day with our most experienced guide.|What does the company offer?|A free tour with an experienced guide|A full refund|A discount on hotels|'a free tour on another day with our most experienced guide'.
            Q|Unfortunately, the weather is not something we can control, so we can't give refunds for rain. But you can change your booking to another day without paying extra.|What can the customer do?|Change the booking to another day for free|Get a refund|Get a free umbrella|'you can change your booking to another day without paying extra'.
            D|We were disappointed because the museum was the main reason we booked.
            W|Write a short complaint email about a tour that was different from the advertisement. Say what was promised, what happened and what you want.|Dear Manager, I took your sunset boat tour on 2 June. Your website said the tour lasted two hours and included dinner, but in fact it lasted only one hour, and dinner was not provided. We were very disappointed. Would you consider a partial refund? Regards, Kavya Menon|45
            """),
        A2Situation("car-rental-desk", "At the car rental desk", "Check the car, the insurance and the rules before you drive",
            listOf("I have a booking under the name… | Giving your booking", "What does the insurance cover? | Asking about insurance",
                "Is there a limit on how far I can drive? | Asking about rules", "Could we check the car together for damage? | Checking the car",
                "Do I need to return it with a full tank? | Asking about fuel", "What should I do if the car breaks down? | Asking about problems"),
            """
                Customer: Hi, I have a booking under the name Sharma.
                Agent: Yes, a small car for three days. Can I see your driving licence?
                Customer: Here it is. What does the insurance cover?
                Agent: Damage to the car, but there's an excess of ten thousand rupees. You can pay extra to reduce it to zero.
                Customer: Is there a limit on how far I can drive?
                Agent: Three hundred kilometres a day.
                Customer: Could we check the car together for damage before I leave?
                Agent: Of course. And please return it with a full tank.
            """,
            "Before you drive a rental car, walk around it with the agent and note every scratch. Ask about insurance, fuel and what to do in a breakdown.", """
            M|Why should you check the car with the agent before leaving?|So you won't be charged for damage that was already there|To learn the colour|To see if it's clean inside|Note existing damage.
            M|Which question asks about rules?|Is there a limit on how far I can drive?|Is it a nice car?|What's your name?|Ask about kilometre limits.
            M|What should you ask about breakdowns?|What should I do if the car breaks down?|Will it break down?|Is it old?|Know what to do.
            F|I have a booking ___ the name Sharma.|under;in|'under the name…'
            F|Do I need to return it with a full ___?|tank|'a full tank' of fuel.
            F|What does the insurance ___?|cover;include|'cover' = protect against.
            X|Could we to check the car together?|Could we check the car together?|No 'to' after 'could'.
            A|Could we check the car together for any damage before I leave?
            T|Make this question more complete.|Insurance?|What does the insurance cover, and is there an excess?;Could you tell me what the insurance includes?|Use a full question.
            O|Put the conversation in order.|I've booked a car for the weekend.;Can I see your licence, please?;Here you are. Does the price include insurance?;Yes, basic insurance is included.|Booking, request, question, answer.
            Q|If you return the car late, we charge for an extra day. If you return it without a full tank, we'll fill it and charge you the fuel price plus a service fee.|What happens if the car is returned late?|The customer pays for an extra day.|Nothing|The deposit is lost.|'we charge for an extra day'.
            Q|There's a small scratch on the back door and a mark on the front seat. I've written them on this form. Please sign here.|Why does the agent write the damage on the form?|To record damage that was already there|To charge the customer|To repair it immediately|Recording existing damage protects the customer.
            D|Could we check the car together for damage before I leave?
            W|Write three questions you should ask before renting a car.|What does the insurance cover, and is there an excess? Do I need to return the car with a full tank? What should I do if the car breaks down?|20
            """),
        A2Situation("homestay-rules", "Staying with a host family", "Ask about house rules and fit in politely",
            listOf("Is there anything I should know about the house rules? | Asking about rules", "What time do you usually have dinner? | Asking about routines",
                "Would it be OK if I…? | Asking permission", "Please let me know if I'm doing anything wrong. | Showing respect",
                "Can I help with anything? | Offering help", "Thank you for making me feel so welcome. | Thanking"),
            """
                Student: Thank you for having me. Is there anything I should know about the house rules?
                Host: Not much. We take our shoes off inside, and we usually have dinner together at eight.
                Student: Would it be OK if I used the washing machine at weekends?
                Host: Of course. Just tell me first, because we share it with my mother.
                Student: Can I help with anything, like cooking or washing up?
                Host: That's kind. You could help me cook on Sundays — I'll teach you some local dishes.
                Student: I'd love that. And please let me know if I'm doing anything wrong.
            """,
            "When you stay with a family, ask about their routines and rules early. Offering to help and asking permission for small things shows respect and makes life easier for everyone.", """
            M|Which question helps you fit in?|Is there anything I should know about the house rules?|Can I do anything I want?|Where's the TV remote?|Ask about rules early.
            M|You want to use the kitchen. You ask:|Would it be OK if I made some tea?|I'm making tea.|Kitchen, please.|Ask permission politely.
            M|Which sentence shows respect?|Please let me know if I'm doing anything wrong.|I'm always right.|Don't tell me what to do.|Invite feedback.
            F|Would it be OK if I ___ the washing machine?|used|'Would it be OK if I + past'.
            F|Thank you for making me feel so ___.|welcome|'make someone feel welcome'.
            F|Can I ___ with anything?|help|Offer help.
            X|Would it be OK if I use your laptop?|Would it be OK if I used your laptop?|'Would it be OK if I…' + past simple.
            A|Thank you for making me feel so welcome in your home.
            T|Make this request more polite.|I'm going out tonight.|Would it be OK if I went out with some friends tonight?;Is it all right if I go out tonight? I'll be back by ten.|Ask instead of informing.
            O|Put the conversation in order.|Would it be OK if I invited a friend for dinner?;Of course. Which day?;How about Saturday?;Saturday is perfect.|Request, response, suggestion, agreement.
            Q|We lock the front door at eleven. If you come back later, please send me a message, and I'll leave the key under the plant pot.|What should the student do if she's back after eleven?|Send a message|Ring the bell loudly|Stay at a friend's house|'please send me a message'.
            Q|Please don't use a lot of hot water in the mornings. There are five of us, and the tank is small.|Why should the student use less hot water?|The tank is small and five people share it.|Hot water is expensive.|The heater is broken.|'There are five of us, and the tank is small.'
            D|Is there anything I should know about the house rules?
            W|Write a short thank-you message to a host family after your stay. Mention one thing you enjoyed.|Dear Mr and Mrs Pereira, thank you so much for having me in your home for three weeks. I really enjoyed our Sunday cooking lessons, and I'll make your fish curry for my family. You made me feel so welcome. With love, Neha|35
            """),
        A2Situation("travel-agent-change", "Changing travel plans with an agent", "Change dates, compare costs and confirm",
            listOf("I'd like to change the dates of my trip. | Stating your aim", "Would it cost anything to change the flights? | Asking about cost",
                "Is there a cheaper option if I fly a day later? | Comparing options", "Could you check if the hotel has rooms on those dates? | Checking availability",
                "What's the total cost now? | Asking for the total", "Please send me the new itinerary. | Asking for confirmation"),
            """
                Customer: Hello. I'd like to change the dates of my trip to Singapore.
                Agent: Of course. What are the new dates?
                Customer: The fifteenth to the twentieth instead of the tenth to the fifteenth. Would it cost anything to change the flights?
                Agent: There's a change fee of three thousand rupees per person, and the new flights are a bit more expensive.
                Customer: Is there a cheaper option if I fly a day later?
                Agent: Yes, flying on the sixteenth is four thousand rupees cheaper.
                Customer: Let's do that. Could you check if the hotel has rooms on those dates?
                Agent: Yes, they do. Your total extra cost is two thousand five hundred rupees.
                Customer: Great. Please send me the new itinerary.
            """,
            "When you change a booking, ask about fees, compare a few dates and ask for the total extra cost before you agree. Always get the new plan in writing.", """
            M|Which question asks about extra charges?|Would it cost anything to change the flights?|Can you do it?|Is it easy?|Ask about fees before agreeing.
            M|Which question compares options?|Is there a cheaper option if I fly a day later?|Is this the best?|Why is it so much?|Ask about alternatives.
            M|Before agreeing, what should you ask?|What's the total cost now?|Are you sure?|Is it sunny there?|Know the total.
            F|I'd like to ___ the dates of my trip.|change;move|Changing plans.
            F|Is there a ___ option if I leave on Monday?|cheaper|Comparative of cheap.
            F|Please send me the new ___.|itinerary;plan;schedule|'itinerary' = travel plan.
            X|If I fly a day later, it is more cheap?|If I fly a day later, is it cheaper?|Comparative: cheaper; question word order.
            A|Could you check if the hotel has rooms on those dates?
            T|Make this request clearer.|Change trip.|I'd like to change my trip from the tenth to the fifteenth.;Could I move my trip to the following week, please?|Say what you want to change.
            O|Put the conversation in order.|I need to change my train ticket.;Which date would you like?;Next Monday, if possible.;There are seats available. There's a fee of two hundred rupees.|Request, question, answer, information.
            Q|Your ticket is non-refundable, so we can't change the date. However, you can use its value for another trip within the next year, minus a fee of fifteen per cent.|What can the customer do with the ticket?|Use its value for another trip, minus a fee|Get a full refund|Change it for free|'you can use its value for another trip… minus a fee'.
            Q|I've changed your flights and hotel. I've also moved your airport transfer to the new date, so you don't need to do anything else.|What else did the agent change?|The airport transfer|The visa|The insurance|'I've also moved your airport transfer to the new date'.
            D|Is there a cheaper option if I fly a day later?
            W|Write a short email to a travel agent asking to change your travel dates. Give the old dates, new dates and one question.|Dear Ms Rao, I would like to change the dates of my trip to Goa. My booking is from 10 to 14 March, but I would like to travel from 17 to 21 March instead. Could you tell me if there is any extra cost? Thank you, Ankit Jain|40
            """),
    )
}
