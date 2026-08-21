package br.com.correios.repository;

import br.com.correios.domain.PickupRequest;
import br.com.correios.domain.PickupStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {
    List<PickupRequest> findByStatusOrderByScheduledDateAscIdAsc(PickupStatus status);
}