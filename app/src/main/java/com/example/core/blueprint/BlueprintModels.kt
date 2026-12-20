package com.example.core.blueprint

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Developer assignment for the 2-developer GitHub Forking workflow.
 *
 * - [DEV_A]: Auth & Entry, Profile & Account, Home & Dashboard, Invitations & Growth (22 screens)
 * - [DEV_B]: Lobby Management, Professional Communication, Professional Media (25 screens)
 *
 * Keeping ownership strictly partitioned by module folder minimizes merge conflicts
 * when syncing forked repositories with `upstream/main`.
 */
enum class DeveloperOwner(
    val shortLabel: String,
    val displayName: String,
    val branchPrefix: String,
) {
    DEV_A(
        shortLabel = "Dev A",
        displayName = "Dev A • Identity & Core",
        branchPrefix = "feat/dev-a-",
    ),
    DEV_B(
        shortLabel = "Dev B",
        displayName = "Dev B • Lobbies & Media",
        branchPrefix = "feat/dev-b-",
    ),
}

/**
 * The 7 top-level product modules defined in the Netwerk Go blueprint.
 */
enum class AppModule(
    val index: Int,
    val title: String,
    val shortTitle: String,
    val packageName: String,
    val defaultOwner: DeveloperOwner,
    val icon: ImageVector,
    val description: String,
) {
    AUTH(
        index = 1,
        title = "Authentication & Entry",
        shortTitle = "Auth",
        packageName = "feature/auth",
        defaultOwner = DeveloperOwner.DEV_A,
        icon = Icons.Rounded.Shield,
        description = "Splash, invite gating, Google login, onboarding setup, and legal consent.",
    ),
    PROFILE(
        index = 2,
        title = "Profile & Account",
        shortTitle = "Profile",
        packageName = "feature/profile",
        defaultOwner = DeveloperOwner.DEV_A,
        icon = Icons.Rounded.AccountCircle,
        description = "Member creation, avatar setup, personal/professional info, and security.",
    ),
    HOME(
        index = 3,
        title = "Home & Dashboard",
        shortTitle = "Home",
        packageName = "feature/home",
        defaultOwner = DeveloperOwner.DEV_A,
        icon = Icons.Rounded.Dashboard,
        description = "Joined lobbies feed, created overview, updates, notifications, and dashboards.",
    ),
    LOBBY(
        index = 4,
        title = "Lobby Management",
        shortTitle = "Lobbies",
        packageName = "feature/lobby",
        defaultOwner = DeveloperOwner.DEV_B,
        icon = Icons.Rounded.Groups,
        description = "Create/join lobbies, invites, leaderboard, settings, and member controls.",
    ),
    COMMUNICATION(
        index = 5,
        title = "Professional Communication",
        shortTitle = "Comms",
        packageName = "feature/communication",
        defaultOwner = DeveloperOwner.DEV_B,
        icon = Icons.Rounded.Forum,
        description = "Lobby chat, 1-to-1 & group messaging, audio, video, and meeting room.",
    ),
    MEDIA(
        index = 6,
        title = "Professional Media",
        shortTitle = "Media",
        packageName = "feature/media",
        defaultOwner = DeveloperOwner.DEV_B,
        icon = Icons.Rounded.PlayCircle,
        description = "Video, audio, and film libraries with players, saved items, and history.",
    ),
    GROWTH(
        index = 7,
        title = "Invitations & Growth",
        shortTitle = "Growth",
        packageName = "feature/growth",
        defaultOwner = DeveloperOwner.DEV_A,
        icon = Icons.Rounded.NotificationsActive,
        description = "Notification preferences and invite-driven growth settings.",
    ),
}

/**
 * Core Netwerk Go business rules documented across the blueprint.
 */
object NetwerkGoRules {
    const val MIN_MEMBERS_TO_UNLOCK_LOBBY = 10
    const val MAX_LOBBIES_PER_MEMBER = 2
}

