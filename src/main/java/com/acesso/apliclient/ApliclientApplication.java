package com.acesso.apliclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class ApliclientApplication {

	public static void main(String[] args) {

		SpringApplication.run(ApliclientApplication.class, args);
	}

}
