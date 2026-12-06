package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Write

/** B2 writing 31–40: reviews, feature articles and columns. */
internal object B2Writing4 {
    val all = listOf(
        A2Write("critical-book-review", "A critical book review", "Evaluate a book's strengths and weaknesses for readers", """
            The Silent River by Meera Joshi
            Set in a fishing village in Kerala during the 1970s, Meera Joshi's debut novel follows three generations of women as they struggle to keep their family together after a devastating flood.
            Joshi's greatest strength is her characterisation. The grandmother, Amma, is particularly memorable: stubborn, funny and quietly heartbroken. The author also captures village life with remarkable detail, from the smell of drying fish to the rhythm of the monsoon.
            The novel is not without flaws, however. The middle section, which focuses on a business dispute, moves slowly, and some readers may find the constant switching between time periods confusing. The ending, while emotionally powerful, resolves certain storylines a little too neatly.
            Nevertheless, these are minor weaknesses in an otherwise moving and beautifully written book. It explores themes of loss, resilience and the bonds between women with sensitivity and honesty.
            I would particularly recommend The Silent River to readers who enjoy character-driven family sagas. Those looking for fast-paced action, on the other hand, may wish to look elsewhere.
        """, listOf("1. Title, author and a brief, spoiler-free summary", "2. Main strengths, with specific examples", "3. Weaknesses, explained fairly",
            "4. Overall evaluation and themes", "5. Recommendation: who would enjoy it?"),
            listOf("Set in…, … follows…", "… 's greatest strength is…", "The novel is not without flaws, however.", "Nevertheless, these are minor weaknesses in an otherwise…", "It explores themes of…", "I would particularly recommend… to readers who…"), """
            M|What should the summary part of a review avoid?|Revealing the ending|Mentioning the setting|Naming the main character|No spoilers.
            M|Which sentence evaluates rather than describes?|The author captures village life with remarkable detail.|The story is set in Kerala.|There are three main characters.|Evaluation gives opinion with reasons.
            F|The novel is not ___ flaws, however.|without|'not without flaws' = has some weaknesses.
            F|It ___ themes of loss and resilience.|explores|Discussing themes.
            X|The book is very bored in the middle.|The book is very boring in the middle.|'boring' describes the book; 'bored' describes a person.
            O|Put the review in order.|Introduce the book with a brief summary.;Discuss strengths.;Discuss weaknesses.;Give an overall evaluation.;Recommend it to a type of reader.|Review structure.
            P|Write a paragraph of a review describing a book's main strength, with specific examples.|The novel's greatest strength is its dialogue. Every character has a distinct voice, from the sarcastic teenage narrator to her anxious, overprotective father. Their conversations are often very funny, but they also reveal the tensions in the family without the author having to explain them.|38
            P|Write the final paragraph of a book review with an overall judgement and a recommendation for a specific type of reader.|Despite its slow start, this is a thoughtful and rewarding novel that stays with you long after the final page. I would particularly recommend it to readers who enjoy quiet, character-driven stories about family. Those who prefer fast-moving plots, however, may find it frustrating.|37
            """),
        A2Write("exhibition-review", "Reviewing an exhibition", "Describe and evaluate a museum or gallery exhibition", """
            Threads of Time at the City Museum
            The City Museum's new exhibition, Threads of Time, brings together more than two hundred textiles from across India, some dating back over four hundred years.
            The exhibition is organised by region rather than chronology, which works surprisingly well. Visitors can compare the bold block prints of Gujarat with the delicate silk weaving of Varanasi in a single room. Particularly impressive is a seventeenth-century embroidered wall hanging, displayed in a darkened room to protect its colours.
            What makes the exhibition stand out is its focus on the people behind the textiles. Short videos show contemporary weavers at work, and quotations from craftspeople accompany many objects. As a result, the textiles feel like living traditions rather than museum pieces.
            My only criticism concerns the labels, which are printed in small text and placed too low, making them difficult to read when the galleries are busy.
            Overall, Threads of Time is a fascinating and beautifully presented exhibition. Allow at least two hours, and try to visit on a weekday morning to avoid the crowds.
        """, listOf("1. Name, place and what the exhibition is about", "2. How it is organised and highlights", "3. What makes it special",
            "4. Any criticisms", "5. Overall judgement and practical advice"),
            listOf("… brings together…", "The exhibition is organised by…, which works surprisingly well.", "Particularly impressive is…", "What makes the exhibition stand out is…", "My only criticism concerns…", "Allow at least…"), """
            M|Which sentence uses inversion for emphasis?|Particularly impressive is the embroidered wall hanging.|The wall hanging is impressive.|I liked the wall hanging.|Inversion adds emphasis.
            M|What practical information is useful at the end of an exhibition review?|How long to allow and the best time to visit|The museum's history since 1900|The author's favourite colour|Practical advice helps readers.
            F|What makes the exhibition ___ out is its use of video.|stand|'stand out' = be noticeably better.
            F|My only criticism ___ the lighting in the final room.|concerns|'concern' = be about.
            X|The exhibition is consisting of over two hundred objects.|The exhibition consists of over two hundred objects.|'consist of' is not used in the continuous.
            O|Put the review in order.|Introduce the exhibition.;Describe its organisation and highlights.;Explain what makes it special.;Mention criticisms.;Give a verdict and practical advice.|Exhibition review structure.
            P|Write a paragraph of an exhibition review describing its highlights.|The highlight of the exhibition is a room filled with old film posters from the 1950s, their bright colours carefully restored. Nearby, visitors can listen to recordings of famous songs from the same period, which creates a wonderful sense of atmosphere. A display of original costumes completes the experience.|40
            P|Write the final paragraph of an exhibition review with a verdict and practical advice for visitors.|Overall, this is a lively and well-researched exhibition that will appeal to film lovers and historians alike. Allow around ninety minutes to see everything, and book tickets online in advance, as weekend slots sell out quickly.|30
            """),
        A2Write("service-review", "Reviewing a service in detail", "Write a balanced, useful review of a service", """
            FreshBox meal-kit delivery: worth the price?
            I subscribed to FreshBox for six weeks to see whether a meal-kit service could save time on weeknights. Each box contains pre-measured ingredients and recipe cards for three dinners for two people, at 2,400 rupees a week.
            The recipes are the service's strongest point. They are varied, clearly written and genuinely achievable in thirty to forty minutes. Highlights included a Thai green curry and a spinach and paneer pie. The ingredients were consistently fresh, and the portions were generous.
            However, there are drawbacks. The amount of packaging is considerable, with almost every ingredient individually wrapped in plastic, although the company says it is working on alternatives. Delivery times were also unreliable: twice the box arrived after 9 p.m., too late to cook that evening.
            Customer service was helpful when I complained, offering a partial refund within a day.
            Overall, FreshBox is a good choice for busy couples who enjoy cooking but lack time to plan meals. Those on a tight budget or concerned about plastic waste may prefer to shop and plan themselves.
            Rating: 3.5/5
        """, listOf("1. What the service is, how you used it and the price", "2. Strengths with specific examples", "3. Weaknesses with specific examples",
            "4. Customer service or other relevant aspects", "5. Overall verdict, target user and rating"),
            listOf("I subscribed to … to see whether…", "… are the service's strongest point.", "However, there are drawbacks.", "… was also unreliable.", "Overall, … is a good choice for… who…", "Those … may prefer to…"), """
            M|What makes a service review most useful to readers?|Specific details and a clear idea of who it suits|Only star ratings|Strong emotional language|Specific and targeted.
            M|Why mention how long you used the service?|It shows your review is based on real experience.|It makes it sound important.|It's not useful.|Credibility.
            F|The recipes are the service's ___ point.|strongest;best|Identifying strengths.
            F|Delivery times were also ___.|unreliable;inconsistent|Identifying weaknesses.
            X|The ingredients were always freshly.|The ingredients were always fresh.|Use an adjective after 'were'.
            O|Put the review in order.|Describe the service and how you used it.;Explain the strengths.;Explain the weaknesses.;Mention customer service.;Give a verdict and rating.|Service review structure.
            P|Write a paragraph describing the strengths and one weakness of a gym, language school or other service you have used.|The language school's teachers are its greatest strength. They are well trained, patient and make lessons interactive, using real-life tasks rather than just textbooks. The main drawback, however, is the size of the classes, which sometimes reach eighteen students, so there is limited time for each person to speak.|41
            P|Write the conclusion of a service review saying who it is suitable for and who might prefer something else.|Overall, this bike-sharing app is an excellent choice for students and commuters making short journeys in the city centre. However, those who need to travel longer distances or carry shopping may prefer a scooter service or public transport.|32
            """),
        A2Write("feature-article", "A magazine feature article", "Engage readers with an interesting, well-structured article", """
            The quiet comeback of handwriting
            In an age of keyboards and voice assistants, you might expect handwriting to be disappearing. Yet in cafés and libraries across the country, a surprising number of young people are picking up pens again.
            Part of the appeal is practical. Research suggests that students who take notes by hand remember information better than those who type, because writing slowly forces them to summarise ideas rather than copy them word for word.
            But for many, the attraction is emotional. "When I write in my journal, I'm not distracted by notifications," says Tanvi, a 23-year-old designer from Pune. "It feels like time just for me." Bullet journals, calligraphy classes and letter-writing clubs have all grown in popularity, particularly on social media — ironically, the very technology that once threatened handwriting.
            Of course, nobody is suggesting we abandon our laptops. Typing remains faster and more convenient for most tasks. However, the handwriting revival reflects a growing desire to slow down and reconnect with something physical in a digital world.
            So perhaps it's time to dust off that old notebook. You might be surprised by what you remember — and by how good it feels.
        """, listOf("1. An engaging title and opening that hooks the reader", "2. First angle on the topic, with evidence", "3. Second angle, with a quotation or example",
            "4. A balancing point", "5. A memorable ending that speaks to the reader"),
            listOf("In an age of…, you might expect…", "Yet…", "Part of the appeal is…", "But for many, the attraction is…", "Of course, nobody is suggesting…", "So perhaps it's time to…"), """
            M|What makes a good article opening?|Something surprising or intriguing that makes readers want to continue|A list of definitions|A formal summary of the conclusion|Hook the reader.
            M|Why include a quotation from a real person?|It makes the article more vivid and credible.|It fills space.|It replaces evidence.|Human voices engage readers.
            F|In an ___ of smartphones, few people write letters.|age;era|'In an age of…'.
            F|Part of the ___ is that it's cheap and easy.|appeal|'appeal' = attraction.
            X|Many young people are taking again pens.|Many young people are picking up pens again.;Many young people are taking up pens again.|Phrasal verb word order; 'again' at the end.
            O|Put the article in order.|Hook the reader with a surprising trend.;Explain the first reason.;Explain the second reason with a quotation.;Add a balancing point.;End by speaking directly to the reader.|Feature article structure.
            P|Write an engaging opening paragraph for a magazine article about the growing popularity of board games among adults.|You might think board games belong in dusty cupboards, brought out only during family holidays. Think again. Across the country, board-game cafés are packed every weekend, and adults are paying to spend their evenings rolling dice and building imaginary empires.|34
            P|Write a memorable ending for an article about people choosing to live without a car.|Living without a car isn't for everyone, and it requires planning. But for those who try it, the rewards can be surprising: fitter bodies, fuller wallets and a new relationship with their neighbourhood. So next time you reach for the car keys, ask yourself: do I really need them today?|40
            """),
        A2Write("opinion-column", "An opinion column", "Express a strong personal view in a lively, persuasive way", """
            Let's stop calling it "screen time"
            Every few weeks, a new headline warns parents about children's "screen time". I think it's time we retired the phrase altogether — not because screens are harmless, but because the term tells us almost nothing useful.
            Consider two children, each spending two hours in front of a screen. One is video-calling her grandmother and then learning to code. The other is watching an endless stream of short, mindless videos. According to most guidelines, they have had exactly the same amount of "screen time". That is plainly absurd.
            What matters is not the screen, but what happens on it. Reading a book on a tablet is reading. Talking to a friend is talking. Scrolling through content designed to keep you hooked is something else entirely.
            Rather than counting minutes, parents and schools should be asking better questions: Is my child creating or just consuming? Is this activity social or isolating? Does it leave them feeling energised or drained?
            Screens are not going away. The sooner we stop treating them as a single, mysterious threat, the sooner we can help young people use them well.
        """, listOf("1. A provocative title and clear opinion in the first paragraph", "2. An example or comparison that supports your view", "3. Develop the argument",
            "4. Offer an alternative or solution", "5. A punchy final sentence"),
            listOf("I think it's time we…", "Consider two…", "That is plainly absurd.", "What matters is not…, but…", "Rather than…, … should be asking…", "The sooner we…, the sooner we can…"), """
            M|How is an opinion column different from a formal essay?|It is more personal, lively and direct.|It never gives an opinion.|It must be very long.|Personal and engaging.
            M|What does 'The sooner we…, the sooner we can…' express?|A connection: if one happens earlier, the other will too|A contrast|A condition that's impossible|Comparative correlation.
            F|What matters is not the screen, ___ what happens on it.|but|'not X but Y'.
            F|The ___ we act, the better the results will be.|sooner|'The sooner…, the better…'.
            X|I think it's time we retire the phrase.|I think it's time we retired the phrase.|'It's time we' + past simple.
            O|Put the column in order.|State your opinion provocatively.;Give a striking example.;Develop your argument.;Suggest a better approach.;End with a strong final line.|Column structure.
            P|Write the opening paragraph of an opinion column arguing that schools should stop giving out exam rankings.|Every year, schools proudly announce which student came first, second and third. I believe it's time we stopped. Rankings may motivate a handful of high achievers, but they leave the majority of students feeling like failures, and they tell us almost nothing about who has really learned the most.|40
            P|Write a final paragraph for an opinion column arguing that cities need more public benches.|Benches cost very little, yet they make a city kinder. They give older people a place to rest, parents a moment to breathe and strangers a reason to talk. The sooner our planners stop seeing them as clutter, the sooner our streets will feel like places for people.|40
            """),
        A2Write("travel-feature", "A travel feature", "Bring a place to life for readers with vivid description and tips", """
            Three days in Hampi: a kingdom of stone
            The bus drops you at dawn, and for a moment you wonder if you've arrived on another planet. Enormous orange boulders are piled on top of each other as far as you can see, balanced so precariously that it seems one push could send them rolling into the river below.
            Hampi was once the capital of the Vijayanagara Empire, one of the richest cities in the world in the sixteenth century. Today, its ruins — temples, royal baths, elephant stables — are scattered across twenty-six square kilometres of extraordinary landscape.
            The best way to explore is by bicycle, starting early before the heat becomes intense. Don't miss the Vittala Temple, famous for its stone chariot and its "musical pillars", which ring when tapped. In the late afternoon, climb Matanga Hill for a sunset that turns the whole valley gold.
            Across the river, the village of Anegundi offers a quieter, more traditional experience, with homestays and banana plantations.
            Practicalities: Visit between November and February, when temperatures are comfortable. Carry plenty of water, wear a hat and respect local customs at active temples.
            Hampi is not just a place to see. It is a place to slow down, wander and let history surround you.
        """, listOf("1. A vivid opening scene", "2. Background information about the place", "3. What to see and do, with specific recommendations",
            "4. An alternative or hidden gem", "5. Practical tips", "6. A memorable final line"),
            listOf("For a moment you wonder if…", "… was once…", "The best way to explore is…", "Don't miss…", "… offers a quieter, more traditional experience", "… is not just a place to see. It is…"), """
            M|What makes a travel feature engaging?|Vivid description that helps readers imagine being there|A list of hotel prices only|Historical dates only|Sensory, vivid writing.
            M|Why include practical tips?|They make the article useful for readers planning a trip.|They replace description.|Editors require them.|Usefulness.
            F|The best way to ___ the city is on foot.|explore;see|Recommending.
            F|Don't ___ the night market by the river.|miss|Recommending.
            X|The town was once one of richest cities in the world.|The town was once one of the richest cities in the world.|'one of the' + superlative.
            O|Put the travel feature in order.|A vivid opening scene.;Background about the place.;What to see and do.;A hidden gem.;Practical tips and a final line.|Travel feature structure.
            P|Write a vivid opening paragraph for a travel feature about a place you know.|As the ferry pulls away from the shore, the noise of the city fades, replaced by the cries of seagulls and the slap of waves against the boat. Ahead, the island rises from the sea, its white houses scattered across green hills like grains of rice.|39
            P|Write the 'practical tips' paragraph and a final line for a travel feature about a mountain town.|Practicalities: The best time to visit is from March to June, before the monsoon makes roads dangerous. Book accommodation early during school holidays, carry warm layers even in summer and try the local apple pie at the market. Come for the views, but stay for the slow, gentle rhythm of mountain life.|40
            """),
        A2Write("profile-article", "A profile of an interesting person", "Write about someone's life and achievements in an engaging way", """
            The teacher who brought science to the slums
            Every Saturday morning, a crowd of children gathers around a small blue van parked in one of Mumbai's largest informal settlements. Inside are microscopes, telescopes and chemistry sets — and Dr Asha Kulkarni, a retired physics professor who has spent the last decade bringing science to children who have never seen a laboratory.
            Kulkarni grew up in a small town where, she says, "girls were expected to learn cooking, not chemistry." Encouraged by a determined teacher, she went on to earn a doctorate and taught at a leading university for thirty years.
            The idea for the van came after she retired. "I realised that talent is everywhere, but opportunity isn't," she explains. With her savings and donations from former students, she converted an old delivery van into a mobile lab.
            Today, the project reaches over 2,000 children a year in six cities. Several of her early students are now studying engineering and medicine.
            Asked what keeps her going at seventy-two, Kulkarni smiles. "Every time a child looks through a microscope for the first time and gasps — that's my reward."
        """, listOf("1. An engaging opening showing the person in action", "2. Background: who they are and where they came from", "3. The turning point or idea",
            "4. Achievements and impact", "5. A memorable closing quotation"),
            listOf("Every …, a crowd of…", "… grew up in…, where…", "Encouraged by…, she went on to…", "The idea for… came after…", "Today, the project reaches…", "Asked what keeps her going, …"), """
            M|What is an effective way to open a profile?|Show the person doing what makes them interesting|List their date of birth and address|Start with a definition|Show, don't just tell.
            M|Why use direct quotations in a profile?|They let readers hear the person's own voice.|They make the article shorter.|They avoid the need for facts.|Personal voice.
            F|___ by her teacher, she went on to study physics.|Encouraged;Inspired|Participle clause.
            F|She went ___ to earn a doctorate.|on|'go on to do' = do next.
            X|She is teaching at the university during thirty years.|She taught at the university for thirty years.|Past simple with a finished period; 'for'.
            O|Put the profile in order.|Opening scene showing the person.;Background and early life.;The idea or turning point.;Achievements and impact.;Closing quotation.|Profile structure.
            P|Write the opening paragraph of a profile of someone who does interesting work in your community.|Every evening at six, the smell of fresh bread drifts from a small bakery at the end of our street. Behind the counter is Mr Fernandes, who has been baking for fifty years and still gives his unsold loaves to the night shelter every evening.|35
            P|Write a paragraph about the turning point in a person's life for a profile article.|The turning point came in 2015, when floods destroyed her family's shop. Instead of rebuilding the same business, she used the insurance money to start a small company making furniture from recycled wood. "Losing everything made me ask what I really wanted to do," she says.|39
            """),
        A2Write("advice-article", "An advice article", "Give practical, well-organised advice to a specific audience", """
            Starting university? Five things nobody tells you
            The first weeks at university can be exciting, overwhelming and, for many students, surprisingly lonely. Here are five pieces of advice I wish I had received.
            1. Say yes early on. In the first month, everyone is looking for friends. Accept invitations, join a club or two and talk to the person next to you in lectures. By November, groups have often formed.
            2. Treat your studies like a job. Without a fixed timetable, it is easy to fall behind. Set regular working hours, and you'll find you have more free time, not less.
            3. Learn to cook three meals. Living on instant noodles is tempting but expensive and unhealthy in the long run. A few simple, cheap recipes will save you money and impress your flatmates.
            4. Ask for help sooner rather than later. Lecturers and support services are there to help, but they can't if they don't know you're struggling.
            5. Don't compare yourself to others. Social media shows everyone else having the time of their lives. In reality, almost everyone feels uncertain at the start.
            University is a big change, but with a little preparation, it can be one of the best experiences of your life.
        """, listOf("1. Title and introduction identifying the audience and problem", "2. Numbered or clearly separated tips", "3. Each tip: advice + reason or example",
            "4. Encouraging conclusion"),
            listOf("Here are … pieces of advice I wish I had received.", "Treat … like…", "… is tempting but…", "Ask for help sooner rather than later.", "In reality, …", "With a little preparation, …"), """
            M|Why give a reason for each tip?|It makes the advice more convincing and useful.|It makes the article longer.|Readers don't need reasons.|Reasons persuade.
            M|What tone suits an advice article for students?|Friendly, direct and encouraging|Very formal and distant|Critical and negative|Match the audience.
            F|Ask for help sooner ___ than later.|rather|'sooner rather than later'.
            F|Living on fast food is ___ but expensive.|tempting|'tempting' = attractive but unwise.
            X|If you will ask for help early, you will feel better.|If you ask for help early, you'll feel better.;If you ask for help early, you will feel better.|First conditional: present after 'if'.
            O|Put the advice article in order.|Introduce the audience and problem.;Give the first tip with a reason.;Give further tips.;End encouragingly.|Advice article structure.
            P|Write two tips with reasons for an advice article called 'How to survive your first job'.|First, ask questions, even if you worry they sound obvious. Your colleagues would much rather explain something than fix a mistake later. Secondly, write down what you learn each day. In a new job, information comes quickly, and notes will save you from asking the same thing twice.|40
            P|Write an introduction and conclusion for an advice article on saving money as a young adult.|Earning your first salary is exciting, but it can disappear surprisingly quickly. Here are some simple habits that can help you save without giving up everything you enjoy. Saving money is not about being boring; it's about giving your future self more choices. Start small, stay consistent and watch your savings grow.|44
            """),
        A2Write("explainer-article", "An explainer article", "Explain a complex topic clearly to a general audience", """
            What is inflation, and why does it matter to you?
            If you've noticed that your weekly shopping costs more than it did a year ago, you've experienced inflation. Put simply, inflation is the rate at which prices rise over time, which means each rupee buys a little less.
            Why does it happen? There are two main causes. Sometimes demand grows faster than supply — for example, when everyone wants to buy the same products after a crisis. At other times, costs rise for businesses, such as fuel or raw materials, and they pass those costs on to customers.
            A small amount of inflation, around two to four per cent a year, is generally considered healthy, because it encourages people to spend and invest. Problems arise when inflation becomes high or unpredictable. Savings lose value, and people on fixed incomes, such as pensioners, are hit particularly hard.
            To control inflation, central banks usually raise interest rates. This makes borrowing more expensive, so people spend less, which slows price rises. The downside is that it can also slow economic growth.
            So what can you do? Keep track of your spending, avoid expensive debt and make sure your savings earn interest that at least keeps up with prices.
        """, listOf("1. A relatable opening and a simple definition", "2. Causes, explained with examples", "3. Effects: when it is good and when it is harmful",
            "4. How it is managed", "5. Practical relevance for the reader"),
            listOf("Put simply, … is…", "Why does it happen? There are two main causes.", "For example, …", "Problems arise when…", "… are hit particularly hard.", "So what can you do?"), """
            M|What is the most important feature of an explainer article?|Clear explanations without unnecessary jargon|Many technical terms|A strong personal opinion|Clarity for non-experts.
            M|Why start with an everyday example?|It connects the topic to readers' own experience.|It replaces the definition.|It's just decoration.|Relatability.
            F|Put ___, inflation means rising prices.|simply|'Put simply' = to explain simply.
            F|Pensioners are ___ particularly hard by inflation.|hit;affected|'be hit hard'.
            X|Inflation make everything more expensive.|Inflation makes everything more expensive.|Third person singular.
            O|Put the explainer in order.|Relatable opening and definition.;Causes with examples.;Effects.;How it is managed.;What it means for the reader.|Explainer structure.
            P|Write the opening paragraph of an explainer article on 'What is a credit score?'|If you've ever applied for a loan or a credit card, a bank has probably checked your credit score. Put simply, a credit score is a number that shows how likely you are to repay money you borrow. The higher your score, the more lenders trust you.|35
            P|Write a paragraph explaining one cause of climate change for a general audience, using an everyday example.|One of the main causes of climate change is the burning of fossil fuels such as coal and petrol. When we drive a car or use electricity from a coal power station, carbon dioxide is released into the air. This gas acts like a blanket around the Earth, trapping heat and gradually raising temperatures.|45
            """),
        A2Write("comparative-review", "A comparative review", "Compare two products or options to help readers choose", """
            Kindle or paperback? Choosing how to read
            For many readers, the choice between an e-reader and printed books is a matter of habit. But which is genuinely better? Having used both extensively, I've compared them on four key points.
            Convenience: An e-reader wins easily. It can hold thousands of books, weighs less than a single paperback and lets you adjust the text size. For travellers and commuters, this is a major advantage.
            Reading experience: Here, paper has the edge. Many readers find it easier to concentrate on a printed page, and research suggests people remember the structure of a story slightly better when reading on paper.
            Cost: E-books are usually cheaper, and many classics are free. However, the device itself is a significant upfront expense, and printed books can be borrowed from libraries or bought second-hand.
            Environmental impact: This is more complex than it seems. An e-reader has a large initial footprint, but if you read more than about twenty-five books a year, it may eventually be the greener option.
            Verdict: For heavy readers who travel, an e-reader makes sense. For those who read occasionally or value the feel of a real book, paperbacks remain hard to beat. Ideally, of course, you could enjoy both.
        """, listOf("1. Introduction: the two options and why the choice matters", "2. Compare them on criterion 1", "3. Criterion 2", "4. Criterion 3 (and 4)",
            "5. Verdict: which suits which kind of person"),
            listOf("Having used both extensively, I've compared them on…", "… wins easily.", "Here, … has the edge.", "This is more complex than it seems.", "For … who…, … makes sense.", "… remain hard to beat."), """
            M|How should a comparative review be organised?|By criteria, comparing both options under each one|By describing one option completely, then ignoring the other|Randomly|Criteria make comparison clear.
            M|What should the verdict do?|Explain which option suits which kind of person|Always choose the cheaper one|Avoid any recommendation|Tailored verdict.
            F|When it comes to battery life, the phone has the ___.|edge|'have the edge' = be slightly better.
            F|Paperbacks remain hard to ___.|beat|'hard to beat' = very good.
            X|The e-reader is more light than a paperback.|The e-reader is lighter than a paperback.|Short adjective comparative: lighter.
            O|Put the comparative review in order.|Introduce the two options.;Compare them on the first criterion.;Compare them on the second criterion.;Compare them on the third criterion.;Give a tailored verdict.|Comparison structure.
            P|Write a paragraph comparing two options (e.g. two phones, two cities, two courses) on one criterion.|Price: The Galaxy model is clearly the more affordable option, costing around 8,000 rupees less than the Pixel. However, the Pixel comes with a longer warranty and guaranteed software updates for seven years, which may make it better value in the long run.|35
            P|Write the verdict of a comparative review of studying online versus in a classroom.|Verdict: For self-motivated learners with busy schedules, online courses offer unbeatable flexibility. For those who need structure, personal feedback and the motivation of a group, classroom learning remains hard to beat. Many students may find that a combination of both works best.|35
            """),
    )
}
