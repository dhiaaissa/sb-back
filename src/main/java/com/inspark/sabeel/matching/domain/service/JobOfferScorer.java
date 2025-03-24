package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.partners.domain.model.JobOffer;
import com.inspark.sabeel.profilling.domain.model.Education;
import com.inspark.sabeel.profilling.domain.model.WorkExperience;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.model.User;
import java.util.ArrayList;
import java.util.List;

public class JobOfferScorer {

    //  weights for each criterion
    private static final int LOCATION_WEIGHT = 60;
    private static final int WORK_EXPERIENCE_WEIGHT = 20;
    private static final int TARGET_AUDIENCE_WEIGHT = 10;
    private static final int EDUCATION_WEIGHT = 10;

    public static ScoringResult calculateScore(
            JobOffer jobOffer, User user, WorkExperience workExperience, Education education) {
        int score = 0;
        List<String> matchingCriteria = new ArrayList<>();
        List<String> missingUserData = new ArrayList<>();

        if (user.getLocation() == null) {
            missingUserData.add("location");
        } else {

            matchingCriteria.add("location");
            score += LOCATION_WEIGHT;
        }

        if (education != null && education.getTypeOfEducation() != null) {
            if (education.getTypeOfEducation().equals(jobOffer.getRequiredDiploma())) {
                matchingCriteria.add("diploma");
                score += EDUCATION_WEIGHT;
            }
        } else {
            missingUserData.add("diploma");
        }

        if (workExperience == null) {
            missingUserData.add("work_experience");
        } else if (jobOffer.getDomain().equals(workExperience.getWorkCategory())) {
            matchingCriteria.add("work_experience");
            score += WORK_EXPERIENCE_WEIGHT;
        }

        switch (jobOffer.getTargetAudience()) {
            case BOTH -> {
                matchingCriteria.add("target_audience");
                score += TARGET_AUDIENCE_WEIGHT;
            }
            case MALE -> {
                if (user.getGender() == Gender.MALE) {
                    matchingCriteria.add("target_audience");
                    score += TARGET_AUDIENCE_WEIGHT;
                } else {
                    missingUserData.add("gender");
                }
            }
            case FEMALE -> {
                if (user.getGender() == Gender.FEMALE) {
                    matchingCriteria.add("target_audience");
                    score += TARGET_AUDIENCE_WEIGHT;
                } else {
                    missingUserData.add("gender");
                }
            }
        }

        return new ScoringResult(score, matchingCriteria, missingUserData);
    }

    // Helper method to calculate the location score based on distance
    //  private static int calculateLocationScore(double distanceInKm, int searchDistanceInKm) {
    //
    //    double normalizedScore = Math.max(0, 1 - (distanceInKm / searchDistanceInKm));
    //
    //    // Calculate the final score by applying the location weight
    //
    //    return (int) Math.round(normalizedScore * LOCATION_WEIGHT);
    //  }

    public record ScoringResult(int score, List<String> matchingCriteria, List<String> missingUserData) {}
}
