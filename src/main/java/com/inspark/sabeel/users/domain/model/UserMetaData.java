package com.inspark.sabeel.users.domain.model;

import java.util.List;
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
public class UserMetaData extends User {
    private double profilingProgress;
    private List<String> missingFields;
    private List<String> filledFields;
}
