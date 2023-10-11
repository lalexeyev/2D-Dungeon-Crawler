package com.example.cs2340c_team22;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestRule;

import static org.junit.Assert.*;

import androidx.arch.core.executor.testing.InstantTaskExecutorRule;

import com.example.cs2340c_team22.viewmodels.ConfigViewModel;
import com.example.cs2340c_team22.viewmodels.GameScreenViewModel;

public class HealthUpdateDifficultyTest {
    @Rule
    public TestRule rule = new InstantTaskExecutorRule();
    @Test
    public void isHealthCorrect() {
        // initialize view-model test object
        GameScreenViewModel testModel = new GameScreenViewModel();
        testModel.init("test-bot", ConfigViewModel.Difficulty.EASY, 1);

        //update difficulty of test object
        testModel.setPlayerDifficulty(ConfigViewModel.Difficulty.HARD);
        int testHealth = testModel.getPlayerHealth().getValue();
        assertEquals(5, testHealth);

    }
}
