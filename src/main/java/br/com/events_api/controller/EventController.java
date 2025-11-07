package br.com.events_api.controller;

import br.com.events_api.model.event.Event;
import br.com.events_api.model.event.EventDTO;
import br.com.events_api.model.event.EventResponseDTO;
import br.com.events_api.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService EVENT_SERVICE;

    @PostMapping()
    public ResponseEntity<EventResponseDTO> saveEvent(@RequestBody @Valid EventDTO eventData, UriComponentsBuilder uriBuilder){
        Event createdEvent = EVENT_SERVICE.createEvent(eventData);
        URI uriLocation = uriBuilder
                .path("/events/{id}")
                .buildAndExpand(createdEvent.getEventId())
                .toUri();
        return ResponseEntity.created(uriLocation).body(new EventResponseDTO(createdEvent));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<EventResponseDTO>> getAllEvents(@PageableDefault(size = 10, page = 0) Pageable pageable){
        return ResponseEntity.ok().body(EVENT_SERVICE.getAllEvents(pageable));
    }

    @GetMapping("/{prettyName}")
    public ResponseEntity<EventResponseDTO> getEventByPrettyName(@PathVariable String prettyName){
        EventResponseDTO event = EVENT_SERVICE.getByPrettyName(prettyName);
        return ResponseEntity.ok().body(event);
    }

}
