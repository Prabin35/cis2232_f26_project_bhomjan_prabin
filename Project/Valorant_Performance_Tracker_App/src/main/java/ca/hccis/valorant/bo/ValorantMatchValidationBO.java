package ca.hccis.valorant.bo;

import ca.hccis.valorant.jpa.entity.ValorantMatch;

import java.util.ArrayList;

/**
 * Business rule validation for a Valorant match. These rules compare fields
 * with each other, which Spring validation annotations can not do.
 *
 * @author Prabin Bhomjan
 * @since 20261016
 */
public class ValorantMatchValidationBO {

    /**
     * Run all of the business rules for a match.
     *
     * @param match the match being added or modified
     * @return list of validation errors (empty if valid)
     * @author Prabin Bhomjan
     * @since 20261210
     */
    public static ArrayList<String> validateMatch(ValorantMatch match) {
        ArrayList<String> errors = new ArrayList<>();
        errors.addAll(validateKastRounds(match));
        errors.addAll(validateDeaths(match));
        return errors;
    }

    /**
     * KAST rounds are a subset of the rounds played, so they can not be
     * greater than the rounds played.
     *
     * @param match the match being added or modified
     * @return list of validation errors (empty if valid)
     * @author Prabin Bhomjan
     * @since 20261016
     */
    public static ArrayList<String> validateKastRounds(ValorantMatch match) {

        ArrayList<String> errors = new ArrayList<>();

        if (match.getKastRounds() != null && match.getRounds() != null
                && match.getKastRounds() > match.getRounds()) {
            errors.add("KAST rounds can not be greater than rounds played");
        }

        return errors;
    }

    /**
     * A player can only die once per round, so deaths can not be greater
     * than the rounds played.
     *
     * @param match the match being added or modified
     * @return list of validation errors (empty if valid)
     * @author Prabin Bhomjan
     * @since 20261210
     */
    public static ArrayList<String> validateDeaths(ValorantMatch match) {

        ArrayList<String> errors = new ArrayList<>();

        if (match.getDeaths() != null && match.getRounds() != null
                && match.getDeaths() > match.getRounds()) {
            errors.add("Deaths can not be greater than rounds played (a player can only die once per round)");
        }

        return errors;
    }
}