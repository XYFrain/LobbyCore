package com.xycm.frain.lobbyCore;

import com.xycm.frain.lobbyCore.config.ConfigManager;
import com.xycm.frain.lobbyCore.controller.command.CommandManager;
import com.xycm.frain.lobbyCore.controller.listener.ListenerManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class LobbyCore extends JavaPlugin {

    private static LobbyCore instance;

    @Override
    public void onEnable() {
        instance = this;
        // 1. 加载配置文件
        ConfigManager.init();
        // 2. 注册命令
        CommandManager.register();
        // 3. 注册监听器
        ListenerManager.register();
        // 4. 注册跨服传送插件通道（BungeeCord / Velocity 兼容）
        getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    public static LobbyCore getInstance() {
        return instance;
    }
}
