package com.xycm.frain.lobbyCore.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

/**
 * 物品构建工具 — 统一创建带名字 / 描述 / 不可破坏的物品。
 */
public final class ItemUtil {

    private ItemUtil() {
    }

    public static ItemStack build(Material material, String name, List<String> lore) {
        return build(material, name, lore, false);
    }

    public static ItemStack build(Material material, String name, List<String> lore, boolean unbreakable) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(lore);
            meta.setUnbreakable(unbreakable);
            item.setItemMeta(meta);
        }
        return item;
    }
}
