package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.model.Difficulty.*
import com.rithik.ironpath.domain.model.Equipment.*
import com.rithik.ironpath.domain.model.ExerciseKind.ISOLATION
import com.rithik.ironpath.domain.model.MovementPattern.*
import com.rithik.ironpath.domain.model.PoseTemplate as P

/**
 * Second batch of the curated library: press and fly variations, arm and grip work, additional hinge, single-leg
 * and core exercises. Every entry is fully documented – nothing here exists only to raise the exercise count.
 */
internal val additionalExercises: List<Exercise> = listOf(

    // ============================================================ PUSH
    exercise("decline_bench_press", "Decline Barbell Bench Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(TRI, FD); equipment = setOf(BARBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.4
        start = "Hook your feet under the pads of a decline bench (about 15–30°) and lie back with eyes under the bar. Grip slightly wider than shoulder-width and set your shoulder blades back and down."
        steps = listOf(
            "Unrack with straight arms (a spotter's lift-off helps) and position the bar over the lower chest.",
            "Lower under control to the lower chest, elbows roughly 45–70° from the torso.",
            "Touch lightly without bouncing.",
            "Press back up over the lower chest to straight arms."
        )
        rom = "From a light touch on the lower chest to straight arms."
        posture = listOf("Shoulder blades retracted", "Feet locked under the pads", "Wrists stacked over elbows")
        mistakes = listOf("Bouncing the bar off the chest", "Lowering to the neck instead of the lower chest", "Flaring elbows to 90°")
        safety = listOf("Use a spotter – racking and unracking from a decline is awkward and the bar path ends near the face.", "Sit up slowly after the set; blood can rush from the head.")
        sets = 3..4; reps = 6..10; rest = 150
        easier = listOf("db_bench_press", "machine_chest_press"); alts = listOf("barbell_bench_press", "dip", "db_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW, Joint.WRIST)
    },

    exercise("db_floor_press", "Dumbbell Floor Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(TRI, FD); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.14
        start = "Lie on your back on the floor, knees bent and feet flat. Hold a dumbbell in each hand over your chest with arms straight, palms facing forward or slightly in."
        steps = listOf(
            "Lower the dumbbells until your upper arms rest lightly on the floor, elbows about 45° from your body.",
            "Pause briefly with the triceps on the floor – do not relax completely.",
            "Press back up until the arms are straight over the shoulders."
        )
        rom = "Shortened range: from upper arms touching the floor to straight arms."
        posture = listOf("Shoulder blades pulled together", "Forearms vertical at the bottom", "Lower back neutral")
        mistakes = listOf("Slamming the elbows into the floor", "Flaring the elbows to 90°", "Letting the dumbbells drift toward the face")
        safety = listOf("The floor limits depth, which makes this a shoulder-friendly press for many people – still stop if the shoulder hurts.")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("db_bench_press"); alts = listOf("db_bench_press", "push_up", "machine_chest_press")
        stresses = setOf(Joint.ELBOW, Joint.WRIST)
    },

    exercise("incline_machine_press", "Incline Machine Chest Press", CH, HORIZONTAL_PUSH, P.INCLINE_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.3
        start = "Adjust the seat so the handles start at upper-chest height. Sit with your back flat against the pad and feet planted, shoulder blades pulled back."
        steps = listOf(
            "Press the handles up and forward until your arms are nearly straight.",
            "Return under control until you feel a stretch across the upper chest.",
            "Keep the shoulders down and back on every rep."
        )
        rom = "From a comfortable upper-chest stretch to nearly straight arms."
        posture = listOf("Back and head against the pad", "Shoulders depressed", "Wrists straight")
        mistakes = listOf("Seat too low so the handles start at the stomach", "Shoulders rolling forward at lockout", "Letting the stack crash between reps")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("incline_db_press"); alts = listOf("incline_db_press", "smith_incline_press", "incline_barbell_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("smith_incline_press", "Smith Machine Incline Press", CH, HORIZONTAL_PUSH, P.INCLINE_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(SMITH, BENCH); difficulty = BEGINNER; load = LoadType.SMITH; ratio = 0.25
        start = "Set an adjustable bench to 30–45° under the Smith bar so the bar lines up with your upper chest. Grip slightly wider than shoulder-width and retract your shoulder blades."
        steps = listOf(
            "Twist the bar to unhook it and hold it over the upper chest with straight arms.",
            "Lower to the upper chest under control, elbows slightly tucked.",
            "Press back up to straight arms and re-hook the bar after the last rep."
        )
        rom = "From a light touch on the upper chest to straight arms."
        posture = listOf("Bench positioned so the bar meets the upper chest", "Shoulder blades retracted", "Feet planted")
        mistakes = listOf("Bench too far forward or back so the bar lands on the neck or mid-chest", "Bouncing off the chest", "Forgetting to set the safety stops")
        safety = listOf("Set the Smith machine safety stops just above chest height before the first set.")
        sets = 3..3; reps = 8..12; rest = 120
        harder = listOf("incline_barbell_press"); alts = listOf("incline_db_press", "incline_machine_press", "incline_barbell_press")
        stresses = setOf(Joint.SHOULDER, Joint.WRIST)
    },

    exercise("band_chest_press", "Standing Band Chest Press", CH, HORIZONTAL_PUSH, P.PUSH_UP) {
        secondary = listOf(FD, TRI); equipment = setOf(BAND); difficulty = BEGINNER; load = LoadType.BAND
        start = "Anchor a band at chest height behind you (or wrap it around your upper back). Hold the handles at chest level in a split stance, elbows bent about 45° from your body."
        steps = listOf("Press the handles forward until the arms are straight.", "Return slowly to chest level against the band's pull.")
        rom = "From hands at the chest to straight arms."
        posture = listOf("Split stance for balance", "Ribs down, no leaning back", "Wrists straight")
        mistakes = listOf("Leaning into the press to cheat", "Letting the band snap the arms back")
        safety = listOf("Check the band and anchor for tears before every session.")
        sets = 2..3; reps = 12..20; rest = 60
        harder = listOf("push_up"); alts = listOf("push_up", "incline_push_up", "machine_chest_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("incline_db_fly", "Incline Dumbbell Fly", CH, CHEST_FLY, P.FLY_LYING) {
        secondary = listOf(FD); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.07
        start = "Lie on a bench set to 30°, dumbbells above the upper chest, palms facing each other and elbows slightly bent."
        steps = listOf(
            "Keeping the elbow angle fixed, open the arms in a wide arc.",
            "Stop when the upper arms are about level with the torso and you feel a strong chest stretch.",
            "Hug the dumbbells back up along the same arc."
        )
        rom = "Upper arms roughly in line with the torso – never forced past a comfortable stretch."
        posture = listOf("Soft, fixed elbow bend", "Shoulder blades retracted", "Movement only at the shoulder")
        mistakes = listOf("Turning it into a press by bending the elbows", "Dropping the dumbbells too deep", "Using weights that are too heavy")
        safety = listOf("Use light loads – flies place the shoulder in a long lever position.")
        sets = 2..3; reps = 10..15; rest = 60
        easier = listOf("pec_deck"); alts = listOf("low_to_high_cable_fly", "db_fly", "pec_deck")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("smith_shoulder_press", "Smith Machine Seated Shoulder Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_SEATED) {
        secondary = listOf(SD, TRI); equipment = setOf(SMITH, BENCH); difficulty = BEGINNER; load = LoadType.SMITH; ratio = 0.18
        start = "Set a bench upright (80–90°) under the Smith bar so the bar travels just in front of your face. Grip slightly wider than shoulder-width."
        steps = listOf("Unhook the bar and lower it to about chin height.", "Press up to straight arms without locking out aggressively.", "Lower under control.")
        rom = "Bar from chin/upper-chest level to straight arms."
        posture = listOf("Back against the pad", "Forearms vertical", "Ribs down")
        mistakes = listOf("Arching the lower back off the pad", "Lowering behind the neck", "Bench placed so the bar hits the nose")
        safety = listOf("Set the safety stops at chin height.")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("overhead_press"); alts = listOf("db_shoulder_press", "machine_shoulder_press", "overhead_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("kb_overhead_press", "Single-Arm Kettlebell Overhead Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_STANDING) {
        secondary = listOf(SD, TRI, OBL); equipment = setOf(KETTLEBELL); difficulty = INTERMEDIATE; load = LoadType.KETTLEBELL; unilateral = true; ratio = 0.12
        start = "Clean the kettlebell to the rack position: handle in the palm, bell resting on the outside of the forearm, elbow tucked to the ribs. Stand tall, feet hip-width, glutes squeezed."
        steps = listOf(
            "Press the bell straight up, letting the forearm stay vertical.",
            "Finish with the bicep near the ear and the wrist straight.",
            "Lower under control back to the rack position.",
            "Complete all reps, then switch sides."
        )
        rom = "From rack position to a straight arm overhead."
        posture = listOf("Wrist neutral, not bent back", "Ribs down – no leaning away", "Free hand in a fist for tension")
        mistakes = listOf("Leaning sideways to push the bell up", "Letting the wrist bend backwards", "Flaring the elbow out at the start")
        sets = 3..3; reps = 6..10; rest = 90
        easier = listOf("db_shoulder_press"); alts = listOf("db_shoulder_press", "landmine_press", "arnold_press")
        stresses = setOf(Joint.SHOULDER, Joint.WRIST)
    },

    exercise("machine_lateral_raise", "Machine Lateral Raise", SD, SHOULDER_ABDUCTION, P.LATERAL_RAISE) {
        secondary = listOf(TRP); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.08
        start = "Adjust the seat so your shoulder joints line up with the machine's pivot. Place the outside of your forearms or elbows against the pads."
        steps = listOf("Raise the pads out to the sides by lifting the elbows.", "Stop when the upper arms are about parallel to the floor.", "Lower slowly.")
        rom = "Arms by the sides to roughly shoulder height."
        posture = listOf("Chest against the pad or sitting tall", "Shoulders down away from the ears")
        mistakes = listOf("Shrugging the weight up", "Seat height wrong so the pivot is misaligned", "Letting the stack slam")
        sets = 2..3; reps = 12..20; rest = 60
        alts = listOf("db_lateral_raise", "cable_lateral_raise", "band_lateral_raise")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("plate_front_raise", "Plate Front Raise", FD, SHOULDER_FLEXION, P.FRONT_RAISE) {
        secondary = listOf(SD, UB); equipment = setOf(PLATE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.PLATE; ratio = 0.06
        start = "Stand tall holding a weight plate at the 3 and 9 o'clock positions in front of your thighs, arms almost straight."
        steps = listOf("Raise the plate forward to eye level, keeping the arms nearly straight.", "Pause briefly.", "Lower slowly to the thighs.")
        rom = "Thighs to eye level."
        posture = listOf("Ribs down, no leaning back", "Slight bend in the elbows")
        mistakes = listOf("Swinging the plate with the hips", "Raising far above the head", "Shrugging")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_front_raise", "landmine_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("rope_pushdown", "Rope Triceps Pushdown", TRI, ELBOW_EXTENSION, P.TRICEP_PUSHDOWN) {
        equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.15
        start = "Attach a rope to a high pulley. Stand close, grab the rope with palms facing each other, elbows pinned to your sides and bent about 90°."
        steps = listOf("Extend the elbows, pushing the rope down.", "At the bottom, spread the rope ends slightly apart and squeeze the triceps.", "Return slowly until the forearms are just above parallel.")
        rom = "Forearms about parallel to the floor to fully straight elbows."
        posture = listOf("Elbows fixed at the sides", "Slight forward lean from the hips", "Wrists straight")
        mistakes = listOf("Elbows drifting forward and back", "Leaning over the rope to push with bodyweight", "Cutting the range short")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("cable_pushdown", "band_pushdown", "overhead_cable_extension")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("db_kickback", "Dumbbell Triceps Kickback", TRI, ELBOW_EXTENSION, P.TRICEP_KICKBACK) {
        equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.05
        start = "Place one knee and hand on a bench, back flat. Hold a dumbbell with the upper arm tucked alongside your torso and the elbow bent 90°."
        steps = listOf("Keeping the upper arm still, straighten the elbow until the arm is straight back.", "Squeeze the triceps for a moment.", "Lower slowly to 90°. Switch arms after the set.")
        rom = "Elbow from 90° to fully straight."
        posture = listOf("Upper arm parallel to the floor and fixed", "Flat back", "Neutral neck")
        mistakes = listOf("Swinging the dumbbell", "Letting the upper arm drop", "Using too heavy a weight")
        sets = 2..3; reps = 10..15; rest = 45
        alts = listOf("cable_pushdown", "rope_pushdown", "db_overhead_extension")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("bench_dip", "Bench Dip", TRI, ELBOW_EXTENSION, P.BENCH_DIP) {
        secondary = listOf(CH, FD); equipment = setOf(BENCH); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Sit on the edge of a bench, hands beside your hips with fingers forward. Slide your hips off the bench with knees bent and feet flat on the floor."
        steps = listOf("Bend the elbows to lower your hips straight down, keeping your back close to the bench.", "Stop when the upper arms are about parallel to the floor or earlier if the shoulders complain.", "Press back up to straight arms.")
        rom = "Shallow: upper arms no lower than parallel to the floor."
        posture = listOf("Back close to the bench", "Shoulders down away from the ears", "Elbows pointing straight back")
        mistakes = listOf("Dipping too deep so the shoulders roll forward", "Elbows flaring out to the sides", "Shrugging")
        safety = listOf("This puts the shoulder in extension under load – skip it if you feel pain at the front of the shoulder and use pushdowns instead.")
        sets = 2..3; reps = 8..15; rest = 60
        harder = listOf("dip"); alts = listOf("cable_pushdown", "diamond_push_up", "assisted_dip")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW, Joint.WRIST)
    },

    exercise("db_lying_triceps_extension", "Dumbbell Lying Triceps Extension", TRI, ELBOW_EXTENSION, P.SKULL_CRUSHER) {
        equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.06
        start = "Lie on a flat bench holding a dumbbell in each hand with straight arms above the shoulders, palms facing each other."
        steps = listOf("Keeping the upper arms still, bend the elbows to lower the dumbbells beside your head.", "Stop at a comfortable stretch of the triceps.", "Extend back to straight arms.")
        rom = "Dumbbells from beside the ears/temples to straight arms."
        posture = listOf("Upper arms angled slightly back toward the head", "Elbows pointing up, not flared", "Neutral wrists")
        mistakes = listOf("Elbows flaring wide", "Moving the upper arms so it becomes a press", "Lowering too fast near the head")
        safety = listOf("Control the dumbbells near your head at all times; use light weights to start.")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("ez_skull_crusher", "overhead_cable_extension", "db_overhead_extension")
        stresses = setOf(Joint.ELBOW)
    },

    // ============================================================ PULL
    exercise("single_arm_cable_row", "Single-Arm Cable Row", LAT, HORIZONTAL_PULL, P.ROW_SEATED_CABLE) {
        secondary = listOf(UB, RD, BI); equipment = setOf(CABLE); difficulty = BEGINNER; load = LoadType.CABLE; unilateral = true; ratio = 0.2
        start = "Set a single handle at about chest height (or sit at a low row). Stand or sit facing the stack, one arm extended holding the handle, opposite hand on your hip or the machine."
        steps = listOf("Pull the elbow back past your torso, keeping it close to your side.", "Squeeze the shoulder blade toward the spine.", "Reach forward slowly, letting the shoulder blade glide forward for a full stretch. Switch sides.")
        rom = "From a full forward reach to the elbow behind the torso."
        posture = listOf("Torso square, no twisting to cheat", "Chest up", "Wrist straight")
        mistakes = listOf("Rotating the torso to move the weight", "Shrugging toward the ear", "Short, jerky reps")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_one_arm_row", "seated_cable_row", "machine_row")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("single_arm_lat_pulldown", "Single-Arm Lat Pulldown", LAT, VERTICAL_PULL, P.LAT_PULLDOWN) {
        secondary = listOf(BI, UB); equipment = setOf(CABLE); difficulty = INTERMEDIATE; load = LoadType.CABLE; unilateral = true; ratio = 0.15
        start = "Attach a single handle to a high pulley. Kneel or sit facing the stack, one arm reaching up and slightly forward with the lat fully stretched."
        steps = listOf("Pull the elbow down toward your hip in a slight arc.", "Pause with the elbow by your side.", "Return slowly to a full stretch overhead. Switch sides.")
        rom = "From full overhead stretch to elbow beside the ribs."
        posture = listOf("Ribs down, minimal lean", "Shoulder pulls down first, then the elbow bends")
        mistakes = listOf("Leaning far back or twisting", "Pulling only with the biceps", "Shrugging at the top")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("lat_pulldown", "close_grip_pulldown", "band_pulldown")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("neutral_grip_pull_up", "Neutral-Grip Pull-Up", LAT, VERTICAL_PULL, P.PULL_UP) {
        secondary = listOf(BI, UB, FA); equipment = setOf(PULL_UP_BAR); difficulty = INTERMEDIATE; load = LoadType.WEIGHTED_BODYWEIGHT
        start = "Hang from parallel handles with palms facing each other, arms straight, legs together and slightly in front."
        steps = listOf("Pull your shoulders down and back, then drive the elbows toward your ribs.", "Pull until your chin passes the handles.", "Lower under control to a full hang.")
        rom = "Full hang to chin above the handles."
        posture = listOf("Ribs down, no excessive arching", "Shoulders away from ears at the top")
        mistakes = listOf("Kipping or swinging", "Half reps that stop short of a full hang", "Reaching the chin forward")
        sets = 3..4; reps = 5..10; rest = 120
        easier = listOf("assisted_pull_up", "close_grip_pulldown"); harder = listOf("weighted_pull_up")
        alts = listOf("pull_up", "chin_up", "close_grip_pulldown")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("seal_row", "Barbell Seal Row", UB, HORIZONTAL_PULL, P.ROW_CHEST_SUPPORTED) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(BARBELL, BENCH); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.3
        start = "Raise a flat bench on boxes or plates high enough that your arms hang straight without the plates touching the floor. Lie face-down with the chest just behind the top edge, holding the bar with an overhand grip."
        steps = listOf("Pull the bar up toward the lower chest/bench, driving the elbows back.", "Squeeze the shoulder blades together at the top.", "Lower under control to straight arms.")
        rom = "Straight arms to the bar touching the underside of the bench."
        posture = listOf("Chest stays on the bench", "Neck neutral", "Legs relaxed")
        mistakes = listOf("Lifting the chest off the bench to heave the weight", "Shortening the range", "Shrugging the bar up")
        safety = listOf("Make sure the raised bench is stable before loading it.")
        sets = 3..4; reps = 6..10; rest = 120
        easier = listOf("chest_supported_db_row"); alts = listOf("chest_supported_db_row", "machine_row", "t_bar_row")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("meadows_row", "Meadows Row (Landmine)", LAT, HORIZONTAL_PULL, P.ROW_ONE_ARM) {
        secondary = listOf(UB, RD, BI, FA); equipment = setOf(BARBELL); difficulty = ADVANCED; load = LoadType.BARBELL; unilateral = true; ratio = 0.2
        start = "Anchor one end of a barbell in a landmine or corner. Stand side-on to the loaded end in a staggered stance, hinge forward and grip the sleeve overhand, front forearm resting on your knee."
        steps = listOf("Row the sleeve up and back toward your hip, elbow flaring slightly.", "Squeeze the back at the top.", "Lower to a full stretch without rounding the lower back. Switch sides.")
        rom = "Straight arm with full lat stretch to the hand beside the hip."
        posture = listOf("Flat back, hips higher than knees", "Torso stays still")
        mistakes = listOf("Rotating the torso to heave the bar", "Rounding the lower back", "Using wrist straps before grip can hold")
        safety = listOf("Requires a stable hinge position – master the dumbbell row first.")
        sets = 3..3; reps = 8..12; rest = 90
        easier = listOf("db_one_arm_row"); alts = listOf("db_one_arm_row", "t_bar_row", "single_arm_cable_row")
        stresses = setOf(Joint.LOWER_BACK, Joint.SHOULDER)
    },

    exercise("kb_row", "One-Arm Kettlebell Row", LAT, HORIZONTAL_PULL, P.ROW_ONE_ARM) {
        secondary = listOf(UB, RD, BI); equipment = setOf(KETTLEBELL, BENCH); difficulty = BEGINNER; load = LoadType.KETTLEBELL; unilateral = true; ratio = 0.2
        start = "Place one hand and knee on a bench (or stagger your feet and brace a hand on the bench), back flat. Hold the kettlebell under your shoulder with a straight arm."
        steps = listOf("Pull the bell toward your hip, elbow close to the body.", "Squeeze the shoulder blade back.", "Lower until the arm is straight and the shoulder is stretched. Switch sides.")
        rom = "Straight arm to the bell beside the lower ribs."
        posture = listOf("Flat back parallel to the floor", "Square hips and shoulders")
        mistakes = listOf("Twisting the torso", "Pulling toward the chest instead of the hip", "Rounding the back")
        sets = 3..3; reps = 8..12; rest = 75
        alts = listOf("db_one_arm_row", "single_arm_cable_row", "chest_supported_db_row")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("db_pullover", "Dumbbell Pullover", LAT, LAT_ISOLATION, P.PULLOVER) {
        secondary = listOf(CH, TRI); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.12
        start = "Lie on a flat bench holding one dumbbell with both hands cupped under the top plate, arms over the chest with a slight elbow bend."
        steps = listOf("Keeping the elbow angle fixed, lower the dumbbell back behind your head in an arc.", "Stop at a comfortable stretch, with the arms about in line with the torso.", "Pull the dumbbell back over the chest using the lats.")
        rom = "Dumbbell from over the chest to roughly in line with the torso behind the head."
        posture = listOf("Ribs down – don't arch to get deeper", "Fixed elbow bend", "Secure grip on the dumbbell")
        mistakes = listOf("Bending and straightening the elbows (turns it into a triceps exercise)", "Over-stretching the shoulders", "Arching the lower back")
        safety = listOf("Check that the dumbbell plates are secure before lifting it over your face.", "Avoid if overhead positions are painful for your shoulders.")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("straight_arm_pulldown", "lat_pulldown")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("cable_rear_delt_fly", "Cable Rear Delt Fly", RD, REAR_DELT, P.REAR_DELT_FLY) {
        secondary = listOf(UB); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.04
        start = "Set both pulleys at shoulder height with no handles (hold the cable ends) or single handles. Cross the cables: right hand holds the left cable, left hand holds the right, arms straight in front of you."
        steps = listOf("Open the arms out to the sides in a wide arc, leading with the elbows.", "Stop when the arms are in line with your body.", "Return slowly until the hands cross again.")
        rom = "Hands crossed in front to arms out to the sides at shoulder height."
        posture = listOf("Slight elbow bend held constant", "Shoulders down", "Chest tall")
        mistakes = listOf("Squeezing the shoulder blades hard so the upper back takes over", "Leaning back", "Bending the elbows into a row")
        sets = 2..3; reps = 12..20; rest = 45
        alts = listOf("reverse_pec_deck", "rear_delt_raise", "band_pull_apart")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("cable_shrug", "Cable Shrug", TRP, SHRUG, P.SHRUG) {
        secondary = listOf(UB, FA); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.35
        start = "Attach a straight bar to a low pulley. Stand close, holding it with straight arms in front of your thighs."
        steps = listOf("Lift your shoulders straight up toward your ears.", "Hold the top for a second.", "Lower slowly to a full stretch.")
        rom = "Shoulders fully depressed to fully elevated."
        posture = listOf("Arms straight – no bending the elbows", "Head neutral, chin slightly tucked")
        mistakes = listOf("Rolling the shoulders in circles", "Bending the elbows", "Bouncing")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_shrug", "barbell_shrug", "farmer_carry")
        stresses = setOf(Joint.NECK)
    },

    exercise("concentration_curl", "Concentration Curl", BI, ELBOW_FLEXION, P.CURL_PREACHER) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.07
        start = "Sit on a bench, feet wide. Hold a dumbbell in one hand and rest the back of that upper arm against the inside of your thigh, arm straight."
        steps = listOf("Curl the dumbbell up toward the shoulder without moving the upper arm.", "Squeeze the biceps at the top.", "Lower slowly to a straight arm. Switch arms.")
        rom = "Straight elbow to full flexion."
        posture = listOf("Upper arm braced on the thigh", "Wrist neutral or slightly turned out")
        mistakes = listOf("Lifting the elbow off the thigh", "Swinging the torso", "Partial reps")
        sets = 2..3; reps = 10..15; rest = 45
        alts = listOf("preacher_curl", "db_curl", "cable_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("spider_curl", "Spider Curl", BI, ELBOW_FLEXION, P.CURL_PREACHER) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.06
        start = "Set a bench to about 45° and lie face-down on it, chest on the pad, arms hanging straight down holding dumbbells."
        steps = listOf("Curl the dumbbells up while keeping the upper arms vertical.", "Squeeze hard at the top.", "Lower slowly to straight arms.")
        rom = "Straight arms to full elbow flexion."
        posture = listOf("Chest stays on the pad", "Upper arms vertical")
        mistakes = listOf("Swinging the elbows forward", "Dropping the weight on the way down")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("preacher_curl", "cable_curl", "concentration_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("reverse_curl", "EZ-Bar Reverse Curl", FA, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(BI); equipment = setOf(EZ_BAR); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.15
        start = "Stand tall holding an EZ bar with an overhand (palms-down) grip about shoulder-width, arms straight."
        steps = listOf("Curl the bar up keeping the palms facing down and elbows at your sides.", "Stop when the forearms are near vertical.", "Lower slowly to straight arms.")
        rom = "Straight arms to full elbow flexion."
        posture = listOf("Wrists straight in line with the forearms", "Elbows pinned to the sides")
        mistakes = listOf("Letting the wrists bend back", "Swinging the torso", "Going too heavy – this is weaker than a normal curl")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("hammer_curl", "zottman_curl")
        stresses = setOf(Joint.ELBOW, Joint.WRIST)
    },

    exercise("zottman_curl", "Zottman Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.05
        start = "Stand holding dumbbells at your sides with palms facing forward."
        steps = listOf("Curl the dumbbells up with palms up.", "At the top, rotate the palms to face down.", "Lower slowly with palms down, then rotate back to palms up at the bottom.")
        rom = "Straight arms to full elbow flexion, both directions."
        posture = listOf("Elbows at the sides", "Slow lowering phase")
        mistakes = listOf("Rushing the overhand lowering", "Swinging", "Choosing a weight too heavy for the palms-down phase")
        sets = 2..3; reps = 8..12; rest = 60
        alts = listOf("db_curl", "hammer_curl", "reverse_curl")
        stresses = setOf(Joint.ELBOW, Joint.WRIST)
    },

    exercise("wrist_curl", "Dumbbell Wrist Curl", FA, GRIP, P.WRIST_CURL) {
        equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.05
        start = "Kneel beside a bench or sit with your forearms resting on the bench/thighs, palms up, wrists just past the edge, holding light dumbbells."
        steps = listOf("Let the dumbbells roll down toward your fingertips and lower the wrists.", "Curl the wrists up as high as possible.", "Lower slowly.")
        rom = "Full wrist extension to full wrist flexion."
        posture = listOf("Forearms flat and still", "Slow, controlled reps")
        mistakes = listOf("Lifting the forearms off the support", "Bouncing heavy weights")
        safety = listOf("Use light loads – the wrist tendons are small.")
        sets = 2..3; reps = 12..20; rest = 45
        alts = listOf("reverse_wrist_curl", "farmer_carry", "dead_hang")
        stresses = setOf(Joint.WRIST)
    },

    exercise("reverse_wrist_curl", "Dumbbell Reverse Wrist Curl", FA, GRIP, P.WRIST_CURL) {
        equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.03
        start = "Same as the wrist curl but with palms facing down."
        steps = listOf("Lift the back of the hands up toward the ceiling by extending the wrists.", "Pause briefly.", "Lower slowly.")
        rom = "Wrists fully flexed to fully extended."
        posture = listOf("Forearms stay on the support", "Fingers relaxed around the handle")
        mistakes = listOf("Using momentum", "Going too heavy – this is much weaker than a wrist curl")
        safety = listOf("Use light loads – the wrist tendons are small.")
        sets = 2..3; reps = 12..20; rest = 45
        alts = listOf("wrist_curl", "reverse_curl")
        stresses = setOf(Joint.WRIST)
    },

    exercise("dead_hang", "Dead Hang", FA, GRIP, P.DEAD_HANG) {
        secondary = listOf(LAT); equipment = setOf(PULL_UP_BAR); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.WEIGHTED_BODYWEIGHT; timed = true
        start = "Grip a pull-up bar overhand about shoulder-width and lift the feet so you hang with straight arms."
        steps = listOf("Hang with the shoulders slightly engaged (not fully relaxed into the joint).", "Breathe steadily and hold for the target time.", "Step down under control.")
        rom = "Isometric hang."
        posture = listOf("Arms straight", "Ribs down, legs still")
        mistakes = listOf("Swinging", "Dropping off the bar suddenly")
        sets = 2..3; reps = 20..45; rest = 60
        harder = listOf("farmer_carry"); alts = listOf("farmer_carry", "suitcase_carry")
        stresses = setOf(Joint.SHOULDER)
    },

    // ============================================================ LOWER BODY
    exercise("sumo_deadlift", "Sumo Deadlift", GL, HINGE, P.DEADLIFT) {
        secondary = listOf(QD, HS, ADD, LB, FA); equipment = setOf(BARBELL); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.9
        start = "Stand with a wide stance, toes turned out 30–45°, shins close to the bar. Grip the bar shoulder-width inside your legs with straight arms."
        steps = listOf(
            "Push the knees out over the toes and drop the hips until your chest is up and back is flat.",
            "Take a big breath and brace, pull the slack out of the bar.",
            "Push the floor apart and stand up, keeping the bar against your body.",
            "Lock out by squeezing the glutes, then lower by pushing the hips back and bending the knees."
        )
        rom = "From the floor to standing tall."
        posture = listOf("Knees tracking over the toes", "Neutral spine", "Bar in contact with the legs")
        mistakes = listOf("Knees collapsing inward", "Hips shooting up first", "Rounding the lower back", "Stance so wide the hips can't get close to the bar")
        safety = listOf("Learn the hinge with lighter variations first and keep 2+ reps in reserve while technique develops.")
        sets = 3..4; reps = 3..8; rest = 180
        easier = listOf("trap_bar_deadlift", "kb_deadlift"); alts = listOf("conventional_deadlift", "trap_bar_deadlift", "romanian_deadlift")
        stresses = setOf(Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("kb_deadlift", "Kettlebell Deadlift", GL, HINGE, P.DEADLIFT) {
        secondary = listOf(HS, QD, LB, FA); equipment = setOf(KETTLEBELL); difficulty = BEGINNER; load = LoadType.KETTLEBELL; ratio = 0.3
        start = "Stand with feet hip- to shoulder-width apart, kettlebell on the floor between your mid-feet."
        steps = listOf(
            "Push your hips back and bend the knees until you can grip the handle with a flat back.",
            "Pull your shoulders down and brace your midsection.",
            "Drive through your whole foot and stand tall, squeezing the glutes.",
            "Push the hips back again to return the bell to the floor."
        )
        rom = "Kettlebell from the floor to standing tall."
        posture = listOf("Flat back from head to hips", "Shins almost vertical", "Arms long and straight")
        mistakes = listOf("Squatting the weight up instead of hinging", "Rounding the lower back to reach the handle", "Leaning back at the top")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("trap_bar_deadlift", "kettlebell_swing"); alts = listOf("db_romanian_deadlift", "trap_bar_deadlift")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("lateral_lunge", "Lateral Lunge", QD, LUNGE, P.LATERAL_LUNGE) {
        secondary = listOf(ADD, GL); equipment = setOf(BODYWEIGHT, DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.05
        start = "Stand tall with feet together, holding a light dumbbell at the chest (or no weight while learning)."
        steps = listOf(
            "Take a big step out to one side.",
            "Sit the hips back and bend the stepping knee, keeping the other leg straight.",
            "Push off the bent leg to return to standing. Complete the reps, then switch sides."
        )
        rom = "As deep as you can while keeping the heel down and the chest up."
        posture = listOf("Stepping knee tracks over the toes", "Both feet pointing forward", "Chest up")
        mistakes = listOf("Knee caving inward", "Heel lifting", "Rounding the back to reach depth")
        sets = 2..3; reps = 8..12; rest = 75
        harder = listOf("cossack_squat"); alts = listOf("split_squat", "reverse_lunge", "hip_adduction_machine")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("cossack_squat", "Cossack Squat", QD, LUNGE, P.LATERAL_LUNGE) {
        secondary = listOf(ADD, GL, HS); equipment = setOf(BODYWEIGHT); difficulty = INTERMEDIATE; load = LoadType.BODYWEIGHT; unilateral = true
        start = "Stand with a very wide stance, toes slightly out, hands clasped in front of the chest."
        steps = listOf(
            "Shift your weight to one side and squat down on that leg as deep as you can.",
            "Let the opposite leg straighten with the toes pointing up.",
            "Push back up to the middle and alternate sides."
        )
        rom = "As deep as mobility allows with the working heel flat."
        posture = listOf("Working heel down", "Chest up", "Knee in line with the toes")
        mistakes = listOf("Heel lifting off the floor", "Forcing depth with a rounded back")
        sets = 2..3; reps = 6..10; rest = 60
        easier = listOf("lateral_lunge"); alts = listOf("lateral_lunge", "split_squat")
        stresses = setOf(Joint.KNEE, Joint.HIP)
    },

    exercise("single_leg_glute_bridge", "Single-Leg Glute Bridge", GL, HIP_EXTENSION, P.GLUTE_BRIDGE) {
        secondary = listOf(HS); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; load = LoadType.BODYWEIGHT; unilateral = true
        start = "Lie on your back with one knee bent and that foot flat near your glutes. Lift the other leg so the thigh is vertical or the leg is straight."
        steps = listOf("Drive through the heel of the planted foot to lift the hips.", "Squeeze the glute at the top so the hips stay level.", "Lower slowly. Switch legs after the set.")
        rom = "Hips from the floor to a straight line from knee to shoulder."
        posture = listOf("Hips level – don't let one side drop", "Ribs down")
        mistakes = listOf("Arching the lower back instead of extending the hips", "Pushing through the toes", "Hips twisting")
        sets = 2..3; reps = 8..15; rest = 60
        easier = listOf("glute_bridge"); harder = listOf("hip_thrust")
        alts = listOf("glute_bridge", "hip_thrust", "cable_glute_kickback")
        stresses = emptySet()
    },

    exercise("cable_glute_kickback", "Cable Glute Kickback", GL, HIP_EXTENSION, P.HIP_THRUST) {
        secondary = listOf(HS); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; unilateral = true; ratio = 0.05
        start = "Attach an ankle strap to a low pulley. Face the stack, hold the frame, and hinge slightly forward with the working leg slightly in front."
        steps = listOf("Drive the strapped leg back by extending the hip.", "Squeeze the glute when the leg is just behind the body.", "Return slowly. Switch legs.")
        rom = "Leg slightly in front of the body to slightly behind it."
        posture = listOf("Torso still", "Ribs down, no arching the lower back")
        mistakes = listOf("Swinging the leg using the lower back", "Extending too far back by arching", "Rotating the hips")
        sets = 2..3; reps = 10..15; rest = 45
        alts = listOf("single_leg_glute_bridge", "hip_thrust", "glute_bridge")
        stresses = emptySet()
    },

    exercise("smith_split_squat", "Smith Machine Split Squat", QD, LUNGE, P.SPLIT_SQUAT) {
        secondary = listOf(GL, ADD); equipment = setOf(SMITH); difficulty = BEGINNER; load = LoadType.SMITH; unilateral = true; ratio = 0.2
        start = "Set the Smith bar at shoulder height, step under it with the bar on your upper back. Unhook it and take a long stride stance – front foot slightly forward of the bar."
        steps = listOf("Lower straight down until the back knee is just above the floor.", "Drive through the front foot to stand up.", "Finish all reps, then switch legs.")
        rom = "Back knee just above the floor to legs nearly straight."
        posture = listOf("Torso upright", "Front knee over the mid-foot or toes", "Weight mostly on the front leg")
        mistakes = listOf("Stance too short so the front heel lifts", "Front knee caving in", "Pushing off the back foot")
        safety = listOf("Set the safety stops just above knee height.")
        sets = 2..3; reps = 8..12; rest = 90
        alts = listOf("split_squat", "bulgarian_split_squat", "reverse_lunge")
        stresses = setOf(Joint.KNEE)
    },

    exercise("single_leg_press", "Single-Leg Leg Press", QD, SQUAT, P.LEG_PRESS) {
        secondary = listOf(GL, ADD); equipment = setOf(LEG_PRESS); difficulty = INTERMEDIATE; load = LoadType.MACHINE; unilateral = true; ratio = 0.5
        start = "Sit in the leg press with your back flat on the pad. Place one foot in the middle of the platform, the other resting on the floor or frame."
        steps = listOf("Release the safety and lower the platform by bending the knee toward the chest.", "Stop before the lower back peels off the pad.", "Press back up without locking the knee. Switch legs.")
        rom = "As deep as you can with the lower back flat on the pad."
        posture = listOf("Knee tracks over the toes", "Hips and lower back stay on the pad")
        mistakes = listOf("Lower back rounding at the bottom", "Knee caving inward", "Locking the knee hard at the top")
        sets = 2..3; reps = 10..15; rest = 75
        alts = listOf("leg_press", "bulgarian_split_squat", "step_up")
        stresses = setOf(Joint.KNEE)
    },

    exercise("box_squat", "Barbell Box Squat", QD, SQUAT, P.SQUAT_BACK) {
        secondary = listOf(GL, ADD, HS, LB); equipment = setOf(BARBELL, SQUAT_RACK, BENCH); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.45
        start = "Place a box or bench behind you at a height where your thighs are about parallel when seated. Set up as for a back squat with the bar on your upper back."
        steps = listOf(
            "Brace, then sit back and down until you lightly touch the box.",
            "Pause briefly without relaxing – stay tight.",
            "Drive up through the whole foot to stand."
        )
        rom = "To a light touch on the box (roughly parallel) and back to standing."
        posture = listOf("Shins near vertical at the bottom", "Chest up, brace held", "Knees pushed out")
        mistakes = listOf("Dropping onto the box", "Rocking back and relaxing on the box", "Rounding the lower back")
        safety = listOf("Use the rack's safety pins at just below the box height.", "Never crash onto the box – compressing the spine under load is the main risk.")
        sets = 3..4; reps = 3..8; rest = 150
        easier = listOf("goblet_squat"); alts = listOf("barbell_back_squat", "smith_squat", "hack_squat")
        stresses = setOf(Joint.KNEE, Joint.LOWER_BACK, Joint.HIP)
    },

    exercise("sliding_leg_curl", "Sliding Leg Curl (Towel or Sliders)", HS, KNEE_FLEXION, P.GLUTE_BRIDGE) {
        secondary = listOf(GL); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Lie on your back on a smooth floor with your heels on sliders or a folded towel, knees bent, arms by your sides."
        steps = listOf(
            "Lift your hips into a glute bridge.",
            "Keeping the hips up, slowly slide the heels away until the legs are almost straight.",
            "Pull the heels back toward your glutes by bending the knees, hips still lifted.",
            "Beginners: do only the slow slide-out, lower the hips, and reset each rep."
        )
        rom = "Knees bent about 90° to almost straight, with the hips held up."
        posture = listOf("Hips stay lifted throughout", "Ribs down", "Heels pressing into the sliders")
        mistakes = listOf("Hips dropping as the legs straighten", "Arching the lower back", "Sliding out too fast")
        sets = 2..3; reps = 6..12; rest = 60
        harder = listOf("nordic_curl"); alts = listOf("seated_leg_curl", "lying_leg_curl", "nordic_curl")
        stresses = setOf(Joint.KNEE)
    },

    exercise("smith_calf_raise", "Smith Machine Standing Calf Raise", CLF, CALF_RAISE, P.CALF_RAISE_STANDING) {
        equipment = setOf(SMITH, PLATE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.SMITH; ratio = 0.4
        start = "Place a plate or step under the Smith bar. Stand with the balls of your feet on the edge, bar across your upper back."
        steps = listOf("Lower your heels slowly into a deep stretch.", "Pause 1 second at the bottom.", "Rise onto the balls of your feet as high as possible and pause.")
        rom = "Full heel stretch to full height on the toes."
        posture = listOf("Knees straight but not locked", "Pressure through the big toe")
        mistakes = listOf("Bouncing out of the bottom", "Bending the knees to push", "Rolling to the outside of the foot")
        sets = 3..4; reps = 10..15; rest = 60
        alts = listOf("standing_calf_raise", "leg_press_calf_raise", "single_leg_calf_raise")
        stresses = emptySet()
    },

    // ============================================================ CORE
    exercise("hollow_body_hold", "Hollow Body Hold", AB, CORE_ANTI_EXTENSION, P.HOLLOW_HOLD) {
        secondary = listOf(OBL); equipment = setOf(BODYWEIGHT); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BODYWEIGHT; timed = true
        start = "Lie on your back, arms overhead, legs straight."
        steps = listOf("Press the lower back into the floor.", "Lift the shoulders and legs a few inches off the floor into a shallow banana shape.", "Hold for the target time while breathing.")
        rom = "Isometric hold – lower back stays flat on the floor."
        posture = listOf("Lower back glued to the floor", "Chin slightly tucked", "Legs together")
        mistakes = listOf("Lower back lifting off the floor", "Holding the breath", "Legs too high to reduce the challenge without noticing")
        sets = 2..3; reps = 15..30; rest = 45
        easier = listOf("dead_bug"); alts = listOf("dead_bug", "plank", "ab_wheel_rollout")
        stresses = emptySet()
    },

    exercise("cable_woodchop", "Cable Woodchop (High-to-Low)", OBL, CORE_ANTI_ROTATION, P.WOODCHOP) {
        secondary = listOf(AB, FD); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; unilateral = true; ratio = 0.1
        start = "Set a handle at a high pulley. Stand side-on, feet shoulder-width, and grab the handle with both hands above your near shoulder."
        steps = listOf(
            "Brace and pull the handle diagonally down across your body toward the opposite hip.",
            "Pivot the back foot and turn through the hips and torso together – keep the arms long.",
            "Return slowly under control. Switch sides."
        )
        rom = "From high on one side to low on the opposite side."
        posture = listOf("Rotation comes from the hips and upper back together", "Lower back neutral", "Arms stay long")
        mistakes = listOf("Twisting only through the lower back", "Bending the arms to pull it like a row", "Using momentum")
        sets = 2..3; reps = 8..12; rest = 45
        alts = listOf("pallof_press", "band_pallof_press")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("band_pallof_press", "Band Pallof Press", OBL, CORE_ANTI_ROTATION, P.PALLOF_PRESS) {
        secondary = listOf(AB); equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND; unilateral = true
        start = "Anchor a band at chest height. Stand side-on, step away until it is taut, and hold it at the middle of your chest with both hands."
        steps = listOf("Brace and press the band straight out in front of your chest.", "Hold for 2 seconds without letting the band rotate you.", "Bring it back to the chest. Switch sides.")
        rom = "Hands from the chest to straight arms in front."
        posture = listOf("Hips and shoulders square forward", "Glutes squeezed, knees soft")
        mistakes = listOf("Letting the torso rotate toward the anchor", "Standing too close so there is no tension")
        sets = 2..3; reps = 8..12; rest = 45
        harder = listOf("pallof_press"); alts = listOf("pallof_press", "side_plank", "suitcase_carry")
        stresses = emptySet()
    },

    exercise("plank_shoulder_tap", "Plank Shoulder Tap", AB, CORE_ANTI_ROTATION, P.PLANK) {
        secondary = listOf(OBL, FD); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "High plank position on straight arms, hands under the shoulders, feet slightly wider than hip-width."
        steps = listOf("Lift one hand and tap the opposite shoulder.", "Place it back down and repeat with the other hand.", "Keep the hips as still as possible. Count each tap.")
        rom = "Hand from the floor to the opposite shoulder."
        posture = listOf("Hips level – no rocking", "Body in a straight line", "Glutes squeezed")
        mistakes = listOf("Hips swaying side to side", "Feet too close together", "Rushing the taps")
        sets = 2..3; reps = 10..20; rest = 45
        alts = listOf("pallof_press", "bird_dog", "plank")
        stresses = setOf(Joint.WRIST, Joint.SHOULDER)
    },

    exercise("decline_crunch", "Decline Bench Crunch", AB, CORE_FLEXION, P.CRUNCH) {
        secondary = listOf(OBL); equipment = setOf(BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Hook your feet under the pads of a decline bench and lie back, hands across the chest."
        steps = listOf("Curl the rib cage toward the pelvis, lifting the shoulders off the bench.", "Stop when the lower back starts to leave the bench.", "Lower slowly.")
        rom = "Short spinal curl – this is a crunch, not a full sit-up."
        posture = listOf("Chin slightly tucked", "Exhale fully as you curl")
        mistakes = listOf("Yanking on the neck", "Turning it into a full sit-up with the hip flexors", "Dropping back down without control")
        sets = 2..3; reps = 10..15; rest = 45
        easier = listOf("crunch"); harder = listOf("Hold a weight plate on the chest once 15 clean reps are easy")
        alts = listOf("cable_crunch", "crunch")
        stresses = setOf(Joint.NECK)
    },

    exercise("lying_leg_raise", "Lying Leg Raise", AB, CORE_FLEXION, P.HANGING_KNEE_RAISE) {
        secondary = listOf(OBL); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Lie on your back on the floor or a flat bench, hands under your hips or gripping the bench behind your head, legs straight."
        steps = listOf("Press the lower back down and raise the legs until they are vertical.", "Curl the hips slightly off the floor at the top.", "Lower slowly, stopping before the lower back arches.")
        rom = "As low as you can keep the lower back flat, up to vertical legs."
        posture = listOf("Lower back stays flat", "Legs together")
        mistakes = listOf("Arching the lower back as the legs lower", "Swinging the legs")
        sets = 2..3; reps = 8..15; rest = 45
        easier = listOf("reverse_crunch"); harder = listOf("hanging_leg_raise")
        alts = listOf("reverse_crunch", "hanging_knee_raise", "dead_bug")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("kb_front_rack_carry", "Kettlebell Front-Rack Carry", AB, CARRY, P.CARRY) {
        secondary = listOf(OBL, UB, FA); equipment = setOf(KETTLEBELL); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.KETTLEBELL; timed = true; ratio = 0.2
        start = "Clean two kettlebells (or one) to the rack position at your chest: elbows tucked, wrists straight."
        steps = listOf("Stand tall and brace.", "Walk with short, controlled steps for the target time.", "Set the bells down carefully by reversing the clean.")
        rom = "Loaded walk – posture held for the full duration."
        posture = listOf("Ribs down, no leaning back", "Elbows tucked", "Breathe behind the brace")
        mistakes = listOf("Leaning back to balance the weight", "Holding the breath the whole walk", "Wrists bent back")
        sets = 2..3; reps = 20..40; rest = 75
        easier = listOf("suitcase_carry"); alts = listOf("farmer_carry", "suitcase_carry")
        stresses = setOf(Joint.WRIST)
    }
)
