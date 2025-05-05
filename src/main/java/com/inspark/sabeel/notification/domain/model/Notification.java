package com.inspark.sabeel.notification.domain.model;

import com.inspark.sabeel.notification.domain.enums.NotificationType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Notification extends AbstractAuditingModel implements Serializable {
	private UUID id;
	private NotificationType type;
	private Map<String, Object> data;
	private UUID userId;
	private Boolean isRead;
	private static final long serialVersionUID = 1L;


}