/**
 * Metadata descriptor for every blank screen blueprint in the app.
 */
data class ScreenSpec(
    val number: Int,
    val route: String,
    val title: String,
    val module: AppModule,
    val owner: DeveloperOwner,
    val fileName: String,
    val summary: String,
    val ruleTag: String? = null,
    val todoChecklist: List<String> = emptyList(),
) {
    val filePath: String
        get() = "app/src/main/java/com/example/${module.packageName}/$fileName"
}

/**
 * Type-safe route constants used by Navigation Compose.
 */
object AppRoutes {
    const val BLUEPRINT_HUB = "blueprint_hub"

    // 1. Authentication & Entry
    const val SPLASH = "auth/splash"
    const val WELCOME = "auth/welcome"
    const val INVITE_VERIFICATION = "auth/invite_verification"
    const val INVALID_INVITE = "auth/invalid_invite"
    const val GOOGLE_LOGIN = "auth/google_login"
    const val ACCOUNT_SETUP = "auth/account_setup"
    const val CREATE_PASSWORD = "auth/create_password"
    const val TERMS_PRIVACY = "auth/terms_privacy"

    // 2. Profile & Account
    const val PROFILE_CREATION = "profile/creation"
    const val PROFILE_PHOTO_SETUP = "profile/photo_setup"
    const val PERSONAL_INFO = "profile/personal_info"
    const val PROFESSIONAL_DETAILS = "profile/professional_details"
    const val MY_PROFILE = "profile/my_profile"
    const val EDIT_PROFILE = "profile/edit_profile"
    const val ACCOUNT_SECURITY = "profile/account_security"

    // 3. Home & Dashboard
    const val MAIN_HOME_JOINED_LOBBIES = "home/joined_lobbies"
    const val CREATED_LOBBY_OVERVIEW = "home/created_lobby_overview"
    const val PROFESSIONAL_UPDATES = "home/professional_updates"
    const val NOTIFICATIONS = "home/notifications"
    const val WELCOME_DASHBOARD = "home/welcome_dashboard"
    const val MY_LOBBY_OVERVIEW = "home/my_lobby_overview"

    // 4. Lobby Management
    const val CREATE_LOBBY = "lobby/create"
    const val LOBBY_INFO_SETUP = "lobby/info_setup"
    const val LOBBY_INVITATION = "lobby/invitation"
    const val INVITE_MEMBERS = "lobby/invite_members"
    const val INVITE_LINK_SHARING = "lobby/invite_link_sharing"
    const val JOIN_LOBBY = "lobby/join"
    const val LOBBY_DETAILS = "lobby/details"
    const val LOBBY_MEMBERS = "lobby/members"
    const val LOBBY_LEADERBOARD = "lobby/leaderboard"
    const val LOBBY_SETTINGS = "lobby/settings"
    const val MEMBER_MANAGEMENT = "lobby/member_management"

    // 5. Professional Communication
    const val LOBBY_CHAT = "comms/lobby_chat"
    const val ONE_TO_ONE_MESSAGING = "comms/one_to_one"
    const val GROUP_MESSAGING = "comms/group_messaging"
    const val AUDIO_COMMUNICATION = "comms/audio"
    const val VIDEO_COMMUNICATION = "comms/video"
    const val MEETING_ROOM = "comms/meeting_room"

    // 6. Professional Media
    const val VIDEO_LIBRARY = "media/video_library"
    const val VIDEO_PLAYER = "media/video_player"
    const val AUDIO_LIBRARY = "media/audio_library"
    const val AUDIO_PLAYER = "media/audio_player"
    const val FILM_LIBRARY = "media/film_library"
    const val FILM_DETAILS = "media/film_details"
    const val SAVED_MEDIA = "media/saved_media"
    const val MEDIA_HISTORY = "media/history"

    // 7. Invitations & Growth
    const val NOTIFICATION_SETTING = "growth/notification_setting"
}
