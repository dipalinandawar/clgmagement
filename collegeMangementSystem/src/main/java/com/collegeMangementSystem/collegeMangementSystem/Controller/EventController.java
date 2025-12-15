package com.collegeMangementSystem.collegeMangementSystem.Controller;

import com.collegeMangementSystem.collegeMangementSystem.DTO.EventDto.EventOrganizerResponsed;
import com.collegeMangementSystem.collegeMangementSystem.DTO.EventDto.EventResponsed;
import com.collegeMangementSystem.collegeMangementSystem.Entity.Event;
import com.collegeMangementSystem.collegeMangementSystem.Service.EventService;
import com.sun.jdi.request.EventRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Event")
public class EventController {

    @Autowired
    private EventService eventService;

   @PostMapping("/add")
    public ResponseEntity<Event> addEvent(@RequestBody EventRequest eventRequest) {
        Event event = eventService.createEvent(eventRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    @PostMapping("/addEvent")
    public ResponseEntity<EventResponsed> createEvent(@RequestBody EventRequest eventRequest) {
        Event event = eventService.createEvent(eventRequest);
        EventResponsed eventResponsed = new EventResponsed();
        eventResponsed.setId(event.getId());
        eventResponsed.setTitle(event.getTitle());
        eventResponsed.setLocation(event.getLocation());
        eventResponsed.setDescription(event.getDescription());
        eventResponsed.setStartTime(event.getStartTime());
        eventResponsed.setEndTime(event.getEndTime());
        return ResponseEntity.ok(eventResponsed);
    }

    @GetMapping("all")
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event>allevent=eventService.AllEvent();
        return ResponseEntity.status(HttpStatus.OK).body(allevent);
    }

    @GetMapping("/allEvent")
    public ResponseEntity<List<EventResponsed>> getEventAll() {
        List<EventResponsed> responses = eventService.getAllEvent();
        return ResponseEntity.ok(responses);
    }

//  @DeleteMapping("delete/{id}")
//    public String deleteEvent(@PathVariable Long id) {
//        return eventService.deleteEvent(id);
//    }

    @DeleteMapping("/deleteEvent/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable Long id) {
        String deleted = eventService.deleteEvent(id);
        return ResponseEntity.ok(deleted);
    }

//    @PutMapping("updateEvent/{id}")
//    public Event updateEvent(@PathVariable Long id, @RequestBody Event event) {
//        return eventService.updateEvent(id);
//    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EventOrganizerResponsed> updateEvent(  @PathVariable Long id,  @RequestBody EventRequest eventRequest) {
        EventOrganizerResponsed updateEvent = eventService.updateEvent(id, eventRequest);
        return ResponseEntity.ok(updateEvent);
    }

    @GetMapping("getEventbyid/{id}")
    public Event  getEventbyId(@PathVariable Long id){
       return eventService.getEventId(id);
    }

}

