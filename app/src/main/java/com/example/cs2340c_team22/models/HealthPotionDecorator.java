package com.example.cs2340c_team22.models;

public class HealthPotionDecorator extends PowerUpDecorator {

    private GamePowerUp wrappee;
    public HealthPotionDecorator (GamePowerUp powerUp) {
        wrappee = powerUp;
    }
    public void setUp() {
        wrappee.setX(4);
        wrappee.setY(7);
        //wrappee.setPowerUpSprite(12);
    }


}
