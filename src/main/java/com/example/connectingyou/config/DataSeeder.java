package com.example.connectingyou.config;

import com.example.connectingyou.constant.platform.Role;
import com.example.connectingyou.entity.platform.Users;
import com.example.connectingyou.repository.platform.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if(!usersRepository.existsByEmail("anshul.angolkar@coditas.com")) {

            Users admin = Users.builder()
                    .firstName("Anshul")
                    .lastName("Angolkar")
                    .email("anshul.angolkar@coditas.com")
                    .password(passwordEncoder.encode("anshul@123"))
                    .roles(List.of(Role.ADMIN))
                    .joinedDate(LocalDate.parse("2026-01-19"))
                    .isActive(true)
                    .build();

            usersRepository.save(admin);

        }
    }
}
