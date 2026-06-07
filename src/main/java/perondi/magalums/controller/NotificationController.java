package perondi.magalums.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import perondi.magalums.controller.dto.SchedulerNotificationDto;
import perondi.magalums.entity.Notification;
import perondi.magalums.service.NotificationService;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<Void> schedulerNotification(@RequestBody SchedulerNotificationDto dto) {
        notificationService.schedulerNotification(dto);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/{notification_id}")
    public ResponseEntity<Notification> getNotifications(@PathVariable long notification_id) {
        var notification = notificationService.findById(notification_id);

        if (notification.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(notification.get());
    }

    @DeleteMapping("/{notification_id}")
    public ResponseEntity<Void> cancelNotification(@PathVariable long notification_id) {
        notificationService.cancelNotification(notification_id);
        return ResponseEntity.noContent().build();
    }

}
