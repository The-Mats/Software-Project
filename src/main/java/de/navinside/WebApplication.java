package de.navinside;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebApplication implements CommandLineRunner {

	@Autowired
	InitTestDatabaseService initTestDatabaseService;

	public static void main(String[] args) {
		SpringApplication.run(WebApplication.class, args);
	}

	public void run(String... arg0) throws Exception {
		initTestDatabaseService.init();
	}

}
