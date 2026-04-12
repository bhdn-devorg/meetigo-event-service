package dev.bhdn.meetigoeventservice.service;

import dev.bhdn.meetigoeventservice.dto.participant.ParticipantDto;
import dev.bhdn.meetigoeventservice.exception.ParticipantNotFoundException;
import dev.bhdn.meetigoeventservice.model.Participant;

public interface ParticipantService {
    Participant createParticipant(ParticipantDto participantDto);

    Participant getById(Long id) throws ParticipantNotFoundException;

    void deleteParticipant(Long id);
}
