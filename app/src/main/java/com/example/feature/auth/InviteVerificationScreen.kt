package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 3 of 8): Invite Verification Page
 * Assigned Developer: Developer 3 of 7 (also owns Step 4 Invalid/Expired state)
 * Fork Branch: feat/part1-step3-invite-verify
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - If invite is VALID -> navigate to Step 5 (Google Login Page).
 * - If invite is INVALID or EXPIRED -> navigate to Step 4 (Invalid / Expired Invite Page).
 * - Previous: Step 2 (Welcome to Netwerk Go).
 */
@Composable
fun InviteVerificationScreen(
    onValidInvite: () -> Unit,
    onInvalidInvite: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 3,
        totalSteps = 8,
        title = "Invite Verification Page",
        developerLabel = "Developer 3 / 7 — Work & Merge",
        branchName = "feat/part1-step3-invite-verify",
        mergeTarget = "part-1-auth",
        fileName = "InviteVerificationScreen.kt",
        mergeNote = "If invite succeeds go to Google Login (Step 5). If invalid/expired open Step 4.",
        primaryButtonLabel = "Next (Valid → Google Login)",
        onPrimaryClick = onValidInvite,
        secondaryButtonLabel = "If Invalid / Expired (Step 4)",
        onSecondaryClick = onInvalidInvite,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
