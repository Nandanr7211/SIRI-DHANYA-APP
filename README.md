# Siri-Dhanya Hub

Siri-Dhanya Hub is a production-ready Android application designed to bridge the gap between millet farmers and consumers. It leverages modern Android technologies and Generative AI to promote millet awareness, provide live market data, and connect users with local producers.

## Features
- **Mandi Watch**: Live tracking of millet prices across various markets with trend analysis.
- **Recipe Lab**: A collection of traditional and modern millet recipes with detailed steps.
- **Health Benefits**: Informative section on the nutritional value of different millets.
- **Direct Buy**: Connect directly with farmers and Farmer Producer Organizations (FPOs).
- **AI Assistant**: A Gemini-powered chatbot to answer all your agriculture and nutrition queries.
- **Favorites**: Save your preferred recipes, farmers, and health tips for quick access.

## Tech Stack
- **Language**: Kotlin
- **Architecture**: MVVM + Clean Architecture
- **UI**: Material Design 3, XML Layouts, Navigation Component
- **Dependency Injection**: Hilt
- **Backend**: Firebase (Firestore, Auth, Storage)
- **Local Cache**: Room Database
- **AI**: Google Gemini API
- **Image Loading**: Glide

## Setup Instructions

### Firebase Setup
1. Create a new project on [Firebase Console](https://console.firebase.google.com/).
2. Add an Android app with package name `com.siridhanyahub`.
3. Download `google-services.json` and place it in the `app/` directory.
4. Enable Email/Password authentication.
5. Create a Firestore database and add the required collections (`mandi_prices`, `recipes`, etc.).

### Gemini API Setup
1. Get an API key from [Google AI Studio](https://aistudio.google.com/).
2. Replace `YOUR_API_KEY` in `AppModule.kt` with your actual key.

## Future Enhancements
- Multi-language support (Kannada, Hindi, etc.).
- Offline mode for mandi prices.
- Payment gateway integration for direct purchases.
- Farmer community forum.

## License
MIT License
