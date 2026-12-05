package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** A2 topics added after the A2 audit: zero conditional, degree adverbs, and all / both / each / every. */
internal object A2GrammarExtra {

    private val zeroConditional = rule("zero-conditional", "Zero conditional: if + present, present", A2, CONDITIONALS,
        "Use the zero conditional for things that are always true: facts, rules and habits. If this happens, that happens — every time.",
        """
        If / When + present simple, present simple: If you heat ice, it melts. When I'm tired, I go to bed early.
        'If' and 'when' mean almost the same here, because the result happens every time.
        You can put the result first, without a comma: Ice melts if you heat it.
        Compare: the first conditional (if + present, will) is about ONE possible future situation. The zero conditional is about what is ALWAYS true.
        """,
        listOf("If you mix red and white, you get pink.", "When it rains, the roads get busy.", "If I drink coffee at night, I can't sleep.", "Plants die if they don't get water."),
        listOf("If you heat water, it will boil." to "A fact that is always true → present in both parts: it boils.",
            "If you press this button, the machine stopping." to "Present simple: the machine stops.",
            "When I am hungry, I am eat a snack." to "One verb: I eat a snack."),
        "Facts about science, how machines work, rules at work, and your own habits.",
        "Ask yourself: is it true every time? Then use the present in both parts.")

    private val degreeAdverbs = rule("degree-adverbs", "very, really, quite, a bit, extremely", A2, WORD_CHOICE,
        "Words like very, really, quite and a bit make an adjective stronger or weaker.",
        """
        Stronger: extremely > really / very > quite > a bit / a little (weaker).
        They go before the adjective: It's really cold. The film was quite good.
        'a bit' and 'a little' are mostly used for negative ideas: It's a bit expensive. (Not: a bit beautiful.)
        'quite' + a / an: It's quite a long way. (quite before a.)
        Don't use 'very' with 'too': It's much too hot / It's far too hot. (Not: very too hot.)
        """,
        listOf("The test was really difficult.", "Your flat is quite big.", "I'm a bit tired today.", "The view from the top was extremely beautiful."),
        listOf("It's a quite long way." to "quite goes before a: quite a long way.",
            "The bag is very too heavy." to "Not very + too. Say: much too heavy / far too heavy.",
            "She is a bit beautiful." to "'a bit' is for negative ideas: She is very beautiful."),
        "Describing food, places, weather, people and how you feel, with the right strength.",
        "Order of strength: a bit < quite < very / really < extremely.")

    private val allBothEach = rule("all-both-each-every", "all, both, each and every", A2, SINGULAR_PLURAL,
        "These words talk about every person or thing in a group.",
        """
        both = the two of them: Both my parents work. Both of them are teachers.
        all = everyone in a group of three or more: All the students passed. All of us were tired.
        every + singular noun + singular verb: Every student has a book. Every day is different.
        each + singular noun: one by one, in a group of two or more: Each room has a TV. Each of the rooms has a TV.
        With 'of' you need the / my / these or a pronoun: all of the children, both of us, each of them.
        """,
        listOf("Both my sisters live in Chennai.", "All the shops close at nine.", "Every room has a balcony.", "Each of the children got a gift."),
        listOf("Every students have a laptop." to "every + singular: Every student has a laptop.",
            "All my two brothers are tall." to "Two people → both: Both my brothers are tall.",
            "Each of the room has a fan." to "each of + plural: each of the rooms."),
        "Talking about families, classes, teams, buildings and daily routines.",
        "Two → both. Three or more → all. One by one → each / every + singular.")

    val rules = listOf(zeroConditional, degreeAdverbs, allBothEach)

