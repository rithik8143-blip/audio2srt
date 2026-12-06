package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section D (syllabus 29–36): passive and causative (beyond the B1 passive topics). */
internal object B2GrammarPassive {

    private val advancedForms = rule("b2-passive-continuous-perfect-modal", "Passive: continuous and perfect modal forms", B2, TENSES,
        "The passive can be used in continuous tenses and with modal + have been, for actions in progress and guesses or criticism about the past.",
        """
        Present continuous passive: is / are being + past participle. The road is being repaired.
        Past continuous passive: was / were being + past participle. I felt I was being followed.
        Modal perfect passive: modal + have been + past participle.
        My bag must have been stolen. (deduction) / You should have been told. (criticism) / It could have been lost in the post. (possibility)
        """,
        listOf("A new hospital is being built near the station.", "The suspects were being questioned when the lawyer arrived.", "The windows must have been left open.", "The report should have been finished yesterday."),
        listOf("The bridge is been repaired." to "Continuous passive: is being repaired.",
            "My wallet must have stolen." to "Passive: must have been stolen.",
            "We should have been tell earlier." to "Past participle: should have been told."),
        "News, reports, describing work in progress, explaining what probably happened.",
        "is / was being + past participle · modal + have been + past participle.")

    private val itIsSaid = rule("b2-it-is-said-that", "Impersonal passive: It is said that...", B2, TENSES,
        "Use It + passive reporting verb + that to report what people in general say, think or believe, without saying who.",
        """
        It is said / thought / believed / expected / reported / known that + clause.
        It is believed that the painting is worth millions.
        Past: It was reported that the minister had resigned.
        Common verbs: say, think, believe, expect, report, know, claim, estimate, understand, consider.
        Very common in news, reports and academic writing.
        """,
        listOf("It is said that the castle is haunted.", "It is expected that prices will rise.", "It was reported that two people were injured.", "It is estimated that a million people visited the festival."),
        listOf("It says that the castle is haunted." to "Passive reporting: It is said that the castle is haunted.",
            "It is believe that he is innocent." to "Past participle: It is believed that...",
            "It was reported the minister resigned yesterday that." to "Word order: It was reported that the minister had resigned."),
        "News articles, formal reports, essays, describing beliefs and legends.",
        "It is said / believed / expected that + clause = people say / believe / expect.")

    private val personalPassive = rule("b2-he-is-said-to", "Personal passive: He is said to be / to have done", B2, TENSES,
        "Another way to report beliefs: subject + passive reporting verb + to-infinitive.",
        """
        subject + is said / thought / believed / reported + to + verb (same time): He is said to be very rich.
        to be + -ing (in progress now): The company is reported to be planning job cuts.
        to have + past participle (earlier): The thief is believed to have escaped through the window.
        Compare: It is said that he lives in Paris. = He is said to live in Paris.
        """,
        listOf("The film is expected to break box-office records.", "She is thought to be the best player in the country.", "The ship is believed to have sunk in 1912.", "The government is reported to be considering new laws."),
        listOf("He is said that he is rich." to "Use one structure: He is said to be rich / It is said that he is rich.",
            "The thieves are believed to escape yesterday." to "Earlier action: are believed to have escaped.",
            "She is thought be the best." to "to-infinitive: She is thought to be the best."),
        "News reports, biographies, describing rumours and reputations.",
        "He is said to be (now) · to be doing (in progress) · to have done (earlier).")

    private val passiveInfGer = rule("b2-passive-infinitive-gerund", "Passive infinitive and passive -ing", B2, TENSES,
        "After verbs and prepositions that take an infinitive or -ing form, we can use passive forms.",
        """
        Passive infinitive: to be + past participle. I want to be told the truth. / This form needs to be signed.
        Passive -ing: being + past participle. I hate being interrupted. / She's afraid of being left alone.
        Perfect passive infinitive: to have been + past participle. He seems to have been injured.
        Perfect passive -ing (formal): having been + past participle. Having been warned, we took an umbrella.
        """,
        listOf("Everyone likes to be appreciated.", "He's worried about being fired.", "The work has to be finished by Friday.", "I remember being taken to the zoo as a child."),
        listOf("I don't like to be interrupt." to "Past participle: to be interrupted.",
            "She hates been criticised." to "-ing form: She hates being criticised.",
            "This letter needs to sign today." to "Passive: needs to be signed."),
        "Talking about feelings and preferences, workplace instructions, formal writing.",
        "to be done (infinitive) · being done (-ing) · to have been done (perfect).")

    private val getPassive = rule("b2-get-passive", "The get passive", B2, TENSES,
        "In informal English, get + past participle is often used instead of be, especially for unexpected, unwanted or changing situations.",
        """
        get + past participle: My phone got stolen on the train. / He got promoted last month.
        Common: get hurt, get lost, get caught, get married, get dressed, get invited, get fired, get paid, get broken.
        Questions and negatives use do / did: Did you get invited? / I didn't get paid.
        The get passive is usually about actions or events, not states: The house is owned by my uncle. (NOT gets owned)
        """,
        listOf("Our car got damaged in the storm.", "She got promoted after only a year.", "Did anyone get hurt?", "I got caught in the rain."),
        listOf("My bike got steal last night." to "Past participle: got stolen.",
            "Did you got paid?" to "did + base verb: Did you get paid?",
            "This flat gets owned by my aunt." to "States use be: This flat is owned by my aunt."),
        "Everyday stories, accidents, work news, informal conversation.",
        "get + past participle = informal passive for events (often unexpected).")

