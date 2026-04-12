package dev.bhdn.meetigoeventservice.service.impl;

import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateDto;
import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateResponseDto;
import dev.bhdn.meetigoeventservice.exception.CoordinateNotFoundException;
import dev.bhdn.meetigoeventservice.mapper.CoordinateMapper;
import dev.bhdn.meetigoeventservice.model.Coordinate;
import dev.bhdn.meetigoeventservice.repository.CoordinateRepository;
import dev.bhdn.meetigoeventservice.service.CoordinateService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CoordinateServiceImpl implements CoordinateService {
    private final CoordinateRepository coordinateRepository;
    private final CoordinateMapper coordinateMapper;

    @Override
    public Coordinate createCoordinate(CoordinateDto coordinateDto) {
        Coordinate coordinate = coordinateMapper.toModel(coordinateDto);
        return coordinateRepository.save(coordinate);
    }

    @Override
    public Coordinate getByLatitudeAndLongitude(double latitude, double longitude)
            throws CoordinateNotFoundException {
        return coordinateRepository.findByLatitudeAndLongitude(latitude, longitude)
                .orElseThrow(CoordinateNotFoundException::new);
    }

    @Override
    public CoordinateResponseDto updateCoordinate(Long id, CoordinateDto coordinateDto) {
        Coordinate oldCoordinate = coordinateRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        Coordinate newCoordinate = coordinateMapper.toModel(coordinateDto);
        newCoordinate.setId(oldCoordinate.getId());
        return coordinateMapper.toDto(coordinateRepository.save(newCoordinate));
    }

    @Override
    public void deleteCoordinate(Long id) {
        Coordinate coordinate = coordinateRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        coordinateRepository.delete(coordinate);
    }
}
