package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Built-in A1 listening, spoken by the phone's own offline text-to-speech voice.
 * Nothing is recorded and nothing goes online. Format of the exercise lines: see A1Bank (D, L, Q).
 */
internal object A1Listening {

    private const val HOW = """
        Tap Play to hear the audio. You can play it as many times as you like, and Slow plays it more slowly.
        First listen once without writing. Then listen again and answer. The text appears after you check your answer.
    """

    private fun listening(id: String, order: Int, title: String, summary: String, tip: String, vararg examples: String, lines: () -> String): Lesson =
        lesson(id, Module.LISTENING, A1, order, title, summary, minutes = 15) {
            section("How to practise", HOW)
            section("Listen for", tip, *examples)
            exercises(MistakeCategory.VOCABULARY, emptyList()) { A1Bank.parse(this, lines(), id) }
        }

    val lessons: List<Lesson> = listOf(
        listening("li-a1-greetings", 1, "Hello and goodbye", "Greetings, names and simple questions",
            "Short greetings are spoken fast. Listen for the key words: names, 'how', 'where' and 'nice to meet you'.",
            "Hi, I'm Priya. Nice to meet you.", "Where are you from?") {
            """
            D|Good morning.
            D|Nice to meet you.
            D|How are you today?
            D|My name is Kiran.
            D|Where are you from?
            D|I'm from Hyderabad.;I am from Hyderabad.
            D|See you tomorrow.
            D|Thank you very much.
            L|Hello, my name is Anita. I'm from Chennai.|Hello, my name is ___.|Anita|Listen for the name.
            L|Hi, I'm Ravi. I live in Guntur.|I live in ___.|Guntur|Listen for the place.
            L|Good evening, everyone. Welcome to the class.|Good ___, everyone.|evening|Listen for the greeting.
            Q|Hi, I'm Sara. I'm a nurse. I work at the city hospital.|What is Sara's job?|She is a nurse.|She is a teacher.|She is a doctor.|'I'm a nurse.'
            Q|Hello, I'm Arjun. I'm twenty-five years old, and I'm a student.|How old is Arjun?|25|15|35|'I'm twenty-five years old.'
            Q|Good morning. How are you? — I'm fine, thanks. And you? — Very well, thank you.|How is the first speaker?|Very well|Tired|Not very well|'Very well, thank you.'
            Q|Excuse me, are you Mr Rao? — No, I'm not. I'm Mr Das.|What is the man's name?|Mr Das|Mr Rao|Mr Shah|'I'm Mr Das.'
            Q|Bye, Meena! See you on Monday!|When will they meet again?|On Monday|Tomorrow|On Sunday|'See you on Monday.'
            """
        },
        listening("li-a1-numbers", 2, "Numbers, prices and phone numbers", "Hear numbers clearly: 13 or 30? 15 or 50?",
            "Thirteen and thirty sound similar. In '-teen' numbers the end is long and strong: thir-TEEN. In '-ty' numbers the start is strong: THIR-ty.",
            "thirteen (13) — thirty (30)", "fifteen (15) — fifty (50)") {
            """
            L|It costs fifteen rupees.|It costs ___ rupees.|15;fifteen|fif-TEEN = 15.
            L|It costs fifty rupees.|It costs ___ rupees.|50;fifty|FIF-ty = 50.
            L|I am thirteen years old.|I am ___ years old.|13;thirteen|thir-TEEN = 13.
            L|My father is forty years old.|My father is ___ years old.|40;forty|FOR-ty = 40.
            L|The bus number is eighteen.|The bus number is ___.|18;eighteen|eigh-TEEN = 18.
            L|There are twelve students in the class.|There are ___ students in the class.|12;twelve|twelve = 12.
            L|The shirt is four hundred rupees.|The shirt is ___ rupees.|400;four hundred|four hundred = 400.
            L|Room number two hundred and five.|Room number ___.|205;two hundred and five|two hundred and five = 205.
            L|My phone number is nine eight four, five six two, seven one zero three.|My number ends in ___.|7103;seven one zero three|The last four digits.
            L|The train leaves from platform nine.|The train leaves from platform ___.|9;nine|nine = 9.
            Q|Two coffees, please. — That's eighty rupees. — Here you are.|How much are the coffees?|80 rupees|18 rupees|28 rupees|EIGH-ty = 80.
            Q|How many people are in your family? — Six: my parents, my three sisters and me.|How many people are in the family?|Six|Three|Five|'Six.'
            Q|I'd like a kilo of tomatoes. — That's sixty rupees, please.|How much are the tomatoes?|60 rupees|16 rupees|70 rupees|SIX-ty = 60.
            D|I have two brothers and one sister.
            D|It's ninety rupees.;It's 90 rupees.;It is ninety rupees.
            """
        },
        listening("li-a1-time", 3, "Times, days and dates", "What time? Which day? When?",
            "Listen for 'past' and 'to', for days of the week and for 'at', 'on' and 'in'.",
            "It's half past seven.", "The class is on Tuesday at six.") {
            """
            L|The film starts at seven o'clock.|The film starts at ___ o'clock.|seven;7|seven o'clock.
            L|It's half past three.|It's half past ___.|three;3|half past three = 3:30.
            L|The shop opens at nine and closes at eight.|The shop closes at ___.|eight;8|'closes at eight'.
            L|My English class is on Tuesday.|My English class is on ___.|Tuesday|Listen for the day.
            L|My birthday is in March.|My birthday is in ___.|March|Listen for the month.
            L|We have a meeting at quarter past ten.|We have a meeting at quarter past ___.|ten;10|quarter past ten = 10:15.
            L|The doctor can see you on Friday afternoon.|The doctor can see you on ___ afternoon.|Friday|Listen for the day.
            Q|What time is it? — It's quarter to six.|What time is it?|5:45|6:15|6:45|quarter to six = 5:45.
            Q|When's the party? — It's on Saturday evening, at eight.|When is the party?|Saturday at 8 pm|Sunday at 8 pm|Saturday at 6 pm|'Saturday evening, at eight.'
            Q|The next train to Vijayawada leaves at ten twenty.|When does the train leave?|10:20|10:02|12:20|'ten twenty'.
            Q|I'm sorry, the bank is closed. It opens again on Monday morning.|When does the bank open again?|Monday morning|This afternoon|Sunday morning|'on Monday morning'.
            Q|My exam is on the fifth of June.|When is the exam?|5 June|15 June|5 July|'the fifth of June'.
            D|See you on Sunday at ten.;See you on Sunday at 10.
            D|I get up at six every day.;I get up at 6 every day.
            D|The shop is closed on Mondays.
            """
        },
        listening("li-a1-family", 4, "People and families", "Who is who? What do they look like?",
            "Listen for family words (brother, aunt, cousin) and describing words (tall, short, long hair).",
            "This is my aunt. She is tall with long hair.") {
            """
            D|This is my brother.
            D|My sister is a doctor.
            D|We have two children.
            D|My grandmother lives with us.
            L|This is my uncle. He is a farmer.|My uncle is a ___.|farmer|Listen for the job.
            L|My cousin has short black hair.|My cousin has short ___ hair.|black|Listen for the colour.
            L|My mother is very kind and funny.|My mother is very kind and ___.|funny|Listen for the describing word.
            L|I have three sisters and no brothers.|I have ___ sisters.|three;3|Listen for the number.
            Q|This is my family. My father is a driver and my mother is a teacher.|What does the mother do?|She is a teacher.|She is a driver.|She is a nurse.|'my mother is a teacher'.
            Q|My brother is tall and thin. He has short hair and glasses.|What does the brother look like?|Tall and thin, with glasses|Short and thin, with long hair|Tall, with long hair|'tall and thin... glasses'.
            Q|My aunt lives in Delhi with her husband and two sons.|How many children does the aunt have?|Two|One|Three|'two sons'.
            Q|Who's that girl? — That's my niece, Asha. She's my sister's daughter.|Who is Asha?|The speaker's niece|The speaker's sister|The speaker's daughter|'my niece... my sister's daughter'.
            Q|My grandfather is eighty, but he still walks every morning.|How old is the grandfather?|80|18|70|'eighty'.
            """
        },
        listening("li-a1-shopping", 5, "At the shop and the café", "Ordering, prices and sizes",
            "Listen for what people want, how many, how much and which size or colour.",
            "Can I have two teas, please?", "Have you got this in blue?") {
            """
            D|Can I have a coffee, please?
            D|How much is this?
            D|Do you have a smaller size?
            D|I'll take it.;I will take it.
            L|Can I have two cups of tea and one samosa, please?|Can I have two cups of tea and one ___?|samosa|Listen for the food.
            L|Have you got this shirt in blue?|Have you got this shirt in ___?|blue|Listen for the colour.
            L|That's three hundred rupees, please.|That's ___ rupees.|300;three hundred|Listen for the price.
            L|Do you want a bag? — No, thanks.|Do you want a ___?|bag|Listen for the thing.
            Q|Hello, what would you like? — A cheese sandwich and an orange juice, please.|What does the customer order?|A cheese sandwich and orange juice|A chicken sandwich and coffee|Two teas|'A cheese sandwich and an orange juice'.
            Q|Excuse me, how much are these shoes? — They're one thousand two hundred rupees.|How much are the shoes?|1,200 rupees|2,100 rupees|1,000 rupees|'one thousand two hundred'.
            Q|Can I pay by card? — Sorry, cash only.|How can the customer pay?|Only with cash|Only by card|By card or cash|'cash only'.
            Q|This T-shirt is too big. Have you got a medium? — Yes, here you are.|Which size does the customer want?|Medium|Large|Small|'Have you got a medium?'
            Q|Two kilos of onions and one kilo of potatoes, please.|How many kilos of onions?|Two|One|Three|'Two kilos of onions'.
            """
        },
        listening("li-a1-directions", 6, "Directions and places", "Left, right, straight on, next to, opposite",
            "Draw a small map in your head. Listen for left or right, and for the place words: next to, opposite, between.",
            "Go straight on and turn left at the bank.") {
            """
            D|Turn left at the bank.
            D|Go straight on.
            D|The station is next to the hotel.
            D|Is there a pharmacy near here?
            L|Turn right at the traffic lights.|Turn ___ at the traffic lights.|right|Listen: left or right?
            L|The post office is opposite the park.|The post office is ___ the park.|opposite|Listen for the position word.
            L|The cafe is between the bank and the school.|The cafe is between the bank and the ___.|school|Listen for the place.
            L|Take the second street on the left.|Take the ___ street on the left.|second;2nd|second = number two.
            Q|Excuse me, where's the bus station? — Go straight on, then turn left. It's next to the market.|Where is the bus station?|Next to the market|Opposite the market|Behind the hospital|'next to the market'.
            Q|Is the hospital far? — No, it's about five minutes on foot.|How far is the hospital?|Five minutes on foot|Five kilometres|Fifty minutes|'about five minutes on foot'.
            Q|The toilets are on the first floor, at the end of the corridor.|Where are the toilets?|First floor, end of the corridor|Ground floor, next to the door|Second floor, on the left|'on the first floor, at the end of the corridor'.
            Q|Walk past the temple and turn right. The school is on your left.|Which way do you turn after the temple?|Right|Left|You go straight on.|'turn right'.
            """
        },
        listening("li-a1-routines", 7, "Daily routines", "What people do every day, and when",
            "Listen for the order of actions and the time words: first, then, after that, every day.",
            "I get up at six, then I have breakfast.") {
            """
            D|I get up at seven.;I get up at 7.
            D|She walks to work every day.
            D|We have dinner at nine.;We have dinner at 9.
            D|He doesn't eat breakfast.;He does not eat breakfast.
            D|I usually go to bed at eleven.;I usually go to bed at 11.
            L|My brother plays cricket every Sunday.|My brother plays ___ every Sunday.|cricket|Listen for the sport.
            L|After work, I go to the gym.|After work, I go to the ___.|gym|Listen for the place.
            L|She always drinks green tea in the morning.|She always drinks ___ tea in the morning.|green|Listen for the describing word.
            Q|I get up at six. First, I have a shower. Then I make breakfast for my children.|What does the speaker do first?|Has a shower|Makes breakfast|Takes the children to school|'First, I have a shower.'
            Q|My father works at night, so he sleeps in the afternoon.|When does the father sleep?|In the afternoon|At night|In the morning|'he sleeps in the afternoon'.
            Q|On Saturdays I clean the house, and on Sundays I visit my parents.|What does the speaker do on Sundays?|Visits their parents|Cleans the house|Goes to work|'on Sundays I visit my parents'.
            Q|I never watch TV in the evening. I read a book or listen to music.|What does the speaker never do?|Watch TV in the evening|Read books|Listen to music|'I never watch TV in the evening.'
            """
        },
        listening("li-a1-announcements", 8, "Messages and announcements", "Short notices at stations, shops and on the phone",
            "Announcements give a lot of information quickly. Before you play, read the question so you know what to listen for.",
            "The train to Chennai will leave from platform four.") {
            """
            Q|Attention please. The train to Chennai will leave from platform four.|Which platform?|4|14|40|'platform four'.
            Q|The shop will close in ten minutes. Please bring your items to the checkout.|When will the shop close?|In ten minutes|At ten o'clock|In two minutes|'in ten minutes'.
            Q|Hi, it's Raj. I'm going to be late. I'll be there at eight, not seven.|What time will Raj arrive?|8|7|9|'at eight, not seven'.
            Q|Flight A I two zero three to Delhi is delayed by one hour.|What is the problem with the flight?|It is one hour late.|It is cancelled.|It leaves from a new gate.|'delayed by one hour'.
            Q|Hello, this is Doctor Mehta's clinic. Your appointment is on Thursday at eleven.|When is the appointment?|Thursday at 11|Tuesday at 11|Thursday at 7|'on Thursday at eleven'.
            Q|Welcome to City Library. Today we are open until six pm.|Until when is the library open today?|6 pm|7 pm|6 am|'open until six pm'.
            Q|Please do not leave your bags on the seats. Thank you.|What must you not do?|Leave bags on the seats|Sit on the seats|Talk on the phone|'do not leave your bags on the seats'.
            L|The bus to the airport leaves every twenty minutes.|The bus leaves every ___ minutes.|twenty;20|Listen for the number.
            L|Hi Mum, I'm at the station. Can you pick me up?|I'm at the ___.|station|Listen for the place.
            L|The museum is closed today because of the holiday.|The museum is ___ today.|closed|Listen: open or closed?
            D|The next train is at ten o'clock.;The next train is at 10 o'clock.
            D|Please call me back.
            """
        },
    )
}
