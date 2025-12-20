package com.platzi.play;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import java.util.Arrays;

@SpringBootApplication
public class PlatziPlayApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlatziPlayApplication.class, args);
	}

    @Bean
    public ApplicationRunner debugConfig(Environment env) {
        return args -> {
            System.out.println(">>> ORIGEN REAL URL = " + env.getProperty("spring.datasource.url"));
            System.out.println(">>> PERFIL ACTIVO = " + Arrays.toString(env.getActiveProfiles()));
        };
    }
}
