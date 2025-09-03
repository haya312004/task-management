package com.example.taskservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TeamServiceClient {
    private final RestTemplate restTemplate;
    private final String teamServiceUrl = "http://localhost:8081/teams/validate-user";

    @Autowired
    public TeamServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean isUserValidInTeam(Long userId, Long teamId) {
        String url = teamServiceUrl + "?userId=" + userId + "&teamId=" + teamId;
        ResponseEntity<Boolean> response = restTemplate.getForEntity(url, Boolean.class);
        return Boolean.TRUE.equals(response.getBody());
    }
}