package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section I (syllabus 59–66): verb patterns, -ing forms, purpose, phrasal verbs and verb + preposition. */
internal object B1GrammarPatterns {

    private val verbObjectTo = rule("b1-verb-object-to", "Verb + object + to-infinitive", B1, SENTENCE_STRUCTURE,
        "Many verbs follow the pattern verb + person + to + verb: She asked me to wait.",
        """
        want, would like, ask, tell, advise, remind, invite, encourage, expect, allow, teach + person + to + verb.
        My parents want me to become a doctor. (not: want that I become)
        The teacher encouraged us to ask questions.
        Negative: She told me not to worry.
        With 'want' and 'would like', don't use a that-clause: I'd like you to come (not: I'd like that you come).
        """,
        listOf("I want you to meet my parents.", "She reminded me to buy bread.", "They invited us to stay for dinner.", "My coach encouraged me to keep trying."),
        listOf("My father wants that I study engineering." to "want + person + to: wants me to study engineering.",
            "She asked me help her." to "ask + person + TO: asked me to help her.",
            "I'd like you come with me." to "would like + person + TO: I'd like you to come."),
        "Talking about what people expect, want or ask from you.",
        "verb + PERSON + to + verb.")

    private val changeMeaning = rule("b1-remember-stop-try", "remember, stop, try: -ing or to?", B1, SENTENCE_STRUCTURE,
        "Some verbs can take -ing or to, but the meaning changes.",
        """
        remember + to = don't forget a duty: Remember to lock the door. / remember + -ing = have a memory: I remember locking the door.
        forget + to = not do a duty: I forgot to call her. / never forget + -ing = a memory: I'll never forget meeting him.
        stop + -ing = not do it any more: He stopped smoking. / stop + to = stop in order to do something: We stopped to buy water.
        try + to = make an effort: I tried to open the window, but it was stuck. / try + -ing = do it as an experiment: Try opening the window — maybe it'll be cooler.
        """,
        listOf("Please remember to switch off the lights.", "I remember visiting this temple as a child.", "He stopped eating sugar last year.", "We stopped to have some tea."),
        listOf("Remember locking the door when you leave." to "A duty → Remember to lock the door.",
            "My father stopped to smoke ten years ago." to "Not do it any more → stopped smoking.",
            "I'll never forget to see the Himalayas for the first time." to "A memory → never forget seeing."),
        "Reminders, memories, habits you quit, and solving problems.",
        "remember / forget TO = a duty. remember / forget -ING = a memory. stop -ing = quit. stop to = in order to.")

    private val prepIng = rule("b1-preposition-ing", "Preposition + -ing", B1, SENTENCE_STRUCTURE,
        "After a preposition (before, after, without, by, instead of, interested in, good at...), use the -ing form of the verb.",
        """
        before leaving, after eating, without saying goodbye, instead of driving
        by + -ing = how: You can improve by reading every day.
        adjective + preposition + -ing: interested in learning, good at cooking, tired of waiting, afraid of flying
        verb + preposition + -ing: think about moving, look forward to seeing, succeed in passing
        Careful: 'look forward to' — 'to' is a preposition here: I look forward to meeting you (not: to meet).
        """,
        listOf("Wash your hands before eating.", "She left without saying goodbye.", "I'm interested in learning Japanese.", "I look forward to hearing from you."),
        listOf("After to finish work, I went home." to "After + -ing: After finishing work...",
            "I'm good at cook." to "at + -ing: good at cooking.",
            "I look forward to meet you." to "to (preposition) + -ing: look forward to meeting you."),
        "Instructions, emails (look forward to hearing), talking about skills and interests.",
        "Preposition → verb + -ing.")

    private val ingSubject = rule("b1-ing-subject", "-ing as the subject", B1, SENTENCE_STRUCTURE,
        "An -ing form can be the subject of a sentence, like a noun.",
        """
        Swimming is good for you. Learning a language takes time. Smoking is not allowed.
        The verb after it is singular: Reading novels helps me relax. (not: help)
        'It' + to-infinitive is another way to say the same thing: It takes time to learn a language.
        Don't use the bare verb as a subject: Walk is good ✗ → Walking is good ✓.
        """,
        listOf("Walking is the best exercise.", "Cooking for a big family is hard work.", "Living in a big city can be stressful.", "Not sleeping enough is bad for your health."),
        listOf("Swim is good for your back." to "-ing as subject: Swimming is good for your back.",
            "Playing video games help me relax." to "Singular verb: Playing video games helps me relax.",
            "To smoke is not allowed here." to "Signs and rules: Smoking is not allowed here."),
        "Talking about activities in general: health, hobbies, study, rules.",
        "Activity as the subject → -ing + singular verb.")

    private val adjTo = rule("b1-adjective-to", "Adjective + to-infinitive: It's easy to...", B1, SENTENCE_STRUCTURE,
        "After many adjectives, use to + verb: It's easy to make. I'm happy to help.",
        """
        It + be + adjective + to: It's difficult to find a flat here. It was nice to see you. It's important to drink water.
        Person + be + adjective + to: I'm happy to help. She was surprised to see me. We're ready to leave.
        It + be + adjective + for someone + to: It's hard for children to sit still.
        Common adjectives: easy, hard, difficult, important, possible, nice, kind, ready, happy, sorry, surprised, pleased.
        """,
        listOf("It's easy to get lost in this market.", "I'm pleased to meet you.", "It's important for students to sleep well.", "She was sorry to hear the news."),
        listOf("It's difficult find a parking space." to "adjective + TO: difficult to find.",
            "I'm happy for help you." to "happy + to: I'm happy to help you.",
            "Is hard to learn Chinese." to "Don't forget it: It's hard to learn Chinese."),
        "Giving opinions, being polite, talking about difficulty and importance.",
        "It's + adjective + (for someone) + to + verb.")

