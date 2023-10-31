package com.example.cs2340c_team22.models.enemy;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.example.cs2340c_team22.R;

public class PumpkinEnemy implements Enemy{
    // enemy attributes
    private final int enemySprite = R.drawable.pumpkin_dude_idle_anim_f0;
    // can edit these to match
    private int enemyHealth = 3;
    private final int enemySpeed = 5;
    private int currX;
    private int currY;

    @Override
    public void attack() {

    }

    @Override
    public void move() {

    }

    // getter method for health
    public int getEnemyHealth() {
        return enemyHealth;
    }

    // setter method for health
    public void setEnemyHealth(int newHealth) {
        enemyHealth = newHealth;
    }
    public int getCurrX() {
        return currX;
    }

    public void setCurrX(int x) {
        currX = x;
    }

    public int getCurrY() {
        return currY;
    }

    public void setCurrY(int y) {
        currY = y;
    }
    public int getEnemySprite() {
        return enemySprite;
    }

    public Bitmap getBitmap() {
        Bitmap enemy = BitmapFactory.decodeResource(null,enemySprite);
        return enemy;
    }
}
