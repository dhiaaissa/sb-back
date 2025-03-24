package com.inspark.sabeel.dashboard.domain.service;

import com.inspark.sabeel.dashboard.domain.model.DashboardSummary;
import com.inspark.sabeel.dashboard.domain.model.DomainStatistics;
import com.inspark.sabeel.dashboard.domain.model.MatchingStats;
import com.inspark.sabeel.dashboard.domain.model.Statistics;
import com.inspark.sabeel.matching.infrastructure.repository.MatchedJobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CommonDashboardService {

    private final UserRepository userRepository;
    private final PartnerRepository partnerRepository;
    private final JobOfferRepository jobOfferRepository;
    private final TrainingRepository trainingRepository;
    private final MatchedJobOfferRepository matchedJobOfferRepository;

    public DashboardSummary getDashboardSummary() {
        return new DashboardSummary(
                this.jobOfferRepository.count(),
                this.trainingRepository.count(),
                this.userRepository.count(),
                this.partnerRepository.count(),
                this.getMatchingStats());
    }

    public long getNumberOfUsersMatchedWithOpportunities() {
        return matchedJobOfferRepository.countDistinctUsersWithMatches();
    }

    public long getNumberOfExDetaineesWithoutOpportunities() {
        long totalUsers = userRepository.count();
        long usersWithMatches = matchedJobOfferRepository.countDistinctUsersWithMatches();
        return totalUsers - usersWithMatches;
    }

    public double getSuccessRateOfMatches() {
        long numberOfExDetaineesWithOpportunities = getNumberOfUsersMatchedWithOpportunities();
        long numberOfExDetaineesWithoutOpportunities = getNumberOfExDetaineesWithoutOpportunities();
        long totalExDetaineesConsidered =
                numberOfExDetaineesWithOpportunities + numberOfExDetaineesWithoutOpportunities;

        if (totalExDetaineesConsidered == 0) {
            return 0.0;
        }

        return ((double) numberOfExDetaineesWithOpportunities / totalExDetaineesConsidered) * 100;
    }

    public MatchingStats getAllMatchingStats() {
        long usersWithOpportunities = getNumberOfUsersMatchedWithOpportunities();
        long usersWithoutOpportunities = getNumberOfExDetaineesWithoutOpportunities();
        double successRate = Math.round(getSuccessRateOfMatches() * 10.0) / 10.0;

        return new MatchingStats(usersWithOpportunities, usersWithoutOpportunities, successRate);
    }

    public List<DomainStatistics> getMatchedJobOffersByDomain() {
        List<Object[]> results = matchedJobOfferRepository.countMatchedJobOffersByDomain();

        long totalCount = results.stream().mapToLong(result -> (Long) result[1]).sum();

        if (totalCount == 0) {
            return List.of();
        }

        return results.stream()
                .map(result -> {
                    String domain = result[0] == null ? "Not Specified" : (String) result[0];
                    Long count = (Long) result[1];
                    double percentage = Math.round((double) count / totalCount * 1000.0) / 10.0;
                    return new DomainStatistics(domain, count, percentage);
                })
                .collect(Collectors.toList());
    }

    public List<Statistics> getMatchedJobOffersByCity() {
        List<Object[]> results = matchedJobOfferRepository.countByLocationCity();

        long totalCount = results.stream().mapToLong(result -> (Long) result[1]).sum();

        if (totalCount == 0) {
            return List.of();
        }

        return results.stream()
                .map(result -> {
                    String city = (String) result[0];
                    Long count = (Long) result[1];
                    double percentage = Math.round((double) count / totalCount * 1000.0) / 10.0;
                    return new Statistics(city, count, String.valueOf(percentage));
                })
                .collect(Collectors.toList());
    }

    public double getMatchingStats() {
        long totalUsers = this.userRepository.count();
        long matchedUsers = matchedJobOfferRepository.countDistinctUsersWithMatches();
        return (totalUsers == 0) ? 0.0 : ((double) matchedUsers / totalUsers) * 100;
    }
}
