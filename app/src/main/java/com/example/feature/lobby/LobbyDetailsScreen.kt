package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #28 — Lobby Details
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-details)
 *
 * Business Rule:
 * - Lobby remains LOCKED until memberCount >= 10.
 *
 * TODO:
 * 1. Show gradient hero banner with lock/unlock badge and X/10 count.
 * 2. Enable Chat, Audio, Video, Meeting Room, and Leaderboard only when unlocked.
 * 3. Add host menu linking to Lobby Settings and Member Management.
 */
@Composable
fun LobbyDetailsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_DETAILS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
