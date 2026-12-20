package com.example.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #39 — Professional Video Library
 * Module: 6. Professional Media
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-media-video-library)
 *
 * TODO:
 * 1. Add search bar and topic/category filter chips.
 * 2. Display 16:9 video card list with duration, speaker, and save button.
 * 3. Navigate card clicks to VideoPlayerScreen.
 */
@Composable
fun VideoLibraryScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.VIDEO_LIBRARY),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
