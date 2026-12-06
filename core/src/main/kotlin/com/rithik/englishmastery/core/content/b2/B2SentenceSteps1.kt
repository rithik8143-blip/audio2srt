package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 Sentence Construction steps 1–13 (lesson ids sc-b2-*). */
internal object B2SentenceSteps1 {
    val all = listOf(
        A2Step("participle-openings", "Opening with participle clauses", "Having finished…, Walking home…, Built in 1900…", listOf("b2-participle-clauses-ing", "b2-participle-clauses-having-past"), CLAUSES,
            listOf(Sec("Three kinds of participle clause", "A participle clause replaces a full clause and makes writing more compact. Use -ing for actions at the same time or a reason, having + past participle for an earlier action, and a past participle for a passive meaning.",
                "Walking along the beach, we found a message in a bottle.", "Having saved enough money, she bought a flat.", "Built in 1890, the bridge is still in use."),
                Sec("The subject must match", "The subject of the main clause must be the person or thing doing the participle action. Otherwise the sentence becomes confusing or funny.",
                    "Arriving at the station, I saw that the train had left.", "✗ Arriving at the station, the train had left. | The train didn't arrive at the station; I did.")), """
            F|___ finished the report, she went home early.|Having|Earlier action: Having + past participle.
            F|___ in 1925, the cinema is the oldest in the city.|Built;Opened|Passive meaning: past participle.
            F|___ the noise, I closed the window.|Hearing|Same time / reason: -ing.
            F|Not ___ what to say, he stayed silent.|knowing|Negative participle: Not + -ing.
            M|Which sentence is correct?|Having lost his keys, Raj had to wait outside.|Having lost his keys, the door was locked.|Lost his keys, Raj had to wait outside.|The subject (Raj) did the participle action.
            M|Which sentence means 'because she was tired'?|Feeling tired, she went to bed early.|Having tired, she went to bed early.|Tired feeling, she went to bed early.|-ing = reason.
            M|Choose the best sentence.|Written in simple language, the book is ideal for beginners.|Writing in simple language, the book is ideal for beginners.|Having written in simple language, the book is ideal.|The book is written (passive).
            C|She graduated. Then she moved to Delhi.|Having graduated, she moved to Delhi.;After graduating, she moved to Delhi.|Earlier action → having + past participle.
            C|The museum was designed by a famous architect. It attracts thousands of visitors.|Designed by a famous architect, the museum attracts thousands of visitors.|Passive → past participle.
            C|He didn't have a map. He got lost twice.|Not having a map, he got lost twice.;Having no map, he got lost twice.|Reason → negative participle.
            C|I was walking to work. I met an old friend.|Walking to work, I met an old friend.;While walking to work, I met an old friend.|Same time → -ing.
            X|Having tired, she went to bed.|Being tired, she went to bed.;Feeling tired, she went to bed.|'Tired' is an adjective: use Being / Feeling + tired.
            X|Driving through the hills, the scenery was beautiful.|Driving through the hills, we saw beautiful scenery.;Driving through the hills, I enjoyed the beautiful scenery.|The scenery wasn't driving: give the participle the right subject.
            A|Having checked the figures twice, the accountant signed the report.
            T|Start with a participle clause.|Because I didn't know the way, I asked a police officer.|Not knowing the way, I asked a police officer.|Negative reason → Not + -ing.
            T|Start with a participle clause.|The letter was found in an old drawer, and it revealed a family secret.|Found in an old drawer, the letter revealed a family secret.|Passive → past participle.
            W|Write two sentences about your day that begin with participle clauses (one -ing, one having + past participle).|Having finished my work early, I went for a long walk. Walking past the lake, I saw a family of ducks.|14
            """),
        A2Step("reduced-relatives", "Shortening relative clauses", "people living nearby, the car parked outside", listOf("b2-reduced-relative-clauses"), CLAUSES,
            listOf(Sec("Active: -ing", "A relative clause with an active verb can often be shortened to -ing: people who live nearby → people living nearby. This makes descriptions tighter.",
                "Anyone who wants to join → Anyone wanting to join", "The woman who is sitting by the window is my aunt. → The woman sitting by the window is my aunt."),
                Sec("Passive: past participle", "A passive relative clause can be shortened to a past participle: the car that was parked outside → the car parked outside.",
                    "The goods that were ordered last week have arrived. → The goods ordered last week have arrived.", "Most of the people invited to the event were students.")), """
            F|Passengers ___ for Chennai should go to gate 12. (who are travelling)|travelling;traveling|Active → -ing.
            F|The proposals ___ at the meeting were approved. (that were discussed)|discussed|Passive → past participle.
            F|Anyone ___ more information should contact the office. (who needs)|needing|Active → -ing.
            F|Most of the paintings ___ in the exhibition are for sale. (that are shown)|shown;displayed|Passive → past participle.
            M|Which is the correct shortened form of 'The man who was arrested last night'?|The man arrested last night|The man arresting last night|The man was arrested last night|Passive → past participle.
            M|Which is the correct shortened form of 'Students who study abroad'?|Students studying abroad|Students studied abroad|Students to study abroad|Active → -ing.
            M|Which sentence is correct?|The houses built near the river were flooded.|The houses building near the river were flooded.|The houses were built near the river were flooded.|Passive → built.
            C|The parcel arrived yesterday. It was sent from Japan.|The parcel sent from Japan arrived yesterday.|Passive → sent.
            C|There's a boy outside. He is waiting for you.|There's a boy outside waiting for you.;There's a boy waiting for you outside.|Active → waiting.
            C|Many people took part in the survey. Most of them were under thirty.|Most of the people taking part in the survey were under thirty.;Most of the people who took part in the survey were under thirty.|Combine with a reduced or full relative clause.
            X|The books borrowing from the library must be returned by Friday.|The books borrowed from the library must be returned by Friday.|The books are borrowed (passive).
            X|People lived in the area are worried about the new road.|People living in the area are worried about the new road.|Active → -ing.
            A|The documents attached to this email explain the new policy.
            T|Shorten the relative clause.|The woman who is talking to the manager is a journalist.|The woman talking to the manager is a journalist.|Active → -ing.
            T|Shorten the relative clause.|Any equipment that is left in the room will be removed.|Any equipment left in the room will be removed.|Passive → past participle.
            W|Describe a photo of a busy street in two sentences, using at least two reduced relative clauses.|In the photo, there are people waiting at a bus stop and children playing near a fountain. The shop windows, decorated with lights, make the street look cheerful.|14
            """),
        A2Step("relative-prepositions", "Relative clauses with prepositions and quantifiers", "the person to whom…, most of which…", listOf("b2-relative-prepositions", "b2-relative-which-quantifiers"), CLAUSES,
            listOf(Sec("Preposition position", "In formal English, the preposition goes before whom or which: the person to whom I spoke. In informal English, it goes at the end: the person I spoke to.",
                "The company for which she works is based in Pune.", "The company she works for is based in Pune.", "✗ The company for that she works | Don't use 'that' after a preposition."),
                Sec("Quantifier + of whom / of which", "To add information about part of a group, use some of whom, most of which, none of whom, both of which, etc. after a comma.",
                    "I've got thirty students, most of whom speak three languages.", "She wrote four novels, two of which became films.")), """
            F|The colleague with ___ I share an office is on holiday.|whom|Formal: preposition + whom.
            F|He gave me three books, none of ___ I had read.|which|Things → of which.
            F|The guests, most of ___ were family, stayed until midnight.|whom|People → of whom.
            F|That's the project ___ which I spent two years.|on|'spend time on' → on which.
            M|Which sentence is the most formal and correct?|The issue to which you refer has been resolved.|The issue which you refer to it has been resolved.|The issue to that you refer has been resolved.|Preposition + which.
            M|Which sentence is correct?|I applied for five jobs, two of which offered me interviews.|I applied for five jobs, two of them offered me interviews.|I applied for five jobs, two of that offered me interviews.|Quantifier + of which.
            M|Choose the correct option.|The people I work with are very friendly.|The people with I work are very friendly.|The people whom I work are very friendly with.|Informal: preposition at the end.
            C|I sent letters to ten companies. Three of them replied.|I sent letters to ten companies, three of which replied.|Quantifier + of which.
            C|We met several tourists. Most of them were from Germany.|We met several tourists, most of whom were from Germany.|Quantifier + of whom.
            C|This is the house. My grandfather was born in it.|This is the house in which my grandfather was born.;This is the house where my grandfather was born.;This is the house my grandfather was born in.|Preposition + which, where or end position.
            X|The person to who I spoke was very helpful.|The person to whom I spoke was very helpful.|After a preposition, use whom.
            X|She has two brothers, both of them are doctors.|She has two brothers, both of whom are doctors.|Use of whom to join the clauses.
            A|The conference, most of which was held online, attracted thousands.
            T|Make the sentence formal.|That's the topic I want to talk about.|That's the topic about which I want to talk.|Preposition before which.
            T|Join with a quantifier.|We tested twenty samples. All of them were clean.|We tested twenty samples, all of which were clean.|Quantifier + of which.
            W|Write two sentences about your family or colleagues using 'most of whom' or 'some of which' and a formal preposition + whom/which.|I have six cousins, most of whom live abroad. The cousin with whom I am closest works as a nurse in Canada.|14
            """),
        A2Step("noun-clause-sentences", "Building sentences with noun clauses", "What surprised me was…, Whether we go depends on…", listOf("b2-noun-clauses"), CLAUSES,
            listOf(Sec("Clauses as subjects", "A whole clause can be the subject of a sentence: What he said, Whether it works, How they did it, That he resigned. The verb after it is singular.",
                "What surprised me was the price.", "Whether we travel depends on the weather.", "How she managed it is a mystery."),
                Sec("Clauses as objects", "After verbs like know, wonder, explain, depend on, noun clauses use statement word order, not question word order.",
                    "I don't know where she lives.", "It depends on how much it costs.", "✗ I wonder what time is it. | Use statement order: what time it is.")), """
            F|___ he said at the meeting upset everyone.|What|What + clause as subject.
            F|___ we go ahead depends on the budget.|Whether|Whether = if (as a subject).
            F|I can't remember where I ___ my glasses.|put;left|Statement order after where.
            F|How they built it without machines ___ still a mystery.|is;remains|Clause subject → singular verb.
            M|Which sentence is correct?|Could you tell me when the next train leaves?|Could you tell me when does the next train leave?|Could you tell me when leaves the next train?|Statement order in noun clauses.
            M|Which sentence is correct?|What we need are more volunteers.|What do we need is more volunteers.|That we need is more volunteers.|What + statement order.
            M|Choose the best sentence.|It depends on whether we get funding.|It depends on if we get funding.|It depends whether on we get funding.|After a preposition, use whether, not if.
            C|He resigned. This shocked everyone.|That he resigned shocked everyone.;The fact that he resigned shocked everyone.;What shocked everyone was that he resigned.|Clause as subject.
            C|Where will the meeting be? I'm not sure.|I'm not sure where the meeting will be.|Statement order.
            C|Will they accept the offer? It's unclear.|It's unclear whether they will accept the offer.;Whether they will accept the offer is unclear.|Whether-clause.
            X|I wonder why is she always late.|I wonder why she is always late.|Statement order after wonder.
            X|What I need it is a long holiday.|What I need is a long holiday.|Don't repeat the subject with 'it'.
            A|What matters most is how we treat each other.
            T|Start the sentence with 'What'.|I really need some sleep.|What I really need is some sleep.|What-clause as subject.
            T|Begin with 'Whether'.|It isn't clear if the shop is open on Sundays.|Whether the shop is open on Sundays isn't clear.|Whether-clause as subject.
            W|Write two sentences about a decision you need to make, using a 'whether' clause and a 'what' clause.|Whether I take the new job depends on the salary. What worries me most is the long commute.|12
            """),
        A2Step("cleft-sentences", "Cleft sentences for focus", "It was Priya who…, What I love is…, All I want is…", listOf("b2-cleft-it", "b2-cleft-what-all"), STYLE,
            listOf(Sec("It-clefts", "It + be + focus + who/that… puts the spotlight on one part of the sentence, often to correct or contrast.",
                "Priya found the mistake. → It was Priya who found the mistake (not Arun).", "It's the noise that bothers me, not the heat."),
                Sec("What- and all-clefts", "What + clause + be + focus emphasises the important information at the end. All… means 'the only thing'.",
                    "What I love about Kochi is the food.", "All I want is a quiet evening.", "What happened was that the server crashed.")), """
            F|It was my sister ___ taught me to drive.|who;that|It-cleft: who/that.
            F|___ I need is a cup of tea.|What;All|What/All-cleft.
            F|It wasn't the price ___ worried me; it was the quality.|that|It-cleft with that.
            F|What happened ___ that the power failed.|was|What happened was that…
            M|Which sentence emphasises the time?|It was in 2019 that we first met.|We first met in 2019.|In 2019 we were meeting first.|It-cleft focuses on 2019.
            M|Which sentence means 'I only want to sleep'?|All I want to do is sleep.|What I want to do sleeps.|It is I who want to sleep.|All-cleft = only.
            M|Choose the correct cleft sentence.|What annoys me is people talking during films.|What annoys me are people talk during films.|It annoys me what is people talking.|What + clause + is + focus.
            C|Ravi broke the window. (Focus on Ravi.)|It was Ravi who broke the window.;It was Ravi that broke the window.|It-cleft.
            C|I love the people in this city. (Focus on 'the people'.)|What I love about this city is the people.;What I love in this city is the people.|What-cleft.
            C|We only need two more days. (Use 'All'.)|All we need is two more days.|All-cleft.
            X|What she wants it is an apology.|What she wants is an apology.|No extra 'it'.
            X|It was my brother who he called the ambulance.|It was my brother who called the ambulance.|No extra subject pronoun.
            A|It was only later that I realised my mistake.
            T|Rewrite to emphasise 'the cost'.|The cost worries me.|What worries me is the cost.;It's the cost that worries me.|Cleft for focus.
            T|Rewrite to correct: 'Did Sara organise the trip?' (No, Meena did.)|Meena organised the trip.|It was Meena who organised the trip.;It was Meena that organised the trip.|It-cleft for correction.
            W|Write two cleft sentences about your city or job: one 'What I…' and one 'It is/was… that/who…'.|What I love most about my job is the variety. It was my first manager who encouraged me to apply for it.|14
            """),
        A2Step("inversion-emphasis", "Inversion for emphasis", "Never have I…, Not only…, Hardly had…", listOf("b2-negative-inversion", "b2-inversion-only-hardly-no-sooner"), WORD_ORDER,
            listOf(Sec("Negative adverbial + question order", "In formal or dramatic English, a negative or limiting expression at the start is followed by auxiliary + subject: Never have I…, Rarely do we…, Not only did she…, Under no circumstances should you…",
                "I have never seen such a view. → Never have I seen such a view.", "She not only sings but also writes. → Not only does she sing, but she also writes."),
                Sec("Time: hardly / no sooner / only when", "Hardly had… when…, No sooner had… than… and Only when / Only after… describe one event quickly following another or a delayed realisation.",
                    "Hardly had we sat down when the phone rang.", "No sooner had I arrived than it started to rain.", "Only when I got home did I notice the scratch.")), """
            F|Never ___ I tasted such delicious mangoes.|have|Never + have + subject.
            F|Not only ___ he forget my birthday, but he also lost my present.|did|Not only + did + subject.
            F|Hardly ___ we arrived when the concert began.|had|Hardly had + subject + past participle.
            F|Only after the meeting ___ I realise my mistake.|did|Only after + did + subject.
            M|Which sentence is correct?|Rarely do we see snow in this region.|Rarely we see snow in this region.|Rarely we do see snow in this region.|Auxiliary before subject.
            M|Which sentence is correct?|No sooner had she left than it began to rain.|No sooner she had left than it began to rain.|No sooner had she left when it began to rain.|No sooner had… than…
            M|Choose the correct sentence.|Under no circumstances should you open this door.|Under no circumstances you should open this door.|Under no circumstances should open you this door.|Should + subject.
            C|I had just closed my eyes. The baby started crying. (Hardly)|Hardly had I closed my eyes when the baby started crying.|Hardly had… when…
            C|She is a talented musician. She is also an excellent teacher. (Not only)|Not only is she a talented musician, but she is also an excellent teacher.;Not only is she a talented musician, but she's also an excellent teacher.|Not only + is + subject.
            C|I understood the problem only when I read the report. (Only when)|Only when I read the report did I understand the problem.|Only when… + did + subject.
            X|Never I have eaten such spicy food.|Never have I eaten such spicy food.|Inversion: have + I.
            X|Not only he speaks French, but also German.|Not only does he speak French, but also German.;Not only does he speak French, but he also speaks German.|Not only + does + subject.
            A|Seldom have I met such a generous person.
            T|Begin with 'Little'.|She didn't realise how much trouble she was in.|Little did she realise how much trouble she was in.|Little + did + subject.
            T|Begin with 'Only then'.|We understood the danger only then.|Only then did we understand the danger.|Only then + did + subject.
            W|Write two dramatic sentences about a memorable experience using inversion (e.g. Never have I…, Hardly had…).|Never have I felt so nervous as on the day of my first interview. Hardly had I sat down when the manager asked me a question I couldn't answer.|16
            """),
        A2Step("concession-sentences", "Concession and contrast in complex sentences", "Although…, Despite…, Much as…, However hard…", listOf("b2-concession-advanced", "b2-contrast-whereas-nevertheless"), CLAUSES,
            listOf(Sec("Range of concession structures", "B2 writers vary how they show contrast: although / even though + clause; despite / in spite of + noun or -ing; much as I…; however + adjective + clause; adjective + as/though + clause.",
                "Despite having little money, they travelled widely.", "Much as I admire her, I can't agree.", "Tired as she was, she finished the essay.", "However hard I try, I can't remember his name."),
                Sec("Contrasting two facts", "Whereas and while contrast two different facts in one sentence. Nevertheless and nonetheless start a new sentence or clause and mean 'but despite that'.",
                    "My brother loves cities, whereas I prefer the countryside.", "The plan was risky. Nevertheless, we decided to go ahead.")), """
            F|___ having trained for months, he didn't finish the race.|Despite;Notwithstanding|Despite + -ing.
            F|___ as I like him, I don't trust him.|Much|Much as = although (formal).
            F|___ hard she worked, she never felt it was enough.|However|However + adjective/adverb + clause.
            F|My sister is very outgoing, ___ I'm quite shy.|whereas;while|Contrast two facts.
            M|Which sentence is correct?|Despite the rain, the match continued.|Despite it was raining, the match continued.|Despite of the rain, the match continued.|Despite + noun.
            M|Which sentence is correct?|Strange as it may seem, I enjoy exams.|As strange it may seem, I enjoy exams.|Strange though may it seem, I enjoy exams.|Adjective + as + clause.
            M|Choose the best linker: 'The hotel was expensive. ___, it was worth it.'|Nevertheless|Whereas|Despite|Nevertheless begins a new clause.
            C|The film had excellent reviews. Few people went to see it. (Despite)|Despite the excellent reviews, few people went to see the film.;Despite having excellent reviews, the film attracted few people.|Despite + noun / -ing.
            C|I respect your opinion. I can't accept it. (Much as)|Much as I respect your opinion, I can't accept it.|Much as + clause.
            C|She was exhausted. She kept working. (Exhausted as)|Exhausted as she was, she kept working.;Exhausted though she was, she kept working.|Adjective + as + clause.
            X|Although the weather was bad, but we went out.|Although the weather was bad, we went out.;The weather was bad, but we went out.|Don't use although and but together.
            X|In spite of he was ill, he came to work.|In spite of being ill, he came to work.;Although he was ill, he came to work.|In spite of + -ing or noun.
            A|However carefully I explain it, he never understands.
            T|Rewrite with 'Even though'.|In spite of having a map, we got lost.|Even though we had a map, we got lost.|Even though + clause.
            T|Rewrite with 'whereas'.|My father gets up early. My mother prefers to sleep late.|My father gets up early, whereas my mother prefers to sleep late.|Whereas contrasts two facts.
            W|Write two sentences about a difficult decision using two different concession structures (e.g. Much as…, Despite…).|Much as I love living in Mumbai, the rent is becoming impossible. Despite earning more than last year, I save less every month.|14
            """),
        A2Step("nominalisation", "Nominalisation for formal style", "decide → decision, increase → an increase in", listOf("b2-formal-informal-grammar"), STYLE,
            listOf(Sec("Verbs and adjectives become nouns", "Formal and academic writing often turns verbs and adjectives into nouns. This makes sentences more compact and objective.",
                "The company decided to close the factory, which shocked workers. → The company's decision to close the factory shocked workers.", "Prices rose sharply. → There was a sharp rise in prices."),
                Sec("Typical noun patterns", "Learn the noun with its preposition: an increase in, a reduction in, a decline in, the impact of … on, the introduction of, a lack of, the failure to.",
                    "the introduction of new rules", "a significant reduction in waste", "the impact of tourism on local culture")), """
            F|There has been a sharp ___ in the number of cyclists. (increase)|increase;rise|Noun + in.
            F|The ___ of the new system took six months. (introduce)|introduction|introduce → introduction.
            F|The ___ of funding forced the project to stop. (lack)|lack|a lack of + noun.
            F|The government's ___ to raise taxes was unpopular. (decide)|decision|decide → decision.
            M|Which sentence is the most formal?|The closure of the factory led to the loss of 300 jobs.|They closed the factory, so 300 people lost their jobs.|The factory closed and loads of people lost jobs.|Nominalisation sounds formal.
            M|Which preposition follows 'reduction'?|in|of|on|a reduction in.
            M|Which is the noun form of 'fail' in 'He failed to reply'?|his failure to reply|his failing reply|his fail to reply|fail → failure.
            C|Unemployment fell. This was because new factories opened.|The fall in unemployment was due to the opening of new factories.;The opening of new factories led to a fall in unemployment.|Nominalise both parts.
            C|The council introduced parking charges. Traffic fell by 20%.|The introduction of parking charges led to a 20% fall in traffic.;Following the introduction of parking charges, traffic fell by 20%.|introduce → introduction.
            C|Tourism has affected local culture. We need to study how.|We need to study the impact of tourism on local culture.;The impact of tourism on local culture needs to be studied.|the impact of … on…
            X|There was a significant increase of prices last year.|There was a significant increase in prices last year.|an increase in.
            X|The impact of social media to teenagers is complex.|The impact of social media on teenagers is complex.|the impact of … on…
            A|The introduction of online forms has reduced waiting times.
            T|Nominalise the verb.|They analysed the data carefully, which revealed several errors.|Careful analysis of the data revealed several errors.;A careful analysis of the data revealed several errors.|analyse → analysis.
            T|Nominalise the adjective.|Because the roads were dangerous, the race was cancelled.|The race was cancelled because of the danger of the roads.;Due to the dangerous condition of the roads, the race was cancelled.|Formal noun phrase.
            W|Rewrite this informal sentence in a formal, nominalised style: 'Lots of people moved to the city, so houses got much more expensive.'|The large-scale migration to the city led to a sharp increase in house prices.|10
            """),
        A2Step("hedged-claims", "Hedging claims", "may well, tend to, it appears that, to some extent", listOf("b2-hedging", "b2-may-well-could-well"), STYLE,
            listOf(Sec("Why hedge?", "Strong claims ('This proves…', 'Everyone…') are easy to attack. Careful writers soften claims to match the evidence, using modals, verbs, adverbs and quantity words.",
                "Social media causes anxiety. → Social media may contribute to anxiety in some users.", "This proves the plan works. → This suggests that the plan may be effective."),
                Sec("Hedging tools", "Modals: may, might, could, may well. Verbs: appear to, seem to, tend to, suggest. Adverbs: possibly, probably, largely, arguably. Quantities: many, some, to some extent.",
                    "Prices may well rise further.", "Young people tend to use public transport more.", "The results are, to some extent, encouraging.")), """
            F|The results ___ that the treatment is effective. (proves → softer)|suggest;indicate|suggest is more cautious than prove.
            F|Older drivers ___ to have fewer accidents. (generally do)|tend|tend to = usually.
            F|Prices ___ well increase again next year.|may;could|may well = it is quite likely.
            F|It ___ that the system was not tested properly.|appears;seems|It appears that…
            M|Which sentence is appropriately hedged?|This may partly explain the fall in sales.|This definitely explains everything.|This is the only reason for the fall.|Hedged claim.
            M|Which sentence is the most cautious?|There appears to be a link between sleep and memory.|Sleep controls memory.|Sleep always improves memory.|appears to be = cautious.
            M|Choose the best academic sentence.|To some extent, the policy has been successful.|The policy is totally amazing.|Everyone agrees that the policy worked.|'To some extent' limits the claim.
            C|Video games cause violence. (Hedge the claim.)|Some video games may contribute to aggressive behaviour.;Video games may be linked to violence in some cases.;There may be a link between some video games and violence.|Soften with may / some / link.
            C|Everyone prefers working from home. (Hedge the claim.)|Many people seem to prefer working from home.;Most people tend to prefer working from home.;Many people appear to prefer working from home.|Quantity + hedging verb.
            C|The new law will reduce crime. (Hedge the claim.)|The new law may well reduce crime.;The new law could help to reduce crime.;The new law is likely to reduce crime.|Modal hedging.
            X|This study proves that coffee is always healthy.|This study suggests that coffee may be healthy.;This study suggests that coffee can be healthy.|Avoid overclaiming.
            X|The results seems to show a clear pattern.|The results seem to show a clear pattern.|Plural subject: seem.
            A|These figures could be explained in several different ways.
            T|Hedge this claim.|Tourism destroys local culture.|Tourism can damage local culture.;Tourism may have a negative effect on local culture.;Tourism can, to some extent, damage local culture.|Modal + softer verb.
            T|Make this claim more cautious using 'tend to'.|Teenagers sleep later than adults.|Teenagers tend to sleep later than adults.|tend to = generally.
            W|Write two hedged sentences about the effect of smartphones on children, using different hedging tools.|Smartphones may well affect children's concentration. Children who use them late at night tend to sleep less.|12
            """),
        A2Step("impersonal-reporting", "Impersonal reporting structures", "It is believed that…, He is said to…", listOf("b2-it-is-said-that", "b2-he-is-said-to"), PASSIVE_VOICE,
            listOf(Sec("It + passive + that", "To report general beliefs without naming who believes them, use It is said / believed / thought / reported / expected that…",
                "People say that the temple is 800 years old. → It is said that the temple is 800 years old.", "It is expected that prices will rise."),
                Sec("Subject + passive + to-infinitive", "You can also make the person or thing the subject: He is said to be… / She is thought to have left… Use to have + past participle for the past.",
                    "The temple is said to be 800 years old.", "The thief is believed to have escaped through the window.", "The minister is expected to resign.")), """
            F|It is ___ that the museum will reopen next year.|expected;thought;believed|It is + reporting verb + that.
            F|The castle is said ___ haunted.|to be|is said to be.
            F|The suspect is believed to ___ left the country.|have|Past: to have + past participle.
            F|It ___ reported that several people were injured.|was;has been|It was reported that…
            M|Which sentence is correct?|She is thought to be the best surgeon in the city.|She is thought that she is the best surgeon.|It is thought her to be the best surgeon.|Subject + passive + to-infinitive.
            M|Which sentence talks about the past?|He is believed to have stolen the money.|He is believed to steal the money.|He believes to have stolen the money.|to have + past participle.
            M|Choose the correct sentence.|It is reported that the fire started in the kitchen.|It reports that the fire started in the kitchen.|It is reported the fire to start in the kitchen.|It is reported that…
            C|People believe that the painting is a fake. (It)|It is believed that the painting is a fake.|It + passive + that.
            C|People believe that the painting is a fake. (The painting)|The painting is believed to be a fake.|Subject + passive + to be.
            C|Reports say that the company lost millions last year. (The company)|The company is reported to have lost millions last year.|to have + past participle.
            X|It is said the island to be beautiful.|The island is said to be beautiful.;It is said that the island is beautiful.|Use one structure correctly.
            X|He is thought to have leave yesterday.|He is thought to have left yesterday.|to have + past participle.
            A|The new bridge is expected to open next spring.
            T|Rewrite beginning with 'The singer'.|People say that the singer earns millions every year.|The singer is said to earn millions every year.|is said to + base form.
            T|Rewrite beginning with 'It'.|Experts think that the earthquake caused the damage.|It is thought that the earthquake caused the damage.|It is thought that…
            W|Write two sentences about a famous place or person using impersonal structures (one 'It is said that…', one '… is believed to…').|It is said that the fort was built in a single year. The king is believed to have used thousands of workers.|14
            """),
        A2Step("conditional-variety", "Varying conditional sentences", "unless, provided that, as long as, should, were, had", listOf("b2-if-alternatives", "b2-inverted-conditionals"), CONDITIONALS,
            listOf(Sec("Alternatives to if", "Unless = if not. Provided (that), providing, as long as, on condition that = only if. Suppose / supposing = imagine if. In case = as a precaution.",
                "You can borrow my car as long as you return it by six.", "Unless we leave now, we'll miss the train.", "Take an umbrella in case it rains."),
                Sec("Inverted conditionals (formal)", "In formal English, drop if and invert: Should you need help… (= If you need), Were I in your position… (= If I were), Had I known… (= If I had known).",
                    "Should you have any questions, please contact us.", "Were the price lower, more people would buy it.", "Had we left earlier, we would have caught the flight.")), """
            F|___ you have any questions, please call reception.|Should|Should + subject = If (formal).
            F|We'll go to the beach ___ it rains.|unless|unless = if not.
            F|___ I known about the meeting, I would have come.|Had|Had + subject + past participle.
            F|You can stay, ___ long as you're quiet.|as|as long as = only if.
            M|Which sentence means 'If I were you'?|Were I you, I would accept the offer.|Was I you, I would accept the offer.|Had I been you, I accept the offer.|Were + subject.
            M|Which sentence is correct?|I'll lend you the money provided that you pay me back next week.|I'll lend you the money provided that you will pay me back next week.|I'll lend you the money unless you pay me back next week.|Present after provided that.
            M|Choose the best option: 'Take some snacks ___ you get hungry.'|in case|unless|provided that|in case = as a precaution.
            C|If you don't hurry, you'll be late. (Unless)|Unless you hurry, you'll be late.;Unless you hurry, you will be late.|unless = if not.
            C|If I had known it was your birthday, I would have bought a present. (Had)|Had I known it was your birthday, I would have bought a present.|Inverted third conditional.
            C|If you need more information, please contact us. (Should)|Should you need more information, please contact us.|Inverted first conditional.
            X|Unless you don't study, you'll fail.|Unless you study, you'll fail.;If you don't study, you'll fail.|Unless already means 'if not'.
            X|Had I knew, I would have helped.|Had I known, I would have helped.|Had + past participle.
            A|Were I to win the lottery, I would travel the world.
            T|Rewrite with 'as long as'.|You can use my laptop, but only if you're careful with it.|You can use my laptop as long as you're careful with it.;You can use my laptop as long as you are careful with it.|as long as = on condition that.
            T|Rewrite formally with 'Should'.|If the problem continues, please inform the manager.|Should the problem continue, please inform the manager.|Should + base form.
            W|Write two sentences for a formal letter using inverted conditionals (Should…, Had…).|Should you require any further information, please do not hesitate to contact me. Had I received your letter earlier, I would have replied immediately.|16
            """),
        A2Step("mixed-conditional-sentences", "Mixed conditional sentences", "If I had…, I would be…; If I were…, I would have…", listOf("b2-mixed-conditional-past-present", "b2-mixed-conditional-present-past"), CONDITIONALS,
            listOf(Sec("Past cause, present result", "If + past perfect, would + base form: a different past would change the present.",
                "If I had studied medicine, I would be a doctor now.", "If she hadn't moved to Pune, she wouldn't know her husband."),
                Sec("Present cause, past result", "If + past simple, would have + past participle: a different general situation would have changed a past event.",
                    "If I were more organised, I wouldn't have missed the deadline.", "If he spoke Spanish, he would have got the job in Madrid.")), """
            F|If I had taken the job, I ___ be living in Dubai now.|would|Past cause → present result.
            F|If she ___ so shy, she would have spoken at the meeting.|weren't;wasn't|Present cause → past result.
            F|If we hadn't missed the bus, we ___ be home by now.|would|would + base form for now.
            F|If I ___ afraid of heights, I would have climbed the tower.|weren't;wasn't|Present situation → past result.
            M|Which sentence describes a past cause with a present result?|If I had saved money, I would have a car now.|If I saved money, I would have had a car.|If I save money, I will have a car.|had + pp → would + base.
            M|Which sentence describes a present cause with a past result?|If I were taller, I would have joined the basketball team.|If I had been taller, I would join the team now.|If I am taller, I will join.|were → would have + pp.
            M|Choose the correct sentence.|If he hadn't broken his leg, he would be playing tonight.|If he didn't break his leg, he would be playing tonight.|If he hadn't broken his leg, he would have played tonight now.|Past event → present result.
            C|I didn't learn to swim as a child. I'm nervous near water now.|If I had learnt to swim as a child, I wouldn't be nervous near water now.;If I had learned to swim as a child, I wouldn't be nervous near water now.|Mixed: past → present.
            C|She isn't patient. She shouted at the customer yesterday.|If she were more patient, she wouldn't have shouted at the customer yesterday.;If she was more patient, she wouldn't have shouted at the customer yesterday.|Mixed: present → past.
            C|We didn't book a table. We're waiting in a long queue now.|If we had booked a table, we wouldn't be waiting in a long queue now.|Mixed: past → present.
            X|If I would have gone to university, I would have a better job now.|If I had gone to university, I would have a better job now.|No 'would' in the if-clause.
            X|If I wasn't so busy, I would come to your party last night.|If I weren't so busy, I would have come to your party last night.;If I wasn't so busy, I would have come to your party last night.|Past result → would have + pp.
            A|If I had listened to my parents, I would be a lawyer now.
            T|Write a mixed conditional.|I didn't accept the offer, so I don't live in London now.|If I had accepted the offer, I would live in London now.;If I had accepted the offer, I would be living in London now.|Past → present.
            T|Write a mixed conditional.|I'm not good at maths, so I didn't become an engineer.|If I were good at maths, I would have become an engineer.;If I was good at maths, I would have become an engineer.|Present → past.
            W|Write one mixed conditional about a past decision that affects your life now, and one about your personality and a past event.|If I hadn't moved to Bengaluru, I wouldn't have so many friends from different states. If I were more patient, I wouldn't have argued with my brother last week.|18
            """),
        A2Step("cause-effect-sentences", "Expressing cause and effect precisely", "lead to, result in, stem from, contribute to", listOf("b2-cause-effect-verbs"), WORD_CHOICE,
            listOf(Sec("Cause → effect verbs", "Formal verbs show how a cause produces an effect: lead to, result in, bring about, give rise to, contribute to (one of several causes), trigger (start suddenly).",
                "Heavy rain led to flooding in several districts.", "Poor diet can contribute to heart disease.", "The announcement triggered protests."),
                Sec("Effect ← cause verbs", "Reverse the direction with result from, stem from, arise from, be caused by, be due to, be attributed to.",
                    "Many accidents result from tiredness.", "The problem stems from poor communication.", "The delay was due to a technical fault.")), """
            F|The new policy ___ to a sharp fall in unemployment.|led|lead to + noun.
            F|Most road accidents result ___ human error.|from|result from = be caused by.
            F|Stress can ___ to poor sleep.|contribute;lead|contribute to = be one cause of.
            F|Their disagreement ___ from a simple misunderstanding.|stemmed;arose;resulted|stem from = originate in.
            M|Which sentence is correct?|Lack of exercise can result in weight gain.|Lack of exercise can result from weight gain to.|Lack of exercise results weight gain.|result in + effect.
            M|Which sentence has the cause and effect in the right direction?|The fire was caused by faulty wiring.|Faulty wiring was caused by the fire.|The fire resulted in faulty wiring.|Wiring → fire.
            M|Which verb means 'start something suddenly'?|trigger|stem|contribute|trigger = cause suddenly.
            C|There were heavy snowfalls. Many flights were cancelled. (result in)|Heavy snowfalls resulted in the cancellation of many flights.;The heavy snowfalls resulted in many flights being cancelled.|cause + result in + effect.
            C|The company lost customers. This was because of poor service. (stem from)|The company's loss of customers stemmed from poor service.;The loss of customers stemmed from poor service.|effect + stem from + cause.
            C|Rising rents are one reason why young people leave the city. (contribute to)|Rising rents contribute to young people leaving the city.;Rising rents are contributing to young people leaving the city.|contribute to = one cause.
            X|The heavy rain resulted to severe flooding.|The heavy rain resulted in severe flooding.|result in (effect).
            X|His success is due to he works hard.|His success is due to hard work.;His success is due to the fact that he works hard.|due to + noun.
            A|The decision gave rise to a heated public debate.
            T|Reverse the direction using 'result from'.|Poor planning caused the delays.|The delays resulted from poor planning.|effect + result from + cause.
            T|Use 'bring about'.|The internet changed the way we communicate dramatically.|The internet brought about a dramatic change in the way we communicate.|bring about + noun.
            W|Write two sentences about the causes and effects of traffic in your city, using two different cause-effect verbs.|The rapid growth in car ownership has led to severe traffic jams. These delays, in turn, contribute to higher levels of air pollution.|14
            """),
    )
}
