package com.rithik.englishmastery.core.content.a1

/** Hand-written A1 sentence-construction practice (format: see A1Bank). */
internal object A1SentenceBank {
    val all = listOf(
        "sc-a1-basic" to """
            A|I drink milk every night.
            A|My father reads the newspaper.
            A|We watch TV after dinner.
            A|The baby sleeps in the afternoon.
            A|She makes tea for her mother.
            A|They sell vegetables at the market.
            A|Ravi plays the guitar.
            A|My cousin lives in Canada.
            X|Rice I eat every day.|I eat rice every day.|Subject first, then verb, then object.
            X|Plays my brother cricket.|My brother plays cricket.|Subject first.
            X|I like very much mangoes.|I like mangoes very much.|Object straight after the verb.
            X|My mother cooks very well food.|My mother cooks food very well.;My mother cooks very well.|Verb + object, then 'very well'.
            X|She speaks very well English.|She speaks English very well.|Verb + object, then 'very well'.
            X|Coffee drinks my father.|My father drinks coffee.|Subject first.
            M|Which sentence has the right order?|We buy fruit at the market.|We buy at the market fruit.|Fruit we buy at the market.|Subject → verb → object → place.
            M|Which sentence has the right order?|I meet my friends on Sundays.|I meet on Sundays my friends.|My friends I meet on Sundays.|Subject → verb → object → time.
            M|Which is a complete sentence?|The bus is late.|The late bus.|Is late the bus.|A sentence needs a subject and a verb.
            M|Which is a complete sentence?|My sister works.|My sister in the office.|Works in the office.|Subject + verb.
            T|Put the words in the right order.|eat / we / chapati / for dinner|We eat chapati for dinner.|Subject → verb → object → time.
            T|Put the words in the right order.|walks / to school / my son|My son walks to school.|Subject → verb → place.
        """,
        "sc-a1-subject" to """
            M|What is the subject? 'My little brother loves ice cream.'|My little brother|loves|ice cream|The subject is who the sentence is about.
            M|What is the subject? 'The old bus stopped suddenly.'|The old bus|stopped|suddenly|The subject comes before the verb.
            M|What is the subject? 'Cooking takes a long time.'|Cooking|takes|a long time|An -ing word can be a subject.
            M|What is the predicate? 'Our neighbours have three dogs.'|have three dogs|Our neighbours|three dogs|The predicate starts with the verb.
            M|What is the predicate? 'The children laughed.'|laughed|The children|The|The predicate is the verb and what follows.
            M|Which sentence has no subject?|Is very cold today.|It is very cold today.|The water is very cold today.|'It' is needed as the subject.
            X|My father he works in a factory.|My father works in a factory.|Only one subject.
            X|Is raining.|It is raining.;It's raining.|English needs a subject: it.
            X|Is very hot in Chennai.|It is very hot in Chennai.;It's very hot in Chennai.|Add 'it'.
            X|The children they are playing.|The children are playing.|Only one subject.
            X|Is a good idea.|It is a good idea.;It's a good idea.|Add 'it'.
            X|Very beautiful is your house.|Your house is very beautiful.|Subject first.
            X|My friends they live in Pune.|My friends live in Pune.|Only one subject.
            A|My best friend from college is a doctor.
            A|The new teacher speaks very clearly.
            A|It is very late.
            T|Make the subject longer: add 'little'.|My sister is asleep.|My little sister is asleep.|Adjective inside the subject.
            T|Make the subject longer: add 'from Kerala'.|My friend is a chef.|My friend from Kerala is a chef.|A place phrase inside the subject.
        """,
        "sc-a1-agreement" to """
            F|My grandmother ___ (tell) great stories.|tells|She + -s.
            F|The students ___ (have) an exam today.|have|Plural → have.
            F|Nobody ___ (know) the answer.|knows|'Nobody' is singular.
            F|The news ___ (be) good today.|is|'News' is singular.
            F|My shoes ___ (be) wet.|are|Plural → are.
            F|One of my friends ___ (live) in Delhi.|lives|The subject is 'one' → lives.
            F|Ravi and Sita ___ (work) together.|work|Two people → plural.
            F|Everybody ___ (like) her.|likes|'Everybody' is singular.
            X|My friends lives near the beach.|My friends live near the beach.|Plural → no -s.
            X|The bag of apples are heavy.|The bag of apples is heavy.|The subject is 'the bag'.
            X|Everyone are here.|Everyone is here.|'Everyone' is singular.
            X|My brother and my sister works in Hyderabad.|My brother and my sister work in Hyderabad.|Two people → plural.
            X|The police is coming.|The police are coming.|'Police' is plural.
            X|She don't have a phone.|She doesn't have a phone.;She does not have a phone.|She → doesn't.
            X|There is many cars.|There are many cars.|Plural → are.
            M|Choose the correct sentence.|The people in my office are friendly.|The people in my office is friendly.|The people in my office friendly.|'People' is plural.
            M|Choose the correct sentence.|Each child has a book.|Each child have a book.|Each children has a book.|'Each child' is singular.
            M|Choose the correct sentence.|My jeans are blue.|My jeans is blue.|My jean are blue.|'Jeans' is plural.
            T|Change the subject to 'My parents'.|My father likes tea.|My parents like tea.|Plural → no -s.
            T|Change the subject to 'Everyone'.|The students are happy.|Everyone is happy.|'Everyone' is singular.
        """,
        "sc-a1-questions" to """
            A|Do you have a pen?
            A|Where does your uncle live?
            A|Is your house far from here?
            A|Can you speak Hindi?
            A|What time do you finish work?
            A|Are your parents at home?
            X|Where is living your sister?|Where does your sister live?;Where is your sister living?|Question order: where + does + subject + verb.
            X|What means this word?|What does this word mean?|What + does + subject + mean.
            X|How old you are?|How old are you?|Be before the subject.
            X|Your brother is married?|Is your brother married?|Be first.
            X|Why you didn't come?|Why didn't you come?|Why + didn't + subject + verb.
            X|Can you to help me?|Can you help me?|No 'to' after can.
            T|Make a question with 'where'.|They live in Kochi.|Where do they live?|Where + do + they + live.
            T|Make a question with 'what'.|She wants a new bike.|What does she want?|What + does + she + want.
            T|Make a question with 'when'.|The train arrives at ten.|When does the train arrive?;What time does the train arrive?|When + does + subject + verb.
            T|Make a yes/no question.|There is a hospital near here.|Is there a hospital near here?|Is there...?
            M|Choose the correct question.|How many children do they have?|How many children they have?|How many children have they do?|How many + noun + do + subject + have.
            M|Choose the correct question.|Who is your favourite singer?|Who your favourite singer is?|Who is your favourite singer is?|Who + is + subject.
            M|Choose the correct question.|What are you doing?|What you are doing?|What are doing you?|What + be + subject + verb-ing.
        """,
        "sc-a1-negatives" to """
            A|I don't eat breakfast.
            A|She isn't at home today.
            A|My father can't swim.
            A|We don't have a car.
            A|The shop doesn't open on Sunday.
            X|I not understand.|I don't understand.;I do not understand.|Add don't.
            X|He isn't like coffee.|He doesn't like coffee.;He does not like coffee.|'Like' is an action verb → doesn't.
            X|They aren't live here.|They don't live here.;They do not live here.|Action verb → don't.
            X|She doesn't is a teacher.|She isn't a teacher.;She is not a teacher.|With be, add not.
            X|I can't to come.|I can't come.;I cannot come.|No 'to' after can't.
            X|We don't never go out.|We never go out.;We don't ever go out.|One negative.
            X|It not working.|It isn't working.;It is not working.;It's not working.|Add isn't.
            T|Make it negative.|My brother smokes.|My brother doesn't smoke.;My brother does not smoke.|doesn't + base verb.
            T|Make it negative.|The children are asleep.|The children aren't asleep.;The children are not asleep.|are → aren't.
            T|Make it negative.|I can drive.|I can't drive.;I cannot drive.|can → can't.
            T|Make it negative.|We have time.|We don't have time.;We do not have time.|don't have.
            T|Make it negative.|It is expensive.|It isn't expensive.;It is not expensive.;It's not expensive.|is → isn't.
            M|Choose the correct sentence.|My phone doesn't work.|My phone don't work.|My phone not works.|It → doesn't + base verb.
            M|Choose the correct sentence.|I'm not tired.|I amn't tired.|I don't tired.|I am → I'm not.
        """,
        "sc-a1-and-but" to """
            C|I like tea. My wife likes coffee.|I like tea, but my wife likes coffee.;I like tea but my wife likes coffee.|Different ideas → but.
            C|He is clever. He is funny.|He is clever and funny.;He is clever and he is funny.|Similar ideas → and.
            C|Do you want to walk? Do you want to take a taxi?|Do you want to walk or take a taxi?|A choice → or.
            C|The room is small. It is comfortable.|The room is small, but it is comfortable.;The room is small but comfortable.;The room is small but it is comfortable.|Contrast → but.
            C|We went to the beach. We swam.|We went to the beach and swam.;We went to the beach and we swam.|Two actions → and.
            C|I called him. He didn't answer.|I called him, but he didn't answer.;I called him but he didn't answer.|Unexpected result → but.
            C|You can pay now. You can pay later.|You can pay now or later.;You can pay now or you can pay later.|A choice → or.
            C|My sister is a doctor. My brother is a lawyer.|My sister is a doctor, and my brother is a lawyer.;My sister is a doctor and my brother is a lawyer.|Two facts → and.
            F|Is your car black ___ white?|or|A choice → or.
            F|I want to go, ___ I'm too tired.|but|Contrast → but.
            F|She bought bread ___ milk.|and|Adding → and.
            F|The food was cheap ___ delicious.|and|Two positive ideas → and.
            F|It's sunny, ___ it's cold.|but|Contrast → but.
            M|Choose the best word: 'I can't swim, ___ I love the sea.'|but|and|or|Contrast → but.
            M|Choose the best word: 'Tea ___ coffee?'|or|but|and|A choice → or.
            A|I have a cat and a dog.
            A|The test was easy but long.
            A|Do you prefer rice or chapati?
        """,
        "sc-a1-because-so" to """
            C|She is happy. She got a new job.|She is happy because she got a new job.|Reason → because.
            C|It was hot. We opened the windows.|It was hot, so we opened the windows.;We opened the windows because it was hot.;It was hot so we opened the windows.|Result → so.
            C|He missed the bus. He was late.|He missed the bus, so he was late.;He was late because he missed the bus.;He missed the bus so he was late.|Result → so; reason → because.
            C|I'm learning to cook. I live alone now.|I'm learning to cook because I live alone now.|Reason → because.
            C|The tickets were expensive. We didn't go.|The tickets were expensive, so we didn't go.;We didn't go because the tickets were expensive.;The tickets were expensive so we didn't go.|Result → so.
            C|My phone was dead. I couldn't call you.|My phone was dead, so I couldn't call you.;I couldn't call you because my phone was dead.;My phone was dead so I couldn't call you.|Result → so.
            F|I'm wearing a jacket ___ it's cold.|because|Reason → because.
            F|It's late, ___ let's go home.|so|Result → so.
            F|He went to the doctor ___ he was ill.|because|Reason → because.
            F|The road was closed, ___ we took another way.|so|Result → so.
            F|She can't come ___ she's busy.|because|Reason → because.
            F|I was hungry, ___ I made a sandwich.|so|Result → so.
            X|I was tired, because I slept early.|I was tired, so I slept early.;I slept early because I was tired.|'I was tired' is the reason.
            X|Because it was raining.|We stayed at home because it was raining.;Because it was raining, we stayed at home.|A because-part alone is not a full sentence.
            M|Which sentence is logical?|The shop was closed, so I went home.|The shop was closed because I went home.|I went home, so the shop was closed.|Closed shop → you go home.
            M|Which sentence is logical?|She studied hard because she wanted to pass.|She wanted to pass because she studied hard.|She studied hard, so she wanted to pass.|Wanting to pass is the reason.
            A|We stayed inside because it was raining.
            A|I was thirsty, so I drank some juice.
        """,
        "sc-a1-describe" to """
            A|My grandfather has a long white beard.
            A|It is a small but beautiful town.
            A|She wears a blue cotton saree.
            A|The street is very busy in the evening.
            A|We have a friendly old dog.
            X|I live in a house big.|I live in a big house.|Adjective before the noun.
            X|She has eyes brown.|She has brown eyes.|Adjective before the noun.
            X|The mangoes are sweets.|The mangoes are sweet.|Adjectives never take -s.
            X|He is a very man tall.|He is a very tall man.|very + adjective + noun.
            X|This is a book very interesting.|This is a very interesting book.|very + adjective + noun.
            T|Add the adjective 'quiet'.|I live on a street.|I live on a quiet street.|Adjective before the noun.
            T|Add 'very'.|The tea is hot.|The tea is very hot.|very before the adjective.
            T|Join the sentences.|He has a bike. It is old.|He has an old bike.|Adjective before the noun; old → an.
            T|Join the sentences.|We saw a film. It was funny.|We saw a funny film.|Adjective before the noun.
            M|Choose the best description.|It's a sunny and warm day.|It's a day sunny and warm.|It's a sunnys day.|Adjectives before the noun.
            M|Choose the correct sentence.|My sister has short curly hair.|My sister has hair short curly.|My sister has shorts curly hair.|Adjectives before the noun, no -s.
            M|Which word describes a person?|friendly|quickly|kitchen|'Friendly' is an adjective.
        """,
        "sc-a1-place-time" to """
            A|I work in an office from Monday to Friday.
            A|We visit our grandparents in the village every summer.
            A|My brother studies in the library after class.
            A|They have dinner at a restaurant on Saturdays.
            A|She reads the news on her phone every morning.
            A|On Sundays, we clean the house.
            X|I go every day to the office.|I go to the office every day.;Every day, I go to the office.|Place before time.
            X|She met yesterday her friend.|She met her friend yesterday.;Yesterday, she met her friend.|Object, then time.
            X|We eat at seven dinner.|We eat dinner at seven.|Object, then time.
            X|He plays in the evening football in the park.|He plays football in the park in the evening.;In the evening, he plays football in the park.|Object → place → time.
            X|I bought at the market vegetables.|I bought vegetables at the market.|Object, then place.
            T|Add the place 'at the bus stop'.|I waited for an hour.|I waited at the bus stop for an hour.;I waited for an hour at the bus stop.|Place usually before time.
            T|Add the time 'every morning'.|My mother does yoga in the garden.|My mother does yoga in the garden every morning.;Every morning, my mother does yoga in the garden.|Time at the end or the start.
            T|Add the place 'in Goa'.|We had a holiday last year.|We had a holiday in Goa last year.|Place before time.
            M|Choose the best order.|I have English classes at the institute on Tuesdays.|I have on Tuesdays English classes at the institute.|At the institute I have on Tuesdays English classes.|Object → place → time.
            M|Choose the best order.|She arrived at the airport at midnight.|She arrived at midnight the airport.|At the airport at midnight she arrived.|Place before time.
        """,
        "sc-a1-punctuation" to """
            X|my name is anil.|My name is Anil.|First word and names → capitals.
            X|i am from vizag.|I am from Vizag.;I'm from Vizag.|I and place names → capitals.
            X|we have a holiday in october.|We have a holiday in October.|First word and months → capitals.
            X|she speaks english and hindi.|She speaks English and Hindi.|First word and languages → capitals.
            X|my exam is on friday.|My exam is on Friday.|First word and days → capitals.
            X|ravi and i went to delhi.|Ravi and I went to Delhi.|Names, I and places → capitals.
            X|our teacher, mrs rao, is very kind.|Our teacher, Mrs Rao, is very kind.|First word and names → capitals.
            M|Which sentence is correct?|Are you coming to the party?|Are you coming to the party.|are you coming to the party?|Question → capital + question mark.
            M|Which sentence is correct?|We live in India.|We live in india.|we live in India.|Countries → capitals.
            M|Which sentence is correct?|My birthday is on Monday.|My Birthday is on monday.|my birthday is on Monday.|Capitals: first word and days only.
            M|Which sentence is correct?|What a lovely surprise!|what a lovely surprise!|What a Lovely Surprise.|Exclamation → capital + exclamation mark.
            M|Which word needs a capital letter?|Tuesday|morning|weekend|Days of the week need capitals.
            M|Which word needs a capital letter?|Japanese|language|people|Languages need capitals.
        """,
        "sc-a1-past" to """
            F|Last night we ___ (watch) a film.|watched|Regular verb + -ed.
            F|I ___ (see) Ravi at the market yesterday.|saw|see → saw.
            F|She ___ (buy) a new phone last week.|bought|buy → bought.
            F|We ___ (eat) at a hotel on Sunday.|ate|eat → ate.
            F|They ___ (come) home late.|came|come → came.
            F|He ___ (call) me in the morning.|called|Regular verb + -ed.
            F|My parents ___ (be) in Chennai last month.|were|Plural → were.
            F|I ___ (study) for three hours yesterday.|studied|y → ied.
            X|Yesterday she go to the hospital.|Yesterday she went to the hospital.|go → went.
            X|We buyed some fruit.|We bought some fruit.|buy → bought.
            X|Last week I visit my aunt.|Last week I visited my aunt.|Past → visited.
            X|He eated all the cake.|He ate all the cake.|eat → ate.
            X|They was at the cinema.|They were at the cinema.|They → were.
            T|Change to the past.|I see my friends.|I saw my friends.|see → saw.
            T|Change to the past.|She walks to work.|She walked to work.|Regular → -ed.
            T|Change to the past.|We have a party.|We had a party.|have → had.
            A|We went to the beach last Sunday.
            A|I called my mother yesterday evening.
        """,
    )
}