    val topics = listOf(
        A2Topic("gr-a2-zero-conditional", 47, zeroConditional, "If you heat ice, it melts — things that are always true", """
            F|If you ___ (heat) butter, it melts.|heat|Fact → present simple.
            F|When water reaches 100 degrees, it ___ (boil).|boils|Always true → present simple.
            F|If my phone battery is low, the screen ___ (go) dark.|goes|Present simple: goes.
            F|If you ___ (not / water) plants, they die.|don't water;do not water|Negative present: don't water.
            F|When I ___ (feel) stressed, I go for a walk.|feel|Habit → present simple.
            F|If you mix blue and yellow, you ___ (get) green.|get|Fact → present simple.
            F|My cat ___ (hide) under the bed when there is thunder.|hides|Result first, no comma.
            F|If people ___ (eat) too much sugar, they often get headaches.|eat|Present in both parts.
            F|When the traffic light ___ (turn) red, cars stop.|turns|Rule → present simple.
            F|If you ___ (press) this button, the door opens.|press|How a machine works → present.
            X|If you heat ice, it will melt.|If you heat ice, it melts.|Always true → present, not will.
            X|When I am tired, I am go to bed early.|When I am tired, I go to bed early.;When I'm tired, I go to bed early.|One verb: I go.
            X|If it rain, the river gets higher.|If it rains, the river gets higher.|it → rains.
            X|Metal expands if you heats it.|Metal expands if you heat it.|you → heat.
            X|If you don't sleeps enough, you feel bad.|If you don't sleep enough, you feel bad.;If you do not sleep enough, you feel bad.|don't + base verb.
            X|When my brother cooks, he always is making a mess.|When my brother cooks, he always makes a mess.|Habit → present simple.
            M|Which sentence is a fact that is always true?|If you freeze water, it turns into ice.|If you freeze water, it turned into ice.|If you freeze water, it would turn into ice.|Zero conditional: present + present.
            M|Choose the correct sentence.|When I drink coffee late, I can't sleep.|When I will drink coffee late, I can't sleep.|When I drink coffee late, I couldn't sleep.|Present in both parts for a habit.
            M|'If you click here, the file opens.' This means:|It happens every time you click.|It happened once in the past.|It might happen one day.|Zero conditional = every time.
            M|Choose the correct sentence.|Milk goes bad if you leave it in the sun.|Milk goes bad if you will leave it in the sun.|Milk go bad if you leave it in the sun.|No will after if; milk → goes.
            M|Which one is about ONE future situation, not a general fact?|If it rains tomorrow, we'll stay at home.|If it rains, the ground gets wet.|When it rains, I take an umbrella.|One future situation → first conditional.
            A|If you heat chocolate, it melts.
            A|When my alarm rings, I get up.
            A|Plants grow faster if they get sunlight.
            A|If I eat late, I don't sleep well.
            T|Put the result first.|If you heat air, it rises.|Air rises if you heat it.|Result first, no comma.
            T|Put the 'if' part first.|The shop closes early if it rains.|If it rains, the shop closes early.|If first → comma.
            T|Make it a general fact (zero conditional).|If you touch the stove, you will burn your hand.|If you touch the stove, you burn your hand.|Always true → present.
            T|Use 'when' instead of 'if'.|If I'm late, my boss gets angry.|When I'm late, my boss gets angry.;When I am late, my boss gets angry.|if and when mean almost the same here.
            C|You drop an egg. It breaks.|If you drop an egg, it breaks.;When you drop an egg, it breaks.;An egg breaks if you drop it.|Fact → if + present, present.
            C|My baby sister is hungry. She cries.|When my baby sister is hungry, she cries.;If my baby sister is hungry, she cries.;My baby sister cries when she is hungry.|Habit → when + present.
            C|I don't have breakfast. I get a headache.|If I don't have breakfast, I get a headache.;When I don't have breakfast, I get a headache.;I get a headache if I don't have breakfast.|Present in both parts.
            O|Put the instructions in order.|If the machine stops, check the power.;If the power is on, open the door.;If you see paper inside, take it out.;Then close the door and press Start.|Follow the steps of the problem.
            W|Write two sentences about your habits with 'If' or 'When': what you do when you are tired, and what happens if you sleep late.|When I'm tired, I listen to music. If I sleep late, I miss my bus.|12
            W|Write two facts about nature or science with the zero conditional.|If you heat water to 100 degrees, it boils. Plants die if they don't get light.|12
            """),
        A2Topic("gr-a2-degree-adverbs", 67, degreeAdverbs, "really cold, quite good, a bit tired", """
            F|The exam was ___ difficult. Nobody finished it.|extremely;really;very|Strong → extremely / really / very.
            F|It's ___ a long walk to the station. Let's take an auto.|quite|quite + a + adjective + noun.
            F|I'm a ___ tired. I'll rest for ten minutes.|bit;little|a bit / a little + negative feeling.
            F|The soup is ___ too salty. I can't eat it.|much;far|much / far + too.
            F|The hotel was ___ good, but the food was not great.|quite|quite = fairly.
            F|Thank you ___ much!|very;so|very much / so much.
            F|The train was a ___ late, only five minutes.|bit;little|A small problem → a bit / a little.
            F|This is a ___ good idea! Let's do it.|really;very|Strong positive → really / very.
            X|It's a quite big house.|It's quite a big house.|quite comes before a.
            X|The water is very too cold for swimming.|The water is much too cold for swimming.;The water is far too cold for swimming.;The water is too cold for swimming.|Not very + too.
            X|She's a bit beautiful.|She's very beautiful.;She's really beautiful.;She is very beautiful.|a bit is for negative ideas.
            X|The film was boring a bit.|The film was a bit boring.|a bit goes before the adjective.
            X|I'm extreme happy with my new job.|I'm extremely happy with my new job.;I am extremely happy with my new job.|Adverb form: extremely.
            X|The room is enough big.|The room is big enough.|adjective + enough.
            M|Which is the strongest?|The weather is extremely hot.|The weather is quite hot.|The weather is a bit hot.|extremely > quite > a bit.
            M|Choose the correct sentence.|It was quite a good film.|It was a quite good film.|It was quite good a film.|quite + a + adjective + noun.
            M|Choose the most natural sentence.|The bus is a bit slow today.|The bus is a bit fast today, great!|The bus is a bit wonderful.|a bit + a small problem.
            M|Choose the correct sentence.|These shoes are much too small.|These shoes are very too small.|These shoes are too much small.|much / far + too + adjective.
            M|'The test was quite easy.' This means:|It was fairly easy.|It was extremely difficult.|It wasn't easy at all.|quite = fairly.
            A|The tea is a bit too sweet.
            A|It was a really good party.
            A|The museum is quite interesting.
            A|My grandfather is extremely kind.
            T|Make it stronger with 'extremely'.|The road is dangerous.|The road is extremely dangerous.|extremely + adjective.
            T|Make it weaker with 'a bit'.|I'm very hungry.|I'm a bit hungry.;I am a bit hungry.|a bit = a small amount.
            T|Use 'quite a'.|The trip was long.|It was quite a long trip.|quite + a + adjective + noun.
            T|Use 'much too'.|The music is too loud.|The music is much too loud.|much + too.
            C|The flat is small. That's a small problem.|The flat is a bit small.;The flat is a little small.|A small problem → a bit / a little.
            C|The lesson was good. It wasn't excellent.|The lesson was quite good.|quite = fairly good, not excellent.
            O|Order from weakest to strongest.|a bit cold;quite cold;very cold;extremely cold|a bit < quite < very < extremely.
            W|Describe your town with three different words from this lesson (really, quite, a bit, extremely).|My town is quite small. The people are really friendly. It's a bit noisy at night.|14
            W|Write about a meal you had, using 'a bit' and 'really'.|The rice was a bit dry, but the curry was really tasty.|10
            """),
        A2Topic("gr-a2-all-both-each-every", 75, allBothEach, "both my parents, all the students, every day, each room", """
            F|___ my parents are doctors. (two people)|Both|Two → both.
            F|___ the players in our team are under twenty.|All|A group → all.
            F|___ room in this hotel has a fridge.|Every;Each|every / each + singular.
            F|She calls her mother ___ day.|every|every day.
            F|___ of the twins wear glasses.|Both|both of + plural.
            F|Every child ___ (get) a free book.|gets|every + singular verb.
            F|The teacher gave a pencil to ___ of the students.|each|each of + plural.
            F|___ of us were very tired after the trip.|All|all of us.
            F|I read ___ email carefully before I send it.|every;each|every / each + singular.
            F|Each student ___ (have) a different question.|has|each + singular verb.
            X|Every students have a laptop.|Every student has a laptop.|every + singular noun + singular verb.
            X|All my two brothers live in Dubai.|Both my brothers live in Dubai.;Both of my brothers live in Dubai.|Two people → both.
            X|Each of the room has a fan.|Each of the rooms has a fan.|each of + plural noun.
            X|Both of girls are clever.|Both of the girls are clever.;Both girls are clever.|both of THE girls.
            X|I visit my grandmother all Sunday.|I visit my grandmother every Sunday.|Repeated days → every.
            X|Every of the students passed.|Every student passed.;All of the students passed.;All the students passed.|No 'every of'. Use every student / all of.
            M|Choose the correct sentence.|Every house in the street has a garden.|Every houses in the street have a garden.|Every house in the street have a garden.|every + singular + has.
            M|You have two sisters. Choose the correct sentence.|Both of them live in Pune.|All of them live in Pune.|Every of them live in Pune.|Two → both.
            M|Choose the correct sentence.|All the buses were full.|All bus were full.|Every buses were full.|all + plural.
            M|Choose the correct sentence.|Each of the shops sells fruit.|Each of the shop sells fruit.|Each the shops sell fruit.|each of the + plural, singular verb.
            M|'I go swimming every Sunday.' This means:|I go on all Sundays.|I went once on a Sunday.|I go on one Sunday this month.|every Sunday = all Sundays, again and again.
            A|Both my grandparents live with us.
            A|Every student has to wear a uniform.
            A|All of my friends were at the wedding.
            A|Each of the rooms has a window.
            T|Use 'both'.|My brother is an engineer. My sister is an engineer too.|Both my brother and my sister are engineers.;My brother and my sister are both engineers.|Two people → both.
            T|Use 'every' instead of 'all'.|All the children have a bag.|Every child has a bag.|every + singular noun + has.
            T|Use 'each of'.|Every room has a TV.|Each of the rooms has a TV.|each of the + plural.
            T|Use 'all of'.|We were late. Everybody was late.|All of us were late.|all of + us.
            C|Ravi likes cricket. Arun likes cricket too.|Both Ravi and Arun like cricket.;Ravi and Arun both like cricket.|Two people → both.
            C|The first shop was closed. The second and third shops were closed too.|All the shops were closed.;All of the shops were closed.|Three or more → all.
            O|Put the sentences in a logical order.|Our office has five floors.;Every floor has a kitchen.;Each kitchen has a coffee machine.;All the machines are new.|From big to small, then a final point.
            W|Write three sentences about your family or class with both, all and every.|Both my parents work in a bank. All my cousins live in Kerala. Every Sunday we have lunch together.|15
            W|Write two sentences about your workplace or school with 'each' and 'every'.|Every employee has an ID card. Each of the meeting rooms has a projector.|12
            """),
    )
}
