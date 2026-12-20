package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #27 — Join Lobby
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-join)
 *
 * Business Rules:
 * - Enforce max 2 lobbies per member.
 * - Trigger unlock state when the 10th member joins.
 *
 * TODO:
 * 1. Gate joining if user is already a member of 2 lobbies.
 * 2. Add invite code input field and lookup preview.
 * 3. Trigger lobby unlock notification when memberCount hits 10.
 */
@Composable
fun JoinLobbyScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.JOIN_LOBBY),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
