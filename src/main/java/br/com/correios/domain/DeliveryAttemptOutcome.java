package br.com.correios.domain;

public enum DeliveryAttemptOutcome {
    DELIVERED,
    RECIPIENT_ABSENT,
    ADDRESS_ISSUE,
    REFUSED,
    LOCKER_COLLECTED
}