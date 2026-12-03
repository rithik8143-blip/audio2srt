MASTER DEVELOPMENT PROMPT — AI BOOK COMPANION

1. ROLE AND OBJECTIVE

Act as a senior Android application architect, Kotlin engineer, on-device AI engineer, document-processing specialist, and UI/UX designer.

Your task is to develop a complete, production-quality Android application called AI Book Companion.

This is a personal offline AI-powered book-reading, summarization, and knowledge-management application.

The user imports a PDF or e-book. The application must analyze the document, understand its structure, identify every chapter, and generate comprehensive, accurate, well-organized summaries for every chapter.

The application must operate entirely offline after installation of the application and the required local AI model.

Do not build a cloud-dependent application.

Do not create a superficial demonstration or a collection of nonfunctional screens.

Build the actual application with working document processing, local AI inference, chapter detection, summary generation, persistent storage, and a functional user interface.

---

2. NON-NEGOTIABLE REQUIREMENTS

1. Android application only.
2. Kotlin as the primary programming language.
3. Jetpack Compose for the interface.
4. Completely offline AI processing.
5. No OpenAI API, Claude API, Gemini API, or remote inference services.
6. No server-side document processing.
7. No mandatory user accounts.
8. No mandatory internet connection.
9. All books and generated summaries must remain on the device.
10. Support PDF and EPUB documents.
11. Support scanned PDFs through offline OCR.
12. Identify all chapters and subsections accurately.
13. Generate detailed summaries independently for every chapter.
14. Save progress automatically.
15. Resume interrupted processing.
16. Provide manual correction of chapter boundaries.
17. Generate a complete book overview.
18. Provide local AI-powered book conversations.
19. Maintain accurate source-page references.
20. Generate a working installable APK.

The internet may be used only for optional initial model acquisition, application installation, or software updates. Core application features must not require connectivity.

Never transmit imported books, extracted text, personal notes, or summaries to external services.

---

3. TECHNOLOGY STACK

Use a modular architecture.

Core

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Clean Architecture
- Kotlin Coroutines
- Flow
- Hilt dependency injection

Storage

- Room database
- DataStore preferences
- Android internal application storage
- Storage Access Framework

Background processing

- WorkManager
- Persistent processing jobs
- Progress tracking
- Cancellation and resumption

AI inference

- llama.cpp Android integration through JNI/NDK
- GGUF quantized model support
- Local CPU inference initially
- Optional compatible hardware acceleration
- Model compatibility detection
- Model context-window management

Document processing

- PDF text extraction using an Android-compatible maintained PDF library
- Android PDF rendering where needed
- EPUB ZIP/container and OPF parsing
- XHTML chapter extraction
- Offline OCR
- Text normalization and structural analysis

Search

- Room FTS
- Local passage indexing
- Optional local embedding model integration in a later module

Before implementing, inspect the latest stable versions and Android compatibility of all dependencies. Prefer maintained libraries with suitable licenses. Do not invent dependency coordinates or use abandoned libraries without documenting the reason.

---

4. APPLICATION STRUCTURE

Create these main modules:

1. app
2. core-common
3. core-database
4. core-storage
5. core-ai
6. core-document
7. core-summarization
8. core-search
9. feature-library
10. feature-reader
11. feature-chapters
12. feature-summaries
13. feature-book-chat
14. feature-study
15. feature-settings

Maintain clear separation of responsibilities.

Do not place the entire application inside MainActivity.

Use interfaces for AI inference, document extraction, OCR, and summarization so individual implementations can be replaced without rewriting the application.

---

5. HOME SCREEN

Create a premium, modern reading dashboard.

Display:

- Application name and logo.
- Welcome section.
- Import Book button.
- Continue Reading section.
- Recently Added Books.
- Recently Generated Summaries.
- Reading Statistics.
- Study Progress.
- Model Status.
- Available Storage.

Bottom navigation:

- Home
- Library
- Study
- Settings

Provide access to AI Book Chat from the selected book.

The design should be elegant, minimal, professional, and comfortable for long reading sessions.

Support dark and light themes.

---

6. DOCUMENT IMPORT SYSTEM

Support:

- PDF
- EPUB

Allow importing through:

- Android file picker.
- Android share sheet.
- Open With.
- Import button.

After import, collect:

- Book title
- Author
- Cover
- File type
- File size
- Total pages, when applicable
- Import date

Automatically extract metadata when available.

Allow manual editing of title and author.

Copy imported files into app-managed storage when appropriate, while maintaining safe handling of Android URI permissions.

Do not silently overwrite an existing book.

Handle corrupted, unsupported, encrypted, and unusually large files gracefully.

