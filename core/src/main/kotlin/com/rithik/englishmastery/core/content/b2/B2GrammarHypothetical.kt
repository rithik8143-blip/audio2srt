package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section B (syllabus 10–19): hypothetical meaning. */
internal object B2GrammarHypothetical {

    private val third = rule("b2-third-conditional", "Third conditional", B2, TENSES,
        "Use the third conditional to imagine a different past: something that did not happen, and its result.",
        """
        Form: If + past perfect, would have + past participle. If I had known, I would have helped you.
        Both halves are about the past, and both are imaginary. (I didn't know, so I didn't help.)
        could have / might have instead of would have: If we had left earlier, we could have caught the train.
        Negative: If she hadn't missed the bus, she wouldn't have been late.
        The if-clause can come second (no comma): I would have called you if I had had your number.
        Never use 'would' in the if-clause: NOT If I would have known.
        """,
        listOf("If I had studied harder, I would have passed.", "If it hadn't rained, we would have played cricket.", "She might have got the job if she had applied earlier.", "What would you have done if you had lost your passport?"),
        listOf("If I would have known, I would have come." to "No 'would' in the if-clause: If I had known, I would have come.",
            "If he had asked me, I would helped him." to "would HAVE + past participle: I would have helped him.",
            "If we had left earlier, we would catch the train." to "Past result → we would have caught the train."),
        "Regrets, explaining past mistakes, discussing history and 'what if' stories.",
        "If + had done, would have done = imaginary past and its imaginary result.")

    private val mixedPastPresent = rule("b2-mixed-conditional-past-present", "Mixed conditional: past condition, present result", B2, TENSES,
        "Use this mixed conditional when an imaginary past would have a result now.",
        """
        Form: If + past perfect, would + verb (now). If I had taken that job, I would be rich now.
        The condition is in the past (I didn't take the job); the result is in the present (I'm not rich).
        Words like now, today, still often show the present result.
        Negative: If she hadn't moved to Delhi, she wouldn't know her husband.
        """,
        listOf("If I had saved more money, I wouldn't be worried now.", "If we hadn't missed the flight, we would be in Goa today.", "If he had listened to the doctor, he would be healthier now.", "If I hadn't learned English, I wouldn't have this job."),
        listOf("If I had eaten breakfast, I would have been hungry now." to "Present result → I wouldn't be hungry now.",
            "If I would have studied law, I would be a lawyer." to "Past condition → If I had studied law.",
            "If she took the medicine yesterday, she would feel better now." to "Past condition → If she had taken."),
        "Explaining how past decisions affect your life today.",
        "If + had done (past), would + verb (now).")

    private val mixedPresentPast = rule("b2-mixed-conditional-present-past", "Mixed conditional: present situation, past result", B2, TENSES,
        "Use this mixed conditional when a general or present situation (which is not true) would have changed something in the past.",
        """
        Form: If + past simple (general / present), would have + past participle (past).
        If I spoke French, I would have understood the film last night. (I don't speak French, so I didn't understand.)
        If he weren't so shy, he would have asked her to dance.
        The condition is a permanent or present fact about a person or situation; the result was in the past.
        """,
        listOf("If I were taller, I would have joined the basketball team.", "If she weren't afraid of flying, she would have come with us.", "If I didn't have so much work, I would have gone to the party.", "If he were more organised, he wouldn't have missed the deadline."),
        listOf("If I had been good at maths, I would have become an engineer. (I'm still bad at maths.)" to "Permanent present fact → If I were good at maths, I would have become an engineer.",
            "If I spoke Tamil, I would understand the film yesterday." to "Past result → I would have understood.",
            "If he wasn't lazy, he would finish the project last week." to "Past result → he would have finished."),
        "Explaining past results through someone's character, abilities or general situation.",
        "If + past simple (general fact), would have done (past result).")

    private val wishPast = rule("b2-wish-past-perfect", "wish and if only + past perfect", B2, TENSES,
        "Use wish or if only + past perfect to express regret about the past.",
        """
        I wish I had studied harder. (I didn't, and now I regret it.)
        If only I hadn't said that! (stronger, more emotional)
        Compare: I wish I knew the answer. (present: I don't know) / I wish I had known the answer. (past: I didn't know)
        could have + past participle after wish: I wish I could have been there.
        """,
        listOf("I wish I had brought my umbrella.", "If only we had left earlier!", "She wishes she hadn't sold her old car.", "I wish I could have seen your face!"),
        listOf("I wish I studied harder last year." to "Past regret → I wish I had studied harder.",
            "I wish I would have listened to you." to "wish + past perfect: I wish I had listened to you.",
            "If only I didn't eat so much yesterday." to "Past → If only I hadn't eaten so much yesterday."),
        "Talking about regrets, apologising, reflecting on past choices.",
        "wish / if only + had done = regret about the past.")

    private val wishWould = rule("b2-wish-would", "wish + would", B2, TENSES,
        "Use wish + would to complain about someone's annoying behaviour or to say you want a situation to change.",
        """
        I wish you would stop interrupting me. (= please stop)
        I wish it would stop raining. (things we can't control)
        We don't use wish + would about ourselves: NOT I wish I would... (use I wish I could / I wish I didn't).
        wouldn't for things people keep doing: I wish he wouldn't leave his shoes in the hall.
        Compare: I wish you were here (a state) / I wish you would call more often (behaviour).
        """,
        listOf("I wish you would listen to me.", "I wish the neighbours wouldn't play music so late.", "I wish it would snow this year.", "She wishes her son would tidy his room."),
        listOf("I wish I would have more free time." to "Not with 'I': I wish I had more free time.",
            "I wish you will stop shouting." to "wish + would: I wish you would stop shouting.",
            "I wish he wouldn't to talk so loudly." to "wouldn't + base verb: I wish he wouldn't talk so loudly."),
        "Complaining, expressing frustration, hoping for change.",
        "wish + someone + would / wouldn't = I want them to change their behaviour.")

    private val itsTime = rule("b2-its-time", "It's time / It's high time + past simple", B2, TENSES,
        "Use It's time / It's high time + subject + past simple to say that something should happen now (or should already have happened).",
        """
        It's time we went home. (= we should go now)
        It's high time you found a job. (stronger: it's already late)
        It's about time the council repaired this road. (criticism)
        It's time + to + verb for a general statement: It's time to go.
        The verb is past in form, but the meaning is present.
        """,
        listOf("It's time we left.", "It's high time you started revising.", "It's about time they fixed the lift.", "It's time to say goodbye."),
        listOf("It's time we go home." to "Past simple: It's time we went home.",
            "It's high time you will get a job." to "It's high time you got a job.",
            "It's time for we leave." to "It's time we left / It's time for us to leave."),
        "Telling people (or yourself) that something is overdue, criticising delays.",
        "It's (high / about) time + subject + past simple = it should happen now.")

    private val wouldRather = rule("b2-would-rather-past", "would rather + subject + past simple", B2, TENSES,
        "Use would rather + another person + past simple to say what you prefer someone else to do.",
        """
        Same subject: I'd rather stay at home. (would rather + base verb)
        Different subject: I'd rather you stayed at home. (would rather + someone + past simple, present meaning)
        Negative: I'd rather you didn't tell anyone.
        Polite refusal: Do you mind if I smoke? — I'd rather you didn't.
        would sooner works the same way: I'd sooner you asked me first.
        """,
        listOf("I'd rather you didn't smoke in here.", "She'd rather her son studied medicine.", "We'd rather you came on Saturday.", "Would you rather I called you tomorrow?"),
        listOf("I'd rather you stay here." to "Different subject → past: I'd rather you stayed here.",
            "I'd rather you don't tell her." to "I'd rather you didn't tell her.",
            "I'd rather to go by train." to "Same subject → base verb: I'd rather go by train."),
        "Polite preferences and refusals at home and at work.",
        "would rather + base verb (me) · would rather + someone + past simple (them).")

