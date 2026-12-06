package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.rule
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.MistakeCategory.*

/** B2 grammar, section G (syllabus 53–57): inversion, emphasis, ellipsis and advanced question tags. */
internal object B2GrammarEmphasis {

    private val negInversion = rule("b2-negative-inversion", "Inversion after negative adverbials", B2, WORD_ORDER,
        "In formal or dramatic English, some negative expressions go at the start of the sentence, and then the auxiliary comes before the subject (like a question).",
        """
        Never have I seen such a beautiful sunset. (= I have never seen...)
        Rarely / Seldom do we get visitors here.
        Not only did she win, but she also broke the record.
        Under no circumstances should you open this door. / At no time did he mention the problem.
        Use do / does / did when there is no other auxiliary: Rarely does he complain. (NOT Rarely he complains)
        """,
        listOf("Never have I felt so proud.", "Rarely do you see such kindness.", "Not only is she clever, but she is also very kind.", "Under no circumstances should you share your password."),
        listOf("Never I have seen such a mess." to "Inversion: Never have I seen such a mess.",
            "Rarely he goes out at night." to "Add do / does: Rarely does he go out at night.",
            "Not only she sings, but she also dances." to "Not only does she sing, but she also dances."),
        "Speeches, formal writing, stories and strong emphasis.",
        "Negative adverbial + auxiliary + subject + verb.")

    private val onlyInversion = rule("b2-inversion-only-hardly-no-sooner", "Inversion after Only, Not until, Hardly and No sooner", B2, WORD_ORDER,
        "After these time expressions at the start of a sentence, the auxiliary comes before the subject.",
        """
        Only then / Only when / Only after + clause, + inversion: Only when I got home did I realise I'd lost my keys.
        Not until + time / clause + inversion: Not until midnight did the rain stop.
        Hardly / Scarcely ... when: Hardly had I sat down when the phone rang. (= immediately after)
        No sooner ... than: No sooner had we arrived than it started to rain.
        Hardly / No sooner usually go with the past perfect.
        """,
        listOf("Only then did I understand the problem.", "Not until I left home did I appreciate my parents.", "Hardly had the film started when the power went off.", "No sooner had she paid than she saw it cheaper online."),
        listOf("Only when I got home I realised." to "Inversion in the main clause: Only when I got home did I realise.",
            "No sooner had we arrived when it rained." to "No sooner ... than: No sooner had we arrived than it rained.",
            "Hardly I had sat down when the phone rang." to "Hardly had I sat down when the phone rang."),
        "Dramatic stories, formal writing, describing things that happened immediately after each other.",
        "Only when / Not until ... + auxiliary + subject · Hardly had ... when · No sooner had ... than.")

    private val emphaticDo = rule("b2-emphatic-do-at-all", "Emphasis with do / does / did, at all, whatsoever, the very", B2, SENTENCE_STRUCTURE,
        "We add do / does / did before the main verb to emphasise a positive statement, often to contrast or correct. Other words strengthen negatives and nouns.",
        """
        Emphatic do: I do like your new haircut! / She does work hard, you know. / I did lock the door — I'm sure!
        Imperatives: Do sit down. (warm, polite) / Do be careful.
        Strengthening negatives: I don't like it at all. / There's no evidence whatsoever. / I have no idea whatever.
        the very + noun (exactly that one): That's the very book I was looking for! / At the very beginning...
        """,
        listOf("I do understand how you feel.", "He did say he would come — I heard him.", "Do help yourself to more food.", "There's no reason whatsoever to worry."),
        listOf("I do likes coffee." to "do + base verb: I do like coffee.",
            "She did called me yesterday." to "did + base verb: She did call me.",
            "I didn't understand nothing at all." to "One negative: I didn't understand anything at all."),
        "Correcting people, reassuring, polite invitations, strong denials.",
        "do / does / did + base verb = emphasis · at all / whatsoever = strong negative · the very = exactly.")

