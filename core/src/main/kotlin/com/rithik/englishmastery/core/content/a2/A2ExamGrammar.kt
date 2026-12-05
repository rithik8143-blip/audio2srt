package com.rithik.englishmastery.core.content.a2

/** A2 examination bank: grammar (never used in lessons). */
internal object A2ExamGrammar {
    const val LINES = """
        F|Last year we ___ (travel) to Kashmir for the first time.|travelled;traveled|Past simple with 'last year'.
        F|I ___ (not / see) Ravi at the party yesterday.|didn't see;did not see|didn't + base verb.
        F|What time ___ you get home last night?|did|Past simple question: did + subject + verb.
        F|She ___ (buy) a new phone two days ago.|bought|buy → bought.
        F|When I was young, I ___ (use) to walk to school.|used|used to + verb.
        F|While we ___ (have) dinner, the lights went out.|were having|Past continuous for the background action.
        F|I was reading when my phone ___ (ring).|rang|Past simple for the short action.
        F|Have you ever ___ (eat) Japanese food?|eaten|Present perfect: have + past participle.
        F|I've lived in Pune ___ 2019.|since|since + a point in time.
        F|We've known each other ___ ten years.|for|for + a period.
        F|She has ___ finished her homework, so she can go out.|just;already|just/already + past participle.
        F|Have you booked the tickets ___?|yet|yet at the end of questions.
        F|My brother has ___ to Dubai. He'll be back next month.|gone|gone = he is still there.
        F|I've ___ to Goa three times. I love it.|been|been = went and came back.
        F|Look at those clouds! It ___ rain.|is going to|going to for predictions with evidence.
        F|The phone is ringing. — I ___ answer it.|will;can|will for a quick decision.
        F|We ___ (meet) our friends at seven tonight. It's all arranged.|are meeting|Present continuous for arrangements.
        F|If it ___ (rain) tomorrow, the match will be cancelled.|rains|Present simple after if.
        F|I'll call you as soon as I ___ (get) home.|get|Present simple after as soon as.
        F|This sofa is ___ (comfortable) than the old one.|more comfortable|more + long adjective.
        F|August is the ___ (wet) month of the year here.|wettest|wet → wettest.
        F|My sister is ___ tall as my mother.|as|as + adjective + as.
        F|The bag is too heavy. I can't carry ___.|it|Object pronoun.
        F|This book isn't mine. It's ___. (you)|yours|Possessive pronoun.
        F|My little sister can tie her shoes by ___ now.|herself|by + reflexive = without help.
        F|How ___ sugar do you take in your tea?|much|much + uncountable.
        F|How ___ people came to the meeting?|many|many + plural.
        F|There's ___ milk left. Can you buy some?|little;very little;no|little + uncountable = not much.
        F|I have ___ friends here, so I'm not lonely.|a few;some;many;lots of;a lot of|a few + plural = some.
        F|Is there ___ in the fridge? I'm hungry.|anything|anything in questions.
        F|You ___ wear a helmet on a motorbike. It's the law.|must;have to|Strong obligation.
        F|Passengers ___ open the doors while the train is moving. It's dangerous.|mustn't;must not|mustn't = not allowed.
        F|You ___ bring food. Lunch is provided.|don't have to;do not have to|don't have to = not necessary.
        F|You look tired. You ___ go to bed early.|should;must|should = advice.
        F|When I was five, I ___ swim. I learned at the village river.|could|could = past ability.
        F|I'm not sure where my keys are. They ___ be in the car.|might;may;could|might = possible.
        F|___ you like a cup of tea?|Would|Would you like...? = offer.
        F|___ you lend me your charger for a minute, please?|Could;Can;Would|Could you...? = request.
        F|I enjoy ___ (cook) for my friends.|cooking|enjoy + -ing.
        F|My parents agreed ___ (pay) for the trip.|to pay|agree + to + verb.
        F|She called the restaurant ___ book a table.|to|to + verb = purpose.
        F|The long meeting was really ___. Everyone looked at their phones. (bore)|boring|-ing = the thing.
        F|I'm ___ in learning Spanish. (interest)|interested|-ed = the person's feeling.
        F|The man ___ lives next door is a pilot.|who;that|who for people.
        F|I lost the bag ___ my brother gave me.|that;which|that/which for things.
        F|I'm not very good ___ maths.|at|good at.
        F|She's afraid ___ dogs.|of|afraid of.
        F|The cat jumped ___ the wall into the garden.|over|over = across the top.
        F|We walked ___ the bridge to the other side.|across;over|across = from one side to the other.
        F|My birthday is ___ 14th March.|on|on + date.
        F|I usually go running ___ the morning.|in|in the morning.
        F|___ is a long way to the station.|It|It as subject for distance.
        F|I like tea. — So ___ I.|do|So + do + I.
        F|I can't swim. — Neither ___ I.|can|Neither + can + I.
        F|Who ___ (break) the window?|broke|Subject question: no did.
        F|I'm not tall ___ to reach the top shelf.|enough|adjective + enough.
        F|He drives very ___. (careful)|carefully|Adverb of manner.
        F|Our team played very ___ and won the match. (good)|well|good → well.
        F|I saw ___ elephant at the zoo.|an|an before a vowel sound.
        F|___ sun rises in the east.|The|the for unique things.
        F|Why don't we ___ (go) to the beach?|go|Why don't we + base verb.
        F|Let's ___ (have) a party on Saturday.|have|Let's + base verb.
        X|We have bought this sofa two years ago.|We bought this sofa two years ago.|ago → past simple.
        X|Did you went to the market?|Did you go to the market?|did + base verb.
        X|She don't like coffee.|She doesn't like coffee.;She does not like coffee.|she + doesn't.
        X|I am living here since five years.|I have lived here for five years.;I've lived here for five years.;I have been living here for five years.|Present perfect + for.
        X|My grandfather use to work in a cotton mill.|My grandfather used to work in a cotton mill.|Past habit → used to.
        X|While I walked home, it started to rain.|While I was walking home, it started to rain.|Past continuous for the background.
        X|If it will rain, we will stay at home.|If it rains, we will stay at home.;If it rains, we'll stay at home.|No will after if.
        X|He is more taller than his brother.|He is taller than his brother.|No more with -er.
        X|This is the most cheap hotel in town.|This is the cheapest hotel in town.|cheap → cheapest.
        X|She is as tall like me.|She is as tall as me.;She is as tall as I am.|as... as.
        X|I'm going to Delhi tomorrow for visit my uncle.|I'm going to Delhi tomorrow to visit my uncle.;I am going to Delhi tomorrow to visit my uncle.|to + verb for purpose.
        X|I want go home now.|I want to go home now.|want + to.
        X|I'm thinking to buy a new car.|I'm thinking of buying a new car.;I am thinking of buying a new car.;I'm thinking about buying a new car.|think of/about + -ing.
        X|There isn't many water in the bottle.|There isn't much water in the bottle.|much + uncountable.
        X|I have a few money.|I have a little money.;I have some money.|a little + uncountable.
        X|Visitors must to sign the book at reception.|Visitors must sign the book at reception.|must + base verb.
        X|You don't must shout.|You mustn't shout.;You must not shout.;You don't have to shout.|mustn't / don't have to.
        X|He can to speak three languages.|He can speak three languages.|can + base verb.
        X|The woman which works here is very kind.|The woman who works here is very kind.;The woman that works here is very kind.|who for people.
        X|The museum tour was very bored.|The museum tour was very boring.|boring = the thing.
        X|I'm very boring today. There's nothing to do.|I'm very bored today. There's nothing to do.;I am very bored today. There is nothing to do.|bored = feeling.
        X|Who did break the glass?|Who broke the glass?|Subject question.
        X|She sings very good.|She sings very well.|Adverb: well.
        X|I go always to work by bus.|I always go to work by bus.|Adverb before the main verb.
        X|My brother has went to Mumbai.|My brother has gone to Mumbai.|have + gone.
        X|I didn't finished my work.|I didn't finish my work.;I did not finish my work.|didn't + base verb.
        X|Would you like coming to dinner?|Would you like to come to dinner?|would like + to.
        X|I am agree with you.|I agree with you.|agree is a verb: no 'am'.
        X|She is good in English.|She is good at English.|good at.
        X|We arrived to the station at six.|We arrived at the station at six.|arrive at.
        M|Choose the correct sentence.|I've never been to London.|I've never went to London.|I never have been to London.|have + been; never after have.
        M|Choose the correct sentence.|What were you doing at eight last night?|What did you doing at eight last night?|What you were doing at eight last night?|Past continuous question.
        M|Choose the correct sentence.|We're flying to Chennai on Friday.|We fly to Chennai on Friday yesterday.|We flew to Chennai next Friday.|Present continuous for arrangements.
        M|Choose the correct sentence.|If you don't hurry, you'll miss the bus.|If you won't hurry, you miss the bus.|If you don't hurry, you missed the bus.|First conditional.
        M|Choose the correct sentence.|This is the best film I've ever seen.|This is the better film I've ever seen.|This is the goodest film I've ever seen.|Superlative of good = best.
        M|Choose the correct sentence.|I haven't seen her for two weeks.|I haven't seen her since two weeks.|I didn't see her for two weeks ago.|for + period.
        M|Choose the correct sentence.|Could you tell me where the bank is?|Could you tell me where is the bank?|Could you tell me where does the bank is?|Indirect question order.
        M|Choose the correct sentence.|He's too young to drive.|He's enough young to drive.|He's too much young for drive.|too + adjective + to.
        M|Choose the correct sentence.|There are a few eggs in the fridge.|There are a little eggs in the fridge.|There is a few eggs in the fridge.|a few + plural.
        M|Choose the correct sentence.|You should see a doctor.|You should to see a doctor.|You should seeing a doctor.|should + base verb.
        M|Choose the correct sentence.|I'm looking forward to the holidays.|I'm looking forward the holidays.|I'm looking forward for the holidays.|look forward to.
        M|Choose the correct sentence.|Did you enjoy yourself at the party?|Did you enjoy at the party?|Did you enjoyed yourself at the party?|enjoy yourself.
        M|Choose the correct sentence.|I didn't use to like vegetables.|I didn't used to like vegetables.|I not used to like vegetables.|didn't use to.
        M|Choose the correct sentence.|How long have you worked here?|How long do you work here since 2020?|How long you have worked here?|How long + present perfect.
        M|Choose the correct sentence.|The man who called you is my uncle.|The man who he called you is my uncle.|The man which called you is my uncle.|who for people; no extra pronoun.
        M|Choose the correct sentence.|I might go to the party, but I'm not sure.|I might going to the party, but I'm not sure.|I might to go to the party.|might + base verb.
        M|Choose the correct sentence.|Neither of us has a car.|Neither of us have not a car.|Neither us has a car.|Neither of + us.
        M|Choose the correct sentence.|I'll wait until you come back.|I'll wait until you will come back.|I wait until you will come.|Present simple after until.
    """
}
