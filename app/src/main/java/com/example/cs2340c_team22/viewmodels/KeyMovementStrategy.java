package com.example.cs2340c_team22.viewmodels;

import com.example.cs2340c_team22.models.PlayerModel;

public class KeyMovementStrategy implements MovementStrategy{

    private PlayerModel player;
    public KeyMovementStrategy(PlayerModel player) {
        this.player = player;
    }


    public void moveDown() {
        int y = player.getyCoord();
        y -= 50;
        player.setyCoord(y);
    }
    public void moveUp() {
        int y = player.getyCoord();
        y += 50;
        player.setyCoord(y);
    }

}
