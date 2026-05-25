# SafeIntent: Static and Dynamic Analysis of Android Intent Hijacking

## Overview

SafeIntent is a mobile security project that demonstrates Android Intent Hijacking in inter-app communication. The project shows how sensitive data can be leaked when an Android application sends data using an implicit intent. It also demonstrates how the same communication can be secured using explicit intents and non-exported internal components.

The project contains two Android applications:

1. **SafeIntent Victim App**
2. **SafeIntent Attacker App**

The Victim App contains both vulnerable and secure communication flows. The Attacker App simulates a malicious application that registers a matching intent filter and captures sensitive data sent by the Victim App.

---

## Project Motivation

Android intents are a core mechanism for communication between activities, applications, and system components. However, insecure use of implicit intents can expose sensitive data to unintended applications. If an app sends confidential information as intent extras without specifying an explicit receiver, Android's intent resolution system may deliver the data to any app with a matching intent filter.

This project is relevant because intent hijacking is a practical mobile security issue related to insecure inter-process communication, component exposure, and data leakage. The project is useful for Android developers because it demonstrates both the vulnerable implementation and secure mitigation techniques.

---

## Project Goals

The main goal of this project is to implement a technical attack-and-defense demonstration of Android Intent Hijacking.

The project achieves the following goals:

1. Demonstrate insecure inter-app communication using implicit intents.
2. Show how Android intent resolution can be abused by a malicious receiver.
3. Extract and display intent metadata such as action name, extra key, extra value, receiver type, and risk level.
4. Implement a risk scoring system in the Attacker App.
5. Implement a secure communication flow using explicit intents.
6. Reduce component exposure using `android:exported="false"`.
7. Compare vulnerable and secure implementations.
8. Provide developer recommendations for preventing intent hijacking.
9. Document the attack flow, mitigation flow, screenshots, source code, and testing steps.

---

## Apps Included

### 1. SafeIntent Victim App

The Victim App includes:

- Vulnerable implicit intent sender
- Secure explicit intent sender
- Secure internal receiver activity
- Security report screen
- Logcat logging for both vulnerable and secure flows

The Victim App has three main buttons:

- **Send Secret Data Insecurely**
- **Send Secret Data Securely**
- **Why is this dangerous?**

### 2. SafeIntent Attacker App

The Attacker App includes:

- Matching intent filter for hijacking implicit intents
- Intent metadata analysis
- Captured secret display
- Risk score calculation
- Recommended fix explanation
- Logcat logging for attack validation

---

## Vulnerability Demonstrated

### Vulnerability Name

**Android Intent Hijacking**

### Category

**Insecure Inter-App Communication / IPC Misuse**

### Root Cause

The Victim App sends sensitive data using an implicit intent without specifying the exact receiver.

### Impact

A malicious external app can register a matching intent filter and receive the sensitive data.

### Example Sensitive Data

```text
SESSION_TOKEN_12345
```

---

## Vulnerable Flow

The vulnerable flow uses an implicit intent.

```java
Intent intent = new Intent("com.safeintent.ACTION_SEND_SECRET");
intent.putExtra("secret", "SESSION_TOKEN_12345");
startActivity(intent);
```

In this case, the receiver is not explicitly defined. Any app with a matching intent filter can receive the data.

---

## Attacker App Intent Filter

The Attacker App declares a matching intent filter in `AndroidManifest.xml`.

```xml
<intent-filter>
    <action android:name="com.safeintent.ACTION_SEND_SECRET" />
    <category android:name="android.intent.category.DEFAULT" />
</intent-filter>
```

Because of this matching action, Android's intent resolution system can deliver the Victim App's implicit intent to the Attacker App.

---

## Dynamic Attack Flow

1. User opens the Victim App.
2. User clicks **Send Secret Data Insecurely**.
3. Victim App sends the secret token using an implicit intent.
4. Android searches for apps with matching intent filters.
5. Attacker App receives the implicit intent.
6. Attacker App extracts the secret from intent extras.
7. Attacker App displays the captured data and risk analysis.

Expected attacker output:

```text
Captured Secret Data:

SESSION_TOKEN_12345

Intent Metadata Analysis

Action:
com.safeintent.ACTION_SEND_SECRET

Intent Type:
Implicit Intent

Extra Key:
secret

Extra Value:
SESSION_TOKEN_12345

Receiver Type:
External Application

Risk Score:
100/100

Risk Level:
HIGH
```

---

## Risk Score Calculation

The Attacker App performs a simple rule-based risk calculation.

| Risk Factor | Score |
|---|---:|
| Sensitive extra found | +40 |
| Implicit intent action found | +30 |
| External receiver involved | +20 |
| No permission protection | +10 |
| **Total** | **100/100** |

Risk level:

| Score Range | Risk Level |
|---|---|
| 80-100 | High |
| 50-79 | Medium |
| 0-49 | Low |

---

## Secure Flow

The secure flow uses an explicit intent.

```java
Intent intent = new Intent(MainActivity.this, SecureReceiverActivity.class);
intent.putExtra("secret", "SESSION_TOKEN_12345");
startActivity(intent);
```

