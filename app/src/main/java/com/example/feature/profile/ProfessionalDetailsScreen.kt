package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #12 — Professional Details
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-professional-details)
 *
 * TODO:
 * 1. Add role/title, company, industry picker, and experience fields.
 * 2. Add selectable skill and networking interest chips.
 * 3. Include optional portfolio or LinkedIn link input.
 */
@Composable
fun ProfessionalDetailsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.PROFESSIONAL_DETAILS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
