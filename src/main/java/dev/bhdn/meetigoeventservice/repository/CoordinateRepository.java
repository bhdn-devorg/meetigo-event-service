package dev.bhdn.meetigoeventservice.repository;

import dev.bhdn.meetigoeventservice.model.Coordinate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoordinateRepository extends JpaRepository<Coordinate, Long> {
    Optional<Coordinate> findByLatitudeAndLongitude(double latitude, double longitude);
}
