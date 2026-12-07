package ca.hccis.valorant.entity.api;

import ca.hccis.valorant.util.TextUtility;

import java.util.ArrayList;

/**
 * A Valorant weapon from https://valorant-api.com/v1/weapons
 *
 * This is the most nested part of the api:
 * weapon -> weaponStats -> adsStats / damageRanges[]
 * weapon -> shopData -> gridPosition
 * weapon -> skins[] -> chromas[] / levels[]
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class Weapon {

    private String uuid;
    private String displayName;
    private String category;
    private String defaultSkinUuid;
    private String displayIcon;
    private String killStreamIcon;
    private WeaponStats weaponStats;
    private ShopData shopData;
    private ArrayList<Skin> skins;

    public String getUuid() {
        return uuid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCategory() {
        return category;
    }

    public String getDefaultSkinUuid() {
        return defaultSkinUuid;
    }

    public String getDisplayIcon() {
        return displayIcon;
    }

    public String getKillStreamIcon() {
        return killStreamIcon;
    }

    public WeaponStats getWeaponStats() {
        return weaponStats;
    }

    public ShopData getShopData() {
        return shopData;
    }

    public ArrayList<Skin> getSkins() {
        return skins == null ? new ArrayList<>() : skins;
    }

    /**
     * @return the cost in credits, or 0 when there is no shop data (melee)
     */
    public int getCost() {
        return shopData == null ? 0 : shopData.getCost();
    }

    /**
     * Counts the skins that are real skins (not the "Standard" default or
     * the "Random Favorite Skin" option).
     *
     * @return number of real skins
     */
    public int getRealSkinCount() {

        int count = 0;

        for (Skin skin : getSkins()) {
            String name = skin.getDisplayName();
            if (name != null
                    && !name.startsWith("Standard")
                    && !name.equals("Random Favorite Skin")) {
                count++;
            }
        }

        return count;
    }

    /**
     * Adds up the chromas (colour variants) across every skin.
     *
     * @return total chromas
     */
    public int getTotalChromas() {

        int total = 0;

        for (Skin skin : getSkins()) {
            total += skin.getChromas().size();
        }

        return total;
    }

    /**
     * Finds the skin with the most upgrade levels.
     *
     * @return that skin, or null when there are no skins
     */
    public Skin getMostUpgradedSkin() {

        Skin best = null;

        for (Skin skin : getSkins()) {
            if (best == null || skin.getLevels().size() > best.getLevels().size()) {
                best = skin;
            }
        }

        return best;
    }

    /**
     * One line summary used in the weapon list.
     *
     * @return name, category and cost
     */
    public String toSummary() {

        String type = shopData == null
                ? TextUtility.formatEnum(category)
                : shopData.getCategoryText();

        return String.format("%-10s %-16s %6s", displayName, type,
                shopData == null ? "Free" : getCost() + "");
    }

    /**
     * All the attributes of the weapon, going through every nested object.
     *
     * @return text to print on the console
     */
    @Override
    public String toString() {

        String nl = System.lineSeparator();
        StringBuilder sb = new StringBuilder();

        sb.append("========================================").append(nl);
        sb.append("WEAPON: ").append(displayName.toUpperCase()).append(nl);
        sb.append("========================================").append(nl);
        sb.append("UUID:                ").append(uuid).append(nl);
        sb.append("Category:            ").append(TextUtility.formatEnum(category)).append(nl);
        sb.append("Default skin UUID:   ").append(defaultSkinUuid).append(nl);
        sb.append("Icon:                ").append(displayIcon).append(nl);
        sb.append("Kill feed icon:      ").append(killStreamIcon).append(nl);

        // ---- shopData object
        sb.append(nl).append("--- SHOP ---").append(nl);
        if (shopData == null) {
            sb.append("Not sold in the shop (every player always has it).").append(nl);
        } else {
            sb.append("Cost:                ").append(shopData.getCost()).append(" credits").append(nl);
            sb.append("Shop category:       ").append(shopData.getCategoryText())
                    .append(" (").append(shopData.getCategory()).append(")").append(nl);
            if (shopData.getGridPosition() != null) {
                sb.append("Buy menu position:   row ").append(shopData.getGridPosition().getRow())
                        .append(", column ").append(shopData.getGridPosition().getColumn()).append(nl);
            }
            sb.append("Can be dropped:      ").append(shopData.isCanBeTrashed() ? "Yes" : "No").append(nl);
        }

        // ---- weaponStats object
        sb.append(nl).append("--- STATS ---").append(nl);
        if (weaponStats == null) {
            sb.append("No combat stats (melee weapon).").append(nl);
        } else {
            WeaponStats s = weaponStats;
            sb.append(String.format("Fire rate:           %.2f rounds/sec%n", s.getFireRate()));
            sb.append("Magazine size:       ").append(s.getMagazineSize()).append(nl);
            sb.append(String.format("Reload time:         %.2f sec%n", s.getReloadTimeSeconds()));
            sb.append(String.format("Equip time:          %.2f sec%n", s.getEquipTimeSeconds()));
            sb.append(String.format("Run speed:           %.0f%%%n", s.getRunSpeedMultiplier() * 100));
            sb.append(String.format("First shot spread:   %.2f degrees%n", s.getFirstBulletAccuracy()));
            sb.append("Pellets per shot:    ").append(s.getShotgunPelletCount()).append(nl);
            sb.append("Wall penetration:    ").append(TextUtility.formatEnum(s.getWallPenetration())).append(nl);
            sb.append("Fire mode:           ")
                    .append(s.getFireMode() == null ? "Automatic" : TextUtility.formatEnum(s.getFireMode()))
                    .append(nl);
            sb.append("Special feature:     ").append(TextUtility.formatEnum(s.getFeature())).append(nl);
            sb.append("Alt fire:            ").append(TextUtility.formatEnum(s.getAltFireType())).append(nl);

            // nested adsStats
            if (s.getAdsStats() != null) {
                AdsStats a = s.getAdsStats();
                sb.append(nl).append("--- AIM DOWN SIGHTS ---").append(nl);
                sb.append(String.format("Zoom:                %.2fx%n", a.getZoomMultiplier()));
                sb.append(String.format("ADS fire rate:       %.2f rounds/sec%n", a.getFireRate()));
                sb.append(String.format("ADS run speed:       %.0f%%%n", a.getRunSpeedMultiplier() * 100));
                sb.append("Burst count:         ").append(a.getBurstCount()).append(nl);
                sb.append(String.format("ADS first shot:      %.2f degrees%n", a.getFirstBulletAccuracy()));
            }

            // nested altShotgunStats (Classic)
            if (s.getAltShotgunStats() != null) {
                sb.append(nl).append("--- ALT FIRE SHOTGUN ---").append(nl);
                sb.append("Pellets:             ").append(s.getAltShotgunStats().getShotgunPelletCount()).append(nl);
                sb.append(String.format("Burst rate:          %.2f%n", s.getAltShotgunStats().getBurstRate()));
            }

            // nested airBurstStats (Bucky)
            if (s.getAirBurstStats() != null) {
                sb.append(nl).append("--- AIR BURST ---").append(nl);
                sb.append("Pellets:             ").append(s.getAirBurstStats().getShotgunPelletCount()).append(nl);
                sb.append(String.format("Burst distance:      %.1f m%n", s.getAirBurstStats().getBurstDistance()));
            }

            // array of damageRanges
            sb.append(nl).append("--- DAMAGE BY RANGE ---").append(nl);
            sb.append(String.format("%-12s %8s %8s %8s%n", "Range (m)", "Head", "Body", "Legs"));
            for (DamageRange d : s.getDamageRanges()) {
                sb.append(String.format("%-12s %8.1f %8.1f %8.1f%n",
                        String.format("%.0f - %.0f", d.getRangeStartMeters(), d.getRangeEndMeters()),
                        d.getHeadDamage(), d.getBodyDamage(), d.getLegDamage()));
            }
        }

        // array of skins, each with arrays of chromas and levels
        sb.append(nl).append("--- SKINS ---").append(nl);
        sb.append("Skins in the game:   ").append(getRealSkinCount()).append(nl);
        sb.append("Total colour chromas:").append(" ").append(getTotalChromas()).append(nl);
        Skin best = getMostUpgradedSkin();
        if (best != null) {
            sb.append("Most upgrade levels: ").append(best.getDisplayName())
                    .append(" (").append(best.getLevels().size()).append(" levels, ")
                    .append(best.getChromas().size()).append(" chromas)").append(nl);
        }

        return sb.toString();
    }

    /**
     * @return readable category, ex. "Rifle" (used on the web page)
     */
    public String getCategoryName() {
        return TextUtility.formatEnum(category);
    }

    /**
     * @return shop category text, or the category when there is no shop data
     */
    public String getTypeName() {
        return shopData == null ? getCategoryName() : shopData.getCategoryText();
    }
}