package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * FIRST STEP — PART 1 (Step 1 of 8): Splash Screen
 * Assigned Developer: Developer 1 of 7
 * Fork Branch: feat/part1-step1-splash
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Build the white initial Splash Screen UI here.
 * - Do not edit other developers' step files.
 * - Next destination: Step 2 — Welcome to Netwerk Go.
 */
@Composable
fun SplashScreen(
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "FIRST STEP • PART 1",
        stepNumber = 1,
        totalSteps = 8,
        title = "Splash Screen",
        developerLabel = "Developer 1 / 7 — Work & Merge",
        branchName = "feat/part1-step1-splash",
        mergeTarget = "part-1-auth",
        fileName = "SplashScreen.kt",
        mergeNote = "Initial pure white splash screen. Implement logo intro here and merge via PR to part-1-auth.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        modifier = modifier,
    )
}
