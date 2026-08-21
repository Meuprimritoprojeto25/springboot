package br.com.correios.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pickup_requests")
public class PickupRequest extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private PostalBranch branch;

    @Column(name = "scheduled_date", nullable = false)
    private LocalDate scheduledDate;

    @Column(name = "time_window", nullable = false, length = 50)
    private String timeWindow;

    @Column(name = "package_count", nullable = false)
    private int packageCount;

    @Column(name = "estimated_weight_grams", nullable = false)
    private int estimatedWeightGrams;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PickupStatus status;

    @Column(length = 500)
    private String notes;

    @Column(name = "collected_at")
    private LocalDateTime collectedAt;

    protected PickupRequest() {
    }

    public PickupRequest(Customer customer, Address address, PostalBranch branch, LocalDate scheduledDate,
                         String timeWindow, int packageCount, int estimatedWeightGrams, String notes) {
        this.customer = customer;
        this.address = address;
        this.branch = branch;
        this.scheduledDate = scheduledDate;
        this.timeWindow = timeWindow;
        this.packageCount = packageCount;
        this.estimatedWeightGrams = estimatedWeightGrams;
        this.notes = notes;
        this.status = PickupStatus.REQUESTED;
    }

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Address getAddress() { return address; }
    public PostalBranch getBranch() { return branch; }
    public LocalDate getScheduledDate() { return scheduledDate; }
    public String getTimeWindow() { return timeWindow; }
    public int getPackageCount() { return packageCount; }
    public int getEstimatedWeightGrams() { return estimatedWeightGrams; }
    public PickupStatus getStatus() { return status; }
    public String getNotes() { return notes; }
    public LocalDateTime getCollectedAt() { return collectedAt; }

    public void update(Customer customer, Address address, PostalBranch branch, LocalDate scheduledDate,
                       String timeWindow, int packageCount, int estimatedWeightGrams, String notes) {
        this.customer = customer;
        this.address = address;
        this.branch = branch;
        this.scheduledDate = scheduledDate;
        this.timeWindow = timeWindow;
        this.packageCount = packageCount;
        this.estimatedWeightGrams = estimatedWeightGrams;
        this.notes = notes;
    }

    public void updateStatus(PickupStatus status) {
        this.status = status;
        this.collectedAt = status == PickupStatus.COLLECTED ? LocalDateTime.now() : null;
    }
}