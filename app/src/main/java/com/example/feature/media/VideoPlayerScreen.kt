package com.example.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #40 — Video Player
 * Module: 6. Professional Media
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-media-video-player)
 *
 * TODO:
 * 1. Integrate Media3 ExoPlayer with lifecycle-safe pause/release.
 * 2. Add seek bar, speed picker, captions, fullscreen toggle, and Bookmark.
 * 3. Record playback progress into Media History.
 */
@Composable
fun VideoPlayerScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.VIDEO_PLAYER),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
