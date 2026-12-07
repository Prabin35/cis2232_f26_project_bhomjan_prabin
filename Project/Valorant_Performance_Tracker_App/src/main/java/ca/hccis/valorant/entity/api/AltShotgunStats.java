package ca.hccis.valorant.entity.api;

/**
 * Alt-fire shotgun stats (the Classic's right click).
 * Nested in weaponStats: "altShotgunStats": { ... } (null for most weapons)
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class AltShotgunStats {

    private int shotgunPelletCount;
    private double burstRate;

    public int getShotgunPelletCount() {
        return shotgunPelletCount;
    }

    public double getBurstRate() {
        return burstRate;
    }
}