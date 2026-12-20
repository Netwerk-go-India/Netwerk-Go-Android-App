package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #09 — Profile Creation
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-creation)
 *
 * TODO:
 * 1. Show onboarding checklist: Photo, Personal Info, Professional Details.
 * 2. Track completion state inside ProfileViewModel.
 * 3. Route to Welcome Dashboard once required fields are completed.
 */
@Composable
fun ProfileCreationScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.PROFILE_CREATION),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
