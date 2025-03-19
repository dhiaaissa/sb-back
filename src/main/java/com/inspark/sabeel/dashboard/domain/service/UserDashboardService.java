package com.inspark.sabeel.dashboard.domain.service;

import com.inspark.sabeel.dashboard.domain.model.Statistics;
import com.inspark.sabeel.dashboard.domain.model.UsersByCity;
import com.inspark.sabeel.dashboard.domain.model.UsersByMonth;
import com.inspark.sabeel.profilling.domain.enums.TypeOfEducation;
import com.inspark.sabeel.profilling.infrastructure.repository.EducationRepository;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.time.Year;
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
    private final EducationRepository educationRepository;

    public Long getUsersCount() {
        return userRepository.count();
    }

    public List<Statistics> getGenderStatistics() {
        List<Object[]> results = userRepository.countByGender();
        long totalUsers = results.stream().mapToLong(r -> (Long) r[1]).sum();
        return processStats(results, totalUsers);
    }

    public UsersByCity getCityStatistics() {
        Map<String, Long> results = userRepository.countByLocationCity().stream()
                .collect(Collectors.toMap(
                        r -> (r[0] == null) ? "NOT_SPECIFIED" : (String) r[0],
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

    public List<Statistics> getAgeStatistics() {
        List<Object[]> results = userRepository.countByAgeGroups();
        long totalUsers = results.stream().mapToLong(r -> (Long) r[1]).sum();
        return processStats(results, totalUsers);
    }

    public List<Object[]> getUsersBySkill() {
        return userRepository.countBySkill();
    }

    @Transactional(readOnly = true)
    public List<UserEntity> getUnMatchedUsers() {
        return userRepository.findUsersWithoutMatches();
    }

    private List<Statistics> processStats(List<Object[]> results, long totalUsers) {
        return results.stream()
                .map(r -> {
                    Object type = r[0];
                    if (type == null) {
                        type = "NOT_SPECIFIED";
                    }

                    long number = (Long) r[1];
                    double percentage = totalUsers > 0 ? (number * 100.0 / totalUsers) : 0.0;
                    return new Statistics(type, number, String.format("%.2f%%", percentage));
                })
                .toList();
    }

    public List<UsersByMonth> getUsersByMonth(Integer year) {
        if (year == null) {
            // Use current year as default
            year = Year.now().getValue();
        }

        List<Object[]> results = userRepository.countByMonth(year);

        return results.stream()
                .map(r -> new UsersByMonth(((Number) r[0]).intValue(), ((Number) r[1]).intValue(), (Long) r[2]))
                .collect(Collectors.toList());
    }

    public List<Statistics> getUsersByDiploma() {
        long noDiplomaCount = educationRepository.countByTypeOfEducation(TypeOfEducation.NONE);
        long diplomaCount = educationRepository.countByTypeOfEducationNot(TypeOfEducation.NONE);
        long total = noDiplomaCount + diplomaCount;

        double diplomaPercentage = total > 0 ? diplomaCount * 100.0 / total : 0.0;
        double noDiplomaPercentage = total > 0 ? noDiplomaCount * 100.0 / total : 0.0;

        Statistics hasDiploma = new Statistics("HAS_DIPLOMA", diplomaCount, String.format("%.2f%%", diplomaPercentage));
        Statistics noDiploma =
                new Statistics("HAS_NO_DIPLOMA", noDiplomaCount, String.format("%.2f%%", noDiplomaPercentage));

        return List.of(hasDiploma, noDiploma);
    }
}
