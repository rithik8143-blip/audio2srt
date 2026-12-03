package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.CefrLevel.*
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.SpeakingPrompt
import com.rithik.englishmastery.core.model.TopicCategory
import com.rithik.englishmastery.core.model.TopicCategory.*
import com.rithik.englishmastery.core.model.TopicTriple

/** Topic library: every topic has beginner, intermediate and advanced versions. */
internal object Topics {
    val all = listOf(
        TopicTriple("t-routine", EVERYDAY, "Describe your daily routine.", "How has your daily routine changed in the last five years, and why?", "To what extent do routines free us, and to what extent do they limit us?"),
        TopicTriple("t-food", EVERYDAY, "What is your favourite food?", "How do food habits differ between generations in your family?", "How does what we eat reflect culture, economics and identity?"),
        TopicTriple("t-decision", CRITICAL_THINKING, "How can you make a good decision?", "Why do people sometimes believe false information?", "How do assumptions influence human reasoning and decision-making?"),
        TopicTriple("t-evidence", CRITICAL_THINKING, "How do you know if a news story is true?", "Why is it important to check more than one source?", "When is it reasonable to trust experts you cannot verify yourself?"),
        TopicTriple("t-happiness", PHILOSOPHY, "What makes you happy?", "Is happiness more about circumstances or attitude?", "Is a meaningful life the same as a happy life?"),
        TopicTriple("t-freedom", PHILOSOPHY, "What does 'free time' mean to you?", "Should people be free to make choices that harm only themselves?", "Can a person be free if their desires are shaped by society?"),
        TopicTriple("t-work", PROFESSIONAL, "Describe your job or studies.", "How would you explain a delay in a project to your manager?", "How should leaders communicate bad news to a team?"),
        TopicTriple("t-meeting", PROFESSIONAL, "How do you introduce yourself at work?", "How can meetings be made more useful?", "What makes a presentation persuasive without being manipulative?"),
        TopicTriple("t-memory", STORYTELLING, "Tell me about a happy day you remember.", "Tell a story about a mistake that taught you something.", "How do the stories we tell about ourselves shape who we become?"),
        TopicTriple("t-journey", STORYTELLING, "Describe a trip you took.", "Tell the story of a difficult journey.", "Why are journeys such common metaphors for life in literature?"),
        TopicTriple("t-phones", SCIENCE, "How do you use your phone every day?", "How has technology changed the way people learn?", "Should societies slow down the development of powerful technologies?"),
        TopicTriple("t-science", SCIENCE, "Why is the sky blue? (Explain simply.)", "How does exercise affect the brain?", "Why do scientific findings sometimes change, and what does that mean for public trust?"),
        TopicTriple("t-uniforms", DEBATE, "Do you like school uniforms?", "Should students wear uniforms? Give arguments for and against.", "Do rules about appearance protect equality or suppress individuality?"),
        TopicTriple("t-cities", DEBATE, "Do you prefer the city or the countryside?", "Should cars be banned from city centres?", "Is economic growth compatible with environmental protection?"),
        TopicTriple("t-friends", SOCIAL, "Describe your best friend.", "How do friendships change as people get older?", "Can online relationships be as meaningful as face-to-face ones?"),
        TopicTriple("t-conflict", SOCIAL, "How do you say sorry to a friend?", "How should you handle a disagreement with a colleague?", "What role does empathy play in resolving conflict?"),
    )
}

internal object SpeakingContent {

    private fun p(id: String, level: CefrLevel, topic: TopicCategory, kind: String, prompt: String, prep: List<String>, model: String, useful: List<String>) =
        SpeakingPrompt(id, level, topic, kind, prompt, prep,
            when (level) { A1, A2 -> 60; B1 -> 120; B2 -> 180; C1 -> 180; C2 -> 300 }, model, useful)

