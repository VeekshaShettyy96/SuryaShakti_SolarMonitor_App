package com.example.suryashakti.utils

object EnergyCalculator {

    private const val PRICE_PER_UNIT = 8f

    private const val EXPORT_RATE = 5f

    fun calculateSavings(
        generation: Float,
        consumption: Float
    ): Float {

        return consumption * PRICE_PER_UNIT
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
}