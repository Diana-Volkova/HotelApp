package com.diai.hotelapp.model

data class HotelInputs(
    val rooms: Int = 6,
    val dailyRate: Double = 2500.0,
    val occupancy: Double = 40.0,
    val staff: Double = 70_000.0,
    val utilities: Double = 25_000.0,
    val otherExpenses: Double = 25_000.0,
    val taxRate: Double = 20.0,
    val days: Int = 30
)