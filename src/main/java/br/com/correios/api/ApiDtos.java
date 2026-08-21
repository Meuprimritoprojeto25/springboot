package br.com.correios.api;

import br.com.correios.domain.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

/**
 * Contratos HTTP. As entidades JPA não são expostas diretamente pela API.
 */
public final class ApiDtos {
    private ApiDtos() {}

    public record CustomerRequest(
            @NotBlank @Size(max = 150) String fullName,
            @NotBlank @Pattern(regexp = "\\d{11,14}", message = "deve conter entre 11 e 14 dígitos") String document,
            @NotBlank @Email @Size(max = 150) String email,
            @NotBlank @Size(max = 30) String phone,
            boolean active) {}
    public record CustomerResponse(Long id, String fullName, String document, String email, String phone, boolean active,
                                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static CustomerResponse from(Customer c) {
            return new CustomerResponse(c.getId(), c.getFullName(), c.getDocument(), c.getEmail(), c.getPhone(), c.isActive(), c.getCreatedAt(), c.getUpdatedAt());
        }
    }

    public record AddressRequest(
            Long customerId,
            @NotBlank @Size(max = 150) String recipientName,
            @NotBlank @Size(max = 150) String street,
            @NotBlank @Size(max = 20) String number,
            @Size(max = 100) String complement,
            @NotBlank @Size(max = 100) String neighborhood,
            @NotBlank @Size(max = 100) String city,
            @NotBlank @Pattern(regexp = "[A-Z]{2}", message = "use a sigla UF em maiúsculas") String state,
            @NotBlank @Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP inválido") String postalCode,
            @NotBlank @Size(max = 80) String country) {}
    public record AddressResponse(Long id, Long customerId, String recipientName, String street, String number, String complement,
                                  String neighborhood, String city, String state, String postalCode, String country,
                                  LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static AddressResponse from(Address a) {
            return new AddressResponse(a.getId(), a.getCustomer() == null ? null : a.getCustomer().getId(), a.getRecipientName(), a.getStreet(),
                    a.getNumber(), a.getComplement(), a.getNeighborhood(), a.getCity(), a.getState(), a.getPostalCode(), a.getCountry(),
                    a.getCreatedAt(), a.getUpdatedAt());
        }
    }

    public record BranchRequest(
            @NotBlank @Size(max = 20) String code, @NotBlank @Size(max = 150) String name,
            @NotBlank @Pattern(regexp = "\\d{5}-?\\d{3}") String postalCode, @NotBlank @Size(max = 150) String street,
            @NotBlank @Size(max = 20) String number, @NotBlank @Size(max = 100) String neighborhood,
            @NotBlank @Size(max = 100) String city, @NotBlank @Pattern(regexp = "[A-Z]{2}") String state, boolean active) {}
    public record BranchResponse(Long id, String code, String name, String postalCode, String street, String number,
                                 String neighborhood, String city, String state, boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static BranchResponse from(PostalBranch b) {
            return new BranchResponse(b.getId(), b.getCode(), b.getName(), b.getPostalCode(), b.getStreet(), b.getNumber(), b.getNeighborhood(),
                    b.getCity(), b.getState(), b.isActive(), b.getCreatedAt(), b.getUpdatedAt());
        }
    }

    public record EmployeeRequest(
            @NotNull Long branchId, @NotBlank @Size(max = 30) String registration, @NotBlank @Size(max = 150) String fullName,
            @NotBlank @Email @Size(max = 150) String email, @NotNull EmployeeRole role, boolean active) {}
    public record EmployeeResponse(Long id, Long branchId, String registration, String fullName, String email, EmployeeRole role,
                                   boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static EmployeeResponse from(Employee e) {
            return new EmployeeResponse(e.getId(), e.getBranch().getId(), e.getRegistration(), e.getFullName(), e.getEmail(), e.getRole(),
                    e.isActive(), e.getCreatedAt(), e.getUpdatedAt());
        }
    }

    public record ServiceTypeRequest(
            @NotBlank @Size(max = 30) String code, @NotBlank @Size(max = 100) String name, @Size(max = 500) String description,
            @NotNull @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal basePrice,
            @Positive int estimatedBusinessDays, boolean active) {}
    public record ServiceTypeResponse(Long id, String code, String name, String description, BigDecimal basePrice,
                                      int estimatedBusinessDays, boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static ServiceTypeResponse from(ServiceType s) {
            return new ServiceTypeResponse(s.getId(), s.getCode(), s.getName(), s.getDescription(), s.getBasePrice(), s.getEstimatedBusinessDays(),
                    s.isActive(), s.getCreatedAt(), s.getUpdatedAt());
        }
    }

