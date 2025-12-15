package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Participant;
import com.collegeMangementSystem.collegeMangementSystem.Repository.ParticipantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipantService {
    private final ParticipantRepository participantRepository;

    public ParticipantService(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    public ResponseEntity<Participant> addParticipant(Participant participant, Long id) {
        return ResponseEntity.ok(participant);
    }

    public List<Participant> AllParticipant() {
        return participantRepository.findAll();
    }

    public String deleteParticipant(Long id) {
        participantRepository.deleteById(id);
        return "participant deleted";
    }


    public Participant updateParticipant(Long id, Participant participant) {
        Participant participant1=participantRepository.findById(id).orElseThrow(()->new RuntimeException("participant not found"));
        participant1.setFirstName(participant.getFirstName());
        participant1.setLastName(participant.getLastName());
        return participantRepository.save(participant1);
    }

    public Participant getParticipantId(Long id) {
        return participantRepository.findById(id).orElseThrow(()->new RuntimeException("participant not found"));
    }
}
