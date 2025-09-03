package com.example.teamservice.repository;

import com.example.teamservice.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TeamRepository extends JpaRepository<Team, Long> {
    @Query("SELECT COUNT(m) > 0 FROM Member m WHERE m.userId = :userId AND m.team.teamId = :teamId")
    boolean isUserMemberOfTeam(@Param("userId") Long userId, @Param("teamId") Long teamId);
}