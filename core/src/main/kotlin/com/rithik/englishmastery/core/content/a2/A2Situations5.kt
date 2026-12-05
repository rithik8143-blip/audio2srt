package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 41–50: home and neighbours. */
internal object A2Situations5 {
    val all = listOf(
        A2Situation("flat-viewing", "Viewing a flat", "Ask about rent, bills, rules and the area",
            listOf("I'm calling about the flat for rent. | Starting", "Could I come and see it? | Arranging a visit", "How much is the rent, including maintenance? | Asking about cost",
                "Are pets allowed? | Asking about rules", "Is there parking? | Asking about facilities", "What's the area like? | Asking about the neighbourhood"),
            """
                Owner: So, this is the living room. It gets a lot of sunlight.
                Tenant: It's lovely. How much is the rent, including maintenance?
                Owner: Eighteen thousand plus two thousand maintenance.
                Tenant: Is there parking?
                Owner: Yes, one space in the basement.
                Tenant: And what's the area like? Is it safe?
                Owner: Very safe and quiet. There's a supermarket and a park nearby.
                Tenant: Great. I'll think about it and call you tomorrow.
            """,
            "Before you agree, check the total cost (rent + maintenance + deposit), the rules (pets, guests) and the area (shops, transport, safety).", """
            M|You want to visit the flat. You ask:|Could I come and see it this evening?|Flat show me.|I come now.|Could I come and see it...?
            M|You want to know the total cost. You ask:|How much is the rent, including maintenance?|Money?|Rent how?|including = with ... added.
            M|You want to know about the neighbourhood. You ask:|What's the area like?|Area what?|How is it the area like?|What's ... like? asks for a description.
            F|Are pets ___?|allowed|allowed = permitted.
            F|Is there a supermarket ___?|nearby|nearby = close.
            F|I'll think ___ it and call you tomorrow.|about|think about something.
            X|How is the area like?|What's the area like?;What is the area like?|What... like? (not How... like?).
            A|Is there parking for a car?
            T|Ask for a description with 'What's ... like?'|Tell me about the neighbours.|What are the neighbours like?|What + be + subject + like?
            O|Put the conversation in order.|I'm calling about the flat for rent.;Yes, it's still available.;Could I come and see it?;Sure. Is six o'clock OK?|Reason, reply, request, offer.
            Q|The rent is fifteen thousand, and the deposit is three months' rent. Water is included, but you pay for electricity.|How much is the deposit?|45,000 rupees|15,000 rupees|30,000 rupees|Three months at fifteen thousand.
            Q|Sorry, the owner prefers families, and no pets are allowed. Bachelors can't rent this flat.|Who can't rent this flat?|Bachelors|Families|Couples|'Bachelors can't rent this flat.'
            D|What's the area like? Is it safe?
            W|Write four questions you'd ask when viewing a flat.|How much is the rent, including maintenance? Is there parking? Are pets allowed? What's the area like?|16
            """),
        A2Situation("landlord-repair", "Asking the landlord for a repair", "Report a problem and ask when it will be fixed",
            listOf("The kitchen tap is leaking. | Reporting a problem", "It started last week. | Saying when", "Could you send a plumber? | Asking for help",
                "When can someone come? | Asking about time", "It's getting worse. | Explaining urgency", "I'll be at home after six. | Giving availability"),
            """
                Tenant: Hello, Mr Reddy. This is Priya from flat 302.
                Landlord: Hello, Priya. Is everything OK?
                Tenant: I'm afraid the kitchen tap is leaking. It started last week, and now it's getting worse.
                Landlord: Oh no. I'll send a plumber. When are you at home?
                Tenant: I'll be at home after six every day this week.
                Landlord: OK, he'll come tomorrow at six thirty.
                Tenant: Thank you very much.
            """,
            "Say who you are, describe the problem, say when it started and if it's getting worse. Then tell them when you're at home.", """
            M|You report a problem. You say:|I'm afraid the bathroom light isn't working.|Light broken, you fix!|Bathroom.|I'm afraid + problem.
            M|The problem is becoming more serious. You say:|It's getting worse every day.|It's more bad.|Problem big now.|get worse = become more serious.
            M|You tell the landlord when you're free. You say:|I'll be at home after six.|Six me home.|I am home.|Give a clear time.
            F|The kitchen tap is ___.|leaking|leak = water comes out.
            F|Could you ___ a plumber?|send|send someone.
            F|It started ___ week.|last|last week.
            X|The fan is not working from yesterday.|The fan hasn't worked since yesterday.;The fan hasn't been working since yesterday.;The fan stopped working yesterday.|Present perfect with 'since'.
            A|When can someone come to fix it?
            T|Add 'I'm afraid' to make it polite.|The geyser isn't working.|I'm afraid the geyser isn't working.|I'm afraid... is polite.
            O|Put the conversation in order.|Hello, this is Ravi from flat 5.;Hi Ravi. What's the problem?;The bedroom window is broken.;I'll send someone tomorrow.|Introduction, question, problem, solution.
            Q|The electrician can come on Saturday morning between nine and twelve. Is someone at home then?|When can the electrician come?|Saturday morning|Saturday evening|Tomorrow|'on Saturday morning between nine and twelve'.
            Q|I'll pay for the repair this time, but please don't put heavy things on the shelf again.|Who will pay for the repair?|The landlord|The tenant|They'll share|'I'll pay for the repair this time'.
            D|I'm afraid the kitchen tap is leaking.
            W|Write a message to your landlord: describe a problem, when it started and when you're at home.|Hello Mr Reddy, this is Priya from flat 302. I'm afraid the bathroom tap is leaking. It started on Monday and it's getting worse. I'm at home after 6 pm.|25
            """),
        A2Situation("neighbour-noise", "Talking to a neighbour about noise", "Raise a problem politely and agree a solution",
            listOf("Sorry to bother you, but... | Starting politely", "The music was quite loud last night. | Explaining the problem",
                "I have to get up early for work. | Giving your reason", "Would you mind turning it down after ten? | Asking politely",
                "Thanks for understanding. | Thanking", "I'm sorry, I didn't realise. | What the neighbour may say"),
            """
                Kavya: Hi, I'm Kavya from downstairs. Sorry to bother you, but the music was quite loud last night.
                Neighbour: Oh, I'm sorry. I didn't realise.
                Kavya: It's OK. It's just that I have to get up at five for work. Would you mind turning it down after ten?
                Neighbour: Of course. I'll use headphones late at night.
                Kavya: Thanks for understanding.
                Neighbour: No problem. Please tell me if it happens again.
            """,
            "'Would you mind + -ing?' is a very polite way to ask someone to change something. Explain your reason so it doesn't sound like an attack.", """
            M|You want to ask your neighbour to be quieter. You say:|Would you mind turning the music down after ten?|Stop music!|Your music is terrible.|Would you mind + -ing?
            M|You start the conversation politely. You say:|Sorry to bother you, but the TV is very loud at night.|Hey, you, the TV!|I hate noise.|Apologise first, then explain.
            M|Your neighbour agrees. You say:|Thanks for understanding.|Finally.|OK, good for you.|Thank them warmly.
            F|Would you mind ___ the music down?|turning|Would you mind + -ing?
            F|I'm sorry, I didn't ___ it was so loud.|realise;realize;know|realise = understand.
            F|I have to ___ up early for work.|get|get up = leave bed.
            X|Would you mind to close the door?|Would you mind closing the door?|Would you mind + -ing.
            A|Would you mind turning it down after ten?
            T|Make it very polite with 'Would you mind'.|Turn the TV down.|Would you mind turning the TV down?|Would you mind + -ing?
            O|Put the conversation in order.|Sorry to bother you.;Hi! Is everything OK?;The music is a bit loud. I have an exam tomorrow.;Oh, sorry! I'll turn it down.|Opener, reply, problem, solution.
            Q|We're having a party on Saturday for my son's birthday. Sorry about the noise. It will finish by eleven.|When will the party finish?|By eleven|By midnight|By ten|'It will finish by eleven.'
            Q|I'm sorry about the dog. He barks when we leave him alone. We'll take him to a trainer.|What will the neighbours do?|Take the dog to a trainer|Give the dog away|Stay at home|'We'll take him to a trainer.'
            D|Would you mind turning it down after ten?
            W|Write a polite note to a neighbour about noise. Explain the problem, give a reason and make a request.|Hi, I'm Kavya from flat 201. Sorry to bother you, but the music was quite loud last night. I have to get up early for work. Would you mind turning it down after ten? Thanks!|25
            """),
        A2Situation("inviting-neighbours", "Inviting neighbours over", "Invite, give details and respond to replies",
            listOf("We've just moved in next door. | Introducing yourself", "We're having a small get-together on Sunday. | Inviting",
                "Would you like to come? | Asking", "It's nothing formal. | Explaining the style", "Just bring yourselves! | About gifts",
                "We'd love to. | Accepting"),
            """
                Rahul: Hi! I'm Rahul, and this is my wife, Sneha. We've just moved in next door.
                Neighbour: Welcome! I'm Mr Nair.
                Rahul: We're having a small get-together on Sunday evening to meet the neighbours. Would you like to come?
                Neighbour: That's very kind. What time?
                Rahul: Around six. It's nothing formal: just snacks and tea.
                Neighbour: We'd love to. Should we bring anything?
                Rahul: No, just bring yourselves!
            """,
            "When inviting, give the event, day, time and style (formal or relaxed). When accepting, ask 'Should we bring anything?'", """
            M|You invite your neighbours. You say:|We're having a small get-together on Sunday. Would you like to come?|Sunday come.|Party, you must come.|Give the event and ask.
            M|You accept an invitation. You say:|We'd love to. Should we bring anything?|OK, yes, food?|Maybe I come.|Accept and offer to bring something.
            M|You can't go to the party. You say:|That's very kind, but we're away this weekend.|No.|We don't want.|Thank them and give a reason.
            F|We've just moved ___ next door.|in|move in = start living somewhere.
            F|Would you ___ to come?|like|Would you like to...?
            F|It's nothing ___. Just tea and snacks.|formal|nothing formal = relaxed.
            X|You want to come to our home on Sunday?|Would you like to come to our home on Sunday?;Do you want to come to our home on Sunday?|Would you like to...? or Do you want to...?
            A|We're having a small get-together on Sunday.
            T|Make the invitation more polite.|Do you want to come for dinner?|Would you like to come for dinner?|Would you like to...? is more polite.
            O|Put the conversation in order.|We're having a party on Saturday. Would you like to come?;We'd love to! What time?;About seven.;Great. See you then!|Invitation, acceptance, time, close.
            Q|Thanks for the invitation, but we're going to my parents' house on Sunday. Maybe next time?|Will the neighbour come?|No|Yes|Maybe later on Sunday|'we're going to my parents' house on Sunday'.
            Q|Come at seven. We'll eat at about eight, so don't have dinner before you come!|What should the guests not do?|Have dinner before coming|Come at seven|Bring dessert|'don't have dinner before you come'.
            D|We've just moved in next door.
            W|Write a note inviting your new neighbours to tea: who you are, when and what it is.|Hi! We're Rahul and Sneha from flat 12. We've just moved in. We're having tea and snacks on Sunday at 6 pm. Would you like to come?|22
            """),
        A2Situation("plumber-electrician", "Calling a plumber or electrician", "Describe the problem and arrange a visit",
            listOf("I need a plumber as soon as possible. | Asking for urgent help", "The bathroom pipe is leaking. | Describing the problem",
                "Half the lights in the house aren't working. | An electrical problem", "Can you come today? | Asking about time",
                "How much do you charge for a visit? | Asking the price", "My address is... | Giving your address"),
            """
                Electrician: Hello, Sharma Electricals.
                Customer: Hello. Half the lights in my house aren't working, and the fan in the bedroom stopped too.
                Electrician: Did anything happen before that?
                Customer: There was a loud noise when I turned on the geyser.
                Electrician: OK. I can come at four this afternoon. My visit charge is three hundred rupees.
                Customer: That's fine. My address is 14 Rose Street, near the post office.
                Electrician: Got it. Don't turn on the geyser until I check it.
            """,
            "Describe what happened before the problem started. It helps the expert understand. Always ask about the visit charge before they come.", """
            M|You need help urgently. You say:|I need a plumber as soon as possible. A pipe is leaking.|Plumber!|Water, water!|Explain urgency and the problem.
            M|You want to know the cost. You ask:|How much do you charge for a visit?|Money how?|Visit is free?|charge = ask as a price.
            M|You give directions to your house. You say:|My address is 14 Rose Street, near the post office.|I live in a house.|Come find me.|Give the address and a landmark.
            F|The bathroom pipe is ___.|leaking|leaking = water is coming out.
            F|Can you come ___ possible?|as soon as|as soon as possible.
            F|There was a loud noise ___ I turned on the geyser.|when;after;as|when + past.
            X|The lights are not working since morning.|The lights haven't worked since this morning.;The lights haven't been working since this morning.;The lights stopped working this morning.|Present perfect with since.
            A|How much do you charge for a visit?
            T|Change to a question with 'Can you'.|Come today.|Can you come today?;Could you come today?|Can/Could you + verb?
            O|Put the call in order.|Hello. I need a plumber. My kitchen sink is blocked.;When would you like me to come?;As soon as possible.;I can come in an hour.|Problem, question, answer, offer.
            Q|The pipe is old, so I need to change it. It will cost twelve hundred rupees, including the part.|Why does the pipe need changing?|It's old.|It's the wrong size.|It's too expensive.|'The pipe is old'.
            Q|I'm busy today, but I can come tomorrow at nine. In the meantime, turn off the main water tap.|What should the customer do until tomorrow?|Turn off the main water tap|Use a bucket|Call another plumber|'turn off the main water tap'.
            D|I need a plumber as soon as possible.
            W|Write what you'd say on the phone to an electrician: describe the problem and ask when they can come.|Hello, half the lights in my flat aren't working since this morning. Can you come today? How much do you charge for a visit?|20
            """),
        A2Situation("gas-booking", "Booking a gas cylinder or delivery", "Book a delivery and check details",
            listOf("I'd like to book a gas cylinder. | Booking", "My customer number is... | Giving your number", "When will it be delivered? | Asking about time",
                "Can it come in the morning? | Asking for a time", "Do I pay the delivery person? | Asking about payment", "I haven't received it yet. | Following up"),
            """
                Agent: Indane Gas, how can I help?
                Customer: Hi, I'd like to book a gas cylinder. My customer number is 4 5 2 7 8.
                Agent: Thank you, Mrs Rao. It will be delivered in two days.
                Customer: Can it come in the morning? I'm at work in the afternoon.
                Agent: I'll add a note for the morning.
                Customer: Do I pay the delivery person?
                Agent: Yes, or you can pay online with the link we'll send you.
            """,
            "Keep your customer number ready. Ask when it will come and how to pay. If it doesn't come, call and say 'I haven't received it yet.'", """
            M|You want a gas cylinder. You say:|I'd like to book a gas cylinder, please.|Gas!|Cylinder give me.|I'd like to book...
            M|Your delivery hasn't come. You say:|I booked a cylinder three days ago, but I haven't received it yet.|Where cylinder?|You forgot me.|Explain clearly with dates.
            M|You need a morning delivery. You ask:|Can it come in the morning?|Morning give.|I want morning time come.|Can it come...?
            F|When ___ it be delivered?|will;can|When will it be delivered?
            F|I haven't ___ it yet.|received;got|haven't + past participle + yet.
            F|My customer number ___ 45278.|is|My number is...
            X|I didn't received the cylinder.|I didn't receive the cylinder.;I haven't received the cylinder.|didn't + base verb.
            A|When will it be delivered?
            T|Add 'yet' to the negative present perfect.|I haven't got the delivery.|I haven't got the delivery yet.|yet goes at the end.
            O|Put the call in order.|I'd like to book a cylinder.;Your customer number, please?;It's 32198.;Thank you. Delivery in two days.|Request, question, answer, information.
            Q|Your cylinder will be delivered on Thursday between ten and one. The delivery person will call before coming.|When will the cylinder come?|Thursday between ten and one|Thursday afternoon|Friday morning|'on Thursday between ten and one'.
            Q|I'm sorry for the delay. There was a strike at the depot. Your cylinder will come tomorrow.|Why was there a delay?|A strike at the depot|Bad weather|A wrong address|'There was a strike at the depot.'
            D|I'd like to book a gas cylinder, please.
            W|Write a message following up on a delivery that hasn't arrived. Include when you booked it.|Hello, I booked a gas cylinder on Monday, but I haven't received it yet. My customer number is 45278. When will it come?|20
            """),
        A2Situation("internet-install", "Getting the internet installed", "Choose a plan and arrange installation",
            listOf("I'd like to get broadband at home. | Starting", "What speeds do you offer? | Asking about plans", "Is there an installation charge? | Asking about extra costs",
                "When can the technician come? | Arranging a visit", "Is the router included? | Asking about equipment", "Is there a contract? | Asking about rules"),
            """
                Customer: Hi. I'd like to get broadband at home. What plans do you have?
                Agent: We have a hundred Mbps for six hundred a month, or three hundred Mbps for nine hundred.
                Customer: I work from home, so I'll take the faster one. Is there an installation charge?
                Agent: It's free if you pay for six months in advance.
                Customer: Is the router included?
                Agent: Yes. A technician can come on Saturday morning.
                Customer: Perfect.
            """,
            "Explain how you'll use the internet (work, films, gaming). Ask about hidden costs: installation, router, contract length.", """
            M|You want to know the plans. You ask:|What plans do you have?|Plan?|Internet give me plan now.|Ask clearly.
            M|You want to know about extra costs. You ask:|Is there an installation charge?|Money extra?|You take money?|installation charge = cost of setting up.
            M|You work from home and need fast internet. You say:|I work from home, so I need a fast connection.|Me home work fast.|Fast!|Explain your need with 'so'.
            F|Is the router ___?|included|included = part of the price.
            F|I'll take the ___ one.|faster|fast → faster.
            F|When can the ___ come?|technician|technician = person who installs it.
            X|I want internet in my home with fast.|I want fast internet at home.;I'd like a fast internet connection at home.|Adjective before noun; at home.
            A|Is the router included in the price?
            T|Join with 'so'.|I watch a lot of films. I need a fast plan.|I watch a lot of films, so I need a fast plan.|so joins a reason and result.
            O|Put the conversation in order.|I'd like broadband at home.;Which plan would you like?;The 100 Mbps plan, please.;Great. A technician can come tomorrow.|Request, question, choice, arrangement.
            Q|The contract is for twelve months. If you cancel before that, you'll pay a fee of one thousand rupees.|What happens if you cancel early?|You pay a fee.|You get a refund.|Nothing.|'you'll pay a fee of one thousand rupees'.
            Q|The technician will take about two hours. Please make sure someone over eighteen is at home.|Who must be at home?|Someone over eighteen|The account holder only|Nobody|'make sure someone over eighteen is at home'.
            D|Is there an installation charge?
            W|Write three questions you'd ask an internet company before choosing a plan.|What speeds do you offer? Is there an installation charge? Is the router included?|12
            """),
        A2Situation("house-guests", "Having guests to stay", "Welcome guests, show them around and make them comfortable",
            listOf("Welcome! Come in. | Welcoming", "Let me take your bag. | Helping", "This is your room. | Showing the room", "Make yourself at home. | Being friendly",
                "The bathroom is next to the kitchen. | Showing where things are", "Let me know if you need anything. | Offering help"),
            """
                Host: Welcome! Come in. How was the journey?
                Guest: Long, but fine, thanks.
                Host: Let me take your bag. This is your room. The bathroom is just opposite.
                Guest: It's lovely. Thank you for having me.
                Host: Make yourself at home. Dinner will be ready at eight.
                Guest: Do you need any help in the kitchen?
                Host: No, no, just relax. Let me know if you need anything.
            """,
            "As a host: welcome, help with bags, show the room and bathroom, and offer food. As a guest: thank them and offer to help.", """
            M|Your guest arrives. You say:|Welcome! Come in. How was the journey?|Come, sit, eat.|Why late?|Welcome them and ask about the journey.
            M|You want your guest to feel relaxed. You say:|Make yourself at home.|Do anything, it's OK, house.|Sit down here only.|'Make yourself at home' = relax as if it's your house.
            M|You're a guest and want to help. You ask:|Do you need any help in the kitchen?|I help?|Kitchen me.|Offer help politely.
            F|Let me ___ your bag.|take|Let me + verb = offer.
            F|Thank you for ___ me.|having|Thank you for having me = for letting me stay.
            F|The bathroom is ___ opposite.|just|just = exactly.
            X|Thank you for invite me.|Thank you for inviting me.;Thank you for having me.|for + -ing.
            A|Let me know if you need anything.
            T|Make it an offer with 'Let me'.|I'll carry your suitcase.|Let me carry your suitcase.|Let me + verb.
            O|Put the conversation in order.|Welcome! Come in.;Thank you for having me.;Let me show you your room.;Thanks. It's lovely.|Welcome, thanks, offer, thanks.
            Q|The Wi-Fi password is on the fridge. Breakfast is at eight, but sleep as long as you like.|Where is the Wi-Fi password?|On the fridge|In the room|On the TV|'The Wi-Fi password is on the fridge.'
            Q|Thank you so much for everything. I had a wonderful time. Next time, you must come and stay with us!|What does the guest invite the host to do?|Come and stay with them|Go on holiday|Have dinner tonight|'you must come and stay with us!'
            D|Make yourself at home.
            W|Write a thank-you message after staying with a friend for a weekend.|Hi Meena, thank you so much for having me this weekend. The food was amazing and I really enjoyed seeing the city. Next time, you must come and stay with me!|25
            """),
        A2Situation("borrowing", "Borrowing and lending", "Ask to borrow things and promise to return them",
            listOf("Could I borrow your ladder? | Asking to borrow", "I'll bring it back tomorrow. | Promising to return", "Of course. Here you are. | Lending",
                "Can you lend me some sugar? | Asking someone to lend", "Sorry, I'm using it right now. | Saying no", "Thanks, I'll return it this evening. | Thanking"),
            """
                Arjun: Hi, sorry to bother you. Could I borrow your ladder? I need to change a light bulb.
                Neighbour: Of course. Here you are.
                Arjun: Thanks. I'll bring it back in an hour.
                Neighbour: No rush. Do you need a screwdriver too?
                Arjun: Actually, yes. Could you lend me one?
                Neighbour: Sure. Here.
                Arjun: Thanks a lot. I'll return them both this afternoon.
            """,
            "You BORROW from someone (they give it to you). Someone LENDS something to you. Always say when you'll return it.", """
            M|You need your neighbour's drill. You ask:|Could I borrow your drill?|Lend me your drill, I borrow.|Drill give.|Could I borrow + thing?
            M|Your friend asks to borrow your bike, but you need it. You say:|Sorry, I'm using it today. Maybe tomorrow?|No.|Never.|Say no politely and suggest another time.
            M|You promise to give it back. You say:|I'll bring it back tomorrow.|Tomorrow it come.|I'll keep it.|bring back = return.
            F|Could I ___ your umbrella?|borrow|borrow = take for a short time.
            F|Can you ___ me some money?|lend|lend = give for a short time.
            F|I'll ___ it this evening.|return|return = give back.
            X|Can you borrow me your pen?|Can you lend me your pen?;Could you lend me your pen?;Can I borrow your pen?|lend to someone; borrow from someone.
            A|I'll bring it back tomorrow morning.
            T|Change 'borrow' to 'lend'.|Can I borrow your charger?|Can you lend me your charger?;Could you lend me your charger?|lend + person + thing.
            O|Put the conversation in order.|Could I borrow your iron?;Sure, here you are.;Thanks. I'll bring it back in an hour.;No problem.|Request, giving, promise, reply.
            Q|You can borrow the car, but please fill the tank before you bring it back.|What does the owner ask?|To fill the tank before returning it|To return it tonight|To wash it|'please fill the tank before you bring it back'.
            Q|I lent my camera to my cousin last month, and he still hasn't returned it.|What is the problem?|The cousin hasn't returned the camera.|The camera is broken.|The cousin lost it.|'he still hasn't returned it'.
            D|Could I borrow your ladder? I'll bring it back tomorrow.
            W|Write a message asking a friend to lend you something. Say why and when you'll return it.|Hi Ravi, could you lend me your suitcase? I'm going to Delhi next week. I'll return it on Sunday. Thanks!|18
            """),
        A2Situation("moving-house", "Moving house", "Book movers, change addresses and pack",
            listOf("We're moving house next month. | Explaining", "I'd like a quote for moving a two-bedroom flat. | Asking for a price",
                "Do you provide boxes? | Asking about services", "Please be careful with this. It's fragile. | Giving instructions",
                "I need to update my address. | Changing details", "Where should we put the sofa? | Organising"),
            """
                Customer: Hi. We're moving house next month. I'd like a quote for moving a two-bedroom flat.
                Mover: Sure. Where are you moving from and to?
                Customer: From Ameerpet to Kondapur. About fifteen kilometres.
                Mover: It's about twelve thousand, including packing.
                Customer: Do you provide boxes?
                Mover: Yes, we bring boxes and tape. We'll need about six hours.
                Customer: Great. Please be careful with the glass table. It's fragile.
            """,
            "Ask for a quote (a price before the job), check what's included (boxes, packing, insurance) and point out fragile things.", """
            M|You want to know the price of moving. You say:|I'd like a quote for moving a one-bedroom flat.|Moving cost me?|How much you?|a quote = a price before the job.
            M|You want them to be careful with something. You say:|Please be careful with this. It's fragile.|Don't break!|Careful, careful glass.|Polite instruction + reason.
            M|You need to change your address at the bank. You say:|I've moved house, so I need to update my address.|Address new give.|Change me.|Explain and say what you need.
            F|We're ___ house next month.|moving|move house.
            F|Do you ___ boxes?|provide|provide = give/supply.
            F|Where should we ___ the sofa?|put|put = place.
            X|We are shifting our home next month.|We're moving house next month.;We are moving house next month.|move house (not 'shift home' in standard English).
            A|Do you provide boxes and tape?
            T|Ask for a quote.|How much for moving my flat?|Could you give me a quote for moving my flat?;Can you give me a quote for moving my flat?|give someone a quote.
            O|Put the conversation in order.|I'd like a quote for moving.;From where to where?;From Pune to Mumbai.;That will be about twenty thousand.|Request, question, answer, price.
            Q|We'll pack everything on Friday and move it on Saturday morning. Please keep your jewellery and documents with you.|What should the customer keep with them?|Jewellery and documents|The TV|The kitchen things|'keep your jewellery and documents with you'.
            Q|Insurance costs an extra five hundred rupees. If anything breaks, we'll pay for it.|What does insurance do?|They pay if anything breaks.|They move faster.|They bring more boxes.|'If anything breaks, we'll pay for it.'
            D|We're moving house next month.
            W|Write a message to a moving company: say when and where you're moving and ask for a quote.|Hello, we're moving from Ameerpet to Kondapur on 15 June. It's a two-bedroom flat. Could you give me a quote, including packing?|22
            """),
    )
}
