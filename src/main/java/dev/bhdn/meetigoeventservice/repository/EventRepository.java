package dev.bhdn.meetigoeventservice.repository;

import dev.bhdn.meetigoeventservice.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}
