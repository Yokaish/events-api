package br.com.events_api.repository;

import br.com.events_api.model.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {


    Optional<Event> findByPrettyName(String prettyName);
}
