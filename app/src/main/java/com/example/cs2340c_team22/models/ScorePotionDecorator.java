package com.example.cs2340c_team22.models;

import com.example.cs2340c_team22.R;

public class ScorePotionDecorator extends PowerUpDecorator{

    private final int potionSpriteId = R.drawable.flask_big_yellow;
    private GamePowerUp wrappee;
    public ScorePotionDecorator (GamePowerUp powerUp) {
        wrappee = powerUp;
    }

    public void setUp() {
        wrappee.setX(1);
        wrappee.setY(12);
        wrappee.setPowerUpSprite(potionSpriteId);
    }
}
