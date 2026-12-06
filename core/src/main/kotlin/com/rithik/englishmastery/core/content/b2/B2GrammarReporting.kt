package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section E (syllabus 37–41): reporting verbs and advanced reported speech. */
internal object B2GrammarReporting {

    private val verbTo = rule("b2-reporting-verb-to", "Reporting verbs + to-infinitive", B2, CLAUSES,
        "Instead of 'said', we often use a verb that shows the speaker's purpose. Some are followed by to + verb.",
        """
        agree, offer, refuse, promise, threaten, claim, decide, demand + to + verb.
        "I'll help you." → She offered to help me.
        "No, I won't sign it." → He refused to sign it.
        "I'll call the police!" → The neighbour threatened to call the police.
        "I'm a doctor." → He claimed to be a doctor.
        Negative: She promised not to tell anyone.
        """,
        listOf("He agreed to lend me his car.", "She refused to answer the question.", "They promised not to be late again.", "The man claimed to know the owner."),
        listOf("He offered me to help." to "offer + to + verb: He offered to help me.",
            "She refused answering." to "refuse + to + verb: She refused to answer.",
            "They promised to not tell anyone." to "Usually: promised not to tell."),
        "Reporting conversations accurately, news reports, stories.",
        "agree / offer / refuse / promise / threaten / claim + to + verb.")

    private val verbObjTo = rule("b2-reporting-verb-object-to", "Reporting verbs + object + to-infinitive", B2, CLAUSES,
        "Verbs like advise, warn, remind and persuade need an object (the person) and then to + verb.",
        """
        advise, warn, remind, persuade, encourage, invite, urge, beg, order, allow + person + to + verb.
        "You should see a doctor." → She advised me to see a doctor.
        "Don't touch the wire!" → He warned us not to touch the wire.
        "Don't forget to call Mum." → My sister reminded me to call Mum.
        "Come on, join the team!" → They persuaded him to join the team.
        """,
        listOf("The doctor advised me to rest.", "She reminded us to bring our passports.", "He warned me not to walk alone at night.", "My friends encouraged me to apply."),
        listOf("She advised to me to rest." to "advise + person + to: She advised me to rest.",
            "He reminded that I lock the door." to "remind + person + to: He reminded me to lock the door.",
            "They warned us to not go." to "Negative: warned us not to go."),
        "Reporting advice, warnings and requests at work, school and home.",
        "advise / warn / remind / persuade / encourage + person + (not) to + verb.")

    private val verbIng = rule("b2-reporting-verb-ing", "Reporting verbs + -ing or preposition + -ing", B2, CLAUSES,
        "Some reporting verbs are followed by -ing, often after a preposition.",
        """
        verb + -ing: deny, admit, suggest, recommend. He denied taking the money. / She admitted making a mistake.
        verb + preposition + -ing: apologise for, insist on, confess to. He apologised for being late. / She insisted on paying.
        verb + person + preposition + -ing: accuse someone of, blame someone for, thank someone for, congratulate someone on, warn someone against.
        They accused him of lying. / She thanked me for helping.
        """,
        listOf("He admitted breaking the window.", "She apologised for forgetting my birthday.", "They accused the manager of stealing money.", "My father insisted on driving me to the station."),
        listOf("He denied to take the money." to "deny + -ing: He denied taking the money.",
            "She apologised for be late." to "preposition + -ing: for being late.",
            "They accused him for lying." to "accuse someone OF + -ing: accused him of lying."),
        "Reporting arguments, apologies, accusations, congratulations.",
        "deny / admit + -ing · apologise for / insist on + -ing · accuse of / blame for / thank for / congratulate on + -ing.")

