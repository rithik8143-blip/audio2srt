package com.rithik.englishmastery.core.content.a2

/** A2 real-life situations 51–60: social life. */
internal object A2Situations6 {
    val all = listOf(
        A2Situation("declining", "Accepting and declining invitations", "Say yes warmly or no politely with a reason",
            listOf("I'd love to! What time? | Accepting", "Thanks for asking, but I can't make it. | Declining", "I've already got plans that evening. | Giving a reason",
                "Can I let you know tomorrow? | Not sure yet", "Maybe next time? | Keeping it friendly", "That sounds fun! | Showing interest"),
            """
                Divya: We're going bowling on Friday. Would you like to come?
                Sam: That sounds fun, but I've already got plans that evening. It's my dad's birthday.
                Divya: Oh, no problem. Maybe next time?
                Sam: Definitely. Are you going again soon?
                Divya: Probably next month. I'll tell you.
                Sam: Great, thanks for asking!
            """,
            "A polite 'no' has three parts: thanks ('Thanks for asking'), a reason ('I've already got plans') and something friendly ('Maybe next time?').", """
            M|You want to say no politely. You say:|Thanks for asking, but I can't make it. I'm working on Saturday.|No, I don't want.|I'm busy. Bye.|Thanks + reason.
            M|You're not sure if you can go. You say:|Can I let you know tomorrow?|Maybe, maybe not.|I don't know anything.|let someone know = tell them later.
            M|You accept happily. You say:|I'd love to! What time?|OK fine.|If I have time.|I'd love to! shows you're happy.
            F|Thanks for asking, but I can't ___ it.|make|make it = be able to come.
            F|I've already ___ plans that evening.|got|have got plans.
            F|Maybe ___ time?|next|Maybe next time?
            X|I can't come because I have already plans.|I can't come because I already have plans.;I can't come because I've already got plans.|already goes before the main verb.
            A|Can I let you know tomorrow?
            T|Make the refusal softer.|I can't come.|Thanks for asking, but I can't come.;Sorry, I'd love to, but I can't come.|Add thanks or 'I'd love to, but...'.
            O|Put the conversation in order.|Would you like to come to the cinema tonight?;I'd love to, but I've got an exam tomorrow.;No problem. Maybe at the weekend?;Yes, the weekend is perfect.|Invitation, refusal with reason, new suggestion, accept.
            Q|I'd love to come, but I'll be a bit late. I finish work at seven.|Will the speaker come?|Yes, but late|No|Yes, early|'I'd love to come, but I'll be a bit late.'
            Q|Sorry, I can't make it on Saturday. My cousin is getting married. But I'm free on Sunday.|When is the speaker free?|Sunday|Saturday|Not this weekend|'But I'm free on Sunday.'
            D|Thanks for asking, but I can't make it.
            W|Write a polite reply saying no to a party invitation, with a reason and a friendly ending.|Thanks so much for inviting me, but I can't make it on Saturday. I'm visiting my grandparents. Have a great time, and maybe next time!|20
            """),
        A2Situation("late-apology", "Apologising for being late", "Apologise, explain and make up for it",
            listOf("Sorry I'm late. | Apologising", "The traffic was terrible. | Giving a reason", "I should have left earlier. | Taking responsibility",
                "I hope you didn't wait too long. | Showing care", "It won't happen again. | Promising", "Let me buy you a coffee. | Making up for it"),
            """
                Ravi: Sorry I'm late! The traffic was terrible. I should have left earlier.
                Anu: It's OK. I've only been here for ten minutes.
                Ravi: I hope you didn't wait too long. Let me buy you a coffee.
                Anu: Thanks! That's nice of you.
                Ravi: It won't happen again, I promise.
            """,
            "Apologise first, give a short reason, and take responsibility ('I should have left earlier'). Offering something small is a nice touch.", """
            M|You arrive twenty minutes late. You say:|Sorry I'm late. The bus was very slow.|Late, sorry, bye.|You are early.|Apologise and give a reason.
            M|You want to show it was your fault. You say:|I should have left earlier.|I must leave early yesterday.|Traffic's fault.|should have + past participle = it was a mistake.
            M|Your friend says 'Don't worry about it.' You answer:|Thanks for waiting. Let me buy you a coffee.|OK.|Yes, I don't worry.|Thank them and make up for it.
            F|Sorry I'm ___.|late|Sorry I'm late.
            F|I ___ have called you.|should|should have + past participle.
            F|It won't ___ again.|happen|It won't happen again.
            X|Sorry for late.|Sorry I'm late.;Sorry for being late.|Sorry I'm late / Sorry for being late.
            A|I hope you didn't wait too long.
            T|Use 'should have' to show regret.|I didn't leave early. That was a mistake.|I should have left early.;I should have left earlier.|should have + past participle.
            O|Put the conversation in order.|Sorry I'm late!;Don't worry. What happened?;I missed the bus. I should have left earlier.;It's fine. Let's go in.|Apology, question, reason, reply.
            Q|I'm so sorry. My meeting finished late, and then I couldn't find a taxi.|Why was the speaker late?|The meeting finished late and no taxi.|Bad traffic|She forgot.|'My meeting finished late, and then I couldn't find a taxi.'
            Q|Don't worry. The film hasn't started yet. We've got five minutes.|Has the film started?|No|Yes|Ten minutes ago|'The film hasn't started yet.'
            D|Sorry I'm late. The traffic was terrible.
            W|Write a message to a friend apologising for being late. Give a reason and offer something.|Sorry I'm late! The metro stopped for twenty minutes. I should have left earlier. Let me buy you lunch to say sorry.|20
            """),
        A2Situation("compliments", "Giving and receiving compliments", "Say nice things naturally and accept them",
            listOf("I love your dress! | Complimenting clothes", "You look great today. | General compliment", "This food is delicious. | Complimenting food",
                "You did a great job on the presentation. | Complimenting work", "Thank you, that's very kind. | Accepting", "Where did you get it? | Showing interest"),
            """
                Meena: I love your kurta! The colour is beautiful.
                Asha: Thank you, that's very kind. My sister gave it to me.
                Meena: It really suits you. Where did she get it?
                Asha: From a small shop in Jaipur.
                Meena: And by the way, you did a great job on the presentation yesterday.
                Asha: Thanks! I was so nervous.
            """,
            "Accept compliments simply: 'Thank you, that's very kind.' Don't say 'No, it's ugly!'. Add a small detail or ask a question to continue.", """
            M|Someone says 'Your English is really good!' You answer:|Thank you, that's very kind. I'm still learning.|No, it's very bad.|Yes, I know.|Accept and add something modest.
            M|You like your friend's cooking. You say:|This is delicious! How did you make it?|Food is OK.|Good food you.|Compliment and ask a question.
            M|Your colleague gave a good talk. You say:|You did a great job on the presentation.|Presentation finished.|You talked.|did a great job = did very well.
            F|That colour really ___ you.|suits|suit = look good on someone.
            F|Thank you, that's very ___.|kind;nice|That's very kind.
            F|Where ___ you get it?|did|Where did you get it?
            X|Your dress is very beautiful, where you bought?|Your dress is beautiful. Where did you buy it?;Your dress is beautiful. Where did you get it?|Question: did + subject + verb + it.
            A|You did a great job on the presentation.
            T|Turn it into a compliment with 'I love'.|Your bag is nice.|I love your bag!;I really love your bag!|I love your + thing!
            O|Put the conversation in order.|I love your shoes!;Thanks! They're new.;Where did you get them?;From the mall near my office.|Compliment, thanks, question, answer.
            Q|Thanks! I made it myself. It took me three weekends.|What did the speaker do?|Made it herself|Bought it|Got it as a gift|'I made it myself.'
            Q|Your garden looks amazing! — Thank you. My father does most of the work. He's out here every morning.|Who does most of the garden work?|The father|The speaker|A gardener|'My father does most of the work.'
            D|Thank you, that's very kind.
            W|Write three compliments: one about clothes, one about food and one about work.|I love your shirt! This biryani is delicious. You did a great job on the report.|14
            """),
        A2Situation("congratulations", "Congratulations and sympathy", "Say the right thing for good and bad news",
            listOf("Congratulations on your new job! | Good news", "That's wonderful news! | Reacting to good news", "I'm so happy for you. | Sharing happiness",
                "I'm sorry to hear that. | Bad news", "I'm so sorry for your loss. | When someone dies", "Let me know if I can help. | Offering support"),
            """
                Kiran: Guess what? I passed my driving test!
                Neha: Congratulations! That's wonderful news. I'm so happy for you.
                Kiran: Thanks! But my cousin isn't so lucky. He lost his job last week.
                Neha: Oh, I'm sorry to hear that. How is he?
                Kiran: He's worried, but he's looking for a new one.
                Neha: Tell him I said good luck. Let me know if I can help.
            """,
            "For good news: 'Congratulations!' and 'I'm so happy for you.' For bad news: 'I'm sorry to hear that.' Offer help: 'Let me know if I can help.'", """
            M|Your friend got married. You say:|Congratulations! I'm so happy for you.|Sorry to hear that.|Good luck for your loss.|Congratulations for good news.
            M|Your colleague's grandmother died. You say:|I'm so sorry for your loss.|Congratulations.|That's interesting.|sorry for your loss = when someone dies.
            M|Your friend failed an exam. You say:|I'm sorry to hear that. You'll do better next time.|Ha ha.|Congratulations.|Sympathy + encouragement.
            F|Congratulations ___ your new baby!|on|congratulations on + noun.
            F|I'm sorry to ___ that.|hear|I'm sorry to hear that.
            F|Let me ___ if I can help.|know|Let me know.
            X|Congratulations for your promotion!|Congratulations on your promotion!|congratulations on (not for).
            A|Let me know if I can help.
            T|Respond to the bad news.|My dog is ill.|I'm sorry to hear that.;Oh no, I'm sorry to hear that.|I'm sorry to hear that.
            O|Put the conversation in order.|I got the scholarship!;Congratulations! That's wonderful news.;Thanks! I start in September.;I'm so happy for you.|News, congratulations, detail, reaction.
            Q|I'm sorry to hear about your father. — Thank you. He's out of hospital now, and he's getting better.|How is the father now?|Getting better|Still in hospital|Worse|'he's getting better'.
            Q|We've just bought our first house! — Congratulations! When are you moving in? — Next month.|When are they moving?|Next month|Next week|Today|'Next month.'
            D|Congratulations on your new job!
            W|Write two short messages: one congratulating a friend on a new job and one to a friend who is ill.|Congratulations on your new job! I'm so happy for you. — I'm sorry to hear you're ill. Get well soon, and let me know if I can help.|22
            """),
        A2Situation("wedding-smalltalk", "Small talk at a wedding or party", "Start conversations with people you don't know",
            listOf("How do you know the bride and groom? | Starting", "I'm a friend of the groom from college. | Explaining your connection",
                "Have you come far? | Asking about travel", "The food is amazing, isn't it? | Commenting", "It was nice talking to you. | Ending",
                "I'm Rahul, by the way. | Giving your name"),
            """
                Rahul: Hi. How do you know the bride and groom?
                Woman: I work with Priya, the bride. And you?
                Rahul: I'm a friend of Arjun's from college. I'm Rahul, by the way.
                Woman: Nice to meet you. I'm Sana. Have you come far?
                Rahul: From Bengaluru. I came this morning.
                Sana: The decorations are beautiful, aren't they?
                Rahul: Yes, and the food is amazing. Well, it was nice talking to you!
            """,
            "At events, the easiest question is 'How do you know the bride/host?'. Comment on something you share (food, music, decorations), and end politely.", """
            M|You want to start a conversation at a wedding. You ask:|How do you know the bride and groom?|Who are you?|Why are you here?|A natural, friendly opener.
            M|You want to end the conversation politely. You say:|It was nice talking to you.|Bye, I go.|Finish talk.|A polite ending.
            M|Someone asks how you know the host. You say:|We work together.|I know her very much.|Long time.|Explain the connection.
            F|I'm a friend of the groom ___ college.|from|a friend from college.
            F|I'm Rahul, by the ___.|way|by the way = introducing new information.
            F|The music is great, ___ it?|isn't|Question tag.
            X|From where you have come?|Where have you come from?;Have you come far?|Question order.
            A|How do you know the bride and groom?
            T|Add a question tag.|The food is delicious.|The food is delicious, isn't it?|be + not + it?
            O|Put the conversation in order.|How do you know the host?;We went to school together. And you?;I'm her neighbour.;Oh, nice!|Question, answer + question back, answer, reaction.
            Q|I'm the groom's cousin. I came from Dubai yesterday, just for the wedding.|Where did the speaker come from?|Dubai|Delhi|London|'I came from Dubai yesterday'.
            Q|I don't really know anyone here. My husband works with the bride's father.|How is she connected to the wedding?|Her husband works with the bride's father.|She is the bride's friend.|She is the groom's cousin.|'My husband works with the bride's father.'
            D|It was nice talking to you.
            W|Write a short conversation (4 lines) between two guests meeting at a party.|How do you know the host? — We work together. And you? — We're neighbours. I'm Ravi, by the way. — Nice to meet you, Ravi.|20
            """),
        A2Situation("weekend-plans", "Talking about weekend plans", "Ask about and share plans, and make suggestions",
            listOf("What are you doing this weekend? | Asking", "I'm going to visit my aunt. | Sharing a plan", "Nothing special. | No plans",
                "Why don't we go for a hike? | Suggesting", "That's a great idea. | Agreeing", "I might go to the cinema. | A possible plan"),
            """
                Arjun: What are you doing this weekend?
                Sara: Nothing special. I might go to the cinema. What about you?
                Arjun: I'm going to visit my aunt on Saturday. But I'm free on Sunday.
                Sara: Why don't we go for a hike on Sunday morning?
                Arjun: That's a great idea. Where?
                Sara: Ananthagiri Hills. Let's leave at six.
            """,
            "Use the present continuous or 'going to' for fixed plans, and 'might' for things you aren't sure about.", """
            M|You aren't sure about your plan. You say:|I might go shopping.|I am go shopping maybe.|Maybe going shopping I will.|might + verb = possible.
            M|You have no plans. You say:|Nothing special. What about you?|No.|I don't have weekend.|Answer and ask back.
            M|You want to suggest an activity. You say:|Why don't we go for a picnic?|We picnic go.|Picnic must.|Why don't we...?
            F|What are you ___ this weekend?|doing|present continuous for plans.
            F|I'm ___ to visit my aunt.|going|going to + verb.
            F|I ___ go to the beach if it's sunny.|might;will;may|might = possible.
            X|What you are doing on Sunday?|What are you doing on Sunday?|Question: are + you.
            A|What are you doing this weekend?
            T|Use 'might' to show you're not sure.|I will go to the party.|I might go to the party.|might + base verb.
            O|Put the conversation in order.|Any plans for the weekend?;Not really. You?;I'm going to the beach. Want to come?;Sure, sounds great!|Question, answer + question, plan + invitation, accept.
            Q|I'm working on Saturday, but on Sunday I'm meeting some old school friends for lunch.|What is the speaker doing on Sunday?|Meeting old friends for lunch|Working|Going to the beach|'on Sunday I'm meeting some old school friends for lunch'.
            Q|I don't know yet. It depends on the weather. If it rains, I'll just stay at home.|What will the speaker do if it rains?|Stay at home|Go out|Go to the cinema|'If it rains, I'll just stay at home.'
            D|Are you doing anything special on Sunday?
            W|Write three sentences about your plans for next weekend: one fixed plan and one 'might' plan.|On Saturday I'm going to visit my grandparents. On Sunday I might go to the cinema with my friends. I'm also going to clean my room.|20
            """),
        A2Situation("friend-advice", "Asking a friend for advice", "Explain a problem and ask for and give advice",
            listOf("Can I ask your advice about something? | Starting", "I don't know what to do. | Explaining", "What would you do? | Asking for an opinion",
                "If I were you, I'd talk to him. | Giving advice", "Have you thought about...? | Suggesting", "That's a good point. | Accepting advice"),
            """
                Neha: Can I ask your advice about something?
                Kavya: Of course. What's up?
                Neha: I've got two job offers: one pays more, but the other is closer to home. I don't know what to do.
                Kavya: What would make you happier every day?
                Neha: Probably less travelling.
                Kavya: Then if I were you, I'd take the closer one. Have you thought about the time you'd save?
                Neha: That's a good point. Thanks!
            """,
            "Ask 'What would you do?' to get an opinion. Give advice with 'If I were you, I'd...' or 'Have you thought about...?'", """
            M|You need help with a decision. You ask:|Can I ask your advice about something?|Help me now.|Advice you.|A polite opener.
            M|You want your friend's opinion. You ask:|What would you do?|What you do?|You know?|What would you do?
            M|You give advice. You say:|If I were you, I'd talk to your manager.|If I am you, I talk manager.|Talk manager.|If I were you, I'd + verb.
            F|If I ___ you, I'd buy the cheaper one.|were|If I were you...
            F|Have you thought ___ asking your teacher?|about|thought about + -ing.
            F|That's a good ___.|point;idea|That's a good point.
            X|If I am you, I will call her.|If I were you, I'd call her.;If I were you, I would call her.|If I were you, I'd...
            A|What would you do in my situation?
            T|Give advice with 'If I were you'.|You should see a doctor.|If I were you, I'd see a doctor.;If I were you, I would see a doctor.|If I were you, I'd + verb.
            O|Put the conversation in order.|Can I ask your advice?;Sure. What's wrong?;My landlord wants more rent.;If I were you, I'd look for another flat.|Opener, question, problem, advice.
            Q|If I were you, I wouldn't buy a new phone now. Wait for the sale next month.|What is the advice?|Wait for next month's sale|Buy a phone now|Never buy a phone|'Wait for the sale next month.'
            Q|Have you thought about talking to him directly? Maybe he doesn't know you're upset.|What does the friend suggest?|Talking to him directly|Ignoring him|Writing a letter|'talking to him directly'.
            D|If I were you, I'd talk to him.
            W|Your friend can't decide between two courses. Write two pieces of advice.|If I were you, I'd choose the course that you enjoy more. Have you thought about which one will help your career?|18
            """),
        A2Situation("birthday-dinner", "A birthday dinner at a restaurant", "Book, order for a group and celebrate",
            listOf("We'd like a table for eight, please. | Booking for a group", "It's my friend's birthday. | Explaining the occasion",
                "Could you bring the cake out after dinner? | A special request", "Shall we order some starters to share? | Ordering for a group",
                "Let's split the bill. | Paying together", "Happy birthday! | Celebrating"),
            """
                Rahul: Hi, we'd like a table for eight, please. It's my friend's birthday.
                Waiter: Lovely! Follow me, please.
                Rahul: We brought a cake. Could you bring it out after dinner, with candles?
                Waiter: Of course.
                Rahul: Shall we order some starters to share?
                Friends: Yes!
                ...
                Rahul: Let's split the bill, but nobody pays for Kiran. It's her birthday!
            """,
            "For groups, book ahead and say the occasion; many restaurants help with cakes. 'Let's split the bill' = everyone pays a share.", """
            M|You want to tell the restaurant it's a special day. You say:|It's my friend's birthday. Could you bring the cake out after dinner?|Birthday cake.|Cake now.|Explain and make a polite request.
            M|You want everyone to pay a share. You say:|Let's split the bill.|You pay, I pay.|Bill cut.|split the bill = share it.
            M|You suggest sharing food. You say:|Shall we order some starters to share?|Starters all eat?|Order many.|Shall we...?
            F|We'd like a table ___ six, please.|for|a table for + number.
            F|Could you ___ the cake out after dinner?|bring|bring out = carry to the table.
            F|Let's ___ the bill.|split;share|split the bill.
            X|Let's divide the bill in equal.|Let's split the bill.;Let's split the bill equally.;Let's share the bill equally.|split the bill (equally).
            A|Shall we order some starters to share?
            T|Make it a suggestion with 'Shall we'.|Let's order dessert.|Shall we order dessert?|Shall we + verb?
            O|Put the conversation in order.|A table for five, please.;Do you have a reservation?;Yes, under the name Rao.;This way, please.|Request, question, answer, response.
            Q|For groups of more than eight, we add a ten per cent service charge to the bill.|When is there a service charge?|For groups of more than eight|Every time|On birthdays|'For groups of more than eight'.
            Q|The birthday person gets a free dessert. Just tell the waiter.|What does the birthday person get?|A free dessert|A free meal|A discount|'The birthday person gets a free dessert.'
            D|We'd like a table for eight, please.
            W|Write a message to a restaurant to book a birthday dinner: number of people, date, time and a special request.|Hello, I'd like to book a table for eight on Saturday at 8 pm. It's my friend's birthday. Could you bring our cake out after dinner? Thank you.|25
            """),
        A2Situation("family-call", "A phone call with family abroad", "Catch up on news and handle a bad line",
            listOf("It's so good to hear your voice! | Greeting", "How's everything there? | Asking for news", "Sorry, the line is bad. Can you hear me? | A bad connection",
                "You're breaking up. | When the sound cuts", "I'll call you back. | Ending a bad call", "Give my love to everyone. | Ending warmly"),
            """
                Anita: Hello, Mum! It's so good to hear your voice!
                Mum: Hello, beta! How's everything in Canada?
                Anita: Good! It's very cold, though. Minus ten today.
                Mum: Minus ten? Are you... warm... enough?
                Anita: Sorry, Mum, you're breaking up. Can you hear me?
                Mum: Now I can. The line is bad.
                Anita: Let me call you back on video. Give my love to everyone!
            """,
            "When the line is bad, say 'You're breaking up' or 'Sorry, can you say that again?' Then offer: 'I'll call you back.'", """
            M|The sound keeps cutting. You say:|Sorry, you're breaking up. I'll call you back.|What, what, what?|Your phone is bad.|Explain and offer to call back.
            M|You want to hear news. You ask:|How's everything there?|Everything what?|Tell all.|A friendly question.
            M|You end the call warmly. You say:|Give my love to everyone.|Bye bye now.|OK, finish.|A warm ending.
            F|It's so good to ___ your voice!|hear|hear someone's voice.
            F|The ___ is very bad today.|line;connection|a bad line/connection.
            F|I'll call you ___ in five minutes.|back|call back = phone again.
            X|I cannot listen you.|I can't hear you.;I cannot hear you.|hear = receive sound.
            A|Sorry, the line is bad. Can you hear me?
            T|Ask the person to repeat politely.|What?|Sorry, can you say that again?;Sorry, could you say that again?|Polite repetition request.
            O|Put the call in order.|Hi Dad! How are you?;I'm fine. How's the new job?;It's great, but busy.;Good! Don't work too hard.|Greeting, reply + question, answer, advice.
            Q|We miss you! Your sister's wedding is in December. Can you come home for it?|What is in December?|The sister's wedding|A holiday|A birthday|'Your sister's wedding is in December.'
            Q|It's three in the morning here! Can we talk tomorrow evening, your time?|Why does the speaker want to talk later?|It's very late at night there.|She's busy.|The line is bad.|'It's three in the morning here!'
            D|You're breaking up. I'll call you back.
            W|Write a short message to a family member abroad: share one piece of news and ask about theirs.|Hi Uncle! I passed my exams with good marks. How's everything in London? Is it cold? Give my love to everyone.|20
            """),
        A2Situation("online-meeting", "Joining an online meeting", "Deal with sound, video and turn-taking",
            listOf("Can everyone hear me? | Checking sound", "You're on mute. | Telling someone", "Sorry, my internet is slow. | Explaining a problem",
                "Could you share your screen? | Asking", "Sorry, go ahead. | When two people speak", "I have to leave a bit early. | Leaving"),
            """
                Manager: Good morning, everyone. Can everyone hear me?
                Ravi: Yes, loud and clear.
                Manager: Priya, I think you're on mute.
                Priya: Sorry! Can you hear me now?
                Manager: Yes. Could you share your screen and show us the report?
                Priya: Sure... Can you see it?
                Ravi: Sorry, my internet is slow. I'll turn off my camera.
            """,
            "Online meetings need special phrases: 'You're on mute', 'Can you see my screen?', 'Sorry, go ahead' when two people speak at once.", """
            M|Your colleague is talking but nobody hears. You say:|I think you're on mute.|Speak louder!|We can't see you.|on mute = microphone off.
            M|You and a colleague start speaking at the same time. You say:|Sorry, go ahead.|Stop, I talk first.|Wait me.|Let them speak first.
            M|You want to show a document. You ask:|Can you see my screen?|Screen is?|You look?|Check if they can see.
            F|Could you ___ your screen?|share|share your screen.
            F|Sorry, my internet is ___.|slow|slow internet.
            F|I have to leave a bit ___ today.|early|leave early.
            X|You are in mute.|You're on mute.;You are on mute.|on mute.
            A|Can everyone hear me?
            T|Make it a polite request.|Turn on your camera.|Could you turn on your camera?;Could you turn on your camera, please?|Could you...?
            O|Put the conversation in order.|Can everyone hear me?;Yes, we can.;Great. Let me share my screen.;We can see it.|Check, reply, action, confirmation.
            Q|Sorry, I need to leave at eleven for a doctor's appointment. Can someone send me the notes?|Why is the speaker leaving early?|A doctor's appointment|Another meeting|Bad internet|'for a doctor's appointment'.
            Q|Your video has frozen. Try turning it off and on again.|What is the problem?|The video has frozen.|The sound is off.|The screen is black.|'Your video has frozen.'
            D|Sorry, you're on mute.
            W|Write a short chat message for an online meeting: say your internet is slow and you'll turn off your camera.|Sorry, my internet is slow today, so I'll turn off my camera. I can still hear everyone.|15
            """),
    )
}
