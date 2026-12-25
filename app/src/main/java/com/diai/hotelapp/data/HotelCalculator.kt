package com.diai.hotelapp.data

import com.diai.hotelapp.model.HotelInputs
import com.diai.hotelapp.model.HotelResult

object HotelCalculator {

    fun calculate(inputs: HotelInputs): HotelResult {
        val occupiedRoomNights =
            inputs.rooms * inputs.days *
                    inputs.occupancy / 100.0

        val revenue =
            occupiedRoomNights * inputs.dailyRate

        val tax =
            revenue * inputs.taxRate / 100.0

        val expenses =
            inputs.staff +
                    inputs.utilities +
                    inputs.otherExpenses +
                    tax

        return HotelResult(
            revenue = revenue,
            tax = tax,
            expenses = expenses,
            profit = revenue - expenses,
            occupiedRoomNights = occupiedRoomNights
        )
    }
}