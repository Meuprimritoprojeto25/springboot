package br.com.correios.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "addresses")
public class Address extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;
    @Column(name = "recipient_name", nullable = false, length = 150)
    private String recipientName;
    @Column(nullable = false, length = 150)
    private String street;
    @Column(nullable = false, length = 20)
    private String number;
    @Column(length = 100)
    private String complement;
    @Column(nullable = false, length = 100)
    private String neighborhood;
    @Column(nullable = false, length = 100)
    private String city;
    @Column(nullable = false, length = 2)
    private String state;
    @Column(name = "postal_code", nullable = false, length = 10)
    private String postalCode;
    @Column(nullable = false, length = 80)
    private String country;

    protected Address() {}
    public Address(Customer customer, String recipientName, String street, String number, String complement, String neighborhood, String city, String state, String postalCode, String country) {
        this.customer = customer; this.recipientName = recipientName; this.street = street; this.number = number; this.complement = complement;
        this.neighborhood = neighborhood; this.city = city; this.state = state; this.postalCode = postalCode; this.country = country;
    }
    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public String getRecipientName() { return recipientName; }
    public String getStreet() { return street; }
    public String getNumber() { return number; }
    public String getComplement() { return complement; }
    public String getNeighborhood() { return neighborhood; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
    public void update(Customer customer, String recipientName, String street, String number, String complement, String neighborhood, String city, String state, String postalCode, String country) {
        this.customer = customer; this.recipientName = recipientName; this.street = street; this.number = number; this.complement = complement;
        this.neighborhood = neighborhood; this.city = city; this.state = state; this.postalCode = postalCode; this.country = country;
    }
}