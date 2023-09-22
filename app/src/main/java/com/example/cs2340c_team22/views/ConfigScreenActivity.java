package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import com.example.cs2340c_team22.R;

public class ConfigScreenActivity extends AppCompatActivity {

    private String playerName;

    private EditText playerNameInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config_screen);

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