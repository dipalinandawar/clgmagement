package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.Entity.Participant;
import com.collegeMangementSystem.collegeMangementSystem.Service.ParticipantService;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participant")
public class ParticipantController {

  private final ParticipantService participantService;
  @Autowired

  public ParticipantController(ParticipantService participantService) {
      this.participantService = participantService;
  }

  @PostMapping("/add")
    public ResponseEntity<Participant> addParticipant(@RequestBody Participant participant, @PathVariable Long id) {
      return participantService.addParticipant(participant,id);
  }

  @GetMapping("/all")
    public ResponseEntity<List<Participant>> getAllParticipants() {
      List<Participant>allParticipant=participantService.AllParticipant();
      return ResponseEntity.status(HttpStatus.OK).body(allParticipant);
  }

  @DeleteMapping("delete/{id}")
    public String deleteParticipant(@PathVariable Long id) {
      return participantService.deleteParticipant(id);
  }

  @PutMapping("updateParticipant/{id}")
    public Participant updateParticipant(@PathVariable Long id, @RequestBody Participant participant) {
      return participantService.updateParticipant(id,participant);
  }

  @GetMapping("/getparticipantbyid/{id}")
    public Participant getParticipantById(@PathVariable Long id) {
      return participantService.getParticipantId(id);
  }

}
