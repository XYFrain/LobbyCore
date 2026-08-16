package com.xycm.frain.lobbyCore.controller.command.lobby;

import com.xycm.frain.lobbyCore.controller.command.SubCommand;
import com.xycm.frain.lobbyCore.model.Result;
import com.xycm.frain.lobbyCore.service.MessageService;
import com.xycm.frain.lobbyCore.service.ReloadService;
import org.bukkit.command.CommandSender;

/**
 * /lobbycore reload —— 重载配置。
 */
public final class ReloadCommand implements SubCommand {

    private static final ReloadCommand INSTANCE = new ReloadCommand();

    private ReloadCommand() {
    }

    public static ReloadCommand getInstance() {
        return INSTANCE;
    }

    @Override
    public String getName() {
        return "reload";
    }

    @Override
    public String getDescription() {
        return "重载配置";
    }

    @Override
    public String getPermission() {
        return "lobbycore.command.reload";
    }

    @Override
    public boolean execute(CommandSender sender, String[] args) {
        Result result = ReloadService.reload();
        MessageService.sendByKey(sender, result.getMessageKey(), result.getPlaceholders());
        return true;
    }
}
