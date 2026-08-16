package com.xycm.frain.lobbyCore.controller.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;

/**
 * 物品保护 — 禁用丢弃与拾取物品。
 */
public class ItemListener implements Listener {

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (event.getPlayer().hasPermission("lobbycore.protection.item")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent event) {
        if (event.getEntity() instanceof Player player && player.hasPermission("lobbycore.protection.item")) return;
        event.setCancelled(true);
    }
}
