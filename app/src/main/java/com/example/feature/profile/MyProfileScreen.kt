package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #13 — My Profile
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-my-profile)
 *
 * Business Rule:
 * - Display joined lobby capacity indicator (e.g., X / 2 lobbies).
 *
 * TODO:
 * 1. Build profile header with avatar, headline, and gradient accent.
 * 2. Add lobby capacity summary card.
 * 3. Link to Edit Profile, Account Security, and Notification Setting.
 */
@Composable
fun MyProfileScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.MY_PROFILE),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
