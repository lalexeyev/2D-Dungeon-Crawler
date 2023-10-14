package com.example.cs2340c_team22;

import com.example.cs2340c_team22.models.LeaderboardModel;

import org.junit.Test;

import static org.junit.Assert.*;

public class LeaderboardArrTest {
    LeaderboardModel leaderboardModel = LeaderboardModel.createLeaderboard();
    @Test
    public void arrOnlyKeepsHighest() {

        updateLeaderboard("rank 1", 100);
        updateLeaderboard("rank 2", 99);
        updateLeaderboard("rank 3", 98);
        updateLeaderboard("rank 4", 97);
        updateLeaderboard("rank 5", 96);
        updateLeaderboard("rank 6", 95);
        updateLeaderboard("rank 7", 94);
        updateLeaderboard("rank 8", 93);
        updateLeaderboard("rank 9", 92);
        updateLeaderboard("rank 10", 75);
        updateLeaderboard("rank 11", 70);
        updateLeaderboard("rank 12", 80);

        assertEquals(leaderboardModel.getPlayerScore(9), 75);
        assertEquals(leaderboardModel.getPlayerName(9), "rank 10");
    }

    public void updateLeaderboard(String playerName, int score) {
        leaderboardModel.setFinalscore(score, leaderboardModel.getSize());
        leaderboardModel.setDate(leaderboardModel.getSize());
        leaderboardModel.setPlayerName(playerName, leaderboardModel.getSize());
        leaderboardModel.setSize(leaderboardModel.getSize() + 1);
        leaderboardModel.sort();
    }
}