    private val soThat = rule("b1-so-that-in-order-to", "so that and in order to", B1, CLAUSES,
        "Use in order to + verb or so that + clause to explain the purpose of an action.",
        """
        in order to + verb (a little formal): I left early in order to catch the bus. (= to catch the bus)
        Negative: in order not to: I spoke quietly in order not to wake the baby.
        so that + subject + can / could / will / would: I left early so that I could catch the bus.
        Use so that when the subject changes: I gave her my number so that she could call me.
        """,
        listOf("I'm saving money in order to buy a car.", "She spoke slowly so that everyone could understand.", "Write it down so that you don't forget.", "We left at five in order not to be late."),
        listOf("I went to the bank for get some money." to "Purpose → to / in order to get some money.",
            "I took a taxi so that arrive on time." to "so that + subject + verb: so that I could arrive on time.",
            "He works hard in order to he can pay the bills." to "in order to + verb: in order to pay the bills."),
        "Explaining reasons for plans and actions at work, in study, on trips.",
        "in order (not) to + verb. so that + subject + can / could / will / would.")

    private val phrasal = rule("b1-phrasal-separable", "Phrasal verbs: separable or not", B1, WORD_ORDER,
        "Some phrasal verbs can be separated by the object (turn the light off); some can't (look after the children).",
        """
        Separable (verb + object + particle OR verb + particle + object): turn on / off, put on, take off, pick up, fill in, give back, throw away, switch off.
          Turn off the light / Turn the light off. With a pronoun, it MUST go in the middle: Turn it off (not: turn off it).
        Not separable (the object always comes after): look after, look for, get on (a bus), come across, run into (meet by chance), take after.
          I'm looking for my keys (not: looking my keys for). She takes after her mother.
        Intransitive (no object): get up, wake up, go out, sit down, break down.
        """,
        listOf("Please turn the music down.", "Can you pick me up at six?", "I'm looking after my sister's children.", "I ran into an old friend at the station."),
        listOf("Turn off it, please." to "Pronoun in the middle: Turn it off.",
            "I'm looking my keys for." to "Not separable: looking for my keys.",
            "Can you pick up me at the station?" to "Pronoun in the middle: pick me up."),
        "Everyday actions at home and at work, travel, family.",
        "Separable + pronoun → verb + it + particle. Not separable → particle + object.")

    private val verbPrep = rule("b1-verb-preposition", "Verb + preposition", B1, PREPOSITIONS,
        "Many verbs need a fixed preposition before their object.",
        """
        depend on, rely on, apply for, wait for, pay for, ask for, belong to, listen to, complain about, worry about, agree with, argue with, laugh at, look at, succeed in, believe in.
        It depends on the weather. She applied for the job. I agree with you.
        Questions: the preposition goes at the end: What are you worried about? Who does this belong to?
        Some verbs have NO preposition: discuss the plan (not discuss about), enter the room (not enter into), marry someone (not marry with), reach the station (not reach to).
        """,
        listOf("It depends on the price.", "She applied for a visa.", "Who does this bag belong to?", "We discussed the problem."),
        listOf("We discussed about the plan." to "No preposition: We discussed the plan.",
            "It depends of the weather." to "depend ON: It depends on the weather.",
            "I'm waiting the bus." to "wait FOR: I'm waiting for the bus."),
        "Daily conversations, work emails, complaints, decisions.",
        "Learn the verb with its preposition: depend on, apply for, belong to.")

    val rules = listOf(verbObjectTo, changeMeaning, prepIng, ingSubject, adjTo, soThat, phrasal, verbPrep)

