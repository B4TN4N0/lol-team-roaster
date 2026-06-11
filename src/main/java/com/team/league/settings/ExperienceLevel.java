package com.team.league.settings;

public enum ExperienceLevel {
    IRON("HIERRO"), BRONZE("BRONCE"), SILVER("PLATA"), GOLD("ORO"),
    PLATINUM("PLATINO"), EMERALD("ESMERALDA"), DIAMOND("DIAMANTE"),
    MASTER("MASTER"), GRANDMASTER("GRANDMASTER"), CHALLENGER("CHALLENGER");

    private final String elo;

    ExperienceLevel(String elo){
        this.elo = elo;
    }

    @Override
    public String toString(){
        return this.elo;
    }
}
