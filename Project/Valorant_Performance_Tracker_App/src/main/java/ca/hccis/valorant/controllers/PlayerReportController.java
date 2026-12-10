package ca.hccis.valorant.controllers;

import ca.hccis.valorant.report.PlayerReportDAO;
import ca.hccis.valorant.report.PlayerReportFile;
import ca.hccis.valorant.report.PlayerReportRow;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the Player Performance Report (Sprint 2). Shows the input
 * form, gets the matches for the player from the database using JDBC, saves
 * the report to a file and shows the results with a chart.
 *
 * @author Prabin Bhomjan
 * @since 20261020
 */
@Controller
public class PlayerReportController {
    private final PlayerReportDAO dao = new PlayerReportDAO();

    /**
     * Show the input page where the user enters a player name.
     *
     * @return the report input view
     * @author Prabin Bhomjan
     * @since 20261020
     */
    @GetMapping("/report/player")
    public String showInput() {
        return "report/player-input";
    }

    /**
     * Create the report for the player name entered. The name is checked,
     * the matches are loaded from the database, the chart data is built, and
     * the report is saved to a file in C:\cis2232 if any matches are found.
     *
     * @param playerName the player name entered on the input page
     * @param model      the model used to pass data to the view
     * @return the results view, or the input view with an error message
     * @author Prabin Bhomjan
     * @since 20261020
     */
    @PostMapping("/report/player")
    public String createReport(@RequestParam("playerName") String playerName, Model model) {
        String name = playerName.trim();

        //Check the player name before running the report.
        if (name.isEmpty() || name.length() > 100) {
            model.addAttribute("error", "Please enter a player name (up to 100 characters).");
            return "report/player-input";
        }
        try {
            List<PlayerReportRow> rows = dao.findByPlayer(name);
            model.addAttribute("playerName", name);
            model.addAttribute("rows", rows);
            model.addAttribute("hasRows", !rows.isEmpty());

            //Build the labels and values for the ACS chart.
            List<String> labels = new ArrayList<>();
            List<Double> acsValues = new ArrayList<>();
            for (PlayerReportRow row : rows) {
                labels.add(row.getAgent() + " - " + row.getMap());
                acsValues.add(row.getAcs());
            }
            model.addAttribute("labels", labels);
            model.addAttribute("acsValues", acsValues);

            // Only save a file when matching data exists.
            if (!rows.isEmpty()) {
                model.addAttribute("filePath", PlayerReportFile.save(name, rows).toString());
            }
            return "report/player-results";
        } catch (Exception exception) {
            // Show a friendly message rather than an error page.
            model.addAttribute("error", "Report could not be created. Check the database and C:\\cis2232 folder permissions.");
            return "report/player-input";
        }
    }
}