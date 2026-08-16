package com.xycm.frain.lobbyCore.controller.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

/**
 * 伤害保护 — 玩家无敌（虚空伤害传回出生点）。
 * <p>
 * 所以实体攻击 / PVP 也会走到这里，无需单独监听。
 */
public class DamageListener implements Listener {

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        // 虚空伤害直接传回出生点
        if (event.getCause() == EntityDamageEvent.DamageCause.VOID) {
            player.teleport(player.getWorld().getSpawnLocation());
        }
        event.setCancelled(true);
    }
}