    val prompts = listOf(
        // ---- Everyday
        p("sp-ev-a1", A1, EVERYDAY, "Describe your routine", "Describe your daily routine. What do you do in the morning, afternoon and evening?",
            listOf("Morning: wake up, breakfast", "Afternoon: work or study", "Evening: relax, dinner"),
            "I wake up at six o'clock. First, I drink a glass of water and have breakfast. Then I go to work by bus. I work from nine to five. In the evening, I cook dinner and watch a film. I go to bed at ten.",
            listOf("first", "then", "in the evening", "I usually")),
        p("sp-ev-b1", B1, EVERYDAY, "Describe an experience", "Describe a time when your daily routine was suddenly interrupted. What happened, and how did you adapt?",
            listOf("Set the scene: when and where", "What happened", "How you reacted", "What you learned"),
            "Last monsoon, our area lost electricity for three days. At first it was frustrating, because I couldn't work or charge my phone. But after the first evening, something changed: my family sat together, talked and played cards by candlelight. I started going to bed earlier and waking up with the sun. When the power came back, I kept one habit — no screens after nine. It reminded me how much my routine depends on technology, and how quickly we can adapt.",
            listOf("at first", "because", "after that", "it reminded me", "I learned that")),
        p("sp-ev-c1", C1, EVERYDAY, "Explain a complex subject", "To what extent do routines free us, and to what extent do they limit us?",
            listOf("Define routine", "How routines free us (decisions, energy)", "How they limit us (rigidity, missed chances)", "Your balanced view"),
            "Routines are often seen as the opposite of freedom, but I'd argue they are one of its foundations. By automating small decisions — when to wake up, what to eat for breakfast — routines save mental energy for choices that matter. Many writers and scientists have relied on strict daily schedules for exactly this reason. However, routines can also harden into rigidity. When we follow them without reflection, we stop noticing opportunities, and change begins to feel threatening. The key distinction, I think, is between routines we choose and routines we simply inherit. A routine that is reviewed regularly frees us; one that is never questioned slowly limits us.",
            listOf("I'd argue", "however", "the key distinction", "to some extent", "on the other hand")),
        // ---- Critical thinking
        p("sp-ct-a2", A2, CRITICAL_THINKING, "Explain an opinion", "How can you make a good decision? Give two tips.",
            listOf("Tip 1 + reason", "Tip 2 + reason", "Short conclusion"),
            "I think you can make a good decision in two ways. First, get enough information. For example, before I buy a phone, I read reviews. Second, don't decide when you are angry or tired, because emotions can change your opinion. So, information and a calm mind help you decide well.",
            listOf("first", "second", "because", "for example", "so")),
        p("sp-ct-b2", B2, CRITICAL_THINKING, "Explain a complex subject", "Why do people sometimes believe false information? Explain at least two reasons and suggest one solution.",
            listOf("Reason 1: emotion / repetition", "Reason 2: trust in the source / social identity", "Solution", "Conclusion"),
            "People believe false information for psychological rather than intellectual reasons. The first reason is repetition: the more often we hear a claim, the more familiar and therefore true it feels. The second is identity. If a story supports what our group already believes, accepting it feels like loyalty, while questioning it feels like betrayal. Because of this, simply presenting facts rarely works. A better approach is to slow down sharing — for instance, asking ourselves where a claim comes from before forwarding it. In short, misinformation spreads not because people are stupid but because it fits how human minds naturally work.",
            listOf("the first reason", "the second", "because of this", "for instance", "in short")),
        p("sp-ct-c2", C2, CRITICAL_THINKING, "Present an argument", "How do assumptions influence human reasoning and decision-making? Speak for five minutes, using examples from different areas of life.",
            listOf("Define assumptions", "Example: personal life", "Example: work or science", "Why assumptions are necessary", "When they become dangerous", "How to manage them"),
            "Every act of reasoning begins somewhere, and that starting point is rarely examined. Assumptions are beliefs we treat as true without checking them — not because we are careless, but because checking everything would be impossible. In everyday life, we assume the bus will come and that the food we buy is safe; these assumptions let us function. In organisations, however, unexamined assumptions can be costly. A company may assume that customers want more features when they actually want simplicity. Scientists, too, work within assumptions, which is why major discoveries often begin when someone questions what everyone else takes for granted. The danger, then, is not having assumptions but forgetting that they are assumptions. A practical safeguard is to ask, before any important decision: what would have to be true for this to be a good choice? Making those conditions explicit turns hidden beliefs into testable claims. Ultimately, good reasoning is less about eliminating assumptions than about holding them lightly enough to revise them.",
            listOf("in everyday life", "however", "the danger, then", "a practical safeguard", "ultimately", "arguably")),
        // ---- Philosophy
        p("sp-ph-a1", A1, PHILOSOPHY, "Explain an opinion", "What makes you happy? Talk about two or three things.",
            listOf("Thing 1", "Thing 2", "Why"),
            "Many things make me happy. My family makes me happy because we laugh together. Music also makes me happy. I listen to songs every evening. And I am happy when I help my friends.",
            listOf("makes me happy", "because", "also", "and")),
        p("sp-ph-b2", B2, PHILOSOPHY, "Compare viewpoints", "Is happiness more about circumstances or attitude? Present both views and your conclusion.",
            listOf("View 1: circumstances (money, health, safety)", "View 2: attitude (gratitude, mindset)", "Evidence or examples", "Your conclusion"),
            "There are two main views on this question. The first holds that happiness depends on circumstances: health, financial security and safe relationships. This is clearly true at a basic level — it is hard to be happy while hungry or in danger. The second view argues that attitude matters more, since people in similar situations often report very different levels of satisfaction. For example, practising gratitude has been linked to better well-being. In my view, both are right at different levels: circumstances set a floor, but above that floor, attitude makes the bigger difference.",
            listOf("the first holds that", "the second view argues", "for example", "in my view", "both are right")),
        p("sp-ph-c1", C1, PHILOSOPHY, "Explain an abstract idea", "Is a meaningful life the same as a happy life? Define both terms and explain the difference.",
            listOf("Define happiness", "Define meaning", "Example where they diverge", "Significance"),
            "Happiness and meaning are often treated as the same thing, but they can pull in different directions. Happiness is largely about how we feel in the present — comfort, pleasure, the absence of stress. Meaning is about how our lives connect to something beyond the moment: people we care for, work we believe in, values we live by. The two diverge most clearly in hard experiences. Raising a child or caring for a sick parent may involve exhaustion and worry, yet people often describe these periods as the most meaningful of their lives. This distinction matters because a life designed purely for happiness may avoid exactly the commitments that make it meaningful.",
            listOf("are often treated as", "is largely about", "diverge", "this distinction matters because")),
        p("sp-ph-c2", C2, PHILOSOPHY, "Present an argument", "Can a person be truly free if their desires are shaped by society? Speak for five minutes.",
            listOf("Distinguish freedom of action from freedom of will", "How society shapes desires", "Argument that this limits freedom", "Counter-argument", "Your qualified position"),
            "This question forces us to distinguish two kinds of freedom. Freedom of action is the ability to do what we want without interference. Freedom of will, by contrast, concerns whether our wants are genuinely our own. Society clearly shapes our desires — through family, advertising, language and culture — so it might seem that no one is truly free. Yet this argument proves too much. If shaped desires were unfree, then every desire would be unfree, since no human grows up outside society. A more useful standard, I would suggest, is reflective endorsement: a desire is our own if, on reflection and with full information, we would still choose it. On that view, freedom is not a state we are born into but a capacity we develop — the ability to examine our influences rather than simply obey them.",
            listOf("by contrast", "yet this argument proves too much", "I would suggest", "on that view", "rather than")),
        // ---- Professional
        p("sp-pr-a2", A2, PROFESSIONAL, "Describe your work", "Describe your job or your studies. What do you do, and what do you like about it?",
            listOf("What you do", "A typical task", "What you like"),
            "I work as an accountant in a small company. Every day I check bills and prepare reports. Sometimes I meet clients. I like my job because I enjoy working with numbers, and my colleagues are very helpful.",
            listOf("I work as", "every day", "sometimes", "I like it because")),
        p("sp-pr-b1", B1, PROFESSIONAL, "Give instructions", "Explain to a new colleague how to do one task in your job or studies, step by step.",
            listOf("Goal of the task", "Step 1, 2, 3", "A common mistake to avoid", "Check the result"),
            "I'll explain how to submit a weekly report. First, open the shared folder and copy last week's template. Then update the numbers in the summary table — make sure you use this week's dates. After that, write two or three sentences about any problems. A common mistake is forgetting to attach the data file, so always check the attachment before sending. Finally, email it to the manager by Friday noon.",
            listOf("first", "then", "after that", "make sure", "a common mistake is", "finally")),
        p("sp-pr-b2", B2, PROFESSIONAL, "Problem and solution", "Your project is two weeks late. Explain the situation to your manager: the problem, the cause, your solution and the new timeline.",
            listOf("State the delay clearly", "Cause (no excuses)", "Solution", "New timeline and risk"),
            "I'd like to update you on the project timeline. We're currently about two weeks behind schedule. The main cause is that the client changed the requirements for the payment module after we had already built it. To recover, I propose that we move one developer from testing to development for the next ten days and start testing the other modules in parallel. With this plan, we can deliver by the 24th. The main risk is that testing becomes rushed, so I'd like us to agree on which features are essential for launch.",
            listOf("I'd like to update you", "the main cause is", "I propose that", "with this plan", "the main risk is")),
        p("sp-pr-c1", C1, PROFESSIONAL, "Professional presentation", "Give a short presentation: How should leaders communicate bad news to a team?",
            listOf("Introduction with roadmap", "Principle 1: speed and honesty", "Principle 2: context and reasons", "Principle 3: next steps and support", "Conclusion"),
            "Today I'd like to look at how leaders can deliver bad news without losing their team's trust. I'll cover three principles: timing, transparency and direction. First, timing. Bad news rarely improves with age; rumours fill the silence, and they are usually worse than the truth. Second, transparency. People can accept difficult decisions far more easily when they understand the reasons, even if they disagree with them. Third, direction. The final part of the message should focus on what happens next and what support is available. To sum up, communicating bad news well isn't about softening the message; it's about respecting people enough to tell them early, explain honestly and help them move forward.",
            listOf("today I'd like to", "I'll cover", "first", "second", "to sum up")),
        // ---- Storytelling
        p("sp-st-a1", A1, STORYTELLING, "Tell a story", "Tell me about a happy day you remember.",
            listOf("When", "Where", "Who", "What happened", "Feeling"),
            "My happiest day was my sister's wedding. It was in December. All my family was there. We danced and ate delicious food. I was very happy because everyone was together.",
            listOf("it was", "we", "I was very happy because")),
        p("sp-st-b1", B1, STORYTELLING, "Tell a story", "Tell a story about a mistake that taught you something important.",
            listOf("Background", "The mistake", "Consequence", "Lesson"),
            "When I started my first job, I wanted to impress my manager, so I agreed to every task she gave me. One week, I promised to finish three reports by Friday. I worked late every night, but on Friday I had finished only one, and it was full of errors. My manager wasn't angry, but she told me something I still remember: saying yes to everything is a way of saying no to quality. Since then, I always check my workload before I agree to a deadline.",
            listOf("when I started", "one week", "but", "since then")),
        p("sp-st-c2", C2, STORYTELLING, "Storytelling technique", "How do the stories we tell about ourselves shape who we become? Include a short personal or imagined story to illustrate your point.",
            listOf("Hook: a brief story", "Idea: narrative identity", "How stories shape choices", "Risk: limiting stories", "Conclusion"),
            "When my grandfather lost his shop in a flood, he could have told that story as the end of his career. Instead, he always called it 'the day I started again'. That single framing shaped the next twenty years of his life. Psychologists call this narrative identity: the internal story through which we interpret our past and imagine our future. Such stories are not neutral records; they select, emphasise and explain. Someone who tells their life as a series of setbacks will tend to read new challenges as further proof of bad luck, whereas someone who tells it as a story of recovery will look for the next opportunity. The danger lies in stories that harden into destiny. The encouraging implication is that, while we cannot change what happened, we can often change the story we tell about it — and, in doing so, change what happens next.",
            listOf("instead", "such stories", "whereas", "the danger lies in", "the encouraging implication")),
        // ---- Science & technology
        p("sp-sc-a2", A2, SCIENCE, "Describe how you use technology", "How do you use your phone every day? What is good and bad about it?",
            listOf("Uses", "Good things", "Bad things"),
            "I use my phone for many things. In the morning I check the news and messages. At work I use maps and the calculator. It is very useful, but sometimes I use it too much at night, and then I can't sleep well.",
            listOf("I use it for", "it is useful", "but", "sometimes")),
        p("sp-sc-b2", B2, SCIENCE, "Explain a complex subject", "Explain how exercise affects the brain to someone who has never studied biology.",
            listOf("Simple overview", "Blood flow and oxygen", "Mood chemicals", "Memory and learning", "Practical advice"),
            "Exercise doesn't just change your body; it changes your brain too. When you move, your heart pumps more blood, and that means more oxygen and energy reach your brain. Exercise also releases chemicals that improve your mood and reduce stress — that's why people often feel calmer after a walk. Over time, regular exercise seems to help the part of the brain involved in memory, so it may even make learning easier. The practical message is simple: you don't need a gym. Thirty minutes of brisk walking most days is enough to see benefits.",
            listOf("when you", "that means", "that's why", "over time", "the practical message is")),
        p("sp-sc-c1", C1, SCIENCE, "Explain a complex subject", "Why do scientific findings sometimes change, and what does that mean for public trust in science?",
            listOf("How science works: provisional knowledge", "Why findings change", "Why this feels like inconsistency to the public", "How to communicate uncertainty"),
            "Science is often presented as a list of facts, but it is better understood as a method for correcting mistakes. Findings change because new evidence appears, measurements improve, or earlier studies turn out to have been too small. From the inside, this is a sign that the system is working. From the outside, however, it can look like experts don't know what they are talking about. Part of the problem lies in how findings are communicated: early results are often reported with more certainty than they deserve. If scientists and journalists were clearer about levels of confidence — distinguishing 'we're fairly sure' from 'this is a first indication' — changes in advice would seem less like contradictions and more like progress.",
            listOf("it is better understood as", "from the inside", "from the outside, however", "part of the problem lies in")),
        // ---- Debate
        p("sp-db-a1", A1, DEBATE, "Explain an opinion", "Do you prefer the city or the countryside? Why?",
            listOf("Your choice", "Reason 1", "Reason 2"),
            "I prefer the countryside. It is quiet and the air is clean. In the city there are many cars and it is very noisy. I like to walk in nature.",
            listOf("I prefer", "because", "it is", "I like")),
        p("sp-db-b1", B1, DEBATE, "Present an argument", "Should students wear uniforms? Give arguments for and against, and your opinion.",
            listOf("For: equality, belonging", "Against: self-expression, cost", "Your opinion + reason"),
            "There are good arguments on both sides. On the one hand, uniforms make students more equal, because nobody feels pressure to wear expensive clothes. They also create a sense of belonging to the school. On the other hand, uniforms can limit self-expression, and they can be expensive for some families. In my opinion, uniforms are a good idea for younger students, but older students should have more freedom.",
            listOf("on the one hand", "on the other hand", "in my opinion", "because")),
        p("sp-db-c2", C2, DEBATE, "Debate and argumentation", "Is economic growth compatible with environmental protection? Argue a position and respond to the strongest objection.",
            listOf("Your claim", "Evidence and mechanism", "Strongest objection", "Response", "Conclusion with conditions"),
            "My position is that growth and environmental protection are compatible, but only under specific conditions. Several economies have increased their output while reducing emissions, largely by changing how energy is produced. That shows the link between growth and pollution is not a law of nature. The strongest objection is that these reductions are too slow and partly achieved by moving heavy industry abroad. That criticism is valid, and it means we cannot rely on growth alone to solve the problem. However, it doesn't follow that we must stop growing; rather, it follows that growth must be steered — through carbon pricing, investment in clean infrastructure and honest accounting of imported emissions. Compatibility, in short, is possible but not automatic.",
            listOf("my position is that", "the strongest objection is", "that criticism is valid", "however, it doesn't follow", "in short")),
        // ---- Social
        p("sp-so-a2", A2, SOCIAL, "Describe a person", "Describe your best friend. What do they look like, and what are they like?",
            listOf("Appearance", "Personality", "What you do together"),
            "My best friend is Kiran. He is tall and has short black hair. He is funny and very kind. We met at school ten years ago. On weekends we play cricket or watch films together.",
            listOf("he/she is", "has", "we met", "together")),
        p("sp-so-b2", B2, SOCIAL, "Describe a problem and solution", "How should you handle a disagreement with a colleague? Describe a strategy and give an example.",
            listOf("Principle: separate person and problem", "Steps", "Example", "Result"),
            "The most important principle is to separate the person from the problem. First, I'd try to understand their point of view by asking questions rather than defending my own position straight away. Then I'd focus on the goal we both share. For example, a colleague and I once disagreed about whether to launch a feature early. Once we agreed that our real goal was customer satisfaction, we decided to release it to a small group first. As a result, we both got what we needed, and the relationship actually improved.",
            listOf("the most important principle", "first", "then", "for example", "as a result")),
        p("sp-so-c1", C1, SOCIAL, "Expressing subtle distinctions", "Can online relationships be as meaningful as face-to-face ones? Express a nuanced view.",
            listOf("What makes a relationship meaningful", "What online relationships offer", "What they may lack", "Nuanced conclusion"),
            "Whether online relationships can be as meaningful depends on what we mean by 'meaningful'. If meaning comes from mutual understanding and support, then online relationships clearly can qualify — many people have found close friends through shared interests long before meeting them. What online relationships may lack, however, is the shared physical experience: being present in a crisis, noticing small changes in someone's mood. I'd say, then, that online relationships can be equally deep but are often less resilient, unless they eventually extend into other parts of life.",
            listOf("depends on what we mean by", "clearly can", "what they may lack, however", "I'd say, then")),
    )

