package com.example.baseball.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "game_state")
public class GameState {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "current_year", nullable = false)
    private Integer currentYear;

    @Column(name = "current_game", nullable = false)
    private Integer currentGame;

    @Column(name = "finished", nullable = false)
    private Boolean finished;

    @Column(name = "opponent")
    private String opponent;

    @Column(name = "player_id", nullable = false)
    private Long playerId;

    public Long getId() {
        return id;
    }

    public Integer getCurrentYear() {
        return currentYear;
    }

    public void setCurrentYear(Integer currentYear) {
        this.currentYear = currentYear;
    }

    public Integer getCurrentGame() {
        return currentGame;
    }

    public void setCurrentGame(Integer currentGame) {
        this.currentGame = currentGame;
    }

    public Boolean getFinished() {
        return finished;
    }

    public void setFinished(Boolean finished) {
        this.finished = finished;
    }

    public String getOpponent() {
        return opponent;
    }

    public void setOpponent(String opponent) {
        this.opponent = opponent;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }
}