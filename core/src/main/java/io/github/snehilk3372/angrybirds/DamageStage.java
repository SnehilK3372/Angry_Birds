package io.github.snehilk3372.angrybirds;

/**
 * Works out which "damaged" texture a pig or block should show.
 *
 * <p>Thresholds are fractions of maximum health, from mildest to worst (for example 0.75, 0.5,
 * 0.25). The stage is how many of them health has fallen below: 0 means undamaged.
 */
public final class DamageStage {
    private DamageStage() {}

    /** Number of thresholds that {@code health} has dropped below. */
    public static int of(float health, float maxHealth, float... thresholds) {
        int stage = 0;
        for (float threshold : thresholds) {
            if (health < maxHealth * threshold) {
                stage++;
            } else {
                break;
            }
        }
        return stage;
    }

    /**
     * Picks the texture for a stage. If that stage has no texture (some blocks ship fewer damage
     * frames), falls back to the most damaged frame that exists below it.
     *
     * @param frames frames[0] is undamaged, frames[k] is the frame for stage k
     * @return the frame to draw, or {@code null} if no frame up to {@code stage} exists
     */
    @SafeVarargs
    public static <T> T pick(int stage, T... frames) {
        for (int k = Math.min(stage, frames.length - 1); k >= 0; k--) {
            if (frames[k] != null) {
                return frames[k];
            }
        }
        return null;
    }
}
