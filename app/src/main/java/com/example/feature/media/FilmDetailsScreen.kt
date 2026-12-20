package com.example.feature.media

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #44 — Film Details
 * Module: 6. Professional Media
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-media-film-details)
 *
 * TODO:
 * 1. Render poster header with bottom gradient scrim.
 * 2. Display synopsis, runtime, year, credits, and Save button.
 * 3. Launch VideoPlayerScreen when Watch is tapped.
 */
@Composable
fun FilmDetailsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.FILM_DETAILS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
