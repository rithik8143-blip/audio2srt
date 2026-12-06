package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B2 listening-only pronunciation lessons 16–30: intonation, emphasis and fast speech. */
internal object B2Pronunciation2 {
    val all = listOf(
        A2Listen("fall-rise", "The fall-rise: polite doubt", "'It's good… but' — the tune that hints at more",
            "A fall-rise tune at the end of a phrase often signals that the speaker has a reservation: 'The food was nice…' (but the service wasn't). Listen for an unfinished feeling, and for 'but' that may follow.",
            listOf("The food was nice… (but)", "I like him… (but)", "In theory, yes… (but)"), """
            Q|The hotel was clean… but very noisy.|What does the speaker think of the hotel?|Partly positive, with a problem|Completely positive|Completely negative|'Clean… but' shows a reservation.
            Q|In theory, it's a good idea.|What does 'in theory' suggest?|It may not work in practice.|It definitely works.|It's a bad idea.|'In theory' with a fall-rise hints at doubt.
            Q|Well, he's very friendly.|What might the speaker be hinting?|He has some weaknesses too.|He's perfect.|He's unfriendly.|Praising only one quality suggests more.
            Q|The first half was brilliant.|What does the speaker imply about the second half?|It wasn't as good.|It was even better.|It was cancelled.|Stressing 'first half' implies a contrast.
            Q|I'd like to help, but I'm really busy this week.|What does the speaker mean?|She probably can't help.|She will definitely help.|She doesn't want to help ever.|'I'd like to… but' introduces refusal.
            Q|Technically, you're right.|What does 'technically' suggest?|There's a reason the point doesn't fully apply.|He's completely right.|He's completely wrong.|'Technically' introduces a reservation.
            L|It's not bad, I suppose.|It's not bad, I ___.|suppose|'I suppose' adds reluctance.
            L|The price is reasonable, at least.|The price is reasonable, at ___.|least|'At least' suggests other things aren't.
            L|Well, it's certainly different.|Well, it's certainly ___.|different|Often a polite way to avoid praise.
            D|The design is lovely, but it isn't very practical.
            D|In principle, I agree with you.
            D|She's very clever, but she doesn't listen.
            """),
        A2Listen("echo-questions", "Echo questions and surprise", "You did what? She's where?",
            "Echo questions repeat part of what someone said, with a rising tune, to show surprise or to check: 'I'm moving to Iceland.' — 'You're moving where?' The question word is strongly stressed.",
            listOf("You're moving where?", "She paid how much?", "He said what?"), """
            Q|— I've bought a horse. — You've bought a what?|What is the second speaker showing?|Surprise|Agreement|Boredom|An echo question shows surprise.
            Q|— It cost fifty thousand. — It cost how much?|Which word is stressed in the echo question?|how much|cost|it|The question word carries the stress.
            Q|— I'm going to Antarctica. — You're going where?|What does the second speaker want?|To express surprise or check the place|To give directions|To refuse|An echo question about the place.
            Q|— She quit her job. — She did what?|How does the second speaker feel?|Surprised|Pleased|Angry with the first speaker|'She did what?' shows surprise.
            Q|— We're meeting at five a.m. — At five a.m.? Seriously?|What does the second speaker think?|The time is surprisingly early.|The time is perfect.|The meeting is cancelled.|'Seriously?' adds disbelief.
            Q|— I've already finished. — You've finished already?|What surprises the speaker?|How quickly it was done|That it wasn't done|That it was late|The speaker is surprised by the speed.
            L|— He's moving to Canada. — He's moving where?|He's moving ___?|where|The question word replaces the place.
            L|— I ate twelve samosas. — You ate how many?|You ate how ___?|many|The question word replaces the number.
            L|— She met the Prime Minister. — She met who?|She met ___?|who|The question word replaces the person.
            D|You did what? I don't believe it.
            D|She paid how much for that bag?
            D|They're getting married when?
            """),
        A2Listen("polite-intonation", "Polite or abrupt?", "How tune and extra words change politeness",
            "The same request can sound polite or rude depending on words and tune. A flat, falling 'Sit down.' sounds like an order; 'Would you like to sit down?' with a rise sounds kind. Listen for softening words: just, possibly, I was wondering.",
            listOf("Sit down. (order)", "Would you like to sit down? (polite)", "I was wondering if you could help."), """
            Q|Close the window.|How does this sound?|Direct, like an order|Very polite|Like a question|An imperative with no softening.
            Q|I was wondering if you could possibly close the window.|How does this sound?|Very polite|Rude|Angry|'Wondering' and 'possibly' soften it.
            Q|Would you mind waiting a moment?|How does this sound?|Polite|Rude|Impatient|'Would you mind' is polite.
            Q|Wait.|How does this sound?|Abrupt|Polite|Friendly|One word, no softening.
            Q|Could you just check this for me?|What does 'just' do here?|Makes the request sound smaller and politer|Makes it urgent|Makes it rude|'Just' minimises the request.
            Q|I'm afraid that won't be possible.|What is the speaker doing?|Refusing politely|Agreeing enthusiastically|Asking a question|'I'm afraid' softens a refusal.
            L|Would it be possible to change the date?|Would it be ___ to change the date?|possible|A formal, polite request.
            L|Sorry to bother you, but could I ask something?|Sorry to ___ you, but could I ask something?|bother|A polite opening.
            L|Do you think you could turn it down a little?|Do you think you could turn it down a ___?|little|'A little' softens the request.
            D|I was wondering if I could leave a bit early today.
            D|Would you mind sending it again?
            D|Sorry to interrupt, but could I just add something?
            """),
        A2Listen("sarcastic-tone", "Hearing sarcasm in speech", "When the words and the meaning don't match",
            "Sarcasm often uses very positive words in a negative situation, sometimes with an exaggerated or flat tone. Ask: does the situation match the words? If not, the speaker probably means the opposite.",
            listOf("Oh, great. (it isn't)", "Lovely weather! (in a storm)", "Thanks a lot. (annoyed)"), """
            Q|My car broke down again. Great. Just great.|What does the speaker mean?|It's terrible.|It's wonderful.|It's not important.|Positive words, negative situation.
            Q|Oh, thanks a lot for eating the last piece of cake.|How does the speaker feel?|Annoyed|Grateful|Hungry and happy|'Thanks a lot' is sarcastic here.
            Q|What a wonderful day for a picnic, said Ravi, as the rain poured down.|Is Ravi sincere?|No, he's being sarcastic.|Yes, he loves rain.|He's asking a question.|The rain contradicts his words.
            Q|You've won the prize? That's brilliant! Well done!|Is this sarcastic?|No, it's genuine praise.|Yes, she's jealous.|Yes, she's angry.|Positive words in a positive situation.
            Q|Oh, of course, I'd love to work this weekend. I had nothing planned.|What does the speaker really mean?|She doesn't want to work this weekend.|She's excited to work.|She has no plans at all.|Exaggerated enthusiasm signals sarcasm.
            Q|Nice of you to finally show up.|What is the speaker suggesting?|The other person is very late.|The other person is early.|She's happy to wait.|'Finally' shows annoyance.
            L|Oh, perfect. Now the internet's stopped working.|Oh, ___. Now the internet's stopped working.|perfect|Sarcastic: nothing is perfect.
            L|Yeah, because that worked so well last time.|Yeah, because that worked so ___ last time.|well|Sarcastic: it didn't work.
            L|Well, that was a great idea.|Well, that was a great ___.|idea|After a failure, this is sarcastic.
            D|Oh brilliant, another traffic jam.
            D|Thanks so much for reminding me at midnight.
            D|What a surprise — he's late again.
            """),
        A2Listen("emphatic-do", "Emphatic do and emphasis", "I do like it! She did call!",
            "In positive sentences, speakers add a stressed do, does or did for emphasis or contrast: 'I do like your cooking!' (even if you think I don't). The auxiliary is strongly stressed.",
            listOf("I do like it.", "She did call you.", "He does work hard."), """
            Q|— You don't like my cooking. — I do like it!|Why does the speaker use 'do'?|To insist, contradicting the other person|To ask a question|To make it negative|Emphatic 'do' contradicts.
            Q|I did send the email; I promise.|What does 'did' emphasise?|That the action really happened|That it happened long ago|That it didn't happen|Stressed 'did' insists.
            Q|He does work hard, even if it doesn't look like it.|Which word is stressed?|does|work|hard|The auxiliary carries the emphasis.
            Q|Do come in!|What does 'do' add here?|Warmth and encouragement|Anger|A question|Emphatic 'do' in invitations is warm.
            Q|I don't speak French, but I do speak a little Spanish.|What does 'do' show?|Contrast with the first part|Uncertainty|A past action|'Do' contrasts French and Spanish.
            Q|She did say she'd be late.|What is the speaker doing?|Reminding someone she said it|Asking if she said it|Saying she didn't say it|Stressed 'did' confirms it.
            L|I do apologise for the delay.|I ___ apologise for the delay.|do|A formal, emphatic apology.
            L|We did try to warn you.|We ___ try to warn you.|did|Emphasis on the past effort.
            L|It does seem a bit expensive.|It ___ seem a bit expensive.|does|Emphasis on agreement.
            D|I do understand how you feel.
            D|They did enjoy the trip, despite the rain.
            D|Do sit down and make yourself comfortable.
            """),
        A2Listen("cleft-stress", "Stress in cleft sentences", "What I need is… It was Priya who…",
            "Cleft sentences divide information to focus on one part: 'What I need is a holiday.' 'It was Priya who called.' The focused part gets the main stress. Listen for it.",
            listOf("What I need is a HOLiday.", "It was PRIya who called.", "The thing is, I'm TIRED."), """
            Q|What I really need is a long holiday.|What is the focus?|a long holiday|what I need|really|The focus comes after 'is'.
            Q|It was Priya who found the mistake.|Who found the mistake?|Priya|the speaker|nobody|'It was… who' focuses on Priya.
            Q|The thing that annoys me is the noise.|What annoys the speaker?|the noise|the thing|everything|The focus is 'the noise'.
            Q|It wasn't the price that worried me; it was the quality.|What worried the speaker?|the quality|the price|nothing|Contrast between price and quality.
            Q|What she did was call the manager directly.|What action is in focus?|calling the manager|doing something|waiting|'What she did was…' focuses on the action.
            Q|All I want is some peace and quiet.|What does the speaker want?|only peace and quiet|everything|a new house|'All I want is' means 'the only thing'.
            L|What surprised me most was his honesty.|What surprised me most was his ___.|honesty|The focus after 'was'.
            L|It was in Mumbai that we first met.|It was in ___ that we first met.|Mumbai|The place is in focus.
            L|The reason I called is to apologise.|The reason I called is to ___.|apologise;apologize|The purpose is in focus.
            D|What I don't understand is why he left.
            D|It was my sister who taught me to swim.
            D|The problem is that nobody told us.
            """),
        A2Listen("spoken-asides", "Asides and side comments", "Extra information said quickly and quietly",
            "Speakers often add asides — extra comments in the middle of a sentence — said faster and lower: 'My brother — who, by the way, never cooks — made dinner.' Follow the main sentence and treat the aside as extra.",
            listOf("My boss — who's lovely, by the way — said yes.", "The meeting, as usual, started late."), """
            Q|My neighbour, who's a doctor by the way, helped us.|What is the main information?|The neighbour helped them.|The neighbour is a doctor.|The speaker is a doctor.|'Who's a doctor' is the aside.
            Q|The train — and this always happens — was late again.|What is the aside?|and this always happens|the train was late|again|The aside interrupts the main sentence.
            Q|The film, which I'd been waiting months to see, was disappointing.|What was the film like?|Disappointing|Exciting|Long-awaited and excellent|The main clause: 'the film was disappointing'.
            Q|Our teacher, believe it or not, cancelled the exam.|What happened?|The teacher cancelled the exam.|The teacher believed something.|The exam was difficult.|'Believe it or not' is an aside.
            Q|Rahul — you remember Rahul from college — is getting married.|Who is getting married?|Rahul|The speaker|Someone from college the speaker doesn't know|The main sentence: Rahul is getting married.
            Q|The hotel, to be fair, was quite cheap.|What does 'to be fair' introduce?|A positive point balancing criticism|A complaint|A question|'To be fair' adds balance.
            L|The meeting, as usual, went on far too long.|The meeting, as ___, went on far too long.|usual|An aside commenting on the meeting.
            L|My phone — I've had it for six years — finally died.|My phone finally ___.|died|The main verb after the aside.
            L|The answer, I'm afraid, is no.|The answer, I'm ___, is no.|afraid|A softening aside.
            D|The museum, which was free, was surprisingly empty.
            D|My aunt — she's eighty, you know — still runs every day.
            D|The decision, in my opinion, was a mistake.
            """),
        A2Listen("approximate-numbers", "Approximate numbers", "just over, roughly, nearly, getting on for",
            "Speakers often give numbers approximately: 'just under a thousand', 'roughly half', 'getting on for fifty'. Listen for the approximating phrase — it tells you whether the real number is higher or lower.",
            listOf("just over a hundred (101–110)", "just under a thousand (990–999)", "getting on for fifty (nearly 50)", "roughly a third"), """
            Q|Just over two hundred people came.|How many people came?|A little more than 200|A little less than 200|Exactly 200|'Just over' means slightly more.
            Q|It costs just under ten thousand.|How much does it cost?|A little less than 10,000|More than 10,000|Exactly 10,000|'Just under' means slightly less.
            Q|He's getting on for sixty.|How old is he?|Nearly sixty|Over sixty|Exactly sixty|'Getting on for' means approaching.
            Q|Roughly a third of students passed.|What proportion passed?|About 33%|Exactly 30%|About 75%|'Roughly' means approximately.
            Q|Well over a million people watched.|How many watched?|Much more than a million|Slightly fewer than a million|Exactly a million|'Well over' means much more.
            Q|The journey takes the best part of a day.|How long is the journey?|Most of a day|Exactly one day|A few hours|'The best part of' means most of.
            L|Prices have risen by around fifteen per cent.|Prices have risen by ___ fifteen per cent.|around|An approximating word.
            L|There were upwards of five hundred guests.|There were ___ of five hundred guests.|upwards|'Upwards of' means more than.
            L|It'll take a couple of hours, give or take.|It'll take a couple of hours, give or ___.|take|'Give or take' means approximately.
            D|Just under half the population lives in cities.
            D|The project took the best part of a year.
            D|Well over a thousand people signed the petition.
            """),
        A2Listen("fillers-hesitation", "Fillers and hesitation", "um, well, you know, sort of, I mean",
            "Natural speech is full of fillers that give speakers time to think: um, er, well, you know, sort of, I mean, like. They carry little meaning. Learn to ignore them and focus on the content words.",
            listOf("Well, um, I sort of think…", "I mean, you know, it's complicated."), """
            Q|Well, um, I think we should, er, probably wait.|What does the speaker suggest?|Waiting|Leaving now|Cancelling|Ignore the fillers: 'we should probably wait'.
            Q|It was, you know, sort of disappointing.|How was it?|Disappointing|Wonderful|Boring but good|The content word is 'disappointing'.
            Q|I mean, it's not that I don't like him, it's just, well, he's always late.|What is the speaker's problem with him?|He's always late.|She doesn't like him.|He's rude.|After the fillers: 'he's always late'.
            Q|So, like, we got there and, um, the shop was closed.|What happened?|The shop was closed.|They bought something.|They got lost.|Content: 'we got there and the shop was closed'.
            Q|Er, I'm not, um, entirely sure, actually.|How certain is the speaker?|Not sure|Very sure|Completely certain|'Not entirely sure'.
            Q|Basically, what happened was, er, the system crashed.|What happened?|The system crashed.|Someone left.|The meeting started.|'Basically' and 'er' are fillers.
            L|Well, I guess, um, it depends on the price.|It depends on the ___.|price|Focus on content words.
            L|It's kind of, you know, complicated.|It's kind of ___.|complicated|Ignore 'you know'.
            L|So, er, the meeting's been moved to Thursday.|The meeting's been moved to ___.|Thursday|The key information.
            D|Well, I suppose it depends on the weather.
            D|I mean, it wasn't bad, but it wasn't great either.
            D|Basically, we need more time.
            """),
        A2Listen("th-connected", "Th in fast speech", "in the, on the, and then, with them",
            "In fast speech, 'th' after n, l or s often merges with the previous sound: 'in the' sounds like 'in-nuh', 'all the' like 'all-luh', 'is this' like 'iss-iss'. The word 'the' is still there.",
            listOf("in the → 'in-nuh'", "on the → 'on-nuh'", "all the → 'all-luh'", "is this → 'iz-zis'"), """
            Q|It's in the kitchen.|Which did you hear?|in the kitchen|in a kitchen|in kitchen|'in the' merges: 'in-nuh'.
            Q|Put it on the table.|Which did you hear?|on the table|on a table|on table|'on the' merges.
            Q|All the tickets are sold.|Which did you hear?|All the tickets|All tickets|All of tickets|'all the' merges.
            Q|Is this yours?|Which did you hear?|Is this|Is it|Is there|'is this' merges.
            Q|And then we left.|Which did you hear?|And then|And when|In them|'and then' merges.
            Q|I went with them.|Which did you hear?|with them|with him|with then|'with them' — 'th' sounds link.
            L|Meet me at the end of the street.|Meet me at the ___ of the street.|end|'the end of the' links smoothly.
            L|Is that the right answer?|Is that the right ___?|answer|'is that the' merges.
            L|Turn left at the corner.|Turn left at the ___.|corner|'at the' becomes very weak.
            D|All the books on the shelf are in the wrong order.
            D|Is this the one with the blue cover?
            D|And then all the lights went out.
            """),
        A2Listen("light-dark-l", "Light L and dark L", "leaf, feel; light, little",
            "English has two kinds of L. Before a vowel, it is light and clear: leaf, light. At the end of a word or before a consonant, it is dark, almost like a short 'oo': feel, milk, people. Recognise both as L.",
            listOf("light L: leaf, lake, believe", "dark L: feel, milk, people", "little: light L then dark L"), """
            Q|Can I have some milk?|Which word did you hear?|milk|mink|meek|Dark L before k.
            Q|I feel much better.|Which word did you hear?|feel|fear|feed|Dark L at the end.
            Q|There are too many people.|Which word did you hear?|people|peoples|pupil|Dark L at the end.
            Q|The lake is beautiful.|Which word did you hear?|lake|rake|make|Light L before a vowel.
            Q|Fill the glass, please.|Which word did you hear?|fill|feel|fit|Dark L at the end.
            Q|She told me everything.|Which word did you hear?|told|toad|toed|Dark L before d.
            L|The film was really long.|The ___ was really long.|film|Dark L before m.
            L|Please call me later.|Please ___ me later.|call|Dark L at the end.
            L|The children played in the field.|The children played in the ___.|field|Dark L before d.
            D|The little girl spilled the milk.
            D|I feel tired, but I'll finish the file.
            D|Please call all the people on the list.
            """),
        A2Listen("t-sounds", "The many sounds of T", "water, button, last night",
            "T changes in natural speech. Between vowels in American English it often sounds like a soft d (water, better). Before n it may be a catch in the throat (button). At word ends before a consonant, it can almost disappear (last night).",
            listOf("water — 'wah-der' (American)", "button — 'buh-n'", "last night — 'las' night'", "get it — 'geddit'"), """
            Q|Could I have some water?|Which word did you hear?|water|waiter|wander|T may sound soft.
            Q|That's much better.|Which word did you hear?|better|bed|bitter|T between vowels.
            Q|I saw her last night.|Which did you hear?|last night|lass night|last light|The first t almost disappears.
            Q|Just a minute.|Which did you hear?|just a minute|justice minute|just in it|T links to 'a'.
            Q|Let me get it.|Which did you hear?|get it|get in|get eat|'get it' sounds like 'geddit'.
            Q|I want to go.|Which did you hear?|want to|won't|went to|'want to' often becomes 'wanna'.
            L|It's not a lot of money.|It's not a ___ of money.|lot|'not a lot' links smoothly.
            L|What time does it start?|What time does it ___?|start|Final t may be very short.
            L|Put it on the table.|Put it on the ___.|table|'put it' sounds like 'puddit'.
            D|I'll get it in a minute.
            D|It's better to wait until tomorrow.
            D|I bought a lot of water last night.
            """),
        A2Listen("weak-endings", "Weak word endings", "-ous, -age, -ate, -ment",
            "Common endings are usually unstressed and weak: famous ('FAY-mus'), village ('VIL-ij'), chocolate ('CHOK-lut'), government ('GUV-ern-ment'). Don't expect the spelling — the ending is short and quick.",
            listOf("famous — 'FAY-mus'", "village — 'VIL-ij'", "private — 'PRY-vut'", "development — weak '-ment'"), """
            Q|She's a famous writer.|Which word did you hear?|famous|famish|fame us|Weak ending: '-mus'.
            Q|They live in a small village.|Which word did you hear?|village|villa|villain|Weak ending: '-ij'.
            Q|This is a private meeting.|Which word did you hear?|private|pirate|privet|Weak ending: '-vut'.
            Q|We need more detailed information.|Which word did you hear?|information|formation|informing|Weak '-tion'.
            Q|It was a serious accident.|Which word did you hear?|serious|series|serial|Weak ending: '-ius'.
            Q|There's a shortage of water.|Which word did you hear?|shortage|short age|shorter|Weak ending: '-ij'.
            L|The government announced new rules.|The ___ announced new rules.|government|Weak ending: '-ment'.
            L|It was a very generous offer.|It was a very ___ offer.|generous|Weak ending: '-us'.
            L|Please send me a separate invoice.|Please send me a ___ invoice.|separate|Weak ending as an adjective: '-rut'.
            D|The famous actor grew up in a small village.
            D|It's a serious shortage of affordable housing.
            D|The government made a generous offer.
            """),
        A2Listen("ed-adjectives", "Adjectives ending in -ed", "learned, naked, wicked, beloved",
            "Some adjectives ending in -ed are pronounced with an extra syllable /ɪd/, unlike verbs: a learned professor (LUR-nid), naked, wicked, rugged, beloved. Some change with meaning: aged forty (one syllable) but an aged man (two).",
            listOf("learned (adjective) — 'LUR-nid'", "wicked — 'WIK-id'", "naked — 'NAY-kid'", "an aged man — 'AY-jid'"), """
            Q|He's a learned professor.|How is 'learned' pronounced here?|Two syllables: lur-nid|One syllable: lurnd|Three syllables|As an adjective meaning 'wise', it has two syllables.
            Q|I learned a lot today.|How is 'learned' pronounced here?|One syllable: lurnd|Two syllables: lur-nid|Three syllables|As a verb, one syllable.
            Q|The story has a wicked witch.|Which word did you hear?|wicked|wick|ticked|Two syllables: WIK-id.
            Q|The trees were naked in winter.|Which word did you hear?|naked|necked|knocked|Two syllables: NAY-kid.
            Q|They walked along the rugged coast.|Which word did you hear?|rugged|rugs|ragged|Two syllables: RUG-id.
            Q|It was her beloved dog.|Which word did you hear?|beloved|believed|be loved|Three syllables: be-LUV-id.
            L|She cared for her aged parents.|She cared for her ___ parents.|aged|Adjective: AY-jid.
            L|My cousin is a very crooked businessman.|My cousin is a very ___ businessman.|crooked|Adjective: KROOK-id.
            L|He was a dogged and determined player.|He was a ___ and determined player.|dogged|Adjective: DOG-id.
            D|The wicked king had a crooked smile.
            D|The learned old man lived on the rugged coast.
            D|She looked after her beloved, aged mother.
            """),
        A2Listen("pron-review-b2", "Review: hearing B2 English clearly", "Mixed practice in connected speech, stress and tone",
            "This review mixes the B2 pronunciation skills: linking, lost sounds, weak forms, stress for new information and contrast, and tone of voice. Listen for meaning first, then for detail.",
            listOf("You should've told me.", "It wasn't the price; it was the quality.", "Oh, great. (sarcastic)"), """
            Q|You should've asked her first.|Which did you hear?|should've|should|shouldn't|Reduced modal perfect.
            Q|It wasn't Tuesday; it was Thursday.|Which word is most stressed in the second part?|Thursday|was|it|Contrastive stress.
            Q|Oh, wonderful. The lift's broken again.|How does the speaker feel?|Annoyed|Delighted|Surprised in a good way|Sarcasm.
            Q|The weather's lovely… in the mornings.|What does the speaker imply?|The weather isn't lovely all day.|The weather is perfect.|It rains in the morning.|A reservation.
            Q|The breakdown happened on the motorway.|Is 'breakdown' a noun or a verb?|noun|verb|adjective|Stress on the first part: noun.
            Q|She's moving where?|What is the speaker showing?|Surprise|Agreement|Indifference|An echo question.
            L|It's a comfortable chair.|It's a ___ chair.|comfortable|Lost syllable: 'comf-ta-ble'.
            L|Tell him I'll call back.|Tell ___ I'll call back.|him|Hidden pronoun.
            L|What I need is a break.|What I need is a ___.|break|Cleft focus.
            D|What I really need is a comfortable bed.
            D|You could've told me it wasn't Thursday.
            D|I do understand, but I'd rather wait.
            """),
    )
}
