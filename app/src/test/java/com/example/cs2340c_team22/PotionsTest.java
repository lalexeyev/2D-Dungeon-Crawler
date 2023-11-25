package com.example.cs2340c_team22;

import org.junit.Test;

import static org.junit.Assert.*;

import com.example.cs2340c_team22.models.GamePowerUp;
import com.example.cs2340c_team22.models.HealthPotionDecorator;
import com.example.cs2340c_team22.models.ScorePotionDecorator;

public class PotionsTest {

    @Test
    public void potionSetUpTest() {
        GamePowerUp powerUp1 = new GamePowerUp();
        GamePowerUp powerUp2 = new GamePowerUp();
        HealthPotionDecorator healthPotion = new HealthPotionDecorator(powerUp1);
        ScorePotionDecorator scoreDecorator = new ScorePotionDecorator(powerUp2);
        healthPotion.setUp();
        scoreDecorator.setUp();
        assertEquals(powerUp1.getX(), 5);
        assertEquals(powerUp1.getY(), 8);
        assertEquals(powerUp1.getHasBeenUsed(), false);

        assertEquals(powerUp2.getX(), 1);
        assertEquals(powerUp2.getY(), 12);
        assertEquals(powerUp2.getHasBeenUsed(), false);
    }

}
