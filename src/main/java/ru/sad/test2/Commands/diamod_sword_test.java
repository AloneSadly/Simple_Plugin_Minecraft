package ru.sad.test2.Commands;


import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;


public class diamod_sword_test implements CommandExecutor {


    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if(!(commandSender instanceof Player player)) return true;

        ItemStack ds1 = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = ds1.getItemMeta();

        meta.addAttributeModifier(Attribute.ATTACK_DAMAGE, new AttributeModifier(NamespacedKey.minecraft("ds1_attac"), 40, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        meta.addAttributeModifier(Attribute.ATTACK_SPEED, new AttributeModifier(NamespacedKey.minecraft("ds1_speead_attac"), -3, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        meta.setItemName("§x§C§F§1§6§1§6Л§x§D§2§1§A§2§3е§x§D§4§1§F§3§0г§x§D§7§2§3§3§Cе§x§D§A§2§8§4§9н§x§D§C§2§C§5§6д§x§D§F§3§1§6§3а§x§E§2§3§5§7§0р§x§E§4§3§9§7§Cн§x§E§7§3§E§8§9ы§x§E§9§4§2§9§6й §x§E§F§4§B§A§Fм§x§F§1§5§0§B§Cе§x§F§4§5§4§C§9ч");


        ds1.setItemMeta(meta);
        PlayerInventory playerInventory = player.getInventory();
        playerInventory.addItem(ds1).forEach((i, is) -> player.getWorld().dropItem(player.getLocation(), is));
        return  true;
    }
}
