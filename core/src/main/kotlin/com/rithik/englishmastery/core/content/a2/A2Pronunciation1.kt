package com.rithik.englishmastery.core.content.a2

/** Listening-only pronunciation lessons 1–13: vowels and consonants. */
internal object A2Pronunciation1 {
    val all = listOf(
        A2Listen("ship-sheep", "Short i and long ee", "ship or sheep? live or leave?",
            "The short 'i' in ship is quick and relaxed. The long 'ee' in sheep is longer, and your lips spread like a smile. Changing the sound changes the word.",
            listOf("ship — sheep", "live — leave", "fill — feel", "it — eat"), """
            Q|sheep|Which word did you hear?|sheep|ship|shape|Long 'ee': sheep.
            Q|live|Which word did you hear?|live|leave|life|Short 'i': live.
            Q|feel|Which word did you hear?|feel|fill|fall|Long 'ee': feel.
            Q|bit|Which word did you hear?|bit|beat|bet|Short 'i': bit.
            Q|I want to leave now.|Which word did you hear?|leave|live|love|Long 'ee': leave.
            Q|Can you fill this bottle?|Which word did you hear?|fill|feel|fell|Short 'i': fill.
            L|We sailed on a big ship.|We sailed on a big ___.|ship|Short 'i': ship.
            L|The farmer has fifty sheep.|The farmer has fifty ___.|sheep|Long 'ee': sheep.
            L|Please sit in this seat.|Please sit in this ___.|seat|Long 'ee': seat.
            D|I live in a small city.
            D|Please leave the keys here.
            D|I feel happy when I eat ice cream.
            """),
        A2Listen("cat-cut", "The vowels in cat, cut and cart", "cat, cut and cart sound different",
            "In 'cat' your mouth is open wide and flat. In 'cut' the sound is short and relaxed, from the middle of the mouth. In 'cart' the sound is long and deep.",
            listOf("cat — cut — cart", "hat — hut — heart", "match — much"), """
            Q|cut|Which word did you hear?|cut|cat|cart|Short, relaxed 'u': cut.
            Q|hat|Which word did you hear?|hat|hut|heart|Open, flat 'a': hat.
            Q|heart|Which word did you hear?|heart|hat|hut|Long, deep 'ar': heart.
            Q|much|Which word did you hear?|much|match|march|Short 'u': much.
            Q|My cap is blue.|Which word did you hear?|cap|cup|carp|Open 'a': cap.
            Q|Would you like a cup of tea?|Which word did you hear?|cup|cap|cop|Short 'u': cup.
            L|I bought a new hat.|I bought a new ___.|hat|Open 'a': hat.
            L|The bus was late again.|The ___ was late again.|bus|Short 'u': bus.
            L|They live in a small hut.|They live in a small ___.|hut|Short 'u': hut.
            D|Thank you very much.
            D|My cat is black and white.
            D|I had a cup of coffee after lunch.
            """),
        A2Listen("v-w", "V and W", "very or wary? vet or wet?",
            "For 'v', your top teeth touch your bottom lip. For 'w', your lips make a small circle and your teeth don't touch your lip. Many learners mix them up.",
            listOf("vet — wet", "vest — west", "very — wary", "vine — wine"), """
            Q|wet|Which word did you hear?|wet|vet|bet|'w' with round lips: wet.
            Q|vest|Which word did you hear?|vest|west|best|'v' with teeth on lip: vest.
            Q|wine|Which word did you hear?|wine|vine|fine|'w': wine.
            Q|vet|Which word did you hear?|vet|wet|wait|'v': vet.
            Q|The sun sets in the west.|Which word did you hear?|west|vest|best|'w': west.
            Q|We took the dog to the vet.|Which word did you hear?|vet|wet|net|'v': vet.
            L|It was a very good day.|It was a ___ good day.|very|'v': very.
            L|We waited for twenty minutes.|We ___ for twenty minutes.|waited|'w': waited.
            L|My village has a big well.|My ___ has a big well.|village|'v': village.
            D|We visited a very old village.
            D|What will you wear to the wedding?
            D|The van was waiting in the rain.
            """),
        A2Listen("th", "The two th sounds", "think, this and three",
            "For 'th', put the tip of your tongue lightly between your teeth and blow. In 'think' there's no voice; in 'this' your throat vibrates. Don't change it to 't' or 'd'.",
            listOf("thank — tank", "three — tree", "they — day", "those — doze"), """
            Q|three|Which word did you hear?|three|tree|free|'th' + r: three.
            Q|tank|Which word did you hear?|tank|thank|sank|'t', not 'th': tank.
            Q|they|Which word did you hear?|they|day|thay|Voiced 'th': they.
            Q|thin|Which word did you hear?|thin|tin|fin|'th': thin.
            Q|I think it's a good idea.|Which word did you hear?|think|sink|tink|'th': think.
            Q|There's a big tree in the garden.|Which word did you hear?|tree|three|free|'t': tree.
            L|I have three brothers.|I have ___ brothers.|three;3|'th': three.
            L|Thank you for your help.|___ you for your help.|Thank|'th': thank.
            L|This is my mother.|___ is my mother.|This|Voiced 'th': this.
            D|I think they are at the theatre.
            D|My birthday is on the third of this month.
            D|Both of them thanked their father.
            """),
        A2Listen("ed-endings", "Past -ed endings", "/t/, /d/ and /id/: walked, played, wanted",
            "The -ed ending has three sounds. After sounds like p, k, s, sh, ch it's /t/ (walked). After t and d it's an extra syllable /id/ (wanted, needed). After other sounds it's /d/ (played).",
            listOf("walked = walkt", "played = playd", "wanted = want-id", "needed = need-id"), """
            Q|wanted|How many syllables did you hear?|Two|One|Three|want-ed: the ending is an extra syllable after 't'.
            Q|walked|How many syllables did you hear?|One|Two|Three|walked = 'walkt', one syllable.
            Q|needed|How many syllables did you hear?|Two|One|Three|need-ed: extra syllable after 'd'.
            Q|played|How many syllables did you hear?|One|Two|Three|played = 'playd', one syllable.
            Q|I watched a film last night.|Which word did you hear?|watched|watch|watches|The /t/ ending shows the past: watched.
            Q|We visited our cousins.|Which word did you hear?|visited|visit|visits|visit-ed: the past.
            L|She worked late yesterday.|She ___ late yesterday.|worked|/t/ ending: worked.
            L|They decided to stay.|They ___ to stay.|decided|/id/ ending: decided.
            L|We cleaned the whole house.|We ___ the whole house.|cleaned|/d/ ending: cleaned.
            D|I walked to the shop and bought some bread.
            D|She started a new job last month.
            D|We stayed at home and watched TV.
            """),
        A2Listen("s-endings", "Plural and -s endings", "/s/, /z/ and /iz/: cats, dogs, buses",
            "The -s ending has three sounds. After p, t, k, f it's /s/ (cats). After s, z, sh, ch, j sounds it's an extra syllable /iz/ (buses, watches). After other sounds it's /z/ (dogs).",
            listOf("cats = cat-s", "dogs = dog-z", "buses = bus-iz", "watches = watch-iz"), """
            Q|buses|How many syllables did you hear?|Two|One|Three|bus-es: extra syllable after 's'.
            Q|cats|How many syllables did you hear?|One|Two|Three|cats: one syllable.
            Q|watches|How many syllables did you hear?|Two|One|Three|watch-es: extra syllable after 'ch'.
            Q|books|Which word did you hear?|books|book|booking|The /s/ ending: books.
            Q|She teaches English.|Which word did you hear?|teaches|teach|teacher|teach-es: extra syllable.
            Q|He works in a bank.|Which word did you hear?|works|work|worked|works: present, he.
            L|I need two boxes.|I need two ___.|boxes|box-es: extra syllable.
            L|My sister likes music.|My sister ___ music.|likes|/s/ ending: likes.
            L|He washes his car every Sunday.|He ___ his car every Sunday.|washes|wash-es: extra syllable.
            D|She lives near the bus station.
            D|The shop sells shoes and bags.
            D|He watches the news every evening.
            """),
        A2Listen("z-j", "Z and J", "zoo, not joo; zero, not jero",
            "For 'z', make a buzzing 's' sound: the tongue doesn't touch the roof of the mouth. For 'j', the tongue touches and then releases. Say 'zero', not 'jero'.",
            listOf("zoo — not joo", "zero — not jero", "lazy", "busy", "jam", "June"), """
            Q|zoo|Which word did you hear?|zoo|joo|sue|Buzzing 'z': zoo.
            Q|jam|Which word did you hear?|jam|zam|yam|'j': jam.
            Q|zero|Which word did you hear?|zero|jero|hero|Buzzing 'z': zero.
            Q|June|Which word did you hear?|June|zoon|soon|'j': June.
            Q|The children went to the zoo.|Which word did you hear?|zoo|joo|shoe|'z': zoo.
            Q|I'm very busy today.|Which word did you hear?|busy|bijy|bussy|'busy' has a 'z' sound: bizzy.
            L|My phone number starts with zero.|My phone number starts with ___.|zero;0|'z': zero.
            L|We had jam on our toast.|We had ___ on our toast.|jam|'j': jam.
            L|Please close the zip on your bag.|Please close the ___ on your bag.|zip|'z': zip.
            D|The zoo is closed in June.
            D|He was too lazy to do his homework.
            D|Easy questions are always at the beginning.
            """),
        A2Listen("s-sh", "S and SH", "sea or she? sip or ship?",
            "For 's', your tongue is behind your top teeth and the air is thin. For 'sh', your lips push forward and the sound is wider, like asking someone to be quiet: shhh.",
            listOf("sea — she", "sip — ship", "save — shave", "sort — short"), """
            Q|she|Which word did you hear?|she|sea|see|'sh': she.
            Q|sip|Which word did you hear?|sip|ship|chip|'s': sip.
            Q|shave|Which word did you hear?|shave|save|safe|'sh': shave.
            Q|sort|Which word did you hear?|sort|short|sought|'s': sort.
            Q|The film was very short.|Which word did you hear?|short|sort|shirt|'sh': short.
            Q|We swam in the sea.|Which word did you hear?|sea|she|tea|'s': sea.
            L|I need to save some money.|I need to ___ some money.|save|'s': save.
            L|Please shut the door.|Please ___ the door.|shut|'sh': shut.
            L|She sells fish at the market.|She sells ___ at the market.|fish|'sh': fish.
            D|She sat by the sea.
            D|Please wash the dishes after lunch.
            D|The shop sells shirts and shoes.
            """),
        A2Listen("p-f-b", "P, F and B", "pan, fan and ban",
            "For 'p', close your lips and release a puff of air. For 'b', close your lips but use your voice. For 'f', your top teeth touch your bottom lip and you blow.",
            listOf("pan — fan — ban", "pill — fill — bill", "pine — fine"), """
            Q|fan|Which word did you hear?|fan|pan|ban|'f' with teeth on lip: fan.
            Q|pill|Which word did you hear?|pill|fill|bill|'p' with a puff of air: pill.
            Q|bill|Which word did you hear?|bill|pill|fill|'b' with voice: bill.
            Q|fine|Which word did you hear?|fine|pine|vine|'f': fine.
            Q|Can I have the bill, please?|Which word did you hear?|bill|pill|fill|'b': bill.
            Q|Turn on the fan. It's hot.|Which word did you hear?|fan|pan|van|'f': fan.
            L|Take this pill after dinner.|Take this ___ after dinner.|pill|'p': pill.
            L|I'm fine, thank you.|I'm ___, thank you.|fine|'f': fine.
            L|Put the pan on the stove.|Put the ___ on the stove.|pan|'p': pan.
            D|Please pay the bill before Friday.
            D|My father bought a new phone.
            D|Put the food in the fridge.
            """),
        A2Listen("silent-letters", "Silent letters", "Letters you write but don't say",
            "Many English words have letters you don't pronounce: the 'k' in know, the 'b' in climb, the 'w' in write, the 'l' in walk and the 'h' in hour.",
            listOf("know (no k sound)", "climb (no b sound)", "write (no w sound)", "hour (no h sound)"), """
            Q|knife|Which first sound did you hear?|n|k|kn|The 'k' in knife is silent.
            Q|write|Which word did you hear?|write|white|wait|The 'w' in write is silent: 'rite'.
            Q|hour|Does 'hour' start with an 'h' sound?|No|Yes|Sometimes|The 'h' in hour is silent: 'our'.
            Q|I know the answer.|Which word did you hear?|know|now|knee|'know' sounds like 'no'.
            Q|Let's climb the hill.|Which word did you hear?|climb|clean|claim|The 'b' in climb is silent.
            Q|Can you walk faster?|Which word did you hear?|walk|work|woke|The 'l' in walk is silent: 'wawk'.
            L|I'll be back in an hour.|I'll be back in an ___.|hour|Silent 'h': hour.
            L|Please write your name here.|Please ___ your name here.|write|Silent 'w': write.
            L|She hurt her knee.|She hurt her ___.|knee|Silent 'k': knee.
            D|I know how to write an email.
            D|We walked for an hour.
            D|He climbed the wall with a knife in his bag.
            """),
        A2Listen("schwa", "The weak sound 'uh'", "The schwa: the most common sound in English",
            "In many words, unstressed vowels become a short, weak 'uh' sound called schwa: about = uh-BOUT, banana = buh-NAH-nuh, doctor = DOC-tuh.",
            listOf("about = uh-bout", "banana = buh-nah-nuh", "doctor = doc-tuh", "today = tuh-day"), """
            Q|about|Which part of 'about' is strong?|bout|a|both equally|uh-BOUT: the first 'a' is weak.
            Q|banana|Which part of 'banana' is strong?|na (the middle)|ba (the first)|na (the last)|buh-NAH-nuh: only the middle is strong.
            Q|doctor|How does the end of 'doctor' sound?|Weak, like 'tuh'|Strong, like 'tor'|Silent|DOC-tuh: the ending is weak.
            Q|today|Which part of 'today' is strong?|day|to|both equally|tuh-DAY.
            Q|Can I have a glass of water?|Which phrase did you hear?|a glass of water|the glass of water|glasses of water|'a' and 'of' are weak: uh glass uv water.
            Q|My sister is a teacher.|Which word did you hear?|teacher|teachers|teaching|TEA-chuh: the ending is weak.
            L|I'll see you tomorrow.|I'll see you ___.|tomorrow|tuh-MOR-oh.
            L|She works in a hospital.|She works in a ___.|hospital|HOS-pi-tuhl.
            L|We had a problem with the computer.|We had a problem with the ___.|computer|cuhm-PEW-tuh.
            D|My mother is a doctor.
            D|We arrived at the station at seven.
            D|I'd like a cup of tea and a banana.
            """),
        A2Listen("clusters", "Consonant clusters", "school, not ischool; street, not sitreet",
            "Some English words start with two or three consonants together: school, street, spring. Don't add a vowel before or between them. Say 'school', not 'ischool' or 'sakool'.",
            listOf("school", "station", "street", "spring", "spoon"), """
            Q|school|How many syllables did you hear?|One|Two|Three|'school' is one syllable: no extra vowel.
            Q|street|How many syllables did you hear?|One|Two|Three|'street' is one syllable.
            Q|station|Which word did you hear?|station|estation|sitation|No vowel before 'st': station.
            Q|spring|How many syllables did you hear?|One|Two|Three|'spring' is one syllable.
            Q|I walk to school every day.|Which word did you hear?|school|cool|scool|'school' starts with 'sk'.
            Q|Turn left at the end of the street.|Which word did you hear?|street|treat|seat|'street' starts with 'str'.
            L|Can I have a spoon, please?|Can I have a ___, please?|spoon|'sp' at the start: spoon.
            L|The train leaves from the station at six.|The train leaves from the ___ at six.|station|'st' at the start: station.
            L|Please speak slowly.|Please ___ slowly.|speak|'sp' at the start: speak.
            D|The school is on the next street.
            D|Spring is my favourite season.
            D|Please stop at the station.
            """),
        A2Listen("homophones", "Words that sound the same", "Homophones: same sound, different spelling",
            "Some words sound exactly the same but have different spellings and meanings: there/their/they're, two/too/to, buy/by, hear/here. Context tells you which one it is.",
            listOf("there — their — they're", "two — too — to", "buy — by", "hear — here"), """
            Q|I'd like to buy a new phone.|Which spelling fits?|buy|by|bye|'buy' = pay money for something.
            Q|Their house is near the park.|Which spelling fits?|Their|There|They're|'their' = belonging to them.
            Q|I have two sisters.|Which spelling fits?|two|too|to|'two' = the number 2.
            Q|Can you hear the music?|Which spelling fits?|hear|here|hair|'hear' = with your ears.
            Q|The weather is nice today.|Which spelling fits?|weather|whether|wetter|'weather' = rain, sun, wind.
            Q|I ate an apple.|Which word sounds the same as 'ate'?|eight|eat|it|'ate' and 'eight' sound the same.
            L|Please come here at five.|Please come ___ at five.|here|'here' = this place.
            L|It's too hot today.|It's ___ hot today.|too|'too' = more than you want.
            L|I want to know the answer.|I want to ___ the answer.|know|'know', not 'no'.
            D|They're waiting for their friends over there.
            D|I went to the shop to buy two bottles of water.
            D|I can't hear you from here.
            """),
    )
}
