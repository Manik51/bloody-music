# Bloody Music

## 🩸 A Blood-Themed Music Player for Android

**Bloody Music** is a premium, blood-themed music player for Android featuring liquid glass UI, neon ambient lighting, and a unique Blood Drop + Music Note identity. Built with Kotlin and Jetpack Compose, it offers a dark, immersive experience with sophisticated visual effects and smooth animations.

---

## 📱 **Screenshots**

| Screen | Description |
|--------|-------------|
| **Home** | Liquid glass cards with ambient neon lighting |
| **Now Playing** | Full-screen playback with crimson accents |
| **Settings** | Blood-themed preferences and about screen |
| **Splash Screen** | Animated crimson waves + music note emblem |

*(Screenshots to be added after phone installation)*

---

## 🌟 **Features**

### **Visual Design**
- **Blood Drop + Music Note Adaptive Icon** - Unique blood-red icon that merges a drop with a music note
- **Liquid Glass UI** - Reflective rim effects on all cards and panes with subtle glow
- **3-Light Ambient System** - Dynamic lighting that responds to album art
  - Active: Album-art reflection + neon blue (#00B0FF)
  - Idle: Blood crimson (#E53935) + neon blue + deep emerald (#00C853)
- **Neon Ambient Lighting** - Color schemes that adapt to music currently playing

### **Gameplay Features**
- **Smooth Playback** - ExoPlayer integration with gapless audio
- **Material-inspired Controls** - Play, pause, next, previous with blood-red accents
- **Library Management** - Local files, playlists, and music collection organization
- **Dark Mode Optimized** - Full dark theme with #121216 obsidian background

### **Technical**
- **Pure Code Splash Screen** - Vector-based animation (no raster images)
- **Adaptive Icon Support** - Works across all Android versions (API 24+)
- **GitHub Actions** - Automated Release APK builds
- **Open Source Licenses** - GPL-3.0 + 40+ third-party licenses

---

## 🛠️ **Technical Details**

### **Built With**
- **Language**: Kotlin + Jetpack Compose
- **Audio**: ExoPlayer 3
- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 34 (Android 14)
- **Architecture**: Arm64 v8a

### **Project Structure**
```
bloody-music/
├── android/              # Full Kotlin/Compose Android project
├── .github/workflows/    # Automated APK build workflows
├── shared/               # Common UI and logic code
├── LICENCES.txt          # GPL-3.0 + 40+ third-party licenses
└── README.md             # This file
```

### **Key UI Components**
- `Menus.kt` - Main menu with Opening() splash screen
- `NowPlaying.kt` - Currently playing track display
- `About.kt` - Developer info and GitHub link
- `Accents.kt` - Blood red color palette (#B71C1C, #E53935)
- `Wash.kt` - 3-light ambient lighting system
- `Kit.kt` - Liquid glass and card effects
- `Shapes.kt` - Conditional glass/soft card rendering

---

## 📥 **Installation**

### **From Source**
```bash
# Clone the repository
git clone https://github.com/Manik51/bloody-music.git
cd bloody-music

# Build the Release APK
./gradlew :android:assemblePhoneRelease

# The APK will be at:
# android/build/outputs/apk/phone/release/*.apk
```

### **Pre-built APK**
Release APKs are available in the [Releases](https://github.com/Manik51/bloody-music/releases) section.

---

## 🎨 **Branding & Identity**

### **Color Palette**
| Color | Hex | Usage |
|-------|-----|-------|
| **Blood Red** | `#B71C1C` | Primary accent, play buttons, highlights |
| **Crimson** | `#E53935` | Secondary accents, states |
| **Obsidian Dark** | `#121216` | Main UI background |
| **Neon Blue** | `#00B0FF` | Ambient lighting, active states |
| **Emerald** | `#00C853` | Ambient lighting, secondary accents |

### **Typography**
- **Primary Font**: Roboto Mono (monospace, complements Blood language theme)
- **Display Font**: Nunito (rounded, modern for headings)

### **Iconography**
- **App Icon**: Blood Drop + Music Note silhouette (512×512 px scalable vector)
- **Adaptive Icon**: Foreground (blood-drop-note) + Background (charcoal circle)
- **Notification Icon**: 24×24 dp, single color (blood red or white)

---

## 📄 **License**

This project is licensed under the **GPL-3.0 License** - see the [LICENSE](LICENSE) file for details.

The project also includes 40+ third-party licenses in [LICENCES.txt](LICENCES.txt).

---

## 🤝 **Contributing**

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/bloody-feature`)
3. Commit your changes (`git commit -m 'Add some bloody feature'`)
4. Push to the branch (`git push origin feature/bloody-feature`)
5. Open a Pull Request

---

## 📞 **Contact**

- **GitHub**: [@Manik51](https://github.com/Manik51)
- **Repository**: [bloody-music](https://github.com/Manik51/bloody-music)

---

## 🙏 **Acknowledgments**

- Inspired by the need for privacy-first, ad-free music players
- Built with open-source libraries and third-party contributions
- Special thanks to all contributors who helped shape Bloody Music

---

*Bloody Music - Native. Pure. Unstoppable.*

*(c) 2026 Bloody Music Project*