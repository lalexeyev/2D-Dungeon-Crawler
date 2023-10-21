package com.example.cs2340c_team22.models.drawable;

import android.graphics.Bitmap;

public class Tile {
    public static final float TILE_SCALE = 4.95f;
    public static final int TILE_WIDTH_PX = 16;

    private final Sprite sprite;

    private boolean isCollideable;

    public Tile(Bitmap spriteBitmap, boolean isCollideable) {
        this.sprite = new Sprite(spriteBitmap);
        this.isCollideable = isCollideable;
    }

    public boolean getCollideable() { return isCollideable; }

    public void setCollideable(boolean isCollideable) { this.isCollideable = isCollideable; }

    public Sprite getSprite() {
        return this.sprite;
    }
}
