package com.example.cs2340c_team22;

import static org.junit.Assert.assertEquals;

import com.example.cs2340c_team22.models.PlayerModel;

import org.junit.Test;

public class PlayerDeathTests {
    PlayerModel player = PlayerModel.getPlayer();


    @Test
    public void testPlayerDeathUpdate() {
        player.setDeathStatus(false); //reset

        player.setPlayerHealth(100);
        assertEquals(false, player.getDeathStatus());

        player.setPlayerHealth(0);
        assertEquals(true, player.getDeathStatus());

        player.setPlayerHealth(-50);
        assertEquals(true, player.getDeathStatus());
    }

    public void testPlayerCannotRevive() {
        player.setDeathStatus(false); //reset

        player.setPlayerHealth(100);
        assertEquals(false, player.getDeathStatus());

        player.setPlayerHealth(0);
        assertEquals(true, player.getDeathStatus());

        player.setPlayerHealth(100);
        assertEquals(true, player.getDeathStatus());
    }

}
