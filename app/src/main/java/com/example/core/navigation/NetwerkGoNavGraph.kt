package com.example.core.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core.blueprint.AppRoutes
import com.example.core.blueprint.BlueprintHubScreen
import com.example.feature.auth.AccountSetupScreen
import com.example.feature.auth.CreatePasswordScreen
import com.example.feature.auth.GoogleLoginScreen
import com.example.feature.auth.InvalidInviteScreen
import com.example.feature.auth.InviteVerificationScreen
import com.example.feature.auth.SplashScreen
import com.example.feature.auth.TermsPrivacyScreen
import com.example.feature.auth.WelcomeScreen
import com.example.feature.communication.AudioCommunicationScreen
import com.example.feature.communication.GroupMessagingScreen
import com.example.feature.communication.LobbyChatScreen
import com.example.feature.communication.MeetingRoomScreen
import com.example.feature.communication.OneToOneMessagingScreen
import com.example.feature.communication.VideoCommunicationScreen
import com.example.feature.growth.NotificationSettingScreen
import com.example.feature.home.CreatedLobbyOverviewScreen
import com.example.feature.home.MainHomeJoinedLobbiesScreen
import com.example.feature.home.MyLobbyOverviewScreen
import com.example.feature.home.NotificationsScreen
import com.example.feature.home.ProfessionalUpdatesScreen
import com.example.feature.home.WelcomeDashboardScreen
import com.example.feature.lobby.CreateLobbyScreen
import com.example.feature.lobby.InviteLinkSharingScreen
import com.example.feature.lobby.InviteMembersScreen
import com.example.feature.lobby.JoinLobbyScreen
import com.example.feature.lobby.LobbyDetailsScreen
import com.example.feature.lobby.LobbyInfoSetupScreen
import com.example.feature.lobby.LobbyInvitationScreen
import com.example.feature.lobby.LobbyLeaderboardScreen
import com.example.feature.lobby.LobbyMembersScreen
import com.example.feature.lobby.LobbySettingsScreen
import com.example.feature.lobby.MemberManagementScreen
import com.example.feature.media.AudioLibraryScreen
import com.example.feature.media.AudioPlayerScreen
import com.example.feature.media.FilmDetailsScreen
import com.example.feature.media.FilmLibraryScreen
import com.example.feature.media.MediaHistoryScreen
import com.example.feature.media.SavedMediaScreen
import com.example.feature.media.VideoLibraryScreen
import com.example.feature.media.VideoPlayerScreen
import com.example.feature.profile.AccountSecurityScreen
import com.example.feature.profile.EditProfileScreen
import com.example.feature.profile.MyProfileScreen
import com.example.feature.profile.PersonalInfoScreen
import com.example.feature.profile.ProfessionalDetailsScreen
import com.example.feature.profile.ProfileCreationScreen
import com.example.feature.profile.ProfilePhotoSetupScreen

/**
 * Centralized Navigation Compose host registering the Blueprint Hub
 * plus every single one of the 47 Netwerk Go screen destinations.
 *
 * Developers: when switching from Blueprint mode to production flow,
 * change `startDestination` to [AppRoutes.SPLASH] and wire per-screen
 * forward navigation lambdas.
 */
