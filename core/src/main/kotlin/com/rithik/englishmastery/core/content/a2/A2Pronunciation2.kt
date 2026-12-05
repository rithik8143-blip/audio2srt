package com.rithik.englishmastery.core.content.a2

/** Listening-only pronunciation lessons 14–25: stress, rhythm, connected speech and intonation. */
internal object A2Pronunciation2 {
    val all = listOf(
        A2Listen("word-stress-2", "Word stress in two-syllable words", "TA-ble, ho-TEL: one part is stronger",
            "In English words, one syllable is stronger: louder, longer and higher. Most two-syllable nouns and adjectives are stressed on the first part (TA-ble, HAP-py). Many verbs are stressed on the second (be-GIN, de-CIDE).",
            listOf("TA-ble", "MO-ther", "ho-TEL", "be-GIN", "a-GAIN"), """
            Q|table|Which part is stressed?|TA-ble|ta-BLE|both equally|TA-ble: first syllable.
            Q|hotel|Which part is stressed?|ho-TEL|HO-tel|both equally|ho-TEL: second syllable.
            Q|begin|Which part is stressed?|be-GIN|BE-gin|both equally|be-GIN: second syllable.
            Q|happy|Which part is stressed?|HAP-py|hap-PY|both equally|HAP-py: first syllable.
            Q|decide|Which part is stressed?|de-CIDE|DE-cide|both equally|de-CIDE: second syllable.
            Q|window|Which part is stressed?|WIN-dow|win-DOW|both equally|WIN-dow: first syllable.
            L|My mother is a nurse.|My ___ is a nurse.|mother|MO-ther.
            L|We stayed in a big hotel.|We stayed in a big ___.|hotel|ho-TEL.
            L|The class will begin soon.|The class will ___ soon.|begin|be-GIN.
            D|Please open the window.
            D|We're going to the hotel again.
            D|The doctor arrived at seven.
            """),
        A2Listen("word-stress-long", "Word stress in longer words", "ba-NA-na, PHO-to-graph, pho-TO-gra-pher",
            "In longer words, listen for the one strong syllable. It can move when the word changes: PHO-to-graph, pho-TO-gra-pher, pho-to-GRA-phic.",
            listOf("ba-NA-na", "com-PU-ter", "PHO-to-graph", "pho-TO-gra-pher", "in-for-MA-tion"), """
            Q|computer|Which part is stressed?|com-PU-ter|COM-pu-ter|com-pu-TER|com-PU-ter: the middle.
            Q|photograph|Which part is stressed?|PHO-to-graph|pho-TO-graph|pho-to-GRAPH|PHO-to-graph: the first.
            Q|photographer|Which part is stressed?|pho-TO-gra-pher|PHO-to-gra-pher|pho-to-GRA-pher|pho-TO-gra-pher: the second.
            Q|information|Which part is stressed?|in-for-MA-tion|IN-for-ma-tion|in-FOR-ma-tion|-tion words: stress just before -tion.
            Q|vegetable|How many syllables do most speakers say?|Three: VEJ-ta-bul|Four: ve-ge-TA-ble|Two: VEJ-tble|Most speakers say VEJ-ta-bul.
            Q|important|Which part is stressed?|im-POR-tant|IM-por-tant|im-por-TANT|im-POR-tant.
            L|Can I use your computer?|Can I use your ___?|computer|com-PU-ter.
            L|We need more information.|We need more ___.|information|in-for-MA-tion.
            L|She's a famous photographer.|She's a famous ___.|photographer|pho-TO-gra-pher.
            D|This is an important decision.
            D|I bought some vegetables and bananas.
            D|My brother is studying economics.
            """),
        A2Listen("sentence-stress", "Sentence stress", "Important words are strong; small words are weak",
            "In a sentence, the important words (nouns, main verbs, adjectives) are strong. Small words (a, the, to, of, and) are quick and weak. Listen for the strong words: they carry the message.",
            listOf("I WANT to GO to the BEACH.", "She's BOUGHT a NEW CAR."), """
            Q|I want to go to the beach.|Which words are strong?|want, go, beach|I, to, the|to, to, the|Main words are strong: WANT, GO, BEACH.
            Q|She's bought a new car.|Which words are strong?|bought, new, car|she's, a|a, new|BOUGHT, NEW, CAR carry the message.
            Q|Can you pass me the salt?|Which word is the most important?|salt|the|can|The key word is SALT.
            Q|I didn't say he stole the money.|Which word was stressed?|money|didn't|stole|The speaker stresses MONEY (maybe he stole something else).
            Q|My SISTER lives in Delhi.|What is the speaker emphasising?|Who lives in Delhi|Where she lives|When she moved|Stress on SISTER: not my brother, my sister.
            Q|I'm going on FRIDAY, not Saturday.|Which word is stressed?|Friday|going|Saturday|The contrast word FRIDAY is stressed.
            L|We need to buy some bread and milk.|We need to buy some bread and ___.|milk|Strong words: NEED, BUY, BREAD, MILK.
            L|He works in a bank in the city.|He works in a ___ in the city.|bank|Strong words: WORKS, BANK, CITY.
            L|I'd like a cup of coffee, please.|I'd like a cup of ___, please.|coffee|Strong: LIKE, CUP, COFFEE.
            D|I want to go to the market.
            D|Can you tell me the time?
            D|She bought a new phone yesterday.
            """),
        A2Listen("weak-forms", "Weak forms", "to, for, of, was, can: short and quick",
            "Small words often have a weak form in normal speech: 'to' sounds like 'tuh', 'for' like 'fuh', 'of' like 'uv', 'can' like 'cuhn', 'was' like 'wuz'. Knowing this helps you understand fast speech.",
            listOf("I want to go = I wanna go (in fast speech)", "a cup of tea = a cup-uv tea", "I can swim = I cuhn swim"), """
            Q|It's for you.|Which word did you hear?|for|four|far|Weak 'for' sounds like 'fuh'.
            Q|I was at home.|Which word did you hear?|was|is|were|Weak 'was' sounds like 'wuz'.
            Q|A bottle of water, please.|Which phrase did you hear?|bottle of water|bottle water|bottle or water|Weak 'of' sounds like 'uv'.
            Q|I have to go now.|Which phrase did you hear?|have to|have two|half to|'have to' sounds like 'haf-tuh'.
            Q|Where are you from?|Which word did you hear?|from|for|frame|Weak 'from' sounds like 'frum'.
            Q|We can meet tomorrow.|Which word did you hear?|can|can't|come|Weak 'can' sounds like 'cuhn'.
            L|I'm going to the shop.|I'm going ___ the shop.|to|Weak 'to': 'tuh'.
            L|This present is for my mother.|This present is ___ my mother.|for|Weak 'for': 'fuh'.
            L|She was very tired.|She ___ very tired.|was|Weak 'was': 'wuz'.
            D|I'd like a glass of water.
            D|What are you going to do?
            D|He was waiting for his friends.
            """),
        A2Listen("can-cant", "Can or can't?", "Hearing the difference in fast speech",
            "In fast speech, 'can' is weak and short (I cuhn swim), but 'can't' is strong and long (I CAN'T swim). The 't' is often not clear, so listen for the strong vowel.",
            listOf("I can swim. (weak: cuhn)", "I can't swim. (strong: CAHNT)"), """
            Q|I can swim.|Did you hear can or can't?|can|can't|could|Weak and short: can.
            Q|I can't drive.|Did you hear can or can't?|can't|can|could|Strong and long: can't.
            Q|She can speak French.|Did you hear can or can't?|can|can't|couldn't|Weak: can.
            Q|We can't come tomorrow.|Did you hear can or can't?|can't|can|could|Strong: can't.
            Q|He can play the guitar, but he can't sing.|What can't he do?|Sing|Play the guitar|Dance|'he can't sing' (strong).
            Q|Can you help me? — Sorry, I can't.|Will the person help?|No|Yes|Later|'Sorry, I can't.'
            L|I can't find my keys.|I ___ find my keys.|can't;cannot|Strong: can't.
            L|You can sit here.|You ___ sit here.|can|Weak: can.
            L|They can't hear you.|They ___ hear you.|can't;cannot|Strong: can't.
            D|I can cook, but I can't bake.
            D|Can you see the sea from here?
            D|She can't come to the party.
            """),
        A2Listen("contractions", "Contractions", "I'm, you've, he'll, we'd, isn't",
            "In speech, people almost always use contractions: I'm, it's, don't, I've, I'll, I'd. Listen carefully: 'I'll' and 'I'd' change the meaning.",
            listOf("I'll = I will", "I'd = I would / I had", "she's = she is / she has"), """
            Q|I'll call you later.|What did you hear?|I'll (I will)|I'd (I would)|I (no contraction)|I'll = I will.
            Q|I'd like some tea.|What did you hear?|I'd (I would)|I'll (I will)|I've (I have)|I'd like = I would like.
            Q|She's finished her work.|What does 'she's' mean here?|She has|She is|She was|'She's finished' = she has finished.
            Q|He's tired.|What does 'he's' mean here?|He is|He has|He was|'He's tired' = he is tired.
            Q|We've already eaten.|What did you hear?|We've (we have)|We're (we are)|We'd (we would)|We've = we have.
            Q|It isn't far.|What did you hear?|isn't|is|it's|isn't = is not.
            L|They're coming at six.|___ coming at six.|They're;They are|They're = they are.
            L|I've lost my phone.|___ lost my phone.|I've;I have|I've = I have.
            L|You shouldn't worry.|You ___ worry.|shouldn't;should not|shouldn't = should not.
            D|I'm sure they'll be here soon.
            D|We don't know where she's gone.
            D|It's late, so I'd better go.
            """),
        A2Listen("linking", "Linking words together", "an_apple, turn_it_off: words join together",
            "When a word ends in a consonant and the next starts with a vowel, they join: 'an apple' sounds like 'a-napple', 'turn it off' like 'tur-ni-toff'. This makes speech sound fast.",
            listOf("an apple = a-napple", "turn it off = tur-ni-toff", "pick it up = pi-ki-tup"), """
            Q|Turn it off.|What did you hear?|Turn it off.|Turn off.|Turn it on.|tur-ni-toff: three words linked.
            Q|Pick it up.|What did you hear?|Pick it up.|Pick up.|Pick it.|pi-ki-tup.
            Q|I'd like an orange.|What did you hear?|an orange|a range|an arrange|a-norange: 'an' links to 'orange'.
            Q|Come in and sit down.|What did you hear?|Come in and sit down.|Coming sit down.|Come and sit down.|cu-min-and sit down.
            Q|Not at all.|What did you hear?|Not at all.|Not tall.|Not a ball.|no-ta-tall.
            Q|Can I have a look at it?|What did you hear?|a look at it|look it|a lot of it|a loo-ka-tit.
            L|Put it on the table.|Put ___ on the table.|it|pu-tit on.
            L|She lives in an old house.|She lives in an ___ house.|old|a-nold house.
            L|Give it back to me.|Give it ___ to me.|back|gi-vit back.
            D|Turn it off and go to bed.
            D|I'll pick it up at eight.
            D|There's an old apple in the bag.
            """),
        A2Listen("intonation", "Question intonation", "Up or down? Yes/no questions and wh- questions",
            "Yes/no questions usually go up at the end (Are you ready?↗). Wh- questions usually go down (Where do you live?↘). A statement with rising intonation can also be a question (You're from Delhi?↗).",
            listOf("Are you hungry? ↗", "What's your name? ↘", "You're leaving? ↗ (surprise)"), """
            Q|Are you ready?|Did the voice go up or down at the end?|Up|Down|Stayed flat|Yes/no questions usually go up.
            Q|Where do you live?|Did the voice go up or down at the end?|Down|Up|Stayed flat|Wh- questions usually go down.
            Q|Is this your bag?|What kind of question is it?|A yes/no question|A wh- question|Not a question|It can be answered with yes or no.
            Q|What time is it?|What kind of question is it?|A wh- question|A yes/no question|Not a question|It starts with 'what'.
            Q|Do you like coffee?|How should you answer?|Yes or no|With a time|With a place|It's a yes/no question.
            Q|Why are you late?|How should you answer?|With a reason|Yes or no|With a number|'Why' asks for a reason.
            L|Have you finished your homework?|Have you ___ your homework?|finished|Yes/no question: rising.
            L|How much is this shirt?|How much is this ___?|shirt|Wh- question: falling.
            L|Would you like some tea?|Would you like some ___?|tea|Offer: rising.
            D|Are you coming to the party?
            D|When does the film start?
            D|Is it far from here?
            """),
        A2Listen("numbers", "Numbers you hear", "-teen or -ty? Big numbers and prices",
            "-teen numbers are stressed at the end (fif-TEEN), -ty numbers at the start (FIF-ty). In big numbers, listen for 'hundred', 'thousand' and 'lakh'.",
            listOf("fif-TEEN (15) — FIF-ty (50)", "two thousand five hundred (2,500)", "one lakh (100,000)"), """
            Q|sixteen|Which number did you hear?|16|60|6|six-TEEN = 16.
            Q|seventy|Which number did you hear?|70|17|7|SEV-en-ty = 70.
            Q|eighteen|Which number did you hear?|18|80|8|eigh-TEEN = 18.
            Q|ninety|Which number did you hear?|90|19|9|NINE-ty = 90.
            Q|It costs two thousand four hundred rupees.|What is the price?|2,400 rupees|2,040 rupees|240 rupees|two thousand four hundred = 2,400.
            Q|The car costs five lakh rupees.|What is the price?|5 lakh|50 lakh|5 thousand|five lakh = 500,000.
            L|I'm fourteen years old.|I'm ___ years old.|14;fourteen|four-TEEN.
            L|The bus takes forty minutes.|The bus takes ___ minutes.|40;forty|FOR-ty.
            L|The flat is on the thirteenth floor.|The flat is on the ___ floor.|thirteenth;13th|thir-TEENTH.
            D|The shirt costs eight hundred rupees.
            D|There are fifty students in my class.
            D|My grandfather is seventy years old.
            """),
        A2Listen("dates-years", "Dates and years", "the first of May, twenty twenty-four",
            "Dates are said with ordinal numbers: the first, the second, the twenty-third. Years are usually said in two parts: nineteen ninety-eight, twenty twenty-four. 2005 is 'two thousand and five'.",
            listOf("the third of March", "1998 = nineteen ninety-eight", "2005 = two thousand and five", "2024 = twenty twenty-four"), """
            Q|My birthday is on the third of March.|Which date did you hear?|3rd March|30th March|13th March|'the third' = 3rd.
            Q|She was born in nineteen ninety-eight.|Which year did you hear?|1998|1988|1898|nineteen ninety-eight = 1998.
            Q|We moved here in two thousand and five.|Which year did you hear?|2005|2015|2050|two thousand and five = 2005.
            Q|The exam is on the twenty-first of June.|Which date did you hear?|21st June|20th June|1st June|'the twenty-first' = 21st.
            Q|The company started in twenty twelve.|Which year did you hear?|2012|2020|1912|twenty twelve = 2012.
            Q|Independence Day is on the fifteenth of August.|Which date did you hear?|15th August|50th August|5th August|'the fifteenth' = 15th.
            L|The meeting is on the second of July.|The meeting is on the ___ of July.|second;2nd|second = 2nd.
            L|I started school in two thousand and ten.|I started school in ___.|2010;two thousand and ten|2010.
            L|Our shop opened in nineteen eighty-five.|Our shop opened in ___.|1985;nineteen eighty-five|1985.
            D|The wedding is on the twelfth of December.
            D|I finished college in twenty twenty-two.
            D|The festival starts on the first of November.
            """),
        A2Listen("similar-words", "Words that are easy to confuse", "want or won't? walk or work? live or leave?",
            "Some common words sound very similar, especially in fast speech: want/won't, walk/work, thirty/dirty, full/fool. Context helps, but train your ear for the difference.",
            listOf("want — won't", "walk — work", "full — fool", "coffee — copy"), """
            Q|I won't go.|Which word did you hear?|won't|want|went|won't = will not (long 'oh').
            Q|I want to go.|Which word did you hear?|want|won't|went|want: short 'o'.
            Q|I walk to the office.|Which word did you hear?|walk|work|woke|walk: long 'aw', silent 'l'.
            Q|I work in an office.|Which word did you hear?|work|walk|week|work: 'er' sound.
            Q|The bus is full.|Which word did you hear?|full|fool|fall|full: short 'u'.
            Q|Can I have a copy?|Which word did you hear?|copy|coffee|cope|copy: 'p', not 'f'.
            L|I went to the market yesterday.|I ___ to the market yesterday.|went|went: past of go.
            L|She works in a hospital.|She ___ in a hospital.|works|works: 'er' sound.
            L|We walked along the beach.|We ___ along the beach.|walked|walked: silent 'l'.
            D|I won't walk to work today.
            D|Do you want a cup of coffee?
            D|The bus was full, so I walked.
            """),
        A2Listen("review", "Review: hearing English clearly", "A mixed review of all the sounds",
            "This review mixes vowels, consonants, endings, stress and connected speech. Listen to each item twice: first normally, then slowly.",
            listOf("ship — sheep", "walked = walkt", "can — can't", "turn it off = tur-ni-toff"), """
            Q|She has three sheep.|Which words did you hear?|three sheep|tree ship|three ship|'th' in three, long 'ee' in sheep.
            Q|I can't wait.|Did you hear can or can't?|can't|can|could|Strong 'can't'.
            Q|We visited the village.|Which word did you hear?|visited|visit|visits|-ed after 't' is an extra syllable.
            Q|Very well, thank you.|Which word did you hear?|very|wary|berry|'v': very.
            Q|Is it far?|Did the voice go up or down?|Up|Down|Stayed flat|Yes/no question: up.
            Q|It costs fifty rupees.|Which number did you hear?|50|15|5|FIF-ty = 50.
            L|Please write the date here.|Please ___ the date here.|write|Silent 'w'.
            L|The school is on this street.|The ___ is on this street.|school|One syllable: school.
            L|I'll see you at the station.|I'll see you at the ___.|station|No extra vowel: station.
            D|They watched the match on TV.
            D|I think she lives near the zoo.
            D|Turn it off and come in.
            """),
    )
}
