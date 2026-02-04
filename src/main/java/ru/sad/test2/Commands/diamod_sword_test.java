package ru.sad.test2.Commands;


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
        meta.addAttributeModifier(Attribute.ENTITY_INTERACTION_RANGE, new AttributeModifier(NamespacedKey.minecraft("entity_interaction_range"), 10, AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.MAINHAND));
        //

        ds1.setItemMeta(meta);
        PlayerInventory playerInventory = player.getInventory();
        playerInventory.addItem(ds1).forEach((i, is) -> player.getWorld().dropItem(player.getLocation(), is));
        return  true;
    }
}
