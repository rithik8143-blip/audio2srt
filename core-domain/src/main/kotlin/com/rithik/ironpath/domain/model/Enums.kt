package com.rithik.ironpath.domain.model

enum class Muscle(val label: String, val region: BodyRegion) {
    CHEST("Chest", BodyRegion.UPPER),
    FRONT_DELTS("Front delts", BodyRegion.UPPER),
    SIDE_DELTS("Side delts", BodyRegion.UPPER),
    REAR_DELTS("Rear delts", BodyRegion.UPPER),
    TRICEPS("Triceps", BodyRegion.UPPER),
    BICEPS("Biceps", BodyRegion.UPPER),
    FOREARMS("Forearms & grip", BodyRegion.UPPER),
    LATS("Lats", BodyRegion.UPPER),
    UPPER_BACK("Upper back (rhomboids, mid traps)", BodyRegion.UPPER),
    TRAPS("Upper traps", BodyRegion.UPPER),
    LOWER_BACK("Lower back (spinal erectors)", BodyRegion.CORE),
    ABS("Abdominals", BodyRegion.CORE),
    OBLIQUES("Obliques", BodyRegion.CORE),
    GLUTES("Glutes", BodyRegion.LOWER),
    QUADS("Quadriceps", BodyRegion.LOWER),
    HAMSTRINGS("Hamstrings", BodyRegion.LOWER),
    ADDUCTORS("Adductors", BodyRegion.LOWER),
    ABDUCTORS("Hip abductors (glute med)", BodyRegion.LOWER),
    CALVES("Calves", BodyRegion.LOWER);
}

enum class BodyRegion { UPPER, LOWER, CORE }

enum class Equipment(val label: String) {
    BARBELL("Barbell"),
    EZ_BAR("EZ bar"),
    TRAP_BAR("Trap bar"),
    DUMBBELL("Dumbbells"),
    KETTLEBELL("Kettlebell"),
    BENCH("Bench (flat/adjustable)"),
    SQUAT_RACK("Squat rack / power rack"),
    MACHINE("Weight machines"),
    CABLE("Cable machine"),
    SMITH("Smith machine"),
    LEG_PRESS("Leg press"),
    BAND("Resistance bands"),
    PULL_UP_BAR("Pull-up bar"),
    DIP_STATION("Dip station / parallel bars"),
    BODYWEIGHT("Bodyweight (no equipment)"),
    AB_WHEEL("Ab wheel"),
    PLATE("Weight plate");

    companion object {
        /** A typical commercial gym. Used as default during onboarding. */
        val FULL_GYM: Set<Equipment> = entries.toSet()
    }
}

enum class Difficulty(val label: String, val rank: Int) {
    BEGINNER("Beginner", 1),
    INTERMEDIATE("Intermediate", 2),
    ADVANCED("Advanced", 3)
}

enum class MovementPattern(val label: String) {
    SQUAT("Squat"),
    LUNGE("Lunge / single-leg"),
    HINGE("Hip hinge"),
    HIP_EXTENSION("Hip extension (bridge/thrust)"),
    KNEE_EXTENSION("Knee extension"),
    KNEE_FLEXION("Knee flexion"),
    HIP_ABDUCTION("Hip abduction"),
    HIP_ADDUCTION("Hip adduction"),
    CALF_RAISE("Calf raise"),
    HORIZONTAL_PUSH("Horizontal push"),
    VERTICAL_PUSH("Vertical push"),
    CHEST_FLY("Chest fly"),
    HORIZONTAL_PULL("Horizontal pull"),
    VERTICAL_PULL("Vertical pull"),
    SHOULDER_ABDUCTION("Shoulder abduction (lateral raise)"),
    SHOULDER_FLEXION("Shoulder flexion (front raise)"),
    REAR_DELT("Rear delt / horizontal abduction"),
    SHRUG("Shrug"),
    LAT_ISOLATION("Lat isolation (shoulder extension)"),
    ELBOW_FLEXION("Elbow flexion (curl)"),
    ELBOW_EXTENSION("Elbow extension"),
    CORE_ANTI_EXTENSION("Core anti-extension"),
    CORE_ANTI_ROTATION("Core anti-rotation"),
    CORE_ANTI_LATERAL("Core anti-lateral flexion"),
    CORE_FLEXION("Core flexion"),
    CARRY("Loaded carry"),
    GRIP("Wrist & grip");
}

enum class ExerciseKind { COMPOUND, ISOLATION }

