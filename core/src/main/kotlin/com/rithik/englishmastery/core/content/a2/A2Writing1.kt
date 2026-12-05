package com.rithik.englishmastery.core.content.a2

/** A2 writing 1–10: messages and informal emails. */
internal object A2Writing1 {
    val all = listOf(
        A2Write("thank-you-email", "A thank-you email to a friend", "Thank someone, say what you liked and suggest meeting again", """
            Hi Meera,
            Thank you so much for the lovely dinner on Saturday. The biryani was amazing, and it was great to meet your parents.
            I really enjoyed talking about our college days. I can't believe it's been five years!
            Next time, you must come to my place. I'll cook my mother's famous fish curry.
            Speak soon,
            Asha
        """, listOf("1. Greeting: Hi + name", "2. Say thank you and for what", "3. Say what you liked most", "4. Suggest meeting again", "5. Friendly ending: Speak soon / Love"),
            listOf("Thank you so much for...", "I really enjoyed...", "It was great to...", "Next time, you must..."), """
            M|Which is the best opening sentence for a thank-you email?|Thank you so much for the lovely dinner on Saturday.|I am writing this email.|Dinner was on Saturday.|Say thank you and for what immediately.
            M|Which ending fits an email to a close friend?|Speak soon, Asha|Yours faithfully, Asha|Regards, Mrs A. Rao|Informal emails end with Speak soon / Love / See you.
            F|Thank you so much ___ the lovely gift.|for|thank you for + noun.
            F|I really enjoyed ___ to your parents.|talking|enjoy + -ing.
            X|Thank you for invite me to your party.|Thank you for inviting me to your party.|for + -ing.
            O|Put the email in the right order.|Hi Ravi,;Thank you for the birthday present.;I love the book. I've already read half of it!;Let's meet for coffee next week.;See you soon, Kiran|Greeting, thanks, detail, suggestion, ending.
            P|Write a thank-you email to a friend who helped you move house. Say what they did and suggest meeting again.|Hi Arjun, thank you so much for helping me move on Sunday. I couldn't carry the sofa without you! The new flat looks great now. Let me buy you dinner next weekend. Speak soon, Ravi|25|thanks:thank,thanks
            P|Write a thank-you message to a relative for a birthday gift. Say what you will do with it.|Dear Aunty, thank you so much for the lovely watch. I'm wearing it right now, and I'll wear it to my interview next week. I really love it. With love, Priya|30|thanks:thank,thanks
            """),
        A2Write("invitation-email", "Inviting a friend", "Invite someone with all the details they need", """
            Hi Sameer,
            I'm having a small party on Saturday the 14th for my birthday, and I'd love you to come!
            It starts at seven at my flat (B-204, Green Park Apartments). There will be food, music and maybe some games.
            You don't need to bring anything, but if you want, bring your guitar!
            Please let me know by Thursday if you can come.
            See you,
            Neha
        """, listOf("1. Greeting", "2. What the event is and why", "3. When and where", "4. What to bring or expect", "5. Ask for a reply by a date"),
            listOf("I'm having a... and I'd love you to come.", "It starts at...", "You don't need to bring anything.", "Please let me know by..."), """
            M|What information is MOST important in an invitation?|The day, time and place|The weather|Your favourite food|Guests need to know when and where.
            M|Which sentence asks for a reply?|Please let me know by Thursday if you can come.|It will be fun.|I'm having a party.|let me know = tell me.
            F|I'd love you ___ come to my party.|to|I'd love you to + verb.
            F|Please let me know ___ Friday.|by;before;on|by = not later than.
            X|The party will start on seven o'clock.|The party will start at seven o'clock.|at + clock time.
            O|Put the invitation in order.|Hi Lakshmi,;We're having a picnic at the lake on Sunday.;We'll meet at the main gate at ten.;Bring a hat and some snacks.;Let me know if you can come!|Greeting, event, time and place, what to bring, reply.
            P|Write an email inviting a friend to watch a cricket match at your home. Include the day, time, place and what to bring.|Hi Ravi, India is playing Australia on Sunday, and I'm inviting a few friends to watch it at my place. Come at two, before the match starts. Bring some snacks if you can. Let me know by Friday!|30|time:at,o'clock,pm,am
            P|Write a short message inviting your colleague to lunch. Say where, when and why.|Hi Sneha, would you like to have lunch with me tomorrow? There's a new South Indian restaurant near the office. Shall we meet at one at the main door? I want to thank you for your help with the report.|30
            """),
        A2Write("reply-invitation", "Replying to an invitation", "Accept or decline politely with reasons", """
            Hi Neha,
            Thanks so much for the invitation! I'd love to come to your party on Saturday.
            I might be a little late because I finish work at seven, but I'll be there by eight.
            Can I bring anything? I make a good chocolate cake!
            See you on Saturday,
            Sameer
        """, listOf("1. Thank them for the invitation", "2. Say yes or no clearly", "3. Give a reason or detail", "4. Offer something or say something friendly", "5. Ending"),
            listOf("Thanks so much for the invitation!", "I'd love to come.", "I'm afraid I can't come because...", "Can I bring anything?"), """
            M|Which is a polite way to say no?|I'm afraid I can't come because I'm visiting my parents.|No, I can't.|I don't like parties.|Apologise and give a reason.
            M|Which sentence offers help?|Can I bring anything?|I will come.|What time is it?|Offering something is friendly.
            F|Thanks so much ___ the invitation!|for|thanks for + noun.
            F|I'm ___ I can't come on Sunday.|afraid|I'm afraid = I'm sorry to say.
            X|I would love coming to your party.|I would love to come to your party.;I'd love to come to your party.|would love + to + verb.
            O|Put the reply in order.|Hi Kiran,;Thank you for inviting me to your wedding.;I'm afraid I can't come because I'll be in Delhi for work.;I hope you have a wonderful day.;Best wishes, Anu|Greeting, thanks, refusal with reason, good wish, ending.
            P|Reply to a friend's invitation to a dinner party. Accept, say you'll be late and offer to bring something.|Hi Meena, thanks so much for the invitation! I'd love to come on Friday. I might be a bit late because I have a meeting until seven. Can I bring a dessert? See you then, Asha|35
            P|Reply to a colleague's invitation to a weekend trip. Say no politely with a reason and suggest another time.|Hi Rahul, thank you for inviting me on the trip. I'm afraid I can't come this weekend because my cousin is getting married. I hope you all have a great time. Maybe next time?|30|reason:because,as
            """),
        A2Write("apology-message", "An apology message", "Say sorry, explain and offer to fix it", """
            Hi Priya,
            I'm really sorry I missed your call yesterday. My phone was on silent during a long meeting, and I didn't see it until late at night.
            I hope it wasn't anything urgent. Are you free to talk this evening? I'll call you at eight if that's OK.
            Sorry again,
            Divya
        """, listOf("1. Say sorry and for what", "2. Explain what happened", "3. Show you care", "4. Offer a solution", "5. Ending"),
            listOf("I'm really sorry I...", "It was because...", "I hope...", "Can I make it up to you?"), """
            M|Which sentence explains what happened?|My phone was on silent during a meeting.|I'm really sorry.|Speak soon.|An explanation gives the reason.
            M|Which sentence offers a solution?|I'll call you at eight if that's OK.|I was busy.|Sorry again.|A solution fixes the problem.
            F|I'm really sorry I ___ your birthday.|forgot;missed|Past simple after 'sorry I'.
            F|I hope it wasn't anything ___.|urgent;important|urgent = needing quick action.
            X|Sorry for I am late.|Sorry I'm late.;Sorry for being late.;Sorry that I'm late.|Sorry I'm... / Sorry for + -ing.
            O|Put the apology in order.|Hi Raj,;I'm so sorry I forgot our meeting yesterday.;I wrote the wrong date in my diary.;Can we meet on Friday instead?;Sorry again, Anil|Greeting, apology, reason, solution, ending.
            P|Write a message apologising to a friend because you broke a book you borrowed. Explain and offer a solution.|Hi Kavya, I'm really sorry, but I damaged the book you lent me. I left it near the window and it got wet in the rain. I'll buy you a new copy this weekend. Sorry again!|35|sorry:sorry,apologise
            P|Write a message to your teacher apologising for missing a class. Give a reason and ask about homework.|Dear Mrs Iyer, I'm sorry I missed the class on Tuesday. I had a high fever. Could you tell me what the homework is? Thank you.|25|sorry:sorry,apologise
            """),
        A2Write("holiday-postcard", "A holiday message", "Describe where you are, what you've done and how you feel", """
            Hi Mum and Dad,
            Greetings from Munnar! We arrived on Tuesday and we're staying in a small homestay surrounded by tea gardens.
            Yesterday we walked to a waterfall, and today we visited a tea factory. The weather is cool and misty, and the views are amazing.
            The food is delicious, but a bit spicy for Arjun!
            We're coming home on Sunday.
            Love,
            Sita
        """, listOf("1. Where you are", "2. Where you're staying", "3. What you've done (past simple)", "4. Weather and food", "5. When you're coming home"),
            listOf("Greetings from...", "We're staying in...", "Yesterday we...", "The weather is...", "We're coming home on..."), """
            M|Which sentence describes past activities?|Yesterday we walked to a waterfall.|We're coming home on Sunday.|The weather is cool.|Past simple for what you did.
            M|Which tense is best for future arrangements?|We're coming home on Sunday.|We came home on Sunday.|We come home on Sunday yesterday.|Present continuous for fixed plans.
            F|Greetings ___ Goa!|from|Greetings from + place.
            F|We're ___ in a hotel near the beach.|staying|stay in a hotel.
            X|Yesterday we have visited the fort.|Yesterday we visited the fort.|Past simple with 'yesterday'.
            O|Put the message in order.|Hi Ravi,;Greetings from Jaipur!;We're staying in an old palace hotel.;Yesterday we rode an elephant at Amber Fort.;See you next week, Anu|Greeting, place, hotel, activity, ending.
            P|Write a holiday message to a friend: where you are, where you're staying, two things you did and the weather.|Hi Neha, greetings from Goa! We're staying in a small hotel near Baga beach. Yesterday we swam in the sea, and today we visited an old church. It's hot and sunny every day. See you soon!|30|past:visited,went,saw,swam,walked,ate
            P|Write a short message to your family from a trip to a city. Say what you liked and when you're coming back.|Hi Mum, I'm in Mysore. I visited the palace last night and it was beautiful with all the lights. The food is great too. I'm coming back on Monday morning. Love, Kiran|30
            """),
        A2Write("news-email", "Sharing news with a friend", "Tell someone your news and ask about theirs", """
            Hi Arjun,
            How are you? Sorry I haven't written for ages!
            I've got some big news: I've got a new job! I'm going to work as a designer for a start-up in Bengaluru. I start next month, so I'm moving there in two weeks.
            I'm excited but also a bit nervous because I don't know anyone in the city.
            What about you? Did you finish your exams?
            Write soon,
            Kavya
        """, listOf("1. Greeting and a friendly question", "2. Your news (present perfect)", "3. Details and plans (going to / present continuous)", "4. Your feelings", "5. Ask about them"),
            listOf("I've got some big news:", "I'm going to...", "I'm excited but also...", "What about you?"), """
            M|Which sentence introduces news?|I've got some big news: I've passed my driving test!|How are you?|Write soon.|Use 'I've got some news' and the present perfect.
            M|Which sentence shows feelings?|I'm excited but also a bit nervous.|I start next month.|Hi Arjun.|Feelings make the email personal.
            F|Sorry I haven't ___ for ages!|written|haven't + past participle.
            F|I'm ___ to start a new course next week.|going|going to + verb.
            X|I have get a new job.|I have got a new job.;I've got a new job.|have + got (past participle).
            O|Put the email in order.|Hi Sita,;How are you?;Guess what? We've bought a new flat!;We're moving next month.;What's new with you?|Greeting, question, news, plan, question.
            P|Write an email to a friend telling them some news (a new job, course or home). Give details and ask about them.|Hi Meena, how are you? I've got some exciting news: I've joined a cooking course! It's every Saturday, and I'm learning to make Italian food. I'm loving it. What about you? How's your new job? Write soon, Divya|30|news:I've,news,guess
            P|Write a short message telling your cousin about a family event that happened last week.|Hi Ravi, guess what? Our grandfather turned eighty last week! We had a big party, and all the family came. He was so happy. We missed you! When are you coming home?|30
            """),
        A2Write("asking-favour", "Asking for a favour", "Ask politely, explain why and thank in advance", """
            Hi Sneha,
            I hope you're well. I've got a small favour to ask.
            I'm going to my sister's wedding next weekend, and I'll be away from Friday to Monday. Could you water my plants while I'm away? I'll leave the key with the security guard.
            I'd really appreciate it. Of course, I'm happy to do the same for you any time!
            Thanks a lot,
            Pooja
        """, listOf("1. Greeting", "2. Say you have a favour to ask", "3. Explain the situation", "4. Ask clearly (Could you...?)", "5. Thank them and offer something back"),
            listOf("I've got a small favour to ask.", "Could you... while I'm away?", "I'd really appreciate it.", "I'm happy to do the same for you."), """
            M|Which is the most polite request?|Could you water my plants while I'm away?|Water my plants.|You will water my plants.|Could you...? is polite.
            M|Which sentence thanks someone in advance?|I'd really appreciate it.|I'm going away.|My plants are in the kitchen.|I'd appreciate it = thank you for doing it.
            F|I've got a small ___ to ask.|favour;favor|ask a favour.
            F|Could you feed my cat ___ I'm away?|while;when|while = during the time.
            X|Can you please to help me?|Can you please help me?;Could you please help me?|Can/Could you + base verb.
            O|Put the message in order.|Hi Ram,;I've got a favour to ask.;My car is at the garage this week.;Could you give me a lift to work tomorrow?;Thanks a lot!|Greeting, favour, situation, request, thanks.
            P|Write a message asking a neighbour to collect a parcel for you. Explain why and thank them.|Hi Mrs Rao, I've got a small favour to ask. A parcel is coming tomorrow, but I'll be at work all day. Could you collect it for me? I'd really appreciate it. Thanks a lot, Pooja|35|request:could,would,can
            P|Write a message asking a classmate to share their notes from a class you missed.|Hi Anil, I missed the lecture on Monday because I was ill. Could you send me your notes? I'd really appreciate it. Thanks!|15|request:could,would,can
            """),
        A2Write("giving-directions", "Giving directions in a message", "Explain clearly how to get to your home", """
            Hi Ravi,
            Here's how to get to my flat from the metro station.
            Take Exit 2 and turn right. Walk straight for about five minutes until you see a big temple. Turn left after the temple. My building is the third one on the right. It's called Lotus Apartments, and it's blue.
            I'm on the fourth floor, flat 402. Call me when you're outside.
            See you at seven!
            Anu
        """, listOf("1. Starting point", "2. Steps in order (first, then, after that)", "3. Landmarks", "4. The building and flat", "5. What to do when they arrive"),
            listOf("Take Exit 2 and turn right.", "Walk straight until you see...", "It's the third building on the right.", "Call me when you're outside."), """
            M|Which sentence uses a landmark?|Turn left after the big temple.|Walk for five minutes.|Call me.|Landmarks help people find the way.
            M|What should come first in directions?|The starting point|The flat number|The ending|Start from where they begin.
            F|Walk straight ___ you see a bank.|until;till|until = up to the time when.
            F|My building is the third one ___ the right.|on|on the right/left.
            X|Go straight and take the left.|Go straight and turn left.|turn left/right.
            O|Put the directions in order.|Get off the bus at the post office.;Cross the road.;Walk past the school.;My house is the white one next to the park.|Start, step, step, destination.
            P|Write directions from the bus stop to your home for a friend who is visiting. Use at least two landmarks.|Get off at the City Bus Stop. Walk towards the big supermarket and turn right. Go straight until you see a pharmacy. My house is opposite the pharmacy. It has a green gate. Call me when you arrive!|30|directions:left,right,straight,opposite
            P|Write a short message telling a colleague how to find the meeting room in your office.|Take the lift to the third floor. Turn left and go past the kitchen. The meeting room is the last door on the right.|20|directions:left,right,straight,past
            """),
        A2Write("note-flatmate", "A note to a flatmate or family member", "Leave clear information and requests", """
            Hi Tanvi,
            I've gone to the market and I'll be back at about six.
            The electrician is coming at four to fix the fan. Could you let him in? The money for him is on the table (three hundred rupees).
            Also, there's some dal in the fridge if you're hungry.
            Thanks!
            Neha
        """, listOf("1. Where you are and when you'll be back", "2. Important information", "3. A clear request", "4. Anything extra (food, keys)", "5. Short ending"),
            listOf("I've gone to... and I'll be back at...", "Could you...?", "The money is on the table.", "There's some... in the fridge."), """
            M|Which sentence tells someone where you are?|I've gone to the market.|Could you let him in?|Thanks!|Present perfect: I've gone to...
            M|What is the main purpose of a note like this?|To give information and ask for help|To tell a story|To complain|Notes are short and practical.
            F|I'll be ___ at about six.|back|be back = return.
            F|Could you ___ him in?|let|let someone in = open the door for them.
            X|I have went to the bank.|I have gone to the bank.;I've gone to the bank.|have + gone.
            O|Put the note in order.|Hi Mum,;I've gone to the gym.;I'll be back by eight.;Please don't wait for me for dinner.;Love, Raj|Greeting, where, when, request, ending.
            P|Write a note to your flatmate: you've gone out, a delivery is coming, and ask them to collect it.|Hi Tanvi, I've gone to my cousin's house and I'll be back at nine. A parcel is coming this afternoon. Could you collect it for me? It's already paid for. Thanks! Neha|30|request:could,can,please
            P|Write a note to a family member asking them to do two things while you're out.|Hi Dad, I've gone to the doctor and I'll be back at twelve. Could you call the gas agency to book a cylinder? Also, please take the clothes off the line if it rains. Thanks, Priya|30
            """),
        A2Write("congratulations-card", "A congratulations message", "Congratulate someone and add a personal touch", """
            Dear Rahul,
            Congratulations on your promotion! You really deserve it. I know how hard you've worked this year, especially on the new project.
            I'm sure you'll be a great team leader. Everyone respects you.
            Let's celebrate soon. Dinner's on me!
            Best wishes,
            Kiran
        """, listOf("1. Congratulations on + what", "2. Why they deserve it", "3. A good wish for the future", "4. Suggest celebrating", "5. Ending"),
            listOf("Congratulations on...!", "You really deserve it.", "I'm sure you'll...", "Let's celebrate soon."), """
            M|Which sentence gives a reason they deserve success?|I know how hard you've worked this year.|Let's celebrate soon.|Best wishes.|Show you know their effort.
            M|Which is a good wish for the future?|I'm sure you'll be a great team leader.|Congratulations!|Dinner's on me.|I'm sure you'll... wishes success.
            F|Congratulations ___ passing your driving test!|on|congratulations on + noun or -ing.
            F|You really ___ it.|deserve|deserve = have earned.
            X|Congratulation for your wedding!|Congratulations on your wedding!|Congratulations (plural) + on.
            O|Put the message in order.|Dear Meena,;Congratulations on passing your exams!;All those late nights were worth it.;I'm sure you'll be a wonderful doctor.;Love, Anu|Greeting, congratulations, effort, future wish, ending.
            P|Write a congratulations message to a friend who has got married. Add a personal wish.|Dear Sita and Arjun, congratulations on your wedding! It was a beautiful day, and you both looked so happy. I wish you a lifetime of love and laughter. Best wishes, Kavya|30|congratulations:congratulations
            P|Write a message congratulating a colleague who won an award at work.|Hi Ravi, congratulations on the Employee of the Year award! You really deserve it after all your hard work on the new app. Let's celebrate on Friday. Best, Neha|20|congratulations:congratulations
            """),
    )
}
