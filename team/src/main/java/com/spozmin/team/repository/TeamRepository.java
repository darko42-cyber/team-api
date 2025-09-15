package com.spozmin.team.repository;



import com.spozmin.team.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeamRepository extends JpaRepository<Team, UUID> {


    // Case-insensitive search by name
    Optional<Team> findByNameIgnoreCase(String name);
}
