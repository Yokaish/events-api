package br.com.events_api.exception;

public class SubscriptionConflicException extends RuntimeException {
    public SubscriptionConflicException(String message) {
        super(message);
    }
}
