package ru.sad.test2.Commands;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

public class MagickStick implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if(!(commandSender instanceof Player player)){return true;}

        ItemStack item1 = new ItemStack(Material.STICK);
        ItemMeta meta = item1.getItemMeta();

        meta.addAttributeModifier(Attribute.ATTACK_DAMAGE, new AttributeModifier(NamespacedKey.minecraft("ds1_attac"), 400, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        meta.addEnchant(Enchantment.SHARPNESS, 1000, true);
        meta.addAttributeModifier(Attribute.ENTITY_INTERACTION_RANGE, new AttributeModifier(NamespacedKey.minecraft("entity_interaction_range"), 10, AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.MAINHAND));
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        meta.setItemName("§x§9§F§4§4§B§8M§x§A§7§4§D§B§6a§x§A§F§5§7§B§4g§x§B§7§6§0§B§2i§x§B§F§6§9§B§0c§x§C§7§7§3§A§Ek §x§C§3§6§C§B§9S§x§B§6§5§D§C§7t§x§A§A§4§D§D§4i§x§9§D§3§E§E§2c§x§9§1§2§E§E§Fk");


        item1.setItemMeta(meta);
        PlayerInventory playerInventory = player.getInventory();
        playerInventory.addItem(item1).forEach((i, is) -> player.getWorld().dropItem(player.getLocation(), is));


        return true;
    }
}
