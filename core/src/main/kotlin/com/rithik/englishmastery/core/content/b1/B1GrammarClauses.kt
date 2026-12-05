package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B1 grammar, section H (syllabus 53–58): relative clauses, indirect questions, question tags and each other. */
internal object B1GrammarClauses {

    private val whereWhose = rule("b1-relative-where-whose-when", "Relative clauses: where, whose, when", B1, CLAUSES,
        "Use where for places, whose for possession, and when for times in relative clauses.",
        """
        where = in / at which (a place): This is the café where we first met.
        whose = his / her / their (possession): I have a friend whose father is a pilot.
        when = a time: I remember the day when I got my first job.
        Don't add an extra pronoun: the town where I grew up (not: where I grew up there). the man whose car was stolen (not: whose his car).
        """,
        listOf("That's the hospital where I was born.", "She's the girl whose brother plays for India.", "Do you remember the year when we moved here?", "I know a shop where you can get cheap books."),
        listOf("This is the house which I grew up." to "A place → where: the house where I grew up.",
            "I met a man who his son is a doctor." to "Possession → whose: a man whose son is a doctor.",
            "That's the school where I studied there." to "Don't repeat 'there': where I studied."),
        "Describing places, people and important moments in your life.",
        "Place → where. Possession → whose. Time → when.")

    private val leavingOut = rule("b1-relative-omit", "Leaving out who / which / that", B1, CLAUSES,
        "You can leave out who / which / that when it is the OBJECT of the relative clause (when another subject follows it).",
        """
        Object → you can leave it out: The film (that) we watched was boring. The man (who) I met was friendly.
        Subject → you must keep it: The man who lives next door is a doctor. (not: The man lives next door is a doctor.)
        Test: if the next word is a noun or pronoun (we, I, my friend), you can leave it out. If the next word is a verb, keep it.
        """,
        listOf("The book I'm reading is very good.", "Is this the phone you bought last week?", "The people we met were very kind.", "The woman who called you is my aunt."),
        listOf("The man lives next door is a doctor." to "Subject → keep who: The man who lives next door...",
            "The food that we ate it was delicious." to "Don't repeat it: The food (that) we ate was delicious.",
            "The bus goes to Ooty leaves at six." to "Subject → keep it: The bus which / that goes to Ooty..."),
        "Natural speech: The place we stayed was lovely. The guy I work with is funny.",
        "Followed by a subject (I, we, my friend)? You can drop who / which / that.")

    private val nonDefining = rule("b1-non-defining", "Non-defining relative clauses (with commas)", B1, CLAUSES,
        "A non-defining clause adds extra information about something already clear. It goes between commas.",
        """
        My brother, who lives in Dubai, is coming home. (I have one brother; 'who lives in Dubai' is extra.)
        The Taj Mahal, which is in Agra, gets millions of visitors.
        Use who (people) or which (things) — never 'that' in non-defining clauses.
        You can't leave out who / which here.
        Compare: My brother who lives in Dubai... (no commas = I have more than one brother; this tells you which one.)
        'which' can also refer to a whole idea: He passed his exam, which surprised everyone.
        """,
        listOf("Kochi, which is in Kerala, has a beautiful harbour.", "My mother, who is a teacher, loves reading.", "Our car, which is ten years old, still runs well.", "He forgot my birthday, which made me sad."),
        listOf("My father, that is a doctor, works very hard." to "Not 'that' with commas: My father, who is a doctor, ...",
            "Mumbai which is a huge city is very expensive." to "Extra information → commas: Mumbai, which is a huge city, is...",
            "My sister, she lives in Pune, is a nurse." to "Use who: My sister, who lives in Pune, is a nurse."),
        "Writing about people and places, adding facts in essays and emails.",
        "Extra information → commas + who / which (never that).")

