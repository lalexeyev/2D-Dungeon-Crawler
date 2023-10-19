package com.example.cs2340c_team22.models.drawable;

import android.graphics.Bitmap;

public class Tile {
    public static final float TILE_SCALE = 4.95f;
    public static final int TILE_WIDTH_PX = 16;

    private final Sprite sprite;

    public Tile(Bitmap spriteBitmap) {
        this.sprite = new Sprite(spriteBitmap);
    }

    public Sprite getSprite() {
        return this.sprite;
    }
}
