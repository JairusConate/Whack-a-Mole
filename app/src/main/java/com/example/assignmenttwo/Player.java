package com.example.assignmenttwo;
import android.graphics.drawable.Drawable;

public class Player {
    private final String playerName;       // Player's name
    private final Drawable playerAvatar;   // Player's avatar image
    private final String avatarColor;      // Avatar color for easy switching
    private final int playerScore;         // Player's score

    // Constructor
    public Player(String name, Drawable avatar, String avatarColor, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.avatarColor = avatarColor;
        this.playerScore = score;
    }

    // Alternative constructor with just color (no drawable)
    public Player(String name, String avatarColor, int score) {
        this.playerName = name;
        this.playerAvatar = null;
        this.avatarColor = avatarColor;
        this.playerScore = score;
    }

    // Getters
    public String getPlayerName() { return playerName; }
    public Drawable getPlayerAvatar() { return playerAvatar; }
    public String getAvatarColor() { return avatarColor; }
    public int getPlayerScore() { return playerScore; }
}