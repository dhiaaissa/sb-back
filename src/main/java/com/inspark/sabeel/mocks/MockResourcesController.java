package com.inspark.sabeel.mocks;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.partners.domain.enums.resources.FinancialSupportType;
import com.inspark.sabeel.partners.domain.enums.resources.SocialSupportType;
import com.inspark.sabeel.partners.infrastructure.entity.FinancialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PartnerEntity;
import com.inspark.sabeel.partners.infrastructure.entity.PsychologicalSupportEntity;
import com.inspark.sabeel.partners.infrastructure.entity.SocialSupportEntity;
import com.inspark.sabeel.partners.infrastructure.repository.PartnerRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
import com.inspark.sabeel.shared.entity.Location;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/mock/resources")
@RequiredArgsConstructor
public class MockResourcesController {
    private static final List<String> cities = List.of(
            "Nabeul",
            "Dar Chabane El Fehry",
            "Beni Khiar",
            "Korba",
            "Menzel Temime",
            "El Mida",
            "Klibia",
            "Hammam Ghezez",
            "Haouaria",
            "Takelsa",
            "Solimane",
            "Menzel Bouzelfa",
            "Bni Khalled",
            "Grombalia",
            "Bouargoub",
            "Hammamet");
    private final SocialSupportRepository socialSupportRepository;
    private final FinancialSupportRepository financialSupportRepository;
    private final PsychologicalSupportRepository psychologicalSupportRepository;
    private final PartnerRepository partnerRepository;
    private final Faker faker = new Faker(Locale.of("fr"));
    private final Random random = new Random();

    @PostMapping("/social-support")
    public void mockSocialSupport() {
        LocalDate today = LocalDate.now();
        PartnerEntity partner = partnerRepository
                .findByName("Sabeel")
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        for (int i = 0; i < 50; i++) {
            socialSupportRepository.save(SocialSupportEntity.builder()
                    .resourceCity(cities.get(random.nextInt(cities.size())))
                    .type(SocialSupportType.SOCIAL)
                    .location(Location.builder()
                            .address(faker.address().fullAddress())
                            .city(faker.address().city())
                            .state(faker.address().state())
                            .country(faker.address().country())
                            .latitude(Double.valueOf(faker.address().latitude().replace(',', '.')))
                            .longitude(
                                    Double.valueOf(faker.address().longitude().replace(',', '.')))
                            .build())
                    .description(faker.lorem().sentence())
                    .name(faker.company().name())
                    .date(today)
                    .organizer(faker.naruto().character())
                    .link(faker.internet().url())
                    .partner(partner)
                    .build());
        }

        for (int i = 0; i < 50; i++) {
            socialSupportRepository.save(SocialSupportEntity.builder()
                    .resourceCity(cities.get(random.nextInt(cities.size())))
                    .type(SocialSupportType.FACILITY)
                    .location(Location.builder()
                            .address(faker.address().fullAddress())
                            .city(faker.address().city())
                            .state(faker.address().state())
                            .country(faker.address().country())
                            .latitude(Double.valueOf(faker.address().latitude().replace(',', '.')))
                            .longitude(
                                    Double.valueOf(faker.address().longitude().replace(',', '.')))
                            .build())
                    .description(faker.lorem().sentence())
                    .name(faker.company().name())
                    .date(today)
                    .offeredServices(faker.lorem().words(3).toString())
                    .organizer(faker.leagueOfLegends().champion())
                    .link(faker.internet().url())
                    .partner(partner)
                    .build());
        }
    }

    @PostMapping("/financial-support")
    public void mockFinancialSupport() {
        PartnerEntity partner = partnerRepository
                .findByName("Sabeel")
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 100; i++) {
            financialSupportRepository.save(FinancialSupportEntity.builder()
                    .type(FinancialSupportType.values()[random.nextInt(FinancialSupportType.values().length)])
                    .link(faker.internet().url())
                    .startDate(today)
                    .endDate(today)
                    .name(faker.company().name())
                    .description(faker.lorem().sentence())
                    .partner(partner)
                    .link(faker.internet().url())
                    .build());
        }
    }

    @PostMapping("/psychological-support")
    public void mockPsychologicalSupport() {
        LocalDate today = LocalDate.now();
        PartnerEntity partner = partnerRepository
                .findByName("Sabeel")
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFoundExceptionType.PARTNER_NOT_FOUND));
        for (int i = 0; i < 100; i++) {
            psychologicalSupportRepository.save(PsychologicalSupportEntity.builder()
                    .resourceCity(cities.get(random.nextInt(cities.size())))
                    .target(faker.lorem().word())
                    .partner(partner)
                    .responsible(faker.englandfootball().team())
                    .name(faker.company().name())
                    .date(today)
                    .duration(faker.number().numberBetween(1, 30))
                    .location(Location.builder()
                            .address(faker.address().fullAddress())
                            .city(faker.address().city())
                            .state(faker.address().state())
                            .country(faker.address().country())
                            .latitude(Double.valueOf(faker.address().latitude().replace(',', '.')))
                            .longitude(
                                    Double.valueOf(faker.address().longitude().replace(',', '.')))
                            .build())
                    .build());
        }
    }
}
