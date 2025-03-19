package com.inspark.sabeel.mocks;

import static com.inspark.sabeel.mocks.Locations.getRandomNabeulLocation;

import com.inspark.sabeel.auth.domain.enums.Locale;
import com.inspark.sabeel.users.domain.enums.Gender;
import com.inspark.sabeel.users.domain.enums.MaritalState;
import com.inspark.sabeel.users.infrastructure.entity.UserEntity;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.time.LocalDate;
import java.util.*;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/mock/users")
@RequiredArgsConstructor
public class MockUsersController {

    private final UserRepository userRepository;
    private final Faker faker = new Faker();
    private int counter = 0;

    @PostMapping("/generate")
    public ResponseEntity<Map<String, Object>> generateUsers(@RequestParam(defaultValue = "100") int count) {

        List<UserEntity> users = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            users.add(createRandomUser());
        }

        userRepository.saveAll(users);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Successfully generated " + count + " mock users");
        response.put("count", count);

        return ResponseEntity.ok(response);
    }

    private UserEntity createRandomUser() {
        counter++;

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + counter + "@example.com";

        String username = faker.internet().username();

        LocalDate birthDate = faker.timeAndDate().birthday();

        return UserEntity.builder()
                .id(UUID.randomUUID())
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .username(username)
                .phoneNumber(faker.phoneNumber().phoneNumber())
                .secondaryPhoneNumber(faker.phoneNumber().cellPhone())
                .profilePicture(faker.avatar().image())
                .locale(
                        com.inspark.sabeel.auth.domain.enums.Locale.values()[
                                faker.random().nextInt(Locale.values().length)])
                .dateOfBirth(birthDate)
                .location(getRandomNabeulLocation())
                .gender(faker.random().nextBoolean() ? Gender.MALE : Gender.FEMALE)
                .maritalStatus(MaritalState.values()[faker.random().nextInt(MaritalState.values().length)])
                .villageName(faker.address().streetName())
                .skills(Collections.emptySet())
                .build();
    }
}
