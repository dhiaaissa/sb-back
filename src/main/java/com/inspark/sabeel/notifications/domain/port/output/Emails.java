package com.inspark.sabeel.notifications.domain.port.output;

import com.inspark.sabeel.notifications.domain.enums.EmailType;
import jakarta.mail.MessagingException;
import java.util.Map;
import org.springframework.scheduling.annotation.Async;

public interface Emails {
  @Async
  void sendEmail(String to, EmailType emailType, Map<String, Object> properties)
      throws MessagingException;
}
