package com.xycm.frain.lobbyCore.controller.listener;

import com.xycm.frain.lobbyCore.model.MenuHolder;
import com.xycm.frain.lobbyCore.service.MenuService;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

/**
 * 时钟菜单监听器 — 处理菜单界面内的点击。
 */
public class MenuListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().getTopInventory().getHolder() instanceof MenuHolder) {
            MenuService.handleClick(event);
        }
    }
}
