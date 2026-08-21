package br.com.correios.repository;
import br.com.correios.domain.TrackingEvent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TrackingEventRepository extends JpaRepository<TrackingEvent, Long> {
    List<TrackingEvent> findByShipmentIdOrderByOccurredAtAscIdAsc(Long shipmentId);
}