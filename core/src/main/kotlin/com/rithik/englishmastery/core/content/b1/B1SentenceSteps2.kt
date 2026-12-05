package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.a2.Sec
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 Sentence Construction steps 14–25 (lesson ids sc-b1-*). */
internal object B1SentenceSteps2 {
    val all = listOf(
        A2Step("adding-detail", "Adding detail: who, what, where, when, why, how", "Turn a plain sentence into an informative one", listOf("sentence-expansion"), SENTENCE_STRUCTURE,
            listOf(Sec("Answer the reader's questions", "A B1 sentence often answers more than one question. Add WHERE (in the park), WHEN (last Sunday), HOW (by bus, carefully), WHY (because..., to...) and WHICH (with adjectives or a relative clause).",
                "I met a friend. → Last Sunday, I met an old school friend in Lodhi Garden.", "She cooked. → She cooked a delicious fish curry for her guests."),
                Sec("Order of details", "The usual order at the end of a sentence is: how → where → when. Long time phrases can go at the front.",
                    "We walked slowly to the station yesterday.", "✗ We walked yesterday to the station slowly. | how → where → when.")), """
            F|We walked ___ to the temple early in the morning. (how)|slowly;quietly;together|how comes first.
            F|She bought a ___ red saree for the wedding. (opinion adjective)|beautiful;lovely;gorgeous|Opinion before colour.
            F|I go to the gym ___ get fit. (why)|to|to + purpose.
            F|They arrived at the hotel ___ midnight. (when)|at;around|at + clock time.
            F|He drives to work ___ car. (how)|by|by + transport.
            M|Which sentence has the details in the best order?|We travelled by train to Jaipur last month.|We travelled last month to Jaipur by train.|We travelled to Jaipur last month by train last.|how → where → when.
            M|Which sentence gives the most information?|Last night, my brother cooked a spicy chicken biryani for the whole family.|My brother cooked.|My brother cooked food.|More details answer more questions.
            M|Which sentence is correct?|I usually have breakfast in the kitchen at seven.|I usually have breakfast at seven in the kitchen usually.|I have usually breakfast at seven in kitchen.|Clear order, articles.
            C|I read a book. It was about space. I read it on the train.|I read a book about space on the train.;On the train, I read a book about space.|Add detail into one sentence.
            C|She sings. She sings beautifully. She sings in the temple choir.|She sings beautifully in the temple choir.|how → where.
            C|We had a picnic. It was by the lake. It was last Sunday.|We had a picnic by the lake last Sunday.;Last Sunday, we had a picnic by the lake.|where → when.
            C|He bought a phone. It was new. It was expensive. He bought it online.|He bought an expensive new phone online.;He bought a new, expensive phone online.|Adjectives + how.
            C|They moved to Kochi. They moved in 2020. They wanted to be near the sea.|They moved to Kochi in 2020 to be near the sea.;In 2020, they moved to Kochi because they wanted to be near the sea.|where → when → why.
            X|We went yesterday to the market by bus.|We went to the market by bus yesterday.;Yesterday, we went to the market by bus.|where → how → when (or time first).
            X|I bought a red beautiful dress.|I bought a beautiful red dress.|Opinion before colour.
            X|He plays very well the flute.|He plays the flute very well.|Object before the adverb.
            A|Every evening, my grandfather walks slowly around the lake.
            A|We stayed in a small wooden house near the river.
            T|Add 'where' and 'when'.|I met my wife. (at a friend's wedding / in 2015)|I met my wife at a friend's wedding in 2015.;In 2015, I met my wife at a friend's wedding.|where → when.
            T|Add 'why' with 'to'.|She is saving money. (buy a car)|She is saving money to buy a car.;She's saving money to buy a car.|to + purpose.
            T|Add 'how' and 'when'.|The children finished their homework. (quickly / before dinner)|The children finished their homework quickly before dinner.;Before dinner, the children quickly finished their homework.|how → when.
            T|Add two adjectives.|He lives in a house. (old / big)|He lives in a big old house.|Size before age.
            W|Expand this sentence with at least three details: 'I had lunch.'|Yesterday, I had a quick lunch with my colleagues at a small South Indian restaurant near the office.|16
            W|Expand this sentence with at least three details: 'She travelled.'|Last summer, my sister travelled alone by train to the mountains in Himachal Pradesh.|14
            """),
        A2Step("precise-words", "Choosing precise words", "Replace get, make, do, nice and good with exact words", listOf("style-concise"), VOCABULARY,
            listOf(Sec("Exact verbs", "General verbs like get, do, make and go are fine, but precise verbs make your sentence clearer: get → receive / reach / become / buy; make → cause / earn / prepare.",
                "I got a letter. → I received a letter.", "We got to Mumbai at six. → We reached Mumbai at six.", "It made a problem. → It caused a problem."),
                Sec("Exact adjectives", "nice and good say very little. Choose a word that shows what you mean: friendly, delicious, comfortable, helpful, beautiful, useful, interesting.",
                    "The hotel staff were nice. → The hotel staff were friendly and helpful.", "The food was good. → The food was delicious.")), """
            F|We ___ Shimla late at night. (got to)|reached;arrived in|got to → reached.
            F|I ___ an email from the bank this morning. (got)|received;got|got → received.
            F|The heavy rain ___ a lot of damage. (made)|caused;did|made → caused.
            F|She ___ a lot of money as a lawyer. (makes)|earns;makes|makes → earns.
            F|The weather ___ colder in the evening. (got)|became;got;turned|got → became.
            M|Which word is the most precise? 'The biryani was very ___.'|delicious|nice|good|delicious describes food.
            M|Which word is the most precise? 'The staff were very ___ — they answered all our questions.'|helpful|nice|good|helpful matches the reason.
            M|Choose the best verb: 'Can you ___ the meeting room for Friday?'|book|do|make|book = reserve.
            C|The teacher was nice. She explained everything patiently.|The teacher was patient and explained everything clearly.;The teacher was kind and explained everything patiently.|Precise adjectives.
            C|The movie was good. It made me think about life.|The movie was thought-provoking.;The movie was deep and made me think about life.;The movie was meaningful.|Precise adjective.
            C|We got a new sofa. It was cheap in the sale.|We bought a new sofa cheaply in the sale.;We bought a new sofa in the sale.|got → bought.
            C|The room was nice. It had a big bed and soft pillows.|The room was comfortable, with a big bed and soft pillows.;The room was comfortable.|Precise adjective.
            C|The phone app is good. It saves me a lot of time.|The phone app is useful because it saves me a lot of time.;The phone app is very useful.;The phone app is time-saving.|Precise adjective.
            X|I did a mistake in the test.|I made a mistake in the test.|make a mistake.
            X|She made her homework after dinner.|She did her homework after dinner.|do homework.
            X|Can you say me the answer?|Can you tell me the answer?|tell + person.
            A|The guide was friendly and knowledgeable.
            A|We reached the station just in time.
            T|Replace 'get' with a better verb.|When did you get to Delhi?|When did you arrive in Delhi?;When did you reach Delhi?|get to → arrive in / reach.
            T|Replace 'nice' with a better adjective.|The view from the hill was nice.|The view from the hill was beautiful.;The view from the hill was stunning.;The view from the hill was breathtaking.|Precise adjective.
            T|Replace 'make' with a better verb.|The noise made a headache for me.|The noise gave me a headache.|give someone a headache.
            T|Replace 'good' with a better adjective.|He's a good cook.|He's an excellent cook.;He's a talented cook.;He's a skilled cook.|Precise adjective.
            W|Rewrite with precise words: 'The trip was nice. The hotel was good and the food was good too. We got back late.'|The trip was relaxing. The hotel was comfortable and the food was delicious. We returned late.|16
            W|Describe your favourite restaurant in two sentences without using nice or good.|My favourite restaurant serves delicious dosas. The waiters are friendly and the prices are reasonable.|14
            """),
        A2Step("comma-splices", "Joining correctly: no comma splices", "Two sentences need a full stop, a semicolon or a joining word", listOf("compound-sentences"), PUNCTUATION,
            listOf(Sec("A comma is not enough", "You can't join two complete sentences with just a comma. Use a full stop, a joining word (and, but, so, because), or a semicolon.",
                "✗ It was late, we went home. | It was late, so we went home.", "It was late. We went home.", "It was late; we went home."),
                Sec("however, therefore and then", "however, therefore and then are NOT joining words. Start a new sentence (or use a semicolon) before however and therefore.",
                    "The hotel was expensive. However, it was worth it.", "✗ The hotel was expensive, however it was worth it. | Use a full stop before However.")), """
            F|I was tired, ___ I went to bed early.|so|so joins two sentences.
            F|The food was simple. ___, it was delicious.|However|New sentence + However.
            F|She studied hard; ___ she passed easily.|therefore;so|; therefore.
            F|We missed the bus, ___ we took a taxi.|so|so joins.
            F|I wanted to come, ___ I was too busy.|but|but joins.
            M|Which is correct?|It was cold, so we closed the windows.|It was cold, we closed the windows.|It was cold so, we closed the windows.|Joining word after the comma.
            M|Which is correct?|The phone is cheap. However, the battery is weak.|The phone is cheap, however the battery is weak.|The phone is cheap however, the battery is weak.|Full stop before However.
            M|Which is correct?|I called her twice; she didn't answer.|I called her twice, she didn't answer.|I called her twice she didn't answer.|Semicolon joins two sentences.
            C|The shop was closed. We went to the market instead.|The shop was closed, so we went to the market instead.;As the shop was closed, we went to the market instead.;The shop was closed; we went to the market instead.|Joining word / semicolon.
            C|My laptop is old. It still works well.|My laptop is old, but it still works well.;Although my laptop is old, it still works well.;My laptop is old. However, it still works well.|Contrast.
            C|She loves animals. She works at a zoo.|She loves animals, so she works at a zoo.;She works at a zoo because she loves animals.;She loves animals, and she works at a zoo.|Joining word.
            C|The traffic was terrible. Therefore, we arrived late.|The traffic was terrible, so we arrived late.;We arrived late because the traffic was terrible.|so / because.
            C|I finished my work. Then I went for a walk.|I finished my work, and then I went for a walk.;After I finished my work, I went for a walk.|and then / after.
            X|It was dark, we switched on the lights.|It was dark, so we switched on the lights.;It was dark. We switched on the lights.;As it was dark, we switched on the lights.|Comma splice.
            X|The food was cold, however we ate it.|The food was cold. However, we ate it.;The food was cold; however, we ate it.;The food was cold, but we ate it.|however is not a joining word.
            X|I love cricket, my brother loves football.|I love cricket, but my brother loves football.;I love cricket, while my brother loves football.;I love cricket. My brother loves football.|Comma splice.
            A|The road was closed, so we took another route.
            A|The test was hard. However, most students passed.
            T|Correct the comma splice with 'because'.|I stayed at home, I had a fever.|I stayed at home because I had a fever.|because.
            T|Correct the comma splice with a full stop and 'However'.|The hotel was old, the rooms were clean.|The hotel was old. However, the rooms were clean.|Full stop + However.
            T|Correct the comma splice with a semicolon.|The baby was asleep, the house was quiet.|The baby was asleep; the house was quiet.|Semicolon.
            T|Correct the comma splice with 'so'.|We were hungry, we ordered some food.|We were hungry, so we ordered some food.|so.
            W|Write two correct sentences about your day: one joined with 'so' and one with a full stop + 'However'.|I woke up late, so I skipped breakfast. The day started badly. However, my meeting went very well.|18
            W|Correct this paragraph: 'I like my job, the people are friendly, the salary is low, I want a change.'|I like my job because the people are friendly. However, the salary is low, so I want a change.|16
            """),
        A2Step("parallel", "Parallel structure: lists and pairs", "Keep the same form in lists", listOf("b1-both-either-neither"), SENTENCE_STRUCTURE,
            listOf(Sec("Same form in a list", "When you list actions or qualities, use the same form for each: all -ing, all to + verb, all nouns, all adjectives.",
                "I like reading, cooking and swimming.", "She wants to travel, to learn and to meet people.", "✗ I like reading, to cook and swim. | I like reading, cooking and swimming."),
                Sec("Pairs", "both ... and, either ... or, neither ... nor, not only ... but also: the two parts should match.",
                    "The job is both interesting and well paid.", "You can either call or email me.")), """
            F|My hobbies are reading, cooking and ___ (swim).|swimming|All -ing.
            F|She wants to travel, to learn languages and ___ meet new people.|to|All to + verb.
            F|The hotel was clean, quiet and ___. (cheap / cheaply)|cheap|All adjectives.
            F|You can either call me ___ send an email.|or|either ... or.
            F|The course is both useful ___ interesting.|and|both ... and.
            M|Which sentence is correct?|I enjoy dancing, singing and painting.|I enjoy dancing, to sing and paint.|I enjoy to dance, singing and painting.|All -ing after enjoy.
            M|Which sentence is correct?|The new manager is friendly, organised and fair.|The new manager is friendly, organised and has fairness.|The new manager is friendly, organisation and fair.|All adjectives.
            M|Which sentence is correct?|We can go either by train or by bus.|We can go either by train or bus taking.|We can go either train or by the bus.|Matching parts.
            C|In the morning I exercise. I have breakfast. Then I read the news.|In the morning, I exercise, have breakfast and read the news.|Parallel verbs.
            C|The flat is big. It is bright. It has a nice location.|The flat is big, bright and well located.;The flat is big, bright and in a nice location.|Parallel adjectives.
            C|To stay healthy, eat well. Sleep enough. You should also exercise.|To stay healthy, eat well, sleep enough and exercise.|Parallel imperatives.
            C|My uncle doesn't drink. He doesn't smoke.|My uncle neither drinks nor smokes.;My uncle doesn't drink or smoke.|neither ... nor.
            C|She speaks Tamil. She also speaks Hindi.|She speaks both Tamil and Hindi.|both ... and.
            X|I like swimming, to run and cycling.|I like swimming, running and cycling.|All -ing.
            X|The work is hard, boring and it pays badly.|The work is hard, boring and badly paid.|All adjectives.
            X|He is not only clever but also has kindness.|He is not only clever but also kind.|Matching parts.
            A|She likes painting, gardening and reading.
            A|The room was small, dark and noisy.
            T|Make the list parallel.|My goals are to save money, getting fit and learn Japanese.|My goals are to save money, to get fit and to learn Japanese.;My goals are to save money, get fit and learn Japanese.|All to + verb.
            T|Make the list parallel.|The film was long, boring and it had too much violence.|The film was long, boring and too violent.|All adjectives.
            T|Use 'both ... and'.|The phone is cheap. It is also reliable.|The phone is both cheap and reliable.|both ... and.
            T|Use 'either ... or'.|We can eat at home. Or we can order food.|We can either eat at home or order food.|either ... or.
            W|Write a sentence listing three things you like doing at the weekend, all with -ing.|At the weekend, I like sleeping late, playing cricket and watching films.|12
            W|Describe your ideal job in one sentence with three adjectives.|My ideal job would be creative, flexible and well paid.|10
            """),
        A2Step("emphasis", "Adding emphasis", "so, such, really, even, at all, absolutely", listOf("b1-extreme-adjectives", "b1-so-such-that"), STYLE,
            listOf(Sec("Stronger feelings", "Use so + adjective, such (a) + adjective + noun, really, absolutely + extreme adjectives to make your sentences stronger.",
                "The concert was so good!", "It was such a beautiful day.", "I'm absolutely exhausted."),
                Sec("even and at all", "even shows surprise: He didn't even say thank you. at all makes a negative stronger: I didn't like it at all.",
                    "She even cooked dinner for us.", "I don't understand this at all.", "✗ I didn't like at all the film. | at all goes at the end: I didn't like the film at all.")), """
            F|The food was ___ delicious that I had a second plate.|so|so + adjective.
            F|It was ___ a long day. I'm going to bed.|such|such a + adjective + noun.
            F|I'm ___ exhausted after the trek.|absolutely;really|absolutely + extreme adjective.
            F|He didn't ___ say goodbye. How rude!|even|even = surprise.
            F|I didn't enjoy the film at ___.|all|not ... at all.
            M|Which sentence is the strongest?|The view was absolutely amazing.|The view was nice.|The view was quite good.|absolutely + extreme.
            M|Which sentence is correct?|I don't like coffee at all.|I don't like at all coffee.|At all I don't like coffee.|at all at the end.
            M|Which sentence shows surprise?|She even remembered my mother's birthday.|She remembered my mother's birthday.|She often remembered birthdays.|even = surprise.
            C|The baby was very tired. She fell asleep in the car.|The baby was so tired that she fell asleep in the car.|so ... that.
            C|It was a very hot day. We stayed in the pool all afternoon.|It was such a hot day that we stayed in the pool all afternoon.|such a ... that.
            C|He helped me move house. He also painted my kitchen!|He helped me move house and even painted my kitchen!|even = surprise.
            C|I don't understand this question. Not even a little.|I don't understand this question at all.|at all.
            C|The test was very, very easy.|The test was really easy.;The test was so easy.;The test was extremely easy.|Emphasis.
            X|It was so beautiful day.|It was such a beautiful day.;The day was so beautiful.|such a + adjective + noun.
            X|The museum was very fascinating.|The museum was absolutely fascinating.;The museum was really fascinating.|Extreme → absolutely.
            X|I didn't like at all the food.|I didn't like the food at all.|at all at the end.
            A|It was such a funny film.
            A|I didn't sleep at all last night.
            T|Make it stronger with 'so'.|The traffic was very bad.|The traffic was so bad.|so + adjective.
            T|Make it stronger with 'absolutely' and an extreme adjective.|I'm very hungry.|I'm absolutely starving.|absolutely + extreme.
            T|Add 'even'.|My boss gave me a day off. She sent me flowers too!|My boss gave me a day off and even sent me flowers!|even.
            T|Add 'at all'.|I don't remember that night.|I don't remember that night at all.|at all.
            W|Describe an amazing day in two sentences with so / such and absolutely.|My graduation was such a special day. My parents were so proud, and I was absolutely delighted.|14
            W|Describe a terrible meal in two sentences with 'at all' and 'even'.|I didn't like the food at all. The waiter didn't even bring us water.|12
            """),
        A2Step("softening", "Softening and hedging", "seem, tend to, probably, I'm not sure, a bit", listOf("b1-will-predictions", "b1-might-may-could-present"), STYLE,
            listOf(Sec("Why soften?", "Polite and careful speakers don't always say things too strongly. They use words that make a statement softer or less certain.",
                "It seems to be broken.", "Prices tend to go up in December.", "I'm not sure that's a good idea.", "The room is a bit small."),
                Sec("Useful tools", "seem / appear to + verb; tend to; probably / perhaps; might / may; I think / I don't think; a bit / slightly; not very + positive adjective (instead of a negative word).",
                    "He isn't very friendly. (softer than 'He's rude.')", "✗ It seems to broken. | It seems to be broken.")), """
            F|The printer ___ to be broken again.|seems;appears|seem to + verb.
            F|People ___ to eat late in Spain.|tend|tend to = usually.
            F|The plan is ___ too expensive. (soften: slightly)|a bit;slightly;a little|a bit / slightly.
            F|I don't ___ that's a good idea.|think|I don't think = softer no.
            F|He isn't very ___. (softer way to say 'He's unfriendly.')|friendly|not very + positive adjective.
            M|Which sentence is the most polite?|I'm not sure that's the best way.|That's wrong.|That's a stupid idea.|Softened disagreement.
            M|Which sentence is softer?|The soup is a bit salty.|The soup is terrible.|The soup is too salty to eat.|a bit = softer.
            M|Which sentence is correct?|She seems to be tired.|She seems to tired.|She seems be tired.|seem to be.
            C|The shop is closed. I think so, but I'm not sure.|The shop seems to be closed.;I think the shop is closed.;The shop might be closed.;The shop is probably closed.|Softened.
            C|Teenagers sleep late. Not always, but usually.|Teenagers tend to sleep late.|tend to.
            C|Your plan is bad. Say it politely.|I'm not sure your plan will work.;I don't think your plan is the best.;Your plan might not work.|Softened criticism.
            C|The hotel was dirty. Say it politely in a review.|The hotel wasn't very clean.;The hotel was a bit dirty.|not very / a bit.
            C|He will be late. Probably.|He will probably be late.;He'll probably be late.|probably.
            X|It seems to broken.|It seems to be broken.|seem to be.
            X|People tend eating more sweets at Diwali.|People tend to eat more sweets at Diwali.|tend to + verb.
            X|I think it's not a good idea.|I don't think it's a good idea.|More natural: I don't think...
            A|She seems to be a bit upset.
            A|Prices tend to rise before festivals.
            T|Soften with 'seem to'.|The machine is not working.|The machine doesn't seem to be working.;The machine doesn't seem to work.;The machine seems not to be working.|seem to.
            T|Soften with 'tend to'.|Indian weddings are usually very big.|Indian weddings tend to be very big.|tend to.
            T|Soften with 'not very'.|The service was slow.|The service wasn't very fast.;The service wasn't very quick.|not very + positive.
            T|Soften with 'I'm not sure'.|That's the wrong answer.|I'm not sure that's the right answer.;I'm not sure that's right.|I'm not sure.
            W|Write a polite review of a hotel with one problem, using softening words.|The hotel was in a great location. However, the rooms were a bit small and the Wi-Fi didn't seem to work.|16
            W|Disagree politely with a friend's plan in two sentences.|I'm not sure that's the best idea. It might be a bit expensive.|12
            """),
        A2Step("formal-informal", "Formal and informal sentences", "Change your sentences for a manager, a stranger or a friend", listOf("b1-would-you-mind"), STYLE,
            listOf(Sec("Different readers", "With friends: contractions, short sentences, phrasal verbs (find out, get back). Formal (manager, official, customer): full forms, polite phrases, more exact words (receive, inform, request).",
                "Informal: Thanks for getting back to me!", "Formal: Thank you for your reply.", "Informal: Can you send me the file?", "Formal: Could you please send me the file?"),
                Sec("Polite formal phrases", "I would like to..., I am writing to..., Could you please...?, I would be grateful if..., Please let me know if...",
                    "I would be grateful if you could call me.", "✗ Hi sir, send me the details fast. | Dear Sir, could you please send me the details?")), """
            F|I ___ like to book a table for four. (formal)|would|I would like = formal.
            F|___ you please send me the invoice?|Could|Could you please = polite.
            F|I am writing to ___ about the job advertisement. (formal: ask)|enquire;inquire;ask|Formal verb.
            F|I would be ___ if you could reply soon.|grateful|I would be grateful if...
            F|Please let me ___ if you need anything else.|know|Please let me know.
            M|Which is the most formal?|I would be grateful if you could help me.|Can you help me?|Help me out, please!|Formal phrase.
            M|Which is informal?|Thanks a lot for getting back to me!|Thank you for your reply.|I appreciate your response.|Informal: thanks, phrasal verb.
            M|Which is the best start for an email to a company?|Dear Sir or Madam,|Hey guys!|Hi buddy,|Formal greeting.
            W|Tell me the price. (Make it formal and polite.)|Could you please tell me the price?|4
            W|Write it in one or two sentences — I want to complain about my order. (formal email)|I am writing to complain about my order.|4
            W|Write it in one or two sentences — Thanks for helping me yesterday! (formal email to a manager)|Thank you for your help yesterday.|3
            W|Write it in one or two sentences — Can you call me back? (formal)|Could you please call me back?|3
            W|Write it in one or two sentences — We need to find out the time. (formal: discover / confirm)|We need to confirm the time.|3
            X|Hi sir, send me the details fast.|Dear Sir, could you please send me the details?;Dear Sir, could you send me the details, please?|Formal greeting + polite request.
            X|I want that you give me a refund.|I would like a refund.;I would like you to give me a refund.|Polite: I would like.
            X|Pls reply asap.|Please reply as soon as possible.|No text abbreviations in formal writing.
            A|I would like to request a day off.
            A|Could you please confirm the booking?
            T|Make it formal.|I'm sorry, but I can't come to the meeting.|I am afraid that I will not be able to attend the meeting.;I am sorry, but I will not be able to attend the meeting.;I'm afraid I won't be able to attend the meeting.|Formal.
            T|Make it informal.|Thank you for your invitation.|Thanks for inviting me!;Thanks for the invite!|Informal.
            T|Make it formal.|Can I get a copy of the report?|Could I have a copy of the report, please?;Could you please send me a copy of the report?|Polite formal request.
            T|Make it formal with 'I would be grateful if'.|Please reply by Friday.|I would be grateful if you could reply by Friday.|Formal phrase.
            W|Write the first two sentences of a formal email asking about a course.|Dear Sir or Madam, I am writing to ask about your evening English course. Could you please send me information about the fees and timings?|20
            W|Write two informal sentences to a friend inviting them to dinner.|Hey Anu! Are you free on Saturday? Come over for dinner — I'm making biryani!|12
            """),
        A2Step("clarifying", "Asking for clarification and checking", "Sorry, did you say...? Do you mean...?", listOf("b1-indirect-questions", "b1-question-tags"), QUESTIONS_NEGATIVES,
            listOf(Sec("When you don't understand", "Ask politely: Sorry, could you repeat that? Could you speak more slowly? What do you mean by...? Do you mean...? Sorry, did you say...?",
                "Sorry, did you say Tuesday or Thursday?", "What do you mean by 'flexible hours'?"),
                Sec("Checking you understood", "Repeat the important part or use a question tag: So the meeting is at three, isn't it? So you want me to send it today, right?",
                    "So, I need to bring two photos, is that right?", "✗ What you mean? | What do you mean?")), """
            F|Sorry, could you ___ that, please? I didn't hear.|repeat|Polite request.
            F|What do you ___ by 'flexible hours'?|mean|What do you mean by...?
            F|Sorry, ___ you say Monday or Sunday?|did|did you say...?
            F|Could you speak more ___, please?|slowly|speak slowly.
            F|So the train leaves at seven, ___ it?|doesn't|Question tag to check.
            M|Which question is correct?|What do you mean?|What you mean?|What means you?|Question order.
            M|Which is the most polite?|Sorry, could you say that again, please?|What?|Say again.|Polite.
            M|You want to check a date. You say:|So the party is on the 15th, is that right?|The party when?|Party 15?|Check by repeating.
            W|You didn't hear the price. Ask politely.|Sorry, could you repeat the price, please?|4
            W|You don't understand the word 'deadline'. Ask.|What do you mean by 'deadline'?|3
            W|Check that you need to arrive at nine.|So I need to arrive at nine, is that right?|6
            W|Write it in one or two sentences — The speaker talks too fast. Ask politely.|Could you speak more slowly, please?|3
            W|You heard 'fifteen' or 'fifty'? Check.|Sorry, did you say fifteen or fifty?|4
            X|What you mean by that?|What do you mean by that?|do + you + mean.
            X|Can you repeat again, please?|Can you repeat that, please?;Could you say that again, please?|repeat (no again).
            X|Sorry, you said Tuesday?|Sorry, did you say Tuesday?|did you say...?
            A|Sorry, could you spell that, please?
            A|What exactly do you mean by that?
            T|Make it polite.|Repeat!|Could you repeat that, please?;Sorry, could you repeat that, please?|Polite request.
            T|Ask about the meaning of 'refund'.|refund?|What do you mean by 'refund'?;What does 'refund' mean?|Ask about a word.
            T|Check the information with a question tag.|The office opens at nine.|The office opens at nine, doesn't it?|Question tag.
            T|Ask which one.|Did he say 'Ravi' or 'Rahul'? You aren't sure.|Sorry, did you say Ravi or Rahul?|did you say ... or ...?
            W|Write two questions you could ask in a phone call when the line is bad.|Sorry, could you repeat that? Did you say the meeting is at four?|10
            W|Write two questions to check instructions from your boss.|So you want the report by Friday, is that right? Do you mean the full report or just a summary?|16
            """),
        A2Step("comparison-sentences", "Comparing in detail", "much better, not as ... as, twice as, the same as", listOf("b1-comparing-modifiers"), SENTENCE_STRUCTURE,
            listOf(Sec("How big is the difference?", "Use much / far / a lot for a big difference, a bit / slightly for a small one. Use not as ... as to say less. Use twice / three times as ... as for numbers.",
                "The train is much faster than the bus.", "My flat isn't as big as yours.", "This phone is twice as expensive as that one."),
                Sec("Similar and different", "the same as, similar to, different from, like (= similar to).",
                    "Your bag is the same as mine.", "Pune's weather is similar to Bengaluru's.", "✗ He is more taller than me. | He is taller than me.")), """
            F|The metro is ___ faster than the bus. (big difference)|much;far;a lot|much + comparative.
            F|My house isn't ___ big as yours.|as|not as ... as.
            F|This TV is twice ___ expensive as that one.|as|twice as ... as.
            F|Your answer is the same ___ mine.|as|the same as.
            F|Chennai is a ___ hotter than Bengaluru. (small difference)|bit;little|a bit + comparative.
            M|Which sentence is correct?|My brother is much taller than me.|My brother is more taller than me.|My brother is very taller than me.|much + comparative.
            M|Which sentence means 'Delhi is bigger'?|Jaipur isn't as big as Delhi.|Jaipur is as big as Delhi.|Delhi isn't as big as Jaipur.|not as ... as.
            M|Which sentence is correct?|Flights are three times as expensive as trains.|Flights are three times expensive than trains.|Flights are three times as expensive than trains.|times as ... as.
            C|The bus costs 50 rupees. The taxi costs 500 rupees.|The taxi is ten times as expensive as the bus.;The taxi is much more expensive than the bus.;The bus is much cheaper than the taxi.|Compare with numbers.
            C|My phone is 2 years old. Your phone is 2 years old.|My phone is as old as yours.;My phone is the same age as yours.|as ... as / the same as.
            C|The old road took 2 hours. The new road takes 1 hour.|The new road is twice as fast as the old one.;The new road is much faster than the old one.;The old road was twice as slow.|twice as.
            C|My sister is 160 cm. I am 165 cm.|I'm a bit taller than my sister.;My sister isn't as tall as me.;I'm slightly taller than my sister.|Small difference.
            C|Tea and coffee both wake me up. They're almost the same.|Tea is similar to coffee.;Tea is like coffee.;Tea wakes me up as much as coffee.|similar to.
            X|He is more taller than me.|He is taller than me.;He's taller than me.|No more + -er.
            X|My city is not so clean like yours.|My city is not as clean as yours.;My city isn't as clean as yours.|not as ... as.
            X|This exam was very easier than the last one.|This exam was much easier than the last one.|much + comparative.
            A|The new office is much bigger than the old one.
            A|Travelling by train isn't as tiring as driving.
            T|Use 'not as ... as'.|Bikes are cheaper than cars.|Cars aren't as cheap as bikes.;Cars are not as cheap as bikes.|not as ... as.
            T|Use 'twice as ... as'.|My salary is 40,000. My friend's salary is 20,000.|My salary is twice as high as my friend's.;My salary is twice as much as my friend's.|twice as.
            T|Use 'much'.|Online shopping is easier than going to the shop.|Online shopping is much easier than going to the shop.|much + comparative.
            T|Use 'different from'.|My hometown and Mumbai are not the same at all.|My hometown is very different from Mumbai.;My hometown is completely different from Mumbai.|different from.
            W|Compare two places you know in two sentences with 'much' and 'not as ... as'.|Bengaluru is much busier than Mysuru. Mysuru isn't as expensive as Bengaluru.|11
            W|Compare your life now and ten years ago in two sentences.|My life is much more stressful now. I'm not as fit as I was ten years ago.|14
            """),
        A2Step("concise", "Being concise", "Say it clearly in fewer words", listOf("style-concise"), STYLE,
            listOf(Sec("Remove extra words", "Cut words that repeat an idea (return back, repeat again, free gift), empty phrases (in my personal opinion, at this moment in time) and long ways of saying short things.",
                "✗ In my personal opinion, I think that... | I think...", "✗ due to the fact that | because", "✗ at this moment in time | now"),
                Sec("Combine and choose a strong word", "Join short sentences, and choose one exact word instead of many: very big → huge, make a decision → decide.",
                    "We made a decision to leave. → We decided to leave.", "He gave a description of the house. → He described the house.")), """
            F|He ___ to leave early. (made a decision)|decided|One verb.
            F|We left early ___ the traffic. (due to the fact that there was)|because of;due to|Shorter.
            F|Please ___ the form. (fill in all of the details in)|complete;fill in|One verb.
            F|She ___ the problem to us. (gave an explanation of)|explained|One verb.
            F|I'm busy ___. (at this moment in time)|now;right now;at the moment|Shorter.
            M|Which sentence is the most concise?|I think we should leave.|In my personal opinion, I think that we should leave.|I personally think in my opinion we should leave.|Remove extra words.
            M|Which sentence has no repetition?|Please return the book.|Please return back the book.|Please return the book back again.|return = give back.
            M|Which sentence is the most concise?|The meeting was cancelled because of the rain.|The meeting was cancelled due to the fact that it was raining outside.|Due to the reason of rain, the meeting was cancelled.|Short and clear.
            C|We had a discussion about the plan. We discussed it for two hours.|We discussed the plan for two hours.|One verb.
            C|The car is red in colour. It is small in size.|The car is small and red.;The car is red and small.|Remove 'in colour', 'in size'.
            C|Can you repeat that again? Please repeat it.|Can you repeat that?;Could you repeat that, please?|repeat (no again).
            C|At this point in time, we are not able to give you a refund.|We cannot give you a refund now.;We can't give you a refund at the moment.;At the moment, we can't give you a refund.|Shorter.
            C|The house was very, very big. It was enormous in size.|The house was enormous.;The house was huge.|One strong word.
            X|In my opinion, I think the film was boring.|In my opinion, the film was boring.;I think the film was boring.|Don't say both.
            X|We went back and returned home at ten.|We returned home at ten.;We went back home at ten.|returned = went back.
            X|The reason why I'm late is because the bus broke down.|I'm late because the bus broke down.|Shorter.
            A|We decided to cancel the trip.
            A|Please complete the form.
            T|Make it shorter.|She made an attempt to climb the wall.|She tried to climb the wall.|One verb.
            T|Make it shorter.|I am of the opinion that we should wait.|I think we should wait.|Shorter.
            T|Make it shorter.|We will have a meeting in the month of June.|We will meet in June.;We'll meet in June.;We will have a meeting in June.|Shorter.
            T|Make it shorter.|He gave a description of the thief to the police.|He described the thief to the police.|One verb.
            W|Rewrite this in fewer words: 'Due to the fact that it was raining heavily, we made a decision to stay inside the house.'|Because it was raining heavily, we decided to stay inside.|10
            W|Rewrite in fewer words: 'In my personal opinion, I think that the new mall is very, very big in size and it is too large.'|I think the new mall is too big.|6
            """),
        A2Step("paraphrasing", "Saying it another way", "Paraphrase with synonyms and different structures", listOf("b1-passive-by", "b1-although"), SENTENCE_STRUCTURE,
            listOf(Sec("Why paraphrase?", "In exams, summaries and conversations you often need to say the same thing in other words. Change the words (synonyms) and the structure (active ↔ passive, although ↔ despite, because ↔ so).",
                "The shop was closed, so we went home. = We went home because the shop was closed.", "People speak Tamil here. = Tamil is spoken here."),
                Sec("Keep the meaning", "A paraphrase must mean the same. Check that you haven't changed the time, the number or who did what.",
                    "It started at six. ≠ It finished at six.", "✗ 'Few people came' → 'Many people came.' | That changes the meaning.")), """
            F|He's too young to drive. = He isn't old ___ to drive.|enough|too young = not old enough.
            F|I prefer tea to coffee. = I ___ tea more than coffee.|like|prefer = like more.
            F|She started working here three years ago. = She has worked here ___ three years.|for|ago → for + present perfect.
            F|Although it rained, we played. = ___ the rain, we played.|Despite;In spite of|although → despite.
            F|Shakespeare wrote Hamlet. = Hamlet was ___ by Shakespeare.|written|Active → passive.
            M|Which sentence means the same as 'I haven't seen him for a year'?|The last time I saw him was a year ago.|I saw him a year later.|I will see him in a year.|Same meaning.
            M|Which sentence means the same as 'It's not necessary to bring food'?|You don't need to bring food.|You mustn't bring food.|You must bring food.|not necessary = don't need to.
            M|Which sentence changes the meaning?|The film ended at nine. → The film started at nine.|The film ended at nine. → The film finished at nine.|The film ended at nine. → At nine, the film was over.|start ≠ end.
            C|We went home early because we were tired. (Use 'so'.)|We were tired, so we went home early.|because ↔ so.
            C|The bridge was built in 1965. (Use active: 'They')|They built the bridge in 1965.|Passive → active.
            C|It's a pity I can't drive. (Use 'I wish')|I wish I could drive.|wish + could.
            C|Can you tell me the time? (Use 'What')|What time is it?;What's the time?|Direct question.
            C|This is the most beautiful beach I've ever seen. (Use 'never')|I've never seen such a beautiful beach.;I've never seen a more beautiful beach.;I have never seen a beach as beautiful as this.|Same meaning.
            X|She's too young to vote. = She isn't enough old to vote.|She isn't old enough to vote.|adjective + enough.
            X|I started living here in 2020. = I live here since 2020.|I have lived here since 2020.;I've lived here since 2020.;I've been living here since 2020.|Present perfect.
            X|Despite he was tired, he worked late.|Despite being tired, he worked late.;Although he was tired, he worked late.|despite + -ing.
            A|I have never been to Ladakh before.
            A|The film was so boring that I left.
            T|Say it another way with 'enough'.|The box is too heavy for me to lift.|I'm not strong enough to lift the box.;I am not strong enough to lift the box.|too → not ... enough.
            T|Say it another way with 'used to'.|I smoked before, but I don't smoke now.|I used to smoke.|used to.
            T|Say it another way with the passive.|Someone stole my wallet.|My wallet was stolen.|Passive.
            T|Say it another way with 'not as ... as'.|My car is faster than yours.|Your car isn't as fast as mine.;Your car is not as fast as mine.|not as ... as.
            W|Paraphrase: 'It's important to drink water when it's hot.' Write two different versions.|You should drink water when it's hot. Drinking water is essential in hot weather.|12
            W|Paraphrase: 'I couldn't sleep because the neighbours were noisy.' Use 'so' and then 'because of'.|The neighbours were noisy, so I couldn't sleep. I couldn't sleep because of the noisy neighbours.|16
            """),
        A2Step("examples", "Giving examples", "for example, such as, like, including, for instance", listOf("compound-sentences"), CLAUSES,
            listOf(Sec("Examples make ideas clear", "After a general point, give an example. for example / for instance start a new sentence or come after a comma. such as / like / including come before a noun.",
                "I enjoy outdoor sports, such as hiking and cycling.", "Some cities are very crowded. For example, Mumbai has over 20 million people."),
                Sec("Punctuation", "For example, ... (comma after it at the start). such as + noun (no comma needed after such as).",
                    "✗ I like fruits for example mangoes. | I like fruits, for example mangoes. / I like fruits such as mangoes.")), """
            F|I like spicy food, ___ as biryani and chicken 65.|such|such as + noun.
            F|Many apps are free. For ___, WhatsApp is free to use.|example;instance|For example, ...
            F|We sell everything, ___ fruit, vegetables and milk.|including|including + noun.
            F|Some animals, ___ cats and dogs, make good pets.|like;such as|like / such as.
            F|There are many ways to save money. For example, you ___ cook at home.|can;could|Example sentence.
            M|Which sentence is punctuated correctly?|There are many festivals in India, for example Diwali and Holi.|There are many festivals in India for example, Diwali and Holi.|There are many festivals in India, for, example Diwali and Holi.|Comma before for example.
            M|Which sentence is correct?|I play some instruments, such as the guitar and the tabla.|I play some instruments, such as I play the guitar.|I play some instruments, such the guitar.|such as + noun.
            M|Which sentence gives an example?|Exercise has many benefits. For instance, it improves your sleep.|Exercise has many benefits. However, it's hard.|Exercise has many benefits, so I run.|For instance = example.
            C|I enjoy water sports. I love swimming and surfing.|I enjoy water sports, such as swimming and surfing.;I enjoy water sports like swimming and surfing.;I enjoy water sports, for example swimming and surfing.|Example.
            C|Many people work from home now. My sister works from home three days a week.|Many people work from home now. For example, my sister works from home three days a week.|For example.
            C|The shop sells electronics. It sells phones, laptops and cameras.|The shop sells electronics, including phones, laptops and cameras.;The shop sells electronics such as phones, laptops and cameras.|including / such as.
            C|Some vegetables are rich in iron. Spinach is one of them.|Some vegetables, such as spinach, are rich in iron.;Some vegetables are rich in iron, for example spinach.|Example.
            C|Social media can be dangerous. Fake news spreads quickly.|Social media can be dangerous. For example, fake news spreads quickly.|For example.
            X|I like many sports for example cricket.|I like many sports, for example cricket.;I like many sports, such as cricket.|Comma before for example.
            X|She speaks languages such as she speaks French.|She speaks languages such as French.|such as + noun.
            X|There are many problems, for instance the traffic, for example the noise.|There are many problems, for example the traffic and the noise.;There are many problems, such as the traffic and the noise.|One example word.
            A|I love Indian sweets, such as jalebi and ladoo.
            A|For example, you can walk instead of driving.
            W|Add an example with 'such as'. My town has many historical buildings.|My town has many historical buildings, such as the old fort and the clock tower.|9
            W|Add an example with 'For example'. Learning English can help your career.|Learning English can help your career. For example, you can get a job in an international company.|10
            T|Use 'including'.|I visited many states: Kerala, Goa and Assam.|I visited many states, including Kerala, Goa and Assam.|including.
            T|Use 'for instance'.|Some jobs are stressful. Doctors often work long hours.|Some jobs are stressful. For instance, doctors often work long hours.|For instance.
            W|Write a general statement about your city and support it with an example.|My city has excellent street food. For example, you can find delicious chaat on almost every corner.|16
            W|Write one sentence with 'such as' about your hobbies.|I enjoy creative hobbies such as painting, pottery and photography.|10
            """),
    )
}
