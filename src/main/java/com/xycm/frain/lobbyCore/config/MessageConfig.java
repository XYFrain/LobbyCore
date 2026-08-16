package com.xycm.frain.lobbyCore.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

/**
 * messages/<语言>.yml 对应的配置类。
 * <p>
 * 统一通过 get(path, default) 按 key 取值，返回原始字符串，不做格式化或颜色处理。
 * 发送由 {@link com.xycm.frain.lobbyCore.service.MessageService} 负责。
 */
public final class MessageConfig {

    private static FileConfiguration messages;

    private MessageConfig() {
    }

    static void loadConfig(File file) {
        messages = YamlConfiguration.loadConfiguration(file);
    }

    /** 按 key 取消息，未配置时返回 {@code defaultValue}。 */
    public static String get(String path, String defaultValue) {
        return messages.getString(path, defaultValue);
    }
}
