package br.com.events_api.model.subscription;

import br.com.events_api.model.event.Event;
import br.com.events_api.model.user.User;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "subscriptionNumber")

@Entity(name = "subscription")
@Table(name = "tbl_subscription")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subscription_number")
    private Integer subscriptionNumber;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id")
    private Event event;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subscriber_user_id")
    private User subscriber;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "indication_user_id", nullable = true)
    private User indication;

}
