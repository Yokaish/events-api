package br.com.events_api.repository;

import br.com.events_api.model.event.Event;
import br.com.events_api.model.subscription.Subscription;
import br.com.events_api.model.subscription.SubscriptionRankingItemDTO;
import br.com.events_api.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.Flow;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {

    Optional<Subscription> findByEventAndSubscriber(Event event, User subscriber);

    Optional<Subscription> findByEventPrettyNameAndSubscriberUserId(String prettyName, Integer userId);

    @Query("""
    SELECT new br.com.events_api.model.subscription.SubscriptionRankingItemDTO(
        COUNT(s), u.userId, u.name
    )
    FROM subscription s
    JOIN s.indication u
    WHERE s.indication IS NOT NULL
      AND s.event.eventId = :eventId
    GROUP BY u.userId, u.name
    ORDER BY COUNT(s) DESC
    """)
    List<SubscriptionRankingItemDTO> generateRanking(@Param("eventId") Integer eventId);




}
