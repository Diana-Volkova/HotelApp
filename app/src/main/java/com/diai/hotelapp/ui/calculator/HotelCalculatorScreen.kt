package com.diai.hotelapp.ui.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.diai.hotelapp.ui.components.HotelSlider
import com.diai.hotelapp.ui.components.NumberField
import com.diai.hotelapp.ui.components.ResultRow
import com.diai.hotelapp.ui.components.formatMoney
import kotlin.math.roundToInt
import com.diai.hotelapp.R
import com.diai.hotelapp.ui.theme.lossColor
import com.diai.hotelapp.ui.theme.lossContainerColor
import com.diai.hotelapp.ui.theme.profitColor
import com.diai.hotelapp.ui.theme.profitContainerColor

@Composable
fun HotelCalculatorScreen(
    modifier: Modifier = Modifier,
    viewModel: HotelViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HotelCalculatorContent(
        state = state,
        onIntent = viewModel::onIntent,
        modifier = modifier
    )
}

@Composable
private fun HotelCalculatorContent(
    state: HotelState,
    onIntent: (HotelIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    val inputs = state.inputs
    val result = state.result

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = stringResource(R.string.hotel_calculator_title),
            style = MaterialTheme.typography.headlineMedium
        )

        HotelSlider(
            label = stringResource(R.string.hotel_rooms_count),
            value = inputs.rooms.toFloat(),
            valueRange = 1f..30f,
            steps = 28,
            valueText = stringResource(
                R.string.hotel_rooms_value,
                inputs.rooms
            ),
            onValueChange = {
                onIntent(
                    HotelIntent.ChangeRooms(it.roundToInt())
                )
            }
        )

        HotelSlider(
            label = stringResource(R.string.hotel_occupancy),
            value = inputs.occupancy.toFloat(),
            valueRange = 0f..100f,
            steps = 19,
            valueText = stringResource(
                R.string.hotel_occupancy_percent,
                inputs.occupancy.toInt()
            ),
            onValueChange = {
                onIntent(HotelIntent.ChangeOccupancy(it))
            }
        )

        NumberField(
            label = stringResource(R.string.hotel_daily_rate),
            value = inputs.dailyRate,
            onValueChange = {
                onIntent(HotelIntent.ChangeDailyRate(it))
            }
        )

        HorizontalDivider()

        Text(
            text = stringResource(R.string.hotel_expenses_title),
            style = MaterialTheme.typography.titleLarge
        )

        NumberField(
            label = stringResource(R.string.hotel_staff),
            value = inputs.staff,
            onValueChange = {
                onIntent(HotelIntent.ChangeStaff(it))
            }
        )

        NumberField(
            label = stringResource(R.string.hotel_utilities),
            value = inputs.utilities,
            onValueChange = {
                onIntent(HotelIntent.ChangeUtilities(it))
            }
        )

        NumberField(
            label = stringResource(R.string.hotel_other_expenses),
            value = inputs.otherExpenses,
            onValueChange = {
                onIntent(HotelIntent.ChangeOtherExpenses(it))
            }
        )

        NumberField(
            label = stringResource(R.string.hotel_tax_rate),
            value = inputs.taxRate,
            onValueChange = {
                onIntent(HotelIntent.ChangeTaxRate(it))
            }
        )

        HorizontalDivider()

        Text(
            text = stringResource(R.string.hotel_financial_result),
            style = MaterialTheme.typography.titleLarge
        )

        ResultRow(
            label = stringResource(R.string.hotel_revenue),
            value = result.revenue
        )

        ResultRow(
            label = stringResource(R.string.hotel_tax),
            value = result.tax
        )

        ResultRow(
            label = stringResource(R.string.hotel_total_expenses),
            value = result.expenses
        )

        Text(
            text = stringResource(
                R.string.hotel_occupied_room_nights,
                result.occupiedRoomNights
            ),
            style = MaterialTheme.typography.bodyMedium
        )

        val isProfit = result.profit >= 0

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = if (isProfit) {
                    profitContainerColor()
                } else {
                    lossContainerColor()
                }
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(
                        R.string.hotel_operating_result
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isProfit) {
                        profitColor()
                    } else {
                        lossColor()
                    }
                )

                Text(
                    text = formatMoney(result.profit),
                    style = MaterialTheme.typography.headlineLarge,
                    color = if (isProfit) {
                        profitColor()
                    } else {
                        lossColor()
                    }
                )
            }
        }
    }
}