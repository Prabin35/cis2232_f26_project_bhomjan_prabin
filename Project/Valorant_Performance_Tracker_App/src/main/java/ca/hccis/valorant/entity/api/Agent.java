package ca.hccis.valorant.entity.api;

import ca.hccis.valorant.util.TextUtility;

import java.util.ArrayList;

/**
 * A Valorant agent from https://valorant-api.com/v1/agents
 *
 * Holds the nested role object, the array of abilities and the array of
 * background gradient colours from the json.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class Agent {

    private String uuid;
    private String displayName;
    private String description;
    private String developerName;
    private ArrayList<String> characterTags;
    private String displayIcon;
    private String fullPortrait;
    private String killfeedPortrait;
    private String background;
    private ArrayList<String> backgroundGradientColors;
    private boolean isFullPortraitRightFacing;
    private boolean isPlayableCharacter;
    private boolean isAvailableForTest;
    private boolean isBaseContent;
    private Role role;
    private ArrayList<Ability> abilities;

    public String getUuid() {
        return uuid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public String getDeveloperName() {
        return developerName;
    }

    public ArrayList<String> getCharacterTags() {
        return characterTags == null ? new ArrayList<>() : characterTags;
    }

    public String getDisplayIcon() {
        return displayIcon;
    }

    public String getFullPortrait() {
        return fullPortrait;
    }

    public String getKillfeedPortrait() {
        return killfeedPortrait;
    }

    public String getBackground() {
        return background;
    }

    public ArrayList<String> getBackgroundGradientColors() {
        return backgroundGradientColors == null
                ? new ArrayList<>() : backgroundGradientColors;
    }

    public boolean isFullPortraitRightFacing() {
        return isFullPortraitRightFacing;
    }

    public boolean isPlayableCharacter() {
        return isPlayableCharacter;
    }

    public boolean isAvailableForTest() {
        return isAvailableForTest;
    }

    public boolean isBaseContent() {
        return isBaseContent;
    }

    public Role getRole() {
        return role;
    }

    public ArrayList<Ability> getAbilities() {
        return abilities == null ? new ArrayList<>() : abilities;
    }

    /**
     * @return the role name, or "No role" when the role object is null
     */
    public String getRoleName() {
        return role == null ? "No role" : role.getDisplayName();
    }

    /**
     * One line summary used in the agent list.
     *
     * @return name and role
     */
    public String toSummary() {
        return String.format("%-12s %s", displayName, getRoleName());
    }

    /**
     * All the attributes of the agent, including its role and abilities.
     *
     * @return text to print on the console
     */
    @Override
    public String toString() {

        String nl = System.lineSeparator();
        String indent = "                    ";
        StringBuilder sb = new StringBuilder();

        sb.append("========================================").append(nl);
        sb.append("AGENT: ").append(displayName.toUpperCase()).append(nl);
        sb.append("========================================").append(nl);
        sb.append("UUID:               ").append(uuid).append(nl);
        sb.append("Developer name:     ").append(developerName).append(nl);
        sb.append("Description:        ")
                .append(TextUtility.wrap(TextUtility.cleanText(description), 60, indent))
                .append(nl);
        sb.append("Character tags:     ")
                .append(getCharacterTags().isEmpty() ? "None"
                        : String.join(", ", getCharacterTags()))
                .append(nl);
        sb.append("Playable:           ").append(isPlayableCharacter ? "Yes" : "No").append(nl);
        sb.append("Base content:       ").append(isBaseContent ? "Yes (free agent)" : "No (must be unlocked)").append(nl);
        sb.append("Available for test: ").append(isAvailableForTest ? "Yes" : "No").append(nl);
        sb.append("Portrait facing:    ").append(isFullPortraitRightFacing ? "Right" : "Left").append(nl);
        sb.append("Background colours: ")
                .append(getBackgroundGradientColors().isEmpty() ? "None"
                        : "#" + String.join(", #", getBackgroundGradientColors()))
                .append(nl);
        sb.append("Icon:               ").append(displayIcon).append(nl);
        sb.append("Full portrait:      ").append(fullPortrait).append(nl);
        sb.append("Killfeed portrait:  ").append(killfeedPortrait).append(nl);
        sb.append("Background image:   ").append(background).append(nl);

        sb.append(nl).append("--- ROLE ---").append(nl);
        if (role == null) {
            sb.append("No role information.").append(nl);
        } else {
            sb.append("Role:               ").append(role.getDisplayName()).append(nl);
            sb.append("Role UUID:          ").append(role.getUuid()).append(nl);
            sb.append("Role description:   ")
                    .append(TextUtility.wrap(TextUtility.cleanText(role.getDescription()), 60, indent))
                    .append(nl);
            sb.append("Role icon:          ").append(role.getDisplayIcon()).append(nl);
        }

        sb.append(nl).append("--- ABILITIES (").append(getAbilities().size()).append(") ---").append(nl);
        for (Ability ability : getAbilities()) {
            sb.append("[").append(ability.getSlot()).append("] ")
                    .append(ability.getDisplayName()).append(nl);
            sb.append("    ")
                    .append(TextUtility.wrap(TextUtility.cleanText(ability.getDescription()), 72, "    "))
                    .append(nl);
            sb.append("    Icon: ")
                    .append(ability.getDisplayIcon() == null ? "None" : ability.getDisplayIcon())
                    .append(nl);
        }

        return sb.toString();
    }

    /**
     * @return the description without the game markup (used on the web page)
     */
    public String getCleanDescription() {
        return TextUtility.cleanText(description);
    }
}