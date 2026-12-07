package ca.hccis.valorant.entity.api;

/**
 * One row of the shots-to-kill table calculated from a weapon's damage
 * ranges (used on the weapon details page).
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class ShotsToKillRow {

    private final String range;
    private final int head;
    private final int body;
    private final int legs;

    public ShotsToKillRow(String range, int head, int body, int legs) {
        this.range = range;
        this.head = head;
        this.body = body;
        this.legs = legs;
    }

    public String getRange() {
        return range;
    }

    public int getHead() {
        return head;
    }

    public int getBody() {
        return body;
    }

    public int getLegs() {
        return legs;
    }
}