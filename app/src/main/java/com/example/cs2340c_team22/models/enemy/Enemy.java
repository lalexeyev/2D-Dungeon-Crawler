package com.example.cs2340c_team22.models.enemy;

import android.graphics.Bitmap;

public interface Enemy {
    // enemies should be able to attack and move
    void attack();
    void move();
    void setCurrX(int x);
    int getCurrX();
    void setCurrY(int y);
    int getCurrY();
    int getEnemySprite();
    boolean checkCollision();
}
