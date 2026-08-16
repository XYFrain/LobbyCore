package com.xycm.frain.lobbyCore.service;

import com.xycm.frain.lobbyCore.config.ConfigManager;
import com.xycm.frain.lobbyCore.model.Result;

/**
 * 重载配置业务逻辑（静态方法）。
 */
public final class ReloadService {

    private ReloadService() {
    }

    /** 重载插件配置。 */
    public static Result reload() {
        ConfigManager.reload();
        return Result.ok(null, "ReloadSuccess");
    }
}
