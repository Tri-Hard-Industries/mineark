# Nitwit Only

A small server-side Fabric mod for Minecraft 26.3. Every newly spawned villager becomes a green-robed nitwit, including villagers spawned by structures, spawn eggs, commands, spawners, and breeding. Bred babies receive the nitwit profession after vanilla sets their baby age, and keep normal baby growth behavior. Nitwits cannot acquire another profession from a job site, so workstations do not make them employable. Their biome-specific villager type is preserved.

Trading is disabled for all villagers, including villagers already saved in a world. Existing professions and offers are preserved. Wandering traders, breeding conditions, structures, and other game rules are unchanged.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API for Minecraft 26.3
- Java 25 or newer to run Minecraft and build the mod

## Download

The checked-in JAR predates the trading fix. Build the current source as described below and place the newly built JAR in the Fabric `mods` folder alongside Fabric API.

## Build

Run `./gradlew build` from this folder. The JAR is written to `build/libs/nitwit-only-1.0.0.jar`.
