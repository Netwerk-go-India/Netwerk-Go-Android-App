package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 6 of 8): Account Setup Page
 * Assigned Developer: Developer 5 of 7
 * Fork Branch: feat/part1-step6-account-setup
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Previous: Step 5 (Google Login Page).
 * - Build initial account setup fields (name, handle, contact).
 * - Next: Step 7 (Create Password Page).
 */
@Composable
fun AccountSetupScreen(
    onNext: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 6,
        totalSteps = 8,
        title = "Account Setup Page",
        developerLabel = "Developer 5 / 7 — Work & Merge",
        branchName = "feat/part1-step6-account-setup",
        mergeTarget = "part-1-auth",
        fileName = "AccountSetupScreen.kt",
        mergeNote = "Build the Account Setup form here and submit PR to part-1-auth.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
