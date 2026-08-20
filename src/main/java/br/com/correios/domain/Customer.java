package br.com.correios.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;
    @Column(nullable = false, unique = true, length = 20)
    private String document;
    @Column(nullable = false, unique = true, length = 150)
    private String email;
    @Column(nullable = false, length = 30)
    private String phone;
    @Column(nullable = false)
    private boolean active = true;

    protected Customer() {}
    public Customer(String fullName, String document, String email, String phone, boolean active) {
        this.fullName = fullName; this.document = document; this.email = email; this.phone = phone; this.active = active;
    }
    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getDocument() { return document; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public boolean isActive() { return active; }
    public void update(String fullName, String document, String email, String phone, boolean active) {
        this.fullName = fullName; this.document = document; this.email = email; this.phone = phone; this.active = active;
    }
}