package perondi.magalums.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import perondi.magalums.entity.Channel;

public interface ChannelRepository extends JpaRepository<Channel, Long> {
}
