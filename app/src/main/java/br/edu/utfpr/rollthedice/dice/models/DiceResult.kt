package br.edu.utfpr.rollthedice.dice.models

data class DiceResult(
    val value: Int,
    val displayValue: String,
    val sides: Int,
    val type: String,
    val timestamp: Long = System.currentTimeMillis()
)