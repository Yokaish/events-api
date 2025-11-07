package br.com.events_api.model.event;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "eventId")

@Entity(name = "event")
@Table(name = "tbl_event",uniqueConstraints = @UniqueConstraint(columnNames = "pretty_name"))
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private Integer eventId;

    @Column(name = "title")
    private String title;

    @Column(name = "pretty_name", unique = true)
    private String prettyName;

    @Column(name = "location")
    @Enumerated(EnumType.STRING)
    private Location location;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    public Event(EventDTO dto) {
        this.title = dto.title();
        this.prettyName = dto.title().toLowerCase().replaceAll(" ", "-");
        this.location = dto.location();
        this.price = dto.price();
        if (dto.startDate() != null)
            this.startDate = dto.startDate();
        if (dto.endDate() != null)
            this.endDate = dto.endDate();
        if (dto.startTime() != null)
            this.startTime = dto.startTime();
        if (dto.endTime() != null)
            this.endTime = dto.endTime();
    }

}
