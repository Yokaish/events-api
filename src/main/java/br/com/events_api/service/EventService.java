package br.com.events_api.service;

import br.com.events_api.exception.EventNotFoundException;
import br.com.events_api.model.event.Event;
import br.com.events_api.model.event.EventDTO;
import br.com.events_api.model.event.EventResponseDTO;
import br.com.events_api.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository REPOSITORY;

    public Event createEvent(EventDTO eventData){
        Event event = new Event(eventData);
        return REPOSITORY.save(event);
    }

    public Page<EventResponseDTO> getAllEvents(Pageable pageable) {
        return REPOSITORY.findAll(pageable)
                .map(EventResponseDTO::new); // converte cada Event em EventDTO// cria a lista final
    }


    public EventResponseDTO getByPrettyName(String prettyName){
        Event event = REPOSITORY.findByPrettyName(prettyName)
                .orElseThrow(() -> new EventNotFoundException("Event not found"));
        return new EventResponseDTO(event);
    }

}
