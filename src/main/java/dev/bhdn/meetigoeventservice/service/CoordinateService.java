package dev.bhdn.meetigoeventservice.service;

import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateDto;
import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateResponseDto;
import dev.bhdn.meetigoeventservice.exception.CoordinateNotFoundException;
import dev.bhdn.meetigoeventservice.model.Coordinate;

public interface CoordinateService {
    Coordinate createCoordinate(CoordinateDto coordinateDto);

    Coordinate getByLatitudeAndLongitude(double latitude, double longitude)
            throws CoordinateNotFoundException;

    CoordinateResponseDto updateCoordinate(Long id, CoordinateDto coordinateDto);

    void deleteCoordinate(Long id);
}
