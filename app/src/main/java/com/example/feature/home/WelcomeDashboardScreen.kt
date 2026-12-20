package com.example.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #20 — Welcome Dashboard
 * Module: 3. Home & Dashboard (originally paired with Lobby Management note)
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-home-welcome-dashboard)
 *
 * Business Rule:
 * - Guide new members into joining or creating their first lobby (max 2 lobbies).
 *
 * TODO:
 * 1. Render greeting header with Netwerk Go brand gradient banner.
 * 2. Add quick-start cards: Join Lobby, Create Lobby, Complete Profile.
 * 3. Transition to Main Home once the user holds at least one lobby slot.
 */
@Composable
fun WelcomeDashboardScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.WELCOME_DASHBOARD),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
