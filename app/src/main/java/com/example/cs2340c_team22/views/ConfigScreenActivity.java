package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.example.cs2340c_team22.R;

public class ConfigScreenActivity extends AppCompatActivity {

    private final int[] spriteList = new int[] {
        R.drawable.dwarf_m_idle_anim,
        R.drawable.knight_f_idle_anim,
        R.drawable.wizzard_f_idle_anim
    };

    private int chosenSprite = 0;  // The index of the chosen sprite in spriteList

    private EditText playerNameInput;
    private ImageView chosenSpriteDisplay;
    private AnimationDrawable chosenSpriteAnimation;
    private TextView errorMessageDisplay;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config_screen);

        Button beginButton = findViewById(R.id.beginButton);
        ImageButton selectNextSpriteButton = findViewById(R.id.spriteChooseNext);
        ImageButton selectPrevSpriteButton = findViewById(R.id.spriteChoosePrev);

        beginButton.setOnClickListener(onStartButtonPressed());

        playerNameInput = findViewById(R.id.playerNameInput);
        chosenSpriteDisplay = findViewById(R.id.chosenSpriteDisplay);
        errorMessageDisplay = findViewById(R.id.configErrorMessageDisplay);

        chosenSpriteDisplay.setImageResource(spriteList[chosenSprite]);
        chosenSpriteAnimation = (AnimationDrawable) chosenSpriteDisplay.getDrawable();
        chosenSpriteAnimation.start();

        selectNextSpriteButton.setOnClickListener(onNewSpriteSelected(false));
        selectPrevSpriteButton.setOnClickListener(onNewSpriteSelected(true));
    }

    private View.OnClickListener onStartButtonPressed() {
        return view -> {
            // Set difficulty based on selected
            RadioGroup difficultyRadioGroup = findViewById(R.id.difficultySelector);
            double difficulty = 0.5;
            if (difficultyRadioGroup.getCheckedRadioButtonId() == R.id.mediumButton) {
                difficulty = 0.75;
            } else if (difficultyRadioGroup.getCheckedRadioButtonId() == R.id.hardButton) {
                difficulty = 1;
            }

            // Player name cannot be null, empty, or whitespace
            Editable playerName = playerNameInput.getText();
            if (playerName == null) {
                errorMessageDisplay.setText(R.string.null_name_error_message);
                return;
            } else if (playerName.toString().trim().equals("")) {
                // Should have trimmed out all whitespace characters,
                // leaving only ""
                errorMessageDisplay.setText(R.string.empty_name_error_message);
                return;
            }

            // Update GameActivity.class
            Intent game = new Intent(ConfigScreenActivity.this, GameScreenActivity.class);
            game.putExtra("difficulty", difficulty);
            game.putExtra("playerName", playerName);
            game.putExtra("playerSprite", spriteList[chosenSprite]);
            startActivity(game);

            finish();
        };
    }

    private View.OnClickListener onNewSpriteSelected(boolean selectPrevious) {
        return view -> {
            // % spriteList.length ensures that the index does not go out of bounds
            chosenSprite = (
                selectPrevious
                    // If going backwards and chosenSprite == 0, add (spriteList.length - 1)
                    // to go to the last sprite in spriteList
                    ? chosenSprite + (chosenSprite == 0 ? (spriteList.length - 1) : -1)
                    : chosenSprite + 1
                ) % spriteList.length;

            chosenSpriteAnimation.stop();
            chosenSpriteDisplay.setImageResource(spriteList[chosenSprite]);
            chosenSpriteAnimation = (AnimationDrawable) chosenSpriteDisplay.getDrawable();
            chosenSpriteAnimation.start();
        };
    }
}