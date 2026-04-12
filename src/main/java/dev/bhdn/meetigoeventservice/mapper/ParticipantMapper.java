package dev.bhdn.meetigoeventservice.mapper;

import dev.bhdn.meetigoeventservice.config.MapperConfig;
import dev.bhdn.meetigoeventservice.dto.participant.ParticipantDto;
import dev.bhdn.meetigoeventservice.dto.participant.ParticipantResponseDto;
import dev.bhdn.meetigoeventservice.model.Participant;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface ParticipantMapper {
    Participant toModel(ParticipantDto participantDto);

    ParticipantResponseDto toDto(Participant participant);
}
