# Scrap2pc

Android-to-desktop compatibility wrapper for Scrap 2, using bytecode transformation and patching to run the application natively on desktop.

Scrap2pc is a compatibility layer and wrapper for the game 'Scrap 2' to allow you to launch the game natively on Windows or Linux.

Rather than distributing the final patched game, Scrap2pc only contains the instructions to be able to patch the game and launch it. This helps to prevent IP and copyright issues.

---

## Installation & Running

Tutorial: https://youtu.be/dKEVliiL2iA

Currently, you cannot install Scrap2pc, installation will be supported later.

You can still run the game by follow these steps:

1. Download the latest packaged release from the 'Releases' tab in GitHub
2. Extract the packaged project
3. Run 'run.bat' or 'run.sh'
4. Wait until a GUI opens (not the terminal)
5. Press 'Choose file...' and select the game apk
6. Press 'Patch', this can take some time. If a task turns red, read the "Errors & Troubleshooting" section below.
7. When all tasks are done, press 'Run'. If the game opens, close it and move on. If the game does not open, or it turns red, read the "Errors & Troubleshooting" section below.
8. Close the window.
9. In the folder, press 'run_game.bat' or 'run_game.sh' to open the game. If the game opens, you are done. If the game does not open, read the "Errors & Troubleshooting" section below.

When you want to open the game in the future, just run 'run_game.bat' or 'run_game.sh'.

---

### Errors & Troubleshooting

If you have encountered an error, and you were not able to fix it yourself, follow these steps:

Take screenshots that are relevant to the issue, such as the launcher gui.
If there is a terminal window, copy and paste everything from it into a file.

1. Visit the project's GitHub repository (you are likely already here).
2. Open the 'issues' tab.
3. Press "New issue".
4. Fill out a title and description, the description should describe the problem clearly.
5. Attach the screenshots and the text file containing the terminal output.
6. Press "Create", and wait until someone helps you, or the issue is fixed by a developer.

<br>

If you're a developer and have fixed an issue yourself, please consider creating a Pull request to help out everyone else!

---

## Features

- **Automatic Bytecode Transformation:** Uses dex2jar to convert the Android apk into Java bytecode.
- **Compatibility Wrapper:** Translates android and OpenGL APIs into PC compatible versions.
- **Native libGDX Backend Replacement:** Replaces the android libGDX with the PC native libGDX.
- **Cross-Platform Support:** Works on Windows and Linux, macOS support is not guaranteed or prioritized.


|    Feature     | Status |
|:--------------:|:------:|
|  Mouse Input   |   ✅    |
| Keyboard Input |   ✅    |
|  Pinch Input   |   ❌    |
|   Networking   |   ✅    |
|   Save Files   |   ✅    |
| Advertisements |   ✅    |
| Save-On-Close  |   ✅    |

---

## How it Works

Scrap2pc uses a transformation, patching, and wrapping, to run the android version natively on PC.

**How it works step by step:**

1. You provide the game apk.
2. Assets and translation files are automatically extracted.
3. A modified version of dex2jar turns android Dalvik bytecode into regular Java bytecode.
4. A custom wrapper and compatibility layer modifies the entry-point and the games code directly on the classpath; aka the game jar is never modified.

---

## <u>**Experimental**</u> Modding

An experimental modding API will be developed alongside Scrap2pc.

It will use SpongePowered Mixins and the FabricLoader to load mods and transform bytecode.

---

## Requirements

- A legally obtained copy of the 'Scrap 2' apk (version 12.3)
- JDK 8 (bundled if using packaged version)
- A stable internet connection

---

## ⚠️ Disclaimer ⚠️

Scrap2pc does not include, distribute, download, or bundle any version of the game's apk, source code, assets, or libraries.

Users are required to supply their own legally obtained apk to be able to use this software.

Scrap2pc is an independent compatibility project and is not affiliated with or endorsed by Schrott Games.

---

## License

See LICENSE for licensing information about Scrap2pc.

NOTE: this license only applies to the Scrap2pc project, NOT 'Scrap 2' or 'dex2jar' or any other third party software.

---
