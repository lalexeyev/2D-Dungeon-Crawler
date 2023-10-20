package com.example.cs2340c_team22.viewmodels;

import com.example.cs2340c_team22.models.PlayerModel;
import com.example.cs2340c_team22.models.drawable.Tile;


public class KeyMovementStrategy implements MovementStrategy {

    private PlayerModel player;

    public KeyMovementStrategy(PlayerModel player) {
        this.player = player;
    }

    @Override
    public void moveDown() {
        player.setPlayerY(player.getPlayerY() + (Tile.TILE_WIDTH_PX * Tile.TILE_SCALE));
    }

    @Override
    public void moveLeft() {
        player.setPlayerX(player.getPlayerX() - (Tile.TILE_WIDTH_PX * Tile.TILE_SCALE));
    }

    @Override
    public void moveRight() {
        player.setPlayerX(player.getPlayerX() + (Tile.TILE_WIDTH_PX * Tile.TILE_SCALE));
    }

    @Override
    public void moveUp() {
        player.setPlayerY(player.getPlayerY() - (Tile.TILE_WIDTH_PX * Tile.TILE_SCALE));
    }
}
