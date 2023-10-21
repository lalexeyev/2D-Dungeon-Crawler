package com.example.cs2340c_team22.models;

import android.graphics.Bitmap;

import com.example.cs2340c_team22.models.drawable.Sprite;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.MovementStrategy;
import com.example.cs2340c_team22.models.drawable.Room;
import com.example.cs2340c_team22.models.drawable.RoomLayouts;
import com.example.cs2340c_team22.models.drawable.Tile;
import com.example.cs2340c_team22.models.drawable.TileType;


public class PlayerModel {

    private String playerName;
    private ConfigViewModel.Difficulty playerDifficulty;
    private int playerHealth;
    private Sprite playerSprite;
    private int playerScore;
    private float playerX;
    private float playerY;
    private MovementStrategy playerMoveStrategy;

    private static PlayerModel playerInstance;

    // default constructor
    private PlayerModel() {
    }

    public static PlayerModel getPlayer() {
        if (playerInstance == null) {
            synchronized (PlayerModel.class) {
                if (playerInstance == null) {
                    playerInstance = new PlayerModel();
                }
            }
        }
        return playerInstance;
    }

    // return player name
    public String getPlayerName() {
        return playerName;
    }

    // setter method for player name
    public void setPlayerName(String name) {
        playerName = name;
    }

    // return player difficulty
    public ConfigViewModel.Difficulty getPlayerDifficulty() {
        return playerDifficulty;
    }

    // setter method for player difficulty and health
    public void setPlayerDifficulty(ConfigViewModel.Difficulty difficulty) {
        playerDifficulty = difficulty;
    }

    // return player health
    public int getPlayerHealth() {
        return playerHealth;
    }

    // setter method for player health
    public void setPlayerHealth(int health) {
        playerHealth = health;
    }

    // return player sprite ID selection
    public Sprite getPlayerSprite() {
        return playerSprite;
    }

    // setter method for sprite ID selection
    public void setPlayerSprite(Bitmap spriteBitmap) {
        this.playerSprite = new Sprite(spriteBitmap);
    }

    // return player Score
    public int getPlayerScore() {
        return playerScore;
    }

    // setter method for player Score
    public void setPlayerScore(int score) {
        if (score < 0) {
            playerScore = 0;
        } else {
            playerScore = score;
        }
    }
    public void setPlayerX(float x) {
        playerX = x;
    }

    public float getPlayerX() { return playerX; }

    public void setPlayerY(float y) {
        /*
        newTile = room[y][x];
        if newTile is collidable:
            dont move
        else:
            move
         */

        playerY = y;
    }
    public float getPlayerY() { return playerY; }

    public void setPlayerMoveStrategy(MovementStrategy strategy) {
        playerMoveStrategy = strategy;
    }

    public void moveUp() {
        playerMoveStrategy.moveUp();
    }

    public void moveDown() {
        playerMoveStrategy.moveDown();
    }
    public void moveLeft() {
        playerMoveStrategy.moveLeft();
    }

    public void moveRight() {
        playerMoveStrategy.moveRight();
    }


}
