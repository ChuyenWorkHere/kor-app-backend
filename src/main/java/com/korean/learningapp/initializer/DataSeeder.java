package com.korean.learningapp.initializer;

import com.korean.learningapp.entities.Role;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.repositories.RoleRepository;
import com.korean.learningapp.repositories.UserRepository;
import com.korean.learningapp.enums.GenderName;
import com.korean.learningapp.enums.Level;
import com.korean.learningapp.enums.RoleName;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            if (userRepository.count() == 0 && roleRepository.count() == 0) {
                Role userRole = new Role();
                Role adminRole = new Role();

                userRole.setRoleName(RoleName.USER);
                adminRole.setRoleName(RoleName.ADMIN);

                roleRepository.save(userRole);
                roleRepository.save(adminRole);

                User user = User.builder()
                        .username("user")
                        .password(passwordEncoder.encode("abc123!"))
                        .email("user@gmail.com")
                        .userAvatar("https://i.pinimg.com/474x/62/01/0d/62010d848b790a2336d1542fcda51789.jpg?nii=t")
                        .dateOfBirth(LocalDate.of(2004, 6, 11))
                        .userLevel(Level.BEGINNER)
                        .fullName("Lê Văn Chuyền")
                        .genderName(GenderName.MALE)
                        .isLocked((byte) 0)
                        .roles(Set.of(userRole))
                        .build();

                User admin = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("abc123!"))
                        .email("admin@gmail.com")
                        .userAvatar("https://i.pinimg.com/474x/62/01/0d/62010d848b790a2336d1542fcda51789.jpg?nii=t")
                        .dateOfBirth(LocalDate.of(2004, 6, 11))
                        .userLevel(Level.BEGINNER)
                        .fullName("Lê Văn Admin")
                        .genderName(GenderName.MALE)
                        .isLocked((byte) 0)
                        .roles(Set.of(adminRole))
                        .build();

                userRepository.save(user);
                userRepository.save(admin);
            }
        };
    }
}
