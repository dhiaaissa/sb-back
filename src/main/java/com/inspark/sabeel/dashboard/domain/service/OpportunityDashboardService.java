package com.inspark.sabeel.dashboard.domain.service;

import com.inspark.sabeel.dashboard.domain.model.OpportunitiesByCity;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OpportunityDashboardService {

    private final JobOfferRepository jobOfferRepository;
    private final TrainingRepository trainingRepository;

    public OpportunitiesByCity getCountByCity() {
        Map<String, Long> jobOffersByCity = jobOfferRepository.countByLocationCity().stream()
                .collect(Collectors.toMap(
                        r -> (String) r[0], r -> (Long) r[1], (existing, replacement) -> existing, LinkedHashMap::new));

        Map<String, Long> trainingsByCity = trainingRepository.countByLocationCity().stream()
                .collect(Collectors.toMap(
                        r -> (String) r[0], r -> (Long) r[1], (existing, replacement) -> existing, LinkedHashMap::new));

        // Combine all city names
        Set<String> allCities = new LinkedHashSet<>();
        allCities.addAll(jobOffersByCity.keySet());
        allCities.addAll(trainingsByCity.keySet());
        List<String> cities = new ArrayList<>(allCities);

        // Create count lists matching the city order
        List<Integer> jobOfferCounts = cities.stream()
                .map(city -> jobOffersByCity.getOrDefault(city, 0L).intValue())
                .collect(Collectors.toList());

        List<Integer> trainingCounts = cities.stream()
                .map(city -> trainingsByCity.getOrDefault(city, 0L).intValue())
                .collect(Collectors.toList());

        return new OpportunitiesByCity(
                cities, new OpportunitiesByCity.OpportunitiesCount(jobOfferCounts, trainingCounts));
    }

    public Long getJobOffersCount() {
        return jobOfferRepository.count();
    }

    public Long getTrainingsCount() {
        return trainingRepository.count();
    }

    public List<Object[]> getJobOffersByCity() {
        return jobOfferRepository.countByLocationCity();
    }

    public List<Object[]> getTrainingsByCity() {
        return trainingRepository.countByLocationCity();
    }
}
