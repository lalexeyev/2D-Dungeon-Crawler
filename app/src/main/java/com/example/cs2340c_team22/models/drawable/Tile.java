package com.example.cs2340c_team22.models.drawable;

import android.graphics.Bitmap;

public class Tile {
    public static final float TILE_SCALE = 1.8f;

    private final Sprite sprite;

    public Tile(Bitmap spriteBitmap) {
        this.sprite = new Sprite(spriteBitmap);
    }

    public Sprite getSprite() {
        return this.sprite;
    }
}
