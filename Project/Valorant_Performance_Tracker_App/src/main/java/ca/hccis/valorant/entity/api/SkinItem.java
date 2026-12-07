package ca.hccis.valorant.entity.api;

/**
 * A chroma (colour variant) or level (upgrade) of a skin.
 * Both arrays inside a skin share these fields.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class SkinItem {

    private String uuid;
    private String displayName;

    public String getUuid() {
        return uuid;
    }

    public String getDisplayName() {
        return displayName;
    }
}