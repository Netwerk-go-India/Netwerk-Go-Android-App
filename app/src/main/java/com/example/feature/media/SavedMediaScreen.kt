package com.example.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #45 — Saved Videos & Audio
 * Module: 6. Professional Media
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-media-saved-media)
 *
 * TODO:
 * 1. Add filter tabs: All, Videos, Audio, Films.
 * 2. Support unbookmarking with undo Snackbar.
 * 3. Show friendly empty state when no media is saved.
 */
@Composable
fun SavedMediaScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.SAVED_MEDIA),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
