package com.example.cs2340c_team22.models;


import com.example.cs2340c_team22.models.drawable.Tile;

public interface Subscriber {
    abstract void update(TileLayoutPublisher subject);
}

