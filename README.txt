Pulse Visual - Fabric 1.21.11

Build:
1) Generate a template at https://fabricmc.net/develop/template (MC 1.21.11) to get the Gradle wrapper
   (gradlew, gradlew.bat, gradle/). Copy those into this folder.
2) Run: ./gradlew build   (Java 21 required)
3) Jar: build/libs/pulsevisual-1.0.0.jar -> put in .minecraft/mods with Fabric Loader + Fabric API.

If a version in gradle.properties is not found, use the latest numbers from fabricmc.net/develop.
