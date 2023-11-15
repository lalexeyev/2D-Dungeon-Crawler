package com.example.cs2340c_team22.models;

public class FreezeEnemiesPotionDecorator {

    private GamePowerUp wrappee;
    public FreezeEnemiesPotionDecorator (GamePowerUp powerUp) {
        wrappee = powerUp;
    }
}
