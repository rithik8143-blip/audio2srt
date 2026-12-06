package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 Sentence Construction steps 14–25 (lesson ids sc-b2-*). */
internal object B2SentenceSteps2 {
    val all = listOf(
        A2Step("purpose-sentences-b2", "Purpose in formal sentences", "so as to, in order not to, with a view to, so that", listOf("b2-purpose-advanced"), CLAUSES,
            listOf(Sec("Infinitive structures", "In order to and so as to are more formal than to. Their negatives are in order not to and so as not to (never 'not to' alone in formal purpose).",
                "We left early so as to avoid the traffic.", "She whispered in order not to wake the baby."),
                Sec("Clauses and noun phrases", "Use so that + subject + can/could/will/would when the subject changes. With a view to + -ing and for the purpose of + -ing are formal.",
                    "I'll send the documents today so that you can read them before the meeting.", "They bought the land with a view to building a school.")), """
            F|We set off at dawn so ___ to reach the summit before noon.|as|so as to.
            F|I spoke slowly ___ that everyone could understand.|so|so that + clause.
            F|She took notes in order ___ to forget anything.|not|in order not to.
            F|They are saving with a view ___ buying a house.|to|with a view to + -ing.
            M|Which sentence is correct?|He left quietly so as not to disturb anyone.|He left quietly so as to not disturb anyone.|He left quietly for not disturbing anyone.|so as not to.
            M|Which sentence is correct?|I'll explain it again so that you can take notes.|I'll explain it again so that you to take notes.|I'll explain it again for you can take notes.|so that + subject + can.
            M|Choose the most formal option.|The committee met for the purpose of reviewing the budget.|The committee met to look at the budget.|The committee met for looking the budget.|for the purpose of + -ing.
            C|We booked early. We wanted to get good seats. (so as to)|We booked early so as to get good seats.|so as to + verb.
            C|I set two alarms. I didn't want to oversleep. (so as not to)|I set two alarms so as not to oversleep.;I set two alarms in order not to oversleep.|Negative purpose.
            C|She is learning German. She plans to work in Berlin. (with a view to)|She is learning German with a view to working in Berlin.|with a view to + -ing.
            X|I went to the bank for withdraw some money.|I went to the bank to withdraw some money.;I went to the bank in order to withdraw some money.|Use to-infinitive for purpose.
            X|He took a taxi in order to not be late.|He took a taxi in order not to be late.;He took a taxi so as not to be late.|not before to.
            A|I've written everything down so that nobody forgets the plan.
            T|Rewrite with 'so that'.|I'm leaving the key with my neighbour. My sister can get in.|I'm leaving the key with my neighbour so that my sister can get in.|so that + subject + can.
            T|Make it formal with 'in order to'.|We're doing this survey to find out what customers want.|We are conducting this survey in order to find out what customers want.;We're doing this survey in order to find out what customers want.|Formal purpose.
            W|Write two formal sentences explaining the purpose of a new rule at your workplace or school.|All visitors must sign in at reception so that we know who is in the building. Phones must be switched off during exams so as not to distract other candidates.|16
            """),
        A2Step("time-sequencing", "Sequencing events in complex sentences", "by the time, once, as soon as, prior to, upon", listOf("b2-time-linkers-advanced"), CLAUSES,
            listOf(Sec("Clauses of time", "By the time, once, as soon as, the moment and until link events precisely. With a future meaning, use a present tense after them.",
                "By the time we arrived, the film had started.", "Once you've finished, you can leave.", "Call me the moment you land."),
                Sec("Formal time phrases", "Prior to, following and upon + noun or -ing are common in formal writing.",
                    "Prior to the meeting, please read the report.", "Following the announcement, shares rose.", "Upon arriving at the hotel, guests receive a welcome drink.")), """
            F|By the ___ the ambulance arrived, the man had recovered.|time|By the time + past simple → past perfect.
            F|___ you've signed the form, we can start.|Once;When;After|Once + present perfect.
            F|Please switch off your phones ___ to the performance.|prior|prior to = before.
            F|___ arriving at the airport, she realised she'd forgotten her passport.|Upon;On|Upon + -ing.
            M|Which sentence is correct?|I'll call you as soon as I get home.|I'll call you as soon as I will get home.|I'll call you as soon as I got home.|Present after time linkers for future.
            M|Which sentence is correct?|By the time I got there, everyone had left.|By the time I got there, everyone left already.|By the time I got there, everyone has left.|Past perfect for the earlier event.
            M|Choose the best formal option.|Following the merger, 200 jobs were lost.|After merge, 200 jobs were lost.|Follow the merger, 200 jobs lost.|Following + noun.
            C|The meeting ended. Then we went for lunch. (Following)|Following the meeting, we went for lunch.|Following + noun.
            C|You will receive a password. Then you can log in. (Once)|Once you receive a password, you can log in.;Once you have received a password, you can log in.|Once + present.
            C|I finally found the restaurant. It had closed. (By the time)|By the time I found the restaurant, it had closed.|By the time + past perfect.
            X|We'll start the meeting when everyone will arrive.|We'll start the meeting when everyone arrives.;We will start the meeting when everyone arrives.|Present after 'when' for the future.
            X|Upon arrive, please go to reception.|Upon arrival, please go to reception.;Upon arriving, please go to reception.|Upon + noun or -ing.
            A|The moment the bell rang, the students rushed outside.
            T|Rewrite with 'Prior to'.|Before you submit the form, check all the details.|Prior to submitting the form, check all the details.|Prior to + -ing.
            T|Rewrite with 'By the time'.|The guests arrived at eight. The food was already cold.|By the time the guests arrived, the food had gone cold.;By the time the guests arrived, the food was already cold.|Show the order of events.
            W|Write two sentences describing a busy morning, using 'by the time' and 'as soon as'.|By the time I had made breakfast, my children had missed the bus. As soon as I dropped them at school, my phone started ringing.|16
            """),
        A2Step("ellipsis-substitution", "Avoiding repetition: ellipsis and substitution", "I hope so, I'd love to, so do I, neither did she", listOf("b2-ellipsis-substitution"), STYLE,
            listOf(Sec("Substitution", "Replace repeated words with so, not, one(s), do so, or an auxiliary. This makes speech and writing more natural.",
                "Is it going to rain? — I hope not.", "I need a new phone, a cheaper one.", "She promised to call, and she did."),
                Sec("Ellipsis", "Leave out words that are clear from context: after to (I'd love to), after auxiliaries (I can't, but she can) and in short replies (So do I. Neither did she.).",
                    "Would you like to come? — I'd love to.", "I didn't enjoy it, and neither did my sister.", "He said he'd help, but he hasn't.")), """
            F|Will they finish on time? — I hope ___.|so|hope so = hope they will.
            F|I don't like horror films, and ___ does my husband.|neither;nor|Negative agreement.
            F|I wanted to go, but I wasn't able ___.|to|Ellipsis after to.
            F|This jacket is too tight. Do you have a looser ___?|one|one replaces 'jacket'.
            M|Which reply is natural? 'Are you coming tomorrow?'|I'm afraid not.|I'm afraid I'm not coming tomorrow not.|I'm afraid no.|afraid not = substitution.
            M|Which reply is correct? 'I've never been to Japan.'|Neither have I.|Neither I have.|So haven't I.|Neither + auxiliary + subject.
            M|Choose the most natural sentence.|She said she would call, but she didn't.|She said she would call, but she didn't call me.|She said she would call, but she didn't would.|Ellipsis after the auxiliary.
            C|I love spicy food. My brother loves spicy food too. (so)|I love spicy food, and so does my brother.|so + auxiliary + subject.
            C|Would you like to join us? Yes, I would like to join you. (Shorten the reply.)|Yes, I'd love to.;Yes, I would love to.;Yes, I'd like to.|Ellipsis after to.
            C|The red dress is nice. I prefer the blue dress. (one)|The red dress is nice, but I prefer the blue one.|one replaces a singular noun.
            X|Do you think it will rain? — I think not it.|I don't think so.;I think not.|Use 'I don't think so'.
            X|I can't swim, but my sister can swim it.|I can't swim, but my sister can.|Ellipsis after the auxiliary.
            A|I asked him to apologise, and eventually he did.
            T|Avoid the repetition.|I have finished my homework, but Arun hasn't finished his homework.|I have finished my homework, but Arun hasn't.;I've finished my homework, but Arun hasn't.|Ellipsis.
            T|Avoid the repetition with 'do so'.|The manager asked us to leave the room, and we left the room immediately.|The manager asked us to leave the room, and we did so immediately.|do so = formal substitution.
            W|Write a short dialogue of four lines between two friends making plans, using at least three examples of ellipsis or substitution.|A: Are you coming to the concert? B: I'd love to, but I can't afford it. A: Neither can I, really. B: Shall we watch a film instead? A: I'd rather not; let's go for a walk.|20
            """),
        A2Step("preparatory-it", "Preparatory it and there", "It's worth…, It's no use…, There's no point in…", listOf("b2-preparatory-it-there"), SENTENCE_STRUCTURE,
            listOf(Sec("It as a placeholder", "English prefers long subjects at the end. Put It at the start and move the clause later: It's important to…, It's clear that…, It's worth + -ing, It's no use + -ing.",
                "To learn a language quickly is difficult. → It's difficult to learn a language quickly.", "It's worth visiting the old town.", "It's no use complaining now."),
                Sec("There + be + noun", "There's no point in + -ing, There's no need to…, There seems to be… and There's bound to be… introduce information naturally.",
                    "There's no point in waiting.", "There's no need to bring food.", "There seems to be a problem with the printer.")), """
            F|___ 's worth booking tickets in advance.|It|It's worth + -ing.
            F|There's no ___ in arguing about it now.|point|There's no point in + -ing.
            F|It's no ___ crying over spilt milk.|use|It's no use + -ing.
            F|There ___ to be a mistake in the bill.|seems;appears|There seems to be…
            M|Which sentence is the most natural?|It's surprising that so few people came.|That so few people came is surprising it.|Surprising is that so few people came.|Preparatory it.
            M|Which sentence is correct?|There's no need to worry.|It's no need to worry.|There's no need worrying.|There's no need to…
            M|Choose the correct sentence.|It's worth reading the instructions first.|It's worth to read the instructions first.|There's worth reading the instructions first.|It's worth + -ing.
            C|To find a parking space here is almost impossible. (It)|It's almost impossible to find a parking space here.;It is almost impossible to find a parking space here.|Preparatory it.
            C|Waiting any longer is pointless. (There's no point)|There's no point in waiting any longer.;There is no point in waiting any longer.|There's no point in + -ing.
            C|You don't need to bring anything. (There's no need)|There's no need to bring anything.;There is no need to bring anything.|There's no need to…
            X|Is important to check your work.|It is important to check your work.;It's important to check your work.|English needs a subject: It.
            X|It's no point calling him; he's abroad.|There's no point calling him; he's abroad.;There's no point in calling him; he's abroad.;It's no use calling him; he's abroad.|There's no point (in)…
            A|It goes without saying that safety comes first.
            T|Rewrite with 'It's worth'.|You should visit the museum; it's good.|It's worth visiting the museum.|It's worth + -ing.
            T|Rewrite with 'It is clear that'.|Clearly, the plan needs more money.|It is clear that the plan needs more money.;It's clear that the plan needs more money.|Preparatory it.
            W|Write two pieces of advice for visitors to your city using 'It's worth…' and 'There's no point in…'.|It's worth taking a boat trip on the lake at sunset. There's no point in hiring a car, because the traffic in the centre is terrible.|16
            """),
        A2Step("complex-comparisons", "Complex comparisons", "far more, nowhere near as, twice as, the more…, the more…", listOf("b2-comparison-advanced"), SENTENCE_STRUCTURE,
            listOf(Sec("Modifying comparisons", "Show how big a difference is: far / much / considerably / significantly / slightly / a bit + comparative; nowhere near as / not nearly as; just as; twice / three times as … as.",
                "The new model is considerably faster.", "The sequel is nowhere near as good as the original.", "Rents here are twice as high as in my hometown."),
                Sec("Parallel increase", "The + comparative…, the + comparative… shows two things changing together.",
                    "The more you practise, the easier it gets.", "The sooner we start, the better.", "The longer I waited, the angrier I became.")), """
            F|This exam was ___ harder than last year's. (a big difference)|far;much;considerably;significantly|Strong modifier.
            F|The film was ___ near as exciting as the book.|nowhere|nowhere near as … as.
            F|The ___ you start, the sooner you'll finish.|earlier;sooner|The + comparative…, the + comparative.
            F|Petrol costs twice as ___ as it did ten years ago.|much|twice as much as.
            M|Which sentence is correct?|The more I learn, the less I realise I know.|More I learn, less I realise I know.|The more I learn, the less I realise I know it.|The…, the…
            M|Which sentence shows a small difference?|The second hotel was slightly cheaper.|The second hotel was far cheaper.|The second hotel was nowhere near as cheap.|slightly = a little.
            M|Choose the correct sentence.|Her new flat is three times as big as her old one.|Her new flat is three times bigger as her old one.|Her new flat is three times as bigger than her old one.|three times as + adj + as.
            C|The meeting is long. Everyone gets more tired. (The longer…)|The longer the meeting is, the more tired everyone gets.;The longer the meeting, the more tired everyone gets.|Parallel comparatives.
            C|The original phone was good. The new one is much worse. (nowhere near as)|The new phone is nowhere near as good as the original one.;The new phone is nowhere near as good as the original.|nowhere near as … as.
            C|A train ticket costs 500 rupees. A flight costs 1,500 rupees. (three times)|A flight costs three times as much as a train ticket.;A flight is three times as expensive as a train ticket.|times as much as.
            X|This phone is more cheaper than that one.|This phone is cheaper than that one.;This phone is much cheaper than that one.|No 'more' with -er.
            X|The more you exercise, the more you feel better.|The more you exercise, the better you feel.|The + comparative + subject + verb.
            A|The city is considerably more crowded than it was ten years ago.
            T|Rewrite with 'not nearly as'.|The second book was much less interesting than the first.|The second book was not nearly as interesting as the first.;The second book wasn't nearly as interesting as the first.|not nearly as … as.
            T|Rewrite with 'The…, the…'.|If you pay more, you get better quality.|The more you pay, the better the quality.;The more you pay, the better the quality you get.|Parallel comparatives.
            W|Write two sentences comparing your town now with ten years ago, using a modifier and 'the more…, the more…'.|My town is far busier than it was ten years ago. The more people move here, the more expensive housing becomes.|14
            """),
        A2Step("reporting-verbs-sentences", "Reporting with precise verbs", "She urged me to…, He denied taking…, They accused her of…", listOf("b2-reporting-verb-to", "b2-reporting-verb-ing", "b2-reporting-verb-object-to"), REPORTED_SPEECH,
            listOf(Sec("Verb patterns", "Reporting verbs summarise speech precisely, and each has its own pattern: verb + to (agree, refuse, offer, promise, threaten); verb + -ing (deny, admit, suggest, recommend); verb + object + to (urge, warn, advise, persuade, remind); verb + object + preposition + -ing (accuse of, blame for, congratulate on, apologise for).",
                "'I'll help you.' → She offered to help me.", "'I didn't take it.' → He denied taking it.", "'You should really see a doctor.' → She urged me to see a doctor."),
                Sec("Choosing the right verb", "The reporting verb shows attitude and function, so you don't need to report every word. Compare: said → insisted, admitted, complained, warned.",
                    "'It was me who broke it,' he said. → He admitted breaking it.", "'Don't touch the wire!' → He warned us not to touch the wire.")), """
            F|She ___ to lend me her notes. ('I'll lend you my notes.')|offered|offer + to.
            F|He denied ___ the money. ('I didn't steal the money.')|stealing;taking|deny + -ing.
            F|My doctor ___ me to cut down on sugar. ('You really must eat less sugar.')|urged;advised;told|urge + object + to.
            F|They accused him ___ lying.|of|accuse + of + -ing.
            M|Which report of 'Shall we take a taxi?' is correct?|She suggested taking a taxi.|She suggested to take a taxi.|She suggested us to take a taxi.|suggest + -ing.
            M|Which report of 'Don't forget to lock the door' is correct?|He reminded me to lock the door.|He reminded me locking the door.|He reminded to me lock the door.|remind + object + to.
            M|Which report of 'I'm sorry I'm late' is correct?|She apologised for being late.|She apologised to be late.|She apologised being late.|apologise for + -ing.
            C|'I won't sign the contract,' she said. (refuse)|She refused to sign the contract.|refuse + to.
            C|'Yes, I made a mistake,' he said. (admit)|He admitted making a mistake.;He admitted that he had made a mistake.;He admitted having made a mistake.|admit + -ing / that.
            C|'Well done on passing your exam!' she said to me. (congratulate)|She congratulated me on passing my exam.|congratulate + object + on + -ing.
            X|He suggested me to apply for the job.|He suggested that I apply for the job.;He suggested that I should apply for the job.;He suggested applying for the job.|suggest + that-clause or -ing.
            X|She blamed me to lose the tickets.|She blamed me for losing the tickets.|blame + object + for + -ing.
            A|The lawyer advised her not to say anything to the press.
            T|Report with 'threaten'.|'If you don't pay by Friday, I'll call the police,' the landlord said.|The landlord threatened to call the police if we didn't pay by Friday.;The landlord threatened to call the police if I didn't pay by Friday.|threaten + to.
            T|Report with 'persuade'.|'Come on, enter the competition! You'll definitely win.' My friends kept saying this, and I entered.|My friends persuaded me to enter the competition.|persuade + object + to.
            W|Report three things people said to you this week using three different reporting verbs.|My manager reminded me to send the report. My friend suggested going to the beach on Sunday. My brother apologised for borrowing my bike without asking.|18
            """),
        A2Step("passive-for-focus", "Using the passive for focus and flow", "is being repaired, should have been told, needs checking", listOf("b2-passive-continuous-perfect-modal", "b2-passive-infinitive-gerund"), PASSIVE_VOICE,
            listOf(Sec("Advanced passive forms", "B2 writers use the passive across tenses and with modals: is being built, had been sold, will have been finished, should have been told, might be cancelled.",
                "The road is being repaired this week.", "We should have been told about the change.", "The results will have been published by Monday."),
                Sec("Passive infinitives and gerunds", "After verbs like want, expect, hope and like use to be + past participle. After verbs like enjoy, avoid, hate and remember use being + past participle.",
                    "She hates being interrupted.", "He expects to be promoted next year.", "Nobody likes being ignored.")), """
            F|The bridge is ___ repaired, so we'll take another route.|being|Present continuous passive.
            F|We should have ___ told about the delay.|been|Modal perfect passive.
            F|She doesn't like ___ told what to do.|being|Passive gerund.
            F|All applications must ___ submitted by Friday.|be|Modal passive.
            M|Which sentence is correct?|The new hospital will have been completed by 2027.|The new hospital will have completed by 2027.|The new hospital will be completing by 2027 by builders.|Future perfect passive.
            M|Which sentence is correct?|He hopes to be selected for the team.|He hopes being selected for the team.|He hopes to selected for the team.|hope + passive infinitive.
            M|Choose the correct sentence.|The meeting might be postponed because of the strike.|The meeting might postponed because of the strike.|The meeting might be postponing because of the strike.|might be + past participle.
            C|Someone is cleaning my car at the moment. (My car)|My car is being cleaned at the moment.|Present continuous passive.
            C|They should have warned us about the storm. (We)|We should have been warned about the storm.|Modal perfect passive.
            C|I hate it when people keep me waiting. (being)|I hate being kept waiting.|Passive gerund.
            X|The documents have been sending to all members.|The documents have been sent to all members.|been + past participle.
            X|She avoided to be seen by the photographers.|She avoided being seen by the photographers.|avoid + being + past participle.
            A|The proposal is currently being reviewed by the committee.
            T|Rewrite in the passive.|They had already sold all the tickets when we arrived.|All the tickets had already been sold when we arrived.|Past perfect passive.
            T|Rewrite in the passive.|Somebody might have stolen your bag.|Your bag might have been stolen.|Modal perfect passive.
            W|Write two sentences about changes in your town using a present continuous passive and a modal passive.|A new metro line is being built through the city centre. The old market might be closed during the construction.|14
            """),
        A2Step("deduction-sentences", "Deduction and speculation about the past", "must have, can't have, might have, could have been", listOf("b2-must-cant-have", "b2-might-could-have"), MODALS,
            listOf(Sec("Degrees of certainty", "Use must have + past participle when you are almost sure something happened, can't / couldn't have when you are almost sure it didn't, and might / may / could have when it's possible.",
                "The ground is wet. It must have rained.", "She can't have seen us; she didn't wave.", "He might have missed the bus."),
                Sec("Continuous and passive", "Use must have been + -ing for an activity in progress, and must have been + past participle for a passive.",
                    "You must have been waiting for ages.", "The window must have been left open.")), """
            F|The lights are off. They ___ have gone to bed.|must|Almost certain.
            F|She ___ have taken your book; she wasn't here yesterday.|can't;couldn't|Almost certainly not.
            F|I'm not sure where Raj is. He ___ have got stuck in traffic.|might;may;could|Possible.
            F|You look exhausted. You must have ___ working all night.|been|must have been + -ing.
            M|Which sentence expresses certainty that something did NOT happen?|He can't have passed; he didn't study at all.|He mustn't have passed; he didn't study at all.|He might not have passed; he didn't study at all.|can't have = almost certainly not.
            M|Which sentence means 'Perhaps they forgot'?|They may have forgotten.|They must have forgotten.|They can't have forgotten.|may have = possible.
            M|Choose the correct sentence.|The documents must have been lost in the post.|The documents must have lost in the post.|The documents must been lost in the post.|Passive: must have been + pp.
            C|I'm sure she heard the news. She looked shocked. (must)|She must have heard the news; she looked shocked.;She must have heard the news because she looked shocked.|must have + pp.
            C|It's impossible that he wrote this; he can't speak Japanese. (can't)|He can't have written this; he can't speak Japanese.;He couldn't have written this because he can't speak Japanese.|can't have + pp.
            C|Perhaps the parcel was delivered to the wrong address. (might)|The parcel might have been delivered to the wrong address.|Passive speculation.
            X|She must has forgotten our meeting.|She must have forgotten our meeting.|must have + past participle.
            X|He can't have went home already.|He can't have gone home already.|have + past participle (gone).
            A|Someone must have left the door unlocked last night.
            T|Rewrite with a modal of deduction.|I'm certain that the thieves knew the code.|The thieves must have known the code.|must have + pp.
            T|Rewrite with a modal of deduction.|Perhaps she didn't receive my message.|She might not have received my message.;She may not have received my message.|might/may not have + pp.
            W|Your colleague hasn't arrived and isn't answering the phone. Write three sentences speculating about what has happened.|She might have overslept. Her train could have been delayed, as there was a storm last night. She can't have forgotten, because we talked about the meeting yesterday.|18
            """),
        A2Step("regret-wish-sentences", "Expressing regret and preferences", "I wish I had…, If only…, I'd rather you didn't…", listOf("b2-wish-past-perfect", "b2-would-rather-past"), CONDITIONALS,
            listOf(Sec("Regret about the past", "I wish / If only + past perfect expresses regret about something that happened (or didn't). Should have / shouldn't have also express regret or criticism.",
                "I wish I had studied harder at school.", "If only we hadn't sold the house!", "I should have listened to your advice."),
                Sec("Preferences about others", "Would rather + subject + past simple expresses what you want someone else to do. It's time + subject + past simple says something should happen now.",
                    "I'd rather you didn't smoke in here.", "I'd rather we met on Friday.", "It's time we left.")), """
            F|I wish I ___ accepted that job offer.|had|wish + past perfect.
            F|If ___ I'd brought an umbrella!|only|If only + past perfect.
            F|I'd rather you ___ tell anyone about this.|didn't|would rather + subject + past simple.
            F|It's time we ___ home; it's very late.|went;left|It's time + past simple.
            M|Which sentence expresses regret about the past?|I wish I hadn't said that.|I wish I don't say that.|I wish I won't say that.|wish + past perfect.
            M|Which sentence is correct?|I'd rather you came tomorrow.|I'd rather you come tomorrow will.|I'd rather you to come tomorrow.|would rather + past simple.
            M|Choose the correct sentence.|We should have booked a table.|We should booked a table.|We should have book a table.|should have + past participle.
            C|I didn't go to my friend's wedding. I regret it. (wish)|I wish I had gone to my friend's wedding.|wish + past perfect.
            C|We bought this expensive car. We regret it. (If only)|If only we hadn't bought this expensive car!;If only we hadn't bought this expensive car.|If only + past perfect.
            C|Please don't call me after ten. (I'd rather)|I'd rather you didn't call me after ten.;I would rather you didn't call me after ten.|would rather + past simple.
            X|I wish I didn't eat so much last night.|I wish I hadn't eaten so much last night.|Past regret → past perfect.
            X|I'd rather you don't park here.|I'd rather you didn't park here.|would rather + past simple.
            A|If only I had known how difficult it would be.
            T|Express regret with 'should have'.|I regret not checking the address.|I should have checked the address.|should have + pp.
            T|Rewrite with 'It's time'.|We need to start thinking about our future now.|It's time we started thinking about our future.;It's time we thought about our future.|It's time + past simple.
            W|Write three sentences about things you regret or would change, using 'I wish', 'If only' and 'should have'.|I wish I had learnt to play an instrument as a child. If only I hadn't spent so much time on my phone last year! I should have travelled more when I was a student.|18
            """),
        A2Step("sentence-rhythm", "Varying sentence length and rhythm", "Mix short and long sentences for impact", listOf("b2-addition-result-linkers"), STYLE,
            listOf(Sec("Why vary length?", "A text with only short sentences sounds childish; a text with only long sentences is tiring to read. Skilled writers mix them, using a short sentence after long ones for emphasis.",
                "We had planned the trip for months, booked every hotel and checked every train time. Then the strike began.", "The results were clear. The project had failed."),
                Sec("Joining and splitting", "Join short, related sentences with linkers, relative clauses or participles. Split a sentence when it contains too many ideas or loses the reader.",
                    "The hotel was old. It was charming. → The hotel was old but charming.", "Long: …, and then…, and also…, and… → split into two or three sentences.")), """
            F|We had trained for months. ___, the match was cancelled. (short, surprising result)|Then;However|A short sentence after a long build-up creates impact.
            F|The town was small ___ lively.|but|Join contrasting adjectives.
            F|The museum, ___ opened last year, is already very popular.|which|A relative clause joins two short sentences.
            F|She checked the figures twice. ___ were correct.|They;Both|A short follow-up sentence.
            M|Which paragraph has the most effective rhythm?|We waited for three hours in the rain, hoping the concert would start. It never did.|We waited. It rained. It was three hours. The concert didn't start.|We waited for three hours in the rain and we hoped the concert would start and it never did and we went home.|Long + short for impact.
            M|Why might a writer use a very short sentence after several long ones?|To create emphasis or surprise|Because they ran out of ideas|To make the text more formal|Short sentences stand out.
            M|Which is the best way to join 'The phone is cheap. It has a good camera. The battery lasts two days.'?|The phone is cheap, has a good camera and has a battery that lasts two days.|The phone is cheap and it has a good camera and the battery lasts two days and.|The phone, cheap, good camera, two days battery.|Join related details clearly.
            C|The restaurant was small. It was always full. The food was excellent.|The restaurant was small but always full, because the food was excellent.;The small restaurant was always full because the food was excellent.|Join three short sentences.
            C|My grandmother was born in a village. The village had no school. She taught herself to read.|My grandmother was born in a village with no school, so she taught herself to read.;Born in a village that had no school, my grandmother taught herself to read.|Combine with a relative or participle clause.
            C|We arrived late and the shop was closed and we had no food and the hotel kitchen was closed too. (Split for clarity.)|We arrived late, and the shop was closed. With no food and the hotel kitchen closed too, we went to bed hungry.;We arrived late. The shop was closed, and so was the hotel kitchen, so we had no food.|Split a run-on sentence.
            X|I woke up and I had a shower and I ate breakfast and I went to work.|I woke up, had a shower and ate breakfast before going to work.;After waking up and having a shower, I ate breakfast and went to work.|Avoid repeated 'and'.
            X|The view was beautiful, it was amazing, we took many photos.|The view was beautiful, so we took many photos.;The view was amazing. We took many photos.|Avoid comma splices.
            A|For weeks we prepared every detail; then, in a single afternoon, everything changed.
            T|Rewrite so the last sentence is short and dramatic.|After months of preparation, interviews and tests, I finally received an email from the company, and it said that I had got the job.|After months of preparation, interviews and tests, I finally received an email from the company. I had got the job.|Short final sentence for impact.
            T|Combine into one well-structured sentence.|The film is long. It is never boring. The acting is superb.|Although the film is long, it is never boring, thanks to the superb acting.;The film is long but never boring, and the acting is superb.|Vary structure.
            W|Write a short paragraph (3–4 sentences) about a surprising moment, ending with a very short sentence for impact.|We had been driving through the desert for six hours without seeing another car. The fuel light had come on an hour earlier, and we were starting to worry. Then, on the horizon, we saw a small building with a sign. Petrol.|25
            """),
        A2Step("academic-precision", "Precise academic sentences", "Replace vague words with exact, objective language", listOf("b2-formal-informal-grammar"), WORD_CHOICE,
            listOf(Sec("Avoid vague and personal language", "Academic writing avoids vague words (thing, stuff, a lot, big, get, really) and personal or emotional language. Choose precise nouns, verbs and quantities.",
                "A lot of people think… → A significant proportion of respondents believe…", "It got bigger. → It increased by 20%.", "This is a really big problem. → This is a serious problem."),
                Sec("Precise verbs and numbers", "Use exact verbs (investigate, demonstrate, indicate, decline) and exact figures or careful approximations (approximately, just under, the majority).",
                    "The study looked at… → The study investigated…", "Sales went down a bit. → Sales declined slightly.")), """
            F|The study ___ the effects of noise on sleep. (looked at)|investigated;examined;analysed;analyzed|Precise academic verb.
            F|Sales ___ by 12% in the second quarter. (went down)|fell;declined;decreased;dropped|Precise verb.
            F|The ___ of respondents were under thirty. (most)|majority|the majority of.
            F|The results ___ that the method is effective. (show clearly)|demonstrate;show;indicate|Precise verb.
            M|Which sentence is the most academic?|Approximately 60% of participants reported improved sleep.|Loads of people said they slept better.|Most people really slept much better.|Precise and objective.
            M|Which word is more precise than 'thing' in 'Another thing is the cost'?|factor|stuff|bit|factor = something that influences a result.
            M|Choose the best academic sentence.|The data indicate a gradual decline in attendance.|The data shows attendance got kind of worse.|Attendance is going down, I think.|Precise and objective.
            C|A lot of students said the course was good. (Make it precise and academic.)|The majority of students rated the course positively.;Most students rated the course positively.;A significant proportion of students rated the course positively.|Precise quantity and verb.
            C|Prices got much bigger last year. (Make it precise.)|Prices rose sharply last year.;Prices increased significantly last year.|Precise verb and adverb.
            C|The researchers looked at how sleep and memory are connected. (Make it precise.)|The researchers investigated the relationship between sleep and memory.;The researchers examined the link between sleep and memory.|Precise verb and noun.
            X|The survey shows that alot of people use public transport.|The survey shows that a lot of people use public transport.;The survey shows that many people use public transport.|'a lot' is two words; 'many' is more formal.
            X|The amount of students has increased.|The number of students has increased.|Use 'number' with countable nouns.
            A|The findings indicate a strong correlation between income and health.
            T|Rewrite in an academic style.|We think this stuff is really important for kids.|This issue is of considerable importance for children.;These factors are particularly important for children.|Precise, objective language.
            T|Rewrite in an academic style.|Lots of shops closed because people buy things online now.|Many shops have closed as a result of the growth in online shopping.;A large number of shops have closed due to the rise of online shopping.|Precise cause and effect.
            W|Rewrite this informal sentence in academic English: 'Loads of young people are really into social media, and it's kind of bad for them.'|A large proportion of young people use social media extensively, which may have negative effects on their wellbeing.|12
            """),
        A2Step("long-sentence-control", "Controlling long sentences", "Combine four ideas clearly and correctly", listOf("b2-participle-clauses-ing", "b2-reduced-relative-clauses"), SENTENCE_STRUCTURE,
            listOf(Sec("Build around one main clause", "A long sentence is clear when it has one main clause (subject + verb) and the extra ideas are attached with participles, relative clauses, prepositional phrases or linkers.",
                "Built in 1890 and restored last year, the station, which serves over a million passengers a month, is one of the busiest in India.",
                "Having lived abroad for ten years, my uncle, who works as an engineer, returned to Pune to start his own company."),
                Sec("Check your long sentences", "Ask: What is the main subject and verb? Is each extra piece of information attached to the right word? Would two sentences be clearer?",
                    "Main clause: the station is one of the busiest in India.", "✗ Which serves over a million passengers, built in 1890, the station is… | The main clause is lost.")), """
            F|___ by thousands of fans, the singer walked onto the stage. (surrounded)|Surrounded|Past participle clause.
            F|My cousin, ___ lives in Canada, is visiting next month.|who|Non-defining relative clause.
            F|The report, ___ last week, contains several errors.|published;released|Reduced relative clause.
            F|___ finished her degree, she joined a company specialising in renewable energy.|Having|Having + past participle.
            M|Which sentence is the clearest?|Founded in 1995, the charity, which now employs fifty people, helps children in rural areas.|The charity was founded in 1995 and it now employs fifty people and helps children in rural areas and.|Founded in 1995, which now employs fifty people, helps children, the charity.|One main clause with attached details.
            M|What is the main clause in 'Having lost his job, Raj, who had worked there for years, decided to retrain as a chef'?|Raj decided to retrain as a chef|Having lost his job|who had worked there for years|Main subject + verb.
            M|Which sentence is correct?|Walking through the market, we were amazed by the variety of spices on sale.|Walking through the market, the variety of spices amazed us.|Walking through the market, the spices were amazing us.|The participle's subject must be 'we'.
            C|The temple was built in the 12th century. It attracts thousands of visitors. Many of them come from abroad. It is famous for its carvings.|Built in the 12th century and famous for its carvings, the temple attracts thousands of visitors, many of whom come from abroad.|Combine four ideas around one main clause.
            C|My grandmother is ninety. She still walks every morning. She lives alone. She refuses any help.|My grandmother, who is ninety and lives alone, still walks every morning and refuses any help.;At ninety, my grandmother still lives alone, walks every morning and refuses any help.|Combine around one subject.
            C|The company was struggling. It hired a new director. She had experience in marketing. Sales doubled within a year.|Struggling, the company hired a new director with experience in marketing, and sales doubled within a year.;After the struggling company hired a new director with marketing experience, sales doubled within a year.|Combine four ideas.
            X|The film, which it was directed by a young woman, won three awards.|The film, which was directed by a young woman, won three awards.|No extra pronoun in a relative clause.
            X|Having finished the project, the manager thanked by the team.|Having finished the project, the team was thanked by the manager.;Having finished the project, the team thanked the manager.|Match the participle to the right subject.
            A|Exhausted after the long journey, the travellers, most of whom were students, fell asleep immediately.
            T|Combine into one clear sentence.|The bridge was opened in 2020. It connects two islands. It is three kilometres long. It cost two billion rupees.|Opened in 2020, the three-kilometre bridge, which connects two islands, cost two billion rupees.;The three-kilometre bridge, which was opened in 2020 and connects two islands, cost two billion rupees.|One main clause with attached details.
            T|Combine into one clear sentence.|She studied medicine in Delhi. She then worked in a rural clinic. She is now a health minister. She is known for her work on vaccines.|Having studied medicine in Delhi and worked in a rural clinic, she is now a health minister known for her work on vaccines.|Participle + reduced relative.
            W|Write one long, clear sentence (at least 25 words) describing a person or place, combining at least four pieces of information around one main clause.|Founded over two hundred years ago and still run by the same family, the bookshop on Park Street, which sells rare maps as well as books, is a favourite meeting place for local writers.|25
            """),
    )
}
