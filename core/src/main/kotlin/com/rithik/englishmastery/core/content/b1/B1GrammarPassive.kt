package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section F (syllabus 42–47): the passive. */
internal object B1GrammarPassive {

    private val presentPassive = rule("b1-passive-present", "Passive: present simple", B1, PASSIVE_VOICE,
        "Use the passive when the action (or the thing it happens to) is more important than who does it.",
        """
        am / is / are + past participle: Rice is grown in Punjab. These phones are made in China.
        Negative: English isn't spoken here. Question: Is breakfast included?
        Active: People speak Tamil in Chennai. → Passive: Tamil is spoken in Chennai.
        The object of the active sentence becomes the subject of the passive sentence.
        """,
        listOf("Tea is grown in Assam.", "The office is cleaned every evening.", "Are credit cards accepted here?", "These shoes aren't made in India."),
        listOf("Rice grows by farmers in Punjab." to "Passive: Rice is grown in Punjab.",
            "The museum is open by a guide every day." to "Past participle: is opened.",
            "Breakfast include in the price?" to "Question: Is breakfast included in the price?"),
        "Describing processes, products, places, rules and how things are done.",
        "is / are + past participle.")

    private val pastPassive = rule("b1-passive-past", "Passive: past simple", B1, PASSIVE_VOICE,
        "For finished past actions, use was / were + past participle.",
        """
        The Taj Mahal was built in the 17th century. These photos were taken in Ladakh.
        Negative: The letter wasn't delivered. Question: When was the bridge opened?
        Very common in news and history: Three people were injured. The match was cancelled.
        Irregular past participles: build → built, take → taken, write → written, steal → stolen, give → given.
        """,
        listOf("My bike was stolen last night.", "The match was cancelled because of rain.", "When was this temple built?", "Two new schools were opened last year."),
        listOf("My phone stole yesterday." to "The phone didn't steal anything: My phone was stolen.",
            "The houses was built in 1990." to "Plural → were built.",
            "The song was wrote by a teenager." to "write → written: was written."),
        "News, history, stories about problems (something was lost, stolen, broken, cancelled).",
        "was / were + past participle.")

    private val byAgent = rule("b1-passive-by", "Passive with by, or without the doer", B1, PASSIVE_VOICE,
        "Add 'by + person' only when it is important or interesting to say who did the action.",
        """
        With by: Gitanjali was written by Rabindranath Tagore. The bridge was designed by a young engineer.
        Without by — when the doer is obvious, unknown or not important: My car was stolen (by someone). The rubbish is collected on Mondays (by the workers).
        Don't add 'by people', 'by someone' or 'by them' — it adds nothing.
        """,
        listOf("The Mona Lisa was painted by Leonardo da Vinci.", "The thief was caught by a taxi driver.", "Our flat was cleaned yesterday.", "The decision was made last week."),
        listOf("English is spoken by people in many countries." to "by people adds nothing: English is spoken in many countries.",
            "This book was written from Premchand." to "The doer → by: written by Premchand.",
            "The bag was stolen by someone." to "Leave out 'by someone': The bag was stolen."),
        "Talking about famous works, discoveries, news, and things where the doer doesn't matter.",
        "by + doer only when it's useful information.")

    private val perfectFuturePassive = rule("b1-passive-perfect-will", "Passive: present perfect and will", B1, PASSIVE_VOICE,
        "The passive can be used in other tenses. Change only 'be' to the right tense.",
        """
        Present perfect: has / have been + past participle: The window has been broken. All the tickets have been sold.
        Future: will be + past participle: The results will be announced on Friday. You will be met at the airport.
        Negative: The parcel hasn't been delivered yet. The road won't be finished this year.
        Questions: Has the room been cleaned? Will the meeting be recorded?
        """,
        listOf("All the tickets have been sold.", "The results will be published next week.", "My application hasn't been accepted yet.", "Will lunch be provided?"),
        listOf("The tickets have sold already." to "Passive: have been sold.",
            "The winners will announced tomorrow." to "will BE + past participle: will be announced.",
            "The room has being cleaned." to "has BEEN + past participle."),
        "News updates, announcements, workplace messages and plans.",
        "has / have been + past participle. will be + past participle.")

