package com.xycm.frain.lobbyCore.model;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

/**
 * 时钟菜单的 InventoryHolder。
 * <p>
 * 用于区分"菜单界面"和"玩家背包"。
 */
public final class MenuHolder implements InventoryHolder {

    private final Player player;
    private Inventory inventory;

    public MenuHolder(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
