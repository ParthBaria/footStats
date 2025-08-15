package com.ff.ff_backend.controller;

import com.ff.ff_backend.dto.MatchStatsDTO;
import com.ff.ff_backend.dto.StatsDTO;
import com.ff.ff_backend.dto.TeamDTO;
import com.ff.ff_backend.model.Match;
import com.ff.ff_backend.model.MatchTeamStat;
import com.ff.ff_backend.repo.MatchRepository;
import com.ff.ff_backend.repo.MatchTeamStatRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
public class MatchStatsController {

    private final MatchRepository matchRepo;
    private final MatchTeamStatRepository statRepo;
    private final DateTimeFormatter IN_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private final DateTimeFormatter OUT_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public MatchStatsController(MatchRepository matchRepo, MatchTeamStatRepository statRepo) {
        this.matchRepo = matchRepo;
        this.statRepo = statRepo;
    }

    // Save JSON -> DB
    @PostMapping("/saveMatchStats")
    public MatchStatsDTO save(@RequestBody MatchStatsDTO dto) {
        if (dto == null || dto.matchId == null || dto.date == null || dto.stats == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid payload");
        }

        // upsert match
        Match match = matchRepo.findByMatchCode(dto.matchId).orElseGet(Match::new);
        match.setMatchCode(dto.matchId);
        match.setMatchDate(LocalDate.parse(dto.date, IN_FMT));
        match = matchRepo.save(match);

        // replace existing stats for this match
        statRepo.deleteByMatch(match);
        saveTeam("teamA", dto.stats.teamA, match);
        saveTeam("teamB", dto.stats.teamB, match);

        // return what we saved
        return dto;
    }

    private void saveTeam(String label, TeamDTO t, Match match) {
        if (t == null) return;
        MatchTeamStat s = new MatchTeamStat();
        s.setMatch(match);
        s.setTeamLabel(label);
        s.setGoals(parseInt(t.goals));
        s.setPossession(t.possession);
        s.setPasses(parseInt(t.passes));
        s.setShots(parseInt(t.shots));
        s.setShotsOnTarget(parseInt(t.shotsOnTarget));
        s.setCorners(parseInt(t.corners));
        statRepo.save(s);
    }

    private Integer parseInt(String s) {
        if (s == null || s.isBlank()) return null;
        try { return Integer.parseInt(s); } catch (Exception e) { return null; }
    }

    // GET -> JSON exactly like required sample
    @GetMapping("/getMatchStats")
    public MatchStatsDTO get(@RequestParam String matchId) {
        Match match = matchRepo.findByMatchCode(matchId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Match not found"));

        List<MatchTeamStat> stats = statRepo.findByMatch(match);
        Map<String, MatchTeamStat> byLabel = new HashMap<>();
        for (MatchTeamStat s : stats) byLabel.put(s.getTeamLabel(), s);

        MatchStatsDTO dto = new MatchStatsDTO();
        dto.matchId = match.getMatchCode();
        dto.date = match.getMatchDate().format(OUT_FMT);
        dto.stats = new StatsDTO();
        dto.stats.teamA = toTeamDTO(byLabel.get("teamA"));
        dto.stats.teamB = toTeamDTO(byLabel.get("teamB"));
        return dto;
    }

    private TeamDTO toTeamDTO(MatchTeamStat s) {
        TeamDTO t = new TeamDTO();
        if (s == null) return t;
        t.goals = toStr(s.getGoals());
        t.possession = s.getPossession();
        t.passes = toStr(s.getPasses());
        t.shots = toStr(s.getShots());
        t.shotsOnTarget = toStr(s.getShotsOnTarget());
        t.corners = toStr(s.getCorners());
        return t;
    }
    private String toStr(Integer i) { return i == null ? null : String.valueOf(i); }
}
