package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a2.A2Listen

/** B1 listening-only pronunciation lessons 16–30: connected speech, intonation and tricky spellings. */
internal object B1Pronunciation2 {
    val all = listOf(
        A2Listen("linking-r-w", "Linking with r, w and y sounds", "far away, go on, I agree",
            "When one word ends in a vowel sound and the next starts with a vowel, English adds a small linking sound: 'far away' (far-r-away), 'go on' (go-w-on), 'I agree' (I-y-agree).",
            listOf("far away → far-r-away", "go on → go-w-on", "the end → the-y-end"), """
            Q|The station isn't far away.|What did you hear?|far away|far way|a far way|Linking 'r'. far-r-away.
            Q|Go on, tell me.|What did you hear?|Go on|Gone|Going|Linking 'w': go-w-on.
            Q|I agree with you.|What did you hear?|I agree|I greed|agree|Linking 'y': I-y-agree.
            Q|Where are you?|What did you hear?|Where are|Were|Wear|Linking 'r': where-r-are.
            Q|Do it now.|What did you hear?|Do it|Doing|Did it|Linking 'w': do-w-it.
            Q|See you at the end.|What did you hear?|the end|then|then end|Linking 'y': the-y-end.
            L|My car is over there.|My car is ___ there.|over|Listen for the linking.
            L|Two eggs, please.|___ eggs, please.|Two|Linking 'w': two-w-eggs.
            L|The answer is in the book.|The answer is ___ the book.|in|Linking between the words.
            D|We're going to stay here for an hour.
            D|Go on, I'm all ears.
            D|She lives far away in another area.
            """),
        A2Listen("reduced-forms", "Informal reduced forms", "gonna, wanna, gotta, kinda",
            "In informal speech, people say 'gonna' (going to), 'wanna' (want to), 'gotta' (have got to) and 'kinda' (kind of). You don't need to say them, but you need to understand them.",
            listOf("I'm gonna call her. = I'm going to call her.", "I wanna go home. = I want to go home."), """
            Q|I'm going to call her later.|In fast speech this often sounds like…|I'm gonna call her later.|I'm calling her later.|I can call her later.|'going to' → 'gonna'.
            Q|Do you want to come?|In fast speech this often sounds like…|Do you wanna come?|Do you want come?|Do you come?|'want to' → 'wanna'.
            Q|I've got to go now.|In fast speech this often sounds like…|I gotta go now.|I got go now.|I go now.|'have got to' → 'gotta'.
            Q|It was kind of boring.|What does 'kind of' mean here?|a bit|very|never|'kind of' = a bit, rather.
            Q|What are you going to do?|In fast speech this often sounds like…|Whatcha gonna do?|What you do?|What did you do?|'What are you going to' → 'whatcha gonna'.
            Q|Let me see.|In fast speech this often sounds like…|Lemme see.|Let see.|Let's see.|'Let me' → 'lemme'.
            L|We're going to be late.|We're ___ to be late.|going|Fast speech: 'gonna'.
            L|I want to sleep.|I want ___ sleep.|to|Fast speech: 'wanna'.
            L|You've got to try this.|You've got ___ try this.|to|Fast speech: 'gotta'.
            D|I'm going to tell you something important.
            D|Do you want to watch a film tonight?
            D|We've got to leave in five minutes.
            """),
        A2Listen("question-tags", "Question tags: checking or asking?", "It's cold, isn't it?",
            "When the voice goes down on a question tag, the speaker is sure and just wants agreement. When it goes up, it is a real question — the speaker isn't sure.",
            listOf("It's lovely today, isn't it? ↘ (sure)", "You're coming, aren't you? ↗ (not sure)"), """
            Q|It's a beautiful day, isn't it?|What does the speaker probably want?|Agreement|Information|Permission|A comment about the weather usually expects agreement.
            Q|You haven't seen my keys, have you?|What does the speaker probably want?|Information|Agreement|An apology|A real question about the keys.
            Q|That was a great film, wasn't it?|What does the speaker probably want?|Agreement|Information|A recommendation|Sharing an opinion.
            Q|She's from Kerala, isn't she?|Which question tag did you hear?|isn't she|is she|doesn't she|Positive sentence → negative tag.
            Q|They didn't call, did they?|Which question tag did you hear?|did they|didn't they|do they|Negative sentence → positive tag.
            Q|You can drive, can't you?|Which question tag did you hear?|can't you|can you|don't you|Positive 'can' → 'can't'.
            L|You're coming tonight, aren't you?|You're coming tonight, ___ you?|aren't|Tag for 'you're'.
            L|He works here, doesn't he?|He works here, ___ he?|doesn't|Tag for present simple.
            L|We've met before, haven't we?|We've met before, ___ we?|haven't|Tag for present perfect.
            D|It's terribly humid today, isn't it?
            D|You won't forget, will you?
            D|They've already left, haven't they?
            """),
        A2Listen("choice-list-intonation", "Intonation in lists and choices", "tea or coffee? red, blue and green",
            "In lists, the voice goes up on each item and down on the last: 'red ↗, blue ↗ and green ↘'. In 'or' questions, it goes up on the first choice and down on the last when there are only those options.",
            listOf("Would you like tea ↗ or coffee ↘?", "I need eggs ↗, milk ↗ and bread ↘."), """
            Q|Would you like tea or coffee?|What kind of question is this?|A choice between two things|A yes/no question|Not a question|Up on 'tea', down on 'coffee': choose one.
            Q|We need eggs, milk, bread and butter.|How many things do they need?|four|three|five|eggs, milk, bread, butter.
            Q|Do you want rice or chapati?|What should you answer?|One of the two options|Yes or no|Both|It's a choice question.
            Q|I've been to Delhi, Agra and Jaipur.|Which city was mentioned last?|Jaipur|Agra|Delhi|The voice goes down on the last item.
            Q|Shall we go on Friday, Saturday or Sunday?|How many days are offered?|three|two|four|Friday, Saturday, Sunday.
            Q|Is it red or blue?|What does the speaker want to know?|The colour|If it exists|The size|A choice question.
            L|I play cricket, football and tennis.|I play cricket, football and ___.|tennis|The last item in the list.
            L|Would you prefer the window or the aisle?|Window or ___?|aisle|The second choice.
            L|Bring your passport, ticket and visa.|Bring your passport, ticket and ___.|visa|The last item.
            D|Would you like to sit inside or outside?
            D|I bought apples, oranges, bananas and grapes.
            D|We can go by bus, by train or by car.
            """),
        A2Listen("emotional-intonation", "Hearing feelings in the voice", "surprised, bored, angry or pleased?",
            "The tune of the voice shows feelings. A wide, high tune often shows surprise or excitement; a flat, low tune can show boredom or tiredness; short, strong words can show anger.",
            listOf("Really? ↗↗ (surprised)", "Great. → (bored or sarcastic)"), """
            Q|Really? You got the job? That's amazing!|How does the speaker feel?|Excited|Bored|Angry|The words show excitement and surprise.
            Q|Oh. Another meeting. Great.|How does the speaker feel?|Unhappy or bored|Excited|Grateful|Flat words like 'Great.' here show the opposite.
            Q|I've told you three times. Please stop.|How does the speaker feel?|Annoyed|Pleased|Sad|Repetition and a strong request show annoyance.
            Q|Thank you so much! You didn't have to.|How does the speaker feel?|Grateful|Angry|Worried|'Thank you so much' shows gratitude.
            Q|I'm not sure… maybe… I don't know.|How does the speaker feel?|Uncertain|Confident|Excited|Pauses and 'maybe' show uncertainty.
            Q|Oh no! I've lost my wallet!|How does the speaker feel?|Worried|Relaxed|Bored|'Oh no' shows worry.
            L|What a wonderful surprise!|What a ___ surprise!|wonderful|Excited tone.
            L|I'm so sorry to hear that.|I'm so ___ to hear that.|sorry|Sympathetic tone.
            L|That's absolutely fantastic news!|That's absolutely ___ news!|fantastic|Excited tone.
            D|Oh, that's wonderful news!
            D|I'm really sorry, it was my fault.
            D|Well, I suppose that's fine.
            """),
        A2Listen("thought-groups", "Thought groups and pauses", "Hearing where ideas begin and end",
            "Speakers divide long sentences into small groups of words, with tiny pauses between them. Each group usually has one stressed word. Listening in groups helps you understand long sentences.",
            listOf("When I got home | I made some tea | and went to bed.", "My brother | who lives in Pune | is a doctor."), """
            Q|My sister, who lives in Delhi, is a teacher.|Who is a teacher?|My sister|Someone in Delhi|The speaker|The extra information is in its own thought group.
            Q|If it rains tomorrow, we'll stay at home.|What will happen if it rains?|They'll stay at home.|They'll go out.|They'll go to Delhi.|Condition first, then result.
            Q|After the meeting finished, everyone went for lunch.|When did everyone go for lunch?|After the meeting|Before the meeting|During the meeting|The time clause is the first group.
            Q|The man who called this morning wants to speak to you.|Who wants to speak to you?|The man who called this morning|A man this morning|The speaker|The relative clause belongs to 'the man'.
            Q|Although she was tired, she finished the report.|Did she finish the report?|Yes|No|We don't know.|'Although' shows a contrast.
            Q|Before you leave, please turn off the lights.|When should you turn off the lights?|Before you leave|After you leave|Now|The time clause comes first.
            L|When I was young, I lived in a village.|When I was young, I lived in a ___.|village|Listen in groups.
            L|The book that you lent me was brilliant.|The book that you ___ me was brilliant.|lent|Listen in groups.
            L|As soon as I arrive, I'll call you.|As soon as I ___, I'll call you.|arrive|Listen in groups.
            D|When the film ended, we went for dinner.
            D|The man who repaired our roof lives nearby.
            D|If you have any questions, please ask me.
            """),
        A2Listen("same-spelling", "Same spelling, different sound", "read and read, live and live, lead and lead",
            "Some words have the same spelling but different pronunciation and meaning: read (present) / read (past, like 'red'); live (verb) / live (adjective, like 'five'); lead (to guide) / lead (a metal).",
            listOf("I read every day. / I read it yesterday. (red)", "Where do you live? / a live concert (lyve)"), """
            Q|I read that book last year.|Which sound did you hear in 'read'?|'red' (past)|'reed' (present)|'raid'|Past tense 'read' sounds like 'red'.
            Q|I read the newspaper every morning.|Which sound did you hear in 'read'?|'reed' (present)|'red' (past)|'rid'|Present 'read' sounds like 'reed'.
            Q|We watched a live concert.|What does 'live' mean here?|happening now, not recorded|to have your home|alive|Adjective 'live' rhymes with 'five'.
            Q|They live near the station.|What does 'live' mean here?|to have your home|happening now|alive|Verb 'live' rhymes with 'give'.
            Q|The wind was very strong.|Which meaning of 'wind'?|moving air|to turn something|a watch|'wind' (air) rhymes with 'pinned'.
            Q|Please close the door.|Which meaning of 'close'?|to shut|near|careful|Verb 'close' has a 'z' sound.
            L|She tore her dress on a nail.|She ___ her dress on a nail.|tore|Listen for the past tense.
            L|There was a tear in her eye.|There was a ___ in her eye.|tear|'tear' (crying) rhymes with 'here'.
            L|The shop is very close to my house.|The shop is very ___ to my house.|close|Adjective 'close' has an 's' sound.
            D|I read the news every day, and yesterday I read about you.
            D|They live in Chennai and love live music.
            D|Please close the window; the station is close by.
            """),
        A2Listen("british-american", "British and American pronunciation", "can't, water, schedule",
            "You will hear both British and American English. Some words sound different: can't (British 'cahnt', American 'kant'), water (American 't' often sounds like a soft 'd'), schedule (shed-yool / sked-jool).",
            listOf("water: British 'waw-tuh', American 'wah-der'", "tomato: tom-AH-to / tom-AY-to"), """
            Q|Can I have some water, please?|Which word did you hear?|water|waiter|winter|Both accents: water.
            Q|I can't come tomorrow.|Which word did you hear?|can't|can|cart|Listen for the 't'.
            Q|Let's check the schedule.|Which word did you hear?|schedule|school|shuttle|'schedule' has two common pronunciations.
            Q|It's getting better.|Which word did you hear?|better|bedder|batter|American 't' can sound like a soft 'd'.
            Q|Is this your car?|Which word did you hear?|car|core|care|British: 'r' not pronounced at the end.
            Q|I need a tomato.|Which word did you hear?|tomato|potato|tornado|'tomato' has two common pronunciations.
            L|I'd like a bottle of water.|I'd like a ___ of water.|bottle|Listen for the 't'.
            L|The party starts at eight.|The ___ starts at eight.|party|American 't' can sound soft.
            L|Can you put it in the garage?|Can you put it in the ___?|garage|Different stress in British and American.
            D|I can't find a bottle of water.
            D|The party is later than I thought.
            D|Let's check the timetable for the train.
            """),
        A2Listen("big-numbers", "Large numbers, decimals and fractions", "two point five, three quarters, one lakh",
            "Listen carefully for 'hundred', 'thousand', 'lakh', 'million' and 'point'. In decimals, numbers after 'point' are said one by one: 3.25 = three point two five.",
            listOf("2.5 = two point five", "¾ = three quarters", "1,500 = one thousand five hundred"), """
            Q|The population is about two point five million.|Which number did you hear?|2.5 million|25 million|2.5 thousand|'point' shows a decimal.
            Q|About three quarters of students passed.|Which number did you hear?|3/4|1/3|3/5|'three quarters' = ¾.
            Q|The car costs six lakh rupees.|Which number did you hear?|6,00,000|60,000|6,000|One lakh = one hundred thousand.
            Q|The temperature is thirty-seven point eight.|Which number did you hear?|37.8|378|3.78|'point' shows a decimal.
            Q|It's one thousand two hundred and fifty kilometres.|Which number did you hear?|1,250|12,050|125|Thousand + hundred + fifty.
            Q|Only one in ten people voted.|Which number did you hear?|1 in 10|1 in 100|10 in 1|'one in ten'.
            L|The price rose by one point five per cent.|It rose by one point ___ per cent.|five;5|Listen after 'point'.
            L|Half of the class was absent.|___ of the class was absent.|Half|Listen for the fraction.
            L|The city has fourteen million people.|The city has ___ million people.|fourteen;14|Listen for the number.
            D|About two thirds of the money was spent.
            D|The bill came to one thousand eight hundred rupees.
            D|The average score was seventy-two point five.
            """),
        A2Listen("letters-abbreviations", "Letters and abbreviations", "ATM, CEO, UN and spelling names",
            "Many abbreviations are spelled letter by letter: ATM, CEO, UN, ID. When people spell names, letters that sound similar are easy to confuse: e / i, g / j, m / n, b / v.",
            listOf("ATM, CEO, UN, ID", "G (jee) and J (jay)"), """
            Q|Is there an ATM near here?|Which abbreviation did you hear?|ATM|ETM|ATN|A-T-M.
            Q|She's the CEO of the company.|Which abbreviation did you hear?|CEO|CIO|SEO|C-E-O.
            Q|My name is spelled G-I-R-I.|Which name did you hear?|Giri|Jiri|Geri|G sounds like 'jee'.
            Q|That's J-A-I.|Which name did you hear?|Jai|Gai|Jay|J sounds like 'jay'.
            Q|The code is B-V-M.|Which letters did you hear?|BVM|VBN|BBM|Listen for B and V.
            Q|Please send me the PDF.|Which abbreviation did you hear?|PDF|PTF|BDF|P-D-F.
            L|Please show your ID at the entrance.|Please show your ___ at the entrance.|ID|I-D.
            L|He works for the UN in Geneva.|He works for the ___ in Geneva.|UN|U-N.
            L|My email ends in dot com.|My email ends in dot ___.|com|'dot com'.
            D|Can I see your ID card, please?
            D|The CEO spoke to all the staff.
            D|My name is spelled N-I-S-H-A.
            """),
        A2Listen("sh-ch-j", "SH, CH and J", "ship, chip and jeep",
            "'sh' is a long, soft sound (ship). 'ch' starts with a 't' (chip). 'j' is like 'ch' but with voice (jeep). Listen for the small differences at the start of the word.",
            listOf("ship — chip", "shoes — choose", "cheap — jeep"), """
            Q|chip|Which word did you hear?|chip|ship|sip|'ch' starts with a 't'.
            Q|choose|Which word did you hear?|choose|shoes|juice|'ch' sound: choose.
            Q|jeep|Which word did you hear?|jeep|cheap|sheep|Voiced 'j': jeep.
            Q|wash|Which word did you hear?|wash|watch|wedge|'sh' at the end: wash.
            Q|Please watch carefully.|Which word did you hear?|watch|wash|was|'ch' at the end: watch.
            Q|That's very cheap.|Which word did you hear?|cheap|jeep|sheep|'ch': cheap.
            L|Which shoes should I choose?|Which ___ should I choose?|shoes|'sh': shoes.
            L|I'd like some orange juice.|I'd like some orange ___.|juice|'j': juice.
            L|The chef recommended the fish curry.|The ___ recommended the fish curry.|chef|'chef' starts with 'sh'.
            D|Choose the shoes that you like best.
            D|I watched a show about cheap jewellery.
            D|She washed the dishes in the kitchen.
            """),
        A2Listen("final-consonants", "Final consonants change meaning", "cold or coal? card or car?",
            "Final consonants are often quiet, but they matter. 'Cold' and 'coal', 'card' and 'car', 'mind' and 'mine' are different words. Listen for the very end of the word.",
            listOf("cold — coal", "card — car", "mind — mine", "find — fine"), """
            Q|cold|Which word did you hear?|cold|coal|code|Listen for the final 'd'.
            Q|card|Which word did you hear?|card|car|cart|Listen for the final 'd'.
            Q|bold|Which word did you hear?|bold|bowl|boat|Final 'd': bold.
            Q|mind|Which word did you hear?|mind|mine|mint|Final 'd': mind.
            Q|I can't find my keys.|Which word did you hear?|find|fine|fight|Final 'd': find.
            Q|It's a beautiful old tree.|Which word did you hear?|old|all|hold|Final 'd': old.
            L|I paid by card.|I paid by ___.|card|Final 'd'.
            L|The water in the lake was ice cold.|The water in the lake was ice ___.|cold|Final 'd'.
            L|Do you mind if I sit here?|Do you ___ if I sit here?|mind|Final 'd'.
            D|I can't find my bank card.
            D|It's a cold and windy day.
            D|Never mind, it's fine.
            """),
        A2Listen("ough-spellings", "Tricky spellings: -ough and others", "through, though, tough, cough",
            "English spelling doesn't always show the sound. The letters '-ough' have several sounds: through (oo), though (oh), tough (uff), cough (off), thought (or). Train your ear to connect the sound with the word.",
            listOf("through — though — tough — cough", "thought — bought"), """
            Q|through|Which word did you hear?|through|though|tough|'-ough' as 'oo': through.
            Q|though|Which word did you hear?|though|through|thought|'-ough' as 'oh': though.
            Q|tough|Which word did you hear?|tough|cough|touch|'-ough' as 'uff': tough.
            Q|cough|Which word did you hear?|cough|cuff|cow|'-ough' as 'off': cough.
            Q|I thought it was Monday.|Which word did you hear?|thought|though|taught|'-ought' as 'ort'.
            Q|We had enough food.|Which word did you hear?|enough|a few|any|'-ough' as 'uff'.
            L|We drove through the tunnel.|We drove ___ the tunnel.|through|'oo' sound.
            L|The meat was very tough.|The meat was very ___.|tough|'uff' sound.
            L|I have a bad cough.|I have a bad ___.|cough|'off' sound.
            D|Although it was tough, we got through it.
            D|I thought I had enough money.
            D|She has had a cough for a week.
            """),
        A2Listen("h-sounds", "Hearing the H sound", "heat or eat? hair or air?",
            "The 'h' sound is a soft breath at the start of a word. Some learners drop it, and some add it where it doesn't belong. 'Heat' and 'eat', 'hair' and 'air' are different words.",
            listOf("heat — eat", "hair — air", "hold — old", "hand — and"), """
            Q|heat|Which word did you hear?|heat|eat|hit|With 'h': heat.
            Q|air|Which word did you hear?|air|hair|here|No 'h': air.
            Q|hold|Which word did you hear?|hold|old|hole|With 'h': hold.
            Q|art|Which word did you hear?|art|heart|hat|No 'h': art.
            Q|Can you hear me?|Which word did you hear?|hear|ear|here|With 'h': hear.
            Q|She's very old.|Which word did you hear?|old|hold|cold|No 'h': old.
            L|Hold my hand, please.|___ my hand, please.|Hold|With 'h'.
            L|I need some fresh air.|I need some fresh ___.|air|No 'h'.
            L|He hurt his arm playing cricket.|He hurt his ___ playing cricket.|arm|No 'h' in 'arm'.
            D|Hold on to my hand.
            D|His heart is in the right place.
            D|I hate the heat in the afternoon.
            """),
        A2Listen("pron-review", "Review: hearing B1 English clearly", "Mixed practice with connected speech",
            "This review mixes vowels, stress, weak forms, linking and intonation. Listen to each sentence twice: once for meaning and once for the sounds.",
            listOf("I should've called you.", "Would you like tea ↗ or coffee ↘?"), """
            Q|I should have called you yesterday.|Which form did you hear?|should have called|should call|shouldn't call|Weak 'have' after 'should'.
            Q|We'd already left.|Does 'd mean would or had?|had|would|did|'d + past participle = had.
            Q|The photographer took some great photos.|Where is the stress in 'photographer'?|stress on TO|stress on PHO|stress on GRA|Stress before '-grapher'.
            Q|My office isn't far away from here.|What did you hear?|far away|far way|a far way|Linking 'r'.
            Q|You're coming, aren't you?|Which question tag did you hear?|aren't you|are you|don't you|Tag for 'you're'.
            Q|She caught the bus.|Which word did you hear?|caught|coat|cut|Long 'or' sound.
            L|We need to make a decision.|We need to make a ___.|decision|deCIsion.
            L|I'm going to work late tonight.|I'm going to ___ late tonight.|work|Long central vowel in 'work'.
            L|Did you finish the report?|___ you finish the report?|Did|'didju'.
            D|I thought I'd already told you about it.
            D|Would you like to sit near the window?
            D|We're going to have a great time, aren't we?
            """),
    )
}