@Composable
fun NetwerkGoNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    val navigateBack: () -> Unit = {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = AppRoutes.SPLASH,
        modifier = modifier,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(220),
            ) + fadeIn(animationSpec = tween(200))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(160))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(200))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(220),
            ) + fadeOut(animationSpec = tween(160))
        },
    ) {
        // ---------------------------------------------------------------------
        // PART 1: Authentication & Entry — Steps 1 to 8 (7 Developers)
        // ---------------------------------------------------------------------
        composable(AppRoutes.SPLASH) {
            SplashScreen(
                onNext = { navController.navigate(AppRoutes.WELCOME) { launchSingleTop = true } },
            )
        }
        composable(AppRoutes.WELCOME) {
            WelcomeScreen(
                onNext = { navController.navigate(AppRoutes.INVITE_VERIFICATION) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.INVITE_VERIFICATION) {
            InviteVerificationScreen(
                onValidInvite = { navController.navigate(AppRoutes.GOOGLE_LOGIN) { launchSingleTop = true } },
                onInvalidInvite = { navController.navigate(AppRoutes.INVALID_INVITE) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.INVALID_INVITE) {
            InvalidInviteScreen(
                onRetryInvite = { navController.popBackStack() },
                onContinueToGoogleLogin = { navController.navigate(AppRoutes.GOOGLE_LOGIN) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.GOOGLE_LOGIN) {
            GoogleLoginScreen(
                onNext = { navController.navigate(AppRoutes.ACCOUNT_SETUP) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.ACCOUNT_SETUP) {
            AccountSetupScreen(
                onNext = { navController.navigate(AppRoutes.CREATE_PASSWORD) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.CREATE_PASSWORD) {
            CreatePasswordScreen(
                onNext = { navController.navigate(AppRoutes.TERMS_PRIVACY) { launchSingleTop = true } },
                onNavigateBack = navigateBack,
            )
        }
        composable(AppRoutes.TERMS_PRIVACY) {
            TermsPrivacyScreen(
                onFinishPartOne = {
                    navController.navigate(AppRoutes.BLUEPRINT_HUB) { launchSingleTop = true }
                },
                onNavigateBack = navigateBack,
            )
        }

        // Full 47-screen Blueprint Hub (reached after finishing Part 1)
        composable(AppRoutes.BLUEPRINT_HUB) {
            BlueprintHubScreen(
                onOpenScreen = { route ->
                    navController.navigate(route) {
                        launchSingleTop = true
                    }
                },
            )
        }

        // ---------------------------------------------------------------------
        // 2. Profile & Account (Dev A)
        // ---------------------------------------------------------------------
        composable(AppRoutes.PROFILE_CREATION) { ProfileCreationScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.PROFILE_PHOTO_SETUP) { ProfilePhotoSetupScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.PERSONAL_INFO) { PersonalInfoScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.PROFESSIONAL_DETAILS) { ProfessionalDetailsScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.MY_PROFILE) { MyProfileScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.EDIT_PROFILE) { EditProfileScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.ACCOUNT_SECURITY) { AccountSecurityScreen(onNavigateBack = navigateBack) }

        // ---------------------------------------------------------------------
        // 3. Home & Dashboard (Dev A)
        // ---------------------------------------------------------------------
        composable(AppRoutes.MAIN_HOME_JOINED_LOBBIES) { MainHomeJoinedLobbiesScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.CREATED_LOBBY_OVERVIEW) { CreatedLobbyOverviewScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.PROFESSIONAL_UPDATES) { ProfessionalUpdatesScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.NOTIFICATIONS) { NotificationsScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.WELCOME_DASHBOARD) { WelcomeDashboardScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.MY_LOBBY_OVERVIEW) { MyLobbyOverviewScreen(onNavigateBack = navigateBack) }

        // ---------------------------------------------------------------------
        // 4. Lobby Management (Dev B)
        // ---------------------------------------------------------------------
        composable(AppRoutes.CREATE_LOBBY) { CreateLobbyScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_INFO_SETUP) { LobbyInfoSetupScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_INVITATION) { LobbyInvitationScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.INVITE_MEMBERS) { InviteMembersScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.INVITE_LINK_SHARING) { InviteLinkSharingScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.JOIN_LOBBY) { JoinLobbyScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_DETAILS) { LobbyDetailsScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_MEMBERS) { LobbyMembersScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_LEADERBOARD) { LobbyLeaderboardScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.LOBBY_SETTINGS) { LobbySettingsScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.MEMBER_MANAGEMENT) { MemberManagementScreen(onNavigateBack = navigateBack) }

        // ---------------------------------------------------------------------
        // 5. Professional Communication (Dev B)
        // ---------------------------------------------------------------------
        composable(AppRoutes.LOBBY_CHAT) { LobbyChatScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.ONE_TO_ONE_MESSAGING) { OneToOneMessagingScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.GROUP_MESSAGING) { GroupMessagingScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.AUDIO_COMMUNICATION) { AudioCommunicationScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.VIDEO_COMMUNICATION) { VideoCommunicationScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.MEETING_ROOM) { MeetingRoomScreen(onNavigateBack = navigateBack) }

        // ---------------------------------------------------------------------
        // 6. Professional Media (Dev B)
        // ---------------------------------------------------------------------
        composable(AppRoutes.VIDEO_LIBRARY) { VideoLibraryScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.VIDEO_PLAYER) { VideoPlayerScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.AUDIO_LIBRARY) { AudioLibraryScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.AUDIO_PLAYER) { AudioPlayerScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.FILM_LIBRARY) { FilmLibraryScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.FILM_DETAILS) { FilmDetailsScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.SAVED_MEDIA) { SavedMediaScreen(onNavigateBack = navigateBack) }
        composable(AppRoutes.MEDIA_HISTORY) { MediaHistoryScreen(onNavigateBack = navigateBack) }

        // ---------------------------------------------------------------------
        // 7. Invitations & Growth (Dev A)
        // ---------------------------------------------------------------------
        composable(AppRoutes.NOTIFICATION_SETTING) { NotificationSettingScreen(onNavigateBack = navigateBack) }
    }
}
