package com.example.baseball.service;

public class PastPlayerResult {

    private Long playerId;
    private String playerName;

    private int games;
    private int bats;
    private int hits;
    private int doubles;
    private int triples;
    private int homeRuns;
    private int rbi;
    private int walks;

    private double battingAverage;
    private double onBasePercentage;
    private double sluggingPercentage;

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getGames() {
        return games;
    }

    public void setGames(int games) {
        this.games = games;
    }

    public int getBats() {
        return bats;
    }

    public void setBats(int bats) {
        this.bats = bats;
    }

    public int getHits() {
        return hits;
    }

    public void setHits(int hits) {
        this.hits = hits;
    }

    public int getDoubles() {
        return doubles;
    }

    public void setDoubles(int doubles) {
        this.doubles = doubles;
    }

    public int getTriples() {
        return triples;
    }

    public void setTriples(int triples) {
        this.triples = triples;
    }

    public int getHomeRuns() {
        return homeRuns;
    }

    public void setHomeRuns(int homeRuns) {
        this.homeRuns = homeRuns;
    }

    public int getRbi() {
        return rbi;
    }

    public void setRbi(int rbi) {
        this.rbi = rbi;
    }

    public int getWalks() {
        return walks;
    }

    public void setWalks(int walks) {
        this.walks = walks;
    }

    public double getBattingAverage() {
        return battingAverage;
    }

    public void setBattingAverage(
            double battingAverage) {

        this.battingAverage = battingAverage;
    }

    public double getOnBasePercentage() {
        return onBasePercentage;
    }

    public void setOnBasePercentage(
            double onBasePercentage) {

        this.onBasePercentage = onBasePercentage;
    }

    public double getSluggingPercentage() {
        return sluggingPercentage;
    }

    public void setSluggingPercentage(
            double sluggingPercentage) {

        this.sluggingPercentage =
                sluggingPercentage;
    }
}