    private val causativeAdv = rule("b2-causative-get-have-someone", "Causative: have someone do, get someone to do, have something stolen", B2, CLAUSES,
        "The causative shows that we arrange for someone else to do something, or that something (often bad) happened to us.",
        """
        have + person + base verb: I'll have the receptionist call you a taxi.
        get + person + to + verb: I got my brother to fix my laptop. (persuaded him)
        get + object + past participle (informal causative): We need to get the car serviced.
        have / get + object + past participle for bad experiences: She had her bag stolen on the bus. (she didn't arrange it)
        """,
        listOf("I'll have my assistant send you the details.", "Can you get someone to check the wiring?", "We're getting the kitchen redone next month.", "He had his phone stolen at the station."),
        listOf("I got my friend help me." to "get + person + TO: I got my friend to help me.",
            "I'll have the mechanic to look at it." to "have + person + base verb: have the mechanic look at it.",
            "She had stolen her purse." to "Bad experience: She had her purse stolen."),
        "Arranging services, delegating at work, describing crimes and accidents.",
        "have someone do · get someone to do · have / get something done · have something stolen.")

    private val twoObjects = rule("b2-passive-two-objects-prepositions", "Passive with two objects and with prepositional verbs", B2, TENSES,
        "Verbs like give, send, offer, show, tell have two objects, so they have two possible passives. Verbs with prepositions keep the preposition in the passive.",
        """
        Active: They gave me a prize. → I was given a prize. (more common: the person is the subject) / A prize was given to me.
        Similar verbs: offer, send, show, tell, teach, lend, promise, award, pay.
        Prepositional verbs keep the preposition at the end: Someone looked after the children. → The children were looked after.
        Other examples: be laughed at, be listened to, be paid for, be talked about, be dealt with, be referred to.
        """,
        listOf("I was offered a job in Dubai.", "We were shown around the factory.", "The baby was looked after by her grandmother.", "Your complaint will be dealt with immediately."),
        listOf("I was given to a present." to "Person as subject: I was given a present.",
            "The problem was dealt." to "Keep the preposition: The problem was dealt with.",
            "He doesn't like being laughed." to "Keep the preposition: being laughed at."),
        "Formal letters, describing awards and job offers, customer service.",
        "I was given / offered / told... · keep the preposition: was looked after, was dealt with.")

    private val needDoing = rule("b2-need-doing", "need doing, need to be done, want doing", B2, TENSES,
        "We can use need + -ing (or need to be + past participle) with a passive meaning: something should be done.",
        """
        need + -ing: The car needs washing. (= needs to be washed)
        need to be + past participle (same meaning): The car needs to be washed.
        require + -ing (formal): The building requires repairing.
        want + -ing (informal, British): Your hair wants cutting.
        Don't mix them: NOT The car needs to washing / needs be washed.
        """,
        listOf("The grass needs cutting.", "These shirts need to be ironed.", "The roof needs repairing before the monsoon.", "Your shoes want cleaning."),
        listOf("The walls need to painting." to "need + -ing / need to be + past participle: need painting.",
            "The form needs be signed." to "need TO be: needs to be signed.",
            "My bike needs to repair." to "Passive meaning: needs repairing / needs to be repaired."),
        "Home repairs, maintenance at work, telling people what has to be done.",
        "need + -ing = need to be done.")

    val rules = listOf(advancedForms, itIsSaid, personalPassive, passiveInfGer, getPassive, causativeAdv, twoObjects, needDoing)