---

7. DOCUMENT EXTRACTION ENGINE

Implement a robust extraction pipeline.

PDF

Extract:

- Text
- Page numbers
- Paragraphs
- Headings
- Tables where feasible
- Available document metadata

Preserve page boundaries and source locations.

Scanned PDFs

Detect pages with little or no extractable text.

Offer offline OCR.

Provide OCR progress and allow the user to process selected pages or the entire document.

Do not pretend that OCR succeeded when text extraction failed.

Mark low-confidence or unreadable pages.

EPUB

Extract:

- Title
- Author
- Navigation document
- Table of contents
- Chapters
- XHTML content
- Images where relevant
- Chapter order

Preserve the original reading order.

Extraction validation

Before AI processing:

- Determine the number of processed pages or sections.
- Detect empty pages.
- Detect duplicated text.
- Detect extraction failures.
- Identify document encoding problems.
- Preserve source page and section references.

Show the user an extraction report.

---

8. INTELLIGENT BOOK STRUCTURE DETECTION

This module is extremely important.

Identify the book's actual structure rather than splitting the document at arbitrary intervals.

Detect:

- Title page
- Copyright page
- Dedication
- Preface
- Foreword
- Introduction
- Table of contents
- Parts
- Chapters
- Subchapters
- Conclusion
- Epilogue
- Appendix
- Bibliography
- Glossary
- Index

Use a layered detection system:

1. Use the PDF bookmarks or EPUB navigation structure when available.
2. Analyze table-of-contents entries.
3. Analyze heading patterns and typography.
4. Detect numbered chapter headings.
5. Use local AI for ambiguous structural cases.
6. Validate chapter order and page ranges.

Support:

- Chapter 1
- CHAPTER ONE
- One
- Part One
- Unnumbered chapter headings
- Books with no table of contents
- Books with nested sections
- Books with unusual formatting

Never assume every heading is a chapter.

Never omit chapters silently.

Create a Chapter Review screen.

Allow users to:

- Rename chapters.
- Add chapters.
- Remove false chapter detections.
- Merge sections.
- Split chapters.
- Adjust page boundaries.
- Reorder chapters.

Show the number of detected chapters and the extraction confidence.

Do not begin final summarization until the chapter structure has been validated automatically or reviewed by the user.

---

9. LOCAL AI MODEL MANAGER

Build a dedicated model-management screen.

Requirements:

- Detect device RAM.
- Detect available internal storage.
- Display model size.
- Display model format.
- Display quantization.
- Display context window.
- Display recommended device requirements.
- Support GGUF model installation.
- Verify model integrity using checksums.
- Store models locally.
- Allow model removal.
- Allow model selection.
- Display model loading status.
- Handle insufficient memory.
- Handle failed model initialization.

Provide a model compatibility recommendation.

Initial model categories:

- Small: approximately 1B–2B parameters.
- Medium: approximately 3B–4B parameters.
- Large: approximately 7B–8B parameters.

These are recommendations, not fixed hardware guarantees.

Do not bundle a huge model inside the APK.

Do not automatically download models without user permission.

Make the model acquisition process explicit.

Once a compatible model is installed, every AI feature must work without internet.

If no model is installed, show an informative model setup screen instead of pretending AI is working.

Create a common LocalLanguageModel interface with methods for:

- initialize()
- generate()
- generateStream()
- cancel()
- getModelInfo()
- release()

Use a single inference manager to control memory consumption and avoid loading multiple large models simultaneously.

---

10. INTELLIGENT SUMMARIZATION ENGINE

This is the most important feature.

Every detected chapter must receive an individual comprehensive summary.

Never summarize the entire book as one short response and distribute it across chapters.

Summary depth

The default summary depth is:

DETAILED — COMPREHENSIVE EXPLANATIONS.

The summary should be sufficiently detailed to help someone understand the chapter without constantly referring back to the original book.

Do not impose arbitrary short word limits.

Summary length should adapt to:

- Original chapter length.
- Conceptual complexity.
- Number of important arguments.
- Number of supporting examples.
- Technical difficulty.

Avoid unnecessary repetition and filler.

Required chapter-summary structure

For every chapter, generate:

1. Chapter Overview
2. Central Theme
3. Detailed Chapter Explanation
4. Main Ideas
5. Important Concepts and Definitions
6. Author's Arguments
7. Supporting Evidence and Examples
8. Important Quotations
9. Page References
10. Connections Between Ideas
11. Practical Applications
12. Critical Analysis
13. Limitations or Unanswered Questions
14. Connections to Other Chapters
15. Important Questions for Reflection
16. Chapter Conclusion
17. Quick Revision Notes

