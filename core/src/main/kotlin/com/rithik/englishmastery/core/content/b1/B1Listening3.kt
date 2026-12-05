package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening lessons 21–30: health and wellbeing. */
internal object B1Listening3 {
    val all = listOf(
        A2Listen("doctor-visit", "At the doctor's", "Describing symptoms and understanding advice",
            "At the doctor's, listen for the symptoms, how long the patient has had them, what the doctor thinks the problem is and the instructions for medicine.",
            listOf("I've had a sore throat for three days.", "Take one tablet twice a day after meals."), """
            D|I've had a terrible headache since yesterday morning.
            D|Have you got a temperature or any other symptoms?
            D|It's probably just a virus, nothing serious.
            D|Take this medicine three times a day after meals.
            D|If the pain gets worse, make another appointment straight away.
            L|I've been coughing for about five days.|I've been coughing for about ___ days.|five;5|Listen for how long.
            L|My back hurts when I bend down.|My ___ hurts when I bend down.|back|Listen for the body part.
            L|You should drink plenty of water and get some rest.|You should drink plenty of water and get some ___.|rest|Listen for the advice.
            L|Take the first tablet before breakfast and the second one at bedtime.|Take the second one at ___.|bedtime|Listen for when.
            Q|So what seems to be the problem? — I've had a high temperature for two days, and I feel very tired. My whole body aches. — It sounds like flu. There's a lot of it around at the moment.|What does the doctor think the problem is?|Flu|A broken bone|Food poisoning|'It sounds like flu.'
            Q|These antibiotics are for the infection. Take one every eight hours, and make sure you finish the whole packet, even if you feel better after a few days.|What is important about the antibiotics?|Finish the whole packet.|Take them only when you feel ill.|Take them with milk.|'make sure you finish the whole packet, even if you feel better'.
            Q|I hurt my ankle playing football yesterday. It's swollen, and I can't put any weight on it. — Let me have a look. I don't think it's broken, but we'll do an X-ray to be sure.|Why will they do an X-ray?|To check whether the ankle is broken|Because the patient asked|To check the knee|'I don't think it's broken, but we'll do an X-ray to be sure.'
            Q|Your blood pressure is a little high. It's not dangerous yet, but you need to make some changes: less salt, more exercise and try to reduce stress. Come back in three months and we'll check it again.|When should the patient come back?|In three months|Next week|In one year|'Come back in three months.'
            Q|I've been sleeping very badly for weeks. I wake up at three every morning and can't get back to sleep. — Are you worried about anything? — Well, I've just started a new job, and it's quite stressful.|What might be causing the sleep problem?|Stress from a new job|Too much coffee|A noisy neighbour|'I've just started a new job, and it's quite stressful.'
            Q|You don't need medicine for this. It's a cold, and it will go away on its own in about a week. Drink warm liquids, rest, and if your temperature goes above thirty-nine, call me.|When should the patient call the doctor?|If the temperature goes above thirty-nine|If the cold lasts two days|Every morning|'if your temperature goes above thirty-nine, call me'.
            """),
        A2Listen("pharmacy", "At the pharmacy", "Asking for advice and understanding instructions",
            "Pharmacists ask questions before giving medicine: Who is it for? How old? Any allergies? Listen for dosage, timing and warnings (side effects, food, alcohol).",
            listOf("Is it for you or for a child?", "This may make you feel sleepy, so don't drive."), """
            D|Do you have anything for a sore throat?
            D|Is the medicine for you or for a child?
            D|Are you allergic to any medicines?
            D|This may make you feel sleepy, so don't drive after taking it.
            D|You'll need a prescription from your doctor for that.
            L|Take two spoons of the syrup every six hours.|Take two spoons every ___ hours.|six;6|Listen for how often.
            L|Don't take more than eight tablets in twenty-four hours.|Don't take more than ___ tablets in twenty-four hours.|eight;8|Listen for the maximum.
            L|Keep the cream in a cool, dry place.|Keep the cream in a cool, ___ place.|dry|Listen for where to keep it.
            L|These tablets should be taken with food.|These tablets should be taken with ___.|food|Listen for how to take them.
            Q|I've got a bad cough. Can you recommend something? — Is it a dry cough or a chesty cough? — Dry, I think. It's worse at night. — Then try this syrup. It'll help you sleep, too.|When is the cough worse?|At night|In the morning|After eating|'It's worse at night.'
            Q|I'm sorry, but I can't sell you these antibiotics without a prescription. You'll need to see a doctor first. There's a clinic just two doors down the road.|Why can't the pharmacist sell the antibiotics?|The customer has no prescription.|They are out of stock.|The customer is too young.|'I can't sell you these antibiotics without a prescription.'
            Q|This cream is for the insect bites. Put a thin layer on the skin twice a day. If the bites become very red or painful, or if you get a fever, see a doctor.|When should the customer see a doctor?|If the bites become very red or painful|If the cream finishes|After two days|'If the bites become very red or painful… see a doctor.'
            Q|Is this safe for my daughter? She's four. — No, this one is for adults only. For children under twelve, you need the children's version. It's on the top shelf, the pink box.|What is the problem with the first medicine?|It is only for adults.|It is too expensive.|It tastes bad.|'this one is for adults only'.
            Q|These tablets can upset your stomach, so take them after a meal, not on an empty stomach. And don't drink alcohol while you're taking them.|Why should the tablets be taken after a meal?|They can upset your stomach.|They work faster.|They taste better.|'These tablets can upset your stomach'.
            Q|I've been taking these vitamins for a month, but I don't feel any different. — Vitamins don't work immediately. Give it at least three months. But if you're always tired, it might be worth having a blood test.|What does the pharmacist suggest if the customer is always tired?|Having a blood test|Taking more vitamins|Sleeping less|'it might be worth having a blood test'.
            """),
        A2Listen("fitness-trainer", "Advice from a fitness trainer", "Exercise plans and healthy habits",
            "Trainers give advice and explain reasons. Listen for how often, how long and how hard to exercise, and for warnings about common mistakes.",
            listOf("Start with three sessions a week.", "Don't forget to warm up first."), """
            D|Always warm up for five to ten minutes before you start.
            D|Start slowly and increase the time every week.
            D|Drink water before, during and after exercise.
            D|Listen to your body and stop if something hurts.
            D|Rest days are just as important as training days.
            L|Try to do at least thirty minutes of exercise five days a week.|At least thirty minutes ___ days a week.|five;5|Listen for how many days.
            L|Strength training twice a week helps protect your bones.|Strength training helps protect your ___.|bones|Listen for what it protects.
            L|Stretch for a few minutes after every session.|___ for a few minutes after every session.|Stretch|Listen for the action.
            L|Walking is one of the best exercises for beginners.|Walking is one of the best exercises for ___.|beginners|Listen for who.
            Q|A lot of people start the new year by going to the gym every day. By February, most of them have stopped. It's much better to start with three short sessions a week and build a habit.|Why do many people stop going to the gym?|They start too intensively.|The gym is too expensive.|They get injured.|'It's much better to start with three short sessions a week and build a habit.'
            Q|The most common mistake I see is people lifting weights that are too heavy. Good form is more important than heavy weight. If you can't do ten repetitions correctly, the weight is too heavy.|What is the most common mistake?|Lifting weights that are too heavy|Not drinking water|Exercising too slowly|'people lifting weights that are too heavy'.
            Q|If you don't have time for the gym, don't worry. Take the stairs instead of the lift, walk or cycle to work and do some squats while you wait for the kettle. Everything counts.|What is the trainer's main message?|Small daily activities count as exercise.|You must go to the gym.|Exercise is a waste of time.|'Everything counts.'
            Q|You should never exercise hard when you have a fever. Your body needs its energy to fight the illness. Wait until you've been well for at least two days, then start gently.|When can you start exercising after a fever?|After being well for at least two days|Immediately|After two weeks|'Wait until you've been well for at least two days'.
            Q|Running is great, but it's hard on your knees if you always run on roads. Try to run on grass or dirt paths when you can, and make sure your shoes are in good condition.|What does the trainer suggest to protect your knees?|Run on grass or dirt paths|Run faster|Stop running|'Try to run on grass or dirt paths'.
            Q|Many people think they need special drinks after exercise. Actually, for most workouts under an hour, water is perfect. Sports drinks are full of sugar and are only useful for very long training sessions.|When are sports drinks useful?|For very long training sessions|For every workout|For beginners|'only useful for very long training sessions'.
            """),
        A2Listen("healthy-eating-radio", "A radio programme about diet", "An expert answering listeners' questions",
            "Radio experts often answer questions with 'It depends…', 'The research suggests…' and 'My advice would be…'. Listen for the question first, then the main answer.",
            listOf("The research suggests that breakfast isn't essential for everyone.", "My advice would be to eat more vegetables."), """
            D|Our first caller today is Rina from Pune.
            D|Is it true that we should eat five meals a day?
            D|The research on this is not completely clear.
            D|My advice would be to eat more vegetables and less processed food.
            D|Thank you for your question, and good luck.
            L|Most adults need about two litres of water a day.|Most adults need about ___ litres of water a day.|two;2|Listen for the amount.
            L|Brown rice contains more fibre than white rice.|Brown rice contains more ___ than white rice.|fibre;fiber|Listen for what it contains.
            L|Try to fill half your plate with vegetables.|Fill ___ your plate with vegetables.|half|Listen for how much.
            L|Eating late at night can affect your sleep.|Eating late at night can affect your ___.|sleep|Listen for what it affects.
            Q|My question is about breakfast. I never feel hungry in the morning. Is it really bad to skip it? — Not necessarily. For most healthy adults, it doesn't matter much when you eat. What matters more is what you eat during the whole day.|What does the expert say about breakfast?|It is not essential for most healthy adults.|Everyone must eat breakfast.|It is the most important meal.|'For most healthy adults, it doesn't matter much when you eat.'
            Q|Is fruit juice healthy? — Fresh fruit is very healthy, but juice is different. When you make juice, you lose most of the fibre and keep the sugar. A glass of juice can have as much sugar as a soft drink. It's better to eat the whole fruit.|Why is juice less healthy than whole fruit?|It loses fibre but keeps the sugar.|It has fewer vitamins.|It is more expensive.|'you lose most of the fibre and keep the sugar'.
            Q|I'm trying to lose weight, so I've stopped eating rice completely. Is that a good idea? — Rice isn't the problem. The problem is usually the amount. Instead of stopping completely, try a smaller portion and add more dal and vegetables.|What does the expert suggest?|Eat smaller portions of rice with more dal and vegetables|Never eat rice again|Eat only fruit|'try a smaller portion and add more dal and vegetables'.
            Q|My children love crisps and biscuits. How can I get them to eat healthier snacks? — Don't keep unhealthy snacks at home. Put fruit and nuts where they can see them. And involve them in cooking — children are much more likely to eat food they've helped to make.|Why should children help with cooking?|They are more likely to eat food they made.|It saves time.|They will become chefs.|'children are much more likely to eat food they've helped to make'.
            Q|Are expensive superfoods really necessary? — No. Many so-called superfoods are just good marketing. Local foods like spinach, guava, amla and lentils are just as nutritious and much cheaper.|What does the expert say about superfoods?|Local foods can be just as nutritious and cheaper.|Everyone should eat them daily.|They cure diseases.|'Local foods… are just as nutritious and much cheaper.'
            Q|How much salt is too much? — The recommendation is no more than five grams a day — that's about one teaspoon. But remember that most salt comes from packaged food, pickles and restaurant meals, not the salt you add yourself.|Where does most salt come from?|Packaged food, pickles and restaurant meals|Salt added at home|Fresh vegetables|'most salt comes from packaged food, pickles and restaurant meals'.
            """),
        A2Listen("sleep-podcast", "A podcast about sleep", "Explanations and practical tips",
            "In podcasts, two hosts often talk informally. Listen for the facts they mention and the practical tips. Notice phrases like 'The thing is…' and 'What surprised me was…'.",
            listOf("What surprised me was how much light affects our sleep.", "The thing is, most of us use our phones in bed."), """
            D|Welcome back to the show. Today we're talking about sleep.
            D|What surprised me most was how important light is.
            D|The thing is, most of us look at our phones in bed.
            D|Try to go to bed and get up at the same time every day.
            D|A short nap after lunch can actually be good for you.
            L|The blue light from screens can stop us feeling sleepy.|The blue light from ___ can stop us feeling sleepy.|screens|Listen for the source.
            L|Experts recommend a bedroom temperature of around eighteen degrees.|A bedroom temperature of around ___ degrees.|eighteen;18|Listen for the temperature.
            L|Caffeine can stay in your body for up to eight hours.|Caffeine can stay in your body for up to ___ hours.|eight;8|Listen for how long.
            L|A nap should be no longer than twenty minutes.|A nap should be no longer than ___ minutes.|twenty;20|Listen for the length.
            Q|So, I tried an experiment last week. No phone for an hour before bed. Instead, I read a paper book. And honestly, I fell asleep much faster. — Really? I don't think I could do that. I always check my messages last thing at night.|What did the first host do in the experiment?|Read a paper book instead of using the phone|Went to bed earlier|Stopped drinking coffee|'No phone for an hour before bed. Instead, I read a paper book.'
            Q|A lot of people drink coffee in the afternoon and then wonder why they can't sleep. If you're sensitive to caffeine, it's best to have your last cup before about two o'clock.|When should sensitive people have their last coffee?|Before about two o'clock|Before going to bed|Before breakfast|'have your last cup before about two o'clock'.
            Q|What about weekends? Is it OK to sleep late? — A little is fine, but if you sleep three or four hours later than usual, it's like giving yourself jet lag. Then Monday morning feels terrible.|What happens if you sleep much later at weekends?|It's like giving yourself jet lag.|You feel more energetic.|You can't sleep at all.|'it's like giving yourself jet lag'.
            Q|If you can't sleep after about twenty minutes, experts say you should get up and do something relaxing in another room, like reading, until you feel sleepy. Lying in bed worrying just makes it worse.|What should you do if you can't sleep after twenty minutes?|Get up and do something relaxing|Stay in bed and wait|Use your phone|'get up and do something relaxing in another room'.
            Q|Exercise helps you sleep better, but timing matters. A hard workout late in the evening can make it difficult to fall asleep for some people. Morning or afternoon exercise is usually better.|When is exercise usually better for sleep?|In the morning or afternoon|Late in the evening|Just before bed|'Morning or afternoon exercise is usually better.'
            Q|My final tip: if you wake up worrying about tomorrow's tasks, keep a notebook next to your bed. Write down what's on your mind, and then let it go until the morning.|Why should you keep a notebook by the bed?|To write down worries and let them go|To record your dreams|To plan your exercise|'Write down what's on your mind, and then let it go until the morning.'
            """),
        A2Listen("gym-induction", "Joining a gym", "Membership options and gym rules",
            "When joining a club, listen for prices, what each option includes, opening hours and rules. Compare the options carefully.",
            listOf("The basic membership includes the gym only.", "The premium option also includes classes and the pool."), """
            D|I'd like some information about membership, please.
            D|We have three different types of membership.
            D|The basic plan includes the gym, but not the classes.
            D|You can cancel at any time with one month's notice.
            D|Please bring a towel and a water bottle.
            L|The basic membership costs one thousand two hundred rupees a month.|It costs one thousand ___ hundred rupees a month.|two;2|Listen for the price.
            L|The gym is open from five in the morning until eleven at night.|The gym is open until ___ at night.|eleven;11|Listen for the closing time.
            L|Students get a fifteen per cent discount.|Students get a ___ per cent discount.|fifteen;15|Listen for the discount.
            L|Your first personal training session is free.|Your first personal training session is ___.|free|Listen for the price.
            Q|What's the difference between the basic and the premium membership? — Basic is just the gym. Premium includes all classes, like yoga and Zumba, plus the swimming pool.|What does premium membership include that basic doesn't?|Classes and the swimming pool|Free parking|Personal training every week|'Premium includes all classes… plus the swimming pool.'
            Q|Is there a joining fee? — Normally there's a fee of two thousand rupees, but this month we have a special offer, so there's no joining fee if you sign up for six months.|How can the customer avoid the joining fee?|By signing up for six months this month|By paying in cash|By bringing a friend|'there's no joining fee if you sign up for six months'.
            Q|Can I bring a friend sometimes? — Yes, premium members can bring one guest a month for free. Basic members can bring guests for five hundred rupees a visit.|How much does a guest cost for basic members?|Five hundred rupees a visit|Nothing|Two thousand rupees|'Basic members can bring guests for five hundred rupees a visit.'
            Q|What's the busiest time? — Between six and nine in the evening, when people finish work. If you can come in the morning or early afternoon, it's much quieter.|When is the gym quietest?|Morning or early afternoon|Between six and nine in the evening|Late at night|'If you can come in the morning or early afternoon, it's much quieter.'
            Q|Before you use the machines, one of our trainers will give you an introduction. It takes about forty-five minutes. They'll show you how to use the equipment safely and help you plan your first workouts.|How long does the introduction take?|About forty-five minutes|About fifteen minutes|Two hours|'It takes about forty-five minutes.'
            Q|What if I go away for a month? Do I still have to pay? — You can freeze your membership for up to two months a year. You just need to tell us at least a week before.|What can members do if they go away?|Freeze their membership|Get a full refund|Give their card to a friend|'You can freeze your membership for up to two months a year.'
            """),
        A2Listen("mental-health-chat", "Talking about stress", "A friend giving support and advice",
            "When people talk about feelings, listen for how they feel, why and what the other person suggests. Notice supportive phrases: 'That sounds really hard', 'Have you talked to anyone?'.",
            listOf("That sounds really hard.", "Have you thought about talking to someone?"), """
            D|You seem a bit quiet today. Is everything all right?
            D|I've been feeling really stressed about work lately.
            D|That sounds really difficult. I'm sorry.
            D|Have you thought about talking to a counsellor?
            D|Remember that you don't have to deal with this alone.
            L|I haven't been sleeping well for about a month.|I haven't been sleeping well for about a ___.|month|Listen for how long.
            L|My manager keeps giving me more and more work.|My ___ keeps giving me more work.|manager|Listen for who.
            L|Going for a walk every evening really helps me.|Going for a ___ every evening really helps me.|walk|Listen for the activity.
            L|My company offers free sessions with a counsellor.|My company offers free sessions with a ___.|counsellor;counselor|Listen for who.
            Q|I don't know what's wrong with me. I'm tired all the time, I can't concentrate, and I've stopped enjoying things I used to love, like painting. — That sounds really hard. How long have you felt like this? — A few months, I think.|Which change does the speaker describe?|She has stopped enjoying painting.|She has started painting.|She has a new job.|'I've stopped enjoying things I used to love, like painting.'
            Q|I've been so stressed about my exams that I've stopped seeing my friends. — I understand, but cutting yourself off might make you feel worse. Even an hour with friends can help you relax and study better afterwards.|What does the friend suggest?|Spending some time with friends|Studying all the time|Giving up the exams|'Even an hour with friends can help you relax'.
            Q|When I feel anxious, I try a breathing exercise. I breathe in slowly for four seconds, hold it for four and breathe out for six. After a few minutes, I usually feel calmer.|How long does the speaker breathe out?|Six seconds|Four seconds|Ten seconds|'breathe out for six'.
            Q|I thought talking to a counsellor would be embarrassing, but it wasn't at all. She just listened, and she helped me see my problems more clearly. I should have gone earlier.|How did the speaker feel about the counselling?|It was helpful, and she thinks she should have gone earlier.|It was embarrassing.|It didn't help.|'I should have gone earlier.'
            Q|My brother has been very down since he lost his job. He doesn't want to go out or talk to anyone. — Just keep checking on him. Send him a message, invite him for tea. Don't push him, but let him know you're there.|What advice is given about the brother?|Keep in touch without pushing him|Leave him alone completely|Find him a new job immediately|'Don't push him, but let him know you're there.'
            Q|Social media was making me feel terrible. I kept comparing my life with everyone else's perfect photos. So I deleted the apps from my phone for a month, and I felt much better.|Why did social media make the speaker feel bad?|She compared her life with others' perfect photos.|She received unkind messages.|It took too much time.|'I kept comparing my life with everyone else's perfect photos.'
            """),
        A2Listen("dentist", "At the dentist's", "Appointments, problems and advice about teeth",
            "At the dentist's, listen for the problem, the treatment and the advice. Words like 'filling', 'check-up', 'gums' and 'sensitive' are common.",
            listOf("One of my back teeth is very sensitive to cold.", "You need a small filling."), """
            D|I'd like to make an appointment for a check-up.
            D|One of my back teeth hurts when I drink something cold.
            D|You need a small filling, but there's nothing serious.
            D|You should brush your teeth for two minutes twice a day.
            D|Try not to eat or drink anything for an hour.
            L|The next available appointment is on Tuesday at four.|The next appointment is on Tuesday at ___.|four;4|Listen for the time.
            L|You should replace your toothbrush every three months.|Replace your toothbrush every ___ months.|three;3|Listen for how often.
            L|Your gums are a little red and swollen.|Your ___ are a little red and swollen.|gums|Listen for what is swollen.
            L|A filling costs about one thousand five hundred rupees.|A filling costs about one thousand ___ hundred rupees.|five;5|Listen for the price.
            Q|I'm calling because I have terrible toothache. Can I see the dentist today? — We're fully booked, but if it's an emergency, you can come at one o'clock and wait. The dentist will see you between appointments.|What can the patient do?|Come at one o'clock and wait|Come tomorrow morning|Go to another clinic|'you can come at one o'clock and wait'.
            Q|Your teeth are in good condition, but you have some bleeding from your gums. That usually means you're not cleaning between your teeth. I'd recommend using dental floss every day.|What does the dentist recommend?|Using dental floss every day|Brushing harder|Using a new toothpaste|'I'd recommend using dental floss every day.'
            Q|After the treatment, your mouth will feel numb for about two hours. Don't eat anything until the feeling comes back, or you might bite your tongue.|Why shouldn't the patient eat for a while?|They might bite their tongue.|The filling will fall out.|They will feel sick.|'or you might bite your tongue'.
            Q|My teeth hurt when I drink cold water. — That's called sensitivity. It's quite common. Use a toothpaste for sensitive teeth for a few weeks. If it doesn't improve, come back and we'll look again.|What should the patient use?|Toothpaste for sensitive teeth|Mouthwash|A softer toothbrush|'Use a toothpaste for sensitive teeth for a few weeks.'
            Q|How often should my children have a check-up? — Every six months. And the first visit should be when their first tooth appears, or by their first birthday at the latest.|When should a child first visit the dentist?|When the first tooth appears or by age one|At age five|When they start school|'when their first tooth appears, or by their first birthday at the latest'.
            Q|I'm afraid this tooth is too damaged to save with a filling. We have two options: we can try a root canal treatment, or we can take the tooth out. I'd recommend trying to save it if possible.|Which option does the dentist prefer?|Trying to save the tooth|Taking the tooth out|Waiting and seeing|'I'd recommend trying to save it if possible.'
            """),
        A2Listen("first-aid-class", "A first-aid class", "Instructions for emergencies",
            "First-aid instructions are short and clear, often in order: check, call, act. Listen for numbers (how long, how many), and for what you should NOT do.",
            listOf("First, check that the area is safe.", "Call one-one-two immediately."), """
            D|First, check that the area is safe for you and the patient.
            D|Call for an ambulance as soon as possible.
            D|Don't give the person anything to eat or drink.
            D|Keep the person warm and stay with them.
            D|Press firmly on the wound to stop the bleeding.
            L|In India, the emergency number is one one two.|The emergency number is one one ___.|two;2|Listen for the number.
            L|Cool a burn under running water for twenty minutes.|Cool a burn for ___ minutes.|twenty;20|Listen for how long.
            L|If someone is choking, give up to five sharp blows on the back.|Give up to ___ sharp blows on the back.|five;5|Listen for how many.
            L|Put the person on their side so they can breathe easily.|Put the person on their ___.|side|Listen for the position.
            Q|If someone faints, help them lie down and raise their legs a little. Most people feel better within a minute. If they don't wake up quickly, call an ambulance.|What should you do if someone faints?|Help them lie down and raise their legs|Give them water immediately|Make them stand up|'help them lie down and raise their legs a little'.
            Q|For a nosebleed, sit the person down and ask them to lean forward, not back. Pinch the soft part of the nose for ten minutes. Leaning back can make blood go down the throat.|Why shouldn't a person lean back during a nosebleed?|Blood can go down the throat.|It makes the bleeding stronger.|They might faint.|'Leaning back can make blood go down the throat.'
            Q|If you think someone has broken a bone, don't try to move it or straighten it. Support it in the position you find it, and wait for medical help.|What should you do with a broken bone?|Support it without moving it|Straighten it carefully|Ask the person to walk|'don't try to move it or straighten it'.
            Q|If someone is stung by a bee and their face or throat starts to swell, or they have difficulty breathing, this is an emergency. Call an ambulance immediately.|When is a bee sting an emergency?|When the face swells or breathing is difficult|Always|When it hurts a lot|'if… their face or throat starts to swell, or they have difficulty breathing'.
            Q|Remember, you can't help anyone if you get hurt yourself. If there's a fire, traffic or electricity, keep away and call for professional help.|What is the main point of this advice?|Protect your own safety first.|Always act quickly.|Never call for help.|'you can't help anyone if you get hurt yourself'.
            Q|At the end of today's course, you'll do a short practical test. If you pass, you'll receive a certificate that's valid for three years.|How long is the certificate valid?|Three years|One year|For life|'valid for three years'.
            """),
        A2Listen("healthy-habits-interview", "Interview: a long and healthy life", "A 95-year-old talking about her habits",
            "In interviews, the interviewer's question tells you what to listen for. Older speakers often compare past and present: 'In those days…', 'Nowadays…'.",
            listOf("In those days, we walked everywhere.", "Nowadays young people sit too much."), """
            D|In those days, we walked everywhere.
            D|I've never smoked in my life.
            D|I still go for a walk every morning before breakfast.
            D|Nowadays, people spend too much time sitting down.
            D|The secret is to stay busy and keep learning.
            L|I was born in nineteen thirty in a small village near Madurai.|I was born in nineteen ___.|thirty;30|Listen for the year.
            L|I worked as a schoolteacher for thirty-five years.|I worked as a ___ for thirty-five years.|schoolteacher;teacher|Listen for the job.
            L|I have eleven grandchildren and four great-grandchildren.|I have ___ grandchildren.|eleven;11|Listen for the number.
            L|I learned to use a smartphone when I was ninety.|I learned to use a smartphone when I was ___.|ninety;90|Listen for the age.
            Q|What do you think is the secret of your long life? — Oh, I don't think there's one secret. I've always eaten simple food, mostly vegetables and rice, and I've never eaten too much. My mother used to say: stop eating when you're still a little hungry.|What did her mother advise?|Stop eating when you're still a little hungry.|Eat as much as you want.|Never eat rice.|'stop eating when you're still a little hungry'.
            Q|Do you still exercise? — Every day! I walk for half an hour in the morning, and I do the cooking and some gardening. I don't go to a gym — at my age, the garden is my gym!|What does she mean by 'the garden is my gym'?|Gardening keeps her active.|She has gym equipment in the garden.|She doesn't exercise.|She exercises through daily activities like gardening.
            Q|What's different about life today compared with your youth? — Everything is faster. In my day, we wrote letters and waited weeks for a reply. Now my grandson in Canada video-calls me every Sunday. That part I love!|What does she love about life today?|Video calls with her grandson|Faster cars|Shopping online|'my grandson in Canada video-calls me every Sunday. That part I love!'
            Q|Have you ever been seriously ill? — Only once, when I was sixty. I had problems with my heart. After that, I stopped adding salt to my food and started walking every day. The doctor said it saved my life.|What changes did she make after her illness?|She stopped adding salt and started walking.|She stopped working.|She moved to the city.|'I stopped adding salt to my food and started walking every day.'
            Q|What advice would you give young people? — Don't worry so much. Most of the things I worried about never happened. And stay close to your family and friends. People are more important than things.|What does she say about worrying?|Most of the things she worried about never happened.|Worrying helps you prepare.|Young people don't worry enough.|'Most of the things I worried about never happened.'
            Q|What are you learning at the moment? — English! My great-granddaughter is teaching me. I'm not very good yet, but I'm improving. You're never too old to learn something new.|Who is teaching her English?|Her great-granddaughter|A teacher at school|Her grandson in Canada|'My great-granddaughter is teaching me.'
            """),
    )
}
