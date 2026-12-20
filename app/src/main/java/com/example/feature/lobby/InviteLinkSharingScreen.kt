package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #26 — Invite Link Sharing
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-invite-link-sharing)
 *
 * TODO:
 * 1. Render shareable invite URL and QR code slot.
 * 2. Wire Copy Link, Android Share Sheet, and Regenerate Link actions.
 * 3. Display expiration timer and redemption counter.
 */
@Composable
fun InviteLinkSharingScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.INVITE_LINK_SHARING),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
