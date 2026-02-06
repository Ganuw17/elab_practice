package com.vipl.elabmigrate.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev") // runs only in dev profile
public class PasswordGenerator implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;

    public PasswordGenerator(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        String rawPassword = "Password@123";
        String encodedPassword = passwordEncoder.encode(rawPassword);

        System.out.println("=================================");
        System.out.println("RAW PASSWORD     : " + rawPassword);
        System.out.println("ENCODED PASSWORD : " + encodedPassword);
        System.out.println("=================================");
    }
}
