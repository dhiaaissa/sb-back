package com.inspark.sabeel.notification.domain.service;

import com.inspark.sabeel.notification.domain.model.Notification;
import com.inspark.sabeel.notification.infrastructure.rabbitmq.RabbitMQConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationnService {
	private final AmqpTemplate amqpTemplate;

	public NotificationnService(AmqpTemplate amqpTemplate)
	{
		this.amqpTemplate = amqpTemplate;
	}

	public void sendNotification(Notification notification) {
		log.info("Envoi de notification à RabbitMQ : {}", notification	);
		amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY, notification);
	}

}
