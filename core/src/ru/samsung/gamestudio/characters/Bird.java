package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;


public class Bird {
    public int x, y;
    public int width, height;

    public float velocity;
    final float GRAVITY = -0.4f;
    final float JUMP_FORCE = 10f;
    final float MAX_VELOCITY = 12f;

    int frameCounter;
    Texture[] framesArray;

    boolean hasShield = false;
    boolean hasSpeedBoost = false;
    public float speedBoostTimer = 0;
    final float SPEED_BOOST_DURATION = 5f;

    public Bird(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.velocity = 0;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png"),
        };
    }

    public void activateShield() {
        hasShield = true;
    }


    public void deactivateShield() {
        hasShield = false;
    }

    public boolean hasShield() {
        return hasShield;
    }

    public void activateSpeedBoost() {
        hasSpeedBoost = true;
        speedBoostTimer = SPEED_BOOST_DURATION;
    }

    public void deactivateSpeedBoost() {
        hasSpeedBoost = false;
        speedBoostTimer = 0;
    }

    public boolean hasSpeedBoost() {
        return hasSpeedBoost;
    }

    public void update(float delta) {
        if (hasSpeedBoost) {
            speedBoostTimer -= delta;
            if (speedBoostTimer <= 0) {
                deactivateSpeedBoost();
            }
        }
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setVelocity(float velocity) {
        this.velocity = velocity;
    }

    public void onClick() {
        velocity = JUMP_FORCE;
    }

    public void fly() {
        velocity += GRAVITY;

        if (velocity < -MAX_VELOCITY) velocity = -MAX_VELOCITY;
        if (velocity > MAX_VELOCITY) velocity = MAX_VELOCITY;

        y += velocity;
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        int frameMultiplier = 10;

        Color originalColor = new Color(batch.getColor());

        if (hasSpeedBoost) {
            batch.setColor(1.0f, 0.9f, 0.2f, 1.0f);
        } else if (hasShield) {
            batch.setColor(0.3f, 0.6f, 1.0f, 1.0f);
        }

        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);

        batch.setColor(originalColor);

        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }
}