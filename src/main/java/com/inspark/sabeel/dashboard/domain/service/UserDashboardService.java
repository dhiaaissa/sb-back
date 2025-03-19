package com.inspark.sabeel.dashboard.domain.service;

import com.inspark.sabeel.dashboard.domain.model.AudienceStats;
import com.inspark.sabeel.dashboard.domain.model.UsersByCity;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserDashboardService {

    private final UserRepository userRepository;

    public Long getUsersCount() {
        return userRepository.count();
    }

    public List<AudienceStats> getGenderStatistics() {
        List<Object[]> results = userRepository.countByGender();
        long totalUsers = results.stream().mapToLong(r -> (Long) r[1]).sum();
        return processStats(results, totalUsers);
    }

    public UsersByCity getCityStatistics() {
        Map<String, Long> results = userRepository.countByLocationCity().stream()
                .collect(Collectors.toMap(
                        r -> (r[0] == null) ? "Not Specified" : (String) r[0],
                        r -> (Long) r[1],
                        (existing, replacement) -> existing,
                        LinkedHashMap::new));

        // Combine all city names
        Set<String> allCities = new LinkedHashSet<>(results.keySet());
        List<String> cities = new ArrayList<>(allCities);

        // Create count lists matching the city order
        List<Integer> userCounts = cities.stream()
                .map(city -> results.getOrDefault(city, 0L).intValue())
                .collect(Collectors.toList());

        return new UsersByCity(cities, userCounts);
    }

    public List<AudienceStats> getAgeStatistics() {
        List<Object[]> results = userRepository.countByAgeGroups();
        long totalUsers = results.stream().mapToLong(r -> (Long) r[1]).sum();
        return processStats(results, totalUsers);
    }

    //  public Map<String, List<AudienceStats>> getAllStatistics() {
    //    return Map.of(
    //        "gender", getGenderStatistics(),
    //        "city", getCityStatistics(),
    //        "age", getAgeStatistics());
    //  }

    public List<Object[]> getUsersBySkill() {
        return userRepository.countBySkill();
    }

    @Transactional(readOnly = true)
    public List<UserEntity> getUnMatchedUsers() {
        return userRepository.findUsersWithoutMatches();
    }

    private List<AudienceStats> processStats(List<Object[]> results, long totalUsers) {
        return results.stream()
                .map(r -> {
                    Object type = r[0];
                    if (type == null) {
                        type = "Not Specified";
                    }

                    long number = (Long) r[1];
                    double percentage = totalUsers > 0 ? (number * 100.0 / totalUsers) : 0.0;
                    return new AudienceStats(type, String.valueOf(number), String.format("%.2f%%", percentage));
                })
                .toList();
    }

    public List<AudienceStats> getUsersByDiploma() {
        return null;
    }
}
