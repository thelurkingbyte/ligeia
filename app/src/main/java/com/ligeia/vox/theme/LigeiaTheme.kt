package com.ligeia.vox

import androidx.compose.foundation.isSystemInLightTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import com.ligeia.vox.ui.theme.GothicColorScheme
import com.ligeia.vox.ui.theme.GothicTypographyMaterial

@Composable
fun LigeiaTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = if (isSystemInLightTheme()) GothicColorScheme.light else GothicColorScheme.dark
    SideEffect {
        val window = (context as android.app.Activity).window
        window.statusBarColor = colorScheme.background.toArgb()
        window.navigationBarColor = colorScheme.background.toArgb()
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = GothicTypographyMaterial,
        content = content
    )
}
