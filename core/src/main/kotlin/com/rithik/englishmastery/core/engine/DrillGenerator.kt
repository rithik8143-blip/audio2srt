package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.KnownError
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.MistakeCategory.*
import com.rithik.englishmastery.core.model.Skill
import kotlin.random.Random

/**
 * Generated A1 grammar drills: practically unlimited, always-new practice built from
 * sentence patterns and word lists. Every drill has one fixed, checkable answer.
 * Ids start with "drill-" so they never enter the exercise revision queue.
 */
object DrillGenerator {

    class Topic(val ruleId: String, val title: String, val level: CefrLevel = CefrLevel.A1, internal val make: (Random, String) -> Exercise)

    // ------------------------------------------------------------------ word lists

    private class Subj(val start: String, val mid: String, val third: Boolean, val be: String, val past: String)

    private val subjects = listOf(
        Subj("I", "I", false, "am", "was"), Subj("You", "you", false, "are", "were"),
        Subj("He", "he", true, "is", "was"), Subj("She", "she", true, "is", "was"),
        Subj("We", "we", false, "are", "were"), Subj("They", "they", false, "are", "were"),
        Subj("My brother", "my brother", true, "is", "was"), Subj("My parents", "my parents", false, "are", "were"),
        Subj("Anita", "Anita", true, "is", "was"), Subj("The children", "the children", false, "are", "were"),
        Subj("Our teacher", "our teacher", true, "is", "was"), Subj("My friends", "my friends", false, "are", "were"),
        Subj("Ravi", "Ravi", true, "is", "was"), Subj("My sister and I", "my sister and I", false, "are", "were"),
    )

    /** base, he/she form, rest of the sentence. */
    private val verbs = listOf(
        Triple("work", "works", "in an office"), Triple("live", "lives", "near the station"),
        Triple("play", "plays", "cricket on Sundays"), Triple("watch", "watches", "TV in the evening"),
        Triple("go", "goes", "to the gym after work"), Triple("study", "studies", "English at night"),
        Triple("drink", "drinks", "tea in the morning"), Triple("teach", "teaches", "maths at a school"),
        Triple("wash", "washes", "the dishes after dinner"), Triple("read", "reads", "the newspaper every day"),
        Triple("cook", "cooks", "dinner on Fridays"), Triple("fix", "fixes", "computers"),
        Triple("have", "has", "lunch at one o'clock"), Triple("do", "does", "the shopping on Saturdays"),
        Triple("speak", "speaks", "three languages"), Triple("catch", "catches", "the bus at eight"),
        Triple("visit", "visits", "the temple on Mondays"), Triple("walk", "walks", "to work"),
        Triple("like", "likes", "spicy food"), Triple("want", "wants", "a new phone"),
        Triple("need", "needs", "a lift to work"), Triple("finish", "finishes", "work at six"),
        Triple("carry", "carries", "a big bag"), Triple("sell", "sells", "fruit at the market"),
    )

    private val beRest = listOf("at home", "very tired", "from Kerala", "happy today", "in the kitchen", "late again", "ready",
        "at work", "hungry", "in the garden", "busy this week", "good at maths", "on the bus", "at the doctor's")
    private val pastRest = listOf("at home yesterday", "very tired last night", "late this morning", "at the market on Sunday",
        "in Goa last week", "at work all day", "ill on Monday", "happy with the results", "at the cinema last night", "busy yesterday")

    private val objectsAAn = listOf("apple" to "an", "egg" to "an", "orange" to "an", "umbrella" to "an", "onion" to "an", "envelope" to "an",
        "book" to "a", "cup" to "a", "phone" to "a", "banana" to "a", "key" to "a", "pen" to "a", "old map" to "an", "new laptop" to "a",
        "ice cream" to "an", "uniform" to "a", "hat" to "a", "empty box" to "an")
    private val jobsAAn = listOf("doctor" to "a", "engineer" to "an", "artist" to "an", "teacher" to "a", "actor" to "an", "nurse" to "a",
        "architect" to "an", "pilot" to "a", "electrician" to "an", "farmer" to "a", "office worker" to "an", "university student" to "a",
        "accountant" to "an", "driver" to "a")

