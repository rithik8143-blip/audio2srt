package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B1 real-life situations 61–70: friends, family and social life. */
internal object B1Situations7 {
    val all = listOf(
        A2Situation("misunderstanding", "Clearing up a misunderstanding", "Explain what you meant and repair a friendship",
            listOf("I think there's been a misunderstanding. | Opening the topic", "That's not what I meant. | Correcting an impression",
                "What I was trying to say was… | Explaining", "I can see why it sounded that way. | Showing understanding",
                "I'm sorry if I upset you. | Apologising for the effect", "Can we start again? | Moving forward"),
            """
                Riya: Hey, can we talk? I think there's been a misunderstanding.
                Sneha: About what you said at lunch? You said my new job wasn't a real job.
                Riya: That's not what I meant at all. What I was trying to say was that you work so hard, it's more than a job — you love it.
                Sneha: Oh. It sounded like you were criticising me.
                Riya: I can see why it sounded that way. I said it badly. I'm sorry if I upset you.
                Sneha: Thanks for explaining. I was a bit sensitive because everyone keeps asking about my salary.
                Riya: Can we start again? Tell me all about the job.
            """,
            "When a friend misunderstands you, don't just defend yourself. Accept that your words sounded wrong, explain what you meant and apologise for how they felt.", """
            M|How could you start talking about a misunderstanding?|I think there's been a misunderstanding.|You're wrong about me.|Why are you angry for no reason?|Open the topic calmly.
            M|Which sentence shows you understand their feelings?|I can see why it sounded that way.|You're too sensitive.|That's your problem.|Accept how it sounded.
            M|Which sentence explains what you meant?|What I was trying to say was that I admire your work.|I didn't say anything.|Forget it.|Explain your real meaning.
            F|That's not what I ___.|meant|'mean' → meant.
            F|What I was trying to ___ was that I was worried.|say|'What I was trying to say was…'
            F|I'm sorry ___ I upset you.|if|'I'm sorry if…'
            X|That is not what I was meaning.|That is not what I meant.|'mean' is not usually used in the continuous here.
            A|I can see why it sounded that way, and I'm sorry if I upset you.
            T|Make this response less defensive.|I never said that! You're imagining things.|I didn't mean it like that. What I was trying to say was that I was worried about you.;I think you misunderstood me. Can I explain what I meant?|Explain instead of blaming.
            O|Put the conversation in order.|Can we talk about yesterday?;Sure. I was a bit hurt by what you said.;That's not what I meant. I'm sorry.;OK. Thanks for explaining.|Opening, feeling, apology, acceptance.
            Q|I thought you weren't coming to my party because you didn't reply. — Oh no! I replied on the group chat, not to you directly. I'm sorry, I should have messaged you.|Why did the friend think she wasn't coming?|She replied in the group chat, not directly.|She didn't want to come.|She forgot the date.|'I replied on the group chat, not to you directly.'
            Q|When I said the food was interesting, I meant it was unusual, in a good way. I really enjoyed it!|What did the speaker mean by 'interesting'?|Unusual in a good way|Bad|Too spicy|'I meant it was unusual, in a good way.'
            D|That's not what I meant at all.
            W|Write a short message to a friend to clear up a misunderstanding. Explain what you meant and apologise.|Hi Sneha, I think there was a misunderstanding at lunch. When I talked about your job, I didn't mean that it wasn't a real job. I meant that you love it so much. I'm sorry if I upset you. Can we meet this weekend?|40
            """),
        A2Situation("sincere-apology", "Making a sincere apology", "Take responsibility and offer to put things right",
            listOf("I owe you an apology. | Starting", "I shouldn't have said that. | Taking responsibility",
                "There's no excuse for it. | Not making excuses", "I can understand why you're upset. | Recognising feelings",
                "What can I do to make it up to you? | Offering to put it right", "It won't happen again. | Promising"),
            """
                Arjun: Meera, I owe you an apology.
                Meera: For what?
                Arjun: For forgetting your birthday dinner. I knew how important it was, and I didn't come. There's no excuse for it.
                Meera: I waited for an hour.
                Arjun: I know. I can understand why you're upset. I shouldn't have made other plans without checking.
                Meera: It really hurt.
                Arjun: I'm truly sorry. What can I do to make it up to you?
                Meera: Well… you could take me to that new restaurant.
                Arjun: Deal. And it won't happen again.
            """,
            "A real apology has four parts: say sorry, take responsibility without excuses, recognise the other person's feelings and offer to make it right.", """
            M|Which is a sincere apology?|I'm really sorry. I shouldn't have said that.|Sorry, but you started it.|Sorry if you think I was wrong.|Take responsibility.
            M|Which sentence avoids excuses?|There's no excuse for it.|It wasn't really my fault.|I was very busy, so…|Don't blame others.
            M|Which sentence offers to put things right?|What can I do to make it up to you?|Let's forget it.|You'll get over it.|'make it up to someone' = do something good after a mistake.
            F|I ___ you an apology.|owe|'owe someone an apology'.
            F|I shouldn't ___ said that.|have|should/shouldn't have + past participle.
            F|What can I do to make it ___ to you?|up|'make it up to someone'.
            X|I shouldn't said that to you.|I shouldn't have said that to you.|shouldn't have + past participle.
            A|I shouldn't have made other plans without checking with you.
            T|Make this apology more sincere.|Sorry, but I was busy.|I'm really sorry. I should have called you. There's no excuse.;I'm sorry I didn't come. I should have told you earlier.|Remove the excuse and take responsibility.
            O|Put the apology in order.|I owe you an apology.;I shouldn't have shouted at you yesterday.;I can understand why you were upset.;It won't happen again.|Apology, responsibility, feelings, promise.
            Q|I'm sorry I broke your camera. I've already checked repair shops, and I'll pay for the repair. If it can't be fixed, I'll buy you a new one.|What does the speaker offer?|To pay for the repair or buy a new camera|To borrow it again|Nothing|'I'll pay for the repair… I'll buy you a new one.'
            Q|Thank you for apologising. I know it wasn't easy. Let's forget about it — I've missed you.|How does the friend respond to the apology?|She accepts it.|She refuses it.|She asks for money.|'Thank you for apologising… Let's forget about it'.
            D|I shouldn't have said that, and I'm really sorry.
            W|Write a short apology message to a friend after you forgot an important event. Take responsibility and offer to make it up.|Dear Meera, I'm really sorry I missed your birthday dinner. I shouldn't have made other plans without checking. There's no excuse. I know how much it hurt you. Can I take you out for dinner this weekend to make it up to you? Arjun|40
            """),
        A2Situation("condolences", "Offering condolences", "Show sympathy to someone who has lost a family member",
            listOf("I was so sorry to hear about your father. | Expressing sympathy", "He was a wonderful man. | Saying something kind",
                "I'll always remember how… | Sharing a memory", "If there's anything I can do, please let me know. | Offering help",
                "Take all the time you need. | Being supportive", "You're in my thoughts. | Ending warmly"),
            """
                Priya: Ravi, I was so sorry to hear about your father.
                Ravi: Thank you. It was very sudden.
                Priya: He was a wonderful man. I'll always remember how he helped me with my maths when we were children.
                Ravi: He loved teaching. He'd be happy you remember that.
                Priya: If there's anything I can do, please let me know. I could bring some food for the family this week.
                Ravi: That's very kind of you.
                Priya: Take all the time you need. You're in my thoughts.
            """,
            "When someone has lost a loved one, simple words are best. Say you're sorry, share a kind memory if you have one and offer specific help. Don't say you know exactly how they feel.", """
            M|Which is the most appropriate thing to say?|I was so sorry to hear about your mother.|At least she was old.|I know exactly how you feel.|Keep it simple and sincere.
            M|Which sentence offers specific help?|I could bring some food for your family this week.|Call me sometime.|Life goes on.|Specific offers are easier to accept.
            M|Which sentence shares a kind memory?|I'll always remember how kind he was to everyone.|He was old.|I didn't know him well.|A kind memory comforts people.
            F|I was so sorry to ___ about your father.|hear|'sorry to hear about…'
            F|If there's anything I can do, please ___ me know.|let|'let me know'.
            F|You're in my ___.|thoughts|'You're in my thoughts.'
            X|I am so sorry for hear about your loss.|I am so sorry to hear about your loss.|'sorry to + verb'.
            A|If there's anything I can do, please let me know.
            T|Make this more sensitive.|Don't be sad, everyone dies.|I'm so sorry for your loss. I'm here if you need anything.;I was so sorry to hear about your grandmother.|Show sympathy, don't minimise their feelings.
            O|Put the conversation in order.|I was so sorry to hear about your grandfather.;Thank you. We'll miss him a lot.;He was always so kind to me.;He really liked you.|Sympathy, response, memory, reply.
            Q|Thank you for coming. Many of his old students have visited this week. It means a lot to the family to hear how much he helped them.|What means a lot to the family?|Hearing how much he helped his students|The flowers|The food|'It means a lot to the family to hear how much he helped them.'
            Q|I didn't know what to say, so I just sat with her for an hour. Later she told me that was the most helpful thing anyone did.|What did the friend find most helpful?|Someone just sitting with her|Long speeches|Gifts|'I just sat with her… that was the most helpful thing'.
            D|I was so sorry to hear about your father.
            W|Write a short sympathy message to a friend whose grandmother has died. Share a kind memory and offer help.|Dear Ravi, I was so sorry to hear about your grandmother. I'll always remember her delicious sweets and how kindly she welcomed us. If there's anything I can do for you or your family, please let me know. You're in my thoughts. Priya|40
            """),
        A2Situation("refusing-favour", "Saying no to a favour", "Refuse politely without damaging the relationship",
            listOf("I'd really like to help, but… | Softening a refusal", "I'm afraid I can't this weekend because… | Giving a reason",
                "I hope you understand. | Asking for understanding", "Maybe I could help in another way? | Offering an alternative",
                "Have you asked…? | Suggesting someone else", "Let me know how it goes. | Ending kindly"),
            """
                Kiran: Hi! Could you help me move house on Saturday? I need someone with a car.
                Anil: I'd really like to help, but I'm afraid I can't this weekend. I'm working on Saturday, and my car is being repaired.
                Kiran: Oh, that's a shame.
                Anil: I'm sorry. Maybe I could help in another way? I could come on Sunday evening to help you unpack.
                Kiran: That would be great, actually.
                Anil: And have you asked Rohan? He has a big car.
                Kiran: Good idea. I'll call him.
                Anil: Let me know how it goes!
            """,
            "Saying no is easier with three steps: show you'd like to help, give a short honest reason and offer an alternative if you can.", """
            M|Which refusal is the most polite?|I'd really like to help, but I'm afraid I can't this weekend.|No.|Why always me?|Soften the refusal.
            M|Which sentence offers an alternative?|Maybe I could help on Sunday instead?|Ask someone else.|Good luck.|Offer another way to help.
            M|Which sentence suggests someone else?|Have you asked Rohan? He has a big car.|Not my problem.|Nobody can help.|Point them to other help.
            F|I'd really like to help, ___ I can't.|but|Contrast.
            F|I'm ___ I can't this weekend.|afraid;sorry|'I'm afraid…' softens bad news.
            F|Maybe I could help in another ___?|way|'in another way'.
            X|I'm afraid I can't to help you.|I'm afraid I can't help you.|No 'to' after 'can't'.
            A|I'd really like to help, but I'm afraid I'm busy on Saturday.
            T|Make this refusal kinder.|I can't. Ask someone else.|I'm sorry, I can't on Saturday. Have you asked Meena?;I'd love to help, but I'm busy that day. Maybe Rohan could help?|Soften it and suggest someone.
            O|Put the conversation in order.|Could you lend me your car?;I'm sorry, I need it this weekend.;Oh, no problem.;Maybe you could borrow Sara's?|Request, refusal, acceptance, suggestion.
            Q|I'm sorry, I can't lend you money right now. I've just paid for my sister's wedding. But I can help you look for a cheaper laptop online.|What does the speaker offer instead of money?|Help finding a cheaper laptop|A smaller amount of money|Her old laptop|'I can help you look for a cheaper laptop online.'
            Q|I'd love to look after your dog, but my flat doesn't allow pets. My parents have a garden, though. Shall I ask them?|Why can't the speaker look after the dog?|Her flat doesn't allow pets.|She doesn't like dogs.|She's going away.|'my flat doesn't allow pets'.
            D|I'd really like to help, but I'm afraid I can't this weekend.
            W|Write a short, kind message refusing a friend's request. Give a reason and offer an alternative.|Hi Kiran, I'd really like to help you move on Saturday, but I'm afraid I'm working all day. I could come on Sunday evening to help you unpack, if that's useful. Have you asked Rohan? He has a big car. Good luck! Anil|40
            """),
        A2Situation("big-favour", "Asking for a big favour", "Ask politely and make it easy to say no",
            listOf("I hope you don't mind me asking, but… | Starting gently", "I was wondering if you could possibly… | Making the request",
                "It would really help me because… | Explaining why", "Please don't worry if you can't. | Making it easy to refuse",
                "I'd be happy to return the favour. | Offering something back", "Thank you so much — I really appreciate it. | Thanking"),
            """
                Sara: I hope you don't mind me asking, but I was wondering if you could possibly look after my cat for a week.
                Neha: When?
                Sara: From the tenth. I have to go to Chennai for my grandmother's operation. It would really help me, because the pet hotel is full.
                Neha: I see. What would I need to do?
                Sara: Just feed her twice a day and clean her box. Please don't worry if you can't.
                Neha: No, it's fine. I'm happy to help.
                Sara: Thank you so much — I really appreciate it. I'd be happy to return the favour any time.
            """,
            "For a big favour, start gently, explain why it matters, describe exactly what is involved and make it easy for the person to say no.", """
            M|Which is the best way to start asking for a big favour?|I hope you don't mind me asking, but…|You have to help me.|Do me a favour now.|Start gently.
            M|Which sentence makes it easy to refuse?|Please don't worry if you can't.|You can't say no.|Everyone else said no.|Give them a way out.
            M|Which sentence offers something back?|I'd be happy to return the favour.|You owe me anyway.|That's what friends are for.|Offer to help them in future.
            F|I was wondering if you could ___ look after my cat.|possibly|Makes a request extra polite.
            F|It would really ___ me because the hotel is full.|help|Explain why.
            F|I'd be happy to ___ the favour.|return|'return the favour'.
            X|I was wondering if you can help me.|I was wondering if you could help me.|Use 'could' after 'I was wondering if'.
            A|I hope you don't mind me asking, but could you possibly help me move?
            T|Make this request much more polite.|Look after my kids on Saturday.|I was wondering if you could possibly look after the children on Saturday.;I hope you don't mind me asking, but could you look after the kids on Saturday?|Use 'I was wondering if you could possibly…'.
            O|Put the conversation in order.|I hope you don't mind me asking, but could you help me with something?;Sure, what is it?;Could you check my CV before Friday?;Of course. Send it to me.|Opening, response, request, agreement.
            Q|I can drive you to the airport, but only if your flight is after ten. I have an important meeting at eight.|What is the condition?|The flight must be after ten.|She must pay for petrol.|She must take a bus back.|'only if your flight is after ten'.
            Q|Thank you so much for lending us your flat for the wedding guests. We've left some sweets and flowers to say thank you.|What did they leave to say thank you?|Sweets and flowers|Money|A letter only|'We've left some sweets and flowers'.
            D|I was wondering if you could possibly look after my cat.
            W|Write a polite message asking a friend for a big favour. Explain why, say what is involved and make it easy to say no.|Hi Neha, I hope you don't mind me asking, but could you possibly look after my cat from the 10th to the 17th? I have to visit my grandmother in hospital. You'd just need to feed her twice a day. Please don't worry if you can't. Sara|40
            """),
        A2Situation("train-smalltalk", "Talking to a stranger on a long journey", "Start, continue and end a friendly conversation",
            listOf("Excuse me, is this seat free? | Starting", "Are you going all the way to Delhi? | Opening question",
                "Is it your first time travelling on this route? | Keeping it going", "Oh, really? What's that like? | Showing interest",
                "I'll let you rest now. | Ending politely", "It was nice talking to you. Have a good trip! | Saying goodbye"),
            """
                Passenger 1: Excuse me, is this seat free?
                Passenger 2: Yes, please sit down.
                Passenger 1: Thank you. Are you going all the way to Delhi?
                Passenger 2: Yes, I'm visiting my daughter. She's just had a baby.
                Passenger 1: Congratulations! Your first grandchild?
                Passenger 2: Yes! Are you travelling for work?
                Passenger 1: For an interview, actually. I'm a bit nervous.
                Passenger 2: Oh, really? What's the job?
                Passenger 1: A teaching position at a university. … Well, I'll let you rest now. It was nice talking to you.
            """,
            "Small talk with strangers works best with light topics: the journey, the weather, where they're going. Show interest, share a little about yourself and notice when the other person wants to stop.", """
            M|Which is a good opening question on a train?|Are you going all the way to Delhi?|How much money do you earn?|Are you married?|Start with a light question.
            M|Which response shows interest?|Oh, really? What's that like?|OK.|I see.|Ask a follow-up question.
            M|You want to end the conversation politely. You say:|I'll let you rest now. It was nice talking to you.|Stop talking, please.|I'm bored.|End kindly.
            F|Excuse me, is anyone sitting here, or is this seat ___?|free|'free' = not taken.
            F|Are you going all the way ___ Delhi?|to|'go to a place'.
            F|It was nice ___ to you.|talking|'nice talking to you'.
            X|Is it your first time to travel here?|Is it your first time travelling here?|'first time + -ing'.
            A|Is it your first time travelling on this route?
            T|Turn this into a friendly question.|Where you go?|Where are you going?;Are you travelling far?|Use a correct, friendly question.
            O|Put the conversation in order.|Is this seat free?;Yes, go ahead.;Thanks. Are you going to Mumbai?;Yes, I live there.|Question, answer, thanks + question, answer.
            Q|I've been taking this train every month for twenty years. The scenery near the Western Ghats is the best part — make sure you're awake at six to see it!|Why should the passenger be awake at six?|To see the scenery near the Western Ghats|To get breakfast|To change trains|'make sure you're awake at six to see it'.
            Q|I'm a doctor, actually. I'm going to a conference. But please don't tell me about your health problems — I'm on holiday!|What does the doctor ask?|Not to talk about health problems|For help with her bag|To change seats|'please don't tell me about your health problems'.
            D|Is it your first time travelling on this route?
            W|Write a short dialogue (4 lines) between two strangers starting a conversation on a train.|A: Excuse me, is this seat free? B: Yes, please sit down. A: Thanks. Are you going all the way to Chennai? B: Yes, I'm visiting my family for the festival.|25
            """),
        A2Situation("introducing-people", "Introducing people to each other", "Connect two people and help them start talking",
            listOf("Have you two met? | Checking", "Let me introduce you. This is… | Introducing", "Priya works in design, and so do you! | Finding something in common",
                "I think you'd get on really well. | Encouraging", "Priya, this is my old friend from college. | Explaining the connection", "I'll leave you two to chat. | Leaving them"),
            """
                Arjun: Priya, have you met Sameer?
                Priya: No, I don't think so.
                Arjun: Let me introduce you. Sameer, this is Priya, my colleague. Priya, Sameer is my old friend from college.
                Sameer: Nice to meet you.
                Priya: You too.
                Arjun: Priya's just moved to Pune, and Sameer, you've lived here for years. You could give her some tips!
                Sameer: Of course. Where are you living?
                Arjun: I'll leave you two to chat. I'm going to get some food.
            """,
            "When you introduce people, say each person's name, explain how you know them and mention something they have in common. That gives them an easy way to start talking.", """
            M|How do you check if two people know each other?|Have you two met?|Who are you both?|Do you know?|'Have you two met?'
            M|Which introduction is most helpful?|Sameer, this is Priya, my colleague. She's just moved to Pune.|This is Priya.|Priya. Sameer. OK.|Give names and a little information.
            M|Which sentence helps them start talking?|You both love photography — you should talk!|Talk now.|I'm busy.|Mention something in common.
            F|Let me ___ you to my sister.|introduce|'introduce someone to someone'.
            F|I think you'd get ___ really well.|on|'get on' = have a good relationship.
            F|I'll ___ you two to chat.|leave|'leave someone to do something'.
            X|Let me introduce you my friend.|Let me introduce you to my friend.|'introduce someone to someone'.
            A|Let me introduce you. This is Sameer, my old friend from college.
            T|Make this introduction more helpful.|This is Ravi.|This is Ravi, my neighbour. He's a chef, and you love cooking!;Meet Ravi, my cousin. He's also studying engineering.|Add how you know them and something in common.
            O|Put the introductions in order.|Have you met my cousin Neha?;No, I haven't.;Neha, this is Karan. He works with me.;Nice to meet you, Karan.|Question, answer, introduction, greeting.
            Q|Rahul, this is Anjali. She's the one who organised the music festival last year. Anjali, Rahul plays the guitar in a band.|Why might Rahul and Anjali have a lot to talk about?|They are both involved in music.|They work together.|They are cousins.|One organised a music festival; the other plays in a band.
            Q|I'm sorry, I've forgotten your name. — It's Kavya. — Of course! Kavya, this is my husband, Vikram.|What does the speaker admit?|She has forgotten Kavya's name.|She doesn't know her husband.|She's leaving early.|'I'm sorry, I've forgotten your name.'
            D|Let me introduce you. This is Sameer, my friend from college.
            W|Write what you would say to introduce two friends at a party. Give names, how you know them and one thing they have in common.|Neha, this is Rohan, my colleague from work. Rohan, Neha is my oldest friend from school. You both love trekking, so I'm sure you'll have lots to talk about!|25
            """),
        A2Situation("congratulating-achievement", "Celebrating someone's success", "Congratulate warmly and ask about the experience",
            listOf("Congratulations! I heard you passed your exam. | Congratulating", "You must be really proud of yourself. | Recognising effort",
                "You deserve it after all your hard work. | Praising", "How did you feel when you found out? | Asking about feelings",
                "What are you going to do next? | Asking about plans", "We should celebrate! | Suggesting a celebration"),
            """
                Asha: Congratulations! I heard you got the scholarship!
                Kiran: Thanks! I still can't believe it.
                Asha: You must be really proud of yourself. You deserve it after all your hard work.
                Kiran: I studied every evening for a year.
                Asha: How did you feel when you found out?
                Kiran: I screamed so loudly that my neighbours came to check I was OK!
                Asha: What are you going to do next?
                Kiran: I'm starting my course in London in September.
                Asha: Amazing! We should celebrate. Dinner on me this weekend?
            """,
            "When you congratulate someone, be specific about what they achieved, recognise their effort and ask questions so they can share the story.", """
            M|Which congratulation is the warmest?|Congratulations! You deserve it after all your hard work.|OK, well done I guess.|Lucky you.|Recognise their effort.
            M|Which question lets them share the story?|How did you feel when you found out?|Was it easy?|Did you cheat?|Ask about feelings.
            M|Which sentence suggests a celebration?|We should celebrate! Dinner on me this weekend?|Good for you.|See you.|Offer to celebrate.
            F|You must be really ___ of yourself.|proud|'proud of'.
            F|You ___ it after all your hard work.|deserve|'deserve' = have earned.
            F|How did you feel when you found ___?|out|'find out' = learn the news.
            X|Congratulation for your new job!|Congratulations on your new job!|'Congratulations on…'
            A|You must be really proud of yourself after all that hard work.
            T|Make this message warmer.|Good, you passed.|Congratulations on passing your exam! You worked so hard for it.;Well done! You must be so proud of yourself.|Add feeling and recognise effort.
            O|Put the conversation in order.|I got the job!;Congratulations! That's fantastic news.;Thanks! I start next month.;We should celebrate!|News, congratulations, details, suggestion.
            Q|She ran her first marathon at the age of sixty, and she finished in under five hours. Her grandchildren were waiting at the finish line with a big sign.|Who was waiting at the finish line?|Her grandchildren|Her doctor|Her coach|'Her grandchildren were waiting at the finish line'.
            Q|I didn't win, but I came second out of two hundred people, and the judges said my design was the most original.|What did the judges say?|The design was the most original.|The design was the most expensive.|He should win next year.|'the judges said my design was the most original'.
            D|You deserve it after all your hard work.
            W|Write a short message congratulating a friend on an achievement. Mention their effort and ask a question.|Congratulations on getting the scholarship, Kiran! You really deserve it after studying so hard all year. How did you feel when you found out? We must celebrate before you leave for London!|30
            """),
        A2Situation("group-holiday-plan", "Planning a group holiday", "Agree on a destination and budget with friends",
            listOf("Where does everyone want to go? | Opening the discussion", "What's our budget per person? | Asking about money",
                "I'd prefer somewhere quiet, but I'm happy to go along with the group. | Giving a flexible opinion", "Shall we vote on it? | Deciding",
                "Who's going to book the train tickets? | Dividing tasks", "Let's put all the details in the group chat. | Organising"),
            """
                Rohan: So, where does everyone want to go for the long weekend?
                Priya: I'd love the beach. Gokarna?
                Ankit: I'd prefer somewhere cooler, like Coorg. But I'm happy to go along with the group.
                Meena: What's our budget per person?
                Rohan: Around six thousand, including travel and food.
                Meena: Then Coorg is better. It's closer, so travel is cheaper.
                Priya: OK, fair enough. Shall we vote on it?
                Rohan: Coorg wins! Who's going to book the homestay?
                Ankit: I will. Let's put all the details in the group chat.
            """,
            "In group decisions, give your preference, listen to others and be flexible. Agree on a budget early, then divide the tasks clearly.", """
            M|Which question helps the group decide practically?|What's our budget per person?|Who's the richest?|Why don't we just stay home?|Agree on money early.
            M|Which sentence shows flexibility?|I'd prefer the mountains, but I'm happy to go along with the group.|We're going where I want.|I won't come if it's the beach.|Give your view but stay flexible.
            M|The group can't agree. Someone suggests:|Shall we vote on it?|Let's argue more.|Forget the holiday.|Voting is fair.
            F|I'm happy to go ___ with the group.|along|'go along with' = accept others' choice.
            F|What's our ___ per person?|budget|'budget' = money available.
            F|Shall we ___ on it?|vote|'vote on something'.
            X|I prefer go to the mountains.|I prefer going to the mountains.|'prefer + -ing' or 'prefer to'.
            A|I'd prefer somewhere quiet, but I'm happy to go along with the group.
            T|Make this opinion less demanding.|We are going to Goa.|How about Goa? It's got great beaches.;I'd really like to go to Goa, but I'm open to other ideas.|Suggest instead of deciding for everyone.
            O|Put the discussion in order.|Where shall we go this summer?;How about Shimla?;It's a bit far. What about Rishikesh?;Good idea. Let's vote.|Question, suggestion, alternative, decision.
            Q|The homestay is lovely, but it only has three rooms, so two people will have to share each room. Is everyone OK with that?|What is the issue with the homestay?|People will have to share rooms.|It's too expensive.|It's far from town.|'two people will have to share each room'.
            Q|I've booked the train for Friday night. Everyone needs to send me two thousand rupees by Wednesday, please.|What should everyone do by Wednesday?|Send two thousand rupees|Pack their bags|Book their own tickets|'Everyone needs to send me two thousand rupees by Wednesday'.
            D|What's our budget per person, including travel?
            W|Write a message to a group of friends suggesting a destination for a trip. Give two reasons and ask a question.|Hi everyone! How about Coorg for the long weekend? It's only six hours away by bus, and homestays there are cheap and beautiful. What's everyone's budget? Let's decide by Friday!|30
            """),
        A2Situation("family-decision", "Discussing a family problem", "Share views respectfully and reach agreement",
            listOf("Can we all sit down and talk about this? | Starting", "I understand why you feel that way. | Showing understanding",
                "From my point of view… | Giving your view", "What if we tried… for a few months? | Proposing a trial",
                "Is everyone OK with that? | Checking agreement", "Let's see how it goes. | Ending positively"),
            """
                Mother: Can we all sit down and talk about Grandma? She can't live alone any more.
                Son: I understand why you're worried. From my point of view, she'd be happier with us than in a care home.
                Daughter: But our flat is small. Where would she sleep?
                Mother: She could have my study. I can work in the living room.
                Son: What if we tried it for a few months and then talked again?
                Daughter: OK, but we'll all need to help — not just Mum.
                Mother: That's fair. Is everyone OK with that?
                Son: Yes. Let's see how it goes.
            """,
            "In family discussions, listen first, show understanding and use 'From my point of view…' to give your opinion. Trying a solution for a short time can help when people disagree.", """
            M|Which sentence shows understanding?|I understand why you feel that way.|You're being silly.|That's not important.|Show you've listened.
            M|Which sentence proposes a trial?|What if we tried it for a few months?|We must do it forever.|No.|A trial reduces risk.
            M|Which sentence checks agreement?|Is everyone OK with that?|I've decided.|Good, done.|Make sure everyone agrees.
            F|From my point of ___, she'd be happier with us.|view|'from my point of view'.
            F|What if we ___ it for a few months?|tried|'What if we + past'.
            F|Let's see how it ___.|goes|'see how it goes'.
            X|I am understanding why you are worried.|I understand why you are worried.|'understand' is not usually continuous.
            A|From my point of view, she would be happier living with us.
            T|Make this opinion more respectful.|Your idea is stupid.|I see why you suggested that, but I'm not sure it will work.;I understand your idea, but I see it a bit differently.|Disagree respectfully.
            O|Put the discussion in order.|Can we talk about the summer holiday?;Sure. What's the problem?;I can't take two weeks off this year.;What if we went for one week instead?|Opening, response, problem, proposal.
            Q|If Grandpa moves in, we'll need to make the bathroom safer. I'll ask an electrician to put in better lights and handles next to the shower.|What will be changed in the bathroom?|Better lights and handles|A new bath|New tiles|'put in better lights and handles next to the shower'.
            Q|Let's make a rota. I'll cook on weekdays, your father will cook at weekends, and you two can wash up.|What will the children do?|Wash up|Cook on weekdays|Cook at weekends|'you two can wash up'.
            D|From my point of view, she'd be happier with us.
            W|Write a short message to your family suggesting a solution to a shared problem and asking for their opinion.|Hi everyone, I've been thinking about Grandma. What if she moved in with us for three months to see how it goes? She could have the study, and we could all share the cooking. What do you all think?|35
            """),
    )
}
