package br.com.correios.api;

import br.com.correios.service.PostalService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import br.com.correios.domain.PickupStatus;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Operações postais", description = "CRUD de clientes, endereços, agências, funcionários, serviços, encomendas e eventos de rastreio.")
public class PostalController {
    private final PostalService service;

    public PostalController(PostalService service) {
        this.service = service;
    }

    @GetMapping("/customers") public List<ApiDtos.CustomerResponse> customers() { return service.customers(); }
    @GetMapping("/customers/{id}") public ApiDtos.CustomerResponse customer(@PathVariable Long id) { return service.customer(id); }
    @PostMapping("/customers") public ResponseEntity<ApiDtos.CustomerResponse> createCustomer(@Valid @RequestBody ApiDtos.CustomerRequest request) {
        ApiDtos.CustomerResponse response = service.createCustomer(request); return created("/api/customers/" + response.id(), response);
    }
    @PutMapping("/customers/{id}") public ApiDtos.CustomerResponse updateCustomer(@PathVariable Long id, @Valid @RequestBody ApiDtos.CustomerRequest request) { return service.updateCustomer(id, request); }
    @DeleteMapping("/customers/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteCustomer(@PathVariable Long id) { service.deleteCustomer(id); }

    @GetMapping("/addresses") public List<ApiDtos.AddressResponse> addresses() { return service.addresses(); }
    @GetMapping("/addresses/{id}") public ApiDtos.AddressResponse address(@PathVariable Long id) { return service.address(id); }
    @PostMapping("/addresses") public ResponseEntity<ApiDtos.AddressResponse> createAddress(@Valid @RequestBody ApiDtos.AddressRequest request) {
        ApiDtos.AddressResponse response = service.createAddress(request); return created("/api/addresses/" + response.id(), response);
    }
    @PutMapping("/addresses/{id}") public ApiDtos.AddressResponse updateAddress(@PathVariable Long id, @Valid @RequestBody ApiDtos.AddressRequest request) { return service.updateAddress(id, request); }
    @DeleteMapping("/addresses/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteAddress(@PathVariable Long id) { service.deleteAddress(id); }

    @GetMapping("/branches") public List<ApiDtos.BranchResponse> branches() { return service.branches(); }
    @GetMapping("/branches/{id}") public ApiDtos.BranchResponse branch(@PathVariable Long id) { return service.branch(id); }
    @PostMapping("/branches") public ResponseEntity<ApiDtos.BranchResponse> createBranch(@Valid @RequestBody ApiDtos.BranchRequest request) {
        ApiDtos.BranchResponse response = service.createBranch(request); return created("/api/branches/" + response.id(), response);
    }
    @PutMapping("/branches/{id}") public ApiDtos.BranchResponse updateBranch(@PathVariable Long id, @Valid @RequestBody ApiDtos.BranchRequest request) { return service.updateBranch(id, request); }
    @DeleteMapping("/branches/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteBranch(@PathVariable Long id) { service.deleteBranch(id); }

    @GetMapping("/employees") public List<ApiDtos.EmployeeResponse> employees() { return service.employees(); }
    @GetMapping("/employees/{id}") public ApiDtos.EmployeeResponse employee(@PathVariable Long id) { return service.employee(id); }
    @PostMapping("/employees") public ResponseEntity<ApiDtos.EmployeeResponse> createEmployee(@Valid @RequestBody ApiDtos.EmployeeRequest request) {
        ApiDtos.EmployeeResponse response = service.createEmployee(request); return created("/api/employees/" + response.id(), response);
    }
    @PutMapping("/employees/{id}") public ApiDtos.EmployeeResponse updateEmployee(@PathVariable Long id, @Valid @RequestBody ApiDtos.EmployeeRequest request) { return service.updateEmployee(id, request); }
    @DeleteMapping("/employees/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteEmployee(@PathVariable Long id) { service.deleteEmployee(id); }

    @GetMapping("/service-types") public List<ApiDtos.ServiceTypeResponse> serviceTypes() { return service.serviceTypes(); }
    @GetMapping("/service-types/{id}") public ApiDtos.ServiceTypeResponse serviceType(@PathVariable Long id) { return service.serviceType(id); }
    @PostMapping("/service-types") public ResponseEntity<ApiDtos.ServiceTypeResponse> createServiceType(@Valid @RequestBody ApiDtos.ServiceTypeRequest request) {
        ApiDtos.ServiceTypeResponse response = service.createServiceType(request); return created("/api/service-types/" + response.id(), response);
    }
    @PutMapping("/service-types/{id}") public ApiDtos.ServiceTypeResponse updateServiceType(@PathVariable Long id, @Valid @RequestBody ApiDtos.ServiceTypeRequest request) { return service.updateServiceType(id, request); }
    @DeleteMapping("/service-types/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteServiceType(@PathVariable Long id) { service.deleteServiceType(id); }

    @GetMapping("/shipments") public List<ApiDtos.ShipmentResponse> shipments(@RequestParam(required = false) String trackingCode,
                                                                                @RequestParam(required = false) br.com.correios.domain.ShipmentStatus status) {
        return service.shipments(trackingCode, status);
    }
    @GetMapping("/shipments/tracking/{code}") public ApiDtos.TrackingResponse tracking(@PathVariable String code) { return service.tracking(code); }
    @GetMapping("/shipments/{id}") public ApiDtos.ShipmentResponse shipment(@PathVariable Long id) { return service.shipment(id); }
    @PostMapping("/shipments") public ResponseEntity<ApiDtos.ShipmentResponse> createShipment(@Valid @RequestBody ApiDtos.ShipmentRequest request) {
        ApiDtos.ShipmentResponse response = service.createShipment(request); return created("/api/shipments/" + response.id(), response);
    }
    @PutMapping("/shipments/{id}") public ApiDtos.ShipmentResponse updateShipment(@PathVariable Long id, @Valid @RequestBody ApiDtos.ShipmentRequest request) { return service.updateShipment(id, request); }
    @DeleteMapping("/shipments/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteShipment(@PathVariable Long id) { service.deleteShipment(id); }

    @GetMapping("/tracking-events") public List<ApiDtos.TrackingEventResponse> trackingEvents() { return service.trackingEvents(); }
    @GetMapping("/tracking-events/{id}") public ApiDtos.TrackingEventResponse trackingEvent(@PathVariable Long id) { return service.trackingEvent(id); }
    @PostMapping("/tracking-events") public ResponseEntity<ApiDtos.TrackingEventResponse> createTrackingEvent(@Valid @RequestBody ApiDtos.TrackingEventRequest request) {
        ApiDtos.TrackingEventResponse response = service.createTrackingEvent(request); return created("/api/tracking-events/" + response.id(), response);
    }
    @PutMapping("/tracking-events/{id}") public ApiDtos.TrackingEventResponse updateTrackingEvent(@PathVariable Long id, @Valid @RequestBody ApiDtos.TrackingEventRequest request) { return service.updateTrackingEvent(id, request); }
    @DeleteMapping("/tracking-events/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteTrackingEvent(@PathVariable Long id) { service.deleteTrackingEvent(id); }

    @GetMapping("/pickup-requests")
    public List<ApiDtos.PickupRequestResponse> pickupRequests(@RequestParam(required = false) PickupStatus status) {
        return service.pickupRequests(status);
    }
    @GetMapping("/pickup-requests/{id}") public ApiDtos.PickupRequestResponse pickupRequest(@PathVariable Long id) { return service.pickupRequest(id); }
    @PostMapping("/pickup-requests") public ResponseEntity<ApiDtos.PickupRequestResponse> createPickupRequest(@Valid @RequestBody ApiDtos.PickupRequestRequest request) {
        ApiDtos.PickupRequestResponse response = service.createPickupRequest(request); return created("/api/pickup-requests/" + response.id(), response);
    }
    @PutMapping("/pickup-requests/{id}") public ApiDtos.PickupRequestResponse updatePickupRequest(@PathVariable Long id, @Valid @RequestBody ApiDtos.PickupRequestRequest request) {
        return service.updatePickupRequest(id, request);
    }
    @PatchMapping("/pickup-requests/{id}/status") public ApiDtos.PickupRequestResponse updatePickupStatus(@PathVariable Long id, @Valid @RequestBody ApiDtos.PickupStatusRequest request) {
        return service.updatePickupStatus(id, request);
    }
    @DeleteMapping("/pickup-requests/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deletePickupRequest(@PathVariable Long id) { service.deletePickupRequest(id); }

    @GetMapping("/delivery-attempts") public List<ApiDtos.DeliveryAttemptResponse> deliveryAttempts(@RequestParam(required = false) Long shipmentId) {
        return service.deliveryAttempts(shipmentId);
    }
    @GetMapping("/delivery-attempts/{id}") public ApiDtos.DeliveryAttemptResponse deliveryAttempt(@PathVariable Long id) { return service.deliveryAttempt(id); }
    @PostMapping("/delivery-attempts") public ResponseEntity<ApiDtos.DeliveryAttemptResponse> createDeliveryAttempt(@Valid @RequestBody ApiDtos.DeliveryAttemptRequest request) {
        ApiDtos.DeliveryAttemptResponse response = service.createDeliveryAttempt(request); return created("/api/delivery-attempts/" + response.id(), response);
    }
    @PutMapping("/delivery-attempts/{id}") public ApiDtos.DeliveryAttemptResponse updateDeliveryAttempt(@PathVariable Long id, @Valid @RequestBody ApiDtos.DeliveryAttemptRequest request) {
        return service.updateDeliveryAttempt(id, request);
    }
    @DeleteMapping("/delivery-attempts/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteDeliveryAttempt(@PathVariable Long id) { service.deleteDeliveryAttempt(id); }

    @PostMapping("/quotes") public ApiDtos.QuoteResponse quote(@Valid @RequestBody ApiDtos.QuoteRequest request) { return service.quote(request); }
    @GetMapping("/operations/dashboard") public ApiDtos.OperationsDashboardResponse operationsDashboard() { return service.operationsDashboard(); }

    private <T> ResponseEntity<T> created(String location, T body) {
        return ResponseEntity.created(URI.create(location)).body(body);
    }
}