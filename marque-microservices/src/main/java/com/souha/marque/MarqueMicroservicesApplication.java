package com.souha.marque;

import com.souha.marque.entities.Marque;
import com.souha.marque.repos.MarqueRepositry;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MarqueMicroservicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarqueMicroservicesApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(MarqueRepositry marqueRepository) {
        return args -> {
            marqueRepository.save(Marque.builder()
                    .marqName("Dior")
                    .marqCode("DI")
                    .build());
            marqueRepository.save(Marque.builder()
                    .marqName("Kayali")
                    .marqCode("KA")
                    .build());
        };

    }
}
