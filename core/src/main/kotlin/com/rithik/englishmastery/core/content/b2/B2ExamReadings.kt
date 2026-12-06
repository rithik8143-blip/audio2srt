package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Text
import com.rithik.englishmastery.core.model.TopicCategory.*

/** B2 examination reading passages (never used in lessons): the first 12 are used by the mocks, the rest only by the stage exam. */
internal object B2ExamReadings {
    val all = listOf(
        A1Text("night-markets", "The Return of the Night Market", "Feature article", EVERYDAY, """
            Ten years ago, the narrow lane behind the bus station in Indore was deserted after dark. Today, from eight until well past midnight, it is packed with families, students and office workers queuing for kebabs, sweet corn and hot jalebis. The Sarafa night market, once a modest gathering of jewellers' stalls, has become one of the city's biggest attractions.
            The revival of night markets is not limited to Indore. Across Asia, city authorities are rediscovering their value. They bring life to streets that would otherwise be empty, provide income for small traders who cannot afford shop rents, and attract tourists keen to experience local food culture.
            However, success brings its own problems. Residents near some markets complain about noise and litter, and traffic in surrounding streets can become chaotic. In one district, the council responded by limiting opening hours on weekdays and employing a team of cleaners paid for by a small fee from each stall.
            Food safety is another concern. Inspectors now visit regularly, and stalls must display a hygiene certificate. Some traders initially resisted, but most now accept that a single case of food poisoning could damage the reputation of the entire market.
            For many visitors, the appeal lies in something that shopping malls cannot easily offer: a sense of community. "You meet people here you'd never meet anywhere else," says one regular. "It feels like the city belongs to everyone again."
        """, """
            What was the lane behind the bus station like ten years ago?|Empty at night|Full of tourists|A busy shopping mall|'was deserted after dark'.
            Which benefit of night markets is mentioned?|They give small traders an affordable place to sell.|They replace public transport.|They reduce the price of food.|'provide income for small traders who cannot afford shop rents'.
            How did one council respond to residents' complaints?|By limiting weekday hours and paying for cleaners|By closing the market completely|By moving the market to the suburbs|'limiting opening hours on weekdays and employing a team of cleaners'.
            Why do most traders now accept hygiene rules?|Food poisoning could harm the whole market's reputation.|The rules make food cheaper.|Inspectors pay them to follow the rules.|'a single case of food poisoning could damage the reputation of the entire market'.
            What does the regular visitor value most?|The feeling of community|The low prices|The opening hours|'You meet people here you'd never meet anywhere else'.
            What is the writer's overall attitude to night markets?|Positive, while acknowledging some problems|Completely negative|Indifferent|The article describes benefits and problems with solutions.
        """),
        A1Text("four-day-trial", "A Four-Day Week: What We Learned", "Company blog", PROFESSIONAL, """
            Six months ago, our software company of sixty people began a trial: everyone would work four days a week, with no reduction in pay. Here is an honest account of what happened.
            The first month was difficult. Teams struggled to fit five days of meetings into four, and some people worked longer hours to compensate, which defeated the purpose. We responded by cutting all regular meetings by half and introducing a rule that no meeting could last longer than forty-five minutes.
            By the third month, the picture had changed. Productivity, measured by completed tasks and client satisfaction, was the same as before the trial — and in some teams slightly higher. Sick leave fell by almost a third. In our anonymous survey, 91% of staff said they wanted the arrangement to continue.
            Not everything worked. Our customer support team found it hard to provide a five-day service with fewer working days, so we created a rota in which team members take different days off. Some clients also needed reassurance that we would still be available.
            Perhaps the most surprising result was the effect on recruitment. Since we announced the trial, the number of applications for each vacancy has more than tripled.
            We have decided to make the four-day week permanent. It is not a solution for every business, but for us, it has shown that the way we organise time matters as much as the amount of time we work.
        """, """
            What problem did the company face in the first month?|Staff had too many meetings and some worked longer hours.|Clients cancelled their contracts.|Staff refused to take part.|'Teams struggled to fit five days of meetings into four, and some people worked longer hours'.
            How did the company deal with the meeting problem?|It reduced and shortened meetings.|It hired more managers.|It ended the trial early.|'cutting all regular meetings by half… no longer than forty-five minutes'.
            What happened to sick leave?|It fell by almost a third.|It doubled.|It stayed the same.|'Sick leave fell by almost a third.'
            How did the support team solve its problem?|With a rota of different days off|By working five days|By closing on Fridays|'a rota in which team members take different days off'.
            What was the most surprising result?|A large increase in job applications|Higher salaries|More meetings|'the number of applications… has more than tripled.'
            What is the writer's conclusion?|How time is organised can matter as much as how much time is worked.|Every company should adopt a four-day week.|The trial was a failure.|'the way we organise time matters as much as the amount of time we work.'
        """),
        A1Text("urban-birds", "Why Some Birds Thrive in Cities", "Science article", SCIENCE, """
            When we think of wildlife, we rarely picture a busy city street. Yet some bird species are not merely surviving in urban areas but thriving. Understanding why could help planners make cities better for both birds and people.
            Researchers have found that successful city birds share certain characteristics. They tend to have flexible diets, eating whatever is available, from insects to discarded food. They are often bold rather than timid, approaching humans more closely than their rural relatives. And many have adapted their songs: in noisy streets, some species sing at a higher pitch or at different times of day so that they can be heard above traffic.
            Cities also offer advantages. Temperatures are usually a few degrees warmer, which helps birds survive cold nights, and predators such as hawks may be less common. Tall buildings can even act as substitute cliffs for species that naturally nest on rocky ledges.
            However, the picture is not entirely positive. Many species cannot adapt and disappear as cities expand. Glass windows kill millions of birds each year, and artificial light at night can confuse migrating species.
            Some cities are now taking action. Measures include special patterned glass that birds can see, turning off unnecessary lights during migration seasons and planting native trees that provide food and shelter. Such changes cost relatively little but can make a significant difference.
            The lesson, researchers argue, is that cities need not be hostile to nature. With thoughtful design, they can become places where a surprising variety of wildlife can live alongside us.
        """, """
            Which characteristic do successful city birds often share?|They eat many different types of food.|They avoid humans completely.|They only eat insects.|'They tend to have flexible diets'.
            Why do some birds sing at a higher pitch in cities?|To be heard above traffic noise|To attract more predators|Because cities are colder|'so that they can be heard above traffic'.
            How can tall buildings help some birds?|They act like natural cliffs for nesting.|They provide food.|They keep predators away by being noisy.|'act as substitute cliffs'.
            What danger to birds is mentioned?|Glass windows|Too many trees|Warmer temperatures|'Glass windows kill millions of birds each year'.
            Which measure are some cities taking?|Turning off unnecessary lights during migration|Removing all glass buildings|Banning birds from parks|'turning off unnecessary lights during migration seasons'.
            What is the main message of the article?|Well-designed cities can support wildlife.|Birds should be moved out of cities.|Cities are always bad for nature.|'cities need not be hostile to nature'.
        """),
        A1Text("gap-year-debate", "Is a Gap Year Worth It?", "Discussion article", DEBATE, """
            Each year, a growing number of school leavers choose to delay university by taking a gap year. Supporters see it as a valuable opportunity for growth; critics worry it is an expensive delay. Who is right?
            Those in favour argue that a year away from formal education helps young people mature. Working, volunteering or travelling exposes them to responsibilities and situations that classrooms cannot provide. Some universities report that students who have taken a gap year are more focused and less likely to drop out, perhaps because they have had time to choose their course more carefully.
            Critics, however, point out that gap years are often a privilege of the wealthy. Expensive overseas volunteering programmes can cost more than a year's tuition, and some have been criticised for doing little to help local communities. There is also a risk that students lose their study habits or decide not to return to education at all.
            Much depends on how the year is used. A gap year spent working to save money, gaining experience in a chosen field or learning a skill can be highly beneficial and need not be expensive. A year with no plan, on the other hand, may simply delay difficult decisions.
            Perhaps the question is not whether gap years are good or bad, but what makes them worthwhile. Young people considering one should set clear goals, think about costs and keep their options open by securing a university place before they leave.
        """, """
            What do supporters believe a gap year offers?|Experiences that help young people mature|Higher marks in exams|A cheaper university education|'helps young people mature'.
            What have some universities noticed about gap-year students?|They are more focused and less likely to drop out.|They get lower grades.|They usually change universities.|'more focused and less likely to drop out'.
            What criticism is made of some overseas volunteering programmes?|They are expensive and may not help local communities.|They are too short.|They are only for older people.|'can cost more than a year's tuition… doing little to help local communities'.
            According to the writer, what matters most?|How the year is used|Where the student travels|How much money is spent|'Much depends on how the year is used.'
            What does the writer advise students to do?|Set goals and secure a university place before leaving|Avoid gap years completely|Travel abroad for as long as possible|'set clear goals… securing a university place'.
            What is the writer's overall position?|Balanced: gap years can be worthwhile if well planned|Strongly against gap years|Strongly in favour of all gap years|The article weighs both sides and focuses on planning.
        """),
        A1Text("memory-palace", "The Memory Palace", "Article", PHILOSOPHY, """
            In 2017, a schoolteacher from Pune memorised the order of a shuffled pack of cards in under thirty seconds. Her secret was not a special talent, she insists, but an ancient technique known as the memory palace.
            The method dates back over two thousand years to ancient Greece. To use it, you imagine a familiar place — your home, for example — and mentally 'place' the items you want to remember at specific locations along a route through it. To recall them, you simply walk through the building in your imagination, picking up each item as you go.
            Why does it work? Our brains are much better at remembering places and images than abstract lists. By linking new information to a route we already know well, we give our memory a structure to hold on to. The more vivid and unusual the images, the better: a giant tomato sitting on your sofa is far more memorable than the word 'tomato'.
            Studies have shown that ordinary people can dramatically improve their recall after just a few weeks of practice with the technique. In one experiment, participants who trained for forty days doubled the number of words they could remember, and their improvement lasted for months.
            However, the method has limits. It works best for lists, names and sequences, and it is less useful for understanding complex ideas, which require a different kind of learning.
            Still, as the teacher from Pune puts it, "Everyone already has a palace. They just need to learn how to walk through it."
        """, """
            How does the teacher explain her achievement?|She uses a learnable technique.|She has a rare natural talent.|She practised for many years with cards.|'not a special talent… but an ancient technique'.
            How does the memory palace work?|You place items along an imagined route through a familiar place.|You repeat a list many times aloud.|You write everything down in a notebook.|'mentally place the items… along a route'.
            Why are vivid and unusual images useful?|They are easier to remember.|They are easier to draw.|They make the route shorter.|'far more memorable'.
            What did the forty-day experiment show?|Participants doubled their recall, and the effect lasted.|The technique only works for experts.|Improvement disappeared after a week.|'doubled the number of words… lasted for months'.
            What limitation of the method is mentioned?|It is less useful for understanding complex ideas.|It only works with cards.|It takes years to learn.|'less useful for understanding complex ideas'.
            What does the teacher's final comment suggest?|Anyone can use the method.|Only teachers can use it.|It requires a large house.|'Everyone already has a palace.'
        """),
        A1Text("complaint-reply", "Reply to a Complaint", "Formal email", PROFESSIONAL, """
            Dear Mr Raghavan,
            Thank you for your email of 12 March regarding your stay at the Lakeside Hotel. I was very sorry to read about your experience, and I would like to respond to each of the points you raised.
            Firstly, you are correct that the air conditioning in Room 214 was not repaired during your stay, despite your requests. Having investigated the matter, I found that the maintenance team was not informed of your second and third requests because of a problem with our new booking system. This has now been fixed, and all requests are checked by the duty manager every two hours.
            Secondly, regarding the noise from the wedding party on Saturday evening, I fully understand your frustration. Guests on the second floor should have been informed in advance and offered the option of a quieter room. I have raised this with our events team to ensure that it does not happen again.
            Finally, you mentioned that the breakfast was disappointing. I have shared your comments with our head chef, who is introducing a wider range of regional dishes from next month.
            As a gesture of goodwill, I have arranged a refund of two nights' accommodation, which should appear in your account within five working days. I would also be delighted to offer you a complimentary weekend stay at any time in the next twelve months.
            Thank you for taking the time to share your feedback. I hope we will have the opportunity to welcome you back.
            Yours sincerely,
            Priya Menon, General Manager
        """, """
            Why wasn't the air conditioning repaired?|Some requests didn't reach the maintenance team.|The repair was too expensive.|The guest didn't report the problem.|'was not informed of your second and third requests'.
            What has the hotel changed to prevent this?|Requests are checked by the duty manager every two hours.|The air conditioning has been removed.|Guests now fix problems themselves.|'checked by the duty manager every two hours'.
            What should have happened before the wedding party?|Guests should have been warned and offered another room.|The party should have been cancelled.|The guest should have left the hotel.|'should have been informed in advance and offered the option of a quieter room'.
            How is the hotel responding to the breakfast complaint?|The chef is adding more regional dishes.|Breakfast is now free.|Breakfast will no longer be served.|'introducing a wider range of regional dishes'.
            What compensation does the manager offer?|A refund of two nights and a free weekend stay|A full refund of the whole stay|A free dinner|'a refund of two nights' accommodation… a complimentary weekend stay'.
            What is the tone of the email?|Apologetic and professional|Angry and defensive|Informal and humorous|The manager apologises and explains actions.
        """),
        A1Text("slow-fashion", "The Case for Slow Fashion", "Opinion column", SOCIAL, """
            Last year, I made a decision that my friends found strange: I would not buy any new clothes for twelve months. What began as a personal experiment has changed the way I think about consumption.
            Fast fashion — cheap, trendy clothing produced in huge quantities — has made it possible to buy a new outfit every week. But the true cost is hidden. The textile industry is one of the world's biggest polluters, using enormous amounts of water and producing vast quantities of waste. Many garments are worn only a handful of times before being thrown away.
            Then there is the human cost. Low prices often depend on low wages and poor working conditions in factories far from the shops where the clothes are sold.
            Slow fashion offers an alternative: buying fewer, better-made clothes, repairing them when they are damaged and choosing second-hand items where possible. Critics argue that this is easy for those who can afford higher-quality clothing, but harder for families on tight budgets. It is a fair point. Yet second-hand markets and clothes swaps are often cheaper than fast-fashion shops, and learning simple repairs costs almost nothing.
            My year without new clothes was not always easy. There were moments when I envied friends in their latest purchases. But I also discovered the pleasure of rediscovering things I already owned, and I saved a surprising amount of money.
            I am not suggesting that everyone stop buying clothes. But if each of us bought a little less and chose a little more carefully, the difference would be enormous.
        """, """
            What did the writer decide to do?|Not buy new clothes for a year|Only buy expensive clothes|Make all her own clothes|'I would not buy any new clothes for twelve months'.
            What environmental problem does the writer mention?|The textile industry uses a lot of water and creates waste.|Clothes shops use too much electricity.|Second-hand clothes are dirty.|'using enormous amounts of water and producing vast quantities of waste'.
            What 'human cost' is mentioned?|Low wages and poor conditions for factory workers|High prices for shoppers|Shop assistants working long hours|'low wages and poor working conditions'.
            How does the writer respond to the criticism that slow fashion is for the rich?|She accepts it partly but notes cheap alternatives exist.|She rejects it completely.|She ignores it.|'It is a fair point. Yet second-hand markets…'.
            What did the writer gain from her experiment?|Money and a new appreciation of her own clothes|A job in fashion|Many new friends|'rediscovering things I already owned… saved a surprising amount'.
            What is the writer's final suggestion?|People should buy a little less and more carefully.|Everyone should stop buying clothes.|Fast fashion should be banned.|'if each of us bought a little less and chose a little more carefully'.
        """),
        A1Text("lost-letter", "The Lost Letter", "Short story", STORYTELLING, """
            When Rohan bought the old writing desk at an auction in Kolkata, he assumed its drawers were empty. It was only weeks later, while trying to fix a sticking drawer, that he found the envelope wedged at the back. It was addressed in elegant handwriting to a Miss Leela Bose and had never been opened. The postmark was from 1971.
            Rohan hesitated. Opening someone else's letter felt wrong, but so did throwing it away. In the end, curiosity won. Inside was a single page from a young man named Arun, asking Leela to meet him at the Howrah Bridge the following Sunday. "If you come, I will know your answer," he had written. "If you don't, I will never trouble you again."
            Rohan couldn't stop thinking about it. Had Leela ever received another letter? Had Arun waited on the bridge in vain? With the help of a local historian and an old telephone directory, he traced a Leela Bose to a retirement home in the south of the city.
            She was eighty-two, sharp-eyed and amused by his story. When he handed her the letter, she read it twice in silence. Then she laughed. "So that's why he looked so nervous," she said. "He must have thought I'd never got it."
            It turned out that Arun had asked her again, in person, a month later. They had been married for forty-five years before he died.
            "I was always cross that he took so long to ask," she said, smiling. "Now I know he didn't."
        """, """
            Where did Rohan find the letter?|At the back of a drawer in an old desk|In a library book|At the auction house|'wedged at the back' of a drawer.
            Why did Rohan hesitate before opening the letter?|It felt wrong to read someone else's letter.|He couldn't read the handwriting.|He thought it was a bill.|'Opening someone else's letter felt wrong'.
            What did Arun ask in the letter?|To meet him at Howrah Bridge|To lend him some money|To return a book|'asking Leela to meet him at the Howrah Bridge'.
            How did Rohan find Leela?|With help from a historian and an old phone directory|Through social media|By asking at the auction house|'With the help of a local historian and an old telephone directory'.
            How did Leela react to the letter?|She was amused and understood something new.|She was angry with Rohan.|She refused to read it.|'Then she laughed… So that's why he looked so nervous.'
            What does Leela realise at the end?|Arun had asked her earlier than she had thought.|Arun never loved her.|She had married the wrong man.|'I was always cross that he took so long to ask… Now I know he didn't.'
        """),
        A1Text("ai-classroom", "AI in the Classroom", "Report summary", CRITICAL_THINKING, """
            A recent report examined how artificial intelligence tools are being used in secondary schools and what effects they are having on learning. The researchers surveyed over two thousand teachers and students and observed lessons in forty schools.
            The findings were mixed. Around 70% of students said they used AI tools at least once a week, most commonly to explain difficult concepts and to check their writing. Many teachers reported that, used well, these tools helped weaker students catch up, as they could ask questions they were embarrassed to ask in class.
            However, the report also identified serious concerns. A significant number of students admitted using AI to complete homework without understanding it, and teachers found it increasingly difficult to assess what students had actually learned. Some students also accepted incorrect answers from AI tools without checking them.
            The researchers concluded that banning AI tools was neither realistic nor desirable. Instead, they recommended that schools teach students how to use such tools critically: checking information, understanding limitations and using AI to support thinking rather than replace it. They also suggested that more assessment should take place in class, where teachers can see students' work develop.
            Finally, the report stressed that teachers need training. Many said they felt unprepared and were learning about the tools at the same time as, or even after, their students.
        """, """
            How was the research carried out?|Through surveys and classroom observations|By testing AI software only|By interviewing parents|'surveyed over two thousand teachers and students and observed lessons'.
            What did students most commonly use AI tools for?|Explaining concepts and checking writing|Playing games|Contacting teachers|'to explain difficult concepts and to check their writing'.
            Why did some teachers think AI helped weaker students?|They could ask questions they felt embarrassed to ask in class.|It gave them the answers to exams.|It replaced their teachers.|'ask questions they were embarrassed to ask in class'.
            What concern about assessment is mentioned?|It is harder to know what students have really learned.|Exams have become too easy.|Teachers have stopped marking.|'difficult to assess what students had actually learned'.
            What did the researchers recommend?|Teaching students to use AI critically|Banning AI tools completely|Replacing teachers with AI|'teach students how to use such tools critically'.
            What problem did many teachers report?|They felt unprepared and lacked training.|They had too much free time.|Students refused to use technology.|'Many said they felt unprepared'.
        """),
        A1Text("mangrove-guardians", "The Mangrove Guardians", "Feature article", SCIENCE, """
            On the coast of the Sundarbans, a group of women set out each morning in small boats, carrying baskets of seedlings. They are planting mangroves — salt-tolerant trees whose tangled roots grow in the muddy water between land and sea. Over the past decade, they have planted more than half a million.
            Mangroves are remarkable ecosystems. Their roots slow down waves and storm surges, protecting villages from cyclones and flooding. They trap sediment, preventing coastal erosion, and they provide breeding grounds for fish and crabs, which are essential to local livelihoods. They also store large amounts of carbon, making them important in the fight against climate change.
            Yet mangrove forests have been disappearing at an alarming rate, cleared for shrimp farms, agriculture and development. When a severe cyclone struck the region in 2009, villages without mangrove protection suffered far greater damage than those behind healthy forests.
            That experience convinced many residents to act. The planting project, supported by a local charity, pays women a small daily wage, which has given many their first independent income. "At first, the men laughed at us," says one of the planters. "Now they ask how they can help."
            Challenges remain. Some seedlings are washed away by strong tides, and a few landowners still want to convert the land for farming. But the results are visible: fish catches have improved, and the young forests are already softening the force of the waves.
        """, """
            What are the women doing each morning?|Planting mangrove trees|Catching fish|Building houses|'They are planting mangroves'.
            How do mangroves protect villages?|Their roots slow waves and storm surges.|They keep animals away.|They provide building materials.|'Their roots slow down waves and storm surges'.
            Why have mangrove forests been disappearing?|They have been cleared for farms and development.|Cyclones destroyed them all.|Fish have eaten the roots.|'cleared for shrimp farms, agriculture and development'.
            What did the 2009 cyclone show?|Villages without mangroves suffered more damage.|Mangroves made damage worse.|Cyclones don't affect the coast.|'villages without mangrove protection suffered far greater damage'.
            What benefit has the project brought the women personally?|Their first independent income|Free houses|University places|'given many their first independent income'.
            How have the men's attitudes changed?|From laughing at the women to wanting to help|From helping to opposing|They have stayed the same|'At first, the men laughed at us… Now they ask how they can help.'
        """),
        A1Text("remote-village-doctor", "Healthcare by Video", "News feature", EVERYDAY, """
            For years, residents of hill villages in Uttarakhand faced a difficult choice when they fell ill: travel for up to six hours on mountain roads to reach a hospital, or hope the problem would go away. Now, a telemedicine programme is changing that.
            In each participating village, a trained health worker runs a small clinic equipped with a tablet, a blood pressure monitor and basic diagnostic tools. Patients describe their symptoms, the health worker takes measurements, and a doctor in the district hospital examines them by video. Prescriptions are sent electronically to a pharmacy, and medicines are delivered by the next morning.
            The results have been encouraging. In the first two years, the programme carried out over forty thousand consultations. Doctors estimate that around 80% of patients could be treated without travelling. For elderly patients and pregnant women in particular, this has made a huge difference.
            The programme is not without its problems. Internet connections can be unreliable, especially during the monsoon, and some conditions simply cannot be diagnosed without a physical examination. Some older residents were initially suspicious of being examined by a doctor on a screen.
            Nevertheless, trust has grown, largely thanks to the local health workers, who are usually women from the same villages. "People know me," says one. "If I say the doctor is good, they believe me."
            The state government now plans to expand the programme to two hundred more villages.
        """, """
            What problem did villagers face before the programme?|Long journeys to reach a hospital|No local pharmacies at all|Too many doctors|'travel for up to six hours on mountain roads'.
            How does a consultation work?|A health worker takes measurements, and a doctor examines the patient by video.|Doctors visit every village weekly.|Patients phone the hospital themselves.|Described in the second paragraph.
            How many patients can be treated without travelling?|About 80%|About 20%|All of them|'around 80% of patients'.
            Which problem with the programme is mentioned?|Unreliable internet during the monsoon|Too many patients|The medicines are too expensive|'Internet connections can be unreliable'.
            Why has trust in the programme grown?|Because of local health workers whom villagers know|Because the doctors visited in person|Because it is free|'largely thanks to the local health workers'.
            What will happen next?|The programme will expand to more villages.|The programme will end.|Hospitals will close.|'plans to expand the programme to two hundred more villages.'
        """),
        A1Text("language-loss", "When a Language Disappears", "Essay", PHILOSOPHY, """
            Linguists estimate that around half of the world's seven thousand languages could disappear by the end of this century. Every few weeks, somewhere in the world, the last fluent speaker of a language dies. Should we be concerned?
            Some argue that language loss is a natural process. Languages have always risen and fallen, and a world in which more people share fewer languages makes communication, trade and education easier. Parents who encourage their children to learn a dominant language are often making a rational choice to improve their opportunities.
            Yet this view overlooks what is lost. A language is not simply a set of words; it contains a community's knowledge, history and way of seeing the world. Many indigenous languages, for example, have detailed vocabularies for local plants, animals and weather patterns that scientists are only beginning to understand. When the language goes, much of this knowledge goes with it.
            There is also the question of identity. For many communities, their language is closely tied to their sense of who they are. The loss of a language can be accompanied by a loss of confidence and cultural pride.
            Fortunately, decline is not inevitable. Revival programmes in several countries, using schools, radio and even mobile apps, have increased the number of young speakers of endangered languages. The key, experts say, is not to replace dominant languages but to allow people to speak both.
        """, """
            What do linguists predict?|About half of the world's languages could disappear this century.|All languages will survive.|New languages will replace old ones every week.|'around half… could disappear by the end of this century'.
            Why do some people think language loss is not a problem?|Fewer shared languages make communication easier.|Languages never change.|Nobody speaks small languages.|'makes communication, trade and education easier'.
            What does the writer say is contained in a language?|A community's knowledge, history and worldview|Only grammar rules|Mainly modern vocabulary|'contains a community's knowledge, history and way of seeing the world'.
            What example of lost knowledge is given?|Words for local plants, animals and weather|Words for technology|Names of cities|'detailed vocabularies for local plants, animals and weather patterns'.
            What do revival programmes use?|Schools, radio and mobile apps|Only textbooks|Television adverts only|'using schools, radio and even mobile apps'.
            What do experts recommend?|Allowing people to speak both their own and dominant languages|Replacing dominant languages|Stopping all revival programmes|'allow people to speak both'.
        """),
        A1Text("cycling-city", "How One City Fell in Love with Cycling", "Article", SOCIAL, """
            Twenty years ago, cycling in the city was something few people did by choice. Roads were dominated by cars, and cyclists risked their lives in heavy traffic. Today, more than a third of all journeys are made by bicycle. How did this transformation happen?
            It began with a crisis. Air pollution reached such dangerous levels that schools were closed for several days. Public pressure forced the city council to act, and a new mayor promised to make cycling "safe enough for an eight-year-old".
            The council built a network of protected cycle lanes, physically separated from traffic. It introduced a public bicycle-sharing scheme with stations every few hundred metres, and it reduced speed limits on residential streets. Crucially, the changes were made quickly, so people saw the benefits before opposition could grow.
            Not everyone was happy. Shop owners feared losing customers who arrived by car, and some drivers complained about the loss of road space. However, studies later showed that cyclists visited local shops more often and spent more in total over a month than drivers.
            The benefits have been considerable. Air quality has improved, traffic accidents have fallen and residents report feeling healthier. The city now attracts planners from around the world who want to learn from its experience.
            The lesson, according to the former mayor, is simple: "People don't cycle because they're brave. They cycle when it feels safe and easy."
        """, """
            What was cycling like in the city twenty years ago?|Dangerous and unpopular|Very common|Banned by law|'cyclists risked their lives in heavy traffic'.
            What crisis led to change?|Dangerous air pollution that closed schools|A shortage of petrol|A bicycle factory closing|'Air pollution reached such dangerous levels that schools were closed'.
            What was 'crucial' about how the changes were made?|They were made quickly.|They were made very slowly.|They were made in secret.|'the changes were made quickly'.
            What did studies show about cyclists and shops?|Cyclists visited more often and spent more in total.|Cyclists never visited local shops.|Shops lost most of their customers.|'cyclists visited local shops more often and spent more in total'.
            Which benefit is mentioned?|Fewer traffic accidents|Higher car sales|More parking spaces|'traffic accidents have fallen'.
            What is the former mayor's main point?|People cycle when it feels safe and easy.|Only brave people cycle.|Cycling should be compulsory.|'They cycle when it feels safe and easy.'
        """),
        A1Text("job-advert-response", "Applying for a Volunteer Role", "Letter", PROFESSIONAL, """
            Dear Ms D'Souza,
            I am writing in response to your advertisement for volunteer reading mentors at the Sunrise Children's Library. I would very much like to be considered for the role.
            I am a third-year English literature student at St Xavier's College, and I have always been passionate about reading. Over the past two years, I have volunteered at a community centre, where I helped run a weekly storytelling session for children aged six to ten. I learned how to choose books that suit different ages and how to keep young children engaged, particularly those who find reading difficult.
            I was especially interested to read that your mentors work with the same small group of children throughout the year. I believe that building a relationship over time is the most effective way to develop confidence, and I would value the opportunity to see children's progress.
            I am available on Tuesday and Thursday afternoons and on Saturday mornings. As my college term ends in April, I would also be able to offer additional hours during the summer holidays.
            I have attached my CV and a reference from the community centre coordinator. I would be happy to attend an interview at any time convenient for you.
            Thank you for considering my application.
            Yours sincerely,
            Sneha Kulkarni
        """, """
            What is Sneha applying for?|A volunteer reading mentor role|A paid teaching job|A place at college|'volunteer reading mentors'.
            What experience does she describe?|Running storytelling sessions for children|Working in a bookshop|Teaching at a school|'helped run a weekly storytelling session'.
            What did she learn from her previous experience?|How to choose suitable books and keep children engaged|How to manage a library|How to write children's books|'how to choose books… and how to keep young children engaged'.
            Why is she interested in working with the same group of children?|She believes long-term relationships build confidence.|It is easier for her.|She prefers small classes.|'building a relationship over time is the most effective way'.
            What extra availability does she offer?|More hours in the summer holidays|Sunday afternoons|Every evening|'additional hours during the summer holidays'.
            What has she included with her letter?|Her CV and a reference|A book review|Her exam results|'my CV and a reference'.
        """),
        A1Text("heritage-dilemma", "Old Buildings, New Needs", "Discussion article", DEBATE, """
            In the centre of many Indian cities stand old mansions, warehouses and markets that are slowly falling apart. Some people see them as precious heritage; others see valuable land that could provide much-needed housing and offices. The debate over what to do with them raises difficult questions.
            Supporters of preservation argue that historic buildings give cities their character and connect residents to their past. They also point out that heritage can be economically valuable: restored districts often attract tourists, cafés and creative businesses. In some cities, old warehouses have been successfully converted into museums and shopping areas.
            However, restoration is expensive, and many owners cannot afford it. Strict preservation rules may prevent them from making changes, leaving buildings empty and decaying. Meanwhile, cities face severe housing shortages, and some argue that it is hard to justify protecting old buildings when people need homes.
            Some planners suggest a middle path: protecting the most important buildings strictly, while allowing others to be adapted with modern interiors behind historic facades. Financial incentives, such as tax reductions for owners who restore buildings, could also help.
            Ultimately, the question is not simply whether to preserve or demolish, but how to balance a city's history with the needs of the people who live in it today.
        """, """
            What is the central debate in the article?|Whether to preserve old buildings or use the land for new development|Whether to build more museums|Whether tourists should visit cities|The first paragraph presents both views.
            Which economic argument do supporters of preservation make?|Restored districts attract tourists and businesses.|Old buildings are cheap to maintain.|Heritage buildings pay high taxes.|'restored districts often attract tourists, cafés and creative businesses'.
            What problem can strict preservation rules cause?|Owners may leave buildings empty and decaying.|Buildings become too modern.|Tourists stop visiting.|'leaving buildings empty and decaying'.
            What 'middle path' do some planners suggest?|Strictly protect important buildings and adapt others behind historic facades|Demolish all old buildings|Ban all new buildings|'protecting the most important buildings strictly, while allowing others to be adapted'.
            How could financial incentives help?|Tax reductions could encourage owners to restore buildings.|They would pay for new offices.|They would reduce rents for tourists.|'tax reductions for owners who restore buildings'.
            What is the writer's conclusion?|A balance between history and present needs is required.|All heritage must be preserved.|Development is always more important.|'how to balance a city's history with the needs of the people'.
        """),
        A1Text("sleep-teenagers", "Why Teenagers Can't Get Up", "Science explainer", SCIENCE, """
            Parents often complain that teenagers stay up too late and are impossible to wake in the morning. It is tempting to blame laziness or smartphones, but science suggests that biology plays a major role.
            During adolescence, the body's internal clock shifts. The hormone melatonin, which makes us feel sleepy, is released about two hours later in teenagers than in children or adults. As a result, many teenagers genuinely do not feel tired until eleven at night or later. Yet they still need between eight and ten hours of sleep to function well.
            When school starts early, the result is chronic sleep deprivation. Studies have linked insufficient sleep in teenagers to poorer concentration, lower exam results, higher rates of anxiety and even an increased risk of road accidents among young drivers.
            Some schools have experimented with later start times. In one American study, moving the start of school from 7.50 to 8.45 a.m. led to improved attendance, fewer students falling asleep in class and better grades. Critics point out that later starts can be difficult for working parents and can affect after-school activities, but supporters argue that the benefits outweigh these practical problems.
            Smartphones do make the situation worse, as bright screens can delay melatonin even further. Experts recommend switching off devices an hour before bed.
            Understanding the science may help families argue less. A teenager who struggles to get up is not necessarily lazy, but may simply be living on a different clock.
        """, """
            What does the article say about teenagers' sleep problems?|Biology plays a major role.|They are only caused by laziness.|Smartphones are the only cause.|'science suggests that biology plays a major role'.
            How does melatonin change in adolescence?|It is released about two hours later.|It stops being produced.|It is released earlier.|'released about two hours later in teenagers'.
            Which effect of lack of sleep is mentioned?|Higher rates of anxiety|Better concentration|Increased height|'higher rates of anxiety'.
            What happened when the American school started later?|Attendance and grades improved.|Students slept more in class.|Parents were all happy.|'improved attendance… better grades'.
            What do critics say about later start times?|They can be difficult for working parents.|They have no effect on students.|They increase road accidents.|'difficult for working parents'.
            What do experts recommend about smartphones?|Switching them off an hour before bed|Using them to wake up|Keeping them in the bedroom|'switching off devices an hour before bed'.
        """),
    )
}
