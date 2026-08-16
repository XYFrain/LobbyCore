package com.xycm.frain.lobbyCore.controller.command;

import org.bukkit.command.CommandSender;

import java.util.Collections;
import java.util.List;

/**
 * 子命令接口 — /lobbycore <子命令> 的命令契约。
 * <p>
 * 权限检查不写在实现类里，由分发层（MainCommand）统一处理。
 */
public interface SubCommand {

    /** 子命令名称（小写），是 /lobbycore <name> 的匹配键。 */
    String getName();

    /** 简短描述，用于帮助信息。 */
    String getDescription();

    /** 用法示例（如 "<名称>"），无参数时返回空字符串。 */
    default String getUsage() {
        return "";
    }

    /** 执行此命令所需的权限节点（格式：lobbycore.command.<命令名>）。 */
    String getPermission();

    /**
     * 执行子命令逻辑（权限已在分发层检查过）。
     *
     * @param sender 命令发送者
     * @param args   剩余参数数组（不含子命令名本身）
     * @return 命令是否已处理（true 时 Bukkit 不再显示用法提示）
     */
    boolean execute(CommandSender sender, String[] args);

    /** 此命令是否只能由玩家执行（控制台不能执行）。 */
    default boolean isPlayerOnly() {
        return false;
    }

    /**
     * 自定义 Tab 补全。返回空列表时走分发层的默认补全。
     *
     * @param sender 命令发送者
     * @param args   完整参数数组（含子命令名本身，即 args[0] 是子命令名）
     */
    default List<String> tabComplete(CommandSender sender, String[] args) {
        return Collections.emptyList();
    }
}
