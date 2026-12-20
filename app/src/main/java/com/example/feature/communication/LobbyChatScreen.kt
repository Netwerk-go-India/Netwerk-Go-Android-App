package com.example.feature.communication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintCatalog
import com.example.core.blueprint.EmptyScreenBlueprint

/**
 * #33 — Lobby Chat
 * Module: 5. Professional Communication
 * Owner: Dev B (GitHub Fork branch: feat/dev-b-comms-lobby-chat)
 *
 * Business Rule:
 * - Unlocked only when the lobby has 10 or more members.
 *
 * TODO:
 * 1. Build real-time message list with timestamps and avatars.
 * 2. Add composer bar with attachment, reply, and reaction controls.
 * 3. Display locked banner if lobby memberCount < 10.
 */
@Composable
fun LobbyChatScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EmptyScreenBlueprint(
        spec = BlueprintCatalog.findByRoute(AppRoutes.LOBBY_CHAT),
        onNavigateBack = onNavigateBack,
        modifier = modifier,
    )
}
