package com.example.homes.command;

import com.example.homes.storage.HomeManager;
import com.example.homes.model.Home;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public class HomeCommand implements CommandExecutor {
    private final HomeManager homeManager;

    public HomeCommand(HomeManager homeManager) {
        this.homeManager = homeManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            player.sendMessage("Usage: /home <set|tp|list> [name]");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "set":
                if (args.length < 2) {
                    player.sendMessage("Usage: /home set <name>");
                    return true;
                }
                return setHome(player, args[1]);

            case "tp":
                if (args.length < 2) {
                    player.sendMessage("Usage: /home tp <name>");
                    return true;
                }
                return teleportToHome(player, args[1]);

            case "list":
                return listHomes(player);

            default:
                player.sendMessage("Unknown command. Usage: /home <set|tp|list> [name]");
                return true;
        }
    }

    private boolean setHome(Player player, String name) {
        if (homeManager.getHomeCount(player) >= 15) {
            player.sendMessage("You can only have up to 15 homes.");
            return true;
        }

        Home home = new Home(name, player.getLocation());
        homeManager.addHome(player, home);
        player.sendMessage("Home '" + name + "' set successfully.");
        return true;
    }

    private boolean teleportToHome(Player player, String name) {
        Home home = homeManager.getHome(player, name);
        if (home == null) {
            player.sendMessage("Home '" + name + "' does not exist.");
            return true;
        }

        player.teleport(home.getLocation());
        player.sendMessage("Teleported to home '" + name + "'.");
        return true;
    }

    private boolean listHomes(Player player) {
        List<Home> homes = homeManager.getHomes(player);
        if (homes.isEmpty()) {
            player.sendMessage("You have no homes set.");
            return true;
        }

        player.sendMessage("Your homes:");
        for (Home home : homes) {
            player.sendMessage("- " + home.getName());
        }
        return true;
    }
}