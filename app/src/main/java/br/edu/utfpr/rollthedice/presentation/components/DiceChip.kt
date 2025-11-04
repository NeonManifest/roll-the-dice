package br.edu.utfpr.rollthedice.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.icons.Icons
import androidx.wear.compose.material.icons.outlined.Add

@Composable
fun DiceChip(
    diceName: String,
    diceDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Chip(
        onClick = onClick,
        modifier = modifier,
        colors = ChipDefaults.chipColors(),
        border = ChipDefaults.chipBorder(),
        label = {
            Text(
                text = diceName,
                style = MaterialTheme.typography.caption2,
                textAlign = TextAlign.Center
            )
        },
        secondaryLabel = {
            Text(
                text = diceDescription,
                style = MaterialTheme.typography.caption3,
                textAlign = TextAlign.Center
            )
        },
        icon = {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Add,
                    contentDescription = "Add $diceName",
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                )
            }
        }
    )
}