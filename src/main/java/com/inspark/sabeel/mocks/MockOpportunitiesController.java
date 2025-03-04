package com.inspark.sabeel.mocks;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.shared.entity.Location;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/mock/opportunities")
@RequiredArgsConstructor
public class MockOpportunitiesController {

  private static final List<Location> NABEUL_LOCATIONS =
      List.of(
          createLocation("Avenue Habib Bourguiba", "Nabeul", 36.4561, 10.7361),
          createLocation("Rue de la République", "Nabeul", 36.4535, 10.7350),
          createLocation("Cité Sidi Slimane", "Nabeul", 36.4590, 10.7335),
          createLocation("Boulevard de l'Environnement", "Nabeul", 36.4520, 10.7397),
          createLocation("Avenue Farhat Hached", "Nabeul", 36.4545, 10.7402),
          createLocation("Zone Touristique Hammamet", "Hammamet", 36.4042, 10.6227),
          createLocation("Dar Chaabane El Fehri", "Dar Chaabane", 36.4700, 10.7173));
  private final TrainingRepository trainingRepository;
  private final JobOfferRepository jobOfferRepository;

  private final Faker faker = new Faker(Locale.of("fr"));
  private final Random random = new Random();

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

  @PostMapping("/trainings")
  public void createTrainings(@RequestParam(name = "count", defaultValue = "50") Integer count) {
    List<TrainingEntity> trainingEntities = new ArrayList<>();

    for (int i = 0; i < count; i++) {
      TrainingEntity trainingEntity =
          TrainingEntity.builder()
              .title(faker.educator().course())
              .description(faker.lorem().paragraph())
              .domain(faker.company().industry())
              .location(getRandomNabeulLocation())
              .score(faker.number().numberBetween(1, 100))
              .type(OpportunityType.TRAINING)
              .targetAudience(faker.options().option(AudienceType.class))
              .requirement(faker.options().option(TrainingRequirement.class))
              .cost(faker.options().option(TrainingCost.class))
              .villageName(faker.address().city())
              .startDate(LocalDate.now().plusDays(faker.number().numberBetween(1, 60)))
              .durationInDays(faker.number().numberBetween(5, 30))
              .build();

      trainingEntities.add(trainingEntity);
    }

    trainingRepository.saveAll(trainingEntities);
  }

  @PostMapping("/job-offers")
  public void createJobOffers(@RequestParam(name = "count", defaultValue = "50") Integer count) {
    List<JobOfferEntity> jobOffers = new ArrayList<>();

    for (int i = 0; i < count; i++) {
      JobOfferEntity jobOffer =
          JobOfferEntity.builder()
              .title(faker.job().title())
              .description(faker.lorem().paragraph())
              .domain(faker.company().industry())
              .location(getRandomNabeulLocation())
              .score(faker.number().numberBetween(1, 100))
              .type(OpportunityType.JOB_OFFER)
              .targetAudience(faker.options().option(AudienceType.class))
              .employmentType(faker.options().option(EmploymentType.class))
              .jobOfferType(faker.options().option(JobOfferType.class))
              .requiredDiploma(faker.options().option(DiplomaType.class))
              .build();

      jobOffers.add(jobOffer);
    }

    jobOfferRepository.saveAll(jobOffers);
  }

  private Location getRandomNabeulLocation() {
    return NABEUL_LOCATIONS.get(random.nextInt(NABEUL_LOCATIONS.size()));
  }
}
