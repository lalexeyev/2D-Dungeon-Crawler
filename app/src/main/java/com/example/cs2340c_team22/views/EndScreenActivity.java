package com.example.cs2340c_team22.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.cs2340c_team22.R;
import com.example.cs2340c_team22.viewmodels.EndScreenViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;


public class EndScreenActivity extends AppCompatActivity {


    private ListView leaderboard;
    private TextView finalScoreView;

    private EndScreenViewModel updateEndScreenViewModel;
    private String leaderboardArr[];
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end_screen);
        updateEndScreenViewModel =  new ViewModelProvider(this).get(EndScreenViewModel.class);

        finalScoreView = findViewById(R.id.finalScore);
        leaderboard = findViewById(R.id.leaderboard);

        Intent intent = getIntent();
        int oldScore = intent.getIntExtra("finalScore", 0);
        String name = intent.getStringExtra("playerName");
        Button restartButton = findViewById(R.id.restart_game_button);
        restartButton.setOnClickListener(onRestartButtonClicked());
        //update leaderboard
        updateEndScreenViewModel.updateLeaderboard(name, oldScore);
        //create array for leaderboard
        leaderboardArr = updateEndScreenViewModel.createLeaderboardArr();
        // create final score
        String scoreConcat = "Final Score: " + oldScore;
        finalScoreView.setText(scoreConcat);
        // create leaderboard listview
        ArrayAdapter<String> arr;
        arr
                = new ArrayAdapter<String>(
                this,
                R.layout.support_simple_spinner_dropdown_item,
                leaderboardArr);
        leaderboard.setAdapter(arr);
    }

    private View.OnClickListener onRestartButtonClicked() {
        return view -> {
            Intent startScreenIntent = new Intent(this, StartScreenActivity.class);
            startActivity(startScreenIntent);
        };
    }
}