package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.MyGdxGame;

public class MovingBackground {

    Texture[] backgroundTextures;
    int currentBackgroundIndex = 0;

    int texture1X, texture2X;
    int speed = 2;

    float backgroundTimer = 0;
    final float BACKGROUND_CHANGE_TIME = 30f;

    public MovingBackground() {
        texture1X = 0;
        texture2X = MyGdxGame.SCR_WIDTH;

        backgroundTextures = new Texture[4];
        backgroundTextures[0] = new Texture("backgrounds/game_bg4.png");
        backgroundTextures[1] = new Texture("backgrounds/game_bg1.png");
        backgroundTextures[2] = new Texture("backgrounds/game_bg2.png");
        backgroundTextures[3] = new Texture("backgrounds/game_bg3.png");
    }

    public MovingBackground(String pathToTexture) {
        this();

        backgroundTextures[0] = new Texture(pathToTexture);
        backgroundTextures[1] = new Texture(pathToTexture);
        backgroundTextures[2] = new Texture(pathToTexture);
        backgroundTextures[3] = new Texture(pathToTexture);
    }

    public void move() {
        texture1X -= speed;
        texture2X -= speed;

        if (texture1X <= -MyGdxGame.SCR_WIDTH) {
            texture1X = MyGdxGame.SCR_WIDTH;
        }
        if (texture2X <= -MyGdxGame.SCR_WIDTH) {
            texture2X = MyGdxGame.SCR_WIDTH;
        }
    }

    public void update(float delta) {
        move();

        backgroundTimer += delta;
        if (backgroundTimer >= BACKGROUND_CHANGE_TIME) {
            backgroundTimer = 0;
            nextBackground();
        }
    }

    public void nextBackground() {
        currentBackgroundIndex = (currentBackgroundIndex + 1) % backgroundTextures.length;
    }

    public void setBackground(int index) {
        if (index >= 0 && index < backgroundTextures.length) {
            currentBackgroundIndex = index;
        }
    }

    public String getCurrentTimeOfDay() {
        switch(currentBackgroundIndex) {
            case 0: return "Утро";
            case 1: return "День";
            case 2: return "Вечер";
            case 3: return "Ночь";
            default: return "День";
        }
    }

    public void draw(Batch batch) {
        Texture currentTexture = backgroundTextures[currentBackgroundIndex];
        batch.draw(currentTexture, texture1X, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
        batch.draw(currentTexture, texture2X, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);
    }

    public void dispose() {
        for (Texture texture : backgroundTextures) {
            if (texture != null) {
                texture.dispose();
            }
        }
    }
}