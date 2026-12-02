package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.model.Difficulty.*
import com.rithik.ironpath.domain.model.Equipment.*
import com.rithik.ironpath.domain.model.ExerciseKind.ISOLATION
import com.rithik.ironpath.domain.model.MovementPattern.*
import com.rithik.ironpath.domain.model.PoseTemplate as P

private val benchSafety = listOf("Use a spotter or a rack/bench with safety arms set just below chest height when pressing a barbell.")

internal val pushExercises: List<Exercise> = listOf(

    // ---------------------------------------------------------------- HORIZONTAL PUSH
    exercise("barbell_bench_press", "Barbell Bench Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(BARBELL, BENCH); difficulty = BEGINNER; load = LoadType.BARBELL; ratio = 0.4
        start = "Lie on the bench with eyes under the bar, feet flat on the floor. Grip slightly wider than shoulder-width. Pull your shoulder blades back and down and set a slight natural arch."
        steps = listOf(
            "Unrack with straight arms and bring the bar over your shoulders.",
            "Lower under control to the lower chest/sternum, elbows about 45–70° from your body.",
            "Touch the chest lightly without bouncing.",
            "Press up and slightly back towards the shoulders until the arms are straight."
        )
        rom = "From a light touch on the lower chest to straight arms."
        posture = listOf("Shoulder blades pinched back and down", "Wrists stacked over elbows", "Feet planted, glutes on the bench")
        mistakes = listOf("Flaring the elbows to 90°", "Bouncing the bar off the chest", "Lifting the hips off the bench", "Wrists bent far back")
        safety = benchSafety
        sets = 3..5; reps = 5..10; rest = 150
        easier = listOf("db_bench_press", "machine_chest_press"); harder = listOf("pause_bench_press")
        alts = listOf("db_bench_press", "machine_chest_press", "smith_bench_press", "push_up")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW, Joint.WRIST)
    },

    exercise("pause_bench_press", "Pause Bench Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(BARBELL, BENCH); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.35
        start = "Same setup as the barbell bench press."
        steps = listOf(
            "Lower the bar to the chest under control.",
            "Hold it motionless on the chest for 1–2 seconds while staying tight.",
            "Press explosively to lockout."
        )
        rom = "Full range with a dead stop on the chest."
        posture = listOf("Stay tight during the pause", "Same touch point every rep")
        mistakes = listOf("Sinking the bar into the chest during the pause", "Losing the shoulder blade position")
        safety = benchSafety
        sets = 3..4; reps = 3..6; rest = 180
        easier = listOf("barbell_bench_press"); alts = listOf("barbell_bench_press", "close_grip_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW, Joint.WRIST)
    },

    exercise("db_bench_press", "Dumbbell Bench Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.15
        start = "Sit on the bench with the dumbbells on your thighs. Lie back and use your knees to help bring them to your chest. Press them up over your shoulders, palms facing forward or slightly in."
        steps = listOf(
            "Pull your shoulder blades back and down.",
            "Lower the dumbbells to the sides of your chest, elbows about 45° from your torso.",
            "Stop when you feel a good chest stretch with forearms vertical.",
            "Press up until the arms are straight over the shoulders."
        )
        rom = "Dumbbells to chest level (or slightly deeper if comfortable) to straight arms."
        posture = listOf("Forearms vertical", "Shoulder blades set", "Feet planted")
        mistakes = listOf("Elbows flared to 90°", "Dumbbells drifting toward the face", "Dropping the dumbbells to the floor from the top")
        safety = listOf("To finish a set, bring the dumbbells to your chest and use your knees to sit up – don't drop them out to the sides.")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("machine_chest_press", "push_up"); harder = listOf("barbell_bench_press")
        alts = listOf("machine_chest_press", "barbell_bench_press", "push_up", "smith_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("incline_db_press", "Incline Dumbbell Press", CH, HORIZONTAL_PUSH, P.INCLINE_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.13
        start = "Set the bench to 30–45°. Sit back with dumbbells at your shoulders, shoulder blades back and down."
        steps = listOf(
            "Press the dumbbells up over your upper chest.",
            "Lower slowly to the sides of the upper chest, elbows about 45° from the torso.",
            "Press back up without clanking the dumbbells together."
        )
        rom = "Dumbbells to upper-chest level to straight arms."
        posture = listOf("Bench 30–45° – steeper becomes a shoulder press", "Chest up", "Forearms vertical")
        mistakes = listOf("Bench set too steep", "Arching off the bench", "Partial range")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("incline_push_up"); harder = listOf("incline_barbell_press")
        alts = listOf("incline_barbell_press", "machine_chest_press", "low_to_high_cable_fly")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("incline_barbell_press", "Incline Barbell Press", CH, HORIZONTAL_PUSH, P.INCLINE_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(BARBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.33
        start = "Incline bench at 30–45° under a rack. Grip slightly wider than shoulders, shoulder blades back and down, feet planted."
        steps = listOf(
            "Unrack and position the bar over your upper chest.",
            "Lower to the upper chest just below the collarbones.",
            "Press up and slightly back to lockout."
        )
        rom = "Touch the upper chest to full lockout."
        posture = listOf("Shoulder blades set", "Wrists over elbows", "Glutes on the bench")
        mistakes = listOf("Touching too low on the chest", "Flaring elbows", "Bouncing")
        safety = benchSafety
        sets = 3..4; reps = 6..10; rest = 150
        easier = listOf("incline_db_press"); alts = listOf("incline_db_press", "smith_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW, Joint.WRIST)
    },

    exercise("close_grip_bench_press", "Close-Grip Bench Press", TRI, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(CH, FD); equipment = setOf(BARBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.33
        start = "Set up as for the bench press but with hands about shoulder-width (not touching)."
        steps = listOf(
            "Lower the bar to the lower chest with elbows tucked close to the body.",
            "Touch lightly and press to lockout, focusing on the triceps."
        )
        rom = "Lower chest to straight arms."
        posture = listOf("Shoulder-width grip – too narrow strains the wrists", "Elbows tucked")
        mistakes = listOf("Grip so narrow the wrists bend", "Elbows flaring")
        safety = benchSafety
        sets = 3..4; reps = 6..10; rest = 120
        easier = listOf("diamond_push_up"); alts = listOf("dip", "diamond_push_up", "ez_skull_crusher")
        stresses = setOf(Joint.ELBOW, Joint.WRIST, Joint.SHOULDER)
    },

    exercise("smith_bench_press", "Smith Machine Bench Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(SMITH, BENCH); difficulty = BEGINNER; load = LoadType.SMITH; ratio = 0.3
        start = "Position a flat bench so the bar lowers onto your lower chest. Grip slightly wider than shoulders, shoulder blades set."
        steps = listOf("Unhook the bar.", "Lower to the lower chest under control.", "Press to straight arms and re-hook after the last rep.")
        rom = "Chest touch to lockout."
        posture = listOf("Bench positioned so the bar meets the lower chest", "Shoulder blades set")
        mistakes = listOf("Bench in the wrong spot so the bar hits the neck or belly", "Forgetting to set the safety stops")
        safety = listOf("Set the Smith stops just above chest height.")
        sets = 3..4; reps = 8..12; rest = 120
        easier = listOf("machine_chest_press"); alts = listOf("barbell_bench_press", "db_bench_press", "machine_chest_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("machine_chest_press", "Machine Chest Press", CH, HORIZONTAL_PUSH, P.BENCH_PRESS) {
        secondary = listOf(FD, TRI); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.35
        start = "Adjust the seat so the handles line up with your mid-chest. Sit with your back on the pad, shoulder blades back."
        steps = listOf("Press the handles forward until your arms are straight.", "Return slowly until you feel a chest stretch.", "Keep your back on the pad throughout.")
        rom = "From a comfortable chest stretch to straight arms."
        posture = listOf("Handles at mid-chest height", "Shoulder blades back", "Wrists straight")
        mistakes = listOf("Seat too low or high", "Shoulders rolling forward at the end of each rep", "Letting the stack crash")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("incline_push_up"); harder = listOf("db_bench_press")
        alts = listOf("db_bench_press", "push_up", "smith_bench_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("push_up", "Push-Up", CH, HORIZONTAL_PUSH, P.PUSH_UP) {
        secondary = listOf(FD, TRI, AB); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Hands slightly wider than shoulders, arms straight, body in a straight line from head to heels, feet together or hip-width."
        steps = listOf(
            "Brace your core and glutes.",
            "Lower your chest towards the floor with elbows about 45° from the body.",
            "Touch the floor lightly with your chest (or stop just above).",
            "Push the floor away until the arms are straight."
        )
        rom = "Chest just above or touching the floor to straight arms."
        posture = listOf("Straight line head to heels", "Elbows 30–45° from the body", "Hands under or just outside the shoulders")
        mistakes = listOf("Hips sagging", "Head poking forward", "Half reps")
        sets = 3..3; reps = 8..20; rest = 60
        easier = listOf("incline_push_up"); harder = listOf("deficit_push_up", "diamond_push_up")
        alts = listOf("db_bench_press", "machine_chest_press")
        stresses = setOf(Joint.WRIST, Joint.SHOULDER)
    },

    exercise("incline_push_up", "Incline Push-Up", CH, HORIZONTAL_PUSH, P.PUSH_UP) {
        secondary = listOf(FD, TRI); equipment = setOf(BODYWEIGHT, BENCH); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Hands on a bench, box or Smith bar, slightly wider than shoulders, body in a straight line."
        steps = listOf("Lower your chest to the edge.", "Push back to straight arms.", "Use a lower surface as you get stronger.")
        rom = "Chest to the edge to straight arms."
        posture = listOf("Straight body line", "Elbows about 45°")
        mistakes = listOf("Hips sagging", "Partial range")
        sets = 2..3; reps = 8..15; rest = 60
        harder = listOf("push_up"); alts = listOf("machine_chest_press")
        stresses = setOf(Joint.WRIST)
    },

    exercise("deficit_push_up", "Deficit Push-Up", CH, HORIZONTAL_PUSH, P.PUSH_UP) {
        secondary = listOf(FD, TRI, AB); equipment = setOf(BODYWEIGHT, PLATE); difficulty = INTERMEDIATE; load = LoadType.BODYWEIGHT
        start = "Hands on two plates or push-up handles to raise them a few centimetres, body straight."
        steps = listOf("Lower your chest below hand level into a deep stretch.", "Pause briefly.", "Push back up to straight arms.")
        rom = "Chest below hand level to straight arms."
        posture = listOf("Straight body", "Controlled stretch")
        mistakes = listOf("Dropping into the stretch", "Hips sagging")
        sets = 3..3; reps = 8..15; rest = 75
        easier = listOf("push_up"); alts = listOf("db_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.WRIST)
    },

    exercise("diamond_push_up", "Close-Grip (Diamond) Push-Up", TRI, HORIZONTAL_PUSH, P.PUSH_UP) {
        secondary = listOf(CH, FD); equipment = setOf(BODYWEIGHT); difficulty = INTERMEDIATE; load = LoadType.BODYWEIGHT
        start = "Push-up position with hands close together under the chest (index fingers and thumbs forming a diamond, or simply shoulder-width)."
        steps = listOf("Lower with elbows tucked close to your sides.", "Touch the chest to the hands.", "Press back to straight arms.")
        rom = "Chest to hands to straight arms."
        posture = listOf("Elbows tucked", "Straight body")
        mistakes = listOf("Elbows flaring", "Hips sagging")
        sets = 2..3; reps = 8..15; rest = 60
        easier = listOf("push_up"); alts = listOf("close_grip_bench_press", "cable_pushdown")
        stresses = setOf(Joint.WRIST, Joint.ELBOW)
    },

    exercise("dip", "Parallel Bar Dip", CH, HORIZONTAL_PUSH, P.DIP) {
        secondary = listOf(TRI, FD); equipment = setOf(DIP_STATION); difficulty = INTERMEDIATE; load = LoadType.WEIGHTED_BODYWEIGHT
        start = "Support yourself on straight arms on parallel bars, shoulders down away from the ears, slight forward lean."
        steps = listOf(
            "Lower by bending the elbows, leaning slightly forward.",
            "Stop when your upper arms are about parallel to the floor or when you feel a comfortable chest stretch.",
            "Press back up to straight arms."
        )
        rom = "Upper arms about parallel to the floor (no deeper than your shoulders tolerate) to straight arms."
        posture = listOf("Shoulders down and back", "Slight forward lean for chest emphasis", "Controlled descent")
        mistakes = listOf("Sinking too deep and letting the shoulders roll forward", "Shrugging the shoulders up to the ears", "Kipping")
        safety = listOf("Skip dips if they cause pain at the front of the shoulder – use a press instead.")
        sets = 3..3; reps = 6..12; rest = 120
        easier = listOf("assisted_dip"); alts = listOf("db_bench_press", "close_grip_bench_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("assisted_dip", "Assisted Dip (Machine or Band)", CH, HORIZONTAL_PUSH, P.DIP) {
        secondary = listOf(TRI, FD); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE
        start = "Kneel or stand on the assisted dip platform and grip the bars with straight arms. More weight on the stack means more help."
        steps = listOf("Lower until upper arms are about parallel to the floor.", "Press back up to straight arms.", "Reduce the assistance over time.")
        rom = "Upper arms about parallel to straight arms."
        posture = listOf("Shoulders down", "Slight forward lean")
        mistakes = listOf("Going too deep", "Bouncing on the platform")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("dip"); alts = listOf("machine_chest_press", "cable_pushdown")
        stresses = setOf(Joint.SHOULDER)
    },

    // ---------------------------------------------------------------- CHEST FLY
    exercise("db_fly", "Dumbbell Fly", CH, CHEST_FLY, P.FLY_LYING) {
        secondary = listOf(FD); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.07
        start = "Lie on a flat bench with dumbbells pressed over your chest, palms facing each other, elbows slightly bent."
        steps = listOf(
            "Keeping the slight elbow bend fixed, open your arms in a wide arc.",
            "Lower until you feel a stretch across the chest with the dumbbells around chest level.",
            "Hug the weights back up along the same arc."
        )
        rom = "From arms over the chest to a comfortable stretch at chest level – not deeper."
        posture = listOf("Fixed soft elbow angle", "Shoulder blades back", "Chest up")
        mistakes = listOf("Turning it into a press by bending the elbows", "Lowering too deep", "Going too heavy")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("cable_fly", "pec_deck")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("cable_fly", "Cable Fly", CH, CHEST_FLY, P.FLY_CABLE) {
        secondary = listOf(FD); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.08
        start = "Set both pulleys at shoulder height. Hold a handle in each hand and take a step forward in a split stance, arms open with a soft elbow bend."
        steps = listOf("Bring the handles together in a wide hugging arc in front of your chest.", "Squeeze for a second.", "Open the arms slowly back to a comfortable stretch.")
        rom = "From a chest stretch with hands in line with the shoulders to hands meeting in front."
        posture = listOf("Soft, fixed elbows", "Chest up", "Staggered stance for stability")
        mistakes = listOf("Pressing instead of hugging", "Letting the cables pull the arms too far back", "Leaning far forward")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("pec_deck", "db_fly")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("low_to_high_cable_fly", "Low-to-High Cable Fly", CH, CHEST_FLY, P.FLY_CABLE) {
        secondary = listOf(FD); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.06
        start = "Pulleys at the lowest setting. Handles in each hand, step forward, arms low at your sides with palms forward."
        steps = listOf("Sweep the handles up and together to upper-chest height.", "Squeeze the upper chest.", "Lower back along the same arc.")
        rom = "Low stretched position to hands meeting at upper-chest height."
        posture = listOf("Soft elbows", "Ribs down")
        mistakes = listOf("Shrugging the shoulders", "Turning it into a front raise")
        sets = 2..3; reps = 12..15; rest = 60
        alts = listOf("incline_db_press", "cable_fly")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("pec_deck", "Pec Deck (Machine Fly)", CH, CHEST_FLY, P.FLY_CABLE) {
        secondary = listOf(FD); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.25
        start = "Adjust the seat so the handles are at chest height. Back on the pad, hold the handles with slightly bent elbows."
        steps = listOf("Bring the handles together in front of your chest.", "Squeeze briefly.", "Return slowly to a comfortable stretch.")
        rom = "From a comfortable stretch to hands together."
        posture = listOf("Back on the pad", "Shoulders down")
        mistakes = listOf("Seat too low", "Letting the weight pull the arms behind the body")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("cable_fly", "db_fly")
        stresses = setOf(Joint.SHOULDER)
    },

    // ---------------------------------------------------------------- VERTICAL PUSH
    exercise("db_shoulder_press", "Seated Dumbbell Shoulder Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_SEATED) {
        secondary = listOf(SD, TRI); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.1
        start = "Sit on a bench set upright (80–90°). Dumbbells at shoulder height, palms forward or slightly facing in, forearms vertical."
        steps = listOf("Press the dumbbells up until the arms are straight overhead.", "Lower under control to about ear/chin level.", "Keep your back on the pad.")
        rom = "From dumbbells at ear/chin level to straight arms overhead."
        posture = listOf("Ribs down, no big arch", "Forearms vertical", "Head neutral")
        mistakes = listOf("Arching the lower back to press", "Elbows flared directly out to the sides", "Half reps at the top")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("machine_shoulder_press"); harder = listOf("overhead_press", "arnold_press")
        alts = listOf("machine_shoulder_press", "overhead_press", "landmine_press")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("overhead_press", "Barbell Overhead Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_STANDING) {
        secondary = listOf(SD, TRI, UB, AB); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.25
        start = "Unrack the bar at collarbone height. Grip just outside the shoulders, forearms vertical, feet hip-width, glutes and abs tight."
        steps = listOf(
            "Brace, move your head slightly back and press the bar straight up past your face.",
            "Once the bar passes your forehead, bring your head 'through' so the bar finishes over mid-foot.",
            "Lock out with the bar over the back of the neck/shoulders.",
            "Lower under control to the collarbones."
        )
        rom = "Collarbones to full lockout overhead."
        posture = listOf("Squeeze glutes – no leaning back", "Vertical bar path", "Wrists stacked over elbows")
        mistakes = listOf("Leaning back excessively", "Pressing the bar forward around the face", "Using leg drive (that's a push press)")
        sets = 3..4; reps = 5..8; rest = 150
        easier = listOf("db_shoulder_press"); harder = listOf("push_press")
        alts = listOf("db_shoulder_press", "machine_shoulder_press", "landmine_press")
        stresses = setOf(Joint.SHOULDER, Joint.LOWER_BACK, Joint.WRIST)
    },

    exercise("push_press", "Push Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_STANDING) {
        secondary = listOf(SD, TRI, QD, GL); equipment = setOf(BARBELL, SQUAT_RACK); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.3
        start = "Front rack position as for the overhead press, feet hip-width."
        steps = listOf(
            "Dip by bending the knees a few centimetres, keeping the torso vertical.",
            "Drive explosively up with the legs and continue the bar overhead with the arms.",
            "Lock out over mid-foot and lower to the shoulders, absorbing with the knees."
        )
        rom = "Short knee dip, then shoulders to full lockout."
        posture = listOf("Vertical dip – not a squat", "Heels stay down during the dip")
        mistakes = listOf("Dipping too deep or forward", "Pressing before the legs finish")
        sets = 3..4; reps = 3..6; rest = 150
        easier = listOf("overhead_press"); alts = listOf("overhead_press")
        stresses = setOf(Joint.SHOULDER, Joint.LOWER_BACK)
    },

    exercise("machine_shoulder_press", "Machine Shoulder Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_SEATED) {
        secondary = listOf(SD, TRI); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.25
        start = "Adjust the seat so the handles start at about shoulder level. Back against the pad."
        steps = listOf("Press the handles up until arms are straight.", "Lower slowly to shoulder level.")
        rom = "Shoulder level to straight arms."
        posture = listOf("Back on the pad", "Ribs down")
        mistakes = listOf("Seat too low (handles start below shoulders)", "Arching off the pad")
        sets = 3..3; reps = 8..12; rest = 90
        harder = listOf("db_shoulder_press"); alts = listOf("db_shoulder_press", "landmine_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("arnold_press", "Arnold Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_SEATED) {
        secondary = listOf(SD, TRI); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; load = LoadType.DUMBBELL; ratio = 0.08
        start = "Seated upright, dumbbells in front of the shoulders with palms facing you (top of a curl)."
        steps = listOf("Press up while rotating the palms to face forward.", "Finish with straight arms overhead.", "Reverse the rotation on the way down.")
        rom = "Palms-in at shoulder height to palms-forward overhead."
        posture = listOf("Back on the pad", "Smooth rotation")
        mistakes = listOf("Rushing the rotation", "Arching the back")
        sets = 3..3; reps = 8..12; rest = 90
        easier = listOf("db_shoulder_press"); alts = listOf("db_shoulder_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("landmine_press", "Half-Kneeling Landmine Press", FD, VERTICAL_PUSH, P.OVERHEAD_PRESS_STANDING) {
        secondary = listOf(CH, TRI, AB); equipment = setOf(BARBELL); difficulty = BEGINNER; load = LoadType.BARBELL; unilateral = true; ratio = 0.1
        start = "Wedge one end of a barbell into a landmine or corner. Half-kneel facing it and hold the free end at your shoulder on the same side as the down knee."
        steps = listOf("Brace and press the bar up and forward until the arm is straight.", "Lower back to the shoulder under control.", "Finish one side, then switch.")
        rom = "Shoulder to straight arm along the bar's arc."
        posture = listOf("Squeeze the glute of the down leg", "Ribs down")
        mistakes = listOf("Leaning back", "Rotating the torso")
        safety = listOf("A shoulder-friendly pressing option when overhead pressing is uncomfortable. Weight shown is the added plates on the bar end.")
        sets = 3..3; reps = 8..12; rest = 75
        harder = listOf("db_shoulder_press"); alts = listOf("machine_shoulder_press", "db_shoulder_press")
        stresses = emptySet()
    },

    exercise("pike_push_up", "Pike Push-Up", FD, VERTICAL_PUSH, P.PUSH_UP) {
        secondary = listOf(TRI, SD); equipment = setOf(BODYWEIGHT); difficulty = INTERMEDIATE; load = LoadType.BODYWEIGHT
        start = "Start in a push-up position, then walk your feet in and lift your hips high so your body forms an inverted V."
        steps = listOf("Bend the elbows to lower the top of your head towards the floor in front of your hands.", "Press back up to straight arms.")
        rom = "Head near the floor to straight arms."
        posture = listOf("Hips high", "Elbows track back, not out")
        mistakes = listOf("Hips dropping so it becomes a push-up", "Elbows flaring")
        sets = 3..3; reps = 6..12; rest = 75
        alts = listOf("db_shoulder_press", "landmine_press")
        stresses = setOf(Joint.SHOULDER, Joint.WRIST)
    },

    // ---------------------------------------------------------------- SHOULDER ISOLATION
    exercise("db_lateral_raise", "Dumbbell Lateral Raise", SD, SHOULDER_ABDUCTION, P.LATERAL_RAISE) {
        secondary = listOf(TRP); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.04
        start = "Stand tall with light dumbbells at your sides, palms facing in, slight bend in the elbows, slight forward lean."
        steps = listOf(
            "Raise the dumbbells out to the sides, leading with the elbows.",
            "Stop at about shoulder height.",
            "Lower slowly over 2–3 seconds."
        )
        rom = "From arms at the sides to about shoulder height."
        posture = listOf("Lead with the elbows", "Shoulders down away from the ears", "Torso still")
        mistakes = listOf("Swinging the weights up with the body", "Shrugging the traps", "Lifting far above shoulder height")
        sets = 3..4; reps = 12..20; rest = 60
        easier = listOf("band_lateral_raise"); harder = listOf("cable_lateral_raise")
        alts = listOf("cable_lateral_raise", "band_lateral_raise")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("cable_lateral_raise", "Cable Lateral Raise", SD, SHOULDER_ABDUCTION, P.LATERAL_RAISE) {
        secondary = listOf(TRP); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; unilateral = true; ratio = 0.03
        start = "Stand side-on to a low pulley, holding the handle with the far hand across the front of your body. Hold the machine with the other hand."
        steps = listOf("Raise the arm out to the side to shoulder height.", "Pause briefly.", "Lower slowly. Finish one side, then switch.")
        rom = "Hand across the body to shoulder height."
        posture = listOf("Torso still", "Lead with the elbow")
        mistakes = listOf("Leaning away to cheat", "Shrugging")
        sets = 3..3; reps = 12..20; rest = 45
        easier = listOf("db_lateral_raise"); alts = listOf("db_lateral_raise")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("band_lateral_raise", "Band Lateral Raise", SD, SHOULDER_ABDUCTION, P.LATERAL_RAISE) {
        equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND
        start = "Stand on the middle of a light band, holding one end in each hand at your sides."
        steps = listOf("Raise the arms out to the sides to shoulder height.", "Lower slowly against the band.")
        rom = "Arms at the sides to shoulder height."
        posture = listOf("Shoulders down", "Soft elbows")
        mistakes = listOf("Letting the band snap the arms down")
        sets = 2..3; reps = 15..25; rest = 45
        harder = listOf("db_lateral_raise"); alts = listOf("db_lateral_raise")
        stresses = emptySet()
    },

    exercise("db_front_raise", "Dumbbell Front Raise", FD, SHOULDER_FLEXION, P.FRONT_RAISE) {
        secondary = listOf(SD); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.05
        start = "Stand tall, dumbbells in front of your thighs, palms facing you or each other."
        steps = listOf("Raise the dumbbells in front of you to shoulder height.", "Lower under control.")
        rom = "Thighs to shoulder height."
        posture = listOf("No swinging", "Ribs down")
        mistakes = listOf("Leaning back to lift", "Lifting above eye level")
        safety = listOf("Front delts already get a lot of work from pressing; this is optional extra volume.")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_shoulder_press")
        stresses = setOf(Joint.SHOULDER)
    },

    // ---------------------------------------------------------------- TRICEPS
    exercise("cable_pushdown", "Cable Triceps Pushdown", TRI, ELBOW_EXTENSION, P.TRICEP_PUSHDOWN) {
        equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.2
        start = "Attach a rope or straight bar to a high pulley. Stand tall, elbows pinned at your sides, forearms about parallel to the floor."
        steps = listOf("Push the handle down until your arms are fully straight.", "With a rope, spread the ends apart at the bottom.", "Return slowly until forearms are just above parallel.")
        rom = "Forearms about parallel to full elbow extension."
        posture = listOf("Elbows fixed at the sides", "Slight forward lean", "Wrists straight")
        mistakes = listOf("Elbows drifting forward", "Leaning over the handle to push with bodyweight", "Short reps")
        sets = 3..3; reps = 10..15; rest = 60
        easier = listOf("band_pushdown"); harder = listOf("overhead_cable_extension")
        alts = listOf("overhead_cable_extension", "db_overhead_extension", "diamond_push_up")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("band_pushdown", "Band Triceps Pushdown", TRI, ELBOW_EXTENSION, P.TRICEP_PUSHDOWN) {
        equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND
        start = "Anchor a band overhead (door anchor or bar). Hold the ends with elbows at your sides."
        steps = listOf("Push down to straight arms.", "Return slowly.")
        rom = "Forearms parallel to straight arms."
        posture = listOf("Elbows fixed at the sides")
        mistakes = listOf("Elbows moving forward")
        sets = 2..3; reps = 15..25; rest = 45
        harder = listOf("cable_pushdown"); alts = listOf("cable_pushdown")
        stresses = emptySet()
    },

    exercise("overhead_cable_extension", "Overhead Cable Triceps Extension", TRI, ELBOW_EXTENSION, P.OVERHEAD_TRICEP_EXTENSION) {
        equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.15
        start = "Attach a rope to a pulley at about chest height. Face away, rope behind your head, split stance, upper arms beside your head."
        steps = listOf("Extend your elbows to push the rope forward and up until arms are straight.", "Return slowly into a deep triceps stretch behind your head.")
        rom = "Deep stretch behind the head to straight arms."
        posture = listOf("Upper arms stay still", "Ribs down")
        mistakes = listOf("Elbows flaring wide", "Arching the lower back")
        sets = 3..3; reps = 10..15; rest = 60
        easier = listOf("db_overhead_extension"); alts = listOf("db_overhead_extension", "ez_skull_crusher")
        stresses = setOf(Joint.ELBOW, Joint.SHOULDER)
    },

    exercise("db_overhead_extension", "Dumbbell Overhead Triceps Extension", TRI, ELBOW_EXTENSION, P.OVERHEAD_TRICEP_EXTENSION) {
        equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.12
        start = "Sit upright on a bench holding one dumbbell with both hands cupped under the top plate, arms straight overhead."
        steps = listOf("Lower the dumbbell behind your head by bending the elbows.", "Go to a comfortable stretch.", "Extend back to straight arms.")
        rom = "Deep stretch behind the head to straight arms."
        posture = listOf("Elbows point forward/up", "Back supported")
        mistakes = listOf("Elbows flaring out", "Arching the back")
        sets = 3..3; reps = 10..15; rest = 60
        harder = listOf("overhead_cable_extension"); alts = listOf("overhead_cable_extension", "ez_skull_crusher")
        stresses = setOf(Joint.ELBOW, Joint.SHOULDER)
    },

    exercise("ez_skull_crusher", "EZ-Bar Skull Crusher", TRI, ELBOW_EXTENSION, P.SKULL_CRUSHER) {
        equipment = setOf(EZ_BAR, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.15
        start = "Lie on a flat bench holding an EZ bar with a narrow grip, arms straight over your shoulders, then tilt the arms slightly back toward your head."
        steps = listOf("Bend the elbows to lower the bar to just behind your forehead.", "Keep the upper arms still.", "Extend to straight arms.")
        rom = "Bar just behind the head to straight arms."
        posture = listOf("Upper arms angled slightly back", "Elbows narrow")
        mistakes = listOf("Elbows flaring", "Moving the upper arms so it becomes a pullover", "Going too heavy too soon")
        safety = listOf("Control the bar – it travels toward your head. Stop if your elbows ache.")
        sets = 3..3; reps = 8..12; rest = 75
        easier = listOf("db_overhead_extension"); alts = listOf("overhead_cable_extension", "close_grip_bench_press")
        stresses = setOf(Joint.ELBOW)
    }
)
