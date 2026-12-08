package io.github.snehilk3372.angrybirds;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class DamageStageTest {

    @Test
    void undamagedIsStageZero() {
        assertEquals(0, DamageStage.of(100f, 100f, 0.75f, 0.5f, 0.25f));
    }

    @Test
    void eachThresholdCrossedAddsAStage() {
        assertEquals(1, DamageStage.of(70f, 100f, 0.75f, 0.5f, 0.25f));
        assertEquals(2, DamageStage.of(40f, 100f, 0.75f, 0.5f, 0.25f));
        assertEquals(3, DamageStage.of(10f, 100f, 0.75f, 0.5f, 0.25f));
    }

    @Test
    void healthExactlyOnAThresholdHasNotCrossedIt() {
        assertEquals(0, DamageStage.of(75f, 100f, 0.75f, 0.5f, 0.25f));
        assertEquals(1, DamageStage.of(50f, 100f, 0.75f, 0.5f, 0.25f));
    }

    @Test
    void badlyHurtPigReachesItsWorstStage() {
        // Regression: the old if/else-if checked 66% before 33%, so stage 2 was unreachable.
        assertEquals(2, DamageStage.of(20f, 100f, 0.66f, 0.33f));
    }

    @Test
    void negativeHealthIsTheWorstStage() {
        assertEquals(3, DamageStage.of(-5f, 100f, 0.75f, 0.5f, 0.25f));
    }

    @Test
    void pickReturnsTheFrameForTheStage() {
        assertEquals("cracked", DamageStage.pick(2, "intact", "dented", "cracked", "broken"));
    }

    @Test
    void pickFallsBackToTheWorstFrameThatExists() {
        // Most blocks ship only two frames; stages 2 and 3 should keep showing frame 1.
        assertEquals("dented", DamageStage.pick(3, "intact", "dented", null, null));
    }

    @Test
    void pickWithAStagePastTheLastFrameUsesTheLastFrame() {
        assertEquals("dented", DamageStage.pick(5, "intact", "dented"));
    }

    @Test
    void pickWithNoFramesReturnsNull() {
        assertNull(DamageStage.pick(1, (String) null, null));
    }
}
