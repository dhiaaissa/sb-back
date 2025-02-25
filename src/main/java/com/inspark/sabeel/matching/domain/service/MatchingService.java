package com.inspark.sabeel.matching.domain.service;

import com.inspark.sabeel.users.domain.model.User;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MatchingService<T> {

  /**
   * Generic recommendation method
   *
   * @param user The user profile
   * @param items The list of items (jobs, courses, housing, etc.)
   * @param scoreThreshold Minimum matching score
   * @return A sorted list of recommended items
   */
  public List<T> getRecommendations(User user, List<T> items, int scoreThreshold) {
    return items.stream()
        .map(item -> calculateGlobalScore(item, user)) // Calculate the global score
        .filter(entry -> entry.getValue() >= scoreThreshold) // Keep only relevant results
        .sorted(Map.Entry.<T, Double>comparingByValue().reversed()) // Sort by score
        .map(Map.Entry::getKey)
        .limit(10) // Take top 10
        .collect(Collectors.toList());
  }

  public AbstractMap.SimpleEntry<T, Double> calculateGlobalScore(T item, User talent) {
    try {
      //      //Get the NLP tokens for the job offer description
      //      List<String> nlpTokens = openNlpUseCases.processText(jobOffer.getDescription(),
      // databaseData);
      //      // Calculate the NLP score
      //      double nlpScore = calculateNlpScore(nlpTokens, talent);
      //  Calculate the total score
      double totalScore = calculateScore(item, talent);
      //  Return the job offer and its total score
      return new AbstractMap.SimpleEntry<>(item, totalScore);
    } catch (Exception e) {
      log.error("Error calculating global score", e);
      return new AbstractMap.SimpleEntry<>(item, 0d);
    }
  }

  private double calculateScore(T item, User talent) {
    double score = 0;
    //
    //    if (hasMatchingSkills(jobOffer, talent)) {
    //      score++;
    //    }
    //
    //    if (hasMatchingGoals(jobOffer, talent)) {
    //      score = score + 0.5;
    //    }
    //
    //    if (hasMatchingWorkMode(jobOffer, talent)) {
    //      score = score + 0.5;
    //    }

    return score;
  }
}
