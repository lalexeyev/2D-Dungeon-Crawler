package com.example.cs2340c_team22.models;

public class LeaderboardModel {


    private static LeaderboardModel leaderboardInstance;

    // default constructor
    private LeaderboardModel() {
    }

    public static LeaderboardModel createLeaderboard() {
        if (leaderboardInstance == null) {
            synchronized (LeaderboardModel.class) {
                if (leaderboardInstance == null) {
                    leaderboardInstance = new LeaderboardModel();
                }
            }
        }
        return leaderboardInstance;
    }
}
