package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.cs2340c_team22.R;

public class EndScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end_screen);
    }
    private View.OnClickListener onRestartButtonClicked() {
        return view -> {
            Intent configScreenIntent = new Intent(this, ConfigScreenActivity.class);
            startActivity(configScreenIntent);
        };
    }
}