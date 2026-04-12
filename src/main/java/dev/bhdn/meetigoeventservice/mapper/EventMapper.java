package dev.bhdn.meetigoeventservice.mapper;

import dev.bhdn.meetigoeventservice.config.MapperConfig;
import dev.bhdn.meetigoeventservice.dto.event.EventDto;
import dev.bhdn.meetigoeventservice.dto.event.EventResponseDto;
import dev.bhdn.meetigoeventservice.model.Event;
import dev.bhdn.meetigoeventservice.model.Participant;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(config = MapperConfig.class)
public interface EventMapper {
    Event toModel(EventDto eventDto);

    @Mapping(
            target = "participantsIds",
            source = "event.participantsIds",
            qualifiedByName = "mapParticipantsToIds"
    )
    EventResponseDto toDto(Event event);

    @Named("mapParticipantsToIds")
    default Set<Long> mapParticipantsToIds(Set<Participant> participants) {
        return participants.stream()
                .map(Participant::getUserId)
                .collect(Collectors.toSet());
    }
}
