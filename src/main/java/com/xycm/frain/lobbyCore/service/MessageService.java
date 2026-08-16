package com.xycm.frain.lobbyCore.service;

import com.xycm.frain.lobbyCore.config.MessageConfig;
import com.xycm.frain.lobbyCore.util.ColorUtil;
import org.bukkit.command.CommandSender;

/**
 * 消息发送业务逻辑（静态方法）。
 * <p>
 * 原始文本由 {@link MessageConfig} 提供，本类负责前缀拼接、颜色转换、占位符替换与发送。
 */
public final class MessageService {
    private MessageService() {}

    /** 按 messages yml 的键名发送消息（键不存在或值为空时跳过），自动加前缀并转换颜色。 */
    public static void sendByKey(CommandSender sender, String messageKey) {
        if (messageKey == null) return;
        String message = MessageConfig.get(messageKey, "");
        if (message.isEmpty()) return;

        sender.sendMessage(ColorUtil.colorize(MessageConfig.get("Prefix", "") + message));
    }

    /**
     * 按 messages yml 的键名发送消息，支持占位符替换。
     *
     * @param placeholders 以「占位符, 值」成对传入，如 "{world}", "main"
     */
    public static void sendByKey(CommandSender sender, String messageKey, String... placeholders) {
        if (messageKey == null) return;
        String message = MessageConfig.get(messageKey, "");
        if (message.isEmpty()) return;

        for (int i = 0; i < placeholders.length - 1; i += 2) {
            message = message.replace(placeholders[i], placeholders[i + 1]);
        }
        sender.sendMessage(ColorUtil.colorize(MessageConfig.get("Prefix", "") + message));
    }
}
