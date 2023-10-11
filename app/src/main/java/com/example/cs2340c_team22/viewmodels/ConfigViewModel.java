package com.example.cs2340c_team22.viewmodels;

import android.text.Editable;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.cs2340c_team22.R;

public class ConfigViewModel extends ViewModel {

    private final int[] spriteList = new int[] {
        R.drawable.dwarf_m_idle_anim,
        R.drawable.knight_f_idle_anim,
        R.drawable.wizzard_f_idle_anim
    };
    private int currentSpriteIndex = 0;

    private final MutableLiveData<Integer> playerSprite =
        new MutableLiveData<>(spriteList[0]);
    private final MutableLiveData<Difficulty> difficulty =
        new MutableLiveData<>(Difficulty.EASY);

    public LiveData<Integer> getPlayerSprite() {
        return playerSprite;
    }
    public LiveData<Difficulty> getDifficulty() {
        return difficulty;
    }

    public void selectNewSprite(boolean selectPrevious) {
        currentSpriteIndex =
            // % spriteList.length ensures that the index does not go out of bounds
            (
                selectPrevious
                    // If going backwards and chosenSprite == 0, add (spriteList.length - 1)
                    // to go to the last sprite in spriteList
                    ? currentSpriteIndex + (currentSpriteIndex == 0 ? (spriteList.length - 1) : -1)
                    : currentSpriteIndex + 1
            ) % spriteList.length;
        playerSprite.setValue(spriteList[currentSpriteIndex]);
    }

    public void setDifficulty(int selectedButton) {
        if (selectedButton == R.id.hardButton) {
            this.difficulty.setValue(Difficulty.HARD);
        } else if (selectedButton == R.id.mediumButton) {
            this.difficulty.setValue(Difficulty.MEDIUM);
        } else {
            this.difficulty.setValue(Difficulty.EASY);
        }
    }

    public boolean validatePlayerName(Editable name) {
        return (name != null) && (!name.toString().trim().equals(""));
    }

    public enum Difficulty {
        EASY(1.0),
        MEDIUM(0.75),
        HARD(0.5);

        private final double value;
        public double getValue() {
            return this.value;
        }
        Difficulty(double value) {
            this.value = value;
        }
    }
}