    private val suggestThat = rule("b2-suggest-recommend-that", "suggest, recommend, insist + that (should) / -ing", B2, CLAUSES,
        "suggest, recommend, insist and propose are followed by -ing or by a that-clause, but never by object + to-infinitive.",
        """
        suggest / recommend + -ing: She suggested going to the beach.
        suggest / recommend / insist / propose + that + subject + (should) + base verb:
        The doctor recommended that I (should) rest for a week. / He insisted that she (should) come with us.
        The verb after 'that' can be in the base form for every subject: I suggest that he take a taxi. (formal)
        NOT: She suggested me to go. / He recommended us to buy...
        """,
        listOf("I suggest taking the train.", "The teacher recommended that we read the book twice.", "She insisted that I should stay for dinner.", "They proposed that the meeting be postponed."),
        listOf("She suggested me to go home." to "suggest + that-clause: She suggested that I go home / She suggested that I should go home.",
            "He recommended us to buy a new car." to "recommend + that-clause or -ing: He recommended that we buy a new car.",
            "I suggest to leave early." to "suggest + -ing: I suggest leaving early."),
        "Giving and reporting advice, meetings, formal emails, reports.",
        "suggest / recommend + -ing, or + that + subject + (should) + base verb. Never 'suggest someone to'.")

    private val noBackshift = rule("b2-reported-no-backshift-modals", "Reported speech: no backshift, present reporting and modals", B2, CLAUSES,
        "The tense doesn't always change in reported speech. And some modal verbs change while others don't.",
        """
        No backshift when the information is still true: "The Earth goes round the Sun." → He said the Earth goes round the Sun.
        Present reporting verb → no change: "I'm tired." → She says she's tired. / The report says prices are rising.
        Modals that change: will → would, can → could, may → might, must → had to (or must).
        Modals that don't change: would, could, might, should, ought to. "You should rest." → He said I should rest.
        """,
        listOf("She told me she lives in Mumbai. (she still does)", "The forecast says it will rain tomorrow.", "He said I should call the bank.", "She said she had to leave early."),
        listOf("He said that water boiled at 100 degrees." to "General truth: water boils at 100 degrees (no change needed).",
            "She said she must to go." to "must → had to: She said she had to go.",
            "He says that he was tired now." to "Present reporting: He says he is tired."),
        "Passing on messages, reporting news and facts, summarising what documents say.",
        "Still true → no change · says → no change · will / can / may / must → would / could / might / had to.")

    val rules = listOf(verbTo, verbObjTo, verbIng, suggestThat, noBackshift)

