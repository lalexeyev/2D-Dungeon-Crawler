package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import com.example.cs2340c_team22.R;

public class ConfigScreenActivity extends AppCompatActivity {

    private String playerName;

    private EditText playerNameInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config_screen);
        // create begin Button
        Button beginButton = findViewById(R.id.beginButton);

        // Set difficulty based on selected
        beginButton.setOnClickListener(v -> {
            RadioGroup difficultyRadioGroup = findViewById(R.id.difficultySelector);
            // Sample difficult values
            double difficulty = 1;
            switch (difficultyRadioGroup.getCheckedRadioButtonId()) {
            case R.id.easyButton:
                difficulty = 0.5;
                break;
            case R.id.mediumButton:
                difficulty = 0.75;
                break;
            case R.id.hardButton:
                difficulty = 1;
                break;
            default:
                difficulty = 0.5;
                break;
            }
            // Update GameActivity.class
            Intent game = new Intent(ConfigScreenActivity.this, GameScreenActivity.class);
            game.putExtra("difficulty", difficulty);
            startActivity(game);

            finish();
        });

        playerNameInput = findViewById(R.id.playerNameInput);
        playerNameInput.setOnFocusChangeListener(onPlayerNameChanged());
    }

    private View.OnFocusChangeListener onPlayerNameChanged() {
        return (view, hasFocus) -> {
            // Only save the name when the player clicks off
            if (!hasFocus) {
                playerName = playerNameInput.getText().toString();
            }
        };
    }
}