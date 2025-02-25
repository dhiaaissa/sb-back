package com.inspark.sabeel.matching.domain.service;

public class GeoUtils {
  private static final double EARTH_RADIUS_KM = 6378.0; // Earth's radius in kilometers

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
  public static double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
    double dLat = Math.toRadians(lat2 - lat1);
    double dLon = Math.toRadians(lon2 - lon1);

    double a =
        Math.sin(dLat / 2) * Math.sin(dLat / 2)
            + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2)
                * Math.sin(dLon / 2);

    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return EARTH_RADIUS_KM * c; // Returns distance in kilometers
  }
}
