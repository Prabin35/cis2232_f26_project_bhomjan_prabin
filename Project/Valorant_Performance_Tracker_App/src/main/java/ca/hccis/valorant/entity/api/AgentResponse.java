package ca.hccis.valorant.entity.api;

import java.util.ArrayList;

/**
 * Top level of the json from https://valorant-api.com/v1/agents
 * { "status": 200, "data": [ {agent}, {agent}, ... ] }
 *
 * @author Prabin Bhomjan
 * @since 20261206
 */
public class AgentResponse {

    private int status;
    private ArrayList<Agent> data;

    public int getStatus() {
        return status;
    }

    public ArrayList<Agent> getData() {
        return data;
    }
}