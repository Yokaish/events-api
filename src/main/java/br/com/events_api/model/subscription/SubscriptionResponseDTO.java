package br.com.events_api.model.subscription;

import br.com.events_api.model.event.EventDTO;
import br.com.events_api.model.user.UserDTO;

public record SubscriptionResponseDTO(

        Integer subscriptionNumber,
        String designation

) {

    public SubscriptionResponseDTO(Subscription subs) {
        this(
                subs.getSubscriptionNumber(),
                String.format("http://codecraft/subscription/%s/%d",
                        subs.getEvent().getPrettyName(),
                        subs.getSubscriber().getUserId())

        );
    }



}
