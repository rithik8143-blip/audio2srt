package com.rithik.englishmastery.core.content.a2

/** A2 listening lessons 21–30: homes, services, free time and health. */
internal object A2Listening3 {
    val all = listOf(
        A2Listen("homes", "Describing homes", "Rooms, furniture and what people like about their home",
            "Listen for the number of rooms, where things are and what people like or don't like about their home.",
            listOf("We've got a small flat with two bedrooms.", "The best thing is the big balcony."), """
            D|Our flat is on the third floor.
            D|There are two bedrooms and a small kitchen.
            D|The living room gets a lot of sunlight.
            D|We don't have a garden, but we have a balcony.
            D|The house is very close to my office.
            L|We live in a three-bedroom house.|We live in a ___-bedroom house.|three;3|Listen for the number.
            L|The kitchen is next to the dining room.|The kitchen is next to the ___ room.|dining|Listen for the room.
            L|The worst thing is that there's no lift.|The worst thing is that there's no ___.|lift|Listen for the problem.
            L|We moved here five years ago.|We moved here ___ years ago.|five;5|Listen for the time.
            Q|I love my new flat. It's small, but it's in a quiet street, and I can walk to work in ten minutes.|What does the speaker like?|It's quiet and close to work.|It's very big.|It has a garden.|'in a quiet street, and I can walk to work'.
            Q|Our house is old, so it's cool in summer, but the roof leaks when it rains heavily.|What is the problem with the house?|The roof leaks.|It's too hot.|It's too small.|'the roof leaks when it rains heavily'.
            Q|We've just bought a new sofa for the living room, and next month we're going to paint the bedroom blue.|What will they do next month?|Paint the bedroom|Buy a sofa|Move house|'next month we're going to paint the bedroom blue'.
            Q|I share a flat with two friends. We each have our own bedroom, but we share the kitchen and bathroom.|What do the friends share?|The kitchen and bathroom|Their bedrooms|Nothing|'we share the kitchen and bathroom'.
            Q|My favourite room is the study. It's full of books, and there's a big window where I sit and read.|What is the speaker's favourite room?|The study|The kitchen|The bedroom|'My favourite room is the study.'
            Q|We'd like to move to a bigger house because we're going to have a baby in June.|Why do they want a bigger house?|They're going to have a baby.|They have more furniture.|Their parents are moving in.|'we're going to have a baby in June'.
            """),
        A2Listen("renting", "Renting a flat", "Rent, deposits, rules and visits",
            "When renting, listen for the rent, the deposit, what's included (water, maintenance) and rules like 'no pets'.",
            listOf("The rent is fifteen thousand a month.", "The deposit is two months' rent."), """
            D|Is the flat still available?
            D|How much is the rent?
            D|Are bills included in the rent?
            D|Can I come and see the flat this evening?
            D|When can I move in?
            L|The rent is eighteen thousand rupees a month.|The rent is ___ thousand rupees a month.|eighteen;18|Listen for the rent.
            L|The deposit is three months' rent.|The deposit is ___ months' rent.|three;3|Listen for the number.
            L|Maintenance is two thousand extra.|Maintenance is ___ thousand extra.|two;2|Listen for the number.
            L|You can move in on the first of next month.|You can move in on the ___ of next month.|first;1st|Listen for the date.
            Q|Hello, I'm calling about the flat on Park Road. Is it still available? — Yes, it is. Would you like to see it? — Yes, please. Is tomorrow at five OK?|When will the caller see the flat?|Tomorrow at five|Today at five|This evening|'Is tomorrow at five OK?'
            Q|The rent includes water, but you pay for electricity separately.|What does the tenant pay separately?|Electricity|Water|Maintenance|'you pay for electricity separately'.
            Q|Sorry, the owner doesn't allow pets, and he prefers families.|What doesn't the owner allow?|Pets|Families|Visitors|'the owner doesn't allow pets'.
            Q|The flat is semi-furnished. There are beds, wardrobes and fans, but no sofa or fridge.|What is NOT in the flat?|A fridge|Beds|Fans|'but no sofa or fridge'.
            Q|I like the flat, but the rent is a bit high. Could you accept sixteen thousand instead of seventeen?|What does the speaker want?|Lower rent|A bigger flat|A shorter contract|'Could you accept sixteen thousand instead of seventeen?'
            Q|The contract is for eleven months. If you want to leave early, you need to give one month's notice.|How much notice must you give?|One month|Eleven months|Two weeks|'you need to give one month's notice'.
            """),
        A2Listen("bank", "At the bank", "Accounts, cards, transfers and problems",
            "At the bank, listen for the service the customer needs, the documents and the time it will take.",
            listOf("I'd like to open a savings account.", "Your new card will arrive in a week."), """
            D|I'd like to open a savings account.
            D|I've lost my debit card.
            D|How long will it take?
            D|Please sign here and here.
            D|You can check your balance on the app.
            L|Your new card will arrive in seven days.|Your new card will arrive in ___ days.|seven;7|Listen for the time.
            L|Please bring your Aadhaar card and a photo.|Please bring your Aadhaar card and a ___.|photo|Listen for the document.
            L|The bank is open from ten to four.|The bank is open from ten to ___.|four;4|Listen for the time.
            L|There is no charge for this service.|There is no ___ for this service.|charge|Listen for the word.
            Q|I've lost my card. — Don't worry. I'll block it now so nobody can use it, and we'll send you a new one.|What will the clerk do first?|Block the card|Send a new card|Close the account|'I'll block it now'.
            Q|I'd like to send money to my brother in Dubai. — For international transfers, please go to counter five.|Where should the customer go?|Counter five|Counter two|The ATM|'please go to counter five'.
            Q|The ATM took my card and didn't give it back. — I'm sorry. Machines sometimes do that. We'll get it out for you this afternoon.|What happened?|The ATM kept the card.|The ATM gave no money.|The card was stolen.|'The ATM took my card and didn't give it back.'
            Q|To get a loan, we need your last three months' salary slips and your PAN card.|How many months of salary slips are needed?|Three|Six|One|'your last three months' salary slips'.
            Q|Your account has been inactive for two years, so you need to update your details before you can use it.|Why does the customer need to update details?|The account has been inactive.|The card is new.|The bank has moved.|'Your account has been inactive for two years.'
            Q|You can also do this online. Just download our app, log in and choose 'Transfer'.|What should you choose in the app?|Transfer|Balance|Settings|'choose Transfer'.
            """),
        A2Listen("courier", "Post office and couriers", "Sending parcels, prices and delivery times",
            "Listen for where the parcel is going, how heavy it is, the price and how long it will take.",
            listOf("How much does it cost to send this to Delhi?", "It will arrive in three to four days."), """
            D|I'd like to send this parcel to Kolkata.
            D|How long will it take to arrive?
            D|Could you weigh this for me, please?
            D|Can I track the parcel online?
            D|Please write the address clearly.
            L|By speed post it will take two days.|By speed post it will take ___ days.|two;2|Listen for the time.
            L|The parcel weighs one and a half kilos.|The parcel weighs one and a ___ kilos.|half|Listen for the weight.
            L|That will be two hundred and sixty rupees.|That will be ___ rupees.|260;two hundred and sixty|Listen for the price.
            L|Your tracking number is on the receipt.|Your tracking number is on the ___.|receipt|Listen for where.
            Q|Normal post takes about a week and costs eighty rupees. Express takes two days and costs two hundred.|How long does express take?|Two days|A week|One day|'Express takes two days'.
            Q|I'm sorry, we can't send liquids or batteries by air.|What can't be sent by air?|Liquids and batteries|Books|Clothes|'we can't send liquids or batteries by air'.
            Q|Your parcel couldn't be delivered because nobody was at home. You can collect it from our office until Saturday.|Why wasn't the parcel delivered?|Nobody was at home.|The address was wrong.|It was too heavy.|'because nobody was at home'.
            Q|Is this a gift? — Yes, it's a birthday present for my niece in London. — Then please fill in this customs form.|Who is the parcel for?|The niece|The nephew|The sister|'a birthday present for my niece in London'.
            Q|The delivery boy will call you thirty minutes before he arrives.|When will the delivery boy call?|Thirty minutes before he arrives|When he is outside|The day before|'thirty minutes before he arrives'.
            Q|If you want insurance for the parcel, it's an extra fifty rupees.|What costs an extra fifty rupees?|Insurance|Express delivery|A box|'If you want insurance... it's an extra fifty rupees.'
            """),
        A2Listen("hobbies", "Hobbies and free time", "What people enjoy, how often and how long",
            "Listen for the hobby, how often people do it (twice a week), how long (for three years) and why they enjoy it.",
            listOf("I've been learning the guitar for two years.", "I go swimming twice a week."), """
            D|In my free time I like reading novels.
            D|I've been playing the guitar for three years.
            D|I go to a dance class on Tuesdays.
            D|My brother is really into photography.
            D|I'd like to learn to paint.
            L|I go running three times a week.|I go running ___ times a week.|three;3|Listen for how often.
            L|I started playing chess when I was eight.|I started playing chess when I was ___.|eight;8|Listen for the age.
            L|Gardening helps me relax after work.|Gardening helps me ___ after work.|relax|Listen for the reason.
            L|She collects old coins from different countries.|She collects old ___.|coins|Listen for what she collects.
            Q|What do you do in your free time? — I love cooking. Every Sunday I try a new recipe from a different country.|How often does the speaker try a new recipe?|Every Sunday|Every day|Once a month|'Every Sunday I try a new recipe'.
            Q|I used to play cricket a lot, but now I don't have time. I just watch it on TV.|What does the speaker do now?|Watches cricket on TV|Plays cricket every week|Coaches a team|'now I don't have time. I just watch it on TV'.
            Q|I joined a photography club last year. We go out every month and take photos of birds near the lake.|What do they photograph?|Birds|Buildings|People|'take photos of birds near the lake'.
            Q|My hobby is playing the tabla. I practise for an hour every evening, and my neighbours don't mind!|When does the speaker practise?|Every evening|Every morning|At weekends|'I practise for an hour every evening'.
            Q|I'm not very sporty. I prefer quiet hobbies like reading and doing puzzles.|What kind of hobbies does the speaker prefer?|Quiet ones|Sports|Outdoor activities|'I prefer quiet hobbies'.
            Q|I've always wanted to learn to swim, so I'm starting lessons next month.|What will the speaker start next month?|Swimming lessons|Dance classes|Guitar lessons|'I'm starting lessons next month'.
            """),
        A2Listen("sports", "Sports and matches", "Scores, results and how people feel about sport",
            "Listen for teams, scores, who won and short comments about the match.",
            listOf("India won by six wickets.", "It finished two all."), """
            D|Did you watch the match last night?
            D|Our team won by three goals.
            D|It was a really exciting game.
            D|He scored a goal in the last minute.
            D|I play badminton with my friends every weekend.
            L|India won by five wickets.|India won by ___ wickets.|five;5|Listen for the number.
            L|The final score was two one.|The final score was two ___.|one;1|Listen for the score.
            L|The match starts at half past seven.|The match starts at half past ___.|seven;7|Listen for the time.
            L|She won a gold medal in swimming.|She won a gold medal in ___.|swimming|Listen for the sport.
            Q|Did you see the game? — Yes! We were losing until the last ten minutes, but then we scored twice and won.|How did the team win?|They scored twice in the last ten minutes.|The other team didn't come.|They were winning all the time.|'then we scored twice and won'.
            Q|The match was cancelled because of heavy rain. It will be played next Sunday.|Why was the match cancelled?|Heavy rain|A player was hurt|No one came|'because of heavy rain'.
            Q|I'm not playing football this month. I hurt my knee last week, and the doctor told me to rest.|Why isn't the speaker playing?|He hurt his knee.|He is too busy.|His team lost.|'I hurt my knee last week'.
            Q|Saina played really well in the first game, but she was tired in the second and lost.|What happened in the second game?|She was tired and lost.|She won easily.|She didn't play.|'she was tired in the second and lost'.
            Q|Our school team has won five matches this season and lost only one.|How many matches has the team lost?|One|Five|Six|'lost only one'.
            Q|Tickets for the final cost between five hundred and five thousand rupees, and they sold out in one hour.|How quickly did tickets sell out?|In one hour|In one day|In five hours|'they sold out in one hour'.
            """),
        A2Listen("films", "Films and TV", "Talking about films, shows and opinions",
            "When people talk about films, listen for the type of film, who is in it and their opinion: was it good, boring, scary or funny?",
            listOf("It's a comedy about two brothers.", "The story was great, but it was too long."), """
            D|Have you seen the new film yet?
            D|It was much better than I expected.
            D|I don't usually watch horror films.
            D|The ending was really surprising.
            D|What's your favourite TV show?
            L|It's a comedy about a family in Chennai.|It's a ___ about a family in Chennai.|comedy|Listen for the type of film.
            L|The film is almost three hours long.|The film is almost ___ hours long.|three;3|Listen for the length.
            L|The show starts at nine on Fridays.|The show starts at nine on ___.|Fridays|Listen for the day.
            L|The music was beautiful, but the story was boring.|The story was ___.|boring|Listen for the opinion.
            Q|How was the film? — The actors were great, but it was too long. I almost fell asleep in the second half.|What was the problem with the film?|It was too long.|The actors were bad.|It was too scary.|'it was too long'.
            Q|I never watch horror films. They give me bad dreams.|Why doesn't the speaker watch horror films?|They give him bad dreams.|They are boring.|They are too long.|'They give me bad dreams.'
            Q|I've watched all three seasons of the show. I'm waiting for the fourth, which comes out in May.|When does the fourth season come out?|In May|Next week|In March|'which comes out in May'.
            Q|Shall we watch a film tonight? — Sure, but nothing sad, please. I want something funny.|What kind of film does the second speaker want?|Something funny|A sad film|A horror film|'I want something funny.'
            Q|The book was much better than the film. In the film, they changed the ending.|What did the speaker think?|The book was better.|The film was better.|They were the same.|'The book was much better than the film.'
            Q|This film has won three awards, including best actress. Everyone says it's wonderful.|How many awards has the film won?|Three|One|Five|'This film has won three awards'.
            """),
        A2Listen("concerts", "Music and concerts", "Tickets, events and musical tastes",
            "Listen for the type of music, the event details (date, place, price) and what people thought of it.",
            listOf("The concert is at the stadium on Saturday.", "Tickets start at eight hundred rupees."), """
            D|What kind of music do you like?
            D|I've got two tickets for the concert.
            D|The singer was amazing.
            D|The concert started an hour late.
            D|I listen to music on the way to work.
            L|The concert is on the twenty-first of March.|The concert is on the ___ of March.|twenty-first;21st|Listen for the date.
            L|Tickets cost one thousand five hundred rupees.|Tickets cost ___ rupees.|1500;1,500;one thousand five hundred|Listen for the price.
            L|I mostly listen to old Hindi songs.|I mostly listen to old ___ songs.|Hindi|Listen for the language.
            L|The doors open at six, and the show begins at seven.|The show begins at ___.|seven;7|Listen for the time.
            Q|Are you coming to the concert? — I can't. The tickets are too expensive for me this month.|Why can't the friend go?|The tickets are too expensive.|She is busy.|She doesn't like the singer.|'The tickets are too expensive for me this month.'
            Q|It was a great concert, but it was so crowded that we couldn't see the stage.|What was the problem?|It was too crowded to see the stage.|The music was too loud.|It was too short.|'so crowded that we couldn't see the stage'.
            Q|My daughter is learning Carnatic music. She has a class twice a week and practises every morning.|How often does the daughter have class?|Twice a week|Every morning|Once a week|'She has a class twice a week'.
            Q|I don't really like loud music. I prefer listening to the flute or the veena when I'm working.|What does the speaker prefer?|Quiet instrumental music|Loud music|Rock music|'I prefer listening to the flute or the veena'.
            Q|Because of the rain, tonight's open-air concert will move to the City Hall. The start time is the same.|What has changed?|The place|The time|The date|'will move to the City Hall. The start time is the same.'
            Q|I learned the guitar from online videos. It took me about a year to play my first full song.|How did the speaker learn the guitar?|From online videos|With a teacher|At school|'I learned the guitar from online videos.'
            """),
        A2Listen("recipes", "Food and recipes", "Ingredients, quantities and cooking steps",
            "Recipes have quantities (two cups, a spoon) and steps in order (first, then, after five minutes). Listen for both.",
            listOf("Add two cups of water and a pinch of salt.", "Cook it for ten minutes on a low flame."), """
            D|First, wash the rice two or three times.
            D|Cut the onions into small pieces.
            D|Add a little salt and some chilli powder.
            D|Cook it on a low flame for ten minutes.
            D|Serve it hot with chapatis.
            L|Add two cups of water.|Add ___ cups of water.|two;2|Listen for the quantity.
            L|Fry the onions until they are golden brown.|Fry the onions until they are golden ___.|brown|Listen for the colour.
            L|Leave the dough to rest for thirty minutes.|Leave the dough to rest for ___ minutes.|thirty;30|Listen for the time.
            L|You need half a kilo of tomatoes.|You need half a kilo of ___.|tomatoes|Listen for the ingredient.
            Q|To make lemon rice, you need cooked rice, lemon juice, peanuts, curry leaves and a little turmeric.|Which is NOT an ingredient?|Potatoes|Peanuts|Curry leaves|The ingredients are rice, lemon juice, peanuts, curry leaves and turmeric.
            Q|Don't add the coriander at the beginning. Put it on top just before you serve the dish.|When should you add the coriander?|Just before serving|At the beginning|In the middle|'Put it on top just before you serve the dish.'
            Q|If the curry is too spicy, add a little yoghurt or coconut milk.|What can you do if the curry is too spicy?|Add yoghurt or coconut milk|Add more chilli|Cook it longer|'add a little yoghurt or coconut milk'.
            Q|Bake the cake at one hundred and eighty degrees for about forty minutes.|How long should you bake the cake?|About forty minutes|One hundred and eighty minutes|Fourteen minutes|'for about forty minutes'.
            Q|My grandmother never measures anything. She just looks and tastes, and it's always perfect.|How does the grandmother cook?|Without measuring|With exact measurements|From a book|'She never measures anything.'
            Q|Soak the chickpeas in water overnight. In the morning, cook them in a pressure cooker for twenty minutes.|What should you do overnight?|Soak the chickpeas|Cook the chickpeas|Fry the onions|'Soak the chickpeas in water overnight.'
            """),
        A2Listen("fitness", "Health and fitness", "Exercise routines, habits and advice",
            "Listen for how often people exercise, what they eat and the advice they give or get.",
            listOf("I walk for forty minutes every morning.", "You should drink more water."), """
            D|I try to walk for thirty minutes every day.
            D|I've stopped drinking sugary drinks.
            D|You should get more sleep.
            D|I joined a gym near my office.
            D|Yoga has really helped my back.
            L|I go to the gym four times a week.|I go to the gym ___ times a week.|four;4|Listen for how often.
            L|I've lost five kilos in three months.|I've lost ___ kilos.|five;5|Listen for the number.
            L|My doctor told me to eat less sugar.|My doctor told me to eat less ___.|sugar|Listen for the advice.
            L|She drinks three litres of water a day.|She drinks ___ litres of water a day.|three;3|Listen for the number.
            Q|I used to sit at my desk all day, but now I take a short walk every hour. I feel much better.|What does the speaker do now?|Takes a short walk every hour|Goes to the gym every day|Works standing up|'now I take a short walk every hour'.
            Q|I started running last year. At first I could only run one kilometre, but now I can run ten.|How far could the speaker run at first?|One kilometre|Ten kilometres|Five kilometres|'At first I could only run one kilometre'.
            Q|You look tired. — I know. I've been sleeping only five hours a night because of work.|Why is the speaker tired?|She's been sleeping only five hours.|She's been running a lot.|She's ill.|'I've been sleeping only five hours a night'.
            Q|My trainer says that food is more important than exercise for losing weight.|What does the trainer say?|Food is more important than exercise.|Exercise is more important than food.|Both are not important.|'food is more important than exercise'.
            Q|Before you start exercising, always warm up for five or ten minutes. It helps you avoid injuries.|Why should you warm up?|To avoid injuries|To lose weight|To run faster|'It helps you avoid injuries.'
            Q|I've stopped eating fried food at night, and I sleep much better now.|What has the speaker stopped doing?|Eating fried food at night|Drinking coffee|Exercising at night|'I've stopped eating fried food at night'.
            """),
    )
}
