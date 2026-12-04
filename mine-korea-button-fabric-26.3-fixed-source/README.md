# Mine Korea Button — Fabric 26.3 (fixed source project)

This is a **source project**, not a ready-to-install mod JAR.

## Why the previous file crashed
The earlier rename-to-JAR archive contained a zero-byte `TitleScreenMixin.class`.
Mixin therefore reported that `TitleScreenMixin` was missing its `@Mixin` annotation.
The Java source in this project contains the annotation, but it must be compiled into
a real class file by the Fabric Loom build.

## Build
Requirements:
- Minecraft Java Edition 26.3
- Java 25
- Fabric Loader compatible with Minecraft 26.3
- Gradle 9.6+ (or use the Gradle wrapper if one is added)

From this folder run:

    gradle build

The built mod should appear in:

    build/libs/

Install the generated `.jar` in the Minecraft `mods` folder.

**Do not rename this source ZIP to `.jar`.** It must be compiled first.
