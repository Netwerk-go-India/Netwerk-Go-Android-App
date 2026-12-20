package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #30 — Lobby Leaderboard
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-leaderboard)
 *
 * Business Rule:
 * - Unlocked once lobby reaches 10 members.
 *
 * TODO:
 * 1. Define scoring criteria and timeframe tabs (Weekly / Monthly / All-Time).
 * 2. Build top-3 podium header and ranked member rows.
 * 3. Display locked placeholder state if memberCount < 10.
 */
@Composable
fun LobbyLeaderboardScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_LEADERBOARD),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
