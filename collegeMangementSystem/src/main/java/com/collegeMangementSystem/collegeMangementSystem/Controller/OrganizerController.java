package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerParticipantResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Organizer;
import com.collegeMangementSystem.collegeMangementSystem.Service.EventService;
import com.collegeMangementSystem.collegeMangementSystem.Service.OrganizerSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizer")
public class OrganizerController {
    @Autowired
    private final EventService eventService;
    @Autowired
    private final OrganizerSevice organizerSevice;

    public OrganizerController(EventService eventService, OrganizerSevice organizerSevice) {
        this.eventService = eventService;
        this.organizerSevice = organizerSevice;
    }

    @PostMapping("/addOrganizer")
           public ResponseEntity<OrganizerRequest> createOrganizer(@RequestBody OrganizerRequest organizerRequest){
               Organizer organizer=organizerSevice.createOrganizer(organizerRequest);
               OrganizerResponsed organizerResponsed=new OrganizerResponsed();
               organizer.setId(organizer.getId());
               organizer.setName(organizer.getName());
               organizer.setPhone(organizer.getPhone());
               organizer.setEmail(organizer.getEmail());
               return ResponseEntity.status(HttpStatus.CREATED).body(organizerRequest);
           }

    @GetMapping("/all")
    public ResponseEntity<List<Organizer>> getAllOrganizers() {
        List<Organizer> allOrganizers = organizerSevice.AllOrganizer();
        return ResponseEntity.ok(allOrganizers);
    }

    @GetMapping("/list")
    public ResponseEntity<List<OrganizerResponsed>> getAllOrganizerDto() {
        List<OrganizerResponsed> responses = organizerSevice.getAllOrganizer();
        return ResponseEntity.ok(responses);
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<Organizer> getOrganizerById(@PathVariable Long id) {
        Organizer organizer = organizerSevice.getOrganizerId(id);
        return ResponseEntity.ok(organizer);
    }


//    @PutMapping("/updateEntity/{id}")
//    public ResponseEntity<Organizer> updateOrganizerEntity(@PathVariable Long id,
//                                                           @RequestBody Organizer organizer) {
//        Organizer updatedOrganizer = organizerSevice.updateOrganizer(id, organizer);
//        return ResponseEntity.ok(updatedOrganizer);
//    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrganizer(@PathVariable Long id) {
        String message = organizerSevice.delectOrganizer(id);
        return ResponseEntity.ok(message);
    }
}

