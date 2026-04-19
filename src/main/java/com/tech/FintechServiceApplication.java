package com.tech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FintechServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FintechServiceApplication.class, args);
		System.out.println("welcom to java");
	}

}
