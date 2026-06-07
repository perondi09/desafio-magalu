package perondi.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import perondi.magalums.entity.Status;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
