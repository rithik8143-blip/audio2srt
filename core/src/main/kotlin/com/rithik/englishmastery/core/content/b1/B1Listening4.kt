package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening lessons 31–40: daily life and services. */
internal object B1Listening4 {
    val all = listOf(
        A2Listen("bank-visit", "At the bank", "Opening an account and solving problems",
            "At a bank, listen for documents needed, fees, interest rates and time periods. Staff often explain conditions with 'as long as', 'unless' and 'if'.",
            listOf("You'll need your ID and proof of address.", "There's no charge as long as you keep the minimum balance."), """
            D|I'm thinking of opening a joint account with my wife.
            D|You'll need your ID card and proof of address.
            D|There's no monthly fee as long as you keep the minimum balance.
            D|Your new card will arrive by post within ten days.
            D|Please don't share your PIN with anyone.
            L|The minimum balance for this account is five thousand rupees.|The minimum balance is ___ thousand rupees.|five;5|Listen for the amount.
            L|You can withdraw money from any ATM free of charge five times a month.|You can withdraw money free ___ times a month.|five;5|Listen for how many times.
            L|A copy of your electricity bill can be used as proof of address.|A copy of your ___ bill can be used as proof of address.|electricity|Listen for which bill.
            L|The interest rate on fixed deposits is seven per cent.|The interest rate is ___ per cent.|seven;7|Listen for the rate.
            Q|I'd like to send money to my sister in Australia. — Certainly. You can do it here, or more cheaply through our app. The fee in the branch is five hundred rupees, but online it's only one hundred.|Why might the customer use the app?|It is cheaper.|It is faster.|It is safer.|'more cheaply through our app… online it's only one hundred'.
            Q|My card was swallowed by the ATM this morning. — I'm sorry about that. For security reasons, we can't return it. We'll cancel it and send you a new one, which should arrive in five working days.|What will the bank do?|Cancel the card and send a new one|Return the card immediately|Give the customer cash|'We'll cancel it and send you a new one'.
            Q|I'm a student. Is there an account for students? — Yes, our student account has no minimum balance and no fees until you finish your studies. You just need to show your college ID.|What is special about the student account?|No minimum balance and no fees|A higher interest rate|A free laptop|'our student account has no minimum balance and no fees'.
            Q|I noticed a payment on my statement that I didn't make. — Let me look… This payment was made online to a shopping website. We'll block your card now and investigate. You'll get the money back if it wasn't you.|What will happen if the customer didn't make the payment?|She will get the money back.|She must pay a fine.|Her account will be closed.|'You'll get the money back if it wasn't you.'
            Q|How long does it take to get a loan approved? — For a personal loan, usually three to five days. But you'll need to bring your last three salary slips and six months of bank statements.|What documents are needed for a loan?|Salary slips and bank statements|A passport and a photo|A letter from a friend|'your last three salary slips and six months of bank statements'.
            Q|The branch will be closed on Monday for a public holiday, but you can still use the ATMs and online banking as normal.|What will customers still be able to do on Monday?|Use ATMs and online banking|Visit the branch|Open a new account in the branch|'you can still use the ATMs and online banking as normal'.
            """),
        A2Listen("phone-shop", "Choosing a phone plan", "Comparing prices, data and contracts",
            "When people compare options, listen for numbers (price, data, months) and for the comparison words: cheaper, more expensive, the best value, not as good as.",
            listOf("This plan is cheaper, but you get less data.", "The yearly plan is the best value."), """
            D|I'm looking for a new mobile phone plan.
            D|How much data do you usually use each month?
            D|This plan is cheaper, but it doesn't include international calls.
            D|The yearly plan is better value than paying every month.
            D|You can keep your old number when you switch.
            L|This plan gives you two gigabytes of data per day.|This plan gives you ___ gigabytes per day.|two;2|Listen for the data.
            L|It costs two hundred and ninety-nine rupees for twenty-eight days.|It costs two hundred and ninety-nine rupees for ___ days.|twenty-eight;28|Listen for the period.
            L|Unused data can't be carried over to the next month.|Unused data can't be carried over to the next ___.|month|Listen for when.
            L|The new phone comes with a two-year warranty.|It comes with a ___-year warranty.|two;2|Listen for the warranty.
            Q|Which plan would you recommend? I watch a lot of videos on my phone. — Then I'd recommend the unlimited plan. It's a bit more expensive, but you won't have to worry about running out of data.|Why does the assistant recommend the unlimited plan?|The customer watches a lot of videos.|It is the cheapest.|It includes a free phone.|'I watch a lot of videos… you won't have to worry about running out of data'.
            Q|This phone has an excellent camera, but the battery only lasts about a day. The other model has a weaker camera, but the battery lasts two days.|What is the advantage of the second phone?|Its battery lasts longer.|Its camera is better.|It is cheaper.|'the battery lasts two days'.
            Q|If I sign a two-year contract, do I get a discount on the phone? — Yes, you'd pay only ten thousand instead of eighteen. But if you cancel the contract early, you'll have to pay the difference.|What happens if the customer cancels early?|She must pay the difference in price.|She gets a refund.|Nothing happens.|'if you cancel the contract early, you'll have to pay the difference'.
            Q|I'm going abroad for two weeks. Can I use my phone there? — You can, but roaming is expensive. It might be cheaper to buy a local SIM card when you arrive.|What does the assistant suggest?|Buying a local SIM card abroad|Not taking a phone|Buying a new phone|'It might be cheaper to buy a local SIM card when you arrive.'
            Q|My phone screen broke last week. Is it covered by the warranty? — Unfortunately, the warranty only covers technical faults, not accidental damage. But we can repair it for three thousand rupees.|Why isn't the repair free?|The warranty doesn't cover accidental damage.|The warranty has finished.|The phone is too old.|'the warranty only covers technical faults, not accidental damage'.
            Q|Is there a family plan? — Yes. Up to four people can share one plan. It works out much cheaper per person, and you get one bill for the whole family.|What is an advantage of the family plan?|It is cheaper per person.|Each person gets more data.|It includes free phones.|'It works out much cheaper per person'.
            """),
        A2Listen("landlord-call", "Calling the landlord", "Reporting problems at home",
            "When reporting a problem, people describe what is wrong, how long it has been happening and what they want. Listen for the landlord's response and when the repair will happen.",
            listOf("The kitchen tap has been leaking for a week.", "I'll send a plumber tomorrow morning."), """
            D|I'm calling about a problem in the flat.
            D|The kitchen tap has been leaking for over a week.
            D|The hot water isn't working again.
            D|Could you send someone to fix it as soon as possible?
            D|I'll ask a plumber to come round tomorrow.
            L|There's a big crack in the bathroom ceiling.|There's a big crack in the ___ ceiling.|bathroom|Listen for which room.
            L|The electrician can come on Saturday between ten and twelve.|The electrician can come on ___.|Saturday|Listen for the day.
            L|The rent will go up by five per cent next year.|The rent will go up by ___ per cent.|five;5|Listen for the increase.
            L|Please give me one month's notice if you want to leave.|Give one ___ notice if you want to leave.|month's;month|Listen for how much notice.
            Q|Hello, Mr Reddy. The air conditioner in the bedroom has stopped working, and it's really hot at night. — Oh dear. I'll call the repair company today. If they can't fix it quickly, I'll lend you a fan.|What will the landlord do if the AC can't be fixed quickly?|Lend a fan|Buy a new air conditioner|Reduce the rent|'If they can't fix it quickly, I'll lend you a fan.'
            Q|There's water coming through the ceiling from the flat upstairs. — I'll speak to the neighbours right away. Please put a bucket under it and take some photos for the insurance.|Why should the tenant take photos?|For the insurance|To send to the neighbours|For a newspaper|'take some photos for the insurance'.
            Q|I'm calling because I'd like to have a cat. Is that allowed? — Hmm. The building rules don't allow dogs, but cats are fine, as long as you pay for any damage.|What is the landlord's answer?|Cats are allowed if the tenant pays for damage.|No pets are allowed.|Only dogs are allowed.|'cats are fine, as long as you pay for any damage'.
            Q|The front door lock is broken, and I can't lock the flat. — That's a security problem, so it's urgent. I'll send a locksmith this afternoon. Don't leave the flat empty until then.|Why is the problem urgent?|It is a security problem.|The tenant can't get in.|It is very expensive.|'That's a security problem, so it's urgent.'
            Q|We're moving out at the end of next month. — Thank you for letting me know. I'll come and check the flat on the last day. If everything is clean and undamaged, I'll return your deposit within a week.|When will the deposit be returned?|Within a week of checking the flat|Immediately|After a month|'I'll return your deposit within a week'.
            Q|The washing machine makes a terrible noise and doesn't spin. — It's quite old. Instead of repairing it again, I think I'll buy a new one. It should be delivered on Thursday.|What will the landlord do?|Buy a new washing machine|Repair the old one again|Ask the tenant to pay|'I think I'll buy a new one'.
            """),
        A2Listen("returns-desk", "Returning something to a shop", "Refunds, exchanges and receipts",
            "At a returns desk, listen for the reason for returning, whether there is a receipt and what the shop offers: a refund, an exchange or a credit note.",
            listOf("I'd like to return these shoes. They're too small.", "Have you got the receipt?"), """
            D|I'd like to return this jacket, please.
            D|Have you still got the receipt?
            D|We can offer you an exchange or a full refund.
            D|I'm afraid we can't refund items that have been worn.
            D|The money will go back onto your card in a few days.
            L|You can return items within thirty days of purchase.|You can return items within ___ days.|thirty;30|Listen for how long.
            L|Sale items can only be exchanged, not refunded.|Sale items can only be ___.|exchanged|Listen for the rule.
            L|We can give you a credit note to use in the shop.|We can give you a credit ___.|note|Listen for what they offer.
            L|The headphones stopped working after three days.|The headphones stopped working after ___ days.|three;3|Listen for how long.
            Q|I bought this dress for a wedding, but it's too tight. Can I exchange it for a bigger size? — Of course. We don't have the next size in blue, but we have it in green. Or I can order the blue one, which would take three days.|What can't the shop offer immediately?|The bigger size in blue|A refund|The dress in green|'We don't have the next size in blue'.
            Q|I'd like a refund for this kettle. It doesn't work. — Do you have the receipt? — No, I'm afraid I lost it. — Without a receipt, I can only offer you an exchange for the same kettle or a credit note.|Why can't the customer get a refund?|He has no receipt.|The kettle is too old.|The shop has no money.|'Without a receipt, I can only offer you an exchange… or a credit note.'
            Q|I bought this book as a present, but my friend already has it. Can I return it? — Yes, as long as it's in perfect condition. Would you like your money back or another book?|What condition must the book be in?|Perfect condition|Wrapped as a present|With a receipt from the friend|'as long as it's in perfect condition'.
            Q|These trainers started to fall apart after only two weeks. — That shouldn't happen. It's a manufacturing fault, so you can have a full refund even though they've been worn.|Why can the customer get a refund even though the shoes were worn?|It is a manufacturing fault.|The shop made a mistake with the price.|The customer is a member.|'It's a manufacturing fault, so you can have a full refund'.
            Q|I ordered this sofa online, but it's a different colour from the photo on the website. — I'm sorry. We'll collect it for free and give you a full refund, or you can choose another sofa.|What will the shop do?|Collect the sofa for free and refund the money|Repaint the sofa|Give a ten per cent discount|'We'll collect it for free and give you a full refund'.
            Q|Can I return this phone? I've changed my mind. — I'm afraid phones can only be returned if they're faulty, or if the box hasn't been opened. This one has been opened and used.|Why can't the customer return the phone?|It has been opened and used, and isn't faulty.|It was on sale.|He has no receipt.|'This one has been opened and used.'
            """),
        A2Listen("delivery-problems", "Waiting for a delivery", "Tracking, missed deliveries and rescheduling",
            "Delivery calls and messages include tracking numbers, time slots and instructions. Listen for what the customer can choose and what they need to do.",
            listOf("Your parcel is out for delivery today.", "You can choose a new delivery date online."), """
            D|Your parcel is out for delivery and will arrive today.
            D|We tried to deliver your parcel, but nobody was home.
            D|You can choose a new delivery date on our website.
            D|Could you leave it with my neighbour at number twelve?
            D|Please have your ID ready when the driver arrives.
            L|Your tracking number is G H four five eight two.|Your tracking number is GH 458___.|2;two|Listen for the last number.
            L|The driver will arrive between two and five p.m.|The driver will arrive between two and ___ p.m.|five;5|Listen for the time slot.
            L|We'll keep your parcel at the post office for seven days.|We'll keep it for ___ days.|seven;7|Listen for how long.
            L|Please sign here to confirm you've received the parcel.|Please sign to confirm you've ___ the parcel.|received|Listen for the verb.
            Q|Hello, this is your delivery driver. I'm outside your building, but the security guard won't let me in. Could you come down to the gate, please?|What does the driver ask?|For the customer to come to the gate|For the customer's address|For payment|'Could you come down to the gate, please?'
            Q|My order was supposed to arrive yesterday, but it hasn't come, and the tracking page hasn't changed for three days. — I'm sorry. It seems the parcel is stuck at our warehouse because of a wrong postcode. Could you confirm your address?|Why is the parcel stuck?|There is a wrong postcode.|The driver is ill.|The customer hasn't paid.|'because of a wrong postcode'.
            Q|I won't be home tomorrow. Can you leave the parcel somewhere safe? — Yes, you can tell us a safe place, like behind a gate or with a neighbour. But if it's valuable, we need a signature, so you'd need to choose another day.|What happens with valuable parcels?|They need a signature.|They are left with a neighbour.|They are sent back.|'if it's valuable, we need a signature'.
            Q|The parcel arrived, but the box was wet and the books inside were damaged. — I'm so sorry. Please send us photos of the box and the books, and we'll send replacements immediately.|What should the customer send?|Photos of the box and the books|The damaged books|A complaint letter|'Please send us photos of the box and the books'.
            Q|Can I change the delivery address? I'll be at my office, not at home. — If the parcel hasn't left the warehouse yet, yes. Let me check… Yes, it's still here. I've changed the address for you.|Why could the address be changed?|The parcel was still at the warehouse.|The driver agreed.|The customer paid extra.|'it's still here. I've changed the address'.
            Q|Your grocery order will arrive in about fifteen minutes. Unfortunately, we didn't have the brown bread you ordered, so we've replaced it with white bread. If you don't want it, just tell the driver and you won't pay for it.|What can the customer do if he doesn't want the white bread?|Tell the driver and not pay for it|Call the shop tomorrow|Return it next week|'just tell the driver and you won't pay for it'.
            """),
        A2Listen("booking-services", "Booking appointments and services", "Hairdressers, repairs and cleaners",
            "When booking services, listen for available times, prices, how long it takes and what you need to do before the appointment.",
            listOf("We have a free slot at quarter past four.", "It takes about an hour and a half."), """
            D|I'd like to book a haircut for Saturday morning.
            D|We have a free slot at quarter past eleven.
            D|How long does the service usually take?
            D|Please arrive ten minutes before your appointment.
            D|If you need to cancel, please call us a day in advance.
            L|A full house cleaning takes about four hours.|A full house cleaning takes about ___ hours.|four;4|Listen for how long.
            L|The repairman will charge three hundred rupees just for the visit.|He will charge three hundred rupees for the ___.|visit|Listen for what the charge is for.
            L|We can send two cleaners on Wednesday afternoon.|We can send ___ cleaners.|two;2|Listen for how many.
            L|Your car will be ready to collect at five thirty.|Your car will be ready at five ___.|thirty;30|Listen for the time.
            Q|I'd like to book a car service. — We're busy this week. The earliest I can do is next Tuesday. You'd need to drop the car off by nine, and it'll be ready by four.|When must the car be dropped off?|By nine on Tuesday|By four on Tuesday|Tomorrow morning|'You'd need to drop the car off by nine'.
            Q|My fridge isn't getting cold. Can someone come and look at it? — A technician can come tomorrow between ten and one. There's a charge of four hundred rupees for the visit, but if we do the repair, that's included in the repair price.|When is the visit charge included in the repair price?|If they do the repair|Always|Never|'if we do the repair, that's included in the repair price'.
            Q|I'd like a haircut and colour. — For colour, we need to do a small allergy test at least forty-eight hours before. Can you come in tomorrow for five minutes to do the test?|Why must the customer come in tomorrow?|For an allergy test|To pay a deposit|To choose a colour|'we need to do a small allergy test at least forty-eight hours before'.
            Q|We'd like someone to paint our living room. — We can give you a price after we see the room. Our manager can visit this evening or tomorrow morning. The visit is free.|What happens before they give a price?|The manager visits to see the room.|The customer sends photos.|The customer pays a deposit.|'We can give you a price after we see the room.'
            Q|Can I bring my dog for a bath and haircut on Sunday? — Sorry, we're closed on Sundays. We open at nine on Monday, and we have space at ten. It'll take about two hours, depending on the size of the dog.|When can the dog come?|Monday at ten|Sunday morning|Monday at nine|'we have space at ten'.
            Q|I need to cancel my appointment for tomorrow. — No problem. Because you're cancelling more than twenty-four hours before, there's no charge. Would you like to book another time?|Why is there no cancellation charge?|The customer is cancelling more than twenty-four hours before.|It is the customer's first visit.|The salon made a mistake.|'Because you're cancelling more than twenty-four hours before, there's no charge.'
            """),
        A2Listen("recorded-messages", "Recorded phone menus", "Following automatic phone instructions",
            "Recorded menus give options with numbers. Listen for the option that matches what you need, and for important information like opening hours.",
            listOf("For new bookings, press one.", "Our lines are open from nine a.m. to six p.m."), """
            D|Thank you for calling City Gas. Your call is important to us.
            D|If you are calling about a new connection, press one.
            D|To speak to an agent, please stay on the line.
            D|Our lines are open from nine a.m. to six p.m., Monday to Saturday.
            D|You can also find answers to common questions on our website.
            L|To report a gas leak, press nine at any time.|To report a gas leak, press ___.|nine;9|Listen for the number.
            L|You are number four in the queue.|You are number ___ in the queue.|four;4|Listen for your position.
            L|The expected waiting time is about twelve minutes.|The waiting time is about ___ minutes.|twelve;12|Listen for the waiting time.
            L|For billing questions, please have your customer number ready.|Please have your ___ number ready.|customer|Listen for which number.
            Q|Welcome to Sunrise Hospital. For appointments, press one. For test results, press two. For emergencies, hang up and call one one two. To speak to the reception desk, press zero.|What should you do in an emergency?|Hang up and call one one two|Press one|Press zero|'For emergencies, hang up and call one one two.'
            Q|Thank you for calling Fast Internet. If you are calling about a slow connection, please switch your router off for thirty seconds and then on again. This solves most problems. If the problem continues, press three.|What should callers try first for a slow connection?|Switch the router off and on again|Press three|Call back later|'please switch your router off for thirty seconds and then on again'.
            Q|You have reached the City Library. We are currently closed. Our opening hours are ten to eight on weekdays and ten to five on Saturdays. We are closed on Sundays and public holidays.|When does the library close on Saturdays?|At five|At eight|At ten|'ten to five on Saturdays'.
            Q|Thank you for calling. All our agents are busy. Instead of waiting, you can press star, and we'll call you back when an agent is free. You won't lose your place in the queue.|What happens if you press star?|They will call you back.|You will be disconnected.|You will speak to an agent immediately.|'press star, and we'll call you back when an agent is free'.
            Q|Welcome to Metro Rail. For information about lost property, press four. Please note that items found on trains are kept at Central Station for thirty days.|Where are lost items kept?|At Central Station|On the trains|At the police station|'items found on trains are kept at Central Station for thirty days'.
            Q|This call may be recorded for training purposes. If you do not want your call to be recorded, please tell the agent at the start of the call.|What should you do if you don't want your call recorded?|Tell the agent at the start|Press one|Hang up and email instead|'please tell the agent at the start of the call'.
            """),
        A2Listen("neighbours", "Talking to neighbours", "Polite requests, complaints and offers",
            "Neighbours often make polite requests or complaints indirectly: 'I was wondering if…', 'Would you mind…?', 'I hope you don't mind me saying…'. Listen for what they really want.",
            listOf("I was wondering if you could turn the music down a little.", "Would you mind watering my plants?"), """
            D|I was wondering if you could help me with something.
            D|Would you mind keeping an eye on my flat while I'm away?
            D|I hope you don't mind me mentioning it, but the music was very loud.
            D|Let me know if you ever need anything.
            D|We're having a small party on Saturday, so sorry in advance for the noise.
            L|We'll be away for two weeks in December.|We'll be away for ___ weeks.|two;2|Listen for how long.
            L|Could you collect our post while we're on holiday?|Could you collect our ___?|post|Listen for what to collect.
            L|The building meeting is on Sunday evening at seven.|The meeting is on Sunday evening at ___.|seven;7|Listen for the time.
            L|Your car is blocking the entrance to the car park.|Your car is blocking the ___.|entrance|Listen for what is blocked.
            Q|Hi, I'm Neha from flat five. I hope you don't mind me saying, but your dog barks a lot when you're out during the day. My baby can't sleep. — Oh, I'm so sorry. I didn't know. I'll ask a dog walker to take him out at lunchtime.|What will the dog owner do?|Ask a dog walker to take the dog out|Give the dog away|Stay at home all day|'I'll ask a dog walker to take him out at lunchtime.'
            Q|We're going to Kerala for a week. Would you mind watering our plants? — Not at all. Just leave me the key. — Thank you! We'll bring you back some banana chips.|What will the neighbours bring back?|Banana chips|Plants|A key|'We'll bring you back some banana chips.'
            Q|There's going to be building work in our flat for the next two weeks. I'm afraid it'll be noisy from nine to five. We wanted to let you know and apologise in advance.|Why is the neighbour apologising?|There will be noisy building work.|They had a loud party.|Their car blocked the road.|'There's going to be building work… it'll be noisy'.
            Q|Excuse me, I think this parcel was delivered to us by mistake. It has your name on it. — Oh, thank you! I've been waiting for that for days.|Why does the neighbour bring the parcel?|It was delivered to the wrong flat.|She bought it as a gift.|The delivery driver asked her to.|'this parcel was delivered to us by mistake'.
            Q|Some of us are organising a cleaning day for the park next Sunday. Would you like to join? — I'd love to, but I'm working that day. I could make some tea and snacks for everyone, though.|How will the neighbour help?|By making tea and snacks|By cleaning the park|By lending tools|'I could make some tea and snacks for everyone'.
            Q|Your car is parked in my space again. — Oh, sorry! My space is being repaired. — I understand, but next time could you leave me a note with your phone number, so I can call you if I need to get out?|What does the speaker ask for next time?|A note with a phone number|Money for parking|A different car|'could you leave me a note with your phone number'.
            """),
        A2Listen("government-office", "At a government office", "Forms, documents and waiting",
            "In offices, staff explain procedures: which form, which documents, which counter and how long it takes. Listen for the steps in order.",
            listOf("Fill in this form and take it to counter four.", "It takes about two weeks to process."), """
            D|Which form do I need to fill in for a new passport?
            D|Please take a token and wait for your number.
            D|You'll need two passport-size photographs.
            D|It usually takes about two weeks to process.
            D|Please go to counter number six.
            L|Bring the original documents and one photocopy of each.|Bring the original documents and one ___ of each.|photocopy|Listen for what to bring.
            L|The fee can be paid online or at counter two.|The fee can be paid online or at counter ___.|two;2|Listen for the counter.
            L|The office is closed on the second Saturday of every month.|It is closed on the ___ Saturday.|second|Listen for which Saturday.
            L|You'll receive a message on your phone when it's ready.|You'll receive a ___ on your phone.|message|Listen for how they contact you.
            Q|I'd like to change the address on my ID card. — You need to fill in form B, attach proof of your new address and bring your old card. You can't do it online yet.|What can't the person do?|Change the address online|Fill in form B|Bring the old card|'You can't do it online yet.'
            Q|Your application is incomplete. You've forgotten to sign page three, and the photograph is the wrong size. Please correct these and come back. You won't need to take another token.|What problems are there with the application?|A missing signature and the wrong photo size|The wrong fee|A missing passport|'You've forgotten to sign page three, and the photograph is the wrong size.'
            Q|How long will it take to get my driving licence? — If you pass the test today, you'll get a temporary paper licence immediately. The card will be posted to you within thirty days.|What will the person get immediately?|A temporary paper licence|The licence card|A refund|'you'll get a temporary paper licence immediately'.
            Q|I've been waiting for two hours! — I'm sorry, we're short of staff today. Next time, you can book an appointment online, and you won't need to wait in the queue.|How can the person avoid waiting next time?|Book an appointment online|Come in the afternoon|Send someone else|'you can book an appointment online'.
            Q|For a birth certificate, the parents must apply within twenty-one days of the birth. After that, there's a small late fee, and you'll need a letter from the hospital.|What happens if parents apply after twenty-one days?|They pay a late fee and need a hospital letter.|They can't apply.|It is free.|'there's a small late fee, and you'll need a letter from the hospital'.
            Q|This office only deals with property tax. For water bills, you need the municipal office on Station Road. It's about ten minutes from here by auto.|Why must the person go to another office?|This office only deals with property tax.|This office is closing.|The other office is cheaper.|'This office only deals with property tax.'
            """),
        A2Listen("library-membership", "Joining a library", "Rules, services and borrowing",
            "Listen for how many items you can borrow, for how long, what happens if you return them late and what other services the library offers.",
            listOf("You can borrow up to five books for three weeks.", "There's a fine of two rupees a day for late returns."), """
            D|I'd like to join the library, please.
            D|You can borrow up to five books at a time.
            D|You can renew your books online or by phone.
            D|There's a small fine if you return books late.
            D|Please keep your voice down in the reading room.
            L|Membership costs five hundred rupees a year.|Membership costs ___ hundred rupees a year.|five;5|Listen for the price.
            L|DVDs can be borrowed for one week only.|DVDs can be borrowed for one ___ only.|week|Listen for how long.
            L|The children's section is on the first floor.|The children's section is on the ___ floor.|first|Listen for the floor.
            L|Computers can be used for one hour per day.|Computers can be used for one ___ per day.|hour|Listen for how long.
            Q|What do I need to join? — Just a form of ID and proof of address, like a gas bill. If you're under eighteen, a parent needs to sign the form too.|Who needs a parent's signature?|People under eighteen|Everyone|People without ID|'If you're under eighteen, a parent needs to sign the form too.'
            Q|Can I renew my books? — Yes, twice, as long as nobody else has reserved them. You can do it online, by phone, or here at the desk.|When can't you renew a book?|When someone else has reserved it|When it is new|When you have renewed it once|'as long as nobody else has reserved them'.
            Q|The book you want is out at the moment, but I can reserve it for you. We'll send you a text message when it's back, and we'll keep it for you for five days.|How long will the library keep the reserved book?|Five days|One week|One day|'we'll keep it for you for five days'.
            Q|Besides books, we have free Wi-Fi, a quiet study room and English conversation classes every Thursday evening. The classes are free for members.|What happens on Thursday evenings?|English conversation classes|Book sales|Film nights|'English conversation classes every Thursday evening'.
            Q|I'm afraid this book is three weeks late. — Oh no, I forgot about it. How much do I owe? — The fine is two rupees a day, so that's forty-two rupees.|How much is the fine?|Forty-two rupees|Two rupees|Twenty-one rupees|'that's forty-two rupees'.
            Q|We also have an app where you can borrow e-books and audiobooks for free. You just log in with your library card number.|What do you need to use the app?|Your library card number|A credit card|A new account|'You just log in with your library card number.'
            """),
    )
}
