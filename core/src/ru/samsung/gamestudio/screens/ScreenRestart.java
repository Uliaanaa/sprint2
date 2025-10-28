package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;
import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

public class ScreenRestart implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    PointCounter bestScoreCounter;
    PointCounter lastScoreCounter;
    TextButton buttonRestart;
    TextButton buttonMenu;

    int gamePoints;
    int lastScore;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        bestScoreCounter = new PointCounter(SCR_WIDTH/2 + 100, 600, "Best Score: ");
        lastScoreCounter = new PointCounter(SCR_WIDTH/2 + 100, 500, "Last Score: ");

        buttonRestart = new TextButton(SCR_WIDTH/2 - 350, 320, "Restart");
        buttonMenu = new TextButton(SCR_WIDTH/2 + 50, 320, "Menu");

        buttonRestart.setSize(300, 100);
        buttonMenu.setSize(300, 100);

        background = new MovingBackground("backgrounds/restart_bg.png");
    }

    @Override
    public void show() {
        if (gamePoints > myGdxGame.gameData.getHighScore()) {
            myGdxGame.gameData.setHighScore(gamePoints);
        }
        lastScore = gamePoints;
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                if (myGdxGame.musicManager != null) {
                    myGdxGame.musicManager.playGameMusic();
                }
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        bestScoreCounter.draw(myGdxGame.batch, myGdxGame.gameData.getHighScore());
        lastScoreCounter.draw(myGdxGame.batch, lastScore);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
        if (myGdxGame.musicManager != null) {
            myGdxGame.musicManager.pauseCurrentMusic();
        }
    }

    @Override
    public void resume() {
        if (myGdxGame.musicManager != null) {
            myGdxGame.musicManager.resumeCurrentMusic();
        }
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        bestScoreCounter.dispose();
        lastScoreCounter.dispose();
    }
}