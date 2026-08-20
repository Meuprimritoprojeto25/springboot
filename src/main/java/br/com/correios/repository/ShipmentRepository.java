package br.com.correios.repository;
import br.com.correios.domain.Shipment;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
    Optional<Shipment> findByTrackingCode(String trackingCode);
}