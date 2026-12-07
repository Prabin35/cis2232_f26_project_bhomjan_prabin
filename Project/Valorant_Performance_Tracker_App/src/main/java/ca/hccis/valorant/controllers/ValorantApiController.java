package ca.hccis.valorant.controllers;

import ca.hccis.valorant.bo.ValorantApiBO;
import ca.hccis.valorant.entity.api.Agent;
import ca.hccis.valorant.entity.api.Weapon;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

/**
 * Assignment 4 - Access an existing API.
 *
 * Calls the free Valorant API (https://valorant-api.com, no key needed) to
 * show the game's agents and weapons. Reached from the "Game Data" item in
 * the main menu. The details of the agent or weapon being viewed are also
 * printed to the console.
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
@Controller
@RequestMapping("/valorantapi")
public class ValorantApiController {

    private static final Logger logger = LoggerFactory.getLogger(ValorantApiController.class);

    public static final String MESSAGE_NO_DATA =
            "No data came back from the Valorant API. Check the internet connection.";

    /**
     * Default page: the agent list.
     *
     * @return redirect to the agent list
     */
    @RequestMapping("")
    public String home() {
        return "redirect:/valorantapi/agents";
    }

    /**
     * Shows every playable agent, or only the agents with the role picked.
     *
     * @param model the model
     * @param role  role to filter on (optional)
     * @return the agent list view
     */
    @RequestMapping("/agents")
    public String agents(Model model, @RequestParam(name = "role", required = false) String role) {

        ArrayList<Agent> agents = ValorantApiBO.getAgents();

        if (agents.isEmpty()) {
            model.addAttribute("messageError", MESSAGE_NO_DATA);
        }

        model.addAttribute("roles", ValorantApiBO.getRoleNames(agents));

        if (role != null && !role.isBlank()) {
            agents = ValorantApiBO.getAgentsByRole(agents, role);
            model.addAttribute("selectedRole", role);
            if (!agents.isEmpty()) {
                model.addAttribute("roleDescription", agents.get(0).getRole().getCleanDescription());
            }
        }

        model.addAttribute("agents", agents);

        System.out.println("--- Agents shown on page (" + agents.size() + ") ---");
        for (Agent agent : agents) {
            System.out.println(agent.toSummary());
        }

        return "valorantapi/agents";
    }

    /**
     * Shows all the information for one agent (searched by name).
     *
     * @param model the model
     * @param name  agent name typed or clicked
     * @return the agent details view, or the list if not found
     */
    @RequestMapping("/agent")
    public String agent(Model model, @RequestParam(name = "name", required = false) String name) {

        Agent agent = ValorantApiBO.findAgent(ValorantApiBO.getAgents(), name);

        if (agent == null) {
            logger.info("Agent not found: " + name);
            model.addAttribute("messageError", "No agent found named \"" + name + "\".");
            return agents(model, null);
        }

        // Rubric: attributes displayed to the console
        System.out.println(agent);

        model.addAttribute("agent", agent);
        return "valorantapi/agent";
    }

    /**
     * Shows every weapon from cheapest to most expensive.
     *
     * @param model the model
     * @return the weapon list view
     */
    @RequestMapping("/weapons")
    public String weapons(Model model) {

        ArrayList<Weapon> weapons = ValorantApiBO.sortByCost(ValorantApiBO.getWeapons());

        if (weapons.isEmpty() && !model.containsAttribute("messageError")) {
            model.addAttribute("messageError", MESSAGE_NO_DATA);
        }

        model.addAttribute("weapons", weapons);

        System.out.println("--- Weapons shown on page (" + weapons.size() + ") ---");
        for (Weapon weapon : weapons) {
            System.out.println(weapon.toSummary());
        }

        return "valorantapi/weapons";
    }

    /**
     * Shows all the information for one weapon (searched by name) plus a
     * shots-to-kill table calculated from its damage ranges.
     *
     * @param model the model
     * @param name  weapon name typed or clicked
     * @return the weapon details view, or the list if not found
     */
    @RequestMapping("/weapon")
    public String weapon(Model model, @RequestParam(name = "name", required = false) String name) {

        Weapon weapon = ValorantApiBO.findWeapon(ValorantApiBO.getWeapons(), name);

        if (weapon == null) {
            logger.info("Weapon not found: " + name);
            model.addAttribute("messageError", "No weapon found named \"" + name + "\".");
            return weapons(model);
        }

        // Rubric: attributes displayed to the console
        System.out.println(weapon);
        System.out.println(ValorantApiBO.buildShotsToKillTable(weapon));

        model.addAttribute("weapon", weapon);
        model.addAttribute("shotsToKill", ValorantApiBO.getShotsToKill(weapon));
        model.addAttribute("bodyDps", ValorantApiBO.calculateBodyDps(weapon));
        model.addAttribute("playerHealth", ValorantApiBO.PLAYER_HEALTH);
        return "valorantapi/weapon";
    }
}