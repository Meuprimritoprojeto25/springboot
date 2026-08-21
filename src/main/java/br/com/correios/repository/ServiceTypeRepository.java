package br.com.correios.repository;
import br.com.correios.domain.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ServiceTypeRepository extends JpaRepository<ServiceType, Long> {}