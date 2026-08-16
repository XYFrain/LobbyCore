package com.xycm.frain.lobbyCore.config;

import com.xycm.frain.lobbyCore.LobbyCore;

import java.io.File;

/**
 * 统一管理插件配置文件的初始化与重载。
 * <p>
 * 负责 config.yml 与 messages/<语言>.yml 的落盘与加载。
 */
public final class ConfigManager {

    private ConfigManager() {
    }

    public static void init() {
        load();
        LobbyCore.getInstance().getLogger().info("配置已加载");
    }

    public static void reload() {
        load();
    }

    private static void load() {
        loadMainConfig();
        loadMessageConfig();
    }

    private static void loadMainConfig() {
        File file = new File(LobbyCore.getInstance().getDataFolder(), "config.yml");
        if (!file.exists()) {
            LobbyCore.getInstance().saveResource("config.yml", false);
        }
        MainConfig.loadConfig(file);
    }

    private static void loadMessageConfig() {
        String lang = MainConfig.getLanguage();
        File file = new File(LobbyCore.getInstance().getDataFolder(), "messages/" + lang + ".yml");
        if (!file.exists()) {
            LobbyCore.getInstance().saveResource("messages/" + lang + ".yml", false);
        }
        MessageConfig.loadConfig(file);
    }
}
