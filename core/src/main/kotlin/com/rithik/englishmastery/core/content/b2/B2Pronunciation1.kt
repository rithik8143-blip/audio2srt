package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B2 listening-only pronunciation lessons 1–15: connected speech, stress and difficult words. */
internal object B2Pronunciation1 {
    val all = listOf(
        A2Listen("word-boundaries", "Where does one word end?", "a name or an aim? an ice cream or a nice cream?",
            "In connected speech, a final consonant links to the next vowel, so word boundaries disappear: 'an aim' can sound like 'a name'. Use the context to decide where one word ends and the next begins.",
            listOf("an aim — a name", "an ice man — a nice man", "that's tough — that stuff", "grey tape — great ape"), """
            Q|He had a clear aim.|Which did you hear?|a clear aim|a clear name|a clear game|Context: an aim is a goal.
            Q|She's a nice person.|Which did you hear?|a nice person|an ice person|a nice parson|Context: a kind person.
            Q|That stuff is expensive.|Which did you hear?|That stuff|That's tough|That staff|'Stuff' is a noun here.
            Q|It's an ocean view.|Which did you hear?|an ocean|a notion|an option|Context: a view of the sea.
            Q|I need some ice.|Which did you hear?|some ice|some mice|sum ice|Context: something cold.
            Q|Is that an apple?|Which did you hear?|an apple|a napple|an ample|'an' links to 'apple'.
            L|Let's eat out tonight.|Let's eat ___ tonight.|out|The t in 'eat' links to 'out'.
            L|He picked it up and left.|He picked it ___ and left.|up|'picked it up' links smoothly.
            L|It's an old idea.|It's an old ___.|idea|'old idea' links across the words.
            D|Turn it off and put it away.
            D|She's an expert in an area I know nothing about.
            D|Pick it up and hand it over.
            """),
        A2Listen("lost-syllables", "Lost syllables", "comfortable, vegetable, chocolate",
            "In many common words, a weak middle syllable disappears in natural speech: comfortable sounds like 'comf-ta-ble', vegetable like 'vej-ta-ble'. Recognise the short spoken form.",
            listOf("comfortable — 'comf-tuh-bl'", "vegetable — 'vej-tuh-bl'", "different — 'dif-rent'", "interesting — 'in-tres-ting'"), """
            Q|comfortable|Which word did you hear?|comfortable|comforting|comfortably|Spoken: 'comf-tuh-bl'.
            Q|vegetable|Which word did you hear?|vegetable|veritable|veterinary|Spoken: 'vej-tuh-bl'.
            Q|chocolate|Which word did you hear?|chocolate|choked late|collate|Spoken: 'choc-lit'.
            Q|temperature|Which word did you hear?|temperature|temperament|tempered|Spoken: 'tem-pruh-chuh'.
            Q|Wednesday|Which word did you hear?|Wednesday|wedding day|Wednesdays|Spoken: 'wenz-day'.
            Q|It's a really interesting idea.|Which word did you hear?|interesting|interested|interest|Spoken: 'in-tres-ting'.
            L|There are several different options.|There are several ___ options.|different|Spoken with two syllables: 'dif-rent'.
            L|The camera on this phone is excellent.|The ___ on this phone is excellent.|camera|Spoken: 'cam-ruh'.
            L|My family lives in Pune.|My ___ lives in Pune.|family|Spoken: 'fam-lee'.
            D|This chair is surprisingly comfortable.
            D|Every vegetable in the garden is different.
            D|We usually go to the library on Wednesday.
            """),
        A2Listen("academic-stress", "Stress in academic words", "analysis, hypothesis, phenomenon",
            "Academic words are often long, and their stress is hard to predict. Hearing the stressed syllable correctly helps you recognise them in lectures. ANalysis, hyPOthesis, pheNOmenon, METHodology.",
            listOf("aNAlysis", "hyPOthesis", "pheNOmenon", "methoDOlogy"), """
            Q|The analysis took three months.|Which word did you hear?|analysis|analyse|analyst|Stress: a-NA-ly-sis.
            Q|We tested the hypothesis.|Which word did you hear?|hypothesis|hypothetical|hypnosis|Stress: hy-PO-the-sis.
            Q|It's a natural phenomenon.|Which word did you hear?|phenomenon|phenomenal|feminine|Stress: phe-NO-me-non.
            Q|The methodology was clear.|Which word did you hear?|methodology|method|methodical|Stress: me-tho-DO-lo-gy.
            Q|There's a significant difference.|Which word did you hear?|significant|signify|signature|Stress: sig-NI-fi-cant.
            Q|The data is inconclusive.|Which word did you hear?|inconclusive|conclusion|inclusive|Stress: in-con-CLU-sive.
            L|The results were statistically significant.|The results were ___ significant.|statistically|Stress: sta-TIS-ti-cally.
            L|Her theory challenged the existing paradigm.|Her theory challenged the existing ___.|paradigm|Stress: PA-ra-digm.
            L|The study has several methodological weaknesses.|The study has several ___ weaknesses.|methodological|Stress: me-tho-do-LO-gi-cal.
            D|The hypothesis was supported by the analysis.
            D|This phenomenon requires further investigation.
            D|The methodology is described in chapter three.
            """),
        A2Listen("prefix-stress", "Stress with prefixes", "unhappy, rewrite, overcook",
            "Prefixes like un-, re-, over- and dis- are usually unstressed in adjectives and verbs: unHAPpy, reWRITE, overCOOK. But when a speaker contrasts them, the prefix becomes stressed: 'not HAPpy — UNhappy'.",
            listOf("unHAPpy", "reWRITE", "overCOOK", "disaGREE"), """
            Q|I'm really unhappy about it.|Which word did you hear?|unhappy|happy|unhappily|The prefix makes it negative.
            Q|You'll need to rewrite the essay.|Which word did you hear?|rewrite|write|rewired|re- means again.
            Q|Don't overcook the rice.|Which word did you hear?|overcook|cook|undercook|over- means too much.
            Q|I completely disagree.|Which word did you hear?|disagree|agree|disgrace|dis- makes it negative.
            Q|It's not likely — it's very unlikely.|Which word is stressed for contrast?|unlikely|likely|very|The prefix is stressed to contrast.
            Q|Did you say cooked or overcooked? — Overcooked.|Which word did you hear in the answer?|overcooked|cooked|undercooked|The prefix is stressed for correction.
            L|The meeting has been rescheduled for Monday.|The meeting has been ___ for Monday.|rescheduled|re- is unstressed: re-SCHED-uled.
            L|That's an unusual request.|That's an ___ request.|unusual|Stress: un-U-su-al.
            L|The prices are completely unreasonable.|The prices are completely ___.|unreasonable|Stress: un-REA-son-able.
            D|I'm afraid I strongly disagree with that decision.
            D|We'll have to redo the whole presentation.
            D|It was unfair, but not unexpected.
            """),
        A2Listen("phrasal-noun-stress", "Phrasal verbs and their nouns", "break DOWN or BREAKdown?",
            "Phrasal verbs usually stress the particle: The car broke DOWN. The noun formed from them stresses the first part: We had a BREAKdown. Listen to the stress to know whether it's a verb or a noun.",
            listOf("The car broke DOWN. — a BREAKdown", "Let's set UP. — the SETup", "It took OFF. — the TAKE-off", "She worked OUT. — a WORKout"), """
            Q|The car broke down on the motorway.|Verb or noun?|verb: broke down|noun: breakdown|verb: broke up|Stress on 'down': verb.
            Q|We had a breakdown on the motorway.|Verb or noun?|noun: breakdown|verb: broke down|noun: breakup|Stress on 'break': noun.
            Q|I do a workout every morning.|Verb or noun?|noun: workout|verb: work out|noun: walkout|Stress on 'work': noun.
            Q|Let's set up the equipment.|Verb or noun?|verb: set up|noun: setup|verb: sit up|Stress on 'up': verb.
            Q|The take-off was delayed.|Verb or noun?|noun: take-off|verb: take off|noun: takeaway|Stress on 'take': noun.
            Q|Can you print out the report?|Verb or noun?|verb: print out|noun: printout|verb: point out|Stress on 'out': verb.
            L|There was a huge turnout for the meeting.|There was a huge ___ for the meeting.|turnout|Noun: TURN-out.
            L|Can I have a printout of the results?|Can I have a ___ of the results?|printout|Noun: PRINT-out.
            L|The company is facing a cash-flow crisis after the shutdown.|The company is facing a crisis after the ___.|shutdown|Noun: SHUT-down.
            D|The plane took off late because of a problem before take-off.
            D|We need to set up the room; the setup takes an hour.
            D|After the breakdown, the car broke down again a week later.
            """),
        A2Listen("compound-adjective-stress", "Stress in compound adjectives", "well-KNOWN, bad-TEMpered, open-MINDed",
            "Compound adjectives usually have their main stress on the second part: well-KNOWN, hard-WORKing, old-FASHioned. But before a stressed noun, the stress often moves forward: a WELL-known AUthor.",
            listOf("She's well-KNOWN.", "a WELL-known WRIter", "He's bad-TEMpered.", "It's old-FASHioned."), """
            Q|She's very well-known.|Which did you hear?|well-known|well-grown|well-shown|Stress on 'known'.
            Q|He's quite bad-tempered.|Which did you hear?|bad-tempered|bad-tampered|bat-tempered|Stress on 'tem'.
            Q|My parents are old-fashioned.|Which did you hear?|old-fashioned|well-fashioned|old-fashion|Stress on 'fash'.
            Q|She's very open-minded.|Which did you hear?|open-minded|absent-minded|narrow-minded|Stress on 'mind'.
            Q|It was a last-minute decision.|Which did you hear?|last-minute|last-moment|first-minute|Stress moves before a noun.
            Q|He's a hard-working student.|Which did you hear?|hard-working|hard-walking|hand-working|Compound before a noun.
            L|The flat is fully furnished and well-equipped.|The flat is fully furnished and ___.|well-equipped|Stress: well-e-QUIPPED.
            L|It was a time-consuming process.|It was a ___ process.|time-consuming|Stress: TIME-con-sum-ing before a noun.
            L|She's surprisingly self-confident.|She's surprisingly ___.|self-confident|Stress: self-CON-fi-dent.
            D|He's a well-known, hard-working journalist.
            D|My grandfather is kind but a bit old-fashioned.
            D|It was a last-minute, time-consuming change.
            """),
        A2Listen("new-information", "Stress on new information", "Speakers stress what is new, not what is known",
            "English speakers put the main stress on new or important information. Words already mentioned are usually unstressed. 'I bought a car. — What KIND of car?' — 'car' is known, so 'kind' is stressed.",
            listOf("I bought a car. — What KIND of car?", "I like tea. — I like COFfee."), """
            Q|— I've bought a new phone. — What colour phone?|Which word is stressed in the question?|colour|phone|what|'Phone' is already known.
            Q|— Is it a red bag? — No, it's a blue bag.|Which word is stressed in the answer?|blue|bag|it's|The colour is the new information.
            Q|— Did you go on Monday? — No, I went on Tuesday.|Which word is stressed in the answer?|Tuesday|went|on|The day is the correction.
            Q|— I live in Chennai. — Oh, I used to live in Chennai.|Which word is most stressed in the answer?|used|live|Chennai|'Chennai' was already mentioned.
            Q|— Shall we meet at six? — Let's make it seven.|Which word is stressed in the answer?|seven|make|let's|The new time is stressed.
            Q|— Is this your book? — No, it's Priya's book.|Which word is stressed in the answer?|Priya's|book|no|The owner is new information.
            L|I didn't say she stole it; I said she borrowed it.|I didn't say she stole it; I said she ___ it.|borrowed|The contrast word is stressed.
            L|We need two tickets, not three.|We need ___ tickets, not three.|two|The correct number is stressed.
            L|It isn't my car; it's my brother's.|It isn't my car; it's my ___.|brother's|The owner is stressed.
            D|I asked for tea, not coffee.
            D|She doesn't live in Delhi; she works in Delhi.
            D|It wasn't the first time; it was the third time.
            """),
        A2Listen("modal-perfects", "Reduced modal perfects", "should've, could've, must've, might've",
            "In fast speech, 'have' after a modal becomes a weak 'uv' or just 'v': should've sounds like 'shoulda', must've like 'musta'. Listen for this small sound — it changes the time to the past.",
            listOf("should have → 'should've'", "could have → 'could've'", "must have → 'must've'", "might have → 'might've'"), """
            Q|You should've told me.|Which did you hear?|should've|should|shouldn't|The 'v' sound shows the past.
            Q|She must've forgotten.|Which did you hear?|must've|must|mustn't|'must've' = must have.
            Q|We could've won.|Which did you hear?|could've|could|couldn't|'could've' = could have.
            Q|He might've missed the train.|Which did you hear?|might've|might|mightn't|'might've' = might have.
            Q|You shouldn't have worried.|Which did you hear?|shouldn't have|should have|shouldn't|Negative + have.
            Q|They would've helped you.|Which did you hear?|would've|would|wouldn't|'would've' = would have.
            L|I must've left my keys in the car.|I ___ left my keys in the car.|must've;must have|A deduction about the past.
            L|You could've asked me for help.|You ___ asked me for help.|could've;could have|A past possibility not taken.
            L|They should've arrived by now.|They ___ arrived by now.|should've;should have|An expectation about the past.
            D|You should've called me when you arrived.
            D|She must've been really tired after the journey.
            D|We could've taken a taxi, but we walked.
            """),
        A2Listen("negative-contractions", "Hearing negatives at speed", "was or wasn't? were or weren't?",
            "Negative contractions can be hard to hear in fast speech, especially 'n't' before a consonant. Listen for the small 'n' sound and for stress: negatives are usually stressed, positives often weak.",
            listOf("was — wasn't", "were — weren't", "does — doesn't", "need — needn't"), """
            Q|It wasn't my fault.|Which did you hear?|wasn't|was|isn't|Listen for the 'n' sound.
            Q|They were very helpful.|Which did you hear?|were|weren't|where|No 'n' sound: positive.
            Q|She doesn't eat meat.|Which did you hear?|doesn't|does|didn't|Present negative.
            Q|You needn't worry.|Which did you hear?|needn't|need|didn't|'needn't' = don't need to.
            Q|He hadn't finished.|Which did you hear?|hadn't|had|hasn't|Past perfect negative.
            Q|We aren't ready yet.|Which did you hear?|aren't|are|weren't|Present negative.
            L|I couldn't hear what she said.|I ___ hear what she said.|couldn't;could not|Listen for the negative.
            L|The shop wasn't open on Sunday.|The shop ___ open on Sunday.|wasn't;was not|Listen for the negative.
            L|They haven't replied to my email.|They ___ replied to my email.|haven't;have not|Listen for the negative.
            D|It wasn't as difficult as I'd expected.
            D|They weren't at home, so we didn't stay.
            D|You needn't bring anything; we've got everything.
            """),
        A2Listen("fast-questions", "Fast question openings", "d'you, did you, what're you, where'd you",
            "Question openings are often reduced: 'Do you' becomes 'd'you', 'Did you' becomes 'didja', 'What are you' becomes 'whatcha'. The important words come later — listen for them.",
            listOf("Do you want…? → 'd'you want'", "Did you see…? → 'didja see'", "What are you doing? → 'whatcha doing'"), """
            Q|Do you want some tea?|Which did you hear?|Do you want|Did you want|Don't you want|'d'you' = do you.
            Q|Did you see the match?|Which did you hear?|Did you see|Do you see|Would you see|'didja' = did you.
            Q|What are you doing tonight?|Which did you hear?|What are you doing|What did you do|Where are you going|'whatcha' = what are you.
            Q|Where did you put it?|Which did you hear?|Where did you|Where do you|Where would you|'where'd you' = where did you.
            Q|Would you like to come?|Which did you hear?|Would you like|Do you like|Did you like|'wouldja' = would you.
            Q|Have you finished yet?|Which did you hear?|Have you finished|Had you finished|Did you finish|'have you' becomes weak.
            L|How did you know that?|How ___ know that?|did you|'howdja' = how did you.
            L|What do you think of it?|What ___ think of it?|do you|'whaddya' = what do you.
            L|Why don't you ask her?|Why ___ ask her?|don't you|'why doncha' = why don't you.
            D|Do you know where the station is?
            D|What did you say to him?
            D|Why don't you come with us?
            """),
        A2Listen("hidden-pronouns", "Hidden pronouns", "Tell him, ask her, give them",
            "In fast speech, unstressed him, her and them lose their first sound: 'tell him' sounds like 'tell 'im', 'ask her' like 'ask 'er', 'give them' like 'give 'em'. The pronoun is still there.",
            listOf("tell him → 'tell 'im'", "ask her → 'ask 'er'", "give them → 'give 'em'"), """
            Q|Tell him I'll call later.|Which pronoun did you hear?|him|her|them|'tell 'im'.
            Q|Ask her about the meeting.|Which pronoun did you hear?|her|him|them|'ask 'er'.
            Q|Give them the keys.|Which pronoun did you hear?|them|him|her|'give 'em'.
            Q|I saw him yesterday.|Which pronoun did you hear?|him|her|them|'saw 'im'.
            Q|Did you invite her?|Which pronoun did you hear?|her|him|them|'invite 'er'.
            Q|Leave them on the table.|Which pronoun did you hear?|them|him|her|'leave 'em'.
            L|I'll pick her up at six.|I'll pick ___ up at six.|her|'pick 'er up'.
            L|Just let them know.|Just let ___ know.|them|'let 'em know'.
            L|Can you help him with this?|Can you help ___ with this?|him|'help 'im'.
            D|Call him and tell him the news.
            D|Ask her if she needs anything.
            D|I'll send them the details tonight.
            """),
        A2Listen("borrowed-words", "Words borrowed from other languages", "genre, cliché, entrepreneur",
            "English has borrowed many words, especially from French, and they often keep a foreign pronunciation: genre ('zhon-ruh'), cliché ('klee-shay'), entrepreneur ('on-truh-pruh-NUR'). Their spelling is a poor guide.",
            listOf("genre — 'ZHON-ruh'", "cliché — 'KLEE-shay'", "entrepreneur — 'on-truh-pruh-NUR'", "façade — 'fuh-SAHD'"), """
            Q|What genre of music do you like?|Which word did you hear?|genre|general|gender|Spoken: 'ZHON-ruh'.
            Q|That's a bit of a cliché.|Which word did you hear?|cliché|clique|cliff|Spoken: 'KLEE-shay'.
            Q|She's a successful entrepreneur.|Which word did you hear?|entrepreneur|enterprise|entertainer|Stress at the end: 'NUR'.
            Q|The building has a beautiful façade.|Which word did you hear?|façade|facial|faded|Spoken: 'fuh-SAHD'.
            Q|We had a buffet lunch.|Which word did you hear?|buffet|buffer|bouquet|Spoken: 'BOO-fay'.
            Q|I've got a sense of déjà vu.|Which did you hear?|déjà vu|day job|dejected|Spoken: 'day-zhah-VOO'.
            L|Could you send me your résumé?|Could you send me your ___?|résumé;resume|Spoken: 'REZ-yoo-may'.
            L|The chef prepared a delicious dessert.|The ___ prepared a delicious dessert.|chef|Spoken: 'shef'.
            L|We met at a café near the station.|We met at a ___ near the station.|café;cafe|Spoken: 'KAF-ay'.
            D|The entrepreneur gave a speech full of clichés.
            D|Crime fiction is my favourite genre.
            D|The chef recommended a dessert from the buffet.
            """),
        A2Listen("place-names", "Tricky place names", "Leicester, Worcester, Edinburgh",
            "Many English place names are not pronounced as they are spelt. Unstressed parts are shortened or disappear: Leicester ('LES-tuh'), Worcester ('WUS-tuh'), Edinburgh ('ED-in-bruh'), Greenwich ('GREN-itch').",
            listOf("Leicester — 'LES-tuh'", "Worcester — 'WUS-tuh'", "Edinburgh — 'ED-in-bruh'", "Greenwich — 'GREN-itch'"), """
            Q|She studies in Leicester.|Which city did you hear?|Leicester|Lancaster|Chester|Spoken: 'LES-tuh'.
            Q|We visited Edinburgh in August.|Which city did you hear?|Edinburgh|Edmonton|Eastbourne|Spoken: 'ED-in-bruh'.
            Q|Greenwich is famous for its observatory.|Which place did you hear?|Greenwich|Greenwood|Green Street|Spoken: 'GREN-itch'.
            Q|He grew up near Worcester.|Which city did you hear?|Worcester|Westminster|Wolverhampton|Spoken: 'WUS-tuh'.
            Q|The ferry goes to Norwich.|Which city did you hear?|Norwich|Northwick|Norway|Spoken: 'NOR-itch'.
            Q|My cousin lives in Gloucester.|Which city did you hear?|Gloucester|Glasgow|Colchester|Spoken: 'GLOS-tuh'.
            L|The conference is in Birmingham.|The conference is in ___.|Birmingham|Spoken: 'BUR-ming-um'.
            L|They moved to Warwick last year.|They moved to ___ last year.|Warwick|Spoken: 'WOR-ick'.
            L|The train to Reading leaves at ten.|The train to ___ leaves at ten.|Reading|Spoken: 'RED-ing'.
            D|We took the train from Edinburgh to Leicester.
            D|Greenwich and Norwich both have silent letters.
            D|My friend teaches at a school near Worcester.
            """),
        A2Listen("syllabic-consonants", "Syllables without vowels", "button, little, garden",
            "In words like button, little and garden, the last syllable often has no clear vowel: 'butt-n', 'litt-l', 'gard-n'. The n or l forms the syllable on its own. Don't listen for a vowel that isn't there.",
            listOf("button — 'butt-n'", "little — 'litt-l'", "garden — 'gard-n'", "bottle — 'bott-l'"), """
            Q|Press the red button.|Which word did you hear?|button|butter|bottom|Spoken: 'butt-n'.
            Q|Just a little sugar.|Which word did you hear?|little|litter|lilt|Spoken: 'litt-l'.
            Q|We sat in the garden.|Which word did you hear?|garden|guarding|gardener|Spoken: 'gard-n'.
            Q|Could you pass the bottle?|Which word did you hear?|bottle|bottom|butler|Spoken: 'bott-l'.
            Q|It's a sudden change.|Which word did you hear?|sudden|sadden|suddenly|Spoken: 'sudd-n'.
            Q|The kettle is boiling.|Which word did you hear?|kettle|cattle|kitten|Spoken: 'kett-l'.
            L|The castle is on a hill.|The ___ is on a hill.|castle|Spoken: 'cass-l'.
            L|I've forgotten the password.|I've ___ the password.|forgotten|Spoken: 'for-gott-n'.
            L|It was a very gentle reminder.|It was a very ___ reminder.|gentle|Spoken: 'gent-l'.
            D|There's a little bottle in the kitchen.
            D|The garden behind the castle is beautiful.
            D|I've forgotten which button to press.
            """),
        A2Listen("nasal-endings", "Final m, n and ng", "sin, sing; ran, rang; some, sun",
            "The final sounds m, n and ng change meaning: sin/sing, ran/rang, some/sun. For m, the lips close; for n, the tongue touches behind the teeth; for ng, the back of the tongue rises and there is no hard g.",
            listOf("sin — sing", "ran — rang", "sum — sun — sung", "thin — thing"), """
            Q|The phone rang twice.|Which word did you hear?|rang|ran|ram|Final ng.
            Q|She ran to the bus.|Which word did you hear?|ran|rang|ram|Final n.
            Q|I need one more thing.|Which word did you hear?|thing|thin|think|Final ng.
            Q|The paper is very thin.|Which word did you hear?|thin|thing|theme|Final n.
            Q|He sang beautifully.|Which word did you hear?|sang|sand|sun|Final ng.
            Q|Can I have some?|Which word did you hear?|some|sun|sung|Final m: lips close.
            L|The song was very long.|The ___ was very long.|song|Final ng.
            L|There's a bang on the door.|There's a ___ on the door.|bang|Final ng.
            L|Add up the total sum.|Add up the total ___.|sum|Final m.
            D|The phone rang while I was running.
            D|Sing the song again, but slowly.
            D|There's one thing I can't understand.
            """),
    )
}
