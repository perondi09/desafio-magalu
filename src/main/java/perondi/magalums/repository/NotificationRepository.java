package perondi.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import perondi.magalums.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
