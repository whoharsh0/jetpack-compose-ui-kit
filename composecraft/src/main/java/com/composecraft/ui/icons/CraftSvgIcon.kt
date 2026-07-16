package com.composecraft.ui.icons

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.composecraft.ComposeCraftSvgIndex

/** Render a ComposeCraft SVG icon from generated vector drawable resources. */
@Composable
fun CraftSvgIcon(
    @DrawableRes resId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    Icon(
        painter = painterResource(resId),
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint,
    )
}

@Composable
fun CraftSvgIcon(
    iconId: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    val icon = ComposeCraftSvgIndex.find(iconId)
    if (icon != null) {
        CraftSvgIcon(icon.drawableRes, contentDescription, modifier, tint)
    }
}
