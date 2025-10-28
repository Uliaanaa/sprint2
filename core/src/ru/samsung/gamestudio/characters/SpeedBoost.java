package ru.samsung.gamestudio.characters;


import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

public class SpeedBoost {
    public Texture texture;
    public int x, y;
    public int width = 80, height = 80;
    public int speed;
    public boolean isCollected = false;
    Random random;

    public SpeedBoost(int x, int speed) {
        this.x = x;
        this.speed = speed;
        this.random = new Random();
        this.texture = new Texture("speed.png");

        generateSafePosition();
    }

    private void generateSafePosition() {
        this.y = 150 + random.nextInt(400);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void draw(Batch batch) {
        if (!isCollected) {
            batch.draw(texture, x, y, width, height);
        }
    }

    public void move() {
        if (!isCollected) {
            x -= speed;
            if (x < -width) {
                respawn();
            }
        }
    }

    public boolean isCollected(Bird bird) {
        return !isCollected &&
                bird.x < x + width &&
                bird.x + bird.width > x &&
                bird.y < y + height &&
                bird.y + bird.height > y;
    }

    public void collect() {
        isCollected = true;
    }

    public void respawn() {
        isCollected = false;
        x = 1000 + random.nextInt(400);
        generateSafePosition();

    }

    public void dispose() {
        texture.dispose();
    }
}