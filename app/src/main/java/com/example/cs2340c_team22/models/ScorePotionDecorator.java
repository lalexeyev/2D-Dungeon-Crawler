package com.example.cs2340c_team22.models;

public class ScorePotionDecorator {

    private GamePowerUp wrappee;
    public ScorePotionDecorator (GamePowerUp powerUp) {
        wrappee = powerUp;
    }

    public void setUp() {
        wrappee.setX(5);
        wrappee.setY(7);
        //wrappee.setPowerUpSprite(12);

    }
}
