package com.example.cs2340c_team22.models;

import java.util.*;

public class LeaderboardModel {


    private int[] finalscore;
    private String[] playerName;
    private Date[] date;
    private int size;
    private final int INITIAL_CAPACITY = 10;
    private static LeaderboardModel leaderboardInstance;

    // default constructor
    private LeaderboardModel() {
        finalscore = new int[INITIAL_CAPACITY];
        playerName = new String[INITIAL_CAPACITY];
        date = new Date[INITIAL_CAPACITY];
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
    // return player name
    public String getPlayerName(int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        return playerName[idx];
    }

    // setter method for player name
    public void setPlayerName(String name, int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        playerName[idx] = name;
    }

    // getter method for final score
    public int getPlayerScore(int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        return finalscore[idx];
    }

    // setter method for final Score
    public void setFinalscore(int score, int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        if (score < 0) {
            finalscore[idx] = 0;
        } else {
            finalscore[idx] = score;
        }
    }

    // getter for date
    public Date getDate(int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        return date[idx];
    }

    // setter for date
    public void setDate(Date dateIn, int idx) {
        if (idx > 9 || idx < 0) {
            throw new IndexOutOfBoundsException("Leaderboard only holds 10 values!");
        }
        date[idx] = dateIn;
    }

    // getter for size
    public int getSize() {return size;}

    // setter for size
    public void setSize(int siz) {
        size = siz;
    }

    //sorts all arrays in descending order
    public void sort() {
        boolean swapped = true;
        int j = 0;
        int tmp;
        while (swapped) {
            swapped = false;
            j++;
            for (int i = 0; i < size - j; i++) {
                if (array[i] > array[i + 1]) {
                    tmp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = tmp;
                    swapped = true;
                }
            }
        }
}

