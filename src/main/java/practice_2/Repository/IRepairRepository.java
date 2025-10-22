package practice_2.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import practice_2.Domain.Repair;

import java.util.Optional;


@Repository
public interface IRepairRepository extends JpaRepository<Repair, Long> {

    public Page<Repair> findAllByActiveTrue(Pageable pageable);

    public Optional<Repair> findByIdAndActiveTrue(Long id);
}
