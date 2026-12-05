package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 11–20: shopping and services. */
internal object A2Situations2 {
    val all = listOf(
        A2Situation("bargaining", "Bargaining at a market", "Ask prices, negotiate and agree a deal",
            listOf("How much is this? | Asking the price", "That's a bit expensive. | Starting to bargain", "Can you do it for four hundred? | Offering a price",
                "What's your best price? | Asking for a discount", "If I buy two, can you give me a discount? | Buying more", "OK, it's a deal. | Agreeing"),
            """
                Customer: How much is this bag?
                Seller: Eight hundred rupees, madam. It's real leather.
                Customer: That's a bit expensive. Can you do it for five hundred?
                Seller: Five hundred is too low. Seven hundred.
                Customer: Six hundred? And if I buy two, can you give me a better price?
                Seller: OK, two for eleven hundred.
                Customer: It's a deal.
            """,
            "Bargaining is friendly. Smile, say 'That's a bit expensive', offer a lower price and meet in the middle. If the price is too high, it's OK to say 'No thanks' and walk away.", """
            M|The price is too high. You say:|That's a bit expensive. Can you do it for three hundred?|You are a thief.|No money.|Be polite and offer a price.
            M|You want a discount for buying more. You say:|If I buy three, can you give me a discount?|Three, cheap.|Give discount now.|If + condition, can you...?
            M|You agree on the price. You say:|OK, it's a deal.|Yes, done finish.|Fine, whatever.|'It's a deal' = I agree.
            F|How ___ is this scarf?|much|How much...? asks the price.
            F|Can you ___ it for two hundred?|do|Can you do it for + price?
            F|What's your best ___?|price|What's your best price?
            X|How much cost this shirt?|How much does this shirt cost?;How much is this shirt?|Use 'does' in questions with 'cost'.
            A|Can you give me a discount if I buy two?
            T|Make it softer with 'a bit'.|That's expensive.|That's a bit expensive.|'a bit' makes criticism softer.
            O|Put the bargaining in order.|How much are these earrings?;Five hundred rupees.;That's a bit expensive. How about three hundred?;OK, four hundred, final price.|Question, price, offer, counter-offer.
            Q|These mangoes are a hundred and twenty a kilo. — Too expensive! — OK, for you, a hundred. — I'll take two kilos.|How much will the customer pay in total?|200 rupees|120 rupees|240 rupees|Two kilos at a hundred each.
            Q|Sorry, madam, these are fixed prices. No discount. But I'll give you a free bag.|What does the seller offer?|A free bag|A discount|A lower price tomorrow|'I'll give you a free bag.'
            D|That's a bit expensive. Can you do it for four hundred?
            W|Write a short bargaining conversation (3–4 lines) for buying a T-shirt.|How much is this T-shirt? — Four hundred. — That's a bit expensive. Can you do it for three hundred? — OK, three fifty. — It's a deal.|20
            """),
        A2Situation("faulty-product", "Returning a faulty product", "Explain what's wrong and ask for a repair, replacement or refund",
            listOf("I bought this here last week. | Starting", "It doesn't work properly. | Saying what's wrong", "It stopped working after two days. | Giving details",
                "Could I exchange it, please? | Asking for a replacement", "I'd like a refund. | Asking for money back", "Here's the receipt. | Showing proof"),
            """
                Customer: Excuse me. I bought this mixer here last week, but it doesn't work properly.
                Assistant: I'm sorry to hear that. What's the problem?
                Customer: It makes a strange noise, and it stopped completely yesterday.
                Assistant: Do you have the receipt?
                Customer: Yes, here it is. Could I exchange it for a new one?
                Assistant: Of course. Or we can give you a refund if you prefer.
                Customer: An exchange is fine, thanks.
            """,
            "Stay calm and explain the facts: when you bought it, what's wrong, and what you want. Bring the receipt and the box if you can.", """
            M|You start the complaint. You say:|I bought this here last week, but it doesn't work properly.|This is rubbish.|Your shop is bad.|Give the facts politely.
            M|You want your money back. You say:|I'd like a refund, please.|Give me money.|Money back now!|'I'd like a refund' is clear and polite.
            M|The assistant asks 'What's the problem?' You answer:|It stopped working after two days.|Yes, problem.|I don't like you.|Explain what is wrong.
            F|It doesn't work ___.|properly|properly = in the correct way.
            F|Could I ___ it for a new one?|exchange;change|exchange = change for another one.
            F|Here's the ___.|receipt|receipt = the paper that shows you paid.
            X|It is not working since Monday.|It hasn't worked since Monday.;It has not worked since Monday.;It hasn't been working since Monday.|Present perfect with 'since'.
            A|I'd like a refund, please.
            T|Change into a polite question.|Change it for me.|Could you change it for me?;Could I change it, please?;Could you change it for me, please?|Use Could you/I...?
            O|Put the conversation in order.|I bought these headphones yesterday, but one side doesn't work.;I'm sorry. Do you have the receipt?;Yes, here it is.;Thank you. I'll get you a new pair.|Problem, question, receipt, solution.
            Q|I'm afraid we can't give a refund because it's more than thirty days. But we can send it for repair, free of charge.|What can the shop do?|Repair it for free|Give a refund|Sell a new one cheaply|'we can send it for repair, free of charge'.
            Q|The kettle leaks when I fill it with water. — Oh, that's a manufacturing problem. I'll give you a new one right away.|What is wrong with the kettle?|It leaks.|It doesn't heat.|It's the wrong colour.|'The kettle leaks.'
            D|It stopped working after two days.
            W|Write what you'd say to return a phone charger that doesn't work. Include when you bought it and what you want.|Excuse me, I bought this charger here on Monday, but it doesn't charge my phone. Here's the receipt. Could I exchange it, please?|20
            """),
        A2Situation("electronics", "Buying electronics", "Compare models and ask about features and guarantees",
            listOf("I'm looking for a laptop for work. | Explaining what you need", "What's the difference between these two? | Comparing",
                "How long does the battery last? | Asking about features", "Does it come with a guarantee? | Asking about guarantees",
                "Is there a cheaper model? | Asking about price", "I'll think about it. | Not buying yet"),
            """
                Assistant: Can I help you?
                Customer: Yes, I'm looking for a laptop for work. Mostly emails and spreadsheets.
                Assistant: These two are popular. This one is lighter, and the battery lasts ten hours.
                Customer: What's the difference in price?
                Assistant: The lighter one is five thousand more.
                Customer: Does it come with a guarantee?
                Assistant: Yes, two years.
                Customer: OK, I'll think about it. Thanks.
            """,
            "Say what you need it for. Then compare: 'Which one is lighter / faster / cheaper?' You don't have to buy immediately: 'I'll think about it' is polite.", """
            M|You want to compare two phones. You ask:|What's the difference between these two?|Which is good, this or this?|Two phones, why?|Ask about the difference.
            M|You aren't ready to buy. You say:|Thanks, I'll think about it.|No, bye.|I don't want your phone.|'I'll think about it' is polite.
            M|You want to know about the battery. You ask:|How long does the battery last?|Battery long?|What battery is?|How long does... last?
            F|I'm looking ___ a laptop for work.|for|look for = try to find.
            F|Does it come ___ a guarantee?|with|come with = include.
            F|This model is lighter ___ that one.|than|comparative + than.
            X|This laptop is more cheap than that one.|This laptop is cheaper than that one.|One-syllable adjectives: cheap → cheaper.
            A|Is there a cheaper model?
            T|Ask a comparative question with 'Which'.|Is this one faster or that one?|Which one is faster?|Which one is + comparative?
            O|Put the conversation in order.|Can I help you?;Yes, I'm looking for headphones for running.;These are light and waterproof.;How much are they?|Offer, need, suggestion, question.
            Q|This TV has a bigger screen, but that one has better sound. Both have a three-year guarantee.|What do both TVs have?|A three-year guarantee|A big screen|Better sound|'Both have a three-year guarantee.'
            Q|If you buy the phone today, we'll give you a free cover and screen protector.|What will the customer get today?|A free cover and screen protector|A discount|Free headphones|'we'll give you a free cover and screen protector'.
            D|What's the difference between these two?
            W|Write three questions to ask a shop assistant before buying a new phone.|How long does the battery last? Does it come with a guarantee? Is there a cheaper model?|12
            """),
        A2Situation("tailor", "At the tailor's", "Explain what you want and arrange a date",
            listOf("Could you shorten these trousers? | Asking for a change", "They're a bit too long. | Explaining the problem",
                "I'd like a shirt made from this cloth. | Ordering something new", "When will it be ready? | Asking about time",
                "Could you make it a little looser? | Asking for a different fit", "How much will that be? | Asking the price"),
            """
                Customer: Hello. Could you shorten these trousers? They're a bit too long.
                Tailor: Sure. Please try them on... OK, about three centimetres?
                Customer: Yes, that's fine. And could you make the waist a little looser?
                Tailor: No problem. That will be two hundred rupees.
                Customer: When will they be ready?
                Tailor: Tomorrow evening, after five.
            """,
            "Use 'a bit too...' and 'a little...' to describe small changes: 'a bit too long', 'a little looser', 'a bit tighter'.", """
            M|Your trousers are too long. You say:|Could you shorten these trousers? They're a bit too long.|Trousers long, cut.|Make small.|Ask politely and explain.
            M|You want to know when it's finished. You ask:|When will it be ready?|Ready when it is?|You finish?|When will it be ready?
            M|The shirt is too tight. You say:|Could you make it a little looser?|It is too much tight, change.|Make it big, big.|'a little looser' = slightly less tight.
            F|They're a ___ too long.|bit|a bit too + adjective.
            F|Could you make it a little ___? It's too tight.|looser|loose → looser.
            F|How much will that ___?|be|How much will that be?
            X|This shirt is too much tight.|This shirt is too tight.;This shirt is a bit too tight.|too + adjective (no 'much').
            A|Could you make the sleeves a little shorter?
            T|Make the request softer with 'a little'.|Make it shorter.|Could you make it a little shorter?;Could you make it a little shorter, please?|a little = slightly.
            O|Put the conversation in order.|Hello. Could you shorten this kurta?;Sure. How much shorter?;About five centimetres.;OK. It'll be ready on Friday.|Request, question, detail, time.
            Q|I can make the blouse by Saturday, but if you need it by Thursday, it's a hundred rupees extra.|What costs a hundred rupees extra?|Getting it by Thursday|Getting it by Saturday|A special cloth|'if you need it by Thursday, it's a hundred rupees extra'.
            Q|The trousers will be ready tomorrow at four. Please bring the receipt when you come.|What should the customer bring?|The receipt|The cloth|Money only|'Please bring the receipt when you come.'
            D|Could you shorten these trousers, please?
            W|Write what you'd say to a tailor about a shirt that is too big. Ask for a change and the time.|Hello, could you make this shirt a little smaller? It's too big around the shoulders. When will it be ready?|18
            """),
        A2Situation("salon", "At the hairdresser's", "Book an appointment and explain the style you want",
            listOf("I'd like a haircut, please. | Asking for the service", "Just a trim, please. | A small cut", "Not too short, please. | Saying what you don't want",
                "Could you take a little off the sides? | Describing the style", "Can I book for Saturday morning? | Booking", "That looks great, thanks. | When it's finished"),
            """
                Hairdresser: Hello! What would you like today?
                Customer: Just a trim, please. Not too short.
                Hairdresser: OK. How much should I take off?
                Customer: About two centimetres. And could you take a little more off the sides?
                Hairdresser: Sure. Would you like a hair wash too?
                Customer: No, thanks. Just the cut.
                ...
                Customer: That looks great, thanks!
            """,
            "Be clear about what you DON'T want ('not too short') as well as what you want. Showing a photo on your phone also helps.", """
            M|You want only a small haircut. You say:|Just a trim, please.|Cut very little hair, small.|Please make me short.|'a trim' = a small cut.
            M|You don't want very short hair. You say:|Not too short, please.|No short!|Long, long.|'Not too...' tells them what to avoid.
            M|You like the result. You say:|That looks great, thanks.|OK, finish.|Money?|Thank them.
            F|I'd ___ a haircut, please.|like|I'd like...
            F|Could you take a little ___ the sides?|off|take hair off.
            F|Can I ___ an appointment for Saturday?|book;make|book/make an appointment.
            X|I want to cut my hair.|I'd like a haircut.;I want to have my hair cut.;I'd like to have my hair cut.|You don't cut it yourself: 'have my hair cut' or 'a haircut'.
            A|Could you take a little off the sides?
            T|Make it polite with 'I'd like'.|I want a haircut.|I'd like a haircut.;I'd like a haircut, please.|I'd like is more polite than I want.
            O|Put the conversation in order.|Hello. Do you have time for a haircut now?;Yes. What would you like?;Just a trim, please. Not too short.;OK, please sit here.|Arrival, question, request, invitation.
            Q|We're fully booked today. The earliest I can do is tomorrow at eleven, or Friday afternoon.|When is the earliest appointment?|Tomorrow at eleven|Today|Friday morning|'The earliest I can do is tomorrow at eleven.'
            Q|A men's haircut is two hundred and fifty, and with a head massage, it's four hundred.|How much is a haircut with a massage?|400 rupees|250 rupees|150 rupees|'with a head massage, it's four hundred'.
            D|Just a trim, please. Not too short.
            W|Write how you'd describe the haircut you want to a hairdresser (2 sentences).|I'd like just a trim, please, about two centimetres. Not too short at the back.|12
            """),
        A2Situation("phone-shop", "At the mobile phone shop", "Recharge, change plans and solve SIM problems",
            listOf("I'd like to recharge my phone. | Recharging", "Which plan do you recommend? | Asking for advice", "My SIM card isn't working. | Explaining a problem",
                "How much data do I get? | Asking about data", "Does it include calls to other networks? | Checking details", "I'd like to switch to a cheaper plan. | Changing plans"),
            """
                Customer: Hi. I'd like to change my phone plan. I'm paying too much.
                Assistant: Sure. How much data do you use every month?
                Customer: About twenty GB. I don't make many calls.
                Assistant: Then this plan is good for you: twenty-five GB a month and free calls for three hundred rupees.
                Customer: Does it include calls to other networks?
                Assistant: Yes, all networks.
                Customer: Great, I'll take it.
            """,
            "Explain how you use your phone (lots of data? lots of calls?). Then ask: 'Which plan do you recommend?'", """
            M|You want advice on a plan. You ask:|Which plan do you recommend?|Plan which is good?|Give me plan.|Ask for a recommendation.
            M|Your SIM doesn't work. You say:|My SIM card isn't working. I can't make calls.|SIM bad.|Phone no.|Explain the problem with details.
            M|You want to pay less. You say:|I'd like to switch to a cheaper plan.|Cheaper me.|Plan is cost.|switch to = change to.
            F|I'd like to ___ my phone with five hundred rupees.|recharge|recharge = add money/credit.
            F|How much ___ do I get per day?|data|data = internet use.
            F|Does it ___ free calls?|include;have|include = have as part of it.
            X|My phone is not having network.|My phone doesn't have any network.;My phone has no network.;There's no network on my phone.|'have' isn't usually used in the continuous for possession.
            A|Does it include calls to other networks?
            T|Ask a question starting with 'How much'.|I want to know the price of this plan.|How much is this plan?;How much does this plan cost?|How much is/does...?
            O|Put the conversation in order.|My phone has no network since this morning.;Let me check your SIM.;Is there a problem?;Yes, the SIM is damaged. I'll give you a new one.|Problem, action, question, solution.
            Q|This plan gives you two GB a day for twenty-eight days, unlimited calls and a hundred messages a day. It costs two ninety-nine.|How long does the plan last?|Twenty-eight days|Thirty days|One year|'for twenty-eight days'.
            Q|To get a new SIM, please bring your Aadhaar card. It will start working in about four hours.|When will the new SIM start working?|In about four hours|Immediately|Tomorrow|'It will start working in about four hours.'
            D|Which plan do you recommend?
            W|Write what you'd say in a phone shop to explain how you use your phone and ask for a plan.|Hi, I use a lot of data for videos but I don't make many calls. Which plan do you recommend?|18
            """),
        A2Situation("bank-account", "Opening a bank account", "Ask about accounts, documents and online banking",
            listOf("I'd like to open a savings account. | Explaining what you want", "What documents do I need? | Asking about documents",
                "Is there a minimum balance? | Asking about rules", "How long will it take? | Asking about time",
                "Can I use online banking? | Asking about services", "Where do I sign? | Filling in forms"),
            """
                Customer: Good morning. I'd like to open a savings account.
                Clerk: Certainly. Do you have your Aadhaar and PAN cards?
                Customer: Yes. Is there a minimum balance?
                Clerk: Yes, two thousand rupees.
                Customer: Can I use online banking?
                Clerk: Yes, you'll get your login details by text. Please fill in this form and sign here.
                Customer: How long will it take?
                Clerk: The account will be ready tomorrow.
            """,
            "Bank language is formal but simple. Ask about documents, minimum balance and timing. Read before you sign, and ask if you don't understand: 'What does this mean?'", """
            M|You want to know what to bring. You ask:|What documents do I need?|Which papers you want?|Documents give?|Ask clearly about documents.
            M|You don't understand a word on the form. You ask:|Sorry, what does this word mean?|This is what?|I don't know English.|Ask about meaning politely.
            M|You want to know about rules for money in the account. You ask:|Is there a minimum balance?|Money how much keep?|Balance minimum is?|minimum balance = the lowest amount you must keep.
            F|I'd like to ___ a savings account.|open|open an account.
            F|Please fill ___ this form.|in;out|fill in / fill out a form.
            F|You'll get your login details ___ text.|by|by text / by email.
            X|I want open an account.|I want to open an account.;I'd like to open an account.|want + to + verb.
            A|Can I use online banking with this account?
            T|Make the question more polite with 'Could you tell me'.|How long will it take?|Could you tell me how long it will take?|Indirect question: subject before verb.
            O|Put the conversation in order.|I'd like to open an account.;Sure. Do you have your ID?;Yes, here it is.;Thank you. Please fill in this form.|Request, question, document, next step.
            Q|You'll get a debit card in about a week. Until then, you can use the app to send money.|What can the customer do before the card arrives?|Use the app to send money|Use the ATM|Nothing|'you can use the app to send money'.
            Q|There's no charge for the first three ATM withdrawals each month. After that, it's twenty rupees each time.|How many free ATM withdrawals are there each month?|Three|Twenty|None|'no charge for the first three ATM withdrawals'.
            D|What documents do I need?
            W|Write three questions you'd ask when opening a bank account.|What documents do I need? Is there a minimum balance? Can I use online banking?|12
            """),
        A2Situation("atm-problem", "Reporting a card or ATM problem", "Explain what happened and ask what to do",
            listOf("The ATM took my card. | Explaining the problem", "Money left my account, but the machine didn't give me any cash. | A failed withdrawal",
                "I think I've lost my card. | A lost card", "Could you block my card, please? | Stopping the card",
                "When will I get the money back? | Asking about a refund", "What should I do now? | Asking for next steps"),
            """
                Customer: Hello. I tried to take out five thousand rupees at your ATM, but the machine didn't give me any cash.
                Clerk: I'm sorry. Did the money leave your account?
                Customer: Yes, I got a message saying five thousand had been debited.
                Clerk: Don't worry. The money usually comes back in five to seven days. If not, I'll make a complaint for you.
                Customer: Thank you. What should I do if it doesn't come back?
                Clerk: Just call us with this complaint number.
            """,
            "Give the exact details: which ATM, what time, how much. Keep any messages from the bank and ask for a complaint number.", """
            M|You lost your card. You say first:|I think I've lost my card. Could you block it, please?|Card where?|Give new card.|Explain and ask them to block it.
            M|The ATM kept your card. You say:|The ATM took my card and didn't give it back.|ATM eat card.|Machine bad.|Describe the problem clearly.
            M|You want to know about the money. You ask:|When will I get the money back?|Money where?|You took money.|Ask about the refund time.
            F|Could you ___ my card, please?|block;cancel|block a card = stop it working.
            F|The machine didn't give me ___ cash.|any|didn't + any.
            F|What should I do ___?|now;next|What should I do now?
            X|The ATM didn't gave me money.|The ATM didn't give me any money.;The ATM didn't give me money.|didn't + base verb.
            A|What should I do if the money doesn't come back?
            T|Change to the present perfect.|I lost my card.|I've lost my card.;I have lost my card.|Present perfect for recent news.
            O|Put the conversation in order.|I've lost my debit card.;I'm sorry. I'll block it now.;Thank you. Can I get a new one?;Yes, it will arrive in a week.|Problem, action, question, answer.
            Q|I've blocked your card, so nobody can use it. Your new card will arrive by post in five working days.|When will the new card arrive?|In five working days|Tomorrow|Today|'in five working days'.
            Q|The ATM is out of order. The nearest working ATM is next to the pharmacy, two minutes away.|Where is the nearest working ATM?|Next to the pharmacy|Inside the bank|At the station|'next to the pharmacy'.
            D|Could you block my card, please?
            W|Write a short message to your bank: the ATM took your money but gave no cash. Include where and when.|Hello, yesterday at about 6 pm, the ATM on MG Road took 2,000 rupees from my account but didn't give me any cash. What should I do?|20
            """),
        A2Situation("courier", "Sending a parcel", "Ask about prices, delivery times and tracking",
            listOf("I'd like to send this to Bengaluru. | Saying where", "How long will it take? | Asking about time", "Is there a faster option? | Asking for express",
                "Can I track it online? | Asking about tracking", "It's fragile. Please be careful. | Special care", "Do I need to fill in a form? | Asking about paperwork"),
            """
                Customer: Hi, I'd like to send this parcel to Bengaluru.
                Clerk: Sure. Let me weigh it... It's two kilos. By normal post, it's one hundred and fifty rupees and takes four days.
                Customer: Is there a faster option?
                Clerk: Express takes one day and costs three hundred.
                Customer: I'll take express. It's a gift, and it's fragile, so please be careful.
                Clerk: No problem. Here's your tracking number.
            """,
            "Say where the parcel is going, what's inside if it's fragile, and how fast you need it. Always keep the tracking number.", """
            M|You need the parcel to arrive quickly. You ask:|Is there a faster option?|Fast, please, fast.|You are slow.|Ask about faster options.
            M|There's something breakable inside. You say:|It's fragile, so please be careful.|Don't break.|Glass, glass.|fragile = easy to break.
            M|You want to follow the parcel online. You ask:|Can I track it online?|Where it goes?|Internet parcel?|track = follow where it is.
            F|I'd like to ___ this parcel to Kolkata.|send|send something to a place.
            F|How long will it ___ to arrive?|take|How long will it take?
            F|Here's your tracking ___.|number|tracking number.
            X|How many days it will take?|How many days will it take?|Question word order: will + subject.
            A|Can I track the parcel online?
            T|Ask the question in a polite way with 'Could you tell me'.|How much is it?|Could you tell me how much it is?|Indirect question.
            O|Put the conversation in order.|I'd like to send this to Delhi.;Normal or express?;How long does normal take?;About five days.|Request, question, question, answer.
            Q|Normal delivery takes five days and costs ninety rupees. Express takes two days and costs two hundred and twenty.|How much is express?|220 rupees|90 rupees|200 rupees|'Express... costs two hundred and twenty'.
            Q|You can't send batteries or perfume by air. You'll need to take them out of the parcel.|What must the customer do?|Take the batteries and perfume out|Pay extra|Send it by express|'You'll need to take them out of the parcel.'
            D|It's fragile, so please be careful.
            W|Write what you'd say at a courier office to send a fragile gift quickly.|Hi, I'd like to send this gift to Chennai. It's fragile, so please be careful. Is there a fast option?|18
            """),
        A2Situation("laundry", "At the laundry and dry cleaner's", "Explain what needs cleaning and when you need it",
            listOf("Could you dry clean this suit? | Asking for the service", "There's a stain on the sleeve. | Pointing out a problem",
                "When can I pick it up? | Asking about time", "I need it by Friday. | Giving a deadline", "Please don't use hot water. | Giving instructions",
                "How much do you charge per piece? | Asking the price"),
            """
                Customer: Hi. Could you dry clean this suit? There's a coffee stain on the jacket.
                Assistant: Sure. When do you need it?
                Customer: I need it by Friday. I've got a wedding on Saturday.
                Assistant: No problem. It'll be ready on Thursday evening.
                Customer: Great. How much is it?
                Assistant: Three hundred and fifty for the suit.
            """,
            "Point out any stains or problems before you leave the clothes, and say clearly when you need them: 'I need it by Friday.'", """
            M|Your shirt has a stain. You say:|There's a stain on the sleeve. Can you remove it?|Dirty here.|Clean this spot fast.|Explain where the problem is.
            M|You need your clothes soon. You say:|I need it by Thursday. Is that possible?|Thursday give.|Fast!|Give a deadline politely.
            M|You want to know when to collect. You ask:|When can I pick it up?|Ready?|Time when?|pick up = collect.
            F|There's a coffee ___ on my shirt.|stain|stain = a dirty mark.
            F|When can I ___ it up?|pick|pick up = collect.
            F|I need it ___ Saturday.|by;on;before|by = not later than.
            X|I need it until Friday.|I need it by Friday.|Use 'by' for a deadline.
            A|How much do you charge per piece?
            T|Make it a polite request.|Wash these shirts.|Could you wash these shirts?;Could you wash these shirts, please?|Could you...?
            O|Put the conversation in order.|Could you clean this saree?;Sure. Any stains?;Yes, a small one here.;OK. It will be ready on Tuesday.|Request, question, detail, time.
            Q|We charge forty rupees per shirt, and if you bring ten or more, it's thirty-five each.|How much is each shirt if you bring twelve?|35 rupees|40 rupees|30 rupees|'if you bring ten or more, it's thirty-five each'.
            Q|I'm sorry, we couldn't remove the ink stain completely. We won't charge you for it.|What did the shop decide?|Not to charge for it|To clean it again|To buy a new one|'We won't charge you for it.'
            D|When can I pick it up?
            W|Write what you'd say when you leave a jacket with a stain at the dry cleaner's.|Hi, could you dry clean this jacket? There's an oil stain on the front. I need it by Friday.|18
            """),
    )
}
