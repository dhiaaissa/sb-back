package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.resources.PsychologicalSupportType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class PsychologicalSupport extends Resource {
    private PsychologicalSupportType type;
    private String city;
    // If the type is "Directory", the following fields are required
    private String offeredServices;
    private String target;
    private String accessMode;
    // otherwise, the following fields are required
    private String trackingType;
    private String duration;
    private String responsible;
}
