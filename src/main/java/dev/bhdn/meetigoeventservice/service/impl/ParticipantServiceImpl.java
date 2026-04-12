package dev.bhdn.meetigoeventservice.service.impl;

import dev.bhdn.meetigoeventservice.dto.participant.ParticipantDto;
import dev.bhdn.meetigoeventservice.exception.ParticipantNotFoundException;
import dev.bhdn.meetigoeventservice.mapper.ParticipantMapper;
import dev.bhdn.meetigoeventservice.model.Participant;
import dev.bhdn.meetigoeventservice.repository.ParticipantRepository;
import dev.bhdn.meetigoeventservice.service.ParticipantService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParticipantServiceImpl implements ParticipantService {
    private final ParticipantRepository participantRepository;
    private final ParticipantMapper participantMapper;

    @Override
    public Participant createParticipant(ParticipantDto participantDto) {
        Participant participant = participantMapper.toModel(participantDto);
        return participantRepository.save(participant);
    }

    @Override
    public Participant getById(Long id) throws ParticipantNotFoundException {
        return participantRepository.findById(id).orElseThrow(ParticipantNotFoundException::new);
    }

    //when user is deleted we'll send request to delete him from this service
    @Override
    public void deleteParticipant(Long id) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        participantRepository.delete(participant);
    }
}
