package dev.bhdn.meetigoeventservice.service.impl;

import dev.bhdn.meetigoeventservice.dto.coordinate.CoordinateDto;
import dev.bhdn.meetigoeventservice.dto.event.EventDto;
import dev.bhdn.meetigoeventservice.dto.event.EventResponseDto;
import dev.bhdn.meetigoeventservice.dto.participant.ParticipantDto;
import dev.bhdn.meetigoeventservice.exception.CoordinateNotFoundException;
import dev.bhdn.meetigoeventservice.exception.ParticipantNotFoundException;
import dev.bhdn.meetigoeventservice.mapper.EventMapper;
import dev.bhdn.meetigoeventservice.model.Coordinate;
import dev.bhdn.meetigoeventservice.model.Event;
import dev.bhdn.meetigoeventservice.model.Participant;
import dev.bhdn.meetigoeventservice.repository.EventRepository;
import dev.bhdn.meetigoeventservice.service.CoordinateService;
import dev.bhdn.meetigoeventservice.service.EventService;
import dev.bhdn.meetigoeventservice.service.ParticipantService;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final ParticipantService participantService;
    private final CoordinateService coordinateService;

    @Override
    public EventResponseDto createEvent(EventDto eventDto) {
        Event event = eventMapper.toModel(eventDto);
        return eventMapper.toDto(event);
    }

    @Override
    public List<EventResponseDto> getEvents() {
        return eventRepository.findAll().stream()
                .map(eventMapper::toDto)
                .toList();
    }

    @Override
    public EventResponseDto getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        return eventMapper.toDto(event);
    }

    @Override
    public EventResponseDto updateEvent(Long id, EventDto eventDto) {
        Event oldEvent = eventRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        Event newEvent = eventMapper.toModel(eventDto);
        return eventMapper.toDto(
                eventRepository.save(updateFields(oldEvent, newEvent))
        );
    }

    @Override
    public void deleteEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        eventRepository.delete(event);
    }

    @Override
    public EventResponseDto addParticipant(Long eventId, ParticipantDto participantDto) {
        Participant participant;
        try {
            participant = participantService
                    .getById(participantDto.getUserId());
        } catch (ParticipantNotFoundException e) {
            participant = participantService
                    .createParticipant(participantDto);
        }

        Event event = eventRepository.findById(eventId)
                .orElseThrow(EntityNotFoundException::new);
        event.getParticipantsIds().add(participant);

        return eventMapper.toDto(eventRepository.save(event));
    }

    @Override
    public EventResponseDto addLocation(Long eventId, CoordinateDto coordinateDto) {
        Coordinate coordinate;
        try {
            coordinate = coordinateService.getByLatitudeAndLongitude(
                    coordinateDto.getLatitude(),
                    coordinateDto.getLongitude()
            );
        } catch (CoordinateNotFoundException e) {
            coordinate = coordinateService.createCoordinate(coordinateDto);
        }

        Event event = eventRepository.findById(eventId)
                .orElseThrow(EntityNotFoundException::new);
        event.setLocation(coordinate);

        return eventMapper.toDto(eventRepository.save(event));
    }

    private Event updateFields(Event oldEvent, Event newEvent) {
        newEvent.setId(oldEvent.getId());
        newEvent.setLocation(oldEvent.getLocation());
        newEvent.setParticipantsIds(oldEvent.getParticipantsIds());
        newEvent.setStatus(oldEvent.getStatus());
        return newEvent;
    }
}
