package ru.samsung.gamestudio.components;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

public class MusicManager {

    private Music menuMusic;
    private Music gameMusic;
    private Music currentMusic;

    private float volume = 0.7f;
    private boolean enabled = true;

    public MusicManager() {

            menuMusic = Gdx.audio.newMusic(Gdx.files.internal("music/game_music.mp3"));
            gameMusic = Gdx.audio.newMusic(Gdx.files.internal("music/menu_music.mp3"));

            menuMusic.setLooping(true);
            gameMusic.setLooping(true);

            menuMusic.setVolume(volume);
            gameMusic.setVolume(volume);

    }

    public void playMenuMusic() {
        if (!enabled) return;

        if (currentMusic != menuMusic) {
            stopCurrentMusic();
            currentMusic = menuMusic;
            currentMusic.play();
        }
    }

    public void playGameMusic() {
        if (!enabled) return;

        if (currentMusic != gameMusic) {
            stopCurrentMusic();
            currentMusic = gameMusic;
            currentMusic.play();
        }
    }

    public void stopCurrentMusic() {
        if (currentMusic != null && currentMusic.isPlaying()) {
            currentMusic.stop();
        }
    }

    public void pauseCurrentMusic() {
        if (currentMusic != null && currentMusic.isPlaying()) {
            currentMusic.pause();
        }
    }

    public void resumeCurrentMusic() {
        if (currentMusic != null && enabled) {
            currentMusic.play();
        }
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (!enabled) {
            stopCurrentMusic();
        } else if (currentMusic != null) {
            currentMusic.play();
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    public float getVolume() {
        return volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
        if (menuMusic != null) menuMusic.setVolume(volume);
        if (gameMusic != null) gameMusic.setVolume(volume);
    }

    public void dispose() {
        if (menuMusic != null) menuMusic.dispose();
        if (gameMusic != null) gameMusic.dispose();
    }
}