    private val plurals = listOf("box" to "boxes", "bus" to "buses", "city" to "cities", "baby" to "babies", "child" to "children",
        "man" to "men", "woman" to "women", "foot" to "feet", "tooth" to "teeth", "watch" to "watches", "knife" to "knives",
        "leaf" to "leaves", "dish" to "dishes", "glass" to "glasses", "story" to "stories", "key" to "keys", "day" to "days",
        "mouse" to "mice", "photo" to "photos", "tomato" to "tomatoes", "potato" to "potatoes", "family" to "families",
        "boy" to "boys", "wife" to "wives", "class" to "classes", "sandwich" to "sandwiches", "country" to "countries")

    private val countable = listOf("bag" to "bags", "car" to "cars", "book" to "books", "house" to "houses", "chair" to "chairs",
        "phone" to "phones", "dog" to "dogs", "picture" to "pictures", "bike" to "bikes", "flower" to "flowers", "shirt" to "shirts")

    private val numbers = listOf("two", "three", "four", "five", "six", "ten")

    private val names = listOf("Ravi", "Anita", "Meera", "Arjun", "Sara", "Kiran", "Ali", "Priya")
    private val relatives = listOf("brother", "sister", "father", "mother", "friend", "uncle", "teacher", "neighbour")
    private val things = listOf("car", "bag", "phone", "bike", "house", "laptop", "umbrella", "room")

    private val uncountable = listOf("milk", "bread", "rice", "sugar", "water", "money", "time", "juice", "coffee", "cheese")
    private val pluralFood = listOf("eggs", "apples", "tomatoes", "onions", "bananas", "biscuits", "potatoes")

    private val ing = listOf("swim" to "swimming", "dance" to "dancing", "read" to "reading", "cook" to "cooking", "run" to "running",
        "write" to "writing", "play" to "playing", "travel" to "travelling", "sing" to "singing", "shop" to "shopping",
        "walk" to "walking", "drive" to "driving", "draw" to "drawing", "ride" to "riding", "sleep" to "sleeping", "watch" to "watching")

    private val abilities = listOf("swim", "drive", "cook", "speak Hindi", "play the guitar", "ride a bike", "sing", "draw",
        "use a computer", "read music", "fix cars", "dance")

    private val timesAt = listOf("six o'clock", "half past nine", "noon", "night", "midnight", "the weekend", "quarter past four", "lunchtime")
    private val timesOn = listOf("Monday", "Friday", "Sunday morning", "my birthday", "10 May", "the first of June", "Tuesday evening", "weekdays")
    private val timesIn = listOf("June", "the morning", "the evening", "winter", "the summer", "December", "the afternoon", "spring")

    private val objPron = listOf("I" to "me", "he" to "him", "she" to "her", "we" to "us", "they" to "them")
    private val objFrames = listOf("Can you help ___?", "Please call ___ later.", "This present is for ___.", "I often visit ___ on Sundays.",
        "We had lunch with ___ yesterday.", "Could you send ___ the photos?", "Wait for ___, please!", "Nobody told ___ about the meeting.")

    private val adverbs = listOf("always", "usually", "often", "sometimes", "never")

    private val whPairs = listOf(
        "do you live? — In Pune." to "Where", "is your birthday? — In March." to "When", "is that man? — My uncle." to "Who",
        "are you sad? — Because I lost my phone." to "Why", "do you go to work? — By bus." to "How", "time is it? — It's three o'clock." to "What",
        "is your name? — Meena." to "What", "does the film start? — At eight." to "When", "is the bank? — Next to the post office." to "Where",
        "teaches you English? — Mrs Shah." to "Who", "old is your son? — He's six." to "How", "are you late? — The bus didn't come." to "Why",
        "is your job? — I'm a nurse." to "What", "much is this shirt? — 500 rupees." to "How",
        "do you get up? — At six." to "When", "does your brother work? — In a bank." to "Where", "is calling? — It's Ravi." to "Who",
        "colour is your car? — Blue." to "What", "does she study at night? — Because she works in the day." to "Why",
        "many people live here? — About fifty." to "How", "do you spell your name? — R-A-V-I." to "How")

    // ------------------------------------------------------------------ builders

    private fun cap(s: String) = s.replaceFirstChar { it.uppercase() }

