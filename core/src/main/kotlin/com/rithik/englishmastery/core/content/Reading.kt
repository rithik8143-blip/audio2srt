package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Example
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.LessonSection
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory
import com.rithik.englishmastery.core.model.TopicCategory.*

/** Module F — Reading Comprehension. Original passages written for this app. */
internal object ReadingContent {

    private fun passage(id: String, level: CefrLevel, title: String, kind: String, topic: TopicCategory, text: String, block: Ex.() -> Unit): ReadingPassage {
        val ex = Ex("rd-$id", Skill.READING, level, MistakeCategory.READING, emptyList(), topic)
        ex.block()
        return ReadingPassage("rd-$id", level, title, kind, topic, text.trimIndent().trim(), ex.list)
    }

    val passages = listOf(
        passage("a1-market", A1, "Saturday at the Market", "Short story", EVERYDAY, """
            Every Saturday, Leela goes to the market with her father. The market is near the river. It opens at seven in the morning.
            Leela likes the fruit stalls best. She buys mangoes and bananas. Her father buys vegetables and fish.
            They always stop at a small tea stall. The owner, Mr Das, is very friendly. He knows Leela's name.
            At ten o'clock, they walk home. Their bags are heavy, but Leela is happy.
        """) {
            mcq("What is the main idea?", listOf("Leela and her father go to the market every Saturday.", "Mr Das has a tea stall.", "Mangoes are cheap."), 0, "The whole story describes their Saturday market trip.")
            mcq("Where is the market?", listOf("Near the river", "Next to Leela's school", "In a big shop"), 0, "'The market is near the river.'")
            mcq("Why do you think Mr Das knows Leela's name?", listOf("They visit his stall every week.", "He is her teacher.", "She told him yesterday."), 0, "They 'always stop' there, so he sees her often.")
            mcq("Is this a fact or an opinion: 'Leela likes the fruit stalls best'?", listOf("A fact about Leela's feelings, stated by the writer", "The writer's opinion about fruit", "A rule"), 0, "The text states what Leela likes.")
        },
        passage("a1-friend", A1, "My Friend Tom", "Description", SOCIAL, """
            Tom is my best friend. He is twenty-five years old. He is tall and he has short brown hair.
            Tom works in a bookshop. He loves books, and he reads every night. On Sundays, we play football in the park.
            Tom is funny and kind. When I am sad, he makes me laugh. I am very lucky to have a friend like Tom.
        """) {
            mcq("What does Tom do?", listOf("He works in a bookshop.", "He is a football player.", "He is a teacher."), 0, "'Tom works in a bookshop.'")
            mcq("What do they do on Sundays?", listOf("Play football", "Go to the bookshop", "Read books"), 0, "'On Sundays, we play football in the park.'")
            mcq("Which word best describes how the writer feels about Tom?", listOf("Grateful", "Angry", "Bored"), 0, "'I am very lucky to have a friend like Tom.'")
        },
        passage("a2-email", A2, "An Email from a New Colleague", "Everyday text", PROFESSIONAL, """
            Hi everyone,
            My name is Anita, and I joined the design team on Monday. Before this job, I worked for three years at a small advertising company in Pune.
            I'm still learning how things work here, so please be patient with my questions! I usually arrive at nine and leave at six.
            If you need help with posters or presentations, I'm happy to help. Also, I'm looking for people to join a lunchtime walking group. We could walk for twenty minutes after lunch, three days a week.
            Best wishes,
            Anita
        """) {
            mcq("Why did Anita write this email?", listOf("To introduce herself and suggest a walking group", "To complain about her new job", "To ask for a holiday"), 0, "She introduces herself and makes an offer and a suggestion.")
            mcq("What did Anita do before this job?", listOf("She worked at an advertising company.", "She studied design.", "She was a teacher."), 0, "'I worked for three years at a small advertising company.'")
            mcq("What can we infer about Anita?", listOf("She is friendly and wants to get to know her colleagues.", "She doesn't like her team.", "She is the manager."), 0, "She offers help and suggests a social activity.")
            mcq("How often would the walking group meet?", listOf("Three days a week", "Every day", "Once a month"), 0, "'three days a week'")
        },
        passage("a2-habit", A2, "How Habits Work", "Informational article", SCIENCE, """
            Many of the things we do every day are habits. We brush our teeth, check our phones and make tea without really thinking.
            A habit has three parts. First, there is a signal, like waking up or feeling bored. Then there is the action, such as picking up your phone. Finally, there is a reward: a good feeling.
            Because the reward feels good, the brain wants to repeat the action. After many repetitions, the action becomes automatic.
            To build a new habit, experts suggest starting very small. For example, if you want to read more, read one page every night. Small actions are easier to repeat, and repetition is what makes a habit.
        """) {
            mcq("What is the main idea?", listOf("Habits form through a repeated signal, action and reward, so small repeated actions build new habits.", "Phones are bad for us.", "Everyone should read one page every night."), 0, "The text explains how habits work and how to build them.")
            mcq("According to the text, why does the brain want to repeat an action?", listOf("Because the reward feels good", "Because it is easy", "Because experts say so"), 0, "'Because the reward feels good, the brain wants to repeat the action.'")
            order("Put the three parts of a habit in order.", listOf("A signal", "An action", "A reward"), "Signal → action → reward.")
            paragraph("Summarise the text in 2 sentences.", "Habits have a signal, an action and a reward, and the reward makes us repeat the action until it is automatic. To build a new habit, start with a very small action that is easy to repeat.",
                sentences(2), maxW(60), keeps("Keeps the key ideas", "signal", "reward", "small"), cat = MistakeCategory.READING)
        },
        passage("b1-remote", B1, "Is Working from Home the Future?", "Opinion article", PROFESSIONAL, """
            Since 2020, millions of people have worked from home. Some companies have now asked employees to return to the office, while others have closed their offices completely.
            Supporters of remote work say it saves time and money. Without a daily commute, workers can spend more time with their families or simply rest. Several surveys have found that remote workers report higher job satisfaction.
            However, critics argue that something important is lost. New employees, in particular, learn by watching experienced colleagues, and this is much harder through a screen. Some managers also believe that creative ideas come from unplanned conversations in corridors and kitchens.
            In my view, the answer is not either-or. A hybrid model — two or three days in the office — keeps the benefits of both. The real question is not where people work, but how teams communicate.
        """) {
            mcq("What is the writer's main argument?", listOf("A hybrid model is better than choosing only home or only office.", "Everyone should return to the office.", "Offices should all close."), 0, "'In my view, the answer is not either-or. A hybrid model...'")
            mcq("Which evidence supports remote work in the text?", listOf("Surveys showing higher job satisfaction", "Managers' beliefs about corridors", "New employees learning by watching"), 0, "The surveys are evidence for remote work.")
            mcq("Which sentence is an OPINION?", listOf("The real question is not where people work, but how teams communicate.", "Since 2020, millions of people have worked from home.", "Some companies have asked employees to return."), 0, "It's the writer's judgement, not a checkable fact.")
            mcq("What does 'either-or' mean here?", listOf("Choosing only one of two options", "Being unsure", "Working fewer hours"), 0, "The writer rejects choosing only home or only office.")
            paragraph("Explain the writer's argument in your own words (2–3 sentences).", "The writer thinks remote and office work both have advantages: remote work saves time, but offices help new staff learn and create ideas. So the writer recommends a hybrid model and says communication matters more than location.",
                sentences(2), Signals.contrast, cat = MistakeCategory.READING)
        },
        passage("b1-volunteer", B1, "The Library That Opened at Night", "Story", STORYTELLING, """
            When the town library announced it would close at five o'clock because of budget cuts, Ramesh was disappointed. He worked in a factory until six, and the library was the only quiet place where he could study for his accounting exams.
            He wrote a letter to the local newspaper. To his surprise, more than forty people replied: nurses, students and shift workers who had the same problem.
            Together they made a proposal. Volunteers would keep the library open from six to nine, three evenings a week, if the council paid for the electricity. The council agreed to a three-month trial.
            The trial was so successful that it became permanent. Two years later, Ramesh passed his final exam — in the same reading room, at eight o'clock at night.
        """) {
            mcq("What problem started the story?", listOf("The library was going to close earlier.", "Ramesh failed an exam.", "The factory closed."), 0, "Budget cuts meant closing at five.")
            mcq("Why were forty replies 'a surprise' to Ramesh?", listOf("He didn't expect so many people to share his problem.", "He didn't want any replies.", "The newspaper didn't print his letter."), 0, "Inference from 'to his surprise'.")
            order("Put the events in order.", listOf("The library announced earlier closing.", "Ramesh wrote to the newspaper.", "People proposed a volunteer plan.", "The council agreed to a trial.", "The evening opening became permanent."), "Follow the order of the story.")
            mcq("What is the message of the story?", listOf("People with a shared problem can solve it together.", "Libraries should close early.", "Factories are boring."), 0, "The solution came from collective action.")
            mcq("What did the council agree to pay for?", listOf("The electricity", "The volunteers' wages", "New books"), 0, "'if the council paid for the electricity'.")
            mcq("How long was the first trial?", listOf("Three months", "Two years", "Three evenings"), 0, "'The council agreed to a three-month trial.'")
        },
        passage("b2-misinfo", B2, "Why False News Travels Fast", "Informational article", CRITICAL_THINKING, """
            A widely cited analysis of social media found that false stories spread further and faster than true ones. Surprisingly, automated accounts were not the main reason; ordinary users were.
            One explanation is novelty. False stories are often more surprising than real news, and surprising information attracts attention and is more likely to be shared. Emotion plays a role too: stories that provoke anger or fear travel further than calm ones.
            Familiarity adds a further problem. Psychologists have shown that the more often we see a claim, the more believable it feels, even when we were originally told it was false. This means that repeating a myth in order to correct it can accidentally strengthen it.
            For this reason, researchers recommend leading with the truth. A good correction states the accurate fact first, mentions the myth briefly, explains why it is wrong and then repeats the fact.
        """) {
            mcq("According to the text, who mainly spread false stories?", listOf("Ordinary users", "Automated accounts", "Journalists"), 0, "'Automated accounts were not the main reason; ordinary users were.'")
            mcq("Which two factors make false stories spread, according to the second paragraph?", listOf("Novelty and emotion", "Length and grammar", "Price and speed"), 0, "Surprise (novelty) and emotion.")
            mcq("What assumption lies behind the recommendation to 'lead with the truth'?", listOf("What people see first and most often is what they tend to remember and believe.", "People never believe corrections.", "Myths are always shorter than facts."), 0, "It relies on the familiarity effect described earlier.")
            mcq("What does 'accidentally strengthen it' refer to?", listOf("Making the myth more believable by repeating it", "Making the correction longer", "Making people angry"), 0, "Repetition increases familiarity.")
            paragraph("Summarise the text in 3 sentences.", "False news spreads faster than true news, mainly because ordinary users share surprising and emotional stories. Repeated claims start to feel true, so repeating a myth to correct it can backfire. Researchers therefore suggest stating the truth first and mentioning the myth only briefly.",
                sentences(3), maxW(80), keeps("Keeps the key ideas", "false", "repeat", "truth"), cat = MistakeCategory.READING)
        },
        passage("b2-cities", B2, "Should Cars Leave the City Centre?", "Argument", DEBATE, """
            Several European cities have closed parts of their centres to private cars, and the results have been striking. Air quality improved, road accidents fell, and — contrary to shop owners' fears — many businesses reported more customers, not fewer.
            Yet the idea remains controversial elsewhere. Critics point out that not everyone can walk or cycle: elderly and disabled people, parents with small children and workers carrying tools still depend on cars. They also warn that traffic may simply move to surrounding neighbourhoods.
            These objections are serious but not decisive. Exceptions for residents, deliveries and people with disabilities can be built into any scheme, and better public transport reduces the need for cars in the first place. The strongest version of the policy is not a ban, but a redesign of streets around people rather than vehicles.
        """) {
            mcq("What is the author's position?", listOf("Car-free centres are a good idea if designed with exceptions and better transport.", "Cars should be banned everywhere with no exceptions.", "The idea is too controversial to try."), 0, "'These objections are serious but not decisive...'")
            mcq("What did shop owners fear?", listOf("That they would lose customers", "That air quality would fall", "That roads would be closed forever"), 0, "'contrary to shop owners' fears — many businesses reported more customers.'")
            mcq("How does the author deal with the counter-arguments?", listOf("Acknowledges them and proposes solutions", "Ignores them", "Agrees with them completely"), 0, "'serious but not decisive' + exceptions and transport.")
            mcq("Evaluate: does the text prove that every city should close its centre to cars?", listOf("No — it gives examples from some cities, which may not apply everywhere.", "Yes — it proves it for all cities.", "Yes — because critics are wrong."), 0, "Evidence from several cities supports, but doesn't prove, a universal claim.")
        },
        passage("c1-assumptions", C1, "The Invisible Starting Point", "Analytical essay", PHILOSOPHY, """
            Every argument rests on premises, but the most influential premises are often the ones nobody states. When a city council debates whether to widen a road to reduce traffic, the discussion usually focuses on cost and construction time. Rarely does anyone question the assumption that more road space will, in the long run, mean less traffic.
            Transport researchers have repeatedly observed the opposite effect, known as induced demand: new capacity makes driving more attractive, so more people drive, and congestion returns. The road was not badly built; the reasoning was built on an unexamined belief.
            This pattern extends well beyond transport. Hiring decisions assume that interviews predict performance; schools assume that grades measure learning; individuals assume that more choice brings more satisfaction. Each assumption contains some truth, which is precisely what makes it so difficult to notice when it fails.
            The remedy is not universal scepticism, which would make decisions impossible. It is the discipline of asking, before committing to a costly course of action, what would have to be true for this decision to succeed — and whether anyone has actually checked.
        """) {
            mcq("What is the central claim of the essay?", listOf("Unstated assumptions strongly shape decisions and should be identified before costly choices.", "Roads should never be widened.", "Interviews are useless."), 0, "The road example illustrates a general claim about assumptions.")
            mcq("What role does the road example play?", listOf("It illustrates how an unexamined assumption can lead to a failed decision.", "It is the main topic of the essay.", "It shows that engineers are careless."), 0, "'The road was not badly built; the reasoning was built on an unexamined belief.'")
            mcq("Why, according to the author, are such assumptions hard to notice?", listOf("Because each contains some truth", "Because they are written in law", "Because people are lazy"), 0, "'Each assumption contains some truth, which is precisely what makes it so difficult to notice.'")
            mcq("What does the author reject as a solution?", listOf("Universal scepticism", "Asking what would have to be true", "Checking assumptions"), 0, "'The remedy is not universal scepticism.'")
            paragraph("Explain the author's argument and evaluate whether the conclusion is convincing.", "The author argues that hidden assumptions, like the belief that wider roads reduce traffic, often cause decisions to fail. The conclusion — to ask what must be true before a costly decision — is convincing because it is practical, although the essay offers only a few examples and doesn't show how often assumptions are actually wrong.",
                sentences(2), Signals.contrast, minW(40), cat = MistakeCategory.READING)
        },
        passage("c1-science", C1, "When the Advice Changes", "Analytical article", SCIENCE, """
            Public frustration with science often peaks when advice changes. One year, a food is said to be harmful; a few years later, it is said to be healthy in moderation. To many people, this looks like evidence that scientists do not know what they are talking about.
            Yet revision is not a malfunction of science; it is its central mechanism. Early studies are frequently small, and small studies produce unstable results. As larger and better-designed studies accumulate, estimates move — sometimes dramatically.
            The difficulty lies less in the science than in its communication. Preliminary findings are routinely presented with a confidence they have not earned, and corrections receive a fraction of the attention. A more honest public conversation would distinguish clearly between 'we have strong, replicated evidence' and 'one study suggests'. That distinction would not eliminate surprises, but it would make changes look like what they usually are: progress.
        """) {
            mcq("According to the author, why do scientific findings change?", listOf("Larger and better studies replace early, small ones.", "Scientists are careless.", "Food changes over time."), 0, "'As larger and better-designed studies accumulate, estimates move.'")
            mcq("Where does the author locate the main problem?", listOf("In how science is communicated", "In the scientific method", "In public intelligence"), 0, "'The difficulty lies less in the science than in its communication.'")
            mcq("Which word best describes the author's tone?", listOf("Analytical and constructive", "Angry and dismissive", "Humorous and light"), 0, "The author explains and proposes a solution calmly.")
            mcq("What does the author imply about the public's frustration?", listOf("It is understandable but based on a misunderstanding of how science works.", "It is completely unjustified.", "It proves science is unreliable."), 0, "The frustration is explained, not mocked.")
        },
        passage("c2-progress", C2, "The Paradox of Progress", "Philosophical essay", PHILOSOPHY, """
            By almost any material measure, people in most countries live better than their great-grandparents did: they live longer, are better fed and have access to knowledge their ancestors could not have imagined. Yet surveys of life satisfaction have risen far more modestly than income, and in some wealthy societies they have barely moved at all.
            One familiar explanation is adaptation: improvements quickly become the new normal, and the pleasure they bring fades. Another is comparison: if satisfaction depends partly on our position relative to others, then general prosperity, which raises everyone, cannot raise everyone's relative position.
            Neither explanation, however, implies that progress is futile. Lower child mortality is not less valuable because parents take it for granted; on the contrary, the very fact that a terrible fear has become unimaginable is a measure of how much has changed. The paradox, then, may lie less in progress itself than in our habit of measuring it by how it feels rather than by what it has removed.
        """) {
            mcq("What is the 'paradox' the essay addresses?", listOf("Material life has improved greatly, but reported satisfaction has risen much less.", "People are poorer but happier.", "Progress always causes unhappiness."), 0, "The first paragraph sets up the contrast.")
            mcq("Which two explanations are offered?", listOf("Adaptation and social comparison", "Genetics and climate", "Advertising and politics"), 0, "Paragraph two.")
            mcq("What is the author's final position?", listOf("Progress is valuable even if it is not felt; we should judge it by the suffering it removed.", "Progress is futile.", "Satisfaction surveys are wrong."), 0, "'...measuring it by how it feels rather than by what it has removed.'")
            mcq("Which statement would the author most likely DISAGREE with?", listOf("Since people don't feel happier, economic development has been pointless.", "Adaptation reduces the pleasure of improvements.", "Lower child mortality is a major achievement."), 0, "The author explicitly says progress is not futile.")
            paragraph("Evaluate the author's conclusion: is it convincing? Consider at least one limitation.", "The conclusion is persuasive because it separates the value of an improvement from how it feels, which explains why satisfaction data can understate progress. However, the author doesn't address whether some forms of progress create new problems, such as stress or inequality, that might also explain stagnant satisfaction.",
                Signals.contrast, Signals.hedge.copy(label = "Evaluates with appropriate certainty"), minW(45), cat = MistakeCategory.READING)
        },
        passage("c2-language", C2, "What We Lose in Translation", "Reflective essay", STORYTELLING, """
            Translators like to say that every translation is an interpretation, but the claim understates the problem. Interpretation implies a single meaning waiting to be found, whereas much of what makes a sentence alive — its rhythm, its ambiguity, its echo of other sentences — has no stable meaning at all.
            Consider a phrase that a grandmother uses to end every argument. In its original language it may carry a proverb's authority, a regional accent and a lifetime of family jokes. Rendered into another language, it becomes merely a sentence. Nothing in it is mistranslated; everything in it is lost.
            Bilingual speakers often report that they feel like slightly different people in each language. This is not affectation. Languages make different distinctions obligatory and others optional, and over a lifetime these small pressures shape what a speaker habitually notices. To learn a language deeply, then, is not only to acquire new words for old thoughts; it is, to some extent, to acquire new thoughts.
        """) {
            mcq("Why does the author say the claim 'every translation is an interpretation' understates the problem?", listOf("Because much of a sentence's life has no single stable meaning to interpret", "Because translators are often wrong", "Because some languages have no grammar"), 0, "'Interpretation implies a single meaning...'")
            mcq("What does the grandmother example show?", listOf("A phrase can be translated accurately and still lose most of its significance.", "Grandmothers speak more than one language.", "Proverbs cannot be written down."), 0, "'Nothing in it is mistranslated; everything in it is lost.'")
            mcq("How certain is the author's final claim?", listOf("Moderately — it is qualified with 'to some extent'.", "Absolutely certain.", "The author says it is false."), 0, "'to some extent' hedges the claim.")
        },
    ) + com.rithik.englishmastery.core.content.a1.A1Readings.passages + com.rithik.englishmastery.core.content.a2.A2Readings.passages + com.rithik.englishmastery.core.content.b1.B1Readings.passages + com.rithik.englishmastery.core.content.b2.B2Readings.passages

    val lessons: List<Lesson> = passages.groupBy { it.level }.flatMap { (_, list) ->
        list.mapIndexed { i, p ->
            Lesson("lesson-${p.id}", Module.READING, p.level, i + 1, p.title, "${p.kind} · ${p.topic.title}",
                listOf(LessonSection(p.kind, p.text, emptyList()),
                    LessonSection("How to read it", readingTip(p.level), listOf(Example("Read once for the main idea, then again for detail.")))),
                p.questions, emptyList(), 15)
        }
    }

    private fun readingTip(level: CefrLevel) = when (level) {
        A1, A2 -> "Read the whole text once. Ask: who, what, where, when? Then answer the questions, finding the exact sentence that gives each answer."
        B1, B2 -> "First find the main idea (often in the first or last paragraph). Then separate facts from opinions and notice the evidence the writer uses."
        C1, C2 -> "Identify the central claim, the role of each example, the assumptions behind the argument and how certain the author is. Then evaluate whether the conclusion follows."
    }
}
