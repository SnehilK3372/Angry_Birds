package io.github.snehilk3372.angrybirds;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Damage rules applied when two bodies collide. Damage is impulse / 30, above an impulse of 1. */
class CollisionListenerTest {
    private static final float EPS = 1e-4f;

    private final CollisionListener listener = new CollisionListener();
    private Bird bird;
    private Pig pig;
    private Block block;

    @BeforeEach
    void setUp() {
        // Physics-free instances: these constructors create no textures or Box2D bodies.
        bird = new Bird(50) {};
        pig = new Pig(100) {};
        block = new Block(100) {};
    }

    @Test
    void weakImpactsDoNoDamage() {
        listener.handleDamage(bird, pig, 1f);
        assertEquals(50f, bird.getHealth(), EPS);
        assertEquals(100f, pig.getHealth(), EPS);
    }

    @Test
    void birdHittingPigDamagesBoth() {
        listener.handleDamage(bird, pig, 30f);
        assertEquals(49f, bird.getHealth(), EPS);
        assertEquals(99f, pig.getHealth(), EPS);
    }

    @Test
    void contactOrderDoesNotMatter() {
        listener.handleDamage(pig, bird, 60f);
        assertEquals(48f, bird.getHealth(), EPS);
        assertEquals(98f, pig.getHealth(), EPS);
    }

    @Test
    void groundDamagesOnlyThePig() {
        listener.handleDamage("ground", pig, 90f);
        assertEquals(97f, pig.getHealth(), EPS);
        listener.handleDamage(pig, "ground", 30f);
        assertEquals(96f, pig.getHealth(), EPS);
    }

    @Test
    void groundDamagesABird() {
        listener.handleDamage("ground", bird, 30f);
        assertEquals(49f, bird.getHealth(), EPS);
    }

    @Test
    void blockAndBirdBothTakeDamage() {
        listener.handleDamage(block, bird, 60f);
        assertEquals(98f, block.getHealth(), EPS);
        assertEquals(48f, bird.getHealth(), EPS);
    }

    @Test
    void pigLandingOnBlockDamagesBoth() {
        listener.handleDamage(pig, block, 150f);
        assertEquals(95f, pig.getHealth(), EPS);
        assertEquals(95f, block.getHealth(), EPS);
    }

    @Test
    void heavyHitsKeepReducingHealthPastZero() {
        for (int i = 0; i < 4; i++) {
            listener.handleDamage(bird, pig, 900f);
        }
        assertEquals(-20f, pig.getHealth(), EPS);
    }
}
