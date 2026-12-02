package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.model.Difficulty.*
import com.rithik.ironpath.domain.model.Equipment.*
import com.rithik.ironpath.domain.model.ExerciseKind.ISOLATION
import com.rithik.ironpath.domain.model.MovementPattern.*
import com.rithik.ironpath.domain.model.PoseTemplate as P

internal val pullExercises: List<Exercise> = listOf(

    // ---------------------------------------------------------------- VERTICAL PULL
    exercise("lat_pulldown", "Lat Pulldown", LAT, VERTICAL_PULL, P.LAT_PULLDOWN) {
        secondary = listOf(BI, UB, RD); equipment = setOf(CABLE); difficulty = BEGINNER; load = LoadType.CABLE; ratio = 0.45
        start = "Sit with thighs snug under the pads. Grip the bar slightly wider than shoulders, palms forward, arms straight and shoulders stretched up."
        steps = listOf(
            "Pull your shoulder blades down first, then drive the elbows down to your sides.",
            "Bring the bar to your upper chest while leaning back only slightly.",
            "Squeeze the lats for a moment.",
            "Return slowly until the arms are straight and the lats are stretched."
        )
        rom = "From full stretch overhead to bar at upper chest."
        posture = listOf("Chest up, slight lean back (10–20°)", "Elbows drive down, not back", "Neck neutral")
        mistakes = listOf("Leaning far back and rowing the weight", "Pulling behind the neck", "Cutting the stretch at the top", "Using momentum")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("band_pulldown"); harder = listOf("pull_up")
        alts = listOf("assisted_pull_up", "pull_up", "close_grip_pulldown")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("close_grip_pulldown", "Close-Grip (Neutral) Pulldown", LAT, VERTICAL_PULL, P.LAT_PULLDOWN) {
        secondary = listOf(BI, UB); equipment = setOf(CABLE); difficulty = BEGINNER; load = LoadType.CABLE; ratio = 0.45
        start = "Attach a close neutral-grip (V) handle. Sit with thighs under the pads and arms straight."
        steps = listOf("Pull the handle to your upper chest, elbows driving down close to the body.", "Squeeze, then return slowly to a full stretch.")
        rom = "Full stretch to handle at upper chest."
        posture = listOf("Slight lean back", "Elbows close to the sides")
        mistakes = listOf("Rocking the torso", "Short range")
        sets = 3..3; reps = 8..12; rest = 90
        alts = listOf("lat_pulldown", "chin_up")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("band_pulldown", "Kneeling Band Pulldown", LAT, VERTICAL_PULL, P.LAT_PULLDOWN) {
        secondary = listOf(BI, UB); equipment = setOf(BAND); difficulty = BEGINNER; load = LoadType.BAND
        start = "Anchor a band high (bar or door anchor). Kneel facing it, holding the ends with straight arms overhead."
        steps = listOf("Pull the elbows down to your sides.", "Squeeze the lats.", "Return slowly.")
        rom = "Arms overhead to elbows at the sides."
        posture = listOf("Tall torso", "Shoulders down")
        mistakes = listOf("Leaning back to row")
        sets = 2..3; reps = 12..20; rest = 60
        harder = listOf("lat_pulldown"); alts = listOf("lat_pulldown")
        stresses = emptySet()
    },

    exercise("assisted_pull_up", "Assisted Pull-Up (Machine or Band)", LAT, VERTICAL_PULL, P.PULL_UP) {
        secondary = listOf(BI, UB, RD); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE
        start = "Kneel on the assisted pull-up pad (or loop a band over the bar under your knee/foot). Grip slightly wider than shoulders."
        steps = listOf("Pull the shoulder blades down, then pull until your chin clears the bar.", "Lower slowly to straight arms.", "Use less assistance over the weeks.")
        rom = "Dead hang to chin over the bar."
        posture = listOf("Chest up", "No kipping")
        mistakes = listOf("Half reps", "Too much assistance so the set is trivial")
        safety = listOf("The machine weight here is the assistance – a lower number means harder.")
        sets = 3..3; reps = 6..10; rest = 90
        easier = listOf("lat_pulldown"); harder = listOf("pull_up", "chin_up")
        alts = listOf("lat_pulldown", "band_pulldown")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("pull_up", "Pull-Up", LAT, VERTICAL_PULL, P.PULL_UP) {
        secondary = listOf(BI, UB, RD, FA); equipment = setOf(PULL_UP_BAR); difficulty = INTERMEDIATE; load = LoadType.WEIGHTED_BODYWEIGHT
        start = "Hang from the bar with an overhand grip slightly wider than shoulders, arms straight, legs together or crossed."
        steps = listOf(
            "Depress the shoulder blades, then pull the elbows down towards your ribs.",
            "Pull until the chin clears the bar.",
            "Lower under control to a full dead hang."
        )
        rom = "Full dead hang to chin over the bar."
        posture = listOf("Chest up toward the bar", "Ribs down, minimal swing", "Full range each rep")
        mistakes = listOf("Kipping or swinging", "Half reps from a bent-arm start", "Shrugging at the top")
        sets = 3..4; reps = 5..10; rest = 120
        easier = listOf("assisted_pull_up", "lat_pulldown"); harder = listOf("weighted_pull_up")
        alts = listOf("lat_pulldown", "chin_up", "assisted_pull_up")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("chin_up", "Chin-Up", LAT, VERTICAL_PULL, P.PULL_UP) {
        secondary = listOf(BI, UB, FA); equipment = setOf(PULL_UP_BAR); difficulty = INTERMEDIATE; load = LoadType.WEIGHTED_BODYWEIGHT
        start = "Hang from the bar with an underhand grip about shoulder-width, arms straight."
        steps = listOf("Pull until the chin clears the bar, driving the elbows down.", "Lower slowly to a full hang.")
        rom = "Dead hang to chin over the bar."
        posture = listOf("Chest up", "No swinging")
        mistakes = listOf("Half reps", "Kipping")
        sets = 3..4; reps = 5..10; rest = 120
        easier = listOf("assisted_pull_up"); harder = listOf("weighted_pull_up")
        alts = listOf("close_grip_pulldown", "pull_up")
        stresses = setOf(Joint.ELBOW, Joint.SHOULDER)
    },

    exercise("weighted_pull_up", "Weighted Pull-Up", LAT, VERTICAL_PULL, P.PULL_UP) {
        secondary = listOf(BI, UB, RD, FA); equipment = setOf(PULL_UP_BAR, DUMBBELL); difficulty = ADVANCED; load = LoadType.WEIGHTED_BODYWEIGHT
        start = "Attach weight with a dip belt or hold a dumbbell between your feet. Hang with an overhand grip."
        steps = listOf("Pull with strict form until the chin clears the bar.", "Lower under control to a full hang.")
        rom = "Dead hang to chin over the bar."
        posture = listOf("Strict, no kipping", "Full range")
        mistakes = listOf("Adding weight before 3 × 10 strict bodyweight reps", "Shortening the range")
        sets = 3..4; reps = 4..8; rest = 150
        easier = listOf("pull_up"); alts = listOf("pull_up", "lat_pulldown")
        stresses = setOf(Joint.SHOULDER, Joint.ELBOW)
    },

    exercise("straight_arm_pulldown", "Straight-Arm Cable Pulldown", LAT, LAT_ISOLATION, P.STRAIGHT_ARM_PULLDOWN) {
        secondary = listOf(TRI); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.15
        start = "Face a high pulley with a straight bar or rope. Step back and hinge slightly, arms straight in front at head height."
        steps = listOf("Keeping the arms straight, sweep the bar down in an arc to your thighs.", "Squeeze the lats.", "Return slowly to the stretched position.")
        rom = "Arms at head height to hands at the thighs."
        posture = listOf("Elbows soft but fixed", "Torso still", "Shoulders down")
        mistakes = listOf("Bending the elbows into a pushdown", "Rocking the torso")
        sets = 2..3; reps = 12..15; rest = 60
        alts = listOf("lat_pulldown")
        stresses = setOf(Joint.SHOULDER)
    },

    // ---------------------------------------------------------------- HORIZONTAL PULL
    exercise("db_one_arm_row", "One-Arm Dumbbell Row", LAT, HORIZONTAL_PULL, P.ROW_ONE_ARM) {
        secondary = listOf(UB, RD, BI); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; unilateral = true; ratio = 0.18
        start = "Place one knee and the same-side hand on a flat bench, back flat and roughly parallel to the floor. Hold a dumbbell in the other hand, arm straight."
        steps = listOf(
            "Pull the dumbbell towards your hip, driving the elbow back and up.",
            "Squeeze the back muscles at the top.",
            "Lower until the arm is straight and the shoulder blade stretches forward.",
            "Finish one side, then switch."
        )
        rom = "Straight arm with a stretch to dumbbell at the hip."
        posture = listOf("Flat back", "Shoulders square to the floor", "Elbow travels towards the hip")
        mistakes = listOf("Twisting the torso to heave the weight", "Shrugging up to the ear", "Short range")
        sets = 3..3; reps = 8..12; rest = 75
        easier = listOf("band_row"); harder = listOf("barbell_row")
        alts = listOf("chest_supported_db_row", "seated_cable_row", "machine_row")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("chest_supported_db_row", "Chest-Supported Dumbbell Row", UB, HORIZONTAL_PULL, P.ROW_CHEST_SUPPORTED) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(DUMBBELL, BENCH); difficulty = BEGINNER; load = LoadType.DUMBBELL; ratio = 0.15
        start = "Set a bench to about 30°. Lie face-down with your chest on the pad and a dumbbell in each hand hanging straight down."
        steps = listOf("Row both dumbbells up, driving the elbows back.", "Squeeze the shoulder blades together.", "Lower to a full stretch.")
        rom = "Straight arms to elbows behind the torso."
        posture = listOf("Chest stays on the pad", "Neck neutral")
        mistakes = listOf("Lifting the chest off the pad", "Shrugging")
        safety = listOf("Spares the lower back – a good row choice the day before heavy hinging.")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("machine_row"); alts = listOf("seated_cable_row", "db_one_arm_row", "machine_row")
        stresses = emptySet()
    },

    exercise("seated_cable_row", "Seated Cable Row", UB, HORIZONTAL_PULL, P.ROW_SEATED_CABLE) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(CABLE); difficulty = BEGINNER; load = LoadType.CABLE; ratio = 0.4
        start = "Sit with feet on the platform, knees slightly bent, holding a V-handle with straight arms and a tall torso."
        steps = listOf(
            "Pull the handle to your lower ribs, driving the elbows back.",
            "Squeeze the shoulder blades together without leaning back.",
            "Return until the arms are straight and the shoulder blades reach forward."
        )
        rom = "Arms straight with shoulders reaching forward to handle at the lower ribs."
        posture = listOf("Torso nearly upright and still", "Chest up", "Elbows close")
        mistakes = listOf("Rocking back and forth with the torso", "Rounding the lower back", "Shrugging")
        sets = 3..4; reps = 8..12; rest = 90
        easier = listOf("band_row"); alts = listOf("machine_row", "chest_supported_db_row", "db_one_arm_row")
        stresses = emptySet()
    },

    exercise("machine_row", "Machine Row", UB, HORIZONTAL_PULL, P.ROW_SEATED_CABLE) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(MACHINE); difficulty = BEGINNER; load = LoadType.MACHINE; ratio = 0.4
        start = "Adjust the chest pad so you can just reach the handles with straight arms. Chest against the pad."
        steps = listOf("Row the handles back, squeezing the shoulder blades.", "Return slowly to a full stretch.")
        rom = "Full stretch to elbows behind the torso."
        posture = listOf("Chest on the pad", "Shoulders down")
        mistakes = listOf("Leaning back off the pad", "Short reps")
        sets = 3..3; reps = 8..12; rest = 90
        alts = listOf("seated_cable_row", "chest_supported_db_row")
        stresses = emptySet()
    },

    exercise("barbell_row", "Barbell Bent-Over Row", UB, HORIZONTAL_PULL, P.ROW_BENT_OVER) {
        secondary = listOf(LAT, RD, BI, LB); equipment = setOf(BARBELL); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.4
        start = "Hold the bar with an overhand grip just wider than shoulders. Hinge until the torso is about 30–45° from horizontal, knees soft, back flat."
        steps = listOf("Brace and pull the bar to your lower chest/upper belly.", "Squeeze the back at the top.", "Lower to straight arms without changing the torso angle.")
        rom = "Straight arms to bar touching the torso."
        posture = listOf("Neutral spine", "Torso angle fixed", "Elbows about 45° from the body")
        mistakes = listOf("Standing up more each rep to cheat", "Rounding the back", "Jerking the weight")
        safety = listOf("Demands lower-back endurance; avoid programming it right before heavy deadlifts.")
        sets = 3..4; reps = 6..10; rest = 120
        easier = listOf("chest_supported_db_row"); harder = listOf("pendlay_row")
        alts = listOf("t_bar_row", "chest_supported_db_row", "seated_cable_row")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("pendlay_row", "Pendlay Row", UB, HORIZONTAL_PULL, P.ROW_BENT_OVER) {
        secondary = listOf(LAT, RD, BI, LB); equipment = setOf(BARBELL); difficulty = ADVANCED; load = LoadType.BARBELL; ratio = 0.4
        start = "Bar on the floor. Hinge until the torso is near horizontal, back flat, grip just wider than shoulders."
        steps = listOf("Explosively row the bar from the floor to the lower chest.", "Return it to the floor and reset each rep.")
        rom = "Floor to torso, dead stop each rep."
        posture = listOf("Torso near horizontal and still", "Flat back")
        mistakes = listOf("Torso lifting during the pull", "Bouncing off the floor")
        sets = 3..4; reps = 5..8; rest = 120
        easier = listOf("barbell_row"); alts = listOf("barbell_row", "t_bar_row")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("t_bar_row", "T-Bar Row", UB, HORIZONTAL_PULL, P.ROW_BENT_OVER) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(BARBELL); difficulty = INTERMEDIATE; load = LoadType.BARBELL; ratio = 0.3
        start = "Straddle a landmine barbell or T-bar machine, hinge with a flat back and grip the handle."
        steps = listOf("Row the handle to your chest.", "Squeeze and lower to straight arms.")
        rom = "Straight arms to handle at the chest."
        posture = listOf("Flat back", "Fixed torso angle")
        mistakes = listOf("Standing up to cheat", "Rounding the back")
        safety = listOf("Weight shown is the added plates.")
        sets = 3..4; reps = 8..12; rest = 120
        alts = listOf("barbell_row", "chest_supported_db_row")
        stresses = setOf(Joint.LOWER_BACK)
    },

    exercise("inverted_row", "Inverted Row", UB, HORIZONTAL_PULL, P.INVERTED_ROW) {
        secondary = listOf(LAT, RD, BI); equipment = setOf(SMITH); difficulty = BEGINNER; load = LoadType.BODYWEIGHT
        start = "Set a Smith or rack bar at hip height. Lie under it, grip just wider than shoulders, heels on the floor, body straight."
        steps = listOf("Pull your chest to the bar keeping the body rigid.", "Lower to straight arms.")
        rom = "Straight arms to chest at the bar."
        posture = listOf("Straight line from heels to head", "Squeeze glutes")
        mistakes = listOf("Hips sagging", "Short range")
        safety = listOf("Make the bar higher to make it easier; feet on a bench makes it harder.")
        sets = 3..3; reps = 8..15; rest = 75
        easier = listOf("band_row"); harder = listOf("barbell_row")
        alts = listOf("seated_cable_row", "db_one_arm_row")
        stresses = emptySet()
    },

    exercise("band_row", "Band Row", UB, HORIZONTAL_PULL, P.ROW_SEATED_CABLE) {
        secondary = listOf(LAT, BI); equipment = setOf(BAND); difficulty = BEGINNER; load = LoadType.BAND
        start = "Sit with legs straight and the band looped around your feet, or anchor it at chest height. Hold the ends."
        steps = listOf("Row the hands to your ribs, squeezing the shoulder blades.", "Return slowly.")
        rom = "Straight arms to hands at the ribs."
        posture = listOf("Tall torso")
        mistakes = listOf("Leaning back")
        sets = 2..3; reps = 15..20; rest = 60
        harder = listOf("seated_cable_row"); alts = listOf("seated_cable_row")
        stresses = emptySet()
    },

    // ---------------------------------------------------------------- REAR DELTS / TRAPS
    exercise("face_pull", "Cable Face Pull", RD, REAR_DELT, P.FACE_PULL) {
        secondary = listOf(UB, TRP); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.15
        start = "Set a rope at upper-chest to face height. Grip the rope with palms facing down or in, step back until the arms are straight."
        steps = listOf("Pull the rope towards your face, separating the ends.", "Finish with elbows high and hands beside the ears, as if showing your biceps.", "Return slowly.")
        rom = "Straight arms to hands beside the ears."
        posture = listOf("Elbows at or above shoulder height", "Ribs down, no leaning back")
        mistakes = listOf("Turning it into a row with low elbows", "Leaning back with the body")
        sets = 2..3; reps = 12..20; rest = 60
        alts = listOf("reverse_pec_deck", "band_pull_apart", "rear_delt_raise")
        stresses = emptySet()
    },

    exercise("reverse_pec_deck", "Reverse Pec Deck", RD, REAR_DELT, P.REAR_DELT_FLY) {
        secondary = listOf(UB); equipment = setOf(MACHINE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.MACHINE; ratio = 0.15
        start = "Sit facing the pec deck pad, handles at shoulder height, arms straight in front."
        steps = listOf("Sweep the arms out and back in a wide arc.", "Pause when the arms are in line with the body.", "Return slowly.")
        rom = "Hands in front to arms in line with the torso."
        posture = listOf("Chest on the pad", "Soft elbows", "Shoulders down")
        mistakes = listOf("Squeezing the shoulder blades hard so the traps take over", "Swinging")
        sets = 2..3; reps = 12..20; rest = 60
        alts = listOf("face_pull", "rear_delt_raise")
        stresses = emptySet()
    },

    exercise("rear_delt_raise", "Bent-Over Dumbbell Rear Delt Raise", RD, REAR_DELT, P.REAR_DELT_FLY) {
        secondary = listOf(UB); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.03
        start = "Hinge forward until the torso is near horizontal (or lie chest-down on an incline bench). Dumbbells hang under the shoulders."
        steps = listOf("Raise the dumbbells out to the sides with soft elbows.", "Stop when the arms are in line with the body.", "Lower slowly.")
        rom = "Hanging to arms level with the torso."
        posture = listOf("Flat back", "Lead with the back of the hands")
        mistakes = listOf("Using momentum", "Pulling the shoulder blades together and turning it into a row")
        sets = 2..3; reps = 12..20; rest = 60
        alts = listOf("reverse_pec_deck", "face_pull", "band_pull_apart")
        stresses = emptySet()
    },

    exercise("band_pull_apart", "Band Pull-Apart", RD, REAR_DELT, P.REAR_DELT_FLY) {
        secondary = listOf(UB); equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND
        start = "Stand tall holding a light band in front of you at shoulder height, hands shoulder-width apart."
        steps = listOf("Pull the band apart by moving the hands out to the sides.", "Touch the band to your chest.", "Return slowly.")
        rom = "Hands in front to arms out to the sides."
        posture = listOf("Ribs down", "Shoulders down")
        mistakes = listOf("Arching the back", "Shrugging")
        sets = 2..3; reps = 15..25; rest = 45
        harder = listOf("face_pull"); alts = listOf("face_pull", "rear_delt_raise")
        stresses = emptySet()
    },

    exercise("db_shrug", "Dumbbell Shrug", TRP, SHRUG, P.SHRUG) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.25
        start = "Stand tall with heavy dumbbells at your sides, arms straight."
        steps = listOf("Lift the shoulders straight up toward the ears.", "Pause for a second at the top.", "Lower fully.")
        rom = "Shoulders fully depressed to fully elevated."
        posture = listOf("Straight up and down – no rolling", "Arms stay straight")
        mistakes = listOf("Rolling the shoulders", "Bending the elbows", "Tiny reps")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("barbell_shrug", "farmer_carry")
        stresses = setOf(Joint.NECK)
    },

    exercise("barbell_shrug", "Barbell Shrug", TRP, SHRUG, P.SHRUG) {
        secondary = listOf(FA); equipment = setOf(BARBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.5
        start = "Hold a barbell in front of your thighs with a shoulder-width overhand grip."
        steps = listOf("Shrug straight up.", "Pause at the top.", "Lower fully.")
        rom = "Full depression to full elevation."
        posture = listOf("Tall posture", "Straight arms")
        mistakes = listOf("Rolling the shoulders", "Using leg drive")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_shrug")
        stresses = setOf(Joint.NECK)
    },

    exercise("farmer_carry", "Farmer's Carry", FA, CARRY, P.CARRY) {
        secondary = listOf(TRP, AB, OBL, GL); equipment = setOf(DUMBBELL); difficulty = BEGINNER; load = LoadType.DUMBBELL; timed = true; ratio = 0.3
        start = "Deadlift a heavy dumbbell (or kettlebell) in each hand to standing. Stand tall, shoulders down."
        steps = listOf("Walk with short, controlled steps for the target time.", "Keep the torso upright and the weights still.", "Set the weights down with a flat back.")
        rom = "Walking hold for the prescribed seconds."
        posture = listOf("Tall posture", "Shoulders down and back", "Braced core")
        mistakes = listOf("Leaning to one side", "Shrugging", "Rounding the back when picking up the weights")
        sets = 2..3; reps = 30..45; rest = 90
        alts = listOf("suitcase_carry", "db_shrug")
        stresses = setOf(Joint.LOWER_BACK)
    },

    // ---------------------------------------------------------------- BICEPS
    exercise("db_curl", "Dumbbell Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.08
        start = "Stand tall with dumbbells at your sides, palms facing forward, elbows at your sides."
        steps = listOf("Curl the dumbbells up without moving the upper arms.", "Squeeze the biceps at the top.", "Lower slowly to full extension.")
        rom = "Full elbow extension to full flexion."
        posture = listOf("Elbows pinned to the sides", "No swinging", "Wrists neutral")
        mistakes = listOf("Swinging the torso", "Elbows drifting forward", "Not straightening the arms at the bottom")
        sets = 3..3; reps = 8..15; rest = 60
        easier = listOf("band_curl"); harder = listOf("incline_db_curl")
        alts = listOf("ez_bar_curl", "cable_curl", "hammer_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("ez_bar_curl", "EZ-Bar Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(EZ_BAR); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.18
        start = "Hold an EZ bar on the angled grips, arms straight, elbows at your sides."
        steps = listOf("Curl the bar up to your upper chest.", "Squeeze.", "Lower slowly to straight arms.")
        rom = "Full extension to full flexion."
        posture = listOf("Elbows fixed", "Tall torso")
        mistakes = listOf("Leaning back to lift", "Partial reps")
        sets = 3..3; reps = 8..12; rest = 75
        alts = listOf("db_curl", "cable_curl", "barbell_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("barbell_curl", "Barbell Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(BARBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.2
        start = "Hold a straight bar with a shoulder-width underhand grip, arms straight."
        steps = listOf("Curl up while keeping the elbows still.", "Lower slowly.")
        rom = "Full extension to full flexion."
        posture = listOf("Elbows fixed", "No body swing")
        mistakes = listOf("Swinging", "Wrists curled back")
        safety = listOf("Use an EZ bar if the straight bar bothers your wrists.")
        sets = 3..3; reps = 8..12; rest = 75
        alts = listOf("ez_bar_curl", "db_curl")
        stresses = setOf(Joint.ELBOW, Joint.WRIST)
    },

    exercise("hammer_curl", "Hammer Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.09
        start = "Stand with dumbbells at your sides, palms facing each other."
        steps = listOf("Curl the dumbbells up keeping palms facing in.", "Lower under control.")
        rom = "Full extension to full flexion."
        posture = listOf("Neutral grip throughout", "Elbows at the sides")
        mistakes = listOf("Swinging", "Elbows drifting forward")
        sets = 3..3; reps = 8..12; rest = 60
        alts = listOf("db_curl", "cable_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("incline_db_curl", "Incline Dumbbell Curl", BI, ELBOW_FLEXION, P.CURL_INCLINE) {
        secondary = listOf(FA); equipment = setOf(DUMBBELL, BENCH); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; ratio = 0.06
        start = "Sit back on a bench set to about 45–60°, arms hanging straight down behind the torso line, palms forward."
        steps = listOf("Curl the dumbbells up without bringing the elbows forward.", "Lower slowly into the full stretch.")
        rom = "Full stretch with arms behind the body to full flexion."
        posture = listOf("Head and back on the bench", "Upper arms vertical")
        mistakes = listOf("Elbows swinging forward", "Going too heavy – the stretched position is demanding")
        sets = 2..3; reps = 8..12; rest = 60
        easier = listOf("db_curl"); alts = listOf("cable_curl", "db_curl")
        stresses = setOf(Joint.ELBOW, Joint.SHOULDER)
    },

    exercise("preacher_curl", "Preacher Curl", BI, ELBOW_FLEXION, P.CURL_PREACHER) {
        secondary = listOf(FA); equipment = setOf(EZ_BAR, BENCH); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BARBELL; ratio = 0.12
        start = "Sit at a preacher bench with the back of your upper arms flat on the pad, holding an EZ bar (or machine handles) with arms nearly straight."
        steps = listOf("Curl the bar up until the forearms are near vertical.", "Lower slowly until the arms are almost straight.")
        rom = "Almost straight arms to forearms vertical."
        posture = listOf("Armpits snug on the top of the pad", "Upper arms stay on the pad")
        mistakes = listOf("Dropping into a hard lockout at the bottom", "Lifting the elbows off the pad")
        safety = listOf("Control the bottom of each rep – a fast drop into lockout stresses the elbow.")
        sets = 2..3; reps = 8..12; rest = 60
        alts = listOf("cable_curl", "db_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("cable_curl", "Cable Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.15
        start = "Attach a straight or EZ bar to a low pulley. Stand tall, arms straight, elbows at your sides."
        steps = listOf("Curl the bar up.", "Squeeze at the top.", "Lower slowly.")
        rom = "Full extension to full flexion."
        posture = listOf("Elbows fixed", "Tall stance")
        mistakes = listOf("Leaning back", "Elbows moving forward")
        sets = 2..3; reps = 10..15; rest = 60
        alts = listOf("db_curl", "ez_bar_curl")
        stresses = setOf(Joint.ELBOW)
    },

    exercise("bayesian_cable_curl", "Bayesian Cable Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(CABLE); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.CABLE; unilateral = true; ratio = 0.06
        start = "Set a pulley low with a single handle. Face away from the stack and step forward so the arm is pulled slightly behind your body."
        steps = listOf("Curl the handle forward and up while the upper arm stays behind the torso.", "Lower slowly into the stretch.", "Finish one side, then switch.")
        rom = "Stretched with the arm behind the body to full flexion."
        posture = listOf("Staggered stance", "Upper arm stays back")
        mistakes = listOf("Bringing the elbow forward", "Leaning forward to reduce the stretch")
        sets = 2..3; reps = 10..15; rest = 45
        easier = listOf("cable_curl"); alts = listOf("incline_db_curl", "cable_curl")
        stresses = setOf(Joint.ELBOW, Joint.SHOULDER)
    },

    exercise("band_curl", "Band Curl", BI, ELBOW_FLEXION, P.CURL_STANDING) {
        secondary = listOf(FA); equipment = setOf(BAND); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BAND
        start = "Stand on the middle of a band, holding the ends with palms forward."
        steps = listOf("Curl the hands up.", "Lower slowly against the band.")
        rom = "Full extension to full flexion."
        posture = listOf("Elbows at the sides")
        mistakes = listOf("Swinging")
        sets = 2..3; reps = 15..25; rest = 45
        harder = listOf("db_curl"); alts = listOf("db_curl")
        stresses = emptySet()
    }
)
