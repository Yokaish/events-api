package br.com.events_api.model.event;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record EventResponseDTO(

        String title,
        String prettyName,
        Location location,
        BigDecimal price,
        LocalDate startDate,
        LocalDate endDate,
        LocalTime startTime,
        LocalTime endTime
) {

    public EventResponseDTO(Event event) {
        this(event.getTitle(), event.getPrettyName(), event.getLocation(), event.getPrice(), event.getStartDate(), event.getEndDate(), event.getStartTime(), event.getEndTime());
    }

}
