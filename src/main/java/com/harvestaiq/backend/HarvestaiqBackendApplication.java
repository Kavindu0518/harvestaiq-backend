//package com.harvestaiq.backend;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class HarvestaiqBackendApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(HarvestaiqBackendApplication.class, args);
//	}
//
//}



package com.harvestaiq.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.harvestaiq.backend.repository")
public class HarvestaiqBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(HarvestaiqBackendApplication.class, args);
	}
}