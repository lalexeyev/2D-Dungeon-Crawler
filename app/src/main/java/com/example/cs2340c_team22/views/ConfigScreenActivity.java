package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.viewmodels.ConfigViewModel;

public class ConfigScreenActivity extends AppCompatActivity {

    private ConfigViewModel configViewModel;
    private EditText playerNameInput;
    private ImageView chosenSpriteDisplay;
    private TextView errorMessageDisplay;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config_screen);

        configViewModel = new ViewModelProvider(this).get(ConfigViewModel.class);

        Button beginButton = findViewById(R.id.beginButton);
        ImageButton selectNextSpriteButton = findViewById(R.id.spriteChooseNext);
        ImageButton selectPrevSpriteButton = findViewById(R.id.spriteChoosePrev);

        beginButton.setOnClickListener(onStartButtonPressed());

        playerNameInput = findViewById(R.id.playerNameInput);
        chosenSpriteDisplay = findViewById(R.id.chosenSpriteDisplay);
        errorMessageDisplay = findViewById(R.id.configErrorMessageDisplay);

        selectNextSpriteButton.setOnClickListener(onNewSpriteSelected(false));
        selectPrevSpriteButton.setOnClickListener(onNewSpriteSelected(true));

        configViewModel.getPlayerSprite().observe(this, newSprite -> {
            int sprite = newSprite != null ? newSprite : R.drawable.dwarf_m_idle_anim;

            chosenSpriteDisplay.setImageResource(sprite);
            AnimationDrawable spriteAnimation =
                (AnimationDrawable) chosenSpriteDisplay.getDrawable();
            spriteAnimation.start();
        });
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
            if (playerNameInput.getText() == null) {
                errorMessageDisplay.setText(R.string.null_name_error_message);
                return;
            }

            String playerName = playerNameInput.getText().toString();
            if (playerName.trim().equals("")) {
                // Should have trimmed out all whitespace characters,
                // leaving only ""
                errorMessageDisplay.setText(R.string.empty_name_error_message);
                return;
            }

            // Update GameActivity.class
            Intent game = new Intent(ConfigScreenActivity.this, GameScreenActivity.class);
            game.putExtra("difficulty", difficulty);
            game.putExtra("playerName", playerName);
            game.putExtra("playerSprite", configViewModel.getPlayerSprite().getValue());
            startActivity(game);

            finish();
        };
    }

    private View.OnClickListener onNewSpriteSelected(boolean selectPrevious) {
        return view -> configViewModel.selectNewSprite(selectPrevious);
    }
}