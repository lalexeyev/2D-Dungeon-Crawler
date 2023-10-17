package com.example.cs2340c_team22.viewmodels;

import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.cs2340c_team22.models.PlayerModel;

public class GameScreenViewModel extends ViewModel {

    private PlayerModel gameScreenCurr;

    private MutableLiveData<String> playerName = new MutableLiveData<>();
    private MutableLiveData<ConfigViewModel.Difficulty> playerDifficulty = new MutableLiveData<>();
    private MutableLiveData<Integer> playerHealth = new MutableLiveData<>();
    private MutableLiveData<Integer> playerSpriteID = new MutableLiveData<>();
    private MutableLiveData<Integer> playerScore = new MutableLiveData<>();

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

        this.playerName.setValue(gameScreenCurr.getPlayerName());
        this.playerDifficulty.setValue(gameScreenCurr.getPlayerDifficulty());
        this.playerSpriteID.setValue(gameScreenCurr.getPlayerSpriteID());
        this.playerHealth.setValue(gameScreenCurr.getPlayerHealth());
        this.playerScore.setValue(gameScreenCurr.getPlayerScore());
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

    public void update() {
    }

    // return player name
    public MutableLiveData<String> getPlayerName() {
        return playerName;
    }

    // setter method for player name
    public void setPlayerName(String name) {
        gameScreenCurr.setPlayerName(name);
        playerName.setValue(gameScreenCurr.getPlayerName());
    }

    // return player difficulty
    public MutableLiveData<ConfigViewModel.Difficulty> getPlayerDifficulty() {
        return playerDifficulty;
    }

    // setter method for difficulty, automatically updates health
    public void setPlayerDifficulty(ConfigViewModel.Difficulty difficulty) {
        gameScreenCurr.setPlayerDifficulty(difficulty);
        playerDifficulty.setValue(gameScreenCurr.getPlayerDifficulty());
        int newHealth = (int) (10 * playerDifficulty.getValue().getValue());
        gameScreenCurr.setPlayerHealth(newHealth);
        playerHealth.setValue(gameScreenCurr.getPlayerHealth());
    }

    // return player health
    public MutableLiveData<Integer> getPlayerHealth() {
        return playerHealth;
    }

    // return player sprite ID selection
    public MutableLiveData<Integer> getPlayerSpriteID() {
        return playerSpriteID;
    }

    // setter method for spriteID selection
    public void setSpriteID(int spriteID) {
        gameScreenCurr.setPlayerSpriteID(spriteID);
        playerSpriteID.setValue(gameScreenCurr.getPlayerSpriteID());
    }

    // getter and setter for player Score
    public MutableLiveData<Integer> getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int score) {
        gameScreenCurr.setPlayerScore(score);
        playerScore.setValue(gameScreenCurr.getPlayerScore());
    }

}