Do not fabricate quotations, statistics, examples, citations, or page references.

Distinguish the author's statements from AI-generated interpretations.

Clearly label critical analysis as analysis rather than presenting it as the author's opinion.

When the source does not contain enough information, explicitly say so.

Multi-stage summarization

Do not feed an entire book into one model prompt.

Implement hierarchical summarization.

Stage 1: Chapter segmentation.

Stage 2: Semantic chunking.

Stage 3: Individual chunk analysis.

Stage 4: Extraction of arguments, concepts, examples, definitions, evidence, and important passages.

Stage 5: Consolidation into structured intermediate chapter notes.

Stage 6: Comprehensive chapter synthesis.

Stage 7: Accuracy and coverage validation.

Stage 8: Save the completed chapter summary.

Use paragraph-aware chunking and respect the model's actual context capacity.

Maintain a configurable safety margin for context usage.

Avoid breaking sentences and paragraphs wherever possible.

Preserve source-page references throughout every stage.

Do not lose information when combining intermediate notes.

For particularly long chapters, use multiple consolidation levels.

Coverage validation

Check whether:

- Every chapter section was processed.
- Major arguments are represented.
- Important examples are retained.
- Important concepts are explained.
- No major section was skipped.
- No unsupported claims were introduced.
- Source references remain valid.

If validation fails, retry the affected section rather than silently producing an incomplete summary.

Show the user whether the summary is complete or has limitations.

---

11. COMPLETE BOOK OVERVIEW

After processing all chapters, generate a separate book overview.

Include:

1. What the book is about.
2. Author's main objective.
3. Central thesis.
4. Overall structure.
5. Major themes.
6. Most important ideas.
7. Chapter-by-chapter overview.
8. How arguments develop throughout the book.
9. Relationships between chapters.
10. Important conclusions.
11. Practical lessons.
12. Critical evaluation.
13. Who should read the book.
14. Most important things to remember.

The book overview must be generated from the original extracted content and the validated chapter summaries.

Do not invent an author's intentions.

---

12. AI BOOK CHAT

Implement a local AI chat interface for each book.

Users should be able to ask questions such as:

- Explain this chapter in simple English.
- What is the author's main argument?
- Explain this concept with examples.
- Compare Chapter 2 with Chapter 7.
- What does the author mean by this statement?
- Find where the author discusses intelligence.
- Identify contradictions in the author's arguments.
- Explain the entire book in a logical sequence.
- Give me five important lessons from this book.

Use local retrieval-augmented generation.

Workflow:

1. Search relevant book passages.
2. Retrieve the best matching passages.
3. Include relevant chapter summaries when useful.
4. Supply the retrieved context to the local model.
5. Generate a grounded answer.
6. Attach chapter and page references.

Allow users to open the referenced passages in the reader.

If sufficient evidence cannot be found, tell the user rather than inventing an answer.

Keep conversations saved locally and separate them by book.

---

13. KNOWLEDGE RETENTION SYSTEM

Create a dedicated Study section.

Flashcards

Generate flashcards from:

- Important concepts.
- Definitions.
- Arguments.
- Key facts.
- Philosophical ideas.
- Scientific explanations.

Allow manual editing and creation.

Quizzes

Generate:

- Multiple-choice questions.
- True/false questions.
- Short-answer questions.
- Conceptual questions.
- Critical-thinking questions.

Provide explanations for correct answers.

Questions must be grounded in the original book.

Spaced repetition

Implement a spaced-repetition scheduling system.

Store:

- Card creation date.
- Last review.
- Next review.
- Difficulty rating.
- Review history.

Allow the user to rate their recall.

Personal notes

Users must be able to save:

- Thoughts.
- Questions.
- Personal interpretations.
- Important passages.
- Chapter-specific notes.

---

14. READER INTERFACE

Implement a comfortable reading experience.

Features:

- Adjustable font size.
- Adjustable line spacing.
- Page navigation.
- Chapter navigation.
- Table of contents.
- Bookmarks.
- Highlighting where supported.
- Reading progress.
- Dark reading mode.
- Return to previous reading position.

Allow the user to switch between:

- Original book.
- Chapter summary.
- AI chat.

Preserve the user's reading position.

---

15. DATABASE DESIGN

Use Room.

Create appropriate entities and relationships.

Minimum entities:

BookEntity

- id
- title
- author
- coverPath
- originalFilePath
- documentType
- totalPages
- importDate
- processingStatus
- currentReadingPosition

ChapterEntity

