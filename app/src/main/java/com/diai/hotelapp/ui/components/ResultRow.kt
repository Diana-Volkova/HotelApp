package com.diai.hotelapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

fun formatMoney(value: Double): String {
    return NumberFormat.getNumberInstance(
        Locale("ru", "RU")
    ).format(value.roundToLong()) + " ₽"
}

@Composable
fun ResultRow(
    label: String,
    value: Double
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = formatMoney(value),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}