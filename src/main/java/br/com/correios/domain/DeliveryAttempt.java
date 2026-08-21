package br.com.correios.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_attempts", uniqueConstraints = @UniqueConstraint(name = "uk_delivery_attempt_number",
        columnNames = {"shipment_id", "attempt_number"}))
public class DeliveryAttempt extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;

    @Column(name = "attempt_number", nullable = false)
    private int attemptNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DeliveryAttemptOutcome outcome;

    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    @Column(name = "recipient_name", length = 150)
    private String recipientName;

    @Column(length = 500)
    private String observations;

    protected DeliveryAttempt() {
    }

    public DeliveryAttempt(Shipment shipment, int attemptNumber, DeliveryAttemptOutcome outcome,
                           LocalDateTime occurredAt, String recipientName, String observations) {
        this.shipment = shipment;
        this.attemptNumber = attemptNumber;
        this.outcome = outcome;
        this.occurredAt = occurredAt;
        this.recipientName = recipientName;
        this.observations = observations;
    }

    public Long getId() { return id; }
    public Shipment getShipment() { return shipment; }
    public int getAttemptNumber() { return attemptNumber; }
    public DeliveryAttemptOutcome getOutcome() { return outcome; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
    public String getRecipientName() { return recipientName; }
    public String getObservations() { return observations; }

    public void update(Shipment shipment, int attemptNumber, DeliveryAttemptOutcome outcome,
                       LocalDateTime occurredAt, String recipientName, String observations) {
        this.shipment = shipment;
        this.attemptNumber = attemptNumber;
        this.outcome = outcome;
        this.occurredAt = occurredAt;
        this.recipientName = recipientName;
        this.observations = observations;
    }
}