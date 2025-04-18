package com.inspark.sabeel.gamification.domain.constant;

/** Class representing different types of earned points and their values as constants. */
public class EarnedPoints {
  public static final int POINTS_PER_STEP = 100;
  public static final int DAILY_TASK_POINTS = 30;
  public static final int IF_IGNORED_STEP = 5;
  public static final int SEVEN_DAY_STREAK_BONUS = 300;
  public static final int POINTS_PER_SURVEY_QUESTION = 100;
  public static final int BONUS_FOR_ALL_SURVEYS = 500;

  // Private constructor to prevent instantiation
  private EarnedPoints() {}
}
