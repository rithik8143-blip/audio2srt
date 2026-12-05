package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section A (syllabus 1–8): the present perfect for unfinished time, the present perfect continuous, and stative verbs. */
internal object B1GrammarPerfect {

    private val forSince = rule("b1-pp-for-since", "Present perfect for unfinished time: for and since", B1, TENSES,
        "When something started in the past and is still true now, English uses the present perfect — not the present simple.",
        """
        have / has + past participle + for / since: I have lived here for six years. She has worked at the bank since 2019.
        for + a period of time: for two weeks, for ten minutes, for a long time, for ages.
        since + the starting point: since Monday, since 2015, since I was a child, since last summer.
        The situation is STILL true. If it is finished, use the past simple: I lived in Delhi for six years (I don't live there now).
        Many languages use the present here ("I am living here since six years"). English does not.
        """,
        listOf("I've known Priya for ten years.", "We have had this car since 2018.", "He has been a teacher since he left college.", "They've lived next door for a long time."),
        listOf("I am living here since 2015." to "Started in the past and still true → present perfect: I have lived here since 2015.",
            "She has worked here since three years." to "A period of time → for: for three years.",
            "I have lived in Delhi for six years, but now I live in Pune." to "Finished → past simple: I lived in Delhi for six years."),
        "Talking about your job, home, relationships and anything that started in the past and continues now.",
        "for + how long; since + when it started. Still true → have / has + past participle.")

    private val howLong = rule("b1-pp-how-long", "How long have you...?", B1, QUESTIONS_NEGATIVES,
        "To ask about the length of a situation that is still going on, ask 'How long have you...?'.",
        """
        How long + have / has + subject + past participle?  How long have you lived here? How long has she had that phone?
        Answers: For three years. / Since 2021. / Since I moved to Bengaluru.
        'How long are you here?' asks about the future (how long you will stay). 'How long have you been here?' asks about the time until now.
        For finished situations use the past simple: How long did you live in Chennai? (You don't live there now.)
        """,
        listOf("How long have you worked at this company?", "How long has your brother had his bike?", "How long have they been married?", "How long did you study in Mysuru?"),
        listOf("How long do you live here?" to "Until now → present perfect: How long have you lived here?",
            "How long you have known him?" to "Question order: How long have you known him?",
            "How long has she lived in London before she moved?" to "Finished → past simple: How long did she live in London?"),
        "Getting to know people: jobs, homes, hobbies, friendships.",
        "How long + have / has + subject + past participle?")

    private val recently = rule("b1-pp-recently", "Present perfect with recently, lately, so far, this week", B1, TENSES,
        "Some time words mean 'in a period that is not finished yet' or 'a short time before now'. They usually go with the present perfect.",
        """
        recently / lately: Have you seen any good films recently? I haven't slept well lately.
        so far / up to now: We've sold 200 tickets so far.
        this week / this month / this year / today (when the period is not over): I've drunk three coffees today.
        Compare: I drank three coffees yesterday. (yesterday is finished → past simple.)
        This morning: use the present perfect if it is still morning, the past simple if it is now afternoon.
        """,
        listOf("I've been very busy lately.", "She has called me twice this week.", "So far, we've visited four cities.", "Have you read anything interesting recently?"),
        listOf("I've seen him yesterday." to "yesterday is finished → past simple: I saw him yesterday.",
            "We visited three countries so far." to "so far = up to now → present perfect: We've visited.",
            "Did you see any good films lately?" to "lately → present perfect: Have you seen...?"),
        "Updates at work, catching up with friends, talking about your week.",
        "Period still open (today, this week, so far) → present perfect. Period finished (yesterday, last week) → past simple.")

    private val news = rule("b1-pp-news", "Present perfect for news and changes", B1, TENSES,
        "Use the present perfect to give news, or to say that something has changed and the result is important now.",
        """
        News: The prime minister has arrived in Tokyo. A new metro line has opened.
        Changes: Prices have gone up. My English has improved. The town has grown a lot.
        When you give details (when, where, how), change to the past simple: A new metro line has opened. It opened on Monday.
        Common verbs for change: go up, go down, increase, fall, improve, get better / worse, grow, change.
        """,
        listOf("The price of petrol has gone up again.", "Our team has won the cup!", "My son has grown so much this year.", "The company has opened a new office. It opened in March."),
        listOf("Prices went up, so now everything is expensive." to "Result now → Prices have gone up.",
            "A new mall has opened last week." to "Detail with a past time → past simple: opened last week.",
            "My English is improved a lot." to "Change → present perfect: has improved."),
        "Sharing news, describing changes in your town, your work or your skills.",
        "Headline = present perfect. Details with when / where = past simple.")

    private val ppcForm = rule("b1-ppc-form", "Present perfect continuous: form", B1, TENSES,
        "The present perfect continuous is have / has + been + -ing.",
        """
        Positive: I have been waiting. She has been working. (I've been, she's been)
        Negative: I haven't been sleeping well. He hasn't been feeling well.
        Question: Have you been waiting long? What has she been doing?
        Spelling of -ing: make → making, run → running, study → studying, lie → lying.
        """,
        listOf("I've been studying all morning.", "She has been feeling tired.", "Have you been waiting long?", "They haven't been talking to each other."),
        listOf("I have being waiting for an hour." to "have + BEEN + -ing.",
            "She has been work all day." to "been + -ing: working.",
            "How long you have been learning English?" to "Question order: How long have you been learning English?"),
        "Talking about activities that started in the past and are still going on, or just stopped.",
        "have / has + been + verb-ing.")

