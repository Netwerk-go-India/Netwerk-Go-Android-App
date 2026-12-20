package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #14 — Edit Profile
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-edit-profile)
 *
 * TODO:
 * 1. Pre-fill editable fields from ProfileUiState.
 * 2. Confirm discarding unsaved edits on back press.
 * 3. Save changes and display inline feedback.
 */
@Composable
fun EditProfileScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.EDIT_PROFILE),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
