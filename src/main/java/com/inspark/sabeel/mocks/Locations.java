package com.inspark.sabeel.mocks;

import com.inspark.sabeel.shared.entity.Location;
import java.util.List;
import java.util.Random;

public class Locations {

  public static final List<Location> NABEUL_LOCATIONS =
      List.of(
          createLocation("Avenue Habib Bourguiba", "Nabeul", 36.4561, 10.7361),
          createLocation("Rue de la République", "Nabeul", 36.4535, 10.7350),
          createLocation("Cité Sidi Slimane", "Nabeul", 36.4590, 10.7335),
          createLocation("Boulevard de l'Environnement", "Nabeul", 36.4520, 10.7397),
          createLocation("Avenue Farhat Hached", "Nabeul", 36.4545, 10.7402),
          createLocation("Zone Touristique Hammamet", "Hammamet", 36.4042, 10.6227),
          createLocation("Dar Chaabane El Fehri", "Dar Chaabane", 36.4700, 10.7173),
          createLocation("Avenue Mongi Slim", "Nabeul", 36.4553, 10.7348),
          createLocation("Place des Martyrs", "Nabeul", 36.4558, 10.7364),
          createLocation("Corniche de Nabeul", "Nabeul", 36.4541, 10.7369),
          createLocation("Avenue Mohamed V", "Nabeul", 36.4576, 10.7355),
          createLocation("Avenue Ali Belhouane", "Nabeul", 36.4539, 10.7341),
          createLocation("Zone Industrielle Nabeul", "Nabeul", 36.4633, 10.7417),
          createLocation("Rue Hédi Chaker", "Nabeul", 36.4550, 10.7333),
          createLocation("Cité El Mrezga", "Nabeul", 36.4189, 10.6377),
          createLocation("Avenue Abdelhamid Chabbi", "Nabeul", 36.4597, 10.7363),
          createLocation("Cité Ezzahra", "Nabeul", 36.4612, 10.7305),
          createLocation("Avenue 14 Janvier", "Nabeul", 36.4544, 10.7387),
          createLocation("Avenue Yasser Arafat", "Nabeul", 36.4537, 10.7344),
          createLocation("Cité Ennour", "Nabeul", 36.4583, 10.7350),
          createLocation("Avenue Taieb Mhiri", "Nabeul", 36.4555, 10.7371),
          createLocation("Zone Touristique Nabeul", "Nabeul", 36.4552, 10.7399),
          createLocation("El Maamoura", "El Maamoura", 36.4661, 10.7897),
          createLocation("Cité Tahrir", "Nabeul", 36.4571, 10.7320),
          createLocation("Hammamet Centre", "Hammamet", 36.4007, 10.6144),
          createLocation("Bir Bouregba", "Bir Bouregba", 36.4104, 10.5688),
          createLocation("Mrezga Plage", "Mrezga", 36.4172, 10.6395),
          createLocation("Cité Sahloul", "Nabeul", 36.4598, 10.7283),
          createLocation("Cité Afh Mrezga", "Mrezga", 36.4203, 10.6415),
          createLocation("Avenue de la Mer", "Nabeul", 36.4546, 10.7401),
          createLocation("Avenue de France", "Nabeul", 36.4568, 10.7342),
          createLocation("Rue du 9 Avril 1938", "Hammamet", 36.4025, 10.6180), // Hammamet
          createLocation("Avenue de la Gare", "Beni Khalled", 36.7235, 10.5285), // Beni Khalled
          createLocation("Place de l'Indépendance", "Grombalia", 36.6512, 10.6033), // Grombalia
          createLocation("Avenue Habib Thameur", "Korba", 36.7930, 10.8640), // Korba
          createLocation("Rue Ali Belhouane", "Kelibia", 36.8458, 11.0948), // Kelibia
          createLocation("Avenue Mongi Bali", "Menzel Temime", 36.7976, 10.9535), // Menzel Temime
          createLocation("Rue de Carthage", "Soliman", 36.7490, 10.4520), // Soliman
          createLocation("Place des Martyrs", "Takelsa", 36.9145, 10.7135), // Takelsa
          createLocation("Route Principale GP8", "El Mida", 36.7752, 10.9987), // El Mida
          createLocation("Avenue de la République", "Bou Argoub", 36.5387, 10.6452), // Bou Argoub
          createLocation("Cité Erriadh", "Hammamet Nord", 36.4255, 10.6255), // Hammamet Nord
          createLocation("Rue des Orangers", "Hammamet Sud", 36.3850, 10.6050), // Hammamet Sud
          createLocation(
              "Zone Industrielle",
              "Beni Khalled",
              36.7300,
              10.5350), // Beni Khalled - Industrial Zone
          createLocation(
              "Avenue 7 Novembre",
              "Grombalia",
              36.6550,
              10.6080), // Grombalia - another main street
          createLocation("Route de Tunis", "Nabeul", 36.4450, 10.7250), // Nabeul - major road
          createLocation("Marché Municipal", "Nabeul", 36.4570, 10.7370), // Nabeul - Market area
          createLocation("Gare Routière", "Nabeul", 36.4500, 10.7300), // Nabeul - Bus station
          createLocation("Plage de Nabeul", "Nabeul", 36.4500, 10.7450), // Nabeul - Beach area
          createLocation(
              "Centre Ville Hammamet", "Hammamet", 36.4015, 10.6155), // Hammamet - close to center
          createLocation(
              "Fort Hammamet", "Hammamet", 36.4055, 10.6255), // Hammamet - historical site
          createLocation(
              "Yasmine Hammamet", "Hammamet", 36.3800, 10.5900), // Hammamet - Yasmine area
          createLocation("Souk de Grombalia", "Grombalia", 36.6520, 10.6040), // Grombalia - Market
          createLocation(
              "Station de Train", "Grombalia", 36.6530, 10.6050), // Grombalia - Train station
          createLocation("Port de Kelibia", "Kelibia", 36.8480, 11.0980), // Kelibia - Port
          createLocation("Plage de Kelibia", "Kelibia", 36.8500, 11.1000), // Kelibia - Beach
          createLocation(
              "Centre de Beni Khalled", "Beni Khalled", 36.7250, 10.5300), // Beni Khalled - Center
          createLocation(
              "Mosquée Principale",
              "Menzel Temime",
              36.7980,
              10.9540), // Menzel Temime - Main Mosque
          createLocation(
              "Place du 7 Novembre", "Soliman", 36.7500, 10.4530), // Soliman - Main Square
          createLocation(
              "Municipalité de Korba", "Korba", 36.7940, 10.8650)); // Korba - Municipality

  private static final Random random = new Random();

  private static Location createLocation(String address, String city, Double lat, Double lon) {
    Location location = new Location();
    location.setAddress(address);
    location.setCity(city);
    location.setState("Nabeul");
    location.setCountry("Tunisia");
    location.setLatitude(lat);
    location.setLongitude(lon);
    return location;
  }

  public static Location getRandomNabeulLocation() {
    return NABEUL_LOCATIONS.get(random.nextInt(NABEUL_LOCATIONS.size()));
  }
}
