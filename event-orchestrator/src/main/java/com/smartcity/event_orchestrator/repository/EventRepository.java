package com.smartcity.event_orchestrator.repository;

import com.smartcity.event_orchestrator.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}
