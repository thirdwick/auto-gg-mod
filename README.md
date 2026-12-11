# Auto GG

Auto GG is a Minecraft 1.8.9 Forge client mod with settings provided by OneConfig.
It watches the title displayed by the game and sends a chat phrase when it matches
one of the configured end-title keywords.

## Settings

Open OneConfig and select **Auto GG**, or use `/autogg`.

- **Enable Auto GG** is on by default.
- **Phrase** selects a built-in message or **Custom message**.
- **Random phrase** chooses from the built-in messages for each detected end title.
- **Custom phrase** supplies the custom option; it can optionally join random picks.
- **Delay** waits 0–10 seconds before sending.
- **End-title keywords** is a comma- or newline-separated, case-insensitive list; defaults include
  `VICTORY`, `DEFEAT`, `GAME OVER`, and `WINNER`.

Title wording varies by server and localization. Add the relevant text to
**End-title keywords** if your server uses different game-end titles.

## Build

Use JDK 17 or newer to run Gradle, then run
`gradlew.bat :1.8.9-forge:build`. The mod targets Java 8 for Minecraft 1.8.9.
The resulting mod jar is in `versions\1.8.9-forge\build\libs`.
