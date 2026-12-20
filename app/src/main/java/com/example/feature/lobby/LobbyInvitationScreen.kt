package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #24 — Lobby Invitation
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-invitation)
 *
 * Business Rule:
 * - Validate invitee holds fewer than 2 lobbies before accepting.
 *
 * TODO:
 * 1. Render lobby preview card with host badge and member count (X/10).
 * 2. Validate invite expiration and invitee lobby slot eligibility.
 * 3. Implement Accept and Decline actions.
 */
@Composable
fun LobbyInvitationScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_INVITATION),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
