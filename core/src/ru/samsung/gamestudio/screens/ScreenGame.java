package ru.samsung.gamestudio.screens;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.characters.Bird;
import ru.samsung.gamestudio.characters.Coin;
import ru.samsung.gamestudio.characters.Shield;
import ru.samsung.gamestudio.characters.SpeedBoost;
import ru.samsung.gamestudio.characters.Tube;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenGame implements Screen {

    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;

    boolean isPaused = false;
    TextButton buttonPause;
    MyGdxGame myGdxGame;

    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;

    int tubeCount = 3;
    Tube[] tubes;

    Coin[] coins;
    int coinCount = 2;
    int coinsCollected = 0;

    int gamePoints;
    boolean isGameOver;

    int baseSpeed = 6;
    int currentSpeed;
    int difficultyInterval = 10;
    float speedMultiplier = 1.0f;

    Shield shield;
    PointCounter shieldCounter;


    SpeedBoost speedBoost;
    PointCounter speedCounter;

    float shieldSpawnTimer = 0;
    float speedSpawnTimer = 0;
    final float SHIELD_SPAWN_TIME = 15f;
    final float SPEED_SPAWN_TIME = 20f;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        initTubes();
        initCoins();
        background = new MovingBackground();
        bird = new Bird(20, SCR_HEIGHT / 2, 250, 200);
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop, "Score: ");

        shield = new Shield(SCR_WIDTH + 800, currentSpeed);
        speedBoost = new SpeedBoost(SCR_WIDTH + 1200, currentSpeed);

        shieldCounter = new PointCounter(SCR_WIDTH - 400, SCR_HEIGHT - pointCounterMarginTop, "Shield: ");
        speedCounter = new PointCounter(SCR_WIDTH - 400, SCR_HEIGHT - pointCounterMarginTop - 60, "Speed: ");

        buttonPause = new TextButton(50, SCR_HEIGHT - 100, "Pause");
        buttonPause.setSize(300, 90);

        currentSpeed = baseSpeed;
    }


    @Override
    public void show() {
        gamePoints = 0;
        coinsCollected = 0;
        isGameOver = false;
        isPaused = false;
        currentSpeed = baseSpeed;
        speedMultiplier = 1.0f;
        bird.setY(SCR_HEIGHT / 2);
        bird.setVelocity(0);
        bird.deactivateShield();
        bird.deactivateSpeedBoost();
        initTubes();
        initCoins();

        shieldSpawnTimer = 0;
        speedSpawnTimer = 0;


        shield.x = 500;
        speedBoost.x = 700;

        background.setBackground(0);

        if (myGdxGame.musicManager != null) {
            myGdxGame.musicManager.playGameMusic();
        }
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    void initCoins() {
        coins = new Coin[coinCount];
        for (int i = 0; i < coinCount; i++) {
            coins[i] = new Coin(SCR_WIDTH + i * 600, currentSpeed);
        }
    }

    void updateDifficulty() {
        int difficultyLevel = gamePoints / difficultyInterval;
        speedMultiplier = 1.0f + (difficultyLevel * 0.1f);
        currentSpeed = (int)(baseSpeed * speedMultiplier);

        for (Tube tube : tubes) {
            tube.setSpeed(currentSpeed);
            tube.decreaseGap(gamePoints);
        }

        for (Coin coin : coins) {
            coin.setSpeed(currentSpeed);
        }

        shield.setSpeed(currentSpeed);
        speedBoost.setSpeed(currentSpeed);

        }

    @Override
    public void render(float delta) {
        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            if (myGdxGame.musicManager != null) {
                myGdxGame.musicManager.playMenuMusic();
            }
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }

        background.update(delta);
        bird.update(delta);

        shield.update(delta);
        speedBoost.move();

        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonPause.isHit((int) touch.x, (int) touch.y)) {
                togglePause();
            } else if (!isPaused) {
                bird.onClick();
            }
        }

        if (!isPaused) {
            updateDifficulty();

            shieldSpawnTimer += delta;
            speedSpawnTimer += delta;

            if (shieldSpawnTimer >= SHIELD_SPAWN_TIME) {
                shield.respawn();
                shieldSpawnTimer = 0;

            }

            if (speedSpawnTimer >= SPEED_SPAWN_TIME) {
                speedBoost.respawn();
                speedSpawnTimer = 0;
            }

            shield.move();
            speedBoost.move();

            bird.fly();

            if (!bird.isInField()) {
                isGameOver = true;
            }

            for (Tube tube : tubes) {
                tube.move();
                if (tube.isHit(bird) && !bird.hasShield()) {
                    isGameOver = true;
                } else if (tube.needAddPoint(bird)) {
                    gamePoints += 1;
                    tube.setPointReceived();
                }
            }

            for (Coin coin : coins) {
                coin.move();
                if (coin.isCollected(bird)) {
                    coin.collect();
                    coinsCollected++;
                    gamePoints += 2;
                    coin.respawn();
                }
            }

            if (shield.isCollected(bird)) {
                shield.collect();
                bird.activateShield();
                gamePoints += 5;

            }

            if (speedBoost.isCollected(bird)) {
                speedBoost.collect();
                bird.activateSpeedBoost();
                gamePoints += 3;

            }

            if (bird.hasShield() && !shield.isActive()) {
                bird.deactivateShield();
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        bird.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        for (Coin coin : coins) coin.draw(myGdxGame.batch);
        shield.draw(myGdxGame.batch);
        speedBoost.draw(myGdxGame.batch);

        pointCounter.draw(myGdxGame.batch, gamePoints);
        buttonPause.draw(myGdxGame.batch);



        myGdxGame.batch.end();
    }


    private void togglePause() {
        isPaused = !isPaused;
        if (myGdxGame.musicManager != null) {
            if (isPaused) {
                myGdxGame.musicManager.pauseCurrentMusic();
            } else {
                myGdxGame.musicManager.resumeCurrentMusic();
            }
        }

        if (isPaused) {
            buttonPause.setText("Resume");
        } else {
            buttonPause.setText("Pause");
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {
        if (!isPaused) {
            togglePause();
        }
    }

    @Override
    public void resume() {
        //if (myGdxGame.musicManager != null) {
          //  myGdxGame.musicManager.resumeCurrentMusic();
        //}
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        shieldCounter.dispose();
        speedCounter.dispose();
        buttonPause.dispose();
        shield.dispose();
        speedBoost.dispose();
        for (int i = 0; i < tubeCount; i++) {
            tubes[i].dispose();
        }
        for (int i = 0; i < coinCount; i++) {
            coins[i].dispose();
        }
    }
}