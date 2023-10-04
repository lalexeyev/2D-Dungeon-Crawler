package com.example.cs2340c_team22.models;

import androidx.lifecycle.MutableLiveData;

import com.example.cs2340c_team22.viewmodels.ConfigViewModel;

public class GameScreenModel {
    private MutableLiveData<String> playerNameLive = new MutableLiveData<>();
    private MutableLiveData<ConfigViewModel.Difficulty> playerDifficultyLive =
                                                                            new MutableLiveData<>();
    private MutableLiveData<Integer> playerHealthLive = new MutableLiveData<>();
    private MutableLiveData<Integer> playerSpriteIDLive = new MutableLiveData<>();

    private MutableLiveData<Integer> playerScoreLive = new MutableLiveData<>();

    // default constructor
    public GameScreenModel() {
    }

    // return player name
    public MutableLiveData<String> getPlayerNameLive() {
        return playerNameLive;
    }

    // return player difficulty
    public MutableLiveData<ConfigViewModel.Difficulty> getPlayerDifficultyLive() {
        return playerDifficultyLive;
    }

    // return player health
    public MutableLiveData<Integer> getPlayerHealthLive() {
        return playerHealthLive;
    }

    // return player sprite ID selection
    public MutableLiveData<Integer> getPlayerSpriteIDLive() {
        return playerSpriteIDLive;
    }

    // return player score
    public MutableLiveData<Integer> getPlayerScoreLive() { return playerScoreLive; }

}
