package com.example.cs2340c_team22.models;

import androidx.lifecycle.MutableLiveData;

import com.example.cs2340c_team22.viewmodels.ConfigViewModel;

public class PlayerModel {
    private MutableLiveData<String> playerName = new MutableLiveData<>();
    private MutableLiveData<ConfigViewModel.Difficulty> playerDifficulty = new MutableLiveData<>();
    private MutableLiveData<Integer> playerHealth = new MutableLiveData<>();
    private MutableLiveData<Integer> playerSpriteID = new MutableLiveData<>();

    private MutableLiveData<Integer> playerScore = new MutableLiveData<>();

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
    public MutableLiveData<String> getPlayerName() {
        return playerName;
    }

    // setter method for player name
    public void setPlayerName(String name) {
        playerName.setValue(name);
    }

    // return player difficulty
    public MutableLiveData<ConfigViewModel.Difficulty> getPlayerDifficulty() {
        return playerDifficulty;
    }

    // setter method for player difficulty and health
    public void setPlayerDifficulty(ConfigViewModel.Difficulty difficulty) {
        playerDifficulty.setValue(difficulty);
    }

    // return player health
    public MutableLiveData<Integer> getPlayerHealth() {
        return playerHealth;
    }

    // setter method for player health
    public void setPlayerHealth(int health) {
        playerHealth.setValue(health);
    }

    // return player sprite ID selection
    public MutableLiveData<Integer> getPlayerSpriteID() {
        return playerSpriteID;
    }

    // setter method for sprite ID selection
    public void setPlayerSpriteID(int spriteID) {
        playerSpriteID.setValue(spriteID);
    }

    // return player Score
    public MutableLiveData<Integer> getPlayerScore() {return playerScore;}

    // setter method for player Score
    public void setPlayerScore(int score) { playerScore.setValue(score);}
}
