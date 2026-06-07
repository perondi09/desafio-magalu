package perondi.magalums.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import perondi.magalums.controller.dto.SchedulerNotificationDto;
import perondi.magalums.entity.Channel;
import perondi.magalums.entity.Notification;
import perondi.magalums.entity.Status;
import perondi.magalums.entity.StatusType;
import perondi.magalums.repository.ChannelRepository;
import perondi.magalums.repository.NotificationRepository;
import perondi.magalums.repository.StatusRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Consumer;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationRepository notificationRepository;
    private final ChannelRepository channelRepository;
    private final StatusRepository statusRepository;

    public NotificationService(NotificationRepository notificationRepository,
                               ChannelRepository channelRepository,
                               StatusRepository statusRepository) {
        this.notificationRepository = notificationRepository;
        this.channelRepository = channelRepository;
        this.statusRepository = statusRepository;
    }

    public void schedulerNotification(SchedulerNotificationDto dto){
        logger.info("Criando notificação com timestamp: {}", dto.dateTime());
        Channel channel = channelRepository.findById(dto.channel().getId()).orElse(null);
        Status status = statusRepository.findById(StatusType.PENDING.getId()).orElse(null);

        var notification = dto.toNotification(channel);
        notification.setStatus(status);

        notificationRepository.save(notification);
        logger.info("Notificação criada com ID: {}", notification.getNotification_id());
    }

    public Optional<Notification> findById(long notification_id) {
        return notificationRepository.findById(notification_id);
    }

    public void cancelNotification(long notification_id) {
        var notification = findById(notification_id);

        if (notification.isPresent()) {
            Status canceledStatus = statusRepository.findById(StatusType.CANCELED.getId()).orElse(null);
            notification.get().setStatus(canceledStatus);
            notificationRepository.save(notification.get());
        }
    }

    public void checkAndSend(LocalDateTime dateTime) {
        logger.info("Iniciando checkAndSend com dateTime: {}", dateTime);

        var notifications = notificationRepository.findAll().stream()
                .filter(n -> {
                    boolean isPending = n.getStatus() != null && n.getStatus().getType() == StatusType.PENDING;
                    boolean isError = n.getStatus() != null && n.getStatus().getType() == StatusType.ERROR;
                    boolean isBeforeOrEqual = n.getTimestamp() != null &&
                            (n.getTimestamp().isBefore(dateTime) || n.getTimestamp().equals(dateTime));

                    logger.debug("Notificação {}: isPending={}, isError={}, isBeforeOrEqual={}, timestamp={}",
                            n.getNotification_id(), isPending, isError, isBeforeOrEqual, n.getTimestamp());

                    return (isPending || isError) && isBeforeOrEqual;
                })
                .toList();

        logger.info("Total de notificações para enviar: {}", notifications.size());
        notifications.forEach(sendNotification());
    }

    private Consumer<Notification> sendNotification() {
        return n -> {
            logger.info("Enviando notificação ID: {}, destination: {}", n.getNotification_id(), n.getDestination());

            // TODO - REALIZAR O ENVIO DA NOTIFICACAO
            Status successStatus = statusRepository.findById(StatusType.SUCCESS.getId()).orElse(null);
            n.setStatus(successStatus);
            notificationRepository.save(n);

            logger.info("Notificação ID: {} atualizada para SUCCESS", n.getNotification_id());
        };
    }
}