    private fun fill(id: String, rule: String, cat: MistakeCategory, prompt: String, answers: List<String>, why: String,
                     known: List<Pair<String, String>> = emptyList(), hint: String? = null) =
        Exercise(id, ExerciseType.FILL_BLANK, Skill.GRAMMAR, CefrLevel.A1, "Complete the sentence.",
            prompt.replace("___", CorrectionEngine.BLANK), answers = answers,
            knownErrors = known.filter { (w, _) -> answers.none { TextTools.normalize(it) == TextTools.normalize(w) } }
                .map { KnownError(it.first, it.second, cat, rule) },
            ruleIds = listOf(rule), category = cat, explanation = why, hint = hint, strict = true)

    private fun mcq(id: String, rule: String, cat: MistakeCategory, q: String, right: String, wrong: List<String>, why: String, r: Random): Exercise {
        val options = (listOf(right) + wrong.distinct().filter { it != right }.take(2)).shuffled(r)
        return Exercise(id, ExerciseType.MULTIPLE_CHOICE, Skill.GRAMMAR, CefrLevel.A1, "Choose the correct answer.", q,
            options = options, answers = listOf(right), ruleIds = listOf(rule), category = cat, explanation = why, strict = true)
    }

    private fun arrange(id: String, rule: String, answer: String, why: String) =
        Exercise(id, ExerciseType.ARRANGE_WORDS, Skill.GRAMMAR, CefrLevel.A1, "Arrange the words into a correct sentence.", "",
            answers = listOf(answer), pieces = TextTools.stableShuffle(answer.trimEnd('.', '?', '!').split(" "), answer),
            ruleIds = listOf("word-order", rule), category = WORD_ORDER, explanation = why, reference = answer)

    private fun fix(id: String, rule: String, cat: MistakeCategory, wrong: String, right: String, why: String) =
        Exercise(id, ExerciseType.CORRECT_SENTENCE, Skill.GRAMMAR, CefrLevel.A1, "Correct the sentence.", wrong,
            answers = listOf(right), ruleIds = listOf(rule), category = cat, explanation = why, reference = right)

    // ------------------------------------------------------------------ topics

