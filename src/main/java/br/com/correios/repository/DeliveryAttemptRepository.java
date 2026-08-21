package br.com.correios.repository;

import br.com.correios.domain.DeliveryAttempt;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryAttemptRepository extends JpaRepository<DeliveryAttempt, Long> {
    List<DeliveryAttempt> findByShipmentIdOrderByAttemptNumberAsc(Long shipmentId);
}