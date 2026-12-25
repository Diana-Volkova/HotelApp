package com.diai.hotelapp.ui.calculator

import com.diai.hotelapp.data.HotelCalculator
import com.diai.hotelapp.model.HotelInputs
import com.diai.hotelapp.model.HotelResult

data class HotelState(
    val inputs: HotelInputs = HotelInputs(),
    val result: HotelResult = HotelCalculator.calculate(inputs)
)