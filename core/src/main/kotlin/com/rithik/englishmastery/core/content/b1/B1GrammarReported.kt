package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section G (syllabus 48–52): reported speech. */
internal object B1GrammarReported {

    private val statements = rule("b1-reported-statements", "Reported statements: tense changes", B1, REPORTED_SPEECH,
        "When you report what someone said earlier, the verb usually moves one step back into the past.",
        """
        present simple → past simple: "I like tea." → She said (that) she liked tea.
        present continuous → past continuous: "I'm working." → He said he was working.
        will → would: "I'll call you." → She said she would call me.
        can → could: "I can swim." → He said he could swim.
        past simple / present perfect → past perfect: "I lost my key." / "I've lost my key." → He said he had lost his key.
        Pronouns change too: "I love my job." → Ravi said he loved his job.
        'that' is optional: She said (that) she was tired.
        """,
        listOf("She said she was tired.", "He said that he would help us.", "They said they had finished the work.", "Amma said she couldn't come."),
        listOf("She said she is tired yesterday." to "Reported later → She said she was tired.",
            "He said that he will call me." to "will → would: he would call me.",
            "Ravi said I am busy." to "Change the pronoun: Ravi said he was busy."),
        "Telling someone what another person said: messages, meetings, phone calls, gossip.",
        "Move the verb one step back. Change the pronouns.")

    private val sayTell = rule("b1-say-tell", "say or tell?", B1, REPORTED_SPEECH,
        "Both report speech, but tell needs a person after it, and say doesn't.",
        """
        tell + person: She told me (that) she was leaving. He told us a story.
        say + (that): She said (that) she was leaving. (not: she said me)
        say something to someone: He said goodbye to everyone.
        Fixed phrases with tell: tell the truth, tell a lie, tell a story, tell a joke, tell the time.
        Fixed phrases with say: say sorry, say hello, say goodbye, say yes / no, say something / nothing.
        """,
        listOf("She told me she was busy.", "He said he was busy.", "Tell the truth!", "They said goodbye and left."),
        listOf("She said me that she was busy." to "say doesn't take a person: She told me / She said that...",
            "He told that he was tired." to "tell needs a person: He told me that he was tired / He said that he was tired.",
            "Don't say lies." to "Fixed phrase: Don't tell lies."),
        "Reporting conversations and messages.",
        "tell + PERSON. say + (that). Learn the fixed phrases.")

    private val timePlace = rule("b1-reported-time-place", "Changing time and place words", B1, REPORTED_SPEECH,
        "When you report speech later, words for time and place often change too, because the time and place are different now.",
        """
        today → that day; tonight → that night; tomorrow → the next day / the following day
        yesterday → the day before / the previous day; next week → the following week; last week → the week before
        now → then; here → there; this → that; ago → before
        "I'll see you tomorrow." (said on Monday, reported on Friday) → He said he would see me the next day.
        If you report on the same day in the same place, you don't need to change them.
        """,
        listOf("She said she would call me the next day.", "He said he had seen the film the day before.", "They said they were leaving that night.", "She said she was happy there."),
        listOf("Last month, she said she would visit me tomorrow." to "Reported later → the next day.",
            "He said he had arrived yesterday. (Reported a week later.)" to "→ the day before / the previous day.",
            "Two years ago, he said he lived here." to "Different place → he said he lived there."),
        "Reporting older conversations, writing stories, reporting news.",
        "Reported later? Change the time words: tomorrow → the next day, yesterday → the day before.")

    private val questions = rule("b1-reported-questions", "Reported questions", B1, REPORTED_SPEECH,
        "In reported questions, the word order is like a statement (subject + verb), and there is no question mark.",
        """
        Wh- questions: "Where do you live?" → She asked me where I lived. (not: where did I live)
        Yes / no questions → if / whether: "Are you hungry?" → He asked if I was hungry.
        No do / does / did: "What time does the shop open?" → She asked what time the shop opened.
        The tenses move back, like in reported statements.
        Use ask / want to know / wonder: He wanted to know why I was late.
        """,
        listOf("She asked me where I worked.", "He asked if I was ready.", "They wanted to know what time the train left.", "My boss asked whether I could stay late."),
        listOf("She asked me where did I live." to "Statement word order, no did: She asked me where I lived.",
            "He asked me was I hungry." to "Yes / no question → if: He asked me if I was hungry.",
            "They asked what time does the film start." to "→ They asked what time the film started."),
        "Reporting interviews, conversations with officials, customer questions.",
        "asked + question word / if + subject + verb (no do, no question mark).")

