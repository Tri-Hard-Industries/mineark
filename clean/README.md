# MineArk Clean

Fabric mod for Minecraft 26.3. It preserves natural Overworld terrain, skips vanilla structure generation, blocks Nether portal formation and End portal activation, prevents portal travel outside the Overworld, and rejects vanilla living mobs except cats and wolves while allowing players and modded entities. Cats and wolves can spawn, be tamed and bred, and the wolf can use wolf armor. Their spawn eggs, bones, and raw cod and salmon remain available. All advancements are disabled. Vanilla End/Nether content and other mob-related content (including mob blocks, heads, skulls, spawn eggs, spawners, and common mob drops) are hidden from creative tabs, blocked from placement or use, and removed from dropped item entities. Forbidden blocks are cleared from loaded chunks and rejected when world generation or commands try to place them. Registry entries remain intact for compatibility.

Build with Java 27 by running:

```sh
./gradlew build
```

The player-facing mod JAR is [mineark-clean-0.1.0.jar](mineark-clean-0.1.0.jar) in this folder.
