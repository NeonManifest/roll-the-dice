package br.edu.utfpr.rollthedice.presentation.screens

import android.content.Context
import android.hardware.SensorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import br.edu.utfpr.rollthedice.dice.models.DicePool
import br.edu.utfpr.rollthedice.dice.models.DiceResult
import br.edu.utfpr.rollthedice.presentation.sensors.MotionDetector
import br.edu.utfpr.rollthedice.presentation.theme.Blue500
import br.edu.utfpr.rollthedice.presentation.theme.BlueLightPrimary
import kotlinx.coroutines.delay
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import br.edu.utfpr.rollthedice.R
import br.edu.utfpr.rollthedice.presentation.theme.Blue600
import br.edu.utfpr.rollthedice.presentation.theme.Blue900

@Composable
fun RollResultsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var rollState by remember { mutableStateOf<RollState>(RollState.WaitingForThrow) }
    var results by remember { mutableStateOf<List<DiceResult>>(emptyList()) }
    var visibleResultsCount by remember { mutableStateOf(0) }
    val context = LocalContext.current
    val listState = rememberLazyListState()

    // Motion detector
    val motionDetector = remember {
        MotionDetector(
            sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager,
            onThrowDetected = {
                if (rollState == RollState.WaitingForThrow) {
                    rollState = RollState.Rolling
                }
            }
        )
    }

    // Start/stop motion detection
    LaunchedEffect(Unit) {
        motionDetector.start()
    }

    DisposableEffect(Unit) {
        onDispose {
            motionDetector.stop()
        }
    }

    // Auto-scroll when new items are added
    LaunchedEffect(visibleResultsCount) {
        if (visibleResultsCount > 0) {
            listState.animateScrollToItem(visibleResultsCount - 1)
        }
    }

    // Handle rolling animation
    LaunchedEffect(rollState) {
        if (rollState == RollState.Rolling) {
            val allResults = DicePool.pool.rollAll()
            results = allResults
            visibleResultsCount = 0

            for (i in 0 until allResults.size) {
                delay(750)
                visibleResultsCount = i + 1
            }

            rollState = RollState.ShowingResults
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(0.dp)
    ) {
        when (rollState) {
            RollState.WaitingForThrow -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentHeight()
                        .align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(id = R.string.throwPrompt),
                        style = MaterialTheme.typography.title3,
                        color = BlueLightPrimary
                    )

                    Text(
                        text = stringResource(id = R.string.throwSubtitle),
                        style = MaterialTheme.typography.caption1,
                        color = Blue500
                    )
                }
            }

            RollState.Rolling, RollState.ShowingResults -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 60.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (rollState == RollState.Rolling) stringResource(id = R.string.rolling) else stringResource(id = R.string.results),
                        style = MaterialTheme.typography.title2,
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        textAlign = TextAlign.Center,
                        color = Blue900
                    )

                    LazyColumn(
                        state = listState,
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val itemsToShow = if (rollState == RollState.Rolling) {
                            results.take(visibleResultsCount)
                        } else {
                            results
                        }

                        items(itemsToShow) { result ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = Blue600,
                                        shape = MaterialTheme.shapes.medium
                                    )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .align(Alignment.Center),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = result.displayValue,
                                        style = MaterialTheme.typography.body1,
                                        color = Color.White
                                    )
                                    Text(
                                        text = result.type,
                                        style = MaterialTheme.typography.caption2,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = onNavigateBack,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            shape = RectangleShape
        ) {
            Text("Back")
        }
    }
}

sealed class RollState {
    data object WaitingForThrow : RollState()
    data object Rolling : RollState()
    data object ShowingResults : RollState()
}