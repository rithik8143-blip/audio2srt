package com.rithik.ironpath.domain.nutrition

import com.rithik.ironpath.domain.model.DietPreference

/** Which diets a food fits. */
enum class FoodTag { VEGAN, VEGETARIAN, EGG, NON_VEG }

enum class FoodCategory(val label: String) {
    GRAINS("Grains & breads"), DALS("Dals, legumes & soy"), DAIRY("Milk & dairy"), PROTEIN("Eggs, meat & fish"),
    VEGETABLES("Vegetables & curries"), FRUITS("Fruits"), NUTS("Nuts & seeds"), SNACKS("Snacks & breakfast"),
    FATS("Oils, ghee & sugar"), DRINKS("Drinks")
}

data class Serving(val label: String, val grams: Double)

/** Nutrition per 100 g (or 100 ml for drinks, treated as grams). */
data class Food(
    val id: String,
    val name: String,
    val category: FoodCategory,
    val tag: FoodTag,
    val kcal: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servings: List<Serving> = emptyList(),
    val isCustom: Boolean = false
) {
    fun fits(diet: DietPreference): Boolean = when (diet) {
        DietPreference.VEGAN -> tag == FoodTag.VEGAN
        DietPreference.VEGETARIAN -> tag == FoodTag.VEGAN || tag == FoodTag.VEGETARIAN
        DietPreference.EGGETARIAN -> tag != FoodTag.NON_VEG
        DietPreference.NON_VEGETARIAN, DietPreference.OTHER -> true
    }
}

/**
 * Built-in food list focused on common Indian meals. Values are approximate, per 100 g, for typical home
 * preparation, compiled from standard food-composition references (Indian Food Composition Tables 2017 and USDA
 * FoodData Central). Recipes vary a lot – especially oil and ghee – so every value is an estimate.
 */
object FoodDatabase {
    const val SOURCE_NOTE = "Approximate values per 100 g for typical home recipes, compiled from Indian Food Composition Tables (IFCT 2017) and USDA FoodData Central. Oil, ghee and portion sizes change the real numbers – treat all values as estimates."

    private val katori = Serving("1 katori (bowl)", 150.0)

    private fun f(
        id: String, name: String, cat: FoodCategory, tag: FoodTag,
        kcal: Double, p: Double, c: Double, fat: Double, vararg servings: Serving
    ) = Food(id, name, cat, tag, kcal, p, c, fat, servings.toList())

    private val V = FoodTag.VEGAN
    private val VG = FoodTag.VEGETARIAN
    private val E = FoodTag.EGG
    private val NV = FoodTag.NON_VEG

