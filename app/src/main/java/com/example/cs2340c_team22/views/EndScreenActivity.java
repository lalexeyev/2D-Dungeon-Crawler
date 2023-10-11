package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import com.example.cs2340c_team22.R;

public class EndScreenActivity extends AppCompatActivity {


    ListView l;
    String str[]
            = { "Algorithms", "Data Structures",
            "Languages", "Interview Corner",
            "GATE", "ISRO CS",
            "UGC NET CS", "CS Subjects",
            "Web Technologies" };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end_screen);
        Button restartButton = findViewById(R.id.restart_game_button);
        restartButton.setOnClickListener(onRestartButtonClicked());
        l = findViewById(R.id.leaderboard);
        ArrayAdapter<String> arr;
        arr
                = new ArrayAdapter<String>(
                this,
                R.layout.support_simple_spinner_dropdown_item,
                str);
        l.setAdapter(arr);
    }

    private View.OnClickListener onRestartButtonClicked() {
        return view -> {
            Intent startScreenIntent = new Intent(this, StartScreenActivity.class);
            startActivity(startScreenIntent);
        };
    }
}