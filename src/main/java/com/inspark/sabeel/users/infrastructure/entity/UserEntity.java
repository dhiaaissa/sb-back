package com.inspark.sabeel.users.infrastructure.entity;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.shared.AbstractAuditingEntity;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import com.inspark.sabeel.users.domain.enums.NotificationPreference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

import static jakarta.persistence.EnumType.STRING;
import static org.springframework.util.StringUtils.capitalize;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "users")
public class UserEntity extends AbstractAuditingEntity {

    @Id
    private UUID id;

    @Column(name = "firstName", nullable = false)
    private String firstName;

    @Column(name = "lastName", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phoneNumber")
    private String phoneNumber;

    @Column(name = "secondary_phone_number")
    private String secondaryPhoneNumber;

    @Column(name = "profilePicture")
    private String profilePicture;

    @Column(name = "locale")
    @Enumerated(STRING)
    private Locale locale;

    @Column(name = "gender")
    @Enumerated(STRING)
    private Gender gender;

    @Column(name = "notification_preference")
    @Enumerated(STRING)
    private NotificationPreference notificationPreference;

    @Column(name = "dateOfBirth")
    private LocalDate dateOfBirth;

    @Column(name = "address")
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "marital_status")
    private MaritalState maritalStatus;

    @Column(name = "village_name")
    private String villageName;

    @Column(name = "street_name")
    private String streetName;

    public String getFullName() {
        return capitalize(firstName) + " " + capitalize(lastName);
    }

    @PrePersist
    @PreUpdate
    public void setEmailToLowerCase() {
        this.email = this.email.toLowerCase();
    }


}
