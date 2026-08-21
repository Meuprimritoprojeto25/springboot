package br.com.correios.service;

import br.com.correios.api.ApiDtos;
import br.com.correios.domain.*;
import br.com.correios.exception.ResourceNotFoundException;
import br.com.correios.repository.*;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PostalService {
    private final CustomerRepository customers;
    private final AddressRepository addresses;
    private final PostalBranchRepository branches;
    private final EmployeeRepository employees;
    private final ServiceTypeRepository serviceTypes;
    private final ShipmentRepository shipments;
    private final TrackingEventRepository events;

    public PostalService(CustomerRepository customers, AddressRepository addresses, PostalBranchRepository branches,
                         EmployeeRepository employees, ServiceTypeRepository serviceTypes, ShipmentRepository shipments,
                         TrackingEventRepository events) {
        this.customers = customers; this.addresses = addresses; this.branches = branches; this.employees = employees;
        this.serviceTypes = serviceTypes; this.shipments = shipments; this.events = events;
    }

    @Transactional(readOnly = true)
    public List<ApiDtos.CustomerResponse> customers() { return customers.findAll().stream().map(ApiDtos.CustomerResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.CustomerResponse customer(Long id) { return ApiDtos.CustomerResponse.from(required(customers, id, "Cliente")); }
    @Transactional
    public ApiDtos.CustomerResponse createCustomer(ApiDtos.CustomerRequest r) {
        return ApiDtos.CustomerResponse.from(customers.saveAndFlush(new Customer(clean(r.fullName()), clean(r.document()), clean(r.email()), clean(r.phone()), r.active())));
    }
    @Transactional
    public ApiDtos.CustomerResponse updateCustomer(Long id, ApiDtos.CustomerRequest r) {
        Customer c = required(customers, id, "Cliente");
        c.update(clean(r.fullName()), clean(r.document()), clean(r.email()), clean(r.phone()), r.active());
        return ApiDtos.CustomerResponse.from(customers.saveAndFlush(c));
    }
    @Transactional
    public void deleteCustomer(Long id) { customers.delete(required(customers, id, "Cliente")); customers.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.AddressResponse> addresses() { return addresses.findAll().stream().map(ApiDtos.AddressResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.AddressResponse address(Long id) { return ApiDtos.AddressResponse.from(required(addresses, id, "Endereço")); }
    @Transactional
    public ApiDtos.AddressResponse createAddress(ApiDtos.AddressRequest r) {
        return ApiDtos.AddressResponse.from(addresses.saveAndFlush(new Address(customerOrNull(r.customerId()), clean(r.recipientName()), clean(r.street()),
                clean(r.number()), nullableClean(r.complement()), clean(r.neighborhood()), clean(r.city()), upper(r.state()), clean(r.postalCode()), clean(r.country()))));
    }
    @Transactional
    public ApiDtos.AddressResponse updateAddress(Long id, ApiDtos.AddressRequest r) {
        Address a = required(addresses, id, "Endereço");
        a.update(customerOrNull(r.customerId()), clean(r.recipientName()), clean(r.street()), clean(r.number()), nullableClean(r.complement()),
                clean(r.neighborhood()), clean(r.city()), upper(r.state()), clean(r.postalCode()), clean(r.country()));
        return ApiDtos.AddressResponse.from(addresses.saveAndFlush(a));
    }
    @Transactional
    public void deleteAddress(Long id) { addresses.delete(required(addresses, id, "Endereço")); addresses.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.BranchResponse> branches() { return branches.findAll().stream().map(ApiDtos.BranchResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.BranchResponse branch(Long id) { return ApiDtos.BranchResponse.from(required(branches, id, "Agência")); }
    @Transactional
    public ApiDtos.BranchResponse createBranch(ApiDtos.BranchRequest r) {
        return ApiDtos.BranchResponse.from(branches.saveAndFlush(new PostalBranch(clean(r.code()), clean(r.name()), clean(r.postalCode()), clean(r.street()),
                clean(r.number()), clean(r.neighborhood()), clean(r.city()), upper(r.state()), r.active())));
    }
    @Transactional
    public ApiDtos.BranchResponse updateBranch(Long id, ApiDtos.BranchRequest r) {
        PostalBranch b = required(branches, id, "Agência");
        b.update(clean(r.code()), clean(r.name()), clean(r.postalCode()), clean(r.street()), clean(r.number()), clean(r.neighborhood()),
                clean(r.city()), upper(r.state()), r.active());
        return ApiDtos.BranchResponse.from(branches.saveAndFlush(b));
    }
    @Transactional
    public void deleteBranch(Long id) { branches.delete(required(branches, id, "Agência")); branches.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.EmployeeResponse> employees() { return employees.findAll().stream().map(ApiDtos.EmployeeResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.EmployeeResponse employee(Long id) { return ApiDtos.EmployeeResponse.from(required(employees, id, "Funcionário")); }
    @Transactional
    public ApiDtos.EmployeeResponse createEmployee(ApiDtos.EmployeeRequest r) {
        return ApiDtos.EmployeeResponse.from(employees.saveAndFlush(new Employee(required(branches, r.branchId(), "Agência"), clean(r.registration()),
                clean(r.fullName()), clean(r.email()), r.role(), r.active())));
    }
    @Transactional
    public ApiDtos.EmployeeResponse updateEmployee(Long id, ApiDtos.EmployeeRequest r) {
        Employee e = required(employees, id, "Funcionário");
        e.update(required(branches, r.branchId(), "Agência"), clean(r.registration()), clean(r.fullName()), clean(r.email()), r.role(), r.active());
        return ApiDtos.EmployeeResponse.from(employees.saveAndFlush(e));
    }
    @Transactional
    public void deleteEmployee(Long id) { employees.delete(required(employees, id, "Funcionário")); employees.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.ServiceTypeResponse> serviceTypes() { return serviceTypes.findAll().stream().map(ApiDtos.ServiceTypeResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.ServiceTypeResponse serviceType(Long id) { return ApiDtos.ServiceTypeResponse.from(required(serviceTypes, id, "Serviço")); }
    @Transactional
    public ApiDtos.ServiceTypeResponse createServiceType(ApiDtos.ServiceTypeRequest r) {
        return ApiDtos.ServiceTypeResponse.from(serviceTypes.saveAndFlush(new ServiceType(clean(r.code()), clean(r.name()), nullableClean(r.description()),
                r.basePrice(), r.estimatedBusinessDays(), r.active())));
    }
    @Transactional
    public ApiDtos.ServiceTypeResponse updateServiceType(Long id, ApiDtos.ServiceTypeRequest r) {
        ServiceType s = required(serviceTypes, id, "Serviço");
        s.update(clean(r.code()), clean(r.name()), nullableClean(r.description()), r.basePrice(), r.estimatedBusinessDays(), r.active());
        return ApiDtos.ServiceTypeResponse.from(serviceTypes.saveAndFlush(s));
    }
    @Transactional
    public void deleteServiceType(Long id) { serviceTypes.delete(required(serviceTypes, id, "Serviço")); serviceTypes.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.ShipmentResponse> shipments() { return shipments.findAll().stream().map(ApiDtos.ShipmentResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.ShipmentResponse shipment(Long id) { return ApiDtos.ShipmentResponse.from(required(shipments, id, "Remessa")); }
    @Transactional
    public ApiDtos.ShipmentResponse createShipment(ApiDtos.ShipmentRequest r) {
        ShipmentStatus status = r.status() == null ? ShipmentStatus.POSTED : r.status();
        if (status != ShipmentStatus.POSTED) {
            throw new IllegalArgumentException("Uma nova remessa deve iniciar com o status POSTED.");
        }
        Shipment shipment = new Shipment(clean(r.trackingCode()).toUpperCase(), required(addresses, r.senderAddressId(), "Endereço de remetente"),
                required(addresses, r.recipientAddressId(), "Endereço de destinatário"), operationalService(r.serviceTypeId()),
                operationalBranch(r.originBranchId()), operationalBranch(r.destinationBranchId()), status, r.declaredValue(), r.weightGrams(), r.expectedDeliveryDate());
        Shipment saved = shipments.saveAndFlush(shipment);
        events.saveAndFlush(new TrackingEvent(saved, status, saved.getOriginBranch().getCity() + "/" + saved.getOriginBranch().getState(),
                "Objeto postado e recebido no sistema.", LocalDateTime.now()));
        return ApiDtos.ShipmentResponse.from(saved);
    }
    @Transactional
    public ApiDtos.ShipmentResponse updateShipment(Long id, ApiDtos.ShipmentRequest r) {
        Shipment s = required(shipments, id, "Remessa");
        ShipmentStatus status = r.status() == null ? s.getStatus() : r.status();
        boolean statusChanged = status != s.getStatus();
        if (statusChanged) validateTransition(s.getStatus(), status);
        s.update(clean(r.trackingCode()).toUpperCase(), required(addresses, r.senderAddressId(), "Endereço de remetente"),
                required(addresses, r.recipientAddressId(), "Endereço de destinatário"), operationalService(r.serviceTypeId()),
                operationalBranch(r.originBranchId()), operationalBranch(r.destinationBranchId()), status, r.declaredValue(), r.weightGrams(), r.expectedDeliveryDate());
        Shipment saved = shipments.saveAndFlush(s);
        if (statusChanged) {
            events.saveAndFlush(new TrackingEvent(saved, status, saved.getOriginBranch().getCity() + "/" + saved.getOriginBranch().getState(),
                    "Status da remessa atualizado.", LocalDateTime.now()));
        }
        return ApiDtos.ShipmentResponse.from(saved);
    }
    @Transactional
    public void deleteShipment(Long id) { shipments.delete(required(shipments, id, "Remessa")); shipments.flush(); }

    @Transactional(readOnly = true)
    public List<ApiDtos.TrackingEventResponse> trackingEvents() { return events.findAll().stream().map(ApiDtos.TrackingEventResponse::from).toList(); }
    @Transactional(readOnly = true)
    public ApiDtos.TrackingEventResponse trackingEvent(Long id) { return ApiDtos.TrackingEventResponse.from(required(events, id, "Evento de rastreio")); }
    @Transactional
    public ApiDtos.TrackingEventResponse createTrackingEvent(ApiDtos.TrackingEventRequest r) {
        Shipment shipment = required(shipments, r.shipmentId(), "Remessa");
        List<TrackingEvent> history = eventHistory(shipment.getId());
        if (!history.isEmpty() && r.occurredAt().isBefore(history.getLast().getOccurredAt())) {
            throw new IllegalArgumentException("O evento não pode ser anterior ao último evento de rastreio.");
        }
        validateTransition(shipment.getStatus(), r.status());
        TrackingEvent saved = events.saveAndFlush(new TrackingEvent(shipment, r.status(), clean(r.location()), clean(r.description()), r.occurredAt()));
        synchronizeShipmentStatus(shipment);
        return ApiDtos.TrackingEventResponse.from(saved);
    }
    @Transactional
    public ApiDtos.TrackingEventResponse updateTrackingEvent(Long id, ApiDtos.TrackingEventRequest r) {
        TrackingEvent event = required(events, id, "Evento de rastreio");
        Shipment previousShipment = event.getShipment();
        Shipment shipment = required(shipments, r.shipmentId(), "Remessa");
        event.update(shipment, r.status(), clean(r.location()), clean(r.description()), r.occurredAt());
        TrackingEvent saved = events.saveAndFlush(event);
        validateTrackingHistory(previousShipment);
        if (!previousShipment.getId().equals(shipment.getId())) validateTrackingHistory(shipment);
        synchronizeShipmentStatus(previousShipment);
        if (!previousShipment.getId().equals(shipment.getId())) synchronizeShipmentStatus(shipment);
        return ApiDtos.TrackingEventResponse.from(saved);
    }
    @Transactional
    public void deleteTrackingEvent(Long id) {
        TrackingEvent event = required(events, id, "Evento de rastreio");
        Shipment shipment = event.getShipment();
        events.delete(event);
        events.flush();
        validateTrackingHistory(shipment);
        synchronizeShipmentStatus(shipment);
    }
    @Transactional(readOnly = true)
    public ApiDtos.TrackingResponse tracking(String code) {
        Shipment shipment = shipments.findByTrackingCode(code.trim().toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Não há remessa para o código de rastreio informado."));
        return new ApiDtos.TrackingResponse(ApiDtos.ShipmentResponse.from(shipment),
                eventHistory(shipment.getId()).stream().map(ApiDtos.TrackingEventResponse::from).toList());
    }

    private Customer customerOrNull(Long id) { return id == null ? null : required(customers, id, "Cliente"); }
    private ServiceType operationalService(Long id) {
        ServiceType service = required(serviceTypes, id, "Serviço");
        if (!service.isActive()) throw new IllegalArgumentException("O serviço informado está inativo.");
        return service;
    }
    private PostalBranch operationalBranch(Long id) {
        PostalBranch branch = required(branches, id, "Agência");
        if (!branch.isActive()) throw new IllegalArgumentException("A agência informada está inativa.");
        return branch;
    }
    private List<TrackingEvent> eventHistory(Long shipmentId) {
        return events.findByShipmentIdOrderByOccurredAtAscIdAsc(shipmentId);
    }
    private void synchronizeShipmentStatus(Shipment shipment) {
        List<TrackingEvent> history = eventHistory(shipment.getId());
        ShipmentStatus currentStatus = history.isEmpty() ? ShipmentStatus.POSTED : history.getLast().getStatus();
        if (shipment.getStatus() != currentStatus) {
            shipment.updateStatus(currentStatus);
            shipments.saveAndFlush(shipment);
        }
    }
    private void validateTrackingHistory(Shipment shipment) {
        ShipmentStatus previous = null;
        for (TrackingEvent event : eventHistory(shipment.getId())) {
            if (previous == null) {
                if (event.getStatus() != ShipmentStatus.POSTED) {
                    throw new IllegalArgumentException("O primeiro evento de uma remessa deve ter o status POSTED.");
                }
            } else {
                validateTransition(previous, event.getStatus());
            }
            previous = event.getStatus();
        }
    }
    private void validateTransition(ShipmentStatus current, ShipmentStatus next) {
        if (current == next) return;
        boolean valid = switch (current) {
            case POSTED -> next == ShipmentStatus.IN_TRANSIT || next == ShipmentStatus.RETURNED || next == ShipmentStatus.CANCELLED;
            case IN_TRANSIT -> next == ShipmentStatus.OUT_FOR_DELIVERY || next == ShipmentStatus.RETURNED || next == ShipmentStatus.CANCELLED;
            case OUT_FOR_DELIVERY -> next == ShipmentStatus.DELIVERED || next == ShipmentStatus.RETURNED;
            case DELIVERED, RETURNED, CANCELLED -> false;
        };
        if (!valid) {
            throw new IllegalArgumentException("Transição de status inválida: " + current + " para " + next + ".");
        }
    }
    private <T> T required(JpaRepository<T, Long> repository, Long id, String resource) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(resource, id));
    }
    private String clean(String value) { return value.trim(); }
    private String nullableClean(String value) { return value == null ? null : value.trim(); }
    private String upper(String value) { return value.trim().toUpperCase(); }
}