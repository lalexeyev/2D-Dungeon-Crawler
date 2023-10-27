package com.example.cs2340c_team22.models.enemy;

public class ZombieEnemyCreator extends EnemyCreator{
    @Override
    public Enemy createEnemy() {
        return new ZombieEnemy();
    }
}
