package com.inspark.sabeel.directory.domain.model;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.shared.AbstractAuditingModel;
import com.inspark.sabeel.shared.entity.Location;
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
public class Directory extends AbstractAuditingModel {

    private UUID id;

    private DirectoryType type;

    private String name;

    private String email;

    private Location location;

    private String directoryCity;

    private String phoneNumber;
}
