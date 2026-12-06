package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section A (syllabus 1–9): tenses and time. */
internal object B2GrammarTenses {

    private val pastPerfectCont = rule("b2-past-perfect-continuous", "Past perfect continuous", B2, TENSES,
        "Use the past perfect continuous for an activity that was in progress for some time before a moment in the past.",
        """
        Form: had been + -ing. She had been working there for ten years when the company closed.
        Duration up to a past moment: We had been waiting for an hour when the bus finally came.
        A past result we could see: His eyes were red. He had been crying. (the activity explains the result)
        Compare: I had read the report (finished, a result) / I had been reading the report (activity, maybe not finished).
        State verbs (know, believe, own) use the past perfect simple: I had known him for years. NOT had been knowing.
        """,
        listOf("They had been driving for six hours before they stopped.", "The ground was wet. It had been raining all night.", "I had been studying medicine for two years when I decided to change course.", "How long had you been living in Pune before you moved?"),
        listOf("I had been knowing her since school." to "know is a state verb: I had known her since school.",
            "We were waiting for an hour when the bus came." to "Duration up to a past moment → We had been waiting for an hour.",
            "She had been wrote three emails." to "Continuous: had been writing; result: had written."),
        "Stories, explaining past situations, interviews about your past, police statements.",
        "had been + -ing = how long something continued before a past moment, or why something looked the way it did.")

    private val futurePerfect = rule("b2-future-perfect", "Future perfect simple", B2, TENSES,
        "Use the future perfect for something that will be finished before a certain time in the future.",
        """
        Form: will have + past participle. By June, I will have finished my degree.
        Typical time phrases: by (then / Friday / 2030), by the time + present, before, within two years.
        Negative: won't have + past participle. Don't call at six — I won't have got home by then.
        Questions: Will you have finished the report by Monday?
        It can also be used for a confident guess about the past: You'll have heard the news by now.
        """,
        listOf("By the end of this year, we will have opened three new branches.", "The film will have started by the time we get there.", "I won't have saved enough money by December.", "Will they have repaired the road before the monsoon?"),
        listOf("By next year I will finish my course." to "Completed before a future time → I will have finished my course.",
            "By the time you will arrive, we'll have eaten." to "by the time + present: By the time you arrive.",
            "She will has finished by five." to "will have + past participle: She will have finished."),
        "Plans and deadlines at work, predictions, targets, project updates.",
        "will have + past participle = finished before that future time.")

    private val futurePerfectCont = rule("b2-future-perfect-continuous", "Future perfect continuous", B2, TENSES,
        "Use the future perfect continuous to say how long an activity will have continued by a certain time in the future.",
        """
        Form: will have been + -ing. In March, I'll have been working here for five years.
        It focuses on duration up to a future point: By the time she retires, she'll have been teaching for forty years.
        It can explain a future state: They'll be exhausted when they arrive — they'll have been travelling all night.
        State verbs use the future perfect simple: By May, I'll have known him for ten years.
        """,
        listOf("Next month, we'll have been living in this flat for three years.", "By eight o'clock, he'll have been driving for twelve hours.", "When the project ends, they'll have been working on it for two years.", "She'll be tired — she'll have been studying all day."),
        listOf("In June I will be working here for ten years." to "Duration up to a future point → I will have been working here for ten years.",
            "By 2030 I will have been knowing him for twenty years." to "know is a state verb: I will have known him.",
            "She will have be travelling all night." to "will have been + -ing: She will have been travelling."),
        "Anniversaries, career milestones, long journeys, explaining how people will feel.",
        "will have been + -ing = how long an activity will have lasted by a future moment.")

    private val futureInPast = rule("b2-future-in-the-past", "Future in the past", B2, TENSES,
        "To talk about the future as it was seen from a moment in the past, change the future form into the past.",
        """
        was / were going to: I was going to call you, but I forgot. (a plan that didn't happen)
        would: She knew she would miss her family. (the past of 'will')
        was / were about to: We were about to leave when the phone rang. (very near future in the past)
        past continuous for arrangements: I was meeting Ravi at six, so I couldn't stay.
        was / were to + verb (formal, often in stories): It was the last time they were to see each other.
        """,
        listOf("I was going to buy that phone, but the price went up.", "He promised he would help us.", "We were about to give up when we found the key.", "They didn't know that the trip was going to change their lives."),
        listOf("I was going to called you." to "was going to + base verb: I was going to call you.",
            "She said she will be late." to "In the past, will → would: She said she would be late.",
            "We were about leaving when it rained." to "about to + verb: We were about to leave."),
        "Explaining changed plans, telling stories, reporting promises and expectations.",
        "Future seen from the past: was going to / would / was about to / past continuous.")

    private val beAboutTo = rule("b2-be-about-to-due-to", "be about to, be due to, be set to, be on the point of", B2, TENSES,
        "These expressions talk about the near or planned future, often in news and formal announcements.",
        """
        be about to + verb: very soon. Hurry — the train is about to leave.
        be on the point of + -ing: extremely soon (often a big decision). She was on the point of resigning when she got a promotion.
        be due to + verb: scheduled. The plane is due to land at 10:40. (be due + noun: The baby is due in May.)
        be set to + verb: expected to happen (news style). Prices are set to rise next year.
        be to + verb (formal plans and instructions): The Prime Minister is to visit Japan in June. You are to report to reception at nine.
        """,
        listOf("Quick, the film is about to start!", "The new bridge is due to open in March.", "Fuel prices are set to rise again.", "He was on the point of giving up when he finally found a job."),
        listOf("The meeting is about to starting." to "be about to + base verb: is about to start.",
            "The flight is due landing at six." to "be due to + verb: is due to land.",
            "I was on the point to leave." to "on the point of + -ing: on the point of leaving."),
        "Announcements, news headlines, timetables, formal instructions, describing dramatic moments.",
        "about to = very soon · on the point of + -ing = just about to · due to = scheduled · set to = expected (news).")

    private val usedTo = rule("b2-be-get-used-to", "be used to and get used to", B2, TENSES,
        "be used to means something is familiar and normal for you. get used to means it is becoming familiar.",
        """
        be used to + noun / -ing: I'm used to getting up early. (It's normal for me.)
        get used to + noun / -ing: It took me months to get used to the cold weather. (process of change)
        Both work in any tense: I'll soon get used to it. / She has never got used to living alone.
        Don't confuse with used to + base verb (a past habit): I used to live in Delhi.
        Negative: I'm not used to driving on the left. / I can't get used to the noise.
        """,
        listOf("I'm used to working at night.", "She's getting used to her new job.", "You'll soon get used to the food.", "We weren't used to such hot weather."),
        listOf("I'm used to get up early." to "be used to + -ing: I'm used to getting up early.",
            "I used to living in a big city." to "Familiar now → I'm used to living / Past habit → I used to live.",
            "She can't get used to drive in traffic." to "get used to + -ing: get used to driving."),
        "Talking about moving to a new place, starting a new job, changes in your routine.",
        "be used to + -ing = it's normal for me · get used to + -ing = it's becoming normal · used to + verb = past habit.")

