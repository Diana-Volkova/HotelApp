package com.diai.hotelapp.ui.calculator

import androidx.lifecycle.ViewModel
import com.diai.hotelapp.data.HotelCalculator
import com.diai.hotelapp.model.HotelInputs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HotelViewModel : ViewModel() {

    private val _state = MutableStateFlow(HotelState())
    val state = _state.asStateFlow()

    fun onIntent(intent: HotelIntent) {
        _state.update { state ->

            val inputs = state.inputs

            val newInputs = when (intent) {

                is HotelIntent.ChangeRooms ->
                    inputs.copy(
                        rooms = intent.value.coerceIn(1, 30)
                    )

                is HotelIntent.ChangeOccupancy ->
                    inputs.copy(
                        occupancy = intent.value
                            .toDouble()
                            .coerceIn(0.0, 100.0)
                    )

                is HotelIntent.ChangeDailyRate ->
                    inputs.copy(
                        dailyRate = parseNumber(intent.value)
                    )

                is HotelIntent.ChangeStaff ->
                    inputs.copy(
                        staff = parseNumber(intent.value)
                    )

                is HotelIntent.ChangeUtilities ->
                    inputs.copy(
                        utilities = parseNumber(intent.value)
                    )

                is HotelIntent.ChangeOtherExpenses ->
                    inputs.copy(
                        otherExpenses = parseNumber(intent.value)
                    )

                is HotelIntent.ChangeTaxRate ->
                    inputs.copy(
                        taxRate = parseNumber(intent.value)
                            .coerceIn(0.0, 100.0)
                    )

                HotelIntent.Reset -> HotelInputs()
            }

            state.copy(
                inputs = newInputs,
                result = HotelCalculator.calculate(newInputs)
            )
        }
    }

    private fun parseNumber(value: String): Double {
        return value.replace(',', '.')
            .toDoubleOrNull()
            ?.coerceAtLeast(0.0)
            ?: 0.0
    }
}