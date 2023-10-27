package com.example.cs2340c_team22.models.enemy;

public class PumpkinEnemyCreator extends EnemyCreator{
    @Override
    public Enemy createEnemy() {
        return new PumpkinEnemy();
    }
}
