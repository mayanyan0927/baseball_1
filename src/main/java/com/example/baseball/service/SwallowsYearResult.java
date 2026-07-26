package com.example.baseball.service;

public class SwallowsYearResult {

    private int yearNo;
    private int rank;
    private int win;
    private int lose;
    private int draw;
    private int run;
    private int allowedRun;
    private double winningPercentage;

    public int getYearNo() {
        return yearNo;
    }

    public void setYearNo(int yearNo) {
        this.yearNo = yearNo;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getWin() {
        return win;
    }

    public void setWin(int win) {
        this.win = win;
    }

    public int getLose() {
        return lose;
    }

    public void setLose(int lose) {
        this.lose = lose;
    }

    public int getDraw() {
        return draw;
    }

    public void setDraw(int draw) {
        this.draw = draw;
    }

    public int getRun() {
        return run;
    }

    public void setRun(int run) {
        this.run = run;
    }

    public int getAllowedRun() {
        return allowedRun;
    }

    public void setAllowedRun(int allowedRun) {
        this.allowedRun = allowedRun;
    }

    public double getWinningPercentage() {
        return winningPercentage;
    }

    public void setWinningPercentage(
            double winningPercentage) {

        this.winningPercentage =
                winningPercentage;
    }
}