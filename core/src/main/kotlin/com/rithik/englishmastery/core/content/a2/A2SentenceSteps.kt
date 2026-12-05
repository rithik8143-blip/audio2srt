package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 Sentence Construction steps 3–16. */
internal object A2SentenceSteps {
    val all = listOf(
        A2Step("compound", "Joining sentences: and, but, or, so", "Two complete ideas in one sentence", listOf("conjunctions"), CLAUSES,
            listOf(Sec("Two complete ideas", "A compound sentence joins two complete sentences (each with a subject and verb) with and, but, or or so. Put a comma before but and so in longer sentences.",
                "I finished work early, so I went to the gym.", "She likes tea, but her husband prefers coffee.", "✗ I was tired, I went to bed. | Two sentences need a joining word: I was tired, so I went to bed."),
                Sec("Choosing the word", "and = adds, but = contrast, or = choice, so = result.",
                    "We can take the bus, or we can walk.", "It was raining, and the roads were wet.")), """
            F|I was hungry, ___ I made a sandwich.|so|so = result.
            F|He's rich, ___ he isn't happy.|but;yet|but = contrast.
            F|You can pay by card, ___ you can pay in cash.|or|or = choice.
            F|She cleaned the kitchen, ___ I washed the clothes.|and;while|and = adds information.
            M|Which sentence is correct?|The shop was closed, so we went home.|The shop was closed, we went home.|The shop was closed so, we went home.|Join two sentences with a comma + so.
            M|Choose the best word: 'I called him twice, ___ he didn't answer.'|but|so|or|Contrast: but.
            C|I missed the bus. I was late for work.|I missed the bus, so I was late for work.;I missed the bus and I was late for work.;I missed the bus, and I was late for work.|so shows the result.
            C|The flat is small. It's very comfortable.|The flat is small, but it's very comfortable.;The flat is small but it's very comfortable.;The flat is small, but it is very comfortable.|but shows contrast.
            C|We can stay at home. We can go to the cinema.|We can stay at home, or we can go to the cinema.;We can stay at home or go to the cinema.;We can stay at home or we can go to the cinema.|or = choice.
            X|It was late, we took a taxi.|It was late, so we took a taxi.|Join two sentences with so, not just a comma.
            X|I like football but, my brother likes cricket.|I like football, but my brother likes cricket.|The comma goes before but.
            A|She was tired, so she went to bed early.
            A|We wanted to go out, but it was raining.
            T|Join with 'so'.|The road was closed. We took another way.|The road was closed, so we took another way.|so + result.
            W|Write a sentence about your day with 'but' and one with 'so'.|I wanted to cook, but I was too tired. I was hungry, so I ordered food.|14
            """),
        A2Step("time-clauses", "Time clauses: when, while, before, after", "Show when one action happens compared to another", listOf("when-while", "future-time-clauses"), CLAUSES,
            listOf(Sec("Two actions in time", "Use when, while, before, after and as soon as to join two actions. If the time clause comes first, add a comma.",
                "When I got home, I made dinner.", "I made dinner when I got home.", "Before you leave, turn off the lights."),
                Sec("while and when", "while + longer background action (often past continuous); when + short action.",
                    "While I was cooking, the phone rang.", "I was cooking when the phone rang."),
                Sec("Future time clauses", "After when, before, after, as soon as, use the present simple for the future, not will.",
                    "I'll call you when I arrive.", "✗ I'll call you when I will arrive. | Use present simple after when.")), """
            F|I'll call you when I ___ (arrive).|arrive|Present simple after when for the future.
            F|___ I was walking home, I saw an accident.|While;As;When|while + background action.
            F|Wash your hands ___ you eat.|before|before = earlier than.
            F|We went for a walk ___ we had dinner.|after;before|after = later than.
            M|Which sentence is correct?|I'll text you as soon as I get there.|I'll text you as soon as I will get there.|I text you as soon as I will get there.|Present simple after as soon as.
            M|Which sentence has the comma in the right place?|When the film ended, we went home.|When the film ended we, went home.|When, the film ended we went home.|Comma after the time clause when it comes first.
            C|I was having a shower. The doorbell rang.|While I was having a shower, the doorbell rang.;The doorbell rang while I was having a shower.;I was having a shower when the doorbell rang.|while + background.
            C|I finished my homework. I watched TV.|After I finished my homework, I watched TV.;I watched TV after I finished my homework.;I finished my homework before I watched TV.|after/before show order.
            X|I will wait here until you will come back.|I will wait here until you come back.;I'll wait here until you come back.|Present simple after until.
            X|When I arrived the station, the train left.|When I arrived at the station, the train left.;When I arrived at the station, the train had left.|arrive at a place.
            A|When I got home, my family was watching TV.
            A|I'll tell her as soon as she arrives.
            T|Start the sentence with 'Before'.|Check your answers before you finish the exam.|Before you finish the exam, check your answers.|Comma after the time clause.
            W|Write two sentences about your morning with 'after' and 'before'.|After I wake up, I drink a glass of water. I always have breakfast before I leave home.|16
            """),
        A2Step("purpose", "Purpose: to, for, so that", "Say why someone does something", listOf("sentence-expansion", "purpose-to"), SENTENCE_STRUCTURE,
            listOf(Sec("to + verb", "Use to + verb to give a purpose.", "I went to the bank to get some money.", "She's saving money to buy a car.",
                "✗ I came here for learn English. | Use to + verb: I came here to learn English."),
                Sec("for + noun", "Use for + noun for a purpose or reason.", "I went to the shop for some bread.", "We stopped for lunch."),
                Sec("so that", "Use so that + subject + can/will when the purpose has its own subject.", "I'll write it down so that I don't forget.", "Speak slowly so that everyone can understand.")), """
            F|I went to the market ___ buy vegetables.|to|to + verb for purpose.
            F|We stopped at a café ___ coffee.|for|for + noun.
            F|I'm studying English ___ get a better job.|to|to + verb.
            F|Turn on the light so ___ we can see.|that|so that + clause.
            M|Which sentence is correct?|I called her to ask about the meeting.|I called her for ask about the meeting.|I called her for to ask about the meeting.|to + verb, not for + verb.
            M|Choose the best ending: 'I set two alarms...'|so that I don't oversleep.|for not oversleeping.|to I don't oversleep.|so that + clause.
            C|I went to the post office. I wanted to send a parcel.|I went to the post office to send a parcel.|to + verb replaces 'I wanted to'.
            C|She's learning to drive. She wants to visit her parents more often.|She's learning to drive so that she can visit her parents more often.;She's learning to drive to visit her parents more often.;She is learning to drive so that she can visit her parents more often.|so that / to for purpose.
            X|I went to Delhi for visit my uncle.|I went to Delhi to visit my uncle.|to + verb.
            X|He's saving money for buying a bike.|He's saving money to buy a bike.;He is saving money to buy a bike.;He's saving money for a bike.|to + verb, or for + noun.
            A|I get up early to go for a run.
            A|We left early so that we could avoid the traffic.
            T|Join with 'to'.|I went to the library. I wanted to return a book.|I went to the library to return a book.|to + verb.
            W|Write two sentences about why you do things: one with 'to' and one with 'so that'.|I drink a lot of water to stay healthy. I write a list so that I don't forget anything.|16
            """),
        A2Step("relatives", "Who, which and that", "Add information about a person or thing", listOf("relative-clauses-a2"), CLAUSES,
            listOf(Sec("Defining relative clauses", "Use who for people and which or that for things, to say which person or thing you mean.",
                "The woman who lives next door is a doctor.", "The phone which I bought last week is broken.", "This is the bus that goes to the airport."),
                Sec("No extra pronoun", "Don't repeat the pronoun inside the relative clause.", "✗ The man who he called you is my uncle. | Remove 'he': The man who called you is my uncle.",
                    "✗ The book that I read it was great. | Remove 'it'.")), """
            F|The man ___ fixed my car was very helpful.|who;that|who for people.
            F|I lost the umbrella ___ you gave me.|which;that|which/that for things.
            F|She's the teacher ___ taught me English.|who;that|who for people.
            F|Is this the train ___ goes to Pune?|that;which|that/which for things.
            M|Which sentence is correct?|The girl who won the prize is my cousin.|The girl which won the prize is my cousin.|The girl who she won the prize is my cousin.|who for people; no extra 'she'.
            M|Which sentence is correct?|The restaurant that we went to was very expensive.|The restaurant that we went to it was very expensive.|The restaurant who we went to was very expensive.|that for things; no extra 'it'.
            C|I have a friend. She lives in Canada.|I have a friend who lives in Canada.;I have a friend that lives in Canada.|who replaces 'she'.
            C|This is the laptop. I bought it yesterday.|This is the laptop which I bought yesterday.;This is the laptop that I bought yesterday.;This is the laptop I bought yesterday.|which/that replaces 'it'.
            X|The man who he lives upstairs is very noisy.|The man who lives upstairs is very noisy.|Don't repeat the subject.
            X|I like films which they make me laugh.|I like films which make me laugh.;I like films that make me laugh.|Don't repeat 'they'.
            A|The woman who works in the bakery is very friendly.
            A|This is the song that I told you about.
            T|Join with 'who'.|That's the doctor. She helped my mother.|That's the doctor who helped my mother.;That's the doctor that helped my mother.|who replaces she.
            W|Write two sentences: one about a person (who) and one about a thing (which/that).|My uncle is the person who taught me to swim. I still have the watch that my father gave me.|16
            """),
        A2Step("if-sentences", "If sentences", "Talk about real possibilities and results", listOf("first-conditional-a2"), TENSES,
            listOf(Sec("First conditional", "If + present simple, will + verb: a possible future situation and its result.",
                "If it rains, we'll stay at home.", "If you study, you'll pass.", "✗ If it will rain, we stay home. | Present simple after if; will in the result."),
                Sec("Zero conditional", "If + present simple, present simple: things that are always true.", "If you heat ice, it melts.", "If I drink coffee at night, I can't sleep."),
                Sec("Comma rule", "If the if-clause comes first, use a comma. If it comes second, no comma.", "We'll stay at home if it rains.")), """
            F|If it ___ (rain) tomorrow, we'll stay at home.|rains|Present simple after if.
            F|If you leave now, you ___ (catch) the bus.|will catch|will + verb in the result.
            F|If you heat water to a hundred degrees, it ___ (boil).|boils|Zero conditional: always true.
            F|I'll call you if I ___ (have) time.|have|Present simple after if.
            M|Which sentence is correct?|If I see him, I'll tell him.|If I will see him, I'll tell him.|If I see him, I tell him tomorrow.|If + present, will + verb.
            M|Which sentence is a general truth?|If I don't sleep enough, I feel tired.|If I don't sleep tonight, I'll feel tired.|If I didn't sleep, I felt tired.|Zero conditional: present + present.
            C|You might be late. Call me.|If you are late, call me.;If you're late, call me.;Call me if you are late.;Call me if you're late.|if + condition.
            C|It might be sunny. We'll go to the beach.|If it is sunny, we'll go to the beach.;If it's sunny, we'll go to the beach.;We'll go to the beach if it's sunny.;If it is sunny, we will go to the beach.|First conditional.
            X|If you will come, I will be happy.|If you come, I will be happy.;If you come, I'll be happy.|No will after if.
            X|If I will have money, I buy a car.|If I have money, I will buy a car.;If I have money, I'll buy a car.|Present after if, will in the result.
            A|If you need help, call me.
            A|We'll go for a walk if it stops raining.
            T|Put the if-clause first.|I'll buy it if it's cheap.|If it's cheap, I'll buy it.;If it is cheap, I will buy it.;If it's cheap, I will buy it.|Comma after the if-clause.
            W|Write two first conditional sentences about your plans for the weekend.|If the weather is good, I'll go to the beach. If I'm tired, I'll stay at home and read.|16
            """),
        A2Step("indirect-questions", "Polite indirect questions", "Could you tell me where...? Do you know if...?", listOf("questions-do", "word-order"), WORD_ORDER,
            listOf(Sec("Direct and indirect", "Indirect questions start with a polite phrase: Could you tell me..., Do you know..., I'd like to know.... After the question word, use normal sentence order (subject + verb).",
                "Where is the station? → Could you tell me where the station is?", "What time does it open? → Do you know what time it opens?", "✗ Could you tell me where is the bank? | Subject before verb: where the bank is."),
                Sec("Yes/no questions", "Use if or whether.", "Is it open? → Do you know if it's open?", "Does he speak Hindi? → Could you tell me whether he speaks Hindi?")), """
            F|Could you tell me where the toilets ___?|are|Subject + verb at the end.
            F|Do you know ___ the shop is open on Sunday?|if;whether|if/whether for yes/no questions.
            F|I'd like to know how much it ___.|costs|No 'does' in indirect questions.
            F|Could you tell me what time the train ___?|leaves|No 'does'.
            M|Which question is correct?|Could you tell me where the bus stop is?|Could you tell me where is the bus stop?|Could you tell me where does the bus stop is?|Indirect: subject + verb.
            M|Which question is correct?|Do you know if she's coming?|Do you know is she coming?|Do you know if is she coming?|if + subject + verb.
            T|Make it indirect with 'Could you tell me'.|Where is the post office?|Could you tell me where the post office is?|where + subject + verb.
            T|Make it indirect with 'Do you know'.|What time does the film start?|Do you know what time the film starts?|Remove 'does'; add -s.
            T|Make it indirect with 'Do you know'.|Is the museum open today?|Do you know if the museum is open today?;Do you know whether the museum is open today?|if/whether.
            X|Can you tell me what time is it?|Can you tell me what time it is?|Subject before verb.
            X|Do you know where does Ravi live?|Do you know where Ravi lives?|No 'does'.
            A|Could you tell me how much this costs?
            A|Do you know if there's a pharmacy near here?
            W|Write two polite indirect questions you could ask at a hotel reception.|Could you tell me what time breakfast is? Do you know if there's a bank near here?|14
            """),
        A2Step("adverb-position", "Where adverbs go", "often, already, still, just, yet, also, never", listOf("word-order", "adverbs-frequency"), WORD_ORDER,
            listOf(Sec("Before the main verb", "Frequency adverbs (always, usually, often, never) and also, just, already, still usually go before the main verb but after be.",
                "I usually walk to work.", "She is always late.", "I have already eaten.", "✗ I go always to the gym. | Before the main verb: I always go."),
                Sec("yet and still", "yet goes at the end of negatives and questions; still goes before the verb.", "Have you finished yet?", "I haven't finished yet.", "I still live with my parents.")), """
            F|I ___ drink coffee in the evening. (never)|never|Before the main verb.
            M|Which sentence is correct?|She often visits her grandmother.|She visits often her grandmother.|Often she visits her grandmother often.|Frequency adverb before the main verb.
            M|Which sentence is correct?|He is usually tired after work.|He usually is tired after work.|He is tired usually after work.|After 'be'.
            M|Which sentence is correct?|Have you finished your homework yet?|Have you yet finished your homework?|Yet have you finished your homework?|yet at the end of questions.
            X|I eat always rice for lunch.|I always eat rice for lunch.|Before the main verb.
            X|I have finished already the report.|I have already finished the report.;I've already finished the report.;I have finished the report already.|already before the past participle (or at the end).
            X|She hasn't yet called me.|She hasn't called me yet.|yet at the end.
            X|I live still in Guntur.|I still live in Guntur.|still before the main verb.
            A|I have just finished my homework.
            A|My brother also plays the guitar.
            A|We usually have dinner at nine.
            T|Add 'often'.|We go to the cinema at weekends.|We often go to the cinema at weekends.|before the main verb.
            T|Add 'already'.|I have paid the bill.|I have already paid the bill.;I've already paid the bill.|after have, before the participle.
            W|Write three sentences about your habits with always, sometimes and never.|I always drink tea in the morning. I sometimes go swimming. I never eat meat.|12
            """),
        A2Step("adjectives-ed-ing", "Adjectives: -ed or -ing, and order", "bored or boring? a big old house", listOf("adjectives", "adjectives-ed-ing"), WORD_CHOICE,
            listOf(Sec("-ed and -ing", "-ed adjectives describe how a person feels. -ing adjectives describe the thing that causes the feeling.",
                "I'm bored. The film is boring.", "She was surprised. The news was surprising.", "✗ I'm very interesting in music. | You feel interested: I'm interested in music."),
                Sec("Order of adjectives", "Opinion → size → age → colour → origin → material → noun.", "a lovely small old wooden table", "a big black Italian car")), """
            F|The lesson was very ___. I almost fell asleep. (bore)|boring|-ing = the thing.
            F|I was ___ when I heard the news. (surprise)|surprised|-ed = how you feel.
            F|The documentary about tigers was really ___. (interest)|interesting|-ing = the thing.
            F|After the long journey, we were very ___. (tire)|tired|-ed = how you feel.
            M|Which sentence is correct?|I'm excited about the trip.|I'm exciting about the trip.|I'm excite about the trip.|-ed for feelings.
            M|Which order is correct?|a beautiful old house|an old beautiful house|a house beautiful old|Opinion before age.
            M|Which order is correct?|a small red bag|a red small bag|a bag small red|Size before colour.
            X|The last episode of the series was very surprised.|The last episode of the series was very surprising.|surprising = the thing.
            X|I'm confusing about the instructions.|I'm confused about the instructions.|You feel confused.
            X|She bought a cotton blue new shirt.|She bought a new blue cotton shirt.|Age → colour → material.
            A|It was an interesting and relaxing holiday.
            A|She has a lovely big wooden table.
            T|Rewrite with the person as subject.|The film frightened me.|I was frightened by the film.;I was frightened.|-ed for the person.
            W|Write two sentences: one with an -ed adjective and one with an -ing adjective.|I was tired after work. The journey home was really tiring.|10
            """),
        A2Step("comparing", "Comparing in sentences", "than, as... as, the most, not as... as", listOf("comparatives", "superlatives-a2", "as-as"), WORD_CHOICE,
            listOf(Sec("Comparatives", "Short adjectives: -er + than. Long adjectives: more + adjective + than.", "Delhi is bigger than Jaipur.", "This phone is more expensive than that one."),
                Sec("as... as", "as + adjective + as = the same; not as... as = less.", "My brother is as tall as my father.", "The bus isn't as fast as the train."),
                Sec("Superlatives", "the -est / the most + adjective, often with in or of.", "It's the tallest building in the city.", "She's the most helpful person in the office.", "✗ He is the most tall. | Short adjective: the tallest.")), """
            F|My flat is ___ than yours. (small)|smaller|small → smaller.
            F|This exam was more ___ than the last one. (difficult)|difficult|more + long adjective.
            F|Ravi is as old ___ me.|as|as... as.
            F|It's the ___ day of the year. (hot)|hottest|hot → hottest.
            M|Which sentence is correct?|The train is not as cheap as the bus.|The train is not as cheap than the bus.|The train is not so cheap like the bus.|not as... as.
            M|Which sentence is correct?|This is the most beautiful beach in Goa.|This is the beautifulest beach in Goa.|This is most beautiful beach of Goa.|the most + long adjective + in.
            X|My sister is more taller than me.|My sister is taller than me.;My sister is taller than I am.|Don't use more with -er.
            X|This is the better restaurant in town.|This is the best restaurant in town.|Superlative: the best.
            X|She is as clever like her mother.|She is as clever as her mother.|as... as.
            A|The metro is faster than the bus.
            A|This is the most comfortable chair in the house.
            T|Use 'not as... as'.|The bus is slower than the train.|The bus isn't as fast as the train.;The bus is not as fast as the train.|not as + opposite adjective + as.
            T|Use a superlative.|No mountain in India is higher than Kangchenjunga.|Kangchenjunga is the highest mountain in India.|the + -est + in.
            W|Write two sentences comparing two cities or two people you know.|Hyderabad is bigger than Warangal, but Warangal is quieter. My father is as tall as my uncle.|14
            """),
        A2Step("run-ons", "Complete sentences: no run-ons or fragments", "Every sentence needs a subject, a verb and one clear idea", listOf("sentence-basics", "end-punctuation"), SENTENCE_STRUCTURE,
            listOf(Sec("Fragments", "A fragment is not a complete sentence. It has no subject or no main verb, or it starts with because and stops.",
                "✗ Because I was tired. | Add the main idea: I went to bed because I was tired.", "✗ Went to the market. | Add a subject: I went to the market."),
                Sec("Run-ons", "A run-on joins two sentences with no full stop or joining word. Fix it with a full stop or and/but/so.",
                    "✗ I love Goa the beaches are beautiful. | I love Goa. The beaches are beautiful.", "I love Goa because the beaches are beautiful.")), """
            M|Which is a complete sentence?|I stayed at home because it was raining.|Because it was raining.|Stayed at home all day.|It has a subject, verb and complete idea.
            M|Which is correct?|The bus was late. I took a taxi.|The bus was late I took a taxi.|The bus was late, I took a taxi.|Two sentences need a full stop or joining word.
            M|Which is NOT a complete sentence?|Very hungry after the long walk.|We were very hungry after the long walk.|After the long walk, we were very hungry.|It has no subject or verb.
            X|Because the shop was closed.|We went home because the shop was closed.;I couldn't buy milk because the shop was closed.|Add a main clause.
            X|Went to the doctor yesterday.|I went to the doctor yesterday.|Add a subject.
            X|My brother lives in Dubai he works in a hotel.|My brother lives in Dubai. He works in a hotel.;My brother lives in Dubai, and he works in a hotel.;My brother lives in Dubai, where he works in a hotel.|Separate or join the two sentences.
            X|It was hot, we went swimming.|It was hot, so we went swimming.;It was hot. We went swimming.|Use so or a full stop.
            C|I was late. My alarm didn't ring.|I was late because my alarm didn't ring.;My alarm didn't ring, so I was late.|because/so join correctly.
            C|The film was long. It was interesting.|The film was long, but it was interesting.;The film was long but interesting.|but joins contrast.
            A|We stayed inside because it was very hot.
            T|Fix the fragment by adding a main clause.|When I arrived at the party.|When I arrived at the party, everyone was dancing.;When I arrived at the party, I saw my friends.|A when-clause needs a main clause.
            W|Write two complete sentences about yesterday, joined with 'because'.|I went to bed early because I was very tired after work.|10
            """),
        A2Step("too-also-either", "also, too, as well, either", "Adding similar ideas correctly", listOf("so-neither", "word-order"), WORD_ORDER,
            listOf(Sec("also, too, as well", "also goes before the main verb (after be). too and as well go at the end.", "I also like cricket.", "I like cricket too.", "She speaks Tamil as well."),
                Sec("either for negatives", "In negative sentences, use either at the end, not too.", "I don't like horror films either.", "✗ I don't eat meat too. | Negative: I don't eat meat either."),
                Sec("So do I / Neither do I", "Agree with positive: So do I. Agree with negative: Neither do I.", "I love dosa. — So do I.", "I can't swim. — Neither can I.")), """
            F|I don't like coffee, and my wife doesn't like it ___.|either|either in negatives.
            F|She plays the piano, and she ___ sings.|also|also before the main verb.
            F|I'm hungry. — So ___ I.|am|So + be + I.
            F|I didn't go to the party. — Neither ___ I.|did|Neither + did + I.
            M|Which sentence is correct?|I can't drive either.|I can't drive too.|I either can't drive.|either at the end of negatives.
            M|Which sentence is correct?|He is also a doctor.|He also is a doctor.|Also he a doctor.|also after be.
            M|'I love Hyderabad.' You agree. You say:|So do I.|Neither do I.|So am I.|Positive + present simple: So do I.
            X|I don't have a car too.|I don't have a car either.|either for negatives.
            X|She also is very kind.|She is also very kind.|also after be.
            X|I like tea. — So I do.|I like tea. — So do I.|So + auxiliary + subject.
            A|My sister also works in a bank.
            A|I don't eat fish either.
            T|Use 'too' at the end.|I also speak Hindi.|I speak Hindi too.|too at the end.
            W|Write two sentences about you and a friend using 'also' and 'either'.|My friend likes cricket, and I also like it. He doesn't eat spicy food, and I don't either.|16
            """),
        A2Step("avoid-repetition", "Avoiding repetition", "Use pronouns, one and ones to sound natural", listOf("pronouns", "one-ones"), STYLE,
            listOf(Sec("Pronouns", "Don't repeat a noun. Use he, she, it, they, him, her, them.", "My sister is a nurse. She works at night.", "✗ I bought a phone. The phone is great. | I bought a phone. It's great."),
                Sec("one and ones", "Use one (singular) and ones (plural) instead of repeating a countable noun.", "I don't like this shirt. Can I see the blue one?", "These shoes are too small. Do you have bigger ones?")), """
            F|I've lost my pen. Can I borrow ___?|yours|possessive pronoun.
            F|This bag is too small. I need a bigger ___.|one|one replaces 'bag'.
            F|These apples are old. Do you have fresh ___?|ones|ones = plural.
            F|My parents live in Pune. I visit ___ every month.|them|them = object pronoun.
            M|Which is more natural?|I met Ravi yesterday. He was in a hurry.|I met Ravi yesterday. Ravi was in a hurry.|I met Ravi yesterday. Ravi he was in a hurry.|Use a pronoun.
            M|Which is correct?|I like the red car, but my wife prefers the white one.|I like the red car, but my wife prefers the white ones.|I like the red car, but my wife prefers white.|one for a singular noun.
            X|I have a cat. The cat is very lazy.|I have a cat. It's very lazy.;I have a cat. It is very lazy.|Use 'it'.
            X|These shoes are expensive. Do you have cheaper one?|These shoes are expensive. Do you have cheaper ones?|ones for plural.
            X|My brother and me went to the cinema.|My brother and I went to the cinema.|Subject pronoun: I.
            A|I don't like this one. Can I see the black one?
            T|Replace the repeated noun.|My friend called. My friend wants to meet tomorrow.|My friend called. She wants to meet tomorrow.;My friend called. He wants to meet tomorrow.|Use he/she.
            T|Use 'one'.|This room is noisy. Can we have a quieter room?|This room is noisy. Can we have a quieter one?|one replaces room.
            W|Write two sentences about something you bought, using 'it' and 'one'.|I bought a new bag last week. It's black, but I wanted a brown one.|12
            """),
        A2Step("noun-phrases", "Longer noun phrases", "the woman with the red bag, a book about India", listOf("sentence-expansion"), SENTENCE_STRUCTURE,
            listOf(Sec("Adding detail after a noun", "Add a prepositional phrase after a noun to describe it: with, in, on, about, from, near.",
                "the man in the blue shirt", "a book about Indian history", "the house near the river"),
                Sec("Making sentences richer", "Longer noun phrases help you describe without many short sentences.",
                    "A man was there. He had a big bag. → A man with a big bag was there.", "The café near my office makes excellent coffee.")), """
            F|The girl ___ long hair is my sister.|with|with + feature.
            F|I'm reading a book ___ the history of Hyderabad.|about;on|about = topic.
            F|The shop ___ the corner sells fresh bread.|on;at|on/at the corner.
            F|She's a teacher ___ Kerala.|from|from + place of origin.
            M|Which sentence is correct?|The man in the black jacket is my boss.|The man with in the black jacket is my boss.|The man black jacket is my boss.|in + clothes.
            M|Which is the best description?|a film about a young farmer|a film of young farmer about|a young farmer film about|noun + about + topic.
            C|A woman called. She was from the bank.|A woman from the bank called.|from + organisation.
            C|I bought a house. It has a big garden.|I bought a house with a big garden.|with + feature.
            C|The restaurant is near my office. It's very cheap.|The restaurant near my office is very cheap.|near + place after the noun.
            X|The boy with glasses he is my cousin.|The boy with glasses is my cousin.|Don't repeat 'he'.
            A|The woman with the red umbrella is my teacher.
            A|I watched a documentary about elephants in Kerala.
            T|Make one sentence with 'with'.|I want a room. It should have a sea view.|I want a room with a sea view.|with + feature.
            W|Describe two people in a room using 'with' or 'in'.|The man in the grey suit is reading a newspaper. The woman with short hair is talking on the phone.|16
            """),
        A2Step("polite-sentences", "Polite sentences", "would like, could, would you mind, I was wondering", listOf("can-could-requests", "would-like-offers"), STYLE,
            listOf(Sec("Softer requests", "Direct imperatives can sound rude. Use Could you...?, Would you...?, Would you mind + -ing?",
                "Give me the file. → Could you give me the file, please?", "Close the window. → Would you mind closing the window?"),
                Sec("Polite wishes and offers", "I'd like is politer than I want. Offers: Would you like...? Shall I...?",
                    "I'd like a coffee, please.", "Would you like some tea?", "Shall I help you with that?")), """
            F|___ you mind opening the door?|Would|Would you mind + -ing?
            F|I'd ___ a table for two, please.|like|I'd like.
            F|___ you like some water?|Would|Offer: Would you like...?
            F|___ I carry your bag?|Shall|Offer: Shall I...?
            M|Which is the most polite?|Could you send me the report, please?|Send me the report.|You will send me the report.|Could you...please?
            M|Which is correct?|Would you mind waiting a moment?|Would you mind to wait a moment?|Would you mind wait a moment?|Would you mind + -ing.
            T|Make it polite with 'Could you'.|Repeat that.|Could you repeat that, please?;Could you repeat that?|Could you + verb.
            T|Make it polite with 'Would you mind'.|Turn off the TV.|Would you mind turning off the TV?|Would you mind + -ing.
            T|Make it polite with 'I'd like'.|I want the bill.|I'd like the bill, please.;I would like the bill, please.;I'd like the bill.|I'd like.
            X|Would you mind to help me?|Would you mind helping me?|-ing after mind.
            X|I want that you call me later.|I'd like you to call me later.;Could you call me later?;I want you to call me later.|want/would like + person + to.
            A|Would you mind closing the window?
            A|Could you tell me where the station is?
            W|Write two polite requests: one to a colleague and one in a shop.|Could you check this email for me, please? Excuse me, I'd like to try this shirt in a medium.|16
            """),
    )
}
