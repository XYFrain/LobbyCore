package com.xycm.frain.lobbyCore.model;

import org.bukkit.Material;

import java.util.List;

/**
 * 菜单条目模型：菜单中的一个可点击物品。
 */
public final class MenuItem {

    private final int slot;
    private final Material material;
    private final String name;
    private final List<String> lore;
    private final String server;

    public MenuItem(int slot, Material material, String name, List<String> lore, String server) {
        this.slot = slot;
        this.material = material;
        this.name = name;
        this.lore = lore;
        this.server = server;
    }

    public int getSlot() {
        return slot;
    }

    public Material getMaterial() {
        return material;
    }

    public String getName() {
        return name;
    }

    public List<String> getLore() {
        return lore;
    }

    public String getServer() {
        return server;
    }
}
