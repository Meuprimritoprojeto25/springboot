package br.com.correios.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "service_types")
public class ServiceType extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 30)
    private String code;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(length = 500)
    private String description;
    @Column(name = "base_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePrice;
    @Column(name = "estimated_business_days", nullable = false)
    private int estimatedBusinessDays;
    @Column(nullable = false)
    private boolean active = true;

    protected ServiceType() {}
    public ServiceType(String code, String name, String description, BigDecimal basePrice, int estimatedBusinessDays, boolean active) {
        this.code = code; this.name = name; this.description = description; this.basePrice = basePrice;
        this.estimatedBusinessDays = estimatedBusinessDays; this.active = active;
    }
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getBasePrice() { return basePrice; }
    public int getEstimatedBusinessDays() { return estimatedBusinessDays; }
    public boolean isActive() { return active; }
    public void update(String code, String name, String description, BigDecimal basePrice, int estimatedBusinessDays, boolean active) {
        this.code = code; this.name = name; this.description = description; this.basePrice = basePrice;
        this.estimatedBusinessDays = estimatedBusinessDays; this.active = active;
    }
}