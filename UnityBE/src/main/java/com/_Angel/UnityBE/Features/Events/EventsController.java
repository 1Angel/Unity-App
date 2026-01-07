package com._Angel.UnityBE.Features.Events;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com._Angel.UnityBE.Features.Events.Dtos.CreateEventDto;
import com._Angel.UnityBE.Features.Events.Dtos.EventDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/events")
public class EventsController {
    
    private final EventService eventService;

    public EventsController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<?> Create(@Valid @RequestBody CreateEventDto createEventDto){
        eventService.Create(createEventDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Page<EventDto>> findAll(
                                                  @RequestParam(defaultValue = "10") int size, 
                                                  @RequestParam(defaultValue = "0") int number,
                                                  @RequestParam(defaultValue = "id") String sort,
                                                  @RequestParam(defaultValue = "asc") String order
                                                ){
        return ResponseEntity.ok(eventService.findAll(size, number, sort, order));
    }

    @GetMapping("{eventId}")
    public ResponseEntity<EventDto> findById(@PathVariable Long eventId){
        return ResponseEntity.ok(eventService.findById(eventId));
    }

}
