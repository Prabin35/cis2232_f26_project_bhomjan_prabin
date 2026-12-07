package ca.hccis.valorant.entity.api;

/**
 * Stats while aiming down sights. Nested in weaponStats: "adsStats": { ... }
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class AdsStats {

    private double zoomMultiplier;
    private double fireRate;
    private double runSpeedMultiplier;
    private int burstCount;
    private double firstBulletAccuracy;

    public double getZoomMultiplier() {
        return zoomMultiplier;
    }

    public double getFireRate() {
        return fireRate;
    }

    public double getRunSpeedMultiplier() {
        return runSpeedMultiplier;
    }

    public int getBurstCount() {
        return burstCount;
    }

    public double getFirstBulletAccuracy() {
        return firstBulletAccuracy;
    }
}