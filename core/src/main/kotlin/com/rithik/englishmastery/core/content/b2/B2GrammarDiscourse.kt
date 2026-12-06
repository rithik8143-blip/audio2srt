package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section J (syllabus 74–80): linking, discourse and register. */
internal object B2GrammarDiscourse {

    private val contrast = rule("b2-contrast-whereas-nevertheless", "Contrast: whereas, while, nevertheless, nonetheless, even so, in contrast", B2, CLAUSES,
        "B2 writers use a wider range of contrast linkers, and they know which ones join clauses and which ones start sentences.",
        """
        whereas / while join two clauses to compare two facts: My brother loves sport, whereas I prefer reading.
        nevertheless / nonetheless / even so start a new sentence or clause (= however, but it's still true): The hotel was expensive. Nevertheless, we enjoyed our stay.
        in contrast / by contrast compare two things in separate sentences: Delhi is very hot in May. In contrast, Shimla is cool.
        on the contrary = the opposite is true (it rejects an idea): I'm not tired. On the contrary, I feel full of energy.
        """,
        listOf("Some people love winter, whereas others hate it.", "The exam was difficult. Nevertheless, most students passed.", "Prices rose in the north. By contrast, they fell in the south.", "The film wasn't boring. On the contrary, it was gripping."),
        listOf("Whereas it was raining, we went out." to "For 'although' meaning, use although: Although it was raining, we went out.",
            "The test was hard, nevertheless I passed." to "Punctuation: The test was hard. Nevertheless, I passed. / The test was hard; nevertheless, I passed.",
            "I don't dislike him. In contrast, I like him a lot." to "Rejecting an idea → On the contrary, I like him a lot."),
        "Essays, reports, comparisons and balanced arguments.",
        "whereas / while (join clauses) · nevertheless / nonetheless / even so (new sentence) · in contrast (compare) · on the contrary (reject).")

    private val additionResult = rule("b2-addition-result-linkers", "Addition and result: moreover, furthermore, consequently, therefore, thus", B2, CLAUSES,
        "Formal linkers add information or show results, usually at the start of a sentence or after a semicolon.",
        """
        Addition: moreover, furthermore, in addition, what is more, besides: The flat is cheap. Moreover, it's near the station.
        Result: therefore, consequently, as a result, thus (formal), hence (very formal, often + noun): He missed the bus; consequently, he was late.
        hence + noun: The road was flooded, hence the delay.
        Position: Start of the sentence with a comma, or in the middle: The company, therefore, decided to close the branch.
        Don't use them to join two clauses with only a comma: NOT It rained, therefore we stayed in.
        """,
        listOf("The course is affordable. Furthermore, it's taught online.", "Sales fell sharply; consequently, staff were laid off.", "She trained every day and, as a result, won the race.", "There was a strike, hence the long queues."),
        listOf("It was raining, therefore we stayed at home." to "Punctuation: It was raining; therefore, we stayed at home. / It was raining, so we stayed at home.",
            "Moreover the price, the hotel is far away." to "Moreover starts a new idea: The hotel is expensive. Moreover, it's far away.",
            "Hence of the storm, flights were cancelled." to "Because of the storm... / There was a storm, hence the cancellations."),
        "Essays, reports, formal emails and presentations.",
        "moreover / furthermore / in addition (add) · therefore / consequently / as a result / thus (result) · hence + noun.")

    private val timeLinkers = rule("b2-time-linkers-advanced", "Time linkers: the moment, once, by the time, meanwhile, eventually", B2, CLAUSES,
        "These linkers show precise time relationships between events.",
        """
        as soon as / the moment / immediately + clause (right after): The moment I saw her, I knew something was wrong.
        once + clause (after something is finished): Once you've finished, you can go.
        by the time + clause (before or at that point): By the time we arrived, the film had started.
        meanwhile / in the meantime (at the same time / in the period between): I'll call the plumber. Meanwhile, don't use the tap.
        eventually / in the end (after a long time): After hours of searching, we eventually found the key.
        Future meaning: use the present after these linkers: Once you get there, call me. (NOT will get)
        """,
        listOf("The moment the bell rang, everyone ran out.", "Once you've paid, you'll get a receipt.", "By the time I got to the station, the train had left.", "We waited for hours, and eventually the bus came."),
        listOf("Once you will finish, tell me." to "Present for future: Once you finish / Once you've finished, tell me.",
            "By the time we arrived, the film started." to "Earlier action: By the time we arrived, the film had started.",
            "Eventually, can you help me?" to "eventually = in the end (not 'possibly'): Possibly / Could you help me?"),
        "Stories, instructions, describing processes and sequences.",
        "the moment / as soon as · once · by the time · meanwhile · eventually · present for future after time linkers.")

    private val causeEffectVerbs = rule("b2-cause-effect-verbs", "Cause and effect verbs: lead to, result in, result from, contribute to", B2, WORD_CHOICE,
        "These verbs connect causes and effects in formal writing.",
        """
        Cause → effect: lead to, result in, cause, bring about, give rise to, contribute to.
        Too much screen time can lead to sleep problems. / The storm resulted in power cuts.
        Effect → cause: result from, be caused by, stem from, be due to.
        The power cuts resulted from the storm. / The delay was caused by fog.
        Remember the direction: result IN (→ effect), result FROM (← cause).
        """,
        listOf("Poor diet can lead to serious health problems.", "The accident resulted in two deaths.", "Most of these problems stem from a lack of money.", "Traffic contributes to air pollution."),
        listOf("The storm resulted from power cuts." to "Wrong direction: The storm resulted in power cuts / The power cuts resulted from the storm.",
            "Smoking leads to cause cancer." to "lead to + noun: Smoking leads to cancer / can cause cancer.",
            "The fire was caused from a cigarette." to "be caused BY: The fire was caused by a cigarette."),
        "Essays, reports, explaining problems and solutions.",
        "lead to / result in / contribute to (→ effect) · result from / be caused by / stem from (← cause).")

