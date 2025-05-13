package com.inspark.sabeel.partners.domain.model;

import com.inspark.sabeel.shared.AbstractAuditingModel;
import java.util.UUID;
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
public class Resource extends AbstractAuditingModel {
    private UUID id;
    private String name;
    private String link;
    private Partner partner;
	private Boolean isFavorite ;
	private Integer score;
}
