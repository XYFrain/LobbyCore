package com.xycm.frain.lobbyCore.controller.listener;

import com.xycm.frain.lobbyCore.service.MenuService;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

/**
 * 交互保护 — 统一拦截玩家点击类交互与副手交换。
 * <p>
 * 覆盖：方块/空气点击（开箱、按钮、放置、使用物品等）、实体右键、F 键换手。
 * 唯一例外：右键时钟打开菜单（所有玩家可用）。
 */
public class InteractListener implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        // 右键时钟 → 打开菜单（唯一例外，所有玩家可用）
        if ((event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) && event.getItem() != null && event.getItem().getType() == Material.CLOCK) {
            event.setCancelled(true);
            MenuService.open(event.getPlayer());
            return;
        }
        if (event.getPlayer().hasPermission("lobbycore.protection.interact")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        if (event.getPlayer().hasPermission("lobbycore.protection.interact")) return;
        event.setCancelled(true);
    }

    @EventHandler
    public void onSwapHandItems(PlayerSwapHandItemsEvent event) {
        if (event.getPlayer().hasPermission("lobbycore.protection.interact")) return;
        event.setCancelled(true);
    }
}
