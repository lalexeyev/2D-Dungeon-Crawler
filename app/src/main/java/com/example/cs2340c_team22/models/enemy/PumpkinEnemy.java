package com.example.cs2340c_team22.models.enemy;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.models.PlayerCollisionPublisher;
import com.example.cs2340c_team22.models.PlayerCollisionSubscriber;
import com.example.cs2340c_team22.models.drawable.Tile;
import com.example.cs2340c_team22.viewmodels.MovementStrategy;

public class PumpkinEnemy implements Enemy, PlayerCollisionSubscriber {
    // enemy attributes
    private final int enemySprite = R.drawable.pumpkin_dude_idle_anim_f0;
    // can edit these to match
    private int enemyHealth = 3;
    private final int enemySpeed = 5;
    private int currX;
    private int currY;
    private int playerX;
    private int playerY;

    private MovementStrategy enemyMoveStrategy;
    private static PumpkinEnemy pumpkinEnemyInstnace;
    private Tile[][] currLayout;
    private int direction = 1;

    @Override
    public void attack() {

    }

    @Override
    public void move() {
        if (currLayout != null) {
            Tile currTile = currLayout[currX][currY];
            if (!currTile.getCollideable()) {
                currY = currY + direction;
            } else {
                direction *= -1;
            }
        }
    }
    @Override
    public Tile[][] getLayout() {
        return this.currLayout;
    }
    @Override
    public void setLayout(Tile[][] layout) {
        currLayout = layout;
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

    public boolean checkCollision() {
        return (playerX == currX) && (playerY == currY);
    }

    @Override
    public void update(PlayerCollisionPublisher subject) {
        playerX = subject.getPlayerX();
        playerY = subject.getPlayerY();
    }

}
