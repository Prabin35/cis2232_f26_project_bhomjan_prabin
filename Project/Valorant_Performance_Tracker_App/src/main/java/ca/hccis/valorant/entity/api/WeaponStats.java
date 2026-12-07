package ca.hccis.valorant.entity.api;

import ca.hccis.valorant.util.TextUtility;

import java.util.ArrayList;

/**
 * Combat stats for a weapon. Nested in weapon: "weaponStats": { ... }
 * (null for the melee knife). Has its own nested objects (adsStats,
 * altShotgunStats, airBurstStats) and an array of damageRanges.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class WeaponStats {

    private double fireRate;
    private int magazineSize;
    private double runSpeedMultiplier;
    private double equipTimeSeconds;
    private double reloadTimeSeconds;
    private double firstBulletAccuracy;
    private int shotgunPelletCount;
    private String wallPenetration;
    private String feature;
    private String fireMode;
    private String altFireType;
    private AdsStats adsStats;
    private AltShotgunStats altShotgunStats;
    private AirBurstStats airBurstStats;
    private ArrayList<DamageRange> damageRanges;

    public double getFireRate() {
        return fireRate;
    }

    public int getMagazineSize() {
        return magazineSize;
    }

    public double getRunSpeedMultiplier() {
        return runSpeedMultiplier;
    }

    public double getEquipTimeSeconds() {
        return equipTimeSeconds;
    }

    public double getReloadTimeSeconds() {
        return reloadTimeSeconds;
    }

    public double getFirstBulletAccuracy() {
        return firstBulletAccuracy;
    }

    public int getShotgunPelletCount() {
        return shotgunPelletCount;
    }

    public String getWallPenetration() {
        return wallPenetration;
    }

    public String getFeature() {
        return feature;
    }

    public String getFireMode() {
        return fireMode;
    }

    public String getAltFireType() {
        return altFireType;
    }

    public AdsStats getAdsStats() {
        return adsStats;
    }

    public AltShotgunStats getAltShotgunStats() {
        return altShotgunStats;
    }

    public AirBurstStats getAirBurstStats() {
        return airBurstStats;
    }

    public ArrayList<DamageRange> getDamageRanges() {
        return damageRanges == null ? new ArrayList<>() : damageRanges;
    }

    /**
     * Readable versions of the enum values (used on the web page)
     */
    public String getWallPenetrationName() {
        return TextUtility.formatEnum(wallPenetration);
    }

    public String getFireModeName() {
        return fireMode == null ? "Automatic" : TextUtility.formatEnum(fireMode);
    }

    public String getFeatureName() {
        return TextUtility.formatEnum(feature);
    }

    public String getAltFireName() {
        return TextUtility.formatEnum(altFireType);
    }
}