package com.xycm.frain.lobbyCore.controller.command;

import com.xycm.frain.lobbyCore.service.MessageService;
import com.xycm.frain.lobbyCore.util.PermissionUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * /lobbycore 主命令分发器。
 * <p>
 * 职责：查子命令、统一查权限、调 execute、做 Tab 补全。
 * 子命令自身不再检查权限，保证行为一致。
 */
public final class MainCommand implements TabExecutor {

    private static final MainCommand INSTANCE = new MainCommand();

    private MainCommand() {
    }

    public static MainCommand getInstance() {
        return INSTANCE;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            MessageService.sendByKey(sender, "InvalidArgument");
            return true;
        }

        SubCommand handler = CommandManager.getSubCommands().get(args[0].toLowerCase(Locale.ROOT));
        if (handler == null) {
            MessageService.sendByKey(sender, "InvalidArgument");
            return true;
        }
        if (!PermissionUtil.check(sender, handler.getPermission())) {
            return true;
        }
        if (handler.isPlayerOnly() && !PermissionUtil.playerOnly(sender)) {
            return true;
        }

        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        return handler.execute(sender, rest);
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            // 补全子命令名：有权限的才列出，并按已输入前缀过滤
            String prefix = args[0].toLowerCase(Locale.ROOT);
            return CommandManager.getSubCommands().values().stream()
                    .filter(sc -> sender.hasPermission(sc.getPermission()))
                    .map(SubCommand::getName)
                    .filter(name -> name.startsWith(prefix))
                    .sorted()
                    .collect(Collectors.toList());
        }

        SubCommand handler = CommandManager.getSubCommands().get(args[0].toLowerCase(Locale.ROOT));
        if (handler == null) {
            return List.of();
        }
        if (!sender.hasPermission(handler.getPermission())) {
            return List.of();
        }
        return handler.tabComplete(sender, args);
    }
}
