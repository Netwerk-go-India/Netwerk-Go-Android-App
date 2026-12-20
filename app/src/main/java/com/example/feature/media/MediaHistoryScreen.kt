package com.example.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #46 — Media History
 * Module: 6. Professional Media
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-media-history)
 *
 * TODO:
 * 1. Group watched/listened items by date with resume progress bar.
 * 2. Add resume playback and clear-history confirmation actions.
 * 3. Show clean empty state before first playback.
 */
@Composable
fun MediaHistoryScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.MEDIA_HISTORY),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
