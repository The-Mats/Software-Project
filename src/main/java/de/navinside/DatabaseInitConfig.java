package de.navinside;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!test") // Only run when not doing Tests
public class DatabaseInitConfig {

    @Autowired
    InitTestDatabaseService initTestDatabaseService;

    @Bean
    public void initTestDatabase() {
        System.out.println("DOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
        initTestDatabaseService.init();
    }
}
