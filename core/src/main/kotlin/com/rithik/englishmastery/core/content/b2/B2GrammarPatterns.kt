package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section I (syllabus 67–73): verb patterns beyond B1. */
internal object B2GrammarPatterns {

    private val meaningChange = rule("b2-ing-to-meaning-change", "-ing or to: regret, mean, go on, need, can't help", B2, CLAUSES,
        "Some verbs change their meaning depending on whether they are followed by -ing or by to + verb.",
        """
        regret + -ing (sorry about the past): I regret leaving school early. / regret + to (formal, giving bad news): We regret to inform you that...
        mean + to (intend): I meant to call you. / mean + -ing (involve): The new job means moving to Delhi.
        go on + -ing (continue the same thing): She went on talking for an hour. / go on + to (do something next): After the introduction, he went on to explain the rules.
        need + to (active): I need to clean the car. / need + -ing (passive meaning): The car needs cleaning.
        can't help + -ing (can't stop yourself): I can't help laughing when I see him.
        """,
        listOf("I regret not studying harder.", "We regret to announce that the flight is cancelled.", "I didn't mean to hurt you.", "Getting fit means changing your diet."),
        listOf("I regret to tell her the secret last year." to "Past regret → regret + -ing: I regret telling her the secret.",
            "I meant calling you, but I forgot." to "Intend → mean + to: I meant to call you.",
            "I can't help to worry." to "can't help + -ing: I can't help worrying."),
        "Talking about regrets, intentions, consequences and formal announcements.",
        "regret + -ing (past) / to (bad news) · mean + to (intend) / -ing (involve) · go on + -ing (continue) / to (next step).")

    private val perception = rule("b2-perception-verbs", "Verbs of perception + object + -ing or base verb", B2, CLAUSES,
        "After see, hear, watch, notice, feel, smell, we can use object + -ing (part of an action) or object + base verb (the whole action).",
        """
        object + -ing (in progress, part of it): I saw him crossing the road. (he was in the middle of crossing)
        object + base verb (the complete action): I saw him cross the road. (from start to finish)
        I heard someone singing. / I heard the door slam.
        Passive: be seen / heard + to-infinitive: He was seen to leave the building. / She was heard shouting.
        """,
        listOf("I heard the baby crying in the next room.", "We watched the sun set over the sea.", "Did you notice anyone acting strangely?", "I felt the ground shake."),
        listOf("I saw him to cross the road." to "No 'to' in the active: I saw him cross / crossing the road.",
            "She heard me sang." to "base verb or -ing: She heard me sing / singing.",
            "He was seen leave the house." to "Passive + to: He was seen to leave the house."),
        "Telling stories, witness statements, describing experiences.",
        "see / hear / watch + object + -ing (part) or base verb (whole) · passive: was seen to + verb.")

    private val objIng = rule("b2-object-ing-prevent", "Object + -ing: prevent someone (from) doing, imagine someone doing, possessive + -ing", B2, CLAUSES,
        "Some verbs take an object followed by -ing, sometimes with from.",
        """
        prevent / stop / discourage + someone + from + -ing: The rain prevented us from playing. / Nothing can stop him (from) trying.
        imagine / mind / remember / can't stand + someone + -ing: I can't imagine him wearing a suit. / Do you mind me opening the window?
        Formal: possessive + -ing: Do you mind my asking? / I appreciate your helping me.
        spend / waste + time / money + -ing: I spent the whole evening cooking.
        """,
        listOf("The noise prevented me from sleeping.", "I can't imagine my father dancing!", "She spent two hours waiting for the bus.", "Do you mind me sitting here?"),
        listOf("The rain prevented us to go out." to "prevent + from + -ing: prevented us from going out.",
            "I spent all day to clean the flat." to "spend time + -ing: I spent all day cleaning.",
            "I can't imagine him to wear a tie." to "imagine + object + -ing: him wearing a tie."),
        "Explaining obstacles, describing how you use your time, polite questions.",
        "prevent / stop + someone + from + -ing · imagine / mind + someone + -ing · spend time + -ing.")

    private val adjPrep = rule("b2-adjective-preposition-ing", "Adjectives + preposition + -ing", B2, PREPOSITIONS,
        "Many adjectives are followed by a fixed preposition, and then a noun or -ing.",
        """
        capable of / aware of / proud of / afraid of / tired of / sick of + -ing
        keen on / intent on + -ing
        fed up with / pleased with / satisfied with
        responsible for / famous for / sorry for
        accustomed to / committed to / opposed to + -ing (here 'to' is a preposition!): I'm committed to helping you.
        """,
        listOf("She's capable of running the whole department.", "I'm fed up with waiting for the bus.", "He's keen on learning Japanese.", "The company is committed to reducing waste."),
        listOf("He's capable to do it." to "capable OF + -ing: He's capable of doing it.",
            "I'm keen in cooking." to "keen ON: I'm keen on cooking.",
            "We are committed to improve our service." to "committed to + -ing: committed to improving."),
        "Describing abilities and attitudes, CVs, complaints, formal commitments.",
        "capable of · keen on · fed up with · responsible for · committed / accustomed / opposed to + -ing.")

