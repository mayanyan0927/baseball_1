package com.example.baseball.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baseball.domain.Player;

public interface PlayerRepository extends JpaRepository<Player, Long>{

}