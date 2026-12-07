package ca.hccis.valorant.entity.api;

/**
 * Where the weapon sits in the in-game buy menu.
 * Nested in shopData: "gridPosition": { "row": 2, "column": 3 }
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class GridPosition {

    private int row;
    private int column;

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}