UNLIMITED TP - Forge 1.12.2 (14.23.5.2860)
Replaces vanilla /tp with a version without the +-30,000,000 limit.
Server-side only (singleplayer works too; you need cheats/op).

OPTION A - GitHub builds it for you (no install)
 1. Create a free GitHub account and a new empty repository.
 2. Upload ALL files from this folder (keep the .github folder and src folder).
    Tip: "Add file > Upload files", drag the unzipped contents in. If the hidden
    .github folder won't upload, create the file .github/workflows/build.yml
    manually in the web editor and paste its content.
 3. Open the "Actions" tab > "Build mod" > latest run > Artifacts > unlimitedtp-jar.
 4. Unzip it, put unlimitedtp-1.0.jar in your mods folder.

OPTION B - Build locally
 1. Install JDK 8 (Java 8 is REQUIRED) and Gradle 4.9.
 2. In this folder run:  gradle setupDecompWorkspace build
 3. Jar is in build/libs/unlimitedtp-1.0.jar

OPTION C - Use the official MDK
 Download the Forge 1.12.2 MDK, copy src/main/java/... and src/main/resources/mcmod.info
 into it (delete the example mod), then run gradlew build.

USAGE: /tp 100000000 500 -250000000    or    /tp ~ 5000 ~
