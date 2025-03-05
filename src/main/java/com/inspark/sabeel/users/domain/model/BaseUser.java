package com.inspark.sabeel.users.domain.model;

import static org.springframework.util.StringUtils.capitalize;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import java.util.UUID;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class BaseUser extends AbstractAuditingModel {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String phoneNumber;
    private String profilePicture;
    private Locale locale;
    private NotificationPreference notificationPreference;

    public String getFullName() {
        return capitalize(firstName) + " " + capitalize(lastName);
    }
}
