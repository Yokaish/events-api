package br.com.events_api.service;

import br.com.events_api.exception.EventNotFoundException;
import br.com.events_api.exception.SubscriptionConflicException;
import br.com.events_api.exception.SubscriptionNotFoundException;
import br.com.events_api.exception.UserIndicatorNotFoundException;
import br.com.events_api.model.event.Event;
import br.com.events_api.model.subscription.Subscription;
import br.com.events_api.model.subscription.SubscriptionRankingByUserDTO;
import br.com.events_api.model.subscription.SubscriptionRankingItemDTO;
import br.com.events_api.model.user.User;
import br.com.events_api.model.user.UserDTO;
import br.com.events_api.repository.EventRepository;
import br.com.events_api.repository.SubscriptionRepository;
import br.com.events_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository SUBSCRIPTION_REPOSITORY;
    private final UserRepository USER_REPOSITORY;
    private final EventRepository EVENT_REPOSITORY;

    @Transactional
    public Subscription createNewSubscription(String eventPrettyName, UserDTO user, Integer userID) {
        // Recuperar evento pelo nome
        Event event = EVENT_REPOSITORY.findByPrettyName(eventPrettyName)
                .orElseThrow(() -> new EventNotFoundException("Event" + eventPrettyName + " not found"));

        // Recuperar usuário pelo email ou criar novo
        User userRes = USER_REPOSITORY.findByEmail(user.email())
                .orElseGet(() -> USER_REPOSITORY.save(new User(user)));

        Optional<Subscription> tempSubscription = SUBSCRIPTION_REPOSITORY.findByEventAndSubscriber(event, userRes);
        if (tempSubscription.isPresent()) {
            throw new SubscriptionConflicException("User " + userRes.getEmail() + " already exists on " + event.getTitle() + " event" );
        }

        User indicator = null;
        if (userID != null) {
            indicator = USER_REPOSITORY.findById(userID)
                    .orElseThrow(() -> new UserIndicatorNotFoundException("User indicator " + userID + " not found"));
        }


        // Criar nova subscription
        Subscription subscription = new Subscription();
        subscription.setEvent(event);
        subscription.setSubscriber(userRes);
        subscription.setIndication(indicator);

        // Salvar subscription
        return SUBSCRIPTION_REPOSITORY.save(subscription);
    }

    public Subscription getSubscription(String eventPrettyName, Integer userID) {
        Subscription subs = SUBSCRIPTION_REPOSITORY.findByEventPrettyNameAndSubscriberUserId(eventPrettyName, userID)
                .orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found"));

        return subs;
    }

    public List<SubscriptionRankingItemDTO> getCompleteRanking(String eventPrettyName) {

        Event event = EVENT_REPOSITORY.findByPrettyName(eventPrettyName).orElseThrow(
                () -> new EventNotFoundException("Event" + eventPrettyName + " ranking not found")
        );

        return SUBSCRIPTION_REPOSITORY.generateRanking(event.getEventId());
    }

    public SubscriptionRankingByUserDTO getRankingByUser(String eventPrettyName, Integer userID) {

        List<SubscriptionRankingItemDTO> ranking = getCompleteRanking(eventPrettyName);
        SubscriptionRankingItemDTO item = ranking.stream().filter(i -> i.userId().equals(userID)).findFirst().orElseThrow(
                () -> new UserIndicatorNotFoundException("There is no indications by " + userID + " id")
        );
        Integer position = IntStream.range(0, ranking.size()).filter(pos -> ranking.get(pos).userId().equals(userID)).findFirst().getAsInt();
        return new SubscriptionRankingByUserDTO(item, position+1);
    }




}
