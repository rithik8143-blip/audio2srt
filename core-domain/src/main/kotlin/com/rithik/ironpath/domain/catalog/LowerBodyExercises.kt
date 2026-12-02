package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.model.Difficulty.*
import com.rithik.ironpath.domain.model.Equipment.*
import com.rithik.ironpath.domain.model.ExerciseKind.ISOLATION
import com.rithik.ironpath.domain.model.MovementPattern.*
import com.rithik.ironpath.domain.model.PoseTemplate as P

internal val lowerBodyExercises: List<Exercise> = listOf(

    // ---------------------------------------------------------------- SQUAT PATTERN
    exercise("bodyweight_squat", "Bodyweight Squat", QD, SQUAT, P.SQUAT_BODYWEIGHT) {
        secondary = listOf(GL, ADD); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Stand with feet about shoulder-width apart, toes turned out 10–30°, arms reaching forward for balance."
        steps = listOf(
            "Brace your midsection and sit your hips down and slightly back between your heels.",
            "Let your knees travel forward and out in line with your toes.",
            "Descend until your thighs are at least parallel to the floor or as deep as you can keep a neutral back.",
            "Drive through the whole foot to stand up, finishing tall with hips and knees straight."
        )
        rom = "From standing to thighs roughly parallel or slightly below, heels staying flat."
        posture = listOf("Chest up and spine neutral", "Knees track over the toes", "Weight spread over the whole foot")
        mistakes = listOf("Heels lifting off the floor", "Knees collapsing inward", "Rounding the lower back at the bottom")
        sets = 2..3; reps = 10..15; rest = 60
        harder = listOf("goblet_squat"); alts = listOf("goblet_squat", "leg_press", "split_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("goblet_squat", "Goblet Squat", QD, SQUAT, P.SQUAT_GOBLET) {
        secondary = listOf(GL, ADD, AB); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.18
        start = "Hold one dumbbell vertically against your chest with both hands under the top end, elbows pointing down. Feet shoulder-width, toes slightly out."
        steps = listOf(
            "Brace and descend by bending hips and knees together, keeping the weight tight to your chest.",
            "Let your elbows travel inside your knees at the bottom while your torso stays upright.",
            "Pause briefly in the bottom position without relaxing.",
            "Push the floor away and stand up, keeping the chest tall."
        )
        rom = "Thighs at or below parallel while keeping the back neutral; elbows may lightly touch the inner knees."
        posture = listOf("Upright torso – the front-loaded weight helps you stay tall", "Elbows down, weight close", "Knees in line with toes")
        mistakes = listOf("Letting the dumbbell drift away from the chest", "Knees caving in on the way up", "Cutting depth as the weight gets heavier")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("bodyweight_squat"); harder = listOf("barbell_back_squat", "front_squat")
        alts = listOf("leg_press", "smith_squat", "hack_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("barbell_back_squat", "Barbell Back Squat", QD, SQUAT, P.SQUAT_BACK) {
        secondary = listOf(GL, ADD, LB, AB); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.5
        start = "Set the bar at mid-chest height in the rack. Step under it and place it across your upper traps (high bar) with hands just outside the shoulders. Stand up to unrack, take two or three short steps back, feet shoulder-width, toes slightly out."
        steps = listOf(
            "Take a big breath, brace your trunk and lock your upper back tight against the bar.",
            "Break at hips and knees together and sit down between your heels, knees tracking over the toes.",
            "Descend under control to at least parallel (hip crease level with the top of the knee).",
            "Drive up by pushing the floor away, keeping the bar over mid-foot and chest up.",
            "Exhale at the top and re-brace before the next rep."
        )
        rom = "Hip crease to at least knee height while keeping a neutral spine; the bar path stays vertical over mid-foot."
        posture = listOf("Bar over mid-foot throughout", "Neutral spine – no rounding at the bottom", "Knees follow the toes", "Even pressure through heel and forefoot")
        mistakes = listOf("Hips shooting up first so the squat turns into a good morning", "Knees caving in", "Losing the brace and rounding at the bottom", "Heels lifting")
        safety = listOf("Always set the rack safety arms just below your bottom position, or squat with a trained spotter.", "Learn to bail safely (dump the bar backwards onto the safeties) before going heavy.")
        sets = 3..5; reps = 5..10; rest = 180
        easier = listOf("goblet_squat", "smith_squat"); harder = listOf("pause_back_squat", "front_squat")
        alts = listOf("hack_squat", "leg_press", "smith_squat", "goblet_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP, Joint.LOWER_BACK)
    },

    exercise("pause_back_squat", "Pause Back Squat", QD, SQUAT, P.SQUAT_BACK) {
        secondary = listOf(GL, ADD, LB, AB); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.45
        start = "Same setup as the back squat: bar on upper traps, braced, feet shoulder-width."
        steps = listOf(
            "Descend under control to your normal depth.",
            "Hold the bottom position for 2 full seconds while staying tight – do not relax or bounce.",
            "Drive up out of the hole with the same bar path as a normal squat."
        )
        rom = "Full competition-style depth with a 2-second dead stop at the bottom."
        posture = listOf("Stay braced during the pause", "Upper back stays tight against the bar", "Knees out over the toes")
        mistakes = listOf("Relaxing and sinking deeper during the pause", "Shortening the pause as fatigue builds", "Using the same load as regular squats")
        safety = listOf("Use rack safeties – paused reps are harder than they look.", "Expect to use roughly 10–20% less than your regular squat.")
        sets = 3..4; reps = 3..6; rest = 180
        easier = listOf("barbell_back_squat"); alts = listOf("front_squat", "barbell_back_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP, Joint.LOWER_BACK)
    },

    exercise("front_squat", "Barbell Front Squat", QD, SQUAT, P.SQUAT_FRONT) {
        secondary = listOf(GL, AB, UB); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.4
        start = "Rest the bar on the front of your shoulders against your throat, fingertips under the bar (or arms crossed), elbows high and pointing forward. Feet shoulder-width."
        steps = listOf(
            "Brace hard and keep your elbows high.",
            "Squat straight down with a very upright torso, knees travelling forward over the toes.",
            "Reach full depth while keeping the elbows up so the bar does not roll forward.",
            "Drive up leading with the elbows and chest."
        )
        rom = "Full depth with an upright torso; bar stays over mid-foot."
        posture = listOf("Elbows high, upper arms near parallel to the floor", "Torso upright", "Bar resting on the shoulders, not held up by the wrists")
        mistakes = listOf("Elbows dropping so the torso tips forward", "Squeezing the bar with the wrists instead of resting it on the shoulders", "Rounding the upper back")
        safety = listOf("Use safety arms; if you lose the bar, push it forward and step back.")
        sets = 3..4; reps = 4..8; rest = 180
        easier = listOf("goblet_squat"); alts = listOf("hack_squat", "barbell_back_squat")
        stresses = setOf(Joint.KNEE, Joint.WRIST, Joint.LOWER_BACK)
    },

    exercise("smith_squat", "Smith Machine Squat", QD, SQUAT, P.SQUAT_BACK) {
        secondary = listOf(GL, ADD); equipment = setOf(SMITH); difficulty = BEGINNER; load = LoadType.SMITH; ratio = 0.35
        start = "Bar across your upper traps, feet slightly in front of the bar line and shoulder-width apart. Unhook the bar by rotating it."
        steps = listOf(
            "Brace and descend by bending knees and hips together.",
            "Because your feet are slightly forward, you can stay more upright – keep the whole foot planted.",
            "Go as deep as you can with a neutral spine.",
            "Push up through mid-foot and re-hook the bar after the last rep."
        )
        rom = "Thighs to parallel or slightly below."
        posture = listOf("Feet a little forward of the bar", "Neutral spine", "Knees in line with toes")
        mistakes = listOf("Feet directly under the bar so the knees get crushed forward", "Partial reps", "Forgetting to set the safety stops")
        safety = listOf("Set the Smith machine stops just below your bottom position.")
        sets = 3..4; reps = 8..12; rest = 120
        easier = listOf("goblet_squat"); harder = listOf("barbell_back_squat")
        alts = listOf("hack_squat", "leg_press", "goblet_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("hack_squat", "Machine Hack Squat", QD, SQUAT, P.LEG_PRESS) {
        secondary = listOf(GL, ADD); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.5
        start = "Back flat on the pad, shoulders under the shoulder pads, feet shoulder-width in the middle of the platform. Release the safety handles."
        steps = listOf(
            "Lower yourself by bending the knees, keeping your back and hips on the pad.",
            "Go down until your thighs are at least parallel to the platform.",
            "Push through the whole foot to return, stopping just short of locking the knees hard."
        )
        rom = "Deep knee bend to thighs parallel or below while the lower back stays on the pad."
        posture = listOf("Hips and back glued to the pad", "Knees track over toes", "Whole foot in contact")
        mistakes = listOf("Hips peeling off the pad at the bottom", "Cutting depth short", "Slamming the knees into lockout")
        safety = listOf("Re-engage the safety handles before stepping out.")
        sets = 3..4; reps = 8..12; rest = 120
        easier = listOf("leg_press"); harder = listOf("barbell_back_squat")
        alts = listOf("leg_press", "smith_squat", "barbell_back_squat")
        stresses = setOf(Joint.KNEE)
    },

    exercise("leg_press", "Leg Press", QD, SQUAT, P.LEG_PRESS) {
        secondary = listOf(GL, ADD); equipment = setOf(LEG_PRESS); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.9
        start = "Sit with your back and hips flat on the seat. Feet shoulder-width in the middle of the platform. Press the sled up and release the safety catches."
        steps = listOf(
            "Lower the platform by bending your knees towards your chest under control.",
            "Stop when your knees are around 90° or just before your hips start to curl off the seat.",
            "Press the platform away through the whole foot.",
            "Stop just short of hard lockout and repeat."
        )
        rom = "Knees to roughly 90° or deeper while the lower back stays flat on the pad."
        posture = listOf("Lower back and hips stay on the pad", "Knees in line with toes", "Hands on the side handles")
        mistakes = listOf("Lowering so deep that the hips roll up off the seat", "Locking the knees out hard at the top", "Pushing through the toes only")
        safety = listOf("Always lock the safety catches before getting out of the machine.")
        sets = 3..4; reps = 10..15; rest = 120
        easier = listOf("bodyweight_squat"); harder = listOf("hack_squat")
        alts = listOf("hack_squat", "goblet_squat", "smith_squat")
        stresses = setOf(Joint.KNEE)
    },

    // ---------------------------------------------------------------- LUNGE / SINGLE LEG
    exercise("split_squat", "Dumbbell Split Squat", QD, LUNGE, P.SPLIT_SQUAT) {
        secondary = listOf(GL, ADD); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.1
        start = "Stand in a long stride: front foot flat, back foot on the ball of the foot, both feet hip-width apart (like train tracks, not a tightrope). Dumbbells at your sides."
        steps = listOf(
            "Keep your torso tall and lower straight down by bending both knees.",
            "Lower until the back knee is just above the floor.",
            "Push through the front foot to rise. Complete all reps on one side, then switch."
        )
        rom = "Back knee hovers just above the floor; front thigh near parallel."
        posture = listOf("Hip-width stance for balance", "Front knee follows the toes", "Torso tall or slightly forward")
        mistakes = listOf("Stance too narrow causing balance loss", "Pushing mainly off the back leg", "Front heel lifting")
        sets = 2..3; reps = 8..12; rest = 75
        harder = listOf("bulgarian_split_squat", "walking_lunge"); alts = listOf("reverse_lunge", "step_up")
        stresses = setOf(Joint.KNEE)
    },

    exercise("bulgarian_split_squat", "Bulgarian Split Squat", QD, LUNGE, P.SPLIT_SQUAT) {
        secondary = listOf(GL, ADD); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.1
        start = "Stand about one long stride in front of a bench, rear foot laces-down on the bench. Dumbbells at your sides."
        steps = listOf(
            "Lower straight down until the front thigh is about parallel and the rear knee is near the floor.",
            "Lean the torso slightly forward for more glute, stay upright for more quad.",
            "Drive through the whole front foot to stand. Finish one side, then switch."
        )
        rom = "Front thigh to parallel or slightly below; rear knee close to the floor."
        posture = listOf("Front foot far enough forward that the heel stays down", "Hips square", "Rear leg relaxed – it only balances")
        mistakes = listOf("Front foot too close to the bench", "Pushing off the rear leg", "Knee collapsing inward")
        sets = 3..3; reps = 8..12; rest = 90
        easier = listOf("split_squat"); alts = listOf("walking_lunge", "reverse_lunge", "step_up")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("reverse_lunge", "Dumbbell Reverse Lunge", GL, LUNGE, P.REVERSE_LUNGE) {
        secondary = listOf(QD, ADD, HS); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.1
        start = "Stand tall with feet hip-width apart and dumbbells at your sides."
        steps = listOf(
            "Step one foot back far enough that both knees can bend to about 90°.",
            "Lower until the back knee nearly touches the floor, weight mostly on the front heel.",
            "Push through the front foot to bring the back leg forward to the start.",
            "Alternate legs or complete one side at a time."
        )
        rom = "Back knee just above the floor at the bottom."
        posture = listOf("Front shin close to vertical", "Torso tall with a slight forward lean", "Hips level")
        mistakes = listOf("Stepping back too short", "Wobbling because the feet are in one line", "Slamming the back knee down")
        sets = 2..3; reps = 8..12; rest = 75
        easier = listOf("split_squat"); harder = listOf("walking_lunge", "bulgarian_split_squat")
        alts = listOf("split_squat", "step_up")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("walking_lunge", "Walking Lunge", QD, LUNGE, P.REVERSE_LUNGE) {
        secondary = listOf(GL, ADD, HS); equipment = setOf(DUMBBELL); difficulty = INTERMEDIATE; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.12
        start = "Stand tall with dumbbells at your sides and a clear walkway ahead."
        steps = listOf(
            "Take a long step forward and lower until the back knee is just above the floor.",
            "Drive through the front foot and bring the back leg straight through into the next step.",
            "Keep stepping, alternating legs. Count reps per leg."
        )
        rom = "Each step reaches a deep lunge with the back knee near the floor."
        posture = listOf("Tall torso", "Steps wide enough for balance", "Front knee follows the toes")
        mistakes = listOf("Short choppy steps", "Torso folding forward", "Rushing and losing control")
        sets = 2..3; reps = 10..12; rest = 90
        easier = listOf("reverse_lunge"); alts = listOf("bulgarian_split_squat", "reverse_lunge")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("step_up", "Dumbbell Step-Up", QD, LUNGE, P.STEP_UP) {
        secondary = listOf(GL); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.08
        start = "Stand facing a sturdy box or bench (knee height or lower) with dumbbells at your sides. Place one whole foot on the box."
        steps = listOf(
            "Lean slightly forward and drive through the top foot to stand up on the box.",
            "Avoid pushing off the bottom foot – it should only touch lightly.",
            "Lower back down slowly with the same leg doing the work. Finish all reps, then switch."
        )
        rom = "From floor to standing fully on the box with the working hip and knee straight."
        posture = listOf("Whole foot on the box", "Knee tracks over the toes", "Controlled descent")
        mistakes = listOf("Springing off the bottom leg", "Box too high so the hip rounds", "Dropping down instead of lowering")
        safety = listOf("Use a stable box or bench that cannot slide or tip.")
        sets = 2..3; reps = 8..12; rest = 75
        easier = listOf("bodyweight_squat"); harder = listOf("bulgarian_split_squat")
        alts = listOf("split_squat", "reverse_lunge")
        stresses = setOf(Joint.KNEE)
    },

    // ---------------------------------------------------------------- KNEE EXTENSION / FLEXION
    exercise("leg_extension", "Leg Extension", QD, KNEE_EXTENSION, P.LEG_EXTENSION) {
        secondary = emptyList(); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.3
        start = "Sit with your back against the pad, knees lined up with the machine's pivot point, the ankle pad resting on the front of your lower shins. Hold the side handles."
        steps = listOf(
            "Straighten your knees to lift the pad until your legs are fully extended.",
            "Squeeze the quads for a moment at the top.",
            "Lower slowly over 2–3 seconds to the start."
        )
        rom = "From about 90° knee bend to full extension."
        posture = listOf("Knee joint aligned with the machine axis", "Hips stay on the seat", "Controlled tempo")
        mistakes = listOf("Swinging the weight up with momentum", "Hips lifting off the seat", "Dropping the weight on the way down")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("split_squat", "goblet_squat")
        stresses = setOf(Joint.KNEE)
    },

    exercise("seated_leg_curl", "Seated Leg Curl", HS, KNEE_FLEXION, P.LEG_CURL_SEATED) {
        secondary = listOf(CLF); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.25
        start = "Sit with knees aligned with the pivot, the lower pad on the back of your ankles and the thigh pad locked firmly on top of your thighs."
        steps = listOf(
            "Curl your heels down and back as far as possible.",
            "Pause briefly at full knee bend.",
            "Return slowly until your knees are almost straight."
        )
        rom = "From nearly straight knees to maximum knee bend."
        posture = listOf("Thigh pad snug so the hips cannot lift", "Lean the torso slightly forward for a better hamstring stretch", "Smooth tempo")
        mistakes = listOf("Thigh pad too loose", "Partial range at the top", "Letting the stack slam")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("lying_leg_curl", "romanian_deadlift", "nordic_curl")
        stresses = setOf(Joint.KNEE)
    },

    exercise("lying_leg_curl", "Lying Leg Curl", HS, KNEE_FLEXION, P.LEG_CURL_LYING) {
        secondary = listOf(CLF); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.2
        start = "Lie face down with knees just off the end of the pad and the roller on the back of your ankles. Hold the handles."
        steps = listOf(
            "Keep your hips pressed into the pad and curl your heels toward your glutes.",
            "Squeeze at the top for a moment.",
            "Lower slowly to almost straight legs."
        )
        rom = "From almost straight knees to as much bend as possible without the hips lifting."
        posture = listOf("Hips pressed into the bench", "Knees aligned with the pivot", "Feet relaxed or slightly flexed")
        mistakes = listOf("Hips lifting to cheat the weight up", "Short reps", "Fast, uncontrolled lowering")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("seated_leg_curl", "romanian_deadlift")
        stresses = setOf(Joint.KNEE)
    },

    exercise("nordic_curl", "Nordic Hamstring Curl", HS, KNEE_FLEXION, P.NORDIC_CURL) {
        secondary = listOf(CLF, GL); equipment = setOf(BODYWEIGHT); difficulty = ADVANCED; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Kneel on a pad with your ankles anchored under a bench, machine pad or by a partner. Body straight from knees to head."
        steps = listOf(
            "Keeping hips extended, slowly lean forward by letting your knees straighten.",
            "Resist the fall with your hamstrings for as long as possible.",
            "Catch yourself with your hands in a push-up position, then push back and use your hamstrings to return."
        )
        rom = "As far forward as you can control; progress the range over weeks."
        posture = listOf("Straight line from knees to shoulders", "Hips do not bend", "Slow eccentric")
        mistakes = listOf("Bending at the hips to shorten the lever", "Dropping quickly", "Doing too many reps too soon – severe soreness is common at first")
        safety = listOf("Start with 1–2 sets of very few reps; this exercise causes high muscle soreness when new.")
        sets = 2..3; reps = 3..6; rest = 120
        easier = listOf("lying_leg_curl", "seated_leg_curl"); alts = listOf("seated_leg_curl", "romanian_deadlift")
        stresses = setOf(Joint.KNEE)
    },

    // ---------------------------------------------------------------- HINGE
    exercise("db_romanian_deadlift", "Dumbbell Romanian Deadlift", HS, HINGE, P.ROMANIAN_DEADLIFT) {
        secondary = listOf(GL, LB, FA); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.18
        start = "Stand with feet hip-width, a dumbbell in each hand in front of your thighs, knees softly bent."
        steps = listOf(
            "Push your hips straight back while the dumbbells slide down close to your legs.",
            "Keep the knee bend nearly fixed and your back flat.",
            "Lower until you feel a strong hamstring stretch – usually mid-shin – without the back rounding.",
            "Drive the hips forward to stand tall, squeezing the glutes."
        )
        rom = "Hips move back until the hamstrings are stretched; the spine never rounds."
        posture = listOf("Flat back from head to hips", "Weights close to the legs", "Shins nearly vertical")
        mistakes = listOf("Rounding the lower back to reach lower", "Squatting the weight down by bending the knees a lot", "Weights drifting away from the legs")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("romanian_deadlift", "single_leg_rdl"); alts = listOf("romanian_deadlift", "cable_pull_through", "back_extension")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("romanian_deadlift", "Barbell Romanian Deadlift", HS, HINGE, P.ROMANIAN_DEADLIFT) {
        secondary = listOf(GL, LB, FA); equipment = setOf(BARBELL); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.45
        start = "Hold the bar with an overhand grip just outside your thighs, standing tall with feet hip-width and knees soft."
        steps = listOf(
            "Brace, then push your hips back and let the bar slide down your thighs.",
            "Keep your lats tight so the bar stays in contact with your legs.",
            "Lower to just below the knees or mid-shin – stop when your back would round.",
            "Drive the hips forward to stand tall."
        )
        rom = "Bar to just below knee or mid-shin with a neutral spine."
        posture = listOf("Neutral spine", "Bar touching the legs", "Slight, constant knee bend")
        mistakes = listOf("Rounding the back at the bottom", "Turning it into a squat", "Bar drifting forward away from the legs", "Leaning back excessively at the top")
        sets = 3..4; reps = 6..10; rest = 120
        easier = listOf("db_romanian_deadlift"); harder = listOf("good_morning")
        alts = listOf("db_romanian_deadlift", "trap_bar_deadlift", "cable_pull_through")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("single_leg_rdl", "Single-Leg Romanian Deadlift", HS, HINGE, P.ROMANIAN_DEADLIFT) {
        secondary = listOf(GL, ABD, LB); equipment = setOf(DUMBBELL); difficulty = INTERMEDIATE; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.12
        start = "Stand on one leg with a soft knee, dumbbell in the opposite hand. Free hand can lightly hold a support."
        steps = listOf(
            "Hinge at the standing hip while the free leg extends straight back.",
            "Keep the hips square to the floor – do not let the free hip open up.",
            "Lower until you feel a strong hamstring stretch, then drive the hip forward to stand."
        )
        rom = "Torso and rear leg move together towards horizontal as far as control allows."
        posture = listOf("Hips level", "Back flat", "Standing knee soft and stable")
        mistakes = listOf("Rotating the hips open", "Rounding the back", "Rushing and losing balance")
        sets = 2..3; reps = 8..10; rest = 75
        easier = listOf("db_romanian_deadlift"); alts = listOf("db_romanian_deadlift", "back_extension")
        stresses = setOf(Joint.HIP, Joint.LOWER_BACK)
    },

    exercise("trap_bar_deadlift", "Trap Bar Deadlift", GL, HINGE, P.DEADLIFT) {
        secondary = listOf(QD, HS, LB, TRP, FA); equipment = setOf(TRAP_BAR); difficulty = BEGINNER; load = LoadType.BARBELL; ratio = 0.6
        start = "Stand in the centre of the trap bar, feet hip-width. Hinge and bend the knees to grip the handles at your sides, back flat, shoulders slightly in front of the handles."
        steps = listOf(
            "Take a breath, brace and pull the slack out of the bar.",
            "Push the floor away with your legs while keeping your chest up.",
            "Stand tall with hips and knees locked out together.",
            "Return the bar to the floor by hinging back first, then bending the knees."
        )
        rom = "From the floor (or raised handles) to full standing lockout."
        posture = listOf("Neutral spine throughout", "Arms long – they are hooks", "Hips and shoulders rise together")
        mistakes = listOf("Hips shooting up before the bar leaves the floor", "Rounded back", "Jerking the bar off the floor")
        safety = listOf("Use the high handles if you cannot reach the low handles with a flat back.")
        sets = 3..4; reps = 5..8; rest = 180
        easier = listOf("db_romanian_deadlift"); harder = listOf("conventional_deadlift")
        alts = listOf("conventional_deadlift", "romanian_deadlift", "hip_thrust")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP, Joint.KNEE)
    },

    exercise("conventional_deadlift", "Conventional Deadlift", GL, HINGE, P.DEADLIFT) {
        secondary = listOf(HS, LB, QD, TRP, FA, LAT); equipment = setOf(BARBELL); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.7
        start = "Stand with mid-foot under the bar, feet hip-width. Grip the bar just outside your legs. Bend the knees until the shins touch the bar, chest up, back flat."
        steps = listOf(
            "Pull your shoulders down (lats tight) and take the slack out of the bar.",
            "Brace and push the floor away; the bar slides up your shins.",
            "Once the bar passes the knees, drive the hips forward to stand tall.",
            "Lower by pushing the hips back until the bar passes the knees, then bend the knees."
        )
        rom = "Floor to full hip and knee lockout."
        posture = listOf("Bar over mid-foot", "Neutral spine", "Bar stays in contact with the legs", "Finish tall without leaning back")
        mistakes = listOf("Rounding the lower back off the floor", "Bar drifting away from the body", "Hyperextending at lockout", "Hips rising faster than the shoulders")
        safety = listOf("Do not bounce reps off the floor when learning; reset each rep.", "Leave 1–3 reps in reserve on most sets – grinding heavy deadlifts is rarely necessary.")
        sets = 2..4; reps = 3..6; rest = 180
        easier = listOf("trap_bar_deadlift", "romanian_deadlift"); alts = listOf("trap_bar_deadlift", "romanian_deadlift")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("good_morning", "Barbell Good Morning", HS, HINGE, P.GOOD_MORNING) {
        secondary = listOf(LB, GL); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.25
        start = "Bar on the upper traps as for a squat, feet hip-width, knees soft."
        steps = listOf(
            "Brace and push the hips back, letting the torso tip forward with a flat back.",
            "Lower until the torso is near 45° or until the hamstrings stop the movement.",
            "Drive the hips forward to return to standing."
        )
        rom = "Torso down to around 45° (deeper only with excellent control)."
        posture = listOf("Neutral spine", "Constant slight knee bend", "Bar tight on the upper back")
        mistakes = listOf("Rounding the back", "Going too heavy – this is a light accessory lift", "Bending the knees into a squat")
        safety = listOf("Keep loads light (often 30–50% of your squat).")
        sets = 2..3; reps = 8..10; rest = 120
        easier = listOf("romanian_deadlift"); alts = listOf("romanian_deadlift", "back_extension")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("kettlebell_swing", "Kettlebell Swing", GL, HINGE, P.KB_SWING) {
        secondary = listOf(HS, LB, AB, FA); equipment = setOf(KETTLEBELL); difficulty = INTERMEDIATE; load = LoadType.KETTLEBELL; ratio = 0.2
        start = "Stand with feet a little wider than hips, kettlebell on the floor about a foot in front. Hinge and grip the handle with both hands."
        steps = listOf(
            "Hike the bell back between your legs like a football snap.",
            "Snap the hips forward explosively so the bell floats to chest height – the arms only guide it.",
            "Let the bell fall back, hinging as it passes between the thighs.",
            "Finish each rep standing tall with glutes squeezed and core braced."
        )
        rom = "From a hinge with the bell behind the knees to standing tall with the bell at chest height."
        posture = listOf("Hinge, do not squat", "Flat back", "Arms relaxed – power comes from the hips")
        mistakes = listOf("Squatting the swing", "Lifting the bell with the shoulders", "Leaning back at the top")
        safety = listOf("Clear space in front and behind you.")
        sets = 3..4; reps = 12..20; rest = 90
        easier = listOf("cable_pull_through"); alts = listOf("cable_pull_through", "hip_thrust")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("cable_pull_through", "Cable Pull-Through", GL, HINGE, P.ROMANIAN_DEADLIFT) {
        secondary = listOf(HS); equipment = setOf(CABLE); difficulty = BEGINNER; load = LoadType.CABLE; ratio = 0.25
        start = "Attach a rope to a low pulley. Face away, straddle the cable and hold the rope between your legs. Walk forward two steps, feet wider than hips."
        steps = listOf(
            "Hinge at the hips, letting the rope pull your hands back between your legs.",
            "Keep the back flat and knees softly bent.",
            "Drive the hips forward to stand tall, squeezing the glutes."
        )
        rom = "Hinge until the hamstrings are stretched, then full hip lockout."
        posture = listOf("Hips travel back, not down", "Arms are straight and passive", "Flat back")
        mistakes = listOf("Pulling with the arms", "Squatting instead of hinging", "Leaning back at the top")
        sets = 3..3; reps = 12..15; rest = 75
        harder = listOf("db_romanian_deadlift"); alts = listOf("db_romanian_deadlift", "hip_thrust", "kettlebell_swing")
        stresses = setOf(Joint.HIP)
    },

    exercise("back_extension", "45° Back Extension", GL, HINGE, P.BACK_EXTENSION) {
        secondary = listOf(HS, LB); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Adjust the hip pad so it sits just below your hip crease. Feet under the ankle rollers, body in a straight line, arms crossed on the chest."
        steps = listOf(
            "Hinge at the hips and lower your torso towards the floor with a flat back.",
            "Lower until you feel a hamstring stretch.",
            "Squeeze the glutes to lift back to a straight line – stop there."
        )
        rom = "From a deep hip hinge to a straight body line; no extension past neutral."
        posture = listOf("Pad below the hips so they can bend", "Neutral spine", "Glutes drive the movement")
        mistakes = listOf("Hyperextending the lower back at the top", "Pad set too high so the spine does the bending", "Swinging")
        safety = listOf("Hold a plate to the chest to add load only after 3 × 15 is easy.")
        sets = 2..3; reps = 10..15; rest = 60
        harder = listOf("romanian_deadlift"); alts = listOf("cable_pull_through", "glute_bridge")
        stresses = setOf(Joint.LOWER_BACK)
    },

    // ---------------------------------------------------------------- HIP EXTENSION
    exercise("glute_bridge", "Glute Bridge", GL, HIP_EXTENSION, P.GLUTE_BRIDGE) {
        secondary = listOf(HS); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Lie on your back, knees bent, feet flat and hip-width apart about a foot from your glutes, arms by your sides."
        steps = listOf(
            "Tuck the ribs down and press through your heels to lift the hips.",
            "Stop when there is a straight line from knees to shoulders; squeeze the glutes for 1–2 seconds.",
            "Lower slowly until the hips almost touch the floor."
        )
        rom = "From hips on the floor to a straight line from knees to shoulders."
        posture = listOf("Ribs down – no arching the lower back", "Push through the heels", "Knees stay hip-width")
        mistakes = listOf("Arching the lower back to get higher", "Knees falling in", "Rushing reps")
        sets = 2..3; reps = 12..20; rest = 60
        harder = listOf("hip_thrust"); alts = listOf("hip_thrust", "cable_pull_through")
        stresses = setOf(Joint.HIP)
    },

    exercise("hip_thrust", "Barbell Hip Thrust", GL, HIP_EXTENSION, P.HIP_THRUST) {
        secondary = listOf(HS, ADD); equipment = setOf(BARBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.6
        start = "Sit on the floor with your upper back against a bench edge. Roll a padded bar over your hips. Feet flat, hip-width, knees bent."
        steps = listOf(
            "Brace, tuck the chin and ribs, and drive through the heels to lift the bar.",
            "At the top your shins are vertical and your torso is parallel to the floor.",
            "Squeeze the glutes for a second, then lower under control."
        )
        rom = "From hips near the floor to full hip extension (torso parallel to the floor)."
        posture = listOf("Shins vertical at the top", "Chin tucked, ribs down", "Upper back pivots on the bench")
        mistakes = listOf("Arching the lower back at the top instead of extending the hips", "Feet too far forward or back", "Bar rolling – use a pad")
        sets = 3..4; reps = 8..12; rest = 120
        easier = listOf("glute_bridge"); alts = listOf("glute_bridge", "cable_pull_through", "trap_bar_deadlift")
        stresses = setOf(Joint.HIP)
    },

    // ---------------------------------------------------------------- CALVES
    exercise("standing_calf_raise", "Standing Calf Raise", CLF, CALF_RAISE, P.CALF_RAISE_STANDING) {
        equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.5
        start = "Stand on the edge of the platform with the balls of your feet, shoulders under the pads, knees straight but not locked."
        steps = listOf(
            "Lower your heels slowly below the platform for a deep stretch and pause 1–2 seconds.",
            "Rise as high as possible onto the balls of your feet.",
            "Hold the top briefly, then lower slowly."
        )
        rom = "Full stretch at the bottom to full plantar flexion at the top."
        posture = listOf("Knees nearly straight", "Pressure through the big toe side", "Slow, paused reps")
        mistakes = listOf("Bouncing at the bottom", "Short half reps", "Bending the knees to push the weight")
        sets = 3..4; reps = 10..15; rest = 60
        easier = listOf("single_leg_calf_raise"); alts = listOf("leg_press_calf_raise", "seated_calf_raise", "single_leg_calf_raise")
        stresses = emptySet()
    },

    exercise("seated_calf_raise", "Seated Calf Raise", CLF, CALF_RAISE, P.CALF_RAISE_SEATED) {
        equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.3
        start = "Sit with the balls of your feet on the platform and the knee pad snug on your lower thighs."
        steps = listOf(
            "Release the lever and lower the heels into a deep stretch.",
            "Press up as high as you can.",
            "Pause at the top, lower slowly."
        )
        rom = "Full stretch to full contraction. The bent knee shifts emphasis to the soleus."
        posture = listOf("Pad on the thighs, not the knees", "Full range", "Steady tempo")
        mistakes = listOf("Bouncing", "Partial reps")
        sets = 3..3; reps = 12..20; rest = 60
        alts = listOf("standing_calf_raise", "leg_press_calf_raise")
        stresses = emptySet()
    },

    exercise("single_leg_calf_raise", "Single-Leg Calf Raise", CLF, CALF_RAISE, P.CALF_RAISE_STANDING) {
        equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.WEIGHTED_BODYWEIGHT; unilateral = true
        start = "Stand on one foot on a step with the heel hanging off. Hold a support with one hand and optionally a dumbbell in the other."
        steps = listOf(
            "Lower your heel slowly as far as possible.",
            "Rise onto the ball of the foot as high as you can.",
            "Pause, then lower. Finish one side and switch."
        )
        rom = "Full stretch to full rise."
        posture = listOf("Body tall", "Support is for balance only", "Knee straight but soft")
        mistakes = listOf("Bouncing", "Pulling on the support")
        sets = 2..3; reps = 10..15; rest = 45
        harder = listOf("standing_calf_raise"); alts = listOf("standing_calf_raise", "leg_press_calf_raise")
        stresses = emptySet()
    },

    exercise("leg_press_calf_raise", "Leg Press Calf Raise", CLF, CALF_RAISE, P.CALF_RAISE_SEATED) {
        equipment = setOf(LEG_PRESS); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.7
        start = "Sit in the leg press with knees straight and only the balls of your feet on the bottom edge of the platform. Keep the safety catches engaged if your machine allows."
        steps = listOf(
            "Let the platform push your toes back into a full stretch.",
            "Press through the balls of your feet to point the toes.",
            "Pause and return slowly."
        )
        rom = "Full ankle range with straight knees."
        posture = listOf("Knees straight but not hard-locked", "Feet secure on the platform edge")
        mistakes = listOf("Feet slipping off the platform", "Bending the knees")
        safety = listOf("Keep the weight moderate; the feet must stay securely on the platform edge.")
        sets = 3..3; reps = 12..15; rest = 60
        alts = listOf("standing_calf_raise", "seated_calf_raise")
        stresses = emptySet()
    },

    // ---------------------------------------------------------------- ABDUCTION / ADDUCTION
    exercise("hip_abduction_machine", "Hip Abduction Machine", ABD, HIP_ABDUCTION, P.HIP_ABDUCTION) {
        secondary = listOf(GL); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.3
        start = "Sit with your back on the pad and the pads on the outside of your knees."
        steps = listOf("Push your knees outward as far as possible.", "Pause for a second.", "Return slowly without letting the stack touch.")
        rom = "From knees together to maximum comfortable abduction."
        posture = listOf("Hips back in the seat", "Controlled tempo")
        mistakes = listOf("Bouncing the weight", "Rocking the torso")
        sets = 2..3; reps = 12..20; rest = 60
        alts = listOf("band_hip_abduction")
        stresses = setOf(Joint.HIP)
    },

    exercise("band_hip_abduction", "Banded Seated Hip Abduction", ABD, HIP_ABDUCTION, P.HIP_ABDUCTION) {
        secondary = listOf(GL); equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND
        start = "Sit on the edge of a bench with a mini band just above your knees, feet flat."
        steps = listOf("Push your knees outward against the band.", "Hold the open position for 1–2 seconds.", "Return slowly, keeping tension on the band.")
        rom = "As wide as you can open while the feet stay planted."
        posture = listOf("Tall torso", "Feet stay planted")
        mistakes = listOf("Letting the band snap the knees back together")
        sets = 2..3; reps = 15..25; rest = 45
        alts = listOf("hip_abduction_machine")
        stresses = emptySet()
    },

    exercise("hip_adduction_machine", "Hip Adduction Machine", ADD, HIP_ADDUCTION, P.HIP_ADDUCTION) {
        equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.3
        start = "Sit with your back on the pad and the pads on the inside of your knees, legs set to a comfortable stretch."
        steps = listOf("Squeeze your legs together until the pads meet.", "Pause briefly.", "Return slowly to the stretched position.")
        rom = "From a comfortable stretch to legs together."
        posture = listOf("Hips back in the seat", "Start width only as wide as feels comfortable")
        mistakes = listOf("Starting in an overly wide stretch", "Letting the weight yank the legs open")
        sets = 2..3; reps = 12..15; rest = 60
        alts = listOf("copenhagen_plank")
        stresses = setOf(Joint.HIP)
    },

    exercise("copenhagen_plank", "Copenhagen Side Plank", ADD, HIP_ADDUCTION, P.SIDE_PLANK) {
        secondary = listOf(OBL); equipment = setOf(BENCH); difficulty = ADVANCED; kind = ISOLATION; load = LoadType.BODYWEIGHT; timed = true
        start = "Lie on your side with your forearm on the floor and your top leg resting on a bench (knee on the bench for the easier version, ankle for the harder)."
        steps = listOf("Press the top leg into the bench and lift your hips until your body is straight.", "Hold, keeping hips stacked.", "Lower with control and switch sides.")
        rom = "Isometric hold in a straight side-plank line."
        posture = listOf("Hips stacked", "Straight line head to feet")
        mistakes = listOf("Hips sagging", "Rolling forward")
        sets = 2..3; reps = 15..30; rest = 60
        easier = listOf("side_plank"); alts = listOf("hip_adduction_machine")
        stresses = setOf(Joint.HIP)
    }
)
