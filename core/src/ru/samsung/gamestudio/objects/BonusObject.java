package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import ru.samsung.gamestudio.GameSettings;

public class BonusObject extends GameObject {

    public enum Type { HEAL, TRIPLE_SHOT }

    private final Type type;
    private boolean wasCollected;
    private boolean isTriggered;

    public BonusObject(int x, int y, int width, int height, String texturePath, Type type, World world) {
        super(texturePath, x, y, width, height, GameSettings.BONUS_BIT, world);
        this.type = type;
        this.wasCollected = false;
        this.isTriggered = false;

        body.setLinearVelocity(new Vector2(0, -GameSettings.BONUS_VELOCITY));
    }

    public Type getType() {
        return type;
    }

    public boolean trigger() {
        if (isTriggered) {
            return false;
        }
        isTriggered = true;
        wasCollected = true;
        return true;
    }

    public boolean hasToBeDestroyed() {
        return wasCollected || (getY() + height / 2 < 0);
    }

    @Override
    public void hit() {
        wasCollected = true;
    }
}
