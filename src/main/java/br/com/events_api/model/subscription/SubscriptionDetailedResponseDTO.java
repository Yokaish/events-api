package br.com.events_api.model.subscription;

import jakarta.validation.constraints.NotNull;

public record SubscriptionDetailedResponseDTO(

        @NotNull
        Integer subscriptionNumber,

        @NotNull
        Integer eventId,

        @NotNull
        Integer subscriberId,

        Integer indicatorId
) {

    public SubscriptionDetailedResponseDTO(Subscription subs) {
        this(
                subs.getSubscriptionNumber(),
                subs.getEvent().getEventId(),
                subs.getSubscriber().getUserId(),
                subs.getIndication() != null ? subs.getIndication().getUserId() : null
        );
    }

}
