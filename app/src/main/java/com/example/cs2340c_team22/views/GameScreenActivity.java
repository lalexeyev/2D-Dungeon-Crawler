package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;

public class GameScreenActivity extends AppCompatActivity {

    private GameScreenViewModel updateGameViewModel;
    private TextView playerDifficultyTextView;
    private TextView playerHealthTextView;

    private TextView playerScoreView;

    private ImageView playerSpriteView;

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

        // create an image view for bitmap
        playerSpriteView = findViewById(R.id.spriteImageView);
        playerSpriteView.setImageBitmap(playerSpriteBitmap);
        // get initial coords for sprite
        int location [] = new int[2];
        playerSpriteView.getLocationOnScreen(location);
        int x = location[0];
        int y = location[1];

        // initialize viewModel
        updateGameViewModel.init(playerNameInput, playerDifficulty,
            playerSpriteBitmap, initialScore, x, y);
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
        // Button to move up
        Button moveUpButton = findViewById(R.id.upMovementButton);
        moveUpButton.setOnClickListener(v -> {
            // MOVE COORDINATES UP
//            updateGameViewModel.moveUp();
//            playerSpriteView.setY(updateGameViewModel.getPlayerY());
            RelativeLayout.LayoutParams layoutParams =
                    (RelativeLayout.LayoutParams) playerSpriteView.getLayoutParams();
            layoutParams.topMargin += 100;  // New Y-coordinate
            playerSpriteView.setLayoutParams(layoutParams);
        });

        Button moveDownButton = findViewById(R.id.downMovementButton);
        moveDownButton.setOnClickListener(v -> {
            moveImageViewDown(50);
        });


        // create button to switch to end screen
        Button endScreenButton = findViewById(R.id.endGameButton);
        // switch view to end screen when pressed
        endScreenButton.setOnClickListener(v -> {
            tilemapGameView.stop();
            Intent switchScreenToEnd = new Intent(GameScreenActivity.this, EndScreenActivity.class);
            switchScreenToEnd.putExtra(
                "finalScore",
                updateGameViewModel.getPlayerScore().getValue()
            );
            switchScreenToEnd.putExtra(
                "playerName",
                updateGameViewModel.getPlayerName().getValue()
            );
            startActivity(switchScreenToEnd);
        });

        // create button to go to next map
        Button nextMapButton = findViewById(R.id.nextRoomButton);

        nextMapButton.setOnClickListener(v -> this.updateGameViewModel.advanceRoom());
    }

    private void moveImageViewDown(int pixels) {
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) playerSpriteView.getLayoutParams();
        params.topMargin -= pixels;
        playerSpriteView.setLayoutParams(params);

    }
}