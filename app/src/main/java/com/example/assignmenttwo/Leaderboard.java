package com.example.assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {

    // Static list of players (so it's shared across activities)
    private static final List<Player> players = new ArrayList<>();

    /**
     * Add a player to the leaderboard
     */
    public static void addPlayer(Player player) {
        players.add(player);
    }

    /**
     * Return top n players, sorted by score (highest first)
     */
    public static List<Player> getTopPlayers(int n) {
        // Sort players by score descending
        List<Player> sorted = new ArrayList<>(players);
        Collections.sort(sorted, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.getPlayerScore(), p1.getPlayerScore());
            }
        });

        // If less than n players exist, return all
        if (sorted.size() < n) {
            return sorted;
        } else {
            return sorted.subList(0, n);
        }
    }
}