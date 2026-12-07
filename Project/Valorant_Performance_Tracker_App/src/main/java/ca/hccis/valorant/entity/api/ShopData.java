package ca.hccis.valorant.entity.api;

/**
 * Buy menu information for a weapon. Nested in weapon: "shopData": { ... }
 * (null for the melee knife)
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class ShopData {

    private int cost;
    private String category;
    private String categoryText;
    private GridPosition gridPosition;
    private boolean canBeTrashed;

    public int getCost() {
        return cost;
    }

    public String getCategory() {
        return category;
    }

    public String getCategoryText() {
        return categoryText;
    }

    public GridPosition getGridPosition() {
        return gridPosition;
    }

    public boolean isCanBeTrashed() {
        return canBeTrashed;
    }
}