    private val annoyingHabits = rule("b2-always-continuous-will-habits", "Habits: always + continuous, will and would", B2, TENSES,
        "We use special forms to describe habits, especially annoying ones, and typical behaviour.",
        """
        always / constantly / forever + present continuous (often annoying): He's always leaving his socks on the floor!
        Past: She was constantly interrupting the teacher.
        will + verb for typical present behaviour: My grandmother will sit in the garden for hours.
        would + verb for typical past behaviour: Every summer we would swim in the river.
        Stressed WILL / WOULD criticises: He WILL play loud music at midnight. (and it annoys me)
        """,
        listOf("You're always losing your keys!", "My brother is forever borrowing my clothes.", "Our old dog would wait by the door every evening.", "She'll often work late without complaining."),
        listOf("He always is complaining about his job." to "Word order: He is always complaining.",
            "My father would to read the newspaper every morning." to "would + base verb: would read.",
            "She's always forget my birthday." to "always + present continuous: She's always forgetting."),
        "Complaining politely or jokingly, describing people's character, telling stories about childhood.",
        "always + -ing = repeated (often annoying) · will / would + verb = typical behaviour.")

    private val distancingPast = rule("b2-past-for-politeness", "Past tenses for politeness and distance", B2, TENSES,
        "Past or continuous forms can make a request or question sound softer and more polite, even when we mean the present.",
        """
        I was wondering if you could help me. (more polite than 'Can you help me?')
        I wanted to ask you something. / I hoped you might have time.
        Were you looking for something? (shop assistants)
        Did you want to sit down? (gentle offer)
        The past continuous is the softest: I was hoping we could talk about my salary.
        These forms refer to now; the past only creates distance and politeness.
        """,
        listOf("I was wondering if you had a room for tonight.", "I wanted to ask about the job advert.", "We were hoping you could join us on Friday.", "Did you need any help with that?"),
        listOf("I am wondering if you can help me." to "Softer: I was wondering if you could help me.",
            "I was wondering if could you lend me some money." to "Statement order after 'if': if you could lend me.",
            "I was hoping that you will come." to "Keep the sequence: I was hoping that you would come / could come."),
        "Asking for favours, talking to managers or customers, formal emails and phone calls.",
        "Past / past continuous = softer and more polite, even about now.")

    private val presentNarrative = rule("b2-present-for-narrative", "Present tenses in stories, summaries and headlines", B2, TENSES,
        "We sometimes use present tenses to tell past events: to make a story feel alive, to summarise a book or film, and in news headlines.",
        """
        Informal stories (historic present): So I'm walking home, and this man comes up to me and asks for directions...
        Summaries of books and films: In the film, a young doctor moves to a village and falls in love.
        Sports commentary: He passes to Kohli, and Kohli hits it for six!
        Headlines use the present simple for recent past events: Minister resigns after scandal. (= has resigned)
        Headlines use 'to + verb' for the future and past participles for passives: PM to visit Japan. Ten injured in bus crash.
        """,
        listOf("In the novel, a boy runs away from home and joins a circus.", "Earthquake hits northern Japan.", "Local girl wins national science prize.", "New metro line to open next month."),
        listOf("In the film, the hero went to London and met his father." to "Summaries normally use the present: goes ... meets.",
            "Prime Minister will visit China. (headline)" to "Headline future: PM to visit China.",
            "Two people were injured in fire. (headline)" to "Headline passive: Two injured in fire."),
        "Telling funny stories, summarising books and films, reading and writing news.",
        "Present for summaries, lively stories and headlines · headline future = to + verb · headline passive = past participle.")

    val rules = listOf(pastPerfectCont, futurePerfect, futurePerfectCont, futureInPast, beAboutTo, usedTo, annoyingHabits, distancingPast, presentNarrative)

