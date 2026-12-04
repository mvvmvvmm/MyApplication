package com.example.myapplication

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ValueDisplay(value: Int) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("DEC: $value", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("HEX: ${BitLogic.toHexString(value)}", fontSize = 20.sp, fontFamily = FontFamily.Monospace)
            Text("BIN: ${BitLogic.toBinaryString(value)}", fontSize = 14.sp, fontFamily = FontFamily.Monospace)
        }
    }
}

@Composable
fun BitGrid(
    value: Int,
    onBitToggle: ((Int) -> Unit)?,
    isReadOnly: Boolean = false
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        for (row in 0 until 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (col in 0 until 8) {
                    // Индекс бита: от 31 до 0 (старший бит слева)
                    val bitIndex = 31 - (row * 8 + col)
                    val isSet = BitLogic.getBit(value, bitIndex)

                    val bgColor by animateColorAsState(
                        targetValue = if (isSet) {
                            if (isReadOnly) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        label = "bitColor"
                    )

                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(36.dp)
                            .background(bgColor, RoundedCornerShape(8.dp))
                            .then(
                                if (onBitToggle != null) Modifier.clickable { onBitToggle(bitIndex) } else Modifier
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isSet) "1" else "0",
                            color = if (isSet) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}