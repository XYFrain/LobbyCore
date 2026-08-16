package com.xycm.frain.lobbyCore.config;

import com.xycm.frain.lobbyCore.model.MenuItem;
import com.xycm.frain.lobbyCore.util.ColorUtil;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * config.yml 对应的配置类。
 * <p>
 * 所有配置路径集中在这里，其他模块只通过有明确含义的方法读写配置。
 */
public final class MainConfig {

    private static final List<String> SUPPORTED_LANGUAGES = List.of("zh_CN");

    private static FileConfiguration config;

    // 时钟菜单
    private static String menuName = "&e大厅菜单 &7(右键打开)";
    private static String menuTitle = "&8大厅菜单";
    private static int menuSize = 9;
    private static final Map<Integer, MenuItem> MENU_ITEMS = new LinkedHashMap<>();

    private MainConfig() {
    }

    static void loadConfig(File file) {
        config = YamlConfiguration.loadConfiguration(file);

        // ---------- 时钟菜单 ----------
        menuName = ColorUtil.colorize(config.getString("menu-name", "&e大厅菜单 &7(右键打开)"));
        menuTitle = ColorUtil.colorize(config.getString("menu.title", "&8大厅菜单"));
        menuSize = clampMenuSize(config.getInt("menu.size", 9));

        MENU_ITEMS.clear();
        ConfigurationSection items = config.getConfigurationSection("menu.items");
        if (items != null) {
            for (String key : items.getKeys(false)) {
                ConfigurationSection section = items.getConfigurationSection(key);
                if (section == null) {
                    continue;
                }
                MenuItem item = parseMenuItem(section);
                if (item != null) {
                    MENU_ITEMS.put(item.getSlot(), item);
                }
            }
        }
    }

    private static MenuItem parseMenuItem(ConfigurationSection section) {
        int slot = section.getInt("slot", -1);
        if (slot < 0 || slot >= menuSize) {
            return null;
        }
        Material material = Material.matchMaterial(section.getString("material", ""));
        if (material == null) {
            return null;
        }
        String name = ColorUtil.colorize(section.getString("name", "&f物品"));
        List<String> lore = section.getStringList("lore").stream().map(ColorUtil::colorize).toList();
        String server = section.getString("server", "");
        return new MenuItem(slot, material, name, lore, server);
    }

    /** 菜单格子数限制在 9-54 且必须是 9 的倍数。 */
    private static int clampMenuSize(int size) {
        if (size < 9) {
            return 9;
        }
        return Math.min(54, size - size % 9);
    }

    // ==================== 语言 ====================

    /** 获取插件语言；值为空或不支持时返回第一个支持的语言。 */
    public static String getLanguage() {
        String lang = config.getString("language");
        if (lang == null || !SUPPORTED_LANGUAGES.contains(lang)) {
            return SUPPORTED_LANGUAGES.get(0);
        }
        return lang;
    }

    // ==================== 时钟菜单 ====================

    /** 时钟物品的名字（材质固定为 CLOCK）。 */
    public static String getMenuName() {
        return menuName;
    }

    public static String getMenuTitle() {
        return menuTitle;
    }

    public static int getMenuSize() {
        return menuSize;
    }

    /** 按格子号取菜单条目，无则返回 null。 */
    public static MenuItem getMenuItem(int slot) {
        return MENU_ITEMS.get(slot);
    }

    /** 所有菜单条目。 */
    public static Collection<MenuItem> getMenuItems() {
        return MENU_ITEMS.values();
    }
}
