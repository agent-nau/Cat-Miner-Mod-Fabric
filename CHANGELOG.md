# Changelog

Notable changes to Cat Miner are recorded here.

## [1.0.1] - 2026-12-02

### Fixed

- Fixed the mining avatar crash caused by referencing a mixin-package sprite helper from the renderer mixin.
- Moved the sprite renderer helper into the normal client package and excluded it from mixin transformation.
- Updated third-person billboard sizing to keep the cat at the correct height while widening it to match the sprite proportions.
- Improved the cat's camera-facing orientation while mining.

## [1.0.0] - 2026-12-02

### Added

- Replaced the player's third-person avatar with an animated 2D cat while mining.
- Added separate front-facing and back-facing cat animations.
- Looped the animation for the duration of a mining session and restored the normal avatar when mining stops.
- Synchronized mining states between the server and modded clients for multiplayer.
- Added Minecraft 26.3 and Fabric setup documentation.