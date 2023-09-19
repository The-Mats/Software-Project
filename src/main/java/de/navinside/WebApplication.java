package de.navinside;

import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WebApplication implements CommandLineRunner {

	@Autowired
	InitTestDatabaseService initTestDatabaseService;

	public static void main(String[] args) {
		SpringApplication.run(WebApplication.class, args);
	}

	public void run(String... arg0) throws Exception {
		System.out.println("DOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
		initTestDatabaseService.init();


	}

}