    private val ppcUse = rule("b1-ppc-use", "Present perfect continuous: how long, and recent activity", B1, TENSES,
        "Use the present perfect continuous for an activity that continues to now (How long?) or that has just stopped and you can see the result.",
        """
        Continuing activity: I've been learning English for two years. It has been raining since morning.
        Recent activity with a result now: Your eyes are red. Have you been crying? I'm hot because I've been running.
        It focuses on the activity and how long, not on how many or how much.
        With 'how many / how much' use the present perfect simple: I've written three emails (not 'I've been writing three emails').
        """,
        listOf("We've been waiting for the bus for twenty minutes.", "It's been raining all day.", "You look tired. Have you been working late?", "The floor is wet because I've been cleaning."),
        listOf("I'm learning English for two years." to "Continuing from the past to now → I've been learning English for two years.",
            "I've been drinking four cups of tea today." to "How many → simple: I've drunk four cups.",
            "She has been knowing him for years." to "know is a state verb → She has known him."),
        "Explaining why someone looks tired, dirty or happy; saying how long you have been doing an activity.",
        "Activity and how long → been + -ing. How many / how much → simple.")

    private val simpleOrContinuous = rule("b1-pp-simple-vs-continuous", "Present perfect simple or continuous?", B1, TENSES,
        "Both talk about the past up to now. The simple focuses on the result or the number; the continuous focuses on the activity and its length.",
        """
        Result / completed: I've painted the kitchen. (It's finished.)  Activity: I've been painting the kitchen. (Maybe not finished; that's why I'm covered in paint.)
        Number / amount: She's written five reports.  Length: She's been writing reports all day.
        State verbs (know, like, have = own, believe, belong, understand) use the simple: I've known him for years.
        For long, permanent situations both are often fine: I've lived / I've been living here for ten years.
        """,
        listOf("I've read three chapters.", "I've been reading since lunch.", "He's fixed the bike. You can ride it now.", "He's been fixing the bike, so his hands are dirty."),
        listOf("I've been reading this book three times." to "Number of times → simple: I've read this book three times.",
            "I've been having this phone for a year." to "have = own is a state → I've had this phone for a year.",
            "Look! I've been finishing my homework." to "Completed result → simple: I've finished my homework."),
        "Reporting what you've done at work and what you've been busy with.",
        "Finished / how many → simple. How long / still going on / visible signs → continuous.")

    private val stativeMeaning = rule("b1-stative-meaning", "State verbs that change meaning", B1, TENSES,
        "Some verbs are states in one meaning (no -ing) and actions in another meaning (-ing is fine).",
        """
        think: I think it's a good idea (opinion = state). I'm thinking about my holiday (using my mind = action).
        have: I have two cars (own = state). I'm having lunch / a shower / a good time (action).
        see: I see what you mean (understand). I'm seeing the doctor tomorrow (meeting).
        taste / smell: The soup tastes great (state). She's tasting the soup (action: testing it).
        look: You look tired (appearance). I'm looking at the photos (action).
        """,
        listOf("I think you're right.", "I'm thinking of changing my job.", "We're having dinner at the moment.", "This milk smells strange."),
        listOf("I'm thinking that it's a bad idea." to "Opinion → state: I think that it's a bad idea.",
            "She is having three brothers." to "have = own / family → state: She has three brothers.",
            "This coffee is tasting bitter." to "taste = quality → state: This coffee tastes bitter."),
        "Giving opinions, describing food, talking about plans and meetings.",
        "Ask: is it an opinion, a feeling or a quality (state)? Or something you are doing (action)?")

    val rules = listOf(forSince, howLong, recently, news, ppcForm, ppcUse, simpleOrContinuous, stativeMeaning)

