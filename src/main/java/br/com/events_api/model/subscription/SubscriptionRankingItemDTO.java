package br.com.events_api.model.subscription;

public record SubscriptionRankingItemDTO(
        Long subscribers,
        Integer userId,
        String name
) {



}
