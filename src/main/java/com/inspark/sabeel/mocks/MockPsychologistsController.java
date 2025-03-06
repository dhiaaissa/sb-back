package com.inspark.sabeel.mocks;

import com.inspark.sabeel.psychologist.infrastructure.entity.PsychologistEntity;
import com.inspark.sabeel.psychologist.infrastructure.repository.PsychologistRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/mock/psychologists")
@RequiredArgsConstructor
public class MockPsychologistsController {

    private final PsychologistRepository psychologistRepository;
    private final Faker faker = new Faker();

    @PostMapping
    public void createPsychologists(@RequestParam(name = "count", defaultValue = "50") Integer count) {
        List<PsychologistEntity> psychologists = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String phoneNumber = String.format("%08d", faker.number().numberBetween(0, 100000000));

            PsychologistEntity psychologistEntity = PsychologistEntity.builder()
                    .firstName(faker.name().firstName())
                    .lastName(faker.name().lastName())
                    .address(faker.address().fullAddress())
                    .email(faker.internet().emailAddress())
                    .phoneNumber(phoneNumber)
                    .build();
            psychologists.add(psychologistEntity);
        }
        psychologistRepository.saveAll(psychologists);
    }
}
