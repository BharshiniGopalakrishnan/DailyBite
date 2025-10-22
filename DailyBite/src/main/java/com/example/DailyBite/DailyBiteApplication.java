package com.example.DailyBite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class DailyBiteApplication {

	public static void main(String[] args) {
		SpringApplication.run(DailyBiteApplication.class, args);
	}
	@Bean(name = "corsConfigurerCustom")
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/api/**")
						.allowedOrigins("http://localhost:5500") // or "*" for testing
						.allowedMethods("*");
			}
		};
	}
}
