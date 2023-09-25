package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.cs2340c_team22.R;

public class EndScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end_screen);
        Button restartButton = findViewById(R.id.restart_game_button);
        restartButton.setOnClickListener(onRestartButtonClicked());
    }
    private View.OnClickListener onRestartButtonClicked() {
        return view -> {
            Intent startScreenIntent = new Intent(this, StartScreenActivity.class);
            startActivity(startScreenIntent);
        };
    }
}