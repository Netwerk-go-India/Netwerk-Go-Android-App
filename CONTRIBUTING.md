# Netwerk Go — Developer Work & Merge Guide

## First Step — Part 1: Authentication & Entry (8 Pages • 7 Developers)

The app launches directly on **Step 1 (pure white blank Splash Screen)** and flows sequentially through all 8 Part 1 pages with centered step labels, developer merge notes, and a **Next** button.

| Step | Page | File | Developer | Fork Branch | Merge Target |
| --- | --- | --- | --- | --- | --- |
| 1 | Splash Screen | `feature/auth/SplashScreen.kt` | **Dev 1 / 7** | `feat/part1-step1-splash` | `part-1-auth` |
| 2 | Welcome to Netwerk Go | `feature/auth/WelcomeScreen.kt` | **Dev 2 / 7** | `feat/part1-step2-welcome` | `part-1-auth` |
| 3 | Invite Verification Page | `feature/auth/InviteVerificationScreen.kt` | **Dev 3 / 7** | `feat/part1-step3-invite-verify` | `part-1-auth` |
| 4 | Invalid / Expired Invite Page | `feature/auth/InvalidInviteScreen.kt` | **Dev 3 / 7** *(paired w/ Step 3)* | `feat/part1-step4-invalid-invite` | `part-1-auth` |
| 5 | Google Login Page | `feature/auth/GoogleLoginScreen.kt` | **Dev 4 / 7** | `feat/part1-step5-google-login` | `part-1-auth` |
| 6 | Account Setup Page | `feature/auth/AccountSetupScreen.kt` | **Dev 5 / 7** | `feat/part1-step6-account-setup` | `part-1-auth` |
| 7 | Create Password Page | `feature/auth/CreatePasswordScreen.kt` | **Dev 6 / 7** | `feat/part1-step7-create-password` | `part-1-auth` |
| 8 | Terms, Creation & Privacy Policy | `feature/auth/TermsPrivacyScreen.kt` | **Dev 7 / 7** | `feat/part1-step8-terms-privacy` | `part-1-auth` |

### Step 3 Branching Logic
- **Valid Invite** → **Step 5: Google Login Page**
- **Invalid / Expired Invite** → **Step 4: Invalid / Expired Invite Page** (with retry back to Step 3)

## Full Project (47 Screens • Locked Core Rules)

1. **10-Member Lobby Unlock:** Every lobby remains locked until **10 members** join.
2. **Maximum 2 Lobbies per Member:** Each member may belong to at most **2 active lobbies**.

Tap **Finish Part 1** on Step 8 to open the full 47-screen Blueprint Hub (`feature/profile`, `feature/home`, `feature/lobby`, `feature/communication`, `feature/media`, `feature/growth`).

## GitHub Forking & Merge Flow

```bash
git clone https://github.com/<your-username>/netwerk-go.git
cd netwerk-go
git remote add upstream https://github.com/<org-or-owner>/netwerk-go.git
git fetch upstream
git checkout -b feat/part1-stepX-your-page upstream/part-1-auth
# Edit ONLY your assigned screen file inside feature/auth/
git commit -am "feat(auth): implement step X screen"
git push origin HEAD
# Open Pull Request -> upstream/part-1-auth
```
