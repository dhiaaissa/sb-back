package com.inspark.sabeel.users.domain.model;

import com.inspark.sabeel.partners.domain.model.FinancialSupport;
import com.inspark.sabeel.partners.domain.model.PsychologicalSupport;
import com.inspark.sabeel.partners.domain.model.Skill;
import com.inspark.sabeel.partners.domain.model.SocialSupport;
import com.inspark.sabeel.shared.entity.Location;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
public class User extends BaseUser {

    private String secondaryPhoneNumber;
    private Gender gender;
    private Location location;
    private LocalDate dateOfBirth;
    private MaritalState maritalStatus;
    private String villageName;
    private Set<Skill> skills;
	private List<FinancialSupport> financialSupports;
	private List<SocialSupport> socialSupports;
	private List<PsychologicalSupport> psychologicalSupports;

	public void addFinancialSupport (FinancialSupport financialSupport) {
		if(financialSupports == null) {
			financialSupports =new ArrayList<>();
		}
		financialSupports.add(financialSupport);
	}
	public void removeFinancialSupport (FinancialSupport financialSupport) {
		if(financialSupports != null) {
			financialSupports.remove(financialSupport);
		}
	}
}
