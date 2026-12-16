# Vigesco Core

Build this NeoForge mod for Minecraft 1.21.1 with JDK 21. On Windows, use `gradlew.bat` in place of `./gradlew`.
The first build downloads and compiles Minecraft.

```sh
./gradlew clean build
./gradlew runData
./gradlew runGameTestServer
./gradlew runClient
./gradlew runServer
```

The build runs Checkstyle and JUnit. Find the playable JAR in `build/libs` alongside the sources and Javadoc JARs.
Check the GameTest summary for at least one required test. Run the client and dedicated server
in separate terminals. Keep `server-ip=127.0.0.1` in `runs/server/server.properties`.
The development server disables authentication and preserves existing settings.

## Change the mod

Edit `vigesco.toml` for the description, version, licence, and platform versions.
Keep `mod.id` equal to `CoreMod.ID`. The [Gradle conventions](https://github.com/Vigesco/gradle-conventions)
generate the loader descriptor. Add data providers before running `./gradlew runData`.
Commit generated files under `src/generated/resources` and exclude the cache.

Use the filtered [Vigesco release repository](https://maven.vigesco.gg/) for published dependencies.
For optional integrations, add a pinned `compileOnly` dependency and use `additionalRuntimeClasspath` for local testing.
Keep references to optional classes behind a mod presence check.

## Check the guides

Edit the [player guide](docs/players/index.md) and [developer guide](docs/developers/index.md).
Use one plain H1, relative Markdown links with extensions, and absolute HTTPS image URLs.
Run `node scripts/check-docs.mjs ../Website` with the [Website dependencies](https://github.com/Vigesco/Website#publish-a-guide) installed.

The [Website configuration](https://github.com/Vigesco/Website/blob/main/packages/content/sources.json)
already maps both guides to `/mod/core/`. Each guide replaces the site's introduction when Website builds from `main`.
Rebuild [Vigesco](https://vigesco.gg/) and [developer documentation](https://dev.vigesco.gg/) after changes.

## Stage a build locally

Run `./gradlew clean build publishAllPublicationsToStagingRepository`.
Inspect `build/staging/gg/vigesco/vigesco-core/`. For a local release rehearsal,
change the version in `vigesco.toml` to a stable version before staging. Restore the development version afterwards.

The licence field uses the conventions example's temporary "All Rights Reserved" value.
Choose a licence and add the licence file before distribution.
The [central publisher](https://github.com/Vigesco/maven/blob/main/docs/publication.md)
currently accepts only Gradle conventions releases. Mod releases require upstream registration
and an approved release workflow. Snapshots stay local. This repository has no upload credentials or distribution jobs.

Follow the [contributor instructions](AGENTS.md) and [organisation PR title rules](https://github.com/Vigesco/.github/blob/main/.github/workflows/pr-title.yml).
