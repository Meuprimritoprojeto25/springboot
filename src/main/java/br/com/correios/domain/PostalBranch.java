package br.com.correios.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "postal_branches")
public class PostalBranch extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 20)
    private String code;
    @Column(nullable = false, length = 150)
    private String name;
    @Column(name = "postal_code", nullable = false, length = 10)
    private String postalCode;
    @Column(nullable = false, length = 150)
    private String street;
    @Column(nullable = false, length = 20)
    private String number;
    @Column(nullable = false, length = 100)
    private String neighborhood;
    @Column(nullable = false, length = 100)
    private String city;
    @Column(nullable = false, length = 2)
    private String state;
    @Column(nullable = false)
    private boolean active = true;

    protected PostalBranch() {}
    public PostalBranch(String code, String name, String postalCode, String street, String number, String neighborhood, String city, String state, boolean active) {
        this.code = code; this.name = name; this.postalCode = postalCode; this.street = street; this.number = number;
        this.neighborhood = neighborhood; this.city = city; this.state = state; this.active = active;
    }
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getPostalCode() { return postalCode; }
    public String getStreet() { return street; }
    public String getNumber() { return number; }
    public String getNeighborhood() { return neighborhood; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public boolean isActive() { return active; }
    public void update(String code, String name, String postalCode, String street, String number, String neighborhood, String city, String state, boolean active) {
        this.code = code; this.name = name; this.postalCode = postalCode; this.street = street; this.number = number;
        this.neighborhood = neighborhood; this.city = city; this.state = state; this.active = active;
    }
}