package com.diai.hotelapp.ui.calculator

sealed interface HotelIntent {

    data class ChangeRooms(
        val value: Int
    ) : HotelIntent

    data class ChangeOccupancy(
        val value: Float
    ) : HotelIntent

    data class ChangeDailyRate(
        val value: String
    ) : HotelIntent

    data class ChangeStaff(
        val value: String
    ) : HotelIntent

    data class ChangeUtilities(
        val value: String
    ) : HotelIntent

    data class ChangeOtherExpenses(
        val value: String
    ) : HotelIntent

    data class ChangeTaxRate(
        val value: String
    ) : HotelIntent

    data object Reset : HotelIntent
}