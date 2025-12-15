package com.collegeMangementSystem.collegeMangementSystem.Repository;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Long> {
}
