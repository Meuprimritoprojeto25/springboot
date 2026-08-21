package br.com.correios.repository;
import br.com.correios.domain.PostalBranch;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PostalBranchRepository extends JpaRepository<PostalBranch, Long> {}