    /** Module D lessons: technique first, then practice through the prompts. */
    val lessons: List<Lesson> = listOf(
        lesson("sp-a1-basics", Module.SPEAKING_FLUENCY, A1, 1, "Speaking in complete sentences", "Short, clear, complete answers") {
            section("Answer in sentences", "Instead of one word, answer with a full sentence. Then add one more detail.",
                "Q: Do you like tea? ✗ 'Yes.'", "Q: Do you like tea? 'Yes, I like tea. I drink it every morning.'")
            section("The speaking workflow", "1. Read the prompt. 2. Prepare: note 3 key words. 3. Record. 4. Listen. 5. Read the transcript (if available). 6. Compare with the model answer. 7. Note one improvement. 8. Record again.")
            section("Honest feedback", "The app can measure timing and pauses, and transcribe speech on devices that support on-device recognition. It cannot judge pronunciation or confidence, so you will rate those yourself with a simple checklist.")
            exercises(MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics")) {
                mcq("Which is the best spoken answer to 'Where do you work?'", listOf("I work in a hospital in the city centre.", "Hospital.", "Work hospital city."), 0, "A complete sentence with one detail.")
                free("Prepare: write the first two sentences you would say to introduce yourself.", "Hello, my name is Asha. I'm a nurse, and I live in Kochi.", sentences(2), minW(10))
                free("Prepare: three key words you would use to describe your daily routine.", "wake up, office, cooking", minW(3), cat = MistakeCategory.THOUGHT_ORGANIZATION)
            }
        },
        lesson("sp-a2-describe", Module.SPEAKING_FLUENCY, A2, 1, "Describing people, places and experiences", "Use details and simple linking words") {
            section("Describe with three layers", "1. What/who it is. 2. Two details (look, feel, do). 3. Why it matters to you.",
                "This is my grandmother's village. It has narrow streets and a big old temple. I love it because I spent every summer there.")
            section("Link your sentences", "and, but, because, so, then — these make speech flow instead of sounding like a list.")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("main-idea")) {
                mcq("Which description flows best?", listOf("My room is small, but it's bright because it has a big window.", "Room small. Window big. Bright.", "My room is small. It is bright. It has a window. It is big."), 0, "Linking words connect ideas.")
                describe("Plan a 1-minute description of your favourite place: write the three layers in short notes.", "What: the lake near my town. Details: calm water, birds in the morning. Why: I go there to think.", minW(12),
                    anyOf("Says why it matters", "because", "i love", "i like", "why", "important"))
            }
        },
        lesson("sp-b1-opinion", Module.SPEAKING_FLUENCY, B1, 1, "Explaining opinions and telling stories", "PEEC for opinions; setting, events and ending for stories") {
            section("Opinions with PEEC", "Point → Explanation → Example → Conclusion works well in speech. It stops you from rambling.")
            section("Stories", "Set the scene (when, where, who) → what happened (past simple, past continuous) → the turning point → how it ended and what it meant.")
            section("Buying time naturally", "Use short phrases to think without long silences: 'That's an interesting question.' 'Let me think...' 'The main thing is...'")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("peec")) {
                mcq("Which phrase helps you think without a long silence?", listOf("That's a good question — let me think.", "Umm... umm... umm...", "I don't know."), 0, "Natural fillers buy time.")
                paragraph("Write the outline you would use to answer: 'Is it better to read books or watch films?' (one line per PEEC step)", "Point: books are better for imagination. Explanation: you create the images yourself. Example: I still remember how I imagined Hogwarts before the films. Conclusion: books train the mind in a way films can't.",
                    Signals.example, minW(25))
            }
        },
        lesson("sp-b2-argue", Module.SPEAKING_FLUENCY, B2, 1, "Arguments, problems and solutions", "Speak for two to three minutes with a clear structure") {
            section("Structure longer answers", "For 2–3 minutes, signal your structure: 'There are two reasons...', 'The first...', 'Another important point...', 'To sum up...'.")
            section("Problem → solution in speech", "Describe the problem concretely, explain the cause, propose a solution and state the result.")
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("argument-structure")) {
                mcq("Which opening signals structure best?", listOf("I'd like to make two points: one about cost and one about time.", "So, yeah, well, anyway.", "Cost time things."), 0, "It tells the listener what to expect.")
                paragraph("Outline a 2-minute answer to: 'Should cars be banned from city centres?' Include a counter-argument.", "Claim: partly yes. Reason: cleaner air, safer streets. Evidence: pedestrian zones often increase shop visits. Counter: deliveries and disabled access. Response: allow permits. Conclusion: ban private cars, not all vehicles.",
                    Signals.counter, minW(30))
            }
        },
        lesson("sp-c1-present", Module.SPEAKING_FLUENCY, C1, 1, "Presentations and complex explanations", "Signposting, emphasis and handling questions") {
            section("Signposting", "Introduction with roadmap → clear section transitions ('Turning now to...') → summary.")
            section("Emphasis", "Use cleft sentences and pauses to highlight key ideas: 'What really matters here is...'.")
            section("Handling questions", "Restate the question, answer directly, and admit uncertainty honestly: 'I don't have the exact figure, but the trend is clear.'")
            exercises(MistakeCategory.STYLE, listOf("intro-conclusion")) {
                mcq("Which is the best transition between sections?", listOf("Turning now to the costs, ...", "And then another thing...", "Next slide."), 0, "A clear signpost names the next topic.")
                paragraph("Write the first 30 seconds of a talk explaining a complex subject from your field.", "Today I want to explain why most software projects run late. I'll focus on three causes: unclear requirements, hidden complexity and optimistic estimates. Let's start with the one that causes the most damage: unclear requirements.",
                    anyOf("Includes a roadmap", "i'll", "i will", "first", "three", "two", "focus on"), minW(30))
            }
        },
        lesson("sp-c2-nuance", Module.SPEAKING_FLUENCY, C2, 1, "Nuance, debate and long-form speaking", "Five minutes of precise, flexible speech") {
            section("Long-form speaking", "For five minutes, plan 4–6 stages and one memorable example. Vary sentence length and use summaries between stages.")
            section("Subtle distinctions", "Distinguish similar ideas precisely: 'That's not quite a contradiction; it's a tension.' Express degrees of certainty instead of absolute claims.")
            exercises(MistakeCategory.STYLE, listOf("qualification")) {
                mcq("Which sentence expresses a subtle distinction?", listOf("It isn't that the policy failed; it's that it succeeded at the wrong goal.", "The policy was bad.", "The policy was very very bad."), 0, "It distinguishes two kinds of failure.")
                paragraph("Outline a 5-minute talk on 'Is economic growth compatible with environmental protection?' with at least five stages.", "1. Claim: compatible under conditions. 2. Evidence: decoupling in some economies. 3. Mechanism: energy transition. 4. Objection: too slow, offshored emissions. 5. Response: steer growth with policy. 6. Conclusion: possible, not automatic.",
                    minW(35), Signals.counter)
            }
        },
    )
}
