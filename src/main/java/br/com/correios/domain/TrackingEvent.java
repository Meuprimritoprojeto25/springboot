package br.com.correios.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_events")
public class TrackingEvent extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 40)
    private ShipmentStatus status;
    @Column(nullable = false, length = 150)
    private String location;
    @Column(nullable = false, length = 500)
    private String description;
    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    protected TrackingEvent() {}
    public TrackingEvent(Shipment shipment, ShipmentStatus status, String location, String description, LocalDateTime occurredAt) {
        this.shipment = shipment; this.status = status; this.location = location; this.description = description; this.occurredAt = occurredAt;
    }
    public Long getId() { return id; }
    public Shipment getShipment() { return shipment; }
    public ShipmentStatus getStatus() { return status; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
    public void update(Shipment shipment, ShipmentStatus status, String location, String description, LocalDateTime occurredAt) {
        this.shipment = shipment; this.status = status; this.location = location; this.description = description; this.occurredAt = occurredAt;
    }
}