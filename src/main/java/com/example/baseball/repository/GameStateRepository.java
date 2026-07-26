package com.example.baseball.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baseball.domain.GameState;

public interface GameStateRepository
        extends JpaRepository<GameState, Long> {

    Optional<GameState>
            findTopByOrderByIdDesc();

    List<GameState>
            findByFinishedTrueOrderByIdDesc();
}