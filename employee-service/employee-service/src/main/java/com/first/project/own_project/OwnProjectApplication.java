package com.first.project.own_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableDiscoveryClient
//@EnableSwagger2
//@EnableFeignClients
@EnableFeignClients(basePackages = "com.first.project.own_project.Feign")
public class OwnProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(OwnProjectApplication.class, args);
	}

}
