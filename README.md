# World Random

A small server-side Fabric mod for Minecraft 26.4 and 26.4.1 that stops the world seed from giving anything away.

Terrain, biomes and caves still come from the seed as normal. Structures, strongholds, ores, ore veins, trees and other features, slime chunks and structure loot all come from a hidden per-world secret instead. Seed maps, seed cracking and `/seed` won't help anyone find a stronghold, diamonds or a slime chunk.

## Usage

Drop the jar into your server's `mods` folder. You only need Fabric Loader, not Fabric API, and players don't need the mod installed.

The first time a world loads, the mod creates `worldrandom.secret` next to `level.dat`. A few things to know:

- **Keep it private.** Anyone with the file can predict everything again.
- **Back it up with the world.** If it's lost, a new one is made and new chunks won't line up with the old ones.
- **Existing worlds** only change in chunks that haven't been generated yet.

## Building

Needs Java 25.

```
./gradlew build
```

The jar ends up in `build/libs/`.
