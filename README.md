# Crooked Water

A river and swamp creature mod by Oculifelis for Minecraft 1.21.1, NeoForge 21.1.263 or newer within the 21.1 series, and Java 21. Install the same JAR on the client and server for multiplayer.

## Exploring in survival

| Creature | How to meet it | What to try |
| --- | --- | --- |
| Punt | Look for a boat carried by a crab near a bank. A wild Punt needs two reachable banks for its ferry route. | Offer clay while it is resting at a landing, then board with an empty hand. Shear the bindings of a resting Punt to reclaim its boat. |
| Hemstitch | Look for ivory forelegs and silk across a narrow stretch of water. | Cast across the line to provoke its strike. Approach during the three-second recovery with shears to collect silk. |
| Bobbin | Look for a school of red floats. | Cast close to the school. Follow the real line and reel when the thief rolls belly-up. A school diving together signals a nearby Hemstitch windup. |
| Kilnmouth | Look for an orange amphibian working by the bank. | Offer or drop clay nearby. Put a lit campfire within three blocks of its working spot to get gulp pots. |
| Longwake | Watch the fins during extended rain, after about a minute. | Row toward a bank and the fish follows the boat's wake. A parcel peeks out from between its baleen. Each 128-block river area yields one parcel. |

## Building a dock

1. Craft two **slip posts** with a copper ingot over a cross of sticks. Put one on each bank, with open, dry ground beside each post. A ferry route can span up to 32 blocks between posts.
2. Offer a bare Punt any vanilla boat or bamboo raft near the first post. Right-click the far post with a fishing rod to link it. Use the rod on either post to call the Punt, then pay it in clay when it arrives.
3. For a redstone detector, use a **silk span** on two level posts in a straight line, two to six blocks apart. The second post emits a half-second pulse when a boat enters the span. Shear the second post to recover the silk.
4. Place a **gulp pot** with its mouth toward the water. It holds one item, taken out by hand or by a hopper. Use dye to glaze it. Sneak-use a sample item to set its filter. Sneak-use with empty hands to clear it.
5. Open a **waterlogged parcel** to get a **wake vane** and iron nuggets. Set the vane by the dock. It points in the direction of the most recent passing boat or swimmer.

## Trying the demo crossing

In a disposable Creative world with cheats enabled, place the demo over a clear 16 × 7 × 14 area. The template includes a two-bank crossing and four of the river's creatures. Take a fishing rod, a clay ball and a boat.

```mcfunction
/place template crooked_water:ferry_bend ~3 ~ ~3
```

All five creatures have spawn eggs. For a separate Longwake encounter, summon one in open water with room to turn and use `/weather rain`.

## Config

The startup config `crooked_water-startup.toml` has an on/off switch for each creature (Punt, Hemstitch, Bobbin, Kilnmouth, Longwake) and for two block groups (docks, gulp pots). All are on by default. A group that is off registers nothing, including its spawn egg, blocks, items, recipes, loot and spawns. Changes apply after a restart.

## Building and testing

Run Gradle with Java 21. The build produces `build/libs/crooked_water-1.21.1-1.1.1.jar`.

```powershell
.\gradlew.bat build --offline
.\gradlew.bat runRiverTests -PriverTests --offline
```

Run the commands without `--offline` when Gradle needs to populate its cache. The second command runs the NeoForge GameTest server without a game client. The source asset generators are `generate_assets.py` and `generate_crossing.py`.

## Credits

The Soft Cup item texture is based on the raw clay cup texture from ARprod's Delight by ARprod, used under the MIT License. The licence text is in `THIRD-PARTY-NOTICES.md`.
