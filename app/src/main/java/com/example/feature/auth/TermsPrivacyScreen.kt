package com.example.feature.auth

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.WhiteStepBlankScreen

/**
 * PART 1 (Step 8 of 8): Terms & Creation & Privacy Policy Page
 * Assigned Developer: Developer 7 of 7
 * Fork Branch: feat/part1-step8-terms-privacy
 * Merge Target: upstream/part-1-auth (then main)
 *
 * Developer Work & Merge Guide:
 * - Final screen of Part 1 (Authentication & Entry).
 * - Add Terms of Service, Account Creation agreement, and Privacy Policy acceptance.
 * - Primary button finishes Part 1 and opens the full Blueprint Hub (all 47 pages).
 */
@Composable
fun TermsPrivacyScreen(
    onFinishPartOne: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WhiteStepBlankScreen(
        partLabel = "PART 1",
        stepNumber = 8,
        totalSteps = 8,
        title = "Terms, Creation & Privacy Policy",
        developerLabel = "Developer 7 / 7 — Work & Merge",
        branchName = "feat/part1-step8-terms-privacy",
        mergeTarget = "part-1-auth",
        fileName = "TermsPrivacyScreen.kt",
        mergeNote = "Final page of Part 1. Merge all 7 developer PRs into part-1-auth before moving to Part 2.",
        primaryButtonLabel = "Finish Part 1",
        onPrimaryClick = onFinishPartOne,
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
