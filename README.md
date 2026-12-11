# MovableLoadstones

[![Java](https://img.shields.io/badge/Java-25-brightgreen)](https://www.java.com/)
[![Minecraft](https://img.shields.io/badge/Minecraft_Java_Edition-26.3+-blue)](https://www.minecraft.net/)
[![API](https://img.shields.io/badge/API-PaperMC-white)](https://papermc.io/)
[![bStats](https://img.shields.io/badge/bStats-Active-blue)](https://bstats.org/plugin/bukkit/MovableLodestones/35983)
[![Plugin](https://img.shields.io/badge/Type-Plugin-yellow)](#)
[![License](https://img.shields.io/badge/License-GPLv3-lightgrey)](https://www.gnu.org/licenses/gpl-3.0.en.html#license-text)
[![Open Source](https://img.shields.io/badge/Open%20Source-Yes-brightgreen)](https://opensource.org/)
[![Modrinth](https://img.shields.io/badge/Available%20on-Modrinth-00AF5C?logo=modrinth)](https://modrinth.com/project/movablelodestones)
[![Available on GitHub](https://img.shields.io/badge/Available_on-GitHub-181717?logo=github&logoColor=white)](https://github.com/mxiwbr/movable-lodestones)

MovableLodestone is a lightweight PaperMC plugin that lets pistons push and pull lodestones, which are normally immovable in vanilla Minecraft.

Moving a lodestone still unlinks any compasses pointing to it, but with the lodestone teleport mechanic discovered by DanCraftHero, that can be pretty useful. Therefore with this plugin, you can activate redstone contraptions thousands of blocks away with a simple click of a button.

## Installation

1. Download the latest .jar from [Modrinth](https://modrinth.com/project/movablelodestones/versions)
   or [GitHub](https://github.com/mxiwbr/movable-lodestones/releases)
2. Place it in your server's `plugins` folder

## Commands

| Command                  | Description                                                                    | Permission |
|--------------------------|--------------------------------------------------------------------------------|------------|
| `/movablelodestones help`         | Shows a command overview in the ingame chat.                                | OP         |
| `/movablelodestones version`      | Shows the current plugin version in the ingame chat and checks for updates.    | OP         |
| `/movablelodestones update`      | Updates the plugin if a new version is available. The optional parameter 'restart' can be used to automatically restart the server afterwards.    | OP         |

## Supported Versions

- PaperMC on Minecraft Versions 26.3 - 26.4
- PurpurMC on Minecraft Versions 26.3 - 26.4

## Disclaimer
Since plugins are server-side and vanilla clients don't expect lodestones to move, the animation may look a bit glitchy while one is being pushed. This is purely visual and doesn't affect the functionality.

## Help
If you need any help, please feel free to open an issue: [Open an issue](https://github.com/mxiwbr/movable-lodestones/issues)

## bStats

This plugin uses [bStats](https://bstats.org/) to collect **anonymous statistics** like player counts and server
versions.  
All data collected is **anonymous and secure**, helping to improve the plugin.  
If you don't want the plugin to send data, disable bStats in the config.yml.

## License

This plugin is licensed under the **GNU General Public License v3**.

- You are free to **use, modify, and redistribute** the plugin **under the same GPLv3 license**.
- **Uploading** or sharing the plugin **without proper modifications** is **strictly prohibited**.
- You must always provide **credit to the original author**.
- For more information, see the full license: [GNU GPL v3](https://www.gnu.org/licenses/gpl-3.0.en.html)

## Credits & Dependencies

### Author

Developed with ❤ by [**mxiwbr**](https://github.com/mxiwbr)
