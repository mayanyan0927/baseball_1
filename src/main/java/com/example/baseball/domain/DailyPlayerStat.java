package com.example.baseball.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "daily_player_stats")
public class DailyPlayerStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "player_id", nullable = false)
    private Long playerId;

    @Column(name = "year_no", nullable = false)
    private Integer yearNo;

    @Column(name = "game_no", nullable = false)
    private Integer gameNo;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "bats", nullable = false)
    private Integer bats;

    @Column(name = "hit", nullable = false)
    private Integer hit;

    @Column(name = "double_hit", nullable = false)
    private Integer doubleHit;

    @Column(name = "triple_hit", nullable = false)
    private Integer tripleHit;

    @Column(name = "home_run", nullable = false)
    private Integer homeRun;

    @Column(name = "rbi", nullable = false)
    private Integer rbi;

    @Column(name = "four_ball", nullable = false)
    private Integer fourBall;

    @Column(name = "opponent", nullable = false)
    private String opponent;

    public Long getId() { return id; }

    public Long getPlayerId() { return playerId; }
    public void setPlayerId(Long playerId) { this.playerId = playerId; }

    public Integer getYearNo() { return yearNo; }
    public void setYearNo(Integer yearNo) { this.yearNo = yearNo; }

    public Integer getGameNo() { return gameNo; }
    public void setGameNo(Integer gameNo) { this.gameNo = gameNo; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Integer getBats() { return bats; }
    public void setBats(Integer bats) { this.bats = bats; }

    public Integer getHit() { return hit; }
    public void setHit(Integer hit) { this.hit = hit; }

    public Integer getDoubleHit() { return doubleHit; }
    public void setDoubleHit(Integer doubleHit) { this.doubleHit = doubleHit; }

    public Integer getTripleHit() { return tripleHit; }
    public void setTripleHit(Integer tripleHit) { this.tripleHit = tripleHit; }

    public Integer getHomeRun() { return homeRun; }
    public void setHomeRun(Integer homeRun) { this.homeRun = homeRun; }

    public Integer getRbi() { return rbi; }
    public void setRbi(Integer rbi) { this.rbi = rbi; }

    public Integer getFourBall() { return fourBall; }
    public void setFourBall(Integer fourBall) { this.fourBall = fourBall; }

    public String getOpponent() { return opponent; }
    public void setOpponent(String opponent) { this.opponent = opponent; }
}