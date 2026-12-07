package ca.hccis.valorant.entity.api;

/**
 * Air burst alt-fire stats (the Bucky's right click).
 * Nested in weaponStats: "airBurstStats": { ... } (null for most weapons)
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class AirBurstStats {

    private int shotgunPelletCount;
    private double burstDistance;

    public int getShotgunPelletCount() {
        return shotgunPelletCount;
    }

    public double getBurstDistance() {
        return burstDistance;
    }
}