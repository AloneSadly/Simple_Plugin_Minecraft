package ru.sad.test2.listener;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import ru.sad.test2.handlers.BreakShul;

import java.util.HashMap;
import java.util.Map;

public class BreakBlockListener implements Listener {

    private Map<String, Integer> blockHp = new HashMap<>();

    @EventHandler
    private void block1(BlockBreakEvent event){
        Player player = event.getPlayer();
        final Block block  = event.getBlock();
        if(block.getType() == Material.BLUE_SHULKER_BOX){
            final BreakShul breakShul = new BreakShul(event.getPlayer(), block);
            Bukkit.getPluginManager().callEvent(breakShul);
            if (breakShul.isCancelled()) {
                event.setCancelled(true);
            }
        }
        if (block.getType() != Material.BLUE_SHULKER_BOX) {
            return;
        }

        event.setCancelled(true);

        // Ключ для хранения HP блока
        String blockKey = getBlockKey(block.getLocation());

        // Получаем текущее HP или устанавливаем 5
        int hp = blockHp.getOrDefault(blockKey, 5);

        // Уменьшаем HP на 1
        hp--;

        if (hp <= 0) {
            // Блок разрушен
            block.setType(Material.AIR);

            player.sendMessage("§aБлок разрушен!");
            blockHp.remove(blockKey);
        } else {
            // Блок поврежден
            blockHp.put(blockKey, hp);
            player.sendMessage("§eБлок поврежден! Осталось HP: §c" + hp + "§e/5");

            // Простой эффект
            player.playSound(block.getLocation(), Sound.BLOCK_IRON_HIT, 1.0f, 1.0f);
        }
    }



    private String getBlockKey(Location loc) {
        return loc.getWorld().getName() + "_" +
                loc.getBlockX() + "_" +
                loc.getBlockY() + "_" +
                loc.getBlockZ();
    }
}
