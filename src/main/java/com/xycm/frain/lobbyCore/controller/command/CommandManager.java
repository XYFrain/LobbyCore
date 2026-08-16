package com.xycm.frain.lobbyCore.controller.command;

import com.xycm.frain.lobbyCore.LobbyCore;
import com.xycm.frain.lobbyCore.controller.command.lobby.ReloadCommand;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 命令注册入口：创建所有子命令，注册 /lobbycore 主命令。
 */
public final class CommandManager {

    private static final Map<String, SubCommand> subCommands = new LinkedHashMap<>();

    private CommandManager() {
    }

    public static void register() {
        subCommands.put(ReloadCommand.getInstance().getName(), ReloadCommand.getInstance());

        LobbyCore.getInstance().getCommand("lobbycore").setExecutor(MainCommand.getInstance());
        LobbyCore.getInstance().getCommand("lobbycore").setTabCompleter(MainCommand.getInstance());
    }

    /** 全局访问点：返回所有子命令。 */
    public static Map<String, SubCommand> getSubCommands() {
        return subCommands;
    }
}
