package com.example.teamservice.controller;

import com.example.teamservice.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    private TeamRepository teamRepository;

    @GetMapping("/validate-user")
    public boolean validateUserInTeam(
            @RequestParam Long userId,
            @RequestParam Long teamId) {
        return teamRepository.isUserMemberOfTeam(userId, teamId);
    }
}