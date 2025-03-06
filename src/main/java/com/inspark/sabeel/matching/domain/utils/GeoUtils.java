package com.inspark.sabeel.matching.domain.utils;

import com.inspark.sabeel.matching.domain.enums.DistanceCategory;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class GeoUtils {
    private static final double EARTH_RADIUS_KM = 6378.0; // Earth's radius in kilometers
    private static final double AVERAGE_CAR_SPEED_KM_PER_HOUR = 60;
    private static final double AVERAGE_BIKE_SPEED_KM_PER_HOUR = 20;
    private static final double AVERAGE_WALKING_SPEED_KM_PER_HOUR = 5;

    /**
     * Computes the great-circle distance between two points on the Earth's surface using the
     * Haversine formula.
     *
     * <p>The Haversine formula calculates the shortest distance between two points on a sphere given
     * their latitudes and longitudes.
     *
     * @param lat1 Latitude of the first point in degrees
     * @param lon1 Longitude of the first point in degrees
     * @param lat2 Latitude of the second point in degrees
     * @param lon2 Longitude of the second point in degrees
     * @return The distance between the two points in kilometers
     */
    public static double calculateDistanceInkM(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                        * Math.cos(Math.toRadians(lat2))
                        * Math.sin(dLon / 2)
                        * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c; // Returns distance in kilometers
    }

    /**
     * Calculates the distance between two points on the Earth's surface using the Haversine formula.
     *
     * @param lat1 Latitude of the first point in degrees
     * @param lon1 Longitude of the first point in degrees
     * @param lat2 Latitude of the second point in degrees
     * @param lon2 Longitude of the second point in degrees
     * @return The distance between the two points in meters
     */
    public static double calculateDistanceInMeters(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth's radius in kilometers
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                        * Math.cos(Math.toRadians(lat2))
                        * Math.sin(lonDistance / 2)
                        * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c * 1000; // Convert kilometers to meters
    }

    /**
     * Calculates the estimated travel time in minutes based on the distance and average speed.
     *
     * @param distanceInKm The distance in kilometers.
     * @return The estimated travel time in minutes.
     */
    public static double calculateEstimatedTCarTravelTime(double distanceInKm) {
        double travelTimeInHours = distanceInKm / AVERAGE_CAR_SPEED_KM_PER_HOUR;
        return travelTimeInHours * 60; // Convert hours to minutes
    }

    /**
     * Calculates the estimated travel time by bike in minutes based on the distance and average
     * speed.
     *
     * @param distanceInKm The distance in kilometers.
     * @return The estimated travel time in minutes.
     */
    public static double calculateEstimatedBikeTravelTime(double distanceInKm) {
        double travelTimeInHours = distanceInKm / AVERAGE_BIKE_SPEED_KM_PER_HOUR;
        return travelTimeInHours * 60;
    }

    /**
     * Calculates the estimated travel time by foot in minutes based on the distance and average
     * speed.
     *
     * @param distanceInKm The distance in kilometers.
     * @return The estimated travel time in minutes.
     */
    public static double calculateEstimatedFootTravelTime(double distanceInKm) {
        double travelTimeInHours = distanceInKm / AVERAGE_WALKING_SPEED_KM_PER_HOUR;
        return travelTimeInHours * 60;
    }

    /**
     * Categorizes the distance into one of the predefined categories.
     *
     * @param distance The distance in meters.
     * @return The distance category.
     */
    public static DistanceCategory categorizeDistance(double distance) {
        double distanceInKm = distance / 1000;
        if (distanceInKm <= 5) {
            return DistanceCategory.Nearby;
        } else if (distanceInKm <= 20) {
            return DistanceCategory.CLOSE;
        } else {
            return DistanceCategory.FAR;
        }
    }

    public static BigDecimal roundDistance(double distance) {
        return new BigDecimal(distance).setScale(3, RoundingMode.HALF_UP);
    }

    public static BigDecimal roundTravelTime(double travelTime) {
        return new BigDecimal(travelTime).setScale(3, RoundingMode.HALF_UP);
    }
}
