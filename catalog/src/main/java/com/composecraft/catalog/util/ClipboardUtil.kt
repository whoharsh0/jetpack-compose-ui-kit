package com.composecraft.catalog.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.platform.ClipboardManager

fun ClipboardManager.copyText(text: String) {
    setText(AnnotatedString(text))
}
