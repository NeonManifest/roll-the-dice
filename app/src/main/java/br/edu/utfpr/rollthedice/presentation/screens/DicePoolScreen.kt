package br.edu.utfpr.rollthedice.presentation.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.MaterialTheme
import br.edu.utfpr.rollthedice.dice.models.DicePool

@Composable
fun DicePoolScreen(
    onNavigateToResults: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showClearButton by remember { mutableStateOf(false) }
    var poolUpdateTrigger by remember { mutableIntStateOf(0) }

    val poolStateText = remember(poolUpdateTrigger) {
        val totalDice = DicePool.pool.getTotalDiceCount()
        val diceByType = DicePool.pool.getDiceCountByType()

        if (totalDice == 0) {
            "Pool: Empty"
        } else {
            val diceText = diceByType.entries.joinToString(", ") { (type, count) ->
                "$count$type"
            }
            diceText
        }
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(0.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = onNavigateToResults,
                modifier = Modifier.fillMaxWidth(),
                shape = RectangleShape
            ) {
                Text("Roll Dice")
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(
                    "D4" to { DicePool.pool.addStandardDice(4) },
                    "D6" to { DicePool.pool.addStandardDice(6) },
                    "D8" to { DicePool.pool.addStandardDice(8) },
                    "D10" to { DicePool.pool.addStandardDice(10) },
                    "D12" to { DicePool.pool.addStandardDice(12) },
                    "D20" to { DicePool.pool.addStandardDice(20) },
                    "Duality" to { DicePool.pool.addDualityDice() }
                ).forEach { (diceType, addAction) ->
                    Button(
                        onClick = {
                            addAction()
                            poolUpdateTrigger++
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(diceType)
                    }
                }
            }

            Button(
                onClick = { showClearButton = !showClearButton },
                modifier = Modifier.fillMaxWidth().height(75.dp),
                shape = RectangleShape
            ) {
                Text(
                    text = poolStateText,
                    style = MaterialTheme.typography.caption3,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Clear button - absolute positioned overlay
        if (showClearButton) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 75.dp),
                contentAlignment = Alignment.BottomCenter,
            ) {
                Button(
                    onClick = {
                        DicePool.pool.clearPool()
                        poolUpdateTrigger++
                        showClearButton = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFD32F2F),
                        contentColor = Color.White
                    )
                ) {
                    Text("Clear Pool")
                }
            }
        }
    }
}

@Composable
private fun getPoolStateText(): String {
    val totalDice = DicePool.pool.getTotalDiceCount()
    val diceByType = DicePool.pool.getDiceCountByType()

    return if (totalDice == 0) {
        "Pool: Empty"
    } else {
        val diceText = diceByType.entries.joinToString(", ") { (type, count) ->
            "$count $type"
        }
        "Pool: $totalDice dice - $diceText"
    }
}