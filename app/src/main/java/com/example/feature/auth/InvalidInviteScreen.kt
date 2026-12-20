package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 4 of 8): Invalid / Expired Invite Page
 * Assigned Developer: Developer 3 of 7 (paired with Step 3 Invite Verification)
 * Fork Branch: feat/part1-step4-invalid-invite
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Shown when the user enters an invalid, expired, or already-used invite code.
 * - Primary action retries Invite Verification (Step 3).
 * - Secondary preview button lets reviewers continue to Step 5 (Google Login).
 */
@Composable
fun InvalidInviteScreen(
    onRetryInvite: () -> Unit,
    onContinueToGoogleLogin: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 4,
        totalSteps = 8,
        title = "Invalid / Expired Invite Page",
        developerLabel = "Developer 3 / 7 — Work & Merge",
        branchName = "feat/part1-step4-invalid-invite",
        mergeTarget = "part-1-auth",
        fileName = "InvalidInviteScreen.kt",
        mergeNote = "Branch shown on invalid/expired invite from Step 3. Co-owned by Developer 3 for clean merge.",
        primaryButtonLabel = "Back to Invite Verification",
        onPrimaryClick = onRetryInvite,
        secondaryButtonLabel = "Preview Next (Step 5: Google Login)",
        onSecondaryClick = onContinueToGoogleLogin,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
