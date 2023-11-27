package com.example.cs2340c_team22;
import com.example.cs2340c_team22.models.enemy.PumpkinEnemy;

import static org.junit.Assert.*;
import org.junit.Test;

public class EnemyFreezeTest {

    @Test
    public void testEnemyFrozen() {
        PumpkinEnemy enemy1 = new PumpkinEnemy();
        enemy1.setCurrX(1);
        enemy1.setCurrY(1);
        assertEquals(enemy1.getCurrX(), 1);
        enemy1.move();
        assertEquals(enemy1.getCurrX(), 2);

        // When isFrozen is set to true and move is called
        // the enemy will not move
        enemy1.setIsFrozen(true);
        enemy1.move();
        assertEquals(enemy1.getCurrX(), 2);
        assertFalse(enemy1.getCurrX() == 3);
        assertTrue(enemy1.getIsFrozen());
    }
}
