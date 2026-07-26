package com.example.baseball.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baseball.domain.TeamStanding;

public interface TeamStandingRepository
        extends JpaRepository<TeamStanding, Long> {

    List<TeamStanding> findByYearNo(Integer yearNo);

    Optional<TeamStanding> findByYearNoAndTeamName(
            Integer yearNo,
            String teamName);

    List<TeamStanding>
            findByYearNoOrderByWinDescLoseAsc(Integer yearNo);
}