    val topics = listOf(
        B2Topic("gr-b2-passive-continuous-perfect-modal", 29, advancedForms, "The road is being repaired. My bag must have been stolen.", """
            F|A new flyover ___ being built near our office.|is|is being + past participle.
            F|I had the feeling I was ___ followed.|being|was being + past participle.
            F|My wallet must have ___ (steal) on the bus.|been stolen|must have been + past participle.
            F|You should have ___ (tell) about the change earlier.|been told|should have been + past participle.
            F|The parcel could have ___ (send) to the wrong address.|been sent|could have been.
            F|The suspects ___ being questioned when the lawyer arrived.|were|were being + past participle.
            F|The kitchen is ___ painted, so we're eating in the garden.|being|Continuous passive.
            F|The accident might have ___ (cause) by bad weather.|been caused|might have been.
            F|The fire can't have ___ (start) deliberately.|been started|can't have been.
            F|Our flat ___ being cleaned at the moment.|is|Present continuous passive.
            F|The tickets ought to have ___ (book) weeks ago.|been booked|ought to have been.
            F|While the car was ___ (repair), I took the bus.|being repaired|was being repaired.
            X|The bridge is been repaired.|The bridge is being repaired.|is being.
            X|My wallet must have stolen.|My wallet must have been stolen.|Passive: have been.
            X|We should have been tell earlier.|We should have been told earlier.|Past participle.
            X|The house was being build when we visited.|The house was being built when we visited.|built.
            X|The letter might been lost.|The letter might have been lost.|have been.
            X|The road is repairing this week.|The road is being repaired this week.|Passive meaning.
            X|The match could have be cancelled.|The match could have been cancelled.|been.
            X|The patients are being treat by volunteers.|The patients are being treated by volunteers.|treated.
            M|Choose the correct sentence.|The new library is being built.|The new library is building.|The new library is been built.|is being + past participle.
            M|'The window must have been broken by the storm.' How sure is the speaker?|almost sure|not sure|sure it didn't happen|must have been = deduction.
            M|Choose the correct sentence.|The project should have been finished last week.|The project should have finished by someone last week.|The project should been finished last week.|should have been + past participle.
            M|Which sentence describes an action in progress?|The streets are being cleaned.|The streets have been cleaned.|The streets were cleaned.|Continuous passive.
            M|Choose the correct sentence.|I felt that I was being watched.|I felt that I was watching by someone.|I felt that I was been watched.|was being + past participle.
            M|'The email may have been deleted.' This means:|Possibly someone deleted it.|Someone definitely deleted it.|It will be deleted.|may have been = possibility.
            A|The museum is being renovated this year.
            A|My suitcase must have been put on the wrong plane.
            A|The road was being widened when we drove past.
            A|You should have been warned about the risks.
            A|The money could have been stolen by anyone.
            T|Rewrite in the passive.|Workers are repairing the bridge.|The bridge is being repaired.;The bridge is being repaired by workers.|Continuous passive.
            T|Rewrite in the passive.|Someone must have taken my bike.|My bike must have been taken.|Modal perfect passive.
            T|Rewrite in the passive.|They should have told us about the delay.|We should have been told about the delay.|should have been.
            T|Rewrite in the passive.|The police were interviewing the witnesses.|The witnesses were being interviewed.;The witnesses were being interviewed by the police.|Past continuous passive.
            T|Rewrite in the passive.|Someone might have sent the invitation to the wrong person.|The invitation might have been sent to the wrong person.|might have been.
            T|Rewrite in the passive.|They can't have cancelled the concert.|The concert can't have been cancelled.|can't have been.
            C|Your laptop is at the repair shop right now. Explain.|My laptop is being repaired.;My laptop is being repaired at the moment.|Continuous passive.
            C|Your bag isn't where you left it. Guess with 'must'.|My bag must have been stolen.;My bag must have been taken.;My bag must have been moved.|must have been.
            C|Nobody told you about the meeting. Complain.|I should have been told about the meeting.;We should have been told about the meeting.|should have been.
            O|Put the news report in order.|A historic temple in Hampi is being restored.;The work is being paid for by an international charity.;Parts of the temple were damaged in an earthquake.;It is hoped that the work will be finished by next year.|Event, funding, background, hope.
            W|Write two sentences about building work in your town using the continuous passive.|A new metro station is being built near my college. The main road is being widened.|13
            W|Write a sentence guessing what happened, with a modal perfect passive.|The cake must have been eaten by the dog.|7
            W|Write a sentence criticising a past action with 'should have been'.|The problem should have been reported to the manager.|7
            """),
        B2Topic("gr-b2-it-is-said-that", 30, itIsSaid, "It is said that the castle is haunted.", """
            F|It is ___ that the old fort is haunted.|said;believed;thought|It is said that...
            F|It is ___ that prices will rise by ten per cent.|expected;thought;believed|It is expected that...
            F|It ___ reported that two people were injured.|was|Past: It was reported that.
            F|It is believed ___ the painting is worth millions.|that|It is believed that.
            F|It is ___ that a million people visited the festival.|estimated;thought;believed|It is estimated that.
            F|It is widely ___ that exercise reduces stress.|known;accepted;believed|It is widely known that.
            F|It ___ thought that the virus came from bats.|is;was|It is thought that.
            F|It has been ___ that the company will close two factories.|announced;reported;said|Present perfect passive.
            F|It is ___ that the new airport will create 5,000 jobs.|hoped;expected;claimed|It is hoped that.
            F|It was ___ that the minister had lied.|claimed;alleged;reported|It was claimed that.
            F|It is generally ___ that the economy is improving.|agreed;thought;believed|It is generally agreed that.
            F|It ___ understood that the talks will continue tomorrow.|is|It is understood that.
            X|It says that the castle is haunted.|It is said that the castle is haunted.|Passive reporting.
            X|It is believe that he is innocent.|It is believed that he is innocent.|Past participle.
            X|It was reporting that the President was ill.|It was reported that the President was ill.|Passive.
            X|Is said that the city was founded in 1500.|It is said that the city was founded in 1500.|It is said that.
            X|It is expected the prices that will rise.|It is expected that prices will rise.;It is expected that the prices will rise.|Word order.
            X|It thinks that the river is polluted.|It is thought that the river is polluted.|Passive.
            X|It was announce that the school would close.|It was announced that the school would close.|announced.
            X|It is estimated what 200 people died.|It is estimated that 200 people died.|that.
            M|Choose the correct sentence.|It is said that the lake has healing powers.|It says that the lake has healing powers by people.|It is saying that the lake has healing powers.|It is said that.
            M|Where are you most likely to read 'It is believed that...'?|in a news report|in a text message to a friend|on a shopping list|Formal / news style.
            M|'It is thought that the treasure is under the church.' Who thinks so?|people in general|the writer only|the treasure|Impersonal passive.
            M|Choose the correct sentence.|It was reported that the flight had been delayed.|It was reported the flight had delayed that.|It reported that the flight had been delayed.|It was reported that.
            M|Choose the correct sentence.|It is expected that the new law will reduce crime.|It expects that the new law will reduce crime.|It is expecting the new law reduce crime.|It is expected that.
            M|Which verb can NOT follow 'It is ... that' in this structure?|go|said|believed|go is not a reporting verb.
            A|It is said that the temple is over a thousand years old.
            A|It is believed that the thieves escaped by car.
            A|It was reported that the river had flooded several villages.
            A|It is expected that the new bridge will open next year.
            A|It is estimated that half the population lives in cities.
            T|Rewrite with 'It is said that'.|People say that the house is haunted.|It is said that the house is haunted.|Impersonal passive.
            T|Rewrite with 'It is believed that'.|Experts believe that the vase is Chinese.|It is believed that the vase is Chinese.|It is believed that.
            T|Rewrite with 'It was reported that'.|The newspapers reported that the actor had married.|It was reported that the actor had married.|Past.
            T|Rewrite with 'It is expected that'.|Everyone expects that the team will win.|It is expected that the team will win.|It is expected that.
            T|Rewrite with 'It is estimated that'.|Scientists estimate that the glacier will disappear by 2100.|It is estimated that the glacier will disappear by 2100.|It is estimated that.
            T|Rewrite with 'It is thought that'.|People think that the fire started in the kitchen.|It is thought that the fire started in the kitchen.|It is thought that.
            C|Write a news sentence: people believe the missing boy is safe.|It is believed that the missing boy is safe.|It is believed that.
            C|Write a formal sentence: experts estimate that 10,000 birds visit the lake every winter.|It is estimated that 10,000 birds visit the lake every winter.|It is estimated that.
            C|Write a sentence for a guidebook: people say that the well never dries up.|It is said that the well never dries up.|It is said that.
            O|Put the news report in order.|A rare tiger has been seen near a village in Assam.;It is thought that the animal came from the national park.;It is believed that it is looking for food.;Villagers have been told to stay indoors at night.|Event, origin, reason, advice.
            W|Write two sentences about a local legend or belief using 'It is said that' and 'It is believed that'.|It is said that the old banyan tree grants wishes. It is believed that it was planted by a king.|17
            W|Write a news-style sentence with 'It was reported that'.|It was reported that the train had been delayed by four hours.|10
            W|Write a sentence about a prediction with 'It is expected that'.|It is expected that petrol prices will fall next month.|8
            """),
        B2Topic("gr-b2-he-is-said-to", 31, personalPassive, "He is said to be very rich. The ship is believed to have sunk in 1912.", """
            F|He is said to ___ (be) the richest man in the city.|be|is said to + verb.
            F|The thief is believed to ___ (escape) through the back window.|have escaped|to have + past participle (earlier).
            F|The company is reported to be ___ (plan) job cuts.|planning|to be + -ing (in progress).
            F|She is thought ___ be the best player in the country.|to|is thought to.
            F|The film is expected to ___ (break) box-office records.|break|is expected to + verb.
            F|The ship is believed to ___ (sink) in a storm in 1890.|have sunk|Earlier event.
            F|The minister is ___ to have resigned this morning.|reported;said;believed|is reported to have.
            F|The temple is said ___ have been built in the tenth century.|to|to have been + past participle.
            F|The singer is rumoured to be ___ (work) on a new album.|working|to be + -ing.
            F|The castle is said to ___ haunted.|be|to be + adjective.
            F|Ten people are known to ___ (die) in the earthquake.|have died|to have + past participle.
            F|The suspect is thought to be ___ (hide) in the forest.|hiding|to be + -ing.
            X|He is said that he is rich.|He is said to be rich.;It is said that he is rich.|Use one structure.
            X|The thieves are believed to escape yesterday.|The thieves are believed to have escaped yesterday.|Earlier: to have + past participle.
            X|She is thought be the best.|She is thought to be the best.|to-infinitive.
            X|The company is reported to planning cuts.|The company is reported to be planning cuts.|to be + -ing.
            X|The bridge is said to have build in 1850.|The bridge is said to have been built in 1850.|Passive: to have been built.
            X|He is believed to has left the country.|He is believed to have left the country.|to have.
            X|The actress is say to be very kind.|The actress is said to be very kind.|said.
            X|The animals are thought to have been escaping last night.|The animals are thought to have escaped last night.|Completed action: to have escaped.
            M|Choose the correct sentence.|The house is said to be over 300 years old.|The house is said that it is over 300 years old.|The house is said being over 300 years old.|is said to be.
            M|'He is believed to have left the country.' When did he leave?|before now|now|in the future|to have + past participle = earlier.
            M|Which sentence means 'People say that she is working on a new book'?|She is said to be working on a new book.|She is said to work on a new book yesterday.|She is said to have work on a new book.|to be + -ing.
            M|Choose the correct sentence.|The fire is thought to have started in the kitchen.|The fire is thought to start in the kitchen yesterday.|The fire is thought to started in the kitchen.|to have + past participle.
            M|Which pair has the same meaning?|It is said that he lives in Goa. / He is said to live in Goa.|It is said that he lives in Goa. / He said to live in Goa.|He is said to live in Goa. / He says he lives in Goa.|Two reporting structures.
            M|Choose the correct sentence.|The painting is believed to have been stolen in 1990.|The painting is believed to be stolen in 1990.|The painting is believed to have stolen in 1990.|to have been + past participle.
            A|She is said to be a brilliant cook.
            A|The thieves are believed to have fled the country.
            A|The president is reported to be considering a new plan.
            A|The waterfall is thought to be the highest in India.
            A|The fort is said to have been built by a queen.
            T|Rewrite starting with 'He'.|It is said that he speaks seven languages.|He is said to speak seven languages.|is said to + verb.
            T|Rewrite starting with 'The prisoner'.|It is believed that the prisoner escaped last night.|The prisoner is believed to have escaped last night.|to have + past participle.
            T|Rewrite starting with 'The company'.|It is reported that the company is planning to move.|The company is reported to be planning to move.|to be + -ing.
            T|Rewrite starting with 'The statue'.|It is thought that the statue was made in the 12th century.|The statue is thought to have been made in the 12th century.|to have been + past participle.
            T|Rewrite starting with 'It'.|The singer is said to be very shy.|It is said that the singer is very shy.|It is said that.
            T|Rewrite starting with 'The new drug'.|People expect that the new drug will save thousands of lives.|The new drug is expected to save thousands of lives.|is expected to.
            C|Write about a famous chef: people say that he has a secret recipe.|He is said to have a secret recipe.;The chef is said to have a secret recipe.|is said to.
            C|Write a news sentence: police believe the robbers left the city on Monday.|The robbers are believed to have left the city on Monday.|to have + past participle.
            C|Write a sentence: people think the old mansion is haunted.|The old mansion is thought to be haunted.|is thought to be.
            O|Put the article in order.|The village of Shani Shingnapur is said to be unique.;Its houses are believed to have no front doors.;The villagers are thought to trust their god to protect them.;Crime there is reported to be extremely rare.|Claim, detail, reason, result.
            W|Write two sentences about a famous person or place using 'is said to' and 'is believed to have'.|The Taj Mahal is said to be the most beautiful building in India. It is believed to have taken 22 years to build.|19
            W|Write a news sentence using 'is reported to be + -ing'.|The government is reported to be planning a new tax on sugary drinks.|11
            W|Write a sentence about a legend using 'is thought to have'.|The cave is thought to have been used by monks two thousand years ago.|11
            """),
        B2Topic("gr-b2-passive-infinitive-gerund", 32, passiveInfGer, "I want to be told the truth. I hate being interrupted.", """
            F|I want to ___ told the truth.|be|to be + past participle.
            F|She hates ___ (interrupt) when she's speaking.|being interrupted|being + past participle.
            F|This form needs to be ___ (sign) by your manager.|signed|to be + past participle.
            F|He's worried about ___ (fire).|being fired|preposition + being + past participle.
            F|Everyone likes to ___ (appreciate).|be appreciated|to be + past participle.
            F|I remember ___ (take) to the zoo as a child.|being taken|remember + being + past participle.
            F|The work has to be ___ (finish) by Friday.|finished|has to be + past participle.
            F|She avoided ___ (see) by hiding behind a car.|being seen|avoid + being + past participle.
            F|He seems to have ___ (injure) in the match.|been injured|to have been + past participle.
            F|I don't mind ___ (ask) for advice.|being asked|mind + being + past participle.
            F|The children expect to ___ given presents on their birthday.|be|expect to be.
            F|___ been warned about the traffic, we left early.|Having|Having been + past participle.
            X|I don't like to be interrupt.|I don't like to be interrupted.|Past participle.
            X|She hates been criticised.|She hates being criticised.;She hates being criticized.|being.
            X|This letter needs to sign today.|This letter needs to be signed today.|Passive.
            X|He's afraid of be left alone.|He's afraid of being left alone.|of + being.
            X|I expect to paid on Friday.|I expect to be paid on Friday.|to be + past participle.
            X|She enjoyed being take care of.|She enjoyed being taken care of.|taken.
            X|The rules must to be followed.|The rules must be followed.|must + be.
            X|He appears to have been stole.|He appears to have been robbed.;His car appears to have been stolen.|Correct participle and subject.
            M|Choose the correct sentence.|Nobody likes being laughed at.|Nobody likes been laughed at.|Nobody likes to laughed at.|being + past participle.
            M|Choose the correct sentence.|The documents need to be checked.|The documents need to check by someone.|The documents need be checked.|to be + past participle.
            M|Choose the correct sentence.|She was happy to be chosen for the team.|She was happy to chosen for the team.|She was happy being choose for the team.|to be + past participle.
            M|Choose the correct sentence.|I can't stand being kept waiting.|I can't stand to keep waiting by others.|I can't stand been kept waiting.|being + past participle.
            M|Which sentence is a perfect passive infinitive?|The car seems to have been damaged.|The car seems to be damage.|The car seems damaged to have.|to have been + past participle.
            M|Choose the correct sentence.|Having been told the news, she called her mother.|Having told the news, she called her mother by someone.|Been told the news, she called her mother having.|Having been + past participle.
            A|I don't like being told what to do.
            A|The application has to be submitted online.
            A|She was delighted to be invited to the wedding.
            A|He hates being photographed.
            A|The building seems to have been abandoned.
            T|Rewrite with a passive infinitive.|I'd like someone to remind me about the meeting.|I'd like to be reminded about the meeting.|to be + past participle.
            T|Rewrite with a passive -ing form.|She doesn't like it when people ignore her.|She doesn't like being ignored.|being + past participle.
            T|Rewrite with 'needs to be'.|Someone needs to clean this room.|This room needs to be cleaned.|needs to be.
            T|Rewrite with 'remember being'.|I remember that my grandmother took me to the temple.|I remember being taken to the temple by my grandmother.|remember being.
            T|Rewrite with 'seems to have been'.|It seems that someone has opened the letter.|The letter seems to have been opened.|to have been.
            T|Rewrite with 'Having been'.|We had been warned about the storm, so we stayed at home.|Having been warned about the storm, we stayed at home.|Having been.
            C|You want your colleagues to inform you of any changes. Say this.|I'd like to be informed of any changes.;I want to be told about any changes.;I'd like to be kept informed.|to be + past participle.
            C|Your brother hates it when people wake him up early.|He hates being woken up early.|being + past participle.
            C|Your passport application must be signed by a doctor. Explain.|My application has to be signed by a doctor.;The application needs to be signed by a doctor.|to be + past participle.
            O|Put the paragraph in order.|Most people want to be respected at work.;They hate being ignored in meetings.;They also expect to be paid fairly.;Above all, they want to be given a chance to grow.|Topic, detail, detail, conclusion.
            W|Write two sentences about what you like or dislike, using passive forms.|I love being surprised on my birthday. I don't like to be woken up early on Sundays.|14
            W|Write a sentence about something that needs to be done at work or home.|The reports need to be sent to the client by Friday.|9
            W|Write a sentence starting with 'Having been'.|Having been told about the delay, we went for a coffee.|9
            """),
        B2Topic("gr-b2-get-passive", 33, getPassive, "My phone got stolen. She got promoted.", """
            F|My phone ___ stolen on the train.|got|get + past participle.
            F|She got ___ (promote) after only a year.|promoted|got + past participle.
            F|Did anyone get ___ (hurt) in the accident?|hurt|get hurt.
            F|We got ___ (lose) in the old city.|lost|get lost.
            F|He got ___ (catch) cheating in the exam.|caught|get caught.
            F|Did you ___ invited to the party?|get|Question: Did you get...?
            F|I didn't ___ paid last month.|get|Negative: didn't get.
            F|They're getting ___ (marry) in December.|married|get married.
            F|My glasses got ___ (break) during the match.|broken|get broken.
            F|Be careful or you'll get ___ (bite) by the dog.|bitten|get bitten.
            F|Our flight got ___ (cancel) because of the fog.|cancelled;canceled|get cancelled.
            F|Hurry up and get ___ (dress)! We're late.|dressed|get dressed.
            X|My bike got steal last night.|My bike got stolen last night.|stolen.
            X|Did you got paid?|Did you get paid?|did + base verb.
            X|This flat gets owned by my aunt.|This flat is owned by my aunt.|States use be.
            X|He get fired last week.|He got fired last week.|Past: got.
            X|They got marry last year.|They got married last year.|married.
            X|I didn't got invited.|I didn't get invited.|didn't + get.
            X|Our car got damage in the flood.|Our car got damaged in the flood.|damaged.
            X|She is got promoted.|She got promoted.;She has got promoted.;She has been promoted.|got / has been.
            M|Which sentence is informal?|My laptop got stolen.|My laptop was stolen by unknown persons.|The laptop has been reported stolen.|get passive = informal.
            M|Choose the correct sentence.|Did he get injured?|Did he got injured?|Got he injured?|did + get.
            M|Which sentence can NOT use 'get'?|The house is owned by a bank.|He was promoted.|They were married in June.|States use be.
            M|Choose the correct sentence.|We got caught in a storm.|We got catch in a storm.|We get caught in a storm yesterday.|got caught.
            M|'She got fired.' What happened?|Someone fired her from her job.|She fired someone.|She started a fire.|get + past participle.
            M|Choose the correct sentence.|I hope you don't get lost.|I hope you don't get lose.|I hope you don't got lost.|get lost.
            A|My car got scratched in the car park.
            A|She got promoted to manager last year.
            A|Nobody got hurt in the fire.
            A|We got stuck in traffic for two hours.
            A|Did your letter get delivered?
            T|Rewrite with 'get'.|My bag was stolen at the station.|My bag got stolen at the station.|get passive.
            T|Rewrite with 'get'.|He was injured while playing football.|He got injured while playing football.|get passive.
            T|Make a question with 'get'.|You were invited to the wedding.|Did you get invited to the wedding?|did + get.
            T|Make it negative with 'get'.|I was paid for the extra hours.|I didn't get paid for the extra hours.|didn't get.
            T|Rewrite with 'get'.|Their flight was delayed by six hours.|Their flight got delayed by six hours.|get passive.
            T|Rewrite with 'be' (formal).|Two people got arrested after the match.|Two people were arrested after the match.|be passive.
            C|Tell a friend that someone took your umbrella at the café.|My umbrella got stolen at the café.;My umbrella got taken at the café.|get passive.
            C|Your cousin's company gave her a better position. Share the news.|My cousin got promoted.;My cousin got promoted at work.|get promoted.
            C|You were in a car accident but you're fine. Tell your mum.|Don't worry, I didn't get hurt.;I was in an accident, but I didn't get hurt.|didn't get hurt.
            O|Put the story in order.|Last Saturday was a disaster.;First, I got stuck in traffic on the way to the airport.;Then my flight got cancelled.;Finally, my suitcase got sent to the wrong city!|Topic, event, event, final event.
            W|Write two sentences about bad luck using the get passive.|My phone got broken when I dropped it. Then my bike got stolen outside the gym.|13
            W|Write a sentence about good news using the get passive.|My sister got accepted into a top university.|6
            W|Write a question to a friend using the get passive.|Did you get paid for all that overtime?|6
            """),
        B2Topic("gr-b2-causative-get-have-someone", 34, causativeAdv, "I got my brother to fix it. She had her bag stolen.", """
            F|I got my brother ___ fix my laptop.|to|get + person + to + verb.
            F|I'll have the receptionist ___ (call) you a taxi.|call|have + person + base verb.
            F|We need to get the car ___ (service).|serviced|get + object + past participle.
            F|She had her bag ___ (steal) on the bus.|stolen|have + object + past participle (bad experience).
            F|Can you get someone ___ check the wiring?|to|get someone to.
            F|The manager had his assistant ___ (book) the flights.|book|have + person + base verb.
            F|He had his car ___ (damage) in the storm.|damaged|Bad experience.
            F|I finally got my landlord ___ (repair) the tap.|to repair|get + person + to.
            F|We're having the kitchen ___ (redo) next month.|redone|have + object + past participle.
            F|They had their house ___ (break) into while they were away.|broken|Bad experience.
            F|I'll get my sister ___ (help) me with the move.|to help|get + person + to.
            F|Have the guests ___ (sign) the book when they arrive.|sign|have + person + base verb.
            X|I got my friend help me.|I got my friend to help me.|get + person + TO.
            X|I'll have the mechanic to look at it.|I'll have the mechanic look at it.|have + person + base verb.
            X|She had stolen her purse.|She had her purse stolen.|have + object + past participle.
            X|We got painted the house last year.|We got the house painted last year.|get + object + past participle.
            X|He had his wallet steal.|He had his wallet stolen.|stolen.
            X|Can you get him calling me back?|Can you get him to call me back?|get + person + to.
            X|I had my sister to cut my hair.|I had my sister cut my hair.|have + person + base verb.
            X|They had broken their car window.|They had their car window broken.|Bad experience word order.
            M|'I got my neighbour to water the plants.' This means:|I persuaded my neighbour to water them.|I watered my neighbour's plants.|My neighbour asked me to water them.|get + person + to.
            M|Choose the correct sentence.|I'll have the waiter bring the bill.|I'll have the waiter to bring the bill.|I'll have bring the waiter the bill.|have + person + base verb.
            M|'He had his phone stolen.' Did he arrange this?|No, it was a bad experience.|Yes, he paid someone.|He stole a phone.|Bad experience.
            M|Choose the correct sentence.|We need to get the roof repaired.|We need to get repaired the roof.|We need to get the roof repair.|get + object + past participle.
            M|Choose the correct sentence.|She got her son to clean his room.|She got her son clean his room.|She got her son cleaning his room yesterday.|get + person + to.
            M|Which sentence describes a service you arranged?|I had my eyes tested yesterday.|I had my eyes hurt yesterday.|I tested my eyes on myself.|have + object + past participle.
            A|I'll have my assistant send you the report.
            A|We got a plumber to fix the leak.
            A|She had her passport stolen in Rome.
            A|I need to get my laptop repaired.
            A|They had their wedding photos taken by a professional.
            T|Rewrite with 'get ... to'.|I persuaded my dad to lend me his car.|I got my dad to lend me his car.|get + person + to.
            T|Rewrite with 'have ... + base verb'.|I'll ask the hotel to call a taxi for you.|I'll have the hotel call a taxi for you.;I'll have the hotel call you a taxi.|have + person + base verb.
            T|Rewrite with 'had ... stolen'.|Someone stole her purse at the market.|She had her purse stolen at the market.|Bad experience.
            T|Rewrite with 'get ... done'.|A professional is going to clean our carpets.|We're going to get our carpets cleaned.;We are going to get our carpets cleaned.|get + object + past participle.
            T|Rewrite with 'had ... broken into'.|Burglars broke into their house last month.|They had their house broken into last month.|Bad experience.
            T|Rewrite with 'have ... + base verb'.|The teacher made the students write an essay.|The teacher had the students write an essay.|have + person + base verb.
            C|Your friend fixed your bike after you asked him many times. Say this.|I finally got my friend to fix my bike.;I got my friend to fix my bike.|get + person + to.
            C|Someone damaged your car while it was parked. Say this with 'had'.|I had my car damaged while it was parked.;I had my car damaged.|Bad experience.
            C|Tell a customer that your assistant will email them the details.|I'll have my assistant email you the details.|have + person + base verb.
            O|Put the story in order.|Last month, I had my wallet stolen on the metro.;I had to get the bank to cancel my cards.;Then I had new ones sent to my office.;Now I always keep my wallet in my front pocket.|Event, action, action, lesson.
            W|Write two sentences about things you got or had someone do for you.|I got my brother to drive me to the airport. I had a tailor make my wedding suit.|15
            W|Write a sentence about a bad experience using 'had ... + past participle'.|My uncle had his house flooded during the monsoon.|7
            W|Write a sentence about a service you need, using 'get ... done'.|I need to get my eyes tested before my driving test.|9
            """),
        B2Topic("gr-b2-passive-two-objects-prepositions", 35, twoObjects, "I was offered a job. The baby was looked after by her grandmother.", """
            F|I was ___ a job in Dubai last year.|offered|Person as subject of the passive.
            F|We were shown ___ the factory by the manager.|around;round|be shown around.
            F|The baby was looked ___ by her grandmother.|after|Keep the preposition.
            F|Your complaint will be dealt ___ immediately.|with|be dealt with.
            F|She was ___ a prize for her research.|awarded;given|be awarded.
            F|He doesn't like being laughed ___.|at|be laughed at.
            F|The students were ___ a short film about recycling.|shown|be shown.
            F|The issue was talked ___ at the meeting.|about|be talked about.
            F|I was told ___ the news by my sister.|about;of|be told about.
            F|The children were promised ___ ice cream after the trip.|an|be promised + object.
            F|The problem has been referred ___ the manager.|to|be referred to.
            F|We were ___ a discount because the room wasn't ready.|given;offered|be given.
            X|I was given to a present.|I was given a present.|Person as subject.
            X|The problem was dealt.|The problem was dealt with.|Keep the preposition.
            X|He doesn't like being laughed.|He doesn't like being laughed at.|Keep 'at'.
            X|She was offer a promotion.|She was offered a promotion.|offered.
            X|The children were looked by their aunt.|The children were looked after by their aunt.|look after.
            X|We were showed the new office.|We were shown the new office.|shown.
            X|The plan was talked by the committee.|The plan was talked about by the committee.|talk about.
            X|I was sent it a letter.|I was sent a letter.|One object only.
            M|Choose the most natural passive.|I was given a new laptop.|A new laptop was given me.|To me was given a new laptop.|Person as subject.
            M|Choose the correct sentence.|The patients are well looked after.|The patients are well looked.|The patients are looked well after them.|Keep the preposition.
            M|Choose the correct sentence.|Your request is being dealt with.|Your request is being dealt.|Your request is dealing with.|be dealt with.
            M|Choose the correct sentence.|She was told the truth.|She was told to the truth.|She told the truth by them.|be told + object.
            M|'He hates being stared at.' This means:|He hates it when people stare at him.|He stares at people.|He likes being looked at.|be stared at.
            M|Choose the correct sentence.|We were promised a refund.|We were promised to a refund.|A refund was promised us to.|be promised + object.
            A|I was offered a place at the university.
            A|The visitors were shown around the old palace.
            A|The matter will be looked into.
            A|She was given an award for bravery.
            A|The new teacher was listened to carefully.
            T|Rewrite in the passive, starting with 'I'.|They sent me the wrong order.|I was sent the wrong order.|Person as subject.
            T|Rewrite in the passive.|Someone will look after the children.|The children will be looked after.|Keep the preposition.
            T|Rewrite in the passive, starting with 'She'.|The company offered her a better salary.|She was offered a better salary.;She was offered a better salary by the company.|Person as subject.
            T|Rewrite in the passive.|The manager will deal with your complaint.|Your complaint will be dealt with by the manager.;Your complaint will be dealt with.|be dealt with.
            T|Rewrite in the passive, starting with 'We'.|The guide showed us the temple.|We were shown the temple.;We were shown the temple by the guide.|be shown.
            T|Rewrite in the passive.|Everyone laughed at his joke.|His joke was laughed at by everyone.|be laughed at.
            C|The university gave you a scholarship. Say this in the passive.|I was given a scholarship.;I was given a scholarship by the university.;I was awarded a scholarship.|Person as subject.
            C|Tell a customer that the team will look into their problem.|Your problem will be looked into.;Your problem will be dealt with.;Your problem is being looked into.|Prepositional verb passive.
            C|Nobody listened to your idea at the meeting. Complain.|My idea wasn't listened to.;My idea wasn't even listened to.|be listened to.
            O|Put the email in order.|Dear Ms Rao, thank you for contacting our customer service team.;We are sorry to hear about the late delivery.;Your complaint has been passed to our delivery team.;It will be dealt with within 48 hours.;You will also be offered a discount on your next order.|Greeting, thanks, action, timing, compensation.
            W|Write two sentences about something you were given or offered.|I was given a watch for my eighteenth birthday. Last year, I was offered a job in Hyderabad.|15
            W|Write a sentence using a prepositional verb in the passive.|The old people in our street are looked after by volunteers.|9
            W|Write a customer service sentence using 'will be dealt with'.|Your request will be dealt with as soon as possible.|8
            """),
        B2Topic("gr-b2-need-doing", 36, needDoing, "The grass needs cutting. These shirts need to be ironed.", """
            F|The grass needs ___ (cut).|cutting|need + -ing = needs to be done.
            F|These shirts need to be ___ (iron).|ironed|need to be + past participle.
            F|The roof needs ___ (repair) before the monsoon.|repairing|need + -ing.
            F|Your hair wants ___ (cut). (informal)|cutting|want + -ing.
            F|The car needs to ___ (wash).|be washed|need to be + past participle.
            F|This old building requires ___ (paint).|painting|require + -ing.
            F|The plants need ___ (water) every day.|watering|need + -ing.
            F|The report needs ___ be checked before we send it.|to|need to be.
            F|My shoes need ___ (clean).|cleaning|need + -ing.
            F|The tyres need ___ (change).|changing|need + -ing.
            F|The windows need to be ___ (open) to let air in.|opened|need to be + past participle.
            F|This sauce needs ___ (stir) all the time.|stirring|need + -ing.
            X|The walls need to painting.|The walls need painting.;The walls need to be painted.|need + -ing / need to be + past participle.
            X|The form needs be signed.|The form needs to be signed.|needs TO be.
            X|My bike needs to repair.|My bike needs repairing.;My bike needs to be repaired.|Passive meaning.
            X|The kitchen needs clean.|The kitchen needs cleaning.;The kitchen needs to be cleaned.|need + -ing.
            X|The dog needs to be walk.|The dog needs to be walked.|walked.
            X|This letter needs to sending.|This letter needs sending.;This letter needs to be sent.|need + -ing.
            X|The curtains need washed.|The curtains need washing.;The curtains need to be washed.|need + -ing.
            X|Your car wants to wash.|Your car wants washing.;Your car needs washing.|want + -ing.
            M|'The car needs servicing.' This means:|The car needs to be serviced.|The car is servicing something.|The car has been serviced.|need + -ing = passive meaning.
            M|Choose the correct sentence.|The fridge needs cleaning.|The fridge needs to cleaning.|The fridge needs clean.|need + -ing.
            M|Choose the correct sentence.|The documents need to be translated.|The documents need to translated.|The documents need be translated.|need to be + past participle.
            M|Which sentence has the same meaning as 'The fence needs painting'?|The fence needs to be painted.|The fence needs to paint.|The fence is painting.|Same meaning.
            M|Choose the correct sentence.|The engine requires checking.|The engine requires to check.|The engine requires checked.|require + -ing.
            M|Choose the correct sentence.|The bathroom needs redecorating.|The bathroom needs to redecorate.|The bathroom need redecorating.|needs + -ing.
            A|The garden needs weeding.
            A|This dress needs to be dry-cleaned.
            A|The car needs servicing before our trip.
            A|The whole house needs painting.
            A|Your essay needs to be checked again.
            T|Rewrite with 'need + -ing'.|Someone needs to repair the gate.|The gate needs repairing.|need + -ing.
            T|Rewrite with 'need to be'.|The floor needs washing.|The floor needs to be washed.|need to be + past participle.
            T|Rewrite with 'need + -ing'.|The carpet needs to be cleaned.|The carpet needs cleaning.|need + -ing.
            T|Rewrite with 'require + -ing' (formal).|The machine must be checked.|The machine requires checking.|require + -ing.
            T|Rewrite with 'want + -ing' (informal).|Your shoes need polishing.|Your shoes want polishing.|want + -ing.
            T|Rewrite with 'need to be'.|Someone needs to feed the cats.|The cats need to be fed.|need to be + past participle.
            C|Your scooter's brakes don't work well. Say they need fixing.|The brakes need fixing.;My scooter's brakes need fixing.;The brakes need to be fixed.|need + -ing.
            C|The office printer is out of paper. Tell a colleague.|The printer needs filling.;The printer needs refilling.;The printer needs to be filled with paper.|need + -ing / need to be.
            C|Your friend's long hair is in her eyes. Tease her.|Your hair needs cutting!;Your hair wants cutting!;Your hair needs to be cut!|need / want + -ing.
            O|Put the list in order.|Our flat is in a bad state.;The walls need painting.;The kitchen tap needs to be replaced.;And the whole place needs cleaning before the guests arrive!|Topic, job, job, final job.
            W|Write two sentences about things in your home that need doing.|The bathroom needs cleaning. The balcony door needs to be fixed.|9
            W|Write a sentence about your car, bike or phone using 'needs + -ing'.|My bike needs servicing because the chain keeps falling off.|8
            W|Write a formal sentence using 'requires + -ing' or 'needs to be'.|The fire alarm system requires checking every six months.|7
            """),
    )
}
