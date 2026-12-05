package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening-only pronunciation lessons 1–15: vowels, diphthongs and stress patterns. */
internal object B1Pronunciation1 {
    val all = listOf(
        A2Listen("pool-pull", "Long oo and short oo", "pool or pull? fool or full?",
            "The long 'oo' in pool is longer, with rounded, tight lips. The short sound in pull is quick and relaxed. Many words with 'oo' in the spelling use the short sound: book, good, foot.",
            listOf("pool — pull", "fool — full", "Luke — look", "suit — soot"), """
            Q|pool|Which word did you hear?|pool|pull|pole|Long 'oo': pool.
            Q|full|Which word did you hear?|full|fool|fall|Short sound: full.
            Q|look|Which word did you hear?|look|Luke|lock|Short sound: look.
            Q|food|Which word did you hear?|food|foot|feed|Long 'oo': food.
            Q|Don't be a fool.|Which word did you hear?|fool|full|fill|Long 'oo': fool.
            Q|Could you pull the door?|Which word did you hear?|pull|pool|pole|Short sound: pull.
            L|The children are swimming in the pool.|The children are swimming in the ___.|pool|Long 'oo'.
            L|I've read the whole book.|I've read the whole ___.|book|Short sound in book.
            L|He hurt his foot playing football.|He hurt his ___.|foot|Short sound in foot.
            D|The swimming pool is full of children.
            D|Look at the moon tonight.
            D|I took my good shoes to the wedding.
            """),
        A2Listen("caught-coat", "The vowels in cot, caught and coat", "cot, caught and coat sound different",
            "'Cot' has a short, open 'o'. 'Caught' has a long 'or' sound. 'Coat' has a moving sound that goes from 'o' to 'u'. Listen for the length and movement of the vowel.",
            listOf("cot — caught — coat", "not — nought — note", "walk — woke"), """
            Q|coat|Which word did you hear?|coat|caught|cot|Moving 'oh-u' sound: coat.
            Q|caught|Which word did you hear?|caught|coat|cut|Long 'or': caught.
            Q|walk|Which word did you hear?|walk|woke|work|Long 'or': walk.
            Q|note|Which word did you hear?|note|not|nut|Moving sound: note.
            Q|I woke up at six.|Which word did you hear?|woke|walk|week|Moving sound: woke.
            Q|We bought a new sofa.|Which word did you hear?|bought|boat|bat|Long 'or': bought.
            L|Put on your coat; it's cold.|Put on your ___; it's cold.|coat|Moving vowel.
            L|The police caught the thief.|The police ___ the thief.|caught|Long 'or'.
            L|Leave a note on the table.|Leave a ___ on the table.|note|Moving vowel.
            D|We walked along the road to the boat.
            D|I bought a warm coat in the sale.
            D|The dog caught the ball and brought it back.
            """),
        A2Listen("bird-bed-bad", "The vowels in bird, bed and bad", "word, ward or wed?",
            "The vowel in 'bird', 'work' and 'learn' is long and central, with relaxed lips. It is different from the short 'e' in 'bed' and the open 'a' in 'bad'.",
            listOf("bird — bed — bad", "word — ward", "heard — head", "turn — ten"), """
            Q|heard|Which word did you hear?|heard|head|hard|Long central vowel: heard.
            Q|work|Which word did you hear?|work|walk|wake|Long central vowel: work.
            Q|bed|Which word did you hear?|bed|bird|bad|Short 'e': bed.
            Q|first|Which word did you hear?|first|fast|feast|Long central vowel: first.
            Q|She turned left.|Which word did you hear?|turned|tend|tanned|Long central vowel: turned.
            Q|My head hurts.|Which word did you hear?|head|heard|hard|Short 'e': head.
            L|I'm learning German.|I'm ___ German.|learning|Long central vowel.
            L|It was the worst day of my life.|It was the ___ day of my life.|worst|Long central vowel.
            L|She works as a nurse.|She works as a ___.|nurse|Long central vowel.
            D|The early bird catches the worm.
            D|I heard every word she said.
            D|It's her turn to work this weekend.
            """),
        A2Listen("diphthongs", "Sounds that move: buy, bay and boy", "Vowels that glide from one sound to another",
            "Some English vowels move: 'buy' (ah-ee), 'bay' (eh-ee) and 'boy' (aw-ee). If the vowel doesn't move, the word can sound different. Listen for the glide at the end.",
            listOf("buy — bay — boy", "tie — tay — toy", "file — fail — foil"), """
            Q|boy|Which word did you hear?|boy|buy|bay|'aw-ee': boy.
            Q|fail|Which word did you hear?|fail|file|fell|'eh-ee': fail.
            Q|time|Which word did you hear?|time|tame|team|'ah-ee': time.
            Q|toy|Which word did you hear?|toy|tie|tea|'aw-ee': toy.
            Q|Wrap it in foil.|Which word did you hear?|foil|file|fail|'aw-ee': foil.
            Q|The train is late.|Which word did you hear?|late|light|let|'eh-ee': late.
            L|The boy is playing with a new toy.|The ___ is playing with a new toy.|boy|'aw-ee'.
            L|I'd like to buy a bike.|I'd like to ___ a bike.|buy|'ah-ee'.
            L|Please wait by the gate.|Please ___ by the gate.|wait|'eh-ee'.
            D|The boy made a noise with his new toy.
            D|I'll buy a pair of white trainers.
            D|Please wait here until the train arrives.
            """),
        A2Listen("here-hair", "here, hair and her", "Sounds with 'r' in the spelling",
            "In many accents, the 'r' at the end of a word is not pronounced. The vowel tells you the word: 'here' (ee-uh), 'hair' (eh-uh), 'her' (long central vowel).",
            listOf("here — hair — her", "beer — bear", "fear — fair — fur"), """
            Q|hair|Which word did you hear?|hair|here|her|'eh-uh': hair.
            Q|fear|Which word did you hear?|fear|fair|fur|'ee-uh': fear.
            Q|bear|Which word did you hear?|bear|beer|bar|'eh-uh': bear.
            Q|her|Which word did you hear?|her|hair|here|Long central vowel: her.
            Q|Sit near the window.|Which word did you hear?|near|nor|now|'ee-uh': near.
            Q|It's not fair!|Which word did you hear?|fair|fear|far|'eh-uh': fair.
            L|She has long, dark hair.|She has long, dark ___.|hair|'eh-uh'.
            L|Come over here, please.|Come over ___, please.|here|'ee-uh'.
            L|Where are my keys?|___ are my keys?|Where|'eh-uh'.
            D|Is there a chair near the stairs?
            D|I've been here for a year.
            D|Her hair is very long and dark.
            """),
        A2Listen("noun-verb-stress", "Stress in nouns and verbs", "a REcord or to reCORD?",
            "Some two-syllable words change stress: the noun is stressed on the first syllable and the verb on the second. REcord (noun) — reCORD (verb), PREsent — preSENT.",
            listOf("a REcord — to reCORD", "a PREsent — to preSENT", "an OBject — to obJECT"), """
            Q|Please record the meeting.|Is 'record' a noun or a verb here?|verb — reCORD|noun — REcord|adjective|Stress on the second syllable: verb.
            Q|She broke the world record.|Is 'record' a noun or a verb here?|noun — REcord|verb — reCORD|adjective|Stress on the first syllable: noun.
            Q|They will present the prizes.|Is 'present' a noun or a verb here?|verb — preSENT|noun — PREsent|adjective|Stress on the second syllable: verb.
            Q|Exports have increased.|Where is the stress in 'increased'?|stress on CREASED|stress on IN|equal stress|The verb is stressed on the second syllable.
            Q|There was an increase in prices.|Where is the stress in 'increase'?|stress on IN|stress on CREASE|equal stress|The noun is stressed on the first syllable.
            Q|I object to that idea.|Where is the stress in 'object'?|stress on JECT|stress on OB|equal stress|The verb is stressed on the second syllable.
            L|We need a permit to park here.|We need a ___ to park here.|permit|Noun: PERmit.
            L|The company will export rice.|The company will ___ rice.|export|Verb: exPORT.
            L|Thank you for the lovely present.|Thank you for the lovely ___.|present|Noun: PREsent.
            D|They will record the concert for a new record.
            D|Our main export is tea, and we export it to Europe.
            D|I'd like to present you with this present.
            """),
        A2Listen("compound-stress", "Stress in compound nouns", "a GREENhouse or a green HOUSE?",
            "In compound nouns, the first part is usually stressed: BUS stop, BOOKshop, HAIRcut. If the second word is stressed, it is often an adjective + noun: a green HOUSE (a house that is green).",
            listOf("a GREENhouse — a green HOUSE", "a BLACKboard — a black BOARD", "a TOOTHbrush"), """
            Q|greenhouse|Which part is stressed?|stress on GREEN|stress on HOUSE|both equally|Compound noun: first part stressed.
            Q|bus stop|Which part is stressed?|stress on BUS|stress on STOP|both equally|Compound noun: first part stressed.
            Q|We keep tomatoes in the greenhouse.|Did you hear 'greenhouse' (for plants) or 'green house' (a house painted green)?|greenhouse (for plants)|green house (painted green)|neither|Stress on GREEN: a building for plants.
            Q|They live in the green house on the corner.|Did you hear 'greenhouse' (for plants) or 'green house' (a house painted green)?|green house (painted green)|greenhouse (for plants)|neither|Stress on HOUSE: a house that is green.
            Q|I need a new toothbrush.|Which part is stressed in 'toothbrush'?|stress on TOOTH|stress on BRUSH|both equally|Compound noun: first part stressed.
            Q|There's a car park behind the shop.|Which part is stressed in 'car park'?|stress on CAR|stress on PARK|both equally|Compound noun: first part stressed.
            L|I bought it at the bookshop.|I bought it at the ___.|bookshop|BOOKshop.
            L|Where's the post office?|Where's the ___ office?|post|POST office.
            L|I'm getting a haircut on Saturday.|I'm getting a ___ on Saturday.|haircut|HAIRcut.
            D|Meet me at the bus stop near the bookshop.
            D|The washing machine is in the bathroom.
            D|I left my sunglasses in the waiting room.
            """),
        A2Listen("suffix-stress", "Stress in word families", "PHOtograph, phoTOgraphy, photoGRAPHic",
            "When you add an ending, the stress can move. Endings like -ity, -ic, -ian and -tion pull the stress to the syllable just before them: eLECtric — elecTRIcity — elecTRIcian.",
            listOf("PHOtograph — phoTOgraphy — photoGRAPHic", "ECOnomy — ecoNOmic", "eLECtric — elecTRIcian"), """
            Q|photography|Where is the stress?|stress on TO|stress on PHO|stress on GRA|Stress before '-graphy': phoTOgraphy.
            Q|photographic|Where is the stress?|stress on GRAPH|stress on PHO|stress on TO|Stress before '-ic': photoGRAPHic.
            Q|economic|Where is the stress?|stress on NO|stress on CO|stress on ECO|Stress before '-ic': ecoNOmic.
            Q|electrician|Where is the stress?|stress on TRI|stress on LEC|stress on EL|Stress before '-ian': elecTRIcian.
            Q|ability|Where is the stress?|stress on BIL|stress on A|stress on LI|Stress before '-ity': aBILity.
            Q|politics|Where is the stress?|stress on PO|stress on LI|stress on TICS|'Politics' is stressed on the first syllable.
            L|She studies photography at college.|She studies ___ at college.|photography|phoTOgraphy.
            L|The country has serious economic problems.|The country has serious ___ problems.|economic|ecoNOmic.
            L|We called an electrician to fix the lights.|We called an ___.|electrician|elecTRIcian.
            D|The photographer took a photograph of the politician.
            D|Electricity is expensive in this area.
            D|The economy is the main political issue.
            """),
        A2Listen("tion-stress", "Long words ending in -tion", "Stress just before -tion",
            "In words ending in -tion and -sion, the stress is almost always on the syllable just before the ending: inforMAtion, examiNAtion, deCIsion, eduCAtion.",
            listOf("inforMAtion", "examiNAtion", "deCIsion"), """
            Q|information|Where is the stress?|stress on MA|stress on IN|stress on FOR|Stress before '-tion'.
            Q|decision|Where is the stress?|stress on CI|stress on DE|stress on SION|Stress before '-sion'.
            Q|education|Where is the stress?|stress on CA|stress on ED|stress on DU|Stress before '-tion'.
            Q|communication|Where is the stress?|stress on CA|stress on MU|stress on COM|Stress before '-tion'.
            Q|We need more information.|Which word did you hear?|information|formation|invitation|inforMAtion.
            Q|She received an invitation.|Which word did you hear?|invitation|information|imitation|inviTAtion.
            L|The final examination is in June.|The final ___ is in June.|examination|examiNAtion.
            L|It was a difficult decision.|It was a difficult ___.|decision|deCIsion.
            L|Pollution is a big problem in cities.|___ is a big problem in cities.|Pollution|polLUtion.
            D|Education is the key to a better future.
            D|The organisation made an important decision.
            D|Thank you for the invitation to the celebration.
            """),
        A2Listen("contrastive-stress", "Stress for contrast and correction", "I said BLUE, not black",
            "Speakers put extra stress on a word to correct someone or show a contrast. The stressed word tells you what is important or new.",
            listOf("I wanted the BLUE one, not the black one.", "I didn't say SHE did it."), """
            Q|I wanted the blue shirt, not the black one.|Which word has extra stress?|blue|shirt|wanted|The contrast is blue vs black.
            Q|No, I live in Pune, not Mumbai.|Which word has extra stress?|Pune|live|No|The correction is the city.
            Q|I didn't take your pen; I borrowed it.|Which word has extra stress?|borrowed|pen|didn't|The contrast is take vs borrowed.
            Q|The meeting is on Tuesday, not Thursday.|Which word has extra stress?|Tuesday|meeting|not|The correction is the day.
            Q|It's my book, not yours.|Which word has extra stress?|my|book|not|The contrast is my vs yours.
            Q|I said fifty, not fifteen.|Which word has extra stress?|fifty|said|not|The correction is the number.
            L|I asked for tea, not coffee.|I asked for ___, not coffee.|tea|'tea' is stressed for contrast.
            L|She's the manager, not the assistant.|She's the ___, not the assistant.|manager|'manager' is stressed.
            L|We're leaving tomorrow, not today.|We're leaving ___, not today.|tomorrow|'tomorrow' is stressed.
            D|I ordered a small pizza, not a large one.
            D|He's my cousin, not my brother.
            D|The train leaves at ten, not at eleven.
            """),
        A2Listen("sentence-meaning", "Stress changes meaning", "One sentence, many meanings",
            "The same sentence can mean different things depending on which word is stressed. 'I didn't say he stole it' means something different with stress on 'I', 'say' or 'he'.",
            listOf("I didn't say HE took it (someone else did).", "I didn't SAY he took it (I only thought it)."), """
            Q|I didn't say he took the money.|If the stress is on 'I', what is the meaning?|Someone else said it.|He took something else.|I only thought it.|Stress on 'I': not me — someone else said it.
            Q|I didn't say he took the money.|If the stress is on 'he', what is the meaning?|Someone else took it.|I didn't say it.|He borrowed it.|Stress on 'he': a different person took it.
            Q|I didn't say he took the money.|If the stress is on 'money', what is the meaning?|He took something else.|Someone else took it.|I didn't say it.|Stress on 'money': it was something else.
            Q|Are you going to the party tonight?|If the stress is on 'tonight', what does the speaker want to know?|Whether it's tonight or another time|Who is going|Where the party is|The stressed word shows the focus of the question.
            Q|She bought a new car.|If the stress is on 'new', what is the speaker emphasising?|It's new, not second-hand.|It's a car, not a bike.|She bought it herself.|Stress on 'new'.
            Q|We need to leave now.|If the stress is on 'now', what is the speaker emphasising?|We must leave immediately.|We, not others, must leave.|We need to stay.|Stress on 'now' means urgency.
            L|I never said that.|I ___ said that.|never|Strong stress on 'never'.
            L|You're coming with us, aren't you?|You're ___ with us, aren't you?|coming|Listen for the main verb.
            L|That's my seat.|That's ___ seat.|my|Stress on 'my' for contrast.
            D|I really didn't mean to hurt you.
            D|We have to finish this today.
            D|She's the one who called the police.
            """),
        A2Listen("weak-auxiliaries", "Weak forms of have, was and were", "Hearing small words in fast speech",
            "In natural speech, auxiliary verbs are often weak: 'have' sounds like 'uv', 'was' like 'wuz', 'were' like 'wuh'. They are quick, but they change the grammar, so listen carefully.",
            listOf("I should have called. (should-uv)", "They were waiting. (they-wuh)"), """
            Q|They were waiting for the bus.|Which word did you hear?|were|are|was|Weak 'were'.
            Q|She was working late.|Which word did you hear?|was|is|has|Weak 'was'.
            Q|We have finished the project.|Which form did you hear?|have finished|finished|are finished|Weak 'have'.
            Q|He has been ill all week.|Which form did you hear?|has been|is|was|Weak 'has'.
            Q|I should have called you.|Which form did you hear?|should have|should|shouldn't|'should have' sounds like 'should-uv'.
            Q|What were you doing?|Which word did you hear?|were|are|was|Weak 'were'.
            L|They had already left.|They ___ already left.|had|Weak 'had'.
            L|Where have you been?|Where ___ you been?|have|Weak 'have'.
            L|I was going to call you.|I ___ going to call you.|was|Weak 'was'.
            D|Where were you when I called?
            D|We had already eaten when they arrived.
            D|She has lived here for ten years.
            """),
        A2Listen("contracted-d", "The short 'd: would or had?", "I'd, you'd, she'd in fast speech",
            "'d can mean 'would' or 'had'. Listen to what comes next: 'I'd like', 'I'd go' (would + base verb); 'I'd finished', 'I'd been' (had + past participle); 'You'd better' (had).",
            listOf("I'd like a coffee. (would)", "I'd already eaten. (had)"), """
            Q|I'd like a cup of tea.|Does 'd mean would or had?|would|had|did|'d + base verb (like) = would.
            Q|She'd already gone home.|Does 'd mean would or had?|had|would|did|'d + past participle (gone) = had.
            Q|We'd love to come.|Does 'd mean would or had?|would|had|did|'d + base verb (love) = would.
            Q|He'd never seen snow before.|Does 'd mean would or had?|had|would|did|'d + past participle (seen) = had.
            Q|You'd better hurry.|Does 'd mean would or had?|had|would|did|'You'd better' = you had better.
            Q|If I won, I'd buy a house.|Does 'd mean would or had?|would|had|did|Second conditional: would + base verb.
            L|I'd rather stay at home.|I'd ___ stay at home.|rather|'I'd rather' = I would rather.
            L|They'd finished dinner when we arrived.|They'd ___ dinner when we arrived.|finished|had + past participle.
            L|She said she'd call me later.|She said she'd ___ me later.|call|would + base verb.
            D|I'd like to book a table for two.
            D|We'd already bought the tickets.
            D|You'd better take an umbrella.
            """),
        A2Listen("elision", "Disappearing sounds", "next week, last night, I don't know",
            "In fast speech, some sounds disappear, especially 't' and 'd' between other consonants: next week (nex week), last night (las night), I don't know (I dunno). The meaning stays the same.",
            listOf("next week → nex week", "last night → las night", "handbag → hanbag"), """
            Q|next week|What did you hear?|next week|neck week|nice week|The 't' in 'next' almost disappears.
            Q|last night|What did you hear?|last night|lass night|less night|The 't' in 'last' almost disappears.
            Q|I don't know.|What did you hear?|I don't know.|I do now.|I'd know.|The 't' and the vowel are very short.
            Q|She left the room.|What did you hear?|left|lift|leave|The 't' is very short before 'the'.
            Q|We must go.|What did you hear?|must go|mustn't go|mass go|The 't' in 'must' almost disappears.
            Q|I bought a handbag.|What did you hear?|handbag|hand back|hang bag|The 'd' in 'hand' disappears.
            L|I'll see you next Monday.|I'll see you ___ Monday.|next|The 't' disappears.
            L|What did you do last weekend?|What did you do ___ weekend?|last|The 't' disappears.
            L|She's the best student in the class.|She's the ___ student.|best|The 't' disappears.
            D|I'll call you next week.
            D|We stayed out late last night.
            D|I just don't know what to do.
            """),
        A2Listen("assimilation", "Sounds that join and change", "would you → wouldju, ten boys → tem boys",
            "When words join, sounds can change. 'Would you' often sounds like 'wouldju', 'did you' like 'didju', 'don't you' like 'doncha'. Recognising these helps you understand fast speech.",
            listOf("Would you → wouldju", "Did you → didju", "Got you → gotcha"), """
            Q|Would you like some tea?|What did you hear?|Would you|Wood you|Would|'Would you' joins into 'wouldju'.
            Q|Did you see that?|What did you hear?|Did you|Do you|Did|'Did you' joins into 'didju'.
            Q|Don't you think so?|What did you hear?|Don't you|Do you|Didn't you|'Don't you' joins into 'doncha'.
            Q|What do you want?|What did you hear?|What do you|What did you|Why do you|'What do you' can sound like 'whaddaya'.
            Q|Could you help me?|What did you hear?|Could you|Can you|Would you|'Could you' joins into 'couldju'.
            Q|Nice to meet you.|What did you hear?|meet you|meat|meeting|'meet you' joins into 'meechu'.
            L|Would you mind closing the door?|___ you mind closing the door?|Would|'wouldju'.
            L|Did you finish your homework?|___ you finish your homework?|Did|'didju'.
            L|I'll let you know tomorrow.|I'll let you ___ tomorrow.|know|'letcha know'.
            D|Would you like to share a taxi to the airport?
            D|Did you get my message?
            D|Can't you hear me?
            """),
    )
}
