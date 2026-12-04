package info.hccis.model.jpa;

import info.hccis.student.util.CisUtility;

/**
 * Plain java version of the ValorantMatch entity used by the client. The field
 * names match the json names returned by the REST api so Gson can convert them.
 *
 * @author Prabin Bhomjan
 * @since 20261204
 */
public class ValorantMatch {

    private Integer matchId;
    private String playerName;
    private String agent;
    private String mapName;
    private Integer kills;
    private Integer deaths;
    private Integer assists;
    private Integer damage;
    private Integer rounds;
    private Integer kastRounds;

    public void getInformation() {
        playerName = CisUtility.getInputString("Enter player name: ");
        agent = CisUtility.getInputString("Enter agent: ");
        mapName = CisUtility.getInputString("Enter map: ");
        kills = CisUtility.getInputInt("Enter kills: ");
        deaths = CisUtility.getInputInt("Enter deaths: ");
        assists = CisUtility.getInputInt("Enter assists: ");
        damage = CisUtility.getInputInt("Enter damage dealt: ");
        rounds = CisUtility.getInputInt("Enter rounds played: ");
        kastRounds = CisUtility.getInputInt("Enter KAST rounds: ");
    }

    public Integer getMatchId() { return matchId; }
    public void setMatchId(Integer matchId) { this.matchId = matchId; }
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }
    public String getAgent() { return agent; }
    public void setAgent(String agent) { this.agent = agent; }
    public String getMapName() { return mapName; }
    public void setMapName(String mapName) { this.mapName = mapName; }
    public Integer getKills() { return kills; }
    public void setKills(Integer kills) { this.kills = kills; }
    public Integer getDeaths() { return deaths; }
    public void setDeaths(Integer deaths) { this.deaths = deaths; }
    public Integer getAssists() { return assists; }
    public void setAssists(Integer assists) { this.assists = assists; }
    public Integer getDamage() { return damage; }
    public void setDamage(Integer damage) { this.damage = damage; }
    public Integer getRounds() { return rounds; }
    public void setRounds(Integer rounds) { this.rounds = rounds; }
    public Integer getKastRounds() { return kastRounds; }
    public void setKastRounds(Integer kastRounds) { this.kastRounds = kastRounds; }

    public void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Match ID: " + matchId + " | Player: " + playerName + " | Agent: " + agent
                + " | Map: " + mapName + " | K/D/A: " + kills + "/" + deaths + "/" + assists
                + " | Damage: " + damage + " | Rounds: " + rounds + " | KAST Rounds: " + kastRounds;
    }
}