package ca.hccis.valorant.graphql;

import ca.hccis.valorant.jpa.entity.ValorantMatch;

public class ValorantMatchInput {
    public String playerName;
    public String agent;
    public String mapName;
    public Integer kills;
    public Integer deaths;
    public Integer assists;
    public Integer damage;
    public Integer rounds;
    public Integer kastRounds;

    public ValorantMatch toEntity() {
        ValorantMatch e = new ValorantMatch();
        e.setPlayerName(this.playerName);
        e.setAgent(this.agent);
        e.setMapName(this.mapName);
        e.setKills(this.kills);
        e.setDeaths(this.deaths);
        e.setAssists(this.assists);
        e.setDamage(this.damage);
        e.setRounds(this.rounds);
        e.setKastRounds(this.kastRounds);
        return e;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public Integer getKastRounds() {
        return kastRounds;
    }

    public void setKastRounds(Integer kastRounds) {
        this.kastRounds = kastRounds;
    }

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public String getMapName() {
        return mapName;
    }

    public void setMapName(String mapName) {
        this.mapName = mapName;
    }

    public Integer getKills() {
        return kills;
    }

    public void setKills(Integer kills) {
        this.kills = kills;
    }

    public Integer getDeaths() {
        return deaths;
    }

    public void setDeaths(Integer deaths) {
        this.deaths = deaths;
    }

    public Integer getAssists() {
        return assists;
    }

    public void setAssists(Integer assists) {
        this.assists = assists;
    }

    public Integer getDamage() {
        return damage;
    }

    public void setDamage(Integer damage) {
        this.damage = damage;
    }

    public Integer getRounds() {
        return rounds;
    }

    public void setRounds(Integer rounds) {
        this.rounds = rounds;
    }
}
