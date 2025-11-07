package br.com.events_api.model.event;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record EventDTO(

        @NotBlank
        @Size(min = 1, max = 255)
        String title,


        @NotNull
        Location location,

        @NotNull
        @DecimalMin(value = "0.0", inclusive = true)
        @Digits(integer = 10, fraction = 2)
        BigDecimal price,

        @FutureOrPresent
        LocalDate startDate,

        @FutureOrPresent
        LocalDate endDate,

        LocalTime startTime,
        LocalTime endTime

) {
    public EventDTO(Event event) {
        this(event.getTitle(), event.getLocation(), event.getPrice(), event.getStartDate(), event.getEndDate(), event.getStartTime(), event.getEndTime());
    }
}
