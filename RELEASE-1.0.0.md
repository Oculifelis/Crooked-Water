# Crooked Water 1.0.0 release record

| Field | Value |
| --- | --- |
| Credit | Oculifelis |
| Game and loader | Minecraft 1.21.1, NeoForge 21.1.263, Java 21 |
| Source commit | `a5a03987181cf27b8fb13a07510fc56d4b128064` |
| Local artifact | `build/libs/crooked-water-1.21.1-1.0.0.jar` |
| SHA-256 | `b05f7f66130b0fde2194a8e5dcb1bad54b057567cb9e84ece388be8f1bbfedfa` |
| Build command | `.\gradlew.bat build runRiverTests -PriverTests --offline` |
| Packaging | Built successfully. Archive integrity, metadata, five mob classes and spawn eggs, textures, model references, and demo structure verified. |
| Server runtime | All 10 headless NeoForge GameTests passed on December 2, 2026. |
| Client runtime | Visual playtest pending. |
| Installation | Local JAR available for manual installation. |

The tests cover water and bank spawn eligibility, biome spawn entries, the bundled demo crossing, a paid ferry and dry-land drop-off, silk harvesting, Bobbin fishing, firing clay, hopper extraction, dock redstone, wake vane direction, and Longwake's parcel drop.
