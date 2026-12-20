package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #22 — Create Lobby
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-create)
 *
 * Business Rule:
 * - Block creation when the member already belongs to 2 lobbies.
 *
 * TODO:
 * 1. Check activeLobbyCount < NetwerkGoRules.MAX_LOBBIES_PER_MEMBER (2).
 * 2. Display limit-reached card if both lobby slots are occupied.
 * 3. Route eligible members to LobbyInfoSetupScreen.
 */
@Composable
fun CreateLobbyScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.CREATE_LOBBY),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