    private val hedging = rule("b2-hedging", "Hedging: seem, appear, tend to, it seems that, arguably", B2, MODALS,
        "Hedging makes statements less direct and more careful, which is important in academic and professional English.",
        """
        seem / appear + to-infinitive: The plan seems to be working. / He appears to have left.
        It seems / appears that + clause: It seems that nobody was told.
        There seems / appears to be + noun: There appears to be a problem with your account.
        tend to + verb (usually true): People tend to spend more at weekends.
        Adverbs: apparently, possibly, probably, arguably, generally, to some extent.
        Modals: may, might, could: This could explain the drop in sales.
        """,
        listOf("The new system seems to be more efficient.", "There appears to be a mistake on the bill.", "Young people tend to use their phones more.", "This is arguably the best film of the year."),
        listOf("He seems that he is tired." to "Use one structure: He seems to be tired / It seems that he is tired.",
            "There appear to be a problem." to "Singular noun → There appears to be a problem.",
            "People tend spending more online." to "tend + to + verb: tend to spend."),
        "Academic essays, reports, polite complaints and careful opinions.",
        "seem / appear to · It seems that · There appears to be · tend to · arguably / apparently.")

    private val spokenMarkers = rule("b2-spoken-discourse-markers", "Spoken discourse markers: anyway, actually, by the way, mind you, as I was saying", B2, STYLE,
        "Discourse markers help organise conversation: changing topic, correcting, adding a comment or returning to a point.",
        """
        actually (correcting or surprising information): I thought he was Spanish. Actually, he's Italian.
        anyway (returning to the main topic or ending a conversation): Anyway, I'd better go.
        by the way / incidentally (new topic, often less important): By the way, did you hear about Neha?
        as I was saying (returning after an interruption): As I was saying, the meeting is at three.
        mind you (adding a different point): The hotel was expensive. Mind you, the view was amazing.
        still (= but despite that): It rained all week. Still, we had fun.
        """,
        listOf("Actually, I've changed my mind.", "Anyway, let's get back to work.", "By the way, have you seen my keys?", "The food was cold. Mind you, it was cheap."),
        listOf("By the way, as I was saying, the meeting is at three." to "Choose one: As I was saying, the meeting is at three.",
            "Actually, I agree with you completely as expected." to "actually signals a correction or surprise, not agreement as expected.",
            "Anyway that, I'll call you tomorrow." to "Anyway, I'll call you tomorrow."),
        "Everyday conversation, phone calls, informal messages.",
        "actually = in fact · anyway = back to the topic · by the way = new topic · mind you = but also · still = despite that.")

    private val register = rule("b2-formal-informal-grammar", "Formal and informal grammar (register)", B2, STYLE,
        "Formal English uses different grammar from informal English: fewer contractions, more passives, nouns instead of verbs, single-word verbs instead of phrasal verbs.",
        """
        Contractions: informal I'm / don't / can't → formal I am / do not / cannot.
        Passive for an objective tone: We made mistakes → Mistakes were made.
        Nominalisation (noun instead of verb): We decided to close → The decision was made to close. / Prices increased → There was an increase in prices.
        Single-word verbs instead of phrasal verbs: find out → discover, put off → postpone, look into → investigate, go up → increase.
        Formal linkers: but → however, so → therefore, also → furthermore.
        """,
        listOf("We regret to inform you that the event has been postponed.", "There has been a significant increase in demand.", "The matter is being investigated.", "Furthermore, the costs were higher than expected."),
        listOf("We're gonna look into the problem. (formal email)" to "Formal: We will investigate the problem.",
            "The prices went up a lot. (formal report)" to "Formal: Prices increased significantly / There was a significant increase in prices.",
            "Hi Sir, I want to know about the job. (formal letter)" to "Formal: Dear Sir or Madam, I would like to enquire about the position."),
        "Job applications, complaints, reports, academic writing — and knowing when to relax in informal messages.",
        "Formal = no contractions, passive, nouns, single-word verbs, formal linkers.")

    val rules = listOf(contrast, additionResult, timeLinkers, causeEffectVerbs, hedging, spokenMarkers, register)