    private val indirect = rule("b1-indirect-questions", "Indirect questions: Can you tell me where...?", B1, QUESTIONS_NEGATIVES,
        "To ask politely, start with a phrase like 'Can you tell me...?' or 'Do you know...?' and then use statement word order.",
        """
        Direct: Where is the station? → Indirect: Can you tell me where the station is?
        Direct: What time does the bank open? → Do you know what time the bank opens? (no does)
        Yes / no questions → if / whether: Is the museum open? → Do you know if the museum is open?
        Other openers: Could you tell me...? I'd like to know... I wonder... I'm not sure...
        After 'I wonder / I'd like to know', end with a full stop, not a question mark.
        """,
        listOf("Can you tell me where the toilets are?", "Do you know what time the film starts?", "Could you tell me if this bus goes to the airport?", "I wonder why he hasn't called."),
        listOf("Can you tell me where is the bank?" to "Statement order: where the bank is.",
            "Do you know what time does the shop close?" to "No does: what time the shop closes.",
            "Could you tell me is this seat free?" to "Yes / no → if: if this seat is free."),
        "Asking strangers, officials and colleagues for information politely.",
        "Polite opener + question word / if + SUBJECT + VERB.")

    private val tags = rule("b1-question-tags", "Question tags", B1, QUESTIONS_NEGATIVES,
        "A question tag is a short question at the end of a sentence. We use it to check information or to ask someone to agree.",
        """
        Positive sentence → negative tag: It's hot, isn't it? You live in Pune, don't you?
        Negative sentence → positive tag: You aren't busy, are you? She didn't call, did she?
        Use the same auxiliary (be, do, have, can, will...): They've finished, haven't they? He can swim, can't he? You'll come, won't you?
        No auxiliary in the sentence? Use do / does / did: She works here, doesn't she?
        Special: I'm late, aren't I? Let's go, shall we?
        """,
        listOf("It's a lovely day, isn't it?", "You don't eat meat, do you?", "He's been to Shimla, hasn't he?", "Let's start, shall we?"),
        listOf("You live near here, isn't it?" to "Present simple → don't: You live near here, don't you?",
            "She can't drive, can't she?" to "Negative sentence → positive tag: can she?",
            "They went home, didn't it?" to "Same subject: didn't they?"),
        "Small talk, checking facts, keeping a conversation friendly.",
        "Positive → negative tag. Negative → positive tag. Same auxiliary, same subject (as a pronoun).")

    private val eachOther = rule("b1-each-other", "each other or -selves?", B1, PRONOUNS,
        "each other is for two-way actions between two or more people. -selves is when people do something to themselves.",
        """
        each other: Ravi and Meena love each other. (Ravi loves Meena and Meena loves Ravi.)
        themselves: Ravi and Meena looked at themselves in the mirror. (Each one looked at his / her own reflection.)
        one another means the same as each other, and is a little more formal.
        Possessive: each other's: We borrow each other's clothes.
        """,
        listOf("We've known each other since school.", "The two teams respected each other.", "The children hurt themselves playing.", "They often borrow each other's books."),
        listOf("We help ourselves with homework every day." to "Two-way action → We help each other.",
            "They talked to each others for hours." to "No -s: each other.",
            "My sisters and I phone ourselves every Sunday." to "We phone each other."),
        "Talking about friendships, families, teams and relationships.",
        "A ↔ B → each other. A → A, B → B → themselves / ourselves.")

    val rules = listOf(whereWhose, leavingOut, nonDefining, indirect, tags, eachOther)

