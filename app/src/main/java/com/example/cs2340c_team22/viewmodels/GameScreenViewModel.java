package com.example.cs2340c_team22.viewmodels;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.cs2340c_team22.models.PlayerModel;

public class GameScreenViewModel extends ViewModel {
    private PlayerModel gameScreenCurr;

    // constructor initializes model object
    public GameScreenViewModel() {
        gameScreenCurr = PlayerModel.getPlayer();
    }

    // method to initialize data in model
    public void init(String playerName, ConfigViewModel.Difficulty difficulty, int playerSpriteID) {
        gameScreenCurr.setPlayerName(playerName);
        gameScreenCurr.setPlayerDifficulty(difficulty);
        gameScreenCurr.setPlayerSpriteID(playerSpriteID);
        gameScreenCurr.setPlayerHealth((int) (10 * difficulty.getValue()));
    }

    // decrements score by 1
    public int decrementScore(int score) {
        if (score > 0) {
            score = score - 1;
        }
        return score;
    }

    // return player name
    public MutableLiveData<String> getPlayerName() {
        return gameScreenCurr.getPlayerName();
    }

    // setter method for player name
    public void setPlayerName(String name) {
        gameScreenCurr.setPlayerName(name);
    }

    // return player difficulty
    public MutableLiveData<ConfigViewModel.Difficulty> getPlayerDifficulty() {
        return gameScreenCurr.getPlayerDifficulty();
    }

    // setter method for difficulty, automatically updates health
    public void setPlayerDifficulty(ConfigViewModel.Difficulty difficulty) {
        gameScreenCurr.setPlayerDifficulty(difficulty);
        int newHealth = (int) (10 * difficulty.getValue());
        gameScreenCurr.setPlayerHealth(newHealth);
    }

    // return player health
    public MutableLiveData<Integer> getPlayerHealth() {
        return gameScreenCurr.getPlayerHealth();
    }

    // return player sprite ID selection
    public MutableLiveData<Integer> getPlayerSpriteID() {
        return gameScreenCurr.getPlayerSpriteID();
    }

    // setter method for spriteID selection
    public void setSpriteID(int spriteID) {
        gameScreenCurr.setPlayerSpriteID(spriteID);
    }
}
