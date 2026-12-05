# MyApp - Android Assignments 2 and 3

A complete Android application developed in **Java + XML** with Material Design.
Assignment 2 added the common screens (splash, login, register, password recovery, dashboard, profile).
Assignment 3 extends the **same app** with a **Messages** module that shows an adapter, a database, three kinds of menus, tabs and a navigation drawer.

---

## Assignment 2 Features (still working)

| Screen | Class | What it does | Layout |
|---|---|---|---|
| Splash | `SplashActivity` | Logo and app name on a gradient. Opens Login after 2 seconds, or Dashboard if already logged in | ConstraintLayout |
| Login | `LoginActivity` | Email and password with validation, Login, Create Account, Forgot Password | LinearLayout + ScrollView + Card |
| Register | `RegisterActivity` | Name, email, password, confirm password with validation, saved in SharedPreferences | LinearLayout |
| Forgot Password | `ForgotPasswordActivity` | Checks the email, simulates a recovery email, opens Reset Password | ConstraintLayout |
| Reset Password | `ResetPasswordActivity` | New password and confirm password with validation | ConstraintLayout |
| Dashboard | `DashboardActivity` | "Hello, name!" and 8 module cards (icon + text) in a 2-column grid | LinearLayout + GridLayout |
| Profile | `ProfileActivity` | Name, email, role, avatar initial, Edit Profile (simulated), Logout with confirmation | ConstraintLayout + LinearLayout |

## Assignment 3 Features (new)

The **Messages** card on the Dashboard opens the new `MessagesActivity`.

| Requirement | Implementation |
|---|---|
| Custom adapter | `MessageAdapter` (extends `ArrayAdapter`) shows messages in a `ListView` using `item_message.xml` |
| Data source | SQLite database `myapp.db`, table `messages` (`DbHelper.java`) |
| Options menu | Top bar: Add Message, Refresh, Logout |
| Context menu | Long-press a message: Delete, Toggle Star |
| Popup menu | Tap the three dots on a message: Toggle Star, Details |
| Tab navigation | `TabLayout` with two tabs: All and Starred |
| Navigation drawer | `DrawerLayout` + `NavigationView`: Dashboard, Messages, Profile, Logout |

### Data Source
SQLite (internal data). `DbHelper` extends `SQLiteOpenHelper`.
- `onCreate()` creates the `messages` table (id, sender, body, starred) and adds 5 starting messages.
- Methods: `getMessages()`, `add()`, `delete()`, `setStarred()`.
- The Starred tab runs the same query with `WHERE starred=1`.

## Authentication (simulated, no backend)

| Credential | Value |
|---|---|
| Email | `user@example.com` |
| Password | `password123` |

You can also register a new account and log in with it. Reset Password updates the stored password.

## Navigation Flow

```
SplashActivity
    |-- LoginActivity
    |       |-- RegisterActivity -> LoginActivity
    |       |-- ForgotPasswordActivity -> ResetPasswordActivity -> LoginActivity
    |       +-- DashboardActivity (after login)
    |               |-- ProfileActivity -> LoginActivity (logout)
    |               +-- MessagesActivity (Assignment 3)
    |                       |-- Drawer: Dashboard / Messages / Profile / Logout
    |                       |-- Tabs: All | Starred
    |                       +-- Options menu, Context menu, Popup menu
    +-- DashboardActivity (if already logged in)
```

All navigation uses **explicit Intents**.

## Technical Requirements Coverage

| Requirement | Implementation |
|---|---|
| `strings.xml` | All text is in `res/values/strings.xml` |
| Night mode colors | `res/values-night/colors.xml` |
| LinearLayout | Login, Register, Dashboard, Profile |
| GridLayout | Dashboard (8 cards, 2 columns) |
| ConstraintLayout | Splash, Forgot Password, Reset Password, Profile header |
| Input types | `textEmailAddress`, `textPassword`, `textPersonName` |
| Button clicks and validation | `TextInputLayout.setError()` and `Patterns.EMAIL_ADDRESS` |
| Explicit Intents | Every screen change |

## Project Structure

```
app/src/main/
|-- java/com/example/myapp/
|   |-- AppConstants.java
|   |-- AuthHelper.java            (simulated login, register, reset, logout)
|   |-- SplashActivity.java
|   |-- LoginActivity.java
|   |-- RegisterActivity.java
|   |-- ForgotPasswordActivity.java
|   |-- ResetPasswordActivity.java
|   |-- DashboardActivity.java
|   |-- ProfileActivity.java
|   |-- Message.java               (Assignment 3)
|   |-- DbHelper.java              (Assignment 3, SQLite)
|   |-- MessageAdapter.java        (Assignment 3, custom adapter)
|   +-- MessagesActivity.java      (Assignment 3, menus + tabs + drawer)
|-- res/
|   |-- layout/    (activities, item_message.xml, nav_header.xml)
|   |-- menu/      (menu_options, menu_context, menu_popup, drawer_menu)
|   |-- drawable/  (vector icons, gradient, avatar backgrounds)
|   |-- values/    (strings, colors, themes)
|   +-- values-night/colors.xml
+-- AndroidManifest.xml
```

## How to Run
1. Open the project in Android Studio.
2. Wait for Gradle sync to finish.
3. Run on an emulator or a phone (API 24+).
4. Login with `user@example.com` / `password123`, then tap **Messages** on the Dashboard.
