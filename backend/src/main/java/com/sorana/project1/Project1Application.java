package com.sorana.project1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Project1Application {

	public static void main(String[] args) {
		SpringApplication.run(Project1Application.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(ProjectRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new Project(
						"Minimalist Living Room",
						"A sleek, bright living room design featuring neutral tones and natural light.",
						"https://images.unsplash.com/photo-1600210492486-724fe5c67fb0",
						"Minimalist"
				));
			}
		};
	}
}