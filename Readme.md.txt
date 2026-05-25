# SafeIntent: Demonstrating and Preventing Android Intent Hijacking

## Overview

SafeIntent is a mobile security project that demonstrates how insecure Android inter-app communication can lead to sensitive data leakage through intent hijacking.

The project includes two Android applications:

1. **SafeIntent Victim App**
2. **SafeIntent Attacker App**

The victim app first sends sensitive data using an insecure implicit intent. The attacker app registers a matching intent filter and captures the leaked data. The victim app then demonstrates a secure implementation using an explicit intent, where the sensitive data is delivered only inside the victim application.

## Security Problem

Android apps often use intents to communicate with other apps or system components. If sensitive data is sent through an implicit intent, any other app with a matching intent filter may receive that data.

This can cause privacy and security problems such as:

- Leakage of session tokens
- Exposure of user identifiers
- Unauthorized data capture
- Intent hijacking by malicious applications

## Project Architecture

The project contains two apps:

### Victim App

The victim app has two buttons:

- **Send Secret Data Insecurely**
- **Send Secret Data Securely**

The insecure button sends a secret token using an implicit intent:

```java
Intent intent = new Intent("com.safeintent.ACTION_SEND_SECRET");
intent.putExtra("secret", "SESSION_TOKEN_12345");
startActivity(intent);