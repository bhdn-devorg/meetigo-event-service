package dev.bhdn.meetigoeventservice.mapper;

import dev.bhdn.meetigoeventservice.config.MapperConfig;
import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateDto;
import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateResponseDto;
import dev.bhdn.meetigoeventservice.model.Coordinate;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface CoordinateMapper {
    Coordinate toModel(CoordinateDto coordinateDto);

    CoordinateResponseDto toDto(Coordinate coordinate);
}
