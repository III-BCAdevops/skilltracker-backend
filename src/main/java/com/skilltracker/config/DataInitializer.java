package com.skilltracker.config;

import com.skilltracker.entity.Skill;
import com.skilltracker.repository.SkillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    private static final Logger LOGGER = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seedSkills(SkillRepository skillRepository) {
        return args -> {
            if (skillRepository.count() == 0) {
                skillRepository.save(new Skill(null, "Java", "Advanced", "Building backend services"));
                skillRepository.save(new Skill(null, "Spring Boot", "Intermediate", "Creating REST APIs"));
                skillRepository.save(new Skill(null, "SQL", "Intermediate", "Writing optimized queries"));
                LOGGER.info("Seeded initial skill data into H2 database");
            }
        };
    }
}