    private val modalPassive = rule("b1-passive-modals", "Passive with modals: can be, must be, should be", B1, PASSIVE_VOICE,
        "After a modal verb, the passive is modal + be + past participle.",
        """
        can be + past participle: This dish can be made in twenty minutes.
        must be / has to be: All forms must be signed. Bags have to be left at the counter.
        should be: Medicines should be kept away from children.
        might be / may be: The flight might be delayed.
        Very common in rules, signs and instructions.
        """,
        listOf("Phones must be switched off during the exam.", "This medicine should be taken after food.", "Tickets can be bought online.", "The event might be cancelled."),
        listOf("The form must signed by a parent." to "modal + BE + past participle: must be signed.",
            "This can be use for many things." to "Past participle: can be used.",
            "Children should be not left alone." to "Negative: should not be left / shouldn't be left."),
        "Rules, notices, instructions, recipes and product information.",
        "modal + be + past participle.")

    private val haveDone = rule("b1-have-something-done", "have something done", B1, PASSIVE_VOICE,
        "Use have + object + past participle when someone else does a job for you (usually you pay them).",
        """
        I had my hair cut yesterday. (A hairdresser cut it.) — not: I cut my hair (that means you did it yourself).
        We're having our kitchen painted next week. She has her car serviced every year.
        get something done is the same, but more informal: I need to get my phone fixed.
        Order: have + THING + past participle: have my eyes tested (not: have tested my eyes).
        """,
        listOf("I had my hair cut on Saturday.", "We're having the house painted.", "You should get your eyes tested.", "She has her shirts ironed at the shop."),
        listOf("I cut my hair at the salon yesterday." to "Someone else did it → I had my hair cut.",
            "I had repaired my watch." to "Order: I had my watch repaired.",
            "We are having our roof fix." to "Past participle: having our roof fixed."),
        "Services: hairdressers, repairs, deliveries, medical tests, cleaning.",
        "have / get + thing + past participle = someone does it for you.")

    val rules = listOf(presentPassive, pastPassive, byAgent, perfectFuturePassive, modalPassive, haveDone)

