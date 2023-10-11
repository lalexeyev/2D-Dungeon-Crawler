package com.example.cs2340c_team22.viewmodels;

import android.os.Handler;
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
    public void init(String playerName, ConfigViewModel.Difficulty difficulty, int playerSpriteID,
                     int playerScore) {
        gameScreenCurr.setPlayerName(playerName);
        gameScreenCurr.setPlayerDifficulty(difficulty);
        gameScreenCurr.setPlayerSpriteID(playerSpriteID);
        gameScreenCurr.setPlayerHealth((int) (10 * difficulty.getValue()));
        gameScreenCurr.setPlayerScore(playerScore);
    }

    // Decrement score by 1 every second
    public void startScoreDecrement() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                int playerScore = getPlayerScore().getValue();
                playerScore--;
                setPlayerScore(playerScore);

                if (playerScore > 0) {
                    handler.postDelayed(this, 1000);
                }
            }
        }, 1000);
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

    // getter and setter for player Score
    public MutableLiveData<Integer> getPlayerScore() { return gameScreenCurr.getPlayerScore(); }

    public void setPlayerScore(int score) {
        gameScreenCurr.setPlayerScore(score);
    }

}
