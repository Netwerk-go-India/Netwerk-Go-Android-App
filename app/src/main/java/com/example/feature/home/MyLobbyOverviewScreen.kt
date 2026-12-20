package com.example.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #21 — My Lobby Overview
 * Module: 3. Home & Dashboard (originally paired with Lobby Management note)
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-home-my-lobby-overview)
 *
 * Business Rules:
 * - Shows Slot 1 and Slot 2 (maximum 2 lobbies per member).
 * - Shows locked/unlocked state based on the 10-member rule.
 *
 * TODO:
 * 1. Display Slot 1 and Slot 2 status cards side-by-side or stacked.
 * 2. Show member progress bar (X/10) on each lobby card.
 * 3. Link directly to Lobby Details and Lobby Chat.
 */
@Composable
fun MyLobbyOverviewScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.MY_LOBBY_OVERVIEW),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
