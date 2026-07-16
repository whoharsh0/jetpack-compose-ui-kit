package com.composecraft.ui.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composecraft.ui.buttons.ToggleChip
import com.composecraft.ui.theme.ComposeCraftTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChipGroup(
    options: List<String>,
    selected: Set<String>,
    onSelectionChange: (Set<String>) -> Unit,
    modifier: Modifier = Modifier,
    multiSelect: Boolean = true,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { option ->
            ToggleChip(
                label = option,
                selected = option in selected,
                onClick = {
                    val updated = if (multiSelect) {
                        if (option in selected) selected - option else selected + option
                    } else {
                        setOf(option)
                    }
                    onSelectionChange(updated)
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChipGroupPreview() {
    ComposeCraftTheme {
        ChipGroup(options = listOf("All", "UI", "Templates"), selected = setOf("UI"), onSelectionChange = {})
    }
}
