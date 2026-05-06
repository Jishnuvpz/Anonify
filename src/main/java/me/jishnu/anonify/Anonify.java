package me.jishnu.anonify;

import org.bukkit.plugin.java.JavaPlugin;

public final class Anonify extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        getLogger().info("Anonify enabled — invisible kills are now anonymous.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Anonify disabled.");
    }
}