    val topics = listOf(
        B1Topic("gr-b1-pp-for-since", 1, forSince, "I've lived here for six years / since 2019", """
            F|I ___ (know) Arjun since we were at school.|have known;'ve known|Still true from the past → have known.
            F|She ___ (work) at the hospital for eight years.|has worked;'s worked|Still true → has + past participle.
            F|We have had this sofa ___ 2016.|since|A starting point → since.
            F|They've been married ___ twenty-five years.|for|A period → for.
            F|He ___ (be) ill since Friday.|has been;'s been|be → has been.
            F|I haven't seen my cousin ___ the wedding.|since|A starting event → since.
            F|My parents ___ (live) in this flat for a long time.|have lived;'ve lived|Still true → have lived.
            F|She has wanted a dog ___ she was a little girl.|since|since + a past moment.
            F|I ___ (not / eat) anything since breakfast.|haven't eaten;have not eaten|Negative: haven't + past participle.
            F|The shop has been closed ___ two weeks.|for|for + a period.
            X|I am living in Hyderabad since 2020.|I have lived in Hyderabad since 2020.;I've lived in Hyderabad since 2020.;I have been living in Hyderabad since 2020.;I've been living in Hyderabad since 2020.|Started in the past and still true → present perfect.
            X|She has been a nurse since ten years.|She has been a nurse for ten years.|A period → for.
            X|We know each other for a long time.|We have known each other for a long time.;We've known each other for a long time.|Still true → have known.
            X|He has had this job for 2021.|He has had this job since 2021.|A year (starting point) → since.
            X|I didn't see her since last Diwali.|I haven't seen her since last Diwali.;I have not seen her since last Diwali.|Until now → haven't seen.
            X|My grandfather has lived in Shimla for forty years, but he died in 2010.|My grandfather lived in Shimla for forty years, but he died in 2010.|Finished situation → past simple.
            X|They are friends since college.|They have been friends since college.;They've been friends since college.|be → have been.
            M|Choose the correct sentence.|I've had this watch for five years.|I have this watch for five years.|I had this watch since five years.|Still true + a period → have had ... for.
            M|Choose the correct word: 'She's been here ___ 9 o'clock.'|since|for|from|9 o'clock is a starting point → since.
            M|'I've lived in Kochi for three years.' Do I live in Kochi now?|Yes|No|We don't know|Present perfect + for → still true.
            M|'I lived in Kochi for three years.' Do I live in Kochi now?|No|Yes|Yes, since three years|Past simple → finished.
            M|Choose the correct sentence.|He hasn't called me since Monday.|He didn't call me since Monday.|He doesn't call me since Monday.|Until now → present perfect.
            M|Which time phrase goes with 'since'?|last summer|three months|a long time|since + a starting point.
            A|I have known her since we were children.
            A|We've had the same car for ten years.
            A|She hasn't been to the gym since January.
            A|They have lived in this village for a long time.
            T|Use 'for'.|I started working here three years ago. I still work here.|I have worked here for three years.;I've worked here for three years.;I have been working here for three years.;I've been working here for three years.|Still true → present perfect + for.
            T|Use 'since'.|We met in 2012. We are still friends.|We have been friends since 2012.;We've been friends since 2012.|Still true → have been + since.
            T|Use 'since'.|My phone broke on Tuesday. It is still broken.|My phone has been broken since Tuesday.|has been + since.
            T|Change 'for' to 'since'. It is now 2026.|I've had this laptop for four years.|I've had this laptop since 2022.;I have had this laptop since 2022.|2026 − 4 = 2022.
            T|Change 'since' to 'for'. It is now 3 o'clock.|We've been here since 1 o'clock.|We've been here for two hours.;We have been here for two hours.|1 to 3 = two hours.
            C|She moved to Goa in 2019. She still lives there.|She has lived in Goa since 2019.;She's lived in Goa since 2019.;She has been living in Goa since 2019.|Started and still true → has lived since.
            C|I bought this bike two years ago. I still have it.|I have had this bike for two years.;I've had this bike for two years.|have had + for.
            C|He became a manager in March. He is still a manager.|He has been a manager since March.;He's been a manager since March.|has been + since.
            O|Put the introduction in order.|My name is Farah.;I'm an accountant.;I've worked for the same company since 2018.;Before that, I worked in a bank for two years.|Name, job now, how long, then the finished past.
            W|Write three sentences about things in your life that started in the past and are still true. Use for and since.|I've lived in Nagpur since I was born. I've worked as a driver for six years. I've known my best friend for twenty years.|18
            W|Write about a place you lived before and a place you live now. Use the past simple for the first and the present perfect for the second.|I lived in Patna for ten years. I've lived in Delhi since 2020.|12
            F|Nobody has used this room ___ ages.|for|for ages = for a long time.
            X|How are you? I didn't see you for months!|How are you? I haven't seen you for months!;How are you? I have not seen you for months!|Until now → haven't seen.
            M|Choose the correct sentence.|She's been in the army since she was eighteen.|She's in the army since she was eighteen.|She was in the army since she is eighteen.|since + past moment → present perfect.
            T|Use 'since'.|He joined the club in 2023. He is still a member.|He has been a member of the club since 2023.;He's been a member of the club since 2023.;He has been a member since 2023.|has been + since.
            """),
        B1Topic("gr-b1-pp-how-long", 2, howLong, "How long have you lived here? — For three years.", """
            F|How long ___ you known your neighbours?|have|How long + have + you + past participle.
            F|How long ___ your sister had her car?|has|She → has.
            F|How long have they ___ (be) in Canada?|been|be → been.
            F|How long ___ you study in Mysuru? — For two years, then I moved.|did|Finished → past simple: did.
            F|How long has he ___ (work) as a pilot?|worked|has + past participle.
            F|How long have you had that cough? — ___ last week.|Since|A starting point → since.
            F|How long has she lived here? — ___ about six months.|For|A period → for.
            F|How long ___ you been waiting?|have|have + been + -ing.
            X|How long do you work here?|How long have you worked here?;How long have you been working here?|Until now → present perfect.
            X|How long you have lived in Kerala?|How long have you lived in Kerala?|Question order: have + you.
            X|How long is she married?|How long has she been married?|be married until now → has been married.
            X|How long have you lived in Chennai before you came here?|How long did you live in Chennai before you came here?|Finished → past simple.
            X|How long has he got his job?|How long has he had his job?|have (own) → had.
            X|How much time do you know Sunil?|How long have you known Sunil?|Duration until now → How long have you known...?
            M|Choose the correct question.|How long have you been a teacher?|How long are you a teacher?|How long you have been a teacher?|have + you + been.
            M|'How long are you staying in Mumbai?' asks about:|the future|the past until now|a finished time|present continuous → plan.
            M|'How long have you been in Mumbai?' asks about:|the time from your arrival until now|how long you will stay|a past trip|present perfect → until now.
            M|Choose the best answer to 'How long have you had your dog?'|Since last Christmas.|Last Christmas.|In last Christmas.|Since + starting point.
            M|You don't live in Jaipur now. Choose the correct question.|How long did you live in Jaipur?|How long have you lived in Jaipur?|How long do you live in Jaipur?|Finished → past simple.
            M|Choose the correct question.|How long has your father worked in the Gulf?|How long your father has worked in the Gulf?|How long has your father work in the Gulf?|has + subject + past participle.
            A|How long have you lived in this city?
            A|How long has she been a doctor?
            A|How long have they known each other?
            A|How long did you stay in Shimla?
            T|Make a question with 'How long'.|I have worked in IT for seven years.|How long have you worked in IT?;How long have you been working in IT?|How long + have + you + past participle?
            T|Make a question with 'How long'.|My brother has had his bike since 2020.|How long has your brother had his bike?|has + subject + had.
            T|Make a question with 'How long'.|They have been married for thirty years.|How long have they been married?|have + they + been married.
            T|Make a question with 'How long'.|She lived in Dubai for four years. (She lives in India now.)|How long did she live in Dubai?|Finished → past simple.
            T|Answer with 'since'. It's now April.|I have been ill for one month.|I have been ill since March.;I've been ill since March.|April − 1 month = March.
            T|Write the question.|Your friend's guitar lessons started a year ago. They continue now. Ask how long.|How long have you been learning the guitar?;How long have you learned the guitar?;How long have you been taking guitar lessons?|Activity until now → How long have you been...?
            T|Write the question.|Your colleague joined this team and is still in it. Ask how long.|How long have you been in this team?;How long have you worked in this team?;How long have you been working in this team?|How long have you been / worked...?
            T|Write the question.|Your uncle lived in Ooty, but he sold his house there last year. Ask how long.|How long did you live in Ooty?;How long did you have the house in Ooty?|Finished → past simple.
            O|Put the conversation in order.|How long have you lived in Pune?;About eight years.;Really? Where did you live before that?;In Nashik. I grew up there.|Question, answer, follow-up about the finished past, answer.
            W|Write three 'How long...?' questions you could ask a new colleague.|How long have you worked here? How long have you lived in the city? How long have you been learning Hindi?|15
            W|Answer: How long have you lived in your home, and how long have you known your best friend?|I've lived in my flat for four years. I've known my best friend since primary school.|14
            F|How long ___ you had your driving licence?|have|have (own) → have you had.
            X|How long time have you lived here?|How long have you lived here?|No 'time' after How long.
            M|Choose the correct answer to 'How long have you been in the queue?'|For about twenty minutes.|Twenty minutes ago.|In twenty minutes.|for + a period.
            A|How long have you had your licence?
            T|Make a question with 'How long'.|Kiran has been a member of the choir since 2021.|How long has Kiran been a member of the choir?|has + Kiran + been.
            """),
        B1Topic("gr-b1-pp-recently", 3, recently, "recently, lately, so far, this week, today", """
            F|I ___ (not / sleep) well lately.|haven't slept;have not slept|lately → present perfect.
            F|We ___ (sell) 300 tickets so far.|have sold;'ve sold|so far → present perfect.
            F|She ___ (call) me three times this morning. (It's still morning.)|has called;'s called|Period not finished → present perfect.
            F|He ___ (call) me three times yesterday.|called|yesterday → past simple.
            F|___ you seen any good films recently?|Have|recently → present perfect question.
            F|I ___ (drink) four cups of tea today. That's too many!|have drunk;'ve drunk|today, still open → present perfect.
            F|We ___ (have) a lot of rain this month.|have had;'ve had|this month → present perfect.
            F|They ___ (visit) us last weekend.|visited|last weekend → past simple.
            F|Prices haven't changed much ___ far this year.|so|so far.
            F|She ___ (be) very quiet lately. Is she OK?|has been;'s been|lately → has been.
            X|I've met him last week.|I met him last week.|last week → past simple.
            X|We received ten emails so far today.|We have received ten emails so far today.;We've received ten emails so far today.|so far → present perfect.
            X|Did you hear from Neha lately?|Have you heard from Neha lately?|lately → present perfect.
            X|This year I have been to Kerala in May.|This year I went to Kerala in May.|in May is a finished time → past simple.
            X|I didn't see him this week.|I haven't seen him this week.;I have not seen him this week.|this week is not over → present perfect.
            X|So far, we visit three temples.|So far, we have visited three temples.;So far, we've visited three temples.|so far → have visited.
            M|It's 11 a.m. Choose the correct sentence.|I've had two meetings this morning.|I had two meetings this morning.|I'm having two meetings this morning already.|Morning not over → present perfect.
            M|It's 6 p.m. Choose the correct sentence.|I had two meetings this morning.|I've had two meetings this morning.|I have two meetings this morning.|Morning finished → past simple.
            M|Choose the correct sentence.|Have you been to the cinema recently?|Did you go to the cinema recently ago?|Are you going to the cinema recently?|recently → present perfect.
            M|Which time phrase goes with the past simple?|two days ago|so far|lately|ago → finished time.
            M|Choose the correct sentence.|He's been late three times this week.|He was late three times this week until now.|He is late three times this week.|this week + until now → present perfect.
            A|I haven't seen her lately.
            A|We've done a lot of work so far.
            A|Have you read any good books recently?
            A|She has been to the bank twice today.
            T|Use 'so far'.|We have five orders. The day isn't finished.|We have had five orders so far.;We've had five orders so far.;So far we have had five orders.;So far we've had five orders.|so far → present perfect.
            T|Change 'yesterday' to 'today'.|I walked ten kilometres yesterday.|I have walked ten kilometres today.;I've walked ten kilometres today.|today (not finished) → present perfect.
            T|Change 'this week' to 'last week'.|She has worked late every day this week.|She worked late every day last week.|last week → past simple.
            T|Make a question with 'lately'.|You are busy.|Have you been busy lately?|lately → Have you been...?
            T|Make it negative.|I've heard from him recently.|I haven't heard from him recently.;I have not heard from him recently.|haven't + past participle.
            C|I wrote one report on Monday. I wrote another on Tuesday. It's Wednesday now.|I have written two reports this week.;I've written two reports this week.;I've written two reports so far this week.|Total until now → present perfect.
            X|This year I've bought a new phone in March.|This year I bought a new phone in March.;I bought a new phone in March this year.|in March is a finished time → past simple, even inside 'this year'.
            T|Write the question.|Ask your friend about good films in the last few weeks. Use 'recently'.|Have you seen any good films recently?;Have you seen any good films lately?|recently / lately → present perfect.
            O|Put the message in order.|Hi Raj, how are you?;I've been really busy lately.;I've started a new course this month.;Let's meet next week!|Greeting, general news, specific news, plan.
            W|Write three sentences about your week so far (the week isn't over).|I've been to the gym twice this week. I've finished two big tasks at work. I haven't called my parents yet.|18
            W|Write two questions to ask a friend you haven't seen for a while, with 'recently' and 'lately'.|Have you travelled anywhere recently? What have you been doing lately?|10
            F|I've had three cups of coffee ___ far today.|so|so far.
            X|Lately I didn't have much free time.|Lately I haven't had much free time.;Lately I have not had much free time.|lately → present perfect.
            M|Choose the correct sentence.|It's been a busy year so far.|It was a busy year so far.|It is a busy year so far since.|so far → present perfect.
            A|I haven't had much free time this month.
            """),
        B1Topic("gr-b1-pp-news", 4, news, "Prices have gone up. A new metro line has opened.", """
            F|The price of tomatoes ___ (go) up again.|has gone;'s gone|A change with a result now → has gone up.
            F|A new hospital ___ (open) in our area. It opened on Monday.|has opened;'s opened|News headline → present perfect.
            F|A new hospital has opened in our area. It ___ (open) on Monday.|opened|Detail with a time → past simple.
            F|My English ___ (improve) a lot since I started this course.|has improved;'s improved|Change → present perfect.
            F|The police ___ (find) the missing boy. He is safe.|have found;'ve found|News → present perfect.
            F|The number of cars in the city ___ (increase) a lot.|has increased;'s increased|Change → present perfect.
            F|Our village ___ (change) completely. It has a big market now.|has changed;'s changed|Change with a result → present perfect.
            F|India ___ (win) the match! They won by six wickets.|has won;'s won|Headline → present perfect.
            F|India has won the match! They ___ (win) by six wickets.|won|Details → past simple.
            F|The weather ___ (get) much colder. Wear a jacket.|has got;'s got;has gotten|get colder → has got colder.
            X|Prices went up, and now everything is expensive.|Prices have gone up, and now everything is expensive.|Result now → present perfect.
            X|The new mall has opened two days ago.|The new mall opened two days ago.|ago → past simple.
            X|My cooking is improved a lot.|My cooking has improved a lot.|Change → has improved.
            X|The bus fare has go up.|The bus fare has gone up.|Past participle: gone.
            X|Look, the rain stopped! We can go out.|Look, the rain has stopped! We can go out.|News with a result now → has stopped.
            X|The government has announced the plan yesterday.|The government announced the plan yesterday.|yesterday → past simple.
            M|Choose the best headline.|Heavy rain has closed schools in Chennai.|Heavy rain closes schools in Chennai yesterday.|Heavy rain is closing schools in Chennai last week.|News headline → present perfect.
            M|Choose the correct pair.|The company has hired 50 people. It hired them in June.|The company hired 50 people. It has hired them in June.|The company has hired 50 people. It has hired them in June.|Headline: present perfect. Detail with a time: past simple.
            M|'The town has grown a lot.' This means:|It is bigger now than before.|It was bigger before.|It will be bigger.|Change with a result now.
            M|Choose the correct sentence.|The cost of living has risen this year.|The cost of living has rose this year.|The cost of living is risen this year.|rise → risen.
            M|Choose the correct sentence.|Someone has stolen my bike!|Someone stole my bike since this morning!|Someone has stole my bike!|steal → stolen.
            A|The price of petrol has gone down.
            A|Our team has won the final.
            A|The town has changed a lot.
            A|Scientists have found a new kind of frog.
            T|Give it as news (present perfect).|The museum closed. It is still closed.|The museum has closed.|News with a result now → has closed.
            T|Add a detail in the past simple: 'last Friday'.|The new bridge has opened.|It opened last Friday.;The new bridge opened last Friday.|Detail with a time → past simple.
            T|Use 'go up'.|Last year the rent was 10,000. Now it's 12,000.|The rent has gone up.;The rent has gone up by 2,000.|Change → has gone up.
            T|Use 'improve'.|My typing was slow. Now it's fast.|My typing has improved.|Change → has improved.
            T|Use 'fall'.|There were 40 students. Now there are 30.|The number of students has fallen.;The number of students has fallen by ten.|fall → fallen.
            T|Give the news, then the detail with 'on Saturday'.|The cinema / reopen|The cinema has reopened. It reopened on Saturday.;The cinema has reopened. It opened again on Saturday.|Headline: present perfect. Detail: past simple.
            C|There were few trees in our street. Now there are many.|The number of trees in our street has increased.;Our street has got more trees.;The number of trees has gone up.|Change → present perfect.
            T|Tell your friend the news.|Your phone is lost. You can't find it.|I've lost my phone.;I have lost my phone.|Result now → present perfect.
            O|Put the news report in order.|A new metro line has opened in Patna.;It opened on Monday morning.;The minister travelled on the first train.;Thousands of people used it on the first day.|Headline (present perfect), then details (past simple).
            W|Write three sentences about how your town or city has changed in the last ten years.|My town has grown a lot. A big hospital has opened. The traffic has got worse.|15
            W|Give one piece of good news (present perfect) and add two details (past simple).|My sister has passed her driving test! She took it on Friday. She didn't make any mistakes.|16
            F|Unemployment ___ (fall) for the third month in a row.|has fallen;'s fallen|Change → has fallen.
            X|The city has become more crowded since five years.|The city has become more crowded in the last five years.;The city has become more crowded over the last five years.|since + starting point; for a period use in / over the last five years.
            M|Choose the best sentence for a message to your family.|I've got the job!|I get the job.|I am getting the job!|News → present perfect.
            A|The cost of food has risen this year.
            """),
        B1Topic("gr-b1-ppc-form", 5, ppcForm, "have / has + been + -ing", """
            F|I ___ (wait) here for forty minutes.|have been waiting;'ve been waiting|have + been + -ing.
            F|She ___ (study) since six o'clock.|has been studying;'s been studying|has + been + -ing.
            F|It ___ (rain) all afternoon.|has been raining;'s been raining|it → has been + -ing.
            F|We ___ (not / sleep) well because of the noise.|haven't been sleeping;have not been sleeping|Negative: haven't been + -ing.
            F|What ___ you been doing all day?|have|What + have + you + been + -ing?
            F|He has been ___ (run). He's out of breath.|running|run → running.
            F|They've been ___ (lie) on the beach all morning.|lying|lie → lying.
            F|Has she ___ (work) late again?|been working|Has + she + been + -ing?
            F|How long have you been ___ (drive)?|driving|drive → driving.
            F|My neighbours ___ (argue) all evening.|have been arguing;'ve been arguing|have been + -ing.
            X|I have being waiting for you.|I have been waiting for you.;I've been waiting for you.|have + BEEN + -ing.
            X|She has been cook since morning.|She has been cooking since morning.;She's been cooking since morning.|been + -ing.
            X|They have been swiming for an hour.|They have been swimming for an hour.;They've been swimming for an hour.|swim → swimming.
            X|How long you have been learning Tamil?|How long have you been learning Tamil?|Question order.
            X|He hasn't been feel well.|He hasn't been feeling well.;He has not been feeling well.|been + -ing.
            X|Have you be waiting long?|Have you been waiting long?|have + been.
            M|Choose the correct form.|She has been working.|She has been work.|She is been working.|has + been + -ing.
            M|Choose the correct question.|What have you been doing?|What you have been doing?|What have you been do?|Wh- + have + you + been + -ing?
            M|Choose the correct negative.|I haven't been feeling well.|I haven't feeling well.|I not have been feeling well.|haven't + been + -ing.
            M|Choose the correct spelling.|studying|studing|studieing|study → studying (keep y).
            M|Choose the correct sentence.|It's been snowing since Monday.|It's snowing since Monday.|It's been snow since Monday.|has been + -ing + since.
            A|I have been learning English for two years.
            A|What has she been doing all morning?
            A|They haven't been talking to each other.
            A|It has been raining since lunch.
            T|Change to the present perfect continuous.|I wait for the bus.|I have been waiting for the bus.;I've been waiting for the bus.|have + been + -ing.
            T|Change to the present perfect continuous.|She plays the piano.|She has been playing the piano.;She's been playing the piano.|has + been + -ing.
            T|Make it negative.|We have been eating well.|We haven't been eating well.;We have not been eating well.|haven't + been + -ing.
            T|Make a question.|He has been working hard.|Has he been working hard?|Has + he + been + -ing?
            T|Make a question with 'How long'.|They have been travelling for a month.|How long have they been travelling?|How long + have + they + been + -ing?
            C|I started cooking at five. I'm still cooking.|I have been cooking since five.;I've been cooking since five.;I have been cooking since five o'clock.|Still going on → have been + -ing + since.
            C|She began learning Japanese a year ago. She's still learning it.|She has been learning Japanese for a year.;She's been learning Japanese for a year.|has been + -ing + for.
            C|It started raining at noon. It's still raining.|It has been raining since noon.;It's been raining since noon.|has been raining + since.
            O|Put the conversation in order.|You look exhausted!;I've been working since six this morning.;Have you had a break?;No, I haven't stopped all day.|Comment, reason, question, answer.
            W|Write three sentences about activities you have been doing recently. Use have been + -ing.|I've been reading a lot lately. I've been going to bed early. I've been practising the guitar.|15
            W|Write a question and an answer about how long someone has been doing something.|How long have you been learning to drive? I've been learning for two months.|14
            F|We ___ (try) to call you all day!|have been trying;'ve been trying|have been + -ing.
            X|She has been make jewellery since she was young.|She has been making jewellery since she was young.;She's been making jewellery since she was young.|been + -ing.
            M|Choose the correct short answer to 'Have you been waiting long?'|No, I haven't.|No, I haven't been.|No, I didn't.|Short answer: No, I haven't.
            A|Have you been sleeping well?
            """),
        B1Topic("gr-b1-ppc-use", 6, ppcUse, "I've been waiting for an hour. You look tired — have you been working?", """
            F|Your hands are dirty. ___ you been working in the garden?|Have|Visible result → Have you been + -ing?
            F|We ___ (wait) for the doctor for over an hour.|have been waiting;'ve been waiting|How long → present perfect continuous.
            F|I'm sorry I'm so hot. I ___ (run).|have been running;'ve been running|Result now → have been running.
            F|The ground is wet. It ___ (rain).|has been raining;'s been raining|Visible result → has been raining.
            F|She ___ (learn) Spanish for three years.|has been learning;'s been learning|Activity + how long.
            F|I've ___ (write) emails all morning.|been writing|Activity → been writing.
            F|I've ___ (write) twelve emails this morning.|written|How many → simple: written.
            F|Why are your eyes red? Have you been ___ (cry)?|crying|Visible result → been crying.
            F|They've ___ (know) each other since school.|known|know is a state → simple.
            F|He ___ (play) video games since lunch. He should stop.|has been playing;'s been playing|Activity + since.
            X|I'm learning English for two years.|I've been learning English for two years.;I have been learning English for two years.|From the past to now → been + -ing.
            X|I've been drinking three coffees today.|I've drunk three coffees today.;I have drunk three coffees today.|How many → simple.
            X|She has been knowing him for years.|She has known him for years.;She's known him for years.|know is a state verb.
            X|We are waiting here since nine o'clock.|We have been waiting here since nine o'clock.;We've been waiting here since nine o'clock.|since → present perfect continuous.
            X|You're out of breath. Did you run?|You're out of breath. Have you been running?|Result now → present perfect continuous.
            X|I've been owning this flat for five years.|I've owned this flat for five years.;I have owned this flat for five years.|own is a state verb.
            M|Your friend is covered in paint. You ask:|Have you been painting?|Did you paint since?|Are you painting already?|Visible result → been + -ing.
            M|Choose the correct sentence.|I've been studying all day.|I've been studying four chapters.|I've been studied all day.|How long → continuous; how many → simple.
            M|Choose the correct sentence.|He's visited Agra three times.|He's been visiting Agra three times.|He's visiting Agra three times so far.|Number of times → simple.
            M|'It has been raining.' Which is most likely true?|The streets are wet.|It will rain tomorrow.|It never rains here.|Recent activity → visible result.
            M|Choose the correct sentence.|They've been arguing for hours.|They're arguing for hours.|They argue for hours since.|for hours until now → continuous.
            A|I've been waiting for you since six.
            A|Have you been crying?
            A|We have been working on this project for months.
            A|She's been feeling unwell lately.
            T|Explain the result. Use the present perfect continuous.|My back hurts. (I / carry boxes)|I've been carrying boxes.;I have been carrying boxes.|Result now → been + -ing.
            T|Explain the result. Use the present perfect continuous.|The kitchen smells of spices. (Mum / cook)|Mum has been cooking.;Mum's been cooking.|has been cooking.
            T|Ask about the result.|Your friend looks very tired. (you / sleep / badly?)|Have you been sleeping badly?|Have you been + -ing?
            T|Change to 'How many' with the simple.|I've been making phone calls all morning. (15 calls)|I've made 15 phone calls this morning.;I have made 15 phone calls this morning.;I've made fifteen phone calls this morning.|How many → simple.
            T|Use 'for'.|He started playing tennis five years ago. He still plays.|He has been playing tennis for five years.;He's been playing tennis for five years.|been + -ing + for.
            C|I started reading at 8. Now it's 11 and I'm still reading.|I have been reading for three hours.;I've been reading for three hours.;I have been reading since 8.;I've been reading since 8.|been reading + for / since.
            C|She's wet. She was in the pool until a minute ago.|She's been swimming.;She has been swimming.|Recent activity with a result → has been swimming.
            C|He is learning to cook. He started in January.|He has been learning to cook since January.;He's been learning to cook since January.|been + -ing + since.
            O|Put the story in order.|Ravi came home covered in mud.;'What have you been doing?' asked his mother.;'I've been playing football in the rain,' he said.;'Go and have a shower!' she said.|Result, question, explanation, reaction.
            W|Look at three people: one is tired, one is dirty, one is happy. Write a sentence for each with the present perfect continuous.|She's tired because she's been working all night. He's dirty because he's been fixing the car. They're happy because they've been dancing.|20
            W|Write about something you have been doing for a long time, and how many times or how much you have done it.|I've been running for two years. I've run three half marathons.|10
            F|We've been ___ (save) money for a new car since January.|saving|been + -ing.
            X|How long have you been having your car?|How long have you had your car?|have = own → simple.
            M|Choose the correct sentence.|The baby has been crying since midnight.|The baby cries since midnight.|The baby has cried since midnight for hours.|since + continuing activity → continuous.
            A|My legs hurt because I've been walking all day.
            """),
        B1Topic("gr-b1-pp-simple-vs-continuous", 7, simpleOrContinuous, "I've painted the room / I've been painting the room", """
            F|I ___ (read) your report. It's very good.|have read;'ve read|Finished → simple.
            F|I ___ (read) your report, but I haven't finished it yet.|have been reading;'ve been reading|Not finished → continuous.
            F|She ___ (write) three chapters of her book.|has written;'s written|How many → simple.
            F|She ___ (write) her book for two years.|has been writing;'s been writing|How long → continuous.
            F|He ___ (have) the same phone since 2019.|has had;'s had|have = own (state) → simple.
            F|We ___ (paint) the kitchen. That's why we're covered in paint.|have been painting;'ve been painting|Visible signs of the activity → continuous.
            F|We ___ (paint) the kitchen. Come and see it!|have painted;'ve painted|Finished result → simple.
            F|How many cups of tea ___ you had today?|have|How many → simple.
            F|How long have you ___ (wait)?|been waiting|How long → continuous.
            F|I ___ (believe) in hard work all my life.|have believed;'ve believed|believe is a state → simple.
            X|I've been reading this book three times.|I've read this book three times.;I have read this book three times.|Number of times → simple.
            X|Look! I've been finishing my homework.|Look! I've finished my homework.;Look! I have finished my homework.|Completed → simple.
            X|I've been having this bag for years.|I've had this bag for years.;I have had this bag for years.|have = own → simple.
            X|She's tired because she's worked all day without a break.|She's tired because she's been working all day without a break.;She is tired because she has been working all day without a break.|All day, visible result → continuous.
            X|They've been understanding the problem now.|They've understood the problem now.;They have understood the problem now.|understand is a state → simple.
            X|How many kilometres have you been running today?|How many kilometres have you run today?|How many → simple.
            M|Choose the sentence that means the job is finished.|I've fixed the tap.|I've been fixing the tap.|I'm fixing the tap.|Simple → completed.
            M|Choose the correct sentence.|She's been crying all morning.|She's cried all morning long since.|She's been cried all morning.|How long → been + -ing.
            M|Choose the correct sentence.|We've known them for ages.|We've been knowing them for ages.|We're knowing them for ages.|know → simple.
            M|Choose the correct sentence.|I've sent ten messages today.|I've been sending ten messages today.|I'm sending ten messages today so far.|How many → simple.
            M|'I've been cleaning the house.' What is most likely?|I'm tired and maybe not finished.|The house was never dirty.|I cleaned it last year.|Continuous → the activity, maybe not finished.
            A|I've finished all my exercises.
            A|I've been doing exercises all evening.
            A|She has lost her keys again.
            A|He's been looking for his keys for an hour.
            T|Change to focus on how many.|I've been taking photos all day. (200 photos)|I've taken 200 photos today.;I have taken 200 photos today.;I've taken 200 photos.|How many → simple.
            T|Change to focus on how long.|I've cooked dinner. (since five o'clock)|I've been cooking since five o'clock.;I have been cooking since five o'clock.;I've been cooking dinner since five o'clock.|How long → continuous.
            T|Correct the verb if it's a state verb.|I've been liking this song since I first heard it.|I've liked this song since I first heard it.;I have liked this song since I first heard it.|like → simple.
            T|Say that the work is finished.|I've been repairing the fan.|I've repaired the fan.;I have repaired the fan.|Simple → result.
            T|Say what you've been doing (activity, not result).|Your clothes are dusty. (I / clean the garage)|I've been cleaning the garage.;I have been cleaning the garage.|Continuous → visible signs.
            C|She started writing emails at 9. She has sent eight so far.|She has been writing emails since 9 and she has sent eight so far.;She's been writing emails since 9 and has sent eight so far.;She has been writing emails since 9. She has sent eight so far.|Continuous for how long, simple for how many.
            C|I started learning chess in June. I have played 30 games.|I have been learning chess since June and I have played 30 games.;I've been learning chess since June and I've played 30 games.|Activity → continuous; number → simple.
            C|He was painting the fence. Now it's finished.|He has painted the fence.;He's painted the fence.|Finished → simple.
            O|Put the message in order.|Sorry I didn't reply.;I've been working on a big project all week.;I've finally finished it today.;Shall we meet on Sunday?|Apology, reason (continuous), result (simple), suggestion.
            W|Write two sentences about the same activity: one about how long (continuous) and one about the result (simple).|I've been cleaning my room all afternoon. I've thrown away three bags of old clothes.|15
            W|Write about a hobby: how long you've been doing it and what you have achieved.|I've been playing chess for three years. I've won two small tournaments.|12
            F|I ___ (lose) my wallet. Have you seen it?|have lost;'ve lost|Result → simple.
            X|They've been building ten houses this year.|They've built ten houses this year.;They have built ten houses this year.|How many → simple.
            M|Your friend asks why you are so tired. You answer:|I've been studying for my exams.|I've studied three exams.|I studied tomorrow.|Reason for tiredness → activity (continuous).
            A|How many pages have you written?
            """),
        B1Topic("gr-b1-stative-meaning", 8, stativeMeaning, "I think so / I'm thinking about it; I have a car / I'm having lunch", """
            F|I ___ (think) this restaurant is too expensive.|think|Opinion → state, no -ing.
            F|Quiet, please. I ___ (think) about the problem.|am thinking;'m thinking|Using your mind → -ing is fine.
            F|She ___ (have) two brothers and a sister.|has|Family / own → state.
            F|We ___ (have) a party on Saturday. Can you come?|are having;'re having|have = hold an event → action.
            F|This curry ___ (taste) delicious!|tastes|Quality → state.
            F|The cook ___ (taste) the sauce to check the salt.|is tasting;'s tasting|taste = test → action.
            F|I ___ (see) what you mean.|see|see = understand → state.
            F|I ___ (see) the dentist at four o'clock.|am seeing;'m seeing|see = meet → arrangement.
            F|You ___ (look) tired. Are you OK?|look|Appearance → state.
            F|What ___ you looking at?|are|look at = action.
            X|I'm thinking that you're right.|I think that you're right.;I think you're right.;I think that you are right.|Opinion → I think.
            X|My uncle is having a big house in Ooty.|My uncle has a big house in Ooty.;My uncle has got a big house in Ooty.|have = own → state.
            X|This soup is smelling wonderful.|This soup smells wonderful.|Quality → state.
            X|Do you have a good time at the party now?|Are you having a good time at the party?|have a good time = action now.
            X|I'm not understanding this word.|I don't understand this word.;I do not understand this word.|understand → state.
            X|She is seeming tired today.|She seems tired today.|seem → state.
            M|Choose the correct sentence.|I'm thinking of moving to Bengaluru.|I think of moving to Bengaluru right now.|I'm think of moving to Bengaluru.|think of / about = considering → -ing.
            M|Choose the correct sentence.|What do you think of my new haircut?|What are you thinking of my new haircut?|What you think of my new haircut?|Asking for an opinion → do you think.
            M|Choose the correct sentence.|We're having lunch now. Can I call you back?|We have lunch now. Can I call you back?|We are have lunch now.|have lunch = action happening now.
            M|Choose the correct sentence.|This bag weighs ten kilos.|This bag is weighing ten kilos.|This bag weigh ten kilos.|weigh = how heavy → state.
            M|Which sentence is about a meeting, not understanding?|I'm seeing my manager at three.|I see your point.|I see what you mean.|be seeing = meeting.
            A|I think it's going to rain.
            A|We're having a great time here.
            A|What are you thinking about?
            A|This fabric feels really soft.
            T|Change to an opinion (state).|I'm thinking about the plan. (It's good.)|I think the plan is good.;I think that the plan is good.|Opinion → I think.
            T|Use 'have' as an action.|We eat dinner now.|We're having dinner now.;We are having dinner now.|have dinner = action → -ing.
            T|Use 'have' as possession.|My uncle owns two shops.|My uncle has two shops.;My uncle has got two shops.|own → has.
            T|Use 'taste' as a state.|I'm testing the tea. It is very sweet.|The tea tastes very sweet.|Quality → tastes.
            T|Use 'look' for appearance.|Maya seems happy today.|Maya looks happy today.|look + adjective = appearance.
            C|I'm considering a new job. I haven't decided.|I'm thinking about a new job.;I am thinking about a new job.;I'm thinking of getting a new job.|Considering → thinking about / of.
            C|In my opinion the film is boring. I don't like it.|I think the film is boring.;I think that the film is boring.|Opinion → I think.
            C|My son is in the bathroom. He is in the shower right now.|My son is having a shower.;My son's having a shower.|have a shower → action.
            O|Put the phone call in order.|Hi, are you busy?;We're having dinner right now.;Oh, sorry! I think I'll call you later.;Yes, call me in an hour.|Question, action now, opinion / decision, reply.
            W|Write two sentences with 'think': one opinion and one about something you are considering.|I think online classes are useful. I'm thinking of joining a yoga class.|12
            W|Write two sentences with 'have': one about something you own and one about an activity.|I have a scooter. I'm having a lazy Sunday today.|10
            F|I ___ (not / believe) that story. It sounds false.|don't believe;do not believe|believe → state.
            X|This dress is fitting you perfectly.|This dress fits you perfectly.|fit = right size → state.
            M|Choose the correct sentence.|The chef is smelling the fish to check it.|The fish is smelling bad.|The chef smell the fish to check it.|smell = action (checking) → -ing is fine; quality (The fish smells bad) → no -ing.
            A|I don't understand what she means.
            """),
    )
}
