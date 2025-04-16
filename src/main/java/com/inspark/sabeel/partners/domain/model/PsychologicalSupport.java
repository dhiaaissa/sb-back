package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.PsychologicalSupportTag;
import com.inspark.sabeel.shared.entity.Location;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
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
    private String resourceCity;
    private String responsible;
    private String target;
    private LocalDate date;
    private int duration;
    private Location location;
    private Set<PsychologicalSupportTag> tags = new HashSet<>();
}