    private val ellipsis = rule("b2-ellipsis-substitution", "Ellipsis and substitution: so, not, to, do so, one", B2, SENTENCE_STRUCTURE,
        "To avoid repeating words, we replace them (substitution) or leave them out (ellipsis).",
        """
        so / not after think, hope, expect, suppose, be afraid: Is it going to rain? — I hope not. / I think so. / I'm afraid so.
        Negative with think, expect, suppose: I don't think so. / I don't suppose so.
        to instead of a whole infinitive: Would you like to come? — I'd love to. / I didn't want to go, but I had to.
        Auxiliary instead of a verb phrase: She can speak French, and so can I. / He said he'd call, but he didn't.
        do so (formal): We asked him to leave, and he did so.
        one / ones instead of a countable noun: I like the blue shirt more than the red one.
        """,
        listOf("Will they win? — I expect so.", "Is she coming? — I'm afraid not.", "I meant to call you, but I forgot to.", "Which bag is yours? — The black one."),
        listOf("Are you coming? — I hope it." to "Use so / not: I hope so.",
            "Would you like to join us? — I'd love." to "Keep 'to': I'd love to.",
            "I don't hope so." to "With hope, use: I hope not."),
        "Natural conversation, short answers, writing without repetition.",
        "I think so / I hope not · I'd love to · so can I · the red one.")

    private val tagsAdvanced = rule("b2-question-tags-advanced", "Question tags: special cases", B2, QUESTIONS_NEGATIVES,
        "Some question tags don't follow the simple pattern.",
        """
        I am → aren't I? I'm right, aren't I?
        Let's → shall we? Let's go, shall we?
        Imperatives → will you? / won't you? / can you? / could you? Close the door, will you? / Sit down, won't you?
        Negative words (never, hardly, nobody, nothing, no one) make the sentence negative → positive tag: You never call, do you? / Nobody came, did they?
        nobody / somebody / everyone → they: Everyone's here, aren't they?
        nothing / everything → it: Nothing happened, did it?
        """,
        listOf("I'm late again, aren't I?", "Let's order pizza, shall we?", "Pass me the salt, could you?", "Nobody called while I was out, did they?"),
        listOf("I'm right, amn't I?" to "I am → aren't I?",
            "Let's start, will we?" to "Let's → shall we?",
            "You never eat meat, don't you?" to "never = negative → positive tag: do you?"),
        "Conversation: checking information, making suggestions, polite requests.",
        "aren't I · shall we · will / could you (imperatives) · never / nobody → positive tag · everyone → they · nothing → it.")

    val rules = listOf(negInversion, onlyInversion, emphaticDo, ellipsis, tagsAdvanced)

