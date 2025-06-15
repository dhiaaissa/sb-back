package com.inspark.sabeel.notifications.infrastructure.controller;

import static com.inspark.sabeel.config.RabbitmqConfig.NOTIFICATION_QUEUE;

import com.inspark.sabeel.notifications.domain.enums.NotificationType;
import com.inspark.sabeel.notifications.domain.model.Notification;
import com.inspark.sabeel.notifications.domain.port.input.NotificationUseCases;
import com.inspark.sabeel.notifications.infrastructure.mapper.NotificationMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/test/notifications")
@RequiredArgsConstructor
public class TestNotificationsController {

  private final NotificationUseCases notificationsUseCases;
  private final NotificationMapper notificationMapper;
  private final RabbitTemplate rabbitTemplate;

  @PostMapping("/test-create-and-send")
  @Operation(
      summary = "Test notification creation and sending",
      description = "Creates a notification and sends it to a specified user.")
  @ApiResponses(
      value = {
        @ApiResponse(
            responseCode = "201",
            description = "Notification created and sent successfully",
            content =
                @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Notification.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content),
        @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content)
      })
  public ResponseEntity<Notification> testCreateAndSendNotification(
      @RequestParam UUID userId,
      @RequestParam NotificationType type,
      @RequestBody Map<String, Object> data) {
    Notification notification =
        Notification.builder().userId(userId).type(type).data(data).isRead(false).build();

    Notification createdNotification = notificationsUseCases.createNotification(notification);

    notificationsUseCases.notifyUsersWithWsNotification(data, type, List.of(userId));
    this.rabbitTemplate.convertAndSend(NOTIFICATION_QUEUE, "test");

    return new ResponseEntity<>(createdNotification, HttpStatus.CREATED);
  }

  @RabbitListener(queues = NOTIFICATION_QUEUE)
  public void receiveNotification(String notification) {
    System.out.println("Received notification: " + notification);
  }
}
