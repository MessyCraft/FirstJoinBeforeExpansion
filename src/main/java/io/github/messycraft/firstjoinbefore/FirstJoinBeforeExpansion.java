package io.github.messycraft.firstjoinbefore;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * PlaceholderAPI扩展：判断玩家首次进入服务器时间是否在指定Unix时间戳之前
 * 用法: %firstjoinbefore_<timestamp>%
 * 示例: %firstjoinbefore_1700000000%
 */
public class FirstJoinBeforeExpansion extends PlaceholderExpansion {

    @Override
    public @NotNull String getIdentifier() {
        return "firstjoinbefore";
    }

    @Override
    public @NotNull String getAuthor() {
        return "ImCur_";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true; // 扩展不会在重载时被注销
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) {
            return "";
        }

        // 参数应该是Unix时间戳（秒）
        try {
            long targetTimestamp = Long.parseLong(params);
            long firstJoinTime = player.getFirstPlayed() / 1000; // Bukkit返回毫秒，转换为秒

            // 判断玩家首次进入时间是否在目标时间戳之前
            if (firstJoinTime < targetTimestamp) {
                return "yes"; // PlaceholderAPI预设的yes值
            } else {
                return "no"; // PlaceholderAPI预设的no值
            }
        } catch (NumberFormatException e) {
            // 如果参数不是有效的数字，返回空字符串
            return "";
        }
    }
}
