package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 51–60: home and community. */
internal object B1Situations6 {
    val all = listOf(
        A2Situation("society-committee", "Raising a problem at a residents' meeting", "Explain a shared problem and propose a solution",
            listOf("I'd like to raise an issue that affects all of us. | Introducing the topic", "Over the past few weeks, I've noticed that… | Describing the problem",
                "I'm sure many of you have had the same experience. | Involving others", "What if we…? | Proposing a solution",
                "Could we put it to a vote? | Asking for a decision", "Who would be willing to help organise it? | Asking for volunteers"),
            """
                Resident: Thank you. I'd like to raise an issue that affects all of us — parking.
                Resident: Over the past few weeks, I've noticed that visitors park in residents' spaces, and some of us have nowhere to park in the evening.
                Secretary: Yes, we've had several complaints.
                Resident: What if we gave each flat a parking sticker, and visitors used the area near the gate?
                Another resident: That's a good idea, but who would check?
                Resident: The security guard could check in the evenings. Could we put it to a vote?
                Secretary: All in favour? … The proposal is accepted.
            """,
            "At community meetings, present the problem as something that affects everyone, suggest a practical solution and ask for a decision or volunteers.", """
            M|How could you introduce a problem at a meeting?|I'd like to raise an issue that affects all of us.|I'm angry about something.|Listen to me now.|Introduce it calmly and as a shared issue.
            M|Which sentence proposes a solution?|What if we gave each flat a parking sticker?|Parking is terrible.|Someone should do something.|'What if we…?' suggests an idea.
            M|You want the group to decide. You say:|Could we put it to a vote?|I've decided for everyone.|Let's never talk about this again.|Ask for a vote.
            F|I'd like to ___ an issue about the lift.|raise|'raise an issue' = bring up a problem.
            F|Over the past few weeks, I've ___ that the gate is often open.|noticed|'I've noticed that…'
            F|Who would be ___ to help?|willing|'willing to' = ready to.
            X|I want to raise a issue about the parking.|I want to raise an issue about the parking.|'an' before a vowel sound.
            A|I'm sure many of you have had the same experience.
            T|Make this proposal more polite.|You must fix the lights.|Could we arrange for the stair lights to be fixed?;What if we asked an electrician to fix the lights this month?|Use 'Could we…?' or 'What if we…?'.
            O|Put the meeting in order.|I'd like to raise an issue about rubbish.;Please go ahead.;The bins are full by Thursday every week.;Could we ask for a second collection?|Introduction, permission, problem, proposal.
            Q|The repair will cost about two thousand rupees per flat. If everyone agrees, we can collect the money this month and start next month.|When could the repair start?|Next month|This week|Next year|'we can collect the money this month and start next month'.
            Q|Thank you for the suggestion. Before we vote, I think we need more information about the cost. Could Mr Rao get three quotes by our next meeting?|What does the secretary want before voting?|More information about the cost|Everyone's phone numbers|A new secretary|'we need more information about the cost'.
            D|I'd like to raise an issue that affects all of us.
            W|Write a short message to your residents' group about a problem in the building and suggest a solution.|Dear neighbours, I've noticed that the lift has been broken several times this month, and it's very difficult for older residents. What if we asked the company for a full service instead of small repairs? Could we discuss this at Sunday's meeting? Thanks, Anita (Flat 302)|39
            """),
        A2Situation("community-event", "Organising a community event", "Plan tasks, dates and responsibilities with neighbours",
            listOf("We're thinking of organising a street party for Diwali. | Introducing the plan", "Would anyone be interested in helping? | Asking for help",
                "Could you be in charge of the music? | Giving responsibility", "We'll need to get permission from the council. | Mentioning requirements",
                "Let's make a list of what we need. | Organising", "I'll send everyone a message with the details. | Following up"),
            """
                Meena: We're thinking of organising a cleanliness drive in the park on Sunday. Would anyone be interested in helping?
                Rohan: I'd love to. What do you need?
                Meena: We need gloves, bags and some tools. Could you be in charge of collecting them?
                Rohan: Sure. I'll ask the hardware shop if they'll donate some.
                Sara: I can make posters and put them up in the market.
                Meena: Great. We'll also need to tell the park office. I'll do that tomorrow. Let's make a list of who's doing what, and I'll send everyone a message.
            """,
            "When organising an event, divide the work clearly: who does what, by when. Write it down and share it so nobody forgets their task.", """
            M|How could you ask neighbours to help?|Would anyone be interested in helping with the event?|You must help me.|Who's free? Everyone?|Ask politely and openly.
            M|Which sentence gives someone a responsibility?|Could you be in charge of the music?|Do music.|Music is important.|'be in charge of' = be responsible for.
            M|Which sentence helps organise the work?|Let's make a list of who's doing what.|Let's just see what happens.|Someone will do it.|A list prevents confusion.
            F|We're thinking ___ organising a street party.|of;about|'thinking of + -ing'.
            F|Could you be in ___ of the food?|charge|'in charge of'.
            F|We'll need to get ___ from the council.|permission|'get permission'.
            X|We are thinking to organise a party.|We are thinking of organising a party.|'think of + -ing' for plans.
            A|Would anyone be interested in helping with the decorations?
            T|Turn this into a polite request.|You do the posters.|Could you make the posters?;Would you mind being in charge of the posters?|Use 'Could you…?' or 'Would you mind…?'.
            O|Put the planning conversation in order.|We're planning a sports day for the kids.;Great idea! When?;On the first Sunday of next month.;I can organise the prizes.|Idea, question, answer, offer.
            Q|The council says we can use the park, but we must finish by eight and clean up afterwards. We also need to keep music at a low volume.|Which condition does the council give?|Finish by eight and clean up|Pay a large fee|Invite the mayor|'we must finish by eight and clean up afterwards'.
            Q|So far, twenty families have said they're coming, and eight people have offered to cook. We still need someone to bring tables and chairs.|What is still needed?|Someone to bring tables and chairs|More cooks|More families|'We still need someone to bring tables and chairs.'
            D|Could you be in charge of collecting the gloves and bags?
            W|Write a short message to neighbours inviting them to help with a community event. Include what, when and how they can help.|Hi everyone, we're organising a cleanliness drive in Green Park on Sunday 12 March from 8 to 11 a.m. We need volunteers to collect rubbish, make posters and bring water. If you'd like to help, please reply by Thursday. Thanks, Meena|34
            """),
        A2Situation("renovation", "Dealing with a builder", "Discuss work, prices and delays",
            listOf("Could you give me a quote for the work? | Asking for a price", "How long will the job take? | Asking about time",
                "Does the price include materials? | Checking what's included", "The work was supposed to be finished last week. | Raising a delay",
                "I'm not happy with the quality of this part. | Complaining about quality", "I'd like this fixed before I pay the rest. | Being firm"),
            """
                Owner: Could you give me a quote for retiling the bathroom?
                Builder: Forty thousand rupees, including materials. It'll take about ten days.
                Owner: That's fine. Can you start on Monday?
                (Three weeks later)
                Owner: The work was supposed to be finished last week, and it's still not done.
                Builder: Sorry, we had a problem getting the tiles.
                Owner: I understand, but I'm not happy with the corner near the shower. The tiles aren't straight. I'd like this fixed before I pay the rest.
                Builder: OK. We'll redo that part tomorrow.
            """,
            "Before work starts, agree on the price, what it includes and the finish date — in writing if possible. If you're unhappy, point to the exact problem and pay the final amount only when it's fixed.", """
            M|How do you ask for a price before work starts?|Could you give me a quote for the work?|How much money do you want?|Is it cheap?|'quote' = estimated price.
            M|Which question checks what's included?|Does the price include materials?|Is it a good price?|Are you sure?|Ask what the price covers.
            M|The work isn't good. You say:|I'm not happy with this part. I'd like it fixed before I pay the rest.|It's terrible. I won't pay anything.|It's OK, never mind.|Be firm but fair.
            F|Could you give me a ___ for painting the flat?|quote;price|'quote' = price before the job.
            F|The work was ___ to be finished last week.|supposed|'was supposed to' = was planned to.
            F|I'd like this ___ before I pay the rest.|fixed;repaired|'have something fixed'.
            X|The work supposed to be finished on Monday.|The work was supposed to be finished on Monday.|'be supposed to' needs 'be'.
            A|Does the price include materials and cleaning up afterwards?
            T|Make this complaint clearer and calmer.|Your work is bad!|I'm not happy with the tiles near the door. They're not straight.;The paint on this wall is uneven. Could you fix it, please?|Point to the exact problem.
            O|Put the conversation in order.|Could you give me a quote for painting two rooms?;Twenty thousand rupees, including paint.;How long will it take?;About four days.|Request, quote, question, answer.
            Q|We found a water leak behind the wall. We need to fix it before we can put the tiles on. It'll cost an extra five thousand and add two days.|Why will the job take longer?|They found a water leak.|The builder is ill.|The tiles are the wrong colour.|'We found a water leak behind the wall.'
            Q|I'll need half the money before we start, to buy materials, and the other half when the job is finished.|When must the owner pay the second half?|When the job is finished|Before they start|After one week|'the other half when the job is finished'.
            D|The work was supposed to be finished last week.
            W|Write a short message to a builder about a delay and a problem with the quality of the work.|Hello Mr Singh, the bathroom work was supposed to be finished on Friday, but it's still not complete. Also, the tiles near the shower are not straight. Could you fix this by Wednesday? I'll pay the rest when the work is finished. Thanks, Priya|37
            """),
        A2Situation("parking-dispute", "A disagreement with a neighbour about parking", "Solve a conflict without making it worse",
            listOf("Sorry to bother you, but I think you've parked in my space. | Starting politely", "I need to leave early for work. | Explaining your need",
                "Maybe there's been a misunderstanding. | Reducing tension", "Could we find a solution that works for both of us? | Suggesting cooperation",
                "How about we swap numbers so we can message each other? | Proposing an idea", "Thanks for understanding. | Ending well"),
            """
                Kiran: Sorry to bother you, but I think you've parked in my space.
                Neighbour: Oh, is that your space? I thought visitors could park there.
                Kiran: Maybe there's been a misunderstanding. Each flat has a numbered space, and this one is for flat twelve. I need to leave at seven for work.
                Neighbour: I'm sorry. My son is visiting this week, and there was nowhere else.
                Kiran: I understand. Could we find a solution that works for both of us? How about we swap numbers, so you can message me if you need the space?
                Neighbour: That's very kind. Thanks for understanding.
            """,
            "In a disagreement with a neighbour, assume a misunderstanding first. Stay friendly, explain your need and look for a solution that works for both of you.", """
            M|How should you start?|Sorry to bother you, but I think you've parked in my space.|Move your car now!|Are you stupid?|Start politely.
            M|Which sentence reduces tension?|Maybe there's been a misunderstanding.|You did this on purpose.|I'll call the police.|Assume a mistake.
            M|Which sentence suggests cooperation?|Could we find a solution that works for both of us?|It's my space, end of story.|Never park here again.|Look for a shared solution.
            F|Sorry to ___ you, but I think you've parked in my space.|bother;disturb|A polite opening.
            F|Maybe there's ___ a misunderstanding.|been|'there's been' = there has been.
            F|How about we ___ numbers?|swap;exchange|'swap' = exchange.
            X|I think you parked your car on my space.|I think you parked your car in my space.|'in a parking space'.
            A|Could we find a solution that works for both of us?
            T|Make this request friendlier.|Don't park here again.|Could you avoid parking here in the mornings? I need to leave early.;Would you mind not parking here before eight? I leave for work early.|Explain your need and ask politely.
            O|Put the conversation in order.|Sorry to bother you, but this is my space.;Oh, I'm sorry. I didn't know.;No problem. It's not marked very clearly.;I'll move my car right away.|Polite start, apology, friendly response, solution.
            Q|My guests will be here until Sunday. Would it be OK if they parked in your space during the day while you're at work? They'll move by six.|What does the neighbour ask?|If her guests can use the space during the day|If she can buy the space|If he can move to another flat|'Would it be OK if they parked in your space during the day'.
            Q|The committee has decided to paint flat numbers on each space and put up a sign for visitor parking near the gate.|What has the committee decided?|To paint numbers and add a visitor sign|To ban visitors|To charge for parking|'paint flat numbers on each space and put up a sign for visitor parking'.
            D|Sorry to bother you, but I think you've parked in my space.
            W|Write a friendly note to leave on a neighbour's car that is parked in your space.|Hello! I'm sorry to bother you, but this is the space for flat 12, and I need to leave at seven tomorrow for work. Could you move your car tonight? If you need the space sometimes, please message me on 98450 12345. Thanks, Kiran|37
            """),
        A2Situation("lost-pet", "Asking neighbours about a lost pet", "Describe your pet and ask for help",
            listOf("Have you seen a small brown dog around here? | Asking for help", "He's got a white patch on his chest and a red collar. | Describing the pet",
                "He went missing yesterday evening. | Saying when", "He's very friendly, but he might be frightened. | Giving useful information",
                "Could you call me if you see him? | Asking for contact", "I'm putting up posters around the area. | Explaining what you're doing"),
            """
                Owner: Excuse me, have you seen a small brown dog around here?
                Shopkeeper: What does he look like?
                Owner: He's got a white patch on his chest and a red collar with a bell. He went missing yesterday evening when the gate was left open.
                Shopkeeper: I don't think so, but I'll keep an eye out.
                Owner: Thank you. He's very friendly, but he might be frightened. Could you call me if you see him? Here's my number.
                Shopkeeper: Of course. You should ask at the vet's clinic too. People sometimes take lost animals there.
                Owner: Good idea. I'm putting up posters around the area as well.
            """,
            "When describing a lost pet, give size, colour, special marks and anything it's wearing. Say when and where it went missing, and leave your phone number.", """
            M|Which description is most useful?|A small brown dog with a white patch on his chest and a red collar|A dog|A nice animal|Give specific details.
            M|Which sentence gives useful information about behaviour?|He's friendly, but he might be frightened.|He's my baby.|He's the best dog.|Help people know how to approach him.
            M|Which request helps you most?|Could you call me if you see him? Here's my number.|Find him!|Tell everyone.|Give a clear way to contact you.
            F|He went ___ yesterday evening.|missing|'go missing' = become lost.
            F|He's ___ a white patch on his chest.|got|'He's got' = he has.
            F|I'll keep an ___ out for him.|eye|'keep an eye out' = watch for.
            X|Have you seen my dog? He is missing since yesterday.|Have you seen my dog? He has been missing since yesterday.|Present perfect with 'since'.
            A|He went missing yesterday evening when the gate was left open.
            T|Describe the cat more clearly.|My cat is lost.|My grey cat with green eyes has been missing since Monday.;Have you seen a small grey cat with a blue collar?|Add colour, size and details.
            O|Put the conversation in order.|Have you seen a white cat around here?;What's she like?;She's small, with one black ear.;Sorry, no. But I'll look out for her.|Question, request, description, reply.
            Q|I think I saw a dog like that near the school this morning. It was sitting under the bus shelter. I tried to call it, but it ran away.|Where was the dog seen?|Near the school, under the bus shelter|In the market|At the vet's|'near the school… under the bus shelter'.
            Q|Someone brought a brown dog to the clinic last night. He's safe and has eaten. Please bring a photo of him to show he's yours.|What should the owner bring?|A photo of the dog|Money|The dog's food|'Please bring a photo of him'.
            D|He's got a white patch on his chest and a red collar.
            W|Write a short poster for a lost pet. Include a description, when and where it went missing and how to contact you.|LOST DOG. Bruno is a small brown dog with a white patch on his chest and a red collar with a bell. He went missing on Tuesday evening near Lake Road. He is friendly but may be frightened. Please call 98450 77881. Thank you!|37
            """),
        A2Situation("school-admission", "Asking about school admission", "Ask about places, fees and requirements for a child",
            listOf("We're moving to the area and looking for a school for our daughter. | Explaining the situation", "Do you have any places in Class 3? | Asking about places",
                "What documents do we need for admission? | Asking about requirements", "Is there an entrance test or interview? | Asking about the process",
                "What are the fees, and are there any extra costs? | Asking about money", "Could we visit the school before we apply? | Asking to visit"),
            """
                Parent: Good morning. We're moving to the area next month and looking for a school for our daughter.
                Office: How old is she?
                Parent: Eight. She'll be in Class 3. Do you have any places?
                Office: We have two places left in Class 3.
                Parent: What documents do we need for admission?
                Office: Her birth certificate, her last school report and a transfer certificate from her current school.
                Parent: Is there an entrance test?
                Office: Just a short conversation with the teacher. Would you like to visit the school first?
                Parent: Yes, please. That would be great.
            """,
            "When you choose a school, ask about places, documents, fees and extra costs, and try to visit. Prepare a list of questions so you don't forget anything.", """
            M|How should you explain your situation?|We're moving to the area and looking for a school for our son.|I need a school.|Is this a school?|Give the context first.
            M|Which question asks about money?|What are the fees, and are there any extra costs?|Is it expensive?|Why so much?|Ask about fees and extras.
            M|You'd like to see the school. You ask:|Could we visit the school before we apply?|Show me everything now.|Is it nice?|Ask politely to visit.
            F|Do you have any ___ in Class 3?|places;seats|'places' = spaces for students.
            F|What documents do we need for ___?|admission|'admission' = being accepted.
            F|Is there an entrance test ___ interview?|or|A choice question.
            X|Our daughter will be eight years in June.|Our daughter will be eight in June.|Don't add 'years' after the age with 'be'.
            A|We're moving to the area next month and looking for a school for our daughter.
            T|Make this question complete and polite.|Fees?|Could you tell me what the fees are for Class 3?;What are the yearly fees, and are there any extra costs?|Ask a full question.
            O|Put the conversation in order.|We're looking for a school for our son.;How old is he?;He's six.;We have a place in Class 1.|Situation, question, answer, information.
            Q|The yearly fee is sixty thousand rupees. Books, uniforms and the school bus are extra. Sports and music lessons are included.|What is included in the fee?|Sports and music lessons|Books|The school bus|'Sports and music lessons are included.'
            Q|Applications close on the fifteenth of March. We'll contact all families by the end of March to tell them if they have a place.|When will families find out?|By the end of March|On the fifteenth of March|In June|'We'll contact all families by the end of March'.
            D|What documents do we need for admission?
            W|Write a short email to a school asking about admission for your child. Give the child's age and ask two questions.|Dear Sir or Madam, we are moving to Pune in June, and we are looking for a school for our son, who is ten. Do you have any places in Class 5? Could you also tell me what documents we need for admission? Thank you, Mr and Mrs Joshi|40
            """),
        A2Situation("municipal-complaint", "Reporting a problem to the city council", "Report a public problem clearly and follow up",
            listOf("I'd like to report a problem with the street lights on… | Starting the report", "They've been broken for over two weeks. | Saying how long",
                "It's dangerous, especially for women and children at night. | Explaining why it matters", "Could you give me a complaint number? | Asking for a reference",
                "When can we expect it to be fixed? | Asking about time", "I'll call again if it isn't fixed by then. | Following up"),
            """
                Caller: Hello, I'd like to report a problem with the street lights on Lake Road, near the school.
                Officer: What's the problem?
                Caller: Four lights have been broken for over two weeks. It's very dark at night, and it's dangerous, especially for women and children walking home.
                Officer: I'm sorry. I'll register a complaint. Your number is SL four four eight.
                Caller: When can we expect them to be fixed?
                Officer: Usually within seven working days.
                Caller: Thank you. I'll call again if they aren't fixed by then.
            """,
            "When you report a public problem, give the exact location, how long it has lasted and why it matters. Always ask for a complaint number so you can follow up.", """
            M|Which sentence gives the location clearly?|The street lights on Lake Road, near the school, are broken.|Lights are broken somewhere.|It's dark.|Give an exact location.
            M|Which sentence explains why it matters?|It's dangerous, especially for children walking home at night.|I don't like it.|It's ugly.|Explain the effect on people.
            M|Why should you ask for a complaint number?|So you can follow up later|To win a prize|To complain twice|A number helps you check progress.
            F|They've been broken ___ over two weeks.|for|'for' + period.
            F|Could you give me a ___ number?|complaint;reference|A number to identify your report.
            F|When can we ___ it to be fixed?|expect|'expect' = think something will happen.
            X|The lights are broken since two weeks.|The lights have been broken for two weeks.|Present perfect + 'for'.
            A|It's dangerous, especially for women and children walking home at night.
            T|Make this report more useful.|Road bad.|There's a big hole in the road outside the hospital, and cars are swerving to avoid it.;There's been a large pothole on Station Road for a month.|Give location, problem and why it's dangerous.
            O|Put the call in order.|I'd like to report a water leak.;Where exactly?;On Park Street, opposite the bank.;Thank you. Your complaint number is W209.|Report, question, location, reference.
            Q|Your complaint has been sent to the electricity department. An engineer will inspect the area on Thursday, and you'll get a text message when the work is completed.|How will the caller know the work is done?|By text message|By letter|By email|'you'll get a text message when the work is completed'.
            Q|You can also report problems through the city app. You can upload photos and see the progress of your complaint.|What can people do in the city app?|Upload photos and see progress|Pay their rent|Book a taxi|'You can upload photos and see the progress of your complaint.'
            D|They've been broken for over two weeks.
            W|Write a short online complaint to your city council about a public problem. Include where, how long and why it matters.|Dear Sir or Madam, I would like to report a broken water pipe on Station Road, opposite the post office. Water has been leaking for ten days, and the road is flooded. It is dangerous for people on motorbikes. Please fix it as soon as possible. Regards, Neha Rao|41
            """),
        A2Situation("babysitter", "Giving instructions to a babysitter", "Explain routines, rules and emergencies",
            listOf("They usually have dinner at seven. | Explaining routines", "Please don't let them watch TV after eight. | Giving rules",
                "Riya is allergic to nuts, so please check all the food. | Giving important information", "If there's an emergency, call me first, then this number. | Emergency instructions",
                "Help yourself to anything in the fridge. | Being welcoming", "We should be back by eleven. | Saying when you'll return"),
            """
                Parent: Thanks for coming. The children usually have dinner at seven. There's pasta in the fridge — you just need to heat it up.
                Babysitter: OK. Anything they can't eat?
                Parent: Yes, Riya is allergic to nuts, so please check all the food carefully.
                Babysitter: Of course.
                Parent: Please don't let them watch TV after eight. Bedtime is half past eight, and they like a story first.
                Babysitter: What should I do if there's a problem?
                Parent: Call me first. If you can't reach me, here's my sister's number. Help yourself to anything in the fridge. We should be back by eleven.
            """,
            "When you leave children with someone, give clear information about food, allergies, bedtime, rules and emergencies. Write the most important points down.", """
            M|Which information is the most important?|Riya is allergic to nuts.|Riya likes the colour pink.|The TV remote is on the table.|Allergies are about safety.
            M|Which sentence gives a rule?|Please don't let them watch TV after eight.|They like TV.|TV is fun.|'Please don't let them…'
            M|Which sentence is welcoming?|Help yourself to anything in the fridge.|Don't touch anything.|The fridge is ours.|Make the babysitter feel comfortable.
            F|Please don't ___ them watch TV after eight.|let|'let someone do something'.
            F|Riya is allergic ___ nuts.|to|'allergic to'.
            F|Help ___ to anything in the fridge.|yourself|'help yourself' = take what you want.
            X|Please don't let them to stay up late.|Please don't let them stay up late.|let + object + base verb (no 'to').
            A|If there's an emergency, call me first, then this number.
            T|Make this rule clearer and more polite.|No sweets.|Please don't give them any sweets after dinner.;Could you make sure they don't eat sweets after six?|Explain the rule clearly.
            O|Put the instructions in order.|Dinner is at seven.;After dinner, they can play for an hour.;Bedtime is at half past eight.;Please call me if there's any problem.|Dinner, play, bedtime, emergencies.
            Q|Arjun sometimes wakes up at night because of bad dreams. If he does, just sit with him for a few minutes and leave the hall light on.|What should the babysitter do if Arjun wakes up?|Sit with him and leave the hall light on|Give him sweets|Call the parents immediately|'just sit with him for a few minutes and leave the hall light on'.
            Q|They're allowed one hour on the tablet after homework, but only educational games, not videos.|What are the children allowed to do on the tablet?|Play educational games for one hour|Watch videos|Use it all evening|'only educational games, not videos'.
            D|Please don't let them watch TV after eight o'clock.
            W|Write a short note for a babysitter with instructions about food, bedtime and emergencies.|Hi Sara, dinner is in the fridge — just heat it up at seven. Riya is allergic to nuts, so please check everything. Bedtime is 8:30, after a story. If there's a problem, call me on 98450 11223. We'll be back by eleven. Thanks!|37
            """),
        A2Situation("repair-negotiation", "Choosing between repair options", "Compare options and decide with a technician",
            listOf("What exactly is wrong with it? | Asking for the diagnosis", "Is it worth repairing, or should I buy a new one? | Asking for advice",
                "What would you do in my situation? | Asking for an opinion", "How long would the repair last? | Asking about value",
                "Is there a guarantee on the repair? | Asking about guarantees", "Let me think about it and call you tomorrow. | Taking time to decide"),
            """
                Customer: What exactly is wrong with the washing machine?
                Technician: The motor is damaged. A new one costs eight thousand rupees, including fitting.
                Customer: The machine is seven years old. Is it worth repairing, or should I buy a new one?
                Technician: A new machine would cost about twenty-five thousand. If you repair it, it might last another three or four years.
                Customer: Is there a guarantee on the repair?
                Technician: Six months on the motor.
                Customer: What would you do in my situation?
                Technician: Honestly, I'd repair it. The rest of the machine is in good condition.
                Customer: OK. Let me think about it and call you tomorrow.
            """,
            "Before paying for a big repair, ask what is wrong, how much it costs, how long the repair will last and whether there's a guarantee. Compare that with the price of something new.", """
            M|Which question helps you decide?|Is it worth repairing, or should I buy a new one?|Why is it broken?|Who broke it?|Ask for advice about value.
            M|Which question asks about guarantees?|Is there a guarantee on the repair?|Is it good?|Will it break?|A guarantee protects you.
            M|You need time to decide. You say:|Let me think about it and call you tomorrow.|Do it now.|Forget it.|Take time for big decisions.
            F|Is it ___ repairing?|worth|'worth + -ing' = has enough value.
            F|What would you do in my ___?|situation;position;place|Asking for an opinion.
            F|How long would the repair ___?|last|'last' = continue working.
            X|Is it worth to repair it?|Is it worth repairing?|'worth + -ing'.
            A|If you were me, would you repair it or buy a new one?
            T|Make this question clearer.|Fix or new?|Should I fix my old fridge or buy a new one?;Is it better to repair it or buy a new one?|Use a full question.
            O|Put the conversation in order.|What's wrong with my laptop?;The screen is broken.;How much would a new screen cost?;About six thousand rupees.|Question, diagnosis, question, price.
            Q|Repairing the phone would cost almost as much as a new one, and it's an old model, so it might have other problems soon. I'd recommend buying a new one.|What does the technician recommend?|Buying a new phone|Repairing it|Waiting a month|'I'd recommend buying a new one.'
            Q|If you decide to buy a new machine from us, we'll take the old one away for free and give you two thousand rupees off.|What will the shop do if the customer buys a new machine?|Take the old one away and give a discount|Repair the old one for free|Give a free gift|'we'll take the old one away for free and give you two thousand rupees off'.
            D|Is it worth repairing, or should I buy a new one?
            W|Write a short message to a family member explaining two options for a broken appliance and which one you prefer.|Hi Dad, the washing machine motor is broken. We can repair it for 8,000 rupees, and it should last another three years, or buy a new one for 25,000. I think we should repair it because the rest of the machine is fine. What do you think?|39
            """),
        A2Situation("helping-newcomer", "Helping a new neighbour settle in", "Give useful local information and offer help",
            listOf("Welcome to the building! I'm in flat nine. | Introducing yourself", "If you need anything, just knock. | Offering help",
                "The best place for vegetables is the market on Tuesday. | Giving local tips", "Rubbish is collected every morning at eight. | Explaining practical things",
                "Would you like me to show you around? | Offering to show them", "We have a WhatsApp group for the building. I'll add you. | Helping them connect"),
            """
                Anita: Hello! Welcome to the building. I'm Anita from flat nine.
                Neighbour: Thank you! I'm Sophie. We moved in yesterday.
                Anita: How are you settling in?
                Sophie: Slowly! I don't know where anything is yet.
                Anita: Well, the best place for vegetables is the Tuesday market on Station Road. Rubbish is collected every morning at eight, so leave it outside your door before then.
                Sophie: That's really helpful.
                Anita: We also have a WhatsApp group for the building. I'll add you. If you need anything, just knock.
            """,
            "When someone new arrives, a little practical information helps a lot: shops, rubbish collection, transport and who to ask for help. Offering to connect them with others is very welcoming.", """
            M|How could you welcome a new neighbour?|Welcome to the building! I'm Anita from flat nine.|Who are you?|Are you renting or buying?|Introduce yourself warmly.
            M|Which sentence gives a useful local tip?|The best place for vegetables is the Tuesday market.|This city is big.|I like vegetables.|Give practical information.
            M|Which sentence offers help?|If you need anything, just knock.|Don't disturb me.|Good luck.|Make it easy for them to ask.
            F|How are you settling ___?|in|'settle in' = get used to a new place.
            F|Rubbish is ___ every morning at eight.|collected|Passive: is collected.
            F|Would you like me to show you ___?|around|'show someone around'.
            X|If you need something, just knocking.|If you need something, just knock.|Imperative: base verb.
            A|We have a WhatsApp group for the building, and I'll add you.
            T|Make this offer warmer.|Ask me if problems.|If you have any problems, just come and ask me.;Please let me know if you need any help.|Use a full, friendly sentence.
            O|Put the conversation in order.|Hi, I'm Ravi from upstairs.;Nice to meet you! I'm Lena.;How are you settling in?;Quite well, thanks, but I need a good doctor.|Introduction, reply, question, answer.
            Q|The water supply is turned off every Sunday from ten to twelve for cleaning, so it's a good idea to fill a bucket on Saturday night.|What does the neighbour advise?|Filling a bucket on Saturday night|Not using water on Sunday|Calling the plumber|'it's a good idea to fill a bucket on Saturday night'.
            Q|If you want a reliable electrician, call Mr Das. He's honest and quick, and he doesn't charge too much.|Why does the neighbour recommend Mr Das?|He's honest, quick and not too expensive.|He's her brother.|He lives in the building.|'He's honest and quick, and he doesn't charge too much.'
            D|If you need anything, just knock on my door.
            W|Write a short welcome note for a new neighbour with two useful tips and an offer of help.|Hi Sophie, welcome to the building! I'm Anita from flat 9. The vegetable market on Station Road is great on Tuesdays, and rubbish is collected every morning at eight. If you need anything, just knock. See you soon!|32
            """),
    )
}
