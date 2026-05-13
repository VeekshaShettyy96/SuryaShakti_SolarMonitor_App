package com.example.suryashakti.utils

object EnergyCalculator {

    private const val UNIT_RATE = 8f
    private const val EXPORT_RATE = 5f

    fun calculateSavings(
        generation: Float,
        consumption: Float
    ): Float {

        val savingsUnits =
            if (generation > consumption) {
                generation - consumption
            } else {
                0f
            }

        return savingsUnits * UNIT_RATE
    }

    fun calculateExportEnergy(
        generation: Float,
        consumption: Float
    ): Float {

        return if (generation > consumption) {

            generation - consumption

        } else {

            0f
        }
    }

    fun calculateExportMoney(
        generation: Float,
        consumption: Float
    ): Float {

        val exportedUnits =
            calculateExportEnergy(
                generation,
                consumption
            )

        return exportedUnits * EXPORT_RATE
    }

    fun getPeakSuggestion(
        generation: Float
    ): String {

        return when {

            generation >= 8f ->
                "☀ High Sun: Ideal time for heavy appliances"

            generation >= 5f ->
                "⚡ Moderate Solar Output"

            else ->
                "⚠ Low Solar Output: Avoid heavy appliances"
        }
    }
}