# AntiBlow

A free Paper plugin that protects armor, tools, and items from explosions, fire, cactus, and lava.

## Why This Plugin?

I noticed that some developers sell similar plugins. Which is a total **SCAM**! AntiBlow is **completely free** and **open source** an alternative for everyone who doesn't want to pay for premium plugins that aren't premium.
(Please stop paying for Developers that charge you for those things)

## Features

- **Armor:** Netherite, Diamond, Gold, Iron, Leather, Chainmail
- **Tools:** Pickaxe, Shovel, Hoe, Sword, Axe (all materials)
- **CPVP Items:** End Crystal, Obsidian, Glowstone, Respawn Anchor
- **Protection from:** Explosion, Fire, Cactus, optional Lava
- **No burn effect** on protected items
- **Fully configurable** – each category and item can be toggled individually

## Installation

1. Download the latest JAR from the release or build it yourself with `./gradlew build`
2. Place the file in your Paper server's `plugins/` folder
3. Restart the server or use `/reload`
4. The config will be created at `plugins/AntiBlow/config.yml`

## Configuration

```yaml
Blow: true
Fire: true
Cactus: true
IncludeLava: false

Armour:
  Netherite: true
  Diamond: true
  Gold: true
  Iron: true
  Leather: true
  Chainmail: true

Tools:
  Pickaxe: true
  Shovel: true
  Hoe: true
  Sword: true
  Axe: true

cpvp:
  EndCrystal: true
  Obsidian: true
  Glowstone: true
  RespawnAnchor: true
```

## Building

```bash
./gradlew build
```

The JAR will be in `build/libs/`.

## Requirements

- **Paper** 1.21+
- **Java** 21

## Credits

- **Author:** Statix
- **Github:** [Statsly-org](https://github.com/Statsly-org)

## License

This project is free to use. You can use it on your server without paying anything.