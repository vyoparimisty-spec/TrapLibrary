TRAP LIBRARY — FABRIC 26.2 CLOUD BUILD STARTER

This is a starter Fabric project plus a GitHub Actions workflow. It is NOT a verified compiled JAR yet.

WHAT IT CURRENTLY IMPLEMENTS
- Fabric mod metadata for Minecraft 26.2
- /traplibrary command
- /traplibrary categories command
- GitHub Actions workflow intended to build with Java 25 and Gradle 9.5.1

IMPORTANT
The earlier Trap Library ZIP is a blueprint catalog. This source project is a separate first mod build.
This first build is deliberately a small compile/test milestone, not yet the complete 100-blueprint in-game GUI.
The 26.2 toolchain/API is new; the first cloud build is the compatibility check. If it fails, the GitHub Actions log will show the exact error and the source can be corrected.

PHONE-ONLY BUILD OVERVIEW
1. Sign in to GitHub in your browser and create a new empty repository named TrapLibrary.
2. Extract this ZIP on your phone.
3. Upload the contents of this folder (not the outer folder itself) to the repository, preserving the .github and src folders.
4. Open the repository's Actions tab.
5. Open "Build Trap Library" and choose "Run workflow" if it did not start automatically.
6. When the run succeeds, open the run, scroll to Artifacts, and download TrapLibrary-Fabric-26.2.
7. Extract the downloaded artifact and copy the JAR into the Minecraft instance's mods folder.

Do not install this source ZIP in the mods folder. Only the JAR produced by a successful build belongs there.