    val topics = listOf(
        B1Topic("gr-b1-verb-object-to", 59, verbObjectTo, "She asked me to wait. They want me to stay.", """
            F|My parents want me ___ become a doctor.|to|want + person + to.
            F|She reminded me ___ buy bread.|to|remind + person + to.
            F|They invited us ___ stay for dinner.|to|invite + person + to.
            F|My coach encouraged me ___ (keep) trying.|to keep|encourage + person + to.
            F|I'd like you ___ (meet) my family.|to meet|would like + person + to.
            F|The doctor advised him ___ (stop) smoking.|to stop|advise + person + to.
            F|My manager expects us ___ (arrive) on time.|to arrive|expect + person + to.
            F|Who taught you ___ (swim)?|to swim|teach + person + to.
            F|She told me not ___ worry.|to|not + to.
            F|I asked the waiter ___ (bring) the bill.|to bring|ask + person + to.
            X|My father wants that I study engineering.|My father wants me to study engineering.|want + person + to.
            X|She asked me help her.|She asked me to help her.|ask + person + TO.
            X|I'd like you come with me.|I'd like you to come with me.;I would like you to come with me.|would like + person + TO.
            X|The teacher encouraged us asking questions.|The teacher encouraged us to ask questions.|encourage + person + to.
            X|He told to me to sit down.|He told me to sit down.|tell + person (no to before the person).
            X|They don't allow us use phones.|They don't allow us to use phones.;They do not allow us to use phones.|allow + person + to.
            M|Choose the correct sentence.|I want you to listen carefully.|I want that you listen carefully.|I want you listen carefully.|want + person + to.
            M|Choose the correct sentence.|She reminded me to call the bank.|She reminded me calling the bank.|She reminded to me to call the bank.|remind + person + to.
            M|Choose the correct sentence.|They advised us not to go out.|They advised us to not going out.|They advised us don't go out.|advise + person + not to.
            M|Choose the correct sentence.|Would you like me to help you?|Would you like that I help you?|Would you like me helping you?|would like + person + to.
            M|Choose the correct sentence.|My grandfather taught me to fish.|My grandfather taught me fishing to.|My grandfather taught to me fish.|teach + person + to.
            A|I want you to be honest with me.
            A|She asked me to wait in the car.
            A|They invited us to their wedding.
            A|My teacher encouraged me to write stories.
            T|Use 'want + person + to'.|My mother: "I hope you come home early." (want)|My mother wants me to come home early.|want + person + to.
            T|Use 'remind + person + to'.|"Don't forget to bring your passport," he said to me.|He reminded me to bring my passport.|remind + person + to.
            T|Use 'advise + person + not to'.|"You shouldn't eat late at night," the doctor said to me.|The doctor advised me not to eat late at night.|advise + not to.
            T|Use 'would like + person + to'.|Please join our team. (I'd like...)|I'd like you to join our team.;I would like you to join our team.|would like + person + to.
            T|Use 'expect + person + to'.|The company thinks we will work on Saturdays.|The company expects us to work on Saturdays.|expect + person + to.
            C|My friend wants something. I should go to the concert with her.|My friend wants me to go to the concert with her.|want + person + to.
            C|The teacher said something to us. "Read chapter 3."|The teacher told us to read chapter 3.|tell + person + to.
            C|I said to my brother: "Please lend me your bike."|I asked my brother to lend me his bike.|ask + person + to.
            O|Put the paragraph in order.|My parents always supported me.;They encouraged me to follow my dreams.;They never forced me to study science.;Now they want me to start my own business.|Topic, encourage, force, want.
            W|Write three sentences about what people in your life want, ask or expect you to do.|My mother wants me to get married soon. My boss expects me to work late. My friends always ask me to cook.|18
            W|Write two sentences about advice you received, using advise and remind.|My teacher advised me to read more. My wife reminded me to drink water.|12
            F|Can you help me ___ (carry) these bags?|carry;to carry|help + person + (to) + verb.
            X|My boss wants that we finish by Friday.|My boss wants us to finish by Friday.|want + person + to.
            M|Choose the correct sentence.|We persuaded him to stay.|We persuaded him staying.|We persuaded that he stay.|persuade + person + to.
            A|Would you like me to drive?
            """),
        B1Topic("gr-b1-remember-stop-try", 60, changeMeaning, "remember to lock / remember locking; stop smoking / stop to buy", """
            F|Please remember ___ (switch) off the lights.|to switch|A duty → remember to.
            F|I remember ___ (visit) this temple as a child.|visiting|A memory → remember + -ing.
            F|He stopped ___ (eat) sugar last year.|eating|Quit → stop + -ing.
            F|We stopped ___ (have) some tea on the way.|to have|In order to → stop to.
            F|I forgot ___ (call) my mother yesterday.|to call|Didn't do a duty → forgot to.
            F|I'll never forget ___ (see) the Himalayas for the first time.|seeing|A memory → never forget + -ing.
            F|I tried ___ (open) the jar, but it was too tight.|to open|Effort → try to.
            F|If your phone is slow, try ___ (restart) it.|restarting|Experiment → try + -ing.
            F|Did you remember ___ (lock) the front door?|to lock|Duty → remember to.
            F|Stop ___ (talk) and listen to me!|talking|Not any more → stop + -ing.
            X|Remember locking the door when you leave.|Remember to lock the door when you leave.|A duty → remember to.
            X|My father stopped to smoke ten years ago.|My father stopped smoking ten years ago.|Quit → stop + -ing.
            X|I'll never forget to see the Himalayas for the first time.|I'll never forget seeing the Himalayas for the first time.|A memory → forget + -ing.
            X|I forgot buying milk, so we have none.|I forgot to buy milk, so we have none.|Didn't do it → forgot to.
            X|We stopped buying some water at a shop on the highway.|We stopped to buy some water at a shop on the highway.|In order to → stop to.
            X|I remember to meet him at a wedding years ago.|I remember meeting him at a wedding years ago.|A memory → remember + -ing.
            M|'I stopped smoking.' This means:|I don't smoke any more.|I stopped in order to smoke.|I smoke a lot.|stop + -ing = quit.
            M|'I stopped to smoke.' This means:|I stopped what I was doing in order to smoke.|I don't smoke any more.|I never smoked.|stop + to = in order to.
            M|Choose the correct sentence.|Remember to take your umbrella.|Remember taking your umbrella tomorrow.|Remember take your umbrella.|Duty → remember to.
            M|Choose the correct sentence.|I remember playing in the rain as a child.|I remember to play in the rain as a child.|I remember play in the rain as a child.|Memory → remember + -ing.
            M|The fan isn't working. Your friend says:|Try switching it off and on again.|Try to switch it off and on again yesterday.|Try switch it off and on again.|Experiment → try + -ing.
            A|Don't forget to text me.
            A|I remember meeting her at college.
            A|He stopped working at sixty.
            A|We stopped to take some photos.
            T|Use 'remember to'.|Don't forget to pay the electricity bill.|Remember to pay the electricity bill.|remember to = don't forget.
            T|Use 'remember + -ing'.|I have a memory of my first day at school.|I remember my first day at school.;I remember going to school on my first day.|remember + noun / -ing.
            T|Use 'stop + -ing'.|She doesn't drink coffee any more.|She has stopped drinking coffee.;She stopped drinking coffee.|stop + -ing.
            T|Use 'stop to'.|We stopped the car because we wanted to look at the view.|We stopped to look at the view.|stop to = in order to.
            T|Use 'try + -ing'.|Maybe you could add some salt. It might taste better.|Try adding some salt.|Experiment → try + -ing.
            C|I didn't post the letter. I forgot.|I forgot to post the letter.|forgot to.
            C|We were driving to Mysuru. We stopped. We ate lunch.|We stopped to eat lunch on the way to Mysuru.;We stopped to have lunch on the way to Mysuru.;We stopped to eat lunch.|stop to.
            C|He worked hard. He wanted to finish early. He didn't manage it.|He tried to finish early, but he didn't manage it.;He tried to finish early, but he couldn't.|Effort → try to.
            O|Put the advice in order.|Your phone keeps freezing?;First, try closing some apps.;If that doesn't work, try restarting it.;And remember to update the software!|Problem, experiment, experiment, reminder.
            W|Write two sentences: one with 'remember to' (a duty) and one with 'remember + -ing' (a memory).|Remember to bring your ID tomorrow. I remember flying a kite with my father.|12
            W|Write two sentences: one with 'stop + -ing' and one with 'stop to'.|I stopped eating junk food last year. On long drives, we stop to stretch our legs.|14
            F|I'm trying ___ (concentrate). Please be quiet.|to concentrate|Effort → try to.
            X|Did you forget sending the email? It's still in drafts.|Did you forget to send the email? It's still in drafts.|Didn't do it → forget to.
            M|Choose the correct sentence.|I'll never forget meeting my hero.|I'll never forget to meet my hero last year.|I'll never forget meet my hero.|Memory → forget + -ing.
            A|Try turning it off and on again.
            """),
        B1Topic("gr-b1-preposition-ing", 61, prepIng, "before leaving, without saying, interested in learning", """
            F|Wash your hands before ___ (eat).|eating|before + -ing.
            F|She left without ___ (say) goodbye.|saying|without + -ing.
            F|I'm interested in ___ (learn) Japanese.|learning|in + -ing.
            F|I look forward to ___ (hear) from you.|hearing|look forward to + -ing.
            F|After ___ (finish) work, I went to the gym.|finishing|after + -ing.
            F|You can improve your English by ___ (read) every day.|reading|by + -ing = how.
            F|He's very good at ___ (fix) things.|fixing|good at + -ing.
            F|I'm tired of ___ (wait) for the bus.|waiting|tired of + -ing.
            F|Instead of ___ (drive), let's take the metro.|driving|instead of + -ing.
            F|She's thinking about ___ (move) to Canada.|moving|about + -ing.
            X|After to finish work, I went home.|After finishing work, I went home.;After I finished work, I went home.|after + -ing.
            X|I'm good at cook.|I'm good at cooking.;I am good at cooking.|at + -ing.
            X|I look forward to meet you.|I look forward to meeting you.|look forward to + -ing.
            X|He left without to pay.|He left without paying.|without + -ing.
            X|Thank you for help me.|Thank you for helping me.|for + -ing.
            X|She's afraid of fly.|She's afraid of flying.;She is afraid of flying.|of + -ing.
            M|Choose the correct sentence.|Before going to bed, I brush my teeth.|Before go to bed, I brush my teeth.|Before to go to bed, I brush my teeth.|before + -ing.
            M|Choose the correct email ending.|I look forward to hearing from you.|I look forward to hear from you.|I look forward hearing from you.|look forward to + -ing.
            M|Choose the correct sentence.|He's interested in starting a business.|He's interested to starting a business.|He's interested in start a business.|in + -ing.
            M|Choose the correct sentence.|You can save money by cooking at home.|You can save money by cook at home.|You can save money for cooking at home by.|by + -ing.
            M|Choose the correct sentence.|I'm sorry for being late.|I'm sorry for be late.|I'm sorry for to be late.|for + -ing.
            A|Think carefully before answering.
            A|She's really good at drawing.
            A|We left without paying the bill by mistake.
            A|We're looking forward to visiting our cousins in Assam.
            T|Use 'before + -ing'.|I check my bag. Then I leave the house.|I check my bag before leaving the house.;Before leaving the house, I check my bag.|before + -ing.
            T|Use 'without + -ing'.|He went out. He didn't take his phone.|He went out without taking his phone.|without + -ing.
            T|Use 'by + -ing'.|How did you learn English? (I watched films.)|I learnt English by watching films.;I learned English by watching films.|by + -ing.
            T|Use 'instead of + -ing'.|Don't take a taxi. Walk!|Walk instead of taking a taxi.|instead of + -ing.
            T|Use 'interested in + -ing'.|I want to learn photography. (interested)|I'm interested in learning photography.;I am interested in learning photography.|in + -ing.
            C|I had a shower. Then I had breakfast.|After having a shower, I had breakfast.;I had breakfast after having a shower.|after + -ing.
            C|She passed the exam. She didn't study much.|She passed the exam without studying much.|without + -ing.
            C|Thank you. You helped me move house.|Thank you for helping me move house.|for + -ing.
            O|Put the email ending in order.|Thank you for sending the information.;I'm interested in joining the course.;Could you tell me more about the fees before I apply?;I look forward to hearing from you.|Thanks, interest, question, closing.
            W|Write three sentences about your skills and interests with good at, interested in and tired of + -ing.|I'm good at organising events. I'm interested in learning French. I'm tired of working late every day.|14
            W|Write a short email ending with 'Thank you for...' and 'I look forward to...'.|Thank you for answering my questions. I look forward to meeting you on Monday.|12
            F|How about ___ (go) to the beach this weekend?|going|How about + -ing.
            X|I'm used to wake up early.|I'm used to waking up early.;I am used to waking up early.|be used to + -ing.
            M|Choose the correct sentence.|She succeeded in passing the test.|She succeeded to pass the test in.|She succeeded in pass the test.|succeed in + -ing.
            A|What about ordering some food?
            """),
        B1Topic("gr-b1-ing-subject", 62, ingSubject, "Swimming is good for you.", """
            F|___ (swim) is good for your back.|Swimming|-ing as subject.
            F|Learning a language ___ (take) time.|takes|-ing subject → singular verb.
            F|___ (smoke) is not allowed in the building.|Smoking|Rule → -ing.
            F|Reading novels ___ (help) me relax.|helps|Singular verb.
            F|___ (live) in a big city can be stressful.|Living|-ing as subject.
            F|Not ___ (sleep) enough is bad for your health.|sleeping|Not + -ing.
            F|___ (cook) for a big family is hard work.|Cooking|-ing as subject.
            F|Walking to work ___ (save) me money.|saves|Singular verb.
            F|___ (eat) too much sugar is bad for your teeth.|Eating|-ing as subject.
            F|Travelling alone ___ (be) a great experience.|is|Singular verb.
            X|Swim is good for your back.|Swimming is good for your back.|-ing as subject.
            X|Playing video games help me relax.|Playing video games helps me relax.|Singular verb.
            X|To smoke is not allowed here.|Smoking is not allowed here.|Rules → -ing.
            X|Learn English is not easy.|Learning English is not easy.;Learning English isn't easy.|-ing as subject.
            X|Drive at night make me tired.|Driving at night makes me tired.|-ing subject + singular verb.
            X|Watching films are my favourite hobby.|Watching films is my favourite hobby.|Singular verb.
            M|Choose the correct sentence.|Walking is the best exercise.|Walk is the best exercise.|Walking are the best exercise.|-ing + is.
            M|Choose the correct sign.|No parking.|No park.|No to park.|Signs use -ing.
            M|Choose the correct sentence.|Getting up early isn't easy for me.|Get up early isn't easy for me.|Getting up early aren't easy for me.|-ing subject.
            M|Choose the correct sentence.|Saving money is important.|Save money is important.|Saving money are important.|-ing + is.
            M|Choose the sentence with the same meaning: 'It's fun to dance.'|Dancing is fun.|Dance is funny.|To dancing is fun.|-ing subject.
            A|Running every morning keeps me fit.
            A|Cooking is my favourite way to relax.
            A|Waiting in long queues makes me angry.
            A|Speaking in public is difficult for many people.
            T|Start with the -ing form.|It is fun to learn new things.|Learning new things is fun.|-ing as subject.
            T|Start with the -ing form.|It's dangerous to drive fast.|Driving fast is dangerous.|-ing as subject.
            T|Start with the -ing form.|It takes a long time to build a house.|Building a house takes a long time.|-ing as subject.
            T|Start with the -ing form.|It is not easy to find a good job.|Finding a good job is not easy.;Finding a good job isn't easy.|-ing as subject.
            T|Start with the -ing form.|It's relaxing to listen to music.|Listening to music is relaxing.|-ing as subject.
            C|I go for a walk every evening. It helps me sleep.|Going for a walk every evening helps me sleep.;Walking every evening helps me sleep.|-ing subject.
            C|People eat fast food every day. That is unhealthy.|Eating fast food every day is unhealthy.|-ing subject.
            C|I travel by train. I find it relaxing.|Travelling by train is relaxing.;Traveling by train is relaxing.;Travelling by train relaxes me.|-ing subject.
            O|Put the paragraph in order.|Exercise is important for everyone.;Walking for thirty minutes a day is enough.;Taking the stairs instead of the lift also helps.;Sitting all day, however, is very bad for us.|Topic, -ing examples, contrast.
            W|Write three sentences about healthy or unhealthy habits, each starting with an -ing form.|Drinking water is very important. Sleeping eight hours helps my brain. Eating late at night is a bad habit.|16
            W|Write two sentences about your hobbies, starting with an -ing form.|Gardening makes me happy. Playing chess with my father is the best part of my weekend.|14
            F|___ (use) your phone while driving is dangerous.|Using|-ing as subject.
            X|Ride a bike in the rain is not fun.|Riding a bike in the rain is not fun.;Riding a bike in the rain isn't fun.|-ing as subject.
            M|Choose the correct sentence.|Shopping online saves time.|Shop online saves time.|Shopping online save time.|-ing + singular verb.
            A|Meeting new people is exciting.
            """),
        B1Topic("gr-b1-adjective-to", 63, adjTo, "It's easy to get lost. I'm happy to help.", """
            F|It's easy ___ get lost in this market.|to|adjective + to.
            F|I'm pleased ___ meet you.|to|adjective + to.
            F|It's important ___ (drink) enough water.|to drink|It's important to + verb.
            F|She was surprised ___ (see) me there.|to see|adjective + to.
            F|It's hard ___ children to sit still for long.|for|It's hard for + person + to.
            F|We're ready ___ (leave).|to leave|ready + to.
            F|It was kind of you ___ (help) me.|to help|kind of you to.
            F|I'm sorry ___ (hear) about your accident.|to hear|sorry + to.
            F|Is it possible ___ (change) my seat?|to change|possible + to.
            F|It's difficult for me ___ (wake) up early.|to wake|for me + to.
            X|It's difficult find a parking space.|It's difficult to find a parking space.;It is difficult to find a parking space.|adjective + to.
            X|I'm happy for help you.|I'm happy to help you.;I am happy to help you.|happy + to.
            X|Is hard to learn Chinese.|It's hard to learn Chinese.;It is hard to learn Chinese.|Don't forget it.
            X|It's important that eating vegetables.|It's important to eat vegetables.;It is important to eat vegetables.|important + to + verb.
            X|It's easy for me understanding him.|It's easy for me to understand him.;It is easy for me to understand him.|for me + to.
            X|She was surprised seeing him at the wedding.|She was surprised to see him at the wedding.|surprised + to.
            M|Choose the correct sentence.|It's nice to see you again.|It's nice see you again.|It's nice seeing you again to.|adjective + to.
            M|Choose the correct sentence.|It's important for us to arrive on time.|It's important us to arrive on time.|It's important for us arrive on time.|for + person + to.
            M|Choose the correct sentence.|I'm ready to start.|I'm ready for start.|I'm ready starting.|ready + to.
            M|Choose the correct sentence.|It's dangerous to swim here.|It's dangerous swim here.|Is dangerous to swim here.|It's + adjective + to.
            M|Choose the correct sentence.|We were sad to leave.|We were sad leaving to.|We were sad for leave.|adjective + to.
            A|It's easy to make this cake.
            A|I'm glad to hear that.
            A|It's important to listen carefully.
            A|It was nice of you to call.
            T|Use 'It's + adjective + to'.|Finding a good doctor is hard.|It's hard to find a good doctor.;It is hard to find a good doctor.|It's + adjective + to.
            T|Use 'I'm + adjective + to'.|I'm happy because I can help you.|I'm happy to help you.;I am happy to help you.|happy + to.
            T|Use 'It's + adjective + for + person + to'.|Children find it difficult to sit still.|It's difficult for children to sit still.;It is difficult for children to sit still.|for + person + to.
            T|Use 'It was + adjective + of you + to'.|You helped me. That was kind.|It was kind of you to help me.|kind of you to.
            T|Use 'It's + adjective + to'.|Learning to drive is easy.|It's easy to learn to drive.;It is easy to learn to drive.|It's + adjective + to.
            C|You met your teacher after ten years. You were surprised.|I was surprised to meet my teacher after ten years.;I was surprised to see my teacher after ten years.|surprised + to.
            C|Recycling is important. Everyone should do it.|It's important for everyone to recycle.;It's important to recycle.|It's + important + to.
            C|I heard the news. I was very sorry.|I was very sorry to hear the news.|sorry + to.
            O|Put the welcome speech in order.|Good morning, everyone.;I'm very pleased to welcome you all.;It's great to see so many new faces.;I'm happy to answer any questions later.|Greeting, three adjective + to sentences.
            W|Write three sentences about learning English with easy, difficult and important + to.|It's easy to learn new words. It's difficult to understand fast speakers. It's important to practise every day.|18
            W|Write a polite message using 'nice to' and 'happy to'.|It was nice to meet you yesterday. I'm happy to help with the project.|12
            F|It's not safe ___ walk alone here at night.|to|safe + to.
            X|It's impossible for me finish this today.|It's impossible for me to finish this today.;It is impossible for me to finish this today.|for me + to.
            M|Choose the correct sentence.|It was easy for him to find our house.|It was easy him to find our house.|It was easy for him finding our house.|for + person + to.
            A|It's hard to say goodbye.
            """),
        B1Topic("gr-b1-so-that-in-order-to", 64, soThat, "I left early so that I could catch the bus.", """
            F|I'm saving money in order ___ buy a car.|to|in order to + verb.
            F|She spoke slowly ___ that everyone could understand.|so|so that + clause.
            F|Write it down so that you ___ (not / forget).|don't forget;do not forget;won't forget|so that + subject + verb.
            F|We left at five in order ___ to be late.|not|in order not to.
            F|I gave him my number so that he ___ call me.|could;can|so that + could / can.
            F|He works two jobs in order ___ (pay) his fees.|to pay|in order to + verb.
            F|Turn the TV down so that the baby ___ sleep.|can|so that + can.
            F|I set two alarms so that I ___ wake up on time.|would;could|so that + would / could.
            F|She whispered in order not ___ (wake) anyone.|to wake|in order not to + verb.
            F|We bought a big table so that everyone ___ sit together.|can;could|so that + can / could.
            X|I went to the bank for get some money.|I went to the bank to get some money.;I went to the bank in order to get some money.|Purpose → to / in order to.
            X|I took a taxi so that arrive on time.|I took a taxi so that I could arrive on time.;I took a taxi so that I would arrive on time.;I took a taxi in order to arrive on time.|so that + subject + verb.
            X|He works hard in order to he can pay the bills.|He works hard in order to pay the bills.;He works hard so that he can pay the bills.|in order to + verb.
            X|I spoke quietly in order to not wake the baby.|I spoke quietly in order not to wake the baby.;I spoke quietly so that I wouldn't wake the baby.|in order NOT to.
            X|She left early so as that she could catch the train.|She left early so that she could catch the train.|so that.
            X|We moved closer to the school in order that walk there.|We moved closer to the school in order to walk there.;We moved closer to the school so that we could walk there.|in order to + verb.
            M|Choose the correct sentence.|I study at night so that I can work in the day.|I study at night so that can work in the day.|I study at night in order that can work.|so that + subject + verb.
            M|Choose the correct sentence.|He wore a cap in order not to get sunburnt.|He wore a cap in order to not get sunburnt to.|He wore a cap for not get sunburnt.|in order not to.
            M|Choose the correct sentence.|I'm learning Hindi in order to talk to my in-laws.|I'm learning Hindi in order for talk to my in-laws.|I'm learning Hindi so that to talk to my in-laws.|in order to + verb.
            M|Choose the correct sentence.|She lent me her notes so that I could study.|She lent me her notes so that could I study.|She lent me her notes in order I could study.|so that + subject + could.
            M|Which sentence is about purpose?|I left early so that I wouldn't miss the bus.|I left early, so I was tired.|I left early because it was raining.|so that = purpose.
            A|I'm learning to code in order to get a better job.
            A|Speak louder so that everyone can hear you.
            A|We left early in order not to miss the train.
            A|She saved money so that she could travel.
            T|Use 'in order to'.|I go to the gym. I want to stay healthy.|I go to the gym in order to stay healthy.|in order to + verb.
            T|Use 'so that'.|I'll send you a map. You won't get lost.|I'll send you a map so that you won't get lost.;I'll send you a map so that you don't get lost.|so that + subject + verb.
            T|Use 'in order not to'.|We whispered. We didn't want to disturb anyone.|We whispered in order not to disturb anyone.|in order not to.
            T|Use 'so that ... could'.|I gave my son some money. He wanted to buy lunch.|I gave my son some money so that he could buy lunch.|so that + could.
            T|Use 'in order to'.|She moved to Delhi. She wanted to find work.|She moved to Delhi in order to find work.|in order to + verb.
            C|I wrote the address on my hand. I didn't want to forget it.|I wrote the address on my hand so that I wouldn't forget it.;I wrote the address on my hand in order not to forget it.;I wrote the address on my hand so that I didn't forget it.|Purpose.
            C|They built a ramp. Wheelchair users can enter now.|They built a ramp so that wheelchair users can enter.;They built a ramp so that wheelchair users could enter.|so that + new subject.
            C|I'm saving money. I want to buy a house.|I'm saving money in order to buy a house.;I'm saving money so that I can buy a house.|Purpose.
            O|Put the paragraph in order.|I've changed my routine this year.;I get up at six in order to exercise.;I prepare my lunch the night before so that I don't eat junk food.;And I switch off my phone at ten in order to sleep well.|Topic, then three purposes.
            W|Write three sentences about why you do things in your daily routine. Use in order to and so that.|I leave home early in order to avoid traffic. I carry a water bottle so that I don't get thirsty. I read before bed in order to relax.|20
            W|Write two sentences about why you are learning English.|I'm learning English in order to get a better job. I practise every day so that I can speak confidently.|14
            F|I'm putting on sunscreen ___ that I don't get burnt.|so|so that.
            X|I called him for to tell him the news.|I called him to tell him the news.;I called him in order to tell him the news.|to + verb (no for).
            M|Choose the correct sentence.|Close the window so that the rain doesn't come in.|Close the window so that the rain don't come in.|Close the window in order the rain doesn't come in.|so that + subject + verb.
            A|We booked early so that we could get good seats.
            """),
        B1Topic("gr-b1-phrasal-separable", 65, phrasal, "turn it off / look after the children", """
            F|It's dark. Can you turn the light ___?|on|turn on.
            F|Turn it ___, please. I'm trying to sleep.|off|turn it off.
            F|I'm looking ___ my keys. Have you seen them?|for|look for (not separable).
            F|Can you pick me ___ at six?|up|pick me up.
            F|She takes ___ her mother. They look the same.|after|take after (not separable).
            F|Could you fill ___ your details on this page?|in;out|fill in / fill out.
            F|Who looks ___ your children when you're at work?|after|look after.
            F|Don't throw that box ___. We can use it.|away|throw away.
            F|I ran ___ an old friend at the market.|into|run into = meet by chance.
            F|Put your jacket ___. It's cold outside.|on|put on.
            X|Turn off it, please.|Turn it off, please.|Pronoun in the middle.
            X|I'm looking my keys for.|I'm looking for my keys.;I am looking for my keys.|look for + object.
            X|Can you pick up me at the station?|Can you pick me up at the station?|Pronoun in the middle.
            X|She looks her little brother after.|She looks after her little brother.|look after + object.
            X|Please give back it tomorrow.|Please give it back tomorrow.|Pronoun in the middle.
            X|Take off them before you come in.|Take them off before you come in.|Pronoun in the middle.
            M|Choose the correct sentence.|Switch it off when you leave.|Switch off it when you leave.|Switch it when you leave off.|Pronoun in the middle.
            M|Choose the correct sentence.|I'm looking for a new flat.|I'm looking a new flat for.|I'm looking for it a new flat.|look for + object.
            M|Choose the correct sentence.|Can you look after my cat?|Can you look my cat after?|Can you look after it my cat?|look after + object.
            M|Choose the correct sentence.|Put them on before we go.|Put on them before we go.|Put them before we go on.|Pronoun in the middle.
            M|'I came across an old photo.' This means:|I found it by chance.|I lost it.|I took it.|come across = find by chance.
            A|Please turn the music down.
            A|Can you pick me up after work?
            A|I'm looking after my neighbour's dog.
            A|Fill in the form and give it back to me.
            T|Replace the noun with 'it'.|Turn off the TV.|Turn it off.|Pronoun in the middle.
            T|Replace the noun with 'them'.|Put on your shoes.|Put them on.|Pronoun in the middle.
            T|Replace the noun with 'her'.|Can you pick up my daughter from school?|Can you pick her up from school?|Pronoun in the middle.
            T|Replace the noun with 'him'.|I'm looking after my grandfather.|I'm looking after him.;I am looking after him.|Not separable: after him.
            T|Put the object in the middle.|Please switch off your phones.|Please switch your phones off.|Separable: switch your phones off.
            C|I found my old diary by chance. It was in a box.|I came across my old diary in a box.;I came across my old diary. It was in a box.|come across.
            C|My sister is caring for our mother. Our mother is ill.|My sister is looking after our mother because she is ill.;My sister is looking after our mother.|look after.
            C|I met my teacher by chance at the airport.|I ran into my teacher at the airport.|run into.
            O|Put the instructions in order.|Take off your shoes at the door.;Pick up a basket from the counter.;Fill in your name on the list.;When you finish, put your shoes back on.|Arrival, basket, list, leaving.
            W|Write three sentences about your morning routine with phrasal verbs (wake up, get up, put on, turn off...).|I wake up at six. I turn off the alarm and get up. I put on my uniform and pick up my bag.|18
            W|Write two sentences with a phrasal verb + pronoun (it / them / him / her).|My phone was on the floor, so I picked it up. My shoes were dirty, so I took them off.|14
            F|The car broke ___ on the highway.|down|break down (no object).
            X|Please don't throw away them.|Please don't throw them away.|Pronoun in the middle.
            M|Choose the correct sentence.|I need to look up this word in the dictionary.|I need to look this up word in the dictionary.|I need to look up it in the dictionary.|look up + noun / look it up.
            A|Could you turn the heating up?
            """),
        B1Topic("gr-b1-verb-preposition", 66, verbPrep, "depend on, apply for, belong to; discuss (no preposition)", """
            F|It depends ___ the weather.|on|depend on.
            F|She applied ___ a job at the bank.|for|apply for.
            F|Who does this bag belong ___?|to|belong to.
            F|I agree ___ you completely.|with|agree with.
            F|We're waiting ___ the bus.|for|wait for.
            F|He's always complaining ___ his boss.|about|complain about.
            F|Don't laugh ___ me!|at|laugh at.
            F|Can I pay ___ the tickets by card?|for|pay for.
            F|You can always rely ___ your family.|on|rely on.
            F|What are you worried ___?|about|worried about.
            X|We discussed about the plan.|We discussed the plan.|No preposition after discuss.
            X|It depends of the weather.|It depends on the weather.|depend on.
            X|I'm waiting the bus.|I'm waiting for the bus.;I am waiting for the bus.|wait for.
            X|She married with a doctor.|She married a doctor.|No preposition after marry.
            X|We reached to the station at six.|We reached the station at six.|No preposition after reach.
            X|I agree to you.|I agree with you.|agree with + person.
            M|Choose the correct sentence.|Listen to me, please.|Listen me, please.|Listen at me, please.|listen to.
            M|Choose the correct sentence.|We entered the room quietly.|We entered into the room quietly.|We entered to the room quietly.|No preposition after enter.
            M|Choose the correct question.|What are you looking at?|At what are you looking at?|What are you looking?|Preposition at the end.
            M|Choose the correct sentence.|She asked for a glass of water.|She asked a glass of water for.|She asked to a glass of water.|ask for.
            M|Choose the correct sentence.|I believe in hard work.|I believe on hard work.|I believe to hard work.|believe in.
            A|It depends on the price.
            A|Who does this phone belong to?
            A|We discussed the problem for an hour.
            A|She applied for a scholarship.
            T|Make a question ending with the preposition.|She is waiting for someone. (Who?)|Who is she waiting for?|Preposition at the end.
            T|Make a question ending with the preposition.|They are talking about something. (What?)|What are they talking about?|Preposition at the end.
            T|Correct the sentence.|Let's discuss about your salary.|Let's discuss your salary.|No preposition.
            T|Use 'depend on'.|Maybe we'll go. Maybe we won't. The traffic will decide.|It depends on the traffic.|depend on.
            T|Use 'apply for'.|I sent a form for a passport.|I applied for a passport.|apply for.
            C|This car is my uncle's.|This car belongs to my uncle.|belong to.
            C|I trust my best friend. She always helps me.|I can rely on my best friend.;I rely on my best friend.;I can depend on my best friend.|rely on.
            C|The customer was angry about the cold food. She told the manager.|The customer complained about the cold food.;The customer complained to the manager about the cold food.|complain about.
            O|Put the email in order.|Dear Sir,;I am writing to apply for the post of sales manager.;I believe in teamwork and hard work.;I look forward to discussing the role with you.|Greeting, purpose, belief, closing.
            W|Write three sentences with depend on, worry about and agree with.|My plans depend on the weather. I worry about my parents' health. I agree with my friend about most things.|16
            W|Write two questions that end with a preposition.|What are you thinking about? Who did you go with?|8
            F|I'm not very interested ___ politics.|in|interested in.
            X|I'm listening music.|I'm listening to music.;I am listening to music.|listen to.
            M|Choose the correct sentence.|Can you look for my glasses?|Can you look my glasses?|Can you look to my glasses?|look for = search.
            A|What is this book about?
            """),
    )
}
