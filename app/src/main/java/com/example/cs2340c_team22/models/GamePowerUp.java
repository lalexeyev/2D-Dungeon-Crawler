package com.example.cs2340c_team22.models;

public class GamePowerUp implements PowerUp {

    private int X;
    private int Y;
    private int powerUpSprite;
    private boolean hasBeenUsed;

    public GamePowerUp() {
        X = 0;
        Y = 0;
        powerUpSprite = 0;
        hasBeenUsed = false;
    }

    public void setX(int x) {
        X = x;
    }

    public void setY(int y){
        Y = y;
    }

    public void setPowerUpSprite(int sprite) {
        powerUpSprite = sprite;
    }

    public void setHasBeenUsed(boolean used) { hasBeenUsed = used; }

    public int getX() {
       return X;
    }

    public int getY() {
        return Y;
    }

    public boolean getHasBeenUsed() {
        return hasBeenUsed;
    }

    public int getPowerUpSprite() {
        return powerUpSprite;
    }





}
