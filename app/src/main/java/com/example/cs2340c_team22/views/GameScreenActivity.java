package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.example.cs2340c_team22.R;

public class GameScreenActivity extends AppCompatActivity {

    private TextView playerName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_screen);

        //initialize playerName TextView
        playerName = findViewById(R.id.playerName);
        //pull data from Intent from ConfigScreen
        Intent pullPlayerNameData = getIntent();
        String nameInput = "Player Name: " + pullPlayerNameData.getStringExtra("playerName");
        //set TextView for player name
        playerName.setText(nameInput);
    }
}