package com.composecraft.core.a11y

import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.ui.unit.dp

fun Modifier.minimumTouchTarget(
    description: String? = null,
): Modifier {
    val min = 48.dp
    var mod = this.defaultMinSize(minWidth = min, minHeight = min)
    if (description != null) {
        mod = mod.semantics { contentDescription = description }
    }
    return mod
}
