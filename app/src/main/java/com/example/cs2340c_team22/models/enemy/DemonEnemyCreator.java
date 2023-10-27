package com.example.cs2340c_team22.models.enemy;

public class DemonEnemyCreator extends EnemyCreator{
    @Override
    public Enemy createEnemy() {
        return new DemonEnemy();
    }
}
