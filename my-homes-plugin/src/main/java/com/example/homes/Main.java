package com.example.homes;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("My Homes Plugin has been enabled!");
        // Register commands and event listeners here
        getCommand("home").setExecutor(new command.HomeCommand());
    }

    @Override
    public void onDisable() {
        getLogger().info("My Homes Plugin has been disabled!");
    }
}