    val topics = listOf(
        B2Topic("gr-b2-negative-inversion", 53, negInversion, "Never have I seen such a sunset. Not only did she win...", """
            F|Never ___ I seen such a beautiful sunset.|have|Never + have + subject.
            F|Rarely ___ we get visitors in this village.|do|Rarely + do + subject.
            F|Not only ___ she win the race, but she also broke the record.|did|Not only + did.
            F|Under no circumstances ___ you open this door.|should|Under no circumstances + should.
            F|Seldom ___ he complain about anything.|does|Seldom + does.
            F|At no time ___ the manager mention the problem.|did|At no time + did.
            F|Never before ___ the city seen such heavy rain.|had|Never before + had.
            F|Not only is the hotel cheap, but it ___ also very clean.|is|Second part: normal order.
            F|Rarely ___ you find such good service these days.|do|Rarely + do.
            F|In no way ___ I responsible for the accident.|am|In no way + am.
            F|Never in my life ___ I been so embarrassed.|have|Never + have.
            F|Little ___ she know what was waiting for her.|did|Little + did (stories).
            X|Never I have seen such a mess.|Never have I seen such a mess.;I have never seen such a mess.|Inversion.
            X|Rarely he goes out at night.|Rarely does he go out at night.;He rarely goes out at night.|Add does.
            X|Not only she sings, but she also dances.|Not only does she sing, but she also dances.|Not only + does.
            X|Under no circumstances you should leave the room.|Under no circumstances should you leave the room.|should + subject.
            X|Seldom we eat out these days.|Seldom do we eat out these days.;We seldom eat out these days.|do + subject.
            X|At no time the police said he was guilty.|At no time did the police say he was guilty.|did + base verb.
            X|Never has she visited Delhi before last year.|She had never visited Delhi before last year.;Never had she visited Delhi before last year.|Tense: had.
            X|Not only did he lied, but he also stole.|Not only did he lie, but he also stole.|did + base verb.
            M|Choose the correct sentence.|Never have I tasted such delicious food.|Never I have tasted such delicious food.|Never tasted I such delicious food.|Inversion.
            M|Choose the correct sentence.|Rarely does it snow in Mumbai.|Rarely it snows in Mumbai.|Rarely snows it in Mumbai.|do / does + subject.
            M|Which sentence is the most formal?|Under no circumstances should staff accept gifts.|Staff shouldn't take gifts.|Don't take gifts, guys.|Inversion = formal.
            M|Choose the correct sentence.|Not only did they lose, but they also played badly.|Not only they lost, but they also played badly.|Not only lost they, but they also played badly.|Not only + did.
            M|'Seldom do we see such talent.' This means:|We don't often see such talent.|We often see such talent.|We never see talent.|Seldom = rarely.
            M|Choose the correct sentence.|At no time was the public in danger.|At no time the public was in danger.|At no time was in danger the public.|was + subject.
            A|Never have I been so happy.
            A|Rarely do we see such beautiful weather.
            A|Not only did he forget my birthday, but he also forgot our anniversary.
            A|Under no circumstances should you leave your bag unattended.
            A|Seldom does she ask for help.
            T|Rewrite starting with 'Never'.|I have never seen such a big crowd.|Never have I seen such a big crowd.|Inversion.
            T|Rewrite starting with 'Rarely'.|We rarely go to the cinema these days.|Rarely do we go to the cinema these days.|Rarely + do.
            T|Rewrite starting with 'Not only'.|She speaks French, and she also speaks Japanese.|Not only does she speak French, but she also speaks Japanese.|Not only + does.
            T|Rewrite starting with 'Under no circumstances'.|You must not give your PIN to anyone.|Under no circumstances should you give your PIN to anyone.|should + subject.
            T|Rewrite starting with 'At no time'.|The pilot never lost control of the plane.|At no time did the pilot lose control of the plane.|did + subject.
            T|Rewrite starting with 'Seldom'.|He seldom gets angry.|Seldom does he get angry.|Seldom + does.
            C|Emphasise that you have never felt so tired, using inversion.|Never have I felt so tired.;Never in my life have I felt so tired.|Never + have.
            C|Write a formal rule: employees must not, in any situation, share customer data.|Under no circumstances should employees share customer data.|Under no circumstances.
            C|Say that the restaurant was expensive and also rude, starting with 'Not only'.|Not only was the restaurant expensive, but the staff were also rude.;Not only was the restaurant expensive, but it was also rude.|Not only + was.
            O|Put the speech in order.|Good evening, everyone.;Never have I been so proud of a team.;Not only did you finish the project early, but you also stayed under budget.;Rarely do we see such dedication.|Greeting, emphasis, achievement, praise.
            W|Write two sentences with inversion, starting with 'Never' and 'Not only'.|Never have I eaten such spicy food. Not only was the train late, but it was also very crowded.|16
            W|Write a formal warning using 'Under no circumstances'.|Under no circumstances should children play near the swimming pool alone.|9
            W|Write a sentence starting with 'Rarely' or 'Seldom'.|Rarely do I get a chance to sleep late.|7
            """),
        B2Topic("gr-b2-inversion-only-hardly-no-sooner", 54, onlyInversion, "Only then did I understand. No sooner had we arrived than it rained.", """
            F|Only when I got home ___ I realise I had lost my keys.|did|Only when ... + did.
            F|Not until midnight ___ the rain stop.|did|Not until + did.
            F|Hardly ___ I sat down when the phone rang.|had|Hardly + had.
            F|No sooner had we arrived ___ it started to rain.|than|No sooner ... than.
            F|Only then ___ I understand the problem.|did|Only then + did.
            F|Hardly had the film started ___ the power went off.|when|Hardly ... when.
            F|Not until I left home ___ I appreciate my parents.|did|Not until + did.
            F|No sooner ___ she paid than she saw it cheaper online.|had|No sooner + had.
            F|Only after the meeting ___ we hear the news.|did|Only after + did.
            F|Scarcely ___ we left the house when it began to snow.|had|Scarcely + had.
            F|Only by working hard ___ you succeed.|will;can|Only by + will/can.
            F|Not until the results came out ___ he believe he had passed.|did|Not until + did.
            X|Only when I got home I realised.|Only when I got home did I realise.;Only when I got home did I realize.|Inversion in the main clause.
            X|No sooner had we arrived when it rained.|No sooner had we arrived than it rained.|No sooner ... than.
            X|Hardly I had sat down when the phone rang.|Hardly had I sat down when the phone rang.|Inversion.
            X|Not until the end of the film I understood the story.|Not until the end of the film did I understand the story.|did + base verb.
            X|Only then I saw the danger.|Only then did I see the danger.|Only then + did.
            X|No sooner I had closed my eyes than the alarm went off.|No sooner had I closed my eyes than the alarm went off.|had + subject.
            X|Hardly had she left than he arrived.|Hardly had she left when he arrived.;No sooner had she left than he arrived.|Hardly ... when.
            X|Only after he apologised she forgave him.|Only after he apologised did she forgive him.;Only after he apologized did she forgive him.|did + subject.
            M|'No sooner had I sat down than the bus left.' What happened?|The bus left immediately after I sat down.|I sat down after the bus left.|I didn't sit down.|No sooner = immediately.
            M|Choose the correct sentence.|Only when the lights came on did we see the damage.|Only when the lights came on we saw the damage.|Only when did the lights come on we saw the damage.|Inversion in the main clause.
            M|Choose the correct sentence.|Hardly had we started when it began to rain.|Hardly we had started when it began to rain.|Hardly had we started than it began to rain.|Hardly had ... when.
            M|Which word pairs with 'No sooner'?|than|when|that|No sooner ... than.
            M|Choose the correct sentence.|Not until I saw it myself did I believe it.|Not until I saw it myself I believed it.|Not until did I see it myself I believed it.|Not until + clause + did.
            M|Choose the correct sentence.|Only then did she realise her mistake.|Only then she realised her mistake.|Only then realised she her mistake.|Only then + did.
            A|Only when I read the letter did I understand.
            A|Not until the next day did we hear the news.
            A|Hardly had I closed the door when the doorbell rang.
            A|No sooner had the match started than it began to rain.
            A|Only then did I realise how lucky I was.
            T|Rewrite starting with 'Only when'.|I understood the joke only when she explained it.|Only when she explained it did I understand the joke.|Only when ... did.
            T|Rewrite starting with 'Not until'.|The shop didn't open until ten o'clock.|Not until ten o'clock did the shop open.|Not until + did.
            T|Rewrite starting with 'Hardly'.|As soon as I had got into bed, the baby started crying.|Hardly had I got into bed when the baby started crying.|Hardly had ... when.
            T|Rewrite starting with 'No sooner'.|As soon as we had ordered, the waiter brought the food.|No sooner had we ordered than the waiter brought the food.|No sooner had ... than.
            T|Rewrite starting with 'Only then'.|Then I realised that I had made a mistake.|Only then did I realise that I had made a mistake.;Only then did I realize that I had made a mistake.|Only then + did.
            T|Rewrite starting with 'Only after'.|She agreed only after we had explained everything.|Only after we had explained everything did she agree.|Only after + did.
            C|You only saw the problem when you looked closely. Use 'Only when'.|Only when I looked closely did I see the problem.|Only when + did.
            C|The guests arrived immediately after you finished cooking. Use 'No sooner'.|No sooner had I finished cooking than the guests arrived.|No sooner ... than.
            C|You didn't relax until the exams were over. Use 'Not until'.|Not until the exams were over did I relax.|Not until + did.
            O|Put the story in order.|It had been a long, stressful day.;No sooner had I got home than the power went off.;Only when I found a candle did I start to relax.;Not until midnight did the lights come back on.|Background, event, reaction, ending.
            W|Write two sentences, one with 'No sooner ... than' and one with 'Only when'.|No sooner had I left the house than it started to rain. Only when I reached the office did I notice my wet shoes.|20
            W|Write a sentence starting with 'Not until'.|Not until I lived alone did I learn to cook.|8
            W|Write a sentence starting with 'Hardly had ... when'.|Hardly had I started my presentation when the projector stopped working.|9
            """),
        B2Topic("gr-b2-emphatic-do-at-all", 55, emphaticDo, "I do like your haircut! There's no reason whatsoever to worry.", """
            F|I ___ like your new haircut — it really suits you!|do|Emphatic do.
            F|She ___ work hard, you know. Don't be unfair.|does|Emphatic does.
            F|I ___ lock the door. I'm sure I did!|did|Emphatic did.
            F|___ sit down and make yourself comfortable.|Do|Emphatic imperative.
            F|I don't like horror films ___ all.|at|not ... at all.
            F|There's no evidence ___ that he was involved.|whatsoever;whatever|Strong negative.
            F|That's the ___ book I was looking for!|very|the very = exactly.
            F|He ___ say he would come — I heard him.|did|Emphatic did.
            F|___ be careful on the icy roads.|Do|Emphatic imperative.
            F|I didn't sleep ___ all last night.|at|at all.
            F|You ___ look tired. Why don't you rest?|do|Emphatic do.
            F|At the ___ end of the film, we find out the truth.|very|the very end.
            X|I do likes coffee.|I do like coffee.|do + base verb.
            X|She did called me yesterday.|She did call me yesterday.|did + base verb.
            X|I didn't understand nothing at all.|I didn't understand anything at all.|One negative.
            X|He does works hard.|He does work hard.|does + base verb.
            X|Do to sit down, please.|Do sit down, please.|Do + base verb.
            X|There is no reason whatsoever for to worry.|There is no reason whatsoever to worry.|to + verb.
            X|I did enjoyed the party.|I did enjoy the party.|did + base verb.
            X|That's the very exactly place where we met.|That's the very place where we met.;That's exactly the place where we met.|Don't double the emphasis.
            M|'I did post the letter!' Why does the speaker use 'did'?|to insist it's true|to ask a question|to make it negative|Emphatic did.
            M|Choose the correct sentence.|She does speak excellent English.|She does speaks excellent English.|She do speak excellent English.|does + base verb.
            M|Choose the correct sentence.|I don't know him at all.|I don't know him all at.|I know him not at all yes.|not ... at all.
            M|'Do come in!' This sounds:|warm and polite|angry|like a question|Emphatic imperative.
            M|Choose the correct sentence.|He has no money whatsoever.|He has no money whatsoever not.|He hasn't no money whatsoever.|no + noun + whatsoever.
            M|'That's the very thing I need!' This means:|exactly the thing|a big thing|a thing I don't need|the very = exactly.
            A|I do understand how you feel.
            A|Do help yourself to some more rice.
            A|There's no need whatsoever to apologise.
            A|He did promise to call me.
            A|I don't mind at all.
            T|Add emphasis with 'do / does / did'.|I like this song.|I do like this song.|Emphatic do.
            T|Add emphasis with 'did'.|You said you would help me!|You did say you would help me!|Emphatic did.
            T|Make the negative stronger with 'at all'.|I didn't enjoy the film.|I didn't enjoy the film at all.|at all.
            T|Make the negative stronger with 'whatsoever'.|There's no doubt about it.|There's no doubt whatsoever about it.;There's no doubt about it whatsoever.|whatsoever.
            T|Make the invitation warmer.|Stay for dinner.|Do stay for dinner.|Emphatic imperative.
            T|Emphasise 'exactly that one' with 'the very'.|This is exactly the dress I wanted.|This is the very dress I wanted.|the very.
            C|Your friend thinks you don't care. Insist that you care.|I do care about you!;I do care!|Emphatic do.
            C|Your mother thinks you didn't call her. You did.|I did call you, Mum!;I did call you!|Emphatic did.
            C|Say strongly that you have no idea where your brother is.|I have no idea at all where he is.;I have no idea whatsoever where my brother is.;I have no idea whatsoever.|Strong negative.
            O|Put the conversation in order.|You never listen to me!;That's not true. I do listen to you.;Then why didn't you buy the milk?;I did buy it! It's in the fridge.|Complaint, denial, question, insistence.
            W|Write two sentences using emphatic 'do' or 'did' to correct someone.|I do eat vegetables — I had a salad today. She did send the email; I saw it.|14
            W|Write a sentence using 'not ... at all' or 'whatsoever'.|I didn't understand the lecture at all.|5
            W|Write a warm invitation using 'Do'.|Do come and visit us when you're in Chennai.|7
            """),
        B2Topic("gr-b2-ellipsis-substitution", 56, ellipsis, "I hope so. I'm afraid not. I'd love to. The red one.", """
            F|Will it rain tomorrow? — I hope ___.|not|hope not (negative).
            F|Is she coming to the party? — I think ___.|so|think so.
            F|Would you like to join us? — I'd love ___.|to|I'd love to.
            F|Did they win? — I'm afraid ___. They lost.|not|afraid not.
            F|She can speak French, and so ___ I.|can|so + auxiliary + subject.
            F|I meant to call you, but I forgot ___.|to|Ellipsis after to.
            F|Which bag is yours? — The black ___.|one|one = bag.
            F|Is the shop open on Sundays? — I don't ___ so.|think;suppose|don't think so.
            F|He said he'd help, but he ___.|didn't;did not|Auxiliary for the verb phrase.
            F|We asked them to leave, and they did ___.|so|do so (formal).
            F|I prefer the new shoes to the old ___.|ones|ones = plural.
            F|Are you going to apply? — Yes, I'm planning ___.|to|planning to.
            X|Are you coming? — I hope it.|Are you coming? — I hope so.|hope so.
            X|Would you like to join us? — I'd love.|Would you like to join us? — I'd love to.|Keep 'to'.
            X|Will it be expensive? — I don't hope so.|Will it be expensive? — I hope not.|hope not.
            X|I like the green dress more than the red.|I like the green dress more than the red one.|one for countable nouns.
            X|She didn't want to go, but she had.|She didn't want to go, but she had to.|had to.
            X|Is he married? — I think not so.|Is he married? — I don't think so.;Is he married? — I think not.|don't think so.
            X|My brother can swim and so I can.|My brother can swim and so can I.;My brother can swim, and so can I.|so + auxiliary + subject.
            X|Which shoes do you want? — The black one.|Which shoes do you want? — The black ones.|Plural → ones.
            M|Is the train late? (You think it isn't.) Which answer is correct?|I don't think so.|I think not so.|I don't hope so.|don't think so.
            M|"Can you come tomorrow?" "___ — I have to work."|I'm afraid not.|I'm afraid so not.|I afraid not.|afraid not.
            M|Choose the correct answer: "Do you want to come?"|I'd like to, but I'm busy.|I'd like, but I'm busy.|I'd like it to, but I'm busy.|Keep 'to'.
            M|Choose the correct sentence.|These apples are better than the ones we bought last week.|These apples are better than the one we bought last week apples.|These apples are better than ones.|ones.
            M|Choose the correct sentence.|I haven't seen the film, and neither has my sister.|I haven't seen the film, and neither my sister has.|I haven't seen the film, and neither has seen my sister.|neither + auxiliary + subject.
            M|"Will it be sunny?" (You want it to be.) Which answer fits?|I hope so.|I hope it.|I hope yes.|hope so.
            A|Will she pass? — I expect so.
            A|Are they coming? — I'm afraid not.
            A|I wanted to help, but I wasn't able to.
            A|Which car is yours? — The white one.
            A|He promised to call, and he did.
            T|Shorten the answer with 'so' or 'not'.|Is it going to rain? — I think it is going to rain.|I think so.|think so.
            T|Shorten the answer.|Would you like to come? — I would love to come.|I'd love to.;I would love to.|Ellipsis after to.
            T|Shorten the answer.|Did you get the job? — I'm afraid I didn't get the job.|I'm afraid not.|afraid not.
            T|Avoid repeating the noun.|I don't want the big box; I want the small box.|I don't want the big box; I want the small one.|one.
            T|Avoid repeating the verb phrase.|I can't play chess, and my brother can't play chess.|I can't play chess, and neither can my brother.;I can't play chess, and nor can my brother.|neither + auxiliary.
            T|Rewrite formally with 'do so'.|The police asked him to stop, and he stopped.|The police asked him to stop, and he did so.|do so.
            C|Your friend asks if the meeting is cancelled. You hope it isn't.|I hope not.|hope not.
            C|You're offered a cup of tea and you want one. Reply naturally.|Yes, I'd love one.;I'd love one, thanks.;Yes, please. I'd love one.|one.
            C|Your colleague asks if you're going to the conference. You want to, but you can't.|I'd like to, but I can't.;I'd love to, but I can't.|Ellipsis after to.
            O|Put the conversation in order.|Are you coming to the beach on Sunday?;I'd love to, but I'm not sure I can.;Why not?;I might have to work. I hope not, though!|Question, answer, question, reason.
            W|Write two short answers using 'I hope so / I hope not / I'm afraid so / I'm afraid not'.|Will the shops be open? — I hope so. Is the flight delayed? — I'm afraid so.|12
            W|Write a sentence avoiding repetition with 'one' or 'ones'.|I don't like these shoes; I prefer the brown ones.|8
            W|Write a sentence avoiding repetition with an auxiliary (so / neither).|My sister loves spicy food, and so do I.|7
            """),
        B2Topic("gr-b2-question-tags-advanced", 57, tagsAdvanced, "I'm late, aren't I? Let's go, shall we? Nobody called, did they?", """
            F|I'm late again, ___ I?|aren't|I am → aren't I?
            F|Let's order a pizza, ___ we?|shall|Let's → shall we?
            F|Pass me the salt, ___ you?|could;will;would;can|Imperative → will/could you?
            F|Nobody called while I was out, ___ they?|did|Nobody → positive tag, they.
            F|You never eat meat, ___ you?|do|never → positive tag.
            F|Everyone's here, ___ they?|aren't|everyone → they.
            F|Nothing happened, ___ it?|did|nothing → positive tag, it.
            F|Sit down, ___ you? (friendly invitation)|won't;will|Invitation → won't you?
            F|She hardly ever complains, ___ she?|does|hardly ever → positive tag.
            F|Somebody left the window open, ___ they?|didn't|somebody → they.
            F|I'm not late, ___ I?|am|Negative → am I?
            F|Don't forget to call, ___ you?|will|Negative imperative → will you?
            X|I'm the oldest in the class, amn't I?|I'm the oldest in the class, aren't I?|aren't I.
            X|Let's start, will we?|Let's start, shall we?|shall we.
            X|You never eat meat, don't you?|You never eat meat, do you?|never → positive tag.
            X|Nobody came, didn't they?|Nobody came, did they?|Nobody → positive tag.
            X|Everyone enjoyed it, didn't he?|Everyone enjoyed it, didn't they?|everyone → they.
            X|Nothing is wrong, isn't it?|Nothing is wrong, is it?|nothing → positive tag.
            X|Close the door, do you?|Close the door, will you?;Close the door, could you?;Close the door, would you?|Imperative tag.
            X|He hardly works, doesn't he?|He hardly works, does he?|hardly → positive tag.
            M|Choose the correct tag: 'I'm next, ...?'|aren't I|amn't I|am not I|I am → aren't I.
            M|Choose the correct tag: 'Let's take a break, ...?'|shall we|don't we|will we|Let's → shall we.
            M|Choose the correct tag: 'No one saw you, ...?'|did they|didn't they|did he|no one → positive, they.
            M|Choose the correct tag: 'Open the window, ...?'|could you|don't you|do you|Imperative → could / will you.
            M|Choose the correct tag: 'You've never been to Kerala, ...?'|have you|haven't you|did you|never → positive tag.
            M|Choose the correct tag: 'Everything's ready, ...?'|isn't it|aren't they|is it|everything → it.
            A|I'm in the right place, aren't I?
            A|Let's go for a walk, shall we?
            A|Nobody has seen my keys, have they?
            A|Turn the music down, will you?
            A|You'll never guess what happened, will you?
            T|Add a question tag.|I'm invited to the wedding.|I'm invited to the wedding, aren't I?|aren't I.
            T|Add a question tag.|Let's meet at six.|Let's meet at six, shall we?|shall we.
            T|Add a question tag.|Nobody likes waiting.|Nobody likes waiting, do they?|nobody → do they.
            T|Add a polite question tag.|Help me carry these bags.|Help me carry these bags, will you?;Help me carry these bags, could you?;Help me carry these bags, would you?|Imperative tag.
            T|Add a question tag.|She never forgets a face.|She never forgets a face, does she?|never → positive.
            T|Add a question tag.|Everything is ready.|Everything is ready, isn't it?|everything → it.
            C|You think you're on the guest list. Check with a tag.|I'm on the guest list, aren't I?|aren't I.
            C|Suggest going to the cinema with a tag.|Let's go to the cinema, shall we?|shall we.
            C|Check that nobody has eaten yet.|Nobody has eaten yet, have they?|Positive tag.
            O|Put the conversation in order.|Let's start the meeting, shall we?;Everyone's here, aren't they?;Ravi isn't coming, is he?;No, he's ill. Let's begin, then.|Suggestion, check, check, answer.
            W|Write two sentences with special question tags (I'm ..., Let's ..., Nobody ...).|I'm older than you, aren't I? Let's have dinner outside, shall we?|10
            W|Write a polite request with an imperative and a tag.|Close the window, could you?|4
            W|Write a sentence with 'never' and a question tag.|You never drink coffee, do you?|5
            """),
    )
}
