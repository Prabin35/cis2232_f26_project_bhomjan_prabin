package ca.hccis.valorant.controllers;

import ca.hccis.valorant.bo.ValorantMatchBO;
import ca.hccis.valorant.bo.ValorantMatchValidationBO;
import ca.hccis.valorant.entity.ValorantMatchDto;
import ca.hccis.valorant.jpa.entity.ValorantMatch;
import ca.hccis.valorant.repositories.ValorantMatchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Main business controller for the Valorant Performance Tracker. Handles the
 * CRUD functionality (list, add, edit, delete), searching, and the list edit
 * page for Valorant matches. Spring Data JPA is used through the
 * ValorantMatchRepository, and both Spring validation and business rule
 * validation are applied when a match is added or edited.
 *
 * Structure based on the course sample project (BJM) and adapted for the
 * Valorant Performance Tracker.
 *
 * @author Prabin Bhomjan
 * @since 20260928
 */
@Controller
@RequestMapping("/valorantmatch")
public class ValorantMatchController {

    private static final Logger logger = LoggerFactory.getLogger(ValorantMatchController.class);

    private final ValorantMatchRepository _vmr;

    /**
     * Constructor. Spring passes in the repository used to access the
     * valorant_match table.
     *
     * @param vmr the Valorant match repository
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @Autowired
    public ValorantMatchController(ValorantMatchRepository vmr) {
        _vmr = vmr;
    }

    /**
     * Show the list page with all of the matches.
     *
     * @param model the model used to pass data to the view
     * @return the list view
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("")
    public String home(Model model) {
        Iterable<ValorantMatch> matches = _vmr.findAll();
        model.addAttribute("matches", matches);
        model.addAttribute("match", new ValorantMatch());
        return "valorantmatch/list";
    }

    /**
     * Delete the match with the id passed in, then show the list page with a
     * message saying whether the delete worked.
     *
     * @param model the model used to pass data to the view
     * @param id    id of the match to delete
     * @return the list view
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/delete/{id}")
    public String delete(Model model, @PathVariable int id) {
        try {
            _vmr.deleteById(id);
            model.addAttribute("messageSuccess", "Match deleted");
        } catch (Exception e) {
            model.addAttribute("messageError", "Exception deleting match");
        }
        Iterable<ValorantMatch> matches = _vmr.findAll();
        model.addAttribute("matches", matches);
        model.addAttribute("match", new ValorantMatch());
        return "valorantmatch/list";
    }

    /**
     * Show the add page with an empty match so a new match can be entered.
     *
     * @param model the model used to pass data to the view
     * @return the add view
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/add")
    public String add(Model model) {
        ValorantMatch valorantMatch = new ValorantMatch();
        model.addAttribute("valorantMatch", valorantMatch);
        return "valorantmatch/add";
    }

    /**
     * Load the match with the id passed in and show it on the add page so it
     * can be changed. If the match is not found, the list page is shown with
     * an error message.
     *
     * @param id    id of the match to edit
     * @param model the model used to pass data to the view
     * @return the add view with the match, or the list view if not found
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {

        Optional<ValorantMatch> valorantMatch = _vmr.findById(id);
        if (valorantMatch.isPresent()) {
            model.addAttribute("valorantMatch", valorantMatch.get());
            return "valorantmatch/add";
        }

        model.addAttribute("messageError", "Could not load the match");
        Iterable<ValorantMatch> matches = _vmr.findAll();
        model.addAttribute("matches", matches);
        model.addAttribute("match", new ValorantMatch());
        return "valorantmatch/list";
    }

    /**
     * Process the add and edit form. The match is checked with Spring
     * validation (annotations on the entity) and the business rules
     * (KAST rounds and deaths can not be more than rounds played). If there
     * are errors, the add page is shown again with the messages. Otherwise
     * the match is saved and the list page shows the calculated KDA, ACS
     * and KAST % for the saved match.
     *
     * @param model         the model used to pass data to the view
     * @param valorantMatch the match being added or modified
     * @param bindingResult the result of the Spring validation
     * @return the add view with errors, or the list view with the details of
     * the saved match
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/submit")
    public String submit(Model model, @Valid @ModelAttribute("valorantMatch") ValorantMatch valorantMatch, BindingResult bindingResult) {
        boolean valid = true;

        //Business validation (rules that compare fields with each other).
        ArrayList<String> validationErrors = ValorantMatchValidationBO.validateMatch(valorantMatch);
        if (validationErrors.size() > 0) {
            valid = false;
        }

        //If either validation failed, show the add page again with the errors.
        if (!valid || bindingResult.hasErrors()) {
            System.out.println("--------------------------------------------");
            System.out.println("Validation error");
            for (ObjectError error : bindingResult.getAllErrors()) {
                System.out.println(error.getObjectName() + "-" + error.toString() + "-" + error.getDefaultMessage());
            }
            System.out.println("--------------------------------------------");
            model.addAttribute("valorantMatch", valorantMatch);
            model.addAttribute("businessValidationErrorsKastRounds", validationErrors);
            return "valorantmatch/add";
        }

        _vmr.save(valorantMatch);

        //Calculate the statistics for the saved match and show them to the user.
        String details = String.format("Match saved for %s (%s on %s) - KDA: %.2f, ACS: %.2f, KAST: %.2f%%",
                valorantMatch.getPlayerName(),
                valorantMatch.getAgent(),
                valorantMatch.getMapName(),
                ValorantMatchBO.calculateKdaRatio(valorantMatch),
                ValorantMatchBO.calculateAcs(valorantMatch),
                ValorantMatchBO.calculateKastPercentage(valorantMatch));
        model.addAttribute("messageSuccess", details);

        Iterable<ValorantMatch> matches = _vmr.findAll();
        model.addAttribute("matches", matches);
        model.addAttribute("match", new ValorantMatch());
        return "valorantmatch/list";
    }

    /**
     * Search for the matches whose player name contains the text entered on
     * the list page, using the repository method findByPlayerNameContaining.
     *
     * @param model         the model used to pass data to the view
     * @param valorantMatch holds the player name entered in the search box
     * @return the list view with the matching matches
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/search")
    public String search(Model model, @ModelAttribute("match") ValorantMatch valorantMatch) {

        //Use the repository method to find any entities which contain the
        //name entered on the list page.
        List<ValorantMatch> matches = _vmr.findByPlayerNameContaining(valorantMatch.getPlayerName());

        model.addAttribute("matches", matches);
        logger.debug("searched for name:" + valorantMatch.getPlayerName());
        return "valorantmatch/list";
    }

    /**
     * Show the list edit page, where all of the matches can be changed on one
     * page.
     *
     * @param model the model used to pass data to the view
     * @return the list edit view
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/list/edit")
    public String showCreateForm(Model model) {
        ValorantMatchDto valorantMatchForm = new ValorantMatchDto();

        //Copy the matches into a list so they can be bound to the form.
        Iterable<ValorantMatch> matches = _vmr.findAll();
        ArrayList<ValorantMatch> tempList = new ArrayList<>();
        for (ValorantMatch current : matches) {
            tempList.add(current);
        }
        valorantMatchForm.setMatches(tempList);
        model.addAttribute("form", valorantMatchForm);
        return "valorantmatch/listedit";
    }

    /**
     * Save all of the matches changed on the list edit page, then show the
     * list edit page again with the saved values.
     *
     * @param form  the form holding all of the matches
     * @param model the model used to pass data to the view
     * @return the list edit view
     * @author Prabin Bhomjan
     * @since 20260928
     */
    @RequestMapping("/list/edit/submit")
    public String listEditSubmit(@ModelAttribute ValorantMatchDto form, Model model) {

        _vmr.saveAll(form.getMatches());

        ValorantMatchDto valorantMatchForm = new ValorantMatchDto();

        //Reload the matches from the database to show the saved values.
        Iterable<ValorantMatch> matches = _vmr.findAll();
        ArrayList<ValorantMatch> tempList = new ArrayList<>();
        for (ValorantMatch current : matches) {
            tempList.add(current);
        }
        valorantMatchForm.setMatches(tempList);
        model.addAttribute("form", valorantMatchForm);
        return "valorantmatch/listedit";
    }
}