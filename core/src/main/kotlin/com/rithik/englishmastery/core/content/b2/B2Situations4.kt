package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 31–40: sensitive personal conversations. */
internal object B2Situations4 {
    val all = listOf(
        A2Situation("honest-friend-feedback", "Giving honest feedback to a friend", "Tell a friend something difficult without hurting them",
            listOf("Can I be honest with you about something? | Asking permission", "I'm only saying this because I care. | Showing good intentions",
                "I might be wrong, but… | Softening", "From where I'm standing, … | Giving your perspective", "How do you feel about it yourself? | Inviting their view",
                "Whatever you decide, I'm on your side. | Reassuring"),
            """
                Anu: So, what do you think of my business plan?
                Divya: Can I be honest with you about something?
                Anu: Of course.
                Divya: I'm only saying this because I care. I might be wrong, but from where I'm standing, opening the café in that area seems risky. There are already four cafés on that road.
                Anu: Hmm. I did wonder about that.
                Divya: How do you feel about it yourself?
                Anu: Honestly, I chose it because it's near my flat.
                Divya: That makes sense. Maybe you could look at one or two other areas before you decide. Whatever you decide, I'm on your side.
            """,
            "Honest feedback between friends works best when you ask permission, show that you care, describe your view as a perspective (not a fact) and let your friend reach their own conclusion.", """
            M|How should you start a difficult conversation with a friend?|Can I be honest with you about something?|You're making a huge mistake.|Everyone thinks your idea is bad.|Ask permission first.
            M|Which phrase presents your view as a perspective?|From where I'm standing, it looks risky.|It's definitely going to fail.|Everyone knows it won't work.|Perspective, not fact.
            M|Your friend looks upset after your feedback. What could you say?|Whatever you decide, I'm on your side.|Well, you asked.|Don't be so sensitive.|Reassure them.
            F|I'm only saying this ___ I care about you.|because|Show good intentions.
            F|I might be ___, but I think it's too expensive.|wrong|Softening.
            F|Whatever you decide, I'm ___ your side.|on|'on someone's side' = supporting them.
            X|I say this for your good.|I'm saying this for your own good.;I'm saying this for your benefit.|'for your own good' is the natural phrase.
            A|How do you feel about the plan yourself?
            T|Make the comment kinder but still honest.|Your speech was boring.|I think your speech would be even more engaging with a personal story.;The ideas were good, but it might be more engaging if it were a little shorter.|Honest but constructive.
            O|Put the conversation in order.|Ask if you can be honest.;Explain that you care.;Share your perspective gently.;Ask how they feel and offer support.|Permission, care, view, support.
            Q|I really appreciate you saying that. Nobody else has been honest with me. I think I needed to hear it.|How does the friend respond?|She appreciates the honesty.|She is angry.|She ignores it.|'I really appreciate you saying that.'
            Q|I know you mean well, but I've already thought about this a lot, and I'm going ahead. I hope you can support me.|What does the friend decide?|To continue with her plan and ask for support|To cancel her plan|To ask someone else|'I'm going ahead. I hope you can support me.'
            D|I'm only saying this because I really care about you.
            W|Your friend is about to buy an expensive car they can't really afford. Write what you would say to share your concern kindly.|Can I be honest with you about something? I'm only saying this because I care. That car looks amazing, but I'm a bit worried about the monthly payments, especially since you're saving for a flat. I might be wrong, but would it make sense to look at a slightly cheaper model? Whatever you decide, I'm on your side.|45
            """),
        A2Situation("mediating-friends", "Helping two friends make up", "Stay neutral and help friends understand each other",
            listOf("I don't want to take sides. | Staying neutral", "I think there's been a misunderstanding. | Reframing the problem", "Have you thought about how it looked from her side? | Encouraging empathy",
                "She probably didn't mean it like that. | Offering another interpretation", "Would it help if you talked face to face? | Suggesting a solution",
                "You two have been friends for too long to let this come between you. | Appealing to the friendship"),
            """
                Rahul: I'm not speaking to Kabir anymore. He didn't even come to my birthday.
                Arjun: I don't want to take sides, but I think there's been a misunderstanding. His mother was in hospital that weekend.
                Rahul: He could have told me.
                Arjun: True. But have you thought about how it looked from his side? He was stressed and probably didn't want to spoil your day.
                Rahul: I didn't know about his mother.
                Arjun: Would it help if you talked face to face? You two have been friends for too long to let this come between you.
                Rahul: You're right. I'll call him tonight.
            """,
            "When helping friends resolve a disagreement, avoid taking sides, offer alternative explanations, encourage each person to imagine the other's view and suggest direct communication.", """
            M|One friend asks you to agree that the other is wrong. What should you say?|I care about you both, and I don't want to take sides.|Yes, he's terrible.|I'll stop speaking to him too.|Stay neutral.
            M|Which question encourages empathy?|How do you think it looked from her point of view?|Why is she always like that?|Who started it?|Imagine the other side.
            M|What's usually the most effective solution?|Encouraging them to talk directly|Passing messages between them|Telling everyone about the argument|Direct communication resolves misunderstandings.
            F|I don't want to take ___.|sides|'take sides' = support one person.
            F|She probably didn't ___ it like that.|mean|Offering another interpretation.
            F|Don't let this come ___ you.|between|'come between' = damage a relationship.
            X|I think there is a misunderstand.|I think there's been a misunderstanding.;I think there is a misunderstanding.|'misunderstanding' is the noun.
            A|Would it help if you two met for a coffee?
            T|Make the comment more neutral.|She was completely wrong to say that.|I can see why that upset you; I wonder if she meant it differently.;That must have hurt; maybe she didn't realise how it sounded.|Neutral language helps mediation.
            O|Put the conversation in order.|Listen to your friend's complaint.;Say you don't want to take sides.;Offer another explanation.;Suggest they talk directly.|Listen, neutral, reframe, connect.
            Q|I know she said sorry, but it felt like she was just saying it because she had to. She didn't seem to understand why I was upset.|Why isn't the friend satisfied with the apology?|It didn't seem sincere or understanding.|There was no apology.|The apology was too long.|'she didn't seem to understand why I was upset.'
            Q|Maybe tell her exactly that — not that her apology was wrong, but that you'd like her to understand how you felt.|What does the mediator suggest?|Explaining how she felt rather than criticising the apology|Ending the friendship|Demanding a second apology|'you'd like her to understand how you felt.'
            D|You two have been friends for too long to let this come between you.
            W|Two of your friends have fallen out over money one borrowed and didn't return. Write what you would say to one of them to help them reconcile.|I don't want to take sides, because you're both important to me. I know you're upset about the money, and that's completely understandable. But I think there's been a misunderstanding; she thought you'd agreed she could repay it after her exams. Would it help if you talked face to face and agreed a date? You've been friends for too long to let this come between you.|50
            """),
        A2Situation("tactful-refusal", "Refusing tactfully", "Say no to a request without damaging the relationship",
            listOf("I really appreciate you thinking of me. | Showing appreciation", "Unfortunately, I'm not in a position to… | Refusing", "The thing is, … | Giving a reason",
                "I'd hate to say yes and then let you down. | Explaining honestly", "What I could do is… | Offering an alternative", "I hope you understand. | Closing"),
            """
                Vikram: You're so good at design. Could you make the posters for our charity event? It's next week.
                Nisha: I really appreciate you thinking of me. Unfortunately, I'm not in a position to take it on this week. The thing is, I've got a deadline at work on Friday.
                Vikram: Oh, that's a shame.
                Nisha: I'd hate to say yes and then let you down. What I could do is send you a free template and give you some feedback on your design.
                Vikram: That would actually be really helpful.
                Nisha: Great. I hope you understand.
            """,
            "A tactful refusal is clear but warm. Thank the person, say no clearly, give a brief honest reason and, if possible, offer an alternative. Avoid vague answers like 'maybe' if you mean no.", """
            M|Which refusal is clear but polite?|I'm afraid I can't this time, but thank you for asking.|Maybe, I'll see.|No.|Clear and warm.
            M|Why offer an alternative?|It shows you still want to help in some way.|It makes the refusal longer.|It confuses the person.|Alternatives soften refusals.
            M|Why should you avoid saying 'maybe' when you mean no?|It creates false hope and causes problems later.|It's grammatically wrong.|It's too formal.|Be honest about your answer.
            F|I really ___ you thinking of me.|appreciate|Showing appreciation.
            F|Unfortunately, I'm not in a ___ to help this week.|position|'not in a position to' = unable to.
            F|What I ___ do is send you some ideas.|could|Offering an alternative.
            X|I'm sorry, but I can't to help you.|I'm sorry, but I can't help you.|After 'can't', use the base form without 'to'.
            A|I'd hate to agree and then let you down.
            T|Make the refusal more tactful.|No, I don't have time for that.|Thank you for asking, but I'm afraid I can't take that on at the moment.;I'm really sorry, but I don't have the time right now to do it properly.|Thank, refuse, reason.
            O|Put the refusal in order.|Thank them for asking.;Say no clearly.;Give a brief reason.;Offer an alternative.|Appreciate, refuse, explain, offer.
            Q|I'd love to come to the wedding, but it's the same weekend as my sister's graduation, and I promised her months ago. Could we meet up for dinner when you're back from your honeymoon?|Why can't the speaker go to the wedding?|It clashes with her sister's graduation.|She doesn't like weddings.|She is ill.|'the same weekend as my sister's graduation'.
            Q|I'm flattered that you asked me to lead the committee, but I've already got too much on. I'd be more useful as an ordinary member.|What does the speaker offer instead?|To be an ordinary member|To lead next year|To find someone else to lead|'I'd be more useful as an ordinary member.'
            D|I really appreciate you asking, but I'm not in a position to help this time.
            W|A colleague asks you to cover their weekend shift, but you have plans. Write a tactful refusal with a reason and an alternative.|Thanks for asking me, and I'm sorry you're in a difficult situation. Unfortunately, I can't cover this weekend because I'm visiting my parents, and it was arranged weeks ago. What I could do is swap with you next weekend, if that helps. I hope you understand.|39
            """),
        A2Situation("serious-apology", "Making a serious apology", "Apologise sincerely for something that hurt someone",
            listOf("I owe you an apology. | Opening", "I was wrong to… | Naming the mistake", "I can only imagine how that made you feel. | Showing empathy",
                "There's no excuse for it. | Not making excuses", "From now on, I'll… | Committing to change", "Is there anything I can do to make it right? | Offering repair"),
            """
                Sameer: Leena, I owe you an apology. I was wrong to make that joke about your accent at the party. I can only imagine how that made you feel in front of everyone.
                Leena: It was really humiliating.
                Sameer: I know. There's no excuse for it. I thought I was being funny, but I wasn't thinking about you.
                Leena: Thank you for saying that.
                Sameer: From now on, I'll think before I make jokes like that. Is there anything I can do to make it right?
                Leena: Maybe just tell the others you didn't mean it.
                Sameer: I'll do that tomorrow.
            """,
            "A sincere apology names the specific mistake, recognises its effect on the other person, avoids excuses ('I'm sorry, but…') and includes a commitment to change. Avoid 'I'm sorry if you were offended', which shifts blame.", """
            M|Which is the most sincere apology?|I'm sorry I criticised you in front of the team. It was unfair.|I'm sorry if you were offended.|I'm sorry, but you were annoying me.|Name the mistake; no excuses.
            M|What's wrong with 'I'm sorry if you felt hurt'?|It suggests the problem is their feelings, not your action.|It's too formal.|It's grammatically wrong.|It avoids responsibility.
            M|What should a good apology include?|Recognition of the impact and a commitment to change|A long explanation of your reasons|A request for the other person to apologise too|Impact and change.
            F|I really ___ you an apology for yesterday.|owe|'owe someone an apology'.
            F|I was wrong ___ shout at you.|to|'wrong to do something'.
            F|There's no ___ for what I said.|excuse|Not making excuses.
            X|I'm sorry for I forgot your birthday.|I'm sorry (that) I forgot your birthday.;I'm sorry for forgetting your birthday.|'sorry for + -ing' or 'sorry (that) + clause'.
            A|Is there anything I can do to make it right?
            T|Remove the excuse and make the apology sincere.|I'm sorry I was late, but the traffic was terrible and you know how it is.|I'm sorry I was late. I should have left earlier, and I know it wasted your time.;I'm really sorry I kept you waiting; I should have planned better.|Take responsibility instead of explaining it away.
            O|Put the apology in order.|Say that you owe them an apology.;Name exactly what you did wrong.;Acknowledge how it affected them.;Commit to change and offer to make it right.|Name, impact, change.
            Q|I appreciate the apology, I really do. But I'm going to need a bit of time. It's not something I can just forget straight away.|How does the person respond?|Accepts the apology but needs time|Rejects the apology completely|Forgets immediately|'I'm going to need a bit of time.'
            Q|That's completely fair. Take all the time you need. I just wanted you to know that I understand what I did.|How does the apologiser react?|Respects the need for time|Gets angry|Asks for immediate forgiveness|'Take all the time you need.'
            D|I was wrong to say that, and there's no excuse for it.
            W|Write a sincere apology to a friend whose important event you forgot. Name the mistake, recognise its effect and say what you'll do.|Meera, I owe you an apology. I completely forgot about your exhibition opening on Saturday, and I know how much it meant to you to have your friends there. There's no excuse; I should have put it in my calendar. I'd love to visit the exhibition this week and take you out for dinner to celebrate properly.|45
            """),
        A2Situation("confronting-colleague", "Addressing a problem with a colleague", "Raise a recurring issue directly but respectfully",
            listOf("Have you got a minute? There's something I'd like to talk about. | Opening", "I've noticed that… | Describing the behaviour",
                "When that happens, I feel… | Expressing impact", "I'm sure it's not intentional. | Assuming good intent", "Could we agree to…? | Proposing a solution",
                "I'm glad we could talk about this. | Closing positively"),
            """
                Asha: Have you got a minute? There's something I'd like to talk about.
                Manoj: Sure.
                Asha: I've noticed that in the last few meetings, you've presented ideas that we developed together as your own.
                Manoj: Really? I didn't think of it like that.
                Asha: I'm sure it's not intentional. But when that happens, I feel that my contribution isn't being recognised.
                Manoj: That's fair. I'm sorry. I didn't realise.
                Asha: Could we agree to mention who worked on each idea in future?
                Manoj: Absolutely.
                Asha: Thanks. I'm glad we could talk about this.
            """,
            "Address problems early and privately. Describe specific behaviour, explain its effect on you using 'I' statements, assume good intentions and suggest a practical solution.", """
            M|Where should you raise a problem with a colleague?|Privately, face to face|In front of the whole team|In an email to the manager first|Private conversations are more respectful.
            M|Which statement describes impact without blaming?|When the reports arrive late, I can't finish mine on time.|You're always ruining my work.|You're so selfish.|'I' statements describe impact.
            M|Why say 'I'm sure it's not intentional'?|It reduces defensiveness.|It shows you don't care.|It's just a habit.|Assuming good intent helps.
            F|There's something I'd ___ to talk about.|like|Polite opening.
            F|I'm sure it's not ___.|intentional;deliberate|Assuming good intent.
            F|Could we ___ to send updates every Friday?|agree|Proposing a solution.
            X|I noticed you are always coming late to meetings.|I've noticed that you've arrived late to several meetings recently.;I've noticed you've been late to a few meetings recently.|Avoid 'always'; be specific.
            A|When that happens, I feel my work isn't valued.
            T|Rewrite the accusation as an 'I' statement.|You never listen to me!|When I'm interrupted, I feel my ideas aren't being heard.;I feel unheard when I'm interrupted in meetings.|Focus on your experience.
            O|Put the conversation in order.|Ask for a private moment.;Describe the specific behaviour.;Explain how it affects you.;Agree a solution.|Ask, describe, impact, solve.
            Q|To be honest, I've been feeling the same about how you reply to clients without copying me in. Maybe we both need to communicate better.|How does the colleague respond?|Raises a similar issue about the speaker|Denies everything|Leaves the room|'I've been feeling the same about…'
            Q|That's a fair point, and I'm glad you said it. Let's both copy each other in from now on.|How does the speaker handle the counter-complaint?|Accepts it and suggests a shared solution|Becomes defensive|Ignores it|'That's a fair point… Let's both…'
            D|I'm sure it's not intentional, but it's affecting my work.
            W|A colleague often plays music loudly at their desk. Write what you would say to raise the issue respectfully and propose a solution.|Have you got a minute? There's something I'd like to mention. I've noticed that you often play music at your desk, and I'm sure you don't realise how far it carries. When it's on, I find it hard to concentrate on calls. Would you mind using headphones? I'd really appreciate it.|40
            """),
        A2Situation("setting-boundaries", "Setting boundaries", "Protect your time and energy politely but firmly",
            listOf("I need to be honest about my limits. | Opening", "I'm not able to… anymore. | Stating the boundary", "It's not personal; it's about… | Explaining",
                "What I can offer is… | Offering an alternative", "I'd appreciate it if you could respect that. | Asking for respect", "Thank you for understanding. | Closing"),
            """
                Mother: You'll come for lunch every Sunday, won't you? Your aunt is visiting again this week.
                Priya: Amma, I need to be honest about my limits. I'm not able to come every Sunday anymore.
                Mother: Why not? Don't you want to see us?
                Priya: It's not personal; it's about having one day to rest. I'm exhausted after the week.
                Mother: But your aunt will be disappointed.
                Priya: What I can offer is two Sundays a month, and I'll call you every Wednesday. I'd appreciate it if you could respect that.
                Mother: Well... all right. Two Sundays.
                Priya: Thank you for understanding, Amma.
            """,
            "Setting boundaries means stating clearly what you can and can't do, explaining briefly without over-apologising, and holding your position kindly. Offering an alternative shows the relationship still matters.", """
            M|Which sentence states a boundary clearly?|I'm not able to answer work calls after eight p.m.|Maybe I'll answer, maybe not.|I'm so sorry, I feel terrible, but perhaps...|Clear and calm.
            M|The other person pushes back. What should you do?|Repeat the boundary kindly and offer an alternative.|Give in immediately.|Shout at them.|Hold your position warmly.
            M|Why say 'It's not personal'?|To show the boundary isn't a rejection of the person|To end the conversation|To sound formal|It reassures the other person.
            F|I need to be honest about my ___.|limits|Opening a boundary conversation.
            F|It's not ___; it's about my health.|personal|Explaining the reason.
            F|I'd appreciate it if you could ___ that.|respect|Asking for respect.
            X|I can't anymore help you every weekend.|I can't help you every weekend anymore.|'Anymore' usually goes at the end.
            A|What I can offer is a call every Wednesday evening.
            T|Make the boundary clearer and less apologetic.|I'm really, really sorry, I know it's terrible, but maybe I sometimes can't lend you money?|I'm not able to lend money anymore, but I'm happy to help in other ways.;I've decided not to lend money to friends anymore, but I'd be glad to help you make a budget.|Clear, kind, firm.
            O|Put the conversation in order.|Say you need to be honest.;State the boundary clearly.;Explain briefly.;Offer an alternative and thank them.|Open, state, explain, offer.
            Q|I understand you're busy, but you used to help me every weekend. Now it feels like you don't care.|What is the other person feeling?|Hurt that things have changed|Happy about the boundary|Angry about money|'it feels like you don't care.'
            Q|I do care — that's why I want to be honest instead of saying yes and resenting it. I'll still help when I can; I just can't promise every weekend.|Why does the speaker want to be honest?|To avoid helping while feeling resentful|To end the relationship|To get help in return|'instead of saying yes and resenting it.'
            D|It's not personal; I just need some time to rest.
            W|Your manager often sends you messages late at night. Write what you would say to set a boundary politely.|Can I mention something? I've noticed that I often receive messages late in the evening. I want to do my best work, and I've found I need time to switch off. I'm not able to respond after nine p.m., but I'll reply first thing in the morning. If something is truly urgent, please call me. I hope that works for you.|45
            """),
        A2Situation("comforting-someone", "Comforting someone who is upset", "Listen and support without trying to fix everything",
            listOf("That sounds really hard. | Acknowledging", "Do you want to talk about it? | Inviting", "It's completely understandable to feel that way. | Validating",
                "Is there anything I can do? | Offering help", "Take as much time as you need. | Reassuring", "I'm here if you need me. | Ongoing support"),
            """
                Rohan: You look upset. Is everything okay?
                Kiran: Not really. I didn't get the job. I was so sure this time.
                Rohan: That sounds really hard. Do you want to talk about it?
                Kiran: I just feel like I'm never going to get anywhere. Everyone else seems to be moving forward.
                Rohan: It's completely understandable to feel that way after so much effort. You were one of only three people they interviewed, which says a lot.
                Kiran: I suppose so.
                Rohan: Is there anything I can do? Even if it's just going for a walk.
                Kiran: A walk would be nice, actually.
                Rohan: Let's go. And I'm here if you need me.
            """,
            "When someone is upset, they usually want to be heard before they want advice. Acknowledge their feelings, listen, avoid comparisons ('At least…', 'Others have it worse') and offer practical support.", """
            M|Your friend tells you their relationship has ended. What's the best first response?|I'm so sorry. That sounds really painful.|At least you weren't married.|Plenty more fish in the sea!|Acknowledge before advising.
            M|Why avoid saying 'At least…'?|It can make the person feel their pain is being dismissed.|It's grammatically incorrect.|It's too formal.|It minimises feelings.
            M|What's a helpful way to offer support?|Is there anything I can do, even something small?|Call me if you need me, maybe.|I'm sure you'll be fine.|Specific, open offers help.
            F|It's completely ___ to feel that way.|understandable;normal;natural|Validating.
            F|Take as much ___ as you need.|time|Reassuring.
            F|I'm ___ if you need me.|here|Ongoing support.
            X|Don't be sad, it's not a big deal.|I can see this is really upsetting for you.;I'm sorry, this must be really hard.|Don't dismiss feelings; acknowledge them.
            A|Do you want to talk about what happened?
            T|Make the response more supportive.|Stop worrying, everything will be fine.|That sounds really stressful. What's worrying you most?;I can see you're worried. Do you want to talk about it?|Validate and listen.
            O|Put the response in order.|Notice and ask if they're okay.;Acknowledge their feelings.;Listen and validate.;Offer practical support.|Notice, acknowledge, listen, help.
            Q|Thanks for not trying to fix everything. Everyone keeps giving me advice, but I just needed someone to listen.|What did the person appreciate?|Being listened to without advice|Detailed advice|A distraction|'I just needed someone to listen.'
            Q|If you ever feel it's more than just a bad week — if you can't sleep or stop worrying — talking to a counsellor can really help. There's no shame in it.|What does the friend gently suggest?|Seeing a counsellor if things get worse|Changing jobs|Ignoring the feelings|'talking to a counsellor can really help.'
            D|It's completely understandable to feel that way.
            W|A colleague tells you their father is seriously ill. Write a short, supportive response.|I'm so sorry to hear that. That must be incredibly worrying for you and your family. Please don't worry about work; take as much time as you need, and I'll help cover your projects. If there's anything else I can do, even something small, just let me know. I'm here if you want to talk.|40
            """),
        A2Situation("persuading-family", "Persuading your family", "Convince family members to accept a decision",
            listOf("I know this might come as a surprise. | Preparing them", "I've thought about this very carefully. | Showing seriousness", "Let me explain my reasons. | Giving reasons",
                "I understand your worries, and… | Addressing concerns", "What would make you feel more comfortable about it? | Inviting their needs", "I'd really value your support. | Asking for support"),
            """
                Aditya: Mum, Dad, I know this might come as a surprise, but I've decided to take a gap year before university.
                Father: A gap year? You'll lose a whole year!
                Aditya: I've thought about this very carefully. Let me explain my reasons. I'll work at a conservation project in Assam for six months, and then travel and save money for my fees.
                Mother: But what if you don't go back to studying?
                Aditya: I understand your worries, and I've already accepted my university place for next year. What would make you feel more comfortable about it?
                Father: Regular calls, and a clear plan.
                Aditya: I can do that. I'd really value your support.
            """,
            "To persuade family, show that your decision is well thought out, give concrete reasons and plans, take their worries seriously and ask what would reassure them. Respect makes persuasion easier.", """
            M|How can you show your decision is serious?|I've researched this for months and made a detailed plan.|I just feel like it.|Everyone's doing it.|Evidence of planning persuades.
            M|Your parents are worried. What should you ask?|What would make you feel more comfortable about it?|Why can't you just trust me?|Why are you always so negative?|Ask what reassures them.
            M|Which response addresses a concern directly?|I understand you're worried about money, so I've saved enough for six months.|Money doesn't matter.|Don't worry about it.|Respond to the specific worry.
            F|I know this might ___ as a surprise.|come|'come as a surprise'.
            F|I've thought about this very ___.|carefully|Showing seriousness.
            F|I'd really ___ your support.|value;appreciate|Asking for support.
            X|I decided to study the art instead the engineering.|I've decided to study art instead of engineering.|No article with subjects; 'instead of'.
            A|Let me explain my reasons before you decide.
            T|Make the statement more persuasive.|I want to move to Delhi.|I'd like to move to Delhi because the job offers excellent training and a much higher salary.;I've been offered a job in Delhi with great training opportunities, so I'd like to move there.|Add reasons.
            O|Put the conversation in order.|Prepare them for the news.;Share your decision.;Explain your reasons and plan.;Address their worries and ask for support.|Prepare, share, explain, reassure.
            Q|We're not against it. We just worry because we can't protect you when you're so far away.|What is the parents' real concern?|They want to protect their child.|They don't like the place.|They want to save money.|'we can't protect you when you're so far away.'
            Q|I'll share my location with you, and I'll call every Sunday without fail. And if anything goes wrong, I'll come home.|How does the speaker reassure them?|Sharing location, calling weekly and promising to come home if needed|Refusing to discuss it|Agreeing not to go|He offers concrete reassurances.
            D|I understand your worries, and I've thought about them carefully.
            W|You want to change from studying medicine to studying music. Write what you would say to your parents to explain your decision and address their worries.|I know this might come as a surprise, and I've thought about it very carefully. I've realised that I'm not happy studying medicine, and music is what I truly want to do. I understand you're worried about my future, so I've researched careers in music teaching and production. I'll also keep working part-time. I'd really value your support.|45
            """),
        A2Situation("sensitive-topic", "Talking about a sensitive topic", "Discuss a delicate issue respectfully",
            listOf("I'm not sure how to put this, but… | Introducing a delicate topic", "Please tell me if I'm overstepping. | Showing respect", "I've noticed that… and I'm a little concerned. | Expressing concern",
                "You don't have to talk about it if you'd rather not. | Giving choice", "I'm not judging you. | Reassuring", "Whatever's going on, I'm here for you. | Offering support"),
            """
                Ritu: Neel, have you got a moment? I'm not sure how to put this, but please tell me if I'm overstepping.
                Neel: Okay…
                Ritu: I've noticed that you've seemed very tired recently, and you've missed a few deadlines, which isn't like you. I'm a little concerned.
                Neel: It's been a tough few months at home.
                Ritu: You don't have to talk about it if you'd rather not. I'm not judging you.
                Neel: My father's been unwell, and I've been looking after him at night.
                Ritu: That's a lot to carry. Whatever's going on, I'm here for you. Would it help if we spoke to the manager about flexible hours?
            """,
            "When raising a sensitive topic, choose a private moment, show respect, describe what you've noticed without labels, give the person the choice to talk or not and focus on support.", """
            M|How should you introduce a sensitive topic?|I'm not sure how to put this, so please tell me if I'm overstepping.|I have to tell you something bad about you.|Everyone's talking about you.|Gentle and respectful.
            M|Which statement describes what you've noticed without labelling?|You've seemed quieter than usual recently.|You're obviously depressed.|You've become really lazy.|Describe, don't diagnose.
            M|Why say 'You don't have to talk about it'?|It respects their right to privacy.|It ends the conversation.|It shows you don't care.|Giving choice builds trust.
            F|Please tell me if I'm ___.|overstepping|'overstep' = go too far.
            F|I'm not ___ you; I'm just worried.|judging;criticising;criticizing|Reassuring.
            F|___ going on, I'm here for you.|Whatever's;Whatever is|Offering support.
            X|You look very bad these days.|You've seemed a bit tired recently.;You haven't seemed yourself recently.|Avoid harsh judgments.
            A|You don't have to talk about it if you'd rather not.
            T|Make the comment more sensitive.|Why are you always so stressed?|I've noticed you've seemed stressed lately. Is everything okay?;You've seemed a bit stressed recently. Do you want to talk?|Observation plus an open question.
            O|Put the conversation in order.|Choose a private moment.;Explain what you've noticed.;Give them the choice to talk.;Offer support.|Private, observe, choose, support.
            Q|I appreciate you asking, really. I'm just not ready to talk about it yet. But it means a lot that you noticed.|How does the person respond?|Thankful but not ready to talk yet|Angry at being asked|Tells everything immediately|'I'm just not ready to talk about it yet.'
            Q|That's completely fine. No pressure at all. I'll check in again next week, and if you ever want to grab a coffee, I'm around.|How does the speaker respect their wishes?|Accepts it and offers to check in later|Insists they talk now|Tells the manager|'No pressure at all. I'll check in again next week'.
            D|I'm not sure how to put this, but I'm a little concerned.
            W|A friend has been drinking much more than usual recently. Write what you would say to raise your concern sensitively.|I'm not sure how to put this, so please tell me if I'm overstepping. I've noticed you've been drinking quite a lot more recently, and it's not like you. I'm not judging you at all; I'm just a bit worried. You don't have to talk about it if you'd rather not, but whatever's going on, I'm here for you.|45
            """),
        A2Situation("reconnecting", "Reconnecting with an old friend", "Get back in touch after years apart",
            listOf("It's been far too long! | Opening warmly", "I've been meaning to get in touch for ages. | Explaining the gap", "What have you been up to? | Asking for news",
                "So much has changed since… | Sharing your news", "I've really missed our conversations. | Expressing feeling", "We should definitely meet up properly. | Planning"),
            """
                Mira: Shreya? It's been far too long! How are you?
                Shreya: Mira! I can't believe it. It must be ten years.
                Mira: I've been meaning to get in touch for ages. I saw your photos from Japan. What have you been up to?
                Shreya: I've been teaching there for six years. I just moved back last month.
                Mira: That's amazing! So much has changed since college. I've got two kids now!
                Shreya: No way! I've really missed our conversations.
                Mira: Me too. We should definitely meet up properly. Are you free next Saturday?
            """,
            "When reconnecting, acknowledge the time apart without guilt, show real interest in the other person's life, share some news of your own and suggest a concrete plan to meet.", """
            M|How should you explain why you haven't been in touch?|I've been meaning to get in touch for ages; life just got busy.|You never called me either.|Sorry, I forgot you existed.|Light and honest.
            M|What's the best way to make a plan definite?|Are you free next Saturday for lunch?|We should meet sometime.|Maybe one day.|Concrete plans happen.
            M|Which question shows genuine interest?|What's been the biggest change in your life since we last met?|Are you rich now?|Do you still look the same?|Open, interested questions.
            F|I've been ___ to call you for ages.|meaning|'mean to do' = intend.
            F|What have you been ___ to?|up|'What have you been up to?'.
            F|So much has changed ___ we last met.|since|'since' + past event.
            X|I didn't see you since ten years.|I haven't seen you for ten years.|Present perfect with 'for'.
            A|We should definitely meet up properly soon.
            T|Make the suggestion more definite.|Let's meet sometime.|Are you free for lunch next Saturday?;How about lunch this Saturday at that café near the station?|Specific time and place.
            O|Put the message in order.|Greet them warmly.;Explain you've been meaning to get in touch.;Ask about their life and share your news.;Suggest a specific time to meet.|Greet, explain, share, plan.
            Q|Honestly, I was a bit hurt when you stopped replying after college. But I'm really glad you've got in touch now.|How does the friend feel?|Was hurt before but is glad now|Still very angry|Doesn't remember her|'I was a bit hurt… But I'm really glad'.
            Q|I'm sorry about that. It was a hard time for me, and I withdrew from everyone. I should have explained.|Why did the speaker stop replying?|She was going through a difficult time.|She moved abroad.|She lost her phone.|'It was a hard time for me, and I withdrew from everyone.'
            D|I've been meaning to get in touch with you for ages.
            W|Write a message to an old friend you haven't spoken to for several years. Acknowledge the gap, share some news, ask about them and suggest meeting.|Hi Arjun, it's been far too long! I saw your post about the new job and wanted to say congratulations. I've been meaning to get in touch for ages. I moved to Pune last year and started my own design studio. What have you been up to? We should definitely meet up properly. Are you free one evening next week?|45
            """),
    )
}
