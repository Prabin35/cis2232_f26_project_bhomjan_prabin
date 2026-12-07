package ca.hccis.valorant.entity.api;

import ca.hccis.valorant.util.TextUtility;

/**
 * An agent's role (Duelist, Initiator, Controller, Sentinel).
 * Nested object inside each agent in the json: "role": { ... }
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class Role {

    private String uuid;
    private String displayName;
    private String description;
    private String displayIcon;

    public String getUuid() {
        return uuid;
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