package perondi.magalums.controller.dto;

import perondi.magalums.entity.Channel;
import perondi.magalums.entity.ChannelType;
import perondi.magalums.entity.Notification;

import java.time.LocalDateTime;

public record SchedulerNotificationDto(LocalDateTime dateTime,
                                       String destination,
                                       String message,
                                       ChannelType channel) {

    public Notification toNotification(Channel channelEntity) {
        Notification notification = new Notification();
        notification.setTimestamp(dateTime);
        notification.setDestination(destination);
        notification.setMessage(message);
        notification.setChannel(channelEntity);
        return notification;
    }
}
