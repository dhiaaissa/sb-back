package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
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
    private String city;
    private String address;
    private String offeredServices;
    private String organizer;
    private String link;
    private LocalDate date;
}
