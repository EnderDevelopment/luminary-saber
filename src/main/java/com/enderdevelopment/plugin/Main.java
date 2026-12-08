package com.enderdevelopment.plugin;

import java.util.List;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private NamespacedKey neonKey;

    @Override
    public void onEnable() {
        neonKey = new NamespacedKey(this, "neon_sword");
        getLogger().info("NeonSword enabled. Use /neonsword to get your sword.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NeonSword disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can hold the neon sword.").color(NamedTextColor.RED));
            return true;
        }
        player.getInventory().addItem(createNeonSword());
        player.sendMessage(Component.text("You received the Neon Sword!", NamedTextColor.AQUA));
        return true;
    }

    private ItemStack createNeonSword() {
        ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta == null) {
            return sword;
        }

        meta.displayName(Component.text("NEON SWORD", NamedTextColor.AQUA)
                .decorate(TextDecoration.BOLD)
                .decoration(TextDecoration.ITALIC, false));

        meta.lore(List.of(
                Component.text("It hums with electric light.", NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),
                Component.text("Forged in a cyber-forge.", NamedTextColor.DARK_PURPLE)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        meta.setUnbreakable(true);

        Enchantment sharpness = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("sharpness"));
        Enchantment sweepingEdge = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("sweeping_edge"));
        Enchantment unbreaking = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("unbreaking"));
        if (sharpness != null) {
            meta.addEnchant(sharpness, 7, true);
        }
        if (sweepingEdge != null) {
            meta.addEnchant(sweepingEdge, 3, true);
        }
        if (unbreaking != null) {
            meta.addEnchant(unbreaking, 10, true);
        }

        meta.getPersistentDataContainer().set(neonKey, PersistentDataType.BYTE, (byte) 1);

        sword.setItemMeta(meta);
        return sword;
    }
}