    private val prepIngAdv = rule("b2-preposition-ing-advanced", "Prepositions + -ing: instead of, besides, apart from, by, on", B2, PREPOSITIONS,
        "After any preposition, a verb must be in the -ing form.",
        """
        instead of + -ing: Instead of complaining, try to find a solution.
        besides / apart from / in addition to / as well as + -ing: Besides working full-time, she studies at night.
        by + -ing (method): You can improve your English by reading every day.
        on + -ing (= when, immediately after): On arriving at the hotel, we went straight to bed.
        despite / in spite of + -ing: Despite feeling ill, he went to work.
        """,
        listOf("Instead of taking the bus, I walked.", "Apart from being expensive, the hotel was noisy.", "She saved money by cooking at home.", "On hearing the news, he burst into tears."),
        listOf("Instead of take the bus, I walked." to "instead of + -ing: Instead of taking the bus.",
            "In addition to teach, she writes books." to "in addition to + -ing: In addition to teaching.",
            "You can learn faster by to practise." to "by + -ing: by practising."),
        "Giving advice, describing methods, formal writing.",
        "instead of / besides / apart from / by / on + -ing.")

    private val threePart = rule("b2-three-part-phrasal-verbs", "Three-part phrasal verbs", B2, WORD_CHOICE,
        "Some phrasal verbs have two particles. They can't be separated, and the object always comes at the end.",
        """
        look forward to (+ -ing), put up with (tolerate), get away with (avoid punishment), run out of (have none left),
        come up with (think of), catch up with (reach someone), get on with (have a good relationship), look up to (admire),
        cut down on (reduce), face up to (accept something difficult), drop out of (leave a course).
        The object goes after the whole verb: I can't put up with the noise. (NOT put the noise up with)
        Passive: The problem was faced up to. / The meeting was looked forward to. (less common)
        """,
        listOf("I'm looking forward to meeting you.", "We've run out of milk.", "She came up with a brilliant idea.", "I'm trying to cut down on sugar."),
        listOf("I can't put up the noise with." to "Object at the end: I can't put up with the noise.",
            "I look forward to hear from you." to "look forward to + -ing: to hearing from you.",
            "He got away it with." to "He got away with it."),
        "Everyday conversation, emails, describing relationships and habits.",
        "verb + two particles + object · never separate them · look forward to + -ing.")

    private val nounPatterns = rule("b2-noun-patterns-ing-to", "Nouns and fixed phrases + -ing or to: have difficulty, the chance to, there's no harm in", B2, CLAUSES,
        "Some nouns and fixed expressions are followed by -ing, others by to + verb.",
        """
        + -ing: have difficulty / trouble / problems (in) + -ing: I had difficulty finding the hotel.
        there's no harm in + -ing / What's the point of + -ing?: There's no harm in asking.
        + to-infinitive: the chance / opportunity / decision / ability / attempt / right to + verb: It was a chance to see the world.
        + of + -ing: the idea of / the thought of / the possibility of + -ing: The thought of flying scares me.
        """,
        listOf("I had trouble getting a taxi.", "She has the ability to make people laugh.", "There's no harm in trying.", "I love the idea of living by the sea."),
        listOf("I had difficulty to find a parking space." to "have difficulty + -ing: had difficulty finding.",
            "It's a great chance of meeting new people." to "chance + to: a great chance to meet new people.",
            "There's no harm to ask." to "no harm in + -ing: There's no harm in asking."),
        "Describing problems and opportunities, interviews, giving encouragement.",
        "have difficulty / trouble + -ing · the chance / ability / decision + to · the idea / thought of + -ing.")

    val rules = listOf(meaningChange, perception, objIng, adjPrep, prepIngAdv, threePart, nounPatterns)

