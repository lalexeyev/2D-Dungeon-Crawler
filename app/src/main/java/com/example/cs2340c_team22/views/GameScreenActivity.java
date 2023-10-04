package com.example.cs2340c_team22.views;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;


public class GameScreenActivity extends AppCompatActivity {

    private GameScreenViewModel updateGameViewModel;
    private TextView playerNameTextView;
    private TextView playerDifficultyTextView;
    private TextView playerHealthTextView;
    private ImageView playerSpriteImageView;

    private TextView playerScoreView;
    private int playerScore = 100;
    private Handler handler = new Handler();
    private AnimationDrawable spriteAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_screen);

        // initialize text/image views
        playerNameTextView = findViewById(R.id.playerName);
        playerDifficultyTextView = findViewById(R.id.playerDifficulty);
        playerHealthTextView = findViewById(R.id.playerHealth);
        playerSpriteImageView = findViewById(R.id.sprite);
        playerScoreView = findViewById(R.id.playerScore);

        // obtain reference to view model to update livedata
        updateGameViewModel =  new ViewModelProvider(this).get(GameScreenViewModel.class);

        // create intent
        Intent pullFromConfig = getIntent();

        // pull data from ConfigScreen
        String playerNameInput = pullFromConfig.getStringExtra("playerName");
        double difficultyValInput = pullFromConfig.getDoubleExtra("difficulty", 0.5);
        int spriteID = pullFromConfig.getIntExtra("playerSprite", 0);

        // calculate difficulty enum
        ConfigViewModel.Difficulty playerDifficulty;
        if (difficultyValInput == 0.5) {
            playerDifficulty = ConfigViewModel.Difficulty.HARD;
        } else if (difficultyValInput == 0.75) {
            playerDifficulty = ConfigViewModel.Difficulty.MEDIUM;
        } else {
            playerDifficulty = ConfigViewModel.Difficulty.EASY;
        }

        //pre set data based on config screen data
        String nameConcat = "Player Name: " + playerNameInput;
        playerNameTextView.setText(nameConcat);
        String difficultyConcat = "Difficulty: " + playerDifficulty.name();
        playerDifficultyTextView.setText(difficultyConcat);
        playerHealthTextView.setText(String.valueOf(((int) (5 / playerDifficulty.getValue()))));
        playerSpriteImageView.setImageResource(spriteID);
        String scoreConcat = "Score: " + playerScore;
        playerScoreView.setText(scoreConcat);


        // initialize viewModel
        updateGameViewModel.init(playerNameInput, playerDifficulty, spriteID, playerScore);

        // observe and update live data upon changes
        updateGameViewModel.getPlayerNameLive().observe(this, playerName -> {
            String nameInput = "Player Name: " + playerName;
            playerNameTextView.setText(nameInput);
        });
        updateGameViewModel.getPlayerDifficultyLive().observe(this,
                difficulty -> {
                    String difficultyInput = "Difficulty: " + difficulty.name();
                    playerDifficultyTextView.setText(difficultyInput);
                    playerHealthTextView.setText(String.valueOf(((int)
                                                            (5 / difficulty.getValue()))));
                });
        updateGameViewModel.getPlayerSpriteIDLive().observe(this, spriteIDChange -> {
            playerSpriteImageView.setImageResource(spriteIDChange);
        });

        updateGameViewModel.getPlayerScoreLive().observe(this, score -> {
            String scoreConcatTemp = "Score: " + score;
            playerScoreView.setText(scoreConcatTemp);
        });

        // create animation for playerSprite
        spriteAnimation = (AnimationDrawable) playerSpriteImageView.getDrawable();
        spriteAnimation.start();

        // create button to switch to end screen
        Button endScreenButton = findViewById(R.id.endButton);
        // switch view to end screen when pressed

        // Starts countdown for playerScore
        startScoreDecrement();

        endScreenButton.setOnClickListener(v -> {
            Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
            startActivity(switchScreenToEnd);
        });

    }

    // Countdown score from 100 to 0
    private void startScoreDecrement() {
        handler.postDelayed(new Runnable() {

            public void run() {
                playerScore--;
                // Update scoreView
                String userScoreConcat = "Score: " + playerScore;
                playerScoreView.setText(userScoreConcat);

                if (playerScore > 0) {
                    handler.postDelayed(this, 1000);
                }
            }

        }, 1000);
    }



}