package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a2.A2Situation

/** B2 real-life situations 21–30: professional services, rights and formal processes. */
internal object B2Situations3 {
    val all = listOf(
        A2Situation("lawyer-consultation", "Consulting a lawyer", "Explain your situation clearly and understand your options",
            listOf("I'd like some advice about… | Stating the purpose", "The background is that… | Giving context", "What are my options at this stage? | Asking about choices",
                "What would that involve in terms of cost and time? | Asking about practicalities", "Realistically, what are my chances? | Asking for an honest view",
                "Just so I'm clear, you're saying… | Checking understanding"),
            """
                Nikhil: I'd like some advice about a property I bought. The background is that the builder promised to finish the flat by June, and it's now eighteen months late.
                Lawyer: Do you have the agreement with the completion date?
                Nikhil: Yes, here it is. What are my options at this stage?
                Lawyer: You could negotiate compensation directly, file a complaint with the housing authority or go to the consumer court.
                Nikhil: What would that involve in terms of cost and time?
                Lawyer: The housing authority is cheaper and usually faster — perhaps six months.
                Nikhil: Realistically, what are my chances?
                Lawyer: Quite good, given the written date.
                Nikhil: Just so I'm clear, you're saying I should start with the housing authority?
            """,
            "When consulting a professional, organise the facts before the meeting, bring documents, ask about options, costs and time, and check you've understood. Ask for an honest assessment, not just reassurance.", """
            M|How should you begin a consultation?|I'd like some advice about a delayed property purchase.|I have a problem, help me.|Everything is terrible.|State the purpose clearly.
            M|Which question asks for an honest assessment?|Realistically, what are my chances of success?|Will I definitely win?|Is my case good, yes?|'Realistically' invites honesty.
            M|How can you check you've understood advice?|Just so I'm clear, you're saying I should write to them first?|Okay.|I understand everything.|Paraphrase to confirm.
            F|The ___ is that I signed the contract in 2022.|background|'The background is that…'.
            F|What would that involve in ___ of cost?|terms|'in terms of' = regarding.
            F|What are my ___ at this stage?|options|Asking about choices.
            X|The builder has promised me to finish in June.|The builder promised to finish it in June.;The builder promised me that he would finish in June.|'promise to do' or 'promise someone that…'.
            A|Do I need to send them a formal letter first?
            T|Make the description of the problem clearer and more factual.|The builder is terrible and cheated me.|The builder agreed to finish the flat by June 2023, but it still isn't complete.;The agreement says the flat would be ready by June 2023, and it is now eighteen months late.|Facts are more useful than feelings to a lawyer.
            O|Put the consultation in order.|Explain the purpose and background.;Show the relevant documents.;Ask about options, costs and timing.;Confirm the recommended next step.|Context, evidence, options, action.
            Q|Before going to court, I'd suggest a formal letter giving them thirty days to respond. Many builders settle at that stage because court is expensive for them too.|What does the lawyer suggest first?|Sending a formal letter with a deadline|Going straight to court|Doing nothing|'a formal letter giving them thirty days to respond.'
            Q|Please don't sign anything they send you without showing it to me first. Sometimes they offer a small payment in exchange for giving up your right to claim more.|Why should the client show documents to the lawyer first?|He might give up rights by signing.|The documents might be fake.|The lawyer wants extra fees.|'in exchange for giving up your right to claim more.'
            D|Just so I'm clear, you're saying I should write to them first?
            W|Write a short message to a lawyer explaining a problem and asking for an appointment. Include the main facts and what you want to know.|Dear Ms Rao, I'd like some advice about a problem with my former employer. They have not paid my final month's salary, which was due on 30 April, despite several emails. I would like to know what my options are and what the process would involve. Could I book an appointment next week? Kind regards, Amit Shah|45
            """),
        A2Situation("financial-planning", "Seeing a financial adviser", "Discuss savings, risk and long-term goals",
            listOf("I'd like to start planning for… | Explaining the goal", "My priority is… rather than… | Stating priorities", "How much risk would that involve? | Asking about risk",
                "What happens if I need the money sooner? | Asking about flexibility", "Are there any fees I should be aware of? | Asking about costs", "Could you put that in writing? | Requesting documentation"),
            """
                Adviser: What would you like to achieve?
                Lakshmi: I'd like to start planning for my daughter's education. She's six now.
                Adviser: So, a twelve-year horizon. What's your attitude to risk?
                Lakshmi: My priority is steady growth rather than high returns.
                Adviser: Then a balanced fund might suit you — partly shares, partly bonds.
                Lakshmi: How much risk would that involve?
                Adviser: The value can fall in some years, but over twelve years it's historically grown.
                Lakshmi: What happens if I need the money sooner? And are there any fees I should be aware of?
                Adviser: You can withdraw any time, but there's a one per cent annual fee. I'll put everything in writing for you.
            """,
            "Before agreeing to any financial product, make sure you understand the risk, the costs, how easily you can access your money and how long you need to invest. Always ask for the details in writing.", """
            M|Which question checks the costs?|Are there any fees or charges I should know about?|Will I get rich?|Is this the best fund in the world?|Ask about fees explicitly.
            M|How can you state your attitude to risk?|I'd prefer steady growth, even if the returns are lower.|I want maximum money now.|Risk doesn't matter.|Describe your priority.
            M|Why ask what happens if you need the money early?|To understand any penalties or restrictions|To sound clever|Because the adviser expects it|Flexibility matters.
            F|My priority is security ___ than high returns.|rather|'rather than' = instead of.
            F|How much ___ would that involve?|risk|Asking about risk.
            F|Could you put that in ___?|writing|Ask for documentation.
            X|I want to invest my money for the long-term.|I want to invest my money for the long term.;I want to invest my money long-term.|'For the long term' (noun) has no hyphen.
            A|What happens if I need to withdraw the money early?
            T|Make the question more precise.|Is it safe?|How likely is it that I could lose some of my original investment?;What's the risk of losing money in a bad year?|Precise questions get precise answers.
            O|Put the conversation in order.|Explain your goal and time frame.;Discuss your attitude to risk.;Ask about costs and flexibility.;Ask for written details before deciding.|Goal, risk, practicalities, paperwork.
            Q|I'd be wary of any product that promises guaranteed high returns. If it sounds too good to be true, it usually is.|What is the adviser warning about?|Products promising guaranteed high returns|All investments|Bank accounts|'If it sounds too good to be true, it usually is.'
            Q|Before investing anything, make sure you have an emergency fund — about six months of expenses in a savings account you can access immediately.|What should you have before investing?|An emergency fund of about six months' expenses|A large loan|A second house|'an emergency fund — about six months of expenses'.
            D|My priority is steady growth rather than quick profits.
            W|Write a message to a financial adviser explaining your savings goal, your time frame and your attitude to risk, and asking two questions.|Dear Mr Kapoor, I'd like to start saving for a deposit on a flat. I hope to buy in about five years. My priority is protecting what I save rather than taking big risks. Could you tell me which options would suit me? Also, are there any fees or penalties if I need to withdraw money early?|45
            """),
        A2Situation("consumer-rights", "Standing up for your consumer rights", "Insist politely on a refund you're entitled to",
            listOf("I'd like a full refund, please. | Stating what you want", "Under consumer law, I'm entitled to… | Referring to your rights",
                "I understand that's your policy, but… | Challenging a policy politely", "The item was faulty when it was delivered. | Stating facts",
                "Could I speak to someone who can authorise that? | Escalating", "I'd prefer not to take this further, but I will if necessary. | Firm warning"),
            """
                Customer: I bought this blender last week, and it stopped working after two days. I'd like a full refund, please.
                Assistant: I'm sorry, but our policy is to repair faulty items, not refund them.
                Customer: I understand that's your policy, but the item was faulty when it was delivered. Under consumer law, I'm entitled to a refund for a faulty product.
                Assistant: I can only offer a repair.
                Customer: Could I speak to someone who can authorise a refund?
                Manager: Let me look. Yes, you're right — it's within the return period. We'll refund you.
                Customer: Thank you. I appreciate it.
            """,
            "Know your rights before you complain. Stay calm, state the facts and what you want, and refer to the law rather than becoming emotional. If the person can't help, politely ask for someone who can.", """
            M|The shop says 'no refunds'. What's an effective response?|I understand, but the product was faulty, so I'm entitled to a refund.|That's illegal and you're a thief!|Okay, never mind.|Refer to your rights calmly.
            M|The assistant can't help. What should you say?|Could I speak to someone who can authorise a refund?|You're useless.|I'll just wait here forever.|Escalate politely.
            M|Which sentence is factual rather than emotional?|The blender stopped working after two days.|This is the worst blender ever made.|You sell rubbish.|Facts persuade.
            F|Under consumer law, I'm ___ to a full refund.|entitled|'entitled to' = have a right to.
            F|Could I speak to someone who can ___ a refund?|authorise;authorize;approve|'authorise' = officially allow.
            F|I'd prefer not to take this ___, but I will if necessary.|further|'take something further' = escalate.
            X|I want that you give me my money back.|I want you to give me my money back.;I'd like my money back, please.|'want someone to do'.
            A|The product was faulty when it was delivered.
            T|Make the complaint firmer but still polite.|Please, maybe, if possible, could I perhaps get some money back?|I'd like a full refund, please, as the item was faulty.;As the product was faulty, I'm requesting a full refund.|Be clear about what you want.
            O|Put the complaint in order.|Explain what happened with the product.;State clearly what you want.;Refer to your rights if refused.;Ask to escalate if necessary.|Facts, request, rights, escalate.
            Q|I'm afraid the receipt is required for a refund. Without it, the best we can do is store credit.|What can the customer get without a receipt?|Store credit|A full refund|Nothing at all|'the best we can do is store credit.'
            Q|I paid by card, so the transaction will be on my statement. Would that be acceptable as proof of purchase?|What does the customer suggest instead of a receipt?|Using her card statement as proof|Returning tomorrow|Paying again|'Would that be acceptable as proof of purchase?'
            D|I understand that's your policy, but I'm entitled to a refund.
            W|Write an email to an online shop requesting a refund for a faulty item. State the facts, what you want and that you know your rights.|Dear Customer Service, I ordered a pair of headphones (order number 48213) on 3 March. When they arrived, the left side did not work. As the item was faulty on delivery, I am entitled to a full refund under consumer law. Please let me know how to return the item and when I can expect the refund. Kind regards, Neha Joshi|50
            """),
        A2Situation("contractor-dispute", "Disputing a contractor's work", "Raise problems with building work and agree a solution",
            listOf("I'm not happy with the quality of the work. | Raising the issue", "This isn't what we agreed. | Referring to the agreement",
                "Could you explain why…? | Asking for reasons", "I'd expect this to be put right at no extra cost. | Stating expectations",
                "I'm going to hold back the final payment until… | Using leverage", "Can we agree a date for the repairs? | Fixing a deadline"),
            """
                Owner: I'm not happy with the quality of the work in the bathroom. Several tiles are cracked, and the floor isn't level.
                Contractor: The tiles were cheap. That's why they cracked.
                Owner: This isn't what we agreed. The quote says 'premium tiles'. Could you explain why different ones were used?
                Contractor: The supplier ran out.
                Owner: I wasn't told. I'd expect this to be put right at no extra cost, and I'm going to hold back the final payment until it's done.
                Contractor: Fine. I'll replace them.
                Owner: Can we agree a date for the repairs?
                Contractor: Next Tuesday.
            """,
            "In disputes about work, refer to the written agreement, describe the problems precisely, state what you expect and set a deadline. Holding back final payment is a strong but fair form of leverage.", """
            M|What gives you the strongest position in a dispute?|The written quote or contract|Your feelings about the work|What your neighbour says|Written agreements matter.
            M|The contractor blames the materials. What should you say?|The quote specified premium tiles. Why were different ones used?|Oh, okay then.|You're a liar.|Refer to the agreement.
            M|How can you encourage the contractor to fix the problems?|By holding back the final payment until it's done|By paying everything now|By leaving a bad review first|Payment is leverage.
            F|This isn't what we ___.|agreed|Referring to the agreement.
            F|I'd expect this to be put ___ at no extra cost.|right|'put right' = fix.
            F|I'm going to hold ___ the final payment.|back|'hold back' = not pay yet.
            X|The tiles are not same as in the quote.|The tiles are not the same as in the quote.|'the same as'.
            A|Can we agree a firm date for the repairs?
            T|Make the complaint more precise.|The bathroom is bad.|Three tiles are cracked, and the floor slopes towards the door.;Several tiles are cracked, and the floor isn't level.|Specific problems are harder to deny.
            O|Put the conversation in order.|Describe the specific problems.;Refer to what was agreed.;State what you expect.;Agree a deadline.|Problems, agreement, expectation, deadline.
            Q|Look, the floor was already uneven when I started. If you want it perfectly level, that's a separate job, and it'll cost extra.|What does the contractor claim?|The floor was uneven before he started.|He never worked on the floor.|The owner damaged it.|'the floor was already uneven when I started.'
            Q|That may be true, but levelling the floor was included in the quote. Here — item four. So it's part of the original job.|How does the owner respond?|By pointing to the quote|By agreeing to pay extra|By cancelling everything|'levelling the floor was included in the quote… item four.'
            D|I'd expect this to be put right at no extra cost.
            W|Write a message to a contractor about problems with work they did. Describe the problems, refer to the agreement and set a deadline.|Dear Mr Reddy, I'm writing about the kitchen work completed last week. Two cupboard doors don't close properly, and the paint on the back wall is patchy. The agreement included 'a smooth, even finish'. I'd expect these problems to be put right at no extra cost by 20 May. I will make the final payment once the work is complete.|50
            """),
        A2Situation("loan-negotiation", "Negotiating a loan", "Compare terms and ask for better conditions",
            listOf("What interest rate could you offer? | Asking about the rate", "Is that a fixed or a variable rate? | Clarifying terms",
                "Another bank has offered me… | Using a competing offer", "Are there any penalties for early repayment? | Checking conditions",
                "What would the monthly repayments be? | Asking about cost", "I'd like to think it over. | Not deciding immediately"),
            """
                Customer: I'm looking for a car loan of five lakh over four years. What interest rate could you offer?
                Bank officer: Our current rate is ten point five per cent.
                Customer: Is that a fixed or a variable rate?
                Bank officer: Fixed for the whole term.
                Customer: Another bank has offered me nine point five. Is there any room for movement?
                Bank officer: As you're an existing customer, I could offer nine point seven five.
                Customer: What would the monthly repayments be, and are there any penalties for early repayment?
                Bank officer: About twelve thousand six hundred a month, and no penalties after the first year.
                Customer: Thank you. I'd like to think it over.
            """,
            "Before taking a loan, compare offers, understand whether the rate is fixed or variable, check fees and early repayment rules and calculate the total cost. Mentioning a better offer elsewhere often improves the terms.", """
            M|How can you get a better rate?|Mention a better offer from another bank.|Agree to the first rate immediately.|Ask for the highest rate.|Competition improves offers.
            M|Why ask about early repayment?|To check whether you'd pay a penalty for repaying sooner|To borrow more money|To change banks immediately|Early repayment may cost extra.
            M|What's the best way to avoid a rushed decision?|I'd like some time to think it over.|I'll sign now.|Just give me the money.|Take time to compare.
            F|Is that a fixed or a ___ rate?|variable|Fixed vs variable.
            F|Are there any ___ for early repayment?|penalties;charges;fees|Penalties for paying early.
            F|What would the monthly ___ be?|repayments;payments;instalments|Monthly cost.
            X|How much interest I will pay in total?|How much interest will I pay in total?|Question word order: auxiliary before subject.
            A|Is there any room for movement on the interest rate?
            T|Make the request more persuasive.|Give me a lower rate.|I've been a customer here for ten years; is there any flexibility on the rate?;Another bank has offered me a lower rate. Could you match it?|Give a reason or use a competing offer.
            O|Put the loan conversation in order.|Explain how much you need and for how long.;Ask about the rate and type.;Compare with other offers and negotiate.;Check repayments and conditions before deciding.|Need, terms, negotiate, check.
            Q|The rate looks low, but there's a processing fee of two per cent of the loan. That's ten thousand rupees, so the real cost is higher than it seems.|What makes the loan more expensive than it looks?|A processing fee|A high interest rate|Monthly insurance|'there's a processing fee of two per cent'.
            Q|With a variable rate, your payments could go up if interest rates rise. A fixed rate costs a little more at the start, but you know exactly what you'll pay.|What is the benefit of a fixed rate?|Predictable payments|It's always cheaper|It has no fees|'you know exactly what you'll pay.'
            D|Another bank has offered me a slightly lower rate.
            W|Write a message to a bank asking about a loan. Include the amount, the period, and at least three questions about the terms.|Dear Sir or Madam, I'm interested in a personal loan of three lakh rupees over three years to pay for a course. Could you tell me what interest rate you could offer and whether it would be fixed or variable? Are there any processing fees? Finally, would there be any penalty if I repaid the loan early?|45
            """),
        A2Situation("public-hearing", "Speaking at a public meeting", "Give your view on a local plan in a short, clear statement",
            listOf("My name is… and I've lived in… for… | Introducing yourself", "I'd like to raise a concern about… | Stating your topic",
                "My main concern is that… | Giving the key point", "For example, … | Giving evidence", "I'd urge the council to… | Making a request",
                "Thank you for the opportunity to speak. | Closing"),
            """
                Chair: Next speaker, please. You have two minutes.
                Resident: Thank you. My name is Prakash Rao, and I've lived on Lake Road for twenty years. I'd like to raise a concern about the proposed car park.
                Resident: My main concern is that it would destroy the only green space in our area. For example, more than two hundred children use the park every weekend.
                Resident: I'm not against more parking, but there's an empty site near the market that could be used instead.
                Resident: I'd urge the council to consider that alternative before making a final decision. Thank you for the opportunity to speak.
            """,
            "At public meetings, time is short. Introduce yourself, state your main point early, support it with one or two concrete facts, suggest an alternative if possible and end with a clear request.", """
            M|You have two minutes to speak. How should you start?|Introduce yourself and state your concern clearly.|Tell your life story.|Shout to get attention.|Be brief and clear.
            M|Which statement is most persuasive?|More than two hundred children use the park every weekend.|Everyone loves the park.|The park is nice.|Specific evidence persuades.
            M|Why suggest an alternative?|It shows you're constructive, not just against the plan.|It makes the speech longer.|It confuses the council.|Alternatives make objections stronger.
            F|I'd like to ___ a concern about the new road.|raise|'raise a concern'.
            F|I'd ___ the council to reconsider.|urge|'urge someone to do something' = strongly ask.
            F|Thank you for the ___ to speak.|opportunity;chance|Polite closing.
            X|I am living here since twenty years.|I have lived here for twenty years.;I've been living here for twenty years.|Present perfect with 'for'.
            A|My main concern is the impact on local traffic.
            T|Make the statement more constructive.|The plan is stupid and nobody wants it.|I have serious concerns about the plan, and I'd ask the council to consider an alternative site.;Many residents are worried about this plan; could the council consider the empty site near the market?|Constructive language is more effective.
            O|Put the statement in order.|Introduce yourself and your connection to the area.;State your main concern.;Give evidence and an alternative.;Make a clear request and thank them.|Who, what, why, request.
            Q|I'm a shop owner, and I actually support the car park. Customers tell me every day that they can't find parking, and three shops have closed this year.|Why does this speaker support the plan?|Lack of parking is hurting local shops.|She wants less green space.|She works for the council.|'they can't find parking, and three shops have closed'.
            Q|Thank you. The council will consider all comments and publish a revised plan within eight weeks. Residents will have a further month to respond.|What will happen next?|A revised plan will be published and residents can respond again.|The car park will be built tomorrow.|The plan has been cancelled.|'publish a revised plan within eight weeks'.
            D|I'd urge the council to consider an alternative site.
            W|Write a short statement (about 60 words) for a public meeting about a plan to close your local library. Introduce yourself, give your main concern with evidence and make a request.|My name is Sunita Das, and I've used this library for fifteen years. My main concern is that many students and elderly people depend on it. Over three hundred people visit every week, and many have no internet at home. I'd urge the council to keep it open, perhaps with shorter hours. Thank you.|45
            """),
        A2Situation("ombudsman-case", "Taking a complaint to an independent body", "Explain why a company's response wasn't acceptable",
            listOf("I'm writing to refer a complaint about… | Opening", "I first raised the issue on… | Giving the history", "Their final response was… | Reporting the company's answer",
                "I don't consider this a fair outcome because… | Explaining disagreement", "I'd like the company to… | Stating the remedy", "I've attached copies of… | Referring to evidence"),
            """
                Officer: How can we help you?
                Mrs Iyer: I'd like to refer a complaint about my mobile company. I first raised the issue in March, when I was charged for international calls I never made.
                Officer: What was their response?
                Mrs Iyer: Their final response was that the calls were made from my phone, so I have to pay. But I was in hospital that week, and my phone was switched off.
                Officer: Do you have evidence?
                Mrs Iyer: Yes. I've brought copies of my hospital discharge letter and all my emails with the company.
                Officer: What outcome are you looking for?
                Mrs Iyer: I'd like the charges removed and an apology.
            """,
            "When you escalate a complaint, present a clear timeline, explain why the company's final answer is unfair, provide evidence and say exactly what outcome you want.", """
            M|What should you include when escalating a complaint?|A clear timeline, evidence and the outcome you want|Only how angry you are|Nothing; they will investigate|Organised information helps your case.
            M|How should you describe the company's response?|Their final response was that I must pay the charges.|They were horrible to me.|They didn't care at all.|Report facts neutrally.
            M|What's the best way to state the outcome you want?|I'd like the charges removed and a written apology.|I want justice.|Punish them.|Specific remedies are clearer.
            F|I first ___ the issue in March.|raised;reported|'raise an issue'.
            F|I don't ___ this a fair outcome.|consider|'consider something fair'.
            F|I've ___ copies of the relevant emails.|attached;enclosed|Referring to evidence.
            X|I have complained them many times.|I have complained to them many times.|'complain to someone'.
            A|Their final response did not address my main concern.
            T|Make the statement more formal and precise.|They charged me loads of money for no reason.|I was charged eight thousand rupees for calls I did not make.;They charged me for international calls that I did not make.|Formal and specific.
            O|Put the complaint letter in order.|State what the complaint is about.;Give the history and the company's response.;Explain why you disagree, with evidence.;State the outcome you want.|What, history, why, remedy.
            Q|We can only investigate if you've given the company eight weeks to resolve it, or if they've sent you a final response. Have they?|When can the body investigate?|After eight weeks or a final response from the company|Immediately, in all cases|Only if a lawyer is involved|'eight weeks… or if they've sent you a final response.'
            Q|Our service is free, and the company must accept our decision. You don't have to, though; if you're not satisfied, you can still go to court.|What is true about the decision?|It binds the company but not the customer.|It binds both sides.|It costs money.|'the company must accept our decision. You don't have to'.
            D|I don't consider this a fair outcome for the following reasons.
            W|Write a short letter to an independent complaints service about a company that refused to refund you. Include the history, why it's unfair and what you want.|Dear Sir or Madam, I'm writing to refer a complaint about City Travel. I cancelled a trip on 2 June, more than thirty days before departure, which their policy says entitles me to a full refund. Their final response on 10 August refused any refund. I don't consider this fair, as it contradicts their own terms. I'd like the full amount of 25,000 rupees refunded. Copies of my booking and emails are attached.|55
            """),
        A2Situation("tax-query", "Calling about a tax query", "Understand a confusing notice and what to do next",
            listOf("I've received a notice that I don't fully understand. | Explaining the call", "Could you explain what this figure refers to? | Asking about details",
                "Does that mean I owe…? | Checking meaning", "What's the deadline for…? | Asking about time limits", "What documents would I need to provide? | Asking about evidence",
                "Could I have a reference number for this call? | Keeping a record"),
            """
                Caller: Hello, I've received a tax notice that I don't fully understand.
                Officer: Could I have your reference number? … Thank you. What's the problem?
                Caller: It says I underpaid by fourteen thousand rupees. Could you explain what this figure refers to?
                Officer: Your employer reported interest income that wasn't included in your return.
                Caller: Does that mean I owe the whole amount?
                Officer: Not necessarily. If the interest was already taxed at source, you may owe much less.
                Caller: What documents would I need to provide, and what's the deadline for responding?
                Officer: Your bank interest certificate, within thirty days.
                Caller: Could I have a reference number for this call?
            """,
            "Official notices can be confusing. Ask what each figure means, check whether you really owe the amount, find out the deadline and what evidence you need, and always record a reference number.", """
            M|You don't understand a figure on a notice. What should you ask?|Could you explain what this amount refers to?|Why are you stealing my money?|What is all this?|Ask about the specific figure.
            M|Why ask for a reference number?|To have a record of the call for later|It's polite|To speak to the same person|Records protect you.
            M|What else is important to find out?|The deadline for responding|The officer's name and age|The weather|Deadlines matter.
            F|I've received a notice that I don't fully ___.|understand|Explaining the problem.
            F|Does that ___ I owe the whole amount?|mean|Checking meaning.
            F|What's the ___ for responding?|deadline|Time limit.
            X|Could you explain me this letter?|Could you explain this letter to me?|'explain something to someone'.
            A|What documents would I need to send you?
            T|Make the question more precise.|What's this?|Could you explain what the figure of fourteen thousand rupees refers to?;What does the amount in section three refer to?|Refer to the specific detail.
            O|Put the call in order.|Explain you've received a notice.;Ask about the specific figure.;Check what you need to do and by when.;Ask for a reference number.|Problem, detail, action, record.
            Q|If you disagree with the assessment, you can submit an objection online. Include your reasons and any supporting documents, and we'll review it within sixty days.|How can the caller challenge the assessment?|Submit an online objection with documents|Call again next year|Refuse to pay|'you can submit an objection online.'
            Q|Please don't ignore the notice, even if you think it's wrong. If you don't respond within thirty days, a penalty may be added.|What happens if the caller ignores the notice?|A penalty may be added.|Nothing happens.|The notice is cancelled.|'a penalty may be added.'
            D|Could you explain what this figure refers to?
            W|Write an email to a tax office asking about a notice you received. Explain what you don't understand and ask what you need to do.|Dear Sir or Madam, I received a notice dated 5 July (reference 77341) stating that I owe 14,000 rupees. I don't fully understand how this amount was calculated, as I believe my bank interest was already taxed. Could you explain the figure and tell me which documents I should provide? I'd also like to confirm the deadline for responding.|45
            """),
        A2Situation("billing-error-formal", "Correcting a repeated billing error", "Get a company to fix a mistake permanently",
            listOf("This is the third month this has happened. | Showing it's repeated", "I was assured last time that it had been fixed. | Referring to past promises",
                "I'd like to understand why it keeps happening. | Asking for the cause", "What will you do to make sure it doesn't happen again? | Asking for prevention",
                "I'd also expect some recognition of the inconvenience. | Asking for compensation", "Could you confirm that by email? | Requesting confirmation"),
            """
                Customer: I'm calling about my electricity bill. This is the third month I've been charged for a meter reading that's clearly wrong.
                Agent: I'm sorry about that. I can correct this month's bill.
                Customer: I was assured last time that it had been fixed. I'd like to understand why it keeps happening.
                Agent: It looks as if your old meter number is still on the system.
                Customer: What will you do to make sure it doesn't happen again?
                Agent: I'll update the meter number and flag your account for a manual check next month.
                Customer: Thank you. I'd also expect some recognition of the inconvenience. And could you confirm all of that by email?
                Agent: I'll add a credit of five hundred rupees and send you an email today.
            """,
            "When a problem keeps returning, don't accept a one-time fix. Point out that it's repeated, ask for the root cause and a permanent solution, and get written confirmation.", """
            M|The agent offers to fix this month's bill only. What should you ask?|What will you do to make sure it doesn't happen again?|Thanks, that's fine.|Why are you so incompetent?|Ask for a permanent solution.
            M|Which sentence shows the problem has happened before?|This is the third month in a row this has happened.|There's a problem.|My bill is wrong.|Emphasise repetition.
            M|Why ask for email confirmation?|So you have written proof of what was agreed|To get more emails|To be polite|Written proof matters.
            F|I was ___ last time that it had been fixed.|assured;told|'assure someone that…'.
            F|I'd like to understand why it ___ happening.|keeps|'keep + -ing' = continue.
            F|I'd expect some ___ of the inconvenience.|recognition;acknowledgement|Asking for compensation politely.
            X|This happens since three months.|This has been happening for three months.|Present perfect continuous with 'for'.
            A|Could you confirm the changes by email, please?
            T|Make the request firmer.|Maybe you could check it sometime?|Please check my account and correct the meter number today.;Could you correct the meter number today and confirm it by email?|Be clear about what and when.
            O|Put the call in order.|Explain the problem and that it's repeated.;Ask for the cause.;Ask for a permanent solution and compensation.;Request written confirmation.|Problem, cause, solution, confirm.
            Q|I can see three previous calls on your account about the same issue. That really shouldn't have happened. I'm going to pass this to our technical team to fix permanently.|What does the agent do?|Passes the issue to the technical team for a permanent fix|Ignores the previous calls|Closes the account|'pass this to our technical team to fix permanently.'
            Q|If you're charged incorrectly again, call this direct number and quote case number four five one two. You won't need to explain everything again.|Why is the case number useful?|The customer won't have to explain everything again.|It gives a discount.|It cancels the account.|'You won't need to explain everything again.'
            D|I was assured last time that the problem had been fixed.
            W|Write an email to a company about a billing error that has happened several times. Ask for the cause, a permanent fix and compensation.|Dear Customer Service, I'm writing because my internet bill has included a charge for a service I cancelled in January for the third month in a row. Each time I called, I was assured the problem was fixed. Please explain why this keeps happening and confirm that the charge has been permanently removed. Given the inconvenience, I would also expect a credit on my account.|50
            """),
        A2Situation("notice-to-landlord", "Giving notice to a landlord", "End a tenancy professionally and protect your deposit",
            listOf("I'm writing to give formal notice that… | Stating the purpose", "In line with the tenancy agreement, … | Referring to the contract",
                "My last day in the property will be… | Giving the date", "Could we arrange a time for the final inspection? | Arranging inspection",
                "I'd be grateful if the deposit could be returned to… | Requesting the deposit", "Thank you for being a helpful landlord. | Ending positively"),
            """
                Tenant: Hello, Mr Joseph. I'm calling to let you know that I'll be sending formal notice today. I'm moving to Bengaluru for work.
                Landlord: Oh, I'm sorry to lose you. When would you be leaving?
                Tenant: In line with the agreement, I'm giving two months' notice, so my last day will be the thirtieth of September.
                Landlord: That's fine.
                Tenant: Could we arrange a time for the final inspection? I'd like to be there.
                Landlord: How about the twenty-ninth?
                Tenant: Perfect. I'd be grateful if the deposit could be returned to the same bank account. Thank you for being such a helpful landlord.
            """,
            "When ending a tenancy, check the notice period in your agreement, give notice in writing, arrange to be present at the final inspection and confirm how your deposit will be returned.", """
            M|How should you give notice?|In writing, following the notice period in the agreement|By leaving without telling anyone|With a quick text the day before|Formal notice protects you.
            M|Why be present at the final inspection?|To agree on the condition of the property and avoid disputes|To say goodbye|Because the landlord insists|Being present protects your deposit.
            M|Which sentence is appropriate for a formal notice letter?|I am writing to give formal notice that I will vacate the flat on 30 September.|Bye, I'm leaving.|I'm off soon, probably.|Formal and precise.
            F|In ___ with the tenancy agreement, I'm giving two months' notice.|line|'in line with' = according to.
            F|Could we arrange a time for the final ___?|inspection|The end-of-tenancy check.
            F|I'd be ___ if the deposit could be returned promptly.|grateful|Polite formal request.
            X|I will leave the flat at 30 September.|I will leave the flat on 30 September.|Use 'on' with dates.
            A|My last day in the property will be the thirtieth of September.
            T|Make the message more formal.|Hey, I'm moving out next month, OK?|I'm writing to give formal notice that I will be leaving the property on 31 October.;Please accept this letter as formal notice that I will vacate the flat on 31 October.|Formal notice uses precise language.
            O|Put the notice letter in order.|State that you're giving notice.;Give your final date in line with the agreement.;Ask to arrange the final inspection.;Request the return of your deposit.|Notice, date, inspection, deposit.
            Q|Just a reminder that the agreement requires the flat to be professionally cleaned before you leave. If it isn't, the cost will be deducted from your deposit.|What does the landlord remind the tenant about?|Professional cleaning is required.|Rent must be paid twice.|The furniture must be removed.|'requires the flat to be professionally cleaned'.
            Q|I'll take photos of every room on the day I leave, so we both have a record of the condition.|Why will the tenant take photos?|To have a record of the flat's condition|To sell the flat|To show friends|'so we both have a record of the condition.'
            D|I am writing to give formal notice that I will be leaving the property.
            W|Write a formal notice letter to a landlord. Include your final date, a request for an inspection and how you'd like the deposit returned.|Dear Mr Thomas, I am writing to give formal notice that I will be leaving Flat 4B on 31 March, in line with the two-month notice period in our agreement. Could we arrange a time for the final inspection on 30 March? I would be grateful if the deposit could be returned to my usual bank account. Thank you for being a helpful landlord. Yours sincerely, Ravi Menon|50
            """),
    )
}
