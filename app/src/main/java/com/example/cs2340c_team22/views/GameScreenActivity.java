package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.os.Handler;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.databinding.ActivityGameScreenBinding;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;

public class GameScreenActivity extends AppCompatActivity {

    private GameScreenViewModel updateGameViewModel;
    private TextView playerNameTextView;
    private TextView playerDifficultyTextView;
    private TextView playerHealthTextView;
    private ImageView playerSpriteImageView;
    private AnimationDrawable spriteAnimation;

    private TextView playerScoreView;
    private int playerScore = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // use data binding for the layout
        ActivityGameScreenBinding gameScreenBinding = DataBindingUtil.setContentView(this,
                                                                    R.layout.activity_game_screen);
        // initialize textViews and ImageViews
        playerNameTextView = findViewById(R.id.playerName);
        playerDifficultyTextView = findViewById(R.id.playerDifficulty);
        playerHealthTextView = findViewById(R.id.playerHealth);
        playerSpriteImageView = findViewById(R.id.sprite);
        playerScoreView = findViewById(R.id.playerScore);

        // obtain reference to view model to update livedata
        updateGameViewModel =  new ViewModelProvider(this).get(GameScreenViewModel.class);

        // set binding to viewModel
        gameScreenBinding.setViewModel(updateGameViewModel);
        gameScreenBinding.setLifecycleOwner(this);

        // create intent
        Intent pullFromConfig = getIntent();

        // pull data from ConfigScreen
        String playerNameInput = pullFromConfig.getStringExtra("playerName");
        double difficultyValInput = pullFromConfig.getDoubleExtra("difficulty", 1.0);
        int spriteID = pullFromConfig.getIntExtra("playerSprite", 0);

        // calculate difficulty enum
        ConfigViewModel.Difficulty playerDifficulty;
        if (difficultyValInput == 0.5) {
            playerDifficulty = ConfigViewModel.Difficulty.EASY;
        } else if (difficultyValInput == 0.75) {
            playerDifficulty = ConfigViewModel.Difficulty.MEDIUM;
        } else {
            playerDifficulty = ConfigViewModel.Difficulty.HARD;
        }

        // pre set data based on config screen data
        String nameConcat = "Player Name: " + playerNameInput;
        playerNameTextView.setText(nameConcat);
        String difficultyConcat = "Difficulty: " + playerDifficulty.name();
        playerDifficultyTextView.setText(difficultyConcat);
        playerHealthTextView.setText(String.valueOf(((int) (10 * playerDifficulty.getValue()))));
        playerSpriteImageView.setImageResource(spriteID);
        String scoreConcat = "Score: " + playerScore;
        playerScoreView.setText(scoreConcat);

        // initialize viewModel
        updateGameViewModel.init(playerNameInput, playerDifficulty, spriteID);

        // observe and update live data upon changes
        updateGameViewModel.getPlayerName().observe(this, playerName -> {
            String nameInput = "Player Name: " + playerName;
            playerNameTextView.setText(nameInput);
        });
        updateGameViewModel.getPlayerDifficulty().observe(this,
                difficulty -> {
                    String difficultyInput = "Difficulty: " + difficulty.name();
                    playerDifficultyTextView.setText(difficultyInput);
                    playerHealthTextView.setText(String.valueOf(((int)
                                                            (10 * difficulty.getValue()))));
                });
        updateGameViewModel.getPlayerSpriteID().observe(this, spriteIDChange -> {
            playerSpriteImageView.setImageResource(spriteIDChange);
        });

        // create animation for playerSprite
        spriteAnimation = (AnimationDrawable) playerSpriteImageView.getDrawable();
        spriteAnimation.start();

        // start score decrement method
        startScoreDecrement();

        // create button to switch to end screen
        Button endScreenButton = findViewById(R.id.endButton);
        // switch view to end screen when pressed
        endScreenButton.setOnClickListener(v -> {
            Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
            startActivity(switchScreenToEnd);
        });

    }

    // creates a handler needed for score decrement method
    private Handler handler = new Handler();
    // method to decrease score starting at 100
    private void startScoreDecrement() {

        handler.postDelayed(new Runnable() {

            public void run() {
                playerScore = updateGameViewModel.decrementScore(playerScore);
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