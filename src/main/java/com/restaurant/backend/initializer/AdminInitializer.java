package com.restaurant.backend.initializer;

import com.restaurant.backend.model.User;
import com.restaurant.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail("admin1@gmail.com")) {
            User admin1 = new User();
            admin1.setFirstName("Admin");
            admin1.setLastName("One");
            admin1.setEmail("admin1@gmail.com");
            admin1.setPassword(passwordEncoder.encode("admin@1"));
            admin1.setGender("male");
            admin1.setPhoneNumber("1234567890");
            userRepository.save(admin1);
            System.out.println("Default Admin User 1 (admin1@gmail.com) created.");
        }

        if (!userRepository.existsByEmail("admin2@gmail.com")) {
            User admin2 = new User();
            admin2.setFirstName("Admin");
            admin2.setLastName("Two");
            admin2.setEmail("admin2@gmail.com");
            admin2.setPassword(passwordEncoder.encode("admin@2"));
            admin2.setGender("female");
            admin2.setPhoneNumber("0987654321");
            userRepository.save(admin2);
            System.out.println("Default Admin User 2 (admin2@gmail.com) created.");
        }
    }
}
