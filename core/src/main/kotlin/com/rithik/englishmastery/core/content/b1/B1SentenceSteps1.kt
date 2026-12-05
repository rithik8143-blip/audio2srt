package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 Sentence Construction steps 1–13 (lesson ids sc-b1-*). */
internal object B1SentenceSteps1 {
    val all = listOf(
        A2Step("reason-result", "Reasons and results in one sentence", "because, as, since, so, that's why", listOf("b1-reason-linkers", "b1-so-such-that"), CLAUSES,
            listOf(Sec("Reason first or result first", "A good B1 sentence often shows a reason and a result together. Reason words: because, as, since, because of, due to. Result words: so, so ... that, that's why.",
                "As the roads were flooded, the schools closed early.", "The schools closed early because the roads were flooded.", "The roads were flooded, so the schools closed early."),
                Sec("Punctuation", "Put a comma after a reason clause that comes first (As it was late, ...). Put a comma before so. Don't put a comma before because in the middle of a sentence.",
                    "Since you're tired, I'll drive.", "I'll drive because you're tired.", "✗ I'll drive, because you're tired. | No comma before because in the middle.")), """
            F|___ the shop was closed, we bought milk at the petrol station.|As;Since;Because|Reason first → As / Since / Because + comma.
            F|We bought milk at the petrol station ___ the shop was closed.|because;as;since|Reason second → because.
            F|The shop was closed, ___ we bought milk at the petrol station.|so|Result → so.
            F|The match was stopped ___ of the rain.|because|because of + noun.
            F|It was ___ a long meeting that I missed lunch.|such|such a + adjective + noun + that.
            M|Which sentence is punctuated correctly?|As it was raining, we stayed inside.|As it was raining we, stayed inside.|As, it was raining we stayed inside.|Comma after the reason clause.
            M|Which sentence shows a RESULT?|The bus was late, so I took an auto.|I took an auto because the bus was late.|As the bus was late, I took an auto because.|so introduces the result.
            M|Choose the best sentence.|The flight was delayed due to heavy fog.|The flight was delayed due to there was heavy fog.|The flight was delayed because heavy fog.|due to + noun.
            C|My phone battery died. I couldn't call you.|My phone battery died, so I couldn't call you.;I couldn't call you because my phone battery died.;As my phone battery died, I couldn't call you.;Since my phone battery died, I couldn't call you.|Reason + result.
            C|There was a lot of traffic. We missed the start of the film.|There was so much traffic that we missed the start of the film.;We missed the start of the film because of the traffic.;There was a lot of traffic, so we missed the start of the film.|Reason + result.
            C|The restaurant had great reviews. We booked a table for Saturday.|As the restaurant had great reviews, we booked a table for Saturday.;The restaurant had great reviews, so we booked a table for Saturday.;We booked a table for Saturday because the restaurant had great reviews.|Reason + result.
            C|She practised every day. She won the competition.|She practised every day, so she won the competition.;She won the competition because she practised every day.;She practised every day. That's why she won the competition.|Reason + result.
            C|It was very hot. We couldn't sleep.|It was so hot that we couldn't sleep.;It was very hot, so we couldn't sleep.;We couldn't sleep because it was very hot.|so ... that / so.
            X|I stayed at home, because I was ill.|I stayed at home because I was ill.|No comma before because in the middle.
            X|Because of it was late, we took a taxi.|Because it was late, we took a taxi.;As it was late, we took a taxi.|Clause → because.
            X|The road was such narrow that the bus couldn't pass.|The road was so narrow that the bus couldn't pass.|so + adjective.
            A|As it was my first day, I arrived early.
            A|There was so much noise that I couldn't hear.
            T|Start with 'As'.|I was hungry, so I ordered a pizza.|As I was hungry, I ordered a pizza.|As + reason, result.
            T|Use 'because of'.|We stayed in because it was very cold.|We stayed in because of the cold.|because of + noun.
            T|Use 'so ... that'.|The film was very funny. We laughed all the way through.|The film was so funny that we laughed all the way through.|so + adjective + that.
            T|Use 'That's why'.|Ravi loves animals. He became a vet.|Ravi loves animals. That's why he became a vet.|That's why + result.
            W|Write two sentences about a decision you made: one with a reason first (As / Since) and one with a result (so).|As my office moved, I changed my route to work. The new route was shorter, so I started walking.|18
            W|Write a sentence with 'so ... that' and one with 'such ... that' about the weather.|It was so hot that the roads melted. It was such a wet monsoon that the river flooded.|16
            """),
        A2Step("contrast", "Contrast in one sentence", "although, even though, despite, but, while", listOf("b1-although", "b1-despite"), CLAUSES,
            listOf(Sec("Two ideas that don't match", "Use but in the middle, although / even though with a clause, and despite / in spite of with a noun or -ing.",
                "The hotel was cheap, but it was clean.", "Although the hotel was cheap, it was clean.", "Despite the low price, the hotel was clean."),
                Sec("while for comparing two people or things", "while (or whereas) can compare two different facts in one sentence.",
                    "My brother loves cricket, while I prefer football.", "✗ Although it was late, but we stayed. | Don't use although and but together.")), """
            F|___ it was late, the shop was still open.|Although;Even though|although + clause.
            F|___ the late hour, the shop was still open.|Despite;In spite of|despite + noun.
            F|The shop was still open ___ it was late.|although;even though|Contrast.
            F|My sister is very quiet, ___ I talk all the time.|while;whereas;but|while compares two people.
            F|Despite ___ (have) little money, they were happy.|having|despite + -ing.
            M|Which sentence is correct?|Although he was tired, he finished the report.|Although he was tired, but he finished the report.|Despite he was tired, he finished the report.|although + clause, no but.
            M|Which sentence compares two people?|I like the mountains, while my wife prefers the beach.|I like the mountains although the beach.|Despite the mountains, I like the beach.|while = compare two facts.
            M|Choose the best sentence.|In spite of the rain, the wedding was beautiful.|In spite the rain, the wedding was beautiful.|In spite of it rained, the wedding was beautiful.|in spite of + noun.
            C|He has a good salary. He never saves any money.|Although he has a good salary, he never saves any money.;Even though he has a good salary, he never saves any money.;He has a good salary, but he never saves any money.;Despite his good salary, he never saves any money.|Contrast.
            C|The exam was difficult. Everyone passed.|Although the exam was difficult, everyone passed.;Despite the difficult exam, everyone passed.;The exam was difficult, but everyone passed.;Even though the exam was difficult, everyone passed.|Contrast.
            C|Mumbai is very crowded. Shimla is quiet.|Mumbai is very crowded, while Shimla is quiet.;Mumbai is very crowded, whereas Shimla is quiet.;Mumbai is very crowded, but Shimla is quiet.|while / whereas compare.
            C|She was nervous. She gave an excellent speech.|Although she was nervous, she gave an excellent speech.;Despite being nervous, she gave an excellent speech.;She was nervous, but she gave an excellent speech.;Even though she was nervous, she gave an excellent speech.|Contrast.
            C|They lost the first match. They won the tournament.|Although they lost the first match, they won the tournament.;Despite losing the first match, they won the tournament.;They lost the first match, but they won the tournament.|Contrast.
            X|Although the food was cold, but we ate it.|Although the food was cold, we ate it.;The food was cold, but we ate it.|Not although + but.
            X|Despite of the noise, I slept well.|Despite the noise, I slept well.;In spite of the noise, I slept well.|No of after despite.
            X|Even it was raining, we went out.|Even though it was raining, we went out.|even THOUGH.
            A|Although I was tired, I couldn't sleep.
            A|He went to work despite feeling ill.
            T|Use 'despite + -ing'.|Although she lives near the sea, she can't swim.|Despite living near the sea, she can't swim.|despite + -ing.
            T|Use 'although'.|In spite of the heavy traffic, we arrived on time.|Although the traffic was heavy, we arrived on time.;Although there was heavy traffic, we arrived on time.|although + clause.
            T|Use 'while'.|I'm an early bird. My husband likes to sleep late.|I'm an early bird, while my husband likes to sleep late.|while compares.
            T|Use 'even though'.|He's only twelve, but he speaks four languages.|Even though he's only twelve, he speaks four languages.;Even though he is only twelve, he speaks four languages.|even though + clause.
            W|Write two sentences about yourself with contrast: one with although and one with despite.|Although I love sweets, I try to eat healthy food. Despite working long hours, I go to the gym three times a week.|18
            W|Compare yourself and a family member in one sentence with 'while'.|I love reading novels, while my brother prefers watching films.|10
            """),
        A2Step("defining-relatives", "Adding information: who, which, where, whose", "Make one rich sentence instead of two short ones", listOf("b1-relative-where-whose-when", "b1-relative-omit"), CLAUSES,
            listOf(Sec("Say which one", "A defining relative clause tells us which person, thing or place we mean. It has no commas.",
                "The man who fixed our roof was very skilled.", "The town where I grew up has changed a lot.", "I know a girl whose father is a pilot."),
                Sec("Shorter is often better", "When who / which / that is the object, you can leave it out: The book (that) you lent me was great.",
                    "The phone I bought last week has stopped working.", "✗ The place where I was born there is small. | Don't repeat there.")), """
            F|The woman ___ lives upstairs is a nurse.|who;that|Person + subject → who / that.
            F|This is the restaurant ___ we had our first date.|where|Place → where.
            F|I have a neighbour ___ dog barks all night.|whose|Possession → whose.
            F|The laptop ___ I bought last month is very fast.|that;which|Thing → that / which (or leave it out).
            F|That's the hospital ___ my son was born.|where|Place → where.
            M|Choose the best sentence.|The bus that goes to the airport leaves every hour.|The bus goes to the airport leaves every hour.|The bus that it goes to the airport leaves every hour.|Subject → keep that; don't add it.
            M|Choose the best sentence.|The film we watched last night was boring.|The film we watched it last night was boring.|The film which we watched it was boring.|Object → you can drop which / that.
            M|Choose the best sentence.|I met a woman whose son plays for India.|I met a woman who her son plays for India.|I met a woman who's son plays for India.|whose = her.
            C|I bought a jacket. It was on sale.|I bought a jacket that was on sale.;I bought a jacket which was on sale.|that / which + clause.
            C|We stayed in a village. There was no internet there.|We stayed in a village where there was no internet.|where.
            C|I have a friend. His mother is a famous singer.|I have a friend whose mother is a famous singer.|whose.
            C|The doctor was very kind. She treated my father.|The doctor who treated my father was very kind.;The doctor that treated my father was very kind.|who + clause inside.
            C|You recommended a book. I loved it.|I loved the book you recommended.;I loved the book that you recommended.;I loved the book which you recommended.|Object clause.
            X|The man lives next door is a lawyer.|The man who lives next door is a lawyer.;The man that lives next door is a lawyer.|Subject → keep who.
            X|The town where I grew up there is very small.|The town where I grew up is very small.|Don't repeat there.
            X|The student who his essay won is my cousin.|The student whose essay won is my cousin.|whose.
            A|The friend I trust most lives in Mysuru.
            A|This is the school where my mother taught.
            T|Make one sentence with 'where'.|This is the beach. We learnt to swim here.|This is the beach where we learnt to swim.;This is the beach where we learned to swim.|where.
            T|Make one sentence with 'who'.|A man helped me. He was a stranger.|The man who helped me was a stranger.;A stranger helped me.|who + clause.
            T|Make one sentence without who / which / that.|I watched a series. It was very exciting.|The series I watched was very exciting.|Object clause, no pronoun.
            T|Make one sentence with 'whose'.|That's the girl. Her bag was stolen.|That's the girl whose bag was stolen.|whose.
            W|Describe your home town in two sentences, using where and who.|Patiala is the city where I was born. The people who live there are very friendly.|16
            W|Describe a person you admire in one sentence with 'who' and one with 'whose'.|My aunt is a woman who never gives up. She is the person whose advice I always follow.|16
            """),
        A2Step("extra-information", "Extra information with commas", "My brother, who lives in Dubai, ...", listOf("b1-non-defining"), PUNCTUATION,
            listOf(Sec("Non-defining clauses", "When the person or thing is already clear (a name, 'my mother', 'the Taj Mahal'), extra information goes between commas, with who or which — never that.",
                "My mother, who is a teacher, loves gardening.", "The Taj Mahal, which was built in the 17th century, is in Agra."),
                Sec("which for a whole idea", "which can refer to everything before it.",
                    "He forgot our anniversary, which made me very upset.", "✗ My father, that is a doctor, works hard. | Use who with commas.")), """
            F|My grandfather, ___ is 85, still drives.|who|who + commas.
            F|Hampi, ___ is in Karnataka, has amazing ruins.|which|which + commas.
            F|The train was cancelled, ___ meant we had to take a bus.|which|which = the whole idea.
            F|Mrs Rao, ___ son is in my class, is a lawyer.|whose|whose + commas.
            F|Our new office, which is near the station, ___ (be) very modern.|is|The main verb.
            M|Which sentence is punctuated correctly?|My sister, who lives in Pune, is a nurse.|My sister who lives in Pune, is a nurse.|My sister, who lives in Pune is a nurse.|Commas on both sides.
            M|Which word is wrong in a clause with commas?|that|who|which|Never that with commas.
            M|Choose the best sentence.|I failed my driving test, which was disappointing.|I failed my driving test, that was disappointing.|I failed my driving test, what was disappointing.|which = whole idea.
            C|My boss is very strict. She is from Delhi.|My boss, who is from Delhi, is very strict.;My boss, who is very strict, is from Delhi.|who + commas.
            C|Ooty is a hill station. It is in Tamil Nadu.|Ooty, which is in Tamil Nadu, is a hill station.;Ooty, which is a hill station, is in Tamil Nadu.|which + commas.
            C|The concert finished at midnight. This was very late for the children.|The concert finished at midnight, which was very late for the children.|which = whole idea.
            C|Arjun works in a bank. His wife is a doctor.|Arjun, whose wife is a doctor, works in a bank.|whose + commas.
            C|Our car is ten years old. It never breaks down.|Our car, which is ten years old, never breaks down.|which + commas.
            X|My father, that is a doctor, works long hours.|My father, who is a doctor, works long hours.|who with commas.
            X|Kolkata which is a big city is very busy.|Kolkata, which is a big city, is very busy.|Add commas.
            X|My best friend, she lives in Goa, is visiting me.|My best friend, who lives in Goa, is visiting me.|Use who.
            A|My mother, who is a teacher, loves reading.
            A|It rained all day, which spoiled our picnic.
            T|Add the extra information with 'who'.|My cousin is getting married. (He is a pilot.)|My cousin, who is a pilot, is getting married.|who + commas.
            T|Add the extra information with 'which'.|The Golden Temple is beautiful. (It is in Amritsar.)|The Golden Temple, which is in Amritsar, is beautiful.|which + commas.
            T|Join with 'which' for the whole idea.|She got the job. Everyone was happy about that.|She got the job, which made everyone happy.|which = whole idea.
            T|Add the extra information with 'whose'.|Mr Singh is our neighbour. (His garden is beautiful.)|Mr Singh, whose garden is beautiful, is our neighbour.|whose + commas.
            W|Write two sentences about people in your family, each with extra information between commas.|My father, who is a farmer, gets up at five. My sister, whose husband is in the army, lives in Jammu.|18
            W|Write a sentence about a place in India with extra information between commas.|Varanasi, which is on the Ganga, is one of the oldest cities in the world.|12
            """),
        A2Step("that-clauses", "That-clauses: I think that..., It's clear that...", "Thoughts, feelings and facts as part of a sentence", listOf("b1-adjective-to"), SENTENCE_STRUCTURE,
            listOf(Sec("verb + that", "After think, believe, hope, know, realise, agree, say, explain, feel, use a that-clause. 'that' is often left out in speech.",
                "I think (that) the plan is good.", "She realised that she had lost her keys.", "I hope you feel better soon."),
                Sec("adjective + that / It's + adjective + that", "I'm sure that..., I'm afraid that..., I'm glad that..., It's clear that..., It's possible that..., It's a pity that...",
                    "I'm glad that you came.", "It's clear that we need more staff.", "✗ I think that is a good idea to leave. | It's a good idea to leave / I think that it's a good idea.")), """
            F|I'm sure ___ she will love the present.|that|adjective + that.
            F|It's clear ___ the plan isn't working.|that|It's + adjective + that.
            F|She realised that she ___ (forget) her passport.|had forgotten;'d forgotten|Past → had forgotten.
            F|I hope you ___ (feel) better soon.|feel|hope + present.
            F|I'm afraid ___ the shop is closed.|that|I'm afraid that = polite bad news.
            M|Choose the correct sentence.|I think that it's a good idea.|I think that is a good idea.|I think it a good idea.|that + subject + verb.
            M|Choose the correct sentence.|It's a pity that you can't come.|It's a pity you can't to come.|Is a pity that you can't come.|It's + noun + that.
            M|Choose the correct sentence.|Everyone agreed that the trip was a success.|Everyone agreed the trip it was a success.|Everyone agreed that was a success the trip.|agree + that + clause.
            C|The meeting was a waste of time. Everyone knew it.|Everyone knew that the meeting was a waste of time.;Everyone knew the meeting was a waste of time.|know + that.
            C|You passed your exam. I'm very glad.|I'm very glad that you passed your exam.;I'm very glad you passed your exam.|glad + that.
            C|We need a bigger flat. It's obvious.|It's obvious that we need a bigger flat.|It's + adjective + that.
            C|He was lying. I didn't realise.|I didn't realise that he was lying.;I didn't realise he was lying.;I didn't realize that he was lying.|realise + that.
            C|Prices will rise next year. The minister said so.|The minister said that prices would rise next year.;The minister said prices would rise next year.|say + that (reported).
            X|I think that is better to wait.|I think that it's better to wait.;I think it's better to wait.;I think it is better to wait.|that + subject (it).
            X|I'm sure that she will to come.|I'm sure that she will come.;I'm sure she will come.|will + base verb.
            X|Is possible that it will rain.|It's possible that it will rain.;It is possible that it will rain.|Don't forget It.
            A|I'm sure that you will do well.
            A|It's clear that she loves her job.
            T|Use 'I'm afraid that'.|Bad news: there are no tickets left.|I'm afraid that there are no tickets left.;I'm afraid there are no tickets left.|Polite bad news.
            T|Use 'It's possible that'.|Maybe the flight will be delayed.|It's possible that the flight will be delayed.|It's possible that.
            T|Use 'I hope'.|I want you to have a good trip.|I hope you have a good trip.;I hope that you have a good trip.|hope + present.
            T|Use 'It's a pity that'.|You missed the party. That's sad.|It's a pity that you missed the party.;It's a pity you missed the party.|It's a pity that.
            W|Write three sentences about your opinions using I think that, I'm sure that and It's clear that.|I think that our city needs more parks. I'm sure that cycling lanes would help. It's clear that traffic is getting worse.|18
            W|Write a polite message with 'I'm afraid that' and 'I hope that'.|I'm afraid that I can't come on Saturday. I hope that we can meet next week.|14
            """),
        A2Step("reporting-sentences", "Reporting what people said", "said that, told me to, asked if", listOf("b1-reported-statements", "b1-reported-requests", "b1-reported-questions"), CLAUSES,
            listOf(Sec("Three kinds of reports", "Statements: said (that) + clause. Requests and orders: asked / told + person + to. Questions: asked + if / question word + statement order.",
                "She said that she was tired.", "He told me to wait outside.", "They asked if I could help."),
                Sec("Choose a good reporting verb", "Instead of always 'said', use explained, promised, complained, suggested, admitted, warned, reminded.",
                    "He promised that he would call.", "She complained that the food was cold.", "My teacher reminded us to bring our books.")), """
            F|She ___ me to close the window.|asked;told|ask / tell + person + to.
            F|He said that he ___ (be) too busy to come.|was|Tense back.
            F|They asked ___ we wanted to join them.|if;whether|Yes / no question → if.
            F|My friend ___ that he would pay me back on Monday.|promised;said|promise + that.
            F|She complained that the room ___ (be) dirty.|was|Tense back.
            M|Choose the best report of 'Don't forget your keys!'|She reminded me not to forget my keys.|She reminded me don't forget my keys.|She said me not to forget my keys.|remind + person + not to.
            M|Choose the best report of 'Where do you work?'|He asked me where I worked.|He asked me where did I work.|He asked me where do I work?|Statement order.
            M|Choose the best reporting verb for 'OK, I broke the vase.'|admitted|promised|reminded|admit = say you did something wrong.
            C|My manager: "You can leave early today."|My manager told me that I could leave early that day.;My manager said that I could leave early that day.;My manager said I could leave early today.;My manager told me I could leave early.|can → could.
            C|My mother: "Please buy some vegetables."|My mother asked me to buy some vegetables.|ask + person + to.
            C|The receptionist: "Do you have a booking?"|The receptionist asked if I had a booking.;The receptionist asked whether I had a booking.;The receptionist asked me if I had a booking.|if + statement order.
            C|My son: "I'll tidy my room tomorrow, I promise."|My son promised that he would tidy his room the next day.;My son promised to tidy his room the next day.;My son promised that he would tidy his room the following day.|promise + that / to.
            C|The guide: "Don't touch the paintings."|The guide told us not to touch the paintings.;The guide warned us not to touch the paintings.|tell + not to.
            X|She told that she was leaving.|She said that she was leaving.;She told me that she was leaving.|say + that / tell + person.
            X|He asked me what was my name.|He asked me what my name was.|Statement order.
            X|The doctor advised me take a rest.|The doctor advised me to take a rest.|advise + person + to.
            A|She explained that the train had been cancelled.
            A|He asked me if I needed any help.
            T|Report it with 'explained'.|"The office is closed because of the strike," said the guard.|The guard explained that the office was closed because of the strike.|explain + that.
            T|Report it with 'warned'.|"Don't swim here. It's dangerous," said the lifeguard.|The lifeguard warned us not to swim there because it was dangerous.;The lifeguard warned us not to swim there.|warn + not to.
            T|Report it with 'asked'.|"How long have you lived here?" my neighbour asked me.|My neighbour asked me how long I had lived there.;My neighbour asked how long I had lived there.|Statement order.
            T|Report it with 'suggested'.|"Let's eat out tonight," my wife said.|My wife suggested eating out that night.;My wife suggested that we eat out that night.;My wife suggested eating out tonight.|suggest + -ing / that.
            W|Report a short conversation you had recently: one statement, one question and one request.|My friend said that she was moving to Pune. She asked if I could help her pack. She told me to come on Sunday.|20
            W|Report what a teacher or boss told you, using two different reporting verbs.|My manager explained that the deadline had changed. She reminded us to send our reports by Friday.|14
            """),
        A2Step("conditional-sentences", "Building conditional sentences", "if, unless, as long as, in case — real and imaginary", listOf("b1-first-or-second", "b1-unless-as-long-as", "b1-in-case"), CONDITIONALS,
            listOf(Sec("Real or imaginary?", "Real and possible → if + present, will / can / imperative. Imaginary → if + past, would / could. A fact → if + present, present.",
                "If you press this button, the machine starts.", "If it rains tomorrow, we'll stay at home.", "If I had more time, I'd learn to paint."),
                Sec("Other condition words", "unless = if not; as long as = only if; in case = to be ready because it might happen.",
                    "You can borrow my car as long as you drive carefully.", "Take a jacket in case it gets cold.", "✗ If I will see her, I'll tell her. | No will after if.")), """
            F|If you ___ (heat) ice, it melts.|heat|Fact → present.
            F|If it ___ (rain) tomorrow, we'll cancel the picnic.|rains|Real → present.
            F|If I ___ (have) a car, I would drive to work.|had|Imaginary → past.
            F|You'll miss the bus ___ you leave now.|unless|unless = if not.
            F|Take some cash ___ case the card machine doesn't work.|in|in case.
            M|Choose the correct sentence.|If I won the lottery, I would buy a farm.|If I win the lottery, I would buy a farm.|If I would win the lottery, I bought a farm.|Imaginary → past + would.
            M|Choose the correct sentence.|You can stay as long as you help with the cooking.|You can stay as long as you will help with the cooking.|You can stay as long you help with the cooking.|as long as + present.
            M|Choose the correct sentence.|I'll call you if I need anything.|I'll call you if I will need anything.|I call you if I would need anything.|if + present.
            C|Maybe you will be late. Call me.|If you're late, call me.;If you are late, call me.;Call me if you're late.|Real → if + present, imperative.
            C|I don't speak French. I can't work in Paris.|If I spoke French, I could work in Paris.;If I spoke French, I would work in Paris.|Imaginary → past + could.
            C|You must study. If you don't, you'll fail.|You'll fail unless you study.;Unless you study, you'll fail.;If you don't study, you'll fail.|unless = if not.
            C|There might be a power cut. Buy candles.|Buy candles in case there's a power cut.;Buy some candles in case there is a power cut.|in case.
            C|You can use my laptop. But only if you're careful.|You can use my laptop as long as you're careful.;You can use my laptop as long as you are careful.|as long as.
            X|If I will see her, I'll tell her.|If I see her, I'll tell her.;If I see her, I will tell her.|No will after if.
            X|If I would have time, I would help you.|If I had time, I would help you.;If I had time, I'd help you.|No would in the if-part.
            X|Unless you don't hurry, you'll be late.|Unless you hurry, you'll be late.;If you don't hurry, you'll be late.|unless + positive verb.
            A|If you need help, just ask.
            A|If I were you, I'd take the job.
            T|Make it imaginary.|If I have money, I'll travel.|If I had money, I would travel.;If I had money, I'd travel.|past + would.
            T|Use 'unless'.|If you don't book early, you won't get a seat.|Unless you book early, you won't get a seat.;You won't get a seat unless you book early.|unless.
            T|Use 'in case'.|Maybe you'll get hungry. Take some fruit.|Take some fruit in case you get hungry.|in case.
            T|Use 'If I were you'.|You should talk to your manager.|If I were you, I'd talk to your manager.;If I were you, I would talk to your manager.|If I were you, I'd...
            W|Write one real condition about next weekend and one imaginary condition about your dream life.|If the weather is good on Sunday, we'll go to the lake. If I had a big house, I would invite all my cousins.|18
            W|Write two rules for a guest in your home with 'as long as' and 'unless'.|You can use the kitchen as long as you clean up. Don't open the balcony door unless the cat is inside.|16
            """),
        A2Step("purpose-sentences", "Purpose and result sentences", "to, in order to, so that, so ... that", listOf("b1-so-that-in-order-to", "b1-so-such-that"), CLAUSES,
            listOf(Sec("Purpose: why someone does something", "to / in order to + verb when the subject is the same. so that + subject + can / could / will / would when it changes.",
                "I set an alarm in order to wake up early.", "I set an alarm so that I wouldn't oversleep.", "I gave her my number so that she could call me."),
                Sec("Purpose or result?", "Purpose = the aim (so that ...). Result = what really happened (..., so ... / so ... that ...).",
                    "I left early so that I could catch the train. (aim)", "I left early, so I caught the train. (result)")), """
            F|I'm learning Spanish in order ___ travel in South America.|to|in order to + verb.
            F|I wrote the date in my diary so ___ I wouldn't forget.|that|so that.
            F|Speak slowly so that the children ___ understand.|can;could|so that + can.
            F|We left at six in order not ___ get stuck in traffic.|to|in order not to.
            F|The music was so loud ___ we couldn't talk.|that|so ... that = result.
            M|Which sentence shows a PURPOSE?|I saved money so that I could buy a bike.|I saved money, so I bought a bike.|I saved so much money that I bought a bike.|so that = purpose.
            M|Choose the correct sentence.|She whispered so that she wouldn't wake the baby.|She whispered so that not wake the baby.|She whispered for not wake the baby.|so that + subject + verb.
            M|Choose the correct sentence.|He moved to Delhi to find a better job.|He moved to Delhi for find a better job.|He moved to Delhi for to find a better job.|to + verb.
            C|I took notes. I wanted to remember everything.|I took notes so that I would remember everything.;I took notes in order to remember everything.;I took notes to remember everything.|Purpose.
            C|My parents bought a big car. All of us can fit in it.|My parents bought a big car so that all of us can fit in it.;My parents bought a big car so that all of us could fit in it.|so that + new subject.
            C|The coffee was very strong. I couldn't sleep.|The coffee was so strong that I couldn't sleep.;The coffee was very strong, so I couldn't sleep.|Result.
            C|We spoke English. Our guests didn't speak Hindi.|We spoke English so that our guests could understand.;We spoke English because our guests didn't speak Hindi.|Purpose / reason.
            C|I'm going to the bank. I need to open an account.|I'm going to the bank to open an account.;I'm going to the bank in order to open an account.|to / in order to.
            X|I went to the market for buy fish.|I went to the market to buy fish.;I went to the market in order to buy fish.|to + verb.
            X|I'll leave early so that I don't to miss the bus.|I'll leave early so that I don't miss the bus.|so that + subject + verb.
            X|He trained hard in order to he could win.|He trained hard in order to win.;He trained hard so that he could win.|in order to + verb.
            A|I'm saving money so that I can travel.
            A|We got up early to see the sunrise.
            T|Use 'so that'.|I'll write it down. I won't forget it.|I'll write it down so that I won't forget it.;I'll write it down so that I don't forget it.|so that.
            T|Use 'in order to'.|She joined a gym. She wanted to get fit.|She joined a gym in order to get fit.|in order to.
            T|Use 'so ... that'.|It was very cold. The lake froze.|It was so cold that the lake froze.|so + adjective + that.
            T|Change result into purpose with 'so that'.|I left early, so I caught the train.|I left early so that I could catch the train.;I left early so that I would catch the train.|Purpose.
            W|Write three sentences about why you do things in your job or studies (to, in order to, so that).|I check my emails early in order to plan my day. I take notes so that I can revise later. I use a calendar to remember meetings.|18
            W|Write one purpose sentence and one result sentence about the same event.|I booked the tickets early so that we could sit together. I booked them early, so we got great seats.|16
            """),
        A2Step("time-sentences", "Time in complex sentences", "as soon as, until, by the time, once, while", listOf("b1-time-clauses-perfect", "b1-past-perfect-earlier"), CLAUSES,
            listOf(Sec("Future: present or present perfect after time words", "After when, as soon as, until, once, before, after, use the present (or present perfect), not will.",
                "I'll call you as soon as I arrive.", "Don't leave until you've finished.", "Once you've paid, you'll get a receipt."),
                Sec("Past: by the time, while, when", "by the time + past simple, past perfect. while + past continuous for the background.",
                    "By the time we arrived, the film had started.", "While I was cooking, the lights went out.", "✗ I'll wait until you will come. | until you come.")), """
            F|I'll text you as soon as I ___ (land).|land;have landed;'ve landed|as soon as + present.
            F|Don't start ___ everyone has arrived.|until;before|until / before.
            F|By the time we got there, the shop ___ (close).|had closed;'d closed|by the time → past perfect.
            F|___ I was waiting for the bus, I read the news.|While;As|while + background.
            F|Once you ___ (sign) the form, you can start.|have signed;'ve signed;sign|once + present perfect.
            M|Choose the correct sentence.|I'll wait here until you come back.|I'll wait here until you will come back.|I wait here until you will come back.|until + present.
            M|Choose the correct sentence.|By the time the police arrived, the thief had escaped.|By the time the police arrived, the thief escapes.|By the time the police had arrived, the thief escape.|by the time + past perfect.
            M|Choose the correct sentence.|While we were having dinner, the phone rang.|While we had dinner, the phone was ringing.|While we were having dinner, the phone was ring.|while + past continuous.
            C|I'll finish this report. Then I'll go home.|I'll go home as soon as I've finished this report.;I'll go home when I've finished this report.;Once I've finished this report, I'll go home.|Time clause + present perfect.
            C|We arrived at the station. The train left five minutes before.|By the time we arrived at the station, the train had left.;When we arrived at the station, the train had left.|Earlier → past perfect.
            C|She was jogging. She saw a snake.|While she was jogging, she saw a snake.;She saw a snake while she was jogging.|while + past continuous.
            C|Wait here. The doctor will call you.|Wait here until the doctor calls you.|until + present.
            C|I'll get my salary. Then I'll pay you back.|I'll pay you back as soon as I get my salary.;I'll pay you back when I get my salary.;As soon as I get my salary, I'll pay you back.|as soon as + present.
            X|I'll phone you when I will get home.|I'll phone you when I get home.;I'll phone you when I've got home.|No will after when.
            X|By the time I woke up, everyone left.|By the time I woke up, everyone had left.|by the time → past perfect.
            X|While I cooked, my phone was ringing.|While I was cooking, my phone rang.|Background → was cooking; event → rang.
            A|I'll call you as soon as I get the results.
            A|By the time we finished, it was dark.
            T|Use 'as soon as'.|The rain will stop. Then we'll go out.|We'll go out as soon as the rain stops.;As soon as the rain stops, we'll go out.|as soon as + present.
            T|Use 'by the time'.|The guests arrived at eight. We finished cooking at seven.|By the time the guests arrived, we had finished cooking.|by the time.
            T|Use 'until'.|Stay in bed. You must feel better first.|Stay in bed until you feel better.|until + present.
            T|Use 'once'.|You'll read the book. Then you'll understand.|Once you've read the book, you'll understand.;Once you read the book, you'll understand.|once + present perfect.
            W|Write two sentences about your plans with 'as soon as' and 'until'.|I'll start looking for a flat as soon as I get the job. I'll live with my parents until I find one.|18
            W|Write a sentence about a past event with 'by the time'.|By the time I reached the hospital, my sister had already had her baby.|12
            """),
        A2Step("passive-sentences", "Choosing active or passive", "Focus on what matters in the sentence", listOf("b1-passive-by", "b1-passive-present", "b1-passive-past"), PASSIVE_VOICE,
            listOf(Sec("Start with what matters", "Use the active when the person doing the action is important. Use the passive when the thing or the result is more important, or when the doer is unknown or obvious.",
                "My grandfather built this house. (He matters.)", "This house was built in 1950. (The house matters.)", "My wallet was stolen. (We don't know who.)"),
                Sec("Passive in reports and instructions", "Reports, news, processes and rules often use the passive.",
                    "The road will be closed on Sunday.", "Applications must be sent by 30 June.", "✗ The thief was caught by someone. | Leave out 'by someone'.")), """
            F|The new bridge ___ (open) last month.|was opened|Result matters → passive.
            F|Visitors' bags must ___ (check) at the gate.|be checked|Rule → modal passive.
            F|My phone ___ (steal) on the bus yesterday.|was stolen|Unknown doer → passive.
            F|Thousands of people ___ (visit) the temple every year.|visit|The people do it → active.
            F|The results ___ (announce) next week.|will be announced|Future passive.
            M|Which sentence is better in a news report?|Three people were injured in the accident.|Someone injured three people in the accident.|The accident injured by three people.|Passive for news.
            M|Which sentence is better?|My car was repaired yesterday.|Somebody repaired my car yesterday by a mechanic.|My car repaired yesterday.|Passive, no unnecessary doer.
            M|Which sentence needs the active?|My grandmother made this quilt by hand.|This quilt was made by hand.|The quilt is made.|The person matters → active.
            C|Someone cleaned the classrooms last night.|The classrooms were cleaned last night.|Passive.
            C|They will deliver your order tomorrow.|Your order will be delivered tomorrow.|Future passive.
            C|People speak Kannada in Karnataka.|Kannada is spoken in Karnataka.|Present passive.
            C|Someone has broken the photocopier again.|The photocopier has been broken again.|Present perfect passive.
            C|You must wear helmets on the building site.|Helmets must be worn on the building site.|Modal passive.
            X|The thief was caught by someone at the station.|The thief was caught at the station.|Leave out 'by someone'.
            X|My bag stole on the train.|My bag was stolen on the train.|Passive.
            X|This medicine should take after meals.|This medicine should be taken after meals.|Modal passive.
            A|The meeting has been moved to Friday.
            A|English is taught in every school here.
            T|Make it passive.|The council will repair the road next month.|The road will be repaired next month.;The road will be repaired by the council next month.|Future passive.
            T|Make it passive.|Somebody left a bag on the bus.|A bag was left on the bus.|Past passive.
            T|Make it active.|The letter was written by my grandfather.|My grandfather wrote the letter.|Active.
            T|Make it passive.|They grow coffee in Coorg.|Coffee is grown in Coorg.|Present passive.
            W|Write a short news item (two sentences) about your area using the passive.|A new park was opened near our school last week. More trees will be planted next month.|14
            W|Write two rules for a library using passive verbs with must / can.|Bags must be left at the entrance. Books can be borrowed for two weeks.|12
            """),
        A2Step("pattern-sentences", "Verb patterns in sentences", "want someone to, stop doing, before leaving", listOf("b1-verb-object-to", "b1-remember-stop-try", "b1-preposition-ing"), SENTENCE_STRUCTURE,
            listOf(Sec("Choose the right form after a verb", "Some verbs take to + verb (decide, hope, plan), some take -ing (enjoy, avoid, finish), some take object + to (want me to, ask me to). After a preposition, always -ing.",
                "I decided to change jobs.", "I enjoy working with children.", "My boss wants me to travel more.", "She left without saying goodbye."),
                Sec("Meaning changes", "remember / forget / stop / try change meaning with to or -ing.",
                    "Remember to call Amma. (Don't forget.)", "I remember calling her. (A memory.)", "He stopped smoking. (He doesn't smoke now.)")), """
            F|My parents want me ___ (study) medicine.|to study|want + person + to.
            F|I enjoy ___ (paint) at the weekend.|painting|enjoy + -ing.
            F|We decided ___ (move) to Pune.|to move|decide + to.
            F|Before ___ (leave), switch off the lights.|leaving|before + -ing.
            F|Remember ___ (lock) the door when you go out.|to lock|Duty → remember to.
            M|Choose the correct sentence.|I'm thinking of starting my own business.|I'm thinking to start my own business.|I'm thinking of start my own business.|of + -ing.
            M|Choose the correct sentence.|She asked me to help her with the report.|She asked me helping her with the report.|She asked to me help her with the report.|ask + person + to.
            M|Choose the correct sentence.|He stopped drinking tea last year.|He stopped to drink tea last year forever.|He stopped drink tea last year.|stop + -ing = quit.
            C|I finished the report. Then I went home. (after)|After finishing the report, I went home.;I went home after finishing the report.;After I finished the report, I went home.|after + -ing.
            C|My teacher said I should read more. She encouraged me.|My teacher encouraged me to read more.|encourage + person + to.
            C|He didn't pay. He left the restaurant.|He left the restaurant without paying.|without + -ing.
            C|I want to learn the guitar. I've decided.|I've decided to learn the guitar.;I have decided to learn the guitar.|decide + to.
            C|Don't forget. Buy milk on the way home.|Remember to buy milk on the way home.|remember + to.
            X|I'm looking forward to see you.|I'm looking forward to seeing you.;I am looking forward to seeing you.|to + -ing.
            X|My father wants that I become an engineer.|My father wants me to become an engineer.|want + person + to.
            X|I avoid to eat sugar.|I avoid eating sugar.|avoid + -ing.
            A|I'm interested in learning photography.
            A|She reminded me to bring my passport.
            T|Use 'instead of'.|Don't take the lift. Use the stairs.|Use the stairs instead of taking the lift.;Take the stairs instead of the lift.|instead of + -ing.
            T|Use 'try + -ing'.|Maybe you could turn the computer off and on.|Try turning the computer off and on.|try + -ing = experiment.
            T|Use 'stop to'.|We stopped. We wanted to buy some fruit.|We stopped to buy some fruit.|stop + to = purpose.
            T|Use 'would like + person + to'.|Please come to my wedding. (I'd like...)|I'd like you to come to my wedding.;I would like you to come to my wedding.|would like + person + to.
            W|Write three sentences about your plans and habits using decide to, enjoy + -ing and want someone to.|I've decided to learn to drive. I enjoy walking in the evening. I want my son to learn swimming.|18
            W|Write a sentence with 'remember to' and one with 'remember + -ing'.|Remember to water the plants. I remember planting this tree with my grandfather.|12
            """),
        A2Step("sentence-openings", "Varying how sentences begin", "Start with time, place, a reason or an -ing phrase", listOf("sentence-expansion"), STYLE,
            listOf(Sec("Don't start every sentence with 'I'", "Good writers move some information to the front: a time phrase, a place, a reason, a contrast or a feeling word. Put a comma after a long opening phrase.",
                "Every morning, I walk to the station.", "In my village, everyone knows each other.", "Unfortunately, the shop was closed.", "Although it was late, we kept talking."),
                Sec("Opening adverbs", "Comment adverbs show your attitude: Luckily, Surprisingly, Sadly, Honestly, Actually, In fact.",
                    "Luckily, nobody was hurt.", "Surprisingly, the exam was easy.", "✗ Luckily nobody was hurt. | Add a comma after the opening word.")), """
            F|___, nobody was hurt in the accident. (good news)|Luckily;Fortunately|Comment adverb + comma.
            F|___, the shop was closed when we got there. (bad news)|Unfortunately;Sadly|Comment adverb + comma.
            F|___ the morning, I usually go for a run.|In|Time phrase first.
            F|___ the hall was full, they let us in.|Although;Even though|Contrast first.
            F|___ the end, we decided to stay at home.|In|In the end = finally.
            M|Which sentence has the comma in the right place?|After dinner, we watched a film.|After dinner we, watched a film.|After, dinner we watched a film.|Comma after the opening phrase.
            M|Which opening shows surprise?|Surprisingly, the test was easy.|Luckily, the test was easy.|Sadly, the test was easy.|Surprisingly = unexpected.
            M|Which paragraph has the most variety?|Every Sunday, we visit my grandparents. In their garden, we play games. Later, we have lunch together.|I visit my grandparents. I play games. I have lunch.|We visit. We play. We eat.|Varied openings.
            C|I go to the gym. I go every evening.|Every evening, I go to the gym.;I go to the gym every evening.|Time phrase.
            C|Nobody was hurt. That was lucky.|Luckily, nobody was hurt.;Fortunately, nobody was hurt.|Comment adverb.
            C|We have a small garden. We grow tomatoes there.|In our small garden, we grow tomatoes.;We grow tomatoes in our small garden.|Place phrase.
            C|The bus was late. I still got to work on time.|Although the bus was late, I still got to work on time.;Despite the late bus, I still got to work on time.|Contrast first.
            C|The film was very long. Actually, it was quite boring too.|The film was very long. In fact, it was quite boring too.;The film was very long and, in fact, quite boring.|In fact adds.
            X|Luckily we found a taxi.|Luckily, we found a taxi.|Comma after the opening word.
            X|In the evening I usually, read a book.|In the evening, I usually read a book.|Comma after the opening phrase.
            X|Unfortunately the trip, was cancelled.|Unfortunately, the trip was cancelled.|Comma after Unfortunately.
            A|Every weekend, we visit my grandparents.
            A|Surprisingly, the shop was empty.
            T|Move the time phrase to the front.|I check my emails at nine every morning.|At nine every morning, I check my emails.;Every morning at nine, I check my emails.|Time phrase first + comma.
            T|Start with 'Sadly'.|It's sad that my grandfather couldn't come to the wedding.|Sadly, my grandfather couldn't come to the wedding.|Comment adverb.
            T|Start with the place.|We saw many monkeys in the forest.|In the forest, we saw many monkeys.|Place phrase first.
            T|Start with 'In fact'.|The hotel was good. It was better than good — it was excellent.|The hotel was good. In fact, it was excellent.|In fact = adding a stronger point.
            W|Rewrite this so that the sentences start in different ways: 'I woke up late. I missed the bus. I walked to work. I arrived at ten.'|This morning, I woke up late. Unfortunately, I missed the bus, so I walked to work. In the end, I arrived at ten.|20
            W|Write three sentences about your weekend, each starting differently (time, place, comment adverb).|On Saturday, I cleaned the house. In the evening, we went to the beach. Luckily, it didn't rain.|16
            """),
        A2Step("combining-three", "Combining three ideas into one sentence", "Use two joining tools in one sentence", listOf("b1-although", "b1-relative-where-whose-when"), CLAUSES,
            listOf(Sec("Two tools, one sentence", "At B1 you can put three short ideas into one clear sentence by using two joining tools: a linker plus a relative clause, or a time word plus a reason.",
                "My sister, who lives in Delhi, called me because she needed advice.", "When I got home, I was so tired that I went straight to bed."),
                Sec("Keep it clear", "Don't join more than three ideas; the sentence becomes hard to follow. Check that every clause has its own subject and verb.",
                    "✗ My sister who lives in Delhi she called me because she need advice. | My sister, who lives in Delhi, called me because she needed advice.")), """
            F|My cousin, ___ is a pilot, flew to Paris because he had a meeting.|who|who + commas.
            F|When I got home, I was ___ tired that I fell asleep immediately.|so|so ... that.
            F|Although the hotel ___ we stayed was old, it was very comfortable.|where|where = place.
            F|As it was raining, we stayed at the café ___ we had lunch.|where|where.
            F|The man ___ car broke down called a mechanic, who arrived quickly.|whose|whose.
            M|Which sentence is clearest?|My friend, who works in a bank, lent me money because I was short.|My friend works in a bank she lent me money I was short.|My friend who works in a bank, she lent me money because short.|Two clear joining tools.
            M|Which sentence is correct?|Although the restaurant that we chose was expensive, the food was excellent.|Although the restaurant we chose it was expensive, but the food was excellent.|The restaurant we chose was expensive although but excellent food.|Relative clause + although.
            M|Which sentence has too many ideas?|I went to the market and I bought fish and I met Ravi and we talked and then it rained and I went home.|I went to the market, where I met Ravi.|After I met Ravi at the market, we had tea.|Too many 'and's.
            C|I met a woman. She is a famous author. I was at the airport.|At the airport, I met a woman who is a famous author.;I met a woman who is a famous author at the airport.;While I was at the airport, I met a woman who is a famous author.|Place + relative clause.
            C|My brother is an engineer. He lives in Chennai. He visits us every Diwali.|My brother, who is an engineer, lives in Chennai and visits us every Diwali.;My brother, who lives in Chennai, is an engineer and visits us every Diwali.;My brother, who is an engineer in Chennai, visits us every Diwali.|Relative clause + and.
            C|It was cold. We went to the beach. We wore jackets.|Although it was cold, we went to the beach in our jackets.;Although it was cold, we went to the beach, so we wore jackets.;It was cold, so we wore jackets when we went to the beach.|Contrast / result.
            C|I finished work. I was hungry. I ordered a pizza.|When I finished work, I was so hungry that I ordered a pizza.;After I finished work, I was hungry, so I ordered a pizza.;When I finished work, I ordered a pizza because I was hungry.|Time + result.
            C|The museum is closed on Mondays. We visited it on Tuesday. It was very interesting.|As the museum is closed on Mondays, we visited it on Tuesday, and it was very interesting.;We visited the museum, which is closed on Mondays, on Tuesday, and it was very interesting.|Reason + addition.
            X|My neighbour who is a doctor she helped my father because he was ill.|My neighbour, who is a doctor, helped my father because he was ill.|Don't add she; commas around extra information.
            X|Although it was late but we went to the café where we always go there.|Although it was late, we went to the café where we always go.|No but, no there.
            X|When I arrived the meeting had started so I sat at the back.|When I arrived, the meeting had started, so I sat at the back.|Commas after the time clause and before so.
            A|When I saw the price, I was so shocked that I left.
            A|My aunt, who lives in Shimla, sent us apples because we love them.
            T|Join with 'who' and 'because'.|My teacher stayed late. She is very kind. Some students needed help.|My teacher, who is very kind, stayed late because some students needed help.|who + because.
            T|Join with 'Although' and 'where'.|The town is small. I grew up there. It has a great library.|Although the town where I grew up is small, it has a great library.|although + where.
            T|Join with 'When' and 'so ... that'.|I opened the door. The room was very messy. I closed it again.|When I opened the door, the room was so messy that I closed it again.|when + so ... that.
            T|Join with 'As' and 'which'.|It was a holiday. The streets were empty. That was unusual.|As it was a holiday, the streets were empty, which was unusual.|as + which.
            W|Write one sentence about your best friend that uses who and because.|My best friend, who lives next door, always helps me because we grew up together.|14
            W|Write one sentence about a trip that uses although and where.|Although the hotel where we stayed was small, the view from our room was amazing.|14
            """),
    )
}
