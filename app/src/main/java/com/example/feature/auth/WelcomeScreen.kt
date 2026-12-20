package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 2 of 8): Welcome to Netwerk Go
 * Assigned Developer: Developer 2 of 7
 * Fork Branch: feat/part1-step2-welcome
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Build the Welcome to Netwerk Go onboarding screen UI here.
 * - Previous: Step 1 (Splash Screen).
 * - Next: Step 3 (Invite Verification Page).
 */
@Composable
fun WelcomeScreen(
    onNext: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 2,
        totalSteps = 8,
        title = "Welcome to Netwerk Go",
        developerLabel = "Developer 2 / 7 — Work & Merge",
        branchName = "feat/part1-step2-welcome",
        mergeTarget = "part-1-auth",
        fileName = "WelcomeScreen.kt",
        mergeNote = "Build the Welcome to Netwerk Go screen here and submit PR to part-1-auth.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
