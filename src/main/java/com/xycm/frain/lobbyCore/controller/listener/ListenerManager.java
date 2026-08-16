package com.xycm.frain.lobbyCore.controller.listener;

import com.xycm.frain.lobbyCore.LobbyCore;
import org.bukkit.Bukkit;

/**
 * 监听器管理器 — 注册所有事件监听器。
 */
public final class ListenerManager {

    private ListenerManager() {
    }

    public static void register() {
        Bukkit.getPluginManager().registerEvents(new JoinListener(), LobbyCore.getInstance());
        Bukkit.getPluginManager().registerEvents(new InteractListener(), LobbyCore.getInstance());
        Bukkit.getPluginManager().registerEvents(new DamageListener(), LobbyCore.getInstance());
        Bukkit.getPluginManager().registerEvents(new ItemListener(), LobbyCore.getInstance());
        Bukkit.getPluginManager().registerEvents(new InventoryListener(), LobbyCore.getInstance());
        Bukkit.getPluginManager().registerEvents(new MenuListener(), LobbyCore.getInstance());
    }
}
