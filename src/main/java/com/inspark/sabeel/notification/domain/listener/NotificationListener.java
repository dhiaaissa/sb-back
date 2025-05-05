package com.inspark.sabeel.notification.domain.listener;

import com.azure.json.implementation.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inspark.sabeel.notification.domain.model.Notification;
import com.inspark.sabeel.notification.infrastructure.rabbitmq.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationListener {
	private final SimpMessagingTemplate messagingTemplate;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	public NotificationListener(SimpMessagingTemplate messagingTemplate) {
		this.messagingTemplate = messagingTemplate;
	}

	@RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
	public void receiveNotification(Notification notification) {
		try {
			log.info("Notification reçue : {}", objectMapper.writeValueAsString(notification));
		} catch (com.fasterxml.jackson.core.JsonProcessingException e) {
			log.error("Erreur lors de la sérialisation de la notification : {}", e.getMessage(), e);
		}
		messagingTemplate.convertAndSend("/topic/notifications"+ notification.getUserId(), notification);
	}
}
