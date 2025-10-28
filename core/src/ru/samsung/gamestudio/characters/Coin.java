package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

public class Coin {
    Texture texture;
    int x, y;
    int width = 80, height = 80;
    int speed;
    boolean isCollected = false;
    Random random;
    int frameCounter;

    Texture[] framesArray;

    public Coin(int x, int speed) {
        this.x = x;
        this.speed = speed;
        this.random = new Random();

        frameCounter = 0;
        framesArray = new Texture[]{
                new Texture("coins/coin1.png"),
                new Texture("coins/coin2.png"),
                new Texture("coins/coin3.png"),
                new Texture("coins/coin4.png"),
        };


        this.y = 200 + random.nextInt(300);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void draw(Batch batch) {
        if (!isCollected) {
            int frameMultiplier = 10;
            batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
            if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;
        }
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            respawn();
        }
    }

    public boolean isCollected(Bird bird) {
        if (isCollected) return false;

        float collisionBuffer = 0.2f;
        float birdCenterX = bird.x + bird.width / 2;
        float birdCenterY = bird.y + bird.height / 2;
        float coinCenterX = x + width / 2;
        float coinCenterY = y + height / 2;

        float distanceX = Math.abs(birdCenterX - coinCenterX);
        float distanceY = Math.abs(birdCenterY - coinCenterY);

        return distanceX < (bird.width / 2 + width / 2) * (1 - collisionBuffer) &&
                distanceY < (bird.height / 2 + height / 2) * (1 - collisionBuffer);
    }

    public void collect() {
        isCollected = true;
    }

    public void respawn() {
        isCollected = false;
        x = 1500 + random.nextInt(500);

        y = 200 + random.nextInt(300);
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }
}