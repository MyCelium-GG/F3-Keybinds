# Changelog

All notable changes to F3 Keybinds are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
F3 Keybinds is versioned semantically (`MAJOR.MINOR.PATCH`).
It runs on Minecraft 26.4 (Fabric only for now), 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.1.4] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.1.3] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.1.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.1.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.1.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.0.0] - 2026-11-20

### Added
- A key of its own for every F3 shortcut, in Controls under Debug: chunk borders, hitboxes, advanced tooltips, reload chunks, reload resource packs, clear chat, copy location, copy data, game mode switcher, cycle spectator, debug options, lost focus pause, profiling, the charts, the lightmap texture, the dumps and (on 26.3) improved transparency. They work without holding F3 and start unbound.
- The game mode switcher works with one key: press it again for the next mode, Enter, Space or a click to pick. The hint shows your key.
- Installed without Mycel, the game still starts: the mod stays off and tells you in chat that Mycel is missing, with a download link.
- 11 languages.
