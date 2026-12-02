package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.model.Difficulty.*
import com.rithik.ironpath.domain.model.Equipment.*
import com.rithik.ironpath.domain.model.ExerciseKind.ISOLATION
import com.rithik.ironpath.domain.model.MovementPattern.*
import com.rithik.ironpath.domain.model.PoseTemplate as P

internal val coreExercises: List<Exercise> = listOf(

    exercise("plank", "Front Plank", AB, CORE_ANTI_EXTENSION, P.PLANK) {
        secondary = listOf(OBL, GL); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT; timed = true
        start = "Forearms on the floor, elbows under the shoulders, legs straight and feet hip-width."
        steps = listOf("Lift your hips so the body forms a straight line from head to heels.", "Tuck the ribs down and squeeze the glutes.", "Hold for the target time while breathing.")
        rom = "Isometric hold in a straight line."
        posture = listOf("Ribs down, glutes squeezed", "Neck neutral", "Elbows under shoulders")
        mistakes = listOf("Hips sagging toward the floor", "Hips piked high", "Holding the breath")
        sets = 2..3; reps = 20..45; rest = 45
        harder = listOf("long_lever_plank", "ab_wheel_rollout"); alts = listOf("dead_bug", "ab_wheel_rollout")
        stresses = emptySet()
    },

    exercise("long_lever_plank", "Long-Lever Plank (RKC Plank)", AB, CORE_ANTI_EXTENSION, P.PLANK) {
        secondary = listOf(OBL, GL); equipment = setOf(BODYWEIGHT); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BODYWEIGHT; timed = true
        start = "Plank position with the elbows slightly in front of the shoulders."
        steps = listOf("Squeeze glutes and quads hard and pull the elbows toward the toes without moving them.", "Hold with maximal full-body tension.")
        rom = "Isometric hold."
        posture = listOf("Pelvis tucked", "Maximal tension")
        mistakes = listOf("Sagging hips", "Relaxing the glutes")
        sets = 3..3; reps = 10..20; rest = 60
        easier = listOf("plank"); alts = listOf("ab_wheel_rollout", "dead_bug")
        stresses = emptySet()
    },

    exercise("side_plank", "Side Plank", OBL, CORE_ANTI_LATERAL, P.SIDE_PLANK) {
        secondary = listOf(ABD, AB); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT; timed = true
        start = "Lie on your side, elbow under the shoulder, feet stacked (or knees bent for an easier version)."
        steps = listOf("Lift the hips until the body is straight.", "Hold, then switch sides.")
        rom = "Isometric hold in a straight line."
        posture = listOf("Hips stacked and lifted", "Elbow under the shoulder")
        mistakes = listOf("Hips sagging", "Rolling forward")
        sets = 2..3; reps = 20..40; rest = 45
        harder = listOf("copenhagen_plank"); alts = listOf("suitcase_carry", "pallof_press")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("dead_bug", "Dead Bug", AB, CORE_ANTI_EXTENSION, P.DEAD_BUG) {
        secondary = listOf(OBL); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT; unilateral = true
        start = "Lie on your back, arms pointing to the ceiling, hips and knees bent to 90°. Press your lower back gently into the floor."
        steps = listOf("Slowly extend one arm overhead and the opposite leg out straight.", "Stop just before your lower back lifts.", "Return and switch sides.")
        rom = "As far as you can reach while the lower back stays flat."
        posture = listOf("Lower back flat on the floor", "Slow, controlled movement")
        mistakes = listOf("Lower back arching off the floor", "Moving too fast")
        sets = 2..3; reps = 8..12; rest = 45
        harder = listOf("ab_wheel_rollout"); alts = listOf("plank", "bird_dog")
        stresses = emptySet()
    },

    exercise("bird_dog", "Bird Dog", LB, CORE_ANTI_ROTATION, P.BIRD_DOG) {
        secondary = listOf(GL, AB); equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT; unilateral = true
        start = "On hands and knees, hands under shoulders, knees under hips, back flat."
        steps = listOf("Reach one arm forward and the opposite leg back until both are level with the torso.", "Hold 2 seconds without the hips rotating.", "Return and switch.")
        rom = "Arm and leg in line with the torso."
        posture = listOf("Hips level", "Back flat")
        mistakes = listOf("Arching the back to lift the leg higher", "Rotating the hips")
        sets = 2..3; reps = 8..12; rest = 45
        alts = listOf("dead_bug", "plank")
        stresses = emptySet()
    },

    exercise("crunch", "Crunch", AB, CORE_FLEXION, P.CRUNCH) {
        equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Lie on your back with knees bent, feet flat, fingertips lightly behind the ears or arms crossed."
        steps = listOf("Curl your ribcage toward your pelvis, lifting the shoulder blades off the floor.", "Pause and squeeze the abs.", "Lower slowly.")
        rom = "Shoulder blades off the floor – a short spinal curl, not a sit-up."
        posture = listOf("Chin slightly tucked", "Lower back stays down")
        mistakes = listOf("Pulling on the neck with the hands", "Sitting all the way up with momentum")
        sets = 2..3; reps = 12..20; rest = 45
        harder = listOf("cable_crunch"); alts = listOf("cable_crunch", "reverse_crunch")
        stresses = setOf(Joint.NECK)
    },

    exercise("reverse_crunch", "Reverse Crunch", AB, CORE_FLEXION, P.CRUNCH) {
        equipment = setOf(BODYWEIGHT); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Lie on your back with hips and knees bent to 90°, arms by your sides."
        steps = listOf("Curl the pelvis up off the floor, bringing the knees toward the chest.", "Lower slowly until the hips touch down.")
        rom = "Hips curl a few centimetres off the floor."
        posture = listOf("Movement comes from the pelvis curling, not leg swinging")
        mistakes = listOf("Swinging the legs", "Pushing hard with the hands")
        sets = 2..3; reps = 10..15; rest = 45
        harder = listOf("hanging_knee_raise"); alts = listOf("crunch", "hanging_knee_raise")
        stresses = emptySet()
    },

    exercise("cable_crunch", "Kneeling Cable Crunch", AB, CORE_FLEXION, P.CABLE_CRUNCH) {
        equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; ratio = 0.3
        start = "Kneel facing a high pulley holding a rope beside your head, hips over the knees."
        steps = listOf("Crunch down by curling the ribcage toward the pelvis.", "Keep the hips still.", "Return slowly to a tall position.")
        rom = "From tall kneeling to a full spinal curl."
        posture = listOf("Hips stay over the knees", "Hands fixed beside the head")
        mistakes = listOf("Sitting back onto the heels to move the weight", "Pulling with the arms")
        sets = 3..3; reps = 10..15; rest = 60
        easier = listOf("crunch"); alts = listOf("crunch", "hanging_knee_raise")
        stresses = emptySet()
    },

    exercise("captains_chair_knee_raise", "Captain's Chair Knee Raise", AB, CORE_FLEXION, P.HANGING_KNEE_RAISE) {
        secondary = listOf(OBL); equipment = setOf(DIP_STATION); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Support yourself on the forearm pads of a captain's chair, back against the pad, legs hanging."
        steps = listOf("Raise the knees toward the chest, curling the pelvis up at the top.", "Lower slowly without swinging.")
        rom = "Legs hanging to knees at chest height."
        posture = listOf("Back on the pad", "Pelvis curls at the top")
        mistakes = listOf("Swinging the legs", "Only lifting the thighs without curling the pelvis")
        sets = 2..3; reps = 10..15; rest = 60
        easier = listOf("reverse_crunch"); harder = listOf("hanging_knee_raise")
        alts = listOf("reverse_crunch", "cable_crunch")
        stresses = emptySet()
    },

    exercise("hanging_knee_raise", "Hanging Knee Raise", AB, CORE_FLEXION, P.HANGING_KNEE_RAISE) {
        secondary = listOf(OBL, FA); equipment = setOf(PULL_UP_BAR); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Hang from a pull-up bar with straight arms and shoulders active (not shrugged up)."
        steps = listOf("Raise the knees toward the chest, curling the pelvis up.", "Lower slowly with no swing.")
        rom = "Dead hang to knees at chest height."
        posture = listOf("Shoulders active", "No swinging")
        mistakes = listOf("Swinging", "Only lifting the thighs")
        sets = 2..3; reps = 8..15; rest = 60
        easier = listOf("captains_chair_knee_raise"); harder = listOf("hanging_leg_raise")
        alts = listOf("cable_crunch", "reverse_crunch")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("hanging_leg_raise", "Hanging Leg Raise", AB, CORE_FLEXION, P.HANGING_KNEE_RAISE) {
        secondary = listOf(OBL, FA); equipment = setOf(PULL_UP_BAR); difficulty = ADVANCED; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Hang from a pull-up bar with straight arms and legs together."
        steps = listOf("Raise straight legs to at least hip height, curling the pelvis.", "Lower slowly without swinging.")
        rom = "Dead hang to legs at or above horizontal."
        posture = listOf("Legs straight", "No swing")
        mistakes = listOf("Kipping", "Bending the knees to cheat")
        sets = 2..3; reps = 6..12; rest = 75
        easier = listOf("hanging_knee_raise"); alts = listOf("ab_wheel_rollout", "cable_crunch")
        stresses = setOf(Joint.SHOULDER)
    },

    exercise("ab_wheel_rollout", "Ab Wheel Rollout", AB, CORE_ANTI_EXTENSION, P.AB_WHEEL) {
        secondary = listOf(LAT, OBL); equipment = setOf(AB_WHEEL); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.BODYWEIGHT
        start = "Kneel on a pad holding the ab wheel under your shoulders, arms straight, hips slightly forward, ribs tucked."
        steps = listOf("Roll forward slowly, keeping the ribs down and back flat.", "Go only as far as you can without the lower back arching.", "Pull back with the abs and lats to the start.")
        rom = "As far as you can keep a neutral lower back; increase over time."
        posture = listOf("Ribs tucked", "Hips stay in line", "Arms straight")
        mistakes = listOf("Lower back sagging/arching at the far point", "Hips piking back first on the return")
        safety = listOf("Start with short rollouts toward a wall to limit range.")
        sets = 2..3; reps = 6..12; rest = 60
        easier = listOf("plank", "dead_bug"); alts = listOf("long_lever_plank", "dead_bug")
        stresses = setOf(Joint.LOWER_BACK, Joint.SHOULDER)
    },

    exercise("pallof_press", "Pallof Press", OBL, CORE_ANTI_ROTATION, P.PALLOF_PRESS) {
        secondary = listOf(AB); equipment = setOf(CABLE); difficulty = BEGINNER; kind = ISOLATION; load = LoadType.CABLE; unilateral = true; ratio = 0.1
        start = "Stand side-on to a cable (or band) set at chest height. Hold the handle at your sternum with both hands and step out until there is tension."
        steps = listOf("Press the handle straight out in front of your chest.", "Hold 2 seconds without letting the torso rotate.", "Bring it back to the chest. Finish the side, then switch.")
        rom = "Handle from sternum to straight arms."
        posture = listOf("Hips and shoulders square", "Athletic stance")
        mistakes = listOf("Rotating toward the cable", "Leaning away")
        sets = 2..3; reps = 10..12; rest = 45
        alts = listOf("side_plank", "suitcase_carry")
        stresses = emptySet()
    },

    exercise("suitcase_carry", "Suitcase Carry", OBL, CORE_ANTI_LATERAL, P.CARRY) {
        secondary = listOf(FA, TRP, AB); equipment = setOf(DUMBBELL); difficulty = INTERMEDIATE; kind = ISOLATION; load = LoadType.DUMBBELL; timed = true; unilateral = true; ratio = 0.3
        start = "Pick up one heavy dumbbell or kettlebell at your side like a suitcase."
        steps = listOf("Walk tall without leaning toward or away from the weight.", "Switch hands halfway or on the next set.")
        rom = "Walking hold for the prescribed seconds per side."
        posture = listOf("Shoulders level", "Torso upright")
        mistakes = listOf("Leaning toward the weight", "Hiking the shoulder")
        sets = 2..3; reps = 20..40; rest = 60
        alts = listOf("side_plank", "farmer_carry")
        stresses = setOf(Joint.LOWER_BACK)
    }
)
