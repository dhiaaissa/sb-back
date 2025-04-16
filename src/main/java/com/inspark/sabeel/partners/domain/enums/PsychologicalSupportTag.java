package com.inspark.sabeel.partners.domain.enums;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
public enum PsychologicalSupportTag {

    // High Stress
    CRISIS_SUPPORT(StressLevel.HIGH_STRESS),
    EMERGENCY_HOTLINE(StressLevel.HIGH_STRESS),
    PROFESSIONAL_THERAPY(StressLevel.HIGH_STRESS),
    PSYCHIATRIC_HELP(StressLevel.HIGH_STRESS),
    TRAUMA_COUNSELING(StressLevel.HIGH_STRESS),
    BURNOUT_RECOVERY(StressLevel.HIGH_STRESS),
    INTENSIVE_CARE(StressLevel.HIGH_STRESS),
    SUICIDAL_PREVENTION(StressLevel.HIGH_STRESS),
    STRESS_INTERVENTION(StressLevel.HIGH_STRESS),
    EMERGENCY_COUNSELING(StressLevel.HIGH_STRESS),
    HIGH_INTENSITY_SUPPORT(StressLevel.HIGH_STRESS),

    // Moderate Stress
    THERAPY(StressLevel.MODERATE_STRESS),
    GROUP_THERAPY(StressLevel.MODERATE_STRESS),
    PEER_SUPPORT(StressLevel.MODERATE_STRESS),
    MINDFULNESS_COACHING(StressLevel.MODERATE_STRESS),
    STRESS_MANAGEMENT(StressLevel.MODERATE_STRESS),
    WORK_LIFE_BALANCE(StressLevel.MODERATE_STRESS),
    RESILIENCE_TRAINING(StressLevel.MODERATE_STRESS),
    COGNITIVE_BEHAVIORAL_TOOLS(StressLevel.MODERATE_STRESS),
    COUNSELING(StressLevel.MODERATE_STRESS),
    MODERATE_SUPPORT(StressLevel.MODERATE_STRESS),

    // Low Stress
    SELF_CARE(StressLevel.LOW_STRESS),
    MINDFULNESS(StressLevel.LOW_STRESS),
    MEDITATION(StressLevel.LOW_STRESS),
    RELAXATION_TECHNIQUES(StressLevel.LOW_STRESS),
    MENTAL_HEALTH_EDUCATION(StressLevel.LOW_STRESS),
    STRESS_PREVENTION(StressLevel.LOW_STRESS),
    POSITIVE_HABITS(StressLevel.LOW_STRESS),
    DAILY_CHECK_IN(StressLevel.LOW_STRESS),
    MOTIVATIONAL_CONTENT(StressLevel.LOW_STRESS),
    WELLBEING_TOOLS(StressLevel.LOW_STRESS);

    private final StressLevel stressLevel;

    PsychologicalSupportTag(StressLevel stressLevel) {
        this.stressLevel = stressLevel;
    }

    public static Set<PsychologicalSupportTag> getTagsForLevel(StressLevel level) {
        return Arrays.stream(values())
                .filter(tag -> tag.stressLevel.equals(level))
                .collect(Collectors.toSet());
    }
}
