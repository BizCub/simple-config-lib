![banner.png](https://github.com/user-attachments/assets/c4ecf277-ba9a-4f5c-bb00-18e7f3689057)

# Simple Config Lib

**Simple Config Lib** is a library for Minecraft mods designed to handle settings. It lets a developer describe a configuration with an ordinary Java class, after which the library automatically builds an in-game settings screen and takes care of saving and loading the data.

The main goal of the project is to free developers from routinely implementing a settings system and to provide a single, predictable result across all supported platforms.

> The library supports the **Fabric**, **Forge**, and **NeoForge** loaders.

> Detailed documentation is available in the wiki: [Simple Config Lib Wiki](https://github.com/BizCub/simple-config-lib/wiki)

---

## Purpose

The library provides a unified way to work with mod settings, covering configuration description, storage, and display.

Simple Config Lib offers a single approach to solving this task:

- the configuration is described once as a class;
- the settings screen is generated automatically;
- data is saved and loaded without any additional code;
- behavior stays identical on Fabric, Forge, and NeoForge.

This approach lets developers focus on the mod's functionality rather than on the infrastructure behind its settings.

---

## Who It's For

- **Mod developers** — it is intended for those who want to give users a convenient settings screen without spending time implementing the interface and file handling themselves.
- **Players** — the library is a dependency and is usually installed because another mod requires it. Players can also customize the [editor settings](https://github.com/BizCub/simple-config-lib/wiki/Editor-Settings).

---

## Features

- Configuration described at the class level with automatic generation of the settings screen.
- A ready-made settings screen that can be obtained with a single call right after describing the configuration — the library handles building the interface.
- Automatic saving and loading of values without any manual file handling.
- Consistent behavior across all supported loaders.
- Automatic localization based on the configuration structure.
- A rich set of interface elements for representing various data types.
- Search settings with **Ctrl+F**. Find items, blocks, or custom options by name or ID in dropdowns with icons.
- List entries can show translated names that update as you type.
- Right-click a setting to reset it or enter an exact slider value. Drag list entries to reorder them.
- Decimal sliders, text length limits, and options that can be disabled or hidden based on other settings.
- Live previews of client settings with the option to discard changes.
- Server-side configurations synchronized across the network: a config marked as server-side is stored on the server, sent to every player on join, and shown to clients as read-only unless they have operator permissions.
- Server and common settings are edited in a draft. The editor shows the save result and keeps changes available for retry if saving fails.

---

## Installation

On the **Fabric** loader, **Fabric API** must be installed additionally for the library to work. On **Forge** and **NeoForge**, no additional dependencies are required.

---

## FAQ

**Do players need to install the library?**
Install it if another mod requires it or offers optional settings through Simple Config Lib. No initial setup is required.

**Can the library be added to modpacks?**
Yes. The library can be included in modpacks as long as a link to its original page is provided.

**Does the library conflict with other mods?**
If you encounter a compatibility issue, please report it on [GitHub](https://github.com/BizCub/simple-config-lib/issues) with the affected mods and their versions.

**Do I need to write different code for different versions and loaders?**
You can share configuration classes across loaders. [Screen registration](https://github.com/BizCub/simple-config-lib/wiki/Opening-the-Screen) depends on the loader and Minecraft version.

**Where do I report bugs and suggestions?**
Bugs and suggestions can be reported on GitHub.

---

## Project Status

Simple Config Lib was originally created for my own projects. I had to take it on because many existing libraries stopped supporting Forge on the newest versions of Minecraft.

The project is open and continues to develop: the feature set will expand, and any bugs found will be fixed.