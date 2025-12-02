package com.reyad.piano;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

public class PianoGame extends ApplicationAdapter {

    private SpriteBatch batch;

    private Texture whiteKeyTexture;
    private Texture blackKeyTexture;

    private Sound soundC, soundD, soundE, soundF, soundG;

    private Sound soundCsharp, soundDsharp, soundFsharp;

    private List<PianoKey> pianoKeys;

    @Override
    public void create() {
        batch = new SpriteBatch();

        try {
            whiteKeyTexture = new Texture("white_key.png");
            blackKeyTexture = new Texture("black_key.png");

            soundC = Gdx.audio.newSound(Gdx.files.internal("sounds/C.mp3"));
            soundD = Gdx.audio.newSound(Gdx.files.internal("sounds/D.mp3"));
            soundE = Gdx.audio.newSound(Gdx.files.internal("sounds/E.mp3"));
            soundF = Gdx.audio.newSound(Gdx.files.internal("sounds/F.mp3"));
            soundG = Gdx.audio.newSound(Gdx.files.internal("sounds/G.mp3"));

            soundCsharp = Gdx.audio.newSound(Gdx.files.internal("sounds/Csharp.mp3"));
            soundDsharp = Gdx.audio.newSound(Gdx.files.internal("sounds/Dsharp.mp3"));
            soundFsharp = Gdx.audio.newSound(Gdx.files.internal("sounds/Fsharp.mp3"));

        } catch (Exception e) {
            System.out.println("Error loading assets: " + e.getMessage());
            if (whiteKeyTexture == null) whiteKeyTexture = new Texture("badlogic.jpg");
            if (blackKeyTexture == null) blackKeyTexture = new Texture("badlogic.jpg");
        }

        pianoKeys = new ArrayList<>();

        float whiteKeyWidth = 100;
        float whiteKeyHeight = 300;
        float blackKeyWidth = 60;
        float blackKeyHeight = 180;

        float startX = 50;
        float startY = 50;
        float gap = 10;

        pianoKeys.add(new PianoKey(whiteKeyTexture, soundC, startX + (whiteKeyWidth + gap) * 0, startY, whiteKeyWidth, whiteKeyHeight));
        pianoKeys.add(new PianoKey(whiteKeyTexture, soundD, startX + (whiteKeyWidth + gap) * 1, startY, whiteKeyWidth, whiteKeyHeight));
        pianoKeys.add(new PianoKey(whiteKeyTexture, soundE, startX + (whiteKeyWidth + gap) * 2, startY, whiteKeyWidth, whiteKeyHeight));
        pianoKeys.add(new PianoKey(whiteKeyTexture, soundF, startX + (whiteKeyWidth + gap) * 3, startY, whiteKeyWidth, whiteKeyHeight));
        pianoKeys.add(new PianoKey(whiteKeyTexture, soundG, startX + (whiteKeyWidth + gap) * 4, startY, whiteKeyWidth, whiteKeyHeight));

        float blackKeyY = startY + (whiteKeyHeight - blackKeyHeight) + 10;

        float cSharpX = startX + whiteKeyWidth - (blackKeyWidth / 2);
        pianoKeys.add(new PianoKey(blackKeyTexture, soundCsharp, cSharpX, blackKeyY, blackKeyWidth, blackKeyHeight));

        float dSharpX = startX + (whiteKeyWidth + gap) * 1 + whiteKeyWidth - (blackKeyWidth / 2);
        pianoKeys.add(new PianoKey(blackKeyTexture, soundDsharp, dSharpX, blackKeyY, blackKeyWidth, blackKeyHeight));

        float fSharpX = startX + (whiteKeyWidth + gap) * 3 + whiteKeyWidth - (blackKeyWidth / 2);
        pianoKeys.add(new PianoKey(blackKeyTexture, soundFsharp, fSharpX, blackKeyY, blackKeyWidth, blackKeyHeight));
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.1f, 0.1f, 0.1f, 1);

        if (Gdx.input.isButtonJustPressed(0)) {
            float touchX = Gdx.input.getX();
            float touchY = Gdx.graphics.getHeight() - Gdx.input.getY();

            for (PianoKey key : pianoKeys) {
                if (key.isPressed(touchX, touchY)) {
                    key.playSound();
                    break;
                }
            }
        }

        batch.begin();
        for (PianoKey key : pianoKeys) {
            key.draw(batch);
        }
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        whiteKeyTexture.dispose();
        blackKeyTexture.dispose();

        soundC.dispose();
        soundD.dispose();
        soundE.dispose();
        soundF.dispose();
        soundG.dispose();

        if (soundCsharp != null) soundCsharp.dispose();
        if (soundDsharp != null) soundDsharp.dispose();
        if (soundFsharp != null) soundFsharp.dispose();
    }
}
