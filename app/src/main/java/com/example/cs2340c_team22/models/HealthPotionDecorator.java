package com.example.cs2340c_team22.models;

import com.example.cs2340c_team22.R;

public class HealthPotionDecorator extends PowerUpDecorator {

    private final int potionSpriteId = R.drawable.flask_big_red;

    private GamePowerUp wrappee;
    public HealthPotionDecorator (GamePowerUp powerUp) {
        wrappee = powerUp;
    }
    public void setUp() {
        wrappee.setX(4);
        wrappee.setY(7);
        wrappee.setPowerUpSprite(potionSpriteId);
    }


}