    val topics = listOf(
        B2Topic("gr-b2-past-perfect-continuous", 1, pastPerfectCont, "We had been waiting for an hour. He had been crying.", """
            F|We ___ (wait) for over an hour when the doctor finally called us in.|had been waiting|had been + -ing for duration before a past moment.
            F|Her hands were covered in paint. She ___ (decorate) the kitchen.|had been decorating|A visible result of an earlier activity.
            F|How long ___ you been working there before you were promoted?|had|Question: had + subject + been + -ing.
            F|The streets were flooded because it ___ (rain) for three days.|had been raining|Activity that explains a past situation.
            F|By the time I arrived, the guests ___ (dance) for hours.|had been dancing|Duration up to a past point.
            F|I was tired because I ___ (not / sleep) well for weeks.|hadn't been sleeping;had not been sleeping|Negative: hadn't been + -ing.
            F|They ___ (know) each other for years before they got married.|had known|know is a state verb → past perfect simple.
            F|She ___ (study) French for six years, so she spoke it well.|had been studying|Long activity before a past moment.
            F|When the manager came in, we ___ (argue) about the budget all morning.|had been arguing|Duration before the manager came in.
            F|He finally passed his test. He ___ (take) driving lessons since January.|had been taking|Activity continuing up to a past moment.
            F|The kitchen smelled wonderful. Mum ___ (cook) all afternoon.|had been cooking|The smell is the result.
            F|I ___ (read) only half of the book when the exam began.|had read|Amount completed → past perfect simple.
            X|I had been knowing Priya for ten years when she moved abroad.|I had known Priya for ten years when she moved abroad.|State verb: past perfect simple.
            X|We were driving for five hours when the car broke down.|We had been driving for five hours when the car broke down.|Duration before a past moment.
            X|She had been wrote the report when the power went off.|She had been writing the report when the power went off.;She had written the report when the power went off.|had been + -ing or had + past participle.
            X|How long you had been waiting?|How long had you been waiting?|Question order: had + subject.
            X|They had be working all night.|They had been working all night.|had BEEN + -ing.
            X|He was out of breath because he has been running.|He was out of breath because he had been running.|Past situation → past perfect continuous.
            X|I had been owning that car for twelve years before I sold it.|I had owned that car for twelve years before I sold it.|own is a state verb.
            X|When I met her, she had been lived in Chennai for two years.|When I met her, she had been living in Chennai for two years.;When I met her, she had lived in Chennai for two years.|been + -ing.
            M|'His clothes were dirty.' What is the best explanation?|He had been working in the garden.|He has been working in the garden.|He had been worked in the garden.|Past result → past perfect continuous.
            M|Which sentence focuses on duration before a past moment?|She had been teaching for twenty years when she retired.|She taught for twenty years.|She has taught for twenty years.|had been + -ing.
            M|Choose the correct sentence.|By noon, I had been typing for five hours.|By noon, I have been typing for five hours.|By noon, I was been typing for five hours.|had been + -ing.
            M|'I had been reading the book.' What does this suggest?|The reading was an activity that may not have been finished.|The book was definitely finished.|The reading happens now.|Continuous = activity, not result.
            M|Which verb cannot normally be used in the past perfect continuous?|belong|work|wait|belong is a state verb.
            M|'When we arrived, they had been playing for an hour.' When did they start playing?|An hour before we arrived|When we arrived|After we arrived|Duration up to our arrival.
            A|She had been waiting at the station for two hours.
            A|We had been living abroad for years before we came back.
            A|His eyes were red because he had been crying.
            A|How long had they been talking before you arrived?
            A|I had been feeling ill for days before I saw a doctor.
            T|Join with the past perfect continuous and 'for'.|I started waiting at six. The bus came at seven.|I had been waiting for an hour when the bus came.;I had been waiting for an hour before the bus came.|had been + -ing + for.
            T|Explain the result with the past perfect continuous.|She was sweating. (run)|She had been running.|Result → earlier activity.
            T|Rewrite with the past perfect continuous.|We started arguing at nine. We were still arguing when the boss arrived at eleven.|We had been arguing for two hours when the boss arrived.|Duration up to a past moment.
            T|Make a question with 'How long'.|They had been dating for a year when they got engaged.|How long had they been dating when they got engaged?|How long + had + subject + been + -ing?
            T|Change to the negative.|He had been eating well.|He hadn't been eating well.;He had not been eating well.|hadn't been + -ing.
            T|Correct the tense for a state verb.|I had been believing his story.|I had believed his story.|believe = state verb.
            C|The grass was wet. Explain why with a past activity.|It had been raining.;It had been raining all night.|Past perfect continuous for a cause.
            C|Arun looked exhausted when he got home. Explain with 'all day'.|He had been working all day.;He had been working hard all day.|Activity before the moment.
            C|You started learning the guitar in 2015. You gave a concert in 2020. Say how long.|I had been learning the guitar for five years when I gave a concert.;I had been learning the guitar for five years before I gave a concert.|Duration before a past event.
            O|Put the story in order.|Meera had been training for months.;She had been getting up at five every day.;On the day of the race, she felt ready.;She finished in second place.|Background (long activity), detail, moment, result.
            W|Write two sentences explaining why someone looked a certain way, using the past perfect continuous.|Her face was red because she had been running in the sun. Her shoes were muddy because she had been walking in the fields.|16
            W|Write one sentence about how long you had been doing something before a change in your life.|I had been working in a bank for six years before I started my own business.|12
            W|Write a short sentence about something you had been doing just before a phone call interrupted you.|I had been cooking dinner for half an hour when my sister called.|10
            """),
        B2Topic("gr-b2-future-perfect", 2, futurePerfect, "By June, I will have finished my degree.", """
            F|By the time you get home, I ___ (finish) cooking.|will have finished;'ll have finished|will have + past participle before a future time.
            F|By 2030, scientists ___ (develop) a cure, I hope.|will have developed|Completed before a future date.
            F|Don't phone at seven. I ___ (not / get) back by then.|won't have got;will not have got;won't have gotten|Negative future perfect.
            F|___ you have finished the report by Friday?|Will|Question: Will + subject + have + past participle.
            F|In two years, we ___ (pay) off the loan.|will have paid;'ll have paid|in + period = by the end of.
            F|The film ___ (start) by the time we park the car.|will have started;'ll have started|by the time + present, future perfect.
            F|I'm sure she ___ (hear) the news by now.|will have heard;'ll have heard|Confident guess about the past.
            F|By the end of the tour, the band ___ (play) in forty cities.|will have played|Total completed by a future point.
            F|We'll have moved house ___ the time the baby is born.|by|by the time.
            F|By the time you ___ (arrive), we'll have eaten.|arrive|Present after by the time.
            F|Hopefully, they ___ (repair) the lift before the weekend.|will have repaired;'ll have repaired|Completed before a future time.
            F|By next month, I ___ (work) here for exactly one year.|will have worked;'ll have worked;will have been working|Completed period by a future time.
            X|By next year, I will finish my training.|By next year, I will have finished my training.|Completed before → future perfect.
            X|By the time you will arrive, the shop will have closed.|By the time you arrive, the shop will have closed.|Present after by the time.
            X|She will has left by then.|She will have left by then.|will HAVE.
            X|Will you finished by six?|Will you have finished by six?|Will + have + past participle.
            X|By Monday, they will have fix the problem.|By Monday, they will have fixed the problem.|Past participle.
            X|By the end of the course, you will have learn a lot.|By the end of the course, you will have learnt a lot.;By the end of the course, you will have learned a lot.|learnt / learned.
            X|I won't finished the project by Friday.|I won't have finished the project by Friday.;I will not have finished the project by Friday.|won't have + past participle.
            X|Until 2028 the bridge will have been completed.|By 2028 the bridge will have been completed.|by = not later than.
            M|Choose the correct sentence.|By the time we arrive, the party will have ended.|By the time we will arrive, the party will have ended.|By the time we arrive, the party will end already.|by the time + present; future perfect.
            M|'By ten o'clock I'll have written the email.' When will the email be finished?|At or before ten o'clock|After ten o'clock|Exactly at noon|Completed before the time.
            M|Which time phrase often goes with the future perfect?|by the end of the month|last week|at the moment|by + future time.
            M|Choose the correct question.|Will they have finished the work by Monday?|Will they finished the work by Monday?|Have they will finish the work by Monday?|Will + have + past participle.
            M|'You'll have seen the news.' What does this mean?|I'm confident you have already seen it.|You will see it tomorrow.|You must watch it.|Confident guess about the past.
            M|Which sentence is NOT correct?|By tomorrow I will have finish it.|By tomorrow I will have finished it.|By tomorrow I'll have finished it.|Past participle needed.
            A|By the end of the year, we will have saved enough money.
            A|The guests will have left by midnight.
            A|Will you have finished your exams by June?
            A|By the time he retires, he will have worked here for forty years.
            A|I won't have read the whole book by Monday.
            T|Rewrite with the future perfect.|I'll finish the project before the end of the month.|I'll have finished the project by the end of the month.;I will have finished the project by the end of the month.|will have + past participle.
            T|Make a question.|They will have built the new school by next year.|Will they have built the new school by next year?|Will + subject + have.
            T|Make it negative.|We'll have sold all the tickets by Friday.|We won't have sold all the tickets by Friday.;We will not have sold all the tickets by Friday.|won't have.
            T|Rewrite with 'by the time'.|The train will leave before we get to the station.|By the time we get to the station, the train will have left.|by the time + present.
            T|Turn the guess into the future perfect.|I'm sure he has arrived by now.|He'll have arrived by now.;He will have arrived by now.|Confident guess.
            T|Rewrite with 'in' and the future perfect.|In three years' time, my degree will be finished.|In three years, I'll have finished my degree.;In three years, I will have finished my degree.|will have + past participle.
            C|Your target: run 500 km before December. Say what you'll have done.|By December, I'll have run 500 kilometres.;By December, I will have run 500 kilometres.|by + future time.
            C|Your friend is arriving at eight. You'll finish cleaning at seven. Tell her.|I'll have finished cleaning by the time you arrive.;I will have finished cleaning by the time you arrive.|by the time + present.
            C|Your manager asks if the report will be ready by Monday. Say no politely.|I'm afraid I won't have finished it by Monday.;I'm afraid I won't have finished the report by Monday.|won't have + past participle.
            O|Put the plan in order.|By March, we'll have hired two new designers.;By June, we'll have launched the new website.;By September, we'll have opened an office in Pune.;By the end of the year, we'll have doubled our sales.|Plan in time order.
            W|Write two sentences about what you will have achieved by a certain age or date.|By the time I'm thirty, I'll have bought my own flat. By next year, I'll have passed my B2 exam.|16
            W|Write one sentence using 'by the time' and the future perfect.|By the time my parents come home, I will have cleaned the whole house.|11
            W|Write a sentence about something that won't have happened by a certain time, and why.|The new road won't have opened by Diwali because the workers are on strike.|12
            """),
        B2Topic("gr-b2-future-perfect-continuous", 3, futurePerfectCont, "In March, I'll have been working here for five years.", """
            F|Next month, I ___ (work) here for exactly ten years.|will have been working;'ll have been working|will have been + -ing for duration.
            F|By the time we land, we ___ (fly) for sixteen hours.|will have been flying;'ll have been flying|Duration up to a future moment.
            F|She'll be exhausted. She ___ (study) since six this morning.|will have been studying;'ll have been studying|Explains a future state.
            F|In June, they ___ (live) in Canada for twenty years.|will have been living;'ll have been living|Duration by a future time.
            F|By the end of the season, he ___ (play) professional cricket for fifteen years.|will have been playing;'ll have been playing|Career milestone.
            F|In May, I ___ (know) Sita for a decade.|will have known;'ll have known|State verb → future perfect simple.
            F|By ten o'clock, the children ___ (watch) TV for three hours!|will have been watching;'ll have been watching|Duration (and criticism).
            F|How long ___ you have been teaching when you retire?|will|Will + subject + have been + -ing?
            F|When the bridge opens, workers ___ (build) it for four years.|will have been building;'ll have been building|Duration up to a future event.
            F|The guests will be hungry. They ___ (travel) all day.|will have been travelling;'ll have been travelling;will have been traveling|Reason for a future state.
            F|Next year, my parents ___ (be) married for forty years.|will have been|be is a state → will have been married.
            F|By Friday, I ___ (wait) for my visa for two months.|will have been waiting;'ll have been waiting|Duration.
            X|In June I will be working here for ten years.|In June, I will have been working here for ten years.;In June I will have been working here for ten years.|Duration up to a future point.
            X|By 2030 I will have been knowing her for twenty years.|By 2030, I will have known her for twenty years.;By 2030 I will have known her for twenty years.|know = state verb.
            X|She will have be travelling all night.|She will have been travelling all night.;She will have been traveling all night.|will have BEEN + -ing.
            X|By then, we will been waiting for three hours.|By then, we will have been waiting for three hours.|will HAVE been.
            X|How long you will have been living here?|How long will you have been living here?|Question order.
            X|Next week I will have been worked here for a year.|Next week, I will have been working here for a year.;Next week I will have been working here for a year.;Next week I will have worked here for a year.|been + -ing.
            X|By the time he arrives, he will have drove for ten hours.|By the time he arrives, he will have been driving for ten hours.;By the time he arrives, he will have driven for ten hours.|driven / been driving.
            X|In December we will have being married for five years.|In December, we will have been married for five years.;In December we will have been married for five years.|been married.
            M|Which sentence focuses on duration up to a future time?|By April, I'll have been learning Japanese for a year.|By April, I'll learn Japanese.|By April, I learn Japanese.|will have been + -ing.
            M|Choose the correct sentence.|When she retires, she'll have been teaching for 35 years.|When she will retire, she'll have been teaching for 35 years.|When she retires, she'll be teaching for 35 years.|Present after when; will have been + -ing.
            M|'They'll be tired — they'll have been walking all day.' Why will they be tired?|Because of a long activity before that time|Because they will start walking|Because they walked last year|Cause of a future state.
            M|Which verb needs the future perfect SIMPLE, not continuous?|own|work|travel|own is a state verb.
            M|Choose the correct question.|How long will you have been living here by next year?|How long will you have lived here by next year been?|How long you will have been living here by next year?|Will + subject + have been + -ing.
            M|'By 6 p.m. I'll have been driving for ten hours.' When did the driving start?|At about 8 a.m.|At 6 p.m.|At midnight|Ten hours before 6 p.m.
            A|By next month, I will have been working here for two years.
            A|They will have been travelling for twelve hours by the time they arrive.
            A|She will be tired because she will have been working all night.
            A|How long will you have been studying English by June?
            A|In September, we will have been living here for a decade.
            T|Rewrite with the future perfect continuous.|I started working here in 2020. In 2030 I'll still be working here.|In 2030, I'll have been working here for ten years.;In 2030, I will have been working here for ten years.|Duration up to 2030.
            T|Explain the future state with the future perfect continuous.|He'll be exhausted tonight. (drive / all day)|He'll have been driving all day.;He will have been driving all day.|Cause of a future state.
            T|Make a question with 'How long'.|By March, she'll have been training for six months.|How long will she have been training by March?|How long + will + subject + have been + -ing?
            T|Change to the simple form because of the state verb.|By then, I'll have been knowing him for years.|By then, I'll have known him for years.;By then, I will have known him for years.|State verb.
            T|Rewrite using 'by the time'.|We'll arrive at midnight. We'll be on the bus for ten hours.|By the time we arrive, we'll have been travelling for ten hours.;By the time we arrive, we'll have been on the bus for ten hours.;By the time we arrive, we will have been travelling for ten hours.|by the time + present.
            T|Make it negative.|By then, he'll have been working here long.|By then, he won't have been working here long.;By then, he will not have been working here long.|won't have been + -ing.
            C|Your company started in 2016. It's celebrating in 2026. Say how long.|In 2026, the company will have been running for ten years.;In 2026, we'll have been running the company for ten years.|Duration up to a future year.
            C|Your friend is coming at eight. You start cooking at five. Explain why you'll be tired.|I'll have been cooking for three hours by the time you come.;By the time you come, I'll have been cooking for three hours.|Duration + cause.
            C|You began learning the piano at six. You are sixteen next year. Say how long.|Next year, I'll have been learning the piano for ten years.;Next year, I will have been learning the piano for ten years.|Duration by next year.
            O|Put the speech in order.|Next week, our school will celebrate its fiftieth birthday.;By then, Mrs Nair will have been teaching here for thirty years.;She will have taught more than three thousand students.;Please join us to thank her.|Event, duration, result, invitation.
            W|Write one sentence about how long you will have been doing something by a future date.|By next summer, I'll have been learning English for three years.|10
            W|Write two sentences: why someone will feel tired at a future time, and what they will have achieved.|Rahul will be exhausted tonight because he'll have been working since six. But he'll have finished the whole project.|16
            W|Write a sentence about a family or work anniversary using the future perfect continuous or simple.|In May, my parents will have been married for thirty years.|10
            """),
        B2Topic("gr-b2-future-in-the-past", 4, futureInPast, "I was going to call you. She said she would help.", """
            F|I ___ (go) to call you, but my phone died.|was going|was going to = a plan that didn't happen.
            F|She promised she ___ help me with the move.|would|Past of will.
            F|We were ___ to leave when it started to pour.|about|was about to = very near future in the past.
            F|I couldn't come because I ___ (meet) a client at six.|was meeting|Past continuous for an arrangement.
            F|He knew the exam ___ be difficult.|would;was going to|Future seen from the past.
            F|They ___ (going / move) to Goa, but they changed their minds.|were going to move|Changed plan.
            F|At that moment, I didn't realise how important that day ___ be.|would;was going to|Future seen from the past.
            F|I thought it ___ (rain), so I took an umbrella.|would rain;was going to rain|Past prediction.
            F|The train was about ___ leave, so we ran.|to|about to + verb.
            F|She told me she ___ (start) a new job the following Monday.|was starting;would start;was going to start|Arrangement seen from the past.
            F|It was the last time they ___ see each other.|were to;would|Formal / story style: were to.
            F|We had hoped the weather ___ improve, but it didn't.|would|would after a past hope.
            X|I was going to called you yesterday.|I was going to call you yesterday.|going to + base verb.
            X|She said she will be late.|She said she would be late.;She said she'd be late.|will → would in the past.
            X|We were about leaving when the phone rang.|We were about to leave when the phone rang.|about to + verb.
            X|I thought the film will be boring.|I thought the film would be boring.;I thought the film was going to be boring.|Past thought → would.
            X|He was going to visiting us, but he got ill.|He was going to visit us, but he got ill.|going to + base verb.
            X|They knew it is going to be a hard winter.|They knew it was going to be a hard winter.|Past → was going to.
            X|I was meet my cousin at the airport, so I left early.|I was meeting my cousin at the airport, so I left early.|Past continuous arrangement.
            X|She promised that she would to write every week.|She promised that she would write every week.|would + base verb.
            M|'I was going to buy a car.' What happened?|I planned to, but probably didn't.|I bought it.|I will buy it tomorrow.|Plan that didn't happen.
            M|Choose the correct sentence.|He said he would phone, but he didn't.|He said he will phone, but he didn't.|He said he phones, but he didn't.|Past of will.
            M|Which sentence means something nearly happened?|We were about to cancel the trip.|We cancelled the trip.|We will cancel the trip.|was about to.
            M|Choose the best sentence for a past arrangement.|I was having dinner with Neha that evening, so I said no.|I have dinner with Neha that evening, so I said no.|I would have dinner with Neha, so I say no.|Past continuous for arrangements.
            M|'Little did she know that she was to become famous.' What does 'was to become' mean?|became later (destiny)|wanted to become|had to become|was to = future in the past (story style).
            M|Choose the correct sentence.|I thought you were going to help me.|I thought you are going to help me.|I thought you will help me.|Past thought → were going to.
            A|I was going to email you, but I forgot.
            A|She knew that the journey would be long.
            A|We were about to go to bed when the doorbell rang.
            A|He promised he would never lie to me again.
            A|They were going to get married in June, but they postponed it.
            T|Rewrite with 'was going to'.|I planned to cook dinner, but I was too tired.|I was going to cook dinner, but I was too tired.|Unfulfilled plan.
            T|Report with 'would'.|"I'll be home by ten," she said.|She said she would be home by ten.;She said she'd be home by ten.|will → would.
            T|Rewrite with 'was about to'.|I was just going to leave when you called.|I was about to leave when you called.|very near future in the past.
            T|Rewrite with 'were going to'.|We intended to buy a house, but prices went up.|We were going to buy a house, but prices went up.|Changed plan.
            T|Rewrite the prediction in the past.|I think it will be a great evening.|I thought it would be a great evening.;I thought it was going to be a great evening.|will → would.
            T|Explain why you couldn't come, using the past continuous for an arrangement.|I had an appointment with the dentist at four.|I was seeing the dentist at four.;I was going to the dentist at four.|Past arrangement.
            C|You planned to go to the gym yesterday. You didn't go because it rained.|I was going to go to the gym yesterday, but it rained.|was going to.
            C|Your brother promised: 'I'll fix your bike.' He didn't. Complain.|You said you would fix my bike!;You promised you would fix my bike!;You said you'd fix my bike!|would.
            C|You were just leaving the office. Your boss called you back.|I was about to leave the office when my boss called me back.;I was about to leave when my boss called me back.|was about to ... when.
            O|Put the story in order.|I was going to study medicine.;But in my last year at school, I fell in love with drawing.;I knew my parents would be disappointed.;In the end, they supported my decision to study design.|Plan, change, expectation, result.
            W|Write two sentences about plans you had that didn't happen, and why.|I was going to travel to Europe last summer, but my visa didn't arrive. We were going to have a party, but the rain spoiled everything.|18
            W|Write one sentence about a moment when something interrupted you, using 'was about to'.|I was about to send the email when I noticed a big mistake.|10
            W|Write a sentence about a promise someone made in the past, using 'would'.|My uncle promised that he would take me to the cricket match.|10
            """),
        B2Topic("gr-b2-be-about-to-due-to", 5, beAboutTo, "The train is about to leave. Prices are set to rise.", """
            F|Hurry up! The film is about ___ start.|to|be about to + verb.
            F|The flight from Dubai is due ___ land at 10:15.|to|be due to + verb.
            F|Petrol prices are ___ to rise again next month.|set;expected;likely|be set to = expected (news).
            F|She was on the point ___ resigning when they offered her a promotion.|of|on the point of + -ing.
            F|The baby is ___ in November.|due|be due + noun / time.
            F|The President ___ to visit Kerala next week. (formal plan)|is|be to + verb (formal arrangement).
            F|All visitors ___ to sign in at reception. (instruction)|are|be to = an official instruction.
            F|I was just about to ___ (call) you!|call|about to + base verb.
            F|The new airport is ___ to open in 2027.|due;set;expected|scheduled.
            F|We were on the point of ___ (give) up when we saw the lights of the village.|giving|on the point of + -ing.
            F|The talks ___ due to finish tomorrow.|are|be due to.
            F|The company is set ___ announce record profits.|to|set to + verb.
            X|The ceremony is about to beginning.|The ceremony is about to begin.|about to + base verb.
            X|The flight is due landing at six.|The flight is due to land at six.|due to + verb.
            X|I was on the point to leave.|I was on the point of leaving.|on the point of + -ing.
            X|Prices are set rising next year.|Prices are set to rise next year.|set to + verb.
            X|The Prime Minister is to visiting Japan.|The Prime Minister is to visit Japan.|be to + base verb.
            X|The train is about leave.|The train is about to leave.|about TO.
            X|The report is due to finish on Friday by us.|We are due to finish the report on Friday.;The report is due on Friday.|Clear subject: we are due to / the report is due.
            X|She is on the point to have her baby.|She is about to have her baby.;She is on the point of having her baby.|about to / on the point of + -ing.
            M|Which sentence describes something that will happen in a few seconds?|The race is about to begin.|The race is due to begin in May.|The race is set to begin next year.|about to = very soon.
            M|Which is typical of a news headline?|Fuel prices set to rise|Fuel prices are about rising|Fuel prices on the point to rise|set to + verb.
            M|'The new bridge is due to open in June.' This means:|It is scheduled to open in June.|It opened in June.|It might open one day.|due to = scheduled.
            M|Choose the correct sentence.|He was on the point of quitting.|He was on the point to quit.|He was on point of quit.|on the point of + -ing.
            M|'You are to wear a helmet on the site.' This is:|an official instruction|a suggestion|a question|be to = instruction.
            M|Which sentence is correct?|Our flight is due at 9:30.|Our flight is due arriving at 9:30.|Our flight due to at 9:30.|be due + time.
            A|The concert is about to start.
            A|The new hospital is due to open next spring.
            A|House prices are set to fall this year.
            A|She was on the point of crying.
            A|All staff are to attend the meeting on Monday.
            T|Rewrite with 'about to'.|The plane will take off in a few seconds.|The plane is about to take off.|very soon.
            T|Rewrite with 'due to'.|The train is scheduled to arrive at 4:20.|The train is due to arrive at 4:20.|scheduled → due to.
            T|Rewrite as a headline with 'set to'.|Experts expect that unemployment will fall.|Unemployment set to fall.|Headline: set to + verb.
            T|Rewrite with 'on the point of'.|I almost gave up, but then I succeeded.|I was on the point of giving up, but then I succeeded.|on the point of + -ing.
            T|Rewrite as a formal arrangement with 'be to'.|The minister will open the new school on Monday. (official plan)|The minister is to open the new school on Monday.|be to + verb.
            T|Rewrite with 'was about to'.|I nearly sent the message, but I stopped.|I was about to send the message, but I stopped.|was about to.
            C|Your bus leaves in one minute. Tell your friend.|The bus is about to leave!;Our bus is about to leave!|about to.
            C|The museum's new wing is scheduled to open in March. Write a sentence for a website.|The new wing is due to open in March.;The museum's new wing is due to open in March.|due to.
            C|Write a news headline: experts expect petrol prices to go up.|Petrol prices set to rise.|set to.
            O|Put the announcement in order.|Ladies and gentlemen, the show is about to begin.;Please switch off your mobile phones.;The performance is due to finish at ten.;There will be one interval.|Opening, instruction, timing, detail.
            W|Write two news-style sentences using 'set to' and 'due to'.|Rents in Bengaluru are set to rise again this year. The new metro line is due to open in December.|16
            W|Write one sentence about a dramatic moment using 'on the point of'.|She was on the point of leaving the interview when they called her name.|11
            W|Write a sentence describing something that is about to happen right now.|The cricket match is about to start, and the stadium is full.|10
            """),
        B2Topic("gr-b2-be-get-used-to", 6, usedTo, "I'm used to getting up early. You'll get used to it.", """
            F|I'm used to ___ (work) long hours.|working|be used to + -ing.
            F|It took me a year to get used to ___ (drive) in Mumbai.|driving|get used to + -ing.
            F|When I was a child, I ___ to live near the sea.|used|used to + verb = past habit.
            F|She isn't used ___ cold weather.|to|be used to + noun.
            F|Don't worry. You'll soon ___ used to the new system.|get|get used to = become familiar.
            F|Have you got used to ___ (live) on your own yet?|living|get used to + -ing.
            F|We ___ used to eating spicy food, so it's no problem for us.|are;'re|be used to.
            F|He never got used to ___ (wear) a suit.|wearing|get used to + -ing.
            F|I didn't ___ to like coffee, but now I love it.|use|didn't use to.
            F|At first, I found the noise annoying, but I'm ___ to it now.|used|be used to + noun.
            F|She's slowly getting used to ___ new colleagues.|her|get used to + noun.
            F|It's hard to get used to ___ (not / have) a car.|not having|get used to + not + -ing.
            X|I'm used to get up at five.|I'm used to getting up at five.;I am used to getting up at five.|be used to + -ing.
            X|I used to living in a village.|I used to live in a village.;I'm used to living in a village.|Past habit → used to live; familiar → I'm used to living.
            X|She can't get used to drive on the left.|She can't get used to driving on the left.|get used to + -ing.
            X|Are you used to work at night?|Are you used to working at night?|be used to + -ing.
            X|I'm not use to this weather.|I'm not used to this weather.;I am not used to this weather.|be usED to.
            X|We got used to wake up early.|We got used to waking up early.|got used to + -ing.
            X|He is getting use to the food.|He is getting used to the food.|getting usED to.
            X|Did you used to play football?|Did you use to play football?|did + use to.
            M|'I'm used to driving in traffic.' This means:|Driving in traffic is normal for me.|I drove in traffic in the past.|I am learning to drive.|be used to = familiar.
            M|'I'm getting used to my new job.' This means:|It's becoming familiar.|I had this job in the past.|I don't like it at all.|get used to = process.
            M|Choose the correct sentence.|It took months to get used to the climate.|It took months to get used the climate.|It took months to used to the climate.|get used to + noun.
            M|Which sentence talks about a past habit?|We used to go fishing on Sundays.|We are used to going fishing.|We got used to going fishing.|used to + verb.
            M|Choose the correct sentence.|I'll never get used to getting up at five.|I'll never get used to get up at five.|I'll never use to get up at five.|get used to + -ing.
            M|'She wasn't used to such big crowds.' Which is true?|Big crowds were unusual for her.|She used to love crowds.|She is used to crowds now.|be used to (negative, past).
            A|I'm not used to eating so late.
            A|It took me a long time to get used to the noise.
            A|She has finally got used to her new glasses.
            A|Are you used to working from home?
            A|We used to spend our holidays in a fishing village.
            T|Rewrite with 'be used to'.|Working at night is normal for me.|I'm used to working at night.;I am used to working at night.|be used to + -ing.
            T|Rewrite with 'get used to'.|Living alone is becoming easier for her.|She's getting used to living alone.;She is getting used to living alone.|get used to (process).
            T|Rewrite with 'used to'.|I played tennis a lot as a teenager, but I don't now.|I used to play tennis a lot as a teenager.;I used to play tennis as a teenager.|Past habit.
            T|Make it negative.|I'm used to the cold.|I'm not used to the cold.;I am not used to the cold.|be not used to.
            T|Make a question.|You've got used to the new software.|Have you got used to the new software?|Have + subject + got used to?
            T|Rewrite with 'still can't get used to'.|Wearing a uniform still feels strange to him.|He still can't get used to wearing a uniform.|can't get used to + -ing.
            C|You moved to Delhi in winter. The cold was difficult at first, but now it's fine.|I've got used to the cold.;I'm used to the cold now.;I've got used to the cold weather.|get / be used to.
            C|Your friend is worried about her first night shift. Encourage her.|Don't worry, you'll soon get used to it.;You'll get used to it soon.;You'll soon get used to working at night.|get used to.
            C|As a child, you walked to school every day. Say this.|I used to walk to school every day.;When I was a child, I used to walk to school every day.|used to + verb.
            O|Put the paragraph in order.|When I moved to London, everything felt strange.;I wasn't used to the grey weather.;I also had to get used to driving on the left.;After a year, I was completely used to my new life.|Situation, difficulty, process, result.
            W|Write two sentences about something you are used to and something you are getting used to.|I'm used to getting up early because of my job. I'm still getting used to cooking for myself.|16
            W|Write one sentence about something you found hard to get used to in a new place.|It took me months to get used to the heavy traffic in Bengaluru.|11
            W|Write a sentence about a past habit with 'used to' and a present one with 'be used to'.|I used to hate early mornings, but now I'm used to waking up at six.|13
            """),
        B2Topic("gr-b2-always-continuous-will-habits", 7, annoyingHabits, "He's always leaving his socks on the floor! We would swim every summer.", """
            F|My flatmate is always ___ (leave) dirty dishes in the sink.|leaving|always + present continuous (annoying).
            F|She was constantly ___ (interrupt) the teacher.|interrupting|Past: was constantly + -ing.
            F|Every evening, my grandfather ___ sit on the balcony and read.|would;used to|would = typical past behaviour.
            F|You're forever ___ (lose) your phone!|losing|forever + -ing.
            F|My cat ___ sleep for hours in the sun. (typical present behaviour)|will|will = typical behaviour.
            F|When we were kids, we ___ climb the mango tree after school.|would;used to|Past habit.
            F|He's always ___ (complain) about the traffic.|complaining|always + -ing.
            F|Why are you always ___ (borrow) my charger?|borrowing|Annoying repeated action.
            F|In the 1990s, people ___ write letters instead of emails.|would;used to|Past habit.
            F|She will ___ (talk) for hours if you let her.|talk|will + base verb.
            F|My boss is constantly ___ (change) his mind.|changing|constantly + -ing.
            F|As a child, I ___ to have a dog called Tiger.|used|States: used to (not would).
            X|He always is complaining about his job.|He is always complaining about his job.;He's always complaining about his job.|be + always + -ing.
            X|My father would to read the paper every morning.|My father would read the paper every morning.|would + base verb.
            X|She's always forget my birthday.|She's always forgetting my birthday.;She always forgets my birthday.|always + -ing / always + present simple.
            X|When I was at college, I would have a red scooter.|When I was at college, I used to have a red scooter.;When I was at college, I had a red scooter.|State → used to, not would.
            X|You are forever to lose your keys.|You are forever losing your keys.;You're forever losing your keys.|forever + -ing.
            X|Every summer we would to visit our cousins.|Every summer we would visit our cousins.;Every summer, we would visit our cousins.|would + base verb.
            X|My brother constantly is playing video games.|My brother is constantly playing video games.|be + constantly + -ing.
            X|The baby will to cry if you leave the room.|The baby will cry if you leave the room.|will + base verb.
            M|Which sentence shows that the speaker is annoyed?|He's always taking my pen without asking.|He takes my pen sometimes.|He took my pen yesterday.|always + continuous = annoyance.
            M|Which sentence about the past is NOT correct?|We would live in a small flat.|We used to live in a small flat.|We would play cricket in the street.|would is not used for states.
            M|'My grandmother will sit in the garden for hours.' What does 'will' show here?|typical behaviour|a future plan|a promise|will = characteristic habit.
            M|Choose the correct sentence.|She was always singing in the shower.|She always was singing in the shower.|She was always sing in the shower.|was + always + -ing.
            M|'He WILL leave the door open!' (stressed 'will') The speaker is:|annoyed by a habit|making a prediction|making an offer|Stressed will = criticism.
            M|Which sentence describes a typical past habit?|On Sundays, my father would cook for everyone.|On Sundays, my father will cook for everyone.|On Sundays, my father is cooking for everyone.|would = past habit.
            A|You're always leaving the lights on.
            A|My neighbour is constantly playing loud music.
            A|We would spend every holiday at our grandparents' house.
            A|My dog will wait by the door until I come home.
            A|She was forever asking difficult questions.
            T|Make it sound annoyed with 'always'.|My brother uses my laptop without asking.|My brother is always using my laptop without asking.|always + present continuous.
            T|Rewrite with 'would'.|Every morning, my grandmother used to make fresh chapatis.|Every morning, my grandmother would make fresh chapatis.|would = past habit (action).
            T|Rewrite with 'constantly' in the past.|He checked his phone again and again during dinner.|He was constantly checking his phone during dinner.|was constantly + -ing.
            T|Rewrite with 'will' for typical behaviour.|My son usually plays football for hours after school.|My son will play football for hours after school.|will = characteristic.
            T|Rewrite with 'forever'.|You keep asking me the same question!|You're forever asking me the same question!;You are forever asking me the same question!|forever + -ing.
            T|Correct the state verb.|When I was a student, I would own a motorbike.|When I was a student, I used to own a motorbike.|State → used to.
            C|Your colleague keeps taking your stapler. Complain to a friend.|He's always taking my stapler!;My colleague is always taking my stapler!|always + -ing.
            C|Describe a habit of your grandfather in the past: walking to the temple every morning.|My grandfather would walk to the temple every morning.;Every morning, my grandfather would walk to the temple.|would.
            C|Describe your cat's typical behaviour: it sleeps on your keyboard.|My cat will sleep on my keyboard.;My cat will often sleep on my keyboard.|will = typical behaviour.
            O|Put the description in order.|My childhood summers were wonderful.;Every morning, we would run down to the river.;My grandmother would make us mango juice.;In the evenings, she would tell us old stories.|Topic, habit, habit, habit.
            W|Write two sentences about an annoying habit of someone you know, using 'always' or 'constantly'.|My roommate is always leaving wet towels on the bed. He's constantly playing music at midnight.|14
            W|Write two sentences about childhood habits using 'would'.|Every Sunday, my father would take us to the beach. We would buy ice cream on the way home.|16
            W|Write a sentence about a pet's or person's typical behaviour using 'will'.|My little sister will watch cartoons for hours if nobody stops her.|11
            """),
        B2Topic("gr-b2-past-for-politeness", 8, distancingPast, "I was wondering if you could help me.", """
            F|I was ___ if you could give me a lift to the station.|wondering|I was wondering if...
            F|I ___ to ask you about the job advert in the paper.|wanted|wanted to ask = polite.
            F|We were ___ you could join us for dinner on Saturday.|hoping|We were hoping...
            F|I was wondering if you ___ (have) a room for tonight.|had|Past after 'I was wondering if'.
            F|___ you want something to drink? (polite offer)|Did|Did you want...? = softer offer.
            F|I was hoping you ___ check my CV.|could;might;would|Past modal for politeness.
            F|Excuse me, ___ you looking for anything in particular?|were|Were you looking...? (shop)
            F|I was wondering ___ you'd like to come with us.|if;whether|wondering if/whether.
            F|I just ___ to say thank you for your help.|wanted|I just wanted to say...
            F|I was thinking we ___ (meet) on Thursday instead.|could meet;might meet|Polite suggestion.
            F|I hoped you ___ be able to help me with this form.|might;would|Softer than 'will'.
            F|We were wondering whether it ___ be possible to change our booking.|would;might|Polite enquiry.
            X|I am wondering if you can help me.|I was wondering if you could help me.|Past = more polite.
            X|I was wondering if could you lend me your car.|I was wondering if you could lend me your car.|Statement order after if.
            X|I was hoping that you will come.|I was hoping that you would come.;I was hoping that you could come.|Keep the past form.
            X|I wanted ask you a question.|I wanted to ask you a question.|wanted + to.
            X|We were wondering do you have any free tables.|We were wondering if you had any free tables.;We were wondering if you have any free tables.|if + statement order.
            X|I was wondering that you could help.|I was wondering if you could help.;I was wondering whether you could help.|wonder if/whether.
            X|Was you looking for something?|Were you looking for something?|you → were.
            X|I was hope you could call me back.|I was hoping you could call me back.;I hoped you could call me back.|was hoping.
            M|Which is the most polite request to a manager?|I was wondering if I could leave a little early today.|Can I leave early today?|I want to leave early today.|Past continuous = most polite.
            M|'I was wondering if you were free.' When is the speaker asking about?|Now or the near future|Only yesterday|Last year|Past form, present meaning.
            M|Choose the correct sentence.|I was wondering whether you could help me.|I was wondering whether could you help me.|I wondered could you help me.|Statement order.
            M|Which offer sounds softest?|Did you want me to carry that for you?|Do you want me to carry that?|I'll carry that.|Past = softer.
            M|Choose the correct email opening.|I wanted to ask about your evening courses.|I want ask about your evening courses.|I was want to ask about your evening courses.|wanted to + verb.
            M|Why does a shop assistant say 'Were you looking for something?'|to sound polite and less direct|because the customer left|to ask about yesterday|Distancing past.
            A|I was wondering if you could help me.
            A|We were hoping you would stay for dinner.
            A|I just wanted to say how much I enjoyed the evening.
            A|Did you want to sit by the window?
            A|I was wondering whether you had any jobs available.
            T|Make it more polite with 'I was wondering if'.|Can you send me the file?|I was wondering if you could send me the file.|I was wondering if + could.
            T|Make it more polite with 'I wanted to'.|I want to ask about my exam results.|I wanted to ask about my exam results.|wanted = softer.
            T|Make it more polite with 'We were hoping'.|Will you come to our wedding?|We were hoping you would come to our wedding.;We were hoping you could come to our wedding.|were hoping + would/could.
            T|Make the offer softer.|Do you need a hand?|Did you need a hand?|Past = softer.
            T|Make it more polite.|Is there a table for two?|I was wondering if there was a table for two.;I was wondering if you had a table for two.|Distancing past.
            T|Make the suggestion softer with 'I was thinking'.|Let's meet at the café.|I was thinking we could meet at the café.|Polite suggestion.
            C|You want your neighbour to water your plants while you're away. Ask very politely.|I was wondering if you could water my plants while I'm away.;I was wondering if you could water my plants.|I was wondering if.
            C|Write the first line of an email asking a company about internships.|I wanted to ask whether you offer internships.;I wanted to ask about internships at your company.;I was wondering if you offer internships.|Polite opening.
            C|You'd like your manager to give you Friday off. Ask politely.|I was hoping I could take Friday off.;I was wondering if I could take Friday off.|Polite request.
            O|Put the phone call in order.|Hello, I was wondering if you could help me.;I booked a room for Saturday night.;I was hoping to change it to Sunday.;Would that be possible?|Opening, background, request, question.
            W|Write two polite requests to a manager or teacher using 'I was wondering if' and 'I was hoping'.|I was wondering if I could submit the report on Monday. I was hoping you might give me some feedback.|16
            W|Write a polite opening line for a formal email.|I wanted to ask whether there are any places left on the photography course.|12
            W|Write a polite offer to a guest using a past form.|Did you want something to drink before dinner?|7
            """),
        B2Topic("gr-b2-present-for-narrative", 9, presentNarrative, "In the film, a doctor moves to a village. Minister resigns.", """
            F|In the novel, a young girl ___ (find) a secret door in her house.|finds|Summaries use the present simple.
            F|Headline: Earthquake ___ (hit) northern Japan.|hits|Headline present for a recent event.
            F|Headline: Prime Minister ___ visit Brazil next week.|to|Headline future = to + verb.
            F|Headline: Ten ___ (injure) in bus crash.|injured|Headline passive = past participle.
            F|So I'm standing at the bus stop, and this man ___ (walk) up to me...|walks|Historic present in a lively story.
            F|In the first act, Hamlet ___ (meet) the ghost of his father.|meets|Present for plot summaries.
            F|Commentary: Dhoni ___ (hit) the ball high into the air... it's a six!|hits|Sports commentary uses the present.
            F|Headline: Local teacher ___ (win) national award.|wins|Present simple headline.
            F|In the film, the hero ___ (lose) his job and moves back to his village.|loses|Plot summary.
            F|Headline: New hospital ___ open in March.|to|to + verb = future.
            F|The story ___ (take) place in Kolkata in the 1940s.|takes|Summaries: present simple.
            F|Headline: Thieves ___ (steal) rare paintings from museum.|steal|Headline present.
            X|In the film, the hero went to London and met his father.|In the film, the hero goes to London and meets his father.|Summaries use the present.
            X|Prime Minister will visit China. (headline)|Prime Minister to visit China.|Headline future: to + verb.
            X|Two people were injured in fire. (headline)|Two injured in fire.|Headline passive: past participle.
            X|The book is telling the story of a poor farmer.|The book tells the story of a poor farmer.|State verb 'tell the story' → present simple.
            X|Headline: Government has announced new tax.|Government announces new tax.|Headlines: present simple.
            X|At the end of the film, she is deciding to leave.|At the end of the film, she decides to leave.|Present simple for events.
            X|Headline: Prices are going to rise.|Prices to rise.|Headline future: to + verb.
            X|The novel is set in Goa and followed two sisters.|The novel is set in Goa and follows two sisters.|Keep the present.
            M|Which is a typical newspaper headline?|Storm hits coast|The storm has hit the coast yesterday|A storm was hitting the coast|Short present simple.
            M|'Minister to resign' means:|The minister will resign.|The minister resigned last year.|The minister wants to resign.|to + verb = future.
            M|Which tense is normal for summarising a film plot?|present simple|past perfect|future continuous|Summaries: present.
            M|'Five arrested after protest' means:|Five people were arrested.|Five people arrested someone.|Five people will arrest someone.|Past participle = passive.
            M|Why do people tell jokes in the present ('A man walks into a bar...')?|to make the story feel lively and immediate|because it happens every day|because it's in the future|Historic present.
            M|Choose the best summary sentence.|In the story, an old fisherman catches a huge fish.|In the story, an old fisherman had caught a huge fish.|In the story, an old fisherman will catch a huge fish.|Present simple.
            A|In the film, a teacher changes the lives of her students.
            A|The story takes place in a small village in Assam.
            A|Heavy rain causes floods in Chennai.
            A|Twenty rescued from sinking boat.
            A|Indian scientists to launch new satellite.
            T|Write the headline (present simple).|The government has banned plastic bags.|Government bans plastic bags.|Headline present.
            T|Write the headline (future).|The Chief Minister will open a new bridge.|Chief Minister to open new bridge.|to + verb.
            T|Write the headline (passive).|Three students were injured in a lab fire.|Three students injured in lab fire.|Past participle.
            T|Rewrite as a summary in the present.|In the book, a boy ran away from home and joined a circus.|In the book, a boy runs away from home and joins a circus.|Summary present.
            T|Rewrite as a lively story with the historic present.|I was walking home when a dog started following me.|I'm walking home, and a dog starts following me.;So I'm walking home, and this dog starts following me.|Historic present.
            T|Write the headline.|A local girl has won a national chess championship.|Local girl wins national chess championship.|Headline present.
            C|Summarise the start of a film: a young woman moves to Mumbai to become an actor.|In the film, a young woman moves to Mumbai to become an actor.|Present simple summary.
            C|Write a headline: the price of onions will go up.|Onion prices to rise.;Onion prices set to rise.|to + verb.
            C|Write a headline: 200 workers were rescued from a mine.|200 workers rescued from mine.;200 rescued from mine.|Past participle.
            O|Put the summary in order.|The film begins in a small village in Rajasthan.;A young girl dreams of becoming a wrestler.;Her father trains her, even though the village laughs at them.;In the end, she wins a national championship.|Setting, character, conflict, ending.
            W|Write a three-sentence summary of a film or book you know, using the present simple.|The film follows a poor boy from Mumbai. He enters a TV quiz show and answers every question correctly. In the end, he wins the prize and finds the girl he loves.|25
            W|Write two headlines about events in your city: one about the past and one about the future.|Heavy rain floods city roads. New metro line to open in June.|10
            W|Write the beginning of a funny story using the historic present.|So I'm sitting in the exam hall, and suddenly my phone starts ringing.|11
            """),
    )
}
