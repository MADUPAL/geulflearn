package com.geulflearn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class GeulflearnApplication {

	public static void main(String[] args) {
		SpringApplication.run(GeulflearnApplication.class, args);
	}

}
