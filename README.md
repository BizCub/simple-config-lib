![banner.png](https://github.com/user-attachments/assets/c4ecf277-ba9a-4f5c-bb00-18e7f3689057)

# Simple Config Lib

**Simple Config Lib** generates an in-game settings screen from a Java class and saves the settings in JSON files. The same configuration class works on **Fabric**, **Forge** and **NeoForge**.

See the [Simple Config Lib Wiki](https://github.com/BizCub/simple-config-lib/wiki) for documentation and code examples.

---

## Who It's For

- **Mod developers** can define settings once and let the library build the screen and handle file storage.
- **Players** can change settings in supported mods and customize the [editor](https://github.com/BizCub/simple-config-lib/wiki/Editor-Settings).

---

## Features

- Automatic translation keys based on the configuration structure.
- Search settings with **Ctrl+F**. Find items, blocks, or custom options by name or ID in dropdowns with icons.
- List entries can show translated names that update as you type.
- Right-click a setting to reset it or enter an exact slider value. Drag list entries to reorder them.
- Decimal sliders, text length limits, and options that can be disabled or hidden based on other settings.
- Live previews of client settings with the option to discard changes.
- Server-side configurations synchronized across the network: a config marked as server-side is stored on the server, sent to every player on join, and shown to clients as read-only unless they have operator permissions.
- Server and common settings are edited in a draft. The editor shows the save result and keeps changes available for retry if saving fails.

---

## Dependencies

**Fabric** requires **Fabric API**. **Forge** and **NeoForge** need no additional dependencies.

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
[Report a bug or suggest a feature on GitHub](https://github.com/BizCub/simple-config-lib/issues).

---

## Project Status

I created Simple Config Lib for my own mods when many other configuration libraries stopped supporting Forge on newer Minecraft releases.

I still maintain the library and add new features.

<!-- BEGIN: support -->

## Support

If you enjoy my projects, consider supporting their development!

[![Support me on Ko-fi](https://i.postimg.cc/SQ5ZLKg5/support-me-on-kofi-beige.png)](https://ko-fi.com/X8X71FI3YO)

<!-- END: support -->
