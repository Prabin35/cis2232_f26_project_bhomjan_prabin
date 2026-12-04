package info.hccis.main;

import com.google.gson.Gson;
import info.hccis.model.jpa.ValorantMatch;
import info.hccis.student.util.CisUtility;
import info.hccis.student.util.UtilityRest;
import org.json.JSONArray;

import java.util.HashMap;

/**
 * Console client which calls the Valorant Performance Tracker REST api.
 * Based on the class example client (BJM). The web app must be running on 8080.
 *
 * @author Prabin Bhomjan
 * @since 20261204
 */
public class Controller {

    final public static String MENU = "\nMain Menu \nA) Add\nU) Update\nV) View\nD) Delete\nX) eXit";
    private static final String URL_STRING = "http://localhost:8080/api/ValorantMatchService/v1/matches";

    public static void main(String[] args) {
        boolean endProgram = false;
        do {
            System.out.println(MENU);
            String choice = CisUtility.getInputString("Enter choice:");
            ValorantMatch valorantMatch;
            switch (choice.toUpperCase()) {
                case "A":
                    valorantMatch = new ValorantMatch();
                    valorantMatch.getInformation();
                    ValorantMatch added = (ValorantMatch) UtilityRest.addUsingRest(URL_STRING, valorantMatch);
                    if (added != null) {
                        System.out.println("Added new match:" + added);
                    }
                    break;
                case "U":
                    valorantMatch = update();
                    if (valorantMatch != null) {
                        ValorantMatch updated = UtilityRest.updateUsingRest(
                                URL_STRING + "/" + valorantMatch.getMatchId(), valorantMatch);
                        if (updated != null) {
                            updated.display();
                        }
                    }
                    break;
                case "D":
                    int id = CisUtility.getInputInt("Enter id to delete");
                    UtilityRest.deleteUsingRest(URL_STRING, id);
                    break;
                case "V":
                    view(false);
                    break;
                case "X":
                    endProgram = true;
                    break;
                default:
                    System.out.println("INVALID OPTION");
            }
        } while (!endProgram);
    }

    public static ValorantMatch update() {
        System.out.println("Here are the matches");
        HashMap<Integer, ValorantMatch> map = view(true);
        int idToUpdate = CisUtility.getInputInt("Which id?");
        ValorantMatch valorantMatch = map.get(idToUpdate);
        if (valorantMatch == null) {
            System.out.println("No match found with id " + idToUpdate);
            return null;
        }
        valorantMatch.getInformation();
        return valorantMatch;
    }

    public static HashMap<Integer, ValorantMatch> view(boolean condensed) {
        String jsonReturned = UtilityRest.getJsonFromRest(URL_STRING);
        HashMap<Integer, ValorantMatch> matchesMap = new HashMap<>();
        if (jsonReturned != null && !jsonReturned.isEmpty()) {
            JSONArray jsonArray = new JSONArray(jsonReturned);
            System.out.println("Here are the rows");
            Gson gson = new Gson();
            for (int i = 0; i < jsonArray.length(); i++) {
                ValorantMatch current = gson.fromJson(jsonArray.getJSONObject(i).toString(), ValorantMatch.class);
                matchesMap.put(current.getMatchId(), current);
                if (condensed) {
                    System.out.println(current.getMatchId() + " " + current.getPlayerName()
                            + " (" + current.getAgent() + " on " + current.getMapName() + ")");
                } else {
                    System.out.println(current);
                }
            }
        }
        return matchesMap;
    }
}