package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 41–50: travel, living abroad and international contact. */
internal object B2Situations5 {
    val all = listOf(
        A2Situation("work-permit-interview", "A work permit interview", "Answer detailed questions about your job and plans abroad",
            listOf("I've been offered a position as… | Describing the job", "My contract is for… with the option to extend. | Explaining duration",
                "My employer is sponsoring my application. | Explaining sponsorship", "I intend to return once… | Stating intentions",
                "I can provide documentation to support that. | Offering evidence", "Could you clarify what you mean by…? | Asking for clarification"),
            """
                Officer: What is the purpose of your stay?
                Arvind: I've been offered a position as a software engineer with a company in Toronto.
                Officer: How long is your contract?
                Arvind: My contract is for two years, with the option to extend. My employer is sponsoring my application.
                Officer: What ties do you have to your home country?
                Arvind: Could you clarify what you mean by ties?
                Officer: Family, property, reasons to return.
                Arvind: My parents live in Chennai, and I own a flat there. I intend to return once the contract ends. I can provide documentation to support that.
            """,
            "In official interviews, answer exactly what is asked, be consistent with your documents and ask for clarification rather than guessing. Calm, precise answers build trust.", """
            M|You don't understand an officer's question. What should you do?|Ask politely for clarification.|Guess and give a long answer.|Stay silent.|Never guess in official interviews.
            M|Which answer about your job is best?|I've been offered a two-year contract as a nurse at City Hospital.|I'll do some work there.|I'm going for a job, maybe.|Precise answers build trust.
            M|Why offer documentation?|It supports what you've said.|It makes the interview longer.|It's never needed.|Evidence matters.
            F|I've been ___ a position as a data analyst.|offered|'be offered a job'.
            F|My employer is ___ my application.|sponsoring;supporting|'sponsor' = officially support.
            F|I ___ to return once my contract ends.|intend;plan|Stating intentions.
            X|I will stay there during two years.|I will stay there for two years.|'for' + a period of time.
            A|I can provide documents to support my application.
            T|Make the answer more precise.|I'll work there for a while.|I'll be working there for two years on a fixed contract.;My contract is for two years, starting in March.|Precise details matter.
            O|Put the answers in a logical order.|State the job you've been offered.;Explain the length of the contract.;Mention who is sponsoring you.;Explain your plans after the contract.|Job, time, sponsor, plans.
            Q|Your application says you'll start in March, but this letter says April. Can you explain the difference?|What is the officer asking about?|A difference between two documents|The applicant's salary|The applicant's family|'Your application says… but this letter says…'
            Q|Yes. The start date was moved to April at my employer's request. I have an email from HR confirming the change.|How does the applicant explain the difference?|The employer changed the date, and he has an email to prove it.|He made a mistake.|He doesn't know.|'I have an email from HR confirming the change.'
            D|My contract is for two years, with the option to extend.
            W|Write answers to two interview questions: 'What is the purpose of your visit?' and 'What will you do when your contract ends?'|The purpose of my visit is to work as a nurse at St Mary's Hospital in Dublin. I've been offered a three-year contract, and the hospital is sponsoring my visa. When my contract ends, I intend to return to Kerala, where my family lives, and use my experience to train nurses at my local hospital.|45
            """),
        A2Situation("rental-damage-dispute", "Disputing a car rental damage charge", "Challenge a charge for damage you didn't cause",
            listOf("I'd like to query a charge on my bill. | Raising the issue", "That damage was already there when I collected the car. | Stating your position",
                "I have photos taken at pick-up. | Providing evidence", "It isn't marked on the check-out form, but… | Explaining a gap", "I'd like the charge removed. | Stating your request",
                "If necessary, I'll dispute it with my card provider. | Indicating next steps"),
            """
                Customer: Hello, I'd like to query a charge on my bill. You've charged me fifteen thousand rupees for a scratch on the rear door.
                Agent: Our inspector found it when the car was returned.
                Customer: That damage was already there when I collected the car. I have photos taken at pick-up, with the time and date.
                Agent: It isn't marked on the check-out form.
                Customer: It isn't marked on the form, but it's clearly visible in my photos. I'd like the charge removed.
                Agent: Could you email the photos to us?
                Customer: Of course. If necessary, I'll dispute it with my card provider, but I'd rather resolve it with you.
            """,
            "Always photograph a rental car before and after use. If you're charged unfairly, stay calm, present your evidence, state clearly what you want and explain what you'll do if it isn't resolved.", """
            M|How can you best protect yourself when renting a car?|Take dated photos of the car before you drive away.|Trust the company's form.|Only rent expensive cars.|Evidence protects you.
            M|What's the best way to challenge the charge?|Present your photos and ask for the charge to be removed.|Refuse to speak to them.|Pay and complain online.|Evidence plus a clear request.
            M|Which sentence shows a next step without sounding aggressive?|If necessary, I'll dispute it with my bank, but I'd rather resolve it with you.|I'll sue you all!|You're thieves.|Firm but cooperative.
            F|I'd like to ___ a charge on my bill.|query;question;dispute|'query a charge'.
            F|That damage was ___ there when I collected the car.|already|Stating your position.
            F|I'd ___ resolve it with you directly.|rather|'I'd rather…' = I'd prefer to.
            X|The scratch was there before I have taken the car.|The scratch was there before I took the car.|Past simple after 'before' for a completed past action.
            A|I have photos taken at the time of pick-up.
            T|Make the complaint more measured.|You're trying to cheat me!|I believe this charge is incorrect, and I have evidence that the damage was already there.;I think there's been a mistake; my photos show the scratch at pick-up.|Calm language is more effective.
            O|Put the conversation in order.|Explain which charge you're querying.;State that the damage was already there.;Provide your evidence.;Ask for the charge to be removed.|Query, position, evidence, request.
            Q|Thank you for the photos. I can see the scratch clearly in them. I'll remove the charge and send you a confirmation email within twenty-four hours.|What does the agent decide?|To remove the charge|To reduce it by half|To keep the charge|'I'll remove the charge'.
            Q|Next time, ask the staff to mark every scratch on the form before you leave. Photos help, but a signed form is the strongest evidence.|What advice is given for next time?|Get every scratch marked on the form|Rent from a different company|Avoid taking photos|'a signed form is the strongest evidence.'
            D|That damage was already there when I collected the car.
            W|Write an email to a car rental company disputing a charge for damage you didn't cause. Include the booking reference, your evidence and your request.|Dear Sir or Madam, I'm writing about booking reference RX4471. I've been charged 12,000 rupees for a dent on the front bumper. This dent was already there when I collected the car, as shown in the attached photos taken at pick-up on 4 May. I'd like the charge removed. Please confirm by email. Kind regards, Kavya Nair|45
            """),
        A2Situation("travel-insurance-claim", "Making a travel insurance claim", "Explain what happened and check what's covered",
            listOf("I need to make a claim for… | Opening", "The incident happened on… | Giving details", "I reported it to the police the same day. | Showing action taken",
                "Is that covered under my policy? | Checking cover", "What supporting documents do you need? | Asking about evidence", "How long does the process usually take? | Asking about time"),
            """
                Customer: I need to make a claim for a stolen bag while I was in Rome.
                Agent: I'm sorry to hear that. When did it happen?
                Customer: The incident happened on the twelfth of May at a café. I reported it to the police the same day.
                Agent: Do you have the police report?
                Customer: Yes. My camera was in the bag. Is that covered under my policy?
                Agent: Electronics are covered up to forty thousand rupees, minus the excess.
                Customer: What supporting documents do you need?
                Agent: The police report and receipts or bank statements for the items.
                Customer: How long does the process usually take?
                Agent: About four to six weeks.
            """,
            "Insurance claims need evidence: police reports, receipts, medical records. Report incidents quickly, keep copies of everything and check limits and exclusions in your policy before you claim.", """
            M|What should you do first if something is stolen abroad?|Report it to the local police and get a written report.|Wait until you get home.|Post about it online.|A police report supports your claim.
            M|What does 'excess' mean?|The amount you pay before the insurer pays the rest|The maximum the insurer pays|An extra bonus|You pay the first part.
            M|Which question checks coverage?|Is my laptop covered under my policy?|Will you pay everything?|Is insurance good?|Ask specifically.
            F|I need to make a ___ for a lost suitcase.|claim|'make a claim'.
            F|I ___ it to the police the same day.|reported|'report something to the police'.
            F|What supporting ___ do you need?|documents;evidence|Asking about evidence.
            X|My bag was stolen while I was sitting at café.|My bag was stolen while I was sitting at a café.;My bag was stolen while I was sitting in a café.|Use an article with a singular countable noun.
            A|Is that covered under my travel insurance policy?
            T|Make the description clearer for the insurer.|Some guy took my stuff somewhere in Rome.|My bag, containing a camera and my wallet, was stolen at a café in central Rome on 12 May.;On 12 May, my bag was stolen at a café in Rome.|Insurers need specific facts.
            O|Put the claim process in order.|Report the incident to the police.;Contact the insurer to start a claim.;Send the required documents.;Wait for the insurer's decision.|Report, contact, submit, wait.
            Q|Unfortunately, the policy doesn't cover items left unattended. If you left the bag on a chair while you went to the counter, the claim may be rejected.|When might the claim be rejected?|If the bag was left unattended|If the bag was very expensive|If it happened in Italy|'the policy doesn't cover items left unattended.'
            Q|The bag was hanging on my chair, and I was sitting right next to it. Someone took it while I was talking to the waiter.|What is the customer explaining?|The bag wasn't left unattended.|She left the bag at the hotel.|She lost the bag on the train.|'I was sitting right next to it.'
            D|I reported the theft to the police on the same day.
            W|Write an email to your travel insurer to start a claim for luggage lost by an airline. Include what happened, what was lost and what documents you have.|Dear Claims Team, I would like to make a claim under policy number TI-58201. On 3 June, my suitcase was lost on a flight from Dubai to Kochi, and the airline has confirmed it cannot be found. It contained clothes and a tablet worth about 30,000 rupees. I have the airline's lost baggage report and receipts for the tablet. Please let me know what else you need.|50
            """),
        A2Situation("hotel-negotiation", "Negotiating at a hotel", "Ask for a better room or a fair rate",
            listOf("I'm afraid the room isn't quite what we expected. | Raising a problem", "The website described it as… | Comparing with the description",
                "Would it be possible to move to…? | Asking for a change", "Is there anything you could do about the rate? | Negotiating price",
                "We're staying for a week, so… | Giving a reason", "That would be much appreciated. | Thanking"),
            """
                Guest: Good evening. I'm afraid the room isn't quite what we expected. The website described it as having a sea view, but it faces the car park.
                Receptionist: I'm very sorry. All our sea-view rooms are booked tonight.
                Guest: Would it be possible to move to one tomorrow? We're staying for a week, so it makes a real difference.
                Receptionist: I can move you tomorrow afternoon.
                Guest: Thank you. And is there anything you could do about tonight's rate, since we didn't get what we booked?
                Receptionist: I'll take twenty per cent off tonight and include breakfast.
                Guest: That would be much appreciated.
            """,
            "When a hotel doesn't match its description, refer to what was promised, ask for a specific solution and give reasons. Staying calm and polite makes staff much more willing to help.", """
            M|Your room doesn't match the description. What's the best opening?|I'm afraid the room isn't what the website described.|This is a disaster!|I want my money back right now.|Calm and specific.
            M|How can you strengthen your request for a better room?|Mention that you're staying for a week.|Threaten a bad review.|Say you're very important.|Reasons help.
            M|The hotel can't move you tonight. What could you ask?|Could you adjust tonight's rate, since the room isn't what we booked?|Then I'm leaving forever.|Never mind.|Ask for compensation.
            F|The website ___ it as having a balcony.|described|Comparing with the description.
            F|Would it be ___ to move to a quieter room?|possible|Asking for a change.
            F|That would be much ___.|appreciated|Thanking.
            X|Could you give us other room?|Could you give us another room?;Could you give us a different room?|'another' + singular noun.
            A|Is there anything you could do about the rate?
            T|Make the request more polite.|Give me a better room.|Would it be possible to move to a room with a view?;Could we possibly move to a quieter room?|Use polite question forms.
            O|Put the conversation in order.|Explain the problem politely.;Refer to what was promised.;Ask for a specific solution.;Thank them for their help.|Problem, promise, request, thanks.
            Q|I can offer you an upgrade to a suite for the rest of your stay, at no extra charge. It has a balcony overlooking the beach.|What does the receptionist offer?|A free upgrade to a suite|A discount on the next stay|A different hotel|'an upgrade to a suite… at no extra charge.'
            Q|That's very generous, thank you. We'll definitely mention how helpful you've been in our review.|How does the guest respond?|Thanks her and promises a positive review|Asks for more|Complains again|'mention how helpful you've been in our review.'
            D|The website described the room as having a sea view.
            W|You booked a "quiet room" but it's next to a noisy bar. Write what you would say at reception to ask for a solution.|Good evening. I'm afraid our room isn't quite what we expected. We booked a quiet room, but it's directly above the bar, and the music continues until two in the morning. We're here for five nights, so it makes a big difference. Would it be possible to move to a room on a higher floor?|40
            """),
        A2Situation("dinner-host-abroad", "Being a guest at a foreign home", "Handle cultural differences politely at dinner",
            listOf("Thank you so much for having me. | Arriving", "I've brought a little something for you. | Giving a gift", "Is there anything I should know about…? | Asking about customs",
                "This is delicious. What's in it? | Complimenting food", "I'm afraid I don't eat…, but… | Explaining a dietary need", "I've had a wonderful evening. | Leaving"),
            """
                Hiroshi: Welcome! Please come in.
                Ananya: Thank you so much for having me. I've brought a little something for you — some tea from Darjeeling.
                Hiroshi: How kind! Please take your shoes off here.
                Ananya: Of course. Is there anything I should know about eating with chopsticks?
                Hiroshi: Just don't stick them upright in the rice.
                Ananya: Good to know. This is delicious. What's in it?
                Hiroshi: Fish and seaweed.
                Ananya: I'm afraid I don't eat raw fish, but I'd love to try the vegetables.
                Hiroshi: Of course! Have some tempura.
                Ananya: I've had a wonderful evening. Thank you.
            """,
            "As a guest abroad, it's polite to bring a small gift, ask about customs rather than guess, explain dietary needs politely with an alternative and express appreciation clearly.", """
            M|You aren't sure about a local custom. What should you do?|Ask politely: 'Is there anything I should know about…?'|Do what you do at home.|Avoid eating.|Asking shows respect.
            M|How can you explain that you don't eat something?|I'm afraid I don't eat meat, but everything else looks wonderful.|Yuck, I hate meat.|Take that away.|Polite and appreciative.
            M|Which comment shows appreciation for the food?|This is delicious. How did you make it?|It's okay.|My mother cooks better.|Specific compliments.
            F|Thank you so much for ___ me.|having;inviting|'Thank you for having me'.
            F|Is there anything I should ___ about table manners here?|know|Asking about customs.
            F|I'm ___ I don't eat pork, but this looks lovely.|afraid|Softening a refusal.
            X|Thanks so much for invite us tonight.|Thanks so much for inviting us tonight.|'for' + -ing.
            A|Is there anything I should know about local customs?
            T|Make the refusal more polite.|I don't eat that.|I'm afraid I don't eat beef, but I'd love to try the rice.;I'm sorry, I don't eat beef, but the vegetables look delicious.|Soften and offer an alternative.
            O|Put the evening in order.|Thank your host and give a gift.;Follow and ask about customs.;Compliment the food.;Thank them warmly when leaving.|Arrive, ask, appreciate, leave.
            Q|In our culture, it's polite to leave a little food on your plate. It shows you've been given enough. If you finish everything, I'll think you're still hungry!|What does leaving food on the plate mean in this culture?|You've been given enough food.|You didn't like the food.|You want to leave early.|'It shows you've been given enough.'
            Q|Really? At home, finishing everything shows you enjoyed it. I'm glad you told me — otherwise I'd have kept eating all night!|How are the customs different?|At the guest's home, finishing everything shows enjoyment.|They are the same.|At the guest's home, people never finish their food.|'finishing everything shows you enjoyed it.'
            D|Thank you so much for having me; I've had a wonderful evening.
            W|Write a short thank-you message to a foreign family who invited you to dinner. Mention something you enjoyed and something you learned about their culture.|Dear Mr and Mrs Tanaka, thank you so much for having me on Saturday. The dinner was delicious, especially the miso soup, and I loved hearing about your trip to Kyoto. I also learned that it's polite to say 'itadakimasu' before eating, which I'll remember. I hope I can return the invitation when you visit India.|45
            """),
        A2Situation("police-report-abroad", "Reporting a crime abroad", "Give a clear statement to the police",
            listOf("I'd like to report a theft. | Opening", "It happened at approximately… | Giving the time", "The person was wearing… | Describing someone",
                "I'm not completely sure, but I think… | Expressing uncertainty", "I'll need a copy of the report for my insurance. | Requesting documentation",
                "Is there anything else you need from me? | Checking"),
            """
                Officer: How can I help you?
                Rajiv: I'd like to report a theft. My phone was taken from my hand at the train station.
                Officer: When did this happen?
                Rajiv: At approximately half past six this evening, on platform three.
                Officer: Did you see the person?
                Rajiv: Briefly. He was wearing a grey hoodie and a black cap. I'm not completely sure, but I think he was about twenty.
                Officer: Did anyone else see it?
                Rajiv: A woman tried to stop him. She might be a witness.
                Officer: Okay. I'll write the report.
                Rajiv: I'll need a copy of the report for my insurance. Is there anything else you need from me?
            """,
            "When reporting a crime, give facts in order: what, when, where, who. Say clearly when you're not sure — accurate uncertainty is better than invented detail. Always ask for a copy of the report.", """
            M|You aren't certain about a detail. What should you say?|I'm not completely sure, but I think he had a beard.|He definitely had a beard.|I don't know anything.|Honest uncertainty is valuable.
            M|What information should a statement include?|What happened, when, where and who was involved|Only how you feel|Your opinion of the city|Facts in order.
            M|Why ask for a copy of the report?|You'll need it for an insurance claim.|To keep as a souvenir.|To show friends.|Insurers require it.
            F|I'd like to ___ a theft.|report|'report a crime'.
            F|It happened at ___ seven o'clock.|approximately;about;around|Giving the time.
            F|The person was ___ a red jacket.|wearing|Describing clothing.
            X|Someone has stolen my wallet yesterday.|Someone stole my wallet yesterday.|Past simple with a finished time like 'yesterday'.
            A|I'm not completely sure, but I think he was quite tall.
            T|Make the statement more precise.|Some guy took my bag somewhere earlier.|A man took my bag from my table at the Central Café at about two o'clock.;At around 2 p.m., a man stole my bag from a café on Main Street.|Who, what, where, when.
            O|Put the statement in order.|Say what you want to report.;Explain what happened, where and when.;Describe the person.;Ask for a copy of the report.|What, details, description, document.
            Q|If your phone has a tracking app, check it now. If it shows a location, don't go there yourself. Tell us and we'll send officers.|What does the officer advise?|Tell the police the location instead of going there|Go and get the phone back|Buy a new phone immediately|'don't go there yourself.'
            Q|You should also contact your bank and block your cards, and change the passwords on your email and social media.|What else should the victim do?|Block cards and change passwords|Leave the country|Call a lawyer|'block your cards, and change the passwords'.
            D|I'll need a copy of the report for my insurance company.
            W|Write a short statement for the police about a theft you witnessed. Include what happened, when, where and a description of the person.|At about 4.30 p.m. on Tuesday, I was waiting at the bus stop on Station Road. A young man on a bicycle grabbed a handbag from an elderly woman and rode towards the market. He was wearing a blue T-shirt and a white helmet. I'm not completely sure, but I think he was in his late teens.|45
            """),
        A2Situation("airline-compensation", "Claiming compensation from an airline", "Get compensation for a long delay",
            listOf("My flight was delayed by… | Stating the problem", "According to the regulations, passengers are entitled to… | Citing rights",
                "The reason given was… | Reporting the reason", "This caused me to miss… | Explaining consequences", "I'm requesting compensation of… | Stating your claim",
                "I look forward to your response within… | Setting a timeframe"),
            """
                Agent: How can I help?
                Passenger: My flight from Delhi to London was delayed by seven hours last Thursday. According to the regulations, passengers are entitled to compensation for delays over three hours.
                Agent: What was the reason given?
                Passenger: The reason given was a technical fault, which is within the airline's control.
                Agent: I see.
                Passenger: This caused me to miss a job interview. I'm requesting the compensation set by the regulations, and the cost of my hotel.
                Agent: Please submit the claim form with your boarding pass and receipts.
                Passenger: I'll do that today. I look forward to your response within fourteen days.
            """,
            "When claiming compensation, know your rights, give the flight details and the cause of the delay, explain the consequences and state exactly what you're claiming. Keep boarding passes and receipts.", """
            M|What makes an airline compensation claim strongest?|Flight details, the cause of the delay and reference to your rights|Describing how angry you were|Posting on social media first|Facts and rights.
            M|Why does the cause of the delay matter?|Airlines usually only pay if the cause was within their control.|It doesn't matter at all.|Weather delays pay more.|Control matters.
            M|Which sentence states a clear claim?|I'm requesting compensation of 600 euros and reimbursement of my hotel cost.|Give me something.|I want lots of money.|Specific amounts.
            F|My flight was ___ by seven hours.|delayed|Stating the problem.
            F|Passengers are ___ to compensation.|entitled|'entitled to'.
            F|This ___ me to miss my connecting flight.|caused|'cause someone to do'.
            X|The flight was delayed of five hours.|The flight was delayed by five hours.|'delayed by' + time.
            A|The reason given was a technical problem with the aircraft.
            T|Make the claim more formal.|You owe me money for that terrible delay.|I am writing to request compensation for the seven-hour delay to flight AI 161.;I'm requesting compensation for the delay to my flight on 4 May.|Formal, specific.
            O|Put the complaint in order.|Give the flight details and the delay.;State the reason and your rights.;Explain the consequences.;State your claim and a deadline for response.|Details, rights, impact, claim.
            Q|I'm sorry, but bad weather counts as an extraordinary circumstance, so no compensation is due. However, we will refund your meal costs.|Why won't the airline pay compensation?|Bad weather is an extraordinary circumstance.|The delay was too short.|The passenger complained too late.|'bad weather counts as an extraordinary circumstance'.
            Q|But other flights left on time that evening. If the weather was the problem, why were they not delayed?|How does the passenger challenge the airline?|By pointing out other flights left on time|By accepting the explanation|By asking for a meal voucher|'other flights left on time that evening.'
            D|According to the regulations, passengers are entitled to compensation.
            W|Write an email to an airline requesting compensation for a cancelled flight. Include flight details, the reason given, the consequences and your request.|Dear Customer Relations, I'm writing about flight 6E 512 from Mumbai to Goa on 18 April, which was cancelled four hours before departure. The reason given was a crew shortage, which is within the airline's control. As a result, I missed my brother's wedding reception. I'm requesting full compensation and a refund of my taxi costs. I look forward to your reply within fourteen days.|50
            """),
        A2Situation("cultural-faux-pas", "Recovering from a cultural mistake", "Apologise and learn after accidentally offending someone",
            listOf("I'm so sorry — I didn't realise. | Apologising immediately", "I hope I didn't cause any offence. | Checking", "Could you tell me what I should have done? | Asking to learn",
                "In my culture, … so I wasn't aware. | Explaining without excusing", "Thank you for explaining. | Appreciating", "I'll remember that. | Committing"),
            """
                Ines: Oh — you gave me the gift with your left hand.
                Aman: I'm so sorry — I didn't realise. I hope I didn't cause any offence.
                Ines: Don't worry. It's just that here, we usually give and receive things with the right hand, or both hands.
                Aman: Could you tell me what else I should know? In my culture, it's actually similar for food, so I really should have thought.
                Ines: Honestly, it's fine. And you can relax — people know visitors make mistakes.
                Aman: Thank you for explaining. I'll remember that.
            """,
            "If you make a cultural mistake, apologise quickly and simply, show curiosity rather than defensiveness and thank the person for explaining. Most people appreciate visitors who want to learn.", """
            M|You realise you've offended someone by accident. What should you do?|Apologise simply and ask what you should have done.|Pretend nothing happened.|Explain at length that it's not a problem in your country.|Apologise and learn.
            M|Which response shows curiosity?|Could you tell me more about the custom?|Well, it's a strange custom.|That's silly.|Curiosity shows respect.
            M|Why avoid long explanations of your own culture?|They can sound like excuses.|They're always boring.|They're rude by nature.|Keep it short.
            F|I hope I didn't cause any ___.|offence;offense|'cause offence'.
            F|In my culture, it's different, so I wasn't ___.|aware|'aware of' = knowing.
            F|Thank you for ___.|explaining|'Thank you for' + -ing.
            X|Sorry, I didn't knew this rule.|Sorry, I didn't know about this custom.;Sorry, I didn't know this rule.|Base form after 'didn't'.
            A|Could you tell me what I should have done?
            T|Make the response less defensive.|Well, nobody told me, so it's not my fault.|I'm sorry; I didn't know. Thank you for telling me.;I'm sorry, I wasn't aware of that. I'll remember for next time.|Accept and learn.
            O|Put the response in order.|Apologise immediately.;Check you haven't offended them.;Ask what you should have done.;Thank them and commit to remembering.|Apologise, check, learn, thank.
            Q|Please don't worry. Honestly, I appreciate that you asked. Most visitors don't even notice.|How does the host feel?|She appreciates that he asked.|She is very offended.|She wants him to leave.|'I appreciate that you asked.'
            Q|Here, pointing at people with one finger is considered rude. People usually gesture with the whole hand.|What custom does the speaker explain?|Pointing with one finger is rude.|Shaking hands is rude.|Smiling at strangers is rude.|'pointing at people with one finger is considered rude.'
            D|I'm so sorry; I didn't realise that was considered rude.
            W|You accidentally wore shoes into a temple abroad. Write what you would say to the person who pointed it out.|I'm so sorry; I didn't realise. I hope I haven't caused any offence. I'll take them off straight away. Could you tell me if there's anything else I should know before going inside? Thank you for explaining; I really want to be respectful.|35
            """),
        A2Situation("blocked-card-abroad", "Dealing with a blocked card abroad", "Explain the problem and get your card working",
            listOf("My card has been declined. | Stating the problem", "I'm currently travelling in… | Giving context", "I did inform you before I left. | Referring to past action",
                "Could you unblock it as a matter of urgency? | Requesting urgent action", "What security checks do you need to do? | Cooperating", "Is there an emergency option if…? | Asking about alternatives"),
            """
                Agent: How can I help you today?
                Divya: My card has been declined three times. I'm currently travelling in Vietnam.
                Agent: For security, the system blocked it after an unusual transaction.
                Divya: I did inform you before I left, through the app.
                Agent: I'm sorry; that note doesn't seem to have been applied.
                Divya: Could you unblock it as a matter of urgency? I need to pay my hotel tonight. What security checks do you need to do?
                Agent: I'll send a code to your phone… Thank you. It's unblocked now.
                Divya: Is there an emergency option if it happens again?
                Agent: Yes, you can request emergency cash at our partner banks.
            """,
            "Before travelling, tell your bank where you're going and carry a second card. If a card is blocked, call the number on the back, stay calm, explain the urgency and cooperate with security checks.", """
            M|What should you do before travelling abroad?|Inform your bank of your travel dates and destination.|Withdraw all your money in cash.|Leave your cards at home.|Prevention avoids blocks.
            M|How can you show urgency politely?|Could you unblock it as a matter of urgency? I need to pay my hotel tonight.|Fix it now!|I don't care about security.|Polite urgency with a reason.
            M|Why cooperate with security checks?|They protect your account from fraud.|They're optional.|They make the call longer for no reason.|Security is for your benefit.
            F|My card has been ___.|declined;blocked;rejected|Stating the problem.
            F|Could you unblock it as a matter of ___?|urgency|'as a matter of urgency' = urgently.
            F|I'm currently ___ in Vietnam.|travelling;traveling;staying|Giving context.
            X|I informed you before I have left.|I informed you before I left.|Past simple after 'before'.
            A|Is there an emergency option if my card is blocked again?
            T|Make the explanation clearer.|My card isn't working, help.|My debit card has been declined three times today; I'm travelling in Thailand.;My card was declined at my hotel and two shops this morning; I'm abroad.|Specific details help the bank.
            O|Put the call in order.|Explain the card has been declined.;Give context about your travel.;Request urgent help and complete security checks.;Ask about emergency options.|Problem, context, fix, backup.
            Q|The transaction that triggered the block was a payment of eighty thousand rupees in Ho Chi Minh City. Did you make that payment?|Why was the card blocked?|An unusually large payment|The card had expired|The customer reported it lost|'a payment of eighty thousand rupees'.
            Q|No! I've only spent about five thousand. I definitely didn't make that payment.|What does the customer's answer suggest?|Someone may have used her card fraudulently.|She forgot about a payment.|The bank made a calculation error.|She denies making a large payment.
            D|I did inform you of my travel plans before I left.
            W|Write a message to your bank through its app explaining that your card was blocked abroad and asking for help urgently.|Hello, my debit card ending in 4417 was blocked this morning while I was trying to pay at a hotel in Bangkok. I'm travelling in Thailand until 20 March, and I informed the bank before I left. Could you unblock it as a matter of urgency? I'm happy to complete any security checks you need.|45
            """),
        A2Situation("welcoming-colleague", "Welcoming a colleague from abroad", "Help a new international colleague settle in",
            listOf("Welcome to the team! How was your journey? | Greeting", "If there's anything you need, just let me know. | Offering help",
                "It might help to know that… | Sharing useful information", "Things work a bit differently here. For example, … | Explaining differences",
                "Would you like to join us for lunch? | Including them", "Don't hesitate to ask, however small the question. | Encouraging questions"),
            """
                Riya: Welcome to the team, Lucas! How was your journey?
                Lucas: Long, but fine, thanks.
                Riya: If there's anything you need, just let me know. It might help to know that most people here arrive around half past nine, and lunch is at one.
                Lucas: Great. Is it normal to call people by their first names?
                Riya: Yes, with colleagues. Things work a bit differently with senior directors, though. For example, we usually say 'sir' or 'ma'am' in formal meetings.
                Lucas: Good to know.
                Riya: Would you like to join us for lunch? And don't hesitate to ask, however small the question.
            """,
            "When welcoming someone from another country, share practical information, explain unwritten rules gently, include them socially and make it easy for them to ask questions.", """
            M|What helps a new international colleague most?|Practical information and an invitation to join social activities|Leaving them alone to adjust|Telling them everything on day one|Practical help and inclusion.
            M|How can you explain an unwritten rule?|It might help to know that meetings usually start a few minutes late here.|You're doing it wrong.|Everyone knows that.|Gentle and informative.
            M|Which phrase encourages questions?|Don't hesitate to ask, however small the question.|Don't ask too many questions.|You should know this already.|Make asking easy.
            F|If there's ___ you need, just let me know.|anything|Offering help.
            F|It might help to ___ that lunch is at one.|know|Sharing information.
            F|Don't ___ to ask questions.|hesitate|'Don't hesitate to' = feel free to.
            X|Welcome in our team!|Welcome to our team!|'welcome to'.
            A|Would you like to join us for lunch today?
            T|Make the explanation friendlier.|You can't wear jeans here.|It might help to know that people usually wear formal clothes on weekdays here.;Just so you know, most people dress quite formally during the week.|Explain gently.
            O|Put the welcome in order.|Welcome them to the team.;Offer general help.;Share practical information.;Invite them to a social activity.|Greet, offer, inform, include.
            Q|One thing that surprised me is how indirect people are here. When someone says 'I'll try', it often means 'probably not'.|What surprised the new colleague?|People's indirect communication style|The long working hours|The food|'how indirect people are here.'
            Q|That's a really good observation. If you're not sure what someone means, it's absolutely fine to ask, 'So, can I expect it by Friday?'|What does the colleague advise?|Ask a direct follow-up question to check|Always assume the answer is no|Complain to the manager|'it's absolutely fine to ask'.
            D|If there's anything you need, just let me know.
            W|Write a welcome email to a new colleague who has just moved from another country. Offer help, share two useful pieces of information and invite them to something.|Hi Sofia, welcome to the team! I hope you're settling in well. If there's anything you need, just let me know. It might help to know that most people take lunch at one in the cafeteria on the ground floor, and the team meeting is every Monday at ten. Would you like to join a few of us for dinner on Friday? Don't hesitate to ask about anything.|50
            """),
    )
}
