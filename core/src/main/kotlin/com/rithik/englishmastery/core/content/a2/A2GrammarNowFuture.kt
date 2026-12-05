package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 grammar, phase 1b: the present continuous in depth, the future, the first conditional. */
internal object A2GrammarNowFuture {

    private val pcForm = rule("pc-form", "Present continuous: form and spelling", A2, TENSES,
        "Use am/is/are + verb-ing for actions happening now or around now.",
        "I am working. She is reading. They are playing. Spelling: write → writing (drop e), sit → sitting (double), lie → lying. Short forms: I'm, she's, we're.",
        listOf("I'm working from home today.", "She is writing an email.", "They are sitting in the garden.", "Look! It's raining."),
        listOf("She writeing a letter." to "Drop the e: writing; add is: She is writing.", "I am siting." to "Double the t: sitting.", "They playing now." to "Add are: They are playing."),
        "Describing what is happening now: on the phone, in messages, describing photos.",
        "be + -ing. Both parts are needed.")

    private val pcNegQ = rule("pc-neg-q", "Present continuous: negatives and questions", A2, QUESTIONS_NEGATIVES,
        "Negatives use not after am/is/are. Questions put am/is/are first.",
        "I'm not listening. He isn't working. We aren't going. Questions: Are you working? Is she coming? What are you doing? Short answers: Yes, I am. No, she isn't.",
        listOf("I'm not watching TV.", "Is your brother working today?", "What are you cooking?", "No, they aren't."),
        listOf("I not watching TV." to "Add am: I'm not watching.", "You are working now?" to "Question: Are you working now?", "What you are doing?" to "What are you doing?"),
        "Phone calls and messages: 'What are you doing?' 'Are you coming?'",
        "Questions: am/is/are before the subject.")

    private val pcVsSimple = rule("pc-vs-simple", "Present continuous or present simple?", A2, TENSES,
        "Present simple = habits and facts. Present continuous = now or temporary.",
        "I usually walk to work (habit), but today I'm taking the bus (now). Present simple time words: always, usually, every day. Present continuous: now, at the moment, today, this week.",
        listOf("I work in a bank, but this week I'm working from home.", "She usually drinks tea, but today she's drinking coffee.", "Water boils at 100 degrees.", "Listen! The baby is crying."),
        listOf("I am going to the gym every day." to "Habit → I go to the gym every day.", "Look! It rains." to "Now → It's raining.", "Usually I'm getting up at six." to "Habit → I usually get up at six."),
        "Talking about routines and what is different today.",
        "every day → simple. now / this week → continuous.")

    private val pcFuture = rule("pc-future", "Present continuous for future arrangements", A2, TENSES,
        "We also use the present continuous for future plans that are fixed: we know the time or place.",
        "I'm meeting Ravi at six. We're flying to Delhi on Friday. Add a future time word so it's clear: tomorrow, tonight, next week, on Saturday.",
        listOf("I'm meeting my manager tomorrow.", "We're having a party on Saturday.", "She's flying to Dubai next week.", "What are you doing tonight?"),
        listOf("I meet my friends tonight." to "Fixed plan → I'm meeting my friends tonight.", "What do you do tomorrow?" to "Plans → What are you doing tomorrow?"),
        "Talking about appointments, meetings and travel that are already arranged.",
        "Arrangement with a time → am/is/are + -ing.")

    private val goingToPlans = rule("going-to-plans", "going to: plans and intentions", A2, TENSES,
        "Use 'going to' for things you have already decided to do.",
        "am/is/are + going to + base verb: I'm going to learn French. Negative: I'm not going to... Question: Are you going to...? What are you going to do?",
        listOf("I'm going to buy a new phone.", "She's going to study medicine.", "We aren't going to stay long.", "What are you going to do this weekend?"),
        listOf("I going to buy a car." to "Add am: I'm going to buy.", "She is going to buys a bike." to "going to + base verb: buy.", "I'm going to studying." to "going to + base verb: study."),
        "Talking about plans, goals and New Year resolutions.",
        "be + going to + base verb = a decision made before.")

