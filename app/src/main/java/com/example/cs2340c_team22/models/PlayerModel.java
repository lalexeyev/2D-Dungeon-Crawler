package com.example.cs2340c_team22.models;

import android.graphics.Bitmap;

import com.example.cs2340c_team22.models.drawable.Sprite;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.MovementStrategy;
import com.example.cs2340c_team22.models.drawable.Room;
import com.example.cs2340c_team22.models.drawable.RoomLayouts;
import com.example.cs2340c_team22.models.drawable.Tile;
import com.example.cs2340c_team22.models.drawable.TileType;


public class PlayerModel implements Subscriber {

    private String playerName;
    private ConfigViewModel.Difficulty playerDifficulty;
    private int playerHealth;
    private Sprite playerSprite;
    private int playerScore;
    private int playerX = 1;
    private int playerY = 1;
    private boolean playerRoomChanged = false;
    private boolean finished = false;
    private MovementStrategy playerMoveStrategy;
    private Tile[][] currLayout;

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
    public void setPlayerX(int x) {
        if (currLayout != null) {
            Tile currTile = currLayout[x][playerY];
            if (!currTile.getCollideable()) {
                playerX = x;
            }
            if (currTile.getExit()) {
                playerY = 1;
                playerX = 1;
                playerRoomChanged = true;
            }
            if (currTile.getFinal_Exit()) {
                finished = true;
            }
        }
    }

    public int getPlayerX() { return playerX; }

    public void setPlayerY(int y) {
        if (currLayout != null) {
            Tile currTile = currLayout[playerX][y];
            if (!currTile.getCollideable()) {
                playerY = y;
            }
            if (currTile.getExit()) {
                playerY = 1;
                playerX = 1;
                playerRoomChanged = true;
            }
            if (currTile.getFinal_Exit()) {
                finished = true;
            }
        }
    }
    public int getPlayerY() { return playerY; }

    public void setPlayerMoveStrategy(MovementStrategy strategy) {
        playerMoveStrategy = strategy;
    }

    public boolean getRoomChanged() { return playerRoomChanged; }
    public boolean getFinished() { return finished; }

    public void moveUp() {
        playerMoveStrategy.moveUp();
    }

    public Tile[][] getPlayerLayout() {
        return this.currLayout;
    }
    public void setPlayerLayout(Tile[][] layout) {
        currLayout = layout;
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
    public void setRoomChanged(boolean bool) { playerRoomChanged = bool; }
  
    public void setFinished(boolean bool) { finished = bool; }

    @Override
    public void update(TileLayoutPublisher subject) {
        this.currLayout = subject.getCurrLayout();
    }
}
