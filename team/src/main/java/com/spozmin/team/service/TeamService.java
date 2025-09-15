package com.spozmin.team.service;

import com.spozmin.team.entity.Team;

import java.util.List;
import java.util.UUID;

public interface TeamService {
    Team createTeam(Team team);
    Team updateTeam(UUID id, Team team);
    void deleteTeam(UUID id);
    Team getTeamById(UUID id);
    List<Team> getAllTeams();
    Team getTeamByName(String name);
}
