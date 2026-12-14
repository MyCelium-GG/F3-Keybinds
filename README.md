![F3 Keybinds](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/f3-keybinds"><img src="https://img.shields.io/curseforge/dt/1819570?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/f3-keybinds/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20only-8E44AD?style=flat-square" alt="Client only">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/f3keybinds/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/F3-Keybinds/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/F3-Keybinds?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/f3keybinds/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![Chunk borders and hitboxes turned on with one key each, with vanilla's chat messages](docs/img/page/chunk-borders-hitboxes.png)

![What it does](docs/img/page/h-what-it-does.png)

Minecraft hides useful things behind F3 shortcuts, like F3 + G for chunk borders or F3 + B for hitboxes. On many laptops and small keyboards F3 only works together with Fn, and then Fn + F3 + G often does nothing at all. F3 Keybinds puts each of these shortcuts on one key that you choose.

![How to set it up](docs/img/page/h-how-to-set-it-up.png)

1. Open **Options**, then **Controls**, then **Key Binds**, and scroll to **Debug**
2. Each F3 shortcut now has a second entry that ends in **(no F3)**
3. Click it and press the key you want

All new keys start empty, so nothing changes until you set one. The normal F3 combinations keep working.

![What you can bind](docs/img/page/h-what-you-can-bind.png)

- Chunk borders, hitboxes and advanced tooltips
- Reload chunks and resource packs
- The game mode switcher, and switching to spectator and back
- Copy your location or the data of what you look at
- Clear the chat
- Keep the game running when you switch to another window
- Profiling, the FPS and network charts, and the other debug tools

![The game mode switcher](docs/img/page/h-the-game-mode-switcher.png)

Normally you hold F3 and let go to choose. With one key it works like this: press it to open the switcher, press it again to move on, and confirm with Enter, Space or a click.

![The game mode switcher opened with the K key, showing K Next](docs/img/page/game-mode-switcher.png)

![Fair on servers](docs/img/page/h-fair-on-servers.png)

Each key runs Minecraft's own code. If a server blocks chunk borders and hitboxes, they stay blocked here too.

![How to install](docs/img/page/h-how-to-install.png)

Put F3 Keybinds and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. It runs only in your own game, so it works on every server.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

![Settings](docs/img/page/h-settings.png)

The settings are in `config/f3keybinds.json`. You can also change them in game: from the mod list, on Fabric with Mod Menu, or with `/mycel set f3keybinds`.

| Setting | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Turns all F3 Keybinds keys on or off. Vanilla's F3 combos work either way. |

Every detail is on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/f3keybinds/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![More from MyCelium](docs/img/page/h-more-from-mycelium.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/bread-fps"><img src="docs/img/page/b-bread.png" alt="Bread" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-server-list"><img src="docs/img/page/b-better-server-list.png" alt="Better Server List" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/dark-mode"><img src="docs/img/page/b-dark-mode.png" alt="Dark Mode" height="45"></a>
</p>
