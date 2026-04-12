package dev.bhdn.meetigoeventservice.repository;

import dev.bhdn.meetigoeventservice.model.Participant;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    Optional<Participant> findById(Long id);
}
