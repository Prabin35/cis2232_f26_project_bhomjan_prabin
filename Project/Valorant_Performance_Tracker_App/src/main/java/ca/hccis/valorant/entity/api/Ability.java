package ca.hccis.valorant.entity.api;

import ca.hccis.valorant.util.TextUtility;

/**
 * One of an agent's abilities.
 * The json has an array of these inside each agent: "abilities": [ ... ]
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class Ability {

    private String slot;
    private String displayName;
    private String description;
    private String displayIcon;

    public String getSlot() {
        return slot;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public String getDisplayIcon() {
        return displayIcon;
    }

    /**
     * @return the description without the game markup (used on the web page)
     */
    public String getCleanDescription() {
        return TextUtility.cleanText(description);
    }
}