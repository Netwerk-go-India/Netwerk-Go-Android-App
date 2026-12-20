package com.example.feature.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #10 — Profile Photo Setup
 * Module: 2. Profile & Account
 * Owner: Dev A (GitHub Fork branch: feat/dev-a-profile-photo-setup)
 *
 * TODO:
 * 1. Launch zero-permission Android Photo Picker (PickVisualMedia).
 * 2. Render circular avatar preview with gradient ring.
 * 3. Support Skip and Upload/Continue actions.
 */
@Composable
fun ProfilePhotoSetupScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.PROFILE_PHOTO_SETUP),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
