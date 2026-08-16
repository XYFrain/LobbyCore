package com.xycm.frain.lobbyCore.controller.listener;

import com.xycm.frain.lobbyCore.service.MenuService;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

/**
 * 进服行为监听器 — 允许飞行 + 发放时钟。
 */
public class JoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        player.setAllowFlight(true);
        MenuService.giveClock(player);
        player.getInventory().setHeldItemSlot(4);
    }
}
