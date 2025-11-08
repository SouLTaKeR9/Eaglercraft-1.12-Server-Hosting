package com.example.homes.storage;

import com.example.homes.model.Home;
import java.util.HashMap;
import java.util.Map;

public class HomeManager {
    private final Map<String, Home[]> playerHomes = new HashMap<>();
    private static final int MAX_HOMES = 15;

    public boolean addHome(String playerName, Home home) {
        Home[] homes = playerHomes.getOrDefault(playerName, new Home[MAX_HOMES]);
        for (int i = 0; i < MAX_HOMES; i++) {
            if (homes[i] == null) {
                homes[i] = home;
                playerHomes.put(playerName, homes);
                return true;
            }
        }
        return false; // Maximum homes reached
    }

    public boolean removeHome(String playerName, String homeName) {
        Home[] homes = playerHomes.get(playerName);
        if (homes != null) {
            for (int i = 0; i < MAX_HOMES; i++) {
                if (homes[i] != null && homes[i].getName().equals(homeName)) {
                    homes[i] = null;
                    return true;
                }
            }
        }
        return false; // Home not found
    }

    public int getHomeCount(String playerName) {
        Home[] homes = playerHomes.get(playerName);
        if (homes == null) {
            return 0;
        }
        int count = 0;
        for (Home home : homes) {
            if (home != null) {
                count++;
            }
        }
        return count;
    }

    public Home[] getHomes(String playerName) {
        return playerHomes.getOrDefault(playerName, new Home[0]);
    }
}