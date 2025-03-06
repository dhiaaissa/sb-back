package com.inspark.sabeel.auth.domain.utils;

import java.security.SecureRandom;

public class GenerateActivationCode {

    private GenerateActivationCode() {}

    public static String generate() {
        String characters = "0123456789";
        StringBuilder codeBuilder = new StringBuilder();
        SecureRandom random = new SecureRandom();
        for (int i = 0; i < 6; i++) {
            int randomIndex = random.nextInt(characters.length());
            codeBuilder.append(characters.charAt(randomIndex));
        }
        return codeBuilder.toString();
    }
}
