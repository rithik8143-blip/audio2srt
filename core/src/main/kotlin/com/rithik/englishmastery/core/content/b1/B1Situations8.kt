package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 71–80: communication skills. */
internal object B1Situations8 {
    val all = listOf(
        A2Situation("group-discussion", "Taking part in a group discussion", "Give opinions, build on others' ideas and include everyone",
            listOf("In my opinion, … because… | Giving an opinion with a reason", "I'd like to add to what Riya said. | Building on an idea",
                "That's an interesting point, but… | Politely disagreeing", "What do you think, Arjun? | Including someone",
                "Could we come back to the main question? | Keeping on topic", "So, overall, we seem to agree that… | Summarising"),
            """
                Teacher: Should our school ban mobile phones completely?
                Riya: In my opinion, a complete ban isn't necessary, because phones are useful for research.
                Karan: I'd like to add to what Riya said. Some students also need phones to contact parents after school.
                Meena: That's an interesting point, but many students use phones in class for games, not research.
                Riya: What do you think, Arjun? You haven't said anything yet.
                Arjun: Maybe phones could be kept in lockers during lessons and used at break.
                Meena: So, overall, we seem to agree that a complete ban isn't needed, but there should be rules in class.
            """,
            "Good discussions are not competitions. Give reasons for your opinions, connect your ideas to what others said and invite quieter people to speak.", """
            M|Which opinion is the strongest?|In my opinion, a complete ban isn't necessary, because phones help with research.|I think no.|Phones are phones.|Give an opinion with a reason.
            M|Which sentence builds on someone else's idea?|I'd like to add to what Riya said.|Riya is wrong.|Let me speak now.|Connect your idea to others.
            M|Which sentence includes a quiet person?|What do you think, Arjun?|Arjun never talks.|Let's finish now.|Invite them to speak.
            F|I'd like to ___ to what Riya said.|add|'add to what someone said'.
            F|Could we come ___ to the main question?|back|'come back to' = return to.
            F|So, ___, we seem to agree that rules are needed.|overall|'overall' = considering everything.
            X|In my opinion I think that phones are useful.|In my opinion, phones are useful.|Don't use 'In my opinion' and 'I think' together.
            A|That's an interesting point, but I see it a little differently.
            T|Make this opinion more persuasive.|Homework is bad.|In my opinion, there's too much homework, because students don't have time to rest.;I think homework should be reduced, because students need time for sport and family.|Add a reason with 'because'.
            O|Put the discussion in order.|Should we have longer school days?;In my opinion, no, because students are already tired.;I'd like to add that teachers need time to plan.;So, overall, we agree that the school day is long enough.|Question, opinion, addition, summary.
            Q|I see what you mean about cost, but if we don't invest in better buses, more people will drive, and traffic will get worse for everyone.|What is the speaker's main argument?|Without better buses, traffic will get worse.|Buses are too expensive.|People should stop driving.|'if we don't invest in better buses… traffic will get worse'.
            Q|We've talked a lot about the problems. Could we come back to the main question — what can we actually do this year?|What does the speaker want?|To return to the main question and find actions|To end the discussion|To talk more about problems|'Could we come back to the main question'.
            D|I'd like to add to what Riya said.
            W|Write your opinion on the question 'Should students wear school uniforms?' Give two reasons.|In my opinion, students should wear uniforms. Firstly, uniforms make everyone equal, so nobody feels bad about their clothes. Secondly, they save time in the morning, because students don't have to choose what to wear.|35
            """),
        A2Situation("polite-debate", "Arguing your point politely", "Disagree firmly but respectfully with evidence",
            listOf("I see your point, but the evidence suggests… | Using evidence", "That may be true in some cases, but… | Partly agreeing",
                "Let me give you an example. | Supporting your point", "I'm not sure that's completely fair. | Questioning gently",
                "We'll have to agree to disagree on that. | Ending a disagreement", "Thanks, it's been a really interesting discussion. | Ending positively"),
            """
                Vikram: I think working from home makes people lazy.
                Anita: I see your point, but research suggests that many people are actually more productive at home.
                Vikram: That may be true for some people, but others just watch TV.
                Anita: That may be true in some cases, but most companies measure results, not hours. Let me give you an example — my team has finished more projects since we started working from home.
                Vikram: Maybe your team is different.
                Anita: Possibly. We'll have to agree to disagree on that. But it's been a really interesting discussion.
            """,
            "In a debate, attack the idea, not the person. Partly agree when you can, support your view with examples and know when to stop politely.", """
            M|Which response uses evidence?|I see your point, but research suggests the opposite.|You're wrong.|I just know it.|Support your view with evidence.
            M|Which sentence partly agrees?|That may be true in some cases, but not in all.|Absolutely not.|You never understand.|Partial agreement is persuasive.
            M|The discussion isn't going anywhere. You say:|We'll have to agree to disagree on that.|You're impossible.|Fine, you win.|End politely.
            F|The evidence ___ that people work harder at home.|suggests;shows|'suggest' = indicate.
            F|That may be true in some ___, but not in all.|cases|'in some cases'.
            F|Let me ___ you an example.|give|'give an example'.
            X|I am not agree that it makes people lazy.|I don't agree that it makes people lazy.|'agree' is a verb: I don't agree.
            A|That may be true in some cases, but most companies measure results.
            T|Make this disagreement more respectful.|That's rubbish.|I'm not sure I agree. Can I explain why?;I see it differently. Let me give you an example.|Disagree with the idea, not the person.
            O|Put the debate in order.|Video games are a waste of time.;I see your point, but some games teach problem-solving.;Do you have an example?;Yes, some puzzle games are used in schools.|Claim, partial disagreement, question, example.
            Q|You say cars are necessary in villages, and I agree. But in big cities, we have buses and metros, so we should use them more.|What does the speaker agree with?|Cars are necessary in villages.|Cars should be banned everywhere.|Buses are bad.|'You say cars are necessary in villages, and I agree.'
            Q|I'm not sure that's completely fair. Not all young people spend all day on their phones. My brother volunteers every weekend.|Why does the speaker mention her brother?|As an example against a generalisation|To complain about him|To show he uses his phone a lot|'Not all young people spend all day on their phones.'
            D|That may be true in some cases, but not in all.
            W|Write a polite reply disagreeing with this opinion: 'Online shopping is better than shopping in real shops.' Partly agree and give an example.|That may be true for some things, like books, but I don't completely agree. In real shops, you can try clothes on and get advice. For example, last month I bought shoes online, and they didn't fit, so I had to send them back.|40
            """),
        A2Situation("clarifying", "Asking for clarification", "Check understanding when something isn't clear",
            listOf("Sorry, could you explain what you mean by…? | Asking about a word or idea", "Just to check, are you saying that…? | Checking your understanding",
                "Could you give me an example? | Asking for an example", "I didn't quite catch the last part. | Asking for repetition",
                "So, if I understand correctly… | Summarising to check", "That's much clearer now, thanks. | Confirming"),
            """
                Manager: We need to streamline the process before the audit.
                Neha: Sorry, could you explain what you mean by 'streamline'?
                Manager: Make it simpler and faster — remove unnecessary steps.
                Neha: Just to check, are you saying that we should stop sending paper forms?
                Manager: Exactly. Everything should be online.
                Neha: I didn't quite catch the last part. When is the audit?
                Manager: On the twentieth.
                Neha: So, if I understand correctly, all forms need to be online before the twentieth?
                Manager: That's right. That's much clearer now, thanks.
            """,
            "Asking for clarification is a skill, not a weakness. Use your own words to check you've understood — this prevents mistakes later.", """
            M|You don't understand a word. You say:|Sorry, could you explain what you mean by 'streamline'?|What?|I don't speak English.|Ask about the specific word.
            M|Which sentence checks your understanding?|Just to check, are you saying that we need to finish today?|OK, yes.|I don't know.|Repeat in your own words.
            M|You missed part of what was said. You say:|I didn't quite catch the last part. Could you repeat it?|Say it again!|Never mind.|Ask politely for repetition.
            F|Could you explain what you ___ by that?|mean|'what you mean by…'
            F|I didn't quite ___ the last part.|catch;hear|'catch' = hear and understand.
            F|So, if I understand ___, the meeting is cancelled?|correctly|'if I understand correctly'.
            X|Can you explain me this word?|Can you explain this word to me?|explain something to someone.
            A|Just to check, are you saying that the deadline has changed?
            T|Make this question clearer and more polite.|What?|Sorry, could you repeat that, please?;Sorry, I didn't catch that. Could you say it again?|Use a full polite question.
            O|Put the conversation in order.|We need to cut costs by ten per cent.;Could you give me an example?;For instance, fewer printed reports.;That's much clearer now, thanks.|Statement, request, example, confirmation.
            Q|Just to check: are you saying I should send the report to the client directly, not to you first? — No, sorry, send it to me first, and I'll forward it.|What should the speaker do with the report?|Send it to the manager first|Send it directly to the client|Not send it|'send it to me first, and I'll forward it'.
            Q|By 'flexible hours', I mean you can start any time between eight and ten, as long as you work eight hours.|What does 'flexible hours' mean here?|Starting between eight and ten and working eight hours|Working only four hours|Working at weekends|'you can start any time between eight and ten'.
            D|Just to check, are you saying that we need to finish by Friday?
            W|Write a short email asking a teacher or manager to clarify an instruction you didn't understand.|Dear Ms Rao, thank you for the instructions for the project. I just wanted to check one thing: when you say the report should be 'brief', do you mean one page or two pages? Thank you, Neha|35
            """),
        A2Situation("phone-checking", "Making sure a phone call is clear", "Spell, repeat and confirm details on the phone",
            listOf("Could you spell that for me, please? | Asking for spelling", "Was that fifteen or fifty? | Checking numbers",
                "Let me read that back to you. | Confirming details", "Sorry, the line isn't very clear. | Explaining a problem",
                "Could you speak a little more slowly? | Asking for slower speech", "I'll send you a message to confirm. | Following up in writing"),
            """
                Caller: Hello, I'd like to book a table for Saturday, please. My name is Venkataraman.
                Receptionist: Could you spell that for me, please?
                Caller: V-E-N-K-A-T-A-R-A-M-A-N.
                Receptionist: Thank you. How many people?
                Caller: Fifteen.
                Receptionist: Was that fifteen or fifty?
                Caller: Fifteen — one, five.
                Receptionist: Let me read that back to you: Mr Venkataraman, fifteen people, Saturday at eight.
                Caller: That's right. Could you send me a message to confirm?
            """,
            "On the phone, mistakes with names and numbers are common. Ask people to spell names, check numbers that sound similar and read the details back at the end.", """
            M|You didn't hear a name clearly. You ask:|Could you spell that for me, please?|What a strange name.|Say it again louder.|Ask for the spelling.
            M|Which question checks a number that sounds similar?|Was that fifteen or fifty?|How many?|Are you sure?|Check '-teen' and '-ty' numbers.
            M|Why should you read details back?|To check that everything is correct|To fill time|To practise reading|Reading back prevents mistakes.
            F|Could you ___ that for me, please?|spell|Ask for letters.
            F|Let me read that ___ to you.|back|'read back' = repeat to check.
            F|Could you speak a little more ___?|slowly|Adverb of slow.
            X|Can you spell me your name?|Can you spell your name for me?|spell something for someone.
            A|Let me read that back to you to make sure it's correct.
            T|Make this request more polite.|Slower!|Could you speak a little more slowly, please?;Sorry, could you slow down a bit?|Use 'Could you…?'.
            O|Put the call in order.|My number is 98450 33271.;Let me read that back: 98450 33271.;That's right.;Thank you. I'll call you tomorrow.|Information, reading back, confirmation, next step.
            Q|Was that B for Bombay or P for Pune? — B for Bombay. My name is Bhatia.|Which letter does the name start with?|B|P|V|'B for Bombay. My name is Bhatia.'
            Q|The line's breaking up. I'll send you the address by message instead, so you have it in writing.|How will the address be sent?|By message|By post|By email only|'I'll send you the address by message'.
            D|Could you spell that for me, please?
            W|Write a short confirmation message after a phone call. Include a name, a date, a time and a number of people.|Hi Mr Venkataraman, thank you for your call. This is to confirm your table booking for 15 people on Saturday 12 March at 8 p.m. Please let us know if anything changes. Spice Garden Restaurant|30
            """),
        A2Situation("formal-complaint-call", "Making a formal complaint", "Explain a serious problem and what you expect",
            listOf("I'd like to make a formal complaint. | Starting", "On the… I experienced… | Describing the facts",
                "This has caused me a great deal of inconvenience. | Explaining the effect", "I'd expect… | Saying what you want",
                "Could you tell me how the complaint will be handled? | Asking about the process", "I'll put this in writing as well. | Following up"),
            """
                Customer: Good afternoon. I'd like to make a formal complaint about my stay at your hotel.
                Manager: I'm sorry to hear that. What happened?
                Customer: On the fifth of March, I was moved to a different room at midnight because of a water leak. My laptop was damaged by the water before anyone told me.
                Manager: I'm very sorry.
                Customer: This has caused me a great deal of inconvenience. I lost two days of work. I'd expect the hotel to pay for the repair of my laptop.
                Manager: I understand. Could you send us the repair bill?
                Customer: Yes. Could you tell me how the complaint will be handled? I'll put it in writing as well.
            """,
            "A formal complaint should include facts (dates, places, what happened), the effect on you and a clear statement of what you expect. Keep a copy of everything.", """
            M|How do you start a formal complaint?|I'd like to make a formal complaint about…|You're terrible!|I'm very angry.|State the purpose clearly.
            M|Which sentence describes the effect?|This has caused me a great deal of inconvenience.|I'm upset.|Hmm.|Explain the impact.
            M|Which sentence says what you want?|I'd expect the hotel to pay for the repair.|Do something.|I don't know what I want.|Be clear about your expectation.
            F|I'd like to ___ a formal complaint.|make|'make a complaint'.
            F|This has caused me a great ___ of inconvenience.|deal|'a great deal of' = a lot of.
            F|I'll put this in ___ as well.|writing|'put in writing'.
            X|I would like to complain for the service.|I would like to complain about the service.|'complain about'.
            A|This has caused me a great deal of inconvenience.
            T|Make this complaint more formal.|You ruined my holiday!|I'm very disappointed, because the problems with the room spoiled our holiday.;I'd like to complain, as our holiday was badly affected by the problems with our room.|Use calm, formal language.
            O|Put the complaint in order.|I'd like to make a formal complaint.;On Monday, my order arrived damaged.;This has caused me a lot of problems.;I'd expect a full refund.|Purpose, facts, effect, expectation.
            Q|All formal complaints are sent to our customer relations department. They'll contact you within five working days, and we aim to solve every complaint within one month.|When will the customer be contacted?|Within five working days|Within one month|Tomorrow|'They'll contact you within five working days'.
            Q|If you're not happy with our response, you can take your complaint to the consumer court. We'll give you the details in our reply.|What can the customer do if she's not happy with the response?|Take the complaint to the consumer court|Call the police|Nothing|'you can take your complaint to the consumer court'.
            D|I'd like to make a formal complaint about my stay.
            W|Write a short formal complaint email. Include the date, what happened, the effect and what you expect.|Dear Manager, I would like to make a formal complaint. On 5 March, water leaked into my hotel room and damaged my laptop. This has caused me a great deal of inconvenience, as I lost two days of work. I would expect the hotel to pay for the repair. Regards, Anil Kumar|45
            """),
        A2Situation("telling-anecdote", "Telling a story to friends", "Tell a short story so people want to listen",
            listOf("You'll never guess what happened to me yesterday. | Starting the story", "So, I was… when suddenly… | Setting the scene",
                "Anyway, to cut a long story short… | Moving the story on", "And then, guess what? | Building suspense",
                "In the end… | Finishing", "I still can't believe it! | Reacting"),
            """
                Kavya: You'll never guess what happened to me yesterday.
                Friends: What?
                Kavya: So, I was waiting for the bus in the rain when suddenly a car stopped next to me. I thought it was going to splash me!
                Friend: Oh no!
                Kavya: But the window opened, and guess what? It was my old English teacher from school. She offered me a lift.
                Friend: That's so nice!
                Kavya: Anyway, to cut a long story short, she's now the principal of a college, and she's offered me a part-time job.
                Friend: No way!
                Kavya: I still can't believe it!
            """,
            "Good stories have a hook ('You'll never guess…'), a clear setting, a surprise and an ending. Use the past continuous for the background and the past simple for what happened.", """
            M|Which is a good way to start a story?|You'll never guess what happened to me yesterday.|I want to say a thing.|Listen to me.|Create interest.
            M|Which sentence sets the scene?|I was waiting for the bus in the rain when a car stopped.|A car.|It was yesterday.|Background + event.
            M|Which phrase helps you finish a long story quickly?|To cut a long story short…|And then and then and then…|I forgot.|'To cut a long story short' moves to the end.
            F|I was waiting for the bus ___ a car stopped.|when|Past continuous + when + past simple.
            F|Anyway, to ___ a long story short, I got the job.|cut|'to cut a long story short'.
            F|I still can't ___ it!|believe|Showing surprise.
            X|While we drove to the airport, our tyre was bursting.|While we were driving to the airport, our tyre burst.|Past continuous for background, past simple for event.
            A|You'll never guess what happened to me on the way to work.
            T|Make the start of this story more exciting.|Yesterday I went to the market.|You'll never guess who I saw at the market yesterday!;Something really strange happened at the market yesterday.|Use a hook.
            O|Put the story in order.|You'll never guess what happened.;I was cooking dinner when the lights went out.;Then I heard a knock at the door.;It was my brother with a surprise cake!|Hook, setting, event, surprise.
            Q|I was so nervous before my driving test that I got into the examiner's car instead of the test car. He just laughed and said, 'Well, at least you're confident!'|What mistake did the speaker make?|She got into the examiner's own car.|She forgot her licence.|She drove into a wall.|'I got into the examiner's car instead of the test car'.
            Q|We were lost for two hours before we finally found a small café. The owner gave us free tea and drew us a map on a napkin.|How did the owner help?|He gave them free tea and drew a map.|He drove them home.|He called a taxi.|'gave us free tea and drew us a map on a napkin'.
            D|I was waiting for the bus when suddenly a car stopped next to me.
            W|Write a short story (4–5 sentences) about something surprising that happened to you. Use 'when suddenly' and 'in the end'.|Last month I was walking in the park when suddenly a small dog ran up to me. It had no owner, so I took it to a vet nearby. The vet found the owner's number on its collar. In the end, the owner was so grateful that she invited me for dinner.|45
            """),
        A2Situation("explaining-process", "Explaining how to do something", "Give clear steps and check understanding",
            listOf("First of all, you need to… | Starting the steps", "Once you've done that, … | Linking steps",
                "Make sure you… | Giving a warning", "The tricky part is… | Highlighting difficulty",
                "Does that make sense so far? | Checking understanding", "If you get stuck, just call me. | Offering help"),
            """
                Rohan: Could you explain how to pay the electricity bill online? I've never done it.
                Anita: Sure. First of all, you need to download the electricity company's app.
                Anita: Once you've done that, log in with your customer number. It's on your paper bill.
                Anita: Then tap 'Pay bill'. The tricky part is choosing the payment method — make sure you choose 'UPI', not 'card', so you don't pay a fee.
                Anita: Does that make sense so far?
                Rohan: Yes, I think so.
                Anita: Finally, you'll get a receipt by email. If you get stuck, just call me.
            """,
            "When explaining a process, give one step at a time with sequence words, warn about difficult parts and check that the other person is following.", """
            M|Which sentence starts an explanation clearly?|First of all, you need to download the app.|Do everything on the app.|It's easy.|Start with the first step.
            M|Which sentence warns about a difficult part?|The tricky part is choosing the right payment method.|It's all simple.|Good luck.|Highlight difficult steps.
            M|Which question checks understanding?|Does that make sense so far?|Are you stupid?|Got it? No? Too bad.|Check gently.
            F|___ of all, open the app.|First|'First of all'.
            F|___ you've done that, enter your password.|Once;When;After|'Once you've done that…'
            F|Make ___ you save the receipt.|sure|'make sure'.
            X|After you will log in, click 'Pay'.|After you log in, click 'Pay'.|No 'will' after 'after' in future time clauses.
            A|Once you've done that, log in with your customer number.
            T|Make this instruction clearer.|Do the form.|First, fill in your name and address on the form.;Start by filling in the form with your personal details.|Give a specific first step.
            O|Put the instructions in order.|First, open the website.;Then click 'Register'.;Next, enter your email and a password.;Finally, check your inbox for a confirmation email.|First, then, next, finally.
            Q|To reset the router, press the small button on the back for ten seconds. Don't press it for less, or it won't work. The lights will flash, and after two minutes the internet should come back.|How long should you press the button?|Ten seconds|Two minutes|Two seconds|'press the small button on the back for ten seconds'.
            Q|When you make the dough, add the water slowly. If you add it all at once, the dough will be too sticky, and you'll have to start again.|Why should you add the water slowly?|So the dough doesn't become too sticky|To save water|To make it cook faster|'If you add it all at once, the dough will be too sticky'.
            D|Once you've done that, log in with your customer number.
            W|Write clear instructions (4 steps) explaining how to make something simple or do a simple task.|First, boil a cup of water and a little milk in a pan. Once it boils, add a spoon of tea leaves and some ginger. Then let it boil for two minutes. Finally, add sugar and pour the tea through a strainer.|35
            """),
        A2Situation("complex-directions", "Giving detailed directions", "Help a visitor find a place with landmarks",
            listOf("It's a bit complicated, so I'll explain carefully. | Preparing the listener", "Go past the temple and keep going until you see… | Using landmarks",
                "Take the second turning on the left, just after the bank. | Giving precise turns", "If you reach the river, you've gone too far. | Warning about mistakes",
                "It should take about ten minutes on foot. | Giving time", "Would you like me to draw you a map? | Offering extra help"),
            """
                Visitor: Excuse me, could you tell me how to get to the old fort?
                Local: Sure. It's a bit complicated, so I'll explain carefully. Go straight along this road, past the temple, and keep going until you see a big yellow school.
                Visitor: OK, a yellow school.
                Local: Take the second turning on the left, just after the bank. Then walk up the hill. The entrance is on the right, opposite a small tea shop.
                Visitor: Got it.
                Local: If you reach the river, you've gone too far. It should take about ten minutes on foot. Would you like me to draw you a map?
            """,
            "Good directions use landmarks (a temple, a yellow school, a bank) rather than street names, and include a warning sign that you've gone too far.", """
            M|Which direction is most helpful?|Take the second turning on the left, just after the bank.|Go left somewhere.|It's that way.|Precise turns and landmarks help.
            M|Which sentence warns about a mistake?|If you reach the river, you've gone too far.|Don't get lost.|Be careful.|Give a clear sign of going too far.
            M|Which sentence offers extra help?|Would you like me to draw you a map?|Ask someone else.|I don't know.|Offer more help.
            F|Keep going ___ you see a big yellow school.|until;till|'until' = up to the time when.
            F|If you reach the river, you've ___ too far.|gone|'go too far'.
            F|It should take about ten minutes ___ foot.|on|'on foot' = walking.
            X|Go straight until you will see a school.|Go straight until you see a school.|No 'will' after 'until'.
            A|If you reach the river, you've gone too far.
            T|Make these directions more helpful.|It's near the market.|Walk to the market, then turn right at the fruit stalls. It's the blue building next to the pharmacy.;Go to the market and take the first left after the bank. It's opposite the pharmacy.|Add landmarks and turns.
            O|Put the directions in order.|Go straight along this road.;Turn left at the big temple.;Walk past the park.;The museum is on your right.|Start, turn, landmark, destination.
            Q|The bus stop is in front of the hospital, but be careful — there are two hospitals on this road. You need the government hospital, the big white one.|Which hospital should the visitor look for?|The big white government hospital|The private hospital|Any hospital|'You need the government hospital, the big white one.'
            Q|It's much easier to take an auto from here. Tell the driver 'Lal Bagh west gate' — everyone knows it. It should cost about eighty rupees.|What does the local suggest?|Taking an auto to the west gate|Walking|Taking the metro|'It's much easier to take an auto from here.'
            D|If you reach the river, you've gone too far.
            W|Write directions from your home to a nearby shop or park using at least two landmarks.|Turn right out of my building and walk past the bakery. At the big banyan tree, turn left. Keep going until you see a blue gate. The park is behind it, opposite the post office.|30
            """),
        A2Situation("making-toast", "Giving a short speech at a celebration", "Thank people, share a memory and end with good wishes",
            listOf("Could I have everyone's attention for a moment? | Getting attention", "I'd like to say a few words about… | Introducing your speech",
                "I'll never forget the time when… | Sharing a memory", "I'd like to thank… for… | Thanking",
                "Please raise your glasses to… | Making a toast", "Wishing you all the happiness in the world. | Ending with good wishes"),
            """
                Rohan: Could I have everyone's attention for a moment? Thank you.
                Rohan: I'd like to say a few words about my parents, who are celebrating thirty years of marriage today.
                Rohan: I'll never forget the time when our car broke down on the way to Goa. Dad tried to fix it for two hours, and Mum just started singing, and soon everyone on the road was singing with her. That's my parents: one works hard, the other makes everyone smile.
                Rohan: I'd like to thank them for everything they've taught us.
                Rohan: Please raise your glasses to Mum and Dad. Wishing you all the happiness in the world!
            """,
            "A short celebration speech has four parts: get attention, say why you're speaking, share one warm memory and end with thanks and good wishes. Keep it short — two minutes is enough.", """
            M|How do you get everyone's attention politely?|Could I have everyone's attention for a moment?|Shut up, everyone!|Hello? Hello? HELLO?|Ask politely.
            M|Which part makes a speech personal?|Sharing a short, warm memory|Reading a long list of facts|Talking about yourself|A memory makes it personal.
            M|How do you end a toast?|Please raise your glasses to the happy couple!|That's all. Bye.|OK, eat now.|End with a toast and good wishes.
            F|Could I have everyone's ___ for a moment?|attention|'have someone's attention'.
            F|I'd like to say a few ___ about my parents.|words|'say a few words'.
            F|Please ___ your glasses to Mum and Dad.|raise|'raise your glass' = make a toast.
            X|I want to thank to my parents for everything.|I want to thank my parents for everything.|'thank someone' (no 'to').
            A|I'll never forget the time when our car broke down on the way to Goa.
            T|Make this into a warm ending for a speech.|OK, that's it.|Please raise your glasses to Asha and Vikram. Wishing you a lifetime of happiness!;Thank you all for coming. Let's raise our glasses to the happy couple!|End with a toast.
            O|Put the speech in order.|Could I have everyone's attention?;I'd like to say a few words about my sister.;I'll never forget how she helped me with my exams.;Please raise your glasses to Meera!|Attention, introduction, memory, toast.
            Q|My grandmother taught me to cook, to be patient and to always laugh at my own mistakes. Today, on her eightieth birthday, I just want to say thank you.|What is the occasion?|Her grandmother's eightieth birthday|A wedding|A retirement party|'on her eightieth birthday'.
            Q|When Ravi joined the company, he couldn't even use the printer. Now he's leaving as our best manager. We'll miss your jokes and your terrible coffee, Ravi!|What will they miss about Ravi?|His jokes and his terrible coffee|His printer skills|His car|'We'll miss your jokes and your terrible coffee'.
            D|I'd like to say a few words about my parents.
            W|Write a short toast (4–5 sentences) for a friend's birthday or a colleague's farewell. Include a memory and good wishes.|Could I have everyone's attention for a moment? I'd like to say a few words about Ravi, who is leaving us today. I'll never forget how he stayed late to help me on my first project. Please raise your glasses to Ravi — good luck in your new job!|40
            """),
        A2Situation("online-meeting-lead", "Leading a short online meeting", "Start, manage and close an online meeting",
            listOf("Can everyone hear me OK? | Checking the connection", "Let's get started. The aim of today's meeting is… | Opening",
                "Could everyone mute their microphones unless they're speaking? | Managing the call", "Let's hear from Priya first. | Giving turns",
                "We're running out of time, so let's move on. | Managing time", "To sum up, … I'll send the notes after the meeting. | Closing"),
            """
                Asha: Hi everyone. Can everyone hear me OK?
                Team: Yes.
                Asha: Great. Let's get started. The aim of today's meeting is to plan the product launch. Could everyone mute their microphones unless they're speaking?
                Asha: Let's hear from Priya first about the marketing plan.
                Priya: Thanks. We'll start the social media campaign two weeks before the launch.
                Asha: Thanks, Priya. We're running out of time, so let's move on to the budget.
                Asha: To sum up: marketing starts on the first, and the budget is approved. I'll send the notes after the meeting.
            """,
            "In online meetings, check the sound, state the aim clearly, give people turns to speak and keep track of time. Always end with a summary and next steps.", """
            M|How should you start an online meeting?|Can everyone hear me OK? Let's get started.|Hello? Anyone? Whatever.|Start talking immediately.|Check sound, then open.
            M|There's a lot of background noise. You say:|Could everyone mute their microphones unless they're speaking?|Be quiet!|Someone is very rude.|Ask politely.
            M|How should you close the meeting?|To sum up… I'll send the notes after the meeting.|Bye!|OK, that's it.|Summarise and mention next steps.
            F|The ___ of today's meeting is to plan the launch.|aim;purpose;goal|'aim' = what you want to achieve.
            F|We're running ___ of time.|out|'run out of time'.
            F|Let's ___ on to the next point.|move|'move on'.
            X|Could everyone to mute their microphones?|Could everyone mute their microphones?|No 'to' after 'could'.
            A|We're running out of time, so let's move on to the budget.
            T|Make this instruction more polite.|Turn on your cameras.|Could everyone turn on their cameras, please?;Would you mind turning your cameras on?|Use 'Could everyone…?' or 'Would you mind…?'.
            O|Put the meeting in order.|Hi everyone, can you all hear me clearly?;Yes, we can.;Great. Today we're discussing the new schedule.;Let's start with Ravi's update.|Check, response, aim, first speaker.
            Q|Sorry, Rahul, you're on mute. … That's better. We can hear you now. Go ahead.|What was the problem?|Rahul was on mute.|Rahul's camera was off.|Rahul was late.|'Rahul, you're on mute'.
            Q|We've got ten minutes left. Let's finish the budget, and we'll discuss the design at Thursday's meeting.|When will they discuss the design?|At Thursday's meeting|Now|Tomorrow morning|'we'll discuss the design at Thursday's meeting'.
            D|The aim of today's meeting is to plan the product launch.
            W|Write a short message to your team after an online meeting: summarise two decisions and the next step.|Hi team, thanks for today's meeting. To sum up: the social media campaign will start on 1 June, and the budget has been approved. Next step: Priya will share the design ideas by Friday. Asha|35
            """),
    )
}
