package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cs2340c_team22.R;

public class GameScreenActivity extends AppCompatActivity {

    private TextView playerName;
    private double difficultyVal;
    private TextView difficultyDisplay;
    private int healthVal;
    private TextView healthDisplay;
    private ImageView playerSpriteDisplay;
    private int spriteID;
    private AnimationDrawable spriteAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_screen);

        // initialize playerName TextView
        playerName = findViewById(R.id.playerName);
        // pull player name data from Intent from ConfigScreen
        Intent pullFromConfig = getIntent();
        String nameInput = "Player Name: " + pullFromConfig.getStringExtra("playerName");
        //set TextView for player name
        playerName.setText(nameInput);

        // initialize difficulty TextView
        difficultyDisplay = findViewById(R.id.playerDifficulty);
        // pull difficulty data from Intent from ConfigScreen
        difficultyVal = pullFromConfig.getDoubleExtra("difficulty", 0.5);
        // use difficulty value to figure out difficulty
        String difficultyChosen = "Difficulty: ";
        if (difficultyVal == 1) {
            difficultyChosen += "Hard";
        } else if (difficultyVal == 0.75) {
            difficultyChosen += "Medium";
        } else {
            difficultyChosen += "Easy";
        }
        // set TextView
        difficultyDisplay.setText(difficultyChosen);

        // initialize health TextView
        healthDisplay = findViewById(R.id.playerHealth);
        // calculate health based on difficulty
        healthVal = (int) (5 / difficultyVal);
        // set TextView
        String healthString = "Health: " + healthVal;
        healthDisplay.setText(healthString);

        // initialize sprite ImageView
        playerSpriteDisplay = findViewById(R.id.sprite);
        // pull sprite selected from config screen
        spriteID = pullFromConfig.getIntExtra("playerSprite", 0);
        // set ImageView to selected sprite
        playerSpriteDisplay.setImageResource(spriteID);
        spriteAnimation = (AnimationDrawable) playerSpriteDisplay.getDrawable();
        spriteAnimation.start();

        // create button to switch to end screen
        Button endScreenButton = findViewById(R.id.endButton);
        // switch view to end screen when pressed
        endScreenButton.setOnClickListener(v -> {
            Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
            startActivity(switchScreenToEnd);
        });

    }
}