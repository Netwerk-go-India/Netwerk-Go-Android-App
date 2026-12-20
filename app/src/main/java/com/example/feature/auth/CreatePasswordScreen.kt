package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 7 of 8): Create Password Page
 * Assigned Developer: Developer 6 of 7
 * Fork Branch: feat/part1-step7-create-password
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Previous: Step 6 (Account Setup Page).
 * - Build password creation & confirm-password UI with strength rules.
 * - Next: Step 8 (Terms & Privacy Policy Page).
 */
@Composable
fun CreatePasswordScreen(
    onNext: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 7,
        totalSteps = 8,
        title = "Create Password Page",
        developerLabel = "Developer 6 / 7 — Work & Merge",
        branchName = "feat/part1-step7-create-password",
        mergeTarget = "part-1-auth",
        fileName = "CreatePasswordScreen.kt",
        mergeNote = "Build the Create Password screen here and submit PR to part-1-auth.",
        primaryButtonLabel = "Next",
        onPrimaryClick = onNext,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
