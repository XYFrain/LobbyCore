package com.xycm.frain.lobbyCore.controller.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

/**
 * 背包保护 — 禁用玩家背包内的移动 / 拖拽。
 */
public class InventoryListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getWhoClicked() instanceof Player player && player.hasPermission("lobbycore.protection.inventory")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        if (event.getWhoClicked() instanceof Player player && player.hasPermission("lobbycore.protection.inventory")) return;
        event.setCancelled(true);
    }
}
