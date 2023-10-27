package com.example.cs2340c_team22.models.enemy;

public class OrcEnemyCreator extends EnemyCreator{
    @Override
    public Enemy createEnemy() {
        return new OrcEnemy();
    }
}