    val topics = listOf(
        B1Topic("gr-b1-relative-where-whose-when", 53, whereWhose, "the café where we met, a friend whose father is a pilot", """
            F|This is the café ___ we first met.|where|Place → where.
            F|I have a friend ___ father is a pilot.|whose|Possession → whose.
            F|I'll never forget the day ___ I got my results.|when|Time → when.
            F|That's the hospital ___ my daughter was born.|where|Place → where.
            F|She's the singer ___ songs are on every radio station.|whose|whose + noun.
            F|Do you remember the summer ___ we went to Kashmir?|when|Time → when.
            F|Is there a shop near here ___ I can buy a SIM card?|where|Place → where.
            F|The boy ___ bike was stolen called the police.|whose|Possession → whose.
            F|2020 was the year ___ everything changed.|when|Time → when.
            F|We stayed in a village ___ there was no electricity.|where|Place → where.
            X|This is the house which I grew up.|This is the house where I grew up.;This is the house which I grew up in.;This is the house that I grew up in.|Place → where (or which ... in).
            X|I met a man who his son is a doctor.|I met a man whose son is a doctor.|Possession → whose.
            X|That's the school where I studied there.|That's the school where I studied.|Don't repeat there.
            X|Monday is the day where I go to the gym.|Monday is the day when I go to the gym.|Time → when.
            X|She's the student who's essay won the prize.|She's the student whose essay won the prize.|Possession → whose (not who's).
            X|The restaurant where we ate it was very good.|The restaurant where we ate was very good.|Don't add it.
            M|Choose the correct sentence.|That's the man whose car was stolen.|That's the man who his car was stolen.|That's the man who's car was stolen.|Possession → whose.
            M|Choose the correct sentence.|This is the park where I play cricket.|This is the park which I play cricket.|This is the park where I play cricket there.|Place → where.
            M|Choose the correct sentence.|I remember the night when the lights went out.|I remember the night where the lights went out.|I remember the night whose the lights went out.|Time → when.
            M|Choose the correct word: 'A teacher ___ students all passed.'|whose|who|which|Possession → whose.
            M|Choose the correct word: 'the city ___ I was born'|where|which|whose|Place → where.
            A|This is the street where I grew up.
            A|She has a cousin whose husband is a chef.
            A|I remember the moment when I saw the sea.
            A|Is this the office where you work?
            T|Join with 'where'.|This is the hotel. We stayed there last year.|This is the hotel where we stayed last year.|Place → where.
            T|Join with 'whose'.|I know a girl. Her mother is a judge.|I know a girl whose mother is a judge.|her → whose.
            T|Join with 'when'.|I'll never forget that day. I met my wife that day.|I'll never forget the day when I met my wife.;I'll never forget the day I met my wife.|Time → when.
            T|Join with 'whose'.|That's the man. His dog bit me.|That's the man whose dog bit me.|his → whose.
            T|Join with 'where'.|We visited a market. You can buy spices there.|We visited a market where you can buy spices.|Place → where.
            C|Ooty is a town. My grandparents live there.|Ooty is the town where my grandparents live.;Ooty is a town where my grandparents live.|where.
            C|I have a neighbour. Her son plays the drums all night.|I have a neighbour whose son plays the drums all night.|whose.
            C|Sunday is the day. I relax with my family then.|Sunday is the day when I relax with my family.|when.
            O|Put the description in order.|Shillong is the city where I grew up.;It's a place where it rains a lot.;I lived with my aunt, whose house was near the lake.;I still miss the evenings when we walked by the water.|Place, description, person, memory.
            W|Write three sentences about your life with where, whose and when.|This is the town where I was born. I have a friend whose father owns a bakery. I remember the day when I got my first bike.|18
            W|Describe your favourite place with 'where' twice.|My favourite place is the beach where my family goes every summer. There's a small shop where we buy ice cream.|16
            F|The flat ___ we used to live had a big balcony.|where|Place → where.
            X|He's the actor who films I love.|He's the actor whose films I love.|Possession → whose.
            M|Choose the correct sentence.|Do you know a place where we can park?|Do you know a place which we can park?|Do you know a place whose we can park?|Place → where.
            A|There was a time when I hated maths.
            """),
        B1Topic("gr-b1-relative-omit", 54, leavingOut, "The book (that) I'm reading is good.", """
            F|The book ___ I'm reading is very good.|that;which|Object clause: that / which — or leave it out.
            F|The man ___ lives next door is a doctor. (Keep or leave out?)|who;that|Subject → keep it.
            F|Is this the phone you ___ (buy) last week?|bought|Object clause without that.
            F|The people we ___ (meet) on holiday were very kind.|met|meet → met.
            F|The bus ___ goes to the airport leaves every hour.|that;which|Subject → keep it.
            F|The film we ___ (watch) last night was boring.|watched|Object clause.
            F|The woman ___ sold us the flat is now our neighbour.|who;that|Subject → keep it.
            F|Everything you ___ (say) is true.|said;say|Object clause.
            F|The shop ___ sells the best samosas is closed today.|that;which|Subject → keep it.
            F|The cake my mother ___ (make) was delicious.|made|Object clause.
            X|The man lives next door is a doctor.|The man who lives next door is a doctor.;The man that lives next door is a doctor.|Subject → keep who.
            X|The food that we ate it was delicious.|The food that we ate was delicious.;The food we ate was delicious.|Don't repeat it.
            X|The bus goes to Ooty leaves at six.|The bus which goes to Ooty leaves at six.;The bus that goes to Ooty leaves at six.|Subject → keep which / that.
            X|The girl I met her at the party is a dancer.|The girl I met at the party is a dancer.|Don't add her.
            X|The car broke down was very old.|The car that broke down was very old.;The car which broke down was very old.|Subject → keep that.
            X|Is this the bag you lost it?|Is this the bag you lost?|Don't add it.
            M|In which sentence can you leave out 'that'?|The song that you sang was beautiful.|The song that won the prize was beautiful.|The train that leaves at six is fast.|Object → can leave out.
            M|Choose the correct sentence.|The jacket I bought is too small.|The jacket I bought it is too small.|The jacket bought is too small I.|Object clause without that.
            M|Choose the correct sentence.|The student who won the prize is my cousin.|The student won the prize is my cousin.|The student who he won the prize is my cousin.|Subject → keep who.
            M|Choose the correct sentence.|The hotel we stayed at was lovely.|The hotel we stayed at it was lovely.|The hotel stayed at was lovely we.|Object clause.
            M|Choose the correct sentence.|People who exercise sleep better.|People exercise sleep better.|People who they exercise sleep better.|Subject → keep who.
            A|The movie we saw was amazing.
            A|The man who fixed our car was very honest.
            A|Is this the book you wanted?
            A|The friends I made at college are still close.
            T|Leave out the relative pronoun if possible.|The shirt that I bought is blue.|The shirt I bought is blue.|Object → leave out.
            T|Join without who / which / that.|I met a woman. She was very kind.|The woman I met was very kind.|Object clause.
            T|Join. Keep the relative pronoun.|A boy helped me. He was only ten.|The boy who helped me was only ten.;The boy that helped me was only ten.|Subject → keep who.
            T|Join without who / which / that.|You recommended a restaurant. It was excellent.|The restaurant you recommended was excellent.|Object clause.
            T|Join without who / which / that.|We watched a match. It was exciting.|The match we watched was exciting.|Object clause.
            C|I'm reading a novel. It's about a detective.|The novel I'm reading is about a detective.;The novel that I'm reading is about a detective.|Object clause.
            C|A train goes to Chennai. It is always full.|The train that goes to Chennai is always full.;The train which goes to Chennai is always full.|Subject → keep that.
            C|My sister cooked a curry. It was too spicy.|The curry my sister cooked was too spicy.;The curry that my sister cooked was too spicy.|Object clause.
            O|Put the review in order.|The hotel we booked was near the beach.;The room they gave us had a sea view.;The staff who worked there were very friendly.;The food we ate was the best part!|Hotel, room, staff, food.
            W|Write three sentences about things or people you know, leaving out that / who where possible.|The phone I use is very old. The teacher I liked most taught English. The city I love most is Jaipur.|16
            W|Write two sentences where you must keep 'who' or 'that'.|The man who repairs our fridge is very cheap. The shop that sells fresh fish opens at six.|14
            F|The road ___ leads to the temple is very narrow.|that;which|Subject → keep it.
            X|The documents you need them are on the table.|The documents you need are on the table.|Don't add them.
            M|Choose the correct sentence.|The advice you gave me was useful.|The advice you gave me it was useful.|The advice gave me was useful.|Object clause.
            A|Where's the cake I left here?
            """),
        B1Topic("gr-b1-non-defining", 55, nonDefining, "My brother, who lives in Dubai, is coming home.", """
            F|My brother, ___ lives in Dubai, is coming home next week.|who|Person → who.
            F|The Taj Mahal, ___ is in Agra, gets millions of visitors.|which|Thing → which.
            F|Our car, which is ten years old, ___ (run) perfectly.|runs|The main verb.
            F|My mother, ___ is a teacher, loves reading.|who|Person → who (never that with commas).
            F|He forgot my birthday, ___ made me very sad.|which|which = the whole idea.
            F|Kochi, ___ I visited last year, is beautiful.|which|Thing → which.
            F|My grandfather, ___ is 90, still walks every day.|who|Person → who.
            F|The match, ___ started at seven, finished late.|which|Thing → which.
            F|Mr Rao, ___ son is in my class, is a lawyer.|whose|Possession → whose.
            F|The train was late, ___ meant I missed my meeting.|which|which = the whole idea.
            X|My father, that is a doctor, works very hard.|My father, who is a doctor, works very hard.|Not that with commas.
            X|Mumbai which is a huge city is very expensive.|Mumbai, which is a huge city, is very expensive.|Extra information → commas.
            X|My sister, she lives in Pune, is a nurse.|My sister, who lives in Pune, is a nurse.|Use who.
            X|The museum, that opened last year, is free.|The museum, which opened last year, is free.|Not that with commas.
            X|My boss, who he is very strict, never smiles.|My boss, who is very strict, never smiles.|Don't add he.
            X|Shimla, where I went last summer, it was cold.|Shimla, where I went last summer, was cold.|Don't repeat it.
            M|Choose the correct sentence.|My uncle, who lives in London, is visiting us.|My uncle, that lives in London, is visiting us.|My uncle, lives in London, is visiting us.|who with commas.
            M|Choose the correct sentence.|Goa, which is on the west coast, is famous for its beaches.|Goa, that is on the west coast, is famous for its beaches.|Goa which is on the west coast is famous, for its beaches.|which with commas.
            M|'My sister who lives in Delhi is a nurse.' (no commas) This means:|I have more than one sister.|I have only one sister.|My sister doesn't live in Delhi.|No commas = which one.
            M|'My sister, who lives in Delhi, is a nurse.' (commas) This means:|I have one sister; living in Delhi is extra information.|I have many sisters.|She is not a nurse.|Commas = extra information.
            M|Choose the correct sentence.|She passed all her exams, which was great news.|She passed all her exams, that was great news.|She passed all her exams, what was great news.|which = the whole idea.
            A|My best friend, who is a chef, cooked for us.
            A|Hampi, which is in Karnataka, has amazing ruins.
            A|It rained all weekend, which was disappointing.
            A|Our teacher, whose name is Mrs Iyer, is very kind.
            T|Join with 'who' and commas.|My aunt is a pilot. She lives in Bengaluru.|My aunt, who lives in Bengaluru, is a pilot.;My aunt, who is a pilot, lives in Bengaluru.|who + commas.
            T|Join with 'which' and commas.|The Ganga is a holy river. It flows through Varanasi.|The Ganga, which flows through Varanasi, is a holy river.;The Ganga, which is a holy river, flows through Varanasi.|which + commas.
            T|Join with 'which' for the whole idea.|He apologised. That surprised everyone.|He apologised, which surprised everyone.;He apologized, which surprised everyone.|which = the whole idea.
            T|Join with 'whose' and commas.|Mrs Das is our neighbour. Her son is a doctor.|Mrs Das, whose son is a doctor, is our neighbour.|whose + commas.
            T|Correct the sentence.|My laptop that I bought in 2019 still works well.|My laptop, which I bought in 2019, still works well.|One laptop → extra information → which + commas.
            C|My father loves gardening. He is retired now.|My father, who is retired now, loves gardening.;My father, who loves gardening, is retired now.|who + commas.
            C|Jaipur is called the Pink City. It is in Rajasthan.|Jaipur, which is in Rajasthan, is called the Pink City.;Jaipur, which is called the Pink City, is in Rajasthan.|which + commas.
            C|The flight was cancelled. This meant we had to stay another night.|The flight was cancelled, which meant we had to stay another night.;The flight was canceled, which meant we had to stay another night.|which = the whole idea.
            O|Put the paragraph in order.|My grandmother, who is 85, lives with us.;Her house in the village, which she loved, was sold last year.;She now spends her days in our garden, which she says reminds her of home.;She tells stories to my children, who adore her.|Person, past, present, relationships.
            W|Write three sentences about your family members using who / whose and commas.|My brother, who is a software engineer, lives in Pune. My aunt, whose cooking is amazing, visits us every Diwali. My cousin, who is only six, is very funny.|18
            W|Write two sentences about famous places in India with 'which' and commas.|The Gateway of India, which is in Mumbai, was built in 1924. Ladakh, which is very high, is cold even in summer.|16
            F|The new metro, ___ opened in March, has made life easier.|which|Thing → which.
            X|My manager which is from Kerala speaks four languages.|My manager, who is from Kerala, speaks four languages.|Person → who + commas.
            M|Choose the correct sentence.|Priya, whose phone was stolen, went to the police.|Priya, who her phone was stolen, went to the police.|Priya, that phone was stolen, went to the police.|whose + commas.
            A|The exam, which lasted three hours, was very hard.
            """),
        B1Topic("gr-b1-indirect-questions", 56, indirect, "Can you tell me where the station is?", """
            F|Can you tell me where the station ___?|is|Statement order: the station is.
            F|Do you know what time the film ___ (start)?|starts|No does: the film starts.
            F|Could you tell me ___ this bus goes to the airport?|if;whether|Yes / no → if.
            F|I wonder why he ___ (not / call) yet.|hasn't called;has not called|Statement order.
            F|Do you know how much this jacket ___ (cost)?|costs|No does.
            F|Can you tell me where I ___ buy a ticket?|can;could|Statement order: I can.
            F|I'd like to know ___ the museum is open on Mondays.|if;whether|Yes / no → if.
            F|Do you know where the nearest ATM ___?|is|Statement order.
            F|Could you tell me what time the last train ___ (leave)?|leaves|No does.
            F|I'm not sure ___ he will come.|if;whether|Yes / no → if.
            X|Can you tell me where is the bank?|Can you tell me where the bank is?|Statement order.
            X|Do you know what time does the shop close?|Do you know what time the shop closes?|No does.
            X|Could you tell me is this seat free?|Could you tell me if this seat is free?;Could you tell me whether this seat is free?|Yes / no → if.
            X|I wonder where did she go.|I wonder where she went.|Statement order, no did.
            X|Do you know how old is the temple?|Do you know how old the temple is?|Statement order.
            X|Can you tell me what does this word mean?|Can you tell me what this word means?|No does.
            M|Choose the polite question.|Could you tell me where the toilets are?|Could you tell me where are the toilets?|Where the toilets are, could you tell?|Statement order.
            M|Choose the correct question.|Do you know if the pharmacy is open?|Do you know is the pharmacy open?|Do you know if is the pharmacy open?|if + statement order.
            M|Choose the correct question.|Do you know when the next bus comes?|Do you know when does the next bus come?|Do you know when the next bus does come?|No does.
            M|Choose the correct sentence.|I wonder what she is doing now.|I wonder what is she doing now?|I wonder what she does doing now.|Statement order, full stop.
            M|Choose the correct question.|Can you tell me how I can get to MG Road?|Can you tell me how can I get to MG Road?|Can you tell me how do I get to MG Road?|Statement order.
            A|Do you know where my keys are?
            A|Can you tell me what time it is?
            A|Could you tell me if breakfast is included?
            A|I wonder why the shop is closed.
            T|Make it polite. Start with 'Can you tell me'.|Where is the post office?|Can you tell me where the post office is?|Statement order.
            T|Make it polite. Start with 'Do you know'.|What time does the bank open?|Do you know what time the bank opens?|No does.
            T|Make it polite. Start with 'Could you tell me'.|Is there a pharmacy near here?|Could you tell me if there is a pharmacy near here?;Could you tell me whether there is a pharmacy near here?;Could you tell me if there's a pharmacy near here?|if + statement order.
            T|Start with 'I wonder'.|Why is she so quiet today?|I wonder why she is so quiet today.;I wonder why she's so quiet today.|Statement order.
            T|Make it polite. Start with 'Do you know'.|How much does a taxi to the airport cost?|Do you know how much a taxi to the airport costs?|No does.
            C|You're at a railway station. You want the platform for the Chennai train.|Could you tell me which platform the Chennai train leaves from?;Can you tell me which platform the Chennai train leaves from?;Do you know which platform the Chennai train leaves from?|Polite indirect question.
            C|You want to know if the restaurant takes cards. Ask the waiter politely.|Could you tell me if you take cards?;Do you know if you accept cards?;Can you tell me if you take cards?|if + statement order.
            C|You're lost. Ask a stranger the way to the bus stand.|Could you tell me where the bus stand is?;Can you tell me how to get to the bus stand?;Do you know where the bus stand is?|Polite indirect question.
            O|Put the conversation in order.|Excuse me, could you tell me where the City Library is?;Sure. It's on Park Street.;Do you know if it's open on Sundays?;I'm not sure, but I think it is.|Question, answer, second question, answer.
            W|Write three polite questions you could ask at a hotel reception.|Could you tell me what time breakfast is? Do you know if there's a gym? Can you tell me where I can park my car?|18
            W|Write two 'I wonder' sentences about things you are curious about.|I wonder why the sky is blue. I wonder what my friends are doing now.|12
            F|Do you have any idea where Ravi ___ (go)?|went;has gone;'s gone|Statement order.
            X|Do you know where does Sunil live?|Do you know where Sunil lives?|No does.
            M|Choose the correct question.|Do you remember what her name was?|Do you remember what was her name?|Do you remember what did her name be?|Statement order.
            A|Could you tell me how long the journey takes?
            """),
        B1Topic("gr-b1-question-tags", 57, tags, "It's hot, isn't it? You don't eat meat, do you?", """
            F|It's a lovely day, ___ it?|isn't|Positive → negative tag.
            F|You don't eat meat, ___ you?|do|Negative → positive tag.
            F|She works in a bank, ___ she?|doesn't|Present simple → doesn't.
            F|They've finished, ___ they?|haven't|have → haven't.
            F|He can swim, ___ he?|can't|can → can't.
            F|You'll come to the party, ___ you?|won't|will → won't.
            F|She didn't call, ___ she?|did|Negative → positive.
            F|I'm late, ___ I?|aren't|I'm → aren't I.
            F|Let's go, ___ we?|shall|Let's → shall we.
            F|You weren't at home, ___ you?|were|Negative → positive.
            X|You live near here, isn't it?|You live near here, don't you?|Present simple → don't you.
            X|She can't drive, can't she?|She can't drive, can she?|Negative → positive tag.
            X|They went home, didn't it?|They went home, didn't they?|Same subject: they.
            X|He's been to Shimla, isn't he?|He's been to Shimla, hasn't he?|has been → hasn't.
            X|You're coming, don't you?|You're coming, aren't you?|are → aren't.
            X|I'm right, amn't I?|I'm right, aren't I?|I'm → aren't I.
            M|Choose the correct tag: 'You're tired, ___?'|aren't you|don't you|isn't it|be → aren't.
            M|Choose the correct tag: 'She lives in Pune, ___?'|doesn't she|isn't she|didn't she|Present simple → doesn't.
            M|Choose the correct tag: 'They haven't paid, ___?'|have they|haven't they|did they|Negative → positive.
            M|Choose the correct tag: 'He'll help us, ___?'|won't he|will he|doesn't he|will → won't.
            M|Choose the correct tag: 'Let's order pizza, ___?'|shall we|don't we|let's we|Let's → shall we.
            A|You're from Kerala, aren't you?
            A|It isn't far, is it?
            A|He played well, didn't he?
            A|You can come tomorrow, can't you?
            T|Add a question tag.|It's cold today.|It's cold today, isn't it?|is → isn't it.
            T|Add a question tag.|You don't like spicy food.|You don't like spicy food, do you?|don't → do.
            T|Add a question tag.|She has finished her exams.|She has finished her exams, hasn't she?|has → hasn't.
            T|Add a question tag.|They went to Goa.|They went to Goa, didn't they?|past simple → didn't.
            T|Add a question tag.|We should leave now.|We should leave now, shouldn't we?|should → shouldn't.
            C|You think your friend is from Mumbai. Check it.|You're from Mumbai, aren't you?;You are from Mumbai, aren't you?|Positive → negative tag.
            C|You think the shop isn't open on Sunday. Check it.|The shop isn't open on Sunday, is it?|Negative → positive tag.
            C|You think your colleague met the client yesterday. Check it.|You met the client yesterday, didn't you?|Past → didn't.
            O|Put the small talk in order.|It's really hot today, isn't it?;Yes, it is! You're new here, aren't you?;That's right. I started on Monday.;Welcome! You'll like it here, I'm sure.|Weather, checking, answer, welcome.
            W|Write three sentences with question tags to start a conversation with a new neighbour.|It's a nice building, isn't it? You've just moved in, haven't you? You work in IT, don't you?|16
            W|Write two questions with tags to check information about a meeting.|The meeting is at ten, isn't it? We don't need our laptops, do we?|12
            F|Nobody called, ___ they?|did|Nobody (negative) → positive tag, they.
            X|There's a bank near here, isn't it?|There's a bank near here, isn't there?|there is → isn't there.
            M|Choose the correct tag: 'You couldn't find it, ___?'|could you|couldn't you|did you|Negative → positive.
            A|It was a great film, wasn't it?
            """),
        B1Topic("gr-b1-each-other", 58, eachOther, "They love each other. They hurt themselves.", """
            F|Ravi and Meena love each ___.|other|each other = two-way.
            F|We've known each other ___ school.|since|since + a starting point.
            F|The children hurt ___ playing football.|themselves|They → themselves.
            F|My sister and I phone ___ every Sunday.|each other;one another|Two-way action.
            F|They often borrow each ___ books.|other's|Possessive: each other's.
            F|Did you enjoy ___ at the party?|yourself;yourselves|enjoy yourself.
            F|The two teams respected each ___.|other|each other.
            F|We introduced ___ to the new manager.|ourselves|We → ourselves.
            F|The neighbours don't talk to ___ any more.|each other;one another|Two-way.
            F|The players looked at ___ in surprise.|each other;one another|Two-way look.
            X|We help ourselves with homework every day.|We help each other with homework every day.;We help one another with homework every day.|Two-way → each other.
            X|They talked to each others for hours.|They talked to each other for hours.|No -s: each other.
            X|My sisters and I phone ourselves every Sunday.|My sisters and I phone each other every Sunday.|Two-way → each other.
            X|The cat washed each other.|The cat washed itself.|One cat → itself.
            X|They looked at each other's in the eyes.|They looked each other in the eyes.;They looked at each other.|each other (no 's here).
            X|We sent ourselves messages all night.|We sent each other messages all night.|Two-way → each other.
            M|'Anil and Sunita blamed each other.' This means:|Anil blamed Sunita and Sunita blamed Anil.|Each blamed himself or herself.|They blamed someone else.|each other = two-way.
            M|'Anil and Sunita blamed themselves.' This means:|Each one blamed himself or herself.|They blamed each other.|They didn't blame anyone.|themselves = to yourself.
            M|Choose the correct sentence.|They wrote to each other every week.|They wrote to themselves every week to each.|They wrote to each others every week.|each other.
            M|Choose the correct sentence.|We wear each other's clothes.|We wear each others clothes.|We wear ourselves's clothes.|each other's.
            M|Choose the correct sentence.|The kids enjoyed themselves at the zoo.|The kids enjoyed each other at the zoo.|The kids enjoyed them at the zoo.|enjoy yourself / themselves.
            A|We've known each other for twenty years.
            A|They don't trust each other.
            A|Help yourselves to some snacks.
            A|The twins borrow each other's clothes.
            T|Use 'each other'.|Arjun helps Kiran. Kiran helps Arjun.|Arjun and Kiran help each other.;Kiran and Arjun help each other.|each other.
            T|Use 'themselves'.|The students taught the lesson. Nobody helped them.|The students taught themselves.;The students taught the lesson themselves.|themselves.
            T|Use 'each other's'.|I use my brother's charger. He uses mine.|My brother and I use each other's chargers.;We use each other's chargers.|each other's.
            T|Correct the mistake.|We have to look after ourselves in a team; I help you and you help me.|We have to look after each other in a team.;We have to look after one another in a team.|Two-way → each other.
            T|Use 'one another'.|The neighbours help each other.|The neighbours help one another.|one another = each other.
            C|Maya smiled at Leela. Leela smiled at Maya.|Maya and Leela smiled at each other.;Leela and Maya smiled at each other.|each other.
            C|My friends and I send messages. I send to them; they send to me.|My friends and I send each other messages.;My friends and I send messages to each other.|each other.
            C|The two cricketers shook hands. Both were happy.|The two cricketers shook hands with each other.;The cricketers shook each other's hands.|each other.
            O|Put the story in order.|Asha and Rohan met at college.;At first they didn't like each other.;Then they started helping each other with their projects.;Now they're married and still make each other laugh.|Meeting, problem, change, now.
            W|Write about two people in your life and something they do for each other.|My parents always support each other. They also make each other laugh every day.|12
            W|Write one sentence with 'each other' and one with 'themselves' to show the difference.|My cousins call each other every week. The kids made breakfast themselves.|12
            F|The two old friends hugged ___ at the airport.|each other;one another|Two-way.
            X|We should respect each another.|We should respect each other.;We should respect one another.|each other / one another.
            M|Choose the correct sentence.|They promised each other to stay in touch.|They promised themselves each to stay in touch.|They promised each others to stay in touch.|each other.
            A|Please introduce yourselves.
            """),
    )
}
