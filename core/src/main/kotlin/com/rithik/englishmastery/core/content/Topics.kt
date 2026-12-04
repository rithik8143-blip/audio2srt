package com.rithik.englishmastery.core.content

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
