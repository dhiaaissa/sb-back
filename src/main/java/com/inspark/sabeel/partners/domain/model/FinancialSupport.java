package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import java.time.LocalDate;
import java.util.List;

import com.inspark.sabeel.users.domain.model.User;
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
public class FinancialSupport extends Resource {
    private FinancialSupportType type;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
	private List<User> users;
}
