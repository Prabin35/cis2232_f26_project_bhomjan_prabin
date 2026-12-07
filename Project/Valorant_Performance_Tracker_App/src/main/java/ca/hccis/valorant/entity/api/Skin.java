package ca.hccis.valorant.entity.api;

import java.util.ArrayList;

/**
 * A weapon skin. The weapon json has an array of these: "skins": [ ... ]
 * and each skin has its own arrays of chromas and levels.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class Skin {

    private String uuid;
    private String displayName;
    private String contentTierUuid;
    private ArrayList<SkinItem> chromas;
    private ArrayList<SkinItem> levels;

    public String getUuid() {
        return uuid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getContentTierUuid() {
        return contentTierUuid;
    }

    public ArrayList<SkinItem> getChromas() {
        return chromas == null ? new ArrayList<>() : chromas;
    }

    public ArrayList<SkinItem> getLevels() {
        return levels == null ? new ArrayList<>() : levels;
    }
}