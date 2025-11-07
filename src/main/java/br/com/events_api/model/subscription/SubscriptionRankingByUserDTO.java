package br.com.events_api.model.subscription;

public record SubscriptionRankingByUserDTO(
        SubscriptionRankingItemDTO item,
        Integer position
) {
}
