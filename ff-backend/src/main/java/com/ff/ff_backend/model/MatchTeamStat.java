package com.ff.ff_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "match_team_stats")
public class MatchTeamStat {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "match_id")
    private Match match;

    @Column(nullable = false)
    private String teamLabel; // "teamA" or "teamB"

    private Integer goals;
    private String possession; // "50%"
    private Integer passes;
    private Integer shots;
    private Integer shotsOnTarget;
    private Integer corners;

    // getters/setters
    public Long getId() { return id; }
    public Match getMatch() { return match; }
    public void setMatch(Match match) { this.match = match; }
    public String getTeamLabel() { return teamLabel; }
    public void setTeamLabel(String teamLabel) { this.teamLabel = teamLabel; }
    public Integer getGoals() { return goals; }
    public void setGoals(Integer goals) { this.goals = goals; }
    public String getPossession() { return possession; }
    public void setPossession(String possession) { this.possession = possession; }
    public Integer getPasses() { return passes; }
    public void setPasses(Integer passes) { this.passes = passes; }
    public Integer getShots() { return shots; }
    public void setShots(Integer shots) { this.shots = shots; }
    public Integer getShotsOnTarget() { return shotsOnTarget; }
    public void setShotsOnTarget(Integer shotsOnTarget) { this.shotsOnTarget = shotsOnTarget; }
    public Integer getCorners() { return corners; }
    public void setCorners(Integer corners) { this.corners = corners; }
}