    val topics = listOf(
        B2Topic("gr-b2-contrast-whereas-nevertheless", 74, contrast, "Some love winter, whereas others hate it. Nevertheless, we enjoyed it.", """
            F|My brother loves sport, ___ I prefer reading.|whereas;while|whereas / while compare two facts.
            F|The hotel was expensive. ___, we enjoyed our stay.|Nevertheless;Nonetheless;Even so;However|New sentence → nevertheless.
            F|Delhi is very hot in May. In ___, Shimla is cool.|contrast|In contrast.
            F|I'm not tired. On the ___, I feel full of energy.|contrary|On the contrary = the opposite is true.
            F|The exam was hard. ___ so, most students passed.|Even|Even so.
            F|___ some people enjoy city life, others prefer the countryside.|While;Whereas|While at the start.
            F|The team played badly; ___, they won the match.|nevertheless;nonetheless;however|After a semicolon.
            F|Prices rose in the north. By ___, they fell in the south.|contrast|By contrast.
            F|He isn't lazy. ___ the contrary, he works very hard.|On|On the contrary.
            F|Northern India has cold winters, ___ the south is warm all year.|whereas;while|Joining two clauses.
            F|The film was long. It was, ___, very enjoyable.|nevertheless;nonetheless;however|Middle position.
            F|The town is small. It ___, has excellent schools.|nonetheless;nevertheless;however|Middle position.
            X|Whereas it was raining, we went out.|Although it was raining, we went out.|Concession → although.
            X|The test was hard, nevertheless I passed.|The test was hard. Nevertheless, I passed.;The test was hard; nevertheless, I passed.|Punctuation.
            X|I don't dislike him. In contrast, I like him a lot.|I don't dislike him. On the contrary, I like him a lot.|Rejecting an idea.
            X|My sister is tall whereas, I am short.|My sister is tall, whereas I am short.|Comma before whereas.
            X|The car is old. Even though, it runs well.|The car is old. Even so, it runs well.|Even so.
            X|On contrary, the results were excellent.|On the contrary, the results were excellent.|On THE contrary.
            X|Nevertheless the rain, we played.|Despite the rain, we played.;It was raining. Nevertheless, we played.|nevertheless is an adverb, not a preposition.
            X|In contrast of Mumbai, Pune is quieter.|In contrast to Mumbai, Pune is quieter.;Unlike Mumbai, Pune is quieter.|in contrast to.
            M|Choose the correct sentence.|Some students study at night, whereas others study in the morning.|Some students study at night, nevertheless others study in the morning.|Some students study at night, on the contrary others in the morning.|whereas compares.
            M|Choose the correct sentence.|It was cold. Nevertheless, we went swimming.|It was cold, nevertheless we went swimming.|Nevertheless it was cold, we went swimming.|New sentence.
            M|'I'm not angry. On the contrary, I'm grateful.' What does 'on the contrary' do?|It says the opposite of the first idea is true.|It compares two people.|It adds a similar point.|Rejecting an idea.
            M|Which linker compares two different things in separate sentences?|In contrast|Even so|Moreover|In contrast.
            M|Choose the correct sentence.|The plan is risky. Even so, I think we should try.|The plan is risky. Even though, I think we should try.|The plan is risky. Even, I think we should try.|Even so.
            M|Which sentence is NOT correct?|Whereas he was tired, he finished the race.|He was tired, whereas his friend was full of energy.|While I like tea, my wife prefers coffee.|whereas doesn't mean although.
            A|Some people love spicy food, whereas others can't eat it.
            A|The weather was terrible. Nevertheless, we had a great time.
            A|Prices in the city are high. In contrast, villages are cheap.
            A|He's not shy at all. On the contrary, he loves talking.
            A|The course is difficult. Even so, it's worth doing.
            T|Join with 'whereas'.|I like the mountains. My sister likes the beach.|I like the mountains, whereas my sister likes the beach.|whereas.
            T|Rewrite with 'Nevertheless'.|The film got bad reviews, but it was very popular.|The film got bad reviews. Nevertheless, it was very popular.|Nevertheless.
            T|Rewrite with 'In contrast'.|The north is dry. The south gets a lot of rain.|The north is dry. In contrast, the south gets a lot of rain.|In contrast.
            T|Rewrite with 'On the contrary'.|People think she is unfriendly, but in fact she is very kind.|She isn't unfriendly. On the contrary, she is very kind.|On the contrary.
            T|Rewrite with 'Even so'.|The price was high, but we bought it anyway.|The price was high. Even so, we bought it.|Even so.
            T|Join with 'While'.|Some people work best at night. Others work best in the morning.|While some people work best at night, others work best in the morning.|While.
            C|Compare: city life is exciting; village life is peaceful.|City life is exciting, whereas village life is peaceful.;While city life is exciting, village life is peaceful.|whereas / while.
            C|The hotel had no pool. You still loved it. Use 'Nevertheless'.|The hotel had no pool. Nevertheless, I loved it.|Nevertheless.
            C|Someone thinks you are bored. You aren't — you're very interested.|I'm not bored. On the contrary, I'm very interested.|On the contrary.
            O|Put the essay paragraph in order.|Online learning has many advantages.;Students can study whenever they like, whereas classroom courses have fixed times.;Nevertheless, some students miss face-to-face contact.;In contrast, classroom learning makes it easier to make friends.|Topic, comparison, drawback, contrast.
            W|Write two sentences using 'whereas' and 'Nevertheless'.|My father is calm, whereas my mother is very energetic. The journey was long. Nevertheless, it was worth it.|16
            W|Write a sentence using 'On the contrary'.|The task wasn't difficult. On the contrary, it was surprisingly easy.|9
            W|Write two sentences comparing two places using 'In contrast'.|Mumbai is crowded and noisy. In contrast, Pondicherry is calm and quiet.|10
            """),
        B2Topic("gr-b2-addition-result-linkers", 75, additionResult, "Moreover, it's near the station. Consequently, he was late.", """
            F|The flat is cheap. ___, it's near the station.|Moreover;Furthermore;In addition;Besides|Adding a point.
            F|He missed the bus; ___, he was late for work.|consequently;therefore;as a result|Result.
            F|There was a strike, ___ the long queues.|hence|hence + noun.
            F|She trained every day and, as a ___, won the race.|result|as a result.
            F|The course is affordable. ___, it is taught online.|Furthermore;Moreover;In addition|Addition.
            F|The company lost money; it ___ decided to close two branches.|therefore;consequently|Middle position.
            F|What is ___, the hotel offers free breakfast.|more|What is more.
            F|Sales fell sharply. ___, several staff lost their jobs.|Consequently;As a result;Therefore|Result.
            F|The road was closed; ___ we had to take a different route.|therefore;consequently|Result.
            F|___ addition to the main course, there will be a dessert.|In|In addition to + noun.
            F|The evidence was weak; ___, the case was dismissed.|thus;therefore;consequently|thus = formal result.
            F|The bridge is old and, ___, needs repair.|therefore;consequently|Middle position.
            X|It was raining, therefore we stayed at home.|It was raining; therefore, we stayed at home.;It was raining, so we stayed at home.|Punctuation.
            X|Moreover the price, the hotel is far away.|The hotel is expensive. Moreover, it's far away.;Apart from the price, the hotel is far away.|Moreover starts a new idea.
            X|Hence of the storm, flights were cancelled.|Because of the storm, flights were cancelled.;There was a storm, hence the cancellations.|hence + noun.
            X|In addition, to the cost, there is a delivery fee.|In addition to the cost, there is a delivery fee.|No comma after 'to'.
            X|As result, the project was delayed.|As a result, the project was delayed.|As A result.
            X|Furthermore of being cheap, it's fast.|As well as being cheap, it's fast.;It's cheap. Furthermore, it's fast.|Furthermore = new sentence.
            X|The prices increased, consequently sales fell.|The prices increased; consequently, sales fell.;The prices increased. Consequently, sales fell.|Punctuation.
            X|What more is, the staff were rude.|What is more, the staff were rude.;What's more, the staff were rude.|What is more.
            M|Choose the correct sentence.|The weather was bad; therefore, the match was cancelled.|The weather was bad, therefore the match was cancelled.|Therefore the weather was bad, the match was cancelled.|Punctuation.
            M|Which linker adds information?|Furthermore|Consequently|Hence|Addition.
            M|Choose the correct sentence.|The power failed, hence the darkness.|The power failed, hence of the darkness.|Hence the power failed the darkness.|hence + noun.
            M|Choose the correct sentence.|In addition to English, she speaks Arabic.|In addition English, she speaks Arabic.|In addition of English, she speaks Arabic.|in addition to + noun.
            M|Which linker is the most formal way to show a result?|thus|so|and so|thus = formal.
            M|Choose the correct sentence.|She didn't study. As a result, she failed.|She didn't study. As result, she failed.|She didn't study. In result, she failed.|As a result.
            A|The hotel is cheap. Moreover, it is very clean.
            A|The road was flooded; consequently, the school closed.
            A|He studied hard and, as a result, passed easily.
            A|There was heavy fog, hence the delay.
            A|Furthermore, the new system saves time.
            T|Rewrite with 'Moreover'.|The phone is cheap, and it also has a great camera.|The phone is cheap. Moreover, it has a great camera.|Moreover.
            T|Rewrite with 'consequently'.|There were no buses, so we walked.|There were no buses; consequently, we walked.;There were no buses. Consequently, we walked.|consequently.
            T|Rewrite with 'hence'.|The flight was delayed because of a storm.|There was a storm, hence the delay.|hence + noun.
            T|Rewrite with 'As a result'.|The factory closed, and so many people lost their jobs.|The factory closed. As a result, many people lost their jobs.|As a result.
            T|Rewrite with 'In addition to'.|She works full-time and she also studies at night.|In addition to working full-time, she studies at night.|In addition to + -ing.
            T|Rewrite formally with 'therefore'.|The data was incomplete, so we can't draw conclusions.|The data was incomplete; therefore, we cannot draw conclusions.;The data was incomplete. Therefore, we cannot draw conclusions.|therefore.
            C|Add a second advantage of a flat: it's also close to the metro. Use 'Furthermore'.|Furthermore, it's close to the metro.;Furthermore, the flat is close to the metro.|Furthermore.
            C|The price of petrol rose, so people drove less. Use 'Consequently'.|The price of petrol rose. Consequently, people drove less.;The price of petrol rose; consequently, people drove less.|Consequently.
            C|Explain the long queue: the system crashed. Use 'hence'.|The system crashed, hence the long queue.|hence + noun.
            O|Put the report paragraph in order.|The new canteen opened in January.;It offers healthy meals at low prices.;Moreover, it stays open until nine.;As a result, more staff now eat on site.|Fact, detail, addition, result.
            W|Write two sentences using 'Moreover' and 'As a result'.|The new park is beautiful. Moreover, it's free. As a result, it's always full at weekends.|13
            W|Write a sentence using 'hence + noun'.|The main road is being repaired, hence the traffic jams.|8
            W|Write a formal sentence using 'therefore' or 'consequently'.|The budget was cut; consequently, the project was delayed.|7
            """),
        B2Topic("gr-b2-time-linkers-advanced", 76, timeLinkers, "The moment I saw her, I knew. Once you've finished, you can go.", """
            F|The ___ I saw her, I knew something was wrong.|moment;minute|The moment = as soon as.
            F|___ you've finished, you can go home.|Once|Once = after.
            F|By the ___ we arrived, the film had started.|time|By the time.
            F|I'll call the plumber. ___, don't use the tap.|Meanwhile;In the meantime|Meanwhile.
            F|We waited for hours, and ___ the bus came.|eventually;finally|eventually = after a long time.
            F|Once you ___ (get) there, call me.|get|Present for future.
            F|By the time the ambulance arrived, the man ___ (stop) breathing.|had stopped|By the time + past perfect.
            F|The moment the bell ___ (ring), everyone ran out.|rang|Past simple.
            F|Don't start eating ___ everyone has sat down.|until;till|until.
            F|As ___ as I get my results, I'll tell you.|soon|as soon as.
            F|The guests will arrive at eight. In the ___, let's tidy up.|meantime|In the meantime.
            F|By the time you ___ (read) this, I'll be in Paris.|read|Present after by the time.
            X|Once you will finish, tell me.|Once you finish, tell me.;Once you've finished, tell me.|Present for future.
            X|By the time we arrived, the film started.|By the time we arrived, the film had started.|Past perfect.
            X|Eventually, can you help me?|Possibly, could you help me?;Could you possibly help me?|eventually ≠ possibly.
            X|The moment I will see him, I'll tell him.|The moment I see him, I'll tell him.|Present for future.
            X|Meantime, I'll make some tea.|Meanwhile, I'll make some tea.;In the meantime, I'll make some tea.|Meanwhile / In the meantime.
            X|By the time you will arrive, we'll have eaten.|By the time you arrive, we'll have eaten.|Present.
            X|As soon as I will get home, I'll call you.|As soon as I get home, I'll call you.|Present.
            X|Once he had arrived than we started.|Once he had arrived, we started.|No 'than'.
            M|Choose the correct sentence.|Once you've signed the form, you can leave.|Once you will sign the form, you can leave.|Once you signed the form tomorrow, you can leave.|Present / present perfect.
            M|'Eventually, they found the dog.' This means:|They found it after a long time.|They possibly found it.|They found it immediately.|eventually = in the end.
            M|Choose the correct sentence.|By the time I woke up, everyone had left.|By the time I woke up, everyone left already.|By the time I had woken up, everyone leaves.|Past perfect.
            M|Which linker means 'at the same time / in the period between'?|meanwhile|eventually|once|meanwhile.
            M|Choose the correct sentence.|The moment she arrived, the party started.|The moment she will arrive, the party started.|The moment when she arrives, the party started.|Past simple.
            M|Choose the correct sentence.|I'll stay until the job is done.|I'll stay until the job will be done.|I'll stay until the job is doing.|until + present.
            A|The moment I opened the door, the cat ran out.
            A|Once you've finished your homework, you can play.
            A|By the time we got to the beach, it was raining.
            A|I'll finish the report. Meanwhile, you can call the client.
            A|After many years of trying, she eventually passed.
            T|Rewrite with 'The moment'.|As soon as I heard the news, I called my mother.|The moment I heard the news, I called my mother.|The moment.
            T|Rewrite with 'Once'.|After you have registered, you will get a password.|Once you have registered, you will get a password.;Once you've registered, you'll get a password.|Once.
            T|Rewrite with 'By the time'.|The shop closed before we got there.|By the time we got there, the shop had closed.|By the time + past perfect.
            T|Rewrite with 'eventually'.|After a long search, we found the restaurant.|We eventually found the restaurant.;Eventually, we found the restaurant.|eventually.
            T|Rewrite with 'Meanwhile'.|The doctor will see you soon. Until then, please fill in this form.|The doctor will see you soon. Meanwhile, please fill in this form.;The doctor will see you soon. In the meantime, please fill in this form.|Meanwhile.
            T|Correct the future form.|As soon as the rain will stop, we'll go out.|As soon as the rain stops, we'll go out.|Present for future.
            C|Tell your friend to call you immediately after landing.|Call me the moment you land.;Call me as soon as you land.;The moment you land, call me.|The moment / as soon as.
            C|You arrived at the party, but everyone had already gone home. Use 'By the time'.|By the time I arrived, everyone had gone home.;By the time I got to the party, everyone had gone home.|By the time.
            C|You'll cook dinner. Your brother should set the table at the same time.|I'll cook dinner. Meanwhile, you can set the table.;I'll cook dinner. In the meantime, you can set the table.|Meanwhile.
            O|Put the story in order.|The moment we left the house, it started to rain.;By the time we reached the station, we were soaking wet.;Meanwhile, our train was getting further away.;Eventually, we caught the next one, an hour later.|Event, result, parallel event, ending.
            W|Write two sentences using 'The moment' and 'By the time'.|The moment I saw the price, I left the shop. By the time I got home, it was dark.|16
            W|Write an instruction using 'Once'.|Once you have paid, you will receive a confirmation email.|8
            W|Write a sentence using 'eventually'.|After three interviews, I eventually got the job.|6
            """),
        B2Topic("gr-b2-cause-effect-verbs", 77, causeEffectVerbs, "Poor diet can lead to health problems. The problems stem from a lack of money.", """
            F|Too much screen time can lead ___ sleep problems.|to|lead to.
            F|The storm resulted ___ power cuts across the city.|in|result in (→ effect).
            F|The power cuts resulted ___ the storm.|from|result from (← cause).
            F|The delay was caused ___ fog.|by|be caused by.
            F|Most of these problems stem ___ a lack of money.|from|stem from.
            F|Traffic contributes ___ air pollution.|to|contribute to.
            F|The new policy gave rise ___ a lot of protests.|to|give rise to.
            F|Smoking can ___ cancer.|cause|cause + noun.
            F|The war brought ___ huge changes in the country.|about|bring about.
            F|The accident ___ in two deaths.|resulted|result in.
            F|Lack of sleep can ___ to poor concentration.|lead;contribute|lead / contribute to.
            F|The fire was ___ by an electrical fault.|caused|be caused by.
            X|The storm resulted from power cuts.|The storm resulted in power cuts.;The power cuts resulted from the storm.|Direction.
            X|Smoking leads to cause cancer.|Smoking leads to cancer.;Smoking can cause cancer.|lead to + noun.
            X|The fire was caused from a cigarette.|The fire was caused by a cigarette.|caused BY.
            X|Stress can lead people to illness to.|Stress can lead to illness.|lead to + noun.
            X|The changes were brought by about the new manager.|The changes were brought about by the new manager.|brought about by.
            X|Poverty contributes in crime.|Poverty contributes to crime.|contribute TO.
            X|The problem stems of bad planning.|The problem stems from bad planning.|stem FROM.
            X|The flood resulted the destruction of crops.|The flood resulted in the destruction of crops.|result IN.
            M|Choose the correct sentence.|Heavy rain resulted in flooding.|Heavy rain resulted from flooding.|Heavy rain resulted to flooding.|result in = effect.
            M|Choose the correct sentence.|Flooding resulted from heavy rain.|Flooding resulted in heavy rain.|Flooding resulted by heavy rain.|result from = cause.
            M|Which verb shows that something is ONE of several causes?|contribute to|result from|stem from|contribute = partly cause.
            M|Choose the correct sentence.|The accident was caused by a drunk driver.|The accident was caused from a drunk driver.|The accident was caused of a drunk driver.|caused by.
            M|Choose the correct sentence.|The new law led to a fall in crime.|The new law led a fall in crime.|The new law led for a fall in crime.|lead to.
            M|In 'Many health problems stem from poor diet', what is the cause?|poor diet|health problems|many|stem from ← cause.
            A|Pollution can lead to serious breathing problems.
            A|The heavy rain resulted in landslides.
            A|Many arguments stem from misunderstandings.
            A|Plastic waste contributes to the death of sea animals.
            A|The delay was caused by a technical problem.
            T|Rewrite with 'lead to'.|Eating too much sugar can cause weight gain.|Eating too much sugar can lead to weight gain.|lead to.
            T|Rewrite with 'result in'.|Because of the strike, many flights were cancelled.|The strike resulted in many flight cancellations.;The strike resulted in the cancellation of many flights.|result in.
            T|Rewrite with 'result from'.|The strike caused the cancellations.|The cancellations resulted from the strike.|result from.
            T|Rewrite with 'be caused by'.|A short circuit started the fire.|The fire was caused by a short circuit.|be caused by.
            T|Rewrite with 'contribute to'.|Traffic is one of the causes of noise in cities.|Traffic contributes to noise in cities.|contribute to.
            T|Rewrite with 'stem from'.|His problems come from his childhood.|His problems stem from his childhood.|stem from.
            C|Explain that lack of exercise can cause health problems. Use 'lead to'.|Lack of exercise can lead to health problems.|lead to.
            C|Explain that the factory closure caused unemployment. Use 'result in'.|The factory closure resulted in unemployment.;The closure of the factory resulted in high unemployment.|result in.
            C|Say that social media is one cause of loneliness. Use 'contribute to'.|Social media contributes to loneliness.;Social media can contribute to loneliness.|contribute to.
            O|Put the essay paragraph in order.|Air pollution is a serious problem in Delhi.;It stems mainly from traffic and industry.;Burning crops also contributes to the problem.;This has led to a rise in breathing problems.|Problem, main cause, other cause, effect.
            W|Write two sentences about a problem using 'lead to' and 'stem from'.|Long working hours can lead to stress. Many traffic problems stem from poor planning.|11
            W|Write a sentence using 'result in'.|The heavy snowfall resulted in the closure of all schools.|8
            W|Write a sentence using 'contribute to'.|Using public transport contributes to cleaner air.|5
            """),
        B2Topic("gr-b2-hedging", 78, hedging, "The plan seems to be working. There appears to be a mistake.", """
            F|The new system seems ___ be more efficient.|to|seem + to.
            F|There ___ to be a mistake on the bill.|appears;seems|There appears to be + singular.
            F|Young people tend ___ use their phones more.|to|tend + to.
            F|It ___ that nobody was told about the change.|seems;appears|It seems that.
            F|He appears to ___ (leave) already.|have left|appear to have + past participle.
            F|This is ___ the best film of the year. (possibly true, debatable)|arguably|arguably.
            F|There seem to ___ several problems with the plan.|be|There seem to be + plural.
            F|___, the restaurant is closing next month. (I heard)|Apparently|Apparently = I've heard.
            F|People ___ to spend more at weekends.|tend|tend to.
            F|The results ___ suggest a link between sleep and memory.|may;might;could;seem to|Hedging with modals.
            F|The problem seems to be getting ___. (bad)|worse|seem + to be + -ing.
            F|To some ___, I agree with you.|extent|to some extent.
            X|He seems that he is tired.|He seems to be tired.;It seems that he is tired.|One structure.
            X|There appear to be a problem.|There appears to be a problem.|Singular.
            X|People tend spending more online.|People tend to spend more online.|tend + to.
            X|It appears to me that seems wrong.|It seems wrong to me.;It appears to me that this is wrong.|One structure.
            X|She seems to have forget my name.|She seems to have forgotten my name.|forgotten.
            X|There seems to be many reasons.|There seem to be many reasons.|Plural → seem.
            X|The plan appears working.|The plan appears to be working.|appear + to be + -ing.
            X|Apparently that, he's resigned.|Apparently, he's resigned.|Apparently, + clause.
            M|Which sentence is the most cautious?|The results seem to suggest a link.|The results prove a link.|The results show a link clearly.|Hedging.
            M|Choose the correct sentence.|There appears to be a problem with your card.|There appear to be a problem with your card.|There appears being a problem with your card.|Singular.
            M|Choose the correct sentence.|Children tend to learn languages quickly.|Children tend learning languages quickly.|Children tend learn languages quickly.|tend + to.
            M|Choose the correct sentence.|He seems to have lost weight.|He seems to has lost weight.|He seems that he lost weight.|seem to have + past participle.
            M|'Apparently, the shop is closing.' What does 'apparently' show?|The speaker heard this from others.|The speaker is completely sure.|The speaker owns the shop.|Apparently = reported information.
            M|Which phrase means 'partly'?|to some extent|on the contrary|by far|to some extent.
            A|The new rules seem to be working well.
            A|There appears to be a problem with the engine.
            A|People tend to eat more in winter.
            A|It seems that the meeting has been cancelled.
            A|This is arguably the most important decision of your life.
            T|Rewrite with 'seems to'.|It seems that the price has gone up.|The price seems to have gone up.|seem to have.
            T|Rewrite with 'There appears to be'.|I think there's a mistake in the report.|There appears to be a mistake in the report.|There appears to be.
            T|Rewrite with 'tend to'.|Older people usually go to bed earlier.|Older people tend to go to bed earlier.|tend to.
            T|Rewrite with 'It seems that'.|Apparently, nobody saw the accident.|It seems that nobody saw the accident.|It seems that.
            T|Make it more cautious with 'may'.|This proves that the drug works.|This may suggest that the drug works.;This may show that the drug works.|Modal hedging.
            T|Rewrite with 'appears to have'.|It looks as if he has left.|He appears to have left.|appear to have.
            C|Politely tell a customer you think there's a problem with their payment.|There appears to be a problem with your payment.;There seems to be a problem with your payment.|Hedging.
            C|Write a careful conclusion: the data suggest that exercise might improve mood.|The data seem to suggest that exercise may improve mood.;The results suggest that exercise may improve mood.|Hedging.
            C|Say that, generally, students prefer online classes, using 'tend to'.|Students tend to prefer online classes.|tend to.
            O|Put the report conclusion in order.|The survey results seem to show a clear pattern.;Younger employees tend to prefer working from home.;However, there appears to be less agreement among older staff.;It may therefore be useful to offer flexible options.|Finding, detail, contrast, cautious recommendation.
            W|Write two cautious sentences using 'seem to' and 'tend to'.|The new manager seems to be very friendly. People tend to be happier when the weather is good.|15
            W|Write a polite complaint using 'There appears to be'.|There appears to be a mistake on my electricity bill.|8
            W|Write a sentence using 'arguably' or 'to some extent'.|Cricket is arguably the most popular sport in India.|7
            """),
        B2Topic("gr-b2-spoken-discourse-markers", 79, spokenMarkers, "Actually, I've changed my mind. Anyway, let's get back to work.", """
            F|I thought he was Spanish. ___, he's Italian.|Actually;In fact|actually = correction.
            F|___, I'd better go. I'll call you tomorrow.|Anyway|Anyway = ending a conversation.
            F|By the ___, did you hear about Neha's new job?|way|By the way = new topic.
            F|As I was ___, the meeting starts at three.|saying|Returning after an interruption.
            F|The hotel was expensive. ___ you, the view was amazing.|Mind|Mind you = adding a different point.
            F|It rained all week. ___, we had a good time.|Still;Anyway|Still = despite that.
            F|I'm not sure I can come. ___, I'll try.|Anyway;Still|Anyway.
            F|Do you know Ravi? — ___, he's my cousin!|Actually|Surprising information.
            F|___, where was I? Oh yes, the budget.|Anyway|Returning to the topic.
            F|The car is old. Mind ___, it's never broken down.|you|Mind you.
            F|By the ___, your phone was ringing earlier.|way|By the way.
            F|I didn't like the film. ___, the music was good.|Still;Mind you|Adding a positive.
            X|By the way, as I was saying, the meeting is at three.|As I was saying, the meeting is at three.|Choose one marker.
            X|Anyway that, I'll call you tomorrow.|Anyway, I'll call you tomorrow.|No 'that'.
            X|Mind, the food was cheap.|Mind you, the food was cheap.|Mind YOU.
            X|By way, did you see the match?|By the way, did you see the match?|By THE way.
            X|As I said you, the meeting is at three.|As I was saying, the meeting is at three.;As I said, the meeting is at three.|As I said / As I was saying.
            X|In fact actually, I was right.|In fact, I was right.;Actually, I was right.|One marker.
            X|Still though, it was fun.|Still, it was fun.;It was fun, though.|One marker.
            X|Actually, yes, I fully agree as you said, exactly.|Yes, I fully agree.|Don't pile up markers.
            M|Which marker introduces a new, less important topic?|By the way|As I was saying|Mind you|By the way.
            M|'I thought it was Tuesday. Actually, it's Wednesday.' What does 'actually' do?|corrects information|ends the conversation|adds a reason|actually = correction.
            M|Which marker returns to the main topic?|Anyway|By the way|Incidentally|Anyway.
            M|'The flat is small. Mind you, it's very cheap.' What does 'mind you' do?|adds a different, balancing point|changes the topic completely|asks a question|Mind you.
            M|Which marker is used after an interruption?|As I was saying|By the way|Actually|As I was saying.
            M|'It was a long day. Still, I enjoyed it.' What does 'still' mean here?|despite that|again|quietly|Still = despite that.
            A|Actually, I don't think that's right.
            A|Anyway, let's get back to the main point.
            A|By the way, have you seen my umbrella?
            A|The food was spicy. Mind you, it was delicious.
            A|As I was saying, we need more volunteers.
            T|Add 'Actually' to correct the information.|I thought the shop opened at nine. It opens at ten.|I thought the shop opened at nine. Actually, it opens at ten.|actually.
            T|Add 'By the way' to change the topic.|That's great news about your exam. Did you call your grandmother?|That's great news about your exam. By the way, did you call your grandmother?|By the way.
            T|Add 'Anyway' to end the conversation.|It's been great talking to you. I have to go now.|It's been great talking to you. Anyway, I have to go now.|Anyway.
            T|Add 'Mind you' to add a balancing point.|The hotel was far from the beach. It was very quiet.|The hotel was far from the beach. Mind you, it was very quiet.|Mind you.
            T|Add 'As I was saying' after the interruption.|Sorry about that phone call. The plan is to leave at six.|Sorry about that phone call. As I was saying, the plan is to leave at six.|As I was saying.
            T|Add 'Still' to show something positive despite a problem.|The trip was very expensive. It was worth it.|The trip was very expensive. Still, it was worth it.|Still.
            C|Your friend thinks you're from Delhi, but you're from Lucknow. Correct her.|Actually, I'm from Lucknow.|actually.
            C|You want to mention, in the middle of a chat, that a parcel came for your flatmate.|By the way, a parcel came for you.;By the way, there's a parcel for you.|By the way.
            C|After a long phone chat, you need to finish and go.|Anyway, I'd better go.;Anyway, I have to go now.;Anyway, I'll let you go.|Anyway.
            O|Put the conversation in order.|So, as I was saying, the trip is on Friday.;By the way, did you book the hotel?;Actually, I haven't had time yet.;Anyway, I'll do it tonight.|Return, new topic, correction, ending.
            W|Write two short exchanges using 'Actually' and 'By the way'.|I thought you didn't like coffee. Actually, I love it. By the way, are you free tomorrow?|14
            W|Write a sentence using 'Mind you'.|The restaurant was crowded. Mind you, the food was excellent.|8
            W|Write a sentence ending a conversation politely with 'Anyway'.|Anyway, I won't keep you. Have a good evening!|7
            """),
        B2Topic("gr-b2-formal-informal-grammar", 80, register, "We regret to inform you... There has been a significant increase in demand.", """
            F|Formal: The meeting has been ___ until next week. (put off)|postponed|put off → postpone.
            F|Formal: We will ___ the matter immediately. (look into)|investigate|look into → investigate.
            F|Formal: There has been a significant ___ in prices. (prices went up)|increase;rise|Nominalisation.
            F|Formal: I ___ like to enquire about the position. (want)|would|I would like to.
            F|Formal: Mistakes ___ made. (We made mistakes.)|were|Passive for an objective tone.
            F|Formal: We ___ not accept late applications. (don't)|do|No contractions.
            F|Formal: The police are trying to ___ the cause of the fire. (find out)|discover;determine;establish|find out → discover.
            F|Formal: The ___ was made to close the factory. (They decided)|decision|Nominalisation.
            F|Formal: Prices ___ by ten per cent last year. (went up)|increased;rose|go up → increase.
            F|Formal: ___, the costs were higher than expected. (also)|Furthermore;Moreover;In addition|Formal linker.
            F|Formal: We ___ to inform you that your application was unsuccessful. (are sorry)|regret|regret to inform.
            F|Formal: Please ___ the form and return it by Friday. (fill in)|complete|fill in → complete.
            X|We're gonna look into the problem. (formal email)|We will investigate the problem.;We are going to investigate the problem.|Formal register.
            X|The prices went up a lot. (formal report)|Prices increased significantly.;There was a significant increase in prices.|Formal register.
            X|Hi Sir, I want to know about the job. (formal letter)|Dear Sir or Madam, I would like to enquire about the position.;Dear Sir, I would like to enquire about the job.|Formal register.
            X|Thanks a lot for your help, mate. (formal letter)|Thank you very much for your assistance.;Thank you very much for your help.|Formal register.
            X|We can't give you a refund. (formal reply)|We are unable to offer you a refund.;We cannot give you a refund.;We are unable to give you a refund.|Formal register.
            X|They found out that the data was wrong. (report)|It was discovered that the data was incorrect.;They discovered that the data was incorrect.|Formal register.
            X|Lots of people complained. (report)|A large number of people complained.;Many people complained.|Formal register.
            X|Get back to me ASAP. (formal email)|I look forward to hearing from you at your earliest convenience.;Please reply as soon as possible.|Formal register.
            M|Which sentence is the most formal?|The event has been postponed due to unforeseen circumstances.|We've put off the event 'cause something came up.|The event's off, sorry!|Formal register.
            M|Which verb is a formal equivalent of 'find out'?|discover|look up|get to know|find out → discover.
            M|Which is an example of nominalisation?|There was a decrease in sales.|Sales went down.|Sales fell a lot.|Noun instead of verb.
            M|Which ending is suitable for a formal letter to an unknown person?|Yours faithfully|Cheers|Lots of love|Yours faithfully.
            M|Which sentence uses the passive for an objective, formal tone?|The decision was taken to reduce costs.|We decided to cut costs.|They cut costs, you know.|Passive.
            M|Which is the formal version of 'We're sorry, but we can't help'?|Unfortunately, we are unable to assist you.|Sorry, can't help!|We're not gonna help, sorry.|Formal register.
            A|We regret to inform you that the course has been cancelled.
            A|There has been a sharp increase in demand.
            A|The matter is currently being investigated.
            A|I would like to enquire about your services.
            A|Furthermore, the costs exceeded our budget.
            T|Rewrite formally.|We're looking into your complaint.|We are investigating your complaint.;Your complaint is being investigated.|Formal register.
            T|Rewrite formally with a noun.|The number of tourists went up a lot.|There was a significant increase in the number of tourists.|Nominalisation.
            T|Rewrite formally with the passive.|We made a mistake with your order.|A mistake was made with your order.|Passive.
            T|Rewrite formally.|Can you send me the info?|Could you please send me the information?;I would be grateful if you could send me the information.|Formal request.
            T|Rewrite formally.|We put off the meeting because the boss was ill.|The meeting was postponed due to the manager's illness.;The meeting was postponed because the manager was ill.|Formal register.
            T|Rewrite informally.|I would be grateful if you could reply at your earliest convenience.|Please get back to me soon.;Can you reply soon?;Please reply when you can.|Informal register.
            C|Write the formal first line of a complaint email to a company.|I am writing to complain about the service I received.;I am writing to complain about my recent order.|Formal register.
            C|Report formally that sales went down by twenty per cent.|Sales decreased by twenty per cent.;There was a twenty per cent decrease in sales.;Sales fell by twenty per cent.|Formal register.
            C|Write a formal sentence saying a train is late because of a technical problem.|The train has been delayed due to a technical problem.;The train is delayed owing to a technical fault.|Formal register.
            O|Put the formal email in order.|To the Admissions Office, Shri Ram College,;I am writing to enquire about the evening courses advertised on your website.;I would be grateful if you could send me details of the fees.;I look forward to hearing from you.;Yours faithfully, Arjun Mehta|Greeting, purpose, request, closing line, ending.
            W|Write two formal sentences for a business report using a passive and a noun phrase.|A new system was introduced in March. There has been a significant improvement in customer satisfaction.|13
            W|Rewrite this informally for a friend: 'I regret to inform you that I am unable to attend.'|Sorry, I can't make it.|4
            W|Write a formal sentence asking for information.|I would be grateful if you could send me more information about the course.|11
            """),
    )
}
