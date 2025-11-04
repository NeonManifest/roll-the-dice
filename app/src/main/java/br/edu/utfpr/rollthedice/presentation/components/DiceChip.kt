package br.edu.utfpr.rollthedice.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import br.edu.utfpr.rollthedice.R

@Composable
fun DiceChip(
    diceName: String,
    diceDescription: String,
    iconResId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colors.surface)
            .clickable(onClick = onClick)
            .padding(12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Dice Icon - using painterResource for both PNG and Vector
            androidx.compose.foundation.Image(
                painter = painterResource(id = iconResId),
                contentDescription = diceName,
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Dice Info
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = diceName,
                    style = MaterialTheme.typography.button,
                    color = MaterialTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = diceDescription,
                    style = MaterialTheme.typography.caption2,
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Add indicator on the right
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = "+",
                    style = MaterialTheme.typography.title3,
                    color = MaterialTheme.colors.primary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            color = MaterialTheme.colors.primary.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(4.dp)
                )
            }
        }
    }
}

// Specific dice chip composables
@Composable
fun D4Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D4",
        diceDescription = "4-sided die",
        iconResId = R.drawable.dice_d4,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun D6Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D6",
        diceDescription = "6-sided die",
        iconResId = R.drawable.dice_d6,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun D8Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D8",
        diceDescription = "8-sided die",
        iconResId = R.drawable.dice_d8,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun D10Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D10",
        diceDescription = "10-sided die",
        iconResId = R.drawable.dice_d10,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun D12Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D12",
        diceDescription = "12-sided die",
        iconResId = R.drawable.dice_d12,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun D20Chip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "D20",
        diceDescription = "20-sided die",
        iconResId = R.drawable.dice_d20,
        onClick = onClick,
        modifier = modifier
    )
}

@Composable
fun DualityChip(onClick: () -> Unit, modifier: Modifier = Modifier) {
    DiceChip(
        diceName = "Duality Dice",
        diceDescription = "Hope vs Fear",
        iconResId = R.drawable.dice_duality,
        onClick = onClick,
        modifier = modifier
    )
}