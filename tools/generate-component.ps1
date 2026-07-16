#!/usr/bin/env pwsh
# Generate a new ComposeCraft component stub + catalog entry hints
param(
    [Parameter(Mandatory=$true)][string]$Name,
    [Parameter(Mandatory=$true)][ValidateSet("buttons","inputs","lists","cards","layout","navigation","feedback","chat","animation","gestures","pagination")]
    [string]$Category,
    [string]$Description = "New component"
)

$Id = ($Name -creplace '([A-Z])', '_$1').Trim('_').ToLower()
$Path = "composecraft/src/main/java/com/composecraft/ui/$Category/$Name.kt"
$CatalogHint = @"
Add to CatalogRepository.kt:
  id = "$Id"
  categoryId = "$Category"
  name = "$Name"
  filePath = "$Path"

Add preview branch in ComponentDetailScreen.kt or FeatureBatch catalog.
"@

$Stub = @"
package com.composecraft.ui.$Category

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.composecraft.ui.theme.ComposeCraftTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun $Name(
    modifier: Modifier = Modifier,
) {
    // TODO: implement $Name
}

@Preview
@Composable
private fun ${Name}Preview() = ComposeCraftTheme { $Name() }
"@

New-Item -ItemType Directory -Force -Path (Split-Path $Path) | Out-Null
Set-Content -Path $Path -Value $Stub -Encoding UTF8
Write-Host "Created $Path"
Write-Host $CatalogHint
