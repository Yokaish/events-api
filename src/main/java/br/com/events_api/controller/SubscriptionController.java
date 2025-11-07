package br.com.events_api.controller;

import br.com.events_api.model.subscription.SubscriptionDetailedResponseDTO;
import br.com.events_api.model.subscription.Subscription;
import br.com.events_api.model.subscription.SubscriptionResponseDTO;
import br.com.events_api.model.user.UserDTO;
import br.com.events_api.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("/subscription")
public class SubscriptionController {

    private final SubscriptionService SUBSCRIPTION_SERVICE;

    @PostMapping(path = {"/{prettyName}", "/{prettyName}/{userId}"})
    public ResponseEntity<SubscriptionResponseDTO> addSubscription(
            @PathVariable String prettyName,
            @RequestBody UserDTO user,
            @PathVariable(required = false) Integer userId,
            UriComponentsBuilder uriBuilder
            ) {

        Subscription subs = SUBSCRIPTION_SERVICE.createNewSubscription(prettyName, user, userId);

        URI uriLocation = uriBuilder
                .path("/subscription/{prettyName}/{userId}")
                .buildAndExpand(subs.getEvent().getPrettyName(),subs.getSubscriber().getUserId())
                .toUri();

        return ResponseEntity.created(uriLocation).body(new SubscriptionResponseDTO(subs));
    }

    @GetMapping("/{prettyName}/{userId}")
    public ResponseEntity<SubscriptionDetailedResponseDTO> getSubscription(
            @PathVariable String prettyName,
            @PathVariable Integer userId) {
        Subscription subs = SUBSCRIPTION_SERVICE.getSubscription(prettyName, userId);
        return ResponseEntity.ok(new SubscriptionDetailedResponseDTO(subs));
    }

    @GetMapping("/{prettyName}/ranking")
    public ResponseEntity<?> generateRankingByEvent(@PathVariable String prettyName) {
        return ResponseEntity.ok(
                SUBSCRIPTION_SERVICE.getCompleteRanking(prettyName).subList(0, 3)
        );
    }

    @GetMapping("/{prettyName}/ranking/{userId}")
    public ResponseEntity<?> generateRankingByEventAndUserId(
            @PathVariable String prettyName,
            @PathVariable Integer userId)
    {
        return ResponseEntity.ok(SUBSCRIPTION_SERVICE.getRankingByUser(prettyName, userId));

    }



}
