package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #15 — Account Security
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-account-security)
 *
 * TODO:
 * 1. Show connected Google login status and password change option.
 * 2. Add active device sessions list and sign-out button.
 * 3. Add delete-account confirmation flow.
 */
@Composable
fun AccountSecurityScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.ACCOUNT_SECURITY),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
