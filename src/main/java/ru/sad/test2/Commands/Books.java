package ru.sad.test2.Commands;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.jetbrains.annotations.NotNull;

public class Books implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if(!(commandSender instanceof Player player)){return true;}
        ItemStack item1 = new ItemStack(Material.ENCHANTED_BOOK);
        EnchantmentStorageMeta meta = (EnchantmentStorageMeta) item1.getItemMeta();

        meta.addStoredEnchant(Enchantment.SHARPNESS, 10, true);

        item1.setItemMeta(meta);
        PlayerInventory playerInventory = player.getInventory();
        playerInventory.addItem(item1).forEach((i, is) -> player.getWorld().dropItem(player.getLocation(), is));
        return true;
    }
}
