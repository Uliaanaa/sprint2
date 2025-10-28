package ru.samsung.gamestudio.components;

import com.badlogic.gdx.Preferences;

public class GameData {
    private static final String PREFS_NAME = "FlappyBirdPrefs";
    private static final String HIGH_SCORE_KEY = "highScore";
    private static final String COINS_KEY = "totalCoins";

    private Preferences prefs;

    public GameData() {
        prefs = com.badlogic.gdx.Gdx.app.getPreferences(PREFS_NAME);
    }

    public int getHighScore() {
        return prefs.getInteger(HIGH_SCORE_KEY, 0);
    }

    public void setHighScore(int score) {
        prefs.putInteger(HIGH_SCORE_KEY, score);
        prefs.flush();
    }

    public int getTotalCoins() {
        return prefs.getInteger(COINS_KEY, 0);
    }

    public void addCoins(int coins) {
        int current = getTotalCoins();
        prefs.putInteger(COINS_KEY, current + coins);
        prefs.flush();
    }
}