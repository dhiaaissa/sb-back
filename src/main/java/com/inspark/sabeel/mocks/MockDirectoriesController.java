package com.inspark.sabeel.mocks;

import com.inspark.sabeel.directory.domain.enums.DirectoryType;
import com.inspark.sabeel.directory.infrastructure.entity.DirectoryEntity;
import com.inspark.sabeel.directory.infrastructure.repository.DirectoryRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/mock/directories")
@RequiredArgsConstructor
public class MockDirectoriesController {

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
    private final DirectoryRepository directoryRepository;
    private final Faker faker = new Faker();
    private final Random random = new Random();

    @PostMapping
    public void createDirectories(@RequestParam(name = "count", defaultValue = "50") Integer count) {
        List<DirectoryEntity> directories = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String phoneNumber = String.format("%08d", faker.number().numberBetween(0, 100000000));

            DirectoryEntity directoryEntity = DirectoryEntity.builder()
                    .name(faker.name().fullName())
                    .type(DirectoryType.values()[random.nextInt(DirectoryType.values().length)])
                    .address(faker.address().fullAddress())
                    .email(faker.internet().emailAddress())
                    .city(cities.get(random.nextInt(cities.size())))
                    .phoneNumber(phoneNumber)
                    .build();
            directories.add(directoryEntity);
        }
        directoryRepository.saveAll(directories);
    }
}
