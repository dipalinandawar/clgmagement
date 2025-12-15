package com.collegeMangementSystem.collegeMangementSystem.Service;

import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeDeparmentResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.CollegeDto.CollegeRequest;
import com.collegeMangementSystem.collegeMangementSystem.DTO.EventDto.EventOrganizerResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.EventDto.EventResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.College;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Event;
import com.collegeMangementSystem.collegeMangementSystem.Repository.EventRepository;
import com.sun.jdi.request.EventRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

//    @OneToMany(mappedBy = "event",cascade = CascadeType.ALL)
//    private List<Account>accounts;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
        public Event createEvent(EventRequest eventRequest) {
        Event event = new Event();
        event.setId(event.getId());
        event.setTitle(event.getTitle());
        event.setLocation(event.getLocation());
        event.setDescription(event.getDescription());
        event.setStartTime(event.getStartTime());
        event.setEndTime(event.getEndTime());
        return event;
    }
    public List<Event> AllEvent() {
        return eventRepository.findAll();
    }

    public String deleteEvent(Long id) {
        eventRepository.deleteById(id);
        return "Event deleted successfully";
    }

//    public Event updateEvent(Long id) {
//        Event event1=eventRepository.findById(id).orElseThrow(()->new RuntimeException("Event not found"));
//        event1.setId(event.getId());
//        event1.setTitle(event.getTitle());
//        event1.setLocation(event.getLocation());
//        event1.setDescription(event.getDescription());
//        event1.setStartTime(event.getStartTime());
//        event1.setEndTime(event.getEndTime());
//        return eventRepository.save(event1);
//    }

    public Event getEventId(Long id) {
        return eventRepository.findById(id).orElseThrow(()->new RuntimeException("Event not found"));
    }

    public List<EventResponsed> getAllEvent() {
        List<Event>events=eventRepository.findAll();
        return events.stream().map(event -> {
         EventResponsed eventResponsed=new EventResponsed();
         eventResponsed.setId(event.getId());
         eventResponsed.setTitle(event.getTitle());
         eventResponsed.setLocation(event.getLocation());
         eventResponsed.setDescription(event.getDescription());
         eventResponsed.setStartTime(event.getStartTime());
         eventResponsed.setEndTime(event.getEndTime());
         return eventResponsed;
        }).toList();
    }
    public EventOrganizerResponsed updateEvent(Long id, EventRequest request) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found "));

        event.setTitle(event.getTitle());
        event.setLocation(event.getLocation());
        event.setDescription(event.getDescription());
        event.setStartTime(event.getStartTime());
        event.setEndTime(event.getEndTime());

        Event updatedEvent = eventRepository.save(event);

        EventOrganizerResponsed response = new EventOrganizerResponsed();
        response.setId(updatedEvent.getId());
        response.setTitle(updatedEvent.getTitle());
        response.setLocation(updatedEvent.getLocation());
        response.setDescription(updatedEvent.getDescription());
        response.setStartTime(updatedEvent.getStartTime());
        response.setEndTime(updatedEvent.getEndTime());

        return response;
    }
}