    private val goingToPredict = rule("going-to-predict", "going to: predictions from what you see", A2, TENSES,
        "Use 'going to' when something you can see now tells you what will happen.",
        "Look at those clouds! It's going to rain. Be careful — you're going to fall! The bus is very late — we're going to miss the train.",
        listOf("Look at the sky. It's going to rain.", "Careful! You're going to drop it.", "She's going to have a baby.", "We're going to be late."),
        listOf("Look at the clouds! It rains." to "Prediction from evidence → It's going to rain.", "Careful, you fall!" to "You're going to fall!"),
        "Warnings and predictions based on what is happening now.",
        "I can see it → going to.")

    private val willDecide = rule("will-decide", "will: quick decisions, offers and promises", A2, TENSES,
        "Use 'will' for decisions you make at the moment of speaking, for offers and for promises.",
        "will + base verb (I'll, she'll). Decisions now: 'The phone's ringing.' — 'I'll get it.' Offers: I'll help you. Promises: I'll call you tonight. Negative: won't.",
        listOf("I'm cold. I'll close the window.", "Don't worry, I'll help you.", "I'll call you when I arrive.", "I won't tell anyone."),
        listOf("I will to help you." to "No 'to': I'll help you.", "I'll calling you later." to "will + base verb: I'll call.", "The phone's ringing. I'm going to answer it." to "A decision right now → I'll answer it."),
        "Helping people, making promises and deciding things in conversation.",
        "Decided right now → will.")

    private val willVsGoing = rule("will-vs-going", "will or going to?", A2, TENSES,
        "Both talk about the future. Choose by when you decided and how sure you are.",
        "Decided before → going to (I'm going to visit Goa — I booked it). Deciding now → will (OK, I'll come with you). Opinions about the future → will (I think it will be sunny). Evidence now → going to (Look, it's going to rain).",
        listOf("We're going to move house next month.", "I think India will win.", "Wait, I'll carry that for you.", "Look out! That glass is going to fall."),
        listOf("I think it is going to be a good film, maybe." to "Opinion → I think it will be a good film.", "I'll buy a car tomorrow; I saved for a year." to "Planned → I'm going to buy a car tomorrow."),
        "Choosing the natural future form in conversation.",
        "Plan → going to. Instant decision or opinion → will.")

    private val firstCond = rule("first-conditional-a2", "First conditional: if + present, will", A2, CONDITIONALS,
        "Use the first conditional for real possibilities in the future.",
        "If + present simple, will + base verb: If it rains, we'll stay at home. The if-part can come second: We'll stay at home if it rains (no comma). Never use 'will' in the if-part.",
        listOf("If you study, you'll pass.", "If it rains, we'll take a taxi.", "I'll call you if I'm late.", "If she doesn't hurry, she'll miss the bus."),
        listOf("If it will rain, we'll stay home." to "No will after if: If it rains...", "If you will come, I'll be happy." to "If you come, I'll be happy.", "If you study, you pass the exam next week." to "Future result → you'll pass."),
        "Plans, warnings, promises and advice about the future.",
        "if + PRESENT, WILL + base verb.")

    private val timeClauses = rule("future-time-clauses", "when, before, after, as soon as + present", A2, CLAUSES,
        "After when, before, after, until and as soon as, use the present simple for the future.",
        "I'll call you when I arrive (not 'when I will arrive'). Wash your hands before you eat. We'll wait until the rain stops. As soon as I finish, I'll text you.",
        listOf("I'll call you when I get home.", "We'll leave after we have lunch.", "Wait here until I come back.", "As soon as she arrives, we'll start."),
        listOf("I'll call you when I will arrive." to "After when → present: when I arrive.", "We'll wait until the rain will stop." to "until the rain stops."),
        "Arranging when things will happen: travel, meetings, messages.",
        "when / before / after / until / as soon as + PRESENT.")

    val rules = listOf(pcForm, pcNegQ, pcVsSimple, pcFuture, goingToPlans, goingToPredict, willDecide, willVsGoing, firstCond, timeClauses)

