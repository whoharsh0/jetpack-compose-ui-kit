# ComposeCraft agent rules

When building Android UI in this workspace:

1. **Prefer ComposeCraft components** from `com.composecraft.ui.*` before creating new UI from scratch.
2. **Wrap screens** in `ComposeCraftTheme(preset = ThemePreset.DEFAULT) { }` or another `ThemePreset`.
3. **Use core utilities** from `com.composecraft.core.*` for validation, formatting, paging, and state.
4. **Use design tokens** from `ComposeCraftTokens.Spacing`, `ComposeCraftTokens.Motion`.
5. **Full app flows:** start from `MasterAppFlowHost`, `AppFlowHost`, or `EcommerceFlowHost` templates.
6. **New components:** run `tools/generate-component.ps1 -Name MyWidget -Category layout`.
7. **Catalog:** register in `CatalogRepository.kt` and add preview in `ComponentDetailScreen.kt`.
8. **Counts/index:** update `ComposeCraftIndex.kt` when adding resources.

Search IDE: `ComposeCraftIndex`, `ComposeCraftUtilitiesIndex`, `CatalogRepository`.
