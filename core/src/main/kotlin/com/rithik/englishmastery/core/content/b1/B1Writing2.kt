package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Write

/** B1 writing 11–20: informal emails, messages and personal letters. */
internal object B1Writing2 {
    val all = listOf(
        A2Write("news-email", "An email with personal news", "Share news, explain feelings and ask about the reader", """
            Hi Priya,
            Sorry I haven't written for so long — things have been really busy here! I've got some exciting news: I've finally got a job at a design studio in Bengaluru. I start next month!
            I'm really excited, but also a bit nervous. I've never lived on my own before, and I don't know anyone in the city. I've found a small flat near the office, though, so at least I won't have a long commute.
            How are things with you? Have you finished your exams yet? I hope they went well.
            You must come and visit me once I've settled in. We could explore the city together!
            Lots of love,
            Sneha
        """, listOf("1. Friendly greeting and a short apology or comment", "2. Your main news, with some details", "3. How you feel about it", "4. Questions about the reader", "5. A suggestion for the future and a friendly ending"),
            listOf("Sorry I haven't written for so long.", "I've got some exciting news:…", "I'm really excited, but also a bit nervous.", "How are things with you?", "You must come and visit!"), """
            M|Which is a good opening for an informal email to a friend you haven't written to for months?|Sorry I haven't written for so long — things have been busy!|Dear Sir or Madam,|I am writing to inform you…|Informal and friendly.
            M|Why should you ask questions about the reader?|It shows interest and keeps the conversation going.|To make the email longer.|It isn't necessary.|Emails are two-way.
            F|Sorry I haven't ___ for so long.|written|Present perfect: haven't written.
            F|I'm really excited, but ___ a bit nervous.|also|Adding a contrasting feeling.
            X|I have got a job and I start it in next month.|I've got a job, and I start next month.|No 'in' before 'next month'.
            O|Put the email in order.|Hi Rahul,;Guess what? I've passed my driving test!;I was so nervous, but everything went well.;How's your new job going?;See you soon, Ankit|Greeting, news, feelings, question, ending.
            P|Write an informal email (6–8 sentences) to a friend with some personal news (a new job, a move, a course). Say how you feel and ask about them.|Hi Ravi, sorry I haven't written for ages! I've got some big news: I've started a course in photography. I go to class every Saturday, and I'm really enjoying it, although it's harder than I expected. Last week we took photos at the old fort. How are things with you? Are you still playing cricket? Let's meet when you're back in town. Take care, Arjun|55
            P|Write two sentences describing how you feel about a change in your life.|I'm really excited about moving to a new city, but I'm also a bit nervous. I've never lived on my own before.|18
            """),
        A2Write("advice-email", "Giving advice to a friend", "Reply to a friend's problem with useful suggestions", """
            Hi Kiran,
            Thanks for your email. I'm sorry you're feeling so stressed about your exams. I remember feeling exactly the same last year!
            Here are a few things that really helped me. First of all, make a realistic timetable. Don't try to study for ten hours a day — you'll just get tired. Two or three focused sessions are much better.
            Secondly, try testing yourself instead of just reading your notes. It's harder, but you'll remember much more.
            Finally, don't forget to take breaks and get enough sleep. If I were you, I'd also go for a short walk every evening. It really clears your head.
            I'm sure you'll do well. Let me know how it goes!
            Best wishes,
            Meera
        """, listOf("1. Thank them and show sympathy", "2. First piece of advice with a reason", "3. Second piece of advice with a reason", "4. Third piece of advice", "5. Encouragement and friendly ending"),
            listOf("I'm sorry you're feeling…", "Here are a few things that helped me.", "If I were you, I'd…", "Why don't you…?", "I'm sure you'll…"), """
            M|Which sentence shows sympathy?|I'm sorry you're feeling so stressed.|That's your problem.|Exams are easy.|Show you understand their feelings.
            M|Which advice is the most useful?|Try testing yourself instead of only reading, because you'll remember more.|Just study.|Don't worry about it.|Give advice with a reason.
            F|If I ___ you, I'd make a timetable.|were|'If I were you…'
            F|Why don't you ___ a short walk every evening?|take;go for|'Why don't you + base verb?'
            X|You should to take more breaks.|You should take more breaks.|No 'to' after 'should'.
            O|Put the advice email in order.|Hi Zoya,;I'm sorry to hear you're having problems with your flatmate.;If I were you, I'd talk to her calmly.;You could also make a list of house rules together.;Good luck, and let me know how it goes!|Greeting, sympathy, advice 1, advice 2, ending.
            P|Your friend has written to say that they feel lonely in a new city. Write a reply (6–8 sentences) with sympathy and three pieces of advice.|Hi Anil, I'm sorry you're feeling lonely in Pune. Moving to a new city is really hard at first. Why don't you join a club or a sports team? It's a great way to meet people. You could also talk to your colleagues at lunch and suggest going out after work. If I were you, I'd call your family regularly too. I'm sure things will get better soon. Take care, Rohan|60
            P|Write one piece of advice with a reason, using 'If I were you, I'd…'.|If I were you, I'd talk to your manager about the problem, because she might not know how difficult things are for you.|19
            """),
        A2Write("invitation-reply", "Accepting and declining invitations", "Reply warmly to invitations, with reasons and alternatives", """
            Hi Arjun,
            Thanks so much for inviting me to your housewarming party on Saturday! I'd love to come, and I can't wait to see your new flat.
            Can I bring anything? I could make my famous chocolate cake, if you like.
            Unfortunately, I won't be able to stay late, as I'm catching an early train to Mumbai on Sunday morning. I'll probably leave at about ten.
            See you on Saturday!
            Neha

            Hi Sara,
            Thank you for inviting me to your birthday dinner. I'm really sorry, but I'm afraid I can't make it — I'll be away at a conference in Delhi that weekend.
            I hope you have a wonderful evening. Could we meet for coffee the following week instead? My treat!
            Love,
            Priya
        """, listOf("1. Thank them for the invitation", "2. Accept or decline clearly", "3. Give a reason (when declining) or practical details (when accepting)", "4. Offer something: help, a gift or another date", "5. Friendly ending"),
            listOf("Thanks so much for inviting me to…", "I'd love to come!", "I'm really sorry, but I'm afraid I can't make it.", "Can I bring anything?", "Could we meet … instead?"), """
            M|Which is the kindest way to decline an invitation?|I'm really sorry, but I can't make it. Could we meet next week instead?|No, I can't come.|I don't want to.|Apologise, give a reason and suggest an alternative.
            M|Which sentence offers help when accepting?|Can I bring anything?|What time is dinner?|Is it a big party?|Offer to help.
            F|Thanks so much for ___ me to your party.|inviting|'thanks for + -ing'.
            F|I'm afraid I can't ___ it on Saturday.|make|'make it' = be able to come.
            X|I can't come because I will be in Delhi in that weekend.|I can't come because I'll be in Delhi that weekend.|No 'in' before 'that weekend'.
            O|Put the reply in order.|Hi Lalitha,;Thanks so much for the invitation to your wedding!;I'd love to come.;Is there anything I can help with?;Lots of love, Kavya|Greeting, thanks, acceptance, offer, ending.
            P|Write two short replies (3–4 sentences each): accept an invitation to a picnic and decline an invitation to a concert, giving a reason and an alternative.|Hi Ravi, thanks for inviting me to the picnic on Sunday! I'd love to come. Can I bring some sandwiches? Hi Meena, thank you for inviting me to the concert. I'm really sorry, but I'm afraid I can't make it, because I have an exam the next day. Could we go to a film next weekend instead?|48
            P|Write two sentences declining an invitation politely and suggesting another time.|I'm really sorry, but I can't come on Friday because I'm working late. Could we meet on Sunday afternoon instead?|17
            """),
        A2Write("describe-experience", "Describing an experience in an email", "Tell a friend about something you did and how you felt", """
            Hi Rahul,
            I just had to tell you about my weekend — I went white-water rafting for the first time in Rishikesh!
            We started early on Saturday morning. Before we got into the boat, the guide explained the safety rules, and I'll be honest, I was really scared. The river looked so fast and cold!
            The first part was quite calm, and we even had time to enjoy the views of the mountains. But then we reached the rapids. The boat went up and down, and water crashed over us. At one point, my friend fell into the river! Luckily, the guide pulled her out in seconds, and she was laughing.
            By the end, I was completely wet and exhausted, but it was one of the best days of my life. You should definitely try it!
            Write soon,
            Aditya
        """, listOf("1. Introduce the experience", "2. Set the scene: when, where, who and how you felt at the start", "3. Describe what happened in order, including one exciting moment", "4. How you felt at the end", "5. Recommendation and friendly ending"),
            listOf("I just had to tell you about…", "At first, …", "Then, …", "At one point, …", "By the end, …", "It was one of the best… of my life."), """
            M|Which sentence makes the reader want to continue?|I just had to tell you about my weekend — I went rafting for the first time!|I did something.|Weekend was normal.|Start with an interesting hook.
            M|Which phrase introduces an exciting moment?|At one point, my friend fell into the river!|Then we went home.|It was OK.|'At one point' introduces a key moment.
            F|___ first, I was really nervous.|At|'At first'.
            F|By the ___, I was exhausted but happy.|end|'By the end'.
            X|It was one of the best day of my life.|It was one of the best days of my life.|'one of the + plural noun'.
            O|Put the description in order.|Hi Farhan,;I have to tell you about my trip to the zoo.;At first, it was very hot and crowded.;Then we saw a baby elephant playing in the water!;It was such a fun day.|Greeting, introduction, beginning, highlight, ending.
            P|Write an email (7–9 sentences) to a friend describing an exciting or unusual experience. Describe your feelings at the start and the end.|Hi Kavya, I just had to tell you about my first trek in the Western Ghats last weekend! At first, I was worried because I'm not very fit. We started at six in the morning in thick fog. Then the sun came out, and the views were amazing. At one point, we saw a group of wild deer near the path. By the end, my legs hurt, but I felt so proud. You should come next time! Love, Asha|65
            P|Write two sentences describing how you felt at the beginning and at the end of an experience.|At first, I was really nervous because I didn't know anyone. By the end of the evening, I had made three new friends.|19
            """),
        A2Write("recommendation-email", "Recommending a place to a friend", "Recommend somewhere and give practical tips", """
            Hi Sam,
            I'm so glad you're coming to Jaipur! Here are a few recommendations.
            You definitely have to visit the Amber Fort. It's about half an hour from the city centre. Go early in the morning, before it gets too hot and crowded, and try to climb to the top for the amazing views.
            For food, I'd recommend the old city. There's a tiny restaurant near Johari Bazaar called Gupta's that serves the best dal baati in Jaipur. It doesn't look special, but trust me, it's delicious!
            One more tip: don't take a taxi from the station. It's much cheaper to book an auto through an app.
            Let me know if you need any more ideas. Have a great trip!
            Cheers,
            Kunal
        """, listOf("1. Friendly opening that responds to their plan", "2. First recommendation with practical tips", "3. Second recommendation (food, shopping or an activity)", "4. Useful warning or tip", "5. Offer more help and friendly ending"),
            listOf("You definitely have to…", "I'd recommend…", "It's well worth…", "Trust me, …", "One more tip: …", "Don't forget to…"), """
            M|Which sentence is a strong recommendation?|You definitely have to visit the fort — the views are amazing.|Maybe you can see the fort.|The fort exists.|Give a strong recommendation and a reason.
            M|Which sentence gives a practical tip?|Go early in the morning, before it gets too crowded.|It's nice.|You'll like it.|Practical tips help the reader plan.
            F|I'd ___ the restaurant near the station.|recommend|'recommend' = suggest something good.
            F|It's well ___ visiting the old market.|worth|'worth + -ing'.
            X|I recommend you to visit the museum.|I recommend visiting the museum.|'recommend + -ing'.
            O|Put the email in order.|Hi Lena,;I'm so happy you're visiting Goa!;You definitely have to see the old churches.;One more tip: rent a scooter to get around.;Have a great trip!|Greeting, response, recommendation, tip, ending.
            P|Write an email (6–8 sentences) recommending your town or city to a friend who is visiting. Recommend two places and give one practical tip.|Hi Tom, I'm so glad you're coming to Mysore! You definitely have to visit the palace, especially on Sunday evening when it's lit up with thousands of lights. I'd also recommend the Devaraja market for flowers and spices. It's well worth trying the Mysore pak from the sweet shop near the gate. One more tip: rent a bicycle to explore the city. Have a great trip! Cheers, Kiran|57
            P|Write two sentences recommending a restaurant or café and explaining why.|I'd recommend the small café near the lake. The coffee is excellent, and you can sit outside and watch the sunset.|17
            """),
        A2Write("complaint-friendly", "A friendly complaint to a neighbour", "Raise a problem politely in writing", """
            Dear Mr and Mrs Verma,
            I hope you're both well. I'm writing about something that I hope we can sort out easily.
            Over the past few weeks, your dog has been barking for long periods during the day while you're at work. I work from home, and the noise makes it quite difficult to concentrate on phone calls. I'm sure you're not aware of it, as it only happens when you're out.
            I was wondering if there's anything we could do. Perhaps a dog walker could take him out at lunchtime, or he could stay with someone during the day?
            I'd be happy to talk about it whenever suits you. I'm in flat 7, or you can message me on 98450 22134.
            Best wishes,
            Asha
        """, listOf("1. Friendly greeting", "2. Introduce the topic gently", "3. Describe the problem and how it affects you (without blame)", "4. Suggest possible solutions", "5. Offer to talk and give contact details"),
            listOf("I'm writing about something that I hope we can sort out easily.", "I'm sure you're not aware of it, but…", "It makes it quite difficult to…", "I was wondering if…", "I'd be happy to talk about it."), """
            M|Which sentence introduces a complaint gently?|I'm writing about something that I hope we can sort out easily.|You are very bad neighbours.|I'm going to call the police.|Start in a friendly way.
            M|Which sentence avoids blame?|I'm sure you're not aware of it, as it happens when you're out.|You obviously don't care.|You're always so noisy.|Assume they didn't know.
            F|I was ___ if there's anything we could do.|wondering|'I was wondering if…'
            F|I'd be happy to talk about it whenever ___ you.|suits|'whenever suits you' = at a convenient time.
            X|The noise makes it difficult for concentrate.|The noise makes it difficult to concentrate.|'difficult to + verb'.
            O|Put the note in order.|Dear neighbour,;I hope you're well.;Recently, the music from your flat has been very loud late at night.;Could you turn it down after eleven?;Thanks for understanding, Ravi (Flat 4)|Greeting, friendly line, problem, request, ending.
            P|Write a friendly note (5–7 sentences) to a neighbour about a problem (rubbish, parking or noise). Describe the problem and suggest a solution.|Dear neighbour, I hope you're well. I'm writing about something I hope we can sort out easily. Recently, your rubbish bags have been left in the corridor overnight, and they smell quite bad. I'm sure you're very busy. Could you take them down to the bins in the evening? Thanks for understanding, Meena (Flat 12)|46
            P|Write two sentences describing a problem and its effect without blaming the reader.|Over the past few weeks, the music has been quite loud late at night. I start work very early, so it makes it difficult for me to sleep.|23
            """),
        A2Write("thank-you-host", "A thank-you message after a visit", "Thank someone and mention specific things you enjoyed", """
            Dear Aunty and Uncle,
            I just wanted to say a big thank you for having me to stay last week. It was so kind of you to look after me while I was in Kochi for my interview.
            I really enjoyed the boat trip on the backwaters — I'll never forget the sunset over the water. And Aunty, your appam and stew were the best I've ever eaten. I've already asked my mum to try your recipe!
            The interview went well, by the way. They've asked me to come back for a second meeting next month, so I might see you again soon!
            Thank you again for everything. Please give my love to Nisha and Joel.
            Lots of love,
            Anjali
        """, listOf("1. Say thank you and for what", "2. Mention specific things you enjoyed", "3. Share a little news connected to the visit", "4. Thank them again and send greetings to others", "5. Warm ending"),
            listOf("I just wanted to say a big thank you for…", "It was so kind of you to…", "I really enjoyed…", "…, by the way.", "Please give my love to…"), """
            M|What makes a thank-you message personal?|Mentioning specific things you enjoyed|Saying thank you five times|Writing only one word|Details show you really appreciated it.
            M|Which sentence shares connected news?|The interview went well, by the way.|My shoes are new.|I'm tired today.|Share news that relates to the visit.
            F|It was so kind of you ___ look after me.|to|'kind of you to + verb'.
            F|Please give my ___ to your parents.|love;regards|'give my love to…'
            X|Thank you for have me to stay.|Thank you for having me to stay.|'thank you for + -ing'.
            O|Put the message in order.|Dear Shalini,;Thank you so much for the lovely weekend.;I especially enjoyed the walk by the lake.;I hope you can visit me soon.;Love, Sara|Greeting, thanks, detail, future, ending.
            P|Write a thank-you message (5–7 sentences) to someone who let you stay with them. Mention two specific things you enjoyed.|Dear Rahul and Priya, I just wanted to say a big thank you for having me to stay last weekend. It was so kind of you to show me around Hyderabad. I really enjoyed the visit to the old fort, and the biryani at your favourite restaurant was amazing. I hope you'll come and visit me in Pune soon. Thanks again, Ankit|52
            P|Write two sentences mentioning specific things you enjoyed during a visit.|I really enjoyed our walk along the beach at sunset. And your mother's fish curry was the best I've ever had!|17
            """),
        A2Write("apology-friend", "Apologising to a friend in writing", "Say sorry sincerely and suggest how to make it right", """
            Hi Riya,
            I've been thinking about what happened at the café on Friday, and I owe you an apology.
            I shouldn't have made that joke about your new haircut in front of everyone. I thought it was funny at the time, but I can see now that it was unkind, and I'm really sorry that I embarrassed you.
            You've always been a great friend to me, and I'd hate to lose that because of something so stupid.
            Can I take you for lunch this week to make it up to you? I promise I'll be more careful about what I say.
            Love,
            Tanya
        """, listOf("1. Introduce the apology", "2. Say exactly what you did wrong", "3. Show you understand how they felt", "4. Say why the friendship matters", "5. Offer to make it up and promise to change"),
            listOf("I owe you an apology.", "I shouldn't have…", "I can see now that…", "I'm really sorry that…", "Can I … to make it up to you?"), """
            M|Which sentence takes responsibility?|I shouldn't have made that joke in front of everyone.|You were too sensitive.|Everyone makes jokes.|Accept what you did wrong.
            M|Which sentence shows you understand their feelings?|I can see now that it was unkind, and I'm sorry I embarrassed you.|It wasn't a big deal.|You'll forget it.|Recognise their feelings.
            F|After what happened on Friday, I think I ___ you an apology.|owe|'owe someone an apology'.
            F|I shouldn't ___ laughed at your haircut.|have|should/shouldn't have + past participle.
            X|I'm sorry that I have embarrassed you yesterday.|I'm sorry that I embarrassed you yesterday.|Past simple with 'yesterday'.
            O|Put the apology in order.|Hi Karan,;I'm really sorry I missed your match on Sunday.;I should have told you earlier that I couldn't come.;Can I come to the next one?;See you soon, Dev|Greeting, apology, responsibility, offer, ending.
            P|Write an apology message (5–7 sentences) to a friend after you forgot their birthday. Take responsibility and suggest a way to make it up.|Hi Neha, I owe you a big apology. I completely forgot your birthday yesterday, and I feel terrible. I should have put it in my calendar. I know how much birthdays mean to you, and I'm really sorry I let you down. Can I take you out for dinner this weekend to make it up to you? Love, Sara|50
            P|Write two sentences that take responsibility for a mistake without making excuses.|I shouldn't have shouted at you on Saturday. There's no excuse for it, and I'm really sorry.|14
            """),
        A2Write("congratulations-message", "A message of congratulations", "Congratulate someone warmly and personally", """
            Dear Vikram,
            Congratulations on your new job as head chef! I was so happy when your mother told me the news.
            You've worked so hard for this. I still remember when you were cooking for our whole college hostel on a tiny gas stove, and everyone said you would have your own kitchen one day. And now you do!
            I'm sure you'll be brilliant, and I can't wait to come and taste your food. Let me know when I can book a table!
            Wishing you every success in your new role.
            Best wishes,
            Rekha
        """, listOf("1. Congratulate them and say how you heard", "2. Recognise their effort, perhaps with a memory", "3. Express confidence in their future", "4. A personal suggestion", "5. Good wishes and ending"),
            listOf("Congratulations on…!", "You've worked so hard for this.", "I still remember when…", "I'm sure you'll be brilliant.", "Wishing you every success in…"), """
            M|Which sentence makes a congratulation personal?|I still remember when you cooked for our whole hostel on a tiny stove!|Congratulations.|Well done, I guess.|A shared memory makes it personal.
            M|Which phrase is a good formal-friendly ending for congratulations?|Wishing you every success in your new role.|Bye.|That's all.|Good wishes end the message well.
            F|Congratulations ___ your new job!|on|'Congratulations on…'
            F|You've worked so hard ___ this.|for|'work hard for something'.
            X|Congratulations for passing your exam!|Congratulations on passing your exam!|'on + -ing'.
            O|Put the message in order.|Dear Asha,;Congratulations on your graduation!;You studied so hard, and you deserve it.;I'm sure you'll have a great career.;With love, Aunty Meena|Greeting, congratulations, effort, future, ending.
            P|Write a message (5–6 sentences) congratulating a friend on getting married or having a baby. Make it personal.|Dear Arjun and Kavya, congratulations on your wedding! I was so happy to see you both so happy on Sunday. I still remember when you first met at my birthday party five years ago. You're perfect for each other. Wishing you a lifetime of love and happiness. Best wishes, Sameer|42
            P|Write two sentences recognising someone's effort and expressing confidence in them.|You've worked so hard for this, studying every evening for a whole year. I'm sure you'll be a wonderful doctor.|17
            """),
        A2Write("asking-help-message", "Asking a friend for help", "Explain your situation and make a clear request", """
            Hi Joel,
            I hope you're doing well! I'm writing because I need a bit of help, and you're the first person I thought of.
            As you know, I'm applying for jobs in Canada, and I have an online interview next Thursday. It will be in English, and I'm quite nervous about speaking for a long time. Since you lived in Toronto for three years, I was wondering if you could do a practice interview with me on a video call.
            It would only take about forty minutes, and I can do any evening this week. I've prepared a list of questions you could ask.
            Of course, I completely understand if you're too busy. Either way, I'll buy you a coffee next time I see you!
            Thanks a lot,
            Manoj
        """, listOf("1. Friendly opening and the reason you're writing", "2. Explain your situation", "3. Make a clear request, explaining why you're asking them", "4. Give practical details (time needed, when)", "5. Make it easy to say no and thank them"),
            listOf("I'm writing because I need a bit of help.", "As you know, …", "I was wondering if you could…", "It would only take…", "I completely understand if you're too busy."), """
            M|Why should you explain why you're asking this particular person?|It shows you value their skills and makes the request feel personal.|It makes the email longer.|It isn't polite.|Explain why them.
            M|Which sentence makes it easy to refuse?|Of course, I completely understand if you're too busy.|You have to help me.|Everyone else said no.|Give them a way out.
            F|I was wondering ___ you could help me.|if;whether|'I was wondering if…'
            F|It would ___ take about forty minutes.|only|'only' makes the request feel small.
            X|Since you have lived in Toronto, I was wondering if you can help.|Since you lived in Toronto, I was wondering if you could help.|Past simple for a finished period; 'could' after 'wondering if'.
            O|Put the message in order.|Hey Imran,;I hope you're well!;I'm moving flat on Saturday and I need help carrying boxes.;Could you possibly help for a couple of hours?;No worries if you can't!|Greeting, friendly line, situation, request, easy refusal.
            P|Write a message (6–8 sentences) asking a friend for help with something (a CV, moving, a presentation). Explain the situation and make a polite request.|Hi Riya, I hope you're well! I'm writing because I need a bit of help. I'm applying for a marketing job, and I've finished my CV, but I'm not sure it's good enough. Since you work in marketing, I was wondering if you could look at it for me. It would only take about twenty minutes. Of course, I completely understand if you're too busy. Thanks a lot, Ankit|58
            P|Write one sentence making a polite request and one giving a practical detail.|I was wondering if you could help me practise for my interview. It would only take about half an hour, any evening this week.|20
            """),
        A2Write("blog-comment-reply", "Replying to a comment online", "Respond to someone's opinion politely and add your own view", """
            Thanks for your comment, Deepak! I agree that public transport in our city needs to improve, and you're right that the buses are often late.
            However, I don't think the answer is to build more roads. In my experience, new roads quickly fill up with more cars, and the traffic soon gets worse again. For example, after the new flyover opened last year, the jams just moved to the next junction.
            I think it would be better to invest in more metro lines and safe cycle paths. Cities like Amsterdam show that when cycling is safe and easy, lots of people choose it.
            What do others think? I'd love to hear more ideas.
        """, listOf("1. Thank the person and agree with part of their comment", "2. Politely give a different view", "3. Support your view with an example", "4. Suggest an alternative", "5. Invite more discussion"),
            listOf("Thanks for your comment!", "I agree that…, and you're right that…", "However, I don't think…", "In my experience, …", "What do others think?"), """
            M|Which is the most polite way to disagree online?|I agree with some of your points. However, I don't think more roads will help.|You're totally wrong.|That's a stupid comment.|Partly agree, then disagree.
            M|Which sentence supports an opinion with an example?|For example, after the new flyover opened, the traffic jams just moved.|I just know it.|Everyone thinks so.|Use a real example.
            F|I agree ___ you about the buses.|with|'agree with someone'.
            F|___, I don't think more roads are the answer.|However|Contrast.
            X|I am agree that the buses are late.|I agree that the buses are late.|'agree' is a verb.
            O|Put the reply in order.|Thanks for your comment, Sara!;I agree that the park needs more lights.;However, I don't think we need more security guards.;Better lighting would be cheaper and just as effective.;What do others think?|Thanks, agreement, disagreement, suggestion, invitation.
            P|Someone has commented: 'Students should not have part-time jobs.' Write a polite reply (5–7 sentences) giving your view and an example.|Thanks for your comment! I agree that studies should come first. However, I don't think part-time jobs are always bad. In my experience, working a few hours a week taught me to manage my time and money. For example, I worked in a bookshop at weekends and still passed all my exams. I think it depends on the student and the number of hours. What do others think?|55
            P|Write two sentences: agree with part of an opinion and then politely disagree.|You're right that online shopping is convenient. However, I don't think it's always cheaper than shopping locally.|14
            """),
    )
}
