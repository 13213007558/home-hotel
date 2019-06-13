package com.qiao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class HomeHotelApplication {

	public static void main(String[] args) {
		SpringApplication.run(HomeHotelApplication.class, args);
	}
}
