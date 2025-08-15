package com.ff.ff_backend.repo;

import com.ff.ff_backend.model.Match;
import com.ff.ff_backend.model.MatchTeamStat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchTeamStatRepository extends JpaRepository<MatchTeamStat, Long> {
    List<MatchTeamStat> findByMatch(Match match);
    void deleteByMatch(Match match);
}

