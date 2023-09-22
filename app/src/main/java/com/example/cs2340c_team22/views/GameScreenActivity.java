package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.example.cs2340c_team22.R;

public class GameScreenActivity extends AppCompatActivity {

    private TextView playerName;
    private double difficultyVal;
    private TextView difficultyDisplay;
    private int healthVal;
    private TextView healthDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_screen);

        //initialize playerName TextView
        playerName = findViewById(R.id.playerName);
        //pull player name data from Intent from ConfigScreen
        Intent pullPlayerNameData = getIntent();
        String nameInput = "Player Name: " + pullPlayerNameData.getStringExtra("playerName");
        //set TextView for player name
        playerName.setText(nameInput);

        //initialize difficulty TextView
        difficultyDisplay = findViewById(R.id.playerDifficulty);
        //pull difficulty data from Intent from ConfigScreen
        Intent pullDifficulty = getIntent();
        difficultyVal = pullDifficulty.getDoubleExtra("difficulty", 0.5);
        //use difficulty value to figure out difficulty
        String difficultyChosen = "Difficulty: ";
        if (difficultyVal == 1) {
            difficultyChosen += "Hard";
        } else if (difficultyVal == 0.75) {
            difficultyChosen += "Medium";
        } else {
            difficultyChosen += "Easy";
        }
        //set TextView
        difficultyDisplay.setText(difficultyChosen);

        //initialize health TextView
        healthDisplay = findViewById(R.id.playerHealth);
        //calculate health based on difficulty
        healthVal = (int) (5 / difficultyVal);
        //set TextView
        String healthString = "Health: " + healthVal;
        healthDisplay.setText(healthString);
    }
}