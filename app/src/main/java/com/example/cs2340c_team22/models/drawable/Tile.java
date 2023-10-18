package com.example.cs2340c_team22.models.drawable;

import android.graphics.Bitmap;

public class Tile {
    public static final float TILE_SIZE_PX = 16;
    public static final float TILE_SCALE = 4.9f;

    private final Sprite sprite;

    public Tile(Bitmap spriteBitmap) {
        this.sprite = new Sprite(spriteBitmap);
    }

    public Sprite getSprite() {
        return this.sprite;
    }
}
