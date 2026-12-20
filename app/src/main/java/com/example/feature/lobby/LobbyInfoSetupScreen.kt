package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #23 — Lobby Information Setup
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-info-setup)
 *
 * TODO:
 * 1. Add lobby name, category/industry, and description form fields.
 * 2. Add cover preset picker aligned with Netwerk Go brand gradients.
 * 3. Initialize new lobby in LOCKED state (1 / 10 members including host).
 */
@Composable
fun LobbyInfoSetupScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_INFO_SETUP),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
