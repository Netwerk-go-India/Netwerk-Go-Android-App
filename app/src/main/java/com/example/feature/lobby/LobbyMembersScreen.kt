package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #29 — Lobby Members
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-members)
 *
 * TODO:
 * 1. Add searchable directory of members with Host/Admin/Member badges.
 * 2. Add filter chips (All / Admins / Online).
 * 3. Link member rows to profile preview and One-to-One Messaging.
 */
@Composable
fun LobbyMembersScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_MEMBERS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
