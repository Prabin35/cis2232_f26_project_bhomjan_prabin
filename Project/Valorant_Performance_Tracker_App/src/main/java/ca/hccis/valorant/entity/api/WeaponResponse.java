package ca.hccis.valorant.entity.api;

import java.util.ArrayList;

/**
 * Top level of the json from https://valorant-api.com/v1/weapons
 * { "status": 200, "data": [ {weapon}, {weapon}, ... ] }
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class WeaponResponse {

    private int status;
    private ArrayList<Weapon> data;

    public int getStatus() {
        return status;
    }

    public ArrayList<Weapon> getData() {
        return data;
    }
}