Here, the receiver is explicitly set to `SecureReceiverActivity` inside the Victim App. External apps cannot hijack this communication flow.

---

## Manifest-Level Security

The secure receiver is declared as non-exported.

```xml
<activity
    android:name=".SecureReceiverActivity"
    android:exported="false" />
```

This means external applications cannot directly launch this internal component. It reduces the attack surface of the Victim App.

---

## Vulnerable vs Secure Implementation

| Security Aspect | Vulnerable Version | Secure Version |
|---|---|---|
| Intent type | Implicit Intent | Explicit Intent |
| Receiver selection | Android intent resolver | Fixed internal component |
| External interception | Possible | Not possible |
| Sensitive extras exposed | Yes | No |
| Component exposure | Higher | Lower |
| Permission protection | None | Internal component restriction |
| Risk level | High | Low |
| Mitigation | None | Explicit intent + `exported=false` |

---

## Project Architecture

```text
SafeIntent-Mobile-Security/
│
├── SafeIntentVictim/
│   ├── MainActivity.java
│   │   ├── Insecure sender using implicit intent
│   │   ├── Secure sender using explicit intent
│   │   └── Security report screen launcher
│   │
│   ├── SecureReceiverActivity.java
│   │   └── Receives secret only through internal explicit flow
│   │
│   ├── InfoActivity.java
│   │   └── Shows vulnerability explanation and mitigation
│   │
│   └── AndroidManifest.xml
│       └── SecureReceiverActivity exported=false
│
├── SafeIntentAttacker/
│   ├── MainActivity.java
│   │   ├── Receives hijacked intent
│   │   ├── Extracts intent extras
│   │   ├── Performs risk scoring
│   │   └── Displays metadata analysis
│   │
│   └── AndroidManifest.xml
│       └── Matching intent-filter for com.safeintent.ACTION_SEND_SECRET
│
├── screenshots/
│   ├── victim_home.png
│   ├── attacker_attack_log.png
│   ├── security_report.png
│   └── secure_receiver.png
│
└── README.md
```

---

## How to Run

### Step 1: Open Attacker App

1. Open `SafeIntentAttacker` in Android Studio.
2. Build and run it on an emulator or Android device.
3. Keep it installed on the same device.

### Step 2: Open Victim App

1. Open `SafeIntentVictim` in Android Studio.
2. Build and run it on the same emulator or device.

### Step 3: Test Vulnerable Flow

1. Open the Victim App.
2. Click **Send Secret Data Insecurely**.
3. The Attacker App should open.
4. The Attacker App should display the captured secret and intent metadata analysis.

### Step 4: Test Secure Flow

1. Open the Victim App again.
2. Click **Send Secret Data Securely**.
3. The Secure Receiver screen inside the Victim App should open.
4. The Attacker App should not receive the data.

### Step 5: View Security Report

1. Open the Victim App.
2. Click **Why is this dangerous?**
3. Read the vulnerability explanation, impact, and mitigation.

---

## Expected Results

### Insecure Result

The Attacker App captures the secret:

```text
Captured Secret Data:

SESSION_TOKEN_12345
```

### Secure Result

The Victim App receives the secret internally:

```text
Received safely inside Victim App:

SESSION_TOKEN_12345
```

---

## Dynamic Testing with ADB and Logcat

The project can also be tested using Android Debug Bridge.

### Check Installed Packages

```bash
adb shell pm list packages | findstr safeintent
```

Expected output:

```text
package:com.safeintent.victim
package:com.safeintent.attacker
```

### Observe Runtime Logs

```bash
adb logcat | findstr SafeIntent
```

Expected logs:

```text
SafeIntentVictim: Victim App started
SafeIntentVictim: Sending secret using insecure implicit intent
SafeIntentAttacker: Intent hijacking successful
SafeIntentAttacker: Captured secret: SESSION_TOKEN_12345
SafeIntentAttacker: Risk score: 100
SafeIntentVictim: Sending secret using secure explicit intent
```

This confirms the attack and mitigation dynamically.

---

## Security Lesson

Sensitive data should not be sent through implicit intents. If sensitive information must be transferred between components, developers should use explicit intents, non-exported internal components, or permission-protected communication.

Recommended secure practices:

1. Avoid sending tokens, passwords, user identifiers, or private messages through implicit intents.
2. Use explicit intents for sensitive internal communication.
3. Set private components as `android:exported="false"`.
4. Use custom permissions when external communication is required.
5. Validate incoming intents before processing sensitive actions.

---

## Tools and Technologies Used

- Android Studio
- Java
- XML Layouts
- Android Emulator
- Android Intent System
- AndroidManifest configuration
- ADB
- Logcat
- GitHub

---

## Final Project Summary

SafeIntent demonstrates a real Android security weakness in inter-app communication. The project shows how a malicious app can hijack an implicit intent and capture sensitive data. It then implements a secure mitigation using explicit intents and non-exported components. The final result is a complete attack-defense demonstration with static manifest analysis, dynamic runtime testing, risk scoring, and developer security recommendations.

---

## Author

**Ruman Ahmed Sourav**
