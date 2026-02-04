package ru.sad.test2.listener;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;


public class TabControl extends JavaPlugin {

    @Override
    public void onEnable() {
        // Обновление таба каждую секунду
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                updatePlayerTab(p);
            }
        }, 0L, 20L);
    }

    private void updatePlayerTab(Player player) {
        Component header = Component.text("§6Сервер " +
                getDescription().getName());
        Component footer = Component.text("§aПинг: §f" +
                player.getPing() + "ms");

        player.setPlayerListHeaderFooter("header", "footer");
    }

}