    val topics = listOf(
        B1Topic("gr-b1-passive-present", 42, presentPassive, "Tea is grown in Assam.", """
            F|Tea ___ (grow) in Assam and Darjeeling.|is grown|is + past participle.
            F|These cars ___ (make) in Chennai.|are made|are + past participle.
            F|English ___ (speak) in many countries.|is spoken|speak → spoken.
            F|The office ___ (clean) every evening.|is cleaned|is + past participle.
            F|___ breakfast included in the price?|Is|Question: Is + subject + past participle?
            F|Credit cards ___ (not / accept) in this shop.|aren't accepted;are not accepted|Negative passive.
            F|The post ___ (deliver) at about eleven.|is delivered|is + past participle.
            F|How ___ this word pronounced?|is|How is it pronounced?
            F|Students ___ (give) a free bus pass.|are given|are + past participle.
            F|Our milk ___ (bring) from a local farm.|is brought|bring → brought.
            X|Rice grows by farmers in Punjab.|Rice is grown in Punjab.;Rice is grown by farmers in Punjab.|Passive: is grown.
            X|The museum is open by a guide every day.|The museum is opened by a guide every day.|Past participle: opened.
            X|Breakfast include in the price?|Is breakfast included in the price?|Is + included.
            X|These bags are make of jute.|These bags are made of jute.|make → made.
            X|Hindi and English is spoken here.|Hindi and English are spoken here.|Two languages → are.
            X|The bins empty every morning.|The bins are emptied every morning.|Passive: are emptied.
            M|Choose the correct sentence.|Coffee is grown in Karnataka.|Coffee grows in Karnataka by farmers is.|Coffee is grow in Karnataka.|is + past participle.
            M|Choose the correct question.|Are the tickets checked on the train?|Do the tickets checked on the train?|Are the tickets check on the train?|Are + past participle.
            M|Choose the passive sentence.|The windows are cleaned every week.|They clean the windows every week.|The windows clean every week.|be + past participle.
            M|Choose the correct sentence.|Dogs aren't allowed in the shop.|Dogs don't allowed in the shop.|Dogs aren't allow in the shop.|aren't + past participle.
            M|Choose the correct sentence.|This cheese is made from goat's milk.|This cheese makes from goat's milk.|This cheese is make from goat's milk.|is made.
            A|Most of our vegetables are grown locally.
            A|Is service included in the bill?
            A|The doors are locked at ten.
            A|This bread is baked every morning.
            T|Change to the passive.|People speak Telugu in Andhra Pradesh.|Telugu is spoken in Andhra Pradesh.|is + spoken.
            T|Change to the passive.|They make these toys by hand.|These toys are made by hand.|are + made.
            T|Change to the passive.|The company employs 500 people.|500 people are employed by the company.;Five hundred people are employed by the company.|are + employed.
            T|Make a passive question.|Do they serve lunch at noon?|Is lunch served at noon?|Is + served.
            T|Make it negative.|Cash is accepted here.|Cash isn't accepted here.;Cash is not accepted here.|isn't + past participle.
            C|They collect the rubbish on Mondays. The rubbish ...|The rubbish is collected on Mondays.|is + past participle.
            C|Somebody checks the machines every day. The machines ...|The machines are checked every day.|are + past participle.
            C|People use this room for meetings. This room ...|This room is used for meetings.|is + used.
            O|Put the process in order.|First, the tea leaves are picked by hand.;Then they are dried in the sun.;After that, they are rolled and crushed.;Finally, the tea is packed and sent to shops.|Steps of a process in the passive.
            W|Describe how something is made or done in your town, using three present passive verbs.|Sweets are made in a small shop near my house. Fresh milk is used. They are sold every evening.|16
            W|Write two rules in your workplace or school using 'isn't allowed' or 'aren't allowed'.|Food isn't allowed in the computer room. Phones aren't allowed during exams.|10
            F|The museum ___ (close) on Mondays.|is closed|is + past participle.
            X|Fish are sell in the market every morning.|Fish are sold in the market every morning.|sell → sold.
            M|Choose the correct sentence.|Many films are made in Hyderabad.|Many films make in Hyderabad.|Many films are making in Hyderabad by.|are + made.
            A|What is this machine used for?
            """),
        B1Topic("gr-b1-passive-past", 43, pastPassive, "My bike was stolen. The match was cancelled.", """
            F|My bike ___ (steal) last night.|was stolen|was + past participle.
            F|The match ___ (cancel) because of the rain.|was cancelled;was canceled|was + past participle.
            F|These photos ___ (take) in Ladakh last summer.|were taken|Plural → were.
            F|When ___ this temple built?|was|When was it built?
            F|The letter ___ (not / deliver) on time.|wasn't delivered;was not delivered|Negative past passive.
            F|Three people ___ (injure) in the accident.|were injured|were + past participle.
            F|The Taj Mahal ___ (build) in the 17th century.|was built|build → built.
            F|We ___ (invite) to their wedding.|were invited|were + past participle.
            F|The novel ___ (write) in 1950.|was written|write → written.
            F|Were you ___ (pay) for the extra hours?|paid|pay → paid.
            X|My phone stole yesterday.|My phone was stolen yesterday.|Passive: was stolen.
            X|The houses was built in 1990.|The houses were built in 1990.|Plural → were.
            X|The song was wrote by a teenager.|The song was written by a teenager.|write → written.
            X|When did the bridge opened?|When was the bridge opened?|Passive question: When was...?
            X|The meeting was cancel.|The meeting was cancelled.;The meeting was canceled.|Past participle: cancelled.
            X|I was born on 1998.|I was born in 1998.|born + in + year.
            M|Choose the correct sentence.|The airport was closed for two hours.|The airport closed by the police was.|The airport was close for two hours.|was + past participle.
            M|Choose the correct question.|Where were these shoes made?|Where did these shoes made?|Where were these shoes make?|were + made.
            M|Choose the correct sentence.|Nobody was hurt in the fire.|Nobody hurt in the fire was.|Nobody was hurted in the fire.|hurt → hurt.
            M|Choose the correct sentence.|The thieves were caught at the station.|The thieves was caught at the station.|The thieves were catched at the station.|catch → caught.
            M|Choose the correct sentence.|Our flight was delayed by three hours.|Our flight delayed by three hours was.|Our flight was delay by three hours.|was delayed.
            A|The wallet was found in a taxi.
            A|When was this photo taken?
            A|We weren't told about the change.
            A|Two new hospitals were opened last year.
            T|Change to the passive.|Someone broke the window.|The window was broken.|was + broken.
            T|Change to the passive.|They cancelled all the trains.|All the trains were cancelled.;All the trains were canceled.|were + cancelled.
            T|Change to the passive.|Someone gave me this watch.|I was given this watch.;This watch was given to me.|was given.
            T|Make a passive question.|When did they build this bridge?|When was this bridge built?|When was + built?
            T|Make it negative.|The parcel was sent on time.|The parcel wasn't sent on time.;The parcel was not sent on time.|wasn't + past participle.
            C|Somebody stole my bag at the station. My bag ...|My bag was stolen at the station.|was stolen.
            C|They invited 300 guests to the wedding. 300 guests ...|300 guests were invited to the wedding.;Three hundred guests were invited to the wedding.|were invited.
            C|The storm damaged many houses. Many houses ...|Many houses were damaged by the storm.;Many houses were damaged in the storm.|were damaged.
            O|Put the news report in order.|A bank in the city centre was robbed yesterday.;Two men were seen running from the building.;They were caught by the police an hour later.;Nobody was hurt.|Event, witnesses, arrest, final fact.
            W|Write a short news report (3 sentences) about an event in your town. Use the past passive.|A new library was opened in our town last week. It was built in six months. More than 500 books were given by local people.|18
            W|Write two facts about a famous building or object, using 'was built' or 'was made'.|The Charminar was built in 1591. It was made of granite and lime.|10
            F|The president ___ (elect) last year.|was elected|was + past participle.
            X|The children was taken to the zoo.|The children were taken to the zoo.|Plural → were.
            M|Choose the correct sentence.|I was woken up by a loud noise.|I woke up by a loud noise was.|I was wake up by a loud noise.|was woken.
            A|The bridge was finished in 2020.
            """),
        B1Topic("gr-b1-passive-by", 44, byAgent, "written by Tagore / my car was stolen", """
            F|Gitanjali was written ___ Rabindranath Tagore.|by|Passive + by + doer.
            F|The thief was caught ___ a taxi driver.|by|by + doer.
            F|Our flat ___ (clean) yesterday. We don't need to say who did it.|was cleaned|No by when the doer isn't important.
            F|The telephone was invented ___ Alexander Graham Bell.|by|by + doer.
            F|This picture was painted ___ my grandmother.|by|by + doer.
            F|The film was directed ___ Satyajit Ray.|by|by + doer.
            F|This song was sung ___ a famous singer from Kerala.|by|by + doer.
            F|The decision was ___ (make) last week.|made|make → made.
            F|The new metro line will be opened ___ the chief minister.|by|by + doer.
            F|The children were ___ (bite) by mosquitoes.|bitten|bite → bitten.
            X|English is spoken by people in many countries.|English is spoken in many countries.|by people adds nothing.
            X|This book was written from Premchand.|This book was written by Premchand.|by + doer.
            X|The bag was stolen by someone.|The bag was stolen.|Leave out 'by someone'.
            X|The car was repaired by they.|The car was repaired by them.|by + object pronoun.
            X|The rubbish is collected by workers every Monday.|The rubbish is collected every Monday.|Obvious doer → leave it out.
            X|The song was sung of Lata Mangeshkar.|The song was sung by Lata Mangeshkar.|by + doer.
            M|Which sentence needs 'by'?|Hamlet was written ___ Shakespeare.|My wallet was stolen ___ yesterday.|Tea is grown ___ in Assam.|The doer is important → by.
            M|Choose the best sentence.|My car was stolen last night.|My car was stolen by someone last night.|My car was stolen by a person last night.|Unknown doer → leave it out.
            M|Choose the correct sentence.|The cake was made by my sister.|The cake was made from my sister.|The cake was made of my sister.|by + doer.
            M|Choose the best sentence.|The Eiffel Tower was designed by Gustave Eiffel.|The Eiffel Tower was designed by people.|The Eiffel Tower designed by Gustave Eiffel.|Important doer → by.
            M|Choose the correct sentence.|The letter was signed by the manager.|The letter was signed by he.|The letter signed by the manager was.|by + object.
            A|The Ramayana was written by Valmiki.
            A|The window was broken by a cricket ball.
            A|The new park was opened by the mayor.
            A|The windows are washed every week.
            T|Change to the passive. Keep the doer.|Amitabh Bachchan narrated the documentary.|The documentary was narrated by Amitabh Bachchan.|was + past participle + by.
            T|Change to the passive. Leave out the doer.|Someone found my keys in the park.|My keys were found in the park.|Unknown doer → no by.
            T|Change to the passive. Keep the doer.|A dog bit my brother.|My brother was bitten by a dog.|by + doer.
            T|Change to the passive. Leave out the doer.|They will deliver the sofa tomorrow.|The sofa will be delivered tomorrow.|Obvious doer → no by.
            T|Change to the passive. Keep the doer.|Marie Curie discovered radium.|Radium was discovered by Marie Curie.|by + doer.
            C|A famous architect designed this museum.|This museum was designed by a famous architect.|by + doer.
            C|People make paper from wood.|Paper is made from wood.|by people → leave out.
            C|My father took this photo.|This photo was taken by my father.|by + doer.
            O|Put the information in order.|The Golden Temple is in Amritsar.;It was built in the 16th century.;It was covered in gold by Maharaja Ranjit Singh.;Today it is visited by thousands of people every day.|Place, building date, important doer, today.
            W|Write two passive sentences about famous works with 'by' and one passive sentence without 'by'.|Jana Gana Mana was written by Tagore. The Taj Mahal was built by Shah Jahan. My phone was repaired yesterday.|16
            W|Write about something that was given to you, saying who it was given by.|This watch was given to me by my grandfather when I finished school.|12
            F|The match was won ___ the team from Kerala.|by|by + doer.
            X|This bridge was built by workers in 1965.|This bridge was built in 1965.|Obvious doer → leave it out.
            M|Choose the correct sentence.|The thief was arrested by the police.|The thief was arrested from the police.|The thief arrested by the police was.|by + doer.
            A|The best photo was taken by a student.
            """),
        B1Topic("gr-b1-passive-perfect-will", 45, perfectFuturePassive, "All the tickets have been sold. The results will be announced.", """
            F|All the tickets ___ (sell).|have been sold|have been + past participle.
            F|The results ___ (announce) on Friday.|will be announced|will be + past participle.
            F|My application ___ (not / accept) yet.|hasn't been accepted;has not been accepted|hasn't been + past participle.
            F|___ lunch be provided at the workshop?|Will|Will + be + past participle?
            F|The road ___ (close) since Monday.|has been closed|has been + past participle.
            F|You ___ (meet) at the airport by our driver.|will be met|will be + past participle.
            F|___ the room been cleaned?|Has|Has + been + past participle?
            F|The new hospital ___ (finish) next year.|will be finished|will be + past participle.
            F|Three new teachers ___ (employ) this year.|have been employed|have been + past participle.
            F|The parcel ___ (not / deliver) until Monday.|won't be delivered;will not be delivered|won't be + past participle.
            X|The tickets have sold already.|The tickets have been sold already.;The tickets have already been sold.|Passive: have been sold.
            X|The winners will announced tomorrow.|The winners will be announced tomorrow.|will BE + past participle.
            X|The room has being cleaned.|The room has been cleaned.|has BEEN.
            X|The meeting will be hold online.|The meeting will be held online.|hold → held.
            X|My car has been fix.|My car has been fixed.|Past participle: fixed.
            X|Has the email be sent?|Has the email been sent?|Has + been.
            M|Choose the correct sentence.|The bridge has been repaired.|The bridge has repaired by workers yesterday.|The bridge has be repaired.|has been + past participle.
            M|Choose the correct sentence.|You will be contacted by email.|You will contacted by email.|You will be contact by email.|will be + past participle.
            M|Choose the correct question.|Have the guests been told?|Have the guests told?|Has the guests been told?|Have + been + past participle.
            M|Choose the correct sentence.|The concert won't be cancelled.|The concert won't cancelled.|The concert doesn't will be cancelled.|won't be + past participle.
            M|Choose the correct sentence.|Two new parks have been built this year.|Two new parks have built this year.|Two new parks has been built this year.|have been built.
            A|The flight has been delayed.
            A|Your order will be delivered tomorrow.
            A|Has the bill been paid?
            A|The results won't be published until May.
            T|Change to the passive.|Someone has stolen my bike.|My bike has been stolen.|has been + past participle.
            T|Change to the passive.|They will open the new mall in June.|The new mall will be opened in June.|will be + past participle.
            T|Change to the passive.|They haven't fixed the lift yet.|The lift hasn't been fixed yet.;The lift has not been fixed yet.|hasn't been + past participle.
            T|Make a passive question.|Will they send the documents today?|Will the documents be sent today?|Will + be + past participle?
            T|Change to the passive.|The company has hired twenty new workers.|Twenty new workers have been hired by the company.;Twenty new workers have been hired.|have been + past participle.
            C|Somebody has painted the classroom. The classroom ...|The classroom has been painted.|has been painted.
            C|They will announce the winner tonight. The winner ...|The winner will be announced tonight.|will be announced.
            C|Nobody has answered my email. My email ...|My email hasn't been answered.;My email has not been answered.|hasn't been answered.
            O|Put the announcement in order.|Dear passengers, train 12627 has been delayed.;A new time has been decided.;The train will be moved to platform 5.;Passengers will be informed of any further changes.|Problem, update, future change, future information.
            W|Write a short notice for your office: one thing that has been done and two things that will be done.|The kitchen has been cleaned. New chairs will be delivered on Monday. The printer will be repaired next week.|16
            W|Write two sentences about changes in your area with 'has been' and 'will be'.|A new road has been built near my house. A new school will be opened next year.|12
            F|The documents ___ (sign) already.|have been signed|have been + past participle.
            X|Your parcel will be deliver tomorrow.|Your parcel will be delivered tomorrow.|Past participle: delivered.
            M|Choose the correct sentence.|All the food has been eaten!|All the food has eaten!|All the food has been ate!|has been eaten.
            A|Everything has been arranged.
            """),
        B1Topic("gr-b1-passive-modals", 46, modalPassive, "must be signed, can be bought online, should be kept cool", """
            F|All forms must ___ (sign) by a parent.|be signed|must + be + past participle.
            F|Tickets can ___ (buy) online.|be bought|can + be + past participle.
            F|Medicines should ___ (keep) away from children.|be kept|should + be + past participle.
            F|The flight might ___ (delay) because of the fog.|be delayed|might + be + past participle.
            F|Phones must be ___ (switch) off during the exam.|switched|be + past participle.
            F|This dish can be ___ (make) in twenty minutes.|made|make → made.
            F|Bags have to ___ (leave) at the counter.|be left|have to + be + past participle.
            F|This milk should be ___ (drink) within two days.|drunk|drink → drunk.
            F|The meeting may ___ (cancel).|be cancelled;be canceled|may + be + past participle.
            F|Children ___ not be left alone in the car.|should;must|should not be left.
            X|The form must signed by a parent.|The form must be signed by a parent.|modal + be + past participle.
            X|This can be use for many things.|This can be used for many things.|Past participle: used.
            X|Children should be not left alone.|Children should not be left alone.;Children shouldn't be left alone.|should not be.
            X|The tickets can bought at the gate.|The tickets can be bought at the gate.|can + be + past participle.
            X|The bins must to be emptied daily.|The bins must be emptied daily.|must + be (no to).
            X|The room should being cleaned every day.|The room should be cleaned every day.|should + be.
            M|Choose the correct sign.|Seat belts must be worn at all times.|Seat belts must wear at all times.|Seat belts must be wear at all times.|must be + past participle.
            M|Choose the correct sentence.|This medicine should be taken after food.|This medicine should take after food.|This medicine should be took after food.|should be taken.
            M|Choose the correct sentence.|The problem can't be solved easily.|The problem can't solved easily.|The problem can't be solve easily.|can't be + past participle.
            M|Choose the correct sentence.|The event might be postponed.|The event might postponed.|The event might be postpone.|might be + past participle.
            M|Choose the correct sentence.|Your passport has to be checked.|Your passport has to check.|Your passport has be checked.|has to be + past participle.
            A|Mobile phones must be switched off.
            A|This shirt can be washed by hand.
            A|The rubbish should be put in the green bin.
            A|The match might be cancelled.
            T|Change to the passive.|You must sign the contract.|The contract must be signed.|must be + past participle.
            T|Change to the passive.|You can buy tickets at the station.|Tickets can be bought at the station.|can be + past participle.
            T|Change to the passive.|You should keep this food in the fridge.|This food should be kept in the fridge.|should be + past participle.
            T|Change to the passive.|They might close the road tomorrow.|The road might be closed tomorrow.|might be + past participle.
            T|Make it negative.|This door must be locked.|This door mustn't be locked.;This door must not be locked.|mustn't be.
            C|You mustn't leave your bags here. Bags ...|Bags mustn't be left here.;Bags must not be left here.|mustn't be left.
            C|You can pay the bill by card. The bill ...|The bill can be paid by card.|can be paid.
            C|You should wash the vegetables first. The vegetables ...|The vegetables should be washed first.|should be washed.
            O|Put the instructions in order.|This form must be filled in using a black pen.;It should be signed at the bottom.;A copy of your ID must be attached.;The form can be sent by post or email.|Fill in, sign, attach, send.
            W|Write three rules for a library or a gym using the passive with modals.|Bags must be left at the entrance. Books can be borrowed for two weeks. Phones should be switched to silent.|16
            W|Write two instructions for a product you use, with 'should be' and 'can be'.|This jacket should be washed in cold water. It can be ironed on a low setting.|12
            F|These glasses ___ be washed by hand. They break easily.|must;should;have to|modal + be + past participle.
            X|Food must not brought into the lab.|Food must not be brought into the lab.;Food mustn't be brought into the lab.|must not BE brought.
            M|Choose the correct sentence.|Dogs must be kept on a lead.|Dogs must kept on a lead.|Dogs must be keep on a lead.|must be kept.
            A|These books can't be taken home.
            """),
        B1Topic("gr-b1-have-something-done", 47, haveDone, "I had my hair cut. We're having the house painted.", """
            F|I ___ my hair cut on Saturday.|had;got|had + thing + past participle.
            F|We're having our kitchen ___ (paint) next week.|painted|having + thing + past participle.
            F|You should get your eyes ___ (test).|tested|get + thing + past participle.
            F|She ___ her car serviced every year.|has;gets|has + thing + past participle.
            F|I need to get my phone ___ (repair).|repaired;fixed|get + thing + past participle.
            F|Where do you have your suits ___ (make)?|made|have + thing + past participle.
            F|They had a new air conditioner ___ (install) last summer.|installed|had + thing + past participle.
            F|I'm going to have my photo ___ (take) for my passport.|taken|take → taken.
            F|We had our house ___ (clean) before the festival.|cleaned|had + thing + past participle.
            F|Did you have your bike ___ (check)?|checked|have + thing + past participle.
            X|I cut my hair at the salon yesterday.|I had my hair cut at the salon yesterday.;I got my hair cut at the salon yesterday.|Someone else did it → had my hair cut.
            X|I had repaired my watch.|I had my watch repaired.;I got my watch repaired.|Order: had + thing + past participle.
            X|We are having our roof fix.|We are having our roof fixed.;We're having our roof fixed.|Past participle: fixed.
            X|She has her nails painting every month.|She has her nails painted every month.|Past participle: painted.
            X|I need to have serviced my car.|I need to have my car serviced.;I need to get my car serviced.|have + thing + past participle.
            X|Did you get cleaned your carpet?|Did you get your carpet cleaned?;Did you have your carpet cleaned?|get + thing + past participle.
            M|'I had my teeth checked.' This means:|A dentist checked them.|I checked them myself.|I will check them.|have something done = someone else does it.
            M|Choose the correct sentence.|We're having the walls painted.|We're having painted the walls.|We're having the walls paint.|having + thing + past participle.
            M|Choose the correct sentence.|I got my shoes repaired.|I got repaired my shoes.|I got my shoes repair.|got + thing + past participle.
            M|Choose the correct question.|Where did you have your hair done?|Where did you have done your hair?|Where did you had your hair done?|have + thing + past participle.
            M|Choose the correct sentence.|I'm having my tooth filled tomorrow.|I'm having filled my tooth tomorrow.|I'm having my tooth fill tomorrow.|having + thing + past participle.
            A|I had my hair cut yesterday.
            A|We're having a new fridge delivered.
            A|You should get your blood pressure checked.
            A|He has his shirts ironed at the laundry.
            T|Use 'have something done'.|A mechanic repaired my scooter.|I had my scooter repaired.;I got my scooter repaired.|had + thing + past participle.
            T|Use 'have something done'.|A tailor is making my wedding suit.|I'm having my wedding suit made.;I am having my wedding suit made.|having + thing + past participle.
            T|Use 'get something done'.|Someone needs to fix my laptop.|I need to get my laptop fixed.|get + thing + past participle.
            T|Make a question.|You had your eyes tested.|Did you have your eyes tested?|Did + have + thing + past participle?
            T|Use 'have something done'.|A photographer will take our family photo.|We'll have our family photo taken.;We will have our family photo taken.;We're going to have our family photo taken.|have + thing + taken.
            C|A painter painted our house. It looks new.|We had our house painted, and it looks new.;We had our house painted. It looks new.|had + thing + past participle.
            C|My sister went to the beauty parlour. They did her hair for the wedding.|My sister had her hair done for the wedding.;My sister got her hair done for the wedding.|had + hair + done.
            C|The plumber is coming to fix our tap tomorrow.|We're having our tap fixed tomorrow.;We are having our tap fixed tomorrow.|having + thing + past participle.
            O|Put the to-do list in order.|Before the wedding, I need to do a lot.;First, I'll have my suit made.;Then I'll get my hair cut.;Finally, I'll have the invitations printed.|Introduction, then three services.
            W|Write three sentences about services you use (hair, repairs, cleaning) with have / get something done.|I have my hair cut every month. I get my bike serviced twice a year. Last week I had my phone screen repaired.|18
            W|Write two things you need to have done before a big event.|Before Diwali, I need to have the house painted and get the lights fixed.|12
            F|I'm going to the tailor to have my trousers ___ (shorten).|shortened|have + thing + past participle.
            X|I had my eyes test yesterday.|I had my eyes tested yesterday.|Past participle: tested.
            M|Choose the correct sentence.|We had the carpets cleaned before the party.|We had cleaned the carpets by a company before the party.|We had the carpets clean before the party.|had + thing + past participle.
            A|Where do you get your glasses made?
            """),
    )
}
