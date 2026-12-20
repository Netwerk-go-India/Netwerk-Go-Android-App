package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 5 of 8): Google Login Page
 * Assigned Developer: Developer 4 of 7
 * Fork Branch: feat/part1-step5-google-login
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Reached after successful Invite Verification (Step 3).
 * - Implement Jetpack Credential Manager Google Sign-In here.
 * - Next: Step 6 (Account Setup Page).
 */
@Composable
fun GoogleLoginScreen(
    onNext: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 5,
        totalSteps = 8,
        title = "Google Login Page",
        developerLabel = "Developer 4 / 7 — Work & Merge",
        branchName = "feat/part1-step5-google-login",
        mergeTarget = "part-1-auth",
        fileName = "GoogleLoginScreen.kt",
        mergeNote = "Opened after valid invite verification. Implement Google Login UI and merge PR to part-1-auth.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
