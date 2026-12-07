package ca.hccis.valorant.entity.api;

/**
 * Damage a weapon does over a range of distance.
 * Array inside weaponStats: "damageRanges": [ ... ]
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class DamageRange {

    private double rangeStartMeters;
    private double rangeEndMeters;
    private double headDamage;
    private double bodyDamage;
    private double legDamage;

    public double getRangeStartMeters() {
        return rangeStartMeters;
    }

    public double getRangeEndMeters() {
        return rangeEndMeters;
    }

    public double getHeadDamage() {
        return headDamage;
    }

    public double getBodyDamage() {
        return bodyDamage;
    }

    public double getLegDamage() {
        return legDamage;
    }
}