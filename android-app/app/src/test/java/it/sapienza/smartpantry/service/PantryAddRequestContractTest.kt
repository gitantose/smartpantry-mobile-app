package it.sapienza.smartpantry.service

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class PantryAddRequestContractTest {
    private val gson = Gson()

    @Test
    fun serializes_nested_nutrients_without_legacy_top_level_macros() {
        val request = PantryAddRequest(
            uid = "user-uid",
            openFoodFactsId = "0009800800049",
            productName = "Nutella & go! hazelnut spread + breadsticks",
            quantity = 1,
            nutrients = PantryAddNutrients(
                kcal = 519.23,
                carbs = 63.46,
                fat = 25.0,
                protein = 7.69
            ),
            packageWeightGrams = 0.0
        )

        val json = gson.toJsonTree(request).asJsonObject
        val nutrients = json.getAsJsonObject("nutrients")

        assertTrue(json.has("uid"))
        assertTrue(json.has("openFoodFactsId"))
        assertTrue(json.has("productName"))
        assertTrue(json.has("quantity"))
        assertFalse(json.has("quantityDelta"))
        assertTrue(json.has("nutrients"))
        assertTrue(json.has("packageWeightGrams"))

        assertFalse(json.has("foodName"))
        assertFalse(json.has("kcal"))
        assertFalse(json.has("carbs"))
        assertFalse(json.has("fat"))
        assertFalse(json.has("prot"))
        assertFalse(json.has("protein"))
        assertFalse(json.has("source"))
        assertFalse(json.has("lastUpdated"))

        assertEquals(519.23, nutrients.get("kcal").asDouble, 0.0001)
        assertEquals(63.46, nutrients.get("carbs").asDouble, 0.0001)
        assertEquals(25.0, nutrients.get("fat").asDouble, 0.0001)
        assertEquals(7.69, nutrients.get("protein").asDouble, 0.0001)
    }

    @Test
    fun supports_quantity_delta_payload_without_quantity() {
        val request = PantryAddRequest(
            uid = "user-uid",
            openFoodFactsId = "0009800800049",
            productName = "Test product",
            quantityDelta = 2,
            nutrients = PantryAddNutrients(),
            packageWeightGrams = 0.0
        )

        val json = gson.toJsonTree(request).asJsonObject
        assertFalse(json.has("quantity"))
        assertTrue(json.has("quantityDelta"))
    }

    @Test
    fun rejects_payload_when_quantity_and_quantity_delta_are_both_present() {
        try {
            PantryAddRequest(
                uid = "user-uid",
                openFoodFactsId = "0009800800049",
                productName = "Invalid payload",
                quantity = 1,
                quantityDelta = 1,
                nutrients = PantryAddNutrients()
            )
            fail("Expected IllegalArgumentException when both quantity and quantityDelta are present.")
        } catch (_: IllegalArgumentException) {
            // Expected.
        }
    }
}
