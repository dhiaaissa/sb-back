package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.shared.entity.Location;
import java.time.LocalDate;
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
public class SocialSupport extends Resource {
    private SocialSupportType type;
    private String description;
    private String resourceCity;
    private String offeredServices;
    private String organizer;
    private Location location;
    private LocalDate date;
}
