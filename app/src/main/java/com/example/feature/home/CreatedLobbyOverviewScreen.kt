package com.example.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #17 — Created Lobby Overview
 * Module: 3. Home & Dashboard
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-home-created-lobby-overview)
 *
 * Business Rule:
 * - Tracks progress until the created lobby reaches 10 members and unlocks.
 *
 * TODO:
 * 1. Render X/10 member progress ring and unlock status pill.
 * 2. Show pending invites summary with shortcut to Invite Members.
 * 3. Reveal Lobby Chat, Calls, and Leaderboard actions once unlocked.
 */
@Composable
fun CreatedLobbyOverviewScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.CREATED_LOBBY_OVERVIEW),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
