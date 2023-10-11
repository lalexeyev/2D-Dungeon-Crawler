package com.example.cs2340c_team22.models;

import com.example.cs2340c_team22.viewmodels.ConfigViewModel;

public class PlayerModel {

    private String playerName;
    private ConfigViewModel.Difficulty playerDifficulty;
    private int playerHealth;
    private int playerSpriteID;
    private int playerScore;

    private static PlayerModel playerInstance;

    // default constructor
    private PlayerModel() {
    }

    public static PlayerModel getPlayer() {
        if (playerInstance == null) {
            synchronized (PlayerModel.class) {
                if (playerInstance == null) {
                    playerInstance = new PlayerModel();
                }
            }
        }
        return playerInstance;
    }

    // return player name
    public String getPlayerName() {
        return playerName;
    }

    // setter method for player name
    public void setPlayerName(String name) {
        playerName = name;
    }

    // return player difficulty
    public ConfigViewModel.Difficulty getPlayerDifficulty() {
        return playerDifficulty;
    }

    // setter method for player difficulty and health
    public void setPlayerDifficulty(ConfigViewModel.Difficulty difficulty) {
        playerDifficulty = difficulty;
    }

    // return player health
    public int getPlayerHealth() {
        return playerHealth;
    }

    // setter method for player health
    public void setPlayerHealth(int health) {
        playerHealth = health;
    }

    // return player sprite ID selection
    public int getPlayerSpriteID() {
        return playerSpriteID;
    }

    // setter method for sprite ID selection
    public void setPlayerSpriteID(int spriteID) {
        playerSpriteID = spriteID;
    }

    // return player Score
    public int getPlayerScore() {
        return playerScore;
    }

    // setter method for player Score
    public void setPlayerScore(int score) {
        if (score < 0) {
            playerScore = 0;
        } else {
            playerScore = score;
        }
    }
}
