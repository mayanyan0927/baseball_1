package com.example.baseball.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baseball.domain.DailyPlayerStat;

public interface DailyPlayerStatRepository
        extends JpaRepository<DailyPlayerStat, Long> {

    List<DailyPlayerStat> findByYearNo(Integer yearNo);

    List<DailyPlayerStat> findByPlayerId(Long playerId);

    List<DailyPlayerStat> findByPlayerIdAndYearNo(
            Long playerId,
            Integer yearNo);

    void deleteByPlayerId(Long playerId);
}