    val topics = listOf(
        B2Topic("gr-b2-ing-to-meaning-change", 67, meaningChange, "I regret leaving. We regret to inform you. I meant to call.", """
            F|I regret ___ (not / study) harder at school.|not studying|regret + -ing = sorry about the past.
            F|We regret ___ (inform) you that the flight is cancelled.|to inform|regret + to = bad news (formal).
            F|I didn't mean ___ (hurt) your feelings.|to hurt|mean + to = intend.
            F|Getting fit means ___ (change) your diet.|changing|mean + -ing = involve.
            F|She went on ___ (talk) for another hour.|talking|go on + -ing = continue.
            F|After introducing himself, the speaker went on ___ (explain) the rules.|to explain|go on + to = next step.
            F|I can't help ___ (laugh) when I see that video.|laughing|can't help + -ing.
            F|I meant ___ (call) you, but I forgot.|to call|Intention.
            F|Taking the job would mean ___ (move) to another city.|moving|involve.
            F|Do you regret ___ (sell) your old car?|selling|regret + -ing.
            F|He went on ___ (become) a famous actor.|to become|Next stage in life.
            F|I couldn't help ___ (notice) that you looked sad.|noticing|can't help + -ing.
            X|I regret to tell her the secret last year.|I regret telling her the secret last year.|Past regret → -ing.
            X|I meant calling you, but I forgot.|I meant to call you, but I forgot.|Intention → to.
            X|I can't help to worry about her.|I can't help worrying about her.|can't help + -ing.
            X|We regret informing you that your application was unsuccessful.|We regret to inform you that your application was unsuccessful.|Formal bad news → to.
            X|Learning a language means to practise every day.|Learning a language means practising every day.;Learning a language means practicing every day.|involve → -ing.
            X|She went on to talk even though nobody listened.|She went on talking even though nobody listened.|continue → -ing.
            X|He regrets not to go to university.|He regrets not going to university.|regret + not + -ing.
            X|I didn't mean upsetting you.|I didn't mean to upset you.|Intention → to.
            M|'I regret telling him.' This means:|I told him and I'm sorry.|I'm going to tell him.|I'm sorry, but I have to tell him.|regret + -ing.
            M|'We regret to tell you...' This is:|a formal way to give bad news|a past regret|an invitation|regret + to.
            M|Choose the correct sentence.|I didn't mean to break it.|I didn't mean breaking it.|I didn't mean break it.|mean + to.
            M|'After school, she went on to study law.' This means:|Studying law was her next step.|She continued studying school subjects.|She stopped studying.|go on + to.
            M|Choose the correct sentence.|I can't help thinking about the accident.|I can't help to think about the accident.|I can't help think about the accident.|can't help + -ing.
            M|'This plan means working weekends.' What does 'means' express?|involves|intends|regrets|mean + -ing = involve.
            A|I regret not travelling more when I was young.
            A|We regret to announce that the show has been cancelled.
            A|I didn't mean to be rude.
            A|She went on working until she was seventy.
            A|I can't help feeling nervous before exams.
            T|Rewrite with 'regret'.|I'm sorry I didn't accept the job offer.|I regret not accepting the job offer.|regret + not + -ing.
            T|Rewrite formally with 'regret to'.|Sadly, we must tell you that the hotel is full.|We regret to tell you that the hotel is full.;We regret to inform you that the hotel is full.|regret + to.
            T|Rewrite with 'meant to'.|I intended to send the email, but I forgot.|I meant to send the email, but I forgot.|mean + to.
            T|Rewrite with 'means + -ing'.|If you accept this job, you'll have to travel a lot.|This job means travelling a lot.;Accepting this job means travelling a lot.;This job means traveling a lot.|mean + -ing.
            T|Rewrite with 'went on'.|He continued to play even though he was injured.|He went on playing even though he was injured.|go on + -ing.
            T|Rewrite with 'can't help'.|Whenever I hear that song, I start to cry.|I can't help crying when I hear that song.;I can't help crying whenever I hear that song.|can't help + -ing.
            C|You didn't go to your friend's wedding and you're sorry now.|I regret not going to my friend's wedding.|regret + -ing.
            C|You stepped on someone's foot by accident. Apologise.|Sorry, I didn't mean to step on your foot.;I'm sorry, I didn't mean to do that.|mean + to.
            C|A university professor started as a schoolteacher. Describe her career.|She started as a schoolteacher and went on to become a professor.;She was a schoolteacher and went on to become a university professor.|go on + to.
            O|Put the story in order.|I meant to study engineering.;But in my first year, I couldn't help feeling bored.;I switched to journalism and went on to work for a newspaper.;I don't regret changing my plans at all.|Plan, feeling, change, reflection.
            W|Write two sentences, one with 'regret + -ing' and one with 'meant to'.|I regret not learning to swim as a child. I meant to call my grandmother yesterday, but I forgot.|16
            W|Write a sentence using 'means + -ing'.|Living in a big city means spending a lot of time in traffic.|11
            W|Write a sentence using 'can't help + -ing'.|I can't help smiling when I see puppies.|6
            """),
        B2Topic("gr-b2-perception-verbs", 68, perception, "I saw him crossing the road. I heard the door slam.", """
            F|I heard the baby ___ (cry) in the next room.|crying;cry|hear + object + -ing / base verb.
            F|We watched the sun ___ (set) over the sea. (the whole action)|set|Complete action → base verb.
            F|Did you notice anyone ___ (act) strangely?|acting|In progress → -ing.
            F|I felt the ground ___ (shake).|shake;shaking|feel + object + base verb.
            F|He was seen ___ leave the building at midnight.|to|Passive + to.
            F|I could smell something ___ (burn).|burning|smell + object + -ing.
            F|She heard someone ___ (call) her name.|call;calling|hear + object.
            F|I saw the thief ___ (climb) through the window.|climb;climbing|see + object.
            F|The suspect was heard ___ (shout) at his neighbour.|shouting|Passive + -ing.
            F|We stood and watched the children ___ (play) in the park.|playing;play|watch + object.
            F|I noticed her ___ (look) at me during the meeting.|looking|notice + object + -ing.
            F|Did you see the car ___ (hit) the tree?|hit|Complete action.
            X|I saw him to cross the road.|I saw him cross the road.;I saw him crossing the road.|No 'to' in the active.
            X|She heard me sang.|She heard me sing.;She heard me singing.|base verb or -ing.
            X|He was seen leave the house.|He was seen to leave the house.;He was seen leaving the house.|Passive + to.
            X|I watched them played football.|I watched them play football.;I watched them playing football.|base verb or -ing.
            X|We heard the door to slam.|We heard the door slam.|No 'to'.
            X|I could smell something burnt in the kitchen.|I could smell something burning in the kitchen.|smell + -ing.
            X|I noticed him to take my pen.|I noticed him take my pen.;I noticed him taking my pen.|No 'to'.
            X|She was heard sing in the bathroom.|She was heard singing in the bathroom.;She was heard to sing in the bathroom.|Passive.
            M|'I saw her crossing the road.' This means:|I saw part of the action.|I saw the whole action from start to finish.|I helped her cross.|-ing = part of the action.
            M|Choose the correct sentence.|I heard someone knock at the door.|I heard someone to knock at the door.|I heard someone knocked at the door.|base verb.
            M|Choose the correct sentence.|The man was seen to enter the bank.|The man was seen enter the bank.|The man was seen entered the bank.|Passive + to.
            M|Choose the correct sentence.|We watched the plane take off.|We watched the plane to take off.|We watched the plane took off.|base verb.
            M|Choose the correct sentence.|I felt something crawling up my leg.|I felt something to crawl up my leg.|I felt something crawled up my leg.|-ing.
            M|Which sentence describes the complete action?|I saw him jump into the river.|I saw him jumping into the river again and again.|I see him jumping.|base verb = whole action.
            A|I heard someone singing in the street.
            A|We watched the fireworks light up the sky.
            A|She noticed a man following her.
            A|He was seen to leave the office at six.
            A|I felt the building shake during the earthquake.
            T|Join the sentences with 'saw' + object + -ing.|The children were playing in the rain. I saw them.|I saw the children playing in the rain.|see + object + -ing.
            T|Join with 'heard' + object + base verb.|The glass broke. I heard it.|I heard the glass break.|Complete action.
            T|Rewrite in the passive.|Someone saw him steal the money.|He was seen to steal the money.|Passive + to.
            T|Join with 'watched' + object + base verb.|The sun rose. We watched it.|We watched the sun rise.|Complete action.
            T|Join with 'smelt / smelled' + object + -ing.|Something was burning. I smelled it.|I smelled something burning.;I smelt something burning.|smell + -ing.
            T|Rewrite in the passive.|Neighbours heard the couple arguing.|The couple were heard arguing.;The couple was heard arguing.|Passive + -ing.
            C|You saw a man running away from the shop. Tell the police.|I saw a man running away from the shop.|see + object + -ing.
            C|Last night you heard a strange noise: someone was walking on the roof.|I heard someone walking on the roof.|hear + object + -ing.
            C|Describe watching a cricket ball hit the window.|I watched the ball hit the window.;I saw the ball hit the window.|Complete action.
            O|Put the witness statement in order.|At about ten o'clock, I heard a car stop outside.;I looked out and saw two men getting out.;I watched them walk towards the bank.;Then I heard the alarm go off.|Sound, sight, action, result.
            W|Write two sentences about something you saw or heard, one with -ing and one with a base verb.|I heard my neighbours arguing last night. I saw a cat jump onto the wall.|12
            W|Write a sentence in the passive with 'was seen to' or 'was heard'.|The suspect was seen to enter the building at midnight.|8
            W|Write a sentence with 'smell' or 'feel' + object + -ing.|I could smell fresh bread baking in the kitchen.|7
            """),
        B2Topic("gr-b2-object-ing-prevent", 69, objIng, "The noise prevented me from sleeping. I can't imagine him dancing.", """
            F|The noise prevented me ___ sleeping.|from|prevent + from + -ing.
            F|I can't imagine my father ___ (dance)!|dancing|imagine + object + -ing.
            F|She spent two hours ___ (wait) for the bus.|waiting|spend time + -ing.
            F|Do you mind me ___ (sit) here?|sitting|mind + object + -ing.
            F|The rain stopped us ___ playing cricket.|from|stop + from + -ing.
            F|I wasted the whole afternoon ___ (look) for my keys.|looking|waste time + -ing.
            F|Do you mind ___ asking how old you are? (formal)|my|possessive + -ing.
            F|Nothing will discourage her ___ trying again.|from|discourage + from.
            F|I can't stand people ___ (talk) in the cinema.|talking|can't stand + object + -ing.
            F|I appreciate your ___ (help) me with the move.|helping|possessive + -ing.
            F|The fence prevents the dog ___ (run) into the road.|from running|prevent + from + -ing.
            F|We spent a lot of money ___ (repair) the roof.|repairing|spend money + -ing.
            X|The rain prevented us to go out.|The rain prevented us from going out.|prevent + from + -ing.
            X|I spent all day to clean the flat.|I spent all day cleaning the flat.|spend time + -ing.
            X|I can't imagine him to wear a tie.|I can't imagine him wearing a tie.|imagine + object + -ing.
            X|Do you mind me to open the window?|Do you mind me opening the window?;Do you mind if I open the window?|mind + object + -ing.
            X|The guard stopped us for entering.|The guard stopped us from entering.|stop + from.
            X|She wasted an hour for searching for her phone.|She wasted an hour searching for her phone.|waste time + -ing.
            X|Nothing can prevent him from to succeed.|Nothing can prevent him from succeeding.|from + -ing.
            X|I can't stand him to complain all the time.|I can't stand him complaining all the time.|can't stand + object + -ing.
            M|Choose the correct sentence.|The fog prevented the plane from landing.|The fog prevented the plane to land.|The fog prevented the plane land.|prevent + from + -ing.
            M|Choose the correct sentence.|I spent the weekend painting the kitchen.|I spent the weekend to paint the kitchen.|I spent the weekend for painting the kitchen.|spend time + -ing.
            M|Choose the formal sentence.|I hope you don't mind my asking.|I hope you don't mind me to ask.|I hope you don't mind I ask.|possessive + -ing.
            M|Choose the correct sentence.|I can't imagine her living abroad.|I can't imagine her to live abroad.|I can't imagine her lives abroad.|imagine + object + -ing.
            M|Choose the correct sentence.|Her parents discouraged her from studying art.|Her parents discouraged her to study art.|Her parents discouraged her study art.|discourage + from.
            M|Choose the correct sentence.|Don't waste time worrying about it.|Don't waste time to worry about it.|Don't waste time worry about it.|waste time + -ing.
            A|The traffic prevented us from arriving on time.
            A|I can't imagine living without my phone.
            A|She spends hours reading every weekend.
            A|Do you mind me asking a personal question?
            A|Nothing could stop her from following her dream.
            T|Rewrite with 'prevented ... from'.|Because of the storm, the ferry couldn't sail.|The storm prevented the ferry from sailing.|prevent + from + -ing.
            T|Rewrite with 'spent ... -ing'.|It took me three hours to fill in the form.|I spent three hours filling in the form.|spend time + -ing.
            T|Rewrite with 'imagine + object + -ing'.|I can't picture my boss when he wears shorts.|I can't imagine my boss wearing shorts.|imagine + object + -ing.
            T|Rewrite with 'Do you mind me'.|Is it OK if I use your phone?|Do you mind me using your phone?|mind + object + -ing.
            T|Rewrite with 'stopped ... from'.|The security guard didn't let us enter the building.|The security guard stopped us from entering the building.|stop + from.
            T|Rewrite with 'wasted ... -ing'.|I spent a whole day on a useless project.|I wasted a whole day working on a useless project.|waste time + -ing.
            C|The loud music didn't let you concentrate.|The loud music prevented me from concentrating.;The loud music stopped me from concentrating.|prevent / stop + from.
            C|You can't picture your strict teacher singing karaoke.|I can't imagine my teacher singing karaoke.|imagine + object + -ing.
            C|Describe your Sunday: you cooked for four hours.|I spent four hours cooking on Sunday.;On Sunday, I spent four hours cooking.|spend time + -ing.
            O|Put the paragraph in order.|Last summer, a back injury prevented me from playing cricket.;I spent weeks lying in bed.;I couldn't imagine myself ever playing again.;But nothing could stop me from trying, and I'm back on the team.|Problem, effect, feeling, determination.
            W|Write two sentences using 'prevent ... from' and 'spend ... -ing'.|The heavy rain prevented us from going to the beach. I spent the evening watching films.|13
            W|Write a sentence with 'I can't imagine + someone + -ing'.|I can't imagine my grandmother using social media.|6
            W|Write a polite question with 'Do you mind me / my + -ing'.|Do you mind me closing the window?|5
            """),
        B2Topic("gr-b2-adjective-preposition-ing", 70, adjPrep, "She's capable of running the department. I'm fed up with waiting.", """
            F|She's capable ___ running the whole department.|of|capable of + -ing.
            F|I'm fed up ___ waiting for the bus.|with|fed up with.
            F|He's very keen ___ learning Japanese.|on|keen on + -ing.
            F|The company is committed ___ reducing waste.|to|committed to + -ing.
            F|Who is responsible ___ booking the hotel?|for|responsible for.
            F|Were you aware ___ the changes to the timetable?|of|aware of.
            F|I'm not accustomed ___ getting up so early.|to|accustomed to + -ing.
            F|She's sick ___ hearing the same excuses.|of|sick of.
            F|Many residents are opposed ___ building a new airport.|to|opposed to + -ing.
            F|Madurai is famous ___ its ancient temple.|for|famous for.
            F|I'm really proud ___ passing my driving test.|of|proud of.
            F|He was intent ___ winning the race.|on|intent on.
            X|He's capable to do it.|He's capable of doing it.|capable of + -ing.
            X|I'm keen in cooking.|I'm keen on cooking.|keen on.
            X|We are committed to improve our service.|We are committed to improving our service.|committed to + -ing.
            X|I'm fed up of this job.|I'm fed up with this job.|fed up with.
            X|She is responsible of the accounts.|She is responsible for the accounts.|responsible for.
            X|I'm not aware about any problem.|I'm not aware of any problem.|aware of.
            X|He's not accustomed to work at night.|He's not accustomed to working at night.|accustomed to + -ing.
            X|I'm tired from hearing his complaints.|I'm tired of hearing his complaints.|tired of (fed up).
            M|Choose the correct sentence.|She's capable of solving any problem.|She's capable to solve any problem.|She's capable for solving any problem.|capable of.
            M|Choose the correct sentence.|I'm fed up with the traffic.|I'm fed up on the traffic.|I'm fed up for the traffic.|fed up with.
            M|Choose the correct sentence.|We're committed to providing excellent service.|We're committed to provide excellent service.|We're committed for providing excellent service.|to + -ing.
            M|Choose the correct sentence.|He's keen on playing chess.|He's keen to on playing chess.|He's keen in playing chess.|keen on.
            M|Choose the correct sentence.|Who's responsible for this mess?|Who's responsible of this mess?|Who's responsible to this mess?|responsible for.
            M|In 'opposed to building', what is 'to'?|a preposition, so it's followed by -ing|part of an infinitive|a mistake|to as a preposition.
            A|I'm fed up with doing all the housework.
            A|She is capable of speaking four languages.
            A|He's very keen on photography.
            A|The school is committed to helping every student.
            A|Is everyone aware of the new parking rules?
            T|Rewrite with 'capable of'.|She is able to manage a big team.|She is capable of managing a big team.|capable of + -ing.
            T|Rewrite with 'fed up with'.|I'm tired of this rainy weather.|I'm fed up with this rainy weather.|fed up with.
            T|Rewrite with 'keen on'.|He really likes cooking Thai food.|He's keen on cooking Thai food.;He is keen on cooking Thai food.|keen on.
            T|Rewrite with 'committed to'.|The government has promised to reduce pollution.|The government is committed to reducing pollution.|committed to + -ing.
            T|Rewrite with 'responsible for'.|It's her job to organise the events.|She's responsible for organising the events.;She is responsible for organising the events.;She's responsible for organizing the events.|responsible for.
            T|Rewrite with 'accustomed to'.|I'm not used to driving on the left.|I'm not accustomed to driving on the left.|accustomed to + -ing.
            C|Write a CV sentence: you are able to work under pressure.|I am capable of working under pressure.;I'm capable of working under pressure.|capable of.
            C|You're tired of your neighbour's loud music.|I'm fed up with my neighbour's loud music.;I'm sick of my neighbour's loud music.|fed up / sick of.
            C|Write a company statement: we promise to protect the environment.|We are committed to protecting the environment.|committed to + -ing.
            O|Put the cover letter paragraph in order.|I am very keen on working in hospitality.;I am capable of handling several tasks at once.;In my last job, I was responsible for training new staff.;I am committed to providing excellent customer service.|Interest, ability, experience, commitment.
            W|Write two sentences about yourself using 'keen on' and 'capable of'.|I'm keen on learning new languages. I'm capable of working long hours when necessary.|11
            W|Write a sentence complaining with 'fed up with'.|I'm fed up with waiting for the landlord to fix the tap.|10
            W|Write a formal sentence with 'committed to + -ing'.|Our school is committed to improving facilities for all students.|8
            """),
        B2Topic("gr-b2-preposition-ing-advanced", 71, prepIngAdv, "Instead of taking the bus, I walked. On hearing the news, he cried.", """
            F|Instead ___ taking the bus, I walked.|of|instead of + -ing.
            F|___ from being expensive, the hotel was very noisy.|Apart|Apart from + -ing.
            F|She saved money ___ cooking at home.|by|by + -ing (method).
            F|___ hearing the news, he burst into tears.|On|On + -ing = when.
            F|Besides ___ (work) full-time, she studies at night.|working|Besides + -ing.
            F|In addition ___ teaching, he writes novels.|to|in addition to + -ing.
            F|You can learn new words by ___ (keep) a vocabulary notebook.|keeping|by + -ing.
            F|Instead of ___ (complain), try to find a solution.|complaining|instead of + -ing.
            F|On ___ (arrive) at the hotel, we went straight to bed.|arriving|On + -ing.
            F|As well as ___ (be) a doctor, she's a talented singer.|being|as well as + -ing.
            F|He got the job ___ lying about his experience.|by|by + -ing.
            F|Despite ___ (feel) ill, she went to work.|feeling|Despite + -ing.
            X|Instead of take the bus, I walked.|Instead of taking the bus, I walked.|instead of + -ing.
            X|In addition to teach, she writes books.|In addition to teaching, she writes books.|in addition to + -ing.
            X|You can learn faster by to practise.|You can learn faster by practising.;You can learn faster by practicing.|by + -ing.
            X|On arrive at the airport, call me.|On arriving at the airport, call me.;When you arrive at the airport, call me.|On + -ing.
            X|Besides to play the guitar, he sings.|Besides playing the guitar, he sings.|Besides + -ing.
            X|Apart from be lazy, he's very rude.|Apart from being lazy, he's very rude.|Apart from + -ing.
            X|He lost weight with eating less sugar.|He lost weight by eating less sugar.|by + -ing (method).
            X|As well as clean the house, I cooked dinner.|As well as cleaning the house, I cooked dinner.|as well as + -ing.
            M|Choose the correct sentence.|Instead of watching TV, read a book.|Instead of watch TV, read a book.|Instead to watch TV, read a book.|instead of + -ing.
            M|Choose the correct sentence.|She passed the exam by studying every day.|She passed the exam with studying every day.|She passed the exam by study every day.|by + -ing.
            M|'On reaching the summit, they took photos.' This means:|When they reached the summit, they took photos.|Before reaching the summit, they took photos.|They took photos on the way down.|On + -ing = when.
            M|Choose the correct sentence.|Apart from being late, he forgot the tickets.|Apart from late, he forgot the tickets.|Apart from to be late, he forgot the tickets.|Apart from + -ing.
            M|Choose the correct sentence.|In addition to designing websites, she teaches.|In addition to design websites, she teaches.|In addition design websites, she teaches.|in addition to + -ing.
            M|Which preposition shows a method?|by|on|besides|by + -ing = method.
            A|Instead of driving, we took the train.
            A|Apart from being cheap, the course is very good.
            A|You can save energy by switching off the lights.
            A|On entering the room, she noticed a strange smell.
            A|Besides cooking, he loves gardening.
            T|Rewrite with 'Instead of'.|I didn't go out. I stayed at home and studied.|Instead of going out, I stayed at home and studied.|instead of + -ing.
            T|Rewrite with 'by + -ing'.|She improved her Hindi. She watched Hindi films.|She improved her Hindi by watching Hindi films.|by + -ing.
            T|Rewrite with 'On + -ing'.|When he heard the alarm, he ran outside.|On hearing the alarm, he ran outside.|On + -ing.
            T|Rewrite with 'Apart from'.|The flat is expensive, and it's also very small.|Apart from being expensive, the flat is very small.|Apart from + -ing.
            T|Rewrite with 'In addition to'.|She works as a lawyer, and she also runs a charity.|In addition to working as a lawyer, she runs a charity.|in addition to + -ing.
            T|Rewrite with 'As well as'.|He plays the piano and he also composes music.|As well as playing the piano, he composes music.|as well as + -ing.
            C|Give advice: walk instead of using the lift.|Instead of using the lift, take the stairs.;Walk instead of using the lift.|instead of + -ing.
            C|Explain how you learned to cook: you watched videos online.|I learned to cook by watching videos online.;I learnt to cook by watching videos online.|by + -ing.
            C|Describe a person who sings and also plays three instruments.|Besides singing, she plays three instruments.;As well as singing, he plays three instruments.|Besides / as well as + -ing.
            O|Put the advice in order.|You can save a lot of money by making small changes.;Instead of eating out, cook at home.;Apart from saving money, you'll eat more healthily.;In addition to cooking, try growing your own herbs.|Topic, advice, benefit, extra advice.
            W|Write two sentences using 'instead of + -ing' and 'by + -ing'.|Instead of taking a taxi, I walked to the station. I improved my English by reading newspapers.|14
            W|Write a sentence starting with 'On + -ing'.|On arriving in Delhi, we went straight to Connaught Place.|8
            W|Write a sentence starting with 'Apart from' or 'Besides + -ing'.|Apart from working in a bank, my brother teaches yoga.|8
            """),
        B2Topic("gr-b2-three-part-phrasal-verbs", 72, threePart, "I'm looking forward to meeting you. We've run out of milk.", """
            F|I'm looking forward ___ meeting you.|to|look forward to + -ing.
            F|We've run out ___ milk. Can you buy some?|of|run out of.
            F|She came up ___ a brilliant idea for the project.|with|come up with.
            F|I'm trying to cut down ___ sugar.|on|cut down on.
            F|I can't put up ___ this noise any longer.|with|put up with.
            F|He thought he could get away ___ lying to his boss.|with|get away with.
            F|Go ahead — I'll catch up ___ you later.|with|catch up with.
            F|She gets on well ___ her colleagues.|with|get on with.
            F|I've always looked up ___ my older sister.|to|look up to.
            F|He dropped ___ of university after one year.|out|drop out of.
            F|You have to face up ___ your problems.|to|face up to.
            F|We look forward to ___ (hear) from you.|hearing|look forward to + -ing.
            X|I can't put up the noise with.|I can't put up with the noise.|Object at the end.
            X|I look forward to hear from you.|I look forward to hearing from you.|to + -ing.
            X|He got away it with.|He got away with it.|Don't separate.
            X|We've run out milk.|We've run out of milk.|run out OF.
            X|She came with up a great plan.|She came up with a great plan.|come up with.
            X|I'm trying to cut on down coffee.|I'm trying to cut down on coffee.|cut down on.
            X|I don't get on with him well together.|I don't get on well with him.;I don't get on with him.|get on (well) with.
            X|He dropped out from college.|He dropped out of college.|drop out of.
            M|'I can't put up with his rudeness.' This means:|I can't tolerate it.|I can't understand it.|I can't stop it.|put up with = tolerate.
            M|Choose the correct sentence.|We ran out of petrol on the highway.|We ran out petrol on the highway.|We ran of out petrol on the highway.|run out of.
            M|Choose the correct sentence.|I'm looking forward to seeing you.|I'm looking forward to see you.|I'm looking forward seeing you.|to + -ing.
            M|'He got away with cheating.' What happened?|He wasn't punished.|He was punished.|He stopped cheating.|get away with = no punishment.
            M|Choose the correct sentence.|Who came up with this idea?|Who came up this idea with?|Who came with up this idea?|Object at the end.
            M|'I look up to my grandmother.' This means:|I admire her.|I'm taller than her.|I search for her.|look up to = admire.
            A|We're looking forward to our trip to Sikkim.
            A|We've run out of coffee again.
            A|She came up with a clever solution.
            A|I can't put up with his behaviour any longer.
            A|You should cut down on fried food.
            T|Rewrite with 'run out of'.|We have no more bread.|We've run out of bread.;We have run out of bread.|run out of.
            T|Rewrite with 'put up with'.|I can't tolerate the traffic in this city.|I can't put up with the traffic in this city.|put up with.
            T|Rewrite with 'come up with'.|She thought of a great name for the shop.|She came up with a great name for the shop.|come up with.
            T|Rewrite with 'cut down on'.|I'm trying to eat less junk food.|I'm trying to cut down on junk food.|cut down on.
            T|Rewrite with 'look up to'.|I really admire my father.|I really look up to my father.|look up to.
            T|Rewrite with 'get away with'.|He broke the rules, but he wasn't punished.|He broke the rules and got away with it.|get away with.
            C|End a formal email saying you're waiting for a reply.|I look forward to hearing from you.|look forward to + -ing.
            C|Your printer has no more ink. Tell your colleague.|The printer has run out of ink.;We've run out of ink.|run out of.
            C|Say that you have a good relationship with your neighbours.|I get on well with my neighbours.;I get on with my neighbours.|get on with.
            O|Put the email in order.|Hi Leela, thanks for your message.;I'm really looking forward to visiting you next month.;I've come up with a few ideas for things we could do.;I can't wait to catch up with you!|Thanks, anticipation, ideas, ending.
            W|Write two sentences using three-part phrasal verbs (put up with, run out of, come up with...).|I can't put up with people talking during films. We ran out of time before we finished the test.|16
            W|Write a sentence about someone you look up to.|I look up to my mother because she raised three children alone.|10
            W|Write a sentence with 'look forward to + -ing'.|I'm looking forward to visiting Ladakh next summer.|6
            """),
        B2Topic("gr-b2-noun-patterns-ing-to", 73, nounPatterns, "I had difficulty finding the hotel. It was a chance to see the world.", """
            F|I had difficulty ___ (find) the hotel.|finding|have difficulty + -ing.
            F|It was a great chance ___ see the world.|to|chance + to.
            F|There's no harm ___ asking.|in|no harm in + -ing.
            F|I love the idea ___ living by the sea.|of|idea of + -ing.
            F|We had trouble ___ (get) a taxi.|getting|have trouble + -ing.
            F|She has the ability ___ make people laugh.|to|ability + to.
            F|What's the point ___ arguing?|of|What's the point of + -ing?
            F|The thought ___ flying scares me.|of|thought of + -ing.
            F|It was a difficult decision ___ leave my job.|to|decision + to.
            F|Did you have any problems ___ (find) the house?|finding|have problems + -ing.
            F|This is a rare opportunity ___ meet the President.|to|opportunity + to.
            F|Everyone has the right ___ express their opinion.|to|right + to.
            X|I had difficulty to find a parking space.|I had difficulty finding a parking space.|have difficulty + -ing.
            X|It's a great chance of meeting new people.|It's a great chance to meet new people.|chance + to.
            X|There's no harm to ask.|There's no harm in asking.|no harm in + -ing.
            X|What's the point to wait?|What's the point of waiting?|point of + -ing.
            X|I don't like the idea to move abroad.|I don't like the idea of moving abroad.|idea of + -ing.
            X|She had trouble to sleep last night.|She had trouble sleeping last night.|trouble + -ing.
            X|He has the ability of solving problems quickly.|He has the ability to solve problems quickly.|ability + to.
            X|The thought to leave home makes me sad.|The thought of leaving home makes me sad.|thought of + -ing.
            M|Choose the correct sentence.|I had trouble understanding the accent.|I had trouble to understand the accent.|I had trouble understand the accent.|trouble + -ing.
            M|Choose the correct sentence.|This is your chance to shine.|This is your chance of shine.|This is your chance shining.|chance + to.
            M|Choose the correct sentence.|There's no harm in trying.|There's no harm to try.|There's no harm try.|no harm in + -ing.
            M|Choose the correct sentence.|What's the point of studying if you don't practise?|What's the point to study if you don't practise?|What's the point study if you don't practise?|point of + -ing.
            M|Choose the correct sentence.|She made the decision to resign.|She made the decision of resigning.|She made the decision resign.|decision + to.
            M|Choose the correct sentence.|I can't stand the thought of losing.|I can't stand the thought to lose.|I can't stand the thought lose.|thought of + -ing.
            A|I had difficulty finding a parking space.
            A|It was a wonderful opportunity to learn new skills.
            A|There's no harm in asking for a discount.
            A|I like the idea of working from home.
            A|She has the ability to stay calm in a crisis.
            T|Rewrite with 'had difficulty'.|It was hard for me to understand the instructions.|I had difficulty understanding the instructions.|have difficulty + -ing.
            T|Rewrite with 'the chance to'.|I could travel to Japan. It was a great opportunity.|I had the chance to travel to Japan.;It was a great chance to travel to Japan.|chance + to.
            T|Rewrite with 'There's no harm in'.|Asking won't hurt.|There's no harm in asking.|no harm in + -ing.
            T|Rewrite with 'What's the point of'.|Why should we wait? It's useless.|What's the point of waiting?|point of + -ing.
            T|Rewrite with 'the idea of'.|Moving to the countryside appeals to me.|I like the idea of moving to the countryside.;I love the idea of moving to the countryside.|idea of + -ing.
            T|Rewrite with 'had trouble'.|It was difficult for us to find the restaurant.|We had trouble finding the restaurant.|have trouble + -ing.
            C|You found it hard to sleep on the plane.|I had difficulty sleeping on the plane.;I had trouble sleeping on the plane.|have difficulty / trouble + -ing.
            C|Encourage your friend to ask for a pay rise: it won't hurt to ask.|There's no harm in asking.;There's no harm in asking for a pay rise.|no harm in.
            C|Describe your internship as a good opportunity to learn.|It was a great opportunity to learn.;My internship was a great opportunity to learn new skills.|opportunity + to.
            O|Put the paragraph in order.|Moving to Germany was a big decision.;At first, I had difficulty understanding the language.;But it was a great opportunity to grow.;Now I love the idea of staying here for good.|Decision, problem, opportunity, conclusion.
            W|Write two sentences using 'had difficulty / trouble + -ing' and 'the chance to'.|I had trouble finding a flat in Mumbai. Living abroad gave me the chance to learn French.|14
            W|Write a sentence with 'There's no harm in + -ing'.|There's no harm in applying even if you don't have much experience.|10
            W|Write a sentence with 'the thought / idea of + -ing'.|The thought of speaking in public makes me nervous.|7
            """),
    )
}