    private val requests = rule("b1-reported-requests", "Reported requests and orders: ask / tell someone to", B1, REPORTED_SPEECH,
        "To report requests and orders, use ask / tell + person + to + base verb.",
        """
        Request: "Please wait here." → She asked me to wait there.
        Order / instruction: "Close the door!" → He told me to close the door.
        Negative: "Don't be late." → She told us not to be late. (not + to)
        Other verbs with the same pattern: remind, advise, warn, invite: The doctor advised me to rest.
        """,
        listOf("She asked me to wait outside.", "The teacher told us to open our books.", "My mother told me not to forget my umbrella.", "He asked them not to make a noise."),
        listOf("She told me close the window." to "tell + person + TO + verb: told me to close.",
            "He asked to me to help him." to "ask + person (no to before the person): He asked me to help him.",
            "She told me don't be late." to "Negative → told me not to be late."),
        "Reporting instructions from bosses, teachers, doctors and parents.",
        "ask / tell + person + (not) to + base verb.")

    val rules = listOf(statements, sayTell, timePlace, questions, requests)

    val topics = listOf(
        B1Topic("gr-b1-reported-statements", 48, statements, "\"I'm tired.\" → She said she was tired.", """
            F|"I'm tired." → She said she ___ tired.|was|is → was.
            F|"I like coffee." → He said he ___ coffee.|liked|present → past.
            F|"I'll call you." → She said she ___ call me.|would|will → would.
            F|"I can swim." → He said he ___ swim.|could|can → could.
            F|"I'm working from home." → Priya said she ___ working from home.|was|am → was.
            F|"I've lost my keys." → He said he ___ lost his keys.|had|have lost → had lost.
            F|"We missed the bus." → They said they ___ missed the bus.|had|past → past perfect.
            F|"I don't feel well." → She said she ___ feel well.|didn't;did not|don't → didn't.
            F|"I'm going to buy a car." → He said he ___ going to buy a car.|was|am going to → was going to.
            F|"My brother lives in Pune." → She said her brother ___ in Pune.|lived|lives → lived.
            X|She said she is tired yesterday.|She said she was tired yesterday.|Reported later → was.
            X|He said that he will call me.|He said that he would call me.;He said he would call me.|will → would.
            X|Ravi said I am busy.|Ravi said he was busy.;Ravi said that he was busy.|Change the pronoun and tense.
            X|They said they have finished the project.|They said they had finished the project.;They said that they had finished the project.|have → had.
            X|She said she can't come to the party.|She said she couldn't come to the party.;She said that she couldn't come to the party.|can't → couldn't.
            X|He said he is going to resign.|He said he was going to resign.;He said that he was going to resign.|is going to → was going to.
            M|"I'm hungry," said Arun. Choose the reported sentence.|Arun said he was hungry.|Arun said I was hungry.|Arun said he is hungry yesterday.|is → was; I → he.
            M|"We'll be late." Choose the reported sentence.|They said they would be late.|They said they will be late yesterday.|They said we would be late.|will → would; we → they.
            M|"I saw the film." Choose the reported sentence.|She said she had seen the film.|She said she has seen the film.|She said she sees the film.|past → past perfect.
            M|"I can't find my phone." Choose the reported sentence.|He said he couldn't find his phone.|He said he can't find my phone.|He said I couldn't find his phone.|can't → couldn't.
            M|Choose the correct sentence.|She said that she was leaving.|She said that she is leaving last week.|She said that I was leaving.|Tense back, pronoun change.
            A|She said she was very busy.
            A|He said he would be home by nine.
            A|They said they had already eaten.
            A|My friend said she couldn't come.
            T|Report it. Start with 'She said'.|"I live in Kolkata."|She said she lived in Kolkata.;She said that she lived in Kolkata.|lives → lived.
            T|Report it. Start with 'He said'.|"I'm reading a good book."|He said he was reading a good book.;He said that he was reading a good book.|am reading → was reading.
            T|Report it. Start with 'They said'.|"We'll help you."|They said they would help me.;They said that they would help me.;They said they would help us.|will → would.
            T|Report it. Start with 'She said'.|"I've never been to Delhi."|She said she had never been to Delhi.;She said that she had never been to Delhi.|have been → had been.
            T|Report it. Start with 'He said'.|"I didn't take your pen."|He said he hadn't taken my pen.;He said that he hadn't taken my pen.;He said he didn't take my pen.|didn't take → hadn't taken.
            C|My sister: "I'm getting married in May."|My sister said she was getting married in May.;My sister said that she was getting married in May.|am getting → was getting.
            C|The manager: "The meeting will start at ten."|The manager said the meeting would start at ten.;The manager said that the meeting would start at ten.|will → would.
            C|Kiran: "I can't drive."|Kiran said he couldn't drive.;Kiran said she couldn't drive.;Kiran said that he couldn't drive.|can't → couldn't.
            O|Put the message in order.|I spoke to Raju this morning.;He said he was feeling much better.;He said he would come back to work on Monday.;He also said he had missed us!|Context, then three reported statements.
            W|Report three things a friend told you recently.|My friend said she was moving to Hyderabad. She said she had found a new job. She said she would visit me in June.|18
            W|Report what your boss or teacher said at your last meeting or class.|My manager said the project was going well. She said we would have a team lunch on Friday.|14
            F|"I don't know the answer." → He said he ___ know the answer.|didn't;did not|don't → didn't.
            X|My father said he has seen my report card.|My father said he had seen my report card.;My father said that he had seen my report card.|has seen → had seen.
            M|"I'm going to study medicine." Choose the reported sentence.|She said she was going to study medicine.|She said she is going to study medicine last year.|She said I was going to study medicine.|am → was.
            A|The doctor said I needed more rest.
            """),
        B1Topic("gr-b1-say-tell", 49, sayTell, "She told me... / She said (that)...", """
            F|She ___ me that she was leaving.|told|tell + person.
            F|He ___ (say) that he was tired.|said|say + that.
            F|Can you ___ me the time, please?|tell|tell the time.
            F|Don't ___ lies!|tell|tell a lie.
            F|They ___ goodbye and left.|said|say goodbye.
            F|My grandfather ___ us a funny story.|told|tell a story.
            F|What did the doctor ___ to you?|say|say something to someone.
            F|She ___ sorry for being late.|said|say sorry.
            F|I ___ him to wait outside.|told|tell + person + to.
            F|He didn't ___ anything about the accident.|say|say + something / anything.
            X|She said me that she was busy.|She told me that she was busy.;She told me she was busy.;She said that she was busy.|say doesn't take a person.
            X|He told that he was tired.|He told me that he was tired.;He said that he was tired.;He said he was tired.|tell needs a person.
            X|Don't say lies.|Don't tell lies.|tell lies.
            X|She told to me the news.|She told me the news.|tell + person (no to).
            X|Can you say me where the station is?|Can you tell me where the station is?|tell + person.
            X|He told hello to everyone.|He said hello to everyone.|say hello.
            M|Choose the correct sentence.|She told us a joke.|She said us a joke.|She told to us a joke.|tell + person + a joke.
            M|Choose the correct sentence.|He said that he was sorry.|He told that he was sorry.|He said me that he was sorry.|say + that.
            M|Choose the correct sentence.|Please tell the truth.|Please say the truth.|Please tell to the truth.|tell the truth.
            M|Choose the correct sentence.|What did she say to you?|What did she say you?|What did she tell to you?|say + to + person.
            M|Choose the correct sentence.|I told her that I was busy.|I said her that I was busy.|I told to her that I was busy.|tell + person.
            A|She told me the good news.
            A|He said he would be late.
            A|Tell me what happened.
            A|They said nothing about the price.
            T|Use 'told'.|She said to me that she was hungry.|She told me that she was hungry.;She told me she was hungry.|tell + person.
            T|Use 'said'.|He told us that the shop was closed.|He said that the shop was closed.;He said the shop was closed.|say + that.
            T|Use 'tell'.|Can you say the story again?|Can you tell the story again?|tell a story.
            T|Use 'say'.|She told goodbye to her friends.|She said goodbye to her friends.|say goodbye.
            T|Report it with 'told me'.|Anil: "I'm leaving early."|Anil told me he was leaving early.;Anil told me that he was leaving early.|told + me + statement.
            C|My boss spoke to me. She was pleased with my work.|My boss told me she was pleased with my work.;My boss said she was pleased with my work.;My boss told me that she was pleased with my work.|told me / said.
            C|My neighbour spoke. "Sorry about the noise."|My neighbour said sorry about the noise.;My neighbour said he was sorry about the noise.;My neighbour said she was sorry about the noise.|say sorry.
            C|My grandmother spoke to us. She told a story about her village.|My grandmother told us a story about her village.|tell + person + a story.
            O|Put the message in order.|Guess what? I met Meera today.;She told me she had a new job.;She said she was very happy.;She told me to say hello to you!|Opener, told, said, told + to.
            W|Write three sentences reporting a conversation with your family. Use said, told and told + to.|My mother said she was proud of me. My father told me a funny story. My sister told me to call her.|18
            W|Write two sentences with fixed phrases: one with 'tell' and one with 'say'.|My little brother never tells lies. We always say thank you to the bus driver.|12
            F|Did he ___ you why he was late?|tell|tell + person.
            X|She said to me a secret.|She told me a secret.|tell + person + a secret.
            M|Choose the correct sentence.|Nobody told me about the meeting.|Nobody said me about the meeting.|Nobody told to me about the meeting.|tell + person.
            A|Who told you that?
            """),
        B1Topic("gr-b1-reported-time-place", 50, timePlace, "tomorrow → the next day; here → there", """
            F|"I'll see you tomorrow." (reported a week later) → He said he would see me ___ next day.|the|tomorrow → the next day.
            F|"I saw her yesterday." → She said she had seen her the day ___.|before|yesterday → the day before.
            F|"We're leaving tonight." → They said they were leaving ___ night.|that|tonight → that night.
            F|"I'm happy here." → She said she was happy ___.|there|here → there.
            F|"I'm busy now." → He said he was busy ___.|then|now → then.
            F|"I bought this bag last week." → She said she had bought ___ bag the week before.|that|this → that.
            F|"The exam is next week." → He said the exam was the ___ week.|following;next|next week → the following week.
            F|"I met him two years ago." → She said she had met him two years ___.|before;earlier|ago → before.
            F|"I'm meeting Ravi today." → She said she was meeting Ravi that ___.|day|today → that day.
            F|"I called you yesterday." → He said he had called me the ___ day.|previous|yesterday → the previous day.
            X|Last month she said she would visit me tomorrow.|Last month she said she would visit me the next day.;Last month she said she would visit me the following day.|tomorrow → the next day.
            X|A week ago he told me he had arrived yesterday.|A week ago he told me he had arrived the day before.;A week ago he told me he had arrived the previous day.|yesterday → the day before.
            X|When I met him in Goa, he said he loved living here.|When I met him in Goa, he said he loved living there.|here → there.
            X|She said she was busy now.|She said she was busy then.;She said she was busy at that time.|now → then.
            X|Last year he said he would start a new job next month.|Last year he said he would start a new job the following month.;Last year he said he would start a new job the next month.|next month → the following month.
            X|She said she had finished it two days ago.|She said she had finished it two days before.;She said she had finished it two days earlier.|ago → before.
            M|"I'll do it tomorrow," he said on Monday. On Friday, you report it:|He said he would do it the next day.|He said he would do it tomorrow.|He said he will do it the next day.|will → would; tomorrow → the next day.
            M|"I was ill yesterday." Reported later:|She said she had been ill the day before.|She said she was ill yesterday tomorrow.|She said she has been ill the day before.|yesterday → the day before.
            M|"I like this place." Reported later, somewhere else:|He said he liked that place.|He said he liked this place here.|He said he likes this place.|this → that.
            M|Which change is correct?|tonight → that night|tonight → tomorrow night|tonight → the night after|tonight → that night.
            M|Which change is correct?|next week → the following week|next week → the week before|next week → last week|next week → the following week.
            A|She said she would call me the next day.
            A|He said he had been there the week before.
            A|They said they were tired that night.
            A|She said she couldn't come then.
            T|Report it a week later. Start with 'She said'.|"I'll finish it tomorrow."|She said she would finish it the next day.;She said she would finish it the following day.;She said that she would finish it the next day.|will → would; tomorrow → the next day.
            T|Report it later. Start with 'He said'.|"I saw the film yesterday."|He said he had seen the film the day before.;He said he had seen the film the previous day.;He said that he had seen the film the day before.|past → past perfect; yesterday → the day before.
            T|Report it later. Start with 'They said'.|"We're staying here tonight."|They said they were staying there that night.;They said that they were staying there that night.|here → there; tonight → that night.
            T|Report it later. Start with 'She said'.|"I'm starting a course next month."|She said she was starting a course the following month.;She said she was starting a course the next month.;She said that she was starting a course the following month.|next month → the following month.
            T|Report it later. Start with 'He said'.|"I moved to Delhi three years ago."|He said he had moved to Delhi three years before.;He said he had moved to Delhi three years earlier.;He said that he had moved to Delhi three years before.|ago → before.
            C|Last year Anu said: "I'll visit you next summer."|Last year Anu said she would visit me the following summer.;Last year Anu said she would visit me the next summer.|next → the following.
            C|In March my friend said: "I'm going to Bali tomorrow."|In March my friend said he was going to Bali the next day.;In March my friend said she was going to Bali the next day.;In March my friend said she was going to Bali the following day.|tomorrow → the next day.
            C|A month ago the shopkeeper said: "Come back next week."|A month ago the shopkeeper told me to come back the following week.;A month ago the shopkeeper told me to come back the next week.|next week → the following week.
            O|Put the story in order.|Last Monday, my cousin called me.;She said she was in Mumbai that day.;She said she would fly to Delhi the next day.;She said she would call me again the following week.|Context, that day, the next day, the following week.
            W|Report something a friend said to you last month, changing the time words.|Last month my friend said he would visit me the following week. He said he had bought his ticket the day before.|18
            W|Report two things someone said on a trip, changing 'here' and 'now'.|The guide said the temple there was very old. She said the doors were closed then.|12
            F|"I'm not feeling well today." → She said she wasn't feeling well ___ day.|that|today → that day.
            X|He said me that he would come the next day.|He told me that he would come the next day.;He said that he would come the next day.|tell + person / say + that.
            M|"Meet me here at six." Reported later:|She told me to meet her there at six.|She told me to meet her here at six tomorrow.|She said me to meet her there.|here → there.
            A|He said he had arrived the previous evening.
            """),
        B1Topic("gr-b1-reported-questions", 51, questions, "She asked me where I lived. He asked if I was ready.", """
            F|"Where do you live?" → She asked me where I ___.|lived|Statement order, past.
            F|"Are you hungry?" → He asked ___ I was hungry.|if;whether|Yes / no → if / whether.
            F|"What time does the shop open?" → She asked what time the shop ___.|opened|No does; past.
            F|"Can you help me?" → He asked if I ___ help him.|could|can → could.
            F|"Why are you late?" → My boss asked why I ___ late.|was|are → was.
            F|"Have you finished?" → She asked if I ___ finished.|had|have → had.
            F|"Where did you buy it?" → He asked where I ___ bought it.|had|did buy → had bought.
            F|"Will you come?" → They asked if I ___ come.|would|will → would.
            F|"How old is your son?" → She asked how old my son ___.|was|is → was.
            F|"Do you like spicy food?" → He wanted to know ___ I liked spicy food.|if;whether|if / whether.
            X|She asked me where did I live.|She asked me where I lived.|Statement order, no did.
            X|He asked me was I hungry.|He asked me if I was hungry.;He asked me whether I was hungry.|Yes / no → if.
            X|They asked what time does the film start.|They asked what time the film started.|No does; past.
            X|She asked me what was my name.|She asked me what my name was.|Statement order: my name was.
            X|He asked if could I drive.|He asked if I could drive.|Statement order: I could.
            X|My mother asked where I am going?|My mother asked where I was going.|Past; no question mark.
            M|"Where are you from?" Choose the reported question.|She asked me where I was from.|She asked me where was I from.|She asked me where am I from?|Statement order.
            M|"Do you speak Hindi?" Choose the reported question.|He asked if I spoke Hindi.|He asked do I speak Hindi.|He asked if did I speak Hindi.|if + statement order.
            M|"When will the results come?" Choose the reported question.|They asked when the results would come.|They asked when would the results come.|They asked when will the results come?|would + statement order.
            M|Choose the correct sentence.|I asked her why she was crying.|I asked her why was she crying.|I asked her why she is crying?|Statement order.
            M|Choose the correct sentence.|She wanted to know if the hotel had a pool.|She wanted to know does the hotel have a pool.|She wanted to know if had the hotel a pool.|if + statement order.
            A|She asked me where I worked.
            A|He asked if I was ready.
            A|They wanted to know what time we would arrive.
            A|I asked him why he was upset.
            T|Report the question. Start with 'She asked me'.|"What are you doing?"|She asked me what I was doing.|Statement order + past.
            T|Report the question. Start with 'He asked'.|"Is the bank open?"|He asked if the bank was open.;He asked whether the bank was open.|if + statement order.
            T|Report the question. Start with 'They asked me'.|"How long have you worked here?"|They asked me how long I had worked there.;They asked me how long I had worked here.|have worked → had worked.
            T|Report the question. Start with 'The officer asked'.|"Where are you going?"|The officer asked where I was going.;The officer asked me where I was going.|Statement order.
            T|Report the question. Start with 'My friend asked'.|"Did you enjoy the film?"|My friend asked if I had enjoyed the film.;My friend asked whether I had enjoyed the film.;My friend asked if I enjoyed the film.|if + had enjoyed.
            C|The interviewer: "Why do you want this job?"|The interviewer asked why I wanted the job.;The interviewer asked me why I wanted the job.;The interviewer asked why I wanted that job.|why + statement order.
            C|My neighbour: "Are you moving house?"|My neighbour asked if I was moving house.;My neighbour asked whether I was moving house.;My neighbour asked me if I was moving house.|if + statement order.
            C|The customer: "How much does this phone cost?"|The customer asked how much the phone cost.;The customer asked how much that phone cost.|No does; past.
            O|Put the report of the interview in order.|The interview was quite easy.;First they asked me where I had studied.;Then they asked if I could work at weekends.;Finally they asked when I could start.|Opening, three reported questions.
            W|Report three questions someone asked you in an interview or at a shop.|The interviewer asked me why I wanted the job. She asked if I had any experience. She asked when I could start.|18
            W|Report two questions your parents asked when you came home late.|My mother asked where I had been. My father asked why I hadn't called.|12
            F|"Which bus goes to the airport?" → I asked which bus ___ to the airport.|went|Past, statement order.
            X|The teacher asked us did we understand.|The teacher asked us if we understood.;The teacher asked us whether we understood.|if + statement order.
            M|"Where's the station?" Choose the reported question.|A tourist asked me where the station was.|A tourist asked me where was the station.|A tourist asked me where is the station?|Statement order.
            A|The doctor asked how I was feeling.
            """),
        B1Topic("gr-b1-reported-requests", 52, requests, "She asked me to wait. He told us not to be late.", """
            F|"Please wait here." → She asked me ___ wait there.|to|ask + person + to.
            F|"Close the door!" → He told me to ___ the door.|close|to + base verb.
            F|"Don't be late." → She told us ___ to be late.|not|not + to.
            F|"Can you help me?" → He asked me ___ help him.|to|ask + person + to.
            F|"Please don't tell anyone." → She asked me not ___ tell anyone.|to|not to.
            F|"Sit down, please." → The teacher ___ us to sit down.|told;asked|tell / ask + person + to.
            F|"You should rest." → The doctor advised me ___ rest.|to|advise + person + to.
            F|"Don't touch the wire!" → He warned us not to ___ the wire.|touch|not to + verb.
            F|"Remember to buy milk." → My wife reminded me ___ buy milk.|to|remind + person + to.
            F|"Please call me back." → She asked me to ___ her back.|call|to + base verb.
            X|She told me close the window.|She told me to close the window.|told + person + to.
            X|He asked to me to help him.|He asked me to help him.|ask + person (no to before person).
            X|She told me don't be late.|She told me not to be late.|Negative → not to.
            X|The teacher told us to not talk.|The teacher told us not to talk.|not to (before to).
            X|He asked me that I wait outside.|He asked me to wait outside.|ask + person + to.
            X|My mother told me to cleaning my room.|My mother told me to clean my room.|to + base verb.
            M|"Turn off your phones." Choose the report.|The pilot told us to turn off our phones.|The pilot told us turn off our phones.|The pilot said us to turn off our phones.|tell + person + to.
            M|"Don't park here." Choose the report.|The guard told me not to park there.|The guard told me don't park there.|The guard told me to not parking there.|not to + verb.
            M|"Could you lend me 100 rupees?" Choose the report.|My friend asked me to lend him 100 rupees.|My friend asked me lend him 100 rupees.|My friend asked to me to lend him 100 rupees.|ask + person + to.
            M|Choose the correct sentence.|She reminded me to send the email.|She reminded me sending the email.|She reminded to me to send the email.|remind + person + to.
            M|Choose the correct sentence.|He told them not to worry.|He told them to not worry.|He told them don't worry.|not to.
            A|She asked me to wait outside.
            A|The manager told us to finish by five.
            A|My father told me not to drive fast.
            A|The doctor advised him to stop smoking.
            T|Report it. Start with 'She asked me'.|"Please open the window."|She asked me to open the window.|ask + person + to.
            T|Report it. Start with 'He told us'.|"Don't make a noise."|He told us not to make a noise.|not to.
            T|Report it. Start with 'The teacher told the students'.|"Hand in your homework."|The teacher told the students to hand in their homework.|tell + person + to.
            T|Report it. Start with 'My friend asked me'.|"Can you pick me up at eight?"|My friend asked me to pick him up at eight.;My friend asked me to pick her up at eight.|ask + person + to.
            T|Report it. Start with 'The doctor advised me'.|"Drink more water."|The doctor advised me to drink more water.|advise + person + to.
            C|My boss: "Send me the report today."|My boss told me to send her the report that day.;My boss told me to send him the report that day.;My boss asked me to send him the report that day.;My boss told me to send her the report today.|tell + person + to.
            C|The guide: "Don't take photos inside."|The guide told us not to take photos inside.|not to.
            C|My neighbour: "Please water my plants while I'm away."|My neighbour asked me to water her plants while she was away.;My neighbour asked me to water his plants while he was away.|ask + person + to.
            O|Put the message in order.|The doctor saw me this morning.;She told me to stay in bed for two days.;She asked me to come back on Friday.;And she told me not to go to work!|Context, then three reported instructions.
            W|Report three instructions you got from a teacher, boss or parent.|My teacher told us to read chapter five. She asked me to help a new student. She told us not to use our phones.|18
            W|Report one request and one warning that someone gave you recently.|My sister asked me to buy her a cake. My father warned me not to drive in the rain.|12
            F|"Please don't shout." → She asked him ___ to shout.|not|not to.
            X|The officer told me show my licence.|The officer told me to show my licence.;The officer told me to show my license.|told + person + to.
            M|Choose the correct sentence.|They invited us to stay for dinner.|They invited us stay for dinner.|They invited to us to stay for dinner.|invite + person + to.
            A|He reminded me to lock the door.
            """),
    )
}