    public record ShipmentRequest(
            @NotBlank @Size(max = 40) String trackingCode, @NotNull Long senderAddressId, @NotNull Long recipientAddressId,
            @NotNull Long serviceTypeId, @NotNull Long originBranchId, @NotNull Long destinationBranchId,
            ShipmentStatus status, @NotNull @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal declaredValue,
            @Positive int weightGrams, LocalDate expectedDeliveryDate) {}
    public record ShipmentResponse(Long id, String trackingCode, Long senderAddressId, Long recipientAddressId, Long serviceTypeId,
                                   Long originBranchId, Long destinationBranchId, ShipmentStatus status, BigDecimal declaredValue, int weightGrams,
                                   LocalDateTime postedAt, LocalDate expectedDeliveryDate, LocalDateTime deliveredAt,
                                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static ShipmentResponse from(Shipment s) {
            return new ShipmentResponse(s.getId(), s.getTrackingCode(), s.getSenderAddress().getId(), s.getRecipientAddress().getId(),
                    s.getServiceType().getId(), s.getOriginBranch().getId(), s.getDestinationBranch().getId(), s.getStatus(), s.getDeclaredValue(),
                    s.getWeightGrams(), s.getPostedAt(), s.getExpectedDeliveryDate(), s.getDeliveredAt(), s.getCreatedAt(), s.getUpdatedAt());
        }
    }

    public record TrackingEventRequest(
            @NotNull Long shipmentId, @NotNull ShipmentStatus status, @NotBlank @Size(max = 150) String location,
            @NotBlank @Size(max = 500) String description, @NotNull LocalDateTime occurredAt) {}
    public record TrackingEventResponse(Long id, Long shipmentId, ShipmentStatus status, String location, String description,
                                        LocalDateTime occurredAt, LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static TrackingEventResponse from(TrackingEvent e) {
            return new TrackingEventResponse(e.getId(), e.getShipment().getId(), e.getStatus(), e.getLocation(), e.getDescription(),
                    e.getOccurredAt(), e.getCreatedAt(), e.getUpdatedAt());
        }
    }
    public record TrackingResponse(ShipmentResponse shipment, List<TrackingEventResponse> events) {}

    public record PickupRequestRequest(
            @NotNull Long customerId, @NotNull Long addressId, @NotNull Long branchId, @NotNull @FutureOrPresent LocalDate scheduledDate,
            @NotBlank @Size(max = 50) String timeWindow, @Positive int packageCount, @Positive int estimatedWeightGrams,
            @Size(max = 500) String notes) {}
    public record PickupStatusRequest(@NotNull PickupStatus status) {}
    public record PickupRequestResponse(Long id, Long customerId, Long addressId, Long branchId, LocalDate scheduledDate,
                                        String timeWindow, int packageCount, int estimatedWeightGrams, PickupStatus status,
                                        String notes, LocalDateTime collectedAt, LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static PickupRequestResponse from(PickupRequest pickup) {
            return new PickupRequestResponse(pickup.getId(), pickup.getCustomer().getId(), pickup.getAddress().getId(),
                    pickup.getBranch().getId(), pickup.getScheduledDate(), pickup.getTimeWindow(), pickup.getPackageCount(),
                    pickup.getEstimatedWeightGrams(), pickup.getStatus(), pickup.getNotes(), pickup.getCollectedAt(),
                    pickup.getCreatedAt(), pickup.getUpdatedAt());
        }
    }

    public record DeliveryAttemptRequest(
            @NotNull Long shipmentId, @Positive int attemptNumber, @NotNull DeliveryAttemptOutcome outcome,
            @NotNull LocalDateTime occurredAt, @Size(max = 150) String recipientName, @Size(max = 500) String observations) {}
    public record DeliveryAttemptResponse(Long id, Long shipmentId, int attemptNumber, DeliveryAttemptOutcome outcome,
                                          LocalDateTime occurredAt, String recipientName, String observations,
                                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static DeliveryAttemptResponse from(DeliveryAttempt attempt) {
            return new DeliveryAttemptResponse(attempt.getId(), attempt.getShipment().getId(), attempt.getAttemptNumber(),
                    attempt.getOutcome(), attempt.getOccurredAt(), attempt.getRecipientName(), attempt.getObservations(),
                    attempt.getCreatedAt(), attempt.getUpdatedAt());
        }
    }

    public record QuoteRequest(
            @NotNull Long serviceTypeId, @NotBlank @Pattern(regexp = "\\d{5}-?\\d{3}") String originPostalCode,
            @NotBlank @Pattern(regexp = "\\d{5}-?\\d{3}") String destinationPostalCode, @Positive int weightGrams,
            @NotNull @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal declaredValue,
            boolean insurance, boolean deliveryConfirmation) {}
    public record QuoteResponse(String serviceCode, String serviceName, BigDecimal basePrice, BigDecimal weightCharge,
                                BigDecimal insuranceCharge, BigDecimal confirmationCharge, BigDecimal totalPrice,
                                int estimatedBusinessDays, LocalDate estimatedDeliveryDate) {}

    public record OperationsDashboardResponse(long totalShipments, long activeShipments, long deliveredShipments,
                                              long scheduledPickups, long todayPickups, long totalCustomers,
                                              long activeBranches, Map<ShipmentStatus, Long> shipmentsByStatus) {}
}