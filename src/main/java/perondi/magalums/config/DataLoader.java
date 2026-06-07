package perondi.magalums.config;

import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import perondi.magalums.entity.Channel;
import perondi.magalums.entity.ChannelType;
import perondi.magalums.entity.Status;
import perondi.magalums.entity.StatusType;
import perondi.magalums.repository.ChannelRepository;
import perondi.magalums.repository.StatusRepository;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final ChannelRepository channelRepository;
    private final StatusRepository statusRepository;

    public DataLoader(ChannelRepository channelRepository, StatusRepository statusRepository) {
        this.channelRepository = channelRepository;
        this.statusRepository = statusRepository;
    }

    @Override
    public void run(String... args) {
        Arrays.stream(ChannelType.values())
                .map(type -> new Channel(type.getId(), type.getDescription(), type))
                .forEach(channelRepository::save);

        Arrays.stream(StatusType.values())
                .map(type -> new Status(type.getId(), type.getDescription(), type))
                .forEach(statusRepository::save);
    }
}
