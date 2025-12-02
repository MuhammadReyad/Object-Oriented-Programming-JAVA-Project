package com.reyad.piano;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class PianoKey {

    private Texture keyTexture;
    private Sound keySound;
    private Rectangle bounds;

    public PianoKey(Texture texture, Sound sound, float x, float y, float width, float height) {
        this.keyTexture = texture;
        this.keySound = sound;
        this.bounds = new Rectangle(x, y, width, height);
    }

    public void draw(SpriteBatch batch) {
        batch.draw(keyTexture, bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public boolean isPressed(float touchX, float touchY) {
        return bounds.contains(touchX, touchY);
    }

    public void playSound() {
        if (keySound != null) {
            keySound.play();
        }
    }
}
