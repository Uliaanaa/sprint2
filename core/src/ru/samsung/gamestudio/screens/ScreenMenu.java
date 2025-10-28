package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.TextButton;

import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;
import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

public class ScreenMenu implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    TextButton buttonStart;
    TextButton buttonExit;

    TextButton buttonSoundLabel;
    TextButton buttonSoundStatus;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        buttonStart = new TextButton(SCR_WIDTH/2 - 350, 450, "Start");
        buttonExit = new TextButton(SCR_WIDTH/2 + 50, 450, "Exit");

        buttonSoundLabel = new TextButton(SCR_WIDTH/2 - 300, 300, "Sound:");
        buttonSoundStatus = new TextButton(SCR_WIDTH/2, 300, "ON");

        buttonStart.setSize(300, 100);
        buttonExit.setSize(300, 100);

        buttonSoundLabel.setSize(290, 90);
        buttonSoundStatus.setSize(180, 90);

        background = new MovingBackground("backgrounds/restart_bg.png");
    }

    @Override
    public void show() {
        if (myGdxGame.musicManager != null) {
            myGdxGame.musicManager.playMenuMusic();
        }
        updateSoundButtonText();
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                if (myGdxGame.musicManager != null) {
                    myGdxGame.musicManager.playGameMusic();
                }
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
            }

            if (buttonSoundStatus.isHit((int) touch.x, (int) touch.y)) {
                if (myGdxGame.musicManager != null) {
                    myGdxGame.musicManager.setEnabled(!myGdxGame.musicManager.isEnabled());
                    updateSoundButtonText();
                }
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonStart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);
        buttonSoundLabel.draw(myGdxGame.batch);
        buttonSoundStatus.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    private void updateSoundButtonText() {
        if (myGdxGame.musicManager != null) {
            String status = myGdxGame.musicManager.isEnabled() ? "ON" : "OFF";
            buttonSoundStatus.setText(status);
        }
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
        buttonExit.dispose();
        buttonStart.dispose();
        buttonSoundLabel.dispose();
        buttonSoundStatus.dispose();
    }
}