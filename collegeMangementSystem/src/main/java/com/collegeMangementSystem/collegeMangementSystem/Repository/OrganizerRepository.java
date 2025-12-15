package com.collegeMangementSystem.collegeMangementSystem.Repository;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Organizer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface OrganizerRepository extends JpaRepository<Organizer, Long> {
}
