package com.krelixir.rewardsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RewardsserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RewardsserviceApplication.class, args);
	}

}
