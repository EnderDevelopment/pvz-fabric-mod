# Plants vs. Zombies Mod

Plants vs. Zombies Mod is a Minecraft mod for the Fabric loader that brings the Plants vs. Zombies theme into your world: a custom "PvZ" creative tab filled with a glowing Sun currency item, Sunflower, Peashooter, and Wall-nut seed packets, placeable plant blocks (Sunflower, Peashooter, Wall-nut), a striped Lawn Turf block, and two zombie entity types, the PvZ Zombie and the Conehead Zombie. All items, blocks, and models come with custom 16x16 pixel-art textures (SVG-based) so everything fits the classic lawn-defense look.

## Install

1. Install Fabric Loader for Minecraft 26.3.
2. Install Fabric API and place it in your `mods` folder.
3. Build the mod from source (for example with Gradle) or download a released JAR.
4. Copy the mod JAR (mod id: `pvz`, version 1.0.0) into your `mods` folder.
5. Launch Minecraft with the Fabric profile.

Requirements: Minecraft 26.3, Fabric Loader 0.20.1 or newer, Fabric API, Java 25 or newer.

## Use

1. Launch the game and open the creative inventory; you will find a "PvZ" tab containing the Sun item, the three seed packets, the plant blocks, and Lawn Turf.
2. Use the seed packet items or place the Sunflower, Peashooter, and Wall-nut blocks directly like any other block.
3. Place Lawn Turf to build your striped lawn battlefield.
4. Use commands such as `/summon pvz:pvz_zombie` or `/summon pvz:conehead_zombie` to spawn zombies and test your defenses.

Note: this version registers the items, blocks, entity types, creative tab, textures, models, and language entries. Gameplay logic such as plant behavior, sun production, pea projectiles, and automatic zombie spawning is not yet implemented in the current source; zombies can be spawned via commands and behave like standard zombies.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ac16f24a-b169-4efe-87b3-84ac3748b2b6?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ac16f24a-b169-4efe-87b3-84ac3748b2b6
