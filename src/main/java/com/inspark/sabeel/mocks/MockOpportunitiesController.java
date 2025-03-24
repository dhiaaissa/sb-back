package com.inspark.sabeel.mocks;

import static com.inspark.sabeel.mocks.Locations.getRandomNabeulLocation;

import com.inspark.sabeel.partners.domain.enums.*;
import com.inspark.sabeel.partners.infrastructure.entity.JobOfferEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.TrainingEntity;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import java.time.LocalDate;
import java.util.*;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/mock/opportunities")
@RequiredArgsConstructor
public class MockOpportunitiesController {

    private final TrainingRepository trainingRepository;
    private final JobOfferRepository jobOfferRepository;
    private final PartnerRepository partnerRepository;

    private final Faker faker = new Faker(Locale.of("fr"));

    @PostMapping("/trainings")
    public void createTrainings(@RequestParam(name = "count", defaultValue = "50") Integer count) {
        List<TrainingEntity> trainingEntities = new ArrayList<>();

        PartnerEntity partner = getPartner();

        for (int i = 0; i < count; i++) {
            TrainingEntity trainingEntity = TrainingEntity.builder()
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

    //  @DeleteMapping("/job-offers")
    //  public void deleteJobOffers() {
    //    jobOfferRepository.deleteAll();
    //  }

    @PostMapping("/job-offers")
    public void createJobOffers(@RequestParam(name = "count", defaultValue = "50") Integer count) {
        List<JobOfferEntity> jobOffers = new ArrayList<>();
        PartnerEntity partner = getPartner();

        for (int i = 0; i < count; i++) {
            JobOfferEntity jobOffer = JobOfferEntity.builder()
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

        return partnerRepository.findByName("Sabeel").orElseThrow(() -> new RuntimeException("Partner not found"));
    }
}