    private val a1Topics: List<Topic> = listOf(
        Topic("present-simple-be", "am, is, are") { r, id ->
            val s = subjects.random(r); val rest = beRest.random(r)
            fill(id, "present-simple-be", TENSES, "${s.start} ___ $rest.", listOf(s.be),
                "${s.start} → ${s.be}.", listOf("am", "is", "are").map { it to "With '${s.start}', use '${s.be}'." })
        },
        Topic("present-simple", "Present simple: -s for he/she/it") { r, id ->
            val s = subjects.random(r); val (base, third, rest) = verbs.random(r)
            val right = if (s.third) third else base
            val why = if (s.third) "${s.start} = he/she/it → $third." else "${s.start} → no -s: $base."
            if (r.nextInt(3) == 0) {
                val wrong = if (s.third) base else third
                fix(id, "sva", SUBJECT_VERB_AGREEMENT, "${s.start} $wrong $rest.", "${s.start} $right $rest.", why)
            } else fill(id, "sva", SUBJECT_VERB_AGREEMENT, "${s.start} ___ ($base) $rest.", listOf(right), why,
                listOf((if (s.third) base else third) to why))
        },
        Topic("negatives", "Negatives: don't, doesn't") { r, id ->
            val s = subjects.random(r); val (base, _, rest) = verbs.random(r)
            val aux = if (s.third) "doesn't" else "don't"; val full = if (s.third) "does not" else "do not"
            fill(id, "negatives", QUESTIONS_NEGATIVES, "${s.start} ___ (not / $base) $rest.", listOf("$aux $base", "$full $base"),
                "${s.start} → $aux + base verb.", hint = "Write two words, e.g. don't work")
        },
        Topic("questions-do", "Questions with do and does") { r, id ->
            val s = subjects.filter { it.start != "I" }.random(r); val (base, _, rest) = verbs.random(r)
            val aux = if (s.third) "Does" else "Do"
            if (r.nextBoolean()) fill(id, "questions-do", QUESTIONS_NEGATIVES, "___ ${s.mid} $base $rest?", listOf(aux),
                "${s.start} → $aux.", listOf((if (s.third) "Do" else "Does") to "${s.start} → $aux."))
            else arrange(id, "questions-do", "$aux ${s.mid} $base $rest?", "$aux + subject + base verb.")
        },
        Topic("an-vs-a", "a or an") { r, id ->
            if (r.nextBoolean()) {
                val (n, art) = objectsAAn.random(r)
                fill(id, "an-vs-a", ARTICLES, "There is ___ $n on the table.", listOf(art),
                    "'$n' starts with a ${if (art == "an") "vowel" else "consonant"} sound → $art.", listOf((if (art == "a") "an" else "a") to "Listen to the first sound of '$n'."))
            } else {
                val (j, art) = jobsAAn.random(r); val s = subjects.filter { it.third && it.start !in setOf("He", "She") }.random(r)
                fill(id, "an-vs-a", ARTICLES, "${s.start} is ___ $j.", listOf(art),
                    "Jobs need a/an; '$j' starts with a ${if (art == "an") "vowel" else "consonant"} sound → $art.", listOf((if (art == "a") "an" else "a") to "Listen to the first sound of '$j'."))
            }
        },
        Topic("plural-nouns", "Plural nouns") { r, id ->
            val (one, many) = plurals.random(r); val n = numbers.random(r)
            fill(id, "plural-nouns", SINGULAR_PLURAL, "I can see $n ___ ($one).", listOf(many), "$one → $many.",
                listOf(one + "s" to "The plural of '$one' is '$many'.", one to "After '$n', use the plural: $many."))
        },
        Topic("demonstratives", "this, that, these, those") { r, id ->
            val (one, many) = countable.random(r); val plural = r.nextBoolean(); val near = r.nextBoolean()
            val word = when { near && !plural -> "This"; near -> "These"; !plural -> "That"; else -> "Those" }
            val noun = if (plural) many else one; val be = if (plural) "are" else "is"
            val place = if (near) "here" else "over there"
            mcq(id, "demonstratives", WORD_CHOICE, "The $noun $place: '___ $noun $be mine.'", word,
                listOf("This", "These", "That", "Those").filter { it != word }.shuffled(r), "${if (near) "Near" else "Far"} + ${if (plural) "plural" else "singular"} → $word.", r)
        },
        Topic("have-got", "have got / has got") { r, id ->
            val s = subjects.random(r); val thing = listOf("a new phone", "two cousins", "a headache", "a big garden", "an old car", "three cats", "a lot of homework", "a meeting at ten").random(r)
            val right = if (s.third) "has" else "have"
            fill(id, "have-got", SUBJECT_VERB_AGREEMENT, "${s.start} ___ got $thing.", listOf(right), "${s.start} → $right got.",
                listOf((if (s.third) "have" else "has") to "${s.start} → $right got."))
        },
        Topic("can-ability", "can + base verb") { r, id ->
            val s = subjects.filter { it.third }.random(r); val a = abilities.random(r)
            val verb = a.substringBefore(" "); val rest = a.substringAfter(" ", "").let { if (it.isEmpty()) "" else " $it" }
            val third = when { verb.endsWith("sh") || verb.endsWith("ch") || verb.endsWith("x") -> verb + "es"; else -> verb + "s" }
            if (r.nextBoolean()) fill(id, "can-ability", MODALS, "${s.start} can ___ ($verb)$rest.", listOf(verb), "After can, use the base verb: $verb.",
                listOf(third to "No -s after 'can': $verb."))
            else fix(id, "can-ability", MODALS, "${s.start} can $third$rest.", "${s.start} can $verb$rest.", "After can, use the base verb.")
        },
        Topic("some-any", "some and any") { r, id ->
            val noun = (uncountable + pluralFood).random(r)
            val (frame, ans) = listOf(
                "We have ___ $noun at home." to "some", "We don't have ___ $noun." to "any", "Have you got ___ $noun?" to "any",
                "Would you like ___ $noun?" to "some", "There isn't ___ $noun left." to "any", "I bought ___ $noun yesterday." to "some",
            ).filter { !(it.first.startsWith("There isn't") && noun in pluralFood) }.random(r)
            fill(id, "some-any", WORD_CHOICE, frame, listOf(ans),
                if (ans == "some") "Positive sentences and offers → some." else "Negatives and questions → any.",
                listOf((if (ans == "some") "any" else "some") to if (ans == "some") "Positive sentences and offers use 'some'." else "Negatives and questions use 'any'."))
        },
        Topic("was-were", "was and were") { r, id ->
            val s = subjects.random(r); val rest = pastRest.random(r)
            fill(id, "was-were", TENSES, "${s.start} ___ $rest.", listOf(s.past), "${s.start} → ${s.past}.",
                listOf((if (s.past == "was") "were" else "was") to "With '${s.start}', use '${s.past}'."))
        },
        Topic("telling-time", "at, on, in for time") { r, id ->
            val (t, p) = listOf(timesAt.random(r) to "at", timesOn.random(r) to "on", timesIn.random(r) to "in").random(r)
            val frame = listOf("We often go out ___ $t.", "The shop is very busy ___ $t.").random(r)
            fill(id, "telling-time", PREPOSITIONS, frame, listOf(p),
                when (p) { "at" -> "Clock times and points → at."; "on" -> "Days and dates → on."; else -> "Months, years and parts of the day → in." },
                listOf("at", "on", "in").filter { it != p }.map { it to "With '$t', use '$p'." })
        },
        Topic("object-pronouns", "me, him, her, us, them") { r, id ->
            val (subj, obj) = objPron.random(r); val frame = objFrames.random(r)
            fill(id, "object-pronouns", PRONOUNS, "$frame ($subj)", listOf(obj), "After a verb or preposition: $subj → $obj.",
                listOf(subj to "After a verb or preposition, use '$obj'."))
        },
        Topic("there-is-are", "there is / there are") { r, id ->
            val (one, many) = countable.random(r); val plural = r.nextBoolean()
            val phrase = if (plural) "${numbers.random(r)} $many" else "a $one"
            fill(id, "there-is-are", SUBJECT_VERB_AGREEMENT, "There ___ $phrase in the room.", listOf(if (plural) "are" else "is"),
                if (plural) "Plural → there are." else "Singular → there is.", listOf((if (plural) "is" else "are") to if (plural) "Plural → there are." else "Singular → there is."))
        },
        Topic("adverbs-frequency", "always, usually, never: word order") { r, id ->
            val s = subjects.random(r); val (base, third, rest) = verbs.random(r); val adv = adverbs.random(r)
            arrange(id, "adverbs-frequency", "${s.start} $adv ${if (s.third) third else base} $rest.", "Frequency adverbs go before the main verb.")
        },
        Topic("possessive-s", "Possessive 's") { r, id ->
            val thing = things.random(r)
            if (r.nextBoolean()) { val n = names.random(r)
                fill(id, "possessive-s", PRONOUNS, "This is ___ ($n) $thing.", listOf("$n's"), "Owner + 's: $n's $thing.", listOf(n to "Add 's to the owner: $n's."))
            } else { val rel = relatives.random(r)
                fill(id, "possessive-s", PRONOUNS, "This is my ___ ($rel) $thing.", listOf("$rel's"), "Owner + 's: my $rel's $thing.", listOf(rel to "Add 's to the owner: $rel's."))
            }
        },
        Topic("like-ing", "like, love, hate + -ing") { r, id ->
            val (base, form) = ing.random(r)
            val frame = listOf("I like ___ ($base).", "She loves ___ ($base).", "They hate ___ ($base).", "Do you enjoy ___ ($base)?", "My father doesn't like ___ ($base).").random(r)
            fill(id, "like-ing", CLAUSES, frame, listOf(form), "like/love/hate/enjoy + -ing: $form.", listOf(base to "After like/love/hate/enjoy, use -ing: $form."))
        },
        Topic("wh-questions", "Question words") { r, id ->
            val (rest, w) = whPairs.random(r)
            mcq(id, "wh-questions", QUESTIONS_NEGATIVES, "___ $rest", w, listOf("Where", "When", "Who", "Why", "How", "What").filter { it != w }.shuffled(r),
                "Look at the answer: it tells you which question word to use.", r)
        },
    )

