package com.example.feature.lobby

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #25 — Invite Members
 * Module: 4. Lobby Management
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-lobby-invite-members)
 *
 * Business Rule:
 * - Emphasize remaining invites needed to hit the 10-member unlock threshold.
 *
 * TODO:
 * 1. Display live unlock progress bar (membersCount / 10).
 * 2. Add invite form (email/handle) and pending invites list.
 * 3. Add Resend and Revoke actions for pending invites.
 */
@Composable
fun InviteMembersScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.INVITE_MEMBERS),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
