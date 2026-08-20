package br.com.correios.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "shipments")
public class Shipment extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "tracking_code", nullable = false, unique = true, length = 40)
    private String trackingCode;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "sender_address_id", nullable = false)
    private Address senderAddress;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "recipient_address_id", nullable = false)
    private Address recipientAddress;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "service_type_id", nullable = false)
    private ServiceType serviceType;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "origin_branch_id", nullable = false)
    private PostalBranch originBranch;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "destination_branch_id", nullable = false)
    private PostalBranch destinationBranch;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 40)
    private ShipmentStatus status;
    @Column(name = "declared_value", nullable = false, precision = 12, scale = 2)
    private BigDecimal declaredValue;
    @Column(name = "weight_grams", nullable = false)
    private int weightGrams;
    @Column(name = "posted_at", nullable = false)
    private LocalDateTime postedAt;
    @Column(name = "expected_delivery_date")
    private LocalDate expectedDeliveryDate;
    @Column(name = "delivered_at")
    private LocalDateTime deliveredAt;

    protected Shipment() {}
    public Shipment(String trackingCode, Address senderAddress, Address recipientAddress, ServiceType serviceType, PostalBranch originBranch, PostalBranch destinationBranch, ShipmentStatus status, BigDecimal declaredValue, int weightGrams, LocalDate expectedDeliveryDate) {
        this.trackingCode = trackingCode; this.senderAddress = senderAddress; this.recipientAddress = recipientAddress; this.serviceType = serviceType;
        this.originBranch = originBranch; this.destinationBranch = destinationBranch; this.status = status; this.declaredValue = declaredValue;
        this.weightGrams = weightGrams; this.postedAt = LocalDateTime.now(); this.expectedDeliveryDate = expectedDeliveryDate;
        if (status == ShipmentStatus.DELIVERED) this.deliveredAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public String getTrackingCode() { return trackingCode; }
    public Address getSenderAddress() { return senderAddress; }
    public Address getRecipientAddress() { return recipientAddress; }
    public ServiceType getServiceType() { return serviceType; }
    public PostalBranch getOriginBranch() { return originBranch; }
    public PostalBranch getDestinationBranch() { return destinationBranch; }
    public ShipmentStatus getStatus() { return status; }
    public BigDecimal getDeclaredValue() { return declaredValue; }
    public int getWeightGrams() { return weightGrams; }
    public LocalDateTime getPostedAt() { return postedAt; }
    public LocalDate getExpectedDeliveryDate() { return expectedDeliveryDate; }
    public LocalDateTime getDeliveredAt() { return deliveredAt; }
    public void update(String trackingCode, Address senderAddress, Address recipientAddress, ServiceType serviceType, PostalBranch originBranch, PostalBranch destinationBranch, ShipmentStatus status, BigDecimal declaredValue, int weightGrams, LocalDate expectedDeliveryDate) {
        this.trackingCode = trackingCode; this.senderAddress = senderAddress; this.recipientAddress = recipientAddress; this.serviceType = serviceType;
        this.originBranch = originBranch; this.destinationBranch = destinationBranch; this.status = status; this.declaredValue = declaredValue;
        this.weightGrams = weightGrams; this.expectedDeliveryDate = expectedDeliveryDate;
        this.deliveredAt = status == ShipmentStatus.DELIVERED ? (deliveredAt == null ? LocalDateTime.now() : deliveredAt) : null;
    }
    public void updateStatus(ShipmentStatus status) {
        this.status = status;
        this.deliveredAt = status == ShipmentStatus.DELIVERED ? LocalDateTime.now() : null;
    }
}