    val all: List<Food> = listOf(
        // Grains & breads
        f("rice_white_cooked", "Rice, white (cooked)", FoodCategory.GRAINS, V, 130.0, 2.7, 28.0, 0.3, katori, Serving("1 plate", 250.0)),
        f("rice_brown_cooked", "Rice, brown (cooked)", FoodCategory.GRAINS, V, 112.0, 2.6, 23.0, 0.9, katori),
        f("roti", "Roti / chapati (plain, no ghee)", FoodCategory.GRAINS, V, 280.0, 9.0, 55.0, 2.5, Serving("1 medium roti", 40.0)),
        f("roti_ghee", "Roti with ghee", FoodCategory.GRAINS, VG, 320.0, 8.5, 52.0, 8.5, Serving("1 medium roti", 45.0)),
        f("paratha_plain", "Paratha, plain", FoodCategory.GRAINS, VG, 326.0, 6.4, 45.0, 13.0, Serving("1 paratha", 80.0)),
        f("aloo_paratha", "Aloo paratha", FoodCategory.GRAINS, VG, 260.0, 5.5, 36.0, 10.5, Serving("1 paratha", 120.0)),
        f("poha", "Poha (cooked)", FoodCategory.SNACKS, V, 180.0, 3.0, 30.0, 5.0, Serving("1 plate", 150.0)),
        f("upma", "Upma (cooked)", FoodCategory.SNACKS, V, 150.0, 3.5, 22.0, 5.5, Serving("1 plate", 180.0)),
        f("idli", "Idli", FoodCategory.SNACKS, V, 140.0, 4.5, 29.0, 0.5, Serving("1 idli", 40.0)),
        f("dosa_plain", "Dosa, plain", FoodCategory.SNACKS, V, 165.0, 3.9, 27.0, 4.5, Serving("1 dosa", 80.0)),
        f("oats_dry", "Oats (dry)", FoodCategory.GRAINS, V, 379.0, 13.0, 68.0, 6.5, Serving("1/2 cup dry", 40.0)),
        f("bread_white", "Bread, white", FoodCategory.GRAINS, V, 265.0, 9.0, 49.0, 3.2, Serving("1 slice", 25.0)),
        f("bread_brown", "Bread, whole wheat", FoodCategory.GRAINS, V, 247.0, 13.0, 41.0, 3.4, Serving("1 slice", 28.0)),
        f("khichdi", "Khichdi (rice + moong dal)", FoodCategory.GRAINS, VG, 120.0, 4.5, 20.0, 2.5, Serving("1 bowl", 250.0)),
        f("potato_boiled", "Potato (boiled)", FoodCategory.VEGETABLES, V, 87.0, 1.9, 20.0, 0.1, Serving("1 medium", 150.0)),
        f("sweet_potato_boiled", "Sweet potato (boiled)", FoodCategory.VEGETABLES, V, 86.0, 1.6, 20.0, 0.1, Serving("1 medium", 130.0)),

        // Dals, legumes & soy
        f("dal_cooked", "Dal – toor/moong (cooked, light tadka)", FoodCategory.DALS, V, 110.0, 6.5, 16.0, 2.5, katori),
        f("rajma_curry", "Rajma curry", FoodCategory.DALS, V, 140.0, 6.5, 18.0, 4.5, katori),
        f("chole_curry", "Chole (chickpea curry)", FoodCategory.DALS, V, 150.0, 7.0, 20.0, 5.0, katori),
        f("chickpeas_boiled", "Chickpeas / kabuli chana (boiled)", FoodCategory.DALS, V, 164.0, 8.9, 27.4, 2.6, Serving("1 cup", 160.0)),
        f("lentils_boiled", "Lentils / masoor (boiled)", FoodCategory.DALS, V, 116.0, 9.0, 20.0, 0.4, Serving("1 cup", 200.0)),
        f("moong_sprouts", "Moong sprouts (raw)", FoodCategory.DALS, V, 30.0, 3.0, 6.0, 0.2, Serving("1 cup", 100.0)),
        f("soya_chunks_dry", "Soya chunks (dry weight)", FoodCategory.DALS, V, 345.0, 52.0, 33.0, 0.5, Serving("1 handful dry", 30.0)),
        f("tofu_firm", "Tofu, firm", FoodCategory.DALS, V, 144.0, 17.3, 2.8, 8.7, Serving("1 block slice", 100.0)),
        f("besan", "Besan / gram flour (dry)", FoodCategory.DALS, V, 387.0, 22.0, 58.0, 6.7, Serving("2 tbsp", 20.0)),
        f("soy_milk", "Soy milk (unsweetened)", FoodCategory.DRINKS, V, 33.0, 3.3, 1.8, 1.8, Serving("1 glass", 250.0)),

        // Dairy
        f("milk_toned", "Milk, toned (3% fat)", FoodCategory.DAIRY, VG, 60.0, 3.2, 4.8, 3.0, Serving("1 glass", 250.0)),
        f("milk_full", "Milk, full cream", FoodCategory.DAIRY, VG, 87.0, 3.3, 4.8, 6.0, Serving("1 glass", 250.0)),
        f("curd", "Curd / dahi (plain)", FoodCategory.DAIRY, VG, 61.0, 3.5, 4.7, 3.3, Serving("1 katori", 100.0)),
        f("greek_yogurt", "Greek yogurt (plain, low-fat)", FoodCategory.DAIRY, VG, 73.0, 10.0, 3.9, 1.9, Serving("1 cup", 170.0)),
        f("paneer", "Paneer (full fat)", FoodCategory.DAIRY, VG, 296.0, 18.0, 3.0, 23.0, Serving("1 serving", 50.0), Serving("100 g block", 100.0)),
        f("paneer_curry", "Paneer curry (e.g. palak/mattar paneer)", FoodCategory.VEGETABLES, VG, 140.0, 6.5, 6.0, 10.0, katori),
        f("buttermilk", "Buttermilk / chaas", FoodCategory.DRINKS, VG, 20.0, 1.2, 2.4, 0.6, Serving("1 glass", 250.0)),
        f("lassi_sweet", "Lassi, sweet", FoodCategory.DRINKS, VG, 90.0, 2.8, 14.0, 2.5, Serving("1 glass", 250.0)),
        f("tea_milk_sugar", "Tea with milk and sugar", FoodCategory.DRINKS, VG, 40.0, 1.3, 6.0, 1.3, Serving("1 cup", 150.0)),

        // Eggs, meat & fish
        f("egg_whole", "Egg, whole (boiled)", FoodCategory.PROTEIN, E, 143.0, 12.6, 0.7, 9.5, Serving("1 large egg", 50.0)),
        f("egg_white", "Egg white", FoodCategory.PROTEIN, E, 52.0, 10.9, 0.7, 0.2, Serving("1 egg white", 33.0)),
        f("omelette", "Omelette (2 eggs, little oil)", FoodCategory.PROTEIN, E, 170.0, 11.0, 1.5, 13.0, Serving("1 omelette", 120.0)),
        f("chicken_breast_cooked", "Chicken breast (cooked)", FoodCategory.PROTEIN, NV, 165.0, 31.0, 0.0, 3.6, Serving("1 serving", 100.0)),
        f("chicken_curry", "Chicken curry (home-style)", FoodCategory.PROTEIN, NV, 150.0, 14.0, 4.0, 8.5, katori),
        f("fish_cooked", "Fish, cooked (rohu/katla, light oil)", FoodCategory.PROTEIN, NV, 130.0, 21.0, 0.0, 5.0, Serving("1 piece", 100.0)),
        f("mutton_curry", "Mutton curry", FoodCategory.PROTEIN, NV, 200.0, 15.0, 3.0, 14.0, katori),
        f("whey_protein", "Whey protein powder (generic)", FoodCategory.PROTEIN, VG, 400.0, 78.0, 8.0, 6.0, Serving("1 scoop", 30.0)),

        // Vegetables
        f("mixed_veg_sabzi", "Mixed vegetable sabzi", FoodCategory.VEGETABLES, V, 90.0, 2.5, 9.0, 5.0, katori),
        f("aloo_sabzi", "Aloo sabzi", FoodCategory.VEGETABLES, V, 110.0, 2.0, 15.0, 5.0, katori),
        f("bhindi_sabzi", "Bhindi (okra) sabzi", FoodCategory.VEGETABLES, V, 100.0, 2.2, 8.0, 7.0, katori),
        f("palak_cooked", "Spinach / palak (cooked, plain)", FoodCategory.VEGETABLES, V, 23.0, 3.0, 3.8, 0.3, katori),
        f("sambar", "Sambar", FoodCategory.VEGETABLES, V, 60.0, 2.8, 8.0, 2.0, katori),
        f("salad", "Salad (cucumber, tomato, onion)", FoodCategory.VEGETABLES, V, 20.0, 0.9, 4.0, 0.2, Serving("1 bowl", 150.0)),

        // Fruits
        f("banana", "Banana", FoodCategory.FRUITS, V, 89.0, 1.1, 22.8, 0.3, Serving("1 medium", 118.0)),
        f("apple", "Apple", FoodCategory.FRUITS, V, 52.0, 0.3, 13.8, 0.2, Serving("1 medium", 180.0)),
        f("mango", "Mango", FoodCategory.FRUITS, V, 60.0, 0.8, 15.0, 0.4, Serving("1 cup sliced", 165.0)),
        f("papaya", "Papaya", FoodCategory.FRUITS, V, 43.0, 0.5, 11.0, 0.3, Serving("1 cup", 145.0)),
        f("orange", "Orange", FoodCategory.FRUITS, V, 47.0, 0.9, 11.8, 0.1, Serving("1 medium", 130.0)),
        f("guava", "Guava", FoodCategory.FRUITS, V, 68.0, 2.6, 14.3, 1.0, Serving("1 medium", 100.0)),

        // Nuts & seeds
        f("peanuts", "Peanuts (roasted)", FoodCategory.NUTS, V, 567.0, 25.8, 16.1, 49.2, Serving("1 handful", 30.0)),
        f("peanut_butter", "Peanut butter", FoodCategory.NUTS, V, 588.0, 25.0, 20.0, 50.0, Serving("1 tbsp", 16.0)),
        f("almonds", "Almonds", FoodCategory.NUTS, V, 579.0, 21.0, 22.0, 50.0, Serving("10 almonds", 12.0)),
        f("makhana", "Makhana / fox nuts (dry)", FoodCategory.SNACKS, V, 347.0, 9.7, 77.0, 0.1, Serving("1 cup", 30.0)),

        // Fats & sugar
        f("ghee", "Ghee", FoodCategory.FATS, VG, 900.0, 0.0, 0.0, 100.0, Serving("1 tsp", 5.0)),
        f("cooking_oil", "Cooking oil (any vegetable oil)", FoodCategory.FATS, V, 884.0, 0.0, 0.0, 100.0, Serving("1 tsp", 5.0), Serving("1 tbsp", 14.0)),
        f("sugar", "Sugar", FoodCategory.FATS, V, 387.0, 0.0, 100.0, 0.0, Serving("1 tsp", 4.0))
    )

    private val byId = all.associateBy { it.id }
    fun find(id: String): Food? = byId[id]

    fun search(query: String, diet: DietPreference? = null, pool: List<Food> = all): List<Food> {
        val q = query.trim().lowercase()
        return pool.filter { (diet == null || it.fits(diet)) && (q.isEmpty() || it.name.lowercase().contains(q) || it.id.contains(q)) }
            .sortedWith(compareBy({ !it.name.lowercase().startsWith(q) }, { it.name }))
    }
}
