package com.example.myapplication

// Перечисление для логических операций
enum class LogicOp {
    AND, OR, XOR
}

// Объект-помощник для работы с битами (чистые функции)
object BitLogic {

    // Чтение бита по индексу (0..31)
    fun getBit(value: Int, index: Int): Boolean {
        return (value shr index) and 1 == 1
    }

    // Инвертирование бита (XOR с маской)
    fun toggleBit(value: Int, index: Int): Int {
        return value xor (1 shl index)
    }

    // Сдвиг влево
    fun shiftLeft(value: Int): Int = value shl 1

    // Арифметический сдвиг вправо (сохраняет знак)
    fun shiftRight(value: Int): Int = value shr 1

    // Логический сдвиг вправо (заполняет нулями)
    fun shiftRightUnsigned(value: Int): Int = value ushr 1

    // Побитовое НЕ
    fun bitwiseNot(value: Int): Int = value.inv()

    // Логическая операция между A и B
    fun applyLogic(a: Int, b: Int, op: LogicOp): Int {
        return when (op) {
            LogicOp.AND -> a and b
            LogicOp.OR -> a or b
            LogicOp.XOR -> a xor b
        }
    }

    // Форматирование в строку BIN (32 символа с ведущими нулями)
    fun toBinaryString(value: Int): String {
        return String.format("%32s", Integer.toBinaryString(value)).replace(' ', '0')
    }

    // Форматирование в строку HEX (8 символов с ведущими нулями)
    fun toHexString(value: Int): String {
        return "0x${Integer.toHexString(value).uppercase().padStart(8, '0')}"
    }
}