    private val ifAlternatives = rule("b2-if-alternatives", "Alternatives to if: provided, as long as, on condition that, supposing", B2, CLAUSES,
        "Several expressions can replace 'if' to make conditions more exact or more formal.",
        """
        provided (that) / providing (that): only if. You can borrow my car provided you fill it up.
        as long as / so long as: only if (informal). I'll come as long as I finish work on time.
        on condition that: a formal condition. They lent us the money on condition that we paid it back in a year.
        supposing / suppose / what if: imagine. Supposing you won the lottery, what would you do?
        even if: the result is the same in any case. I'll go even if it rains.
        Use the present for future meaning after these words: provided it doesn't rain (NOT won't rain).
        """,
        listOf("You can stay out late as long as you call me.", "The bank will lend you the money provided you have a job.", "Supposing the train is late, what will we do?", "I'm going to the beach even if it rains."),
        listOf("I'll help you provided you will help me." to "Present after provided: provided you help me.",
            "Even it rains, we'll go." to "even IF: Even if it rains, we'll go.",
            "As long you're careful, it's safe." to "as long AS: As long as you're careful."),
        "Agreements, rules, negotiations, contracts and hypothetical questions.",
        "provided / as long as = only if · on condition that = formal · supposing = imagine · even if = in any case.")

    private val inverted = rule("b2-inverted-conditionals", "Inverted conditionals: Should you..., Had I..., Were I...", B2, CLAUSES,
        "In formal English, we can leave out 'if' and put should, had or were before the subject.",
        """
        Should + subject + verb (first conditional, formal): Should you need any help, please call me. (= If you need help...)
        Had + subject + past participle (third conditional): Had I known, I would have come. (= If I had known...)
        Were + subject + to + verb / were + subject (second conditional): Were I in your position, I would accept. / Were she to resign, we would be in trouble.
        Negative: Had we not left early, we would have missed the flight. (NOT Hadn't we left)
        Common in formal emails, notices and writing.
        """,
        listOf("Should you have any questions, do not hesitate to contact us.", "Had I known about the traffic, I would have taken the train.", "Were I you, I would accept the offer.", "Had she not helped me, I would never have finished."),
        listOf("Should you will need help, call me." to "Should + subject + base verb: Should you need help.",
            "Hadn't I seen the sign, I would have got lost." to "Negative: Had I not seen the sign.",
            "Had I know, I would have told you." to "Had + past participle: Had I known."),
        "Formal emails, business letters, customer notices, essays.",
        "Should you... = If you... · Had I done... = If I had done... · Were I... = If I were...")

    private val butFor = rule("b2-but-for-otherwise", "but for, without, otherwise, or else", B2, CLAUSES,
        "These words express conditions without using a full if-clause.",
        """
        but for + noun (formal) / without + noun: But for your help, I would have failed. (= If you hadn't helped me...)
        Without the internet, our work would be impossible. (= If there were no internet...)
        otherwise / or else = if not: Take a map; otherwise, you'll get lost. / Hurry up, or else we'll miss the bus.
        The main clause uses the normal conditional verb (would / would have / will).
        """,
        listOf("But for the rain, we would have won the match.", "Without your support, I couldn't have done it.", "Write it down; otherwise, you'll forget.", "Leave now, or else you'll be late."),
        listOf("But for you helped me, I would have failed." to "but for + noun: But for your help.",
            "Without water, we will die in a few days." to "Imaginary condition → we would die.",
            "Book now, otherwise you don't get a seat." to "Future result: otherwise you won't get a seat."),
        "Thanking people, explaining what made a difference, giving warnings.",
        "but for / without + noun = if it weren't for / if it hadn't been for · otherwise / or else = if not.")

    val rules = listOf(third, mixedPastPresent, mixedPresentPast, wishPast, wishWould, itsTime, wouldRather, ifAlternatives, inverted, butFor)

