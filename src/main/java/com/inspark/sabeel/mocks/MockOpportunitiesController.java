package com.inspark.sabeel.mocks;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.shared.entity.Location;
import java.time.LocalDate;
import java.util.*;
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
          createLocation("Avenue de France", "Nabeul", 36.4568, 10.7342));

  private final TrainingRepository trainingRepository;
  private final JobOfferRepository jobOfferRepository;
  private final PartnerRepository partnerRepository;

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

    PartnerEntity partner = getPartner();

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
              .partner(partner)
              .build();

      trainingEntities.add(trainingEntity);
    }

    trainingRepository.saveAll(trainingEntities);
  }

  @PostMapping("/job-offers")
  public void createJobOffers(@RequestParam(name = "count", defaultValue = "50") Integer count) {
    List<JobOfferEntity> jobOffers = new ArrayList<>();
    PartnerEntity partner = getPartner();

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
              .partner(partner)
              .build();

      jobOffers.add(jobOffer);
    }

    jobOfferRepository.saveAll(jobOffers);
  }

  private PartnerEntity getPartner() {

    if (partnerRepository.findByName("Sabeel").isPresent()) {
      return partnerRepository.findByName("Sabeel").get();
    }

    PartnerEntity partner =
        PartnerEntity.builder()
            .id(UUID.randomUUID())
            .name("Sabeel")
            .location(getRandomNabeulLocation())
            .contactName(faker.name().fullName())
            .contactOccupation(faker.job().title())
            .contactPhone(faker.phoneNumber().phoneNumber())
            .contactEmail(faker.internet().emailAddress())
            .category(faker.options().option(PartnerCategory.class))
            .type(faker.options().option(PartnerType.class))
            .field(faker.company().industry())
            .geographicCoverage("Nabeul Region")
            .supportTypes(List.of("Training", "Recruitment"))
            .equalOpportunityPolicy("Committed to gender equality")
            .plansToHireNextYear(faker.bool().bool() ? "YES" : "NO")
            .logo("https://via.placeholder.com/150")
            .isUser(false)
            .build();

    return partnerRepository.save(partner);
  }

  private Location getRandomNabeulLocation() {
    return NABEUL_LOCATIONS.get(random.nextInt(NABEUL_LOCATIONS.size()));
  }
}
