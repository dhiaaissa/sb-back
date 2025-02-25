package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.shared.entity.Location;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Job {
  private String title;
  private List<String> requiredSkills;
  private List<String> benefits;
  private List<String> objectives;
  private Location location;
}
