package ru.sad.test2;


import org.bukkit.plugin.java.JavaPlugin;
import ru.sad.test2.Commands.Books;
import ru.sad.test2.Commands.MagickStick;
import ru.sad.test2.Commands.diamod_sword_test;
import ru.sad.test2.listener.BreakBlockListener;

public final class Test2 extends JavaPlugin {


    @Override
    public void onEnable() {
        getLogger().info("TestPlugin loaded in the server! <3");

        getCommand("GodSword").setExecutor(new diamod_sword_test());
        getCommand("Eff").setExecutor(new Books());
        getCommand("MagickStick").setExecutor(new MagickStick());


        getServer().getPluginManager().registerEvents(new BreakBlockListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("TestPlugin unloaded in the server! <3");
    }
}