    // ------------------------------------------------------------------ A2 word lists

    /** base, past, participle, rest of the sentence. */
    private val irregular = listOf(
        listOf("go", "went", "gone", "to the market"), listOf("have", "had", "had", "lunch with my friends"),
        listOf("do", "did", "done", "the shopping"), listOf("make", "made", "made", "a cake"),
        listOf("get", "got", "got", "a new job"), listOf("see", "saw", "seen", "a good film"),
        listOf("take", "took", "taken", "the bus to work"), listOf("give", "gave", "given", "a present to my mother"),
        listOf("eat", "ate", "eaten", "a big breakfast"), listOf("drink", "drank", "drunk", "a lot of water"),
        listOf("buy", "bought", "bought", "a new phone"), listOf("find", "found", "found", "a wallet in the street"),
        listOf("tell", "told", "told", "a funny story"), listOf("leave", "left", "left", "the office at six"),
        listOf("meet", "met", "met", "an old friend"), listOf("pay", "paid", "paid", "the bill"),
        listOf("send", "sent", "sent", "an email to the manager"), listOf("speak", "spoke", "spoken", "to the teacher"),
        listOf("write", "wrote", "written", "a long letter"), listOf("break", "broke", "broken", "a glass"),
        listOf("lose", "lost", "lost", "the keys"), listOf("win", "won", "won", "the match"),
        listOf("forget", "forgot", "forgotten", "the password"), listOf("begin", "began", "begun", "a new course"),
        listOf("bring", "brought", "brought", "some sweets"), listOf("sell", "sold", "sold", "the old car"),
        listOf("wear", "wore", "worn", "a red shirt"), listOf("come", "came", "come", "home"),
    )