    val topics = listOf(
        A2Topic("gr-a2-pc-form", 31, pcForm, "am/is/are + -ing and the spelling rules", """
            F|Be quiet! The baby ___ (sleep).|is sleeping|It → is + -ing.
            F|I ___ (write) an email to my boss.|am writing;'m writing|Drop the e: writing.
            F|They ___ (sit) in the garden.|are sitting|Double the t: sitting.
            F|We ___ (wait) for the bus.|are waiting|We → are + -ing.
            F|She ___ (make) dinner right now.|is making|Drop the e: making.
            F|Look! The children ___ (swim) in the lake.|are swimming|Double the m: swimming.
            F|My phone ___ (charge) at the moment.|is charging|It → is + -ing.
            F|The man ___ (lie) on the grass.|is lying|lie → lying.
            F|I ___ (study) for my exam this week.|am studying;'m studying|Keep the y: studying.
            F|He ___ (run) in the park.|is running|Double the n: running.
            X|She is writeing a letter.|She is writing a letter.|Drop the e.
            X|I am siting next to the window.|I am sitting next to the window.;I'm sitting next to the window.|Double the t.
            X|They playing cricket.|They are playing cricket.;They're playing cricket.|Add are.
            X|He is cook dinner.|He is cooking dinner.;He's cooking dinner.|be + -ing.
            X|We is waiting for you.|We are waiting for you.;We're waiting for you.|We → are.
            X|The dog is runing.|The dog is running.|Double the n.
            X|I'm studing English.|I'm studying English.;I am studying English.|Keep the y: studying.
            M|Choose the correct spelling.|swimming|swiming|swimeing|Double the m.
            M|Choose the correct spelling.|coming|comeing|comming|Drop the e.
            M|Choose the correct spelling.|playing|plaing|playying|Just add -ing.
            M|Choose the correct sentence.|My mother is talking on the phone.|My mother talking on the phone.|My mother is talk on the phone.|be + -ing.
            A|I am reading a very good book.
            A|The students are writing their exams.
            A|It is raining in Chennai.
            T|Change to the present continuous.|I watch TV.|I am watching TV.;I'm watching TV.|am + -ing.
            T|Change to the present continuous.|She drives to work.|She is driving to work.;She's driving to work.|is + -ing; drop the e.
            T|Change to the present continuous.|They swim.|They are swimming.;They're swimming.|are + -ing; double the m.
            T|Change to the present continuous.|He gets dressed.|He is getting dressed.;He's getting dressed.|is + -ing; double the t.
            W|Look around you. Write three sentences about what people are doing now.|My mother is cooking in the kitchen. My brother is watching cricket. I am doing my English practice.|15
        """),
        A2Topic("gr-a2-pc-neg-q", 32, pcNegQ, "I'm not working. Are you coming? What are you doing?", """
            F|I ___ (not / watch) TV. I'm reading.|am not watching;'m not watching|am not + -ing.
            F|He ___ (not / work) today. He's ill.|isn't working;is not working;'s not working|isn't + -ing.
            F|___ you listening to me?|Are|Question → Are you...?
            F|What ___ she doing?|is|What is she doing?
            F|'Are you coming?' — 'Yes, I ___.'|am|Short answer: Yes, I am.
            F|'Is it raining?' — 'No, it ___.'|isn't|Short answer: No, it isn't.
            F|Where ___ they going?|are|Where are they going?
            F|We ___ (not / stay) at a hotel.|aren't staying;are not staying;'re not staying|aren't + -ing.
            X|I not listening.|I'm not listening.;I am not listening.|Add am.
            X|You are working today?|Are you working today?|Question: Are first.
            X|What you are doing?|What are you doing?|What + are + you + -ing.
            X|She isn't work today.|She isn't working today.;She is not working today.|isn't + -ing.
            X|Is they coming to the party?|Are they coming to the party?|They → are.
            X|Why you are laughing?|Why are you laughing?|Why + are + you.
            M|Choose the correct question.|Is your brother studying?|Does your brother studying?|Your brother is studying?|Is + subject + -ing.
            M|Choose the correct sentence.|We aren't going out tonight.|We don't going out tonight.|We not are going out tonight.|aren't + -ing.
            M|'Are they sleeping?' — 'No, they ___.'|aren't|don't|isn't|They → aren't.
            A|What are you cooking for dinner?
            A|Is it still raining outside?
            A|They aren't listening to the teacher.
            T|Make it negative.|I am working.|I am not working.;I'm not working.|am → am not.
            T|Make it negative.|She is sleeping.|She isn't sleeping.;She is not sleeping.;She's not sleeping.|is → isn't.
            T|Make a question.|You are waiting for Ravi.|Are you waiting for Ravi?|Are first.
            T|Make a question with 'what'.|She is reading a novel.|What is she reading?|What + is + she + -ing.
            T|Make a question with 'where'.|They are going to the market.|Where are they going?|Where + are + they + -ing.
            W|Write three questions you could send a friend in a message right now.|What are you doing? Are you working today? Are you coming to the party?|10
        """),
        A2Topic("gr-a2-pc-vs-simple", 33, pcVsSimple, "I usually walk, but today I'm taking the bus", """
            F|I usually ___ (walk) to work.|walk|Habit → present simple.
            F|Today I ___ (take) the bus because it's raining.|am taking;'m taking|Today → present continuous.
            F|She ___ (speak) three languages.|speaks|Fact → present simple.
            F|Listen! Someone ___ (sing) next door.|is singing|Now → present continuous.
            F|We ___ (have) dinner at nine every night.|have|Habit → present simple.
            F|Shh! The children ___ (sleep).|are sleeping|Now → present continuous.
            F|My father ___ (work) in a bank.|works|Permanent fact → present simple.
            F|This week my father ___ (work) from home.|is working;'s working|Temporary → present continuous.
            F|Water ___ (boil) at 100 degrees.|boils|Fact → present simple.
            F|Look! The water ___ (boil).|is boiling;'s boiling|Now → present continuous.
            X|I am going to the gym every day.|I go to the gym every day.|Habit → present simple.
            X|Look! It snows!|Look! It's snowing!;Look! It is snowing!|Now → present continuous.
            X|She is usually drinking tea in the morning.|She usually drinks tea in the morning.|Habit → present simple.
            X|What do you do now? — I'm cooking.|What are you doing now? — I'm cooking.|Now → What are you doing?
            X|I am knowing the answer.|I know the answer.|know is a state verb.
            X|He is liking pizza.|He likes pizza.|like is a state verb.
            M|Choose the correct sentence.|I don't understand this word.|I'm not understanding this word.|I not understand this word.|understand is a state verb.
            M|Choose the correct sentence.|She is wearing a red dress today.|She wears a red dress today.|She wearing a red dress today.|today → present continuous.
            M|Choose the correct sentence.|Every Sunday we visit our grandmother.|Every Sunday we are visiting our grandmother.|Every Sunday we visiting our grandmother.|Habit → present simple.
            M|Which word goes with the present continuous?|at the moment|usually|every day|at the moment = now.
            A|I usually cook, but tonight we are eating out.
            A|She works in Delhi, but she is staying in Goa this month.
            T|Add 'today' and change the verb.|I wear a uniform.|Today I am wearing a uniform.;Today I'm wearing a uniform.;I am wearing a uniform today.;I'm wearing a uniform today.|Today → present continuous.
            T|Change 'now' to 'every day'.|He is reading the newspaper now.|He reads the newspaper every day.|Habit → present simple.
            W|Write two sentences: what you usually do on weekdays, and what you are doing differently this week.|I usually go to the office by bus. This week I am working from home because of the rain.|14
        """),
        A2Topic("gr-a2-pc-future", 34, pcFuture, "I'm meeting Ravi at six — arranged plans", """
            F|I ___ (meet) my manager at ten tomorrow.|am meeting;'m meeting|Fixed arrangement → present continuous.
            F|We ___ (fly) to Delhi on Friday.|are flying;'re flying|Booked → present continuous.
            F|What ___ you doing this weekend?|are|Plans → What are you doing?
            F|She ___ (start) her new job on Monday.|is starting;'s starting|Arranged → is + -ing.
            F|They ___ (get) married in December.|are getting;'re getting|Arranged → are + -ing.
            F|I ___ (not / come) to the party tonight.|am not coming;'m not coming|Negative arrangement.
            F|My parents ___ (visit) us next week.|are visiting;'re visiting|Arranged → are + -ing.
            F|___ you doing anything on Sunday?|Are|Question about plans.
            X|I meet the doctor tomorrow at four.|I'm meeting the doctor tomorrow at four.;I am meeting the doctor tomorrow at four.|Arrangement → present continuous.
            X|What do you do tonight?|What are you doing tonight?|Plans → present continuous.
            X|We are fly to Mumbai next week.|We are flying to Mumbai next week.;We're flying to Mumbai next week.|be + -ing.
            X|She coming to dinner on Friday.|She is coming to dinner on Friday.;She's coming to dinner on Friday.|Add is.
            M|Which sentence is about a future arrangement?|I'm seeing the dentist on Tuesday.|I see the dentist every year.|I'm seeing a bird now.|Future time word → arrangement.
            M|Choose the best answer: 'Are you free on Saturday?'|No, I'm working on Saturday.|No, I work on Saturday tomorrow.|No, I'm work on Saturday.|Arrangement → I'm working.
            M|Choose the correct question.|What time are you leaving tomorrow?|What time do you leaving tomorrow?|What time you are leaving tomorrow?|What time + are + you + -ing.
            A|We are having a party on Saturday.
            A|What are you doing next weekend?
            A|I'm meeting my cousin tonight.
            T|Make it a fixed arrangement.|I plan to see Raj at five.|I'm seeing Raj at five.;I am seeing Raj at five.;I'm meeting Raj at five.;I am meeting Raj at five.|Arrangement → present continuous.
            T|Make a question.|They are coming tomorrow.|Are they coming tomorrow?|Are first.
            W|Write three arrangements you have for next week (who, what, when).|On Monday I'm meeting my new manager. On Wednesday I'm visiting the dentist. On Saturday we're having dinner with my cousins.|15
        """),
        A2Topic("gr-a2-going-to-plans", 41, goingToPlans, "I'm going to learn to drive", """
            F|I ___ going to learn to drive this year.|am;'m|I → am going to.
            F|She's going to ___ (buy) a new laptop.|buy|going to + base verb.
            F|We ___ going to visit Kerala in May.|are;'re|We → are going to.
            F|What ___ you going to do after college?|are|Question → are you going to.
            F|He ___ going to stay long. He has a meeting. (negative)|isn't;is not;'s not|Negative → isn't going to.
            F|They're going to ___ (paint) the house.|paint|going to + base verb.
            F|___ she going to study abroad?|Is|Question → Is she going to.
            F|I'm not going to ___ (eat) sugar this month.|eat|going to + base verb.
            X|I going to start a new job.|I'm going to start a new job.;I am going to start a new job.|Add am.
            X|She is going to buys a car.|She is going to buy a car.;She's going to buy a car.|going to + base verb.
            X|We are going to visiting our aunt.|We are going to visit our aunt.;We're going to visit our aunt.|going to + base verb.
            X|Are you going study tonight?|Are you going to study tonight?|going TO + verb.
            X|He not going to come.|He isn't going to come.;He is not going to come.;He's not going to come.|Add isn't.
            X|What you are going to do?|What are you going to do?|What + are + you.
            M|Choose the correct sentence.|I'm going to save some money.|I'm going save some money.|I going to save some money.|be + going to + verb.
            M|Choose the correct question.|Are your parents going to come?|Do your parents going to come?|Your parents are going to come?|Are + subject + going to.
            M|Which sentence is a plan?|I'm going to join a gym next month.|I joined a gym last month.|I'm joining the gym now, look.|going to = a plan.
            A|We are going to buy a new car.
            A|What are you going to cook?
            A|I'm not going to watch TV tonight.
            T|Make it negative.|I'm going to call him.|I'm not going to call him.;I am not going to call him.|not going to.
            T|Make a question.|She's going to move to Pune.|Is she going to move to Pune?|Is first.
            T|Make a question with 'what'.|They're going to cook biryani.|What are they going to cook?|What + are + they + going to.
            W|Write three plans you have for this year with 'going to'.|This year I'm going to learn English properly. I'm going to save money for a bike. I'm going to visit my grandparents more often.|15
        """),
        A2Topic("gr-a2-going-to-predict", 42, goingToPredict, "Look at those clouds — it's going to rain", """
            F|Look at those dark clouds! It's going to ___ (rain).|rain|Evidence → going to.
            F|Careful! You ___ going to fall.|are;'re|You → are going to.
            F|The bus is very late. We ___ going to miss the train.|are;'re|We → are going to.
            F|She's very tired. She's going to ___ (fall) asleep.|fall|going to + base verb.
            F|Hurry up! The film ___ going to start.|is;'s|It → is going to.
            F|That glass is too close to the edge. It's going to ___ (fall).|fall|Evidence → going to.
            X|Look at the sky! It rains soon.|Look at the sky! It's going to rain soon.;Look at the sky! It is going to rain soon.|Evidence → going to.
            X|Careful, you are going to dropping it!|Careful, you are going to drop it!;Careful, you're going to drop it!|going to + base verb.
            X|The baby is going cry.|The baby is going to cry.;The baby's going to cry.|going TO + verb.
            M|Your friend's car is making a strange noise. You say:|I think it's going to break down.|It breaks down.|It broke down tomorrow.|Evidence now → going to.
            M|Choose the best sentence for a picture of a man running to a bus that is leaving.|He's going to miss the bus.|He misses the bus every day.|He missed the bus tomorrow.|Evidence → going to.
            M|Choose the correct sentence.|She's going to have a baby in May.|She's going to has a baby in May.|She going to have a baby in May.|be + going to + base verb.
            A|Look out! That tree is going to fall.
            A|I think we are going to be late.
            T|Make a prediction with 'going to'.|The sky is very dark. (rain)|It's going to rain.;It is going to rain.|Evidence → going to.
            T|Make a prediction with 'going to'.|He's driving very fast. (have an accident)|He's going to have an accident.;He is going to have an accident.|Evidence → going to.
            W|Describe a picture in your mind: a busy street just before a storm. Write two predictions with 'going to'.|It's going to rain very soon. The people at the bus stop are going to get wet.|12
        """),
        A2Topic("gr-a2-will-decide", 43, willDecide, "I'll get it! I'll help you. I'll call you.", """
            F|The phone's ringing. — I ___ get it!|will;'ll|Decision now → will.
            F|You look tired. I ___ make you some tea.|will;'ll;can|Offer → will.
            F|I promise I ___ be late again. (negative)|won't;will not|Promise → won't.
            F|Don't worry. I ___ help you with your bags.|will;'ll;can|Offer → will.
            F|I ___ (call) you tonight, I promise.|will call;'ll call|Promise → will + base verb.
            F|It's cold. I ___ close the window.|will;'ll;can|Decision now → will.
            F|I'll ___ (send) you the photos tomorrow.|send|will + base verb.
            F|'Tea or coffee?' — 'I ___ have tea, please.'|will;'ll|Choosing now → will.
            X|I will to call you later.|I will call you later.;I'll call you later.|No 'to' after will.
            X|I'll helping you.|I'll help you.;I will help you.|will + base verb.
            X|I don't will tell anyone.|I won't tell anyone.;I will not tell anyone.|Negative → won't.
            X|She wills come tomorrow.|She will come tomorrow.;She'll come tomorrow.|will never takes -s.
            X|The doorbell is ringing. I open it.|The doorbell is ringing. I'll open it.;The doorbell is ringing. I will open it.|Decision now → will.
            M|Your friend can't carry a heavy box. You say:|I'll help you.|I help you.|I'm helping you yesterday.|Offer → will.
            M|Choose the correct promise.|I won't forget your birthday.|I don't will forget your birthday.|I won't to forget your birthday.|won't + base verb.
            M|A waiter asks what you want. You decide now:|I'll have the soup, please.|I'm going to have the soup since last week.|I have the soup yesterday.|Decision now → will.
            A|I'll call you when I get home.
            A|Don't worry, I won't tell anyone.
            A|I'll carry that bag for you.
            T|Make an offer with 'will'.|You see your mother cleaning. (help)|I'll help you.;I will help you.|Offer → I'll.
            T|Make it negative.|I'll be late.|I won't be late.;I will not be late.|will → won't.
            T|Make a promise with 'will'.|You promise to send the money tomorrow.|I'll send the money tomorrow.;I will send the money tomorrow.|Promise → will.
            W|Write two offers and one promise you could make to a friend who is moving house.|I'll help you pack. I'll bring some boxes. I promise I'll visit you every month.|12
        """),
        A2Topic("gr-a2-will-vs-going", 44, willVsGoing, "Planned → going to. Now or opinion → will.", """
            F|I've booked the tickets. We ___ going to see the film on Friday.|are;'re|Planned → going to.
            F|I think India ___ win the match.|will;can;might;could;may|Opinion → will.
            F|Wait, I ___ carry that for you.|will;'ll;can|Offer now → will.
            F|Look at that car! It's going to ___ (crash).|crash|Evidence → going to.
            F|She has decided. She's ___ to study law.|going|Plan → going to.
            F|'I'm hungry.' — 'OK, I ___ make some sandwiches.'|will;'ll;can|Decision now → will.
            F|I'm sure you ___ love the book.|will;'ll|Opinion → will.
            F|We ___ going to paint the kitchen this weekend. We bought the paint yesterday.|are;'re|Planned → going to.
            X|I'll visit my aunt tomorrow. I booked the train last week.|I'm going to visit my aunt tomorrow. I booked the train last week.;I am going to visit my aunt tomorrow. I booked the train last week.|Planned → going to.
            X|The phone's ringing. I'm going to answer it.|The phone's ringing. I'll answer it.;The phone's ringing. I will answer it.|Decision now → will.
            X|I think it is raining tomorrow.|I think it will rain tomorrow.|Opinion about the future → will.
            M|You decided last month to learn the guitar. You say:|I'm going to learn the guitar.|I'll learn the guitar, I just decided.|I learn the guitar tomorrow.|Planned → going to.
            M|Your friend's hands are full and the door is closed. You say:|I'll open the door.|I'm going to open the door since this morning.|I open the door last week.|Decision now → will.
            M|Which sentence is an opinion about the future?|I think prices will go up.|I'm going to buy milk later, I planned it.|Look out! You're going to fall.|I think + will.
            A|I think you will pass the exam.
            A|We're going to move to Bangalore next year.
            T|Choose 'will' or 'going to' and complete.|I've decided: (stop) eating junk food.|I'm going to stop eating junk food.;I am going to stop eating junk food.|Decided → going to.
            T|Choose 'will' or 'going to' and complete.|It's dark. (turn on) the light.|I'll turn on the light.;I will turn on the light.|Decision now → will.
            W|Write one plan (going to), one prediction from what you see now (going to) and one opinion (will).|I'm going to visit Goa in December. Look at those clouds — it's going to rain. I think the new café will be popular.|18
        """),
        A2Topic("gr-a2-first-conditional", 45, firstCond, "If it rains, we'll stay at home", """
            F|If it ___ (rain), we'll stay at home.|rains|After if → present simple.
            F|If you study hard, you ___ (pass) the exam.|will pass;'ll pass|Result → will + base verb.
            F|I'll call you if I ___ (be) late.|am;'m|After if → present.
            F|If she ___ (not / hurry), she'll miss the bus.|doesn't hurry;does not hurry|After if → present negative.
            F|If we leave now, we ___ (not / be) late.|won't be;will not be|Result → won't.
            F|What will you do if it ___ (snow)?|snows|After if → present simple.
            F|If you ___ (eat) too much, you'll feel sick.|eat|After if → present simple.
            F|If I see Ravi, I ___ (tell) him.|will tell;'ll tell|Result → will + base verb.
            X|If it will rain, we'll stay inside.|If it rains, we'll stay inside.;If it rains, we will stay inside.|No will after if.
            X|If you will come, I'll be happy.|If you come, I'll be happy.;If you come, I will be happy.|No will after if.
            X|If you don't hurry, you miss the train tomorrow.|If you don't hurry, you'll miss the train tomorrow.;If you don't hurry, you will miss the train tomorrow.|Future result → will.
            X|I'll help you if I will have time.|I'll help you if I have time.;I will help you if I have time.|No will after if.
            X|If she study, she will pass.|If she studies, she will pass.;If she studies, she'll pass.|She → studies.
            M|Choose the correct sentence.|If I'm free, I'll come.|If I'll be free, I come.|If I'll be free, I'll come.|if + present, will.
            M|Choose the correct sentence.|We'll go to the beach if the weather is nice.|We go to the beach if the weather will be nice.|We'll go to the beach if the weather will be nice.|No will after if.
            M|Choose the correct question.|What will you do if you lose your job?|What do you do if you will lose your job?|What will you do if you will lose your job?|if + present, will.
            A|If it is sunny, we will go to the park.
            A|You will feel better if you sleep.
            C|You don't hurry. You will be late.|If you don't hurry, you'll be late.;If you don't hurry, you will be late.;You'll be late if you don't hurry.;You will be late if you don't hurry.|if + present, will.
            C|It is cold tomorrow. I will wear my jacket.|If it is cold tomorrow, I'll wear my jacket.;If it's cold tomorrow, I'll wear my jacket.;If it is cold tomorrow, I will wear my jacket.;I'll wear my jacket if it is cold tomorrow.;I will wear my jacket if it is cold tomorrow.|if + present, will.
            T|Make a first-conditional sentence.|get a pay rise / buy a bike|If I get a pay rise, I'll buy a bike.;If I get a pay rise, I will buy a bike.;I'll buy a bike if I get a pay rise.;I will buy a bike if I get a pay rise.|if + present, will.
            W|Write three first-conditional sentences about your plans for this weekend.|If the weather is good, we'll go to the beach. If it rains, I'll stay at home and read. If my friends are free, we'll watch a film.|20
        """),
        A2Topic("gr-a2-time-clauses", 46, timeClauses, "I'll call you when I arrive (not 'when I will arrive')", """
            F|I'll call you when I ___ (get) home.|get|After when → present simple.
            F|Wash your hands before you ___ (eat).|eat|After before → present simple.
            F|We'll wait here until the rain ___ (stop).|stops|After until → present simple.
            F|As soon as she ___ (arrive), we'll start the meeting.|arrives|After as soon as → present.
            F|I'll have a shower after I ___ (finish) my run.|finish|After after → present simple.
            F|When you ___ (see) Priya, say hello from me.|see|After when → present simple.
            F|Don't leave until I ___ (come) back.|come|After until → present simple.
            F|Call me as soon as you ___ (know) the result.|know|After as soon as → present.
            X|I'll call you when I will arrive.|I'll call you when I arrive.;I will call you when I arrive.|After when → present.
            X|We'll stay here until the shop will open.|We'll stay here until the shop opens.;We will stay here until the shop opens.|After until → present.
            X|Text me as soon as you will get there.|Text me as soon as you get there.|After as soon as → present.
            X|Before you will go, close the windows.|Before you go, close the windows.|After before → present.
            M|Choose the correct sentence.|I'll tell her when I see her.|I'll tell her when I will see her.|I tell her when I will see her.|when + present.
            M|Choose the correct sentence.|We'll eat after the guests arrive.|We'll eat after the guests will arrive.|We eat after the guests will arrive.|after + present.
            M|Choose the correct sentence.|Wait until the light turns green.|Wait until the light will turn green.|Wait until the light turning green.|until + present.
            A|I will call you when I arrive.
            A|We'll start as soon as everyone is here.
            C|I will finish work. Then I will meet you.|I'll meet you when I finish work.;I will meet you when I finish work.;I'll meet you after I finish work.;I will meet you after I finish work.;When I finish work, I'll meet you.|when/after + present.
            C|The film will end. Then we will go home.|We'll go home when the film ends.;We will go home when the film ends.;We'll go home after the film ends.;When the film ends, we'll go home.|when/after + present.
            W|Write two sentences about tomorrow with 'when' and 'as soon as'.|When I get to the office, I'll check my emails. As soon as I finish work, I'll go to the gym.|14
        """),
    )
}
