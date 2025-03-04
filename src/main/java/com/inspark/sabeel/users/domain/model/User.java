package com.inspark.sabeel.users.domain.model;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.util.StringUtils.capitalize;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class User extends AbstractAuditingModel {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private String phoneNumber;
    private String secondaryPhoneNumber;
    private String profilePicture;
    private Locale locale;
    private Gender gender;
    private Location location;
    private LocalDate dateOfBirth;
    private NotificationPreference notificationPreference;
    private MaritalState maritalStatus;
    private String villageName;
    private String streetName;

    public String getFullName() {
        return capitalize(firstName) + " " + capitalize(lastName);
    }
}
