package com.inspark.sabeel.psychologist.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Psychologist extends AbstractAuditingModel {

    private UUID id;

    private String firstName;

    private String lastName;

    private String email;

    private String address;

    private String phoneNumber;
}
