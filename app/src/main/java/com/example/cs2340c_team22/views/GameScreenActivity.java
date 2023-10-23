package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;

public class GameScreenActivity extends AppCompatActivity {

    private GameScreenViewModel updateGameViewModel;
    private TextView playerDifficultyTextView;
    private TextView playerHealthTextView;

    private TextView playerScoreView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // use data binding for the layout
        setContentView(R.layout.activity_tilemap_game);

        // initialize textViews and ImageViews
        playerDifficultyTextView = findViewById(R.id.playerDifficultyDisplay);
        playerHealthTextView = findViewById(R.id.playerHealthDisplay);
        playerScoreView = findViewById(R.id.playerScoreDisplay);

        // obtain reference to view model to update livedata
        updateGameViewModel =  new ViewModelProvider(this).get(GameScreenViewModel.class);

        // create intent
        Intent pullFromConfig = getIntent();

        // pull data from ConfigScreen
        String playerNameInput = pullFromConfig.getStringExtra("playerName");
        double difficultyValInput = pullFromConfig.getDoubleExtra("difficulty", 1.0);
        //int spriteID = pullFromConfig.getIntExtra("playerSprite", 0);

        // calculate difficulty enum
        ConfigViewModel.Difficulty playerDifficulty;
        if (difficultyValInput == 1.0) {
            playerDifficulty = ConfigViewModel.Difficulty.EASY;
        } else if (difficultyValInput == 0.75) {
            playerDifficulty = ConfigViewModel.Difficulty.MEDIUM;
        } else {
            playerDifficulty = ConfigViewModel.Difficulty.HARD;
        }

        // pre set data based on config screen data
        String difficultyConcat = "Difficulty: " + playerDifficulty.name();
        playerDifficultyTextView.setText(difficultyConcat);
        playerHealthTextView.setText(String.valueOf(((int) (10 * playerDifficulty.getValue()))));
        int initialScore = 100;
        String scoreConcat = "Score: " + initialScore;
        playerScoreView.setText(scoreConcat);

        Bitmap playerSpriteBitmap =
            BitmapFactory.decodeResource(this.getResources(), R.drawable.dwarf_m_idle_anim_f0);

        // initialize viewModel
        updateGameViewModel.init(playerNameInput, playerDifficulty,
            playerSpriteBitmap, initialScore, 3, 3);
        updateGameViewModel.initializeMap(this.getResources());

        updateGameViewModel.getPlayerDifficulty().observe(this,
                difficulty -> {
                    String difficultyInput = "Difficulty: " + difficulty.name();
                    playerDifficultyTextView.setText(difficultyInput);
                    playerHealthTextView.setText(String.valueOf(((int)
                                                            (10 * difficulty.getValue()))));
                });

        // observe score changes
        updateGameViewModel.startScoreDecrement();
        updateGameViewModel.getPlayerScore().observe(this, playerScore -> {
            String userScoreConcat = "Score: " + playerScore;
            playerScoreView.setText(userScoreConcat);
        });

        FrameLayout gameMap = findViewById(R.id.mapDisplay);
        TilemapGameView tilemapGameView = new TilemapGameView(this, updateGameViewModel);
        gameMap.addView(tilemapGameView);

        // Move down button
        Button moveDownButton = findViewById(R.id.downMovementButton);
        moveDownButton.setOnClickListener(v -> {
            updateGameViewModel.moveDown();
            if (updateGameViewModel.getFinished()) {
                updateGameViewModel.setFinished(false);
                transition();
            }
        });

        // Move up button
        Button moveUpButton = findViewById(R.id.upMovementButton);
        moveUpButton.setOnClickListener(v -> {
            updateGameViewModel.moveUp();
            if (updateGameViewModel.getFinished()) {
                updateGameViewModel.setFinished(false);
                transition();
            }
        });
        // Move left button
        Button moveLeftButton = findViewById(R.id.leftMovementButton);
        moveLeftButton.setOnClickListener(v -> {
            updateGameViewModel.moveLeft();
            if (updateGameViewModel.getFinished()) {
                updateGameViewModel.setFinished(false);
                transition();
            }
        });
        // Move right button
        Button moveRightButton = findViewById(R.id.rightMovementButton);
        moveRightButton.setOnClickListener(v -> {
            updateGameViewModel.moveRight();
            if (updateGameViewModel.getFinished()) {
                updateGameViewModel.setFinished(false);
                transition();
            }
        });



//  No longer using button for transition to end screen
//        // create button to switch to end screen
//        Button endScreenButton = findViewById(R.id.endGameButton);
//        // switch view to end screen when pressed
//        endScreenButton.setOnClickListener(v -> {
//            tilemapGameView.stop();
//            Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
//            switchScreenToEnd.putExtra(
//                "finalScore",
//                updateGameViewModel.getPlayerScore().getValue()
//            );
//            switchScreenToEnd.putExtra(
//                "playerName",
//                updateGameViewModel.getPlayerName().getValue()
//            );
//            startActivity(switchScreenToEnd);
//        });

        // Next Map Button no longer needed
        //Button nextMapButton = findViewById(R.id.nextRoomButton);
        //nextMapButton.setOnClickListener(v -> this.updateGameViewModel.advanceRoom());
    }
    private void transition() {
        /*tilemapGameView.stop();*/
        Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
        switchScreenToEnd.putExtra(
                "finalScore",
                updateGameViewModel.getPlayerScore().getValue());
        switchScreenToEnd.putExtra(
                "playerName",
                updateGameViewModel.getPlayerName().getValue()
        );
        startActivity(switchScreenToEnd);
    }
}