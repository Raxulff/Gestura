# Gestura

An Android app that helps people who use American Sign Language (ASL) and people who don't talk to each other.

It works in two directions:

- **Sign to Voice:** take a photo of a sign and get the word as text, with an audio clip you can share.
- **Voice to Sign:** speak a word and see its ASL sign as an animation.

## Features

- Captures signs with the phone camera (Camera2 API)
- Turns speech into text with Android's `SpeechRecognizer`
- 99 built-in words and phrases with animated signs
- Audio clips for the words, stored in the app
- Shares the audio or a sign image to other apps
- Sign-up form with input checks, saved to Firebase Realtime Database

## How it works

**Sign to Voice**

1. The app takes a photo of the sign.
2. It sends the photo to a recognition server.
3. The server replies with the word, for example `{"message": "hello"}`.
4. The app shows the word and lets you share its audio clip.

**Voice to Sign**

1. You tap the mic and say a word.
2. The app converts your speech to text.
3. It finds the matching sign and plays the animation.

## Tech stack

| Part | Used |
|---|---|
| Language | Java |
| UI | Android XML layouts, Material Components |
| Camera | Camera2 API |
| Speech | Android SpeechRecognizer |
| Database | Firebase Realtime Database |
| Build | Gradle 7.3.3, Android Gradle Plugin 7.2.1 |

## Requirements

- Android Studio
- JDK 11
- Android SDK 33
- A phone with Android 9 (API 28) or higher. The app installs from API 21, but the sign animations need API 28.

## Setup

1. Clone the repo:
   ```bash
   git clone https://github.com/Raxulff/Gestura.git
   ```
2. Open the folder in Android Studio and let Gradle sync.
3. Create a Firebase project with the package name `com.example.signdesign`, turn on Realtime Database, and put your own `google-services.json` in the `app/` folder.
4. For Sign to Voice, set your server address in `capture2.java`:
   ```java
   private static final String SERVER_URL = "https://your-server/api/begin";
   ```
5. Run the app on a phone, and allow camera and microphone access.

### Server API

The recognition server is not part of this repo. It needs to:

- accept a `POST` request with a JPEG image as the body
- reply with JSON in this form: `{"message": "<word>"}`

## Project structure

```
app/src/main/
├── java/com/example/signdesign/
│   ├── MainActivity.java     # Splash screen
│   ├── page1.java            # Log in / Sign up choice
│   ├── login.java            # Log in screen
│   ├── signup.java           # Sign up form and Firebase
│   ├── options.java          # Choose Sign to Voice or Voice to Sign
│   ├── signcapture.java      # Start of Sign to Voice
│   ├── capture2.java         # Takes the photo and sends it to the server
│   ├── signvoice.java        # Shows the word and shares its audio
│   ├── voicecapture.java     # Speech to text
│   └── voicesign.java        # Shows the sign animation
└── res/
    ├── drawable/             # Sign animations (.webp)
    └── raw/                  # Audio clips (.mp3)
```

## Known limitations

- The log in screen does not check the user's details yet.
- Sign-up saves passwords as plain text. Do not use a real password.
- Voice to Sign works only for the built-in words and needs an exact match.
- Sign to Voice needs a running recognition server.

## Future improvements

- Firebase Authentication for log in and sign up
- On-device sign recognition, so no server is needed
- More words and full sentences

## License

This project is under the MIT License. See the [MIT LICENSE](MIT%20LICENSE) file.
