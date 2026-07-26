package com.example.baseball.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "team_standings")
public class TeamStanding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer yearNo;

    @Column(nullable = false)
    private String teamName;

    @Column(nullable = false)
    private Integer win;

    @Column(nullable = false)
    private Integer lose;

    @Column(nullable = false)
    private Integer draw;

    @Column(nullable = false)
    private Integer run;

    @Column(nullable = false)
    private Integer allowedRun;

    public Long getId() {
        return id;
    }

    public Integer getYearNo() {
        return yearNo;
    }

    public void setYearNo(Integer yearNo) {
        this.yearNo = yearNo;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Integer getWin() {
        return win;
    }

    public void setWin(Integer win) {
        this.win = win;
    }

    public Integer getLose() {
        return lose;
    }

    public void setLose(Integer lose) {
        this.lose = lose;
    }

    public Integer getDraw() {
        return draw;
    }

    public void setDraw(Integer draw) {
        this.draw = draw;
    }

    public Integer getRun() {
        return run;
    }

    public void setRun(Integer run) {
        this.run = run;
    }

    public Integer getAllowedRun() {
        return allowedRun;
    }

    public void setAllowedRun(Integer allowedRun) {
        this.allowedRun = allowedRun;
    }
}