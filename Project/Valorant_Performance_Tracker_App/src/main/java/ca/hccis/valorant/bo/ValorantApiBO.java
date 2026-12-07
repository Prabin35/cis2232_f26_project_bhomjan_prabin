package ca.hccis.valorant.bo;

import ca.hccis.valorant.entity.api.Agent;
import ca.hccis.valorant.entity.api.AgentResponse;
import ca.hccis.valorant.entity.api.DamageRange;
import ca.hccis.valorant.entity.api.ShotsToKillRow;
import ca.hccis.valorant.entity.api.Weapon;
import ca.hccis.valorant.entity.api.WeaponResponse;
import ca.hccis.valorant.util.CisUtilityApi;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Business logic for the Valorant API (https://valorant-api.com).
 * Calls the web service, turns the json into objects with Gson, and
 * searches / sorts / calculates from the results.
 *
 * The api is free and needs no key.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class ValorantApiBO {

    public static final String BASE_URL = "https://valorant-api.com/v1";
    public static final String AGENTS_URL = BASE_URL + "/agents?isPlayableCharacter=true";
    public static final String WEAPONS_URL = BASE_URL + "/weapons";

    // Every player starts a round with 150 health (no shields)
    public static final int PLAYER_HEALTH = 150;

    private static final Gson gson = new Gson();

    // Results are kept after the first call so the api is not called
    // again every time the user picks a menu option.
    private static ArrayList<Agent> agents = null;
    private static ArrayList<Weapon> weapons = null;


    // ------------------------------------------------------------------
    // Calling the web service
    // ------------------------------------------------------------------

    /**
     * Gets every playable agent from the api (only calls it the first time).
     *
     * @return list of agents (empty if the api could not be reached)
     */
    public static ArrayList<Agent> getAgents() {

        if (agents == null) {
            System.out.println("Calling " + AGENTS_URL + " ...");
            String json = CisUtilityApi.getJsonFromApi(AGENTS_URL);
            ArrayList<Agent> result = parseAgents(json);
            if (!result.isEmpty()) {
                agents = result;
            }
            return result;
        }

        return agents;
    }

    /**
     * Gets every weapon from the api (only calls it the first time).
     *
     * @return list of weapons (empty if the api could not be reached)
     */
    public static ArrayList<Weapon> getWeapons() {

        if (weapons == null) {
            System.out.println("Calling " + WEAPONS_URL + " ...");
            String json = CisUtilityApi.getJsonFromApi(WEAPONS_URL);
            ArrayList<Weapon> result = parseWeapons(json);
            if (!result.isEmpty()) {
                weapons = result;
            }
            return result;
        }

        return weapons;
    }


    // ------------------------------------------------------------------
    // Turning json into objects
    // ------------------------------------------------------------------

    /**
     * Converts the agents json into a list of Agent objects. Gson fills in
     * the nested role object and the abilities array automatically.
     *
     * @param json json from the agents endpoint
     * @return list of agents, sorted by name (empty if the json is bad)
     */
    public static ArrayList<Agent> parseAgents(String json) {

        ArrayList<Agent> list = new ArrayList<>();

        if (json == null || json.isBlank()) {
            return list;
        }

        try {
            AgentResponse response = gson.fromJson(json, AgentResponse.class);
            if (response != null && response.getStatus() == 200 && response.getData() != null) {
                list.addAll(response.getData());
            }
        } catch (JsonSyntaxException e) {
            System.out.println("Could not read the agents json: " + e.getMessage());
        }

        list.sort(Comparator.comparing(Agent::getDisplayName));
        return list;
    }

    /**
     * Converts the weapons json into a list of Weapon objects (with their
     * stats, damage ranges, shop data and skins).
     *
     * @param json json from the weapons endpoint
     * @return list of weapons (empty if the json is bad)
     */
    public static ArrayList<Weapon> parseWeapons(String json) {

        ArrayList<Weapon> list = new ArrayList<>();

        if (json == null || json.isBlank()) {
            return list;
        }

        try {
            WeaponResponse response = gson.fromJson(json, WeaponResponse.class);
            if (response != null && response.getStatus() == 200 && response.getData() != null) {
                list.addAll(response.getData());
            }
        } catch (JsonSyntaxException e) {
            System.out.println("Could not read the weapons json: " + e.getMessage());
        }

        return list;
    }


    // ------------------------------------------------------------------
    // Searching, filtering and sorting
    // ------------------------------------------------------------------

    /**
     * Finds an agent by name (not case sensitive). An exact match wins,
     * otherwise the first name that starts with the text is used, so
     * "kay" finds "KAY/O".
     *
     * @param list the agents
     * @param name name typed by the user
     * @return the agent, or null if none matches
     */
    public static Agent findAgent(ArrayList<Agent> list, String name) {

        if (name == null || name.isBlank()) {
            return null;
        }

        String search = name.trim().toLowerCase();

        for (Agent agent : list) {
            if (agent.getDisplayName().equalsIgnoreCase(search)) {
                return agent;
            }
        }

        for (Agent agent : list) {
            if (agent.getDisplayName().toLowerCase().startsWith(search)) {
                return agent;
            }
        }

        return null;
    }

    /**
     * Finds a weapon by name (not case sensitive), same rules as findAgent.
     *
     * @param list the weapons
     * @param name name typed by the user
     * @return the weapon, or null if none matches
     */
    public static Weapon findWeapon(ArrayList<Weapon> list, String name) {

        if (name == null || name.isBlank()) {
            return null;
        }

        String search = name.trim().toLowerCase();

        for (Weapon weapon : list) {
            if (weapon.getDisplayName().equalsIgnoreCase(search)) {
                return weapon;
            }
        }

        for (Weapon weapon : list) {
            if (weapon.getDisplayName().toLowerCase().startsWith(search)) {
                return weapon;
            }
        }

        return null;
    }

    /**
     * Gets the different role names from the agents (Controller, Duelist...).
     *
     * @param list the agents
     * @return sorted list of role names
     */
    public static ArrayList<String> getRoleNames(ArrayList<Agent> list) {

        ArrayList<String> roles = new ArrayList<>();

        for (Agent agent : list) {
            if (!roles.contains(agent.getRoleName())) {
                roles.add(agent.getRoleName());
            }
        }

        roles.sort(String::compareTo);
        return roles;
    }

    /**
     * Gets the agents that have a role (not case sensitive).
     *
     * @param list the agents
     * @param role role name, for example "Duelist"
     * @return agents with that role
     */
    public static ArrayList<Agent> getAgentsByRole(ArrayList<Agent> list, String role) {

        ArrayList<Agent> result = new ArrayList<>();

        for (Agent agent : list) {
            if (agent.getRoleName().equalsIgnoreCase(role.trim())) {
                result.add(agent);
            }
        }

        return result;
    }

    /**
     * Copies the weapons and sorts them from cheapest to most expensive.
     *
     * @param list the weapons
     * @return a new sorted list
     */
    public static ArrayList<Weapon> sortByCost(ArrayList<Weapon> list) {

        ArrayList<Weapon> sorted = new ArrayList<>(list);
        sorted.sort(Comparator.comparingInt(Weapon::getCost)
                .thenComparing(Weapon::getDisplayName));
        return sorted;
    }


    // ------------------------------------------------------------------
    // Calculations from the api data
    // ------------------------------------------------------------------

    /**
     * How many hits it takes to kill a player with no shields.
     *
     * @param damage damage per hit
     * @return hits needed, or 0 if the damage is 0
     */
    public static int calculateShotsToKill(double damage) {

        if (damage <= 0) {
            return 0;
        }

        return (int) Math.ceil(PLAYER_HEALTH / damage);
    }

    /**
     * Body shot damage per second at close range
     * (body damage x pellets x fire rate).
     *
     * @param weapon the weapon
     * @return damage per second, or 0 if the weapon has no stats
     */
    public static double calculateBodyDps(Weapon weapon) {

        if (weapon.getWeaponStats() == null
                || weapon.getWeaponStats().getDamageRanges().isEmpty()) {
            return 0;
        }

        DamageRange closest = weapon.getWeaponStats().getDamageRanges().get(0);

        return closest.getBodyDamage()
                * Math.max(1, weapon.getWeaponStats().getShotgunPelletCount())
                * weapon.getWeaponStats().getFireRate();
    }

    /**
     * Builds the shots-to-kill rows for a weapon (one per damage range).
     * Shotguns count every pellet hitting.
     *
     * @param weapon the weapon
     * @return the rows (empty for the melee knife)
     */
    public static ArrayList<ShotsToKillRow> getShotsToKill(Weapon weapon) {

        ArrayList<ShotsToKillRow> rows = new ArrayList<>();

        if (weapon.getWeaponStats() == null) {
            return rows;
        }

        int pellets = Math.max(1, weapon.getWeaponStats().getShotgunPelletCount());

        for (DamageRange d : weapon.getWeaponStats().getDamageRanges()) {
            rows.add(new ShotsToKillRow(
                    String.format("%.0f - %.0f m", d.getRangeStartMeters(), d.getRangeEndMeters()),
                    calculateShotsToKill(d.getHeadDamage() * pellets),
                    calculateShotsToKill(d.getBodyDamage() * pellets),
                    calculateShotsToKill(d.getLegDamage() * pellets)));
        }

        return rows;
    }

    /**
     * Builds a shots-to-kill table for every damage range of a weapon.
     *
     * @param weapon the weapon
     * @return text to print on the console
     */
    public static String buildShotsToKillTable(Weapon weapon) {

        String nl = System.lineSeparator();
        StringBuilder sb = new StringBuilder();

        sb.append("--- SHOTS TO KILL (").append(PLAYER_HEALTH)
                .append(" HP, no shields) ---").append(nl);

        if (weapon.getWeaponStats() == null) {
            sb.append("Not available for this weapon.").append(nl);
            return sb.toString();
        }

        int pellets = Math.max(1, weapon.getWeaponStats().getShotgunPelletCount());
        if (pellets > 1) {
            sb.append("(shotgun - assumes all ").append(pellets)
                    .append(" pellets hit)").append(nl);
        }

        sb.append(String.format("%-12s %8s %8s %8s%n", "Range (m)", "Head", "Body", "Legs"));

        for (DamageRange d : weapon.getWeaponStats().getDamageRanges()) {
            sb.append(String.format("%-12s %8d %8d %8d%n",
                    String.format("%.0f - %.0f", d.getRangeStartMeters(), d.getRangeEndMeters()),
                    calculateShotsToKill(d.getHeadDamage() * pellets),
                    calculateShotsToKill(d.getBodyDamage() * pellets),
                    calculateShotsToKill(d.getLegDamage() * pellets)));
        }

        sb.append(String.format("Close range body DPS: %.1f%n", calculateBodyDps(weapon)));

        return sb.toString();
    }
}