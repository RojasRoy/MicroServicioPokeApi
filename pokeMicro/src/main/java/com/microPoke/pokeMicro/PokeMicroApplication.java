package com.microPoke.pokeMicro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PokeMicroApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokeMicroApplication.class, args);
	}

}
