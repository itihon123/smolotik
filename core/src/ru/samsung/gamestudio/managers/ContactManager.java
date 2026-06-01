package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.physics.box2d.*;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.objects.BonusObject;
import ru.samsung.gamestudio.objects.GameObject;
import ru.samsung.gamestudio.objects.ShipObject;

public class ContactManager {

    World world;

    public ContactManager(World world) {
        this.world = world;

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {

                Fixture fixA = contact.getFixtureA();
                Fixture fixB = contact.getFixtureB();

                int cDef = fixA.getFilterData().categoryBits;
                int cDef2 = fixB.getFilterData().categoryBits;

                if (cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.BULLET_BIT
                        || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.BULLET_BIT
                        || cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.SHIP_BIT
                        || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.SHIP_BIT) {

                    ((GameObject) fixA.getUserData()).hit();
                    ((GameObject) fixB.getUserData()).hit();
                }

                if (cDef == GameSettings.BONUS_BIT && cDef2 == GameSettings.SHIP_BIT
                        || cDef2 == GameSettings.BONUS_BIT && cDef == GameSettings.SHIP_BIT) {

                    BonusObject bonus = (fixA.getFilterData().categoryBits == GameSettings.BONUS_BIT)
                            ? (BonusObject) fixA.getUserData() : (BonusObject) fixB.getUserData();

                    ShipObject ship = (fixA.getFilterData().categoryBits == GameSettings.SHIP_BIT)
                            ? (ShipObject) fixA.getUserData() : (ShipObject) fixB.getUserData();

                    if (bonus.trigger()) {
                        if (bonus.getType() == BonusObject.Type.HEAL) {
                            ship.addLife();
                        } else if (bonus.getType() == BonusObject.Type.TRIPLE_SHOT) {
                            ship.activateTripleShot();
                        }
                    }
                }
            }

            @Override
            public void endContact(Contact contact) {
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
            }
        });
    }
}
