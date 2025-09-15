package com.spozmin.team.impl;

import com.spozmin.team.entity.Team;
import com.spozmin.team.repository.TeamRepository;
import com.spozmin.team.service.TeamService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;

    public TeamServiceImpl(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public Team createTeam(Team team) {
        return teamRepository.save(team);
    }

    @Override
    public Team updateTeam(UUID id, Team team) {
        Team existing = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        existing.setName(team.getName());
        existing.setShortName(team.getShortName());
        existing.setSlogan(team.getSlogan());
        existing.setCountry(team.getCountry());
        existing.setPoints(team.getPoints());
        existing.setImageUrl(team.getImageUrl());

        return teamRepository.save(existing);
    }

    @Override
    public void deleteTeam(UUID id) {
        if (!teamRepository.existsById(id)) {
            throw new RuntimeException("Team not found");
        }
        teamRepository.deleteById(id);
    }

    @Override
    public Team getTeamById(UUID id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));
    }

    @Override
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }




    public Team getTeamByName( String name){


        return teamRepository.findByNameIgnoreCase(name).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }




}
