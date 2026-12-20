package com.example.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #19 — Notifications
 * Module: 3. Home & Dashboard
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-home-notifications)
 *
 * TODO:
 * 1. Group notifications by Today and Earlier.
 * 2. Support mark-all-read and per-item navigation deep-links.
 * 3. Include shortcut to Notification Setting screen (#47).
 */
@Composable
fun NotificationsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.NOTIFICATIONS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
