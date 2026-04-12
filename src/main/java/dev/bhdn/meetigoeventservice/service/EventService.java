package dev.bhdn.meetigoeventservice.service;

import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateDto;
import dev.bhdn.meetigoeventservice.dto.event.EventDto;
import dev.bhdn.meetigoeventservice.dto.event.EventResponseDto;
import dev.bhdn.meetigoeventservice.dto.participant.ParticipantDto;
import java.util.List;

public interface EventService {
    EventResponseDto createEvent(EventDto eventDto);

    List<EventResponseDto> getEvents();

    EventResponseDto getEventById(Long id);

    EventResponseDto updateEvent(Long id, EventDto eventDto);

    void deleteEvent(Long id);

    EventResponseDto addParticipant(Long eventId, ParticipantDto participantDto);

    EventResponseDto addLocation(Long eventId, CoordinateDto coordinateDto);
}
