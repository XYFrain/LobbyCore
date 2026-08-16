package com.xycm.frain.lobbyCore.service;

import com.xycm.frain.lobbyCore.LobbyCore;
import com.xycm.frain.lobbyCore.config.MainConfig;
import com.xycm.frain.lobbyCore.model.MenuHolder;
import com.xycm.frain.lobbyCore.model.MenuItem;
import com.xycm.frain.lobbyCore.util.ItemUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * 菜单业务逻辑— 发放菜单、打开菜单、处理点击、跨服传送。
 */
public final class MenuService {

    private MenuService() {}

    /** 给玩家发放菜单（已拥有则跳过；直接替换快捷栏正中心 4 号格）。 */
    public static void giveClock(Player player) {
        for (ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.getType() == Material.CLOCK) return;
        }
        ItemStack clock = ItemUtil.build(Material.CLOCK, MainConfig.getMenuName(), List.of(), true);
        player.getInventory().setItem(4, clock);
    }

    /** 打开菜单。 */
    public static void open(Player player) {
        MenuHolder holder = new MenuHolder(player);
        Inventory inventory = Bukkit.createInventory(holder, MainConfig.getMenuSize(), MainConfig.getMenuTitle());
        holder.setInventory(inventory);

        // 放入菜单物品
        for (MenuItem item : MainConfig.getMenuItems()) {
            inventory.setItem(item.getSlot(), ItemUtil.build(item.getMaterial(), item.getName(), item.getLore()));
        }

        player.openInventory(inventory);
    }

    /** 处理菜单界面内的点击。 */
    public static void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        // 忽略点击玩家背包和界面外
        if (event.getClickedInventory() == null || !(event.getClickedInventory().getHolder() instanceof MenuHolder)) return;

        // 点空白格无操作
        MenuItem item = MainConfig.getMenuItem(event.getSlot());
        if (item == null) return;

        Player player = (Player) event.getWhoClicked();
        player.closeInventory();
        sendToServer(player, item.getServer());
    }

    /** 通过 BungeeCord 插件通道跨服传送（Velocity 兼容）。 */
    private static void sendToServer(Player player, String server) {
        if (server == null || server.isEmpty()) return;
        MessageService.sendByKey(player, "Teleporting", "{server}", server);
        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (DataOutputStream out = new DataOutputStream(bytes)) {
                out.writeUTF("Connect");
                out.writeUTF(server);
            }
            player.sendPluginMessage(LobbyCore.getInstance(), "BungeeCord", bytes.toByteArray());
        } catch (IOException e) {
            LobbyCore.getInstance().getLogger().warning("跨服传送消息发送失败: " + e.getMessage());
        }
    }
}
