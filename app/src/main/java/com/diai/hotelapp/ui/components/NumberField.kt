package com.diai.hotelapp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun NumberField(
    label: String,
    value: Double,
    onValueChange: (String) -> Unit
) {
    var text by remember {
        mutableStateOf(
            if (value % 1.0 == 0.0)
                value.toLong().toString()
            else value.toString()
        )
    }

    OutlinedTextField(
        value = text,
        onValueChange = { newValue ->
            if (newValue.all { it.isDigit() || it == '.' || it == ',' }) {
                text = newValue
                onValueChange(newValue)
            }
        },
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal
        )
    )
}