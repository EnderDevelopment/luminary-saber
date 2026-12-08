# Luminary Saber – Neon Sword Plugin for Minecraft

Luminary Saber is a lightweight Minecraft server plugin that gives players a glowing neon-themed sword with a single command. The plugin is a Minecraft plugin for Paper servers that adds one custom item: the Neon Sword, a diamond sword with a bold aqua display name, custom lore text, high-level enchantments (Sharpness VII, Sweeping Edge III, Unbreaking X), the unbreakable flag, and a persistent data tag that marks the item as a genuine Neon Sword. It is simple, dependency-free, and works out of the box on modern Paper 1.21 servers.

## Install

1. Build the plugin from source with Maven (Java 21 required):
   - Run `mvn package` in the project root.
   - The compiled JAR is created in the `target` folder as `plugin.jar`.
2. Copy the JAR into your server's `plugins` folder.
3. Restart or reload your Paper server.
4. Confirm in the server console that you see the message: `NeonSword enabled. Use /neonsword to get your sword.`

## Use

1. Join the server as a player.
2. Run the command `/neonsword`.
3. The Neon Sword is added directly to your inventory, and you receive a confirmation message in aqua.
4. The sword never breaks, so you can use it indefinitely.

Notes:
- Only players can receive the sword; the console or command blocks will get a red error message instead.
- The persistent tag (`neon_sword`) stored on the item lets other plugins or your own scripts identify authentic Neon Swords.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ebd3593d-34ff-44cc-8261-cd2ab22e96c0?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ebd3593d-34ff-44cc-8261-cd2ab22e96c0