    private val regular = listOf(
        Triple("work", "worked", "late at the office"), Triple("move", "moved", "to a new flat"), Triple("study", "studied", "for the exam"),
        Triple("stop", "stopped", "at the shop"), Triple("plan", "planned", "a trip to Goa"), Triple("play", "played", "cricket in the park"),
        Triple("try", "tried", "the new restaurant"), Triple("arrive", "arrived", "at the station"), Triple("visit", "visited", "the museum"),
        Triple("cook", "cooked", "dinner for everyone"), Triple("carry", "carried", "the heavy bags"), Triple("drop", "dropped", "a plate"),
        Triple("open", "opened", "the windows"), Triple("watch", "watched", "a film"), Triple("call", "called", "the doctor"),
        Triple("wait", "waited", "for an hour"), Triple("clean", "cleaned", "the kitchen"), Triple("dance", "danced", "at the wedding"),
        Triple("shop", "shopped", "at the mall"), Triple("cry", "cried", "at the end of the film"),
    )

    private val pastTimes = listOf("yesterday", "last night", "last week", "on Sunday", "two days ago", "last month")

    /** base, -ing form, rest. */
    private val ingVerbs = listOf(
        Triple("cook", "cooking", "dinner"), Triple("write", "writing", "an email"), Triple("sit", "sitting", "in the garden"),
        Triple("swim", "swimming", "in the pool"), Triple("run", "running", "in the park"), Triple("read", "reading", "a book"),
        Triple("play", "playing", "cricket"), Triple("watch", "watching", "TV"), Triple("dance", "dancing", "to the music"),
        Triple("study", "studying", "for an exam"), Triple("make", "making", "tea"), Triple("talk", "talking", "on the phone"),
        Triple("wait", "waiting", "for the bus"), Triple("lie", "lying", "on the sofa"), Triple("drive", "driving", "to work"),
        Triple("shop", "shopping", "for clothes"),
    )

    /** adjective, comparative, superlative, noun for 'My X is ... than yours', phrase for 'the ... '. */
    private val adjectives = listOf(
        listOf("tall", "taller", "tallest", "brother", "building in the city"), listOf("cheap", "cheaper", "cheapest", "phone", "hotel in town"),
        listOf("hot", "hotter", "hottest", "city", "month of the year"), listOf("big", "bigger", "biggest", "house", "room in the house"),
        listOf("easy", "easier", "easiest", "exam", "question in the test"), listOf("happy", "happier", "happiest", "dog", "day of my life"),
        listOf("old", "older", "oldest", "car", "temple in the city"), listOf("fast", "faster", "fastest", "bike", "train in India"),
        listOf("busy", "busier", "busiest", "street", "road in the city"), listOf("large", "larger", "largest", "garden", "park in the city"),
        listOf("expensive", "more expensive", "most expensive", "watch", "watch in the shop"),
        listOf("interesting", "more interesting", "most interesting", "book", "book in the library"),
        listOf("comfortable", "more comfortable", "most comfortable", "bed", "chair in the room"),
        listOf("beautiful", "more beautiful", "most beautiful", "village", "beach in Goa"),
        listOf("good", "better", "best", "phone", "restaurant in town"), listOf("bad", "worse", "worst", "cold", "film of the year"),
    )