- id
- bookId
- chapterIndex
- title
- startPage
- endPage
- startLocation
- endLocation
- detectionConfidence
- processingStatus

TextChunkEntity

- id
- bookId
- chapterId
- chunkIndex
- sourceStartPage
- sourceEndPage
- content
- processingStatus

ChapterSummaryEntity

- id
- bookId
- chapterId
- overview
- detailedExplanation
- mainIdeas
- importantConcepts
- arguments
- examples
- quotations
- criticalAnalysis
- applications
- conclusion
- generatedAt
- validationStatus

BookSummaryEntity

- id
- bookId
- content
- generatedAt

BookNoteEntity

- id
- bookId
- chapterId
- content
- pageReference
- createdAt
- updatedAt

FlashcardEntity

- id
- bookId
- chapterId
- question
- answer
- nextReviewDate
- reviewInterval
- easeFactor

ChatMessageEntity

- id
- bookId
- conversationId
- role
- content
- createdAt

Add appropriate indexes, foreign keys, transactions, and database migrations.

Never store large original book files as database blobs.

Store file paths and metadata instead.

---

16. PROCESSING EXPERIENCE

Build a dedicated processing screen.

Show real progress for:

1. Document import.
2. Text extraction.
3. OCR.
4. Chapter detection.
5. Chapter validation.
6. Chunk processing.
7. AI analysis.
8. Chapter synthesis.
9. Validation.
10. Book overview generation.

Display:

- Current stage.
- Current chapter.
- Completed chapters.
- Total chapters.
- Progress percentage.
- Estimated time only when a meaningful estimate can be calculated.
- Pause button.
- Resume button.
- Cancel button.

Do not use fake progress animations.

Persist intermediate results.

If the application closes unexpectedly, recover the processing state and continue without repeating completed work unnecessarily.

Handle low battery, insufficient storage, thermal limitations, and memory pressure.

Do not run heavy inference continuously when the user has cancelled processing.

---

17. PRIVACY AND OFFLINE SECURITY

The application must be privacy-first.

Requirements:

- No analytics SDK that uploads book data.
- No external AI APIs.
- No remote logging of user content.
- No automatic cloud backups of imported book content.
- No external telemetry containing document text.
- Local database protection where appropriate.
- Secure handling of file permissions.
- Proper cleanup of temporary extraction files.
- User-controlled deletion of books and generated data.

After initial installation and model setup, test the entire workflow with airplane mode enabled.

---

18. DESIGN REQUIREMENTS

Design a premium Android application.

Visual direction:

- Modern editorial design.
- Clean typography.
- Excellent readability.
- Thoughtful spacing.
- Subtle animations.
- Beautiful book covers.
- Elegant chapter cards.
- Clear progress indicators.
- Comfortable dark and light themes.

Avoid:

- Overcrowded dashboards.
- Excessive gradients.
- Unnecessary decorative animations.
- Tiny typography.
- Fake AI interfaces.
- Inconsistent navigation.

Every button must perform its actual function.

Every loading state must represent actual work.

Every empty state must explain what the user can do next.

---

19. ERROR HANDLING

Handle:

- Unsupported document format.
- Corrupted PDF.
- Invalid EPUB structure.
- Missing chapters.
- Empty extraction.
- OCR failure.
- AI model not installed.
- AI initialization failure.
- Insufficient RAM.
- Insufficient storage.
- Inference interruption.
- Application termination.
- Database migration failure.
- Duplicate imports.
- Invalid chapter boundaries.

Provide clear explanations and recovery actions.

Never silently discard book content or generated summaries.

---

20. TESTING REQUIREMENTS

Create unit tests and integration tests.

Test at least:

1. Simple text-based PDF.
2. Large PDF.
3. Scanned PDF.
4. EPUB with navigation.
5. EPUB without navigation.
6. Book with numbered chapters.
7. Book with unnumbered chapters.
8. Book with nested subsections.
9. Book with no table of contents.
10. Long philosophical chapter.
11. Technical/scientific chapter.
12. Mixed text and image document.
13. Corrupted file.
14. Interrupted AI processing.
15. Resume after application restart.
16. Model unavailable.
17. Low-memory device.
18. Airplane-mode operation.

Test chapter detection and source-page mapping separately from AI summary quality.

Do not mark the project complete merely because it compiles.

---

21. PERFORMANCE OPTIMIZATION

Prioritize mobile hardware.

Requirements:

- Incremental document extraction.
- Memory-efficient text handling.
- Configurable chunk sizes.
- Single-model inference management.
- Controlled context allocation.
- Background processing.
- Efficient database operations.
- Temporary file cleanup.
- Thermal-aware processing.
- Cancellation s