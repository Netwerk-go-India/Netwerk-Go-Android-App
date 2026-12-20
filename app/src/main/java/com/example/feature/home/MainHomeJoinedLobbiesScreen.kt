package com.example.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #16 — Main Home Screen — Joined Lobbies
 * Module: 3. Home & Dashboard
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-home-joined-lobbies)
 *
 * Business Rules:
 * - Each member can belong to at most [com.example.core.blueprint.NetwerkGoRules.MAX_LOBBIES_PER_MEMBER] (2) lobbies.
 * - Each lobby unlocks automatically when it reaches [com.example.core.blueprint.NetwerkGoRules.MIN_MEMBERS_TO_UNLOCK_LOBBY] (10) members.
 *
 * TODO:
 * 1. Display member's joined lobby cards with X/10 unlock progress.
 * 2. Gate "Create Lobby" / "Join Lobby" CTAs when joinedCount == 2.
 * 3. Add shortcuts to Notifications, Media, and Profile.
 */
@Composable
fun MainHomeJoinedLobbiesScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.MAIN_HOME_JOINED_LOBBIES),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
