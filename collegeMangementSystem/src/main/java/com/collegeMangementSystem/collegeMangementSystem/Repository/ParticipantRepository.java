package com.collegeMangementSystem.collegeMangementSystem.Repository;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant,Long> {
}
