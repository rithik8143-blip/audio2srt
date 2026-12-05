package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 21–30: services, money and complaints. */
internal object B1Situations3 {
    val all = listOf(
        A2Situation("bill-dispute", "Questioning a bill", "Explain a billing mistake and ask for a correction",
            listOf("I'm calling about my latest bill. | Starting the call", "I think there's been a mistake. | Raising the problem",
                "I've been charged for… but I didn't use it. | Explaining the error", "Could you check that for me, please? | Asking them to check",
                "Will the amount be refunded or taken off my next bill? | Asking how it will be corrected", "Could you send me an email to confirm? | Asking for confirmation"),
            """
                Customer: Hello, I'm calling about my latest phone bill. I think there's been a mistake.
                Agent: I'm sorry to hear that. What seems to be the problem?
                Customer: I've been charged for international calls, but I haven't made any.
                Agent: Let me check… You're right. It looks like a system error. I apologise.
                Customer: Will the amount be refunded or taken off my next bill?
                Agent: It will be taken off your next bill — that's eight hundred and forty rupees.
                Customer: Could you send me an email to confirm, please?
                Agent: Of course. You'll receive it within an hour.
            """,
            "When you question a bill, have the bill in front of you, explain exactly which charge is wrong and ask for written confirmation of the correction.", """
            M|How should you start the call?|I'm calling about my latest bill. I think there's been a mistake.|Your company is stealing my money!|Why is my bill wrong?|Explain politely why you're calling.
            M|Which sentence explains the problem clearly?|I've been charged for a service I didn't use.|The bill is bad.|Something is wrong, I don't know what.|Be specific.
            M|The agent agrees to correct it. What should you ask?|Could you send me an email to confirm, please?|Are you sure?|OK, bye.|Ask for written confirmation.
            F|I think there's ___ a mistake on my bill.|been|'There's been a mistake' = present perfect.
            F|I've been ___ twice for the same thing.|charged|'be charged' = asked to pay.
            F|Will the amount be ___ to my account?|refunded;returned|'refund' = give money back.
            X|I have been charged for a service which I didn't used.|I have been charged for a service which I didn't use.|After 'didn't', use the base verb.
            A|I've been charged twice for the same delivery.
            T|Make this complaint calmer and clearer.|Your bill is completely wrong!|I think there's a mistake on my bill. I've been charged twice for the same item.;I'm calling because I think my bill has a mistake. Could you check it?|Explain the problem calmly and specifically.
            O|Put the call in order.|I'm calling about my electricity bill.;What seems to be the problem?;It's much higher than usual, but we were away all month.;Let me check the meter reading.|Purpose, question, problem, action.
            Q|The meter reading was estimated because our staff couldn't get into your building. If you send us a photo of your meter, we'll correct the bill.|What should the customer do?|Send a photo of the meter|Pay the full bill|Change company|'If you send us a photo of your meter, we'll correct the bill.'
            Q|I've removed the extra charge. Your new total is two thousand one hundred rupees, and the payment date has been moved to the twentieth to give you time.|Why was the payment date moved?|To give the customer time|Because of a holiday|Because the bill was lost|'to give you time'.
            D|I think there's been a mistake on my latest bill.
            W|Write a short email to a company about a mistake on your bill. Say what the mistake is and what you want.|Dear Sir or Madam, I am writing about my bill for March. I have been charged for a premium channel package, but I did not order it. Could you please remove this charge and send me a corrected bill? Thank you, Neha Gupta|35
            """),
        A2Situation("insurance-claim", "Making an insurance claim", "Report damage and understand the claim process",
            listOf("I'd like to make a claim on my home insurance. | Starting the call", "The damage happened on… when… | Describing what happened",
                "I've taken photos of the damage. | Mentioning evidence", "What documents do I need to send? | Asking about the process",
                "How long does it usually take? | Asking about time", "Is there an excess I need to pay? | Asking about costs"),
            """
                Customer: Good morning. I'd like to make a claim on my home insurance.
                Agent: Certainly. Can you tell me what happened?
                Customer: Last night, a pipe burst in the flat above, and water came through our ceiling. Our sofa and carpet were damaged.
                Agent: I'm sorry to hear that. Have you taken any photos?
                Customer: Yes, I took photos this morning.
                Agent: Good. Please send them with the claim form and any receipts for the damaged items.
                Customer: How long does it usually take?
                Agent: About two weeks after we receive everything. There's an excess of two thousand rupees.
            """,
            "When you make a claim, report it quickly, describe what happened in order and keep evidence: photos, receipts and the names of anyone involved.", """
            M|How should you start the call?|I'd like to make a claim on my home insurance.|I want my money.|Something bad happened.|Say clearly what you want to do.
            M|Which description is most useful?|Last night a pipe burst upstairs, and water damaged our sofa and carpet.|There's water everywhere.|It's terrible.|Give time, cause and damage.
            M|What is an 'excess'?|The amount you pay before the insurance pays the rest|A free extra service|A type of document|The excess is your part of the cost.
            F|I'd like to make a ___ on my insurance.|claim|'make a claim'.
            F|Water came ___ the ceiling.|through|'through' = from one side to the other.
            F|I've ___ photos of the damage.|taken|take photos.
            X|The pipe was burst last night.|The pipe burst last night.|'burst' here is not passive.
            A|What documents do I need to send with the claim form?
            T|Describe the event more clearly.|Car broken.|Someone drove into my car while it was parked outside my house.;My car was damaged in the car park yesterday evening.|Use a full sentence with what, when and where.
            O|Put the call in order.|I'd like to report damage to my car.;What happened?;A tree fell on it during the storm.;Please send us photos and the repair estimate.|Purpose, question, explanation, instructions.
            Q|Your policy covers accidental damage to your phone, but not loss. If you've lost it, unfortunately we can't pay for a replacement.|What is NOT covered?|Losing the phone|Accidental damage|Screen repairs|'not loss'.
            Q|We'll send an assessor to look at the damage on Thursday. After that, we'll tell you how much we can pay.|What will happen on Thursday?|An assessor will look at the damage.|The customer will be paid.|The claim will be closed.|'We'll send an assessor to look at the damage on Thursday.'
            D|I'd like to make a claim on my home insurance.
            W|Write a short description of an accident for an insurance claim: what happened, when and what was damaged.|On Saturday 4 May at about 8 p.m., a strong wind blew a tree branch onto our car, which was parked outside our house. The windscreen was broken and the roof was badly scratched. I have attached photos.|35
            """),
        A2Situation("cancel-subscription", "Cancelling a subscription", "Cancel clearly and refuse offers politely",
            listOf("I'd like to cancel my subscription, please. | Stating your aim", "I'm not using it enough. | Giving a reason",
                "Thanks, but I've already decided. | Refusing an offer", "Will I be charged again? | Checking payments",
                "When will the cancellation take effect? | Asking about dates", "Could I have a reference number? | Asking for proof"),
            """
                Customer: Hello, I'd like to cancel my gym subscription, please.
                Agent: I'm sorry to hear that. May I ask why?
                Customer: I'm moving to another city next month.
                Agent: We have branches in other cities. Would you like to transfer your membership?
                Customer: Thanks, but there isn't one near my new home. I've already decided.
                Agent: I understand. The cancellation will take effect at the end of this month.
                Customer: Will I be charged again?
                Agent: No, this month's payment will be the last.
                Customer: Could I have a reference number, please?
            """,
            "Companies often try to keep customers with special offers. If you've decided, thank them, repeat your decision clearly and ask for a reference number.", """
            M|The agent offers you a discount to stay. You've decided to leave. You say:|Thanks, but I've already decided to cancel.|Shut up and cancel it.|Maybe… I don't know.|Be polite but firm.
            M|Which question checks you won't pay again?|Will I be charged again after this month?|Why is it so expensive?|Do you like your job?|Ask about future payments.
            M|Why should you ask for a reference number?|To prove that you cancelled|To get a discount|To join again|A reference number is proof.
            F|I'd like to ___ my subscription.|cancel|'cancel' = stop.
            F|When will the cancellation take ___?|effect|'take effect' = start to happen.
            F|Will I be ___ again next month?|charged|'charged' = asked to pay.
            X|I want to cancel my subscription because I don't use it since months.|I want to cancel my subscription because I haven't used it for months.|Use present perfect with 'for' + period.
            A|Thanks for the offer, but I've already decided to cancel.
            T|Refuse this offer politely but firmly.|You can have two months free if you stay.|Thank you, but I've already decided to cancel.;That's kind, but I'd still like to cancel, please.|Thank them and repeat your decision.
            O|Put the call in order.|I'd like to cancel my magazine subscription.;May I ask why?;I don't have time to read it any more.;No problem. It will end after this month's issue.|Request, question, reason, confirmation.
            Q|You signed a twelve-month contract, so if you cancel now, there's a fee of one month's payment. Alternatively, you can pause your membership for up to three months for free.|What can the customer do instead of cancelling?|Pause the membership for free|Get a refund|Change to a cheaper plan|'you can pause your membership for up to three months for free'.
            Q|Your cancellation has been processed. Your reference number is C two seven four nine. You'll receive a confirmation email shortly.|What will the customer receive?|A confirmation email|A refund cheque|A new card|'You'll receive a confirmation email shortly.'
            D|Thank you, but I've already decided to cancel.
            W|Write a short email cancelling a subscription. Give a reason and ask for confirmation.|Dear Customer Services, I would like to cancel my subscription to your music service from the end of this month, as I no longer use it. Could you please confirm the cancellation and tell me that I will not be charged again? Thank you, Rahul Verma|40
            """),
        A2Situation("loan-enquiry", "Asking about a loan", "Ask about interest, repayments and conditions",
            listOf("I'm thinking of taking out a loan for… | Explaining your plan", "What interest rate do you offer? | Asking about interest",
                "How much would the monthly payments be? | Asking about repayments", "Are there any extra charges? | Asking about hidden costs",
                "What happens if I want to pay it back early? | Asking about flexibility", "I'd like to think about it before I decide. | Not deciding immediately"),
            """
                Customer: Good afternoon. I'm thinking of taking out a loan for a second-hand car.
                Officer: How much would you like to borrow?
                Customer: About three lakh rupees. What interest rate do you offer?
                Officer: For car loans, it's ten per cent a year. Over three years, your monthly payment would be about nine thousand seven hundred rupees.
                Customer: Are there any extra charges?
                Officer: There's a processing fee of one per cent.
                Customer: What happens if I want to pay it back early?
                Officer: You can, after six months, with no penalty.
                Customer: Thank you. I'd like to think about it before I decide.
            """,
            "Before you borrow money, ask about the total cost, not just the monthly payment. Ask about fees and what happens if you pay early or late — and never sign on the same day if you're unsure.", """
            M|Which question helps you understand the total cost?|Are there any extra charges or fees?|Can I have the money today?|Is your bank nice?|Ask about hidden costs.
            M|You're not ready to decide. You say:|I'd like to think about it before I decide.|Yes, I'll sign now.|No, never.|It's fine to take time.
            M|What does 'pay it back early' mean?|Repay the loan before the end of the agreed time|Pay late|Borrow more money|'Early' = before the planned date.
            F|I'm thinking of taking ___ a loan.|out|'take out a loan'.
            F|What interest ___ do you offer?|rate|'interest rate'.
            F|How much would the monthly ___ be?|payments;instalments|Regular repayments.
            X|I want to borrow you some money.|I want to borrow some money from you.|borrow from; lend to.
            A|What happens if I want to pay the loan back early?
            T|Make this question more polite.|Tell me your interest rate.|Could you tell me what interest rate you offer?;What interest rate do you offer, please?|Use 'Could you tell me…?'.
            O|Put the conversation in order.|I'd like some information about personal loans.;How much would you like to borrow?;About one lakh.;Our rate is twelve per cent a year.|Request, question, answer, information.
            Q|If you miss a payment, there's a late fee of five hundred rupees, and it may affect your credit score.|What can happen if you miss a payment?|A late fee and a lower credit score|The loan is cancelled.|Nothing|'a late fee… and it may affect your credit score'.
            Q|You'll need your last three salary slips, six months of bank statements and proof of address. We'll give you an answer within forty-eight hours.|When will the customer get an answer?|Within forty-eight hours|Immediately|In a week|'We'll give you an answer within forty-eight hours.'
            D|Are there any extra charges I should know about?
            W|Write three questions you would ask a bank before taking out a loan.|What interest rate do you offer for personal loans? Are there any extra fees or charges? What happens if I want to pay the loan back early?|20
            """),
        A2Situation("escalate-complaint", "Asking to speak to a manager", "Escalate a complaint politely but firmly",
            listOf("I've already called three times about this. | Explaining the history", "I'm afraid that's not acceptable. | Showing it's serious",
                "Could I speak to a supervisor, please? | Asking for someone senior", "I'd like this problem solved by Friday. | Setting a time",
                "If it isn't solved, I'll have to make a formal complaint. | Explaining next steps", "Could I have your name, please? | Recording details"),
            """
                Customer: I've already called three times about my broken fridge, and nobody has come to repair it.
                Agent: I'm sorry. The technician is very busy this week.
                Customer: I'm afraid that's not acceptable. The fridge is under guarantee, and my food is going bad. Could I speak to a supervisor, please?
                Agent: One moment.
                Supervisor: Hello, this is Mr Joshi. I'm sorry for the delay.
                Customer: Thank you. I'd like the fridge repaired or replaced by Friday. If it isn't, I'll have to make a formal complaint.
                Supervisor: I understand. I'll send a technician tomorrow morning myself.
                Customer: Thank you. Could I have your name and a reference number, please?
            """,
            "When a problem isn't solved, stay polite but firm. Explain how many times you've tried, ask for someone senior and say clearly what you want and by when.", """
            M|Your problem still isn't solved after many calls. You say:|I've already called three times. Could I speak to a supervisor?|You're all useless!|I'll never call again.|Be firm and polite.
            M|Which sentence sets a clear time?|I'd like this solved by Friday.|Do it sometime.|Please hurry, maybe.|Give a specific deadline.
            M|Why should you ask for the person's name?|To have a record of who you spoke to|To be friendly|To send them a gift|Names and reference numbers help later.
            F|I'm afraid that's not ___.|acceptable|'not acceptable' = not good enough.
            F|Could I ___ to a supervisor, please?|speak;talk|Asking for someone senior.
            F|If it isn't solved, I'll have to make a formal ___.|complaint|'make a formal complaint'.
            X|I already called three times yesterday and today.|I've already called three times.|Use present perfect for repeated actions up to now.
            A|I'm afraid that's not acceptable. Could I speak to a supervisor, please?
            T|Make this more firm but still polite.|Please, please help me, I don't know what to do.|I've called three times already, and I'd like this solved today, please.;This is the fourth time I've called. Could I speak to a manager, please?|State the facts and what you need.
            O|Put the call in order.|I've called four times about my internet.;I'm sorry. Let me check.;I'd like to speak to a supervisor, please.;Of course. Please hold.|History, response, request, reply.
            Q|I've checked your case. You're right that we should have sent someone last week. I'll give you a refund for this month and send a technician today.|What will the customer get?|A refund for the month and a visit today|A new contract|Nothing|'I'll give you a refund for this month and send a technician today.'
            Q|I'm sorry, the manager isn't available right now. Can I take your number? She'll call you back within two hours.|What does the agent promise?|The manager will call back within two hours.|The problem is solved.|The customer must call again tomorrow.|'She'll call you back within two hours.'
            D|I'm afraid that's not acceptable. Could I speak to a supervisor?
            W|Write a firm but polite email asking for a manager to deal with an unsolved problem. Mention how many times you've contacted them.|Dear Manager, I have contacted your customer service three times about my broken washing machine, which is still under guarantee. Nobody has come to repair it. I would like this solved by Friday. If it is not, I will have to make a formal complaint. Regards, Priya Nair|40
            """),
        A2Situation("warranty-repair", "Getting something repaired under warranty", "Explain a fault and check what is covered",
            listOf("I bought this laptop six months ago, and it's stopped charging. | Explaining the fault", "It's still under warranty. | Mentioning the guarantee",
                "Here's my receipt. | Showing proof", "How long will the repair take? | Asking about time",
                "Could I have a replacement in the meantime? | Asking for help while you wait", "Will I have to pay anything? | Asking about cost"),
            """
                Customer: Hello. I bought this laptop here six months ago, and it's stopped charging.
                Assistant: I'm sorry. Do you have the receipt?
                Customer: Yes, here it is. It's still under warranty, isn't it?
                Assistant: Yes, it has a one-year warranty. We'll need to send it to the service centre.
                Customer: How long will the repair take?
                Assistant: About ten working days.
                Customer: I need a laptop for work. Could I have a replacement in the meantime?
                Assistant: I'm afraid we don't lend laptops, but if the repair takes longer than fifteen days, we'll replace it with a new one.
                Customer: Will I have to pay anything?
                Assistant: No, it's covered by the warranty.
            """,
            "Keep receipts and warranty cards. When something breaks, describe the fault clearly, say when you bought it and ask what is covered before you leave it.", """
            M|Which sentence describes the fault clearly?|It's stopped charging, even with a new cable.|It's broken.|It doesn't do the thing.|Be specific.
            M|What should you show to prove when you bought it?|The receipt|Your ID card|A photo of the box|A receipt shows date and price.
            M|You need the item while it's repaired. You ask:|Could I have a replacement in the meantime?|Give me another one.|What do I do now?|'in the meantime' = while waiting.
            F|It's still ___ warranty.|under|'under warranty'.
            F|It's ___ charging.|stopped|'It's stopped charging' = present perfect.
            F|Will I have to ___ anything?|pay|'Will I have to pay…?'
            X|I have bought this phone six months ago.|I bought this phone six months ago.|Use past simple with 'ago'.
            A|I bought this laptop six months ago, and it's stopped charging.
            T|Describe the problem more clearly.|Phone bad.|My phone switches off by itself several times a day.;The screen on my phone keeps freezing.|Say exactly what happens.
            O|Put the conversation in order.|My headphones have stopped working.;When did you buy them?;Three months ago. Here's the receipt.;They're under warranty, so we'll replace them.|Fault, question, answer, solution.
            Q|The warranty covers faults from the factory, but not water damage. I'm afraid this phone has water inside, so the repair will cost two thousand five hundred rupees.|Why isn't the repair free?|The phone has water damage.|The warranty has ended.|There is no receipt.|'not water damage… this phone has water inside'.
            Q|We've repaired your camera. The problem was a loose connection. We've also cleaned the lens for free. You can collect it any time after four.|What did the shop do for free?|Cleaned the lens|Replaced the camera|Gave a new battery|'We've also cleaned the lens for free.'
            D|It's still under warranty, so the repair should be free.
            W|Write a short email to a shop about a faulty product: what you bought, when, the problem and what you want.|Dear Sir or Madam, I bought a microwave from your shop on 10 January. Since last week, it has stopped heating food, although the light and the timer still work. It is still under warranty. Could you please repair or replace it? I have attached my receipt. Regards, Anita Das|45
            """),
        A2Situation("fraud-report", "Reporting a suspicious payment", "Act quickly and give clear information to your bank",
            listOf("I'd like to report a payment I didn't make. | Starting the call", "I noticed it on my statement this morning. | Explaining how you found it",
                "Please block my card immediately. | Taking action", "I haven't shared my PIN with anyone. | Giving information",
                "Will I get the money back? | Asking about refunds", "What should I do now? | Asking for next steps"),
            """
                Customer: Hello. I'd like to report a payment I didn't make. I noticed it on my statement this morning.
                Agent: I'm sorry to hear that. Can you tell me the amount and the date?
                Customer: Fifteen thousand rupees, on the third of this month, to an online shop I've never used.
                Agent: Have you shared your card details or a one-time password with anyone?
                Customer: No, I haven't. Please block my card immediately.
                Agent: I've blocked it now. We'll investigate, and if it was fraud, you'll get the money back within ten days.
                Customer: What should I do now?
                Agent: Please report it on the government cyber-crime website too, and we'll send you a new card.
            """,
            "If you see a payment you didn't make, call your bank immediately, block your card and report it. The faster you act, the better your chance of getting the money back.", """
            M|You see a payment you didn't make. What should you do first?|Call the bank and ask them to block the card.|Wait and see if it happens again.|Post about it on social media.|Act immediately.
            M|The bank asks if you shared your details. You haven't. You say:|No, I haven't shared my PIN or password with anyone.|Maybe, I don't remember.|Why are you asking me?|Answer clearly and honestly.
            M|Which question asks about the money?|Will I get the money back?|Who did it?|Why did this happen to me?|Ask about refunds.
            F|I'd like to ___ a payment I didn't make.|report|'report' = tell officially.
            F|Please ___ my card immediately.|block;cancel;freeze|Stop the card working.
            F|I haven't ___ my password with anyone.|shared|'share with someone'.
            X|I didn't made this payment.|I didn't make this payment.|After 'didn't', use the base verb.
            A|I noticed a payment on my statement that I didn't make.
            T|Make this report clearer.|Money gone from my account!|There's a payment of five thousand rupees on my account that I didn't make.;Someone has taken five thousand rupees from my account without my permission.|Give the amount and say you didn't make it.
            O|Put the call in order.|I'd like to report a strange payment.;Can you give me the amount and date?;Two thousand rupees, yesterday.;Thank you. I've blocked your card.|Report, question, details, action.
            Q|This payment was made with your card and your one-time password. If you shared the password with someone on the phone, the bank may not be able to refund the money.|When might the bank not refund the money?|If the customer shared the password|If the payment was small|If the shop is abroad|'If you shared the password… the bank may not be able to refund'.
            Q|Your new card will arrive in five working days. Until then, you can still use online banking and withdraw cash at the branch with your ID.|How can the customer get cash before the new card arrives?|At the branch with ID|At any ATM|From a friend's card|'withdraw cash at the branch with your ID'.
            D|Please block my card immediately.
            W|Write a short message to your bank reporting a payment you didn't make. Include the amount, date and what you want them to do.|Dear Sir or Madam, I would like to report a payment of 12,000 rupees on 5 June to an online shop that I have never used. I did not make this payment and have not shared my details with anyone. Please block my card and refund the money. Regards, Kiran Rao|45
            """),
        A2Situation("event-venue", "Booking a venue for an event", "Ask about space, prices and what is included",
            listOf("I'm looking for a venue for about fifty people. | Explaining your needs", "Is it available on the evening of the twelfth? | Checking the date",
                "What's included in the price? | Asking what you get", "Do you provide food, or can we bring our own? | Asking about catering",
                "Is there parking nearby? | Asking about practical details", "Could you hold the date for us until Friday? | Asking for time to decide"),
            """
                Customer: Hello, I'm looking for a venue for my parents' anniversary party, for about fifty people.
                Manager: Certainly. When is the party?
                Customer: On the evening of the twelfth of December. Is the hall available?
                Manager: Yes, it is. The price is twenty-five thousand rupees for five hours.
                Customer: What's included in the price?
                Manager: Tables, chairs, lights and a sound system. Food is extra, but we can recommend caterers.
                Customer: Can we bring our own cake?
                Manager: Of course.
                Customer: Could you hold the date for us until Friday? I need to discuss it with my family.
            """,
            "When booking a venue, check the date, the capacity, what is included, the rules (music, food, time) and the deposit. Ask them to hold the date if you need time.", """
            M|Which question checks the date?|Is the hall available on the twelfth?|Is it nice?|Do you like parties?|Ask about availability.
            M|You're booking a hall and want to know what the price covers. You ask:|What's included in the price?|Why is it so expensive?|Can it be free?|Ask what is included.
            M|You need time to decide. You ask:|Could you hold the date for us until Friday?|Don't give it to anyone ever.|I'll decide one day.|'hold the date' = keep it free for you.
            F|I'm looking for a ___ for about fifty people.|venue;hall;place|'venue' = place for an event.
            F|What's ___ in the price?|included|'included' = part of.
            F|Is there parking ___?|nearby|'nearby' = close.
            X|Can we bring ourself food?|Can we bring our own food?|'our own' = belonging to us.
            A|Do you provide food, or can we bring our own?
            T|Make this enquiry more complete.|Hall free?|Is the hall available on Saturday the fifth for about forty people?;Could you tell me if the hall is free on the fifth for forty guests?|Add the date and number of people.
            O|Put the conversation in order.|I'd like to book a room for a meeting.;For how many people?;About twenty, on Monday morning.;Yes, the small hall is free on Monday.|Request, question, details, answer.
            Q|We need a deposit of five thousand rupees to confirm the booking. If you cancel more than a month before, we'll return the deposit in full.|When will the deposit be returned in full?|If the booking is cancelled more than a month before|Always|Never|'If you cancel more than a month before, we'll return the deposit in full.'
            Q|Music must finish by ten thirty because of the neighbours. After that, guests can stay until eleven, but quietly.|When must the music finish?|By ten thirty|By eleven|By midnight|'Music must finish by ten thirty'.
            D|What's included in the price of the hall?
            W|Write a short email to a venue asking about booking it for an event. Include the date, number of guests and two questions.|Dear Manager, I would like to book your garden for a birthday party on Saturday 15 March for about forty guests. Could you tell me the price for an evening and what is included? Can we bring our own food? Thank you, Meera Iyer|40
            """),
        A2Situation("online-order-refund", "Getting a refund for an online order", "Explain an order problem and agree a solution",
            listOf("I'm contacting you about order number… | Giving the reference", "The item I received is different from the one in the photo. | Explaining the problem",
                "I'd prefer a refund rather than a replacement. | Saying what you want", "Do I need to send it back? | Asking about returns",
                "Who pays for the return delivery? | Asking about cost", "How long will the refund take? | Asking about time"),
            """
                Customer: Hello. I'm contacting you about order number four five seven one. The dress I received is a different colour from the one in the photo.
                Agent: I'm sorry about that. Would you like a replacement or a refund?
                Customer: I'd prefer a refund, please. Do I need to send it back?
                Agent: Yes. We'll send a courier to collect it. You don't need to pay anything.
                Customer: How long will the refund take?
                Agent: Five to seven working days after we receive the dress.
                Customer: Thank you.
            """,
            "For online orders, keep the order number, take photos of any problems and check the return rules: time limits, who pays for delivery and how long refunds take.", """
            M|What should you give first when contacting customer service?|Your order number|Your birthday|Your favourite colour|The order number helps them find your order.
            M|Which sentence explains the problem clearly?|The item is a different colour from the one in the photo.|It's not nice.|I don't want it.|Be specific about what is wrong.
            M|You want your money back. You say:|I'd prefer a refund rather than a replacement.|Give me something.|Do what you want.|'I'd prefer… rather than…'
            F|I'm contacting you ___ order number 4571.|about;regarding|Give the reason for contacting.
            F|I'd prefer a refund ___ than a replacement.|rather|'rather than'.
            F|Who pays for the ___ delivery?|return|Delivery when you send something back.
            X|The item I received it is broken.|The item I received is broken.|Don't repeat the subject with 'it'.
            A|I'd prefer a refund rather than a replacement, please.
            T|Make this message clearer.|Order wrong.|I received the wrong item in order 4571. I ordered a blue shirt, but I got a green one.;My order 4571 is wrong: I ordered size M, but I received size XL.|Give the order number and explain what's wrong.
            O|Put the conversation in order.|I'm calling about order 3392.;What seems to be the problem?;One of the glasses arrived broken.;I'm sorry. We'll send a new one today.|Reference, question, problem, solution.
            Q|You can return items within thirty days. For sale items, we can only offer store credit, not a refund.|What can customers get for sale items?|Store credit|A full refund|Nothing|'For sale items, we can only offer store credit'.
            Q|We've received your returned shoes. Your refund of three thousand two hundred rupees has been sent to your card and should appear within three days.|How much is the refund?|Three thousand two hundred rupees|Three hundred rupees|Two thousand three hundred rupees|'Your refund of three thousand two hundred rupees'.
            D|The item I received is different from the one in the photo.
            W|Write a short message to an online shop asking for a refund. Include the order number, the problem and what you want.|Hello, I'm writing about order number 4571. The lamp I received is broken, and the glass is cracked. I have attached photos. I would prefer a refund rather than a replacement. Could you tell me how to return it? Thank you, Sunita|40
            """),
        A2Situation("tenancy-agreement", "Discussing a rental agreement", "Ask about rent, deposit, rules and repairs",
            listOf("Before I sign, could I ask a few questions? | Starting politely", "How much is the deposit, and when will I get it back? | Asking about the deposit",
                "Who is responsible for repairs? | Asking about repairs", "Are pets allowed? | Asking about rules",
                "How much notice do I need to give if I want to leave? | Asking about leaving", "Could we add that to the agreement? | Getting it in writing"),
            """
                Tenant: Before I sign, could I ask a few questions?
                Landlord: Of course.
                Tenant: How much is the deposit, and when will I get it back?
                Landlord: Two months' rent. You'll get it back when you leave, if there's no damage.
                Tenant: Who is responsible for repairs?
                Landlord: Big repairs, like the water heater, are my responsibility. Small things, like light bulbs, are yours.
                Tenant: And how much notice do I need to give if I want to leave?
                Landlord: One month.
                Tenant: Could we add the point about repairs to the agreement?
                Landlord: Sure, no problem.
            """,
            "Never sign a rental agreement until you understand it. Ask about the deposit, repairs, rent increases and notice, and make sure important promises are written down.", """
            M|What should you do before signing?|Ask questions about anything you don't understand.|Sign quickly so you don't lose the flat.|Ignore the small print.|Understand the agreement first.
            M|Which question asks about leaving?|How much notice do I need to give if I want to leave?|Can I leave?|Is it a nice flat?|'Notice' = warning before leaving.
            M|The landlord makes a promise. You say:|Could we add that to the agreement?|I trust you.|OK, I'll remember.|Get important promises in writing.
            F|Before I ___, could I ask a few questions?|sign|'sign' an agreement.
            F|Who is ___ for repairs?|responsible|'responsible for'.
            F|How much ___ do I need to give?|notice|'give notice'.
            X|When I will get my deposit back?|When will I get my deposit back?|Question word order: will + subject.
            A|Who is responsible for repairs to the water heater?
            T|Make this question clearer and more polite.|Rent go up?|Will the rent go up next year?;Could you tell me if the rent will increase next year?|Use a full question.
            O|Put the conversation in order.|Could I ask about the deposit?;Of course. It's two months' rent.;When will I get it back?;When you leave, if there's no damage.|Question, answer, question, answer.
            Q|The rent includes water and maintenance, but electricity is separate. You pay it directly to the electricity company.|What is NOT included in the rent?|Electricity|Water|Maintenance|'electricity is separate'.
            Q|You can paint the walls if you want, but please use light colours, and you'll need to paint them white again before you leave.|What must the tenant do before leaving?|Paint the walls white again|Pay extra rent|Clean the windows|'you'll need to paint them white again before you leave'.
            D|How much notice do I need to give if I want to leave?
            W|Write three questions you would ask a landlord before signing a rental agreement.|How much is the deposit, and when will I get it back? Who is responsible for repairs? How much notice do I need to give if I want to leave?|20
            """),
    )
}
