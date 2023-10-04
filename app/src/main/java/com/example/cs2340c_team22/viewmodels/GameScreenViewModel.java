package com.example.cs2340c_team22.viewmodels;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.cs2340c_team22.models.GameScreenModel;

public class GameScreenViewModel extends ViewModel {
    private GameScreenModel gameScreenCurr;

    // constructor initializes model object
    public GameScreenViewModel() {
        gameScreenCurr = new GameScreenModel();
    }

    // method to initialize data in model
    public void init(String playerName, ConfigViewModel.Difficulty difficulty, int playerSpriteID,
                     int playerScore) {
        gameScreenCurr.getPlayerNameLive().setValue(playerName);
        gameScreenCurr.getPlayerDifficultyLive().setValue(difficulty);
        gameScreenCurr.getPlayerSpriteIDLive().setValue(playerSpriteID);
        gameScreenCurr.getPlayerHealthLive().setValue((int) (5 / difficulty.getValue()));
        gameScreenCurr.getPlayerScoreLive().setValue(playerScore);
    }
    // return player name
    public MutableLiveData<String> getPlayerNameLive() {
        return gameScreenCurr.getPlayerNameLive();
    }

    // return player difficulty
    public MutableLiveData<ConfigViewModel.Difficulty> getPlayerDifficultyLive() {
        return gameScreenCurr.getPlayerDifficultyLive();
    }

    // return player sprite ID selection
    public MutableLiveData<Integer> getPlayerSpriteIDLive() {
        return gameScreenCurr.getPlayerSpriteIDLive();
    }

    public MutableLiveData<Integer> getPlayerScoreLive() {
        return gameScreenCurr.getPlayerScoreLive();
    }
}