    val topics = listOf(
        B2Topic("gr-b2-third-conditional", 10, third, "If I had known, I would have helped you.", """
            F|If I ___ (know) you were in hospital, I would have visited you.|had known;'d known|If + past perfect.
            F|If we had left on time, we ___ (catch) the train.|would have caught;'d have caught;could have caught|would have + past participle.
            F|She ___ (not / fail) the exam if she had studied.|wouldn't have failed;would not have failed|Negative result.
            F|If it ___ (not / rain), we would have gone to the beach.|hadn't rained;had not rained|Negative condition.
            F|What would you have done if you ___ (lose) your passport?|had lost;'d lost|Question with third conditional.
            F|If they had asked me, I ___ (help) them.|would have helped;'d have helped|Result in the past.
            F|He might have won if he ___ (train) harder.|had trained;'d trained|might have = possible result.
            F|If I hadn't eaten so much, I ___ (not / feel) sick last night.|wouldn't have felt;would not have felt|Past result.
            F|We ___ (miss) the flight if the taxi hadn't come quickly.|would have missed;'d have missed;might have missed|Imaginary past result.
            F|If you had told me earlier, I ___ have booked a table.|could;would|could have = possible.
            F|If she ___ (take) the job in Dubai, she would have earned more.|had taken;'d taken|Past perfect.
            F|Would you have gone to the party if you ___ (be) invited?|had been|Passive: had been invited.
            X|If I would have known, I would have come.|If I had known, I would have come.;If I'd known, I would have come.|No would in the if-clause.
            X|If he had asked me, I would helped him.|If he had asked me, I would have helped him.|would HAVE.
            X|If we had left earlier, we would catch the bus.|If we had left earlier, we would have caught the bus.|Past result.
            X|If she studied harder, she would have passed last year.|If she had studied harder, she would have passed last year.|Past condition → had studied.
            X|If it hadn't been raining, we would have went out.|If it hadn't been raining, we would have gone out.|go → gone.
            X|If I had have more time, I would have finished.|If I had had more time, I would have finished.|had had.
            X|I would have called you if I would have had your number.|I would have called you if I had had your number.|No would in the if-clause.
            X|If they hadn't help us, we would have been lost.|If they hadn't helped us, we would have been lost.|Past participle.
            M|'If she had taken a taxi, she wouldn't have been late.' What happened?|She didn't take a taxi and she was late.|She took a taxi and was on time.|She will take a taxi.|Third conditional = opposite of reality.
            M|Choose the correct sentence.|If I had seen him, I would have said hello.|If I saw him, I would have said hello yesterday.|If I would have seen him, I said hello.|If + had done, would have done.
            M|Which sentence expresses a possible (not certain) past result?|If we had hurried, we might have caught the train.|If we hurry, we'll catch the train.|We hurried and caught the train.|might have = possible.
            M|Choose the correct question.|What would you have done if you had missed the exam?|What would you do if you had missed the exam yesterday would?|What you would have done if you missed the exam?|would have + had done.
            M|'I wouldn't have met my wife if I hadn't moved to Pune.' Which is true?|He moved to Pune and met his wife.|He didn't move to Pune.|He didn't meet his wife.|Both halves are the opposite.
            M|Which sentence is NOT correct?|If I had knew, I would have helped.|If I had known, I would have helped.|If I'd known, I'd have helped.|know → known.
            A|If I had known about the meeting, I would have come.
            A|We would have won if our best player hadn't been injured.
            A|If you had asked me, I could have helped you.
            A|What would you have done in my position?
            A|If the alarm had rung, I wouldn't have been late.
            T|Rewrite as a third conditional.|I didn't know your address, so I didn't send a card.|If I had known your address, I would have sent a card.;If I'd known your address, I'd have sent a card.;If I had known your address, I would have sent you a card.|If + had done, would have done.
            T|Rewrite as a third conditional.|We missed the bus because we left late.|If we hadn't left late, we wouldn't have missed the bus.;If we had left on time, we wouldn't have missed the bus.;If we had left earlier, we wouldn't have missed the bus.|Opposite of reality.
            T|Rewrite with 'might have'.|She didn't apply, so she didn't get the job. (possible result)|If she had applied, she might have got the job.;If she had applied, she might have gotten the job.|might have = possible.
            T|Rewrite with 'could have'.|I didn't have a car, so I couldn't drive you.|If I had had a car, I could have driven you.|could have = ability.
            T|Put the if-clause second.|If he had trained harder, he would have won.|He would have won if he had trained harder.|No comma when if comes second.
            T|Make a question.|You lost your job. What did you do? (imagine)|What would you have done if you had lost your job?|Hypothetical past question.
            C|You didn't bring a jacket and you got cold. Express the regret with a conditional.|If I had brought a jacket, I wouldn't have got cold.;If I had brought a jacket, I wouldn't have been cold.;If I'd brought a jacket, I wouldn't have got cold.|Third conditional.
            C|Your friend helped you, so you passed. Thank her with a conditional.|If you hadn't helped me, I wouldn't have passed.;If you hadn't helped me, I would have failed.|Third conditional.
            C|The match was cancelled because of the storm. Explain with a conditional.|If there hadn't been a storm, the match wouldn't have been cancelled.;If it hadn't been for the storm, the match wouldn't have been cancelled.|Third conditional.
            O|Put the story in order.|Last month I missed my train to Chennai.;If I had left home ten minutes earlier, I would have caught it.;But on the next train I met an old school friend.;If I hadn't missed the first train, I wouldn't have seen her again.|Event, regret, twist, positive conditional.
            W|Write two sentences about a past event and how things would have been different.|If I hadn't gone to that party, I wouldn't have met my best friend. If it hadn't rained, we would have had the wedding outside.|20
            W|Write one third conditional sentence about a mistake you made.|If I had checked the date, I wouldn't have missed the exam.|10
            W|Write a question to a friend using the third conditional.|What would you have studied if you hadn't chosen engineering?|8
            """),
        B2Topic("gr-b2-mixed-conditional-past-present", 11, mixedPastPresent, "If I had taken that job, I would be rich now.", """
            F|If I had taken that job in Dubai, I ___ (be) rich now.|would be;'d be|Past condition, present result.
            F|If she ___ (not / move) to Pune, she wouldn't know her husband.|hadn't moved;had not moved|Past condition.
            F|If we had bought the house in 2010, it ___ (be) worth twice as much today.|would be;'d be|Present result.
            F|If he had listened to the doctor, he ___ (not / be) in hospital now.|wouldn't be;would not be|Negative present result.
            F|If I ___ (eat) breakfast, I wouldn't be so hungry now.|had eaten;'d eaten|Past condition.
            F|If you had studied medicine, you ___ (be) a doctor now.|would be;'d be|Present result.
            F|If they ___ (not / miss) the flight, they would be in Paris right now.|hadn't missed;had not missed|Past condition.
            F|If I had learned to drive, I ___ (not / need) to take the bus every day.|wouldn't need;would not need|Present result.
            F|If the company hadn't made those mistakes, it ___ (still / exist) today.|would still exist|Present result with 'still'.
            F|We would be at the beach now if it ___ (not / rain) this morning.|hadn't rained;had not rained|Past condition after the result.
            F|If I had saved more money, I ___ (can) afford a car now.|could|could = present ability.
            F|If you ___ (charge) your phone last night, it wouldn't be dead now.|had charged;'d charged|Past condition.
            X|If I had eaten breakfast, I would have been hungry now.|If I had eaten breakfast, I wouldn't be hungry now.|Present result with 'now'.
            X|If I would have studied law, I would be a lawyer.|If I had studied law, I would be a lawyer.|Past condition: had studied.
            X|If she took the medicine yesterday, she would feel better now.|If she had taken the medicine yesterday, she would feel better now.|Past condition.
            X|If we hadn't sold our car, we would had a car now.|If we hadn't sold our car, we would have a car now.|Present result: would have (possess).
            X|If he had married her, he will be happy now.|If he had married her, he would be happy now.|would + verb.
            X|If I had accepted the offer, I would working in London now.|If I had accepted the offer, I would be working in London now.|would be + -ing.
            X|If they had built the metro earlier, the traffic wouldn't being so bad today.|If they had built the metro earlier, the traffic wouldn't be so bad today.|wouldn't be.
            X|If I hadn't lost my keys, I would be at home since an hour.|If I hadn't lost my keys, I would be at home now.;If I hadn't lost my keys, I would have been at home an hour ago.|Clear time reference.
            M|'If I had saved money, I would have a car now.' Which is true?|I didn't save money, and I don't have a car.|I saved money and have a car.|I will save money.|Past condition, present result.
            M|Which sentence is a mixed conditional (past → present)?|If I had studied harder, I would have a better job now.|If I study harder, I'll get a better job.|If I had studied harder, I would have passed.|Past condition + now.
            M|Choose the correct sentence.|If we had left earlier, we would be there by now.|If we left earlier, we would be there by now yesterday.|If we had left earlier, we will be there now.|would + verb for now.
            M|Choose the best ending: 'If I hadn't stayed up so late last night, ...'|I wouldn't be so tired now.|I won't be so tired now.|I wasn't so tired now.|Present result.
            M|'If she had accepted the job, she would be living in Canada.' Where does she live now?|Not in Canada|In Canada|We don't know if she's alive|Opposite of reality.
            M|Which word often signals the present result in a mixed conditional?|now|yesterday|ago|now / today / still.
            A|If I had studied engineering, I would have a better salary now.
            A|If we hadn't moved here, we wouldn't know these wonderful people.
            A|She would be a famous singer now if she had continued her lessons.
            A|If you had taken my advice, you wouldn't be in this mess.
            A|If I had learnt Spanish at school, I could speak it now.
            T|Rewrite as a mixed conditional.|I didn't go to bed early, so I'm tired now.|If I had gone to bed early, I wouldn't be tired now.;If I'd gone to bed early, I wouldn't be tired now.|Past → present.
            T|Rewrite as a mixed conditional.|He didn't accept the promotion, so he isn't a manager now.|If he had accepted the promotion, he would be a manager now.|Past → present.
            T|Rewrite as a mixed conditional.|We spent all our money on holiday, so we can't buy a new sofa now.|If we hadn't spent all our money on holiday, we could buy a new sofa now.;If we hadn't spent all our money on holiday, we would be able to buy a new sofa now.|could = present ability.
            T|Rewrite as a mixed conditional.|They didn't build a dam, so the village floods every year.|If they had built a dam, the village wouldn't flood every year.|Present general result.
            T|Put the result first.|If I had taken the earlier train, I would be home now.|I would be home now if I had taken the earlier train.|Result first, no comma.
            T|Change to a mixed conditional with a present result.|If she had moved to Mumbai, she would have become an actor.|If she had moved to Mumbai, she would be an actor now.|Present result.
            C|You didn't learn to swim as a child. Now you can't swim with your friends. Express this.|If I had learnt to swim as a child, I could swim with my friends now.;If I had learned to swim as a child, I could swim with my friends now.;If I had learnt to swim as a child, I would be able to swim with my friends now.|Mixed conditional.
            C|You forgot to buy milk, so there's no milk for tea now.|If I hadn't forgotten to buy milk, we would have milk for tea now.;If I had bought milk, we would have milk for tea now.;If I had remembered to buy milk, there would be milk for tea now.|Mixed conditional.
            C|Your friend chose design, not medicine. Now she loves her job. Imagine the alternative.|If she had chosen medicine, she wouldn't be so happy now.;If she had studied medicine, she wouldn't love her job now.|Mixed conditional.
            O|Put the paragraph in order.|Ten years ago, I had the chance to study in Australia.;I said no because I didn't want to leave my family.;If I had gone, my life would be completely different now.;But I wouldn't have my wonderful wife and children.|Past chance, decision, imagined present, reflection.
            W|Write two mixed conditional sentences about how a past decision affects your life now.|If I hadn't learned English, I wouldn't have this job now. If I had moved to Bengaluru, I would be closer to my sister.|20
            W|Write one mixed conditional sentence with 'now' or 'today'.|If I had saved money last year, I would be on holiday today.|11
            W|Write a sentence about a historical event and how the world would be different today.|If the internet hadn't been invented, people would still be writing letters.|10
            """),
        B2Topic("gr-b2-mixed-conditional-present-past", 12, mixedPresentPast, "If I spoke French, I would have understood the film.", """
            F|If I ___ (speak) Japanese, I would have understood the instructions.|spoke|General present fact → past simple.
            F|If she weren't afraid of flying, she ___ (come) to Singapore with us last month.|would have come;'d have come|Past result.
            F|If he ___ (be) more careful, he wouldn't have broken his phone.|were;was|Character → were/was.
            F|If I didn't have a meeting this afternoon, I ___ (accept) your invitation.|would have accepted;'d have accepted|Past result of a present situation.
            F|If we ___ (live) closer to the office, we wouldn't have been late so often.|lived|General situation → past simple.
            F|If you weren't so stubborn, you ___ (apologise) yesterday.|would have apologised;would have apologized;'d have apologised|Past result.
            F|If he ___ (not / be) so shy, he would have asked her to dance.|weren't;wasn't;were not;was not|Character → past simple.
            F|If I ___ (know) how to cook, I would have made dinner for everyone.|knew|Ability → past simple.
            F|If Ravi were taller, he ___ (join) the basketball team.|would have joined;'d have joined;could have joined|Past result.
            F|If she ___ (not / be) allergic to cats, she would have adopted the kitten.|weren't;wasn't;were not;was not|Permanent fact.
            F|If I had a car, I ___ (drive) you to the airport last night.|would have driven;'d have driven;could have driven|Past result.
            F|If the restaurant ___ (be) cheaper, we would have eaten there.|were;was|General situation.
            X|If I spoke Tamil, I would understand the film yesterday.|If I spoke Tamil, I would have understood the film yesterday.|Past result.
            X|If he wasn't lazy, he would finish the project last week.|If he wasn't lazy, he would have finished the project last week.;If he weren't lazy, he would have finished the project last week.|Past result.
            X|If I had been good at maths, I would have become an engineer. (I'm still bad at maths.)|If I were good at maths, I would have become an engineer.;If I was good at maths, I would have become an engineer.|Permanent present fact → past simple.
            X|If she would be braver, she would have spoken up.|If she were braver, she would have spoken up.;If she was braver, she would have spoken up.|No would in the if-clause.
            X|If I didn't have to work, I would come to your party last Saturday.|If I didn't have to work, I would have come to your party last Saturday.|would have + past participle.
            X|If they were richer, they would have buy a bigger house.|If they were richer, they would have bought a bigger house.|Past participle.
            X|If I am more confident, I would have applied for the job.|If I were more confident, I would have applied for the job.;If I was more confident, I would have applied for the job.|Past simple for unreal present.
            X|If he knew Hindi, he would has understood the joke.|If he knew Hindi, he would have understood the joke.|would HAVE.
            M|'If I weren't so busy, I would have called you.' Which is true?|I'm generally busy, and I didn't call.|I wasn't busy and I called.|I'll call you tomorrow.|Present fact → past result.
            M|Which sentence is a mixed conditional (present → past)?|If I knew her number, I would have phoned her.|If I had known her number, I would have phoned her.|If I know her number, I'll phone her.|Past simple + would have done.
            M|Choose the correct sentence.|If she were more organised, she wouldn't have lost the file.|If she was more organised, she won't have lost the file.|If she were more organised, she doesn't lose the file.|wouldn't have + past participle.
            M|Choose the best ending: 'If I weren't allergic to nuts, ...'|I would have tried the cake at the party.|I will try the cake at the party.|I had tried the cake.|Past result.
            M|'If he spoke better English, he would have got the job.' Why didn't he get the job?|His English isn't good enough.|He didn't apply.|He got another job.|Present fact as the reason.
            M|Which if-clause describes a permanent situation?|If I weren't so short,|If I hadn't missed the bus,|If it hadn't rained yesterday,|Permanent fact → past simple.
            A|If I weren't so shy, I would have spoken to her.
            A|If we had more money, we would have gone abroad last summer.
            A|If he knew the area, he wouldn't have got lost.
            A|If she were more patient, she would have waited for us.
            A|If I didn't live so far away, I would have visited you more often.
            T|Rewrite as a mixed conditional.|I'm not a good swimmer, so I didn't join the race.|If I were a good swimmer, I would have joined the race.;If I was a good swimmer, I would have joined the race.|Present fact → past result.
            T|Rewrite as a mixed conditional.|She doesn't like spicy food, so she didn't order the curry.|If she liked spicy food, she would have ordered the curry.|Present fact → past result.
            T|Rewrite as a mixed conditional.|He's very forgetful, so he forgot our anniversary.|If he weren't so forgetful, he wouldn't have forgotten our anniversary.;If he wasn't so forgetful, he wouldn't have forgotten our anniversary.|Character → past result.
            T|Rewrite as a mixed conditional.|I don't have a printer, so I couldn't print the tickets.|If I had a printer, I could have printed the tickets.;If I had a printer, I would have printed the tickets.|Possession → past result.
            T|Put the result first.|If I spoke German, I would have understood the guide.|I would have understood the guide if I spoke German.|Result first.
            T|Rewrite as a mixed conditional.|We don't live near the sea, so we didn't go swimming every day last summer.|If we lived near the sea, we would have gone swimming every day last summer.|Present fact → past result.
            C|You can't drive. Yesterday your friend needed a lift and you couldn't help. Express this.|If I could drive, I would have given her a lift.;If I could drive, I would have helped her yesterday.;If I knew how to drive, I would have given my friend a lift.|Mixed conditional.
            C|Your brother is very impatient. He left the queue and missed the concert.|If he weren't so impatient, he wouldn't have missed the concert.;If he wasn't so impatient, he wouldn't have left the queue.;If he were more patient, he wouldn't have missed the concert.|Mixed conditional.
            C|You don't like horror films, so you didn't watch the film last night.|If I liked horror films, I would have watched the film last night.|Mixed conditional.
            O|Put the paragraph in order.|My cousin is very confident.;Last year, a TV company was looking for presenters.;She applied and got the job immediately.;If I were as confident as her, I would have applied too.|Character, situation, result, mixed conditional.
            W|Write two mixed conditional sentences about how your character or abilities affected a past event.|If I were better at maths, I would have studied engineering. If I didn't hate crowds, I would have gone to the concert.|18
            W|Write one mixed conditional sentence about a friend.|If Priya weren't so busy, she would have come to my birthday party.|11
            W|Write a sentence explaining a past decision with a present fact.|If I didn't love animals so much, I wouldn't have become a vet.|11
            """),
        B2Topic("gr-b2-wish-past-perfect", 13, wishPast, "I wish I had studied harder. If only I hadn't said that!", """
            F|I wish I ___ (bring) my umbrella. I'm soaking wet.|had brought;'d brought|wish + past perfect.
            F|If only we ___ (leave) home earlier!|had left;'d left|If only + past perfect.
            F|She wishes she ___ (not / sell) her grandmother's ring.|hadn't sold;had not sold|Negative regret.
            F|I wish I ___ (listen) to your advice last year.|had listened;'d listened|Past regret.
            F|If only I ___ (not / say) that to her!|hadn't said;had not said|Strong regret.
            F|I wish I could ___ (be) at your wedding.|have been|wish + could have + past participle.
            F|Do you wish you ___ (study) something different at university?|had studied;'d studied|Question.
            F|He wishes he ___ (take) more photos on the trip.|had taken;'d taken|Past regret.
            F|I wish I ___ (know) the answer now. (present)|knew|Present wish → past simple.
            F|I wish I ___ (know) about the sale yesterday. (past)|had known;'d known|Past wish → past perfect.
            F|If only the bus ___ (come) on time this morning!|had come;'d come|Past regret.
            F|They wish they ___ (not / buy) such an expensive car.|hadn't bought;had not bought|Negative regret.
            X|I wish I studied harder last year.|I wish I had studied harder last year.;I wish I'd studied harder last year.|Past regret → past perfect.
            X|I wish I would have listened to you.|I wish I had listened to you.;I wish I'd listened to you.|wish + past perfect.
            X|If only I didn't eat so much yesterday.|If only I hadn't eaten so much yesterday.|Past → past perfect.
            X|She wishes she has gone to the party.|She wishes she had gone to the party.|Past perfect.
            X|I wish I had went to university.|I wish I had gone to university.|go → gone.
            X|I wish I can have met him.|I wish I could have met him.|could have + past participle.
            X|If only I had not forget her birthday.|If only I had not forgotten her birthday.;If only I hadn't forgotten her birthday.|forgotten.
            X|I wish I had knew about this earlier.|I wish I had known about this earlier.|known.
            M|'I wish I had gone to the concert.' Which is true?|I didn't go, and I regret it.|I went, and I enjoyed it.|I'm going next week.|Past regret.
            M|Choose the correct sentence.|If only I had saved some money!|If only I saved some money last year!|If only I would save some money yesterday!|If only + past perfect.
            M|Which sentence is about the PRESENT?|I wish I knew how to swim.|I wish I had known how to swim.|I wish I had learnt to swim.|wish + past simple = present.
            M|Choose the correct sentence.|She wishes she hadn't shouted at him.|She wishes she didn't shout at him yesterday.|She wishes she wouldn't shouted at him.|Negative past regret.
            M|'If only I hadn't sent that email!' The speaker:|sent the email and regrets it|didn't send the email|will send the email|Regret.
            M|Choose the correct sentence.|I wish I could have helped you more.|I wish I could helped you more.|I wish I can have helped you more.|could have + past participle.
            A|I wish I had taken more photos.
            A|If only we had booked the tickets earlier!
            A|She wishes she hadn't moved to such a big city.
            A|I wish I could have stayed longer.
            A|Do you ever wish you had chosen a different career?
            T|Express the regret with 'I wish'.|I didn't learn to play the guitar as a child.|I wish I had learnt to play the guitar as a child.;I wish I had learned to play the guitar as a child.;I wish I'd learnt to play the guitar as a child.|wish + past perfect.
            T|Express the regret with 'If only'.|I lost my temper with my sister.|If only I hadn't lost my temper with my sister.|If only + past perfect.
            T|Express the regret with 'I wish'.|I ate too much at the wedding.|I wish I hadn't eaten so much at the wedding.;I wish I hadn't eaten too much at the wedding.|Negative regret.
            T|Rewrite with 'wish' and 'could have'.|I'm sorry I couldn't come to your graduation.|I wish I could have come to your graduation.|could have + past participle.
            T|Change to a past regret.|I wish I knew his phone number.|I wish I had known his phone number.|Present → past.
            T|Express his regret with 'He wishes'.|He didn't accept the job offer.|He wishes he had accepted the job offer.|Third person.
            C|You didn't check the weather forecast, and now you're stuck in a storm. Express regret.|I wish I had checked the weather forecast.;If only I had checked the weather forecast!;I wish I'd checked the forecast.|wish + past perfect.
            C|You told your friend's secret to someone. You feel bad.|I wish I hadn't told anyone her secret.;If only I hadn't told her secret!;I wish I hadn't told her secret.|Negative regret.
            C|You missed your best friend's wedding because of work.|I wish I could have gone to my best friend's wedding.;I wish I had gone to my best friend's wedding.;If only I could have been at the wedding!|wish + could have / past perfect.
            O|Put the paragraph in order.|When I was at school, I hated studying.;I spent every evening playing video games.;Now I work in a job I don't enjoy.;I really wish I had worked harder back then.|Past, behaviour, present, regret.
            W|Write two sentences about things you regret, using 'I wish' and 'If only'.|I wish I had learnt to drive when I was younger. If only I hadn't spent so much money last month!|17
            W|Write one sentence about a regret someone else has.|My father wishes he had travelled more when he was young.|9
            W|Write a sentence using 'I wish I could have'.|I wish I could have seen my grandfather one last time.|9
            """),
        B2Topic("gr-b2-wish-would", 14, wishWould, "I wish you would stop interrupting me.", """
            F|I wish you ___ stop talking during the film.|would;'d|wish + would = complaint.
            F|I wish it ___ stop raining. I want to go out.|would|wish + would for situations we can't control.
            F|I wish my brother ___ (not / borrow) my clothes without asking.|wouldn't;would not|wish + wouldn't + verb.
            F|She wishes her husband ___ help more with the cooking.|would|Wanting a change in behaviour.
            F|I wish the neighbours ___ be quieter at night.|would|Complaint.
            F|I wish you ___ (call) me more often.|would call;'d call|wish + would + verb.
            F|I wish I ___ (have) more free time. (not 'would')|had|About yourself → past simple.
            F|I wish the bus ___ come. We've been waiting for ages!|would|Impatience.
            F|I wish people ___ (not / drop) litter in the park.|wouldn't drop;would not drop|Complaint about behaviour.
            F|I wish you ___ (be) here with me. (state)|were;was|State → past simple.
            F|My parents wish I ___ (spend) less time on my phone.|would spend;spent|Behaviour → would / past simple.
            F|I wish I ___ (can) speak Japanese.|could|About yourself → could.
            X|I wish I would have more money.|I wish I had more money.|Not would with I.
            X|I wish you will stop shouting.|I wish you would stop shouting.|wish + would.
            X|I wish he wouldn't to talk so loudly.|I wish he wouldn't talk so loudly.|wouldn't + base verb.
            X|I wish you would be taller.|I wish you were taller.;I wish you was taller.|State → past simple.
            X|I wish it stops raining.|I wish it would stop raining.|wish + would.
            X|I wish my sister would stopped using my laptop.|I wish my sister would stop using my laptop.|would + base verb.
            X|I wish you don't leave your socks on the floor.|I wish you wouldn't leave your socks on the floor.|wish + wouldn't.
            X|I wish I would know the answer.|I wish I knew the answer.|About yourself → past simple.
            M|'I wish you would listen to me.' What does the speaker want?|The other person to start listening|To listen to someone|To stop speaking|wish + would = change of behaviour.
            M|Which sentence is NOT correct?|I wish I would be rich.|I wish I were rich.|I wish you would hurry up.|No 'I wish I would'.
            M|Choose the correct sentence.|I wish the traffic would move.|I wish the traffic moves.|I wish the traffic will move.|wish + would.
            M|Which sentence complains about someone's habit?|I wish you wouldn't leave the door open.|I wish you were here.|I wish I had a dog.|wouldn't = complaint.
            M|Choose the correct sentence for a STATE.|I wish my flat were bigger.|I wish my flat would be bigger.|I wish my flat will be bigger.|States → past simple.
            M|'I wish it would snow.' The speaker:|wants it to snow|is happy it is snowing|thinks it snowed yesterday|Wish for change.
            A|I wish you would stop complaining.
            A|I wish it would stop raining.
            A|I wish my neighbours wouldn't park in front of my gate.
            A|She wishes her son would call her more often.
            A|I wish the government would do something about pollution.
            T|Complain with 'I wish ... would'.|My flatmate never washes his dishes.|I wish my flatmate would wash his dishes.|wish + would.
            T|Complain with 'I wish ... wouldn't'.|You always interrupt me.|I wish you wouldn't interrupt me.|wish + wouldn't.
            T|Express a wish about the weather.|The rain won't stop.|I wish it would stop raining.;I wish the rain would stop.|wish + would.
            T|Express a wish about yourself (no 'would').|I can't play the piano.|I wish I could play the piano.|wish + could.
            T|Express a wish about a state.|My room is too small.|I wish my room were bigger.;I wish my room was bigger.|State → past simple.
            T|Complain politely with 'I wish'.|The children keep shouting.|I wish the children would stop shouting.;I wish the children wouldn't shout.|Behaviour → would.
            C|Your colleague always takes your chair. Complain to a friend.|I wish my colleague wouldn't take my chair.;I wish he wouldn't take my chair.;I wish he would stop taking my chair.|wish + wouldn't.
            C|You're waiting for an important email that hasn't arrived.|I wish the email would arrive.;I wish they would reply.;I wish they would send the email.|wish + would.
            C|Your father smokes. You want him to stop.|I wish my father would stop smoking.;I wish my dad would give up smoking.;I wish my father wouldn't smoke.|wish + would.
            O|Put the complaint in order.|I love my flatmate, but she has some annoying habits.;She's always playing music late at night.;I wish she would use headphones.;I also wish she wouldn't eat my food!|Intro, habit, wish, wish.
            W|Write two sentences complaining about other people's habits using 'I wish ... would/wouldn't'.|I wish my brother wouldn't use my phone without asking. I wish people would turn off their phones in the cinema.|17
            W|Write one wish about something you can't control.|I wish this traffic jam would end so I could get home.|10
            W|Write two sentences: one wish about yourself and one about another person.|I wish I could cook better. I wish my roommate would help with the cleaning.|12
            """),
        B2Topic("gr-b2-its-time", 15, itsTime, "It's time we went home. It's high time you found a job.", """
            F|It's late. It's time we ___ (go) home.|went|It's time + subject + past simple.
            F|It's high time you ___ (start) revising for your exams.|started|It's high time + past simple.
            F|It's about time the council ___ (repair) this road.|repaired|It's about time = criticism.
            F|It's time ___ say goodbye.|to|It's time + to + verb.
            F|You're thirty! It's high time you ___ (learn) to cook.|learnt;learned|Past simple.
            F|It's time the children ___ (be) in bed.|were|be → were.
            F|It's about time you ___ (tell) her the truth.|told|Past simple.
            F|It's time for ___ to leave.|us|It's time for + object + to-infinitive.
            F|It's high time the government ___ (do) something about pollution.|did|Past simple.
            F|Isn't it time you ___ (get) a new phone? That one is ancient.|got|Question form.
            F|It's time I ___ (visit) my grandparents. I haven't seen them for months.|visited|Past simple.
            F|It's about ___ the bus came. We've been waiting for an hour!|time|It's about time.
            X|It's time we go home.|It's time we went home.|Past simple.
            X|It's high time you will get a job.|It's high time you got a job.|Past simple.
            X|It's time for we leave.|It's time we left.;It's time for us to leave.|we left / for us to leave.
            X|It's about time they fix the lift.|It's about time they fixed the lift.|Past simple.
            X|It's time you to go to bed.|It's time you went to bed.;It's time for you to go to bed.|you went / for you to go.
            X|It's high time we have a holiday.|It's high time we had a holiday.|Past simple.
            X|It's time to we start the meeting.|It's time we started the meeting.;It's time to start the meeting.|we started / to start.
            X|It's about time the children are asleep.|It's about time the children were asleep.|were.
            M|'It's high time you found a job.' What does the speaker mean?|You should have found a job already.|You found a job a long time ago.|You will find a job soon.|Criticism: it's overdue.
            M|Choose the correct sentence.|It's time we started the meeting.|It's time we start the meeting.|It's time we will start the meeting.|Past simple.
            M|Choose the correct sentence.|It's time to go.|It's time going.|It's time for go.|It's time + to + verb.
            M|Which sentence is the strongest criticism?|It's about time you cleaned your room!|You could clean your room.|Maybe you should clean your room.|It's about time.
            M|'It's time I went.' When will the speaker go?|now|yesterday|in a year|Past form, present meaning.
            M|Choose the correct question.|Isn't it time you bought a new car?|Isn't it time you buy a new car?|Isn't it time you will buy a new car?|Past simple.
            A|It's time we went to bed.
            A|It's high time you apologised to her.
            A|It's about time they finished the new bridge.
            A|Isn't it time you got a haircut?
            A|It's time for us to make a decision.
            T|Rewrite with 'It's time'.|We should go now.|It's time we went.;It's time we went now.;It's time to go.|It's time + past simple.
            T|Rewrite with 'It's high time'.|You should have started looking for a flat weeks ago.|It's high time you started looking for a flat.|Overdue.
            T|Rewrite with 'It's about time'.|The company should give us a pay rise. It's long overdue.|It's about time the company gave us a pay rise.|Criticism.
            T|Rewrite with 'It's time for ... to'.|It's time we left.|It's time for us to leave.|for + object + to-infinitive.
            T|Rewrite as a question with 'Isn't it time'.|You should tell your parents.|Isn't it time you told your parents?|Question.
            T|Rewrite with 'It's high time'.|The city needs to build more parks now.|It's high time the city built more parks.|Past simple.
            C|It's midnight and your guests are still at your house. Hint politely that you should all sleep.|It's time we all went to bed.;I think it's time we went to bed.;It's getting late — it's time we went to bed.|It's time.
            C|Your friend has used the same old phone for ten years. Tease her.|It's high time you bought a new phone!;It's about time you got a new phone!;Isn't it time you bought a new phone?|It's high time.
            C|The lift in your building has been broken for three months. Complain.|It's about time they repaired the lift.;It's high time they fixed the lift.|It's about time.
            O|Put the conversation in order.|You've been working on that report all day.;I know, but it's still not finished.;It's time you took a break.;You're right. Let's get some tea.|Observation, reply, advice, agreement.
            W|Write two sentences using 'It's high time' and 'It's about time' about problems in your town.|It's high time the council cleaned the lake. It's about time they built a proper bus station.|14
            W|Write one sentence telling a friend that something is overdue.|It's high time you called your grandmother; she misses you.|8
            W|Write a sentence with 'It's time we' about your family or team.|It's time we planned our summer holiday.|5
            """),
        B2Topic("gr-b2-would-rather-past", 16, wouldRather, "I'd rather you didn't smoke in here.", """
            F|I'd rather you ___ (not / tell) anyone about this.|didn't tell;did not tell|would rather + someone + past simple.
            F|She'd rather her son ___ (study) medicine.|studied|Different subject → past simple.
            F|I'd rather ___ (cook) at home than eat out tonight.|cook|Same subject → base verb.
            F|We'd rather you ___ (come) on Saturday instead of Friday.|came|Past simple.
            F|Would you rather I ___ (call) you tomorrow?|called|Question with a different subject.
            F|Do you mind if I open the window? — I'd rather you ___.|didn't|Polite refusal.
            F|My parents would rather I ___ (live) closer to them.|lived|Past simple.
            F|I'd sooner you ___ (ask) me before borrowing my car.|asked|would sooner = would rather.
            F|He'd rather we ___ (not / bring) the dog.|didn't bring;did not bring|Negative.
            F|I'd rather ___ (walk) than take the bus.|walk|Same subject.
            F|The teacher would rather students ___ (write) in pen.|wrote|Past simple.
            F|I'd rather you ___ (be) honest with me.|were;was|be → were/was.
            X|I'd rather you stay here.|I'd rather you stayed here.|Different subject → past simple.
            X|I'd rather you don't tell her.|I'd rather you didn't tell her.|Negative past simple.
            X|I'd rather to go by train.|I'd rather go by train.|Same subject → base verb.
            X|She'd rather that her daughter will become a doctor.|She'd rather her daughter became a doctor.;She'd rather that her daughter became a doctor.|Past simple.
            X|Would you rather I come back later?|Would you rather I came back later?|Past simple.
            X|I'd rather you wouldn't smoke here.|I'd rather you didn't smoke here.|didn't, not wouldn't.
            X|We'd rather you paying in cash.|We'd rather you paid in cash.|Past simple.
            X|I'd rather staying at home.|I'd rather stay at home.|Base verb.
            M|'I'd rather you didn't use my laptop.' What does the speaker want?|You not to use the laptop|To use the laptop himself now|You to buy a laptop|would rather + past = preference about others.
            M|Choose the correct sentence.|I'd rather we met at the café.|I'd rather we meet at the café yesterday.|I'd rather we will meet at the café.|Past simple.
            M|Choose the correct sentence.|I'd rather go now.|I'd rather going now.|I'd rather to go now.|Same subject → base verb.
            M|Which is a polite refusal?|I'd rather you didn't.|I'd rather you did.|I'd rather.|Polite refusal.
            M|'Would you rather I drove?' When is the speaker talking about?|now or the future|only the past|last year|Past form, present meaning.
            M|Choose the correct sentence.|My boss would rather I worked from the office.|My boss would rather I work from the office yesterday.|My boss would rather me to work from the office.|would rather + someone + past simple.
            A|I'd rather you didn't mention it.
            A|Would you rather I came back tomorrow?
            A|She'd rather her children watched less TV.
            A|I'd rather cycle than sit in traffic.
            A|We'd rather you paid by card.
            T|Rewrite with 'I'd rather you'.|Please don't park here.|I'd rather you didn't park here.|Polite request.
            T|Rewrite with 'would rather'.|My mother prefers me to study engineering.|My mother would rather I studied engineering.|Different subject.
            T|Rewrite with 'Would you rather I'.|Do you prefer me to cook tonight?|Would you rather I cooked tonight?|Question.
            T|Rewrite with 'I'd rather'.|I prefer to take a taxi.|I'd rather take a taxi.|Same subject.
            T|Rewrite with 'I'd sooner'.|I'd prefer you to ask me first.|I'd sooner you asked me first.|would sooner.
            T|Refuse politely with 'I'd rather'.|Can I bring my friends to your house?|I'd rather you didn't.;I'd rather you didn't bring your friends.|Polite refusal.
            C|A colleague wants to share a story about you at a meeting. You don't want this.|I'd rather you didn't share that story.;I'd rather you didn't tell that story.;I'd rather you didn't mention it.|Polite refusal.
            C|Your parents want you to live at home, not in a hostel.|My parents would rather I lived at home.|Different subject.
            C|You prefer to meet in the morning. Tell your friend what you want her to do.|I'd rather we met in the morning.;I'd rather you came in the morning.|Different subject.
            O|Put the conversation in order.|Shall I pay for dinner tonight?;No, I'd rather you didn't.;Why not?;Because it's my turn — I'd rather pay myself.|Offer, refusal, question, reason.
            W|Write two sentences: what you would rather do and what you would rather someone else did.|I'd rather stay at home this weekend. I'd rather my friends came to my place.|12
            W|Write a polite refusal using 'I'd rather you didn't'.|I'd rather you didn't use my phone without asking.|7
            W|Write a sentence about what your parents or manager would rather you did.|My manager would rather I started work at nine.|7
            """),
        B2Topic("gr-b2-if-alternatives", 17, ifAlternatives, "You can stay as long as you call me. Supposing the train is late...", """
            F|You can borrow my bike as ___ as you bring it back tonight.|long|as long as = only if.
            F|They'll give you the loan ___ that you have a steady job.|provided;providing|provided that = only if.
            F|___ you won a million rupees, what would you do?|Supposing;Suppose|Supposing = imagine.
            F|I'm going to the beach ___ if it rains.|even|even if = in any case.
            F|She agreed to sing on ___ that nobody filmed her.|condition|on condition that.
            F|You can come with us provided you ___ (not / complain).|don't complain;do not complain|Present after provided.
            F|___ if the bus doesn't come? How will we get there?|What|What if...?
            F|I'll lend you the money as long as you ___ (pay) me back next month.|pay|Present for future.
            F|Providing the weather ___ (be) good, we'll eat outside.|is|Present for future.
            F|___ you were offered a job abroad, would you take it?|Supposing;Suppose;If|Imaginary situation.
            F|We'll go ahead with the plan ___ long as everyone agrees.|so;as|so long as / as long as.
            F|He'll get a bonus on condition that he ___ (reach) his targets.|reaches|Present.
            X|I'll help you provided you will help me.|I'll help you provided you help me.|Present after provided.
            X|Even it rains, we'll go.|Even if it rains, we'll go.|even IF.
            X|As long you're careful, it's safe.|As long as you're careful, it's safe.|as long AS.
            X|Supposing you will lose your job, what would you do?|Supposing you lost your job, what would you do?|Imaginary → past simple.
            X|She agreed on condition what we paid her.|She agreed on condition that we paid her.|on condition THAT.
            X|You can go out providing you will finish your homework first.|You can go out providing you finish your homework first.|Present.
            X|What if we will miss the train?|What if we miss the train?;What if we missed the train?|No will.
            X|I'll come with you even you don't want me to.|I'll come with you even if you don't want me to.|even if.
            M|'You can use my car as long as you drive carefully.' This means:|You can use it only if you drive carefully.|You can use it for a long time.|You can't use it.|as long as = only if.
            M|Which expression is most formal?|on condition that|as long as|if|Formal condition.
            M|Choose the correct sentence.|Supposing it rained, would the match be cancelled?|Supposing it will rain, would the match be cancelled?|Supposing it rain, would the match be cancelled?|Supposing + past for imaginary.
            M|'I'll go even if I'm tired.' What does this mean?|I'll go whether I'm tired or not.|I'll go only if I'm tired.|I won't go if I'm tired.|even if = in any case.
            M|Choose the correct sentence.|Provided you book early, you'll get a good seat.|Provided you will book early, you'll get a good seat.|Provided you booked early, you'll get a good seat.|Present after provided.
            M|Which sentence asks about an imaginary situation?|What if you lost your passport?|As long as you have your passport.|Provided you have your passport.|What if...?
            A|You can stay out late as long as you call me.
            A|Provided the weather is good, we'll go hiking.
            A|Supposing you won the lottery, what would you buy?
            A|I'll finish the report even if I have to work all night.
            A|They lent us the flat on condition that we looked after the plants.
            T|Rewrite with 'as long as'.|You can use my laptop, but only if you're careful.|You can use my laptop as long as you're careful.|as long as.
            T|Rewrite with 'provided'.|The tickets will be refunded only if the concert is cancelled.|The tickets will be refunded provided the concert is cancelled.;The tickets will be refunded provided that the concert is cancelled.|provided.
            T|Rewrite with 'Supposing'.|Imagine you met a famous actor. What would you say?|Supposing you met a famous actor, what would you say?|Supposing.
            T|Rewrite with 'even if'.|It doesn't matter if it's expensive — I'll buy it.|I'll buy it even if it's expensive.;Even if it's expensive, I'll buy it.|even if.
            T|Rewrite with 'on condition that'.|They hired him, but he had to move to Delhi.|They hired him on condition that he moved to Delhi.|on condition that.
            T|Rewrite with 'What if'.|Imagine the shop is closed. What will we do?|What if the shop is closed?;What if the shop is closed? What will we do?|What if.
            C|Your son wants to go to a party. Agree, but he must be home by eleven.|You can go as long as you're home by eleven.;You can go provided you're home by eleven.;You can go on condition that you're home by eleven.|Condition.
            C|You will go on the trip whatever the weather. Say this.|I'll go on the trip even if the weather is bad.;I'm going even if it rains.;I'll go even if it rains.|even if.
            C|Ask your friend to imagine losing her phone on holiday.|Supposing you lost your phone on holiday, what would you do?;What if you lost your phone on holiday?|Supposing / What if.
            O|Put the agreement in order.|You can rent the flat from next month.;However, there are some conditions.;You can keep a cat provided it stays inside.;And you can have parties as long as they end by eleven.|Offer, transition, condition, condition.
            W|Write two rules for a flatmate using 'as long as' and 'provided'.|You can use the kitchen as long as you clean it afterwards. You can have guests provided they leave by midnight.|17
            W|Write a 'Supposing...' or 'What if...' question to a friend.|Supposing you could live anywhere in the world, where would you choose?|10
            W|Write one sentence with 'even if'.|I'm going to finish this marathon even if I have to walk the last ten kilometres.|13
            """),
        B2Topic("gr-b2-inverted-conditionals", 18, inverted, "Should you need help, call me. Had I known, I would have come.", """
            F|___ you need any further information, please contact us.|Should|Should + subject + verb = If you need.
            F|___ I known about the traffic, I would have left earlier.|Had|Had + subject + past participle.
            F|___ I in your position, I would accept the offer.|Were|Were + subject = If I were.
            F|Had we ___ (not / leave) early, we would have missed the flight.|not left|Negative: Had we not left.
            F|Should the meeting ___ (be) cancelled, we will inform you by email.|be|Should + subject + base verb.
            F|Were she ___ resign, the company would be in trouble.|to|Were + subject + to + verb.
            F|Had you ___ (tell) me, I could have helped.|told|Had + past participle.
            F|Should you ___ (have) any questions, do not hesitate to call.|have|Base verb after should.
            F|Had it ___ (not / be) for your help, I would have failed.|not been|Had it not been for.
            F|___ the weather improve, the match will start at three.|Should|Formal first conditional.
            F|Were the government ___ raise taxes, people would protest.|to|Were + to + verb.
            F|Had I ___ (know) she was ill, I would have visited her.|known|Past participle.
            X|Should you will need help, call me.|Should you need help, call me.|Base verb after should.
            X|Hadn't I seen the sign, I would have got lost.|Had I not seen the sign, I would have got lost.|Had + subject + not.
            X|Had I know, I would have told you.|Had I known, I would have told you.|Past participle.
            X|Were I you, I will accept the offer.|Were I you, I would accept the offer.|Second conditional → would.
            X|Should you needing assistance, ask at reception.|Should you need assistance, ask at reception.|Base verb.
            X|Had they not helped us, we wouldn't survive.|Had they not helped us, we wouldn't have survived.|Third conditional → wouldn't have.
            X|Were she to knew the truth, she would be angry.|Were she to know the truth, she would be angry.|to + base verb.
            X|If had I known, I would have come.|Had I known, I would have come.;If I had known, I would have come.|Inversion replaces 'if'.
            M|'Should you have any problems, call this number.' This means:|If you have any problems, call this number.|You must have problems.|You should call now.|Should = if (formal).
            M|Choose the correct sentence.|Had I seen him, I would have spoken to him.|Had I saw him, I would have spoken to him.|Had I see him, I would speak to him.|Had + past participle.
            M|Which sentence is the most formal?|Should you require assistance, please ask our staff.|If you need help, ask us.|Need help? Ask us!|Inverted conditional.
            M|Choose the correct negative.|Had we not missed the bus, we would have arrived on time.|Hadn't we missed the bus, we would have arrived on time.|Had we missed not the bus, we would have arrived on time.|Had + subject + not.
            M|'Were I to win the prize, I would give it to charity.' What type of condition is this?|imaginary future / present|real past|certain future|Were + to = unlikely.
            M|Which sentence means 'If I had known'?|Had I known|Should I know|Were I known|Had + past participle.
            A|Should you need any help, please let me know.
            A|Had I known about the problem, I would have fixed it.
            A|Were I in your position, I would talk to the manager.
            A|Had it not been for the rain, we would have won.
            A|Should the flight be delayed, passengers will be informed.
            T|Rewrite using 'Should'.|If you have any questions, please email me.|Should you have any questions, please email me.|Should + subject + verb.
            T|Rewrite using 'Had'.|If I had known you were coming, I would have cooked.|Had I known you were coming, I would have cooked.|Had + subject + past participle.
            T|Rewrite using 'Were'.|If I were the manager, I would change the rules.|Were I the manager, I would change the rules.|Were + subject.
            T|Rewrite using 'Had ... not'.|If she hadn't called me, I would have forgotten.|Had she not called me, I would have forgotten.|Negative inversion.
            T|Rewrite using 'Were ... to'.|If the company moved to Pune, I would have to find a new job.|Were the company to move to Pune, I would have to find a new job.|Were + subject + to + verb.
            T|Rewrite with 'if'.|Should you see Rahul, tell him to call me.|If you see Rahul, tell him to call me.|Should = if.
            C|Write a formal sentence for a hotel website: if guests need anything, they should call reception.|Should you need anything, please call reception.;Should guests need anything, please call reception.;Should you need anything, please contact reception.|Should + subject.
            C|You didn't know about the sale, so you paid full price. Use inversion.|Had I known about the sale, I wouldn't have paid full price.;Had I known about the sale, I would have waited.|Had + subject.
            C|Give formal advice: if you were me, accept the job. Start with 'Were I'.|Were I you, I would accept the job.;Were I in your position, I would accept the job.|Were + subject.
            O|Put the formal email in order.|Dear Mr Kapoor,;Thank you for your interest in our products.;Please find attached our latest price list.;Should you have any questions, please do not hesitate to contact me.;Yours sincerely, Anjali Rao|Greeting, thanks, attachment, offer of help, ending.
            W|Write two formal sentences for a customer notice using 'Should'.|Should you lose your ticket, please speak to a member of staff. Should the event be cancelled, you will receive a full refund.|18
            W|Write a sentence about a past event using 'Had I ...'.|Had I left home ten minutes earlier, I would have caught the train.|11
            W|Write a formal piece of advice using 'Were I ...'.|Were I you, I would ask for a written contract before starting.|10
            """),
        B2Topic("gr-b2-but-for-otherwise", 19, butFor, "But for your help, I would have failed. Hurry, or else we'll miss the bus.", """
            F|But ___ your help, I would never have finished the project.|for|But for + noun.
            F|___ the internet, my job would be impossible.|Without|Without + noun.
            F|Write the address down; ___, you'll forget it.|otherwise|otherwise = if not.
            F|Hurry up, or ___ we'll miss the train.|else|or else = if not.
            F|But for the traffic jam, we ___ (arrive) on time.|would have arrived;'d have arrived|Past result.
            F|Without your support, I ___ (not / pass) the exam.|wouldn't have passed;would not have passed;couldn't have passed|Past result.
            F|Without water, plants ___ (die).|would die;die|General / imaginary result.
            F|Take an umbrella; otherwise you ___ (get) wet.|will get;'ll get;might get|Future result.
            F|But for the referee's mistake, they ___ (win) the match.|would have won;'d have won;might have won|Past result.
            F|I'm glad you reminded me. ___, I would have missed the appointment.|Otherwise|Otherwise = if you hadn't.
            F|___ his glasses, he can't read anything.|Without|Without + noun.
            F|Save your work regularly, or ___ you might lose it.|else|or else.
            X|But for you helped me, I would have failed.|But for your help, I would have failed.;If you hadn't helped me, I would have failed.|but for + noun.
            X|Without water, we will die in a few days.|Without water, we would die in a few days.|Imaginary → would.
            X|Book now, otherwise you don't get a seat.|Book now; otherwise, you won't get a seat.;Book now, otherwise you won't get a seat.|Future result.
            X|Without his advice, I wouldn't make the right decision last year.|Without his advice, I wouldn't have made the right decision last year.|Past → wouldn't have.
            X|Hurry up, or else we miss the beginning.|Hurry up, or else we'll miss the beginning.;Hurry up, or else we will miss the beginning.|Future.
            X|But for the storm, the plane would land on time yesterday.|But for the storm, the plane would have landed on time yesterday.|Past.
            X|Without my phone, I would have been lost now.|Without my phone, I would be lost now.|Present → would be.
            X|Wear a helmet, otherwise you can hurt yourself badly yesterday.|Wear a helmet; otherwise, you could hurt yourself badly.;Wear a helmet, otherwise you could hurt yourself badly.|Future possibility.
            M|'But for the rain, we would have played.' Why didn't they play?|Because of the rain|Because they were tired|Because the field was closed|but for = if it hadn't been for.
            M|Choose the correct sentence.|Without your help, I couldn't have done it.|Without your help, I can't have done it yesterday.|Without you helped, I couldn't do it.|Without + noun / pronoun.
            M|Which word means 'if not' at the start of a new clause?|otherwise|despite|unless|otherwise = if not.
            M|Choose the correct sentence.|Leave now, or else you'll be late.|Leave now, or else you are late yesterday.|Leave now, else or you'll be late.|or else + future.
            M|'Without electricity, modern life would stop.' This is about:|an imaginary present situation|a real past event|a future plan|Imaginary condition.
            M|Which sentence is most formal?|But for the support of our sponsors, the event would not have been possible.|Thanks to our sponsors, we did it!|No sponsors, no event!|But for.
            A|But for your advice, I would have made a big mistake.
            A|Without a map, we would have got lost.
            A|Take some water; otherwise, you'll get thirsty.
            A|Hurry up, or else the shop will close.
            A|Without my glasses, I can't see a thing.
            T|Rewrite with 'But for'.|If it hadn't been for the strike, the trains would have run normally.|But for the strike, the trains would have run normally.|But for + noun.
            T|Rewrite with 'Without'.|If I didn't have my car, I would find it hard to get to work.|Without my car, I would find it hard to get to work.|Without + noun.
            T|Rewrite with 'otherwise'.|If you don't leave now, you'll miss the bus.|Leave now; otherwise, you'll miss the bus.;Leave now, otherwise you'll miss the bus.|otherwise.
            T|Rewrite with 'or else'.|If we don't hurry, we'll be late.|We need to hurry, or else we'll be late.;Hurry, or else we'll be late.|or else.
            T|Rewrite with 'if'.|But for the doctor's quick action, he would have died.|If it hadn't been for the doctor's quick action, he would have died.;If the doctor hadn't acted quickly, he would have died.|if-clause.
            T|Rewrite with 'Without'.|If you hadn't supported me, I couldn't have finished my degree.|Without your support, I couldn't have finished my degree.|Without + noun.
            C|Your teacher helped you a lot, and you got into university. Thank her using 'without'.|Without your help, I wouldn't have got into university.;Without you, I wouldn't have got into university.;Without your help, I couldn't have got into university.|Without.
            C|Warn your friend: wear sunscreen, or you'll get burnt.|Wear sunscreen; otherwise, you'll get burnt.;Wear sunscreen, or else you'll get burnt.;Wear sunscreen, otherwise you'll get burnt.|otherwise / or else.
            C|The match was cancelled because of the rain. Say this with 'But for'.|But for the rain, the match wouldn't have been cancelled.;But for the rain, the match would have taken place.|But for.
            O|Put the speech in order.|Thank you all for coming tonight.;This year has been very difficult for our company.;But for your hard work, we would never have survived.;Without your ideas, we wouldn't be growing again today.|Thanks, context, past result, present result.
            W|Write two sentences thanking someone using 'But for' and 'Without'.|But for my parents' support, I would never have studied abroad. Without my best friend, I wouldn't have survived the first year.|18
            W|Write a warning using 'otherwise'.|Lock your bike; otherwise, someone might steal it.|6
            W|Write a sentence about how life would be different without a modern invention.|Without mobile phones, it would be much harder to stay in touch with family.|11
            """),
    )
}
