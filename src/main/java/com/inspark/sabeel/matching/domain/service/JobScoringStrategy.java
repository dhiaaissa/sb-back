package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.users.domain.model.User;
import java.util.List;
import java.util.stream.Collectors;

public class JobScoringStrategy implements ScoringStrategy<Job> {

  @Override
  public double calculateScore(User user, Job job) {
    double score = 0.0;

    //    if (job.getRequiredSkills().stream().anyMatch(user.getSkills()::contains)) score += 30;
    //    if (user.getLocation().equalsIgnoreCase(job.getLocation())) score += 20;
    //    if (!Collections.disjoint(user.getPriorityNeeds(), job.getBenefits())) score += 20;
    //    if (user.getGoals().stream().anyMatch(job.getObjectives()::contains)) score += 15;

    return score;
  }

  public List<Job> findNearbyJobs(User user, List<Job> jobs, double maxDistanceKm) {
    return jobs.stream()
        .filter(
            job ->
                GeoUtils.haversineDistance(
                        user.getLocation().getLatitude(), user.getLocation().getLatitude(),
                        job.getLocation().getLatitude(), job.getLocation().getLongitude())
                    <= maxDistanceKm)
        .collect(Collectors.toList());
  }
}