    private val countableNouns = listOf("eggs", "apples", "chairs", "tickets", "books", "people", "days", "bananas", "plates", "students")
    private val uncountableNouns = listOf("milk", "money", "time", "sugar", "rice", "water", "bread", "information", "help", "petrol")

    private val adverbPairs = listOf("careful" to "carefully", "slow" to "slowly", "quiet" to "quietly", "easy" to "easily", "good" to "well",
        "fast" to "fast", "hard" to "hard", "quick" to "quickly", "bad" to "badly", "happy" to "happily", "safe" to "safely", "polite" to "politely")

    private fun a2(e: Exercise) = e.copy(level = CefrLevel.A2)

    private val a2Topics: List<Topic> = listOf(
        Topic("past-regular", "Past simple: regular verbs", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val (base, past, rest) = regular.random(r); val t = pastTimes.random(r)
            a2(fill(id, "past-regular", TENSES, "${s.start} ___ ($base) $rest $t.", listOf(past), "$base → $past.",
                listOf(base to "'${t}' is finished time: $past.", base + "ed" to "Spelling: $past.")))
        },
        Topic("past-irregular-1", "Past simple: irregular verbs", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val v = irregular.random(r); val t = pastTimes.random(r)
            val wrongPast = if (v[0].endsWith("e")) v[0] + "d" else v[0] + "ed"
            if (r.nextInt(3) == 0) a2(fix(id, "past-irregular-1", TENSES, "${s.start} $wrongPast ${v[3]} $t.", "${s.start} ${v[1]} ${v[3]} $t.", "${v[0]} → ${v[1]}."))
            else a2(fill(id, "past-irregular-1", TENSES, "${s.start} ___ (${v[0]}) ${v[3]} $t.", listOf(v[1]), "Irregular: ${v[0]} → ${v[1]}.",
                listOf(v[0] to "'$t' is finished time: ${v[1]}.", wrongPast to "Irregular: ${v[1]}.")))
        },
        Topic("past-negative", "Past simple: didn't", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val v = irregular.random(r); val t = pastTimes.random(r)
            a2(fill(id, "past-negative", QUESTIONS_NEGATIVES, "${s.start} ___ (not / ${v[0]}) ${v[3]} $t.", listOf("didn't ${v[0]}", "did not ${v[0]}"),
                "didn't + base verb: didn't ${v[0]}.", listOf("didn't ${v[1]}" to "After didn't, use the base verb: ${v[0]}."), hint = "Write two words, e.g. didn't go"))
        },
        Topic("past-questions", "Past simple: Did...?", CefrLevel.A2) { r, id ->
            val s = subjects.filter { it.start != "I" }.random(r); val v = irregular.random(r); val t = pastTimes.random(r)
            if (r.nextBoolean()) a2(arrange(id, "past-questions", "Did ${s.mid} ${v[0]} ${v[3]} $t?", "Did + subject + base verb."))
            else a2(fill(id, "past-questions", QUESTIONS_NEGATIVES, "Did ${s.mid} ___ (${v[0]}) ${v[3]} $t?", listOf(v[0]), "After did → base verb: ${v[0]}.",
                listOf(v[1] to "After did, use the base verb: ${v[0]}.")))
        },
        Topic("pc-form", "Present continuous: am/is/are + -ing", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val (base, ing, rest) = ingVerbs.random(r)
            a2(fill(id, "pc-form", TENSES, "Look! ${s.start} ___ ($base) $rest.", listOf("${s.be} $ing"), "${s.start} → ${s.be} + $ing.",
                listOf(ing to "Add ${s.be}: ${s.be} $ing.", "${s.be} ${base}ing" to "Spelling: $ing."), hint = "Write two words, e.g. is reading"))
        },
        Topic("going-to-plans", "going to for plans", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val (base, _, rest) = verbs.random(r)
            a2(fill(id, "going-to-plans", TENSES, "${s.start} ___ going to $base $rest next week.", listOf(s.be), "${s.start} → ${s.be} going to.",
                listOf("am", "is", "are").filter { it != s.be }.map { it to "With '${s.start}', use '${s.be}'." }))
        },
        Topic("pp-form", "Present perfect: past participles", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val v = irregular.filter { it[0] !in setOf("go", "wear") }.random(r); val aux = if (s.third) "has" else "have"
            a2(fill(id, "pp-form", TENSES, "${s.start} $aux just ___ (${v[0]}) ${v[3]}.", listOf(v[2]), "have/has + participle: ${v[2]}.",
                if (v[1] != v[2]) listOf(v[1] to "Use the participle (3rd form): ${v[2]}.") else emptyList()))
        },
        Topic("comp-short", "Comparatives: -er / more", CefrLevel.A2) { r, id ->
            val a = adjectives.random(r)
            a2(fill(id, "comp-short", WORD_CHOICE, "My ${a[3]} is ___ (${a[0]}) than yours.", listOf(a[1]), "${a[0]} → ${a[1]}.",
                listOf("more ${a[0]}" to "The comparative of '${a[0]}' is '${a[1]}'.", "${a[0]}er" to "The comparative of '${a[0]}' is '${a[1]}'.")))
        },
        Topic("superlatives-a2", "Superlatives: the -est / the most", CefrLevel.A2) { r, id ->
            val a = adjectives.random(r)
            a2(fill(id, "superlatives-a2", WORD_CHOICE, "This is the ___ (${a[0]}) ${a[4]}.", listOf(a[2]), "${a[0]} → the ${a[2]}.",
                listOf("most ${a[0]}" to "The superlative of '${a[0]}' is '${a[2]}'.", "${a[0]}est" to "The superlative of '${a[0]}' is '${a[2]}'.")))
        },
        Topic("much-many", "much or many?", CefrLevel.A2) { r, id ->
            val countable = r.nextBoolean(); val n = if (countable) countableNouns.random(r) else uncountableNouns.random(r)
            val right = if (countable) "many" else "much"
            a2(fill(id, "much-many", SINGULAR_PLURAL, "How ___ $n do we need?", listOf(right),
                if (countable) "'$n' is plural → many." else "'$n' is uncountable → much.",
                listOf((if (countable) "much" else "many") to if (countable) "'$n' is plural → many." else "'$n' is uncountable → much.")))
        },
        Topic("have-to", "have to / has to", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val (base, _, rest) = verbs.filter { it.first !in setOf("like", "want", "need") }.random(r); val right = if (s.third) "has" else "have"
            a2(fill(id, "have-to", MODALS, "${s.start} ___ to $base $rest.", listOf(right), "${s.start} → $right to.",
                listOf((if (s.third) "have" else "has") to "${s.start} → $right to.")))
        },
        Topic("adverbs-manner", "Adverbs: carefully, well, hard", CefrLevel.A2) { r, id ->
            val s = subjects.random(r); val (adj, adv) = adverbPairs.random(r)
            a2(fill(id, "adverbs-manner", WORD_CHOICE, "${s.start} did the job ___ ($adj).", listOf(adv), "How? → adverb: $adv.",
                if (adj != adv) listOf(adj to "Describe HOW with an adverb: $adv.") else emptyList()))
        },
    )

    val topics: List<Topic> = a1Topics + a2Topics

    val byRule: Map<String, Topic> = topics.associateBy { it.ruleId }

    fun supports(ruleId: String) = ruleId in byRule || ruleId == "sva" || ruleId == "articles"

    /** [count] drills for one rule (or mixed when [ruleId] is null or "ALL"). Never repeats a prompt within one set. */
    fun generate(ruleId: String?, count: Int, seed: Long, level: CefrLevel = CefrLevel.A1): List<Exercise> {
        val r = Random(seed)
        val pool = topics.filter { it.level == level }.ifEmpty { a1Topics }
        val topic = when (ruleId) { "sva" -> byRule["present-simple"]; "articles" -> byRule["an-vs-a"]; else -> ruleId?.let { byRule[it] } }
        val out = ArrayList<Exercise>(); val seen = HashSet<String>()
        var tries = 0
        while (out.size < count && tries < count * 20) {
            tries++
            val t = topic ?: pool.random(r)
            val e = t.make(r, "drill-${t.ruleId}-$seed-${out.size + 1}")
            if (seen.add(e.prompt + e.answers.first())) out += e
        }
        return out
    }
}
