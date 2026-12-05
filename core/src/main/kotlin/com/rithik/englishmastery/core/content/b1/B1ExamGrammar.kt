package com.rithik.englishmastery.core.content.b1

/** B1 examination bank: grammar (never used in lessons). Roughly in order of difficulty. */
internal object B1ExamGrammar {
    const val LINES = """
        F|Deepa ___ (work) at the bank since she left college.|has worked;has been working|Present perfect for a situation that continues to now.
        F|How long ___ you been waiting for the bus?|have|Present perfect continuous question: have + subject + been + -ing.
        F|Your eyes are red. ___ you been crying?|Have|Present perfect continuous for a recent activity with a visible result.
        F|We've ___ (paint) the kitchen all morning, and we're exhausted.|been painting|Present perfect continuous for an activity over a period.
        F|I've ___ (read) three chapters of the novel so far.|read|Present perfect simple for a completed amount.
        F|Kabir has been learning the violin ___ he was seven.|since|since + a point in time.
        F|They've been arguing ___ almost an hour.|for|for + a period of time.
        F|This is the first time I've ___ (fly) on a plane.|flown|'This is the first time' + present perfect.
        F|I haven't heard from Nikhil ___ ages.|for|'for ages' = for a long time.
        F|When we arrived at the cinema, the film ___ (already / start).|had already started|Past perfect for the earlier action.
        F|She was upset because she ___ (lose) her purse earlier that day.|had lost|Past perfect for an action before another past action.
        F|By the time the ambulance arrived, the man ___ (stand) up and walked away.|had stood|Past perfect with 'by the time'.
        F|I didn't recognise Mohan because he ___ (grow) a beard.|had grown|Past perfect explains an earlier change.
        F|After she ___ (finish) her exams, she went on holiday.|had finished;finished|Past perfect (or past simple) after 'after'.
        F|We ___ (walk) for two hours when it started to rain.|had been walking|Past perfect continuous for a longer earlier activity.
        F|When I was a child, my grandmother ___ tell us stories every night.|would;used to|would/used to for past habits.
        F|There ___ to be a cinema in this street, but it closed years ago.|used|'used to' for a past situation that has ended.
        F|___ you use to have long hair?|Did|Question: did + subject + use to.
        F|I ___ to like spicy food, but now I love it.|didn't use;did not use|Negative: didn't use to.
        F|My train ___ (leave) at 6:15 tomorrow, so I need to get up early.|leaves|Present simple for timetables.
        F|I've decided. I ___ (study) medicine at university.|am going to study;'m going to study|'going to' for a decision already made.
        F|Don't worry about the dishes. I ___ do them.|'ll;will|'will' for an offer made at the moment of speaking.
        F|This time tomorrow, we ___ (fly) over the Indian Ocean.|will be flying;'ll be flying|Future continuous for an action in progress at a future time.
        F|I think India ___ (win) the match tonight.|will win;'ll win|'will' for a prediction based on opinion.
        F|If the weather ___ (be) good on Sunday, we'll go trekking.|is|First conditional: if + present, will + verb.
        F|If you leave milk out of the fridge in summer, it ___ (go) sour.|goes|Zero conditional for general truths.
        F|If I ___ (have) more free time, I would learn to dance.|had|Second conditional: if + past.
        F|If I were you, I ___ (talk) to the manager.|would talk;'d talk|Second conditional for advice.
        F|What would you do if you ___ (find) a wallet in the street?|found|Second conditional for an imaginary situation.
        F|She would buy a car if she ___ (can) drive.|could|could = past of can in the second conditional.
        F|___ you hurry, you'll miss the last bus.|Unless|unless = if not.
        F|I'll lend you my bike as long ___ you bring it back tonight.|as|'as long as' = only if.
        F|Take an umbrella in ___ it rains.|case|'in case' = because it might happen.
        F|I'll wait here ___ you come back.|until;till|'until' = up to the time when.
        F|The new bridge ___ (open) by the Chief Minister next month.|will be opened|Future passive: will be + past participle.
        F|English ___ (speak) in many countries around the world.|is spoken|Present passive.
        F|The thieves ___ (catch) by the police last night.|were caught|Past passive.
        F|Three new schools ___ (build) in our district since 2020.|have been built|Present perfect passive.
        F|My car is ___ repaired at the moment, so I'm taking the bus.|being|Present continuous passive: is being + past participle.
        F|The meeting has ___ cancelled because the manager is ill.|been|Present perfect passive: has been + past participle.
        F|This photo was taken ___ my brother.|by|'by' introduces who did the action.
        F|Rahul said that he ___ (feel) tired. (He said, "I feel tired.")|felt|Reported speech: present → past.
        F|She told me she ___ (visit) her aunt the day before. (She said, "I visited my aunt yesterday.")|had visited|Reported speech: past simple → past perfect.
        F|He said he ___ call me later. (He said, "I'll call you later.")|would|Reported speech: will → would.
        F|The doctor told me ___ drink more water.|to|'tell someone to do'.
        F|My father told me ___ to stay out late.|not|'tell someone not to do'.
        F|The officer asked me where I ___ (live).|lived|Reported question: normal word order, tense back.
        F|She asked me ___ I liked my new job.|if;whether|Reported yes/no question: if/whether.
        F|They asked us what time the shop ___ (close).|closed|Reported question: no 'did'.
        F|Could you tell me where the post office ___?|is|Indirect question: subject + verb.
        F|Do you know what time the exhibition ___ (open)?|opens|Indirect question: no 'does'.
        F|I wonder ___ she'll come to the party.|if;whether|'wonder if/whether'.
        F|The woman ___ lives next door is a pilot.|who;that|Defining relative clause for a person.
        F|The laptop ___ I bought last month has stopped working.|that;which|Defining relative clause for a thing.
        F|That's the boy ___ mother teaches at our school.|whose|'whose' for possession.
        F|That's the village ___ my grandparents grew up.|where|'where' for a place.
        F|Mumbai, ___ is India's biggest city, is on the west coast.|which|Non-defining clause for a thing (not 'that').
        F|My cousin Arun, ___ works in Dubai, is visiting us next week.|who|Non-defining clause for a person.
        F|I'll never forget the day ___ I passed my driving test.|when;that|'when' for a time.
        F|You ___ wear a seat belt in a car. It's the law.|must;have to|Obligation.
        F|You ___ bring any food. There will be plenty at the party.|don't have to;do not have to;don't need to;needn't|No obligation.
        F|You ___ smoke in the hospital. It's not allowed.|mustn't;must not;can't;cannot|Prohibition.
        F|We ___ to leave early yesterday because of the storm.|had|Past obligation: had to.
        F|You ___ see a doctor about that cough.|should;ought to|Advice.
        F|You ___ to apologise to her. You were rude.|ought|'ought to' for advice.
        F|He's been working all day. He ___ be tired.|must|must = logical certainty.
        F|That ___ be Priya at the door. She's in Delhi this week.|can't;cannot|can't = logical impossibility.
        F|I'm not sure where Ajay is. He ___ be in the library.|might;may;could|might/may/could = possibility.
        F|I ___ swim when I was five, but I couldn't ride a bike.|could|could = past ability.
        F|After hours of searching, we ___ able to find the hotel.|were|'be able to' for success on one occasion.
        F|I'll ___ able to help you tomorrow.|be|Future ability: will be able to.
        F|My grandfather enjoys ___ (garden) in the early morning.|gardening|enjoy + -ing.
        F|We decided ___ (stay) at home because of the rain.|to stay|decide + to-infinitive.
        F|Would you mind ___ (open) the window?|opening|mind + -ing.
        F|She managed ___ (finish) the report on time.|to finish|manage + to-infinitive.
        F|I'm really looking forward ___ meeting your family.|to|'look forward to' + -ing.
        F|He's not very good ___ remembering names.|at|'good at' + -ing.
        F|Have you finished ___ (pack) your suitcase?|packing|finish + -ing.
        F|They promised ___ (not / tell) anyone.|not to tell|promise + not + to-infinitive.
        F|I'm thinking ___ changing my job.|of;about|'think of/about' + -ing.
        F|My parents let me ___ (stay) out until ten.|stay|let + object + base verb.
        F|The film made me ___ (cry).|cry|make + object + base verb.
        F|I'd like you ___ (help) me with this box.|to help|would like + object + to-infinitive.
        F|I stopped ___ (eat) sugar last year, and I feel much better.|eating|stop + -ing = no longer do.
        F|Please remember ___ (switch) off the lights when you leave.|to switch|remember + to = don't forget a future action.
        F|I'll never forget ___ (see) the Taj Mahal for the first time.|seeing|forget/remember + -ing = memory of the past.
        F|I went to the market ___ buy some vegetables.|to;in order to|Infinitive of purpose.
        F|He spoke slowly so ___ everyone could understand.|that|'so that' + clause for purpose.
        F|The box was ___ heavy for me to lift.|too|too + adjective = more than enough.
        F|Is the water warm ___ to swim in?|enough|adjective + enough.
        F|There aren't ___ plates for all the guests.|enough|enough + noun.
        F|It was ___ a hot day that we stayed indoors.|such|such + a + adjective + noun.
        F|The coffee was ___ strong that I couldn't sleep.|so|so + adjective + that.
        F|This exam was ___ easier than the last one.|much;far;a lot|much/far/a lot + comparative.
        F|The ___ you practise, the better you'll get.|more|'the more…, the better…'.
        F|Delhi isn't ___ crowded as Mumbai, in my opinion.|as;so|not as/so + adjective + as.
        F|This is the most interesting book I've ___ read.|ever|superlative + present perfect + ever.
        F|He drives ___ carefully than his brother.|more|Comparative adverb.
        F|There's very ___ milk left. Can you buy some?|little|little + uncountable = not much.
        F|I've got a ___ friends in Bengaluru, so I'm not lonely.|few|a few + countable = some.
        F|How ___ furniture are you taking to the new flat?|much|much + uncountable noun.
        F|___ of my friends like cricket. They all prefer football.|None|none of = not one.
        F|___ of the two hotels was full, so we had a choice.|Neither|neither of = not one of two.
        F|You can take ___ road. They both go to the station.|either|either = one or the other of two.
        F|Both Anil ___ Sunita passed the test.|and|both… and….
        F|I didn't like the film, and ___ did my sister.|neither;nor|neither/nor + auxiliary + subject.
        F|— I've never been to Kashmir. — Neither ___ I.|have|neither + auxiliary + subject.
        F|You're coming to the wedding, ___ you?|aren't|Question tag: positive sentence → negative tag.
        F|She didn't call you, ___ she?|did|Question tag: negative sentence → positive tag.
        F|Let's go for a walk, ___ we?|shall|Question tag after 'Let's'.
        F|I'm having my hair ___ (cut) tomorrow.|cut|Causative: have + object + past participle.
        F|We had our flat ___ (paint) last month.|painted|Causative for a service done by someone else.
        F|I wish I ___ (live) closer to my office.|lived|wish + past simple for a present wish.
        F|I wish I ___ speak Japanese.|could|wish + could for ability.
        F|___ the rain, we enjoyed the trip.|Despite;In spite of|despite + noun.
        F|___ it was cold, she went swimming.|Although;Even though;Though|although + clause.
        F|He's very rich. ___, he isn't happy.|However|However for contrast between sentences.
        F|___ it was late, we took a taxi.|As;Since;Because|as/since = because.
        F|I missed the bus ___ of the traffic.|because|because of + noun.
        F|He felt ill. ___, he went home early.|Therefore;As a result;So|Result between sentences.
        F|I was ___ (bore) during the lecture.|bored|-ed adjective for a feeling.
        F|The news was really ___ (shock).|shocking|-ing adjective for what causes a feeling.
        F|She's interested ___ photography.|in|interested in.
        F|We're very proud ___ our daughter.|of|proud of.
        F|I'm afraid ___ dogs.|of|afraid of.
        F|Our holiday plans depend ___ my exam results.|on|depend on.
        F|He apologised ___ being late.|for|apologise for.
        F|She succeeded ___ getting a scholarship.|in|succeed in + -ing.
        F|The flight was delayed ___ two hours.|by|by = the amount of difference.
        F|I'll finish the report ___ Friday at the latest.|by|by = not later than.
        F|Our office is closed ___ the holidays.|during;for|during + a period.
        F|We arrived ___ the airport two hours early.|at|arrive at a place/building.
        F|Could you look ___ my cat while I'm away?|after|look after = take care of.
        F|The plane took ___ thirty minutes late.|off|take off = leave the ground.
        F|I need to find ___ what time the bank opens.|out|find out = discover information.
        F|We've run ___ of sugar. Can you get some?|out|run out of = have none left.
        F|Please fill ___ this form and sign it.|in;out|fill in/out = complete a form.
        F|I'm trying to give ___ coffee.|up|give up = stop doing.
        F|Can you turn ___ the music? It's too loud.|down|turn down = reduce volume.
        F|Ravi gets ___ well with his colleagues.|on;along|get on/along with = have a good relationship.
        F|My sister takes ___ my mother. They look identical.|after|take after = look or behave like a parent.
        F|I came ___ an old photo while I was cleaning.|across|come across = find by chance.
        M|Choose the correct sentence about a past experience.|I've visited Jaipur twice.|I've visited Jaipur twice last year.|I visit Jaipur twice already.|No finished time with present perfect.
        M|Which sentence describes a continuing activity?|She's been studying since nine o'clock.|She studied since nine o'clock.|She's studied since nine o'clock yesterday.|Present perfect continuous + since.
        M|"When I got to the station, the train ___." Which is correct?|had left|has left|was leave|Past perfect for an earlier action.
        M|Which sentence is about a past habit that has stopped?|I used to play chess every evening.|I'm used to play chess.|I use to play chess every evening.|used to + base verb.
        M|Which future form is best for a fixed arrangement? 'I ___ the dentist at four tomorrow.'|'m seeing|see|would see|Present continuous for arrangements.
        M|Which sentence is a correct first conditional?|If you miss the train, you'll be late.|If you will miss the train, you're late.|If you missed the train, you'll be late.|if + present, will + verb.
        M|Which sentence is a correct second conditional?|If I won the lottery, I'd travel the world.|If I win the lottery, I'd travel the world.|If I would win the lottery, I travel the world.|if + past, would + verb.
        M|Which sentence has the same meaning as 'If you don't study, you won't pass'?|Unless you study, you won't pass.|Unless you don't study, you won't pass.|Unless you study, you'll pass.|unless = if not.
        M|Which is the correct passive form of 'They make these phones in Chennai'?|These phones are made in Chennai.|These phones made in Chennai.|These phones are make in Chennai.|be + past participle.
        M|Which is the passive of 'Someone stole my bike yesterday'?|My bike was stolen yesterday.|My bike has stolen yesterday.|My bike stole yesterday.|Past passive.
        M|Reported speech: Meera said, "I'm working from home today." Which is correct?|Meera said she was working from home that day.|Meera said she is working from home yesterday.|Meera said I was working from home today.|Change tense, pronoun and time word.
        M|Report the question: "Where do you work?" he asked.|He asked me where I worked.|He asked me where did I work.|He asked me where do you work.|Normal word order in reported questions.
        M|Which indirect question is correct?|Can you tell me how much this costs?|Can you tell me how much does this cost?|Can you tell me how much costs this?|No 'does' in indirect questions.
        M|Which relative pronoun completes 'The man ___ car was stolen called the police'?|whose|who|which|whose = possession.
        M|Which sentence has correct commas for extra information?|My father, who is a teacher, loves cricket.|My father who is a teacher, loves cricket.|My father, that is a teacher, loves cricket.|Non-defining clauses use commas and 'who/which'.
        M|You see a friend with a big smile and a medal. Which is the best guess?|She must have good news.|She can't have good news.|She mustn't have good news.|must = strong deduction.
        M|Which sentence means 'It's not necessary'?|You don't have to bring your passport.|You mustn't bring your passport.|You can't bring your passport.|don't have to = no obligation.
        M|Which sentence gives advice?|You should get more sleep.|You must to get more sleep.|You should to get more sleep.|should + base verb.
        M|"Would you mind ___ quieter?" Which word is correct?|being|to be|be|mind + -ing.
        M|Which sentence is correct after 'suggest'?|She suggested going to the beach.|She suggested to go to the beach.|She suggested us to go to the beach.|suggest + -ing.
        M|Which sentence means 'I don't smoke now'?|I stopped smoking two years ago.|I stopped to smoke two years ago.|I stopped smoke two years ago.|stop + -ing.
        M|Which sentence uses 'too' correctly?|The tea is too hot to drink.|The tea is too much hot to drink.|The tea is hot too to drink.|too + adjective + to.
        M|Which sentence uses 'such' correctly?|It was such a good film that I saw it twice.|It was such good film that I saw it twice.|It was so a good film that I saw it twice.|such + a + adjective + noun.
        M|Which sentence uses 'enough' correctly?|He isn't old enough to drive.|He isn't enough old to drive.|He isn't old enough for drive.|adjective + enough + to.
        M|Which question tag completes 'You've met my sister, ___?'|haven't you|didn't you|aren't you|Tag uses the same auxiliary.
        M|Which sentence means somebody else will repair the roof?|We're having the roof repaired.|We're repairing the roof ourselves.|We have repaired the roof.|Causative have + object + past participle.
        M|Which linker completes 'I went to work ___ feeling ill'?|despite|although|however|despite + -ing/noun.
        M|Which sentence uses 'although' correctly?|Although he trained hard, he lost the race.|Although he trained hard, but he lost the race.|Although training hard, he lost the race, however.|No 'but' after an 'although' clause.
        M|Which adjective describes how you feel?|I'm exhausted after the trip.|I'm exhausting after the trip.|I'm exhaust after the trip.|-ed for feelings.
        M|Which sentence uses 'few' correctly?|Few people came, so the hall looked empty.|Few water was left in the bottle.|A few milk is enough.|few + plural countable noun.
        M|Which sentence about the two options is correct?|Neither of the answers was right.|Neither of the answers weren't right.|Either of the answers wasn't right, neither.|Neither of + singular verb (common in exams).
        X|I am living in Hyderabad since 2018.|I have lived in Hyderabad since 2018.;I have been living in Hyderabad since 2018.;I've lived in Hyderabad since 2018.;I've been living in Hyderabad since 2018.|Present perfect with since.
        X|When I arrived, the guests already left.|When I arrived, the guests had already left.|Past perfect for the earlier action.
        X|My father didn't used to drink coffee.|My father didn't use to drink coffee.|didn't + use to.
        X|If the shop will be closed, we will try the market.|If the shop is closed, we will try the market.;If the shop is closed, we'll try the market.|No 'will' after 'if' in the first conditional.
        X|If I would have a car, I would drive to work.|If I had a car, I would drive to work.;If I had a car, I'd drive to work.|if + past simple in the second conditional.
        X|The letter was wrote by my grandmother.|The letter was written by my grandmother.|Passive needs the past participle.
        X|The new hospital will build next year.|The new hospital will be built next year.|Future passive: will be + past participle.
        X|She told that she was busy.|She said that she was busy.;She told me that she was busy.;She said she was busy.|'say that' or 'tell someone that'.
        X|He asked me where was the station.|He asked me where the station was.|Reported question: subject before verb.
        X|Do you know where does Kiran live?|Do you know where Kiran lives?|No 'does' in an indirect question.
        X|The girl which won the race is my neighbour.|The girl who won the race is my neighbour.;The girl that won the race is my neighbour.|'who/that' for people.
        X|Delhi, that is the capital, is very hot in May.|Delhi, which is the capital, is very hot in May.|No 'that' in non-defining clauses.
        X|You must to show your ticket at the gate.|You must show your ticket at the gate.|No 'to' after 'must'.
        X|We mustn't wear a uniform, so I wear jeans to work.|We don't have to wear a uniform, so I wear jeans to work.|don't have to = no obligation.
        X|I'm looking forward to see you next week.|I'm looking forward to seeing you next week.|look forward to + -ing.
        X|She avoided to answer my question.|She avoided answering my question.|avoid + -ing.
        X|I want that you come with me.|I want you to come with me.|want + object + to-infinitive.
        X|He made me to wait for an hour.|He made me wait for an hour.|make + object + base verb.
        X|I came here for learn English.|I came here to learn English.|Purpose: to + verb.
        X|The bag was enough big for all my clothes.|The bag was big enough for all my clothes.|adjective + enough.
        X|It was so beautiful day that we went to the beach.|It was such a beautiful day that we went to the beach.;It was so beautiful that we went to the beach.|such + a + adjective + noun.
        X|This road is more wider than that one.|This road is wider than that one.;This road is much wider than that one.|Don't use 'more' with -er.
        X|Despite it was expensive, we bought it.|Although it was expensive, we bought it.;Despite the price, we bought it.;Despite it being expensive, we bought it.|despite + noun; although + clause.
        X|I'm very boring in this meeting.|I'm very bored in this meeting.|-ed adjective for your feeling.
        X|I wish I have more time to read.|I wish I had more time to read.|wish + past simple.
        X|She's having her nails paint on Saturday.|She's having her nails painted on Saturday.|Causative: past participle.
        X|There is very few traffic on Sundays.|There is very little traffic on Sundays.|little + uncountable.
        X|He's good in solving problems.|He's good at solving problems.|good at.
        X|It depends of the price.|It depends on the price.|depend on.
        X|You haven't finished yet, haven't you?|You haven't finished yet, have you?|Negative sentence → positive tag.
    """
}