    val topics = listOf(
        B2Topic("gr-b2-reporting-verb-to", 37, verbTo, "She offered to help. He refused to sign.", """
            F|"I'll carry your bag." → He offered ___ carry my bag.|to|offer + to + verb.
            F|"No, I won't apologise." → She refused ___ (apologise).|to apologise;to apologize|refuse + to + verb.
            F|"I'll be on time tomorrow." → He promised ___ (be) on time.|to be|promise + to.
            F|"I'll call the police!" → The neighbour threatened ___ call the police.|to|threaten + to.
            F|"Yes, I'll lend you the money." → My uncle agreed ___ (lend) me the money.|to lend|agree + to.
            F|"I'm a famous singer." → The man claimed ___ (be) a famous singer.|to be|claim + to.
            F|"I won't tell anyone." → She promised ___ to tell anyone.|not|promise not to.
            F|"OK, we'll move to Pune." → They decided ___ move to Pune.|to|decide + to.
            F|"Give me my money back!" → The customer demanded ___ (get) his money back.|to get|demand + to.
            F|"I saw the thief." → The boy claimed to ___ (see) the thief.|have seen|claim to have + past participle.
            F|"I'll do the dishes." → My son offered to ___ the dishes.|do;wash|offer to + verb.
            F|"I won't work on Sundays." → He refused ___ work on Sundays.|to|refuse to.
            X|He offered me to help.|He offered to help me.|offer + to + verb.
            X|She refused answering.|She refused to answer.|refuse + to.
            X|They promised to not tell anyone.|They promised not to tell anyone.|promised not to.
            X|He agreed helping us.|He agreed to help us.|agree + to.
            X|She threatened that she leave.|She threatened to leave.|threaten + to.
            X|He claimed that he to be a pilot.|He claimed to be a pilot.;He claimed that he was a pilot.|claim + to / claim that.
            X|They decided going by train.|They decided to go by train.|decide + to.
            X|She offered that she would cook.|She offered to cook.|offer + to.
            M|"I'll pay for dinner." Which report is correct?|She offered to pay for dinner.|She offered paying for dinner.|She offered me pay for dinner.|offer + to.
            M|"I won't do it!" Which report is correct?|He refused to do it.|He refused doing it.|He denied to do it.|refuse + to.
            M|Choose the correct sentence.|She promised not to be late.|She promised to not being late.|She promised not being late.|promise not to.
            M|"Give me a refund or I'll write a bad review." Which verb fits best?|threatened|offered|agreed|threaten = warn of something bad.
            M|Choose the correct sentence.|He claimed to have met the President.|He claimed to met the President.|He claimed having met the President to.|claim to have done.
            M|"OK, I'll help you move." Which report is correct?|He agreed to help me move.|He agreed me to help move.|He agreed helping me move.|agree + to.
            A|She offered to drive me home.
            A|He refused to answer any questions.
            A|They promised to send the documents by Friday.
            A|The workers threatened to go on strike.
            A|She claimed to have seen a ghost.
            T|Report with 'offered'.|"I'll make the tea," said Ravi.|Ravi offered to make the tea.|offer + to.
            T|Report with 'refused'.|"I'm not going to sign the contract," said the manager.|The manager refused to sign the contract.|refuse + to.
            T|Report with 'promised'.|"I won't forget your birthday again," he said.|He promised not to forget my birthday again.|promise not to.
            T|Report with 'threatened'.|"Pay the rent or I'll call my lawyer," the landlord said.|The landlord threatened to call his lawyer.|threaten + to.
            T|Report with 'agreed'.|"All right, I'll work on Saturday," said Neha.|Neha agreed to work on Saturday.|agree + to.
            T|Report with 'claimed'.|"I was at home all evening," said the suspect.|The suspect claimed to have been at home all evening.|claim to have been.
            C|Your friend said: "I'll help you with your CV." Report it.|My friend offered to help me with my CV.|offer + to.
            C|The child said: "I won't eat my vegetables." Report it.|The child refused to eat his vegetables.;The child refused to eat her vegetables.;The child refused to eat the vegetables.|refuse + to.
            C|Your boss said: "I'll give you a pay rise next year." Report it.|My boss promised to give me a pay rise next year.|promise + to.
            O|Put the report in order.|The customer demanded to see the manager.;The manager offered to replace the phone.;At first, the customer refused to accept it.;In the end, he agreed to take a refund.|Demand, offer, refusal, agreement.
            W|Write two sentences reporting what people said, using 'offered' and 'refused'.|My neighbour offered to water my plants. My brother refused to lend me his bike.|12
            W|Write a sentence reporting a promise someone made to you.|My father promised to take us to Goa in December.|8
            W|Write a sentence reporting a threat.|The teacher threatened to call our parents if we were late again.|10
            """),
        B2Topic("gr-b2-reporting-verb-object-to", 38, verbObjTo, "She advised me to rest. He warned us not to touch it.", """
            F|"You should see a doctor." → She advised me ___ see a doctor.|to|advise + person + to.
            F|"Don't touch the wire!" → He warned us ___ to touch the wire.|not|warn + person + not to.
            F|"Don't forget to call Mum." → My sister reminded ___ to call Mum.|me|remind + person + to.
            F|"Come on, join the team!" → They persuaded him ___ (join) the team.|to join|persuade + person + to.
            F|"You should apply!" → My friends encouraged me ___ apply.|to|encourage + person + to.
            F|"Would you like to come to dinner?" → She invited us ___ (come) to dinner.|to come|invite + person + to.
            F|"Please, please don't go!" → He begged her ___ to go.|not|beg + person + not to.
            F|"Leave the building now!" → The officer ordered everyone ___ (leave).|to leave|order + person + to.
            F|"You really must vote." → The leader urged people ___ (vote).|to vote|urge + person + to.
            F|"Remember to lock the door." → Dad reminded me ___ (lock) the door.|to lock|remind + person + to.
            F|"Don't eat too much sugar." → The dentist advised ___ not to eat too much sugar.|me;us;him;her|advise + person.
            F|"You can stay out until eleven." → My parents allowed me ___ stay out until eleven.|to|allow + person + to.
            X|She advised to me to rest.|She advised me to rest.|advise + person + to.
            X|He reminded that I lock the door.|He reminded me to lock the door.|remind + person + to.
            X|They warned us to not go.|They warned us not to go.|warn + person + not to.
            X|She persuaded me buying the dress.|She persuaded me to buy the dress.|persuade + person + to.
            X|He encouraged to me to study.|He encouraged me to study.|encourage + person + to.
            X|They invited me come to the party.|They invited me to come to the party.;They invited me to the party.|invite + person + to.
            X|The doctor told me don't eat fried food.|The doctor told me not to eat fried food.|tell + person + not to.
            X|I reminded her that call the bank.|I reminded her to call the bank.|remind + person + to.
            M|"Don't swim here — it's dangerous." Which report is correct?|The guard warned us not to swim there.|The guard warned us to not swimming there.|The guard warned to us not swim there.|warn + person + not to.
            M|Choose the correct sentence.|She persuaded her father to buy a new car.|She persuaded to her father to buy a new car.|She persuaded her father buying a new car.|persuade + person + to.
            M|"Don't forget your passport!" Which verb fits best?|reminded|accused|refused|remind = help someone remember.
            M|Choose the correct sentence.|My teacher encouraged me to enter the competition.|My teacher encouraged me entering the competition.|My teacher encouraged to me to enter the competition.|encourage + person + to.
            M|"You should take a break." Which report is correct?|He advised me to take a break.|He advised me taking a break.|He advised to me take a break.|advise + person + to.
            M|Choose the correct sentence.|Our neighbours invited us to watch the match at their house.|Our neighbours invited us watching the match at their house.|Our neighbours invited to us to watch the match at their house.|invite + person + to.
            A|The doctor advised me to drink more water.
            A|She reminded me to buy some milk.
            A|He warned us not to walk on the ice.
            A|My friends persuaded me to try skydiving.
            A|They invited us to spend the weekend with them.
            T|Report with 'advised'.|"You should save some money every month," my father told me.|My father advised me to save some money every month.|advise + person + to.
            T|Report with 'warned'.|"Don't leave your bag unattended," the officer said to us.|The officer warned us not to leave our bags unattended.;The officer warned us not to leave our bag unattended.|warn + person + not to.
            T|Report with 'reminded'.|"Don't forget to send the invoice," my manager said to me.|My manager reminded me to send the invoice.|remind + person + to.
            T|Report with 'persuaded'.|"Come with us to Shimla — it'll be fun!" They convinced me.|They persuaded me to go with them to Shimla.;They persuaded me to come with them to Shimla.|persuade + person + to.
            T|Report with 'encouraged'.|"You should start your own business," my aunt told me.|My aunt encouraged me to start my own business.|encourage + person + to.
            T|Report with 'begged'.|"Please don't tell Mum!" my brother said to me.|My brother begged me not to tell Mum.|beg + person + not to.
            C|Your doctor said: "You should walk every day." Report it.|My doctor advised me to walk every day.|advise + person + to.
            C|Your teacher said: "Don't use your phones during the test." Report it.|Our teacher warned us not to use our phones during the test.;The teacher told us not to use our phones during the test.|warn / tell + not to.
            C|Your friend convinced you to buy a new laptop. Say this.|My friend persuaded me to buy a new laptop.|persuade + person + to.
            O|Put the story in order.|My friends invited me to join a trek in the Himalayas.;At first, my parents warned me not to go.;But my friends persuaded them to let me join.;The guide reminded us to bring warm clothes.|Invitation, warning, persuasion, reminder.
            W|Write two sentences reporting advice and a warning someone gave you.|My grandmother advised me to save money. My teacher warned me not to leave everything until the last minute.|16
            W|Write a sentence reporting how someone persuaded you.|My sister persuaded me to join a yoga class.|7
            W|Write a sentence reporting a reminder.|My manager reminded me to submit my timesheet by Friday.|8
            """),
        B2Topic("gr-b2-reporting-verb-ing", 39, verbIng, "He admitted breaking the window. They accused him of lying.", """
            F|"I didn't take the money." → He denied ___ (take) the money.|taking|deny + -ing.
            F|"Yes, I broke the window." → She admitted ___ (break) the window.|breaking|admit + -ing.
            F|"Sorry I'm late." → He apologised ___ being late.|for|apologise for + -ing.
            F|"You lied to me!" → She accused him ___ lying.|of|accuse someone of + -ing.
            F|"I'll pay — I insist!" → My father insisted ___ paying.|on|insist on + -ing.
            F|"Thank you for helping me." → She thanked me ___ helping her.|for|thank someone for.
            F|"Congratulations on passing!" → They congratulated me ___ passing my exam.|on|congratulate on.
            F|"It's your fault the project failed." → The boss blamed Ravi ___ the failure.|for|blame someone for.
            F|"I took the last biscuit." → My brother confessed ___ taking the last biscuit.|to|confess to + -ing.
            F|"Don't invest in that company." → He warned me ___ investing in that company.|against|warn someone against + -ing.
            F|"I didn't cheat in the exam." → The student denied ___ (cheat).|cheating|deny + -ing.
            F|"Sorry for not calling you." → She apologised for ___ (not / call) me.|not calling|for + not + -ing.
            X|He denied to take the money.|He denied taking the money.|deny + -ing.
            X|She apologised for be late.|She apologised for being late.;She apologized for being late.|for + -ing.
            X|They accused him for lying.|They accused him of lying.|accuse OF.
            X|He insisted to pay for dinner.|He insisted on paying for dinner.|insist on + -ing.
            X|She admitted to make a mistake.|She admitted making a mistake.;She admitted to making a mistake.|admit + -ing.
            X|They congratulated me for winning.|They congratulated me on winning.|congratulate ON.
            X|He blamed me of the accident.|He blamed me for the accident.|blame someone FOR.
            X|She thanked me to help her.|She thanked me for helping her.|thank someone for + -ing.
            M|"I didn't steal anything!" Which report is correct?|He denied stealing anything.|He denied to steal anything.|He refused stealing anything.|deny + -ing.
            M|Choose the correct sentence.|She insisted on paying for the taxi.|She insisted to pay for the taxi.|She insisted paying on the taxi.|insist on + -ing.
            M|"You broke my phone!" Which verb fits best?|accused|congratulated|thanked|accuse someone of.
            M|Choose the correct sentence.|He apologised for interrupting me.|He apologised to interrupting me.|He apologised interrupting me.|apologise for + -ing.
            M|Choose the correct sentence.|They blamed the weather for the delay.|They blamed the delay of the weather.|They blamed for the weather the delay.|blame something for.
            M|"Well done for getting the job!" Which report is correct?|She congratulated me on getting the job.|She congratulated me to get the job.|She congratulated me for get the job.|congratulate on + -ing.
            A|He admitted making a serious mistake.
            A|She apologised for not replying sooner.
            A|The police accused him of driving dangerously.
            A|They thanked us for organising the party.
            A|My grandmother insisted on cooking for everyone.
            T|Report with 'denied'.|"I didn't break the vase," said Arun.|Arun denied breaking the vase.|deny + -ing.
            T|Report with 'admitted'.|"I forgot to lock the door," said Priya.|Priya admitted forgetting to lock the door.|admit + -ing.
            T|Report with 'apologised'.|"I'm sorry I shouted at you," he told me.|He apologised for shouting at me.;He apologized for shouting at me.|apologise for + -ing.
            T|Report with 'accused'.|"You took my seat!" the woman said to the man.|The woman accused the man of taking her seat.|accuse someone of + -ing.
            T|Report with 'insisted'.|"I'll walk you home. I insist," said Rahul.|Rahul insisted on walking me home.|insist on + -ing.
            T|Report with 'congratulated'.|"Congratulations on your promotion!" my colleagues said to me.|My colleagues congratulated me on my promotion.;My colleagues congratulated me on getting a promotion.|congratulate on.
            C|Your brother said: "I didn't eat your chocolate." Report it.|My brother denied eating my chocolate.|deny + -ing.
            C|The waiter said: "I'm sorry for bringing the wrong dish." Report it.|The waiter apologised for bringing the wrong dish.;The waiter apologized for bringing the wrong dish.|apologise for + -ing.
            C|Your friend said: "Thanks for lending me your notes." Report it.|My friend thanked me for lending her my notes.;My friend thanked me for lending him my notes.;My friend thanked me for lending my notes.|thank for + -ing.
            O|Put the report in order.|The teacher accused two students of cheating.;At first, both students denied copying.;Then one of them admitted using his phone.;He apologised for causing so much trouble.|Accusation, denial, admission, apology.
            W|Write two sentences reporting an apology and an accusation.|My neighbour apologised for making so much noise. The shopkeeper accused the boy of stealing sweets.|13
            W|Write a sentence reporting a denial.|The politician denied knowing anything about the money.|6
            W|Write a sentence reporting a congratulation or a thank-you.|My manager thanked me for working late all week.|7
            """),
        B2Topic("gr-b2-suggest-recommend-that", 40, suggestThat, "I suggest taking the train. She insisted that I should stay.", """
            F|I suggest ___ (take) the train. It's faster.|taking|suggest + -ing.
            F|The doctor recommended ___ I rest for a week.|that|recommend + that.
            F|She insisted that I ___ stay for dinner.|should|insist that + should.
            F|He suggested that we ___ (meet) at the café.|meet;should meet|suggest that + base verb / should.
            F|The guide recommended ___ (visit) the fort early in the morning.|visiting|recommend + -ing.
            F|They proposed that the meeting ___ (be) postponed.|be;should be|propose that + base verb (formal).
            F|What do you suggest I ___ (do)?|do;should do|suggest + clause.
            F|My teacher recommended that I ___ (read) more English novels.|read;should read|recommend that.
            F|I'd suggest ___ (book) a table in advance.|booking|suggest + -ing.
            F|The committee insisted that everyone ___ (wear) a mask.|wear;should wear|insist that.
            F|He suggested ___ we should leave early to avoid the traffic.|that|suggest that.
            F|We recommend ___ (arrive) at least two hours before departure.|arriving|recommend + -ing.
            X|She suggested me to go home.|She suggested that I go home.;She suggested that I should go home.;She suggested going home.|No 'suggest someone to'.
            X|He recommended us to buy a new car.|He recommended that we buy a new car.;He recommended that we should buy a new car.;He recommended buying a new car.|recommend + that / -ing.
            X|I suggest to leave early.|I suggest leaving early.;I suggest that we leave early.|suggest + -ing.
            X|The doctor insisted me to stay in bed.|The doctor insisted that I stay in bed.;The doctor insisted that I should stay in bed.;The doctor insisted on my staying in bed.|insist that.
            X|They suggested that we went by bus.|They suggested that we go by bus.;They suggested that we should go by bus.;They suggested going by bus.|suggest that + base verb / should.
            X|I recommend you to try the fish.|I recommend that you try the fish.;I recommend trying the fish.|recommend that / -ing.
            X|She proposed to postpone the trip by us.|She proposed postponing the trip.;She proposed that we postpone the trip.|propose + -ing / that.
            X|What do you suggest me to do?|What do you suggest I do?;What do you suggest I should do?|suggest + clause.
            M|Choose the correct sentence.|She suggested going for a walk.|She suggested to go for a walk.|She suggested us to go for a walk.|suggest + -ing.
            M|Choose the correct sentence.|The manager recommended that we update the software.|The manager recommended us to update the software.|The manager recommended to update the software.|recommend + that.
            M|Which sentence is NOT correct?|He suggested me to apply.|He suggested that I apply.|He suggested that I should apply.|No object + to after suggest.
            M|Choose the formal sentence.|It is recommended that passengers arrive early.|Passengers should come early, yeah?|Come early, OK?|It is recommended that.
            M|Choose the correct sentence.|I insist that you take the money.|I insist you to take the money.|I insist taking you the money.|insist that.
            M|"Why don't we eat out?" Which report is correct?|She suggested eating out.|She suggested to eat out.|She suggested us eating out.|suggest + -ing.
            A|I suggest leaving before the rush hour.
            A|The doctor recommended that I take a week off.
            A|She insisted that we stay for lunch.
            A|They proposed that the rules be changed.
            A|We recommend booking your tickets online.
            T|Report with 'suggested + -ing'.|"Let's go to the beach," said Meera.|Meera suggested going to the beach.|suggest + -ing.
            T|Report with 'suggested that'.|"Why don't you call the bank?" my friend said to me.|My friend suggested that I call the bank.;My friend suggested that I should call the bank.|suggest that.
            T|Report with 'recommended that'.|"You should get more sleep," the doctor told him.|The doctor recommended that he get more sleep.;The doctor recommended that he should get more sleep.;The doctor recommended that he got more sleep.|recommend that.
            T|Report with 'insisted that'.|"You must come to my wedding," she told us.|She insisted that we come to her wedding.;She insisted that we should come to her wedding.|insist that.
            T|Rewrite formally with 'It is recommended that'.|You should keep your receipt.|It is recommended that you keep your receipt.|Formal recommendation.
            T|Correct the sentence.|He suggested me to buy a bigger flat.|He suggested that I buy a bigger flat.;He suggested that I should buy a bigger flat.;He suggested buying a bigger flat.|No object + to.
            C|Your friend said: "Why don't we watch a film tonight?" Report it.|My friend suggested watching a film tonight.;My friend suggested that we watch a film tonight.|suggest.
            C|Write a hotel website sentence recommending that guests book early.|We recommend booking early.;We recommend that guests book early.;It is recommended that guests book early.|recommend.
            C|Your mother said: "You must eat something before you go." Report it.|My mother insisted that I eat something before I went.;My mother insisted that I should eat something before I went.;My mother insisted on my eating something before I left.|insist that.
            O|Put the meeting summary in order.|The meeting began with a discussion of the budget.;Ravi suggested reducing travel costs.;Anjali recommended that we use video calls more often.;The manager insisted that all changes be approved by her.|Topic, suggestion, recommendation, condition.
            W|Write two sentences giving recommendations for visitors to your city.|I recommend visiting the old market early in the morning. I suggest that you avoid the main roads at rush hour.|17
            W|Write a sentence reporting a suggestion a friend made.|My friend suggested that we start a study group.|7
            W|Write a formal sentence using 'It is recommended that'.|It is recommended that all staff change their passwords every month.|9
            """),
        B2Topic("gr-b2-reported-no-backshift-modals", 41, noBackshift, "She told me she lives in Mumbai. He said I should call the bank.", """
            F|"I live in Pune." (She still lives there.) → She told me she ___ (live) in Pune.|lives;lived|No backshift if still true.
            F|The forecast says it ___ (rain) tomorrow.|will rain;'ll rain|Present reporting verb → no change.
            F|"You should rest." → The doctor said I ___ rest.|should|should doesn't change.
            F|"I must leave early." → She said she ___ to leave early.|had|must → had to.
            F|"I can speak four languages." → The candidate said she ___ speak four languages.|could|can → could.
            F|"We may be late." → They said they ___ be late.|might|may → might.
            F|"I would love to come." → She said she ___ love to come.|would|would doesn't change.
            F|Our teacher always says that practice ___ (make) perfect.|makes|General truth, present reporting.
            F|"Water boils at 100°C." → The teacher explained that water ___ (boil) at 100°C.|boils|General truth.
            F|"I'll help you tomorrow." → He said he ___ help me the next day.|would|will → would.
            F|The report says that unemployment ___ (rise) at the moment.|is rising|says → no change.
            F|"You ought to apologise." → She said I ___ to apologise.|ought|ought to doesn't change.
            X|He said that water boiled at 100 degrees.|He said that water boils at 100 degrees.|General truth.
            X|She said she must to go.|She said she had to go.;She said she must go.|must → had to.
            X|He says that he was tired now.|He says that he is tired now.;He says he is tired now.|Present reporting.
            X|She said I should to call the bank.|She said I should call the bank.|should + base verb.
            X|He said he can't come tomorrow. (reported later)|He said he couldn't come the next day.|can't → couldn't; tomorrow → the next day.
            X|The article says that prices went up now.|The article says that prices are going up now.;The article says that prices are rising now.|says + present.
            X|She told me she will call me later. (reported the next day)|She told me she would call me later.|will → would.
            X|They said that they may come.|They said that they might come.|may → might.
            M|"I'm a vegetarian." (He still is.) Which report is acceptable?|He told me he is a vegetarian.|He told me he will be a vegetarian.|He told me he has been a vegetarian tomorrow.|No backshift when still true.
            M|Which modal does NOT change in reported speech?|should|will|can|should stays.
            M|"You must wear a helmet." Which report is correct?|He said we had to wear a helmet.|He said we must to wear a helmet.|He said we have had to wear a helmet.|must → had to.
            M|Choose the correct sentence.|The sign says that parking is free on Sundays.|The sign says that parking was free on Sundays now.|The sign said that parking is being free.|Present reporting.
            M|"I might change jobs." Which report is correct?|She said she might change jobs.|She said she may changed jobs.|She said she might changed jobs.|might stays.
            M|"The sun rises in the east." Which report is correct?|He reminded us that the sun rises in the east.|He reminded us that the sun rose in the west.|He reminded us the sun had risen in the east.|General truth.
            A|She told me that she works in a bank.
            A|The weather forecast says it will be sunny.
            A|He said that I should talk to my manager.
            A|They said they might be a little late.
            A|The doctor said I had to stop smoking.
            T|Report it (the fact is still true).|"My brother lives in Canada," said Leela.|Leela said her brother lives in Canada.;Leela said that her brother lives in Canada.;Leela said her brother lived in Canada.|No backshift.
            T|Report with 'says'.|The newspaper: "The new bridge will open in May."|The newspaper says the new bridge will open in May.;The newspaper says that the new bridge will open in May.|Present reporting.
            T|Report it.|"You should check the contract," my lawyer said.|My lawyer said I should check the contract.;My lawyer said that I should check the contract.|should stays.
            T|Report it.|"I must finish this tonight," said Ajay.|Ajay said he had to finish it that night.;Ajay said he had to finish this that night.;Ajay said he had to finish it tonight.|must → had to.
            T|Report it.|"I can't come to the meeting," said the director.|The director said he couldn't come to the meeting.;The director said she couldn't come to the meeting.;The director said that he couldn't come to the meeting.|can't → couldn't.
            T|Report it.|"We may need more time," the builders said.|The builders said they might need more time.;The builders said that they might need more time.|may → might.
            C|Your email from the bank says your card is ready. Tell your friend.|The bank says my card is ready.;The email says that my card is ready.|Present reporting.
            C|Your teacher told you: "You should read more." Report it.|My teacher said I should read more.;My teacher told me I should read more.;My teacher said that I should read more.|should stays.
            C|Your friend said: "I'm allergic to nuts." (still true) Report it.|My friend said she is allergic to nuts.;My friend told me he is allergic to nuts.;My friend said she was allergic to nuts.|No backshift.
            O|Put the message in order.|Hi Sita, I spoke to the landlord this morning.;He says the plumber will come on Tuesday.;He said we might have to leave the water off for a few hours.;He also said we should keep the receipt for the repairs.|Context, present reporting, might, should.
            W|Write two sentences reporting what a document or website says.|The website says the museum is closed on Mondays. The notice says that visitors must buy tickets online.|15
            W|Write a sentence reporting advice with 'should'.|My grandmother said that I should always save some money.|8
            W|Write a sentence reporting an obligation with 'had to'.|The officer said we had to show our passports at the gate.|10
            """),
    )
}
