package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.random.Random

// ---------- УРОВЕНЬ 1 ----------
@Composable
fun Level1Screen() {
    var value by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ValueDisplay(value)
        Spacer(modifier = Modifier.height(24.dp))

        BitGrid(value = value, onBitToggle = { index ->
            value = BitLogic.toggleBit(value, index)
        })

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { value = 0 }) { Text("Сброс") }
            Button(onClick = { value = Random.nextInt() }) { Text("Случайное") }
            Button(onClick = { value = BitLogic.bitwiseNot(value) }) { Text("NOT") }
        }
    }
}

// ---------- УРОВЕНЬ 2 ----------
@Composable
fun Level2Screen() {
    var value by remember { mutableIntStateOf(0) }
    var inputText by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ValueDisplay(value)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputText,
            onValueChange = { newText ->
                inputText = newText.filter { it.isDigit() || it == '-' }
                inputText.toIntOrNull()?.let { value = it }
            },
            label = { Text("Введите число (Int)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        BitGrid(value = value, onBitToggle = { index ->
            value = BitLogic.toggleBit(value, index)
            inputText = value.toString()
        })

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { value = BitLogic.shiftLeft(value); inputText = value.toString() }) { Text("<< 1") }
            Button(onClick = { value = BitLogic.shiftRight(value); inputText = value.toString() }) { Text(">> 1") }
            Button(onClick = { value = BitLogic.shiftRightUnsigned(value); inputText = value.toString() }) { Text(">>> 1") }
        }
    }
}

// ---------- УРОВЕНЬ 3 ----------
@Composable
fun Level3Screen() {
    var valueA by remember { mutableIntStateOf(0) }
    var valueB by remember { mutableIntStateOf(0) }
    var operation by remember { mutableStateOf(LogicOp.AND) }

    val result = BitLogic.applyLogic(valueA, valueB, operation)

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Число A", fontWeight = FontWeight.Bold)
        ValueDisplay(valueA)
        BitGrid(value = valueA, onBitToggle = { valueA = BitLogic.toggleBit(valueA, it) })

        Spacer(modifier = Modifier.height(16.dp))

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            LogicOp.entries.forEachIndexed { index, op ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = LogicOp.entries.size),
                    onClick = { operation = op },
                    selected = operation == op
                ) {
                    Text(op.name)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Число B", fontWeight = FontWeight.Bold)
        ValueDisplay(valueB)
        BitGrid(value = valueB, onBitToggle = { valueB = BitLogic.toggleBit(valueB, it) })

        Spacer(modifier = Modifier.height(24.dp))
        Divider()
        Spacer(modifier = Modifier.height(24.dp))

        Text("Результат (${operation.name})", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        ValueDisplay(result)
        BitGrid(value = result, onBitToggle = null, isReadOnly = true)
    }
}