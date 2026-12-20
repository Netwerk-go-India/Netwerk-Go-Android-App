package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #11 — Personal Information
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-personal-info)
 *
 * TODO:
 * 1. Add validated fields for full name, city/location, bio, and contact.
 * 2. Add privacy visibility switches for personal contact details.
 * 3. Wire keyboard IME Next/Done actions.
 */
@Composable
fun PersonalInfoScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.PERSONAL_INFO),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
