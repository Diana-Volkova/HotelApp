package com.diai.hotelapp.model

data class HotelResult(
    val revenue: Double = 0.0,
    val tax: Double = 0.0,
    val expenses: Double = 0.0,
    val profit: Double = 0.0,
    val occupiedRoomNights: Double = 0.0
)