package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerParticipantResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.OrganizerDto.OrganizerResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Organizer;
import com.collegeMangementSystem.collegeMangementSystem.Repository.OrganizerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizerSevice {

    private final OrganizerRepository organizerRepository;

    public OrganizerSevice(OrganizerRepository organizerRepository) {
        this.organizerRepository = organizerRepository;
    }

    public Organizer createOrganizer(OrganizerRequest organizerRequest) {
        Organizer organizer = new Organizer();
        organizer.setName(organizerRequest.getName());
        organizer.setPhone(organizerRequest.getPhone());
        organizer.setEmail(organizerRequest.getEmail());

        return organizerRepository.save(organizer);
    }


    public List<Organizer> AllOrganizer() {
        return organizerRepository.findAll();
    }

    public String delectOrganizer(Long id) {
        organizerRepository.deleteById(id);
        return "Organizer deleted";
    }

    public OrganizerResponsed deleteOrganizer(Long id) {
        Organizer organizer = organizerRepository.findById(id).orElseThrow(() -> new RuntimeException("Organizer Not Found"));
        OrganizerResponsed response = new OrganizerResponsed();
        response.setId(organizer.getId());
        response.setName(organizer.getName());
        response.setPhone(organizer.getPhone());
        response.setEmail(organizer.getEmail());
        organizerRepository.delete(organizer);
        return response;
    }


    public Organizer updateOrganizer(Long id, OrganizerRequest organizer) {
        Organizer organizer1 = organizerRepository.findById(id).orElseThrow(() -> new RuntimeException("Organizer not found"));
        organizer1.setName(organizer.getName());
        organizer1.setPhone(organizer.getPhone());
        organizer1.setEmail(organizer.getEmail());
        return organizerRepository.save(organizer1);
    }

    public Organizer getOrganizerId(Long id) {
        return organizerRepository.findById(id).orElseThrow(() -> new RuntimeException("Organizer not found"));
    }

    public List<OrganizerResponsed> getAllOrganizer() {
        List<Organizer> organizers = organizerRepository.findAll();
        return organizers.stream().map(organizer -> {
            OrganizerResponsed organizerResponsed = new OrganizerResponsed();
            organizerResponsed.setId(organizer.getId());
            organizerResponsed.setName(organizer.getName());
            organizerResponsed.setPhone(organizer.getPhone());
            organizerResponsed.setEmail(organizer.getEmail());
            return organizerResponsed;
        }).toList();
    }

//      public OrganizerParticipantResponsed createOrganizer(OrganizerRequest organizerRequest){
//       Organizer organizer = new Organizer();   //
//        organizer.setName(organizerRequest.getName());
//        organizer.setPhone(organizerRequest.getPhone());
//        organizer.setEmail(organizerRequest.getEmail());
//
//        Organizer saved = organizerRepository.save(organizer);
//
//       OrganizerResponsed response = new OrganizerResponsed();
//        response.setId(saved.getId());
//       response.setName(saved.getName());
//        response.setPhone(saved.getPhone());
//       response.setEmail(saved.getEmail());
//      return response;
//    }


}