/** How the load for an exercise is entered and incremented. */
enum class LoadType(val label: String, val defaultIncrementKg: Double, val unitHint: String) {
    BARBELL("Total bar weight", 2.5, "kg total"),
    DUMBBELL("Per dumbbell", 2.0, "kg each"),
    KETTLEBELL("Kettlebell", 4.0, "kg"),
    MACHINE("Machine stack", 5.0, "kg stack"),
    CABLE("Cable stack", 2.5, "kg stack"),
    SMITH("Smith bar plates", 2.5, "kg plates"),
    BODYWEIGHT("Bodyweight", 0.0, "bodyweight"),
    WEIGHTED_BODYWEIGHT("Added weight", 2.5, "kg added"),
    BAND("Band", 0.0, "band"),
    PLATE("Plate", 2.5, "kg");

    val isExternallyLoaded: Boolean get() = defaultIncrementKg > 0.0
}

/** Joints/regions an exercise loads meaningfully – used to respect user limitations. */
enum class Joint(val label: String) {
    LOWER_BACK("Lower back"),
    KNEE("Knees"),
    SHOULDER("Shoulders"),
    ELBOW("Elbows"),
    WRIST("Wrists"),
    HIP("Hips"),
    NECK("Neck")
}

enum class TrainingLevel(val label: String, val order: Int) {
    BEGINNER("Beginner", 1),
    INTERMEDIATE("Intermediate", 2),
    ADVANCED("Advanced", 3);

    val difficultyCap: Difficulty
        get() = when (this) {
            BEGINNER -> Difficulty.BEGINNER
            INTERMEDIATE -> Difficulty.INTERMEDIATE
            ADVANCED -> Difficulty.ADVANCED
        }
}

enum class Objective(val label: String) {
    HYPERTROPHY("Muscle hypertrophy"),
    STRENGTH("Strength development")
}

enum class Sex(val label: String) { MALE("Male"), FEMALE("Female") }

enum class ActivityLevel(val label: String, val multiplier: Double) {
    LIGHT("Mostly sitting outside the gym", 1.45),
    MODERATE("On my feet part of the day", 1.55),
    HIGH("Physically active job", 1.7)
}

enum class WeightGoal(val label: String) {
    LEAN_GAIN("Gain muscle (small surplus)"),
    MAINTAIN("Maintain weight / recomposition"),
    FAT_LOSS("Lose fat while keeping muscle")
}

enum class DietPreference(val label: String) {
    VEGETARIAN("Vegetarian (no meat, fish or eggs)"),
    EGGETARIAN("Vegetarian + eggs"),
    VEGAN("Vegan (no animal products)"),
    NON_VEGETARIAN("Non-vegetarian"),
    OTHER("Other / no restriction")
}

/** Illustration template used by the app's 2D illustration engine. */
enum class PoseTemplate {
    SQUAT_BACK, SQUAT_FRONT, SQUAT_GOBLET, SQUAT_BODYWEIGHT, SPLIT_SQUAT, REVERSE_LUNGE, STEP_UP,
    LEG_PRESS, LEG_EXTENSION, LEG_CURL_SEATED, LEG_CURL_LYING, NORDIC_CURL,
    DEADLIFT, ROMANIAN_DEADLIFT, GOOD_MORNING, HIP_THRUST, GLUTE_BRIDGE, KB_SWING, BACK_EXTENSION,
    CALF_RAISE_STANDING, CALF_RAISE_SEATED, HIP_ABDUCTION, HIP_ADDUCTION,
    BENCH_PRESS, INCLINE_PRESS, PUSH_UP, DIP, FLY_LYING, FLY_CABLE,
    OVERHEAD_PRESS_STANDING, OVERHEAD_PRESS_SEATED, LATERAL_RAISE, FRONT_RAISE, REAR_DELT_FLY, FACE_PULL, SHRUG,
    ROW_BENT_OVER, ROW_ONE_ARM, ROW_SEATED_CABLE, ROW_CHEST_SUPPORTED, INVERTED_ROW,
    PULL_UP, LAT_PULLDOWN, STRAIGHT_ARM_PULLDOWN,
    CURL_STANDING, CURL_PREACHER, CURL_INCLINE, TRICEP_PUSHDOWN, OVERHEAD_TRICEP_EXTENSION, SKULL_CRUSHER,
    PLANK, SIDE_PLANK, DEAD_BUG, BIRD_DOG, CRUNCH, CABLE_CRUNCH, HANGING_KNEE_RAISE, AB_WHEEL, PALLOF_PRESS, CARRY,
    WRIST_CURL, LATERAL_LUNGE, PULLOVER, TRICEP_KICKBACK, BENCH_DIP, WOODCHOP, HOLLOW_HOLD, DEAD_HANG
}
