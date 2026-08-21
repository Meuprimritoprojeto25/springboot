package br.com.correios.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private PostalBranch branch;
    @Column(nullable = false, unique = true, length = 30)
    private String registration;
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;
    @Column(nullable = false, unique = true, length = 150)
    private String email;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EmployeeRole role;
    @Column(nullable = false)
    private boolean active = true;

    protected Employee() {}
    public Employee(PostalBranch branch, String registration, String fullName, String email, EmployeeRole role, boolean active) {
        this.branch = branch; this.registration = registration; this.fullName = fullName; this.email = email; this.role = role; this.active = active;
    }
    public Long getId() { return id; }
    public PostalBranch getBranch() { return branch; }
    public String getRegistration() { return registration; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public EmployeeRole getRole() { return role; }
    public boolean isActive() { return active; }
    public void update(PostalBranch branch, String registration, String fullName, String email, EmployeeRole role, boolean active) {
        this.branch = branch; this.registration = registration; this.fullName = fullName; this.email = email; this.role = role; this.active = active;
    }
}