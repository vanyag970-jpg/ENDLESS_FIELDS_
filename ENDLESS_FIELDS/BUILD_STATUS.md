# Build status

Updated source package for Minecraft 1.20.1 / Forge 47.2.0. Added a Windows build helper (`build_mod.bat`) that checks for Java 17, downloads Gradle 8.1.1 locally when needed, and runs `build`. Whale event timing is now 6000 game ticks (about five minutes at 20 TPS), and the particle/sound are sent to the player who triggered the event.

This environment has Java 21 but no Gradle and no network access, so the Forge dependencies could not be downloaded and the project could not be compiled or runtime-tested here. The archive is an improved source project, NOT a prebuilt installable JAR.
