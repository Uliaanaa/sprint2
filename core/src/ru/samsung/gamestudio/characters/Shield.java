package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

public class Shield {
    Texture texture;
    public int x, y;
    public int width = 80, height = 80;
    public int speed;
    boolean isCollected = false;
    boolean isActive = false;
    Random random;



    float shieldTimer = 0;
    final float SHIELD_DURATION = 5f;

    public Shield(int x, int speed) {
        this.x = x;
        this.speed = speed;
        this.random = new Random();
        this.texture = new Texture("shield.png");
        //this.texture = new Texture("birdTiles/shield_texture.png");

        generateSafePosition();
    }

    private void generateSafePosition() {
        this.y = 150 + random.nextInt(400);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void update(float delta) {
        if (isActive) {
            shieldTimer -= delta;
            if (shieldTimer <= 0) {
                isActive = false;
            }
        }
    }

    public void draw(Batch batch) {
        if (!isCollected && !isActive) {
            batch.draw(texture, x, y, width, height);
        }
    }

        public void move() {
            if (!isCollected && !isActive) {
                x -= speed;

                if (x < -width) {
                    respawn();
                }
            }
        }

    public boolean isCollected(Bird bird) {
        return !isCollected && !isActive &&
                bird.x < x + width &&
                bird.x + bird.width > x &&
                bird.y < y + height &&
                bird.y + bird.height > y;
    }

    public void collect() {
        isCollected = true;
        isActive = true;
        shieldTimer = SHIELD_DURATION;
    }

    public boolean isActive() {
        return isActive;
    }

    public float getShieldTimeLeft() {
        return shieldTimer;
    }

    public void respawn() {
        isCollected = false;
        isActive = false;
        x = 800 + random.nextInt(400);
        generateSafePosition();
    }

    public void dispose() {
        texture.dispose();
    }
}