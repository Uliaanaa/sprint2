package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {

    Texture textureUpperTube;
    Texture textureDownTube;

    Random random;

    int x, gapY;
    int distanceBetweenTubes;

    boolean isPointReceived;

    public int speed = 6;
    final int width = 200;
    final int height = 700;
    int gapHeight = 500;
    int padding = 150;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();
        int[] safePositions = {300, 360, 420};
        gapY = safePositions[random.nextInt(safePositions.length)];

        distanceBetweenTubes = (SCR_WIDTH + width) / tubeCount;
        x = SCR_WIDTH + tubeIdx * distanceBetweenTubes;


        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

        isPointReceived = false;
    }

    public void decreaseGap(int points) {
        if (points > 50) {
            gapHeight = 450;
        } else if (points > 100) {
            gapHeight = 400;
        }
    }

    public int getGapY() {
        return gapY;
    }

    public int getGapHeight() {
        return gapHeight;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x += distanceBetweenTubes * 3;

            int[] safePositions = {300, 360, 420};
            gapY = safePositions[random.nextInt(safePositions.length)];
        }
    }

    public boolean isHit(Bird bird) {
        if (bird.hasShield()) {
            return false;
        }
        float collisionReduction = 0.3f;

        float reducedBirdWidth = bird.width * (1 - collisionReduction);
        float reducedBirdHeight = bird.height * (1 - collisionReduction);
        float reducedBirdX = bird.x + (bird.width - reducedBirdWidth) / 2;
        float reducedBirdY = bird.y + (bird.height - reducedBirdHeight) / 2;

        if (reducedBirdY <= gapY - gapHeight / 2 &&
                reducedBirdX + reducedBirdWidth >= x &&
                reducedBirdX <= x + width)
            return true;

        if (reducedBirdY + reducedBirdHeight >= gapY + gapHeight / 2 &&
                reducedBirdX + reducedBirdWidth >= x &&
                reducedBirdX <= x + width)
            return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}